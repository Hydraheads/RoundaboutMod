package net.hydra.jojomod;

import net.hydra.jojomod.access.IFatePlayer;
import net.hydra.jojomod.access.IMob;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.SpinData;
import net.hydra.jojomod.event.VampireData;
import net.hydra.jojomod.event.index.FateTypes;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.SpinUser;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.fates.powers.AbilityScapeBasis;
import net.hydra.jojomod.fates.powers.ZombieFate;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.stand.powers.PowersJustice;
import net.hydra.jojomod.stand.powers.PowersKingCrimson;
import net.hydra.jojomod.stand.powers.PowersTheWorld;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.InflationUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;
import java.util.zip.Inflater;

public class RoundaboutCommands {

    public static int roundaboutFogTrapRange(CommandSourceStack source, ServerPlayer plr, int rangeSet){
        if(plr instanceof StandUser se && se.roundabout$getStandPowers() instanceof PowersJustice justice){
            justice.fogTrapRange = rangeSet;
            source.sendSuccess(()->Component.translatable("commands.roundabout.justice_fogTrapRange",String.valueOf(rangeSet)),false);
        } else{
            source.sendSuccess(()->Component.translatable("commands.roundabout.justice_fogTrapRangeFail"),false);
        }
        return 0;
    }
    public static int roundaboutSetStandExp(CommandSourceStack source, Collection<? extends Entity> targets, int level) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                if (entity instanceof Player PE) {
                    IPlayerEntity ipe = ((IPlayerEntity)PE);
                    StandUser user = ((StandUser) PE);
                    ItemStack standDisc = user.roundabout$getStandDisc();
                    int standExp;
                    int lvl = ipe.roundabout$getStandLevel();
                    standExp = Mth.clamp(level,0,user.roundabout$getStandPowers().getExpForLevelUp(lvl));
                    if (!standDisc.isEmpty() && !(standDisc.getItem() instanceof MaxStandDiscItem)){
                        ipe.roundabout$setStandExp(standExp);
                    }
                }
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.experience_specific.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.experience_specific.multiple", targets.size()), true);
        }
        return targets.size();
    }
    public static int roundaboutSetHeat(CommandSourceStack source, Collection<? extends Entity> targets, int level) {
        for (Entity entity : targets) {
            HeatUtil.setHeat(entity,level);
        }
        return targets.size();
    }
    public static int roundaboutSetBalloon(CommandSourceStack source, Collection<? extends Entity> targets, int level) {
        for (Entity entity : targets) {
            if(entity instanceof Player P && (P.isSpectator() || P.isCreative()) || !MainUtil.isActuallyALivingEntityNoCap(entity)) {
                continue;
            }
            InflationUtil.setBalloon(entity, level);
        }
        return targets.size();
    }
    public static int roundaboutSetStand(CommandSourceStack source, Collection<? extends Entity> targets,
                                         String standType, int level, byte skin, byte pose, boolean hiddenUnlocked) {
        String name = "";
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                StandUser user = ((StandUser) LE);
                ItemStack disc = ItemStack.EMPTY;

                if (user.roundabout$getStandPowers() != null) {
                    user.roundabout$getStandPowers().onStandSwitch();
                }

                for (Item i : BuiltInRegistries.ITEM)
                {
                    // in the future: this code should be changed to support addons
                    if (BuiltInRegistries.ITEM.getKey(i).equals(Roundabout.location(standType.toLowerCase()+"_disc")))
                    {
                        disc = i.getDefaultInstance();
                        name = "item.roundabout."+standType.toLowerCase()+"_disc.desc";
                        break;
                    }
                }

                user.roundabout$setStandDisc(disc);
                if (disc != ItemStack.EMPTY && disc.getItem() instanceof StandDiscItem SD) {

                    user.roundabout$setStandSkin(skin);
                    user.roundabout$setIdlePosX(pose);
                    if (entity instanceof Player PE) {
                        ItemStack standDisc = user.roundabout$getStandDisc();
                        IPlayerEntity ipe = ((IPlayerEntity)PE);
                        int standLevel = ipe.roundabout$getStandLevel();
                        ipe.roundabout$setUnlockedBonusSkin(hiddenUnlocked);
                        if (!standDisc.isEmpty() && !(standDisc.getItem() instanceof MaxStandDiscItem)){
                            ipe.roundabout$setStandExp(0);
                            level = (byte) Mth.clamp(level, 1, SD.standPowers.getMaxLevel());
                            ipe.roundabout$setStandLevel((byte) level);
                            user.roundabout$setStandDisc(MainUtil.saveToDiscData(PE,((StandUser)PE).roundabout$getStandDisc()));
                        }
                    }

                    if (PowerTypes.hasStandActive(entity)){
                        ((StandUser) entity).roundabout$summonStand(entity.level(), true,false);
                    }
                }
                else {
                    source.sendFailure(Component.translatable("commands.roundabout.argument.standtype.invalid", standType.toLowerCase()));
                    return targets.size();
                }
            }
        }

        final String nm = Component.translatable(name).getString();
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable("commands.roundabout.argument.standtype.valid_2", ((Entity)targets.iterator().next()).getDisplayName(),nm), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.argument.standtype.valid", targets.size(), nm), true);
        }
        return targets.size();
    }


    public static int roundaboutSetLevelupStand(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                if (entity instanceof Player PE) {
                    IPlayerEntity ipe = ((IPlayerEntity)PE);
                    StandUser user = ((StandUser) PE);
                    ItemStack standDisc = user.roundabout$getStandDisc();
                    int standLevel = ipe.roundabout$getStandLevel();
                    if (!standDisc.isEmpty() && !(standDisc.getItem() instanceof MaxStandDiscItem)){
                        ipe.roundabout$setStandExp(0);
                        ipe.roundabout$setStandLevel((byte) Math.min(user.roundabout$getStandPowers().getMaxLevel(),standLevel+1));
                        user.roundabout$updateStandDisc(MainUtil.saveToDiscData(PE,standDisc).copy());
                    }
                }
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.multiple", targets.size()), true);
        }
        return targets.size();
    }

    public static int roundaboutSetLeveldownStand(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                if (entity instanceof Player PE) {
                    IPlayerEntity ipe = ((IPlayerEntity)PE);
                    StandUser user = ((StandUser) PE);
                    ItemStack standDisc = user.roundabout$getStandDisc();
                    int standLevel = ipe.roundabout$getStandLevel();
                    if (!standDisc.isEmpty() && !(standDisc.getItem() instanceof MaxStandDiscItem)){
                        ipe.roundabout$setStandExp(0);
                        ipe.roundabout$setStandLevel((byte) Math.max(0,standLevel-1));
                        user.roundabout$updateStandDisc(MainUtil.saveToDiscData(PE,standDisc).copy());
                    }
                }
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.multiple", targets.size()), true);
        }
        return targets.size();
    }


    public static int roundaboutSetLevelupFate(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                if (entity instanceof Player PE) {
                    if (FateTypes.isVampire(PE)) {
                        ((IPlayerEntity) PE).roundabout$setFate((byte) FateTypes.VAMPIRE.ordinal());
                        ((IPlayerEntity) PE).rdbt$getVampireData().vampireLevel =
                                Mth.clamp(((IPlayerEntity) PE).rdbt$getVampireData().vampireLevel + 1, 0, 40);
                        S2CPacketUtil.beamVampireData(PE);
                    }
                }
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.multiple", targets.size()), true);
        }
        return targets.size();
    }

    public static int roundaboutSetLeveldownFate(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                if (entity instanceof Player PE) {
                    if (FateTypes.isVampire(PE)) {
                        ((IPlayerEntity) PE).roundabout$setFate((byte) FateTypes.VAMPIRE.ordinal());
                        ((IPlayerEntity) PE).rdbt$getVampireData().vampireLevel =
                                Mth.clamp(((IPlayerEntity) PE).rdbt$getVampireData().vampireLevel - 1, 0, 40);
                        S2CPacketUtil.beamVampireData(PE);
                    }
                }
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.multiple", targets.size()), true);
        }
        return targets.size();
    }

    public static int roundaboutSetFate(CommandSourceStack source, Collection<? extends Entity> targets,
                                         String fate, int level, int experience) {

        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                if (fate.equalsIgnoreCase("vampire")){
                    if (LE instanceof Player PL){
                        ((IPlayerEntity)PL).roundabout$setFate((byte) FateTypes.VAMPIRE.ordinal());
                        ((IPlayerEntity)PL).rdbt$getVampireData().vampireLevel = Mth.clamp(level,0,40);
                        ((IPlayerEntity)PL).rdbt$getVampireData().bloodExp = experience;
                        S2CPacketUtil.beamVampireData(PL);
                    } else if (LE instanceof Mob mb){
                        ((IMob)mb).roundabout$setVampire(true);
                    }
                } else if (fate.equalsIgnoreCase("zombie")){
                    if (LE instanceof Player PL){
                        ((IPlayerEntity)PL).roundabout$setFate((byte) FateTypes.ZOMBIE.ordinal());
                    }
                } else if (fate.equalsIgnoreCase("plankton_colony")){
                    if (LE instanceof Player PL){
                        ((IPlayerEntity)PL).roundabout$setFate((byte) FateTypes.PLANKTON_COLONY.ordinal());
                    }
                } else if (fate.equalsIgnoreCase("hallowed")){
                    if (LE instanceof Player PL){
                        ((IPlayerEntity)PL).roundabout$setFate((byte) FateTypes.HALLOWED.ordinal());
                        ((IPlayerEntity)PL).rdbt$getHallowedData().corpsePartsMask = Mth.clamp(level,0,1023);
                        S2CPacketUtil.beamHallowedData(PL);
                    }
                } else if (fate.equalsIgnoreCase("human") || fate.equalsIgnoreCase("none")){
                    if (LE instanceof Player PL){
                        ((IPlayerEntity)PL).roundabout$setFate((byte) FateTypes.HUMAN.ordinal());
                    } else if (LE instanceof Mob mb){
                        ((IMob)mb).roundabout$setVampire(false);
                    }
                } else {
                    source.sendFailure(Component.translatable("commands.roundabout.argument.fate_type.invalid", fate.toLowerCase()));
                    return targets.size();
                }
            }
        }

        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable("commands.roundabout.argument.fate_type.valid_2", ((Entity)targets.iterator().next()).getDisplayName(),fate), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.argument.fate_type.valid", targets.size(), fate), true);
        }
        return targets.size();
    }

    public static int roundaboutClearFateSkills(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                if (FateTypes.isVampire(LE)){
                    if (LE instanceof Player PL){
                        VampireData vdata = ((IPlayerEntity)PL).rdbt$getVampireData();
                        vdata.npcExp = 0;
                        vdata.animalExp = 0;
                        vdata.monsterEXP = 0;
                        vdata.timeSinceMonster = 0;
                        vdata.timeSinceAnimal = 0;
                        vdata.timeSinceNpc = 0;
                        vdata.strengthLevel = 0;
                        vdata.dexterityLevel = 0;
                        vdata.resilienceLevel = 0;
                        vdata.hypnotismLevel = 0;
                        vdata.superHearingLevel = 0;
                        vdata.bloodSpeedLevel = 0;
                        vdata.graftingLevel = 0;
                        vdata.fleshBudLevel = 0;
                        vdata.daggerSplatterLevel = 0;
                        vdata.jumpLevel = 0;
                        vdata.ripperEyesLevel = 0;
                        vdata.freezeLevel = 0;
                        S2CPacketUtil.beamVampireData(PL);
                    }
                }
            }
        }
        return targets.size();
    }
    public static int roundaboutResetVampireData(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                    if (LE instanceof Player PL){
                        VampireData vdata = ((IPlayerEntity)PL).rdbt$getVampireData();
                        vdata.vampireLevel = 0;
                        vdata.bloodExp = 0;
                        vdata.npcExp = 0;
                        vdata.animalExp = 0;
                        vdata.monsterEXP = 0;
                        vdata.timeSinceMonster = 0;
                        vdata.timeSinceAnimal = 0;
                        vdata.timeSinceNpc = 0;
                        vdata.strengthLevel = 0;
                        vdata.dexterityLevel = 0;
                        vdata.resilienceLevel = 0;
                        vdata.hypnotismLevel = 0;
                        vdata.superHearingLevel = 0;
                        vdata.bloodSpeedLevel = 0;
                        vdata.graftingLevel = 0;
                        vdata.fleshBudLevel = 0;
                        vdata.daggerSplatterLevel = 0;
                        vdata.jumpLevel = 0;
                        vdata.ripperEyesLevel = 0;
                        vdata.freezeLevel = 0;
                        S2CPacketUtil.beamVampireData(PL);
                    }
            }
        }
        return targets.size();
    }
    public static int roundaboutMaxFateSkills(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                if (FateTypes.isVampire(LE)){
                    if (LE instanceof Player PL){
                        VampireData vdata = ((IPlayerEntity)PL).rdbt$getVampireData();
                        vdata.strengthLevel = VampireData.strengthMaxLevel;
                        vdata.dexterityLevel = VampireData.dexterityMaxLevel;
                        vdata.resilienceLevel = VampireData.reslienceMaxLevel;
                        vdata.hypnotismLevel = VampireData.hypnotismMaxLevel;
                        vdata.superHearingLevel = VampireData.superHearingMaxLevel;
                        vdata.bloodSpeedLevel = VampireData.bloodSpeedMaxLevel;
                        vdata.graftingLevel = VampireData.graftingMaxLevel;
                        vdata.fleshBudLevel = VampireData.fleshBudMaxLevel;
                        vdata.daggerSplatterLevel = VampireData.daggerSplatterMaxLevel;
                        vdata.jumpLevel = VampireData.jumpMaxLevel;
                        vdata.ripperEyesLevel = VampireData.ripperEyesMaxLevel;
                        vdata.freezeLevel = VampireData.freezeMaxLevel;
                        S2CPacketUtil.beamVampireData(PL);
                    }
                }
            }
        }
        return targets.size();
    }

    public static int roundaboutSetVampireSkills(CommandSourceStack source, Collection<? extends Entity> targets,
                                                 int strengthLevel, int dexterityLevel, int resilienceLevel,
                                                 int hypnotismLevel, int superHearingLevel, int bloodSpeedLevel,
                                                 int graftingLevel, int fleshBudLevel, int daggerSplatterLevel,
                                                 int jumpLevel, int ripperEyesLevel, int freezeLevel) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                if (FateTypes.isVampire(LE)){
                    if (LE instanceof Player PL){
                        VampireData vdata = ((IPlayerEntity)PL).rdbt$getVampireData();
                        vdata.setStrengthLevel(strengthLevel);
                        vdata.setDexterityLevel(dexterityLevel);
                        vdata.setResilienceLevel(resilienceLevel);
                        vdata.setHypnotismLevel(hypnotismLevel);
                        vdata.setSuperHearingLevel(superHearingLevel);
                        vdata.setBloodSpeedLevel(bloodSpeedLevel);
                        vdata.setGraftingLevel(graftingLevel);
                        vdata.setFleshBudLevel(fleshBudLevel);
                        vdata.setDaggerSplatterLevel(daggerSplatterLevel);
                        vdata.setJumpLevel(jumpLevel);
                        vdata.setRipperEyesLevel(ripperEyesLevel);
                        vdata.setFreezeLevel(freezeLevel);
                        S2CPacketUtil.beamVampireData(PL);
                    }
                }
            }
        }
        return targets.size();
    }

    public static int roundaboutSetVampireSkill(CommandSourceStack source, Collection<? extends Entity> targets,
                                                 int number, int value) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                if (FateTypes.isVampire(LE)){
                    if (LE instanceof Player PL){
                        VampireData vdata = ((IPlayerEntity)PL).rdbt$getVampireData();
                        if (number == 0){
                            vdata.setStrengthLevel(value);
                        } else if (number == 1){
                            vdata.setDexterityLevel(value);
                        } else if (number == 2){
                            vdata.setResilienceLevel(value);
                        } else if (number == 3){
                            vdata.setHypnotismLevel(value);
                        } else if (number == 4){
                            vdata.setSuperHearingLevel(value);
                        } else if (number == 5){
                            vdata.setBloodSpeedLevel(value);
                        } else if (number == 6){
                            vdata.setGraftingLevel(value);
                        } else if (number == 7){
                            vdata.setFleshBudLevel(value);
                        } else if (number == 8){
                            vdata.setDaggerSplatterLevel(value);
                        } else if (number == 9){
                            vdata.setJumpLevel(value);
                        } else if (number == 10){
                            vdata.setFreezeLevel(value);
                        } else if (number == 11){
                            vdata.setDexterityLevel(value);
                        }
                        S2CPacketUtil.beamVampireData(PL);
                    }
                }
            }
        }
        return targets.size();
    }


    public static int roundaboutSetStandLevel(CommandSourceStack source, Collection<? extends Entity> targets, int level) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                if (entity instanceof Player PE) {
                    IPlayerEntity ipe = ((IPlayerEntity)PE);
                    StandUser user = ((StandUser) PE);
                    ItemStack standDisc = user.roundabout$getStandDisc();
                    int standLevel = ipe.roundabout$getStandLevel();
                    if (!standDisc.isEmpty() && !(standDisc.getItem() instanceof MaxStandDiscItem)){
                        ipe.roundabout$setStandExp(0);
                        ipe.roundabout$setStandLevel((byte) Math.min(user.roundabout$getStandPowers().getMaxLevel(),level));
                        user.roundabout$updateStandDisc(MainUtil.saveToDiscData(PE,standDisc).copy());
                    }
                }
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup_specific.multiple", targets.size()), true);
        }
        return targets.size();
    }
    public static int executeDaze(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                AbilityScapeBasis.setDazed(LE, (byte) 20);

            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.heal.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.heal.multiple", targets.size()), true);
        }
        return targets.size();
    }
    public static int executeReplenish(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                LE.removeAllEffects();
                ((LivingEntity) entity).setHealth(((LivingEntity) entity).getMaxHealth());
                if (entity instanceof Player PE){
                    ((StandUser) PE).roundabout$setLocacacaCurse((byte) -1);
                    PE.getFoodData().setFoodLevel(20);
                    PE.getFoodData().setSaturation(14.4F);
                    if (((IFatePlayer)PE).rdbt$getFatePowers() instanceof ZombieFate zf){
                        zf.setZombieFishCount(5);
                    }
                    ((StandUser) PE).roundabout$setHeat(0);
                    ((StandUser) PE).roundabout$setBalloonLevel(0);
                    MainUtil.clearCooldowns(PE);
                    ((StandUser) PE).roundabout$updateSealedTicks(-1);
                    ((StandUser) PE).roundabout$setMaxSealedTicks(-1);
                    S2CPacketUtil.sendIntPowerDataPacket(PE,PacketDataIndex.S2C_INT_MAX_SEAL,-1);
                    ((IPlayerEntity) PE).rdbt$setLevelDecreaseTicks(0);
                    ((IPlayerEntity) PE).roundabout$setPurpleHazePods((byte) 6);
                    S2CPacketUtil.syncPurpleHazePods((ServerPlayer) PE, (byte) 6);

                    StandPowers powers = ((StandUser) PE).roundabout$getStandPowers();
                    if (powers != null) { powers.onReplenishCommand(); }
                    /*if (powers instanceof PowersKingCrimson pcc){
                        pcc.skipFatigue = 0;
                    }*/
                }

            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.heal.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.heal.multiple", targets.size()), true);
        }
        return targets.size();
    }
    public static int executeHeal(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                ((LivingEntity) entity).setHealth(((LivingEntity) entity).getMaxHealth());
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.heal.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.heal.multiple", targets.size()), true);
        }
        return targets.size();
    }
    public static int roundaboutSpinSkipItemThrow(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity le && ((SpinUser) le).roundabout$hasSpin()) {
                if (le instanceof Player player) {
                    SpinData sdata = ((IPlayerEntity) player).rdbt$getSpinData();
                    sdata.uniqueItemsThrown = sdata.uniqueItemsNeeded;
                    if (sdata.spinLearningStage < 1) {
                        sdata.spinLearningStage = 1;
                    }
                    S2CPacketUtil.beamSpinData(player);
                }
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable("commands.roundabout.levelup_specific.single", targets.iterator().next().getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable("commands.roundabout.levelup_specific.multiple", targets.size()), true);
        }
        return targets.size();
    }
    public static int roundaboutSetPower(CommandSourceStack source, Collection<? extends Entity> targets, String power) {

        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                if (power.equalsIgnoreCase("spin")){
                    if (LE instanceof Player PL){
                        ((SpinUser)PL).roundabout$setHasSpin(true);
                        S2CPacketUtil.beamSpinData(PL);
                    }
                } else if (power.equalsIgnoreCase("stand")){
                    source.sendFailure(Component.translatable("commands.roundabout.argument.power_type.invalid_stand", power.toLowerCase()));
                    return targets.size();
                } else {
                    source.sendFailure(Component.translatable("commands.roundabout.argument.power_type.invalid", power.toLowerCase()));
                    return targets.size();
                }
            }
        }

        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable("commands.roundabout.argument.power_type.valid_2", ((Entity)targets.iterator().next()).getDisplayName(),power), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.argument.power_type.valid", targets.size(), power), true);
        }
        return targets.size();
    }
    public static int roundaboutRemovePower(CommandSourceStack source, Collection<? extends Entity> targets, String power) {

        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                if (power.equalsIgnoreCase("spin")){
                    if (LE instanceof Player PL){
                        ((SpinUser)PL).roundabout$setHasSpin(false);
                        S2CPacketUtil.beamSpinData(PL);
                    }
                } else if (power.equalsIgnoreCase("stand")){
                    source.sendFailure(Component.translatable("commands.roundabout.argument.power_type.invalid_stand", power.toLowerCase()));
                    return targets.size();
                } else {
                    source.sendFailure(Component.translatable("commands.roundabout.argument.power_type.invalid", power.toLowerCase()));
                    return targets.size();
                }
            }
        }

        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable("commands.roundabout.argument.power_type_remove.valid_2", power, ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.argument.power_type_remove.valid", power, targets.size()), true);
        }
        return targets.size();
    }
    static int levelup(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof Player PE) {
                IPlayerEntity ipe = ((IPlayerEntity)PE);
                StandUser user = ((StandUser) PE);
                ItemStack standDisc = user.roundabout$getStandDisc();
                int standLevel = ipe.roundabout$getStandLevel();
                if (!standDisc.isEmpty() && !(standDisc.getItem() instanceof MaxStandDiscItem) &&
                        standLevel < user.roundabout$getStandPowers().getMaxLevel()){
                    ipe.roundabout$setStandExp(0);
                    ipe.roundabout$setStandLevel((byte) (standLevel+1));
                }
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.levelup.multiple", targets.size()), true);
        }
        return targets.size();
    }
    static int executeDebugSummon(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity le) {
                ((StandUser) entity).roundabout$setStandDisc(ModItems.STAND_DISC_THE_WORLD.getDefaultInstance());
                ((StandUser) entity).roundabout$setStandPowers(new PowersTheWorld(le));
                ((StandUser) entity).roundabout$summonStand(entity.level(), true,true);
            }
        }
        if (targets.size() == 1) {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.force_summon.single", ((Entity)targets.iterator().next()).getDisplayName()), true);
        } else {
            source.sendSuccess(() -> Component.translatable(  "commands.roundabout.force_summon.multiple", targets.size()), true);
        }
        return targets.size();
    }

    static int executeDebugAttack(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                ((StandUser) entity).roundabout$tryPower(PowerIndex.ATTACK, true);
            }
        }
        return targets.size();
    }
    static int executeDebugSpecial(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                ((StandUser) entity).roundabout$tryPower(PowerIndex.SPECIAL, true);
            }
        }
        return targets.size();
    }

    static int executeDebugBarrage(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                ((StandUser) entity).roundabout$tryPower(PowerIndex.BARRAGE, true);
            }
        }
        return targets.size();
    }

    static int executeDebugGuard(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity) {
                ((StandUser) entity).roundabout$tryPower(PowerIndex.GUARD, true);
            }
        }
        return targets.size();
    }

    static int executeDebugCancel(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (Entity entity : targets) {
            if (entity instanceof LivingEntity LE) {
                ((StandUser) entity).roundabout$tryPower(PowerIndex.NONE, true);
                if (((TimeStop) entity.level()).isTimeStoppingEntity(LE)){
                    ((StandUser) entity).roundabout$tryPower(PowerIndex.SPECIAL_FINISH, true);
                }
            }
        }
        return targets.size();
    }


    static int executeDebugAbility(CommandSourceStack source, Collection<? extends Entity> targets, int ability) {
        if (ability < 100) {
            for (Entity entity : targets) {
                if (entity instanceof LivingEntity) {
                    ((StandUser) entity).roundabout$tryPower((byte) ability, true);
                }
            }
        }
        return targets.size();
    }
}
