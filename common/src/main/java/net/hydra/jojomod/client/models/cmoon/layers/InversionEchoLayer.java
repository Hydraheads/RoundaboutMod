package net.hydra.jojomod.client.models.cmoon.layers;

import net.hydra.jojomod.client.cmoon.ClientVisuals;
import net.hydra.jojomod.client.cmoon.FieldBoundary;
import net.hydra.jojomod.client.cmoon.SpaceRefraction;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.networking.cmoon.VisualCue;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;

public final class InversionEchoLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
    public InversionEchoLayer(RenderLayerParent<T, M> parent) {
        super(parent);
    }

    public void render(PoseStack p, MultiBufferSource buffers, int light, T e, float walk, float amount, float partial,
            float age, float yaw, float pitch) {
        if (!FieldBoundary.shadersEnabled() || e.isInvisible()) return;
        if (e instanceof StandEntity stand && HeavenPlan.isEvolvingStand(stand)
                && getParentModel() instanceof StandModel<?> model) {
            var mask = SpaceRefraction.capture();
            model.root().render(p, mask, light, OverlayTexture.NO_OVERLAY, 1, 1, 1, .85F * stand.fadePercent);
            SpaceRefraction.submitChromatic(mask);
            return;
        }
        if (e instanceof CMoonEntity) return;
        var distortion = ClientVisuals.get(e, VisualCue.INVERSION);
        var repulsion = ClientVisuals.get(e, VisualCue.REPULSION);
        var cue = distortion != null ? distortion : repulsion;
        if (cue == null) return;
        float pulse = cue.envelope(e.level().getGameTime() + partial);
        var mask = SpaceRefraction.capture();
        getParentModel().renderToBuffer(p, mask, light, OverlayTexture.NO_OVERLAY, 1, 1, 1,
                (distortion != null ? .28F : .58F) * pulse);
        SpaceRefraction.submit(mask);
    }
}
