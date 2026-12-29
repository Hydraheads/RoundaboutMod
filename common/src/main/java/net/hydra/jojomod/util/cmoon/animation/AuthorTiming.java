package net.hydra.jojomod.util.cmoon.animation;

import net.hydra.jojomod.stand.powers.cmoon.Balance;
import net.hydra.jojomod.entity.stand.StandEntity;

public final class AuthorTiming {
    private AuthorTiming() {}

    public static final String[] BAM_NAMES = {
        "RightArmBAM", "RightArmBAM2", "RightArmBAM3", "LeftArmBAM", "LeftArmBAM4", "LeftArmBAM3" };

    public static boolean usesCounter(boolean automatic, int animation, int band) {
        return animation == StandEntity.FINAL_ATTACK_WINDUP;
    }

    public static boolean usesOrdinaryInversionAim(boolean remote, boolean display, int animation, int band) {
        return !remote && !display && (animation == StandEntity.FINAL_ATTACK_WINDUP
                || animation == StandEntity.FINAL_ATTACK && band > 0);
    }

    public static float counter(float ticks) {
        return 1.75f * clamp(ticks / Balance.INVERSION_CHARGE_TICKS);
    }

    public static final float STRIKE_START = 1.20833f;
    public static final int STRIKE_CONTACT_TICK = 5;

    public static final int STRIKE_END_TICK = 13;

    public static float releasedStrike(float ticks, boolean remote) {
        float contact = remote ? 1.33333f : 1.29167f;
        float end = remote ? 1.95833f : 1.625f;
        if (ticks <= STRIKE_CONTACT_TICK) {
            float progress = clamp(ticks / STRIKE_CONTACT_TICK);
            return STRIKE_START + (contact - STRIKE_START) * progress * progress;
        }
        return contact + (end - contact) * clamp(
                (ticks - STRIKE_CONTACT_TICK) / (float) (STRIKE_END_TICK - STRIKE_CONTACT_TICK));
    }

    public static float strikeAdvance(float ticks, boolean remote) {
        float progress = ticks <= STRIKE_CONTACT_TICK ? clamp(ticks / STRIKE_CONTACT_TICK) : 1 - clamp(
                (ticks - STRIKE_CONTACT_TICK) / (float) (STRIKE_END_TICK - STRIKE_CONTACT_TICK));
        return (remote ? .55f : .7f) * progress * progress * (3 - 2 * progress);
    }

    public static float strikeEchoStrength(float ticks) {
        return clamp(ticks) * (1 - clamp((ticks - STRIKE_CONTACT_TICK - 1) / 4f));
    }

    public static float pilot(float ticks) {
        if (ticks <= Balance.PILOT_WINDUP) return 1.20833f * clamp(ticks / Balance.PILOT_WINDUP);
        if (ticks <= Balance.PILOT_IMPACT) return 1.20833f + .125f * clamp(
                (ticks - Balance.PILOT_WINDUP) / (Balance.PILOT_IMPACT - Balance.PILOT_WINDUP));
        return 1.33333f + .625f * clamp((ticks - Balance.PILOT_IMPACT) / (20 - Balance.PILOT_IMPACT));
    }

    public static float surface(float ticks, boolean large) {
        float impact = large ? 20 : 10;
        if (ticks <= impact) return .875f * clamp(ticks / impact);
        return .875f + .83333f * clamp((ticks - impact) / (24 - impact));
    }

    private static float clamp(float value) {
        return Math.max(0, Math.min(1, value));
    }
}
