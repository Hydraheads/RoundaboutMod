package net.hydra.jojomod.event.cmoon;

import net.hydra.jojomod.stand.powers.cmoon.Balance;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.util.cmoon.HeldItemLock;
import net.hydra.jojomod.util.cmoon.TrapHold;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.hydra.jojomod.util.gravity.cmoon.FieldGravity;
import net.hydra.jojomod.util.gravity.cmoon.FieldObjectGravity;
import net.hydra.jojomod.util.gravity.cmoon.LeapAirUse;
import net.hydra.jojomod.util.gravity.cmoon.PlayerLaunch;
import net.hydra.jojomod.networking.cmoon.Network;
import net.hydra.jojomod.networking.cmoon.VisualCue;
import net.hydra.jojomod.platform.Services;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.stand.powers.PowersDiverDown;
import net.hydra.jojomod.event.powers.jumpingJackFlash.ZeroGravityAccess;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.*;

import java.util.*;

public final class WorldHooks {
    private static final String INVERSION_GROUND_UNTIL = "cmoon_inversion_ground_until";

    private WorldHooks() {}

    private static PowersCMoon powers(LivingEntity e) {
        return ((StandUser) e).roundabout$getStandPowers() instanceof PowersCMoon c ? c : null;
    }

    public static boolean hasJumpinJackFlashGravity(Entity entity) {
        if (!(entity instanceof ZeroGravityAccess access)) return false;
        var gravity = access.jjf$getZeroGravityState();
        return gravity.isZeroGravity() || gravity.isRestoringWeight() || gravity.isSuctioned()
                || gravity.isCommandPressureActive();
    }

    public static boolean hasDiverZip(LivingEntity entity) {
        return ((StandUser) entity).roundabout$getStandPowers() instanceof PowersDiverDown diver && diver.inZipMode();
    }

    public static void launch(LivingEntity e, Vec3 away, int ticks) {
        if (hasJumpinJackFlashGravity(e)) return;
        if (e instanceof Player) {
            PlayerLaunch.begin(e, away);
            return;
        }
        if (Services.PLATFORM.entityData(e).getBoolean("cmoon_gravity")) flip(e, Direction.DOWN, 1);
        protectFall(e, ticks + 30, e instanceof Player);
        ((StandUser) e).roundabout$setCMoonLaunch(away.scale(.38).add(0, .12, 0),
                e.level().getGameTime() + ticks);
        GravityAPI.setWorldVelocity(e, away.scale(.45).add(0, .12, 0));
        e.hurtMarked = true;
    }

    public static void bleedPuddles(LivingEntity user, LivingEntity target) {
        if (!(target.level() instanceof ServerLevel level) || !MainUtil.getMobBleed(target)) return;
        var block = MainUtil.hasBlueBlood(target) ? ModBlocks.BLUE_BLOOD_SPLATTER : MainUtil.hasEnderBlood(target)
                ? ModBlocks.ENDER_BLOOD_SPLATTER : ModBlocks.BLOOD_SPLATTER;
        BlockPos floor = target.getOnPos();
        var state = block.defaultBlockState().setValue(ModBlocks.BLOOD_LEVEL, 1);
        for (int dx : new int[] {0, 1}) {
            BlockPos at = MainUtil.splatterPosition(level, floor, dx, 0);
            if (at == null || user instanceof ServerPlayer player && !level.mayInteract(player, at)) continue;
            if (ClaimsCheck.canPlaceBlock(level, user, at, state) && Services.PLATFORM.allowBlockPlace(level, at, user))
                level.setBlockAndUpdate(at, state);
        }
    }

