package net.hydra.jojomod.client.models.stand.renderers;

import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.D4CModel;
import net.hydra.jojomod.client.models.stand.D4CUltimateModel;
import net.hydra.jojomod.entity.stand.D4CEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class D4CUltimateRenderer extends D4CBaseRenderer<D4CEntity> {

    public D4CUltimateRenderer(EntityRendererProvider.Context context) {
        super(context, new D4CUltimateModel(context.bakeLayer(ModEntityRendererClient.D4C_ULTIMATE_LAYER)));
    }
}
