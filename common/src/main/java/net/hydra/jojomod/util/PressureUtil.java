package net.hydra.jojomod.util;

import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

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

            if (pressure > 0) {     //aca excluyo si en area cuando lo haga
                addPressure(entity, -1);
            } else if (pressure < 0) {
                addPressure(entity, 1);
            }
        }
    }
}