package net.hydra.jojomod.util.gravity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public final class MovingPlatform {
    private MovingPlatform() {}

    public static List<LivingEntity> riders(Entity platform, AABB area) {
        return platform.level().getEntitiesOfClass(LivingEntity.class, area,
                rider -> !rider.noPhysics && !rider.isPassenger() && !rider.isSpectator()
                        && (!platform.level().isClientSide || rider.isControlledByLocalInstance()));
    }

    public static void moveRider(LivingEntity rider, Vec3 movement) {
        rider.move(MoverType.SHULKER, RotationUtil.vecWorldToPlayer(movement, GravityAPI.getGravityDirection(rider)));
    }
}
