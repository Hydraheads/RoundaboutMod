package net.hydra.jojomod.entity.goals;

import net.hydra.jojomod.entity.D4CCloneEntity;
import net.hydra.jojomod.entity.zombie_minion.BaseMinion;
import net.hydra.jojomod.event.index.FateTypes;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.index.Tactics;
import net.hydra.jojomod.stand.powers.PowersD4C;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class D4CMinionFollowCommanderGoal extends Goal {
    public static final int TELEPORT_WHEN_DISTANCE_IS = 12;
//    private static final int MIN_HORIZONTAL_DISTANCE_FROM_PLAYER_WHEN_TELEPORTING = 2;
    private static final int MAX_HORIZONTAL_DISTANCE_FROM_PLAYER_WHEN_TELEPORTING = 3;
    private static final int MAX_VERTICAL_DISTANCE_FROM_PLAYER_WHEN_TELEPORTING = 1;
    private final D4CCloneEntity minion;
    private LivingEntity owner;
    private final LevelReader level;
    private final double speedModifier;
    private final PathNavigation navigation;
    private int timeToRecalcPath;
    private final float stopDistance;
    private final float startDistance;
    private float oldWaterCost;
    private final boolean canFly;

    public D4CMinionFollowCommanderGoal(D4CCloneEntity $$0, double $$1, float $$2, float $$3, boolean $$4) {
        this.minion = $$0;
        this.level = $$0.level();
        this.speedModifier = $$1;
        this.navigation = $$0.getNavigation();
        this.startDistance = $$2;
        this.stopDistance = $$3;
        this.canFly = $$4;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        if (!($$0.getNavigation() instanceof GroundPathNavigation) && !($$0.getNavigation() instanceof FlyingPathNavigation)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
        }
    }

    @Override
    public boolean canUse() {
        LivingEntity $$0 = this.minion.getPlayer();
        if ($$0 == null) {
            minion.storedTask = PowersD4C.WANDER;
            return false;
        } else if ($$0.isSpectator()) {
            minion.storedTask = PowersD4C.WANDER;
            return false;
        } else if (this.unableToMove()) {
            return false;
        } else if (this.minion.distanceToSqr($$0) < (double)(this.startDistance * this.startDistance)) {
            return false;
        } else {
            this.owner = $$0;
            if (this.minion.storedTask == PowersD4C.FOLLOW){
                return true;
            }
            return false;
        }
    }

    @Override
    public boolean canContinueToUse() {
        if (this.navigation.isDone()) {
            return false;
        } else {

            return this.unableToMove() ? false : !(this.minion.distanceToSqr(this.owner) <= (double)(this.stopDistance * this.stopDistance));
        }
    }

    private boolean unableToMove() {
        return this.minion.isPassenger() || this.minion.isLeashed();
    }

    @Override
    public void start() {
        this.navigation.stop();
        this.timeToRecalcPath = 0;
        this.oldWaterCost = this.minion.getPathfindingMalus(BlockPathTypes.WATER);
        this.minion.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
    }

    @Override
    public void stop() {
        this.owner = null;
        this.navigation.stop();
        this.minion.setPathfindingMalus(BlockPathTypes.WATER, this.oldWaterCost);
    }

    @Override
    public void tick() {
        if (PowerTypes.isInADifferentExistence(this.minion,owner)){
            minion.storedTask = PowersD4C.WANDER;
            return;
        }
        if (--this.timeToRecalcPath <= 0) {
            this.timeToRecalcPath = this.adjustedTickDelay(10);
            if (minion.getTarget() == null && (this.minion.distanceToSqr(this.owner) >= (double)144.0F &&
                    (!(isDay(this.owner.level()))))) {
                this.teleportToOwner();
            } else {
                this.navigation.moveTo(this.owner, this.speedModifier);
            }
        }
    }

    public boolean isDay(Level lv){
        if (!FateTypes.takesSunlightDamage(minion)){
            return false;
        }

        boolean checksOut = false;
        long timeOfDay = lv.getDayTime() % 24000L;
        boolean isDay = timeOfDay < 12555L || timeOfDay > 23200; // 0–12000 = day, 12000–24000 = night

        if (MainUtil.isSunDamageWorld(this.owner.level().dimension().location().getPath()) &&
                isDay) {
            Vec3 yes = this.owner.getEyePosition();
            int range = 3;
            for (var i = -range; i <= range; i++) {
                for (var j = -range; j <= range; j++) {
                    if (!(i == 0 || j == 0)) {
                        if (this.owner.level().canSeeSky(BlockPos.containing(yes.add(i,0,j)))){
                            checksOut = true;
                        }
                    }
                }
            }
            if (FateTypes.isInSunlight(this.owner)){
                checksOut = true;
            }
        }

        return checksOut;
    }

    private void teleportToOwner() {
        BlockPos $$0 = this.owner.blockPosition();

        for (int $$1 = 0; $$1 < 10; $$1++) {
            int $$2 = this.randomIntInclusive(-3, 3);
            int $$3 = this.randomIntInclusive(-1, 1);
            int $$4 = this.randomIntInclusive(-3, 3);
            boolean $$5 = this.maybeTeleportTo($$0.getX() + $$2, $$0.getY() + $$3, $$0.getZ() + $$4);
            if ($$5) {
                return;
            }
        }
    }

    private boolean maybeTeleportTo(int $$0, int $$1, int $$2) {
        if (Math.abs((double)$$0 - this.owner.getX()) < 2.0 && Math.abs((double)$$2 - this.owner.getZ()) < 2.0) {
            return false;
        } else if (!this.canTeleportTo(new BlockPos($$0, $$1, $$2))) {
            return false;
        } else {
            this.minion.moveTo((double)$$0 + 0.5, (double)$$1, (double)$$2 + 0.5, this.minion.getYRot(), this.minion.getXRot());
            this.navigation.stop();
            return true;
        }
    }

    private boolean canTeleportTo(BlockPos $$0) {
        BlockPathTypes $$1 = WalkNodeEvaluator.getBlockPathTypeStatic(this.level, $$0.mutable());
        if ($$1 != BlockPathTypes.WALKABLE) {
            return false;
        } else {
            BlockState $$2 = this.level.getBlockState($$0.below());
            if (!this.canFly && $$2.getBlock() instanceof LeavesBlock) {
                return false;
            } else {
                BlockPos $$3 = $$0.subtract(this.minion.blockPosition());
                return this.level.noCollision(this.minion, this.minion.getBoundingBox().move($$3));
            }
        }
    }

    private int randomIntInclusive(int $$0, int $$1) {
        return this.minion.getRandom().nextInt($$1 - $$0 + 1) + $$0;
    }
}
