package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.layers.StandGlowingLayer;
import net.hydra.jojomod.client.models.stand.OzonBabyModel;
import net.hydra.jojomod.client.models.stand.PurpleHazeModel;
import net.hydra.jojomod.entity.stand.OzonBabyEntity;
import net.hydra.jojomod.entity.stand.PurpleHazeEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public class OzonBabyRenderer extends StandRenderer<OzonBabyEntity> {

    public static final ResourceLocation PART8 = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/part8.png");
    public static final ResourceLocation NIGHT = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/night.png");
    public static final ResourceLocation CYAN = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/cyan_baby.png");
    public static final ResourceLocation AQUA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/aqua.png");
    public static final ResourceLocation DAYLIGHT = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/daylight.png");
    public static final ResourceLocation TROPICAL = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/tropical.png");
    public static final ResourceLocation DEEP = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/deep.png");
    public static final ResourceLocation CAPPUCINO = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/cappuccino.png");
    public static final ResourceLocation REDTE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/redte.png");
    public static final ResourceLocation GHOST = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/ghost.png");
    public static final ResourceLocation BLOSSOMED = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/blossomed.png");
    public static final ResourceLocation CHERRY = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/ozon_baby/cherry.png");

    public OzonBabyRenderer(EntityRendererProvider.Context context) {
        super(context, new OzonBabyModel<>(context.bakeLayer(ModEntityRendererClient.OZON_BABY_LAYER)), 0f);

        this.addLayer(new StandGlowingLayer<>(this, this));
    }

    @Override
    public ResourceLocation getTextureLocation(OzonBabyEntity entity) {
        switch (entity.getSkin())
        {
            case (OzonBabyEntity.CYAN):
                return CYAN;
            case (OzonBabyEntity.AQUA):
                return AQUA;
            case (OzonBabyEntity.DAYLIGHT):
                return DAYLIGHT;
            case (OzonBabyEntity.TROPICAL):
                return TROPICAL;
            case (OzonBabyEntity.DEEP):
                return DEEP;
            case (OzonBabyEntity.CAPPUCINO):
                return CAPPUCINO;
            case (OzonBabyEntity.REDTE):
                return REDTE;
            case (OzonBabyEntity.NIGHT):
                return NIGHT;
            case (OzonBabyEntity.GHOST):
                return GHOST;
            case (OzonBabyEntity.CHERRY):
                return CHERRY;
            case (OzonBabyEntity.BLOSSOMED):
                return BLOSSOMED;
            default:
                return PART8;
        }
    }

    @Override
    public void render(OzonBabyEntity mobEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i) {
        float factor = 0.5F + (mobEntity.getSizePercent()/2);
        if (mobEntity.isBaby()) {
            matrixStack.scale(0.5f*factor, 0.5f*factor, 0.5f*factor);
        } else {
            matrixStack.scale(0.87f * factor, 0.87f * factor, 0.87f * factor);
        }
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }

    @Nullable
    @Override
    protected RenderType getRenderType(OzonBabyEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        return super.getRenderType(entity, showBody, true, showOutline);
    }

}
