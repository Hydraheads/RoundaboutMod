package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.JJFFieldRenderer;
import net.hydra.jojomod.entity.projectile.JJFSpitEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class JJFSpitRenderer extends EntityRenderer<JJFSpitEntity> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("roundabout",
            "textures/entity/jumping_jack_flash/spit.png");

    public JJFSpitRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(JJFSpitEntity entity, float yaw, float partialTick, PoseStack poses,
                       MultiBufferSource buffers, int light) {
        poses.pushPose();
        poses.mulPose(entityRenderDispatcher.cameraOrientation());
        poses.scale(0.35F, 0.35F, 0.35F);
        JJFFieldRenderer.drawSprite(poses.last(), buffers.getBuffer(RenderType.entityTranslucent(TEXTURE)), light);
        poses.popPose();
        super.render(entity, yaw, partialTick, poses, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(JJFSpitEntity entity) {
        return TEXTURE;
    }
}
