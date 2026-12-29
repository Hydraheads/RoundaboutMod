package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.util.cmoon.HeldItemLock;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Witch.class)
public abstract class WitchPotionLockMixin {
    @Shadow @Final private static AttributeModifier SPEED_MODIFIER_DRINKING;

    @Inject(method = "setUsingItem", at = @At("HEAD"), cancellable = true)
    private void cmoon$checkPotion(boolean drinking, CallbackInfo ci) {
        Witch witch = (Witch) (Object) this;
        if (drinking && HeldItemLock.potionBlocked(witch)) {
            witch.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
            ci.cancel();
        }
    }

    @Inject(method = "aiStep", at = @At("TAIL"))
    private void cmoon$clearDrinkingSlowdown(CallbackInfo ci) {
        Witch witch = (Witch) (Object) this;
        if (HeldItemLock.potionBlocked(witch)) {
            var speed = witch.getAttribute(Attributes.MOVEMENT_SPEED);
            if (speed != null) speed.removeModifier(SPEED_MODIFIER_DRINKING);
        }
    }
}
