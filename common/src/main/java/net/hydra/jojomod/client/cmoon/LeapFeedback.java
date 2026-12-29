package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.sound.ModSounds;
import java.util.*;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.*;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;

public final class LeapFeedback {
    private static final Map<UUID, Leap> sounds = new HashMap<>();
    private static final Map<UUID, Integer> heard = new HashMap<>();
    private static Object world;

    public static void tick() {
        var mc = Minecraft.getInstance();
        if (world != mc.level) {
            sounds.values().forEach(Leap::end);
            sounds.clear();
            heard.clear();
            world = mc.level;
        }
        if (mc.level == null || mc.player == null || mc.isPaused()) return;
        Set<UUID> active = new HashSet<>();
        for (var entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof CMoonEntity stand) || stand.leapSound() == 0 || !stand.isAlive()) continue;
            var target = mc.level.getEntity(stand.leapSound());
            if (!(target instanceof LivingEntity living) || !living.isAlive()) continue;
            active.add(stand.getUUID());
            if (!Objects.equals(heard.get(stand.getUUID()), stand.leapSequence())) {
                Leap old = sounds.remove(stand.getUUID());
                if (old != null) old.end();
                Leap sound = new Leap(stand, living);
                heard.put(stand.getUUID(), stand.leapSequence());
                sounds.put(stand.getUUID(), sound);
                mc.getSoundManager().play(sound);
            }
        }
        sounds.entrySet().removeIf(entry -> {
            if (active.contains(entry.getKey()) && !entry.getValue().isStopped()) return false;
            entry.getValue().end();
            return true;
        });
        heard.keySet().removeIf(id -> !active.contains(id));
    }

    private static final class Leap extends AbstractTickableSoundInstance {
        private final CMoonEntity stand;
        private final LivingEntity emitter;
        private final int sequence;
        private int age;
        private boolean airborne;

        Leap(CMoonEntity stand, LivingEntity emitter) {
            super(ModSounds.C_MOON_LEAP_EVENT, SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
            this.stand = stand;
            this.emitter = emitter;
            sequence = stand.leapSequence();
            volume = .95f;
            pitch = 1;
            looping = false;
            attenuation = Attenuation.LINEAR;
            x = emitter.getX();
            y = emitter.getY();
            z = emitter.getZ();
        }

        @Override
        public void tick() {
            if (!emitter.onGround()) airborne = true;
            if (!emitter.isAlive() || !stand.isAlive() || stand.leapSound() != emitter.getId()
                    || sequence != stand.leapSequence() || Minecraft.getInstance().level != stand.level()
                    || emitter.onGround() && (airborne || ++age > 3) || emitter.isInWaterOrBubble()
                    || emitter.isInLava()) {
                        stop();
                        return;
                    }
            x = emitter.getX();
            y = emitter.getY();
            z = emitter.getZ();
        }

        void end() {
            stop();
        }
    }
}
