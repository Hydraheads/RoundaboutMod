package net.hydra.jojomod.util.gravity.cmoon;

import java.util.*;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.platform.Services;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

/** Gravity rules for entities inside the C-Moon field */
public final class FieldGravity {
    private static final Map<LivingEntity, State> states = new WeakHashMap<>();
    private static final String BACKUP = "cmoon_field_gravity_restore";

    private record Lease(Direction direction, double distance, long until) {}

    private static final class State {
        final Map<UUID, Lease> owners = new HashMap<>();
        int amplifier = -1;
    }

    private FieldGravity() {}

    public static void acquire(LivingEntity target, UUID owner, Direction direction, double distance) {
        if (direction.getAxis() == Direction.Axis.Y || target.level().isClientSide
                || PlayerLaunch.active(target) || WorldHooks.groundedByInversion(target)
                || WorldHooks.hasJumpinJackFlashGravity(target) || WorldHooks.hasDiverZip(target)) return;
        State state = states.get(target);
        if (state == null) {
            state = new State();
            states.put(target, state);
            var backup = new CompoundTag();
            backup.putInt("direction", GravityAPI.getGravityDirection(target).get3DDataValue());
            backup.putBoolean("owned", Services.PLATFORM.entityData(target).getBoolean("cmoon_gravity"));
            if (target instanceof Mob mob) backup.putBoolean("noAi", mob.isNoAi());
            backup.putLong("at", target.level().getGameTime());
            var original = target.getEffect(ModEffects.GRAVITY_FLIP);
            if (original != null) backup.put("effect", original.save(new CompoundTag()));
            Services.PLATFORM.entityData(target).put(BACKUP, backup);
        }
        Services.PLATFORM.entityData(target).remove("cmoon_field_landing");
        state.owners.put(owner, new Lease(direction, distance, target.level().getGameTime() + 3));
        apply(target, state);
    }

    public static void release(LivingEntity target, UUID owner) {
        State state = states.get(target);
        if (state == null) return;
        state.owners.remove(owner);
        if (state.owners.isEmpty()) restore(target);
        else apply(target, state);
    }

    public static boolean simulatesPhysics(Mob mob) {
        State state = states.get(mob);
        return !mob.level().isClientSide && mob.isNoAi() && mob.isAlive() && !mob.isRemoved() && state != null
                && !state.owners.isEmpty();
    }

    public static void tick(LivingEntity target) {
        State state = states.get(target);
        if (state == null) return;
        long now = target.level().getGameTime();
        state.owners.values().removeIf(lease -> lease.until < now);
        if (!target.isAlive() || target.isRemoved() || state.owners.isEmpty()
                || WorldHooks.hasJumpinJackFlashGravity(target) || WorldHooks.hasDiverZip(target)) restore(target);
    }

    private static void apply(LivingEntity target, State state) {
        if (target instanceof Mob mob) {
            mob.setNoAi(true);
            mob.xxa = mob.yya = mob.zza = 0;
            mob.setJumping(false);
        }
        var selected = state.owners.entrySet().stream().min(
                Comparator.<Map.Entry<UUID, Lease>>comparingDouble(e -> e.getValue().distance)
                .thenComparing(Map.Entry::getKey)).orElseThrow().getValue();
        int amplifier = GravityAPI.flipAmplifier(selected.direction);
        var effect = target.getEffect(ModEffects.GRAVITY_FLIP);

        if (effect == null || effect.getAmplifier() != amplifier || effect.getDuration() <= 10) {
            Services.PLATFORM.entityData(target).remove("cmoon_gravity");
            if (effect != null && effect.getAmplifier() != amplifier) target.removeEffect(ModEffects.GRAVITY_FLIP);
            target.addEffect(new MobEffectInstance(ModEffects.GRAVITY_FLIP, 20, amplifier, false, false));
        }
        state.amplifier = amplifier;
        ((IGravityEntity) target).roundabout$setGravityDirection(selected.direction);
    }

    public static void restore(LivingEntity target) {
        State state = states.remove(target);
        var data = Services.PLATFORM.entityData(target);
        if (!data.contains(BACKUP)) return;
        var backup = data.getCompound(BACKUP);
        data.remove(BACKUP);

        if (target instanceof Mob mob && backup.contains("noAi")) mob.setNoAi(backup.getBoolean("noAi"));
        var current = target.getEffect(ModEffects.GRAVITY_FLIP);
        boolean ours = state == null || current == null || current.getAmplifier() == state.amplifier;
        if (ours) {
            data.remove("cmoon_gravity");
            target.removeEffect(ModEffects.GRAVITY_FLIP);
            if (WorldHooks.hasJumpinJackFlashGravity(target) || WorldHooks.hasDiverZip(target)) return;
            Direction original = Direction.from3DDataValue(backup.getInt("direction"));
            if (backup.contains("effect")) {
                var saved = MobEffectInstance.load(backup.getCompound("effect"));
                int elapsed = (int) Math.max(0, target.level().getGameTime() - backup.getLong("at"));
                if (saved != null && (saved.isInfiniteDuration() || saved.getDuration() > elapsed)) {
                    target.addEffect(new MobEffectInstance(saved.getEffect(),
                            saved.isInfiniteDuration() ? -1 : saved.getDuration() - elapsed, saved.getAmplifier(),
                            saved.isAmbient(), saved.isVisible(), saved.showIcon()));
                    if (backup.getBoolean("owned")) data.putBoolean("cmoon_gravity", true);
                } else original = Direction.DOWN;
            }
            ((IGravityEntity) target).roundabout$setGravityDirection(original);
        }
        protectLanding(target);
    }

    public static void protectLanding(LivingEntity target) {
        target.resetFallDistance();
        Services.PLATFORM.entityData(target).putLong("cmoon_field_landing", target.level().getGameTime() + 1200);
        Services.PLATFORM.entityData(target).putLong("cmoon_field_released", target.level().getGameTime());
    }

    public static void clear() {
        for (LivingEntity target : new ArrayList<>(states.keySet())) restore(target);
        states.clear();
    }
}
