package net.hydra.jojomod.mixin.gui;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hydra.jojomod.client.gui.diverdown.custom_workbench_texture.DiverDownLoomScreen;
import net.minecraft.client.gui.screens.inventory.LoomScreen;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.awt.desktop.OpenFilesEvent;

@Mixin(LoomScreen.class)
public class DiverDownLoomScreenMixin {

    @WrapOperation(method = "renderBg", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/screens/inventory/LoomScreen;BG_LOCATION:Lnet/minecraft/resources/ResourceLocation;"))
    private ResourceLocation roundabout$diverDownLoomTexture(Operation<ResourceLocation> original) {
        if ((Object) this instanceof DiverDownLoomScreen) {
            return DiverDownLoomScreen.TEXTURE;
        }
        return original.call();
    }
}