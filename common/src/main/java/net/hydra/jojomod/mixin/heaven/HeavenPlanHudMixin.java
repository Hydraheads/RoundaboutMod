package net.hydra.jojomod.mixin.heaven;

import net.hydra.jojomod.client.hud.HeavenFusionHud;
import net.hydra.jojomod.client.hud.HeavenPlanHud;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.entity.PlayerRideableJumping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, priority = 1100)
public abstract class HeavenPlanHudMixin {
    @Shadow
    private int tickCount;
    @Shadow
    public abstract void setOverlayMessage(Component message, boolean animateColor);
    @Unique
    private final HeavenPlanHud roundabout$heavenPlanHud = new HeavenPlanHud();
    @Inject(method = "setOverlayMessage", at = @At("HEAD"), cancellable = true)
    private void roundabout$heavenPlanMessage(Component message, boolean animateColor, CallbackInfo ci) {
        var player = Minecraft.getInstance().player;
        if (message.getContents() instanceof TranslatableContents text && text.getKey().equals("mount.onboard")
                && player != null && player.getVehicle() instanceof InvertedBlock) {
            ci.cancel();
            return;
        }
        if (roundabout$heavenPlanHud.receive(message, tickCount)) {
            ci.cancel();
        }
    }

    @Inject(method = "tick()V", at = @At("TAIL"))
    private void roundabout$tickHeavenPlanHud(CallbackInfo ci) {
        Component hint = roundabout$heavenPlanHud.tick(Minecraft.getInstance().player, tickCount);
        if (hint != null) {
            setOverlayMessage(hint, false);
        }
    }

    @Inject(method = "renderExperienceBar", at = @At("HEAD"), cancellable = true)
    private void roundabout$reserveFusionExperienceBar(GuiGraphics graphics, int x, CallbackInfo ci) {
        if (HeavenFusionHud.isFading()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderJumpMeter", at = @At("HEAD"), cancellable = true)
    private void roundabout$reserveFusionJumpBar(PlayerRideableJumping mount, GuiGraphics graphics, int x,
            CallbackInfo ci) {
        if (HeavenFusionHud.isFading()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderHotbar", at = @At("TAIL"))
    private void roundabout$renderHeavenPlanHud(float partialTick, GuiGraphics graphics, CallbackInfo ci) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || !HeavenPlan.isFusing(minecraft.player) || HeavenFusionHud.isFading()) {
            roundabout$heavenPlanHud.render(graphics, minecraft, tickCount, partialTick);
        }
    }
}
