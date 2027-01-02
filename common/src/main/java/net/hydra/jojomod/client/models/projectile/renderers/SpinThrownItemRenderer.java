package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hydra.jojomod.entity.projectile.SpinThrownItemEntity;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowBehavior;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowRegistry;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class SpinThrownItemRenderer extends EntityRenderer<SpinThrownItemEntity> {
    private final ItemRenderer itemRenderer;

    public SpinThrownItemRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
    }

    // literally just thrown item renderer but it spins and also allows for other models
    @Override
    public void render(SpinThrownItemEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.tickCount < 2 && this.entityRenderDispatcher.camera.getEntity().distanceToSqr(entity) < 12.25D) {
            return;
        }

        ItemStack baseStack = entity.getItem();
        SpinThrowBehavior behavior = SpinThrowRegistry.get(baseStack.getItem());
        ItemStack renderStack = behavior != null ? behavior.getDisplayItem(entity) : baseStack;
        boolean held = behavior != null && behavior.shouldHoldPosition(entity);

        poseStack.pushPose();
        ItemDisplayContext context;
        if (held) {
            float openProgress = Math.min((entity.getStateTicks() + partialTick) / 6.0F, 1.0F);
            float scale = 0.75F + 0.4F * openProgress;
            poseStack.scale(scale, scale, scale);
            poseStack.mulPose(Axis.YP.rotationDegrees((entity.tickCount + partialTick) * 60.0F));
            context = ItemDisplayContext.FIXED;
        } else {
            poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            poseStack.mulPose(Axis.YP.rotationDegrees((entity.tickCount + partialTick) * 90.0F));
            context = ItemDisplayContext.GROUND;
        }

        this.itemRenderer.renderStatic(
                renderStack,
                context,
                packedLight,
                OverlayTexture.NO_OVERLAY,
                poseStack,
                buffer,
                entity.level(),
                entity.getId()
        );
        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(SpinThrownItemEntity entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}