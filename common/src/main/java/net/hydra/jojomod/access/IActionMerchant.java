package net.hydra.jojomod.access;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;

public interface IActionMerchant extends Merchant {

    // this is just an interface that lets merchant screens do something special after trading
    // primarily used on the spin master

    String ACTION_ID_TAG = "roundabout.ActionId";

    // do something special like grant spin
    void rdbt$onActionTrade(String actionId, ServerPlayer player);

    default void rdbt$addActionOffer(
            ItemStack costA,
            ItemStack costB,
            ItemStack displayIcon,
            String actionId,
            int maxUses,
            int xp
    ) {
        ItemStack taggedIcon = displayIcon.copy();
        taggedIcon.getOrCreateTag().putString(ACTION_ID_TAG, actionId);
        this.getOffers().add(new MerchantOffer(costA, costB, taggedIcon, maxUses, xp, 0.0F));
    }

    default void rdbt$handleActionTrade(MerchantOffer offer) {
        Player trader = this.getTradingPlayer();
        ItemStack result = offer.getResult();
        if (trader instanceof ServerPlayer serverPlayer && rdbt$hasActionTag(result)) {
            String actionId = result.getTag().getString(ACTION_ID_TAG);
            rdbt$removeActionIcon(serverPlayer);
            this.rdbt$onActionTrade(actionId, serverPlayer);

            // check for shift click
            serverPlayer.server.execute(() -> {
                rdbt$removeActionIcon(serverPlayer);
                serverPlayer.inventoryMenu.sendAllDataToRemote();
                serverPlayer.containerMenu.broadcastChanges();
            });
        }
    }

    // removes whatever you traded for
    private static void rdbt$removeActionIcon(ServerPlayer player) {
        ItemStack carried = player.containerMenu.getCarried();
        if (rdbt$hasActionTag(carried)) {
            player.containerMenu.setCarried(ItemStack.EMPTY);
        }

        Inventory inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            if (rdbt$hasActionTag(inv.getItem(i))) {
                inv.setItem(i, ItemStack.EMPTY);
            }
        }
        player.containerMenu.broadcastChanges();
    }

    private static boolean rdbt$hasActionTag(ItemStack stack) {
        return !stack.isEmpty() && stack.hasTag() && stack.getTag().contains(ACTION_ID_TAG);
    }
}