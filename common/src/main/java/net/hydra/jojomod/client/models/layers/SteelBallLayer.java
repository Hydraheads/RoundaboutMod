package net.hydra.jojomod.client.models.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.SteelBallItem;
import net.hydra.jojomod.stand.powers.PowersGoldExperience;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class SteelBallLayer<T extends LivingEntity, A extends HumanoidModel<T>> extends RenderLayer<T, A> {
    private final ItemRenderer itemRenderer;

    public SteelBallLayer(EntityRendererProvider.Context context, LivingEntityRenderer<T, A> livingEntityRenderer) {
        super(livingEntityRenderer);
        this.itemRenderer = context.getItemRenderer();
    }

    private void renderSteelBall(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, LivingEntity entity, ItemStack stack, boolean rightSide, boolean mainArmRight) {
        if (!(stack.getItem() instanceof SteelBallItem)) return;

        boolean actualRightArm = rightSide == mainArmRight;

        if (actualRightArm) {
            getParentModel().rightArm.translateAndRotate(poseStack);
        } else {
            getParentModel().leftArm.translateAndRotate(poseStack);
        }

        poseStack.translate(
                actualRightArm ? -0.0625F : 0.0625F,
                0.625F,
                -0.125F
        );

        ItemDisplayContext displayContext = actualRightArm
                ? ItemDisplayContext.THIRD_PERSON_RIGHT_HAND
                : ItemDisplayContext.THIRD_PERSON_LEFT_HAND;

        this.itemRenderer.renderStatic(
                entity,
                stack,
                displayContext,
                !actualRightArm,
                poseStack,
                bufferSource,
                entity.level(),
                packedLight,
                OverlayTexture.NO_OVERLAY,
                entity.getId() + displayContext.ordinal()
        );
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity != null) {
            if (((IEntityAndData) entity).roundabout$getTrueInvisibility() > -1 && !ClientUtil.checkIfClientCanSeeInvisAchtung() && !ClientUtil.checkIfClientCanSeeMobsForWindVision()) {
                return;
            }
            if (((IEntityAndData) entity).roundabout$getTrueInvisibilityManhattan() < 1 && ClientUtil.checkIfClientCanSeeMobsForWindVision()) {
                return;
            }
        } else {
            return;
        }

        if (((StandUser) entity).roundabout$getEffectiveCombatMode() && !entity.isUsingItem()) {
            return;
        }

        ItemStack held = entity.getMainHandItem();
        ItemStack offHeld = entity.getOffhandItem();

        boolean isHoldingSteelBallRight = held.getItem() instanceof SteelBallItem && PowersGoldExperience.getDisguisedDisplayStack(held).isEmpty();
        boolean isHoldingSteelBallLeft = offHeld.getItem() instanceof SteelBallItem && PowersGoldExperience.getDisguisedDisplayStack(offHeld).isEmpty();

        boolean mainArmRight = entity instanceof Player player && player.getMainArm() == HumanoidArm.RIGHT;

        poseStack.pushPose();

        if (isHoldingSteelBallRight) {
            poseStack.pushPose();
            renderSteelBall(poseStack, bufferSource, packedLight, entity, held, true, mainArmRight);
            poseStack.popPose();
        }

        boolean skipOffhand = false;
        if (entity instanceof Player player) {
            if (player.isUsingItem() && player.getUseItem() == held) {
                skipOffhand = true;
            }
        }

        if (isHoldingSteelBallLeft && !skipOffhand) {
            poseStack.pushPose();
            renderSteelBall(poseStack, bufferSource, packedLight, entity, offHeld, false, mainArmRight);
            poseStack.popPose();
        }

        poseStack.popPose();
    }
}