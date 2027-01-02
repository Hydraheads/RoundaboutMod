package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.platform.Services;

import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.networking.cmoon.Network;

import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.GravityPlacement;
import net.minecraft.core.Direction;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.phys.Vec3;

/** Personal gravity of the piloted stand */
public final class PilotGravity {
    private boolean active, wall;
    private int approachTicks, contactTicks, jumpTicks, successfulHits;
    private long transitionUntil = Long.MIN_VALUE;

    public static boolean dashSupported(CMoonEntity stand) {
        return stand.isControlModeActive() && GravityAPI.getGravityDirection(stand) == Direction.DOWN
                && touches(stand, Direction.DOWN);
    }

    public static boolean airborne(CMoonEntity stand) {
        return GravityAPI.getGravityDirection(stand) != Direction.DOWN || stand.getDeltaMovement().y > .02
                || !dashSupported(stand);
    }

    public void successfulHit(CMoonEntity stand) {
        if (!stand.level().isClientSide && active
                && GravityAPI.getGravityDirection(stand) != Direction.DOWN && ++successfulHits >= 3) reset(stand);
    }

    public boolean rejectMovement(CMoonEntity stand, Vec3 destination) {
        if (!stand.isControlModeActive() || stand.mode() == CMoonEntity.MODE_GRAVITY_LAUNCH
                || GravityAPI.getGravityDirection(stand) == Direction.DOWN
                && stand.level().getGameTime() > transitionUntil) return false;
        if (!Double.isFinite(destination.x) || !Double.isFinite(destination.y)
                || !Double.isFinite(destination.z)) return true;
        Vec3 delta = destination.subtract(stand.position());
        int steps = (int) Math.ceil(delta.length() / .1);
        if (steps > 64) return true;
        var box = stand.getBoundingBox().deflate(.001);
        for (int i = 1; i <= Math.max(1, steps); i++) {
            var sample = box.move(delta.scale(i / (double) Math.max(1, steps)));

            if (stand.level().getBlockCollisions(stand, sample).iterator().hasNext()) return true;
        }
        return false;
    }

    public boolean flip(CMoonEntity stand) {
        if (stand.level().isClientSide || !stand.isControlModeActive()) return false;
        Vec3 look = stand.getLookAngle();
        Direction direction = Direction.getNearest(look.x, look.y, look.z);
        Vec3 center = stand.getBoundingBox().getCenter();
        Vec3 feet = center.add(Vec3.atLowerCornerOf(direction.getNormal()).scale(stand.getBbHeight() / 2));
        Vec3 position = GravityPlacement.findPilotPosition(stand, feet, direction);
        if (position == null) return false;

        WorldHooks.flip(stand, direction, 32);
        ((IGravityEntity) stand).roundabout$applyGravityChange();
        stand.setPos(position);
        successfulHits = 0;
        transitionUntil = stand.level().getGameTime() + 10;
        active = direction != Direction.DOWN;
        wall = direction.getAxis().isHorizontal();
        approachTicks = 20;
        contactTicks = 8;
        jumpTicks = 0;
        stand.setNoGravity(false);
        stand.pilotSlowTicks(50);
        WorldHooks.protectFall(stand, 50, false);
        GravityAPI.setWorldVelocity(stand, Vec3.atLowerCornerOf(direction.getNormal()).scale(.16));
        stand.setOnGround(wall);
        stand.hurtMarked = true;
        Network.pilotGravity(stand);
        return true;
    }

    public void jumped(CMoonEntity stand) {
        if (GravityAPI.getGravityDirection(stand) != Direction.DOWN) jumpTicks = 30;
    }

