package net.hydra.jojomod.mixin.fabric.cmoon;

import net.hydra.jojomod.util.cmoon.HeldItemLock;
import net.hydra.jojomod.event.cmoon.FabricEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.*;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

// Fabric version of the Forge living events C-Moon listens to
@Mixin(value = LivingEntity.class, priority = 500)
public abstract class LivingHooksMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void cmoon$tick(CallbackInfo ci) {
        FabricEvents.HOOKS.tick((LivingEntity) (Object) this);
    }

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void cmoon$hurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        var self = (LivingEntity) (Object) this;
        if (self.level().isClientSide) return;
        if (source.is(DamageTypes.PLAYER_ATTACK) && source.getDirectEntity() instanceof Player player
                && HeldItemLock.blocked(player, player.getMainHandItem()) || FabricEvents.HOOKS.attacked(self, source)
                || FabricEvents.HOOKS.markTarget(self, source)) cir.setReturnValue(false);
    }

    @Inject(method = "knockback", at = @At("HEAD"), cancellable = true)
    private void cmoon$knockback(double strength, double x, double z, CallbackInfo ci) {
        if (FabricEvents.HOOKS.knockback((LivingEntity) (Object) this)) ci.cancel();
    }

    @ModifyVariable(method = "causeFallDamage", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float cmoon$fall(float multiplier) {
        return FabricEvents.HOOKS.preventFallDamage((LivingEntity) (Object) this) ? 0 : multiplier;
    }

    @Inject(method = "startUsingItem", at = @At("HEAD"), cancellable = true)
    private void cmoon$use(InteractionHand hand, CallbackInfo ci) {
        var self = (LivingEntity) (Object) this;
        if (FabricEvents.HOOKS.startItem(self, self.getItemInHand(hand)) || (self instanceof Player player
                && HeldItemLock.blocked(player, player.getItemInHand(hand)))) ci.cancel();
    }

    @Inject(method = "onEffectRemoved", at = @At("TAIL"))
    private void cmoon$removed(MobEffectInstance effect, CallbackInfo ci) {
        FabricEvents.HOOKS.removed((LivingEntity) (Object) this, effect.getEffect(), effect);
    }
}
