package net.hydra.jojomod.event.powers.visagedata.voicedata;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.powers.VoiceLine;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.Iterator;
import java.util.List;

public class DiavoloVoice extends VoiceData{
    public DiavoloVoice(LivingEntity self) {
        super(self);
        addVoiceLine(new VoiceLine(217, ModSounds.DIAVOLO_IDLE_EVENT, VoiceLine.SOUND_CATEGORIES.IDLE));
        addVoiceLine(new VoiceLine(73, ModSounds.DIAVOLO_KILL_EVENT, VoiceLine.SOUND_CATEGORIES.KILL));
        addVoiceLine(new VoiceLine(47, ModSounds.DIAVOLO_DEATH_EVENT, VoiceLine.SOUND_CATEGORIES.DEATH));
        addVoiceLine(new VoiceLine(23, ModSounds.DIAVOLO_HURT_EVENT, VoiceLine.SOUND_CATEGORIES.HURT));
        addVoiceLine(new VoiceLine(28, ModSounds.DIAVOLO_SUMMON_EVENT, VoiceLine.SOUND_CATEGORIES.SUMMON));
    }

    public void playEpitaph() {
        if (attackCooldown > -1 || inTheMiddleOfTalking()) return;
        playSoundClient(ModSounds.DIAVOLO_EPITAPH_EVENT, 17);
    }

    public void playTimeErase() {
        if (attackCooldown > -1 || inTheMiddleOfTalking()) return;
        playSoundClient(ModSounds.DIAVOLO_TIME_ERASE_EVENT, 65);
    }

    @Override
    public void respondToChallenge(){
        if (challengeNumber == 1){
            playSoundChallenge(ModSounds.DIAVOLO_GIORNO_EVENT,130);
        }
    }
}
