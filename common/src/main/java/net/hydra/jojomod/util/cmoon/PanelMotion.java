package net.hydra.jojomod.util.cmoon;

import net.minecraft.world.phys.Vec3;

public final class PanelMotion {
    public static final int STRIKE_TICKS = 16;

    private PanelMotion() {}

    public static double hoverY(int sourceY, double casterY) {
        double surfaceY = sourceY + 1;
        if (casterY > surfaceY) casterY = Math.max(surfaceY, casterY - 1);
        return Math.max(sourceY, casterY) + .95;
    }

    public static Vec3 strike(Vec3 from, Vec3 target, double age) {
        double t = Math.max(0, Math.min(1, age / (double) STRIKE_TICKS));
        double s = t * t * (3 - 2 * t);
        return from.lerp(target, s).add(0, Math.sin(Math.PI * t) * .65, 0);
    }

    public static Vec3 rowStep(Vec3 remaining, Vec3 velocity) {
        double height = Math.abs(remaining.y);
        double vertical = Math.copySign(approachStep(height, Math.abs(velocity.y)), remaining.y);
        double lateral = remaining.horizontalDistance();
        if (lateral < 1.0E-6) return new Vec3(remaining.x, vertical, remaining.z);

        double blend = Mechanics.smooth(1 - (float) (height / .55));
        double speed = approachStep(lateral, velocity.horizontalDistance()) * blend;
        return new Vec3(remaining.x * speed / lateral, vertical, remaining.z * speed / lateral);
    }

    private static double approachStep(double distance, double previousSpeed) {
        double speed = Math.min(.32, Math.min(previousSpeed + .075, Math.max(.035, distance * .38)));
        return Math.min(distance, speed);
    }

    public static Vec3 legSlot(Vec3 feet, double width, int index) {
        double angle = Math.floorMod(index, 4) * Math.PI / 2;
        double radius = Math.max(.66, width / 2 + .35);
        return feet.add(Math.cos(angle) * radius, -.3, Math.sin(angle) * radius);
    }
}
