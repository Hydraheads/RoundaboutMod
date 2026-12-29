package net.hydra.jojomod.client.models.heaven;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.index.PlayerPosIndex;
import net.hydra.jojomod.event.index.Poses;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.item.ModItems;
import net.minecraft.Util;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelPart;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class GreenBabyCarry {
    static final float BABY_SCALE = 0.76F;
    private static final PartPose RIGHT = PartPose.offsetAndRotation(-4.6830587F, 2.3555975F, -0.742452F,
            -70.0842F * Mth.DEG_TO_RAD, -13.3973F * Mth.DEG_TO_RAD, -25.86F * Mth.DEG_TO_RAD);
    private static final PartPose LEFT = PartPose.offsetAndRotation(4.5113463F, 2.7376575F, 0.3202062F,
            -60.6103F * Mth.DEG_TO_RAD, 28.6744F * Mth.DEG_TO_RAD, 26.7504F * Mth.DEG_TO_RAD);

    private GreenBabyCarry() {}

    @Nullable
    public static InteractionHand carryingHand(Player player) {
        IPlayerEntity playerPose = (IPlayerEntity) player;
        if (player.isSpectator() || player.isSleeping() || player.isUsingItem() || player.swinging
                || player.isVisuallySwimming() || player.isFallFlying()
                || ((StandUser) player).roundabout$getEffectiveCombatMode()
                || playerPose.roundabout$GetPoseEmote() != Poses.NONE.id
                || PlayerPosIndex.isHidingHeldItem(playerPose.roundabout$GetPos2())) {
            return null;
        }
        if (player.getMainHandItem().is(ModItems.GREEN_BABY) && player.getOffhandItem().isEmpty()) {
            return InteractionHand.MAIN_HAND;
        }
        if (player.getOffhandItem().is(ModItems.GREEN_BABY) && player.getMainHandItem().isEmpty()) {
            return InteractionHand.OFF_HAND;
        }
        return null;
    }

    public static void poseArms(ModelPart rightArm, ModelPart leftArm) {
        applyArmPose(rightArm, RIGHT, -4.5F);
        applyArmPose(leftArm, LEFT, 4.5F);
    }

    private static void applyArmPose(ModelPart arm, PartPose pose, float authorPivotX) {
        PartPose initial = arm.getInitialPose();
        // Translate the Blockbench pivot to the vanilla arm pivot before applying the pose
        Vector3f pivot = new Vector3f(initial.x - authorPivotX, initial.y - 3, initial.z);
        rotation(pose.xRot, pose.yRot, pose.zRot).transform(pivot);
        arm.setPos(pose.x + pivot.x, pose.y + pivot.y + arm.y - initial.y, pose.z + pivot.z + arm.z - initial.z);
        arm.setRotation(pose.xRot, pose.yRot, pose.zRot);
    }

    public static void renderBaby(PlayerModel<?> model, boolean slim, PoseStack pose, MultiBufferSource buffers, int light) {
        Mount mount = mount(model, slim);
        pose.pushPose();
        pose.translate(mount.origin.x / 16, mount.origin.y / 16, mount.origin.z / 16);
        pose.mulPose(mount.rotation);
        pose.scale(BABY_SCALE, BABY_SCALE, BABY_SCALE);
        GreenBabyModel.INSTANCE.render(pose, buffers, light, OverlayTexture.NO_OVERLAY, GreenBabyMesh.CARRY, Util.getMillis());
        pose.popPose();
    }

    static Mount mount(PlayerModel<?> model, boolean slim) {
        float palmX = slim ? 0.5F : 1.0F;
        Vector3f right = palm(model.rightArm, -palmX);
        Vector3f left = palm(model.leftArm, palmX);
        Vector3f across = new Vector3f(left).sub(right);
        Vector3f center = right.add(left).mul(0.5F);
        float horizontal = Mth.sqrt(across.x * across.x + across.z * across.z);
        Quaternionf rotation = Axis.YP.rotation((float) Mth.atan2(-across.z, across.x))
                .mul(Axis.ZP.rotation((float) Mth.atan2(across.y, horizontal) - 15.77F * Mth.DEG_TO_RAD));
        Vector3f offset = new Vector3f(-1.0F, 6.8F, 0.3F).mul(BABY_SCALE);
        return new Mount(center.add(rotation.transform(offset)), rotation);
    }

    record Mount(Vector3f origin, Quaternionf rotation) {}

    private static Vector3f palm(ModelPart arm, float x) {
        Vector3f palm = new Vector3f(x, 7, -1.85F);
        return rotation(arm.xRot, arm.yRot, arm.zRot).transform(palm).add(arm.x, arm.y, arm.z);
    }

    private static Quaternionf rotation(float x, float y, float z) {
        return new Quaternionf().rotationZYX(z, y, x);
    }

    public static void renderFirstPerson(AbstractClientPlayer player, float equipProgress, PoseStack pose,
            MultiBufferSource buffers, int light) {
        boolean slim = "slim".equals(player.getModelName());
        PlayerModel<AbstractClientPlayer> model = slim ? HandModels.SLIM : HandModels.WIDE;
        boolean fusing = HeavenPlan.isFusing(player);
        if (fusing) {
            GreenBabyFusionPose.apply(player, model);
        } else {
            model.leftArm.skipDraw = false;
            model.leftSleeve.skipDraw = false;
            model.rightArm.resetPose();
            model.leftArm.resetPose();
            poseArms(model.rightArm, model.leftArm);
        }
        pose.pushPose();
        pose.translate(0, -0.03F - (fusing ? 0 : equipProgress * 0.42F), -0.19F);
        pose.scale(-1, -1, 1);
        if (!player.isInvisible()) {
            VertexConsumer skin = buffers.getBuffer(RenderType.entityCutoutNoCull(player.getSkinTextureLocation()));
            model.rightArm.render(pose, skin, light, OverlayTexture.NO_OVERLAY);
            model.leftArm.render(pose, skin, light, OverlayTexture.NO_OVERLAY);
            VertexConsumer sleeves = buffers.getBuffer(RenderType.entityTranslucent(player.getSkinTextureLocation()));
            if (player.isModelPartShown(PlayerModelPart.RIGHT_SLEEVE)) {
                model.rightSleeve.copyFrom(model.rightArm);
                model.rightSleeve.render(pose, sleeves, light, OverlayTexture.NO_OVERLAY);
            }
            if (player.isModelPartShown(PlayerModelPart.LEFT_SLEEVE)) {
                model.leftSleeve.copyFrom(model.leftArm);
                model.leftSleeve.render(pose, sleeves, light, OverlayTexture.NO_OVERLAY);
            }
        }
        if (fusing) {
            GreenBabyFusionPose.renderBaby(player, model, slim, pose, buffers, light);
        } else {
            renderBaby(model, slim, pose, buffers, light);
        }
        pose.popPose();
    }

    private static final class HandModels {
        private static final PlayerModel<AbstractClientPlayer> WIDE = bake(false);
        private static final PlayerModel<AbstractClientPlayer> SLIM = bake(true);

        private static PlayerModel<AbstractClientPlayer> bake(boolean slim) {
            return new PlayerModel<>(LayerDefinition.create(PlayerModel.createMesh(CubeDeformation.NONE, slim), 64, 64)
                    .bakeRoot(), slim);
        }
    }
}
