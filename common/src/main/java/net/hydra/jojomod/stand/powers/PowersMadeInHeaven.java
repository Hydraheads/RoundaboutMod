package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.entity.stand.MadeInHeavenEntity;
import net.hydra.jojomod.event.*;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.stand.powers.presets.NewPunchingStand;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.concurrent.locks.Lock;

public class PowersMadeInHeaven extends NewPunchingStand {
    public PowersMadeInHeaven(LivingEntity self) {
        super(self);
    }

    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersMadeInHeaven(entity);
    }

    @Override
    public StandEntity getNewStandEntity() {
        return ModEntities.MADE_IN_HEAVEN.create(this.getSelf().level());
    }

    @Override
    public int getMaxGuardPoints() {
        return 15;
    }


    @Override
    public boolean isWip(){
        return true;
    }
    @Override
    public Component ifWipListDevStatus(){
        return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.AQUA);
    }
    @Override
    public Component ifWipListDev(){
        return Component.literal(  "Minetitano").withStyle(ChatFormatting.DARK_RED);
    }


    @Override
    public Component getSkinName(byte skinId) {
        switch (skinId) {
            case MadeInHeavenEntity.PART_6 -> {
                return Component.translatable("skins.roundabout.made_in_heaven.part_6");
            }
            case MadeInHeavenEntity.PART_6_MANGA -> {
                return Component.translatable("skins.roundabout.made_in_heaven.part_6_manga");
            }
        }
        return Component.translatable("skins.roundabout.made_in_heaven.part_6");
    }


    @Override
    public List<Byte> getSkinList() {
        List<Byte> $$1 = Lists.newArrayList();
        $$1.add(MadeInHeavenEntity.PART_6);
        $$1.add(MadeInHeavenEntity.PART_6_MANGA);
        if (this.getSelf() instanceof Player PE) {
            byte Level = ((IPlayerEntity) PE).roundabout$getStandLevel();
            ItemStack goldDisc = ((StandUser) PE).roundabout$getStandDisc();
            boolean bypass = PE.isCreative() || (!goldDisc.isEmpty() && goldDisc.getItem() instanceof MaxStandDiscItem);

        }
        return $$1;
    }

    @Override
    public byte getMaxLevel() {
        return 1;
    }

    @Override
    public void powerActivate(PowerContext context) {
        switch (context){
            case SKILL_1_GUARD -> {
                tryToggleafterimageFollowing();
            }

        }
    }

    public void tryToggleafterimageFollowing() {
        tryPower(PowerIndex.POWER_1_BLOCK, true);
        tryPowerPacket(PowerIndex.POWER_1_BLOCK);
    }


    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move) {
            case PowerIndex.POWER_1_BLOCK -> {
                afterimageFollowing = !afterimageFollowing;
            }


        }

        return super.setPowerOther(move, lastMove);
    }


    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();



        return $$1;
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        if (isGuarding()) {
            if (afterimageFollowing) {
                setSkillIcon(context, x, y, 1, StandIcons.MADE_IN_HEAVEN_SPEED_RIPPLE_MOVE, PowerIndex.SKILL_1_GUARD, 0);
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.MADE_IN_HEAVEN_SPEED_RIPPLE_STAY, PowerIndex.SKILL_1_GUARD, 0);
            }

        } else if (isHoldingSneak()) {
            setSkillIcon(context, x, y, 1, StandIcons.MADE_IN_HEAVEN_AFTERIMAGE_CHARGE, PowerIndex.SKILL_1_SNEAK, 0);
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.MADE_IN_HEAVEN_SPEED_RIPPLE, PowerIndex.SKILL_1, 0);
        }


        if (isGuarding()) {
            setSkillIcon(context, x, y, 2, StandIcons.MADE_IN_HEAVEN_SPEED_RING_MOVE, PowerIndex.SKILL_2_GUARD, 0);
        } else if (isHoldingSneak()) {
            setSkillIcon(context, x, y, 2, StandIcons.MADE_IN_HEAVEN_SPEED_RING, PowerIndex.SKILL_2_SNEAK, 0);
        } else {
            setSkillIcon(context, x, y, 2, StandIcons.MADE_IN_HEAVEN_BLITZ_IMPALE, PowerIndex.SKILL_2, 0);
        }

        if (isHoldingSneak()) {
            setSkillIcon(context, x, y, 3, StandIcons.MADE_IN_HEAVEN_BLUR_DASH, PowerIndex.GLOBAL_DASH, 0);
        } else {
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex. GLOBAL_DASH, 0);
        }

        if (isGuarding()) {
            setSkillIcon(context, x, y, 4, StandIcons.MADE_IN_HEAVEN_UNIVERSE_RESET, PowerIndex.SKILL_4, 0);
        } else {
            setSkillIcon(context, x, y, 4, StandIcons.MADE_IN_HEAVEN_UNIVERSE_RESET, PowerIndex.SKILL_4, 0);
        }
    }




    private boolean afterimageFollowing = false;


}