    public void tick(CMoonEntity stand) {
        Direction direction = GravityAPI.getGravityDirection(stand);
        limitMotion(stand);
        updateGroundContact(stand);
        if (stand.level().isClientSide) return;
        if (stand.pilotSlowTicks() > 0) {
            if (direction == Direction.DOWN && stand.onGround() && touches(stand, direction)) stand.pilotSlowTicks(0);
            else stand.pilotSlowTicks(stand.pilotSlowTicks() - 1);
        }
        if (!active) return;
        stand.pilotSlowTicks(50);
        WorldHooks.protectFall(stand, 50, false);
        if (!stand.isControlModeActive() || !stand.isAlive() || stand.getUser() == null || !stand.getUser().isAlive()) {
            reset(stand);
            return;
        }
        if (direction == Direction.DOWN) {
            active = wall = false;
            return;
        }
        boolean contact = direction.getAxis().isHorizontal() ? touchesWall(stand, direction) : touches(stand, direction);
        if (contact) {
            wall = true;
            approachTicks = 0;
            contactTicks = 8;
            if (stand.getDeltaMovement().y <= 0) jumpTicks = 0;
        } else if (wall && stand.getDeltaMovement().y > .05 && jumpTicks == 0) {
            jumpTicks = 30;
        } else if (jumpTicks > 0) {
            jumpTicks--;
            contactTicks = 8;
        } else if (wall) {
            if (--contactTicks <= 0) {
                reset(stand);
                return;
            }
        } else if (--approachTicks <= 0) {
            reset(stand);
            return;
        }
        var effect = stand.getEffect(ModEffects.GRAVITY_FLIP);
        if (wall && (effect == null || effect.getDuration() <= 20)) WorldHooks.flip(stand, direction, 40);
    }

    public void limitMotion(CMoonEntity stand) {
        if (!stand.isControlModeActive() || !stand.isControlledByLocalInstance()) return;
        Direction direction = GravityAPI.getGravityDirection(stand);
        if (direction == Direction.DOWN && stand.pilotSlowTicks() <= 0) return;
        Vec3 velocity = limited(stand.getDeltaMovement(), direction);
        stand.setDeltaMovement(velocity);
        stand.resetFallDistance();
    }

    public static Vec3 limited(Vec3 velocity, Direction direction) {
        return limited(velocity, direction, ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityMovementPilotSlowdown);
    }

    public static Vec3 limited(Vec3 velocity, Direction direction, double slowdown) {
        double cap = direction == Direction.DOWN ? .27 : GravityMovement.horizontalCap(.27, slowdown, .10);
        double length = velocity.horizontalDistance();
        double scale = length > cap ? cap / length : 1;
        return new Vec3(velocity.x * scale, Math.max(velocity.y, direction == Direction.UP ? -.16 : -.25),
                velocity.z * scale);
    }

    public boolean protects(CMoonEntity stand, DamageSource source) {
        if (!stand.isControlModeActive()) return false;
        if (source.is(DamageTypes.IN_WALL))
            return active || ((IGravityEntity) stand).roundabout$getSuffocationTicks() > 0;
        return source.is(DamageTypes.FALL) && (active || stand.pilotSlowTicks() > 0
                || Services.PLATFORM.entityData(stand).getLong("cmoon_safe_until") > stand.level().getGameTime());
    }

    public static boolean touches(CMoonEntity stand, Direction direction) {
        return !stand.level().noCollision(stand, GravityAPI.surfaceContactBox(stand, direction));
    }

    private static boolean touchesWall(CMoonEntity stand, Direction direction) {
        return stand.level().getBlockCollisions(stand, GravityAPI.surfaceContactBox(stand, direction))
                .iterator().hasNext();
    }

    public static void updateGroundContact(CMoonEntity stand) {
        Direction direction = GravityAPI.getGravityDirection(stand);
        if (stand.isControlModeActive() && direction.getAxis().isHorizontal()) {
            stand.setOnGround(stand.getDeltaMovement().y <= 0 && touchesWall(stand, direction));
        }
    }

    public void reset(CMoonEntity stand) {
        if (active) {
            Vec3 center = stand.getBoundingBox().getCenter();
            Vec3 position = GravityPlacement.findPilotPosition(stand,
                    center.add(0, -stand.getBbHeight() / 2, 0), Direction.DOWN);
            if (position == null) return;
            WorldHooks.flip(stand, Direction.DOWN, 1);
            ((IGravityEntity) stand).roundabout$applyGravityChange();
            stand.setPos(position);
            stand.setOnGround(false);
            stand.pilotSlowTicks(35);
            WorldHooks.protectFall(stand, 35, false);
            Network.pilotGravity(stand);
        }
        successfulHits = 0;
        transitionUntil = stand.level().getGameTime() + 10;
        active = wall = false;
        approachTicks = contactTicks = jumpTicks = 0;
    }
}
