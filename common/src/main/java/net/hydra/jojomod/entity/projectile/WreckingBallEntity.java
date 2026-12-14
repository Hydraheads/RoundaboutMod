package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.item.WreckingBallItem;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;

import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.List;

import static net.hydra.jojomod.util.MainUtil.sendParticlesIfPossible;

public class WreckingBallEntity extends SteelBallEntity {
    public static final int SATELLITE_COUNT = 12;

    private static final double HOVER_DRIFT_SPEED = 0.055D;
    private static final double PROXIMITY_TRIGGER_RANGE = 4.75D;
    private static final int MAX_HOVER_TICKS = 100;
    private static final int MACHINE_GUN_INTERVAL_TICKS = 5;

    private static final EntityDataAccessor<Integer> DATA_SATELLITE_COLOR =
            SynchedEntityData.defineId(WreckingBallEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ATTACHED_SATELLITES =
            SynchedEntityData.defineId(WreckingBallEntity.class, EntityDataSerializers.INT);

    private boolean satellitesLaunched = false;
    private Vec3 hoverDirection = Vec3.ZERO;

    public WreckingBallEntity(EntityType<? extends WreckingBallEntity> type, Level level) {
        super(type, level);
    }

    public WreckingBallEntity(Level level, LivingEntity shooter, ItemStack stack) {
        super(ModEntities.WRECKING_BALL_PROJECTILE, shooter, level, stack);
    }

    @Override
    public void setItem(ItemStack stack) {
        super.setItem(stack);
        int satColor = stack != null && stack.getItem() instanceof WreckingBallItem wb
                ? wb.getSatelliteColor(stack)
                : WreckingBallItem.DEFAULT_SATELLITE_COLOR;
        this.setSatelliteColor(satColor);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_SATELLITE_COLOR, WreckingBallItem.DEFAULT_SATELLITE_COLOR);
        this.entityData.define(DATA_ATTACHED_SATELLITES, SATELLITE_COUNT);
    }

    private boolean isSurfaceThrow() {
        return this.getThrowType() == SpinGeneralPowers.THROW_STRAIGHT;
    }

    private boolean isMobThrow() {
        return this.getThrowType() == SpinGeneralPowers.THROW_BOOMERANG;
    }

    private boolean isMachineGunThrow() {
        return this.getThrowType() == SpinGeneralPowers.THROW_SPIRAL;
    }

    public int getAttachedSatellites() {
        return this.entityData.get(DATA_ATTACHED_SATELLITES);
    }

    private void setAttachedSatellites(int count) {
        this.entityData.set(DATA_ATTACHED_SATELLITES, Math.max(0, Math.min(SATELLITE_COUNT, count)));
    }

    public void onSatelliteReturned() {
        this.setAttachedSatellites(this.getAttachedSatellites() + 1);
        this.level().playSound(
                null,
                this.getX(),
                this.getY(),
                this.getZ(),
                SoundEvents.EXPERIENCE_ORB_PICKUP,
                SoundSource.PLAYERS,
                0.25F,
                1.8F
        );
    }

    private boolean isActivelyHovering() {
        return (isMobThrow() || isMachineGunThrow())
                && !this.satellitesLaunched
                && !this.inGround
                && !this.isNoPhysics()
                && this.tickCount < MAX_HOVER_TICKS;
    }

    // used to slow down the ball for mob and aim throw
    @Override
    protected boolean tickCustomFlight() {
        if (!isActivelyHovering()) {
            return false;
        }

        this.setNoGravity(true);
        Vec3 vel = this.getDeltaMovement();
        double speed = vel.length();

        if (speed > HOVER_DRIFT_SPEED) {
            double nextSpeed = Math.max(HOVER_DRIFT_SPEED, speed * 0.82D);
            this.setDeltaMovement(vel.scale(nextSpeed / speed));
        }

        return true;
    }

