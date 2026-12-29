package net.hydra.jojomod.mixin.heaven;

import net.hydra.jojomod.client.hud.HeavenFusionHud;
import net.hydra.jojomod.client.hud.HeavenFusionLyrics;
import net.hydra.jojomod.event.powers.heaven.HeavenCutsceneState;
import net.hydra.jojomod.event.powers.heaven.HeavenFusionTiming;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class HeavenFusionRendererMixin {
    @Unique
    private static final float ROUNDABOUT$FUSION_FADE_TICKS = 6;
    @Unique
    private final HeavenFusionLyrics roundabout$fusionLyrics = new HeavenFusionLyrics();
    @Unique
    private LocalPlayer roundabout$fusionViewer;
    @Unique
    private long roundabout$fadeOutAt = -1;
    @Unique
    private float roundabout$lastFusionShade;

    @Redirect(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;render(Lnet/minecraft/client/gui/GuiGraphics;F)V"))
    private void roundabout$fadeFusionHud(Gui gui, GuiGraphics graphics, float partial) {
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null || !HeavenPlan.isFusing(player)) {
            gui.render(graphics, partial);
            return;
        }
        float age = HeavenFusionTiming.age(player) + partial;
        boolean drewHud = HeavenFusionHud.drawDuringFusion(age, () -> gui.render(graphics, partial));
        if (minecraft.options.hideGui || age >= HeavenFusionTiming.blackoutTick(player)) {
            return;
        }
        if (!drewHud) {
            var hotbar = (HeavenFusionHotbarAccessor) gui;
            hotbar.roundabout$setHotbarWidth(graphics.guiWidth());
            hotbar.roundabout$setHotbarHeight(graphics.guiHeight());
            hotbar.roundabout$renderFusionHotbar(partial, graphics);
        }
        HeavenFusionHud.renderProgress(graphics, (HeavenCutsceneState) player, age);
    }

    @Redirect(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/toasts/ToastComponent;render(Lnet/minecraft/client/gui/GuiGraphics;)V"))
    private void roundabout$fadeFusionToasts(ToastComponent toasts, GuiGraphics graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null || !HeavenPlan.isFusing(player)) {
            toasts.render(graphics);
            return;
        }
        float age = HeavenFusionTiming.age(player) + minecraft.getFrameTime();
        HeavenFusionHud.drawDuringFusion(age, () -> toasts.render(graphics));
    }

    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;flush()V",
            ordinal = 0, shift = At.Shift.AFTER))
    private void roundabout$renderFusionOverlay(CallbackInfo ci) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (roundabout$fusionViewer != player) {
            roundabout$fusionViewer = player;
            roundabout$fusionLyrics.clearParticles();
            roundabout$fadeOutAt = -1;
            roundabout$lastFusionShade = 0;
        }
        if (player == null) {
            return;
        }
        float partial = minecraft.getFrameTime();
        boolean fusing = HeavenPlan.isFusing(player);
        if (!fusing) {
            roundabout$fusionLyrics.clearParticles();
        }
        float time = fusing ? HeavenFusionTiming.age(player) + partial : 0;
        float shade = roundabout$fusionShade(player, fusing, time, partial);
        if (fusing || shade > 0) {
            roundabout$drawFusionOverlay(minecraft, player, fusing, time, shade);
        }
    }

    @Unique
    private float roundabout$fusionShade(LocalPlayer player, boolean fusing, float time, float partial) {
        if (fusing) {
            roundabout$fadeOutAt = -1;
            roundabout$lastFusionShade = roundabout$easeFusionFade(time - HeavenFusionTiming.blackoutTick(player));
            return roundabout$lastFusionShade;
        }
        if (roundabout$lastFusionShade > 0) {
            long tick = player.level().getGameTime();
            if (roundabout$fadeOutAt < 0) {
                roundabout$fadeOutAt = tick;
            }
            float shade = roundabout$lastFusionShade * (1 - roundabout$easeFusionFade(tick - roundabout$fadeOutAt + partial));
            if (shade <= 0) {
                roundabout$lastFusionShade = 0;
            }
            return shade;
        }
        return 0;
    }

    @Unique
    private void roundabout$drawFusionOverlay(Minecraft minecraft, LocalPlayer player, boolean fusing, float time,
            float shade) {
        var window = minecraft.getWindow();
        HeavenFusionHud.drawOverlay(window.getWidth(), window.getHeight(), window.getGuiScale(), () -> {
            GuiGraphics overlay = new GuiGraphics(minecraft, minecraft.renderBuffers().bufferSource());
            int alpha = Math.round(shade * 255);
            if (alpha > 0) {
                overlay.fill(RenderType.guiOverlay(), 0, 0, overlay.guiWidth(), overlay.guiHeight(), alpha << 24);
                overlay.flush();
            }
            if (fusing) {
                roundabout$fusionLyrics.render(overlay, minecraft.font, player, time,
                        minecraft.isPaused() || minecraft.screen instanceof PauseScreen);
            }
            overlay.flush();
        });
    }

    @Unique
    private static float roundabout$easeFusionFade(float elapsed) {
        float t = Mth.clamp(elapsed / ROUNDABOUT$FUSION_FADE_TICKS, 0, 1);
        return t * t * (3 - 2 * t);
    }
}
