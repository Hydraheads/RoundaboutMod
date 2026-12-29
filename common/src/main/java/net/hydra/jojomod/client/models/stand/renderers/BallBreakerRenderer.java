package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.BallBreakerModel;
import net.hydra.jojomod.client.models.stand.RattModel;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public class BallBreakerRenderer extends StandRenderer<BallBreakerEntity> {

    private static final ResourceLocation HIGHLIGHTS = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ball_breaker/highlights.png");

    public BallBreakerRenderer(EntityRendererProvider.Context context) {
        super(context, new BallBreakerModel<>(context.bakeLayer(ModEntityRendererClient.BALL_BREAKER)), 0f);
        this.addLayer(new BallBreakerDyeLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(BallBreakerEntity entity) {
        return HIGHLIGHTS;
    }

    @Override
    public void render(BallBreakerEntity mobEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int packedLight) {
        float factor = 1;
        if(mobEntity.isBaby()){
            matrixStack.scale(0.60f * factor, 0.60f * factor, 0.60f * factor);
        } else {
            matrixStack.scale(0.80f * factor, 0.80f * factor, 0.80f * factor);
        }
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, packedLight);
    }

    @Nullable
    @Override
    protected RenderType getRenderType(BallBreakerEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        ResourceLocation $$4 = this.getTextureLocation(entity);
        return RenderType.entityTranslucent($$4);
    }
}
