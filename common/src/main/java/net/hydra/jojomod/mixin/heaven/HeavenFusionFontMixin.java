package net.hydra.jojomod.mixin.heaven;

import net.hydra.jojomod.client.hud.HeavenFusionHud;
import net.minecraft.client.gui.Font;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Font.class)
public abstract class HeavenFusionFontMixin {
    @ModifyArg(method = "drawInternal", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Font;adjustColor(I)I"))
    private int roundabout$fadeFusionHud(int color) {
        return HeavenFusionHud.fadeText(color);
    }
}
