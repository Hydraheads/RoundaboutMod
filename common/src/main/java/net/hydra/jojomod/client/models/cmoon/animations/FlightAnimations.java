package net.hydra.jojomod.client.models.cmoon.animations;

import net.minecraft.client.animation.*;

public final class FlightAnimations {
    private FlightAnimations() {}

    public static final AnimationDefinition FLOAT = clip_float();
    public static final AnimationDefinition FLOAT_HIT = clip_float_hit();

    private static AnimationDefinition clip_float() {
        return AnimationDefinition.Builder.withLength(3.0f).looping().addAnimation("stand2", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(42.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(42.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
                KeyframeAnimations.posVec(-0.0f, -4.0f, 6.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.posVec(-0.0f, -4.0f, 6.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-39.025f, -9.5767f, -11.5994f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-39.025f, -9.5767f, -11.5994f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.5f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.posVec(-0.0f, 0.5f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("head2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(4.9811f, -0.4352f, 4.9811f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-0.0f, -5.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-0.0f, 12.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-0.0f, -5.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-43.8432f, -29.7621f, -13.7011f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-43.8432f, -29.7621f, -13.7011f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
                3.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(-36.8425f, -10.3f, -33.5437f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(68.6554f, -32.762f, -25.385f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_left_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(-86.3622f, -18.4657f, 29.7471f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_chest", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(27.8609f, -8.8605f, -4.6546f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(27.8609f, -8.8605f, -4.6546f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_torso", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 17.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(-0.0f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(-0.0f, 17.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("legs", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(68.7323f, 7.5207f, 18.5859f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(68.7323f, 7.5207f, 18.5859f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("legs", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 1.0f, 3.5f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.posVec(-0.0f, 1.0f, 3.5f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-32.5f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-25.0f, 22.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.0f,
                KeyframeAnimations.degreeVec(-32.5f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(52.9227f, 6.0681f, 7.9633f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(65.4227f, 6.0681f, 7.9633f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(52.9227f, 6.0681f, 7.9633f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-37.6392f, -21.4908f, -2.3406f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(-46.6817f, -24.9712f, 1.567f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(-37.6392f, -21.4908f, -2.3406f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(27.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5f,
                KeyframeAnimations.degreeVec(35.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0f, KeyframeAnimations.degreeVec(27.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).build();
    }

    private static AnimationDefinition clip_float_hit() {
        return AnimationDefinition.Builder.withLength(0.45833f).addAnimation("stand2", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(42.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("stand2", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -4.0f, 6.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.posVec(-0.0f, -4.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, -4.0f, 4.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-39.025f, -9.5767f, -11.5994f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.5f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.posVec(-0.0f, -0.5f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, -0.5f, -1.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head2", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(-0.0f, 12.5f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-0.0f, 12.5f, 32.5f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("upper_chest", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -5.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(-0.0f, 20.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-0.0f, 20.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-43.8432f, -29.7621f, -13.7011f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(44.847f, 0.3742f, 20.8115f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(44.847f, 0.3742f, 20.8115f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_right_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(-82.4716f, 4.9571f, 0.6542f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-82.4716f, 4.9571f, 0.6542f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(-96.2822f, 6.4661f, 11.8169f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-96.2822f, 6.4661f, 11.8169f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
                AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_left_arm", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(-43.643f, 12.2766f, 12.5684f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-43.643f, 12.2766f, 12.5684f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_chest", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(27.8609f, -8.8605f, -4.6546f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_torso", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 17.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(-0.0f, 25.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-0.0f, 25.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("legs", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(68.7323f, 7.5207f, 18.5859f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
                KeyframeAnimations.posVec(-0.0f, 1.0f, 3.5f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-32.5f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-62.5f, 22.5f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-62.5f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(
                0.0f, KeyframeAnimations.degreeVec(52.9227f, 6.0681f, 7.9633f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(77.9227f, 6.0681f, 7.9633f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(77.9227f, 6.0681f, 7.9633f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
                KeyframeAnimations.degreeVec(-37.6392f, -21.4908f, -2.3406f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(-23.2473f, -23.5412f, -7.2778f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.45833f,
                KeyframeAnimations.degreeVec(-23.2473f, -23.5412f, -7.2778f),
                AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_left_leg", new AnimationChannel(
                AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(27.5f, -0.0f, 0.0f),
                AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.125f,
                KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f),
                AnimationChannel.Interpolations.CATMULLROM))).build();
    }
}
