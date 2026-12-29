package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.event.powers.heaven.HeavenAscent;
import net.hydra.jojomod.util.gravity.cmoon.VehicleFlight;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// C-Moon vehicle flight replaces boat floating and steering
@Mixin(value = Boat.class)
public class BoatFlightMixin {
    @Shadow private float deltaRotation;
    @Shadow private float outOfControlTicks;

    @Inject(method = "tick", at = @At("HEAD"))
    private void roundabout$holdAscentBoat(CallbackInfo ci) {
        Boat boat = (Boat) (Object) this;
        if (HeavenAscent.isLiftingVehicle(boat)) {
            outOfControlTicks = 0;
            deltaRotation = 0;
            boat.setPaddleState(false, false);
            boat.setDeltaMovement(Vec3.ZERO);
        }
    }

    @Inject(method = "getControllingPassenger", at = @At("HEAD"), cancellable = true)
    private void roundabout$lockAscentSteering(CallbackInfoReturnable<LivingEntity> cir) {
        // Let the server move the boat while vanilla keeps interpolating it on clients
        if (HeavenAscent.isLiftingVehicle((Boat) (Object) this)) {
            cir.setReturnValue(null);
        }
    }

    @Inject(method = {"floatBoat", "controlBoat"}, at = @At("HEAD"), cancellable = true)
    private void cmoon$flight(CallbackInfo ci) {
        Boat boat = (Boat) (Object) this;
        if (HeavenAscent.isLiftingVehicle(boat)) {
            ci.cancel();
            return;
        }
        if (VehicleFlight.apply(boat)) {
            deltaRotation = 0;
            ci.cancel();
        }
    }

    @Inject(method = "tickBubbleColumn", at = @At("HEAD"), cancellable = true)
    private void roundabout$holdAscentOverBubbleColumn(CallbackInfo ci) {
        if (HeavenAscent.isLiftingVehicle((Boat) (Object) this)) {
            ci.cancel();
        }
    }
}
