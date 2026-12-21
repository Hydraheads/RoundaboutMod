package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.CaliforniaKingBedEntity;
import net.hydra.jojomod.entity.stand.GoldExperienceEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public class GoldExperienceBaseRenderer extends StandRenderer<GoldExperienceEntity> {
    public static final ResourceLocation PART_5 = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/base.png");
    public static final ResourceLocation BETA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/beta.png");
    public static final ResourceLocation DIAMOND = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/diamond.png");
    public static final ResourceLocation GUARD = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/guard.png");
    public static final ResourceLocation PS2 = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/ps2.png");
    public static final ResourceLocation DEIMOS = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/deimos.png");
    public static final ResourceLocation MANGA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/manga.png");
    public static final ResourceLocation AGOGO = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/agogo.png");
    public static final ResourceLocation JOJOVELLER = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/jojoveller.png");
    public static final ResourceLocation TITLE_PAGE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/title_page.png");
    public static final ResourceLocation CATERPILLAR = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/caterpillar.png");
    public static final ResourceLocation COPPER = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/copper.png");
    public static final ResourceLocation DAHLIA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/dahlia.png");

    public GoldExperienceBaseRenderer(EntityRendererProvider.Context context, StandModel<GoldExperienceEntity> entityModel, float f) {
        super(context, entityModel, f);
        this.addLayer(new GoldExperienceLifePunchLayer<>(this));
        this.addLayer(new GoldExperienceCrackLayer(this));
        this.addLayer(new GoldExperienceEyeLayer<>(this, this));
        this.addLayer(new StandArrowHeldItemLayer<>(this, context.getItemInHandRenderer()));
    }

    public static ResourceLocation getSkin(byte bt) {
        if (bt == GoldExperienceEntity.BETA) {
            return BETA;
        }
        if (bt == GoldExperienceEntity.DIAMOND) {
            return DIAMOND;
        }
        if (bt == GoldExperienceEntity.GUARD) {
            return GUARD;
        }
        if (bt == GoldExperienceEntity.PS2) {
            return PS2;
        }
        if (bt == GoldExperienceEntity.DEIMOS) {
            return DEIMOS;
        }
        if (bt == GoldExperienceEntity.MANGA) {
            return MANGA;
        }
        if (bt == GoldExperienceEntity.AGOGO) {
            return AGOGO;
        }
        if (bt == GoldExperienceEntity.JOJOVELLER) {
            return JOJOVELLER;
        }
        if (bt == GoldExperienceEntity.TITLE_PAGE) {
            return TITLE_PAGE;
        }
        if (bt == GoldExperienceEntity.CATERPILLAR) {
            return CATERPILLAR;
        }
        if (bt == GoldExperienceEntity.COPPER) {
            return COPPER;
        }
        if (bt == GoldExperienceEntity.DAHLIA) {
            return DAHLIA;
        }
        return PART_5;
    }

    @Override
    public void render(GoldExperienceEntity mobEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i) {
        float factor = 0.5F + (mobEntity.getSizePercent()/2);
        if(mobEntity.isBaby()){
            matrixStack.scale(0.50f * factor, 0.50f * factor, 0.50f * factor);
        } else {
            matrixStack.scale(0.87f * factor, 0.87f * factor, 0.87f * factor);
        }
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }

    @Nullable
    @Override
    protected RenderType getRenderType(GoldExperienceEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        ResourceLocation $$4 = this.getTextureLocation(entity);
        return RenderType.entityTranslucent($$4);
    }

    @Override
    public ResourceLocation getTextureLocation(GoldExperienceEntity entity) {
        return getSkin(entity.getSkin());
    }
}