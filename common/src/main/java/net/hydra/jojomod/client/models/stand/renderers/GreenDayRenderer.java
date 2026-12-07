package net.hydra.jojomod.client.models.stand.renderers;

import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.GreenDayModel;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.GreenDayEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class GreenDayRenderer extends GreenDayBaseRenderer{
    public GreenDayRenderer(EntityRendererProvider.Context context) {
        super(context, new GreenDayModel<>(context.bakeLayer(ModEntityRendererClient.GREEN_DAY_LAYER)));
    }
}
