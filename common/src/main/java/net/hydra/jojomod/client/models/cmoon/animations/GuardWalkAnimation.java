package net.hydra.jojomod.client.models.cmoon.animations;

import java.util.ArrayList;
import net.minecraft.client.animation.*;

public final class GuardWalkAnimation {
    private GuardWalkAnimation() {}

    public static final AnimationDefinition CLIP = build(LocomotionAnimations.WALK);

    public static AnimationDefinition build(AnimationDefinition walk) {
        var builder = AnimationDefinition.Builder.withLength(walk.lengthInSeconds()).looping();
        walk.boneAnimations().forEach((bone, channels) -> {
            if (!bone.contains("leg")) return;
            for (var channel : channels) {
                var frames = new ArrayList<Keyframe>();
                for (var frame : channel.keyframes()) {
                    boolean hip = bone.equals("legs") || bone.equals("right_leg") || bone.equals("left_leg");
                    if (!hip || frame.timestamp() == (int) frame.timestamp()) frames.add(frame);
                }
                builder.addAnimation(bone, new AnimationChannel(channel.target(), frames.toArray(Keyframe[]::new)));
            }
        });
        return builder.build();
    }
}
