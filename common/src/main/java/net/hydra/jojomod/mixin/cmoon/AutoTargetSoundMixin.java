package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundEngine.class)
public abstract class AutoTargetSoundMixin {
    @Inject(method = "play", at = @At("HEAD"), cancellable = true)
    private void roundabout$filterAutoTargetSound(SoundInstance sound, CallbackInfo ci) {
        if (ModSounds.C_MOON_TARGET_LINE_ID.equals(sound.getLocation())
                && Boolean.FALSE.equals(ConfigManager.getClientConfig().cMoonAutoTargetSound)) ci.cancel();
    }
}
