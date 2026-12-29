package net.hydra.jojomod.mixin.heaven;

import net.hydra.jojomod.event.powers.heaven.HeavenEvolution;
import net.hydra.jojomod.event.powers.heaven.HeavenAscent;
import net.hydra.jojomod.event.powers.heaven.HeavenCutsceneState;
import net.hydra.jojomod.event.powers.heaven.HeavenFusionTiming;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.item.ModItems;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(Player.class)
public abstract class HeavenCutscenePlayerMixin implements HeavenCutsceneState {
    @Unique
    private static final EntityDataAccessor<Long> ROUNDABOUT$FUSION_START =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.LONG);
    @Unique
    private static final EntityDataAccessor<Boolean> ROUNDABOUT$SHORT_FUSION =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private static final EntityDataAccessor<Boolean> ROUNDABOUT$EVOLVING =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private static final EntityDataAccessor<Long> ROUNDABOUT$ASCENT_START =
            SynchedEntityData.defineId(Player.class, EntityDataSerializers.LONG);
    @Unique
    private HeavenAscent roundabout$ascent;
    @Unique
    private MobEffectInstance roundabout$ascentDescent;
    @Unique
    private HeavenEvolution roundabout$evolution;
    @Unique
    private int roundabout$fusionSlot;
    @Unique
    private String roundabout$fusionLyric = "";

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void roundabout$defineCutsceneData(CallbackInfo ci) {
        var data = ((Player) (Object) this).getEntityData();
        data.define(ROUNDABOUT$FUSION_START, -1L);
        data.define(ROUNDABOUT$SHORT_FUSION, false);
        data.define(ROUNDABOUT$EVOLVING, false);
        data.define(ROUNDABOUT$ASCENT_START, -1L);
    }

    @Override
    public long roundabout$getFusionStart() {
        return ((Player) (Object) this).getEntityData().get(ROUNDABOUT$FUSION_START);
    }

    @Override
    public void roundabout$startFusion(int slot, boolean shortFusion) {
        Player player = (Player) (Object) this;
        roundabout$fusionSlot = slot;
        player.setDeltaMovement(0, player.getDeltaMovement().y, 0);
        player.getEntityData().set(ROUNDABOUT$SHORT_FUSION, shortFusion);
        player.getEntityData().set(ROUNDABOUT$FUSION_START, player.level().getGameTime());
    }

    @Override
    public boolean roundabout$isShortFusion() {
        return ((Player) (Object) this).getEntityData().get(ROUNDABOUT$SHORT_FUSION);
    }

    @Override
    public String roundabout$getFusionLyric() {
        return roundabout$fusionLyric;
    }

    @Override
    public void roundabout$setFusionLyric(String lyric) {
        roundabout$fusionLyric = lyric;
    }

    @Override
    public boolean roundabout$isEvolving() {
        return ((Player) (Object) this).getEntityData().get(ROUNDABOUT$EVOLVING);
    }

    @Override
    public void roundabout$startEvolution(HeavenEvolution evolution) {
        roundabout$evolution = evolution;
        ((Player) (Object) this).getEntityData().set(ROUNDABOUT$EVOLVING, true);
    }

    @Override
    public long roundabout$getAscentStart() {
        return ((Player) (Object) this).getEntityData().get(ROUNDABOUT$ASCENT_START);
    }

    @Override
    public void roundabout$startAscent(HeavenAscent ascent) {
        roundabout$ascent = ascent;
        ((Player) (Object) this).getEntityData().set(ROUNDABOUT$ASCENT_START, ascent.startTick());
    }

    @Override
    public void roundabout$chooseHeaven(UUID choiceId, HeavenAscent.Choice choice) {
        if ((Object) this instanceof ServerPlayer player && roundabout$ascent != null
                && roundabout$ascent.choose(player, choiceId, choice)) {
            roundabout$endAscent(player);
        }
    }

    @Unique
    private void roundabout$endAscent(ServerPlayer player) {
        roundabout$ascent = null;
        player.getEntityData().set(ROUNDABOUT$ASCENT_START, -1L);
    }

    @Override
    public void roundabout$trackAscentDescent(MobEffectInstance effect) {
        roundabout$ascentDescent = effect;
    }

    @ModifyVariable(method = "travel", at = @At("HEAD"), argsOnly = true)
    private Vec3 roundabout$holdFusionPosition(Vec3 input) {
        return roundabout$getFusionStart() >= 0 ? Vec3.ZERO : input;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void roundabout$tickCutscenes(CallbackInfo ci) {
        if (!((Object) this instanceof ServerPlayer player)) {
            return;
        }
        HeavenPlan.tickFusionAftermath(player);
        roundabout$tickAscentDescent(player);
        if (roundabout$ascent != null && !roundabout$ascent.tick(player)) {
            roundabout$endAscent(player);
        }
        if (roundabout$evolution != null && !roundabout$evolution.tick(player)) {
            roundabout$evolution = null;
            player.getEntityData().set(ROUNDABOUT$EVOLVING, false);
        }
        roundabout$tickFusion(player);
        HeavenPlan.showNewMoonHint(player);
    }

    @Unique
    private void roundabout$tickFusion(ServerPlayer player) {
        if (!HeavenPlan.isFusing(player)) {
            return;
        }
        var stack = player.getInventory().getItem(roundabout$fusionSlot);
        long age = HeavenFusionTiming.age(player);
        boolean canFinish = HeavenPlan.canFuse(player) && stack.is(ModItems.GREEN_BABY);
        if (canFinish && age < HeavenFusionTiming.endTick(player)) {
            return;
        }
        player.getEntityData().set(ROUNDABOUT$FUSION_START, -1L);
        if (!canFinish) {
            return;
        }
        stack.shrink(1);
        player.getInventory().setChanged();
        player.inventoryMenu.broadcastChanges();
        HeavenPlan.finishFusion(player);
    }

    @Unique
    private void roundabout$tickAscentDescent(ServerPlayer player) {
        if (roundabout$ascentDescent == null) return;
        var effect = player.getEffect(MobEffects.SLOW_FALLING);
        // Stop tracking if another source replaces or extends the effect
        if (effect != roundabout$ascentDescent || effect.isVisible() || effect.showIcon()
                || effect.getAmplifier() != 0 || effect.getDuration() > HeavenAscent.DESCENT_EFFECT_TICKS) {
            roundabout$ascentDescent = null;
        } else if (player.onGround() || player.isInWaterOrBubble() || player.isInLava()) {
            player.removeEffect(MobEffects.SLOW_FALLING);
            roundabout$ascentDescent = null;
        } else if (effect.getDuration() <= 4) {
            player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING,
                    HeavenAscent.DESCENT_EFFECT_TICKS, 0, false, false, false));
        }
    }
}
