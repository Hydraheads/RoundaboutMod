package net.hydra.jojomod.client.models.cmoon.animations;

import net.minecraft.client.animation.*;

public final class FinalStrikeAnimations {
    private FinalStrikeAnimations() {}

    public static final AnimationDefinition CRUSH = AnimationDefinition.Builder.withLength(1.625f).addAnimation(
            "stand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
            KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            0.5f, KeyframeAnimations.degreeVec(-0.0f, -20.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-0.0f, -20.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("stand", new AnimationChannel(
            AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            1.20833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.29167f, KeyframeAnimations.posVec(-0.0f, 0.0f, -3.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.625f,
            KeyframeAnimations.posVec(-0.0f, 0.0f, -3.0f), AnimationChannel.Interpolations.CATMULLROM))).addAnimation(
            "stand2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0f,
            KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            0.5f, KeyframeAnimations.posVec(1.0f, 0.0f, 2.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.posVec(1.0f, 0.0f, 2.0f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head", new AnimationChannel(
            AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.degreeVec(-0.0f, 20.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            1.20833f, KeyframeAnimations.degreeVec(-0.0f, 20.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
            KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            0.5f, KeyframeAnimations.degreeVec(15.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.29167f,
            KeyframeAnimations.degreeVec(-12.6695f, 1.2926f, -14.9455f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.625f, KeyframeAnimations.degreeVec(-12.6695f, 1.2926f, -14.9455f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("head2", new AnimationChannel(
            AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.posVec(-0.0f, -0.75f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            1.20833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.29167f, KeyframeAnimations.posVec(-1.0f, -0.5f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.625f,
            KeyframeAnimations.posVec(-1.0f, -0.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM))).addAnimation(
            "upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
            KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            0.5f, KeyframeAnimations.degreeVec(-5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-5.0f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.29167f,
            KeyframeAnimations.degreeVec(-0.0f, -0.0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.625f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -7.5f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
            AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.degreeVec(-5.4068f, 77.5697f, 69.4992f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-5.4068f, 77.5697f, 69.4992f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.29167f,
            KeyframeAnimations.degreeVec(-90.8397f, 6.6246f, -25.5351f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.625f, KeyframeAnimations.degreeVec(-90.8516f, 11.624f, -25.6098f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_arm", new AnimationChannel(
            AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            1.20833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.29167f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.625f,
            KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM))).addAnimation(
            "lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
            KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            0.5f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -72.5f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.29167f,
            KeyframeAnimations.degreeVec(25.0f, -0.0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.625f, KeyframeAnimations.degreeVec(25.0f, -0.0f, -72.5f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
            AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.degreeVec(-22.9068f, -77.5697f, -69.4992f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-20.4068f, -77.5697f, -69.4992f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.29167f,
            KeyframeAnimations.degreeVec(-90.8397f, -6.6246f, 25.5351f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.625f, KeyframeAnimations.degreeVec(-90.8516f, -11.624f, 25.6098f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("left_arm", new AnimationChannel(
            AnimationChannel.Targets.POSITION, new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            1.20833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.29167f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.625f,
            KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM))).addAnimation(
            "lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
            KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            0.5f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 72.5f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.29167f,
            KeyframeAnimations.degreeVec(25.0f, -0.0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.625f, KeyframeAnimations.degreeVec(25.0f, -0.0f, 72.5f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("right_leg", new AnimationChannel(
            AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.degreeVec(-24.8326f, 18.4379f, 6.2494f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-24.8326f, 18.4379f, 6.2494f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.29167f,
            KeyframeAnimations.degreeVec(-49.8326f, 18.4379f, 6.2494f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.625f, KeyframeAnimations.degreeVec(-37.3326f, 18.4379f, 6.2494f),
            AnimationChannel.Interpolations.CATMULLROM))).addAnimation("lower_right_leg", new AnimationChannel(
            AnimationChannel.Targets.ROTATION, new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f,
            KeyframeAnimations.degreeVec(32.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            1.20833f, KeyframeAnimations.degreeVec(32.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.29167f, KeyframeAnimations.degreeVec(75.0f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.625f,
            KeyframeAnimations.degreeVec(50.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
            KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            0.5f, KeyframeAnimations.degreeVec(7.6674f, -18.4379f, -6.2494f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.20833f,
            KeyframeAnimations.degreeVec(7.6674f, -18.4379f, -6.2494f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.29167f, KeyframeAnimations.degreeVec(12.6674f, -18.4379f, -6.2494f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.625f,
            KeyframeAnimations.degreeVec(5.1674f, -18.4379f, -6.2494f), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0f,
            KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            0.5f, KeyframeAnimations.degreeVec(32.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
            new Keyframe(1.20833f, KeyframeAnimations.degreeVec(32.5f, -0.0f, 0.0f),
            AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.29167f,
            KeyframeAnimations.degreeVec(47.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(
            1.625f, KeyframeAnimations.degreeVec(20.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
}
