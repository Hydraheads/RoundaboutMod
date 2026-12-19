package net.hydra.jojomod.client.models.mobs.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.mobs.FalconModel;
import net.hydra.jojomod.entity.mobs.FalconEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class FalconScaffLayer<T extends FalconEntity> extends RenderLayer<T, FalconModel<T>> {
    private static final RenderType SCAFF_LAYER_1 = RenderType.armorCutoutNoCull(new ResourceLocation(Roundabout.MOD_ID,"textures/entity/falcon/tame_overlay1.png"));
    private static final ResourceLocation SCAFF_LAYER_2 = new ResourceLocation(Roundabout.MOD_ID,"textures/entity/falcon/tame_overlay2.png");;

    public FalconScaffLayer(RenderLayerParent<T, FalconModel<T>> p_117707_) {
        super(p_117707_);
    }

    public void render(PoseStack pose, MultiBufferSource buffer, int light, T mob,
                       float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        if (mob.isTame() && !mob.isInvisible()) {
            VertexConsumer $$10 = buffer.getBuffer(SCAFF_LAYER_1);

            getParentModel().renderToBuffer(pose, $$10, light, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);


            float[] afloat = mob.getScarfColor().getTextureDiffuseColors();
            renderColoredCutoutModel(this.getParentModel(), SCAFF_LAYER_2, pose, buffer, light, mob, afloat[0], afloat[1], afloat[2]);
        }
    }
}
