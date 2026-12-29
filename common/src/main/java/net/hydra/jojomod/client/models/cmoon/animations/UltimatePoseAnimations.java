package net.hydra.jojomod.client.models.cmoon.animations;

import net.minecraft.client.animation.*;

public final class UltimatePoseAnimations {
    private UltimatePoseAnimations() {}

    public static final AnimationDefinition[] POSES = {
            pose0(),
            pose1(),
            pose2(),
            pose3(),
            pose4(),
            pose5(),
            pose6(),
            pose7(),
            pose8(),
            pose9(),
            pose10(),
            pose11(),
            pose12(),
            pose13(),
            pose14(),
            pose15(),
            pose16(),
            pose17(),
            pose18(),
            pose19(),
            pose20(),
            pose21(),
            pose22(),
            pose23(),
            pose24(),
            pose25(),
            pose26(),
            pose27(),
            pose28(),
            pose29(),
            pose30(),
            pose31(),
            pose32(),
            pose33(),
            pose34()
    };

    private static AnimationDefinition pose0() {
        var builder = AnimationDefinition.Builder.withLength(6f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3333f, KeyframeAnimations.posVec(0f, 1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.8333f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(0f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.3265f, -2.8631f, -6.9349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.6667f, KeyframeAnimations.degreeVec(-10f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(-22.3265f, -2.8631f, -6.9349f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.8333f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(0f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.3265f, 2.8631f, 6.9349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.8333f, KeyframeAnimations.degreeVec(-10f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(-22.3265f, 2.8631f, 6.9349f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3333f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(24.9791f, 1.0563f, -2.266f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3333f, KeyframeAnimations.degreeVec(30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(24.9791f, 1.0563f, -2.266f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3333f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.66667f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.83333f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(-15f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.3265f, 2.8631f, 6.9349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.66667f, KeyframeAnimations.degreeVec(-10f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(-22.3265f, 2.8631f, 6.9349f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.83333f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(-15f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.3265f, -2.8631f, -6.9349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.66667f, KeyframeAnimations.degreeVec(-10f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(-22.3265f, -2.8631f, -6.9349f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.83333f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(20f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.3265f, 2.8631f, 6.9349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.66667f, KeyframeAnimations.degreeVec(-10f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(-22.3265f, 2.8631f, 6.9349f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.83333f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(20f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.3265f, -2.8631f, -6.9349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.66667f, KeyframeAnimations.degreeVec(-10f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(6f, KeyframeAnimations.degreeVec(-22.3265f, -2.8631f, -6.9349f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose1() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.8f, -0.7f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.8f, -0.7f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0.0108f, 17.1503f, 16.9173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(3.8318f, 16.7293f, 29.9793f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0.0108f, 17.1503f, 16.9173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-105.1184f, -12.2391f, -52.0674f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-105.1184f, -12.2391f, -52.0674f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.3f, -3.2f, -0.3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1.3f, -3.2f, -0.3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-8.9294f, -28.1933f, -101.9753f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-4.8556f, -29.0952f, -110.4611f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-8.9294f, -28.1933f, -101.9753f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-34.8338f, -23.2437f, -13.1887f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-34.8338f, -23.2437f, -13.1887f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-6.2316f, 9.2626f, 25.0706f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(1.2684f, 9.2626f, 25.0706f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-6.2316f, 9.2626f, 25.0706f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-67.8766f, -8.6889f, -13.4369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-77.8766f, -8.6889f, -13.4369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-67.8766f, -8.6889f, -13.4369f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(102.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(102.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.7f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.7f, -2.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.1646f, -46.8229f, -20.2161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-0.3354f, -46.8229f, -20.2161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(2.1646f, -46.8229f, -20.2161f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.3f, -3.2f, -0.3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1.3f, -3.2f, -0.3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-38.4641f, 1.7473f, -103.9398f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-34.8739f, 0.9048f, -110.389f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-38.4641f, 1.7473f, -103.9398f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-34.8338f, -23.2437f, -13.1887f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-34.8338f, -23.2437f, -13.1887f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.8f, -0.7f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.8f, -0.7f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0.0108f, 17.1503f, 16.9173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(3.8318f, 16.7293f, 29.9793f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0.0108f, 17.1503f, 16.9173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-105.1184f, -12.2391f, -52.0674f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-105.1184f, -12.2391f, -52.0674f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.3f, -3.2f, -0.3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1.3f, -3.2f, -0.3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(23.1641f, -5.4917f, -117.7311f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(26.8676f, -5.4397f, -124.6162f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(23.1641f, -5.4917f, -117.7311f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-34.8338f, -23.2437f, -13.1887f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-34.8338f, -23.2437f, -13.1887f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.8f, -0.7f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.8f, -0.7f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0.0108f, 17.1503f, 16.9173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(3.8318f, 16.7293f, 29.9793f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0.0108f, 17.1503f, 16.9173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-105.1184f, -12.2391f, -52.0674f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-105.1184f, -12.2391f, -52.0674f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose2() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(3.9841f, -0.3483f, 4.9879f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.7426f, -0.9205f, 7.3534f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(3.9841f, -0.3483f, 4.9879f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-16.9997f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(3.9841f, 0.3483f, -4.9879f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.7426f, 0.9205f, -7.3534f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(3.9841f, 0.3483f, -4.9879f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-16.9997f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(14.9943f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.4943f, 0f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(14.9943f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(37.4944f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.4993f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-22.4943f, 0f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.4993f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(42.4963f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0.3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-31.9997f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-16.9997f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-31.9997f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-16.9997f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(13.0003f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-16.9997f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(13.0003f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-16.9997f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose3() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("body2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, 25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.5f, 22.5f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(24.3093f, 20.5126f, 27.4319f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(22.5f, 22.5f, 22.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-20f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-20f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.6799f, -2.1002f, 0.6534f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.6799f, -2.1002f, 0.6534f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-16.5397f, -40.2621f, -86.3998f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-24.0397f, -40.2621f, -86.3998f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-16.5397f, -40.2621f, -86.3998f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.5f, 5f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-30f, 5f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.5f, 5f, 12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15f, -20f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(22.5f, -20f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15f, -20f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.5f, -27.5f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-27.5f, -27.5f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.5f, -27.5f, -2.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.6799f, -2.1002f, 0.6534f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.6799f, -2.1002f, 0.6534f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.5f, -22.5f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(4.3093f, -20.5126f, -27.4319f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(2.5f, -22.5f, -22.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.5f, 22.5f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(4.3093f, 20.5126f, 27.4319f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(2.5f, 22.5f, 22.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-20f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-20f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.3201f, -2.1002f, 0.6534f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.3201f, -2.1002f, 0.6534f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(65f, -22.5f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(66.8093f, -20.5126f, -27.4319f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(65f, -22.5f, -22.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.5f, 22.5f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(24.3093f, 20.5126f, 27.4319f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(22.5f, 22.5f, 22.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-20f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-20f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose4() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(17.6254f, -31.2648f, -9.363f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(14.4433f, -29.6657f, -17.8669f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(17.6254f, -31.2648f, -9.363f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15.2207f, 9.656f, 2.6129f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10.2207f, 9.656f, 2.6129f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15.2207f, 9.656f, 2.6129f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-62.6814f, 5.4016f, 13.5265f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-47.6814f, 5.4016f, 13.5265f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-62.6814f, 5.4016f, 13.5265f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7211f, -36.7233f, -7.8409f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-62.9137f, -33.5849f, -16.1773f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-82.7211f, -36.7233f, -7.8409f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, -17.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-19.9777f, -1.1541f, -19.7178f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.5f, 0f, -17.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-76.9659f, 3.3403f, 7.3337f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-90f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.8159f, 5.3549f, 1.6021f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.2356f, 24.3296f, 8.1536f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-34.0642f, 18.1749f, 12.7558f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-43.2356f, 24.3296f, 8.1536f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(70f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(62.4104f, -4.4339f, 2.3133f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(70f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-30.6811f, -12.4751f, 0.2191f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-23.1811f, -12.4751f, 0.2191f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-30.6811f, -12.4751f, 0.2191f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(70f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(59.6735f, 1.8117f, -6.8315f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(70f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.0327f, 23.1661f, -1.7442f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-24.6064f, 41.956f, -5.4498f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.0327f, 23.1661f, -1.7442f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-76.9659f, 3.3403f, 7.3337f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-90f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-30.4661f, 25.5344f, -7.87f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-26.334f, 18.2461f, -7.4569f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-30.4661f, 25.5344f, -7.87f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7211f, -36.7233f, -7.8409f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-62.9137f, -33.5849f, -16.1773f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-82.7211f, -36.7233f, -7.8409f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.3351f, 4.4639f, -34.4384f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(9.772f, 3.625f, -31.2742f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(4.3351f, 4.4639f, -34.4384f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-76.9659f, 3.3403f, 7.3337f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-90f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15.1525f, -10.3474f, 43.0317f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(1.7457f, -11.3966f, 39.989f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15.1525f, -10.3474f, 43.0317f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7211f, -36.7233f, -7.8409f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-62.9137f, -33.5849f, -16.1773f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-82.7211f, -36.7233f, -7.8409f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose5() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(33.8391f, -47.7094f, -25.3786f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(33.8391f, -47.7094f, -25.3786f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(33.8391f, -47.7094f, -25.3786f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-21.2683f, 41.828f, -16.7921f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-21.2683f, 41.828f, -16.7921f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-21.2683f, 41.828f, -16.7921f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-46.1462f, 21.7101f, 37.706f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-55.4056f, 16.2184f, 32.302f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-46.1462f, 21.7101f, 37.706f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-29.4702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-46.9702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-29.4702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5.2363f, 14.0761f, -50.647f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-6.8997f, 5.8274f, -57.3986f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5.2363f, 14.0761f, -50.647f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.0182f, 4.7511f, 11.5752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-46.0015f, 12.0151f, 18.5273f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.0182f, 4.7511f, 11.5752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(1.1069f, -12.4517f, -5.1207f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(1.133f, -17.4507f, -5.2218f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(1.1069f, -12.4517f, -5.1207f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.7843f, -8.9889f, -0.5552f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-37.6926f, 0.4484f, -4.7096f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.7843f, -8.9889f, -0.5552f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(46.6521f, -8.4998f, 12.3182f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(59.1521f, -8.4998f, 12.3182f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(46.6521f, -8.4998f, 12.3182f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -17.5f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-7.8904f, -24.9327f, -11.4235f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -17.5f, -12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(37.9245f, -7.9185f, -6.1268f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5.2363f, 14.0761f, -50.647f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-6.8997f, 5.8274f, -57.3986f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5.2363f, 14.0761f, -50.647f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.0182f, 4.7511f, 11.5752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-46.0015f, 12.0151f, 18.5273f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.0182f, 4.7511f, 11.5752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-46.1462f, 21.7101f, 37.706f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-55.4056f, 16.2184f, 32.302f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-46.1462f, 21.7101f, 37.706f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-29.4702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-46.9702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-29.4702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.25f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5.2363f, 14.0761f, -50.647f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-6.8997f, 5.8274f, -57.3986f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5.2363f, 14.0761f, -50.647f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.0182f, 4.7511f, 11.5752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-46.0015f, 12.0151f, 18.5273f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.0182f, 4.7511f, 11.5752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.25f, -2f, -0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(30.2539f, 26.9847f, 53.1356f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(19.3377f, 23.8782f, 46.0491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(30.2539f, 26.9847f, 53.1356f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-29.4702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-46.9702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-29.4702f, -14.3649f, -23.7036f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose6() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.5f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.5f, 0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(18.5494f, 28.1122f, 18.4835f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.0809f, 35.1917f, 21.396f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(18.5494f, 28.1122f, 18.4835f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 37.5f, 107.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(11.2327f, 36.0165f, 126.1621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 37.5f, 107.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-28.0669f, 11.0687f, -25.8448f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-32.1348f, 22.2349f, -47.4206f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-28.0669f, 11.0687f, -25.8448f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(1f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.7746f, 19.5065f, -122.9956f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(8.0598f, 20.7357f, -130.876f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10.7746f, 19.5065f, -122.9956f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-12.5f, -15f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15.2207f, -9.656f, -2.6129f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(16.1736f, -21.6938f, -6.1191f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15.2207f, -9.656f, -2.6129f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15.2207f, -9.656f, -2.6129f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.2207f, -9.656f, -2.6129f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15.2207f, -9.656f, -2.6129f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.5574f, -19.2154f, 9.5835f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-93.5574f, -19.2154f, 9.5835f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-78.5574f, -19.2154f, 9.5835f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(95.2413f, -17.4313f, -1.5741f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(111.762f, -5.8551f, 3.2505f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(95.2413f, -17.4313f, -1.5741f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -22.5f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.5f, -22.5f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -22.5f, 12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(49.0724f, -8.5372f, 12.3797f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(1f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.7746f, 19.5065f, -122.9956f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(8.0598f, 20.7357f, -130.876f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10.7746f, 19.5065f, -122.9956f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-12.5f, -15f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(6.2932f, 39.3971f, 109.5793f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5.0902f, 26.2062f, 112.9709f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(6.2932f, 39.3971f, 109.5793f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-28.0669f, 11.0687f, -25.8448f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-32.1348f, 22.2349f, -47.4206f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-28.0669f, 11.0687f, -25.8448f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.75f, -2f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1.75f, -2f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(76.9102f, 17.2743f, -133.6561f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(77.8757f, 16.7707f, -145.5423f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(76.9102f, 17.2743f, -133.6561f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-12.5f, -15f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1.49833f, -1.74978f, -0.26021f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.75f, -2f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-1.49833f, -1.74978f, -0.26021f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(76.9231f, 32.6264f, 128.0866f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(81.0265f, 15.3602f, 134.777f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(76.9231f, 32.6264f, 128.0866f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-28.0669f, 11.0687f, -25.8448f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-32.1348f, 22.2349f, -47.4206f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-28.0669f, 11.0687f, -25.8448f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose7() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -125f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -125f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -125f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.25f, -0.5f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.25f, -0.75f, 2.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.25f, -0.5f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-47.6438f, 61.3442f, -33.5982f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-84.6573f, 61.6197f, -74.0275f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-47.6438f, 61.3442f, -33.5982f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15.5041f, 14.4776f, -3.9671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-23.0041f, 14.4776f, -3.9671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15.5041f, 14.4776f, -3.9671f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10.5901f, 12.0066f, 42.5188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 10f, 52.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-55.9276f, 8.5372f, -12.3797f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(49.8946f, -3.0414f, 3.9704f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(56.9527f, -9.3465f, 8.058f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(49.8946f, -3.0414f, 3.9704f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-36.1973f, -10.5479f, -14.0439f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-54.5273f, -28.6658f, -9.7122f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-36.1973f, -10.5479f, -14.0439f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.9264f, 14.6364f, -8.3193f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.0736f, 14.6364f, -8.3193f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.9264f, 14.6364f, -8.3193f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(35f, 0f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(55f, 0f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(35f, 0f, -10f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(14.0453f, -9.0652f, 27.0011f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.079f, -3.3747f, 22.0846f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(14.0453f, -9.0652f, 27.0011f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.1856f, -0.10566f, -0.12996f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.93304f, 0.56184f, 0.61882f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.1856f, -0.10566f, -0.12996f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(143.0451f, -30.1531f, -39.6472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(148.0451f, -30.1531f, -39.6472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(143.0451f, -30.1531f, -39.6472f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(14.0453f, 9.0652f, -27.0011f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.079f, 3.3747f, -22.0846f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(14.0453f, 9.0652f, -27.0011f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.1856f, -0.10566f, -0.12996f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.93304f, 0.56184f, 0.61882f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.1856f, -0.10566f, -0.12996f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(143.0451f, 30.1531f, 39.6472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(148.0451f, 30.1531f, 39.6472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(143.0451f, 30.1531f, 39.6472f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.9462f, 0.02379f, -1.05078f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.9462f, 0.02379f, -1.05078f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(53.9373f, 26.3331f, 13.678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(53.3379f, 8.9317f, 11.7223f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(53.9373f, 26.3331f, 13.678f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 0f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(7.5f, 0f, 2.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10.5901f, 12.0066f, 42.5188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 10f, 52.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-1.817f, -19.9207f, 5.3191f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-11.5414f, -13.1913f, 14.6265f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-1.817f, -19.9207f, 5.3191f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose8() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.25f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.5f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.25f, 0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.2046f, 12.3071f, -10.2377f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(6.946f, 12.4879f, -2.5606f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-2.2046f, 12.3071f, -10.2377f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-10f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-32.639f, 11.1652f, -13.3827f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-22.639f, 11.1652f, -13.3827f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-32.639f, 11.1652f, -13.3827f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15.9362f, -35.2883f, -16.7007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(20.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-95f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-104.5109f, 3.8411f, 14.5108f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-95f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.5f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.25f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(17.4844f, -0.7515f, 2.3844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.4844f, -0.7515f, 2.3844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(17.4844f, -0.7515f, 2.3844f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(14.8774f, -1.936f, 7.2472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(34.8774f, -1.936f, 7.2472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(14.8774f, -1.936f, 7.2472f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-33.3112f, -17.2222f, -3.7172f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-40.8112f, -17.2222f, -3.7172f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-33.3112f, -17.2222f, -3.7172f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(44.7539f, -5.2957f, 5.3184f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(57.2539f, -5.2957f, 5.3184f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(44.7539f, -5.2957f, 5.3184f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(20.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-95f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-104.5109f, 3.8411f, 14.5108f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-95f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-32.639f, 11.1652f, -13.3827f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-23.95f, 4.2888f, 13.5093f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-32.639f, 11.1652f, -13.3827f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15.9362f, -35.2883f, -16.7007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(45.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(20.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(45.4536f, 19.8797f, -2.8711f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-95f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(-104.5109f, 3.8411f, 14.5108f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-95f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(34.3916f, 11.3139f, 9.5626f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(49.265f, 4.1885f, 18.6755f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(34.3916f, 11.3139f, 9.5626f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-15.9362f, -35.2883f, -16.7007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose9() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 70f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 70f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 70f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.75f, 1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.75f, 2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.75f, 1.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(14.2606f, -53.3768f, -8.1398f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.4697f, -54.6766f, 8.7825f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(14.2606f, -53.3768f, -8.1398f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-20.1866f, -9.7606f, 2.1856f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-25.1866f, -9.7606f, 2.1856f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-20.1866f, -9.7606f, 2.1856f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-72.7416f, 2.1866f, -26.723f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-65.0151f, 9.3454f, -24.4738f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-72.7416f, 2.1866f, -26.723f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, 0f, -70f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15.9479f, -7.301f, -93.9759f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.5f, 0f, -70f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.3086f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10.1914f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-2.3086f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-76.1852f, 14.6054f, -45.7212f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-85.3902f, 13.9235f, -22.506f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-76.1852f, 14.6054f, -45.7212f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-7.5f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-2.5f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-17.5f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.5f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.981f, 12.0066f, 10.5901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-19.981f, 12.0066f, 10.5901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-9.981f, 12.0066f, 10.5901f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0.4407f, -9.9904f, -2.5385f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5.4618f, -19.99f, -2.6199f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0.4407f, -9.9904f, -2.5385f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.3086f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10.1914f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-2.3086f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-76.1852f, 14.6054f, -45.7212f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-85.3902f, 13.9235f, -22.506f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-76.1852f, 14.6054f, -45.7212f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-72.7416f, 2.1866f, -26.723f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-65.0151f, 9.3454f, -24.4738f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-72.7416f, 2.1866f, -26.723f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, 0f, -70f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15.9479f, -7.301f, -93.9759f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.5f, 0f, -70f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(62.6914f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(85.1914f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(62.6914f, 16.1706f, -7.9304f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-76.1852f, 14.6054f, -45.7212f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-85.3902f, 13.9235f, -22.506f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-76.1852f, 14.6054f, -45.7212f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-72.7416f, 2.1866f, -26.723f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-65.0151f, 9.3454f, -24.4738f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-72.7416f, 2.1866f, -26.723f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, 0f, -70f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15.9479f, -7.301f, -93.9759f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.5f, 0f, -70f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose10() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1.75f, 0f, -1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-1.75f, 0f, -1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-1.75f, 0f, -1.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.5614f, 39.629f, -3.2189f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.5614f, 39.629f, -3.2189f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-9.5614f, 39.629f, -3.2189f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.25f, -0.25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.7885f, -32.0939f, -6.0153f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(11.7885f, -32.0939f, -6.0153f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.7885f, -32.0939f, -6.0153f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.3453f, 14.767f, -2.664f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-0.3453f, 14.767f, -2.664f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10.3453f, 14.767f, -2.664f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-38.7874f, -7.6311f, -13.1873f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-28.7874f, -7.6311f, -13.1873f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-38.7874f, -7.6311f, -13.1873f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(81.2127f, -54.7376f, -115.9f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(86.0502f, -74.241f, -104.8081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(81.2127f, -54.7376f, -115.9f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.25f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.2918f, -7.4798f, 25.3255f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-18.2713f, -10.7484f, 15.7522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.2918f, -7.4798f, 25.3255f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.75f, 0.25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.75f, 0.25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.75f, 0.25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.3838f, 66.3214f, 57.0103f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.0935f, 53.323f, 72.2636f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.3838f, 66.3214f, 57.0103f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.1207f, -12.4517f, -1.1069f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5.1207f, -12.4517f, -1.1069f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5.1207f, -12.4517f, -1.1069f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-25.5041f, 14.4776f, 6.0329f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-32.1943f, 8.1564f, 10.1517f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-25.5041f, 14.4776f, 6.0329f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(59.1325f, -12.9526f, 7.6308f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20.0954f, -25.7155f, -22.3101f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(9.1369f, -5.9903f, -18.8543f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(20.0954f, -25.7155f, -22.3101f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.5f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(30f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(12.5f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.25f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.2918f, -7.4798f, 25.3255f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-18.2713f, -10.7484f, 15.7522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.2918f, -7.4798f, 25.3255f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.97722f, -0.18322f, 0.24385f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.58458f, -0.40289f, -0.36411f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.97722f, -0.18322f, 0.24385f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-263.627f, 72.3494f, -209.7117f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-216.8728f, 60.0262f, -143.6796f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-263.627f, 72.3494f, -209.7117f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.25f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.2918f, 7.4798f, -25.3255f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-18.2713f, 10.7484f, -15.7522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.2918f, 7.4798f, -25.3255f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.97722f, -0.18322f, 0.24385f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.58458f, -0.40289f, -0.36411f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.97722f, -0.18322f, 0.24385f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-263.627f, -72.3494f, 209.7117f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-216.8728f, -60.0262f, 143.6796f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-263.627f, -72.3494f, 209.7117f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.25f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(50.3422f, -47.9328f, 9.9873f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(70.6508f, -57.2311f, -22.6433f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(50.3422f, -47.9328f, 9.9873f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.75f, 0.25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.75f, 0.25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.75f, 0.25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.3838f, 66.3214f, 57.0103f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.0935f, 53.323f, 72.2636f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.3838f, 66.3214f, 57.0103f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.1112f, -3.0768f, 19.1459f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(38.7803f, -4.6545f, 9.2481f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(28.1112f, -3.0768f, 19.1459f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(81.2127f, -54.7376f, -115.9f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(86.0502f, -74.241f, -104.8081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(81.2127f, -54.7376f, -115.9f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose11() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.6801f, 12.3914f, -1.6575f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-7.6801f, 12.3914f, -1.6575f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.6801f, 12.3914f, -1.6575f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(1.25f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1.25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(14.1896f, -19.1926f, 16.0242f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(19.0569f, -21.8076f, 23.5304f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(14.1896f, -19.1926f, 16.0242f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-132.8369f, -4.9202f, 20.8438f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-120.3369f, -4.9202f, 20.8438f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-132.8369f, -4.9202f, 20.8438f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-69.1115f, -16.4137f, -6.1548f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-85.4535f, -17.8279f, 6.8437f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-69.1115f, -16.4137f, -6.1548f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-169.0871f, 5.5451f, 22.2485f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-160.9341f, 2.3251f, 31.7395f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-169.0871f, 5.5451f, 22.2485f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-71.8741f, -10.518f, -6.7929f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-79.0178f, -17.8855f, -8.2421f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-71.8741f, -10.518f, -6.7929f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.0845f, 7.3855f, 1.3096f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10.3453f, 14.7669f, 2.664f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10.0845f, 7.3855f, 1.3096f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.0239f, 7.4904f, 0.2197f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5.0239f, 7.4904f, 0.2197f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5.0239f, 7.4904f, 0.2197f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-52.0699f, 28.8208f, 4.1435f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-59.2019f, 22.9057f, 16.3949f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-52.0699f, 28.8208f, 4.1435f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(70.975f, -9.5767f, -11.5994f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(86.0285f, -2.0949f, -12.1248f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(70.975f, -9.5767f, -11.5994f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-22.5f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.5f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(34.6589f, -6.6502f, -16.7255f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(54.9301f, -0.5191f, -21.0558f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(34.6589f, -6.6502f, -16.7255f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-211.5871f, 5.5451f, 22.2485f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-200.9341f, 2.3251f, 31.7395f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-211.5871f, 5.5451f, 22.2485f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-71.8741f, -10.518f, -6.7929f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-79.0178f, -17.8855f, -8.2421f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-71.8741f, -10.518f, -6.7929f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-145.6803f, -17.2993f, 22.6151f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-137.4755f, -22.3588f, 19.3291f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-145.6803f, -17.2993f, 22.6151f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-69.1115f, -16.4137f, -6.1548f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-85.4535f, -17.8279f, 6.8437f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-69.1115f, -16.4137f, -6.1548f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-169.0871f, 5.5451f, 22.2485f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-160.9341f, 2.3251f, 31.7395f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-169.0871f, 5.5451f, 22.2485f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-71.8741f, -10.518f, -6.7929f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-79.0178f, -17.8855f, -8.2421f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-71.8741f, -10.518f, -6.7929f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-95.3369f, -4.9202f, 20.8438f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-88.0032f, 2.2115f, 27.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-95.3369f, -4.9202f, 20.8438f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-69.1115f, -16.4137f, -6.1548f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-85.4535f, -17.8279f, 6.8437f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-69.1115f, -16.4137f, -6.1548f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose12() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-1f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-1f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.5f, 12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.5f, 12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(2.5f, 12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.25f, 2.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 1.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15.0229f, -12.8795f, -9.5029f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(3.6073f, -12.6139f, -14.6221f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15.0229f, -12.8795f, -9.5029f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15.1235f, 7.2431f, -1.9515f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-20.1235f, 7.2431f, -1.9515f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15.1235f, 7.2431f, -1.9515f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-170f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-142.7127f, 3.7419f, -6.5045f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-170f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-106.088f, -15.6057f, 21.4867f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-75.4118f, -8.508f, -16.2248f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-106.088f, -15.6057f, 21.4867f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-50.3228f, 17.9032f, -1.18f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-53.6036f, 9.7277f, -23.8432f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-50.3228f, 17.9032f, -1.18f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(8.4987f, 28.8791f, 17.1921f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.11f, 4.9507f, 47.963f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(8.4987f, 28.8791f, 17.1921f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -5f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -10f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -5f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-33.9855f, -17.6606f, 9.54f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-44.1469f, -25.0066f, 16.8321f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-33.9855f, -17.6606f, 9.54f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(52.6891f, 9.8667f, 13.5807f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(70.1891f, 9.8667f, 13.5807f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(52.6891f, 9.8667f, 13.5807f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5f, 10f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 10f, -12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(23.2198f, 18.6217f, -3.806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(38.2198f, 18.6217f, -3.806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(23.2198f, 18.6217f, -3.806f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-55.4069f, 11.7046f, -20.8661f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-55.4029f, 4.6936f, -38.0914f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-55.4069f, 11.7046f, -20.8661f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(8.4987f, 28.8791f, 17.1921f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.11f, 4.9507f, 47.963f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(8.4987f, 28.8791f, 17.1921f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-145f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-142.7127f, 3.7419f, -6.5045f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-145f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-106.088f, -15.6057f, 21.4867f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-75.4118f, -8.508f, -16.2248f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-106.088f, -15.6057f, 21.4867f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-25.7282f, 13.1208f, -2.6945f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-28.7949f, -2.4141f, -26.8254f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-25.7282f, 13.1208f, -2.6945f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(8.4987f, 28.8791f, 17.1921f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.11f, 4.9507f, 47.963f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(8.4987f, 28.8791f, 17.1921f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-115f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-129.4571f, 3.1583f, 6.0049f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-115f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-106.088f, -15.6057f, 21.4867f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-75.4118f, -8.508f, -16.2248f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-106.088f, -15.6057f, 21.4867f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose13() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-10f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.75f, -2.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.25f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.75f, -2.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.2939f, -16.6657f, -5.4161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(39.7201f, -21.527f, -16.0631f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(28.2939f, -16.6657f, -5.4161f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20.1587f, 7.0453f, 2.5781f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(32.6587f, 7.0453f, 2.5781f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(20.1587f, 7.0453f, 2.5781f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5.8447f, -11.0687f, 53.0668f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10.561f, -13.6846f, 45.3371f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5.8447f, -11.0687f, 53.0668f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.0634f, -6.7371f, -7.407f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-60.7489f, 9.8673f, -35.4551f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.0634f, -6.7371f, -7.407f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.4244f, -16.4927f, -45.1372f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-28.1487f, -10.8398f, -33.6571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10.4244f, -16.4927f, -45.1372f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-54.5868f, 8.1778f, 5.7751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-67.8025f, -1.9049f, 31.4327f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-54.5868f, 8.1778f, 5.7751f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.8789f, 33.6921f, 10.5654f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-51.8337f, 29.8128f, 6.854f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-39.8789f, 33.6921f, 10.5654f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(79.3724f, -19.6835f, 3.6165f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(91.4748f, -19.6835f, 3.6165f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(79.3724f, -19.6835f, 3.6165f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.9518f, -17.0333f, -5.7928f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-25.4518f, -17.0333f, -5.7928f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.9518f, -17.0333f, -5.7928f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(40.916f, 1.6773f, -17.8879f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(55.6714f, 7.8788f, -22.1228f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(40.916f, 1.6773f, -17.8879f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.4244f, -16.4927f, -45.1372f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-28.1487f, -10.8398f, -33.6571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10.4244f, -16.4927f, -45.1372f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-54.5868f, 8.1778f, 5.7751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-67.8025f, -1.9049f, 31.4327f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-54.5868f, 8.1778f, 5.7751f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5.8447f, -11.0687f, 53.0668f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10.561f, -13.6846f, 45.3371f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5.8447f, -11.0687f, 53.0668f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.0634f, -6.7371f, -7.407f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-60.7489f, 9.8673f, -35.4551f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.0634f, -6.7371f, -7.407f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(61.1111f, -10.7246f, -62.1485f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(37.5876f, -13.8559f, -48.7027f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(61.1111f, -10.7246f, -62.1485f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-54.5868f, 8.1778f, 5.7751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-67.8025f, -1.9049f, 31.4327f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-54.5868f, 8.1778f, 5.7751f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(69.9365f, -18.3906f, 69.5188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(83.2605f, 7.9345f, 64.9169f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(69.9365f, -18.3906f, 69.5188f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.0634f, -6.7371f, -7.407f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-60.7489f, 9.8673f, -35.4551f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.0634f, -6.7371f, -7.407f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose14() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, -0.5f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, -0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15f, 0f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15f, 0f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15f, 0f, -12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5f, -2.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-10f, -2.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5f, -2.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.5f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-47.5f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.5f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-77.4861f, -7.4174f, -82.6214f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-79.7824f, 12.1521f, -91.3104f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-77.4861f, -7.4174f, -82.6214f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5424f, 12.9309f, -15.0573f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-17.5424f, 12.9309f, -15.0573f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5424f, 12.9309f, -15.0573f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-50.3511f, -31.2695f, 60.6789f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-41.0446f, -23.3844f, 67.6124f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-50.3511f, -31.2695f, 60.6789f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.0631f, -4.9809f, 5.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(4.5631f, -4.9809f, 5.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(2.0631f, -4.9809f, 5.019f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.25f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.25f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.25f, 0f, 0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.5f, 0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.5f, 0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.5f, 0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-0.8805f, -9.9616f, 5.0767f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-13.3805f, -9.9616f, 5.0767f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-0.8805f, -9.9616f, 5.0767f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(19.8423f, 2.5587f, -7.0524f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(29.8423f, 2.5587f, -7.0524f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(19.8423f, 2.5587f, -7.0524f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5f, -17.5f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-17.5f, -17.5f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5f, -17.5f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5424f, 12.9309f, -15.0573f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-17.5424f, 12.9309f, -15.0573f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5424f, 12.9309f, -15.0573f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-50.3511f, -31.2695f, 60.6789f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-41.0446f, -23.3844f, 67.6124f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-50.3511f, -31.2695f, 60.6789f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-80.6749f, 3.959f, -4.1891f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-85.9866f, 10.4087f, 4.3165f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-80.6749f, 3.959f, -4.1891f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-77.4861f, -7.4174f, -82.6214f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-79.7824f, 12.1521f, -91.3104f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-77.4861f, -7.4174f, -82.6214f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(66.798f, 23.6581f, -32.8776f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(55.6602f, 14.5639f, -32.9997f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(66.798f, 23.6581f, -32.8776f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-50.3511f, -31.2695f, 60.6789f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-41.0446f, -23.3844f, 67.6124f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-50.3511f, -31.2695f, 60.6789f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(43.4583f, 44.7485f, 73.9732f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(32.7878f, 52.614f, 70.95f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(43.4583f, 44.7485f, 73.9732f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-77.4861f, -7.4174f, -82.6214f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-79.7824f, 12.1521f, -91.3104f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-77.4861f, -7.4174f, -82.6214f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose15() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 1.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(9.9907f, -0.434f, 2.4621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-10f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.5f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(12.5f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-89.4399f, -15.0111f, -87.7043f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-89.4586f, -2.5116f, -87.583f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-89.4399f, -15.0111f, -87.7043f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15.3047f, -25.0521f, -26.6012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-18.8878f, -17.3316f, -17.9343f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15.3047f, -25.0521f, -26.6012f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-104.9685f, -25.2519f, 78.7335f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-106.0765f, -32.4795f, 81.024f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-104.9685f, -25.2519f, 78.7335f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(8.1339f, 17.2257f, 10.4749f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(13.1339f, 17.2257f, 10.4749f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(8.1339f, 17.2257f, 10.4749f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-1f, 0f, 1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-1f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.5f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.25f, 0.5f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0.5f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-17.5f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.4539f, 1.0809f, -4.882f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(37.4539f, 1.0809f, -4.882f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(12.4539f, 1.0809f, -4.882f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-40.154f, -40.1016f, -5.6037f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-45.154f, -40.1016f, -5.6037f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-40.154f, -40.1016f, -5.6037f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(71.5093f, -11.0006f, 10.2608f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(84.1517f, -6.091f, 9.3033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(71.5093f, -11.0006f, 10.2608f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-45.4669f, -29.5237f, -69.5501f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-47.1244f, -21.3501f, -66.4601f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-45.4669f, -29.5237f, -69.5501f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-104.9685f, -25.2519f, 78.7335f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-106.0765f, -32.4795f, 81.024f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-104.9685f, -25.2519f, 78.7335f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-2f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-2f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-6.8721f, 43.633f, 57.3617f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-18.9803f, 43.8793f, 52.1623f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-6.8721f, 43.633f, 57.3617f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-89.4399f, -15.0111f, -87.7043f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-89.4586f, -2.5116f, -87.583f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-89.4399f, -15.0111f, -87.7043f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(14.3271f, -16.0468f, -26.4871f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.1055f, -12.6921f, -19.5611f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(14.3271f, -16.0468f, -26.4871f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-104.9685f, -25.2519f, 78.7335f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-106.0765f, -32.4795f, 81.024f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-104.9685f, -25.2519f, 78.7335f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(55.1015f, 15.0546f, 2.752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(46.7722f, 12.6466f, 6.6182f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(55.1015f, 15.0546f, 2.752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-89.4399f, -15.0111f, -87.7043f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-89.4586f, -2.5116f, -87.583f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-89.4399f, -15.0111f, -87.7043f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose16() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-1f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-1f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(9.1305f, -34.6575f, -5.2221f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(9.1305f, -34.6575f, -5.2221f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(9.1305f, -34.6575f, -5.2221f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.25f, 0f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(8.4154f, 32.9001f, -2.9327f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(3.4154f, 32.9001f, -2.9327f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(8.4154f, 32.9001f, -2.9327f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.5f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-32.5f, 0f, 27.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-39.5686f, -6.4087f, 19.8074f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-32.5f, 0f, 27.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-49.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-69.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-49.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, -0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5929f, -14.4672f, -75.3039f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-8.0479f, -3.2068f, -66.6906f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5929f, -14.4672f, -75.3039f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70f, -42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-83.4426f, -32.5744f, 1.5413f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70f, -42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.9161f, -1.2988f, -7.3873f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-10.0297f, -8.6858f, -6.0844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-9.9161f, -1.2988f, -7.3873f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.75f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.75f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.75f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.9161f, -1.2988f, -7.3873f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.9161f, -1.2988f, -7.3873f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-9.9161f, -1.2988f, -7.3873f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-23.6904f, 7.3854f, 10.0845f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-33.4337f, 3.2181f, 12.8599f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-23.6904f, 7.3854f, 10.0845f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(79.8489f, -9.8466f, 1.7538f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(59.8489f, -9.8466f, 1.7538f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(79.8489f, -9.8466f, 1.7538f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-34.1548f, -26.6142f, -17.902f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-26.3182f, -24.4809f, -12.8891f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-34.1548f, -26.6142f, -17.902f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(60f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(67.3255f, 6.9261f, -2.8841f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(60f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, -0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5929f, -14.4672f, -75.3039f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-8.0479f, -3.2068f, -66.6906f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5929f, -14.4672f, -75.3039f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70f, -42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-83.4426f, -32.5744f, 1.5413f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70f, -42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-32.5f, 0f, 27.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-39.5686f, -6.4087f, 19.8074f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-32.5f, 0f, 27.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-49.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-69.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-49.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, -0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5929f, -14.4672f, -75.3039f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-8.0479f, -3.2068f, -66.6906f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5929f, -14.4672f, -75.3039f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70f, -42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-83.4426f, -32.5744f, 1.5413f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70f, -42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(40.5396f, -1.6361f, 42.6118f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(43.5353f, -8.312f, 42.3596f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(40.5396f, -1.6361f, 42.6118f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-49.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-69.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-49.6345f, -39.9181f, -9.3153f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose17() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.3255f, 7.9067f, 5.0288f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.0262f, 7.068f, 0.0572f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-9.3255f, 7.9067f, 5.0288f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-7.5f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest_only", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -45f, 30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-2.2437f, -35.4386f, 43.6459f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -45f, 30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-54.7091f, -16.5897f, -18.9732f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-61.0632f, -32.1994f, -27.7054f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-54.7091f, -16.5897f, -18.9732f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.5983f, -14.7053f, 24.636f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-35.0242f, -20.6383f, 16.1818f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.5983f, -14.7053f, 24.636f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(70.0699f, 47.8058f, 126.6932f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(42.304f, 37.5875f, 111.6608f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(70.0699f, 47.8058f, 126.6932f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.503f, 2.497f, 0.109f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.1316f, 24.7321f, 15.7695f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-4.2151f, 24.941f, 18.5147f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(2.1316f, 24.7321f, 15.7695f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, 12.5f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(35.9615f, 22.0141f, -4.2713f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10f, 12.5f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0.9096f, -19.9802f, -2.6602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-4.0904f, -19.9802f, -2.6602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0.9096f, -19.9802f, -2.6602f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(22.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.5983f, -14.7053f, 24.636f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-35.0242f, -20.6383f, 16.1818f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.5983f, -14.7053f, 24.636f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(16.6554f, 0.2542f, 62.9776f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(14.7394f, -1.146f, 81.9032f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(16.6554f, 0.2542f, 62.9776f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -45f, 30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-2.2437f, -35.4386f, 43.6459f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -45f, 30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-54.7091f, -16.5897f, -18.9732f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-61.0632f, -32.1994f, -27.7054f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-54.7091f, -16.5897f, -18.9732f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, -0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.5983f, -14.7053f, 24.636f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-35.0242f, -20.6383f, 16.1818f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.5983f, -14.7053f, 24.636f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(70.0699f, 47.8058f, 126.6932f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(42.304f, 37.5875f, 111.6608f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(70.0699f, 47.8058f, 126.6932f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.75f, 0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(68.1473f, -39.1335f, 44.8745f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(71.5366f, -25.1803f, 55.8778f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(68.1473f, -39.1335f, 44.8745f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-54.7091f, -16.5897f, -18.9732f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-61.0632f, -32.1994f, -27.7054f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-54.7091f, -16.5897f, -18.9732f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose18() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(2f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(2f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(2.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.1531f, -19.4152f, -3.9865f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(11.1531f, -19.4152f, -3.9865f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.1531f, -19.4152f, -3.9865f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20.6469f, 14.0761f, 5.2361f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(13.1469f, 14.0761f, 5.2361f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(20.6469f, 14.0761f, 5.2361f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.9406f, 8.8826f, 13.311f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-13.2728f, 7.7643f, 8.3857f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(4.9406f, 8.8826f, 13.311f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-76.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-56.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-76.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 5f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 12.5f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 5f, 7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-28.4863f, -32.1615f, 2.7449f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-41.884f, -37.8971f, 8.6533f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-28.4863f, -32.1615f, 2.7449f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(41.8233f, -7.0297f, 0.3759f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(49.0731f, 0.0179f, 0.8939f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(41.8233f, -7.0297f, 0.3759f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.462f, 0.434f, -17.4906f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-53.583f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-66.083f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-53.583f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-48.5067f, 23.1868f, 8.3086f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-57.9228f, 25.9142f, 3.7005f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-48.5067f, 23.1868f, 8.3086f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(67.8095f, 0.2339f, -9.0029f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(80.2697f, 5.1624f, -9.847f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(67.8095f, 0.2339f, -9.0029f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.935f, 10.589f, -38.4069f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-1.6214f, 18.0997f, -42.1699f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.935f, 10.589f, -38.4069f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-53.583f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-66.083f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-53.583f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.9406f, 8.8826f, 13.311f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-13.2728f, 7.7643f, 8.3857f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(4.9406f, 8.8826f, 13.311f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-76.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-56.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-76.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.6947f, 6.8638f, -20.8695f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(18.5116f, -13.352f, -17.4172f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.6947f, 6.8638f, -20.8695f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-53.583f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-66.083f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-53.583f, 14.4691f, 18.9188f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(87.9416f, -3.0391f, 32.6081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(64.3379f, -4.0136f, 28.0362f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(87.9416f, -3.0391f, 32.6081f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-76.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-56.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-76.1824f, 18.4367f, -10.4253f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose19() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 4f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(30.3611f, -40.7895f, -20.9408f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(30.3611f, -40.7895f, -20.9408f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(30.3611f, -40.7895f, -20.9408f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.75f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, 0f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.75f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-11.7617f, 33.5363f, -11.9779f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-17.4112f, 36.49f, -22.3733f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-11.7617f, 33.5363f, -11.9779f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.1701f, -22.4614f, -0.4696f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.4913f, -1.3397f, 23.752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-55.8614f, 4.8755f, 27.9539f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-43.4913f, -1.3397f, 23.752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-92.2623f, -12.3071f, -2.2046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-95.57f, -14.6612f, -20.0426f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-92.2623f, -12.3071f, -2.2046f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -10f, -17.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -22.5f, -17.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -10f, -17.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(30.2135f, -6.4906f, -3.7662f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(45.2135f, -6.4906f, -3.7662f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(30.2135f, -6.4906f, -3.7662f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.7107f, -6.3477f, -86.5571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-25.795f, 0.0392f, -95.2488f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-31.7107f, -6.3477f, -86.5571f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.8996f, 15.6283f, -2.366f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-75.8696f, 13.3957f, 7.7044f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70.8996f, 15.6283f, -2.366f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-46.5805f, 30.2323f, -11.8761f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-53.9216f, 24.2579f, -16.9802f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-46.5805f, 30.2323f, -11.8761f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(41.5123f, 10.0702f, -11.175f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(48.2785f, 16.8497f, -3.6108f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(41.5123f, 10.0702f, -11.175f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.7107f, -6.3477f, -86.5571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-25.795f, 0.0392f, -95.2488f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-31.7107f, -6.3477f, -86.5571f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.8996f, 15.6283f, -2.366f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-75.8696f, 13.3957f, 7.7044f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70.8996f, 15.6283f, -2.366f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.4913f, -1.3397f, 23.752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-55.8614f, 4.8755f, 27.9539f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-43.4913f, -1.3397f, 23.752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-92.2623f, -12.3071f, -2.2046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-95.57f, -14.6612f, -20.0426f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-92.2623f, -12.3071f, -2.2046f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.7107f, -6.3477f, -86.5571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-25.795f, 0.0392f, -95.2488f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-31.7107f, -6.3477f, -86.5571f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.8996f, 15.6283f, -2.366f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-75.8696f, 13.3957f, 7.7044f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70.8996f, 15.6283f, -2.366f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.75f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(31.4116f, 0.7861f, 43.6401f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(13.9277f, 3.9242f, 53.7122f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(31.4116f, 0.7861f, 43.6401f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-92.2623f, -12.3071f, -2.2046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-95.57f, -14.6612f, -20.0426f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-92.2623f, -12.3071f, -2.2046f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose20() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 1.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.5f, -0.25f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 1.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.8768f, -25.5482f, 4.7497f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-2.7039f, -25.4284f, 13.0587f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5.8768f, -25.5482f, 4.7497f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.0845f, -7.3855f, 1.3096f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(4.9155f, -7.3855f, 1.3096f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10.0845f, -7.3855f, 1.3096f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.2021f, -34.5538f, -9.3032f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-40.2102f, -24.1389f, 6.8872f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.2021f, -34.5538f, -9.3032f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -30f, -50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(45.996f, 2.6964f, -33.8629f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(22.389f, -11.6267f, -19.8238f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(45.996f, 2.6964f, -33.8629f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.8711f, 46.9356f, 19.7156f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-37.5033f, 28.8154f, 41.8517f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-78.8711f, 46.9356f, 19.7156f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-52.6433f, 17.3455f, 7.8596f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-42.6433f, 17.3455f, 7.8596f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-52.6433f, 17.3455f, 7.8596f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(69.5605f, -6.5429f, -0.1255f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(92.0507f, 3.4507f, 0.2328f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(69.5605f, -6.5429f, -0.1255f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(1.1069f, -12.4517f, -5.1207f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-11.3931f, -12.4517f, -5.1207f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(1.1069f, -12.4517f, -5.1207f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.3774f, 1.936f, -7.2472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(59.4938f, -8.8658f, -0.9357f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(27.3774f, 1.936f, -7.2472f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(45.6083f, 0.2853f, -48.674f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(11.3573f, -21.3983f, -45.0451f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(45.6083f, 0.2853f, -48.674f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.8711f, 46.9356f, 19.7156f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-37.5033f, 28.8154f, 41.8517f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-78.8711f, 46.9356f, 19.7156f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.2021f, -34.5538f, -9.3032f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-40.2102f, -24.1389f, 6.8872f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.2021f, -34.5538f, -9.3032f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -30f, -50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(45.996f, 2.6964f, -33.8629f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(22.389f, -11.6267f, -19.8238f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(45.996f, 2.6964f, -33.8629f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.8711f, 46.9356f, 19.7156f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-37.5033f, 28.8154f, 41.8517f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-78.8711f, 46.9356f, 19.7156f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(44.4368f, -24.7794f, 5.2585f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(37.4896f, -17.2338f, 18.7515f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(44.4368f, -24.7794f, 5.2585f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -30f, -50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose21() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.75f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.75f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.75f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.5f, -1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.75f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.5f, -1.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(9.4082f, 8.2325f, -3.6643f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(8.3256f, 11.8598f, -10.7969f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(9.4082f, 8.2325f, -3.6643f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 2.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5f, 2.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5f, 2.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(20f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-25.5929f, -15.5339f, -3.7002f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-36.7484f, -13.3275f, 0.9332f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-25.5929f, -15.5339f, -3.7002f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-14.66f, -3.2114f, -12.0868f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-11.25f, 12.0107f, -45.8611f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-14.66f, -3.2114f, -12.0868f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.8094f, -7.6791f, -12.4576f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(6.5325f, -22.9111f, -42.0298f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(2.8094f, -7.6791f, -12.4576f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-11.0653f, -16.7654f, 46.6354f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-52.4103f, 33.8997f, -18.7898f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-52.3625f, 19.9091f, -16.7613f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-52.4103f, 33.8997f, -18.7898f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(90.9845f, -7.4355f, -7.5639f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(66.7347f, -15.6116f, 14.2877f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(90.9845f, -7.4355f, -7.5639f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-13.306f, 4.128f, -27.9115f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.806f, 4.128f, -27.9115f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-13.306f, 4.128f, -27.9115f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(86.6176f, 8.0936f, 17.2149f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(102.0926f, 17.8814f, 19.3206f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(86.6176f, 8.0936f, 17.2149f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-24.5716f, -26.8723f, -29.3422f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-23.6037f, -34.8069f, -48.0377f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-24.5716f, -26.8723f, -29.3422f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-11.0653f, -16.7654f, 46.6354f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-25.5929f, -15.5339f, -3.7002f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-36.7484f, -13.3275f, 0.9332f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-25.5929f, -15.5339f, -3.7002f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-14.66f, -3.2114f, -12.0868f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-11.25f, 12.0107f, -45.8611f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-14.66f, -3.2114f, -12.0868f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(26.8493f, 6.0789f, -45.3899f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(24.0115f, -12.023f, -71.0431f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(26.8493f, 6.0789f, -45.3899f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-11.0653f, -16.7654f, 46.6354f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -20f, 12.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(46.0352f, -16.935f, 17.089f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(35.1252f, -10.4972f, 15.9915f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(46.0352f, -16.935f, 17.089f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-14.66f, -3.2114f, -12.0868f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-11.25f, 12.0107f, -45.8611f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-14.66f, -3.2114f, -12.0868f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose22() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, 0f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.25f, 0f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.5f, 0f, -0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5f, -25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-8.6452f, -24.6489f, 2.7273f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5f, -25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.5f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.5f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.5f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.0351f, 17.4919f, -1.314f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(9.4247f, 23.7729f, -8.2159f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(4.0351f, 17.4919f, -1.314f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.1511f, -9.8466f, -1.7538f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.6511f, -9.8466f, -1.7538f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10.1511f, -9.8466f, -1.7538f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.4365f, -0.9762f, 37.4365f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.5f, -25f, -52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.1723f, -27.3217f, -69.0237f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.5f, -25f, -52.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.4811f, 0.4352f, -34.9811f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, 25f, 50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.2238f, 26.3291f, 60.9997f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 25f, 50f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.2752f, 14.0764f, 5.0766f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(1.2752f, 14.0764f, 5.0766f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.2752f, 14.0764f, 5.0766f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(18.2939f, 16.6657f, 5.4161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(40.7939f, 16.6657f, 5.4161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(18.2939f, 16.6657f, 5.4161f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.7936f, -12.1991f, 2.7472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-26.7386f, -14.491f, -1.8203f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.7936f, -12.1991f, 2.7472f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.3217f, 13.2722f, 7.053f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(58.3217f, 13.2722f, 7.053f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(28.3217f, 13.2722f, 7.053f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.4811f, 0.4352f, -34.9811f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, 25f, 50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.2238f, 26.3291f, 60.9997f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 25f, 50f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.4365f, -0.9762f, 37.4365f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.5f, -25f, -52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.1723f, -27.3217f, -69.0237f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.5f, -25f, -52.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.4811f, 0.4352f, -34.9811f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, 25f, 50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.2238f, 26.3291f, 60.9997f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 25f, 50f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.4365f, -0.9762f, 37.4365f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.5f, -25f, -52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5.1723f, -27.3217f, -69.0237f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.5f, -25f, -52.5f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose23() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.5085f, -29.4987f, -5.7252f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(11.5085f, -29.4987f, -5.7252f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.5085f, -29.4987f, -5.7252f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.5f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0.75f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-4.543f, 22.1028f, -10.792f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.9176f, 22.2719f, -16.189f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-4.543f, 22.1028f, -10.792f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15f, 27.5f, 35f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9f, 37.4483f, 47.6228f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15f, 27.5f, 35f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.4807f, 0.9565f, -87.69f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-24.4462f, -25.4722f, -92.4311f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.4807f, 0.9565f, -87.69f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.1511f, 22.0161f, -49.8724f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-24.1003f, 5.7289f, -53.8357f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.1511f, 22.0161f, -49.8724f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.1178f, 13.3486f, 24.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-48.7821f, 24.9463f, 34.3619f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.1178f, 13.3486f, 24.2671f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-32.8987f, -8.4215f, 5.4121f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-53.0948f, -6.4249f, 6.9294f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-32.8987f, -8.4215f, 5.4121f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(59.0453f, 9.0652f, -12.0011f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(79.0453f, 9.0652f, -12.0011f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(59.0453f, 9.0652f, -12.0011f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(7.5f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(19.8854f, -4.4962f, -9.5995f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(42.5296f, 2.2635f, -16.9744f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(19.8854f, -4.4962f, -9.5995f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.1511f, 22.0161f, -49.8724f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-24.1003f, 5.7289f, -53.8357f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.1511f, 22.0161f, -49.8724f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.1178f, 13.3486f, 24.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-48.7821f, 24.9463f, 34.3619f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.1178f, 13.3486f, 24.2671f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15f, 27.5f, 35f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9f, 37.4483f, 47.6228f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15f, 27.5f, 35f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.4807f, 0.9565f, -87.69f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-24.4462f, -25.4722f, -92.4311f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.4807f, 0.9565f, -87.69f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.319f, 19.1171f, -54.2243f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-7.2818f, 17.5941f, -44.5314f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.319f, 19.1171f, -54.2243f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.1178f, 13.3486f, 24.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-48.7821f, 24.9463f, 34.3619f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.1178f, 13.3486f, 24.2671f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(63.4993f, 20.5031f, 62.662f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(67.908f, 26.8766f, 69.795f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(63.4993f, 20.5031f, 62.662f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.4807f, 0.9565f, -87.69f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-24.4462f, -25.4722f, -92.4311f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.4807f, 0.9565f, -87.69f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose24() {
        var builder = AnimationDefinition.Builder.withLength(9.0909f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.5454f, KeyframeAnimations.posVec(0f, 1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(9.0909f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(-6f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.0374f, 4.9238f, 0.8704f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(5.0374f, 4.9238f, 0.8704f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(10.0374f, 4.9238f, 0.8704f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.0872f, -0.9962f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.posVec(0f, -0.0872f, -0.9962f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-13.1199f, -58.5063f, -17.1482f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(-18.1199f, -58.5063f, -17.1482f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(-13.1199f, -58.5063f, -17.1482f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(-12.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.0436f, 0.999f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.posVec(0f, -0.0436f, 0.999f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(55.4891f, 65.1277f, 14.9099f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(65.4492f, 67.6027f, 25.7743f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(55.4891f, 65.1277f, 14.9099f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(-77.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.0959f, 0.7964f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.posVec(0f, 0.0959f, 0.7964f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-79.8489f, 9.8466f, 1.7538f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(-84.8489f, 9.8466f, 1.7538f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(-79.8489f, 9.8466f, 1.7538f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(97.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(105f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(97.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -17.5f, -2.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(-5f, -17.5f, -2.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(0f, -17.5f, -2.5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.5454f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.0909f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.0436f, 0.999f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.posVec(0f, -0.0436f, 0.999f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(55.4891f, 65.1277f, 14.9099f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.54167f, KeyframeAnimations.degreeVec(65.4492f, 67.6027f, 25.7743f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.degreeVec(55.4891f, 65.1277f, 14.9099f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.54167f, KeyframeAnimations.degreeVec(-77.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.0872f, -0.9962f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.posVec(0f, -0.0872f, -0.9962f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-13.1199f, -58.5063f, -17.1482f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.54167f, KeyframeAnimations.degreeVec(-18.1199f, -58.5063f, -17.1482f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.degreeVec(-13.1199f, -58.5063f, -17.1482f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.54167f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.degreeVec(-12.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.0436f, 0.999f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.posVec(0f, -0.0436f, 0.999f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(390.1355f, 72.0714f, 276.6683f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.54167f, KeyframeAnimations.degreeVec(380.2959f, 79.4429f, 267.1095f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.degreeVec(390.1355f, 72.0714f, 276.6683f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.54167f, KeyframeAnimations.degreeVec(-77.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.0872f, -0.9962f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.posVec(0f, -0.0872f, -0.9962f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(66.8801f, -58.5063f, -17.1482f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.54167f, KeyframeAnimations.degreeVec(54.4851f, -59.4696f, -7.6162f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.degreeVec(66.8801f, -58.5063f, -17.1482f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.54167f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(9.08333f, KeyframeAnimations.degreeVec(-12.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        return builder.build();
    }

    private static AnimationDefinition pose25() {
        var builder = AnimationDefinition.Builder.withLength(5.41667f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.posVec(0f, 1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.degreeVec(-1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(2.4905f, -0.2178f, 12.4953f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.degreeVec(2.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.121f, -0.9917f, 0.0441f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.posVec(-0.121f, -0.9917f, 0.0441f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(3.9108f, 49.7214f, 9.9433f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(-2.0892f, 49.7214f, 9.9433f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.degreeVec(3.9108f, 49.7214f, 9.9433f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90.5857f, 22.5107f, -87.7833f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(-90.5591f, 14.8255f, -87.7022f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4f, KeyframeAnimations.degreeVec(-90.5857f, 22.5107f, -87.7833f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.3242f, 1.6189f, -12.3964f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(7.1566f, 2.2494f, -17.3593f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.degreeVec(7.3242f, 1.6189f, -12.3964f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(0f, 0f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.1469f, 0.6151f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.posVec(0f, -0.1469f, 0.6151f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(6f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(5.9918f, 0.3134f, -2.9836f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.degreeVec(6f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-45f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(-42.4998f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4f, KeyframeAnimations.degreeVec(-45f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(72.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(67.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4f, KeyframeAnimations.degreeVec(72.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(-7f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.degreeVec(-10f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7027f, KeyframeAnimations.degreeVec(14.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.4054f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-8.3236f, 8.3197f, -19.8516f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.70833f, KeyframeAnimations.degreeVec(-18.2388f, -8.5904f, -36.5179f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.degreeVec(-8.3236f, 8.3197f, -19.8516f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.70833f, KeyframeAnimations.degreeVec(0f, 0f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.121f, -0.9917f, 0.0441f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.posVec(-0.121f, -0.9917f, 0.0441f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-13.5379f, 50.2456f, 62.0973f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.70833f, KeyframeAnimations.degreeVec(-5.6868f, 54.5218f, 72.6448f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.degreeVec(-13.5379f, 50.2456f, 62.0973f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90.5857f, 22.5107f, -87.7833f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.70833f, KeyframeAnimations.degreeVec(-90.5591f, 14.8255f, -87.7022f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.degreeVec(-90.5857f, 22.5107f, -87.7833f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.5391f, -4.8277f, -20.0481f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.70833f, KeyframeAnimations.degreeVec(31.8631f, 9.1705f, -35.42f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.degreeVec(22.5391f, -4.8277f, -20.0481f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.70833f, KeyframeAnimations.degreeVec(0f, 0f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.121f, -0.9917f, 0.0441f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.posVec(-0.121f, -0.9917f, 0.0441f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.2903f, 44.2347f, -10.6126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.70833f, KeyframeAnimations.degreeVec(21.9145f, 37.554f, -2.2751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.degreeVec(11.2903f, 44.2347f, -10.6126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90.5857f, 22.5107f, -87.7833f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.70833f, KeyframeAnimations.degreeVec(-90.5591f, 14.8255f, -87.7022f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(5.41667f, KeyframeAnimations.degreeVec(-90.5857f, 22.5107f, -87.7833f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose26() {
        var builder = AnimationDefinition.Builder.withLength(4.2553f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1277f, KeyframeAnimations.posVec(0f, 0.6f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-4f, 62.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(-4f, 62.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, -46.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1277f, KeyframeAnimations.degreeVec(3f, -46.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(5f, -46.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.2278f, 12.1331f, 14.1949f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1277f, KeyframeAnimations.degreeVec(16.2278f, 12.1331f, 14.1949f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(10.2278f, 12.1331f, 14.1949f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(-9f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.1844f, -1.1882f, 0.9613f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.posVec(-0.1844f, -1.1882f, 0.9613f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -5f, -15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1277f, KeyframeAnimations.degreeVec(-6f, -5f, -15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(0f, -5f, -15f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90f, 75f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1277f, KeyframeAnimations.degreeVec(-90f, 82.5f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(-90f, 75f, -30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.0767f, 9.9616f, 0.8804f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1277f, KeyframeAnimations.degreeVec(10.0767f, 9.9616f, 0.8804f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(7.0767f, 9.9616f, 0.8804f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-60.3749f, -11.1506f, -0.6432f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1277f, KeyframeAnimations.degreeVec(-58.1139f, -11.1554f, -2.2336f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(-60.3749f, -11.1506f, -0.6432f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(72.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.2553f, KeyframeAnimations.degreeVec(72.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.1844f, -1.1882f, 0.9613f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.posVec(-0.1844f, -1.1882f, 0.9613f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-19.6809f, -7.9701f, -43.77f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125f, KeyframeAnimations.degreeVec(-28.0334f, -10.5197f, -41.0049f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.degreeVec(-19.6809f, -7.9701f, -43.77f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90f, 75f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125f, KeyframeAnimations.degreeVec(-90f, 82.5f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.degreeVec(-90f, 75f, -30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.757f, 2.5142f, 28.3518f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125f, KeyframeAnimations.degreeVec(-4.959f, 3.1066f, 25.7439f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.degreeVec(-10.757f, 2.5142f, 28.3518f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.degreeVec(-9f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.1844f, -1.1882f, 0.9613f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.posVec(-0.1844f, -1.1882f, 0.9613f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(25.1858f, -2.9532f, -43.8175f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125f, KeyframeAnimations.degreeVec(15.5325f, 0.9021f, -39.1618f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.degreeVec(25.1858f, -2.9532f, -43.8175f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90f, 75f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125f, KeyframeAnimations.degreeVec(-90f, 82.5f, -30f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.degreeVec(-90f, 75f, -30f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(26.3923f, 16.1499f, 29.105f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125f, KeyframeAnimations.degreeVec(31.7943f, 16.7165f, 26.0046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.degreeVec(26.3923f, 16.1499f, 29.105f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.25f, KeyframeAnimations.degreeVec(-9f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose27() {
        var builder = AnimationDefinition.Builder.withLength(3.33333f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.posVec(0f, 1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.4811f, 0.4352f, -4.9811f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(7.4811f, 0.4352f, -4.9811f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5373f, -0.8434f, -1.7321f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.posVec(0.5373f, -0.8434f, -1.7321f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5967f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.degreeVec(-92.5967f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(-97.5967f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-61.7509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.degreeVec(-69.2509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(-61.7509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.8505f, 0f, 2.6975f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.posVec(0.8505f, 0f, 2.6975f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(35f, 62.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.degreeVec(27.5f, 62.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(35f, 62.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.degreeVec(-75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.0726f, 1.0282f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.posVec(0f, -0.0726f, 1.0282f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.degreeVec(-2.5f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(5f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-72.4843f, -2.3842f, -0.7522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.degreeVec(-64.9843f, -2.3842f, -0.7522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(-72.4843f, -2.3842f, -0.7522f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(87.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667f, KeyframeAnimations.degreeVec(90f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3333f, KeyframeAnimations.degreeVec(87.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.8505f, 0f, 2.6975f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.posVec(0.8505f, 0f, 2.6975f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(35f, 62.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(27.5f, 62.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.degreeVec(35f, 62.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(-75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5373f, -0.8434f, -1.7321f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.posVec(0.5373f, -0.8434f, -1.7321f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5967f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(-92.5967f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.degreeVec(-97.5967f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-61.7509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(-69.2509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.degreeVec(-61.7509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.8505f, 0f, 2.6975f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.posVec(0.8505f, 0f, 2.6975f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(18.2511f, 58.8904f, -19.1547f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(19.0975f, 60.4437f, -9.5571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.degreeVec(18.2511f, 58.8904f, -19.1547f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(-75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5373f, -0.8434f, -1.7321f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.posVec(0.5373f, -0.8434f, -1.7321f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.4033f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(24.9033f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.degreeVec(12.4033f, 36.5107f, 26.4487f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-61.7509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(-69.2509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.33333f, KeyframeAnimations.degreeVec(-61.7509f, 16.7796f, -28.2491f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose28() {
        var builder = AnimationDefinition.Builder.withLength(4.8f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3284f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -35f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(0f, 0f, -35f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 17.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(0f, 0f, 17.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-47.3912f, 3.6842f, 3.3826f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(-47.3912f, 3.6842f, 3.3826f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-63.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3f, KeyframeAnimations.degreeVec(-68.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(-63.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.1305f, -0.9914f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.8f, KeyframeAnimations.posVec(0f, 0.1305f, -0.9914f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3f, KeyframeAnimations.degreeVec(-62.4776f, -2.2174f, -1.1549f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(-62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.6973f, 0.061f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.posVec(0.6973f, 0.061f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(0f, 0f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.5748f, 18.4368f, -23.8176f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3f, KeyframeAnimations.degreeVec(-110.1898f, 16.0067f, -23.9997f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(-109.5748f, 18.4368f, -23.8176f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(88.3216f, 13.2721f, 7.0531f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(88.3216f, 13.2721f, 7.0531f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-13.2475f, -21.8917f, 1.3734f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3f, KeyframeAnimations.degreeVec(-13.2475f, -21.8917f, -3.6266f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(-13.2475f, -21.8917f, 1.3734f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.8f, KeyframeAnimations.degreeVec(37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.1305f, -0.9914f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.79167f, KeyframeAnimations.posVec(0f, 0.1305f, -0.9914f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-53.1849f, -10.1779f, -20.1737f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.29167f, KeyframeAnimations.degreeVec(-52.7413f, -10.949f, -22.5928f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.79167f, KeyframeAnimations.degreeVec(-53.1849f, -10.1779f, -20.1737f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.79167f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.9397f, 9.3646f, 33.0491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.79167f, KeyframeAnimations.degreeVec(-43.9397f, 9.3646f, 33.0491f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-63.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.29167f, KeyframeAnimations.degreeVec(-68.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.79167f, KeyframeAnimations.degreeVec(-63.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.1305f, -0.9914f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.79167f, KeyframeAnimations.posVec(0f, 0.1305f, -0.9914f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.29167f, KeyframeAnimations.degreeVec(-62.4776f, -2.2174f, -1.1549f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.79167f, KeyframeAnimations.degreeVec(-62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.79167f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-47.3912f, 3.6842f, 3.3826f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.79167f, KeyframeAnimations.degreeVec(-47.3912f, 3.6842f, 3.3826f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-63.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.29167f, KeyframeAnimations.degreeVec(-68.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.79167f, KeyframeAnimations.degreeVec(-63.8826f, -19.9575f, -7.102f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose29() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.25f, 1.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.25f, -0.25f, 1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.25f, 1.25f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-4.4664f, 0.6771f, 15.5899f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-2.0255f, -9.2923f, 16.375f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-4.4664f, 0.6771f, 15.5899f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.9798f, 19.8159f, -1.7208f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-13.7329f, 27.1137f, -3.6083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.9798f, 19.8159f, -1.7208f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-80.4255f, -8.038f, -13.8314f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-87.9255f, -8.038f, -13.8314f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-80.4255f, -8.038f, -13.8314f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-41.4389f, 41.1857f, -51.364f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-54.3365f, 36.6851f, -73.7957f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-41.4389f, 41.1857f, -51.364f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.4709f, 11.253f, -25.2575f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(30.9693f, 15.2007f, -31.81f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(22.4709f, 11.253f, -25.2575f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-21.8064f, 5.6842f, 13.9042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-49.7196f, 1.9603f, 30.2561f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-21.8064f, 5.6842f, 13.9042f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15.5598f, 12.2201f, -7.0324f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(21.0471f, 11.3321f, -4.6452f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15.5598f, 12.2201f, -7.0324f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(14.7822f, 2.576f, -9.6658f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(27.3277f, -4.0904f, -13.1046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(14.7822f, 2.576f, -9.6658f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-33.0615f, 14.4023f, 2.0652f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-39.5752f, 8.6591f, 6.9904f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-33.0615f, 14.4023f, 2.0652f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(34.589f, 5.7161f, -8.2189f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(46.8956f, 17.9994f, -5.9759f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(34.589f, 5.7161f, -8.2189f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.4709f, 11.253f, -25.2575f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(30.9693f, 15.2007f, -31.81f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(22.4709f, 11.253f, -25.2575f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-21.8064f, 5.6842f, 13.9042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-49.7196f, 1.9603f, 30.2561f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-21.8064f, 5.6842f, 13.9042f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-86.1508f, -20.0189f, -0.6532f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-95.4961f, -24.8068f, 12.2392f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-86.1508f, -20.0189f, -0.6532f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-41.4389f, 41.1857f, -51.364f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-54.3365f, 36.6851f, -73.7957f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-41.4389f, 41.1857f, -51.364f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(34.9709f, 11.253f, -25.2575f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(40.9693f, 15.2007f, -31.81f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(34.9709f, 11.253f, -25.2575f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-21.8064f, 5.6842f, 13.9042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-49.7196f, 1.9603f, 30.2561f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-21.8064f, 5.6842f, 13.9042f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-53.5384f, 23.9026f, 22.2535f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-61.7146f, 34.6486f, 5.8646f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-53.5384f, 23.9026f, 22.2535f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-41.4389f, 41.1857f, -51.364f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-54.3365f, 36.6851f, -73.7957f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-41.4389f, 41.1857f, -51.364f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose30() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 32.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 32.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 32.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.5f, -0.5f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.5f, -0.75f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.5f, -0.5f, -2.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(29.0074f, -16.7801f, -16.9198f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(35.2173f, -14.3081f, -21.4315f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(29.0074f, -16.7801f, -16.9198f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.6745f, 6.9261f, 2.8841f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(28.0505f, 11.3471f, 5.2503f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(22.6745f, 6.9261f, 2.8841f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.721f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.779f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(12.721f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-101.8726f, 12.2956f, -17.7431f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-76.7118f, 14.7988f, -27.7035f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-101.8726f, 12.2956f, -17.7431f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-36.9775f, -5.2482f, -41.3607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-49.0684f, -9.0384f, -44.6479f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-36.9775f, -5.2482f, -41.3607f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-96.3909f, -21.3541f, 57.3705f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-112.2337f, -47.4802f, 90.1384f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-96.3909f, -21.3541f, 57.3705f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-69.3724f, 19.6835f, 3.6165f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-47.6313f, 14.7094f, 9.495f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-69.3724f, 19.6835f, 3.6165f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(115.5305f, 11.3126f, 5.3526f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(93.9225f, -5.5231f, -3.483f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(115.5305f, 11.3126f, 5.3526f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-14.7893f, -6.2536f, -23.504f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-25.3443f, -3.0723f, -16.6886f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-14.7893f, -6.2536f, -23.504f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(37.0182f, 4.7511f, -11.5752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(62.5222f, -5.7557f, -12.9137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(37.0182f, 4.7511f, -11.5752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-36.9775f, -5.2482f, -41.3607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-49.0684f, -9.0384f, -44.6479f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-36.9775f, -5.2482f, -41.3607f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-96.3909f, -21.3541f, 57.3705f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-112.2337f, -47.4802f, 90.1384f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-96.3909f, -21.3541f, 57.3705f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.721f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.779f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(12.721f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-101.8726f, 12.2956f, -17.7431f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-76.7118f, 14.7988f, -27.7035f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-101.8726f, 12.2956f, -17.7431f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(23.5241f, 7.301f, -14.0524f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(16.8182f, 7.7579f, -40.6801f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(23.5241f, 7.301f, -14.0524f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-96.3909f, -21.3541f, 57.3705f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-112.2337f, -47.4802f, 90.1384f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-96.3909f, -21.3541f, 57.3705f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.721f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.779f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(12.721f, 10.0858f, 22.1844f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-101.8726f, 12.2956f, -17.7431f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-76.7118f, 14.7988f, -27.7035f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-101.8726f, 12.2956f, -17.7431f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose31() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.683f, -0.25f, 0.6797f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.46f, -0.6f, 1.16f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.683f, -0.25f, 0.6797f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.5324f, -29.4893f, -3.3253f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(17.52f, -34.65f, -4.64f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.5324f, -29.4893f, -3.3253f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-7.31f, -5.45f, 6.43f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.2284f, -1.7287f, 0.0971f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.23f, -1.73f, 0.1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.2284f, -1.7287f, 0.0971f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 0f, 27.3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.8981f, -11.9127f, -26.1861f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-13.81f, -32.59f, -44.03f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.8981f, -11.9127f, -26.1861f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.4448f, -1.0391f, -0.6793f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.44f, -1.04f, -0.68f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.4448f, -1.0391f, -0.6793f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(25.587f, 11.7214f, -41.1509f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(27.19f, 5.35f, -28.51f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(25.587f, 11.7214f, -41.1509f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-80.5144f, 61.7778f, 13.4784f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-50.99f, 53.43f, 29.88f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-80.5144f, 61.7778f, 13.4784f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0.6574f, 7.4713f, -2.4571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0.66f, -1.32f, -2.56f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0.6574f, 7.4713f, -2.4571f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.9063f, -1f, 0.4226f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.91f, -1f, 0.42f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.9063f, -1f, 0.4226f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -5.27f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-23.9285f, 26.7952f, 28.4672f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-30.96f, 26.8f, 28.47f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-23.9285f, 26.7952f, 28.4672f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.9937f, 0.6821f, 1.0233f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.99f, 0.68f, 1.02f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.9937f, 0.6821f, 1.0233f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(72.682f, 33.983f, -40.9089f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(65.57f, 24.57f, -27.73f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(72.682f, 33.983f, -40.9089f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-33.266f, -14.589f, 10.2203f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-26.14f, -18.32f, 3.98f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-33.266f, -14.589f, 10.2203f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(49.8858f, -16.144f, -7.1224f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(40.06f, -9.08f, -1.78f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(49.8858f, -16.144f, -7.1224f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.4448f, -1.0391f, -0.6793f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.44f, -1.04f, -0.68f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.4448f, -1.0391f, -0.6793f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(25.587f, 11.7214f, -41.1509f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(27.19f, 5.35f, -28.51f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(25.587f, 11.7214f, -41.1509f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-80.5144f, 61.7778f, 13.4784f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-50.99f, 53.43f, 29.88f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-80.5144f, 61.7778f, 13.4784f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.2284f, -1.7287f, 0.0971f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.23f, -1.73f, 0.1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.2284f, -1.7287f, 0.0971f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-69.2064f, -1.8118f, 34.3906f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-59.5502f, -0.1604f, 39.6585f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-69.2064f, -1.8118f, 34.3906f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.8981f, -11.9127f, -26.1861f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-13.81f, -32.59f, -44.03f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.8981f, -11.9127f, -26.1861f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.4448f, -1.0391f, -0.6793f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.44f, -1.04f, -0.68f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.4448f, -1.0391f, -0.6793f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(25.587f, 11.7214f, -41.1509f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(27.19f, 5.35f, -28.51f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(25.587f, 11.7214f, -41.1509f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-80.5144f, 61.7778f, 13.4784f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-50.99f, 53.43f, 29.88f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-80.5144f, 61.7778f, 13.4784f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.2284f, -1.7287f, 0.0971f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.23f, -1.73f, 0.1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.2284f, -1.7287f, 0.0971f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 0f, 27.3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.8981f, -11.9127f, -26.1861f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-13.81f, -32.59f, -44.03f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.8981f, -11.9127f, -26.1861f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose32() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 27.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 27.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.7868f, -0.5f, 1.3904f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.68f, -0.5f, 0.59f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.7868f, -0.5f, 1.3904f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.0142f, -13.4734f, -10.1972f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(2.41f, -16.2f, -2.55f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10.0142f, -13.4734f, -10.1972f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-12.5f, 42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5f, 42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-12.5f, 42.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.4095f, 0.513f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.01f, 0.33f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.4095f, 0.513f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(13.3908f, 24.1576f, 18.3579f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(32.34f, 24.16f, 18.36f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(13.3908f, 24.1576f, 18.3579f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90.6538f, -70.3203f, 83.886f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-68.4f, -45.82f, 37.49f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-90.6538f, -70.3203f, 83.886f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.366f, -0.4725f, 1.6257f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.37f, -0.9398f, 1.801f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.366f, -0.4725f, 1.6257f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(18.6029f, 21.5875f, -34.3072f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(18.19f, 10.11f, -31.96f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(18.6029f, 21.5875f, -34.3072f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-65.0511f, 40.6107f, 32.076f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-63.54f, 36.87f, 44.06f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-65.0511f, 40.6107f, 32.076f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.8319f, 57.3557f, -3.9155f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-9.65f, 63.11f, -5.96f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-7.8319f, 57.3557f, -3.9155f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.1504f, 0f, -0.4769f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.15f, 0f, -0.48f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.1504f, 0f, -0.4769f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 45f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 45f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 45f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(15.0493f, 28.099f, 10.8337f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(6.31f, 33.93f, 10.84f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(15.0493f, 28.099f, 10.8337f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(34.6424f, -4.5991f, 8.8892f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(54.72f, -1.01f, 13.48f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(34.6424f, -4.5991f, 8.8892f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-50f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-50.25f, -3.74f, 4.48f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-50f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(63.97f, 0.2797f, -16.7297f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(71.4f, -1.42f, -23.82f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(63.97f, 0.2797f, -16.7297f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.366f, -0.4725f, 1.6257f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.37f, -0.9398f, 1.801f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.366f, -0.4725f, 1.6257f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(18.6029f, 21.5875f, -34.3072f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(18.19f, 10.11f, -31.96f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(18.6029f, 21.5875f, -34.3072f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-65.0511f, 40.6107f, 32.076f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-63.54f, 36.87f, 44.06f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-65.0511f, 40.6107f, 32.076f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.4095f, 0.513f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.01f, 0.33f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.4095f, 0.513f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(13.3908f, 24.1576f, 18.3579f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(32.34f, 24.16f, 18.36f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(13.3908f, 24.1576f, 18.3579f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90.6538f, -70.3203f, 83.886f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-68.4f, -45.82f, 37.49f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-90.6538f, -70.3203f, 83.886f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.366f, -0.4725f, 1.6257f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.37f, -0.9398f, 1.801f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.366f, -0.4725f, 1.6257f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(18.6029f, 21.5875f, -34.3072f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(18.19f, 10.11f, -31.96f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(18.6029f, 21.5875f, -34.3072f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-65.0511f, 40.6107f, 32.076f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-63.54f, 36.87f, 44.06f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-65.0511f, 40.6107f, 32.076f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.4095f, 0.513f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1.01f, 0.33f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1.4095f, 0.513f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(13.3908f, 24.1576f, 18.3579f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(32.34f, 24.16f, 18.36f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(13.3908f, 24.1576f, 18.3579f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-90.6538f, -70.3203f, 83.886f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-68.4f, -45.82f, 37.49f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-90.6538f, -70.3203f, 83.886f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose33() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 20f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.25f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.25f, 0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.25f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-8.4075f, -16.5001f, 13.0008f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(4.6464f, -17.2651f, 2.6097f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-8.4075f, -16.5001f, 13.0008f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.7342f, -15.6999f, 33.6752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-44.9697f, -12.3623f, 44.6644f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.7342f, -15.6999f, 33.6752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, -35f, -50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-23.6068f, -19.1814f, -58.4528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.5f, -35f, -50f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.6829f, 1.0957f, -68.7112f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-32.0519f, -3.6908f, -74.4884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-39.6829f, 1.0957f, -68.7112f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-77.4448f, 18.2692f, 21.8914f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-63.516f, 20.7385f, 53.6645f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-77.4448f, 18.2692f, 21.8914f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.5f, 40f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-52.5f, 40f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.5f, 40f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(57.2574f, -5.7385f, 4.8372f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(71.2101f, -17.8151f, -7.0185f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(57.2574f, -5.7385f, 4.8372f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-62.6896f, -20.3943f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-51.247f, -16.5229f, -2.9644f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-62.6896f, -20.3943f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(72.3765f, 7.2431f, -1.9515f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(69.1738f, 13.4034f, -14.8578f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(72.3765f, 7.2431f, -1.9515f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.6829f, 1.0957f, -68.7112f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-32.0519f, -3.6908f, -74.4884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-39.6829f, 1.0957f, -68.7112f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-77.4448f, 18.2692f, 21.8914f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-63.516f, 20.7385f, 53.6645f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-77.4448f, 18.2692f, 21.8914f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.7342f, -15.6999f, 33.6752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-44.9697f, -12.3623f, 44.6644f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.7342f, -15.6999f, 33.6752f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, -35f, -50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-23.6068f, -19.1814f, -58.4528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.5f, -35f, -50f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(33.1295f, 12.1412f, -88.934f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(43.261f, 15.0859f, -95.1571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(33.1295f, 12.1412f, -88.934f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-77.4448f, 18.2692f, 21.8914f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-63.516f, 20.7385f, 53.6645f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-77.4448f, 18.2692f, 21.8914f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(34.1079f, -13.1301f, 46.3086f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(30.5441f, -10.4556f, 54.6798f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(34.1079f, -13.1301f, 46.3086f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, -35f, -50f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-23.6068f, -19.1814f, -58.4528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.5f, -35f, -50f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition pose34() {
        var builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.75f, -0.75f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.75f, -0.5f, -1.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-0.75f, -0.75f, -2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(21.1694f, 11.2048f, -5.9493f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(12.1069f, 13.8211f, -13.1502f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(21.1694f, 11.2048f, -5.9493f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(19.2286f, 0.8529f, -8.2456f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(14.2743f, 3.1504f, -7.2122f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(19.2286f, 0.8529f, -8.2456f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(37.5853f, -5.0047f, 84.5896f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(43.5372f, -12.5142f, 94.7084f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(37.5853f, -5.0047f, 84.5896f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-45.8529f, -30.0852f, -54.4654f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-36.6598f, -17.2659f, -84.2409f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-45.8529f, -30.0852f, -54.4654f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-73.1015f, -6.1849f, -14.7394f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-75.658f, -10.9325f, 2.3007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-73.1015f, -6.1849f, -14.7394f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.2327f, 36.0165f, 18.6621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(19.0841f, 13.6083f, 46.0275f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.2327f, 36.0165f, 18.6621f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-64.8855f, -9.9136f, -1.3184f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-72.8186f, -10.6612f, 1.1062f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-64.8855f, -9.9136f, -1.3184f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(69.1698f, -13.4654f, 14.1438f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(77.0073f, -11.3961f, 24.1634f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(69.1698f, -13.4654f, 14.1438f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(29.7873f, -3.7419f, 6.5045f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(22.2873f, -3.7419f, 6.5045f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(29.7873f, -3.7419f, 6.5045f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(35.65f, -21.3874f, -0.4312f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(44.4808f, -19.8172f, 9.0445f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(35.65f, -21.3874f, -0.4312f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-73.1015f, -6.1849f, -14.7394f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-75.658f, -10.9325f, 2.3007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-73.1015f, -6.1849f, -14.7394f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.2327f, 36.0165f, 18.6621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(19.0841f, 13.6083f, 46.0275f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.2327f, 36.0165f, 18.6621f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(37.5853f, -5.0047f, 84.5896f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(43.5372f, -12.5142f, 94.7084f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(37.5853f, -5.0047f, 84.5896f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-45.8529f, -30.0852f, -54.4654f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-36.6598f, -17.2659f, -84.2409f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-45.8529f, -30.0852f, -54.4654f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-6.5321f, -15.7514f, -22.9456f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-3.2562f, -19.6417f, -15.8164f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-6.5321f, -15.7514f, -22.9456f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.2327f, 36.0165f, 18.6621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(19.0841f, 13.6083f, 46.0275f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(11.2327f, 36.0165f, 18.6621f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(32.5913f, -9.6432f, 136.8765f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(28.538f, -14.3313f, 143.5053f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(32.5913f, -9.6432f, 136.8765f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-45.8529f, -30.0852f, -54.4654f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-36.6598f, -17.2659f, -84.2409f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-45.8529f, -30.0852f, -54.4654f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }
}
