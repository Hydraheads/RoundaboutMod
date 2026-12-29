package net.hydra.jojomod.stand.powers.cmoon;

import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.networking.cmoon.BarrageSoundCue;
import net.hydra.jojomod.networking.cmoon.Network;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

public final class BarrageRhythm {
    private CMoonEntity stand;
    private long lastSoundTick = Long.MIN_VALUE;

    public void play(LivingEntity user, CMoonEntity attackingStand) {
        if (user.level().isClientSide || attackingStand == null || PowerTypes.isErasingTime(user)) return;
        long tick = user.level().getGameTime();
        if (stand == attackingStand && lastSoundTick != Long.MIN_VALUE && tick - lastSoundTick < 4) return;
        if (stand != null && stand != attackingStand) stop(user);
        stand = attackingStand;
        lastSoundTick = tick;
        send(user, true);
    }

    public void stop(LivingEntity user) {
        if (user.level().isClientSide || stand == null) return;
        send(user, false);
        stand = null;
        lastSoundTick = Long.MIN_VALUE;
    }

    private void send(LivingEntity user, boolean active) {
        if (!(user.level() instanceof ServerLevel level)) return;
        var cue = new BarrageSoundCue(stand.getId(), stand.getUUID(), level.getGameTime(), active);
        double range = ModSounds.C_MOON_BARRAGE_HIT_EVENT.getRange(.65f);
        for (ServerPlayer player : level.players()) {
            if (active) {
                if (PowerTypes.isInADifferentExistenceNoTE(user, player)) continue;
                LivingEntity listener = ((StandUser) player).roundabout$getStandPowers().getPilotingStand();
                if (player != user && player.distanceToSqr(stand) > range * range
                        && (listener == null || listener.distanceToSqr(stand) > range * range)) continue;
            }
            Network.barrageSound(player, cue);
        }
    }
}
