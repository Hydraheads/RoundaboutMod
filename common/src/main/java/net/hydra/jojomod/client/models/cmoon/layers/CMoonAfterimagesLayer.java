package net.hydra.jojomod.client.models.cmoon.layers;

import net.hydra.jojomod.client.models.cmoon.CMoonModel;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;

public final class CMoonAfterimagesLayer extends RenderLayer< CMoonEntity, StandModel<CMoonEntity>> {
    public CMoonAfterimagesLayer(RenderLayerParent<CMoonEntity, StandModel<CMoonEntity>> parent) {
        super(parent);
    }

    public void render(PoseStack poses, MultiBufferSource buffers, int light, CMoonEntity e, float swing, float amount,
            float partial, float age, float yaw, float pitch) {
        CMoonModel model = (CMoonModel) getParentModel();
        var texture = getTextureLocation(e);
        model.renderShoulders(poses, buffers, light, texture);
        model.renderEchoes(poses, buffers, light, texture);
    }
}
