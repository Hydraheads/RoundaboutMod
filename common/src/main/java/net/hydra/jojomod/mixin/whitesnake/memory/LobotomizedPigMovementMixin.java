package net.hydra.jojomod.mixin.whitesnake.memory;

import net.hydra.jojomod.event.powers.whitesnake.disc.DiscItemData;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Pig.class)
public abstract class LobotomizedPigMovementMixin {

    @Inject(method = "getRiddenInput", at = @At("HEAD"), cancellable = true)
    private void roundaboutWhitesnake$preventRiddenMovement(Player player, Vec3 movement,
                                                            CallbackInfoReturnable<Vec3> cir) {
        Pig pig = (Pig) (Object) this;
        if (DiscItemData.isLobotomized(pig)) cir.setReturnValue(Vec3.ZERO);
    }

    @Inject(method = "getRiddenSpeed", at = @At("HEAD"), cancellable = true)
    private void roundaboutWhitesnake$preventRiddenSpeed(Player player,
                                                         CallbackInfoReturnable<Float> cir) {
        Pig pig = (Pig) (Object) this;
        if (DiscItemData.isLobotomized(pig)) cir.setReturnValue(0.0F);
    }

    @Inject(method = "tickRidden", at = @At("HEAD"), cancellable = true)
    private void roundaboutWhitesnake$preventRiddenRotation(CallbackInfo ci) {
        Pig pig = (Pig) (Object) this;
        if (DiscItemData.isLobotomized(pig)) ci.cancel();
    }
}
