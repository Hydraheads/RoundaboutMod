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
        return AnimationDefinition.Builder.withLength(0.45833f).addAnimation("stand2", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
                0.29167f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(6.6343f, -30.7994f, 11.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(6.6343f, -30.7994f, 11.5621f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.0f, -0.25f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.posVec(-0.0f, -0.25f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(12.8993f, 14.7787f, 2.6281f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(12.8993f, 14.7787f, 2.6281f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-60.2713f, -21.4445f, -5.8295f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-33.4678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-33.4678f, -13.7805f, 4.805f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-12.6498f, 1.7116f, 1.4954f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-88.876f, -34.8766f, -16.9604f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-88.876f, -34.8766f, -16.9604f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.0f, -1.0f, -2.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-61.383f, 14.9888f, 1.3796f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("legs", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-0.0f, 17.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-0.0f, 17.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(9.5033f, 11.8847f, 10.4213f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(9.5033f, 11.8847f, 10.4213f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_leg", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-15.409f, -25.6642f, -6.2641f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-15.409f, -25.6642f, -6.2641f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(17.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(17.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .build();
    }

    private static AnimationDefinition clip_combo_2() {
        return AnimationDefinition.Builder.withLength(0.45833f).addAnimation("stand2", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(6.6343f, -30.7994f, 11.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(6.6343f, -30.7994f, 11.5621f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(19.8f, -32.4396f, -14.8381f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(19.8f, -32.4396f, -14.8381f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -0.25f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.posVec(-0.0f, -0.25f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(1.887813949f, -0.748098114f, -0.537739619f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.posVec(1.887813949f, -0.748098114f, -0.537739619f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("upper_chest", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(12.8993f, 14.7787f, 2.6281f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(12.8993f, 14.7787f, 2.6281f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-0.2212f, -54.0857f, 14.0485f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(0.9178f, -51.6894f, 12.9512f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-33.4678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-29.776f, -13.5685f, 7.4093f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-93.7103f, 21.5407f, 0.0113f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-93.7103f, 21.5407f, 0.0113f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.0f, -2.0f, -2.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.posVec(-0.0f, -2.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-82.6757f, 3.7835f, -22.1408f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-88.876f, -34.8766f, -16.9604f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-92.8171f, -36.5108f, -18.1374f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.0f, -1.0f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-4.9912f, 6.8217f, 6.086f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-1.4628f, -45.1838f, -0.5737f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-1.4628f, -45.1838f, -0.5737f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("legs", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 17.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-0.0f, 17.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-3.1058f, -24.7646f, 3.5735f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-3.1058f, -24.7646f, 3.5735f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(9.5033f, 11.8847f, 10.4213f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(9.5033f, 11.8847f, 10.4213f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-26.0906f, 6.4242f, -6.2839f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-26.0906f, 6.4242f, -6.2839f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_right_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(21.9275f, -3.4121f, 3.1531f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(21.9275f, -3.4121f, 3.1531f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-15.409f, -25.6642f, -6.2641f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(-15.409f, -25.6642f, -6.2641f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(13.772f, -21.6722f, -10.8174f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(13.772f, -21.6722f, -10.8174f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(17.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.29167f,
                KeyframeAnimations.degreeVec(17.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(10.4654f, -0.9082f, 2.4952f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(10.4654f, -0.9082f, 2.4952f), AnimationChannel.Interpolations.CATMULLROM)))
                .build();
    }

    private static AnimationDefinition clip_combo_3() {
        return AnimationDefinition.Builder.withLength(0.54167f).addAnimation("stand2", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-8.2652f, 24.7717f, -3.483f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.45833f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(19.8f, -32.4396f, -14.8381f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(22.6619f, -30.6274f, -20.3066f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(22.2246f, -3.4739f, -8.2695f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(24.7246f, -3.4739f, -8.2695f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
                KeyframeAnimations.posVec(1.887813949f, -0.748098114f, -0.537739619f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.posVec(1.0f, -0.25f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-1.027581113f, -0.495722347f, -0.940850723f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.posVec(-1.027581113f, -0.495722347f, -0.940850723f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("upper_chest", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(0.9178f, -51.6894f, 12.9512f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0.9178f, -51.6894f, 12.9512f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(10.0f, 37.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(10.0f, 37.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-93.7103f, 21.5407f, 0.0113f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-96.2103f, 21.5407f, 0.0113f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(37.2523f, -15.7629f, 19.6573f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.degreeVec(37.2523f, -15.7629f, 19.6573f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -2.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.posVec(-0.0f, -2.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(0.1997f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-47.2547f, -5.5223f, -5.0828f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.degreeVec(-47.2547f, -5.5223f, -5.0828f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-21.6102f, -7.4014f, -20.5002f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-50.6443f, 33.1903f, -10.3563f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.degreeVec(-50.6443f, 33.1903f, -10.3563f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-73.1148f, 2.2196f, 1.3835f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-15.0f, -0.0f, 32.5f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.degreeVec(-15.0f, -0.0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-1.4628f, -45.1838f, -0.5737f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(-1.4628f, -45.1838f, -0.5737f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-0.0f, 25.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-0.0f, 25.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("legs", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-3.1058f, -24.7646f, 3.5735f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-3.1058f, -24.7646f, 3.5735f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-0.0f, 15.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-0.0f, 15.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-26.0906f, 6.4242f, -6.2839f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-26.0906f, 6.4242f, -6.2839f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(3.3192f, 14.6364f, 12.9265f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(3.3192f, 14.6364f, 12.9265f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_right_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(21.9275f, -3.4121f, 3.1531f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(21.9275f, -3.4121f, 3.1531f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(12.0869f, -3.2114f, 14.6598f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(12.0869f, -3.2114f, 14.6598f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(13.772f, -21.6722f, -10.8174f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.25f,
                KeyframeAnimations.degreeVec(26.8122f, -13.2551f, -38.6678f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.degreeVec(26.8122f, -13.2551f, -38.6678f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-30.5102f, 20.0651f, -32.3807f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.degreeVec(-30.5102f, 20.0651f, -32.3807f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_leg", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.375f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
                0.41667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0.314291725f, -0.82085896f, -0.476876586f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.54167f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(10.4654f, -0.9082f, 2.4952f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.25f,
                KeyframeAnimations.degreeVec(55.1356f, 13.5156f, -7.2224f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(55.1356f, 13.5156f, -7.2224f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).build();
    }
}
