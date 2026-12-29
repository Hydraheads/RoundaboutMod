package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.cmoon.CMoonModel;
import net.hydra.jojomod.client.models.cmoon.UltimateModelMesh;
import net.hydra.jojomod.client.models.cmoon.layers.InversionEchoLayer;
import net.hydra.jojomod.client.models.cmoon.renderers.CMoonRenderer;
import net.hydra.jojomod.client.models.cmoon.renderers.GravityGlyphRenderer;
import net.hydra.jojomod.client.models.cmoon.renderers.InvertedBlockRenderer;

import net.hydra.jojomod.registry.ForgeEntities;
import net.hydra.jojomod.entity.ModEntities;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Roundabout.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(CMoonModel.LAYER, CMoonModel::layer);
        e.registerLayerDefinition(CMoonModel.ULTIMATE_LAYER, UltimateModelMesh::layer);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    @SubscribeEvent
    public static void echoes(EntityRenderersEvent.AddLayers e) {
        for (String skin : e.getSkins()) {
            var renderer = e.getSkin(skin);
            if (renderer != null) renderer.addLayer(new InversionEchoLayer(renderer));
        }
        for (var type : ForgeRegistries.ENTITY_TYPES.getValues()) {
            if (type.getCategory() == MobCategory.MISC && type != EntityType.ARMOR_STAND
                    && type != ModEntities.WHITESNAKE && type != ModEntities.C_MOON) continue;
            LivingEntityRenderer renderer;
            try {
                renderer = e.getRenderer((EntityType) type);
            } catch (ClassCastException unsupportedRenderer) {
                continue;
            }
            if (renderer != null) renderer.addLayer(new InversionEchoLayer(renderer));
        }
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(ForgeEntities.C_MOON.get(), CMoonRenderer::new);
        e.registerEntityRenderer(ForgeEntities.C_MOON_INVERTED_BLOCK.get(), InvertedBlockRenderer::new);
        e.registerEntityRenderer(ForgeEntities.C_MOON_GRAVITY_GLYPH.get(), GravityGlyphRenderer::new);
    }
}
