package net.hydra.jojomod.client.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.objects.ZipperEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ZipperRenderer extends EntityRenderer<ZipperEntity> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(Roundabout.MOD_ID,
            "textures/entity/zipper_animated.png");

    private static final int SEGMENTS = 16;
    private static final int DIMENSION_FRAME_COUNT = 29;

    private static final int DIMENSION_FRAME_HEIGHT = 16;
    private static final int DIMENSION_CONTENT_HEIGHT = 16;
    private static final float TOOTH_WIDTH = 0.06F;

    public ZipperRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(ZipperEntity entity) {
        return TEXTURE;
    }

    @Override
    public boolean shouldRender(ZipperEntity entity, Frustum frustum,
                                double cameraX, double cameraY, double cameraZ) {
        if (entity.getState() == ZipperEntity.STATE_HIDING
                || entity.isHiddenFromLocalPlayer()
                || entity.isArtHidden()) {
            return false;
        }
        return super.shouldRender(entity, frustum, cameraX, cameraY, cameraZ);
    }

    @Override
    public void render(ZipperEntity entity, float yaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int light) {
        int state = entity.getState();
        if (state == ZipperEntity.STATE_HIDING
                || entity.isHiddenFromLocalPlayer()) {
            return;
        }
        if (entity.isArtHidden()) {
            return;
        }
        float rawAge = entity.tickCount - entity.getStateStart() + partialTicks;
        if (entity.isHollow() && state == ZipperEntity.STATE_CLOSING) {
            rawAge = Math.max(0.0F, rawAge - ZipperEntity.REJOIN_TICKS);
        }
        if (state == ZipperEntity.STATE_MINING && rawAge < 0.0F) {
            return;
        }
        float age = Math.max(0.0F, rawAge);
        float open;
        float baseMaxHalf = 0.28F;
        switch (state) {
            case ZipperEntity.STATE_TUNNEL -> {
                open = 1.0F;
                baseMaxHalf = 0.40F;
            }
            case ZipperEntity.STATE_NEUTRAL -> open = 0.0F;
            case ZipperEntity.STATE_OPENING -> open = Mth.clamp(age / ZipperEntity.OPEN_ANIM_TICKS, 0.0F, 1.0F);

            case ZipperEntity.STATE_CLOSING -> open = 1.0F;
            case ZipperEntity.STATE_STORAGE -> open = 0.0F;
            case ZipperEntity.STATE_LATCH_ARMING, ZipperEntity.STATE_LATCH_READY,
                 ZipperEntity.STATE_LATCH_RIDING, ZipperEntity.STATE_LATCH_RETRACTING -> open = 0.0F;
            default -> open = Mth.clamp(age / ZipperEntity.OPEN_ANIM_TICKS, 0.0F, 1.0F);
        }
        open = open * open * (3.0F - 2.0F * open);

        Direction face = entity.getFace();
        boolean flat = face.getAxis() == Direction.Axis.Y && entity.getVehicle() == null;
        boolean storageSprite = state == ZipperEntity.STATE_MINING;
        float baseLength = 1.0F;
        float baseHalfWidth = storageSprite ? baseLength / 6.0F : 0.5F;
        ZipperEntity.MergeRenderLayout layout = new ZipperEntity.MergeRenderLayout(
                0.0F, 0.0F, baseHalfWidth * 2.0F, baseLength, 0.0F);
        float length = layout.length();
        float widthScale = 1.0F;
        float lengthScale = 1.0F;
        Entity vehicle = entity.getVehicle();

        poseStack.pushPose();
        if (flat) {
            poseStack.mulPose(Axis.XP.rotationDegrees(face == Direction.UP ? -90.0F : 90.0F));
        } else if (vehicle instanceof LivingEntity mount) {
            poseStack.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(partialTicks, mount.yBodyRotO, mount.yBodyRot)));
            poseStack.translate(0.0F, 0.0F, mount.getBbWidth() * 0.5F + 0.02F);
        } else {
            float angle = (float) Math.toDegrees(Math.atan2(face.getStepX(), face.getStepZ()));
            poseStack.mulPose(Axis.YP.rotationDegrees(angle));
        }
        // Keep corner-connected zippers on their own block faces. A single planar
        // bridge across two perpendicular faces produced a diagonal smear at
        // wall/floor junctions; the zippers still share the same opening group.
        int dimensionFrame = ((int) ((entity.tickCount + partialTicks) / 2.0F)) % DIMENSION_FRAME_COUNT;
        boolean unzipSurface = state == ZipperEntity.STATE_NEUTRAL || state == ZipperEntity.STATE_OPENING
                || state == ZipperEntity.STATE_TUNNEL || state == ZipperEntity.STATE_CLOSING;
        if (vehicle == null && !entity.isMini() && unzipSurface) {
            float openedAmount = switch (state) {
                case ZipperEntity.STATE_TUNNEL -> 1.0F;
                case ZipperEntity.STATE_OPENING -> open;
                case ZipperEntity.STATE_CLOSING -> 1.0F
                        - Mth.clamp(age / ZipperEntity.CLOSE_ANIM_TICKS, 0.0F, 1.0F);
                default -> 0.0F;
            };
            renderSurfaceAutoTile(entity, poseStack, buffer, light, openedAmount, partialTicks);
            poseStack.popPose();
            super.render(entity, yaw, partialTicks, poseStack, buffer, light);
            return;
        }
        poseStack.mulPose(Axis.ZP.rotationDegrees(layout.rotationDegrees()));
        poseStack.translate(layout.centerX(), layout.centerY() - length / 2.0F, 0.0F);

        SpriteFrame spriteFrame = getSpriteFrame(entity, state, age, open, partialTicks);
        if (spriteFrame != null) {
            VertexConsumer spriteConsumer = ZipperSpriteAtlas.buffer(buffer, spriteFrame.sprite());
            ZipperSpriteAtlas.draw(spriteConsumer, poseStack.last(), spriteFrame.sprite(), spriteFrame.frame(),
                    -layout.width() / 2.0F, 0.0F, layout.width() / 2.0F, length,
                    0.025F, light);
            if (entity.isMini() && state != ZipperEntity.STATE_MINING) {
                float hardwareOpen = switch (state) {
                    case ZipperEntity.STATE_CLOSING, ZipperEntity.STATE_LATCH_RETRACTING ->
                            1.0F - Mth.clamp(age / ZipperEntity.CLOSE_ANIM_TICKS, 0.0F, 1.0F);
                    case ZipperEntity.STATE_LATCH_ARMING ->
                            Mth.clamp(age / ZipperEntity.LATCH_ARM_TICKS, 0.0F, 1.0F);
                    case ZipperEntity.STATE_LATCH_READY, ZipperEntity.STATE_LATCH_RIDING,
                         ZipperEntity.STATE_TUNNEL -> 1.0F;
                    default -> open;
                };
                poseStack.pushPose();
                poseStack.translate(0.0F, length * 0.5F, 0.0F);
                ZipperHardwareModel.render(poseStack, buffer, entity.getSurfaceTileConnectionMask(), hardwareOpen,
                        entity.tickCount + partialTicks, light);
                poseStack.popPose();
            }
            poseStack.popPose();
            super.render(entity, yaw, partialTicks, poseStack, buffer, light);
            return;
        }

        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        PoseStack.Pose pose = poseStack.last();
        Matrix4f matrix = pose.pose();
        Matrix3f normal = pose.normal();

        float dimensionZ = 0.005F;
        float teethZ = 0.02F;
        float sliderZ = 0.03F;
        float maxHalf = baseMaxHalf * widthScale;
        float toothWidth = TOOTH_WIDTH * widthScale;
        float segment = length / SEGMENTS;
        for (int i = 0; i < SEGMENTS; i++) {
            float y0 = i * segment;
            float y1 = y0 + segment;
            float lens = (float) Math.pow(Math.sin(Math.PI * (i + 0.5D) / SEGMENTS), 0.8D);
            float segmentOpen = state == ZipperEntity.STATE_CLOSING
                    ? closingSegmentOpen(age, SEGMENTS - 1 - i, SEGMENTS) : open;
            float gap = maxHalf * segmentOpen * lens;

            if (gap > 0.001F) {
                quad(consumer, matrix, normal, -gap, y0, gap, y1, dimensionZ,
                        0, dimensionFrame, light);
            }
            quad(consumer, matrix, normal, -gap - toothWidth, y0, -gap, y1, teethZ, 2, dimensionFrame, light);
            quad(consumer, matrix, normal, gap, y0, gap + toothWidth, y1, teethZ, 2, dimensionFrame, light);
        }
        float closeProgress = state == ZipperEntity.STATE_CLOSING
                ? Mth.clamp(age / ZipperEntity.CLOSE_ANIM_TICKS, 0.0F, 1.0F) : 0.0F;
        float sliderY = length - 0.22F * lengthScale
                - (length - 0.44F * lengthScale) * closeProgress;
        quad(consumer, matrix, normal, -0.07F * widthScale, sliderY, 0.07F * widthScale,
                sliderY + 0.14F * lengthScale,
                sliderZ, 3, dimensionFrame, light);
        quad(consumer, matrix, normal, -0.04F * widthScale, sliderY - 0.12F * lengthScale,
                0.04F * widthScale, sliderY,
                sliderZ, 3, dimensionFrame, light);

        poseStack.popPose();
        super.render(entity, yaw, partialTicks, poseStack, buffer, light);
    }

    private static SpriteFrame getSpriteFrame(ZipperEntity entity, int state, float age,
                                              float open, float partialTicks) {
        if (state == ZipperEntity.STATE_NEUTRAL) {
            return new SpriteFrame(ZipperSpriteAtlas.UNZIP_SMALL_OPEN, 0);
        }
        if (state == ZipperEntity.STATE_LATCH_ARMING) {
            float progress = Mth.clamp(age / ZipperEntity.LATCH_ARM_TICKS, 0.0F, 1.0F);
            return new SpriteFrame(ZipperSpriteAtlas.UNZIP_SMALL_OPEN,
                    ZipperSpriteAtlas.frameAtProgress(progress, ZipperSpriteAtlas.UNZIP_SMALL_OPEN));
        }
        if (state == ZipperEntity.STATE_LATCH_READY || state == ZipperEntity.STATE_LATCH_RIDING) {
            return new SpriteFrame(ZipperSpriteAtlas.UNZIP_SMALL_OPEN,
                    ZipperSpriteAtlas.UNZIP_SMALL_OPEN.frameCount() - 1);
        }
        if (state == ZipperEntity.STATE_LATCH_RETRACTING) {
            float progress = Mth.clamp(age / ZipperEntity.CLOSE_ANIM_TICKS, 0.0F, 1.0F);
            return new SpriteFrame(ZipperSpriteAtlas.UNZIP_SMALL_CLOSE,
                    ZipperSpriteAtlas.frameAtProgress(progress, ZipperSpriteAtlas.UNZIP_SMALL_CLOSE));
        }
        if (state == ZipperEntity.STATE_OPENING) {
            return new SpriteFrame(ZipperSpriteAtlas.UNZIP_SMALL_OPEN,
                    ZipperSpriteAtlas.frameAtProgress(open, ZipperSpriteAtlas.UNZIP_SMALL_OPEN));
        }
        if (state == ZipperEntity.STATE_TUNNEL) {
            return new SpriteFrame(ZipperSpriteAtlas.DIMENSION_SMALL_LOOP,
                    ZipperSpriteAtlas.loopFrame(entity.tickCount, partialTicks,
                            ZipperSpriteAtlas.DIMENSION_SMALL_LOOP, 2));
        }
        if (state == ZipperEntity.STATE_CLOSING) {
            float progress = Mth.clamp(age / ZipperEntity.CLOSE_ANIM_TICKS, 0.0F, 1.0F);
            return new SpriteFrame(ZipperSpriteAtlas.UNZIP_SMALL_CLOSE,
                    ZipperSpriteAtlas.frameAtProgress(progress, ZipperSpriteAtlas.UNZIP_SMALL_CLOSE));
        }
        if (state == ZipperEntity.STATE_MINING) {
            if (age < ZipperEntity.OPEN_ANIM_TICKS) {
                float progress = Mth.clamp(age / ZipperEntity.OPEN_ANIM_TICKS, 0.0F, 1.0F);
                return new SpriteFrame(ZipperSpriteAtlas.STORAGE_OPEN,
                        ZipperSpriteAtlas.frameAtProgress(progress, ZipperSpriteAtlas.STORAGE_OPEN));
            }
            return new SpriteFrame(ZipperSpriteAtlas.STORAGE_IDLE, 0);
        }
        return null;
    }

    private static void renderSurfaceAutoTile(ZipperEntity entity, PoseStack poseStack,
                                              MultiBufferSource buffers, int light, float openedAmount,
                                              float partialTicks) {
        int connectionMask = entity.getSurfaceTileConnectionMask();
        int frame = ZipperSpriteAtlas.zipperTileFrame(connectionMask);
        float progress = Mth.clamp(openedAmount, 0.0F, 1.0F);
        if (progress <= 0.001F) {
            ZipperSpriteAtlas.Sprite sprite = ZipperSpriteAtlas.ZIPPER_TILES_CLOSED;
            ZipperSpriteAtlas.draw(ZipperSpriteAtlas.buffer(buffers, sprite), poseStack.last(), sprite, frame,
                    -0.5F, -0.5F, 0.5F, 0.5F, 0.025F, light);
        } else if (progress >= 0.999F) {
            ZipperSpriteAtlas.Sprite sprite = ZipperSpriteAtlas.ZIPPER_TILES_OPEN;
            ZipperSpriteAtlas.draw(ZipperSpriteAtlas.buffer(buffers, sprite), poseStack.last(), sprite, frame,
                    -0.5F, -0.5F, 0.5F, 0.5F, 0.025F, light);
        } else {
            ZipperSpriteAtlas.Sprite closed = ZipperSpriteAtlas.ZIPPER_TILES_CLOSED;
            ZipperSpriteAtlas.Sprite opened = ZipperSpriteAtlas.ZIPPER_TILES_OPEN;
            int openAlpha = Mth.clamp(Math.round(progress * 255.0F), 0, 255);
            int closedAlpha = 255 - openAlpha;
            ZipperSpriteAtlas.drawAlpha(ZipperSpriteAtlas.translucentBuffer(buffers, closed),
                    poseStack.last(), closed, frame, -0.5F, -0.5F, 0.5F, 0.5F,
                    0.024F, light, closedAlpha);
            ZipperSpriteAtlas.drawAlpha(ZipperSpriteAtlas.translucentBuffer(buffers, opened),
                    poseStack.last(), opened, frame, -0.5F, -0.5F, 0.5F, 0.5F,
                    0.025F, light, openAlpha);
        }
        // Add a shallow, animated metal tooth mesh above the existing auto-tile art.
        // Shared render types batch the geometry; no extra entities or per-frame model objects are created.
        ZipperHardwareModel.render(poseStack, buffers, connectionMask, progress,
                entity.tickCount + partialTicks, light);
    }

    private static void renderSurfacePath(List<ZipperEntity.ZipperPathCell> path, float open, int state,
                                          float closeAge, int tick, float partialTicks, int light,
                                          PoseStack poseStack, MultiBufferSource buffers) {
        Set<ZipperEntity.ZipperPathCell> cells = new HashSet<>(path);
        List<ZipperEntity.ZipperPathCell> ordered = new ArrayList<>(cells);
        ordered.sort(ZipperRenderer::comparePathCells);

        if (isThreeBlockLine(ordered)) {
            ZipperSpriteAtlas.Sprite sprite;
            int frame;
            if (closeAge >= 0.0F) {
                sprite = ZipperSpriteAtlas.UNZIP_BIG_CLOSE;
                float progress = 1.0F - Mth.clamp(closeAge / ZipperEntity.CLOSE_ANIM_TICKS, 0.0F, 1.0F);
                frame = ZipperSpriteAtlas.frameAtProgress(progress, sprite);
            } else if (state == ZipperEntity.STATE_TUNNEL) {
                sprite = ZipperSpriteAtlas.DIMENSION_BIG_LOOP;
                frame = ZipperSpriteAtlas.loopFrame(tick, partialTicks, sprite, 2);
            } else {
                sprite = ZipperSpriteAtlas.UNZIP_BIG_OPEN;
                frame = ZipperSpriteAtlas.frameAtProgress(open, sprite);
            }
            double centerU = ordered.stream().mapToInt(ZipperEntity.ZipperPathCell::u).average().orElse(0.0D);
            double centerV = ordered.stream().mapToInt(ZipperEntity.ZipperPathCell::v).average().orElse(0.0D);
            ZipperEntity.ZipperPathCell a = ordered.get(0);
            ZipperEntity.ZipperPathCell b = ordered.get(1);
            float angle = (float) Math.toDegrees(Math.atan2(-(b.u() - a.u()), b.v() - a.v()));
            poseStack.pushPose();
            poseStack.translate(centerU, centerV, 0.0D);
            poseStack.mulPose(Axis.ZP.rotationDegrees(angle));
            VertexConsumer consumer = ZipperSpriteAtlas.buffer(buffers, sprite);
            ZipperSpriteAtlas.draw(consumer, poseStack.last(), sprite, frame,
                    -0.5F, -1.5F, 0.5F, 1.5F, 0.025F, light);
            poseStack.popPose();
            return;
        }

        // Short or bent paths keep one square sprite centered on each zipper block.
        for (int index = 0; index < ordered.size(); index++) {
            ZipperEntity.ZipperPathCell cell = ordered.get(index);
            ZipperEntity.ZipperPathCell neighbor = null;
            for (int[] direction : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                ZipperEntity.ZipperPathCell candidate = new ZipperEntity.ZipperPathCell(
                        cell.u() + direction[0], cell.v() + direction[1]);
                if (cells.contains(candidate) && (neighbor == null
                        || comparePathCells(candidate, neighbor) < 0)) {
                    neighbor = candidate;
                }
            }

            float tileOpen = closeAge < 0.0F ? open : closingSegmentOpen(closeAge, index, ordered.size());
            float angle = neighbor == null ? 0.0F
                    : (float) Math.toDegrees(Math.atan2(-(neighbor.u() - cell.u()), neighbor.v() - cell.v()));
            ZipperSpriteAtlas.Sprite sprite;
            int spriteFrame;
            if (closeAge >= 0.0F) {
                sprite = ZipperSpriteAtlas.UNZIP_SMALL_CLOSE;
                spriteFrame = ZipperSpriteAtlas.frameAtProgress(1.0F - tileOpen, sprite);
            } else if (state == ZipperEntity.STATE_TUNNEL) {
                sprite = ZipperSpriteAtlas.DIMENSION_SMALL_LOOP;
                spriteFrame = ZipperSpriteAtlas.loopFrame(tick + index, partialTicks, sprite, 2);
            } else {
                sprite = ZipperSpriteAtlas.UNZIP_SMALL_OPEN;
                spriteFrame = ZipperSpriteAtlas.frameAtProgress(tileOpen, sprite);
            }

            poseStack.pushPose();
            poseStack.translate(cell.u(), cell.v(), 0.0F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(angle));
            VertexConsumer consumer = ZipperSpriteAtlas.buffer(buffers, sprite);
            ZipperSpriteAtlas.draw(consumer, poseStack.last(), sprite, spriteFrame,
                    -0.5F, -0.5F, 0.5F, 0.5F, 0.025F, light);
            poseStack.popPose();
        }
    }

    private static boolean isThreeBlockLine(List<ZipperEntity.ZipperPathCell> cells) {
        if (cells.size() != 3) return false;
        int minU = cells.stream().mapToInt(ZipperEntity.ZipperPathCell::u).min().orElse(0);
        int maxU = cells.stream().mapToInt(ZipperEntity.ZipperPathCell::u).max().orElse(0);
        int minV = cells.stream().mapToInt(ZipperEntity.ZipperPathCell::v).min().orElse(0);
        int maxV = cells.stream().mapToInt(ZipperEntity.ZipperPathCell::v).max().orElse(0);
        return (minU == maxU && maxV - minV == 2) || (minV == maxV && maxU - minU == 2);
    }

    /** Draws a short continuation on each face where a zipper wraps onto a corner. */
    private static void renderCrossFaceLinks(ZipperEntity entity, int state, float age, float open,
                                             PoseStack poseStack, MultiBufferSource buffers, int light) {
        Direction face = entity.getFace();
        Vec3 normal = new Vec3(face.getStepX(), face.getStepY(), face.getStepZ());
        ZipperSpriteAtlas.Sprite sprite = state == ZipperEntity.STATE_CLOSING
                ? ZipperSpriteAtlas.UNZIP_SMALL_CLOSE : ZipperSpriteAtlas.UNZIP_SMALL_OPEN;
        int frame = state == ZipperEntity.STATE_CLOSING
                ? ZipperSpriteAtlas.frameAtProgress(Mth.clamp(age / ZipperEntity.CLOSE_ANIM_TICKS,
                0.0F, 1.0F), sprite)
                : ZipperSpriteAtlas.frameAtProgress(open, sprite);

        for (ZipperEntity neighbor : entity.getConnectedZippers()) {
            if (neighbor.getId() < entity.getId()) continue;
            Direction otherFace = neighbor.getFace();
            if (otherFace.getAxis() == face.getAxis()) continue;
            BlockPos a = entity.getAnchor();
            BlockPos b = neighbor.getAnchor();
            int maxBlockDelta = Math.max(Math.max(Math.abs(a.getX() - b.getX()),
                    Math.abs(a.getY() - b.getY())), Math.abs(a.getZ() - b.getZ()));
            if (maxBlockDelta > 1) continue;

            Vec3 between = neighbor.computeSurfacePos().subtract(entity.computeSurfacePos());
            Vec3 planar = between.subtract(normal.scale(between.dot(normal)));
            double localX;
            double localY;
            if (face.getAxis() == Direction.Axis.Y) {
                localX = planar.x;
                localY = planar.z * (face == Direction.UP ? -1.0D : 1.0D);
            } else {
                Direction tangent = face.getCounterClockWise();
                localX = planar.x * tangent.getStepX() + planar.z * tangent.getStepZ();
                localY = planar.y;
            }
            double length = Math.sqrt(localX * localX + localY * localY);
            if (length < 0.08D || length > 1.1D) continue;

            poseStack.pushPose();
            poseStack.translate(localX * 0.5D, localY * 0.5D, 0.035D);
            poseStack.mulPose(Axis.ZP.rotationDegrees((float) Math.toDegrees(Math.atan2(-localX, localY))));
            float halfLength = (float) length * 0.5F;
            VertexConsumer consumer = ZipperSpriteAtlas.buffer(buffers, sprite);
            ZipperSpriteAtlas.draw(consumer, poseStack.last(), sprite, frame,
                    -0.055F, -halfLength, 0.055F, halfLength, 0.0F, light);
            poseStack.popPose();
        }
    }

    private static float closingSegmentOpen(float age, int index, int count) {
        if (count <= 0) {
            return 0.0F;
        }
        float slot = age / ZipperEntity.CLOSE_ANIM_TICKS * count - index;
        float amount = 1.0F - Mth.clamp(slot, 0.0F, 1.0F);
        return amount * amount * (3.0F - 2.0F * amount);
    }

    private record SpriteFrame(ZipperSpriteAtlas.Sprite sprite, int frame) {}

    private static int comparePathCells(ZipperEntity.ZipperPathCell first,
                                        ZipperEntity.ZipperPathCell second) {
        int uComparison = Integer.compare(first.u(), second.u());
        return uComparison != 0 ? uComparison : Integer.compare(first.v(), second.v());
    }

    private static void quad(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                             float x0, float y0, float x1, float y1, float z,
                             int cell, int frame, int light) {
        float u0 = cell * 0.25F;
        float u1 = u0 + 0.25F;
        float frameTop = (frame * DIMENSION_FRAME_HEIGHT + 1.0F) /
                (DIMENSION_FRAME_COUNT * DIMENSION_FRAME_HEIGHT);
        float frameBottom = (frame * DIMENSION_FRAME_HEIGHT + 1.0F + DIMENSION_CONTENT_HEIGHT) /
                (DIMENSION_FRAME_COUNT * DIMENSION_FRAME_HEIGHT);
        vertex(consumer, matrix, normal, x0, y0, z, u0, frameBottom, light);
        vertex(consumer, matrix, normal, x1, y0, z, u1, frameBottom, light);
        vertex(consumer, matrix, normal, x1, y1, z, u1, frameTop, light);
        vertex(consumer, matrix, normal, x0, y1, z, u0, frameTop, light);
    }

    private static void vertex(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal,
                               float x, float y, float z, float u, float v, int light) {
        consumer.vertex(matrix, x, y, z)
                .color(255, 255, 255, 255)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normal, 0.0F, 0.0F, 1.0F)
                .endVertex();
    }
}
