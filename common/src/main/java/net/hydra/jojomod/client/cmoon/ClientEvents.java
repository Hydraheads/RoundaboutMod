package net.hydra.jojomod.client.cmoon;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.util.cmoon.DistortionMotion;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.networking.cmoon.VisualCue;
import net.hydra.jojomod.util.cmoon.Mechanics;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.*;
import net.minecraft.client.player.Input;
import net.minecraft.world.entity.LivingEntity;

public final class ClientEvents {
    private static CMoonEntity moon(LivingEntity e) {
        StandEntity s = ((StandUser) e).roundabout$getStand();
        return s instanceof CMoonEntity c ? c : null;
    }

    public static void clientTick() {
        PilotGravityView.tick();
        TimeStopView.refresh();
    }

    public static void movement(LivingEntity entity, Input input) {
        CMoonEntity c = moon(entity);
        if (c != null && (c.mode() == CMoonEntity.MODE_DODGE || (c.mode() == CMoonEntity.MODE_PILOT_STRIKE
                && ((StandUser) entity).roundabout$getStandPowers().isPiloting()))) {
                    input.forwardImpulse = 0;
                    input.leftImpulse = 0;
                    input.jumping = false;
                }
    }

    public static void beforeLiving(LivingEntity target, PoseStack pose, float partialTick) {
        var inversion = ClientVisuals.get(target, VisualCue.INVERSION);
        if (inversion != null) {
            int strength = inversion.cue().strength();
            float t = inversion.progress(target.level().getGameTime() + partialTick);
            float envelope = Mechanics.smooth(t / .15f) * (1 - Mechanics.smooth((t - .8f) / .2f));
            float[] scale = DistortionMotion.scale(target.tickCount + partialTick,
                    envelope * (strength == 2 ? 1 : strength == 1 ? .75f : .45f));
            pose.translate(0, target.getBbHeight() * .5, 0);
            pose.scale(scale[0], scale[1], scale[2]);
            pose.translate(0, -target.getBbHeight() * .5, 0);
        }
        CMoonEntity c = moon(target);
        if (c != null) {
            float b = c.dodgeBlend(partialTick);
            if (b > 0) {
                float[] scale = DistortionMotion.scale(target.tickCount + partialTick, b);
                pose.translate(0, target.getBbHeight() * .5, 0);
                pose.scale(scale[0], scale[1], scale[2]);
                pose.translate(0, -target.getBbHeight() * .5, 0);
            }
        }
    }
}
