package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;

public class PowersSexPistols extends NewDashPreset {
    @Override
    public boolean isSecondaryStand() {return true;}
    public PowersSexPistols(LivingEntity self) {
        super(self);
    }
    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersSexPistols(entity);
    }
    @Override
    public boolean isWip() {return true;}

    @Override
    public Component ifWipListDevStatus() {return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.GREEN);}

    @Override
    public Component ifWipListDev() {return Component.literal(  "Scary Chat, Igpp, and Bungus ").withStyle(ChatFormatting.YELLOW);}
}

