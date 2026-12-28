package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.ManhattanTransferEntity;
import net.hydra.jojomod.entity.stand.PollinationTransferEntity;
import net.hydra.jojomod.entity.stand.TwoHundredBalloonsEntity;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public class TwoHundredBalloonsBaseRenderer extends StandRenderer<TwoHundredBalloonsEntity> {

    public TwoHundredBalloonsBaseRenderer(EntityRendererProvider.Context context, StandModel<TwoHundredBalloonsEntity> entityModel, float f) {
        super(context, entityModel,f);
    }

    private static final ResourceLocation MANGA_SKIN = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/part_9.png");
    private static final ResourceLocation WHITE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/white.png");
    private static final ResourceLocation CHERRY = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/cherry.png");
    private static final ResourceLocation TOMATO = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/tomato.png");
    private static final ResourceLocation WATERMELON = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/watermelon.png");
    private static final ResourceLocation LUFTBALLONS = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/neun_und_neunzig_luftballons.png");
    private static final ResourceLocation NERD = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/nerd.png");
    private static final ResourceLocation SAND = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/sand.png");
    private static final ResourceLocation GREEN = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/green.png");
    private static final ResourceLocation BLUE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/blue.png");
    private static final ResourceLocation NOON = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/200_balloons/noon.png");

    @Override
    public ResourceLocation getTextureLocation(TwoHundredBalloonsEntity entity) {
        byte BT = entity.getSkin();
        if (BT == TwoHundredBalloonsEntity.MANGA) {
            return MANGA_SKIN;
        }
        if (BT == TwoHundredBalloonsEntity.WHITE) {
            return WHITE;
        }
        if (BT == TwoHundredBalloonsEntity.CHERRY) {
            return CHERRY;
        }
        if (BT == TwoHundredBalloonsEntity.TOMATO) {
            return TOMATO;
        }
        if (BT == TwoHundredBalloonsEntity.WATERMENLON) {
            return WATERMELON;
        }
        if (BT == TwoHundredBalloonsEntity.NOON) {
            return NOON;
        }
        if (BT == TwoHundredBalloonsEntity.LUFTBALLONS) {
            return LUFTBALLONS;
        }
        if (BT == TwoHundredBalloonsEntity.NERD) {
            return NERD;
        }
        if (BT == TwoHundredBalloonsEntity.YELLOW) {
            return SAND;
        }
        if (BT == TwoHundredBalloonsEntity.GREEN) {
            return GREEN;
        }
        if (BT == TwoHundredBalloonsEntity.BLUE) {
            return BLUE;
        }
        return MANGA_SKIN;
    }



    @Override
    public boolean shouldRender(TwoHundredBalloonsEntity $$0, Frustum $$1, double $$2, double $$3, double $$4) {
        return super.shouldRender($$0,$$1,$$2,$$3,$$4);
    }

    @Override
    public void render(TwoHundredBalloonsEntity mobEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i) {
        float factor = 0.7F + (mobEntity.getSizePercent()/2);
        if (mobEntity.isBaby()) {
            matrixStack.scale(0.5f*factor, 0.5f*factor, 0.5f*factor);
        } else {
            matrixStack.scale(0.87f * factor, 0.87f * factor, 0.87f * factor);
        }
        matrixStack.translate(0, 0.1, 0);
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }

    @Nullable
    @Override
    protected RenderType getRenderType(TwoHundredBalloonsEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        return super.getRenderType(entity, showBody, true, showOutline);
    }
}
