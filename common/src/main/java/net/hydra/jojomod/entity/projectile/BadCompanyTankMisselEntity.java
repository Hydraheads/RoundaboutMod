package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.access.IAbstractArrowAccess;
import net.hydra.jojomod.access.IEnderMan;
import net.hydra.jojomod.access.ITrailedEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.KingCrimsonCloneEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.badCompanyTroops.BCTroop;
import net.hydra.jojomod.entity.stand.RattEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersBadCompany;
import net.hydra.jojomod.stand.powers.PowersRatt;
import net.hydra.jojomod.stand.powers.presets.NewPunchingStand;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.TrailData;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Illusioner;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;

import java.util.ArrayList;
import java.util.List;

public class BadCompanyTankMisselEntity extends AbstractArrow  implements ITrailedEntity {

    private final TrailData trailData = new TrailData(10, 10);

    private Vec3 initialPos = null;
    private float maxDistance = 6.5f;
    private boolean isMiningBullet = false;
    public void setIsMiningBullet(boolean value) {
        isMiningBullet = value;
    }

    public void setInitialPos(Vec3 pos) { initialPos = pos; }
    public void setMaxDistance(float value) { maxDistance = value; }

    private static final EntityDataAccessor<Integer> ROUNDABOUT$SUPER_THROWN = SynchedEntityData.defineId(BadCompanyTankMisselEntity.class, EntityDataSerializers.INT);

     int getSuperthrowTicks() {
        if (this.getEntityData().hasItem(ROUNDABOUT$SUPER_THROWN)) {
            return this.getEntityData().get(ROUNDABOUT$SUPER_THROWN);
        }
        return 0;
    }

