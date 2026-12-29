package net.hydra.jojomod.util.cmoon;

import java.util.Comparator;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class SurfaceTargets {
    public static final double RADIUS = 3;

    private SurfaceTargets() {}

    public static LivingEntity select(LivingEntity owner, Vec3 center) {
        return owner.level().getEntitiesOfClass(LivingEntity.class, new AABB(center, center).inflate(RADIUS), target ->
                target != owner && !(target instanceof StandEntity) && target.isAlive() && !target.isSpectator()
                && distanceSquared(target, center) <= RADIUS * RADIUS).stream().max(
                Comparator.comparingDouble(LivingEntity::getHealth)
                .thenComparingDouble(target -> -distanceSquared(target, center)).thenComparing(LivingEntity::getUUID))
                .orElse(null);
    }

    private static double distanceSquared(LivingEntity target, Vec3 center) {
        AABB b = target.getBoundingBox();
        double x = Math.max(b.minX, Math.min(b.maxX, center.x));
        double y = Math.max(b.minY, Math.min(b.maxY, center.y));
        double z = Math.max(b.minZ, Math.min(b.maxZ, center.z));
        return center.distanceToSqr(x, y, z);
    }
}
