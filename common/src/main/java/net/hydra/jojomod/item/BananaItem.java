package net.hydra.jojomod.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class BananaItem extends Item {
    public BananaItem(Properties $$0) {
        super($$0);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack $$0, Level $$1, LivingEntity $$2) {
        super.finishUsingItem($$0, $$1, $$2);
        if ($$2 instanceof ServerPlayer $$3) {
            CriteriaTriggers.CONSUME_ITEM.trigger($$3, $$0);
            $$3.awardStat(Stats.ITEM_USED.get(this));
        }

        if ($$0.isEmpty()) {
            return new ItemStack(ModItems.BANANA_PEEL);
        } else {
            if ($$2 instanceof Player $$5 && !$$5.getAbilities().instabuild) {
                ItemStack $$4 = new ItemStack(ModItems.BANANA_PEEL);
                if (!$$5.getInventory().add($$4)) {
                    $$5.drop($$4, false);
                }
            }

            return $$0;
        }
    }
}
