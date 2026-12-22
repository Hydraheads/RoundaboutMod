package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.access.IAbstractArrowAccess;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IProjectileAccess;
import net.hydra.jojomod.access.ISuperThrownAbstractArrow;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.corpses.FallenPhantom;
import net.hydra.jojomod.entity.stand.BlackSabbathEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;

/**Harpoons use retooled/edited trident code, so they can function similarly, but they have anti-air properties
 * such as damaging airborne mobs more based on airtime, and sniping elytra users/phantoms.
 * The code for sniping and loyalty will be replaced by enchants in future versions*/
public class HarpoonEntity extends AbstractArrow {
        private static final EntityDataAccessor<Byte> ID_LOYALTY = SynchedEntityData.defineId(HarpoonEntity.class, EntityDataSerializers.BYTE);
        private static final EntityDataAccessor<Boolean> ID_FOIL = SynchedEntityData.defineId(HarpoonEntity.class, EntityDataSerializers.BOOLEAN);
        private ItemStack harpoonItem = new ItemStack(ModItems.HARPOON);
        private boolean dealtDamage;

        public boolean isThrown = false;
        public int clientSideReturnTridentTickCount;

    public HarpoonEntity(EntityType<? extends HarpoonEntity> $$0, Level $$1) {
            super($$0, $$1);
        }

    public HarpoonEntity(Level $$0, LivingEntity $$1, ItemStack $$2) {
            super(ModEntities.THROWN_HARPOON, $$1, $$0);
            this.harpoonItem = $$2.copy();
            this.entityData.set(ID_LOYALTY, (byte) EnchantmentHelper.getLoyalty($$2));
            this.entityData.set(ID_FOIL, $$2.hasFoil());
        }
    public HarpoonEntity(Level $$0, LivingEntity $$1, ItemStack $$2, double p_36862_, double p_36863_, double p_36864_) {
        super(ModEntities.THROWN_HARPOON, p_36862_, p_36863_, p_36864_, $$0);
        this.harpoonItem = $$2.copy();
        this.entityData.set(ID_LOYALTY, (byte) EnchantmentHelper.getLoyalty($$2));
        this.entityData.set(ID_FOIL, $$2.hasFoil());
    }


        @Override
        protected void defineSynchedData() {
            if (!this.entityData.hasItem(ID_LOYALTY)) {
                super.defineSynchedData();
                this.entityData.define(ID_LOYALTY, (byte) 0);
                this.entityData.define(ID_FOIL, false);
            }
        }

        int maxAccel = 0;
        @Override
        public void tick() {

            if (!this.level().isClientSide) {
                LivingEntity targetMob = MainUtil.homeOnFlier(this.level(), this.position(), 13, this.getOwner());
                if (targetMob != null && !(this.getOwner() != null && this.getOwner().getUUID() == targetMob.getUUID())) {
                    if (!this.isNoPhysics()) {
                        double ln = targetMob.getDeltaMovement().multiply(1.2F, 1.2F, 1.2F).length();
                        if (maxAccel < 200) {
                            maxAccel++;
                            if (this.getDeltaMovement().length() > ln) {
                                ln = this.getDeltaMovement().multiply(1.2F, 1.2F, 1.2F).length();
                            }
                        }

                        this.setDeltaMovement(
                                targetMob.position().add(0, targetMob.getEyeHeight(), 0).subtract(this.position()).normalize().scale(ln)
                        );
                    }
                }
            }

            if (this.inGroundTime > 4) {
                this.dealtDamage = true;
            }

            Entity $$0 = this.getOwner();
            //int $$1 = this.entityData.get(ID_LOYALTY);
            int $$1 = 2;
            if ($$1 > 0 && (this.dealtDamage || this.isNoPhysics()) && $$0 != null) {
                if (!this.isAcceptibleReturnOwner()) {
                    if (!this.level().isClientSide && this.pickup == AbstractArrow.Pickup.ALLOWED) {
                        this.spawnAtLocation(this.getPickupItem(), 0.1F);
                    }

                    this.discard();
                } else {
                    StandEntity stand = ((StandUser)this.getOwner()).roundabout$getStand();
                    if(isBlackSabbathShot && stand != null && stand instanceof BlackSabbathEntity be) {
                        AABB beHitbox = be.getBoundingBox().inflate(1.5, 1.5, 1.5);
                        List<HarpoonEntity> tr = this.level().getEntitiesOfClass(HarpoonEntity.class, beHitbox, (livingEntity) -> {
                            return true;
                        });
                        if (tr.contains(this)) {
                            if (be.getUser() instanceof Player pl) {
                                ItemStack tridentCopy = this.getPickupItem().copy();
                                IPlayerEntity play = ((IPlayerEntity) pl);
                                play.roundabout$getBlckSabbathPlayerInventory().setItem(0, tridentCopy);
                                this.level()
                                        .playSound(
                                                null,
                                                this.getX(),
                                                this.getY(),
                                                this.getZ(),
                                                SoundEvents.ITEM_PICKUP,
                                                SoundSource.PLAYERS,
                                                0.2F,
                                                ((this.random.nextFloat() - this.random.nextFloat()) * 0.7F + 1.0F) * 2.0F
                                        );
                            }
                            this.discard();
                            return;
                        }
                    } else {
                        if(isBlackSabbathShot){
                            isBlackSabbathShot = false;
                        }
                    }
                    this.setNoPhysics(true);
                    Vec3 $$2 = Vec3.ZERO;
                    if(isBlackSabbathShot && this.getOwner() instanceof Player p && ((StandUser)p).roundabout$getStand() instanceof BlackSabbathEntity be){
                        $$2 = be.getEyePosition().subtract(this.position());
                    } else {
                        $$2 = $$0.getEyePosition().subtract(this.position());
                    }
                    this.setPosRaw(this.getX(), this.getY() + $$2.y * 0.015 * (double)$$1, this.getZ());
                    if (this.level().isClientSide) {
                        this.yOld = this.getY();
                    }

                    double $$3 = 0.05 * (double)$$1;
                    this.setDeltaMovement(this.getDeltaMovement().scale(0.95).add($$2.normalize().scale($$3)));
                    if (this.clientSideReturnTridentTickCount == 0) {
                        this.playSound(ModSounds.HARPOON_RETURN_EVENT, 10.0F, 1.0F);
                    }

                    this.clientSideReturnTridentTickCount++;
                }
            }

            super.tick();
        }

