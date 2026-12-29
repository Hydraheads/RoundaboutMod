package net.hydra.jojomod.mixin.fabric.cmoon;

import net.hydra.jojomod.access.cmoon.EntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

// Fabric stand-in for Forge persistent data, same ForgeData key in NBT
@Mixin(Entity.class)
public abstract class EntityDataMixin implements EntityData {
    @Unique private CompoundTag cmoon$data;

    public CompoundTag cmoon$data() {
        if (cmoon$data == null) cmoon$data = new CompoundTag();
        return cmoon$data;
    }

    @Inject(method = "saveWithoutId", at = @At("RETURN"))
    private void cmoon$save(CompoundTag tag, CallbackInfoReturnable<CompoundTag> cir) {
        if (cmoon$data != null && !cmoon$data.isEmpty()) tag.put("ForgeData", cmoon$data.copy());
    }

    @Inject(method = "load", at = @At("TAIL"))
    private void cmoon$load(CompoundTag tag, CallbackInfo ci) {
        cmoon$data = tag.contains("ForgeData", 10) ? tag.getCompound("ForgeData").copy() : null;
    }
}
