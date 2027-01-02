package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(value = LivingEntity.class, priority = 500)
public abstract class LivingHooksMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void cmoon$tick(CallbackInfo ci) {
        WorldHooks.tick((LivingEntity) (Object) this);
    }

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void cmoon$hurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        var self = (LivingEntity) (Object) this;
        if (self.level().isClientSide) return;
        if (WorldHooks.attacked(self, source) || WorldHooks.markTarget(self, source)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "die", at = @At("TAIL"))
    private void cmoon$death(DamageSource source, CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (!self.level().isClientSide && !(self instanceof ServerPlayer)) WorldHooks.death(self);
    }

    @Inject(method = "knockback", at = @At("HEAD"), cancellable = true)
    private void cmoon$knockback(double strength, double x, double z, CallbackInfo ci) {
        if (WorldHooks.knockback((LivingEntity) (Object) this)) ci.cancel();
    }

    @ModifyVariable(method = "causeFallDamage", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float cmoon$fall(float multiplier) {
        return WorldHooks.preventFallDamage((LivingEntity) (Object) this) ? 0 : multiplier;
    }

    @Inject(method = "startUsingItem", at = @At("HEAD"), cancellable = true)
    private void cmoon$use(InteractionHand hand, CallbackInfo ci) {
        var self = (LivingEntity) (Object) this;
        if (WorldHooks.startItem(self, self.getItemInHand(hand))) ci.cancel();
    }

    @Inject(method = "onEffectRemoved", at = @At("TAIL"))
    private void cmoon$removed(MobEffectInstance effect, CallbackInfo ci) {
        WorldHooks.removed((LivingEntity) (Object) this, effect);
    }
}
