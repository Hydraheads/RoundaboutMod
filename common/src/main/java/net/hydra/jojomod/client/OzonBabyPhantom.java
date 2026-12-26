package net.hydra.jojomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hydra.jojomod.client.models.stand.OzonBabyModel;
import net.hydra.jojomod.client.models.stand.renderers.OzonBabyRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class OzonBabyPhantom {

    private static ModelPart model;
    private static BlockPos housePos;
    private static ClientLevel phantomLevel;
    private static int remainingTicks;
    private static int visibleTicks = 0;
    private static int appearanceCooldown = 0;
    private static Vec3 phantomPosition;

    public static void setHousePos(BlockPos pos) {
        housePos = pos;
        phantomLevel = Minecraft.getInstance().level;
        remainingTicks = 30;
    }

    public static void clear() {
        housePos = null;
        phantomLevel = null;
        remainingTicks = 0;
        visibleTicks = 0;
        appearanceCooldown = 0;
        phantomPosition = null;
    }

    public static void render(PoseStack poseStack,
                              MultiBufferSource buffer,
                              float partialTick) {

        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null || !mc.player.isAlive()
                || housePos == null || visibleTicks <= 0
                || mc.level != phantomLevel) return;

        if (model == null) {
            model = OzonBabyModel.getTexturedModelData()
                    .bakeRoot().getChild("stand");
        }

        if (phantomPosition == null) {
            return;
        }

        Vec3 playerPos = mc.player.getPosition(partialTick);

        double time = mc.player.tickCount + partialTick;
        double bob = Math.sin(time * 0.08) * 0.15;

        Vec3 phantomPos = phantomPosition.add(0, bob, 0);

        Vec3 cameraPos = mc.gameRenderer
                .getMainCamera().getPosition();

        float yaw = (float) (
                Mth.atan2(
                        playerPos.z - phantomPos.z,
                        playerPos.x - phantomPos.x
                ) * 180.0 / Math.PI
        ) - 90.0F;

        poseStack.pushPose();

        poseStack.translate(
                phantomPos.x - cameraPos.x,
                phantomPos.y - cameraPos.y,
                phantomPos.z - cameraPos.z
        );

        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - yaw));

        poseStack.scale(-0.87F, -0.87F, 0.87F);
        poseStack.translate(0, -1.501, 0);

        model.render(
                poseStack,
                buffer.getBuffer(RenderType.entityTranslucent(
                        OzonBabyRenderer.PART8)),
                15728880,
                OverlayTexture.NO_OVERLAY,
                1.0F, 1.0F, 1.0F, 0.35F//opacidad= 0.35
        );

        poseStack.popPose();
    }
    public static void tick() {
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null
                || !mc.player.isAlive()
                || mc.level != phantomLevel
                || remainingTicks <= 0) {

            clear();
            return;
        }

        remainingTicks--;

        if (visibleTicks > 0) {
            visibleTicks--;
            return;
        }

        if (appearanceCooldown > 0) {
            appearanceCooldown--;
            return;
        }

        if (housePos != null) {
            visibleTicks = 60;
            Vec3 playerPos = mc.player.position();
            Vec3 direction = Vec3.atCenterOf(housePos).subtract(playerPos);

            Vec3 horizontal = new Vec3(
                    direction.x, 0, direction.z
            ).normalize();

            double distance = Math.min(3.0, direction.horizontalDistance());

            phantomPosition = playerPos
                    .add(horizontal.scale(distance))
                    .add(0, 0.8, 0);

            // 15-30 para volver a aparecer
            appearanceCooldown = 100 + mc.player.getRandom().nextInt(301);

            mc.level.playLocalSound(
                    phantomPosition.x,
                    phantomPosition.y,
                    phantomPosition.z,
                    SoundEvents.WITCH_AMBIENT,
                    SoundSource.HOSTILE,
                    0.7F,
                    0.6F,
                    false
            );
        }
    }
}