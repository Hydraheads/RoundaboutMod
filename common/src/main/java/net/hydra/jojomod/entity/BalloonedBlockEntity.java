package net.hydra.jojomod.entity;

import com.mojang.logging.LogUtils;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.util.InflationUtil;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityLinkPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.LeadItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.slf4j.Logger;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BalloonedBlockEntity extends BlockWallEntity {
    private static final Logger LOGGER = LogUtils.getLogger();
    public int time;
    public boolean dropItem;
    public boolean tsmove;
    public int timing = -1;
    @Nullable
    private UUID ownerUUID;
    @Nullable
    private Entity cachedOwner;

    public static final String LEASH_TAG = "Leash";
    @Nullable
    public Entity leashHolder;
    @Nullable
    public UUID leashHolderUUID;

    private int delayedLeashHolderId;
    @Nullable
    private CompoundTag leashInfoTag;

    protected static final EntityDataAccessor<BlockPos> DATA_START_POS;
    protected static final EntityDataAccessor<BlockState> DATA_LOOK_AND_BLOCK;
    protected static final EntityDataAccessor<Boolean> DATA_IS_FALLIN;
    protected static final EntityDataAccessor<Integer> DATA_SHOULD_GO_UP;

    public BalloonedBlockEntity(EntityType<? extends BalloonedBlockEntity> $$0, Level $$1) {
        super($$0, $$1);
        this.dropItem = true;
        this.blocksBuilding = true;
    }

    public static final float dimensions = 1F;

    public void setOwner(@Nullable Entity p_37263_) {
        if (p_37263_ != null) {
            this.ownerUUID = p_37263_.getUUID();
            this.cachedOwner = p_37263_;
        }

    }

    @Nullable
    public Entity getOwner() {
        if (this.cachedOwner != null && !this.cachedOwner.isRemoved()) {
            return this.cachedOwner;
        } else if (this.ownerUUID != null && this.level() instanceof ServerLevel) {
            this.cachedOwner = ((ServerLevel)this.level()).getEntity(this.ownerUUID);
            return this.cachedOwner;
        } else {
            return null;
        }
    }

    public BalloonedBlockEntity(Level $$0, double $$1, double $$2, double $$3, BlockState $$4) {
        this(ModEntities.BALLOON_BLOCK, $$0);
        this.setStartState($$4);
        this.setFallin(false);
        this.blocksBuilding = true;
        this.setPos($$1, $$2, $$3);
        this.setDeltaMovement(Vec3.ZERO);
        this.xo = $$1;
        this.yo = $$2;
        this.zo = $$3;
        this.setStartPos(this.blockPosition());
    }

    public void setStartState(BlockState $$0) {
        this.entityData.set(DATA_LOOK_AND_BLOCK, $$0);
    }
    public BlockState getStartState() {
        return (BlockState) this.entityData.get(DATA_LOOK_AND_BLOCK);
    }

    public void setFallin(boolean $$0) {
        this.entityData.set(DATA_IS_FALLIN, $$0);
    }
    public Boolean getisFallin() {
        return this.entityData.get(DATA_IS_FALLIN);
    }

    public void setFloatin(int $$0) {
        this.entityData.set(DATA_SHOULD_GO_UP, $$0);
    }
    public Integer getFloatin() {
        return this.entityData.get(DATA_SHOULD_GO_UP);
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_LOOK_AND_BLOCK,  Blocks.BEDROCK.defaultBlockState());
        this.entityData.define(DATA_IS_FALLIN,  false);
        this.entityData.define(DATA_SHOULD_GO_UP,  43);
    }

    @Override
    public boolean hurt(DamageSource $$0, float damage) {
        if($$0.getEntity() != null){
            if($$0.is(DamageTypes.PLAYER_ATTACK) || $$0.is(DamageTypes.MOB_ATTACK)){
                InflationUtil.addBalloon($$0.getEntity(), 11);
            }
            ItemEntity it = new ItemEntity(level(), this.position().x, this.position().y, this.position().z, this.getBlockState().getBlock().asItem().getDefaultInstance());
            level().addFreshEntity(it);
            discard();
            this.dropLeash(true, true);
            //discardAndCreateBlock();
        }
        return true;
    }



    @Override
    public void breakAndDiscard(){
        level().levelEvent(
                2001,
                getOnPos().above(),
                Block.getId(getBlockState())
        );
        this.dropLeash(true, true);
        discard();
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }


    @Override
    public boolean skipAttackInteraction(Entity $$0) {
        return false;
    }


    public void discardAndCreateBlock(){
        this.dropLeash(true, true);

        if(level().isClientSide()){
            return;
        }
        this.discard();
        FallingBlockEntity.fall(level(), blockPosition(), getBlockState());
    }

    private void bounceUp(Entity p_56404_) {
        Vec3 vec3 = p_56404_.getDeltaMovement();
        if (vec3.y < 0.0D) {
            double d0 = p_56404_ instanceof LivingEntity ? 1.0D : 0.8D;
            p_56404_.setDeltaMovement(vec3.x, -vec3.y * d0, vec3.z);
        }

    }

    @Override
    public void tick() {
       //  System.out.println(getisFallin() + "  " + level());
          super.tick();

            //DELTA MOVEMENT BULLSHIT
            AABB wallBox = this.getBoundingBox();
            if(getFloatin() > 0){
                if(getFloatin() > 2) {
                    if(getFloatin() == 39) {
                        setDeltaMovement(this.getDeltaMovement().x, this.getDeltaMovement().y + 0.1, this.getDeltaMovement().z);
                    }
                } else {
                    if(getFloatin() == 2){
                        setDeltaMovement(this.getDeltaMovement().x, -0.1f, this.getDeltaMovement().z);
                    } else {
                        setDeltaMovement(this.getDeltaMovement().x, 0, this.getDeltaMovement().z);
                    }
                }
                setFloatin(getFloatin() - 1);
            }

            //Mobs move alongside the balloon
            for (LivingEntity mob : level().getEntitiesOfClass(
                    LivingEntity.class,
                    wallBox.expandTowards(0, 0.1, 0))) {

                mob.resetFallDistance();
                if (mob.getBoundingBox().intersects(wallBox)) {
                    // f is for making the riding entities do a small jump when it reaches the top
                    float f = getFloatin() < 7 && getFloatin() > 0 ? 0.25f : 0f;
                    mob.setDeltaMovement(this.getDeltaMovement().x, this.getDeltaMovement().y + f, this.getDeltaMovement().z);
                }
            }

            //In water it raises
            if(isInWater()){
                this.setDeltaMovement(this.getDeltaMovement().x, 0.15, this.getDeltaMovement().z);
            }

            //Slowing down
            if(getFloatin() < 1) {
                this.setDeltaMovement(this.getDeltaMovement().scale(0.95));

                for (LivingEntity mob : level().getEntitiesOfClass(
                        LivingEntity.class,
                        wallBox.inflate(-0.05))) {
                    if (mob.getBoundingBox().intersects(wallBox)) {
                        mob.setDeltaMovement(this.getDeltaMovement().x, this.getDeltaMovement().y + 0.25f, this.getDeltaMovement().z);
                    }
                }
            }

            if(getDeltaMovement().length() < 0.01f){
                setDeltaMovement(Vec3.ZERO);
            }

            //APPARENTELY THE SHULKER MOVEMENT TYPE IS LESS BUGGY LOL
      //  if(!level().isClientSide()) {
            this.move(MoverType.SHULKER_BOX, this.getDeltaMovement());
      //  }


            //END OF MOVEMENT BULLSHIT

            //INFLATING ENTITIES IT TOUCHES
            //TODO: USER SYNCHED DATA, THAT IS IMPORTANT SO THE USER DOESN'T SWELL THEMSELVES

            if(!level().isClientSide()) {
                AABB abbaThis = this.getBoundingBox().expandTowards(1.1, 1.05, 1.1);
                List<LivingEntity> lvent = this.level().getEntitiesOfClass(LivingEntity.class, abbaThis, (livingEntity) -> {
                    return true;
                });
                if (lvent != null && !lvent.isEmpty() && getOwner() != null) {
                    List<LivingEntity> targent = new ArrayList<>(lvent);
                    for (LivingEntity value : lvent) {
                        if (!(value instanceof Mob || value instanceof Player) || value.is(getOwner())) {
                            targent.remove(value);
                        }
                    }
                    lvent = targent;
                }
                LivingEntity lv = this.level().getNearestEntity(lvent,
                        MainUtil.OFFER_TARGER_CONTEXT, null,
                        this.getX(), this.getY(), this.getZ());

                if (!lvent.isEmpty() && lv != null && getOwner() != null) {
                    if (pushTicks == 11) {
                        InflationUtil.addBalloon(lv, 11);
                    }
                    if (pushTicks > -1) {
                        pushTicks--;
                    } else {
                        pushTicks = 11;
                    }
                } else {
                    pushTicks = 10;
                }

                if (!this.level().isClientSide) {
                    this.tickLeash();
                }
            }
      //  }
    }

    protected void tickLeash() {
        if (this.leashInfoTag != null) {
          //  this.restoreLeashFromSave();
        }


        if (this.leashHolder != null) {
            if (!this.isAlive() || !this.leashHolder.isAlive()) {
                this.dropLeash(true, true);
            }

        }
    }

    public boolean isLeashed() {
        return this.leashHolder != null;
    }

    @Nullable
    public Entity getLeashHolder() {
        if (this.leashHolder != null && !leashHolder.isRemoved()) {
            return leashHolder;
        } else if (this.leashHolderUUID != null && this.level() instanceof ServerLevel){
            this.leashHolder = ((ServerLevel)this.level()).getEntity(this.leashHolderUUID);
            return leashHolder;
        } else {
            return null;
        }
    }

    public void setLeashedTo(Entity p_21464_, boolean p_21465_) {
        this.leashHolder = p_21464_;
        this.leashHolderUUID = p_21464_.getUUID();
        this.leashInfoTag = null;

       // System.out.println(!this.level().isClientSide && p_21465_ && this.level() instanceof ServerLevel);

        if (!this.level().isClientSide && p_21465_ && this.level() instanceof ServerLevel) {
            ((ServerLevel)this.level()).getChunkSource().broadcast(this, new ClientboundSetEntityLinkPacket(this, this.leashHolder));
        }

        if (this.isPassenger()) {
            this.stopRiding();
        }

    }

    public void setDelayedLeashHolderId(int p_21507_) {
        this.delayedLeashHolderId = p_21507_;
        this.dropLeash(false, false);
    }

    public InteractionResult interact(Player $$0, InteractionHand $$1) {
        if (!this.isAlive()) {
            return InteractionResult.PASS;
        } else if (this.getLeashHolder() == $$0) {
            this.dropLeash(true, !$$0.getAbilities().instabuild);
            return InteractionResult.SUCCESS;
        }else {
            InteractionResult interactionresult = this.checkAndHandleImportantInteractions($$0,$$1);
            if (interactionresult.consumesAction()) {
                this.gameEvent(GameEvent.ENTITY_INTERACT, $$0);
                return interactionresult;
            }
        }
        return InteractionResult.PASS;
    }

    private InteractionResult checkAndHandleImportantInteractions(Player p_21500_, InteractionHand p_21501_) {
        ItemStack itemstack = p_21500_.getItemInHand(p_21501_);
        if (itemstack.is(Items.LEAD) && this.canBeLeashed(p_21500_)) {
            System.out.println(this.level());
            this.setLeashedTo(p_21500_, true);
            itemstack.shrink(1);
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return InteractionResult.PASS;
    }

    public void dropLeash(boolean p_21456_, boolean p_21457_) {
        if (this.leashHolder != null) {
            this.leashHolder = null;
            leashHolderUUID = null;
            this.leashInfoTag = null;
            if (!this.level().isClientSide && p_21457_) {
                this.spawnAtLocation(Items.LEAD);
            }

            if (!this.level().isClientSide && p_21456_ && this.level() instanceof ServerLevel) {
                ((ServerLevel)this.level()).getChunkSource().broadcast(this, new ClientboundSetEntityLinkPacket(this, (Entity)null));
            }
        }

    }

    protected Vec3 getLeashOffset() {
        return new Vec3(0.0D, (double)this.getEyeHeight(), (double)(this.getBbWidth() * 0.4F));
    }

    public boolean isWhiteAlbumWall = false;
    public boolean isGoldExperienceTree = false;

    public boolean isPickable() {
        return !this.isRemoved();
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    int pushTicks = 11;

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void push(Entity $$0) {
        if(getFloatin() < 1) {
            super.push($$0);
        }
    }

    public BlockState getBlockState() {
        return this.getStartState();
    }

    private int lerpSteps;
    private double lerpX;
    private double lerpY;
    private double lerpZ;
    public boolean updated = false;

    @Override
    public void lerpTo(double $$0, double $$1, double $$2, float $$3, float $$4, int $$5, boolean $$6) {
        this.lerpX = $$0;
        this.lerpY = $$1;
        this.lerpZ = $$2;
        this.setRot($$3, $$4);
        this.lerpSteps = $$5;
        updated = true;
    }

    @Override
    public boolean causeFallDamage(float $$0, float $$1, DamageSource $$2) {
        return false;
    }

    public boolean canBeLeashed(Player $$0) { return true; }

    protected void addAdditionalSaveData(CompoundTag $$0) {
        $$0.put("BlockState", NbtUtils.writeBlockState(this.getBlockState()));
        $$0.putBoolean("Falling", getisFallin());
        $$0.putInt("ShouldFloat", getFloatin());

        if (this.ownerUUID != null) {
            $$0.putUUID("Owner", this.ownerUUID);
        }
    }
    protected void readAdditionalSaveData(CompoundTag $$0) {
        this.setStartState(NbtUtils.readBlockState(this.level().holderLookup(Registries.BLOCK), $$0.getCompound("BlockState")));/*); = NbtUtils.readBlockState(this.level().holderLookup(Registries.BLOCK), $$0.getCompound("BlockState"));*/
        this.setFallin($$0.getBoolean("Falling"));
        this.setFloatin($$0.getInt("ShouldFloat"));

        if ($$0.hasUUID("Owner")) {
            this.ownerUUID = $$0.getUUID("Owner");
            this.cachedOwner = null;
        }
    }

    public void recreateFromPacket(ClientboundAddEntityPacket $$0) {
        super.recreateFromPacket($$0);
        this.setStartState(Block.stateById($$0.getData()));
        this.blocksBuilding = true;
        double $$1 = $$0.getX();
        double $$2 = $$0.getY();
        double $$3 = $$0.getZ();
        this.setPos($$1, $$2, $$3);
        this.setStartPos(this.blockPosition());
    }

    static {
        DATA_START_POS = SynchedEntityData.defineId(BalloonedBlockEntity.class, EntityDataSerializers.BLOCK_POS);
        DATA_LOOK_AND_BLOCK = SynchedEntityData.defineId(BalloonedBlockEntity.class, EntityDataSerializers.BLOCK_STATE);
        DATA_IS_FALLIN = SynchedEntityData.defineId(BalloonedBlockEntity.class, EntityDataSerializers.BOOLEAN);
        DATA_SHOULD_GO_UP = SynchedEntityData.defineId(BalloonedBlockEntity.class, EntityDataSerializers.INT);
    }

    public boolean fireImmune() {
        return true;
    }
    public boolean isOnFire() {
        return false;
    }
}
