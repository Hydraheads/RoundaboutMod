package net.hydra.jojomod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.LongTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

final class SaplingSoulTrail {
    private static final int SEARCH_MARGIN = 12;
    private static final double STEP = 0.19;
    @Nullable
    private final UUID killer;
    private final List<BlockPos> path;
    private final boolean throughBlocks;
    private int next = 1;
    private double progress;

    private SaplingSoulTrail(@Nullable UUID killer, List<BlockPos> path, boolean throughBlocks) {
        this.killer = killer;
        this.path = path;
        this.throughBlocks = throughBlocks;
    }

    static SaplingSoulTrail create(ServerLevel level, BlockPos source, BlockPos target, @Nullable UUID killer) {
        Route initial = new Route(level, source, target);
        BlockPos start = !initial.clear(source) && initial.clear(source.above()) ? source.above() : source;
        BlockPos ground = start;
        while (!ground.equals(target) && initial.clear(ground.below())) {
            ground = ground.below();
        }
        Route route = new Route(level, ground, target);
        List<BlockPos> path = route.straight();
        if (path.isEmpty()) {
            path = route.around();
        }
        if (path.isEmpty()) {
            // The soul can pass through blocks if neither route reaches the egg
            return new SaplingSoulTrail(killer, List.of(source, target), true);
        }
        if (!start.equals(ground)) {
            path.add(0, start);
        }
        return new SaplingSoulTrail(killer, path, false);
    }

    @Nullable
    UUID killer() {
        return killer;
    }

