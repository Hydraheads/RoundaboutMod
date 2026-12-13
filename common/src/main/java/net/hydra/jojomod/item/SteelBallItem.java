package net.hydra.jojomod.item;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.projectile.SteelBallEntity;
import net.hydra.jojomod.entity.projectile.WreckingBallEntity;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class SteelBallItem extends Item implements DyeableLeatherItem {
    public static final int DEFAULT_COLOR = 0x52B748;

    public SteelBallItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getColor(ItemStack stack) {
        CompoundTag displayTag = stack.getTagElement(TAG_DISPLAY);
        return displayTag != null && displayTag.contains(TAG_COLOR, 99)
                ? displayTag.getInt(TAG_COLOR)
                : DEFAULT_COLOR;
    }

    private boolean canUseSteelBall(Player player) {
        return PowerTypes.getPowerType(player) == PowerTypes.SPIN.ordinal()
                && ((IPlayerEntity) player).rdbt$getSpinData().canLearnPaths();
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (!(itemStack.getItem() instanceof SteelBallItem) || !canUseSteelBall(player)) {
            return InteractionResultHolder.fail(itemStack);
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(itemStack);
    }

    public boolean interceptAttack(ItemStack itemStack, Player player) {
        if (player != null && player.getUseItem() != null) {
            if (player.getUseItem() == itemStack) {
                return true;
            }
        }
        return false;
    }

    public void throwSteelBall(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide && player.getCooldowns().isOnCooldown(this)) return;
        if (ClientNetworking.getAppropriateConfig().timeStopSettings.timestopCancelsGuns &&
                ((TimeStop) player.level()).inTimeStopRange(player)) {
            return;
        }

        ItemStack itemStack = player.getItemInHand(hand);
        if (!(itemStack.getItem() instanceof SteelBallItem) || !canUseSteelBall(player)) {
            return;
        }

        byte throwType = SpinGeneralPowers.THROW_STRAIGHT;
        SpinGeneralPowers spinPowers = null;
        if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers sp) {
            spinPowers = sp;
            throwType = sp.getSelectedThrowType();
            if (level.isClientSide) {
                sp.spinConfigPacket();
            }
        }

        player.getCooldowns().addCooldown(this, 10);

        if (!level.isClientSide) {
            SteelBallEntity steelBall = this.createProjectile(level, player, itemStack);
            steelBall.isThrown = true;
            steelBall.setThrowType(throwType);
            if (spinPowers != null) {
                steelBall.setThrowConfigMask(spinPowers.getThrowConfig());
            }

            if (steelBall instanceof WreckingBallEntity) {
                throwType = SpinGeneralPowers.THROW_STRAIGHT;
            }

            switch (throwType) {
                case SpinGeneralPowers.THROW_BOOMERANG -> {
                    steelBall.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.55F, 0.15F);
                    if (spinPowers != null) {
                        spinPowers.setActiveBoomerang(steelBall);
                    }
                }
                case SpinGeneralPowers.THROW_SPIRAL -> {
                    steelBall.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.15F, 0.2F);
                }
                default -> { // THROW_STRAIGHT
                    steelBall.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 2.2F, 0.5F);
                }
            }

            level.addFreshEntity(steelBall);
            level.playSound(null, player.blockPosition(), ModSounds.HARPOON_THROW_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
            player.swing(InteractionHand.MAIN_HAND, true);

            itemStack.shrink(1);
        }
    }

    protected SteelBallEntity createProjectile(Level level, Player player, ItemStack itemStack) {
        return new SteelBallEntity(level, player, itemStack);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int timeLeft) {
        if (!level.isClientSide && livingEntity instanceof Player player) {
            if (player.getUseItem() != player.getMainHandItem()) {
                player.stopUsingItem();
            }
        }
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }
}