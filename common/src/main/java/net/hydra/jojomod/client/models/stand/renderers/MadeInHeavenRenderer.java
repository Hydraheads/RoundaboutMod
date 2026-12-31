package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.MadeInHeavenModel;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.stand.MadeInHeavenEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public class MadeInHeavenRenderer<T extends MadeInHeavenEntity> extends StandRenderer<MadeInHeavenEntity> {
    private static final ResourceLocation PART_6_SKIN = new ResourceLocation(Roundabout.MOD_ID,"textures/stand/made_in_heaven/anime.png");
    private static final ResourceLocation PART_6_MANGA_SKIN = new ResourceLocation(Roundabout.MOD_ID,"textures/stand/made_in_heaven/manga.png");

    public static ResourceLocation getSkin(byte bt) {
        switch (bt) {
            case MadeInHeavenEntity.PART_6 -> {
                return PART_6_SKIN;
            }
            case MadeInHeavenEntity.PART_6_MANGA -> {
                return PART_6_MANGA_SKIN;
            }
        }
        return PART_6_SKIN;
    }

    @Override
    public ResourceLocation getTextureLocation(MadeInHeavenEntity entity) {
        byte bt = entity.getSkin();
        return getSkin(bt);
    }

    public MadeInHeavenRenderer(EntityRendererProvider.Context context) {
        super(context, new MadeInHeavenModel<>(context.bakeLayer(ModEntityRendererClient.MADE_IN_HEAVEN_LAYER)), 0f);
    }


    @Nullable
    @Override
    protected RenderType getRenderType(MadeInHeavenEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        return super.getRenderType(entity, showBody, true, showOutline);
    }


    @Override
    public void render(MadeInHeavenEntity mobEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i) {
        float factor = 0.5F + (mobEntity.getSizePercent()/2);
        if(mobEntity.isBaby()){
            matrixStack.scale(0.50f * factor, 0.50f * factor, 0.50f * factor);
        } else {
            matrixStack.scale(0.87f * factor, 0.87f * factor, 0.87f * factor);
        }
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }

}
