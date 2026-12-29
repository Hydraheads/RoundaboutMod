package net.hydra.jojomod.item;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

public class StandArrowShardItem extends Item {

    public static final int LEVELS_REQUIRED = 15;

    public StandArrowShardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack shard = player.getItemInHand(hand);

        if (!((StandUser) player).roundabout$getStandDisc().isEmpty()) {
            if (!level.isClientSide()) {
                player.displayClientMessage(
                        Component.translatable("item.roundabout.stand_arrow.haveStand").withStyle(ChatFormatting.RED), true);
            }
            return InteractionResultHolder.fail(shard);
        }

        if (level.isClientSide()) {
            return InteractionResultHolder.consume(shard);
        }

        boolean enoughLevels = player.experienceLevel >= LEVELS_REQUIRED || player.isCreative();

        ItemStack disc;
        if (enoughLevels) {
            //main y specialized
            disc = rollRandomAny();
        } else {
            // solo specialized
            disc = rollFromPool(false);
        }

        if (disc == null || disc.isEmpty()) {
            player.displayClientMessage(
                    Component.translatable("item.roundabout.stand_arrow.noStandsInPool").withStyle(ChatFormatting.RED), true);
            return InteractionResultHolder.fail(shard);
        }

        if (StandArrowItem.grantStand(disc, player)) {
            level.playSound(null, player.blockPosition(), ModSounds.STAND_ARROW_USE_EVENT, SoundSource.PLAYERS, 1.5F, 1F);
            player.displayClientMessage(
                    Component.translatable("item.roundabout.stand_arrow.acquireStand").withStyle(ChatFormatting.WHITE), true);
            ((IPlayerEntity) player).roundabout$qmessage(1);
            ((ServerLevel) level).sendParticles(ParticleTypes.FIREWORK, player.getX(),
                    player.getY() + player.getEyeHeight(), player.getZ(),
                    20, 0, 0, 0, 0.4);
            player.awardStat(Stats.ITEM_USED.get(this));

            if (!player.isCreative()) {
                shard.shrink(1);
            }
            return InteractionResultHolder.consume(shard);
        }

        return InteractionResultHolder.fail(shard);
    }


    private static @Nullable ItemStack rollRandomAny() {
        List<StandDiscItem> mainPool = ModItems.getStandArrowPool();
        int mainSize = mainPool.size();
        int secSize = ModItems.STAND_ARROW_SECONDARY_STAND_POOL.size();
        int total = mainSize + secSize;
        if (total == 0) return null;

        int index = (int) Math.floor(Math.random() * total);
        Item item = index < mainSize
                ? mainPool.get(index)
                : ModItems.STAND_ARROW_SECONDARY_STAND_POOL.get(index - mainSize);
        return item.getDefaultInstance();
    }

    private static @Nullable ItemStack rollFromPool(boolean primary) {
        List<? extends Item> pool = primary
                ? ModItems.getStandArrowPool()
                : ModItems.STAND_ARROW_SECONDARY_STAND_POOL;
        if (pool.isEmpty()) return null;
        int index = (int) Math.floor(Math.random() * pool.size());
        return pool.get(index).getDefaultInstance();
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.roundabout.stand_arrow_shard.desc", LEVELS_REQUIRED)
                .withStyle(ChatFormatting.GRAY));

    }
}