    public void setSuperthrowTicks(int i) {
        if (this.getEntityData().hasItem(ROUNDABOUT$SUPER_THROWN)) {
            this.getEntityData().set(ROUNDABOUT$SUPER_THROWN,i);
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        if (!this.getEntityData().hasItem(ROUNDABOUT$SUPER_THROWN)) {
            this.getEntityData().define(ROUNDABOUT$SUPER_THROWN, 0);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
        if ($$0.contains("superthrow_ticks")) {
            this.entityData.set(ROUNDABOUT$SUPER_THROWN,$$0.getInt("superthrow_ticks"));
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        if (this.getEntityData().hasItem(ROUNDABOUT$SUPER_THROWN)) {
            $$0.putInt("superthrow_ticks",this.getEntityData().get(ROUNDABOUT$SUPER_THROWN));
        }
    }

    double ding() {
        double ding = 0.2;
        return Math.random()*ding-ding/2;
    }

    public void alignDart(LivingEntity player) {
        if ( ((StandUser) player).roundabout$getStandPowers() instanceof PowersRatt PR) {
            if (PR.getStandEntity(player) != null ) {
                if (PR.getStandEntity(player) instanceof RattEntity RE) {
                    Vec3 rots = PR.getRotations(PR.getShootTarget());
                    Vec2 v = new Vec2((float) (-1 * Math.cos(rots.y)),
                            (float) (-1 * Math.sin(rots.y)));
                    this.setPos(RE.getEyeP(0).add(new Vec3(ding(), Mth.clamp(ding(), 0, 3), ding())));
                }
            }
        }
    }

    private int life = 0;
    public BadCompanyTankMisselEntity(Level world, LivingEntity player) {
        super(ModEntities.BAD_COMPANY_TANK_MISSEL_ENTITY, player, world);
        //alignDart(player);
    }

    public BadCompanyTankMisselEntity(EntityType<? extends BadCompanyTankMisselEntity> entity, Level world) {
        super(entity, world);
    }


    @Override
    protected void onHitBlock(BlockHitResult $$0) {
        if (!this.level().isClientSide()) {
            Vec3 pos = getPosition(1);

            if (level() instanceof ServerLevel sl) {
                for (ServerPlayer playerInList :
                        sl.getServer().getPlayerList().getPlayers()) {

                    if (PowerTypes.isInADifferentExistenceNoTE(this, playerInList)) {
                        continue;
                    }

                    double range = 120.0D;

                    if (playerInList.distanceToSqr(pos.x, pos.y, pos.z) > range * range) {
                        continue;
                    }

                    sl.sendParticles(
                            playerInList, ModParticles.KILLER_QUEEN_EXPLOSION, false,
                            pos.x, pos.y, pos.z, 1, 0, 0, 0, 1.0f
                    );
                }
            }


            if (isMiningBullet && getOwner() instanceof Player pl && MainUtil.getIsGamemodeApproriateForGrief(pl) && MainUtil.canPlaceOnClaim(pl,$$0)) {
                BlockState BSS = this.level().getBlockState($$0.getBlockPos());
                if (MainUtil.isDestructible(level(),$$0.getBlockPos(), BSS) && !MainUtil.isBlockDestructionBlacklisted(BSS)){
                    level().destroyBlock($$0.getBlockPos(), false, pl);
                }
                discard();
                return;
            } else {
                onHitBlock2($$0);
            }
        }
        this.setSuperthrowTicks(0);
    }

    protected boolean canHitEntity(Entity ent) {
        if (ent == getOwner()) { return false; }
        if (ent instanceof BCTroop BCT) {
            if (BCT.getUser() == getOwner()) {
                return false;
            }
        }
        return super.canHitEntity(ent);
    }


    public void shootWithVariance(double $$0, double $$1, double $$2, float $$3, float $$4) {
        Vec3 $$5 = new Vec3($$0, $$1, $$2)
                .normalize()
                .add(
                        this.random.triangle(0.0, 0.13 * (double)$$4),
                        this.random.triangle(0.0, 0.13 * (double)$$4),
                        this.random.triangle(0.0, 0.13 * (double)$$4)
                )
                .scale((double)$$3);
        this.setDeltaMovement($$5);
        double $$6 = $$5.horizontalDistance();
        this.setYRot((float)(Mth.atan2($$5.x, $$5.z) * 180.0F / (float)Math.PI));
        this.setXRot((float)(Mth.atan2($$5.y, $$6) * 180.0F / (float)Math.PI));
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
    }

    public void shootFromRotationWithVariance(Entity $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$6 = -Mth.sin($$2 * (float) (Math.PI / 180.0)) * Mth.cos($$1 * (float) (Math.PI / 180.0));
        float $$7 = -Mth.sin(($$1 + $$3) * (float) (Math.PI / 180.0));
        float $$8 = Mth.cos($$2 * (float) (Math.PI / 180.0)) * Mth.cos($$1 * (float) (Math.PI / 180.0));
        this.shootWithVariance((double)$$6, (double)$$7, (double)$$8, $$4, $$5);
    }

    @Override
    protected ItemStack getPickupItem() {
        return ItemStack.EMPTY;
    }

    protected void onHitBlock2(BlockHitResult $$0) {
        ((IAbstractArrowAccess)this).roundabout$setLastState(this.level().getBlockState($$0.getBlockPos()));
        BlockState BSS = this.level().getBlockState($$0.getBlockPos());
        BSS.onProjectileHit(this.level(), BSS, $$0, this);
        Vec3 $$1 = $$0.getLocation().subtract(this.getX(), this.getY(), this.getZ());
        this.setDeltaMovement($$1);
        Vec3 $$2 = $$1.normalize().scale(0.05F);
        this.setPosRaw(this.getX() - $$2.x, this.getY() - $$2.y, this.getZ() - $$2.z);
        this.playSound(ModSounds.RATT_DART_THUNK_EVENT, 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
        this.inGround = true;
        this.shakeTime = 7;
        this.setCritArrow(false);
        this.setPierceLevel((byte)0);
        this.setSoundEvent(SoundEvents.ARROW_HIT);
        this.setShotFromCrossbow(false);
        ((IAbstractArrowAccess)this).roundabout$resetPiercedEntities();
        discard();;
    }


    @Override
    protected void onHitEntity(EntityHitResult $$0) {
        Entity $$1 = $$0.getEntity();


        if (level() instanceof ServerLevel sl) {
            Vec3 pos = getPosition(1);
            for (ServerPlayer playerInList :
                    sl.getServer().getPlayerList().getPlayers()) {

                if (PowerTypes.isInADifferentExistenceNoTE(this, playerInList)) {
                    continue;
                }

                double range = 120.0D;

                if (playerInList.distanceToSqr(pos.x, pos.y, pos.z) > range * range) {
                    continue;
                }

                sl.sendParticles(
                        playerInList, ModParticles.KILLER_QUEEN_EXPLOSION, false,
                        pos.x, pos.y, pos.z, 1, 0, 0, 0, 1.0f
                );
            }
        }

        if ($$1.equals(this.getOwner())) {return;}

        if (this.getOwner() instanceof TamableAnimal TT && TT.getOwner() != null){
            if ($$1 instanceof TamableAnimal TA && TA.getOwner() != null &&
                    TT.getOwner().is(TA.getOwner())){
                return;
            }
            if ($$1.is(TT.getOwner())){
                return;
            }
        }

        if (!level().isClientSide && $$0.getEntity() instanceof EnderMan em) {

            for (int i = 0; i < 64; i++) {
                if (((IEnderMan) em).roundabout$teleport()) {
                    return;
                }
            }
        }

        float degrees = MainUtil.getLookAtEntityYaw(this, $$1);
        float force = 0.95F;


        Entity $$4 = this.getOwner();
        DamageSource $$5 = ModDamageTypes.of($$1.level(),ModDamageTypes.BAD_COMPANY_BULLET);
        if (this.getOwner() != null) {
            $$5 = ModDamageTypes.of($$1.level(),ModDamageTypes.BAD_COMPANY_BULLET,this,this.getOwner());
        }


        float damage =  0.45f;


        if ($$1.hurt($$5,damage)) {

            if ($$4 instanceof LivingEntity LE) {
                if ( ((StandUser)$$4).roundabout$getStandPowers() instanceof PowersBadCompany PR ) {
                    if ($$1 instanceof LivingEntity l) {
                        PR.addEXP(2 ,l);
                    }
                }
                LE.setLastHurtMob($$1);
            }

            if ($$1.getType() == EntityType.ENDERMAN) {
                return;
            }

            if ($$1 instanceof LivingEntity || ($$1 instanceof EnderDragonPart)) {
                LivingEntity $$7;
                if ($$1 instanceof LivingEntity L) {
                    $$7 = L;
                } else {
                    $$7 = ((EnderDragonPart)$$1).parentMob;
                }
                $$1.setDeltaMovement($$1.getDeltaMovement().multiply(0.4,0.4,0.4));
                if ($$4 instanceof LivingEntity) {
                    EnchantmentHelper.doPostHurtEffects($$7, $$4);
                    EnchantmentHelper.doPostDamageEffects((LivingEntity) $$4, $$7);
                }

                this.doPostHurtEffects($$7);
                if (getOwner() != null && Math.random() < 0.75) {
                    if (((StandUser) getOwner()).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
                        PBC.addEXP(2, $$7);
                    }
                }
            }

            //this.playSound(ModSounds.RATT_DART_IMPACT_EVENT, 1.0F, (this.random.nextFloat() * 0.2F + 0.9F));
        } else {
            //Force is halved if blocked
            force *= 0.6F;
            if ($$1 instanceof Player P) {
                if (P.isBlocking()) {
                    MainUtil.knockShieldPlusStand(P,50);
                }
            }


        }

        if ($$1 instanceof Mob && !($$1 instanceof Illusioner)) {
            //Force is halved if target is a mob rather than a player
            force *= 0.6F;
        } else if ($$1 instanceof Player P) {
            if (P.isCreative()){
                force = 0;
            }
        }

        if ($$1 instanceof LivingEntity LE && MainUtil.isKnockbackResilient(LE)) {
            force = 0F;
        }

        if (force > 0) {
            MainUtil.takeUnresistableKnockbackWithY($$1, force,
                    Mth.sin(degrees * ((float) Math.PI / 180)),
                    Mth.sin(-18 * ((float) Math.PI / 180)),
                    -Mth.cos(degrees * ((float) Math.PI / 180)));
        }

        this.discard();

    }

    @Override
    public void tick(){
        Vec3 delta = this.getDeltaMovement();
        if (inGroundTime >= 4) {
            this.remove(RemovalReason.DISCARDED);
        }
        if(this.isInWater()) {
            this.setSuperthrowTicks(0);
        }
        super.tick();

        if (getOwner() == null) {
            discard();
        }else if (!(((StandUser)getOwner()).roundabout$getStandPowers() instanceof PowersBadCompany)
                || MainUtil.cheapDistanceTo2(this.getX(), this.getZ(), getOwner().getX(), getOwner().getZ()) > BCTroop.getMaximumRangeBullets()
                || (!((StandUser)getOwner()).roundabout$getActive())) {
            discard();
        }else if (!level().isClientSide() && initialPos != null && distanceToSqr(initialPos) > (maxDistance*maxDistance)) {
            discard();
        }

        if (isRemoved()) { return; }


        this.life += 1;
        if (life > 200) {
            this.discard();
        }
        if (this.getSuperthrowTicks() > 0) {
            this.setDeltaMovement(delta);
        }


    }

    // trail stuff
    @Override
    public TrailData roundabout$getTrailData() {
        return this.trailData;
    }

    @Override
    public boolean roundabout$shouldStopTrail() {
        return this.inGround;
    }
}
