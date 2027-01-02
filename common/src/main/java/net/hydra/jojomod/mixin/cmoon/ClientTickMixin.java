package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.client.cmoon.*;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class ClientTickMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void cmoon$startTick(CallbackInfo ci) {
        LeapView.tick();
        PilotDashFeedback.tick();
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void cmoon$endTick(CallbackInfo ci) {
        ClientEvents.clientTick();
        BarrageVoiceFeedback.tick();
        FieldFeedback.tick();
        FieldPreparationFeedback.tick();
        LeapFeedback.tick();
        PlayerLaunchView.tick();
        FieldBoundary.tick();
    }

    @Inject(method = "clearLevel(Lnet/minecraft/client/gui/screens/Screen;)V", at = @At("HEAD"))
    private void cmoon$disconnect(CallbackInfo ci) {
        BarrageHitFeedback.clear();
    }
}
