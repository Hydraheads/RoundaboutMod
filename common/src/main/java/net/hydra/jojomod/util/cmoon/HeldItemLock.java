package net.hydra.jojomod.util.cmoon;

import net.hydra.jojomod.platform.Services;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class HeldItemLock {
    private static final String KEY = "cmoon_disabled_items";

    private static final String POTION_LOCK = "witch_potion";

    private HeldItemLock() {}

    public static void disable(LivingEntity target, int ticks) {
        if (ticks <= 0 || target.level().isClientSide) return;
        ItemStack held = target.getMainHandItem();
        if (held.isEmpty() && target instanceof Mob) held = target.getOffhandItem();
        if (!held.isEmpty()) {
            long until = lock(target, itemId(held), ticks);
            if (target instanceof Player player) {
                player.getCooldowns().addCooldown(held.getItem(), (int) (until - target.level().getGameTime()));
            }
            if (target.isUsingItem() && target.getUseItem().is(held.getItem())) target.stopUsingItem();
        }
        if (target instanceof Witch witch) {
            if (witch.isDrinkingPotion()) {
                witch.setUsingItem(false);
                witch.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
            }
            lock(witch, POTION_LOCK, ticks);
        }
    }

    private static long lock(LivingEntity target, String id, int ticks) {
        var data = Services.PLATFORM.entityData(target);
        CompoundTag locks = data.getCompound(KEY);
        long until = Math.max(locks.getLong(id), target.level().getGameTime() + ticks);
        locks.putLong(id, until);
        data.put(KEY, locks);
        return until;
    }

    private static String itemId(ItemStack held) {
        return BuiltInRegistries.ITEM.getKey(held.getItem()).toString();
    }

    public static boolean blocked(LivingEntity target, ItemStack held) {
        if (held.isEmpty()) return false;
        if (target.level().isClientSide) return target instanceof Player player
                && player.getCooldowns().isOnCooldown(held.getItem());
        return locked(target, itemId(held));
    }

    public static boolean potionBlocked(Witch witch) {
        return !witch.level().isClientSide && locked(witch, POTION_LOCK);
    }

    private static boolean locked(LivingEntity target, String id) {
        var data = Services.PLATFORM.entityData(target);
        if (!data.contains(KEY)) return false;
        CompoundTag locks = data.getCompound(KEY);
        boolean active = locks.getLong(id) > target.level().getGameTime();
        if (!active) {
            locks.remove(id);
            if (locks.isEmpty()) data.remove(KEY);
        }
        return active;
    }
}
