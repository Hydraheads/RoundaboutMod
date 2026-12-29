package net.hydra.jojomod.util.gravity.cmoon;

public final class GravityMovement {
    private GravityMovement() {}

    public static float multiplier(double slowdown) {
        return (float) (1 - Math.max(0, Math.min(1, slowdown)));
    }

    public static double horizontalCap(double originalCap, double slowdown, double originalSlowdown) {
        if (slowdown <= 0) return Double.POSITIVE_INFINITY;
        return originalCap * (1 - Math.min(1, slowdown)) / (1 - originalSlowdown);
    }
}
