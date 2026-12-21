package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.entity.projectile.PWBigStarEntity;
import net.hydra.jojomod.entity.projectile.PWStarEntity;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.particles.ColorParticleOptions;
import net.hydra.jojomod.particles.PlanetWavesMeteorWarning;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Mob;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.PWBigMeteorEntity;
import net.hydra.jojomod.entity.projectile.PWMeteorEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.Arrays;
import java.util.List;

import static net.hydra.jojomod.entity.stand.PlanetWavesEntity.*;

public class PowersPlanetWaves extends NewDashPreset {
    public PowersPlanetWaves(LivingEntity self) {super(self);}

    static final byte
    CLIENT_SYNC = 100,
    CLIENT_SYNC_OFF = 101;

    @Override
    public StandEntity getNewStandEntity(){
            byte skin = ((StandUser) this.getSelf()).roundabout$getStandSkin();
            if (skin == PlanetWavesEntity.COSMIC) {
                return ModEntities.PLANET_WAVES_COSMIC.create(this.getSelf().level());
            } else if (skin == PlanetWavesEntity.COCONUT){
                return ModEntities.PLANET_WAVES_COCONUT.create(this.getSelf().level());
            }else if (skin == PlanetWavesEntity.EXILED){
                return ModEntities.PLANET_WAVES_EXILED.create(this.getSelf().level());
            }
        return ModEntities.PLANET_WAVES.create(this.getSelf().level());
    }

    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersPlanetWaves(entity);
    }

    @Override
    public List<Byte> getPosList(){
        return humanoidPosList();
    }

    @Override
    public boolean isWip(){
        return true;
    }
    @Override
    public Component ifWipListDevStatus(){
        return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.GREEN);
    }
    @Override
    public Component ifWipListDev(){
        return Component.literal(  "Lloyd10 & 14Kacper").withStyle(ChatFormatting.DARK_GREEN);
    }
    @Override
    public List<Byte> getSkinList(){

        if (isTravelling || isPreSinking || isSinking || targetingstand) {
            if (getStandEntity(this.getSelf()) instanceof PlanetWavesEntity BE) {
                List<Byte> list = Lists.newArrayList();
                list.add(BE.getSkin());
                return list;
            }
        } else {

            List<Byte> $$1 = Lists.newArrayList();
            $$1.add(PlanetWavesEntity.PART_6_SKIN);
            $$1.add(PlanetWavesEntity.MANGA_SKIN);
            if (this.getSelf() instanceof Player PE) {
                byte Level = ((IPlayerEntity) PE).roundabout$getStandLevel();
                ItemStack goldDisc = ((StandUser) PE).roundabout$getStandDisc();
                boolean bypass = PE.isCreative() || (!goldDisc.isEmpty() && goldDisc.getItem() instanceof MaxStandDiscItem);
                if (Level > 1 || bypass) {
                    $$1.add(PlanetWavesEntity.BLUE_SKIN);
                    $$1.add(PlanetWavesEntity.PURPLE_SKIN);
                    $$1.add(PlanetWavesEntity.GREEN_SKIN);
                    $$1.add(PlanetWavesEntity.HALLOWEEN);
                    $$1.add(PlanetWavesEntity.GRAPESODA);
                }
                if (Level > 2 || bypass) {
                    $$1.add(PlanetWavesEntity.OCEAN_WAVES);
                    $$1.add(PlanetWavesEntity.SYMPHONY_WAVES);
                    $$1.add(PlanetWavesEntity.COCONUT);
                }
                if (Level > 3 || bypass) {
                    $$1.add(PlanetWavesEntity.SPARTA);
                    $$1.add(PlanetWavesEntity.SPARTA2);
                    $$1.add(PlanetWavesEntity.EXILED);
                }
                if (((IPlayerEntity) PE).roundabout$getUnlockedBonusSkin() || bypass) {
                    $$1.add(PlanetWavesEntity.COSMIC);
                }
            }

            return $$1;
        }
        return null;
    }

    @Override public Component getSkinName(byte skinId) {
        switch (skinId)
        {
            case PART_6_SKIN -> {return Component.translatable("skins.roundabout.planet_waves.base");}
            case MANGA_SKIN  -> {return Component.translatable("skins.roundabout.planet_waves.manga");}
            case BLUE_SKIN  -> {return Component.translatable("skins.roundabout.planet_waves.blue");}
            case PURPLE_SKIN  -> {return Component.translatable("skins.roundabout.planet_waves.purple");}
            case GREEN_SKIN  -> {return Component.translatable("skins.roundabout.planet_waves.green");}
            case OCEAN_WAVES  -> {return Component.translatable("skins.roundabout.planet_waves.ocean_waves");}
            case SYMPHONY_WAVES  -> {return Component.translatable("skins.roundabout.planet_waves.symphony_waves");}
            case SPARTA  -> {return Component.translatable("skins.roundabout.planet_waves.sparta");}
            case SPARTA2  -> {return Component.translatable("skins.roundabout.planet_waves.sparta2");}
            case HALLOWEEN  -> {return Component.translatable("skins.roundabout.planet_waves.halloween");}
            case COSMIC  -> {return Component.translatable("skins.roundabout.planet_waves.cosmic");}
            case GRAPESODA  -> {return Component.translatable("skins.roundabout.planet_waves.grapesoda");}
            case COCONUT  -> {return Component.translatable("skins.roundabout.planet_waves.coconut");}
            case EXILED  -> {return Component.translatable("skins.roundabout.planet_waves.exiled");}
        }
        return Component.translatable("skins.roundabout.planet_waves.base");

    }
    public ResourceLocation getIconYes(int slot){
        if (slot == 4 && this.isRedicon())
            return StandIcons.SQUARE_ICON_BLOOD;
        return super.getIconYes(slot);
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        setSkillIcon(context, x, y, 1, StandIcons.PLANET_WAVES_METEOR_SHOWER, PowerIndex.SKILL_1);
        setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);

        if (isHoldingSneak()) {
            if(inmeteorgriefing()) {
                setSkillIcon(context, x, y, 2, StandIcons.PLANET_WAVES_METEOR_GRIEFING, PowerIndex.NO_CD);
            } else setSkillIcon(context, x, y, 2, StandIcons.PLANET_WAVES_METEOR_GRIEFING_OFF, PowerIndex.NO_CD);
            if (canExecuteMoveWithLevel(MeteorTrackingLevel())) {
                if(!inmeteortracking() && !ClientNetworking.getAppropriateConfig().PlanetWavesSettings.PWtrackingmessage){
                    setSkillIcon(context, x, y, 4, StandIcons.PLANET_WAVES_METEOR_TRACKING_OFF, PowerIndex.SKILL_4_SNEAK);
                }else setSkillIcon(context, x, y, 4, StandIcons.PLANET_WAVES_METEOR_TRACKING, PowerIndex.SKILL_4_SNEAK);
            } else {
                setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.SKILL_4_SNEAK);
            }
        } else {
            if(!lalala) {
                if (this.self.getY() > 319) {
                    setSkillIcon(context, x, y, 2, StandIcons.PLANET_WAVES_COSMIC_ICON, PowerIndex.SKILL_2);
                } else setSkillIcon(context, x, y, 2, StandIcons.PLANET_WAVES_BIG_METEOR, PowerIndex.SKILL_2);
            } else {
                setSkillIcon(context, x, y, 2, StandIcons.PLANET_WAVES_FORCED_DISINTEGRATION, PowerIndex.NO_CD);
            }
            if (canExecuteMoveWithLevel(StandTargetingLevel()) && !isCanonMovesOnly()) {
                if (!instandtargeting()) {
                    setSkillIcon(context, x, y, 4, StandIcons.PLANET_WAVES_STAND_TARGETING, PowerIndex.SKILL_4);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.PLANET_WAVES_STAND_RETRIEVING, PowerIndex.SKILL_4);
                }
            } else {
                setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.SKILL_4);
            }
        }
    }
    public boolean isRedicon() {return redicon;}
    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        if (activeP == PowerIndex.SKILL_1 || activeP == PowerIndex.SKILL_2 || activeP == PowerIndex.SKILL_2_SNEAK) {
            if (isTravelling) {
                return true;
            }
        }

        if (activeP == PowerIndex.SKILL_4) {
            if(isBlockInvalidForTargeting()){
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean isStandEnabled() {
        return ClientNetworking.getAppropriateConfig().PlanetWavesSettings.enablePlanetWaves;

    }

    public int StandTargetingLevel(){
        return 4;
    }
    public int MeteorTrackingLevel(){
        return 2;
    }
    @Override
    public byte getMaxLevel(){
        return 4;
    }

    public boolean isCanonMovesOnly(){
        return ClientNetworking.getAppropriateConfig().PlanetWavesSettings.PWCanonMovesOnly;
    }

    @Override
    public int getExpForLevelUp(int currentLevel){
        int amt;
        if (currentLevel == 1) {
            amt = 100;
        } else if (currentLevel == 2){
            amt = 200;
        } else {
            amt = 400;
        }
        amt= (int) (amt*(getLevelMultiplier()));
        return amt;
    }

    @Override
    public void levelUp(){
        if (!this.getSelf().level().isClientSide() && this.getSelf() instanceof Player PE){
            IPlayerEntity ipe = ((IPlayerEntity) PE);
            byte level = ipe.roundabout$getStandLevel();
            if (level == 4) {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.max.both").
                        withStyle(ChatFormatting.AQUA), true);
            } else { if(level== 3){
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.both").
                        withStyle(ChatFormatting.AQUA), true);
                }else ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.skins").
                    withStyle(ChatFormatting.AQUA), true);
            }
        }
        super.levelUp();
    }
    private boolean redicon=false;
    private boolean targetingstand = false;
    private boolean tracking = true;
    private boolean griefing = false;
    private boolean trackingBeforeTargeting = false;
    private Vec3 standTargetPos = null;
    private Vec3 standSurfacePos = null;
    private Vec3 standTargetLook = null;
    private Vec3 standApproachDir = null;
    public boolean instandtargeting(){
        return this.targetingstand;
    }
    public boolean inmeteortracking(){
        return this.tracking;
    }
    public boolean inmeteorgriefing(){
        return this.griefing;
    }
    private PWBigMeteorEntity bigMeteor = null;
    public void nullBigMeteor(){
        bigMeteor = null;
        lalala  = false;
        S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersPlanetWaves.CLIENT_SYNC_OFF, 0);
    }

    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower) {
            case PowersPlanetWaves.CLIENT_SYNC -> {
                Entity ent = self.level().getEntity(data);
                if(ent instanceof PWBigMeteorEntity BM) {
                    bigMeteor = BM;
                    lalala = true;
                }
            }
            case PowersPlanetWaves.CLIENT_SYNC_OFF -> {
                bigMeteor = null;
                lalala = false;
            }
        }
    }

    private void unlockcosmic() {
        if (isTravelling) return;
        if (this.onCooldown(PowerIndex.SKILL_1)) return;
        if (this.self.level().isClientSide()) return;

        if (this.getSelf() instanceof Player PE) {
            Level lv = this.getSelf().level();
            ItemStack goldDisc = ((StandUser) PE).roundabout$getStandDisc();
            StandUser user = (StandUser) PE;
            IPlayerEntity ipe = (IPlayerEntity) PE;
            boolean bypass = PE.isCreative() || (!goldDisc.isEmpty() && goldDisc.getItem() instanceof MaxStandDiscItem);

            if (!ipe.roundabout$getUnlockedBonusSkin() && !bypass && this.self.getY() > 319) {
                ipe.roundabout$setUnlockedBonusSkin(true);
                playSoundIfPossible(self.level(),null, PE.getX(), PE.getY(),
                        PE.getZ(), ModSounds.UNLOCK_SKIN_EVENT, PE.getSoundSource(), 2.0F, 1.0F);
                sendParticlesIfPossible(self.level(),ParticleTypes.END_ROD, PE.getX(),
                        PE.getY() + PE.getEyeHeight(), PE.getZ(),
                        10, 0.5, 0.5, 0.5, 0.2);
                user.roundabout$setStandSkin(PlanetWavesEntity.COSMIC); //COSMIC
                ((ServerPlayer) PE).displayClientMessage(
                        Component.translatable("unlock_skin.roundabout.planet_waves_cosmic"), true);
                user.roundabout$summonStand(lv, true, false);
            }
        }
        bigmeteor();
    }
    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move) {
            case PowerIndex.POWER_1 -> { // Meteor Shower
                meteorshower();
                return true;
            }
            case PowerIndex.POWER_2 -> { // Big Meteor
                if(bigMeteor != null){
                    meteorDisappearance();
                } else {
                    if (this.self.getY() > 319) {
                        unlockcosmic();
                    } else {
                        bigmeteor();
                    }
                }
                return true;
            }
            case PowerIndex.POWER_4 -> { // Stand Targeting or Stand Retrieving
                if (!instandtargeting()) {
                    attemptStandTargeting();
                } else {
                    attemptStandRetrieving();
                }
                return true;
            }
            case PowerIndex.POWER_4_SNEAK -> { // Meteor Tracking
                if (!inmeteortracking()) {
                    attemptMeteorTracking();
                } else {
                    attemptMeteorNotTracking();
                }
                return true;
            }
            case PowerIndex.POWER_2_SNEAK -> { // Griefing Toggle
                switchGriefing();
            }
        }
        return super.setPowerOther(move, lastMove);
    }
    public void switchGriefing(){
        if (!isClient() && this.self instanceof Player) {
            if (!griefing) {
                griefing = true;
            }
            else{
                griefing = false;
            }
            saveDiscAndSync();
        }
    }
    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        $$0.putBoolean("meteorGriefing", this.griefing);
        $$0.putBoolean("meteorTracking", this.tracking);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
        if ($$0.contains("meteorGriefing")) {
            griefing = $$0.getBoolean("meteorGriefing");
            tracking = $$0.getBoolean("meteorTracking");
        }
    }
    public void attemptStandTargeting(){
        if(canExecuteMoveWithLevel(StandTargetingLevel()) && !isCanonMovesOnly()) {
            standtargeting();
        }
    }
    public void attemptStandRetrieving(){
        if(canExecuteMoveWithLevel(StandTargetingLevel()) && !isCanonMovesOnly()) {
            usertargeting();
        }
    }
    public void attemptMeteorTracking(){
        if(canExecuteMoveWithLevel(MeteorTrackingLevel())) {

            meteortracking();
        }
    }
    public void attemptMeteorNotTracking(){
        if(canExecuteMoveWithLevel(MeteorTrackingLevel())) {
            meteornottracking();
        }
    }
    @Override
    public void tickStandRejection(MobEffectInstance effect) {
        if (!this.getSelf().level().isClientSide()) {
            if (effect.getDuration() == 15) {
                Level level = this.getSelf().level();
                Vec3 origin = this.self.position();

                playSoundIfPossible(self.level(),null, this.self.blockPosition(),
                        ModSounds.PLANET_WAVES_METEOR_SHOWER_EVENT,
                        SoundSource.PLAYERS, 1F, 1F);

                for (int i = 0; i < 5; i++) {
                    double angle = this.self.getRandom().nextDouble() * Math.PI * 2.0;
                    double radius = 2.0 + this.self.getRandom().nextDouble() * 3.0;

                    double spawnX = origin.x + Math.cos(angle) * radius;
                    double spawnZ = origin.z + Math.sin(angle) * radius;
                    double spawnY = origin.y + 18.0 + this.self.getRandom().nextDouble() * 6.0;

                    Vec3 spawnPos = new Vec3(spawnX, spawnY, spawnZ);
                    Vec3 targetPos = origin.add(0, this.self.getBbHeight() * 0.5, 0);
                    Vec3 direction = targetPos.subtract(spawnPos).normalize();

                    PWMeteorEntity meteor = new PWMeteorEntity(this.self, level);
                    meteor.setUser(this.self);
                    meteor.setOwner(this.self);
                    meteor.setTargetPos(targetPos);
                    meteor.setPunishesOwner(true);

                    meteor.absMoveTo(spawnPos.x, spawnPos.y, spawnPos.z);
                    meteor.storeVec = spawnPos;
                    meteor.setOldPosAndRot2();
                    meteor.shoot(direction.x, direction.y, direction.z, 1.2F, 0.0F);
                    BlockState state = level.getBlockState(meteor.blockPosition());
                    if(state != null && state.is(Blocks.WATER)){
                        return;
                    }

                    meteor.setMeteorScale(0.5F);
                    PowerTypes.copyPlaneOfExisting(self,meteor);
                    level.addFreshEntity(meteor);
                }
            }
        }
    }

    protected final Vec3 calculateViewVector(float p_20172_, float p_20173_) {
        float f = p_20172_ * ((float)Math.PI / 180F);
        float f1 = -p_20173_ * ((float)Math.PI / 180F);
        float f2 = Mth.cos(f1);
        float f3 = Mth.sin(f1);
        float f4 = Mth.cos(f);
        float f5 = Mth.sin(f);
        return new Vec3((double)(f3 * f4), (double)(-f5), (double)(f2 * f4));
    }

    public BlockHitResult getTargetPos() {
        Vec3 vec3d = this.getSelf().getEyePosition(0);
        Vec3 vec3d2 = this.getSelf().getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * 60, vec3d2.y * 60, vec3d2.z * 60);
        return this.getSelf().level().clip(new ClipContext(vec3d, vec3d3,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));

    }

    public Vec3 getRotations(Entity target, Entity attractiveFella) {
        if (attractiveFella != null) {
            Vec3 targetPos = getTargetPos().getLocation();
            if (target != null) {
                targetPos = target.getEyePosition(1);
            }
            double x = (targetPos.x() - attractiveFella.getPosition(0).x());
            double z = (targetPos.z() - attractiveFella.getPosition(0).z());
            float rot = (float) (Math.atan2(z, x) - Math.PI / 2);

            double hy = (targetPos.y() - (attractiveFella.getEyePosition().y -0.1));
            double hd = Math.sqrt(Math.pow(x, 2) + Math.pow(z, 2));

            float hrot = (float) (Math.atan2(hd, hy) + Math.PI/2);
            return new Vec3(hrot, rot, 0);
        }
        return new Vec3(0,0,0);

    }

    private void meteorshower() {
        if(isTravelling)return;
        if (this.onCooldown(PowerIndex.SKILL_1)) return;
        if (this.self.level().dimension() == Level.NETHER) return;
        boolean isEmergency = false;

        Level level = this.self.level();
        if (level.isClientSide()) return;
        float trueXrot = Math.min(self.getViewXRot(1f), 89.9f);
        Vec3 viewVectorTrue = this.calculateViewVector(trueXrot, self.getViewYRot(1f));

        Vec3 eyePos = this.self.getEyePosition(1.0F);
        Vec3 lookVec = viewVectorTrue.normalize();
        Vec3 lookVecEmergency = new Vec3(lookVec.x, 0, lookVec.z).normalize();

        double spawnDistance = 30;

        Vec3 spawnPos = eyePos.add(lookVec.scale(spawnDistance));
        Vec3 spawnPos2 = eyePos.add(lookVecEmergency.scale(spawnDistance));

        if (this.self.level().dimension() != Level.END) {
            double minSpawnY;
            if (instandtargeting() && standTargetPos != null) {
                minSpawnY = standTargetPos.y + 2.0; // no nacer debajo del nivel del objetivo
            } else {
                minSpawnY = this.self.getY() + 2.0;
            }
            if (spawnPos.y < minSpawnY) {
                isEmergency = true;
                spawnPos = spawnPos2;
            }
        }
        Vec3 targetPos;

        if (instandtargeting() && standTargetPos != null) {

            targetPos = standTargetPos;

        } else if (this.isHoldingSneak()) {


            targetPos = new Vec3(
                    this.self.getX(),
                    this.self.getY() - 0.5D,
                    this.self.getZ()
            );

        } else {

            targetPos = new Vec3(
                    this.self.getEyePosition(1.0F).x,
                    this.self.getEyePosition(1.0F).y - 0.15,
                    this.self.getEyePosition(1.0F).z);
        }

        Vec3 direction = targetPos.subtract(spawnPos).normalize();

        PWMeteorEntity meteor = new PWMeteorEntity(this.self, level);
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if(skn == PlanetWavesEntity.EXILED){
            meteor = new PWStarEntity(this.self, level);
        }
        meteor.setSkin(getFireballColor());
        meteor.setTargetPos(targetPos);
        meteor.setUser(this.self);
        meteor.setOwner(this.self);
        meteor.setTrackingUser(inmeteortracking() && !instandtargeting());

        meteor.absMoveTo(spawnPos.x, spawnPos.y, spawnPos.z);
        BlockState state = level.getBlockState(meteor.blockPosition());
        if(state != null && state.is(Blocks.WATER)){
            return;
        }
        meteor.storeVec = spawnPos;
        meteor.setOldPosAndRot2();
        meteor.shoot(direction.x, direction.y, direction.z, 1.8F, 0.0F);
        meteor.shootDirection = new Vec3(direction.x, direction.y, direction.z);
        meteor.setChain(0, true);
        meteor.griefing = inmeteorgriefing();
        PowerTypes.copyPlaneOfExisting(self,meteor);
        level.addFreshEntity(meteor);

        if(!inmeteortracking() || instandtargeting()) {
            pingPingson(isEmergency, instandtargeting(), lookVecEmergency, lookVec, meteor);
        } else {
            pingRepeatson(meteor);
        }

        if (meteor.getTrackingUser()){
            meteor.isTracked = true;
        }

        playSoundIfPossible(self.level(),null, this.self.blockPosition(),
                ModSounds.PLANET_WAVES_METEOR_SHOWER_EVENT,
                net.minecraft.sounds.SoundSource.PLAYERS, 0.5F, 1.0F);

        this.setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig()
                .PlanetWavesSettings.meteorshowerCooldown);
        if (this.getSelf() instanceof ServerPlayer sp) {
            S2CPacketUtil.sendCooldownSyncPacket(sp, PowerIndex.SKILL_1,
                    ClientNetworking.getAppropriateConfig().PlanetWavesSettings.meteorshowerCooldown);
        }
        syncStandMode();
    }

    public boolean checkIfThePingIsNotInTheAir(BlockPos bpos, BlockState bState){
        //Do not question this abomination of code :/
        BlockPos east = BlockPos.containing(bpos.getX() + 1, bpos.getY(), bpos.getZ());
        BlockPos north = BlockPos.containing(bpos.getX(), bpos.getY(), bpos.getZ() - 1);
        BlockPos south = BlockPos.containing(bpos.getX(), bpos.getY(), bpos.getZ() + 1);
        BlockPos west = BlockPos.containing(bpos.getX() - 1, bpos.getY(), bpos.getZ());
        BlockPos up = BlockPos.containing(bpos.getX(), bpos.getY() + 1, bpos.getZ());
        BlockPos down = BlockPos.containing(bpos.getX(), bpos.getY() - 1, bpos.getZ());

        BlockState bEast = self.level().getBlockState(east);
        BlockState bWest = self.level().getBlockState(west);
        BlockState bNorth = self.level().getBlockState(north);
        BlockState bSouth = self.level().getBlockState(south);
        BlockState bUp = self.level().getBlockState(up);
        BlockState bDown = self.level().getBlockState(down);

        if(bEast.isAir() && bWest.isAir() && bNorth.isAir() && bSouth.isAir() && bUp.isAir() && bDown.isAir()){
            return false;
        }

        return true;
    }

    private void pingPingson(boolean isEmergency, boolean targetsStand, Vec3 one, Vec3 two, Entity meteor){
        Vec3 vec3d = targetsStand && this.getStandEntity(self) != null ? this.getStandEntity(self).getEyePosition(0) : self.getEyePosition(0);
        Vec3 vec3d2 = isEmergency ? one : two;
        if(instandtargeting() && this.getStandEntity(self) != null) {
            Vec3 vec3d20 = getRotations(meteor, this.getStandEntity(self));
            vec3d2 = calculateViewVector((float) vec3d20.x() * 180 / (float) Math.PI + 180, (float) vec3d20.y * 180 / (float) Math.PI);
        }
        Entity target = self;
        Vec3 vec3d3 = vec3d.add(vec3d2.x * 27, vec3d2.y * 27, vec3d2.z * 27);
            BlockHitResult blockHit = target.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, target));
            BlockPos bpos = blockHit.getBlockPos().relative(blockHit.getDirection());
        BlockPos evilBPos = BlockPos.containing(bpos.getCenter());
        BlockState bState = self.level().getBlockState(evilBPos);
        if (!self.level().isClientSide()) {
            if (checkIfThePingIsNotInTheAir(evilBPos, bState)) {
                ((ServerLevel) target.level()).sendParticles(
                        ColorParticleOptions.fromPackedColor(ModParticles.PW_METEOR_WARNING, 0xffea00),
                        bpos.getX() + 0.5, bpos.getY() + 0.5, bpos.getZ() + 0.5,
                        0, 0, 0, 0, 0.0
                );
            }
        }
    }

    public void pingRepeatson(Entity meteor){
        Vec3 vec3d = self.getEyePosition(0);
        Vec3 vec3d20 = getRotations(meteor, self);
        Vec3 vec3d2 = calculateViewVector((float) vec3d20.x() * 180 / (float) Math.PI + 180, (float) vec3d20.y * 180 / (float) Math.PI);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * 27, vec3d2.y * 27, vec3d2.z * 27);
        BlockHitResult blockHit = self.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, self));
        BlockPos bpos = blockHit.getBlockPos().relative(blockHit.getDirection());
        BlockPos evilBPos = BlockPos.containing(bpos.getCenter());
        BlockState bState = self.level().getBlockState(evilBPos);
        if (!self.level().isClientSide()) {
            if(checkIfThePingIsNotInTheAir(evilBPos, bState)) {
                if (meteor.distanceTo(self) > MainUtil.cheapDistanceTo(bpos.getX(), bpos.getY(), bpos.getZ(), self.getX(), self.getY(), self.getZ())) {
                    ((ServerLevel) self.level()).sendParticles(
                            ColorParticleOptions.fromPackedColor(ModParticles.PW_METEOR_WARNING_FAST, 0xffea00),
                            bpos.getX() + 0.5, bpos.getY() + 0.5, bpos.getZ() + 0.5,
                            0, 0, 0, 0, 0.0
                    );
                }
            }
        }
    }

    private static class ScheduledMeteor {
        int delay;
        Vec3 spawnPos;
        Vec3 targetPos;

        ScheduledMeteor(int delay, Vec3 spawnPos, Vec3 targetPos) {
            this.delay = delay;
            this.spawnPos = spawnPos;
            this.targetPos = targetPos;
        }
    }

    private final List<ScheduledMeteor> meteorQueue = new java.util.ArrayList<>();

    private void spawnMeteor(Vec3 spawnPos, Vec3 targetPos) {
        Level level = this.self.level();
        if (level.isClientSide()) return;

        Vec3 direction = targetPos.subtract(spawnPos).normalize();

        PWMeteorEntity meteor = new PWMeteorEntity(this.self, level);
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if(skn == PlanetWavesEntity.EXILED){
            meteor = new PWStarEntity(this.self, level);
        }
        meteor.setSkin(skn);
      //  meteor.setFlameParticle(this.getFlameParticle());
        meteor.griefing = inmeteorgriefing();
        meteor.setTargetPos(targetPos);
        meteor.setUser(this.self);
        meteor.setOwner(this.self);

        meteor.absMoveTo(spawnPos.x, spawnPos.y, spawnPos.z);
        meteor.shoot(direction.x, direction.y, direction.z, 1.8F, 0.0F);
        meteor.shootDirection = new Vec3(direction.x, direction.y, direction.z);
        PowerTypes.copyPlaneOfExisting(self,meteor);
        level.addFreshEntity(meteor);
    }

    boolean lalala = false;

    private void bigmeteor() {
        if(isTravelling)return;
        Level level = this.self.level();
        if (level.isClientSide()) return;
        if (this.self.level().dimension() == Level.NETHER) return;
        if (this.onCooldown(PowerIndex.SKILL_2)) return;
        boolean isEmergency = false;
        float trueXrot = Math.min(self.getViewXRot(1f), 89.9f);
        Vec3 viewVectorTrue = this.calculateViewVector(trueXrot, self.getViewYRot(1f));

        Vec3 eyePos = this.self.getEyePosition(1.0F);
        Vec3 lookVec = viewVectorTrue.normalize();
        Vec3 lookVecEmergency = new Vec3(lookVec.x, 0, lookVec.z).normalize();

        double spawnDistance = 30;

        Vec3 spawnPos = eyePos.add(lookVec.scale(spawnDistance));
        Vec3 spawnPos2 = eyePos.add(lookVecEmergency.scale(spawnDistance));

        if (this.self.level().dimension() != Level.END) {
            double minSpawnY;
            if (instandtargeting() && standTargetPos != null) {
                minSpawnY = standTargetPos.y + 2.0; // no nacer debajo del nivel del objetivo
            } else {
                minSpawnY = this.self.getY() + 2.0;
            }
            if (spawnPos.y < minSpawnY) {
                isEmergency = true;
                spawnPos = spawnPos2;
            }
        }

        Vec3 targetPos;

        if (instandtargeting() && standTargetPos != null) {

            targetPos = standTargetPos;

        } else if (this.isHoldingSneak()) {

            targetPos = new Vec3(
                    this.self.getX(),
                    this.self.getY() - 1.0D,
                    this.self.getZ()
            );

        } else {
            targetPos = new Vec3(this.self.getEyePosition(1.0F).x,
                    this.self.getEyePosition(1.0F).y - 0.15,
                    this.self.getEyePosition(1.0F).z);
           // targetPos = this.self.getEyePosition(1.0F);
        }

        Vec3 direction = targetPos.subtract(spawnPos).normalize();

        PWBigMeteorEntity meteor = new PWBigMeteorEntity(this.self, level);
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if(skn == PlanetWavesEntity.EXILED){
            meteor = new PWBigStarEntity(this.self, level);
        }

        meteor.setSkin(getFireballColor());
        meteor.absMoveTo(spawnPos.x, spawnPos.y, spawnPos.z);

        BlockState state = level.getBlockState(meteor.blockPosition());
        if(state != null && state.is(Blocks.WATER)){
            return;
        }
        meteor.setTargetPos(targetPos);
        meteor.setUser(this.self);
        meteor.setOwner(this.self);
        meteor.griefing = inmeteorgriefing();
        boolean targetingActive = instandtargeting();
        meteor.setCraterMultiplier(targetingActive ? 0.9F : 0.7F);
        meteor.shoot(direction.x, direction.y, direction.z, 1.8F, 0.0F);
        meteor.shootDirection = new Vec3(direction.x, direction.y, direction.z);
        PowerTypes.copyPlaneOfExisting(self,meteor);
        bigMeteor = meteor;
        if (this.getSelf() instanceof Player) {
            lalala = true;
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersPlanetWaves.CLIENT_SYNC, meteor.getId());
        }
        level.addFreshEntity(meteor);


        int baseCooldown = ClientNetworking.getAppropriateConfig()
                .PlanetWavesSettings.bigmeteorCooldown;
        int appliedCooldown = targetingActive ? Math.round(baseCooldown * 1.5F) : baseCooldown;

        this.setCooldown(PowerIndex.SKILL_2, appliedCooldown);
        if (this.getSelf() instanceof ServerPlayer sp) {
            S2CPacketUtil.sendCooldownSyncPacket(sp, PowerIndex.SKILL_2, appliedCooldown);
        }
        pingPingson(isEmergency, instandtargeting(),lookVecEmergency, lookVec, meteor);

        playSoundIfPossible(self.level(),
                null,
                this.self.blockPosition(),
                ModSounds.PLANET_WAVES_BIG_METEOR_EVENT,
                net.minecraft.sounds.SoundSource.PLAYERS,
                0.5F,
                1.0F
        );
    }
    private boolean isBlockInvalidForTargeting() {
        Vec3 eyePos = this.self.getEyePosition(1.0F);
        Vec3 lookVec = this.self.getViewVector(1.0F);
        Vec3 endPos = eyePos.add(lookVec.scale(128.0D));

        ClipContext clipContext = new ClipContext(
                eyePos, endPos,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                this.self
        );

        BlockHitResult hitResult = this.self.level().clip(clipContext);

        if (instandtargeting()){
            return false;
        }

        if (hitResult.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = hitResult.getBlockPos();
            var state = this.self.level().getBlockState(pos);
            boolean isFullBlock = state.isCollisionShapeFullBlock(this.self.level(), pos);
            boolean isOpaque = state.canOcclude();
            if (!isFullBlock || !isOpaque) return true;

            if (eyePos.distanceTo(Vec3.atCenterOf(pos)) > 30.0) return true;

            return false;
        }

        return true;
    }
    private net.minecraft.core.Direction standHitDirection = null;
    private boolean isTravelling = false;
    private Vec3 standTravelTarget = null;

    public double buryDepthHorizontal = 0.5; //0 superficie, 1 adentro
    public double buryDepthUp = 0.5;
    public double buryDepthDown = 0.5;

    public float northFacingYaw = 180f;
    public float southFacingYaw = 0f;
    public float eastFacingYaw  = -90f;
    public float westFacingYaw  = 90f;


    private float standTargetYaw = 0f;
    private float standTargetYawAligned = 0f;
    private int startWindUp = 0;
    private float currentStandYawDeg = 0f;
    private float preSinkStartYawDeg = 0f;

    private float syncedTargetYaw = 0f;
    private int clientPreSinkTicks = 0;
    private float clientPreSinkStartYaw = 0f;

    private void standtargeting() {
        Level level = this.self.level();
        if (this.onCooldown(PowerIndex.SKILL_4)) return;
        Vec3 eyePos  = this.self.getEyePosition(1.0F);
        Vec3 lookVec = this.self.getViewVector(1.0F);
        Vec3 endPos  = eyePos.add(lookVec.scale(128.0D));

        ClipContext clipContext = new ClipContext(
                eyePos, endPos,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                this.self
        );
        BlockHitResult hitResult = this.self.level().clip(clipContext);
        if (hitResult.getType() != HitResult.Type.BLOCK) return;

        BlockPos pos = hitResult.getBlockPos();

        var state = this.self.level().getBlockState(pos);
        if (!state.isCollisionShapeFullBlock(this.self.level(), pos) || !state.canOcclude()) return;
        if (state.isAir()) return;
        if (eyePos.distanceTo(Vec3.atCenterOf(pos)) > 30.0) return; //  límite de 30 bloques de stand targeting
        trackingBeforeTargeting = inmeteortracking();
        if (inmeteortracking()) {
            meteornottracking();
        }
        this.standTargetYaw = this.self.getYRot();
        System.out.println("CAST yaw=" + this.standTargetYaw);

        float yawRad = this.standTargetYaw * Mth.DEG_TO_RAD;
        this.standApproachDir = new Vec3(-Mth.sin(yawRad), 0, Mth.cos(yawRad));

        Vec3 blockCenter = Vec3.atLowerCornerOf(pos).add(0.5, 0.5, 0.5);
        Vec3 faceNormal  = Vec3.atLowerCornerOf(hitResult.getDirection().getNormal());
        Vec3 faceCenter  = blockCenter.add(faceNormal.scale(0.5));

        this.standTargetPos = faceCenter;

        boolean isHorizontal = hitResult.getDirection() != net.minecraft.core.Direction.UP
                && hitResult.getDirection() != net.minecraft.core.Direction.DOWN;

        this.standTargetYawAligned = computeAlignedYaw(hitResult.getDirection(), this.standTargetYaw);
        System.out.println("CAST_ALIGNED yaw=" + this.standTargetYawAligned + " dir=" + hitResult.getDirection());

        Vec3 visualFaceCenter = faceCenter;
        if (isHorizontal) {
            StandEntity standForHeight = this.getStandEntity(this.self);
            float standHeight = (standForHeight != null) ? standForHeight.getBbHeight() : 1.95f;
            visualFaceCenter = faceCenter.subtract(0, (standHeight / 2.0) - 0.2f, 0);
        }

        this.standSurfacePos = faceCenter;

        double sinkDepth;
        switch (hitResult.getDirection()) {
            case UP -> {
                sinkDepth = 0.85;
                this.standTravelTarget = visualFaceCenter;
            }
            case DOWN -> {
                sinkDepth = -0.85;
                this.standTravelTarget = visualFaceCenter;
            }
            default -> {
                sinkDepth = 0.0;
                this.standTravelTarget = visualFaceCenter.add(faceNormal.scale(0.85));
            }
        }

        this.sinkTarget = visualFaceCenter.subtract(faceNormal.scale(sinkDepth));
        this.standHitDirection = hitResult.getDirection();
        restrainAnimationType  = 0;

        targetingstand = true;
        isTravelling   = true;
        isSinking      = false;
        buryEffectTick = 0;
        StandEntity stand = this.getStandEntity(this.self);
        startWindUp = 1;
        Vec2 rotation = new Vec2((this.getSelf().getYHeadRot() % 360), this.getSelf().getXRot());
        if (stand instanceof FollowingStandEntity FSE) {
            FSE.setOffsetType(OffsetIndex.LOOSE);
        }
        Vec3 buryStartPos = self.getPosition(1).add(new Vec3(
                Mth.sin(rotation.x * ((float) Math.PI / 180)),
                0,
                -Mth.cos(rotation.x * ((float) Math.PI / 180)))
                .scale(-1.25f));

        stand.absMoveTo(buryStartPos.x, buryStartPos.y, buryStartPos.z, rotation.x, rotation.y);
        if (stand != null) {
           // rotation = new Vec2((this.getSelf().getYHeadRot() % 360), this.getSelf().getXRot());
           // setStandYaw(stand, rotation.x);
        }

        syncStandMode();

        playSoundIfPossible(self.level(),null, this.self.blockPosition(),
                ModSounds.PLANET_WAVES_TARGET_EVENT,
                SoundSource.PLAYERS, 0.5F, 1.0F);

        if (!level.isClientSide()) {
            this.setCooldown(PowerIndex.SKILL_4,
                    ClientNetworking.getAppropriateConfig()
                            .PlanetWavesSettings.standtargetingCooldown);
        }
    }

    private LivingEntity restrainedEntity = null;
    private byte restrainAnimationType = 0; // 0= side  1= above  2= below
    private int grabCooldownTicks = 0;
    private static final int GRAB_COOLDOWN = 60;
    private boolean isSinking = false;
    private Vec3 sinkTarget = null;
    private int restrainHoldTicks = 0;
    private int preSinkTicks = 0;
    private static final int PRE_SINK_DURATION = 10; // 0.5 segundos = 10 ticks
    private boolean isPreSinking = false;

    private void setStandYaw(StandEntity stand, float yawDeg) {
        this.currentStandYawDeg = yawDeg;
        if (stand != null) {
            stand.setStandRotationY(yawDeg * Mth.DEG_TO_RAD);
        }
    }
    private float computeAlignedYaw(net.minecraft.core.Direction dir, float rawYaw) {
        if (dir == null) return rawYaw;
        return switch (dir) {
            case NORTH -> Mth.wrapDegrees(northFacingYaw + 180f);
            case SOUTH -> Mth.wrapDegrees(southFacingYaw + 180f);
            case EAST  -> Mth.wrapDegrees(eastFacingYaw + 180f);
            case WEST  -> Mth.wrapDegrees(westFacingYaw + 180f);
            default    -> rawYaw;
        };
    }
    private BlockPos getBuriedBlockPos() {
        if (standTargetPos == null || standHitDirection == null) return null;

        Vec3 normal = Vec3.atLowerCornerOf(standHitDirection.getNormal());
        Vec3 inside = standTargetPos.subtract(normal.scale(0.5));

        return BlockPos.containing(inside);
    }
    private int buryEffectTick = 0;

    private void playBuriedEffects() {
        if (!(self.level() instanceof ServerLevel level)) return;
        if (standSurfacePos == null) return;

        BlockPos pos = getBuriedBlockPos();
        if (pos == null) return;

        BlockState state = level.getBlockState(pos);
        if (state.isAir()) return;

        sendParticlesIfPossible(self.level(),
                new BlockParticleOption(ParticleTypes.BLOCK, state),
                standSurfacePos.x,
                standSurfacePos.y,
                standSurfacePos.z,
                50,
                0.15, 0.15, 0.15,
                0.02
        );
    }
    private void playBuriedSound() {
        if (!(self.level() instanceof ServerLevel level)) return;

        BlockPos pos = getBuriedBlockPos();
        if (pos == null) return;

        BlockState state = level.getBlockState(pos);

        if (state.isAir()) return;

        SoundType sound = state.getSoundType();

        playSoundIfPossible(self.level(),
                null,
                pos,
                sound.getHitSound(), // o getBreakSound()
                SoundSource.BLOCKS,
                sound.getVolume(),
                sound.getPitch()
        );
    }

    private float whichWayShouldItRotate(){
        Direction dir = standHitDirection;

        if(dir != Direction.UP && dir != Direction.DOWN) {
            if (dir == Direction.NORTH){
                return southFacingYaw;
            } else if (dir == Direction.SOUTH){
                return northFacingYaw;
            } else if (dir == Direction.EAST){
                return westFacingYaw;
            }else if (dir == Direction.WEST){
                return eastFacingYaw;
            }
        } else {
            return verticalFacingRot();
        }
        return 0;
    }

    private float verticalFacingRot(){
        float mdist = 0;
        if(this.getStandEntity(self) != null) {
            float yRod = this.getStandEntity(self).getYRot();
            if(yRod > -45 && yRod < 45){
                mdist = 0;
            } else if (yRod > 45 && yRod < 135){
                mdist = 90;
            }else if (yRod > 135 || yRod < -135){
                mdist = 180;
            }else if (yRod > -135 && yRod < -45){
                mdist = -90;
            }
            return mdist;
        }
        return mdist;
    }

    void applyRotationFRFR(StandEntity stand){
        stand.setYRot(whichWayShouldItRotate());
        stand.setYBodyRot(whichWayShouldItRotate());
        stand.yRotO = whichWayShouldItRotate();
        stand.yBodyRotO = whichWayShouldItRotate();
    }

    int forgetTicks = 0;

    @Override
    public void tickPowerEnd() {
        super.tickPowerEnd();
        if (self.level().isClientSide()) {
            return;
        }

        if(bigMeteor != null && forgetTicks < 200) {
            forgetTicks++;
            if (this.bigMeteor.isRemoved() || this.bigMeteor.getUser() == null || this.bigMeteor.getUser().isDeadOrDying()) {
                bigMeteor = null;
                lalala = false;
                if (this.getSelf() instanceof Player) {
                    S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersPlanetWaves.CLIENT_SYNC_OFF, 0);
                }
            } else {
                if (this.getSelf() instanceof Player) {
                    lalala = true;
                    S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersPlanetWaves.CLIENT_SYNC, bigMeteor.getId());
                }
            }
        }else {
            if (this.getSelf() instanceof Player) {
                bigMeteor = null;
                lalala = false;
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersPlanetWaves.CLIENT_SYNC_OFF, 0);
                forgetTicks = 0;
            }
        }

        for (int i = 0; i < meteorQueue.size(); i++) {
            ScheduledMeteor m = meteorQueue.get(i);
            m.delay--;
            if (m.delay <= 0) {
                spawnMeteor(m.spawnPos, m.targetPos);
                meteorQueue.remove(i);
                i--;
            }
        }
        if(!targetingstand){
            startWindUp = 0;
        } else{
            if(startWindUp >= 1 && startWindUp < 10){
                startWindUp++;
            }
        }


        if (grabCooldownTicks > 0) grabCooldownTicks--;
        StandEntity stand = this.getStandEntity(this.self);
        if (targetingstand && isBuried && stand != null) {
            stand.setYRot(whichWayShouldItRotate());
            stand.setYBodyRot(whichWayShouldItRotate());
            stand.yRotO = whichWayShouldItRotate();
            stand.yBodyRotO = whichWayShouldItRotate();
        }
        // ── 0. CHECK IF BLOCK WAS DESTROYED ────────────────────────────────────
        if (targetingstand && !isTravelling && !isSinking && standTargetPos != null) {
            BlockPos checkPos = BlockPos.containing(standTargetPos.x, standTargetPos.y, standTargetPos.z);
            if (standHitDirection != null) {
                Vec3 normal = Vec3.atLowerCornerOf(standHitDirection.getNormal());
                Vec3 insideBlock = standTargetPos.subtract(normal.scale(0.5));
                checkPos = BlockPos.containing(insideBlock.x, insideBlock.y, insideBlock.z);
            }
            var blockState = this.self.level().getBlockState(checkPos);
            if (!blockState.isCollisionShapeFullBlock(this.self.level(), checkPos) || !blockState.canOcclude() || blockState.isAir()) {
                usertargeting();
            }
        }
        // ── 1a. PHASE 1 — travel to block face ───────────────────────────────
        if (isTravelling && standTravelTarget != null && stand != null) {

            Vec3   current = stand.position();
            Vec3   dir     = standTravelTarget.subtract(current);
            double dist    = dir.length();

            if (dist < 0.3) {
                stand.setPos(standTravelTarget.x, standTravelTarget.y, standTravelTarget.z);
                isTravelling  = false;
                isPreSinking  = true;
                preSinkTicks  = PRE_SINK_DURATION;
                setStandYaw(stand, this.standTargetYawAligned);
                if (standHitDirection != null) {
                    switch (standHitDirection) {
                        case UP   -> animateStand(PlanetWavesEntity.BURY_UPWARDS);
                        case DOWN -> animateStand(PlanetWavesEntity.BURY_DOWNWARDS);
                        default   -> animateStand(PlanetWavesEntity.BURY_HORIZONTAL);
                    }
                }
                syncStandMode();
            } else {
                animateStand(PlanetWavesEntity.FLOATING);

                double speed = Math.min(dist, 0.5);
                Vec3   step  = dir.normalize().scale(speed);
                if(startWindUp >= 10) {
                    stand.setPos(
                            current.x + step.x,
                            current.y + step.y,
                            current.z + step.z
                    );
                }
            }
        }

        // ── 1.5. PRE-SINK — align to the wall before moving inward ───────────

        if (isPreSinking && stand != null) {
            if (preSinkTicks > 0) {
                preSinkTicks--;
            } else {
                isPreSinking = false;
                isSinking    = true;
                syncStandMode();
            }
        }

        // ── 1b. PHASE 2 — sink into block, fully centered/aligned ───────────

        if (isSinking && sinkTarget != null && stand != null) {
            applyRotationFRFR(stand);

            Vec3   current = stand.position();
            Vec3   dir     = sinkTarget.subtract(current);
            double dist    = dir.length();

            buryEffectTick++;
            if (buryEffectTick % 4 == 0) {
                playBuriedEffects();
            }
            if (buryEffectTick % 4 == 0) {
                playBuriedSound();
            }

            if (dist < 0.15) {
                stand.setPos(sinkTarget.x, sinkTarget.y, sinkTarget.z);
                isSinking = false;
                buryEffectTick = 0;
                applyRotationFRFR(stand);
                syncStandMode();
            } else {
                double speed = Math.min(dist, 0.25);
                Vec3   step  = dir.normalize().scale(speed);
                stand.setPos(
                        current.x + step.x,
                        current.y + step.y,
                        current.z + step.z
                );
            }
        }

        // ── 2. BURIED — keep rotation locked to the wall every tick ──────────

        if (!isTravelling && !isSinking && !isPreSinking && targetingstand && stand != null) {
            applyRotationFRFR(stand);
        }

        // ── 2. BURIED — GRAB DETECTION ───────────────────────────────────────
        if (!isTravelling && !isPreSinking && !isSinking && targetingstand && stand != null && !isCanonMovesOnly()) {

            if (restrainedEntity == null && grabCooldownTicks <= 0 && standTargetPos != null && standHitDirection != null) {

                AABB grabBox;
                double reach = 0.8;
                double width = 0.6;

                switch (standHitDirection) {
                    case UP -> grabBox = new AABB(
                            standTargetPos.x - width, standTargetPos.y, standTargetPos.z - width,
                            standTargetPos.x + width, standTargetPos.y + reach, standTargetPos.z + width
                    );
                    case DOWN -> grabBox = new AABB(
                            standTargetPos.x - width, standTargetPos.y - reach, standTargetPos.z - width,
                            standTargetPos.x + width, standTargetPos.y, standTargetPos.z + width
                    );
                    default -> {
                        Vec3 normal = Vec3.atLowerCornerOf(standHitDirection.getNormal());
                        grabBox = new AABB(
                                standTargetPos.x - width, standTargetPos.y - width, standTargetPos.z - width,
                                standTargetPos.x + width, standTargetPos.y + width, standTargetPos.z + width
                        ).expandTowards(normal.scale(reach));
                    }
                }

                List<LivingEntity> nearby = self.level().getEntitiesOfClass(
                        LivingEntity.class,
                        grabBox
                );

                for (LivingEntity entity : nearby) {
                    if (entity.is(this.self))         continue;
                    if (!entity.isAlive())             continue;
                    if (entity.isDeadOrDying())         continue;
                    if(entity.isRemoved())             continue;
                    if(MainUtil.isBossMob(entity))     continue;
                    if (entity instanceof StandEntity) continue;

                    restrainedEntity = entity;
                    restrainHoldTicks = 60; // 3 seconds

                    if (restrainedEntity instanceof Mob mob) mob.setNoAi(true);
                    if (entity instanceof StandUser SU)      SU.roundabout$setRestrainedTicks(60); // 3 seconds

                    byte grabAnim;
                    byte animType;
                    switch (standHitDirection) {
                        case UP -> { grabAnim = PlanetWavesEntity.GRAB_UPWARDS; animType = 1; }
                        case DOWN -> { grabAnim = PlanetWavesEntity.GRAB_DOWNWARDS; animType = 2; }
                        default -> { grabAnim = PlanetWavesEntity.GRAB_HORIZONTAL; animType = 0; }
                    }
                    restrainAnimationType = animType;
                    animateStand(grabAnim);
                    syncStandMode();
                    break;
                }
            }
        }

        // ── 3. HOLD RESTRAINED ENTITY ────────────────────────────────────────
        if (restrainedEntity != null && stand != null) {

            if (restrainedEntity instanceof StandUser SU) {
                SU.roundabout$setRestrainedTicks(20);
            }

            boolean dead = !restrainedEntity.isAlive();
            boolean lost = dead || restrainedEntity.distanceTo(stand) > 4.0;

            if (restrainHoldTicks > 0 && !dead) {
                restrainHoldTicks--;
            }

            if (lost || restrainHoldTicks <= 0) {
                restrainHoldTicks = 0;
                releaseRestrainedEntity(stand);
            } else {
                restrainedEntity.setDeltaMovement(Vec3.ZERO);
                restrainedEntity.hurtMarked = true;
                if (restrainedEntity instanceof Mob mob) {
                    mob.getNavigation().stop();
                    mob.setTarget(null);
                }
                double tpX = standTargetPos.x;
                double tpY = standTargetPos.y;
                double tpZ = standTargetPos.z;
                float direction = this.whichWayShouldItRotate();

                if (standHitDirection == net.minecraft.core.Direction.UP) {
                    tpY += 0.2;
                    if (standApproachDir != null) {
                        double offsetDist = 0.65;
                        double shouldOffsetX = direction == 0 || direction == 180 ? 0 : offsetDist;
                        double shouldOffsetZ = direction == 90 || direction == -90 ? 0 : offsetDist;
                        tpX += standApproachDir.x * shouldOffsetX;
                        tpZ += standApproachDir.z * shouldOffsetZ;
                    }
                } else if (standHitDirection == net.minecraft.core.Direction.DOWN) {
                    tpY -= 2.0;

                    if (standApproachDir != null) {
                        double offsetDist = 0.65;
                        double shouldOffsetX = direction == 0 || direction == 180 ? 0 : offsetDist;
                        double shouldOffsetZ = direction == 90 || direction == -90 ? 0 : offsetDist;
                        tpX += standApproachDir.x * -shouldOffsetX;
                        tpZ += standApproachDir.z * -shouldOffsetZ;
                    }
                }else {
                    tpY += 0.35;
                    if (standApproachDir != null) {
                        double offsetDist = 0.1;
                        double shouldOffsetX = offsetDist;
                        double shouldOffsetZ = offsetDist;
                        if(standHitDirection == Direction.NORTH){
                            shouldOffsetX = 0;
                            shouldOffsetZ = -0.34;
                        } else if (standHitDirection == Direction.SOUTH){
                            shouldOffsetX = 0;
                            shouldOffsetZ = 0.34;
                        } else if(standHitDirection == Direction.WEST){
                            shouldOffsetX = 0.34;
                            shouldOffsetZ = 0;
                        } else if (standHitDirection == Direction.EAST){
                            shouldOffsetX = -0.34;
                            shouldOffsetZ = 0;
                        }
                        tpX += standApproachDir.x * shouldOffsetX;
                        tpZ += standApproachDir.z * shouldOffsetZ;
                    }
                }

                restrainedEntity.teleportTo(tpX, tpY, tpZ);
            }
        }

        // ── 4. RELEASE if stand recalled ─────────────────────────────────────
        if (!targetingstand && restrainedEntity != null) {
            releaseRestrainedEntity(stand);
        }
    }


    private void releaseRestrainedEntity(StandEntity stand) {
        if (restrainedEntity instanceof Mob mob) {
            mob.setNoAi(false);
        }
        if (restrainedEntity instanceof StandUser SU) {
            SU.roundabout$setRestrainedTicks(0);
        }
        restrainedEntity = null;
        grabCooldownTicks = GRAB_COOLDOWN;
        if (stand != null && targetingstand && standHitDirection != null) {
            byte burialAnim = switch (standHitDirection) {
                case UP -> PlanetWavesEntity.BURY_UPWARDS;
                case DOWN -> PlanetWavesEntity.BURY_DOWNWARDS;
                default -> PlanetWavesEntity.BURY_HORIZONTAL;
            };
            this.animateStand(burialAnim);
        } else if (stand != null) {
            this.animateStand(StandEntity.IDLE);
        }
        syncStandMode();
    }

    private void applyBurialPitch(StandEntity stand) {
        if (standHitDirection == null || stand == null) return;
        float extraX;
        switch (standHitDirection) {
            case NORTH, SOUTH, EAST, WEST -> extraX = -90.0F * Mth.DEG_TO_RAD;
            case DOWN  -> extraX = (float) Math.PI;
            default    -> extraX = 0.0F; // UP
        }
        stand.setStandRotationX(extraX);
    }
    private boolean isBuried= false;
    private void usertargeting() {
        Level level = this.self.level();
        if (this.onCooldown(PowerIndex.SKILL_4)) return;
        targetingstand    = false;
        isTravelling      = false;
        isSinking      = false;
        standTravelTarget = null;
        standHitDirection = null;
        standApproachDir  = null;
        buryEffectTick = 0;

        StandEntity stand = this.getStandEntity(this.self);
        releaseRestrainedEntity(stand);

        if (stand instanceof FollowingStandEntity FSE) {
            FSE.setOffsetType(OffsetIndex.FOLLOW);
        }

        standTargetPos = null;
        syncStandMode();

        if (trackingBeforeTargeting) {
            trackingBeforeTargeting = false;
            meteortracking();
        }

        int config = ClientNetworking.getAppropriateConfig().PlanetWavesSettings.usertargetingCooldown;

        if (!level.isClientSide()) {
            this.setCooldown(PowerIndex.SKILL_4,
                    config);
        }

        playSoundIfPossible(self.level(),null, this.self.blockPosition(),
                ModSounds.PLANET_WAVES_TARGET_EVENT,
                SoundSource.PLAYERS, 0.5F, 1.0F);
    }
    private void meteortracking() {
        tracking = true;
        for (PWMeteorEntity meteor : this.self.level().getEntitiesOfClass(
                PWMeteorEntity.class,
                this.self.getBoundingBox().inflate(256))) {

            if (meteor.getStandUser() == this.self && !instandtargeting() && meteor.isTracked) {
               // meteor.setTrackingUser(true);
            }
        }
        if(ClientNetworking.getAppropriateConfig().PlanetWavesSettings.PWtrackingmessage) {
            if (!isClient() && this.self instanceof ServerPlayer PE) {
                PE.displayClientMessage(Component.translatable("text.roundabout.planet_waves.meteor_tracking_message").withStyle(ChatFormatting.RED), true);
            }
        }else redicon=true;

        syncStandMode();
        saveDiscAndSync();
    }
    @Override
    public boolean canInterruptPower(DamageSource sauce, Entity interrupter) {
        if (isTravelling) {
            isTravelling = false;
            isSinking     = false;
            targetingstand = false;
            standTravelTarget = null;
            standTargetPos = null;
            buryEffectTick = 0;

            StandEntity stand = this.getStandEntity(this.self);
            if (stand instanceof FollowingStandEntity FSE) {
                FSE.setOffsetType(OffsetIndex.FOLLOW);
            }

            this.animateStand(StandEntity.IDLE);
            syncStandMode();
            return true;
        }

        if (targetingstand && !isSinking && !isPreSinking) {
            StandEntity stand = this.getStandEntity(this.self);
            boolean interrupted = super.canInterruptPower(sauce, interrupter);
            if (interrupted && stand != null && standHitDirection != null) {
                applyRotationFRFR(stand);
                byte burialAnim = switch (standHitDirection) {
                    case UP   -> PlanetWavesEntity.BURY_UPWARDS;
                    case DOWN -> PlanetWavesEntity.BURY_DOWNWARDS;
                    default   -> PlanetWavesEntity.BURY_HORIZONTAL;
                };
                animateStand(burialAnim);
                syncStandMode();
            }
            return interrupted;
        }

        return super.canInterruptPower(sauce, interrupter);
    }
    private void meteornottracking() {
        tracking = false;

        for (PWMeteorEntity meteor : this.self.level().getEntitiesOfClass(
                PWMeteorEntity.class,
                this.self.getBoundingBox().inflate(256))) {

            if (meteor.getStandUser() == this.self && !meteor.isTracked) {
               // meteor.setTrackingUser(false);
            }
        }
        if(ClientNetworking.getAppropriateConfig().PlanetWavesSettings.PWtrackingmessage) {
            if (!isClient() && this.self instanceof ServerPlayer PE) {
                PE.displayClientMessage(
                        Component.translatable(
                                        "text.roundabout.planet_waves.meteor_tracking_message_off")
                                .withStyle(ChatFormatting.RED),
                        true
                );
            }
        }else redicon=false;
        syncStandMode();
        saveDiscAndSync();
    }
    private void meteorDisappearance() {
        if (this.onCooldown(PowerIndex.SKILL_2_SNEAK)) return;
        if (this.self.level().isClientSide()) return;

        Level level = this.self.level();

        boolean foundMeteor = false;

        List<PWBigMeteorEntity> meteors = level.getEntitiesOfClass(
                PWBigMeteorEntity.class,
                this.self.getBoundingBox().inflate(256)
        );

        for (PWBigMeteorEntity meteor : meteors) {

            if (meteor.getStandUser() == this.self) {
                meteor.forceDisintegrate();
                foundMeteor = true;

                if (level instanceof ServerLevel serverLevel) {
                    sendParticlesIfPossible(self.level(),
                            ParticleTypes.SMOKE,
                            meteor.getX(), meteor.getY(), meteor.getZ(),
                            10,
                            0.2, 0.2, 0.2,
                            0.01
                    );
                }
            }
        }
        if (foundMeteor) {
            playSoundIfPossible(self.level(),
                    null,
                    this.self.blockPosition(),
                    ModSounds.PLANET_WAVES_DISINTEGRATION_EVENT,
                    SoundSource.PLAYERS,
                    0.5F,
                    1.0F
            );

            this.setCooldown(PowerIndex.SKILL_2_SNEAK, 60);
            if (this.getSelf() instanceof ServerPlayer sp) {
                S2CPacketUtil.sendCooldownSyncPacket(sp, PowerIndex.SKILL_2_SNEAK, 60);
            }
        }
    }
    @Override
    public void powerActivate(PowerContext context) {
        switch (context) {

            // Skill 1 → Meteor Shower
            case SKILL_1_NORMAL, SKILL_1_CROUCH, SKILL_1_GUARD, SKILL_1_CROUCH_GUARD -> {
                this.tryPowerPacket(PowerIndex.POWER_1);
            }

            // Skill 2 → Big Meteor
            case SKILL_2_NORMAL, SKILL_2_GUARD, SKILL_2_CROUCH_GUARD -> {
                this.tryPowerPacket(PowerIndex.POWER_2);
            }

            // Skill 3 → Dash
            case SKILL_3_NORMAL, SKILL_3_GUARD, SKILL_3_CROUCH, SKILL_3_CROUCH_GUARD -> {
                dash();
            }

            // Skill 4 → Stand Targeting or Stand Retrieving
            case SKILL_4_NORMAL, SKILL_4_GUARD, SKILL_4_CROUCH_GUARD -> {
                this.tryPowerPacket(PowerIndex.POWER_4);

            }
            case SKILL_4_CROUCH-> {
                this.tryPowerPacket(PowerIndex.POWER_4_SNEAK);

            }
            case SKILL_2_CROUCH-> {
                this.tryPowerPacket(PowerIndex.POWER_2_SNEAK);
            }
        }
    }
    @Override
    public void tickMobAI(LivingEntity attackTarget) {

        if (attackTarget != null
                && attackTarget.isAlive()
                && !this.isDazed(this.getSelf())) {

            double dist = attackTarget.distanceTo(this.getSelf());

            if (this.getActivePower() != PowerIndex.NONE || dist <= 12) {
                rotateMobHead(attackTarget);
            }

            if (!this.onCooldown(PowerIndex.SKILL_1)
                    && activePower == PowerIndex.NONE
                    && !this.self.isUnderWater()) {

                ((StandUser) this.getSelf())
                        .roundabout$tryPower(PowerIndex.POWER_1, true);
            }

            else if (dist > 8
                    && dist <= 30
                    && !this.onCooldown(PowerIndex.SKILL_2)
                    && activePower == PowerIndex.NONE
                    && !this.self.isUnderWater()) {

                double RNG = Math.random();

                if (RNG < 0.2) {
                    ((StandUser) this.getSelf())
                            .roundabout$tryPower(PowerIndex.POWER_2, true);
                }
            }

            if (dist <= 7
                    && (activePower == PowerIndex.NONE
                    || activePower == PowerIndex.ATTACK)) {

                Entity targetEntity = getTargetEntity(this.self, -1);

                if (targetEntity != null && targetEntity.is(attackTarget)) {

                    if (this.attackTimeDuring <= -1) {

                        double RNG = Math.random();

                        if (RNG < 0.25
                                && !this.onCooldown(PowerIndex.SKILL_2)
                                && activePower == PowerIndex.NONE) {

                            ((StandUser) this.getSelf())
                                    .roundabout$tryPower(PowerIndex.POWER_2, true);

                        } else {

                            ((StandUser) this.getSelf())
                                    .roundabout$tryPower(PowerIndex.ATTACK, true);
                        }
                    }
                }
            }

        }
    }
