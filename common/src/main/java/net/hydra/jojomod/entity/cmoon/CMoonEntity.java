package net.hydra.jojomod.entity.cmoon;

import net.hydra.jojomod.util.cmoon.animation.AuthorTiming;
import net.hydra.jojomod.util.cmoon.animation.ControlAnimationRules;
import net.hydra.jojomod.util.cmoon.animation.ControlComboClock;
import net.hydra.jojomod.util.cmoon.animation.ControlLocomotion;
import net.hydra.jojomod.util.cmoon.animation.ControlStride;
import net.hydra.jojomod.util.cmoon.animation.DashRules;
import net.hydra.jojomod.util.gravity.cmoon.FieldPreparation;
import net.hydra.jojomod.util.gravity.cmoon.PilotGravity;
import net.hydra.jojomod.networking.cmoon.Network;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.util.cmoon.Mechanics;
import net.hydra.jojomod.entity.stand.WhitesnakeEntity;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** The C-Moon stand entity */
public class CMoonEntity extends WhitesnakeEntity {
    public static final byte ORIGINAL_SKIN = 0;
    public static final byte BLUE_MOON_SKIN = 1;
    public static final byte SEA_MOON_SKIN = 2;
    public static final byte NEGATIVE_MOON_SKIN = 3;
    // Leave ID 4 unused for old saves
    public static final byte GENTLEMAN_SKIN = 5;
    public static final byte GREY_SKIN = 6;
    public static final byte SUMMER_MOON_SKIN = 7;
    public static final byte ULTIMATE_REQUIEM_SKIN = 8;
    public static final byte JADE_ERA_SKIN = 9;
    public static final byte FALSE_IDOL_SKIN = 10;
    public static final byte HEAVENS_DREAM_SKIN = 11;
    public static final byte HALF_WAY_TO_HEAVEN_SKIN = 12;
    public static final byte DEIMOS_SKIN = 13;
    public static final byte AZURE_SKIN = 14;
    public static final byte MINT_SKIN = 15;

    public static boolean isUltimateSkin(byte skin) {
        return skin == ULTIMATE_REQUIEM_SKIN || skin == JADE_ERA_SKIN || skin == FALSE_IDOL_SKIN;
    }

    public static final byte MODE_IDLE = 0;
    public static final byte MODE_GRAVITY_FIELD = 1;
    public static final byte MODE_DODGE = 2;
    public static final byte MODE_VEHICLE_FLIGHT = 3;
    public static final byte MODE_GRAVITY_LAUNCH = 5;
    public static final byte MODE_PILOT_STRIKE = 6;

