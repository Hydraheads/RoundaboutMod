package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public final class Skill3KeyEvents {
    public static void key(int key, int scanCode, int action) {
        if (KeyInputRegistry.abilityThreeKey.matches(key, scanCode)) edge(action);
    }

    public static void mouse(int button, int action) {
        if (KeyInputRegistry.abilityThreeKey.matchesMouse(button)) edge(action);
    }

    private static void edge(int action) {
        var mc = Minecraft.getInstance();
        if (mc.player == null) return;
        var user = (StandUser) mc.player;
        if (!(user.roundabout$getStandPowers() instanceof PowersCMoon powers)) return;
        if (action == GLFW.GLFW_RELEASE) {
            powers.releaseSkill3();
            return;
        }
        if (action != GLFW.GLFW_PRESS || mc.screen != null || !mc.player.isAlive() || user.roundabout$isSealed()
                || user.roundabout$isDazed() || mc.player.hasEffect(ModEffects.IMPRINTING)
                || HeavenPlan.locksInput(mc.player)) return;

        powers.preButtonInput3(true, mc.options);
    }
}
