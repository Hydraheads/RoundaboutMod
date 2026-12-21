// Save this class in your mod and generate all required imports

/**
 * Made with Blockbench 5.2.4
 * Exported for Minecraft version 1.19 or later with Mojang mappings
 * @author Author
 */
public class FalconAnimation {
	public static final AnimationDefinition sit = AnimationDefinition.Builder.withLength(33.625F).looping()
		.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(6.8333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(6.9583F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 22.5F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(8.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 22.5F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(8.9167F, KeyframeAnimations.degreeVec(52.569F, -34.2234F, -16.3643F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.125F, KeyframeAnimations.degreeVec(43.9177F, -32.4365F, -14.2631F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.3333F, KeyframeAnimations.degreeVec(52.57F, -34.22F, -16.36F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.5417F, KeyframeAnimations.degreeVec(43.9177F, -32.4365F, -14.2631F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.75F, KeyframeAnimations.degreeVec(52.57F, -34.22F, -16.36F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(10.0417F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -1.25F, -0.75F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(8.5833F, KeyframeAnimations.posVec(0.0F, -1.25F, -0.75F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(8.9167F, KeyframeAnimations.posVec(0.0F, -0.25F, -1.75F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.75F, KeyframeAnimations.posVec(0.0F, -0.25F, -1.75F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(10.0417F, KeyframeAnimations.posVec(0.0F, -1.25F, -0.75F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.85F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(12.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(8.5833F, KeyframeAnimations.degreeVec(12.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(8.75F, KeyframeAnimations.degreeVec(11.4759F, 7.301F, -15.9476F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.75F, KeyframeAnimations.degreeVec(11.48F, 7.3F, -15.95F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.9167F, KeyframeAnimations.degreeVec(12.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("left_wing", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -1.5F, -1.25F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(8.5833F, KeyframeAnimations.posVec(0.0F, -1.5F, -1.25F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(8.75F, KeyframeAnimations.posVec(0.0F, -0.5F, -1.25F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.75F, KeyframeAnimations.posVec(0.0F, -0.5F, -1.25F), AnimationChannel.Interpolations.LINEAR),
			new Keyframe(9.9167F, KeyframeAnimations.posVec(0.0F, -1.5F, -1.25F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(12.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("right_wing", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -1.5F, -1.25F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(-7.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.75F, 0.25F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(-7.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.75F, 0.25F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("tail", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.build();
}