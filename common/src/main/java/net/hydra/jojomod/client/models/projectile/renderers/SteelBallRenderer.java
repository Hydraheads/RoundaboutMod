package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.ICamera;
import net.hydra.jojomod.client.ModStrayModels;
import net.hydra.jojomod.entity.projectile.SteelBallEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class SteelBallRenderer extends EntityRenderer<SteelBallEntity> {
    public SteelBallRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(SteelBallEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        if (entity == ((ICamera) Minecraft.getInstance().gameRenderer.getMainCamera()).roundabout$getPovSwitch()
                && Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            return;
        }
        poseStack.pushPose();
        poseStack.translate(0.0D, -1.5D, 0.0D);

        int color = entity.getColor();
        float r = ((color >> 16) & 0xFF) / 255.0F;
        float g = ((color >> 8) & 0xFF) / 255.0F;
        float b = (color & 0xFF) / 255.0F;

        ModStrayModels.STEEL_BALL_MODEL.render(entity, partialTicks, poseStack, bufferSource, packedLight, r, g, b, 1.0F);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(SteelBallEntity entity) {
        return new ResourceLocation(Roundabout.MOD_ID, "textures/item/steel_ball.png");
    }
}