package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;

import java.util.ArrayList;
import java.util.List;

public class PowersSexPistols extends NewDashPreset {
    public List<LivingEntity> sexPistolsTargets = new ArrayList<>();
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
    public void renderIcons(GuiGraphics context, int x, int y) {
            setSkillIcon(context, x, y, 2, StandIcons.SEX_PISTOLS_TARGET, PowerIndex.SKILL_2);
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        super.renderIcons(context, x, y);
    }
    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_2_NORMAL -> {
                targetSelectToggle();
            }
            case SKILL_3_NORMAL-> {
                dash();
            }
        }
    }
    public void targetSelectToggle(){}
    @Override
    public Component ifWipListDev() {return Component.literal(  "Scary Chat, Igpp, Bungus, Dogael, and The Trans-fem Duck ").withStyle(ChatFormatting.YELLOW);}
}