    public static final byte SURFACE_TAP = 110, PILOT_STRIKE = 111, FLOAT = 112, FLOAT_HIT = 113, DASH_BACKWARDS = 114,
            DASH_FORWARD = 115, DASH_LEFT = 116, DASH_RIGHT = 117, PILOT_JUMP = 118;
    public final AnimationState floatFlight = new AnimationState(), floatHit = new AnimationState();
    public final AnimationState ultimatePoseCapo = new AnimationState();
    public final AnimationState backwardDash = new AnimationState();
    public final AnimationState pilotMovement = new AnimationState(), fieldPreparation = new AnimationState();
    private int movementAnimationEnd;
    private byte movementAnimationSeen = -1, observedAnimation;
    private boolean jumpLeftGround;
    private int fieldPreparationInitialCharge;
    private static final EntityDataAccessor<Integer> MOVEMENT_SEQUENCE =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Direction> FLIGHT_GRAVITY =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.DIRECTION);

    private static final EntityDataAccessor<Float> FLIGHT_YAW =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> FLIGHT_PITCH =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.FLOAT);

    public void flightAngles(float yaw, float pitch) {
        entityData.set(FLIGHT_YAW, yaw);
        entityData.set(FLIGHT_PITCH, pitch);
    }

    public float flightYaw() { return entityData.get(FLIGHT_YAW); }
    public float flightPitch() { return entityData.get(FLIGHT_PITCH); }

    public Direction flightGravity() {
        return entityData.get(FLIGHT_GRAVITY);
    }

    public void flightGravity(Direction gravity) {
        entityData.set(FLIGHT_GRAVITY, gravity);
    }

    public int movementSequence() {
        return entityData.get(MOVEMENT_SEQUENCE);
    }
    private boolean animationStatesReady;
    private boolean observedControl, observedAuto;
    private Vec3 controlPosition;
    private float measuredStride;

    public boolean backwardDashActive() {
        return getAnimation() == DASH_BACKWARDS && pilotMovementActive();
    }

    public boolean pilotMovementActive() {
        return DashRules.isMovement(getAnimation()) && movementPoseAllowed() && tickCount < movementAnimationEnd;
    }

    private boolean movementPoseAllowed() {
        return isControlModeActive() && !getDisplay() && isAlive() && (getUser() == null || getUser().isAlive())
                && (mode() == MODE_IDLE || mode() == MODE_GRAVITY_FIELD) && fieldCharge() <= 0;
    }

    public boolean fieldPreparationActive() {
        return fieldCharge() > 0 && !fieldActive() && !getDisplay() && isAlive()
                && (getUser() == null || getUser().isAlive()) && getAnimation() == 0
                && (mode() == MODE_IDLE || mode() == MODE_GRAVITY_FIELD);
    }

    public float fieldPreparationSeconds(float age) {
        float elapsedTicks = fieldPreparation.getAccumulatedTime() / 50f;
        return DashRules.fieldSeconds(fieldPreparationInitialCharge + elapsedTicks * FieldPreparation.rate(),
                fieldChargeMaximum());
    }

    public float controlStride(float nativeAmount) {
        var gravity = GravityAPI.getGravityDirection(this);
        var delta = RotationUtil.vecWorldToPlayer(position().subtract(xo, yo, zo), gravity);
        return Math.max(nativeAmount, Math.max(measuredStride, ControlStride.amount(delta.x, delta.y, delta.z)));
    }

    @Override
    public void tickStandOut() {
        super.tickStandOut();
        if (!isRemoteControlled() || getDisplay()) {
            controlPosition = null;
            measuredStride = 0;
            return;
        }
        if (controlPosition != null) {
            var delta = RotationUtil.vecWorldToPlayer(position().subtract(controlPosition),
                    GravityAPI.getGravityDirection(this));
            measuredStride = ControlStride.amount(delta.x, delta.y, delta.z);
        }
        controlPosition = position();
    }

    public void resetControlAnimations() {
        if (!animationStatesReady) return;
        movementAnimationEnd = 0;
        movementAnimationSeen = -1;
        jumpLeftGround = false;
        cancelMovementAnimation();
        controlPosition = null;
        measuredStride = 0;
        controlMotion.reset();
        controlCombo.reset();
        for (var state : new AnimationState[] {
            controlIdle, backwardDash, pilotMovement, fieldPreparation, inversionCharge, inversionStrike, inversionKick,
                    floatFlight, floatHit, pilotStrike, surfaceTap }) state.stop();
    }

    public void startBackwardDash() {
        startMovementAnimation(DASH_BACKWARDS);
    }

    public void cancelMovementAnimation() {
        if (DashRules.isMovement(getAnimation())) setAnimation((byte) 0);
        backwardDash.stop();
        pilotMovement.stop();
    }

    public boolean startMovementAnimation(byte animation) {
        if (!DashRules.isMovement(animation) || !movementPoseAllowed()
                || getAnimation() != 0 && !DashRules.isMovement(getAnimation())) return false;
        movementAnimationEnd = tickCount + DashRules.duration(animation);
        movementAnimationSeen = animation;
        jumpLeftGround = false;
        setAnimation(animation);
        backwardDash.stop();
        pilotMovement.stop();
        (animation == DASH_BACKWARDS ? backwardDash : pilotMovement).start(tickCount);
        controlCombo.reset();
        // Replay consecutive uses of the same animation on observers
        if (!level().isClientSide) entityData.set(MOVEMENT_SEQUENCE, movementSequence() + 1);
        return true;
    }

    public final AnimationState pilotStrike = new AnimationState();
    public final AnimationState controlIdle = new AnimationState();
    public final ControlLocomotion controlMotion = new ControlLocomotion();
    public final ControlComboClock controlCombo = new ControlComboClock();

    public int controlClip(float walking) {
        return ControlAnimationRules.clip(isControlModeActive(), isAutoModeActive(), isRetreatActive(), mode(),
                DashRules.isMovement(getAnimation()) && !pilotMovementActive() ? 0 : getAnimation(), walking);
    }

    private static final EntityDataAccessor<Boolean> SURFACE_LARGE =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.BOOLEAN);
    public final AnimationState surfaceTap = new AnimationState();

    public boolean surfaceLarge() {
        return entityData.get(SURFACE_LARGE);
    }

    public void surfaceLarge(boolean value) {
        entityData.set(SURFACE_LARGE, value);
    }

    private static final EntityDataAccessor<Float> FIELD_RADIUS =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.FLOAT);

    public float fieldRadius() {
        return entityData.get(FIELD_RADIUS);
    }

    public void fieldRadius(float radius) {
        entityData.set(FIELD_RADIUS, Math.max(1, Math.min(64, radius)));
    }

    private static final EntityDataAccessor<Boolean> FIELD_ACTIVE =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.BOOLEAN);

    public boolean fieldActive() {
        return entityData.get(FIELD_ACTIVE);
    }

    public void fieldActive(boolean value) {
        entityData.set(FIELD_ACTIVE, value);
    }

    private static final EntityDataAccessor<Integer> FIELD_CHARGE =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> FIELD_CHARGE_MAXIMUM =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);

    public int fieldChargeMaximum() {
        return entityData.get(FIELD_CHARGE_MAXIMUM);
    }

    public void fieldChargeMaximum(int value) {
        entityData.set(FIELD_CHARGE_MAXIMUM, value);
    }

    private static final EntityDataAccessor<Integer> FIELD_PREPARATION_SEQUENCE =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);

    public int fieldPreparationSequence() {
        return entityData.get(FIELD_PREPARATION_SEQUENCE);
    }

    public void startFieldPreparation() {
        entityData.set(FIELD_PREPARATION_SEQUENCE, fieldPreparationSequence() + 1);
    }

    private static final EntityDataAccessor<Integer> LEAP_SOUND =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> LEAP_SEQUENCE =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> BARRAGE_SEQUENCE =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);

    public int barrageSequence() {
        return entityData.get(BARRAGE_SEQUENCE);
    }

    public void startBarrageVoice() {
        entityData.set(BARRAGE_SEQUENCE, barrageSequence() + 1);
    }

    public int fieldCharge() {
        return entityData.get(FIELD_CHARGE);
    }

    public void fieldCharge(int value) {
        entityData.set(FIELD_CHARGE, value);
    }

    public int leapSound() {
        return entityData.get(LEAP_SOUND);
    }

    public int leapSequence() {
        return entityData.get(LEAP_SEQUENCE);
    }

    public void leapSound(int target, boolean restart) {
        entityData.set(LEAP_SOUND, target);
        if (restart) entityData.set(LEAP_SEQUENCE, leapSequence() + 1);
    }

    private static final EntityDataAccessor<Integer> BAND =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);
    public final AnimationState inversionKick = new AnimationState(), inversionCharge = new AnimationState(),
            inversionStrike = new AnimationState();
    private static final EntityDataAccessor<Float> FLIGHT_ALPHA =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.FLOAT);

    public float flightAlpha() {
        return entityData.get(FLIGHT_ALPHA);
    }

    public void flightAlpha(float value) {
        entityData.set(FLIGHT_ALPHA, Math.max(0, Math.min(1, value)));
    }

    private static final EntityDataAccessor<Integer> PILOT_SLOW =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);

    public int pilotSlowTicks() {
        return entityData.get(PILOT_SLOW);
    }

    public void pilotSlowTicks(int ticks) {
        entityData.set(PILOT_SLOW, Math.max(0, ticks));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (pilotGravity.protects(this, source)) return false;
        return super.hurt(source, amount);
    }

    private final PilotGravity pilotGravity = new PilotGravity();

    public PilotGravity pilotGravity() {
        return pilotGravity;
    }

    private float dodgePrevious, dodgeCurrent;

    @Override
    public void tick() {
        super.tick();
        pilotGravity.tick(this);
        tickMovementAnimation();
        dodgePrevious = dodgeCurrent;
        dodgeCurrent = Mechanics.approach(dodgeCurrent, mode() == MODE_DODGE);
    }

    private void tickMovementAnimation() {
        if (getAnimation() == PILOT_JUMP && !onGround()) jumpLeftGround = true;
        if (DashRules.isMovement(getAnimation())
                && (!pilotMovementActive() || getAnimation() == PILOT_JUMP && jumpLeftGround && onGround()))
            cancelMovementAnimation();
    }

    public float dodgeBlend(float partial) {
        return Mechanics.smooth(dodgePrevious + (dodgeCurrent - dodgePrevious) * partial);
    }

    public int attackBand() {
        return entityData.get(BAND);
    }

    public void attackBand(int band) {
        entityData.set(BAND, band);
    }

    @Override
    public void setupAnimationStates() {
        if (!animationStatesReady) return;
        super.setupAnimationStates();
        byte animation = getAnimation();
        if (getIdleAnimation() == 35 && animation == IDLE) ultimatePoseCapo.startIfStopped(tickCount);
        else ultimatePoseCapo.stop();
        if (DashRules.isMovement(animation) && movementPoseAllowed()) {
            if (movementAnimationSeen != animation) {
                movementAnimationEnd = tickCount + DashRules.duration(animation);
                movementAnimationSeen = animation;
                jumpLeftGround = false;
            }
            if (pilotMovementActive()) {
                (animation == DASH_BACKWARDS ? backwardDash : pilotMovement).startIfStopped(tickCount);
            } else {
                backwardDash.stop();
                pilotMovement.stop();
            }
            if (animation != DASH_BACKWARDS) backwardDash.stop();
            else pilotMovement.stop();
        } else {
            movementAnimationSeen = -1;
            backwardDash.stop();
            pilotMovement.stop();
        }
        if (fieldPreparationActive()) {
            if (!fieldPreparation.isStarted()) fieldPreparationInitialCharge = fieldCharge();
            fieldPreparation.startIfStopped(tickCount);
        } else fieldPreparation.stop();
        if (getAnimation() == FLOAT) floatFlight.startIfStopped(tickCount);
        else floatFlight.stop();
        if (getAnimation() == FLOAT_HIT) floatHit.startIfStopped(tickCount);
        else floatHit.stop();
        if (getAnimation() == PILOT_STRIKE) pilotStrike.startIfStopped(tickCount);
        else pilotStrike.stop();
        if (getAnimation() == SURFACE_TAP) surfaceTap.startIfStopped(tickCount);
        else surfaceTap.stop();
        if (AuthorTiming.usesCounter(isAutoModeActive(), getAnimation(), attackBand()))
            inversionCharge.startIfStopped(tickCount);
        else inversionCharge.stop();
        if (getAnimation() == FINAL_ATTACK && attackBand() == 0) inversionKick.startIfStopped(tickCount);
        else inversionKick.stop();
        if (getAnimation() == FINAL_ATTACK && attackBand() > 0) inversionStrike.startIfStopped(tickCount);
        else inversionStrike.stop();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (MODE.equals(key)) refreshDimensions();
        if (!animationStatesReady) return;
        boolean control = isControlModeActive(), auto = isAutoModeActive();
        if (control != observedControl || auto != observedAuto) {
            observedControl = control;
            observedAuto = auto;
            resetControlAnimations();
        }

        if (key.equals(MOVEMENT_SEQUENCE) && level().isClientSide && !isControlledByLocalInstance()) {
            movementAnimationSeen = -1;
            backwardDash.stop();
            pilotMovement.stop();
            setupAnimationStates();
        }
        if (getAnimation() != observedAnimation || key.equals(BAND) || key.equals(FIELD_CHARGE)
                || key.equals(FIELD_ACTIVE) || key.equals(MODE)) {
                    observedAnimation = getAnimation();
                    setupAnimationStates();
                }
    }

    private static final EntityDataAccessor<Integer> SLOW =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ENERGY =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Byte> MODE =
            SynchedEntityData.defineId(CMoonEntity.class, EntityDataSerializers.BYTE);

    public CMoonEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        animationStatesReady = true;
    }

    @Override
    public void setTarget(LivingEntity target) {
        super.setTarget(target);
        if (animationStatesReady && !level().isClientSide && getUser() != null
                && ((StandUser) getUser()).roundabout$getStandPowers() instanceof PowersCMoon powers)
            powers.onAutoTargetSelected(target);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(MOVEMENT_SEQUENCE, 0);
        entityData.define(FLIGHT_GRAVITY, Direction.DOWN);
        entityData.define(FLIGHT_YAW, 0f);
        entityData.define(FLIGHT_PITCH, 0f);
        entityData.define(PILOT_SLOW, 0);
        entityData.define(SURFACE_LARGE, false);
        entityData.define(FIELD_ACTIVE, false);
        entityData.define(FIELD_RADIUS, 30f);
        entityData.define(FIELD_CHARGE, 0);
        entityData.define(FIELD_CHARGE_MAXIMUM, 100);
        entityData.define(FIELD_PREPARATION_SEQUENCE, 0);
        entityData.define(LEAP_SOUND, 0);
        entityData.define(LEAP_SEQUENCE, 0);
        entityData.define(BARRAGE_SEQUENCE, 0);
        entityData.define(FLIGHT_ALPHA, 1f);
        entityData.define(BAND, 0);
        entityData.define(SLOW, 0);
        entityData.define(ENERGY, 600);
        entityData.define(MODE, MODE_IDLE);
    }

    @Override
    public void controlJump() {
        if (mode() != MODE_PILOT_STRIKE) {
            boolean jumping = onGround() && isControlModeActive() && !isInWater() && !isInLava();
            boolean animate = jumping && getAnimation() == 0;
            super.controlJump();
            pilotGravity.jumped(this);
            if (animate) startMovementAnimation(PILOT_JUMP);
            if (jumping && level().isClientSide && isControlledByLocalInstance())
                Network.send(Network.Action.PILOT_JUMP);
        }
    }

    @Override
    protected float getJumpPower() {
        return super.getJumpPower() * (isRemoteControlled() ? 1.35f : 1f);
    }

    @Override
    public void setControlInput(float strafe, float forward) {
        if (mode() == MODE_PILOT_STRIKE) super.setControlInput(0, 0);
        else super.setControlInput(strafe, forward);
    }

    @Override
    public boolean standHasGravity() {
        return mode() != MODE_GRAVITY_LAUNCH && super.standHasGravity();
    }

    @Override
    public boolean canCollideWith(Entity entity) {
        if (entity instanceof InvertedBlock panel && isControlModeActive() && mode() != MODE_GRAVITY_LAUNCH) {
            return panel.canBeCollidedWith() && !PowerTypes.isInADifferentExistence(this, panel);
        }
        return super.canCollideWith(entity);
    }

    @Override
    public void move(MoverType type, Vec3 movement) {
        if (isControlModeActive() && isControlledByLocalInstance() && (pilotSlowTicks() > 0
                || GravityAPI.getGravityDirection(this) != Direction.DOWN)) movement = PilotGravity.limited(
                movement, GravityAPI.getGravityDirection(this));
        super.move(type, movement);
    }

    @Override
    public void travel(Vec3 movement) {
        pilotGravity.limitMotion(this);
        if (mode() == MODE_GRAVITY_LAUNCH) {
            setDeltaMovement(Vec3.ZERO);
            return;
        }
        if (mode() == MODE_PILOT_STRIKE) super.travel(Vec3.ZERO);
        else super.travel(movement);
    }

    public int slow() {
        return entityData.get(SLOW);
    }

    public void slow(int v) {
        entityData.set(SLOW, v);
    }

    public int energy() {
        return entityData.get(ENERGY);
    }

    public void energy(int v) {
        entityData.set(ENERGY, Math.max(0, Math.min(600, v)));
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return entityData.hasItem(MODE) && mode() == MODE_GRAVITY_LAUNCH ? EntityDimensions.scalable(.75f, .6f)
                : super.getDimensions(pose);
    }

    public byte mode() {
        return entityData.get(MODE);
    }

    public void mode(int v) {
        entityData.set(MODE, (byte) v);
    }
}
