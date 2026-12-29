package net.hydra.jojomod.util.cmoon.animation;

import net.hydra.jojomod.entity.cmoon.CMoonEntity;

public final class ControlAnimationRules {
    private ControlAnimationRules() {}

    public static int clip(boolean personal, boolean automatic, boolean retreat, int mode, int animation,
            float walking) {
        if ((!personal && !automatic && !retreat) || mode == 4) return -1;
        if (animation >= 1 && animation <= 3) return animation;
        if (mode != CMoonEntity.MODE_IDLE && mode != CMoonEntity.MODE_GRAVITY_FIELD) return -1;
        return animation == 0 && walking <= .01f ? 0 : -1;
    }

    public static float comboSeconds(int phase, float ticks, int meltLevel) {
        if (phase < 1 || phase > 3) return 0;
        float contact = phase == 3 ? .45833f : .375f;
        float length = phase == 3 ? .54167f : .45833f;
        float impactTick = (phase == 1 ? 5 : 6) + Math.max(0, meltLevel);
        return Math.min(length, Math.max(0, ticks) * contact / impactTick);
    }
}
