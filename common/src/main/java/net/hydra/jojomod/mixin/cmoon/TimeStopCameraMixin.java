package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.client.cmoon.TimeStopView;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

// frozen time stop view keeps its own camera yaw and pitch
@Mixin(value = Camera.class, priority = 500)
public abstract class TimeStopCameraMixin {
    @Group(name = "cmoon_frozen_yaw", min = 1)
    @ModifyVariable(method = "setRotation(FF)V", at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
    private float cmoon$localYaw(float original) {
        return TimeStopView.yaw(TimeStopView.cameraEntity((Camera) (Object) this), original);
    }

    @Group(name = "cmoon_frozen_pitch", min = 1)
    @ModifyVariable(method = "setRotation(FF)V", at = @At("HEAD"), argsOnly = true, ordinal = 1, require = 0)
    private float cmoon$localPitch(float original) {
        return TimeStopView.pitch(TimeStopView.cameraEntity((Camera) (Object) this), original);
    }
}
