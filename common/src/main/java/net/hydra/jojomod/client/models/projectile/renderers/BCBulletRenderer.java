package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.projectile.BCBulletModel;
import net.hydra.jojomod.entity.projectile.BCBulletEntity;
import net.hydra.jojomod.event.powers.TimeStop;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class BCBulletRenderer extends EntityRenderer<BCBulletEntity> {
    private final BCBulletModel model;

    public static final ResourceLocation DEFAULT = new ResourceLocation(Roundabout.MOD_ID,"textures/stand/bad_company/bullet_missile/bc_bullet.png");

    public BCBulletRenderer(EntityRendererProvider.Context $$0) {
        super($$0);
        this.model = new BCBulletModel<>($$0.bakeLayer(ModEntityRendererClient.BAD_COMPANY_BULLET_LAYER));
    }

    @Override
    public ResourceLocation getTextureLocation(BCBulletEntity roundaboutBulletEntity) {
        return DEFAULT;
    }

    @Override
    public void render(BCBulletEntity $$0, float $$1, float $$2, PoseStack $$3, MultiBufferSource $$4, int $$5) {
        if (!ClientUtil.getScreenFreeze()) {
            if (((Entity)$$0).tickCount < 2 && this.entityRenderDispatcher.camera.getEntity().distanceToSqr((Entity)$$0) < 12.25 && !((TimeStop) $$0.level()).inTimeStopRange($$0)) {
                return;
            }
            $$3.pushPose();
            $$3.mulPose(Axis.YP.rotationDegrees(Mth.lerp($$2, $$0.yRotO, $$0.getYRot()) - 0.0F));
            $$3.mulPose(Axis.XP.rotationDegrees(-Mth.lerp($$2, $$0.xRotO, $$0.getXRot())));
            $$3.scale(0.7f, 0.7f, 0.7f);
            VertexConsumer $$6 = ItemRenderer.getFoilBufferDirect($$4, this.model.renderType(this.getTextureLocation($$0)), false, false);
            this.model.renderToBuffer($$3, $$6, $$5, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            $$3.popPose();

            super.render($$0, $$1, $$2, $$3, $$4, $$5);
        }
    }

}
