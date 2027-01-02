package net.hydra.jojomod.mixin.cmoon;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.cmoon.BarrageHitFeedback;
import net.hydra.jojomod.client.cmoon.FieldBoundary;
import net.hydra.jojomod.client.cmoon.FieldFeedback;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class FieldRenderMixin {
    @Inject(method = "renderLevel", at = @At("HEAD"))
    private void cmoon$startFrame(PoseStack pose, float partialTick, long finishTime, boolean outline,
            Camera camera, GameRenderer renderer, LightTexture light, Matrix4f projection, CallbackInfo ci) {
        FieldFeedback.frame(partialTick);
        FieldBoundary.capture(pose.last().pose(), projection);
    }

    @Inject(method = "renderLevel", at = @At("TAIL"))
    private void cmoon$endFrame(PoseStack pose, float partialTick, long finishTime, boolean outline,
            Camera camera, GameRenderer renderer, LightTexture light, Matrix4f projection, CallbackInfo ci) {
        FieldBoundary.render(camera, partialTick, projection);
        BarrageHitFeedback.frame();
    }
}
