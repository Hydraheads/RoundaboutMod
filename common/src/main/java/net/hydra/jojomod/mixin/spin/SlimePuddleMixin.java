package net.hydra.jojomod.mixin.spin;

import net.hydra.jojomod.block.SlimeBallPuddleBlock;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Entity.class)
public abstract class SlimePuddleMixin {
    @Shadow
    public Optional<BlockPos> mainSupportingBlockPos;

    @Shadow
    public abstract Level level();

    // minecraft's landing check doesn't count for the slime puddle, which is why it didn't bounce. this pos mixin should fix it
    @Inject(method = "getOnPosLegacy", at = @At("HEAD"), cancellable = true)
    private void roundabout$useSlimePuddleSupport(CallbackInfoReturnable<BlockPos> cir) {
        if (this.mainSupportingBlockPos.isPresent()) {
            BlockPos supportingPos = this.mainSupportingBlockPos.get();
            if (this.level().getBlockState(supportingPos).getBlock() instanceof SlimeBallPuddleBlock) {
                cir.setReturnValue(supportingPos);
            }
        }
    }
}