package net.hydra.jojomod.util.cmoon.animation;

import net.hydra.jojomod.entity.stand.StandEntity;

public final class RemoteAudio {
    private RemoteAudio() {}

    public static boolean barrage(boolean pilot, boolean auto, boolean retreat, int animation) {
        return (pilot || auto) && !retreat && animation == StandEntity.BARRAGE;
    }
}
