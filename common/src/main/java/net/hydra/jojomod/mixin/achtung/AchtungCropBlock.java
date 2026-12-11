package net.hydra.jojomod.mixin.achtung;

import net.hydra.jojomod.access.AccessCropBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CropBlock.class)
public abstract class AchtungCropBlock implements AccessCropBlock {

    @Shadow
    protected abstract ItemLike getBaseSeedId();

    public ItemLike rdbt$getSeed(){
        return getBaseSeedId();
    }
    /**The invisible blocks of achtung baby should not be breaking crops*/
    @Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
    public void roundabout$canSurvive(BlockState $$0, LevelReader $$1, BlockPos $$2, CallbackInfoReturnable<Boolean> cir) {
        BlockState blockstate = $$1.getBlockState($$2.below());
        if (blockstate.is(ModBlocks.INVISIBLOCK)){
            cir.setReturnValue(true);
        }
    }
    /**Fix planting carrots on achtunged blocks*/
    @Inject(method = "mayPlaceOn", at = @At("HEAD"), cancellable = true)
    public void roundabout$mayPlaceOn(BlockState $$0, BlockGetter $$1, BlockPos $$2, CallbackInfoReturnable<Boolean> cir) {
        BlockState blockstate = $$1.getBlockState($$2.below());
        if (blockstate.is(ModBlocks.INVISIBLOCK)){
            cir.setReturnValue(false);
        }
    }

}
