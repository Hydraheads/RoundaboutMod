package net.hydra.jojomod.client.models.cmoon.animations;

import net.hydra.jojomod.client.models.stand.animations.StandAnimations;
import net.minecraft.client.animation.*;

public final class UltimateAnimations {
    private UltimateAnimations() {}

    public static final AnimationDefinition POSE = pose();
    public static final AnimationDefinition BARRAGE = barrage();
    public static final AnimationDefinition AERIAL_BARRAGE = aerial_barrage();
    public static final AnimationDefinition IDLE = idle();
    public static final AnimationDefinition CRUSH = crush();
    public static final AnimationDefinition GRAVITY_PUNCH = gravity_punch();
    public static final AnimationDefinition GRAVITY_CHANGE = gravity_change();
    public static final AnimationDefinition COUNTER = counter();
    public static final AnimationDefinition FLOAT = floatPose();
    public static final AnimationDefinition FLOAT_HIT = float_hit();
    public static final AnimationDefinition GRAVITY_FIELD = gravity_field();
    public static final AnimationDefinition IDLE_2 = idle_2();
    public static final AnimationDefinition DASH_BACKWARDS = dash_backwards();
    public static final AnimationDefinition DASH_FORWARD = dash_forward();
    public static final AnimationDefinition DASH_SIDE_RIGHT = dash_side_right();
    public static final AnimationDefinition DASH_SIDE_LEFT = dash_side_left();
    public static final AnimationDefinition JUMP = jump();
    public static final AnimationDefinition COMBO_1 = combo_1();
    public static final AnimationDefinition COMBO_2 = combo_2();
    public static final AnimationDefinition COMBO_3 = combo_3();
    public static final AnimationDefinition WALK = walk();
    public static final AnimationDefinition RUN = run();

    private static final AnimationDefinition GUARD_WALK = GuardWalkAnimation.build(WALK);
    private static final AnimationDefinition NORMAL_COMBO_1 = normalPunch1();
    private static final AnimationDefinition NORMAL_COMBO_2 = normalPunch2();
    private static final AnimationDefinition NORMAL_COMBO_3 = normalPunch3();
    public static final AnimationDefinition BLOCK = block();

    public static AnimationDefinition forClip(AnimationDefinition clip) {
        if (clip == StandAnimations.BLOCK) return BLOCK;
        if (clip == AuthorAnimations.BARRAGE) return BARRAGE;
        if (clip == AuthorAnimations.GRAVITY_PUNCH) return GRAVITY_PUNCH;
        if (clip == AuthorAnimations.COUNTER) return COUNTER;
        if (clip == AuthorAnimations.GRAVITY_CHANGE) return GRAVITY_CHANGE;
        if (clip == FinalStrikeAnimations.CRUSH) return CRUSH;
        if (clip == FlightAnimations.FLOAT) return FLOAT;
        if (clip == FlightAnimations.FLOAT_HIT) return FLOAT_HIT;
        if (clip == ActionAnimations.DASH_FORWARD) return DASH_FORWARD;
        if (clip == ActionAnimations.DASH_SIDE_LEFT) return DASH_SIDE_LEFT;
        if (clip == ActionAnimations.DASH_SIDE_RIGHT) return DASH_SIDE_RIGHT;
        if (clip == ActionAnimations.JUMP) return JUMP;
        if (clip == ActionAnimations.GRAVITY_FIELD) return GRAVITY_FIELD;
        if (clip == DashAnimations.DASH_BACKWARDS) return DASH_BACKWARDS;
        if (clip == ControlAnimations.IDLE_2) return IDLE_2;
        if (clip == ControlAnimations.COMBO_1) return COMBO_1;
        if (clip == ControlAnimations.COMBO_2) return COMBO_2;
        if (clip == ControlAnimations.COMBO_3) return COMBO_3;
        if (clip == StandAnimations.STAND_IDLE_FLOAT) return IDLE_2;
        if (clip == StandAnimations.IDLE_2) return IDLE_2;
        if (clip == StandAnimations.COMBO1) return NORMAL_COMBO_1;
        if (clip == StandAnimations.COMBO2) return NORMAL_COMBO_2;
        if (clip == StandAnimations.COMBO3) return NORMAL_COMBO_3;
        if (clip == StandAnimations.BARRAGE) return BARRAGE;
        if (clip == StandAnimations.MINING_BARRAGE) return MINING_BARRAGE;
        if (clip == StandAnimations.STAND_LEAP) return JUMP;
        if (clip == GuardWalkAnimation.CLIP) return GUARD_WALK;
        return clip;
    }

