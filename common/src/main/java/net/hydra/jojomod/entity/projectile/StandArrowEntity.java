package net.hydra.jojomod.entity.projectile;

import java.util.UUID;

import net.hydra.jojomod.access.IMob;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.mobs.StrayCatEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.StandArrowItem;
import net.hydra.jojomod.item.WorthyArrowItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;


public class StandArrowEntity extends AbstractArrow {
    private static final double FIELD_SPEED = .18;
    private static final EntityDataAccessor<Boolean> FIELD_GUIDED = SynchedEntityData.defineId(StandArrowEntity.class,
            EntityDataSerializers.BOOLEAN);
    private UUID fieldOwner;
    private Vec3 fieldTarget;
    private long fieldUntil;
    private BlockPos fieldAnchor;
    private Vec3 fieldLerpTarget;
    private float fieldLerpYaw, fieldLerpPitch;
    private int fieldLerpSteps;
    private static final EntityDataAccessor<ItemStack> STAND_ARROW = SynchedEntityData.defineId(StandArrowEntity.class,
            EntityDataSerializers.ITEM_STACK);

    public StandArrowEntity(Level $$0, LivingEntity $$1) {
        super(ModEntities.STAND_ARROW, $$1, $$0);
    }
    public StandArrowEntity(EntityType<? extends StandArrowEntity> $$0, Level $$1) {
        super($$0, $$1);
    }

    public StandArrowEntity(Level $$0, double $$1, double $$2, double $$3) {
        super(ModEntities.STAND_ARROW, $$1, $$2, $$3, $$0);
    }

    public StandArrowEntity(Level $$0, LivingEntity $$1, ItemStack $$2, double p_36862_, double p_36863_, double p_36864_) {
        super(ModEntities.STAND_ARROW, p_36862_, p_36863_, p_36864_, $$0);
        this.setArrow($$2.copy());
    }

    @Override
    public void tick() {
        if (level().isClientSide && entityData.get(FIELD_GUIDED)) {
            inGround = false;
            if (fieldLerpSteps > 0) {
                double fraction = 1.0 / fieldLerpSteps--;
                setPos(position().lerp(fieldLerpTarget, fraction));
                setYRot(getYRot() + Mth.wrapDegrees(fieldLerpYaw - getYRot()) * (float) fraction);
                setXRot(Mth.lerp((float) fraction, getXRot(), fieldLerpPitch));
            }
            return;
        }
        fieldLerpSteps = 0;
        if (fieldOwner != null) {
            if (level().getGameTime() <= fieldUntil) {
                tickFieldFlight();
                return;
            }
            releaseFromField(fieldOwner);
        }
        if (this.getArrow().getItem() instanceof StandArrowItem SD) {
            LivingEntity targetMob = MainUtil.homeOnWorthy(this.level(), this.position(), 5);
            if (targetMob != null && SD.isWorthinessType(this.getArrow(),targetMob)) {
                this.setDeltaMovement(
                        targetMob.position().add(0, targetMob.getEyeHeight(), 0).subtract(this.position()).normalize().scale(this.getDeltaMovement().length())
                );

            }
        }
        super.tick();
    }

    @Override
    public void lerpTo(double x, double y, double z, float yaw, float pitch, int steps, boolean teleport) {
        if (entityData.get(FIELD_GUIDED) && !teleport) {
            fieldLerpTarget = new Vec3(x, y, z);
            fieldLerpYaw = yaw;
            fieldLerpPitch = pitch;
            fieldLerpSteps = Math.max(1, steps);
        } else {
            super.lerpTo(x, y, z, yaw, pitch, steps, teleport);
        }
    }

    public boolean isEmbeddedStandArrow() {
        return inGround && fieldOwner == null && getArrow().getItem() instanceof StandArrowItem;
    }

    public boolean guideToStand(UUID owner, Vec3 target) {
        if (fieldOwner == null) {
            if (!isEmbeddedStandArrow()) return false;
            Vec3 tip = position().add(getDeltaMovement().normalize().scale(.15));
            BlockHitResult anchor = level().clip(new ClipContext(position(), tip, ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.NONE, this));
            fieldAnchor = anchor.getType() == HitResult.Type.BLOCK ? anchor.getBlockPos() : null;
            inGround = false;
            inGroundTime = 0;
            entityData.set(FIELD_GUIDED, true);
            setDeltaMovement(Vec3.ZERO);
            hurtMarked = true;
        } else if (!fieldOwner.equals(owner)) {
            return false;
        }
        fieldOwner = owner;
        fieldTarget = target;
        fieldUntil = level().getGameTime() + 2;
        return true;
    }

