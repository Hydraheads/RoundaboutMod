package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.projectile.BCMissileModel;
import net.hydra.jojomod.entity.projectile.BCMissileEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class BCMissileRenderer extends EntityRenderer<BCMissileEntity> {
    private final BCMissileModel model;

    public static final ResourceLocation DEFAULT = new ResourceLocation(Roundabout.MOD_ID,"textures/stand/bad_company/bullet_missile/bc_bullet.png");

    public BCMissileRenderer(EntityRendererProvider.Context $$0) {
        super($$0);
        this.model = new BCMissileModel($$0.bakeLayer(ModEntityRendererClient.BAD_COMPANY_MISSEL_TANK_LAYER));
    }

    @Override
    public ResourceLocation getTextureLocation(BCMissileEntity rattDartEntity) {return DEFAULT;}

    public void render(BCMissileEntity $$0, float $$1, float partialTicks, PoseStack poseStack, MultiBufferSource $$4, int $$5) {
        if (!ClientUtil.getScreenFreeze()) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, $$0.yRotO, $$0.getYRot()) - 90.0F));
            poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTicks, $$0.xRotO, $$0.getXRot()) + 90.0F));
            poseStack.scale(1.1f, 1.1f, 1.1f);
            VertexConsumer $$6 = ItemRenderer.getFoilBufferDirect($$4, this.model.renderType(this.getTextureLocation($$0)), false, false);// $$0.isFoil());
            this.model.renderToBuffer(poseStack, $$6, $$5, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            poseStack.popPose();
            super.render($$0, $$1, partialTicks, poseStack, $$4, $$5);


        }
    }

}
