package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.index.SpinThrowOptions;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.item.WreckingBallItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class WreckingBallSatelliteEntity extends AbstractArrow {
    private static final EntityDataAccessor<Integer> DATA_COLOR =
            SynchedEntityData.defineId(WreckingBallSatelliteEntity.class, EntityDataSerializers.INT);

    private static final int OUTWARD_TICKS = 9;
    private static final int MAX_LIFETIME_TICKS = 120;
    private static final double RETURN_SPEED = 1.15;
    private static final float SATELLITE_DAMAGE = 3.0F;

    private static final double GRAZE_RADIUS = 0.85D;
    private final Set<UUID> grazedEntities = new HashSet<>();

    @Nullable
    private UUID parentBallUUID;
    @Nullable
    private WreckingBallEntity cachedParentBall;
    private boolean returning = false;
    private final Set<UUID> hitEntities = new HashSet<>();
    private int throwConfigMask = 0;

    public WreckingBallSatelliteEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
        this.pickup = Pickup.DISALLOWED;
        this.setNoGravity(true);
    }

    public WreckingBallSatelliteEntity(Level level, LivingEntity owner, WreckingBallEntity parentBall, int color) {
        super(ModEntities.WRECKING_BALL_SATELLITE, owner, level);
        this.pickup = Pickup.DISALLOWED;
        this.setNoGravity(true);
        this.setParentBall(parentBall);
        this.setColor(color);
        if (parentBall != null) {
            this.throwConfigMask = parentBall.getThrowConfigMask();
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_COLOR, WreckingBallItem.DEFAULT_SATELLITE_COLOR);
    }

    public int getColor() {
        return this.entityData.get(DATA_COLOR);
    }

    public void setColor(int color) {
        this.entityData.set(DATA_COLOR, color);
    }

    public void setParentBall(@Nullable WreckingBallEntity parentBall) {
        this.cachedParentBall = parentBall;
        this.parentBallUUID = parentBall != null ? parentBall.getUUID() : null;
    }

    @Nullable
    public WreckingBallEntity getParentBall() {
        if (this.cachedParentBall != null && this.cachedParentBall.isAlive()) {
            return this.cachedParentBall;
        }
        if (this.parentBallUUID != null && this.level() instanceof ServerLevel serverLevel) {
            Entity entity = serverLevel.getEntity(this.parentBallUUID);
            if (entity instanceof WreckingBallEntity ball && ball.isAlive()) {
                this.cachedParentBall = ball;
                return ball;
            }
        }
        return null;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide) {
            return;
        }

        checkGraze();

        if (this.tickCount > MAX_LIFETIME_TICKS) {
            this.discard();
            return;
        }

        if (!this.returning) {
            this.setDeltaMovement(this.getDeltaMovement().scale(0.94));
            if (this.tickCount >= OUTWARD_TICKS) {
                this.beginReturn();
            }
            return;
        }

        Vec3 prevPos = new Vec3(this.xo, this.yo, this.zo);
        Vec3 currPos = this.position();

        WreckingBallEntity parentBall = this.getParentBall();
        Entity owner = this.getOwner();

        if (parentBall != null) {
            Vec3 ballCenter = parentBall.position().add(0.0, parentBall.getBbHeight() * 0.5, 0.0);
            if (distanceToSegmentSqr(prevPos, currPos, ballCenter) <= 0.85) {
                parentBall.onSatelliteReturned();
                this.discard();
                return;
            }
            Vec3 ballVel = parentBall.getDeltaMovement();
            double chaseSpeed = Math.max(1.45, ballVel.length() + 0.55);
            steerToward(ballCenter.add(ballVel), chaseSpeed);
        } else if (owner != null && owner.isAlive()) {
            // if the Wrecking Ball already returned to the user, return directly to the user
            Vec3 ownerCenter = owner.getEyePosition().subtract(0.0, 0.35, 0.0);
            if (distanceToSegmentSqr(prevPos, currPos, ownerCenter) <= 1.44) {
                this.discard();
                return;
            }
            double chaseSpeed = Math.max(1.45, owner.getDeltaMovement().length() + 0.65);
            steerToward(ownerCenter, chaseSpeed);
        } else {
            this.discard();
        }
    }

    private void steerToward(Vec3 targetPos, double speed) {
        Vec3 toTarget = targetPos.subtract(this.position());
        double dist = toTarget.length();
        if (dist > 1.0E-4) {
            Vec3 desired = toTarget.scale(speed / dist);
            Vec3 steered = this.getDeltaMovement().scale(0.2).add(desired.scale(0.8));
            this.setDeltaMovement(steered);
            this.hasImpulse = true;
        }
    }

    private static double distanceToSegmentSqr(Vec3 a, Vec3 b, Vec3 p) {
        Vec3 ab = b.subtract(a);
        double lenSqr = ab.lengthSqr();
        if (lenSqr <= 1.0E-6) {
            return a.distanceToSqr(p);
        }
        double t = Math.max(0.0, Math.min(1.0, p.subtract(a).dot(ab) / lenSqr));
        return a.add(ab.scale(t)).distanceToSqr(p);
    }

    public boolean isReturning() {
        return this.returning;
    }

    public void beginReturn() {
        if (!this.returning) {
            this.returning = true;
        }
    }

    @Override
    protected boolean canHitEntity(Entity target) {
        if (target == this.getOwner() || target instanceof WreckingBallSatelliteEntity || target instanceof WreckingBallEntity) {
            return false;
        }
        return super.canHitEntity(target) && !this.hitEntities.contains(target.getUUID());
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity target = result.getEntity();
        if (this.level().isClientSide || !this.canHitEntity(target)) {
            return;
        }

        this.hitEntities.add(target.getUUID());

        if (isNerveStrikeEnabled()) {
            boolean applied = SteelBallEntity.applyNerveStrikeHit(target, this.getOwner(), isTransferStrikeEnabled());
            if (applied) {
                this.level().playSound(
                        null,
                        target.getX(),
                        target.getY(),
                        target.getZ(),
                        SoundEvents.AMETHYST_BLOCK_RESONATE,
                        SoundSource.PLAYERS,
                        0.65F,
                        1.35F
                );
            }
            return;
        }

        Entity owner = this.getOwner();
        DamageSource source = ModDamageTypes.of(this.level(), ModDamageTypes.SPIN, this, owner instanceof LivingEntity living ? living : null);

        if (target.hurt(source, SATELLITE_DAMAGE)) {
            this.level().playSound(
                    null,
                    target.getX(),
                    target.getY(),
                    target.getZ(),
                    SoundEvents.TRIDENT_HIT,
                    SoundSource.PLAYERS,
                    0.5F,
                    1.6F
            );
            if (target instanceof LivingEntity LT) {
                LT.addEffect(new MobEffectInstance(ModEffects.ATAXIA, 200, 0, false, false, false));
            }
        }
    }

    private void checkGraze() {
        if (this.isNerveStrikeEnabled()) { return; }
        Vec3 prevPos = new Vec3(this.xo, this.yo, this.zo);
        Vec3 currPos = this.position();
        AABB grazeBox = new AABB(prevPos, currPos).inflate(GRAZE_RADIUS);

        Entity owner = this.getOwner();
        for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class, grazeBox)) {
            if (target == owner || !target.isAlive() || target.isSpectator() || PowerTypes.isInADifferentExistence(this, target)) {
                continue;
            }
            if (this.grazedEntities.add(target.getUUID())) {
                target.addEffect(new MobEffectInstance(ModEffects.ATAXIA, 100, 0, false, false, false));
            }
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        Vec3 normal = Vec3.atLowerCornerOf(result.getDirection().getNormal());
        Vec3 vel = this.getDeltaMovement();
        Vec3 reflected = vel.subtract(normal.scale(2.0 * vel.dot(normal))).scale(0.65);

        this.setPos(result.getLocation().add(normal.scale(0.08)));
        this.setDeltaMovement(reflected);
        this.beginReturn();
    }

    @Override
    protected ItemStack getPickupItem() {
        return ItemStack.EMPTY;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SatelliteColor", this.getColor());
        tag.putBoolean("Returning", this.returning);
        tag.putInt("ThrowConfig", this.throwConfigMask);
        if (this.parentBallUUID != null) {
            tag.putUUID("ParentBallUUID", this.parentBallUUID);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("SatelliteColor")) {
            this.setColor(tag.getInt("SatelliteColor"));
        }
        this.returning = tag.getBoolean("Returning");
        if (tag.hasUUID("ParentBallUUID")) {
            this.parentBallUUID = tag.getUUID("ParentBallUUID");
        }
        if (tag.contains("ThrowConfig")) {
            this.throwConfigMask = tag.getInt("ThrowConfig");
        }
    }

    public void setThrowConfigMask(int mask) {
        this.throwConfigMask = mask;
    }

    public int getThrowConfigMask() {
        return this.throwConfigMask;
    }

    public boolean isNerveStrikeEnabled() {
        return SpinThrowOptions.NERVE_STRIKE.isEnabled(this.throwConfigMask);
    }

    public boolean isTransferStrikeEnabled() {
        return SpinThrowOptions.TRANSFER_STRIKE.isEnabled(this.throwConfigMask);
    }
}