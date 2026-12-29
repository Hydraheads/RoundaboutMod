package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class LeapMotion {
    private LeapMotion() {}

    public static Vec3 velocity(Vec3 look, Direction gravity) {
        Vec3 up = Vec3.atLowerCornerOf(gravity.getOpposite().getNormal());
        Vec3 forward = look.subtract(up.scale(look.dot(up))).normalize();
        return forward.scale(.38).add(up.scale(.98));
    }

    public static void apply(LivingEntity entity, Direction gravity, Vec3 velocity) {
        if (entity instanceof Player player && player.getAbilities().flying) {
            player.getAbilities().flying = false;
            player.onUpdateAbilities();
        }
        var body = (IGravityEntity) entity;
        body.roundabout$setGravityDirection(gravity);
        body.roundabout$applyGravityChange();
        GravityAPI.setWorldVelocity(entity, velocity);
        entity.setOnGround(false);
        entity.resetFallDistance();
        entity.hurtMarked = true;
    }
}