    public static void blockBurst(LivingEntity e) {
        if (e.level() instanceof ServerLevel s) {
            var state = s.getBlockState(e.blockPosition().below());
            s.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state), e.getX(), e.getY() + .2, e.getZ(), 8,
                    .4, .12, .4, .08);
        }
    }

    public static void stunUpright(LivingEntity e, int ticks) {
        ((StandUser) e).roundabout$setCMoonDazed((byte) Math.min(120, ticks));
        ((StandUser) e).rdbt$SetCrawlTicks(0);
        e.setDeltaMovement(0, Math.min(0, e.getDeltaMovement().y), 0);
        e.hurtMarked = true;
    }

    public static void daze(LivingEntity e, int ticks) {
        ((StandUser) e).roundabout$setCMoonDazed((byte) Math.min(120, ticks));
        if (e instanceof Player) ((StandUser) e).rdbt$SetCrawlTicks(ticks);

        Network.visual(e, VisualCue.DAZE, ticks, 1, Vec3.ZERO);
        e.setDeltaMovement(0, Math.min(0, e.getDeltaMovement().y), 0);
        e.hurtMarked = true;
    }

    public static void groundInversion(LivingEntity target, int ticks) {
        if (hasJumpinJackFlashGravity(target)) return;
        daze(target, ticks);
        Services.PLATFORM.entityData(target).putLong(INVERSION_GROUND_UNTIL, target.level().getGameTime() + ticks);
        protectFall(target, ticks, false);
        pullInversionDown(target);
    }

    public static boolean groundedByInversion(LivingEntity target) {
        return Services.PLATFORM.entityData(target).getLong(INVERSION_GROUND_UNTIL) > target.level().getGameTime();
    }

    private static void pullInversionDown(LivingEntity target) {
        if (hasJumpinJackFlashGravity(target)) return;
        FieldGravity.restore(target);
        PlayerLaunch.cancel(target);
        if (GravityAPI.getGravityDirection(target) != Direction.DOWN || target.hasEffect(ModEffects.GRAVITY_FLIP)) {
            flip(target, Direction.DOWN, 1);
            ((IGravityEntity) target).roundabout$applyGravityChange();
        }
        if (!target.onGround() || target.getDeltaMovement().y > 0) {
            GravityAPI.setWorldVelocity(target, new Vec3(0, Math.min(-.55, target.getDeltaMovement().y), 0));
            target.hurtMarked = true;
        }
    }

    public static void flip(LivingEntity e, Direction direction, int ticks) {
        if (hasJumpinJackFlashGravity(e)) return;
        if (direction == Direction.DOWN) {
            e.removeEffect(ModEffects.GRAVITY_FLIP);
            ((IGravityEntity) e).roundabout$setGravityDirection(Direction.DOWN);
            return;
        }
        int amplifier = GravityAPI.flipAmplifier(direction);
        var current = e.getEffect(ModEffects.GRAVITY_FLIP);

        if (current != null && current.getAmplifier() != amplifier) e.removeEffect(ModEffects.GRAVITY_FLIP);
        e.addEffect(new MobEffectInstance(ModEffects.GRAVITY_FLIP, ticks, amplifier, false, false));
        Services.PLATFORM.entityData(e).putBoolean("cmoon_gravity", true);
        ((IGravityEntity) e).roundabout$setGravityDirection(direction);
        e.resetFallDistance();
    }

    public static void protectFall(LivingEntity e, int ticks, boolean extendOnWall) {
        Services.PLATFORM.entityData(e).putLong("cmoon_safe_until", e.level().getGameTime() + ticks);
        if (extendOnWall) Services.PLATFORM.entityData(e)
            .putLong("cmoon_wall_extend_until", e.level().getGameTime() + 20);
    }

    public static void logout(Player player) {
        PowersCMoon p = powers(player);
        if (p != null) p.shutdown();
        TrapHold.release(player);
    }

    public static void dimension(Player player) {
        PowersCMoon p = powers(player);
        if (p != null) p.shutdown();
    }

    public static void death(LivingEntity entity) {
        TrapHold.release(entity);
        PowersCMoon p = powers(entity);
        if (p != null) p.shutdown();
    }

    public static void stop(MinecraftServer server) {
        FieldGravity.clear();
        FieldObjectGravity.clear();
        TrapHold.clear();
        for (var user : server.getPlayerList().getPlayers()) {
            PowersCMoon p = powers(user);
            if (p != null) p.shutdown();
        }
    }

    public static void join(Entity entity) {
        restoreGravity(entity);
        var data = Services.PLATFORM.entityData(entity);
        if (data.contains("cmoon_float_restore")) {
            entity.setNoGravity(data.getBoolean("cmoon_float_restore"));
            data.remove("cmoon_float_restore");
        }
    }

    public static void restoreGravity(Entity entity) {
        FieldObjectGravity.restore(entity);
        if (entity instanceof LivingEntity living) FieldGravity.restore(living);
    }

    public static void removed(LivingEntity entity, MobEffectInstance instance) {
        if (entity.level().isClientSide) return;
        MobEffect effect = instance.getEffect();
        int kind = effect == ModEffects.C_MOON_DISTORTION ? VisualCue.INVERSION : effect == ModEffects.C_MOON_REPULSION
                ? VisualCue.REPULSION : effect == ModEffects.C_MOON_DAZE ? VisualCue.DAZE : -1;
        if (kind >= 0) Network.visual(entity, VisualCue.CLEAR_BASE + kind, 1, 0, Vec3.ZERO);
        if (effect == ModEffects.GRAVITY_FLIP) {
            var data = Services.PLATFORM.entityData(entity);
            if (data.getBoolean("cmoon_gravity")) {
                data.remove("cmoon_gravity");
                ((StandUser) entity).roundabout$setCMoonLaunch(Vec3.ZERO, 0);
                data.remove("cmoon_wall_extend_until");
                if (!hasJumpinJackFlashGravity(entity) && !hasDiverZip(entity)) {
                    ((IGravityEntity) entity).roundabout$setGravityDirection(Direction.DOWN);
                }
            }
        } else if (effect == ModEffects.C_MOON_DAZE) {
            TrapHold.release(entity);
            StandUser user = (StandUser) entity;
            if (user.roundabout$clearCMoonDaze()) user.rdbt$SetCrawlTicks(0);
        }
    }

    public static boolean knockback(LivingEntity entity) {
        return TrapHold.isHeld(entity);
    }

    public static boolean blocked(Player player, ItemStack stack) {
        PowersCMoon p = powers(player);
        return HeldItemLock.blocked(player, stack) || p != null && p.isDodging();
    }

    public static boolean vanillaAttack(Player player, Entity target) {
        return blocked(player, player.getMainHandItem())
                || target instanceof InvertedBlock && ((StandUser) player).roundabout$getActive();
    }

    public static boolean startItem(LivingEntity entity, ItemStack item) {
        if (HeldItemLock.blocked(entity, item)) return true;
        PowersCMoon p = powers(entity);
        if (p != null && p.isDodging()) return true;
        if (p != null && !entity.level().isClientSide && item.isEdible()) p.onItemUse();
        return false;
    }

    public static boolean markTarget(LivingEntity target, DamageSource damage) {
        if (target.level().isClientSide) return false;
        Entity source = damage.getEntity();
        if (source instanceof StandEntity stand) source = stand.getUser();
        if (source instanceof LivingEntity owner) {
            PowersCMoon powers = powers(owner);
            return powers != null && damage.getMsgId().contains("stand") && powers.markFieldTarget(target);
        }
        return false;
    }

    public static boolean attacked(LivingEntity target, DamageSource damage) {
        if ((damage.is(DamageTypes.MOB_ATTACK) || damage.is(DamageTypes.PLAYER_ATTACK))
                && damage.getDirectEntity() instanceof LivingEntity attacker
                && HeldItemLock.blocked(attacker, attacker.getMainHandItem())) {
            return true;
        }
        PowersCMoon p = powers(target);
        if (p == null) return false;
        if (p.isDodging() && damage.getDirectEntity() instanceof Projectile) return true;
        p.onIncomingAttack();
        return false;
    }

    public static boolean impact(HitResult hit) {
        if (hit instanceof EntityHitResult entityHit && entityHit.getEntity() instanceof LivingEntity e) {
            PowersCMoon p = powers(e);
            return p != null && p.isDodging();
        }
        return false;
    }

    public static void armLaunchLandingDamage(LivingEntity target) {
        if (target instanceof Player || target.level().isClientSide) return;
        var data = Services.PLATFORM.entityData(target);
        clearLaunchLanding(data);
        data.putLong("cmoon_landing_until", target.level().getGameTime() + 200);
        data.putBoolean("cmoon_landing_airborne", false);
        data.putDouble("cmoon_landing_peak", target.getY());
    }

    private static void clearLaunchLanding(CompoundTag data) {
        for (String key : new String[] {"until", "airborne", "peak", "height"}) data.remove("cmoon_landing_" + key);
    }

    private static void tickLaunchLanding(LivingEntity target) {
        var data = Services.PLATFORM.entityData(target);
        if (!data.contains("cmoon_landing_until")) return;
        if (target instanceof Player || !target.isAlive() || target.isInWaterOrBubble() || target.isInLava()
                || data.getLong("cmoon_landing_until") <= target.level().getGameTime()) {
                    clearLaunchLanding(data);
                    return;
                }
        if (!data.contains("cmoon_landing_height")) {
            double peak = data.contains("cmoon_landing_peak")
                    ? Math.max(target.getY(), data.getDouble("cmoon_landing_peak")) : target.getY();
            data.putDouble("cmoon_landing_peak", peak);
            if (!target.onGround()) data.putBoolean("cmoon_landing_airborne", true);
            else if (data.getBoolean("cmoon_landing_airborne"))
                data.putDouble("cmoon_landing_height", Math.max(0, peak - target.getY()));
        }
        if (data.contains("cmoon_landing_height") && target.invulnerableTime <= 10) {
            float damage = Balance.launchLandingDamage(data.getDouble("cmoon_landing_height"),
                    MainUtil.getReducedDamage(target));
            clearLaunchLanding(data);
            if (damage > 0) target.hurt(target.damageSources().fall(), damage);
        }
    }

    public static boolean preventFallDamage(LivingEntity e) {
        return Services.PLATFORM.entityData(e).contains("cmoon_field_landing")
                || Services.PLATFORM.entityData(e).getLong("cmoon_safe_until") >= e.level().getGameTime()
                || !(e instanceof Player) && Services.PLATFORM.entityData(e).contains("cmoon_landing_until");
    }

    public static void tick(LivingEntity e) {
        if (e.level().isClientSide) return;
        LeapAirUse.tick(e);
        PlayerLaunch.tick(e);
        StandUser user = (StandUser) e;
        FieldGravity.tick(e);
        if (groundedByInversion(e) && !hasJumpinJackFlashGravity(e)) {
            pullInversionDown(e);
        } else {
            Services.PLATFORM.entityData(e).remove(INVERSION_GROUND_UNTIL);
        }
        var landing = Services.PLATFORM.entityData(e);
        if (landing.contains("cmoon_field_landing")) {
            e.resetFallDistance();
            if (landing.getLong("cmoon_field_landing") <= e.level().getGameTime()
                    || e.onGround() && e.level().getGameTime() > landing.getLong("cmoon_field_released") + 3
                    || e.isInWaterOrBubble()) {
                        landing.remove("cmoon_field_landing");
                        landing.remove("cmoon_field_released");
                    }
        }
        tickLaunchLanding(e);
        if (TrapHold.isHeld(e)) {
            TrapHold.enforce(e);
            return;
        }
        if (Services.PLATFORM.entityData(e).getLong("cmoon_safe_until") >= e.level().getGameTime())
            e.resetFallDistance();
        if (!hasJumpinJackFlashGravity(e) && user.roundabout$getCMoonLaunchUntil() > e.level().getGameTime()) {
            GravityAPI.setWorldVelocity(e, user.roundabout$getCMoonLaunchVelocity());
            if (!(e instanceof Player)) {
                e.move(MoverType.SELF, e.getDeltaMovement());
                e.setDeltaMovement(Vec3.ZERO);
            }
            e.hurtMarked = true;
        } else if (user.roundabout$getCMoonLaunchUntil() != 0) {
            user.roundabout$setCMoonLaunch(Vec3.ZERO, 0);
        }
        long until = Services.PLATFORM.entityData(e).getLong("cmoon_wall_extend_until");
        if (until > e.level().getGameTime() && e.hasEffect(ModEffects.GRAVITY_FLIP) && PowersCMoon.touchingSurface(
                e, GravityAPI.getGravityDirection(e))) {
                    var effect = e.getEffect(ModEffects.GRAVITY_FLIP);
                    if (effect != null) e.addEffect(new MobEffectInstance(
                            ModEffects.GRAVITY_FLIP, 60, effect.getAmplifier(), false, false));
                    Services.PLATFORM.entityData(e).remove("cmoon_wall_extend_until");
                    protectFall(e, 90, false);
                }
    }

    public static void clearInversion(LivingEntity entity) {
        if (entity.level().isClientSide) return;
        boolean grounded = groundedByInversion(entity);
        PlayerLaunch.cancel(entity);
        Services.PLATFORM.entityData(entity).remove(INVERSION_GROUND_UNTIL);
        StandUser user = (StandUser) entity;
        TrapHold.release(entity);
        if (!user.roundabout$clearCMoonDaze() && !grounded) return;
        user.rdbt$SetCrawlTicks(0);
        Network.visual(entity, VisualCue.CLEAR_BASE + VisualCue.DAZE, 1, 0, Vec3.ZERO);
    }
}