    @Override
    public void tick() {
        if (isActivelyHovering()) {
            this.setDealtDamage(false);
        }

        super.tick();

        if ((isMobThrow() || isMachineGunThrow()) && !this.satellitesLaunched && !this.inGround && !this.isNoPhysics()) {
            if (this.tickCount >= MAX_HOVER_TICKS) {
                this.setDealtDamage(true);
                return;
            }

            this.setDealtDamage(false);

            if (!this.level().isClientSide && this.getDeltaMovement().lengthSqr() <= 0.04D) {
                if (isMobThrow()) {
                    LivingEntity target = findApproachingTarget();
                    if (target != null) {
                        fireShotgunAtTarget(target);
                    }
                } else if (isMachineGunThrow() && this.tickCount % MACHINE_GUN_INTERVAL_TICKS == 0) {
                    fireMachineGunShot();
                }
            }
        }
    }

    private void releaseSatellites(BlockHitResult result) {
        if (!isSurfaceThrow() || !(this.getOwner() instanceof LivingEntity shooter)) {
            return;
        }

        this.satellitesLaunched = true;
        this.setAttachedSatellites(0);

        Vec3 normal = Vec3.atLowerCornerOf(result.getDirection().getNormal());
        Vec3 spawnOrigin = result.getLocation().add(normal.scale(0.18));

        Vec3 helper = Math.abs(normal.y) < 0.9 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
        Vec3 tangent = normal.cross(helper).normalize();
        Vec3 bitangent = normal.cross(tangent).normalize();

        double goldenAngle = Math.PI * (3.0 - Math.sqrt(5.0));

        for (int i = 0; i < SATELLITE_COUNT; i++) {
            double t = (i + 0.5) / SATELLITE_COUNT;
            double cosTheta = 0.25 + 0.70 * t;
            double sinTheta = Math.sqrt(Math.max(0.0, 1.0 - cosTheta * cosTheta));
            double phi = i * goldenAngle + (this.random.nextDouble() - 0.5) * 0.25;

            Vec3 dir = normal.scale(cosTheta)
                    .add(tangent.scale(Math.cos(phi) * sinTheta))
                    .add(bitangent.scale(Math.sin(phi) * sinTheta))
                    .normalize();

            WreckingBallSatelliteEntity satellite = new WreckingBallSatelliteEntity(
                    this.level(),
                    shooter,
                    this,
                    this.getSatelliteColor()
            );

            double speed = 0.55 + this.random.nextDouble() * 0.15;
            satellite.setPos(spawnOrigin.x, spawnOrigin.y, spawnOrigin.z);
            satellite.shoot(dir.x, dir.y, dir.z, (float) speed, 1.5F);
            this.level().addFreshEntity(satellite);
        }
    }

    // for mob throw start

    @Nullable
    private LivingEntity findApproachingTarget() {
        Entity owner = this.getOwner();
        AABB scanBox = this.getBoundingBox().inflate(PROXIMITY_TRIGGER_RANGE);

        List<LivingEntity> candidates = this.level().getEntitiesOfClass(
                LivingEntity.class,
                scanBox,
                entity -> entity.isAlive()
                        && !entity.isSpectator()
                        && (owner == null || !entity.getUUID().equals(owner.getUUID()))
                        && this.canHitEntity(entity)
                        && this.hasLineOfSightTo(entity)
        );

        return candidates.stream()
                .min(Comparator.comparingDouble(this::distanceToSqr))
                .orElse(null);
    }

    private boolean hasLineOfSightTo(Entity target) {
        Vec3 start = this.getEyePosition();
        Vec3 end = target.getEyePosition();
        return this.level().clip(new ClipContext(
                start,
                end,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                this
        )).getType() == HitResult.Type.MISS;
    }

