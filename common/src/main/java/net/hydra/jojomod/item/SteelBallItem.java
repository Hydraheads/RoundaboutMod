package net.hydra.jojomod.item;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.projectile.SteelBallEntity;
import net.hydra.jojomod.entity.projectile.WreckingBallEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.index.SpinThrowOptions;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public class SteelBallItem extends Item implements DyeableLeatherItem {
    public static final int DEFAULT_COLOR = 0x52B748;
    private static final Map<UUID, Set<UUID>> CONTACT_HIT_TARGETS = new HashMap<>();
    public static final String TAG_GOLDEN_RATIO = "GoldenRatio";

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
        if (!level.isClientSide) {
            CONTACT_HIT_TARGETS.remove(player.getUUID());
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(itemStack);
    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack stack, int remainingUseDuration) {
        if (level.isClientSide || !(livingEntity instanceof Player player)) {
            return;
        }
        if (!canUseSteelBall(player)) {
            CONTACT_HIT_TARGETS.remove(player.getUUID());
            player.stopUsingItem();
            return;
        }
        boolean goldenRatio = ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers sp
                && sp.isGoldenRatioActive();
        setGoldenRatioTag(stack, goldenRatio);
        applySpinContact(level, player);
    }

    private void applySpinContact(Level level, Player player) {
        Vec3 forward = player.getLookAngle().scale(0.5);
        AABB touchBox = player.getBoundingBox().inflate(0.35).move(forward);

        List<LivingEntity> targets = level.getEntitiesOfClass(
                LivingEntity.class,
                touchBox,
                target -> target != player
                        && target.isAlive()
                        && !target.isSpectator()
                        && !target.isInvulnerable()
                        && !(target instanceof StandEntity)
                        && !PowerTypes.isInADifferentExistence(target, player)
        );

        if (targets.isEmpty()) {
            return;
        }

        Set<UUID> hitTargets = CONTACT_HIT_TARGETS.computeIfAbsent(player.getUUID(), id -> new HashSet<>());

        for (LivingEntity target : targets) {
            if (!hitTargets.add(target.getUUID())) {
                continue;
            }

            SpinGeneralPowers spinPowers = null;
            if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers sp) {
                spinPowers = sp;
                if (level.isClientSide) {
                    sp.spinConfigPacket();
                }
            }

            if (SpinThrowOptions.MEDICAL_BALL.isEnabled(spinPowers.getThrowConfig())) {
                target.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0));
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0));
            }
            else if (!(target instanceof OwnableEntity TA && TA.getOwner() != null && TA.getOwner().is(player))){
                target.addEffect(new MobEffectInstance(ModEffects.CRIPPLED, 100, 0));
                float strength = 1.3f + level.random.nextFloat() * 0.15f;
                MainUtil.takeDeterminedKnockbackWithY(player, target, strength);
            }

            level.playSound(null, target.blockPosition(), ModSounds.HARPOON_HIT_EVENT, SoundSource.PLAYERS, 0.85F, 1.2F);
        }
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
            boolean goldenRatio = spinPowers != null && spinPowers.isGoldenRatioActive();
            SteelBallEntity steelBall = this.createProjectile(level, player, itemStack);
            steelBall.isThrown = true;
            steelBall.setReturnSlot(hand == InteractionHand.OFF_HAND ? 40 : player.getInventory().selected);
            steelBall.setThrowType(throwType);
            if (spinPowers != null) {
                steelBall.setThrowConfigMask(spinPowers.getThrowConfig());
            }

            if (steelBall instanceof WreckingBallEntity) {
                throwType = SpinGeneralPowers.THROW_STRAIGHT;
                // most likely not needed since wrecking balls can't even obtain the golden ratio, but it's good to have redundancy
                goldenRatio = false;
            }

            steelBall.setGoldenRatio(goldenRatio);

            float speedMult = goldenRatio ? 1.35F : 1.0F;

            switch (throwType) {
                case SpinGeneralPowers.THROW_BOOMERANG -> {
                    steelBall.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.55F * speedMult, 0.15F);
                    if (spinPowers != null) {
                        spinPowers.setActiveBoomerang(steelBall);
                    }
                }
                case SpinGeneralPowers.THROW_SPIRAL -> {
                    steelBall.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.15F * speedMult, 0.2F);
                }
                default -> { // THROW_STRAIGHT
                    steelBall.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 2.2F * speedMult, 0.5F);
                }
            }

            level.addFreshEntity(steelBall);
            level.playSound(null, player.blockPosition(), ModSounds.HARPOON_THROW_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
            player.swing(InteractionHand.MAIN_HAND, true);

            setGoldenRatioTag(itemStack, false);
            if (spinPowers != null) {
                spinPowers.setGoldenRatioActive(false);
            }
            itemStack.shrink(1);
            player.stopUsingItem();
            CONTACT_HIT_TARGETS.remove(player.getUUID());
        }
    }

    protected SteelBallEntity createProjectile(Level level, Player player, ItemStack itemStack) {
        return new SteelBallEntity(level, player, itemStack);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int timeLeft) {
        if (!level.isClientSide && livingEntity instanceof Player player) {
            setGoldenRatioTag(stack, false);
            if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers sp) {
                sp.setGoldenRatioActive(false);
            }
            CONTACT_HIT_TARGETS.remove(player.getUUID());
            if (player.getUseItem() != player.getMainHandItem()) {
                player.stopUsingItem();
            }
        }
    }

    private static void setGoldenRatioTag(ItemStack stack, boolean active) {
        if (active) {
            if (!stack.hasTag() || !stack.getTag().getBoolean(TAG_GOLDEN_RATIO)) {
                stack.getOrCreateTag().putBoolean(TAG_GOLDEN_RATIO, true);
            }
        } else if (stack.hasTag() && stack.getTag().contains(TAG_GOLDEN_RATIO)) {
            stack.getTag().remove(TAG_GOLDEN_RATIO);
            if (stack.getTag().isEmpty()) {
                stack.setTag(null);
            }
        }
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.SPYGLASS;
    };
}