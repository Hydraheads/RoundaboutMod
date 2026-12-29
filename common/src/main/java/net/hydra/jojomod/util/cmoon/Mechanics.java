package net.hydra.jojomod.util.cmoon;

import net.hydra.jojomod.stand.powers.cmoon.Balance;

public final class Mechanics {
    public static float standScale(float sizePercent, boolean baby) {
        return standScale(sizePercent, baby, false);
    }

    public static float standScale(float sizePercent, boolean baby, boolean firstPerson) {
        if (firstPerson) {
            return baby ? .5f : 1f;
        }
        return (baby ? .5f : .87f) * (.5f + sizePercent / 2f);
    }

    private Mechanics() {}

    public static float flightOpacity(float age, boolean hit) {
        return 1;
    }

    public static float cooldownFraction(float remaining, int maximum) {
        return maximum <= 0 ? 0 : Math.max(0, Math.min(1, remaining / maximum));
    }

    public static int autoKickCharge(int variation) {
        return switch (Math.floorMod(variation, 3)) {
            case 0 -> 7;
            case 1 -> 22;
            default -> Balance.INVERSION_CHARGE_TICKS;
        };
    }

    public static int autoAbility(int roll, boolean thrustReady) {
        return thrustReady ? Math.floorMod(roll, 3) : 1 + Math.floorMod(roll, 2);
    }

    public static boolean firstPersonArms(boolean owner, boolean piloting, boolean auto, boolean retreat,
            boolean firstPerson, int mode) {
                return owner && piloting && !auto && !retreat && firstPerson && mode != 5;
            }

    public static boolean combatTrails(
            boolean mining, boolean charge, boolean barrage, boolean punch, boolean finisher) {
                return charge;
            }

    public static int cIconState(boolean sneak, boolean grounded, boolean gravityChanged) {
        return sneak ? 2 : !grounded || gravityChanged ? 1 : 0;
    }

    public static float smooth(float t) {
        t = Math.max(0, Math.min(1, t));
        return t * t * (3 - 2 * t);
    }

    public static float approach(float value, boolean active) {
        return Math.max(0, Math.min(1, value + (active ? 1f : -1f) / 6f));
    }

    public static double hoverOffset(float elapsed, boolean enabled) {
        if (!enabled) return 0;
        double t = Math.max(0, elapsed - 12);
        return Math.sin(t * .075) * .055 * Math.min(1, t / 12);
    }

    public static double panelLane(int index) {
        return (Math.floorMod(index, 4) - 1.5) * 1.6;
    }

    public static int band(int charge, int maximum) {
        return charge >= maximum ? 2 : charge * 2 >= maximum ? 1 : 0;
    }

    public static int validatedCharge(int reported, long elapsed, int maximum) {
        return Math.max(0, Math.min(maximum, Math.min(reported, (int) Math.max(0, elapsed) + 2)));
    }

    public static int drain(boolean moving, boolean attacking, boolean vehicle) {
        return vehicle ? 4 : attacking ? 5 : moving ? 3 : 1;
    }

    public static double fallLimit(boolean upward) {
        return upward ? .13 : .22;
    }
}
