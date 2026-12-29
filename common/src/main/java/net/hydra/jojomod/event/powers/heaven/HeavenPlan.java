package net.hydra.jojomod.event.powers.heaven;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.entity.stand.WhitesnakeEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.index.OffsetIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.visagedata.voicedata.PucciVoice;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandArrowItem;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.networking.HeavenPasswordMessages;
import net.hydra.jojomod.platform.Services;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersWhitesnake;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.phys.Vec3;

public final class HeavenPlan {
    public static final int FUSION_LEVEL = 6;
    public static final int MAX_LEVEL = 7;
    static final int NEW_MOON_PHASE = 4;
    public static final String BONE_HINT = "heaven_plan.roundabout.bone_hint";
    public static final String COMPASS_HINT = "heaven_plan.roundabout.compass_hint";
    public static final String FUSION_HINT = "heaven_plan.roundabout.fusion_hint";
    public static final String MOON_HINT = "heaven_plan.roundabout.moon_hint";
    private static final String DATA = "HeavenPlan";
    private static final String FUSED = "Fused";
    private static final String BONE_HINT_SHOWN = "BoneHintShown";
    private static final String COMPASS_HINT_SHOWN = "CompassHintShown";
    private static final String MOON_HINT_SHOWN = "MoonHintShown";
    private static final String ASCENT_DECLINED = "AscentDeclined";
    private static final String COMPASS_ORIGIN = "Origin";
    private static final String COMPASS_DIMENSION = "Dimension";
    private static final String COMPASS_TARGET = "Target";
    private static final String COMPASS_MOON = "Moon";
    private static final String FUSION_AFTERMATH = "RoundaboutHeavenFusionAftermath";
    private static final int FUSION_HINT_DELAY = 40;
    private static final int FUSION_EFFECT_DURATION = 5 * 60 * 20;
    private static final int DEFAULT_COMPASS_MIN_DISTANCE = 1750;
    private static final int DEFAULT_COMPASS_MAX_DISTANCE = 2000;
    private static final double GLOW_DISTANCE = 100.0;
    private static final double EVOLUTION_DISTANCE = 10.0;

    private HeavenPlan() {}

    public static boolean firstPartEnabled() {
        var settings = ConfigManager.getConfig().heavenPlanSettings;
        return settings == null || !Boolean.TRUE.equals(settings.disableFirstPart);
    }

    public static boolean secondPartEnabled() {
        var settings = ConfigManager.getConfig().heavenPlanSettings;
        return settings == null || !Boolean.TRUE.equals(settings.disableSecondPart);
    }

    public static boolean cursedBoneCraftEnabled() {
        var settings = ConfigManager.getConfig().heavenPlanSettings;
        return settings == null || !Boolean.FALSE.equals(settings.disableCursedBoneCraft);
    }

    public static boolean oreDistortionEnabled() {
        var settings = ConfigManager.getConfig().cMoonSettings;
        return settings == null || !Boolean.FALSE.equals(settings.cMoonDistortionIncludesOres);
    }

    public static boolean oreDistortionRequiresPickaxe() {
        var settings = ConfigManager.getConfig().cMoonSettings;
        return settings != null && Boolean.TRUE.equals(settings.cMoonDistortionRequiresPickaxe);
    }

    public static boolean isWhitesnake(ItemStack disc) {
        return disc.is(ModItems.STAND_DISC_WHITESNAKE) || disc.is(ModItems.MAX_STAND_DISC_WHITESNAKE);
    }

    private static boolean hasFlag(CompoundTag data, String key) {
        return data != null && data.getBoolean(key);
    }

    public static boolean fused(ItemStack disc) {
        CompoundTag data = disc.getTagElement(DATA);
        return disc.is(ModItems.MAX_STAND_DISC_WHITESNAKE) || hasFlag(data, FUSED);
    }

    public static boolean canFuse(Player player) {
        if (!firstPartEnabled()) return false;
        ItemStack disc = ((StandUser) player).roundabout$getStandDisc();
        return player.isAlive() && !player.isSpectator() && isWhitesnake(disc) && !fused(disc)
                && ((IPlayerEntity) player).roundabout$getStandLevel() == FUSION_LEVEL;
    }

    public static boolean isFusing(Player player) {
        return ((HeavenCutsceneState) player).roundabout$getFusionStart() >= 0;
    }

    public static boolean isEvolving(Player player) {
        return ((HeavenCutsceneState) player).roundabout$isEvolving();
    }

    public static boolean isAscending(Player player) {
        return ((HeavenCutsceneState) player).roundabout$getAscentStart() >= 0;
    }

    public static boolean locksInput(Player player) {
        return isFusing(player) || isEvolving(player) || isAscending(player);
    }

    public static boolean isEvolvingStand(StandEntity stand) {
        return stand.getUser() instanceof Player player && isEvolving(player)
                && ((StandUser) player).roundabout$getStand() == stand;
    }

