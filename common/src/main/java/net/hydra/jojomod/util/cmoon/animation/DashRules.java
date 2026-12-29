package net.hydra.jojomod.util.cmoon.animation;

import net.hydra.jojomod.stand.powers.PowersWhitesnake;
import net.hydra.jojomod.util.gravity.cmoon.FieldPreparation;

public final class DashRules {
    public static final int DURATION_TICKS = 17;

    public static final int FORWARD = 115, LEFT = 116, RIGHT = 117, JUMP = 118;

    private DashRules() {}

    public static int animation(int move, int direction, boolean personal, boolean accepted) {
        if (!accepted || !personal || move != PowersWhitesnake.CONTROL_DASH || direction < -3 || direction > 4) return 0;
        return switch (direction) {
            case -3 -> 114;
            case -1, 1, 2 -> LEFT;
            case -2, 3, 4 -> RIGHT;
            default -> FORWARD;
        };
    }

    public static boolean isMovement(int animation) {
        return animation >= 114 && animation <= JUMP;
    }

    public static int duration(int animation) {
        return animation == 114 ? DURATION_TICKS : animation == JUMP ? 14 : 15;
    }

    public static float fieldSeconds(float charge, int maximum) {
        int initial = FieldPreparation.INITIAL;
        return 1.5f * Math.max(0, Math.min(1, (charge - initial) / Math.max(1, maximum - initial)));
    }

    public static boolean playBackward(int move, int direction, boolean personal, boolean accepted) {
        return accepted && personal && move == PowersWhitesnake.CONTROL_DASH && direction == -3;
    }
}
