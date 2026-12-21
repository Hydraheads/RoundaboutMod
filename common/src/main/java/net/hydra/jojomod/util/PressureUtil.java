package net.hydra.jojomod.util;

import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersOzonBaby;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class PressureUtil {

    public static boolean hasPressure(Entity entity) {
        return getPressure(entity) != 0;
    }

    public static int getPressure(Entity entity) {
        if (entity instanceof LivingEntity LE) {
            return ((StandUser) LE).roundabout$getPressure();
        }
        return 0;
    }

    public static void setPressure(Entity entity, int pressure) {
        if (entity.level().isClientSide()) {
            return;
        }

        if (entity instanceof LivingEntity LE) {
            ((StandUser) LE).roundabout$setPressure(pressure);
        }
    }

    public static void addPressure(Entity entity, int amount) {
        if (entity instanceof StandEntity) {
            return;
        }

        setPressure(entity, getPressure(entity) + amount);
    }

    public static void resetPressure(Entity entity) {
        setPressure(entity, 0);
    }
    public static void increaseAttackerPressure(
            LivingEntity victim, DamageSource source) {

        if (victim.level().isClientSide()) {
            return;
        }

        if (victim.getMainHandItem().is(ModBlocks.OZON_BABY.asItem())
                || victim.getOffhandItem().is(ModBlocks.OZON_BABY.asItem())) {

            if (source.getEntity() instanceof LivingEntity attacker
                    && attacker != victim) {

                addPressure(attacker, 10);
            }
        }
    }
    public static void tickPressure(Entity entity) {

        if (entity.level().isClientSide()) {
            return;
        }

        if (!(entity instanceof LivingEntity LE)
                || entity instanceof StandEntity
                || !entity.isAlive()) {
            return;
        }

        int pressure = getPressure(entity);

        if (pressure == 0) {
            return;
        }

        if (entity.tickCount % 20 == 0) {

            if (pressure >= 100) {

                MainUtil.makeBleed(LE, 2, 40, null);
                LE.hurt(LE.damageSources().generic(), 2.0F);
                MainUtil.makeMobBleed(LE);

            } else if (pressure > 75) {

                MainUtil.makeBleed(LE, 1, 40, null);

            } else if (pressure > 40) {

                MainUtil.makeBleed(LE, 0, 40, null);
            }
            if (!isInsidePressureZone(entity)) {
                if (pressure > 0) {
                    addPressure(entity, -1);
                } else if (pressure < 0) {
                    addPressure(entity, 1);
                }
            }
        }
    }
    private static final Map<ServerLevel, Map<BlockPos, Double>>
            pressureZones = new WeakHashMap<>();
    public static void registerPressureZone(
            ServerLevel level, BlockPos pos, double radius) {

        pressureZones.computeIfAbsent(level, key -> new HashMap<>())
                .put(pos.immutable(), radius);
    }
    public static boolean isInsidePressureZone(Entity entity) {

        if (!(entity.level() instanceof ServerLevel level)) {
            return false;
        }

        Map<BlockPos, Double> zones = pressureZones.get(level);

        if (zones == null) {
            return false;
        }

        zones.keySet().removeIf(pos ->
                !level.hasChunkAt(pos)
                        || !level.getBlockState(pos).is(ModBlocks.OZON_BABY));

        for (Map.Entry<BlockPos, Double> zone : zones.entrySet()) {

            BlockPos pos = zone.getKey();
            double radius = zone.getValue();

            if (entity.distanceToSqr(
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5) <= radius * radius) {

                return true;
            }
        }

        return false;
    }
    public static void applyPressureArea(
            Level level, BlockPos pos, double radius, int amount) {

        if (level.isClientSide()) {
            return;
        }

        AABB area = new AABB(pos).inflate(radius);

        for (LivingEntity LE : level.getEntitiesOfClass(
                LivingEntity.class, area)) {

            if (LE instanceof StandEntity
                    || !LE.isAlive()
                    || ((StandUser) LE).roundabout$getStandPowers()
                    instanceof PowersOzonBaby) {
                continue;
            }

            if (LE.distanceToSqr(
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5) <= radius * radius) {

                addPressure(LE, amount);
            }
        }
    }
}