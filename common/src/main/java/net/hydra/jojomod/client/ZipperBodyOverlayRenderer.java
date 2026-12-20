package net.hydra.jojomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.access.IStickyFingersDismemberment;
import net.hydra.jojomod.mixin.access.models.AccessModelPart;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersStickyFingers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.IdentityHashMap;
import java.util.Map;

/** Applies a transparent zipper pattern directly to the entity's animated model and UVs. */
public final class ZipperBodyOverlayRenderer {
    private static final ResourceLocation ZIPPER_OVERLAY_LOW = texture("zipper_body_overlay_low.png");
    private static final ResourceLocation ZIPPER_OVERLAY_MID = texture("zipper_body_overlay_mid.png");
    private static final ResourceLocation ZIPPER_OVERLAY_HIGH = texture("zipper_body_overlay_high.png");

    private ZipperBodyOverlayRenderer() {}

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("roundabout", "textures/entity/sticky_fingers/" + name);
    }

    public static void render(EntityModel<?> model, LivingEntity target, PoseStack poseStack,
                              MultiBufferSource buffers, int packedLight) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.player.distanceToSqr(target) > 32.0D * 32.0D) return;

        // The disassembly mask is synchronized entity data, so other clients also
        // see the zipper surface while this player is in Block + X.
        int allParts = PowersStickyFingers.ZIPPER_PART_HEAD | PowersStickyFingers.ZIPPER_PART_LEFT_ARM
                | PowersStickyFingers.ZIPPER_PART_RIGHT_ARM | PowersStickyFingers.ZIPPER_PART_LEFT_LEG
                | PowersStickyFingers.ZIPPER_PART_RIGHT_LEG | PowersStickyFingers.ZIPPER_PART_TORSO;
        boolean disassembledPlayer = target instanceof Player
                && target instanceof IStickyFingersDismemberment state
                && (state.roundabout$getStickyFingersDismemberment() & allParts) == allParts;

        int level = disassembledPlayer ? 8 : PowersStickyFingers.getClientTagLevel(target);
        if (level <= 0) return;
        if (!disassembledPlayer && (!(minecraft.player instanceof StandUser user)
                || !(user.roundabout$getStandPowers() instanceof PowersStickyFingers powers)
                || (!powers.areZipMarksEnabled() && !PowersStickyFingers.isClientForcedTag(target)))) return;

        ResourceLocation texture = level >= 8 ? ZIPPER_OVERLAY_HIGH
                : level >= 4 ? ZIPPER_OVERLAY_MID : ZIPPER_OVERLAY_LOW;
        poseStack.pushPose();
        Map<ModelPart, Boolean> previousVisibility = new IdentityHashMap<>();
        if (disassembledPlayer && model instanceof HumanoidModel<?> humanoid) {
            setVisible(humanoid.head, true, previousVisibility);
            setVisible(humanoid.hat, true, previousVisibility);
            setVisible(humanoid.body, true, previousVisibility);
            setVisible(humanoid.rightArm, true, previousVisibility);
            setVisible(humanoid.leftArm, true, previousVisibility);
            setVisible(humanoid.rightLeg, true, previousVisibility);
            setVisible(humanoid.leftLeg, true, previousVisibility);
            if (model instanceof PlayerModel<?> playerModel) {
                setVisible(playerModel.jacket, true, previousVisibility);
                setVisible(playerModel.rightSleeve, true, previousVisibility);
                setVisible(playerModel.leftSleeve, true, previousVisibility);
                setVisible(playerModel.rightPants, true, previousVisibility);
                setVisible(playerModel.leftPants, true, previousVisibility);
            }
        }
        try {
            model.renderToBuffer(poseStack, buffers.getBuffer(RenderType.entityTranslucent(texture)),
                    packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 0.94F);
        } finally {
            previousVisibility.forEach((part, visible) -> part.visible = visible);
            poseStack.popPose();
        }
    }

    private static void setVisible(ModelPart part, boolean visible, Map<ModelPart, Boolean> previous) {
        if (previous.putIfAbsent(part, part.visible) != null) return;
        part.visible = visible;
        for (ModelPart child : ((AccessModelPart) (Object) part).roundabout$getChildren().values()) {
            setVisible(child, visible, previous);
        }
    }
}
