package net.hydra.jojomod.entity.goals;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.AccessMeleeAttackGoal;
import net.hydra.jojomod.entity.D4CCloneEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersD4C;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.item.ItemStack;

public class D4CMeleeAttackGoal extends MeleeAttackGoal {

    private final D4CCloneEntity mob;

    public D4CMeleeAttackGoal(D4CCloneEntity mob, double speedModifier, boolean followingTargetEvenIfNotSeen) {
        super(mob, speedModifier, followingTargetEvenIfNotSeen);
        this.mob = mob;
    }

    @Override
    public boolean canUse() {
        if (!mob.canFocusOnFighting(mob.getTarget())) {
            return false;
        }

        return super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        if (!mob.canFocusOnFighting(mob.getTarget())) {
            return false;
        }

        return super.canContinueToUse();
    }
    @Override
    protected void checkAndPerformAttack(LivingEntity $$0, double $$1) {
        double $$2 = this.getAttackReachSqr($$0);
        if ($$1 <= $$2 && this.mob.swingCD <= 0) {
            this.resetAttackCooldown();
            this.mob.swing(InteractionHand.MAIN_HAND);
            if (this.mob.doHurtTarget($$0)){
                if (mob.getPlayer() != null && ((StandUser)mob.getPlayer()).roundabout$getStandPowers() instanceof
                        PowersD4C pd4){
                    if ($$1 > 5 || Math.random() < 0.1F) {
                        pd4.addEXP(1, $$0);
                    }
                }
            }
            this.mob.applyCooldown();
        }

    }
}