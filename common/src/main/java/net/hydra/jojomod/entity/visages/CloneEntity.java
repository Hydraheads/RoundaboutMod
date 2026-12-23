package net.hydra.jojomod.entity.visages;

import com.mojang.authlib.GameProfile;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.ILivingEntityAccess;
import net.hydra.jojomod.access.IMob;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.navigation.ActiveCloneManager;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.stand.StarPlatinumEntity;
import net.hydra.jojomod.entity.stand.WhitesnakeEntity;
import net.hydra.jojomod.event.index.FateTypes;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.visagedata.VisageData;
import net.hydra.jojomod.item.MaskItem;
import net.hydra.jojomod.stand.powers.PowersDiverDown;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.InflationUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FleeSunGoal;
import net.minecraft.world.entity.ai.goal.RestrictSunGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Unique;

import java.util.Comparator;
import java.util.Optional;
import java.util.UUID;

public class CloneEntity extends PathfinderMob {
    @Unique
    private static final EntityDataAccessor<Optional<UUID>> PLAYER = SynchedEntityData.defineId(CloneEntity.class,
            EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<ItemStack> VISAGE = SynchedEntityData.defineId(CloneEntity.class,
            EntityDataSerializers.ITEM_STACK);
    private static final EntityDataAccessor<String> DISGUISE_NAME = SynchedEntityData.defineId(
            CloneEntity.class, EntityDataSerializers.STRING);
    //This is essential for clone "girth" that you semi-permanently acquire from jumping bodies
    @Unique
    private static final EntityDataAccessor<Byte> ROUNDABOUT$WIDTH_FACTOR = SynchedEntityData.defineId(CloneEntity.class,
            EntityDataSerializers.BYTE);

    public boolean isBackingUp = false;
    public boolean isMovingForward = false;
    public boolean isSneaking = false;
    public boolean isSprinting = false;
    public boolean runaway = false;
    public boolean runawayTrue = false;

    public String getDisguiseName(){
        return entityData.get(DISGUISE_NAME);
    }
    public void setDisguiseName(String visage){
        entityData.set(DISGUISE_NAME,visage);
    }
    public ItemStack getVisage(){
        return entityData.get(VISAGE);
    }
    public void setVisage(ItemStack visage){
        entityData.set(VISAGE,visage);
    }
    @Override
    public double getMyRidingOffset() {
        return -0.35;
    }
    @Override
    public Component getDisplayName() {
        Player player = getPlayer();

            boolean characterType = true;
            if (getVisage() != null && !getVisage().isEmpty() && getVisage().getItem() instanceof MaskItem ME) {

                VisageData vd = ME.visageData.generateVisageData(player);
                characterType = vd.isCharacterVisage();

                if (ClientNetworking.getAppropriateConfig() != null  && ClientNetworking.getAppropriateConfig().nameTagSettings != null) {
                    if (characterType) {
                        if (ClientNetworking.getAppropriateConfig().nameTagSettings.renderActualCharactersNameUsingVisages) {

                            if (vd.swapName()){
                                return Component.translatable("item.roundabout."+vd.getSkinPath() + "_mask.tag");
                            }
                            return ME.getDisplayNameTag();
                        }
                    }
                }
            }

        if (player != null) {
            return player.getDisplayName();
        }


        if (this.name != null) {
            return this.name;
        }

        return super.getDisplayName();
    }
    public void resetGoals(){

    }
    public void setFate(byte fate){
        ((IMob)this).roundabout$setFate(fate);
        if (FateTypes.takesSunlightDamage(this)) {
            this.goalSelector.removeAllGoals(goal -> true);
            resetGoals();
            this.goalSelector.addGoal(2, new RestrictSunGoal(this));
            this.goalSelector.addGoal(3, new FleeSunGoal(this, (double) 1.0F));
        } else {
            this.goalSelector.removeAllGoals(goal -> true);
            resetGoals();
        }
    }

    public boolean turned = false;
    public Player player;
    public Component name;

    public void setPlayer(Player player){
        this.player = player;
        setPlayerUUID(player.getUUID());
        this.name = player.getDisplayName();
        setDisguiseName(String.valueOf(this.name));
    }

    public Player getPlayer(){
        if (this.player == null && this.getPlayerUUID().isPresent()){
            this.player = this.level().getPlayerByUUID(this.getPlayerUUID().get());
        }
        return this.player;
    }

    @Override
    public void remove(RemovalReason reason) {
        ActiveCloneManager.remove(this);
        super.remove(reason);
    }
    @Override
    protected void defineSynchedData() {
        if (!this.entityData.hasItem(PLAYER)) {
            super.defineSynchedData();
            this.entityData.define(PLAYER, Optional.empty());
            this.entityData.define(VISAGE, ItemStack.EMPTY);
            this.entityData.define(DISGUISE_NAME, "Player");
            this.entityData.define(ROUNDABOUT$WIDTH_FACTOR, (byte)0);
        }
    }

    public void roundabout$setWidthFactor(byte level){
        this.getEntityData().set(ROUNDABOUT$WIDTH_FACTOR, level);
    }
    public byte roundabout$getWidthFactor(){
        return this.getEntityData().get(ROUNDABOUT$WIDTH_FACTOR);
    }
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);

