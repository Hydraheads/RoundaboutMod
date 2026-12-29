package net.hydra.jojomod.mixin.gravity;

import com.google.common.collect.ImmutableList;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IClientEntity;
import net.hydra.jojomod.access.IFatePlayer;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.entity.projectile.CinderellaVisageDisplayEntity;
import net.hydra.jojomod.entity.projectile.CrossfireHurricaneEntity;
import net.hydra.jojomod.entity.stand.BlackSabbathEntity;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.PlanetWavesEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.index.OffsetIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.fates.powers.VampiricFate;
import net.hydra.jojomod.networking.ModPacketHandler;
import net.hydra.jojomod.stand.powers.PowersBlackSabbath;
import net.hydra.jojomod.stand.powers.PowersDiverDown;
import net.hydra.jojomod.stand.powers.PowersWalkingHeart;
import net.hydra.jojomod.util.GEntityTags;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.RotationAnimation;
import net.hydra.jojomod.util.RotationParameters;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.GravityPlacement;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.projectile.AbstractArrow;
import org.apache.commons.lang3.Validate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.List;
import java.util.Objects;

@Mixin(value = Entity.class, priority = 100)
public abstract class GravityEntityMixin implements IGravityEntity {
    // NEW FEATURES

    @Shadow
    public abstract boolean isInWater();

    @Shadow
    public abstract boolean isInWall();

    @Shadow
    public abstract boolean isInLava();

    @Shadow
    @Deprecated
    public abstract BlockPos getOnPosLegacy();

    @Shadow
    protected abstract boolean isHorizontalCollisionMinor(Vec3 vec3);

    @Shadow
    public boolean minorHorizontalCollision;
    @Shadow
    public boolean verticalCollision;
    @Shadow
    public boolean horizontalCollision;

    @Shadow
    public abstract Vec3 getForward();

    @Shadow
    public abstract float getBbWidth();

    @Shadow
    public abstract Vec3 getPosition(float f);

    @Shadow
    public abstract Vec2 getRotationVector();

    @Shadow
    public boolean verticalCollisionBelow;

    @Shadow
    @Nullable
    public abstract LivingEntity getControllingPassenger();

    @Shadow
    public abstract boolean isControlledByLocalInstance();

    @Shadow
    public abstract double getPassengersRidingOffset();

    @Shadow
    public abstract boolean hasPassenger(Entity entity);

    @Shadow
    public abstract boolean onGround();

    @Shadow
    protected abstract boolean isStateClimbable(BlockState blockState);

    @Shadow
    public abstract BlockPos getOnPos();

    @Shadow
    public float moveDist;

    @Shadow
    protected abstract Vec3 collide(Vec3 vec3);

    @Shadow
    public float walkDistO;
    @Shadow
    public float walkDist;

    @Shadow
    public abstract void setPos(Vec3 vec3);

    @Shadow
    public double zOld;
    @Shadow
    public double yOld;
    @Shadow
    public double xOld;

    @Shadow
    protected abstract AABB makeBoundingBox();

    @Shadow
    public abstract void setBoundingBox(AABB aABB);

    @Shadow
    public int tickCount;

    @Shadow
    @Nullable
    public abstract Entity getVehicle();

    /***
     * Gravity Direction for Entities. Note that only Living Entities use
     * tracked/synched entitydata,
     * so regular entities use a function in IEntityAndData instead.
     */
    @Unique
    private static final EntityDataAccessor<Direction> ROUNDABOUT$GRAVITY_DIRECTION = SynchedEntityData.defineId(
            Entity.class,
            EntityDataSerializers.DIRECTION);
    @Unique
    private static final EntityDataAccessor<Byte> ROUNDABOUT$EXIST_PLANE = SynchedEntityData.defineId(Entity.class,
            EntityDataSerializers.BYTE);

    @Unique
    private Vec3 rdb$existPlaneStartPoint = Vec3.ZERO;
    @Unique
    private ResourceKey<Level> rdb$existPlaneLevel = null;

    @Unique
    @Override
    public Vec3 rdbt$getExistPlaneStartPoint() {
        return rdb$existPlaneStartPoint;
    }

    @Unique
    @Override
    public ResourceKey<Level> rdbt$getExistPlaneLevel() {
        return rdb$existPlaneLevel;
    }

    @Unique
    @Override
    public void rdbt$setExistPlaneLevel(ResourceKey<Level> levelV) {
        rdb$existPlaneLevel = levelV;
    }

    @Unique
    @Override
    public void roundabout$setExistPlane(byte adj) {
        rdbt$setExistPlaneLevel(this.level().dimension());
        roundabout$setExistVec(adj, this.position());
    }

    @Unique
    @Override
    public void roundabout$setExistVec(byte adj, Vec3 exist) {
        if (this.entityData.hasItem(ROUNDABOUT$EXIST_PLANE)) {
            this.getEntityData().set(ROUNDABOUT$EXIST_PLANE, adj);
        }
        rdb$existPlaneStartPoint = exist;
    }

    @Unique
    @Override
    public byte roundabout$getExistPlane() {
        if (this.entityData.hasItem(ROUNDABOUT$EXIST_PLANE)) {
            return this.getEntityData().get(ROUNDABOUT$EXIST_PLANE);
        }
        return 0;
    }

    @Unique
    @Override
    public Direction roundabout$getGravityDirection() {
        return roundabout$waitingForGravitySpace ? roundabout$prevGravityDirection : roundabout$getTrackedGravity();
    }

    @Unique
    private Direction roundabout$getTrackedGravity() {
        if (this.entityData.hasItem(ROUNDABOUT$GRAVITY_DIRECTION)) {
            return this.getEntityData().get(ROUNDABOUT$GRAVITY_DIRECTION);
        }
        return Direction.DOWN;
    }

    @Unique
    @Override
    public void roundabout$setBaseGravityDirection(Direction gravityDirection) {
        if (!roundabout$canChangeGravity()) {
            return;
        }

        if (roundabout$baseGravityDirection != gravityDirection) {
            roundabout$baseGravityDirection = gravityDirection;
            roundabout$updateGravityStatus(); // will this cause issue?
        }
    }

    @Unique
    @Override
    public int roundabout$getSuffocationTicks() {
        return rdbt$noSuffocateTicks;
    }

    @Unique
    @Override
    public void roundabout$setGravityDirection(Direction direction) {
        if (this.entityData.hasItem(ROUNDABOUT$GRAVITY_DIRECTION)) {
            this.getEntityData().set(ROUNDABOUT$GRAVITY_DIRECTION, direction);
        }
    }

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V", at = @At("TAIL"))
    public void roundabout$init(EntityType $$0, Level $$1, CallbackInfo ci) {
        if (!((Entity) (Object) this).getEntityData().hasItem(ROUNDABOUT$GRAVITY_DIRECTION)) {
            ((Entity) (Object) this).getEntityData().define(ROUNDABOUT$GRAVITY_DIRECTION, Direction.DOWN);
            ((Entity) (Object) this).getEntityData().define(ROUNDABOUT$EXIST_PLANE, (byte) 0);
        }
    }

