package net.hydra.jojomod.mixin.whitesnake.inventory;

import net.hydra.jojomod.entity.projectile.SteelBallEntity;
import net.hydra.jojomod.event.powers.whitesnake.WhitesnakeControlInventory;
import net.hydra.jojomod.entity.stand.WhitesnakeEntity;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Inventory.class)
public abstract class InventorySelectedItemMixin {
    @Shadow @Final public Player player;
    @Shadow @Final public NonNullList<ItemStack> items;

    @Inject(method = "add(ILnet/minecraft/world/item/ItemStack;)Z", at = @At("HEAD"), cancellable = true)
    private void roundaboutWhitesnake$pickupItem(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        ItemEntity item = WhitesnakeControlInventory.getPickupItem();
        if (item != null && item.getItem() == stack && WhitesnakeControlInventory.isActive(player)) {
            cir.setReturnValue(WhitesnakeControlInventory.insert(player, stack) > 0);
        }
    }

    @Inject(method = "getSelected", at = @At("HEAD"), cancellable = true)
    private void roundaboutWhitesnake$getSelected(CallbackInfoReturnable<ItemStack> cir) {
        WhitesnakeEntity stand = WhitesnakeControlInventory.controlledStand(player);
        if (stand != null && stand.isMeltingModeActive()) {
            cir.setReturnValue(ItemStack.EMPTY);
        } else if (stand != null) {
            cir.setReturnValue(WhitesnakeControlInventory.getSelected(player));
        }
    }

    // steel ball inventory slot reservation after throwing a steel ball
    @Inject(method = "getFreeSlot", at = @At("HEAD"), cancellable = true)
    private void roundabout$skipReservedSlots(CallbackInfoReturnable<Integer> cir) {
        if (this.player == null || this.player.level().isClientSide) {
            return;
        }
        if (!SteelBallEntity.hasReservedSlots(this.player.getUUID())) {
            return;
        }
        for (int i = 0; i < this.items.size(); i++) {
            if (this.items.get(i).isEmpty()
                    && !SteelBallEntity.isSlotReserved(this.player.getUUID(), i)) {
                cir.setReturnValue(i);
                return;
            }
        }
        cir.setReturnValue(-1);
    }
}
