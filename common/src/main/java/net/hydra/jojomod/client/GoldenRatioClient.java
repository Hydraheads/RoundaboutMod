package net.hydra.jojomod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.item.SteelBallItem;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.*;

public class GoldenRatioClient {
    private static final List<ResourceLocation> GOLDEN_RATIO_FRAMES = List.of(
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio0.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio1.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio2.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio3.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio4.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio5.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio6.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio7.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio8.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio9.png"),
            new ResourceLocation(Roundabout.MOD_ID, "textures/particle/golden_ratio10.png")
    );

    private static final float TEX_ASPECT = 1.0F;
    private static final float SPOT_HALF_WIDTH = 0.5F;
    private static final float SIZE_SCALE = 0.5F;
    private static final double SURFACE_MARGIN = 0.2D;

    private static final double SCAN_RANGE = 16.0D;
    private static final double FOCUS_CONE_DOT = 0.99D;
    private static final int CHARGE_TICKS = 16;

    private static final List<Integer> SPOTS = new ArrayList<>();
    private static final Set<Integer> SCANNED_ENTITIES = new HashSet<>();
    private static int focusedEntityId = -1;
    private static int focusTicks = 0;
    public static int getFocusTicks() {return focusTicks;}
    private static int prevFocusTicks = 0;
    private static int lastActiveTick = -1;

    private enum SpotKind { FRAME, FLOWER, TREE }

    private record BlockSpot(BlockPos anchor, Vec3 center, float halfWidth, float surfaceOffset,
                             SpotKind kind, AABB treeBounds) {
        boolean isTree() {
            return kind == SpotKind.TREE;
        }
    }

    // for block scanning, it would be really inefficient to scan everything all the time, so there needs to be some kind of parameter that limits how often it updates
    private static final int BLOCK_SCAN_INTERVAL = 10;
    private static final double BLOCK_RESCAN_MOVE_SQR = 4.0D;
    private static final int MAX_BLOCK_SPOTS = 24;
    private static final int MAX_TREE_SPOTS = 4;
    private static final int MAX_TREE_LOGS = 140;
    private static final int MIN_TREE_HEIGHT = 3;
    private static final int MIN_TREE_LEAVES = 8;
    // maybe the real golden ratios were the ratios we made along the way.....
    private static final int[][] FRAME_SIZES = {
            {3, 2}, {5, 3},
    };

    private static final List<BlockSpot> BLOCK_SPOTS = new ArrayList<>();
    private static final Set<BlockPos> SCANNED_BLOCKS = new HashSet<>();
    private static BlockPos focusedBlockPos = null;
    private static int lastBlockScanTick = -100;
    private static BlockPos lastBlockScanPos = null;

    // auto charge thing
    private static int prevAutoChargeTicks = 0;
    private static int autoChargeTicks = 0;
    private static int autoChargeMax = 1;
    private static boolean handGoldenRatioActive = false;

    private static boolean isGoldenRatioEntity(Entity entity) {
        return MainUtil.SPIN_GOLDEN_RATIO.contains(entity.getType());
    }

