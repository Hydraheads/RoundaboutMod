package net.hydra.jojomod.mixin.tusk;

import net.hydra.jojomod.access.AccessAbstractSkeleton;
import net.hydra.jojomod.access.IMob;
import net.hydra.jojomod.entity.AirLensEntity;
import net.hydra.jojomod.event.ModEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TraceableEntity;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Projectile.class)
public abstract class OffBalanceMixin extends Entity implements TraceableEntity {

    public OffBalanceMixin(EntityType<?> $$0, Level $$1) {
        super($$0, $$1);
    }

    @ModifyVariable(method = "shoot", at = @At("HEAD"), index = 8, argsOnly = true)
    private float roundabout$modifyAccuracy(float h) {
        if (this.getOwner() != null) {
            if (this.getOwner() instanceof LivingEntity LE) {
                if (LE instanceof AbstractSkeleton skeleton){
                    IMob access = ((IMob) LE);
                    boolean stolen = access.rdbt$getStolen();
                    if (stolen){
                        h*=5;
                    }

                    LivingEntity target = skeleton.getTarget();
                    if (target != null && isInsideAirLens(target)) {
                        h *= 6;
                    }
                }

                if (LE.hasEffect(ModEffects.UNBALANCED)) {
                    return h * (3 * (LE.getEffect(ModEffects.UNBALANCED).getAmplifier()+1) );
                }
            }
        }

        return h;
    }

    private static boolean isInsideAirLens(LivingEntity entity) {
        return !entity.level().getEntitiesOfClass(
                AirLensEntity.class,
                entity.getBoundingBox(),
                lens -> lens.position().distanceToSqr(entity.getBoundingBox().getCenter()) <= lens.getRadius() * lens.getRadius()).isEmpty();
    }
}
