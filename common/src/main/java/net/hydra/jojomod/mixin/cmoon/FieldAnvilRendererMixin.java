package net.hydra.jojomod.mixin.cmoon;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.util.gravity.cmoon.FieldAnvilState;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.FallingBlockRenderer;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.AnvilBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// rotates anvils around their center to match the field direction
@Mixin(FallingBlockRenderer.class)
public abstract class FieldAnvilRendererMixin {
    @Inject(
            method = "render(Lnet/minecraft/world/entity/item/FallingBlockEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(DDD)V", shift = At.Shift.BEFORE))
    private void cmoon$rotateAnvil(FallingBlockEntity block, float yaw, float partialTick,
            PoseStack pose, MultiBufferSource buffers, int light, CallbackInfo ci) {
                if (!(block.getBlockState().getBlock() instanceof AnvilBlock)) return;
                pose.translate(0, 0.5, 0);
                pose.mulPose(((FieldAnvilState) block).cmoon$fieldRotation(partialTick));
                pose.translate(0, -0.5, 0);
            }
}
