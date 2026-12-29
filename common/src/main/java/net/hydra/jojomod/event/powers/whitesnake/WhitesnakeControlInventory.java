package net.hydra.jojomod.event.powers.whitesnake;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.WhitesnakeInventoryAccess;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.ColtRevolverItem;
import net.hydra.jojomod.item.FirearmItem;
import net.hydra.jojomod.item.SnubnoseAmmoItem;
import net.hydra.jojomod.item.SnubnoseRevolverItem;
import net.hydra.jojomod.item.CommandDiscItem;
import net.hydra.jojomod.item.AbstractBodyDiscItem;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.entity.stand.WhitesnakeEntity;
import net.hydra.jojomod.stand.powers.PowersWhitesnake;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.RecordItem;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public final class WhitesnakeControlInventory {
    public static final int SIZE = 9;
    public static final int WEAPON_SLOT = 1;
    public static final int STORAGE_START = 2;
    private static final ThreadLocal<ItemEntity> PICKUP_ITEM = new ThreadLocal<>();

    private WhitesnakeControlInventory() {
    }

    public static boolean isActive(Player player) {
        return controlledStand(player) != null;
    }

    public static WhitesnakeEntity controlledStand(Player player) {
        if (PowersWhitesnake.getWhitesnakePowers(player) == null) return null;
        StandEntity stand = ((StandUser) player).roundabout$getStand();
        if (!(stand instanceof WhitesnakeEntity whitesnake)
                || ((IPlayerEntity) player).roundabout$getControlling() != stand.getId()
                || !stand.isAlive() || stand.isRemoved()) return null;
        return whitesnake;
    }

    public static NonNullList<ItemStack> get(Player player) {
        return ((WhitesnakeInventoryAccess) player).roundaboutWhitesnake$getInventory();
    }

    public static ItemStack getSelected(Player player) {
        int slot = player.getInventory().selected;
        return slot >= 0 && slot < SIZE ? get(player).get(slot) : ItemStack.EMPTY;
    }

    public static boolean isWeapon(ItemStack stack) {
        return stack.getItem() instanceof ColtRevolverItem
                || stack.getItem() instanceof SnubnoseRevolverItem;
    }

    public static boolean isAmmo(ItemStack stack) {
        return stack.getItem() instanceof SnubnoseAmmoItem;
    }

    public static boolean isDisc(ItemStack stack) {
        if (stack.isEmpty()) return false;
        if (stack.getItem() instanceof StandDiscItem
                || stack.getItem() instanceof AbstractBodyDiscItem
                || stack.getItem() instanceof CommandDiscItem
                || stack.getItem() instanceof RecordItem) return true;
        String path = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        return path.endsWith("disc") || path.contains("disc_");
    }

    public static boolean canPickUp(ItemStack stack) {
        return isWeapon(stack) || isAmmo(stack) || isDisc(stack);
    }

    public static boolean isHeldItem(ItemStack stack) {
        return isWeapon(stack) || isDisc(stack);
    }

    public static int insert(Player player, ItemStack source) {
        if (source.isEmpty()) return 0;
        int before = source.getCount();
        NonNullList<ItemStack> inventory = get(player);
        if (isWeapon(source)) {
            if (inventory.get(WEAPON_SLOT).isEmpty()) {
                int moved = Math.min(source.getCount(), source.getMaxStackSize());
                inventory.set(WEAPON_SLOT, source.split(moved));
            }
        } else if (isAmmo(source) || isDisc(source)) {
            for (int i = STORAGE_START; i < SIZE && !source.isEmpty(); i++) {
                ItemStack existing = inventory.get(i);
                if (!existing.isEmpty() && ItemStack.isSameItemSameTags(existing, source)) {
                    int moved = Math.min(source.getCount(), existing.getMaxStackSize() - existing.getCount());
                    if (moved > 0) {
                        existing.grow(moved);
                        source.shrink(moved);
                    }
                }
            }
            for (int i = STORAGE_START; i < SIZE && !source.isEmpty(); i++) {
                if (inventory.get(i).isEmpty()) {
                    int moved = Math.min(source.getCount(), source.getMaxStackSize());
                    inventory.set(i, source.split(moved));
                }
            }
        }
        int inserted = before - source.getCount();
        if (inserted > 0) ((WhitesnakeInventoryAccess) player).roundaboutWhitesnake$syncInventory();
        return inserted;
    }

    public static void pickupNearby(Player player) {
        if (player.level().isClientSide() || getPickupItem() != null) return;
        WhitesnakeEntity stand = controlledStand(player);
        if (stand == null) return;
        for (ItemEntity item : player.level().getEntitiesOfClass(ItemEntity.class,
                stand.getBoundingBox().inflate(1.5D, 1.0D, 1.5D),
                entity -> entity.isAlive() && !entity.hasPickUpDelay()
                        && canPickUp(entity.getItem()))) {
            pickupItem(player, item);
        }
    }

    public static void pickupItem(Player player, ItemEntity item) {
        if (player.level().isClientSide() || getPickupItem() != null || !item.isAlive()
                || item.hasPickUpDelay() || !canPickUp(item.getItem())) return;
        WhitesnakeEntity stand = controlledStand(player);
        if (stand == null || !stand.getBoundingBox().inflate(1.5D, 1.0D, 1.5D)
                .intersects(item.getBoundingBox())) return;
        int before = item.getItem().getCount();
        PICKUP_ITEM.set(item);
        try {
            item.playerTouch(player);
        } finally {
            PICKUP_ITEM.remove();
        }
        if (!item.isRemoved() && item.getItem().getCount() >= before) return;
        player.level().playSound(null, stand.blockPosition(), SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS,
                0.2F, ((player.getRandom().nextFloat() - player.getRandom().nextFloat()) * 0.7F + 1.0F) * 2.0F);
    }

    public static ItemEntity getPickupItem() {
        return PICKUP_ITEM.get();
    }

    public static boolean playPickupAnimation(LivingEntity entity, Entity item, int amount) {
        if (!(entity instanceof Player player) || getPickupItem() != item) return false;
        WhitesnakeEntity stand = controlledStand(player);
        if (stand == null) return false;
        stand.take(item, amount);
        return true;
    }

    public static boolean hasAmmo(Player player) {
        if (player.isCreative()) return true;
        NonNullList<ItemStack> inventory = get(player);
        for (int i = STORAGE_START; i < SIZE; i++) {
            ItemStack stack = inventory.get(i);
            if (isAmmo(stack) && !stack.isEmpty()) return true;
        }
        return false;
    }

    public static int consumeAmmo(Player player, int amount) {
        if (player.isCreative()) return amount;
        NonNullList<ItemStack> inventory = get(player);
        int consumed = 0;
        for (int i = STORAGE_START; i < SIZE && amount > 0; i++) {
            ItemStack stack = inventory.get(i);
            if (!isAmmo(stack)) continue;
            int removed = Math.min(stack.getCount(), amount);
            stack.shrink(removed);
            consumed += removed;
            amount -= removed;
            if (stack.isEmpty()) inventory.set(i, ItemStack.EMPTY);
        }
        if (consumed > 0) ((WhitesnakeInventoryAccess) player).roundaboutWhitesnake$syncInventory();
        return consumed;
    }

    public static void reload(ServerPlayer player) {
        if (!isActive(player)) return;
        ItemStack weapon = getSelected(player);
        if (!(weapon.getItem() instanceof FirearmItem)) return;
        FirearmItem.cycleReload = true;
        try {
            weapon.use(player.level(), player, InteractionHand.MAIN_HAND);
        } finally {
            FirearmItem.cycleReload = false;
        }
    }
}
