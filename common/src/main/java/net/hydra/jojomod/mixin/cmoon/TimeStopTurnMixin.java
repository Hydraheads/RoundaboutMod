package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.client.cmoon.TimeStopView;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// entity turning is redirected while the frozen view is active
@Mixin(value = Entity.class, priority = 3000)
public abstract class TimeStopTurnMixin {
    @Group(name = "cmoon_frozen_turn", min = 1)
    @Inject(method = "turn(DD)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void cmoon$localLook(double dx, double dy, CallbackInfo ci) {
        if (TimeStopView.turn((Entity) (Object) this, dx, dy)) ci.cancel();
    }
}
