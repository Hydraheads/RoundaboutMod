package net.hydra.jojomod.client.models.cmoon;

import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;

public final class AuthorModelMesh {
    private AuthorModelMesh() {}

    public static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition g0 = root.addOrReplaceChild("stand", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 7.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g1 = g0.addOrReplaceChild("stand2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 17.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g2 = g1.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, -24.15f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g3 = g2.addOrReplaceChild("head2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g3.addOrReplaceChild("cube_0", CubeListBuilder.create().texOffs(0, 0).mirror(false)
                .addBox(-4.0f, -8.95f, -4.0f, 8.0f, 9.0f, 8.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g3.addOrReplaceChild("cube_44", CubeListBuilder.create().texOffs(33, 0).mirror(false)
                .addBox(-4.0f, 0.05f, -4.0f, 8.0f, 1.0f, 8.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g3.addOrReplaceChild("cube_32", CubeListBuilder.create().texOffs(0, 17).mirror(false)
                .addBox(-4.0f, -7.85f, -4.0f, 8.0f, 8.0f, 8.0f, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g4 = g1.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, -24.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g5 = g4.addOrReplaceChild("body2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g6 = g5.addOrReplaceChild("torso", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g7 = g6.addOrReplaceChild("upper_chest", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 6.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g8 = g7.addOrReplaceChild("upper_chest_only", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g8.addOrReplaceChild("cube_1", CubeListBuilder.create().texOffs(0, 34).mirror(false)
                .addBox(-4.0f, -6.0f, -2.0f, 8.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g8.addOrReplaceChild("cube_39", CubeListBuilder.create().texOffs(0, 46).mirror(false)
                .addBox(-4.0f, -6.0f, -2.0f, 8.0f, 6.0f, 4.0f, new CubeDeformation(0.22f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g9 = g7.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.0f, -5.25f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g10 = g9.addOrReplaceChild("upper_right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 0.1f, 0.0f, -0.0f, -0.0f, 0.0f));
        g10.addOrReplaceChild("cube_2", CubeListBuilder.create().texOffs(28, 69).mirror(false)
                .addBox(-4.0f, -0.85f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g10.addOrReplaceChild("cube_3", CubeListBuilder.create().texOffs(76, 78).mirror(false)
                .addBox(-4.0f, -0.85f, -2.0f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g10.addOrReplaceChild("cube_40", CubeListBuilder.create().texOffs(70, 90).mirror(false)
                .addBox(-4.0f, -2.25f, 1.0f, 4.0f, 1.0f, 1.0f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g10.addOrReplaceChild("cube_42", CubeListBuilder.create().texOffs(61, 87).mirror(false)
                .addBox(-7.5f, -0.85f, 1.025f, 4.0f, 6.0f, 0.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g11 = g9.addOrReplaceChild("lower_right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.0f, 5.5f, 0.0f, -0.0f, -0.0f, 0.0f));
        g11.addOrReplaceChild("cube_4", CubeListBuilder.create().texOffs(69, 16).mirror(false)
                .addBox(-2.0f, -0.25f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g11.addOrReplaceChild("cube_26", CubeListBuilder.create().texOffs(0, 75).mirror(false)
                .addBox(-2.0f, -0.25f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g12 = g7.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.0f, -5.25f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g13 = g12.addOrReplaceChild("upper_left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g13.addOrReplaceChild("cube_33", CubeListBuilder.create().texOffs(12, 69).mirror(false)
                .addBox(0.0f, -0.75f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g13.addOrReplaceChild("cube_5", CubeListBuilder.create().texOffs(60, 74).mirror(false)
                .addBox(0.0f, -0.75f, -2.0f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g13.addOrReplaceChild("cube_41", CubeListBuilder.create().texOffs(70, 90).mirror(true)
                .addBox(0.0f, -2.15f, 1.0f, 4.0f, 1.0f, 1.0f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g13.addOrReplaceChild("cube_43", CubeListBuilder.create().texOffs(61, 87).mirror(true)
                .addBox(3.5f, -0.75f, 1.025f, 4.0f, 6.0f, 0.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g14 = g12.addOrReplaceChild("lower_left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.0f, 5.5f, 0.0f, -0.0f, -0.0f, 0.0f));
        g14.addOrReplaceChild("cube_6", CubeListBuilder.create().texOffs(68, 6).mirror(false)
                .addBox(-2.0f, -0.25f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g14.addOrReplaceChild("cube_27", CubeListBuilder.create().texOffs(74, 36).mirror(false)
                .addBox(-2.0f, -0.25f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g15 = g6.addOrReplaceChild("lower_chest", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 6.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g16 = g15.addOrReplaceChild("lower_torso", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 6.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g16.addOrReplaceChild("cube_7", CubeListBuilder.create().texOffs(34, 39).mirror(false)
                .addBox(-4.0f, -6.0f, -2.0f, 8.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g16.addOrReplaceChild("cube_38", CubeListBuilder.create().texOffs(41, 51).mirror(false)
                .addBox(-4.0f, -6.0f, -2.0f, 8.0f, 6.0f, 4.0f, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g16.addOrReplaceChild("cube_45", CubeListBuilder.create().texOffs(53, 85).mirror(false)
                .addBox(0.025f, -1.05f, -3.0f, 0.0f, 3.0f, 3.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(1.0f, 0.225f, -2.25f, -0.0f, -1.178097245f, 0.0f));
        PartDefinition g17 = g5.addOrReplaceChild("legs", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 12.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g18 = g17.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.0f, -1.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g19 = g18.addOrReplaceChild("upper_right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g19.addOrReplaceChild("cube_35", CubeListBuilder.create().texOffs(72, 57).mirror(false)
                .addBox(-2.0f, 1.0f, -1.9999f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g19.addOrReplaceChild("cube_36", CubeListBuilder.create().texOffs(91, 57).mirror(false)
                .addBox(-2.0f, 1.0f, -1.9999f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.24f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g20 = g18.addOrReplaceChild("lower_right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 7.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g20.addOrReplaceChild("cube_31", CubeListBuilder.create().texOffs(0, 61).mirror(false)
                .addBox(-2.0f, -1.0f, -2.0f, 4.0f, 7.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g20.addOrReplaceChild("cube_28", CubeListBuilder.create().texOffs(71, 26).mirror(false)
                .addBox(-2.0f, 0.9999f, -1.9998f, 4.0f, 3.0f, 4.0f, new CubeDeformation(0.201f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g21 = g17.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.0f, -1.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g22 = g21.addOrReplaceChild("upper_left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g22.addOrReplaceChild("cube_34", CubeListBuilder.create().texOffs(44, 73).mirror(false)
                .addBox(-2.0f, 1.0f, -1.9998f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g22.addOrReplaceChild("cube_37", CubeListBuilder.create().texOffs(25, 57).mirror(false)
                .addBox(-2.0f, 1.0f, -1.9999f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.241f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g23 = g21.addOrReplaceChild("lower_left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, 7.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g23.addOrReplaceChild("cube_29", CubeListBuilder.create().texOffs(60, 62).mirror(false)
                .addBox(-2.0f, -1.0f, -2.0f, 4.0f, 7.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g23.addOrReplaceChild("cube_30", CubeListBuilder.create().texOffs(72, 69).mirror(false)
                .addBox(-2.0f, 1.0f, -1.9999f, 4.0f, 3.0f, 4.0f, new CubeDeformation(0.202f)),
                PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g24 = g1.addOrReplaceChild("BAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0f, -17.0f, -4.0f, -0.0f, -0.0f, 0.0f));
        PartDefinition g25 = g24.addOrReplaceChild("RightArmBAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-12.0f, -8.0f, 1.0f, -0.0f, -0.0f, 0.0f));
        g25.addOrReplaceChild("cube_8", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(-10.75f, -1.25f, -5.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -1.0f, -1.570796327f, -0.0f, 1.570796327f));
        g25.addOrReplaceChild("cube_9", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(-10.75f, -1.25f, -5.0f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -2.0f, -1.570796327f, -0.0f, 1.570796327f));
        g25.addOrReplaceChild("cube_10", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(-10.75f, -4.25f, -5.0f, 4.0f, 3.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -1.0f, -1.570796327f, -0.0f, 1.570796327f));
        PartDefinition g26 = g24.addOrReplaceChild("RightArmBAM2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-14.5f, -2.75f, 0.0f, -0.0f, -0.0f, 0.0f));
        g26.addOrReplaceChild("cube_11", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(-5.5f, -1.25f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.25f, 3.0f, 0.0f, -1.570796327f, -0.0f, 1.570796327f));
        g26.addOrReplaceChild("cube_12", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(-5.5f, -1.25f, -2.0f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.25f, 3.0f, -1.0f, -1.570796327f, -0.0f, 1.570796327f));
        g26.addOrReplaceChild("cube_13", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(-5.5f, -4.25f, -2.0f, 4.0f, 3.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.25f, 3.0f, 0.0f, -1.570796327f, -0.0f, 1.570796327f));
        PartDefinition g27 = g24.addOrReplaceChild("RightArmBAM3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-13.625f, 0.75f, 0.0f, -0.0f, -0.0f, 0.0f));
        g27.addOrReplaceChild("cube_14", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(0.25f, -1.25f, -4.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0.0f, -1.570796327f, -0.0f, 1.570796327f));
        g27.addOrReplaceChild("cube_15", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(0.25f, -1.25f, -4.0f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, -1.0f, -1.570796327f, -0.0f, 1.570796327f));
        g27.addOrReplaceChild("cube_16", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(0.25f, -4.25f, -4.0f, 4.0f, 3.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0.0f, -1.570796327f, -0.0f, 1.570796327f));
        PartDefinition g28 = g24.addOrReplaceChild("LeftArmBAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(12.0f, -9.0f, 0.0f, -0.0f, -0.0f, 0.0f));
        g28.addOrReplaceChild("cube_17", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-3.25f, -1.25f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0.0f, -1.570796327f, -0.0f, -1.570796327f));
        g28.addOrReplaceChild("cube_18", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-3.25f, -1.25f, -2.0f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, -1.0f, -1.570796327f, -0.0f, -1.570796327f));
        g28.addOrReplaceChild("cube_19", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-3.25f, -4.25f, -2.0f, 4.0f, 3.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0.0f, -1.570796327f, -0.0f, -1.570796327f));
        PartDefinition g29 = g24.addOrReplaceChild("LeftArmBAM4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(14.5f, -2.75f, 0.0f, -0.0f, -0.0f, 0.0f));
        g29.addOrReplaceChild("cube_20", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(1.5f, -1.25f, -2.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(-0.25f, 3.0f, 0.0f, -1.570796327f, -0.0f, -1.570796327f));
        g29.addOrReplaceChild("cube_21", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(1.5f, -1.25f, -2.0f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.25f, 3.0f, -1.0f, -1.570796327f, -0.0f, -1.570796327f));
        g29.addOrReplaceChild("cube_22", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(1.5f, -4.25f, -2.0f, 4.0f, 3.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(-0.25f, 3.0f, 0.0f, -1.570796327f, -0.0f, -1.570796327f));
        PartDefinition g30 = g24.addOrReplaceChild("LeftArmBAM3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(13.625f, 0.75f, 0.0f, -0.0f, -0.0f, 0.0f));
        g30.addOrReplaceChild("cube_23", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-4.25f, -1.25f, -4.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0.0f, -1.570796327f, -0.0f, -1.570796327f));
        g30.addOrReplaceChild("cube_24", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-4.25f, -1.25f, -4.0f, 4.0f, 5.0f, 4.0f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, -1.0f, -1.570796327f, -0.0f, -1.570796327f));
        g30.addOrReplaceChild("cube_25", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-4.25f, -4.25f, -4.0f, 4.0f, 3.0f, 4.0f, new CubeDeformation(0.0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0.0f, -1.570796327f, -0.0f, -1.570796327f));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
