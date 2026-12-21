package net.hydra.jojomod.client.models.stand.renderers;

import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.PlanetWavesExiledModel;
import net.hydra.jojomod.client.models.stand.PlanetWavesSpartaModel;
import net.hydra.jojomod.entity.stand.PlanetWavesExiledEntity;
import net.hydra.jojomod.entity.stand.PlanetWavesSpartaEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class PlanetWavesExiledRenderer<T extends StandEntity> extends PlanetWavesBaseRenderer<PlanetWavesExiledEntity> {
    public PlanetWavesExiledRenderer(EntityRendererProvider.Context context) {
        super(context, new PlanetWavesExiledModel<>(context.bakeLayer(ModEntityRendererClient.PLANET_WAVES_EXILED_LAYER)), 0f);
    }
}