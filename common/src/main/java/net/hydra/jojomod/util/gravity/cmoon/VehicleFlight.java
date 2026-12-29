package net.hydra.jojomod.util.gravity.cmoon;

import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.hydra.jojomod.event.powers.StandUser;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.phys.Vec3;

public final class VehicleFlight {
    public static boolean supports(Entity vehicle) {
        return vehicle instanceof Boat || vehicle instanceof AbstractMinecart;
    }

    public static LivingEntity controller(Entity vehicle) {
        Entity rider = vehicle.getControllingPassenger();
        if (rider == null && !vehicle.getPassengers().isEmpty()) rider = vehicle.getPassengers().get(0);
        if (!(rider instanceof LivingEntity living) || WorldHooks.hasJumpinJackFlashGravity(living)) return null;
        StandUser u = (StandUser) living;
        return u.roundabout$getActive() && u.roundabout$getStand() instanceof CMoonEntity stand
                && stand.mode() == CMoonEntity.MODE_VEHICLE_FLIGHT ? living : null;
    }

    public static void apply(Entity vehicle, LivingEntity rider) {
        double speed = ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonVehicleFlightSpeed;
        Vec3 desired = rider.getLookAngle().normalize().scale(speed);

        vehicle.setDeltaMovement(desired);
        vehicle.setYRot(rider.getYRot());
        vehicle.resetFallDistance();
        if (vehicle instanceof Boat) {
            vehicle.hurtMarked = true;
        }
    }

    public static boolean apply(Entity vehicle) {
        LivingEntity rider = controller(vehicle);
        if (rider == null) return false;
        apply(vehicle, rider);
        return true;
    }
}
