package net.hydra.jojomod.util.config;

import net.hydra.jojomod.util.config.annotation.*;

@Groups({
        "toggles",
        "vanilla",
        "added_vanilla",
        "modded"
})

public class Config implements Cloneable {
    private static Config LOCAL_INSTANCE = new Config();
    private static Config SERVER_INSTANCE = new Config();
    private static Config DEFAULT_INSTANCE = new Config();

    public Config() {
    }

    public static Config getLocalInstance() {
        return LOCAL_INSTANCE;
    }
    public static Config getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Config getServerInstance() {
        return SERVER_INSTANCE;
    }

    static void updateLocal(Config config) {
        LOCAL_INSTANCE = config;
    }

    @Override
    public Config clone() {
        return ConfigManager.GSON.fromJson(ConfigManager.GSON.toJson(this), Config.class);
    }

    static void updateServer(Config config) {
        SERVER_INSTANCE = config;
    }

    @NestedOption(group = "modded")
    public GeneralStandUserMobSettings generalStandUserMobSettings;
    @NestedOption(group = "modded")
    public VanillaMCTweaks vanillaMinecraftTweaks;
    @NestedOption(group = "modded")
    public WorldGenSettings worldgenSettings;
    @NestedOption(group = "modded")
    public WanderingTraderSettings wanderingTraderSettings;
    @NestedOption(group = "modded")
    public BrushingLootSettings brushingLootSettings;
    @NestedOption(group = "modded")
    public ItemSettings itemSettings;
    @NestedOption(group = "modded")
    public NameTagSettings nameTagSettings;
    @NestedOption(group = "modded")
    public GriefSettings griefSettings;
    @NestedOption(group = "modded")
    public MiscSettings miscellaneousSettings;
    @NestedOption(group = "modded")
    public VampireSettings vampireSettings;
    @NestedOption(group = "modded")
    public SpinSettings spinSettings;
    @NestedOption(group = "modded")
    public PowersSettings powersSettings;
    @NestedOption(group = "modded")
    public StandLevelingSettings standLevelingSettings;
    @NestedOption(group = "modded")
    public GeneralStandSettings generalStandSettings;
    @NestedOption(group = "modded")
    public KillerQueenSettings killerQueenSettings;
    @NestedOption(group = "modded")
    public SoftAndWetSettings softAndWetSettings;
    @NestedOption(group = "modded")
    public MagiciansRedSettings magiciansRedSettings;
    @NestedOption(group = "modded")
    public JusticeSettings justiceSettings;
    @NestedOption(group = "modded")
    public CinderellaSettings cinderellaSettings;
    @NestedOption(group = "modded")
    public PearlJamSettings pearlJamSettings;
    @NestedOption(group = "modded")
    public PlanetWavesSettings PlanetWavesSettings;
    @NestedOption(group = "modded")
    public PurpleHazeSettings PurpleHazeSettings;
    @NestedOption(group = "modded")
    public AutumnLeavesSettings AutumnLeavesSettings;
    @NestedOption(group = "modded")
    public OzonBabySettings OzonBabySettings;
    @NestedOption(group = "modded")
    public LyinEyesSettings lyinEyesSettings;
    @NestedOption(group = "modded")
    public ManhattanTransferSettings manhattanTransferSettings;
    @NestedOption(group = "modded")
    public BlackSabbathSettings blackSabbathSettings;
    @NestedOption(group = "modded")
    public TwoHundredBalloonsSettings twoHundredBalloonsSettings;
    @NestedOption(group = "modded")
    public HeyYaSettings heyYaSettings;
    @NestedOption(group = "modded")
    public MandomSettings mandomSettings;
    @NestedOption(group = "modded")
    public SurvivorSettings survivorSettings;
    @NestedOption(group = "modded")
    public AchtungSettings achtungSettings;
    @NestedOption(group = "modded")
    public CenturyBoySettings centuryBoySettings;
    @NestedOption(group = "modded")
    public CaliforniaKingBedSettings californiaKingBedSettings;
    @NestedOption(group = "modded")
    public WalkingHeartSettings walkingHeartSettings;
    @NestedOption(group = "modded")
    public OasisSettings oasisSettings;
    @NestedOption(group = "modded")
    public WhiteAlbumSettings whiteAlbumSettings;
    @NestedOption(group = "modded")
    public RattSettings rattSettings;
    @NestedOption(group = "modded")
    public AnubisSettings anubisSettings;
    @NestedOption(group = "modded")
    public EmperorSettings emperorSettings;
    @NestedOption(group = "modded")
    public GreenDaySettings greenDaySettings;
    @NestedOption(group = "modded")
    public KingNothingSettings kingNothingSettings;
    @NestedOption(group = "modded")
    public D4CSettings d4cSettings;
    @NestedOption(group = "modded")
    public DiverDownSettings diverDownSettings;
    @NestedOption(group = "modded")
    public WhitesnakeSettings whitesnakeSettings;
    @NestedOption(group = "modded")
    public CMoonSettings cMoonSettings;
    @NestedOption(group = "modded")
    public HeavenPlanSettings heavenPlanSettings;
    @NestedOption(group = "modded")
    public SilverChariotSettings silverChariotSettings;
    @NestedOption(group = "modded")
    public GoldExperienceSettings goldExperienceSettings;
    @NestedOption(group = "modded")
    public KingCrimsonSettings kingCrimsonSettings;
    @NestedOption(group = "modded")
    public BadCompanySettings badCompanySettings;
    @NestedOption(group = "modded")
    public CatchTheRainbowSettings catchTheRainbowSettings;
    @NestedOption(group = "modded")
    public TheWorldSettings theWorldSettings;
    @NestedOption(group = "modded")
    public StarPlatinumSettings starPlatinumSettings;
    @NestedOption(group = "modded")
    public TimeStopSettings timeStopSettings;
    @NestedOption(group = "modded")
    public ExperimentalSettings experimentalSettings;

    public static class VanillaMCTweaks {
        @BooleanOption(group = "inherit", value = true)
        public Boolean mountingHorsesInCreativeTamesThem;
        @BooleanOption(group = "inherit", value = true)
        public Boolean fixModLoaderCreatedBugs;
        @BooleanOption(group = "inherit", value = true)
        public Boolean bufferServerDistance;
    }

    public static class GeneralStandUserMobSettings {

        @FloatOption(group = "inherit", value = 0.05F, min = 0, max = 1F)
        public Float worthyMobOdds;
        @FloatOption(group = "inherit", value = 0.005F, min = 0, max = 1F)
        public Float standUserOdds;
        @FloatOption(group = "inherit", value = 0.02F, min = 0, max = 1F)
        public Float standUserVillagerOdds;
        @FloatOption(group = "inherit", value = 0.15F, min = 0, max = 1F)
        public Float userAndWorthyBreedingOddsBonus;
        @IntOption(group = "inherit", value = 2, min = 0, max = 72000)
        public Integer multiplyAboveForVillagerBreeding;
        @BooleanOption(group = "inherit", value = true)
        public Boolean standUserMonstersDropMeteorite;
        @BooleanOption(group = "inherit", value = false)
        public Boolean bossMobsCanNaturallyHaveStands;
        @BooleanOption(group = "inherit", value = true)
        public Boolean standUserMobsTakePlayerDamageMultipliers;

        @FloatOption(group = "inherit", value = 10F, min = 0, max = 72000F)
        public Float percentOfZombieVillagersThatBecomeZombieAestheticians;
    }

