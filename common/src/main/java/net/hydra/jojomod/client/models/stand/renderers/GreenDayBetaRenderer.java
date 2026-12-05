package net.hydra.jojomod.client.models.stand.renderers;

import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.GreenDayBetaModel;
import net.hydra.jojomod.client.models.stand.GreenDayModel;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.GoldExperienceEntity;
import net.hydra.jojomod.entity.stand.GreenDayEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class GreenDayBetaRenderer extends GreenDayBaseRenderer {
    public GreenDayBetaRenderer(EntityRendererProvider.Context context) {
        super(context, new GreenDayBetaModel<>(context.bakeLayer(ModEntityRendererClient.GREEN_DAY_BETA_LAYER)));
    }

    @Override
    public ResourceLocation getTextureLocation(GreenDayEntity entity) {
        return BETA;
    }
}