    private void fireShotgunAtTarget(Entity target) {
        if (!(this.getOwner() instanceof LivingEntity shooter) || this.satellitesLaunched) {
            return;
        }

        int count = Math.max(1, this.getAttachedSatellites());
        this.satellitesLaunched = true;
        this.setAttachedSatellites(0);

        Vec3 targetCenter = target.getBoundingBox().getCenter();
        Vec3 aimDir = targetCenter.subtract(this.position());
        if (aimDir.lengthSqr() < 1.0E-5D) {
            Vec3 vel = this.getDeltaMovement();
            aimDir = vel.lengthSqr() > 1.0E-5D
                    ? vel.normalize()
                    : Vec3.directionFromRotation(this.getXRot(), this.getYRot()).normalize();
        } else {
            aimDir = aimDir.normalize();
        }

        Vec3 spawnOrigin = this.position().add(aimDir.scale(0.25D));

        for (int i = 0; i < count; i++) {
            WreckingBallSatelliteEntity satellite = new WreckingBallSatelliteEntity(
                    this.level(),
                    shooter,
                    this,
                    this.getSatelliteColor()
            );

            float speed = 1.35F + (this.random.nextFloat() * 0.25F);
            satellite.setPos(spawnOrigin.x, spawnOrigin.y, spawnOrigin.z);
            satellite.shoot(aimDir.x, aimDir.y, aimDir.z, speed, 6.5F);
            this.level().addFreshEntity(satellite);
        }

        this.playSound(ModSounds.HARPOON_CRIT_EVENT, 1.15F, 1.25F);
        if (this.level() instanceof ServerLevel) {
            sendParticlesIfPossible(this, this.level(), ParticleTypes.CRIT,
                    spawnOrigin.x, spawnOrigin.y, spawnOrigin.z,
                    14, 0.15D, 0.15D, 0.15D, 0.25D);
        }

        this.setDealtDamage(true);
    }

    // for mob throw end

    // for machine gun start

    private void fireMachineGunShot() {
        if (!(this.getOwner() instanceof LivingEntity shooter) || this.satellitesLaunched) {
            return;
        }

        int remaining = this.getAttachedSatellites();
        if (remaining <= 0) {
            this.satellitesLaunched = true;
            this.setDealtDamage(true);
            return;
        }

        Vec3 aimDir = shooter.getLookAngle().normalize();
        Vec3 spawnOrigin = this.position().add(aimDir.scale(0.25D));

        WreckingBallSatelliteEntity satellite = new WreckingBallSatelliteEntity(
                this.level(),
                shooter,
                this,
                this.getSatelliteColor()
        );

        satellite.setPos(spawnOrigin.x, spawnOrigin.y, spawnOrigin.z);
        satellite.shoot(aimDir.x, aimDir.y, aimDir.z, 1.55F, 0.0F);
        this.level().addFreshEntity(satellite);

        int nextRemaining = remaining - 1;
        this.setAttachedSatellites(nextRemaining);

        this.playSound(ModSounds.HARPOON_CRIT_EVENT, 0.85F, 1.45F);
        if (this.level() instanceof ServerLevel) {
            sendParticlesIfPossible(this, this.level(), ParticleTypes.CRIT,
                    spawnOrigin.x, spawnOrigin.y, spawnOrigin.z,
                    4, 0.08D, 0.08D, 0.08D, 0.15D);
        }

        if (nextRemaining <= 0) {
            this.satellitesLaunched = true;
            this.setDealtDamage(true);
        }
    }

    // for machine gun end

    @Override
    protected boolean canHitEntity(Entity target) {
        if (target instanceof WreckingBallSatelliteEntity) {
            return false;
        }
        return super.canHitEntity(target);
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);

        if (!this.level().isClientSide && isMobThrow() && !this.satellitesLaunched && hitResult.getEntity() != null) {
            fireShotgunAtTarget(hitResult.getEntity());
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);

        if (isSurfaceThrow() && !this.level().isClientSide && !this.satellitesLaunched) {
            this.releaseSatellites(result);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("SatellitesLaunched", this.satellitesLaunched);
        tag.putInt("AttachedSatellites", this.getAttachedSatellites());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.satellitesLaunched = tag.getBoolean("SatellitesLaunched");
        if (tag.contains("AttachedSatellites")) {
            this.setAttachedSatellites(tag.getInt("AttachedSatellites"));
        }
    }

    public int getSatelliteColor() {
        return this.entityData.get(DATA_SATELLITE_COLOR);
    }

    public void setSatelliteColor(int color) {
        this.entityData.set(DATA_SATELLITE_COLOR, color);
    }

    @Override
    protected byte getFlightThrowType() {
        return SpinGeneralPowers.THROW_STRAIGHT;
    }
}