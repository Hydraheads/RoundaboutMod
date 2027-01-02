package net.hydra.jojomod.powers.power_types.spin;

import net.hydra.jojomod.entity.projectile.SpinThrownItemEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public interface SpinThrowBehavior {

    default float getSpeed() {
        return 1.6F;
    }

    default float getGravity() {
        return 0.03F;
    }

    default int getMaxBounces() {
        return 0;
    }

    default boolean shouldDropItemOnFinish() {
        return false;
    }

    default void onThrow(SpinThrownItemEntity projectile, LivingEntity thrower, ItemStack stack) {
    }

    default void onTick(SpinThrownItemEntity projectile) {
    }

    default void onHitEntity(SpinThrownItemEntity projectile, EntityHitResult result) {
    }

    default void onHitBlock(SpinThrownItemEntity projectile, BlockHitResult result) {
    }

    default int getReturnAfterTicks() {
        return -1;
    }

    default boolean shouldHoldPosition(SpinThrownItemEntity projectile) {
        return false;
    }

    default ItemStack getDisplayItem(SpinThrownItemEntity projectile) {
        return projectile.getItem();
    }

    // im not even actually sure if there are any more entities besides the chicken that might need to be used for the renderer. oh well.
    default EntityType<?> getDisplayEntityType(SpinThrownItemEntity projectile) {
        return null;
    }

    // to be used in conjunction with getDisplayEntityType for things like adult vs baby mobs, sheep wool colors, etc. again, idk if i'll ever need this again.
    default void configureDisplayEntity(SpinThrownItemEntity projectile, Entity displayEntity) {
    }
}