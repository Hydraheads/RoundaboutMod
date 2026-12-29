package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.util.gravity.cmoon.FieldObjectGravity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// items and falling blocks get field gravity every tick
@Mixin({ItemEntity.class, FallingBlockEntity.class})
public abstract class FieldObjectPhysicsMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void cmoon$fieldObjectTick(CallbackInfo ci) {
        FieldObjectGravity.tick((Entity) (Object) this);
    }
}
