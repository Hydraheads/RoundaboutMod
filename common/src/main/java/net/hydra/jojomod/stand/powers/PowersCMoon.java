package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.platform.Services;

import net.hydra.jojomod.stand.powers.cmoon.BarrageRhythm;
import net.hydra.jojomod.stand.powers.cmoon.CMoonForwardBarrage;
import net.hydra.jojomod.stand.powers.cmoon.ComboVoice;
import net.hydra.jojomod.stand.powers.cmoon.FieldArrows;
import net.hydra.jojomod.stand.powers.cmoon.SkillChord;
import net.hydra.jojomod.stand.powers.cmoon.TerrainInversion;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.item.ModItems;
import java.util.*;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.KeyboardPilotInput;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.hud.StandHudRender;
import net.hydra.jojomod.stand.powers.cmoon.Balance;
import net.hydra.jojomod.event.cmoon.WorldHooks;
import net.hydra.jojomod.util.cmoon.animation.DashRules;
import net.hydra.jojomod.client.cmoon.GravityHud;
import net.hydra.jojomod.util.cmoon.HeldItemLock;
import net.hydra.jojomod.util.cmoon.SurfacePlacement;
import net.hydra.jojomod.util.cmoon.SurfaceTargets;
import net.hydra.jojomod.util.cmoon.TrapHold;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.hydra.jojomod.entity.projectile.StandArrowEntity;
import net.hydra.jojomod.util.gravity.cmoon.FieldEdge;
import net.hydra.jojomod.util.gravity.cmoon.FieldGravity;
import net.hydra.jojomod.util.gravity.cmoon.FieldImmunity;
import net.hydra.jojomod.util.gravity.cmoon.FieldObjectGravity;
import net.hydra.jojomod.util.gravity.cmoon.FieldPreparation;
import net.hydra.jojomod.util.gravity.cmoon.FieldRules;
import net.hydra.jojomod.util.gravity.cmoon.FlightPlacement;
import net.hydra.jojomod.util.gravity.cmoon.GravityMovement;
import net.hydra.jojomod.util.gravity.cmoon.LeapAirUse;
import net.hydra.jojomod.util.gravity.cmoon.LeapMotion;
import net.hydra.jojomod.util.gravity.cmoon.PilotGravity;
import net.hydra.jojomod.util.gravity.cmoon.PlayerLaunch;
import net.hydra.jojomod.util.gravity.cmoon.VehicleFlight;
import net.hydra.jojomod.networking.cmoon.Network;
import net.hydra.jojomod.networking.cmoon.VisualCue;

import net.hydra.jojomod.util.cmoon.Mechanics;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.event.*;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.event.powers.heaven.HeavenAscent;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.util.*;
import net.hydra.jojomod.util.gravity.*;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.*;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.phys.*;

/** C-Moon stand powers: skills, field, piloting and cooldowns */
public class PowersCMoon extends PowersWhitesnake {
    // Ability slots shared by the C-Moon HUD and input handlers
    private static final byte GRUNT_1 = 24;
    private static final byte GRUNT_2 = 25;
    private static final byte GRUNT_3 = 26;
    private static final byte TARGET_VOICE = 27;
    private static final byte PILOT_VOICE = 28;

    private static final byte SURFACE = PowerIndex.POWER_2;
    private static final byte TRAP = PowerIndex.POWER_2_SNEAK;
    private static final byte LAUNCH = PowerIndex.POWER_1_BONUS;
    private static final byte DODGE = PowerIndex.POWER_2_BLOCK;
    private static final byte GRAVITY_FLIP = PowerIndex.POWER_3_EXTRA;
    private static final byte LEAP = PowerIndex.POWER_3_SNEAK;
    private static final byte TIME_FOR_HEAVEN = PowerIndex.POWER_3_BONUS;
    private static final int SURFACE_TAP_TICKS = 24;
    private static final int SURFACE_APPROACH_TICKS = 4;
    private static final int SURFACE_RETURN_START_TICK = 18;
    private static final int PILOT_GROUND_GRACE_TICKS = 3;
    private static final int PILOT_JUMP_ANIMATION_COOLDOWN_TICKS = 10;
    private static final String HALF_WAY_TO_HEAVEN = "HalfWayToHeaven";
    private static final List<Byte> SKINS = List.of(CMoonEntity.ORIGINAL_SKIN, CMoonEntity.BLUE_MOON_SKIN,
            CMoonEntity.SEA_MOON_SKIN, CMoonEntity.AZURE_SKIN, CMoonEntity.MINT_SKIN,
            CMoonEntity.NEGATIVE_MOON_SKIN, CMoonEntity.GREY_SKIN,
            CMoonEntity.GENTLEMAN_SKIN, CMoonEntity.SUMMER_MOON_SKIN, CMoonEntity.HEAVENS_DREAM_SKIN,
            CMoonEntity.DEIMOS_SKIN);

    // Cooldown slots mirror the common Roundabout skill layout
    private static final byte FIELD_COOLDOWN = PowerIndex.SKILL_1;
    private static final byte LAUNCH_COOLDOWN = PowerIndex.SKILL_1_SNEAK;
    private static final byte SURFACE_COOLDOWN = PowerIndex.SKILL_2;
    private static final byte TRAP_COOLDOWN = PowerIndex.SKILL_2_SNEAK;
    private static final byte GRAVITY_COOLDOWN = PowerIndex.SKILL_3;
    private static final byte LEAP_COOLDOWN = PowerIndex.SKILL_4_SNEAK;
    private static final byte VEHICLE_COOLDOWN = PowerIndex.SKILL_EXTRA;
    private static final byte DODGE_COOLDOWN = PowerIndex.SKILL_EXTRA_2;
    // Remote attacks and field actions keep their state between input ticks
    private int autoCharge = -1;
    private int mobInversionCharge;
    private UUID autoSpecialTarget;
    private boolean autoThrust, autoBarrage, clientSurfaceWasActive;
    private final List<Delayed> delayed = new ArrayList<>();
    private final TerrainInversion terrainInversion = new TerrainInversion();
    private long chargeStart = -1000, lastActionTick = -1;
    private long pendingLeapTick = -1;
    private int lastAction = -1;
    private final SkillChord skill3Chord = new SkillChord();
    private final ComboVoice comboVoice = new ComboVoice();
    private final BarrageRhythm barrageRhythm = new BarrageRhythm();
    private final CMoonForwardBarrage forwardRush = new CMoonForwardBarrage();
    private UUID lastAutoVoiceTarget;
    private boolean barrageFinisherPlayed;
    private boolean dispatchingPilotDash;
    private boolean inversionHitConsumed;
    private long remoteAttackBlockedUntil = Long.MIN_VALUE;
    private long lastPilotGroundTick = Long.MIN_VALUE;
    private int lastGroundedStandId;
    private long lastPilotJumpAnimationTick = Long.MIN_VALUE;
    private boolean launchLanded;
    private int pilotStrikeTicks;
    private int surfaceAnimationTicks;
    private boolean clearSlowOnLanding;
    private int charge, slowTicks, launchTick;
    // Field energy is drained by active gravity effects and restored afterwards
    private double energy = Balance.FIELD_CAPACITY;
    private long reflectionUntil;
    private final Set<UUID> reflectedProjectiles = new HashSet<>();
    private int fieldActivityTicks, fieldIdleTicks;
    private Vec3 fieldOwnerPosition;
    private boolean field, dodge, vehicleFlightActive;
    private Vec3 launchDirection = Vec3.ZERO, surfaceApproachStart = Vec3.ZERO, surfaceApproachEnd = Vec3.ZERO;
    private int surfaceTravelTicks;
    private List<BlockPos> surfaceLiftBlocks = List.of();
    private Entity floatedVehicle;
    private boolean vehicleHadNoGravity;
    private int personalGravityHits;
    private Direction personalGravity = Direction.DOWN;
    private double personalFallStart;
    private int fieldChargeTicks, fieldChargeTotal, fieldChargeRate, fieldChargeValue, fieldElapsed, fieldDuration,
            fieldCooldownFactor;
    private double fieldRadius;
    private final Set<UUID> fieldMarked = new HashSet<>();
    private final Map<UUID, Direction> fieldDirections = new HashMap<>();
    private final Set<LivingEntity> fieldTargets = Collections.newSetFromMap(new IdentityHashMap<>());
    private final Set<Entity> fieldObjects = Collections.newSetFromMap(new IdentityHashMap<>());
    // Three grounded arrows unlock the Ultimate Requiem skin group
    private final FieldArrows fieldArrows = new FieldArrows();
    private boolean halfWayToHeavenUnlocked;
    // Slow each projectile once while the field is active
    private final Set<Entity> fieldProjectiles = Collections.newSetFromMap(new IdentityHashMap<>());
    private LivingEntity markingPunch;
    private LivingEntity leapEmitter;
    private int leapAge;
    private boolean leapAirborne;

