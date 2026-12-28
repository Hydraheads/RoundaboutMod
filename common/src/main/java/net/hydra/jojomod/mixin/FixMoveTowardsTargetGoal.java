package net.hydra.jojomod.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.MoveTowardsTargetGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;

@Mixin(MoveTowardsTargetGoal.class)
public class FixMoveTowardsTargetGoal {
    @Shadow
    @Nullable
    private LivingEntity target;

    //In vanilla, this lacks a proper null check leading it to crash with some modded interactions
    @Inject(
            method = "canContinueToUse",
            at = @At("HEAD"),
            cancellable = true)
    private void roundabout$canContinueToUseFixGolem(CallbackInfoReturnable<Boolean> cir){
        if (this.target == null){
            cir.setReturnValue(false);
        }
    }
}
