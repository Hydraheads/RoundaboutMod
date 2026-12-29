package net.hydra.jojomod.entity.goals;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.D4CCloneEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.FirearmItem;
import net.hydra.jojomod.item.TommyGunItem;
import net.hydra.jojomod.stand.powers.PowersD4C;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.CrossbowAttackMob;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.EnumSet;

import static net.hydra.jojomod.util.MainUtil.getLookAtEntityPitch;
import static net.hydra.jojomod.util.MainUtil.getLookAtEntityYaw;

public class D4CFirearmAttackGoal<T extends D4CCloneEntity & RangedAttackMob & CrossbowAttackMob> extends Goal {
    public static final UniformInt PATHFINDING_DELAY_RANGE = TimeUtil.rangeOfSeconds(1, 2);
    private final T mob;
    private CrossbowState crossbowState;
    private final double speedModifier;
    private final float attackRadiusSqr;
    private int seeTime;
    private int attackDelay;
    private int updatePathDelay;

    public D4CFirearmAttackGoal(T $$0, double $$1, float $$2) {
        this.crossbowState = CrossbowState.UNCHARGED;
        this.mob = $$0;
        this.speedModifier = $$1;
        this.attackRadiusSqr = $$2 * $$2;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    public boolean canUse() {
        if (mob.getTarget() == null || !mob.getTarget().isAlive()){
            return false;
        }
        if (!mob.canFocusOnFighting(mob.getTarget())) {
            return false;
        }
        return this.isValidTarget() && this.isHoldingFireArm();
    }

    private boolean isHoldingFireArm() {
        return this.mob.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof FirearmItem;
    }

    public boolean canContinueToUse() {
        if (mob.getTarget() == null || !mob.getTarget().isAlive()){
            return false;
        }
        if (!mob.canFocusOnFighting(mob.getTarget())) {
            return false;
        }
        return this.isValidTarget() && (this.canUse() || !this.mob.getNavigation().isDone()) && this.isHoldingFireArm();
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


            ItemStack $$6 = this.mob.getItemInHand(InteractionHand.MAIN_HAND);
            int ammoCount = FirearmItem.getAmmo2($$6);
            if (ammoCount <= 0 && !(this.mob.onBulletCooldown())) {
                return;
            }
            if (this.crossbowState == CrossbowState.UNCHARGED) {
                if (!$$4) {
                    ItemStack $$7 = this.mob.getItemInHand(InteractionHand.MAIN_HAND);
                    if ($$7.getItem() instanceof FirearmItem) {
                        this.mob.startUsingItem(InteractionHand.MAIN_HAND);
                        this.crossbowState = CrossbowState.CHARGING;
                    }
                }
            } else if (this.crossbowState == CrossbowState.CHARGING) {
                if (!this.mob.isUsingItem()) {
                    this.crossbowState = CrossbowState.UNCHARGED;
                }

                int $$5 = this.mob.getTicksUsingItem();
                double attackSpeed = 4.0;

                for (AttributeModifier modifier : $$6.getAttributeModifiers(EquipmentSlot.MAINHAND)
                        .get(Attributes.ATTACK_SPEED)) {
                    attackSpeed += modifier.getAmount();
                }
                int cooldown = (int) Math.ceil(20.0 / attackSpeed);
                if ($$5 >= cooldown) {
                    rotateMobHead($$0);
                    if ($$1 && ammoCount > 0){
                        if ($$6.getItem() instanceof FirearmItem fi){
                            if (this.mob.getPlayer() != null && ((StandUser)this.mob.getPlayer()).roundabout$getStandPowers() instanceof
                                    PowersD4C pd4){
                                float chance = 0.15F;
                                if (fi instanceof TommyGunItem){
                                    chance = 0.05F;
                                }
                                if (Math.random() < chance) {
                                    pd4.addEXP(1, $$0);
                                }
                            }
                            fi.fireBullet(this.mob.level(),this.mob,InteractionHand.MAIN_HAND, false);
                        }
                    } else {
                        if (!(this.mob.onBulletCooldown()) && !$$1) {
                            this.mob.releaseUsingItem();
                            this.attackDelay = 20 + this.mob.getRandom().nextInt(6);
                        }
                    }
                }

            }

        }
    }
    public void rotateMobHead(LivingEntity attackTarget) {
            float yrot = getLookAtEntityYaw(this.mob, attackTarget);
            this.mob.setXRot(getLookAtEntityPitch(this.mob, attackTarget));
            this.mob.setYRot(yrot);
            this.mob.setYHeadRot(yrot);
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
