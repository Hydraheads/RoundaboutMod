package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.util.gravity.cmoon.FieldAnvilRotation;
import net.hydra.jojomod.util.gravity.cmoon.FieldAnvilState;
import net.hydra.jojomod.util.gravity.cmoon.FieldObjectGravity;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// lets field-held anvils keep falling sideways and rotate toward field gravity
@Mixin(FallingBlockEntity.class)
public abstract class FieldAnvilMixin implements FieldAnvilState {
    @Shadow public int time;

    @Inject(method = "tick", at = @At("HEAD"))
    private void cmoon$pauseFallingAge(CallbackInfo ci) {
        if (FieldObjectGravity.holdsAnvil((Entity) (Object) this) && time > 0) time--;
    }

    @Redirect(method = "tick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/item/FallingBlockEntity;onGround()Z"))
    private boolean cmoon$keepFallingAgainstWall(FallingBlockEntity block) {
        return block.onGround() && !FieldObjectGravity.holdsAnvil(block);
    }

    @Unique private static final EntityDataAccessor<Direction> CMOON_FIELD_DIRECTION =
            SynchedEntityData.defineId(FallingBlockEntity.class, EntityDataSerializers.DIRECTION);
    @Unique private final Quaternionf cmoon$previousRotation = new Quaternionf();
    @Unique private final Quaternionf cmoon$currentRotation = new Quaternionf();

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void cmoon$defineFieldDirection(CallbackInfo ci) {
        ((Entity) (Object) this).getEntityData().define(CMOON_FIELD_DIRECTION, Direction.DOWN);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void cmoon$updateFieldRotation(CallbackInfo ci) {
        if (!((Entity) (Object) this).level().isClientSide) return;
        cmoon$previousRotation.set(cmoon$currentRotation);
        cmoon$currentRotation.set(FieldAnvilRotation.step(cmoon$currentRotation, cmoon$fieldDirection()));
    }

    @Override
    public Direction cmoon$fieldDirection() {
        return ((Entity) (Object) this).getEntityData().get(CMOON_FIELD_DIRECTION);
    }

    @Override
    public void cmoon$setFieldDirection(Direction direction) {
        ((Entity) (Object) this).getEntityData().set(CMOON_FIELD_DIRECTION, direction);
    }

    @Override
    public Quaternionf cmoon$fieldRotation(float partialTick) {
        return FieldAnvilRotation.frame(cmoon$previousRotation, cmoon$currentRotation, partialTick);
    }
}