//summon minecraft:zombie ~ ~ ~ {roundabout.StandDisc:{id:"roundabout:max_planet_waves_disc",tag:{Memory:{Pose:0b,Skin:1b}},Count:1b}}
    @Override
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }

    @Override
    public SoundEvent getSoundFromByte(byte soundChoice){
        if (soundChoice == SoundIndex.SUMMON_SOUND) {
            return ModSounds.PLANET_WAVES_SUMMON_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }
    @Override
    public boolean isServerControlledCooldown(byte num){
        if (num == PowerIndex.SKILL_1 || num == PowerIndex.SKILL_2 || num == PowerIndex.SKILL_4 || num == PowerIndex.SKILL_2_SNEAK || num == PowerIndex.SKILL_4_SNEAK){
            return true;
        }
        return super.isServerControlledCooldown(num);
    }
    @Override
    public boolean setPowerNone() {
        boolean result = super.setPowerNone();
        if (targetingstand) {
            StandEntity stand = this.getStandEntity(this.self);
            if (stand instanceof FollowingStandEntity FSE) {
                FSE.setOffsetType(OffsetIndex.LOOSE);
            }

            if (stand != null && !isTravelling && !isSinking && !isPreSinking && standHitDirection != null) {
                applyRotationFRFR(stand);
                byte burialAnim = switch (standHitDirection) {
                    case UP   -> PlanetWavesEntity.BURY_UPWARDS;
                    case DOWN -> PlanetWavesEntity.BURY_DOWNWARDS;
                    default   -> PlanetWavesEntity.BURY_HORIZONTAL;
                };
                animateStand(burialAnim);
                syncStandMode();
            }
        }
        return result;
    }
    @Override
    public void onStandSummon(boolean desummon) {
        super.onStandSummon(desummon);
        if (desummon) {
            StandEntity stand = this.getStandEntity(this.self);
            releaseRestrainedEntity(stand);

            boolean wasTargeting = targetingstand;


            targetingstand     = false;
            isTravelling       = false;
            isSinking          = false;
            isPreSinking       = false;
            standTargetPos     = null;
            standTravelTarget  = null;
            standHitDirection  = null;
            standApproachDir   = null;
            buryEffectTick     = 0;

            if (stand instanceof FollowingStandEntity FSE) {
                FSE.setOffsetType(OffsetIndex.FOLLOW);
            }

            syncStandMode();

            if (wasTargeting) {
                Level level = this.self.level();
                playSoundIfPossible(self.level(),null, this.self.blockPosition(),
                        ModSounds.PLANET_WAVES_TARGET_EVENT,
                        SoundSource.PLAYERS, 0.5F, 1.0F);

                if (!level.isClientSide()) {
                    this.setCooldown(PowerIndex.SKILL_4,
                            ClientNetworking.getAppropriateConfig()
                                    .PlanetWavesSettings.usertargetingCooldown);
                    if (this.getSelf() instanceof ServerPlayer sp) {
                        S2CPacketUtil.sendCooldownSyncPacket(sp, PowerIndex.SKILL_4,
                                ClientNetworking.getAppropriateConfig().PlanetWavesSettings.usertargetingCooldown);
                    }
                }
            }
        } else if (targetingstand) {
            StandEntity stand = this.getStandEntity(this.self);
            if (stand instanceof FollowingStandEntity FSE) {
                FSE.setOffsetType(OffsetIndex.LOOSE);
            }
            if (stand != null && sinkTarget != null) {
                stand.setPos(sinkTarget.x, sinkTarget.y, sinkTarget.z);
                applyRotationFRFR(stand);

                if (restrainedEntity != null) {
                    byte grabAnim = switch (standHitDirection) {
                        case UP   -> PlanetWavesEntity.GRAB_UPWARDS;
                        case DOWN -> PlanetWavesEntity.GRAB_DOWNWARDS;
                        default   -> PlanetWavesEntity.GRAB_HORIZONTAL;
                    };
                    animateStand(grabAnim);
                } else if (standHitDirection != null) {
                    byte burialAnim = switch (standHitDirection) {
                        case UP   -> PlanetWavesEntity.BURY_UPWARDS;
                        case DOWN -> PlanetWavesEntity.BURY_DOWNWARDS;
                        default   -> PlanetWavesEntity.BURY_HORIZONTAL;
                    };
                    animateStand(burialAnim);
                }
                syncStandMode();
                isTravelling = false;
                isSinking    = false;
            }
            syncStandMode();
        }
    }
    @Override
    public void serverQueried() {
        if (self instanceof ServerPlayer pl) {
            S2CPacketUtil.sendGenericIntToClientPacket(
                    pl,
                    PacketDataIndex.S2C_INT_STAND_MODE,
                    targetingstand ? 1 : 0
            );
        }
    }
    private void syncStandMode() {
        if (self instanceof ServerPlayer pl) {
            int mode = 0;
            if (targetingstand) mode |= 1;
            if (tracking)       mode |= 2;
            if (isTravelling)   mode |= 4;
            if (isSinking)      mode |= 8;
            mode |= (restrainAnimationType & 0x3) << 4;   // bits 4-5
            int dirOrdinal = (standHitDirection != null) ? standHitDirection.ordinal() : 0;
            mode |= (dirOrdinal & 0x7) << 6;               // bits 6-8
            if (isPreSinking) mode |= 512;                 // bit 9

            float wrappedYaw = Mth.wrapDegrees(standTargetYaw);
            if (wrappedYaw < 0) wrappedYaw += 360f;
            int yawEncoded = Math.round(wrappedYaw * 100f) % 36000;
            mode |= (yawEncoded & 0xFFFF) << 10;

            S2CPacketUtil.sendGenericIntToClientPacket(
                    pl, PacketDataIndex.S2C_INT_STAND_MODE, mode);
        }
    }

    public void clientIntUpdated(int integer) {
        boolean wasTravel = isTravelling;

        targetingstand         = (integer & 1) != 0;
        tracking                = (integer & 2) != 0;
        isTravelling             = (integer & 4) != 0;
        isSinking                = (integer & 8) != 0;
        restrainAnimationType   = (byte)((integer >> 4) & 0x3);
        int dirOrdinal           = (integer >> 6) & 0x7;
        standHitDirection        = net.minecraft.core.Direction.values()[dirOrdinal];
        isPreSinking             = (integer & 512) != 0;


        StandEntity stand = this.getStandEntity(this.self);

        if (wasTravel && !isTravelling) {
            applyBurialPitch(stand);
            byte burialAnim = switch (standHitDirection) {
                case UP   -> PlanetWavesEntity.BURY_UPWARDS;
                case DOWN -> PlanetWavesEntity.BURY_DOWNWARDS;
                default   -> PlanetWavesEntity.BURY_HORIZONTAL;
            };
            animateStand(burialAnim);
        }

        if (targetingstand && restrainAnimationType != 0) {
            byte grabAnim = switch (restrainAnimationType) {
                case 1 -> PlanetWavesEntity.GRAB_UPWARDS;
                case 2 -> PlanetWavesEntity.GRAB_DOWNWARDS;
                default -> PlanetWavesEntity.GRAB_HORIZONTAL;
            };
            animateStand(grabAnim);
        }
    }

    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 80, 0, "ability.roundabout.meteor_shower",
                "instruction.roundabout.press_skill", StandIcons.PLANET_WAVES_METEOR_SHOWER, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 99, 0, "ability.roundabout.big_meteor",
                "instruction.roundabout.press_skill", StandIcons.PLANET_WAVES_BIG_METEOR,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 118, 0, "ability.roundabout.forced_dissintegration",
                "instruction.roundabout.press_skill_crouch", StandIcons.PLANET_WAVES_FORCED_DISINTEGRATION,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 80, 0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 99, 3, "ability.roundabout.stand_targeting",
                "instruction.roundabout.press_skill", StandIcons.PLANET_WAVES_STAND_TARGETING, 4, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 118, 3, "ability.roundabout.stand_retrieving",
                "instruction.roundabout.press_skill", StandIcons.PLANET_WAVES_STAND_RETRIEVING, 4, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 80, 4, "ability.roundabout.meteor_tracking",
                "instruction.roundabout.press_skill_crouch", StandIcons.PLANET_WAVES_METEOR_TRACKING, 4, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 99, 0, "ability.roundabout.desintegration",
                "instruction.roundabout.passive", StandIcons.PLANET_WAVES_DESINTEGRATION, 4, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 118, 0, "ability.roundabout.grab",
                "instruction.roundabout.passive", StandIcons.PLANET_WAVES_GRAB, 4, level, bypass));

        return $$1;


    }

    public byte getFireballColor() {
        byte skn = ((StandUser) getSelf()).roundabout$getStandSkin();

        return switch (skn) {
            case PlanetWavesEntity.EXILED -> 10;//
            case PlanetWavesEntity.COCONUT -> 9;//
            case PlanetWavesEntity.GRAPESODA -> 8;//
            case PlanetWavesEntity.COSMIC -> 7;//
            case PlanetWavesEntity.OCEAN_WAVES -> 6;//
            case PlanetWavesEntity.SYMPHONY_WAVES -> 11;//
            case PlanetWavesEntity.GREEN_SKIN -> 5;//
            case PlanetWavesEntity.PURPLE_SKIN -> 4;//
            case PlanetWavesEntity.BLUE_SKIN -> 12;//
            case PlanetWavesEntity.SPARTA2 -> 3;//
            case PlanetWavesEntity.MANGA_SKIN -> 13;//
            case PlanetWavesEntity.HALLOWEEN -> 14;//
            case PlanetWavesEntity.SPARTA -> 2;//
            default -> 1;//
        };
    }
}


