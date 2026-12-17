package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.access.IEnderMan;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.pathfinding.TuskHoleEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersTusk;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;

import java.util.ArrayList;
import java.util.List;

public class TuskNailEntity extends AbstractArrow {

    /// trails
    private final List<Vec3> trailPoints = new ArrayList<>();
    private final List<Vec3> spiralPoints = new ArrayList<>();
    private static final int MAX_TRAIL_POINTS = 15;
    public List<Vec3> getTrailPoints() {
        return this.trailPoints;
    }
    public List<Vec3> getSpiralPoints() {
        return this.spiralPoints;
    }

    @Override
    public void shootFromRotation(Entity $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = -Mth.sin($$2 * ((float)Math.PI / 180F)) * Mth.cos($$1 * ((float)Math.PI / 180F));
        float $$7 = -Mth.sin(($$1 + $$3) * ((float)Math.PI / 180F));
        float $$8 = Mth.cos($$2 * ((float)Math.PI / 180F)) * Mth.cos($$1 * ((float)Math.PI / 180F));
        this.shoot($$6, $$7, $$8, $$4, $$5);
    }


    private int life = 0;
    public TuskNailEntity(EntityType<? extends TuskNailEntity> $$0, Level $$1) {
        super($$0, $$1);
    }

    public TuskNailEntity(LivingEntity $$1, Level $$2, byte act) {
        super(ModEntities.TUSK_NAIL, $$1.getX(), $$1.getEyeY() - 0.1F, $$1.getZ(), $$2);
        this.setOwner($$1);
        this.setAct(act);
    }

    public static final byte
        NONE = (byte) 0,
        GUARD_BREAK = (byte) 1,
        REDUCED = (byte) 2,
        GOLDEN = (byte) 3,
        WALL_BREAKER = (byte) 4,
        REFLECTED = (byte) 5,
        BARRAGE_SHOT = (byte) 6,
        HOLE_SHOT = (byte) 7;


