package net.hydra.jojomod.powers.power_types;

import net.hydra.jojomod.powers.GeneralPowers;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;

public class FooFightersGeneralPowers extends PunchingGeneralPowers {
    public FooFightersGeneralPowers(LivingEntity self) {
        super(self);
    }

    public FooFightersGeneralPowers() {
        super(null);
    }

    @Override
    public GeneralPowers generatePowers(LivingEntity entity) {
        return new FooFightersGeneralPowers(entity);
    }

    public Component getPowerName() {
        return Component.translatable("text.roundabout.powers.plankton_colony");
    }

    @Override
    public Component getPowerTagName() {
        return Component.translatable("text.roundabout.powers.plankton_colony_select");
    }

    @Override
    public boolean canGuard() {
        return super.canGuard();
    }


}
