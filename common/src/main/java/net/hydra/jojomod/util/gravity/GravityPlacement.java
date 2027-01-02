package net.hydra.jojomod.util.gravity;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public final class GravityPlacement {
    private static final double WALL_CLEARANCE = .002;

    private GravityPlacement() {}

    @Nullable
    public static Vec3 findUprightPosition(Entity entity, Vec3 feet) {
        AABB box = entity.getDimensions(entity.getPose()).makeBoundingBox(feet);
        AABB search = AABB.ofSize(box.getCenter(), 4, 4, 4);
        Vec3 offset = findOffset(entity, box, search, false);
        return offset == null ? null : feet.add(offset);
    }

    @Nullable
    public static Vec3 findPilotPosition(Entity entity, Vec3 feet, Direction gravity) {
        AABB upright = entity.getDimensions(entity.getPose()).makeBoundingBox(Vec3.ZERO);
        AABB box = RotationUtil.boxPlayerToWorld(upright, gravity).move(feet).inflate(WALL_CLEARANCE);
        Vec3 direction = Vec3.atLowerCornerOf(gravity.getNormal());
        Vec3 away = direction.scale(-1.2);
        AABB search = AABB.ofSize(box.getCenter(), 2.4, 2.4, 2.4).expandTowards(away);
        Vec3 offset = findOffset(entity, box, search, true);
        if (offset == null) return null;
        Vec3 position = feet.add(offset);
        if (!gravity.getAxis().isHorizontal()) return position;

        // Stop just short of the wall so the rotated hitbox can slide along it
        AABB moved = box.move(offset);
        double reach = 1.25;
        int sign = gravity.getAxisDirection().getStep();
        double distance = Shapes.collide(gravity.getAxis(), moved,
                entity.level().getBlockCollisions(entity, moved.expandTowards(direction.scale(reach))), reach * sign);
        if (Math.abs(distance) >= reach) return null;
        Vec3 step = direction.scale(Math.abs(distance));
        return isClear(entity.level(), entity, moved.move(step).deflate(WALL_CLEARANCE), true)
                ? position.add(step) : null;
    }

    @Nullable
    private static Vec3 findOffset(Entity entity, AABB box, AABB search, boolean checkEntities) {
        Level level = entity.level();
        if (isClear(level, entity, box, checkEntities)) return Vec3.ZERO;

        double width = box.getXsize() + 1.0E-5;
        double height = box.getYsize() + 1.0E-5;
        double depth = box.getZsize() + 1.0E-5;
        Vec3 center = box.getCenter();
        VoxelShape candidates = Shapes.create(search);
        if (checkEntities) {
            // Vanilla's search subtracts block collisions only
            AABB region = search.inflate(width / 2, height / 2, depth / 2);
            for (VoxelShape collision : level.getEntityCollisions(entity, region)) {
                for (AABB obstacle : collision.toAabbs()) {
                    VoxelShape occupied = Shapes.create(obstacle.inflate(width / 2, height / 2, depth / 2));
                    candidates = Shapes.joinUnoptimized(candidates, occupied, BooleanOp.ONLY_FIRST);
                }
            }
        }
        return level.findFreePosition(entity, candidates, center, width, height, depth)
                .map(point -> point.subtract(center))
                .filter(offset -> isClear(level, entity, box.move(offset), checkEntities))
                .orElse(null);
    }

    private static boolean isClear(Level level, Entity entity, AABB box, boolean checkEntities) {
        return checkEntities ? level.noCollision(entity, box)
                : !level.getBlockCollisions(entity, box).iterator().hasNext();
    }
}
