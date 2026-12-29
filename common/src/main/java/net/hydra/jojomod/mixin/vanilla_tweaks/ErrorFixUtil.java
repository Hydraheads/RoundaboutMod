package net.hydra.jojomod.mixin.vanilla_tweaks;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.types.Type;
import net.minecraft.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Util.class)
public class ErrorFixUtil {
    /**Cancel data fixing logging, data fixer*/
    @Inject(method = "doFetchChoiceType(Lcom/mojang/datafixers/DSL$TypeReference;Ljava/lang/String;)Lcom/mojang/datafixers/types/Type;", at = @At(value = "HEAD"), cancellable = true, require = 0)
    private static void roundabout$doFetchChoiceType(DSL.TypeReference $$0, String $$1, CallbackInfoReturnable<Type<?>> cir) {
        if ($$1.contains("roundabout") || $$1.contains("stereo") || $$1.contains("stand_fire") || $$1.contains("mirror")
                || $$1.contains("invisible_block")
                || $$1.contains("d4c")
                || $$1.contains("fog_trap")
                || $$1.contains("hand_block")
                || $$1.contains("coffin")
                || $$1.contains("hallucinatory_acid")
                || $$1.contains("oasis_mud_block")
                || $$1.contains("chess_piece")
                || $$1.contains("king_bed_block")
                || $$1.contains("bubble_scaffold")
                || $$1.contains("ginkgo_boat")
                || $$1.contains("ginkgo_chest_boat")
                || $$1.contains("fancy_lighter_block")
                || $$1.contains("diver_limb")
                || $$1.contains("gambling_table")
                || $$1.contains("sc_rapier_platform")
                || $$1.contains("divination_table")
                || $$1.contains("superfly_block")
                || $$1.contains("ge_bush")
                || $$1.contains("cursed_sapling")
                || $$1.contains("wood_bridge")){
            cir.setReturnValue(null);
        }
    }
}