    @Unique
    private static boolean rdbdt$taggedForFlip;

    @Unique
    @Override
    public void rdbdt$setTaggedForFlip(boolean flip) {
        rdbdt$taggedForFlip = flip;
    }

    @Unique
    private boolean roundabout$initialized = false;

    // not synchronized
    @Unique
    private Direction roundabout$prevGravityDirection = Direction.DOWN;
    @Unique
    private boolean roundabout$waitingForGravitySpace;
    @Unique
    private double roundabout$prevGravityStrength = 1.0;

    @Unique
    @Override
    public double roundabout$getGravityStrength() {
        return roundabout$currGravityStrength;
    }

    @Unique
    @Override
    public void roundabout$setGravityStrength(double str) {
        roundabout$currGravityStrength = str;
    }

    // the base gravity direction
    @Unique
    Direction roundabout$baseGravityDirection = Direction.DOWN;

    // the base gravity strength
    @Unique
    private static double roundabout$baseGravityStrength = 1.0;

    @Nullable
    RotationParameters roundabout$currentRotationParameters = RotationParameters.getDefault();

    @Unique
    private double roundabout$currGravityStrength = 1.0;
    @Unique
    private double roundabout$currentEffectPriority = Double.MIN_VALUE;

    // if it equals entity.tickCount,
    // it means that the gravity update event has already fired in this tick
    @Unique
    private long roundabout$lastUpdateTickCount = 0;

    @Inject(method = "tick", at = @At("HEAD"))
    private void roundabout$tickGrav(CallbackInfo ci) {
        if (!roundabout$canChangeGravity()) {
            return;
        }
        roundabout$updateGravityStatus();
        roundabout$applyGravityChange();
    }

    // @Inject(
    // method = "setOnGround(Z)V",
    // at = @At("HEAD"))
    // private void roundabout$setOnGround(boolean $$0, CallbackInfo ci) {
    // if (rdbt$this() instanceof Player && !isControlledByLocalInstance() &&
    // roundabout$getGravityDirection() != Direction.DOWN){
    // Roundabout.LOGGER.info(" 1: "+$$0);
    // }
    // }
    // @Inject(
    // method = "setOnGroundWithKnownMovement(ZLnet/minecraft/world/phys/Vec3;)V",
    // at = @At("HEAD"))
    // private void roundabout$setOnGround2(boolean $$0, Vec3 $$1, CallbackInfo ci)
    // {
    // if (rdbt$this() instanceof Player && !isControlledByLocalInstance() &&
    // roundabout$getGravityDirection() != Direction.DOWN){
    // Roundabout.LOGGER.info(" 1: "+$$0+" 2: "+$$1);
    // }
    // }

    @Inject(method = "tick", at = @At("TAIL"))
    private void roundabout$tickGravTail(CallbackInfo ci) {
        if (!roundabout$canChangeGravity()) {
            return;
        }
        roundabout$updateGravityStatus();
        roundabout$applyGravityChange();
        if (rdbt$noSuffocateTicks > 0) {
            rdbt$noSuffocateTicks--;
        }
    }

    @Unique
    @Override
    public void roundabout$applyGravityChange() {

        if (!roundabout$canChangeGravity()) {
            return;
        }

        if (roundabout$currentRotationParameters == null) {
            roundabout$currentRotationParameters = RotationParameters.getDefault();
        }

        Direction newGravity = roundabout$getTrackedGravity();
        roundabout$waitingForGravitySpace = false;
        if (roundabout$prevGravityDirection != newGravity) {
            if (roundabout$applyGravityDirectionChange(roundabout$prevGravityDirection, newGravity,
                    roundabout$currentRotationParameters)) {
                roundabout$prevGravityDirection = newGravity;
            } else if (level().isClientSide()) {
                roundabout$waitingForGravitySpace = true;
            } else {
                roundabout$setGravityDirection(roundabout$prevGravityDirection);
            }
        }

        if (Math.abs(roundabout$currGravityStrength - roundabout$prevGravityStrength) > 0.0001) {
            roundabout$prevGravityStrength = roundabout$currGravityStrength;
        }
    }

    @Unique
    @Override
    public boolean roundabout$canChangeGravity() {
        return GEntityTags.canChangeGravity((Entity) (Object) this);
    }

    @Unique
    private boolean roundabout$applyGravityDirectionChange(Direction oldGravity, Direction newGravity,
            RotationParameters rotationParameters) {
        long timeMs = level().getGameTime() * 50;
        Entity entity = rdbt$this();
        Vec3 relativeRotationCenter = roundabout$getLocalRotationCenter(entity, oldGravity, newGravity, rotationParameters);
        Vec3 oldPos = position();
        Vec3 oldLastTickPos = new Vec3(xOld, yOld, zOld);
        Vec3 rotationCenter = oldPos.add(RotationUtil.vecPlayerToWorld(relativeRotationCenter, oldGravity));
        Vec3 newPos = rotationCenter.subtract(RotationUtil.vecPlayerToWorld(relativeRotationCenter, newGravity));
        boolean checkPlayerSpace = newGravity == Direction.DOWN && entity instanceof Player && !entity.noPhysics;
        if (checkPlayerSpace) {
            // Find room for the whole upright hitbox before moving the player
            newPos = GravityPlacement.findUprightPosition(entity, newPos);
            if (newPos == null) {
                return false;
            }
        }
        fallDistance = 0;
        setBoundingBox(makeBoundingBox());
        Vec3 posTranslation = newPos.subtract(oldPos);
        Vec3 newLastTickPos = oldLastTickPos.add(posTranslation);

        this.setPos(newPos);
        this.xo = newLastTickPos.x;
        this.yo = newLastTickPos.y;
        this.zo = newLastTickPos.z;
        this.xOld = newLastTickPos.x;
        this.yOld = newLastTickPos.y;
        this.zOld = newLastTickPos.z;

        if (!checkPlayerSpace) {
            roundabout$adjustEntityPosition(oldGravity, newGravity, getBoundingBox());
        }

        // Roundabout.LOGGER.info("1");
        if (level().isClientSide()) {
            RotationAnimation ani = ((IClientEntity) this).roundabout$getGravityAnimation();
            Validate.notNull(ani, "gravity animation is null");

            int rotationTimeMS = rotationParameters.rotationTimeMS();

            ani.startRotationAnimation(
                    newGravity, oldGravity,
                    rotationTimeMS,
                    ((Entity) (Object) this), timeMs, rotationParameters.rotateView(),
                    relativeRotationCenter);
        }
        if (checkPlayerSpace) {
            setDeltaMovement(Vec3.ZERO);
            rdbt$noSuffocateTicks = 20;
            return true;
        }
        /// here???

        Vec3 revGrav = new Vec3(0, 0.002, 0);
        Vec3 revGrav2 = new Vec3(0, 0.002, 0);
        revGrav = RotationUtil.vecPlayerToWorld(revGrav, oldGravity);
        revGrav2 = RotationUtil.vecPlayerToWorld(revGrav2, oldGravity);

        setDeltaMovement(getDeltaMovement().add(revGrav.x, revGrav.y, revGrav.z));
        Vec3 realWorldVelocity = roundabout$getRealWorldVelocity(((Entity) (Object) this), oldGravity);
        // if (rotationParameters.rotateVelocity()) {
        // Rotate velocity with gravity, this will cause things to appear to take a
        // sharp turn
        // Vector3f worldSpaceVec = realWorldVelocity.toVector3f();
        // worldSpaceVec.rotate(RotationUtil.getRotationBetween(oldGravity,
        // newGravity));
        // setDeltaMovement(RotationUtil.vecWorldToPlayer(new Vec3(worldSpaceVec),
        // newGravity));
        // }
        // else {
        // Velocity will be conserved relative to the world, will result in more natural
        // motion
        setDeltaMovement(new Vec3(0, 0, 0));
        rdbt$noSuffocateTicks = 20;
        Vec3 yes = this.getPosition(1).add(revGrav2);
        BlockPos bpos = new BlockPos((int) yes.x, (int) yes.y, (int) yes.z);
        if (!this.level.getBlockState(bpos).isSolid()) {
            this.setPos(yes);
        }
        // }
        return true;
    }

