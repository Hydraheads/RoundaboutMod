package net.hydra.jojomod.mixin.heaven;

import net.hydra.jojomod.client.models.heaven.GreenBabyFusionPose;
import net.hydra.jojomod.event.powers.heaven.HeavenCutsceneState;
import net.hydra.jojomod.event.powers.heaven.HeavenFusionTiming;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.particles.BloodParticle;
import net.hydra.jojomod.particles.MenacingParticle;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.Map;

@Mixin(Minecraft.class)
public abstract class HeavenFusionClientMixin {
    @Unique
    private final Map<AbstractClientPlayer, Long> roundabout$lastFusionTick = new HashMap<>();

    @Inject(method = "tick", at = @At("TAIL"))
    private void roundabout$tickFusionParticles(CallbackInfo ci) {
        Minecraft minecraft = (Minecraft) (Object) this;
        Entity camera = minecraft.getCameraEntity();
        if (minecraft.level == null || camera == null
                || minecraft.options.particles().get() == ParticleStatus.MINIMAL) {
            roundabout$lastFusionTick.clear();
            return;
        }
        if (minecraft.isPaused()) return;
        roundabout$lastFusionTick.keySet().removeIf(player -> player.isRemoved() || player.level() != minecraft.level);
        for (var player : minecraft.level.players()) {
            if (!HeavenPlan.isFusing(player) || camera.distanceToSqr(player) > 32 * 32) {
                roundabout$lastFusionTick.remove(player);
                continue;
            }
            long age = HeavenFusionTiming.age(player);
            if (age >= HeavenFusionTiming.blackoutTick(player)) {
                continue;
            }
            if (age % 9 == 0) {
                MenacingParticle.addFusionParticle(minecraft, player);
            }
            float animationAge = HeavenFusionTiming.animationAge(player, 0);
            if (roundabout$crossedFusionBite(player, animationAge)
                    && MainUtil.getMobBleed(player)) {
                boolean firstPerson = camera == player && minecraft.options.getCameraType().isFirstPerson();
                float bitePose = Math.min(animationAge, HeavenFusionTiming.BITE_TICK + 1);
                BloodParticle.addFusionBurst(minecraft, GreenBabyFusionPose.bitePosition(player, firstPerson, bitePose), firstPerson);
            }
        }
    }

    @Unique
    private boolean roundabout$crossedFusionBite(AbstractClientPlayer player, float animationAge) {
        long tick = player.level().getGameTime();
        Long previous = roundabout$lastFusionTick.get(player);
        if (previous == null || previous < tick) roundabout$lastFusionTick.put(player, tick);
        if (animationAge < HeavenFusionTiming.BITE_TICK) {
            return false;
        }
        long start = ((HeavenCutsceneState) player).roundabout$getFusionStart();
        if (previous == null || previous < start) {
            return animationAge < HeavenFusionTiming.BITE_TICK + 1;
        }
        return HeavenFusionTiming.animationAge(player, previous - tick) < HeavenFusionTiming.BITE_TICK;
    }
}
