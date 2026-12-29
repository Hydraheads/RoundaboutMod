package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.sound.ModSounds;
import java.util.*;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.*;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;

public final class FieldPreparationFeedback {
    private static final Map<UUID, Preparation> sounds = new HashMap<>();
    private static final Map<UUID, Integer> heard = new HashMap<>();
    private static Object world;

    private FieldPreparationFeedback() {}

    public static void tick() {
        var mc = Minecraft.getInstance();
        if (world != mc.level) {
            sounds.values().forEach(Preparation::end);
            sounds.clear();
            heard.clear();
            world = mc.level;
        }
        if (mc.level == null || mc.player == null || mc.isPaused()) return;
        Set<UUID> active = new HashSet<>();
        for (var entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof CMoonEntity stand) || stand.fieldCharge() <= 0 || !stand.isAlive()) continue;
            var owner = stand.getUser();
            if (owner == null || !owner.isAlive()) continue;
            UUID id = stand.getUUID();
            active.add(id);
            if (!Objects.equals(heard.get(id), stand.fieldPreparationSequence())) {
                Preparation old = sounds.remove(id);
                if (old != null) old.end();
                Preparation next = new Preparation(stand, owner);
                sounds.put(id, next);
                heard.put(id, stand.fieldPreparationSequence());
                mc.getSoundManager().play(next);
            }
        }
        sounds.entrySet().removeIf(entry -> {
            if (active.contains(entry.getKey()) && !entry.getValue().isStopped()) return false;
            entry.getValue().end();
            return true;
        });
        heard.keySet().removeIf(id -> !active.contains(id));
    }

    public static void burst(LivingEntity owner, int ticks) {
        Minecraft.getInstance().getSoundManager().play(new Burst(owner, ticks));
    }

    private static final class Burst extends AbstractTickableSoundInstance {
        private final LivingEntity owner;
        private int ticks;

        Burst(LivingEntity owner, int ticks) {
            super(ModSounds.C_MOON_COUNTER_EVENT, SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
            this.owner = owner;
            this.ticks = ticks;
            volume = 1;
            pitch = 1;
            x = owner.getX();
            y = owner.getY();
            z = owner.getZ();
        }

        @Override
        public void tick() {
            if (--ticks <= 0 || owner.isRemoved() || Minecraft.getInstance().level != owner.level()) stop();
        }
    }

    private static final class Preparation extends AbstractTickableSoundInstance {
        private final CMoonEntity stand;
        private final LivingEntity owner;
        private final int sequence;

        Preparation(CMoonEntity stand, LivingEntity owner) {
            super(ModSounds.C_MOON_CHANGE_GRAVITY_EVENT, SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
            this.stand = stand;
            this.owner = owner;
            sequence = stand.fieldPreparationSequence();
            volume = 1;
            pitch = 1;
            looping = false;
            position();
        }

        private void position() {
            x = owner.getX();
            y = owner.getY();
            z = owner.getZ();
        }

        @Override
        public void tick() {
            if (!stand.isAlive() || stand.isRemoved() || !owner.isAlive() || owner.isRemoved()
                    || stand.fieldCharge() <= 0 || stand.fieldPreparationSequence() != sequence
                    || Minecraft.getInstance().level != stand.level()) end();
            else position();
        }

        void end() {
            stop();
            Minecraft.getInstance().getSoundManager().stop(this);
        }
    }
}