    // vinder!
    public PowersCMoon(LivingEntity entity) {
        super(entity);
    }

    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersCMoon(entity);
    }

    @Override
    public StandEntity getNewStandEntity() {
        return ModEntities.C_MOON.create(self.level());
    }

    @Override
    public boolean returnFakeStandForHud() {
        return isPiloting() || !hasStandActive(self) || getStandEntity(self) == null;
    }

    @Override
    public StandEntity getStandForHUDIfFake() {
        StandEntity display = super.getStandForHUDIfFake();
        if (display != null) display.setFadeOut(display.getMaxFade());
        return display;
    }

    @Override
    public boolean isStandEnabled() {
        return ClientNetworking.getAppropriateConfig().cMoonSettings.enableCMoon;
    }

    @Override
    public boolean isWip() {
        return true;
    }

    @Override
    public Component ifWipListDevStatus() {
        return Component.translatable("roundabout.dev_status.active").withStyle(ChatFormatting.AQUA);
    }

    @Override
    public Component ifWipListDev() {
        return Component.literal("Vinder").withStyle(ChatFormatting.RED);
    }

    @Override
    public void appendWipCredits(List<Component> tooltip) {
        tooltip.add(Component.translatable("roundabout.dev_status.c_moon.code", ifWipListDev()).withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("roundabout.dev_status.c_moon.sfx",
                Component.literal("mendeso200").withStyle(ChatFormatting.BLUE)).withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("roundabout.dev_status.c_moon.textures",
                Component.literal("ditchu").withStyle(ChatFormatting.LIGHT_PURPLE)).withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("roundabout.dev_status.c_moon.animation",
                Component.literal("We").withStyle(style -> style.withColor(0x842593))).withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("roundabout.dev_status.c_moon.model",
                Component.literal("Loquito(aka Tubularosaurus)").withStyle(ChatFormatting.AQUA)).withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("roundabout.dev_status.c_moon.team").withStyle(ChatFormatting.WHITE));
    }

    @Override
    public int getMaxGuardPoints() {
        return ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGuardPoints;
    }

    @Override
    public int getMaxPilotRange() {
        return ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonPilotRange;
    }

    @Override
    public int getMaxPilotVerticalRange() {
        return ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonPilotRange;
    }

    @Override
    public float getMiningMultiplier() {
        return ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonMiningSpeedPercent * .01f;
    }

    @Override
    public int getMiningLevel() {
        return ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonMiningTier;
    }

    @Override
    public boolean setPowerAttack() {
        boolean accepted = super.setPowerAttack();
        if (accepted && !(self instanceof Mob)) {
            var settings = ClientNetworking.getAppropriateConfig().cMoonSettings;
            setAttackTimeMax((getActivePowerPhase() == 3 ? settings.cMoonCooldownsComboFinisherTicks
                    : settings.cMoonCooldownsPunchTicks) + getMeltLevel() * 3 + getExtraPunchTime());
        }
        if (accepted && !self.level().isClientSide && (isPiloting() || isAutoMode())
                && getActivePower() == PowerIndex.ATTACK && getAttackTimeDuring() == 0) {
            int clip = comboVoice.attack(getActivePowerPhase(), self.getRandom()::nextInt);
            if (clip > 0) playSoundsIfNearby((byte) (GRUNT_1 + clip - 1), 16, false, true);
        }
        return accepted;
    }

    @Override
    public boolean setPowerBarrageCharge() {
        finishForwardBarrage();
        return super.setPowerBarrageCharge();
    }

    @Override
    public void setPowerBarrage() {
        if (getActivePower() == PowerIndex.BARRAGE && getAttackTimeDuring() >= 0) return;
        barrageFinisherPlayed = false;
        super.setPowerBarrage();
        CMoonEntity stand = moon();
        if (!self.level().isClientSide && stand != null && !isStandVoiceMuted()) stand.startBarrageVoice();
        if (forwardRush.takeQueued()) requestForwardBarrage();
    }

    public void onAutoTargetSelected(LivingEntity target) {
        if (self.level().isClientSide || !isAutoMode() || target == null || !validAutoTarget(target)
                || target.getUUID().equals(lastAutoVoiceTarget)) return;
        lastAutoVoiceTarget = target.getUUID();
        playSoundsIfNearby(TARGET_VOICE, 16, false, true);
    }

    @Override
    public int getBarrageRecoilTime() {
        return ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonCooldownsBarrageRecoveryTicks;
    }

    @Override
    public List<Byte> getSkinList() {
        if (!(self instanceof Player player)) return SKINS;
        boolean allSkinsAvailable = hasGoldenDisc() || player.isCreative();
        List<Byte> skins = new ArrayList<>(SKINS);
        if (allSkinsAvailable || ((IPlayerEntity) player).roundabout$getUnlockedBonusSkin()) {
            skins.add(CMoonEntity.ULTIMATE_REQUIEM_SKIN);
            skins.add(CMoonEntity.JADE_ERA_SKIN);
            skins.add(CMoonEntity.FALSE_IDOL_SKIN);
        }
        if (allSkinsAvailable || halfWayToHeavenUnlocked) skins.add(CMoonEntity.HALF_WAY_TO_HEAVEN_SKIN);
        return skins;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag memory) {
        super.addAdditionalSaveData(memory);
        memory.putBoolean(HALF_WAY_TO_HEAVEN, halfWayToHeavenUnlocked);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag memory) {
        halfWayToHeavenUnlocked = memory.getBoolean(HALF_WAY_TO_HEAVEN);
        super.readAdditionalSaveData(memory);
        if (!(self instanceof Player player) || hasGoldenDisc() || player.isCreative()) return;

        boolean lockedUltimate = CMoonEntity.isUltimateSkin(standSkin) && !memory.getBoolean("BonusSkin");
        boolean lockedHalfWay = standSkin == CMoonEntity.HALF_WAY_TO_HEAVEN_SKIN && !halfWayToHeavenUnlocked;
        if (lockedUltimate || lockedHalfWay) setStandSkinLight(CMoonEntity.ORIGINAL_SKIN);
    }

    @Override
    public Component getSkinName(byte skin) {
        return Component.translatable(switch (skin) {
            case CMoonEntity.BLUE_MOON_SKIN -> "skin.roundabout.c_moon.blue_moon";
            case CMoonEntity.SEA_MOON_SKIN -> "skin.roundabout.c_moon.sea_moon";
            case CMoonEntity.NEGATIVE_MOON_SKIN -> "skin.roundabout.c_moon.negative_moon";
            case CMoonEntity.GENTLEMAN_SKIN -> "skin.roundabout.c_moon.gentleman";
            case CMoonEntity.GREY_SKIN -> "skin.roundabout.c_moon.grey";
            case CMoonEntity.SUMMER_MOON_SKIN -> "skin.roundabout.c_moon.summer_moon";
            case CMoonEntity.AZURE_SKIN -> "skin.roundabout.c_moon.azure";
            case CMoonEntity.MINT_SKIN -> "skin.roundabout.c_moon.mint";
            case CMoonEntity.DEIMOS_SKIN -> "skin.roundabout.c_moon.deimos";
            case CMoonEntity.HEAVENS_DREAM_SKIN -> "skin.roundabout.c_moon.heavens_dream";
            case CMoonEntity.HALF_WAY_TO_HEAVEN_SKIN -> "skin.roundabout.c_moon.half_way_to_heaven";
            case CMoonEntity.ULTIMATE_REQUIEM_SKIN -> "skin.roundabout.c_moon.ultimate_requiem";
            case CMoonEntity.JADE_ERA_SKIN -> "skin.roundabout.c_moon.jade_era";
            case CMoonEntity.FALSE_IDOL_SKIN -> "skin.roundabout.c_moon.false_idol";
            default -> "skin.roundabout.c_moon.original";
        });
    }

    private void unlockUltimate(ServerPlayer player) {
        IPlayerEntity data = (IPlayerEntity) player;
        if (data.roundabout$getUnlockedBonusSkin()) return;
        data.roundabout$setUnlockedBonusSkin(true);
        unlockSecretSkin(player, CMoonEntity.ULTIMATE_REQUIEM_SKIN, "unlock_skin.roundabout.c_moon.ultimate_requiem");
    }

    public void unlockHalfWayToHeaven(ServerPlayer player) {
        if (hasGoldenDisc() || player.isCreative() || halfWayToHeavenUnlocked) return;
        halfWayToHeavenUnlocked = true;
        unlockSecretSkin(player, CMoonEntity.HALF_WAY_TO_HEAVEN_SKIN, "unlock_skin.roundabout.c_moon.half_way_to_heaven");
    }

    private void unlockSecretSkin(ServerPlayer player, byte skin, String message) {
        // Unlocking also resummons the stand so the new skin appears immediately
        playSoundIfPossible(player.level(), null, player.getX(), player.getY(), player.getZ(),
                ModSounds.UNLOCK_SKIN_EVENT, player.getSoundSource(), 2, 1);
        sendParticlesIfPossible(player.level(), ParticleTypes.END_ROD, player.getX(), player.getEyeY(),
                player.getZ(), 10, .5, .5, .5, .2);
        StandUser user = getStandUserSelf();
        user.roundabout$setStandSkin(skin);
        player.displayClientMessage(Component.translatable(message), true);
        CMoonEntity previous = moon();
        user.roundabout$summonStand(player.level(), true, false);
        CMoonEntity summoned = moon();
        if (field && summoned != null && summoned != previous) {
            if (previous != null) previous.fieldActive(false);
            summoned.fieldRadius((float) fieldRadius);
            summoned.fieldActive(true);
        }
    }

    @Override
    public void addEXP(int amount) {}

    @Override
    public List<Byte> getPosList() {
        // Ultimate Requiem reuses the shared Roundabout pose slots and adds its custom set
        if (self != null && CMoonEntity.isUltimateSkin(((StandUser) self).roundabout$getStandSkin())) {
            List<Byte> poses = new ArrayList<>(humanoidPosList());
            poses.add((byte) 35);
            return poses;
        }
        return super.getPosList();
    }

    @Override
    public Component getPosName(byte pose) {
        if (self != null && CMoonEntity.isUltimateSkin(((StandUser) self).roundabout$getStandSkin())) {
            if (pose == 2) return Component.translatable("idle.roundabout.c_moon.ultimate_pose");
            if (pose >= 3) return super.getPosName((byte) (pose - 1));
        }
        return super.getPosName(pose);
    }

    @Override
    public byte getMaxLevel() {
        return 1;
    }

    @Override
    public void setPiloting(int id) {
        // Entering pilot mode resets gravity and movement state before control begins
        if (id != 0 && remoteEntryLocked()) return;
        boolean entering = moon() != null && id == moon().getId() && id != 0;
        boolean changing = entering != isPiloting() || !entering && moon() != null && moon().isControlModeActive();
        if (changing) {
            resetRemoteAction();
            if (!entering && !isAutoMode()) blockLateRemoteCharge();
        }
        if (entering) {
            WorldHooks.flip(self, Direction.DOWN, 1);
            ((IGravityEntity) self).roundabout$applyGravityChange();
            personalGravity = Direction.DOWN;
            slowTicks = 35;
            clearSlowOnLanding = true;
            WorldHooks.protectFall(self, 35, false);
            if (surfaceTravelTicks > 0 || surfaceAnimationTicks > 0) {
                surfaceTravelTicks = 0;
                surfaceAnimationTicks = 0;
                moon().setAnimation((byte) 0);
            }
        }
        if (moon() != null && !entering) moon().pilotGravity().reset(moon());
        skill3Chord.reset();
        super.setPiloting(id);
        if (entering && moon() != null) {
            WorldHooks.flip(moon(), Direction.DOWN, 1);
            ((IGravityEntity) moon()).roundabout$applyGravityChange();
            moon().setNoGravity(false);
        }
        if (!entering) {
            pilotStrikeTicks = 0;
            if (moon() != null && moon().getAnimation() == CMoonEntity.PILOT_STRIKE) moon().setAnimation((byte) 0);
        }
    }

    public void remoteAutoTransition(boolean enabled) {
        if (enabled == isAutoMode()) return;
        resetRemoteAction();
        if (!enabled && !isPiloting()) blockLateRemoteCharge();
    }

    private void blockLateRemoteCharge() {
        remoteAttackBlockedUntil = self.level().getGameTime() + 4;
    }

    private void resetRemoteAction() {
        // Clear every queued remote action when control mode changes
        lastPilotJumpAnimationTick = Long.MIN_VALUE;
        resetAutoAttack();
        chargeStart = -1000;
        charge = 0;
        inversionHitConsumed = true;
        pilotStrikeTicks = 0;
        holdDownClick = false;
        consumeClickInput = true;
        super.setPowerNone();
        setAttackTimeDuring(-1);
        setActivePowerPhase((byte) 0);
        if (moon() != null) {
            moon().attackBand(0);
            moon().mode(CMoonEntity.MODE_IDLE);
            moon().setAnimation((byte) 0);
            moon().resetControlAnimations();
        }
    }

    private void resetAutoAttack() {
        autoCharge = -1;
        autoSpecialTarget = null;
        autoThrust = false;
        autoBarrage = false;
    }

    public float getAbilityStrength(Entity target, float mobs, float players) {
        return getReducedDamage(target) ? multiplyPowerByStandConfigPlayers(players)
                : multiplyPowerByStandConfigMobs(mobs);
    }

    @Override
    public float getPunchStrength(Entity target) {
        return getAbilityStrength(target, 4, 1.26f);
    }

    @Override
    public float getHeavyPunchStrength(Entity target) {
        return getAbilityStrength(target, 5, 1.72f);
    }

    @Override
    public float getBarrageDamagePlayer() {
        return Balance.BARRAGE_PLAYER;
    }

    @Override
    public float getBarrageDamageMob() {
        return Balance.BARRAGE_MOB;
    }

    @Override
    public float getBarrageFinisherStrength(Entity target) {
        return getReducedDamage(target) ? multiplyPowerByStandConfigPlayers(Balance.BARRAGE_FINISHER_PLAYER)
                : multiplyPowerByStandConfigMobs(Balance.BARRAGE_FINISHER_MOB);
    }

    @Override
    protected float scaleBarrageHitDamage(Entity target, float damage) {
        // Preserve the shared nonlethal barrage damage floor
        if (damage <= .005f) return damage;
        return getReducedDamage(target) ? multiplyPowerByStandConfigPlayers(damage)
                : multiplyPowerByStandConfigMobs(damage);
    }

    @Override
    public float multiplyPowerByStandConfigPlayers(float value) {
        return value * (ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonAttackMultOnPlayers * .01f);
    }

    @Override
    public float multiplyPowerByStandConfigMobs(float value) {
        return value * (ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonAttackMultOnMobs * .01f);
    }

    @Override
    public int getMaxSuperHitTime() {
        return Balance.INVERSION_CHARGE_TICKS;
    }

    @Override
    public void updateFinalAttackCharge() {
        if (attackTimeDuring < 0) return;
        if (isAutoMode() && autoCharge >= 0) {
            if (!self.level().isClientSide && self.level().getGameTime() - chargeStart >= Balance.AUTO_COUNTER_WINDUP) {
                int value = autoCharge;
                autoCharge = -1;
                tryIntPower(PowerIndex.SNEAK_ATTACK, true, value);
            }
            return;
        }
        if (self instanceof Player && self.level().getGameTime() - chargeStart >= Balance.INVERSION_HOLD_LIMIT) {
            if (!self.level().isClientSide) tryPower(PowerIndex.NONE, true);
            else if (isPacketPlayer()) {
                tryPower(PowerIndex.NONE, true);
                tryPowerPacket(PowerIndex.NONE);
            }
            return;
        }
        if (!(self instanceof Player) && !self.level().isClientSide && attackTimeDuring >= mobInversionCharge) {
            getStandUserSelf().roundabout$tryIntPower(PowerIndex.SNEAK_ATTACK, true, mobInversionCharge);
        } else if (attackTimeDuring >= getMaxSuperHitTime()) {
            setAttackTimeDuring(getMaxSuperHitTime());
        }
    }

    @Override
    public boolean canImpale() {
        if (!isAutoMode()) return super.canImpale();
        return !isDodging() && !autoSpecialBusy() && canAttackHeavy();
    }

    public boolean autoSpecialBusy() {
        return launchTick > 0 || pilotStrikeTicks > 0 || autoCharge >= 0
                || autoSpecialTarget != null && getActivePower() == PowerIndex.SNEAK_ATTACK;
    }

    private LivingEntity autoTarget() {
        if (autoSpecialTarget != null && self.level() instanceof ServerLevel level) {
            Entity target = level.getEntity(autoSpecialTarget);
            return target instanceof LivingEntity living ? living : null;
        }
        return moon() == null ? null : moon().getTarget();
    }

    private boolean validAutoTarget(LivingEntity target) {
        return moon() != null && target != null && target.isAlive() && target != self && target != moon()
                && target.level() == self.level() && !target.isAlliedTo(self) && !target.isAlliedTo(moon())
                && target.position().subtract(self.position()).horizontalDistanceSqr()
                <= getMaxPilotRange() * getMaxPilotRange()
                && Math.abs(target.getY() - self.getY()) <= getMaxPilotVerticalRange();
    }

    private boolean beginAutoAbility() {
        LivingEntity target = autoTarget();
        if (!isAutoMode() || self.level().isClientSide || !canImpale() || !validAutoTarget(target)
                || moon().distanceToSqr(target) > 9 || !moon().hasLineOfSight(target)) return false;
        autoSpecialTarget = target.getUUID();
        boolean launchReady = !onCooldown(LAUNCH_COOLDOWN);
        switch (Mechanics.autoAbility(self.getRandom().nextInt(launchReady ? 3 : 2), launchReady)) {
            case 0 -> {
                beginThrust(true);
                startSkillCooldown(LAUNCH_COOLDOWN, ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonCooldownsPilotLaunchTicks);
            }
            case 1 -> {
                autoCharge = Mechanics.autoKickCharge(self.getRandom().nextInt(3));
                tryPower(PowerIndex.SNEAK_ATTACK_CHARGE, true);
                if (getActivePower() != PowerIndex.SNEAK_ATTACK_CHARGE) {
                    autoCharge = -1;
                    autoSpecialTarget = null;
                    return false;
                }
            }
            case 2 -> {
                autoBarrage = true;
                tryPower(PowerIndex.BARRAGE_CHARGE, true);
                if (getActivePower() != PowerIndex.BARRAGE_CHARGE) {
                    autoBarrage = false;
                    autoSpecialTarget = null;
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void updateBarrageCharge() {
        if (autoBarrage && isAutoMode()) {
            if (getAttackTimeDuring() >= getBarrageWindup()) tryPower(PowerIndex.BARRAGE, true);
        } else super.updateBarrageCharge();
    }

    @Override
    public void standFinalAttack() {
        if (!self.level().isClientSide && isAutoMode() && autoSpecialTarget != null) {
            setAttackTimeMax(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonCooldownsInversionRecoveryTicks + charge);
            setAttackTime(0);
            setActivePowerPhase(getActivePowerPhaseMax());
            LivingEntity target = autoTarget();
            finalAttackImpact(validAutoTarget(target) ? target : null);
            autoSpecialTarget = null;
        } else {
            setAttackTimeMax(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonCooldownsInversionRecoveryTicks + charge);
            setAttackTime(0);
            setActivePowerPhase(getActivePowerPhaseMax());
            if (self instanceof Player && isPacketPlayer()) {
                setAttackTimeDuring(-10);
                Entity target = getTargetEntity(origin(), 5f, getPunchAngle());
                tryIntToServerPacket((byte) 4, target == null ? -1 : target.getId());
            } else if (!(self instanceof Player)) {
                if (self instanceof Mob mob && mob.getTarget() != null) rotateMobHead(mob.getTarget());
                finalAttackImpact(getTargetEntity(origin(), 5f, getPunchAngle()));
            }
        }
    }

    @Override
    public SoundEvent getSoundFromByte(byte choice) {
        return switch (choice) {
            case SoundIndex.SUMMON_SOUND -> ModSounds.C_MOON_SUMMON_EVENT;
            case GRUNT_1 -> ModSounds.C_MOON_GRUNT_1_EVENT;
            case GRUNT_2 -> ModSounds.C_MOON_GRUNT_2_EVENT;
            case GRUNT_3 -> ModSounds.C_MOON_GRUNT_3_EVENT;
            case TARGET_VOICE -> ModSounds.C_MOON_TARGET_LINE_EVENT;
            case PILOT_VOICE -> ModSounds.C_MOON_PILOT_MODE_EVENT;
            default -> super.getSoundFromByte(choice);
        };
    }

    @Override
    protected LivingEntity getSoundEmitter(byte soundNo, boolean onSelf) {
        if (!onSelf && soundNo >= GRUNT_1 && soundNo <= PILOT_VOICE) return origin();
        return super.getSoundEmitter(soundNo, onSelf);
    }

    @Override
    public SoundEvent getPunchLandSound() {
        return getPunchSound(getActivePowerPhase());
    }

    @Override
    public SoundEvent getPunchLandLastSound() {
        return ModSounds.C_MOON_HIT_3_EVENT;
    }

    @Override
    public void playBarrageNoise(int hitNumber, Entity target) {
        barrageRhythm.play(self, moon());
    }

    @Override
    public void playBarrageBlockNoise() {
        barrageRhythm.stop(self);
        super.playBarrageBlockNoise();
    }

    @Override
    public void playBarrageBlockEndNoise(float modifier, Entity target) {
        barrageRhythm.stop(self);
        super.playBarrageBlockEndNoise(modifier, target);
    }

    @Override
    public void playBarrageEndNoise(float modifier, Entity target) {
        if (self.level().isClientSide) return;
        barrageRhythm.stop(self);
        if (target instanceof LivingEntity) {
            if (barrageFinisherPlayed) return;
            barrageFinisherPlayed = true;
            abilitySound(ModSounds.C_MOON_BARRAGE_FINISHER_EVENT, (LivingEntity) target, .95f + modifier, 1f);
        } else if (target == null) {
            playSoundIfPossible(self.level(), null, origin().blockPosition(), ModSounds.C_MOON_BARRAGE_HIT_EVENT,
                    SoundSource.PLAYERS, .95f + modifier, .9f + self.getRandom().nextFloat() * .25f);
        }
    }

    @Override
    public SoundEvent getPunchMissSound() {
        return ModSounds.PUNCH_1_SOUND_EVENT;
    }

    @Override
    public float getPunchLandPitch() {
        return 1f;
    }

    @Override
    public float getPunchLandLastPitch() {
        return 1f;
    }

    @Override
    public void playTheLastHitSound() {}

    private long lastRemoteReturnSound = Long.MIN_VALUE;

    private void remoteReturnSound() {
        if (self.level().isClientSide || lastRemoteReturnSound == self.level().getGameTime()) return;
        lastRemoteReturnSound = self.level().getGameTime();
        abilitySound(ModSounds.C_MOON_RETURN_EVENT, moon() != null ? moon() : self, 1f, 1f);
    }

    @Override
    public boolean tryRetreatBeforeUnsummon() {
        boolean wasAuto = isAutoMode();
        boolean recalled = super.tryRetreatBeforeUnsummon();
        if (recalled && wasAuto && !isAutoMode() && !isPiloting()) remoteReturnSound();
        return recalled;
    }

    @Override
    public boolean playSoundIfPossible(Level level, Player except, net.minecraft.core.BlockPos position,
            SoundEvent sound, SoundSource source, float volume, float pitch) {
        if (sound == ModSounds.DODGE_EVENT && dispatchingPilotDash) return false;
        if (sound == ModSounds.WHITESNAKE_CONTROL_MODE_ENTER_EVENT) {
            playSoundsIfNearby(PILOT_VOICE, 16, false, true);
            return true;
        }
        if (sound == ModSounds.WHITESNAKE_CONTROL_MODE_EXIT_EVENT) {
            if (isAutoMode()) return false;
            remoteReturnSound();
            return true;
        }
        return super.playSoundIfPossible(level, except, position, sound, source, volume, pitch);
    }

    private SoundEvent randomPilotDash() {
        return (self.getRandom().nextBoolean() ? ModSounds.C_MOON_DASH_1_EVENT : ModSounds.C_MOON_DASH_2_EVENT);
    }

    private void playPilotDashSound(CMoonEntity stand) {
        if (self.level().isClientSide || stand == null || PowerTypes.isErasingTime(self)) return;
        var sound = randomPilotDash();
        ServerPlayer owner = self instanceof ServerPlayer player ? player : null;
        if (owner != null) Network.pilotDash(owner, stand, sound == ModSounds.C_MOON_DASH_2_EVENT);
        super.playSoundIfPossible(self.level(), owner, stand.blockPosition(), sound, SoundSource.PLAYERS, 1.5f, 1f);
    }

    private void abilitySound(SoundEvent sound, LivingEntity emitter) {
        abilitySound(sound, emitter, .95f, 1f);
    }

    private void abilitySound(SoundEvent sound, LivingEntity emitter, float volume, float pitch) {
        if (self.level().isClientSide) return;
        playSoundIfPossible(self.level(), null, emitter.blockPosition(), sound, SoundSource.PLAYERS, volume, pitch);
    }

    private CMoonEntity moon() {
        return getStandEntity(self) instanceof CMoonEntity c ? c : null;
    }

    private LivingEntity origin() {
        CMoonEntity stand = moon();
        return (isPiloting() || isAutoMode()) && stand != null ? stand : self;
    }

    @Override
    public boolean onCooldown(byte power) {
        return !getCreative() && super.onCooldown(power);
    }

    @Override
    public void setCooldown(byte power, int ticks) {
        if (power == PowerIndex.GLOBAL_DASH && ticks > 1) {
            LivingEntity source = isPiloting() && moon() != null ? moon() : self;
            var settings = ClientNetworking.getAppropriateConfig().cMoonSettings;
            ticks = source != null && source.onGround() ? settings.cMoonCooldownsDashTicks
                    : settings.cMoonCooldownsJumpDashTicks;
        }
        super.setCooldown(power, getCreative() ? -1 : ticks);
    }

    @Override
    public void setCooldownMax(byte power, int ticks, int maximum) {
        super.setCooldownMax(power, getCreative() ? -1 : ticks, getCreative() ? -1 : maximum);
    }

    @Override
    public boolean isServerControlledCooldown(byte slot) {
        return switch (slot) {
            case FIELD_COOLDOWN, LAUNCH_COOLDOWN, SURFACE_COOLDOWN, TRAP_COOLDOWN, GRAVITY_COOLDOWN,
                    LEAP_COOLDOWN, VEHICLE_COOLDOWN, DODGE_COOLDOWN -> true;
            default -> super.isServerControlledCooldown(slot);
        };
    }

    private void startSkillCooldown(byte slot, int ticks) {
        // Roundabout counts zero as the final tick of a cooldown
        int cooldown = Math.max(-1, ticks - 1);
        setCooldownMax(slot, cooldown, cooldown);
    }

    public boolean isDodging() {
        return self.level().isClientSide ? moon() != null && moon().mode() == CMoonEntity.MODE_DODGE : dodge;
    }

    public Vec3 blockLaunchLook() {
        return origin().getLookAngle();
    }

    public boolean fieldActive() {
        return self.level().isClientSide ? moon() != null && moon().fieldActive() : field;
    }

    public boolean fieldCharging() {
        return self.level().isClientSide ? moon() != null && moon().fieldCharge() > 0 : fieldChargeTicks > 0;
    }

    public void shutdown() {
        cleanup();
    }

    public void onItemUse() {
        if (field || vehicleFlightActive || fieldCharging()) stopField(Balance.FIELD_REUSE);
    }

    private void stopField(int recovery) {
        fieldArrows.clear(self);
        boolean wasField = field;
        var settings = ClientNetworking.getAppropriateConfig().cMoonSettings;
        int actualCooldown = field
                ? Math.max(settings.cMoonGravityFieldMinCooldownTicks, FieldRules.cooldown(fieldElapsed, fieldCooldownFactor))
                : fieldChargeTicks > 0 ? settings.cMoonGravityFieldInterruptedCooldownTicks : 0;
        boolean wasFlyingVehicle = vehicleFlightActive;
        field = false;
        vehicleFlightActive = false;
        fieldChargeTicks = 0;
        for (LivingEntity target : fieldTargets) FieldGravity.release(target, self.getUUID());
        fieldTargets.clear();
        for (Entity object : fieldObjects) FieldObjectGravity.release(object, self.getUUID());
        fieldObjects.clear();
        fieldProjectiles.clear();
        fieldDirections.clear();
        fieldMarked.clear();
        fieldOwnerPosition = null;
        fieldIdleTicks = 0;
        restoreVehicle();
        if (moon() != null) {
            moon().fieldActive(false);
            moon().fieldCharge(0);
        }
        if (actualCooldown > 0) startSkillCooldown(FIELD_COOLDOWN, Math.max(actualCooldown, getCooldown(FIELD_COOLDOWN).time + 1));
        if (wasFlyingVehicle && recovery > 0) {
            startSkillCooldown(VEHICLE_COOLDOWN, Math.max(recovery, getCooldown(VEHICLE_COOLDOWN).time + 1));
        }
        if (wasField) FieldGravity.protectLanding(self);
    }

    private boolean canStartField() {
        return !onCooldown(FIELD_COOLDOWN) && (getCreative() || energy > 0) && moon() != null && ((StandUser) self).roundabout$getActive() && !self.isUsingItem()
                && !isBarraging() && !surfaceStrikeBusy() && !vehicleFlightActive && !WorldHooks.hasJumpinJackFlashGravity(self);
    }

    private boolean toggleField(boolean vehicle) {
        if (vehicle) {
            if (vehicleFlightActive) {
                stopField(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonVehicleFlightCooldown);
                return true;
            }
            if (onCooldown(VEHICLE_COOLDOWN) || !getCreative() && energy <= Balance.FIELD_MIN_START
                    || moon() == null || field || fieldCharging()) return false;
            vehicleFlightActive = true;
            fieldOwnerPosition = self.position();
            fieldIdleTicks = 0;
            return true;
        }
        if (field) {
            stopField(0);
            return true;
        }
        if (fieldCharging()) {
            cancelFieldPreparation();
            return true;
        }
        if (!canStartField()) return false;
        fieldChargeTotal = FieldPreparation.maximum();
        fieldChargeRate = FieldPreparation.rate();
        fieldChargeValue = FieldPreparation.INITIAL;
        fieldChargeTicks = FieldPreparation.duration(fieldChargeTotal, fieldChargeRate);
        moon().fieldChargeMaximum(fieldChargeTotal);
        fieldDuration = ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldDurationTicks;
        fieldCooldownFactor = ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldCooldownMultiplier;
        fieldRadius = ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldRadius;
        fieldElapsed = 0;
        super.tryPower(PowerIndex.NONE, true);
        moon().cancelMovementAnimation();
        if (getCreative()) {
            activateField();
            abilitySound(ModSounds.C_MOON_CHANGE_GRAVITY_EVENT, self);
        } else {
            moon().startFieldPreparation();
            moon().fieldCharge(fieldChargeValue);
        }
        return true;
    }

    private void activateField() {
        // Field activation starts the persistent gravity state and arrow check
        fieldChargeTicks = 0;
        field = true;
        fieldElapsed = 0;
        fieldMarked.clear();
        moon().fieldRadius((float) fieldRadius);
        moon().fieldActive(true);
        moon().fieldCharge(0);
        if (self instanceof ServerPlayer player && !player.isCreative()
                && getStandUserSelf().roundabout$getStandDisc().is(ModItems.STAND_DISC_C_MOON)
                && !((IPlayerEntity) player).roundabout$getUnlockedBonusSkin()) {
            fieldArrows.start(player, fieldRadius);
        }
    }

    private void cancelFieldPreparation() {
        // A cancelled charge releases its burst and opens the short parry window
        fieldChargeTicks = 0;
        if (moon() != null) moon().fieldCharge(0);
        startSkillCooldown(FIELD_COOLDOWN, ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldBurstCooldownTicks);
        Vec3 center = self.position();
        for (LivingEntity target : self.level().getEntitiesOfClass(LivingEntity.class, self.getBoundingBox().inflate(4),
                e -> e != self && !(e instanceof StandEntity) && e.isAlive() && !e.isSpectator()
                        && !e.isInvulnerable() && !e.isAlliedTo(self) && e.distanceToSqr(self) <= 16)) {
            if (self instanceof Player owner && target instanceof Player player && !owner.canHarmPlayer(player)) continue;
            Vec3 toward = center.subtract(target.position());
            if (toward.horizontalDistanceSqr() < .0001) toward = self.getLookAngle().scale(-1);
            double strength = 1.1 * (1 - target.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
            MainUtil.takeKnockbackWithY(target, strength, toward.x, -.25, toward.z);
        }
        // Count the burst tick as part of the parry window
        reflectionUntil = self.level().getGameTime() + 2;
        reflectedProjectiles.clear();
        reflectProjectiles(true);
        Network.visual(self, VisualCue.REPULSION, 20, VisualCue.FIELD_BURST_STRENGTH, Vec3.ZERO);
    }

    private void reflectProjectiles(boolean burst) {
        // Each projectile is reflected once per field cycle
        Vec3 center = self.getBoundingBox().getCenter();
        for (Projectile projectile : self.level().getEntitiesOfClass(Projectile.class,
                self.getBoundingBox().inflate(8), Entity::isAlive)) {
            if (reflectedProjectiles.contains(projectile.getUUID())) continue;
            Vec3 position = projectile.position();
            Vec3 incoming = RotationUtil.vecPlayerToWorld(projectile.getDeltaMovement(),
                    GravityAPI.getGravityDirection(projectile));
            Vec3 toward = center.subtract(position);
            boolean inRange = toward.lengthSqr() <= 2.25;
            if (!(burst && inRange)) {
                double approach = incoming.dot(toward);
                if (approach <= 0 || incoming.lengthSqr() < 1.0E-6) continue;
                if (!inRange) {
                    double fraction = Math.min(1, approach / incoming.lengthSqr());
                    Vec3 closest = position.add(incoming.scale(fraction));
                    if (closest.distanceToSqr(center) > 2.25 || self.level().clip(new ClipContext(position,
                            closest, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE,
                            projectile)).getType() != HitResult.Type.MISS) continue;
                }
            }
            if (incoming.lengthSqr() < 1.0E-6) {
                Entity owner = projectile.getOwner();
                incoming = owner == null ? toward : position.subtract(owner.position());
            }
            if (incoming.lengthSqr() < 1.0E-6) incoming = self.getLookAngle().scale(-1);
            reflectedProjectiles.add(projectile.getUUID());
            Vec3 reflected = incoming.normalize().scale(-1);
            GravityAPI.setWorldVelocity(projectile, reflected.scale(1.1));
            if (projectile instanceof AbstractHurtingProjectile fireball) {
                double acceleration = new Vec3(fireball.xPower, fireball.yPower, fireball.zPower).length();
                Vec3 power = projectile.getDeltaMovement().normalize().scale(acceleration);
                fireball.xPower = power.x;
                fireball.yPower = power.y;
                fireball.zPower = power.z;
            }
            projectile.hurtMarked = true;
        }
    }

    public boolean markFieldTarget(LivingEntity target) {
        // Neutral mobs become marked targets only while inside the active field
        if (!field || !neutralFieldTarget(target) || target.level() != self.level()
                || target.distanceToSqr(self) > fieldRadius * fieldRadius) return false;
        return fieldMarked.add(target.getUUID());
    }

    private static boolean neutralFieldTarget(LivingEntity target) {
        return target instanceof Animal || target instanceof WaterAnimal || target instanceof AmbientCreature
                || target instanceof AbstractVillager;
    }

    private static boolean mountedWithHostileMob(Entity entity) {
        Set<Entity> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        Deque<Entity> pending = new ArrayDeque<>();
        pending.add(entity);
        while (!pending.isEmpty()) {
            Entity current = pending.removeFirst();
            if (!visited.add(current)) continue;
            if (current instanceof Mob mob && !neutralFieldTarget(mob)) return true;
            if (current.getVehicle() != null) pending.addLast(current.getVehicle());
            pending.addAll(current.getPassengers());
        }
        return false;
    }

    public void onIncomingAttack() {
        if (fieldCharging()) stopField(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldInterruptedCooldownTicks);
        dropFromWall();
    }

    private void tickLeapSound() {
        if (leapEmitter == null) return;
        leapAge++;
        if (!leapEmitter.onGround()) leapAirborne = true;
        if (!leapEmitter.isAlive() || leapEmitter.isRemoved() || leapEmitter.level() != self.level()
                || leapEmitter.isInWaterOrBubble() || leapEmitter.isInLava()
                || leapEmitter.onGround() && (leapAirborne || leapAge > 3) || leapAge > 118) {
                    leapEmitter = null;
                    if (moon() != null) {
                        moon().leapSound(0, false);
                        if (moon().getAnimation() == StandEntity.LEAP) moon().setAnimation((byte) 0);
                    }
                }
    }

    private void restoreVehicle() {
        if (floatedVehicle != null) {
            floatedVehicle.setNoGravity(vehicleHadNoGravity);
            Services.PLATFORM.entityData(floatedVehicle).remove("cmoon_float_restore");
            floatedVehicle = null;
        }
    }

    @Override
    public boolean canUseMiningStand() {
        return !isRetreating() && super.canUseMiningStand();
    }

    private boolean isRetreating() {
        CMoonEntity stand = moon();
        return stand != null && stand.isRetreatActive();
    }

    private boolean basicPower(int move) {
        return move == PowerIndex.MOVEMENT || move == PowerIndex.VAULT || move == PowerIndex.MINING
                || move == PowerIndex.NONE || move == PowerIndex.ATTACK || move == PowerIndex.GUARD
                || move == PowerIndex.BARRAGE_CHARGE || move == PowerIndex.BARRAGE || move == PowerIndex.BARRAGE_CLASH
                || move == PowerIndex.CLASH_CANCEL || move == PowerIndex.SNEAK_ATTACK_CHARGE
                || move == PowerIndex.SNEAK_ATTACK;
    }

    @Override
    public boolean tryPower(int move, boolean forced) {
        // Server-side gates keep cutscenes, pilot actions and field charge exclusive
        if (move != PowerIndex.NONE && heavenInputLocked()) return false;
        if (move == PowerIndex.MINING && isRetreating()) return false;
        if (move == TIME_FOR_HEAVEN) {
            return self instanceof ServerPlayer player && HeavenAscent.availableOnFoot(player, this)
                    && tryHeavenAscent(player);
        }
        switch (move) {
            case SURFACE, TRAP, LAUNCH, DODGE, GRAVITY_FLIP, LEAP -> {
                return serverAction(move);
            }
        }
        if (isBarraging() && move != PowerIndex.NONE && move != PowerIndex.MOVEMENT
                && move != PowerIndex.BARRAGE_CLASH
                && !(move == PowerIndex.BARRAGE && isBarrageCharging())) {
            return false;
        }
        if (flightActive()) return false;
        if (move == PowerIndex.POWER_1_SNEAK && isAutoMode() && !self.level().isClientSide)
            return beginAutoAbility();
        if (!basicPower(move)) return false;
        if (move == PowerIndex.SNEAK_ATTACK_CHARGE
                && self.level().getGameTime() < remoteAttackBlockedUntil) return false;
        if (fieldCharging() && move != PowerIndex.NONE) return false;
        if (pilotStrikeTicks > 0 && move != PowerIndex.NONE) return false;
        if ((move == PowerIndex.ATTACK || move == PowerIndex.SNEAK_ATTACK_CHARGE) && surfaceStrikeBusy())
            finishSurfaceAnimation();
        if (move != PowerIndex.NONE && move != PowerIndex.GUARD
                && (isDodging() || launchTick > 0 || surfaceTravelTicks > 0)) return false;
        forwardRush.stopAdvancing();
        boolean accepted = super.tryPower(move, forced);
        if (getActivePower() == move && move != PowerIndex.NONE) surfaceAnimationTicks = 0;
        return accepted;
    }

    private boolean surfaceStrikeBusy() {
        // Surface inversion stays busy through approach, impact and return frames
        return surfaceTravelTicks > 0 || surfaceAnimationTicks > 0
                || moon() != null && moon().getAnimation() == CMoonEntity.SURFACE_TAP;
    }

    @Override
    public boolean setPowerGuard() {
        if (surfaceStrikeBusy()) {
            finishSurfaceAnimation();
        }
        return super.setPowerGuard();
    }

    public boolean remoteEntryLocked() {
        // Pilot entry is blocked while another movement or attack sequence owns the stand
        return isBarraging() || fieldCharging() || flightActive() || surfaceStrikeBusy();
    }

    private InvertedBlock aimedPanel(LivingEntity source, float reach) {
        Vec3 start = source.getEyePosition(), delta = source.getLookAngle().scale(reach);
        Vec3 end = self.level().clip(new ClipContext(start, start.add(delta), ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, source)).getLocation();
        var hit = ProjectileUtil.getEntityHitResult(self.level(), source, start, end,
                source.getBoundingBox().expandTowards(delta).inflate(.3),
                e -> e instanceof InvertedBlock && e.isAlive());
        return hit == null ? null : (InvertedBlock) hit.getEntity();
    }

    private Entity panelOrTarget(LivingEntity source, float reach, Entity target) {
        InvertedBlock panel = aimedPanel(source, reach);
        return panel != null && (target == null || source.distanceToSqr(panel) < source.distanceToSqr(target)) ? panel
                : target;
    }

    @Override
    public Entity getTargetEntity(LivingEntity source, float reach, float angle) {
        return panelOrTarget(source, reach < 0 ? getReach() : reach, super.getTargetEntity(source, reach, angle));
    }

    @Override
    public Entity getTargetEntityGenerous(LivingEntity source, float reach, float angle) {
        return panelOrTarget(source, reach, super.getTargetEntityGenerous(source, reach, angle));
    }

    private void resetSurfaceCombo() {
        if (getActivePower() != PowerIndex.NONE && getActivePower() != PowerIndex.GUARD
                && getActivePower() != PowerIndex.ATTACK) return;
        if (getActivePower() == PowerIndex.ATTACK) setActivePower(PowerIndex.NONE);
        setAttackTime(-1);
        setAttackTimeMax(0);
        setAttackTimeDuring(-1);
        setActivePowerPhase((byte) 0);
    }

    @Override
    public boolean setPowerOther(int move, int previous) {
        if (move == PowerIndex.VAULT) return super.setPowerOther(move, previous);
        if (move == PowerIndex.SNEAK_ATTACK_CHARGE) return setPowerFinalAttack();
        if (move == PowerIndex.SNEAK_ATTACK) return setPowerSuperHit();
        return basicPower(move) && super.setPowerOther(move, previous);
    }

    @Override
    public boolean setPowerFinalAttack() {
        chargeStart = self.level().getGameTime();
        if (!self.level().isClientSide) {
            inversionHitConsumed = false;
            mobInversionCharge = self instanceof Mob ? Mechanics.autoKickCharge(self.getRandom().nextInt(3))
                    : getMaxSuperHitTime();
        }
        return super.setPowerFinalAttack();
    }

    @Override
    public boolean tryIntPower(int move, boolean forced, int value) {
        if (heavenInputLocked() || flightActive() || (fieldCharging() && move != ENTER_CONTROL_MODE)) {
            return false;
        }
        if (move == PowerIndex.MOVEMENT || move == CONTROL_DASH) {
            return tryDash(move, forced, value);
        }
        if (isBarraging()) {
            return false;
        }
        if (move == PowerIndex.SNEAK_ATTACK) {
            if (!self.level().isClientSide) {
                if (chargeStart < 0 || getActivePower() != PowerIndex.SNEAK_ATTACK_CHARGE) return false;
                value = Mechanics.validatedCharge(
                        value, self.level().getGameTime() - chargeStart, getMaxSuperHitTime());
            }
            charge = value;
            if (moon() != null) moon().attackBand(Mechanics.band(value, getMaxSuperHitTime()));
        } else if (launchTick > 0 || !canUseRemoteCommand(move, value)) {
            return false;
        }
        boolean wasAuto = isAutoMode();
        boolean accepted = super.tryIntPower(move, forced, value);
        if (accepted) {
            if (!wasAuto && isAutoMode()) {
                playSoundsIfNearby(PILOT_VOICE, 16, false, true);
            } else if (wasAuto && !isAutoMode()) {
                if (!isPiloting()) {
                    remoteReturnSound();
                }
                if (getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE || getActivePower() == PowerIndex.SNEAK_ATTACK) {
                    resetRemoteAction();
                }
            }
        }
        return accepted;
    }

    private boolean canUseRemoteCommand(int move, int value) {
        return switch (move) {
            case AUTO_MODE -> value == 0 || !remoteEntryLocked();
            case AUTO_MODE_ATTACK, AUTO_MODE_FOLLOW, AUTO_MODE_ATTACK_TOGGLE -> true;
            case ENTER_CONTROL_MODE -> isPiloting() || !remoteEntryLocked();
            case CONTROL_MODE_FROM_AUTO -> !remoteEntryLocked();
            default -> false;
        };
    }

    private boolean tryDash(int move, boolean forced, int value) {
        int direction = value > 500 ? value - 1000 : value;
        if (direction < -3 || direction > 4 || value < -3 || value > 1004 || isDodging()
                || launchTick > 0 || surfaceTravelTicks > 0) {
            return false;
        }
        boolean pilotDash = move == CONTROL_DASH;
        if (pilotDash != isPiloting()) {
            return false;
        }
        if (!pilotDash && (fieldCharging() || gravity() != Direction.DOWN || onCooldown(PowerIndex.GLOBAL_DASH))) {
            return false;
        }
        CMoonEntity stand = moon();
        boolean grounded = stand != null && stand.onGround();
        boolean useGroundContact = pilotDash && !self.level().isClientSide && stand != null && !grounded
                && (PilotGravity.dashSupported(stand) || hadRecentPilotGroundContact(stand, self.level().getGameTime()));
        boolean accepted;
        try {
            if (useGroundContact) {
                stand.setOnGround(true);
            }
            dispatchingPilotDash = pilotDash;
            accepted = super.tryIntPower(move, forced, value);
        } finally {
            dispatchingPilotDash = false;
            if (useGroundContact) {
                stand.setOnGround(grounded);
            }
        }
        if (accepted && pilotDash) {
            cancelBarrageForMovement();
            if (!self.level().isClientSide) {
                pilotDashParticles(stand, direction);
                playPilotDashSound(stand);
            }
        }
        int animation = DashRules.animation(move, direction, isPiloting(), accepted);
        if (animation != 0 && moon() != null) {
            moon().startMovementAnimation((byte) animation);
        }
        return accepted;
    }

    private void pilotDashParticles(CMoonEntity stand, int direction) {
        int offset = switch (direction) {
            case 1 -> -90;
            case 2 -> -45;
            case -1 -> -135;
            case 3 -> 90;
            case 4 -> 45;
            case -2 -> 135;
            case -3 -> 180;
            default -> 0;
        };
        for (int spread : new int[] {0, -20, 20}) {
            double radians = Math.toRadians((int) stand.getYRot() + offset + spread);
            Vec3 position = RotationUtil.vecPlayerToWorld(new Vec3(0, .1, 0), GravityAPI.getGravityDirection(stand));
            Vec3 velocity = RotationUtil.vecPlayerToWorld(new Vec3(Math.sin(radians) * .3,
                    Math.sin(Math.toRadians(20)) * (spread == 0 ? .2 : .1), -Math.cos(radians) * .3),
                    GravityAPI.getGravityDirection(stand));
            sendParticlesIfPossible(self.level(), ParticleTypes.CLOUD, stand.getX() + position.x,
                    stand.getY() + position.y, stand.getZ() + position.z, 0, velocity.x, velocity.y, velocity.z, .8);
        }
    }

    @Override
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos pos) {
        return !isBarraging() && move == AUTO_MODE_MOVE && super.tryBlockPosPower(move, forced, pos);
    }

    @Override
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos pos, BlockHitResult hit) {
        return !isBarraging() && move == CONTROL_INTERACT && super.tryBlockPosPower(move, forced, pos, hit);
    }

    @Override
    public boolean StandDamageEntityAttack(Entity target, float power, float knockback, Entity attacker) {
        return target != markingPunch && super.StandDamageEntityAttack(target, power, knockback, attacker);
    }

    @Override
    public void punchImpact(Entity target) {
        if (heavenInputLocked() || flightActive()) return;
        if (target instanceof InvertedBlock block) {
            setAttackTimeDuring(-10);
            if (!self.level().isClientSide && block.isAlive() && origin().distanceToSqr(block) <= 16
                    && origin().hasLineOfSight(block)) DamageHandler.StandDamageEntity(block, 0, self);
            return;
        }
        if (!self.level().isClientSide && target instanceof LivingEntity living && canHit(living, 3.75)
                && markFieldTarget(living)) markingPunch = living;
        try {
            super.punchImpact(target);
        } finally {
            markingPunch = null;
        }
        if (!self.level().isClientSide && target instanceof LivingEntity living && canHit(living, 3.75)) {
            Network.visual(living, VisualCue.INVERSION, 10, 0, Vec3.ZERO);
        }
    }

    @Override
    public void standBarrageHit() {
        CMoonEntity stand = moon();
        if (isForwardBarrageActive(stand)) {
            barrageHitFrom(stand, CMoonForwardBarrage.HIT_REACH, 50);
        } else {
            super.standBarrageHit();
        }
    }

    @Override
    public float getRushDistance() {
        return isForwardBarrageActive(moon()) ? CMoonForwardBarrage.RUSH_REACH : super.getRushDistance();
    }

    @Override
    public void barrageImpact(Entity target, int hitNumber) {
        if (heavenInputLocked() || flightActive()) return;
        if (!(target instanceof InvertedBlock block)) {
            if (target != null && forwardRush.stopAdvancing()) {
                CMoonEntity stand = moon();
                if (stand != null) {
                    stand.setXRot(getLookAtEntityPitch(stand, target));
                    stand.setYRot(getLookAtEntityYaw(stand, target));
                }
            }
            super.barrageImpact(target, hitNumber);
            return;
        }
        if (!isBarrageAttacking() || !bonusBarrageConditions()) return;
        CMoonEntity stand = moon();
        LivingEntity source = isForwardBarrageActive(stand) ? stand : origin();
        if (!self.level().isClientSide && hitNumber > 0 && hitNumber <= getBarrageLength() && block.isAlive()
                && source.distanceToSqr(block) <= 16
                && source.hasLineOfSight(block)) DamageHandler.StandDamageEntity(block, 0, self);
        if (hitNumber == getBarrageLength()) {
            animateStand((byte) 13);
            setAttackTimeDuring(-10);
        }
    }

    @Override
    public void animateFinalAttackHit() {
        animateStand(StandEntity.FINAL_ATTACK);
    }

    @Override
    public void finalAttackImpact(Entity target) {
        if (self.level().isClientSide || inversionHitConsumed || getActivePower() != PowerIndex.SNEAK_ATTACK) return;
        inversionHitConsumed = true;
        setAttackTimeDuring(-20);
        if (!(target instanceof LivingEntity living) || !canHit(living, 5.5)) {
            abilitySound(ModSounds.PUNCH_2_SOUND_EVENT, origin(), 1.05f, 1f);
            return;
        }
        int band = Mechanics.band(charge, getMaxSuperHitTime());
        StandUser defender = (StandUser) living;
        boolean guarded = band == 2
                && living.isDamageSourceBlocked(ModDamageTypes.of(self.level(), ModDamageTypes.STAND, self));
        boolean standGuard = guarded && defender.roundabout$isGuardingEffectively();
        boolean landed = StandDamageEntityAttack(living, getAbilityStrength(living,
                Balance.inversionInitialDamage(band), Balance.reducedInitialDamage(band)), 0, self);
        if (band == 0) abilitySound(ModSounds.KILLER_QUEEN_PUNCH_EVENT, living, 1.05f, 1.2f);
        else abilitySound(ModSounds.C_MOON_HEAVY_HIT_EVENT, living);

        Network.visual(living, VisualCue.INVERSION, band == 2 && !guarded ? 58 : 14, band, Vec3.ZERO);
        if (band == 0) {
            if (landed) living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 0, false, false));
            if (landed) HeldItemLock.disable(living, 100 + self.getRandom().nextInt(101));
        } else if (band == 1) {
            if (landed) delayed.add(new Delayed(living.getUUID(), 10, 1));
        } else {
            if (guarded) {
                if (living.getUseItem().getUseAnimation() == UseAnim.BLOCK) knockShield2(living, 100);
                if (standGuard && !defender.roundabout$getGuardBroken()) {
                    defender.roundabout$setGuardPoints(0);
                    defender.roundabout$breakGuard();
                }
            } else if (landed) {
                delayed.add(new Delayed(living.getUUID(), 10, 2));
                delayed.add(new Delayed(living.getUUID(), living instanceof Player ? 50 : 15, 3));
            }
        }
    }

    private boolean canHit(LivingEntity target, double range) {
        return target.isAlive() && target != self && target != moon() && target.level() == self.level()
                && origin().distanceToSqr(target) <= range * range && origin().hasLineOfSight(target);
    }

    @Override
    public void pilotStandControls(KeyboardPilotInput input, LivingEntity entity) {
        if (self.level().isClientSide && isPiloting() && entity instanceof CMoonEntity) {
            var mc = Minecraft.getInstance();
            var user = (StandUser) self;
            if (!input.dashKeyDown || mc.screen == null && self.isAlive() && !user.roundabout$isSealed()
                    && !user.roundabout$isDazed() && !self.hasEffect(ModEffects.IMPRINTING))
                preButtonInput3(input.dashKeyDown, mc.options);
        }
        super.pilotStandControls(input, entity);
    }

    @Override
    public void tryToDashClient() {
        if (isPiloting() && moon() != null && PilotGravity.airborne(moon())) {
            requestGravityFlipClient();
            return;
        }
        if (isBarraging() && (!self.onGround() || gravity() != Direction.DOWN)) {
            return;
        }
        super.tryToDashClient();
    }

    private void requestGravityFlipClient() {
        if (self.level().isClientSide && !heavenInputLocked() && !isBarraging()
                && !self.isPassenger() && !origin().isPassenger()) {
            tryPowerPacket(GRAVITY_FLIP);
        }
    }

    private void cancelBarrageForMovement() {
        if (isBarraging()) {
            getStandUserSelf().roundabout$tryPower(PowerIndex.NONE, true);
            barrageRhythm.stop(self);
        }
    }

    public void releaseSkill3() {
        skill3Chord.reset();
    }

    @Override
    public void preButtonInput3(boolean pressed, Options options) {
        if (!pressed) skill3Chord.reset();
        super.preButtonInput3(pressed, options);
    }

    @Override
    public void buttonInput3(boolean pressed, Options options) {
        boolean locked = remoteLeapLocked(options);
        boolean sneak = locked || isHoldingSneak();
        if (!skill3Chord.update(pressed, sneak, self.tickCount)) return;
        if (locked) return;
        if (sneak && !isBarraging() && self instanceof Player player && HeavenAscent.availableOnFoot(player, this)) {
            if (!heavenInputLocked()) tryPowerPacket(TIME_FOR_HEAVEN);
            return;
        }
        if (sneak && !isPiloting() && !isAutoMode() && !leapSupported()) return;
        cancelPlayerPose();
        powerActivate(sneak ? (isGuarding() ? PowerContext.SKILL_3_CROUCH_GUARD : PowerContext.SKILL_3_CROUCH)
                : (isGuarding() ? PowerContext.SKILL_3_GUARD : PowerContext.SKILL_3_NORMAL));
    }

    @Override
    public void powerActivate(PowerContext c) {
        if (heavenInputLocked()) return;
        if (isBarraging()) {
            switch (c) {
                case SKILL_1_NORMAL, SKILL_1_GUARD -> {
                    if (!isPiloting() && !isAutoMode() && getAttackTimeDuring() >= 0 && !isForwardBarrageActive(moon())) {
                        C2SPacketUtil.trySingleBytePacket(PacketDataIndex.SINGLE_BYTE_FORWARD_BARRAGE);
                    }
                    return;
                }
                case SKILL_3_NORMAL, SKILL_3_GUARD, SKILL_3_CROUCH, SKILL_3_CROUCH_GUARD -> {}
                default -> {
                    return;
                }
            }
        }

        if (remoteEntryLocked() && !isPiloting() && !isAutoMode() && (c == PowerContext.SKILL_4_NORMAL
                || c == PowerContext.SKILL_4_CROUCH || c == PowerContext.SKILL_4_GUARD
                || c == PowerContext.SKILL_4_CROUCH_GUARD)) return;
        if (isAutoMode()) {
            if (c == PowerContext.SKILL_3_CROUCH || c == PowerContext.SKILL_3_CROUCH_GUARD) return;
            super.powerActivate(c);
            return;
        }
        switch (c) {
            case SKILL_1_NORMAL, SKILL_1_GUARD -> Network.send(Network.Action.FIELD);
            case SKILL_1_CROUCH, SKILL_1_CROUCH_GUARD -> tryPowerPacket(LAUNCH);
            case SKILL_2_NORMAL -> {
                if (!isPiloting() && VehicleFlight.supports(self.getVehicle())) {
                    Network.send(Network.Action.VEHICLE_FLIGHT);
                } else {
                    tryPowerPacket(SURFACE);
                }
            }
            case SKILL_2_CROUCH -> tryPowerPacket(TRAP);
            case SKILL_2_GUARD, SKILL_2_CROUCH_GUARD -> tryPowerPacket(DODGE);
            case SKILL_3_NORMAL, SKILL_3_GUARD -> dashOrFlipGravity();
            case SKILL_3_CROUCH, SKILL_3_CROUCH_GUARD -> {
                if (!isPiloting() && !isAutoMode() && leapSupported()
                        && !onCooldown(LEAP_COOLDOWN)) {
                    cancelBarrageForMovement();
                    tryPowerPacket(LEAP);
                }
            }
            case SKILL_4_NORMAL, SKILL_4_CROUCH, SKILL_4_GUARD, SKILL_4_CROUCH_GUARD -> {
                if (!remoteEntryLocked() || isPiloting()) super.powerActivate(
                        c == PowerContext.SKILL_4_CROUCH || c == PowerContext.SKILL_4_CROUCH_GUARD
                        ? PowerContext.SKILL_4_CROUCH : PowerContext.SKILL_4_NORMAL);
            }
        }
    }

    private void dashOrFlipGravity() {
        if (isPiloting() && moon() != null && PilotGravity.airborne(moon())) tryToDashClient();
        else if (isPiloting()) {
            var stand = moon();
            boolean grounded = stand != null && stand.onGround();
            try {
                if (stand != null && PilotGravity.dashSupported(stand)) stand.setOnGround(true);
                super.powerActivate(PowerContext.SKILL_3_NORMAL);
            } finally {
                if (stand != null) stand.setOnGround(grounded);
            }
        } else if (self.onGround() && gravity() == Direction.DOWN) tryToDashClient();
        else requestGravityFlipClient();
    }

    private void requestPilotJumpAnimation() {
        var stand = moon();
        long now = self.level().getGameTime();
        if (!isPiloting() || stand == null || !stand.isControlModeActive() || stand.isInWater() || stand.isInLava()
                || fieldCharging() || isDodging() || ((StandUser) self).roundabout$getDazeTime() > 0
                || ((StandUser) self).roundabout$isSealed()
                || lastPilotJumpAnimationTick != Long.MIN_VALUE && now - lastPilotJumpAnimationTick < PILOT_JUMP_ANIMATION_COOLDOWN_TICKS) return;
        boolean grounded = stand.onGround() || hadRecentPilotGroundContact(stand, now);
        if (grounded && stand.getAnimation() == 0
                && stand.startMovementAnimation(CMoonEntity.PILOT_JUMP)) lastPilotJumpAnimationTick = now;
    }

    private boolean hadRecentPilotGroundContact(CMoonEntity stand, long gameTime) {
        return stand.getId() == lastGroundedStandId && gameTime >= lastPilotGroundTick && gameTime - lastPilotGroundTick <= PILOT_GROUND_GRACE_TICKS;
    }

    @Override
    public void requestForwardBarrage() {
        if (!canUseServerAction() || !isBarraging() || getAttackTimeDuring() < 0
                || isPiloting() || isAutoMode() || forwardRush.active()
                || fieldCharging() || getStandUserSelf().roundabout$isDazed()
                || getStandUserSelf().roundabout$isSealed() || dodge || launchTick > 0 || pilotStrikeTicks > 0) {
            return;
        }
        CMoonEntity stand = moon();
        if (stand == null) return;
        if (isBarrageCharging()) {
            // Start moving when the first barrage hit is ready
            forwardRush.queue();
        } else {
            forwardRush.start(self, stand);
        }
    }

    private boolean isForwardBarrageActive(CMoonEntity stand) {
        if (stand == null || isPiloting() || isAutoMode()) return false;
        return self.level().isClientSide
                ? isBarrageAttacking() && stand.getOffsetType() == OffsetIndex.LOOSE
                : forwardRush.active();
    }

    public void handleControlRequest(int action) {
        switch (action) {
            case Network.Action.FIELD, Network.Action.VEHICLE_FLIGHT, Network.Action.PILOT_JUMP -> serverAction(action);
        }
    }

    private boolean canUseServerAction() {
        return !self.level().isClientSide && self.isAlive() && !self.isSpectator()
                && getStandUserSelf().roundabout$getActive() && !heavenInputLocked()
                && !((TimeStop) self.level()).CanTimeStopEntity(self) && !isClashing();
    }

    private boolean serverAction(int action) {
        if (!canUseServerAction() || isBarraging() && action != LEAP) return false;
        if (action == GRAVITY_FLIP && self.isPassenger()) return false;
        if (action == Network.Action.VEHICLE_FLIGHT && WorldHooks.hasJumpinJackFlashGravity(self)) return false;
        if (action == Network.Action.VEHICLE_FLIGHT && self instanceof ServerPlayer player
                && HeavenAscent.availableOnVehicle(player, this)) {
            return !vehicleFlightActive && tryHeavenAscent(player);
        }
        // pilot jump is just an animation request, skip the action gates
        if (action == Network.Action.PILOT_JUMP) {
            requestPilotJumpAnimation();
            return true;
        }
        if (action == LEAP && !leapSupported()) return false;
        LeapAirUse.tick(self);
        long tick = self.level().getGameTime();
        flushPendingLeap();
        // one action per tick, a leap that collides gets queued for next tick
        if (lastActionTick == tick && !(action == LEAP && isBarraging())) {
            if (action == LEAP && lastAction != LEAP) pendingLeapTick = tick;
            return false;
        }
        if (!performServerAction(action)) return false;
        lastActionTick = tick;
        lastAction = action;
        return true;
    }

    private boolean performServerAction(int action) {
        // pressing field again always toggles it off, even when the move is locked
        if (action == Network.Action.FIELD && (field || fieldCharging())) {
            return toggleField(false);
        }
        if (action == Network.Action.VEHICLE_FLIGHT && vehicleFlightActive) {
            stopField(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonVehicleFlightCooldown);
            return true;
        }
        if (fieldCharging()) return false;
        if (((StandUser) self).roundabout$getDazeTime() > 0
                || ((StandUser) self).roundabout$isSealed()) return false;
        if (dodge || launchTick > 0 || pilotStrikeTicks > 0) return false;
        if (surfaceTravelTicks > 0 && (action == SURFACE || action == TRAP || action == LAUNCH)) return false;
        if (isAutoMode()) return false;
        return switch (action) {
            case SURFACE, TRAP -> startTerrainInversion(action == TRAP);
            case Network.Action.FIELD -> toggleField(false);
            case LAUNCH -> startLaunch();
            case DODGE -> startDodge();
            case GRAVITY_FLIP -> startGravityFlip();
            case Network.Action.VEHICLE_FLIGHT -> VehicleFlight.supports(self.getVehicle()) && toggleField(true);
            case LEAP -> startLeap();
            default -> false;
        };
    }

    private boolean startTerrainInversion(boolean large) {
        byte cooldown = large ? TRAP_COOLDOWN : SURFACE_COOLDOWN;
        if (onCooldown(cooldown) || !lift(large)) return false;
        var settings = ClientNetworking.getAppropriateConfig().cMoonSettings;
        startSkillCooldown(cooldown, large ? settings.cMoonCooldownsTrapTicks : settings.cMoonCooldownsSurfaceTicks);
        return true;
    }

    private boolean startLaunch() {
        if (onCooldown(LAUNCH_COOLDOWN) || moon() == null) return false;
        var settings = ClientNetworking.getAppropriateConfig().cMoonSettings;
        if (isPiloting()) {
            beginThrust(false);
            startSkillCooldown(LAUNCH_COOLDOWN, settings.cMoonCooldownsPilotLaunchTicks);
        } else {
            beginFlight(self.getLookAngle());
            startSkillCooldown(LAUNCH_COOLDOWN, settings.cMoonCooldownsLaunchTicks);
        }
        return true;
    }

    private boolean startDodge() {
        if (onCooldown(DODGE_COOLDOWN) || !isGuarding()) return false;
        dodge = true;
        setAttackTimeDuring(0);
        abilitySound(ModSounds.C_MOON_COUNTER_EVENT, self);
        if (field || vehicleFlightActive) stopField(Balance.FIELD_REUSE);
        return true;
    }

    private boolean startGravityFlip() {
        boolean piloting = isPiloting();
        CMoonEntity stand = piloting ? moon() : null;
        LivingEntity target = piloting ? stand : self;
        if (onCooldown(GRAVITY_COOLDOWN) || target == null || target.isPassenger() || !LeapAirUse.available(target)
                || WorldHooks.hasJumpinJackFlashGravity(self) || WorldHooks.hasJumpinJackFlashGravity(target)) {
            return false;
        }
        if (piloting) {
            if (!stand.isControlModeActive() || !PilotGravity.airborne(stand) || !stand.pilotGravity().flip(stand)) {
                return false;
            }
        } else {
            if (self.onGround() && gravity() == Direction.DOWN || !flip()) return false;
            LeapAirUse.consume(self);
        }
        abilitySound(ModSounds.C_MOON_PERSONAL_GRAVITY_FLIP_EVENT, target, 1.5f, 1f);
        startSkillCooldown(GRAVITY_COOLDOWN,
                ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonCooldownsGravityFlipTicks);
        if (!piloting) fieldActivityTicks = 20;
        return true;
    }

    private boolean startLeap() {
        if (isPiloting() || isAutoMode() || onCooldown(LEAP_COOLDOWN) || !leapSupported()) return false;
        cancelBarrageForMovement();
        Vec3 velocity = LeapMotion.velocity(self.getLookAngle(), gravity());
        LeapMotion.apply(self, gravity(), velocity);
        LeapAirUse.begin(self);
        self.hurtMarked = true;
        Network.leap(self, gravity(), velocity);
        WorldHooks.protectFall(self, 45, false);
        slowTicks = 45;
        animateStand(StandEntity.LEAP);
        fieldActivityTicks = 20;
        leapEmitter = self;
        leapAge = 0;
        leapAirborne = false;
        if (moon() != null) moon().leapSound(self.getId(), true);
        startSkillCooldown(LEAP_COOLDOWN,
                ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonCooldownsLeapTicks);
        return true;
    }

    private boolean tryHeavenAscent(ServerPlayer player) {
        if (flightActive() || ((TimeStop) player.level()).CanTimeStopEntity(player)
                || !HeavenAscent.start(player, this)) {
            return false;
        }
        if (field || vehicleFlightActive || fieldCharging()) {
            stopField(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonVehicleFlightCooldown);
        }
        return true;
    }

    private boolean lift(boolean large) {
        LivingEntity source = origin();
        boolean piloting = isPiloting();
        TerrainInversion.Lift lift = terrainInversion.prepare(self, source, piloting, large);
        if (lift == null) return false;
        CMoonEntity stand = moon();
        if (stand == null) return true;
        stand.surfaceLarge(large);
        if (!piloting) {
            surfaceApproachStart = stand.position();
            Vec3 destination = SurfacePlacement.find(
                    stand, lift.positions(), lift.hit(), lift.face(), source.position());
            // The terrain attack still works if the stand has no room to approach
            surfaceApproachEnd = destination != null ? destination : surfaceApproachStart;
            surfaceLiftBlocks = List.copyOf(lift.positions());
            Vec3 toward = Vec3.atCenterOf(lift.hit()).subtract(surfaceApproachEnd);
            float yaw = (float) (Math.toDegrees(Math.atan2(toward.z, toward.x)) - 90);
            stand.setYRot(yaw);
            stand.setYBodyRot(yaw);
            stand.setYHeadRot(yaw);
            surfaceTravelTicks = SURFACE_TAP_TICKS;
            stand.setOffsetType(OffsetIndex.LOOSE);
        }
        beginSurfaceAnimation();
        return true;
    }
    private void beginSurfaceAnimation() {
        if (moon() != null) {
            resetSurfaceCombo();
            surfaceAnimationTicks = SURFACE_TAP_TICKS;
            moon().setAnimation(CMoonEntity.SURFACE_TAP);
        }
    }

    private void finishSurfaceAnimation() {
        surfaceAnimationTicks = 0;
        surfaceTravelTicks = 0;
        surfaceLiftBlocks = List.of();
        var stand = moon();
        if (stand == null) return;
        if (!isPiloting() && stand.getOffsetType() == OffsetIndex.LOOSE) stand.setOffsetType(OffsetIndex.FOLLOW);
        if (stand.getAnimation() == CMoonEntity.SURFACE_TAP)
            stand.setAnimation(isGuarding() ? StandEntity.BLOCK : (byte) 0);
    }

    private void tickSurfaceAnimation() {
        if (surfaceAnimationTicks > 0 && --surfaceAnimationTicks == 0 && moon() != null
                && moon().getAnimation() == CMoonEntity.SURFACE_TAP
                && (getActivePower() == PowerIndex.NONE || getActivePower() == PowerIndex.GUARD)) {
                    resetSurfaceCombo();
                    moon().setAnimation(getActivePower() == PowerIndex.GUARD ? StandEntity.BLOCK : (byte) 0);
                }
    }

    // replays a leap that arrived in the same tick as another action
    private void flushPendingLeap() {
        if (pendingLeapTick < 0 || self.level().getGameTime() <= pendingLeapTick) return;
        pendingLeapTick = -1;
        serverAction(LEAP);
    }

    private Direction gravity() {
        return GravityAPI.getGravityDirection(self);
    }

    private boolean flip() {
        Vec3 look = self.getLookAngle();
        Direction d = Direction.getNearest(look.x, look.y, look.z);
        Direction old = gravity();
        Vec3 oldPos = self.position();

        WorldHooks.flip(self, d, 32);
        ((IGravityEntity) self).roundabout$applyGravityChange();
        if (!self.level().noCollision(self, self.getBoundingBox().deflate(.025))) {
            boolean free = false;
            Vec3 away = Vec3.atLowerCornerOf(d.getOpposite().getNormal());
            for (double step = .1; step <= .8; step += .1) {
                Vec3 candidate = self.position().add(away.scale(step));
                if (self.level().noCollision(self,
                        self.getBoundingBox().move(candidate.subtract(self.position())).deflate(.025))) {
                            self.setPos(candidate);
                            free = true;
                            break;
                        }
            }
            if (!free) {
                WorldHooks.flip(self, old, 40);
                ((IGravityEntity) self).roundabout$applyGravityChange();
                self.setPos(oldPos);
                return false;
            }
        }
        personalGravityHits = 0;
        WorldHooks.protectFall(self, 50, false);
        clearSlowOnLanding = d == Direction.DOWN && old != Direction.DOWN;
        slowTicks = clearSlowOnLanding ? 35 : 50;
        personalGravity = d;
        personalFallStart = positionAlongGravity(d);
        GravityAPI.setWorldVelocity(self, Vec3.atLowerCornerOf(d.getNormal()).scale(.16));
        self.hurtMarked = true;
        return true;
    }

    public void dropFromWall() {
        personalGravityHits = 0;
        if (PlayerLaunch.active(self)) return;
        if (isPiloting() && moon() != null) moon().pilotGravity().reset(moon());
        personalGravity = Direction.DOWN;
        if (self.hasEffect(ModEffects.GRAVITY_FLIP)) {
            WorldHooks.flip(self, Direction.DOWN, 1);
            slowTicks = 35;
            clearSlowOnLanding = true;
            WorldHooks.protectFall(self, 35, false);
        }
    }

    private boolean fieldMoverActive(LivingEntity entity) {
        return entity.getDeltaMovement().horizontalDistanceSqr() > .005
                || !entity.onGround() && entity.getDeltaMovement().lengthSqr() > .005;
    }

    private void rechargeGravityEnergy() {
        energy = Math.min(Balance.FIELD_CAPACITY,
                energy + ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldRechargeRate);
    }

    private void tickField() {
        if (!vehicleFlightActive) restoreVehicle();
        if (fieldCharging()) {
            tickFieldCharge();
        } else if (field) {
            tickActiveField();
        } else if (vehicleFlightActive) {
            tickVehicleFlight();
        } else {
            rechargeGravityEnergy();
        }
    }

    private void tickFieldCharge() {
        if (WorldHooks.hasJumpinJackFlashGravity(self) || self.isUsingItem() || !((StandUser) self).roundabout$getActive()
                || ((StandUser) self).roundabout$getDazeTime() > 0 || ((StandUser) self).roundabout$isSealed()) {
            stopField(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldInterruptedCooldownTicks);
            return;
        }
        fieldChargeValue = Math.min(fieldChargeTotal, fieldChargeValue + fieldChargeRate);
        if (--fieldChargeTicks == 0) {
            activateField();
        } else moon().fieldCharge(fieldChargeValue);
    }

    private void tickActiveField() {
        if (WorldHooks.hasJumpinJackFlashGravity(self) || self.isUsingItem() && self.getUseItem().isEdible()
                || !((StandUser) self).roundabout$getActive()
                || ((StandUser) self).roundabout$isSealed()) {
            stopField(0);
            return;
        }
        if (self instanceof ServerPlayer player && fieldArrows.tick(player, moon()) && !player.isCreative()) {
            unlockUltimate(player);
        }
        Set<LivingEntity> current = Collections.newSetFromMap(new IdentityHashMap<>());
        Set<Entity> currentObjects = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Entity target : self.level().getEntities(self,
                self.getBoundingBox().inflate(fieldRadius + FieldEdge.WIDTH),
                e -> e.isAlive() && !(e instanceof StandEntity) && e != self.getVehicle())) {
            double distance = target.distanceToSqr(self);
            if (distance > (fieldRadius + FieldEdge.WIDTH) * (fieldRadius + FieldEdge.WIDTH)) continue;
            if (WorldHooks.hasJumpinJackFlashGravity(target)
                    || target instanceof Player player && (player.isCreative() || player.isSpectator())) continue;
            if (target instanceof Projectile) {
                if (target instanceof StandArrowEntity arrow && fieldArrows.contains(arrow)) continue;
                if (distance > fieldRadius * fieldRadius) continue;
                double near = Math.min(fieldRadius, 8);
                if (distance < near * near && fieldProjectiles.add(target)) {
                    GravityAPI.setWorldVelocity(target, RotationUtil.vecPlayerToWorld(
                            target.getDeltaMovement(), GravityAPI.getGravityDirection(target))
                            .scale(.8));
                    target.hurtMarked = true;
                }
            } else if ((target instanceof ItemEntity
                    && ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldAffectsItems)
                    || (target instanceof FallingBlockEntity
                    && ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityFieldAffectsFallingBlocks)) {
                if (!FieldRules.inside(Math.sqrt(distance), fieldRadius, fieldObjects.contains(target)))
                    continue;
                Vec3 away = target.position().subtract(self.position());
                Direction direction =
                        FieldRules.outwardStable(away.x, away.z, fieldDirections.get(target.getUUID()));
                if (FieldObjectGravity.acquire(target, self.getUUID(), direction, distance)) {
                    fieldDirections.put(target.getUUID(), direction);
                    currentObjects.add(target);
                }
            } else if (target instanceof LivingEntity living
                    && (!neutralFieldTarget(living) || mountedWithHostileMob(living)
                    || fieldMarked.contains(living.getUUID()))) {
                if (!FieldImmunity.allows(living, self.getUUID()) || WorldHooks.hasDiverZip(living)) continue;
                FieldEdge.nudge(self, living, fieldRadius);
                if (!FieldRules.inside(Math.sqrt(distance), fieldRadius, fieldTargets.contains(living)))
                    continue;
                Vec3 away = living.position().subtract(self.position());
                Direction direction =
                        FieldRules.outwardStable(away.x, away.z, fieldDirections.get(living.getUUID()));
                fieldDirections.put(living.getUUID(), direction);
                FieldGravity.acquire(living, self.getUUID(), direction, distance);
                current.add(living);
                var marker = living.getEffect(ModEffects.C_MOON_REPULSION);
                if (marker == null || marker.getDuration() <= 5)
                    living.addEffect(new MobEffectInstance(
                            ModEffects.C_MOON_REPULSION, 12, 0, false, false));
            }
        }
        for (LivingEntity old : fieldTargets) if (!current.contains(old)) {
            FieldGravity.release(old, self.getUUID());
            fieldDirections.remove(old.getUUID());
        }
        fieldTargets.clear();
        fieldTargets.addAll(current);
        for (Entity old : fieldObjects) if (!currentObjects.contains(old)) {
            FieldObjectGravity.release(old, self.getUUID());
            fieldDirections.remove(old.getUUID());
        }
        fieldObjects.clear();
        fieldObjects.addAll(currentObjects);
        fieldProjectiles.removeIf(Entity::isRemoved);
        self.resetFallDistance();
        if (!getCreative()) {
            fieldElapsed++;
            energy = Math.max(0, energy - (double) Balance.FIELD_CAPACITY / fieldDuration);
            if (energy <= 1.0E-6) stopField(0);
        }
    }

    private void tickVehicleFlight() {
        if (WorldHooks.hasJumpinJackFlashGravity(self) || self.isUsingItem() && self.getUseItem().isEdible()
                || !getCreative() && energy <= 0
                || !((StandUser) self).roundabout$getActive()) {
            stopField(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonVehicleFlightExhaustedCooldown);
            return;
        }
        LivingEntity centerEntity = origin();
        boolean moving = fieldMoverActive(self) || fieldMoverActive(centerEntity) || fieldOwnerPosition != null
                && self.position().distanceToSqr(fieldOwnerPosition) > .005;
        fieldOwnerPosition = self.position();
        boolean acting = getActivePower() != PowerIndex.NONE || fieldActivityTicks > 0;
        int drain = Mechanics.drain(moving, acting, true);
        if (!getCreative() && (drain != 1 || ++fieldIdleTicks >= Balance.FIELD_IDLE_INTERVAL)) {
            energy = Math.max(0, energy - drain * ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonVehicleFlightDrainMultiplier);
            fieldIdleTicks = 0;
        }
        Entity vehicle = self.getVehicle();
        if (!getCreative() && energy <= 0 || !VehicleFlight.supports(vehicle)) {
            stopField(ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonVehicleFlightCooldown);
            return;
        }
        if (floatedVehicle != vehicle) {
            restoreVehicle();
            floatedVehicle = vehicle;
            vehicleHadNoGravity = vehicle.isNoGravity();
            Services.PLATFORM.entityData(vehicle).putBoolean("cmoon_float_restore", vehicleHadNoGravity);
        }
        vehicle.setNoGravity(true);
        if (vehicle instanceof Boat) {
            VehicleFlight.apply(vehicle, self);
        }
    }

    @Override
    public void tickMobAI(LivingEntity target) {
        if (target == null || !target.isAlive() || isDazed(self) || flightActive()
                || getStandUserSelf().roundabout$isSealed() || isClashing()) return;

        double distance = self.distanceTo(target);
        if (moon() != null && getActivePower() == PowerIndex.NONE && getAttackTimeDuring() == -1
                && getActivePowerPhase() == 0 && distance > getReach() + 1 && distance <= 9
                && !onCooldown(PowerIndex.SKILL_1_SNEAK) && self.hasLineOfSight(target)) {
            rotateMobHead(target);
            beginFlight(self.getLookAngle());
            setCooldown(PowerIndex.SKILL_1_SNEAK,
                    ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonCooldownsLaunchTicks);
            return;
        }
        tickMobPunching(target);
    }

    @Override
    protected void chooseMobPunchingMove(LivingEntity target) {
        // The next combo can start before Roundabout resets the finished phase to zero
        boolean betweenCombos = getActivePowerPhase() == 0
                || getActivePowerPhase() == getActivePowerPhaseMax() && getAttackTime() >= getAttackTimeMax();
        if (betweenCombos && !wentForCharge && self.hasLineOfSight(target)) {
            float roll = self.getRandom().nextFloat();
            byte move = PowerIndex.NONE;
            if (roll < .2f && !onCooldown(PowerIndex.SKILL_2_SNEAK)) {
                move = PowerIndex.BARRAGE_CHARGE;
            } else if (roll < .7f && !onCooldown(PowerIndex.SKILL_2)) {
                move = PowerIndex.SNEAK_ATTACK_CHARGE;
            }
            if (move != PowerIndex.NONE) {
                getStandUserSelf().roundabout$tryPower(move, true);
                // The active power confirms the charge started
                if (getActivePower() == move) {
                    boolean useBarrage = move == PowerIndex.BARRAGE_CHARGE;
                    int cooldown = useBarrage ? getBarrageWindup() + getBarrageLength() + getBarrageRecoilTime()
                            : getMaxSuperHitTime() + ClientNetworking.getAppropriateConfig().cMoonSettings
                                    .cMoonCooldownsInversionRecoveryTicks;
                    setCooldown(useBarrage ? PowerIndex.SKILL_2_SNEAK : PowerIndex.SKILL_2, cooldown);
                    wentForCharge = true;
                    return;
                }
            }
        }
        tryMobPunch();
    }

    @Override
    public boolean disableMobAiAttack() {
        return self instanceof Mob && (flightActive() || isBarraging() || isBarrageCharging()
                || getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE || getActivePower() == PowerIndex.SNEAK_ATTACK)
                || super.disableMobAiAttack();
    }

    private boolean flightActive() {
        return launchTick > 0 || moon() != null && moon().mode() == CMoonEntity.MODE_GRAVITY_LAUNCH;
    }

    private void clearFlightAttack() {
        setActivePower(PowerIndex.NONE);
        setAttackTimeDuring(-1);
        setActivePowerPhase((byte) 0);
        chargeStart = -1000;
        charge = 0;
        inversionHitConsumed = true;
        consumeClickInput = true;
        holdDownClick = false;
    }

    private void beginFlight(Vec3 direction) {
        CMoonEntity stand = moon();
        if (stand == null) return;
        super.tryPower(PowerIndex.NONE, true);
        clearFlightAttack();
        launchTick = 1;
        launchLanded = false;
        stand.flightAlpha(1);
        stand.flightGravity(gravity());
        stand.flightAngles(self.getYRot(), self.getXRot());
        stand.mode(CMoonEntity.MODE_GRAVITY_LAUNCH);
        stand.setAnimation(CMoonEntity.FLOAT);
        abilitySound(ModSounds.C_MOON_FLIGHT_LEAP_EVENT, self);
        launchDirection = direction.normalize();
        stand.getNavigation().stop();
        stand.setControlMode(true);
        stand.setOffsetType(OffsetIndex.LOOSE);
        stand.setPos(FlightPlacement.origin(self.getEyePosition(), gravity()));
        stand.setYRot(self.getYRot());
        stand.yRotO = self.getYRot();
        stand.setYBodyRot(self.getYRot());
        stand.yBodyRotO = self.getYRot();
        stand.setYHeadRot(self.getYRot());
        stand.yHeadRotO = self.getYRot();
        stand.setXRot(self.getXRot());
        stand.xRotO = self.getXRot();
    }

    private void finishFlight() {
        CMoonEntity stand = moon();
        if (stand != null) {
            stand.mode(CMoonEntity.MODE_IDLE);
            stand.setControlMode(false);
            stand.setOffsetType(OffsetIndex.FOLLOW);
            stand.setDeltaMovement(Vec3.ZERO);
            stand.setPos(self.position());
            resetFlightAppearance(stand);
            if (stand.getAnimation() == CMoonEntity.FLOAT
                    || stand.getAnimation() == CMoonEntity.FLOAT_HIT) stand.setAnimation((byte) 0);
        }
        launchLanded = false;
        launchTick = 0;
    }

    private static void resetFlightAppearance(CMoonEntity stand) {
        stand.flightAlpha(1);
        stand.flightGravity(Direction.DOWN);
    }

    private void tickLaunch() {
        if (launchTick <= 0 || moon() == null) return;
        CMoonEntity s = moon();
        int age = launchTick++;
        s.flightAlpha(1);
        if (age < Balance.LAUNCH_TRAVEL_TICKS) {
            s.setDeltaMovement(Vec3.ZERO);
            s.move(MoverType.SELF, launchDirection.scale(Balance.LAUNCH_SPEED));
            if (!flightTargets(s, .5).isEmpty() || s.horizontalCollision || s.verticalCollision) {
                launchTick = Balance.LAUNCH_TRAVEL_TICKS;
            }
        } else if (age == Balance.LAUNCH_TRAVEL_TICKS + 2) {
            if (!flightTargets(s, 1.2).isEmpty()) s.setAnimation(CMoonEntity.FLOAT_HIT);
        } else if (age == Balance.LAUNCH_HIT_TICK) {
            LivingEntity target = flightTargets(s, 1.2).stream()
                    .min(Comparator.comparingDouble(s::distanceToSqr)).orElse(null);
            if (target != null && StandDamageEntityAttack(
                    target, getAbilityStrength(target, Balance.GRAVITY_PUNCH_HIT, 2.5f), 0, self)) {
                launchLanded = true;
                WorldHooks.armLaunchLandingDamage(target);
                abilitySound(ModSounds.C_MOON_HEAVY_HIT_EVENT, target);
                Vec3 away = target.getBoundingBox().getCenter().subtract(self.getBoundingBox().getCenter())
                        .add(0, .65, 0).normalize();
                WorldHooks.launch(target, away, 20);
            }
        } else if (age >= Balance.LAUNCH_FINISH_TICK) finishFlight();
    }

    private List<LivingEntity> flightTargets(CMoonEntity stand, double horizontalReach) {
        AABB reach = stand.getBoundingBox().inflate(horizontalReach, .25, horizontalReach);
        return self.level().getEntitiesOfClass(LivingEntity.class, reach,
                target -> target != self && !(target instanceof StandEntity) && target.isAlive()
                        && stand.hasLineOfSight(target));
    }

    private void beginThrust(boolean automatic) {
        CMoonEntity stand = moon();
        if (stand == null) return;
        autoThrust = automatic;
        pilotStrikeTicks = 1;
        stand.flightAlpha(1);
        stand.mode(CMoonEntity.MODE_PILOT_STRIKE);
        stand.getNavigation().stop();
        stand.setDeltaMovement(0, stand.getDeltaMovement().y, 0);
        if (automatic && autoTarget() != null) {
            Vec3 direction = autoTarget().getBoundingBox().getCenter().subtract(stand.getEyePosition());
            float yaw = (float) Math.toDegrees(Math.atan2(-direction.x, direction.z));
            float pitch = (float) -Math.toDegrees(Math.atan2(direction.y, direction.horizontalDistance()));
            stand.setYRot(yaw);
            stand.setYBodyRot(yaw);
            stand.setYHeadRot(yaw);
            stand.setXRot(pitch);
        }
        stand.setAnimation(CMoonEntity.PILOT_STRIKE);
    }

    private void finishThrust() {
        pilotStrikeTicks = 0;
        if (moon() != null && moon().getAnimation() == CMoonEntity.PILOT_STRIKE) moon().setAnimation((byte) 0);
        if (autoThrust) autoSpecialTarget = null;
        autoThrust = false;
    }

    private void tickPilotStrike() {
        if (pilotStrikeTicks <= 0) return;
        CMoonEntity stand = moon();
        if (stand == null || autoThrust && (!isAutoMode() || !validAutoTarget(autoTarget()))
                || !autoThrust && !isPiloting()) {
                    finishThrust();
                    return;
                }
        int age = pilotStrikeTicks++;
        stand.setControlInput(0, 0);
        stand.setDeltaMovement(0, stand.getDeltaMovement().y, 0);
        if (age == Balance.PILOT_IMPACT) {
            Vec3 start = stand.getEyePosition(), end = start.add(stand.getLookAngle().scale(Balance.PILOT_REACH));
            var hit = ProjectileUtil.getEntityHitResult(self.level(), stand, start, end, stand.getBoundingBox()
                    .expandTowards(stand.getLookAngle().scale(Balance.PILOT_REACH)).inflate(.8), e ->
                    e instanceof LivingEntity && e != self && e != stand && e.isAlive() && (!autoThrust
                    || autoSpecialTarget != null && autoSpecialTarget.equals(e.getUUID())));
            if (hit != null && hit.getEntity() instanceof LivingEntity target && stand.hasLineOfSight(target)
                    && StandDamageEntityAttack(target, getAbilityStrength(target, Balance.GRAVITY_PUNCH_HIT, 2.5f),
                    0, self)) {
                WorldHooks.armLaunchLandingDamage(target);
                Vec3 away = target.getBoundingBox().getCenter().subtract(stand.getBoundingBox().getCenter())
                        .add(0, .65, 0).normalize();
                WorldHooks.launch(target, away, 20);
            }
        }
        if (age >= 20) finishThrust();
    }

    @Override
    public void tickPower() {
        if (flightActive()) clearFlightAttack();
        if (!self.level().isClientSide && moon() != null && (moon().onGround() || PilotGravity.dashSupported(moon()))) {
            lastPilotGroundTick = self.level().getGameTime();
            lastGroundedStandId = moon().getId();
        }
        updateAutoAttack();
        boolean wasAuto = isAutoMode();
        super.tickPower();
        if (!isBarraging()) forwardRush.takeQueued();
        if (!isBarrageAttacking() || getAttackTimeDuring() < 0 || !self.isAlive()) barrageRhythm.stop(self);
        if (wasAuto && !isAutoMode() && !isPiloting()) remoteReturnSound();
        if (self.level().isClientSide) {
            tickClient();
            return;
        }
        if (!self.isAlive()) {
            delayed.clear();
            cleanup();
            return;
        }
        tickInversionHits();
        if (getCreative()) refreshCooldowns();
        if (!((StandUser) self).roundabout$getActive()) {
            cleanup();
            rechargeGravityEnergy();
            return;
        }
        if (reflectionUntil > self.level().getGameTime()) {
            reflectProjectiles(false);
        } else if (reflectionUntil != 0) {
            reflectionUntil = 0;
            reflectedProjectiles.clear();
        }
        flushPendingLeap();
        if (dodge) {
            if (getAttackTimeDuring() >= 95 || !isGuarding() || !((StandUser) self).roundabout$getActive()) {
                dodge = false;
                startSkillCooldown(DODGE_COOLDOWN, ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonCooldownsDodgeTicks);
            }
        }
        tickSurfaceAnimation();
        tickSurfaceApproach();
        tickField();
        tickLeapSound();
        if (fieldActivityTicks > 0) fieldActivityTicks--;
        tickLaunch();
        tickPilotStrike();
        if (forwardRush.active() && !isBarrageAttacking()) finishForwardBarrage();
        if (clearSlowOnLanding && gravity() == Direction.DOWN && self.onGround() && self.getDeltaMovement().y <= .05
                && touchingSurface(self, Direction.DOWN)) {
                    slowTicks = 0;
                    clearSlowOnLanding = false;
                }
        if (slowTicks > 0) {
            slowTicks--;
            if (!self.onGround() || gravity() != Direction.DOWN) capFall();
        }
        tickWallContact();
        if (self.level() instanceof ServerLevel level) terrainInversion.tick(level, this::applyTerrainInversion);

        CMoonEntity s = moon();
        if (s != null) {
            s.energy((int) Math.ceil(energy));
            s.slow(slowTicks);
            s.mode(getStandMode());
            s.fieldActive(field);
        }
    }

    private void tickSurfaceApproach() {
        if (surfaceTravelTicks > 0 && moon() != null) {
            int age = SURFACE_TAP_TICKS - surfaceTravelTicks;
            double travel = age < SURFACE_APPROACH_TICKS ? Mechanics.smooth(age / (float) SURFACE_APPROACH_TICKS)
                    : age < SURFACE_RETURN_START_TICK ? 1 : 1 - Mechanics.smooth(
                            (age - SURFACE_RETURN_START_TICK) / (float) (SURFACE_TAP_TICKS - SURFACE_RETURN_START_TICK));
            Vec3 next = surfaceApproachStart.lerp(surfaceApproachEnd, travel);
            double half = Math.max(.85, .85 * Mechanics.standScale(moon().getSizePercent(), moon().isBaby()));
            if (age >= SURFACE_APPROACH_TICKS && !SurfacePlacement.outsideColumns(next, surfaceLiftBlocks, half)) next = surfaceApproachEnd;
            moon().setPos(next);
            if (--surfaceTravelTicks == 0) {
                surfaceLiftBlocks = List.of();
                moon().setOffsetType(OffsetIndex.FOLLOW);
            }
        }
    }

    private void tickWallContact() {
        Direction direction = gravity();
        if (direction != personalGravity || direction == Direction.DOWN || !self.hasEffect(ModEffects.GRAVITY_FLIP)
                || WorldHooks.hasJumpinJackFlashGravity(self) || PlayerLaunch.active(self)) {
            return;
        }
        double position = positionAlongGravity(direction);
        // Count the fall from the last support or the highest point of a jump
        if (touchingSurface(self, direction)) {
            personalFallStart = position;
        } else {
            personalFallStart = Math.min(personalFallStart, position);
            if (position - personalFallStart > 3) {
                dropFromWall();
                return;
            }
        }
        slowTicks = Math.max(slowTicks, 2);
        WorldHooks.flip(self, direction, 40);
    }

    private double positionAlongGravity(Direction direction) {
        return self.getX() * direction.getStepX() + self.getY() * direction.getStepY()
                + self.getZ() * direction.getStepZ();
    }

    private void applyTerrainInversion(TerrainInversion.Lift lift) {
        abilitySound(ModSounds.C_MOON_SURFACE_IMPACT_EVENT, origin());
        boolean ceiling = lift.face() == Direction.DOWN;
        UUID volley = UUID.randomUUID();
        Set<UUID> affected = new HashSet<>();
        Vec3 middle = lift.positions().stream().map(Vec3::atCenterOf).reduce(Vec3.ZERO, Vec3::add)
                .scale(1.0 / lift.positions().size());
        LivingEntity selected = SurfaceTargets.select(self, middle);
        LivingEntity trapped = lift.large() && !ceiling ? selected : null;
        boolean arrangeRow = lift.large() && selected == null && !ceiling && !lift.rise().getAxis().isHorizontal();
        int index = 0;
        List<InvertedBlock> panels = new ArrayList<>();
        Set<BlockPos> collapsed = new HashSet<>();
        boolean applied = false;
        for (BlockPos p : lift.positions()) {
            var action = InvertedBlock.surfaceAction(self, p);
            if (action == InvertedBlock.SurfaceAction.SKIP) continue;
            if (action == InvertedBlock.SurfaceAction.DISTORT) {
                if (collapsed.add(InvertedBlock.distortionOrigin(self.level(), p))) {
                    applied |= InvertedBlock.invertLight(self, p);
                }
                continue;
            }
            LivingEntity target = selected;
            if (target != null && affected.add(target.getUUID()) && ceiling) {
                StandDamageEntityAttack(target, getAbilityStrength(target, 5, 2), 0, self);
                if (!lift.large()) MainUtil.makeBleed(target, 0, 80, self);
            }
            InvertedBlock block = InvertedBlock.raise(self, p, ceiling, lift.large(), lift.rise(), lift.casterY());
            if (block != null) {
                applied = true;
                block.damageGroup(volley);
                if (target != null && !ceiling) {
                    block.aimRise(target, lift.large(), index++);
                    if (lift.large()) panels.add(block);
                } else if (arrangeRow) {
                    panels.add(block);
                }
            }
        }
        if (applied) addEXP(lift.large() ? 3 : 2);
        if (arrangeRow) {
            Direction right = Direction.fromYRot(origin().getYRot()).getCounterClockWise();
            InvertedBlock.arrangeRow(panels, middle, right);
        }
        if (trapped != null && !TrapHold.capture(trapped, panels, 45))
            for (InvertedBlock block : panels) block.releaseCapture();
    }

    private byte getStandMode() {
        if (dodge) return CMoonEntity.MODE_DODGE;
        if (pilotStrikeTicks > 0) return CMoonEntity.MODE_PILOT_STRIKE;
        if (launchTick > 0) return CMoonEntity.MODE_GRAVITY_LAUNCH;
        if (vehicleFlightActive) return CMoonEntity.MODE_VEHICLE_FLIGHT;
        return field ? CMoonEntity.MODE_GRAVITY_FIELD : CMoonEntity.MODE_IDLE;
    }

    private void updateAutoAttack() {
        if (autoCharge < 0 && launchTick == 0 && pilotStrikeTicks == 0 && !autoBarrage
                && getActivePower() != PowerIndex.SNEAK_ATTACK) {
            autoSpecialTarget = null;
        }
        if (autoBarrage && (!isAutoMode() || !validAutoTarget(autoTarget()))) {
            if (isBarraging()) {
                tryPower(PowerIndex.NONE, true);
            }
            autoBarrage = false;
            autoSpecialTarget = null;
        } else if (autoBarrage && (!isBarraging() || getAttackTimeDuring() < 0)) {
            autoBarrage = false;
            autoSpecialTarget = null;
        }
        if (!self.level().isClientSide && autoCharge >= 0 && (!isAutoMode()
                || getActivePower() != PowerIndex.SNEAK_ATTACK_CHARGE || !validAutoTarget(autoTarget()))) {
            autoCharge = -1;
            autoSpecialTarget = null;
            if (getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
                tryPower(PowerIndex.NONE, true);
            }
        }
    }

    private void tickClient() {
        if (getCreative()) refreshCooldowns();
        boolean surfaceActive = moon() != null && moon().getAnimation() == CMoonEntity.SURFACE_TAP;
        if (surfaceActive && !clientSurfaceWasActive || !surfaceActive && clientSurfaceWasActive
                && (getActivePower() == PowerIndex.NONE || getActivePower() == PowerIndex.GUARD)) {
            resetSurfaceCombo();
        }
        clientSurfaceWasActive = surfaceActive;
        if (moon() != null && moon().slow() > 0 && !self.onGround()) capFall();
    }

    private void capFall() {
        self.resetFallDistance();

        if (self instanceof ServerPlayer) return;
        Vec3 v = self.getDeltaMovement();
        double horizontal = Math.sqrt(v.x * v.x + v.z * v.z);
        double cap = gravity() == Direction.DOWN ? .245 : GravityMovement.horizontalCap(
                .245, ClientNetworking.getAppropriateConfig().cMoonSettings.cMoonGravityMovementPlayerSlowdown, .18);
        double factor = horizontal > cap ? cap / horizontal : 1;
        self.setDeltaMovement(
                v.x * factor, Math.max(v.y, -Mechanics.fallLimit(gravity() == Direction.UP)), v.z * factor);
        if (!self.level().isClientSide) self.hurtMarked = true;
    }

    private boolean leapSupported() {
        return gravity() == Direction.DOWN ? self.onGround() : touchingSurface(self, gravity());
    }

    public static boolean touchingSurface(LivingEntity e, Direction gravity) {
        return !e.level().noCollision(e, GravityAPI.surfaceContactBox(e, gravity));
    }

    private void tickInversionHits() {
        for (var it = delayed.listIterator(); it.hasNext(); ) {
            Delayed h = it.next();
            if (h.ticks > 1) {
                it.set(new Delayed(h.target, h.ticks - 1, h.stage));
                continue;
            }
            it.remove();
            Entity e = ((ServerLevel) self.level()).getEntity(h.target);
            if (!(e instanceof LivingEntity t) || !t.isAlive()) continue;
            if (h.stage == 1) {
                t.invulnerableTime = 0;
                StandDamageEntityAttack(
                        t, getAbilityStrength(t, Balance.MID_INVERSION_DELAYED, 2.25f), 0, self);
                abilitySound(ModSounds.C_MOON_GRAVITY_IMPALE_EVENT, t);
                MainUtil.makeBleed(t, 0, 100, self);
                WorldHooks.bleedPuddles(self, t);
                Vec3 away = t.position().subtract(origin().position()).normalize();
                GravityAPI.setWorldVelocity(t, away.scale(.55).add(0, .12, 0));
                t.hurtMarked = true;
            } else if (h.stage == 2) {
                if (t instanceof Player) {
                    WorldHooks.groundInversion(t, 40);
                } else {
                    WorldHooks.daze(t, 5);
                }
            } else {
                t.invulnerableTime = 0;
                StandDamageEntityAttack(t, getAbilityStrength(t, 12, 3.25f), 0, self);
                abilitySound(ModSounds.C_MOON_GRAVITY_IMPALE_EVENT, t);
            }
        }
    }

    private void finishForwardBarrage() {
        if (!forwardRush.reset() || isPiloting() || isAutoMode() || launchTick != 0) return;
        CMoonEntity stand = moon();
        if (stand != null && stand.getOffsetType() == OffsetIndex.LOOSE) stand.setOffsetType(OffsetIndex.FOLLOW);
    }

    @Override
    public void tickPowerEnd() {
        super.tickPowerEnd();
        if (!self.level().isClientSide && self.isAlive() && !self.isRemoved()
                && isBarrageAttacking() && getAttackTimeDuring() >= 0 && forwardRush.active()) {
            CMoonEntity stand = moon();
            if (stand != null && !forwardRush.move(self, stand)) {
                getStandUserSelf().roundabout$tryPower(PowerIndex.NONE, true);
            }
        }
        if (!isBarrageAttacking() || getAttackTimeDuring() < 0 || !self.isAlive()) barrageRhythm.stop(self);
    }

    public boolean usesDistanceHud() {
        return !fieldCharging() && !fieldActive() && (isPiloting() || isAutoMode());
    }

    @Override
    public boolean shouldRenderPilotingHud() {
        return false;
    }

    @Override
    public boolean replaceHudActively() {
        return ((StandUser) self).roundabout$getActive() && (fieldCharging() || isPiloting() || isAutoMode()
                || moon() != null && (moon().energy() < 600 || moon().mode() == CMoonEntity.MODE_GRAVITY_FIELD
                        || moon().mode() == CMoonEntity.MODE_VEHICLE_FLIGHT)
                || super.replaceHudActively());
    }

    @Override
    public void getReplacementHUD(GuiGraphics g, Player p, int w, int h, int x, boolean removeNum) {
        if (fieldCharging()) {
            StandHudRender.renderTSHud(g, Minecraft.getInstance(), p, w, h, p.tickCount, x, 0, 0, true,
                    Minecraft.getInstance().font);
            return;
        }
        if (moon() == null) {
            super.getReplacementHUD(g, p, w, h, x, removeNum);
            return;
        }
        if (usesDistanceHud()) {
            StandHudRender.renderDistanceHUDPiloting(g, Minecraft.getInstance(), p, w, h, p.tickCount, x, moon());
            return;
        }
        int y = h - 29, width = moon().energy() * 182 / 600;
        g.blit(StandIcons.C_MOON_GRAVITY_ICONS, x, y, 0, 131, 182, 5);
        if (width > 0) g.blit(StandIcons.C_MOON_GRAVITY_ICONS, x, y, 0, 136, width, 5);
        if (!removeNum || isPiloting() || isAutoMode() || fieldActive())
            GravityHud.drawPercentage(g, moon().energy(), w, h);
    }

    @Override
    public boolean getIsTsCharging() {
        return fieldCharging();
    }

    @Override
    public int getMaxChargeTSTime() {
        return moon() != null ? moon().fieldChargeMaximum() : FieldPreparation.maximum();
    }

    @Override
    public int getChargedTSTicks() {
        return self.level().isClientSide ? moon() == null ? 0 : moon().fieldCharge() : fieldChargeValue;
    }

    @Override
    public boolean interceptIncomingHarm(DamageSource source, float amount) {
        if (self instanceof Player player && HeavenPlan.isAscending(player) && !source.is(DamageTypes.GENERIC_KILL)) {
            return true;
        }
        if (dodge && source.getDirectEntity() instanceof Projectile) return true;
        dropFromWall();
        return super.interceptIncomingHarm(source, amount);
    }

    @Override
    public void onActuallyHurt(DamageSource source, float amount) {
        super.onActuallyHurt(source, amount);
        if (!self.level().isClientSide && launchTick > 0 && !launchLanded && source.is(ModDamageTypes.STAND_RUSH)) {
            finishFlight();
        }
    }

    @Override
    public boolean interceptSuccessfulDamageDealtEvent(DamageSource source, float amount, LivingEntity target) {
        if (!self.level().isClientSide && amount > 0 && target != self && target != moon()) {
            if (isPiloting() && moon() != null) moon().pilotGravity().successfulHit(moon());
            else if (gravity() != Direction.DOWN && Services.PLATFORM.entityData(self).getBoolean("cmoon_gravity")
                    && !PlayerLaunch.active(self)) {
                        if (++personalGravityHits >= 3) dropFromWall();
                    } else personalGravityHits = 0;
        }
        return false;
    }

    @Override
    public void buttonInputAttack(boolean pressed, Options options) {
        if (consumeClickInput) {
            if (!pressed) consumeClickInput = false;
            holdDownClick = false;
            return;
        }
        if (isDodging() || fieldCharging() || flightActive() || (pressed && isBarraging())) return;
        if (pressed && surfaceStrikeBusy()) finishSurfaceAnimation();
        super.buttonInputAttack(pressed, options);
    }

    @Override
    public void buttonInputBarrage(boolean pressed, Options options) {
        if (!isBarraging()) {
            super.buttonInputBarrage(pressed, options);
        }
    }

    @Override
    public boolean phaseThroughProjectile(Entity projectile) {
        return isDodging() || super.phaseThroughProjectile(projectile);
    }

    @Override
    public float inputSpeedModifiers(float basis) {
        var settings = ClientNetworking.getAppropriateConfig().cMoonSettings;
        return isDodging() || pilotStrikeTicks > 0 ? 0 : super.inputSpeedModifiers(
                GravityAPI.getGravityDirection(origin()) != Direction.DOWN ? basis * GravityMovement.multiplier(
                isPiloting() ? settings.cMoonGravityMovementPilotSlowdown
                : settings.cMoonGravityMovementPlayerSlowdown) : basis);
    }

    @Override
    public void onStandSwitch() {
        boolean wasAuto = isAutoMode();
        cleanup();
        super.onStandSwitch();
        if (wasAuto && !isAutoMode() && !isPiloting()) remoteReturnSound();
    }

    private void cleanup() {
        barrageRhythm.stop(self);
        skill3Chord.reset();
        comboVoice.reset();
        pendingLeapTick = -1;
        finishForwardBarrage();
        clearCombatState();
        stopField(0);
        clearMovementState();
        terrainInversion.clear();
    }

    private void clearCombatState() {
        reflectionUntil = 0;
        reflectedProjectiles.clear();
        if (getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE || getActivePower() == PowerIndex.SNEAK_ATTACK
                || isPiloting() || isAutoMode()) {
            resetRemoteAction();
        } else {
            resetAutoAttack();
        }
        CMoonEntity stand = moon();
        pilotStrikeTicks = 0;
        if (stand != null && stand.getAnimation() == CMoonEntity.PILOT_STRIKE) stand.setAnimation(StandEntity.IDLE);
        if (surfaceAnimationTicks > 0 && stand != null
                && stand.getAnimation() == CMoonEntity.SURFACE_TAP) stand.setAnimation(StandEntity.IDLE);
        surfaceAnimationTicks = 0;
        if (surfaceTravelTicks > 0 && stand != null && !isPiloting()) stand.setOffsetType(OffsetIndex.FOLLOW);
        surfaceTravelTicks = 0;
        if (stand != null && launchTick > 0) {
            stand.setAnimation(StandEntity.IDLE);
            stand.pilotGravity().reset(stand);
            stand.setControlMode(false);
            stand.setOffsetType(OffsetIndex.FOLLOW);
        }
    }

    private void clearMovementState() {
        CMoonEntity stand = moon();
        leapEmitter = null;
        if (stand != null) stand.leapSound(0, false);
        fieldActivityTicks = 0;
        dodge = false;
        launchTick = 0;
        if (stand != null) stand.mode(CMoonEntity.MODE_IDLE);
        launchLanded = false;
        if (stand != null) resetFlightAppearance(stand);
        dropFromWall();
    }

    private boolean showsForwardBarrage() {
        return !isPiloting() && isBarrageAttacking();
    }

    @Override
    public ResourceLocation getIconYes(int slot) {
        return showsHeavenAscent(slot) ? StandIcons.SQUARE_HEAVEN_ASCENT : super.getIconYes(slot);
    }

    private boolean showsHeavenAscent(int slot) {
        if (isBarraging() || !(self instanceof Player player)) {
            return false;
        }
        return switch (slot) {
            case 2 -> !isHoldingSneak() && !isGuarding() && HeavenAscent.availableOnVehicle(player, this);
            case 3 -> isHoldingSneak() && HeavenAscent.availableOnFoot(player, this);
            default -> false;
        };
    }

    //
    private ResourceLocation autoFollowIcon() {
        return isAutoFollowing() ? StandIcons.C_MOON_FOLLOW_ON : StandIcons.C_MOON_FOLLOW_OFF;
    }

    private ResourceLocation autoAttackToggleIcon() {
        return isAutoAttacking() ? StandIcons.C_MOON_AUTOATTACK_ON : StandIcons.C_MOON_AUTOATTACK_OFF;
    }

    @Override
    public boolean isAttackIneptVisually(byte activePower, int slot) {
        boolean piloting = isPiloting();
        boolean sneak = isHoldingSneak();
        if (slot == 2 && !isGuarding() && !isAutoMode() && !showsHeavenAscent(2)
                && (sneak || piloting || !VehicleFlight.supports(self.getVehicle()))
                && !TerrainInversion.hasTarget(origin(), piloting, sneak)) {
            return true;
        }
        return super.isAttackIneptVisually(activePower, slot);
    }

    private boolean remoteLeapLocked(Options options) {
        return (isPiloting() || isAutoMode()) && (isHoldingSneak() || options.keyShift.isDown());
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        boolean sneak = isHoldingSneak();
        boolean leapLocked = remoteLeapLocked(Minecraft.getInstance().options);
        if (isAutoMode()) {
            setSkillIcon(context, x, y, 1, sneak ? autoFollowIcon() : StandIcons.C_MOON_AUTO_MOVE, PowerIndex.NO_CD);
            setSkillIcon(context, x, y, 2, sneak ? autoAttackToggleIcon() : StandIcons.C_MOON_AUTO_ATTACK, PowerIndex.NO_CD);
            if (leapLocked) {
                setSkillIcon(context, x, y, 3, StandIcons.UNUSABLE, PowerIndex.NO_CD);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
            }
            setSkillIcon(context, x, y, 4, sneak ? StandIcons.C_MOON_CONTROL : StandIcons.C_MOON_CONTROL_EXIT, PowerIndex.NO_CD);
            return;
        }
        if (sneak) {
            setSkillIcon(context, x, y, 1, StandIcons.C_MOON_GRAVITY_LAUNCH, LAUNCH_COOLDOWN);
        } else if (showsForwardBarrage()) {
            setSkillIcon(context, x, y, 1, StandIcons.C_MOON_FORWARD_BARRAGE, PowerIndex.NO_CD);
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.C_MOON_GRAVITY_FIELD, FIELD_COOLDOWN);
        }

        boolean piloting = isPiloting();
        Entity vehicle = self.getVehicle();
        if (showsHeavenAscent(2)) {
            setSkillIcon(context, x, y, 2, StandIcons.C_MOON_HEAVEN_TIME, PowerIndex.NO_CD);
        } else if (isGuarding()) {
            setSkillIcon(context, x, y, 2, StandIcons.C_MOON_INVERSION_DODGE, DODGE_COOLDOWN);
        } else if (sneak) {
            setSkillIcon(context, x, y, 2, StandIcons.C_MOON_TERRAIN_TRAP, TRAP_COOLDOWN);
        } else if (!piloting && VehicleFlight.supports(vehicle)) {
            setSkillIcon(context, x, y, 2, StandIcons.C_MOON_VEHICLE_FLIGHT, VEHICLE_COOLDOWN);
        } else {
            setSkillIcon(context, x, y, 2, StandIcons.C_MOON_TERRAIN_INVERSION, SURFACE_COOLDOWN);
        }

        if (showsHeavenAscent(3)) {
            setSkillIcon(context, x, y, 3, StandIcons.C_MOON_HEAVEN_TIME, PowerIndex.NO_CD);
        } else if (leapLocked) {
            setSkillIcon(context, x, y, 3, StandIcons.UNUSABLE, PowerIndex.NO_CD);
        } else if (sneak) {
            setSkillIcon(context, x, y, 3, StandIcons.C_MOON_FLOAT_LEAP, LEAP_COOLDOWN);
        } else if (origin().onGround() && GravityAPI.getGravityDirection(origin()) == Direction.DOWN) {
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        } else {
            setSkillIcon(context, x, y, 3, StandIcons.C_MOON_GRAVITY_FLIP, GRAVITY_COOLDOWN);
        }

        if (sneak) {
            setSkillIcon(context, x, y, 4, StandIcons.C_MOON_AUTO_MODE, PowerIndex.NO_CD);
        } else if (piloting) {
            setSkillIcon(context, x, y, 4, StandIcons.C_MOON_CONTROL_EXIT, PowerIndex.NO_CD);
        } else {
            setSkillIcon(context, x, y, 4, StandIcons.C_MOON_CONTROL, PowerIndex.NO_CD);
        }
    }

    private record MenuAbility(String translation, String instruction, int key, ResourceLocation icon) {
        private static final List<MenuAbility> ENTRIES = List.of(
                new MenuAbility("punch", "press_attack", 0, StandIcons.C_MOON_PUNCH),
                new MenuAbility("guard", "hold_block", 0, StandIcons.C_MOON_GUARD),
                new MenuAbility("c_moon.inversion_strike", "hold_attack_crouch", 0, StandIcons.C_MOON_INVERSION_STRIKE),
                new MenuAbility("barrage", "barrage", 0, StandIcons.C_MOON_BARRAGE),
                new MenuAbility("forward_barrage", "forward_barrage", 1, StandIcons.C_MOON_FORWARD_BARRAGE),
                new MenuAbility("c_moon.gravity_launch", "press_skill_crouch", 1, StandIcons.C_MOON_GRAVITY_LAUNCH),
                new MenuAbility("dodge", "press_skill", 3, StandIcons.DODGE),
                new MenuAbility("c_moon.float_leap", "press_skill_crouch", 3, StandIcons.C_MOON_FLOAT_LEAP),
                new MenuAbility("c_moon.gravity_flip", "press_skill_air", 3, StandIcons.C_MOON_GRAVITY_FLIP),
                new MenuAbility("c_moon.terrain_inversion", "press_skill", 2, StandIcons.C_MOON_TERRAIN_INVERSION),
                new MenuAbility("c_moon.terrain_trap", "press_skill_crouch", 2, StandIcons.C_MOON_TERRAIN_TRAP),
                new MenuAbility("c_moon.inversion_dodge", "press_skill_block", 2, StandIcons.C_MOON_INVERSION_DODGE),
                new MenuAbility("c_moon.gravity_field", "press_skill", 1, StandIcons.C_MOON_GRAVITY_FIELD),
                new MenuAbility("c_moon.vehicle_flight", "c_moon.vehicle_flight", 2, StandIcons.C_MOON_VEHICLE_FLIGHT),
                new MenuAbility("c_moon.gravity_sight", "passive", 0, StandIcons.C_MOON_GRAVITY_SIGHT),
                new MenuAbility("c_moon.control", "press_skill", 4, StandIcons.C_MOON_CONTROL),
                new MenuAbility("c_moon.auto_mode", "press_skill_crouch", 4, StandIcons.C_MOON_AUTO_MODE),
                new MenuAbility("c_moon.control_exit", "press_skill", 4, StandIcons.C_MOON_CONTROL_EXIT),
                new MenuAbility("c_moon.auto_move", "press_skill_auto_mode", 1, StandIcons.C_MOON_AUTO_MOVE),
                new MenuAbility("c_moon.auto_attack", "press_skill_auto_mode", 2, StandIcons.C_MOON_AUTO_ATTACK),
                new MenuAbility("c_moon.auto_follow", "press_skill_crouch", 1, StandIcons.C_MOON_FOLLOW_OFF),
                new MenuAbility("c_moon.autoattack_toggle", "press_skill_crouch", 2, StandIcons.C_MOON_AUTOATTACK_OFF));
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(
            GuiGraphics context, float delta, int mouseX, int mouseY, int left, int top, byte level, boolean bypass) {
        List<AbilityIconInstance> icons = new ArrayList<>();
        for (int i = 0; i < MenuAbility.ENTRIES.size(); i++) {
            MenuAbility ability = MenuAbility.ENTRIES.get(i);
            ResourceLocation icon = switch (ability.translation()) {
                case "c_moon.auto_follow" -> autoFollowIcon();
                case "c_moon.autoattack_toggle" -> autoAttackToggleIcon();
                default -> ability.icon();
            };
            icons.add(drawSingleGUIIcon(context, 18, left + 12 + (i / 3) * 19, top + 80 + (i % 3) * 19,
                    0, "ability.roundabout." + ability.translation(),
                    "instruction.roundabout." + ability.instruction(), icon, ability.key(), level, bypass));
        }
        return icons;
    }

    @Override
    public void renderAttackHud(GuiGraphics context, Player player, int width, int height, int ticks, int hearts,
            float flashAlpha, float otherFlashAlpha) {
        if (fieldCharging() && moon() != null) {
            return;
        }
        if (getActivePower() != PowerIndex.SNEAK_ATTACK_CHARGE) {
            super.renderAttackHud(context, player, width, height, ticks, hearts, flashAlpha, otherFlashAlpha);
            return;
        }

        int x = width / 2 - 8;
        int y = height / 2 - 11;
        float chargeFraction = Math.max(0, Math.min(1, attackTimeDuring / (float) getMaxSuperHitTime()));
        int fillWidth = Math.round(chargeFraction * 15);
        int centerFillHeight = Math.round(chargeFraction * 6);
        context.blit(StandIcons.C_MOON_CHARGE_BACKGROUND, x, y, 0, 0, 15, 6, 15, 6);
        if (fillWidth > 0) {
            context.blit(StandIcons.C_MOON_CHARGE_FILL, x, y, 0, 0, fillWidth, 6, 15, 6);
        }
        context.blit(StandIcons.C_MOON_CHARGE_CENTER_EMPTY, x + 6, y, 0, 0, 3, 6, 3, 6);
        if (centerFillHeight > 0) {
            int fillOffset = 6 - centerFillHeight;
            context.blit(StandIcons.C_MOON_CHARGE_CENTER_FULL, x + 6, y + fillOffset, 0,
                    fillOffset, 3, centerFillHeight, 3, 6);
        }
    }

    private record Delayed(UUID target, int ticks, int stage) {}

    @Override
    public boolean usesWhitesnakeAbilities() {
        return false;
    }

    @Override
    protected void tickAutoMode() {
        if (!autoSpecialBusy()) super.tickAutoMode();
    }

    @Override
    protected void toggleControlModeClient() {
        if (!isPiloting() && remoteEntryLocked()) return;
        super.toggleControlModeClient();
    }

    @Override
    protected void enterControlFromAutoClient() {
        if (!isPiloting() && remoteEntryLocked()) return;
        super.enterControlFromAutoClient();
    }

    @Override
    protected void toggleAutoModeClient() {
        if (!isAutoMode() && remoteEntryLocked()) return;
        super.toggleAutoModeClient();
    }

    @Override
    protected void setAutoMode(boolean enabled) {
        if (enabled && remoteEntryLocked()) return;
        remoteAutoTransition(enabled);
        super.setAutoMode(enabled);
    }

    private SoundEvent getPunchSound(int phase) {
        return phase <= 1 ? ModSounds.C_MOON_HIT_1_EVENT
                : phase == 2 ? ModSounds.C_MOON_HIT_2_EVENT : ModSounds.C_MOON_HIT_3_EVENT;
    }
}
