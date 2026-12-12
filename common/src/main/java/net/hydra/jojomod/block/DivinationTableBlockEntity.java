package net.hydra.jojomod.block;

import net.hydra.jojomod.menu.DivinationTableMenu;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DivinationTableBlockEntity extends BlockEntity
        implements Container, MenuProvider {

    private NonNullList<ItemStack> items =
            NonNullList.withSize(1, ItemStack.EMPTY);

    public DivinationTableBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.DIVINATION_TABLE_BLOCK_ENTITY, pos, state);
    }

    @Override
    public AbstractContainerMenu createMenu(
            int containerId,
            Inventory inventory,
            Player player
    ) {
        return new DivinationTableMenu(
                containerId,
                inventory,
                new SimpleContainer(1),
                ContainerLevelAccess.create(level, worldPosition)
        );
    }

    @Override
    public int getContainerSize() {
        return 1;
    }
    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        if (slot != 0) {
            return false;
        }

        if (!stack.is(net.hydra.jojomod.item.ModItems.STAND_ARROW)
                && !stack.is(net.hydra.jojomod.item.ModItems.STAND_BEETLE_ARROW)) {
            return false;
        }

        if (stack.getDamageValue() >= stack.getMaxDamage()) {
            return false;
        }

        CompoundTag tag = stack.getTagElement("StandDisc");

        return tag == null || !tag.contains("DiscItem");
    }
    @Override
    public boolean isEmpty() {
        return items.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public ItemStack getItem(int slot) {
        return items.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack stack = ContainerHelper.removeItem(items, slot, amount);
        if (!stack.isEmpty()) setChanged();
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(items, slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        items.set(slot, stack);
        if (stack.getCount() > getMaxStackSize()) {
            stack.setCount(getMaxStackSize());
        }
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void clearContent() {
        for (int i = 0; i < items.size(); i++) {
            items.set(i, ItemStack.EMPTY);
        }
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        ContainerHelper.saveAllItems(tag, items);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        ContainerHelper.loadAllItems(tag, items);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.jojomod.divination_table");
    }
}