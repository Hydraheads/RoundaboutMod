package net.hydra.jojomod.client.models.cmoon.animations;

import net.minecraft.client.animation.*;

public final class ControlAnimations {
    private ControlAnimations() {}

    public static final AnimationDefinition IDLE_2 = clip_idle_2();
    public static final AnimationDefinition COMBO_1 = clip_combo_1();
    public static final AnimationDefinition COMBO_2 = clip_combo_2();
    public static final AnimationDefinition COMBO_3 = clip_combo_3();

    private static AnimationDefinition clip_idle_2() {
        return AnimationDefinition.Builder.withLength(3.0f).looping().addAnimation("stand2", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
                3.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.2372f, -28.8004f, -5.5723f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.5f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(12.5f, -12.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(-57.6896f, -20.3944f, -6.3012f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-34.6787f, 1.8737f, -10.4263f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-87.7803f, -3.4049f, 9.4081f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(-47.8628f, 16.9477f, 1.6706f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_chest", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(-0.0f, 5.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("legs", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(3.3136f, 4.9876f, 4.5632f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_right_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(10.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(-8.8765f, -12.8872f, -5.1099f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(15.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).build();
    }

    private static AnimationDefinition clip_combo_1() {
        return AnimationDefinition.Builder.withLength(0.45833F)
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 30F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(0F, 30F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(5.7686F, 29.8742F, 2.8806F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(5.7686F, 29.8742F, 2.8806F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.posVec(0F, 0F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.posVec(0F, 0F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.posVec(0F, 0F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(7.5F, -30F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(7.5F, -30F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(6.6343F, -30.7994F, 11.5621F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(6.6343F, -30.7994F, 11.5621F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0.4957224307F, 0.1305261922F, -0.1413835636F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.posVec(0F, 0F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -0.25F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.posVec(0F, -0.25F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -12.5F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(0F, -12.5F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-0.2604F, 14.7817F, 0.0425F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-0.2595F, 14.9998F, 0.0464F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-52.6896F, -20.3944F, -6.3012F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-60.2713F, -21.4445F, -5.8295F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-33.4678F, -13.7805F, 4.805F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-33.4678F, -13.7805F, 4.805F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, -1F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.posVec(0F, -1F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-57.5F, -12.5F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-12.6498F, 1.7116F, 1.4954F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-78.2322F, 4.2452F, -19.5621F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-78.2322F, 4.2452F, -19.5621F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-77.7803F, -3.4049F, 9.4081F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-75.2803F, -3.4049F, 9.4081F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-78.876F, -34.8766F, -16.9604F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-81.376F, -34.8766F, -16.9604F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, -1F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.posVec(0F, -1F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -1F, -2F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.posVec(0F, -1F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-59.5551F, 15.7003F, 3.8679F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-61.383F, 14.9888F, 1.3796F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-9.5551F, 8.2003F, 3.8679F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-9.5551F, 8.2003F, 3.8679F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .build();
    }

    private static AnimationDefinition clip_combo_2() {
        return AnimationDefinition.Builder.withLength(0.45833F)
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(5.7686F, 29.8742F, 2.8806F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(6.6343F, -30.7994F, 11.5621F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(6.6343F, -30.7994F, 11.5621F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(19.8F, -32.4396F, -14.8381F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(19.8F, -32.4396F, -14.8381F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.25F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.posVec(0F, -0.25F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.posVec(0.112186051F, 0.2519018856F, -0.5377396186F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.posVec(-0.387813949F, 0.2519018856F, -0.5377396186F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-0.2595F, 14.9998F, 0.0464F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(2.8993F, 14.7787F, 2.6281F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(0.2497F, -54.7411F, 1.1914F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(0.2267F, -50.5214F, 1.057F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-33.4678F, -13.7805F, 4.805F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-29.776F, -13.5685F, 7.4093F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-93.7103F, 21.5407F, 0.0113F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-93.7103F, 21.5407F, 0.0113F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, -1F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.posVec(0F, -1F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -2F, -2F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.posVec(0F, -2F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-78.2322F, 4.2452F, -19.5621F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-82.6757F, 3.7835F, -22.1408F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-4.8003F, 13.0368F, -3.8083F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-4.8003F, 13.0368F, -3.8083F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-81.376F, -34.8766F, -16.9604F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-92.8171F, -36.5108F, -18.1374F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-22.7735F, -0.7468F, -4.2642F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-22.7735F, -0.7468F, -4.2642F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, -1F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.posVec(0F, -1F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -1F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.posVec(0F, -1F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-9.5551F, 8.2003F, 3.8679F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.29167F, KeyframeAnimations.degreeVec(-4.9912F, 6.8217F, 6.086F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.375F, KeyframeAnimations.degreeVec(-70.692F, 7.8465F, 16.3808F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45833F, KeyframeAnimations.degreeVec(-70.692F, 7.8465F, 16.3808F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .build();
    }

    private static AnimationDefinition clip_combo_3() {
        return AnimationDefinition.Builder.withLength(0.45653F)
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 30F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.degreeVec(0F, 30F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.34234F, KeyframeAnimations.degreeVec(5.7686F, 29.8742F, 2.8806F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.41841F, KeyframeAnimations.degreeVec(5.7686F, 29.8742F, 2.8806F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.posVec(0F, 0F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.34234F, KeyframeAnimations.posVec(0F, 0F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.41841F, KeyframeAnimations.posVec(0F, 0F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(19.8F, -32.4396F, -14.8381F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.degreeVec(7.5F, -30F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.34234F, KeyframeAnimations.degreeVec(6.6343F, -30.7994F, 11.5621F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.41841F, KeyframeAnimations.degreeVec(6.6343F, -30.7994F, 11.5621F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(-0.387813949F, 0.2519018856F, -0.5377396186F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.posVec(0F, 0F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.34234F, KeyframeAnimations.posVec(0F, -0.25F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.41841F, KeyframeAnimations.posVec(0F, -0.25F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(0.2267F, -50.5214F, 1.057F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.degreeVec(0F, -12.5F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.34234F, KeyframeAnimations.degreeVec(-0.2604F, 14.7817F, 0.0425F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.41841F, KeyframeAnimations.degreeVec(-0.2595F, 14.9998F, 0.0464F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-93.7103F, 21.5407F, 0.0113F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.degreeVec(-37.7713F, -21.4445F, -5.8295F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.34234F, KeyframeAnimations.degreeVec(-5.9678F, -13.7805F, 4.805F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.41841F, KeyframeAnimations.degreeVec(12.7861F, -14.9408F, 9.8256F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, -2F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.posVec(0F, -1F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-4.8003F, 13.0368F, -3.8083F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.degreeVec(-47.6498F, 1.7116F, 1.4954F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.38037F, KeyframeAnimations.degreeVec(-82.753F, 10.2122F, -54.3514F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45645F, KeyframeAnimations.degreeVec(-89.9996F, 12.5001F, -89.9998F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-22.7735F, -0.7468F, -4.2642F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.degreeVec(-30.2803F, -3.4049F, 9.4081F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.38037F, KeyframeAnimations.degreeVec(-38.876F, -34.8766F, -16.9604F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45645F, KeyframeAnimations.degreeVec(-46.376F, -34.8766F, -16.9604F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                        new Keyframe(0F, KeyframeAnimations.posVec(0F, -1F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.posVec(0F, -1F, 0F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.38037F, KeyframeAnimations.posVec(0F, -1F, -2F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45645F, KeyframeAnimations.posVec(0F, -1F, -1F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0F, KeyframeAnimations.degreeVec(-70.692F, 7.8465F, 16.3808F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.26626F, KeyframeAnimations.degreeVec(-61.383F, 14.9888F, 1.3796F),
                                AnimationChannel.Interpolations.LINEAR),
                        new Keyframe(0.38037F, KeyframeAnimations.degreeVec(-78.5203F, -9.9466F, 96.0805F),
                                AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(0.45645F, KeyframeAnimations.degreeVec(-76.9834F, -29.5021F, 91.595F),
                                AnimationChannel.Interpolations.CATMULLROM)))
                .build();
    }
}
