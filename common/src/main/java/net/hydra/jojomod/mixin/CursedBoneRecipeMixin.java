package net.hydra.jojomod.mixin;

import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShapelessRecipe.class)
public abstract class CursedBoneRecipeMixin {
    @Inject(method = "matches", at = @At("HEAD"), cancellable = true)
    private void roundabout$disableCursedBoneCraft(CraftingContainer container, Level level,
            CallbackInfoReturnable<Boolean> cir) {
        if (HeavenPlan.blocksCursedBoneCraft((CraftingRecipe) (Object) this, level)) {
            cir.setReturnValue(false);
        }
    }
}
