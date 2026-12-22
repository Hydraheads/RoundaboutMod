package net.hydra.jojomod.fates.powers;

import net.hydra.jojomod.fates.FatePowers;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;

public class HallowedFate extends FatePowers {
    // perhaps we can have something like the spin data tracker to track what corpse parts you have unlocked?
    // something like 1 byte that's bit shifted to act as a boolean tracker for everything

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
}
