package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.server.level.ServerLevel$EntityCallbacks")
public abstract class EntityTrackingMixin {
    @Inject(method = "onTrackingStart(Lnet/minecraft/world/entity/Entity;)V", at = @At("TAIL"))
    private void cmoon$join(Entity entity, CallbackInfo ci) {
        WorldHooks.join(entity);
    }

    @Inject(method = "onTrackingEnd(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"))
    private void cmoon$leave(Entity entity, CallbackInfo ci) {
        WorldHooks.restoreGravity(entity);
    }
}