    boolean advance(ServerLevel level) {
        for (int sample = 0; sample < 2 && next < path.size(); sample++) {
            BlockPos from = path.get(next - 1);
            BlockPos to = path.get(next);
            if (!level.isLoaded(from) || !level.isLoaded(to)) {
                return false;
            }
            Vec3 start = surfaceWaypoint(level, next - 1);
            Vec3 end = surfaceWaypoint(level, next);
            double length = start.distanceTo(end);
            progress += STEP;
            Vec3 point = start.lerp(end, length == 0 ? 1 : Math.min(1, progress / length));
            BlockPos floor = BlockPos.containing(point.x, from.getY() - 1, point.z);
            if (!throughBlocks && from.getY() == to.getY()) {
                point = followSurface(level, point, floor);
            }
            BlockState surface = level.isLoaded(floor) ? level.getBlockState(floor) : Blocks.AIR.defaultBlockState();
            if (surface.isAir()) {
                surface = Blocks.DIRT.defaultBlockState();
            }
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, surface),
                    point.x, point.y + 0.07, point.z, 0, 0, -0.12, 0, 1);
            if (progress >= length) {
                progress -= length;
                next++;
            }
        }
        return next >= path.size();
    }

    private Vec3 surfaceWaypoint(ServerLevel level, int index) {
        BlockPos cell = path.get(index);
        Vec3 point = Vec3.atBottomCenterOf(cell);
        if (throughBlocks) {
            return point;
        }
        Vec3 surface = followSurface(level, point, cell.below());
        if (surface.y != point.y || index == 0 || index + 1 >= path.size()) {
            return surface;
        }
        BlockPos previous = path.get(index - 1);
        BlockPos following = path.get(index + 1);
        if (previous.getY() < cell.getY() && following.getY() == cell.getY()) {
            // Match the next block's surface height when stepping onto a slab
            Vec3 nextSurface = followSurface(level, Vec3.atBottomCenterOf(following), following.below());
            return point.with(Direction.Axis.Y, nextSurface.y);
        }
        return surface;
    }

    private static Vec3 followSurface(ServerLevel level, Vec3 point, BlockPos floor) {
        if (!level.isLoaded(floor)) {
            return point;
        }
        double x = point.x - floor.getX();
        double z = point.z - floor.getZ();
        double top = Double.NEGATIVE_INFINITY;
        for (AABB box : level.getBlockState(floor).getCollisionShape(level, floor).toAabbs()) {
            if (x >= box.minX && x <= box.maxX && z >= box.minZ && z <= box.maxZ) {
                top = Math.max(top, box.maxY);
            }
        }
        return Double.isFinite(top) ? new Vec3(point.x, floor.getY() + top, point.z) : point;
    }

    CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        if (killer != null) {
            tag.putUUID("Killer", killer);
        }
        tag.putBoolean("ThroughBlocks", throughBlocks);
        ListTag route = new ListTag();
        for (BlockPos pos : path) {
            route.add(LongTag.valueOf(pos.asLong()));
        }
        tag.put("Path", route);
        tag.putInt("Next", next);
        tag.putDouble("Progress", progress);
        return tag;
    }

    static SaplingSoulTrail load(CompoundTag tag) {
        List<BlockPos> path = new ArrayList<>();
        for (Tag pos : tag.getList("Path", Tag.TAG_LONG)) {
            path.add(BlockPos.of(((LongTag) pos).getAsLong()));
        }
        UUID killer = tag.hasUUID("Killer") ? tag.getUUID("Killer") : null;
        SaplingSoulTrail trail = new SaplingSoulTrail(killer, path, tag.getBoolean("ThroughBlocks"));
        trail.next = Math.max(1, tag.getInt("Next"));
        trail.progress = Math.max(0, tag.getDouble("Progress"));
        return trail;
    }

    private record Route(ServerLevel level, BlockPos source, BlockPos goal) {
        private List<BlockPos> straight() {
            BlockPos pos = source;
            List<BlockPos> path = new ArrayList<>();
            path.add(pos);
            while (pos.getX() != goal.getX() || pos.getZ() != goal.getZ()) {
                int dx = goal.getX() - pos.getX();
                int dz = goal.getZ() - pos.getZ();
                Direction x = dx > 0 ? Direction.EAST : Direction.WEST;
                Direction z = dz > 0 ? Direction.SOUTH : Direction.NORTH;
                Step eastWest = dx == 0 ? null : step(pos, x);
                Step northSouth = dz == 0 ? null : step(pos, z);
                Step step = eastWest;
                if (step == null || northSouth != null && deviation(northSouth.end()) < deviation(step.end())) {
                    step = northSouth;
                }
                if (step == null) {
                    return List.of();
                }
                step.append(path, pos);
                pos = step.end();
            }
            if (!pos.equals(goal)) {
                return List.of();
            }
            return path;
        }

        private long deviation(BlockPos pos) {
            return Math.abs((long) (pos.getX() - source.getX()) * (goal.getZ() - source.getZ())
                    - (long) (pos.getZ() - source.getZ()) * (goal.getX() - source.getX()));
        }

        private List<BlockPos> around() {
            ArrayDeque<BlockPos> open = new ArrayDeque<>();
            Map<BlockPos, Step> parents = new HashMap<>();
            open.add(source);
            parents.put(source, null);
            while (!open.isEmpty()) {
                BlockPos pos = open.removeFirst();
                if (pos.equals(goal)) {
                    ArrayDeque<Step> steps = new ArrayDeque<>();
                    for (Step step = parents.get(pos); step != null; step = parents.get(step.start())) {
                        steps.addFirst(step);
                    }
                    List<BlockPos> path = new ArrayList<>();
                    path.add(source);
                    for (Step step : steps) {
                        step.append(path, step.start());
                    }
                    return path;
                }
                for (Direction direction : Direction.Plane.HORIZONTAL) {
                    Step step = step(pos, direction);
                    if (step != null && !parents.containsKey(step.end())) {
                        parents.put(step.end(), step);
                        open.addLast(step.end());
                    }
                }
            }
            return List.of();
        }

        private Step step(BlockPos start, Direction direction) {
            BlockPos edge = start;
            BlockPos next = edge.relative(direction);
            while (inBounds(next) && !clear(next)) {
                edge = edge.above();
                if (!clear(edge)) {
                    return null;
                }
                next = edge.relative(direction);
            }
            if (!clear(next)) {
                return null;
            }
            BlockPos end = next;
            while (!end.equals(goal) && clear(end.below())) {
                end = end.below();
            }
            if (!end.equals(goal) && !inBounds(end.below())) {
                return null;
            }
            return new Step(start, edge, next, end);
        }

        private boolean inBounds(BlockPos pos) {
            return pos.getX() >= Math.min(source.getX(), goal.getX()) - SEARCH_MARGIN
                    && pos.getX() <= Math.max(source.getX(), goal.getX()) + SEARCH_MARGIN
                    && pos.getZ() >= Math.min(source.getZ(), goal.getZ()) - SEARCH_MARGIN
                    && pos.getZ() <= Math.max(source.getZ(), goal.getZ()) + SEARCH_MARGIN
                    && pos.getY() >= Math.max(level.getMinBuildHeight(), Math.min(source.getY(), goal.getY()) - SEARCH_MARGIN)
                    && pos.getY() <= Math.min(level.getMaxBuildHeight() - 1, Math.max(source.getY(), goal.getY()) + SEARCH_MARGIN)
                    && level.isLoaded(pos);
        }

        private boolean clear(BlockPos pos) {
            return inBounds(pos) && (pos.equals(goal) || level.getBlockState(pos).getCollisionShape(level, pos).isEmpty());
        }
    }

    private record Step(BlockPos start, BlockPos edge, BlockPos across, BlockPos end) {
        private void append(List<BlockPos> path, BlockPos from) {
            if (!from.equals(edge)) {
                path.add(edge);
            }
            path.add(across);
            if (!across.equals(end)) {
                path.add(end);
            }
        }
    }
}
