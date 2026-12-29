package net.hydra.jojomod.client.models.cmoon.animations;

import net.minecraft.client.animation.*;

public final class ActionAnimations {
    private ActionAnimations() {}
    public static final AnimationDefinition DASH_FORWARD = clip_dash_forward();
    public static final AnimationDefinition DASH_SIDE_RIGHT = clip_dash_side_right();
    public static final AnimationDefinition DASH_SIDE_LEFT = clip_dash_side_left();
    public static final AnimationDefinition JUMP = clip_jump();
    public static final AnimationDefinition GRAVITY_FIELD = clip_gravity_field();

    private static AnimationDefinition clip_dash_forward() {
        return AnimationDefinition.Builder.withLength(0.70833f)
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(22.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(22.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, -1.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 4.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-2.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, -0.956708581f, -2.309698831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, -0.956708581f, -2.309698831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(24.1485f, -20.7047f, -9.007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(24.1485f, -20.7047f, -9.007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-9.6586f, 27.8091f, 6.9309f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(7.9309f, 27.2308f, 12.5315f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-45.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-55.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(29.9892f, 5.9537f, -9.8985f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(36.9006f, 1.4845f, -16.4324f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0.199962503f, -0.844314025f, 0.497140649f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0.199962503f, -0.844314025f, 0.497140649f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-30.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-35.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-0.0f, -7.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-0.0f, -10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-57.4753f, 2.1083f, 1.3439f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-64.9753f, 2.1083f, 1.3439f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(67.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(77.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(10.027f, -6.5193f, -6.2268f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(15.027f, -6.5193f, -6.2268f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).build();
    }

    private static AnimationDefinition clip_dash_side_right() {
        return AnimationDefinition.Builder.withLength(0.70833f)
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0.4369f, -4.9809f, -15.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.4369f, -4.9809f, -15.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(22.0182f, 4.7511f, -11.5752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(29.0616f, 7.1984f, -15.9594f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, -1.25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, -1.25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(22.8117f, -9.2318f, -3.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(22.8117f, -9.2318f, -3.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-45.9929f, 10.5453f, -10.7285f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-49.2058f, 5.1149f, -15.9522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -47.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -45.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, -0.0f, 10.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.3873f, 1.2988f, 19.9161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-0.0f, -10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-0.0f, -10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-0.0f, -15.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-0.0f, -15.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-12.2128f, 2.6851f, 12.2126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-17.2128f, 2.6851f, 12.2126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(36.8384f, 7.5713f, -9.9752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(44.3384f, 7.5713f, -9.9752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, 5.0f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.7096f, 4.6691f, -14.9869f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(25.0f, -0.0f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(35.0f, -0.0f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).build();
    }

    private static AnimationDefinition clip_dash_side_left() {
        return AnimationDefinition.Builder.withLength(0.70833f)
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0.4369f, 4.9809f, 15.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.4369f, 4.9809f, 15.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(22.0182f, -4.7511f, 11.5752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(29.0616f, -7.1984f, 15.9594f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, -1.25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, -1.25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(22.8117f, 9.2318f, 3.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(22.8117f, 9.2318f, 3.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 45.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, -0.0f, -10.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.3873f, -1.2988f, -19.9161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-45.9929f, -10.5453f, 10.7285f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-49.2058f, -5.1149f, 15.9522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 47.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-0.0f, 15.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-0.0f, 15.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, -5.0f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.7096f, -4.6691f, 14.9869f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(25.0f, -0.0f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(35.0f, -0.0f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-12.2128f, -2.6851f, -12.2126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-17.2128f, -2.6851f, -12.2126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(36.8384f, -7.5713f, 9.9752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(44.3384f, -7.5713f, 9.9752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).build();
    }

    private static AnimationDefinition clip_jump() {
        return AnimationDefinition.Builder.withLength(0.66667f)
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-2.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-2.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, -2.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.0f, -2.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -30.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(40.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(40.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-22.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-22.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -1.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, -0.956708581f, -2.309698831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.0f, -0.956708581f, -2.309698831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(-0.0f, -0.043577871f, 0.498097349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(-0.0f, -0.043577871f, 0.498097349f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(22.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(22.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(19.2633f, 15.1889f, 13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(19.2633f, 15.1889f, 13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-140.1076f, 3.2116f, -3.8342f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-140.1076f, 3.2116f, -3.8342f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-27.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-42.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(19.2633f, -15.1889f, -13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(19.2633f, -15.1889f, -13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-140.1076f, -3.2116f, 3.8342f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-140.1076f, -3.2116f, 3.8342f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, -1.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-42.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, 10.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-29.561f, 35.3563f, 10.0444f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-29.561f, 35.3563f, 10.0444f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-0.0f, 15.0f, 10.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-0.0f, 15.0f, 10.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(52.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(52.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(9.9627f, 0.8672f, -4.9244f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(9.9627f, 0.8672f, -4.9244f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-29.561f, -35.3563f, -10.0444f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-29.561f, -35.3563f, -10.0444f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-0.0f, -15.0f, -10.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-0.0f, -15.0f, -10.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(7.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(52.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(52.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(9.9627f, -0.8672f, 4.9244f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(9.9627f, -0.8672f, 4.9244f), AnimationChannel.Interpolations.CATMULLROM)
                )).build();
    }

    private static AnimationDefinition clip_gravity_field() {
        return AnimationDefinition.Builder.withLength(1.5f)
                .addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-1.3185f, 9.9136f, -7.6143f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-1.3185f, 9.9136f, -7.6143f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-1.3185f, 9.9136f, -7.6143f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-1.3185f, 9.9136f, -7.6143f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(5.1896f, -13.6081f, 10.2029f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(3.3377f, -14.1666f, 17.9076f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(5.1896f, -13.6081f, 10.2029f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5.1896f, -13.6081f, 10.2029f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.022221916f, -0.50138913f, -0.246201396f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.posVec(-0.022221916f, -0.50138913f, -0.246201396f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.posVec(-0.022221916f, -0.50138913f, -0.246201396f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.022221916f, -0.50138913f, -0.246201396f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-58.2768f, -3.9571f, -17.1703f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-47.6822f, -9.5325f, -22.2238f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-96.4607f, -13.5663f, 25.7694f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-96.4607f, -13.5663f, 25.7694f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-12.5f, -0.0f, -15.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-11.9385f, -3.7318f, -32.1095f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-0.0f, -20.0f, -20.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-0.0f, -20.0f, -20.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-82.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-90.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-50.2135f, -9.9442f, 25.0404f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-50.2135f, -9.9442f, 25.0404f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.0f, KeyframeAnimations.posVec(-0.0f, 0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.130525294f, -0.99144498f, 0.000001046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.posVec(-0.130525294f, -0.99144498f, 0.000001046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.posVec(-0.130525294f, -0.987672323f, -0.086409082f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.130525294f, -0.987672323f, -0.086409082f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-49.7574f, 5.7385f, 4.8372f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-47.2051f, 18.8895f, 16.6854f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-26.6613f, -37.8094f, 22.3719f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-26.6613f, -37.8094f, 22.3719f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-0.0f, -7.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-0.0f, -15.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-0.0f, -7.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-0.0f, -7.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-0.0f, -7.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-0.0f, -7.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-0.0f, -7.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-0.0f, -7.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-47.5f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-42.5f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-42.5f, 22.5f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(62.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(69.8413f, 7.0453f, -2.5781f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(62.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(62.5f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-0.0f, -15.0f, -5.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-5.0f, -15.0f, -5.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-0.0f, -15.0f, -5.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-0.0f, -15.0f, -5.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0f, KeyframeAnimations.degreeVec(-0.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(20.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(29.6217f, -4.9809f, 8.6822f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(20.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(20.0f, -0.0f, 0.0f), AnimationChannel.Interpolations.CATMULLROM)
                )).build();
    }
}
