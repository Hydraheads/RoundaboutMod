package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.access.ISuperThrownAbstractArrow;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.item.SteelBallItem;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public class SteelBallEntity extends AbstractArrow {
    private static final EntityDataAccessor<Integer> DATA_COLOR =
            SynchedEntityData.defineId(SteelBallEntity.class, EntityDataSerializers.INT);
    private int bounceCount = 0;
    private int critBounceCount = 0;
    public boolean skyHit = false;
    private static final int MAX_BOUNCES = 3;

    private ItemStack steelBallItem = ItemStack.EMPTY;
    private boolean dealtDamage;
    public boolean isThrown = false;
    public int clientSideReturnTickCount;

    public SteelBallEntity(EntityType<? extends SteelBallEntity> type, Level level) {
        super(type, level);
    }

    public SteelBallEntity(Level level, LivingEntity shooter, ItemStack stack) {
        super(ModEntities.STEEL_BALL_PROJECTILE, shooter, level);
        this.setItem(stack);
    }

    public void setItem(ItemStack stack) {
        this.steelBallItem = stack == null ? ItemStack.EMPTY : stack.copyWithCount(1);
        int color = this.steelBallItem.getItem() instanceof SteelBallItem sb
                ? sb.getColor(this.steelBallItem)
                : SteelBallItem.DEFAULT_COLOR;
        this.entityData.set(DATA_COLOR, color);
    }

    public int getColor() {
        return this.entityData.get(DATA_COLOR);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_COLOR, SteelBallItem.DEFAULT_COLOR);
    }

    @Override
    public void tick() {
        Entity owner = this.getOwner();
        int returnSpeed = 2;

        if (!(this.dealtDamage || this.isNoPhysics())) {
            Vec3 vel = this.getDeltaMovement();
            this.setDeltaMovement(vel.x, vel.y + 0.05D, vel.z);
        }

        super.tick();

        // change this to make it return earlier
        if (!this.level().isClientSide && this.tickCount >= 15 && !this.dealtDamage) {
            this.dealtDamage = true;
        }

        if (!this.level().isClientSide && this.tickCount >= 200) {
            if (owner instanceof Player player && player.isAlive()) {
                if (!player.getInventory().add(this.getPickupItem())) {
                    player.drop(this.getPickupItem(), false);
                }
            } else {
                ItemEntity drop = new ItemEntity(this.level(), this.getX(), this.getY() + this.getEyeHeight(), this.getZ(), this.getPickupItem());
                drop.setPickUpDelay(0);
                this.level().addFreshEntity(drop);
            }
            this.discard();
            return;
        }

        if (!this.level().isClientSide) {
            if (this.inGroundTime > 0.1F) {
                this.dealtDamage = true;
            }

            if ((this.dealtDamage || this.isNoPhysics()) && owner != null) {
                if (!this.isAcceptableReturnOwner()) {
                    if (this.pickup == Pickup.DISALLOWED) {
                        this.spawnAtLocation(this.getPickupItem(), 0.1F);
                    }
                    this.discard();
                } else {
                    this.setNoPhysics(true);
                    Vec3 toOwner = owner.getEyePosition().subtract(this.position());
                    this.setPosRaw(this.getX(), this.getY() + toOwner.y * 0.015D * returnSpeed, this.getZ());

                    double accel = 0.05D * returnSpeed;
                    this.setDeltaMovement(this.getDeltaMovement().scale(0.95D).add(toOwner.normalize().scale(accel)));
                    this.clientSideReturnTickCount++;
                }
            }
        }
    }

    private boolean isAcceptableReturnOwner() {
        Entity owner = this.getOwner();
        return owner != null && (!(owner instanceof ServerPlayer) || !owner.isSpectator());
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        this.playSound(ModSounds.HARPOON_GROUND_EVENT, 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));

        if (bounceCount >= MAX_BOUNCES) {
            super.onHitBlock(hitResult);
            this.inGround = true;
            this.dealtDamage = true;
            return;
        }

        Vec3 velocity = this.getDeltaMovement();
        Direction hitDir = hitResult.getDirection();
        Vec3 normal = Vec3.atLowerCornerOf(hitDir.getNormal());

        Vec3 reflected = velocity.subtract(normal.scale(2.0D * velocity.dot(normal))).scale(0.85D);
        this.setDeltaMovement(reflected);

        Vec3 hitLoc = hitResult.getLocation();
        Vec3 pushOut = normal.scale(0.35D);
        this.setPos(hitLoc.x + pushOut.x, hitLoc.y + pushOut.y, hitLoc.z + pushOut.z);

        this.inGround = false;
        this.shakeTime = 0;
        this.dealtDamage = false;
        bounceCount++;
        if (hitResult.getDirection() != Direction.UP) {
            critBounceCount++;
        }

        if (!this.level().isClientSide) {
            Vec3 start = this.position();
            Vec3 end = start.add(reflected);
            BlockHitResult extraHit = this.level().clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            if (extraHit.getType() == HitResult.Type.BLOCK) {
                Vec3 n2 = Vec3.atLowerCornerOf(extraHit.getDirection().getNormal());
                Vec3 reflected2 = reflected.subtract(n2.scale(2.0D * reflected.dot(n2))).scale(0.75D);
                this.setDeltaMovement(reflected2);
                Vec3 pushOut2 = n2.scale(0.35D);
                this.setPos(extraHit.getLocation().x + pushOut2.x, extraHit.getLocation().y + pushOut2.y, extraHit.getLocation().z + pushOut2.z);
            }

            EntityHitResult entityHit = this.findHitEntity(start, end);
            if (entityHit != null) {
                this.onHitEntity(entityHit);
            }
        }
    }

    @Nullable
    @Override
    protected EntityHitResult findHitEntity(Vec3 start, Vec3 end) {
        return this.dealtDamage ? null : super.findHitEntity(start, end);
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        Entity target = hitResult.getEntity();
        Entity owner = this.getOwner();

        if (target == null || (owner != null && owner.getUUID().equals(target.getUUID()))) {
            return;
        }
        if (target instanceof SoftAndWetBubbleEntity) {
            return;
        }

        float damage = 5.0F;
        skyHit = false;
        damage = addRicochetCritDamage(target, damage);

        if (this.isThrown && ((ISuperThrownAbstractArrow) this).roundabout$getSuperThrow()) {
            damage *= 1.5F;
        }

        DamageSource source = ModDamageTypes.of(this.level(), ModDamageTypes.BLADED_BOWLER_HAT, this, owner == null ? this : owner);
        this.dealtDamage = true;

        if (target.hurt(source, damage)) {
            if (target.getType() == EntityType.ENDERMAN) {
                return;
            }
            if (!this.level().isClientSide && owner instanceof Player player
                    && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers) {
                spinPowers.addSpinExp(5);
            }
            if (target instanceof LivingEntity livingTarget) {
                this.doPostHurtEffects(livingTarget);
            }
        }

        ((ISuperThrownAbstractArrow) this).roundabout$cancelSuperThrow();
        this.setDeltaMovement(this.getDeltaMovement().multiply(-0.01D, -0.1D, -0.01D));
        if (skyHit) {
            this.playSound(ModSounds.HARPOON_CRIT_EVENT, 1.0F, 1.0F);
        } else {
            this.playSound(ModSounds.HARPOON_HIT_EVENT, 1.0F, 1.0F);
        }
    }

    private float addRicochetCritDamage(Entity target, float damage) {
        if (critBounceCount == 1) {
            damage += 6.0F;
            skyHit = true;
        } else if (critBounceCount == 2) {
            damage += 8.0F;
            skyHit = true;
        } else if (critBounceCount == 3) {
            damage += 12.0F;
            skyHit = true;
        }

        return damage;
    }

    @Override
    protected ItemStack getPickupItem() {
        return this.steelBallItem.isEmpty() ? ItemStack.EMPTY : this.steelBallItem.copy();
    }

    @Override
    protected boolean tryPickup(Player player) {
        return super.tryPickup(player) || (this.isNoPhysics() && this.ownedBy(player) && player.getInventory().add(this.getPickupItem()));
    }

    @Override
    public void playerTouch(Player player) {
        if (this.ownedBy(player) || this.getOwner() == null) {
            super.playerTouch(player);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("SteelBall", 10)) {
            this.setItem(ItemStack.of(tag.getCompound("SteelBall")));
        }
        this.dealtDamage = tag.getBoolean("DealtDamage");
        this.bounceCount = tag.getInt("BounceCount");
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (!this.steelBallItem.isEmpty()) {
            tag.put("SteelBall", this.steelBallItem.save(new CompoundTag()));
        }
        tag.putBoolean("DealtDamage", this.dealtDamage);
        tag.putInt("BounceCount", this.bounceCount);
    }

    @Override
    public void tickDespawn() {
        if (this.pickup != Pickup.ALLOWED) {
            super.tickDespawn();
        }
    }

    @Override
    protected float getWaterInertia() {
        return 0.99F;
    }

    @Override
    public boolean shouldRender(double x, double y, double z) {
        return true;
    }
}