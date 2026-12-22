package net.hydra.jojomod.client.models.npcs.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.npcs.SpinMaster;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.CrossedArmsItemLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class SpinMasterRenderer extends MobRenderer<SpinMaster, VillagerModel<SpinMaster>> {

    private static final ResourceLocation BASE_TEXTURE =
            new ResourceLocation(Roundabout.MOD_ID, "textures/entity/npcs/spin_master_base.png");
    private static final ResourceLocation OUTFIT_TEXTURE =
            new ResourceLocation(Roundabout.MOD_ID, "textures/entity/npcs/spin_master_outfit.png");

    public SpinMasterRenderer(EntityRendererProvider.Context context) {
        super(context, new VillagerModel<>(context.bakeLayer(ModelLayers.VILLAGER)), 0.5F);
        this.addLayer(new CrossedArmsItemLayer<>(this, context.getItemInHandRenderer()));
        this.addLayer(new RenderLayer<>(this) {
            @Override
            public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                               SpinMaster entity, float limbSwing, float limbSwingAmount,
                               float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
                if (!entity.isInvisible()) {
                    renderColoredCutoutModel(
                            this.getParentModel(),
                            OUTFIT_TEXTURE,
                            poseStack,
                            buffer,
                            packedLight,
                            entity,
                            1.0F, 1.0F, 1.0F
                    );
                }
            }
        });
        // emerald speen
        ItemInHandRenderer itemInHandRenderer = context.getItemInHandRenderer();
        this.addLayer(new RenderLayer<>(this) {
            private static final ItemStack EMERALD_STACK = new ItemStack(Items.EMERALD);

            @Override
            public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                               SpinMaster entity, float limbSwing, float limbSwingAmount,
                               float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
                if (!entity.isSpinningEmerald() || entity.isInvisible()) {
                    return;
                }

                // SPINNING SPINNININNNNGG
                poseStack.pushPose();
                poseStack.translate(0.0F, 0.37F, -0.4F);
                poseStack.mulPose(Axis.XP.rotationDegrees(180.0F));
                float spinAngle = (entity.tickCount + partialTick) * 68.0F;
                poseStack.mulPose(Axis.YP.rotationDegrees(spinAngle));
                // TODO: swap this out later with a dynamic item renderer rather than just an emerald for the item spin showcase thing
                itemInHandRenderer.renderItem(
                        entity,
                        EMERALD_STACK,
                        ItemDisplayContext.GROUND,
                        false,
                        poseStack,
                        buffer,
                        packedLight
                );
                poseStack.popPose();
            }
        });
    }

    @Override
    protected void scale(SpinMaster entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.9375F, 0.9375F, 0.9375F);
    }

    @Override
    public ResourceLocation getTextureLocation(SpinMaster entity) {
        return BASE_TEXTURE;
    }
}