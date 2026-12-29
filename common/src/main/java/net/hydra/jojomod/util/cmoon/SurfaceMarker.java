package net.hydra.jojomod.util.cmoon;

import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class SurfaceMarker {
    public static final double OFFSET = .005;
    private SurfaceMarker() {}

    public static Vec3 anchor(AABB shape, Direction face) {
        double x = (shape.minX + shape.maxX) * .5;
        double y = (shape.minY + shape.maxY) * .5;
        double z = (shape.minZ + shape.maxZ) * .5;
        return switch (face) {
            case UP -> new Vec3(x, shape.maxY + OFFSET, z);
            case DOWN -> new Vec3(x, shape.minY - OFFSET, z);
            case EAST -> new Vec3(shape.maxX + OFFSET, y, z);
            case WEST -> new Vec3(shape.minX - OFFSET, y, z);
            case SOUTH -> new Vec3(x, y, shape.maxZ + OFFSET);
            case NORTH -> new Vec3(x, y, shape.minZ - OFFSET);
        };
    }
}
