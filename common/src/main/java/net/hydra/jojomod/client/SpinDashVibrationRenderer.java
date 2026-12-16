package net.hydra.jojomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.SpinDashVibrationEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class SpinDashVibrationRenderer extends EntityRenderer<SpinDashVibrationEntity> {
    // temp texture, replace with final one later
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(Roundabout.MOD_ID, "textures/entity/spin_dash_vibration.png");

    public SpinDashVibrationRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(SpinDashVibrationEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        float age = entity.tickCount + partialTick;
        float progress = Math.min(age / 5.0F, 1.0F);
        float halfSize = 0.55F + (0.25F * progress);
        float alpha = 1.0F - progress;
        float spinDegrees = age * 72.0F;

        poseStack.pushPose();
        poseStack.translate(0.0D, 0.02D, 0.0D);
        poseStack.mulPose(Axis.YP.rotationDegrees(spinDegrees));

        PoseStack.Pose pose = poseStack.last();
        Matrix4f poseMatrix = pose.pose();
        Matrix3f normalMatrix = pose.normal();
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityTranslucent(TEXTURE));

        vertex(consumer, poseMatrix, normalMatrix, -halfSize, 0.0F, -halfSize, 0.0F, 0.0F, alpha, packedLight);
        vertex(consumer, poseMatrix, normalMatrix, -halfSize, 0.0F,  halfSize, 0.0F, 1.0F, alpha, packedLight);
        vertex(consumer, poseMatrix, normalMatrix,  halfSize, 0.0F,  halfSize, 1.0F, 1.0F, alpha, packedLight);
        vertex(consumer, poseMatrix, normalMatrix,  halfSize, 0.0F, -halfSize, 1.0F, 0.0F, alpha, packedLight);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    private static void vertex(VertexConsumer consumer, Matrix4f pose, Matrix3f normal,
                               float x, float y, float z, float u, float v, float alpha, int light) {
        consumer.vertex(pose, x, y, z)
                .color(1.0F, 1.0F, 1.0F, alpha)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normal, 0.0F, 1.0F, 0.0F)
                .endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(SpinDashVibrationEntity entity) {
        return TEXTURE;
    }
}