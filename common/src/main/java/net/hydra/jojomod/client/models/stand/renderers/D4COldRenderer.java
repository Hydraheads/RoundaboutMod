package net.hydra.jojomod.client.models.stand.renderers;

import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.D4CModel;
import net.hydra.jojomod.client.models.stand.D4COldModel;
import net.hydra.jojomod.entity.stand.D4CEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class D4COldRenderer extends D4CBaseRenderer<D4CEntity> {

    public D4COldRenderer(EntityRendererProvider.Context context) {
        super(context, new D4COldModel(context.bakeLayer(ModEntityRendererClient.D4C_OLD_LAYER)));
    }
}
