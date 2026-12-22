package net.hydra.jojomod.mixin.spin;

import net.hydra.jojomod.item.SteelBallItem;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.crafting.ArmorDyeRecipe;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ArmorDyeRecipe.class)
public class SpinDyeMixin {
    // stops steel balls from being dyeable in the crafting menu since there's the dedicated crafting menu for it
    @Inject(method = "matches(Lnet/minecraft/world/inventory/CraftingContainer;Lnet/minecraft/world/level/Level;)Z", at = @At("HEAD"), cancellable = true)
    private void roundabout$blockSteelBallDyeing(CraftingContainer container, Level level, CallbackInfoReturnable<Boolean> cir) {
        for (int i = 0; i < container.getContainerSize(); i++) {
            if (container.getItem(i).getItem() instanceof SteelBallItem) {
                cir.setReturnValue(false);
                return;
            }
        }
    }
}