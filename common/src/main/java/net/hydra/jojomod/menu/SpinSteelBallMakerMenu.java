package net.hydra.jojomod.menu;

import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.SteelBallItem;
import net.hydra.jojomod.item.WreckingBallItem;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public class SpinSteelBallMakerMenu extends AbstractContainerMenu {
    private static final int IRON_COST = 4;
    private static final int CRAFT_SLOT = 0;
    private static final int BALL_SLOT = 1;
    private static final int DYE_SLOT = 2;
    private static final int RESULT_SLOT = 3;
    private static final int INV_SLOT_START = 4;
    private static final int INV_SLOT_END = 31;
    private static final int HOTBAR_SLOT_START = 31;
    private static final int HOTBAR_SLOT_END = 40;

    private final Container inputContainer = new SimpleContainer(3) {
        @Override
        public void setChanged() {
            super.setChanged();
            SpinSteelBallMakerMenu.this.slotsChanged(this);
        }
    };
    private final ResultContainer resultContainer = new ResultContainer();

    public SpinSteelBallMakerMenu(int containerId, Inventory playerInventory) {
        super(ModMenus.STEEL_BALL_MAKER, containerId);

        this.addSlot(new Slot(this.inputContainer, CRAFT_SLOT, 17, 33) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(Items.IRON_INGOT) || stack.is(ModItems.STEEL_BALL);
            }
        });

        this.addSlot(new Slot(this.inputContainer, BALL_SLOT, 42, 17) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof SteelBallItem;
            }
        });

        this.addSlot(new Slot(this.inputContainer, DYE_SLOT, 42, 50) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof DyeItem
                        || WreckingBallItem.SATELLITE_MINERALS.containsKey(stack.getItem());
            }
        });

        this.addSlot(new Slot(this.resultContainer, 0, 131, 34) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                return isIronToSteel() || isSteelToWrecking() || isDyeRecipe();
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                if (isIronToSteel()) {
                    SpinSteelBallMakerMenu.this.inputContainer.removeItem(CRAFT_SLOT, IRON_COST);
                } else if (isSteelToWrecking()) {
                    SpinSteelBallMakerMenu.this.inputContainer.removeItem(CRAFT_SLOT, 1);
                } else if (isDyeRecipe()) {
                    SpinSteelBallMakerMenu.this.inputContainer.removeItem(BALL_SLOT, 1);
                    SpinSteelBallMakerMenu.this.inputContainer.removeItem(DYE_SLOT, 1);
                }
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

    private boolean isIronToSteel() {
        ItemStack stack = this.inputContainer.getItem(CRAFT_SLOT);
        return stack.is(Items.IRON_INGOT) && stack.getCount() >= IRON_COST;
    }

    private boolean isSteelToWrecking() {
        return this.inputContainer.getItem(CRAFT_SLOT).is(ModItems.STEEL_BALL);
    }

    private boolean isDyeRecipe() {
        ItemStack ball = this.inputContainer.getItem(BALL_SLOT);
        ItemStack modifier = this.inputContainer.getItem(DYE_SLOT);
        if (!(ball.getItem() instanceof SteelBallItem) || modifier.isEmpty()) {
            return false;
        }
        if (modifier.getItem() instanceof DyeItem) {
            return true;
        }
        return ball.getItem() instanceof WreckingBallItem
                && WreckingBallItem.SATELLITE_MINERALS.containsKey(modifier.getItem());
    }

    private void updateResult() {
        ItemStack out = ItemStack.EMPTY;

        if (isIronToSteel()) {
            out = new ItemStack(ModItems.STEEL_BALL);
        } else if (isSteelToWrecking()) {
            ItemStack craftInput = this.inputContainer.getItem(CRAFT_SLOT);
            out = new ItemStack(ModItems.WRECKING_BALL);
            if (craftInput.getItem() instanceof DyeableLeatherItem oldBall
                    && oldBall.hasCustomColor(craftInput)
                    && out.getItem() instanceof DyeableLeatherItem newBall) {
                newBall.setColor(out, oldBall.getColor(craftInput));
            }
        } else if (isDyeRecipe()) {
            ItemStack ball = this.inputContainer.getItem(BALL_SLOT);
            ItemStack modifier = this.inputContainer.getItem(DYE_SLOT);
            out = ball.copy();
            out.setCount(1);

            if (modifier.getItem() instanceof DyeItem dye) {
                out = DyeableLeatherItem.dyeArmor(out, List.of(dye));
            } else if (out.getItem() instanceof WreckingBallItem wreckingBall) {
                Item mineral = modifier.getItem();
                int color = WreckingBallItem.SATELLITE_MINERALS.get(mineral);
                wreckingBall.setSatelliteColor(out, color, mineral.getDescriptionId());
            }
        }

        this.resultContainer.setItem(0, out);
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
            } else if (index < RESULT_SLOT) {
                if (!this.moveItemStackTo(stack, INV_SLOT_START, HOTBAR_SLOT_END, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (stack.is(ModItems.STEEL_BALL)) {
                if (this.inputContainer.getItem(DYE_SLOT).getItem() instanceof DyeItem) {
                    if (!this.moveItemStackTo(stack, BALL_SLOT, BALL_SLOT + 1, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (!this.moveItemStackTo(stack, CRAFT_SLOT, CRAFT_SLOT + 1, false)
                        && !this.moveItemStackTo(stack, BALL_SLOT, BALL_SLOT + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (stack.is(ModItems.WRECKING_BALL)) {
                if (!this.moveItemStackTo(stack, BALL_SLOT, BALL_SLOT + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (stack.is(Items.IRON_INGOT)) {
                int target = this.inputContainer.getItem(BALL_SLOT).getItem() instanceof WreckingBallItem
                        ? DYE_SLOT
                        : CRAFT_SLOT;
                if (!this.moveItemStackTo(stack, target, target + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (stack.getItem() instanceof DyeItem
                    || WreckingBallItem.SATELLITE_MINERALS.containsKey(stack.getItem())) {
                if (!this.moveItemStackTo(stack, DYE_SLOT, DYE_SLOT + 1, false)) {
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