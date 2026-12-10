package net.hydra.jojomod.entity.substand;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.RoundaboutLoadServer;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.mixin.PlayerEntity;
import net.hydra.jojomod.mixin.justice.JusticeCreeper;
import net.hydra.jojomod.mixin.justice.JusticeZombie;
import net.hydra.jojomod.particles.ColorParticleOptions;
import net.hydra.jojomod.stand.powers.PowersGER;
import net.hydra.jojomod.stand.powers.PowersGreenDay;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.List;
import java.util.Objects;

public class MoldSporesEntity extends StandEntity {
    public float range = ClientNetworking.getAppropriateConfig().greenDaySettings.moldDefaultRange;
    public int lifetime = 600;
    public int lifetime_add = 150;

    public MoldSporesEntity(EntityType<? extends StandEntity> $$0, Level $$1) {
        super($$0, $$1);
    }

    @Override
    public void tick() {


        this.setFadeOut((byte) 1);
        boolean client = this.level().isClientSide();
        LivingEntity user = this.getUser();
        StandUser StandUU = (StandUser) user;
        if (StandUU != null) {
            if (!(StandUU.roundabout$getStandPowers() instanceof PowersGreenDay)) {
                this.discard();
                return;
            }
        }else {
            discard();
            return;
        }

        lifetime--;
        if (lifetime < 1) {
            this.discard();
        }


        if((StandUU.roundabout$getStandPowers() instanceof PowersGreenDay PGD)){
            if (user.isUsingItem() && user.getMainHandItem().getItem().getFoodProperties() != null) {
                if (user.isUsingItem() && user.getMainHandItem().getItem().getFoodProperties().getNutrition() > 0) {
                    if (ClientNetworking.getAppropriateConfig().greenDaySettings.eatingCancelsMold) {
                        this.discard();
                        PGD.setCooldown(PowerIndex.SKILL_4, ClientNetworking.getAppropriateConfig().greenDaySettings.moldSpreadForceCooldown);
                    }
                }
            }

            if(PGD.MoldGone){
                this.discard();
            }
        }
        if (!getUser().isAlive()) {
            this.discard();
        }


        if (this.getDeltaMovement().y > 0.2) {
            this.setDeltaMovement(this.getDeltaMovement().add(0, -00.06, 0));
        } else {
            this.setDeltaMovement(0, -0.2, 0);
        }
        if (!client) {
            if (!onGround()) {
                range += (float) (0.09 * ((double) ClientNetworking.getAppropriateConfig().greenDaySettings.moldGrowthRate / 100));
                //this.setDeltaMovement(0,-0.4,0);
            }
            if (range > ClientNetworking.getAppropriateConfig().greenDaySettings.moldMaxSize) {
                range = ClientNetworking.getAppropriateConfig().greenDaySettings.moldMaxSize;
            }
        }
        List<Entity> damages = MainUtil.genHitbox(this.level(), this.getX(), this.getY(), this.getZ(), range, range, range);
        for (int j = 0; j < damages.size(); j++) {
            if (Objects.nonNull(this.getUser())) {
                Entity entity = damages.get(j);
                if (entity instanceof LivingEntity LV) {
                    if (PowerTypes.isInADifferentExistence(this,LV)) {
                        continue;
                    }
                byte skin = PowersGreenDay.PART_FIVE_GREEN_DAY;
                if (StandUU.roundabout$getStandPowers() instanceof PowersGreenDay PGD) {
                    skin = PGD.standSkin;
                }
                ((StandUser) entity).setMoldSkin(skin);
                    ((StandUser) entity).SetInMoldTicks(3);
                }

            }
        }
        if (!client) {
            tickeffect();
            int color = PowersGreenDay.defaultMoldDustColor();
            Vector3f dustColor = PowersGreenDay.defaultFloatDustColor();
            if (User != null && ((StandUser) User).roundabout$getStandPowers() instanceof PowersGreenDay PGD) {
                color = PGD.getMoldParticleColor();
                dustColor = PGD.getFloatDustParticleColor();
            }
            MainUtil.sendParticlesIfPossible(this,this.level(),ColorParticleOptions.fromPackedColor(ModParticles.MOLD_DUST, color),
                    this.getX(),
                    this.getY(),
                    this.getZ(),
                    (int) (((int) range ^ 3) * 0.5) + 1, range / 2, range / 2, range / 2, 0.005);

            MainUtil.sendParticlesIfPossible(this,this.level(),new DustParticleOptions(dustColor, 2f),
                    this.getX(),
                    this.getY(),
                    this.getZ(),
                    (int) (((int) range ^ 3) * 0.125) + 1, range / 2, range / 2, range / 2, 0.005);
            S2CPacketUtil.sync_mold_duration(lifetime, this.getId());
            S2CPacketUtil.sync_mold_range(range, this.getId());
        }
        /*
        if(client){
            Roundabout.LOGGER.info("ClientRange= " + range);
        }else{
            Roundabout.LOGGER.info("ServerRange= " + range);
        }
        */
        super.tick();
    }