    public int rdbt$noSuffocateTicks = 0;

    // Adjust position to avoid suffocation in blocks when changing gravity
    @Unique
    private void roundabout$adjustEntityPosition(Direction oldGravity, Direction newGravity, AABB entityBoundingBox) {
        Entity ent = ((Entity) (Object) this);
        if (ent instanceof AreaEffectCloud || ent instanceof AbstractArrow || ent instanceof EndCrystal) {
            return;
        }

        // for example, if gravity changed from down to north, move up
        // if gravity changed from down to up, also move up
        Direction movingDirection = oldGravity.getOpposite();

        Iterable<VoxelShape> collisions = ent.level().getCollisions(
                ent,
                entityBoundingBox.inflate(-0.01) // shrink to avoid floating point error
        );
        AABB totalCollisionBox = null;
        for (VoxelShape collision : collisions) {
            if (!collision.isEmpty()) {
                AABB boundingBox = collision.bounds();
                if (totalCollisionBox == null) {
                    totalCollisionBox = boundingBox;
                } else {
                    totalCollisionBox = totalCollisionBox.minmax(boundingBox);
                }
            }
        }

        // here?
        // if (MainUtil.isPlayerBonkingHead(this)){
        if (totalCollisionBox != null) {
            Vec3 positionAdjustmentOffset = roundabout$getPositionAdjustmentOffset(
                    entityBoundingBox, totalCollisionBox, movingDirection);
            Vec3 addPos = ent.position().add(positionAdjustmentOffset);
            if (!ent.level().getBlockState(BlockPos.containing(addPos)).isSolid()) {
                ent.setPos(ent.position().add(positionAdjustmentOffset));
            }
        }
    }

    @Unique
    private static Vec3 roundabout$getPositionAdjustmentOffset(
            AABB entityBoundingBox, AABB nearbyCollisionUnion, Direction movingDirection) {
        Direction.Axis axis = movingDirection.getAxis();
        double offset = 0;
        if (movingDirection.getAxisDirection() == Direction.AxisDirection.POSITIVE) {
            double pushing = nearbyCollisionUnion.max(axis);
            double pushed = entityBoundingBox.min(axis);
            if (pushing > pushed) {
                offset = pushing - pushed;
            }
        } else {
            double pushing = nearbyCollisionUnion.min(axis);
            double pushed = entityBoundingBox.max(axis);
            if (pushing < pushed) {
                offset = pushed - pushing;
            }
        }

        return new Vec3(movingDirection.step()).scale(offset);
    }

    @Unique
    @NotNull
    private static Vec3 roundabout$getLocalRotationCenter(
            Entity entity,
            Direction oldGravity, Direction newGravity, RotationParameters rotationParameters) {
        if (entity instanceof EndCrystal) {
            // In the middle of the block below
            return new Vec3(0, -0.5, 0);
        }

        EntityDimensions dimensions = entity.getDimensions(entity.getPose());
        if (newGravity.getOpposite() == oldGravity) {
            // In the center of the hit-box
            return new Vec3(0, dimensions.height / 2, 0);
        } else {
            return Vec3.ZERO;
        }
    }

    // getVelocity() does not return the actual velocity. It returns the velocity
    // plus acceleration.
    // Even if the entity is standing still, getVelocity() will still give a
    // downwards vector.
    // The real velocity is this tick position subtract last tick position
    @Unique
    private static Vec3 roundabout$getRealWorldVelocity(Entity entity, Direction prevGravityDirection) {
        if (entity.isControlledByLocalInstance()) {
            return new Vec3(
                    entity.getX() - entity.xo,
                    entity.getY() - entity.yo,
                    entity.getZ() - entity.zo);
        }

        return RotationUtil.vecPlayerToWorld(entity.getDeltaMovement(), prevGravityDirection);
    }

    @Unique
    public Entity rdbt$this() {
        return ((Entity) (Object) this);
    }

