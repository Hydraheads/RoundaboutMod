package net.hydra.jojomod.event.powers;

import com.mojang.authlib.GameProfile;
import net.hydra.jojomod.entity.LifePunchCloneEntity;
import net.hydra.jojomod.entity.projectile.SoftAndWetPlunderBubbleEntity;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.stand.powers.PowersKillerQueen;
import net.hydra.jojomod.stand.powers.PowersDiverDown;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public interface StandUser {
    /**This is in a LivingEntity Mixin, granting every living entity stand related functions and ddta.
     * Minimize the amount of synced data to just things you really need.*/
    boolean roundabout$hasStandOut();
    void roundabout$tryBlockPosPower(int move, boolean forced, BlockPos blockPos, BlockHitResult blockHit);
    void roundabout$tryBlockPosPowerF(int move, boolean forced, BlockPos blockPos, BlockHitResult blockHit);
    void roundabout$tryBlockPosPowerP(int move, boolean forced, BlockPos blockPos, BlockHitResult blockHit);
    Vec3 roundabout$frictionSave();
    void roundabout$deeplyRemoveAttackTarget();
    boolean roundabout$getQueForTargetDeletion();
    boolean rdbt$getJumping();
    boolean rdbt$isServerControlledCooldown(CooldownInstance ci, byte num);
    void roundabout$removeQueForTargetDeletion();
    void roundabout$onStandOutLookAround(StandEntity passenger);
    boolean roundabout$getUniqueStandModeToggle();
    void roundabout$setStuckSpeedMulti(Vec3 vec);
    void roundabout$setUniqueStandModeToggle(boolean mode);
    boolean roundabout$getSpinFlattenToggle();
    void roundabout$setSpinFlattenToggle(boolean mode);
    boolean roundabout$skipFriction();
    void rdbt$onSyncedDataUpdated2(EntityDataAccessor<?> $$0);
    void rdbt$refreshStand();
    void roundabout$setEyeSightTaken(SoftAndWetPlunderBubbleEntity bubble);
    SoftAndWetPlunderBubbleEntity roundabout$getEyeSightTaken();
    LivingEntity roundabout$getEmulator();
    void roundabout$setEmulator(LivingEntity le);
    boolean rdbt$tickEffectsBleedEdition(boolean grav);
    void rdbt$setRemoveLoveSafety(boolean yup);
    void roundabout$setGlow(byte glow);
    byte roundabout$getGlow();
    void roundabout$updateStandOutPosition(FollowingStandEntity passenger);
    void roundabout$setHeat(int e);
    int roundabout$getHeat();
    int roundabout$getPressure();
    void roundabout$setPressure(int pressure);
    void roundabout$setExplosionInflation(int e);
    int roundabout$getExplosionInflation();

    int roundabout$getBalloonLevel();
    void roundabout$setBalloonLevel(int level);
    float roundabout$getBalloonLerp();
    void roundabout$setBalloonLerp(float level);

    boolean roundabout$getBalloonFloating();
    void roundabout$setBalloonFloating(boolean bool);

    
    int roundabout$increaseAirSupply(int $$0);
    int roundabout$getZappedTicks();

    float roundabout$mutualGetSpeed(float basis);

    int roundabout$getDetectTicks();
    void roundabout$setDetectTicks(int life);
    Entity roundabout$getBoundTo();
    void roundabout$setBoundTo(Entity $$0);
    int roundabout$getBoundToID();
    int rdbt$getBoundType(Entity holder);

    void roundabout$setJumpImunityTicks(int value);
    void roundabout$setGoingDown(boolean value);
    void roundabout$setStartingYpos(float value);

    void rdbt$setFleshBud(UUID bud);
    UUID rdbt$getFleshBud();

    void roundabout$setBoundToID(int bound);
    boolean roundabout$isStringBound();
    void roundabout$dropString();
    void roundabout$tickString();

    void roundabout$updateStandOutPosition(FollowingStandEntity passenger, Entity.MoveFunction positionUpdater);
    void roundabout$removeStandOut();
    void roundabout$setDI(byte forward, byte strafe);
    void roundabout$standMount(StandEntity StandSet);
    void roundabout$setStand(StandEntity StandSet);
    float roundabout$getGuardPoints();
    void roundabout$setGuardPointsLoad(float GuardPoints);
    float roundabout$getMaxGuardPoints();
    void roundabout$setGuardPoints(float GuardPoints);
    boolean roundabout$getGuardBroken();
    void roundabout$syncGuard();
    void roundabout$setGuardBroken(boolean guardBroken);
    void roundabout$fixGuard();
    void roundabout$regenGuard(float regen);
    void roundabout$damageGuard(float damage);
    void roundabout$breakGuard();
    ItemStack roundabout$getStandDisc();
    void roundabout$setStandDisc(ItemStack stack);
    void roundabout$updateStandDisc(ItemStack stack);
    void roundabout$setStandSkinLight(byte skin);
    void roundabout$setIdlePosLight(byte pos);
    //void roundabout$setMetallicaInvisibility(int fade);
    int roundabout$getMetallicaInvisibility();
    void roundabout$setMetalMeter(float amount);
    float roundabout$getMetalMeter();
    int roundabout$getAttackTimeMax();
    int roundabout$getAttackTime();
    DamageSource roundabout$getLogSource();
    int roundabout$getAttackTimeDuring();
    void roundabout$setBleedLevel(int bleedLevel);
    int roundabout$getBleedLevel();
    boolean roundabout$getOnlyBleeding();
    void roundabout$setOnlyBleeding(boolean only);
    byte roundabout$getActivePowerPhase();
    byte roundabout$getActivePowerPhaseMax();
    byte roundabout$getActivePower();
    public boolean roundabout$getInterruptCD();
    void roundabout$setActive(boolean active);

    void roundabout$summonStand(Level theWorld, boolean forced, boolean sound);
    AnimationState roundabout$getHandLayerAnimation();
    void roundabout$setHandLayerAnimation(AnimationState layer);
    AnimationState roundabout$getWornStandActiveAnimation();
    AnimationState roundabout$getWornStandIdleAnimation();
    void roundabout$setWornStandIdleAnimation(AnimationState layer);

    AnimationState roundabout$getWornStandAnimation();

    // TODO: fix this shit below, make it so that we don't add a new vanishticks every stand :/
    // TODO: transfer these vanish ticks to the new fade system if possible.

    int roundabout$getArmVanishTicks();
    void roundabout$setArmVanishTicks(int set);
    int roundabout$getRattShoulderVanishTicks();
    void roundabout$setRattShoulderVanishTicks(int set);

    int roundabout$getDiverDownVanishTicks();
    void roundabout$setDiverDownVanishTicks(int set);
    int roundabout$getAnubisVanishTicks();
    void roundabout$setAnubisVanishTicks(int set);

    /// Worn stand vanishticks system
    int roundabout$getCurrentStandVanishTicks();
    void roundabout$setCurrentStandVanishTicks(int set);
    int roundabout$getPreviousStandVanishTicks();
    void roundabout$setPreviousStandVanishTicks(int set);
    StandPowers roundabout$getPreviousStandPowers();
    void roundabout$setPreviousStandPowers(StandPowers SP);
    void roundabout$setPreviousSkin(byte skin);
    byte roundabout$getPreviousSkin();
    void roundabout$setPreviousPose(byte pose);
    byte roundabout$getPreviousPose();


    int getJumpImmunityTicks();

    boolean rdbt$hasLeftHandGone();

    float getStaringYPos();

    void rdbt$doMoldDetection(Vec3 movement);

    boolean rdbt$hasRightHandGone();


    boolean roundabout$getActive();
    boolean roundabout$getMainhandOverride();
    boolean canAttack();
    float roundabout$getRayDistance(Entity entity, float range);
    float roundabout$getDistanceOut(LivingEntity entity, float range, boolean offset);
    float roundabout$getStandReach();
    void roundabout$setSafeToRemoveLove(boolean safe);

    StandPowers roundabout$getStandPowers();
    boolean rdbt$getExperienceTaken();
    void rdbt$setExperienceTaken(boolean taken);


    void roundabout$sealStand(int ticks);

    void roundabout$setSealedTicksAgnostic(int ticks);
    void roundabout$setSealedTicks(int ticks);
    void roundabout$setSealedTicks(int ticks, int maxticks);
    int roundabout$getSealedTicks();
    void roundabout$updateSealedTicks(int ticks);

    boolean roundabout$isSealed();
    int roundabout$getMaxSealedTicks();
    void roundabout$setMaxSealedTicks(int ticks);

    StandPowers roundabout$getRejectionStandPowers();
    void roundabout$setRejectionStandPowers(StandPowers powers);
    ItemStack roundabout$getRejectionStandDisc();
    void roundabout$setRejectionStandDisc(ItemStack disc);

    boolean roundabout$getInteractedWithDisc();
    void roundabout$setInteractedWithDisc(boolean discInteract);

    void roundabout$setStandPowers(StandPowers standPowers);
    void roundabout$setAttackTimeDuring(int attackTimeDuring);
    void roundabout$setInterruptCD(int interruptCD);
    boolean roundabout$isGuarding();
    boolean roundabout$isGuardInput();
    boolean roundabout$isBarraging();
    boolean roundabout$isClashing();
    float roundabout$getGuardCooldown();
    boolean roundabout$isGuardingEffectively();
    boolean roundabout$isGuardingEffectively2();
    boolean roundabout$shieldNotDisabled();
    boolean roundabout$isDazed();
    byte roundabout$getDazeTime();
    boolean roundabout$isRestrained();
    int roundabout$getRestrainedTicks();
    void roundabout$setRestrainedTicks(int restrain);
    void roundabout$setDazed(byte dazeTime);
    void roundabout$setRedBound(boolean roundabout$isRedBound);
    void roundabout$setDazeTime(byte dazeTime);

    void roundabout$tryPower(int move, boolean forced);
    void roundabout$tryIntPower(int move, boolean forced, int chargeTime);
    void roundabout$tryIntPower(int move,boolean forced, int chargeTime, int move2, int move3);
    void roundabout$tryBlockPosPower(int move, boolean forced, BlockPos blockPos);
    void roundabout$tryPosPower(int move, boolean forced, Vec3 blockPos);
    void roundabout$tryPowerF(int move, boolean forced);
    void roundabout$tryIntPowerF(int move, boolean forced, int chargeTime);
    void roundabout$tryIntPowerF(int move,boolean forced, int chargeTime, int move2, int move3);
    void roundabout$tryBlockPosPowerF(int move, boolean forced, BlockPos blockPos);
    void roundabout$tryPosPowerF(int move, boolean forced, Vec3 blockPos);
    void roundabout$tryPowerP(int move, boolean forced);
    void roundabout$tryIntPowerP(int move, boolean forced, int chargeTime);
    void roundabout$tryIntPowerP(int move,boolean forced, int chargeTime, int move2, int move3);
    void roundabout$tryBlockPosPowerP(int move, boolean forced, BlockPos blockPos);
    void roundabout$tryPosPowerP(int move, boolean forced, Vec3 blockPos);
    void roundabout$addFollower(FollowingStandEntity $$0);
    void roundabout$removeFollower(FollowingStandEntity $$0);

    List<FollowingStandEntity> roundabout$getFollowers();
    boolean roundabout$hasFollower(FollowingStandEntity $$0);
    boolean roundabout$hasFollower(Predicate<Entity> $$0);

    int roundaboutGetTSHurtSound();

    void roundaboutSetTSHurtSound(int roundaboutTSHurtSound);

    void roundabout$setSummonCD(int summonCD);
    boolean roundabout$getSummonCD();
    int roundabout$getSummonCD2();
    byte roundabout$getOnStandFire();
    boolean roundabout$isOnStandFire();
    LivingEntity roundabout$getFireStarter();
    void roundabout$setFireStarter(LivingEntity le);
    void roundabout$setFireStarterID(int le);
    int roundabout$getFireStarterID();
    void roundabout$setOnStandFire(byte onStandFire);
    void roundabout$setOnStandFire(byte onStandFire, LivingEntity LE);
    void roundabout$setSecondsOnStandFire(int $$0);
    void roundabout$setRemainingStandFireTicks(int $$0);
    int roundabout$getRemainingFireTicks();
    void roundabout$clearFire();
    Entity roundabout$getTargetEntity(LivingEntity User, float distMax);

    LivingEntity roundabout$getPowerUser();
    float roundabout$getBonusJumpHeight();

    void roundabout$setTSJump(boolean roundaboutTSJump);

    boolean roundabout$getTSJump();
    boolean roundabout$getBigJump();
    void roundabout$setBigJump(boolean bigJump);
    float roundabout$getBigJumpCurrentProgress();
    void roundabout$setBigJumpCurrentProgress(float bigJump);
    void roundabout$setBlip(Vector3f vec);
    void roundabout$tryBlip();

    @Nullable
    StandEntity roundabout$getStand();

    float roundabout$getStoredDamage();
    Entity roundaboutGetStoredAttacker();
    void roundaboutSetStoredAttacker(Entity attacker);
    void roundabout$setStoredDamage(float roundaboutStoredDamage);

    float roundaboutGetMaxStoredDamage();

    byte roundabout$getStoredDamageByte();
    void rdbt$setHideDeath(Boolean hide);
    boolean rdbt$getHideDeath();

    void roundabout$UniversalTick();
    void roundabout$startAutoSpinAttack(int p_204080_);
    void roundabout$stopAutoSpinAttack();

    void roundabout$setThrower(LivingEntity thrower);
    void roundabout$setZappedToID(int bound);
    int roundabout$getZappedToID();
    void  roundabout$aggressivelyEnforceZapAggro();
    void roundabout$aggressivelyEnforceAggro(Entity theory);
    LivingEntity roundabout$getThrower();

    int roundabout$getIdleTime();


    int roundabout$getMaxLeapTicks();

    int roundabout$getDestructionTrailTicks();
    void roundabout$setDestructionTrailTicks(int destructTicks);
    void roundabout$explode(double $$0);
    void roundabout$explodePublic(double $$1, double x, double y, double z);
    int roundabout$getLeapTicks();
    void roundabout$setLeapTicks(int leapTicks);
    void roundabout$setLeapIntentionally(boolean intentional);

    int roundabout$getGasolineTime();
    int roundabout$getGasolineRenderTime();
    void roundabout$setGasolineTime(int gasTicks);

    int roundabout$getMaxGasolineTime();
    int roundabout$getMaxBucketGasolineTime();

    int roundabout$getBananaSlipCooldown();
    void roundabout$setBananaSlipCooldown(int slipCooldown);
    boolean roundabout$isOnBananaSlipCooldown();

    void roundabout$setIdleTime(int roundaboutIdleTime);
    void roundabout$setLocacacaCurse(byte locacacaCurse);
    byte roundabout$getLocacacaCurse();

    /**Slack Babbath*/
    void roundabout$setGrabberSabbath(int grabbedSoul);
    int roundabout$getGrabberSabbath();

    byte roundabout$getStandSkin();
    byte roundabout$getLastStandSkin();
    void roundabout$setLastStandSkin(byte lastStandSkin);
    byte roundabout$getStandAnimation();
    void rdbt$synchedData(EntityDataAccessor<?> $$0);
    void roundabout$setStandAnimation(byte anim);
    byte roundabout$getIdlePos();
    void roundabout$setIdlePosX(byte pos);
    void roundabout$setStandSkin(byte skin);
    void roundabout$setDrowning(boolean drown);
    boolean roundabout$getDrowning();
    boolean roundabout$mutualActuallyHurt(DamageSource $$0, float $$1);
    boolean roundabout$hasAStand();
    boolean roundabout$rotateArmToShoot(HumanoidArm arm);

    /**Achtuah*/
    void roundabout$setTrueInvis(int bound);
    int roundabout$getTrueInvis();

    void roundabout$setLifePunchClone(LifePunchCloneEntity clone);
    LifePunchCloneEntity roundabout$getLifePunchClone();

    /**Metallica*/
    void roundabout$setMetallicaInvis(int invis);
    int roundabout$getMetallicaInvis();

    Vec3 roundabout$calculateViewVectorButICanUseIt(float $$0, float $$1);

    /**Gravity Direction*/

    /**Soft and Wet Bubble Encasing**/
    void roundabout$setBubbleEncased(byte adj);
    byte roundabout$getBubbleEncased();
    boolean roundabout$getCombatMode();
    boolean roundabout$getEffectiveCombatMode();
    void roundabout$setCombatMode(boolean only);
    boolean roundabout$isBubbleEncased();
    void roundabout$setStoredVelocity(Vec3 store);
    Vec3 roundabout$getStoredVelocity();
    boolean roundabout$isLaunchBubbleEncased();
    void roundabout$setBubbleLaunchEncased();
    void rdbt$completeUsingItem();

    SoundEvent roundabout$getHurtSound(DamageSource sauce);

    /**Anubis Possesion */
    boolean roundabout$isPossessed();
    PathfinderMob roundabout$getPossessor();
    void roundabout$setPossessor(PathfinderMob e);
    void roundabout$onPossessionFinish();
    /**Play around with falling gravity*/
    void roundabout$setAdjustedGravity(int adj);
    int roundabout$getAdjustedGravity();
    double roundabout$getGravity(double baseGrav);
    double rdbt$modelTravel(double $$1);
    void rdbt$adjGravTrav();
    void roundabout$adjustGravity();

    boolean GoingDown();

    /** Green Day stuff**/

    void DoMoldTick();
    void SetInMoldTicks(int e);
    int getMoldTicks();
    void setMoldSkin(byte b);
    byte getMoldSkin();
    void MoldFieldExit();
    void rdbt$SetCrawlTicks(int ticks);

    /** Purple Haze :) **/
    void SetInPurpleHazeTicks(int e);
    int getPurpleHazeTicks();
    void SetInDistortionHazeTicks(int e);
    int getDistortionHazeTicks();
    byte getPurpleHazeSkin();
    void SetPurpleHazeSkin(byte skin);

    boolean rdbt$isForceCrawl();
    int rdbt$getCrawlTicks();

    @Nullable PowersKillerQueen rdbt$GetBtdPlantedUser();
    void rdbt$SetBtdPlantedUser(@Nullable PowersKillerQueen e);
    boolean rdbt$interceptIncomingHarmIfBTD(DamageSource source);

    @Nullable PowersDiverDown rdbt$getRibcagePlacer();
    void rdbt$setRibcagePlacer(@Nullable PowersDiverDown e);
    @Nullable PowersDiverDown rdbt$getSpringPlacer();
    void rdbt$setSpringPlacer(@Nullable PowersDiverDown e);

    List<CooldownInstance> rdbt$initPowerCooldowns();
    List<CooldownInstance> rdbt$getPowerCooldowns();
    void rdbt$setPowerCooldowns(List<CooldownInstance> cdi);

    /* diver down diving down */
    void roundabout$SetDiverUser(PowersDiverDown powers);
    PowersDiverDown roundabout$getDiverUser();
    boolean roundabout$isDisguised();
    @Nullable GameProfile roundabout$getDisguiseProfile();
    void roundabout$setDisguise(GameProfile profile);
    void roundabout$clearDisguise();
    boolean roundabout$hasDiverLegs();
    void roundabout$setDiverLegs(boolean legs);
    boolean roundabout$hasDiverArms();
    void roundabout$setDiverArms(boolean arms);
    boolean roundabout$hasRibcageTrap();
    void roundabout$setRibcageTrap(boolean trap);
    boolean roundabout$hasSpringLegs();
    void roundabout$setSpringLegs(boolean legs);

    boolean roundabout$hasGERooted();
    void roundabout$setGERooted(boolean tree);
    ItemStack roundabout$getGERootedItem();
    void roundabout$setGERootedItem(ItemStack stack);
    AnimationState roundabout$getGERootsAnimation();
    int roundabout$getGERootsShrinkTicks();

    /** catch the rainbow **/
    boolean roundabout$getIsRainWalking();
    void roundabout$setIsRainWalking(boolean bool);
    boolean roundabout$eatingRainWalkCancel();

    void roundabout$setInfiniteSpinPoint(Vec3 v);

    void roundabout$setPilotAsPlayer(StandEntity standEntity);
    void roundabout$getDummyPlayer();

    void roundabout$setCMoonLaunch(Vec3 velocity, long until);
    Vec3 roundabout$getCMoonLaunchVelocity();
    long roundabout$getCMoonLaunchUntil();
    void roundabout$setCMoonDazed(byte ticks);
    boolean roundabout$clearCMoonDaze();
}
