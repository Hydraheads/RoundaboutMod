package net.hydra.jojomod.client.models.heaven;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class GreenBabyMesh {
    public static final AnimationDefinition CARRY = AnimationDefinition.Builder.withLength(5.33333F)
            .looping()
            .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-37.4096F, -33.5351F, -0.4947F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(23.2108F, 13.8344F, 5.8545F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(0F, 1.46507563F, -1.6892464F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("head2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(19.9629F, -15.8757F, -17.5576F),
                            AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.66667F, KeyframeAnimations.degreeVec(17.7584F, -27.7491F, -13.4168F),
                            AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(5.33333F, KeyframeAnimations.degreeVec(19.9629F, -15.8757F, -17.5576F),
                            AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("Green_Baby2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(176.9819F, -74.2068F, -251.3234F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(24.1485F, -20.7047F, -9.007F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(0F, 1.46507563F, -1.6892464F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-35.753F, 24.2485F, 12.5594F),
                            AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition EGG = AnimationDefinition.Builder.withLength(0F)
            .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-84.2055F, -49.2899F, 61.3861F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("head2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(12.148F, -34.3927F, -6.9326F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("Green_Baby2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-171.4931F, 77.5077F, -184.0123F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("Green_Baby2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(0F, -3.5F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("Green_Baby2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                    new Keyframe(0F, KeyframeAnimations.scaleVec(0.7F, 0.7F, 0.7F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-84.2055F, 49.2899F, -61.3861F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("Torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-25F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(45F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(0F, 1F, -2F),
                            AnimationChannel.Interpolations.LINEAR)))
            .build();

    private GreenBabyMesh() {}

    public static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition greenBaby = mesh.getRoot().addOrReplaceChild("Green_Baby", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, -9F, 0F, 0F, 0F, 0F));
        PartDefinition greenBabyPose = greenBaby.addOrReplaceChild("Green_Baby2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition head = greenBabyPose.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition head2 = head.addOrReplaceChild("head2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition regularHead = head2.addOrReplaceChild("regular_head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        addMouth(regularHead, "mouth0", 0, 0, 32);
        addMouth(regularHead, "mouth1", 0, 0, 44);
        addMouth(regularHead, "mouth2", 24, 32, 44);
        regularHead.addOrReplaceChild("cube_7", CubeListBuilder.create().texOffs(24, 0)
                .addBox(-3F, -6F, -3F, 6F, 6F, 6F, new CubeDeformation(0.15F)),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        regularHead.addOrReplaceChild("cube_6", CubeListBuilder.create().texOffs(0, 8)
                .addBox(0F, -2F, 0F, 0F, 4F, 4F, new CubeDeformation(0F)),
                PartPose.offsetAndRotation(3F, -3F, -1F, 0F, -0.78539816F, 0F));
        regularHead.addOrReplaceChild("cube_11", CubeListBuilder.create().texOffs(0, 8).mirror()
                .addBox(0F, -2F, 0F, 0F, 4F, 4F, new CubeDeformation(0F)),
                PartPose.offsetAndRotation(-3F, -3F, -1F, 0F, 0.78539816F, 0F));
        PartDefinition torso = greenBabyPose.addOrReplaceChild("Torso", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition body = torso.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, 2.5F, 0F, 0F, 0F, 0F));
        body.addOrReplaceChild("cube_0", CubeListBuilder.create().texOffs(8, 12)
                .addBox(-2F, -2.5F, -1F, 4F, 5F, 2F, new CubeDeformation(0F)),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition rightArm = torso.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3F, 0.5F, 0F, 0F, 0F, 0F));
        rightArm.addOrReplaceChild("cube_2", CubeListBuilder.create().texOffs(0, 17)
                .addBox(-1F, -0.5F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition leftArm = torso.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3F, 0.5F, 0F, 0F, 0F, 0F));
        leftArm.addOrReplaceChild("cube_10", CubeListBuilder.create().texOffs(0, 17).mirror()
                .addBox(-1F, -0.5F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition legs = torso.addOrReplaceChild("legs", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, 5F, 0F, 0F, 0F, 0F));
        PartDefinition rightLeg = legs.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1F, 0F, 0F, 0F, 0F, 0F));
        rightLeg.addOrReplaceChild("cube_1", CubeListBuilder.create().texOffs(10, 20)
                .addBox(-1F, 0F, -1F, 2F, 4F, 2F, new CubeDeformation(0F)),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition leftLeg = legs.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1F, 0F, 0F, 0F, 0F, 0F));
        leftLeg.addOrReplaceChild("cube_9", CubeListBuilder.create().texOffs(10, 20).mirror()
                .addBox(-1F, 0F, -1F, 2F, 4F, 2F, new CubeDeformation(0F)),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    private static void addMouth(PartDefinition head, String name, int u, int skinV, int insideV) {
        head.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, skinV)
                .addBox(-3, -6, -3, 6, 6, 6)
                .texOffs(u, insideV).addBox(-3, -6, -3, 6, 6, 6, new CubeDeformation(-0.15F)),
                PartPose.ZERO);
    }
}
