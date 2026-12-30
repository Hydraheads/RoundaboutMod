package net.hydra.jojomod.client.models.stand.renderers;

import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.D4CDG13Model;
import net.hydra.jojomod.client.models.stand.D4CUltimateModel;
import net.hydra.jojomod.entity.stand.D4CEntity;
import net.hydra.jojomod.entity.stand.DG13Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class D4CDG13Renderer extends D4CBaseRenderer<DG13Entity> {

    public D4CDG13Renderer(EntityRendererProvider.Context context) {
        super(context, new D4CDG13Model(context.bakeLayer(ModEntityRendererClient.D4C_DG13_LAYER)));
    }
}
