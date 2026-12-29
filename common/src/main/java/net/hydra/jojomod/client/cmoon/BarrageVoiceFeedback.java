package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.sound.ModSounds;
import java.util.*;
import net.hydra.jojomod.util.cmoon.animation.RemoteAudio;
import net.hydra.jojomod.util.cmoon.animation.VoiceSequence;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.*;
import net.minecraft.sounds.SoundSource;

public final class BarrageVoiceFeedback {
    private static final Map<UUID, Voice> sounds = new HashMap<>();
    private static final Map<UUID, VoiceSequence> heard = new HashMap<>();
    private static Object world;

    public static boolean active(CMoonEntity stand) {
        return stand.isAlive() && !stand.isRemoved() && !stand.getDisplay() && RemoteAudio.barrage(
                stand.isControlModeActive(), stand.isAutoModeActive(), stand.isRetreatActive(), stand.getAnimation());
    }

    public static void tick() {
        var mc = Minecraft.getInstance();
        if (world != mc.level) {
            sounds.values().forEach(Voice::end);
            sounds.clear();
            heard.clear();
            world = mc.level;
        }
        if (mc.level == null || mc.player == null || mc.isPaused()) return;
        Set<UUID> active = new HashSet<>();
        Set<UUID> loaded = new HashSet<>();
        for (var entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof CMoonEntity stand)) continue;
            UUID id = stand.getUUID();
            loaded.add(id);
            boolean remote = (stand.isControlModeActive() || stand.isAutoModeActive()) && !stand.isRetreatActive();
            boolean barraging = active(stand);
            boolean start = heard.computeIfAbsent(id, unused -> new VoiceSequence())
                    .update(stand.barrageSequence(), remote, barraging);
            if (!barraging) continue;
            active.add(id);
            if (!start) continue;
            Voice old = sounds.remove(id);
            if (old != null) old.end();
            Voice sound = new Voice(stand);
            sounds.put(id, sound);
            mc.getSoundManager().play(sound);
        }
        sounds.entrySet().removeIf(entry -> {
            if (active.contains(entry.getKey()) && !entry.getValue().isStopped()) return false;
            entry.getValue().end();
            return true;
        });

        heard.keySet().removeIf(id -> !loaded.contains(id));
    }

    private static final class Voice extends AbstractTickableSoundInstance {
        private final CMoonEntity stand;
        private final int sequence;

        Voice(CMoonEntity stand) {
            super(ModSounds.C_MOON_BARRAGE_VOICE_EVENT, SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
            this.stand = stand;
            sequence = stand.barrageSequence();
            volume = 1;
            pitch = 1;
            looping = false;
            attenuation = Attenuation.LINEAR;
            updatePosition();
        }

        private void updatePosition() {
            x = stand.getX();
            y = stand.getY();
            z = stand.getZ();
        }

        @Override
        public void tick() {
            if (Minecraft.getInstance().level != stand.level() || !active(stand)
                    || sequence != stand.barrageSequence()) {
                        stop();
                        return;
                    }
            updatePosition();
        }

        void end() {
            stop();
        }
    }
}