    public static boolean startFusion(ServerPlayer player, InteractionHand hand) {
        if (!canFuse(player) || locksInput(player) || player.isSleeping() || player.isPassenger()
                || player.isFallFlying() || !player.getItemInHand(hand).is(ModItems.GREEN_BABY)) {
            return false;
        }
        StandUser user = (StandUser) player;
        if (user.roundabout$getStandPowers() instanceof PowersWhitesnake powers
                && (powers.isPiloting() || powers.isAutoMode() || powers.isClashing())) {
            return false;
        }
        if (!hasSummonedStand(user)) {
            user.roundabout$summonStand(player.level(), true, false);
            if (!hasSummonedStand(user)) {
                return false;
            }
        }
        player.closeContainer();
        player.stopUsingItem();
        resetPowersForCutscene(user);
        player.setSprinting(false);
        int slot = hand == InteractionHand.MAIN_HAND ? player.getInventory().selected : Inventory.SLOT_OFFHAND;
        String lyric = HeavenPassword.lyric(player.getItemInHand(hand));
        boolean shortFusion = !lyric.isEmpty();
        ((HeavenCutsceneState) player).roundabout$startFusion(slot, shortFusion);
        boolean pucci = ((IPlayerEntity) player).roundabout$getVoiceData() instanceof PucciVoice;
        SoundEvent sound = shortFusion
                ? (pucci ? ModSounds.GREEN_BABY_FUSION_SHORT_PUCCI_EVENT : ModSounds.GREEN_BABY_FUSION_SHORT_EVENT)
                : (pucci ? ModSounds.GREEN_BABY_FUSION_EVENT : ModSounds.GREEN_BABY_FUSION_VOICELESS_EVENT);
        player.level().playSound(null, player.blockPosition(), sound, SoundSource.PLAYERS, 1, 1);
        if (shortFusion) {
            HeavenPasswordMessages.showLyric(player, lyric);
        }
        return true;
    }

    private static boolean hasSummonedStand(StandUser user) {
        return user.roundabout$getActive() && user.roundabout$hasStandOut();
    }

    static void resetPowersForCutscene(StandUser user) {
        user.roundabout$tryPower(PowerIndex.NONE, true);
        user.roundabout$tryPowerP(PowerIndex.NONE, true);
        user.roundabout$tryPowerF(PowerIndex.NONE, true);
    }

    private static void saveStandDisc(ServerPlayer player, ItemStack disc) {
        ((StandUser) player).roundabout$updateStandDisc(MainUtil.saveToDiscData(player, disc));
    }

    public static void finishFusion(ServerPlayer player) {
        StandUser user = (StandUser) player;
        ItemStack disc = user.roundabout$getStandDisc().copy();
        disc.getOrCreateTagElement(DATA).putBoolean(FUSED, true);
        ((IPlayerEntity) player).roundabout$setStandExp(0);
        saveStandDisc(player, disc);
        StandArrowItem.playAcquisitionEffects(player);
        player.displayClientMessage(Component.translatable("leveling.roundabout.levelup.moves")
                .withStyle(ChatFormatting.AQUA), true);
        Services.PLATFORM.entityData(player).putLong(FUSION_AFTERMATH, player.level().getGameTime() + FUSION_HINT_DELAY);
    }

