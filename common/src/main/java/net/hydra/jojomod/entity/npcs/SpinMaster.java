package net.hydra.jojomod.entity.npcs;

import net.hydra.jojomod.access.IActionMerchant;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.SpinUser;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.LookAtTradingPlayerGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TradeWithPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class SpinMaster extends AbstractVillager implements IActionMerchant {
    private static final EntityDataAccessor<Integer> DATA_SPINNING_EMERALD_TICKS =
            SynchedEntityData.defineId(SpinMaster.class, EntityDataSerializers.INT);

    public SpinMaster(EntityType<? extends AbstractVillager> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.5D)
                .add(Attributes.FOLLOW_RANGE, 48.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new TradeWithPlayerGoal(this));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Zombie.class, 8.0F, 0.5D, 0.5D));
        this.goalSelector.addGoal(1, new PanicGoal(this, 0.5D));
        this.goalSelector.addGoal(1, new LookAtTradingPlayerGoal(this));
        this.goalSelector.addGoal(2, new MoveTowardsRestrictionGoal(this, 0.35D));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 0.35D));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Mob.class, 8.0F));
        this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_SPINNING_EMERALD_TICKS, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SpinningEmeraldTicks", this.getSpinningEmeraldTicks());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("SpinningEmeraldTicks")) {
            this.setSpinningEmeraldTicks(tag.getInt("SpinningEmeraldTicks"));
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        int spinTicks = this.getSpinningEmeraldTicks();
        if (spinTicks > 0) {
            if (!this.level().isClientSide()) {
                this.setSpinningEmeraldTicks(spinTicks - 1);
            } else if (this.tickCount % 4 == 0) {
                double yawRad = Math.toRadians(this.yBodyRot);
                double handX = this.getX() - Math.sin(yawRad) * 0.4D + (Math.random() * 0.36 - 0.18);
                double handY = this.getY() + 1.05D + (Math.random() * 0.36 - 0.18);
                double handZ = this.getZ() + Math.cos(yawRad) * 0.4D + (Math.random() * 0.36 - 0.18);
                this.level().addParticle(ModParticles.GOLDEN_SPIRAL, handX, handY, handZ, 0.08D, 0.08D, 0.08D);
            }
        }
    }

    // does the action and clears the stuff or whatever
    @Override
    public void rdbt$onActionTrade(String actionId, ServerPlayer player) {
        if ("learn_spin".equals(actionId)) {
            ((SpinUser) player).roundabout$setHasSpin(true);
            PowerTypes.setPowerType(player, (byte) PowerTypes.SPIN.ordinal());
            this.setSpinningEmeraldTicks(100);
            player.closeContainer();
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (this.isAlive() && !this.isTrading() && !this.isBaby()) {
            if (!this.level().isClientSide()) {
                if (this.getOffers().isEmpty()) {
                    return InteractionResult.sidedSuccess(false);
                }
                this.setTradingPlayer(player);
                this.openTradingScreen(player, this.getDisplayName(), 1);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide());
        }
        return super.mobInteract(player, hand);
    }

    @Override
    protected void updateTrades() {
        ItemStack learnSpinIcon = new ItemStack(Items.ENCHANTED_BOOK);
        // TODO: change this to a translatable
        learnSpinIcon.setHoverName(Component.literal("SPINNING SPINNINNNGGGG").withStyle(ChatFormatting.GREEN));

        this.rdbt$addActionOffer(
                new ItemStack(Items.EMERALD, 10),
                ItemStack.EMPTY,
                learnSpinIcon,
                "learn_spin",
                1,
                10
        );
    }

    @Override
    public void notifyTrade(MerchantOffer offer) {
        this.rdbt$handleActionTrade(offer);
        super.notifyTrade(offer);
    }

    @Override
    protected void rewardTradeXp(MerchantOffer offer) {
        if (offer.shouldRewardExp()) {
            int xp = 3 + this.random.nextInt(4);
            this.level().addFreshEntity(new net.minecraft.world.entity.ExperienceOrb(
                    this.level(), this.getX(), this.getY() + 0.5D, this.getZ(), xp
            ));
        }
    }

    @Override
    public boolean showProgressBar() {
        return false;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isTrading() ? SoundEvents.VILLAGER_TRADE : SoundEvents.VILLAGER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.VILLAGER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.VILLAGER_DEATH;
    }

    @Override
    protected SoundEvent getTradeUpdatedSound(boolean isYesSound) {
        return isYesSound ? SoundEvents.VILLAGER_YES : SoundEvents.VILLAGER_NO;
    }

    @Override
    public SoundEvent getNotifyTradeSound() {
        return SoundEvents.VILLAGER_YES;
    }

    // used to spin the emerald

    public int getSpinningEmeraldTicks() {
        return this.entityData.get(DATA_SPINNING_EMERALD_TICKS);
    }

    public void setSpinningEmeraldTicks(int ticks) {
        this.entityData.set(DATA_SPINNING_EMERALD_TICKS, Math.max(0, ticks));
    }

    public boolean isSpinningEmerald() {
        return this.getSpinningEmeraldTicks() > 0;
    }


}