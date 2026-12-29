package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.util.cmoon.HeldItemLock;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Pillager;
import net.minecraft.world.entity.monster.Witch;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({AbstractSkeleton.class, Pillager.class, Witch.class})
public abstract class HeldRangedItemMixin {
    @Inject(method = "performRangedAttack", at = @At("HEAD"), cancellable = true)
    private void cmoon$checkRangedItem(LivingEntity target, float velocity, CallbackInfo ci) {
        LivingEntity shooter = (LivingEntity) (Object) this;
        if ((shooter instanceof Witch witch && HeldItemLock.potionBlocked(witch))
                || HeldItemLock.blocked(shooter, shooter.getMainHandItem())
                || HeldItemLock.blocked(shooter, shooter.getOffhandItem())) {
            ci.cancel();
        }
    }
}
