package net.hydra.jojomod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GreenBabySaplingBlock extends BushBlock {
    public GreenBabySaplingBlock() {
        super(BlockBehaviour.Properties.of().instabreak().noCollission().noOcclusion()
                .sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY));
    }

    public static DoublePlantBlock tall() {
        return new DoublePlantBlock(BlockBehaviour.Properties.copy(Blocks.ROSE_BUSH)) {
            @Override
            protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
                return isPlantingSoil(state);
            }
        };
    }

    static boolean isPlantingSoil(BlockState state) {
        return state.is(BlockTags.DIRT) || state.is(BlockTags.SAND) || state.is(Blocks.GRAVEL);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return isPlantingSoil(state);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Blocks.DEAD_BUSH.defaultBlockState().getShape(level, pos, context);
    }
}
