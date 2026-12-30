package net.hydra.jojomod.util.config;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.util.config.annotation.*;

@Groups({
        "toggles",
        "vanilla",
        "added_vanilla",
        "modded"
})

public class ClientConfig implements Cloneable {
    private static ClientConfig LOCAL_INSTANCE = new ClientConfig();
    private static ClientConfig DEFAULT_INSTANCE = new ClientConfig();

    public static ClientConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    @Override
    public ClientConfig clone() {
        return ConfigManager.GSON.fromJson(ConfigManager.GSON.toJson(this), ClientConfig.class);
    }



    @CommentedOption(comment = "FILE FORM OF ANUBIS MEMORIES, SCROLL DOWN")
    @Hidden
    @NestedOption(group = "modded")
    public ClientConfig.AnubisMemories anubisMemories;

    @CommentedOption(comment = "FILE FORM OF BAD COMPANY FORMATIONS, SCROLL DOWN")
    @Hidden
    @NestedOption(group = "modded")
    public ClientConfig.BadCompanyFormations badCompanyFormations;

    @CommentedOption(comment = "FILE FORM OF GREEN DAY'S ALLY LIST, SCROLL DOWN")
    @Hidden
    @NestedOption(group = "modded")
    public ClientConfig.GreenDayAllyList greenDayAllyList;

    @CommentedOption(comment = "THE ACTUAL SETTINGS")
    @NestedOption(group = "modded")
    public ClientConfig.GeneralSettings generalSettings;
    @BooleanOption(group = "inherit", value = true)
    public Boolean pressingAbilityKeysSummonsStands;
    @BooleanOption(group = "inherit", value = false)
    public Boolean enablePickyIconRendering;
    @BooleanOption(group = "inherit", value = false)
    public Boolean useOldKeybindIndicatorv2;
    @BooleanOption(group = "inherit", value = true)
    public Boolean previewNextMoveUnlock;
    @BooleanOption(group = "inherit", value = false)
    public Boolean previewAllFutureMoveUnlocks;
    @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
    public Integer maxMirrorRendersAtOnceSetToZeroToDisable;
    @BooleanOption(group = "inherit", value = false)
    public Boolean mirrorFlipsRendering;
    @BooleanOption(group = "inherit", value = false)
    public Boolean renderGasSplatterOverlay;
    @BooleanOption(group = "inherit", value = true)
    public Boolean vampireOSTChange;
    @BooleanOption(group = "inherit", value = true)
    public Boolean showCreativeTextOnWorthinessArrow;
    @IntOption(group = "inherit", value = 190)
    public Integer justiceFogBrightness;
    @BooleanOption(group = "inherit", value = true)
    public Boolean renderJusticeHandsWhilePiloting;
    @BooleanOption(group = "inherit", value = true)
    public Boolean renderArmorOnPlayerCloneAbilities;
    @BooleanOption(group = "inherit", value = true)
    public Boolean blinkWithCamo;
    @BooleanOption(group = "inherit", value = true)
    public Boolean magiciansRedTexturesMakeItEmmissive;
    @BooleanOption(group = "inherit", value = false)
    public Boolean magiciansRedLashesMakeItEmmissive;
    @BooleanOption(group = "inherit", value = true)
    public Boolean magiciansRedRenderOnFireInFirstPerson;
    @BooleanOption(group = "inherit", value = true)
    public Boolean mandomRewindShowsVisualEffectsToNonMandomUsers;
    @BooleanOption(group = "inherit", value = true)
    public Boolean mandomRewindAttemptsToSkipInterpolation;
    @BooleanOption(group = "inherit", value = false)
    public Boolean tuskPressingSneakSwapsModes;
    @BooleanOption(group = "inherit", value = true)
    public Boolean cMoonAutoTargetSound;
    @BooleanOption(group = "inherit", value = false)
    public Boolean renderCMoonShaders;

    @FloatOption(group = "inherit", value = 0.44F, min = 0, max = 1)
    public Float invisibleBlockDepthF;
    @IntOption(group = "inherit", value = 50, min = 0, max = 72000)
    public Integer invisibleBlocksDistanceAwaySeenI;


