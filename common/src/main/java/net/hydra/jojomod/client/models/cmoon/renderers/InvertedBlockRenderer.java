package net.hydra.jojomod.client.models.cmoon.renderers;

import net.hydra.jojomod.client.models.cmoon.LightCollapseVertices;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hydra.jojomod.util.cmoon.LightCollapse;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.texture.*;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;

public class InvertedBlockRenderer extends EntityRenderer<InvertedBlock> {
    private final BlockRenderDispatcher blocks;

    public InvertedBlockRenderer(EntityRendererProvider.Context c) {
        super(c);
        blocks = c.getBlockRenderDispatcher();
    }

    @Override
    public void render(InvertedBlock e, float yaw, float delta, PoseStack pose, MultiBufferSource buffers, int light) {
        if (e.state().isAir()) return;
        pose.pushPose();
        float age = e.tickCount + delta;
        int mode = e.visualPose();
        if (mode != 6 && !e.isHeavenPlatform()) {
            float pulse = age < 10 ? 1f - (float) Math.sin(age / 10 * Math.PI) * .12f : 1f;
            pose.scale(pulse, 1f / pulse, pulse);
        }
        if (mode > 0 && mode < 5) {
            pose.translate(0, .45, 0);
            pose.mulPose(Axis.YP.rotationDegrees((mode - 1) * 90));
            pose.mulPose(Axis.ZP.rotationDegrees(25));
            pose.translate(0, -.45, 0);
        } else if (mode == 5) {
            pose.mulPose(Axis.YP.rotationDegrees((float) Math.sin(age * .12) * 10));
        }
        pose.translate(-.5, 0, -.5);

        var collapseFrame = new Matrix4f(pose.last().pose());
        MultiBufferSource output = mode == 6 ? type -> new LightCollapseVertices(buffers.getBuffer(type), collapseFrame,
                age / LightCollapse.DURATION, e.structureHeight()) : buffers;
        blocks.renderSingleBlock(e.state(), pose, output, light, OverlayTexture.NO_OVERLAY);
        if (mode == 6 && e.upperState() != null) {
            pose.pushPose();
            pose.translate(0, 1, 0);
            blocks.renderSingleBlock(e.upperState(), pose, output, light, OverlayTexture.NO_OVERLAY);
            pose.popPose();
        }
        pose.popPose();
        super.render(e, yaw, delta, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(InvertedBlock e) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