    // checks for existing golden ratio stuff then lets the player scan them
    public static void tick(Player player) {
        lastActiveTick = player.tickCount;
        SPOTS.clear();

        AABB box = player.getBoundingBox().inflate(SCAN_RANGE);
        List<LivingEntity> candidates = player.level().getEntitiesOfClass(
                LivingEntity.class,
                box,
                e -> e != player && e.isAlive() && !e.isRemoved()
                        && isGoldenRatioEntity(e)
                        && player.hasLineOfSight(e)
        );

        Vec3 eyePos = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        int bestId = -1;
        double bestDot = FOCUS_CONE_DOT;

        for (LivingEntity target : candidates) {
            SPOTS.add(target.getId());

            Vec3 center = target.position().add(0.0D, target.getBbHeight() * 0.5D, 0.0D);
            Vec3 toTarget = center.subtract(eyePos);
            if (toTarget.lengthSqr() < 1.0E-6D) {
                continue;
            }
            double dot = look.dot(toTarget.normalize());
            if (dot > bestDot) {
                bestDot = dot;
                bestId = target.getId();
            }
        }

        BlockPos playerPos = player.blockPosition();
        boolean shouldRescanBlocks = lastBlockScanPos == null
                || player.tickCount < lastBlockScanTick
                || player.tickCount - lastBlockScanTick >= BLOCK_SCAN_INTERVAL
                || playerPos.distSqr(lastBlockScanPos) >= BLOCK_RESCAN_MOVE_SQR;
        if (shouldRescanBlocks) {
            lastBlockScanTick = player.tickCount;
            lastBlockScanPos = playerPos;
            scanBlocks(player, eyePos);
        }

        BlockPos bestBlockPos = null;
        for (BlockSpot spot : BLOCK_SPOTS) {
            Vec3 targetPos = getBlockRenderPos(spot, eyePos);
            Vec3 toTarget = targetPos.subtract(eyePos);
            if (toTarget.lengthSqr() < 1.0E-6D) {
                continue;
            }
            double dot = look.dot(toTarget.normalize());
            if (dot > bestDot && hasBlockLineOfSight(player, eyePos, targetPos, spot)) {
                bestDot = dot;
                bestId = -1;
                bestBlockPos = spot.anchor();
            }
        }

        boolean sameTarget = (bestId != -1 && bestId == focusedEntityId && focusedBlockPos == null)
                || (bestBlockPos != null && bestBlockPos.equals(focusedBlockPos) && focusedEntityId == -1);

        if (bestId == -1 && bestBlockPos == null) {
            focusedEntityId = -1;
            focusedBlockPos = null;
            focusTicks = 0;
            prevFocusTicks = 0;
        } else if (!sameTarget) {
            focusedEntityId = bestId;
            focusedBlockPos = bestBlockPos;
            boolean scanned = (bestId != -1)
                    ? SCANNED_ENTITIES.contains(bestId)
                    : SCANNED_BLOCKS.contains(bestBlockPos);
            int startTicks = scanned ? CHARGE_TICKS : 0;
            focusTicks = startTicks;
            prevFocusTicks = startTicks;
        } else {
            boolean scanned = (bestId != -1)
                    ? SCANNED_ENTITIES.contains(bestId)
                    : SCANNED_BLOCKS.contains(focusedBlockPos);
            if (scanned) {
                focusTicks = CHARGE_TICKS;
                prevFocusTicks = CHARGE_TICKS;
            } else {
                prevFocusTicks = focusTicks;
                focusTicks = Math.min(CHARGE_TICKS, focusTicks + 1);
                if (focusTicks >= CHARGE_TICKS) {
                    if (bestId != -1) {
                        SCANNED_ENTITIES.add(bestId);
                    } else {
                        SCANNED_BLOCKS.add(bestBlockPos);
                    }
                }
            }
        }

        SCANNED_ENTITIES.removeIf(id -> {
            Entity e = player.level().getEntity(id);
            return e == null || !e.isAlive() || e.isRemoved();
        });
    }

    public static void clear() {
        SPOTS.clear();
        focusedEntityId = -1;
        focusTicks = 0;
        prevFocusTicks = 0;
        SCANNED_ENTITIES.clear();
        BLOCK_SPOTS.clear();
        SCANNED_BLOCKS.clear();
        focusedBlockPos = null;
        lastBlockScanTick = -100;
        lastBlockScanPos = null;
        prevAutoChargeTicks = 0;
        autoChargeTicks = 0;
        autoChargeMax = 1;
        handGoldenRatioActive = false;
    }

    // block formation golden ratio
    private static boolean isSolidFrame(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return !state.isAir() && state.isCollisionShapeFullBlock(level, pos);
    }

    // add more formations and stuff here in the future
    private static BlockSpot matchFormationAt(Level level, int ax, int ay, int az, BlockState anchorState, BlockPos.MutableBlockPos probe) {
        BlockSpot frame = matchGoldenFrame(level, ax, ay, az, anchorState, probe);
        if (frame != null) {
            return frame;
        }
        BlockSpot tree = matchTree(level, ax, ay, az, anchorState, probe);
        if (tree != null) {
            return tree;
        }
        return matchFlower(level, ax, ay, az, anchorState, probe);
    }

