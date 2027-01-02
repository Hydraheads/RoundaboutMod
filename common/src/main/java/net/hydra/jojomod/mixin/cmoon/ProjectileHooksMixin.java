package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Projectile.class)
public abstract class ProjectileHooksMixin {
    @Inject(method = "onHit", at = @At("HEAD"), cancellable = true)
    private void cmoon$impact(HitResult hit, CallbackInfo ci) {
        if (WorldHooks.impact(hit)) ci.cancel();
    }
}