    private void tickFieldFlight() {
        Vec3 offset = fieldTarget.subtract(position());
        double distance = offset.length();
        if (distance < .001) return;
        Vec3 movement = offset.scale(Math.min(FIELD_SPEED, distance) / distance);
        Vec3 next = position().add(movement);
        // The field can pull the arrow back through the block it was stuck in
        var hit = level().clip(new ClipContext(position(), next, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this) {
            @Override
            public VoxelShape getBlockShape(BlockState state, BlockGetter level, BlockPos pos) {
                return pos.equals(fieldAnchor) ? Shapes.empty() : super.getBlockShape(state, level, pos);
            }
        });
        if (hit.getType() != HitResult.Type.MISS) return;
        // Keep the guided arrow out of the projectile hit and pickup paths
        setPos(next);
        setYRot((float) (Mth.atan2(movement.x, movement.z) * Mth.RAD_TO_DEG));
        setXRot((float) (Mth.atan2(movement.y, movement.horizontalDistance()) * Mth.RAD_TO_DEG));
    }

    public void releaseFromField(UUID owner) {
        if (!owner.equals(fieldOwner)) return;
        fieldOwner = null;
        fieldTarget = null;
        fieldAnchor = null;
        entityData.set(FIELD_GUIDED, false);
        inGround = false;
        inGroundTime = 0;
        setDeltaMovement(Vec3.ZERO);
        hurtMarked = true;
    }

    @Override
    public void playerTouch(Player player) {
        if (fieldOwner == null) super.playerTouch(player);
    }

    public void collectFromField(Player player) {
        if (pickup == Pickup.ALLOWED || pickup == Pickup.CREATIVE_ONLY && player.isCreative()) {
            ItemStack stack = getArrow().copyWithCount(1);
            var inventory = player.getInventory();
            if (inventory.getFreeSlot() >= 0 || inventory.getSlotWithRemainingSpace(stack) >= 0) inventory.add(stack);
            if (!stack.isEmpty()) {
                var drop = new ItemEntity(level(), getX(), getY(), getZ(), stack);
                drop.setDefaultPickUpDelay();
                // Leave the original arrow recoverable if spawning the overflow fails
                if (!level().addFreshEntity(drop)) return;
            }
        }
        // StandArrowEntity.remove normally drops its pickup item
        pickup = Pickup.DISALLOWED;
        discard();
    }

