package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.item.WreckingBallItem;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class WreckingBallEntity extends SteelBallEntity {
    public static final int SATELLITE_COUNT = 12;

    private static final EntityDataAccessor<Integer> DATA_SATELLITE_COLOR =
            SynchedEntityData.defineId(WreckingBallEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ATTACHED_SATELLITES =
            SynchedEntityData.defineId(WreckingBallEntity.class, EntityDataSerializers.INT);

    private boolean satellitesLaunched = false;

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

    public int getAttachedSatellites() {
        return this.entityData.get(DATA_ATTACHED_SATELLITES);
    }

    public void setAttachedSatellites(int count) {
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

    protected void releaseSatellites(BlockHitResult result) {
        if (!(this.getOwner() instanceof LivingEntity shooter)) {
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

    @Override
    protected boolean canHitEntity(Entity target) {
        if (target instanceof WreckingBallSatelliteEntity) {
            return false;
        }
        return super.canHitEntity(target);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);

        if (!this.level().isClientSide && !this.satellitesLaunched) {
            this.releaseSatellites(result);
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