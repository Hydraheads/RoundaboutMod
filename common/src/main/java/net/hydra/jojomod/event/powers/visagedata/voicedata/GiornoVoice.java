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

public class GiornoVoice extends VoiceData{
    public GiornoVoice(LivingEntity self) {
        super(self);
        addVoiceLine(new VoiceLine(203, ModSounds.GIORNO_IDLE_EVENT, VoiceLine.SOUND_CATEGORIES.IDLE));
        addVoiceLine(new VoiceLine(68, ModSounds.GIORNO_KILL_EVENT, VoiceLine.SOUND_CATEGORIES.KILL));
        addVoiceLine(new VoiceLine(35, ModSounds.GIORNO_DEATH_EVENT, VoiceLine.SOUND_CATEGORIES.DEATH));
        addVoiceLine(new VoiceLine(19, ModSounds.GIORNO_HURT_EVENT, VoiceLine.SOUND_CATEGORIES.HURT));
        addVoiceLine(new VoiceLine(32, ModSounds.GIORNO_SUMMON_EVENT, VoiceLine.SOUND_CATEGORIES.SUMMON));
    }

    public void playLifeCreation() {
        if (attackCooldown > -1 || inTheMiddleOfTalking()) return;
        playSoundAttack(ModSounds.GIORNO_LIFE_EVENT, 52);
    }

    /*
    @Override
    public void challenge(){
        if (this.self.tickCount % 11 == 0) {
            AABB aab = this.self.getBoundingBox().inflate(10.0, 8.0, 10.0);
            List<? extends LivingEntity> le = this.self.level().getNearbyEntities(LivingEntity.class,
                    roundabout$attackTargeting, self, aab);
            Iterator var4 = le.iterator();
            while (var4.hasNext()) {
                LivingEntity nle = (LivingEntity) var4.next();
                VoiceData vd = null;
                if (nle instanceof Player pl) {
                    IPlayerEntity ipe = ((IPlayerEntity) pl);
                    vd = ipe.roundabout$getVoiceData();
                }
                if (vd instanceof DiavoloVoice dv) {
                    if (!dv.inTheMiddleOfTalking() && !nle.isCrouching() && dv.challengeCooldown <= -1) {
                        double db = Math.random();
                        if (db > 0.5F) {
                            playSoundChallenge(ModSounds.GIORNO_DIAVOLO_EVENT,something lol);
                        } else (db > 0.5) {
                            dv.challengeId(20,1);
                        }
                    }
                }
            }
        }
    }
    */
}
