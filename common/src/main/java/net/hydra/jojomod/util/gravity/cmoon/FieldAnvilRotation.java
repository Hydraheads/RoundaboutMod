package net.hydra.jojomod.util.gravity.cmoon;

import net.minecraft.core.Direction;
import org.joml.Quaternionf;

public final class FieldAnvilRotation {
    private static final float TURN_SPEED = 0.28f;

    private FieldAnvilRotation() {}

    public static Quaternionf target(Direction direction) {
        return new Quaternionf().rotationTo(0, -1, 0, direction.getStepX(), direction.getStepY(), direction.getStepZ());
    }

    public static Quaternionf step(Quaternionf current, Direction direction) {
        return new Quaternionf(current).slerp(target(direction), TURN_SPEED);
    }

    public static Quaternionf frame(Quaternionf previous, Quaternionf current, float partialTick) {
        return new Quaternionf(previous).slerp(current, Math.max(0, Math.min(1, partialTick)));
    }
}
