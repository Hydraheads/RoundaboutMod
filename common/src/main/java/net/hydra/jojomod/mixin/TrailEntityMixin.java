package net.hydra.jojomod.mixin;

import net.hydra.jojomod.access.ITrailedEntity;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class TrailEntityMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void roundabout$tickTrail(CallbackInfo ci) {
        if ((Object) this instanceof ITrailedEntity trailed) {
            Entity self = (Entity) (Object) this;
            trailed.roundabout$getTrailData().tick(self, trailed.roundabout$shouldStopTrail());
        }
    }

    @Inject(method = "onClientRemoval", at = @At("HEAD"))
    private void roundabout$detachTrailOnRemoval(CallbackInfo ci) {
        if ((Object) this instanceof ITrailedEntity trailed) {
            Entity self = (Entity) (Object) this;
            trailed.roundabout$getTrailData().detach(self);
        }
    }
}
