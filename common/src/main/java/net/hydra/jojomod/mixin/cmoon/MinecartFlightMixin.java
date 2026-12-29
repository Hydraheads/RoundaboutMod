package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.event.powers.heaven.HeavenAscent;
import net.hydra.jojomod.util.gravity.cmoon.VehicleFlight;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// flying minecarts skip rail logic and just move with their velocity
@Mixin(value = AbstractMinecart.class)
public class MinecartFlightMixin {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void cmoon$levitate(CallbackInfo ci) {
        AbstractMinecart cart = (AbstractMinecart) (Object) this;
        if (cart.level().isClientSide) {
            return;
        }
        if (HeavenAscent.isLiftingVehicle(cart)) {
            cart.baseTick();
            cart.setDeltaMovement(Vec3.ZERO);
            ci.cancel();
        } else if (VehicleFlight.apply(cart)) {
            cart.baseTick();
            cart.move(MoverType.SELF, cart.getDeltaMovement());
            ci.cancel();
        }
    }
}