    @BooleanOption(group = "inherit", value = true)
    public Boolean abilityIconHudIsAnimated;
    @IntOption(group = "inherit", value = 174, min = 0, max = 72000)
    public Integer abilityIconHudX;
    @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
    public Integer abilityIconHudY;
    @IntOption(group = "inherit", value = -3, min = -16, max = 72000)
    public Integer abilityKeybindIconHudX;
    @IntOption(group = "inherit", value = 17, min = -16, max = 72000)
    public Integer abilityKeybindIconHudY;

    @BooleanOption(group = "inherit", value = true)
    public Boolean enableBowlerHatRender;

    @BooleanOption(group = "inherit", value = true)
    public Boolean enableRoadRollerRender;

    @NestedOption(group = "modded")
    public ClientConfig.ConfigSettings configSettings;
    @NestedOption(group = "modded")
    public ClientConfig.ParticleSettings particleSettings;
    @NestedOption(group = "modded")
    public ClientConfig.OpacitySettings opacitySettings;
    @NestedOption(group = "modded")
    public ClientConfig.DynamicSettings dynamicSettings;
    @NestedOption(group = "modded")
    public ClientConfig.VanillaMCTweaks vanillaMinecraftTweaks;
    @NestedOption(group = "modded")
    public ClientConfig.AnubisSettings anubisSettings;
    @NestedOption(group = "modded")
    public ClientConfig.TimeStopSettings timeStopSettings;
    @NestedOption(group = "modded")
    public ClientConfig.KillerQueenSettings killerQueenSettings;
    @NestedOption(group = "modded")
    public ClientConfig.PurpleHazeSettings purpleHazeSettings;
    @NestedOption(group = "modded")
    public ClientConfig.WhitesnakeSettings whitesnakeSettings;
    @NestedOption(group = "modded")
    public ClientConfig.DiverDownSettings diverDownSettings;
    @NestedOption(group = "modded")
    public ClientConfig.GoldExperienceSettings goldExperienceSettings;
    @NestedOption(group = "modded")
    public ClientConfig.SilverChariotSettings silverChariotSettings;
    @NestedOption(group = "modded")
    public ClientConfig.LyinEyesSettings lyinEyesSettings;
    @NestedOption(group = "modded")
    public ClientConfig.CatchTheRainbowSettings catchTheRainbowSettings;
    @NestedOption(group = "modded")
    public ClientConfig.KingNothingSettings kingNothingSettings;
  /*  @NestedOption(group = "modded")
    public ClientConfig.StandTweakSettings standTweakSettings; */



