package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.projectile.BananaPeelModel;
import net.hydra.jojomod.client.models.projectile.BladedBowlerHatModel;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.BananaPeelEntity;
import net.hydra.jojomod.entity.projectile.BladedBowlerHatEntity;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;

public class BananaPeelRenderer extends EntityRenderer<BananaPeelEntity> {

    private Model model;

    public BananaPeelRenderer(EntityRendererProvider.Context $$0) {
        super($$0);
        this.model = new BananaPeelModel($$0.bakeLayer(ModEntityRendererClient.BANANA_PEEL_LAYER));
    }

    @Override
    public ResourceLocation getTextureLocation(BananaPeelEntity bananaPeelEntity) {
        return ModEntities.BANANA_PEEL_TEXTURE;
    }

    @Override
    public void render(BananaPeelEntity $$0, float $$1, float $$2, PoseStack $$3, MultiBufferSource $$4, int $$5) {
        if (!ClientUtil.getScreenFreeze()) {
            $$3.pushPose();

            ResourceLocation RL = this.getTextureLocation($$0);
            ClientUtil.saveBufferTexture = RL;

            Vec3 velocity = $$0.getDeltaMovement();
            float yaw = (float) Math.toDegrees(Math.atan2(velocity.z, velocity.x)) - 0.0F;

            $$3.mulPose(Axis.XP.rotationDegrees(-180.0F));
            $$3.mulPose(Axis.YP.rotationDegrees(yaw));

            float spin = ($$0.tickCount + $$2) * 50f;
            $$3.mulPose(Axis.YP.rotationDegrees(spin));

            $$3.scale(1.1f, 1.1f, 1.1f);

            VertexConsumer $$6 = ItemRenderer.getFoilBufferDirect($$4, this.model.renderType(RL), false, false);
            this.model.renderToBuffer($$3, $$6, $$5, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

            $$3.popPose();

            super.render($$0, $$1, $$2, $$3, $$4, $$5);
        }
    }
}
