package net.hydra.jojomod.util.cmoon.animation;

public final class ControlStride {
    private ControlStride() {}

    public static float amount(double x, double y, double z) {
        double horizontal = Math.hypot(x, z);
        if (!Double.isFinite(horizontal) || horizontal > 1.5) return 0;
        return (float) Math.min(1, horizontal * 4);
    }
}
