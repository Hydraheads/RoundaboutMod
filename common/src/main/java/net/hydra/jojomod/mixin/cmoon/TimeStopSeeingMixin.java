package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.cmoon.TimeStopView;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// lets C-Moon see in time stop and keeps frozen bodies still
@Mixin(value = ClientUtil.class, remap = false)
public class TimeStopSeeingMixin {
    @Inject(method = "hasATimeStopSeeingStand", at = @At("HEAD"),
            cancellable = true, remap = false)
    private static void cmoon$canSee(CallbackInfoReturnable<Boolean> cir) {
        if (TimeStopView.hasStand()) cir.setReturnValue(true);
    }

    @Inject(method = "synchToCamera", at = @At("HEAD"), cancellable = true, remap = false)
    private static void cmoon$keepBodyFrozen(Entity entity, CallbackInfo ci) {
        if (TimeStopView.frozenTarget(entity)) ci.cancel();
    }
}
