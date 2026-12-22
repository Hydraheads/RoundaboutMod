package net.hydra.jojomod.client.models.fate.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.fate.PlanktonColonyModel;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.entity.mobs.PlanktonColonyEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PlanktonColonyRenderer<T extends PlanktonColonyEntity>
        extends MobRenderer<T, PlanktonColonyModel<T>> {


    private static final ResourceLocation FOO_FIGHTERS =
            new ResourceLocation(Roundabout.MOD_ID,"textures/entity/plankton_colony/foo_fighters.png");

    public PlanktonColonyRenderer(EntityRendererProvider.Context context) {
        super(context, new PlanktonColonyModel<>(context.bakeLayer(ModEntityRendererClient.PLANKTON_COLONY_LAYER)), 0.5f);
    }


    @Override
    public ResourceLocation getTextureLocation(T planktonColony) {
        return getTexture(planktonColony);
    }

    public static ResourceLocation getTexture(PlanktonColonyEntity texture) {
        /*
        switch (texture) {

        } */
        return FOO_FIGHTERS;
    }

    @Override
    public void render(T entity, float $$1, float partialTicks, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, $$1, partialTicks, poseStack, bufferSource, packedLight);
    }
}