    public ClientConfig() {
    }
    public static class GeneralSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean onlyStandUsersCanSeeStands;
        @BooleanOption(group = "inherit", value = true)
        public Boolean advancedEpitaphShader;
        @BooleanOption(group = "inherit", value = true)
        public Boolean epitaphScreenEffect;
        @BooleanOption(group = "inherit", value = false)
        public Boolean epitaphSeePresentEntitiesAndParticles;
        @BooleanOption(group = "inherit", value = false)
        public Boolean alternateEpitaph;
        @BooleanOption(group = "inherit", value = false)
        public Boolean timeEraseRedProjections;
        @BooleanOption(group = "inherit", value = true)
        public Boolean timeEraseBlocks;
        @BooleanOption(group = "inherit", value = false)
        public Boolean canSeeFatedSelf;
        @FloatOption(group = "inherit", value = 0.6F, min = 0, max = 1)
        public Float timeSkipOpacity;
        @FloatOption(group = "inherit", value = 0.6F, min = 0, max = 1)
        public Float bitesTheDustOpacity;
        @FloatOption(group = "inherit", value = 0.7F, min = 0, max = 1)
        public Float hazeFieldOpacity;
        @BooleanOption(group = "inherit", value = false)
        public Boolean standShowName;
        @BooleanOption(group = "inherit", value = false)
        public Boolean sniperBulletLandingSound;
        @BooleanOption(group = "inherit", value = false)
        public Boolean snubnoseBulletLandingSound;
        @BooleanOption(group = "inherit", value = false)
        public Boolean tommyGunBulletLandingSound;
        @BooleanOption(group = "inherit", value = false)
        public Boolean coltBulletLandingSound;
        @BooleanOption(group = "inherit", value = false)
        public Boolean berettaBulletLandingSound;

    }
    public static class ConfigSettings {

        @CommentedOption(comment = "Offset of the Config Button (stand arrow button) in X coordinates")
        @IntOption(group = "inherit", value = 0, min = -1024, max = 1024)
        public Integer configButtonOffsetX;

        @CommentedOption(comment = "Offset of the Config Button (stand arrow button) in Y coordinates")
        @IntOption(group = "inherit", value = 0, min = -1024, max = 1024)
        public Integer configButtonOffsetY;

        @CommentedOption(comment = "Should Roundabout render the Config Button (stand arrow button) on the main menu?")
        @BooleanOption(group = "inherit", value = true)
        public Boolean shouldShowConfigButton;
    }

    public static ClientConfig getLocalInstance() {
        return LOCAL_INSTANCE;
    }

    static void updateLocal(ClientConfig config) {
        LOCAL_INSTANCE = config;
    }

    public static class ParticleSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean renderJusticeParticlesInFirstPerson;
        @BooleanOption(group = "inherit", value = false)
        public Boolean renderJusticeParticlesWhilePilotingInFirstPerson;
        @IntOption(group = "inherit", value = 5, min = 0, max = 72000)
        public Integer justiceFogParticlesPerTick;
        @IntOption(group = "inherit", value = 3, min = 0, max = 72000)
        public Integer justiceSkinFlameParticlesPerTick;
        @IntOption(group = "inherit", value = 3, min = 0, max = 72000)
        public Integer cfhTicksPerFlameParticle;
        @IntOption(group = "inherit", value = 1, min = 0, max = 72000)
        public Integer bodyBagHoldingParticlesPerFiveTicks;
        @FloatOption(group = "inherit", value = 0.01F, min = 0, max = 1)
        public Float magiciansRedFirestormEmbersRate;
        @BooleanOption(group = "inherit", value = true)
        public Boolean meteorsEmitParticles;
        @FloatOption(group = "inherit", value = 0.46F, min = 0, max = 10)
        public Float punchImpactSize;
        @FloatOption(group = "inherit", value = 0.82F, min = 0, max = 1)
        public Float punchImpactOpacity;
    }

    public static class OpacitySettings {
        @FloatOption(group = "inherit", value = 100, min = 0, max = 100)
        public Float opacityOfStand;
        @FloatOption(group = "inherit", value = 100, min = 0, max = 100)
        public Float opacityWhileAttacking;
        @FloatOption(group = "inherit", value = 100, min = 0, max = 100)
        public Float opacityOfOthers;
        @FloatOption(group = "inherit", value = 0.5F, min = 0, max = 1)
        public Float opacityOfPlayerBarrageArms;
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 1)
        public Float opacityOfPlayerStandArms;

    }
    public static class DynamicSettings {
        @IntOption(group = "inherit", value = 1, min = 1, max = 8)
        public Integer SoftAndWetCurrentlySelectedBubble;
        @BooleanOption(group = "inherit",value = false)
        public Boolean rattFiringMode;
        @BooleanOption(group = "inherit", value = false)
        public Boolean hideGUI;
        @BooleanOption(group = "inherit", value = true)
        public Boolean vampireVisionMode;
        @IntOption(group = "inherit", value = 1, min = 1, max = 8)
        public Integer currentPowerInventoryTab;
        @IntOption(group = "inherit", value = 10, min = 0, max = 15)
        public Integer killerQueenCurrentBombConfig;
        @IntOption(group = "inherit", value = 1, min = 0, max = 2)
        public Integer killerQueenCurrentBombSize;
        @IntOption(group = "inherit", value = 1, min = 1, max = 8)
        public Integer goldExperienceCurrentAnimal;
        @IntOption(group = "inherit", value = 0, min = 0, max = 1)
        public Integer silverChariotSwordProjectileType;
        @IntOption(group = "inherit", value = 0, min = 0, max = 255)
        public Integer spinThrowConfig;
    }
    public static class VanillaMCTweaks {
        @BooleanOption(group = "inherit", value = true)
        public Boolean namedSBRHorseSkins;
        @BooleanOption(group = "inherit", value = false)
        public Boolean onlyStandUsersCanSeeVanillaGhostMobs;
        @BooleanOption(group = "inherit", value = true)
        public Boolean disableObviousExperimentalWarning;
    }
    public static class TimeStopSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean timeStopFreezesScreen;
        @BooleanOption(group = "inherit", value = true)
        public Boolean tsStandsSeeTSTeleportAndDontFreeze;
        @BooleanOption(group = "inherit", value = true)
        public Boolean advancedTimeStopShader;
        @BooleanOption(group = "inherit", value = true)
        public Boolean simpleTimeStopShader;
    }
    public static class PurpleHazeSettings {
    	@BooleanOption(group = "inherit", value = false)
        public Boolean disablePHazeOverlayAnimation;
    }
    public static class KillerQueenSettings {
    	@BooleanOption(group = "inherit", value = true)
        public Boolean bombOverlayHideOnF1;
        @BooleanOption(group = "inherit", value = true)
        public Boolean bombConfigFastToggle;
        @BooleanOption(group = "inherit", value = true)
        public Boolean itemToolsProtection;
    }
    public static class WhitesnakeSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean forceThirdPersonInControlMode;
        @BooleanOption(group = "inherit", value = true)
        public Boolean hallucinationIndicator;
    }
    public static class DiverDownSettings {
        @BooleanOption(group = "inherit", value = true)
        public Boolean customDiverDownWorkbench;
        @BooleanOption(group = "inherit", value = false)
        public Boolean forceThirdPersonInGroundDive;
    }
    public static class GoldExperienceSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean showRTZSkyboxUser;
    }
    public static class SilverChariotSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean silverChariotForceThirdPersonInControlMode;
        // @BooleanOption(group = "inherit", value = true)
        // public Boolean silverChariotControlModeVisualEffectLostSight;
        @BooleanOption(group = "inherit", value = true)
        public Boolean silverChariotRenderAfterimages;
        @IntOption(group = "inherit", value = 4, min = 2, max = 10)
        public Integer silverChariotAfterimagesMaxAmount;
        @IntOption(group = "inherit", value = 5, min = 1, max = 20)
        public Integer silverChariotTickIntervalBetweenAfterimage;
        @BooleanOption(group = "inherit", value = false)
        public Boolean shouldRenderAfterimagesWhileUserInFirstPersonSC;
        @FloatOption(group = "inherit", value = 0.9F, min = 0F, max = 10F)
        public Float silverChariotAfterimageBaseSpeed;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer silverChariotAfterimageSpeedMultiplier;
        // @BooleanOption(group = "inherit", value = true)
        // public Boolean forceLeftMainArmPart5SkinArmSummonModeSC;
        @BooleanOption(group = "inherit", value = true)
        public Boolean enableUnarmouredOscillations;
        @FloatOption(group = "inherit", value = 0.2F, min = 0F, max = 10F)
        public Float silverChariotUnarmouredBaseOscillationSpeed;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer silverChariotUnarmouredOscillationSpeedMultiplier;
        @FloatOption(group = "inherit", value = 0.2F, min = 0F, max = 10F)
        public Float silverChariotAfterimageBaseOscillationSpeed;
        @IntOption(group = "inherit", value = 100, min = 0, max = 72000)
        public Integer silverChariotAfterimageOscillationSpeedMultiplier;
        @BooleanOption(group = "inherit", value = false)
        public Boolean shouldAlwaysRenderItemInOffhandSC;

        // Debugging, please do not remove it yet, I will remove it later

        @FloatOption(group = "inherit", value = 1.0F, min = -360F, max = 360F)
        public Float swordScaleX;
        @FloatOption(group = "inherit", value = 1.0F, min = -360F, max = 360F)
        public Float swordScaleY;
        @FloatOption(group = "inherit", value = 1.0F, min = -360F, max = 360F)
        public Float swordScaleZ;

        @FloatOption(group = "inherit", value = 180.0F, min = -360F, max = 360F)
        public Float swordRotateX;
        @FloatOption(group = "inherit", value = 180.0F, min = -360F, max = 360F)
        public Float swordRotateY;
        @FloatOption(group = "inherit", value = 0.0F, min = -360F, max = 360F)
        public Float swordRotateZ;

        @FloatOption(group = "inherit", value = 1F, min = -360F, max = 360F)
        public Float swordTranslateX;
        @FloatOption(group = "inherit", value = 0.4F, min = -360F, max = 360F)
        public Float swordTranslateY;
        @FloatOption(group = "inherit", value = -1.3F, min = -360F, max = 360F)
        public Float swordTranslateZ;

        @FloatOption(group = "inherit", value = 1F, min = -360F, max = 360F)
        public Float leftScaleX;
        @FloatOption(group = "inherit", value = 1F, min = -360F, max = 360F)
        public Float leftScaleY;
        @FloatOption(group = "inherit", value = 1F, min = -360F, max = 360F)
        public Float leftScaleZ;

        @FloatOption(group = "inherit", value = 0F, min = -360F, max = 360F)
        public Float leftTranslateX;
        @FloatOption(group = "inherit", value = 0F, min = -360F, max = 360F)
        public Float leftTranslateY;
        @FloatOption(group = "inherit", value = 0F, min = -360F, max = 360F)
        public Float leftTranslateZ;
    }
    public static class LyinEyesSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean spinMapInsteadOfArrow;
        @BooleanOption(group = "inherit", value = false)
        public Boolean scoleciphobiaMode;
        @BooleanOption(group = "inherit", value = false)
        public Boolean scoleciphobiaModeUsing;
        @BooleanOption(group = "inherit", value = true)
        public Boolean liyingEyesColorBlindMode;
        @FloatOption(group = "inherit", value = 0.7F, min = 0, max = 1)
        public Float highlightSize;
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 1)
        public Float nematodeOpacity;
        @FloatOption(group = "inherit", value = 1F, min = 0, max = 1)
        public Float mapOpacity;
    }
    public static class CatchTheRainbowSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean catchTheRainbowAlternateRainWalk;
    }
    public static class KingNothingSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean trackingConfigFastToggle;
    }
    public static class AnubisSettings {
        @BooleanOption(group = "inherit", value = false)
        public Boolean anubisPogoCounter;
    }
    public static class AnubisMemories {
        @StringOption(group = "inherit", value = "")
        public String mem1;
        @StringOption(group = "inherit", value = "")
        public String mem2;
        @StringOption(group = "inherit", value = "")
        public String mem3;
        @StringOption(group = "inherit", value = "")
        public String mem4;
        @StringOption(group = "inherit", value = "")
        public String mem5;
        @StringOption(group = "inherit", value = "")
        public String mem6;
        @StringOption(group = "inherit", value = "")
        public String mem7;
        @StringOption(group = "inherit", value = "")
        public String mem8;

        public void     saveToMemory(int index, String id) {
            switch (index) {
                case 1 -> mem1 = id;
                case 2 -> mem2 = id;
                case 3 -> mem3 = id;
                case 4 -> mem4 = id;
                case 5 -> mem5 = id;
                case 6 -> mem6 = id;
                case 7 -> mem7 = id;
                case 8 -> mem8 = id;
                default -> Roundabout.LOGGER.warn("Invalid Memory Save Id " + index);
            }
        }
        public String getFromMemory(int index) {
            if (index > 0 && index < 9) {
                return switch (index) {
                    case 1 -> mem1;
                    case 2 -> mem2;
                    case 3 -> mem3;
                    case 4 -> mem4;
                    case 5 -> mem5;
                    case 6 -> mem6;
                    case 7 -> mem7;
                    case 8 -> mem8;
                    default -> mem1;
                };
            } else {
                Roundabout.LOGGER.warn("Invalid Memory Load Id " + index);
                return "";
            }
        }
    }
    public static class GreenDayAllyList {
        @StringOption(group = "inherit", value = "")
        public String AllyListUUIDS;
        public void saveToMemory(String id) {
            AllyListUUIDS  = id;
        }
        public String getFromMemory() {
            return AllyListUUIDS;
        }
    }

    public static class BadCompanyFormations {
        @StringOption(group = "inherit", value = "")
        public String formation1;
        @StringOption(group = "inherit", value = "")
        public String formation2;
        @StringOption(group = "inherit", value = "")
        public String formation3;
        @StringOption(group = "inherit", value = "")
        public String formation4;

        public void saveToMemory(int index, String id) {
            switch (index) {
                case 1 -> formation1 = id;
                case 2 -> formation2 = id;
                case 3 -> formation3 = id;
                case 4 -> formation4 = id;
                default -> Roundabout.LOGGER.warn("Invalid Formation save Id " + index);
            }
        }
        public String getFromMemory(int index) {
            if (index > 0 && index < 5) {
                return switch (index) {
                    case 1 -> formation1;
                    case 2 -> formation2;
                    case 3 -> formation3;
                    case 4 -> formation4;
                    default -> formation1;
                };
            } else {
                Roundabout.LOGGER.warn("Invalid Formation Load Id " + index);
                return "";
            }
        }
    }

    //CommentedOption(comment = "Should use the hue shift shader to symbolize being in an alternate world?")
}
