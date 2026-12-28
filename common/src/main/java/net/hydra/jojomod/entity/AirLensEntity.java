package net.hydra.jojomod.entity;

import net.hydra.jojomod.access.NoHitboxRendering;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

public class AirLensEntity extends Entity implements NoHitboxRendering {
    private static final EntityDataAccessor<Float> DATA_RADIUS =
            SynchedEntityData.defineId(AirLensEntity.class, EntityDataSerializers.FLOAT);

    private int maxLifeTicks = 400;
    private static final int DEFAULT_GROW_TICKS = 15;
    private int growTicks = DEFAULT_GROW_TICKS;

    public AirLensEntity(EntityType<? extends AirLensEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public AirLensEntity(Level level, double x, double y, double z, float radius, int durationTicks) {
        this(ModEntities.AIR_LENS, level);
        this.setPos(x, y, z);
        this.setRadius(radius);
        this.maxLifeTicks = durationTicks;
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(DATA_RADIUS, 2.5F);
    }

    public void setRadius(float radius) {
        this.entityData.set(DATA_RADIUS, radius);
        this.refreshDimensions();
    }

    public float getRadius() {
        return this.entityData.get(DATA_RADIUS);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (DATA_RADIUS.equals(key)) {
            this.refreshDimensions();
        }
        super.onSyncedDataUpdated(key);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        float d = this.getRadius() * 2.0F;
        return EntityDimensions.scalable(d, d);
    }

    public float getEffectiveRadius(float partialTick) {
        if (this.growTicks <= 0) {
            return this.getRadius();
        }
        float progress = Mth.clamp((this.tickCount + partialTick) / (float) this.growTicks, 0.0F, 1.0F);
        float eased = 1.0F - (float) Math.pow(1.0F - progress, 3);
        return this.getRadius() * eased;
    }

    public float getCurrentRadius() {
        return getEffectiveRadius(0.0F);
    }

    @Override
    protected AABB makeBoundingBox() {
        float r = this.getCurrentRadius();
        return new AABB(
                this.getX() - r, this.getY() - r, this.getZ() - r,
                this.getX() + r, this.getY() + r, this.getZ() + r
        );
    }

    @Override
    public void tick() {
        super.tick();
        if (this.tickCount <= this.growTicks + 1) {
            this.refreshDimensions();
        }
        if (!this.level().isClientSide && this.tickCount >= this.maxLifeTicks) {
            this.discard();
        }
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean shouldRender(double x, double y, double z) {
        return true;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (tag.contains("Radius")) {
            this.setRadius(tag.getFloat("Radius"));
        }
        if (tag.contains("MaxLife")) {
            this.maxLifeTicks = tag.getInt("MaxLife");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putFloat("Radius", this.getRadius());
        tag.putInt("MaxLife", this.maxLifeTicks);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this);
    }

    @Override
    public boolean fireImmune() {
        return true;
    }
}