    public static class ItemSettings {

        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer levelsToGetStand;
        @IntOption(group = "inherit", value = 1, min = 0, max = 72000)
        public Integer levelsToRerollStandWithArrow;
        @BooleanOption(group = "inherit", value = false)
        public Boolean canAwakenOtherPlayersWithArrows;
        @BooleanOption(group = "inherit", value = false)
        public Boolean standArrowsHideResults;
        @BooleanOption(group = "inherit", value = false)
        public Boolean nerfedGasolineSpread;
        @BooleanOption(group = "inherit", value = false)
        public Boolean classicGasoline;
        @BooleanOption(group = "inherit", value = false)
        public Boolean canThrowVisagesOntoOtherPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer switchStandDiscLength;
        @BooleanOption(group = "inherit", value = false)
        public Boolean standDiscsDropWithKeepGameRuleOff;
        @IntOption(group = "inherit", value = 1200, min = 0, max = 72000)
        public Integer locacacaEatingCooldowns;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer knifeDamageOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer knifeDamageOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer gunDamageOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer gunDamageOnPlayers;
        @FloatOption(group = "inherit", value = 28F, min = 0, max = 72000)
        public Float rifleDamage;
        @FloatOption(group = "inherit", value = 6.2F, min = 0, max = 72000)
        public Float coltDamage;
        @FloatOption(group = "inherit", value = 4.5F, min = 0, max = 72000)
        public Float snubnoseDamage;
        @FloatOption(group = "inherit", value = 5.5F, min = 0, max = 72000)
        public Float berettaDamage;
        @FloatOption(group = "inherit", value = 2.0F, min = 0, max = 72000)
        public Float tommyGunDamage;
        @IntOption(group = "inherit", value = 12, min = 0, max = 72000)
        public Integer maxKnivesInOneHit;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer gasolineExplosionDamage;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer matchDamage;
        @BooleanOption(group = "inherit", value = true)
        public Boolean noGlaiveDuringPunchRecharge;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer totemRange;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer totemDuration;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer doomImmunityDuration;
    }
    public static class WorldGenSettings {
        @IntOption(group = "inherit", value = 55, min = 0, max = 4096)
        public Integer cinderellaSpacing;
        @IntOption(group = "inherit", value = 54, min = 0, max = 4096)
        public Integer cinderellaSeparationMakeSmallerThanSpacing;
        @IntOption(group = "inherit", value = 1, min = 0, max = 150)
        public Integer cinderellaWeight;
        @IntOption(group = "inherit", value = 14, min = 0, max = 4096)
        public Integer meteoriteSpacing;
        @IntOption(group = "inherit", value = 12, min = 0, max = 4096)
        public Integer meteoriteSeparationMakeSmallerThanSpacing;
        @IntOption(group = "inherit", value = 1, min = 0, max = 150)
        public Integer meteoriteWeight;
        @BooleanOption(group = "inherit", value = true)
        public Boolean modifyStructureWeights;
    }
    public static class WanderingTraderSettings {
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 100)
        public Float beetleArrowTradeChance;
        @IntOption(group = "inherit", value = 10, min = 0, max = 64)
        public Integer beetleArrowCost;
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 100)
        public Float anubisTradeChance;
        @IntOption(group = "inherit", value = 20, min = 0, max = 64)
        public Integer anubisTradeCost;
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 100)
        public Float brokenArrowTradeChance;
        @IntOption(group = "inherit", value = 7, min = 0, max = 64)
        public Integer brokenArrowCost;
        @BooleanOption(group = "inherit",value = true)
        public Boolean brokenArrowsHaveStands;
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 100)
        public Float maskTradeChance;
        @IntOption(group = "inherit", value = 32, min = 0, max = 64)
        public Integer maskTradeCost;

    }

    public static class BrushingLootSettings {
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 100)
        public Float anubisChance;
        @FloatOption(group = "inherit", value = 0F, min = 0, max = 100)
        public Float anubisChanceDry;
        @FloatOption(group = "inherit", value = 0F, min = 0, max = 100)
        public Float beetleArrowChanceNotDry;
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 100)
        public Float beetleArrowChanceDry;
    }


    public static class MiscSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean generalDetectionGoThroughDoorsAndCorners;
        @BooleanOption(group = "inherit", value = true)
        public Boolean wallPassingHitboxes;
        @BooleanOption(group = "inherit", value = false)
        public Boolean wallPassingHitboxesOnBosses;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableWallWalking;
        @BooleanOption(group = "inherit", value = false)
        public Boolean disableBleedingAndBloodSplatters;
        @BooleanOption(group = "inherit", value = false)
        public Boolean banDirectionalBlockPlacingFailure;
        @BooleanOption(group = "inherit", value = false)
        public Boolean bleedRemovesStrength;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hexTwoSealsPotions;
        @BooleanOption(group = "inherit", value = true)
        public Boolean meleeSwapPenalty;
        @BooleanOption(group = "inherit", value = false)
        public Boolean summonPunch;
        @IntOption(group = "inherit", value = 5)
        public Integer summonPunchBonusCooldown;
        @BooleanOption(group = "inherit", value = false)
        public Boolean vampireUsesPotionEffectForNightVision;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer DivinationTableXPCost;
        @BooleanOption(group = "inherit", value = true)
        public Boolean adminsCanEditConfigIngame;
    }
    public static class VampireSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableStoneMask;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableBloodVampirizing;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableZombification;
        @BooleanOption(group = "inherit", value = true)
        public Boolean vampireLeveling;
        @IntOption(group = "inherit", value = 13, min = 0, max = 72000)
        public Integer vampireGuardPoints;
        @BooleanOption(group = "inherit", value = true)
        public Boolean mobsDropParts;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer sunDamageUnderwaterReach;
        @IntOption(group = "inherit", value = 150, min = 1, max = 72000)
        public Integer expPerVampLevelUp;
        @IntOption(group = "inherit", value = 150, min = 1, max = 72000)
        public Integer expTypeCapPerDay;
        @IntOption(group = "inherit", value = 24000, min = 1, max = 99999)
        public Integer expInterval;
        @FloatOption(group = "inherit", value = 0.75F, min = 0, max = 1F)
        public Float drownSpeedModifier;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer vampireAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer  vampireAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 3, min = 0, max = 72000)
        public Integer powerGuardDelayTicks;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierVampire;
        @FloatOption(group = "inherit", value = 0.4F, min = 0, max = 100F)
        public Float sunDamagePercentPerDamageTick;
        @FloatOption(group = "inherit", value = 0.15F, min = 0, max = 100F)
        public Float sunDamageSpeedMult;
        @BooleanOption(group = "inherit", value = false)
        public Boolean canSurviveInRain;
        @BooleanOption(group = "inherit", value = false)
        public Boolean vampireUsesInternalSaturation;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer diveAttackCooldown;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer spikeAttackCooldown;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer hairGrabCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer clutchCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer auraBlastCooldown;
        @IntOption(group = "inherit", value = 160, min = 0, max = 72000)
        public Integer deflectionCooldown;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer ripperEyesInterruptCooldown;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer flowerHealCooldown;
        @IntOption(group = "inherit", value = 240, min = 0, max = 72000)
        public Integer ripperEyesPartialCooldown;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer ripperEyesMaxCooldown;
        @IntOption(group = "inherit", value = 600, min = 0, max = 72000)
        public Integer bloodRegenCooldown;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer bloodSpeedCooldown;
        @BooleanOption(group = "inherit", value = true)
        public Boolean antiCheapShot;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableUVCounter;
    }
    public static class SpinSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableStandLeveling;
        @IntOption(group = "inherit", value = 100, min = 1, max = 72000)
        public Integer standExperienceNeededForLevelupMultiplier;
        @IntOption(group = "inherit", value = 0, min = 0, max = 72000)
        public Integer bonusStandDmgByMaxLevel;
    }
    public static class StandLevelingSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableStandLeveling;
        @IntOption(group = "inherit", value = 100, min = 1, max = 72000)
        public Integer standExperienceNeededForLevelupMultiplier;
        @IntOption(group = "inherit", value = 0, min = 0, max = 72000)
        public Integer bonusStandDmgByMaxLevel;
    }
    public static class PowersSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean powerSwitchingPenalty;
    }
    public static class GeneralStandSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean disableMeleeWhileStandActive;
        @IntOption(group = "inherit", value = 15, min = 0, max = 365)
        public Integer basePunchAngle;
        @BooleanOption(group = "inherit", value = true)
        public Boolean mobsInterruptSomeStandAttacks;
        @BooleanOption(group = "inherit", value = true)
        public Boolean standsInterruptSomeStandAttacks;
        @BooleanOption(group = "inherit", value = true)
        public Boolean playersInterruptSomeStandAttacks;
        @BooleanOption(group = "inherit", value = false)
        public Boolean spiritOutInterruption;
        @BooleanOption(group = "inherit", value = true)
        public Boolean barragesAreAlwaysInterruptable;
        @BooleanOption(group = "inherit", value = true)
        public Boolean barrageHasAreaOfEffect;
        @BooleanOption(group = "inherit", value = true)
        public Boolean barragesOnlyKillOnLastHit;
        @BooleanOption(group = "inherit", value = true)
        public Boolean barrageDeflectsArrows;
        @BooleanOption(group = "inherit", value = false)
        public Boolean standPunchesGoThroughDoorsAndCorners;
        @BooleanOption(group = "inherit", value = true)
        public Boolean standGrabRequiresTool;
        @IntOption(group = "inherit", value = 3, min = 0, max = 72000)
        public Integer standGuardDelayTicks;
        @IntOption(group = "inherit", value = 100, min = 1, max = 72000)
        public Integer standGuardMultiplier;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer standThrownObjectMultiplier;
        @IntOption(group = "inherit", value = 33, min = 0, max = 72000)
        public Integer standThrownEntityFallDamageImmmunityTicks;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer generalImpaleAttackMultiplier;
        @BooleanOption(group = "inherit", value = true)
        public Boolean crouchingStopsStandsFromMiningOres;
        @IntOption(group = "inherit", value = 29, min = 0, max = 72000)
        public Integer barrageWindup;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer kickBarrageWindup;
        @IntOption(group = "inherit", value = 27, min = 0, max = 72000)
        public Integer standPunchCooldown;
        @IntOption(group = "inherit", value = 37, min = 0, max = 72000)
        public Integer finalStandPunchInStringCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer finalPunchAndKickMinimumCooldown;
        @IntOption(group = "inherit", value = 35, min = 1, max = 72000)
        public Integer barrageRecoilCooldown;
        @IntOption(group = "inherit", value = 35, min = 1, max = 72000)
        public Integer kickBarrageRecoilCooldown;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer dashCooldown;
        @IntOption(group = "inherit", value = 160, min = 0, max = 72000)
        public Integer jumpingDashCooldown;
        @IntOption(group = "inherit", value = 280, min = 0, max = 72000)
        public Integer standJumpCooldown;
        @BooleanOption(group = "inherit", value = true)
        public Boolean standJumpAndDashShareCooldown;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer vaultingCooldown;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer impaleAttackCooldown;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer objectThrowCooldown;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer objectPocketCooldown;
        @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        public Integer mobThrowCooldown;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer mobThrowInterruptCooldown;
        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer mobThrowRecoilTicks;
        @IntOption(group = "inherit", value = 0, min = 0, max = 72000)
        public Integer mobNonPlayerThrowRecoilTicks;
        @IntOption(group = "inherit", value = 140, min = 0, max = 72000)
        public Integer mobThrowAttackCooldown;
        @BooleanOption(group = "inherit", value = true)
        public Boolean creativeModeRefreshesCooldowns;
        @BooleanOption(group = "inherit", value = true)
        public Boolean canRechargeCooldownsWhileDrowning;
    }
    public static class GriefSettings {

        @BooleanOption(group = "inherit", value = false)
        public Boolean doExtraGriefChecksForClaims;
        @BooleanOption(group = "inherit", value = false)
        public Boolean SuperBlockDestructionBarrageLaunching;
        @BooleanOption(group = "inherit", value = false)
        public Boolean SuperBlockDestructionBarragePunches;
    }
    public static class NameTagSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean renderNameTagOnPlayerVisages;
        @BooleanOption(group = "inherit", value = true)
        public Boolean renderNameTagOnCharacterVisages;
        @BooleanOption(group = "inherit", value = false)
        public Boolean renderActualCharactersNameUsingVisages;
        @BooleanOption(group = "inherit", value = false)
        public Boolean renderNameTagsInJusticeFog;
        @BooleanOption(group = "inherit", value = false)
        public Boolean renderNameTagsWhenJusticeMorphed;
        @BooleanOption(group = "inherit", value = true)
        public Boolean bypassAllNametagHidesInCreativeMode;
    }

    public static class KillerQueenSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableKillerQueen;
        @BooleanOption(group = "inherit", value = true)
        public Boolean sneakyKilling;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierKq;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierKq;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer killerQueenAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer killerQueenAttackMultOnMobs;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer killerQueenGuardPoints;
    	@BooleanOption(group = "inherit", value = true)
        public Boolean canUseBitesTheDustDayMode;
        @BooleanOption(group = "inherit", value = false)
        public Boolean bitesTheDustDayModeAffectGlobalTime;
    	@BooleanOption(group = "inherit", value = true)
        public Boolean blocksDestruction;
    	@FloatOption(group = "inherit", value = 4.25F, min = 0, max = 200F)
        public Float explosionDetonateMaxDamage;
        @FloatOption(group = "inherit", value = 3.75F, min = 0, max = 200F)
        public Float SheerHeartAttackMaxDamage;
        @FloatOption(group = "inherit", value = 2.5F, min = 0, max = 200F)
        public Float StrayCatAirBubblesDamage;
        @IntOption(group = "inherit", value = 95, min = 0, max = 72000)
        public Integer blockPlantCooldown;
        @IntOption(group = "inherit", value = 160, min = 0, max = 72000)
        public Integer bubbleShootCooldown;
        @IntOption(group = "inherit", value = 160, min = 0, max = 72000)
        public Integer itemPlantCooldown;
        @IntOption(group = "inherit", value = 210, min = 0, max = 72000)
        public Integer mobPlantCooldown;
    	@IntOption(group = "inherit", value = 11, min = 0, max = 72000)
        public Integer explosionActivationCooldown;
    	@IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer kickMinimumCooldown;
        @IntOption(group = "inherit", value = 240, min = 0, max = 72000)
        public Integer sheerHeartAttackCooldown;
        @IntOption(group = "inherit", value = 180, min = 0, max = 72000)
        public Integer sheerHeartAttackThrowExtraCooldown;
        @IntOption(group = "inherit", value = 12, min = 0, max = 72000)
        public Integer sheerHeartAttackMaxExplosions;
        @BooleanOption(group = "inherit", value = false)
        public Boolean sheerHeartAttackSeenUndeadAndArthropod;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer mobPlantDesintegrationDamage;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer mobPlantWindup;
        @BooleanOption(group = "inherit", value = true)
        public Boolean mobPlantHitkillPlayers;
        @BooleanOption(group = "inherit", value = false)
        public Boolean mobPlantHitkillMobs;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer maxAirBubbleTravelDistanceBeforePopping;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer airBubbleGuardIncrease;
        @IntOption(group = "inherit", value = 1200, min = 0, max = 72000)
        public Integer bitesTheDustPlantCooldown;
        @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        public Integer bitesTheDustCombatActivationCooldown;
        @IntOption(group = "inherit", value = 360, min = 0, max = 72000)
        public Integer bitesTheDustCombatCooldownBonus;
        @IntOption(group = "inherit", value = 13200, min = 0, max = 72000)
        public Integer bitesTheDustDayCooldownBonus;
        @FloatOption(group = "inherit", value = 21.5F, min = 0, max = 200F)
        public Float bitesTheDustCombatMobsDamage;
        @FloatOption(group = "inherit", value = 17.5F, min = 0, max = 200F)
        public Float bitesTheDustCombatPlayersDamage;
        @FloatOption(group = "inherit", value = 38.5F, min = 0, max = 200F)
        public Float bitesTheDustDayMobsDamage;
        @FloatOption(group = "inherit", value = 24.5F, min = 0, max = 200F)
        public Float bitesTheDustDayPlayersDamage;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer bitesTheDustCombatMinimunForFullBlow;
        @FloatOption(group = "inherit", value = 75, min = 0, max = 72000)
        public Float bitesTheDustRewindRange;
        @BooleanOption(group = "inherit", value = false)
        public Boolean bitesTheDustDayGlobalRewind;
        @IntOption(group = "inherit", value = 3, min = 0, max = 72000)
        public Integer maximunBiteTheDustCombatActivations;
    }
    
    public static class SoftAndWetSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableSoftAndWet;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer softAndWetAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer softAndWetAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer softAndWetShootingModePower;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer bubbleLaunchedObjectMultiplier;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer softAndWetGoBeyondPower;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer softAndWetGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierSoftAndWet;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierSoftAndWet;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer maxPlunderBubbleTravelDistanceBeforePopping;
        @BooleanOption(group = "inherit", value = true)
        public Boolean moistureWithStandGriefingTakesLiquidBlocks;
        @BooleanOption(group = "inherit", value = false)
        public Boolean moisturePoppingPlacesLiquidsInAir;
        @BooleanOption(group = "inherit", value = false)
        public Boolean frictionStopsJumping;
        @BooleanOption(group = "inherit", value = true)
        public Boolean directFrictionStopsJumping;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer frictionStealingDurationInTicks;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer playerFrictionStealingDurationInTicks;
        @BooleanOption(group = "inherit", value = true)
        public Boolean bossesCannotLoseFriction;
        @BooleanOption(group = "inherit", value = true)
        public Boolean bossesCannotLoseSight;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer ticksBetweenSightStealsOnSameMob;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer sightStealingDurationOnMobsInTicks;
        @IntOption(group = "inherit", value = 130, min = 0, max = 72000)
        public Integer sightStealingDurationOnPlayersInTicks;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer primaryPlunderBubbleLifespanInTicks;
        @IntOption(group = "inherit", value = 600, min = 0, max = 72000)
        public Integer itemBubbleLifespanInTicks;
        @FloatOption(group = "inherit", value = 1.0F, min = 0, max = 1000F)
        public Float sizeOfMobBubbleMobsStolen;
        @FloatOption(group = "inherit", value = 1.0F, min = 0, max = 1000F)
        public Float widthOfMobBubbleMobsStolen;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer maxExplosiveBubbleTravelDistanceBeforePopping;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer explosiveBubbleShootSpeedMultiplier;
        @IntOption(group = "inherit", value = 2499, min = 0, max = 72000)
        public Integer heatGainedPerShot;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer heatTickDownRate;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer heatTickDownPauseLength;
        @IntOption(group = "inherit", value = 700, min = 0, max = 72000)
        public Integer explosiveSpinMeterGainedPerShot;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer explosiveSpinMeterGainedPerHit;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer explosiveSpinMeterTickDownRate;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer explosiveSpinModeTickDownRate;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer goBeyondLifespanInTicks;
        @IntOption(group = "inherit", value = 26, min = 0, max = 72000)
        public Integer goBeyondTicksUntilItCanHit;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer waterShieldDurationInTicks;
        @IntOption(group = "inherit", value = 1, min = 0, max = 72000)
        public Integer woundPlugHealAmount;
        @IntOption(group = "inherit", value = 35, min = 1, max = 72000)
        public Integer bubbleBarrageRecoilCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer kickMinimumCooldown;
        @IntOption(group = "inherit", value = 240, min = 0, max = 72000)
        public Integer bubbleScaffoldingCooldown;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer waterShieldCooldown;
        @IntOption(group = "inherit", value = 1000, min = 0, max = 72000)
        public Integer woundPlugCooldown;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer waterShieldBucketCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer itemBubbleShotCooldown;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer itemBubblePopCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer itemBubblePopShotCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer basicBubbleShotCooldown;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer encasementBubbleCreateCooldown;

    }
    public static class MagiciansRedSettings {

        @BooleanOption(group = "inherit", value = true)
        public Boolean enableMagiciansRed;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer magicianAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer magicianAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer magiciansRedGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierMagiciansRed;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierMagiciansRed;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer standFireOnPlayersMult;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer standFireOnMobsMult;
        @IntOption(group = "inherit", value = 100, min = -1, max = 72000)
        public Integer maxMagiciansRedFlames;
        @IntOption(group = "inherit", value = 100, min = -1, max = 72000)
        public Integer maxMagiciansRedFlameDistance;
        @IntOption(group = "inherit", value = 1100, min = -1, max = 72000)
        public Integer magiciansRedFurnaceTicks;
        @BooleanOption(group = "inherit", value = false)
        public Boolean lifeTrackerManualPushing;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer magicianKickMinimumCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer snapFireAwayCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer igniteFireCooldown;
        @IntOption(group = "inherit", value = 27, min = 0, max = 72000)
        public Integer lashCooldown;
        @IntOption(group = "inherit", value = 37, min = 0, max = 72000)
        public Integer lastLashInStringCooldown;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer redBindFailOrMissCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer redBindManualReleaseCooldown;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer redBindDazeAttackCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer ankhSuccessCooldown;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer ankhConcealedCooldown;
        @IntOption(group = "inherit", value = 240, min = 0, max = 72000)
        public Integer ankhHiddenCooldown;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer ankhFailCooldown;
        @IntOption(group = "inherit", value = 600, min = 0, max = 72000)
        public Integer hurricaneSpecialCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer projectileBurnCooldown;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer flameCrashCooldown;
        @IntOption(group = "inherit", value = 29, min = 0, max = 72000)
        public Integer magiciansRedFireballsWindup;
        @IntOption(group = "inherit", value = 24, min = 0, max = 72000)
        public Integer magiciansRedFlamethrowerWindup;
    }

    public static class GreenDaySettings{
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableGreenDay;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer greenDayAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer greenDayAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer greenDayGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierGreenDay;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierGreenDay;
        @IntOption(group = "inherit", value = 1, min = 0, max = 72000)
        public Integer greenDayStitchHeal;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer gDStitchcooldown;
        @IntOption(group = "inherit", value = 7, min = 0, max = 72000)
        public Integer moldDefaultRange;
        @IntOption(group = "inherit", value = 75, min = 0, max = 72000)
        public Integer moldGrowthRate;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer moldMaxSize;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer moldSpreadCooldown;
        @IntOption(group = "inherit", value = 360, min = 0, max = 72000)
        public Integer moldSpreadForceCooldown;
        @IntOption(group = "inherit", value = 2, min = 0, max = 72000)
        public Integer playerMinFalldistance;
        @BooleanOption(group = "inherit", value = true)
        public Boolean eatingCancelsMold;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer moldDMGPlayersMultiplier;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer moldDMGMobsMultiplier;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer armThrowCooldown;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer armSpinDuration;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer armSpinCooldown;
    }

    public static class JusticeSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableJustice;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer corpseDamageMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer corpseDamageMultOnMobs;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer villagerCorpseProjectileResilienceDamageTaken;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer fogAndPilotRange;
        @IntOption(group = "inherit", value = 12, min = 0, max = 72000)
        public Integer maxCorpses;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer standUserMobMinionCount;
        @IntOption(group = "inherit", value = 90, min = 1, max = 72000)
        public Integer skeletonFireInterval;
        @BooleanOption(group = "inherit", value = true)
        public Boolean corpsesUseOwnerTeam;
        @BooleanOption(group = "inherit", value = true)
        public Boolean zombieCorpsesCanBeGivenItems;
        @BooleanOption(group = "inherit", value = true)
        public Boolean zombieCorpsesCanMineAndPlaceBlocksWithGivenItems;
        @FloatOption(group = "inherit", value = 0.83F, min = 0, max = 72000F)
        public Float phantomCorpseSpeed;
        @IntOption(group = "inherit", value = 600, min = 0, max = 72000)
        public Integer fogCloneCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer fogChainCooldown;
        @FloatOption(group = "inherit", value = 0.3F, min = 0, max = 72000F)
        public Float attackSpeedBuff;
        @FloatOption(group = "inherit", value = 0.3F, min = 0, max = 72000F)
        public Float miningSpeedBuff;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableFogBlockInventory;
    }
    public static class CinderellaSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableCinderella;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer cinderellaAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer cinderellaAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer defaceAttackCooldown;
        @IntOption(group = "inherit", value = 4, min = 0, max = 72000)
        public Integer levelCostLipstick;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer emeraldCostLipstick;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer levelCostGlassVisage;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer emeraldCostGlassVisage;
        @IntOption(group = "inherit", value = 7, min = 0, max = 72000)
        public Integer levelCostModificationVisage;
        @IntOption(group = "inherit", value = 7, min = 0, max = 72000)
        public Integer emeraldCostModificationVisage;
        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer levelCostCharacterVisage;
        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer emeraldCostCharacterVisage;
        @BooleanOption(group = "inherit", value = false)
        public Boolean enableJojoveinVisagesInShop;

    }

    public static class PearlJamSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enablePearlJam;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer palmReadCooldown;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer palmReadEffectDuration;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer foodEnergizeCooldown;
    }

    public static class PlanetWavesSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enablePlanetWaves;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer meteorshowerCooldown;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer bigmeteorCooldown;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer standtargetingCooldown;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer usertargetingCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer meteorTrackingPower;
        @BooleanOption(group = "inherit", value = false)
        public Boolean PWCanonMovesOnly;
        @BooleanOption(group = "inherit", value = false)
        public Boolean PWtrackingmessage;
        @BooleanOption(group = "inherit", value = false)
        public Boolean bigMeteorDropsNuggetsInWater;
    }
    public static class PurpleHazeSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enablePurpleHaze;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierPH;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierPH;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer PurpleHazeAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer PurpleHazeAttackMultOnMobs;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer PurpleHazeGuardPoints;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer DistortionCooldown;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer VirusSpitCooldown;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer DistortionModeChangeCooldown;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer StrangleCooldown;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer PodThrowCooldown;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer SalimoCooldown;
        @BooleanOption(group = "inherit", value = false)
        public Boolean ThirdPunchCapsuleBreak;
        @BooleanOption(group = "inherit", value = false)
        public Boolean forwardBarrageCanSteer;
        @BooleanOption(group = "inherit", value = false)
        public Boolean HazeMelts;
        @BooleanOption(group = "inherit", value = false)
        public Boolean CanonDistortion;
        @IntOption(group = "inherit", value = 5, min = 0, max = 30)
        public Integer SmokeRadius;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer SmokeExpansionTicks;
        @IntOption(group = "inherit", value = 800, min = 1, max = 72000)
        public Integer PodRechargeTime;

    }
    public static class AutumnLeavesSettings {
        @IntOption(group = "inherit", value = 4, min = 0, max = 72000)
        public Integer MaxCombo;
        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer CooldownAfterCombo;

    }
    public static class OzonBabySettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableOzonBaby;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer PressureRadius;
        @IntOption(group = "inherit", value = 2, min = 0, max = 72000)
        public Integer PressureIncreaseRate;
        @BooleanOption(group = "inherit", value = true)
        public Boolean BarrelsImplode;
    }
    public static class LyinEyesSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableLyinEyes;
        @FloatOption(group = "inherit", value = 25.0F, min = 0, max = 72000)
        public Float maxDetectionRange;
    }
    public static class HeyYaSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableHeyYa;
        @IntOption(group = "inherit", value = 35, min = 0, max = 72000)
        public Integer numberOfYapLines;
        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer numberOfEvilYapLines;
        @IntOption(group = "inherit", value = 8, min = 0, max = 72000)
        public Integer numberOfMiningYapLines;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer numberOfEvilMiningYapLines;
        @IntOption(group = "inherit", value = 4, min = 0, max = 72000)
        public Integer numberOfDangerYapLines;
        @IntOption(group = "inherit", value = 4, min = 0, max = 72000)
        public Integer numberOfEvilDangerYapLines;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer detectedOreLightDuration;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer oreDetectionRadius;
        @IntOption(group = "inherit", value = 35, min = 0, max = 72000)
        public Integer oreDetectionMaximum;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer oreDetectionCooldown;
        @IntOption(group = "inherit", value = 42, min = 0, max = 72000)
        public Integer yapCooldown;
    }
    public static class MandomSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableMandom;
        @BooleanOption(group = "inherit", value = false)
        public Boolean timeRewindOnlySavesAndLoadsOnPlayers;
        @IntOption(group = "inherit", value = 220, min = 0, max = 72000)
        public Integer timeRewindCooldownv2;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer timeRewindCooldownExtraCondition;
        @BooleanOption(group = "inherit", value = true)
        public Boolean timeRewindCooldownUsesServerLatency;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer chronoVisionRange;
        @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        public Integer timeRewindRange;
        @BooleanOption(group = "inherit", value = true)
        public Boolean timeRewindStopsSuffocation;
        @BooleanOption(group = "inherit", value = true)
        public Boolean timeRewindStopsDeviousStrategies;
    }
    public static class SurvivorSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableSurvivor;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer SummonSurvivorCooldownV2;
        @BooleanOption(group = "inherit", value = true)
        public Boolean SummonSurvivorCooldownCooldownUsesServerLatency;
        @BooleanOption(group = "inherit", value = false)
        public Boolean canonSurvivorHasNoRageCupid;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer rageCupidCooldown;
        @BooleanOption(group = "inherit", value = true)
        public Boolean rageCupidCooldownCooldownUsesServerLatency;
        @IntOption(group = "inherit", value = 6, min = 0, max = 72000)
        public Integer maxSurvivorsCount;
        @IntOption(group = "inherit", value = 140, min = 0, max = 72000)
        public Integer dryUpInNetherTicks;
        @IntOption(group = "inherit", value = 1200, min = 0, max = 72000)
        public Integer durationOfAggressiveAngerSetting;
        @FloatOption(group = "inherit", value = 1.2F, min = 0, max = 72000F)
        public Float speedMultiplierTowardsEnemy;
        @FloatOption(group = "inherit", value = 0.7F, min = 0, max = 72000F)
        public Float speedMultiplierAwayFromEnemy;
        @FloatOption(group = "inherit", value = 0.8F, min = 0, max = 72000F)
        public Float resilienceToNonMeleeAttacksWhenZapped;
        @FloatOption(group = "inherit", value = 1.2F, min = 0, max = 72000F)
        public Float buffToMeleeAttacksWhenZapped;
        @FloatOption(group = "inherit", value = 3.0F, min = 0, max = 72000F)
        public Float bonusDamageWhenPunching;
        @IntOption(group = "inherit", value = 8, min = 0, max = 72000)
        public Integer survivorRange;
        @IntOption(group = "inherit", value = 12, min = 0, max = 72000)
        public Integer survivorCupidRange;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer survivorCupidCreativeRange;
        @BooleanOption(group = "inherit", value = false)
        public Boolean canUseSurvivorOnBossesInSurvival;
    }

    public static class OasisSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableOasis;
    }

    public static class ManhattanTransferSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableManhattanTransfer;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer manhattanTransferMaxRange;
        @IntOption(group = "inherit", value = 4, min = 1, max = 5)
        public Integer getAutoSpeed;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer manhattanDashCooldown;
        @BooleanOption(group = "inherit", value = false)
        public Boolean canOtherMobsLoadManhattanTransfer;
        @FloatOption(group = "inherit", value = 16F, min = 0F, max = 72000F)
        public Float manhattanAutoShootingRange;
    }
    public static class BlackSabbathSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableBlackSabbath;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer fingerBiteCooldown;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer lighterWitnessRange;
        @BooleanOption(group = "inherit", value = false)
        public Boolean uvCanDamageStand;
    }
    public static class TwoHundredBalloonsSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableTwoHundredBalloons;
    }
    public static class CenturyBoySettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableCenturyBoy;
        @BooleanOption(group = "inherit", value = false)
        public Boolean CBHasDurability;
        @BooleanOption(group = "inherit", value = false)
        public Boolean CBCancelsOnHurt;
        @IntOption(group = "inherit", value = 100, min = 1, max = 100000)
        public Integer CBDurability;
        @BooleanOption(group = "inherit", value = false)
        public Boolean CBchangesFOV;
        @BooleanOption(group = "inherit", value = true)
        public Boolean CBCanMoveCamera;
        @BooleanOption(group = "inherit", value = false)
        public Boolean oldKnockbackStance;
        @BooleanOption(group = "inherit", value = false)
        public Boolean buffedGroundStance;
        @BooleanOption(group = "inherit", value = true)
        public Boolean antiStallSetting;
        @BooleanOption(group = "inherit", value = false)
        public Boolean useOldStallSytem;
        @IntOption(group = "inherit", min = 0, max = 10000000, value = 80)
        public Integer invincibilityCooldown;
        @BooleanOption(group = "inherit", value = true)
        public Boolean minesWithBestTool;
    }

    public static class CaliforniaKingBedSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableCKB;
        @IntOption(group = "inherit", value = 160, min = 0, max = 72000)
        public Integer doNotHurtMeBaseCD;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer doNotHurtMeRewindCD;
        @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        public Integer postPunishDelay;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer chessMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer chessMultOnPlayers;
    }

    public static class WhiteAlbumSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableWhiteAlbum;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer whiteAlbumAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer whiteAlbumAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer whiteAlbumGuardPoints;
        @FloatOption(group = "inherit", value = 1.2F, min = 0F, max = 100F)
        public Float mobGuardDamageMultiplierv2;
        @FloatOption(group = "inherit", value = 0.5F, min = 0F, max = 100F)
        public Float playerGuardDamageMultiplierv2;
        @FloatOption(group = "inherit", value = 0.7F, min = 0F, max = 100F)
        public Float playerGuardDamageMultiplierMobs;
        @FloatOption(group = "inherit", value = 0.07F, min = 0F, max = 100F)
        public Float sunArmorDamage;
        @FloatOption(group = "inherit", value = 0.0115F, min = 0F, max = 100F)
        public Float whiteAlbumAccelerationAmountv3;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer whiteAlbumMaxAccelerationv2;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer whiteAlbumEnemyAcceleration;
        @IntOption(group = "inherit", value = 4, min = 0, max = 50)
        public Integer blockFreezeRadius;
        @BooleanOption(group = "inherit", value = true)
        public Boolean freezesSurfaceWater;
        @BooleanOption(group = "inherit", value = false)
        public Boolean freezesGrassv2;
        @BooleanOption(group = "inherit", value = true)
        public Boolean freezesSnow;
        @FloatOption(group = "inherit", value = 0.15F, min = 0, max = 72000F)
        public Float miningSpeedBuffWhite;
        @FloatOption(group = "inherit", value = 0.20F, min = 0, max = 72000F)
        public Float bonusPlayerDMGWhitev2;
        @FloatOption(group = "inherit", value = 0.20F, min = 0, max = 72000F)
        public Float bonusMobDMGWhite;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierWhiteAlbum;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierWhiteAlbum;
        @IntOption(group = "inherit", value = 800, min = 0, max = 72000)
        public Integer gentlyWeepsCooldown;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer twisterCooldownv2;
        @IntOption(group = "inherit", value = 240, min = 0, max = 72000)
        public Integer freezeBlocksCooldown;
        @IntOption(group = "inherit", value = 110, min = 0, max = 72000)
        public Integer iceWallCooldown;
        @IntOption(group = "inherit", value = 140, min = 0, max = 72000)
        public Integer twisterLifespan;
        @IntOption(group = "inherit", value = 260, min = 0, max = 72000)
        public Integer gentlyWeepsLifespanv2;
        @IntOption(group = "inherit", value = 340, min = 0, max = 72000)
        public Integer gentlyWeepsAttachedAddon;
        @BooleanOption(group = "inherit", value = true)
        public Boolean whiteAlbumPunches;
    }
    public static class WalkingHeartSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableWalkingHeart;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableCornerCutting;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer walkingHeartAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer walkingHeartAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 24, min = 0, max = 72000)
        public Integer walkingHeartCooldownPerHit;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer walkingHeartCooldownBase;
        @IntOption(group = "inherit", value = 6, min = -1, max = 72000)
        public Integer walkingHeartMaxHits;
        @BooleanOption(group = "inherit", value = false)
        public Boolean fallProtectionOnRelease;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer spikeDiveAttackCooldown;
        @IntOption(group = "inherit", value = 170, min = 0, max = 72000)
        public Integer spikePullCooldownv2;
    }

    public static class RattSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableRatt;
        @IntOption(group = "inherit", value = 25, min = 0, max = 100)
        public Integer rattSafetyTicks;
        @FloatOption(group = "inherit", value = 1F, min = 0F, max = 100F)
        public Float rattAttackBonusOnMobs;
        @FloatOption(group = "inherit", value = 2.5F, min = 0F, max = 100F)
        public Float rattAttackBonusOnBosses;
        @IntOption(group = "inherit", value = 30, min = 0, max = 100)
        public Integer rattMaxDespawnRange;
        @IntOption(group = "inherit", value = 30, min = 0, max = 100)
        public Integer rattChargePerHit;
        @IntOption(group = "inherit", value = 2, min = 0, max = 72000)
        public Integer rattManualChargeRate;
        @IntOption(group = "inherit", value = 150, min = 0, max = 72000)
        public Integer rattLeapCooldown;
        @FloatOption(group = "inherit", value = 1.12F, min = 0, max = 100)
        public Float rattLeapStrength;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableRattBlockMelt;
    }

    public static class AchtungSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableAchtungBaby;
        @BooleanOption(group = "inherit", value = false)
        public Boolean invisibilityPotionAsWell;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hidesArmor;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hidesElytra;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hidesHeldItems;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hidesShotProjectiles;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hidesPlacedBlocks;
        @BooleanOption(group = "inherit", value = true)
        public Boolean revealLocationWhenDamaging;
        @BooleanOption(group = "inherit", value = false)
        public Boolean revealLocationWhenHurt;
        @BooleanOption(group = "inherit", value = true)
        public Boolean revealLocationWhenFinishedEating;
        @IntOption(group = "inherit", value = 139, min = 0, max = 72000)
        public Integer invisiBurstCooldown;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer invisiBurstCooldownMobs;
        @BooleanOption(group = "inherit", value = true)
        public Boolean invisiBurstCooldownUsesServerLatency;
        @IntOption(group = "inherit", value = 280, min = 0, max = 72000)
        public Integer invisiBurstDuration;
        @FloatOption(group = "inherit", value = 4F, min = 0, max = 200F)
        public Float invisiBurstRange;
        @FloatOption(group = "inherit", value = 2F, min = 0, max = 200F)
        public Float invisiBurstCrouchRange;
        @IntOption(group = "inherit", value = 4, min = 0, max = 72000)
        public Integer invisiBurstBlockRange;
        @BooleanOption(group = "inherit", value = true)
        public Boolean invisiBurstAlertsMobs;
    }


    public static class AnubisSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableAnubis;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer anubisAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer anubisAttackMultOnMobs;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer anubisGuardPoints;
        @IntOption(group = "inherit", value = 260, min = 0, max = 72000)
        public Integer anubisBackflipCooldown;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer anubisMaxMemory;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableSpecialRaids;
    }

    public static class EmperorSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableEmperor;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer emperorShootingModePower;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer heatTickDownRate;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer bulletShootSpeedMultiplier;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer emperorBulletRange;
        @IntOption(group = "inherit", value = 150, min = 0, max = 72000)
        public Integer tripleShotHeat;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer singleShotHeat;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer singleShotCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer tripleShotCooldown;
        @IntOption(group = "inherit", value = 1000, min = 0, max = 72000)
        public Integer maxShootTicks;
        @IntOption(group = "inherit", value = 6, min = 0, max = 72000)
        public Integer emperorBulletDamage;
    }

    public static class KingNothingSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableKingNothing;
        @FloatOption(group = "inherit", value = 64F)
        public Float mobTrackingRange;
        @FloatOption(group = "inherit", value = 32F)
        public Float blockTrackingRangev2;
        @FloatOption(group = "inherit", value = 20.35F)
        public Float miningRangeReduction;
        @FloatOption(group = "inherit", value = 37.5F)
        public Float xRayRangeReduction;
        @FloatOption(group = "inherit", value = 64F, min = -1F)
        public Float playerTrackingRange;
        @IntOption(group = "inherit", value = 2, min = 1)
        public Integer kingNothingParticleSpawnInterval;
        @BooleanOption(group = "inherit", value = true)
        public Boolean spawnPhaseGrabParticles;
        @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        public Integer kingNothingPhaseAttackCd;
        @BooleanOption(group = "inherit", value = true)
        public Boolean kingNothingDynamicPhaseAttackCd;
        @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        public Integer kingNothingPhaseMineCd;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer kingNothingPhasePlaceCd;
    }

    public static class D4CSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableD4c;
        @IntOption(group = "inherit", value = 1, min = 0, max = 3)
        public Integer dropMode;
        @IntOption(group = "inherit", value = 7, min = 0, max = 72000)
        public Integer cloneLimit;
        @IntOption(group = "inherit", value = 25, min = 0, max = 72000)
        public Integer d4cSelectionSizev2;
        @IntOption(group = "inherit", value = 2000, min = 0, max = 72000)
        public Integer d4cSelectionVolume;
        @IntOption(group = "inherit", value = 3, min = 0, max = 72000)
        public Integer maxMiningRegions;
        @IntOption(group = "inherit", value = 75, min = 0, max = 72000)
        public Integer maxCommandPoints;
        @IntOption(group = "inherit", value = 25, min = 0, max = 72000)
        public Integer summonCost;
        @FloatOption(group = "inherit", value = 0.02F, min = 0.0F, max = 1.0F)
        public Float chanceForFatClone;
        @BooleanOption(group = "inherit", value = false)
        public Boolean whiteListModdedMobs;
        @BooleanOption(group = "inherit", value = true)
        public Boolean blacklistHighHealthMobs;
        @BooleanOption(group = "inherit", value = false)
        public Boolean minionsKeepArmor;
        @FloatOption(group = "inherit", value = 0.015F, min = 0.0F, max = 1.0F)
        public Float chanceToEncounterPlayer;
        @FloatOption(group = "inherit", value = 0.035F, min = 0.0F, max = 1.0F)
        public Float chanceToEncounterNewAnimal;
        @FloatOption(group = "inherit", value = 0.25F, min = 0.0F, max = 1.0F)
        public Float chanceForAltStands;
        @FloatOption(group = "inherit", value = 0.015F, min = 0.0F, max = 1.0F)
        public Float chanceForAltMobs;
        @FloatOption(group = "inherit", value = 0.08F, min = 0.0F, max = 1.0F)
        public Float chanceForMergeLoot;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer worldBorderRadius;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer worldBorderRadiusExpanded;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer worldBorderPerExp;
        @IntOption(group = "inherit", value = 3, min = 0, max = 72000)
        public Integer totalWorlds;
        @BooleanOption(group = "inherit", value = true)
        public Boolean preloadWorlds;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer d4cAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer d4cAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer d4cGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierD4c;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierD4c;
    }
    public static class GoldExperienceSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableGoldExperience;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierGoldExperience;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierGoldExperience;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer goldExperienceAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer goldExperienceAttackMultOnMobs;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer goldExperienceGuardPoints;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer goldExperienceCooldownDNA;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer goldExperienceCooldownAnimal;
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer goldExperienceCooldownHeal;
        @IntOption(group = "inherit", value = 18, min = 0, max = 72000)
        public Integer goldExperienceCooldownLifeSensorv2;
        @IntOption(group = "inherit", value = 600, min = 0, max = 72000)
        public Integer goldExperienceCooldownItemImbue;
        @IntOption(group = "inherit", value = 600, min = 0, max = 72000)
        public Integer goldExperienceCooldownLifePunch;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer goldExperienceCooldownLifePunchCancel;
        @IntOption(group = "inherit", value = 240, min = 0, max = 72000)
        public Integer goldExperienceCooldownLifePunchBonemeal;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer goldExperienceCooldownVine;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer goldExperienceCooldownTree;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer goldExperienceCooldownBramble;
        @IntOption(group = "inherit", value = 280, min = 0, max = 72000)
        public Integer goldExperienceCooldownBush;
        @FloatOption(group = "inherit", value = 1, min = 0, max = 20)
        public Float initialHealBurst;
        @IntOption(group = "inherit", value = 7, min = 0, max = 72000)
        public Integer treeMaxHeight;
        @FloatOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Float lifeSenseRange;
        @FloatOption(group = "inherit", value = 150, min = 0, max = 72000)
        public Float lifeSenseImbueRange;
        @IntOption(group = "inherit", value = 8, min = 0, max = 72000)
        public Integer brambleAmount;
        @IntOption(group = "inherit", value = 30, min = 1, max = 72000)
        public Integer resolveTypeCapPerDay;
        @IntOption(group = "inherit", value = 24000, min = 1, max = 99999)
        public Integer resolveInterval;
        @IntOption(group = "inherit", value = 60, min = -1, max = 72000)
        public Integer maxRequiemTime;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableInfiniteDeath;
    }
    public static class BadCompanySettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableBadCompany;
    }
    public static class KingCrimsonSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableKingCrimson;
        @BooleanOption(group = "inherit", value = false)
        public Boolean enableSkippingCooldowns;
        @BooleanOption(group = "inherit", value = false)
        public Boolean enableEpitaphPreSkip;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierKingCrimson;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierKingCrimson;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer kingCrimsonAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer kingCrimsonAttackMultOnMobs;
        @BooleanOption(group = "inherit", value = true)
        public Boolean predictIdles;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer vaultingCooldown;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer kingCrimsonGuardPoints;
        @IntOption(group = "inherit", value = 38, min = 0, max = 72000)
        public Integer timeSkipRange;
        @IntOption(group = "inherit", value = 180, min = 0, max = 72000)
        public Integer timeSkipCooldown;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer epitaphCooldown;
        @IntOption(group = "inherit", value = 90, min = 0, max = 72000)
        public Integer epitaphDuration;
        @IntOption(group = "inherit", value = 220, min = 1, max = 72000)
        public Integer timeEraseDuration;
        @IntOption(group = "inherit", value = 800, min = 0, max = 72000)
        public Integer timeEraseMinimumCooldown;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer additionalCooldownPerSecondsUsed2;
        @IntOption(group = "inherit", value = 1300, min = 0, max = 72000)
        public Integer additionalCooldownFromPlayerRunning;
        @BooleanOption(group = "inherit", value = true)
        public Boolean cooldownSplit;
        @BooleanOption(group = "inherit", value = false)
        public Boolean enableDaySkip;
        @BooleanOption(group = "inherit", value = true)
        public Boolean epitaphInterrupt;
        @BooleanOption(group = "inherit", value = true)
        public Boolean blocksCancelEpitaph2;
        @BooleanOption(group = "inherit", value = false)
        public Boolean freeTimeSkip;
        @BooleanOption(group = "inherit", value = true)
        public Boolean skipPastDeath;
        @BooleanOption(group = "inherit", value = true)
        public Boolean postTESoften;
        @BooleanOption(group = "inherit", value = true)
        public Boolean nerfedTEDamage;
        @BooleanOption(group = "inherit", value = true)
        public Boolean nerfedPVPRunning;
    }
    public static class TheWorldSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableTheWorld;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer theWorldAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer theWorldAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer theWorldGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierTheWorld;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierTheWorld;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer oxygenTankAdditionalTicks;
        @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        public Integer assaultCooldownv2;
        @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        public Integer assaultInterruptCooldown;
    }

    public static class StarPlatinumSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableStarPlatinum;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer starPlatinumAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer starPlatinumAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer starPlatinumGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierStarPlatinum;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierStarPlatinum;
        @IntOption(group = "inherit", value = 160, min = 0, max = 72000)
        public Integer guardianCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer starFingerCooldown;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer starFingerLeapCooldown;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer blitzAttackCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer starFingerInterruptCooldown;
    }
    public static class DiverDownSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableDiverDown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer diverDownAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer diverDownAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer diverDownGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierDiverDown;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierDiverDown;
        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer maxTrapsDiverDown;
        @IntOption(group = "inherit", value = 2, min = 0, max = 72000)
        public Integer oreDetectionRange;
        @IntOption(group = "inherit", value = 13, min = 0, max = 72000)
        public Integer maxPilotRange;
        @BooleanOption(group = "inherit", value = true)
        public Boolean clearDisguiseOnHit;
        @IntOption(group = "inherit", value = 0, min = 0, max = 72000)
        public Integer legSpeedBoost;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer armAttackBoost;
        @IntOption(group = "inherit", value = 35, min = 0, max = 72000)
        public Integer armMineBoost;
        @BooleanOption(group = "inherit", value = false)
        public Boolean advancedClearEffect;
        @IntOption(group = "inherit", value = 0, min = 0, max = 5)
        public Integer potionStrengthBoost;
        @BooleanOption(group = "inherit", value = false)
        public Boolean disableBlockDisassembly;
        @IntOption(group = "inherit", value = 180, min = 0, max = 72000)
        public Integer diverZipCooldown;
        @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
        public Integer kickTrapCooldown;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer diveCooldown;
    }

    public static class HeavenPlanSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean disableCursedBoneCraft;
        @BooleanOption(group = "inherit", value = false)
        public Boolean disableFirstPart;
        @BooleanOption(group = "inherit", value = false)
        public Boolean disableSecondPart;
        @IntOption(group = "inherit", value = 1750, min = 0, max = 30000)
        public Integer evolutionPointMinDistance;
        @IntOption(group = "inherit", value = 2000, min = 0, max = 30000)
        public Integer evolutionPointMaxDistance;
        @IntOption(group = "inherit", value = 36, min = 2, max = 100000)
        public Integer cursedBoneSoulsRequired;
    }

    public static class CMoonSettings {
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer cMoonVehicleFlightCooldown;
        @IntOption(group = "inherit", value = 30, min = 0, max = 72000)
        public Integer cMoonVehicleFlightExhaustedCooldown;
        @FloatOption(group = "inherit", value = 3.0F, min = 0.01F, max = 600.0F)
        public Float cMoonGravityFieldRechargeRate;
        @FloatOption(group = "inherit", value = 1.0F, min = 0.01F, max = 100.0F)
        public Float cMoonVehicleFlightDrainMultiplier;
        @FloatOption(group = "inherit", value = 0.29F, min = 0.01F, max = 2.0F)
        public Float cMoonVehicleFlightSpeed;
        @IntOption(group = "inherit", value = 600, min = 1, max = 12000)
        public Integer cMoonGravityFieldDurationTicks;
        @FloatOption(group = "inherit", value = 30.0F, min = 1.0F, max = 64.0F)
        public Float cMoonGravityFieldRadius;
        @BooleanOption(group = "inherit", value = true)
        public Boolean cMoonGravityFieldAffectsItems;
        @BooleanOption(group = "inherit", value = true)
        public Boolean cMoonGravityFieldAffectsFallingBlocks;
        @IntOption(group = "inherit", value = 3, min = 1, max = 20)
        public Integer cMoonGravityFieldCooldownMultiplier;
        @IntOption(group = "inherit", value = 600, min = 0, max = 240000)
        public Integer cMoonGravityFieldMinCooldownTicks;
        @IntOption(group = "inherit", value = 300, min = 1, max = 24000)
        public Integer cMoonGravityFieldBurstCooldownTicks;
        @IntOption(group = "inherit", value = 300, min = 1, max = 2400)
        public Integer cMoonGravityFieldInterruptedCooldownTicks;
        @FloatOption(group = "inherit", value = 0.0F, min = 0.0F, max = 1.0F)
        public Float cMoonGravityMovementPlayerSlowdown;
        @FloatOption(group = "inherit", value = 0.0F, min = 0.0F, max = 1.0F)
        public Float cMoonGravityMovementPilotSlowdown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 1000)
        public Integer cMoonAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 1000)
        public Integer cMoonAttackMultOnMobs;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableCMoon;
        @BooleanOption(group = "inherit", value = false)
        public Boolean cMoonArrowMainPool;
        @BooleanOption(group = "inherit", value = false)
        public Boolean whitesnakeArrowMainPool;
        @IntOption(group = "inherit", value = 20, min = 0, max = 1000)
        public Integer cMoonGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 1000)
        public Integer cMoonMiningSpeedPercent;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer cMoonMiningTier;
        @IntOption(group = "inherit", value = 30, min = 1, max = 128)
        public Integer cMoonPilotRange;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer cMoonCooldownsSurfaceTicks;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer cMoonCooldownsTrapTicks;
        @IntOption(group = "inherit", value = 140, min = 0, max = 72000)
        public Integer cMoonCooldownsLaunchTicks;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer cMoonCooldownsPilotLaunchTicks;
        @IntOption(group = "inherit", value = 140, min = 0, max = 72000)
        public Integer cMoonCooldownsDodgeTicks;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer cMoonCooldownsLeapTicks;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer cMoonCooldownsGravityFlipTicks;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer cMoonCooldownsDashTicks;
        @IntOption(group = "inherit", value = 160, min = 0, max = 72000)
        public Integer cMoonCooldownsJumpDashTicks;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer cMoonCooldownsInversionRecoveryTicks;
        @IntOption(group = "inherit", value = 35, min = 1, max = 72000)
        public Integer cMoonCooldownsBarrageRecoveryTicks;
        @IntOption(group = "inherit", value = 27, min = 0, max = 72000)
        public Integer cMoonCooldownsPunchTicks;
        @IntOption(group = "inherit", value = 37, min = 0, max = 72000)
        public Integer cMoonCooldownsComboFinisherTicks;
        @StringOption(group = "inherit", value = "")
        public String cMoonAdditionalDistortionBlocks;
        @BooleanOption(group = "inherit", value = true)
        public Boolean cMoonDistortionIncludesOres;
        @BooleanOption(group = "inherit", value = false)
        public Boolean cMoonDistortionRequiresPickaxe;
    }

    public static class WhitesnakeSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableWhitesnake;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer whitesnakeAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer whitesnakeAttackMultOnMobs;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer whitesnakeGuardPoints;
        @BooleanOption(group = "inherit", value = false)
        public Boolean whitesnakeNameChangingText;
        @BooleanOption(group = "inherit", value = false)
        public Boolean discStealDealsDamage;
        @IntOption(group = "inherit", value = 600, min = 0, max = 72000)
        public Integer timeSparkCooldown;
        @BooleanOption(group = "inherit", value = true)
        public Boolean standDiscStealEnabled;
        @BooleanOption(group = "inherit", value = true)
        public Boolean memoryDiscStealEnabled;
        @BooleanOption(group = "inherit", value = false)
        public Boolean sightDiscStealEnabled;
        @BooleanOption(group = "inherit", value = false)
        public Boolean hearingDiscStealEnabled;
        @IntOption(group = "inherit", value = 3, min = 0, max = 3)
        public Integer hallucinationAllowsDiscSteal;
        @BooleanOption(group = "inherit", value = true)
        public Boolean stealDiscWhenLowHealth;
        @BooleanOption(group = "inherit", value = false)
        public Boolean stealPlayerDiscs;
        @IntOption(group = "inherit", value = 1, min = 1, max = 2)
        public Integer ejectType;
        @BooleanOption(group = "inherit", value = true)
        public Boolean discSealing;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer standDiscSealTime;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer memoryDiscSealTime;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer sightDiscSealTime;
        @IntOption(group = "inherit", value = 180, min = 0, max = 72000)
        public Integer hearingDiscSealTime;
        @IntOption(group = "inherit", value = 30, min = 0, max = 100)
        public Integer discSealHallucinationMultiplierPerLevel;
        @BooleanOption(group = "inherit", value = false)
        public Boolean hallucinationAppliesMelting;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hideHallucinationParticles;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hallucinationHidesEffects;
        @IntOption(group = "inherit", value = 400, min = 1, max = 72000)
        public Integer hallucinatoryAcidStageUpTime;
        @IntOption(group = "inherit", value = 600, min = 20, max = 72000)
        public Integer hallucinatoryAcidDespawnTime;
        @BooleanOption(group = "inherit", value = true)
        public Boolean acidTossAlwaysExpires;
        @FloatOption(group = "inherit", value = 1.0F, min = 0.0F, max = 64.0F)
        public Float hallucinatoryAcidEffectRange;
        @FloatOption(group = "inherit", value = 20.0F, min = 0.0F, max = 256.0F)
        public Float hallucinatoryAcidDespawnPauseRange;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hallucinatoryAcidDripsCreateBlocks;
        @BooleanOption(group = "inherit", value = true)
        public Boolean waterWashesAwayAcid;
        @BooleanOption(group = "inherit", value = false)
        public Boolean acidGriefing;
        @FloatOption(group = "inherit", value = 0.5F, min = 0.0F, max = 100.0F)
        public Float acidDissolveSpeed;
        @FloatOption(group = "inherit", value = 5.0F, min = 0.0F, max = 1000.0F)
        public Float explosiveDiscDamage;
        @IntOption(group = "inherit", value = 20, min = 1, max = 72000)
        public Integer controlModeRange;
        @IntOption(group = "inherit", value = 30, min = 1, max = 72000)
        public Integer controlModeVerticalRange;
        @IntOption(group = "inherit", value = 50, min = 1, max = 72000)
        public Integer meltingModeHoverDuration;
    }

    public static class SilverChariotSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableSilverChariot;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer silverChariotAttackMultOnMobs;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer silverChariotAttackMultOnPlayers;
        @IntOption(group = "inherit", value = 15, min = 0, max = 72000)
        public Integer silverChariotGuardPoints;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer miningSpeedMultiplierSilverChariot;
        @IntOption(group = "inherit", value = 0, min = 0, max = 4)
        public Integer getMiningTierSilverChariot;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer silverChariotMinimumCooldownCrouchAttack;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer silverChariotCooldownVaultRebound;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer silverChariotArmourShedStandSealTime;

        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer silverChariotRemoteControlRange;
        @BooleanOption(group = "inherit", value = true)
        public Boolean silverChariotControlModeEntityRendering;

        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer cooldownStatueCuttingSC;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer cooldownSlabCuttingSC;

        // Rapier shot
        @IntOption(group = "inherit", value = 400, min = 0, max = 72000)
        public Integer cooldownRapierShotSC;
        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer cooldownRapierShotInterruptSC;
        // @BooleanOption(group = "inherit", value = true)
        // public Boolean silverChariotRapierShotNoAttackDuringCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer rapierShotSpeedMultiplierSC;
        @FloatOption(group = "inherit", value = 10F, min = 0F, max = 1000.0F)
        public Float rapierShotBaseDamagePlayersSC;
        @FloatOption(group = "inherit", value = 20F, min = 0F, max = 1000.0F)
        public Float rapierShotBaseDamageMobsSC;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer rapierShotDamageMultiplierPlayersSC;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer rapierShotDamageMultiplierMobsSC;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer rapierShotPlatformLifeSpan;

        // Rapier spin
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer cooldownRapierSpinSC;
        @IntOption(group = "inherit", value = 15, min = 1, max = 72000)
        public Integer rapierSpinTicksBetweenDamageSC;
        @FloatOption(group = "inherit", value = 0.5F, min = 0F, max = 1000.0F)
        public Float rapierSpinBaseDamagePlayersSC;
        @FloatOption(group = "inherit", value = 2.5F, min = 0F, max = 1000.0F)
        public Float rapierSpinBaseDamageMobsSC;
        @FloatOption(group = "inherit", value = 1.2F, min = 0F, max = 1000.0F)
        public Float rapierSpinBaseKnockbackSC;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer rapierSpinDamageMultiplierPlayersSC;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer rapierSpinDamageMultiplierMobsSC;
        // @IntOption(group = "inherit", value = 70, min = 0, max = 72000)
        // public Integer rapierSpinDurationSC;

        // Rapier slash
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer cooldownRapierSlashSC;
        @FloatOption(group = "inherit", value = 1F, min = 0F, max = 1000F)
        public Float rapierSlashBaseDamagePlayersSC;
        @FloatOption(group = "inherit", value = 4F, min = 0F, max = 1000F)
        public Float rapierSlashBaseDamageMobsSC;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer rapierSlashDamageMultiplierPlayersSC;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer rapierSlashDamageMultiplierMobsSC;

        @IntOption(group = "inherit", value = 20, min = 0, max = 72000)
        public Integer cooldownSelfGrabSC;
        @IntOption(group = "inherit", value = 50, min = 1, max = 72000)
        public Integer selfCarryModeMaxHoverChargeSC;
        @IntOption(group = "inherit", value = 1, min = 1, max = 72000)
        public Integer selfCarryModeHoverRechargeRateSC;

        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer cooldownSelfThrowSC;

        @FloatOption(group = "inherit", value = 2.1F, min = 0, max = 72000F)
        public Float basePlayerDMGArmSummonSC;
        @FloatOption(group = "inherit", value = 6.0F, min = 0, max = 72000F)
        public Float baseMobDMGArmSummonSC;
        @IntOption(group = "inherit", value = 13, min = 0, max = 72000)
        public Integer attackMaxTicksArmSummonSC;

        // Debugging, please do not remove it yet, I will remove it later
        /*
        @FloatOption(group = "inherit", value = 1.5F, min = 0.01F, max = 10F)
        public Float controlModeVelocityUnarmouredModifier;
        @FloatOption(group = "inherit", value = 0.5F, min = 0.01F, max = 10F)
        public Float controlModeVelocityModifier;
        @FloatOption(group = "inherit", value = 0.67F, min = 0.01F, max = 10F)
        public Float controlModeVelocityModifierX;
        @FloatOption(group = "inherit", value = 0.4F, min = 0.01F, max = 10F)
        public Float controlModeVelocityModifierY;
        @FloatOption(group = "inherit", value = 0.67F, min = 0.01F, max = 10F)
        public Float controlModeVelocityModifierZ;

        @FloatOption(group = "inherit", value = 1F, min = -10F, max = 10F)
        public Float selfThrowMagModifierX;
        @FloatOption(group = "inherit", value = 1F, min = -10F, max = 10F)
        public Float selfThrowMagModifierY;
        @FloatOption(group = "inherit", value = 1F, min = -10F, max = 10F)
        public Float selfThrowMagModifierZ;

        @FloatOption(group = "inherit", value = 1F, min = -10F, max = 10F)
        public Float swordProjScaleX;
        @FloatOption(group = "inherit", value = 1F, min = -10F, max = 10F)
        public Float swordProjScaleY;
        @FloatOption(group = "inherit", value = 1F, min = -10F, max = 10F)
        public Float swordProjScaleZ;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer silverChariotCooldownSelfThrowRebound;
        @IntOption(group = "inherit", value = 10, min = 0, max = 72000)
        public Integer silverChariotCooldownControlModeToggle;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer silverChariotCooldownArmorShed;
        @BooleanOption(group = "inherit", value = true)
        public Boolean silverChariotNoAttackWhileRapierShotIsOnCooldown;
        @FloatOption(group = "inherit", value = 10F, min = 0F, max = 1000.0F)
        public Float offhandWeaponAttackBaseDamagePlayersSC;
        @FloatOption(group = "inherit", value = 20F, min = 0F, max = 1000.0F)
        public Float offhandWeaponAttackBaseDamageMobsSC;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer offhandWeaponAttackDamageMultiplierPlayersSC;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer offhandWeaponAttackDamageMultiplierMobsSC;


        @FloatOption(group = "inherit", value = 0.85F, min = 0.01F, max = 10F)
        public Float cooldownArmouredModifierPunchSC;
        @FloatOption(group = "inherit", value = 0.7F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierPunchSC;
        @FloatOption(group = "inherit", value = 0.85F, min = 0.01F, max = 10F)
        public Float cooldownArmouredModifierLastPunchSC;
        @FloatOption(group = "inherit", value = 0.7F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierLastPunchSC;
        @FloatOption(group = "inherit", value = 0.9F, min = 0.01F, max = 10F)
        public Float cooldownArmouredModifierBarrageChargeSC;
        @FloatOption(group = "inherit", value = 0.8F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierBarrageChargeSC;
        @FloatOption(group = "inherit", value = 0.9F, min = 0.01F, max = 10F)
        public Float cooldownArmouredModifierBarrageRecoilSC;
        @FloatOption(group = "inherit", value = 0.8F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierBarrageRecoilSC;
        @FloatOption(group = "inherit", value = 0.9F, min = 0.01F, max = 10F)
        public Float barrageDamageModifierSC;
        @FloatOption(group = "inherit", value = 0.9F, min = 0.01F, max = 10F)
        public Float punchDamageModifierSC;
        @FloatOption(group = "inherit", value = 1.0F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierSneakAttackSC;

        @FloatOption(group = "inherit", value = 0.85F, min = 0.01F, max = 10F)
        public Float cooldownArmouredModifierPunchSC;
        @FloatOption(group = "inherit", value = 0.7F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierPunchSC;
        @FloatOption(group = "inherit", value = 0.85F, min = 0.01F, max = 10F)
        public Float cooldownArmouredModifierLastPunchSC;
        @FloatOption(group = "inherit", value = 0.7F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierLastPunchSC;
        @FloatOption(group = "inherit", value = 0.9F, min = 0.01F, max = 10F)
        public Float cooldownArmouredModifierBarrageChargeSC;
        @FloatOption(group = "inherit", value = 0.8F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierBarrageChargeSC;
        @FloatOption(group = "inherit", value = 0.9F, min = 0.01F, max = 10F)
        public Float cooldownArmouredModifierBarrageRecoilSC;
        @FloatOption(group = "inherit", value = 0.8F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierBarrageRecoilSC;

        @FloatOption(group = "inherit", value = 0.9F, min = 0.01F, max = 10F)
        public Float barrageDamageModifierSC;
        @FloatOption(group = "inherit", value = 0.9F, min = 0.01F, max = 10F)
        public Float punchDamageModifierSC;
        @FloatOption(group = "inherit", value = 1.0F, min = 0.01F, max = 10F)
        public Float cooldownUnarmouredModifierSneakAttackSC;
        */
    }

    public static class CatchTheRainbowSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableCatchTheRainbow;
        @BooleanOption(group = "inherit", value = false)
        public Boolean catchTheRainbowCanAlwaysUse;
        @BooleanOption(group = "inherit", value = true)
        public Boolean catchTheRainbowEatingCancelsRainWalk;
        @IntOption(group = "inherit", value = 1000, min = 0, max = 72000)
        public Integer catchTheRainbowLifeClutchCooldown;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer catchTheRainbowRainMendCooldown;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer catchTheRainbowBarrierCooldown;
        @IntOption(group = "inherit", value = 120, min = 0, max = 72000)
        public Integer catchTheRainbowArmThrowCooldown;
        @IntOption(group = "inherit", value = 40, min = 0, max = 72000)
        public Integer catchTheRainbowArmReturnCooldown;
        @IntOption(group = "inherit", value = 180, min = 0, max = 72000)
        public Integer catchTheRainbowFullDodgeCooldown;
    }

    public static class TimeStopSettings {
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer maxTimeStopTicksStarPlatinum;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer maxTimeStopTicksTheWorld;
        @IntOption(group = "inherit", value = 80, min = 0, max = 72000)
        public Integer maxTWChargeBonusTicks;
        @IntOption(group = "inherit", value = 0, min = 0, max = 72000)
        public Integer maxSPChargeBonusTicks;
        @IntOption(group = "inherit", value = 66, min = 0, max = 100)
        public Integer reducedTSDamageDealt;
        @BooleanOption(group = "inherit", value = true)
        public Boolean maxSPBypassesReduction;
        @BooleanOption(group = "inherit", value = false)
        public Boolean maxTWBypassesReduction;
        @IntOption(group = "inherit", value = 20, min = 1, max = 72000)
        public Integer impulseTimeStopLength;
        @IntOption(group = "inherit", value = 2, min = 1, max = 72000)
        public Integer rateOfChargingTimeStop;
        @IntOption(group = "inherit", value = 200, min = 0, max = 72000)
        public Integer timeStopMinimumCooldown;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer additionalCooldownPerSecondsUsed;
        @IntOption(group = "inherit", value = 300, min = 0, max = 72000)
        public Integer timeStopBonusActionsCooldown;
        @IntOption(group = "inherit", value = 220, min = 0, max = 72000)
        public Integer timeStopInterruptedCooldownv2;
        @IntOption(group = "inherit", value = 60, min = 0, max = 72000)
        public Integer timeStopInterruptedCooldownMobs;
        @BooleanOption(group = "inherit", value = true)
        public Boolean timeStopIsAlwaysInterruptable;
        @BooleanOption(group = "inherit", value = false)
        public Boolean preventsBreathing;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableHovering;
        @BooleanOption(group = "inherit", value = false)
        public Boolean enableCarryingWhileHovering;
        @BooleanOption(group = "inherit", value = true)
        public Boolean mobsTeleportInsteadOfStoppingTime;
        @BooleanOption(group = "inherit", value = true)
        public Boolean wardenMovesInStoppedTime;
        @IntOption(group = "inherit", value = 30, min = 0, max = 100)
        public Integer playerDamageCapHealthPercent;
        @BooleanOption(group = "inherit", value = true)
        public Boolean creativeModeInfiniteTimeStop;
        @IntOption(group = "inherit", value = 70, min = -1, max = 72000)
        public Integer blockRangeNegativeOneIsInfinite;
        @BooleanOption(group = "inherit", value = true)
        public Boolean usePreciseMath;
        @IntOption(group = "inherit", value = 20, min = 0, max = 100)
        public Integer postTSiframes;
        @BooleanOption(group = "inherit", value = true)
        public Boolean postTSSoften;
        @BooleanOption(group = "inherit", value = true)
        public Boolean postTSCancel;
        @IntOption(group = "inherit", value = 20, min = 0, max = 100)
        public Integer timestopLeapCooldown;
        @BooleanOption(group = "inherit", value = true)
        public Boolean timestopCancelsFood;
        @BooleanOption(group = "inherit", value = true)
        public Boolean timestopCancelsGuns;
    }

    public static class ExperimentalSettings {
        @IntOption(group = "inherit", value = 16)
        public Integer summonPunchTime;
    }
}
