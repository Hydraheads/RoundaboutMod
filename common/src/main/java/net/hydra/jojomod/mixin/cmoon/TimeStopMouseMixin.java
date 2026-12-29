package net.hydra.jojomod.mixin.cmoon;

import com.mojang.blaze3d.Blaze3D;
import net.hydra.jojomod.client.cmoon.TimeStopView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.util.SmoothDouble;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// mouse look in time stop goes to TimeStopView, not the frozen player
@Mixin(value = MouseHandler.class, priority = 4000)
public abstract class TimeStopMouseMixin {
    @Shadow private double accumulatedDX;

    @Shadow private double accumulatedDY;

    @Shadow private double lastMouseEventTime;

    @Final @Shadow private SmoothDouble smoothTurnX;

    @Final @Shadow private SmoothDouble smoothTurnY;

    @Group(name = "cmoon_frozen_mouse", min = 1)
    @Inject(method = "turnPlayer()V", at = @At("HEAD"), cancellable = true, require = 0)
    private void cmoon$turnFrozenCamera(CallbackInfo ci) {
        var mc = Minecraft.getInstance();
        if (!TimeStopView.refresh()) return;
        ci.cancel();
        double now = Blaze3D.getTime();
        double elapsed = now - lastMouseEventTime;
        lastMouseEventTime = now;
        double dx = accumulatedDX, dy = accumulatedDY;
        accumulatedDX = accumulatedDY = 0;
        if (!mc.mouseHandler.isMouseGrabbed() || !mc.isWindowActive() || mc.screen != null) return;
        double sensitivity = mc.options.sensitivity().get() * .6 + .2;
        double cube = sensitivity * sensitivity * sensitivity;
        double scale = cube * 8;
        if (mc.options.smoothCamera) {
            dx = smoothTurnX.getNewDeltaValue(dx * scale, elapsed * scale);
            dy = smoothTurnY.getNewDeltaValue(dy * scale, elapsed * scale);
        } else {
            smoothTurnX.reset();
            smoothTurnY.reset();
            double multiplier = mc.options.getCameraType().isFirstPerson() && mc.player.isScoping() ? cube : scale;
            dx *= multiplier;
            dy *= multiplier;
        }
        if (mc.options.invertYMouse().get()) dy = -dy;
        TimeStopView.turn(mc.player, dx, dy);
    }
}
