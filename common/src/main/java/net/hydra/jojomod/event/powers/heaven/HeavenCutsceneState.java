package net.hydra.jojomod.event.powers.heaven;

import net.minecraft.world.effect.MobEffectInstance;

import java.util.UUID;

public interface HeavenCutsceneState {
    long roundabout$getFusionStart();

    void roundabout$startFusion(int slot, boolean shortFusion);

    boolean roundabout$isShortFusion();

    String roundabout$getFusionLyric();

    void roundabout$setFusionLyric(String lyric);

    boolean roundabout$isEvolving();

    void roundabout$startEvolution(HeavenEvolution evolution);

    long roundabout$getAscentStart();

    void roundabout$startAscent(HeavenAscent ascent);

    void roundabout$chooseHeaven(UUID choiceId, HeavenAscent.Choice choice);

    void roundabout$trackAscentDescent(MobEffectInstance effect);
}