    public void addItem(Entity target, ItemStack stack){
        if (target != null && !target.level().isClientSide()) {
            ItemEntity $$4 = new ItemEntity(target.level(), target.getX(),
                    target.getY() + target.getEyeHeight(), target.getZ(),
                    stack);
            $$4.setPickUpDelay(20);
            $$4.setThrower(target.getUUID());
            target.level().addFreshEntity($$4);
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult $$0) {
        Entity $$1 = $$0.getEntity();
        float $$2 = (float)this.getDeltaMovement().length();
        int $$3 = Mth.ceil(Mth.clamp((double)$$2 * 2, 0.0, 2.147483647E9));

        if (this.isCritArrow()) {
            long $$4 = (long)this.random.nextInt($$3 / 2 + 2);
            $$3 = (int)Math.min($$4 + (long)$$3, 2147483647L);
        }

        Entity $$5 = this.getOwner();
        DamageSource $$6;
        if ($$5 == null) {
            $$6 = this.damageSources().arrow(this, this);
        } else {
            $$6 = this.damageSources().arrow(this, $$5);
            if ($$5 instanceof LivingEntity) {
                ((LivingEntity)$$5).setLastHurtMob($$1);
            }
        }

        boolean $$8 = $$1.getType() == EntityType.ENDERMAN;
        int $$9 = $$1.getRemainingFireTicks();
        if (this.isOnFire() && !$$8) {
            $$1.setSecondsOnFire(5);
        }
        boolean worthy = false;
        float X = $$3;
        if (this.getArrow().getItem() instanceof StandArrowItem SI) {
            if (($$1 instanceof Mob mob && MainUtil.canGrantStand(mob)) || ($$1 instanceof Player PE && MainUtil.canGrantStand(PE))) {
                if (SI.isWorthinessType(this.getArrow(),((LivingEntity) $$1))) {
                    worthy = true;
                    X = 0.2F;
                    StandArrowItem.grantMobStand(this.getArrow(), this.level(), (LivingEntity) $$1);
                    if (this.pickup == Pickup.ALLOWED) {
                        this.getArrow().hurt(1, this.level().getRandom(), null);
                    }
                    this.discard();
                }
            }
        }
        if (this.getArrow().getItem() instanceof WorthyArrowItem WI && ($$1 instanceof Mob || $$1 instanceof Player)) {
            if (this.getOwner() instanceof Player PE && PE.isCreative() && !((StandUser)$$1).roundabout$getStandDisc().isEmpty()){
                if (PowerTypes.hasStandActive($$1)){
                    ((StandUser)$$1).roundabout$setActive(false);
                }
                ((StandUser)$$1).roundabout$setStandDisc(ItemStack.EMPTY);
                if ($$1 instanceof Mob mb) {
                    ((IMob) $$1).roundabout$setWorthy(false);
                }
                particleStorm(this.level(),$$1);
                this.discard();
                return;
            } else if ($$1 instanceof Mob mb){
                if (((IMob)mb).roundabout$isWorthy()){
                    if (this.getOwner() instanceof Player PE && PE.isCreative()){
                        ((IMob)mb).roundabout$setWorthy(false);
                        particleStorm(this.level(),$$1);
                        this.discard();
                        return;
                    }
                } else {
                    ((IMob)mb).roundabout$setWorthy(true);
                    particleStorm(this.level(),$$1);

                    this.discard();
                    return;
                }
            }
        }
        boolean hadStandEffect = false;
        if ($$1 instanceof Mob mb) {
            hadStandEffect = mb.getEffect(ModEffects.STAND_VIRUS) != null;
        }
            if (!worthy && $$1.hurt($$6, X)) {
                if ($$8) {
                    return;
                }

                if ($$1 instanceof LivingEntity $$10) {
                    if (this.getArrow().getItem() instanceof StandArrowItem) {
                        if (MainUtil.canCauseRejection($$10)) {
                            $$10.addEffect(new MobEffectInstance(ModEffects.STAND_VIRUS, 200, 0), this);
                            if (this.getArrow().getItem() instanceof StandArrowItem) {
                                StandArrowItem.grantMobRejection(this.getArrow(), this.level(), $$10);
                            }
                        }
                    }

                    if (!$$1.isAlive() && !hadStandEffect && $$1 instanceof Cat C && !C.isTame()){
                        StrayCatEntity.tryToSpawnStrayCat(C);
                    }

                    if (this.getKnockback() > 0) {
                        double $$11 = Math.max(0.0, 1.0 - $$10.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
                        Vec3 $$12 = this.getDeltaMovement().multiply(1.0, 0.0, 1.0).normalize().scale((double) this.getKnockback() * 0.6 * $$11);
                        if ($$12.lengthSqr() > 0.0) {
                            $$10.push($$12.x, 0.1, $$12.z);
                        }
                    }

                    if (!this.level().isClientSide && $$5 instanceof LivingEntity) {
                        EnchantmentHelper.doPostHurtEffects($$10, $$5);
                        EnchantmentHelper.doPostDamageEffects((LivingEntity) $$5, $$10);
                    }

                    this.doPostHurtEffects($$10);
                }

                this.playSound(this.getDefaultHitGroundSoundEvent(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
                if (this.getPierceLevel() <= 0) {
                    if (this.getArrow().getItem() instanceof StandArrowItem && this.pickup == Pickup.ALLOWED) {
                        this.getArrow().hurt(1, this.level().getRandom(), null);
                    }
                    this.discard();
                }
            } else {
                $$1.setRemainingFireTicks($$9);
                this.setDeltaMovement(this.getDeltaMovement().scale(-0.1));
                this.setYRot(this.getYRot() + 180.0F);
                this.yRotO += 180.0F;
                if (!this.level().isClientSide && this.getDeltaMovement().lengthSqr() < 1.0E-7) {

                    this.discard();
                }
            }
    }

    private void particleStorm(Level level, Entity live){
        if (!level.isClientSide()) {
            level.playSound(null, live.blockPosition(), ModSounds.STAND_ARROW_USE_EVENT, SoundSource.PLAYERS, 1.5F, 1F);
            ((ServerLevel) level).sendParticles(ParticleTypes.FIREWORK, live.getX(),
                    live.getY() + live.getEyeHeight(), live.getZ(),
                    20, 0, 0, 0, 0.4);
        }
    }

    @Override
    public void remove(Entity.RemovalReason $$0) {
        if (this.pickup == AbstractArrow.Pickup.ALLOWED && !isRemoved()) {
            this.spawnAtLocation(this.getPickupItem().copy(), 0.1F);
        }
        this.setRemoved($$0);
    }
    public StandArrowEntity(Level $$0, LivingEntity $$1, ItemStack stack) {
        super(ModEntities.STAND_ARROW, $$1, $$0);
        setArrow(stack.copy());
    }

    public ItemStack getArrow() {
        return this.entityData.get(STAND_ARROW);
    }
    public void setArrow(ItemStack arrow) {
        this.entityData.set(STAND_ARROW,arrow);
    }
    @Override
    protected ItemStack getPickupItem() {
        return getArrow();
    }


    @Override
    public void addAdditionalSaveData(CompoundTag $$0){
        CompoundTag compoundtag = new CompoundTag();
        $$0.put("standArrow",this.getPickupItem().save(compoundtag));
        super.addAdditionalSaveData($$0);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0){
        CompoundTag compoundtag = $$0.getCompound("standArrow");
        ItemStack itemstack = ItemStack.of(compoundtag);
        this.setArrow(itemstack);
        super.readAdditionalSaveData($$0);
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(STAND_ARROW, ItemStack.EMPTY);
        this.entityData.define(FIELD_GUIDED, false);
    }
}
