package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowBehavior;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowRegistry;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class SpinThrownItemEntity extends ThrowableItemProjectile {
    private static final EntityDataAccessor<Byte> DATA_THROW_TYPE =
            SynchedEntityData.defineId(SpinThrownItemEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Byte> DATA_BOOMERANG_PHASE =
            SynchedEntityData.defineId(SpinThrownItemEntity.class, EntityDataSerializers.BYTE);
    // generic behavior stuff that can be used in registry to do unique things. look at heart of the sea as an example
    private static final EntityDataAccessor<Integer> DATA_BEHAVIOR_STATE =
            SynchedEntityData.defineId(SpinThrownItemEntity.class, EntityDataSerializers.INT);

    private int stateTicks = 0;
    private Object behaviorData;

    public static final byte PHASE_OUTBOUND = 0;
    public static final byte PHASE_RETURNING = 1;

    private int bounces = 0;
    private boolean boomerangHold = false;
    private Vec3 spiralAxis = null;

    public SpinThrownItemEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public SpinThrownItemEntity(EntityType<? extends ThrowableItemProjectile> type, LivingEntity shooter, Level level) {
        super(type, shooter, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_THROW_TYPE, SpinGeneralPowers.THROW_STRAIGHT);
        this.entityData.define(DATA_BOOMERANG_PHASE, PHASE_OUTBOUND);
        this.entityData.define(DATA_BEHAVIOR_STATE, 0);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.IRON_NUGGET;
    }

    private SpinThrowBehavior getBehavior() {
        return SpinThrowRegistry.get(this.getItem().getItem());
    }

    private double getConfiguredSpeed() {
        SpinThrowBehavior behavior = getBehavior();
        return behavior != null ? behavior.getSpeed() : 1.0D;
    }

    @Override
    protected float getGravity() {
        SpinThrowBehavior behavior = getBehavior();
        if (behavior != null && behavior.shouldHoldPosition(this)) {
            return 0.0F;
        }
        if (this.isBoomerang() || this.isSpiral()) {
            return 0.0F;
        }
        return behavior != null ? behavior.getGravity() : super.getGravity();
    }

    @Override
    public void tick() {
        this.stateTicks++;
        SpinThrowBehavior behavior = getBehavior();
        boolean held = behavior != null && behavior.shouldHoldPosition(this);

        if (held) {
            this.setDeltaMovement(Vec3.ZERO);
            this.setNoGravity(true);
        }

        super.tick();

        if (this.isBoomerang() && this.getOwner() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
            if (this.isBoomerangControllable()) {
                spinPowers.setActiveBoomerang(this);
            } else {
                spinPowers.clearActiveBoomerang(this);
            }
        }

        if (this.isReturning()) {
            Entity owner = this.getOwner();
            if (!(owner instanceof LivingEntity livingOwner) || !livingOwner.isAlive() || livingOwner.isRemoved() || this.stateTicks > 200) {
                if (!this.level().isClientSide()) {
                    finishOrDrop(behavior);
                }
            } else {
                tickReturnToOwner(livingOwner);
            }
        } else if (!held) {
            if (this.isBoomerang()) {
                tickBoomerang();
            } else if (this.isSpiral()) {
                tickSpiral();
            }
        }

        if (!this.level().isClientSide() && behavior != null) {
            behavior.onTick(this);
            int returnAfter = behavior.getReturnAfterTicks();
            if (returnAfter >= 0 && !this.isReturning() && this.tickCount >= returnAfter) {
                this.triggerReturn();
            }
        }
    }

    private void tickBoomerang() {
        Entity owner = this.getOwner();
        if (!(owner instanceof LivingEntity livingOwner) || !livingOwner.isAlive() || livingOwner.isRemoved() || this.tickCount > 200) {
            if (!this.level().isClientSide()) {
                finishOrDrop(getBehavior());
            }
            return;
        }

        if (this.getBoomerangPhase() == PHASE_OUTBOUND) {
            double distSqr = this.distanceToSqr(livingOwner);
            boolean pastMax = this.tickCount >= 40 || distSqr > 24.0D * 24.0D;
            boolean releasedAfterGrace = !this.level().isClientSide() && this.tickCount >= 12 && !this.boomerangHold;

            if (pastMax || releasedAfterGrace) {
                startBoomerangReturn();
            } else if (!this.level().isClientSide() && this.boomerangHold) {
                Vec3 current = this.getDeltaMovement();
                if (current.lengthSqr() > 1.0E-6D) {
                    double speed = Math.max(current.length(), 0.75D);
                    Vec3 look = livingOwner.getLookAngle().normalize();
                    Vec3 steered = current.normalize().lerp(look, 0.14D).normalize().scale(speed);
                    this.setDeltaMovement(steered);
                }
            }
        } else {
            tickReturnToOwner(livingOwner);
        }
    }

    private void tickSpiral() {
        Entity owner = this.getOwner();
        if (!(owner instanceof LivingEntity livingOwner) || !livingOwner.isAlive() || livingOwner.isRemoved() || this.tickCount > 200) {
            if (!this.level().isClientSide()) {
                finishOrDrop(getBehavior());
            }
            return;
        }

        if (this.getBoomerangPhase() == PHASE_RETURNING) {
            tickReturnToOwner(livingOwner);
            return;
        }

        double distSqr = this.distanceToSqr(livingOwner);
        if (this.tickCount >= 40 || distSqr > 24.0D * 24.0D) {
            startBoomerangReturn();
            return;
        }

        if (this.spiralAxis == null) {
            Vec3 vel = this.getDeltaMovement();
            if (vel.lengthSqr() > 1.0E-4D) {
                this.spiralAxis = vel.normalize();
            } else {
                return;
            }
        }

        Vec3 refUp = Math.abs(this.spiralAxis.y) > 0.99D ? new Vec3(1.0D, 0.0D, 0.0D) : new Vec3(0.0D, 1.0D, 0.0D);
        Vec3 right = this.spiralAxis.cross(refUp).normalize();
        Vec3 up = right.cross(this.spiralAxis).normalize();

        double angle = this.tickCount * 0.55D;
        double lateralSpeed = 0.28D;
        double forwardSpeed = Math.max(getConfiguredSpeed(), 0.65D);

        Vec3 helixVelocity = this.spiralAxis.scale(forwardSpeed)
                .add(right.scale(Math.cos(angle) * lateralSpeed))
                .add(up.scale(Math.sin(angle) * lateralSpeed));
        this.setDeltaMovement(helixVelocity);
    }

    private void tickReturnToOwner(LivingEntity livingOwner) {
        this.noPhysics = true;
        Vec3 target = livingOwner.getEyePosition().subtract(0.0D, 0.2D, 0.0D);
        Vec3 toOwner = target.subtract(this.position());
        if (toOwner.lengthSqr() <= 2.25D) {
            if (!this.level().isClientSide()) {
                catchByOwner(livingOwner);
            }
            return;
        }
        double returnSpeed = Math.max(getConfiguredSpeed(), 1.15D);
        this.setDeltaMovement(toOwner.normalize().scale(returnSpeed));
    }

    public void startBoomerangReturn() {
        if (this.getBoomerangPhase() != PHASE_RETURNING) {
            this.setBoomerangPhase(PHASE_RETURNING);
            this.noPhysics = true;
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        SpinThrowBehavior behavior = getBehavior();
        if (this.isReturning() || (behavior != null && behavior.shouldHoldPosition(this))) {
            return;
        }
        super.onHitEntity(result);
        if (!this.level().isClientSide()) {
            if (result.getEntity() == this.getOwner() && this.tickCount < 5) {
                return;
            }
            if (behavior != null) {
                behavior.onHitEntity(this, result);
                if (behavior.shouldHoldPosition(this)) {
                    return;
                }
                finishOrDrop(behavior);
            } else {
                this.discard();
            }
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        SpinThrowBehavior behavior = getBehavior();
        if (this.isReturning() || (behavior != null && behavior.shouldHoldPosition(this))) {
            return;
        }
        super.onHitBlock(result);
        if (!this.level().isClientSide()) {
            if (behavior != null) {
                behavior.onHitBlock(this, result);
                if (behavior.shouldHoldPosition(this)) {
                    return;
                }
                if (this.bounces < behavior.getMaxBounces()) {
                    this.bounces++;
                    bounceOffFace(result.getDirection());
                    return;
                }
                finishOrDrop(behavior);
            } else {
                this.discard();
            }
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        if (this.isBoomerang() && this.getOwner() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
            spinPowers.clearActiveBoomerang(this);
        }
        super.remove(reason);
    }

    private void bounceOffFace(Direction face) {
        Vec3 motion = this.getDeltaMovement();
        double restitution = 0.75D;
        Vec3 reflected = switch (face.getAxis()) {
            case X -> new Vec3(-motion.x * restitution, motion.y * restitution, motion.z * restitution);
            case Y -> new Vec3(motion.x * restitution, -motion.y * restitution, motion.z * restitution);
            case Z -> new Vec3(motion.x * restitution, motion.y * restitution, -motion.z * restitution);
        };
        this.setDeltaMovement(reflected);

        if (this.spiralAxis != null) {
            this.spiralAxis = switch (face.getAxis()) {
                case X -> new Vec3(-this.spiralAxis.x, this.spiralAxis.y, this.spiralAxis.z);
                case Y -> new Vec3(this.spiralAxis.x, -this.spiralAxis.y, this.spiralAxis.z);
                case Z -> new Vec3(this.spiralAxis.x, this.spiralAxis.y, -this.spiralAxis.z);
            };
        }
    }

    private void catchByOwner(LivingEntity owner) {
        if (owner instanceof Player player && player.isCreative()) {
            this.discard();
            return;
        }
        ItemStack returned = this.getItem().copy();
        if (!(owner instanceof Player player) || !player.getInventory().add(returned)) {
            ItemEntity drop = new ItemEntity(this.level(), owner.getX(), owner.getY(), owner.getZ(), returned);
            this.level().addFreshEntity(drop);
        }
        this.discard();
    }

    private void finishOrDrop(SpinThrowBehavior behavior) {
        if (behavior != null && behavior.shouldDropItemOnFinish()) {
            ItemEntity drop = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), this.getItem().copy());
            this.level().addFreshEntity(drop);
        }
        this.discard();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putByte("SpinThrowType", this.getThrowType());
        tag.putByte("SpinBoomerangPhase", this.getBoomerangPhase());
        tag.putInt("SpinBounces", this.bounces);
        if (this.spiralAxis != null) {
            tag.putBoolean("SpinHasSpiralAxis", true);
            tag.putDouble("SpinSpiralX", this.spiralAxis.x);
            tag.putDouble("SpinSpiralY", this.spiralAxis.y);
            tag.putDouble("SpinSpiralZ", this.spiralAxis.z);
        }
        tag.putInt("SpinBehaviorState", this.getBehaviorState());
        tag.putInt("SpinStateTicks", this.stateTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setThrowType(tag.getByte("SpinThrowType"));
        this.setBoomerangPhase(tag.getByte("SpinBoomerangPhase"));
        this.bounces = tag.getInt("SpinBounces");
        if (tag.getBoolean("SpinHasSpiralAxis")) {
            this.spiralAxis = new Vec3(
                    tag.getDouble("SpinSpiralX"),
                    tag.getDouble("SpinSpiralY"),
                    tag.getDouble("SpinSpiralZ")
            );
        }
        this.setBehaviorState(tag.getInt("SpinBehaviorState"));
        this.stateTicks = tag.getInt("SpinStateTicks");
    }

    public byte getThrowType() {
        return this.entityData.get(DATA_THROW_TYPE);
    }
    public void setThrowType(byte throwType) {
        this.entityData.set(DATA_THROW_TYPE, throwType);
    }
    public byte getBoomerangPhase() {
        return this.entityData.get(DATA_BOOMERANG_PHASE);
    }
    public void setBoomerangPhase(byte phase) {
        this.entityData.set(DATA_BOOMERANG_PHASE, phase);
    }
    public boolean isBoomerang() {
        return this.getThrowType() == SpinGeneralPowers.THROW_BOOMERANG;
    }
    public boolean isSpiral() {
        return this.getThrowType() == SpinGeneralPowers.THROW_SPIRAL;
    }
    public boolean isReturning() {
        return this.getBoomerangPhase() == PHASE_RETURNING;
    }
    public void setBoomerangHold(boolean held) {
        this.boomerangHold = held;
    }
    public boolean isBoomerangControllable() {
        SpinThrowBehavior behavior = getBehavior();
        return this.isBoomerang()
                && !this.noPhysics
                && this.getBoomerangPhase() == PHASE_OUTBOUND
                && !(behavior != null && behavior.shouldHoldPosition(this));
    }
    public int getBehaviorState() {
        return this.entityData.get(DATA_BEHAVIOR_STATE);
    }
    public void setBehaviorState(int state) {
        if (this.getBehaviorState() != state) {
            this.entityData.set(DATA_BEHAVIOR_STATE, state);
            this.stateTicks = 0;
        }
    }
    public int getStateTicks() {
        return this.stateTicks;
    }
    public Object getBehaviorData() {
        return this.behaviorData;
    }
    public void setBehaviorData(Object data) {
        this.behaviorData = data;
    }
    public void triggerReturn() {
        this.setNoGravity(false);
        this.startBoomerangReturn();
    }
    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (DATA_BEHAVIOR_STATE.equals(key)) {
            this.stateTicks = 0;
        }
    }
}