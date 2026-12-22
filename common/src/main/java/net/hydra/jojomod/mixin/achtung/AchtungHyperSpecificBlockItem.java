package net.hydra.jojomod.mixin.achtung;

import net.hydra.jojomod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem .class)
public class AchtungHyperSpecificBlockItem {

    //Fixed planting crops on invisiblocks
        @Inject(
                method = "canPlace(Lnet/minecraft/world/item/context/BlockPlaceContext;Lnet/minecraft/world/level/block/state/BlockState;)Z",
                at = @At("HEAD"),
                cancellable = true
        )
        private void roundabout$preventCropPlacement(
                BlockPlaceContext context,
                BlockState state,
                CallbackInfoReturnable<Boolean> cir
        ) {
            if (!(state.getBlock() instanceof BushBlock)) {
                return;
            }

            BlockPos supportPos = context.getClickedPos().below();

            if (context.getLevel().getBlockState(supportPos)
                    .is(ModBlocks.INVISIBLOCK)) {
                cir.setReturnValue(false);
            }
        }
}
