package net.hydra.jojomod.entity.goals;

import net.hydra.jojomod.access.AccessMeleeAttackGoal;
import net.hydra.jojomod.entity.D4CCloneEntity;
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
    protected void resetAttackCooldown() {
        ItemStack weapon = mob.getMainHandItem();

        double attackSpeed = 4.0;

        for (AttributeModifier modifier : weapon.getAttributeModifiers(EquipmentSlot.MAINHAND)
                .get(Attributes.ATTACK_SPEED)) {
            attackSpeed += modifier.getAmount();
        }

        int cooldown = (int) Math.ceil(20.0 / attackSpeed);

        ((AccessMeleeAttackGoal)this).rdbt$setTicksUntilNextAttack(15+this.adjustedTickDelay(cooldown));
    }

}