    @Unique
    @Override
    public void roundabout$updateGravityStatus() {

        Direction oldGravityDirection = roundabout$getGravityDirection();
        double oldGravityStrength = roundabout$currGravityStrength;

        if (!this.level.isClientSide()) {
            Entity vehicle = getVehicle();
            if (vehicle != null) {
                roundabout$setGravityDirection(GravityAPI.getGravityDirection(vehicle));
                roundabout$currGravityStrength = GravityAPI.getGravityStrength(vehicle);
            } else if (rdbt$this() instanceof PlanetWavesEntity PW && PW.getOffsetType() == OffsetIndex.LOOSE){
                roundabout$setGravityDirection(Direction.DOWN);
            }  else if (rdbt$this() instanceof FollowingStandEntity SE && SE.getFollowingAggressive() != null) {
                    roundabout$setGravityDirection(GravityAPI.getGravityDirection(SE.getFollowingAggressive()));
                    roundabout$currGravityStrength = GravityAPI.getGravityStrength(SE.getFollowingAggressive());
            } else if (rdbt$this() instanceof CinderellaVisageDisplayEntity CD && CD.getStandUser() != null) {
                roundabout$setGravityDirection(GravityAPI.getGravityDirection(CD.getStandUser()));
                roundabout$currGravityStrength = GravityAPI.getGravityStrength(CD.getStandUser());
            } else if (rdbt$this() instanceof CrossfireHurricaneEntity CD && CD.getUser() != null
                    && CD.getCrossNumber() != 7) {
                roundabout$setGravityDirection(GravityAPI.getGravityDirection(CD.getUser()));
                roundabout$currGravityStrength = GravityAPI.getGravityStrength(CD.getUser());
            } else if(rdbt$this() instanceof BlackSabbathEntity BE && BE.getUser() != null){
                if(((StandUser)BE.getUser()).roundabout$getStandPowers() instanceof PowersBlackSabbath pb && !BE.getHunting()) {
                    roundabout$setGravityDirection(GravityAPI.getGravityDirection(BE.getUser()));
                    roundabout$currGravityStrength = GravityAPI.getGravityStrength(BE.getUser());
                }
            }else if (rdbt$this() instanceof LivingEntity LE && LE.isSleeping()) {
                roundabout$setGravityDirection(Direction.DOWN);
            } else {
                if (!this.level.isClientSide()) {
                    Direction dr = Direction.DOWN;
                    if (rdbt$this() instanceof LivingEntity LE &&
                            ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW
                            && PW.hasExtendedHeelsForWalking()) {
                        dr = PW.getHeelDirection();
                    } else if (rdbt$this() instanceof LivingEntity LE &&
                            ((StandUser) LE).roundabout$getStandPowers() instanceof PowersDiverDown PDD
                            && PDD.inZipMode()) {
                        dr = PDD.getHeelDirection();
                    } else if (rdbt$this() instanceof Player pl
                            && ((IFatePlayer) pl).rdbt$getFatePowers() instanceof VampiricFate VP
                            && VP.isPlantedInWall()) {
                        dr = VP.getWallWalkDirection();
                    } else if (rdbt$this() instanceof LivingEntity LE && LE.hasEffect(ModEffects.GRAVITY_FLIP)) {
                        MobEffectInstance mi = LE.getEffect(ModEffects.GRAVITY_FLIP);
                        if (mi != null) {
                            dr = GravityAPI.directionFromFlipAmplifier(mi.getAmplifier(), dr);
                        }
                        if (((StandUser) LE).roundabout$isPossessed()) {
                            dr = Direction.DOWN;
                        }
                    }
                    roundabout$setGravityDirection(dr);
                }
            }
            if (roundabout$isReadyToResetGravity()) {
                roundabout$setGravityDirection(roundabout$baseGravityDirection);
                roundabout$currGravityStrength = roundabout$baseGravityStrength;

                if (roundabout$currentEffectPriority == Double.MIN_VALUE) {
                    // if no effect is applied, reset the rotation parameters
                    roundabout$currentRotationParameters = RotationParameters.getDefault();
                }
            }

            roundabout$lastUpdateTickCount = tickCount;
        }
    }

    @Unique
    public boolean roundabout$isReadyToResetGravity() {
        return false;
    }

    // THE GENERAL MIXIN STUFF

    @SuppressWarnings("ConstantValue")
    @Inject(method = "makeBoundingBox()Lnet/minecraft/world/phys/AABB;", at = @At("RETURN"), cancellable = true, require = 0)
    private void inject_calculateBoundingBox(CallbackInfoReturnable<AABB> cir) {
        Entity entity = ((Entity) (Object) this);
        if (entity instanceof Projectile)
            return;

        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        AABB box = cir.getReturnValue().move(this.position.reverse());
        if (gravityDirection.getAxisDirection() == Direction.AxisDirection.POSITIVE) {
            box = box.move(0.0D, -1.0E-6D, 0.0D);
        }
        cir.setReturnValue(RotationUtil.boxPlayerToWorld(box, gravityDirection).move(this.position));
    }

