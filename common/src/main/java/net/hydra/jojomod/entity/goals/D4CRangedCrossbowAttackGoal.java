package net.hydra.jojomod.entity.goals;

import net.hydra.jojomod.entity.D4CCloneEntity;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.CrossbowAttackMob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.EnumSet;

public class D4CRangedCrossbowAttackGoal<T extends D4CCloneEntity & RangedAttackMob & CrossbowAttackMob> extends Goal {
    public static final UniformInt PATHFINDING_DELAY_RANGE = TimeUtil.rangeOfSeconds(1, 2);
    private final T mob;
    private CrossbowState crossbowState;
    private final double speedModifier;
    private final float attackRadiusSqr;
    private int seeTime;
    private int attackDelay;
    private int updatePathDelay;

    public D4CRangedCrossbowAttackGoal(T $$0, double $$1, float $$2) {
        this.crossbowState = CrossbowState.UNCHARGED;
        this.mob = $$0;
        this.speedModifier = $$1;
        this.attackRadiusSqr = $$2 * $$2;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    public boolean canUse() {
        if (this.mob.getTarget() == null || !this.mob.getTarget().isAlive()){
            return false;
        }
        if (!mob.canFocusOnFighting(mob.getTarget())) {
            return false;
        }
        return this.isValidTarget() && this.isHoldingCrossbow();
    }

    private boolean isHoldingCrossbow() {
        return this.mob.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof CrossbowItem;
    }

    public boolean canContinueToUse() {
        if (mob.getTarget() == null || !mob.getTarget().isAlive()){
            return false;
        }
        if (!mob.canFocusOnFighting(mob.getTarget())) {
            return false;
        }
        return this.isValidTarget() && (this.canUse() || !this.mob.getNavigation().isDone()) && this.isHoldingCrossbow();
    }

    private boolean isValidTarget() {
        return this.mob.getTarget() != null && this.mob.getTarget().isAlive();
    }

    public void stop() {
        super.stop();
        this.mob.setAggressive(false);
        this.mob.setTarget((LivingEntity)null);
        this.seeTime = 0;
        if (this.mob.isUsingItem()) {
            this.mob.stopUsingItem();
            ((CrossbowAttackMob)this.mob).setChargingCrossbow(false);
            CrossbowItem.setCharged(this.mob.getUseItem(), false);
        }

    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        LivingEntity $$0 = this.mob.getTarget();
        if ($$0 != null && $$0.isAlive()) {
            boolean $$1 = this.mob.getSensing().hasLineOfSight($$0);
            boolean $$2 = this.seeTime > 0;
            if ($$1 != $$2) {
                this.seeTime = 0;
            }

            if ($$1) {
                ++this.seeTime;
            } else {
                --this.seeTime;
            }

            double $$3 = this.mob.distanceToSqr($$0);
            boolean $$4 = ($$3 > (double)this.attackRadiusSqr || this.seeTime < 5) && this.attackDelay == 0;
            if ($$4) {
                --this.updatePathDelay;
                if (this.updatePathDelay <= 0) {
                    this.mob.getNavigation().moveTo($$0, this.canRun() ? this.speedModifier : this.speedModifier * (double)0.5F);
                    this.updatePathDelay = PATHFINDING_DELAY_RANGE.sample(this.mob.getRandom());
                }
            } else {
                this.updatePathDelay = 0;
                this.mob.getNavigation().stop();
            }

            this.mob.getLookControl().setLookAt($$0, 30.0F, 30.0F);
            if (this.crossbowState == CrossbowState.UNCHARGED) {
                if (!$$4) {

                    ItemStack $$7 = this.mob.getItemInHand(InteractionHand.MAIN_HAND);
                    if ($$7.getItem() instanceof CrossbowItem) {
                        this.mob.startUsingItem(InteractionHand.MAIN_HAND);
                        this.crossbowState = CrossbowState.CHARGING;
                        ((CrossbowAttackMob)this.mob).setChargingCrossbow(true);
                    }
                }
            } else if (this.crossbowState == CrossbowState.CHARGING) {
                if (!this.mob.isUsingItem()) {
                    this.crossbowState = CrossbowState.UNCHARGED;
                }

                int $$5 = this.mob.getTicksUsingItem();
                ItemStack $$6 = this.mob.getUseItem();
                if ($$5 >= CrossbowItem.getChargeDuration($$6)) {
                    this.mob.releaseUsingItem();
                    this.crossbowState = CrossbowState.CHARGED;
                    this.attackDelay = 20 + this.mob.getRandom().nextInt(20);
                    ((CrossbowAttackMob)this.mob).setChargingCrossbow(false);
                }
            } else if (this.crossbowState == CrossbowState.CHARGED) {
                --this.attackDelay;
                if (this.attackDelay == 0) {
                    this.crossbowState = CrossbowState.READY_TO_ATTACK;
                }
            } else if (this.crossbowState == CrossbowState.READY_TO_ATTACK && $$1) {
                ((RangedAttackMob)this.mob).performRangedAttack($$0, 1.0F);
                ItemStack $$7 = this.mob.getItemInHand(InteractionHand.MAIN_HAND);
                if ($$7.getItem() instanceof CrossbowItem) {
                    CrossbowItem.setCharged($$7, false);
                    this.crossbowState = CrossbowState.UNCHARGED;
                }
            }

        }
    }

    private boolean canRun() {
        return this.crossbowState == CrossbowState.UNCHARGED;
    }

    static enum CrossbowState {
        UNCHARGED,
        CHARGING,
        CHARGED,
        READY_TO_ATTACK;
    }
}
