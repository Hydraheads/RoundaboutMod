// Save this class in your mod and generate all required imports

/**
 * Made with Blockbench 5.2.3
 * Exported for Minecraft version 1.19 or later with Mojang mappings
 * @author Author
 */
public class aiming animAnimation {
	public static final AnimationDefinition snubnose_aim2 = AnimationDefinition.Builder.withLength(0.125F)
		.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(342.0226F, -19.7627F, -330.9038F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -10.0F, 10.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, 
			new Keyframe(0.0F, KeyframeAnimations.degreeVec(-15.3711F, 10.1678F, -26.2179F), AnimationChannel.Interpolations.LINEAR)
		))
		.addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION, 
			new Keyframe(0.0F, KeyframeAnimations.posVec(-1.0F, -8.0F, 12.0F), AnimationChannel.Interpolations.LINEAR)
		))
		.build();
}