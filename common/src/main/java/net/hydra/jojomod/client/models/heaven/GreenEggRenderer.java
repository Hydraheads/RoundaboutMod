package net.hydra.jojomod.client.models.heaven;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.block.CursedSaplingBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.util.Mth;

public class GreenEggRenderer implements BlockEntityRenderer<CursedSaplingBlockEntity> {
    public GreenEggRenderer(BlockEntityRendererProvider.Context context) {}

    @Override
    public void render(CursedSaplingBlockEntity egg, float partialTick, PoseStack pose,
            MultiBufferSource buffers, int light, int overlay) {
        float scale = egg.babyScale();
        if (scale <= 0 || egg.getLevel() == null) {
            return;
        }
        float time = (egg.getLevel().getGameTime() % 80 + partialTick) * Mth.TWO_PI / 80;
        pose.pushPose();
        pose.translate(0.5, 0.38 + (0.045 - 0.38 + Mth.sin(time) * 0.02) * scale, 0.5);
        pose.scale(scale, -scale, -scale);
        GreenBabyModel.INSTANCE.render(pose, buffers, light, overlay, GreenBabyMesh.EGG, 0);
        pose.popPose();
    }
}
