package net.hydra.jojomod.client.models.heaven;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.Set;

final class GreenBabyFusionArm {
    private static final ResourceLocation INTERIOR = Roundabout.location("textures/entity/heaven/fusion_arm_interior.png");
    private static final GreenBabyFusionArm WIDE = new GreenBabyFusionArm(4);
    private static final GreenBabyFusionArm SLIM = new GreenBabyFusionArm(3);
    private final ModelPart skin;
    private final ModelPart interior;

    private GreenBabyFusionArm(int width) {
        skin = bake(width, false);
        interior = bake(width, true);
    }

    static void render(ModelPart arm, boolean slim, ResourceLocation texture, float angle, PoseStack pose,
            MultiBufferSource buffers, int light) {
        GreenBabyFusionArm model = slim ? SLIM : WIDE;
        pose.pushPose();
        arm.translateAndRotate(pose);
        PartPose initial = arm.getInitialPose();
        pose.translate((4.5F - initial.x) / 16, (3 - initial.y) / 16, -initial.z / 16);
        animate(model.skin, angle);
        animate(model.interior, angle);
        model.skin.render(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(texture)), light, OverlayTexture.NO_OVERLAY);
        model.interior.render(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(INTERIOR)), light, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }

    private static void animate(ModelPart arm, float angle) {
        arm.getChild("front").xRot = -angle;
        arm.getChild("back").xRot = angle;
        arm.getChild("outer").zRot = -angle;
        arm.getChild("inner").zRot = angle;
    }

    private static ModelPart bake(int width, boolean inside) {
        CubeListBuilder arm = CubeListBuilder.create();
        if (inside) {
            arm.texOffs(0, 4).addBox(0.5F, 2, -1, 2, 5, 2)
                    .texOffs(0, 0).addBox(-0.5F, 2, -2, width, 0, 4, new CubeDeformation(0.001F))
                    .texOffs(0, 0).addBox(-0.5F, 6, -2, width, 0, 4, new CubeDeformation(0.001F));
        } else {
            arm.texOffs(32, 48).addBox(-0.5F, -3, -2, width, 5, 4)
                    .texOffs(32, 57).addBox(-0.5F, 6, -2, width, 3, 4);
        }
        MeshDefinition mesh = new MeshDefinition();
        var root = mesh.getRoot().addOrReplaceChild("left_arm", arm, PartPose.ZERO);
        float inset = inside ? 0.025F : 0;
        root.addOrReplaceChild("front", CubeListBuilder.create().texOffs(inside ? 4 : 36, inside ? 0 : 57)
                .addBox(-2, 0, inset, width, 4, 0, Set.of(Direction.NORTH)), PartPose.offset(1.5F, 2, -2));
        root.addOrReplaceChild("back", CubeListBuilder.create().texOffs(inside ? 4 : 36 + width, inside ? 0 : 57)
                .addBox(-2, 0, -inset, width, 4, 0, Set.of(Direction.NORTH)), PartPose.offset(1.5F, 2, 2));
        root.addOrReplaceChild("outer", CubeListBuilder.create().texOffs(inside ? 0 : 32, inside ? -4 : 53)
                .addBox(-inset, 0, -2, 0, 4, 4, Set.of(Direction.EAST)), PartPose.offset(width - 0.5F, 2, 0));
        root.addOrReplaceChild("inner", CubeListBuilder.create().texOffs(inside ? 4 : 32, inside ? -4 : 53)
                .addBox(inside ? 0.005F : 0, -1, -2, 0, 4, 4, Set.of(Direction.WEST)), PartPose.offset(-0.5F, 3, 0));
        int textureSize = inside ? 16 : 64;
        return mesh.getRoot().bake(textureSize, textureSize).getChild("left_arm");
    }
}
