package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.cmoon.CMoonModel;
import net.hydra.jojomod.client.models.cmoon.DeimosModelMesh;
import net.hydra.jojomod.client.models.cmoon.UltimateModelMesh;
import net.hydra.jojomod.client.models.cmoon.renderers.CMoonRenderer;
import net.hydra.jojomod.client.models.cmoon.renderers.GravityGlyphRenderer;
import net.hydra.jojomod.client.models.cmoon.renderers.InvertedBlockRenderer;

import net.hydra.jojomod.registry.ForgeEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Roundabout.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(CMoonModel.LAYER, CMoonModel::layer);
        e.registerLayerDefinition(CMoonModel.ULTIMATE_LAYER, UltimateModelMesh::layer);
        e.registerLayerDefinition(CMoonModel.DEIMOS_LAYER, DeimosModelMesh::layer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(ForgeEntities.C_MOON.get(), CMoonRenderer::new);
        e.registerEntityRenderer(ForgeEntities.C_MOON_INVERTED_BLOCK.get(), InvertedBlockRenderer::new);
        e.registerEntityRenderer(ForgeEntities.C_MOON_GRAVITY_GLYPH.get(), GravityGlyphRenderer::new);
    }
}