        Roundabout.LOGGER.info("vs "+getVisage().getItem());
        if (!getVisage().isEmpty() || tag.contains("roundabout.Mask", 10)) {
            Roundabout.LOGGER.info("1");
            CompoundTag compoundtag = new CompoundTag();
            tag.put("roundabout.Mask",getVisage().save(compoundtag));
        }
        tag.putByte("widthFactor",roundabout$getWidthFactor());

        getPlayerUUID().ifPresent(uuid -> tag.putUUID("PlayerUUID", uuid));
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        Roundabout.LOGGER.info("1");
        if (tag.contains("roundabout.Mask", 10)) {
            Roundabout.LOGGER.info("2");
            CompoundTag compoundtag = tag.getCompound("roundabout.Mask");
            ItemStack itemstack = ItemStack.of(compoundtag);
            if (!itemstack.isEmpty() && itemstack.getItem() instanceof MaskItem SD) {
                Roundabout.LOGGER.info("3");
                setVisage(itemstack);
            }
        }

        if (tag.contains("widthFactor")) {
            roundabout$setWidthFactor(tag.getByte("widthFactor"));
        }
        if (tag.hasUUID("PlayerUUID")) {
            UUID uuid = tag.getUUID("PlayerUUID");
            setPlayerUUID(uuid);
        } else {
            setPlayerUUID(null);
            this.player = null;
        }
    }
    private void moveCloak() {
        this.xCloakO = this.xCloak;
        this.yCloakO = this.yCloak;
        this.zCloakO = this.zCloak;
        double $$0 = this.getX() - this.xCloak;
        double $$1 = this.getY() - this.yCloak;
        double $$2 = this.getZ() - this.zCloak;
        double $$3 = 10.0;
        if ($$0 > 10.0) {
            this.xCloak = this.getX();
            this.xCloakO = this.xCloak;
        }

        if ($$2 > 10.0) {
            this.zCloak = this.getZ();
            this.zCloakO = this.zCloak;
        }

        if ($$1 > 10.0) {
            this.yCloak = this.getY();
            this.yCloakO = this.yCloak;
        }

        if ($$0 < -10.0) {
            this.xCloak = this.getX();
            this.xCloakO = this.xCloak;
        }

        if ($$2 < -10.0) {
            this.zCloak = this.getZ();
            this.zCloakO = this.zCloak;
        }

        if ($$1 < -10.0) {
            this.yCloak = this.getY();
            this.yCloakO = this.yCloak;
        }

        this.xCloak += $$0 * 0.25;
        this.zCloak += $$2 * 0.25;
        this.yCloak += $$1 * 0.25;
    }

    public float oBob;
    public float bob;
    public void aiStep(){
        super.aiStep();
        this.oBob = this.bob;
        float $$4;
        if (this.onGround() && !this.isDeadOrDying()) {
            $$4 = (float)Math.min(0.1, this.getDeltaMovement().horizontalDistance());
        } else {
            $$4 = 0.0F;
        }

        this.bob = this.bob + ($$4 - this.bob) * 0.4F;
    }
    public double xCloakO;
    public double yCloakO;
    public double zCloakO;
    public double xCloak;
    public double yCloak;
    public double zCloak;
    public void tick(){
        moveCloak();
        super.tick();
    }
    public final Optional<UUID> getPlayerUUID() {
        return this.entityData.get(PLAYER);
    }
    public final void setPlayerUUID(@Nullable UUID uuid) {
        this.entityData.set(PLAYER, Optional.ofNullable(uuid));
    }
    protected CloneEntity(EntityType<? extends PathfinderMob> $$0, Level $$1) {
        super($$0, $$1);
    }
    @javax.annotation.Nullable
    public GameProfile getDisguiseProfile() {
        Optional<UUID> id = getPlayerUUID();
        String name = entityData.get(DISGUISE_NAME);
        return id.isPresent() && !name.isEmpty() ? new GameProfile(id.get(), name) : null;
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 1).
                add(Attributes.FOLLOW_RANGE, 48.0D);
    }

    public void deepClonningPlayer(Player self) {
        StandPowers powers = ((StandUser)self).roundabout$getStandPowers();

        Entity mount = self.getVehicle();
        if (mount != null && mount.getId() != self.getId()){ self.stopRiding(); }

        roundabout$setWidthFactor(((IPlayerEntity)self).roundabout$getWidthFactor());

        setVisage(((IPlayerEntity)self).roundabout$getMaskSlot());
        boolean hadSpringLegs = ((StandUser) self).roundabout$hasSpringLegs();
        boolean hadRibcageTrap = ((StandUser) self).roundabout$hasRibcageTrap();
        setPlayer(self);
        copyPosition(self);
        // Position
        setPos(self.getX(), self.getY(), self.getZ());
        setYRot(self.getYRot());
        yRotO = self.yRotO;

        setXRot(self.getXRot());
        xRotO = self.xRotO;

        yBodyRot = self.yBodyRot;
        yBodyRotO = self.yBodyRotO;

        yHeadRot = self.yHeadRot;
        yHeadRotO = self.yHeadRotO;
        getNavigation().stop();

        if (mount != null && mount.getId() != self.getId()){ self.startRiding(mount); }

        setLeftHanded(self.getMainArm() == HumanoidArm.LEFT);

        setHealth(self.getHealth());
        getAttribute(Attributes.MAX_HEALTH).setBaseValue( self.getMaxHealth() );

        for (MobEffectInstance effect : self.getActiveEffects()) { addEffect(new MobEffectInstance(effect)); }

        setSilent(self.isSilent());
        setArrowCount(self.getArrowCount());
        setStingerCount(self.getStingerCount());
        setSharedFlagOnFire(self.isOnFire());
        setRemainingFireTicks(self.getRemainingFireTicks());
        setAirSupply(self.getAirSupply());
        setItemSlot(EquipmentSlot.HEAD, self.getItemBySlot(EquipmentSlot.HEAD).copy());
        setItemSlot(EquipmentSlot.CHEST, self.getItemBySlot(EquipmentSlot.CHEST).copy());
        setItemSlot(EquipmentSlot.LEGS, self.getItemBySlot(EquipmentSlot.LEGS).copy());
        setItemSlot(EquipmentSlot.FEET, self.getItemBySlot(EquipmentSlot.FEET).copy());
        setItemSlot(EquipmentSlot.MAINHAND, self.getMainHandItem().copy());
        setItemSlot(EquipmentSlot.OFFHAND, self.getOffhandItem().copy());

        for (EquipmentSlot slot : EquipmentSlot.values()) { setDropChance(slot, 0.0F); }

        this.hurtTime = self.hurtTime;
        this.fallDistance = self.fallDistance;
        StandUser activeCloneUser = ((StandUser) this);
        ((IMob)this).roundabout$setFate(((IPlayerEntity) player).roundabout$getFate());

        StandUser thisUser = powers.getStandUserSelf();

        if (hadSpringLegs) {
            activeCloneUser.roundabout$setSpringLegs(true);
            thisUser.roundabout$setSpringLegs(false);
            PowersDiverDown springPlacer = ((StandUser) self).rdbt$getSpringPlacer();
            if (springPlacer != null) springPlacer.springTarget = this;

        }
        if (hadRibcageTrap) {
            activeCloneUser.roundabout$setRibcageTrap(true);
            thisUser.roundabout$setRibcageTrap(false);
            PowersDiverDown ribcagePlacer = ((StandUser) self).rdbt$getRibcagePlacer();
            if (ribcagePlacer != null) ribcagePlacer.ribcageTarget = this;
        }

        activeCloneUser.roundabout$setDazeTime(thisUser.roundabout$getDazeTime());
        activeCloneUser.roundabout$setOnStandFire(thisUser.roundabout$getOnStandFire());
        activeCloneUser.roundabout$setRemainingStandFireTicks(
                thisUser.roundabout$getRemainingFireTicks());
        activeCloneUser.roundabout$setBubbleEncased(thisUser.roundabout$getBubbleEncased());
        HeatUtil.setHeat(this,HeatUtil.getHeat(self));
        InflationUtil.setBalloon(this, InflationUtil.getBalloonsLevelScale(self));
        activeCloneUser.roundabout$setLocacacaCurse(thisUser.roundabout$getLocacacaCurse());
        activeCloneUser.roundabout$setGasolineTime(thisUser.roundabout$getGasolineTime());
        activeCloneUser.roundabout$setLeapTicks(thisUser.roundabout$getLeapTicks());
    }

    public boolean shouldBeTreatedAsPlayer() { return false; }
}
