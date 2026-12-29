package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.platform.Services;

import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.hydra.jojomod.networking.cmoon.Network;

import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class PlayerLaunch {
    public static final int DURATION = 60;
    private static final String UNTIL = "cmoon_player_launch_until";

    private PlayerLaunch() {}

    public static boolean active(LivingEntity target) {
        return Services.PLATFORM.entityData(target).getLong(UNTIL) > target.level().getGameTime();
    }

    public static void begin(LivingEntity target, Vec3 away) {
        FieldGravity.restore(target);
        Direction direction = Direction.getNearest(away.x, away.y, away.z);
        var data = Services.PLATFORM.entityData(target);
        data.remove("cmoon_wall_extend_until");
        ((StandUser) target).roundabout$setCMoonLaunch(Vec3.ZERO, 0);
        data.putLong(UNTIL, target.level().getGameTime() + DURATION);
        WorldHooks.flip(target, direction, DURATION);
        WorldHooks.protectFall(target, DURATION + 30, false);
        ((IGravityEntity) target).roundabout$applyGravityChange();
        Vec3 velocity = away.normalize().scale(.18);
        if (direction.getAxis().isHorizontal()) velocity = away.multiply(1, 0, 1).normalize().scale(.12).add(0, .18, 0);
        GravityAPI.setWorldVelocity(target, velocity);
        target.setOnGround(false);
        target.hurtMarked = true;
        Network.playerLaunch(target, direction, DURATION);
    }

    public static void tick(LivingEntity target) {
        if (!(target instanceof Player) || !Services.PLATFORM.entityData(target).contains(UNTIL)) return;
        if (WorldHooks.hasJumpinJackFlashGravity(target)) {
            Services.PLATFORM.entityData(target).remove(UNTIL);
            Network.playerLaunch(target, GravityAPI.getGravityDirection(target), 0);
        } else if (!active(target)) {
            cancel(target);
            return;
        }
        limit(target);
    }

    public static void cancel(LivingEntity target) {
        if (!Services.PLATFORM.entityData(target).contains(UNTIL)) return;
        Services.PLATFORM.entityData(target).remove(UNTIL);
        WorldHooks.flip(target, Direction.DOWN, 1);
        GravityAPI.setWorldVelocity(target, Vec3.ZERO);
        target.hurtMarked = true;
        Network.playerLaunch(target, Direction.DOWN, 0);
    }

    public static void limit(LivingEntity target) {
        Vec3 velocity = target.getDeltaMovement();
        if (velocity.lengthSqr() > .24 * .24) target.setDeltaMovement(velocity.normalize().scale(.24));
        target.resetFallDistance();
    }
}
