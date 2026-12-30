package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.util.gravity.cmoon.VehicleFlight;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.RidingMinecartSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RidingMinecartSoundInstance.class)
public abstract class RidingMinecartFlightSoundMixin extends AbstractTickableSoundInstance {
    @Shadow @Final private AbstractMinecart minecart;

    protected RidingMinecartFlightSoundMixin(SoundEvent sound, SoundSource source, RandomSource random) {
        super(sound, source, random);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void cmoon$muteFlyingCart(CallbackInfo ci) {
        if (VehicleFlight.controller(minecart) != null) volume = 0;
    }
}
