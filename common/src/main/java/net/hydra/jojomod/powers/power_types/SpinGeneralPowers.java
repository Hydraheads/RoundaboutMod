package net.hydra.jojomod.powers.power_types;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.DNACreationEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.SpinData;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.powers.GeneralPowers;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowRegistry;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2i;

import java.util.List;

public class SpinGeneralPowers extends GeneralPowers {
    // move bytes
    private static final byte
            ITEM_THROW = 53;

    // setup stuff
    public SpinGeneralPowers(LivingEntity self) {
        super(self);
    }
    public SpinGeneralPowers() {
        super(null);
    }
    public GeneralPowers generatePowers(LivingEntity entity){
        return new SpinGeneralPowers(entity);
    }
    /**The text name of the power*/
    public Component getPowerName(){
        return Component.translatable("text.roundabout.powers.spin");
    }
    public Component getPowerTagName(){
        return Component.translatable("text.roundabout.powers.spin_select");
    }
    //The Power inventory icon coords
    public Vector2i getCoords(){
        return new Vector2i(78,222);
    }

    // start of move methods

    /**
     * Gets the input for the power based on the buttons pressed.
     * Note, this is client side only. DO NOT FORGET!!!!
     *
     * @param context What button combination was pressed.
     */
    @Override
    public void powerActivate(PowerContext context) {
        switch (context) {
            // general item throw
            case SKILL_2_NORMAL -> {
                tryItemThrow();
            }
            // dash
            case SKILL_3_NORMAL -> {
                dash();
            }
        }
    }

    // processes moves
    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == ITEM_THROW) {
            return executeItemThrow();
        }
        return super.setPowerOther(move, lastMove);
    }

    // item throw start

    private void tryItemThrow() {
        ((StandUser) this.getSelf()).roundabout$tryPower(ITEM_THROW, true);
        tryPowerPacket(ITEM_THROW);
    }

    // look at SpinThrowRegistry to add more stuff
    private boolean executeItemThrow() {
        if (this.self.level().isClientSide()) {
            return false;
        }
        ItemStack heldItem = this.self.getMainHandItem();
        if (!SpinThrowRegistry.isValid(heldItem)) {
            this.setPowerNone();
            return false;
        }

        Item thrownItem = heldItem.getItem();
        if (SpinThrowRegistry.spawnThrownItem(this.self, heldItem)) {
            this.self.swing(InteractionHand.MAIN_HAND, true);
            playSoundIfPossible(this.self.level(), this.getSelf(), ModSounds.SPIN_ITEM_THROW_EVENT, SoundSource.PLAYERS, 0.9F, 1F);

            if (this.self instanceof Player player) {
                SpinData spinData = ((IPlayerEntity) player).rdbt$getSpinData();
                if (spinData.recordThrownItem(thrownItem)) {
                    if (spinData.canLearnPaths()) {
                        playSoundIfPossible(this.self.level(), this.getSelf(), ModSounds.LEVELUP_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                    S2CPacketUtil.beamSpinData(player);
                }
            }

            if (!(this.self instanceof Player player && player.isCreative())) {
                heldItem.shrink(1);
            }
            this.setPowerNone();
            return true;
        }

        this.setPowerNone();
        return false;
    }

    // checks to see if the player is holding a valid item to throw
    private boolean canItemThrow() {
        return SpinThrowRegistry.isValid(this.self.getMainHandItem());
    }

    // item throw end

    // icons start

    @Override
    public void drawOtherGUIElements(Font font, GuiGraphics context, float delta, int mouseX, int mouseY, int i, int j, ResourceLocation rl){
        /*ItemStack disc = ((StandUser)self).roundabout$getStandDisc();
        if (disc != null && !disc.isEmpty()) {
            RenderSystem.enableBlend();
            context.renderItem(disc, i +82, j +40);
            if (isSurelyHovering(i +82, j +40,16,16,mouseX,mouseY)){
                context.renderTooltip(font,disc,mouseX,mouseY);
            }
        }*/
        // eventually, put the path selector here. for yuhamon this is used to display what stand you have atm
    }

    /*
     * Renders the icons for the stand's abilities on the GUI. Comments will specify
     * if icon is for courching, blocking, or normal.
     */
    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        // Ability 1 (Z)
        setSkillIcon(context, x, y, 1, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_1);
        // Ability 2 (X)
        setSkillIcon(context, x, y, 2, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_2);
        // Ability 3 (C)
        setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        // Ability 4 (V)
        setSkillIcon(context, x, y, 4, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_4);
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 80, 0, "ability.roundabout.spin_placeholder",
                "instruction.roundabout.passive", StandIcons.SPIN_PLACEHOLDER, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 99, 0, "ability.roundabout.spin_placeholder",
                "instruction.roundabout.passive", StandIcons.SPIN_PLACEHOLDER,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 118, 0, "ability.roundabout.spin_placeholder",
                "instruction.roundabout.passive", StandIcons.SPIN_PLACEHOLDER,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 80, 0, "ability.roundabout.spin_placeholder",
                "instruction.roundabout.use_item", StandIcons.SPIN_PLACEHOLDER,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 99, 0, "ability.roundabout.spin_placeholder",
                "instruction.roundabout.use_item", StandIcons.SPIN_PLACEHOLDER,2,level,bypass));
        return $$1;
    }

    // icons end
}
