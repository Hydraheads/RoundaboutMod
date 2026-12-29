package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.hud.StandHudRender;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.event.powers.StandUser;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

// swaps Roundabout HUD textures and colors while C-Moon is active
@Mixin(value = StandHudRender.class, remap = false)
public class PilotHudTintMixin {
    @Group(name = "cmoon_pilot_tint", min = 1)
    @ModifyArg(method = "renderDistanceHUDPiloting", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIIIII)V",
            remap = true), index = 0, require = 0, remap = false)
    private static ResourceLocation cmoon$bar(ResourceLocation original) {
        return cmoon$texture(original);
    }

    @Group(name = "cmoon_field_tint", min = 1)
    @ModifyArg(method = "renderTSHud", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIIIII)V",
            remap = true), index = 0, require = 0, remap = false)
    private static ResourceLocation cmoon$field(ResourceLocation original) {
        var player = Minecraft.getInstance().player;
        return player != null && ((StandUser) player).roundabout$getStandPowers() instanceof PowersCMoon powers
                && powers.fieldCharging() ? StandIcons.C_MOON_FIELD_ICONS : original;
    }

    @Group(name = "cmoon_charge_text", min = 1)
    @ModifyArg(method = "renderTSHud", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)I",
            remap = true), index = 4, require = 0, remap = false)
    private static int cmoon$text(int color) {
        var player = Minecraft.getInstance().player;
        return color != 0 && player != null
                && ((StandUser) player).roundabout$getStandPowers() instanceof PowersCMoon powers
                && powers.fieldCharging() ? 0x99CF67 : color;
    }

    @Group(name = "cmoon_distance_text", min = 1)
    @ModifyArg(method = "renderDistanceHUDPiloting", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)I",
            remap = true), index = 4, require = 0, remap = false)
    private static int cmoon$devDistanceText(int color) {
        return cmoon$distanceColor(color);
    }

    private static int cmoon$distanceColor(int color) {
        var player = Minecraft.getInstance().player;
        return color != 0 && player != null && ((StandUser) player).roundabout$getStandPowers() instanceof PowersCMoon
                ? 0xA9E876 : color;
    }

    private static ResourceLocation cmoon$texture(ResourceLocation original) {
        var player = Minecraft.getInstance().player;
        return player != null && ((StandUser) player).roundabout$getStandPowers() instanceof PowersCMoon
                ? StandIcons.C_MOON_PILOT_ICONS : original;
    }
}
