package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersStickyFingers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/** Projectile used by Sticky Fingers' launched zipper fist. */
public class StickyFingersFistEntity extends ThrowableItemProjectile {
    private static final double MAX_FLIGHT_DISTANCE = 15.0D;
    private static final EntityDataAccessor<Float> FLIGHT_DISTANCE = SynchedEntityData.defineId(
            StickyFingersFistEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> LATCHED = SynchedEntityData.defineId(
            StickyFingersFistEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> PULL_MODE = SynchedEntityData.defineId(
            StickyFingersFistEntity.class, EntityDataSerializers.BOOLEAN);
    private int latchedTicks;
    private Vec3 launchOrigin;

    public void setLaunchOrigin(Vec3 launchOrigin) {
        this.launchOrigin = launchOrigin;
        this.entityData.set(FLIGHT_DISTANCE, 0.0F);
    }

    public float getFlightDistance() {
        return this.entityData.get(FLIGHT_DISTANCE);
    }

    public StickyFingersFistEntity(EntityType<? extends StickyFingersFistEntity> type, Level level) {
        super(type, level);
    }

    public StickyFingersFistEntity(LivingEntity owner, Level level) {
        super(ModEntities.STICKY_FINGERS_FIST, owner, level);
        this.setItem(Items.IRON_NUGGET.getDefaultInstance());
    }

    @Override
    protected Item getDefaultItem() {
        return Items.IRON_NUGGET;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(FLIGHT_DISTANCE, 0.0F);
        this.entityData.define(LATCHED, false);
        this.entityData.define(PULL_MODE, false);
    }

    public boolean isLatched() {
        return this.entityData.get(LATCHED);
    }

    public void setPullMode(boolean pullMode) {
        this.entityData.set(PULL_MODE, pullMode);
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }

    @Override
    public void tick() {
        if (isLatched()) {
            if (++latchedTicks > 80) {
                this.discard();
                return;
            }
            this.setDeltaMovement(Vec3.ZERO);
            this.setNoGravity(true);
            return;
        }
        if (this.tickCount > 60) {
            this.discard();
            return;
        }
        super.tick();
        if (!this.isRemoved()) {
            if (this.launchOrigin == null) this.launchOrigin = this.position();
            double distance = this.position().distanceTo(this.launchOrigin);
            if (!this.level().isClientSide()) {
                this.entityData.set(FLIGHT_DISTANCE, (float) Math.min(MAX_FLIGHT_DISTANCE, distance));
            }
            if (distance >= MAX_FLIGHT_DISTANCE) {
                this.discard();
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        if (this.level().isClientSide) return;

        Entity target = hit.getEntity();
        Entity owner = this.getOwner();
        if (target instanceof LivingEntity living && target != owner && !(target instanceof StandEntity)
                && owner instanceof LivingEntity attacker) {
            float baseDamage = living instanceof Player ? 2.0F : 7.0F;
            boolean damaged = living.hurt(this.damageSources().thrown(this, attacker),
                    PowersStickyFingers.applyZipModeDamage(attacker, baseDamage));
            if (damaged) {
                if (attacker instanceof StandUser standUser
                        && standUser.roundabout$getStandPowers() instanceof PowersStickyFingers powers) {
                    powers.addFistTag(living);
                    powers.applyConfiguredAttackDismemberment(living);
                }
                Vec3 impulse;
                if (this.entityData.get(PULL_MODE)) {
                    impulse = attacker.position().subtract(living.position()).normalize().scale(0.90D);
                    living.push(impulse.x, Math.max(0.22D, impulse.y), impulse.z);
                } else {
                    impulse = living.position().subtract(attacker.position()).normalize().scale(0.65D);
                    living.push(impulse.x, 0.18D, impulse.z);
                }
                living.hurtMarked = true;
            }
        }
        this.discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult hit) {
        this.entityData.set(LATCHED, true);
        this.setPos(hit.getLocation().x, hit.getLocation().y, hit.getLocation().z);
        this.setDeltaMovement(Vec3.ZERO);
        this.setNoGravity(true);
        if (this.getOwner() instanceof LivingEntity owner && owner instanceof StandUser standUser
                && standUser.roundabout$getStandPowers() instanceof PowersStickyFingers powers) {
            powers.setLatchedFist(this);
        }
        if (this.level().isClientSide) return;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Latched", isLatched());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(LATCHED, tag.getBoolean("Latched"));
    }
}
