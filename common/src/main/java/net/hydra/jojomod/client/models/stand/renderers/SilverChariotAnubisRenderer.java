package net.hydra.jojomod.client.models.stand.renderers;

import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.SilverChariotAnubisModel;
import net.hydra.jojomod.entity.stand.SilverChariotEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class SilverChariotAnubisRenderer extends SilverChariotBaseRenderer<SilverChariotEntity> {
    public SilverChariotAnubisRenderer(EntityRendererProvider.Context context) {
        super(context, new SilverChariotAnubisModel<>(context.bakeLayer(ModEntityRendererClient.SILVER_CHARIOT_ANUBIS_LAYER)));
    }
}
