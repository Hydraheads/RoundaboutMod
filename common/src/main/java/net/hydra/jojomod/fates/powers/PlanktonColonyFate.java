package net.hydra.jojomod.fates.powers;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.ShapeShifts;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.fates.FatePowers;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Position;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class PlanktonColonyFate extends FatePowers {

    public static final byte PLANKTON_FORM = 50;

    public PlanktonColonyFate() {
        super();
    }
    public PlanktonColonyFate(LivingEntity self) {
        super(self);
        IPlayerEntity iPlayer = ((IPlayerEntity) self);
        iPlayer.roundabout$setShapeShift(ShapeShifts.PLANKTON_COLONY.id);
    }

    public FatePowers generateFatePowers(LivingEntity entity){
        return new PlanktonColonyFate(entity);
    }

    @Override
    public Component getFateName() {
        return Component.translatable("text.roundabout.fate.plankton_colony");
    }

    @Override
    public float getDamageReduction(DamageSource source, float amt) {
        if (source.is(DamageTypes.FIREBALL) || source.is(DamageTypes.HOT_FLOOR) || source.is(DamageTypes.ON_FIRE) || source.is(DamageTypes.IN_FIRE)){
            return (-0.50F);
        }
        if (source.is(DamageTypes.LAVA) || source.is(DamageTypes.LIGHTNING_BOLT)){
            return (-5F);
        }
        return super.getDamageReduction(source, amt);
    }

    /** Fate and Powers abilities start */
    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_1_NORMAL -> {
                // extraSlotsMenu();
            }
            case SKILL_1_CROUCH -> {

            }
            case SKILL_2_NORMAL,SKILL_2_CROUCH -> {

            }
            case SKILL_3_NORMAL,SKILL_3_CROUCH -> {
                dash();
            }
            case SKILL_4_NORMAL,SKILL_4_CROUCH -> {
                switchModelClient();
            }
        }
    }

    public void switchModelClient() {
        tryPowerPacket(PLANKTON_FORM);
    }

    public void switchModelServer() {
        if(!self.level().isClientSide()) {
            setActivePower(PowerIndex.NONE);
            if (self instanceof Player player) {
                if(!onCooldown(PowerIndex.FATE_4)) {
                    IPlayerEntity iPlayer = ((IPlayerEntity) player);
                    boolean isPlanktonForm = iPlayer.roundabout$getShapeShift() == ShapeShifts.PLANKTON_COLONY.ordinal();
                    setCooldown(PowerIndex.FATE_4, 10);
                    Position playerAnchor = self.getEyePosition();
                    if(isPlanktonForm) {
                        sendParticlesIfPossible(self.level(), ModParticles.MENACING,
                                playerAnchor.x(), playerAnchor.y(), playerAnchor.z(),
                                4, 0.2, 0.2, 0.2, 0.01);
                        iPlayer.roundabout$setShapeShift(ShapeShifts.PLAYER.id);
                        ((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.plankton_form_off").withStyle(ChatFormatting.YELLOW), true);
                    } else if(!isPlanktonForm) {
                        sendParticlesIfPossible(self.level(), ModParticles.MENACING,
                                playerAnchor.x(), playerAnchor.y(), playerAnchor.z(),
                                4, 0.2, 0.2, 0.2, 0.01);
                        iPlayer.roundabout$setShapeShift(ShapeShifts.PLANKTON_COLONY.id);
                        ((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.plankton_form_on").withStyle(ChatFormatting.YELLOW), true);
                    }
                }
            }
        }
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if(move == PLANKTON_FORM) {
            switchModelServer();
        }
        return super.setPowerOther(move, lastMove);
    }

    /** Fate and Powers abilities end */


}
