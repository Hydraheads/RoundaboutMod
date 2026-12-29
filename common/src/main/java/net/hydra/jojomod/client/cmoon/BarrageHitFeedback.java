package net.hydra.jojomod.client.cmoon;

import java.util.*;
import net.hydra.jojomod.util.cmoon.animation.BarrageSoundTiming;
import net.hydra.jojomod.networking.cmoon.BarrageSoundCue;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.*;
import net.minecraft.sounds.SoundSource;

public final class BarrageHitFeedback {
    private static final Map<UUID, Barrage> sounds = new HashMap<>();
    private static Object world;

    public static void accept(BarrageSoundCue cue) {
        var mc = Minecraft.getInstance();
        resetWorld();
        if (!cue.active()) {
            Barrage old = sounds.remove(cue.stand());
            if (old != null) old.end();
            return;
        }
        if (mc.level == null || mc.player == null || mc.isPaused()
                || !(mc.level.getEntity(cue.entityId()) instanceof CMoonEntity stand)
                || !stand.getUUID().equals(cue.stand())) return;
        Barrage barrage = sounds.get(cue.stand());
        if (barrage == null || barrage.stand != stand) {
            if (barrage != null) barrage.end();
            barrage = new Barrage(stand);
            sounds.put(cue.stand(), barrage);
        }
        if (barrage.lastTick == cue.tick()) return;
        barrage.lastTick = cue.tick();
        long now = System.nanoTime();
        barrage.until = now + 300_000_000L;
        barrage.timing.burst(now);
    }

    public static void frame() {
        var mc = Minecraft.getInstance();
        resetWorld();
        if (mc.level == null || mc.player == null || mc.isPaused()) {
            clear();
            return;
        }
        long now = System.nanoTime();
        sounds.values().removeIf(barrage -> {
            if (now >= barrage.until || !valid(barrage.stand)) {
                barrage.end();
                return true;
            }
            barrage.hits.removeIf(hit -> now >= hit.until);
            if (barrage.timing.poll(now)) {
                Hit hit = new Hit(barrage.stand, now);
                barrage.hits.add(hit);
                mc.getSoundManager().play(hit);
            }
            return false;
        });
    }

    public static void clear() {
        sounds.values().forEach(Barrage::end);
        sounds.clear();
    }

    private static void resetWorld() {
        var level = Minecraft.getInstance().level;
        if (world != level) {
            clear();
            world = level;
        }
    }

    private static boolean valid(CMoonEntity stand) {
        var owner = stand.getUser();
        return stand.level() == Minecraft.getInstance().level && stand.isAlive() && !stand.isRemoved()
                && !stand.getDisplay() && !stand.isRetreatActive() && owner != null && owner.isAlive()
                && ((StandUser) owner).roundabout$getActive()
                && !PowerTypes.isErasingTime(owner)
                && !PowerTypes.isInADifferentExistenceNoTE(owner, Minecraft.getInstance().player)
                && !((TimeStop) stand.level()).CanTimeStopEntity(owner);
    }

    private static final class Barrage {
        private final CMoonEntity stand;
        private final BarrageSoundTiming timing = new BarrageSoundTiming();
        private final List<Hit> hits = new ArrayList<>();
        private long until;
        private long lastTick = Long.MIN_VALUE;

        Barrage(CMoonEntity stand) {
            this.stand = stand;
        }

        void end() {
            timing.clear();
            hits.forEach(Hit::end);
            hits.clear();
        }
    }

    private static final class Hit extends AbstractTickableSoundInstance {
        private final CMoonEntity stand;
        private final long until;

        Hit(CMoonEntity stand, long now) {
            super(ModSounds.C_MOON_BARRAGE_HIT_EVENT, SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
            this.stand = stand;
            until = now + 600_000_000L;
            volume = .65f;
            pitch = .9f + stand.getRandom().nextFloat() * .25f;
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
            if (!valid(stand)) {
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
