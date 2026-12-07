package net.hydra.jojomod.entity.goals.badCompanyGoals;

import net.hydra.jojomod.entity.badCompanyTroops.BCTroop;
import net.hydra.jojomod.event.index.BadCompanyTactics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;

import javax.annotation.Nullable;
import java.util.EnumSet;

public class UserHurtTargetGoal extends TargetGoal {
    private final BCTroop troop;
    private LivingEntity ownerLastHurt;
    private int timestamp;

    public UserHurtTargetGoal(BCTroop $$0) {
        super($$0, true);
        this.troop = $$0;
        this.setFlags(EnumSet.of(Flag.TARGET));
    }

    public boolean canUse() {
        LivingEntity $$0 = this.troop.getUser();
        if ($$0 == null) {
            return false;
        } else {
            this.ownerLastHurt = $$0.getLastHurtMob();
            int $$1 = $$0.getLastHurtMobTimestamp();
            return $$1 != this.timestamp && this.canAttack(this.ownerLastHurt, TargetingConditions.DEFAULT) && this.troop.wantsToAttack(this.ownerLastHurt, $$0);
        }
    }

    @Override // so it stops from walking to their target destroying the formation
    protected boolean canAttack(@Nullable LivingEntity $$0, TargetingConditions $$1) {
        if ($$0 == null) {
            return false;
        } else if (!$$1.test(this.mob, $$0)) {
            return false;
        } else if (!this.mob.isWithinRestriction($$0.blockPosition())) {
            return false;
        }
        return true;
    }


    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse() && this.troop.wantsToAttack(this.ownerLastHurt, this.troop.getUser());
    }

    public void start() {
        this.mob.setTarget(this.ownerLastHurt);
        LivingEntity $$0 = this.troop.getUser();
        if ($$0 != null) {
            this.timestamp = $$0.getLastHurtMobTimestamp();
        }

        super.start();
    }
}
