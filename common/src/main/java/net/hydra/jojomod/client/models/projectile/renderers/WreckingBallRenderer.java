package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ModStrayModels;
import net.hydra.jojomod.entity.projectile.WreckingBallEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class WreckingBallRenderer extends EntityRenderer<WreckingBallEntity> {
    public WreckingBallRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(WreckingBallEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.translate(0.0D, -1.5D, 0.0D);

        int color = entity.getColor();
        float r = ((color >> 16) & 0xFF) / 255.0F;
        float g = ((color >> 8) & 0xFF) / 255.0F;
        float b = (color & 0xFF) / 255.0F;

        int satColor = entity.getSatelliteColor();
        float sr = ((satColor >> 16) & 0xFF) / 255.0F;
        float sg = ((satColor >> 8) & 0xFF) / 255.0F;
        float sb = (satColor & 0xFF) / 255.0F;

        ModStrayModels.WRECKING_BALL_MODEL.render(entity, partialTicks, poseStack, bufferSource, packedLight, r, g, b, sr, sg, sb, 1.0F);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(WreckingBallEntity entity) {
        return new ResourceLocation(Roundabout.MOD_ID, "textures/item/wrecking_ball.png");
    }
}