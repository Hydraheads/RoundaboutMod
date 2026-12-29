package net.hydra.jojomod.util.cmoon;

import net.minecraft.world.phys.Vec3;

public final class MotionInterpolation {
    private Vec3 target = Vec3.ZERO;
    private int remaining;

    public void accept(Vec3 current, Vec3 destination, int steps, boolean teleport) {
        target = destination;
        remaining = teleport || current.distanceToSqr(destination) > 64 ? 0 : Math.max(1, Math.min(5, steps));
    }

    public Vec3 step(Vec3 current) {
        if (remaining == 0) return current;
        Vec3 next = current.lerp(target, 1.0 / remaining);
        remaining--;
        return next;
    }

    public Vec3 finish(Vec3 current) {
        if (remaining == 0) return current;
        remaining = 0;
        return target;
    }

    public boolean snapping() {
        return remaining == 0;
    }

    public Vec3 target() {
        return target;
    }
}
