package net.hydra.jojomod.mixin;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Dynamic;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.models.layers.anubis.AnubisLayer;
import net.hydra.jojomod.entity.Zombiefish;
import net.hydra.jojomod.entity.goals.AnubisAttackGoal;
import net.hydra.jojomod.entity.goals.RoundaboutFollowGoal;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.entity.zombie_minion.BaseMinion;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.index.FateTypes;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.index.ShapeShifts;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.AnubisItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandArrowItem;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersAnubis;
import net.hydra.jojomod.stand.powers.PowersStickyFingers;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.memory.ExpirableValue;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.sensing.Sensing;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.TropicalFish;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.Minecart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Stream;

@Mixin(Mob.class)
public abstract class ZMob extends LivingEntity implements IMob {
    protected ZMob(EntityType<? extends LivingEntity> $$0, Level $$1) {
        super($$0, $$1);
    }

    @Shadow
    public abstract boolean isAggressive();

    @Shadow
    @Final
    protected GoalSelector goalSelector;
    private static final EntityDataAccessor<Boolean> ROUNDABOUT$IS_WORTHY = SynchedEntityData.defineId(Mob.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Byte> ROUNDABOUT$FATE = SynchedEntityData.defineId(Mob.class, EntityDataSerializers.BYTE);


    /**
     * Prevent aggro scumming with bubble spam
     */
    @Unique
    public int roundabout$sightProtectionTicks = 0;

    @Override
    @Unique
    public int roundabout$getSightProtectionTicks() {
        return roundabout$sightProtectionTicks;
    }

    @Override
    @Unique
    public void roundabout$setSightProtectionTicks(int sightProt) {
        roundabout$sightProtectionTicks = sightProt;
    }

    @Override
    @Unique
    public boolean roundabout$isWorthy() {
        return this.getEntityData().get(ROUNDABOUT$IS_WORTHY);
    }

    @Override
    @Unique
    public void roundabout$setWorthy(boolean $$0) {
        this.getEntityData().set(ROUNDABOUT$IS_WORTHY, $$0);
    }

    @Override
    @Unique
    public byte roundabout$getFate() {
        return this.getEntityData().get(ROUNDABOUT$FATE);
    }

    @Override
    @Unique
    public void roundabout$setFate(byte fate) {
        this.getEntityData().set(ROUNDABOUT$FATE, fate);
    }

    @Override
    @Unique
    public GoalSelector roundabout$getGoalSelector() {
        return goalSelector;
    }

    @Override
    @Unique
    public boolean roundabout$getIsNaturalStandUser() {
        return roundabout$isNaturalStandUser;
    }

    @Override
    @Unique
    public void roundabout$setIsNaturalStandUser(boolean set) {
        roundabout$isNaturalStandUser = set;
    }

    @Unique
    public boolean roundabout$isNaturalStandUser = false;
    @Unique
    public boolean roundabout$isBred = false;
    @Unique
    public int roundabout$confusionTicks = 0;

    @Override
    @Unique
    public boolean roundabout$getIsBred() {
        return roundabout$isBred;
    }

    @Override
    @Unique
    public void roundabout$setIsBred(boolean set) {
        roundabout$isBred = set;
    }

    @Unique
    private LivingEntity roundabout$hypnotizedBy = null;
    @Unique
    private int roundabout$hypnosisTime = 0;

    @Override
    @Unique
    public void roundabout$setHypnotizedBy(LivingEntity set, int time) {
        roundabout$hypnotizedBy = set;
        roundabout$hypnosisTime = time;
    }

    @Override
    @Unique
    public void roundabout$setHypnotizedBy(LivingEntity set) {
        roundabout$setHypnotizedBy(set, 10);
    }

    @Override
    @Unique
    public LivingEntity roundabout$getHypnotizedBy() {
        return roundabout$hypnotizedBy;
    }


    @Unique
    public boolean rdbt$stolen = false;

    @Override
    @Unique
    public void rdbt$setStolen(boolean steal) {
        rdbt$stolen = steal;
    }

    @Override
    @Unique
    public boolean rdbt$getStolen() {
        return rdbt$stolen;
    }

    @Override
    @Unique
    public void roundabout$setConfusionTicks(int set) {
        roundabout$confusionTicks = set;
    }

    @Override
    @Unique
    public int roundabout$getConfusionTicks() {
        return roundabout$confusionTicks;
    }

    //Injects universal behaviors that all mobs can share
    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V", at = @At(value = "RETURN"))
    private void roundabout$initRegisterCustomGoals(EntityType type, Level level, CallbackInfo ci) {
        if (level != null && !level.isClientSide) {
            if (((Mob) (Object) this) instanceof PathfinderMob pm) {
                this.goalSelector.addGoal(2, new RoundaboutFollowGoal(pm, 1));
            }

            if (((Mob) (Object) this) instanceof AbstractIllager AI) {
                this.goalSelector.addGoal(0, new AnubisAttackGoal(AI, 1.3, true));
            }
        }
    }

    @Inject(method = "playAmbientSound()V", at = @At(value = "HEAD"), cancellable = true)
    private void rdbt$playAmbientSound(CallbackInfo ci) {
        if (((StandUser) this).roundabout$isDazed()) {
            ci.cancel();
        }
    }

    @Inject(method = "dropCustomDeathLoot", at = @At(value = "HEAD"))
    private void roundabout$dropCustomLoot(DamageSource $$0, int $$1, boolean $$2, CallbackInfo ci) {
        if (roundabout$isNaturalStandUser) {
            if ($$0.getEntity() != null) {
                if (((StandUser) this).roundabout$hasAStand() && !roundabout$isBred) {
                    boolean isStrong = (!(((Mob) (Object) this) instanceof Animal) &&
                            !(((Mob) (Object) this) instanceof WaterAnimal) &&
                            !(((Mob) (Object) this) instanceof AbstractVillager));
                    if ($$0.getEntity() instanceof Player) {
                        if (!this.level().isClientSide()) {
                            if (isStrong) {
                                ExperienceOrb.award((ServerLevel) this.level(), this.position(), 160);
                            }
                        }
                    }

                    if (ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.standUserMonstersDropMeteorite) {
                        this.spawnAtLocation(ModItems.METEORITE.getDefaultInstance());
                        if (this.random.nextDouble() < 0.5) {
                            this.spawnAtLocation(ModItems.METEORITE.getDefaultInstance());
                        }
                        if (isStrong) {
                            if ($$1 > 0) {
                                for (int i = 0; i < $$1; i++) {
                                    if (this.random.nextDouble() < 0.5) {
                                        this.spawnAtLocation(ModItems.METEORITE.getDefaultInstance());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Inject(method = "defineSynchedData", at = @At(value = "TAIL"))
    private void initDataTrackerRoundabout(CallbackInfo ci) {
        if (!((Mob) (Object) this).getEntityData().hasItem(ROUNDABOUT$IS_WORTHY)) {
            this.getEntityData().define(ROUNDABOUT$IS_WORTHY, false);
            this.getEntityData().define(ROUNDABOUT$FATE, (byte) 0);
        }
    }


    @Unique
    @Override
    public boolean roundabout$isVampire() {
        return roundabout$getFate() == FateTypes.VAMPIRE.ordinal();
    }

    @Unique
    @Override
    public void roundabout$setVampire(boolean vampire) {
        if (vampire) {
            roundabout$setFate((byte) FateTypes.VAMPIRE.ordinal());
        } else {
            roundabout$setFate((byte) FateTypes.HUMAN.ordinal());
        }
    }

    @ModifyVariable(method = "addAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V", at = @At(value = "HEAD"), ordinal = 0, argsOnly = true)
    public CompoundTag roundabout$addAdditionalSaveData(CompoundTag $$0) {
        return MainUtil.saveMobData($$0, this);
    }

    @Inject(method = "readAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V", at = @At(value = "HEAD"))
    public void roundabout$readAdditionalSaveData(CompoundTag $$0, CallbackInfo ci) {
        MainUtil.loadMobData($$0, this);
    }

    @Shadow
    private void maybeDisableShield(Player $$0, ItemStack $$1, ItemStack $$2) {

    }

    @Override
    public void roundabout$maybeDisableShield(Player $$0, ItemStack $$1, ItemStack $$2) {
        maybeDisableShield($$0, $$1, $$2);
    }

    @Inject(method = "doHurtTarget", at = @At(value = "HEAD"), cancellable = true)
    private void roundabout$TryAttack(Entity $$0, CallbackInfoReturnable<Boolean> ci) {
            if (PowersStickyFingers.hasWeaponArmRemoved((Mob) (Object) this)) {
                ci.setReturnValue(false);
                return;
            }
            if (MainUtil.forceAggression(this)){
                float $$1 = 1F;
                if (roundabout$isVampire()){
                    $$1 = 3F;
                }
                if (this.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)){
                    $$1 = (float)this.getAttributeValue(Attributes.ATTACK_DAMAGE);
                }
                float $$2 = 0.1F;
                if (this.getAttributes().hasAttribute(Attributes.ATTACK_KNOCKBACK)){
                    $$2 = (float)this.getAttributeValue(Attributes.ATTACK_KNOCKBACK);
                }
                if ($$0 instanceof LivingEntity) {
                    $$1 += EnchantmentHelper.getDamageBonus(this.getMainHandItem(), ((LivingEntity)$$0).getMobType());
                    $$2 += (float)EnchantmentHelper.getKnockbackBonus(this);
                }

                int $$3 = EnchantmentHelper.getFireAspect(this);
                if ($$3 > 0) {
                    $$0.setSecondsOnFire($$3 * 4);
                }
        if (MainUtil.forceAggression(this)) {
            float $$1 = 1F;
            if (roundabout$isVampire()) {
                $$1 = 3F;
            }
            if (this.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
                $$1 = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
            }
            float $$2 = 0.1F;
            if (this.getAttributes().hasAttribute(Attributes.ATTACK_KNOCKBACK)) {
                $$2 = (float) this.getAttributeValue(Attributes.ATTACK_KNOCKBACK);
            }
            if ($$0 instanceof LivingEntity) {
                $$1 += EnchantmentHelper.getDamageBonus(this.getMainHandItem(), ((LivingEntity) $$0).getMobType());
                $$2 += (float) EnchantmentHelper.getKnockbackBonus(this);
            }

            int $$3 = EnchantmentHelper.getFireAspect(this);
            if ($$3 > 0) {
                $$0.setSecondsOnFire($$3 * 4);
            }

            boolean $$4 = $$0.hurt(this.damageSources().mobAttack(this), $$1);
            if ($$4) {
                if ($$2 > 0.0F && $$0 instanceof LivingEntity) {
                    ((LivingEntity) $$0)
                            .knockback(
                                    (double) ($$2 * 0.5F),
                                    (double) Mth.sin(this.getYRot() * (float) (Math.PI / 180.0)),
                                    (double) (-Mth.cos(this.getYRot() * (float) (Math.PI / 180.0)))
                            );
                    this.setDeltaMovement(this.getDeltaMovement().multiply(0.6, 1.0, 0.6));
                }

                if ($$0 instanceof Player $$5) {
                    this.maybeDisableShield($$5, this.getMainHandItem(), $$5.isUsingItem() ? $$5.getUseItem() : ItemStack.EMPTY);
                }

                this.doEnchantDamageEffects(this, $$0);
                this.setLastHurtMob($$0);
            }

            ci.setReturnValue($$4);
        }
    }

    @Inject(method = "pickUpItem(Lnet/minecraft/world/entity/item/ItemEntity;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$preventPickupWithoutArms(net.minecraft.world.entity.item.ItemEntity item,
                                                     CallbackInfo ci) {
        if (PowersStickyFingers.hasBothArmsRemoved((Mob) (Object) this)) ci.cancel();
    }

    @Inject(method = "tick()V", at = @At("TAIL"), require = 0)
    private void roundabout$disableMobWithoutLimbs(CallbackInfo ci) {
        Mob mob = (Mob) (Object) this;
        if (PowersStickyFingers.hasNoLimbs(mob)) {
            mob.getNavigation().stop();
            mob.setTarget(null);
            mob.setAggressive(false);
            net.minecraft.world.phys.Vec3 velocity = mob.getDeltaMovement();
            mob.setDeltaMovement(0.0D, velocity.y, 0.0D);
        }
    }

    @Inject(method = "finalizeSpawn", at = @At(value = "HEAD"))
    private void roundabout$finalizeSpawn(ServerLevelAccessor $$0, DifficultyInstance $$1, MobSpawnType $$2, SpawnGroupData $$3, CompoundTag $$4, CallbackInfoReturnable<SpawnGroupData> cir) {
        RandomSource $$5 = $$0.getRandom();


        if (this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_USER_MOB_SPAWNS) && $$5.nextFloat() < MainUtil.getStandUserOdds(((Mob) (Object) this))
                && !ModItems.getPoolForMob(this).isEmpty()) {
            this.roundabout$setWorthy(true);
            this.roundabout$setIsNaturalStandUser(true);
            int index = (int) (Math.floor(Math.random() * ModItems.getPoolForMob(this).size()));
            ItemStack stack = ModItems.getPoolForMob(this).get(index).getDefaultInstance();
            if (!stack.isEmpty() && stack.getItem() instanceof StandDiscItem SD) {
                ((StandUser) this).roundabout$setStandDisc(stack);
                ((StandUser) this).roundabout$getStandPowers().rollSkin();
            }
            // diver down extra zombies spawn
            if (stack.getItem() == ModItems.STAND_DISC_DIVER_DOWN && ((Object) this) instanceof Zombie
                    && ($$2 == MobSpawnType.NATURAL || $$2 == MobSpawnType.CHUNK_GENERATION)) {
                for (int i = 0; i < 2; i++) {
                    Zombie backup = EntityType.ZOMBIE.create(this.level());
                    if (backup == null) continue;

                    double offsetX = i == 0 ? -1.5 : 1.5;
                    backup.moveTo(this.getX() + offsetX, this.getY(), this.getZ(), this.getYRot(), 0);
                    backup.finalizeSpawn($$0,
                            $$0.getCurrentDifficultyAt(backup.blockPosition()),
                            MobSpawnType.MOB_SUMMONED, null, null);
                    $$0.addFreshEntity(backup);
                }
            }
        } else if (this.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_WORTHY_MOB_SPAWNS) && $$5.nextFloat() < MainUtil.getWorthyOdds(((Mob) (Object) this))) {
            this.roundabout$setWorthy(true);
        }
    }

    @Nullable
    @Shadow
    public LivingEntity getTarget() {
        return null;
    }

    @Shadow
    public LookControl getLookControl() {
        return null;
    }

    @Shadow
    public double getPerceivedTargetDistanceSquareForMeleeAttack(LivingEntity $$0) {
        return 0;
    }

    @Shadow
    public Sensing getSensing() {
        return null;
    }

    @Shadow
    public PathNavigation getNavigation() {
        return null;
    }

    @Unique
    private double roundabout$speedModifier = 1.25F;
    @Unique
    private boolean roundabout$followingTargetEvenIfNotSeen;
    @Unique
    private Path roundabout$path;
    @Unique
    private double roundabout$pathedTargetX;
    @Unique
    private double roundabout$pathedTargetY;
    @Unique
    private double roundabout$pathedTargetZ;
    @Unique
    private int roundabout$ticksUntilNextPathRecalculation = 0;
    @Unique
    private int roundabout$ticksUntilNextAttack = 0;
    @Unique
    private final int roundabout$attackInterval = 20;
    @Unique
    private long roundabout$lastCanUseCheck;
    @Unique
    private static long roundabout$COOLDOWN_BETWEEN_CAN_USE_CHECKS = 20L;

    @Unique
    public void roundabout$resetAtkCD() {
        this.roundabout$ticksUntilNextPathRecalculation = 0;
        this.roundabout$ticksUntilNextAttack = 0;
    }


    @Unique
    protected int roundabout$reducedTickDelay(int $$0) {
        return Mth.positiveCeilDiv($$0, 2);
    }


    @Unique
    protected int roundabout$adjustedTickDelay(int $$0) {
        return roundabout$reducedTickDelay($$0);
    }


    @Unique
    protected double roundabout$getAttackReachSqr(LivingEntity $$0) {
        return (double) (this.getBbWidth() * 2.0F * this.getBbWidth() * 2.0F + $$0.getBbWidth());
    }

    @Unique
    protected void roundabout$checkAndPerformAttack(LivingEntity $$0, double $$1) {
        double $$2 = this.roundabout$getAttackReachSqr($$0);
        if ($$1 <= $$2 && this.roundabout$ticksUntilNextAttack <= 0) {
            this.resetAttackCooldown();
            this.swing(InteractionHand.MAIN_HAND);
            this.doHurtTarget($$0);
        }
    }

    @Unique
    protected void resetAttackCooldown() {
        this.roundabout$ticksUntilNextAttack = 30;
    }

    @Unique
    protected boolean roundabout$mustSee = false;
    @Unique
    private int roundabout$unseenTicks;

    @Shadow
    public void setTarget(@Nullable LivingEntity $$0) {
    }

    @Shadow
    @Final
    protected GoalSelector targetSelector;

    @Shadow
    public abstract void removeFreeWill();

    @Shadow
    public abstract void removeAllGoals(Predicate<Goal> $$0);

    @Shadow
    public abstract void setAggressive(boolean $$0);

    @Shadow
    @org.jetbrains.annotations.Nullable
    private LivingEntity target;

    @Shadow
    public abstract void lookAt(Entity entity, float f, float g);

    @Unique
    protected int roundabout$unseenMemoryTicks = 300;


    @Unique
    protected double roundabout$getFollowDistance() {
        /**Soft and Wet Plunder sight*/
        if (roundabout$getConfusionTicks() > 0) {
            return 0;
        }
        if (((StandUser) this).roundabout$getEyeSightTaken() != null && this.getLastHurtByMob() == null) {
            return (this.getAttributeValue(Attributes.FOLLOW_RANGE) * 0.07);
        }
        return this.getAttributeValue(Attributes.FOLLOW_RANGE);
    }

    @Unique
    protected boolean roundabout$nav = false;

    @Unique
    public boolean roundabout$canContinueToUse() {
        if (((Mob) (Object) this) instanceof AbstractHorse ah && !ah.getPassengers().isEmpty()) {
            ((StandUser) this).roundabout$deeplyRemoveAttackTarget();
            return false;
        }
        LivingEntity $$0 = this.getTarget();
        if ($$0 == null && ((this.tickCount - this.getLastHurtByMobTimestamp()) < 10)) {
            $$0 = this.getLastHurtByMob();
        }
        if ($$0 == null) {
            return false;
        } else if (!this.canAttack($$0)) {
            return false;
        } else {
            Team $$1 = this.getTeam();
            Team $$2 = $$0.getTeam();
            if ($$1 != null && $$2 == $$1) {
                return false;
            } else {
                double $$3 = this.roundabout$getFollowDistance();
                if (this.distanceToSqr($$0) > $$3 * $$3) {
                    return false;
                } else {
                    if (roundabout$mustSee) {
                        if (this.getSensing().hasLineOfSight($$0)) {
                            this.roundabout$unseenTicks = 0;
                        } else if (++this.roundabout$unseenTicks > roundabout$reducedTickDelay(this.roundabout$unseenMemoryTicks)) {
                            return false;
                        }
                    }

                    this.setTarget($$0);
                    return true;
                }
            }
        }
    }

    @Unique
    public void roundabout$targetVillageEnemies() {
        LivingEntity potentialTarget = null;
        AABB $$0 = this.getBoundingBox().inflate(15.0, 8.0, 15.0);
        List<? extends LivingEntity> $$1 = this.level().getNearbyEntities(LivingEntity.class, MainUtil.attackTargeting, this, $$0);
        float mindist = -1;

        for (LivingEntity $$3 : $$1) {
            if (($$3 instanceof Mob Mb && Mb.getTarget() != null && Mb.getTarget() instanceof AbstractVillager)) {
                if (mindist == -1 || this.distanceToSqr($$3) < mindist) {
                    mindist = (float) this.distanceToSqr($$3);
                    potentialTarget = $$3;
                }
            } else if (($$3 instanceof Mob Mb && Mb.getTarget() != null && Mb.getTarget() instanceof JojoNPC JN && JN.villageDefends())) {
                if (mindist == -1 || this.distanceToSqr($$3) < mindist) {
                    mindist = (float) this.distanceToSqr($$3);
                    potentialTarget = $$3;
                }
            } else if ($$3 instanceof Player PE) {
                if (ShapeShifts.isZombie(ShapeShifts.getShiftFromByte(((IPlayerEntity) PE).roundabout$getShapeShift()))) {
                    if (mindist == -1 || this.distanceToSqr($$3) < mindist) {
                        mindist = (float) this.distanceToSqr($$3);
                        potentialTarget = $$3;
                    }
                }
            }
        }

        if (potentialTarget != null && (!(potentialTarget instanceof Player) || !potentialTarget.isSpectator() && !((Player) potentialTarget).isCreative())) {
            this.setTarget(potentialTarget);
        }
    }

    @Unique
    public boolean roundabout$fightOrFlight = false;

    @Unique
    public void roundabout$toggleFightOrFlight(boolean flight) {
        roundabout$fightOrFlight = flight;
    }

    @Unique
    public boolean roundabout$getFightOrFlight() {
        return roundabout$fightOrFlight;
    }

    @Unique
    public int roundabout$retractTicks = 140;

    @Unique
    @Override
    public void roundabout$setRetractTicks(int ticks) {
        roundabout$retractTicks = ticks;
    }

    @Unique
    @Override
    public void roundabout$deeplyRemoveTargets() {
        String nameSpace = getType().builtInRegistryHolder().key().location().getNamespace();
        if (!(nameSpace.equals("mutantmonsters")) && !(nameSpace.equals("walkers"))) {
            if (this.goalSelector != null) {
                this.goalSelector.getAvailableGoals().stream()
                        .map(WrappedGoal::getGoal)
                        .forEach(this::roundabout$removeGoalTarget);
            }
            if (this.targetSelector != null) {
                this.targetSelector.getAvailableGoals().stream()
                        .map(WrappedGoal::getGoal)
                        .forEach(this::roundabout$removeGoalTarget);


                Optional<? extends ExpirableValue<?>> $$1 = brain.getMemories().get(MemoryModuleType.ATTACK_TARGET);
                if ($$1 != null) {
                    if (((LivingEntity) (Object) this) instanceof Piglin) {
                        brain.eraseMemory(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLIN);
                        brain.eraseMemory(MemoryModuleType.AVOID_TARGET);
                        brain.eraseMemory(MemoryModuleType.HURT_BY_ENTITY);
                        brain.eraseMemory(MemoryModuleType.ANGRY_AT);
                        brain.eraseMemory(MemoryModuleType.ATTACK_TARGET);
                    }
                    if (((LivingEntity) (Object) this) instanceof PiglinBrute) {
                        brain.eraseMemory(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLIN);
                        brain.eraseMemory(MemoryModuleType.HURT_BY_ENTITY);
                        brain.eraseMemory(MemoryModuleType.ANGRY_AT);
                        brain.eraseMemory(MemoryModuleType.ATTACK_TARGET);
                    }
                }
            }
        }
    }

    @Unique
    @Override
    public void roundabout$purgePiglinAggro(Entity purge) {
        if (purge != null) {
            Optional<? extends ExpirableValue<?>> $$1 = brain.getMemories().get(MemoryModuleType.ATTACK_TARGET);
            if ($$1 != null) {
                if (((LivingEntity) (Object) this) instanceof Piglin) {
                    if (brain.getMemory(MemoryModuleType.ANGRY_AT).isPresent() &&
                            brain.getMemory(MemoryModuleType.ANGRY_AT).get() == purge.getUUID()) {
                        NbtOps nbtOps = NbtOps.INSTANCE;
                        this.brain = this.makeBrain(new Dynamic<Tag>(nbtOps, nbtOps.createMap(ImmutableMap.of(nbtOps.createString("memories"), (Tag) nbtOps.emptyMap()))));
                    }
                    if (brain.getMemory(MemoryModuleType.ATTACK_TARGET).isPresent() &&
                            brain.getMemory(MemoryModuleType.ATTACK_TARGET).get().getUUID() == purge.getUUID()) {
                        NbtOps nbtOps = NbtOps.INSTANCE;
                        this.brain = this.makeBrain(new Dynamic<Tag>(nbtOps, nbtOps.createMap(ImmutableMap.of(nbtOps.createString("memories"), (Tag) nbtOps.emptyMap()))));
                    }
                }
                if (((LivingEntity) (Object) this) instanceof PiglinBrute) {
                    if (brain.getMemory(MemoryModuleType.ANGRY_AT).isPresent() &&
                            brain.getMemory(MemoryModuleType.ANGRY_AT).get() == purge.getUUID()) {
                        NbtOps nbtOps = NbtOps.INSTANCE;
                        this.brain = this.makeBrain(new Dynamic<Tag>(nbtOps, nbtOps.createMap(ImmutableMap.of(nbtOps.createString("memories"), (Tag) nbtOps.emptyMap()))));
                    }
                    if (brain.getMemory(MemoryModuleType.ATTACK_TARGET).isPresent() &&
                            brain.getMemory(MemoryModuleType.ATTACK_TARGET).get().getUUID() == purge.getUUID()) {
                        NbtOps nbtOps = NbtOps.INSTANCE;
                        this.brain = this.makeBrain(new Dynamic<Tag>(nbtOps, nbtOps.createMap(ImmutableMap.of(nbtOps.createString("memories"), (Tag) nbtOps.emptyMap()))));
                    }
                }
            }
        }
    }

    @Unique
    @Override
    public void roundabout$deeplyEnforceTarget(Entity ent) {

        if (ent instanceof LivingEntity LE) {
            setTarget(LE);
            if (this.targetSelector != null) {
                Stream<WrappedGoal> wrappedGoalStream = this.targetSelector.getRunningGoals();
                wrappedGoalStream.forEach(wrappedGoal -> {
                    Goal goal = wrappedGoal.getGoal();
                    this.roundabout$enforceGoalTarget(goal, LE);
                });
            }


            setAggressive(true);

            Optional<? extends ExpirableValue<?>> $$x = brain.getMemories().get(MemoryModuleType.ANGRY_AT);
            if ($$x != null) {
                brain.setMemoryWithExpiry(MemoryModuleType.ANGRY_AT, LE.getUUID(), 600L);
            }
            Optional<? extends ExpirableValue<?>> $$1 = brain.getMemories().get(MemoryModuleType.ATTACK_TARGET);
            if ($$1 != null) {
                if (((LivingEntity) (Object) this) instanceof Piglin) {
                    brain.eraseMemory(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLIN);
                    brain.eraseMemory(MemoryModuleType.AVOID_TARGET);
                    brain.eraseMemory(MemoryModuleType.HURT_BY_ENTITY);
                }

                brain.setMemory(MemoryModuleType.ATTACK_TARGET, LE);
            }
        } else {
            setTarget(null);

            if (this.targetSelector != null) {
                Stream<WrappedGoal> wrappedGoalStream = this.targetSelector.getRunningGoals();
                wrappedGoalStream.forEach(this::roundabout$removeGoalTarget);
            }
            Optional<? extends ExpirableValue<?>> $$x = brain.getMemories().get(MemoryModuleType.ANGRY_AT);
            if ($$x != null) {
                brain.eraseMemory(MemoryModuleType.ANGRY_AT);
            }
            Optional<? extends ExpirableValue<?>> $$1 = brain.getMemories().get(MemoryModuleType.ATTACK_TARGET);
            if ($$1 != null) {
                if (((LivingEntity) (Object) this) instanceof Piglin) {
                    brain.eraseMemory(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLIN);
                    brain.eraseMemory(MemoryModuleType.AVOID_TARGET);
                    brain.eraseMemory(MemoryModuleType.HURT_BY_ENTITY);
                }

                brain.eraseMemory(MemoryModuleType.ATTACK_TARGET);
            }
        }
    }

    @Unique
    public void roundabout$removeGoalTarget(Goal goal) {
        if (goal instanceof TargetGoal tg) {
            ((ITargetGoal) tg).roundabout$removeTarget();
        } else if (goal instanceof SwellGoal sg) {
            sg.stop();
        } else if (goal instanceof PanicGoal tg) {
            tg.stop();
        } else if (goal instanceof MoveTowardsTargetGoal tg) {
            tg.stop();
        }
    }

    @Unique
    public void roundabout$enforceGoalTarget(Goal goal, LivingEntity ent) {
        if (goal instanceof TargetGoal tg) {
            ((ITargetGoal) tg).roundabout$setTarget(ent);
        }
    }

    @Unique
    public void roundabout$standUserAttraction() {
        if (this.tickCount % 3600 == 0 && Math.random() < 0.1) {
            LivingEntity potentialTarget = null;
            AABB $$0 = this.getBoundingBox().inflate(35.0, 13.0, 35.0);

            List<? extends LivingEntity> $$1 = this.level().getNearbyEntities(LivingEntity.class, MainUtil.followTargetting, this, $$0);
            float mindist = -1;

            for (LivingEntity $$3 : $$1) {
                if (!((StandUser) $$3).roundabout$hasAStand()) {
                    if (mindist == -1 || this.distanceToSqr($$3) < mindist) {
                        mindist = (float) this.distanceToSqr($$3);
                        potentialTarget = $$3;
                    }
                }
            }


            if (potentialTarget != null && (!(potentialTarget instanceof Player) || !potentialTarget.isSpectator() && !((Player) potentialTarget).isCreative())) {
                roundabout$standPath = this.getNavigation().createPath(potentialTarget, 2);
                this.getNavigation().moveTo(roundabout$standPath, 1.1);
                roundabout$standAttractionTicks = 100;
            }
        }
    }

    Path roundabout$standPath;
    int roundabout$standAttractionTicks = -1;

    @SuppressWarnings("deprecation")
    @Inject(method = "serverAiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/navigation/PathNavigation;tick()V",
            shift = At.Shift.BEFORE))
    private void roundabout$serverAiStep(CallbackInfo ci) {

        /**Passive to neutral stuff for stand users + survivor zapped mobs*/
        if (this.isAlive()) {
            StandUser user = ((StandUser) this);
            boolean isStandUser = user.roundabout$hasAStand();
            if (MainUtil.forceAggression(this)) {

                Mob mb = ((Mob) (Object) this);
                if (isStandUser) {
                    if (this.getTarget() != null && !this.roundabout$getFightOrFlight()) {
                        if (!PowerTypes.hasStandActive(this) &&
                                !user.roundabout$isSealed()) {
                            user.roundabout$summonStand(this.level(), true, true);
                        }
                        if (roundabout$retractTicks != 100) {
                            roundabout$retractTicks = 100;
                        }
                    } else {
                        if (user.roundabout$getStandPowers().getActivePower() == PowerIndex.NONE) {
                            roundabout$retractTicks = Math.max(roundabout$retractTicks - 1, -1);
                            if (roundabout$retractTicks == -1 ||
                                    (this.roundabout$getFightOrFlight() && !((Mob) (Object) this instanceof JojoNPC JP &&
                                            JP.canSummonStandThroughFightOrFlightActive()))
                            ) {
                                if (PowerTypes.hasStandActive(this)) {
                                    user.roundabout$summonStand(this.level(), false, false);
                                }
                            }
                        }
                    }
                }

                if (!(((Mob) (Object) this) instanceof Enemy)
                        && !(((Mob) (Object) this) instanceof CloneEntity)
                        && !(((Mob) (Object) this) instanceof NeutralMob) &&
                        !(isStandUser && this.roundabout$getFightOrFlight())) {
                    if (this.getTarget() != null && this.getTarget() instanceof Player PE && PE.isCreative()) {
                        this.setTarget(null);
                    }


                    if (isStandUser) {
                        if (mb instanceof AbstractVillager || (mb instanceof JojoNPC jn && jn.villageDefends())) {
                            if (this.getTarget() == null) {
                                if (this.tickCount % 4 == 0) {
                                    roundabout$targetVillageEnemies();
                                }
                                if (this.getTarget() instanceof AbstractVillager || this.getLastHurtByMob()
                                        instanceof AbstractVillager ||
                                        (this.getTarget() instanceof JojoNPC J1 && J1.villageDefends()) || (this.getLastHurtByMob()
                                        instanceof JojoNPC J2 && J2.villageDefends())) {
                                    this.setTarget(null);
                                    this.setLastHurtByMob(null);
                                }
                            }
                        }
                    }

                    if (roundabout$canContinueToUse() && this.getTarget() != null) {
                        if (!roundabout$nav) {
                            this.getNavigation().createPath(this.getTarget(), 0);
                            roundabout$nav = true;
                        }

                        LivingEntity $$0 = this.getTarget();
                        if ($$0 != null) {
                            this.getLookControl().setLookAt($$0, 30.0F, 30.0F);
                            double $$1 = this.getPerceivedTargetDistanceSquareForMeleeAttack($$0);
                            this.roundabout$ticksUntilNextPathRecalculation = Math.max(this.roundabout$ticksUntilNextPathRecalculation - 1, 0);
                            if ((this.roundabout$followingTargetEvenIfNotSeen || this.getSensing().hasLineOfSight($$0))
                                    && this.roundabout$ticksUntilNextPathRecalculation <= 0
                                    && (
                                    this.roundabout$pathedTargetX == 0.0 && this.roundabout$pathedTargetY == 0.0 && this.roundabout$pathedTargetZ == 0.0
                                            || $$0.distanceToSqr(this.roundabout$pathedTargetX, this.roundabout$pathedTargetY, this.roundabout$pathedTargetZ) >= 1.0
                                            || this.getRandom().nextFloat() < 0.05F
                            )) {
                                this.roundabout$pathedTargetX = $$0.getX();
                                this.roundabout$pathedTargetY = $$0.getY();
                                this.roundabout$pathedTargetZ = $$0.getZ();
                                this.roundabout$ticksUntilNextPathRecalculation = 4 + this.getRandom().nextInt(7);
                                if ($$1 > 1024.0) {
                                    this.roundabout$ticksUntilNextPathRecalculation += 10;
                                } else if ($$1 > 256.0) {
                                    this.roundabout$ticksUntilNextPathRecalculation += 5;
                                }

                                if (!this.getNavigation().moveTo($$0, this.roundabout$speedModifier)) {
                                    this.roundabout$ticksUntilNextPathRecalculation += 15;
                                }

                                this.roundabout$ticksUntilNextPathRecalculation = this.roundabout$adjustedTickDelay(this.roundabout$ticksUntilNextPathRecalculation);
                            }

                            this.roundabout$ticksUntilNextAttack = Math.max(this.roundabout$ticksUntilNextAttack - 1, 0);
                            this.roundabout$checkAndPerformAttack($$0, $$1);
                        }
                    } else {
                        if (roundabout$nav) {
                            roundabout$nav = false;
                            this.setTarget(null);
                            roundabout$resetAtkCD();
                        }
                    }
                }

                if (isStandUser) {
                    if (this.getTarget() == null) {
                        if (roundabout$standAttractionTicks > -1) {
                            roundabout$standAttractionTicks = Math.max(roundabout$standAttractionTicks - 1, -1);
                            if (roundabout$standPath != null) {
                                this.getNavigation().moveTo(roundabout$standPath, 1.1);
                            }
                        }
                        roundabout$standUserAttraction();
                    }
                }

                if (mb instanceof TamableAnimal TA) {
                    if (this.getTarget() instanceof TamableAnimal TT && TT.getOwner() != null
                            && TA.getOwner() != null && TT.getOwner().is(TA.getOwner())) {
                        this.setTarget(null);
                        this.setLastHurtByMob(null);
                    }
                }
            }
        }
    }

    @Inject(method = "tick",
            at = @At(value = "TAIL"))
    private void roundabout$tickMob(CallbackInfo ci) {
        //((IEntityAndData)((Entity) (Object) this)).roundabout$setInitialDayPos();
        if (!level().isClientSide()) {
            if (FateTypes.takesSunlightDamage(this)) {
                if (FateTypes.isInSunlight(this)) {
                    if (((Mob) (Object) this) instanceof BaseMinion bm && bm.canGoHome()) {
                        bm.goHome();
                    } else {
                        if (this.hurt(ModDamageTypes.of(this.level(), ModDamageTypes.SUNLIGHT), this.getMaxHealth() *
                                ClientNetworking.getAppropriateConfig().vampireSettings.sunDamagePercentPerDamageTick)) {
                            this.addEffect(new MobEffectInstance(ModEffects.SINGE, 200, 0));
                        }
                    }
                }
            }

        }
    }

    @Inject(method = "setTarget",
            at = @At(value = "HEAD"), cancellable = true)
    private <T extends Mob> void roundabout$setTarget(LivingEntity $$0, CallbackInfo ci) {
        if ($$0 != null) {
            /**Flesh buds prevent aggro on the planter*/
            UUID fleshPlanter = (((StandUser) this).rdbt$getFleshBud());
            if (fleshPlanter != null && (
                    $$0.getUUID().equals(fleshPlanter) ||
                            (((StandUser) $$0).rdbt$getFleshBud() != null && ((StandUser) $$0).rdbt$getFleshBud().equals(fleshPlanter)) ||
                            ($$0 instanceof BaseMinion bm && bm.controller2 != null && bm.controller2.equals(fleshPlanter)) ||
                            ($$0 instanceof Zombiefish zm && zm.controller2 != null && zm.controller2.equals(fleshPlanter))

            )
            ) {
                ci.cancel();
                return;
            }
            /**Stands that react to aggro like hey ya and wonder of u*/
            ((StandUser) $$0).roundabout$getStandPowers().reactToAggro(((Mob) (Object) this));
        }
    }

    @Unique
    Mob roundabout$Mob;

    @Inject(method = "convertTo(Lnet/minecraft/world/entity/EntityType;Z)Lnet/minecraft/world/entity/Mob;",
            at = @At(value = "HEAD"))
    private <T extends Mob> void roundabout$convertTo1(EntityType<T> $$0, boolean $$1, CallbackInfoReturnable<T> cir) {
        if ($$0 != null) {
            roundabout$Mob = ((Mob) (Object) this);
        }
    }

    @ModifyVariable(method = "convertTo(Lnet/minecraft/world/entity/EntityType;Z)Lnet/minecraft/world/entity/Mob;",
            at = @At(value = "STORE"), ordinal = 1)
    private <T extends Mob> T roundabout$convertTo(Mob value) {
        if (value != null) {
            if (!((StandUser) roundabout$Mob).roundabout$getStandDisc().isEmpty()) {
                ((StandUser) value).roundabout$setStandDisc(((StandUser) roundabout$Mob).roundabout$getStandDisc());
            }
            ((IMob) value).roundabout$setWorthy(((IMob) roundabout$Mob).roundabout$isWorthy());
        }
        return (T) value;
    }


    @Inject(method = "tick", at = @At(value = "TAIL"))
    private void roundabout$TickTail(CallbackInfo ci) {
        StandUser user = ((StandUser) this);
        user.roundabout$removeQueForTargetDeletion();
    }


    @SuppressWarnings("deprecation")
    @Inject(method = "tick", at = @At(value = "HEAD"))
    private void roundabout$Tick(CallbackInfo ci) {
        if (this.isAlive() && !this.level().isClientSide()) {
            if (roundabout$confusionTicks > 0) {
                roundabout$confusionTicks--;
            }
            if (getHealth() < getMaxHealth()) {
                if (roundabout$isVampire()) {
                    if (tickCount % 82 == 0) {
                        AABB $$0 = this.getBoundingBox().inflate(10.0, 8.0, 10.0);
                        List<? extends LivingEntity> $$1 = this.level().getNearbyEntities(LivingEntity.class, MainUtil.attackTargeting, this, $$0);

                        for (LivingEntity $$3 : $$1) {
                            if (MainUtil.canDrinkBloodFair($$3, ((Mob) (Object) this)) && MainUtil.canDrinkBloodCritAggro($$3, ((Mob) (Object) this))) {
                                if (MainUtil.canActuallyHitInvolved(this, $$3) && distanceTo($$3) < 3) {
                                    DamageSource sauce = ModDamageTypes.of(level(),
                                            ModDamageTypes.BLOOD_DRAIN, ((Mob) (Object) this));
                                    if ($$3.hurt(sauce, 4)) {
                                        heal(4);
                                        lookAt($$3, 300, 300);
                                        ((ServerLevel) level()).sendParticles(ParticleTypes.CRIT,
                                                $$3.getEyePosition().x,
                                                $$3.getEyePosition().y,
                                                $$3.getEyePosition().z,
                                                15, 0.2, 0.2, 0.2, 0.0);
                                        level().playSound(null, getX(), getY(), getZ(), ModSounds.BLOOD_SUCK_DRAIN_EVENT, SoundSource.PLAYERS, 1F, 1.4F + (float) (Math.random() * 0.1));
                                        level().playSound(null, getX(), getY(), getZ(), SoundEvents.PLAYER_ATTACK_CRIT, SoundSource.PLAYERS, 1F, 1F + (float) (Math.random() * 0.1));
                                    }
                                }
                            }
                        }
                    }
                }
            }

            //Flesh Bud sets aggro
            UUID fleshTarget = ((StandUser) this).rdbt$getFleshBud();
            if (fleshTarget != null && level() instanceof ServerLevel SL) {

                if (getTarget() != null) {
                    if (((StandUser) getTarget()).rdbt$getFleshBud() == fleshTarget) {
                        ((StandUser) this).roundabout$deeplyRemoveAttackTarget();
                    }
                }

                Entity fleshTargetEntity = SL.getEntity(fleshTarget);
                if (fleshTargetEntity instanceof LivingEntity LE) {
                    roundabout$purgePiglinAggro(LE);
                    LivingEntity hurtMob = LE.getLastHurtMob();
                    if (hurtMob != null && hurtMob.isAlive() && !hurtMob.is(this) && !hurtMob.is(LE)
                            && ((StandUser) hurtMob).rdbt$getFleshBud() != fleshTarget) {
                        setTarget(hurtMob);
                    } else {
                        LivingEntity hurtByMob = LE.getLastHurtByMob();
                        if (hurtByMob != null && hurtByMob.isAlive() && !hurtByMob.is(this) && !hurtByMob.is(LE)
                                && ((StandUser) hurtByMob).rdbt$getFleshBud() != fleshTarget) {
                            setTarget(hurtByMob);
                        }
                    }
                }
            }

            if (roundabout$sightProtectionTicks > 0) {
                roundabout$sightProtectionTicks--;
            }

            if (roundabout$hypnosisTime > 0) {
                roundabout$hypnosisTime--;
                if (roundabout$hypnosisTime <= 0) {
                    roundabout$hypnotizedBy = null;
                }
            }

            if (!((StandUser) this).roundabout$getStandDisc().isEmpty()) {
                if (!this.roundabout$getFightOrFlight()) {
                    if (((StandUser) this).roundabout$getGrabberSabbath() == 0 && !(((StandUser) this).roundabout$getSealedTicks() > -1)) {
                        if (this.getTarget() != null) {
                            if (this.getVehicle() != null && (this.getVehicle() instanceof Boat ||
                                    this.getVehicle() instanceof Minecart)) {
                                Vec3 vec = this.getVehicle().getDismountLocationForPassenger(this);
                                this.stopRiding();
                                this.dismountTo(vec.x, vec.y, vec.z);
                            }
                        }
                        ((StandUser) this).roundabout$getStandPowers().tickMobAI(this.getTarget());
                    }
                }
            }
        }

        if (this instanceof Enemy || this.getTarget() != null) {
            if (((StandUser) this).roundabout$isRestrained()) {
                int ticks = ((StandUser) this).roundabout$getRestrainedTicks();
                if (ticks < 50) {
                    ticks++;
                    ((StandUser) this).roundabout$setRestrainedTicks(ticks);
                }
                if (ticks >= 50) {
                    if (this.getVehicle() instanceof StandEntity SE && SE.canRestrainWhileMounted()) {
                        if (!SE.getPassengers().isEmpty()) {
                            SE.ejectPassengers();
                        }
                        if (SE.getUser() != null) {
                            //((StandUser)SE.getUser())
                            boolean candoit = true;
                            Vec3 vec3d3 = SE.getUser().getForward();
                            for (var i = 0; i < this.getBbHeight(); i++) {
                                if (this.level().getBlockState(new BlockPos(
                                        (int) vec3d3.x(), (int) (vec3d3.y + i),
                                        (int) vec3d3.z)).isSolid()) {
                                    candoit = false;
                                    break;
                                }
                            }
                            if (candoit) {
                                if (!vec3d3.equals(Vec3.ZERO) && vec3d3.distanceTo(SE.getUser().position()) < 100 &&
                                        vec3d3.distanceTo(Vec3.ZERO) > 5) {
                                    this.dismountTo(vec3d3.x, vec3d3.y, vec3d3.z);
                                }
                            } else {
                                this.dismountTo(SE.getUser().getX(), SE.getUser().getY(), SE.getUser().getZ());
                            }


                        }
                        ((StandUser) this).roundabout$setRestrainedTicks(-1);
                    }
                }
            } else {
                int ticks = ((StandUser) this).roundabout$getRestrainedTicks();
                if (ticks != -1) {
                    ticks = -1;
                    ((StandUser) this).roundabout$setRestrainedTicks(ticks);
                }
            }
        }

        StandUser SU = (StandUser) this;
        if (SU.roundabout$getStandPowers() instanceof PowersAnubis) {
            if (PowersAnubis.shouldDash((Mob) (Object) this)) {
                if (this.roundabout$ticksUntilNextAttack < 10 && this.roundabout$ticksUntilNextAttack > 1) {
                    this.roundabout$ticksUntilNextAttack = 1;
                }
            }
        }

    }


    @Inject(method = "mobInteract", at = @At(value = "HEAD"))
    private void roundabout$giveAnubis(Player $$0, InteractionHand $$1, CallbackInfoReturnable<InteractionResult> cir) {
        if (!$$0.level().isClientSide) {
            ItemStack stack = $$0.getItemInHand($$1);
            if (stack.getItem() instanceof AnubisItem) {
                if (((Mob) (Object) this) instanceof AbstractIllager AI) {
                    if (!((StandUser) AI).roundabout$hasAStand()) {
                        $$0.setItemInHand($$1, new ItemStack(Items.AIR));
                        $$0.level().playSound(null, $$0.blockPosition(), ModSounds.ANUBIS_EXTRA_EVENT, SoundSource.PLAYERS, 3F, 1F);

                        ItemStack itemStack = new ItemStack(ModItems.STAND_DISC_ANUBIS);
                        CompoundTag tag = itemStack.getOrCreateTagElement("Special");
                        tag.putByte("Type", (byte) 1);


                        StandArrowItem.grantStand(itemStack, AI);
                        if (!$$0.isCreative()) {
                            AI.setTarget($$0);
                        }

                    }
                }
            }
        }
    }

    // Prevents unqiue mobs like slimes or ghasts or whatever from moving left when under left side ataxia
    @Unique
    private float rdbt$prevYRot;
    @Unique
    private float rdbt$prevYHeadRot;
    @Unique
    private float rdbt$prevYBodyRot;

    @Inject(method = "aiStep", at = @At("HEAD"))
    private void roundabout$recordPreAiAngles(CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        this.rdbt$prevYRot = self.getYRot();
        this.rdbt$prevYHeadRot = self.getYHeadRot();
        this.rdbt$prevYBodyRot = self.yBodyRot;
    }

    @Inject(method = "aiStep", at = @At("TAIL"))
    private void roundabout$clampLeftTurn(CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        if (!self.hasEffect(ModEffects.ATAXIA)) {
            return;
        }

        if (Mth.wrapDegrees(self.getYRot() - this.rdbt$prevYRot) < 0.0F) {
            self.setYRot(this.rdbt$prevYRot);
        }
        if (Mth.wrapDegrees(self.getYHeadRot() - this.rdbt$prevYHeadRot) < 0.0F) {
            self.setYHeadRot(this.rdbt$prevYHeadRot);
        }
        if (Mth.wrapDegrees(self.yBodyRot - this.rdbt$prevYBodyRot) < 0.0F) {
            self.yBodyRot = this.rdbt$prevYBodyRot;
        }
    }
}