    public static final AnimationDefinition MINING_BARRAGE = AnimationDefinition.Builder
            .withLength(0.33333F).looping()
            .addAnimation("head2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(9.9627F, -0.8672F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.0833F, KeyframeAnimations.degreeVec(9.9627F, 0.8672F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(9.9627F, -0.8672F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(9.9627F, -0.8672F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(24.9727F, -0.1587F, 52.4894F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.0833F, KeyframeAnimations.degreeVec(-91.1709F, -19.2339F, 10.415F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(7.9028F, 1.2475F, 8.9138F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(24.9727F, -0.1587F, 52.4894F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.0833F, KeyframeAnimations.degreeVec(-6F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(-0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(-0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(7.9028F, 1.2475F, -8.9138F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(24.9727F, -0.1587F, -52.4894F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-91.1709F, 19.2339F, -10.415F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(7.9028F, 1.2475F, -8.9138F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-6F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0.1667F, KeyframeAnimations.posVec(0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-47F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(22F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(18F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("body2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(8.1704F, 11.2421F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.0833F, KeyframeAnimations.degreeVec(8.1704F, -11.2421F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(8.1704F, -11.2421F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(8.1704F, 11.2421F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(7.9028F, 1.2475F, -8.9138F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16667F, KeyframeAnimations.degreeVec(24.9727F, -0.1587F, -52.4894F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-91.1709F, 19.2339F, -10.415F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.degreeVec(7.9028F, 1.2475F, -8.9138F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16667F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-6F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0.16667F, KeyframeAnimations.posVec(0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(24.9727F, -0.1587F, 52.4894F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.08333F, KeyframeAnimations.degreeVec(-91.1709F, -19.2339F, 10.415F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16667F, KeyframeAnimations.degreeVec(7.9028F, 1.2475F, 8.9138F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.degreeVec(24.9727F, -0.1587F, 52.4894F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.08333F, KeyframeAnimations.degreeVec(-6F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16667F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(-0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.posVec(-0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(86.27F, 12.452F, -22.4763F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16667F, KeyframeAnimations.degreeVec(86.7122F, 7.4164F, -51.0652F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-17.7376F, 1.1535F, -19.142F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.degreeVec(86.27F, 12.452F, -22.4763F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16667F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-6F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0.16667F, KeyframeAnimations.posVec(0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(98.5157F, -2.4282F, 68.2903F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.08333F, KeyframeAnimations.degreeVec(-22.4035F, 1.8467F, 18.4203F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16667F, KeyframeAnimations.degreeVec(72.2899F, -9.2205F, 20.25F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.degreeVec(98.5157F, -2.4282F, 68.2903F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.08333F, KeyframeAnimations.degreeVec(-6F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16667F, KeyframeAnimations.degreeVec(-65F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.degreeVec(-85F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(-0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.33333F, KeyframeAnimations.posVec(-0.1F, 0F, 0F),
                            AnimationChannel.Interpolations.LINEAR)))
            .build();

    private static AnimationDefinition normalPunch1() {
        var builder = AnimationDefinition.Builder.withLength(0.4583f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(0f, 27.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, -37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.posVec(0f, 0f, 1.86f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(0f, 20f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-7.5f, -10f, -2.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(20f, 0f, 40f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-43.39f, 2.22f, 77.47f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.posVec(0f, -1.2f, 0.8f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.18f, -3.35f, -0.71f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(-118.3673f, 5.0785f, -19.3701f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-10.8673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.05f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(1.4741f, 0.9686f, -55.233f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-43.8184f, 0.5023f, -77.7301f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(1.4616f, 17.6426f, 4.454f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(-7.5f, -25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-2.747f, -25.8961f, -11.0333f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(5.1994f, -27.0899f, -8.7887f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-13.3457f, 29f, -13.8469f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-16.1346f, -2.2812f, -45.7739f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-58.3238f, 24.3171f, -53.338f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(20f, 0f, 40f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-63.39f, 2.22f, 77.47f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(0f, -1.2f, 0.8f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.18f, -3.35f, -0.71f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-118.3673f, 5.0785f, -19.3701f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-10.8673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.05f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(58.5301f, 13.7572f, -122.8283f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(38.6156f, -18.0197f, -129.7035f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(20f, 0f, 40f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(22.2876f, 11.4717f, 103.586f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(0f, -1.2f, 0.8f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-1.18f, -3.35f, 0.29f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-118.3673f, 5.0785f, -19.3701f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-10.8673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.05f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition normalPunch2() {
        var builder = AnimationDefinition.Builder.withLength(0.5f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(0f, -47.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, -2.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.posVec(0f, 0f, 1.86f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.5f, -10f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-5f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.39f, 2.22f, 77.47f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(-55.5369f, -2.7963f, 82.2025f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(34.196f, 8.9949f, 34.1358f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.18f, -3.35f, -0.71f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.posVec(-1.3f, -3.2f, 0.7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0.4f, -0.6f, 0.7f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.8673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-88.3673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-78.8249f, 10.0703f, -41.5123f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.8184f, 0.5023f, -77.7301f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(70.9654f, 1.9968f, -87.6204f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-54.0346f, 1.9968f, -87.6204f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(-101.2378f, 13.0027f, 74.2099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917f, KeyframeAnimations.degreeVec(-89.93f, 4.27f, 39.86f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-38.3526f, -7.4355f, 13.0643f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(1.4616f, 17.6426f, 4.454f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(-13.3459f, 32.6371f, 4.9032f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(19.15f, 32.64f, 4.9f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.747f, -25.8961f, -11.0333f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(-2.5165f, -10.9117f, -11.7571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-2.52f, -10.91f, -11.76f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-13.3457f, 29f, -13.8469f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-2.3904f, 48.6718f, 0.2083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(7.3274f, 8.9753f, -11.0625f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-58.3238f, 24.3171f, -53.338f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(15.7204f, -6.026f, -70.0362f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-68.0616f, 20.5299f, -95.3245f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-101.2378f, 13.0027f, 74.2099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-89.93f, 4.27f, 39.86f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-38.3526f, -7.4355f, 13.0643f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-63.39f, 2.22f, 77.47f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-75.2029f, -35.9653f, 76.1039f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(11.696f, 8.9949f, 34.1358f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.18f, -3.35f, -0.71f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(-1.3f, -3.2f, 0.7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0.4f, -0.6f, 0.7f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.8673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-88.3673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-78.8249f, 10.0703f, -41.5123f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(38.6156f, -18.0197f, -129.7035f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(106.5318f, 19.1016f, -135.6627f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(26.5878f, -7.0386f, -110.1524f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-101.2378f, 13.0027f, 74.2099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-89.93f, 4.27f, 39.86f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-38.3526f, -7.4355f, 13.0643f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.2876f, 11.4717f, 103.586f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(-7.6509f, 17.8625f, 116.054f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(70.5901f, -18.995f, 92.4167f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1.18f, -3.35f, 0.29f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(-1.3f, -3.2f, 0.7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0.4f, -0.6f, 0.7f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.8673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-88.3673f, 5.0785f, 3.1299f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-78.8249f, 10.0703f, -41.5123f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition normalPunch3() {
        var builder = AnimationDefinition.Builder.withLength(0.5f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -2.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(6f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(10.438f, 0.8579f, -6.9459f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(10.942f, 0.8335f, -7.9567f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.posVec(0f, 0f, 5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(1f, 0f, -2.1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-5f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(15.329f, 7.4785f, 7.5358f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(35.9925f, -74.2356f, -32.1171f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083f, KeyframeAnimations.degreeVec(0f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(34.196f, 8.9949f, 34.1358f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(34.2173f, 6.3202f, 68.668f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-39.7023f, 27.0826f, 87.633f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.4f, -0.6f, 0.7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.7f, -2f, 1.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.8249f, 10.0703f, -41.5123f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(-20.1226f, 1.936f, -7.2472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917f, KeyframeAnimations.degreeVec(-92.3f, 8.82f, -15.69f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-12.1707f, -3.9036f, -8.4196f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-54.0346f, 1.9968f, -87.6204f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(-29.1051f, -3.6178f, -82.6454f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(41.3745f, -23.1241f, -43.5674f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-38.3526f, -7.4355f, 13.0643f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(-77.3673f, -13.1952f, 35.1867f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-108.9379f, -5.8145f, 59.4281f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(-37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(19.15f, 32.64f, 4.9f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(21.305f, 7.2575f, 7.0847f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(8.1383f, 65.9777f, 13.9258f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.52f, -10.91f, -11.76f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(-17.9638f, -33.3851f, -10.6054f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-15.2529f, -11.7953f, -17.5305f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667f, KeyframeAnimations.degreeVec(37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(72.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.3274f, 8.9753f, -11.0625f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(4.1831f, -1.9054f, -5.1228f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-5.5388f, -1.8773f, 7.1304f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0.9663f, -0.0053f, -0.0006f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-68.0616f, 20.5299f, -95.3245f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-62.4088f, 11.2059f, -40.6948f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(3.5564f, -7.255f, -95.9366f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-38.3526f, -7.4355f, 13.0643f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-77.3673f, -13.1952f, 35.1867f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-108.9379f, -5.8145f, 59.4281f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(11.696f, 8.9949f, 34.1358f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-9.2272f, 9.6407f, 61.8762f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-67.1485f, 4.4712f, 98.2008f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.4f, -0.6f, 0.7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.7f, -2f, 1.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.8249f, 10.0703f, -41.5123f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-20.1226f, 1.936f, -7.2472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-92.3f, 8.82f, -15.69f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-12.1707f, -3.9036f, -8.4196f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(26.5878f, -7.0386f, -110.1524f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(57.1012f, -8.6311f, -67.7339f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(76.9656f, -20.1841f, -24.9922f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2.3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-38.3526f, -7.4355f, 13.0643f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-77.3673f, -13.1952f, 35.1867f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-108.9379f, -5.8145f, 59.4281f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(70.5901f, -18.995f, 92.4167f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(54.2173f, 6.3202f, 68.668f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(348.4097f, 18.5982f, 439.8577f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.4f, -0.6f, 0.7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-0.7f, -2f, 1.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.8249f, 10.0703f, -41.5123f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-20.1226f, 1.936f, -7.2472f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-92.3f, 8.82f, -15.69f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-12.1707f, -3.9036f, -8.4196f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition block() {
        var builder = AnimationDefinition.Builder.withLength(0.25f);
        builder.addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(12f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.posVec(0f, -0.4f, -2.6f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(-58.57f, -25.05f, 9.34f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(-58.57f, 25.05f, -9.34f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(-31f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(-4f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(72f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(21f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16767f, KeyframeAnimations.degreeVec(72f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(8f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -0.3f, -2.3f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(0f, -0.3f, -2.3f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-72.4581f, 53.4418f, -30.4834f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-86.3142f, 66.0728f, -55.0612f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -2f, -1f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-72.4581f, -53.4418f, 30.4834f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-86.3142f, -66.0728f, 55.0612f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -2f, -1f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-136.8537f, -14.3086f, 20.3633f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-137.4626f, -31.752f, 21.9017f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -3f, 1f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-136.8537f, 14.3086f, -20.3633f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-137.4626f, 31.752f, -21.9017f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -3f, 1f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        return builder.build();
    }

    private static AnimationDefinition pose() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1f);
        builder.addAnimation("stand", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-52.9935f, -56.3337f, 11.4f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-67.5f, -85f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.posVec(0f, 0f, 3f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(19.2529f, 52.3401f, 3.1116f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.posVec(-1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(10f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-18.403f, -10.614f, 25.0437f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(107.5f, 0f, 5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 0f, 77.5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(107.5f, 0f, -5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 0f, -77.5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 0f, 20f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 0f, 102.5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 0f, -55f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.LINEAR)));
        return builder.build();
    }

    private static AnimationDefinition barrage() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.23447f).looping();
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 76.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-77.554189538f, 29.854756532f, 81.679017909f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(-43.984415302f, 29.67248205f, 100.945244815f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 76.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(38.810007417f, 35.349109411f, 64.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(38.810007417f, 35.349109411f, 64.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 76.913266746f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(-0.743736303f, -3.705633377f, -3.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.posVec(-0.743736303f, -3.705633377f, -1.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(-0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-96.660672541f, -3.455327221f, -27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-96.660672541f, -3.455327221f, -27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -76.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(38.810007417f, -35.349109411f, -64.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(38.810007417f, -35.349109411f, -64.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -76.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-77.554189538f, -29.854756532f, -81.679017909f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-43.984415302f, -29.67248205f, -100.945244815f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -76.913266746f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.posVec(0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(0.743736303f, -3.705633377f, -3.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(0.743736303f, -3.705633377f, -1.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-96.660672541f, 3.455327221f, 27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(-96.660672541f, 3.455327221f, 27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.382683432f, 0.923879533f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.424169518f, 2.19546811f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("body2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(0.4406689f, -9.990384523f, -2.538516462f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(0.4406689f, -9.990384523f, -2.538516462f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(0.4406689f, 9.990384523f, 2.538516462f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(0.4406689f, 9.990384523f, 2.538516462f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.601411599f, -1.907433901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(0f, -0.601411599f, -1.907433901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(0f, -0.601411599f, -1.907433901f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(12.641678127f, -7.15101859f, -2.267079806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(13.84359018f, -21.405839621f, -7.099990751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(12.641678127f, 7.15101859f, 2.267079806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(13.84359018f, 21.405839621f, 7.099990751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(7.497623569f, 0.109013935f, -2.497623569f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(4.997623569f, 0.109013935f, -2.497623569f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(4.997623569f, -0.109013935f, 2.497623569f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(4.997623569f, -0.109013935f, 2.497623569f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1.414239358f, -2.944048098f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(0f, -1.414239358f, -2.944048098f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(0f, -1.414239358f, -2.944048098f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(1f, 1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 35f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(0.020790149f, -9.750599192f, -20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(4.330383525f, -0.525431906f, -31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-0.55f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(0.020790149f, 9.750599192f, 20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(2.365081608f, -0.54982086f, 35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(-1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -146.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(68.810007417f, -35.349109411f, -101.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(53.810007417f, -15.349109411f, -119.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -76.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-77.554189538f, -42.854756532f, -96.679017909f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-33.984415302f, -39.67248205f, -105.945244815f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -146.913266746f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.posVec(0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(0.743736303f, -3.705633377f, -3.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(0.743736303f, -3.705633377f, -1.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-96.660672541f, 3.455327221f, 27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(-96.660672541f, 3.455327221f, 27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 146.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-77.554189538f, 42.354756532f, 96.679017909f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(-33.984415302f, 39.67248205f, 105.945244815f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 76.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(68.810007417f, 35.349109411f, 101.589358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(53.810007417f, 15.349109411f, 119.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 146.913266746f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(-0.743736303f, -3.705633377f, -3.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.posVec(-0.743736303f, -3.705633377f, -1.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(-0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-96.660672541f, -3.455327221f, -27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-96.660672541f, -3.455327221f, -27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -29.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(38.810007417f, -35.349109411f, -64.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(38.810007417f, -35.349109411f, -64.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -76.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-7.554189538f, -4.854756532f, -90.679017909f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(26.984415302f, -9.67248205f, -68.945244815f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(28.052084455f, -18.18157184f, -29.913266746f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.posVec(0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(0.743736303f, -3.705633377f, -3.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(0.743736303f, -3.705633377f, -1.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-96.660672541f, 3.455327221f, 27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(-96.660672541f, 3.455327221f, 27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 29.413266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-7.97f, 4.23f, 90.74f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(26.015584698f, 9.67248205f, 68.445244815f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 76.913266746f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(38.810007417f, 35.349109411f, 64.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(38.810007417f, 35.349109411f, 64.089358187f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(28.052084455f, 18.18157184f, 29.413266746f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(-0.743736303f, -3.705633377f, -3.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.posVec(-0.743736303f, -3.705633377f, -1.500840894f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(-0.57f, -3.11f, -0.23f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-0.569157088f, -3.114120936f, -0.229703903f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.06699f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-96.660672541f, -3.455327221f, -27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-96.660672541f, -3.455327221f, -27.298870708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(-97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 35f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(0.020790149f, -9.750599192f, -20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM4", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM4", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(4.330383525f, -0.525431906f, -31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM5", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-0.55f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM5", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM5", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM5", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM6", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM6", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 35f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(0.020790149f, -9.750599192f, -20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM6", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM6", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(2.365081608f, -0.54982086f, 35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM7", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(-1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM7", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM7", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM7", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11723f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM8", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM8", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18422f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.degreeVec(4.330383525f, -0.525431906f, -31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM8", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.posVec(-0.55f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM8", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0335f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08374f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.15073f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23447f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition aerial_barrage() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.24748f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(61.5786f, -31.2059f, -49.9387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(61.5786f, -31.2059f, -49.9387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(61.5786f, -31.2059f, -49.9387f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 1f, 12f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, 1f, 12f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, 1f, 12f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.2363f, 25.3528f, -9.1571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-44.8555f, 21.7753f, -13.1953f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-44.8555f, 21.7753f, -13.1953f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-43.2363f, 25.3528f, -9.1571f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-39.1122f, 31.95f, -0.5827f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-39.1122f, 31.95f, -0.5827f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-43.2363f, 25.3528f, -9.1571f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.posVec(0f, 0f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.posVec(0f, 0f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(3.2221f, -3.327f, 1.7939f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(3.2221f, -3.327f, 1.7939f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, 12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0f, 27.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(0f, 27.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0f, 12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 55f, 65f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-37.0117f, 60.9265f, 80.2758f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-37.0117f, 60.9265f, 80.2758f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, 55f, 65f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(55.8019f, 49.0073f, 72.3486f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(55.8019f, 49.0073f, 72.3486f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0f, 55f, 65f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-85.3118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-32.8118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-32.8118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-85.3118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-92.8118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-92.8118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-85.3118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -55f, -65f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(22.4148f, -53.665f, -61.993f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(22.4148f, -53.665f, -61.993f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, -55f, -65f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-108.0241f, -15.6785f, -49.0683f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-108.0241f, -15.6785f, -49.0683f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0f, -55f, -65f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(0.565519369f, -1.008165892f, -2.185267297f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(0.565519369f, -1.008165892f, -2.185267297f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-97.8115f, 20.0244f, 12.0609f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-97.8115f, 20.0244f, 12.0609f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-40.6994f, -11.3507f, 8.5487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-40.6994f, -11.3507f, 8.5487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.2219f, 17.4507f, 1.133f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(5.1562f, 14.9609f, 0.8976f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(5.1562f, 14.9609f, 0.8976f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(5.2219f, 17.4507f, 1.133f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(5.3898f, 22.4293f, 1.6247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(5.3898f, 22.4293f, 1.6247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(5.2219f, 17.4507f, 1.133f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.1972f, 17.4607f, 0.9091f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(5.1972f, 17.4607f, 0.9091f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(5.1972f, 17.4607f, 0.9091f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0.329f, 7.4928f, 5.0215f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(5.329f, 7.4928f, 5.0215f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(5.329f, 7.4928f, 5.0215f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0.329f, 7.4928f, 5.0215f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-4.671f, 7.4928f, 5.0215f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-4.671f, 7.4928f, 5.0215f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0.329f, 7.4928f, 5.0215f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(24.8119f, -3.1622f, 6.8042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(29.8119f, -3.1622f, 6.8042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(29.8119f, -3.1622f, 6.8042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(24.8119f, -3.1622f, 6.8042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(32.3119f, -3.1622f, 6.8042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(32.3119f, -3.1622f, 6.8042f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(24.8119f, -3.1622f, 6.8042f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-66.8662f, 0.2138f, -12.4753f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-71.8662f, 0.2138f, -12.4753f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-71.8662f, 0.2138f, -12.4753f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-66.8662f, 0.2138f, -12.4753f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-61.8662f, 0.2138f, -12.4753f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-61.8662f, 0.2138f, -12.4753f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-66.8662f, 0.2138f, -12.4753f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(92.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(97.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(92.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(87.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(87.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(92.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.posVec(0f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(0f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-60.149f, 18.179f, -18.8334f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-60.149f, 18.179f, -18.8334f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-60.149f, 18.179f, -18.8334f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-60.149f, 18.179f, -18.8334f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("BAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, 1f, 3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 35f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0.020790149f, -9.750599192f, -20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(4.330383525f, -0.525431906f, -31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(-0.55f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM3", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0.020790149f, 9.750599192f, 20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(2.365081608f, -0.54982086f, 35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(-1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM3", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(37.436f, -51.3417f, -144.959f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(22.0304f, -49.6629f, -147.695f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(40.7658f, -41.0648f, -144.9515f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(21.522f, -49.5228f, -142.8881f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-127.3374f, -38.3646f, -63.6363f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-115.773f, -45.5732f, -72.9298f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(37.436f, -51.3417f, -144.959f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(0.565519369f, 0.991834108f, -2.185267297f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(0.565519369f, 0.008165892f, -2.185267297f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-97.8115f, 20.0244f, 12.0609f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-97.8115f, 20.0244f, 12.0609f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-40.6994f, -11.3507f, 8.5487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-40.6994f, -11.3507f, 8.5487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(61.3135f, 47.6117f, 151.7104f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(4.8522f, 45.2053f, 139.821f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-19.7938f, 51.1464f, 142.0977f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(63.0774f, 59.7693f, 141.6261f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(85.4347f, 40.4723f, 113.4359f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(85.4347f, 40.4723f, 113.4359f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(61.3135f, 47.6117f, 151.7104f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.posVec(0f, 1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-84.0546f, -9.1941f, -10.2973f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-64.9509f, 15.9389f, -20.1177f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-42.0604f, 17.2405f, -24.4907f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-83.6954f, -6.4417f, -12.5365f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-92.8118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-92.8118f, -9.8901f, -2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-84.0546f, -9.1941f, -10.2973f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.3218f, -2.4845f, -29.1527f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(30.3668f, -8.5776f, -7.6584f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(34.9537f, -0.1524f, -2.251f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(33.5366f, -13.9827f, -34.1157f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-52.5159f, 29.5009f, -64.2636f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-62.4967f, 33.0152f, -60.9494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(10.3218f, -2.4845f, -29.1527f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.posVec(0f, -3f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(0.565519369f, -3.008165892f, -2.185267297f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(0.565519369f, -3.008165892f, -2.185267297f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-97.8115f, 20.0244f, 12.0609f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-97.8115f, 20.0244f, 12.0609f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-40.6994f, -11.3507f, 8.5487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-40.6994f, -11.3507f, 8.5487f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-85.3118f, 9.8901f, 2.7247f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(25.0216f, 37.1457f, 10.755f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-30.3594f, 36.6619f, 4.4727f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-26.7528f, 35.51f, 11.1938f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(43.729f, 57.1644f, 33.592f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(60.3285f, 45.4994f, 31.6656f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(77.804f, 48.305f, 35.1598f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(25.0216f, 37.1457f, 10.755f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-79.076f, 0.4964f, -69.7714f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(-73.6989f, 44.0222f, -65.831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.066f, KeyframeAnimations.degreeVec(-93.3607f, 21.1783f, -92.1223f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(-79.3984f, 10.6656f, -83.14f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-82.1739f, -6.6839f, -68.4258f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-80.9214f, -4.8393f, -80.8524f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(-79.076f, 0.4964f, -69.7714f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 35f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0.020790149f, -9.750599192f, -20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM4", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM4", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(4.330383525f, 0.525431906f, 31.851141173f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(-4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(-0.45f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM4", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.18149f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM5", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM5", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM5", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(2.365081608f, -0.54982086f, 35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(0f, 5f, 10f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM5", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(-1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(-5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM5", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-2.7511f, -34.19659f, 1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(0.020790149f, 9.750599192f, 20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, 10.099413508f, 10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM6", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(-7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(-6f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM6", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM6", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 35f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0.020790149f, -9.750599192f, -20.401514369f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM6", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(0f, 1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM6", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(4.330383525f, -0.525431906f, -31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM7", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(-0.55f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM7", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM7", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(4.330383525f, -0.525431906f, -31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM7", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(-0.55f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM7", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM8", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM8", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM8", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.degreeVec(0f, -5f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.365081608f, 0.54982086f, -35.439454884f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM8", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.posVec(5f, 1f, -22f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(8.25f, 3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(1.45f, -2f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM8", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.11549f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.degreeVec(-2.7511f, 34.19659f, -1.17751f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.degreeVec(4.330383525f, -0.525431906f, -31.851141173f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.degreeVec(2.536954331f, -10.099413508f, -10.442775126f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.posVec(7f, 0f, 7f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.posVec(-0.55f, -1f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.posVec(4f, -2f, -21f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.033f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08249f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.14849f, KeyframeAnimations.scaleVec(1f, 1f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.23098f, KeyframeAnimations.scaleVec(1.675f, 1.675f, 0.2f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition idle() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.41667f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.66667f, KeyframeAnimations.posVec(0f, 1f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.91667f, KeyframeAnimations.degreeVec(0f, 125f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 117.5f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.91667f, KeyframeAnimations.degreeVec(0f, 242.5f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2f, KeyframeAnimations.degreeVec(0f, 235f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.91667f, KeyframeAnimations.degreeVec(0f, 367.5f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 360f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 47.5f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(10.7672f, 49.9007f, 7.7735f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.58333f, KeyframeAnimations.degreeVec(-4.4686f, 46.0331f, -3.0759f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 47.5f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.036837954f, -0.040203239f, 1.248810099f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -27.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.58333f, KeyframeAnimations.degreeVec(0f, 0f, -32.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -27.5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -47.5f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(10.7672f, -49.9007f, -7.7735f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.58333f, KeyframeAnimations.degreeVec(-4.4686f, -46.0331f, 3.0759f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -47.5f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.036837954f, -0.040203239f, 1.248810099f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 27.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(0f, 0f, 20f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.58333f, KeyframeAnimations.degreeVec(0f, 0f, 32.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 27.5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(252.4064f, -1.3427f, 248.2656f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(97.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-114.4256f, -11.0199f, 72.9563f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(97.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(19.4705f, -45.1865f, -67.3123f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(29.0215f, -42.2559f, -73.596f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.75f, KeyframeAnimations.degreeVec(16.089f, -45.9859f, -65.0055f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(19.4705f, -45.1865f, -67.3123f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.129583335f, 1.232723477f, 1.824673756f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 25f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, 0f, 15f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(0f, 0f, 35f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 25f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(19.4705f, 45.1865f, 67.3123f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(29.0215f, 42.2559f, 73.596f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.75f, KeyframeAnimations.degreeVec(16.089f, 45.9859f, 65.0055f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(19.4705f, 45.1865f, 67.3123f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1.129583335f, 1.232723477f, 1.824673756f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -25f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, 0f, -15f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(0f, 0f, -35f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -25f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.5588f, -28.5363f, 8.9004f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.41667f, KeyframeAnimations.degreeVec(-4.5451f, -34.697f, 6.5947f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.66667f, KeyframeAnimations.degreeVec(-9.5588f, -28.5363f, 8.9004f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-9.5588f, -28.5363f, 8.9004f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.53568028f, 0.584594596f, -0.966331101f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 25f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, 0f, 17.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.66667f, KeyframeAnimations.degreeVec(0f, 0f, 30f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 25f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.5588f, 28.5363f, -8.9004f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.41667f, KeyframeAnimations.degreeVec(-4.5451f, 34.697f, -6.5947f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.66667f, KeyframeAnimations.degreeVec(-9.5588f, 28.5363f, -8.9004f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-9.5588f, 28.5363f, -8.9004f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.53568028f, 0.584594596f, -0.966331101f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -25f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, 0f, -17.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.66667f, KeyframeAnimations.degreeVec(0f, 0f, -30f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, -25f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-86.6107f, 42.45f, 2.289f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_side", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.5f, -0.5f, -5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-86.6107f, -42.45f, -2.289f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.5f, -0.5f, -5f), AnimationChannel.Interpolations.LINEAR)));
        return builder.build();
    }

    private static AnimationDefinition crush() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.625f);
        builder.addAnimation("stand", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.posVec(0f, 0f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.posVec(0f, 0f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(1f, 0f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(1f, 0f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(153.4755f, -54.5401f, -157.783f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(170.7518f, -57.1593f, -172.2099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(-12.6695f, 1.2926f, -14.9455f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(-12.6695f, 1.2926f, -14.9455f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.posVec(-1f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.posVec(-1f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-5.4068f, 77.5697f, 69.4992f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-5.4068f, 77.5697f, 69.4992f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(-90.8397f, 6.6246f, -25.5351f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(-90.8516f, 11.624f, -25.6098f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(25f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(25f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.9068f, -77.5697f, -69.4992f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-20.4068f, -77.5697f, -69.4992f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(-90.8397f, -6.6246f, 25.5351f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(-90.8516f, -11.624f, 25.6098f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(25f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(25f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-24.8326f, 18.4379f, 6.2494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-24.8326f, 18.4379f, 6.2494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(-49.8326f, 18.4379f, 6.2494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(-37.3326f, 18.4379f, 6.2494f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(50f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(7.6674f, -18.4379f, -6.2494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(7.6674f, -18.4379f, -6.2494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(12.6674f, -18.4379f, -6.2494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(5.1674f, -18.4379f, -6.2494f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(47.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.9068f, -77.5697f, -69.4992f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-20.4068f, -77.5697f, -69.4992f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(-90.8397f, -6.6246f, 25.5351f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(-88.0452f, -23.855f, 16.4692f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -4f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, -6f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.posVec(1f, -3f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.posVec(0f, -2f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(25f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(25f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.9068f, 77.5697f, 69.4992f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-20.4068f, 77.5697f, 69.4992f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(-90.8397f, 6.6246f, -25.5351f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(-88.0452f, 23.855f, -16.4692f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -4f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, -6f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.posVec(-1f, -3f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.posVec(0f, -2f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(25f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(25f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(15.8934f, 7.9936f, 12.7342f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(34.8696f, -78.857f, -70.4061f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(120.2703f, -37.4584f, -197.662f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(118.8239f, -36.43f, -156.0092f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -4f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, -3f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.posVec(-1f, -3.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.posVec(-1f, -2.5f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(25f, 0f, 72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(22.9097f, 10.2885f, 49.5903f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(15.8934f, -7.9936f, -12.7342f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(34.8696f, 78.857f, 70.4061f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(120.2703f, 37.4584f, 197.662f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(118.8239f, 36.43f, 156.0092f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -4f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, -3f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.posVec(1f, -3.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.posVec(1f, -2.5f, 2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.29167f, KeyframeAnimations.degreeVec(25f, 0f, -72.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625f, KeyframeAnimations.degreeVec(22.9097f, -10.2885f, -49.5903f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition gravity_punch() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.95833f);
        builder.addAnimation("stand", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 40f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, 40f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(0f, -32.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, -1f, -4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(18.4923f, -28.9167f, -3.6642f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(86.1082f, 73.5255f, 91.9219f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(89.2383f, 73.8797f, 94.7292f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-150.4304f, -72.7035f, 129.1595f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.91667f, KeyframeAnimations.degreeVec(-169.6266f, -51.3297f, 176.705f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-1f, -3.75f, -6.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(-1f, -3.75f, -6.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(-0.5f, 0f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.875f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(60.5722f, 19.7355f, 2.0568f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(60.5722f, 19.7355f, 2.0568f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(5.7251f, -29.4987f, -11.5083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -0.25f, -2.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, -0.25f, -2.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-12.5f, 0f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-37.7838f, -14.2402f, -40.1045f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-57.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-22.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-100f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(30.4286f, 11.8215f, 2.5518f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(30.4286f, 11.8215f, 2.5518f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(7.5f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(12.5f, 20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-49.9492f, 10.6112f, 18.5694f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-49.9492f, 10.6112f, 18.5694f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-87.2941f, -22.4774f, -1.035f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-67.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(77.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(77.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(14.9929f, -0.3262f, -22.5214f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(14.9929f, -0.3262f, -22.5214f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(19.8135f, -25.776f, -10.2624f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(14.8135f, -25.776f, -10.2624f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(37.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-57.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-22.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-100f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.375f, KeyframeAnimations.degreeVec(0f, 0f, 37.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-12.5f, 0f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-37.7838f, -14.2402f, -40.1045f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-57.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-22.5f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-100f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-12.5f, 0f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-37.7838f, -14.2402f, -40.1045f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(52.8112f, 16.6658f, 58.7674f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(52.8112f, 16.6658f, 58.7674f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-101.9488f, 34.9618f, 1.7495f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-87.3396f, 19.9801f, 0.9095f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_side", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.5f, -1f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-62.1541f, 3.0273f, 4.5105f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-62.1541f, 3.0273f, 4.5105f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(43.3648f, -18.2689f, -37.1585f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(62.2201f, -7.2686f, -43.2565f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.95833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1.5f, -1.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.posVec(0f, -0.5f, -0.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.95833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition gravity_change() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.70833f);
        builder.addAnimation("stand", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(0f, 50f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(55f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.posVec(0f, 1f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.posVec(0f, -6f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, -6f, 2f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(32.5f, -32.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(3.0094f, 0.7548f, -0.6955f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(18.0094f, 0.7548f, -0.6955f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.posVec(0f, -1f, -4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, -1f, -4f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-5f, 12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(12.5f, -25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(12.5f, -25f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.posVec(0f, 0f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0f, -2f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(32.1041f, -5.3539f, 98.4588f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-71.6295f, 23.271f, 7.2083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-89.1295f, 23.271f, 7.2083f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-47.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-15f, 0f, -15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(52.785f, 31.3842f, -27.0056f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(58.699f, 6.3772f, -9.2902f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-30f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-84.9233f, 9.9616f, 0.8804f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-84.9233f, 9.9616f, 0.8804f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-20f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(0f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-67.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-67.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.posVec(0f, 0f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0f, -2f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(15.8372f, 14.5683f, 13.9687f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(40f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-18.2939f, -16.6657f, 5.4161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-25f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-25f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(112.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(112.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(0f, 90f, -90f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625f, KeyframeAnimations.degreeVec(2.9828f, 77.0021f, 11.8379f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95833f, KeyframeAnimations.degreeVec(4.5562f, -0.1877f, -79.7997f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.20833f, KeyframeAnimations.posVec(7.25f, -7.25f, 3.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625f, KeyframeAnimations.posVec(3.87f, -0.65f, 9.12f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95833f, KeyframeAnimations.posVec(8f, -3.5f, -7f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.875f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.95833f, KeyframeAnimations.scaleVec(0f, 0f, 1f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(27.3465f, -33.4255f, -80.102f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(3.3705f, -23.271f, -7.2083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-9.1295f, -23.271f, -7.2083f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(0f, 7.4999f, 89.9999f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-1.6322f, 7.3211f, 77.3956f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(27.3465f, 33.4255f, 80.102f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(3.3705f, 23.271f, 7.2083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-9.1295f, 23.271f, 7.2083f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(0f, -7.4999f, -89.9999f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-1.6322f, -7.3211f, -77.3956f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-15f, 0f, -15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(58.699f, 6.3772f, -9.2902f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(58.699f, 6.3772f, -9.2902f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-30f, 0f, 15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-84.9233f, 9.9616f, 0.8804f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-84.9233f, 9.9616f, 0.8804f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(32.1041f, -5.3539f, 98.4588f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-89.7523f, 47.3108f, -87.0491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-63.0381f, 37.5707f, -84.4248f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(12.696f, -28.4999f, -37.6199f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-8.4396f, -31.9862f, -13.1476f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition counter() {
        var builder = AnimationDefinition.Builder.withLength(1.75f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, -1.25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, -1.25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, -32.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0f, 0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(15f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.79167f, KeyframeAnimations.degreeVec(-177.0679f, -85.4437f, 177.214f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(156.45f, -84.5741f, -157.7947f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(2.5f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("upper_chest_only", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(2f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-57.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-3.5798f, 41.2304f, 18.2412f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.degreeVec(-45.7182f, 58.5742f, 21.9387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-78.6611f, 17.3078f, 25.3855f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-57.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-57.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-27.8478f, -3.3204f, -44.8528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.7811f, 16.786f, -4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-72.7811f, 16.786f, -4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-85.25f, -41.22f, 44.67f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-85.2504f, -41.2233f, 44.6674f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(-2f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(-1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(-1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-57.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-3.5798f, -41.2304f, -18.2412f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.degreeVec(-45.7182f, -58.5742f, -21.9387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-78.6611f, -17.3078f, -25.3855f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-57.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-57.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-27.8478f, 3.3204f, 44.8528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.7811f, -16.786f, 4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-72.7811f, -16.786f, 4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-85.25f, 41.22f, -44.67f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-85.2504f, 41.2233f, -44.6674f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-35.0194f, 44.3984f, 1.4349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-30.0194f, 44.3984f, 1.4349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-27.5194f, 44.3984f, 1.4349f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-35.0194f, -44.3984f, -1.4349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-30.0194f, -44.3984f, -1.4349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-27.5194f, -44.3984f, -1.4349f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(0f, 0.5f, 0.5f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.125f, KeyframeAnimations.posVec(7.25f, -7f, 3.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(7.27036f, -6f, -0.89159f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625f, KeyframeAnimations.posVec(5.52542f, -5.75f, -0.37142f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.posVec(2.8655f, -4.5f, 1.03105f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.posVec(2.19838f, -1.25f, -0.02424f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(3.65558f, -2.5f, -3.31868f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.45833f, KeyframeAnimations.posVec(6.34486f, -6.5f, -2.36264f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.posVec(6.34486f, -6.5f, -2.36264f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(0f, 90f, -90f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(35.1977f, 26.5501f, -108.5983f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625f, KeyframeAnimations.degreeVec(-28.6373f, 27.5759f, -106.038f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.degreeVec(-63.6509f, -23.3956f, -51.3542f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-81.6812f, -19.0922f, -11.136f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-39.7084f, -32.5375f, 8.6805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.45833f, KeyframeAnimations.degreeVec(-4.7417f, -32.2956f, -30.1947f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(-4.7417f, -32.2956f, -30.1947f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.45833f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.29167f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.41667f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.625f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.08333f, KeyframeAnimations.posVec(8.75f, -3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(8.25f, -3f, 4.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(9.80053f, -1f, -0.72031f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(6.36881f, -0.75f, -0.90872f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95833f, KeyframeAnimations.posVec(3.9401f, 1.5f, 2.71783f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.08333f, KeyframeAnimations.posVec(4.65367f, 4.75f, 1.96864f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.41667f, KeyframeAnimations.posVec(6.95426f, 4.5f, -1.86311f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(9.10624f, -0.5f, -1.75046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75f, KeyframeAnimations.posVec(9.10624f, -0.5f, -1.75046f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(0f, 90f, -90f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(35.1977f, 26.5501f, -108.5983f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-28.6373f, 27.5759f, -106.038f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95833f, KeyframeAnimations.degreeVec(-63.6509f, -23.3956f, -51.3542f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.08333f, KeyframeAnimations.degreeVec(-81.6812f, -19.0922f, -11.136f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.41667f, KeyframeAnimations.degreeVec(-39.7084f, -32.5375f, 8.6805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-4.7417f, -32.2956f, -30.1947f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75f, KeyframeAnimations.degreeVec(-4.7417f, -32.2956f, -30.1947f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("RightArmBAM2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0.08333f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.41667f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.54167f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.375f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.125f, KeyframeAnimations.posVec(-6.5f, -9f, 4.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-7.5f, -7.5f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625f, KeyframeAnimations.posVec(-5f, -8f, -0.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.posVec(-2f, -4.75f, 2.25f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.posVec(-1.75f, -1.5f, 2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(-4.23f, -2.01f, -1.95f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.45833f, KeyframeAnimations.posVec(-6.25f, -6f, -1.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.posVec(-6.25f, -6.25f, -2f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(0f, -90f, 90f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(30.4201f, -26.6228f, 112.079f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625f, KeyframeAnimations.degreeVec(-35.8134f, -22.5171f, 105.1512f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.degreeVec(-68.6041f, 28.0143f, 49.2291f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-80.3867f, 24.7271f, 11.2491f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-37.6396f, 33.1142f, -7.5932f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.45833f, KeyframeAnimations.degreeVec(-3.7539f, 32.1843f, 33.242f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.66667f, KeyframeAnimations.degreeVec(-3.6409f, 30.7746f, 30.8139f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.45833f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.29167f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.41667f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.625f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, -2f, -3f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, -4f, -3f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-57.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-33.5798f, -41.2304f, -18.2412f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.degreeVec(-73.2182f, -58.5742f, -21.9387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-208.6594f, -84.1481f, 109.3426f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-27.8478f, 3.3204f, 44.8528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.7811f, -16.786f, 4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-72.7811f, -16.786f, 4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-60.6275f, -30.6634f, 80.323f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-69.1516f, -48.3183f, 90.9825f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, -2f, -3f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, -4f, -3f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-57.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-33.5798f, 41.2304f, 18.2412f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.degreeVec(-73.2182f, 58.5742f, 21.9387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-208.6594f, 84.1481f, -109.3426f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-27.8478f, -3.3204f, -44.8528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.7811f, 16.786f, -4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-72.7811f, 16.786f, -4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-60.6275f, 30.6634f, -80.323f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-69.1516f, 48.3183f, -90.9825f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-61.7791f, -38.381f, 12.2529f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-38.6433f, -60.8621f, -24.4941f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.degreeVec(-73.2182f, -58.5742f, -21.9387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-123.2223f, -55.1936f, 41.0952f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-158.4733f, -73.2679f, 116.9619f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-27.8478f, 3.3204f, 44.8528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.7811f, -16.786f, 4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-72.7811f, -16.786f, 4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-60.6275f, -30.6634f, 80.323f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-69.1516f, -48.3183f, 90.9825f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-61.7791f, 38.381f, -12.2529f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-38.6433f, 60.8621f, 24.4941f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.degreeVec(-73.2182f, 58.5742f, 21.9387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.20833f, KeyframeAnimations.degreeVec(-123.2223f, 55.1936f, -41.0952f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-158.4733f, 73.2679f, -116.9619f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-27.8478f, -3.3204f, -44.8528f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.7811f, 16.786f, -4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(-72.7811f, 16.786f, -4.0812f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.33333f, KeyframeAnimations.degreeVec(-60.6275f, 30.6634f, -80.323f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-69.1516f, 48.3183f, -90.9825f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0.08333f, KeyframeAnimations.posVec(-8.75f, -3f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(-8.25f, -3f, 4.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(-9.80053f, -1f, -0.72031f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-6.36881f, -0.75f, -0.90872f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95833f, KeyframeAnimations.posVec(-3.9401f, 1.5f, 2.71783f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.08333f, KeyframeAnimations.posVec(-4.65367f, 4.75f, 1.96864f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.41667f, KeyframeAnimations.posVec(-6.95426f, 4.5f, -1.86311f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.posVec(-9.10624f, -0.5f, -1.75046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75f, KeyframeAnimations.posVec(-9.10624f, -0.5f, -1.75046f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.20833f, KeyframeAnimations.degreeVec(0f, -90f, 90f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(35.1977f, -26.5501f, 108.5983f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-28.6373f, -27.5759f, 106.038f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95833f, KeyframeAnimations.degreeVec(-63.6509f, 23.3956f, 51.3542f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.08333f, KeyframeAnimations.degreeVec(-81.6812f, 19.0922f, 11.136f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.41667f, KeyframeAnimations.degreeVec(-39.7084f, 32.5375f, -8.6805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.54167f, KeyframeAnimations.degreeVec(-4.7417f, 32.2956f, 30.1947f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75f, KeyframeAnimations.degreeVec(-4.7417f, 32.2956f, 30.1947f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("LeftArmBAM2", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0.08333f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.41667f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.54167f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.375f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.70833f, KeyframeAnimations.scaleVec(1f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        return builder.build();
    }

    private static AnimationDefinition floatPose() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -4f, 6f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -4f, 6f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-42.5269f, -1.9149f, 1.6076f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-47.5184f, -0.4352f, 4.9806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-42.5269f, -1.9149f, 1.6076f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.5f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0.5f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-26.531f, -18.8585f, 4.7555f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-26.531f, -18.8585f, 4.7555f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-36.8425f, -10.3f, -33.5437f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(68.6554f, -32.762f, -25.385f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-86.3622f, -18.4657f, 29.7471f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.8609f, -8.8605f, -4.6546f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(27.8609f, -8.8605f, -4.6546f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(68.7323f, 7.5207f, 18.5859f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(68.7323f, 7.5207f, 18.5859f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 1f, 3.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 1f, 3.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-32.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-25f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-32.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(52.9227f, 6.0681f, 7.9633f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(65.4227f, 6.0681f, 7.9633f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(52.9227f, 6.0681f, 7.9633f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.6392f, -21.4908f, -2.3406f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-46.6817f, -24.9712f, 1.567f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-37.6392f, -21.4908f, -2.3406f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(68.6554f, -32.762f, -25.385f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-86.3622f, -18.4657f, 29.7471f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.0702f, -12.0745f, 19.5789f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.0702f, -12.0745f, 19.5789f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-36.8425f, -10.3f, -33.5437f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(68.6554f, -32.762f, -25.385f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-86.3622f, -18.4657f, 29.7471f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-70.3947f, -22.509f, 18.6273f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.8432f, -29.7621f, -13.7011f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-43.8432f, -29.7621f, -13.7011f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-33.2959f, -27.055f, -40.4155f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-35.4966f, -14.7308f, -39.7442f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-33.2959f, -27.055f, -40.4155f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.1893f, 15.095f, -8.959f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(3f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition float_hit() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.45833f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -4f, 6f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -4f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -4f, 4f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-40f, 12.5f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-42.5f, 12.5f, 32.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0.5f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -0.5f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -0.5f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(0f, 20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 20f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-26.531f, -18.8585f, 4.7555f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(44.847f, 0.3742f, 20.8115f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(44.847f, 0.3742f, 20.8115f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-82.4716f, 4.9571f, 0.6542f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-82.4716f, 4.9571f, 0.6542f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-96.2822f, 6.4661f, 11.8169f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-96.2822f, 6.4661f, 11.8169f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-67.9884f, -34.2021f, 13.5896f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-43.643f, 12.2766f, 12.5684f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-43.643f, 12.2766f, 12.5684f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.8609f, -8.8605f, -4.6546f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_torso", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(0f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(68.7323f, 7.5207f, 18.5859f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 1f, 3.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-32.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-62.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-62.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(52.9227f, 6.0681f, 7.9633f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(77.9227f, 6.0681f, 7.9633f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(77.9227f, 6.0681f, 7.9633f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.6392f, -21.4908f, -2.3406f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-23.2473f, -23.5412f, -7.2778f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-23.2473f, -23.5412f, -7.2778f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(40.7956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(65.7956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-47.98f, -11.8655f, -19.2566f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-26.531f, -18.8585f, 4.7555f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(44.847f, 0.3742f, 20.8115f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(44.847f, 0.3742f, 20.8115f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(58.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(73.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(93.2956f, -30.8249f, -19.9607f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.98f, -11.8655f, -19.2566f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-43.8432f, -29.7621f, -13.7011f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-33.2959f, -27.055f, -40.4155f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(1f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition gravity_field() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.5f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-1.3185f, 9.9136f, -7.6143f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-1.3185f, 9.9136f, -7.6143f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-1.3185f, 9.9136f, -7.6143f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-1.3185f, 9.9136f, -7.6143f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(5.1896f, -13.6081f, 10.2029f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(162.1012f, 73.2042f, 174.7251f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(168.2762f, 73.8702f, 187.4513f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(159.7458f, 75.2885f, 171.7854f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(159.7454f, 75.2885f, 171.7849f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.022221916f, -0.50138913f, -0.246201396f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.posVec(-0.022221916f, -0.50138913f, -0.246201396f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.posVec(-0.022221916f, -0.50138913f, -0.246201396f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.022221916f, -0.50138913f, -0.246201396f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-12.5f, 0f, -15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-11.9385f, -3.7318f, -32.1095f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, -20f, -20f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -20f, -20f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-49.7574f, 5.7385f, 4.8372f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-47.2051f, 18.8895f, 16.6854f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-26.6613f, -37.8094f, 22.3719f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-26.6613f, -37.8094f, 22.3719f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-47.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-42.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-42.5f, 22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(69.8413f, 7.0453f, -2.5781f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(0f, -15f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-5f, -15f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, -15f, -5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -15f, -5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(29.6217f, -4.9809f, 8.6822f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-16.414f, 7.5206f, -21.2677f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1.691343147f, 0.355091104f, 0.31185342f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-49.7574f, 5.7385f, 4.8372f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-47.2051f, 18.8895f, 16.6854f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-26.6613f, -37.8094f, 22.3719f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-26.6613f, -37.8094f, 22.3719f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-16.414f, -7.5206f, 21.2677f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.691343147f, 0.355091104f, 0.31185342f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-12.5f, 0f, -15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-11.9385f, -3.7318f, -32.1095f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, -20f, -20f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -20f, -20f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.7149f, -12.3107f, -24.7848f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2.199292209f, -0.015505318f, -2.049214988f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-49.7574f, 5.7385f, 4.8372f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-47.2051f, 18.8895f, 16.6854f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-26.6613f, -37.8094f, 22.3719f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-26.6613f, -37.8094f, 22.3719f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(22.7149f, 12.3107f, 24.7848f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2.199292209f, -0.015505318f, -2.049214988f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-12.5f, 0f, -15f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-11.9385f, -3.7318f, -32.1095f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(0f, -20f, -20f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -20f, -20f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-58.2768f, -3.9571f, -17.1703f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-47.6822f, -9.5325f, -22.2238f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-96.4607f, -13.5663f, 25.7694f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-96.4607f, -13.5663f, 25.7694f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-82.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.degreeVec(-90f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.degreeVec(-50.2135f, -9.9442f, 25.0404f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-50.2135f, -9.9442f, 25.0404f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.130525294f, -0.99144498f, 0.000001046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125f, KeyframeAnimations.posVec(-0.130525294f, -0.99144498f, 0.000001046f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25f, KeyframeAnimations.posVec(-0.130525294f, -0.987672323f, -0.086409082f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-0.130525294f, -0.987672323f, -0.086409082f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition idle_2() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(3f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15.2372f, -28.8004f, -5.5723f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, 0f, -1.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(12.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-57.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-34.6787f, 1.8737f, -10.4263f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-87.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-47.8628f, 16.9477f, 1.6706f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(3.3136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-8.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-111.3961f, -75.1359f, 9.1804f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-47.8628f, 16.9477f, 1.6706f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-111.3961f, 75.1359f, -9.1804f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-34.6787f, 1.8737f, -10.4263f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-93.5665f, -70.7089f, 52.6748f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-47.8628f, 16.9477f, 1.6706f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-93.5665f, 70.7089f, -52.6748f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-34.6787f, 1.8737f, -10.4263f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition dash_backwards() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.83333f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-102.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-112.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-170f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.degreeVec(-243.8942f, -1.111f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625f, KeyframeAnimations.degreeVec(-311.5718f, -2.4999f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-10.593f, 6.269f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.08333f, KeyframeAnimations.posVec(-1.438602982f, 1.149939979f, -9.025236114f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 6.29131228f, -17.928867545f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.20833f, KeyframeAnimations.posVec(0.11f, 13.76f, -21.29f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0.06f, 18.03f, -19.75f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 20.446487942f, -17.771877956f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 21.31f, -16.91f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, 21.63f, -16.8f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 23.21812654f, -15.623827659f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 30.178849698f, -9.99211006f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.posVec(0f, 23.75f, 13.39f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625f, KeyframeAnimations.posVec(0f, 4.41f, 12.03f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0.69f, -2.85f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-70f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-100f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-100f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-67.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1.593093846f, 3.558512877f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -4.305542253f, 5.184127725f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, -4.305542253f, 5.184127725f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, -4.305542253f, 5.184127725f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-70f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-70f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-70f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-182.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-122.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-65f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-182.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-122.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-65f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-65f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-105f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-105f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 2.42816811f, -4.806662005f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 6.670808797f, -5.867322177f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 6.670808797f, -5.867322177f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(5f, 0f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-62.5425f, 0.6518f, 2.5282f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-120.0804f, 2.8156f, 1.2754f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-120.0804f, 2.8156f, 1.2754f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(50f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(5f, 0f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-62.5425f, -0.6518f, -2.5282f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-120.0804f, -2.8156f, -1.2754f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-120.0804f, -2.8156f, -1.2754f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(50f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-182.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-122.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-65f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-182.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-122.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-65f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-182.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-122.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-65f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-182.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-180f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-122.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-65f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.83333f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition dash_forward() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.70833f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(22.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(22.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -1f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 4f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -0.956708581f, -2.309698831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -0.956708581f, -2.309698831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(24.1485f, -20.7047f, -9.007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(24.1485f, -20.7047f, -9.007f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-9.6586f, 27.8091f, 6.9309f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(7.9309f, 27.2308f, 12.5315f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(29.9892f, 5.9537f, -9.8985f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(36.9006f, 1.4845f, -16.4324f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0.199962503f, -0.844314025f, 0.497140649f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0.199962503f, -0.844314025f, 0.497140649f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(0f, -7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-57.4753f, 2.1083f, 1.3439f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-64.9753f, 2.1083f, 1.3439f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(67.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(77.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(10.027f, -6.5193f, -6.2268f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(15.027f, -6.5193f, -6.2268f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(29.9892f, 5.9537f, -9.8985f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(36.9006f, 1.4845f, -16.4324f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0.199962503f, -0.844314025f, 0.497140649f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0.199962503f, -0.844314025f, 0.497140649f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-9.6586f, 27.8091f, 6.9309f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(7.9309f, 27.2308f, 12.5315f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(29.9892f, 5.9537f, -9.8985f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(36.9006f, 1.4845f, -16.4324f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0.199962503f, -0.844314025f, 0.497140649f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0.199962503f, -0.844314025f, 0.497140649f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-30f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-9.6586f, 27.8091f, 6.9309f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(7.9309f, 27.2308f, 12.5315f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-45f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-55f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition dash_side_right() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.70833f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0.4369f, -4.9809f, -15.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.4369f, -4.9809f, -15.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(22.0182f, 4.7511f, -11.5752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(29.0616f, 7.1984f, -15.9594f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1.25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1.25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(22.8117f, -9.2318f, -3.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(22.8117f, -9.2318f, -3.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-45.9929f, 10.5453f, -10.7285f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-49.2058f, 5.1149f, -15.9522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, -32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -47.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, -45f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.3873f, 1.2988f, 19.9161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, -15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-12.2128f, 2.6851f, 12.2126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-17.2128f, 2.6851f, 12.2126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(36.8384f, 7.5713f, -9.9752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(44.3384f, 7.5713f, -9.9752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, 5f, -12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.7096f, 4.6691f, -14.9869f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(25f, 0f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(35f, 0f, -22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, -45f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.3873f, 1.2988f, 19.9161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-58.6014f, 13.9351f, 12.0428f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-61.8076f, 11.9185f, 16.2119f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, -32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -47.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, -45f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, 0f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.3873f, 1.2988f, 19.9161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-45.9929f, 10.5453f, -10.7285f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-49.2058f, 5.1149f, -15.9522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, -32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -47.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition dash_side_left() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.70833f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0.4369f, 4.9809f, 15.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0.4369f, 4.9809f, 15.019f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(22.0182f, -4.7511f, 11.5752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(29.0616f, -7.1984f, 15.9594f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1.25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1.25f, -2.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(22.8117f, 9.2318f, 3.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(22.8117f, 9.2318f, 3.8602f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, 45f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-52.6896f, -20.3944f, -6.3012f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, 0f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.3873f, -1.2988f, -19.9161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-45.9929f, -10.5453f, 10.7285f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-49.2058f, -5.1149f, 15.9522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 47.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, -5f, 12.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.7096f, -4.6691f, 14.9869f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(25f, 0f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(35f, 0f, 22.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-12.2128f, -2.6851f, -12.2126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-17.2128f, -2.6851f, -12.2126f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(36.8384f, -7.5713f, 9.9752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(44.3384f, -7.5713f, 9.9752f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-51.2743f, -22.2927f, -11.9352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-60.076f, -22.5573f, -12.1107f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 47.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, 45f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, 0f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.3873f, -1.2988f, -19.9161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-45.9929f, -10.5453f, 10.7285f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-49.2058f, -5.1149f, 15.9522f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 47.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, 45f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, 52.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-7.5f, 0f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.3873f, -1.2988f, -19.9161f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.70833f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition jump() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.66667f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-2.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-22.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-22.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, -0.956708581f, -2.309698831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0f, -0.956708581f, -2.309698831f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, -0.043577871f, 0.498097349f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, -0.043577871f, 0.498097349f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(22.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(22.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, 3.4049f, -9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(19.2633f, 15.1889f, 13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(19.2633f, 15.1889f, 13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-144.8845f, -6.3791f, -11.8634f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-151.5915f, -12.0847f, -16.7974f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(19.2633f, -15.1889f, -13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(19.2633f, -15.1889f, -13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-144.8845f, 6.3791f, 11.8634f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-151.5915f, 12.0847f, 16.7974f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-29.561f, 35.3563f, 10.0444f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-29.561f, 35.3563f, 10.0444f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 15f, 10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 15f, 10f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(52.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(52.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(9.9627f, 0.8672f, -4.9244f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(9.9627f, 0.8672f, -4.9244f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-29.561f, -35.3563f, -10.0444f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-29.561f, -35.3563f, -10.0444f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, -15f, -10f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, -15f, -10f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(52.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(52.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(9.9627f, -0.8672f, 4.9244f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(9.9627f, -0.8672f, 4.9244f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(19.2633f, -15.1889f, -13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(19.2633f, -15.1889f, -13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-140.2696f, 8.8551f, 0.5613f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-140.3869f, 11.2662f, -0.1098f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(19.2633f, 15.1889f, 13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(19.2633f, 15.1889f, 13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-140.2696f, -8.8551f, -0.5613f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-140.3869f, -11.2662f, 0.1098f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(19.2633f, -15.1889f, -13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(19.2633f, -15.1889f, -13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-139.801f, -3.8607f, -1.133f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-138.2431f, -16.4899f, -2.2102f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(19.2633f, 15.1889f, 13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(19.2633f, 15.1889f, 13.1678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-139.801f, 3.8607f, 1.133f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-138.2431f, 16.4899f, 2.2102f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.posVec(-0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(-0.130885107f, -0.938882311f, 0.318385137f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(-42.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, -7.5f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition combo_1() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.45833f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(0f, 30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(7.5f, -30f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(6.6343f, -30.7994f, 11.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(6.6343f, -30.7994f, 11.5621f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -0.25f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -0.25f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(7.5f, -12.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(12.8993f, 14.7787f, 2.6281f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(12.8993f, 14.7787f, 2.6281f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, 3.4049f, -9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-60.2713f, -21.4445f, -5.8295f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-28.4678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-10.9678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-12.6498f, 1.7116f, 1.4954f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-88.876f, -34.8766f, -16.9604f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-88.876f, -34.8766f, -16.9604f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(-2f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -1f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-61.383f, 14.9888f, 1.3796f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(5.8136f, 4.9876f, 4.5632f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(9.5033f, 11.8847f, 10.4213f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(9.5033f, 11.8847f, 10.4213f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, 0f, -0.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-3.8765f, -12.8872f, -5.1099f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-15.409f, -25.6642f, -6.2641f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-15.409f, -25.6642f, -6.2641f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, -72.7797f, -83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-82.7803f, -3.4049f, 9.4081f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-116.376f, -34.8766f, -16.9604f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-111.376f, -34.8766f, -16.9604f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -3f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -3f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-61.383f, 14.9888f, 1.3796f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-31.5639f, 72.7797f, 83.1345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-60.2713f, -21.4445f, -5.8295f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-28.4678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-10.9678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -6.5f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-12.6498f, 1.7116f, 1.4954f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, -76.0998f, 42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-26.8663f, -50.7225f, -49.5109f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(7.6031f, -57.0158f, -75.4319f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(7.4946f, -57.0979f, -75.2998f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -1f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-39.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-61.383f, 14.9888f, 1.3796f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-109.2306f, 76.0998f, -42.3863f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-60.2713f, -21.4445f, -5.8295f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-33.4678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-33.4678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-27.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-12.6498f, 1.7116f, 1.4954f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition combo_2() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.45833f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(6.6343f, -30.7994f, 11.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(6.6343f, -30.7994f, 11.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(19.8f, -32.4396f, -14.8381f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(19.8f, -32.4396f, -14.8381f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.25f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -0.25f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(1.887813949f, -0.748098114f, -0.537739619f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(1.887813949f, -0.748098114f, -0.537739619f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(12.8993f, 14.7787f, 2.6281f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(12.8993f, 14.7787f, 2.6281f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-0.2212f, -54.0857f, 14.0485f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0.9178f, -51.6894f, 12.9512f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.9678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-29.776f, -13.5685f, 7.4093f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-93.7103f, 21.5407f, 0.0113f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-93.7103f, 21.5407f, 0.0113f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-82.6757f, 3.7835f, -22.1408f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-88.876f, -34.8766f, -16.9604f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-92.8171f, -36.5108f, -18.1374f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-4.9912f, 6.8217f, 6.086f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(0f, 10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-1.4628f, -45.1838f, -0.5737f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-1.4628f, -45.1838f, -0.5737f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(0f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-3.1058f, -24.7646f, 3.5735f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-3.1058f, -24.7646f, 3.5735f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(9.5033f, 11.8847f, 10.4213f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(9.5033f, 11.8847f, 10.4213f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-26.0906f, 6.4242f, -6.2839f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-26.0906f, 6.4242f, -6.2839f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(21.9275f, -3.4121f, 3.1531f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(21.9275f, -3.4121f, 3.1531f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-15.409f, -25.6642f, -6.2641f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-15.409f, -25.6642f, -6.2641f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(13.772f, -21.6722f, -10.8174f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(13.772f, -21.6722f, -10.8174f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(10.4654f, -0.9082f, 2.4952f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(10.4654f, -0.9082f, 2.4952f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-111.376f, -34.8766f, -16.9604f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-92.8171f, -36.5108f, -18.1374f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -3f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-4.9912f, 6.8217f, 6.086f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-10.9678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-29.776f, -13.5685f, 7.4093f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-145.9821f, 9.9689f, -79.2307f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-139.5791f, 18.8557f, -67.4269f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-1f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-82.6757f, 3.7835f, -22.1408f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(7.4946f, -57.0979f, -75.2998f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-92.8171f, -36.5108f, -18.1374f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-9.5551f, 8.2003f, 3.8679f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-4.9912f, 6.8217f, 6.086f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-33.4678f, -13.7805f, 4.805f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-29.776f, -13.5685f, 7.4093f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-29.9665f, 46.6602f, 23.2682f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-23.8967f, 41.0013f, 35.4251f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(-2f, -2f, -2f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-78.2322f, 4.2452f, -19.5621f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.29167f, KeyframeAnimations.degreeVec(-82.6757f, 3.7835f, -22.1408f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition combo_3() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.54167f);
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(5.7686f, 29.8742f, 2.8806f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-8.2652f, 24.7717f, -3.483f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(19.8f, -32.4396f, -14.8381f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(22.6619f, -30.6274f, -20.3066f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(22.2246f, -3.4739f, -8.2695f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(24.7246f, -3.4739f, -8.2695f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1.887813949f, -0.748098114f, -0.537739619f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(1f, -0.25f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(-1.027581113f, -0.495722347f, -0.940850723f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(-1.027581113f, -0.495722347f, -0.940850723f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0.9178f, -51.6894f, 12.9512f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0.9178f, -51.6894f, 12.9512f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(10f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(10f, 37.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-93.7103f, 21.5407f, 0.0113f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-96.2103f, 21.5407f, 0.0113f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(37.2523f, -15.7629f, 19.6573f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(37.2523f, -15.7629f, 19.6573f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0.1997f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-47.2547f, -5.5223f, -5.0828f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-47.2547f, -5.5223f, -5.0828f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-21.6102f, -7.4014f, -20.5002f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-50.6443f, 33.1903f, -10.3563f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-50.6443f, 33.1903f, -10.3563f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-73.1148f, 2.2196f, 1.3835f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-15f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-15f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-1.4628f, -45.1838f, -0.5737f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-1.4628f, -45.1838f, -0.5737f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(0f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-3.1058f, -24.7646f, 3.5735f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-3.1058f, -24.7646f, 3.5735f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 15f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(0f, 15f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-26.0906f, 6.4242f, -6.2839f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-26.0906f, 6.4242f, -6.2839f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(3.3192f, 14.6364f, 12.9265f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(3.3192f, 14.6364f, 12.9265f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(21.9275f, -3.4121f, 3.1531f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(21.9275f, -3.4121f, 3.1531f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(12.0869f, -3.2114f, 14.6598f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(12.0869f, -3.2114f, 14.6598f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(13.772f, -21.6722f, -10.8174f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(26.8122f, -13.2551f, -38.6678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(26.8122f, -13.2551f, -38.6678f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-30.5102f, 20.0651f, -32.3807f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-30.5102f, 20.0651f, -32.3807f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.41667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0.314291725f, -0.82085896f, -0.476876586f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10.4654f, -0.9082f, 2.4952f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.degreeVec(55.1356f, 13.5156f, -7.2224f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(55.1356f, 13.5156f, -7.2224f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-21.6102f, -7.4014f, -20.5002f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-23.0039f, -58.4546f, -23.5721f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-18.7667f, -26.2892f, -50.2115f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, -4f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-73.1148f, 2.2196f, 1.3835f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-15f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-15f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-139.5791f, 18.8557f, -67.4269f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-96.2103f, 21.5407f, 0.0113f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(37.2523f, -15.7629f, 19.6573f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(37.2523f, -15.7629f, 19.6573f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0.1997f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-47.2547f, -5.5223f, -5.0828f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-47.2547f, -5.5223f, -5.0828f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.7735f, -0.7468f, -4.2642f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-21.6102f, -7.4014f, -20.5002f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-191.6761f, -76.6218f, 143.9881f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-219.6016f, -60.6833f, 145.5161f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -1f, -1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-70.692f, 7.8465f, 16.3808f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-73.1148f, 2.2196f, 1.3835f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-15f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-15f, 0f, 32.5f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-23.8967f, 41.0013f, 35.4251f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(-36.1689f, 52.1639f, 43.0332f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(37.2523f, -15.7629f, 19.6573f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(37.2523f, -15.7629f, 19.6573f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-4.8003f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.degreeVec(0.1997f, 13.0368f, -3.8083f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45833f, KeyframeAnimations.degreeVec(-47.2547f, -5.5223f, -5.0828f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.54167f, KeyframeAnimations.degreeVec(-47.2547f, -5.5223f, -5.0828f), AnimationChannel.Interpolations.CATMULLROM)));
        return builder.build();
    }

    private static AnimationDefinition walk() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(4f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.375f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.875f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.375f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.875f, KeyframeAnimations.posVec(0f, -0.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.posVec(0f, -0.75f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(4.9809f, -0.0189f, 0.4352f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.065366807f, -0.25f, -0.747146024f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.021788936f, 0f, -0.249048675f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.posVec(0.065366807f, -0.25f, -0.747146024f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(0.021788936f, 0f, -0.249048675f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.posVec(0.065366807f, -0.25f, -0.747146024f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.posVec(0.021788936f, 0f, -0.249048675f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(0.065366807f, -0.25f, -0.747146024f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.posVec(0.021788936f, 0f, -0.249048675f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.posVec(0.065366807f, -0.25f, -0.747146024f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(5f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(10f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(10f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(5f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(10f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(0f, -17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(10f, 17.5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.5715f, 9.2133f, 18.3771f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(28.5715f, 9.2133f, 18.3771f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-23.4384f, -10.5492f, 7.1901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-23.4384f, -10.5492f, 7.1901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(43.75f, 9.2133f, 18.3771f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(28.5715f, 9.2133f, 18.3771f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-23.4384f, -10.5492f, 7.1901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(-23.4384f, -10.5492f, 7.1901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(28.5715f, 9.2133f, 18.3771f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.posVec(2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.posVec(2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.posVec(2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.posVec(2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.posVec(2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-7.4365f, -0.9762f, -7.4365f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-7.4365f, -0.9762f, -7.4365f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(34.764f, -3.8346f, -3.33f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(34.764f, -3.8346f, -3.33f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(-23.4384f, -10.5492f, -7.1901f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(-7.4365f, -0.9762f, -7.4365f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(34.764f, -3.8346f, -3.33f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(34.764f, -3.8346f, -3.33f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(-7.4365f, -0.9762f, -7.4365f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.posVec(-2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.posVec(-2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.posVec(-2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.posVec(-2f, -3f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.posVec(-2f, -2f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(0f, 5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(0f, -5f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("legs", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(0f, 7.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(0f, -10f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-19.8517f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-19.8517f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(12.6483f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(12.6483f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(-19.8517f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(-19.8517f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(12.6483f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(12.6483f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(-19.8517f, -4.6966f, 1.7033f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75f, KeyframeAnimations.degreeVec(48.75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(7.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(12.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.75f, KeyframeAnimations.degreeVec(48.75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-17.3583f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-17.3583f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-17.3583f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(-17.3583f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(17.6417f, -7.151f, -2.2671f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75f, KeyframeAnimations.degreeVec(48.75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75f, KeyframeAnimations.degreeVec(48.75f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(232.5179f, -82.5488f, -399.864f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.posVec(1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.posVec(1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.posVec(1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.posVec(1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.posVec(1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(-15f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(-17.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(232.5179f, 82.5488f, 399.864f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(-1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.posVec(-1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.posVec(-1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.posVec(-1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.posVec(-1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.posVec(-1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.posVec(-1f, -2f, -3f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.posVec(-1f, -3f, -3f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5f, KeyframeAnimations.degreeVec(-10f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4f, KeyframeAnimations.degreeVec(-22.1799f, -23.2701f, -5.5296f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 20f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 40f, 55f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, -20f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, -40f, -55f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -1f, 0f), AnimationChannel.Interpolations.LINEAR)));
        return builder.build();
    }

    private static AnimationDefinition run() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.66667f).looping();
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(19.6319f, 23.4069f, 7.6967f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(19.6319f, 23.4069f, 7.6967f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(19.6319f, 23.4069f, 7.6967f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(19.6319f, 23.4069f, 7.6967f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(19.6319f, 23.4069f, 7.6967f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("stand2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, -2f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, -0.5f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25f, KeyframeAnimations.posVec(0f, 0.19f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0f, -1.25f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0f, -0.75f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.58333f, KeyframeAnimations.posVec(0f, 0.56f, 1f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, -2f, 1f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-24.6293f, -24.5948f, 11.0097f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-34.6293f, -24.5948f, 11.0097f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-28.7708f, -25.7333f, -2.7467f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-32.5638f, -25.8715f, -5.5194f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-24.6293f, -24.5948f, 11.0097f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(-0.10575649f, -0.528970844f, -1.183450448f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0.152581637f, -0.706939859f, -1.049740386f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0.152581638f, -0.706939859f, -1.049740386f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.152581638f, -0.706939859f, -1.049740386f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(-0.10575649f, -0.528970844f, -1.183450448f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("upper_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(10f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(12.0581f, 20.1142f, -1.1512f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(9.1578f, -22.9117f, -1.9151f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(9.7767f, -30.31f, -3.294f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(10f, 25f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.47f, -1.2238f, 31.0207f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(38.1171f, -5.5217f, 37.1714f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-31.3924f, -6.3253f, 16.5235f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-55.5435f, 7.5256f, 13.846f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(28.47f, -1.2238f, 31.0207f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-34.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-84.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-79.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-26.7815f, -20.2935f, -10.0708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-42.2231f, -12.5603f, 0.1154f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(37.3611f, -16.9888f, -17.345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(47.8449f, 0.3527f, -12.5888f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-26.7815f, -20.2935f, -10.0708f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0.061513793f, -0.876183464f, -0.478036181f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.061513793f, -0.876183464f, -0.478036181f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.3946f, 3.0414f, 3.9704f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-74.3636f, 15.0978f, 7.3195f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-56.8636f, 15.0978f, 7.3195f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-21.8304f, 2.1174f, 1.722f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-37.3946f, 3.0414f, 3.9704f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, -22.5f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-57.0317f, -17.3687f, 4.6578f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-44.5317f, -17.3687f, 4.6578f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(10.4683f, -17.3687f, 4.6578f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(27.9683f, -17.3687f, 4.6578f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-57.0317f, -17.3687f, 4.6578f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(32.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(20f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(47.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(80f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(25f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(10f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-64.7886f, -23.0124f, -7.3844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-52.2886f, -23.0124f, -7.3844f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(25f, -20f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(62.5f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(110f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(40f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-26.7815f, -20.2935f, -10.0708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-42.2231f, -12.5603f, 0.1154f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(37.3611f, -16.9888f, -17.345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(47.8449f, 0.3527f, -12.5888f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-26.7815f, -20.2935f, -10.0708f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0.061513793f, -0.876183464f, -0.478036181f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.061513793f, -0.876183464f, -0.478036181f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.3946f, 3.0414f, 3.9704f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-74.3636f, 15.0978f, 7.3195f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-56.8636f, 15.0978f, 7.3195f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-21.8304f, 2.1174f, 1.722f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-37.3946f, 3.0414f, 3.9704f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.47f, -1.2238f, 31.0207f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(38.1171f, -5.5217f, 37.1714f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-31.3924f, -6.3253f, 16.5235f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-55.5435f, 7.5256f, 13.846f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(28.47f, -1.2238f, 31.0207f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-34.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-84.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-79.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-26.7815f, -20.2935f, -10.0708f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-42.2231f, -12.5603f, 0.1154f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(37.3611f, -16.9888f, -17.345f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(47.8449f, 0.3527f, -12.5888f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-26.7815f, -20.2935f, -10.0708f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("left_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0.061513793f, -0.876183464f, -0.478036181f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.061513793f, -0.876183464f, -0.478036181f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_left_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-37.3946f, 3.0414f, 3.9704f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-74.3636f, 15.0978f, 7.3195f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-56.8636f, 15.0978f, 7.3195f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-21.8304f, 2.1174f, 1.722f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-37.3946f, 3.0414f, 3.9704f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(28.47f, -1.2238f, 31.0207f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(38.1171f, -5.5217f, 37.1714f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-31.3924f, -6.3253f, 16.5235f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-55.5435f, 7.5256f, 13.846f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(28.47f, -1.2238f, 31.0207f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_arm3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.posVec(0.202417024f, -0.950088103f, -0.237402494f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("lower_right_arm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.16667f, KeyframeAnimations.degreeVec(-34.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(-84.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(-79.9733f, -0.5584f, 0.3387f), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(-35f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)));
        builder.addAnimation("right_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 20f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.33333f, KeyframeAnimations.degreeVec(0f, 0f, 5f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 20f), AnimationChannel.Interpolations.LINEAR)));
        builder.addAnimation("left_side", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5f, KeyframeAnimations.degreeVec(0f, 0f, -25f), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.66667f, KeyframeAnimations.degreeVec(0f, 0f, 0f), AnimationChannel.Interpolations.LINEAR)));
        return builder.build();
    }
}
