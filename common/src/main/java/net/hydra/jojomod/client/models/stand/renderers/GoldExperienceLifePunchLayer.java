package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.stand.*;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.GoldExperienceEntity;
import net.hydra.jojomod.entity.stand.GoldExperienceRequiemEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class GoldExperienceLifePunchLayer<T extends FollowingStandEntity> extends RenderLayer<T, StandModel<T>> {

    private static final ResourceLocation CORE_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/life_punch_core.png");
    private static final ResourceLocation CORE_TEXTURE_BETA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/life_punch_core_beta.png");
    private static final ResourceLocation CORE_TEXTURE_REQUIEM = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/life_punch_core_requiem.png");

    private static final ResourceLocation SOFT_AURA_TEXTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/life_punch_aura.png");
    private static final ResourceLocation SOFT_AURA_TEXTURE_BETA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/life_punch_aura_beta.png");
    private static final ResourceLocation SOFT_AURA_TEXTURE_REQUIEM = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/gold_experience/life_punch_aura_requiem.png");

    public GoldExperienceLifePunchLayer(RenderLayerParent<T, StandModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        boolean active = false;
        if (entity instanceof GoldExperienceEntity ge) {
            active = ge.lifePunch.isStarted();
        } else if (entity instanceof GoldExperienceRequiemEntity ger) {
            active = ger.lifePunch.isStarted();
        }

        if (active) {
            StandModel<T> model = this.getParentModel();
            ResourceLocation coreTex = CORE_TEXTURE;
            ResourceLocation auraTex = SOFT_AURA_TEXTURE;

            if (model instanceof GoldExperienceModel<?> GEM) {
                GEM.left_arm.visible = false;
            } else if (model instanceof GoldExperienceBetaModel<?> GEM) {
                GEM.left_arm.visible = false;
                coreTex = CORE_TEXTURE_BETA;
                auraTex = SOFT_AURA_TEXTURE_BETA;
            } else if (model instanceof GoldExperienceRequiemModel<?> GERM) {
                GERM.left_arm.visible = false;
                coreTex = CORE_TEXTURE_REQUIEM;
                auraTex = SOFT_AURA_TEXTURE_REQUIEM;
            } else if (model instanceof GoldExperienceRequiemDeimosModel<?> GERM) {
                GERM.left_arm.visible = false;
                coreTex = CORE_TEXTURE_REQUIEM;
                auraTex = SOFT_AURA_TEXTURE_REQUIEM;
            }

            VertexConsumer coreConsumer = bufferSource.getBuffer(RenderType.entityTranslucentEmissive(coreTex));
            model.renderToBuffer(
                    poseStack,
                    coreConsumer,
                    15728880,
                    OverlayTexture.NO_OVERLAY,
                    1.0F, 1.0F, 1.0F, 0.55F
            );

            VertexConsumer auraConsumer = bufferSource.getBuffer(RenderType.energySwirl(auraTex, 0.0F, 0.0F));
            model.renderToBuffer(
                    poseStack,
                    auraConsumer,
                    15728880,
                    OverlayTexture.NO_OVERLAY,
                    0.4F, 0.4F, 0.2F, 0.3F
            );

            if (model instanceof GoldExperienceModel<?> GEM) {
                GEM.left_arm.visible = true;
            } else if (model instanceof GoldExperienceBetaModel<?> GEM) {
                GEM.left_arm.visible = true;
            } else if (model instanceof GoldExperienceRequiemModel<?> GERM) {
                GERM.left_arm.visible = true;
            } else if (model instanceof GoldExperienceRequiemDeimosModel<?> GERM) {
                GERM.left_arm.visible = true;
            }
        }
    }
}