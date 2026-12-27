package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.BallBreakerEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class BallBreakerDyeLayer extends RenderLayer<BallBreakerEntity, StandModel<BallBreakerEntity>> {
    private static final ResourceLocation MAIN =
            new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ball_breaker/main.png");

    public BallBreakerDyeLayer(RenderLayerParent<BallBreakerEntity, StandModel<BallBreakerEntity>> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       BallBreakerEntity entity, float limbSwing, float limbSwingAmount,
                       float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isInvisible() || entity.fadePercent <= 0.0F) {
            return;
        }
        int color = entity.getDyeColor();
        float r = ((color >> 16) & 0xFF) / 255.0F;
        float g = ((color >> 8) & 0xFF) / 255.0F;
        float b = (color & 0xFF) / 255.0F;

        VertexConsumer vc = buffer.getBuffer(RenderType.entityTranslucent(MAIN));
        this.getParentModel().renderToBuffer(
                poseStack,
                vc,
                packedLight,
                LivingEntityRenderer.getOverlayCoords(entity, 0.0F),
                r, g, b, entity.fadePercent
        );
    }
}