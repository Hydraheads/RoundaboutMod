package net.hydra.jojomod.event.powers.heaven;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public final class HeavenFusionTiming {
    public static final int ANIMATION_TICKS = 440;
    public static final float BITE_TICK = 417.5F;
    public static final int PASSWORD_LYRIC_START = 17;
    public static final int PASSWORD_LYRIC_END = 60;
    private static final int BLACKOUT_TICK = ANIMATION_TICKS - 20;
    private static final int FULL_BLACKOUT_DURATION = 40;
    private static final int SHORT_BLACKOUT_DURATION = 30;
    private static final int PASSWORD_TRANSITION_TICKS = 12;
    private static final int PASSWORD_RESUME_ANIMATION_TICK = 360;
    private static final int PASSWORD_SKIP_TICKS =
            PASSWORD_RESUME_ANIMATION_TICK - PASSWORD_LYRIC_END - PASSWORD_TRANSITION_TICKS;

    private HeavenFusionTiming() {}

    public static long age(Player player) {
        // The server synchronizes the start tick so observers use the same clock
        return Math.max(0, player.level().getGameTime() - ((HeavenCutsceneState) player).roundabout$getFusionStart());
    }

    public static int blackoutTick(Player player) {
        return ((HeavenCutsceneState) player).roundabout$isShortFusion()
                ? BLACKOUT_TICK - PASSWORD_SKIP_TICKS : BLACKOUT_TICK;
    }

    public static int endTick(Player player) {
        return blackoutTick(player) + (((HeavenCutsceneState) player).roundabout$isShortFusion()
                ? SHORT_BLACKOUT_DURATION : FULL_BLACKOUT_DURATION);
    }

    public static float animationAge(Player player, float partialTick) {
        float age = age(player) + partialTick;
        if (((HeavenCutsceneState) player).roundabout$isShortFusion()) {
            // Compress the speaking hold and keep the original bite timing
            float progress = Mth.clamp((age - PASSWORD_LYRIC_END) / PASSWORD_TRANSITION_TICKS, 0, 1);
            age += PASSWORD_SKIP_TICKS * (float) Mth.smoothstep(progress);
        }
        return Math.min(ANIMATION_TICKS, age);
    }
}
