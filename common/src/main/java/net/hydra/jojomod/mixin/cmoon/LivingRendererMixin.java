package net.hydra.jojomod.mixin.cmoon;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.cmoon.ClientEvents;
import net.hydra.jojomod.client.models.cmoon.layers.InversionEchoLayer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// adds the inversion echo layer and distortion to every living renderer
@Mixin(LivingEntityRenderer.class)
public abstract class LivingRendererMixin<T extends LivingEntity, M extends EntityModel<T>> {
    @Shadow
    protected abstract boolean addLayer(RenderLayer<T, M> layer);

    @Inject(method = "<init>", at = @At("RETURN"))
    @SuppressWarnings("unchecked")
    private void cmoon$echo(EntityRendererProvider.Context context, M model, float shadow, CallbackInfo ci) {
        addLayer(new InversionEchoLayer<>((LivingEntityRenderer<T, M>) (Object) this));
    }

    @Inject(method =
            "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", ordinal = 0,
            shift = At.Shift.AFTER))
    private void cmoon$distortion(T entity, float yaw, float partial, PoseStack pose, MultiBufferSource buffers,
            int light, CallbackInfo ci) {
        ClientEvents.beforeLiving(entity, pose, partial);
    }
}