        public boolean isBlackSabbathShot = false;

        private boolean isAcceptibleReturnOwner() {
            Entity $$0 = this.getOwner();
            return $$0 == null || !$$0.isAlive() ? false : !($$0 instanceof ServerPlayer) || !$$0.isSpectator();
        }

        @Override
        protected ItemStack getPickupItem() {
            return this.harpoonItem.copy();
        }

        public boolean isFoil() {
            return this.entityData.get(ID_FOIL);
        }

        @Nullable
        @Override
        protected EntityHitResult findHitEntity(Vec3 $$0, Vec3 $$1) {
            return this.dealtDamage ? null : super.findHitEntity($$0, $$1);
        }

    @Override
    protected void onHitBlock(BlockHitResult $$0) {
        ((IAbstractArrowAccess)this).roundabout$setLastState(this.level().getBlockState($$0.getBlockPos()));
        BlockState BSS = this.level().getBlockState($$0.getBlockPos());
        BSS.onProjectileHit(this.level(), BSS, $$0, this);
        Vec3 $$1 = $$0.getLocation().subtract(this.getX(), this.getY(), this.getZ());
        this.setDeltaMovement($$1);
        Vec3 $$2 = $$1.normalize().scale(0.05F);
        this.setPosRaw(this.getX() - $$2.x, this.getY() - $$2.y, this.getZ() - $$2.z);
        this.playSound(ModSounds.HARPOON_GROUND_EVENT, 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
        this.inGround = true;
        this.shakeTime = 7;
        this.setCritArrow(false);
        this.setPierceLevel((byte)0);
        this.setSoundEvent(SoundEvents.ARROW_HIT);
        this.setShotFromCrossbow(false);
        ((IAbstractArrowAccess)this).roundabout$resetPiercedEntities();
    }


        public boolean skyHit = false;
    public boolean isMahattan = false;
        @Override
        protected void onHitEntity(EntityHitResult $$0) {
            Entity $$1 = $$0.getEntity();
            float $$2 = 7.0F;
            if ($$1 instanceof LivingEntity $$3) {
                int f = EnchantmentHelper.getEnchantmentLevel(Enchantments.PROJECTILE_PROTECTION, $$3);
                $$2 = (float) ($$2 * (1-(f*0.03)));
                $$2 += EnchantmentHelper.getDamageBonus(this.harpoonItem, $$3.getMobType());
            }

            Entity $$4 = this.getOwner();
            DamageSource $$5 = ModDamageTypes.of(this.level(),ModDamageTypes.HARPOON,this, (Entity)($$4 == null ? this : $$4));
            this.dealtDamage = true;

            skyHit = false;
            $$2 = addSkyDamage($$1,$$2);

            /**Harpoon Buff and Nerf*/
            if (isThrown){
                if (((ISuperThrownAbstractArrow)this).roundabout$getSuperThrow()){
                    $$2*=1.1F;
                } else {
                    $$2*=1.1F;
                }
                if ($$1 instanceof Player){
                    if (getOwner() != null){
                        float dist = getOwner().distanceTo($$1);
                        if (dist <= 3){
                            $$2*=0.5F;
                        } else if (dist <= 5){
                            $$2*=0.65F;
                        } else {
                            $$2*=0.85F;
                        }
                    } else {
                        $$2*=0.85F;
                    }
                }
            }

            if ($$1.hurt($$5, $$2)) {
                if ($$1.getType() == EntityType.ENDERMAN) {
                    return;
                }

                if ($$1 instanceof LivingEntity $$7) {
                    if ($$4 instanceof LivingEntity) {
                        EnchantmentHelper.doPostHurtEffects($$7, $$4);
                        EnchantmentHelper.doPostDamageEffects((LivingEntity)$$4, $$7);
                    }

                    this.doPostHurtEffects($$7);
                }
                if(isMahattan){
                    doBonusHattanDamage($$1);
                }
            }
            ((ISuperThrownAbstractArrow)this).roundabout$cancelSuperThrow();
            this.setDeltaMovement(this.getDeltaMovement().multiply(-0.01, -0.1, -0.01));
            float $$8 = 1.0F;
            if (skyHit){
                this.playSound(ModSounds.HARPOON_CRIT_EVENT, $$8, 1.0F);
            } else {
                this.playSound(ModSounds.HARPOON_HIT_EVENT, $$8, 1.0F);
            }
        }

        protected void doBonusHattanDamage(Entity entity){
            DamageSource damageSource;
            damageSource = ModDamageTypes.of(this.level(), ModDamageTypes.STAND, this, this.getOwner());
            float balanceDamage = entity instanceof Player || MainUtil.isBossMob(entity) ? ((IProjectileAccess)this).roundabout$getManhattanDamageModifier() / 2F : ((IProjectileAccess)this).roundabout$getManhattanDamageModifier() / 1.5F;
                if (entity instanceof Player || MainUtil.isBossMob(entity)) {
                    entity.hurt(damageSource, Math.min(balanceDamage, 8));
                } else {
                    entity.hurt(damageSource, Math.min(balanceDamage, 8));
                }
        }

        public float addSkyDamage(Entity target, float damage){
            if (target instanceof Player){
                if (((Player)target).isFallFlying()){
                    skyHit = true;
                    damage += 10;
                }
                int airTime = ((IPlayerEntity)target).roundabout$getAirTime();
                if (airTime > 0){
                    /**the longer a player is in the air without levitation, the more damage the harpoon will do*/
                    damage+= Math.min(12F,((float) airTime /10));
                    skyHit = true;
                }

            } else if (target instanceof Phantom
                    || target instanceof FallenPhantom
                    || target instanceof Bat){
                skyHit = true;
                damage += 10;
            }

            if (!target.onGround() && !target.isInWater() && !target.isSwimming() && !target.isPassenger()){
                if (target instanceof Player){
                    damage += 2;
                } else {
                    damage += 3;
                }
                skyHit = true;
            }

            return damage;
        }

        public boolean isChanneling() {
            return EnchantmentHelper.hasChanneling(this.harpoonItem);
        }

        @Override
        protected boolean tryPickup(Player $$0) {
            return isBlackSabbathShot ? false : super.tryPickup($$0) || this.isNoPhysics() && this.ownedBy($$0) && $$0.getInventory().add(this.getPickupItem());
        }

        @Override
        public void playerTouch(Player $$0) {
            if (this.ownedBy($$0) || this.getOwner() == null) {
                super.playerTouch($$0);
            }
        }

        @Override
        public void readAdditionalSaveData(CompoundTag $$0) {
            super.readAdditionalSaveData($$0);
            if ($$0.contains("Harpoon", 10)) {
                this.harpoonItem = ItemStack.of($$0.getCompound("Harpoon"));
            }

            this.dealtDamage = $$0.getBoolean("DealtDamage");
            this.entityData.set(ID_LOYALTY, (byte)EnchantmentHelper.getLoyalty(this.harpoonItem));
        }

        @Override
        public void addAdditionalSaveData(CompoundTag $$0) {
            super.addAdditionalSaveData($$0);
            if (!this.harpoonItem.isEmpty()) {
                $$0.put("Harpoon", this.harpoonItem.save(new CompoundTag()));
            }
            $$0.putBoolean("DealtDamage", this.dealtDamage);
        }

        @Override
        public void tickDespawn() {
            //int $$0 = this.entityData.get(ID_LOYALTY);
            int $$0 = 1;
            if (this.pickup != AbstractArrow.Pickup.ALLOWED || $$0 <= 0) {
                super.tickDespawn();
            }
        }

        @Override
        protected float getWaterInertia() {
            return 0.99F;
        }

        @Override
        public boolean shouldRender(double $$0, double $$1, double $$2) {
            return true;
        }
}
