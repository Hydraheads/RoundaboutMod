package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.client.models.cmoon.CMoonModel;
import net.hydra.jojomod.client.models.cmoon.UltimateModelMesh;
import net.hydra.jojomod.client.models.cmoon.renderers.CMoonRenderer;
import net.hydra.jojomod.client.models.cmoon.renderers.GravityGlyphRenderer;
import net.hydra.jojomod.client.models.cmoon.renderers.InvertedBlockRenderer;

import net.hydra.jojomod.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.*;

public final class CMoonFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(CMoonModel.LAYER, CMoonModel::layer);
        EntityModelLayerRegistry.registerModelLayer(CMoonModel.ULTIMATE_LAYER, UltimateModelMesh::layer);
        EntityRendererRegistry.register(ModEntities.C_MOON, CMoonRenderer::new);
        EntityRendererRegistry.register(ModEntities.C_MOON_INVERTED_BLOCK, InvertedBlockRenderer::new);
        EntityRendererRegistry.register(ModEntities.C_MOON_GRAVITY_GLYPH, GravityGlyphRenderer::new);
        CoreShaderRegistrationCallback.EVENT.register(context -> SpaceRefraction.shaders(context::register));
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            LeapView.tick();
            PilotDashFeedback.tick();
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ClientEvents.clientTick();
            BarrageVoiceFeedback.tick();
            FieldFeedback.tick();
            FieldPreparationFeedback.tick();
            LeapFeedback.tick();
            PlayerLaunchView.tick();
            FieldBoundary.tick();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> BarrageHitFeedback.clear());
        net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback.EVENT.register((graphics, delta) ->
                BarrageHitFeedback.frame());
        WorldRenderEvents.AFTER_ENTITIES.register(context ->
                FieldBoundary.capture(context.matrixStack().last().pose(), context.projectionMatrix()));
        WorldRenderEvents.END.register(context -> FieldBoundary.render(
                context.camera(), context.tickDelta(), context.projectionMatrix()));
    }
}
