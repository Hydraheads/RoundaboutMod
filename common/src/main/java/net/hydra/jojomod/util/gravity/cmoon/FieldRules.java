package net.hydra.jojomod.util.gravity.cmoon;

import net.minecraft.core.Direction;

public final class FieldRules {
    private FieldRules() {}

    public static Direction outward(double x, double z) {
        return Math.abs(x) > Math.abs(z) ? (x >= 0 ? Direction.EAST : Direction.WEST)
                : (z >= 0 ? Direction.SOUTH : Direction.NORTH);
    }

    public static boolean inside(double distance, double radius, boolean alreadyInside) {
        return distance <= (alreadyInside ? radius : Math.max(0, radius - .6));
    }

    public static Direction outwardStable(double x, double z, Direction previous) {
        Direction next = outward(x, z);
        if (previous == null || previous == next || previous.getAxis() == Direction.Axis.Y) return next;
        double oldComponent = previous.getStepX() * x + previous.getStepZ() * z;
        double newComponent = next.getStepX() * x + next.getStepZ() * z;
        return oldComponent > 0 && newComponent < oldComponent + .5 ? previous : next;
    }

    public static int cooldown(int elapsedTicks, int multiplier) {
        return Math.max(0, elapsedTicks) * Math.max(1, multiplier);
    }

    public static int percentage(int remaining, int total) {
        return total <= 0 ? 0 : Math.max(0, Math.min(600, (int) (600L * remaining / total)));
    }
}