    private static final EntityDataAccessor<Integer> ROUNDABOUT$ACT = SynchedEntityData.defineId(TuskNailEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Byte> ROUNDABOUT$BONUS = SynchedEntityData.defineId(TuskNailEntity.class, EntityDataSerializers.BYTE);

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        if (!this.entityData.hasItem(ROUNDABOUT$ACT)) {
            this.entityData.define(ROUNDABOUT$ACT, 1);
            this.entityData.define(ROUNDABOUT$BONUS, NONE);
        }
    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        if ($$0.contains("act")) {this.entityData.set(ROUNDABOUT$ACT,$$0.getInt("act"));}
        if ($$0.contains("rb_extra")) {this.entityData.set(ROUNDABOUT$BONUS,$$0.getByte("rb_extra"));}
        super.readAdditionalSaveData($$0);
    }
    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        if (this.getEntityData().hasItem(ROUNDABOUT$ACT)) {$$0.putInt("act",this.getEntityData().get(ROUNDABOUT$ACT));}
        if (this.getEntityData().hasItem(ROUNDABOUT$BONUS)) {$$0.putByte("rb_extra",this.getEntityData().get(ROUNDABOUT$BONUS));}
        super.addAdditionalSaveData($$0);
    }

    public int getAct() {return this.entityData.get(ROUNDABOUT$ACT);}
    public void setAct(int act) {this.entityData.set(ROUNDABOUT$ACT,Mth.clamp(act,1,4));}
    public byte getExtra() {return this.entityData.get(ROUNDABOUT$BONUS);}
    public void setExtra(byte i) {this.entityData.set(ROUNDABOUT$BONUS,i);}

    @Override
    public boolean isNoGravity() {
        return true;
    }

    public boolean isWeaker() {
        return this.getAct() == 1 && this.life > 7;
    }

    private boolean isWallPiercing() {
        return this.getAct() == 4 && this.getExtra() == BARRAGE_SHOT;
    }
    private boolean isDeathPunchHole() {
        return this.getAct() == 4 && this.getExtra() == HOLE_SHOT;
    }

    public void tick() {
        boolean b = isWallPiercing();
        this.noPhysics = b;
        super.tick();
        if (b) {this.noPhysics = false;}
        this.inGround = false;


        // for getting the trail
        if (this.level().isClientSide()) {
            if (!this.inGround && !this.isRemoved()) {
                Vec3 point = this.position().add(0, 0.3, 0);
                this.trailPoints.add(point);

                if (this.getAct() > 1) {
                    Vec3 dir = this.getDeltaMovement().normalize();
                    Vec3 reference = (Math.abs(dir.y) < 1) ? new Vec3(0, 1, 0) : new Vec3(1, 0, 0);
                    Vec3 tangent = dir.cross(reference).normalize();
                    Vec3 bitangent = dir.cross(tangent).normalize();
                    double mulX = Math.cos(((tickCount / 3F) * Math.PI)) * 0.35F;
                    double mulY = Math.sin(((tickCount / 3F) * Math.PI)) * 0.35F;
                    spiralPoints.add(point.add(tangent.scale(mulX)).add(bitangent.scale(mulY)));
                }

                if (this.trailPoints.size() > MAX_TRAIL_POINTS || (this.trailPoints.size() > MAX_TRAIL_POINTS/2 && this.isWeaker()) ) {
                    if (!trailPoints.isEmpty()) {
                        this.trailPoints.remove(0);
                    }
                    if (!spiralPoints.isEmpty()) {
                        this.spiralPoints.remove(0);
                    }
                }
            } else if (this.inGround) {
                this.trailPoints.clear();
                this.spiralPoints.clear();
            }
        }

        this.life += 1;
        if (this.life > 100 || (this.getAct() == 1 && life > 15) || this.getAct() == 4 && life > 60 ) {
            this.discard();
            onDiscard();
        }

        if (!this.level().isClientSide() && this.getOwner() != null && this.getOwner() instanceof LivingEntity LE && ((StandUser)LE).roundabout$getStandPowers() instanceof PowersTusk PT) {
            if (!isRemoved()) {

                Vec3 currentPos = this.position();
                Vec3 nextPos = currentPos.add(this.getDeltaMovement());
                AABB sweptBox = this.getBoundingBox()
                        .expandTowards(this.getDeltaMovement())
                        .inflate(this.getBbWidth() * 1 + 0.1); // Adjust as needed

                EntityHitResult entityHitResult = ProjectileUtil.getEntityHitResult(
                        this.level(), this, currentPos, nextPos, sweptBox,
                        this::canHitEntity
                );

                if (entityHitResult != null) {
                    this.onHitEntity(entityHitResult);
                }
            }
            if (isInWater() && (this.getAct() == 2 || this.getAct() == 3)) {
                TuskHoleEntity THE = this.createHole(null);
                if (THE != null) {
                    THE.vortexify();
                    onDiscard();
                    this.discard();
                }
            }
        }
    }

    public void onDiscard() {
        if (this.getExtra() == WALL_BREAKER) {
            if (this.getOwner() instanceof Player P && ((StandUser)this.getOwner()).roundabout$getStandPowers() instanceof PowersTusk PT) {
                PT.setPowerNone();
                if (!this.level().isClientSide()) {
                    S2CPacketUtil.sendActivePowerPacket(P, PowerIndex.NONE);
                }
            }
        }
    }

    @SuppressWarnings("deprecation")
    @Override
    protected void onHitBlock(BlockHitResult $$0) {
        if (!this.level().isClientSide() && !this.isRemoved()   ) {
            ((ServerLevel) this.level()).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, this.level().getBlockState($$0.getBlockPos())),
                    $$0.getLocation().x, $$0.getLocation().y, $$0.getLocation().z,
                    30, 0.2, 0.05, 0.2, 0.3);


            if (this.getAct() != 1) {
                if (!this.isInWater()) {
                    if (this.getExtra() != WALL_BREAKER) {
                        createHole($$0);
                    }
                    if (this.getExtra() == GOLDEN) {
                        radialExplosion(null);
                    }

                    if (this.getOwner() != null && ((StandUser)this.getOwner()).roundabout$getUniqueStandModeToggle() && this.getAct() != 4) {
                        BlockState blockState = this.level().getBlockState($$0.getBlockPos());
                        if  (MainUtil.isDestructible(this.level(),$$0.getBlockPos(),blockState)) {
                            this.level().destroyBlock($$0.getBlockPos(),false,this.getOwner());
                            blockBreakParticles(blockState.getBlock(),
                                    new Vec3($$0.getBlockPos().getX() + 0.5,
                                            $$0.getBlockPos().getY() + 0.5,
                                            $$0.getBlockPos().getZ() + 0.5));
                        }
                    }
                }

            }

            if (this.getExtra() == WALL_BREAKER) {
                if (this.getOwner() != null  && ((StandUser)this.getOwner()).roundabout$getStandPowers() instanceof PowersTusk PT) {
                    PT.startWallBreaker($$0);
                }
            }

            this.discard();
        }
    }

    private TuskHoleEntity createHole(BlockHitResult bhr) {return createHole(bhr, this.getPosition(0));}
    private TuskHoleEntity createHole(BlockHitResult bhr, Vec3 pos) {
        if (this.getOwner() instanceof LivingEntity LE && bhr != null) {
            TuskHoleEntity tuskHoleEntity = new TuskHoleEntity(this.level(), LE);
            tuskHoleEntity.setLifeSpan(this.getExtra() == GOLDEN ? 150 : 60);
            if(bhr != null) {
                Direction dir = bhr.getDirection();
                if (dir != Direction.DOWN && dir != Direction.UP) {
                    tuskHoleEntity.setClinging(dir);
                    pos = tuskHoleEntity.alignToDirection(pos, dir);
                }
            }
            if (this.isDeathPunchHole() && this.getOwner() instanceof LivingEntity le && ((StandUser)le).roundabout$getStandPowers() instanceof PowersTusk PT ) {
                tuskHoleEntity.setDeathPunch(true);
                PT.deathHole = tuskHoleEntity;
                PT.setActivePower(PowersTusk.DEATH_HOLE);
                PT.setAttackTimeDuring(0);
                if (PT.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendActivePowerPacket(P,PowersTusk.DEATH_HOLE);
                    S2CPacketUtil.sendIntPowerDataPacket(P,PowersTusk.DEATH_PUNCH,this.getId());
                }
                tuskHoleEntity.setLifeSpan(60);
            }
            tuskHoleEntity.setPos(pos);
            this.level().addFreshEntity(tuskHoleEntity);
            if (((StandUser)LE).roundabout$getStandPowers() instanceof PowersTusk PT) {
                PT.setLastHole(tuskHoleEntity);
            }
            return tuskHoleEntity;
        }
        return null;
    }

    @Override
    protected ItemStack getPickupItem() {return ItemStack.EMPTY;}

    public void blockBreakParticles(Block block, Vec3 pos) {
        if (!this.level().isClientSide()) {
            ((ServerLevel) this.level()).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK,
                            block.defaultBlockState()),
                    pos.x, pos.y, pos.z,
                    100, 0, 0, 0, 0.5);
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult $$0) {
        if (!this.level().isClientSide()) {

            if ($$0.getEntity() instanceof EnderMan em) {
                ((IEnderMan) em).roundabout$teleport();
                return;
            }
            Entity ent = $$0.getEntity();
            if (!(ent instanceof TuskNailEntity)) {
                if (this.getOwner() instanceof LivingEntity LE && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersTusk PT) {
                    if ( ((!MainUtil.isMobOrItsMounts(ent, getOwner())) || this.getExtra() == REFLECTED ) && !MainUtil.isCreativeOrInvincible(ent)) {

                        if (this.getExtra() == GOLDEN) {
                            radialExplosion(ent);
                        }

                        float str = PT.getNailDamage(this,ent,this.getAct());
                        if (ent.hurt(ModDamageTypes.of(ent.level(), ModDamageTypes.EXPLOSIVE_STAND, this.getOwner()), str)) {;
                            float knockbackStrength = this.getAct() == 1 ? 0.5F : 0.6F;
                            if (this.getExtra() == GOLDEN) {knockbackStrength *= 1.6F;}
                            if (this.isWeaker()) {knockbackStrength *= 0.5F;}
                            PowersTusk.takeDeterminedKnockbackWithY2(LE, ent, knockbackStrength);


                            if (this.getAct() == 2 || this.getAct() == 3) {
                                TuskHoleEntity.bleedTarget(ent);
                            } else if (this.getAct() == 4 && getExtra() != WALL_BREAKER) {
                                MainUtil.takeUnresistableKnockbackWithY(ent,0.05F,0,-1,0);
                                if (ent instanceof Mob && !MainUtil.isBossMob(ent) && !MainUtil.getReducedDamage(ent)) {
                                    ((StandUser)ent).roundabout$setDazed((byte) 20);
                                    MainUtil.takeUnresistableKnockbackWithY(ent,0,0,1,0);
                                }
                            }

                            if (ent instanceof LivingEntity LIVE) {
                                if (this.getAct() == 2) {
                                    LIVE.addEffect(new MobEffectInstance(ModEffects.UNBALANCED, 140));
                                } else if (this.getAct() == 1) {
                                    if (MainUtil.getMobBleed(LIVE)) {
                                        MainUtil.makeBleed(LIVE,0,10,this.getOwner());
                                    }
                                }
                                LE.setLastHurtMob(LIVE);
                                if (Math.random() > 0.5F) {
                                    PT.addEXP(this.getAct() == 1 ? 1 : 2);
                                }
                            }
                        } else if (ent instanceof LivingEntity LIVE) {

                            if (LIVE.isBlocking() && this.getExtra() == GUARD_BREAK) {
                                MainUtil.knockShieldPlusStand(LIVE,60);
                                for(TuskNailEntity tuskNailEntity : this.level().getEntitiesOfClass(TuskNailEntity.class,this.getBoundingBox().inflate(2))) {
                                    tuskNailEntity.setExtra(REDUCED);
                                }
                            }
                        }

                        if (this.isDeathPunchHole()) {
                            PT.punchOfDeath(this,$$0.getEntity());
                        } else if (this.isWallPiercing()) {
                            PT.barrage(this,$$0.getEntity());
                        }

                    }
                }
                onDiscard();
                this.discard();
            }
        }
    }

    @Override
    protected float getWaterInertia() {
        return 0.99F;
    }

    private void radialExplosion(Entity target) {
        if (!this.level().isClientSide() && this.getOwner() instanceof LivingEntity user){
            ((ServerLevel) this.level()).sendParticles(ModParticles.SMALL_EXPLOSION,
                    this.getX(), this.getY() + this.getBbHeight(), this.getZ(),
                    0, 0, 0, 0, 0.7);

            if (((StandUser) user).roundabout$getStandPowers() instanceof PowersTusk PT) {
                float radius = 1.5F;
                List<Entity> entityList = DamageHandler.genHitbox(user, this.getX(), this.getY(),
                        this.getZ(), 1.5F, 1.5F, 1.5F);
                if (target != null) {
                    entityList.remove(target);
                }
                if (!entityList.isEmpty()){
                    for (Entity value : entityList) {
                        if (value.isPickable() && value.isAttackable()){
                            blastEntity(value, PT);
                        }
                    }
                }
            }
        }
    }
    private void blastEntity(Entity target, PowersTusk PT) {
        if (target !=null && this.getOwner() instanceof LivingEntity user && !MainUtil.isMobOrItsMounts(target,this.getOwner())) {
            target.hurt(ModDamageTypes.of(this.level(),ModDamageTypes.STAND),PT.getRadialDamage(target,this));
            float degrees = MainUtil.getLookAtEntityYaw(this, target);
            MainUtil.takeKnockbackWithY(target, 0.3F,
                    Mth.sin(degrees * ((float) Math.PI / 180)),
                    Mth.sin(-17 * ((float) Math.PI / 180)),
                    -Mth.cos(degrees * ((float) Math.PI / 180)));
        }
    }
}