    // openings in the golden ratio
    private static BlockSpot matchGoldenFrame(Level level, int ax, int ay, int az,
                                              BlockState anchorState, BlockPos.MutableBlockPos probe) {
        if (!anchorState.isAir() || !isSolidFrame(level, probe.set(ax, ay - 1, az))) {
            return null;
        }

        for (int[] size : FRAME_SIZES) {
            int w = size[0];
            int h = size[1];
            for (int axis = 0; axis < 2; axis++) {
                int dx = (axis == 0) ? 1 : 0;
                int dz = (axis == 0) ? 0 : 1;

                if (!isSolidFrame(level, probe.set(ax - dx, ay, az - dz))
                        || !isSolidFrame(level, probe.set(ax + w * dx, ay, az + w * dz))) {
                    continue;
                }

                int midX = ax + (w / 2) * dx;
                int midY = ay + (h / 2);
                int midZ = az + (w / 2) * dz;
                if (!level.getBlockState(probe.set(midX + dz, midY, midZ + dx)).isAir()
                        && !level.getBlockState(probe.set(midX - dz, midY, midZ - dx)).isAir()) {
                    continue;
                }

                if (checkHollowFrame(level, ax, ay, az, w, h, dx, dz, probe)) {
                    Vec3 center = new Vec3(
                            ax + (dx == 1 ? w * 0.5D : 0.5D),
                            ay + h * 0.5D,
                            az + (dz == 1 ? w * 0.5D : 0.5D)
                    );
                    float halfWidth = Math.max(SPOT_HALF_WIDTH, Math.min(w, h) * 0.5F);
                    return new BlockSpot(new BlockPos(ax, ay, az), center, halfWidth, 0.0F, SpotKind.FRAME, null);
                }
            }
        }
        return null;
    }

