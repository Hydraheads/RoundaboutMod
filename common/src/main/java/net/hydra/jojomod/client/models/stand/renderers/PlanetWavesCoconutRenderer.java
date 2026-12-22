package net.hydra.jojomod.client.models.stand.renderers;

import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.PlanetWavesCoconutModel;
import net.hydra.jojomod.client.models.stand.PlanetWavesSpartaModel;
import net.hydra.jojomod.entity.stand.PlanetWavesCoconutEntity;
import net.hydra.jojomod.entity.stand.PlanetWavesSpartaEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class PlanetWavesCoconutRenderer<T extends StandEntity> extends PlanetWavesBaseRenderer<PlanetWavesCoconutEntity> {
    public PlanetWavesCoconutRenderer(EntityRendererProvider.Context context) {
        super(context, new PlanetWavesCoconutModel<>(context.bakeLayer(ModEntityRendererClient.PLANET_WAVES_COCONUT_LAYER)), 0f);
    }
}