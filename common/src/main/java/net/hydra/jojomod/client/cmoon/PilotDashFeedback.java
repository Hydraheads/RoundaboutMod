package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.networking.cmoon.PilotDashCue;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.event.powers.StandUser;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.*;
import net.minecraft.sounds.SoundSource;

public final class PilotDashFeedback {
    private static PilotDashCue pending;
    private static LocalPlayer recipient;
    private static int waitTicks;

    public static void accept(PilotDashCue cue) {
        var mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;
        pending = cue;
        recipient = mc.player;
        waitTicks = 5;
        tryPlay();
    }

    private static void tryPlay() {
        var mc = Minecraft.getInstance();
        if (pending == null) return;
        if (mc.player != recipient || mc.level == null
                || !(((StandUser) mc.player).roundabout$getStandPowers() instanceof PowersCMoon)) {
                    clear();
                    return;
                }

        int controlling = ((IPlayerEntity) mc.player).roundabout$getControlling();
        if (mc.level.getEntity(controlling) instanceof CMoonEntity stand && pending.stand().equals(stand.getUUID())) {
            mc.getSoundManager().play(new Dash(pending.second()));
            clear();
        }
    }

    private static void clear() {
        pending = null;
        recipient = null;
        waitTicks = 0;
    }

    public static void tick() {
        if (pending == null) return;
        tryPlay();
        if (pending != null && --waitTicks <= 0) clear();
    }

    private static final class Dash extends AbstractSoundInstance {
        Dash(boolean second) {
            super((second ? ModSounds.C_MOON_DASH_2_EVENT : ModSounds.C_MOON_DASH_1_EVENT), SoundSource.PLAYERS,
                    SoundInstance.createUnseededRandom());
            relative = true;
            attenuation = Attenuation.NONE;
            volume = 1.5f;
            pitch = 1;
        }
    }
}
