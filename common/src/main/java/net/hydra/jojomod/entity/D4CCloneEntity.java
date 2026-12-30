package net.hydra.jojomod.entity;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.AccessCropBlock;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IItemEntityAccess;
import net.hydra.jojomod.access.IPlayerEntityServer;
import net.hydra.jojomod.block.CultivationPotBlock;
import net.hydra.jojomod.block.LocacacaBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.block.NewLocacacaBlock;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.goals.*;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.FirearmItem;
import net.hydra.jojomod.item.IronBallCrossbowItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.TommyGunItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersD4C;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.DirectionalPlaceContext;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Unique;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Predicate;

public class D4CCloneEntity extends CloneEntity implements ContainerListener,HasCustomInventoryScreen,
RangedAttackMob, CrossbowAttackMob, ShootingEntity{
    @Unique
    private static final EntityDataAccessor<Boolean> SAFE_COPY = SynchedEntityData.defineId(D4CCloneEntity.class,
            EntityDataSerializers.BOOLEAN);
    private D4CRangedBowAttackGoal<D4CCloneEntity> bowGoal;
    private D4CMeleeAttackGoal meleeGoal;
    private D4CRangedCrossbowAttackGoal crossbowGoal;
    private D4CFirearmAttackGoal firearmGoal;
    private static final EntityDataAccessor<Boolean> IS_CHARGING_CROSSBOW =
            SynchedEntityData.defineId(D4CCloneEntity.class, EntityDataSerializers.BOOLEAN);;
    public int timer = 0;
    public D4CCloneEntity(EntityType<? extends PathfinderMob> $$0, Level $$1) {
        super($$0, $$1);
        resetGoals();
        ((GroundPathNavigation)this.getNavigation()).setCanOpenDoors(true);
        ((GroundPathNavigation)this.getNavigation()).setCanPassDoors(true);
        this.createInventory();
    }

    @Override
    public void resetGoals(){
        registerGoals();
    }
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(
                1,
                new AvoidLearnedAnnihilatorGoal(this)
        );
        this.goalSelector.addGoal(1, new OpenDoorGoal(this, true));
        this.goalSelector.addGoal(1, new D4CCloneObeyMasterGoal(this));
        this.goalSelector.addGoal(1, new D4CCloneLookAtMaster(this));

        reassessWeaponGoal();
        this.goalSelector.addGoal(5, new FloatGoal(this));

        this.goalSelector.addGoal(6, new FloatGoal(this));
        this.goalSelector.addGoal(7, new D4CMinionFollowCommanderGoal(this, 1.2, 10.0F, 1.5F, false));

        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(
                this, 1.0D, 0.0F) {

            @Override
            public boolean canUse() {
                return storedTask == 0 && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return storedTask == 0 && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 8.0F) {
            @Override
            public boolean canUse() {
                return canUseIdleLookGoals() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return canUseIdleLookGoals() && super.canContinueToUse();
            }
        });

        this.goalSelector.addGoal(10, new RandomLookAroundGoal(this) {
            @Override
            public boolean canUse() {
                return canUseIdleLookGoals() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return canUseIdleLookGoals() && super.canContinueToUse();
            }
        });

        addBehaviourGoals();
    }
    @Override
    public void setItemSlot(EquipmentSlot equipmentSlot, ItemStack itemStack) {
        super.setItemSlot(equipmentSlot, itemStack);
        if (!this.level().isClientSide) {
            this.reassessWeaponGoal();
        }

    }
    public boolean establishedGoal = false;
    public void reassessWeaponGoal() {
        if (this.level() != null && !this.level().isClientSide) {
            if (bowGoal == null){
                bowGoal = new D4CRangedBowAttackGoal(this, (double)1.0F, 20, 15.0F);
            }
            if (meleeGoal == null){
                meleeGoal = new D4CMeleeAttackGoal(this, 1.0D, false);
            }
            if (crossbowGoal == null){
                crossbowGoal = new D4CRangedCrossbowAttackGoal(this, (double)1.0F, 8.0F);
            }
            if (firearmGoal == null){
                firearmGoal = new D4CFirearmAttackGoal(this, (double)1.0F, 8.0F);
            }
            removeGoalsOfClass(this.goalSelector, MeleeAttackGoal.class);
            removeGoalsOfClass(this.goalSelector, D4CMeleeAttackGoal.class);
            removeGoalsOfClass(this.goalSelector, D4CRangedBowAttackGoal.class);
            removeGoalsOfClass(this.goalSelector, D4CRangedCrossbowAttackGoal.class);
            removeGoalsOfClass(this.goalSelector, D4CFirearmAttackGoal.class);
            ItemStack itemStack = this.getItemInHand(InteractionHand.MAIN_HAND);

            if (itemStack.getItem() instanceof FirearmItem) {
                this.goalSelector.addGoal(4, this.firearmGoal);
            } else if (itemStack.getItem() instanceof CrossbowItem) {
                this.goalSelector.addGoal(4, this.crossbowGoal);
            } else if (itemStack.getItem() instanceof BowItem) {
                int i = 40;

                this.bowGoal.setMinAttackInterval(i);
                this.goalSelector.addGoal(4, this.bowGoal);
            } else {
                this.goalSelector.addGoal(4, this.meleeGoal);
            }

        }
    }
    public static void removeGoalsOfClass(GoalSelector selector, Class<? extends Goal> goalClass) {
        selector.getAvailableGoals().removeIf(
                wrappedGoal -> goalClass.isInstance(wrappedGoal.getGoal())
        );
    }
    public void addBehaviourGoals() {
        this.targetSelector.addGoal(4, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return super.canUse()
                        && (!isHuntingTask()
                        || isValidHuntingTarget(getLastHurtByMob()));
            }
        });

        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(
                this,
                LivingEntity.class,
                5,
                false,
                false,
                entity -> isValidTarget(entity) && canFocusOnFighting(entity)
                && storedTask != PowersD4C.FOLLOW
        ));
    }
    public void initializeHand(ItemStack basis, Player source){
        if (basis.getItem() instanceof BannerItem){
            basis = ItemStack.EMPTY;
            Inventory inv = source.getInventory();
            for (ItemStack stack : inv.items) {
                if (countsAsWeapon(stack.getItem())){
                    basis = stack.copy();
                    break;
                }
            }
        }
        summonItem = basis;

        setItemSlot(EquipmentSlot.MAINHAND, basis);
        Item tem = basis.getItem();

        if (tem instanceof SwordItem){
            swordItem = basis;
        } else {
            Inventory inv = source.getInventory();
            for (ItemStack stack : inv.items) {
                if (stack.getItem() instanceof SwordItem){
                    swordItem = stack.copy();
                    break;
                }
            }
        }

        if (tem instanceof PickaxeItem){
            pickaxeItem = basis;
        } else {
            Inventory inv = source.getInventory();
            for (ItemStack stack : inv.items) {
                if (stack.getItem() instanceof PickaxeItem){
                    pickaxeItem = stack.copy();
                    break;
                }
            }
        }


        if (tem instanceof AxeItem){
            axeItem = basis;
        } else {
            Inventory inv = source.getInventory();
            for (ItemStack stack : inv.items) {
                if (stack.getItem() instanceof AxeItem){
                    axeItem = stack.copy();
                    break;
                }
            }
        }


        if (tem instanceof ShovelItem){
            shovelItem = basis;
        } else {
            Inventory inv = source.getInventory();
            for (ItemStack stack : inv.items) {
                if (stack.getItem() instanceof ShovelItem){
                    shovelItem = stack.copy();
                    break;
                }
            }
        }


        if (tem instanceof HoeItem){
            hoeItem = basis;
        } else {
            Inventory inv = source.getInventory();
            for (ItemStack stack : inv.items) {
                if (stack.getItem() instanceof HoeItem){
                    hoeItem = stack.copy();
                    break;
                }
            }
        }


        if (tem instanceof ShearsItem){
            shearsItem = basis;
        } else {
            Inventory inv = source.getInventory();
            for (ItemStack stack : inv.items) {
                if (stack.getItem() instanceof ShearsItem){
                    shearsItem = stack.copy();
                    break;
                }
            }
        }
    }

    public boolean countsAsWeapon(Item tem){
        if (tem instanceof TieredItem || tem instanceof FirearmItem || tem instanceof BowItem
                || tem instanceof CrossbowItem){
            return true;
        }
        return false;
    }
    public boolean isOffWeapon = false;
    public ItemStack summonItem = ItemStack.EMPTY;
    public ItemStack swordItem = ItemStack.EMPTY;
    public ItemStack pickaxeItem = ItemStack.EMPTY;
    public ItemStack axeItem = ItemStack.EMPTY;
    public ItemStack shovelItem = ItemStack.EMPTY;
    public ItemStack hoeItem = ItemStack.EMPTY;
    public ItemStack shearsItem = ItemStack.EMPTY;

    public int getInventorySize() {
        return 15;
    }
    protected void createInventory() {
        SimpleContainer simplecontainer = this.inventory;
        this.inventory = new SimpleContainer(this.getInventorySize());
        if (simplecontainer != null) {
            simplecontainer.removeListener(this);
            int i = Math.min(simplecontainer.getContainerSize(), this.inventory.getContainerSize());

            for(int j = 0; j < i; ++j) {
                ItemStack itemstack = simplecontainer.getItem(j);
                if (!itemstack.isEmpty()) {
                    this.inventory.setItem(j, itemstack.copy());
                }
            }
        }

        this.inventory.addListener(this);
        this.updateContainerEquipment();
    }

    public boolean letsNotAttackOurMasterOrPeers(Entity isMaster){
        if (getSafeCopy() && PowerTypes.isNativeToOurWorld(this)){
            if (isMaster != null && getPlayerUUID().isPresent()){
                if (isMaster.getUUID().equals(getPlayerUUID().get())) {
                    return true;
                }
                if (isMaster instanceof CloneEntity CE && CE.getPlayerUUID().isPresent()){
                    if (CE.getPlayerUUID().get().equals(getPlayerUUID().get())) {
                        return true;
                    }
                }
            }

        }
        return false;
    }
    protected static final EntityDataAccessor<Integer> STRATEGY = SynchedEntityData.defineId(D4CCloneEntity.class,
            EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Boolean> SPAWNED = SynchedEntityData.defineId(D4CCloneEntity.class,
            EntityDataSerializers.BOOLEAN);

    private boolean canUseIdleLookGoals() {
        return storedTask == 0;
    }

    public void peaceOut(){
        MainUtil.playSoundIfPossible(this,this.level(),null, this.blockPosition(), ModSounds.D4C_CLONE_EVENT,
                SoundSource.PLAYERS, 0.95F, 1F);
        Vector3f color = new Vector3f(0.97F, 1F, 0.3F);
        MainUtil.sendParticlesIfPossible(this,this.level(),
                new DustParticleOptions(
                        color,
                        1.0F
                ), this.getEyePosition().x,
                this.getEyePosition().y, this.getEyePosition().z,
                20, 0.3, 0.3, 0.3, 0.3);
        dropAll();
        this.discard();
    }

    @Override
    public void setTarget(@Nullable LivingEntity $$0) {
        if (letsNotAttackOurMasterOrPeers($$0)){
            return;
        } else {
            super.setTarget($$0);
        }
    }
    public void setLastHurtByPlayer(@Nullable Player $$0) {
        if (letsNotAttackOurMasterOrPeers($$0)){
            return;
        } else {
            super.setLastHurtByPlayer($$0);
        }
    }

    public void setLastHurtByMob(@Nullable LivingEntity $$0) {
        if (letsNotAttackOurMasterOrPeers($$0)){
            return;
        } else {
            super.setLastHurtMob($$0);
        }
    }

    public void setLastHurtMob(Entity $$0) {
        if (letsNotAttackOurMasterOrPeers($$0)){
            return;
        } else {
            super.setLastHurtMob($$0);
        }
    }
    public SimpleContainer inventory;

    /**D4C Farming
     * This is certainly more steps than I expected it to take*/

    //This exists so it doesn't lag the server by scanning the whole selection in 1 tick:
    //rather, it scanes in increments of... well, 100? per tick until the task is done
    private static final int MAX_BLOCK_SCAN = 100;

    //How many ticks until it is retries searching for blocks to farm? Performance choice.
    private static final int SCAN_DELAY_TICKS = 40;

    //Counts down from ^
    private int scanCooldown = 0;

    //What block into scanning its in (like for instance, it is 300 blocks into scanning a
    //67000 <o> block big selection
    private long scanCurrentPoint = 0;

    //67000 blocks
    private long scanTotalBlocks = 0;

    //This is where the clone is going (the place the crop is)
    @Nullable
    private BlockPos farmTarget = null;

    //If it is trying TOO hard to reach a block, it should stop. Otherwise it may get stuck
    //in a corner forever and that would suck
    private int farmTargetTicks = 0;

    private void tickFarmTarget() {
        if (farmTarget == null) {
            return;
        }

        farmTargetTicks++;

        // 20 ticks in a second, 60 seconds = 1200 ticks
        if (farmTargetTicks > 1200) {
            clearFarmTarget(20);
            return;
        }

        // If outside interferance happens to the block being farmed
        if (!level().hasChunkAt(farmTarget) ||
                !isHarvestable(level().getBlockState(farmTarget))) {
            clearFarmTarget(0);
            return;
        }

        Vec3 targetCenter = Vec3.atCenterOf(farmTarget);

        if (this.distanceToSqr(targetCenter) <= 3.0D) {
            getNavigation().stop();
            harvestFarmBlock(farmTarget);
            clearFarmTarget(10);
            return;
        }

        if (getNavigation().isDone()) {
            boolean success = getNavigation().moveTo(
                    targetCenter.x,
                    targetCenter.y,
                    targetCenter.z,
                    1
            );

            if (!success) {
                clearFarmTarget(20);
            }
        }
    }
    private void clearFarmTarget(int cooldown) {
        farmTarget = null;
        farmTargetTicks = 0;
        scanCooldown = cooldown;
        getNavigation().stop();
    }
    private void faceBlock(BlockPos pos) {
        Vec3 target = Vec3.atCenterOf(pos);
        Vec3 look = target.subtract(this.getEyePosition());

        float yaw = (float)(Mth.atan2(look.z, look.x)
                * (180F / Math.PI)) - 90.0F;

        float pitch = (float)-(Mth.atan2(
                look.y,
                Math.sqrt(look.x * look.x + look.z * look.z)
        ) * (180F / Math.PI));

        this.setYRot(yaw);
        this.setYHeadRot(yaw);
        this.setYBodyRot(yaw);

        this.yRotO = yaw;
        this.setXRot(pitch);
    }
    private void harvestFarmBlock(BlockPos pos) {
        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        BlockState state = level().getBlockState(pos);
        if (!isHarvestable(state)) {
            return;
        }
        Block block = state.getBlock();

        //One interesting consequence of the break method is seed efficiency (since replanting doesn't consume seeds)
        //So I used the Achtung mixin to CropBlock to access seeds to use one up
        List<ItemStack> drops = Block.getDrops(state, serverLevel, pos,
                level().getBlockEntity(pos), this, ItemStack.EMPTY);

        if (block instanceof CropBlock crop) {
            ItemLike seed = ((AccessCropBlock) crop).rdbt$getSeed();
            if (seed == null) {return;}
            int seedSlot = invContains(seed.asItem(), drops);
            if (seedSlot == -1) {return;}
            ItemStack seedStack = drops.get(seedSlot);
            seedStack.shrink(1);
            if (seedStack.isEmpty()) {
                drops.remove(seedSlot);
            }
        } else if (block instanceof SweetBerryBushBlock) {
            int berries = 1 + serverLevel.random.nextInt(2);
            drops.clear();
            drops.add(new ItemStack(Items.SWEET_BERRIES, berries));
        } else if (block instanceof CultivationPotBlock pot) {
            drops.clear();
            drops.add(new ItemStack(pot.getFruitType(state), 3));
        }else if (block instanceof NewLocacacaBlock) {
            int berries = 1 + serverLevel.random.nextInt(2);
            drops.clear();
            drops.add(new ItemStack(ModItems.NEW_LOCACACA, berries));
        }else if (block instanceof LocacacaBlock) {
            int berries = 1 + serverLevel.random.nextInt(2);
            drops.clear();
            drops.add(new ItemStack(ModItems.LOCACACA, berries));
        } else if (state.hasProperty(BlockStateProperties.BERRIES)) {
            drops.clear();
            drops.add(new ItemStack(Items.GLOW_BERRIES, 1));
        }

        SimpleContainer inv =
                new SimpleContainer(inventory.getContainerSize());
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            inv.setItem(i, inventory.getItem(i).copy());
        }


        for (ItemStack drop : drops) {
            ItemStack remainder = inv.addItem(drop.copy());
            if (!remainder.isEmpty()) {
                return;
            }
        }



        if (block instanceof CropBlock) {
            BlockState st = state;
            if (st.hasProperty(CropBlock.AGE)){
                level().setBlock(pos, state.setValue(CropBlock.AGE, 0), 3);
            } else if (st.hasProperty(BeetrootBlock.AGE)){
                level().setBlock(pos, state.setValue(BeetrootBlock.AGE, 0), 3);
            }
        } else if (block instanceof SweetBerryBushBlock) {
            int berries = 1 + serverLevel.random.nextInt(2);
            drops.clear();
            drops.add(new ItemStack(Items.SWEET_BERRIES, berries));

            level().setBlock(
                    pos,
                    state.setValue(SweetBerryBushBlock.AGE, 1),
                    3
            );
        } else if (block instanceof CultivationPotBlock) {
            level().setBlock(
                    pos,
                    state.setValue(CultivationPotBlock.AGE, 0),
                    3
            );
    }else if (block instanceof NewLocacacaBlock) {
            level().setBlock(
                    pos,
                    state.setValue(NewLocacacaBlock.AGE, 3),
                    3
            );
        }else if (block instanceof LocacacaBlock) {
                level().setBlock(
                        pos,
                        state.setValue(LocacacaBlock.AGE, 3),
                        3
                );
        } else if (block instanceof NetherWartBlock) {
            level().setBlock(
                    pos,
                    state.setValue(NetherWartBlock.AGE, 0),
                    3
            );

        } else if (block instanceof CocoaBlock) {
            level().setBlock(
                    pos,
                    state.setValue(CocoaBlock.AGE, 0),
                    3
            );

        } else if (state.hasProperty(BlockStateProperties.BERRIES)) {
            level().setBlock(
                    pos,
                    state.setValue(BlockStateProperties.BERRIES, false),
                    3
            );
        } else {
            return;
        }

        for (ItemStack drop : drops) {
            inventory.addItem(drop);
        }
        faceBlock(pos);
        swing(InteractionHand.MAIN_HAND);
        if (state.getBlock() instanceof BushBlock){
            if (farmTarget != null) {
                this.level().playSound(
                        null,
                        farmTarget,
                        SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES,
                        SoundSource.NEUTRAL,
                        1.0F,
                        1.0F
                );
            }
        } else {
            if (farmTarget != null) {
                this.level().playSound(
                        null,
                        farmTarget,
                        SoundEvents.CROP_BREAK,
                        SoundSource.NEUTRAL,
                        1.0F,
                        1.0F
                );
            }
        }
    }
    private int invContains(Item item, List<ItemStack> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).is(item)) {
                return i;
            }
        }
        return -1;
    }
    private void tickFarmTask() {
        if (altStartBlockPos == null || altEndBlockPos == null) {
            getNavigation().stop();
            return;
        }

        if (scanCooldown > 0) {
            scanCooldown--;
            return;
        }

        if (farmTarget != null) {
            tickFarmTarget();
            return;
        }
        if (scanTotalBlocks == 0) {
            beginFarmScan();
        }
        if (scanTotalBlocks == 0) {
            return;
        }

        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

        int scanned = 0;

        while (scanned < MAX_BLOCK_SCAN
                && scanCurrentPoint < scanTotalBlocks) {

            BlockPos pos = getFarmScanPosition(scanCurrentPoint++);
            scanned++;

            if (!level().hasChunkAt(pos)) {
                continue;
            }
            if (!ClaimsCheck.canInteractBlock((ServerLevel) this.level(), getPlayer(), pos)){
                continue;
            }
            BlockState state = level().getBlockState(pos);

            if (!isHarvestable(state)) {
                continue;
            }

            if (farmTarget == null ||
                    this.distanceToSqr(Vec3.atCenterOf(pos))
                            < this.distanceToSqr(Vec3.atCenterOf(farmTarget))) {

                farmTarget = pos.immutable();
            }
        }

        if (scanCurrentPoint >= scanTotalBlocks) {
            scanCurrentPoint = 0;
            scanTotalBlocks = 0;
            if (farmTarget == null) {
                scanCooldown = SCAN_DELAY_TICKS + (int)(Math.random()*4);
            } else {
                tickFarmTarget();
            }
        }
    }

    private boolean isHarvestable(BlockState state) {
        if (state.getBlock() instanceof CropBlock crop) {
            return crop.isMaxAge(state);
        }
        if (state.is(Blocks.SWEET_BERRY_BUSH)) {
            return state.getValue(SweetBerryBushBlock.AGE) >= 3;
        }
        if (state.is(ModBlocks.LOCACACA_BLOCK)) {
            return state.getValue(LocacacaBlock.AGE) >= 4;
        }
        if (state.is(ModBlocks.NEW_LOCACACA_BLOCK)) {
            return state.getValue(NewLocacacaBlock.AGE) >= 4;
        }
        if (state.is(Blocks.NETHER_WART)) {
            return state.getValue(NetherWartBlock.AGE) >= 3;
        }
        if (state.is(Blocks.COCOA)) {
            return state.getValue(CocoaBlock.AGE) >= 2;
        }
        if (state.hasProperty(BlockStateProperties.BERRIES)) {
            return state.getValue(BlockStateProperties.BERRIES);
        }
        if (state.is(ModBlocks.CULTIVATED_CHERRY_SAPLING)
                || state.is(ModBlocks.CULTIVATED_OAK_SAPLING)
                || state.is(ModBlocks.CULTIVATED_LOCACACA)) {
            return state.getValue(CultivationPotBlock.AGE) > 0;
        }

        return false;
    }

    private void beginFarmScan() {
        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX());
        int maxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY());
        int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        long width = (long) maxX - minX + 1;
        long height = (long) maxY - minY + 1;
        long depth = (long) maxZ - minZ + 1;

        scanTotalBlocks = width * height * depth;
        scanCurrentPoint = 0;
        farmTarget = null;
    }


    private BlockPos getFarmScanPosition(long index) {
        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        long width = (long) Math.max(altStartBlockPos.getX(), altEndBlockPos.getX()) - minX + 1;
        long depth = (long) Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ()) - minZ + 1;

        int x = minX + (int)(index % width);
        long yz = index / width;

        int z = minZ + (int)(yz % depth);
        int y = minY + (int)(yz / depth);

        return new BlockPos(x, y, z);
    }
    /** Farming Code ends here*/

    /** Building Code, this is actually pretty terrifying stuff because it raises so many questions. For now,
     * I am deciding to make the clones not jump to place stuff so they don't take mandatory fall damage to
     * keep building. They stand at the edge of a selection range and fill it in. Were they to walk to the
     * places before building, there would be gaps in their builds and the whole thing would be inconsistent*/

    //Like the farming task
    private static final int BUILD_SCAN_DELAY_TICKS = 40;
    private int buildScanCooldown = 0;

    //Placing blocks has a delay so it doesn't
    private static final int BUILD_PLACE_DELAY_TICKS = 11;
    private int buildPlaceCooldown = 0;

    //Placing blocks has a delay so it doesn't
    private static final int REPOSITION_TICKS = 20;
    private int repositionCooldown = 0;

    //Iterates through while building
    private long buildColumnIndex = 0;
    private long buildTotalColumns = 0;
    private int buildCurrentY = 0;

    //The clone literally walks up the the selection zone before building
    public boolean arrivedAtBuildZone = false;

    private final List<BlockPos> buildPatrolRoute = new ArrayList<>();
    @Nullable
    private BlockPos buildTarget = null;

    @Nullable
    private BlockPos buildStandPosition = null;

    private final List<BlockPos> buildColumns = new ArrayList<>();

    private boolean buildTaskActive = false;

    //build outwards from its initial standing position
    //with the added patrol logic this isn't as obvious but it still works
    private void beginBuildScan() {
        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX());
        int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());
        int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ());
        buildColumns.clear();

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                buildColumns.add(new BlockPos(x, minY, z));
            }
        }
        double standX = buildStandPosition.getX() + 0.5D;
        double standZ = buildStandPosition.getZ() + 0.5D;
        buildColumns.sort(Comparator.comparingDouble(pos -> {
            double dx = pos.getX() + 0.5D - standX;
            double dz = pos.getZ() + 0.5D - standZ;
            return dx * dx + dz * dz;
        }));
        buildTotalColumns = buildColumns.size();
        buildColumnIndex = 0;
        buildCurrentY = minY;
    }

    //effectively for figuring out the next placement
    private BlockPos getBuildScanPosition(long columnIndex, int y) {
        BlockPos column = buildColumns.get((int) columnIndex);
        return new BlockPos(column.getX(), y, column.getZ());
    }
    //When your clone first starts building, it walks up to the little selection box
    private boolean findBuildStandPosition() {
        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX());

        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());
        int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        int currentX = blockPosition().getX();
        int currentZ = blockPosition().getZ();
        int currentY = blockPosition().getY();

        int clampedX = Math.max(minX, Math.min(maxX, currentX));
        int clampedZ = Math.max(minZ, Math.min(maxZ, currentZ));

        List<BlockPos> candidates = List.of(
                new BlockPos(clampedX, currentY, minZ - 1),
                new BlockPos(clampedX, currentY, maxZ + 1),
                new BlockPos(minX - 1, currentY, clampedZ),
                new BlockPos(maxX + 1, currentY, clampedZ)
        );

        Path bestPath = null;
        BlockPos bestPosition = null;
        int bestPathLength = Integer.MAX_VALUE;

        for (BlockPos candidate : candidates) {
            if (!level().hasChunkAt(candidate)) {
                continue;
            }

            Path path = getNavigation().createPath(candidate, 0);

            if (path == null || !path.canReach()) {
                continue;
            }

            if (path.getNodeCount() < bestPathLength) {
                bestPath = path;
                bestPosition = candidate;
                bestPathLength = path.getNodeCount();
            }
        }

        if (bestPath == null ) {
            return false;
        }

        buildStandPosition = bestPosition;

        getNavigation().moveTo(bestPath, 1.0D);

        return true;
    }

    // build from the bottom up then shift when it reaches the top
    private void advanceBuildY() {
        int maxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY());
        if (buildCurrentY < maxY) {
            buildCurrentY++;
        } else {
            skipBuildColumn();
            return;
        }
        buildTarget = null;
    }

    //If something goes wrong
    private void skipBuildColumn() {
        buildColumnIndex++;
        buildCurrentY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
        buildTarget = null;
        if (buildColumnIndex >= buildTotalColumns) {
            buildColumnIndex = 0;
            buildScanCooldown = BUILD_SCAN_DELAY_TICKS;
        }
    }

    public void resetBuildTask() {
        buildColumnIndex = 0;
        buildTotalColumns = 0;
        buildCurrentY = 0;
        buildScanCooldown = 0;
        buildPlaceCooldown = 0;
        repositionCooldown = 0;
        buildTarget = null;
        buildStandPosition = null;
        buildColumns.clear();
        buildPatrolRoute.clear();
        buildAccessiblePositions.clear();
        buildTaskActive = false;
        arrivedAtBuildZone = false;
        getNavigation().stop();
    }

    private void tickBuildTask() {
        if (altStartBlockPos == null || altEndBlockPos == null) {
            resetBuildTask();
            return;
        }
        buildTaskActive = true;
        if (buildStandPosition == null) {
            if (repositionCooldown > 0) {
                repositionCooldown--;
                return;
            }
            if (!findBuildStandPosition()) {
                repositionCooldown = REPOSITION_TICKS;
            }
            return;
        }

        if (!arrivedAtBuildZone) {
            double dx = getX() - (buildStandPosition.getX() + 0.5D);
            double dz = getZ() - (buildStandPosition.getZ() + 0.5D);

            if (dx * dx + dz * dz > 0.5D) {
                if (getNavigation().isDone()) {
                    Path path = getNavigation().createPath(buildStandPosition, 0);

                    if (path == null || !path.canReach()
                            || !getNavigation().moveTo(path, 1.0D)) {
                        buildStandPosition = null;
                        arrivedAtBuildZone = false;
                        repositionCooldown = REPOSITION_TICKS;
                    }
                }

                return;
            }

            getNavigation().stop();
            arrivedAtBuildZone = true;

            calculateBuildAccessibility();
            beginBuildScan();
        }
        if (buildPlaceCooldown > 0) {
            buildPlaceCooldown--;
            return;
        }

        if (buildScanCooldown > 0) {
            buildScanCooldown--;
            return;
        }

        if (buildTarget != null) {
            tickBuildTarget();
            return;
        }

        if (buildTotalColumns == 0) {
            beginBuildScan();
        }

        int maxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY());

        int scanned = 0;

        while (scanned < MAX_BLOCK_SCAN && buildColumnIndex < buildTotalColumns) {

            if (buildCurrentY > maxY) {
                skipBuildColumn();
                continue;
            }

            BlockPos pos = getBuildScanPosition(buildColumnIndex, buildCurrentY);
            scanned++;

            if (!level().hasChunkAt(pos)) {
                skipBuildColumn();
                continue;
            }

            BlockState state = level().getBlockState(pos);

            if (!state.canBeReplaced()
                    || !buildAccessiblePositions.contains(pos)) {
                buildCurrentY++;
                continue;
            }

            buildTarget = pos.immutable();

            tickBuildTarget();
            return;
        }
        if (buildColumnIndex >= buildTotalColumns) {
            buildColumnIndex = 0;
            buildCurrentY = Math.min(
                    altStartBlockPos.getY(),
                    altEndBlockPos.getY()
            );
            buildScanCooldown = BUILD_SCAN_DELAY_TICKS;
        }
    }

    private void tickBuildTarget() {
        if (buildTarget == null) {
            return;
        }

        if (!level().hasChunkAt(buildTarget)) {
            skipBuildColumn();
            return;
        }

        BlockState state = level().getBlockState(buildTarget);
        if (!state.canBeReplaced()) {
            advanceBuildY();
            return;
        }
        if (tryPlaceBlockAt(buildTarget)) {
            //It visually switches held items to look like it is building (normally the clones hold what they are
            //summoned with)
            faceBlock(buildTarget);
            swing(InteractionHand.MAIN_HAND);
            buildPlaceCooldown = BUILD_PLACE_DELAY_TICKS;
            advanceBuildY();
            return;
        }
        skipBuildColumn();
    }

    // If stand griefing is off d4c won't do like any tasks besides hunting for
    // very obvious reasons :p
    private boolean tryPlaceBlockAt(BlockPos target) {
        if (level().isClientSide || !level().getBlockState(target).canBeReplaced()) {
            return false;
        }
        if (!ClaimsCheck.canInteractBlock((ServerLevel) this.level(), getPlayer(), target)){
            return false;
        }
        Direction[] placementFaces = {Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.DOWN};

        List<Integer> slots = new ArrayList<>();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            slots.add(i);
        }

        RandomSource random = level().getRandom();

        for (int i = slots.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Collections.swap(slots, i, j);
        }

        for (int slot : slots) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.isEmpty() || !(stack.getItem() instanceof BlockItem blockItem)) {
                continue;
            }
            for (Direction face : placementFaces) {
                BlockPos supportPos = target.relative(face.getOpposite());

                if (!level().hasChunkAt(supportPos)) {
                    continue;
                }

                BlockState supportState = level().getBlockState(supportPos);

                if (!supportState.isFaceSturdy(level(), supportPos, face)) {
                    continue;
                }

                Vec3 hitLocation = Vec3.atCenterOf(supportPos).add(
                        face.getStepX() * 0.5D,
                        face.getStepY() * 0.5D,
                        face.getStepZ() * 0.5D
                );

                BlockHitResult hitResult = new BlockHitResult(
                        hitLocation,
                        face,
                        supportPos,
                        false
                );

                DirectionalPlaceContext useContext = new DirectionalPlaceContext(
                        level(),
                        supportPos,
                        hitResult.getDirection(),
                        stack,
                        hitResult.getDirection()
                );

                BlockPlaceContext placeContext = new BlockPlaceContext(useContext) {
                    @Override
                    public Direction getHorizontalDirection() {
                        return D4CCloneEntity.this.getDirection();
                    }
                };
                if (!placeContext.canPlace()
                        || !placeContext.getClickedPos().equals(target)) {
                    continue;
                }

                InteractionResult result = blockItem.place(placeContext);

                if (result.consumesAction()) {
                    inventory.setChanged();
                    if (!stack.isEmpty() && stack.getCount() > 0){
                        isOffWeapon = true;
                        setItemSlot(EquipmentSlot.MAINHAND,stack.copy());
                    } else {
                        isOffWeapon = true;
                        setItemSlot(EquipmentSlot.MAINHAND,ItemStack.EMPTY);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private final Set<BlockPos> buildAccessiblePositions = new HashSet<>();
    private Direction getBuildSide() {
        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX());
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());
        int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        if (buildStandPosition.getX() < minX) {
            return Direction.WEST;
        }
        if (buildStandPosition.getX() > maxX) {
            return Direction.EAST;
        }
        if (buildStandPosition.getZ() < minZ) {
            return Direction.NORTH;
        }
        if (buildStandPosition.getZ() > maxZ) {
            return Direction.SOUTH;
        }

        return Direction.NORTH;
    }

    //prevents you from building inside of structures that your clone isn't in (filling someone's house with cement from the outside lol)
    private void calculateBuildAccessibility() {
        buildAccessiblePositions.clear();

        if (altStartBlockPos == null || altEndBlockPos == null
                || buildStandPosition == null) {
            return;
        }

        int selectionMinX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int selectionMaxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX());
        int selectionMinY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
        int selectionMaxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY());
        int selectionMinZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());
        int selectionMaxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        Direction side = getBuildSide();
        int searchMinX = selectionMinX;
        int searchMaxX = selectionMaxX;
        int searchMinZ = selectionMinZ;
        int searchMaxZ = selectionMaxZ;

        switch (side) {
            case WEST -> searchMinX--;
            case EAST -> searchMaxX++;
            case NORTH -> searchMinZ--;
            case SOUTH -> searchMaxZ++;
        }

        int searchMinY = Math.min(selectionMinY, buildStandPosition.getY());
        int searchMaxY = Math.max(selectionMaxY, buildStandPosition.getY());

        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();

        BlockPos start = buildStandPosition.immutable();

        queue.add(start);

        while (!queue.isEmpty()) {
            BlockPos pos = queue.removeFirst();

            if (!visited.add(pos)) {
                continue;
            }

            if (pos.getX() < searchMinX || pos.getX() > searchMaxX
                    || pos.getY() < searchMinY || pos.getY() > searchMaxY
                    || pos.getZ() < searchMinZ || pos.getZ() > searchMaxZ) {
                continue;
            }

            if (!level().hasChunkAt(pos)) {
                continue;
            }

            BlockState state = level().getBlockState(pos);

            if (!state.getCollisionShape(level(), pos).isEmpty()) {
                continue;
            }

            if (pos.getX() >= selectionMinX && pos.getX() <= selectionMaxX
                    && pos.getY() >= selectionMinY && pos.getY() <= selectionMaxY
                    && pos.getZ() >= selectionMinZ && pos.getZ() <= selectionMaxZ) {
                buildAccessiblePositions.add(pos.immutable());
            }

            for (Direction direction : Direction.values()) {
                BlockPos neighbor = pos.relative(direction);

                if (!visited.contains(neighbor)) {
                    queue.addLast(neighbor);
                }
            }
        }
    }

    /** Building Code ends here*/


    /** Mining Code, this was particularly hard because pathfinding is really really awful with the conditions
     * present for a mob mining*/

    private BlockPos miningTarget;
    private float miningProgress;
    private int miningSwingCooldown;

    private int miningScanCooldown;
    private int miningScanCurrentPoint;
    private int miningScanTotalBlocks;
    private BlockPos miningBestTarget;
    private ItemEntity miningDropTarget;

    private boolean miningPathStarted;
    private boolean miningDropPathStarted;
    private ItemEntity miningDropFailedItem;
    private int miningDropRetryCooldown;

    private static final int MINING_SCAN_DELAY = 8;

    private float getMiningProgress(BlockPos pos, BlockState state) {
        float hardness = state.getDestroySpeed(level(), pos);

        if (hardness < 0) {
            return 0;
        }

        ItemStack tool = getMainHandItem();

        float speed = tool.isEmpty() ? 1.0F : tool.getDestroySpeed(state);
        int efficiency = EnchantmentHelper.getBlockEfficiency(this);

        if (efficiency > 0 && speed > 1.0F) {
            speed += efficiency * efficiency + 1;
        }
        if (hasEffect(MobEffects.DIG_SPEED)) {
            speed *= 1.0F + (getEffect(MobEffects.DIG_SPEED).getAmplifier() + 1) * 0.2F;
        }
        if (hasEffect(MobEffects.DIG_SLOWDOWN)) {
            int amplifier = getEffect(MobEffects.DIG_SLOWDOWN).getAmplifier();

            speed *= switch (amplifier) {
                case 0 -> 0.3F;
                case 1 -> 0.09F;
                case 2 -> 0.0027F;
                default -> 0.00081F;
            };
        }
        if (isEyeInFluid(FluidTags.WATER)
                && !EnchantmentHelper.hasAquaAffinity(this)) {
            speed /= 5.0F;
        }
        if (!onGround()) {
            speed /= 5.0F;
        }

        boolean correctTool = !state.requiresCorrectToolForDrops()
                || tool.isCorrectToolForDrops(state);

        return speed / hardness / (correctTool ? 30.0F : 100.0F);
    }
    private boolean tickMiningDrops() {
        if (miningDropRetryCooldown > 0) {
            miningDropRetryCooldown--;

            if (miningDropRetryCooldown == 0) {
                miningDropFailedItem = null;
            }
        }

        if (miningDropTarget != null) {
            if (!miningDropTarget.isAlive()
                    || miningDropTarget.getItem().isEmpty()) {
                miningDropTarget = null;
                miningDropPathStarted = false;
                return false;
            }

            if (distanceToSqr(miningDropTarget) <= 2.25D) {
                ItemEntity item = miningDropTarget;

                touch(item);

                getNavigation().stop();
                miningDropTarget = null;
                miningDropPathStarted = false;

                if (item.isAlive() && !item.getItem().isEmpty()) {
                    miningDropFailedItem = item;
                    miningDropRetryCooldown = 20;
                }

                return false;
            }

            // The previous path ended without reaching pickup range.
            if (miningDropPathStarted && getNavigation().isDone()) {
                miningDropFailedItem = miningDropTarget;
                miningDropRetryCooldown = 20;

                miningDropTarget = null;
                miningDropPathStarted = false;
                return false;
            }

            if (!miningDropPathStarted) {
                Path path = getNavigation().createPath(
                        miningDropTarget.blockPosition(), 0
                );

                if (path == null || !path.canReach()) {
                    miningDropFailedItem = miningDropTarget;
                    miningDropRetryCooldown = 20;

                    miningDropTarget = null;
                    return false;
                }

                getNavigation().moveTo(path, 1.0D);
                miningDropPathStarted = true;
            }

            return true;
        }

        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX()) - 2;
        int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY()) - 2;
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ()) - 2;

        int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX()) + 2;
        int maxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY()) + 2;
        int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ()) + 2;

        List<ItemEntity> items = level().getEntitiesOfClass(
                ItemEntity.class,
                getBoundingBox().inflate(12.0D),
                item -> item.isAlive()
                        && !item.hasPickUpDelay()
                        && !item.getItem().isEmpty()
                        && item != miningDropFailedItem
                        && item.getX() >= minX && item.getX() <= maxX + 1
                        && item.getY() >= minY && item.getY() <= maxY + 1
                        && item.getZ() >= minZ && item.getZ() <= maxZ + 1
        );

        ItemEntity closest = null;
        double closestDistance = Double.MAX_VALUE;

        for (ItemEntity item : items) {
            double distance = item.distanceToSqr(this);

            if (distance < closestDistance) {
                closestDistance = distance;
                closest = item;
            }
        }

        if (closest != null) {
            miningDropTarget = closest;
            miningDropPathStarted = false;
            return tickMiningDrops();
        }

        return false;
    }

    private void tickMiningProgress() {
        if (miningTarget == null) {
            return;
        }

        BlockState state = level().getBlockState(miningTarget);

        switchMiningItemIfNeeded(state);

        miningProgress += getMiningProgress(miningTarget, state);
        int stage = Math.min(9, (int) (miningProgress * 10));

        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.destroyBlockProgress(
                    getId(),
                    miningTarget,
                    stage
            );
        }

        if (miningProgress >= 1.0F) {
            finishMiningBlock(miningTarget, state);
        }
    }

    public void switchMiningItemIfNeeded(BlockState state){
        if (!getMainHandItem().isCorrectToolForDrops(state)){
            if (pickaxeItem.isCorrectToolForDrops(state)){
                isOffWeapon = true;
                setItemSlot(EquipmentSlot.MAINHAND, pickaxeItem);
            } else if (axeItem.isCorrectToolForDrops(state)){
                isOffWeapon = true;
                setItemSlot(EquipmentSlot.MAINHAND, axeItem);
            } else if (shovelItem.isCorrectToolForDrops(state)){
                isOffWeapon = true;
                setItemSlot(EquipmentSlot.MAINHAND, shovelItem);
            } else if (swordItem.isCorrectToolForDrops(state)){
                isOffWeapon = true;
                setItemSlot(EquipmentSlot.MAINHAND, swordItem);
            } else if (shearsItem.isCorrectToolForDrops(state)){
                isOffWeapon = true;
                setItemSlot(EquipmentSlot.MAINHAND, shearsItem);
            }else if (hoeItem.isCorrectToolForDrops(state)){
                isOffWeapon = true;
                setItemSlot(EquipmentSlot.MAINHAND, hoeItem);
            }
        }

    }

    private void finishMiningBlock(BlockPos pos, BlockState state) {
        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        if (!serverLevel.getBlockState(pos).equals(state)) {
            resetMiningProgress();
            miningScanCooldown = 5;
            return;
        }

        ItemStack tool = getMainHandItem();

        List<ItemStack> drops = Block.getDrops(
                state,
                serverLevel,
                pos,
                serverLevel.getBlockEntity(pos),
                this,
                tool
        );

        if (!serverLevel.destroyBlock(pos, false, this)) {
            resetMiningProgress();
            miningScanCooldown = 5;
            return;
        }

        for (ItemStack drop : drops) {
            Block.popResource(serverLevel, pos, drop);
        }

        if (!tool.isEmpty()) {
            tool.getItem().mineBlock(tool,serverLevel, state, pos, this);
        }

        resetMiningProgress();
    }

    private void resetMiningOverlayOnly() {
        if (miningTarget != null && level() instanceof ServerLevel serverLevel) {
            serverLevel.destroyBlockProgress(getId(), miningTarget, -1);
        }
    }

    private void resetMiningProgress() {
        boolean hadMiningTarget = miningTarget != null;

        resetMiningOverlayOnly();

        miningTarget = null;
        miningProgress = 0;
        miningSwingCooldown = 0;
        miningPathStarted = false;
        miningDropPathStarted = false;
        miningDropFailedItem = null;
        miningDropRetryCooldown = 0;

        if (hadMiningTarget) {
            getNavigation().stop();
        }
    }


    private void resetMiningTask() {
        boolean hadMiningTarget = miningTarget != null;

        resetMiningOverlayOnly();

        miningTarget = null;
        miningProgress = 0;
        miningSwingCooldown = 0;

        miningDropTarget = null;
        miningScanCooldown = 0;
        miningScanCurrentPoint = 0;
        miningScanTotalBlocks = 0;
        miningBestTarget = null;
        miningDropTarget = null;
        if (hadMiningTarget) {
            getNavigation().stop();
        }
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }
    public void tickMiningZoneLimit() {
        if (altStartBlockPos == null
                || altEndBlockPos == null) {
            return;
        }

        Optional<UUID> owner = getPlayerUUID();
        if (owner.isEmpty()) {
            return;
        }

        Set<MiningZone> zones = new HashSet<>();

        zones.add(new MiningZone(
                altStartBlockPos,
                altEndBlockPos
        ));

        for (Entity entity : ((ServerLevel) level()).getAllEntities()) {
            if (!(entity instanceof D4CCloneEntity clone)) {
                continue;
            }

            if (!clone.getPlayerUUID().equals(owner)
                    || clone.storedTask != PowersD4C.MINING
                    || clone.altStartBlockPos == null
                    || clone.altEndBlockPos == null) {
                continue;
            }

            zones.add(new MiningZone(
                    clone.altStartBlockPos,
                    clone.altEndBlockPos
            ));

            if (zones.size() >= ClientNetworking.getAppropriateConfig().d4cSettings.maxMiningRegions) {
                clone.peaceOut();
                return;
            }
        }
    }

    private record MiningZone(BlockPos start, BlockPos end) {}
    private void tickMiningTask() {

        //This code prevents you from abusing clone mining by making clones leave if you have 3+ mining
        //tasks going on at once. All your clones can be split between the same task though

        if (tickCount % 200 != 0) {
            tickMiningZoneLimit();
        }
        if (isRemoved()) {
            return;
        }
        if (nudgeCooldown > 0){
            nudgeCooldown--;
        }
        if (altStartBlockPos == null || altEndBlockPos == null) {
            resetMiningTask();
            return;
        }
        if (miningTarget != null) {
            tickMiningTarget();
            return;
        }
        //the clones pick up drops on the ground too
        if (tickMiningDrops()) {
            return;
        }

        if (miningScanCooldown > 0) {
            miningScanCooldown--;
            return;
        }

        scanForMiningTarget();
    }

    private void scanForMiningTarget() {
        if (miningScanTotalBlocks <= 0) {
            int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
            int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
            int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());

            int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX());
            int maxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY());
            int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ());

            int width = maxX - minX + 1;
            int height = maxY - minY + 1;
            int depth = maxZ - minZ + 1;

            miningScanTotalBlocks = width * height * depth;
            miningScanCurrentPoint = 0;
            miningBestTarget = null;
        }

        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        int width = Math.abs(altEndBlockPos.getX() - altStartBlockPos.getX()) + 1;
        int height = Math.abs(altEndBlockPos.getY() - altStartBlockPos.getY()) + 1;

        int scanned = 0;

        while (miningScanCurrentPoint < miningScanTotalBlocks
                && scanned < MAX_BLOCK_SCAN) {

            int index = miningScanCurrentPoint++;

            int x = minX + (index % width);
            int y = minY + ((index / width) % height);
            int z = minZ + (index / (width * height));

            BlockPos pos = new BlockPos(x, y, z);
            scanned++;

            if (!level().hasChunkAt(pos)) {
                continue;
            }

            BlockState state = level().getBlockState(pos);

            if (!isMineableBlock(pos, state)) {
                continue;
            }

            if (miningBestTarget == null
                    || pos.distToCenterSqr(position())
                    < miningBestTarget.distToCenterSqr(position())) {
                miningBestTarget = pos.immutable();
            }
        }

        //done with scan
        if (miningScanCurrentPoint >= miningScanTotalBlocks) {
            if (miningBestTarget != null) {

                miningTarget = miningBestTarget.immutable();
                miningProgress = 0;

                miningBestTarget = null;
                miningScanCurrentPoint = 0;
                miningScanTotalBlocks = 0;
                return;
            }

            miningScanCurrentPoint = 0;
            miningScanTotalBlocks = 0;
            miningBestTarget = null;
            miningScanCooldown = MINING_SCAN_DELAY;

        }
    }
    private boolean isMineableBlock(BlockPos pos, BlockState state) {
        if (state.isAir() || !level().hasChunkAt(pos) ||
        !state.isSolid()) {
            return false;
        }
        if (!ClaimsCheck.canBreakBlock((ServerLevel) this.level(), getPlayer(), pos)){
            return false;
        }

        return state.getDestroySpeed(level(), pos) >= 0;
    }
    private void tickMiningTarget() {
        if (miningTarget == null) {
            return;
        }

        if (!level().hasChunkAt(miningTarget)) {
            resetMiningProgress();
            return;
        }

        BlockState state = level().getBlockState(miningTarget);

        if (!isMineableBlock(miningTarget, state)) {
            resetMiningProgress();
            miningScanCooldown = 4;
            return;
        }

        double dx = miningTarget.getX() + 0.5 - getX();
        double dz = miningTarget.getZ() + 0.5 - getZ();

        double horizontalDistanceSqr = dx * dx + dz * dz;

        // this is what controls how close it is to the block it is mining before it starts to mine
        boolean closeEnough =
                horizontalDistanceSqr <= 2.25
                        && Math.abs(getY() - (miningTarget.getY() + 0.5)) <= 4.0;

        if (!closeEnough) {
            resetMiningOverlayOnly();


            if (!miningPathStarted || getNavigation().isDone()) {
                miningPathStarted = false;

                Path path = findMiningPath(miningTarget);

                if (path == null || !path.canReach()) {
                    resetMiningProgress();

                    // This is to prevent them from getting stuck, they will constantly brute force recalculating
                    Path wanderPath = findRandomWanderPath();
                    double seedX = (Math.random()-0.5F)*0.7F;
                    double seedZ = (Math.random()-0.5F)*0.7F;
                    if (nudgeCooldown <= 0) {
                        setDeltaMovement(seedX, 0, seedZ);
                        if (path == null){
                            nudgeCooldown = 20;
                        } else {
                            nudgeCooldown = 80;
                        }
                    }

                    if (wanderPath != null && wanderPath.canReach()) {
                        getNavigation().moveTo(wanderPath, 1.0D);
                    }

                    miningScanCooldown = 0;
                    return;
                }

                getNavigation().moveTo(path, 1.0D);
                miningPathStarted = true;
            }

            return;
        }

        getNavigation().stop();
        miningPathStarted = false;
        faceBlock(miningTarget);

        if (miningSwingCooldown > 0) {
            miningSwingCooldown--;
        } else {
            swing(InteractionHand.MAIN_HAND);
            miningSwingCooldown = 6;
        }

        tickMiningProgress();
    }
    public int nudgeCooldown = 0;
    private Path findRandomWanderPath() {
        for (int i = 0; i < 32; i++) {
            BlockPos target = blockPosition().offset(
                    level().getRandom().nextInt(17) - 8,
                    level().getRandom().nextInt(5) - 2,
                    level().getRandom().nextInt(17) - 8
            );

            if (!level().hasChunkAt(target)) {
                continue;
            }

            Path path = getNavigation().createPath(target, 0);

            if (path != null && path.canReach()) {
                return path;
            }
        }

        return null;
    }
    private Path findMiningPath(BlockPos target) {
        Path bestPath = null;
        double bestDistance = Double.MAX_VALUE;

        Direction[] directions = {
                Direction.NORTH,
                Direction.SOUTH,
                Direction.EAST,
                Direction.WEST
        };

        int[] yOffsets = {3,2, 1, 0, -1,-2,-3};

        for (int yOffset : yOffsets) {
            for (Direction direction : directions) {
                BlockPos standPos = target.relative(direction).above(yOffset);

                if (!level().hasChunkAt(standPos)
                        || !level().hasChunkAt(standPos.above())
                        || !level().hasChunkAt(standPos.below())) {
                    continue;
                }

                BlockState feet = level().getBlockState(standPos);
                BlockState head = level().getBlockState(standPos.above());
                BlockState floor = level().getBlockState(standPos.below());

                boolean feetBlocked =
                        !feet.getCollisionShape(level(), standPos).isEmpty();

                boolean headBlocked =
                        !head.getCollisionShape(level(), standPos.above()).isEmpty();

                boolean noFloor =
                        floor.getCollisionShape(level(), standPos.below()).isEmpty();

                if (feetBlocked || headBlocked || noFloor) {
                    continue;
                }

                Path path = getNavigation().createPath(standPos, 0);

                if (path == null) {
                    continue;
                }

                if (!path.canReach()) {
                    continue;
                }

                double distance = standPos.distToCenterSqr(position());

                if (distance < bestDistance) {
                    bestDistance = distance;
                    bestPath = path;
                }
            }
        }
        return bestPath;
    }
    /** Mining Code End*/

    /** Hunting Code, this is gonna be the easiest one */

    private ItemEntity huntingDropTarget;
    private ItemEntity huntingDropFailedItem;
    private boolean huntingDropPathStarted;
    private int huntingDropRetryCooldown;
    private int huntingWanderCooldown;
    private static final int HUNTING_DROP_SEARCH_RADIUS = 12;
    private static final int HUNTING_DROP_SELECTION_MARGIN = 2;
    private boolean isHuntingTask() {
        return storedTask == PowersD4C.HUNTING_ANIMALS
                || storedTask == PowersD4C.HUNTING_MONSTERS
                || storedTask == PowersD4C.HUNTING_PLAYERS;
    }

    private boolean isValidHuntingTarget(LivingEntity entity) {
        return isValidHuntingTargetType(entity)
                && isInsideHuntingSelection(
                entity.getX(),
                entity.getY(),
                entity.getZ()
        );
    }
    private boolean isValidHuntingTargetType(LivingEntity entity) {
        if (entity == null || entity == this || !entity.isAlive()) {
            return false;
        }

        if (letsNotAttackOurMasterOrPeers(entity)) {
            return false;
        }

        if (!canFocusOnFighting(entity)) {
            return false;
        }
        if (!isInsideHuntingSelection(
                entity.getX(),
                entity.getY(),
                entity.getZ())) {
            return false;
        }
        return switch (storedTask) {
            case PowersD4C.HUNTING_ANIMALS ->
                    entity instanceof Animal || entity instanceof WaterAnimal;

            case PowersD4C.HUNTING_MONSTERS ->
                    entity instanceof Monster;

            case PowersD4C.HUNTING_PLAYERS ->
                    entity instanceof Player;

            default -> false;
        };
    }

    private boolean isInsideHuntingSelection(double x, double y, double z) {
        if (altStartBlockPos == null || altEndBlockPos == null) {
            return false;
        }

        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX());
        int maxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY());
        int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        return x >= minX && x <= maxX + 1
                && y >= minY && y <= maxY + 1
                && z >= minZ && z <= maxZ + 1;
    }

    private void resetHuntingTask() {
        huntingDropTarget = null;
        huntingDropFailedItem = null;

        huntingDropPathStarted = false;
        huntingDropRetryCooldown = 0;
        huntingWanderCooldown = 0;
    }

    private void tickHuntingTask() {
        if (altStartBlockPos == null || altEndBlockPos == null) {
            resetHuntingTask();
            getNavigation().stop();
            return;
        }

        LivingEntity target = getTarget();

        if (!isValidHuntingTargetType(target)) {
            setTarget(null);
        } else {
            return;
        }

        if (huntingDropRetryCooldown > 0) {
            huntingDropRetryCooldown--;

            if (huntingDropRetryCooldown == 0) {
                huntingDropFailedItem = null;
            }
        }

        if (tickHuntingDrops()) {
            return;
        }

        if (huntingWanderCooldown > 0) {
            huntingWanderCooldown--;
            return;
        }

        if (!getNavigation().isDone()) {
            return;
        }

        Path path = findHuntingWanderPath();

        if (path != null && path.canReach()) {
            getNavigation().moveTo(path, 1.0D);
            huntingWanderCooldown = 20;
        } else {
            huntingWanderCooldown = 40;
        }
    }

    private boolean tickHuntingDrops() {
        if (huntingDropTarget != null) {
            ItemEntity item = huntingDropTarget;

            if (!item.isAlive()
                    || item.getItem().isEmpty()
                    || !isInsideHuntingSelection(
                    item.getX(),
                    item.getY(),
                    item.getZ())) {
                huntingDropTarget = null;
                huntingDropPathStarted = false;
                return false;
            }

            if (distanceToSqr(item) <= 2.25D) {
                touch(item);

                getNavigation().stop();

                huntingDropTarget = null;
                huntingDropPathStarted = false;

                if (item.isAlive() && !item.getItem().isEmpty()) {
                    huntingDropFailedItem = item;
                    huntingDropRetryCooldown = 20;
                }

                return false;
            }

            if (huntingDropPathStarted && getNavigation().isDone()) {
                huntingDropFailedItem = item;
                huntingDropRetryCooldown = 20;

                huntingDropTarget = null;
                huntingDropPathStarted = false;
                return false;
            }

            if (!huntingDropPathStarted) {
                Path path = getNavigation().createPath(item.blockPosition(), 0);

                if (path == null || !path.canReach()) {
                    huntingDropFailedItem = item;
                    huntingDropRetryCooldown = 20;

                    huntingDropTarget = null;
                    return false;
                }

                getNavigation().moveTo(path, 1.0D);
                huntingDropPathStarted = true;
            }

            return true;
        }

        if (huntingDropRetryCooldown > 0) {
            return false;
        }

        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX())
                - HUNTING_DROP_SELECTION_MARGIN;
        int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY())
                - HUNTING_DROP_SELECTION_MARGIN;
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ())
                - HUNTING_DROP_SELECTION_MARGIN;

        int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX())
                + HUNTING_DROP_SELECTION_MARGIN;
        int maxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY())
                + HUNTING_DROP_SELECTION_MARGIN;
        int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ())
                + HUNTING_DROP_SELECTION_MARGIN;

        List<ItemEntity> items = level().getEntitiesOfClass(
                ItemEntity.class,
                getBoundingBox().inflate(HUNTING_DROP_SEARCH_RADIUS),
                item -> item.isAlive()
                        && !item.hasPickUpDelay()
                        && !item.getItem().isEmpty()
                        && item != huntingDropFailedItem
                        && item.getX() >= minX
                        && item.getX() <= maxX + 1
                        && item.getY() >= minY
                        && item.getY() <= maxY + 1
                        && item.getZ() >= minZ
                        && item.getZ() <= maxZ + 1
        );

        ItemEntity closest = null;
        double closestDistance = Double.MAX_VALUE;

        for (ItemEntity item : items) {
            double distance = item.distanceToSqr(this);

            if (distance < closestDistance) {
                closestDistance = distance;
                closest = item;
            }
        }

        if (closest != null) {
            huntingDropTarget = closest;
            huntingDropPathStarted = false;
            return tickHuntingDrops();
        }

        return false;
    }

    private Path findHuntingWanderPath() {
        int minX = Math.min(altStartBlockPos.getX(), altEndBlockPos.getX());
        int minY = Math.min(altStartBlockPos.getY(), altEndBlockPos.getY());
        int minZ = Math.min(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        int maxX = Math.max(altStartBlockPos.getX(), altEndBlockPos.getX());
        int maxY = Math.max(altStartBlockPos.getY(), altEndBlockPos.getY());
        int maxZ = Math.max(altStartBlockPos.getZ(), altEndBlockPos.getZ());

        for (int i = 0; i < 24; i++) {
            int x = Mth.floor(minX + getRandom().nextDouble() * (maxX - minX + 1));
            int y = Mth.floor(minY + getRandom().nextDouble() * (maxY - minY + 1));
            int z = Mth.floor(minZ + getRandom().nextDouble() * (maxZ - minZ + 1));

            BlockPos target = new BlockPos(x, y, z);

            if (!level().hasChunkAt(target)) {
                continue;
            }

            Path path = getNavigation().createPath(target, 0);

            if (path != null && path.canReach()) {
                return path;
            }
        }

        return null;
    }

    /** Hunting Code End*/
    //Selection Task Block
    public BlockPos altStartBlockPos = null;
    //Selection Task Block END
    public BlockPos altEndBlockPos = null;

    //Whatever is stored here on the server will be fed to subsequent clones given via packets
    public byte storedTask = 0;
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("safeCopy",getSafeCopy());

        ListTag listTag = new ListTag();

        for(int i = 0; i < this.inventory.getContainerSize(); ++i) {
            ItemStack itemStack = this.inventory.getItem(i);
            if (!itemStack.isEmpty()) {
                CompoundTag compoundTag2 = new CompoundTag();
                compoundTag2.putByte("Slot", (byte)i);
                itemStack.save(compoundTag2);
                listTag.add(compoundTag2);
            }
        }

        tag.put("Items", listTag);
        if (altStartBlockPos != null && altEndBlockPos != null){
            tag.putInt("altStartBlockPosX",altStartBlockPos.getX());
            tag.putInt("altStartBlockPosY",altStartBlockPos.getY());
            tag.putInt("altStartBlockPosZ",altStartBlockPos.getZ());
            tag.putInt("altEndBlockPosX",altEndBlockPos.getX());
            tag.putInt("altEndBlockPosY",altEndBlockPos.getY());
            tag.putInt("altEndBlockPosZ",altEndBlockPos.getZ());
        } else {
            tag.remove("altStartBlockPosX");
            tag.remove("altStartBlockPosY");
            tag.remove("altStartBlockPosZ");
            tag.remove("altEndBlockPosX");
            tag.remove("altEndBlockPosY");
            tag.remove("altEndBlockPosZ");
        }
        tag.putByte("storedTask",storedTask);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("safeCopy", 10)) {
            setSafeCopy(tag.getBoolean("safeCopy"));
        }
        ListTag listTag = tag.getList("Items", 10);

        for(int i = 0; i < listTag.size(); ++i) {
            CompoundTag compoundTag2 = listTag.getCompound(i);
            int j = compoundTag2.getByte("Slot") & 255;
            if (j < this.inventory.getContainerSize()) {
                this.inventory.setItem(j, ItemStack.of(compoundTag2));
            }
        }
        storedTask = tag.getByte("storedTask");

        if (tag.contains("altStartBlockPosX") && tag.contains("altEndBlockPosX")) {
            altStartBlockPos = new BlockPos(
                    tag.getInt("altStartBlockPosX"),
                    tag.getInt("altStartBlockPosY"),
                    tag.getInt("altStartBlockPosZ")
            );
            altEndBlockPos = new BlockPos(
                    tag.getInt("altEndBlockPosX"),
                    tag.getInt("altEndBlockPosY"),
                    tag.getInt("altEndBlockPosZ")
            );
        }
        this.reassessWeaponGoal();
    }
    public SlotAccess getSlot(int i) {
        int k = i - 500;
        return k < this.inventory.getContainerSize() ? SlotAccess.forContainer(this.inventory, k) : super.getSlot(i);
    }

    public boolean hasInventoryChanged(Container p_149512_) {
        return this.inventory != p_149512_;
    }

    public int getInventoryColumns() {
        return 5;
    }
    private boolean isValidTarget(LivingEntity entity) {
        if (entity == null || entity == this) {
            return false;
        }

        if (letsNotAttackOurMasterOrPeers(entity)) {
            return false;
        }

        if (isHuntingTask()) {
            return isValidHuntingTarget(entity);
        }

        if (!canFocusOnFighting(entity)) {
            return false;
        }

        if (entity instanceof Enemy && !(entity instanceof Creeper)
                && !(entity instanceof EnderMan)) {
            return true;
        }

        if (learnedAnnihilator != null) {
            if (entity.getLastHurtByMob() != null &&
                    entity.getLastHurtByMob().getUUID().equals(learnedAnnihilator)) {
                return true;
            }

            if (entity instanceof CloneEntity clone &&
                    clone.getTarget() != null &&
                    clone.getTarget().getUUID().equals(learnedAnnihilator)) {
                return true;
            }
        }

        return false;
    }


    public boolean shouldFight(){
        return (storedTask != PowersD4C.FARMING && storedTask != PowersD4C.MINING && storedTask != PowersD4C.BUILDING);
    }

    public boolean canFocusOnFighting(@Nullable Entity entity) {

        if (entity == null) {
            return false;
        }

        if (isBeingAnnihilated()) {
            return false;
        }

        if (!shouldFight()){
            return false;
        }

        return true;
    }

    public static final int STRATEGY_NORMAL = 0;
    public static final int STRATEGY_BACKING_AWAY = 1;
    public static final int STRATEGY_FLEEING = 2;
    public static final int STRATEGY_ACKNOWLEDGING = 3;
    public static final int STRATEGY_AVOIDING = 4;

    public int acknowledgeTicks = 0;
    public int sneakCooldown = 0;
    public int sneakTicks = 0;
    public int annihilationTicks = 0;
    public int jumpCooldown = 20;

    @Nullable
    private UUID learnedAnnihilator;

    public int ticksSinceSwitch = 0;

    public static int getCloneLimit(){
        return ClientNetworking.getAppropriateConfig().d4cSettings.cloneLimit;
    }
    @Override
    public void tick() {
        if (this.level().isClientSide) {
            if (getSpawned()){
                ticksSinceSwitch++;
            }
        } else {
            if (swingCD > 0){
                swingCD--;
            }if (shootCD > 0){
                shootCD--;
            }if (reloadCD > 0){
                reloadCD--;
            }
            ItemStack $$6 = this.getItemInHand(InteractionHand.MAIN_HAND);
            if ($$6.getItem() instanceof FirearmItem) {
                int ammoCount = FirearmItem.getAmmo2($$6);
                if ($$6.getItem() instanceof FirearmItem fi) {
                    if (ammoCount <= 0 && !(this.onBulletCooldown())) {
                        if (!this.isReloading()) {
                            fi.setReloading($$6, true);
                            if ($$6.getItem() instanceof TommyGunItem) {
                                setReloadCD(fi.getReloadCooldown(this)+40);
                            } else {
                                setReloadCD(fi.getReloadCooldown(this)+20);
                            }
                            ((StandUser) this).roundabout$getStandPowers().playSoundsIfNearby(fi.getReloadSound(), 10, false);
                        } else {
                            fi.inventoryTick($$6,level(),this,0,true);
                        }
                    }
                }
            }
            if (tickCount % 15 == 0){
                AABB $$0 = this.getBoundingBox().inflate(64, 64, 64);
                List<? extends D4CCloneEntity> $$1 = this.level().getNearbyEntities(D4CCloneEntity.class, MainUtil.plsWorkTargetting2, this, $$0);
                int iterator = 0;
                for (D4CCloneEntity $$3 : $$1) {
                    if (getPlayerUUID().isPresent() && $$3.getPlayerUUID().isPresent()) {
                        if (getPlayerUUID().equals($$3.getPlayerUUID())){
                            iterator++;
                        }
                    }
                }
                if (iterator > getCloneLimit() && tickCount > 100){
                    peaceOut();
                }
            }

            if (getSpawned()){
                ticksSinceSwitch++;
            }
            Player pl = getPlayer();
            if (pl != null){
                if (letsNotAttackOurMasterOrPeers(pl)){
                    if ((((StandUser)pl).roundabout$getStandPowers() instanceof PowersD4C pd4c)){
                        if (pl.distanceTo(this) < 30){
                            LivingEntity hurt = pl.getLastHurtMob();
                            LivingEntity hurtBy = pl.getLastHurtByMob();
                            if (hurt != null && hurt.isAlive()){
                                setTarget(hurt);
                            } else if (hurtBy != null && hurtBy.isAlive()){
                                setTarget(hurtBy);
                            }
                        }
                    }
                }
            }
        }

        super.tick();

        if (this.level().isClientSide) {
            return;
        }

        Entity annihilator = getAnnihilating();

        // =========================================================
        // CURRENTLY BEING ANNIHILATED
        // =========================================================

        if (annihilator != null && annihilator.isAlive()) {

            // Remember who did this to us.
            learnedAnnihilator = annihilator.getUUID();

            annihilationTicks++;


            if (annihilationTicks < 35) {
                setStrategy(STRATEGY_NORMAL);
                return;
            }

            if (annihilationTicks < 75) {
                setStrategy(STRATEGY_BACKING_AWAY);
                backAwayFrom(annihilator);
                return;
            }

            setStrategy(STRATEGY_FLEEING);
            fleeFrom(annihilator);

            return;
        }


        if (getStrategy() == STRATEGY_FLEEING && learnedAnnihilator != null) {
            startAcknowledging();
            return;
        }


        if (getStrategy() == STRATEGY_ACKNOWLEDGING) {

            Entity learned = getLearnedAnnihilator();

            if (learned != null && learned.isAlive()) {
                acknowledgeAnnihilator(learned);
            } else {
                setStrategy(STRATEGY_NORMAL);
            }

            return;
        }


        if (learnedAnnihilator != null) {

            Entity learned = getLearnedAnnihilator();

            if (learned != null && learned.isAlive()) {
                setStrategy(STRATEGY_AVOIDING);
                avoidAnnihilator(learned);
                return;
            }
        }

        annihilationTicks = 0;
        setStrategy(STRATEGY_NORMAL);

        if (storedTask != PowersD4C.FARMING) {
            farmTarget = null;
            scanCurrentPoint = 0;
            scanTotalBlocks = 0;
            farmTargetTicks = 0;
        }
        if (storedTask != PowersD4C.MINING) {
            resetMiningTask();
        }
        if (storedTask != PowersD4C.BUILDING && buildTaskActive) {
            resetBuildTask();
        }
        if (!isHuntingTask()) {
            resetHuntingTask();
        }

        if (storedTask == PowersD4C.FOLLOW) {
            if (getPlayer() != null && (!(((StandUser)getPlayer()).roundabout$getStandPowers()
                    instanceof PowersD4C pd4c) || getPlayer().isRemoved())){
                storedTask = 0;
            }
            if (isOffWeapon){
                isOffWeapon = false;
                setItemSlot(EquipmentSlot.MAINHAND, summonItem);
            }
        } else if (isHuntingTask()) {
            if (isOffWeapon){
                isOffWeapon = false;
                setItemSlot(EquipmentSlot.MAINHAND, summonItem);
            }
            tickHuntingTask();
        } else if (storedTask == PowersD4C.FARMING) {
            tickFarmTask();
        } else if (storedTask == PowersD4C.BUILDING) {
            tickBuildTask();
        } else if (storedTask == PowersD4C.MINING) {
            tickMiningTask();
        } else {
            if (isOffWeapon){
                isOffWeapon = false;
                setItemSlot(EquipmentSlot.MAINHAND, summonItem);
            }
        }

    }

    public boolean figuredItOut(){
        return annihilationTicks >= 75;
    }
    private void startAcknowledging() {
        setStrategy(STRATEGY_ACKNOWLEDGING);

        acknowledgeTicks = 40 + this.getRandom().nextInt(41);

        sneaksRemaining = 0;
        float sneakChance = this.getRandom().nextFloat();

        if (sneakChance < 0.2F) {
            sneaksRemaining = 0; // no greeting
        } else if (sneakChance < 0.4F) {
            sneaksRemaining = 1;
        } else {
            sneaksRemaining = 2;
        }

        sneakCooldown = 20 + this.getRandom().nextInt(10);
        sneakTicks = 0;

        this.getNavigation().stop();

        this.setDeltaMovement(
                0,
                this.getDeltaMovement().y,
                0
        );

        stopSneaking();
    }

    private void stopSneaking() {
        this.setShiftKeyDown(false);

        if (this.getPose() == Pose.CROUCHING) {
            this.setPose(Pose.STANDING);
        }

        sneakTicks = 0;
    }
    private int sneaksRemaining = 0;
    @Nullable
    public Entity getLearnedAnnihilator() {
        if (learnedAnnihilator == null) {
            return null;
        }

        return ((ServerLevel) this.level()).getEntity(learnedAnnihilator);
    }

    private void faceEntity(Entity entity) {
        Vec3 look = entity.getEyePosition().subtract(this.getEyePosition());

        if (look.lengthSqr() < 0.001D) {
            return;
        }

        float yaw = (float)(Mth.atan2(
                look.z,
                look.x
        ) * (180F / Math.PI)) - 90F;

        float pitch = (float)-(Mth.atan2(
                look.y,
                Math.sqrt(look.x * look.x + look.z * look.z)
        ) * (180F / Math.PI));

        this.setYRot(yaw);
        this.setYHeadRot(yaw);
        this.setYBodyRot(yaw);

        this.yRotO = yaw;

        this.setXRot(pitch);
    }

    @Nullable
    private Player interactedPlayer;

    public void setInteractedPlayer(@Nullable Player $$0) {
        boolean $$1 = this.getInteractedPlayer() != null && $$0 == null;
        this.interactedPlayer = $$0;
        if ($$1) {
            this.stopInteraction();
        }

    }
    @Nullable
    public Player getInteractedPlayer() {
        return this.interactedPlayer;
    }
    protected void stopInteraction() {
        this.setInteractedPlayer((Player)null);
    }

    private void acknowledgeAnnihilator(Entity entity) {

        if (entity == null || !entity.isAlive()) {
            stopSneaking();
            setStrategy(STRATEGY_NORMAL);
            return;
        }

        this.getNavigation().stop();

        this.setDeltaMovement(
                0,
                this.getDeltaMovement().y-0.1,
                0
        );

        faceEntity(entity);

        acknowledgeTicks--;

        if (sneakTicks > 0) {

            sneakTicks--;

            this.setShiftKeyDown(true);
            this.setPose(Pose.CROUCHING);

            return;
        }

        this.setShiftKeyDown(false);

        if (this.getPose() == Pose.CROUCHING) {
            this.setPose(Pose.STANDING);
        }

        if (sneaksRemaining > 0) {

            sneakCooldown--;

            if (sneakCooldown <= 0) {

                sneakTicks = 2 + this.getRandom().nextInt(3);

                sneaksRemaining--;

                sneakCooldown = 8 + this.getRandom().nextInt(14);
            }
        }

        if (acknowledgeTicks <= 0) {

            stopSneaking();

            setStrategy(STRATEGY_AVOIDING);
        }
    }

    private Vec3 fleeDirection = Vec3.ZERO;
    private int fleeDirectionCooldown = 0;
    private void backAwayFrom(Entity entity) {
        Vec3 away = this.position().subtract(entity.position());

        if (away.lengthSqr() < 0.0001D) {
            return;
        }

        away = away.normalize();

        // Don't go absolutely full speed yet.
        double speed = 0.08D;

        Vec3 movement = new Vec3(
                away.x * speed,
                this.getDeltaMovement().y-0.1,
                away.z * speed
        );

        this.setDeltaMovement(movement);
    }

    private void fleeFrom(Entity entity) {

        if (fleeDirectionCooldown <= 0 || fleeDirection.lengthSqr() < 0.001D) {

            Vec3 away = this.position().subtract(entity.position());

            if (away.lengthSqr() < 0.0001D) {
                return;
            }

            away = away.normalize();

            double side = (this.getRandom().nextDouble() - 0.5D) * 1.2D;

            fleeDirection = new Vec3(
                    away.x - away.z * side,
                    -0.1,
                    away.z + away.x * side
            ).normalize();

            fleeDirectionCooldown = 10 + this.getRandom().nextInt(21);

            // Only set a new navigation target when we
            // actually choose a new escape direction.
            double distance = 12.0D + this.getRandom().nextDouble() * 8.0D;

            this.getNavigation().moveTo(
                    this.getX() + fleeDirection.x * distance,
                    this.getY(),
                    this.getZ() + fleeDirection.z * distance,
                    1.5D
            );
        } else {
            fleeDirectionCooldown--;
        }

        if (jumpCooldown > 0) {
            jumpCooldown--;
        }

        if (this.onGround() && jumpCooldown <= 0) {
            this.jumpFromGround();

            jumpCooldown = 10 + this.getRandom().nextInt(200);
        }
    }


    public void aiStep() {
        this.updateSwingTime();
        if (this.getHealth() > 0.0F && !this.isSpectator()) {
            AABB aabb;
            if (this.isPassenger() && !this.getVehicle().isRemoved()) {
                aabb = this.getBoundingBox().minmax(this.getVehicle().getBoundingBox()).inflate(1.0D, 0.0D, 1.0D);
            } else {
                aabb = this.getBoundingBox().inflate(1.0D, 0.5D, 1.0D);
            }

            List<Entity> list = this.level().getEntities(this, aabb);
            List<Entity> list1 = Lists.newArrayList();

            for(int i = 0; i < list.size(); ++i) {
                Entity entity = list.get(i);
                if (entity.getType() == EntityType.EXPERIENCE_ORB) {
                    list1.add(entity);
                } else if (!entity.isRemoved()) {
                    this.touch(entity);
                }
            }

            if (!list1.isEmpty()) {
                this.touch(Util.getRandom(list1, this.random));
            }
        }
        super.aiStep();
    }
    public void die(DamageSource sauce) {
        resetMiningOverlayOnly();
        if (!this.isRemoved() && !this.dead) {
            dropAll();
        }
        super.die(sauce);
    }
    public void dropAll() {
        for(int i = 0; i < this.inventory.getContainerSize(); ++i) {
            ItemStack itemStack = this.inventory.getItem(i);
            if (!itemStack.isEmpty()) {
                double d = this.getEyeY() - (double)0.3F;
                ItemEntity itemEntity = new ItemEntity(this.level(), this.getX(), d, this.getZ(), itemStack);
                itemEntity.setPickUpDelay(40);
                float f = this.random.nextFloat() * 0.5F;
                float g = this.random.nextFloat() * ((float)Math.PI * 2F);
                itemEntity.setDeltaMovement((double)(-Mth.sin(g) * f), (double)0.2F, (double)(Mth.cos(g) * f));
                level().addFreshEntity(itemEntity);
            }
        }
        this.inventory.clearContent();
    }

    private void touch(Entity entity) {
        if (entity instanceof ItemEntity item){
            if (!this.level().isClientSide) {
                ItemStack $$1 = item.getItem();
                Item $$2 = $$1.getItem();
                int $$3 = $$1.getCount();
                if (((IItemEntityAccess)item).roundabout$getPickupDelay() == 0 &&
                        (((IItemEntityAccess)item).roundabout$getTarget() == null ||
                                ((IItemEntityAccess)item).roundabout$getTarget().equals(this.getUUID()))) {
                    if (inventory.canAddItem($$1)) {
                        inventory.addItem($$1);
                        this.take(item, $$3);
                        item.discard();

                        this.onItemPickup(item);
                    }
                }

            }
        }
    }
    private void avoidAnnihilator(Entity entity) {
        double distance = this.distanceTo(entity);

        // We're comfortably outside the danger zone.
        // Do nothing.
        if (distance > 8.0D) {
            return;
        }

        Vec3 away = this.position().subtract(entity.position());

        if (away.lengthSqr() < 0.001D) {
            return;
        }

        away = away.normalize();

        // Only move far enough to get back outside the boundary.
        double distanceToMove = Math.max(1.5D, 8.0D - distance);

        double targetX = this.getX() + away.x * distanceToMove;
        double targetZ = this.getZ() + away.z * distanceToMove;

        this.getNavigation().moveTo(
                targetX,
                this.getY(),
                targetZ,
                1.0D
        );
    }


    public boolean isBeingAnnihilated(){
        return ((IEntityAndData)this).rdbt$getNearAlt()  != null;
    }
    public Entity getAnnihilating(){
        return ((IEntityAndData)this).rdbt$getNearAlt();
    }
    @Override
    protected void defineSynchedData() {
        if (!this.entityData.hasItem(STRATEGY)) {
            super.defineSynchedData();
            this.entityData.define(STRATEGY, 0);
            this.entityData.define(DATA_ID_FLAGS, (byte)0);
            this.entityData.define(SAFE_COPY, false);
            this.entityData.define(SPAWNED, false);
            this.entityData.define(IS_CHARGING_CROSSBOW, false);
        }
    }
    public boolean getSafeCopy(){
        return entityData.get(SAFE_COPY);
    }
    public void setSafeCopy(boolean spawned){
        entityData.set(SAFE_COPY,spawned);
    }
    public boolean getSpawned(){
        return entityData.get(SPAWNED);
    }
    public void setSpawned(boolean spawned){
        entityData.set(SPAWNED,spawned);
    }
    public int getStrategy(){
        return entityData.get(STRATEGY);
    }
    public void setStrategy(int strategy){
        if (strategy != STRATEGY_ACKNOWLEDGING){
            stopSneaking();
        }
        entityData.set(STRATEGY,strategy);
    }



    @Override
    public void remove(RemovalReason $$0) {
        super.remove($$0);
    }

    @Override
    protected void jumpFromGround() {
        Vec3 $$0 = this.getDeltaMovement();
        this.setDeltaMovement($$0.x, (double)this.getJumpPower(), $$0.z);
        if (this.isSprinting()) {
            float $$1 = this.getYRot() * (float) (Math.PI / 180.0);
            this.setDeltaMovement(this.getDeltaMovement().add((double)(-Mth.sin($$1) * 0.4F), 0, (double)(Mth.cos($$1) * 0.4F)));
        }

        this.hasImpulse = true;
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 1).
                add(Attributes.FOLLOW_RANGE, 48.0D);
    }

    @Override
    public void containerChanged(Container p_30548_) {
        this.updateContainerEquipment();
    }
    protected void updateContainerEquipment() {
        if (!this.level().isClientSide) {
            this.setFlag(4, !this.inventory.getItem(0).isEmpty());
        }
    }
    private static final EntityDataAccessor<Byte> DATA_ID_FLAGS = SynchedEntityData.defineId(D4CCloneEntity.class, EntityDataSerializers.BYTE);


    protected boolean getFlag(int p_30648_) {
        return (this.entityData.get(DATA_ID_FLAGS) & p_30648_) != 0;
    }

    protected void setFlag(int p_30598_, boolean p_30599_) {
        byte b0 = this.entityData.get(DATA_ID_FLAGS);
        if (p_30599_) {
            this.entityData.set(DATA_ID_FLAGS, (byte)(b0 | p_30598_));
        } else {
            this.entityData.set(DATA_ID_FLAGS, (byte)(b0 & ~p_30598_));
        }

    }

    public void openCustomInventoryScreen(Player player) {
        if (!this.level().isClientSide) {
            ((IPlayerEntityServer)player).roundabout$openD4CCloneInventory(this, this.inventory);
        }
    }

    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (getPlayerUUID().isPresent()) {
            if (player.getUUID().equals(getPlayerUUID().get())) {
                if (((StandUser)player).roundabout$getStandPowers() instanceof PowersD4C pd4c && pd4c.isInSelectionMode
                    || !((StandUser)player).roundabout$getActive()
                ) {
                    if (((StandUser)player).roundabout$getStandPowers() instanceof PowersD4C pd4c){
                        setInteractedPlayer(player);
                        this.openCustomInventoryScreen(player);
                        return InteractionResult.sidedSuccess(this.level().isClientSide);
                    }
                }
            }
        }


        return super.mobInteract(player, hand);
    }

    @Nullable
    public Entity changeDimension(ServerLevel p_35295_) {
        stopInteraction();
        return super.changeDimension(p_35295_);
    }

    @Override
    public ItemStack getProjectile(ItemStack $$0) {
        if ($$0.getItem() instanceof ProjectileWeaponItem) {
            Predicate<ItemStack> $$1 = ((ProjectileWeaponItem)$$0.getItem()).getSupportedHeldProjectiles();
            ItemStack $$2 = ProjectileWeaponItem.getHeldProjectile(this, $$1);
            return $$2.isEmpty() ? new ItemStack(Items.ARROW) : $$2;
        } else {
            return ItemStack.EMPTY;
        }
    }
    @Override
    public void performRangedAttack(LivingEntity livingEntity, float f) {
        if (getPlayer() != null && ((StandUser)getPlayer()).roundabout$getStandPowers() instanceof
                PowersD4C pd4){
            if (Math.random() < 0.33) {
                pd4.addEXP(1, livingEntity);
            }
        }
        if (getItemBySlot(EquipmentSlot.MAINHAND).getItem() instanceof CrossbowItem){
            if (getItemBySlot(EquipmentSlot.MAINHAND).getItem() instanceof IronBallCrossbowItem){
                IronBallCrossbowItem.performShooting(this.level(), this, InteractionHand.MAIN_HAND,
                        getItemBySlot(EquipmentSlot.MAINHAND), 1.6f,
                        13);
            } else {
                CrossbowItem.performShooting(this.level(), this, InteractionHand.MAIN_HAND,
                        getItemBySlot(EquipmentSlot.MAINHAND), 1.6f,
                        13);
            }

            this.onCrossbowAttackPerformed();
            return;
        }
        Direction gravityDirection = GravityAPI.getGravityDirection(livingEntity);
        ItemStack $$2 = this.getProjectile(this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, Items.BOW)));
        AbstractArrow $$3 = this.getArrow($$2, f);
        double $$4 = livingEntity.position().add(RotationUtil.vecPlayerToWorld(0.0D, livingEntity.getBbHeight() * 0.3333333333333333D, 0.0D, gravityDirection)).x - this.getX();
        double $$5 = livingEntity.position().add(RotationUtil.vecPlayerToWorld(0.0D, livingEntity.getBbHeight() * 0.3333333333333333D, 0.0D, gravityDirection)).y - $$3.getY();
        double $$6 = livingEntity.position().add(RotationUtil.vecPlayerToWorld(0.0D, livingEntity.getBbHeight() * 0.3333333333333333D, 0.0D, gravityDirection)).z - this.getZ();
        double $$7 = Math.sqrt(Math.sqrt($$4 * $$4 + $$6 * $$6));
        $$3.shoot($$4, $$5 + $$7 * 0.2F, $$6, 1.6F, (float)(14 - this.level().getDifficulty().getId() * 4));
        this.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
        this.level().addFreshEntity($$3);
    }
    protected AbstractArrow getArrow(ItemStack itemStack, float f) {
        return ProjectileUtil.getMobArrow(this, itemStack, f);
    }

    public boolean canFireProjectileWeapon(ProjectileWeaponItem $$0) {
        return $$0 instanceof CrossbowItem;
    }

    public boolean isChargingCrossbow() {
        return (Boolean)this.entityData.get(IS_CHARGING_CROSSBOW);
    }
    @Override
    public void setChargingCrossbow(boolean b) {
        this.entityData.set(IS_CHARGING_CROSSBOW, b);
    }

    @Override
    public void shootCrossbowProjectile(LivingEntity livingEntity, ItemStack itemStack, Projectile projectile, float v) {
        this.shootCrossbowProjectile(this, livingEntity, projectile, v, 1.6F);
    }

    @Override
    public void onCrossbowAttackPerformed() {
        this.noActionTime = 0;
    }

    public void applyCooldown(){
        ItemStack weapon = getItemInHand(InteractionHand.MAIN_HAND);

        double attackSpeed = 4.0;

        for (AttributeModifier modifier : weapon.getAttributeModifiers(EquipmentSlot.MAINHAND)
                .get(Attributes.ATTACK_SPEED)) {
            attackSpeed += modifier.getAmount();
        }

        int cooldown = (int) Math.ceil(20.0 / attackSpeed);
        cooldown+=7;
        swingCD = Math.max(cooldown,11);
    }
    public int swingCD = 0;

    public int shootCD = 0;
    public int getReloadCD = 0;
    public void setBulletCooldown(int cd) {
        shootCD = cd;
    }
    public boolean onBulletCooldown(){
        return shootCD > 0;
    }
    public int reloadCD = 0;
    @Override
    public void setReloadCD(int cd) {
        reloadCD = cd;
    }
    @Override
    public boolean isOnReloadingCD(){
        return reloadCD > 0;
    }
    public boolean isReloading(){
        ItemStack $$6 = this.getMainHandItem();
        if ($$6.getItem() instanceof FirearmItem fi){
            return fi.isReloading($$6);
        }
        return false;
    }
}
