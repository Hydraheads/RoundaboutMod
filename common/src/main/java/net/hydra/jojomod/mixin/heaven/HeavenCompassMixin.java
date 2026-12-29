package net.hydra.jojomod.mixin.heaven;

import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.CompassItemPropertyFunction;
import net.minecraft.core.GlobalPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CompassItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(CompassItemPropertyFunction.class)
public abstract class HeavenCompassMixin {
    @ModifyVariable(method = "getCompassRotation", at = @At("STORE"), ordinal = 0)
    private GlobalPos roundabout$heavenTarget(GlobalPos original, ItemStack stack, ClientLevel level, int seed, Entity entity) {
        if (stack.is(Items.COMPASS) && !CompassItem.isLodestoneCompass(stack) && entity instanceof Player player) {
            GlobalPos target = HeavenPlan.compassTarget(player);
            if (target != null) {
                return target;
            }
        }
        return original;
    }
}
