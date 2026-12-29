package net.hydra.jojomod.mixin.cmoon;

import net.hydra.jojomod.access.IFoodData;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// own hunger tick while the field is active, vanilla tick is skipped
@Mixin(value = FoodData.class, priority = 2000)
public class FieldFoodMixin {
    @Unique private int cmoon$starvation;

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void cmoon$food(Player player, CallbackInfo ci) {
        if (!(((StandUser) player).roundabout$getStandPowers() instanceof PowersCMoon powers)
                || !powers.fieldActive()) {
                    cmoon$starvation = 0;
                    return;
                }
        if (PowerTypes.isErasingTime(player) || PowerTypes.isInD4CWorld(player)
                || ((TimeStop) player.level()).inTimeStopRange(player) && ConfigManager.getConfig().timeStopSettings
                .timestopCancelsFood) return;
        FoodData food = (FoodData) (Object) this;
        IFoodData access = (IFoodData) this;
        Difficulty difficulty = player.level().getDifficulty();
        if (food.getExhaustionLevel() > 4) {
            access.roundabout$setExhaustionLevel(food.getExhaustionLevel() - 4);
            if (food.getSaturationLevel() > 0)
                access.roundabout$setSaturationLevel(Math.max(0, food.getSaturationLevel() - 1));
            else if (difficulty != Difficulty.PEACEFUL) food.setFoodLevel(Math.max(0, food.getFoodLevel() - 1));
        }
        if (food.getFoodLevel() <= 0) {
            if (++cmoon$starvation >= 80) {
                if (player.getHealth() > 10 || difficulty == Difficulty.HARD
                        || player.getHealth() > 1 && difficulty == Difficulty.NORMAL)
                    player.hurt(player.damageSources().starve(), 1);
                cmoon$starvation = 0;
            }
        } else cmoon$starvation = 0;
        ci.cancel();
    }
}