    private static boolean checkHollowFrame(Level level, int ax, int ay, int az,
                                            int w, int h, int dx, int dz,
                                            BlockPos.MutableBlockPos probe) {
        for (int u = 0; u < w; u++) {
            for (int v = 0; v < h; v++) {
                if (!level.getBlockState(probe.set(ax + u * dx, ay + v, az + u * dz)).isAir()) {
                    return false;
                }
            }
            if (!isSolidFrame(level, probe.set(ax + u * dx, ay - 1, az + u * dz))
                    || !isSolidFrame(level, probe.set(ax + u * dx, ay + h, az + u * dz))) {
                return false;
            }
        }
        for (int v = 0; v < h; v++) {
            if (!isSolidFrame(level, probe.set(ax - dx, ay + v, az - dz))
                    || !isSolidFrame(level, probe.set(ax + w * dx, ay + v, az + w * dz))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isTreeBaseLog(Level level, int x, int y, int z, BlockPos.MutableBlockPos probe) {
        if (!level.getBlockState(probe.set(x, y, z)).is(BlockTags.LOGS)) {
            return false;
        }
        BlockState below = level.getBlockState(probe.set(x, y - 1, z));
        return !below.is(BlockTags.LOGS)
                && (below.is(BlockTags.DIRT) || below.is(Blocks.MANGROVE_ROOTS));
    }

    private static boolean hasLogAbove(Level level, int x, int y, int z, BlockPos.MutableBlockPos probe) {
        if (level.getBlockState(probe.set(x, y + 1, z)).is(BlockTags.LOGS)) {
            return true;
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if ((dx != 0 || dz != 0) && level.getBlockState(probe.set(x + dx, y + 1, z + dz)).is(BlockTags.LOGS)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static BlockSpot matchTree(Level level, int ax, int ay, int az,
                                       BlockState anchorState, BlockPos.MutableBlockPos probe) {
        if (!anchorState.is(BlockTags.LOGS) || !isTreeBaseLog(level, ax, ay, az, probe)) {
            return null;
        }
        // only start from the ground
        if (isTreeBaseLog(level, ax - 1, ay, az, probe) || isTreeBaseLog(level, ax, ay, az - 1, probe)) {
            return null;
        }
        if (!hasLogAbove(level, ax, ay, az, probe)) {
            return null;
        }

        BlockPos start = new BlockPos(ax, ay, az);
        Deque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);

        int minX = ax, maxX = ax;
        int minY = ay, maxY = ay;
        int minZ = az, maxZ = az;

        int targetMidY = ay + 2;
        double baseSumX = 0.0D, baseSumZ = 0.0D;
        int baseCount = 0;
        double midSumX = 0.0D, midSumZ = 0.0D;
        int midCount = 0;

        int leafCount = 0;
        int leafMinX = ax, leafMaxX = ax;
        int leafMinY = ay, leafMaxY = ay;
        int leafMinZ = az, leafMaxZ = az;

        while (!queue.isEmpty()) {
            BlockPos cur = queue.poll();
            int cx = cur.getX();
            int cy = cur.getY();
            int cz = cur.getZ();

            if (cy == ay) {
                baseSumX += cx + 0.5D;
                baseSumZ += cz + 0.5D;
                baseCount++;
            }
            if (cy == targetMidY) {
                midSumX += cx + 0.5D;
                midSumZ += cz + 0.5D;
                midCount++;
            }

            if (cx < minX) minX = cx;
            if (cx > maxX) maxX = cx;
            if (cy < minY) minY = cy;
            if (cy > maxY) maxY = cy;
            if (cz < minZ) minZ = cz;
            if (cz > maxZ) maxZ = cz;

            for (int dy = 0; dy <= 1; dy++) {
                int ny = cy + dy;
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        if (dx == 0 && dy == 0 && dz == 0) {
                            continue;
                        }
                        int nx = cx + dx;
                        int nz = cz + dz;
                        if (Math.abs(nx - ax) > 6 || Math.abs(nz - az) > 6 || ny - ay > 36) {
                            continue;
                        }
                        BlockState neighbor = level.getBlockState(probe.set(nx, ny, nz));
                        if (neighbor.is(BlockTags.LOGS)) {
                            if (visited.size() < MAX_TREE_LOGS && !visited.contains(probe)) {
                                BlockPos next = probe.immutable();
                                visited.add(next);
                                queue.add(next);
                            }
                        } else if (neighbor.is(BlockTags.LEAVES)) {
                            if (leafCount == 0) {
                                leafMinX = leafMaxX = nx;
                                leafMinY = leafMaxY = ny;
                                leafMinZ = leafMaxZ = nz;
                            } else {
                                if (nx < leafMinX) leafMinX = nx;
                                if (nx > leafMaxX) leafMaxX = nx;
                                if (ny < leafMinY) leafMinY = ny;
                                if (ny > leafMaxY) leafMaxY = ny;
                                if (nz < leafMinZ) leafMinZ = nz;
                                if (nz > leafMaxZ) leafMaxZ = nz;
                            }
                            leafCount++;
                        }
                    }
                }
            }
        }

        int trunkHeight = maxY - ay + 1;
        if (trunkHeight < MIN_TREE_HEIGHT || leafCount < MIN_TREE_LEAVES || leafMaxY < maxY - 1) {
            return null;
        }

        double totalHeight = Math.max(maxY, leafMaxY) - ay + 1;
        float halfWidth = Mth.clamp(
                (float) (totalHeight * 0.55D) + (baseCount >= 4 ? 0.5F : 0.0F),
                2.5F,
                8.0F
        );

        double centerX = (midCount > 0) ? (midSumX / midCount) : (baseSumX / baseCount);
        double centerZ = (midCount > 0) ? (midSumZ / midCount) : (baseSumZ / baseCount);
        double centerY = ay + Math.min(totalHeight * 0.5D, halfWidth);

        AABB treeBounds = new AABB(
                Math.min(minX, leafMinX) - 2.0D,
                minY,
                Math.min(minZ, leafMinZ) - 2.0D,
                Math.max(maxX, leafMaxX) + 3.0D,
                Math.max(maxY, leafMaxY) + 2.0D,
                Math.max(maxZ, leafMaxZ) + 3.0D
        );

        return new BlockSpot(start, new Vec3(centerX, centerY, centerZ), halfWidth, 0.0F, SpotKind.TREE, treeBounds);
    }

    private static BlockSpot matchFlower(Level level, int ax, int ay, int az,
                                                  BlockState anchorState, BlockPos.MutableBlockPos probe) {
        if (!anchorState.is(BlockTags.SMALL_FLOWERS) && !anchorState.is(BlockTags.TALL_FLOWERS)) {
            return null;
        }
        return new BlockSpot(new BlockPos(ax, ay, az), new Vec3(ax + 0.5D, ay + 0.5D, az + 0.5D), 0.75F, 0.75F, SpotKind.FLOWER, null);
    }

    private static void scanBlocks(Player player, Vec3 eyePos) {
        BLOCK_SPOTS.clear();
        Level level = player.level();
        BlockPos origin = player.blockPosition();
        int r = Mth.floor(SCAN_RANGE);
        double maxDistSqr = SCAN_RANGE * SCAN_RANGE;

        BlockPos.MutableBlockPos anchor = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos probe = new BlockPos.MutableBlockPos();

        List<BlockSpot> trees = new ArrayList<>();
        List<BlockSpot> others = new ArrayList<>();

        for (int x = origin.getX() - r; x <= origin.getX() + r; x++) {
            for (int y = Math.max(level.getMinBuildHeight(), origin.getY() - r);
                 y <= Math.min(level.getMaxBuildHeight() - 1, origin.getY() + r); y++) {
                for (int z = origin.getZ() - r; z <= origin.getZ() + r; z++) {
                    if (anchor.set(x, y, z).distSqr(origin) > maxDistSqr || !level.isLoaded(anchor)) {
                        continue;
                    }
                    BlockState state = level.getBlockState(anchor);
                    BlockSpot spot = matchFormationAt(level, x, y, z, state, probe);
                    if (spot == null) {
                        continue;
                    }
                    if (spot.isTree()) {
                        trees.add(spot);
                    } else {
                        others.add(spot);
                    }
                }
            }
        }

        addFilteredSpots(trees, eyePos, 9.0D, MAX_TREE_SPOTS);
        addFilteredSpots(others, eyePos, 2.25D, MAX_BLOCK_SPOTS);

        SCANNED_BLOCKS.removeIf(pos -> {
            if (Vec3.atCenterOf(pos).distanceToSqr(eyePos) > (SCAN_RANGE + 2.0D) * (SCAN_RANGE + 2.0D)
                    || !level.isLoaded(pos)) {
                return true;
            }
            return matchFormationAt(level, pos.getX(), pos.getY(), pos.getZ(),
                    level.getBlockState(pos), probe) == null;
        });
    }

    // prevents lag and stuff by making sure there aren't too many golden ratios at once
    private static void addFilteredSpots(List<BlockSpot> candidates, Vec3 eyePos, double minDistSqr, int maxCount) {
        candidates.sort(Comparator.comparingDouble(a -> a.center().distanceToSqr(eyePos)));
        int added = 0;
        for (BlockSpot spot : candidates) {
            if (added >= maxCount) {
                break;
            }
            boolean tooClose = false;
            for (BlockSpot existing : BLOCK_SPOTS) {
                if (existing.kind() == spot.kind() && existing.center().distanceToSqr(spot.center()) < minDistSqr) {
                    tooClose = true;
                    break;
                }
            }
            if (!tooClose) {
                BLOCK_SPOTS.add(spot);
                added++;
            }
        }
    }

    private static Vec3 getBlockRenderPos(BlockSpot spot, Vec3 viewerPos) {
        if (spot.surfaceOffset() <= 0.0F) {
            return spot.center();
        }
        Vec3 toViewer = viewerPos.subtract(spot.center());
        double dist = toViewer.length();
        if (dist <= 1.0E-4D) {
            return spot.center();
        }
        double pull = Math.min(spot.surfaceOffset(), Math.max(0.0D, dist - 0.25D));
        return spot.center().add(toViewer.scale(pull / dist));
    }

    private static boolean hasBlockLineOfSight(Player player, Vec3 from, Vec3 targetPos, BlockSpot spot) {
        BlockHitResult hit = player.level().clip(new ClipContext(
                from,
                targetPos,
                ClipContext.Block.VISUAL,
                ClipContext.Fluid.NONE,
                player
        ));
        if (hit.getType() == HitResult.Type.MISS) {
            return true;
        }
        if (spot.isTree() && spot.treeBounds() != null
                && spot.treeBounds().contains(Vec3.atCenterOf(hit.getBlockPos()))) {
            BlockState hitState = player.level().getBlockState(hit.getBlockPos());
            return hitState.is(BlockTags.LOGS) || hitState.is(BlockTags.LEAVES);
        }
        return false;
    }

    public static void render(PoseStack poseStack, Camera camera, float partialTick) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || (SPOTS.isEmpty() && BLOCK_SPOTS.isEmpty())) {
            return;
        }

        int dt = mc.player.tickCount - lastActiveTick;
        if (dt < 0 || dt > 2) {
            clear();
            return;
        }

        Vec3 camPos = camera.getPosition();
        float ageTicks = mc.player.tickCount + partialTick;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        for (int entityId : SPOTS) {
            Entity entity = mc.level.getEntity(entityId);
            if (entity == null || entity.isRemoved()) {
                continue;
            }

            double ex = Mth.lerp(partialTick, entity.xo, entity.getX());
            double ey = Mth.lerp(partialTick, entity.yo, entity.getY()) + entity.getBbHeight() * 0.5D;
            double ez = Mth.lerp(partialTick, entity.zo, entity.getZ());

            double dx = camPos.x - ex;
            double dy = camPos.y - ey;
            double dz = camPos.z - ez;
            double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (dist > 1.0E-4D) {
                double invDist = 1.0D / dist;
                double nx = dx * invDist;
                double ny = dy * invDist;
                double nz = dz * invDist;

                double bbHalfW = entity.getBbWidth() * 0.5D;
                double bbHalfH = entity.getBbHeight() * 0.5D;
                double surfaceOffset = (Math.abs(nx) + Math.abs(nz)) * bbHalfW
                        + Math.abs(ny) * bbHalfH
                        + SURFACE_MARGIN;
                double pull = Math.min(surfaceOffset, Math.max(0.0D, dist - 0.25D));

                ex += nx * pull;
                ey += ny * pull;
                ez += nz * pull;
            }

            boolean focused = (entityId == focusedEntityId);
            boolean scanned = SCANNED_ENTITIES.contains(entityId);
            float progress = scanned
                    ? 1.0F
                    : (focused
                    ? Mth.clamp(Mth.lerp(partialTick, prevFocusTicks, focusTicks) / (float) CHARGE_TICKS, 0.0F, 1.0F)
                    : 0.0F);

            int frameIndex = (scanned || focused) ? getFrameIndex(progress) : 0;
            RenderSystem.setShaderTexture(0, GOLDEN_RATIO_FRAMES.get(frameIndex));

            poseStack.pushPose();
            poseStack.translate(ex - camPos.x, ey - camPos.y, ez - camPos.z);
            poseStack.mulPose(camera.rotation());
            drawQuad(poseStack.last().pose(), progress, focused || scanned, ageTicks, getSpotHalfWidth(entity));
            poseStack.popPose();
        }

        for (BlockSpot spot : BLOCK_SPOTS) {
            boolean focused = spot.anchor().equals(focusedBlockPos);
            boolean scanned = SCANNED_BLOCKS.contains(spot.anchor());
            float progress = scanned
                    ? 1.0F
                    : (focused
                    ? Mth.clamp(Mth.lerp(partialTick, prevFocusTicks, focusTicks) / (float) CHARGE_TICKS, 0.0F, 1.0F)
                    : 0.0F);

            int frameIndex = (scanned || focused) ? getFrameIndex(progress) : 0;
            RenderSystem.setShaderTexture(0, GOLDEN_RATIO_FRAMES.get(frameIndex));

            Vec3 renderPos = getBlockRenderPos(spot, camPos);
            // trees are so stupidly big that i need to let the golden ratio render first, otherwise the ratio will just clip through them
            if (spot.isTree()) {
                if (!hasBlockLineOfSight(mc.player, camPos, renderPos, spot)) {
                    continue;
                }
                RenderSystem.disableDepthTest();
            }

            poseStack.pushPose();
            poseStack.translate(renderPos.x - camPos.x, renderPos.y - camPos.y, renderPos.z - camPos.z);
            poseStack.mulPose(camera.rotation());
            if (spot.isTree()) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(-90.0F));
            }
            drawQuad(poseStack.last().pose(), progress, focused || scanned, ageTicks, spot.halfWidth());
            poseStack.popPose();

            if (spot.isTree()) {
                RenderSystem.enableDepthTest();
            }
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static int getFrameIndex(float progress) {
        int lastIndex = GOLDEN_RATIO_FRAMES.size() - 1;
        if (lastIndex <= 0) {
            return 0;
        }
        return Mth.clamp((int) (progress * lastIndex), 0, lastIndex);
    }

    // scales the ratio based on the entity
    private static float getSpotHalfWidth(Entity entity) {
        float maxDim = Math.max(entity.getBbWidth(), entity.getBbHeight());
        return Math.max(SPOT_HALF_WIDTH, maxDim * SIZE_SCALE);
    }

    private static void emitQuadVertex(BufferBuilder buffer, Matrix4f matrix,
                                       float qx, float qy, float halfW, float halfH,
                                       float r, float g, float b, float a) {
        float u = 0.5F - qx * 0.5F;
        float v = 0.5F - qy * 0.5F;
        buffer.vertex(matrix, qx * halfW, qy * halfH, 0.0F)
                .uv(u, v)
                .color(r, g, b, a)
                .endVertex();
    }

    private static void emitFullQuad(BufferBuilder buffer, Matrix4f matrix,
                                     float halfW, float halfH,
                                     float r, float g, float b, float a) {
        emitQuadVertex(buffer, matrix, 1.0F, 1.0F, halfW, halfH, r, g, b, a);
        emitQuadVertex(buffer, matrix, 1.0F, -1.0F, halfW, halfH, r, g, b, a);
        emitQuadVertex(buffer, matrix, -1.0F, -1.0F, halfW, halfH, r, g, b, a);

        emitQuadVertex(buffer, matrix, 1.0F, 1.0F, halfW, halfH, r, g, b, a);
        emitQuadVertex(buffer, matrix, -1.0F, -1.0F, halfW, halfH, r, g, b, a);
        emitQuadVertex(buffer, matrix, -1.0F, 1.0F, halfW, halfH, r, g, b, a);
    }

    private static void drawQuad(Matrix4f matrix, float progress, boolean focused, float ageTicks, float baseHalfWidth) {
        float scale = (focused && progress >= 1.0F) ? 1.0F : (focused ? Mth.lerp(progress, 0.95F, 1.0F) : 0.9F);
        float halfW = baseHalfWidth * scale;
        float halfH = (baseHalfWidth / TEX_ASPECT) * scale;

        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder buffer = tesselator.getBuilder();
        buffer.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
        emitFullQuad(buffer, matrix, halfW, halfH, 1.0F, 1.0F, 1.0F, 1.0F);
        tesselator.end();
    }

    public static boolean hasScannedEntity() {
        return !SCANNED_ENTITIES.isEmpty() || !SCANNED_BLOCKS.isEmpty();
    }

    // auto charge start

    public static void setAutoChargeState(int prevTicks, int ticks, int maxTicks, boolean active) {
        prevAutoChargeTicks = prevTicks;
        autoChargeTicks = ticks;
        autoChargeMax = Math.max(1, maxTicks);
        handGoldenRatioActive = active;
    }

    public static boolean shouldRenderHand(Player player) {
        if ((handGoldenRatioActive || autoChargeTicks > 0)) {
            if (PowerTypes.isUsingPower(player) && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers SGP) {
                return player.getUseItem().getItem() instanceof SteelBallItem;
            }/* else if (PowerTypes.isUsingStand(player) && ((StandUser) player).roundabout$getStandPowers() instanceof PowersTusk PT) {
                return (PT.getAct() == 2 || PT.getAct() == 3) && PT.isCharging();
            }*/
        }

        return false;
    }

    private static float getHandProgress(float partialTick) {
        if (handGoldenRatioActive) {
            return 1.0F;
        }
        return Mth.clamp(Mth.lerp(Mth.frac(partialTick), prevAutoChargeTicks, autoChargeTicks) / (float) autoChargeMax, 0.0F, 1.0F);
    }

    public static void renderOnArm(Player player, PoseStack poseStack, MultiBufferSource bufferSource,
                                   float partialTick, boolean isRight, boolean slim) {
        if (!shouldRenderHand(player) || player != Minecraft.getInstance().player) {
            return;
        }
        int dt = player.tickCount - lastActiveTick;
        if (dt < 0 || dt > 2) {
            return;
        }

        float progress = getHandProgress(partialTick);
        float pad = 0.02F;
        float x0 = isRight ? (slim ? -0.125F : -0.1875F) : -0.0625F;
        float x1 = isRight ? 0.0625F : (slim ? 0.125F : 0.1875F);
        float minX = x0 - pad;
        float maxX = x1 + pad;
        float minZ = -0.125F - pad;
        float maxZ = 0.125F + pad;

        float centerY = 0.44F;
        float halfH = 0.145F;
        float minY = centerY - halfH;
        float maxY = centerY + halfH;

        ResourceLocation texture = GOLDEN_RATIO_FRAMES.get(getFrameIndex(progress));
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(texture));
        PoseStack.Pose pose = poseStack.last();
        Matrix4f matrix = pose.pose();
        Matrix3f normal = pose.normal();

        int side = getCameraFacingSide(matrix, normal, (minX + maxX) * 0.5F, centerY);
        switch (side) {
            case 0 -> {
                emitArmVertex(consumer, matrix, normal, minX, minY, maxZ, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
                emitArmVertex(consumer, matrix, normal, maxX, minY, maxZ, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F);
                emitArmVertex(consumer, matrix, normal, maxX, maxY, maxZ, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F);
                emitArmVertex(consumer, matrix, normal, minX, maxY, maxZ, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F);
            }
            case 1 -> {
                emitArmVertex(consumer, matrix, normal, maxX, minY, minZ, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F);
                emitArmVertex(consumer, matrix, normal, minX, minY, minZ, 1.0F, 0.0F, 0.0F, 0.0F, -1.0F);
                emitArmVertex(consumer, matrix, normal, minX, maxY, minZ, 1.0F, 1.0F, 0.0F, 0.0F, -1.0F);
                emitArmVertex(consumer, matrix, normal, maxX, maxY, minZ, 0.0F, 1.0F, 0.0F, 0.0F, -1.0F);
            }
            case 2 -> {
                emitArmVertex(consumer, matrix, normal, maxX, minY, maxZ, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F);
                emitArmVertex(consumer, matrix, normal, maxX, minY, minZ, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F);
                emitArmVertex(consumer, matrix, normal, maxX, maxY, minZ, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F);
                emitArmVertex(consumer, matrix, normal, maxX, maxY, maxZ, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F);
            }
            case 3 -> {
                emitArmVertex(consumer, matrix, normal, minX, minY, minZ, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F);
                emitArmVertex(consumer, matrix, normal, minX, minY, maxZ, 1.0F, 0.0F, -1.0F, 0.0F, 0.0F);
                emitArmVertex(consumer, matrix, normal, minX, maxY, maxZ, 1.0F, 1.0F, -1.0F, 0.0F, 0.0F);
                emitArmVertex(consumer, matrix, normal, minX, maxY, minZ, 0.0F, 1.0F, -1.0F, 0.0F, 0.0F);
            }
        }
    }

    private static int getCameraFacingSide(Matrix4f matrix, Matrix3f normal, float cx, float cy) {
        Vector3f viewCenter = new Vector3f(cx, cy, 0.0F);
        matrix.transformPosition(viewCenter);
        Vector3f viewNormal = new Vector3f();

        int best = 0;
        float bestDot = -Float.MAX_VALUE;
        for (int i = 0; i < 4; i++) {
            float nx = (i == 2) ? 1.0F : (i == 3 ? -1.0F : 0.0F);
            float nz = (i == 0) ? 1.0F : (i == 1 ? -1.0F : 0.0F);
            viewNormal.set(nx, 0.0F, nz);
            normal.transform(viewNormal);
            float dot = -viewNormal.dot(viewCenter);
            if (dot > bestDot) {
                bestDot = dot;
                best = i;
            }
        }
        return best;
    }

    private static void emitArmVertex(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                                      float x, float y, float z, float u, float v,
                                      float nx, float ny, float nz) {
        consumer.vertex(matrix, x, y, z)
                .color(255, 255, 255, 255)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(LightTexture.FULL_BRIGHT)
                .normal(normal, nx, ny, nz)
                .endVertex();
    }

    // auto charge end
}