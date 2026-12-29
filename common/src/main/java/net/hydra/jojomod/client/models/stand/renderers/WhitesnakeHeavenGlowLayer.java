package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.WhitesnakeEntity;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

public class WhitesnakeHeavenGlowLayer extends RenderLayer<WhitesnakeEntity, StandModel<WhitesnakeEntity>> {
    public WhitesnakeHeavenGlowLayer(RenderLayerParent<WhitesnakeEntity, StandModel<WhitesnakeEntity>> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffers, int light, WhitesnakeEntity stand,
            float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(stand.getUser() instanceof Player player)) {
            return;
        }
        float glow = HeavenPlan.glow(player, partialTick);
        if (HeavenPlan.isEvolvingStand(stand)) {
            glow *= stand.fadePercent;
        }
        if (glow <= 0) {
            return;
        }
        ResourceLocation skin = getTextureLocation(stand);
        RenderType type = RenderType.entityTranslucentEmissive(skin);
        getParentModel().root().render(pose, buffers.getBuffer(type), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY,
                0.73F, 0.92F, 1.0F, glow);
        RenderType aura = RenderType.energySwirl(skin, 0, 0);
        getParentModel().root().render(pose, buffers.getBuffer(aura), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY,
                0.20F * glow, 0.58F * glow, glow, 0.54F * glow);
    }
}
