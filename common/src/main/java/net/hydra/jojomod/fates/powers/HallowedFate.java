package net.hydra.jojomod.fates.powers;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.ILevelAccess;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.event.HallowedData;
import net.hydra.jojomod.event.SpinData;
import net.hydra.jojomod.event.index.CorpseParts;
import net.hydra.jojomod.event.index.LocacacaCurseIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.fates.FatePowers;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.intellij.lang.annotations.Identifier;

import java.util.ArrayList;
import java.util.List;

public class HallowedFate extends FatePowers {
    // look at HallowedData for corpse parts tracking
    // move bytes
    private static final byte
            DEBUG_PRINT_THING = 53,
            SCAN = 54;

    // for right eye
    private static final float SCAN_DISTANCE = 10;

    // basic setup stuff here
    public HallowedFate() {
        super();
    }

    public HallowedFate(LivingEntity self) {
        super(self);
    }

    /**
     * This is imporant, on every fate class, override this and do something like
     * return new VampireFate(entity);
     */
    public FatePowers generateFatePowers(LivingEntity entity) {
        return new HallowedFate(entity);
    }

    @Override
    /**The text name of the fate*/
    public Component getFateName() {
        return Component.translatable("text.roundabout.fate.hallowed");
    }

    // start of move methods

    @Override
    public void powerActivate(PowerContext context) {
        switch (context) {
            case SKILL_2_NORMAL, SKILL_2_CROUCH -> {
                setScanClient();
            }
            case SKILL_3_NORMAL -> {
                if (hasPart(CorpseParts.LEGS)) {
                    dash();
                }
            }
            // debug thing to test the corpse part byte tracker
            case SKILL_4_NORMAL -> {
                if (this.getSelf() instanceof IPlayerEntity playerEntity) {
                    HallowedData data = playerEntity.rdbt$getHallowedData();
                    List<String> activeParts = new ArrayList<>();
                    for (CorpseParts part : CorpseParts.values()) {
                        if (data.hasPart(part)) {
                            activeParts.add(part.name());
                        }
                    }
                    Roundabout.LOGGER.info("Active corpse parts client (mask={}): {}",
                            data.corpsePartsMask,
                            activeParts.isEmpty() ? "none" : String.join(", ", activeParts));
                }
                ((StandUser) this.getSelf()).roundabout$tryPower(DEBUG_PRINT_THING, true);
                tryPowerPacket(DEBUG_PRINT_THING);
            }
        }
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == DEBUG_PRINT_THING) {
            return executePrintThing();
        } else if (move == SCAN) {
            setScanServer();
        }
        else if (move == PowerIndex.NONE && this.getSelf() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.stopBallPilotServer();
        }
        return super.setPowerOther(move, lastMove);
    }

    private boolean executePrintThing() {
        if (this.getSelf() instanceof IPlayerEntity playerEntity) {
            HallowedData data = playerEntity.rdbt$getHallowedData();
            List<String> activeParts = new ArrayList<>();
            for (CorpseParts part : CorpseParts.values()) {
                if (data.hasPart(part)) {
                    activeParts.add(part.name());
                }
            }
            Roundabout.LOGGER.info("Active corpse parts server (mask={}): {}",
                    data.corpsePartsMask,
                    activeParts.isEmpty() ? "none" : String.join(", ", activeParts));
            return true;
        }
        return false;
    }

    // legs start

    @Override
    public float getJumpDamageMult() {
        if (hasPart(CorpseParts.LEGS)) return 0.5F;
        return super.getJumpDamageMult();
    }

    // legs end

    // right eye start

    public void setScanClient(){
        if (!hasAnEye()) return;
        if (isScanning()){
            stopScanClient();
            return;
        }
        tryPower(SCAN, true);
        if (this.getSelf() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.tryStartBallPilotClient();
        }
        tryPowerPacket(SCAN);
    }

    public void setScanServer(){
        if (this.getSelf() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.tryStartBallPilotServer();
        }
        setAttackTimeDuring(0);
        setActivePower(SCAN);
    }

    public void stopScanClient(){
        if (this.getSelf() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.stopBallPilotClient();
        }
        tryPower(PowerIndex.NONE,true);
        tryPowerPacket(PowerIndex.NONE);
    }

    @Override
    public boolean highlightsEntity(Entity ent, Player player){
        Entity origin = player;
        if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin && spin.isPilotingBall()) {
            Entity piloted = spin.getPilotedBall();
            if (piloted != null) {
                origin = piloted;
            }
        }
        return isScanning() && MainUtil.getMobBleed(ent) && (!isSoundStolen(ent)) && ent.distanceTo(origin) <= SCAN_DISTANCE;
    }

    private boolean isSoundStolen(Entity ent){
        if ((((ILevelAccess)ent.level()).roundabout$isSoundPlunderedEntity(ent)) ||
                (((ILevelAccess)ent.level()).roundabout$isSoundPlundered(ent.blockPosition()))){
            return true;
        }
        if (ent instanceof LivingEntity LE && ((StandUser)LE).roundabout$getLocacacaCurse() == LocacacaCurseIndex.HEART)
            return true;
        return false;
    }

    // right eye end

    // end of move methods

    // icons start

    /*
     * Renders the icons for the stand's abilities on the GUI. Comments will specify
     * if icon is for courching, blocking, or normal.
     */
    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        // Ability 1 (Z)
        if (hasPart(CorpseParts.EARS)) {
            setSkillIcon(context, x, y, 1, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_2_SNEAK);
        }
        // Ability 2 (X)
        if (hasAnEye()) {
            setSkillIcon(context, x, y, 2, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_2_SNEAK);
        }
        // Ability 3 (C)
        if (hasPart(CorpseParts.LEGS)) {
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        }
        // Ability 4 (V)
        if (hasPart(CorpseParts.SPINE)) {
            setSkillIcon(context, x, y, 4, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_2_SNEAK);
        }
    }

    // icons end

    // getters and setters
    public boolean isScanning(){
        return getActivePower() == SCAN;
    }
    private boolean hasPart(CorpseParts part) {
        if (this.getSelf() instanceof IPlayerEntity playerEntity) {
            HallowedData data = playerEntity.rdbt$getHallowedData();
            return data.hasPart(part);
        }
        return false;
    }
    private boolean hasAnEye() {
        return hasPart(CorpseParts.LEFT_EYE) || hasPart(CorpseParts.RIGHT_EYE);
    }
    private boolean hasBothEyes() {
        return hasPart(CorpseParts.LEFT_EYE) && hasPart(CorpseParts.RIGHT_EYE);
    }
    // might be useful for the range check probably? idk, might as well add it
    private boolean hasAnEyeButNotBoth() {
        return hasAnEye() && !hasBothEyes();
    }
}
