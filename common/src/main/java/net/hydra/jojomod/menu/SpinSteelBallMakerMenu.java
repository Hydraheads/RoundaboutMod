package net.hydra.jojomod.menu;

import net.hydra.jojomod.item.ModItems;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class SpinSteelBallMakerMenu extends AbstractContainerMenu {
    public static MenuType<SpinSteelBallMakerMenu> MENU_TYPE;

    private static final int IRON_COST = 4;
    private static final int IRON_SLOT = 0;
    private static final int RESULT_SLOT = 1;
    private static final int INV_SLOT_START = 2;
    private static final int INV_SLOT_END = 29;
    private static final int HOTBAR_SLOT_START = 29;
    private static final int HOTBAR_SLOT_END = 38;

    private final Container inputContainer = new SimpleContainer(1) {
        @Override
        public void setChanged() {
            super.setChanged();
            SpinSteelBallMakerMenu.this.slotsChanged(this);
        }
    };
    private final ResultContainer resultContainer = new ResultContainer();

    public SpinSteelBallMakerMenu(int containerId, Inventory playerInventory) {
        super(ModMenus.STEEL_BALL_MAKER, containerId);

        this.addSlot(new Slot(this.inputContainer, 0, 17, 33) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(Items.IRON_INGOT) || stack.is(ModItems.STEEL_BALL);
            }
        });

        this.addSlot(new Slot(this.resultContainer, 0, 131, 34) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                return hasEnoughIron() || hasSteelBall();
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                if (hasEnoughIron()) {
                    SpinSteelBallMakerMenu.this.inputContainer.removeItem(0, IRON_COST);
                } else if (hasSteelBall()) {
                    SpinSteelBallMakerMenu.this.inputContainer.removeItem(0, 1);
                }
                updateResult();
                super.onTake(player, stack);
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 10 + col * 18, 84 + row * 18));
            }
        }

        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 10 + col * 18, 142));
        }
    }

    private boolean hasEnoughIron() {
        ItemStack iron = this.inputContainer.getItem(0);
        return iron.is(Items.IRON_INGOT) && iron.getCount() >= IRON_COST;
    }

    private boolean hasSteelBall() {
        ItemStack ball = this.inputContainer.getItem(0);
        return ball.is(ModItems.STEEL_BALL);
    }

    private void updateResult() {
        if (hasEnoughIron()) {
            this.resultContainer.setItem(0, new ItemStack(ModItems.STEEL_BALL));
        } else if (hasSteelBall()) {
            this.resultContainer.setItem(0, new ItemStack(ModItems.WRECKING_BALL));
        } else {
            this.resultContainer.setItem(0, ItemStack.EMPTY);
        }
    }

    @Override
    public void slotsChanged(Container container) {
        super.slotsChanged(container);
        if (container == this.inputContainer) {
            updateResult();
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();

            if (index == RESULT_SLOT) {
                if (!this.moveItemStackTo(stack, INV_SLOT_START, HOTBAR_SLOT_END, true)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickCraft(stack, result);
            } else if (index == IRON_SLOT) {
                if (!this.moveItemStackTo(stack, INV_SLOT_START, HOTBAR_SLOT_END, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (stack.is(Items.IRON_INGOT) || stack.is(ModItems.STEEL_BALL)) {
                if (!this.moveItemStackTo(stack, IRON_SLOT, IRON_SLOT + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (index < HOTBAR_SLOT_START) {
                if (!this.moveItemStackTo(stack, HOTBAR_SLOT_START, HOTBAR_SLOT_END, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(stack, INV_SLOT_START, HOTBAR_SLOT_START, false)) {
                return ItemStack.EMPTY;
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
        }
        return result;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        if (!player.level().isClientSide()) {
            this.clearContainer(player, this.inputContainer);
        }
    }
}