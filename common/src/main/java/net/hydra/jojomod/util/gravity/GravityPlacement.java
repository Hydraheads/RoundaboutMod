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
    private GravityPlacement() {}

    @Nullable
    public static Vec3 findUprightPosition(Entity entity, Vec3 feet) {
        AABB box = entity.getDimensions(entity.getPose()).makeBoundingBox(feet);
        AABB search = AABB.ofSize(box.getCenter(), 4, 4, 4);
        Vec3 offset = findOffset(entity, box, search, false);
        return offset == null ? null : feet.add(offset);
    }

    public static boolean settle(Entity entity, Vec3 feet, Direction gravity) {
        AABB box = entity.getBoundingBox().move(feet.subtract(entity.position())).deflate(.001);
        Vec3 away = Vec3.atLowerCornerOf(gravity.getOpposite().getNormal()).scale(1.2);
        AABB search = AABB.ofSize(box.getCenter(), 2.4, 2.4, 2.4).expandTowards(away);
        Vec3 offset = findOffset(entity, box, search, true);
        if (offset == null) return false;
        entity.setPos(feet.add(offset));
        return true;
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