    public static void tickFusionAftermath(ServerPlayer player) {
        CompoundTag data = Services.PLATFORM.entityData(player);
        if (!data.contains(FUSION_AFTERMATH) || player.level().getGameTime() < data.getLong(FUSION_AFTERMATH)) {
            return;
        }
        data.remove(FUSION_AFTERMATH);
        if (player.isAlive()) {
            player.displayClientMessage(Component.translatable(FUSION_HINT), true);
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, FUSION_EFFECT_DURATION, 1, false, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, FUSION_EFFECT_DURATION, 0, false, false, true));
        }
    }

    public static void updateProgress(ServerPlayer player) {
        if (!firstPartEnabled()) return;
        StandUser user = (StandUser) player;
        ItemStack disc = user.roundabout$getStandDisc();
        if (!isWhitesnake(disc)) {
            return;
        }
        IPlayerEntity progress = (IPlayerEntity) player;
        int level = progress.roundabout$getStandLevel();
        if (!firstPartEnabled()) {
            if (level == MAX_LEVEL) updateCompassProgress(player, user, disc);
        } else if (!fused(disc)) {
            if (level >= FUSION_LEVEL) updateBoneProgress(player, user, disc, progress, level);
        } else if (level == MAX_LEVEL) {
            updateCompassProgress(player, user, disc);
        }
    }

    private static void updateBoneProgress(ServerPlayer player, StandUser user, ItemStack disc,
            IPlayerEntity progress, int level) {
        boolean correctLevel = level > FUSION_LEVEL;
        if (correctLevel) {
            progress.roundabout$setStandLevel((byte) FUSION_LEVEL);
            progress.roundabout$setStandExp(0);
        }
        CompoundTag data = disc.getTagElement(DATA);
        boolean showHint = !hasFlag(data, BONE_HINT_SHOWN);
        if (correctLevel || showHint) {
            ItemStack updated = disc.copy();
            updated.getOrCreateTagElement(DATA).putBoolean(BONE_HINT_SHOWN, true);
            saveStandDisc(player, updated);
        }
        if (showHint) {
            player.displayClientMessage(Component.translatable(BONE_HINT), true);
        }
    }

    private static void updateCompassProgress(ServerPlayer player, StandUser user, ItemStack disc) {
        ServerLevel level = player.serverLevel();
        CompoundTag current = disc.getTagElement(DATA);
        boolean showHint = !hasFlag(current, COMPASS_HINT_SHOWN);
        boolean first = current == null || !current.contains(COMPASS_ORIGIN);
        String dimension = level.dimension().location().toString();
        long day = Math.floorDiv(level.getServer().overworld().getDayTime(), 24000L);
        long moon = Math.floorDiv(day - NEW_MOON_PHASE, 8);
        boolean updateTarget = first || dimension.equals(current.getString(COMPASS_DIMENSION))
                && compassTargetNeedsRefresh(player, current, moon);
        if (!showHint && !updateTarget) {
            return;
        }

        ItemStack updated = disc.copy();
        CompoundTag data = updated.getOrCreateTagElement(DATA);
        if (showHint) {
            data.putBoolean(COMPASS_HINT_SHOWN, true);
        }
        if (updateTarget) {
            BlockPos origin = first ? player.blockPosition() : NbtUtils.readBlockPos(data.getCompound(COMPASS_ORIGIN));
            if (first) {
                data.put(COMPASS_ORIGIN, NbtUtils.writeBlockPos(origin));
                data.putString(COMPASS_DIMENSION, dimension);
            }
            BlockPos destination = pickTarget(level, origin);
            if (destination == null) {
                data.remove(COMPASS_TARGET);
            } else {
                data.put(COMPASS_TARGET, NbtUtils.writeBlockPos(destination));
            }
            data.putLong(COMPASS_MOON, moon);
        }
        saveStandDisc(player, updated);
        if (showHint && firstPartEnabled()) {
            player.displayClientMessage(Component.translatable(COMPASS_HINT), true);
        }
    }

    private static boolean compassTargetNeedsRefresh(ServerPlayer player, CompoundTag data, long moon) {
        if (data.getLong(COMPASS_MOON) != moon) {
            return true;
        }
        if (!data.contains(COMPASS_TARGET)) {
            return player.tickCount % 20 == 0;
        }
        BlockPos origin = NbtUtils.readBlockPos(data.getCompound(COMPASS_ORIGIN));
        BlockPos target = NbtUtils.readBlockPos(data.getCompound(COMPASS_TARGET));
        var settings = ConfigManager.getConfig().heavenPlanSettings;
        int minimum = settings == null || settings.evolutionPointMinDistance == null
                ? DEFAULT_COMPASS_MIN_DISTANCE : Math.max(0, settings.evolutionPointMinDistance);
        int maximum = settings == null || settings.evolutionPointMaxDistance == null
                ? DEFAULT_COMPASS_MAX_DISTANCE : Math.max(minimum, settings.evolutionPointMaxDistance);
        double distanceSquared = target.distSqr(origin);
        return distanceSquared < (long) minimum * minimum
                || distanceSquared > (long) maximum * maximum
                || !player.level().getWorldBorder().isWithinBounds(target);
    }

    public static void showNewMoonHint(ServerPlayer player) {
        if (!secondPartEnabled()) return;
        StandUser user = (StandUser) player;
        ItemStack disc = user.roundabout$getStandDisc();
        if (!(disc.is(ModItems.STAND_DISC_C_MOON) || disc.is(ModItems.MAX_STAND_DISC_C_MOON))
                || !player.isAlive() || locksInput(player)) {
            return;
        }
        CompoundTag data = disc.getTagElement(DATA);
        if (hasFlag(data, MOON_HINT_SHOWN)) {
            return;
        }

        ItemStack updated = disc.copy();
        updated.getOrCreateTagElement(DATA).putBoolean(MOON_HINT_SHOWN, true);
        saveStandDisc(player, updated);
        player.displayClientMessage(Component.translatable(MOON_HINT), true);
    }

    public static boolean hasDeclinedAscent(Player player) {
        CompoundTag data = ((StandUser) player).roundabout$getStandDisc().getTagElement(DATA);
        return hasFlag(data, ASCENT_DECLINED);
    }

    static void declineAscent(ServerPlayer player) {
        if (!hasDeclinedAscent(player)) {
            StandUser user = (StandUser) player;
            ItemStack disc = user.roundabout$getStandDisc().copy();
            disc.getOrCreateTagElement(DATA).putBoolean(ASCENT_DECLINED, true);
            saveStandDisc(player, disc);
        }
    }

    private static BlockPos pickTarget(ServerLevel level, BlockPos origin) {
        WorldBorder border = level.getWorldBorder();
        int minX = Mth.ceil(border.getMinX());
        int maxX = Mth.floor(border.getMaxX() - 1);
        int minZ = Mth.ceil(border.getMinZ());
        int maxZ = Mth.floor(border.getMaxZ() - 1);
        if (maxX < minX || maxZ < minZ) {
            return null;
        }
        var settings = ConfigManager.getConfig().heavenPlanSettings;
        int minimum = settings == null || settings.evolutionPointMinDistance == null
                ? DEFAULT_COMPASS_MIN_DISTANCE : Math.max(0, settings.evolutionPointMinDistance);
        int maximum = settings == null || settings.evolutionPointMaxDistance == null
                ? DEFAULT_COMPASS_MAX_DISTANCE : Math.max(minimum, settings.evolutionPointMaxDistance);
        for (int attempt = 0; attempt < 32; attempt++) {
            double angle = level.random.nextDouble() * Math.PI * 2;
            double radius = minimum + level.random.nextDouble() * (maximum - minimum);
            int x = Mth.clamp(origin.getX() + Mth.floor(Math.cos(angle) * radius), minX, maxX);
            int z = Mth.clamp(origin.getZ() + Mth.floor(Math.sin(angle) * radius), minZ, maxZ);
            BlockPos target = new BlockPos(x, origin.getY(), z);
            double distanceSquared = target.distSqr(origin);
            if (distanceSquared >= (long) minimum * minimum
                    && distanceSquared <= (long) maximum * maximum && border.isWithinBounds(target)) {
                return target;
            }
        }
        return null;
    }


    public static GlobalPos compassTarget(Player player) {
        ItemStack disc = ((StandUser) player).roundabout$getStandDisc();
        if (!isWhitesnake(disc) || !(fused(disc) || !firstPartEnabled())
                || ((IPlayerEntity) player).roundabout$getStandLevel() != MAX_LEVEL) {
            return null;
        }
        CompoundTag data = disc.getTagElement(DATA);
        if (data == null || !data.contains(COMPASS_TARGET)
                || !player.level().dimension().location().toString().equals(data.getString(COMPASS_DIMENSION))) {
            return null;
        }
        BlockPos destination = NbtUtils.readBlockPos(data.getCompound(COMPASS_TARGET));
        return player.level().getWorldBorder().isWithinBounds(destination)
                ? GlobalPos.of(player.level().dimension(), destination) : null;
    }

    private static double targetDistance(Player player, Vec3 position) {
        GlobalPos target = compassTarget(player);
        return target == null ? Double.POSITIVE_INFINITY
                : Math.hypot(position.x - target.pos().getX() - 0.5, position.z - target.pos().getZ() - 0.5);
    }

    public static float glow(Player player, float partialTick) {
        double distance = targetDistance(player, player.getPosition(partialTick));
        double progress = Mth.clamp((GLOW_DISTANCE - distance) / (GLOW_DISTANCE - EVOLUTION_DISTANCE), 0, 1);
        return (float) Mth.smoothstep(progress);
    }

    public static boolean canEvolve(Player player) {
        return targetDistance(player, player.position()) <= EVOLUTION_DISTANCE;
    }

    public static boolean evolve(ServerPlayer player) {
        StandUser user = (StandUser) player;
        if (locksInput(player) || !canEvolve(player) || !user.roundabout$getActive() || !player.isAlive()
                || player.isSpectator() || player.isSleeping() || user.roundabout$isClashing()
                || !(user.roundabout$getStand() instanceof WhitesnakeEntity whitesnake) || !whitesnake.isAlive()
                || whitesnake.level() != player.level()) {
            return false;
        }
        PowersWhitesnake powers = PowersWhitesnake.getWhitesnakePowers(player);
        if (powers == null || powers.isPiloting() || powers.isAutoMode()
                || !(ModItems.STAND_DISC_C_MOON instanceof StandDiscItem disc)
                || !disc.standPowers.isStandEnabled()) {
            return false;
        }
        player.closeContainer();
        player.stopUsingItem();
        player.setSprinting(false);
        resetPowersForCutscene(user);
        powers.onStandSwitch();
        whitesnake.setOffsetType(OffsetIndex.FOLLOW);
        ((HeavenCutsceneState) player).roundabout$startEvolution(new HeavenEvolution(whitesnake, disc));
        user.roundabout$setActive(false);
        return true;
    }
}
