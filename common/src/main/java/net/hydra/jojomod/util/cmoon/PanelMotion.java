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

    public static Vec3 legSlot(Vec3 feet, double width, int index) {
        double angle = Math.floorMod(index, 4) * Math.PI / 2;
        double radius = Math.max(.66, width / 2 + .35);
        return feet.add(Math.cos(angle) * radius, -.3, Math.sin(angle) * radius);
    }
}
