package net.hydra.jojomod.client.models.cmoon;

import net.minecraft.client.animation.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;

public final class DeimosModelMesh {
    private DeimosModelMesh() {}

    public static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition part0 = mesh.getRoot().addOrReplaceChild("stand", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition part1 = part0.addOrReplaceChild("stand2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 17f, 0f, 0f, 0f, 0f));
        PartDefinition part2 = part1.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -24.15f, 0f, 0f, 0f, 0f));
        PartDefinition part3 = part2.addOrReplaceChild("head2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part3.addOrReplaceChild("cube_0", CubeListBuilder.create().texOffs(0, 1)
                .addBox(-4f, -7.95f, -4f, 8f, 8f, 8f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part3.addOrReplaceChild("cube_1", CubeListBuilder.create().texOffs(0, 17)
                .addBox(-4f, -7.85f, -4f, 8f, 8f, 8f, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part3.addOrReplaceChild("cube_2", CubeListBuilder.create().texOffs(24, 113)
                .addBox(-1f, 0f, 0f, 2f, 0f, 3f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, -8f, -4f, 0.1745329f, 0f, 0f));
        part3.addOrReplaceChild("cube_3", CubeListBuilder.create().texOffs(23, 107)
                .addBox(-2f, 0f, -2f, 2f, 0f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(4f, -8f, 0f, 0f, 0f, 0.1745329f));
        part3.addOrReplaceChild("cube_4", CubeListBuilder.create().texOffs(29, 107)
                .addBox(0f, 0f, -2f, 2f, 0f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-4f, -8f, 0f, 0f, 0f, -0.1745329f));
        part3.addOrReplaceChild("cube_5", CubeListBuilder.create().texOffs(13, 76)
                .addBox(-2f, -1f, 0f, 2f, 2f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-3f, -4f, -4f, -0.0306092f, -0.1718547f, 0.1771698f));
        part3.addOrReplaceChild("cube_6", CubeListBuilder.create().texOffs(13, 76).mirror()
                .addBox(0f, -1f, 0f, 2f, 2f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(3f, -4f, -4f, -0.0306092f, 0.1718547f, -0.1771698f));
        part3.addOrReplaceChild("cube_7", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-1f, 0f, -2f, 2f, 0f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, -8f, 4f, -0.1745329f, 0f, 0f));
        PartDefinition part4 = part1.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -24f, 0f, 0f, 0f, 0f));
        PartDefinition part5 = part4.addOrReplaceChild("body2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part6 = part5.addOrReplaceChild("torso", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part7 = part6.addOrReplaceChild("upper_chest", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition part8 = part7.addOrReplaceChild("upper_chest_only", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part8.addOrReplaceChild("cube_8", CubeListBuilder.create().texOffs(32, 9)
                .addBox(-4f, -6f, -2f, 8f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part8.addOrReplaceChild("cube_9", CubeListBuilder.create().texOffs(0, 33)
                .addBox(-4f, -6f, -2f, 8f, 6f, 4f, new CubeDeformation(0.22f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part8.addOrReplaceChild("cube_10", CubeListBuilder.create().texOffs(64, 68)
                .addBox(0f, 0f, 0f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.5f, -4f, 1.5f, 0.2617994f, 0f, 0f));
        part8.addOrReplaceChild("cube_11", CubeListBuilder.create().texOffs(0, 90)
                .addBox(-4f, -2f, -3f, 8f, 2f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, -3f, -1f, 3.1415927f, 0f, 0f));
        part8.addOrReplaceChild("cube_12", CubeListBuilder.create().texOffs(0, 97)
                .addBox(-1f, -5f, -2.5f, 2f, 1f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part8.addOrReplaceChild("cube_13", CubeListBuilder.create().texOffs(0, 100)
                .addBox(-1f, -2f, -2.5f, 2f, 1f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part8.addOrReplaceChild("cube_14", CubeListBuilder.create().texOffs(0, 102)
                .addBox(-1f, -1f, 0f, 2f, 1f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2f, -3f, -2.5f, 0f, 0f, 1.5707963f));
        part8.addOrReplaceChild("cube_15", CubeListBuilder.create().texOffs(0, 102)
                .addBox(-1f, -4f, 0f, 2f, 1f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2f, -3f, -2.5f, 0f, 0f, 1.5707963f));
        part8.addOrReplaceChild("cube_16", CubeListBuilder.create().texOffs(7, 71).mirror()
                .addBox(-1f, -3f, 0f, 2f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2f, -2f, 2f, 0.2617994f, 0f, 0f));
        part8.addOrReplaceChild("cube_17", CubeListBuilder.create().texOffs(7, 71)
                .addBox(-1f, -3f, 0f, 2f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2f, -2f, 2f, 0.2617994f, 0f, 0f));
        part8.addOrReplaceChild("cube_18", CubeListBuilder.create().texOffs(0, 107)
                .addBox(-5f, -4f, -5f, 9f, 4f, 9f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.5f, -5f, 1.5f, 0.0872665f, 0f, 0f));
        PartDefinition part9 = part7.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4f, -5.25f, 0f, 0f, 0f, 0f));
        PartDefinition part10 = part9.addOrReplaceChild("upper_right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0.1f, 0f, 0f, 0f, 0f));
        part10.addOrReplaceChild("cube_19", CubeListBuilder.create().texOffs(24, 33)
                .addBox(-4f, -0.85f, 0f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part10.addOrReplaceChild("cube_20", CubeListBuilder.create().texOffs(24, 33)
                .addBox(-2f, -3f, 0f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2f, 2.15f, 0f, 0f, -1.5707963f, -3.1415927f));
        part10.addOrReplaceChild("cube_21", CubeListBuilder.create().texOffs(48, 50)
                .addBox(-5f, -0.85f, -2f, 5f, 3f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part10.addOrReplaceChild("cube_22", CubeListBuilder.create().texOffs(64, 62).mirror()
                .addBox(-2f, -3f, 0f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2f, 2.15f, 0f, 0f, -0.8726646f, 0f));
        part10.addOrReplaceChild("cube_23", CubeListBuilder.create().texOffs(64, 62).mirror()
                .addBox(-2f, -3f, 0f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2f, 2.15f, 0f, 0f, 0.6981317f, 0f));
        part10.addOrReplaceChild("cube_24", CubeListBuilder.create().texOffs(64, 57)
                .addBox(-2.5f, -0.5f, -2f, 5f, 1f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.5f, 0.4f, 0f, 0f, 3.1415927f, 0f));
        part10.addOrReplaceChild("cube_25", CubeListBuilder.create().texOffs(0, 76)
                .addBox(-5f, 0.15f, 1f, 2f, 4f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part11 = part9.addOrReplaceChild("lower_right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2f, 5.5f, 0f, 0f, 0f, 0f));
        part11.addOrReplaceChild("cube_26", CubeListBuilder.create().texOffs(0, 43)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part11.addOrReplaceChild("cube_27", CubeListBuilder.create().texOffs(56, 16)
                .addBox(-2f, -0.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part11.addOrReplaceChild("cube_28", CubeListBuilder.create().texOffs(48, 66)
                .addBox(-2.5f, 0.75f, -1f, 1f, 3f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part11.addOrReplaceChild("cube_29", CubeListBuilder.create().texOffs(64, 68)
                .addBox(-0.5f, 0.75f, -2.5f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part11.addOrReplaceChild("cube_30", CubeListBuilder.create().texOffs(64, 68)
                .addBox(-0.5f, 0.75f, 1.5f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part11.addOrReplaceChild("cube_31", CubeListBuilder.create().texOffs(0, 72)
                .addBox(-1f, -1.5f, 1.5f, 2f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part12 = part7.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4f, -5.25f, 0f, 0f, 0f, 0f));
        PartDefinition part13 = part12.addOrReplaceChild("upper_left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part13.addOrReplaceChild("cube_32", CubeListBuilder.create().texOffs(16, 43)
                .addBox(-2f, -3f, 0f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2f, 2.25f, 0f, 0f, -1.5707963f, 3.1415927f));
        part13.addOrReplaceChild("cube_33", CubeListBuilder.create().texOffs(16, 43)
                .addBox(0f, -0.75f, 0f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part13.addOrReplaceChild("cube_34", CubeListBuilder.create().texOffs(56, 9)
                .addBox(0f, -0.75f, -2f, 5f, 3f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part13.addOrReplaceChild("cube_35", CubeListBuilder.create().texOffs(64, 57)
                .addBox(0f, 0f, -2f, 5f, 1f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part13.addOrReplaceChild("cube_36", CubeListBuilder.create().texOffs(64, 62)
                .addBox(-2f, -3f, 0f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2f, 2.25f, 0f, 0f, -0.6981317f, 0f));
        part13.addOrReplaceChild("cube_37", CubeListBuilder.create().texOffs(64, 62)
                .addBox(-2f, -3f, 0f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2f, 2.25f, 0f, 0f, 0.8726646f, 0f));
        part13.addOrReplaceChild("cube_38", CubeListBuilder.create().texOffs(0, 76).mirror()
                .addBox(3f, 0.25f, 1f, 2f, 4f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part14 = part12.addOrReplaceChild("lower_left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2f, 5.5f, 0f, 0f, 0f, 0f));
        part14.addOrReplaceChild("cube_39", CubeListBuilder.create().texOffs(16, 50)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part14.addOrReplaceChild("cube_40", CubeListBuilder.create().texOffs(56, 25)
                .addBox(-2f, -0.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part14.addOrReplaceChild("cube_41", CubeListBuilder.create().texOffs(48, 66)
                .addBox(1.5f, 0.75f, -1f, 1f, 3f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part14.addOrReplaceChild("cube_42", CubeListBuilder.create().texOffs(64, 68)
                .addBox(-0.5f, 0.75f, 1.5f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part14.addOrReplaceChild("cube_43", CubeListBuilder.create().texOffs(64, 68)
                .addBox(-0.5f, 0.75f, -2.5f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part14.addOrReplaceChild("cube_44", CubeListBuilder.create().texOffs(0, 72).mirror()
                .addBox(-1f, -1.5f, 1.5f, 2f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part15 = part6.addOrReplaceChild("lower_chest", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition part16 = part15.addOrReplaceChild("lower_torso", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        part16.addOrReplaceChild("cube_45", CubeListBuilder.create().texOffs(32, 19)
                .addBox(-4f, -6f, -2f, 8f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part16.addOrReplaceChild("cube_46", CubeListBuilder.create().texOffs(32, 29)
                .addBox(-4f, -6f, -2f, 8f, 6f, 4f, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part16.addOrReplaceChild("cube_47", CubeListBuilder.create().texOffs(0, 82)
                .addBox(-4f, -2f, -2f, 8f, 2f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part16.addOrReplaceChild("cube_48", CubeListBuilder.create().texOffs(82, 0)
                .addBox(-1.5f, -6f, -1.5f, 3f, 3f, 3f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part16.addOrReplaceChild("cube_49", CubeListBuilder.create().texOffs(16, 71)
                .addBox(-4f, -2f, 0f, 8f, 4f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, -4.5f, 0f, -0.3490659f, 0f, 0f));
        PartDefinition part17 = part5.addOrReplaceChild("legs", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition part18 = part17.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2f, -1f, 0f, 0f, 0f, 0f));
        PartDefinition part19 = part18.addOrReplaceChild("upper_right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part19.addOrReplaceChild("cube_50", CubeListBuilder.create().texOffs(32, 60)
                .addBox(-2f, 1f, -1.9999f, 4f, 5f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part19.addOrReplaceChild("cube_51", CubeListBuilder.create().texOffs(0, 62)
                .addBox(-2f, 1f, -1.9999f, 4f, 5f, 4f, new CubeDeformation(0.24f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part19.addOrReplaceChild("cube_52", CubeListBuilder.create().texOffs(60, 66)
                .addBox(-0.5f, -2f, -0.5f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.5f, 4f, 2f, 0f, -1.5707963f, 0f));
        part19.addOrReplaceChild("cube_53", CubeListBuilder.create().texOffs(66, 50)
                .addBox(-2.5f, 2f, -1f, 1f, 2f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part20 = part18.addOrReplaceChild("lower_right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        part20.addOrReplaceChild("cube_54", CubeListBuilder.create().texOffs(40, 39)
                .addBox(-2f, -1f, -2f, 4f, 7f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part20.addOrReplaceChild("cube_55", CubeListBuilder.create().texOffs(56, 34)
                .addBox(-2f, -1.0001f, -1.9998f, 4f, 5f, 4f, new CubeDeformation(0.201f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part20.addOrReplaceChild("cube_56", CubeListBuilder.create().texOffs(60, 66)
                .addBox(-2.5f, 0f, -0.5f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part20.addOrReplaceChild("cube_57", CubeListBuilder.create().texOffs(66, 54)
                .addBox(-0.5f, 1f, -2.5f, 1f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part20.addOrReplaceChild("cube_58", CubeListBuilder.create().texOffs(54, 66).mirror()
                .addBox(-1f, 0f, 1.5f, 2f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part21 = part17.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2f, -1f, 0f, 0f, 0f, 0f));
        PartDefinition part22 = part21.addOrReplaceChild("upper_left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part22.addOrReplaceChild("cube_59", CubeListBuilder.create().texOffs(16, 60)
                .addBox(-2f, 1f, -1.9998f, 4f, 5f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part22.addOrReplaceChild("cube_60", CubeListBuilder.create().texOffs(64, 0)
                .addBox(-2f, 1f, -1.9999f, 4f, 5f, 4f, new CubeDeformation(0.241f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part22.addOrReplaceChild("cube_61", CubeListBuilder.create().texOffs(60, 66)
                .addBox(-0.5f, -2f, -0.5f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.5f, 4f, 2f, 0f, -1.5707963f, 0f));
        part22.addOrReplaceChild("cube_62", CubeListBuilder.create().texOffs(66, 50)
                .addBox(1.5f, 2f, -1f, 1f, 2f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part23 = part21.addOrReplaceChild("lower_left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        part23.addOrReplaceChild("cube_63", CubeListBuilder.create().texOffs(24, 39)
                .addBox(-2f, -1f, -2f, 4f, 7f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part23.addOrReplaceChild("cube_64", CubeListBuilder.create().texOffs(48, 57)
                .addBox(-2f, -1f, -1.9999f, 4f, 5f, 4f, new CubeDeformation(0.202f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part23.addOrReplaceChild("cube_65", CubeListBuilder.create().texOffs(60, 66)
                .addBox(1.5f, 0f, -0.5f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part23.addOrReplaceChild("cube_66", CubeListBuilder.create().texOffs(54, 66)
                .addBox(-1f, 0f, 1.5f, 2f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        part23.addOrReplaceChild("cube_67", CubeListBuilder.create().texOffs(66, 54)
                .addBox(-0.5f, 1f, -2.5f, 1f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition part24 = part1.addOrReplaceChild("BAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -17f, -4f, 0f, 0f, 0f));
        PartDefinition part25 = part24.addOrReplaceChild("RightArmBAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-12f, -8f, 1f, 0f, 0f, 0f));
        part25.addOrReplaceChild("cube_68", CubeListBuilder.create().texOffs(32, 50).mirror()
                .addBox(-10.75f, -1.25f, -5f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -1f, -1.5707963f, 0f, 1.5707963f));
        part25.addOrReplaceChild("cube_69", CubeListBuilder.create().texOffs(0, 53)
                .addBox(-10.75f, -2.25f, -5f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -2f, -1.5707963f, 0f, 1.5707963f));
        part25.addOrReplaceChild("cube_70", CubeListBuilder.create().texOffs(0, 72)
                .addBox(-1f, -1f, 0f, 2f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.5f, 0.5f, 1.5707963f, 0f, -1.5707963f));
        part25.addOrReplaceChild("cube_71", CubeListBuilder.create().texOffs(64, 68)
                .addBox(1.5f, -4.25f, -1.75f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(1.5f, -3.5f, -5f, -1.5707963f, 0f, 1.5707963f));
        part25.addOrReplaceChild("cube_72", CubeListBuilder.create().texOffs(64, 68)
                .addBox(1.5f, -4.25f, -1.75f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.5f, -3.5f, -5f, -1.5707963f, 0f, 1.5707963f));
        part25.addOrReplaceChild("cube_73", CubeListBuilder.create().texOffs(56, 43)
                .addBox(-10.75f, -4.25f, -5f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -1f, -1.5707963f, 0f, 1.5707963f));
        part25.addOrReplaceChild("cube_74", CubeListBuilder.create().texOffs(48, 66)
                .addBox(0f, -1.5f, -1f, 1f, 3f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.75f, -4f, -2.25f, -1.5707963f, 0f, 1.5707963f));
        PartDefinition part26 = part24.addOrReplaceChild("RightArmBAM2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-14.5f, -2.75f, 0f, 0f, 0f, 0f));
        part26.addOrReplaceChild("cube_75", CubeListBuilder.create().texOffs(32, 50).mirror()
                .addBox(-5.5f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.25f, 3f, 0f, -1.5707963f, 0f, 1.5707963f));
        part26.addOrReplaceChild("cube_76", CubeListBuilder.create().texOffs(0, 53)
                .addBox(-5.5f, -2.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.25f, 3f, -1f, -1.5707963f, 0f, 1.5707963f));
        part26.addOrReplaceChild("cube_77", CubeListBuilder.create().texOffs(0, 72)
                .addBox(-1f, -1f, 0f, 2f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-1.25f, -0.5f, 1.5f, 1.5707963f, 0f, -1.5707963f));
        part26.addOrReplaceChild("cube_78", CubeListBuilder.create().texOffs(64, 68)
                .addBox(1.5f, -4.25f, -1.75f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-3f, -2.5f, -4f, -1.5707963f, 0f, 1.5707963f));
        part26.addOrReplaceChild("cube_79", CubeListBuilder.create().texOffs(64, 68)
                .addBox(1.5f, -4.25f, -1.75f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(1f, -2.5f, -4f, -1.5707963f, 0f, 1.5707963f));
        part26.addOrReplaceChild("cube_80", CubeListBuilder.create().texOffs(56, 43)
                .addBox(-5.5f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.25f, 3f, 0f, -1.5707963f, 0f, 1.5707963f));
        part26.addOrReplaceChild("cube_81", CubeListBuilder.create().texOffs(48, 66)
                .addBox(-1f, -3f, -1f, 1f, 3f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.25f, -2f, -2.75f, -1.5707963f, 0f, 1.5707963f));
        PartDefinition part27 = part24.addOrReplaceChild("RightArmBAM3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-13.625f, 0.75f, 0f, 0f, 0f, 0f));
        part27.addOrReplaceChild("cube_82", CubeListBuilder.create().texOffs(32, 50).mirror()
                .addBox(0.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.5707963f, 0f, 1.5707963f));
        part27.addOrReplaceChild("cube_83", CubeListBuilder.create().texOffs(0, 53)
                .addBox(0.25f, -2.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, -1f, -1.5707963f, 0f, 1.5707963f));
        part27.addOrReplaceChild("cube_84", CubeListBuilder.create().texOffs(0, 72)
                .addBox(-1f, -1f, 0f, 2f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.125f, 1.75f, 1.5f, 1.5707963f, 0f, -1.5707963f));
        part27.addOrReplaceChild("cube_85", CubeListBuilder.create().texOffs(64, 68)
                .addBox(1.5f, -4.25f, -1.75f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2.125f, -0.25f, -4f, -1.5707963f, 0f, 1.5707963f));
        part27.addOrReplaceChild("cube_86", CubeListBuilder.create().texOffs(64, 68)
                .addBox(1.5f, -4.25f, -1.75f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-1.875f, -0.25f, -4f, -1.5707963f, 0f, 1.5707963f));
        part27.addOrReplaceChild("cube_87", CubeListBuilder.create().texOffs(56, 43)
                .addBox(0.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.5707963f, 0f, 1.5707963f));
        part27.addOrReplaceChild("cube_88", CubeListBuilder.create().texOffs(48, 66)
                .addBox(-1f, -3f, -1f, 1f, 3f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(1.375f, 0.25f, -2.75f, -1.5707963f, 0f, 1.5707963f));
        PartDefinition part28 = part24.addOrReplaceChild("LeftArmBAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(12f, -9f, 0f, 0f, 0f, 0f));
        part28.addOrReplaceChild("cube_89", CubeListBuilder.create().texOffs(32, 50)
                .addBox(-3.25f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0f, -1.5707963f, 0f, -1.5707963f));
        part28.addOrReplaceChild("cube_90", CubeListBuilder.create().texOffs(0, 53).mirror()
                .addBox(-3.25f, -2.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, -1f, -1.5707963f, 0f, -1.5707963f));
        part28.addOrReplaceChild("cube_91", CubeListBuilder.create().texOffs(0, 72)
                .addBox(-1f, -1f, 0f, 2f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(1.75f, -0.5f, 1.5f, 1.5707963f, 0f, -1.5707963f));
        part28.addOrReplaceChild("cube_92", CubeListBuilder.create().texOffs(64, 68)
                .addBox(0f, -3f, -1f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.25f, 0f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        part28.addOrReplaceChild("cube_93", CubeListBuilder.create().texOffs(64, 68)
                .addBox(0f, -3f, -1f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(1.75f, 0f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        part28.addOrReplaceChild("cube_94", CubeListBuilder.create().texOffs(56, 43).mirror()
                .addBox(-3.25f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0f, -1.5707963f, 0f, -1.5707963f));
        part28.addOrReplaceChild("cube_95", CubeListBuilder.create().texOffs(48, 66)
                .addBox(-1f, -3f, -1f, 1f, 3f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -3f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        PartDefinition part29 = part24.addOrReplaceChild("LeftArmBAM4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(14.5f, -2.75f, 0f, 0f, 0f, 0f));
        part29.addOrReplaceChild("cube_96", CubeListBuilder.create().texOffs(32, 50)
                .addBox(1.5f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.25f, 3f, 0f, -1.5707963f, 0f, -1.5707963f));
        part29.addOrReplaceChild("cube_97", CubeListBuilder.create().texOffs(64, 68)
                .addBox(0f, -3f, -1f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-1.75f, 0f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        part29.addOrReplaceChild("cube_98", CubeListBuilder.create().texOffs(64, 68)
                .addBox(0f, -3f, -1f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2.25f, 0f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        part29.addOrReplaceChild("cube_99", CubeListBuilder.create().texOffs(0, 53).mirror()
                .addBox(1.5f, -2.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.25f, 3f, -1f, -1.5707963f, 0f, -1.5707963f));
        part29.addOrReplaceChild("cube_100", CubeListBuilder.create().texOffs(0, 72)
                .addBox(-1f, -1f, 0f, 2f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2.25f, -0.5f, 1.5f, 1.5707963f, 0f, -1.5707963f));
        part29.addOrReplaceChild("cube_101", CubeListBuilder.create().texOffs(56, 43).mirror()
                .addBox(1.5f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.25f, 3f, 0f, -1.5707963f, 0f, -1.5707963f));
        part29.addOrReplaceChild("cube_102", CubeListBuilder.create().texOffs(48, 66)
                .addBox(-1f, -3f, -1f, 1f, 3f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.25f, -3f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        PartDefinition part30 = part24.addOrReplaceChild("LeftArmBAM3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(13.625f, 0.75f, 0f, 0f, 0f, 0f));
        part30.addOrReplaceChild("cube_103", CubeListBuilder.create().texOffs(32, 50)
                .addBox(-4.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.5707963f, 0f, -1.5707963f));
        part30.addOrReplaceChild("cube_104", CubeListBuilder.create().texOffs(64, 68)
                .addBox(0f, -3f, -1f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.875f, 2.25f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        part30.addOrReplaceChild("cube_105", CubeListBuilder.create().texOffs(64, 68)
                .addBox(0f, -3f, -1f, 1f, 3f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(1.125f, 2.25f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        part30.addOrReplaceChild("cube_106", CubeListBuilder.create().texOffs(0, 53).mirror()
                .addBox(-4.25f, -2.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, -1f, -1.5707963f, 0f, -1.5707963f));
        part30.addOrReplaceChild("cube_107", CubeListBuilder.create().texOffs(0, 72)
                .addBox(-1f, -1f, 0f, 2f, 2f, 1f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(1.125f, 1.75f, 1.5f, 1.5707963f, 0f, -1.5707963f));
        part30.addOrReplaceChild("cube_108", CubeListBuilder.create().texOffs(56, 43).mirror()
                .addBox(-4.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.5707963f, 0f, -1.5707963f));
        part30.addOrReplaceChild("cube_109", CubeListBuilder.create().texOffs(48, 66)
                .addBox(-1f, -3f, -1f, 1f, 3f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-1.375f, -0.75f, -2.75f, -1.5707963f, 0f, -1.5707963f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static final AnimationDefinition BARRAGE = AnimationDefinition.Builder.withLength(0.231f).looping()
            .addAnimation("head2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(7.4976236f, 0.1090139f, -2.4976236f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.degreeVec(4.9976236f, 0.1090139f, -2.4976236f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(4.9976236f, -0.1090139f, 2.4976236f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.degreeVec(4.9976236f, -0.1090139f, 2.4976236f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.4142394f, -2.9440481f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, -1.4142394f, -2.9440481f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, -1.4142394f, -2.9440481f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(28.0520845f, 18.1815718f, 76.9132667f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(-77.5541895f, 29.8547565f, 81.6790179f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.degreeVec(-43.9844153f, 29.672482f, 100.9452448f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(28.0520845f, 18.1815718f, 76.9132667f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(38.8100074f, 35.3491094f, 64.0893582f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.degreeVec(38.8100074f, 35.3491094f, 64.0893582f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(28.0520845f, 18.1815718f, 76.9132667f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(-0.5691571f, -3.1141209f, -0.2297039f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.posVec(-0.7437363f, -3.7056334f, -3.5008409f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.posVec(-0.7437363f, -3.7056334f, -1.5008409f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.posVec(-0.5691571f, -3.1141209f, -0.2297039f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(-0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.posVec(-0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(-0.5691571f, -3.1141209f, -0.2297039f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-96.6606725f, -3.4553272f, -27.2988707f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-96.6606725f, -3.4553272f, -27.2988707f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(28.0520845f, -18.1815718f, -76.9132667f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(38.8100074f, -35.3491094f, -64.0893582f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.degreeVec(38.8100074f, -35.3491094f, -64.0893582f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(28.0520845f, -18.1815718f, -76.9132667f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-77.5541895f, -29.8547565f, -81.6790179f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-43.9844153f, -29.672482f, -100.9452448f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(28.0520845f, -18.1815718f, -76.9132667f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(0.5691571f, -3.1141209f, -0.2297039f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.posVec(0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.posVec(0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.posVec(0.5691571f, -3.1141209f, -0.2297039f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(0.7437363f, -3.7056334f, -3.5008409f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.posVec(0.7437363f, -3.7056334f, -1.5008409f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(0.5691571f, -3.1141209f, -0.2297039f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(-96.6606725f, 3.4553272f, 27.2988707f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.degreeVec(-96.6606725f, 3.4553272f, 27.2988707f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.3826834f, 0.9238795f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.4241695f, 2.1954681f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(0.4406689f, -9.9903845f, -2.5385165f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.degreeVec(0.4406689f, -9.9903845f, -2.5385165f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0.4406689f, 9.9903845f, 2.5385165f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.degreeVec(0.4406689f, 9.9903845f, 2.5385165f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.6014116f, -1.9074339f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, -0.6014116f, -1.9074339f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, -0.6014116f, -1.9074339f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(12.6416781f, -7.1510186f, -2.2670798f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.066f, KeyframeAnimations.degreeVec(13.8435902f, -21.4058396f, -7.0999908f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(12.6416781f, 7.1510186f, 2.2670798f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.degreeVec(13.8435902f, 21.4058396f, 7.0999908f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.posVec(1f, 1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 35f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0.0207901f, -9.7505992f, -20.4015144f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(2.5369543f, -10.0994135f, -10.4427751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.5369543f, -10.0994135f, -10.4427751f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                    new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(2.5369543f, -10.0994135f, -10.4427751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(2.5369543f, -10.0994135f, -10.4427751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(4.3303835f, -0.5254319f, -31.8511412f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.5369543f, -10.0994135f, -10.4427751f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(-0.55f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                    new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(2.3650816f, 0.5498209f, -35.4394549f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.3650816f, 0.5498209f, -35.4394549f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.SCALE,
                    new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.11549f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(2.5369543f, 10.0994135f, 10.4427751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.degreeVec(2.5369543f, 10.0994135f, 10.4427751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0.0207901f, 9.7505992f, 20.4015144f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.5369543f, 10.0994135f, 10.4427751f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                    new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.033f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(4.3303835f, 0.5254319f, 31.8511412f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.degreeVec(2.5369543f, 10.0994135f, 10.4427751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(2.5369543f, 10.0994135f, 10.4427751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(4.3303835f, 0.5254319f, 31.8511412f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.SCALE,
                    new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.18149f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.degreeVec(2.3650816f, -0.5498209f, 35.4394549f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0f, KeyframeAnimations.posVec(-8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.posVec(-1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.SCALE,
                    new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.23098f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM))).build();
}
