package net.hydra.jojomod.mixin.heaven;

import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class HeavenFusionMouseMixin {
    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void roundabout$lockFusionScroll(CallbackInfo ci) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen == null && minecraft.player != null && HeavenPlan.locksInput(minecraft.player)) {
            ci.cancel();
        }
    }
}
