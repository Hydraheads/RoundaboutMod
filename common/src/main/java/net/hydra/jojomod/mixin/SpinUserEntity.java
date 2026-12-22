package net.hydra.jojomod.mixin;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.SpinData;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.SpinUser;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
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

    @Unique
    private static final EntityDataAccessor<Boolean> ROUNDABOUT$NERVE_STRIKE = SynchedEntityData.defineId(
            LivingEntity.class,
            EntityDataSerializers.BOOLEAN
    );

    @Unique
    private int rdbt$nerveStrikeTicks = 0;

    @Unique
    private int rdbt$nerveStrikeCooldownTicks = 0;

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
        if (!this.entityData.hasItem(ROUNDABOUT$NERVE_STRIKE)) {
            this.entityData.define(ROUNDABOUT$NERVE_STRIKE, false);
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
        if (!this.level().isClientSide()) {
            if (!hasSpin) {
                PowerTypes.fixPowers(rdbt$this());
                if (rdbt$this() instanceof Player player) {
                    ((IPlayerEntity) player).rdbt$setSpinData(new SpinData(this.level()));
                    S2CPacketUtil.beamSpinData(player);
                }
            } else if (rdbt$this() instanceof Player player) {
                SpinData sdata = ((IPlayerEntity) player).rdbt$getSpinData();
                if (sdata.spinLearningStage < 0) {
                    sdata.spinLearningStage = 0;
                }
                S2CPacketUtil.beamSpinData(player);
            }
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void roundabout$tickNerveStrike(CallbackInfo ci) {
        LivingEntity self = rdbt$this();

        if (!this.level().isClientSide()) {
            if (this.rdbt$nerveStrikeCooldownTicks > 0) {
                this.rdbt$nerveStrikeCooldownTicks--;
            }
            if (!self.isAlive()) {
                if (this.rdbt$nerveStrikeTicks > 0) {
                    this.rdbt$nerveStrikeTicks = 0;
                    if (this.entityData.hasItem(ROUNDABOUT$NERVE_STRIKE)) {
                        this.entityData.set(ROUNDABOUT$NERVE_STRIKE, false);
                    }
                }
                return;
            }
        }

        boolean active = this.level().isClientSide()
                ? this.roundabout$isNerveStruck()
                : this.rdbt$nerveStrikeTicks > 0;

        if (!active) {
            return;
        }

        self.setSprinting(false);
        Vec3 vel = self.getDeltaMovement();
        self.setDeltaMovement(0.0D, Math.min(vel.y, 0.0D), 0.0D);
        self.xxa = 0.0F;
        self.zza = 0.0F;
        self.hasImpulse = true;

        if (!this.level().isClientSide()) {
            self.hurtMarked = true;
            if (self instanceof Mob mob) {
                mob.getNavigation().stop();
            }
            SpinGeneralPowers.deflectProjectilesAround(self);

            if (this.rdbt$nerveStrikeTicks % 2 == 0) {
                MainUtil.sendParticlesIfPossible(self, self.level(),
                        new DustParticleOptions(SpinGeneralPowers.SPIN_PARTICLE_COLOR, 1.0F),
                        self.getX(), self.getY() + self.getBbHeight() * 0.55D, self.getZ(),
                        3, self.getBbWidth() * 0.45D, 0.3D, self.getBbWidth() * 0.45D, 0.02D);
            }

            this.rdbt$nerveStrikeTicks--;
            if (this.rdbt$nerveStrikeTicks <= 0 && this.entityData.hasItem(ROUNDABOUT$NERVE_STRIKE)) {
                this.entityData.set(ROUNDABOUT$NERVE_STRIKE, false);
            }
        }
    }

    @Unique
    @Override
    public int roundabout$getNerveStrikeTicks() {
        return this.rdbt$nerveStrikeTicks;
    }

    @Unique
    @Override
    public void roundabout$setNerveStrikeTicks(int ticks) {
        this.rdbt$nerveStrikeTicks = Math.max(0, ticks);
        if (!this.level().isClientSide() && this.entityData.hasItem(ROUNDABOUT$NERVE_STRIKE)) {
            this.entityData.set(ROUNDABOUT$NERVE_STRIKE, this.rdbt$nerveStrikeTicks > 0);
        }
    }

    @Unique
    @Override
    public int roundabout$getNerveStrikeCooldownTicks() {
        return this.rdbt$nerveStrikeCooldownTicks;
    }

    @Unique
    @Override
    public void roundabout$setNerveStrikeCooldownTicks(int ticks) {
        this.rdbt$nerveStrikeCooldownTicks = Math.max(0, ticks);
    }

    @Unique
    @Override
    public boolean roundabout$isNerveStruck() {
        if (this.entityData.hasItem(ROUNDABOUT$NERVE_STRIKE)) {
            return this.entityData.get(ROUNDABOUT$NERVE_STRIKE);
        }
        return false;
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