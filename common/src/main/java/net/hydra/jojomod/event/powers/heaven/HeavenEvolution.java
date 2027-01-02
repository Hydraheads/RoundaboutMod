package net.hydra.jojomod.event.powers.heaven;

import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.entity.stand.WhitesnakeEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.networking.cmoon.Network;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;

public final class HeavenEvolution {
    private static final int SUMMON_DELAY = 6;
    private final WhitesnakeEntity whitesnake;
    private final StandDiscItem disc;
    private Phase phase = Phase.RECALLING;
    private long summonAt;
    private CMoonEntity moon;

    HeavenEvolution(WhitesnakeEntity whitesnake, StandDiscItem disc) {
        this.whitesnake = whitesnake;
        this.disc = disc;
    }

    public boolean tick(ServerPlayer player) {
        if (!player.isAlive() || player.isSpectator() || player.level() != whitesnake.level()) {
            return false;
        }
        StandUser user = (StandUser) player;
        if (phase == Phase.SUMMONING) {
            return !moon.isRemoved() && user.roundabout$getStand() == moon && moon.getFadeOut() < moon.getMaxFade();
        }
        if (!HeavenPlan.isWhitesnake(user.roundabout$getStandDisc()) || user.roundabout$getActive()
                || !disc.standPowers.isStandEnabled()) {
            return false;
        }
        if (phase == Phase.RECALLING) {
            // Wait for recall to finish before starting the summon delay
            if (whitesnake.isRemoved()) {
                summonAt = player.level().getGameTime() + SUMMON_DELAY;
                player.level().playSound(null, player.blockPosition(), ModSounds.C_MOON_EVOLUTION_EVENT,
                        SoundSource.PLAYERS, 1, 1);
                Network.evolutionSparks(player);
                phase = Phase.BEFORE_SUMMON;
            }
            return true;
        }
        return player.level().getGameTime() < summonAt || summonCMoon(player, user);
    }

    private boolean summonCMoon(ServerPlayer player, StandUser user) {
        disc.convertStuff(new ItemStack(disc), player);
        user.roundabout$summonStand(player.level(), true, false);
        if (!(user.roundabout$getStand() instanceof CMoonEntity summoned)) {
            return false;
        }
        if (HeavenPlan.secondPartEnabled()) {
            player.displayClientMessage(Component.translatable(HeavenPlan.MOON_HINT), true);
        }
        moon = summoned;
        phase = Phase.SUMMONING;
        return true;
    }

    private enum Phase {
        RECALLING,
        BEFORE_SUMMON,
        SUMMONING
    }
}
