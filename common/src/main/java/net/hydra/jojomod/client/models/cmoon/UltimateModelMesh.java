package net.hydra.jojomod.client.models.cmoon;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class UltimateModelMesh {
    private UltimateModelMesh() {}

    public static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition stand = root.addOrReplaceChild("stand", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition stand2 = stand.addOrReplaceChild("stand2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 17f, 0f, 0f, 0f, 0f));
        PartDefinition head = stand2.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-0.25f, -24.15f, 0f, 0f, 0f, 0f));
        PartDefinition head2 = head.addOrReplaceChild("head2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.25f, 0f, 2.25f, 0.261799388f, 0f, 0f));
        head2.addOrReplaceChild("cube_0", CubeListBuilder.create().texOffs(0, 0).mirror(false)
                .addBox(-4f, -9.85587f, -7.38074f, 8f, 9f, 8f, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head2.addOrReplaceChild("cube_32", CubeListBuilder.create().texOffs(0, 17).mirror(false)
                .addBox(-4f, -8.75587f, -7.38074f, 8f, 8f, 8f, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head2.addOrReplaceChild("cube_44", CubeListBuilder.create().texOffs(32, 0).mirror(false)
                .addBox(-4f, -1.35587f, -7.38074f, 8f, 1f, 8f, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition bone = head2.addOrReplaceChild("bone", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -4.1853f, 3.00852f, 0.959931089f, 0f, 0f));
        bone.addOrReplaceChild("cube_121", CubeListBuilder.create().texOffs(17, 11).mirror(false)
                .addBox(-2f, -2f, -4f, 1f, 2f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-3f, -9.9147f, 2.99148f, 0.440757595f, -0.072414234f, 0.020439376f));
        bone.addOrReplaceChild("cube_122", CubeListBuilder.create().texOffs(17, 11).mirror(true)
                .addBox(1f, -2f, -4f, 1f, 2f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(3f, -9.9147f, 2.99148f, 0.440757595f, 0.072414234f, -0.020439376f));
        bone.addOrReplaceChild("cube_123", CubeListBuilder.create().texOffs(0, 43).mirror(false)
                .addBox(-2f, -2f, -4f, 1f, 3f, 5f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.75f, -7.9147f, -1.25852f, 0.440757595f, -0.072414234f, 0.020439376f));
        bone.addOrReplaceChild("cube_124", CubeListBuilder.create().texOffs(0, 43).mirror(true)
                .addBox(1f, -2f, -4f, 1f, 3f, 5f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2.75f, -7.9147f, -1.25852f, 0.440757595f, 0.072414234f, -0.020439376f));
        PartDefinition bone4 = head2.addOrReplaceChild("bone4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -10.6f, -6f, -0.392699082f, 0f, 0f));
        bone4.addOrReplaceChild("cube_125", CubeListBuilder.create().texOffs(0, 72).mirror(false)
                .addBox(-4f, -3f, 0f, 8f, 3f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 1f, 0f, -0.392699082f, 0f, 0f));
        bone4.addOrReplaceChild("cube_126", CubeListBuilder.create().texOffs(0, 76).mirror(false)
                .addBox(-4f, 1f, 0f, 8f, 2f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition head3 = head.addOrReplaceChild("head3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.75f, 0f, -0.75f, -2.879793266f, -1.047197551f, 3.141592654f));
        head3.addOrReplaceChild("cube_103", CubeListBuilder.create().texOffs(96, 0).mirror(false)
                .addBox(-4.20096f, -9.81655f, -7.23399f, 8f, 9f, 8f, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head3.addOrReplaceChild("cube_111", CubeListBuilder.create().texOffs(104, 89).mirror(false)
                .addBox(-3.20096f, -5.56655f, -7.73399f, 6f, 5f, 1f, new CubeDeformation(-0.5f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head3.addOrReplaceChild("cube_112", CubeListBuilder.create().texOffs(104, 96).mirror(false)
                .addBox(-3.20096f, -5.56655f, -7.48399f, 6f, 5f, 1f, new CubeDeformation(-0.5f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head3.addOrReplaceChild("cube_105", CubeListBuilder.create().texOffs(96, 17).mirror(false)
                .addBox(-4.20096f, -8.71655f, -7.23399f, 8f, 8f, 8f, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head3.addOrReplaceChild("cube_104", CubeListBuilder.create().texOffs(32, 0).mirror(false)
                .addBox(-4.20096f, -1.31655f, -7.23399f, 8f, 1f, 8f, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition bone2 = head3.addOrReplaceChild("bone2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-0.25f, -4.25f, 3.25f, 0.959931089f, 0f, 0f));
        bone2.addOrReplaceChild("cube_113", CubeListBuilder.create().texOffs(17, 11).mirror(false)
                .addBox(-2f, -2f, -4f, 1f, 2f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-3f, -9.85f, 2.75f, 0.440757595f, -0.072414234f, 0.020439376f));
        bone2.addOrReplaceChild("cube_114", CubeListBuilder.create().texOffs(17, 11).mirror(true)
                .addBox(1f, -2f, -4f, 1f, 2f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(3f, -9.85f, 2.75f, 0.440757595f, 0.072414234f, -0.020439376f));
        bone2.addOrReplaceChild("cube_115", CubeListBuilder.create().texOffs(0, 43).mirror(false)
                .addBox(-2f, -2f, -4f, 1f, 3f, 5f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.75f, -7.85f, -1.5f, 0.440757595f, -0.072414234f, 0.020439376f));
        bone2.addOrReplaceChild("cube_116", CubeListBuilder.create().texOffs(0, 43).mirror(true)
                .addBox(1f, -2f, -4f, 1f, 3f, 5f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2.75f, -7.85f, -1.5f, 0.440757595f, 0.072414234f, -0.020439376f));
        PartDefinition bone8 = head3.addOrReplaceChild("bone8", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-0.25f, -10.6f, -5.75f, -0.392699082f, 0f, 0f));
        bone8.addOrReplaceChild("cube_127", CubeListBuilder.create().texOffs(0, 72).mirror(false)
                .addBox(-4f, -3f, 0f, 8f, 3f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 1f, 0f, -0.392699082f, 0f, 0f));
        bone8.addOrReplaceChild("cube_128", CubeListBuilder.create().texOffs(0, 76).mirror(false)
                .addBox(-4f, 1f, 0f, 8f, 2f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition head4 = head.addOrReplaceChild("head4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.25f, 0f, -0.75f, -2.879793266f, 1.047197551f, -3.141592654f));
        head4.addOrReplaceChild("cube_106", CubeListBuilder.create().texOffs(96, 33).mirror(false)
                .addBox(-3.79904f, -9.81655f, -7.23399f, 8f, 9f, 8f, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head4.addOrReplaceChild("cube_110", CubeListBuilder.create().texOffs(104, 74).mirror(true)
                .addBox(-3.79904f, -7.21655f, -7.48399f, 8f, 7f, 1f, new CubeDeformation(-0.5f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head4.addOrReplaceChild("cube_108", CubeListBuilder.create().texOffs(96, 50).mirror(false)
                .addBox(-3.79904f, -8.71655f, -7.23399f, 8f, 8f, 8f, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        head4.addOrReplaceChild("cube_107", CubeListBuilder.create().texOffs(32, 0).mirror(true)
                .addBox(-3.79904f, -1.31655f, -7.23399f, 8f, 1f, 8f, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition bone3 = head4.addOrReplaceChild("bone3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.25f, -4.25f, 3.25f, 0.959931089f, 0f, 0f));
        bone3.addOrReplaceChild("cube_117", CubeListBuilder.create().texOffs(17, 11).mirror(true)
                .addBox(1f, -2f, -4f, 1f, 2f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(3f, -9.85f, 2.75f, 0.440757595f, 0.072414234f, -0.020439376f));
        bone3.addOrReplaceChild("cube_118", CubeListBuilder.create().texOffs(17, 11).mirror(false)
                .addBox(-2f, -2f, -4f, 1f, 2f, 2f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-3f, -9.85f, 2.75f, 0.440757595f, -0.072414234f, 0.020439376f));
        bone3.addOrReplaceChild("cube_119", CubeListBuilder.create().texOffs(0, 43).mirror(true)
                .addBox(1f, -2f, -4f, 1f, 3f, 5f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(2.75f, -7.85f, -1.5f, 0.440757595f, 0.072414234f, -0.020439376f));
        bone3.addOrReplaceChild("cube_120", CubeListBuilder.create().texOffs(0, 43).mirror(false)
                .addBox(-2f, -2f, -4f, 1f, 3f, 5f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.75f, -7.85f, -1.5f, 0.440757595f, -0.072414234f, 0.020439376f));
        PartDefinition bone10 = head4.addOrReplaceChild("bone10", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.25f, -10.6f, -5.75f, -0.392699082f, 0f, 0f));
        bone10.addOrReplaceChild("cube_129", CubeListBuilder.create().texOffs(0, 72).mirror(true)
                .addBox(-4f, -3f, 0f, 8f, 3f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 1f, 0f, -0.392699082f, 0f, 0f));
        bone10.addOrReplaceChild("cube_130", CubeListBuilder.create().texOffs(0, 76).mirror(true)
                .addBox(-4f, 1f, 0f, 8f, 2f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = stand2.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -24f, 0f, 0f, 0f, 0f));
        PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition torso = body2.addOrReplaceChild("torso", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition upper_chest = torso.addOrReplaceChild("upper_chest", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition upper_chest_only = upper_chest.addOrReplaceChild("upper_chest_only", CubeListBuilder.create(),
                PartPose.offsetAndRotation(11f, 0f, 0f, 0f, 0f, 0f));
        upper_chest_only.addOrReplaceChild("cube_1", CubeListBuilder.create().texOffs(32, 9).mirror(false)
                .addBox(-15f, -6f, -2f, 8f, 6f, 4f, new CubeDeformation(0.5f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_chest_only.addOrReplaceChild("cube_39", CubeListBuilder.create().texOffs(0, 33).mirror(false)
                .addBox(-15f, -6f, -2f, 8f, 6f, 4f, new CubeDeformation(0.72f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition right_side = upper_chest.addOrReplaceChild("right_side", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1f, -6.15f, 0f, 0f, 0f, 0f));
        PartDefinition right_arm = right_side.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, 0.9f, 0f, 0f, 0f, 0.436332313f));
        PartDefinition upper_right_arm = right_arm.addOrReplaceChild("upper_right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(11f, 0.1f, 0f, 0f, 0f, 0f));
        upper_right_arm.addOrReplaceChild("cube_2", CubeListBuilder.create().texOffs(56, 9).mirror(true)
                .addBox(-15f, -0.85f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm.addOrReplaceChild("cube_3", CubeListBuilder.create().texOffs(56, 19).mirror(false)
                .addBox(-15f, -0.85f, -2f, 4f, 5f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm.addOrReplaceChild("cube_40", CubeListBuilder.create().texOffs(56, 46).mirror(false)
                .addBox(-15f, -2.25f, 1f, 4f, 1f, 1f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm.addOrReplaceChild("cube_42", CubeListBuilder.create().texOffs(24, 33).mirror(false)
                .addBox(-18.5f, -0.85f, 1.025f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_right_arm = right_arm.addOrReplaceChild("lower_right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2f, 5.5f, 0f, 0f, 0f, 0f));
        lower_right_arm.addOrReplaceChild("cube_51", CubeListBuilder.create().texOffs(32, 50).mirror(true)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_right_arm.addOrReplaceChild("cube_52", CubeListBuilder.create().texOffs(0, 53).mirror(true)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition right_arm2 = right_side.addOrReplaceChild("right_arm2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3.75f, 0.9f, 2f, 0.610865238f, 0f, 0f));
        PartDefinition upper_right_arm3 = right_arm2.addOrReplaceChild("upper_right_arm3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm3.addOrReplaceChild("cube_53", CubeListBuilder.create().texOffs(56, 9).mirror(true)
                .addBox(-4f, -0.75f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm3.addOrReplaceChild("cube_54", CubeListBuilder.create().texOffs(56, 28).mirror(true)
                .addBox(-4f, -0.75f, -2f, 4f, 5f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm3.addOrReplaceChild("cube_55", CubeListBuilder.create().texOffs(56, 46).mirror(false)
                .addBox(-4f, -2.15f, 1f, 4f, 1f, 1f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm3.addOrReplaceChild("cube_56", CubeListBuilder.create().texOffs(24, 33).mirror(false)
                .addBox(-7.5f, -0.75f, 1.025f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_right_arm2 = right_arm2.addOrReplaceChild("lower_right_arm2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2f, 5.5f, 0f, 0f, 0f, 0f));
        lower_right_arm2.addOrReplaceChild("cube_57", CubeListBuilder.create().texOffs(32, 50).mirror(true)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_right_arm2.addOrReplaceChild("cube_58", CubeListBuilder.create().texOffs(0, 53).mirror(true)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition right_arm3 = right_side.addOrReplaceChild("right_arm3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3.75f, 0.9f, 0f, -0.829031395f, 0f, 0f));
        PartDefinition upper_right_arm4 = right_arm3.addOrReplaceChild("upper_right_arm4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm4.addOrReplaceChild("cube_67", CubeListBuilder.create().texOffs(56, 9).mirror(true)
                .addBox(-4f, -0.75f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm4.addOrReplaceChild("cube_68", CubeListBuilder.create().texOffs(56, 28).mirror(true)
                .addBox(-4f, -0.75f, -2f, 4f, 5f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm4.addOrReplaceChild("cube_69", CubeListBuilder.create().texOffs(56, 46).mirror(false)
                .addBox(-4f, -2.15f, 1f, 4f, 1f, 1f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_arm4.addOrReplaceChild("cube_70", CubeListBuilder.create().texOffs(24, 33).mirror(false)
                .addBox(-7.5f, -0.75f, 1.025f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_right_arm3 = right_arm3.addOrReplaceChild("lower_right_arm3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2f, 5.5f, 0f, 0f, 0f, 0f));
        lower_right_arm3.addOrReplaceChild("cube_71", CubeListBuilder.create().texOffs(32, 50).mirror(true)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_right_arm3.addOrReplaceChild("cube_72", CubeListBuilder.create().texOffs(0, 53).mirror(true)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition left_side = upper_chest.addOrReplaceChild("left_side", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1f, -6.15f, 0f, 0f, 0f, 0f));
        PartDefinition left_arm = left_side.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, 0.9f, 0f, 0f, 0f, -0.436332313f));
        PartDefinition upper_left_arm = left_arm.addOrReplaceChild("upper_left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-11f, 0.1f, 0f, 0f, 0f, 0f));
        upper_left_arm.addOrReplaceChild("cube_33", CubeListBuilder.create().texOffs(56, 9).mirror(false)
                .addBox(11f, -0.85f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm.addOrReplaceChild("cube_5", CubeListBuilder.create().texOffs(56, 28).mirror(false)
                .addBox(11f, -0.85f, -2f, 4f, 5f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm.addOrReplaceChild("cube_41", CubeListBuilder.create().texOffs(56, 46).mirror(true)
                .addBox(11f, -2.25f, 1f, 4f, 1f, 1f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm.addOrReplaceChild("cube_43", CubeListBuilder.create().texOffs(24, 33).mirror(true)
                .addBox(14.5f, -0.85f, 1.025f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_left_arm = left_arm.addOrReplaceChild("lower_left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2f, 5.5f, 0f, 0f, 0f, 0f));
        lower_left_arm.addOrReplaceChild("cube_6", CubeListBuilder.create().texOffs(32, 50).mirror(false)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_left_arm.addOrReplaceChild("cube_27", CubeListBuilder.create().texOffs(0, 53).mirror(false)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition left_arm2 = left_side.addOrReplaceChild("left_arm2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3.75f, 0.9f, 2f, 0.610865238f, 0f, 0f));
        PartDefinition upper_left_arm2 = left_arm2.addOrReplaceChild("upper_left_arm2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm2.addOrReplaceChild("cube_46", CubeListBuilder.create().texOffs(56, 9).mirror(false)
                .addBox(0f, -0.75f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm2.addOrReplaceChild("cube_109", CubeListBuilder.create().texOffs(56, 28).mirror(false)
                .addBox(0f, -0.75f, -2f, 4f, 5f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm2.addOrReplaceChild("cube_47", CubeListBuilder.create().texOffs(56, 46).mirror(true)
                .addBox(0f, -2.15f, 1f, 4f, 1f, 1f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm2.addOrReplaceChild("cube_48", CubeListBuilder.create().texOffs(24, 33).mirror(true)
                .addBox(3.5f, -0.75f, 1.025f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_left_arm2 = left_arm2.addOrReplaceChild("lower_left_arm2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2f, 5.5f, 0f, 0f, 0f, 0f));
        lower_left_arm2.addOrReplaceChild("cube_49", CubeListBuilder.create().texOffs(32, 50).mirror(false)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_left_arm2.addOrReplaceChild("cube_50", CubeListBuilder.create().texOffs(0, 53).mirror(false)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition left_arm3 = left_side.addOrReplaceChild("left_arm3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3.75f, 0.9f, 0f, -0.829031395f, 0f, 0f));
        PartDefinition upper_left_arm3 = left_arm3.addOrReplaceChild("upper_left_arm3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm3.addOrReplaceChild("cube_59", CubeListBuilder.create().texOffs(56, 9).mirror(false)
                .addBox(0f, -0.75f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm3.addOrReplaceChild("cube_60", CubeListBuilder.create().texOffs(56, 28).mirror(false)
                .addBox(0f, -0.75f, -2f, 4f, 5f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm3.addOrReplaceChild("cube_61", CubeListBuilder.create().texOffs(56, 46).mirror(true)
                .addBox(0f, -2.15f, 1f, 4f, 1f, 1f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_arm3.addOrReplaceChild("cube_62", CubeListBuilder.create().texOffs(24, 33).mirror(true)
                .addBox(3.5f, -0.75f, 1.025f, 4f, 6f, 0f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_left_arm3 = left_arm3.addOrReplaceChild("lower_left_arm3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2f, 5.5f, 0f, 0f, 0f, 0f));
        lower_left_arm3.addOrReplaceChild("cube_63", CubeListBuilder.create().texOffs(32, 50).mirror(false)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_left_arm3.addOrReplaceChild("cube_64", CubeListBuilder.create().texOffs(0, 53).mirror(false)
                .addBox(-2f, -0.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0.21f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_chest = torso.addOrReplaceChild("lower_chest", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition lower_torso = lower_chest.addOrReplaceChild("lower_torso", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        lower_torso.addOrReplaceChild("cube_7", CubeListBuilder.create().texOffs(32, 19).mirror(false)
                .addBox(-4f, -6f, -2f, 8f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_torso.addOrReplaceChild("cube_38", CubeListBuilder.create().texOffs(32, 29).mirror(false)
                .addBox(-4f, -6f, -2f, 8f, 6f, 4f, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_torso.addOrReplaceChild("cube_45", CubeListBuilder.create().texOffs(16, 43).mirror(false)
                .addBox(0.025f, -1.05f, -3f, 0f, 3f, 3f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(1f, 0.225f, -2.25f, 0f, -1.178097245f, 0f));
        PartDefinition legs = body2.addOrReplaceChild("legs", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition right_leg = legs.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.25f, -1f, 0f, 0f, 0f, 0f));
        PartDefinition upper_right_leg = right_leg.addOrReplaceChild("upper_right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_leg.addOrReplaceChild("cube_35", CubeListBuilder.create().texOffs(16, 60).mirror(false)
                .addBox(-2f, 1f, -1.9999f, 4f, 5f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_right_leg.addOrReplaceChild("cube_36", CubeListBuilder.create().texOffs(32, 60).mirror(false)
                .addBox(-2f, 1f, -1.9999f, 4f, 5f, 4f, new CubeDeformation(0.44f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_right_leg = right_leg.addOrReplaceChild("lower_right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 7.25f, 0f, 0f, 0f, 0f));
        lower_right_leg.addOrReplaceChild("cube_31", CubeListBuilder.create().texOffs(40, 39).mirror(false)
                .addBox(-2f, -1f, -2f, 4f, 7f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_right_leg.addOrReplaceChild("cube_28", CubeListBuilder.create().texOffs(0, 63).mirror(false)
                .addBox(-2f, 0.9999f, -1.9998f, 4f, 3f, 4f, new CubeDeformation(0.401f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition left_leg = legs.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.25f, -1f, 0f, 0f, 0f, 0f));
        PartDefinition upper_left_leg = left_leg.addOrReplaceChild("upper_left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_leg.addOrReplaceChild("cube_34", CubeListBuilder.create().texOffs(56, 37).mirror(false)
                .addBox(-2f, 1f, -1.9999f, 4f, 5f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        upper_left_leg.addOrReplaceChild("cube_37", CubeListBuilder.create().texOffs(48, 60).mirror(false)
                .addBox(-2f, 1f, -1.9999f, 4f, 5f, 4f, new CubeDeformation(0.44f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition lower_left_leg = left_leg.addOrReplaceChild("lower_left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 7.25f, 0f, 0f, 0f, 0f));
        lower_left_leg.addOrReplaceChild("cube_29", CubeListBuilder.create().texOffs(24, 39).mirror(false)
                .addBox(-2f, -1f, -2f, 4f, 7f, 4f, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        lower_left_leg.addOrReplaceChild("cube_30", CubeListBuilder.create().texOffs(64, 0).mirror(false)
                .addBox(-2f, 0.9999f, -1.9998f, 4f, 3f, 4f, new CubeDeformation(0.401f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition BAM = stand2.addOrReplaceChild("BAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -17f, -4f, 0f, 0f, 0f));
        PartDefinition RightArmBAM = BAM.addOrReplaceChild("RightArmBAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-12f, -8f, 1f, 0f, 0f, 0f));
        RightArmBAM.addOrReplaceChild("cube_8", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(-10.75f, -1.25f, -5f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -1f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM.addOrReplaceChild("cube_9", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(-10.75f, -1.25f, -5f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -2f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM.addOrReplaceChild("cube_10", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(-10.75f, -4.25f, -5f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-2.25f, 7.25f, -1f, -1.570796327f, 0f, 1.570796327f));
        PartDefinition RightArmBAM2 = BAM.addOrReplaceChild("RightArmBAM2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-14.5f, -2.75f, 0f, 0f, 0f, 0f));
        RightArmBAM2.addOrReplaceChild("cube_11", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(-5.5f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.25f, 3f, 0f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM2.addOrReplaceChild("cube_12", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(-5.5f, -1.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.25f, 3f, -1f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM2.addOrReplaceChild("cube_13", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(-5.5f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.25f, 3f, 0f, -1.570796327f, 0f, 1.570796327f));
        PartDefinition RightArmBAM3 = BAM.addOrReplaceChild("RightArmBAM3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-13.625f, 0.75f, 0f, 0f, 0f, 0f));
        RightArmBAM3.addOrReplaceChild("cube_14", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(0.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM3.addOrReplaceChild("cube_15", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(0.25f, -1.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, -1f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM3.addOrReplaceChild("cube_16", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(0.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.570796327f, 0f, 1.570796327f));
        PartDefinition RightArmBAM4 = BAM.addOrReplaceChild("RightArmBAM4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-9.625f, 7.75f, 0f, 0f, 0f, 0f));
        RightArmBAM4.addOrReplaceChild("cube_73", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(0.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM4.addOrReplaceChild("cube_74", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(0.25f, -1.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, -1f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM4.addOrReplaceChild("cube_75", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(0.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.570796327f, 0f, 1.570796327f));
        PartDefinition RightArmBAM5 = BAM.addOrReplaceChild("RightArmBAM5", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-10.625f, -18.25f, 0f, 0f, 0f, 0f));
        RightArmBAM5.addOrReplaceChild("cube_79", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(0.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM5.addOrReplaceChild("cube_80", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(0.25f, -1.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, -1f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM5.addOrReplaceChild("cube_81", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(0.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.570796327f, 0f, 1.570796327f));
        PartDefinition RightArmBAM6 = BAM.addOrReplaceChild("RightArmBAM6", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, -6f, 0f, 0f, 0f, 0f));
        RightArmBAM6.addOrReplaceChild("cube_88", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(-0.75f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.75f, -1.75f, 0f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM6.addOrReplaceChild("cube_89", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(-0.75f, -1.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.75f, -1.75f, -1f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM6.addOrReplaceChild("cube_90", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(-0.75f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.75f, -1.75f, 0f, -1.570796327f, 0f, 1.570796327f));
        PartDefinition RightArmBAM7 = BAM.addOrReplaceChild("RightArmBAM7", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, 1f, 0f, 0f, 0f, 0f));
        RightArmBAM7.addOrReplaceChild("cube_94", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(-0.75f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.75f, -1.75f, 0f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM7.addOrReplaceChild("cube_95", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(-0.75f, -1.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.75f, -1.75f, -1f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM7.addOrReplaceChild("cube_96", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(-0.75f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.75f, -1.75f, 0f, -1.570796327f, 0f, 1.570796327f));
        PartDefinition RightArmBAM8 = BAM.addOrReplaceChild("RightArmBAM8", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.625f, -14.25f, 0f, 0f, 0f, 0f));
        RightArmBAM8.addOrReplaceChild("cube_100", CubeListBuilder.create().texOffs(16, 118).mirror(true)
                .addBox(0.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM8.addOrReplaceChild("cube_101", CubeListBuilder.create().texOffs(0, 112).mirror(false)
                .addBox(0.25f, -1.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, -1f, -1.570796327f, 0f, 1.570796327f));
        RightArmBAM8.addOrReplaceChild("cube_102", CubeListBuilder.create().texOffs(0, 121).mirror(false)
                .addBox(0.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.625f, -0.5f, 0f, -1.570796327f, 0f, 1.570796327f));
        PartDefinition LeftArmBAM = BAM.addOrReplaceChild("LeftArmBAM", CubeListBuilder.create(),
                PartPose.offsetAndRotation(12f, -9f, 0f, 0f, 0f, 0f));
        LeftArmBAM.addOrReplaceChild("cube_17", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-3.25f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM.addOrReplaceChild("cube_18", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-3.25f, -1.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, -1f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM.addOrReplaceChild("cube_19", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-3.25f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0f, -1.570796327f, 0f, -1.570796327f));
        PartDefinition LeftArmBAM2 = BAM.addOrReplaceChild("LeftArmBAM2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(14.5f, -2.75f, 0f, 0f, 0f, 0f));
        LeftArmBAM2.addOrReplaceChild("cube_20", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(1.5f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.25f, 3f, 0f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM2.addOrReplaceChild("cube_21", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(1.5f, -1.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.25f, 3f, -1f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM2.addOrReplaceChild("cube_22", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(1.5f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.25f, 3f, 0f, -1.570796327f, 0f, -1.570796327f));
        PartDefinition LeftArmBAM3 = BAM.addOrReplaceChild("LeftArmBAM3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(13.625f, 0.75f, 0f, 0f, 0f, 0f));
        LeftArmBAM3.addOrReplaceChild("cube_23", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-4.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM3.addOrReplaceChild("cube_24", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-4.25f, -1.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, -1f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM3.addOrReplaceChild("cube_25", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-4.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.570796327f, 0f, -1.570796327f));
        PartDefinition LeftArmBAM4 = BAM.addOrReplaceChild("LeftArmBAM4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(9.625f, 7.75f, 0f, 0f, 0f, 0f));
        LeftArmBAM4.addOrReplaceChild("cube_76", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-4.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM4.addOrReplaceChild("cube_77", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-4.25f, -1.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, -1f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM4.addOrReplaceChild("cube_78", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-4.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.570796327f, 0f, -1.570796327f));
        PartDefinition LeftArmBAM5 = BAM.addOrReplaceChild("LeftArmBAM5", CubeListBuilder.create(),
                PartPose.offsetAndRotation(10.625f, -18.25f, 0f, 0f, 0f, 0f));
        LeftArmBAM5.addOrReplaceChild("cube_82", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-4.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM5.addOrReplaceChild("cube_83", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-4.25f, -1.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, -1f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM5.addOrReplaceChild("cube_84", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-4.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.570796327f, 0f, -1.570796327f));
        PartDefinition LeftArmBAM6 = BAM.addOrReplaceChild("LeftArmBAM6", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, -6f, 0f, 0f, 0f, 0f));
        LeftArmBAM6.addOrReplaceChild("cube_85", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-3.25f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM6.addOrReplaceChild("cube_86", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-3.25f, -1.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, -1f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM6.addOrReplaceChild("cube_87", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-3.25f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0f, -1.570796327f, 0f, -1.570796327f));
        PartDefinition LeftArmBAM7 = BAM.addOrReplaceChild("LeftArmBAM7", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, 1f, 0f, 0f, 0f, 0f));
        LeftArmBAM7.addOrReplaceChild("cube_91", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-3.25f, -1.25f, -2f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM7.addOrReplaceChild("cube_92", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-3.25f, -1.25f, -2f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, -1f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM7.addOrReplaceChild("cube_93", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-3.25f, -4.25f, -2f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(-0.75f, -1.75f, 0f, -1.570796327f, 0f, -1.570796327f));
        PartDefinition LeftArmBAM8 = BAM.addOrReplaceChild("LeftArmBAM8", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.625f, -14.25f, 0f, 0f, 0f, 0f));
        LeftArmBAM8.addOrReplaceChild("cube_97", CubeListBuilder.create().texOffs(16, 118).mirror(false)
                .addBox(-4.25f, -1.25f, -4f, 4f, 6f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM8.addOrReplaceChild("cube_98", CubeListBuilder.create().texOffs(0, 112).mirror(true)
                .addBox(-4.25f, -1.25f, -4f, 4f, 5f, 4f, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, -1f, -1.570796327f, 0f, -1.570796327f));
        LeftArmBAM8.addOrReplaceChild("cube_99", CubeListBuilder.create().texOffs(0, 121).mirror(true)
                .addBox(-4.25f, -4.25f, -4f, 4f, 3f, 4f, new CubeDeformation(0f)),
                PartPose.offsetAndRotation(0.625f, -0.5f, 0f, -1.570796327f, 0f, -1.570796327f));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
