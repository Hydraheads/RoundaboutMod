package net.hydra.jojomod.client.models.layers.animations;

import net.hydra.jojomod.client.ClientNetworking;
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

public class SilverChariotArmSummonFirstPersonAnimations {

    public static float rotateX = ClientNetworking.getAppropriateConfig().silverChariotSettings.guardRotateX;
    public static float rotateY = ClientNetworking.getAppropriateConfig().silverChariotSettings.guardRotateY;
    public static float rotateZ = ClientNetworking.getAppropriateConfig().silverChariotSettings.guardRotateZ;

    public static float translateX = ClientNetworking.getAppropriateConfig().silverChariotSettings.guardTranslateX;
    public static float translateY = ClientNetworking.getAppropriateConfig().silverChariotSettings.guardTranslateY;
    public static float translateZ = ClientNetworking.getAppropriateConfig().silverChariotSettings.guardTranslateZ;

    public static final AnimationDefinition SilverChariotArmSummonGuard = AnimationDefinition.Builder.withLength(0F)
            .addAnimation("sword", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0F, KeyframeAnimations.degreeVec(45.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
            ))
            .addAnimation("sword", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
            ))
            .build();

    public static final AnimationDefinition SilverChariotArmSummonAttack = AnimationDefinition.Builder.withLength(0.35F)
            .addAnimation("sword", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.08F, KeyframeAnimations.degreeVec(-15F, -10F, -15F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16F, KeyframeAnimations.degreeVec(-65F, 25F, 35F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.24F, KeyframeAnimations.degreeVec(-35F, 10F, 15F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.35F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)
            ))
            .addAnimation("sword", new AnimationChannel(AnimationChannel.Targets.POSITION,
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.08F, KeyframeAnimations.posVec(-1F, 1F, 0F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.16F, KeyframeAnimations.posVec(-3F, -2F, -1F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.24F, KeyframeAnimations.posVec(-1F, -1F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.35F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.LINEAR)
            ))
            .build();
}
