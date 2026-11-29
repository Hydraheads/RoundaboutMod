package net.hydra.jojomod.mixin;

import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.SpinUser;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LivingEntity.class, priority = 104)
public abstract class SpinUserEntity extends Entity implements SpinUser {

    @Unique
    private static final EntityDataAccessor<Boolean> ROUNDABOUT$HAS_SPIN = SynchedEntityData.defineId(
            LivingEntity.class,
            EntityDataSerializers.BOOLEAN
    );

    public SpinUserEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Unique
    private LivingEntity rdbt$this() {
        return (LivingEntity) (Object) this;
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void roundabout$defineSpinData(CallbackInfo ci) {
        if (!this.entityData.hasItem(ROUNDABOUT$HAS_SPIN)) {
            this.entityData.define(ROUNDABOUT$HAS_SPIN, false);
        }
    }

    @Unique
    @Override
    public boolean roundabout$hasSpin() {
        if (this.entityData.hasItem(ROUNDABOUT$HAS_SPIN)) {
            return this.entityData.get(ROUNDABOUT$HAS_SPIN);
        }
        return false;
    }

    @Unique
    @Override
    public void roundabout$setHasSpin(boolean hasSpin) {
        if (this.entityData.hasItem(ROUNDABOUT$HAS_SPIN)) {
            this.entityData.set(ROUNDABOUT$HAS_SPIN, hasSpin);
        }
        if (!hasSpin && !this.level().isClientSide()) {
            PowerTypes.fixPowers(rdbt$this());
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void roundabout$saveSpinData(CompoundTag tag, CallbackInfo ci) {
        tag.putBoolean("roundabout.HasSpin", this.roundabout$hasSpin());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void roundabout$loadSpinData(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("roundabout.HasSpin")) {
            this.roundabout$setHasSpin(tag.getBoolean("roundabout.HasSpin"));
        }
    }
}