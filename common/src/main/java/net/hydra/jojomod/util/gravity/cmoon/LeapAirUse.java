package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.platform.Services;


import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.world.entity.LivingEntity;

public final class LeapAirUse {
    private static final String KEY = "cmoon_leap_air_used";

    private LeapAirUse() {}

    public static void begin(LivingEntity entity) {
        var data = Services.PLATFORM.entityData(entity);
        if (!data.contains(KEY)) data.putBoolean(KEY, false);
    }

    public static boolean available(LivingEntity entity) {
        return !Services.PLATFORM.entityData(entity).getBoolean(KEY);
    }

    public static void consume(LivingEntity entity) {
        var data = Services.PLATFORM.entityData(entity);
        if (data.contains(KEY)) data.putBoolean(KEY, true);
    }

    public static void tick(LivingEntity entity) {
        if (entity.level().isClientSide) return;
        var data = Services.PLATFORM.entityData(entity);
        if (!data.contains(KEY) || !entity.onGround() || entity.isPassenger()
                || entity.getDeltaMovement().y > .05) return;
        var support = GravityAPI.surfaceContactBox(entity, GravityAPI.getGravityDirection(entity));
        if (entity.level().getBlockCollisions(entity, support).iterator().hasNext()) data.remove(KEY);
    }
}
