package net.hydra.jojomod.client.cmoon;

import net.hydra.jojomod.sound.ModSounds;
import java.util.*;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.*;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;

public final class FieldFeedback {
    private static final Map<UUID, Hum> sounds = new HashMap<>();
    private static Object world;

    public static void tick() {
        var mc = Minecraft.getInstance();
        if (world != mc.level) {
            sounds.values().forEach(Hum::end);
            sounds.clear();
            world = mc.level;
        }
        if (mc.level == null || mc.player == null || mc.isPaused()) return;
        Set<UUID> active = new HashSet<>();
        for (var entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof CMoonEntity stand) || !stand.isAlive() || !stand.fieldActive()
                    || stand.getUser() == null || !stand.getUser().isAlive()) continue;
            LivingEntity owner = stand.getUser();
            LivingEntity center = owner;
            if (center.distanceToSqr(mc.player) > 1024) continue;
            active.add(stand.getUUID());
            Hum previous = sounds.get(stand.getUUID());
            if (previous == null || previous.isStopped()) {
                Hum sound = new Hum(stand, center);
                sounds.put(stand.getUUID(), sound);
                mc.getSoundManager().play(sound);
            }
        }
        sounds.entrySet().removeIf(e -> {
            if (active.contains(e.getKey())) return false;
            e.getValue().end();
            return true;
        });
    }

    private static final class Hum extends AbstractTickableSoundInstance {
        private final CMoonEntity stand;
        private final LivingEntity center;

        Hum(CMoonEntity stand, LivingEntity center) {
            super(ModSounds.C_MOON_FIELD_LOOP_EVENT, SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
            this.stand = stand;
            this.center = center;
            looping = true;
            delay = 0;
            volume = .35f;
            pitch = 1;
            attenuation = Attenuation.LINEAR;
            x = center.getX();
            y = center.getY();
            z = center.getZ();
        }

        public void tick() {
            if (!stand.isAlive() || !center.isAlive() || !stand.fieldActive()
                    || Minecraft.getInstance().level != stand.level() || stand.getUser() != center) {
                        stop();
                        return;
                    }
            x = center.getX();
            y = center.getY();
            z = center.getZ();
        }

        void end() {
            stop();
        }

        public boolean canPlaySound() {
            return !isStopped();
        }
    }
}
