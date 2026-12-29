package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class FieldEdge {
    public static final double WIDTH = .25;

    private FieldEdge() {}

    public static void nudge(LivingEntity owner, LivingEntity target, double radius) {
        Vec3 away = target.position().subtract(owner.position());
        double distance = away.length();
        if (distance < radius - WIDTH || distance > radius + WIDTH || distance < .001) return;
        Vec3 normal = away.scale(1 / distance);
        Vec3 world = RotationUtil.vecPlayerToWorld(target.getDeltaMovement(), GravityAPI.getGravityDirection(target));
        double outward = world.dot(normal);
        if (outward < -.025 || outward >= .06) return;
        GravityAPI.setWorldVelocity(target, world.add(normal.scale(.06 - outward)));
        target.hurtMarked = true;
    }
}
