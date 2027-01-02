package net.hydra.jojomod.entity.projectile;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IGEProjectile;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.ISuperThrownAbstractArrow;
import net.hydra.jojomod.access.ITrailedEntity;
import net.hydra.jojomod.block.*;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.BlockWallEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.objects.GentlyWeepsEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.AnimalTypes;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.whitesnake.disc.MusicDiscController;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersGoldExperience;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.TrailData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.DirectionalPlaceContext;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class ThrownObjectEntity extends ThrowableItemProjectile implements ITrailedEntity {
    public boolean places;

    private static final EntityDataAccessor<Boolean> ROUNDABOUT$SUPER_THROWN = SynchedEntityData.defineId(ThrownObjectEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Byte> ROUNDABOUT$STYLE = SynchedEntityData.defineId(ThrownObjectEntity.class, EntityDataSerializers.BYTE);

    private final TrailData trailData = new TrailData(16, 16);
    @Override
    public TrailData roundabout$getTrailData() {
        return this.trailData;
    }
    @Override
    public boolean roundabout$shouldRecordTrail() {
        return this.getStyle() == GERTHROW;
    }
    @Override
    public Vec3 roundabout$getTrailPosition(Entity self) {
        double yOffset = (this.getItem().getItem() instanceof BlockItem) ? 0.5 : 0.15;
        return self.position().add(0, yOffset, 0);
    }

    private int superThrowTicks = -1;

    private void initDataTrackerRoundabout(CallbackInfo ci) {
    }

    public ThrownObjectEntity(EntityType<? extends ThrowableItemProjectile> $$0, Level $$1) {
        super($$0, $$1);
        this.places = false;
    }

    public ThrownObjectEntity(LivingEntity living, Level $$1) {
        super(ModEntities.THROWN_OBJECT, living, $$1);
        places = false;
    }

    public ThrownObjectEntity(LivingEntity living, Level $$1, ItemStack itemStack, boolean places) {
        super(ModEntities.THROWN_OBJECT, living, $$1);
        this.setItem(itemStack);
        this.places = places;
    }

    public void starThrowInit(){
        this.entityData.set(ROUNDABOUT$SUPER_THROWN, true);
        superThrowTicks = 50;
    }
    public void disableThrow(){
        this.entityData.set(ROUNDABOUT$SUPER_THROWN, false);
    }

    public void setSuperThrowTicks(int ticks) {
        this.entityData.set(ROUNDABOUT$SUPER_THROWN,true);
        superThrowTicks = ticks;
    }

    public ThrownObjectEntity(Level world, double p_36862_, double p_36863_, double p_36864_, ItemStack itemStack, boolean places) {
        super(ModEntities.THROWN_OBJECT, p_36862_, p_36863_, p_36864_, world);
        this.setItem(itemStack);
        this.places = places;
    }

    @Override
    public void tick(){
        Vec3 delta = this.getDeltaMovement();
        super.tick();
        if (this.getEntityData().get(ROUNDABOUT$SUPER_THROWN)) {
            this.setDeltaMovement(delta);
        }
        if (!this.level().isClientSide()) {
            if (this.getStyle() == BRIDGETHROW) {
                if (this.getItem().getItem().equals(Items.IRON_INGOT)) {
                    ((ServerLevel) this.level()).sendParticles(
                            new BlockParticleOption(ParticleTypes.BLOCK, Blocks.IRON_BLOCK.defaultBlockState()),
                            this.getX(),
                            this.getY(),
                            this.getZ(),
                            5, 0.0, 0, 0.0, 0.5
                    );
                }
            }

            if (superThrowTicks > -1) {
                superThrowTicks--;
                if (superThrowTicks <= -1) {
                    this.entityData.set(ROUNDABOUT$SUPER_THROWN, false);
                } else {
                    if ((this.tickCount+2) % 4 == 0){
                        if (this.getItem().getItem() instanceof BlockItem){
                            ((ServerLevel) this.level()).sendParticles(ModParticles.AIR_CRACKLE,
                                    this.getX(), this.getY()+0.5F, this.getZ(),
                                    0, 0, 0, 0, 0);
                        } else {
                            ((ServerLevel) this.level()).sendParticles(ModParticles.AIR_CRACKLE,
                                    this.getX(), this.getY(), this.getZ(),
                                    0, 0, 0, 0, 0);
                        }
                    }
                }
            }
        }
    }
    public static final byte
            SPTHROW = 1,
            TWTHROW = 2,
            SOFTTHROW = 3,
            SPINTHROW = 4,
            STAND_DAMAGE = 5,
            BRIDGETHROW = 6,
            GETHROW = 7,
            GERTHROW = 8;
    public static boolean throwAnObject(LivingEntity thrower, boolean canSnipe, ItemStack item, float getShotAccuracy,
                                     float getBundleAccuracy,
                                     float getThrowAngle1, float getThrowAngle2, float getThrowAngle3,
                                     boolean getCanPlace, byte styleType, float xRot, float yRot,Vec3 pos,
                                        boolean playSounds, float mult, boolean canGiveYouItem){
        // all these throwable object things create a new entity that ISN'T a ThrownObjectEntity
        // I need to disable the special interactions for GE so that it can actually transform thrown stuff into mobs later
        if (styleType != GETHROW && styleType != GERTHROW) {
            if (item.getItem() instanceof ThrowablePotionItem) {
                ThrownPotion $$4 = new ThrownPotion(thrower.level(), thrower);
                $$4.setPos(pos);
                $$4.setItem(item);
                $$4.shootFromRotation(thrower, xRot, yRot, -3.0F, 1.4F * mult, getShotAccuracy);
                thrower.level().addFreshEntity($$4);
                if (playSounds) {
                    thrower.level().playSound(null, $$4, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else if (item.getItem() instanceof SnowballItem) {
                Snowball $$4 = new Snowball(thrower.level(), thrower);
                $$4.setPos(pos);
                $$4.setItem(item);
                $$4.shootFromRotation(thrower, xRot, yRot, -3.0F, 2F * mult, getShotAccuracy);
                thrower.level().addFreshEntity($$4);
                if (playSounds) {
                    thrower.level().playSound(null, $$4, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else if (item.is(ModItems.KNIFE)) {
                KnifeEntity $$7 = new KnifeEntity(thrower.level(), thrower, item);
                $$7.setPos(pos);
                $$7.shootFromRotation(thrower, xRot, yRot, getThrowAngle3, 2.4F * mult, getShotAccuracy);

                if (canSnipe) {
                    ((ISuperThrownAbstractArrow) $$7).roundabout$starThrowInit();
                }
                thrower.level().addFreshEntity($$7);
                if (playSounds) {
                    thrower.level().playSound(null, $$7, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else if (item.is(ModItems.KNIFE_BUNDLE)) {
                for (int i = 0; i < 4; i++) {
                    KnifeEntity $$7 = new KnifeEntity(thrower.level(), thrower, item);
                    $$7.shootFromRotationWithVariance(thrower, xRot, yRot, -3.0F, 2.4F * mult, getBundleAccuracy);
                    $$7.setPos(pos);
                    thrower.level().addFreshEntity($$7);
                    if (i == 0) {
                        if (playSounds) {
                            thrower.level().playSound(null, $$7, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                        }
                    }
                }
            } else if (item.is(ModItems.GASOLINE_CAN)) {
                if (thrower instanceof Player PE && ((Player) thrower).getCooldowns().isOnCooldown(item.getItem())) {
                    return false;
                } else {
                    GasolineCanEntity $$7 = new GasolineCanEntity(thrower, thrower.level());
                    $$7.shootFromRotation(thrower, xRot, yRot, -3.0F, 1.5F * mult, getShotAccuracy);
                    $$7.setPos(pos);
                    if (canSnipe) {
                        $$7.starThrowInit();
                    }
                    thrower.level().addFreshEntity($$7);
                    if (playSounds) {
                        thrower.level().playSound(null, $$7, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                    }
                }
            } else if (item.is(ModItems.MATCH)) {
                MatchEntity $$7 = new MatchEntity(thrower, thrower.level());
                $$7.shootFromRotation(thrower, xRot, yRot, getThrowAngle3, 2.5F * mult, getShotAccuracy);
                $$7.setPos(pos);
                if (canSnipe) {
                    $$7.starThrowInit();
                }
                thrower.level().addFreshEntity($$7);
                if (playSounds) {
                    thrower.level().playSound(null, $$7, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else if (item.is(ModItems.MATCH_BUNDLE)) {
                for (int i = 0; i < 4; i++) {
                    MatchEntity $$7 = new MatchEntity(thrower, thrower.level());
                    $$7.shootFromRotationWithVariance(thrower, xRot, yRot, -3.0F, 2.5F * mult, getBundleAccuracy);
                    $$7.setPos(pos);
                    thrower.level().addFreshEntity($$7);
                    if (i == 0) {
                        if (playSounds) {
                            thrower.level().playSound(null, $$7, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                        }
                    }
                }
            } else if ((item.getItem() instanceof StandArrowItem && !(item.getDamageValue() >= item.getMaxDamage())) ||
                    item.getItem() instanceof WorthyArrowItem) {
                StandArrowEntity $$4 = new StandArrowEntity(thrower.level(), thrower, item);
                $$4.setPos(pos);
                $$4.shootFromRotation(thrower, xRot, yRot, 0F, 3F * mult, getShotAccuracy);
                thrower.level().addFreshEntity($$4);
                if (playSounds) {
                    thrower.level().playSound(null, $$4, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else if (item.getItem() instanceof EggItem) {
                ThrownEgg $$4 = new ThrownEgg(thrower.level(), thrower);
                $$4.setPos(pos);
                $$4.setItem(item);
                $$4.shootFromRotation(thrower, xRot, yRot, -3.0F, 2F * mult, getShotAccuracy);
                thrower.level().addFreshEntity($$4);
                if (playSounds) {
                    thrower.level().playSound(null, $$4, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else if (item.getItem() instanceof ExperienceBottleItem) {
                ThrownExperienceBottle $$4 = new ThrownExperienceBottle(thrower.level(), thrower);
                $$4.setPos(pos);
                $$4.setItem(item);
                $$4.shootFromRotation(thrower, xRot, yRot, -3.0F, 2F * mult, getShotAccuracy);
                thrower.level().addFreshEntity($$4);
                if (playSounds) {
                    thrower.level().playSound(null, $$4, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else if (item.getItem() instanceof EnderpearlItem) {
                ThrownEnderpearl $$4 = new ThrownEnderpearl(thrower.level(), thrower);
                $$4.setPos(pos);
                if (thrower instanceof Player PE && ((Player) thrower).getCooldowns().isOnCooldown(item.getItem())) {
                    return false;
                } else {
                    if (thrower instanceof Player PE) {
                        PE.getCooldowns().addCooldown(item.getItem(), 20);
                    }
                    $$4.shootFromRotation(thrower, xRot, yRot, -0F, 1.8F * mult, getShotAccuracy);
                    thrower.level().addFreshEntity($$4);
                    if (playSounds) {
                        thrower.level().playSound(null, $$4, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                    }
                }
            } else if (item.getItem() instanceof ArrowItem && !(item.getItem() instanceof RoundaboutArrowItem)) {
                ArrowItem $$10 = (ArrowItem) item.getItem();
                AbstractArrow $$11 = $$10.createArrow(thrower.level(), item, thrower);
                $$11.setPos(pos);
                $$11.shootFromRotation(thrower, xRot, yRot, 0.0F, 3.0F * mult, getShotAccuracy);
                $$11.setCritArrow(true);
                StandEntity standEntity = ((StandUser) thrower).roundabout$getStand();
                if (standEntity != null && (styleType == SPTHROW || styleType == TWTHROW)) {
                    if (!standEntity.canAcquireHeldItem) {
                        $$11.pickup = AbstractArrow.Pickup.DISALLOWED;
                    }
                }

                if (!canGiveYouItem) {
                    $$11.pickup = AbstractArrow.Pickup.DISALLOWED;
                }

                if (canSnipe) {
                    ((ISuperThrownAbstractArrow) $$11).roundabout$starThrowInit();
                }
                thrower.level().addFreshEntity($$11);
                if (playSounds) {
                    thrower.level().playSound(null, $$11, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else if (item.is(Items.TRIDENT)) {
                if (!item.hurt(1, thrower.level().getRandom(), null)) {
                    ThrownTrident $$7 = new ThrownTrident(thrower.level(), thrower, item);
                    $$7.setPos(pos);
                    $$7.shootFromRotation(thrower, xRot, yRot, 0.0F, 3.0F * mult, getShotAccuracy);
                    if (canSnipe) {
                        ((ISuperThrownAbstractArrow) $$7).roundabout$starThrowInit2();
                    }
                    thrower.level().addFreshEntity($$7);
                    if (playSounds) {
                        thrower.level().playSound(null, $$7, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                    }
                }
            } else if (item.getItem() instanceof HarpoonItem) {
                if (!item.hurt(1, thrower.level().getRandom(), null)) {
                    HarpoonEntity $$7 = new HarpoonEntity(thrower.level(), thrower, item);
                    $$7.setPos(pos);
                    $$7.shootFromRotation(thrower, xRot, yRot, 0.0F, 3.0F * mult, getShotAccuracy);
                    if (canSnipe) {
                        ((ISuperThrownAbstractArrow) $$7).roundabout$starThrowInit2();
                    }
                    if ((styleType == SPTHROW || styleType == TWTHROW)) {
                        $$7.isThrown = true;
                    }
                    thrower.level().addFreshEntity($$7);
                    if (playSounds) {
                        thrower.level().playSound(null, $$7, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                    }
                }
            } else if (item.is(ModItems.BANANA_PEEL)) {
                if (thrower instanceof Player PE && PE.getCooldowns().isOnCooldown(item.getItem())) {
                    return false;
                }
                BananaPeelEntity $$7 = new BananaPeelEntity(thrower, thrower.level());
                $$7.setThrown(true);
                $$7.setPos(pos);
                if (thrower instanceof Player PE) {
                    PE.getCooldowns().addCooldown(ModItems.BANANA_PEEL, 10);
                }
                $$7.shootFromRotation(thrower, xRot, yRot, 0.0F, 3.0F * mult, getShotAccuracy);
                thrower.level().addFreshEntity($$7);
                if (playSounds) {
                    thrower.level().playSound(null, $$7, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            } else {
                boolean canPlace = getCanPlace;
                ThrownObjectEntity thrownBlockOrItem = new ThrownObjectEntity(thrower, thrower.level(), item, canPlace);
                thrownBlockOrItem.setPos(pos);

                thrownBlockOrItem.shootFromRotation(thrower, xRot,
                        yRot, getThrowAngle1, 1.7F*mult, getThrowAngle2);
                if (canSnipe){
                    thrownBlockOrItem.starThrowInit();
                }
                thrownBlockOrItem.setStyle(styleType);
                PowersGoldExperience.transferTreeImbueToProjectile(thrower.level(), item, thrownBlockOrItem);
                thrower.level().addFreshEntity(thrownBlockOrItem);

                if (playSounds) {
                    if (item.is(Items.IRON_NUGGET) || item.is(Items.GOLD_NUGGET) || item.is(Items.DIAMOND) || item.is(Items.FLINT) || item.is(ModItems.SNUBNOSE_AMMO) || item.is(ModItems.TOMMY_AMMO)
                            || item.is(ModItems.SNIPER_AMMO)) {
                        thrower.level().playSound(null, thrownBlockOrItem, ModSounds.BALL_BEARING_SHOT_EVENT, SoundSource.PLAYERS, 1.0F, 1F);
                    } else {
                        thrower.level().playSound(null, thrownBlockOrItem, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                    }
                }
            }
        }
        // gold experience normal item throw stuff
        else {
            boolean canPlace = getCanPlace;
            ThrownObjectEntity thrownBlockOrItem = new ThrownObjectEntity(thrower, thrower.level(), item, canPlace);
            thrownBlockOrItem.setPos(pos);

            thrownBlockOrItem.shootFromRotation(thrower, xRot,
                    yRot, getThrowAngle1, 1.7F*mult, getThrowAngle2);
            if (canSnipe){
                thrownBlockOrItem.starThrowInit();
            }
            thrownBlockOrItem.setStyle(styleType);
            PowersGoldExperience.transferTreeImbueToProjectile(thrower.level(), item, thrownBlockOrItem);
            thrower.level().addFreshEntity(thrownBlockOrItem);

            if (playSounds) {
                if (item.is(Items.IRON_NUGGET) || item.is(Items.GOLD_NUGGET) || item.is(Items.DIAMOND) || item.is(Items.FLINT) || item.is(ModItems.SNUBNOSE_AMMO) || item.is(ModItems.TOMMY_AMMO)
                        || item.is(ModItems.SNIPER_AMMO)) {
                    thrower.level().playSound(null, thrownBlockOrItem, ModSounds.BALL_BEARING_SHOT_EVENT, SoundSource.PLAYERS, 1.0F, 1F);
                } else {
                    thrower.level().playSound(null, thrownBlockOrItem, getThrowNoise(styleType), SoundSource.PLAYERS, 1.0F, 1.3F);
                }
            }
        }
        return true;
    }


    @Override
    public void addAdditionalSaveData(CompoundTag $$0){
        $$0.putBoolean("roundabout.AcquireHeldItem",places);
        $$0.putByte("roundabout.style",getStyle());
        CompoundTag compoundtag = new CompoundTag();
        $$0.put("roundabout.HeldItem",this.getItem().save(compoundtag));
        super.addAdditionalSaveData($$0);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0){
        this.places = $$0.getBoolean("roundabout.AcquireHeldItem");
        setStyle($$0.getByte("roundabout.style"));
        CompoundTag compoundtag = $$0.getCompound("roundabout.HeldItem");
        ItemStack itemstack = ItemStack.of(compoundtag);
        this.setItem(itemstack);
        super.readAdditionalSaveData($$0);
    }

    @Override
    protected void defineSynchedData() {
        if (!this.getEntityData().hasItem(ROUNDABOUT$SUPER_THROWN)) {
            super.defineSynchedData();
            this.getEntityData().define(ROUNDABOUT$SUPER_THROWN, false);
            this.getEntityData().define(ROUNDABOUT$STYLE, (byte)0);
        }
    }
    public boolean getSuperThrow() {
        return this.getEntityData().get(ROUNDABOUT$SUPER_THROWN);
    }
    public byte getStyle() {
        return this.getEntityData().get(ROUNDABOUT$STYLE);
    }
    public void setStyle(byte style) {
        this.getEntityData().set(ROUNDABOUT$STYLE,style);
    }
    @Override
    protected Item getDefaultItem() {
        return Items.AIR;
    }

    @Override
    protected float getGravity() {
        if (getSuperThrow()){
            return 0;
        } else {
            return 0.03F;
        }
    }
    Direction tempDirection = Direction.UP;

    public boolean tryHitBlock(BlockHitResult $$0, BlockPos pos, BlockState state){

        try {
            if (this.getItem().getItem() instanceof BlockItem BE && BE.getBlock() instanceof SnowLayerBlock) {
                return false;
            }
        if (((state.isAir() || state.canBeReplaced()) && (this.getOwner() != null && !((this.getOwner() instanceof Player &&
                (((Player) this.getOwner()).blockActionRestricted(this.getOwner().level(), pos, ((ServerPlayer)
                        this.getOwner()).gameMode.getGameModeForPlayer()))) ||
                !this.getOwner().level().mayInteract(((Player) this.getOwner()), pos))))){

            if (this.getItem().getItem() instanceof BlockItem) {
                Direction direction = this.getDirection();
                if (direction.getAxis() == Direction.Axis.X){
                    direction = direction.getOpposite();
                }
                if (((BlockItem) this.getItem().getItem()).getBlock() instanceof RotatedPillarBlock){
                    direction = $$0.getDirection();
                }

                try {
                    if (getOwner() instanceof Player PE){
                        if(MainUtil.canPlaceOnClaimOb(PE,$$0)) {
                            if (((BlockItem) this.getItem().getItem()).place(new SafePlaceContext(this.level(), PE,
                                    pos,
                                    direction, this.getItem(),
                                    direction)) != InteractionResult.FAIL) {
                                this.tempDirection = direction;
                                return true;
                            }
                        }
                    } else {
                        if (((BlockItem)this.getItem().getItem()).place(new DirectionalPlaceContext(this.level(),
                                pos,
                                direction, this.getItem(),
                                direction)) != InteractionResult.FAIL){
                            this.tempDirection = direction;
                            return true;
                        } else {
                            if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.banDirectionalBlockPlacingFailure){
                                return true;
                            }
                        }
                    }
                } catch(Exception e) {
                    //put shader debug stuff here
                    Roundabout.LOGGER.info("Mod does not make a safe null check for players, report to devs who made blocks");
                }
            }

        }
        } catch(Exception e) {
            //put shader debug stuff here
            Roundabout.LOGGER.info("Mod does not make a safe null check for players, report to devs who made blocks");
        }
        return false;
    }

    //@SuppressWarnings("deprecation")
    @Override
    protected void onHitBlock(BlockHitResult $$0) {
        boolean hadTreeImbue = ((IGEProjectile) this).roundabout$hasGETreeImbue();
        boolean treeGrew = hadTreeImbue && PowersGoldExperience.applyTreeImbueOnBlockHit(this, $$0);
        super.onHitBlock($$0);


        if (!this.level().isClientSide) {
            if (hadTreeImbue) {
                if (!this.getItem().isEmpty()) {
                    dropItem($$0.getBlockPos().relative($$0.getDirection()));
                }
                this.discard();
                return;
            }
            if (!this.getItem().isEmpty()) {
                // gold experience transformation thing
                if (tryTransformIntoLifeform($$0)) {
                    return;
                }

                BlockPos pos = $$0.getBlockPos().relative($$0.getDirection());
                BlockState state = this.level().getBlockState(pos);
                if (this.getItem().getItem() instanceof BlockItem bs && !(bs instanceof SolidBucketItem)) {
                    if (this.places) {
                        if (tryHitBlock($$0, pos, state)) {
                        } else if (tryHitBlock($$0, pos.relative(this.tempDirection), state)) {
                        } else if (tryHitBlock($$0, pos.above(), state)) {
                        } else {
                            dropItem(pos);
                        }
                    } else {
                        if (this.getItem().getItem() instanceof BlockItem){
                            Block blkk = (((BlockItem) this.getItem().getItem()).getBlock());
                            this.playSound(blkk.defaultBlockState().getSoundType().getBreakSound(), 1.0F, 0.9F);
                            blockBreakParticles(blkk,
                                    new Vec3(pos.getX()+0.5,
                                            pos.getY()+0.5,
                                            pos.getZ()+0.5));
                        }
                    }
                } else if (this.getItem().is(Items.BRICK) || this.getItem().is(Items.NETHER_BRICK)) {
                    Block blkk = this.level().getBlockState($$0.getBlockPos()).getBlock();
                    if (this.places && (blkk instanceof AbstractGlassBlock || blkk instanceof StainedGlassPaneBlock
                            || blkk.defaultBlockState().is(Blocks.GLASS_PANE))){
                        if (this.level().removeBlock($$0.getBlockPos(),false)){
                            blockBreakParticles(blkk,
                                    new Vec3($$0.getBlockPos().getX()+0.5,
                                            $$0.getBlockPos().getY()+0.5,
                                            $$0.getBlockPos().getZ()+0.5));
                            this.playSound(blkk.defaultBlockState().getSoundType().getBreakSound(), 1.0F, 0.9F);
                            return;
                        }
                    } else {
                        dropItem(pos);
                    }
                } else if (this.getItem().getItem() instanceof BoneMealItem) {
                    if (this.places && useBonemeal(this.getItem(), $$0)){
                    } else {
                        dropItem(pos);
                    }
                } else if (this.getItem().getItem() instanceof HangingEntityItem he) {
                    if (this.places && $$0.getDirection().getAxis().isHorizontal() && he.useOn(new DirectionalPlaceContext(this.level(),
                                $$0.getBlockPos(),
                                $$0.getDirection(), this.getItem(),
                                $$0.getDirection())) != InteractionResult.FAIL){
                    } else {
                        dropItem(pos);
                    }
                } else if (this.getItem().getItem() instanceof SpawnEggItem se) {
                    if (this.places && se.useOn(new DirectionalPlaceContext(this.level(),
                            $$0.getBlockPos(),
                            $$0.getDirection(), this.getItem(),
                            $$0.getDirection())) != InteractionResult.FAIL) {
                    } else {
                        dropItem(pos);
                    }
                } else if (this.getItem().getItem() instanceof RecordItem se) {
                    BlockEntity blke = this.level().getBlockEntity($$0.getBlockPos());
                    if (blke instanceof JukeboxBlockEntity je && je.getFirstItem().isEmpty()) {
                        je.setItem(0,this.getItem());
                    } else if (blke instanceof StereoBlockEntity je && je.getFirstItem().isEmpty()) {
                        je.setItem(0,this.getItem());
                    } else {
                        dropItem(pos);
                    }
                } else if (this.getStyle() == BRIDGETHROW && this.getOwner() instanceof Player P) {
                    bridgePlace($$0,P);
                } else {
                    dropItem(pos);
                }
            }
        }
        if (!this.level().isClientSide() || !(this.getItem().is(Items.BRICK) || this.getItem().is(Items.NETHER_BRICK))) {
            this.discard();
        }

    }

private void bridgePlace(BlockHitResult $$0,Player P) {
        Direction dir = $$0.getDirection();
        BlockPos origin = $$0.getBlockPos().relative(dir);
        if (!dir.equals(Direction.UP) && !dir.equals(Direction.DOWN) && this.level().getBlockState(origin).isAir()) {
            int length = 0;
            for(int i=1;i<=ClimbingWireBlock.DISTANCE;i++) {
                if (!this.level().getBlockState(origin.relative(dir,i)).isAir()) {
                    length = i+1;
                    origin = $$0.getBlockPos();
                    break;
                }
            }
            if (length == 0) {
                origin = $$0.getBlockPos().relative(dir);
                dir = Direction.DOWN;
                for(int i=1;i<=ClimbingWireBlock.DISTANCE;i++) {
                    length = i;
                    if (!this.level().getBlockState(origin.relative(dir,i)).isAir()) {
                        break;
                    }
                }
            }
            for (int i = 0; i < length; i++) {
                BlockPos pos = origin.relative(dir, i);

                if (this.level().getBlockState(pos).canBeReplaced()) {
                    this.level().setBlockAndUpdate(pos,
                            ModBlocks.CLIMBING_WIRE.defaultBlockState()
                                    .setValue(ClimbingWireBlock.OPEN, dir == Direction.DOWN)
                                    .setValue(HorizontalDirectionalBlock.FACING, $$0.getDirection())
                    );
                }

                Vec3 center = pos.getCenter();
                ((ServerLevel) this.level()).sendParticles(
                        new BlockParticleOption(ParticleTypes.BLOCK, Blocks.IRON_BLOCK.defaultBlockState()),
                        center.x,
                        center.y,
                        center.z,
                        5, 0.0, 0, 0.0, 0.5
                );
            }

        }
    }

    public int heat = 0;
    public float standDamageMob = 0;
    public float standDamagePlayer = 0;
    public void dropItem(BlockPos pos){
        ItemEntity $$4 = new ItemEntity(this.level(), pos.getX() + 0.5F,
                pos.getY() + 0.25F, pos.getZ() + 0.5F,
                this.getItem());
        $$4.setPickUpDelay(40);
        $$4.setThrower(this.getUUID());
        $$4.setDeltaMovement(Math.random() * 0.1F - 0.05F, 0.2F, Math.random() * 0.18F - 0.05F);
        this.level().addFreshEntity($$4);
    }

    public float getDamage(Entity ent){
        if (getStyle() == STAND_DAMAGE){
            if (ent instanceof Player){
                return standDamagePlayer;
            } if (ent instanceof Mob){
                return standDamageMob;
            }
        }
        float damage = 1;
        if (this.getItem().getItem() instanceof BlockItem){
            float DT =((BlockItem)this.getItem().getItem()).getBlock().defaultDestroyTime();
            if ((((BlockItem) this.getItem().getItem()).getBlock()) instanceof AbstractGlassBlock ||
                    (((BlockItem) this.getItem().getItem()).getBlock()) instanceof StainedGlassPaneBlock ||
                    this.getItem().is(Items.GLASS_PANE)) {
                damage = 12;
            } else if ((((BlockItem) this.getItem().getItem()).getBlock()) instanceof CactusBlock) {
                damage = 10;
            } else if ((((BlockItem) this.getItem().getItem()).getBlock()) instanceof AnvilBlock) {
                damage = 20.5F;
            } else if ((((BlockItem) this.getItem().getItem()).getBlock()) instanceof WebBlock) {
                damage = 1F;
            } else if ((((BlockItem) this.getItem().getItem()).getBlock()) instanceof StreetSignBlock) {
                damage = 18F;
            } else if (DT <= 0.4) {
                damage = 1;
            } else if (DT <= 1){
                damage = 4;
            } else if (DT <= 1.5){
                damage = 8;
            } else if (DT <= 2){
                damage = 10;
            } else if (DT <= 3){
                damage = 11;
            } else if (DT <= 5){
                damage = 12;
            } else if (DT <= 10){
                damage = 14;
            } else if (DT <= 25){
                damage = 15;
            } else {
                damage = 17;
            }
                    //stone = 2 seconds, obsidian = 50 seconds, dirt = 0.5 seconds
        } else {
            boolean enchant = false;
            if (this.getItem().getItem() instanceof SwordItem){
                damage = (float) (5+ (((SwordItem)this.getItem().getItem()).getDamage()*1.5));
                enchant = true;
            } else if (this.getItem().getItem() instanceof DiggerItem){
                damage = (float) (5+ (((DiggerItem)this.getItem().getItem()).getAttackDamage()*1.5));
                enchant = true;
            } else if (this.getItem().getItem() instanceof GlaiveItem){
                damage = (float) (5+ (((GlaiveItem)this.getItem().getItem()).getDamage()*1.5));
                enchant = true;
            } else if (this.getItem().is(Items.IRON_NUGGET)){
                damage = 10;
            } else if (this.getItem().is(ModItems.SNIPER_AMMO)){
                damage = 7;
            } else if (this.getItem().is(ModItems.SNUBNOSE_AMMO)){
                damage = 6;
            } else if (this.getItem().is(ModItems.TOMMY_AMMO)){
                damage = 3;
            } else if (this.getItem().is(Items.PRISMARINE_SHARD)){
                damage = 7;
            } else if (this.getItem().is(Items.BRICK)){
                damage = 6;
            } else if (this.getItem().is(Items.IRON_INGOT)){
                damage = 10;
            } else if (this.getItem().is(Items.DIAMOND)){
                damage = 11;
            } else if (this.getItem().is(Items.GOLD_NUGGET)){
                damage = 6;
            } else if (this.getItem().is(Items.GOLD_INGOT)){
                damage = 6;
            } else if (this.getItem().is(Items.COAL)){
                damage = 3;
            } else if (this.getItem().is(Items.FLINT)){
                damage = 5;
            } else if (this.getItem().is(Items.COPPER_INGOT)){
                damage = 5;
            } else if (this.getItem().is(Items.AMETHYST_SHARD)){
                damage = 7;
            }
            if (enchant){
                if (ent instanceof LivingEntity){
                    damage+= EnchantmentHelper.getDamageBonus(this.getItem(), ((LivingEntity)ent).getMobType());
                } else {
                    damage+= EnchantmentHelper.getDamageBonus(this.getItem(), MobType.UNDEFINED);
                }
            }
        }
        if (getStyle() == SOFTTHROW){
            damage*= (float) (ClientNetworking.getAppropriateConfig().softAndWetSettings.bubbleLaunchedObjectMultiplier*0.01);
            damage*= 0.75F;
        } else if (getStyle() == SPTHROW){
            damage*= (float) (ClientNetworking.getAppropriateConfig().generalStandSettings.standThrownObjectMultiplier *0.01);
            damage*= 1.05F;
        } else if (getStyle() == TWTHROW){
            damage*= (float) (ClientNetworking.getAppropriateConfig().generalStandSettings.standThrownObjectMultiplier *0.01);
            damage*= 0.9F;
        } else if (getStyle() == SPINTHROW) {
            damage*= (float) (ClientNetworking.getAppropriateConfig().generalStandSettings.standThrownObjectMultiplier *0.01);// make this spinThrowObjectMultiplier
            damage*= 0.75F;
        } else if (getStyle() == GETHROW) {
            damage*= (float) (ClientNetworking.getAppropriateConfig().generalStandSettings.standThrownObjectMultiplier *0.01);
            damage*= 0.65F;
        } else if (getStyle() == GERTHROW) {
            // setting damage here makes it so that useless items also hit like a truck
            damage = Math.max(damage, 6.0F);
            damage *= (float) (ClientNetworking.getAppropriateConfig().generalStandSettings.standThrownObjectMultiplier * 0.01);
            damage *= 1.25F;
        } else {
            damage*= (float) (ClientNetworking.getAppropriateConfig().generalStandSettings.standThrownObjectMultiplier *0.01);
        }
        return damage;
    }

    public void blockBreakParticles(Block block, Vec3 pos){
        if (!this.level().isClientSide()) {
            ((ServerLevel) this.level()).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK,
                            block.defaultBlockState()),
                    pos.x, pos.y, pos.z,
                    100, 0, 0, 0, 0.5);
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult $$0) {
        if ($$0.getEntity().level().isClientSide()){
            return;
        }

        boolean hadTreeImbue = ((IGEProjectile) this).roundabout$hasGETreeImbue();
        if (hadTreeImbue) {
            PowersGoldExperience.applyTreeImbueOnProjectileHit(this, $$0.getEntity());
        }

        boolean isGEThrow = this.getStyle() == GETHROW || this.getStyle() == GERTHROW;

        if (!isGEThrow && handleDiscImpact($$0)) return;
        if (getStyle() == STAND_DAMAGE){
            if ($$0.getEntity() instanceof BlockWallEntity bwe && bwe.isWhiteAlbumWall){
                return;
            }
        }
        Entity $$1 = $$0.getEntity();
        if ($$1 instanceof LivingEntity LE){
            if (((StandUser)LE).roundabout$getStandPowers().dealWithProjectile(this,$$0)){
                this.discard();
                return;
            } else if (((StandUser)LE).roundabout$getStandPowers().dealWithProjectileNoDiscard(this,$$0)){
                return;
            }
        } else if ($$1 instanceof SoftAndWetPlunderBubbleEntity){
            return;
        } else if ($$1 instanceof GentlyWeepsEntity gwe){
            GentlyWeepsEntity.dealWithProjectile(this,gwe);
            return;
        }

        Entity $$4 = this.getOwner();

        DamageSource $$5 = ModDamageTypes.of($$1.level(), ModDamageTypes.THROWN_OBJECT, $$4);

        Vec3 DM = $$1.getDeltaMovement();

        ItemStack ist = this.getItem();

        boolean fire = false;
        boolean onFire = $$1.isOnFire();
        if (!this.getItem().isEmpty()) {
            int ench = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.FIRE_ASPECT, this.getItem());
            if (ench >= 1) {
                $$1.setSecondsOnFire((ench) * 4);
                fire = true;
            } else if (this.getItem().getItem() instanceof FlintAndSteelItem
                    || this.getItem().is(Items.MAGMA_BLOCK)
                    || this.getItem().is(Items.CAMPFIRE)
                    || this.getItem().getItem() instanceof FireChargeItem) {
                $$1.setSecondsOnFire(4);
                fire = true;
            } else if (this.getItem().is(Items.LAVA_BUCKET)) {
                $$1.setSecondsOnFire(8);
                fire = true;
            }
        }
        if (this.getStyle() == BRIDGETHROW && this.getOwner() != null && $$1.hurt($$5,this.getDamage($$1))) {
            if ($$1 instanceof LivingEntity LE) {
                LE.addEffect(new MobEffectInstance(ModEffects.CRIPPLED,1000,0));
            }
        } else if (getStyle() == STAND_DAMAGE && this.getOwner() != null &&
                DamageHandler.StandDamageEntity($$1,this.getDamage($$1),this.getOwner())) {
            if ($$1.getType() == EntityType.ENDERMAN) {
                return;
            }
            if (this.getItem().getItem() instanceof BlockItem){
                Vec3 pos = getPosition(1);
                Block blkk = (((BlockItem) this.getItem().getItem()).getBlock());
                this.playSound(blkk.defaultBlockState().getSoundType().getBreakSound(), 1.0F, 0.9F);
                blockBreakParticles(blkk,
                        new Vec3(pos.x+0.5,
                                pos.y+0.5,
                                pos.z+0.5));
            }
            if ($$1 instanceof LivingEntity LE && this.getOwner() != null) {
                LE.setLastHurtMob(this.getOwner());
                if (heat != 0){
                    HeatUtil.addHeat(LE,heat);
                }
            }
        } else if (!isGEThrow && this.getItem().getItem() instanceof NameTagItem) {
            if ($$1 instanceof LivingEntity && !this.useNametag(this.getItem(), ((LivingEntity) $$1))){
                this.dropItem($$1.getOnPos());
            }
        } else if (!isGEThrow && this.getItem().getItem() instanceof StandDiscItem SD) {
            if (this.places && $$1 instanceof LivingEntity LE && MainUtil.canGrantStand(LE) &&
            SD.standPowers.isWorthinessType(LE)){
                ((StandUser) LE).roundabout$setStandDisc(this.getItem());
                ((StandUser) LE).roundabout$summonStand($$1.level(),true,true);
            } else {
                this.dropItem($$1.getOnPos());
            }
        } else if (!isGEThrow && this.getItem().getItem() instanceof DyeItem && $$1 instanceof LivingEntity) {
            if (!this.useDye(this.getItem(), ((LivingEntity) $$1))){
                this.dropItem($$1.getOnPos());
            }
        } else if (!isGEThrow && this.getItem().getItem() instanceof MaskItem && $$1 instanceof Player pe) {
            if (ClientNetworking.getAppropriateConfig().itemSettings.canThrowVisagesOntoOtherPlayers && ((IPlayerEntity)pe).roundabout$getMaskInventory().getItem(0).isEmpty()) {
                ((IPlayerEntity) pe).roundabout$getMaskInventory().setItem(0, this.getItem().copy());
            } else if (ClientNetworking.getAppropriateConfig().itemSettings.canThrowVisagesOntoOtherPlayers && ((IPlayerEntity)pe).roundabout$getMaskInventory().getItem(1).isEmpty()){
                ((IPlayerEntity)pe).roundabout$getMaskInventory().setItem(1,this.getItem().copy());
            } else {
                this.dropItem($$1.getOnPos());
            }
        } else if (!isGEThrow && this.getItem().getItem() instanceof SaddleItem && $$1 instanceof LivingEntity) {
            if (!this.useSaddle(this.getItem(), ((LivingEntity) $$1))){
                this.dropItem($$1.getOnPos());
            }
        } else if (!isGEThrow && this.getItem().getItem() instanceof LeadItem && $$1 instanceof Mob) {
            if (!this.useLeash(this.getItem(), ((Mob) $$1))){
                this.dropItem($$1.getOnPos());
            }
        } else if ($$1.hurt($$5, this.getDamage($$1))) {
            if ($$1.getType() == EntityType.ENDERMAN) {
                return;
            }

            if ($$1 instanceof LivingEntity LE && this.getOwner() != null) {
                LE.setLastHurtMob(this.getOwner());
            }
            if (!this.getItem().isEmpty()) {

                if ($$1 instanceof LivingEntity L){

                    if (this.getOwner() instanceof Player PE){
                        ((StandUser)PE).roundabout$getStandPowers().addEXP(1);
                    }

                    if (this.getItem().is(Items.COBWEB)) {
                        L.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 0), this);
                    }
                    if (this.getItem().is(Items.PUFFERFISH)) {
                        L.addEffect(new MobEffectInstance(MobEffects.POISON, 200, 0), this);
                    }
                    if (this.getItem().is(Items.WITHER_ROSE)) {
                        L.addEffect(new MobEffectInstance(MobEffects.WITHER, 200, 0), this);
                    }
                    if (this.getItem().is(ModItems.GASOLINE_BUCKET)){
                        ((StandUser) L).roundabout$setGasolineTime(((StandUser) L).roundabout$getMaxBucketGasolineTime());
                    }
                }

                if (this.getItem().getItem() instanceof GlaiveItem || this.getItem().getItem() instanceof ScissorItem) {
                    MainUtil.makeBleed($$1, 0, 300, this);
                } else if (this.getItem().is(Items.PRISMARINE_SHARD)
                || this.getItem().is(Items.GLASS_BOTTLE)){
                    MainUtil.makeBleed($$1, 0, 200, this);

                }


                if (this.getItem().getItem() instanceof BlockItem && MainUtil.isThrownBlockItem(this.getItem().getItem())) {
                    Block blk = ((BlockItem) this.getItem().getItem()).getBlock();
                    if (blk instanceof CactusBlock || blk instanceof AbstractGlassBlock ||
                            blk instanceof StainedGlassPaneBlock || blk instanceof BarbedWireBlock
                            || blk instanceof BarbedWireBundleBlock || this.getItem().is(Items.GLASS_PANE)) {
                        MainUtil.makeBleed($$1, 0, 300, this);
                    }

                    SoundEvent SE = (blk).
                            defaultBlockState().getSoundType().getBreakSound();
                    this.playSound(SE, 1.0F, 0.9F);
                    if ($$1 instanceof LivingEntity $$7) {
                        float kb = 0.3f;

                        if (((BlockItem)this.getItem().getItem()).getBlock() instanceof SlimeBlock){
                            kb = 0.8f;
                        }
                        $$7.knockback(kb, this.getX() - $$7.getX(), this.getZ() - $$7.getZ());
                    }
                } else {
                    if ($$1 instanceof LivingEntity $$7) {
                        $$7.knockback(0.15f, this.getX() - $$7.getX(), this.getZ() - $$7.getZ());
                    }
                }
                if (!(ist.getTag() != null && ist.getTag().getBoolean("Unbreakable"))) {
                    ItemStack stack = this.getItem();
                    Item tem = stack.getItem();
                    if (stack.isDamageableItem()
                    ) {
                        if (!(tem instanceof FishingRodItem)
                                && !(tem instanceof LuckyLipstickItem)
                                && !(tem instanceof MemoryChessPieceItem)
                                && !(tem instanceof ExperienceBishopItem)
                            ){
                            if (!isGEThrow) {
                                this.dropItem($$1.getOnPos());
                            }
                        } else {
                            if (!this.getItem().hurt(1, this.level().getRandom(), null) && !isGEThrow) {
                                this.dropItem($$1.getOnPos());
                            }
                        }
                    } else if (this.getItem().getItem() instanceof TieredItem) {
                        if (!isGEThrow) {
                            this.dropItem($$1.getOnPos());
                        }
                    } else if (this.getItem().getItem() instanceof BlockItem) {
                        if(MainUtil.isIndestructibleThrownItem(this.getItem())) {
                            if (!isGEThrow) {
                                this.dropItem($$1.getOnPos());
                            }
                        } else {
                            blockBreakParticles((((BlockItem) this.getItem().getItem()).getBlock()), $$0.getEntity().getPosition(0F).add(0, $$0.getEntity().getEyeHeight(), 0));
                        }
                    } else if(MainUtil.isIndestructibleThrownItem(this.getItem())) {
                        if (!isGEThrow) {
                            this.dropItem($$1.getOnPos());
                        }
                    }
                } else {
                    if (!isGEThrow) {
                        this.dropItem($$1.getOnPos());
                    }
                }
            }
        } else {
            if (fire && !onFire){
                $$1.clearFire();
            }

            if (!this.getItem().isEmpty()) {
                if (this.getItem().getItem() instanceof GlaiveItem || this.getItem().getItem() instanceof AxeItem) {
                    if ($$1 instanceof Player PE) {
                        if (PE.isBlocking() && !((StandUser) PE).roundabout$isGuarding()) {
                            PE.getCooldowns().addCooldown(Items.SHIELD, 100);
                            PE.stopUsingItem();
                            PE.level().broadcastEntityEvent(this, (byte) 30);
                        }
                    }
                }
            }
            if (!isGEThrow) {
                if (this.getItem().getItem() instanceof BlockItem) {
                    if (this.places) {
                        this.dropItem($$1.getOnPos());
                    }
                } else {
                    this.dropItem($$1.getOnPos());
                }
            }
        }
        if (isGEThrow && !hadTreeImbue) {
            if (!tryTransformIntoLifeform($$0.getEntity().position())) {
                this.dropItem($$1.getOnPos());
            }
        }
        this.discard();

    }

    private boolean handleDiscImpact(EntityHitResult hit) {
        ItemStack stack = getItem();
        boolean musicDisc = stack.getItem() instanceof RecordItem && canImplantMusicDisc();
        if (!(stack.getItem() instanceof AbstractBodyDiscItem)
                && !(stack.getItem() instanceof CommandDiscItem)
                && !musicDisc) {
            return false;
        }

        Entity targetEntity = hit.getEntity();
        if (targetEntity instanceof LivingEntity target) {
            if (((StandUser) target).roundabout$getStandPowers().dealWithProjectile(this, hit)) {
                discard();
                return true;
            }
            if (((StandUser) target).roundabout$getStandPowers().dealWithProjectileNoDiscard(this, hit)) {
                return true;
            }
            if (target.isBlocking() && discHitsFront(target)) {
                target.level().broadcastEntityEvent(target, (byte) 29);
                dropItem(target.getOnPos());
                discard();
                return true;
            }
        }

        boolean applied = false;
        if (getOwner() instanceof LivingEntity thrower) {
            if (targetEntity instanceof LivingEntity target && stack.getItem() instanceof AbstractBodyDiscItem disc) {
                applied = disc.implantFromThrow(stack, target, thrower);
            } else if (stack.getItem() instanceof CommandDiscItem commandDisc) {
                applied = commandDisc.applyCommand(targetEntity, thrower, stack);
            } else if (targetEntity instanceof LivingEntity target && musicDisc) {
                applied = MusicDiscController.implant(stack, target, thrower);
            }
        }
        if (!applied) dropItem(targetEntity.getOnPos());
        discard();
        return true;
    }

    private boolean canImplantMusicDisc() {
        return getOwner() instanceof LivingEntity thrower
                && ((StandUser) thrower).roundabout$getStandPowers().canImplantMusicDisc();
    }

    private boolean discHitsFront(LivingEntity target) {
        Vec3 horizontal = new Vec3(getDeltaMovement().x, 0.0D, getDeltaMovement().z);
        if (horizontal.lengthSqr() < 1.0E-7D) {
            Vec3 toTarget = position().vectorTo(target.position());
            horizontal = new Vec3(toTarget.x, 0.0D, toTarget.z);
        }
        return horizontal.lengthSqr() < 1.0E-7D
                || horizontal.normalize().dot(target.getViewVector(1.0F)) < 0.0D;
    }

    public boolean useBonemeal(ItemStack item, BlockHitResult pos){
        Level $$1 = this.level();
        BlockPos $$2 = pos.getBlockPos();
        if (!this.level().getBlockState($$2.above()).isAir()){
            $$2 = $$2.above();
        }
        BlockPos $$3 = $$2.relative(pos.getDirection());
        if (BoneMealItem.growCrop(item, $$1, $$2)) {
            if (!$$1.isClientSide) {
                $$1.levelEvent(1505, $$2, 0);
            }
            return true;
        } else {
            BlockState $$4 = $$1.getBlockState($$2);
            boolean $$5 = $$4.isFaceSturdy($$1, $$2, pos.getDirection());
            if ($$5 && BoneMealItem.growWaterPlant(item, $$1, $$3, pos.getDirection())) {
                if (!$$1.isClientSide) {
                    $$1.levelEvent(1505, $$3, 0);
                }
                return true;
            }
        }
        return false;
    }
    public boolean useLeash(ItemStack stack, Mob entity) {
        if (this.getOwner() != null && this.getOwner() instanceof Player player){
            if (entity.canBeLeashed(player)) {
                entity.setLeashedTo(player, true);
                return true;
            }
        }
        return false;
    }

    public boolean useSaddle(ItemStack $$0, LivingEntity $$2){
        if ($$2 instanceof Saddleable && $$2.isAlive()) {
            Saddleable $$4 = (Saddleable)$$2;
            if (!$$4.isSaddled() && $$4.isSaddleable()) {
                if (!this.level().isClientSide) {
                    $$4.equipSaddle(SoundSource.NEUTRAL);
                    $$2.level().gameEvent($$2, GameEvent.EQUIP, $$2.position());
                    return true;
                }
            }
        }
        return false;
    }
    public boolean useDye(ItemStack stack, LivingEntity entity) {
        if (entity instanceof Sheep $$4 && $$4.isAlive() && !$$4.isSheared() && $$4.getColor() != ((DyeItem) stack.getItem()).getDyeColor()) {
            $$4.level().playSound(null, $$4, SoundEvents.DYE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
            if (!this.level().isClientSide()) {
                $$4.setColor(((DyeItem) stack.getItem()).getDyeColor());
                return true;
            }
        }
        return false;
    }

    public boolean useNametag(ItemStack stack, LivingEntity entity){
        if (stack.hasCustomHoverName() && !(entity instanceof Player)) {
            if (!this.level().isClientSide() && entity.isAlive()) {
                entity.setCustomName(stack.getHoverName());
                if (entity instanceof Mob) {
                    ((Mob) entity).setPersistenceRequired();
                }
                return true;
            }
        }
        return false;
    }

    // GE
    private boolean tryTransformIntoLifeform(Vec3 spawnPos) {
        if ((this.getStyle() == GETHROW || this.getStyle() == GERTHROW) && this.getOwner() instanceof StandUser entity) {
            StandPowers powers = entity.roundabout$getStandPowers();

            if (powers instanceof PowersGoldExperience gePowers) {
                EntityType<?> typeToSpawn = getGELifeformType(gePowers.getSelectedAnimalType());

                if (gePowers.spawnLifeform(typeToSpawn, spawnPos, this.getItem())) {
                    this.discard();
                    return true;
                }
            }
        }
        return false;
    }

    private boolean tryTransformIntoLifeform(BlockHitResult hitResult) {
        if ((this.getStyle() == GETHROW || this.getStyle() == GERTHROW) && this.getOwner() instanceof StandUser entity) {
            StandPowers powers = entity.roundabout$getStandPowers();

            if (powers instanceof PowersGoldExperience gePowers) {
                EntityType<?> typeToSpawn = getGELifeformType(gePowers.getSelectedAnimalType());
                Vec3 safePos = findSafeLifeformSpawnPos(hitResult, typeToSpawn);

                if (gePowers.spawnLifeform(typeToSpawn, safePos, this.getItem())) {
                    this.discard();
                    return true;
                }
            }
        }
        return false;
    }

    private EntityType<?> getGELifeformType(byte selectedAnimal) {
        if (selectedAnimal == AnimalTypes.BAT.id) return ModEntities.GE_BAT;
        if (selectedAnimal == AnimalTypes.BEE.id) return ModEntities.GE_BEE;
        if (selectedAnimal == AnimalTypes.FISH.id) return ModEntities.GE_FISH;
        if (selectedAnimal == AnimalTypes.FOX.id) return ModEntities.GE_FOX;
        if (selectedAnimal == AnimalTypes.SNAKE.id) return ModEntities.GE_SNAKE;
        if (selectedAnimal == AnimalTypes.PIRAHNA.id) return ModEntities.GE_PIRANHA;
        if (selectedAnimal == AnimalTypes.BUTTERFLY.id) return ModEntities.GE_BUTTERFLY;
        return ModEntities.GE_FROG;
    }

    private Vec3 findSafeLifeformSpawnPos(BlockHitResult hitResult, EntityType<?> entityType) {
        Direction face = hitResult.getDirection();
        Vec3 hitLoc = hitResult.getLocation();
        EntityDimensions dims = entityType.getDimensions();
        double halfWidth = dims.width * 0.5D + 0.05D;
        double height = dims.height;

        // basically, all of these checks look for possible places to spawn the mob in, the spawn it there, with a fallback just in case it doesn't find one
        Vec3 candidate = switch (face) {
            case UP -> hitLoc.add(0.0D, 0.02D, 0.0D);
            case DOWN -> hitLoc.add(0.0D, -(height + 0.05D), 0.0D);
            default -> hitLoc.add(
                    face.getStepX() * halfWidth,
                    0.02D,
                    face.getStepZ() * halfWidth
            );
        };
        if (this.level().noCollision(entityType.getAABB(candidate.x, candidate.y, candidate.z))) {
            return candidate;
        }
        BlockPos adjacentPos = hitResult.getBlockPos().relative(face);
        Vec3 blockCenter = new Vec3(adjacentPos.getX() + 0.5D, adjacentPos.getY() + 0.02D, adjacentPos.getZ() + 0.5D);
        if (this.level().noCollision(entityType.getAABB(blockCenter.x, blockCenter.y, blockCenter.z))) {
            return blockCenter;
        }

        BlockPos abovePos = adjacentPos.above();
        Vec3 aboveCenter = new Vec3(abovePos.getX() + 0.5D, abovePos.getY() + 0.02D, abovePos.getZ() + 0.5D);
        if (this.level().noCollision(entityType.getAABB(aboveCenter.x, aboveCenter.y, aboveCenter.z))) {
            return aboveCenter;
        }

        return blockCenter;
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
        Vec3 $$9 = $$0.getDeltaMovement();
        this.setDeltaMovement(this.getDeltaMovement().add($$9.x, $$0.onGround() ? 0.0 : $$9.y, $$9.z));
    }

    private static SoundEvent getThrowNoise(byte styleType) {
        if (styleType == GERTHROW) {
            return ModSounds.GER_BLOCK_THROW_EVENT;
        }
        return ModSounds.BLOCK_THROW_EVENT;
    }
}
