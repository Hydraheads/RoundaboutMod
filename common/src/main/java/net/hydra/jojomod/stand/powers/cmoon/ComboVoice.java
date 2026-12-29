package net.hydra.jojomod.stand.powers.cmoon;

import java.util.function.IntUnaryOperator;

public final class ComboVoice {
    private int previous, slot, clip;

    public int attack(int phase, IntUnaryOperator random) {
        if (phase < 1 || phase > 3) return 0;
        if (previous == 0 || phase <= previous) {
            slot = 1 + random.applyAsInt(3);
            clip = 1 + random.applyAsInt(3);
        }
        previous = phase;
        return phase == slot ? clip : 0;
    }

    public void reset() {
        previous = slot = clip = 0;
    }
}
