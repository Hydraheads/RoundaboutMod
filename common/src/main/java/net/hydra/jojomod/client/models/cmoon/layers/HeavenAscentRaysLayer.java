package net.hydra.jojomod.client.models.cmoon.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.event.powers.heaven.HeavenCutsceneState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public final class HeavenAscentRaysLayer extends RenderLayer<CMoonEntity, StandModel<CMoonEntity>> {
    private static final float MODEL_PIXEL = 1.0F / 16;
    private static final float RAY_ORIGIN_Y = 7.5F * MODEL_PIXEL;
    private static final int DIRECTION_COUNT = 12;
    private static final int VARIANTS_PER_DIRECTION = 9;
    private static final int RAY_TICKS = 48;
    private static final float FADE_TICKS = 18;
    private static final float SIZE_MULTIPLIER = 6;
    private static final Beam[][] BEAMS = createBeams();

    private final ModelPart[] torsoPath;

    public HeavenAscentRaysLayer(RenderLayerParent<CMoonEntity, StandModel<CMoonEntity>> parent) {
        super(parent);
        ModelPart root = parent.getModel().root();
        ModelPart stand = root.getChild("stand2");
        ModelPart body = stand.getChild("body");
        ModelPart bodyCenter = body.getChild("body2");
        torsoPath = new ModelPart[]{root, stand, body, bodyCenter, bodyCenter.getChild("torso")};
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffers, int light, CMoonEntity stand, float walk,
            float walkAmount, float partial, float age, float yaw, float pitch) {
        if (!(stand.getUser() instanceof Player player)) {
            return;
        }
        long start = ((HeavenCutsceneState) player).roundabout$getAscentStart();
        if (start >= 0) {
            float elapsed = Math.max(0, player.level().getGameTime() - start) + partial;
            renderRays(pose, buffers.getBuffer(RenderType.lightning()), elapsed);
        }
    }

    private void renderRays(PoseStack pose, VertexConsumer vertices, float time) {
        float reveal = (float) Mth.smoothstep(Mth.clamp(time / FADE_TICKS, 0, 1));
        pose.pushPose();
        for (ModelPart part : torsoPath) {
            part.translateAndRotate(pose);
        }
        pose.translate(0, RAY_ORIGIN_Y, 0);
        pose.scale(MODEL_PIXEL, MODEL_PIXEL, MODEL_PIXEL);
        for (int i = 0; i < BEAMS.length; i++) {
            float staggeredTime = time + i * RAY_TICKS / DIRECTION_COUNT;
            int cycle = Mth.floor(staggeredTime / RAY_TICKS);
            float age = staggeredTime - cycle * RAY_TICKS;
            float blend = (float) Mth.smoothstep(Math.min(age / FADE_TICKS, 1));
            int current = cycle % VARIANTS_PER_DIRECTION;
            int previous = Math.floorMod(current - 1, VARIANTS_PER_DIRECTION);
            drawBeam(pose, vertices, BEAMS[i][previous], reveal * (1 - blend));
            drawBeam(pose, vertices, BEAMS[i][current], reveal * blend);
        }
        pose.popPose();
    }

    private static void drawBeam(PoseStack pose, VertexConsumer vertices, Beam beam, float opacity) {
        int alpha = Math.round(beam.brightness * opacity);
        if (alpha == 0) return;

        pose.pushPose();
        pose.mulPose(beam.direction);
        ray(vertices, pose.last().pose(), beam.length, beam.width, alpha);
        pose.popPose();
    }

    private static Beam[][] createBeams() {
        RandomSource random = RandomSource.create(432L);
        Beam[][] beams = new Beam[DIRECTION_COUNT][VARIANTS_PER_DIRECTION];
        double goldenAngle = Math.PI * (3 - Math.sqrt(5));
        for (int i = 0; i < beams.length; i++) {
            // Spread the directions over the full sphere, including above and below the stand
            float vertical = 1 - 2 * (i + 0.5F) / DIRECTION_COUNT;
            float yaw = (float) (i * goldenAngle);
            float pitch = (float) -Math.asin(vertical);
            for (int variant = 0; variant < VARIANTS_PER_DIRECTION; variant++) {
                Quaternionf direction = Axis.YP.rotation(yaw).rotateX(pitch)
                        .rotateY((random.nextFloat() - 0.5F) * 0.36F)
                        .rotateX((random.nextFloat() - 0.5F) * 0.36F);
                float length = (13 + random.nextFloat() * 16) * SIZE_MULTIPLIER;
                float width = (1.05F + random.nextFloat() * 0.63F) * SIZE_MULTIPLIER;
                beams[i][variant] = new Beam(direction, length, width, 82 + random.nextInt(25));
            }
        }
        return beams;
    }

    private static void ray(VertexConsumer vertices, Matrix4f matrix, float reach, float width, int alpha) {
        float halfSide = width * 0.8660254F;
        float base = -width * 0.5F;
        rayFace(vertices, matrix, reach, alpha, -halfSide, base, halfSide, base);
        rayFace(vertices, matrix, reach, alpha, halfSide, base, 0, width);
        rayFace(vertices, matrix, reach, alpha, 0, width, -halfSide, base);
    }

    private static void rayFace(VertexConsumer vertices, Matrix4f matrix, float reach, int alpha,
            float x1, float y1, float x2, float y2) {
        // The vanilla lightning buffer takes quads, so the first corner is repeated
        vertices.vertex(matrix, 0, 0, 0).color(255, 255, 255, alpha).endVertex();
        vertices.vertex(matrix, x2, y2, reach).color(232, 248, 255, 0).endVertex();
        vertices.vertex(matrix, x1, y1, reach).color(232, 248, 255, 0).endVertex();
        vertices.vertex(matrix, 0, 0, 0).color(255, 255, 255, alpha).endVertex();
    }

    private record Beam(Quaternionf direction, float length, float width, int brightness) {}
}
