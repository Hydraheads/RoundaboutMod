package net.hydra.jojomod.menu;

import net.hydra.jojomod.block.DivinationTableBlock;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandDiscItem;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class DivinationTableMenu extends AbstractContainerMenu {

    private final Container container;
    private final ContainerLevelAccess access;
    public static List<StandDiscItem> getAvailableStands() {
        List<StandDiscItem> stands = new ArrayList<>();

        stands.addAll(ModItems.getStandArrowPool());
        stands.addAll(ModItems.STAND_ARROW_SECONDARY_STAND_POOL);

        return stands;
    }
    // Client constructor
    public DivinationTableMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, new SimpleContainer(1), ContainerLevelAccess.NULL);
    }

    // Server constructor
    public DivinationTableMenu(
            int containerId,
            Inventory inventory,
            Container container,
            ContainerLevelAccess access
    ) {
        super(ModMenus.DIVINATION_TABLE, containerId);

        this.container = container;
        this.access = access;

        checkContainerSize(container, 1);
        container.startOpen(inventory.player);

        this.addSlot(new Slot(container, 0, 108, 18) {

            @Override
            public boolean mayPlace(ItemStack stack) {
                if (!stack.is(ModItems.STAND_ARROW)
                        && !stack.is(ModItems.STAND_BEETLE_ARROW)) {
                    return false;
                }

                if (stack.getDamageValue() >= stack.getMaxDamage()) {
                    return false;
                }

                return true;
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(
                        inventory,
                        col + row * 9 + 9,
                        36 + col * 18,
                        147 + row * 18
                ));
            }
        }

        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(
                    inventory,
                    col,
                    36 + col * 18,
                    205
            ));
        }
    }
    public static int getAwakenCost() {
        return ClientNetworking.getAppropriateConfig().miscellaneousSettings.DivinationTableXPCost;
    }

    @Override
    public boolean clickMenuButton(Player player, int buttonId) {

        if (player.level().isClientSide()) {
            return false;
        }

        List<StandDiscItem> stands = getAvailableStands();

        if (buttonId < 0 || buttonId >= stands.size()) {
            return false;
        }

        ItemStack arrow = container.getItem(0);

        if (arrow.isEmpty()) {
            return false;
        }

        if (!arrow.is(ModItems.STAND_ARROW)
                && !arrow.is(ModItems.STAND_BEETLE_ARROW)) {
            return false;
        }

        if (arrow.getDamageValue() >= arrow.getMaxDamage()) {
            return false;
        }

        if (!player.isCreative() && player.experienceLevel < getAwakenCost()) {
            return false;
        }

        StandDiscItem selected = stands.get(buttonId);
        if (isStandOnArrow(arrow, selected)) {
            return false;
        }
        ItemStack disc = selected.getDefaultInstance();

        arrow.getOrCreateTagElement("StandDisc")
                .put("DiscItem", disc.save(new CompoundTag()));

        if (!player.isCreative()) {
            player.giveExperienceLevels(-getAwakenCost());
        }

        player.level().playSound(
                null,
                player.blockPosition(),
                net.minecraft.sounds.SoundEvents.ENCHANTMENT_TABLE_USE,
                net.minecraft.sounds.SoundSource.PLAYERS,
                1.0F,
                1.0F
        );

        container.setChanged();
        broadcastChanges();

        return true;
    }


    @Override
    public boolean stillValid(Player player) {
        return access.evaluate((level, pos) ->
                        level.getBlockState(pos).getBlock() instanceof DivinationTableBlock
                                && player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= 64.0,
                true);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;

        if (index < 0 || index >= this.slots.size()) {
            return ItemStack.EMPTY;
        }

        Slot slot = this.slots.get(index);

        if (slot == null || !slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = slot.getItem();
        result = stack.copy();

        if (index == 0) {
            if (!this.moveItemStackTo(stack, 1, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else {
            if (!this.moveItemStackTo(stack, 0, 1, false)) {
                return ItemStack.EMPTY;
            }
        }

        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        if (stack.getCount() == result.getCount()) {
            return ItemStack.EMPTY;
        }

        slot.onTake(player, stack);

        return result;
    }

    public static boolean isStandOnArrow(ItemStack arrow, StandDiscItem stand) {
        if (arrow.isEmpty()) return false;
        CompoundTag tag = arrow.getTagElement("StandDisc");
        if (tag == null || !tag.contains("DiscItem", Tag.TAG_COMPOUND)) return false;
        return ItemStack.of(tag.getCompound("DiscItem")).is(stand);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);

        if (!player.level().isClientSide()) {
            ItemStack stack = container.removeItemNoUpdate(0);

            if (!stack.isEmpty()) {
                if (!player.getInventory().add(stack)) {
                    player.drop(stack, false);
                }
            }
        }

        container.stopOpen(player);
    }
}
