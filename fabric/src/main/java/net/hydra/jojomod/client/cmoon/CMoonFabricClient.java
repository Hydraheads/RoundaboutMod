package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.client.models.cmoon.CMoonModel;
import net.hydra.jojomod.client.models.cmoon.DeimosModelMesh;
import net.hydra.jojomod.client.models.cmoon.UltimateModelMesh;
import net.hydra.jojomod.client.models.cmoon.renderers.CMoonRenderer;
import net.hydra.jojomod.client.models.cmoon.renderers.GravityGlyphRenderer;
import net.hydra.jojomod.client.models.cmoon.renderers.InvertedBlockRenderer;

import net.hydra.jojomod.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.*;

public final class CMoonFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(CMoonModel.LAYER, CMoonModel::layer);
        EntityModelLayerRegistry.registerModelLayer(CMoonModel.ULTIMATE_LAYER, UltimateModelMesh::layer);
        EntityModelLayerRegistry.registerModelLayer(CMoonModel.DEIMOS_LAYER, DeimosModelMesh::layer);
        EntityRendererRegistry.register(ModEntities.C_MOON, CMoonRenderer::new);
        EntityRendererRegistry.register(ModEntities.C_MOON_INVERTED_BLOCK, InvertedBlockRenderer::new);
        EntityRendererRegistry.register(ModEntities.C_MOON_GRAVITY_GLYPH, GravityGlyphRenderer::new);
        CoreShaderRegistrationCallback.EVENT.register(context -> SpaceRefraction.shaders(context::register));
    }
}
