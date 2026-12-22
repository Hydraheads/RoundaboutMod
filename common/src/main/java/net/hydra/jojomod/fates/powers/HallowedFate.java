package net.hydra.jojomod.fates.powers;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.HallowedData;
import net.hydra.jojomod.event.SpinData;
import net.hydra.jojomod.event.index.CorpseParts;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.fates.FatePowers;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;

import java.util.ArrayList;
import java.util.List;

public class HallowedFate extends FatePowers {
    // look at HallowedData for corpse parts tracking
    // move bytes
    private static final byte
            DEBUG_PRINT_THING = 53;

    // basic setup stuff here
    public HallowedFate() {
        super();
    }
    public HallowedFate(LivingEntity self) {
        super(self);
    }

    /**This is imporant, on every fate class, override this and do something like
     *     return new VampireFate(entity); */
    public FatePowers generateFatePowers(LivingEntity entity){
        return new HallowedFate(entity);
    }
    @Override
    /**The text name of the fate*/
    public Component getFateName(){
        return Component.translatable("text.roundabout.fate.hallowed");
    }

    // start of move methods

    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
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

    // end of move methods
}
