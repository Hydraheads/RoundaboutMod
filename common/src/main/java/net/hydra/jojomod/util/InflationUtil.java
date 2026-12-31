package net.hydra.jojomod.util;

import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.fates.powers.AbilityScapeBasis;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersWhiteAlbum;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.server.Main;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class InflationUtil {

    ///From 0 to 10
    public static int getBalloonsLevel(Entity entity){
        if (entity instanceof LivingEntity LE) {
            return Mth.clamp((int) ((StandUser) LE).roundabout$getBalloonLevel() / 10, 0, 10);
        }
        return 0;
    }

    ///From 0 to 110
    public static int getBalloonsLevelScale(Entity entity){
        if (entity instanceof LivingEntity LE) {
            return Math.max(0, (int) ((StandUser) LE).roundabout$getBalloonLevel());
        }
        return 0;
    }

    public static boolean shouldFloat(Entity entity){
        if(entity instanceof LivingEntity LE) {
            return getBalloonsLevel(LE) == 6;
        }
        return false;
    }

    public static void resetBalloon(Entity entity) {
        if (entity instanceof LivingEntity LE) {
            StandUser su = ((StandUser) LE);
            su.roundabout$setBalloonLevel(0);
           // su.roundabout$setBalloonFloating(false);
        }
    }

    public static void setBalloon(Entity entity, int heat) {
        if (entity instanceof LivingEntity LE) {
            if(entity instanceof Player P && (P.isSpectator() || P.isCreative()) || !MainUtil.isActuallyALivingEntityNoCap(entity) || LE instanceof StandEntity) {
                return;
            }
            StandUser su = ((StandUser) LE);
            su.roundabout$setBalloonLevel(Mth.clamp(heat, 0, 110));
        }
    }

    public static void popBalloon(Entity entity, LivingEntity self) {
        if (entity instanceof LivingEntity LE) {
            StandUser su = ((StandUser) LE);
            if(su.roundabout$getBalloonLevel() > 0) {
                float i = Mth.clamp((float) (((StandUser) entity).roundabout$getBalloonLevel() / 15f), 0, 8);
                DamageSource sauce = ModDamageTypes.of(entity.level(), ModDamageTypes.TWO_HUNDRED_BALLOONS_POP, self);

                if (!entity.level().isClientSide()){
                    //TODO:SANITY CHECK THIS POO POO
                    entity.level().playSound(null,entity.blockPosition(), ModSounds.EXPLOSIVE_BUBBLE_POP_EVENT,
                            SoundSource.PLAYERS, 2F, (float)(1.38+(Math.random()*0.09)));
                }
                entity.hurt(sauce, i);
                if (getBalloonsLevel(entity) >= 10){
                    MainUtil.makeBleed(entity, 1, 300, self);
                    MainUtil.makeMobBleed(entity);
                } else if (getBalloonsLevel(entity) >= 7){
                    MainUtil.makeBleed(entity, 1, 200, self);
                    MainUtil.makeMobBleed(entity);
                } else if (getBalloonsLevel(entity) > 4){
                    MainUtil.makeBleed(entity, 0, 100, self);
                }
                su.roundabout$setBalloonLevel(0);
                su.roundabout$setBalloonFloating(false);
                if(entity instanceof Mob mob){
                    mob.setTarget(self);
                }
            }
        }
    }

    public static void addBalloon(Entity entity, int amt) {
        if (PowerTypes.isErasingTime(entity)) {
            return;
        }
        if (entity instanceof StandEntity) {
            return;
        }

        if(entity instanceof Player P && (P.isSpectator() || P.isCreative()) || !MainUtil.isActuallyALivingEntityNoCap(entity)) {
            return;
        }
        if (entity instanceof LivingEntity LE){
                StandUser su = ((StandUser) LE);
                int heat = su.roundabout$getBalloonLevel();
                heat = Mth.clamp(heat + amt, 0, 110);
                su.roundabout$setBalloonLevel(heat);
        }

    }

    public static void tickBalloon(Entity entity){
        if (entity instanceof LivingEntity LE) {
            if(((StandUser)LE).roundabout$getBalloonLevel() <= 0){
                if(!LE.isInWater()) {
                    if (LE.onGround()) {
                        ((StandUser) LE).roundabout$setBalloonFloating(false);
                    }
                }
            }

            if (LE instanceof Player PE && (PE.isCreative() || PE.isSpectator())) {
                if (getBalloonsLevelScale(entity) != 0) {
                    resetBalloon(PE);
                }
                return;
            } else if (!MainUtil.isActuallyALivingEntityNoCap(entity)){
                if (getBalloonsLevelScale(entity) != 0) {
                    resetBalloon(entity);
                }
                return;
            }
            StandUser su = ((StandUser)LE);
            int heat = su.roundabout$getBalloonLevel();
            if(LE instanceof Mob mob && mob.getTarget() != null || LE instanceof Player){
                if(entity.tickCount % 5 == 0) {
                    heat = Mth.clamp(heat - 1, 0, 110);
                    su.roundabout$setBalloonLevel(heat);
                }
            }
            if(su.roundabout$getBalloonLevel() >= 110){
                InflationUtil.popBalloon(entity, null);
            }
        }
    }

}
