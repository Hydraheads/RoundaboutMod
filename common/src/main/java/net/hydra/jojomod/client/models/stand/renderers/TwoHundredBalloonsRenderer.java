package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.ManhattanTransferModel;
import net.hydra.jojomod.client.models.stand.TwoHundredBalloonsModel;
import net.hydra.jojomod.entity.stand.ManhattanTransferEntity;
import net.hydra.jojomod.entity.stand.TwoHundredBalloonsEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.jetbrains.annotations.Nullable;

public class TwoHundredBalloonsRenderer extends TwoHundredBalloonsBaseRenderer {

    public TwoHundredBalloonsRenderer(EntityRendererProvider.Context context) {
        super(context, new TwoHundredBalloonsModel<>(context.bakeLayer(ModEntityRendererClient.TWO_HUNDRED_BALLOONS_LAYER)), 0f);
    }

    @Override
    public void render(TwoHundredBalloonsEntity mobEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i) {
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }


    @Nullable
    @Override
    protected RenderType getRenderType(TwoHundredBalloonsEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        return super.getRenderType(entity, showBody, true, showOutline);
    }
}

