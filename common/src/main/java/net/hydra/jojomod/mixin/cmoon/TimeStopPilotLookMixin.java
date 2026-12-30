package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.client.WhitesnakeControlClient;
import net.hydra.jojomod.client.cmoon.TimeStopView;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// pilot look also goes through the frozen time stop view
@Mixin(value = WhitesnakeControlClient.class, remap = false)
public abstract class TimeStopPilotLookMixin {
    @Inject(method = "turnCamera", at = @At("HEAD"), cancellable = true, remap = false)
    private static void cmoon$frozenPilotLook(Entity stand, double dx, double dy, CallbackInfo ci) {
        if (TimeStopView.turn(stand, dx, dy)) ci.cancel();
    }
}
