package net.hydra.jojomod.event;

import net.hydra.jojomod.event.index.CorpseParts;
import net.minecraft.world.level.Level;

public class HallowedData {
    // REFER TO CorpseParts FOR THE INT BOOLEAN MANAGER
    public int corpsePartsMask = 0;
    // literally just used as a flag, other fates and powers set their level from -1 to 0 once the game sees that they have it,
    // but hallowed doesn't have levels, so this is the flag workaround
    public boolean queried = false;

    public HallowedData(Level lv) {
        if (!lv.isClientSide()) {
            this.queried = true;
        }
    }

    public HallowedData(int corpsePartsMask) {
        this.corpsePartsMask = corpsePartsMask;
        this.queried = true;
    }

    public boolean hasPart(CorpseParts part) {
        return part.isEnabled(this.corpsePartsMask);
    }

    public boolean setPart(CorpseParts part, boolean obtained) {
        int updated = part.set(this.corpsePartsMask, obtained);
        if (updated == this.corpsePartsMask) {
            return false;
        }
        this.corpsePartsMask = updated;
        return true;
    }

    public boolean obtainPart(CorpseParts part) {
        return setPart(part, true);
    }

    public boolean removePart(CorpseParts part) {
        return setPart(part, false);
    }

    public void togglePart(CorpseParts part) {
        this.corpsePartsMask = part.toggle(this.corpsePartsMask);
    }

    public int getObtainedCount() {
        return Integer.bitCount(this.corpsePartsMask & CorpseParts.ALL_PARTS_MASK);
    }

    public boolean hasAllParts() {
        return (this.corpsePartsMask & CorpseParts.ALL_PARTS_MASK) == CorpseParts.ALL_PARTS_MASK;
    }
}