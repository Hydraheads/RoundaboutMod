package net.hydra.jojomod.util.cmoon;

import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class SurfaceRaycast {
    private SurfaceRaycast() {}

    public static BlockHitResult trace(LivingEntity source, double reach) {
        var start = source.getEyePosition();
        var collision = CollisionContext.of(source);
        return source.level().clip(new ClipContext(start, start.add(source.getLookAngle().scale(reach)),
                ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, source) {
                    @Override
                    public VoxelShape getBlockShape(BlockState state, BlockGetter level, BlockPos pos) {
                        if (!InvertedBlock.isInvertibleLight(state)
                                && state.getCollisionShape(level, pos, collision).isEmpty()) return Shapes.empty();
                        return super.getBlockShape(state, level, pos);
                    }
                });
    }
}
