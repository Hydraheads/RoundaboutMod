package net.hydra.jojomod.access;

import net.hydra.jojomod.event.HallowedData;
import net.hydra.jojomod.event.SpinData;
import net.hydra.jojomod.event.VampireData;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.visagedata.voicedata.VoiceData;
import net.hydra.jojomod.powers.GeneralPowers;
import net.hydra.jojomod.util.BlackSabbathPlayerInventory;
import net.hydra.jojomod.util.PlayerMaskSlots;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.Deque;

public interface IPlayerEntity {
    Inventory roundabout$GetInventory();
    boolean roundabout$getBlinded();
    byte roundabout$getModChest();
    float rdbt$mutualMiningSpeedFunction(BlockState $$0, StandPowers powers);
    float rdbt$mutualMiningSpeedFunction2(BlockState $$0, GeneralPowers powers);
    void roundabout$setModChest(byte chestType);
    void roundabout$setBlinded(boolean blinded);
    void roundabout$setCombatMode(boolean only);
    boolean roundabout$getCombatMode();
    boolean roundabout$getEffectiveCombatMode();
    void roundabout$SetPos(byte Pos);
    void rdbt$setCooldownQuery2();
    Deque<Vec3> rdbt$getMovementHistory();
    void roundabout$SetPos2(byte Pos);
    int rdbt$getFlagTicks();
    void rdbt$setLevelDecreaseTicks(int decreaseTicks);
    int rdbt$getLevelDecreaseTicks();
    int roundabout$getAirTime();
    int roundabout$getClientDodgeTime();
    int roundabout$getControlling();
    int roundabout$getAttackStrengthTicker();
    void roundabout$setIsControlling(int pilot);
    int roundabout$getDodgeTime();
    void roundabout$addStandExp(int amt);
    void roundabout$setWidthFactor(byte level);
    byte roundabout$getWidthFactor();
    int roundabout$getCameraHits();
    void roundabout$setCameraHits(int ticks);
    void roundabout$setClientDodgeTime(int dodgeTime);
    void roundabout$setDodgeTime(int dodgeTime);
    void roundabout$setAirTime(int airTime);
    void roundabout$setShapeShift(byte level);
    void roundabout$shapeShiftSilent();
    void roundabout$shapeShift();
    void rdbt$setRespawnStrategy(byte strat);
    byte rdbt$getRespawnStrategy();
    void roundabout$setPower(byte style);
    byte roundabout$getPower();
    void roundabout$setPowerWithPenalty(byte style);

    /// Zombie Fate's zombie silverfish count
    void rdbt$setZombieFish(int fish);
    int rdbt$getZombieFish();

    /// bypasses the combat mode overrides
    ItemStack roundabout$getForRealMainHand();
    ItemStack roundabout$getForRealOffHand();

    float rdbt$getHairColorX();
    float rdbt$getHairColorY();
    float rdbt$getHairColorZ();
    void rdbt$setHairColorX(float color);
    void rdbt$setHairColorY(float color);
    void rdbt$setHairColorZ(float color);

    void roundabout$setFate(byte style);
    byte roundabout$getFate();
    void roundabout$qmessage(int messageID);

    void rdbt$queryServerForCooldowns();
    boolean rdbt$getCooldownQuery();
    void rdbt$setCooldownQuery(boolean query);


    void rdbt$setVampireData(VampireData vdata);
    VampireData rdbt$getVampireData();
    SpinData rdbt$getSpinData();
    void rdbt$setSpinData(SpinData sdata);
    HallowedData rdbt$getHallowedData();
    void rdbt$setHallowedData(HallowedData hdata);
    void roundabout$setShapeShiftExtraData(byte level);
    byte roundabout$getShapeShift();
    byte roundabout$getShapeShiftExtraData();
    byte roundabout$GetPos();
    byte roundabout$GetPos2();
    void roundabout$SetPoseEmote(byte Pos);
    void rdbt$onSyncedDataUpdated(EntityDataAccessor<?> $$0);
    byte roundabout$GetPoseEmote();
    void roundabout$addKnife();
    void roundabout$setKnife(byte knives);
    int roundabout$getKnifeCount();
    VoiceData roundabout$getVoiceData();
    void roundabout$setVoiceData(VoiceData vd);
    ItemStack roundabout$getMaskSlot();
    ItemStack roundabout$getMaskVoiceSlot();
    void roundabout$setMaskSlot(ItemStack stack);
    void roundabout$setMaskVoiceSlot(ItemStack stack);
    PlayerMaskSlots roundabout$getMaskInventory();
    void roundabout$setMaskInventory(PlayerMaskSlots pm);
    void roundabout$setStandLevel(byte level);
    byte roundabout$getStandLevel();
    void roundabout$setShowName(boolean boo);
    void roundabout$showExp(boolean keyIsDown);
    boolean roundabout$getDisplayExp();
    void roundabout$setStandExp(int level);
    int roundabout$getStandExp();
    boolean roundabout$getUnlockedBonusSkin();
    byte roundabout$getStandSkin();
    void roundabout$setStandSkin(byte level);
    void roundabout$setIdlePos(byte level);
    byte roundabout$getIdlePos();
    AnimationState roundabout$getBarrageArms();
    byte roundabout$getTeam();
    void roundabout$setTeamColor(byte color);
    byte roundabout$getTeamColor();
    void roundabout$setWatchStyle(byte style);
    byte roundabout$getWatchStyle();
    void roundabout$setUnlockedBonusSkin(boolean unlock);
    int roundabout$getAnchorPlace();
    int roundabout$getAnchorPlaceAttack();
    void roundabout$setAnchorPlaceAttack(int anchorPlace);
    void roundabout$setAnchorPlace(int anchorPlace);
    float roundabout$getDistanceOut();
    void roundabout$setDistanceOut(float distanceOut);
    float roundabout$getSizePercent();
    void roundabout$setSizePercent(float idleOpacity);
    float roundabout$getIdleRotation();
    void roundabout$setIdleRotation(float combatOpacity);
    float roundabout$getIdleYOffset();
    void roundabout$setIdleYOffset(float enemyOpacity);
    void roundabout$setLastVisage(ItemStack stack);
    AnimationState roundabout$getBubbleAim();
    int roundabout$getBubbleShotAimPoints();
    void roundabout$setBubbleShotAimPoints(int shotPoints);
    BlackSabbathPlayerInventory roundabout$getBlckSabbathPlayerInventory();
    void roundabout$setBlckSabbathPlayerInventory(BlackSabbathPlayerInventory bsi);


    AnimationState roundabout$getItemAnimationActive();
    AnimationState roundabout$getItemAnimation();

    AnimationState roundabout$getBubbleShotAim();
    AnimationState roundabout$getOffsetCorrect();
    AnimationState getStyleAnimation();

    long roundabout$getPurpleHazePodResetDay();
    void roundabout$setPurpleHazePodResetDay(long day);

    byte roundabout$getPurpleHazePods();
    void roundabout$setPurpleHazePods(byte pods);

    int rdbt$getGerDeathLoops();
    void rdbt$setGerDeathLoops(int loops);
    // used to temp clear the inventory for things like keep inventory true
    ListTag rdbt$getGerSavedInventory();
    void rdbt$setGerSavedInventory(ListTag inv);
}
