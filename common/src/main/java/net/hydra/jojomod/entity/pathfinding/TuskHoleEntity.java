package net.hydra.jojomod.entity.pathfinding;

import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersTusk;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;


public class TuskHoleEntity extends GroundPathfindingStandAttackEntity {
    public TuskHoleEntity(EntityType<? extends GroundPathfindingStandAttackEntity> $$0, Level $$1) {
        super($$0, $$1);
    }


    private int timeInHole = 0;
    public int getTimeInHole() {
        return timeInHole;
    }
    public void resetTime() {timeInHole = 0;}
    private static final EntityDataAccessor<Boolean> VORTEX = SynchedEntityData.defineId(TuskHoleEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Direction> CLINGING = SynchedEntityData.defineId(TuskHoleEntity.class, EntityDataSerializers.DIRECTION);
    private static final EntityDataAccessor<Boolean> DEATH_PUNCH = SynchedEntityData.defineId(TuskHoleEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<BlockPos> BLOCK_POS = SynchedEntityData.defineId(TuskHoleEntity.class, EntityDataSerializers.BLOCK_POS);

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        if (!this.entityData.hasItem(VORTEX)) {
            this.entityData.define(VORTEX, false);
            this.entityData.define(DEATH_PUNCH, false);
            this.entityData.define(CLINGING, Direction.DOWN);
            this.entityData.define(BLOCK_POS, BlockPos.ZERO);
        }
    }

    public boolean isVortex() {return entityData.get(VORTEX);}

    public BlockPos getTargetPos() {return entityData.get(BLOCK_POS);}
    public void setTargetPos(BlockPos bp) {entityData.set(BLOCK_POS,bp);}


    public boolean isClinging() {return entityData.get(CLINGING) != Direction.DOWN;}
    public Direction getClingDirection() {return entityData.get(CLINGING);}
    public void setClinging(Direction d) {entityData.set(CLINGING,d);}

    public boolean isDeathPunch() {return entityData.get(DEATH_PUNCH);}
    public void setDeathPunch(Boolean b) {entityData.set(DEATH_PUNCH,b);}


    private LivingEntity nearest;
    public TuskHoleEntity(Level $$1, LivingEntity user) {
        super(ModEntities.TUSK_HOLE, $$1);
        this.setUser(user);
        this.setMaxUpStep(1);
    }


    @Override
    protected float getStandingEyeHeight(Pose $$0, EntityDimensions $$1) {
        return 0.6F;
    }

    @Override
    protected void addBehaviourGoals() {
        this.goalSelector.addGoal(1,new TuskBlockTargetGoal(this));
        this.goalSelector.addGoal(2,new TuskDeathPunchGoal(this,0.85F,false));
        this.goalSelector.addGoal(3,new TuskHoleAttackGoal(this,1.0F,false));
    }


    @Override
    public boolean doHurtTarget(Entity target) {
        LivingEntity user = this.getUser();
        if (user != null && ((StandUser)this.getUser()).roundabout$getStandPowers() instanceof PowersTusk PT) {

            if (target.hurt(ModDamageTypes.of(this.level(),ModDamageTypes.PENETRATING_STAND,this,this.getUser()),PT.getHoleDamage(target) ) ){
                this.level().playSound(null,this.blockPosition(),ModSounds.TUSK_HOLE_IMPACT_EVENT,SoundSource.PLAYERS,1F,0.9F+((float) Math.random()*0.2F));
                bleedTarget(target);

                PT.addEXP(1);
                
                if (!target.isAlive()) {
                    LivingEntity nearest = MainUtil.findClosestEntity(this.level(),target.getPosition(0),10,livingEntity -> (
                            livingEntity.isAlive() && !livingEntity.equals(this.getUser()) && !livingEntity.equals(target) && livingEntity.isAttackable()) && !(livingEntity instanceof Player P && P.isCreative())
                    );
                    if (nearest != null) {
                        Vec3 dir = nearest.getPosition(0).subtract(target.getPosition(0)).normalize();
                        MainUtil.takeLiteralUnresistableKnockbackWithY(target,dir.x*0.9,dir.y*1,dir.z*0.9);
                        this.setDeltaMovement(target.getDeltaMovement());
                        this.nearest = nearest;
                        return true;
                    }
                }
            }

        }
        this.discard();
        return false;
    }

    public static void bleedTarget(Entity target) {
        if (target instanceof LivingEntity LE) {
            if (MainUtil.getMobBleed(LE)) {
                MainUtil.makeBleed(LE,1,60,null);
            }
        }
    }

    @Override
    public void onEnd() {
        if (this.isVortex()) {
            Vec3 pos = this.getPosition(0);
            List<Entity> targets = MainUtil.genHitbox(this.level(), pos.x, pos.y, pos.z, 1, 1, 1);
            targets.removeIf(entity -> !entity.isAttackable() || entity.isInvulnerable() || entity.equals(this.getUser()));

            for (Entity target : targets) {
                if (target.hurt(ModDamageTypes.of(this.level(), ModDamageTypes.STAND), 2)) {
                    if (target instanceof LivingEntity LE) {
                        LE.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 2, 20));
                        MainUtil.makeBleed(LE,0,20,getUser());
                    }
                }
            }
        } else if (this.isDeathPunch() && !this.level().isClientSide()) {
            if (this.getUser() != null && ((StandUser)this.getUser()).roundabout$getStandPowers() instanceof PowersTusk PT) {
                if (PowerTypes.isUsingStand(this.getUser())) {
                    if (PT.getStandEntity(this.getUser()) == null) {
                        PT.setPowerNone();
                        if (PT.getSelf() instanceof Player P) {
                            S2CPacketUtil.sendActivePowerPacket(P, PowerIndex.NONE);
                        }
                        ((StandUser)this.getUser()).roundabout$summonStand(this.level(),true,false);
                    }
                }
            }
        }
    }

    @Override
    public void setTarget(@Nullable LivingEntity $$0) {
        if (this.getTarget() == null && $$0 != null) {
            this.level().playSound(null,this.blockPosition(), ModSounds.TUSK_HOLE_MOVE_EVENT, SoundSource.PLAYERS,1F,1F);
            soundDelay = 0;
        }
        super.setTarget($$0);
        if ($$0 != null && this.getUser() != null && ((StandUser)this.getUser()).roundabout$getStandPowers() instanceof PowersTusk PT && PT.getAct() == 2) {
            if (isClinging()) {
                this.setClinging(Direction.DOWN);
            }
        }
    }

    private int soundDelay = 0;

    @Override
    public void tick() {
        boolean client = this.level().isClientSide();
        LivingEntity user = this.getUser();
        super.tick();

        if (this.onClimbable() && !isPiloted()) {
            this.setDeltaMovement(0,this.getDeltaMovement().y(),0);
        }

        if (this.level().isClientSide()) {
            if (isPiloted()) {
                this.timeInHole += 1;
            } else {
                this.timeInHole = 0;
            }
        }

        if (!level().isClientSide()) {
            if (this.isClinging()) {
                BlockPos wall = this.blockPosition().relative(this.getClingDirection().getOpposite());
                if (this.level().getBlockState(wall).isAir()) {
                    this.setClinging(Direction.DOWN);
                }
                if (!this.isPiloted()) {
                    this.setDeltaMovement(Vec3.ZERO);
                    ((IGravityEntity) this).roundabout$setGravityDirection(getClingDirection().getOpposite());
                } else {
                    ((IGravityEntity) this).roundabout$setGravityDirection(Direction.DOWN);
                }
            } else {
                ((IGravityEntity) this).roundabout$setGravityDirection(Direction.DOWN);
            }

            if (isPiloted()) {
                boolean changed = false;
                for (Direction direction : Direction.values()) {

                    if (direction != Direction.DOWN && direction != Direction.UP) {
                        BlockPos delta = this.blockPosition().relative(direction);
                        if (!this.level().getBlockState(delta).isAir()) {
                            if (alignToDirection(direction.getOpposite()).distanceTo(this.getPosition(0)) < 0.2) {
                                this.setClinging(direction.getOpposite());
                                changed = true;
                                break;
                            }
                        }
                    }
                }
                if (!changed) {
                    this.setClinging(Direction.DOWN);
                }
            }
        }

        if (this.getUser() != null) { // doubles lifespan during act 3
            if (((StandUser)this.getUser()).roundabout$getStandPowers() instanceof PowersTusk PT) {
                if (!this.level().isClientSide() && this.isDeathPunch()) {
                    if (PT.deathHole != this) {
                        this.discard();
                    }
                }
                if (PT.getAct() == 3 && !this.isVortex()) {
                    if (!this.level().isClientSide() && this.tickCount % 2 == 0) {
                        this.lifeSpan ++;
                    }
                } else if (PT.getAct() == 2 && !this.isVortex() && !this.level().isClientSide()) {
                    if (soundDelay == 0 && this.getTarget() != null) {
                        this.soundDelay = 22;
                        this.level().playSound(null,this.blockPosition(), ModSounds.TUSK_HOLE_MOVE_EVENT, SoundSource.PLAYERS,1.75F,1F);
                    } else if (soundDelay > 0) {
                        soundDelay--;
                    }
                }
            }
        }



        if (!client) {
            if (!isVortex()) {
                if (isInWater()) {
                    vortexify();
                }

                if (nearest != null) {
                    if (this.distanceTo(nearest) < 0.5) {
                        this.doHurtTarget(nearest);
                        nearest = null;
                    }
                }
            } else {
                Vec3 pos = this.getPosition(0);
                if (!this.level().getFluidState(this.blockPosition()).isEmpty()) {
                    Vec3 ceiling = new Vec3(pos.x, Math.floor(pos.y)+this.level().getFluidState(this.blockPosition()).getOwnHeight(), pos.z);


                    for (int i = 0; i < 5; i++) {
                        float duration = 10;
                        float t = this.tickCount % duration / duration * 5 + i * 0.3F;
                        float swirl = (float) Math.pow(t, 1) * 0.2F;
                        double sin = Math.sin(t) * swirl;
                        double cos = Math.cos(t) * swirl;
                        Vec3 A = ceiling.add(new Vec3(sin * swirl, 0, cos * swirl));
                        Vec3 B = ceiling.add(new Vec3(-sin * swirl, 0, -cos * swirl));

                        ((ServerLevel) this.level()).sendParticles(new DustParticleOptions(new Vector3f(0F, 0F, 0F
                        ), 1f), A.x, A.y + 0.04, A.z, 0, 0, 0, 0, 0.1);
                        ((ServerLevel) this.level()).sendParticles(new DustParticleOptions(new Vector3f(0F, 0F, 0F
                        ), 1f), B.x, B.y + 0.04, B.z, 0, 0, 0, 0, 0.1);
                    }
                }


                if (this.tickCount % 2 == 0) {
                    float radius = 5F;
                    List<Entity> targets = MainUtil.genHitbox(this.level(),
                            pos.x, pos.y, pos.z,
                            radius, radius, radius);
                    targets.removeIf(target -> {
                        if (target instanceof Player P && P.getAbilities().flying) {return true;}
                        if (target instanceof TuskHoleEntity) {return true;}
                        if (target.equals(this) || target.equals(this.getUser())) {return true;}
                        if (target.distanceTo(this) > radius) {return true;}
                        if ( ((!target.isAttackable() || !target.isAlive()) || target instanceof ItemEntity)   && target instanceof StandEntity) {return true;}

                        if (target.isInWater()) {
                            Vec3 start = pos;
                            Vec3 end = target.getPosition(0);
                            BlockHitResult blockHit = this.level().clip(new ClipContext(start, end,
                                    ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                            FluidState fluidState = this.level().getFluidState(blockHit.getBlockPos());
                            if (fluidState.is(Fluids.EMPTY)) {
                                return true;
                            }
                        } else {
                            return true;
                        }
                        return false;
                    });
                    for (Entity target : targets) {
                        Vec3 dir = target.getPosition(0).add(new Vec3(0,target.getEyeHeight()*0.5F,0)).subtract(pos);
                        float strength = (float) dir.length();
                        dir = dir.normalize();
                        MainUtil.takeKnockbackWithY(target, (strength / radius), dir.x, dir.y, dir.z);
                    }
                }
            }
        } else {
            if (user != null && ((StandUser) user).roundabout$getStandPowers() instanceof PowersTusk) {
                Vec3 vec3 = this.getDeltaMovement();
                double x = this.getX() + vec3.x;
                double y = this.getY();
                double z = this.getZ() + vec3.z;

                BlockPos check = this.blockPosition();
                for (int i=0;i<3;i++) {
                    check.below();
                    if (this.level().getBlockState(check).isSolid()) {
                        break;
                    }
                }

                BlockState bs = this.level().getBlockState(this.blockPosition());
                y = y%1;
                if (!bs.isAir()) {
                    double height = bs.getBlock().getVisualShape(bs,this.level(),this.blockPosition(), CollisionContext.of(this)).max(Direction.Axis.Y);
                    y += height-y;
                }

                            /*    if (!this.onGround() && !isClinging()) {
                    d = Direction.UP;
                } */
                Direction d = this.getClingDirection();
             //   Roundabout.LOGGER.info("d: "+ d);
                int dir = switch (d) {
                    case DOWN -> 0;
                    case UP -> 1;
                    case WEST -> 2;
                    case EAST -> 3;
                    case SOUTH -> 4;
                    case NORTH -> 5;
                };
                MainUtil.sendParticlesIfPossible(this, this.level(), ModParticles.TUSK_HOLE, x, check.getY() + y + 0.04, z, dir, 0, 0);

            }
        }
    }

    public void vortexify() {
        lifeSpan = 20;
        this.entityData.set(VORTEX,true);
    }

    @Override
    protected void goDownInWater() {}
    @Override
    public boolean isPushedByFluid() {
        return false;
    }
    @Override
    protected boolean isAffectedByFluids() {return false;}
    @Override
    public boolean isNoGravity() {return this.isVortex();}
    @Override
    public boolean isControlledByLocalInstance() {
        LivingEntity user = this.getUser();
        if (user != null) {
            Entity ent = ((StandUser)user).roundabout$getStandPowers().getPilotingStand();
            if (ent != null && ent.is(this)) {
                return (user instanceof Player $$0 && $$0.isLocalPlayer());
            }
        }
        return super.isControlledByLocalInstance();
    }

    @Override
    public void travel(Vec3 vec3) {
        super.travel(vec3);
        if (this.isControlledByLocalInstance()) {
            if (this.getUser() instanceof Player && this.level().isClientSide()) {
                C2SPacketUtil.updatePilot(this);
            }
        }
    }

    private boolean isPiloted() {
        if (this.getUser() instanceof Player P) {
            StandUser SU = (StandUser) this.getUser();
            if (SU.roundabout$getStandPowers() instanceof PowersTusk PT && PT.isPiloting() && PT.getPilotingStand().equals(this)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canPickUpLoot() {
        if (isPiloted() && this.getUser() instanceof Player P) {
            return P.getInventory().getFreeSlot() != -1;
        }
        return false;
    }

    @Override
    public boolean wantsToPickUp(ItemStack $$0) {
        return true;
    }

    @Override
    protected void pickUpItem(ItemEntity $$0) {
       if (isPiloted() && this.getUser() instanceof Player P) {
           P.getInventory().add($$0.getItem());
       }
    }

    protected PathNavigation createNavigation(Level level) {
        return new WallClimberNavigation(this, level);
    }

    @Override
    public boolean onClimbable() {
        return this.horizontalCollision && (isPiloted() || (this.getTarget() != null && this.getTarget().getY() >= this.getY()) );
    }

    public Vec3 alignToDirection(Direction dir) {return alignToDirection(this.getPosition(0),dir);}
    public Vec3 alignToDirection(Vec3 pos, Direction dir) {
        boolean negative = !dir.getAxisDirection().equals(Direction.AxisDirection.POSITIVE);
        double offset = 0.1;
        pos = switch (dir.getAxis()) {
            case X -> new Vec3(negative ? Math.ceil(pos.x)-offset : Math.floor(pos.x)+offset,  pos.y,pos.z);
            case Y -> new Vec3(pos.x,negative ? Math.ceil(pos.y)-offset : Math.floor(pos.y)+offset,pos.z);
            case Z -> new Vec3(pos.x,pos.y,negative ? Math.ceil(pos.z)-offset : Math.floor(pos.z)+offset);
        };
        return pos;
    }
}

class TuskHoleAttackGoal extends MeleeAttackGoal {
    public TuskHoleAttackGoal(PathfinderMob $$0, double $$1, boolean $$2) {super($$0, $$1, $$2);}

    private boolean isAct3() {
        if (this.mob instanceof GroundPathfindingStandAttackEntity GPSA) {
            if (GPSA.getUser() != null) {
                StandUser standUser = (StandUser) GPSA.getUser();
                if (standUser.roundabout$getStandPowers() instanceof PowersTusk PT) {
                    if (PT.getAct() == 3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    protected void checkAndPerformAttack(LivingEntity $$0, double $$1) {
        double $$2 = 1.5F;
        if ($$1 <= $$2) {
            this.mob.doHurtTarget($$0);
        }


    }

    @Override
    public boolean canUse() {
        if (isAct3()) {return false;}
        return super.canUse();
    }
    @Override
    public boolean canContinueToUse() {
        if (isAct3()) {return false;}
        return super.canContinueToUse();
    }
}

class TuskDeathPunchGoal extends MeleeAttackGoal {
    public TuskDeathPunchGoal(PathfinderMob $$0, double $$1, boolean $$2) {super($$0, $$1, $$2);}

    private boolean isAct3() {
        if (this.mob instanceof GroundPathfindingStandAttackEntity GPSA) {
            if (GPSA.getUser() != null) {
                StandUser standUser = (StandUser) GPSA.getUser();
                if (standUser.roundabout$getStandPowers() instanceof PowersTusk PT) {
                    if (PT.getAct() == 3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    protected void checkAndPerformAttack(LivingEntity $$0, double $$1) {
        double $$2 = 3;
        if ($$1 <= $$2) {
            if (this.mob instanceof TuskHoleEntity THE && THE.getUser() != null && ((StandUser)THE.getUser()).roundabout$getStandPowers() instanceof PowersTusk PT) {
                PT.punchOfDeath(THE,$$0);
                this.mob.discard();
            }
        }


    }

    @Override
    public boolean canUse() {
        if (isAct3() || !(this.mob instanceof TuskHoleEntity THE && THE.isDeathPunch()) ) {return false;}
        return super.canUse();
    }
    @Override
    public boolean canContinueToUse() {
        if (isAct3() || !(this.mob instanceof TuskHoleEntity THE && THE.isDeathPunch()) ) {return false;}
        return super.canContinueToUse();
    }
}

class TuskBlockTargetGoal extends Goal {
    private TuskHoleEntity mob;
    public TuskBlockTargetGoal(TuskHoleEntity $$0) {
        mob = $$0;
    }

    @Override
    public boolean canUse() {
        return mob.getTargetPos() != null;
    }

    @Override
    public void tick() {
        super.tick();
        BlockPos targetPos = mob.getTargetPos();
        LivingEntity user = mob.getUser();
        if (targetPos != null) {
            BlockState state = mob.level().getBlockState(targetPos);
            if (targetPos.getCenter().distanceTo(mob.position()) <= 1.1F) {
                if (
                        MainUtil.canBreakOnClaim(user,targetPos)
                        && MainUtil.canMineWithAnyInventoryTool(user,mob.level().getBlockState(targetPos))
                        && MainUtil.isDestructible2(user.level(),targetPos,state)) {

                    mob.level().destroyBlock(targetPos,true,mob);
                    mob.discard();
                }
            }
        }
    }
}