    @Inject(method = "calculateViewVector(FF)Lnet/minecraft/world/phys/Vec3;", at = @At("RETURN"), cancellable = true, require = 0)
    private void inject_getRotationVector(CallbackInfoReturnable<Vec3> cir) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        cir.setReturnValue(RotationUtil.vecPlayerToWorld(cir.getReturnValue(), gravityDirection));
    }

    @Inject(method = "getBlockPosBelowThatAffectsMyMovement()Lnet/minecraft/core/BlockPos;", at = @At("HEAD"), cancellable = true, require = 0)
    private void inject_getVelocityAffectingPos(CallbackInfoReturnable<BlockPos> cir) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        cir.setReturnValue(BlockPos
                .containing(this.position.add(Vec3.atLowerCornerOf(gravityDirection.getNormal()).scale(0.5000001D))));
    }

    @Inject(method = "getEyePosition()Lnet/minecraft/world/phys/Vec3;", at = @At("HEAD"), cancellable = true, require = 0)
    private void inject_getEyePos(CallbackInfoReturnable<Vec3> cir) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        cir.setReturnValue(
                RotationUtil.vecPlayerToWorld(0.0D, this.eyeHeight, 0.0D, gravityDirection).add(this.position));
    }

    @Inject(method = "getEyePosition(F)Lnet/minecraft/world/phys/Vec3;", at = @At("HEAD"), cancellable = true, require = 0)
    private void inject_getCameraPosVec(float tickDelta, CallbackInfoReturnable<Vec3> cir) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        Vec3 vec3d = RotationUtil.vecPlayerToWorld(0.0D, this.eyeHeight, 0.0D, gravityDirection);

        double d = Mth.lerp((double) tickDelta, this.xo, this.getX()) + vec3d.x;
        double e = Mth.lerp((double) tickDelta, this.yo, this.getY()) + vec3d.y;
        double f = Mth.lerp((double) tickDelta, this.zo, this.getZ()) + vec3d.z;
        cir.setReturnValue(new Vec3(d, e, f));
    }

    @Inject(method = "getLightLevelDependentMagicValue()F", at = @At("HEAD"), cancellable = true, require = 0)
    private void inject_getBrightnessAtFEyes(CallbackInfoReturnable<Float> cir) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        cir.setReturnValue(this.level.hasChunkAt(this.getBlockX(), this.getBlockZ())
                ? this.level.getLightLevelDependentMagicValue(BlockPos.containing(this.getEyePosition()))
                : 0.0F);
    }

    // transform move vector from local to world (the velocity is local)
    @ModifyVariable(method = "move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private Vec3 modify_move_Vec3d_0_0(Vec3 vec3d) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (rdbdt$taggedForFlip) {
            rdbdt$taggedForFlip = false;
            vec3d = RotationUtil.vecWorldToPlayer(vec3d, gravityDirection).add(0, -0.012, 0);
        } else {
            if (gravityDirection != Direction.DOWN && (rdbt$this() instanceof Player PE &&
                    !(PE.isFallFlying() || PE.getAbilities().flying
                            || PE.isSpectator()))) {
                vec3d = vec3d.add(0, -0.012, 0);
            }
        }
        if (gravityDirection == Direction.DOWN) {
            return vec3d;
        }

        return RotationUtil.vecPlayerToWorld(vec3d, gravityDirection);
    }

    // transform the argument vector back to local coordinate
    @ModifyVariable(method = "move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V", ordinal = 0), ordinal = 0, argsOnly = true)
    private Vec3 modify_move_Vec3d_0_1(Vec3 vec3d) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN) {
            return vec3d;
        }

        return RotationUtil.vecWorldToPlayer(vec3d, gravityDirection);
    }

    // transform the local variable (result from collide()) to local coordinate
    @ModifyVariable(method = "move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V", ordinal = 0), ordinal = 1)
    private Vec3 modify_move_Vec3d_1(Vec3 vec3d) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN) {
            return vec3d;
        }

        return RotationUtil.vecWorldToPlayer(vec3d, gravityDirection);
    }

    @ModifyVariable(method = "move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V", at = @At("STORE"), ordinal = 1, argsOnly = false)
    private BlockPos rdbt$move(BlockPos bpos) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN) {
            return bpos;
        }

        return getOnPosLegacy();
    }

    @Inject(method = "move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V", at = @At(value = "INVOKE", target = "Ljava/lang/Math;sqrt(D)D", ordinal = 0, shift = At.Shift.AFTER), locals = LocalCapture.CAPTURE_FAILHARD)
    private void rdbt$stepsProperly(MoverType $$0, Vec3 $$1, CallbackInfo ci, Vec3 $$2, double $$3, boolean $$5,
            boolean $$6, BlockPos $$7, BlockState $$8, Block $$10, Entity.MovementEmission $$11, double $$12,
            double $$13, double $$14, BlockPos $$15, BlockState $$16) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        Vec3 collide = $$2;
        Vec3 collide2 = $$2;

        BlockPos bpos = this.getOnPos();
        BlockState bstate = this.level().getBlockState(bpos);

        double leng = 0;
        leng = Math.sqrt(collide.x * collide.x + collide.z * collide.z);

        this.walkDist = this.walkDistO + (float) leng * 0.6F;

        this.moveDist = this.moveDist - (float) Math.sqrt($$12 * $$12 + $$13 * $$13 + $$14 * $$14) * 0.6F;

        boolean $$17 = this.isStateClimbable(bstate);
        if (!$$17) {
            // collide2 = RotationUtil.vecWorldToPlayer(collide2,gravityDirection);

            if (gravityDirection == Direction.NORTH || gravityDirection == Direction.SOUTH) {
                collide2 = new Vec3(collide.x, collide.y, 0);
            }
            if (gravityDirection == Direction.EAST || gravityDirection == Direction.WEST) {
                collide2 = new Vec3(0, collide.y, collide.z);
            }

            // collide2 = new Vec3(collide2.x,0,collide2.z);
        }
        this.moveDist = this.moveDist + (float) Math.sqrt(
                collide2.x * collide2.x + collide2.y * collide2.y + collide2.z * collide2.z) * 0.6F;

    }

    @Inject(method = "saveWithoutId(Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/nbt/CompoundTag;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;addAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V", shift = At.Shift.AFTER))
    public void roundabout$addAdditionalSaveData(CompoundTag $$0, CallbackInfoReturnable<CompoundTag> cir) {
        CompoundTag compoundtag = $$0.getCompound("roundabout");
        compoundtag.putByte("GravityDirection", MainUtil.getByteFromDirection(roundabout$getGravityDirection()));
        compoundtag.putByte("ExistPlane", roundabout$getExistPlane());
    }

    @Inject(method = "load(Lnet/minecraft/nbt/CompoundTag;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;readAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V", shift = At.Shift.AFTER))
    public void roundabout$readAdditionalSaveData(CompoundTag $$0, CallbackInfo ci) {
        Direction gd = MainUtil.getDirectionFromByte($$0.getCompound("roundabout").getByte("GravityDirection"));
        roundabout$setGravityDirection(gd);
        roundabout$setExistPlane($$0.getCompound("roundabout").getByte("ExistPlane"));
        if (gd != Direction.DOWN && rdbt$this() instanceof LivingEntity LE &&
                ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW) {
            PW.setHeelDirection(gd);
            PW.toggleSpikes(true);
        } else if (gd != Direction.DOWN && rdbt$this() instanceof Player PL &&
                ((IFatePlayer) PL).rdbt$getFatePowers() instanceof VampiricFate VP) {
            VP.setWallWalkDirection(gd);
        }
    }

    @Inject(method = "positionRider(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity$MoveFunction;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void rdbt$positionRider(Entity $$0, Entity.MoveFunction $$1, CallbackInfo ci) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;
        ci.cancel();
        if (this.hasPassenger($$0)) {
            double $$2 = this.getPassengersRidingOffset() + $$0.getMyRidingOffset();
            Vec3 transform = RotationUtil.vecPlayerToWorld(0, $$2, 0, gravityDirection);
            $$1.accept($$0,
                    this.getX() + transform.x,
                    this.getY() + transform.y,
                    this.getZ() + transform.z);
        }
    }

    @Inject(method = "getOnPosLegacy()Lnet/minecraft/core/BlockPos;", at = @At("HEAD"), cancellable = true, require = 0)
    private void inject_getLandingPos(CallbackInfoReturnable<BlockPos> cir) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;
        BlockPos blockPos = BlockPos.containing(
                RotationUtil.vecPlayerToWorld(0.0D, -0.20000000298023224D, 0.0D, gravityDirection).add(this.position));
        cir.setReturnValue(blockPos);
    }

    // transform the argument to local coordinate
    // the argument was transformed to local coord,
    // but bounding box stretch needs world coord
    // the argument was transformed to local coord,
    // but bounding box move needs world coord

    @Inject(method = "collide", at = @At("HEAD"), cancellable = true, require = 0)
    private void rdbt$collide(Vec3 $$0, CallbackInfoReturnable<Vec3> cir) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        AABB $$1 = this.getBoundingBox();
        List<VoxelShape> $$2 = this.level().getEntityCollisions(rdbt$this(), $$1.expandTowards($$0));
        $$0 = RotationUtil.vecWorldToPlayer($$0, gravityDirection);
        Vec3 $$3 = $$0.lengthSqr() == 0.0 ? $$0 : collideBoundingBox(rdbt$this(), $$0, $$1, this.level(), $$2);
        boolean $$4 = $$0.x != $$3.x;
        boolean $$5 = $$0.y != $$3.y;
        boolean $$6 = $$0.z != $$3.z;
        boolean $$7 = this.onGround() || $$5 && $$0.y < 0.0;
        if (this.maxUpStep() > 0.0F && $$7 && ($$4 || $$6)) {
            Vec3 $$8 = collideBoundingBox(rdbt$this(), new Vec3($$0.x, (double) this.maxUpStep(), $$0.z), $$1,
                    this.level(), $$2);
            Vec3 rotate = new Vec3($$0.x, 0.0, $$0.z);
            rotate = RotationUtil.vecPlayerToWorld(rotate, GravityAPI.getGravityDirection((Entity) (Object) this));
            Vec3 $$9 = collideBoundingBox(rdbt$this(), new Vec3(0.0, (double) this.maxUpStep(), 0.0),
                    $$1.expandTowards(rotate.x, rotate.y, rotate.z), this.level(), $$2);
            if ($$9.y < (double) this.maxUpStep()) {
                Vec3 rotate2 = $$9;
                rotate2 = RotationUtil.vecPlayerToWorld(rotate2,
                        GravityAPI.getGravityDirection((Entity) (Object) this));
                Vec3 $$10 = collideBoundingBox(rdbt$this(), new Vec3($$0.x, 0.0, $$0.z), $$1.move(rotate2),
                        this.level(), $$2).add($$9);
                if ($$10.horizontalDistanceSqr() > $$8.horizontalDistanceSqr()) {
                    $$8 = $$10;
                }
            }

            if ($$8.horizontalDistanceSqr() > $$3.horizontalDistanceSqr()) {
                Vec3 rotate2 = $$8;
                rotate2 = RotationUtil.vecPlayerToWorld(rotate2,
                        GravityAPI.getGravityDirection((Entity) (Object) this));
                Vec3 retrn = $$8.add(collideBoundingBox(rdbt$this(), new Vec3(0.0, -$$8.y + $$0.y, 0.0),
                        $$1.move(rotate2), this.level(), $$2));
                cir.setReturnValue(RotationUtil.vecPlayerToWorld(retrn, gravityDirection));
                return;
            }
        }

        Vec3 retrn = $$3;
        cir.setReturnValue(RotationUtil.vecPlayerToWorld(retrn, gravityDirection));
    }

    @Inject(method = "collideBoundingBox(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/level/Level;Ljava/util/List;)Lnet/minecraft/world/phys/Vec3;", at = @At("HEAD"), cancellable = true, require = 0)
    private static void roundabout$collideBoundingBox(@Nullable Entity entity, Vec3 movement, AABB entityBoundingBox,
            Level $$3, List<VoxelShape> collisions, CallbackInfoReturnable<Vec3> cir) {
        if (entity == null)
            return;
        Direction gravityDirection = GravityAPI.getGravityDirection(entity);
        if (gravityDirection == Direction.DOWN)
            return;

        movement = RotationUtil.vecPlayerToWorld(movement, gravityDirection);

        ImmutableList.Builder<VoxelShape> $$5 = ImmutableList.builderWithExpectedSize(collisions.size() + 1);
        if (!collisions.isEmpty()) {
            $$5.addAll(collisions);
        }

        WorldBorder $$6 = $$3.getWorldBorder();
        boolean $$7 = entity != null && $$6.isInsideCloseToBorder(entity, entityBoundingBox.expandTowards(movement));
        if ($$7) {
            $$5.add($$6.getCollisionShape());
        }

        $$5.addAll($$3.getBlockCollisions(entity, entityBoundingBox.expandTowards(movement)));

        cir.setReturnValue(RotationUtil.vecWorldToPlayer(
                rdbt$collideWithShapesGrav(movement, entityBoundingBox, $$5.build(), entity), gravityDirection));
    }

    @Unique
    private static Vec3 rdbt$collideWithShapesGrav(Vec3 movement, AABB entityBoundingBox, List<VoxelShape> collisions,
            Entity entity) {
        Direction gravityDirection;
        if (entity == null || (gravityDirection = GravityAPI.getGravityDirection(entity)) == Direction.DOWN) {
            return collideWithShapes(movement, entityBoundingBox, collisions);
        }

        Vec3 playerMovement = RotationUtil.vecWorldToPlayer(movement, gravityDirection);
        double playerMovementX = playerMovement.x;
        double playerMovementY = playerMovement.y;
        double playerMovementZ = playerMovement.z;
        Direction directionX = RotationUtil.dirPlayerToWorld(Direction.EAST, gravityDirection);
        Direction directionY = RotationUtil.dirPlayerToWorld(Direction.UP, gravityDirection);
        Direction directionZ = RotationUtil.dirPlayerToWorld(Direction.SOUTH, gravityDirection);
        if (playerMovementY != 0.0D) {
            playerMovementY = Shapes.collide(directionY.getAxis(), entityBoundingBox, collisions,
                    playerMovementY * directionY.getAxisDirection().getStep())
                    * directionY.getAxisDirection().getStep();
            if (playerMovementY != 0.0D) {
                entityBoundingBox = entityBoundingBox
                        .move(RotationUtil.vecPlayerToWorld(0.0D, playerMovementY, 0.0D, gravityDirection));
            }
        }

        boolean isZLargerThanX = Math.abs(playerMovementX) < Math.abs(playerMovementZ);
        if (isZLargerThanX && playerMovementZ != 0.0D) {
            playerMovementZ = Shapes.collide(directionZ.getAxis(), entityBoundingBox, collisions,
                    playerMovementZ * directionZ.getAxisDirection().getStep())
                    * directionZ.getAxisDirection().getStep();
            if (playerMovementZ != 0.0D) {
                entityBoundingBox = entityBoundingBox
                        .move(RotationUtil.vecPlayerToWorld(0.0D, 0.0D, playerMovementZ, gravityDirection));
            }
        }

        if (playerMovementX != 0.0D) {
            playerMovementX = Shapes.collide(directionX.getAxis(), entityBoundingBox, collisions,
                    playerMovementX * directionX.getAxisDirection().getStep())
                    * directionX.getAxisDirection().getStep();
            if (!isZLargerThanX && playerMovementX != 0.0D) {
                entityBoundingBox = entityBoundingBox
                        .move(RotationUtil.vecPlayerToWorld(playerMovementX, 0.0D, 0.0D, gravityDirection));
            }
        }

        if (!isZLargerThanX && playerMovementZ != 0.0D) {
            playerMovementZ = Shapes.collide(directionZ.getAxis(), entityBoundingBox, collisions,
                    playerMovementZ * directionZ.getAxisDirection().getStep())
                    * directionZ.getAxisDirection().getStep();
        }

        return RotationUtil.vecPlayerToWorld(playerMovementX, playerMovementY, playerMovementZ, gravityDirection);
    }

    @Inject(method = "isInWall", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$isInWall(CallbackInfoReturnable<Boolean> cir) {

        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        if (this.noPhysics) {
            cir.setReturnValue(false);
        } else {
            float $$0 = this.dimensions.width * 0.8F;

            Vec3 rotate = new Vec3((double) $$0, 1.0E-6, (double) $$0);
            rotate = RotationUtil.vecPlayerToWorld(rotate, GravityAPI.getGravityDirection((Entity) (Object) this));

            AABB $$1 = AABB.ofSize(this.getEyePosition(), rotate.x, rotate.y, rotate.z);
            cir.setReturnValue(BlockPos.betweenClosedStream($$1)
                    .anyMatch(
                            $$1x -> {
                                BlockState $$2 = this.level().getBlockState($$1x);
                                return !$$2.isAir()
                                        && $$2.isSuffocating(this.level(), $$1x)
                                        && Shapes.joinIsNotEmpty(
                                                $$2.getCollisionShape(this.level(), $$1x).move((double) $$1x.getX(),
                                                        (double) $$1x.getY(), (double) $$1x.getZ()),
                                                Shapes.create($$1),
                                                BooleanOp.AND);
                            }));
        }
    }

    @Inject(method = "getForward", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$getForward(CallbackInfoReturnable<Vec3> cir) {

        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        cir.setReturnValue(
                RotationUtil.vecPlayerToWorld(
                        Vec3.directionFromRotation(this.getRotationVector()), gravityDirection));
    }

    @Inject(method = "getDirection", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$getDirection(CallbackInfoReturnable<Direction> cir) {

        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        cir.setReturnValue(Direction
                .fromYRot(RotationUtil.rotPlayerToWorld((float) this.getYRot(), this.getXRot(), gravityDirection).x));
    }

    @Inject(method = "getBoundingBoxForPose(Lnet/minecraft/world/entity/Pose;)Lnet/minecraft/world/phys/AABB;", at = @At("RETURN"), cancellable = true, require = 0)
    private void inject_calculateBoundsForPose(Pose pos, CallbackInfoReturnable<AABB> cir) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        AABB box = cir.getReturnValue().move(this.position.reverse());
        box = box.inflate(-0.01); // avoid entering crouching because of floating point inaccuracy
        // if (gravityDirection.getAxisDirection() == Direction.AxisDirection.POSITIVE)
        // {
        //
        // }
        cir.setReturnValue(RotationUtil.boxPlayerToWorld(box, gravityDirection).move(this.position));
    }

    @Inject(method = "spawnSprintParticle()V", at = @At("HEAD"), cancellable = true, require = 0)
    private void inject_spawnSprintingParticles(CallbackInfo ci) {
        Entity ent = ((Entity) (Object) this);
        if (PowerTypes.isExistentiallyElsewhere(ent) &&
                !(level().isClientSide() && !PowerTypes.isErasingTime(ent) &&
                        !PowerTypes.isInADifferentExistence(ent, ClientUtil.getPlayer()))) {
            return;
        }

        Direction gravityDirection = GravityAPI.getGravityDirection(ent);
        if (gravityDirection == Direction.DOWN)
            return;

        ci.cancel();

        Vec3 floorPos = this.position()
                .subtract(RotationUtil.vecPlayerToWorld(0.0D, 0.20000000298023224D, 0.0D, gravityDirection));

        BlockPos blockPos = BlockPos.containing(floorPos);
        BlockState blockState = this.level.getBlockState(blockPos);
        if (blockState.getRenderShape() != RenderShape.INVISIBLE) {
            Vec3 particlePos = this.position()
                    .add(RotationUtil.vecPlayerToWorld(
                            (this.random.nextDouble() - 0.5D) * (double) this.dimensions.width, 0.1D,
                            (this.random.nextDouble() - 0.5D) * (double) this.dimensions.width, gravityDirection));
            Vec3 playerVelocity = this.getDeltaMovement();
            Vec3 particleVelocity = RotationUtil.vecPlayerToWorld(playerVelocity.x * -4.0D, 1.5D,
                    playerVelocity.z * -4.0D, gravityDirection);
            this.level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockState), particlePos.x,
                    particlePos.y, particlePos.z, particleVelocity.x, particleVelocity.y, particleVelocity.z);
        }
    }

    @Inject(method = "onAboveBubbleCol(Z)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$onAboveBubbleCol(boolean $$0, CallbackInfo ci) {
        if (rdbt$this() instanceof LivingEntity LE
                && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW
                && PW.hasExtendedHeelsForWalking()) {
            ci.cancel();
        }
        if (rdbt$this() instanceof LivingEntity LE
                && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersDiverDown PDD && PDD.inZipMode()) {
            ci.cancel();
        }
    }

    @Inject(method = "onInsideBubbleColumn(Z)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$onInsideBubbleColumn(boolean $$0, CallbackInfo ci) {
        if (rdbt$this() instanceof LivingEntity LE
                && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW
                && PW.hasExtendedHeelsForWalking()) {
            ci.cancel();
        }
    }

    @Inject(method = "isPushedByFluid", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$isPushedByFluid(CallbackInfoReturnable<Boolean> cir) {
        if (rdbt$this() instanceof LivingEntity LE
                && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW
                && PW.hasExtendedHeelsForWalking()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "updateFluidHeightAndDoFluidPushing(Lnet/minecraft/tags/TagKey;D)Z", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$updateFluidHeightAndDoFluidPushing(TagKey<Fluid> $$0, double $$1,
            CallbackInfoReturnable<Boolean> cir) {
        if (Objects.equals(ModPacketHandler.PLATFORM_ACCESS.getPlatformName(), "Forge")) {
            return;
        }

        boolean counterPushing = false;
        if (rdbt$this() instanceof LivingEntity LE
                && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW
                && PW.hasExtendedHeelsForWalking()) {
            counterPushing = true;
        }

        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN && !counterPushing)
            return;

        if (this.touchingUnloadedChunk()) {
            cir.setReturnValue(false);
        } else {
            AABB $$2 = this.getBoundingBox().deflate(0.001);
            int $$3 = Mth.floor($$2.minX);
            int $$4 = Mth.ceil($$2.maxX);
            int $$5 = Mth.floor($$2.minY);
            int $$6 = Mth.ceil($$2.maxY);
            int $$7 = Mth.floor($$2.minZ);
            int $$8 = Mth.ceil($$2.maxZ);
            double $$9 = 0.0;
            boolean $$10 = this.isPushedByFluid();
            if (counterPushing) {
                $$10 = false;
            }
            boolean $$11 = false;
            Vec3 $$12 = Vec3.ZERO;
            int $$13 = 0;
            BlockPos.MutableBlockPos $$14 = new BlockPos.MutableBlockPos();

            for (int $$15 = $$3; $$15 < $$4; $$15++) {
                for (int $$16 = $$5; $$16 < $$6; $$16++) {
                    for (int $$17 = $$7; $$17 < $$8; $$17++) {
                        $$14.set($$15, $$16, $$17);
                        FluidState $$18 = this.level().getFluidState($$14);
                        if ($$18.is($$0)) {
                            double $$19 = (double) ((float) $$16 + $$18.getHeight(this.level(), $$14));
                            if ($$19 >= $$2.minY) {
                                $$11 = true;
                                $$9 = Math.max($$19 - $$2.minY, $$9);
                                if ($$10) {
                                    Vec3 $$20 = $$18.getFlow(this.level(), $$14);
                                    if ($$9 < 0.4) {
                                        $$20 = $$20.scale($$9);
                                    }

                                    $$12 = $$12.add($$20);
                                    $$13++;
                                }
                            }
                        }
                    }
                }
            }

            if ($$12.length() > 0.0) {
                if ($$13 > 0) {
                    $$12 = $$12.scale(1.0 / (double) $$13);
                }

                if (!(((Entity) (Object) this) instanceof Player)) {
                    $$12 = $$12.normalize();
                }

                Vec3 $$21 = this.getDeltaMovement();
                $$12 = $$12.scale($$1 * 1.0);
                double $$22 = 0.003;
                if (Math.abs($$21.x) < 0.003 && Math.abs($$21.z) < 0.003 && $$12.length() < 0.0045000000000000005) {
                    $$12 = $$12.normalize().scale(0.0045000000000000005);
                }

                // This is the main change made to the function
                this.setDeltaMovement(
                        this.getDeltaMovement().add(RotationUtil.vecWorldToPlayer($$12, gravityDirection)));
            }

            this.fluidHeight.put($$0, $$9);
            cir.setReturnValue($$11);
        }
    }

    @Inject(method = "push(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void inject_pushAwayFrom(Entity entity, CallbackInfo ci) {
        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        Direction otherGravityDirection = GravityAPI.getGravityDirection(entity);

        if (gravityDirection == Direction.DOWN && otherGravityDirection == Direction.DOWN)
            return;

        ci.cancel();

        if (!this.isPassengerOfSameVehicle(entity)) {
            if (!entity.noPhysics && !this.noPhysics) {
                Vec3 entityOffset = entity.getBoundingBox().getCenter().subtract(this.getBoundingBox().getCenter());

                {
                    Vec3 playerEntityOffset = RotationUtil.vecWorldToPlayer(entityOffset, gravityDirection);
                    double dx = playerEntityOffset.x;
                    double dz = playerEntityOffset.z;
                    double f = Mth.absMax(dx, dz);
                    if (f >= 0.009999999776482582D) {
                        f = Math.sqrt(f);
                        dx /= f;
                        dz /= f;
                        double g = 1.0D / f;
                        if (g > 1.0D) {
                            g = 1.0D;
                        }

                        dx *= g;
                        dz *= g;
                        dx *= 0.05000000074505806D;
                        dz *= 0.05000000074505806D;
                        if (!this.isVehicle()) {
                            this.push(-dx, 0.0D, -dz);
                        }
                    }
                }

                {
                    Vec3 entityEntityOffset = RotationUtil.vecWorldToPlayer(entityOffset, otherGravityDirection);
                    double dx = entityEntityOffset.x;
                    double dz = entityEntityOffset.z;
                    double f = Mth.absMax(dx, dz);
                    if (f >= 0.009999999776482582D) {
                        f = Math.sqrt(f);
                        dx /= f;
                        dz /= f;
                        double g = 1.0D / f;
                        if (g > 1.0D) {
                            g = 1.0D;
                        }

                        dx *= g;
                        dz *= g;
                        dx *= 0.05000000074505806D;
                        dz *= 0.05000000074505806D;
                        if (!entity.isVehicle()) {
                            entity.push(dx, 0.0D, dz);
                        }
                    }
                }
            }
        }
    }

    @Inject(method = "isFree(DDD)Z", at = @At("HEAD"), cancellable = true, require = 0)
    private void roundabout$isFree(double $$0, double $$1, double $$2, CallbackInfoReturnable<Boolean> cir) {

        Direction gravityDirection = GravityAPI.getGravityDirection((Entity) (Object) this);
        if (gravityDirection == Direction.DOWN)
            return;

        Vec3 rotate = new Vec3($$0, $$1, $$2);
        rotate = RotationUtil.vecPlayerToWorld(rotate, GravityAPI.getGravityDirection((Entity) (Object) this));
        cir.setReturnValue(this.isFree(this.getBoundingBox().move(rotate.x, rotate.y, rotate.z)));
    }

    @ModifyVariable(method = "updateFluidOnEyes()V", at = @At(value = "STORE"), ordinal = 0)
    private double submergedInWaterEyeFix(double d) {
        d = this.getEyePosition().y();
        return d;
    }

    @ModifyVariable(method = "updateFluidOnEyes()V", at = @At(value = "STORE"), ordinal = 0)
    private BlockPos submergedInWaterPosFix(BlockPos blockpos) {
        blockpos = BlockPos.containing(this.getEyePosition());
        return blockpos;
    }

    /**
     * Shadows, ignore
     * -------------------------------------------------------------------------------------------------------------
     */

    @Shadow
    private Vec3 position;

    @Shadow
    private EntityDimensions dimensions;

    @Shadow
    private float eyeHeight;

    @Shadow
    public double xo;

    @Shadow
    public double yo;

    @Shadow
    public double zo;

    @Shadow
    public abstract double getX();

    @Shadow
    public abstract Vec3 getEyePosition();

    @Shadow
    public abstract double getY();

    @Shadow
    public abstract double getZ();

    @Shadow
    public Level level;

    @Shadow
    public abstract int getBlockX();

    @Shadow
    public abstract int getBlockZ();

    @Shadow
    public boolean noPhysics;

    @Shadow
    public abstract Vec3 getDeltaMovement();

    @Shadow
    public abstract boolean isVehicle();

    @Shadow
    public abstract AABB getBoundingBox();

    @Shadow
    public static Vec3 collideWithShapes(Vec3 movement, AABB entityBoundingBox, List<VoxelShape> collisions) {
        return null;
    }

    @Shadow
    public abstract Vec3 position();

    @Shadow
    public abstract boolean isPassengerOfSameVehicle(Entity entity);

    @Shadow
    public abstract void push(double deltaX, double deltaY, double deltaZ);

    @Shadow
    protected abstract void onBelowWorld();

    @Shadow
    public abstract double getEyeY();

    @Shadow
    public abstract float getViewYRot(float tickDelta);

    @Shadow
    public abstract float getYRot();

    @Shadow
    public abstract float getXRot();

    @Shadow
    @Final
    protected RandomSource random;

    @Shadow
    public float fallDistance;

    @Shadow
    public abstract SynchedEntityData getEntityData();

    @Shadow
    @Final
    protected SynchedEntityData entityData;

    @Shadow
    public abstract float maxUpStep();

    @Shadow
    private boolean onGround;
    @Shadow
    private float maxUpStep;

    @Shadow
    public static Vec3 collideBoundingBox(@org.jetbrains.annotations.Nullable Entity entity, Vec3 vec3, AABB aABB,
            Level level, List<VoxelShape> list) {
        return null;
    }

    @Shadow
    public abstract Level level();

    @Shadow
    public abstract boolean touchingUnloadedChunk();

    @Shadow
    public abstract boolean isPushedByFluid();

    @Shadow
    protected Object2DoubleMap<TagKey<Fluid>> fluidHeight;

    @Shadow
    public abstract void setDeltaMovement(Vec3 vec3);

    @Shadow
    protected abstract boolean isFree(AABB aABB);
}
