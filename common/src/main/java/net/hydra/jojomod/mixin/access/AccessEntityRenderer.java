package net.hydra.jojomod.mixin.access;

import net.hydra.jojomod.access.IAccessEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderer.class)
public abstract class AccessEntityRenderer<T extends Entity> implements IAccessEntityRenderer {

    @Unique
    @Override
    public int roundabout$getBlockLightLevel(Entity ent, BlockPos bpos){
        return getBlockLightLevel((T) ent, bpos);
    }

    @Shadow
    protected int getBlockLightLevel(T p_114496_, BlockPos p_114497_) {
        return 0;
    }
}