    public void tickeffect() {
        List<Entity> damages = MainUtil.genHitbox(this.level(), this.getX(), this.getY(), this.getZ(), range, range, range);
        for (int j = 0; j < damages.size(); j++) {
            if (Objects.nonNull(this.getUser())) {
                Entity entity = damages.get(j);
                //boolean down = previousYpos > entity.getY() + 0.1;

                boolean isStand = (entity instanceof StandEntity);
                boolean isBoss = (MainUtil.isBossMob(entity));

                if (entity instanceof LivingEntity LV && User != null) {
                    if (PowerTypes.isInADifferentExistence(this,LV)) {
                        continue;
                    }

                    if (!((StandUser) entity).roundabout$getStandPowers().isStoppingTime()
                            && !((StandUser) entity).roundabout$isBubbleEncased()
                            && !isStand
                            && !(PowerTypes.isInADifferentExistence(entity,this))
                            && !isBoss
                            && ((StandUser) entity).GoingDown()
                            && !(entity instanceof FallenMob)
                            && ((StandUser) entity).getJumpImmunityTicks() < 1
                            && !((LivingEntity) entity).hasEffect(MobEffects.SLOW_FALLING)
                            && !entity.equals(User)) {
                        if ((!((PowersGreenDay) ((StandUser) User).roundabout$getStandPowers()).allies.contains(entity.getStringUUID())) || !(User instanceof Player)) {

                            if (((StandUser) entity).roundabout$getStandPowers() instanceof PowersGER) {
                                // trigger RTZ for green day user and clear mold
                                MainUtil.triggerRTZ(User, (LivingEntity) entity);
                                this.discard();
                                return;
                            }

                            float fallDistance = (((StandUser) entity).getStaringYPos() - (float) entity.getPosition(1).y());

                            int color = ((PowersGreenDay) ((StandUser) User).roundabout$getStandPowers()).getMoldParticleColor();
                            double width = entity.getBbWidth() / 2;
                            double height = entity.getBbHeight() / 2;
                            MainUtil.sendParticlesIfPossible(this,this.level(),
                                    ColorParticleOptions.fromPackedColor(ModParticles.MOLD, color), entity.getX(),
                                    (entity.getY() + height / 2), entity.getZ(), 13, width, height, width, 0);


                            //((StandUser) entity).DoMoldTick();
                            // if(((LivingEntity) entity).getHealth() <= 4){
                            //     lifetime += 200;
                            //     range += 4;
                            //}
                                double damage = 0;
                                if (MainUtil.getReducedDamage(entity)) {
                                    damage = 2;
                                } else {
                                    damage = 4;
                                }
                                damage = (int) (damage * (fallDistance * 0.6F));
                                if ((!(fallDistance > ClientNetworking.getAppropriateConfig().greenDaySettings.playerMinFalldistance) && (entity instanceof Player))){
                                    damage=0.1;
                                }
                                entity.hurt(ModDamageTypes.of(this.level(), ModDamageTypes.DISINTEGRATION), (float) (damage * (ClientNetworking.getAppropriateConfig().greenDaySettings.moldDMGPlayersMultiplier / 100F)));
                                ((StandUser)entity).roundabout$setJumpImunityTicks(4);
                                if (!entity.isAlive()) {
                                    range += 2;
                                    if (lifetime_add > 0) {
                                        lifetime += lifetime_add;
                                        lifetime_add -= 10;
                                    }
                                    entity.discard();
                                }
                                if (Math.random() < 0.2) {
                                    ((StandUser) User).roundabout$getStandPowers().addEXP(1);
                                }

                        }
                    }
                }
            }

        }
    }

    @Override
    public boolean isInvulnerableTo(DamageSource $$0) {
        return true;
    }


    @Override
    public boolean fireImmune() {
        return true;
    }


    /**
     * USER_ID is the mob id of the stand's user. Needs to be stored as an int,
     * because clients do not have access to UUIDS.
     */
    protected static final EntityDataAccessor<Integer> USER_ID = SynchedEntityData.defineId(SeperatedLegsEntity.class,
            EntityDataSerializers.INT);


    @Override
    public boolean hasNoPhysics() {
        return false;
    }


    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.GENERIC_KILL) || source.is(DamageTypes.FELL_OUT_OF_WORLD)){
            discard();
            return false;
        }
        return false;
    }


    public static AttributeSupplier.Builder createStandAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED,
                0.2F).add(Attributes.MAX_HEALTH, 20.0).add(Attributes.ATTACK_DAMAGE, 2.0);
    }

    @Override
    public boolean isNoGravity() {
        return false;
    }

    @Override
    public boolean standHasGravity() {
        return false;
    }


    public boolean standCanShowName() {
        return false;
    }

    @Override
    protected boolean isHorizontalCollisionMinor(Vec3 $$0) {
        return super.isHorizontalCollisionMinor($$0);
    }
}
