package net.hydra.jojomod.mixin.jumpin_jack_flash;

import net.hydra.jojomod.event.powers.jumpingJackFlash.AirPressureSystem;
import net.hydra.jojomod.event.powers.jumpingJackFlash.SpreadContactSystem;
import net.hydra.jojomod.event.powers.jumpingJackFlash.ZeroGravityAccess;
import net.hydra.jojomod.event.powers.jumpingJackFlash.ZeroGravityState;
import net.hydra.jojomod.event.powers.jumpingJackFlash.ZeroGravitySystem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin implements ZeroGravityAccess {

    @Unique
    private static final EntityDataAccessor<Float> JJF_FIELD_VISUAL =
            SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.FLOAT);

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void jjf$defineFieldVisual(CallbackInfo ci) {
        ((LivingEntity) (Object) this).getEntityData().define(JJF_FIELD_VISUAL, 0.0F);
    }

    @Override
    public float jjf$getFieldVisual() {
        return ((LivingEntity) (Object) this).getEntityData().get(JJF_FIELD_VISUAL);
    }

    @Unique
    private final ZeroGravityState jjf$zeroGravityState =
            new ZeroGravityState();

    @Inject(
            method = "tick",
            at = @At("TAIL")
    )
    private void jjf$tickZeroGravity(
            CallbackInfo ci
    ) {
        LivingEntity entity =
                (LivingEntity) (Object) this;

        ZeroGravityState state =
                jjf$zeroGravityState;

        SpreadContactSystem.checkField(entity, state);
        ZeroGravitySystem.tickState(
                entity
        );

        ZeroGravitySystem.tickZeroGravity(
                entity
        );

        AirPressureSystem.tick(
                entity,
                state
        );

        SpreadContactSystem.tick(entity, state);
        if (!entity.level().isClientSide()) {
            if (!state.isFieldCenter()) {
                entity.getEntityData().set(JJF_FIELD_VISUAL, state.isZeroGravity() ? -1.0F : 0.0F);
            } else if (entity.tickCount % 5 == 0 || jjf$getFieldVisual() <= 0.0F) {
                entity.getEntityData().set(JJF_FIELD_VISUAL, state.getRadius());
            }
        }
    }

    @Override
    public ZeroGravityState jjf$getZeroGravityState() {
        return jjf$zeroGravityState;
    }

    @Inject(
            method = "knockback",
            at = @At("TAIL")
    )
    private void jjf$zeroGravityKnockback(
            double strength,
            double x,
            double z,
            CallbackInfo ci
    ) {
        LivingEntity entity =
                (LivingEntity) (Object) this;

        ZeroGravitySystem.amplifySpreadKnockback(
                entity
        );
    }

    @Inject(
            method = "swing(Lnet/minecraft/world/InteractionHand;Z)V",
            at = @At("HEAD")
    )
    private void jjf$zeroGravitySwingImpulse(
            InteractionHand hand,
            boolean updateSelf,
            CallbackInfo ci
    ) {
        if (hand != InteractionHand.MAIN_HAND) {
            return;
        }

        LivingEntity entity =
                (LivingEntity) (Object) this;

        if (entity instanceof net.minecraft.world.entity.player.Player player
                && !player.level().isClientSide()) {
            net.hydra.jojomod.event.powers.jumpingJackFlash.JJFFloatingBlocks.nudgeNearby(player);
        }

        ZeroGravitySystem.applySwingImpulse(
                entity
        );
    }

    @Inject(
            method = "addAdditionalSaveData",
            at = @At("TAIL")
    )
    private void jjf$saveZeroGravityState(
            CompoundTag tag,
            CallbackInfo ci
    ) {
        tag.putBoolean(
                "JJFZeroGravityActive",
                jjf$zeroGravityState
                        .isZeroGravity()
        );
    }

    @Inject(
            method = "readAdditionalSaveData",
            at = @At("TAIL")
    )
    private void jjf$loadZeroGravityState(
            CompoundTag tag,
            CallbackInfo ci
    ) {
        if (!tag.getBoolean(
                "JJFZeroGravityActive"
        )) {
            return;
        }

        LivingEntity entity =
                (LivingEntity) (Object) this;

        jjf$zeroGravityState
                .clearZeroGravity();

        jjf$zeroGravityState
                .setRestorationTicks(
                        0
                );

        entity.setNoGravity(
                false
        );

        entity.fallDistance =
                0.0F;

        entity.setDeltaMovement(
                Vec3.ZERO
        );

        entity.hasImpulse =
                true;
    }
}