package net.hydra.jojomod.util.gravity;

import net.hydra.jojomod.access.IClientEntity;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.util.RotationAnimation;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GravityAPI {

    /**
     * Returns the applied gravity direction for the given entity
     */
    public static Direction getGravityDirection(Entity entity) {
        if (entity == null) {
            return Direction.DOWN;
        }

        return ((IGravityEntity)entity).roundabout$getGravityDirection();
    }
    public static double getGravityStrength(Entity entity) {
        if (entity == null) {
            return 1;
        }

        return ((IGravityEntity)entity).roundabout$getGravityStrength();
    }
    /**
     * Sets the world relative velocity for the given player
     * Using minecraft's methods to set the velocity of an entity will set player relative velocity
     */
    public static void setWorldVelocity(Entity entity, Vec3 worldVelocity) {
        entity.setDeltaMovement(RotationUtil.vecWorldToPlayer(worldVelocity, getGravityDirection(entity)));
    }
    /**
     * Returns eye position offset from feet position for the given entity
     */
    public static Vec3 getEyeOffset(Entity entity) {
        return RotationUtil.vecPlayerToWorld(0, (double) entity.getEyeHeight(), 0, getGravityDirection(entity));
    }
    public static RotationAnimation getRotationAnimation(Entity entity) {
        return ((IClientEntity)entity).roundabout$getGravityAnimation();
    }

    public static Direction directionFromFlipAmplifier(int amplifier, Direction fallback) {
        return switch (amplifier) {
            case 0 -> Direction.NORTH;
            case 1 -> Direction.SOUTH;
            case 2 -> Direction.EAST;
            case 3 -> Direction.WEST;
            case 4 -> Direction.UP;
            default -> fallback;
        };
    }

    public static int flipAmplifier(Direction direction) {
        return switch (direction) {
            case NORTH -> 0;
            case SOUTH -> 1;
            case EAST -> 2;
            case WEST -> 3;
            case UP -> 4;
            case DOWN -> throw new IllegalArgumentException("Downward gravity has no flip amplifier");
        };
    }

    public static AABB surfaceContactBox(Entity entity, Direction gravity) {
        return entity.getBoundingBox().deflate(.025).move(Vec3.atLowerCornerOf(gravity.getNormal()).scale(.12));
    }

}
