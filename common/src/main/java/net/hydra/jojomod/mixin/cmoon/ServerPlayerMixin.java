package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
    @Inject(method = "die", at = @At("TAIL"))
    private void cmoon$death(DamageSource source, CallbackInfo ci) {
        WorldHooks.death((ServerPlayer) (Object) this);
    }

    @Inject(method = "triggerDimensionChangeTriggers", at = @At("TAIL"))
    private void cmoon$dimension(ServerLevel previous, CallbackInfo ci) {
        ServerPlayer player = (ServerPlayer) (Object) this;
        if (player.level() != previous) WorldHooks.dimension(player);
    }
}
