package net.hydra.jojomod.stand.powers.cmoon;

public final class Balance {
    private Balance() {}

    public static final int INVERSION_CHARGE_TICKS = 30, INVERSION_HOLD_LIMIT = 40, SURFACE = 60, TRAP = 200,
            LAUNCH = 140, PILOT_LAUNCH = 120, DODGE = 140, LEAP = 160, AIR_DASH = 60, PILOT_WINDUP = 6,
            PILOT_IMPACT = 8, AUTO_COUNTER_WINDUP = 30, FIELD_CAPACITY = 600, FIELD_MIN_START = 30,
            FIELD_IDLE_INTERVAL = 4, FIELD_REUSE = 20, FIELD_EXHAUST = 30;
    public static final double PILOT_REACH = 3, FORWARD_SPEED = .168, LAUNCH_SPEED = .42;
    public static final int LAUNCH_TRAVEL_TICKS = 22, LAUNCH_HIT_TICK = 27, LAUNCH_FINISH_TICK = 28;
    public static final float BARRAGE_PLAYER = 8, BARRAGE_MOB = 18, BARRAGE_FINISHER_PLAYER = 3,
            BARRAGE_FINISHER_MOB = 8, EARLY_INVERSION_HIT = 4, MID_INVERSION_HIT = 4, MID_INVERSION_DELAYED = 7,
            FULL_INVERSION_HIT = 4, GRAVITY_PUNCH_HIT = 6, LAUNCH_LANDING_DAMAGE = 6;

    public static float launchLandingDamage(double height) {
        if (!Double.isFinite(height) || height <= 0) return 0;
        return height <= 1 ? 2 : height <= 3 ? 4 : LAUNCH_LANDING_DAMAGE;
    }

    public static float reducedInitialDamage(int band) {
        return 1.25f;
    }

    public static float panelVolleyDamage(int hit, boolean reduced) {
        if (!reduced) return 4;
        return switch (hit) {
            case 0 -> 1.25f;
            case 1 -> 1f;
            case 2 -> .75f;
            default -> .5f;
        };
    }

    public static float launchLandingDamage(double height, boolean reduced) {
        return launchLandingDamage(height) * (reduced ? .5f : 1f);
    }

    public static float inversionInitialDamage(int band) {
        return band == 0 ? EARLY_INVERSION_HIT : band == 2 ? FULL_INVERSION_HIT : MID_INVERSION_HIT;
    }
}
