package net.hydra.jojomod.item.corpse_parts;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.event.HallowedData;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.CorpseParts;
import net.hydra.jojomod.event.index.FateTypes;
import net.hydra.jojomod.event.index.SpinThrowOptions;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ClientConfig;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;

import static net.hydra.jojomod.util.MainUtil.sendParticlesIfPossible;

public abstract class AbstractCorpsePart extends Item {
    public AbstractCorpsePart(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        IPlayerEntity playerData = (IPlayerEntity) player;
        HallowedData data = playerData.rdbt$getHallowedData();
        CorpseParts part = getCorpsePart();

        if (FateTypes.isHallowed(player) && data.hasPart(part)) {
            return InteractionResultHolder.fail(stack);
        }

        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!(entity instanceof Player player)) {
            return stack;
        }

        IPlayerEntity playerData = (IPlayerEntity) player;
        HallowedData data = playerData.rdbt$getHallowedData();
        CorpseParts part = getCorpsePart();

        boolean isHallowed = FateTypes.isHallowed(player);
        boolean hasPart = data.hasPart(part);

        if (isHallowed && hasPart) {
            return stack;
        }

        // turns the scan shot thing on when first obtaining an eye
        boolean isEye = part == CorpseParts.LEFT_EYE || part == CorpseParts.RIGHT_EYE;
        boolean hadEye = data.hasPart(CorpseParts.LEFT_EYE) || data.hasPart(CorpseParts.RIGHT_EYE);
        if (isEye && !hadEye && level.isClientSide()) {
            ClientConfig clientConfig = ConfigManager.getClientConfig();
            if (clientConfig != null && clientConfig.dynamicSettings != null) {
                int current = clientConfig.dynamicSettings.spinThrowConfig == null
                        ? 0
                        : clientConfig.dynamicSettings.spinThrowConfig;
                int updated = current | (1 << SpinThrowOptions.SCAN_SHOT.bitIndex);
                if (updated != current) {
                    clientConfig.dynamicSettings.spinThrowConfig = updated;
                    ConfigManager.saveClientConfig();
                }
            }
            if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
                spin.spinConfigPacket();
            }
        }
        if (!level.isClientSide()) {
            if (!isHallowed) {
                playerData.roundabout$setFate((byte) FateTypes.HALLOWED.ordinal());
            }
            if (!hasPart) {
                data.obtainPart(part);
            }
            S2CPacketUtil.beamHallowedData(player);
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }

        return stack;
    }

    // for the glowy particle thing
    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingUseDuration) {
        if (level.isClientSide()) {
            return;
        }

        int elapsed = getUseDuration(stack) - remainingUseDuration;
        if (elapsed >= 4 && remainingUseDuration % 8 == 0) {
            RandomSource random = entity.getRandom();
            float degToRad = (float) Math.PI / 180F;
            Vec3 vel = new Vec3((random.nextFloat() - 0.5D) * 0.1D, random.nextDouble() * 0.1D + 0.1D, 0.0D);
            vel = vel.xRot(-entity.getXRot() * degToRad);
            vel = vel.yRot(-entity.getYRot() * degToRad);

            double ySpread = (-random.nextFloat()) * 0.6D - 0.3D;
            Vec3 pos = new Vec3((random.nextFloat() - 0.5D) * 0.3D, ySpread, 0.6D);
            pos = pos.xRot(-entity.getXRot() * degToRad);
            pos = pos.yRot(-entity.getYRot() * degToRad);
            pos = pos.add(entity.getX(), entity.getEyeY(), entity.getZ());

            sendParticlesIfPossible(entity, level, ModParticles.REQUIEM_FLARE, pos.x, pos.y, pos.z,
                    0, vel.x, vel.y, vel.z, 0.2);
        }
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable("item.roundabout.corpse_part");
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(
                Component.translatable(this.getDescriptionId() + ".desc")
                        .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC)
        );
    }

    @Override
    public boolean isEnchantable(ItemStack p_41456_) { return false; }
    @Override
    public UseAnim getUseAnimation(ItemStack $$0) { return UseAnim.BOW; }
    @Override
    public int getUseDuration(ItemStack stack) {
        return 40;
    }

    // Override this to define what corpse part it is. obviously...
    public abstract CorpseParts getCorpsePart();
}