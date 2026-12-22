package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IMob;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPlayerEntityServer;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.ThrownObjectEntity;
import net.hydra.jojomod.entity.stand.GoldExperienceEntity;
import net.hydra.jojomod.entity.stand.GoldExperienceRequiemEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.SavedSecond;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.presets.TWAndSPSharedPowers;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class PowersGER extends PowersGoldExperience {
    private static final byte GO_BACK_TO_GE = 100;

    public PowersGER(LivingEntity self) {
        super(self);
    }

    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersGER(entity);
    }

    @Override
    public StandEntity getNewStandEntity() {
        byte skin = ((StandUser) this.getSelf()).roundabout$getStandSkin();
        if (skin == GoldExperienceEntity.DEIMOS) {
            return ModEntities.GOLD_EXPERIENCE_REQUIEM_DEIMOS.create(this.getSelf().level());
        }
        return ModEntities.GOLD_EXPERIENCE_REQUIEM.create(this.getSelf().level());
    }

    private static final byte RTZ_SHORT = 40;

    public boolean canUseRequiem() {
        return false;
    }

    public boolean isRequiemStand() {
        return true;
    }

    ItemStack originalDisc;

    public boolean hasNormalGEDisc() {
        return originalDisc != null && !originalDisc.isEmpty();
    }

    public void setOriginalDisc(ItemStack disc) {
        originalDisc = disc;
        saveDiscAndSync();
    }

    @Override
    public void onStandSwitch() {
        if (!this.self.level().isClientSide()) {
            if (standArrow != null && !standArrow.isEmpty()) {
                giveStandArrowBack();
            }
            if (hasNormalGEDisc()) {
                ((StandUser) self).roundabout$setStandDisc(originalDisc);
                originalDisc = null;
            }
        }
        super.onStandSwitch();
    }

    @Override
    public float getPickMiningSpeed() {
        return 15F;
    }
    @Override
    public float getAxeMiningSpeed() {
        return 10F;
    }
    @Override
    public float getSwordMiningSpeed() {
        return 10F;
    }
    @Override
    public float getShovelMiningSpeed() {
        return 10F;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        if (originalDisc != null) {
            CompoundTag compoundtag = new CompoundTag();

            if (self instanceof Player PE && !(originalDisc.getItem() instanceof MaxStandDiscItem)) {
                IPlayerEntity IPE = ((IPlayerEntity) PE);
                if (originalDisc.getItem() instanceof StandDiscItem SD && !SD.standPowers.isSecondaryStand()) {
                    originalDisc.getOrCreateTagElement("Memory").putByte("Level",
                            (byte) Math.max(IPE.roundabout$getStandLevel() - 1, 0));
                    originalDisc.getOrCreateTagElement("Memory").putInt("Experience", IPE.roundabout$getStandExp());
                    originalDisc.getOrCreateTagElement("Memory").putBoolean("BonusSkin", IPE.roundabout$getUnlockedBonusSkin());
                }
            }

            tag.put("roundabout.originalDisc", originalDisc.save(compoundtag));
        }
        super.addAdditionalSaveData(tag);
    }

    protected boolean giveArrowOnLoad() {
        return false; // prevent from the requiem transformation giving this arrow back before it is time
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        if (tag.contains("roundabout.originalDisc", 10)) {
            CompoundTag compoundtag = tag.getCompound("roundabout.originalDisc");
            originalDisc = ItemStack.of(compoundtag);
        }

        super.readAdditionalSaveData(tag);
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == GO_BACK_TO_GE) {
            if (!this.self.level().isClientSide() && hasNormalGEDisc()) {
                boolean hadStandOut = ((StandUser) self).roundabout$getStand() != null;
                goBackToGE();
                if (hadStandOut) {
                    ((StandUser) self).roundabout$summonStand(self.level(), true, true);
                }
            }
            return true;
        }
        return super.setPowerOther(move, lastMove);
    }

    @Override
    public boolean replaceHudActively() {
        return hasNormalGEDisc() && geConfig().maxRequiemTime != -1;
    }

    public void goBackToGEClient() {
        tryPowerPacket(GO_BACK_TO_GE);
    }

    public void goBackToGE(){
        setPowerNone();
        ItemStack arrowToReturn = standArrow;
        standArrow = null;

        ((StandUser) self).roundabout$setStandDisc(originalDisc);
        ((StandUser) self).roundabout$getStandPowers().onStandSwitchInto();
        if (((StandUser) self).roundabout$getStandPowers() instanceof PowersGoldExperience GE) {
            GE.idlePos = idlePos;
            GE.standSkin = standSkin;
            GE.resolvePoints = resolvePoints;
            if (arrowToReturn != null && !arrowToReturn.isEmpty()) {
                GE.standArrow = arrowToReturn;
                GE.giveStandArrowBack();
            } else {
                GE.saveDiscAndSync();
            }
        }

        if (((StandUser) self).roundabout$getStand() != null) {
            ((StandUser) self).roundabout$getStand().discard();
            ((StandUser) self).roundabout$setStand(null);
        }
    }

    @Override
    public void tickPower() {
        super.tickPower();
        if (hasNormalGEDisc() && !(geConfig().maxRequiemTime == -1)) {
            int maxSeconds = geConfig().maxRequiemTime;
            if (maxSeconds <= 0) {
                resolvePoints = 0f;
            } else {
                float drainPerTick = getNeededResolvePoints() / (maxSeconds * 20.0f);
                resolvePoints -= drainPerTick;
            }

            if (!this.self.level().isClientSide() && resolvePoints <= 0f) {
                goBackToGE();
                ((StandUser) self).roundabout$summonStand(self.level(), true, true);
            }
        }
    }

    @Override
    public boolean interceptIncomingHarm(DamageSource source, float amount) {
        Entity direct = source.getDirectEntity();
        Entity shooter = source.getEntity();
        Entity culprit = shooter != null ? shooter : direct;

        if (culprit != null && !source.is(ModDamageTypes.GO_BEYOND) && culprit != this.getSelf()) {
            if (direct != null && direct != shooter && direct instanceof IEntityAndData directData) {
                SavedSecond projectileSecond = directData.roundabout$getLastSavedSecond();
                if (projectileSecond != null) {
                    projectileSecond.loadTime(direct);
                }
            }

            if (culprit instanceof LivingEntity livingCulprit) {
                if (livingCulprit.isPassenger()) {
                    livingCulprit.stopRiding();
                }
                if (((TimeStop) livingCulprit.level()).isTimeStoppingEntity(livingCulprit)
                        && ((StandUser) livingCulprit).roundabout$getStandPowers() instanceof TWAndSPSharedPowers tsPowers) {
                    tsPowers.resumeTime();
                }
                IEntityAndData iData = (IEntityAndData) livingCulprit;
                SavedSecond lastSecond = iData.roundabout$getLastSavedSecond();
                if (lastSecond != null) {
                    Vec3 startPos = livingCulprit.position();
                    float startYaw = livingCulprit.getYRot();
                    float startPitch = livingCulprit.getXRot();

                    lastSecond.resetHealth = false;
                    lastSecond.loadTime(livingCulprit);
                    setDazed(livingCulprit, (byte) 60);
                    ((StandUser)livingCulprit).roundabout$sealStand(60);

                    if (livingCulprit instanceof ServerPlayer victim) {
                        Vec3 endPos = victim.position();
                        float endYaw = victim.getYRot();
                        float endPitch = victim.getXRot();
                        S2CPacketUtil.sendStartRTZPacket(
                                victim,
                                startPos,
                                endPos,
                                startYaw,
                                startPitch,
                                endYaw,
                                endPitch
                        );
                    }
                }
                if (livingCulprit.isUsingItem()) {
                    livingCulprit.stopUsingItem();
                }
                if (livingCulprit instanceof Mob mb && !MainUtil.isBossMob(mb)) {
                    mb.getNavigation().stop();
                    if (!MainUtil.blockConfusionTicks(mb)) {
                        ((IMob) mb).roundabout$setConfusionTicks(60);
                    }
                }
            }

            if (this.getSelf() instanceof ServerPlayer gerUser) {
                Vec3 selfPos = gerUser.position();
                float selfYaw = gerUser.getYRot();
                float selfPitch = gerUser.getXRot();
                S2CPacketUtil.sendStartRTZPacket(
                        gerUser,
                        selfPos,
                        selfPos,
                        selfYaw,
                        selfPitch,
                        selfYaw,
                        selfPitch
                );
            }
            if (this.self instanceof ServerPlayer pl && !ConfigManager.getClientConfig().goldExperienceSettings.showRTZSkyboxUser) {
                S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), RTZ_SHORT);
            }
            return true;
        }

        return super.interceptIncomingHarm(source, amount);
    }

    // infinite death start

    public static void tryTriggerInfiniteDeath(ServerPlayer serverPlayer, DamageSource source) {
        if (source != null && source.is(ModDamageTypes.GER_STAND) && ClientNetworking.getAppropriateConfig().goldExperienceSettings.enableInfiniteDeath) {
            // look at PlayerEntityServer for how the death loop is handled
            IPlayerEntity ipe = (IPlayerEntity) serverPlayer;
            if (ipe.rdbt$getGerDeathLoops() <= 0) {
                ipe.rdbt$setGerDeathLoops(10);
                ((IPlayerEntityServer) serverPlayer).roundabout$setTemporaryGerSpawn(serverPlayer.blockPosition());
            }
        }
    }

    // infinite death end

    // Buffs

    //cooldowns

    private int cooldownReduction = 5 * 20;
    protected int getDNACooldown() {
        return geConfig().goldExperienceCooldownDNA - cooldownReduction;
    };
    protected int getAnimalCreationCooldown() {
        int cooldown = geConfig().goldExperienceCooldownAnimal;

        if(animalType == AnimalTypes.SNAKE.id || animalType == AnimalTypes.PIRAHNA.id || animalType == AnimalTypes.BAT.id) {
            cooldown += 200;
        }
        if(animalType == AnimalTypes.FROG.id || animalType == AnimalTypes.BEE.id) {
            cooldown += 100;
        }
        return cooldown - cooldownReduction;
    };
    protected int getHealCooldown() {
        return geConfig().goldExperienceCooldownHeal - cooldownReduction;
    };
    protected int getLifeSensorCooldown() {
        return geConfig().goldExperienceCooldownLifeSensor - cooldownReduction;
    };
    protected int getItemImbueCooldown() {
        return geConfig().goldExperienceCooldownItemImbue - cooldownReduction;
    };
    protected int getLifePunchCooldown() {
        return geConfig().goldExperienceCooldownLifePunch - cooldownReduction;
    };
    protected int getVineCooldown() {
        return geConfig().goldExperienceCooldownVine;
    };
    protected int getTreeCooldown() {
        return geConfig().goldExperienceCooldownTree - cooldownReduction;
    };
    protected int getBrambleCooldown() {
        return geConfig().goldExperienceCooldownBramble - cooldownReduction;
    };
    protected int getBushCooldown() {
        return geConfig().goldExperienceCooldownBush - cooldownReduction;
    };

    // for life punch

    @Override
    protected int getLifePunchStunDuration() {
        return 55;
    }

    // for bush grow

    @Override
    protected int getBushRadius() {
        return 8;
    }

    // for item throw (raw spaghetti laser beam) start

    @Override
    public boolean canSnipe() {
        return true;
    }

    @Override
    public float getShotAccuracy() {
        return 0.0F;
    }

    @Override
    public float getThrowAngle() {
        return 0.0F;
    }

    @Override
    public float getThrowAngle2() {
        return 0.0F;
    }

    @Override
    public byte getThrowStyleType(){
        return ThrownObjectEntity.GERTHROW;
    }

    // for item throw (raw spaghetti laser beam) start

    // for damage start

    @Override
    public float getBrambleDamage(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.8F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(7F));
        }
    }

    @Override
    public float getThornDamage(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(5F));
        }
    }

    @Override
    public float getLifePunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(2F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(10F));
        }
    }

    @Override
    public float getPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(2.55F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(6));
        }
    }

    @Override
    public float getHeavyPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(2.7F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(8));
        }
    }
    @Override
    public float getBarrageFinisherStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(3.8F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(8));
        }
    }
    @Override
    public float getBarrageDamagePlayer(){
        return levelupDamageMod(multiplyPowerByStandConfigPlayers(9));
    }
    @Override
    public float getBarrageDamageMob(){
        return levelupDamageMod(multiplyPowerByStandConfigMobs(19));
    }

    private float attackSpeedModifier() {return 0.65f; } /// faster than Silver Chariot

    @Override
    public boolean setPowerAttack() {
        //dogael forgot to add the item throw check
        StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
        if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()
                && (!standEntity.getHeldItem().isEmpty() || standEntity.getFirstPassenger() != null)) {
            return super.setPowerAttack();
        }

        if (this.activePowerPhase >= 3) {
            this.activePowerPhase = 1;
        } else {
            this.activePowerPhase++;
            if (this.activePowerPhase == 3) {
                this.attackTimeMax= Math.round(ClientNetworking.getAppropriateConfig().generalStandSettings.finalStandPunchInStringCooldown*attackSpeedModifier())
                        + (getMeltLevel()*3) + getExtraPunchTime();
            } else {
                this.attackTimeMax= Math.round(ClientNetworking.getAppropriateConfig().generalStandSettings.standPunchCooldown*attackSpeedModifier())
                        + (getMeltLevel()*3) + getExtraPunchTime();
            }

        }

        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.ATTACK);
        this.setAttackTime(0);

        animateStand(this.activePowerPhase);
        poseStand(OffsetIndex.ATTACK);
        return true;
    }

    // for damage end

    // for sounds start

    @Override
    public SoundEvent getBarrageChargeSound() {
        if (!PowerTypes.hasStandActive(self)) {
            return super.getBarrageChargeSound();
        }
        return ModSounds.GER_BARRAGE_WINDUP_EVENT;
    }

    @Override
    public void playBarrageNoise(int hitNumber, Entity entity) {
        if (!this.self.level().isClientSide()) {
            if (hitNumber % 2 == 0)
                playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.GER_BARRAGE_HIT_EVENT, SoundSource.PLAYERS, 1.1F, 1F);
        }
    }

    @Override
    public float getBarrageChargePitch() {
        if (!PowerTypes.hasStandActive(self)) {
            return super.getBarrageChargePitch();
        }
        return 1.0F;
    }

    @Override
    public SoundEvent getSoundFromByte(byte soundChoice) {
        if (soundChoice == BARRAGE_NOISE) {
            return ModSounds.GER_MUDA_RUSH_EVENT;
        }
        if (soundChoice == RTZ_SHORT) {
            return ModSounds.RTZ_SHORT_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }

    @Override
    public SoundEvent getGrabNoise() {
        return ModSounds.GER_BLOCK_GRAB_EVENT;
    }



    // for sounds end

    // for skins start

    @Override
    /*The stand is named on the disc so we just use that*/
    public Component getStandName(){
        ItemStack disc = ((StandUser)this.getSelf()).roundabout$getStandDisc();
        if (!disc.isEmpty() && disc.getItem() instanceof StandDiscItem SDI){
            return Component.translatable(SDI.getDescriptionId() + ".desc.short");
        }
        return Component.empty();
    }

    // for skins end

    // for icons start

    @Override
    public ResourceLocation getIconYes(int slot) {
        return StandIcons.SQUARE_REQUIEM;
    }

    // for icons end

    // for particles start

    @Override
    public SimpleParticleType getImpactParticle() {
        SimpleParticleType punchpart;
        float random = (float) (Math.random()*3);
        if (random > 2){
            punchpart = ModParticles.REQUIEM_PUNCH_IMPACT_A;
        } else if (random > 1){
            punchpart = ModParticles.REQUIEM_PUNCH_IMPACT_B;
        } else {
            punchpart = ModParticles.REQUIEM_PUNCH_IMPACT_C;
        }
        return punchpart;
    }

    // for particles end
}