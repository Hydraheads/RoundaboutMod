package net.hydra.jojomod.mixin.fabric.cmoon;

import net.hydra.jojomod.event.cmoon.FabricEvents;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Fabric version of the Forge projectile impact event
@Mixin(Projectile.class)
public abstract class ProjectileHooksMixin {
    @Inject(method = "onHit", at = @At("HEAD"), cancellable = true)
    private void cmoon$impact(HitResult hit, CallbackInfo ci) {
        if (FabricEvents.HOOKS.impact(hit)) ci.cancel();
    }
}
