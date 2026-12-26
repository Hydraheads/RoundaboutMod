package net.hydra.jojomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersOzonBaby;
import net.hydra.jojomod.util.PressureUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class OzonBabyPressureRenderer {

    public static void renderPressure(LivingEntity entity,
                                      PoseStack matrixStack,
                                      MultiBufferSource bufferSource) {

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;

        if (player == null) return;

        if (((StandUser) player).roundabout$getStandPowers()
                instanceof PowersOzonBaby OB) {

            if (!OB.isPressureVisionActive()) return;

            if (entity == player
                    || !entity.isAlive()
                    || entity instanceof StandEntity
                    || entity.isInvisibleTo(player)
                    || player.distanceToSqr(entity) > 1024) {
                return;
            }

            String text = String.valueOf(
                    PressureUtil.getPressure(entity));

            matrixStack.pushPose();

            float height = entity.getNameTagOffsetY() + 0.275F;

            matrixStack.translate(0, height, 0);
            matrixStack.mulPose(
                    mc.getEntityRenderDispatcher().cameraOrientation());
            matrixStack.scale(-0.025F, -0.025F, 0.025F);

            Font font = mc.font;

            font.drawInBatch(
                    text,
                    -font.width(text) / 2.0F,
                    0,
                    0xFFFFFFFF,
                    false,
                    matrixStack.last().pose(),
                    bufferSource,
                    Font.DisplayMode.NORMAL,
                    0,
                    15728880
            );

            matrixStack.popPose();
        }
    }
}