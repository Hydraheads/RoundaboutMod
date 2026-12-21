package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.block.*;
import net.hydra.jojomod.client.*;
import net.hydra.jojomod.client.hud.StandHudRender;
import net.hydra.jojomod.client.models.layers.animations.SilverChariotArmSummonFirstPersonAnimations;
import net.hydra.jojomod.client.models.layers.anubis.AnubisAnimations;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.SilverChariotMountEntity;
import net.hydra.jojomod.entity.UnburnableProjectile;
import net.hydra.jojomod.entity.projectile.SilverChariotSwordProjectile;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.SilverChariotEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewPunchingStand;
import net.hydra.jojomod.util.*;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PowersSilverChariot extends NewPunchingStand {

    public int bonusLeapCount = -1;
    public int spacedJumpTime = -1;

    public static final float
            SILVER_CHARIOT_STANDARD_PUNCH_RANGE = 5.0F,
            SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE = 3.0F;

    public static final byte
            SILVER_CHARIOT_SWORD_PROJECTILE_TYPE_CHANGE = 82,
            SILVER_CHARIOT_CONTROL_MODE = 83,
            SILVER_CHARIOT_ARMOUR_SHED = 84,
            SILVER_CHARIOT_SELF_GRAB = 85,
            SILVER_CHARIOT_SELF_GRAB_IDLE = 86,
            SILVER_CHARIOT_THROW_USER = 87,
            SILVER_CHARIOT_RAPIER_SHOT = 88,
            SILVER_CHARIOT_RAPIER_SHOT_HOLD = 89,
            SILVER_CHARIOT_RAPIER_SHOT_PLATFORM = 90,
            SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD = 91,
            SILVER_CHARIOT_RAPIER_SPIN = 92,
            SILVER_CHARIOT_RAPIER_SPIN_UPDATE = 93,
            SILVER_CHARIOT_ARMOURED = 94,
            SILVER_CHARIOT_HAS_RAPIER = 95,
            SILVER_CHARIOT_REGAINING_ARMOUR_FROM_DESUMMON = 96,
            SILVER_CHARIOT_PILOT_DODGE = 97,
            SILVER_CHARIOT_STATUE_CUTTING_UPDATE_COMPLETE = 98,
            SILVER_CHARIOT_ARM_SUMMON = 99,
            SILVER_CHARIOT_WALL_JUMP = 100;

    public static final byte
            SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX = PowerIndex.SKILL_4;

    public static final byte
            SWORD_PROJECTILE_STANDARD = 0,
            SWORD_PROJECTILE_PLATFORM = 1;

    public static final byte
            RIGHT = 1,
            LEFT = 2,
            DUAL_WIELD = 3;

    public static final byte
            SUMMON_ARM_SOUND = 71,
            LAST_HIT_CRY_SOUND = 72,
            BARRAGE_CRY_SOUND = 73,
            ARMOR_SHED_SOUND = 74,
            OFFHAND_WEAPON_HIT_SOUND = 75,
            RAPIER_SLASH_SOUND = 76,
            RAPIER_SPIN_SOUND = 77,
            SELF_GRAB_SOUND = 78,
            SLAB_CUTTING_SOUND = 79,
            STATUE_CUTTING_SOUND = 80,
            RAPIER_SHOT_SOUND = 81,
            RAPIER_SHOT_BOUNCE_SOUND = 82,
            RAPIER_SHOT_ENTITY_IMPACT_SOUND = 83,
            RAPIER_SHOT_BLOCK_IMPACT_SOUND = 84,
            REBOUND_SOUND = 85;

    public final static int
            ARMOURED_UPDATE_ATTACK_PUNCH_TIME = 4,
            ARMOURED_UPDATE_ATTACK_LAST_PUNCH_TIME = 5,
            UNARMOURED_UPDATE_ATTACK_PUNCH_TIME = 3,
            UNARMOURED_UPDATE_ATTACK_LAST_PUNCH_TIME = 4;

    public final static float
            ARMOURED_PUNCH_COOLDOWN = 1.00F,
            UNARMOURED_PUNCH_COOLDOWN = 1.00F,
            ARMOURED_LAST_PUNCH_COOLDOWN = 1.00F,
            UNARMOURED_LAST_PUNCH_COOLDOWN = 1.00F,
            ARMOURED_BARRAGE_CHARGE_TIME_MODIFIER = 0.80F,
            UNARMOURED_BARRAGE_CHARGE_TIME_MODIFIER = 0.80F,
            ARMOURED_BARRAGE_COOLDOWN_TIME_MODIFIER = 0.80F,
            UNARMOURED_BARRAGE_COOLDOWN_TIME_MODIFIER = 0.80F,
            UNARMOURED_SNEAK_ATTACK_COOLDOWN_TIME_MODIFIER = 0.80F,
            ARMOURED_BARRAGE_DURATION_TIME_MODIFIER = 1.00F,
            UNARMOURED_BARRAGE_DURATION_TIME_MODIFIER = 1.00F;

    public final static float
            BARRAGE_DAMAGE_MODIFIER = 0.75F,
            PUNCH_DAMAGE_MODIFIER = 0.75F,
            SNEAK_ATTACK_DAMAGE_MODIFIER = 0.75F,
            RAPIER_SPIN_DAMAGE_PLAYERS = 0.05F,
            RAPIER_SPIN_DAMAGE_MOBS = 0.1F,
            RAPIER_SPIN_KNOCKBACK = 1.4F;

    public final static double
            SELF_THROW_MAGNITUDE_MODIFIER_X = 1.4D,
            SELF_THROW_MAGNITUDE_MODIFIER_Y = 1.25D,
            SELF_THROW_MAGNITUDE_MODIFIER_Z = 1.4D;

    public final static int
            RAPIER_SPIN_TICKS_BETWEEN_DAMAGE = 5;

    public static int getArmouredUpdateAttackPunchTime() {
        return ARMOURED_UPDATE_ATTACK_PUNCH_TIME;
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotPunchUpdateArmoured;
    }

    public static int getArmouredUpdateAttackLastPunchTime() {
        return ARMOURED_UPDATE_ATTACK_LAST_PUNCH_TIME;
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotLastPunchUpdateArmoured;
    }

    public static int getUnarmouredUpdateAttackPunchTime() {
        return UNARMOURED_UPDATE_ATTACK_PUNCH_TIME;
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotPunchUpdateUnarmoured;
    }

    public static int getUnarmouredUpdateAttackLastPunchTime() {
        return UNARMOURED_UPDATE_ATTACK_LAST_PUNCH_TIME;
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotLastPunchUpdateUnarmoured;
    }

    public static float getArmouredPunchCooldown() {
        // return ARMOURED_PUNCH_COOLDOWN;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownArmouredModifierPunchSC;
    }

    public static float getUnarmouredPunchCooldown() {
        // return UNARMOURED_PUNCH_COOLDOWN;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownUnarmouredModifierPunchSC;
    }

    public static float getArmouredLastPunchCooldown() {
        // return ARMOURED_LAST_PUNCH_COOLDOWN;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownArmouredModifierLastPunchSC;
    }

    public static float getUnarmouredLastPunchCooldown() {
        // return UNARMOURED_LAST_PUNCH_COOLDOWN;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownUnarmouredModifierLastPunchSC;
    }

    public static float getArmouredBarrageChargeTimeModifier() {
        // return ARMOURED_BARRAGE_CHARGE_TIME_MODIFIER;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownArmouredModifierBarrageChargeSC;
    }

    public static float getArmouredBarrageCooldownTimeModifier() {
        // return ARMOURED_BARRAGE_COOLDOWN_TIME_MODIFIER;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownArmouredModifierBarrageRecoilSC;
    }

    public static float getUnarmouredBarrageChargeTimeModifier() {
        // return UNARMOURED_BARRAGE_CHARGE_TIME_MODIFIER;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownUnarmouredModifierBarrageChargeSC;
    }

    public static float getUnarmouredBarrageCooldownTimeModifier() {
        // return UNARMOURED_BARRAGE_COOLDOWN_TIME_MODIFIER;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownUnarmouredModifierBarrageRecoilSC;
    }

    public static float getArmouredBarrageDurationTimeModifier() {
        return ARMOURED_BARRAGE_DURATION_TIME_MODIFIER;
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotDurationArmouredModifierBarrage;
    }

    public static float getUnarmouredBarrageDurationTimeModifier() {
        return UNARMOURED_BARRAGE_DURATION_TIME_MODIFIER;
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotDurationUnarmouredModifierBarrage;
    }

    public static float getBarrageDamageModifier() {
        // return BARRAGE_DAMAGE_MODIFIER;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.barrageDamageModifierSC;
    }

    public static float getPunchDamageModifier() {
        // return PUNCH_DAMAGE_MODIFIER;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.punchDamageModifierSC;
    }

    public static float getSneakAttackDamageModifier() {
        return SNEAK_ATTACK_DAMAGE_MODIFIER;
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotSneakAttackDamageModifier;
    }

    public static double getSelfThrowMagnitudeModifierX() {
        // return SELF_THROW_MAGNITUDE_MODIFIER_X;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.selfThrowMagModifierX;
    }

    public static double getSelfThrowMagnitudeModifierY() {
        // return SELF_THROW_MAGNITUDE_MODIFIER_Y;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.selfThrowMagModifierY;
    }

    public static double getSelfThrowMagnitudeModifierZ() {
        // return SELF_THROW_MAGNITUDE_MODIFIER_Z;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.selfThrowMagModifierZ;
    }

    public static double getCooldownUnarmouredModifierSneakAttack() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownUnarmouredModifierSneakAttackSC;
    }

    public float getOffhandWeaponAttackStrength(Entity entity) {
        if (this.getReducedDamage(entity)) {
            return levelupDamageMod(
                    multiplyPowerByStandConfigPlayers(damageFromItem <= 0 ? getPunchStrength(entity) : damageFromItem)
            );
        } else {
            return levelupDamageMod(
                    multiplyPowerByStandConfigMobs(damageFromItem <= 0 ? getPunchStrength(entity) : damageFromItem)
            );
        }
    }

    public static int getRapierSpinTicksBetweenDamage() {
        // return RAPIER_SPIN_TICKS_BETWEEN_DAMAGE;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSpinTicksBetweenDamageSC;
    }

    public static float getRapierSpinBaseDamagePlayers() {
        // return RAPIER_SPIN_DAMAGE_PLAYERS;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSpinBaseDamagePlayersSC;
    }

    public static float getRapierSpinDamageMultiplierPlayers() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSpinDamageMultiplierPlayersSC * 0.01F;
    }

    public static float getRapierSpinBaseDamageMobs() {
        // return RAPIER_SPIN_DAMAGE_MOBS;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSpinBaseDamageMobsSC;
    }

    public static float getRapierSpinDamageMultiplierMobs() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSpinDamageMultiplierMobsSC * 0.01F;
    }

    public static float getRapierSpinKnockback() {
        // return RAPIER_SPIN_KNOCKBACK;
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSpinBaseKnockbackSC;
    }

    public float getRapierSpinStrength(Entity entity) {
        if (this.getReducedDamage(entity)) {
            return levelupDamageMod(
                    // multiplyPowerByStandConfigPlayers(0.05F)
                    multiplyPowerByStandConfigPlayers(getRapierSpinBaseDamagePlayers() * getRapierSpinDamageMultiplierPlayers())
            );
        } else {
            return levelupDamageMod(
                    // multiplyPowerByStandConfigMobs(0.1F)
                    multiplyPowerByStandConfigMobs(getRapierSpinBaseDamageMobs() * getRapierSpinDamageMultiplierMobs())
            );
        }
    }

    public static float getRapierShotDamagePlayers() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierShotBaseDamagePlayersSC;
    }

    public static float getRapierShotDamageMobs() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierShotBaseDamageMobsSC;
    }

    /*
    public static float getRapierShotDamageModifier() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotRapierShotDamageMultiplier * 0.01F;
    }
    */

    public static float getRapierShotDamageMultiplierPlayers() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierShotDamageMultiplierPlayersSC * 0.01F;
    }

    public static float getRapierShotDamageMultiplierMobs() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierShotDamageMultiplierMobsSC * 0.01F;
    }

    public float getRapierShotDamage(Entity entity) {
        if (this.getReducedDamage(entity)) {
            return levelupDamageMod(
                    multiplyPowerByStandConfigPlayers(getRapierShotDamagePlayers()) * getRapierShotDamageMultiplierPlayers()
            );
        } else {
            return levelupDamageMod(
                    multiplyPowerByStandConfigMobs(getRapierShotDamageMobs()) * getRapierShotDamageMultiplierMobs()
            );
        }
    }

    public static float baseSpeedSwordProjectile() {
        return 2.5F;
    }

    public static float getSwordProjectileSpeedMultiplier() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierShotSpeedMultiplierSC * 0.01F;
    }

    public static float getRapierSlashBaseDamagePlayers() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSlashBaseDamagePlayersSC;
    }

    public static float getRapierSlashDamageMultiplierPlayers() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSlashDamageMultiplierPlayersSC * 0.01F;
    }

    public static float getRapierSlashBaseDamageMobs() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSlashBaseDamageMobsSC;
    }

    public static float getRapierSlashDamageMultiplierMobs() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.rapierSlashDamageMultiplierMobsSC * 0.01F;
    }

    public float getRapierSlashStrength(Entity entity) {
        if (this.getReducedDamage(entity)) {
            return levelupDamageMod(
                    multiplyPowerByStandConfigPlayers(getRapierSlashBaseDamagePlayers() * getRapierSlashDamageMultiplierPlayers())
            );
        } else {
            return levelupDamageMod(
                    multiplyPowerByStandConfigMobs(getRapierSlashBaseDamageMobs() * getRapierSlashDamageMultiplierMobs())
            );
        }
    }

    @Override
    public float getBrawlPunchStrength(Entity entity) {
        if (this.getReducedDamage(entity)){
            return this.multiplyPowerByStandConfigPlayers(ClientNetworking.getAppropriateConfig().silverChariotSettings.basePlayerDMGArmSummonSC);
        } else {
            return this.multiplyPowerByStandConfigPlayers(ClientNetworking.getAppropriateConfig().silverChariotSettings.baseMobDMGArmSummonSC);
        }
    }



    // Synching
    public static final byte
            RAPIER_NOT_ACTIVE = 0,
            RAPIER_ACTIVE = 1;

    private byte rapierStatus = RAPIER_ACTIVE;

    public void syncRapierStatus(byte status) {
        this.updatePowerInt(SILVER_CHARIOT_HAS_RAPIER, status);
        if (self instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) self, SILVER_CHARIOT_HAS_RAPIER, status);
        }
    }

    @Override
    public Component getSkinName(byte skinId) {
        switch (skinId) {
            // case SilverChariotEntity.PART_3 -> {
            //    return Component.translatable("skins.roundabout.silver_chariot.part_3");
            // }
            case SilverChariotEntity.PART_3_GREY -> {
                return Component.translatable("skins.roundabout.silver_chariot.part_3_grey");
            }
            case SilverChariotEntity.PART_3_MANGA -> {
                return Component.translatable("skins.roundabout.silver_chariot.manga_part_3");
            }
            case SilverChariotEntity.PART_5 -> {
                return Component.translatable("skins.roundabout.silver_chariot.part_5");
            }
            case SilverChariotEntity.AQUA -> {
                return Component.translatable("skins.roundabout.silver_chariot.aqua");
            }
            case SilverChariotEntity.AZURE -> {
                return Component.translatable("skins.roundabout.silver_chariot.azure");
            }
            case SilverChariotEntity.BLUE -> {
                return Component.translatable("skins.roundabout.silver_chariot.blue");
            }
            case SilverChariotEntity.CRYSTAL -> {
                return Component.translatable("skins.roundabout.silver_chariot.crystal");
            }
            case SilverChariotEntity.END_OF_THE_WORLD -> {
                return Component.translatable("skins.roundabout.silver_chariot.end_of_the_world");
            }
            case SilverChariotEntity.GENESIS_OF_THE_UNIVERSE -> {
                return Component.translatable("skins.roundabout.silver_chariot.genesis_of_the_universe");
            }
            case SilverChariotEntity.JOJONIUM_A -> {
                return Component.translatable("skins.roundabout.silver_chariot.jojonium_a");
            }
            case SilverChariotEntity.JOJONIUM_B -> {
                return Component.translatable("skins.roundabout.silver_chariot.jojonium_b");
            }
            case SilverChariotEntity.JOJONIUM_C -> {
                return Component.translatable("skins.roundabout.silver_chariot.jojonium_c");
            }
            case SilverChariotEntity.NIGHTMARE -> {
                return Component.translatable("skins.roundabout.silver_chariot.nightmare");
            }
            case SilverChariotEntity.ORANGE -> {
                return Component.translatable("skins.roundabout.silver_chariot.orange");
            }
            case SilverChariotEntity.PASSIONE -> {
                return Component.translatable("skins.roundabout.silver_chariot.passione");
            }
            case SilverChariotEntity.PURPLE -> {
                return Component.translatable("skins.roundabout.silver_chariot.purple");
            }
            case SilverChariotEntity.SANDY -> {
                return Component.translatable("skins.roundabout.silver_chariot.sandy");
            }
            case SilverChariotEntity.TURQUOISE -> {
                return Component.translatable("skins.roundabout.silver_chariot.turquoise");
            }
            case SilverChariotEntity.YELLOW -> {
                return Component.translatable("skins.roundabout.silver_chariot.yellow");
            }
            case SilverChariotEntity.A_GO_GO -> {
                return Component.translatable("skins.roundabout.silver_chariot.a_go_go");
            }
            case SilverChariotEntity.ARCADE_A -> {
                return Component.translatable("skins.roundabout.silver_chariot.arcade_a");
            }
            case SilverChariotEntity.ARCADE_B -> {
                return Component.translatable("skins.roundabout.silver_chariot.arcade_b");
            }
            case SilverChariotEntity.ARCADE_C -> {
                return Component.translatable("skins.roundabout.silver_chariot.arcade_c");
            }
            case SilverChariotEntity.ARCADE_D -> {
                return Component.translatable("skins.roundabout.silver_chariot.arcade_d");
            }
            case SilverChariotEntity.ARCADE_E -> {
                return Component.translatable("skins.roundabout.silver_chariot.arcade_e");
            }
            case SilverChariotEntity.BLACK_A -> {
                return Component.translatable("skins.roundabout.silver_chariot.black_a");
            }
            case SilverChariotEntity.BLACK_B -> {
                return Component.translatable("skins.roundabout.silver_chariot.black_b");
            }
            case SilverChariotEntity.BLACK_C -> {
                return Component.translatable("skins.roundabout.silver_chariot.black_c");
            }
            case SilverChariotEntity.BLACK_D -> {
                return Component.translatable("skins.roundabout.silver_chariot.black_d");
            }
            case SilverChariotEntity.BLACK_E -> {
                return Component.translatable("skins.roundabout.silver_chariot.black_e");
            }
            case SilverChariotEntity.EOH_A -> {
                return Component.translatable("skins.roundabout.silver_chariot.eoh_a");
            }
            case SilverChariotEntity.EOH_B -> {
                return Component.translatable("skins.roundabout.silver_chariot.eoh_b");
            }
            case SilverChariotEntity.EOH_C -> {
                return Component.translatable("skins.roundabout.silver_chariot.eoh_c");
            }
            case SilverChariotEntity.EOH_D -> {
                return Component.translatable("skins.roundabout.silver_chariot.eoh_d");
            }
            case SilverChariotEntity.GIOGIO -> {
                return Component.translatable("skins.roundabout.silver_chariot.giogio");
            }
            case SilverChariotEntity.HFTF -> {
                return Component.translatable("skins.roundabout.silver_chariot.hftf");
            }
            case SilverChariotEntity.JOJOS_VENTURE -> {
                return Component.translatable("skins.roundabout.silver_chariot.jojos_venture");
            }
            case SilverChariotEntity.SFC -> {
                return Component.translatable("skins.roundabout.silver_chariot.sfc");
            }
            case SilverChariotEntity.SUSHIRO_TAPESTRY -> {
                return Component.translatable("skins.roundabout.silver_chariot.sushiro_tapestry");
            }
            case SilverChariotEntity.PHARAOH -> {
                return Component.translatable("skins.roundabout.silver_chariot.pharaoh");
            }
            case SilverChariotEntity.ANUBIS_CHARIOT -> {
                return Component.translatable("skins.roundabout.silver_chariot.anubis_chariot");
            }
            default -> {
                return Component.translatable("skins.roundabout.silver_chariot.part_3");
            }
        }
    }

    @Override
    public List<Byte> getSkinList() {
        List<Byte> $$1 = Lists.newArrayList();
        // TODO: Add support for self carry mode

        // Unable to switch skin if the stand is in control mode
        // or is not armoured
        if (isPiloting() || getRegainingArmourFromDesummon() || !getArmoured() || this.activePower == SILVER_CHARIOT_SELF_GRAB || this.activePower == SILVER_CHARIOT_RAPIER_SPIN) {
            if (this.getStandEntity(self) instanceof SilverChariotEntity SCE) {
                $$1.add(SCE.getSkin());
                return $$1;
            }
            return null;
        }

        /*
        $$1.add(SilverChariotEntity.PART_3);
        $$1.add(SilverChariotEntity.PART_3_GREY);
        $$1.add(SilverChariotEntity.PART_3_MANGA);
        $$1.add(SilverChariotEntity.PART_5);
        $$1.add(SilverChariotEntity.AQUA);
        $$1.add(SilverChariotEntity.AZURE);
        $$1.add(SilverChariotEntity.BLUE);
        $$1.add(SilverChariotEntity.CRYSTAL);
        $$1.add(SilverChariotEntity.END_OF_THE_WORLD);
        $$1.add(SilverChariotEntity.GENESIS_OF_THE_UNIVERSE);
        $$1.add(SilverChariotEntity.JOJONIUM_A);
        $$1.add(SilverChariotEntity.JOJONIUM_B);
        $$1.add(SilverChariotEntity.JOJONIUM_C);
        $$1.add(SilverChariotEntity.NIGHTMARE);
        $$1.add(SilverChariotEntity.ORANGE);
        $$1.add(SilverChariotEntity.PASSIONE);
        $$1.add(SilverChariotEntity.PURPLE);
        $$1.add(SilverChariotEntity.SANDY);
        $$1.add(SilverChariotEntity.TURQUOISE);
        $$1.add(SilverChariotEntity.YELLOW);
        $$1.add(SilverChariotEntity.A_GO_GO);
        $$1.add(SilverChariotEntity.ARCADE_A);
        $$1.add(SilverChariotEntity.ARCADE_B);
        $$1.add(SilverChariotEntity.ARCADE_C);
        $$1.add(SilverChariotEntity.ARCADE_D);
        $$1.add(SilverChariotEntity.ARCADE_E);
        $$1.add(SilverChariotEntity.BLACK_A);
        $$1.add(SilverChariotEntity.BLACK_B);
        $$1.add(SilverChariotEntity.BLACK_C);
        $$1.add(SilverChariotEntity.BLACK_D);
        $$1.add(SilverChariotEntity.BLACK_E);
        $$1.add(SilverChariotEntity.EOH_A);
        $$1.add(SilverChariotEntity.EOH_B);
        $$1.add(SilverChariotEntity.EOH_C);
        $$1.add(SilverChariotEntity.EOH_D);
        $$1.add(SilverChariotEntity.GIOGIO);
        $$1.add(SilverChariotEntity.HFTF);
        $$1.add(SilverChariotEntity.JOJOS_VENTURE);
        $$1.add(SilverChariotEntity.SFC);
        $$1.add(SilverChariotEntity.SUSHIRO_TAPESTRY);
        $$1.add(SilverChariotEntity.PHARAOH);
        $$1.add(SilverChariotEntity.ANUBIS_CHARIOT);
        */

        $$1.add(SilverChariotEntity.PART_3);
        $$1.add(SilverChariotEntity.PART_3_GREY);
        if (self instanceof Player player) {
            byte level = ((IPlayerEntity) player).roundabout$getStandLevel();
            ItemStack disc = ((StandUser) player).roundabout$getStandDisc();
            boolean bypass = player.isCreative()
                    || !disc.isEmpty() && disc.getItem() instanceof MaxStandDiscItem;

            if (level > 1 || bypass) {
                $$1.add(SilverChariotEntity.PART_3_MANGA);
                $$1.add(SilverChariotEntity.A_GO_GO);
                $$1.add(SilverChariotEntity.GIOGIO);
                $$1.add(SilverChariotEntity.HFTF);
                $$1.add(SilverChariotEntity.JOJOS_VENTURE);
                $$1.add(SilverChariotEntity.SFC);
                $$1.add(SilverChariotEntity.SUSHIRO_TAPESTRY);
            }
            if (level > 2 || bypass) {
                $$1.add(SilverChariotEntity.AQUA);
                $$1.add(SilverChariotEntity.AZURE);
                $$1.add(SilverChariotEntity.BLUE);
                $$1.add(SilverChariotEntity.CRYSTAL);
                $$1.add(SilverChariotEntity.BLACK_A);
                $$1.add(SilverChariotEntity.BLACK_B);
                $$1.add(SilverChariotEntity.BLACK_C);
                $$1.add(SilverChariotEntity.BLACK_D);
                $$1.add(SilverChariotEntity.BLACK_E);
            }
            if (level > 3 || bypass) {
                $$1.add(SilverChariotEntity.JOJONIUM_A);
                $$1.add(SilverChariotEntity.JOJONIUM_B);
                $$1.add(SilverChariotEntity.JOJONIUM_C);
                $$1.add(SilverChariotEntity.TURQUOISE);
                $$1.add(SilverChariotEntity.PURPLE);
                $$1.add(SilverChariotEntity.EOH_A);
                $$1.add(SilverChariotEntity.EOH_B);
                $$1.add(SilverChariotEntity.EOH_C);
                $$1.add(SilverChariotEntity.EOH_D);
            }
            if (level > 4 || bypass) {
                $$1.add(SilverChariotEntity.PART_5);
                $$1.add(SilverChariotEntity.ORANGE);
                $$1.add(SilverChariotEntity.PASSIONE);
                $$1.add(SilverChariotEntity.SANDY);
                $$1.add(SilverChariotEntity.YELLOW);
                $$1.add(SilverChariotEntity.ARCADE_A);
                $$1.add(SilverChariotEntity.ARCADE_B);
                $$1.add(SilverChariotEntity.ARCADE_C);
                $$1.add(SilverChariotEntity.ARCADE_D);
                $$1.add(SilverChariotEntity.ARCADE_E);
            }
            if (level > 5 || bypass) {
                $$1.add(SilverChariotEntity.PHARAOH);
                $$1.add(SilverChariotEntity.END_OF_THE_WORLD);
                $$1.add(SilverChariotEntity.GENESIS_OF_THE_UNIVERSE);
                $$1.add(SilverChariotEntity.NIGHTMARE);
            }
            if (((IPlayerEntity) player).roundabout$getUnlockedBonusSkin() || bypass) {
                $$1.add(SilverChariotEntity.ANUBIS_CHARIOT);
            }
        }

        return $$1;
    }

    @Override
    public Component getPosName(byte posID) {
        if (isPiloting()) {
            return Component.translatable(  "idle.roundabout.passive");
        }
        if (posID == 1){
            return Component.translatable(  "idle.roundabout.sc_part_3");
        } else if (posID == 2){
            return Component.translatable(  "idle.roundabout.sc_part_5");
        } else {
            return Component.translatable(  "idle.roundabout.passive");
        }
    }

    @Override
    public List<Byte> getPosList() {
        List<Byte> $$1 = Lists.newArrayList();
        if (isPiloting()) {
            $$1.add((byte) 0);
        } else {
            $$1.add((byte) 0);
            $$1.add((byte) 1);
            $$1.add((byte) 2);
        }
        return $$1;
    }

    @Override
    public void getSkinInDirection(boolean right, boolean sealed) {
        if (this.getActivePower() != PowerIndex.NONE) {
            return;
        }
        super.getSkinInDirection(right, sealed);
    }

    @Override
    public void getPoseInDirection(boolean right) {
        // Fix for rapier spin causing Solver Chariot's arm to contort
        if (this.getActivePower() != PowerIndex.NONE) {
            return;
        }
        super.getPoseInDirection(right);
    }

    // Configs
    public int getAttackMultOnPlayers() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotAttackMultOnPlayers;
    }

    public int getAttackMultOnMobs() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotAttackMultOnMobs;
    }

    @Override
    public float multiplyPowerByStandConfigMobs(float power) {
        return (float) (power * (ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotAttackMultOnMobs * 0.01));
    }

    @Override
    public float multiplyPowerByStandConfigPlayers(float power) {
        return (float) (power * (ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotAttackMultOnPlayers * 0.01));
    }

    public int getMiningSpeedMultiplier() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.miningSpeedMultiplierSilverChariot;
    }

    @Override
    public int getMaxGuardPoints() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotGuardPoints;
    }

    @Override
    public int getMaxPilotRange() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotRemoteControlRange;
    }

    public int getRapierSlashRadius() {
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotRapierSlashRadius;
        return (int) (isPiloting() ? SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE : SILVER_CHARIOT_STANDARD_PUNCH_RANGE);
    }

    /*
    public int getRapierSpinWindup() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotRapierSpinWindup;
    }
    */

    public int getRapierSpinDuration() {
        return 70;
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotRapierSpinDuration;
    }

    @Override
    public float inputSpeedModifiers(float basis) {
        /*
        if (PowerTypes.hasStandActive(self)
                && !this.getArmoured()
                && this.getActivePower() != PowerIndex.SNEAK_ATTACK_CHARGE
                && this.getActivePower() != PowerIndex.GUARD
                && this.getActivePower() != PowerIndex.BARRAGE_CHARGE) {
            if (!(this.getSelf() instanceof Mob)) {
                basis *= this.getSelf().isSprinting() ? 1.6F : 1F;
            }
        }
        */
        if (activePower == PowerIndex.SNEAK_ATTACK_CHARGE) {
            if (this.getSelf().isCrouching()) {
                float f = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
                float g = 1 / f;
                basis *= g;
            }
            basis *= 0.3F;
        }
        if (activePower == PowerIndex.POWER_1) {
            basis *= 0.3F;
        }
        if (activePower == PowerIndex.POWER_4_BLOCK) {
            basis *= 0.3F;
        }
        if (isBusyFromRapierShot()) {
            basis *= 0.3F;
        }
        return super.inputSpeedModifiers(basis);
    }

    @Override
    public boolean cancelSprintJump() {
        if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SPIN || this.getActivePower() == SILVER_CHARIOT_RAPIER_SPIN_UPDATE) {
            return true;
        }
        if (activePower == PowerIndex.SNEAK_ATTACK_CHARGE || activePower == PowerIndex.SNEAK_ATTACK) {
            return true;
        }
        if (activePower == PowerIndex.POWER_4_BLOCK) {
            return true;
        }
        if (isBusyFromRapierShot()) {
            return true;
        }
        return super.cancelSprintJump();
    }

    @Override
    public boolean canInterruptPower(DamageSource sauce, Entity interrupter) {
        if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SPIN || this.getActivePower() == SILVER_CHARIOT_RAPIER_SPIN_UPDATE) {
            int cdr = this.getCooldownRapierSpin();
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_1, cdr);
            }
            this.setCooldown(PowerIndex.SKILL_1, cdr);
            return true;
        }
        if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_HOLD || this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD) {
            int cdr = this.getCooldownRapierShotInterrupt();
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX, cdr);
            }
            this.setCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX, cdr);
            return true;
        }
        return super.canInterruptPower(sauce, interrupter);
    }

    // Misc
    public void clearEverything(){

    }

    // Levels

    @Override
    public byte getMaxLevel() {
        return 6;
    }

    @Override
    public void levelUp() {
        // TODO: Support for leveling
        if (!this.self.level().isClientSide() && this.self instanceof Player player) {
            IPlayerEntity ipe = ((IPlayerEntity) player);
            byte level = ipe.roundabout$getStandLevel();
            if (level == this.getMaxLevel()) {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable(
                                "leveling.roundabout.levelup.max.both").
                        withStyle(ChatFormatting.AQUA), true);
            } else if (level < this.getMaxLevel() && level > 1) {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.both").
                        withStyle(ChatFormatting.AQUA), true);
            }
        }
        super.levelUp();
    }

    @Override
    public int getExpForLevelUp(int currentLevel) {
        int amount = currentLevel == 1 ? 100 : 100 + ((currentLevel - 1) * 100);
        return (int) (amount * getLevelMultiplier());
    }

    public int getRapierSlashLevel() {
        return 3;
    }

    public int getRapierSpinLevel() {
        return 3;
    }

    public int getOffhandWeaponLevel() {
        return 1;
    }

    public int getControlModeLevel() {
        return 2;
    }

    public int getArmourShedLevel() {
        return 4;
    }

    public int getSelfGrabLevel() {
        return 2;
    }

    public int getArmRenderLevel() {
        return 1;
    }

    public int getSlabCuttingLevel() {
        return 2;
    }

    public int getStatueCuttingLevel() {
        return 3;
    }

    public int getRapierShotLevel() {
        return 5;
    }

    // Cooldowns
    public int getCooldownRapierSpin() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownRapierSpinSC;
    }

    public int getCooldownRapierSlash() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownRapierSlashSC;
    }

    /*
    public int getCooldownControlMode() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotCooldownControlModeToggle;
    }
    */

    /*
    public int getCooldownArmorShed() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotCooldownArmorShed;
    }
    */

    public int getCooldownSelfGrab() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownSelfGrabSC;
    }

    public int getCooldownSelfThrow() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownSelfThrowSC;
    }

    /*
    public int getCooldownSelfThrowRebound() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotCooldownSelfThrowRebound;
    }
    */

    public int getCooldownVaultRebound() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotCooldownVaultRebound;
    }

    public int getCooldownArmRender() {
        return 7;
    }

    public int getCooldownSlabCutting() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownSlabCuttingSC;
    }

    public int getCooldownStatueCutting() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownStatueCuttingSC;
    }

    public int getCooldownRapierShot() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownRapierShotSC;
    }

    public int getCooldownRapierShotInterrupt() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.cooldownRapierShotInterruptSC;
    }

    /*
    public int getCooldownRapierShotPlatform() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotCooldownRapierShotPlatform;
    }
    */

    public int getMinimumCooldownCrouchAttack() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotMinimumCooldownCrouchAttack;
    }



    // Windup
    public int rapierShotWindup() {
        return 10;
    }

    public int statueCuttingWindup() {
        return 50;
    }



    // Helper methods
    public boolean hasFullGuard() {
        return this.getStandUserSelf().roundabout$getGuardPoints() >= this.getStandUserSelf().roundabout$getMaxGuardPoints();
    }

    public void setFullGuard() {

    }

    private LivingEntity actionOrigin() {
        StandEntity stand = getStandEntity(self);
        return hasDetachedStand() && isUsableStand(stand) ? stand : self;
    }

    private boolean hasDetachedStand() {
        StandEntity stand = getStandEntity(self);
        return isPiloting() || (stand instanceof SilverChariotEntity SCE && SCE.isRemoteControlled());
    }

    private static boolean isUsableStand(StandEntity stand) {
        return stand != null && stand.isAlive() && !stand.isRemoved();
    }

    private static boolean isUsableMountEntity(SilverChariotMountEntity mount) {
        return mount != null && mount.isAlive() && !mount.isRemoved();
    }

    public boolean isRegainingArmourFromDesummon() {
        if (this.self instanceof Player player && player.isCreative()) {
            return false;
        }
        return getRegainingArmourFromDesummon();
    }

    private boolean restrictionsFromNoRapier() {
        return false;
    }

    private boolean restrictionsFromNoArmour() {
        return false;
    }

    private boolean restrictionsFromArmSummon() {
        return false;
    }

    private boolean restrictionFromSelfCarry() {
        return false;
    }

    public boolean isRightHanded() {
        StandEntity stand = getStandEntity(self);
        if (stand instanceof SilverChariotEntity silverChariotEntity) {
            byte skin = silverChariotEntity.getSkin();
            return skin != SilverChariotEntity.PART_5;
        }
        return true;
    }

    public boolean isSilverChariotArmoured() {
        StandEntity stand = getStandEntity(self);
        if (stand instanceof SilverChariotEntity silverChariotEntity) {
            return silverChariotEntity.getArmoured();
        }
        return true;
    }

    public void setIsSilverChariotArmoured(boolean value) {
        StandEntity stand = getStandEntity(self);
        if (stand instanceof SilverChariotEntity silverChariotEntity) {
            silverChariotEntity.setArmoured(value);
        }
    }

    public boolean isSilverChariotCarryingUser() {
        StandEntity stand = getStandEntity(self);
        if (stand instanceof SilverChariotEntity silverChariotEntity) {
            return silverChariotEntity.isCarryingUser();
        }
        return false;
    }

    public void setIsSilverChariotCarryingUser(boolean value) {
        StandEntity stand = getStandEntity(self);
        if (stand instanceof SilverChariotEntity silverChariotEntity) {
            silverChariotEntity.setIsCarryingUser(value);
        }
    }

    public SilverChariotEntity getSilverChariot() {
        if (this.getStandEntity(self) instanceof SilverChariotEntity silverChariot) {
            return silverChariot;
        }
        return null;
    }

    /**
     * 0 is for not in remote control mode
     * 1 is for the standard control mode
     * 2 is for the self grab control mode
     */
    public byte controlMode = CONTROL_MODE_OFF;

    public static final byte
            CONTROL_MODE_OFF = 0,
            CONTROL_MODE_STANDARD = 1,
            CONTROL_MODE_SELF_CARRY = 2;

    boolean remoteControlMode = false;
    boolean selfCarryMode = false;

    public byte getControlMode() {
        return controlMode;
    }

    public void setControlMode(byte value) {
        controlMode = value;
    }

    public boolean getRemoteControlMode() {
        return remoteControlMode;
    }

    public void setRemoteControlMode(boolean value) {
        remoteControlMode = value;
    }

    public boolean getSelfCarryMode() {
        return selfCarryMode;
    }

    public void setSelfCarryMode(boolean value) {
        selfCarryMode = value;
    }

    public boolean getArmoured() {
        return armoured;
    }

    public void setArmoured(boolean value) {
        armoured = value;
    }

    public boolean getRegainingArmourFromDesummon() {
        return regainingArmourFromDesummon;
    }

    public void setRegainingArmourFromDesummon(boolean value) {
        regainingArmourFromDesummon = value;
    }

    public boolean getHasRapier() {
        return hasRapier;
    }

    public void setHasRapier(boolean value) {
        hasRapier = value;
    }

    private boolean isDualWielding = false;

    public boolean getDualWielding() {
        return isDualWielding;
    }

    public void setDualWielding(boolean value) {
        isDualWielding = value;
    }



    @Override
    public boolean isStandEnabled() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.enableSilverChariot;
    }

    public PowersSilverChariot(LivingEntity self) {
        super(self);
    }

    @Override
    public StandEntity getNewStandEntity() {
        byte sk = ((StandUser) this.getSelf()).roundabout$getStandSkin();
        if (sk == SilverChariotEntity.PHARAOH) {
            return ModEntities.SILVER_CHARIOT_PHARAOH.create(this.getSelf().level());
        } else if (sk == SilverChariotEntity.ANUBIS_CHARIOT) {
            return ModEntities.SILVER_CHARIOT_ANUBIS.create(this.getSelf().level());
        }
        return ModEntities.SILVER_CHARIOT.create(this.getSelf().level());
    }

    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersSilverChariot(entity);
    }

    @Override
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }

    @Override
    public byte getSoundCancelingGroupByte(byte soundChoice) {
        if (soundChoice == BARRAGE_CRY_SOUND) {
            return SoundIndex.BARRAGE_SOUND_GROUP;
        } else if (soundChoice == RAPIER_SPIN_SOUND) {
            return RAPIER_SPIN_SOUND;
        } else if (soundChoice == STATUE_CUTTING_SOUND) {
            return STATUE_CUTTING_SOUND;
        }
        return super.getSoundCancelingGroupByte(soundChoice);
    }

    @Override
    public SoundEvent getSoundFromByte(byte soundChoice) {
        if (soundChoice == SoundIndex.SUMMON_SOUND) {
            return ModSounds.SILVER_CHARIOT_SUMMON_EVENT;
        } else if (soundChoice == SUMMON_ARM_SOUND) {
            return ModSounds.SUMMON_SOUND_EVENT;
        } else if (soundChoice == BARRAGE_CRY_SOUND) {
            return ModSounds.SILVER_CHARIOT_BARRAGE_CRY_EVENT;
        } else if (soundChoice == LAST_HIT_CRY_SOUND) {
            return ModSounds.SILVER_CHARIOT_FINAL_HIT_CRY_EVENT;
        } else if (soundChoice == ARMOR_SHED_SOUND) {
            return ModSounds.SILVER_CHARIOT_ARMOR_SHED_EVENT;
        } else if (soundChoice == OFFHAND_WEAPON_HIT_SOUND) {
            return ModSounds.SILVER_CHARIOT_OFFHAND_WEAPON_HIT_EVENT;
        } else if (soundChoice == SELF_GRAB_SOUND) {
            return ModSounds.BLOCK_GRAB_EVENT;
        } else if (soundChoice == RAPIER_SPIN_SOUND) {
            return ModSounds.SILVER_CHARIOT_RAPIER_SPIN_EVENT;
        } else if (soundChoice == RAPIER_SLASH_SOUND) {
            return ModSounds.SILVER_CHARIOT_RAPIER_SLASH_EVENT;
        } else if (soundChoice == RAPIER_SHOT_SOUND) {
            return ModSounds.SILVER_CHARIOT_RAPIER_SHOT_EVENT;
        } else if (soundChoice == RAPIER_SHOT_BOUNCE_SOUND) {
            return ModSounds.SILVER_CHARIOT_RAPIER_SHOT_REDIRECT_EVENT;
        } else if (soundChoice == RAPIER_SHOT_ENTITY_IMPACT_SOUND) {
            return ModSounds.SILVER_CHARIOT_RAPIER_SHOT_ENTITY_IMPACT_EVENT;
        } else if (soundChoice == RAPIER_SHOT_BLOCK_IMPACT_SOUND) {
            return ModSounds.SILVER_CHARIOT_RAPIER_SHOT_BLOCK_IMPACT_EVENT;
        } else if (soundChoice == SLAB_CUTTING_SOUND) {
            return ModSounds.SILVER_CHARIOT_SLAB_CUTTING_EVENT;
        } else if (soundChoice == STATUE_CUTTING_SOUND) {
            return ModSounds.SILVER_CHARIOT_STATUE_CUTTING_EVENT;
        } else if (soundChoice == VAULT_NOISE) {
            return ModSounds.SILVER_CHARIOT_VAULT_EVENT;
        } else if (soundChoice == REBOUND_SOUND) {
            return ModSounds.SILVER_CHARIOT_REBOUND_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }

    @Override
    protected LivingEntity getSoundEmitter(byte soundNo, boolean onSelf) {
        if (!onSelf && isPiloting()) {
            LivingEntity stand = getPilotingStand();
            if (stand != null && stand.isAlive() && !stand.isRemoved()) return stand;
        }
        return super.getSoundEmitter(soundNo, onSelf);
    }

    @Override
    public SoundEvent getBrawlPunchSound() {
        double rand = Math.random();
        if (rand < 0.25){
            return ModSounds.SILVER_CHARIOT_HIT_1_EVENT;
        } else if (rand < 0.5){
            return ModSounds.SILVER_CHARIOT_HIT_2_EVENT;
        } else if (rand < 0.75){
            return ModSounds.SILVER_CHARIOT_HIT_3_EVENT;
        }
        return ModSounds.SILVER_CHARIOT_HIT_4_EVENT;
    }

    @Override
    public SoundEvent getPunchLandSound() {
        return ModSounds.SILVER_CHARIOT_HIT_3_EVENT;
    }

    @Override
    public SoundEvent getPunchLandLastSound() {
        return ModSounds.SILVER_CHARIOT_HIT_4_EVENT;
    }

    @Override
    public SoundEvent getPunchMissSound() {
        return ModSounds.SILVER_CHARIOT_WHIFF_1_EVENT;
    }

    @Override
    public Byte getLastHitSound() {
        return LAST_HIT_CRY_SOUND;
    }

    @Override
    public void playTheLastHitSound() {
        Byte LastHitSound = this.getLastHitSound();
        this.playStandUserOnlySoundsIfNearby(LastHitSound, 15, false,
                true);
    }

    @Override
    public void playSummonSound() {
        // super.playSummonSound();
        if (this.self.isCrouching() || hasHandsOut() || getArmSummonActive()){
            return;
        }
        playStandUserOnlySoundsIfNearby(this.getSummonSound(), 10, false,false);
    }

    @Override
    public void playBarrageNoise(int hitNumber, Entity entity) {
        LivingEntity origin = actionOrigin();
        if (!this.self.level().isClientSide()) {
            if (hitNumber % 2 == 0) {
                double rand = Math.random();
                // playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.SILVER_CHARIOT_HIT_3_EVENT, SoundSource.PLAYERS, 0.9F, (float) (0.9 + (Math.random() * 0.25)));
                SoundEvent se;
                if (rand < 0.25){
                    se = ModSounds.SILVER_CHARIOT_HIT_1_EVENT;
                } else if (rand < 0.5){
                    se = ModSounds.SILVER_CHARIOT_HIT_2_EVENT;
                } else if (rand < 0.75){
                    se = ModSounds.SILVER_CHARIOT_HIT_3_EVENT;
                } else {
                    se = ModSounds.SILVER_CHARIOT_HIT_4_EVENT;
                }
                playSoundIfPossible(self.level(),null, origin.blockPosition(), se, SoundSource.PLAYERS, 0.8F, (float) (0.8 + (Math.random() * 0.25)));
            }
        }
    }

    @Override
    public void playBarrageCrySound() {
        super.playBarrageCrySound();
    }

    @Override
    public void playBarrageMissNoise(int hitNumber) {
        LivingEntity origin = actionOrigin();
        if (!self.level().isClientSide() && hitNumber % 2 == 0) {
            playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_WHIFF_2_EVENT,
                    SoundSource.PLAYERS, 0.95F, (float) (0.8 + Math.random() * 0.4));
        }
    }

    @Override
    public void playBarrageEndNoise(float mod, Entity entity) {
        LivingEntity origin = actionOrigin();
        if (!self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.STAND_BARRAGE_END_EVENT,
                    SoundSource.PLAYERS, 0.95F + mod, 1.0F);
        }
    }

    @Override
    public void playBarrageBlockNoise() {
        LivingEntity origin = actionOrigin();
        if (!self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.STAND_BARRAGE_BLOCK_EVENT,
                    SoundSource.PLAYERS, 0.95F, (float) (0.8 + Math.random() * 0.4));
        }
    }

    @Override
    public void playBarrageBlockEndNoise(float mod, Entity entity) {
        LivingEntity origin = actionOrigin();
        if (!self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.STAND_BARRAGE_END_BLOCK_EVENT,
                    SoundSource.PLAYERS, 0.88F + mod, 1.7F);
        }
    }

    @Override
    public float getSoundPitchFromByte(byte soundChoice) {
        return super.getSoundPitchFromByte(soundChoice);
    }

    @Override
    public float getPunchLandPitch() {
        return super.getPunchLandPitch();
    }

    @Override
    public float getPunchLandLastPitch() {
        return super.getPunchLandLastPitch();
    }

    @Override
    public float getSoundVolumeFromByte(byte soundChoice) {
        return super.getSoundVolumeFromByte(soundChoice);
    }

    @Override
    public float getMiningMultiplier() {
        return (float) (1F * (getMiningSpeedMultiplier() * 0.01));
    }

    @Override
    public int getMiningLevel() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.getMiningTierSilverChariot;
    }

    @Override
    public float getPickMiningSpeed() {
        return 14F;
    }
    @Override
    public float getAxeMiningSpeed() {
        return 8F;
    }
    @Override
    public float getSwordMiningSpeed() {
        return 8F;
    }
    @Override
    public float getShovelMiningSpeed() {
        return 8F;
    }

    @Override
    public boolean canUseMiningStand() {
        // return !isRegainingArmourFromDesummon() && !onCooldown(PowerIndex.SKILL_4) && super.canUseMiningStand();
        /*
        if (isRegainingArmourFromDesummon() || onCooldown(PowerIndex.SKILL_4)) {
            return false;
        }
        return isPiloting() ? isMiningStand() : super.canUseMiningStand();
        */
        return !hasHandsOut() && !getArmSummonActive() && !isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !isPiloting();
    }

    @Override
    public boolean isMiningStand() {
        return !isBusyFromRapierShot() && !isUsableMountEntity(mountEntity) && !hasHandsOut() && !getArmSummonActive() && !isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !isPiloting();
    }

    public boolean canVault2(){
        return super.canVault() && !hasHandsOut() && !getArmSummonActive() && !isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX);
    }

    @Override
    public boolean canVault() {
        // return super.canVault() && !isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX);
        if (this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
            return false;
        }
        if (hasHandsOut() || getArmSummonActive()) {
            return false;
        }
        if (this.self.onGround())
            return false;
        Vec3 vec3d = this.getSelf().getEyePosition(0);
        Vec3 vec3d2 = this.getSelf().getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * 2, vec3d2.y * 2, vec3d2.z * 2);
        BlockHitResult blockHit = this.getSelf().level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));

        Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        boolean logicCheck = blockHit.getBlockPos().getY()+1 > this.getSelf().getY();
        if (gravD != Direction.DOWN){
            BlockPos abv = blockHit.getBlockPos().relative(gravD.getOpposite());
            BlockPos att = blockHit.getBlockPos();

            Vec3 blockHitVec = RotationUtil.vecPlayerToWorld(new Vec3(abv.getX(),att.getY(),att.getZ()), gravD);
            Vec3 playerVec = RotationUtil.vecPlayerToWorld(this.getSelf().position(), gravD);
            logicCheck = blockHitVec.y+1 > playerVec.y;
        }

        if (this.getSelf().level().getBlockState(blockHit.getBlockPos()).isSolid() && logicCheck){
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean canAttackHeavy() {
        // return !isRegainingArmourFromDesummon() && !onCooldown(PowerIndex.SKILL_4) && super.canAttackHeavy();
        return super.canAttackHeavy();
    }

    @Override
    public boolean canActuallyHit(Entity entity) {
        // return !isRegainingArmourFromDesummon() && !onCooldown(PowerIndex.SKILL_4) && super.canActuallyHit(entity);
        if (entity == null) return false;
        if (!isPiloting()) return super.canActuallyHit(entity);
        if (ClientNetworking.getAppropriateConfig().generalStandSettings.standPunchesGoThroughDoorsAndCorners) {
            return true;
        }
        return actionOrigin().hasLineOfSight(entity);
        // return super.canActuallyHit(entity);
    }

    public boolean armoured = true;

    public boolean regainingArmourFromDesummon = false;

    public boolean hasRapier = true;

    public boolean hasRapier() {
        return hasRapier;
    }

    @Override
    public float getReach() {
        if (isPiloting() || hasHandsOut() || getArmSummonActive()) {
            return SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE;
        }
        return SILVER_CHARIOT_STANDARD_PUNCH_RANGE;
    }

    @Override
    public float getRushDistance(){
        // return super.getRushDistance();
        if (!isPiloting()) {
            return super.getRushDistance();
        }
        return self.distanceTo(actionOrigin()) + SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE;
    }

    @Override
    public boolean StandDamageEntityAttack(Entity target, float pow, float knockbackStrength, Entity attacker) {
        return super.StandDamageEntityAttack(target, pow, knockbackStrength, attacker);
    }

    @Override
    public boolean StandRushDamageEntityAttack(Entity target, float pow, float knockbackStrength, Entity attacker) {
        return super.StandRushDamageEntityAttack(target, pow, knockbackStrength, attacker);
    }

    private void setControlModeAttackTarget(Entity target) {
        if (!self.level().isClientSide() && isPiloting()
                && target instanceof Mob mob && getPilotingStand() instanceof SilverChariotEntity stand
        ) {
            mob.setLastHurtByMob(stand);
            if (mob.getTarget() == self) mob.setTarget(stand);
        }
    }

    @Override
    public void standPunch() {
        /*
        if (isRegainingArmourFromDesummon()) {
            return;
        }
        if (onCooldown(PowerIndex.SKILL_4)) {
            return;
        }
        */
        if (!isPiloting()) {
            super.standPunch();
            return;
        }
        if (self instanceof Player && isPacketPlayer()) {
            attackTimeDuring = -10;
            Entity target = getTargetEntity(actionOrigin(), SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE, getPunchAngle());
            C2SPacketUtil.standPunchPacket(target == null ? -1 : target.getId(), activePowerPhase);
        }
    }

    @Override
    public void punchImpact(Entity entity) {
        if (!isPiloting()) {
            // super.punchImpact(entity);


            this.setAttackTimeDuring(-10);

            if (entity != null && entity.distanceTo(self) > getReach()+1) {
                entity = null;
            }
            if (entity != null) {
                float pow;
                float knockbackStrength;
                boolean lasthit = false;
                if (this.getActivePowerPhase() >= this.getActivePowerPhaseMax()) {
                    /*The last hit in a string has more power and knockback if you commit to it*/
                    pow = getHeavyPunchStrengthBase(entity);
                    if (didSummonPunch()) {
                        if (!MainUtil.getReducedDamage(entity)) {
                            Roundabout.LOGGER.info("boost");
                            pow += getPunchStrengthBase(entity) * 2;
                        }
                    }
                    knockbackStrength = 1F;
                    lasthit = true;
                } else {
                    pow = getPunchStrengthBase(entity);
                    knockbackStrength = 0.2F;
                }
                if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                    if (entity instanceof LivingEntity LE){

                        if (lasthit){addEXP(2,LE);} else {addEXP(1,LE);}
                    }

                    takeDeterminedKnockback(this.self, entity, knockbackStrength);
                } else {
                    if (this.activePowerPhase >= this.activePowerPhaseMax) {
                        if (entity instanceof LivingEntity LE) {
                            StandPowers powers = ((StandUser) LE).roundabout$getStandPowers();
                            if (powers.interceptGuard()
                                    && LE.isBlocking() && !((StandUser) LE).roundabout$isGuarding()) {
                                knockShield2(entity, 60);
                            } else {
                                if (powers instanceof PowersWhiteAlbum){
                                    knockShield2(entity, 80);
                                } else {
                                    knockShield2(entity, 40);
                                }
                            }
                        }
                    }
                }
            } else {
                // This is less accurate raycasting as it is server sided but it is important for particle effects
                float distMax = this.getDistanceOut(this.self, this.getReach(), false);
                float halfReach = (float) (distMax * 0.5);
                Vec3 pointVec = DamageHandler.getRayPoint(self, halfReach);
                /*
                if (!this.self.level().isClientSide) {
                    sendParticlesIfPossible(self.level(),ParticleTypes.ASH, pointVec.x, pointVec.y, pointVec.z,
                            1, 0.0, 0.0, 0.0, 1);
                }
                */
            }

            SoundEvent SE;
            float pitch = 1F;
            float volume = 0.95F;
            if (this.activePowerPhase >= this.activePowerPhaseMax) {

                if (!this.self.level().isClientSide()) {
                    playTheLastHitSound();
                }

                if (entity != null) {
                    SE = getPunchLandLastSound();
                    pitch = getPunchLandLastPitch();
                    volume = getPunchLandLastVolume();
                } else {
                    SE = ModSounds.PUNCH_2_SOUND_EVENT;
                }
            } else {
                if (entity != null) {
                    SE = getPunchLandSound();
                    pitch = getPunchLandPitch();
                    volume = getPunchLandVolume();
                } else {
                    SE = getPunchMissSound();
                }
            }

            if (!this.self.level().isClientSide()) {
                if (entity != null) {
                    hitParticles(entity);
                } else {
                }
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, volume, pitch);
            }


            return;
        }

        this.setAttackTimeDuring(-10);
        LivingEntity origin = actionOrigin();
        if (entity != null && entity.distanceTo(origin) > SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE+0.75F) {
            entity = null;
        }

        // boolean lasthit = false;
        boolean lasthit = activePowerPhase >= activePowerPhaseMax;
        if (entity != null) {
            float pow;
            float knockbackStrength;
            if (this.getActivePowerPhase() >= this.getActivePowerPhaseMax()) {
                /*The last hit in a string has more power and knockback if you commit to it*/
                pow = getHeavyPunchStrength(entity);
                if (didSummonPunch()) {
                    if (!MainUtil.getReducedDamage(entity)) {
                        Roundabout.LOGGER.info("boost");
                        pow += getPunchStrengthBase(entity) * 2;
                    }
                }
                knockbackStrength = 1F;
                lasthit = true;
            } else {
                pow = getPunchStrength(entity);
                knockbackStrength = 0.2F;
            }
            if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                if (entity instanceof LivingEntity LE){

                    if (lasthit){addEXP(2,LE);} else {addEXP(1,LE);}
                }

                takeDeterminedKnockback(origin, entity, knockbackStrength);
            } else {
                if (this.activePowerPhase >= this.activePowerPhaseMax) {
                    if (entity instanceof LivingEntity LE) {
                        StandPowers powers = ((StandUser) LE).roundabout$getStandPowers();
                        if (powers.interceptGuard()
                                && LE.isBlocking() && !((StandUser) LE).roundabout$isGuarding()) {
                            knockShield2(entity, 60);
                        } else {
                            knockShield2(entity, 40);
                        }
                    }
                }
            }
        } else {
            // This is less accurate raycasting as it is server sided but it is important for particle effects
            // float distMax = this.getDistanceOut(this.self, this.getReach(), false);
            // float halfReach = (float) (distMax * 0.5);
            // Vec3 pointVec = DamageHandler.getRayPoint(self, halfReach);
            Vec3 pointVec = DamageHandler.getRayPoint(origin, SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE * 0.5F);
            if (!this.self.level().isClientSide) {
                ((ServerLevel) this.self.level()).sendParticles(ParticleTypes.ASH, pointVec.x, pointVec.y, pointVec.z, 1, 0.0, 0.0, 0.0, 1);
            }
        }

        SoundEvent SE;
        float pitch = 1F;
        if (this.activePowerPhase >= this.activePowerPhaseMax) {

            if (!this.self.level().isClientSide()) {
                playTheLastHitSound();
            }

            if (entity != null) {
                SE = getPunchLandLastSound();
                pitch = getPunchLandLastPitch();
            } else {
                SE = ModSounds.PUNCH_2_SOUND_EVENT;
            }
        } else {
            if (entity != null) {
                SE = getPunchLandSound();
                pitch = getPunchLandPitch();
            } else {
                SE = getPunchMissSound();
            }
        }

        if (!this.self.level().isClientSide()) {
            if (entity != null) {
                hitParticles(entity);
            } else {
            }
            playSoundIfPossible(self.level(),null, origin.blockPosition(), SE, SoundSource.PLAYERS, 0.95F, pitch);
        }
    }

    @Override
    public SimpleParticleType getImpactParticle(){
        SimpleParticleType punchpart;
        float random = (float) (Math.random()*3);
        if (random > 2){
            punchpart = ModParticles.PUNCH_IMPACT_A;
        } else if (random > 1){
            punchpart = ModParticles.PUNCH_IMPACT_B;
        } else {
            punchpart = ModParticles.PUNCH_IMPACT_C;
        }
        /*
        if (activePower == PowerIndex.BARRAGE) {
            if (random > 2){
                punchpart = ModParticles.PUNCH_IMPACT_A;
            } else if (random > 1){
                punchpart = ModParticles.PUNCH_IMPACT_B;
            } else {
                punchpart = ModParticles.PUNCH_IMPACT_C;
            }
        } else if (this.activePower == PowerIndex.SNEAK_ATTACK) {
            if (random > 2){
                punchpart = ModParticles.PUNCH_IMPACT_A;
            } else if (random > 1){
                punchpart = ModParticles.PUNCH_IMPACT_B;
            } else {
                punchpart = ModParticles.PUNCH_IMPACT_C;
            }
        } else if (activePowerPhase >= activePowerPhaseMax) {
            if (random > 2){
                punchpart = ModParticles.PUNCH_IMPACT_A;
            } else if (random > 1){
                punchpart = ModParticles.PUNCH_IMPACT_B;
            } else {
                punchpart = ModParticles.PUNCH_IMPACT_C;
            }
        } else {
            punchpart = ParticleTypes.SWEEP_ATTACK;
        }
        */
        return punchpart;
    }

    @Override
    public void onHitGuard(float amt, DamageSource sauce) {
        super.onHitGuard(amt, sauce);
        this.setAttackTimeDuring(-10);
        if (getArmSummonActive()) {

        } else if (hasHandsOut()) {
            getStandUserSelf().roundabout$setStandAnimation(SilverChariotEntity.SC_GUARD_HIT);
        } else {
            this.animateStand(SilverChariotEntity.SC_GUARD_HIT);
        }
        // this.poseStand(OffsetIndex.GUARD);
        // this.setPowerGuard();
    }

    @Override
    public boolean canSummonStand() {
        // TODO: Make Silver Chariot not be able to be resummoned while the guard meter is regenerating while armor shed is active.
        // return !getRegainingArmourFromDesummon() && super.canSummonStand();
        return super.canSummonStand();
    }

    private boolean sealStandCheck = false;

    @Override
    public void onStandSummon(boolean desummon) {
        super.onStandSummon(desummon);
        if (isUsableMountEntity(mountEntity)) {
            mountEntity.ejectPassengers();
            mountEntity.discard();
            mountEntity = null;
        }
        if (!self.level().isClientSide()){
            flipArmRendering();
        }
        if (desummon) {
            if (isPiloting()) {
                // setPiloting(0);
                // exitControlModeClient();
            }
            // TODO: Implement armor shed support
            if (!getArmoured() && !getRegainingArmourFromDesummon()) {
                // armoured = true;
                StandEntity stand = this.getStandEntity(this.self);
                if (stand instanceof SilverChariotEntity silverChariot) {
                    // silverChariot.setArmoured(true);
                }
                if (this.self instanceof Player player && player.isCreative()) {
                    // regainingArmourFromDesummon = false;
                    // this.setRegainingArmourFromDesummon(true);
                } else {
                    // regainingArmourFromDesummon = true;
                    // this.setRegainingArmourFromDesummon(false);
                }
                this.setRegainingArmourFromDesummon(true);
                if (stand instanceof SilverChariotEntity silverChariot) {
                    silverChariot.setArmoured(true);
                }
                this.setArmoured(true);
            }
        } else {
            // sealStandCheck = true;
            StandEntity stand = this.getStandEntity(this.self);
            if (!this.self.level().isClientSide()) {
                if (stand instanceof SilverChariotEntity silverChariot) {
                    // silverChariot.setArmoured(true);
                }
                // this.setArmoured(true);
            }
            // armoured = true;
            // this.setArmoured(true);
            // this.setRegainingArmourFromDesummon(false);
            // this.animateStand(SilverChariotEntity.SC_TOGGLE_ARMOUR_ON);
            this.animateStand(SilverChariotEntity.IDLE);
        }
    }

    @Override
    public void onStandSwitch() {
        StandEntity stand = this.getStandEntity(this.self);
        boolean hasControlId = self instanceof Player player
                && ((IPlayerEntity) player).roundabout$getControlling() != 0;
        if (hasControlId || stand instanceof SilverChariotEntity silverChariot && silverChariot.isControlModeActive()) {
            setPiloting(0);
            if (self.level().isClientSide()) {
                SilverChariotClient.exit();
            }
        }
        if (isUsableMountEntity(mountEntity)) {
            mountEntity.ejectPassengers();
            mountEntity.discard();
            mountEntity = null;
        }
        super.onStandSwitch();
    }

    @Override
    public void onStandSwitchInto() {
        super.onStandSwitchInto();
        if (!self.level().isClientSide()) {
            /*
            int co = this.getCooldownRapierShot();
            if (!onCooldown(PowerIndex.SKILL_4) || getCooldown(PowerIndex.SKILL_4).time < co) {
                setCooldown(PowerIndex.SKILL_4, co);
            }
            */
        }
    }

    @Override
    public boolean canSummonStandAsEntity() {
        if (hasArmsOut || armSummonActive) {
            return false;
        }
        return super.canSummonStandAsEntity();
    }

    @Override
    public float regenGuard() {
        if (!getArmoured() && !getRegainingArmourFromDesummon()) {
            return 0.0F;
        } else if (getRegainingArmourFromDesummon()) {
            // return this.getStandUserSelf().roundabout$getMaxGuardPoints() / 220;
            return this.getStandUserSelf().roundabout$getMaxGuardPoints();
        }
        return super.regenGuard();
    }

    @Override
    public float regenBrokenGuard() {
        if (!getArmoured() && !getRegainingArmourFromDesummon()) {
            return 0.0f;
        } else if (getRegainingArmourFromDesummon()) {
            // return this.getStandUserSelf().roundabout$getMaxGuardPoints() / 220;
            return this.getStandUserSelf().roundabout$getMaxGuardPoints();
        }
        return super.regenBrokenGuard();
    }

    @Override
    public boolean canAttack() {
        return !isRegainingArmourFromDesummon() && super.canAttack();
    }

    /*
    @Override
    public boolean canAttack2() {
        return !isRegainingArmourFromDesummon() && !onCooldown(PowerIndex.SKILL_4) && super.canAttack2();
    }

    @Override
    public boolean canAttackLight() {
        return !isRegainingArmourFromDesummon() && !onCooldown(PowerIndex.SKILL_4) && super.canAttackLight();
    }
    */

    @Override
    public boolean canGuard() {
        return !isRegainingArmourFromDesummon() && !onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && super.canGuard();
    }

    @Override
    public boolean buttonInputGuard(boolean keyIsDown, Options options) {
        if (getSelfCarryMode()) {
            return false;
        }
        if (activePower == PowerIndex.POWER_1_BLOCK || activePower == PowerIndex.POWER_4_BLOCK) {
            return false;
        }
        return super.buttonInputGuard(keyIsDown, options);
    }

    @Override
    public boolean setPowerBarrageCharge() {
        if (hasHandsOut() || getArmSummonActive() || onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) || isRegainingArmourFromDesummon()) {
            return true;
        }
        animateStand(SilverChariotEntity.BARRAGE_CHARGE);
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE_CHARGE);
        this.poseStand(OffsetIndex.ATTACK);
        this.clashDone = false;
        playBarrageChargeSound();
        return true;
    }

    @Override
    public void updateBarrageCharge() {
        if (this.attackTimeDuring >= this.getBarrageWindup()) {
            ((StandUser) this.self).roundabout$tryPower(PowerIndex.BARRAGE, true);
        }
    }

    @Override
    public void setPowerBarrage() {
        if (hasHandsOut() || getArmSummonActive() || onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
            return;
        }
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE);
        this.poseStand(OffsetIndex.ATTACK);
        this.setAttackTimeMax(this.getBarrageRecoilTime());
        this.setActivePowerPhase(this.getActivePowerPhaseMax());
        animateStand(SilverChariotEntity.BARRAGE);
        playBarrageCrySound();
    }

    @Override
    public boolean isBarrageCharging() {
        return super.isBarrageCharging();
    }

    @Override
    public boolean isBarrageAttacking() {
        return super.isBarrageAttacking();
    }

    @Override
    public boolean isBarraging() {
        return super.isBarraging();
    }

    @Override
    public void standBarrageHit() {
        // super.standBarrageHit();
        if (!isPiloting()) {
            super.standBarrageHit();
            return;
        }
        if (self instanceof Player && isPacketPlayer()) {
            C2SPacketUtil.standBarrageHitPacket(
                    getTargetEntityId2(SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE, actionOrigin(), 50), attackTimeDuring
            );
            if (isBarraging() && attackTimeDuring == getBarrageLength()) {
                attackTimeDuring = -10;
            }
        }
        findDeflectables();
    }

    @Override
    public void barrageImpact(Entity entity, int hitNumber) {
        if (entity != null && moveStarted) {
            moveStarted = false;
            StandEntity stand = getStandEntity(self);
            if (stand != null) {
                stand.setXRot(getLookAtEntityPitch(stand, entity));
                stand.setYRot(getLookAtEntityYaw(stand, entity));
            }
        }
        if ((isPiloting()) && entity != null
                && entity.distanceTo(actionOrigin()) > SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE + 0.75F
        ) {
            entity = null;
        }
        super.barrageImpact(entity, hitNumber);
    }

    @Override
    public void barrageImpact2(Entity entity, boolean lastHit, float knockbackStrength) {
        if (!isPiloting()) {
            super.barrageImpact2(entity, lastHit, knockbackStrength);
            return;
        }
        if (entity instanceof LivingEntity) {
            if (lastHit) takeDeterminedKnockbackWithY(actionOrigin(), entity, knockbackStrength);
            else takeKnockbackUp(entity, knockbackStrength);
        }
    }

    @Override
    public byte chooseBarrageSound() {
        return BARRAGE_CRY_SOUND;
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();

        int startPos = -8;

        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+80,0, "ability.roundabout.silver_chariot_rapier_jab",
                "instruction.roundabout.press_attack", StandIcons.SILVER_CHARIOT_JAB,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos, topPos+99,0, "ability.roundabout.guard",
                "instruction.roundabout.hold_block", StandIcons.SILVER_CHARIOT_GUARD,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+118,0, "ability.roundabout.silver_chariot_offhand_weapon_render",
                "instruction.roundabout.hold_attack_crouch", StandIcons.SILVER_CHARIOT_OFFHAND_WEAPON,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+80,0, "ability.roundabout.silver_chariot_rapier_barrage",
                "instruction.roundabout.barrage", StandIcons.SILVER_CHARIOT_BARRAGE,0,level,bypas));
        /*
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+99,0, "ability.roundabout.kick_barrage",
                "instruction.roundabout.kick_barrage", StandIcons.STAR_PLATINUM_KICK_BARRAGE,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+118,0, "ability.roundabout.forward_barrage",
                "instruction.roundabout.forward_barrage", StandIcons.STAR_PLATINUM_TRAVEL_BARRAGE,1,level,bypas));
        */
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+99, getRapierSpinLevel(), "ability.roundabout.silver_chariot_rapier_spin",
                "instruction.roundabout.press_skill", StandIcons.SILVER_CHARIOT_RAPIER_SPIN,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+118, getRapierSlashLevel(), "ability.roundabout.silver_chariot_rapier_slash",
                "instruction.roundabout.press_skill_crouch", StandIcons.SILVER_CHARIOT_RAPIER_SLASH,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+80,getSlabCuttingLevel(), "ability.roundabout.silver_chariot_slab_cutting",
                "instruction.roundabout.press_skill_block", StandIcons.SILVER_CHARIOT_SLAB_CUTTING,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+99,getControlModeLevel(), "ability.roundabout.silver_chariot_control_mode",
                "instruction.roundabout.press_skill", StandIcons.SILVER_CHARIOT_CONTROL_MODE_ON,2,level,bypas));
        /*
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+99,0, "ability.roundabout.item_grab",
                "instruction.roundabout.press_skill_crouch", StandIcons.STAR_PLATINUM_GRAB_ITEM,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+118,0, "ability.roundabout.mob_grab_sp",
                "instruction.roundabout.press_skill_near_mob", StandIcons.STAR_PLATINUM_GRAB_MOB,2,level,bypas));
        */
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+118,getArmourShedLevel(), "ability.roundabout.silver_chariot_armour_shed",
                "instruction.roundabout.press_skill_block", StandIcons.SILVER_CHARIOT_ARMOUR_OFF,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+80,0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+99,0, "ability.roundabout.fall_brace",
                "instruction.roundabout.press_skill_falling", StandIcons.SILVER_CHARIOT_FALL_BRACE,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+118,0, "ability.roundabout.vault",
                "instruction.roundabout.press_skill_air", StandIcons.SILVER_CHARIOT_VAULT,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+80,getSelfGrabLevel(), "ability.roundabout.silver_chariot_self_grab",
                "instruction.roundabout.press_skill_crouch", StandIcons.SILVER_CHARIOT_SELF_GRAB,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+99,0, "ability.roundabout.silver_chariot_self_throw",
                "instruction.roundabout.press_attack_silver_chariot_self_throw", StandIcons.SILVER_CHARIOT_SELF_THROW,0,level,bypas));
        /*
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+118,getLeapLevel(), "ability.roundabout.stand_leap_rebound",
                "instruction.roundabout.press_skill_rebound", StandIcons.STAND_LEAP_REBOUND_STAR_PLATINUM,3,level,bypas));
        */
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+118,getArmRenderLevel(), "ability.roundabout.silver_chariot_arm_summon",
                "instruction.roundabout.press_skill_block", StandIcons.SILVER_CHARIOT_ARM_SUMMON,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+80,getRapierShotLevel(), "ability.roundabout.silver_chariot_rapier_shot",
                "instruction.roundabout.press_skill", StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+99,getRapierShotLevel(), "ability.roundabout.silver_chariot_rapier_shot_platform",
                "instruction.roundabout.press_skill_crouch", StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE_PLATFORM,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+118,getStatueCuttingLevel(), "ability.roundabout.silver_chariot_statue_cutting",
                "instruction.roundabout.press_skill_block", StandIcons.SILVER_CHARIOT_STATUE_CUTTING,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+80,0, "ability.roundabout.mining",
                "instruction.roundabout.hold_attack", StandIcons.SILVER_CHARIOT_MINING,0,level,bypas));

        /*
        // Jab
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+80,0, "ability.roundabout.silver_chariot_rapier_jab",
                "instruction.roundabout.press_attack", StandIcons.SILVER_CHARIOT_JAB,0,level,bypas));

        // Guard
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos, topPos+99,0, "ability.roundabout.guard",
                "instruction.roundabout.hold_block", StandIcons.SILVER_CHARIOT_GUARD,0,level,bypas));

        // Barrage
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+80,0, "ability.roundabout.silver_chariot_rapier_barrage",
                "instruction.roundabout.barrage", StandIcons.SILVER_CHARIOT_BARRAGE,0,level,bypas));

        // Offhand weapon attack
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+99,0, "ability.roundabout.silver_chariot_offhand_weapon_render",
                "instruction.roundabout.hold_attack_crouch", StandIcons.SILVER_CHARIOT_OFFHAND_WEAPON,0,level,bypas));

        // Offhand weapon attack
        // $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+118,0, "ability.roundabout.silver_chariot_offhand_weapon_render",
        //         "instruction.roundabout.hold_attack_crouch", StandIcons.SILVER_CHARIOT_OFFHAND_WEAPON,0,level,bypas));

        // Dodge
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+99,0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypas));

        // Fall brace
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+99,0, "ability.roundabout.fall_brace",
                "instruction.roundabout.press_skill_falling", StandIcons.SILVER_CHARIOT_FALL_BRACE,3,level,bypas));

        // Vault
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+80,0, "ability.roundabout.vault",
                "instruction.roundabout.press_skill_air", StandIcons.SILVER_CHARIOT_VAULT,3,level,bypas));

        // Arm summon
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+80,getArmRenderLevel(), "ability.roundabout.silver_chariot_arm_summon",
                "instruction.roundabout.press_skill_crouch", StandIcons.SILVER_CHARIOT_ARM_SUMMON,3,level,bypas));

        // Mining
        $$1.add(drawSingleGUIIcon(context,18,leftPos+153+startPos,topPos+99,0, "ability.roundabout.mining",
                "instruction.roundabout.hold_attack", StandIcons.SILVER_CHARIOT_MINING,0,level,bypas));

        // Slab cutting
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+99,getSlabCuttingLevel(), "ability.roundabout.silver_chariot_slab_cutting",
                "instruction.roundabout.press_skill_block", StandIcons.SILVER_CHARIOT_SLAB_CUTTING,1,level,bypas));

        // Statue cutting
        $$1.add(drawSingleGUIIcon(context,18,leftPos+153+startPos,topPos+80,getStatueCuttingLevel(), "ability.roundabout.silver_chariot_statue_cutting",
                "instruction.roundabout.press_skill_block", StandIcons.SILVER_CHARIOT_STATUE_CUTTING,4,level,bypas));

        // Armor shed
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+80,getArmourShedLevel(), "ability.roundabout.silver_chariot_armor_shed",
                "instruction.roundabout.press_skill_block", StandIcons.SILVER_CHARIOT_ARMOUR_OFF,2,level,bypas));

        // Rapier shot
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+118,getRapierShotLevel(), "ability.roundabout.silver_chariot_rapier_shot",
                "instruction.roundabout.press_skill", StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE,4,level,bypas));

        // Rapier shot platform
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+118,getRapierShotLevel(), "ability.roundabout.silver_chariot_rapier_shot_platform",
                "instruction.roundabout.press_skill_crouch", StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE_PLATFORM,4,level,bypas));

        // Rapier shot toggle switch
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+118,getRapierShotLevel(), "ability.roundabout.silver_chariot_rapier_shot_switch_type",
                "instruction.roundabout.press_skill_crouch_block", StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE_TOGGLE_SWITCH,4,level,bypas));

        // Self grab
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+99,getSelfGrabLevel(), "ability.roundabout.silver_chariot_self_grab",
                "instruction.roundabout.press_skill", StandIcons.SILVER_CHARIOT_SELF_GRAB,4,level,bypas));

        // Self grab
        // $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+118,getSelfGrabLevel(), "ability.roundabout.silver_chariot_self_grab",
        //        "instruction.roundabout.press_skill", StandIcons.SILVER_CHARIOT_SELF_GRAB,4,level,bypas));

        // Control mode
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+80,getControlModeLevel(), "ability.roundabout.silver_chariot_control_mode",
                "instruction.roundabout.press_skill", StandIcons.SILVER_CHARIOT_CONTROL_MODE_ON,2,level,bypas));

        // Rapier slash
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+99, getRapierSlashLevel(), "ability.roundabout.silver_chariot_rapier_slash",
                "instruction.roundabout.press_skill_crouch", StandIcons.SILVER_CHARIOT_RAPIER_SLASH,1,level,bypas));

        // Rapier spin
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+80, getRapierSpinLevel(), "ability.roundabout.silver_chariot_rapier_spin",
                "instruction.roundabout.press_skill", StandIcons.SILVER_CHARIOT_RAPIER_SPIN,1,level,bypas));

        // Rebound leap
        // $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+118, getSelfGrabLevel(), "ability.roundabout.stand_leap_rebound",
        //        "instruction.roundabout.press_skill_rebound", StandIcons.SILVER_CHARIOT_STAND_LEAP_REBOUND,3,level,bypas));

        */
        return $$1;
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        /*
        setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        */
        if (isHoldingSneak()) {
            if (isGuarding()) {
                // setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD, true);
                if (canExecuteMoveWithLevel(getSlabCuttingLevel())) {
                    setSkillIcon(context, x, y, 1, StandIcons.SILVER_CHARIOT_SLAB_CUTTING, PowerIndex.SKILL_1_GUARD);
                } else {
                    setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }
                // setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD, true);
                if (canExecuteMoveWithLevel(getArmourShedLevel())) {
                    setSkillIcon(context, x, y, 2, StandIcons.SILVER_CHARIOT_ARMOUR_OFF, PowerIndex.SKILL_2_GUARD);
                } else {
                    setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD, true);
                }
                // setSkillIcon(context, x, y, 3, StandIcons.LOCKED, PowerIndex.NO_CD, true);
                /*
                if (!this.getSelf().onGround() && canVault()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_VAULT, PowerIndex.GLOBAL_DASH);
                } else if (canFallBrace()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_FALL_BRACE, PowerIndex.NO_CD);
                } else {
                    setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
                }
                */
                LockedOrNot(context, x, y, 3, StandIcons.SILVER_CHARIOT_ARM_SUMMON, PowerIndex.SKILL_EXTRA,getArmRenderLevel());
                // setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
                // setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD, true);
                if (canExecuteMoveWithLevel(getStatueCuttingLevel())) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_STATUE_CUTTING, PowerIndex.SKILL_4_GUARD);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                /*
                if (canExecuteMoveWithLevel(getRapierShotLevel()) && getSwordProjectileType() == SilverChariotSwordProjectile.BASE_SHOT) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE, PowerIndex.SKILL_4_CROUCH_GUARD);
                } else if (canExecuteMoveWithLevel(getRapierShotLevel()) && getSwordProjectileType() == SilverChariotSwordProjectile.PLATFORM_SHOT) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE_PLATFORM, PowerIndex.SKILL_4_CROUCH_GUARD);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }
                */
            } else {
                // setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                if (canExecuteMoveWithLevel(getRapierSlashLevel())) {
                    setSkillIcon(context, x, y, 1, StandIcons.SILVER_CHARIOT_RAPIER_SLASH, PowerIndex.SKILL_1_SNEAK);
                } else {
                    setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD, true);
                }

                if (canExecuteMoveWithLevel(getControlModeLevel()) && !isPiloting()) {
                    setSkillIcon(context, x, y, 2, StandIcons.SILVER_CHARIOT_CONTROL_MODE_OFF, PowerIndex.SKILL_2);
                } else if (canExecuteMoveWithLevel(getControlModeLevel()) && isPiloting()) {
                    setSkillIcon(context, x, y, 2, StandIcons.SILVER_CHARIOT_CONTROL_MODE_ON, PowerIndex.SKILL_2);
                } else {
                    setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                // LockedOrNot(context, x, y, 3, StandIcons.SILVER_CHARIOT_ARM_SUMMON, PowerIndex.SKILL_EXTRA,getArmRenderLevel());

                /*
                if (!hasHandsOut()) {
                    if (canExecuteMoveWithLevel(getSelfGrabLevel())) {
                        setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_SELF_GRAB, PowerIndex.SKILL_3_GUARD);
                    } else {
                        setSkillIcon(context, x, y, 3, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                    }
                } else {
                    LockedOrNot(context, x, y, 3, StandIcons.SILVER_CHARIOT_ARM_SUMMON, PowerIndex.SKILL_EXTRA,getArmRenderLevel());
                }
                */

                /*
                if (!this.getSelf().onGround() && canVault()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_VAULT, PowerIndex.GLOBAL_DASH);
                } else if (canFallBrace()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_FALL_BRACE, PowerIndex.NO_CD);
                }
                */

                if (canExecuteMoveWithLevel(getSelfGrabLevel())) {
                    boolean jojoveinLikeKeys = !ClientNetworking.getAppropriateConfig().generalStandSettings.standJumpAndDashShareCooldown;
                    if (jojoveinLikeKeys) {
                        setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_SELF_GRAB, PowerIndex.SKILL_3);
                    } else {
                        setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_SELF_GRAB, PowerIndex.GLOBAL_DASH);
                    }
                } else {
                    setSkillIcon(context, x, y, 3, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                if (this.canExecuteMoveWithLevel(this.getRapierShotLevel())) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE_PLATFORM, PowerIndex.SKILL_4);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                /*
                if (this.canExecuteMoveWithLevel(this.getRapierShotLevel()) && getSwordProjectileType() == SilverChariotSwordProjectile.BASE_SHOT) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE, PowerIndex.SKILL_4_SNEAK);
                } else if (this.canExecuteMoveWithLevel(this.getRapierShotLevel()) && getSwordProjectileType() == SilverChariotSwordProjectile.PLATFORM_SHOT) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE_PLATFORM, PowerIndex.SKILL_4_SNEAK);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }
                */
            }
        } else {
            if (isGuarding()) {
                if (canExecuteMoveWithLevel(getSlabCuttingLevel())) {
                    setSkillIcon(context, x, y, 1, StandIcons.SILVER_CHARIOT_SLAB_CUTTING, PowerIndex.SKILL_1_GUARD);
                } else {
                    setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                if (canExecuteMoveWithLevel(getArmourShedLevel())) {
                    setSkillIcon(context, x, y, 2, StandIcons.SILVER_CHARIOT_ARMOUR_OFF, PowerIndex.SKILL_2_GUARD);
                } else {
                    setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD, true);
                }

                LockedOrNot(context, x, y, 3, StandIcons.SILVER_CHARIOT_ARM_SUMMON, PowerIndex.SKILL_EXTRA,getArmRenderLevel());

                // setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);

                if (canExecuteMoveWithLevel(getStatueCuttingLevel())) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_STATUE_CUTTING, PowerIndex.SKILL_4_GUARD);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                // if (!this.getSelf().onGround() && canVault()) {
                /*
                if (canVault()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_VAULT, PowerIndex.GLOBAL_DASH);
                } else if (canFallBrace()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_FALL_BRACE, PowerIndex.NO_CD);
                } else {
                    setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
                }
                */
            } else {
                if (canExecuteMoveWithLevel(getRapierSpinLevel())) {
                    setSkillIcon(context, x, y, 1, StandIcons.SILVER_CHARIOT_RAPIER_SPIN, PowerIndex.SKILL_1);
                } else {
                    setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                if (canExecuteMoveWithLevel(getControlModeLevel()) && !isPiloting()) {
                    setSkillIcon(context, x, y, 2, StandIcons.SILVER_CHARIOT_CONTROL_MODE_OFF, PowerIndex.SKILL_2);
                } else if (canExecuteMoveWithLevel(getControlModeLevel()) && isPiloting()) {
                    setSkillIcon(context, x, y, 2, StandIcons.SILVER_CHARIOT_CONTROL_MODE_ON, PowerIndex.SKILL_2);
                } else {
                    setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                // if (!this.getSelf().onGround() && canVault()) {

                if (canVault()) {
                    if (midVault){
                        if (canVault2()){
                            setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_VAULT,
                                    PowerIndex.NONE);
                        } else {
                            setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_VAULT_2,
                                    PowerIndex.NONE);
                        }
                    } else {
                        if (canVault2()){
                            setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_VAULT,
                                    PowerIndex.GLOBAL_DASH);
                        } else {
                            setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_VAULT_2,
                                    PowerIndex.GLOBAL_DASH);
                        }
                    }
                } else if (canFallBrace()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_FALL_BRACE, PowerIndex.NO_CD);
                } else {
                    setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
                }

                if (this.canExecuteMoveWithLevel(this.getRapierShotLevel())) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE, PowerIndex.SKILL_4);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }

                /*
                if (canVault()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_VAULT, PowerIndex.GLOBAL_DASH);
                } else if (canFallBrace()) {
                    setSkillIcon(context, x, y, 3, StandIcons.SILVER_CHARIOT_FALL_BRACE, PowerIndex.NO_CD);
                } else {
                    setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
                }
                */

                /*
                if (canExecuteMoveWithLevel(getRapierSpinLevel())) {
                    setSkillIcon(context, x, y, 1, StandIcons.SILVER_CHARIOT_RAPIER_SPIN, PowerIndex.SKILL_1);
                } else {
                    setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }
                */

                /*
                if (this.canExecuteMoveWithLevel(this.getRapierShotLevel()) && getSwordProjectileType() == SilverChariotSwordProjectile.BASE_SHOT) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE, PowerIndex.SKILL_4_SNEAK);
                } else if (this.canExecuteMoveWithLevel(this.getRapierShotLevel()) && getSwordProjectileType() == SilverChariotSwordProjectile.PLATFORM_SHOT) {
                    setSkillIcon(context, x, y, 4, StandIcons.SILVER_CHARIOT_SWORD_PROJECTILE_PLATFORM, PowerIndex.SKILL_4_SNEAK);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }
                */
            }
        }
    }

    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        boolean holdSneak = isHoldingSneak();
        boolean isGuard = isGuarding();
        boolean hasRapier = !onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX);
        if (isRegainingArmourFromDesummon()) {
            return true;
        }
        if (hasHandsOut() || getArmSummonActive()) {
            if (slot == 1 || slot == 2 || (slot == 4 && isGuarding())){
                return true;
            }
            /*
            if (slot == 3 && holdSneak) {
                return true;
            }
            if (slot != 3) {
                return true;
            }
            */
        }
        if ((!hasRapier || !canCreateSlab()) && slot == 1 && isGuard) {
            return true;
        }
        if ((!hasRapier || !canCreateStatue()) && slot == 4 && isGuard) {
            return true;
        }
        return super.isAttackIneptVisually(activeP, slot);
    }

    @Override
    public void renderAttackHud(GuiGraphics context, Player playerEntity, int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount, float flashAlpha, float otherFlashAlpha) {
        if (isRegainingArmourFromDesummon()) {
            return;
        }

        StandUser standUser = ((StandUser) playerEntity);
        boolean standOn = PowerTypes.hasStandActive(playerEntity);
        int j = scaledHeight / 2 - 7 - 4;
        int k = scaledWidth / 2 - 8;

        float attackTimeDuring = standUser.roundabout$getAttackTimeDuring();
        if (standOn && standUser.roundabout$isClashing()) {
            int ClashTime = 15 - Math.round((attackTimeDuring / 60) * 15);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);

        } else if (standOn && standUser.roundabout$getStandPowers().isBarrageAttacking() && attackTimeDuring > -1) {
            int ClashTime = 15 - Math.round((attackTimeDuring / standUser.roundabout$getStandPowers().getBarrageLength()) * 15);

            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);

        } else if (standOn && standUser.roundabout$getStandPowers().isBarrageCharging()) {
            int ClashTime = Math.round((attackTimeDuring / standUser.roundabout$getStandPowers().getBarrageWindup()) * 15);

            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);

        } else {
            int barTexture = 0;
            Entity TE = standUser.roundabout$getStandPowers().getTargetEntity(playerEntity, -1, getPunchAngle());

            float attackTimeMax = standUser.roundabout$getAttackTimeMax();
            if (attackTimeMax > 0) {
                float attackTime = standUser.roundabout$getAttackTime();
                float finalATime = attackTime / attackTimeMax;
                if (finalATime <= 1) {


                    if (standUser.roundabout$getActivePowerPhase() == standUser.roundabout$getActivePowerPhaseMax()) {
                        barTexture = 24;
                    } else {
                        if (TE != null) {
                            barTexture = 12;
                        } else {
                            barTexture = 18;
                        }
                    }


                    context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
                    int finalATimeInt = Math.round(finalATime * 15);
                    context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, finalATimeInt, 6);


                }
            }
            if (standOn) {
                if (TE != null) {
                    if (barTexture == 0) {
                        boolean converted = false;
                        if (!converted) {
                            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);
                        } else {
                            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 82, 15, 6);
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean shouldRenderPilotingHud() {
        return false;
    }

    @Override
    public boolean replaceHudActively() {
        return isPiloting() || isUsableMountEntity(mountEntity);
    }

    @Override
    public void getReplacementHUD(GuiGraphics context, Player cameraPlayer, int screenWidth, int screenHeight, int x, boolean removeNum) {
        if (isUsableMountEntity(this.mountEntity)) {
            int hoverTicks = mountEntity.getHoverTicks();
            int maxHoverTicks = mountEntity.getMaxHoverTicks();
            if (hoverTicks > maxHoverTicks) {
                hoverTicks = maxHoverTicks;
            }
            int width = Mth.clamp((int) Math.ceil(182.0D * hoverTicks / maxHoverTicks), 0, 182);
            int y = screenHeight - 29;
            context.blit(StandIcons.JOJO_ICONS, x, y, 0, 131, 182, 5);
            if (width > 0) context.blit(StandIcons.JOJO_ICONS, x, y, 0, 136, width, 5);
            /*
            if (stand instanceof SilverChariotEntity silverChariot) {
                carryNoGravityTicks = silverChariot.getNoGravityCarryTicks();
                maxCarryNoGravityTicks = silverChariot.getMaxNoGravityCarryTicks();
            }
            */

            return;
        } else if (isPiloting()) {
            StandHudRender.renderDistanceHUDPilotingCube(context, cameraPlayer, screenWidth, screenHeight, x, getPilotingStand());
            return;
        }
        super.getReplacementHUD(context, cameraPlayer, screenWidth, screenHeight, x, removeNum);
    }

    // Client side
    @Override
    public void powerActivate(PowerContext context) {
        /**Making dash usable on both key presses*/
        switch (context)
        {
            case SKILL_1_NORMAL -> {
                // Look at PowersMagiciansRed code

                // TODO: Implement rapier spin ability
                rapierSpinClient();

                // Might implement forward barrage with 3 block range
            }
            case SKILL_1_CROUCH -> {
                // TODO: Implement rapier slash ability
                rapierSlashClient();
            }
            case SKILL_1_GUARD -> {
                // TODO: Implement slab cutting ability
                slabCuttingClient();
            }
            case SKILL_1_CROUCH_GUARD -> {
                // Might implement another ability here
                slabCuttingClient();
            }
            case SKILL_2_NORMAL -> {
                // TODO: Implement control mode ability
                // controlModeZero();
                toggleControlModeClient();
            }
            case SKILL_2_CROUCH -> {
                // Might implement another ability here
                // armRenderClient();
                toggleControlModeClient();
            }
            case SKILL_2_GUARD -> {
                // TODO: Implement armor shed ability
                armourShedClient();
            }
            case SKILL_2_CROUCH_GUARD -> {
                // Might implement another ability here
                armourShedClient();
            }
            case SKILL_3_NORMAL -> {
                tryToDashClient();
            }
            case SKILL_3_CROUCH -> {
                // TODO: Implement carry self ability
                selfGrabClient();
                // rapierShotPlatformClient();
                // armRenderClient();
            }
            case SKILL_3_GUARD -> {
                // TODO: Implement Silver Chariot arm render ability
                // armRenderClient();
                armSummonClient();
                // tryToDashClient();
            }
            case SKILL_3_CROUCH_GUARD -> {
                // Might implement another ability here
                // tryToDashClient();
                armSummonClient();
            }
            case SKILL_4_NORMAL -> {
                // TODO: Implement rapier shot ability
                rapierShotClient();
                // selfGrabClient();
                /*
                if (this.getSwordProjectileType() == SilverChariotSwordProjectile.BASE_SHOT) {
                    rapierShotClient();
                } else {
                    rapierShotPlatformClient();
                }
                */
            }
            case SKILL_4_CROUCH -> {
                // TODO: Implement platform rapier shot ability
                rapierShotPlatformClient();
                // rapierShotClient();
                /*
                if (this.getSwordProjectileType() == SilverChariotSwordProjectile.BASE_SHOT) {
                    rapierShotClient();
                } else {
                    rapierShotPlatformClient();
                }
                */
            }
            case SKILL_4_GUARD -> {
                // TODO: Implement statue cutting ability
                statueCuttingClient();
                // armRenderClient();
            }
            case SKILL_4_CROUCH_GUARD -> {
                // Might implement another ability here
                statueCuttingClient();
                // rapierShotSelectClient();
            }
        }
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move) {
            case PowerIndex.BOUNCE -> {
                return this.vault2();
            }
            case SILVER_CHARIOT_RAPIER_SPIN -> {
                // rapierSpinCharge();
                rapierSpinServer();
                return true;
            }
            case PowerIndex.POWER_1_SNEAK -> {
                rapierSlashServer();
                return true;
            }
            case PowerIndex.POWER_1_BLOCK -> {
                slabCuttingServer();
                return true;
            }
            case PowerIndex.POWER_4_BLOCK -> {
                statueCuttingServer();
                return true;
            }
            case SILVER_CHARIOT_ARM_SUMMON -> {
                // armRenderServer();
                armSummonServer();
                return true;
            }
            case PowerIndex.EXTRA -> {
                return this.fallBraceInit();
            }
            case PowerIndex.FALL_BRACE_FINISH -> {
                return this.fallBrace();
            }
            case PowerIndex.VAULT -> {
                return this.vault();
            }
            case PowerIndex.POWER_2_BLOCK -> {
                this.armourShedServer();
                return true;
            }
            case PowerIndex.SNEAK_ATTACK -> {
                return this.setOffhandWeaponHit();
            }
            case PowerIndex.SNEAK_ATTACK_CHARGE -> {
                return this.setOffhandWeaponAttack();
            }
            case SILVER_CHARIOT_RAPIER_SHOT -> {
                this.rapierShotServer();
                return true;
            }
            case SILVER_CHARIOT_RAPIER_SHOT_HOLD -> {
                this.rapierShotCharge();
                return true;
            }
            case SILVER_CHARIOT_RAPIER_SHOT_PLATFORM -> {
                this.rapierShotPlatformServer();
                return true;
            }
            case SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD ->  {
                this.rapierShotPlatformCharge();
                return true;
            }
            case SILVER_CHARIOT_CONTROL_MODE -> {

            }
            case SILVER_CHARIOT_SELF_GRAB -> {
                selfGrabServer();
                return true;
            }
            case SILVER_CHARIOT_THROW_USER -> {
                return selfThrowServer();
            }
        }
        return super.setPowerOther(move, lastMove);
    }

    @Override
    public boolean tryPower(int move, boolean forced) {
        /*
        if (!this.self.level().isClientSide && (this.isBarraging() || this.isClashing()) && (move != PowerIndex.BARRAGE && move != PowerIndex.BARRAGE_CLASH
                && move != PowerIndex.BARRAGE_CHARGE)){
            this.stopSoundsIfNearby(SoundIndex.BARRAGE_SOUND_GROUP, 100,false);
        }
        */
        if (moveStarted) moveStarted = false;
        if (move == PowerIndex.BARRAGE_CHARGE_2 || move == PowerIndex.BARRAGE_2) return false;
        if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SPIN) {
            this.stopSoundsIfNearby(RAPIER_SPIN_SOUND, 100, false);
        }
        /*
        if (!this.self.level().isClientSide() && this.getActivePower() == SILVER_CHARIOT_RAPIER_SPIN) {
            this.stopSoundsIfNearby(RAPIER_SPIN_SOUND, 100, false);
        }
        */
        if (move == SILVER_CHARIOT_SWORD_PROJECTILE_TYPE_CHANGE) {
            swordProjectileToggle();
        }
        if (!this.getSelf().level().isClientSide() && move == SILVER_CHARIOT_THROW_USER && this.isClashing()) {
            ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
            ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(true);
        }
        if (move == SILVER_CHARIOT_PILOT_DODGE) {
            if (this.getStandEntity(self) != null && this.getStandEntity(self) instanceof SilverChariotEntity SCE) {
                if (!SCE.level().isClientSide()) {
                    sendParticlesIfPossible(self.level(), ModParticles.AIR_CRACKLE,
                            SCE.getX(), SCE.getY(), SCE.getZ(),
                            0, 0, 0, 0, 0);
                }
            }
        }
        return super.tryPower(move, forced);
    }

    @Override
    public void updateUniqueMoves() {
        if (this.getActivePower() == PowerIndex.BARRAGE_CHARGE) {
            this.updateBarrageCharge();
        } else if (this.getActivePower() == PowerIndex.BARRAGE) {
            this.updateBarrage();
        } else if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SPIN) {
            this.updateRapierSpin();
        } else if (this.getActivePower() == PowerIndex.SNEAK_ATTACK) {
            this.updateOffhandWeaponAttack();
        } else if (this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
            this.updateOffhandWeaponAttackCharge();
        } else if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_HOLD) {
            // this.updateRapierShotCharge();
        } else if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD) {
            // this.updateRapierShotPlatformCharge();
        } else if (this.getActivePower() == PowerIndex.POWER_4_BLOCK) {
            this.updateStatueCutting();
        }
        super.updateUniqueMoves();
    }

    @Override
    public boolean tryTripleIntPower(int move, boolean forced, int chargeTime, int move2, int move3) {
        return super.tryTripleIntPower(move, forced, chargeTime, move2, move3);
    }

    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime) {
        if (move == PowerIndex.SNEAK_ATTACK) {
            this.chargedFinal = chargeTime;
        }
        if (move == SILVER_CHARIOT_CONTROL_MODE) {
            StandEntity stand = getStandEntity(self);
            if (chargeTime != 0 && (!isUsableStand(stand) || stand.getId() != chargeTime
                    || !getStandUserSelf().roundabout$getActive() || !isWithinRemoteRange(stand))) {
                if (self instanceof ServerPlayer player) {
                    S2CPacketUtil.sendIntPowerDataPacket(player, SILVER_CHARIOT_CONTROL_MODE, 0);
                }
                return false;
            }
            setPiloting(chargeTime);
            setRemoteControlMode(chargeTime != 0);
            return true;
        }
        if (move == SILVER_CHARIOT_SELF_GRAB) {
            this.setSelfCarryMode(chargeTime != 0);
            if (this.getStandEntity(self) instanceof SilverChariotEntity SCE) {
                SCE.setSelfCarryMode(chargeTime != 0);
            }
            return true;
        }
        if (move == SILVER_CHARIOT_ARMOURED) {
            setArmoured(chargeTime != 0);
            if (this.getStandEntity(self) instanceof SilverChariotEntity SCE) {
                SCE.setArmoured(chargeTime != 0);
            }
            return true;
        }
        if (move == SILVER_CHARIOT_REGAINING_ARMOUR_FROM_DESUMMON) {
            setRegainingArmourFromDesummon(chargeTime != 0);
            return true;
        }
        if (move == SILVER_CHARIOT_HAS_RAPIER) {
            setHasRapier(chargeTime != 0);
            if (this.getStandEntity(self) instanceof SilverChariotEntity SCE) {
                SCE.setHasRapier(chargeTime != 0);
            }
            return true;
        }
        return super.tryIntPower(move, forced, chargeTime);
    }

    @Override
    public void updatePowerInt(byte activePower, int data) {
        StandEntity stand = getStandEntity(self);
        switch (activePower) {
            case SILVER_CHARIOT_CONTROL_MODE -> {
                if (data == 0) {
                    setPiloting(0);
                    // return;
                }
            }
            case SILVER_CHARIOT_HAS_RAPIER -> {
                setHasRapier(data != 0);
                if (stand instanceof SilverChariotEntity SCE) {
                    SCE.setHasRapier(data != 0);
                }
            }
            case SILVER_CHARIOT_ARMOURED -> {

            }
            case SILVER_CHARIOT_REGAINING_ARMOUR_FROM_DESUMMON -> {

            }
        }
        /*
        if (activePower == SILVER_CHARIOT_CONTROL_MODE && data == 0) {
            setPiloting(0);
            return;
        }
        if (activePower == SILVER_CHARIOT_SELF_GRAB) {
            // setSelfCarryMode(data != 0);
            // return;
        }
        if (activePower == SILVER_CHARIOT_ARMOURED) {
            // setArmoured(data != 0);
            // return;
        }
        if (activePower == SILVER_CHARIOT_REGAINING_ARMOUR_FROM_DESUMMON) {
            // setRegainingArmourFromDesummon(data != 0);
            // return;
        }
        if (activePower == SILVER_CHARIOT_HAS_RAPIER) {
            // setHasRapier(data != 0);
            // return;
        }
        */
        super.updatePowerInt(activePower, data);
    }

    @Override
    public void updateIntMove(int in) {
        super.updateIntMove(in);
    }

    @Override
    public boolean setPowerNone() {
        /*
        this.attackTimeDuring = -1;
        this.setActivePower(PowerIndex.NONE);
        poseStand(OffsetIndex.FOLLOW);
        StandEntity stand = this.getStandEntity(this.self);
        if (stand instanceof SilverChariotEntity silverChariot) {

        }
        animateStand(SilverChariotEntity.IDLE);
        return true;
        */
        boolean detached = hasDetachedStand();
        // boolean result = super.setPowerNone();
        this.setAttackTimeDuring(-1);
        this.setActivePower(PowerIndex.NONE);
        /*
        if (this.getSelfCarryMode()) {
            poseStand(OffsetIndex.BENEATH_CARRY_IDLE);
            animateStand(SilverChariotEntity.IDLE);
        } else {
        */
        poseStand(OffsetIndex.FOLLOW);
        animateStand(StandEntity.IDLE);
        // }
        if (detached && getStandEntity(self) instanceof FollowingStandEntity following) {
            following.setOffsetType(OffsetIndex.LOOSE);
            // poseStand(OffsetIndex.BENEATH_2);
        }
        // this.getStandUserSelf().roundabout$setStandAnimation(StandEntity.IDLE);
        // return result;
        return true;
    }

    @Override
    public void buttonInputBarrage(boolean keyIsDown, Options options) {
        if (isRegainingArmourFromDesummon() || onCooldown(PowerIndex.SKILL_4)) {
            return;
        }
        if (keyIsDown && (getAttackTime() >= getAttackTimeMax()
                || getActivePowerPhase() != getActivePowerPhaseMax())) {
            tryPower(PowerIndex.BARRAGE_CHARGE, true);
            tryPowerPacket(PowerIndex.BARRAGE_CHARGE);
        }
        // super.buttonInputBarrage(keyIsDown, options);
    }

    public boolean holdDownClick = false;

    public static final int MAX_SELF_THROW_BUTTON_ATTACK_GRACE_TICKS = 100;
    private int selfThrowButtonAttackGraceTicks = 0;

    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (this.selfThrowButtonAttackGraceTicks > 3) {
            // return;
        }
        if (freezeAttackInput > 0) {
            return;
        }
        if (isRegainingArmourFromDesummon()) {
            return;
        }
        /*
        if (keyIsDown && (activePower == SILVER_CHARIOT_SELF_GRAB)) {
            StandEntity standEntity = this.getStandEntity(self);
            if (freezeAttackInput > -1) {
                // this.freezeAttackInput = 1;
            }
            if (freezeAttackInput < 0) {
                if (isUsableMountEntity(mountEntity)) {
                    this.freezeAttackInput = 1;
                    consumeClickInput = true;
                }
            }

            if (isUsableMountEntity(mountEntity)) {
                mountEntity.ejectPassengers();
                mountEntity.discard();
                mountEntity = null;
            }

            bigLeap(this.getSelf(), 20, 1);

            ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
            ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(true);
            ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_THROW_USER, true);
            tryPowerPacket(SILVER_CHARIOT_THROW_USER);
            animateStand(SilverChariotEntity.SC_USER_THROW);
            poseStand(OffsetIndex.LOOSE_NOLEAN);

            this.tryPower(PowerIndex.ATTACK, true);
            tryPowerPacket(PowerIndex.ATTACK);
            return;
        }
        */
        if (onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
            // return;
        }
        if ((hasArmsOut || armSummonActive) && !onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
            if (keyIsDown) {
                if (activePowerPhase == 0) {
                    this.tryPower(PowerIndex.ATTACK);
                }
            }
            holdDownClick = false;
            return;
        }
        if (!consumeClickInput) {
            if (!holdDownClick) {
                if (keyIsDown) {
                    if (!this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
                        if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_HOLD) {
                            tryPower(SILVER_CHARIOT_RAPIER_SHOT, true);
                            tryPowerPacket(SILVER_CHARIOT_RAPIER_SHOT);
                            return;
                        } else if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD) {
                            tryPower(SILVER_CHARIOT_RAPIER_SHOT_PLATFORM, true);
                            tryPowerPacket(SILVER_CHARIOT_RAPIER_SHOT_PLATFORM);
                            return;
                        }
                    }
                }
            }
        }
        if (holdDownClick) {
            if (!keyIsDown) {
                if (activePower == PowerIndex.SNEAK_ATTACK_CHARGE) {
                    int chargeTime = attackTimeDuring;
                    tryIntPower(PowerIndex.SNEAK_ATTACK, true, chargeTime);
                    tryIntPowerPacket(PowerIndex.SNEAK_ATTACK, chargeTime);
                }
                holdDownClick = false;
            }
            return;
        }
        if (!keyIsDown) return;
        if (!isHoldingSneak()) {
            super.buttonInputAttack(true, options);
        } else if (canAttack()) {
            tryPower(PowerIndex.SNEAK_ATTACK_CHARGE, true);
            tryPowerPacket(PowerIndex.SNEAK_ATTACK_CHARGE);
            holdDownClick = true;
        } else {
            super.buttonInputAttack(true, options);
        }
        /*
        if (!consumeClickInput) {
            if (holdDownClick) {
                if (keyIsDown) {

                } else {
                    if (this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
                        int atd = this.getAttackTimeDuring();
                        this.tryIntPower(PowerIndex.SNEAK_ATTACK, true, atd);
                        tryIntPowerPacket(PowerIndex.SNEAK_ATTACK, atd);
                    }
                    holdDownClick = false;
                }
            } else {
                if (keyIsDown) {
                    if (!isHoldingSneak()) {
                        super.buttonInputAttack(keyIsDown, options);
                    } else {
                        if (this.canAttack()) {
                            this.tryPower(PowerIndex.SNEAK_ATTACK_CHARGE, true);
                            holdDownClick = true;
                            tryPowerPacket(PowerIndex.SNEAK_ATTACK_CHARGE);
                        } else {
                            super.buttonInputAttack(keyIsDown, options);
                        }
                    }
                }
            }
        } else {
            if (!keyIsDown) {
                consumeClickInput = false;
            }
        }
        */
        super.buttonInputAttack(keyIsDown, options);
    }

    @Override
    public void handleStandAttack(Player player, Entity target) {
        /*
        if (isRegainingArmourFromDesummon() || onCooldown(PowerIndex.SKILL_4)) {
            return;
        }
        */
        if (this.getActivePower() == PowerIndex.SNEAK_ATTACK) {
            this.offhandWeaponHitImpact(target);
        }
        super.handleStandAttack(player, target);
    }

    @Override
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos blockPos) {
        if (move == SILVER_CHARIOT_RAPIER_SPIN) {
            this.grabBlock = blockPos;
            return tryPower(move, forced);
        }
        if (move == PowerIndex.BOUNCE) {
            savePos = blockPos;
            return tryPower(move, forced);
        }
        return super.tryBlockPosPower(move, forced, blockPos);
    }

    private Vec3 posPower = null;

    @Override
    public boolean tryPosPower(int move, boolean forced, Vec3 pos) {
        return super.tryPosPower(move, forced, pos);
    }

    @Override
    public void timeTick() {
        super.timeTick();
    }

    @Override
    public float getPunchStrength(Entity entity) {
        if (this.getReducedDamage(entity)){
            // return 1.3125F;
            return levelupDamageMod(1.35F * this.getAttackMultOnPlayers() * 0.01F * getPunchDamageModifier());
        } else {
            // return 3.75F;
            return levelupDamageMod(5F * this.getAttackMultOnMobs() * 0.01F * getPunchDamageModifier());
        }
    }

    @Override
    public float getHeavyPunchStrength(Entity entity) {
        if (this.getReducedDamage(entity)) {
            // return 1.875F;
            return levelupDamageMod(1.75F * this.getAttackMultOnPlayers() * 0.01F * getPunchDamageModifier());
        } else {
            // return 4.5F;
            return levelupDamageMod(6F * this.getAttackMultOnMobs() * 0.01F * getPunchDamageModifier());
        }
    }

    @Override
    public float getBarrageDamageMob() {
        return 20F * getBarrageDamageModifier();
    }

    @Override
    public float getBarrageDamagePlayer() {
        return 9F * getBarrageDamageModifier();
    }

    @Override
    public float getBarrageHitStrength(Entity entity) {
        float str = super.getBarrageHitStrength(entity);
        if (str > 0.005F) {
            if (this.getReducedDamage(entity)) {
                str *= levelupDamageMod(this.getAttackMultOnPlayers() * 0.01F);
            } else {
                str *= levelupDamageMod(this.getAttackMultOnMobs() * 0.01F);
            }
        }
        if (entity instanceof LivingEntity){
            if (str >= ((LivingEntity) entity).getHealth() && ClientNetworking.getAppropriateConfig().generalStandSettings.barragesOnlyKillOnLastHit){
                if (entity instanceof Player) {
                    str = 0.00001F;
                } else {
                    str = 0F;
                }
            }
        }
        return str;
    }

    @Override
    public float getBarrageFinisherStrength(Entity entity) {
        float str = super.getBarrageFinisherStrength(entity) * getBarrageDamageModifier();
        if (this.getReducedDamage(entity)) {
            str *= levelupDamageMod(this.getAttackMultOnPlayers() * 0.01F);
        } else {
            str *= levelupDamageMod(this.getAttackMultOnMobs() * 0.01F);
        }
        return str;
    }

    private int tickCount = 0;

    @Override
    public void tickPower() {
        StandEntity stand = this.getStandEntity(self);
        Level level = this.self.level();
        boolean isClient = level.isClientSide();

        if (isUsableMountEntity(mountEntity) && activePower != SILVER_CHARIOT_SELF_GRAB) {
            mountEntity.ejectPassengers();
            mountEntity.discard();
            mountEntity = null;
        }

        if (!isClient) {
            if (!onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !hasRapier) {
                hasRapier = true;
                if (stand instanceof SilverChariotEntity SCE) {
                    SCE.setHasRapier(true);
                }
                syncRapierStatus(RAPIER_ACTIVE);
            }

            if (PowerTypes.hasHandsActive(self)) {
                StandUser userSelf = getStandUserSelf();
                byte animationType = userSelf.roundabout$getStandAnimation();
                if (animationType > 0) {
                    if (animationType == SilverChariotEntity.SC_GUARD_HIT) {
                        userSelf.roundabout$setStandAnimation(NONE);
                    }
                }
            }
            if (hardBlocker > 0){
                hardBlocker--;
            }

            if (this.selfThrowButtonAttackGraceTicks > 0) {
                this.selfThrowButtonAttackGraceTicks--;
            }
        }

        if (midVault){
            if (self.onGround() || self.isInWater() || self.onClimbable() || !((IEntityAndData)self).rdbt$getStuckSpeedMultiplier().equals(Vec3.ZERO)){
                midVault = false;
            }
        }

        if (this.self.isAlive() && !this.self.isRemoved()) {
            if (freezeAttackInput > -1) {
                freezeAttackInput--;
            }

            if (!this.self.level().isClientSide()) {
                if (stand != null &&
                        (
                                this.getActivePower() == SILVER_CHARIOT_SELF_GRAB ||
                                this.getActivePower() == SILVER_CHARIOT_THROW_USER
                        ) && this.getAttackTimeDuring() >= 0
                        && !isUsableMountEntity(mountEntity)
                ) {
                    ((StandUser)this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    animateStand(StandEntity.IDLE);
                    mountEntity.ejectPassengers();
                    mountEntity.discard();
                    mountEntity = null;
                }
            }
        }

        if (getRegainingArmourFromDesummon()) {
            if (!this.self.level().isClientSide()) {
                if (stand instanceof SilverChariotEntity SCE) {
                    // SCE.setArmoured(true);
                }
                // this.setArmoured(true);
                // this.setRegainingArmourFromDesummon(false);
            }
            if (stand instanceof SilverChariotEntity SCE) {
                SCE.setArmoured(true);
            }
            this.setArmoured(true);
            this.setRegainingArmourFromDesummon(false);
            this.sealFromArmorShed();
            this.regenGuard();
            this.getStandUserSelf().roundabout$setGuardPoints(getMaxGuardPoints());
        }
        if (this.hasFullGuard() && getRegainingArmourFromDesummon()) {
            // regainingArmourFromDesummon = false;
            // setRegainingArmourFromDesummon(false);
            // setArmoured(true);
            // this.getStandUserSelf().roundabout$setActive(false);
            // this.getStandUserSelf().roundabout$setActive(true);
        }
        if (!self.level().isClientSide() && this.getSelfCarryMode()) {
            if (this.self.getVehicle() == null) {
                // SilverChariotMountEntity scme = ModEntities.SC_MOUNT.create(self.level());
                // this.self.startRiding(scme, true);
            }
        } else if (!self.level().isClientSide() && !this.getSelfCarryMode()) {
            if (this.self.getVehicle() instanceof SilverChariotMountEntity scme) {
                // this.self.stopRiding();
                // scme.discard();
            }
        }

        if (self instanceof Player player && self.level().isClientSide() && isPacketPlayer()) {
            int controlledId = ((IPlayerEntity) player).roundabout$getControlling();
            Entity controlled = self.level().getEntity(controlledId);
            if (isPiloting() && controlled instanceof LivingEntity living && living.isAlive() && !living.isRemoved()) {
                if (isWithinRemoteRange(living)) {
                    SilverChariotClient.enforceCamera(living);
                } else {
                    exitControlModeClient();
                }
            } else if (controlledId != 0) {
                exitControlModeClient();
            } else {
                SilverChariotClient.exitIfInactive();
            }
        }

        if (!this.self.level().isClientSide()) {
            tickControlModeServer();
        }
        super.tickPower();
    }

    private void tickControlModeServer() {
        if (!(self instanceof ServerPlayer player)) {
            return;
        }
        int controlledId = ((IPlayerEntity) player).roundabout$getControlling();
        if (controlledId == 0) {
            return;
        }
        StandEntity stand = getStandEntity(self);
        Entity controlled = self.level().getEntity(controlledId);
        boolean valid = stand != null && controlled != null && controlled.is(stand)
                && stand.isAlive() && !stand.isRemoved()
                && ((StandUser) self).roundabout$getActive()
                && isWithinRemoteRange(stand);
        if (valid) {
            return;
        }
        setPiloting(0);
        S2CPacketUtil.sendIntPowerDataPacket(player, SILVER_CHARIOT_CONTROL_MODE, 0);
    }

    private boolean isWithinRemoteRange(Entity entity) {
        return MainUtil.cheapDistanceTo3d(entity.getX(), entity.getY(), entity.getZ(), this.self.getX(), this.self.getY(), this.self.getZ()) < getMaxPilotRange() * 2D;
    }

    @Override
    public void tickPowerEnd() {
        if (!isClient() && this.self.isAlive() && !this.self.isRemoved()) {
            // if (this.getActivePower() == SILVER_CHARIOT_SELF_GRAB) {}
        }
        super.tickPowerEnd();
    }

    public void tryToDashClient(){
        if (isRegainingArmourFromDesummon()) {
            return;
        }
        if (getSelfCarryMode() || isUsableMountEntity(mountEntity)) {
            return;
        }
        /*
        if (isPiloting()) {
            silverChariotPilotDodgeClient();
            return;
        }
        */
        if (vaultOrFallBraceFails()) {
            dash();
        }
    }

    @Override
    public boolean canFallBrace() {
        if (getArmSummonActive()) {
            return false;
        }
        return super.canFallBrace();
    }

    public void silverChariotPilotDodgeClient() {
        if (!onCooldown(PowerIndex.SKILL_3)) {
            tryPower(SILVER_CHARIOT_PILOT_DODGE);
            tryPowerPacket(SILVER_CHARIOT_PILOT_DODGE);
            if (isClient()) {
                this.self.playSound(ModSounds.VAMPIRE_DASH_EVENT, 100F, 1.2F);
            }
            // this.setCooldown(PowerIndex.SKILL_3, ClientNetworking.getAppropriateConfig().generalStandSettings.dashCooldown);
        }
    }

    public void silverChariotPilotDodgeServer() {
        if (!isPiloting() || getSelfCarryMode()) {
            return;
        }
        if (onCooldown(PowerIndex.SKILL_3)) {

        }
        LivingEntity stand = actionOrigin();
    }

    @Override
    public boolean vaultOrFallBraceFails() {
        if (hasHandsOut() || getArmSummonActive()) {
            return true;
        }
        if (!doVault()){
            if (canFallBrace()) {
                doFallBraceClient();
            } else {
                return true;
            }
        }
        return false;
    }

    public boolean midVault = false;

    public BlockPos savePos = BlockPos.ZERO;

    @Override
    public boolean vault() {
        cancelConsumableItem(this.getSelf());
        // this.setAttackTimeDuring(-7);
        this.setAttackTimeDuring(-10);
        this.setActivePower(PowerIndex.VAULT);
        this.getSelf().resetFallDistance();
        if (!this.getSelf().level().isClientSide()) {
            if (hasHandsOut()) {
                getStandUserSelf().roundabout$setStandAnimation(VAULT);
                refreshArms();
            }

            animateStand(SilverChariotEntity.SC_VAULT);
            this.poseStand(OffsetIndex.GUARD);
            if (Math.random() > 0.85){
                addEXP(1);
            }
            if (!playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.SILVER_CHARIOT_VAULT_EVENT, SoundSource.PLAYERS, 1.5F, (float) (0.8 + (Math.random() * 0.04)))){
                if (self instanceof ServerPlayer sp){
                    S2CPacketUtil.sendPlaySoundPacket(sp, this.self.getId(), VAULT_NOISE);
                }
            }
        }
        return true;
    }

    @Override
    public boolean doVault() {
        if (!this.self.onGround()) {
            Vec3 vec3d = this.getSelf().getEyePosition(1);

            Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
            Vec3 vec3d2 = this.getSelf().getViewVector(1);
            Vec3 vec3d3 = vec3d.add(vec3d2.x * 2, vec3d2.y * 2, vec3d2.z * 2);
            BlockHitResult blockHit = this.getSelf().level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));


            boolean logicCheck = blockHit.getBlockPos().getY()+1 > this.getSelf().getY();
            BlockPos aboveCheck = blockHit.getBlockPos().above();
            if (gravD != Direction.DOWN){
                BlockPos abv = blockHit.getBlockPos().relative(gravD.getOpposite());
                BlockPos att = blockHit.getBlockPos();

                Vec3 blockHitVec = RotationUtil.vecPlayerToWorld(new Vec3(abv.getX(),att.getY(),att.getZ()), gravD);
                Vec3 playerVec = RotationUtil.vecPlayerToWorld(this.getSelf().position(), gravD);
                aboveCheck = abv;
                logicCheck = blockHitVec.y+1 > playerVec.y;
            }

            if (this.getSelf().level().getBlockState(blockHit.getBlockPos()).isSolid() && logicCheck
            ) {
                if (!this.onCooldown(PowerIndex.GLOBAL_DASH) || midVault) {
                    /*Stand vaulting*/
                    this.setCooldown(PowerIndex.GLOBAL_DASH, ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotCooldownVaultRebound
                            + getCooldown(PowerIndex.GLOBAL_DASH).time);
                    double mag = this.getSelf().getPosition(0).distanceTo(
                            new Vec3(blockHit.getLocation().x, blockHit.getLocation().y, blockHit.getLocation().z)) * 1.68 + 1;
                    Vec3 vec3 = new Vec3(
                            (blockHit.getLocation().x - this.getSelf().getX()) / mag,
                            (blockHit.getLocation().y - this.getSelf().getY()) / mag,
                            (blockHit.getLocation().z - this.getSelf().getZ()) / mag
                    );
                    if (gravD != Direction.DOWN){
                        vec3 = RotationUtil.vecWorldToPlayer(vec3,gravD);
                    }

                    if (!this.getSelf().level().getBlockState(aboveCheck).isSolid()){
                        midVault = false;
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.VAULT, true);
                        tryPowerPacket(PowerIndex.VAULT);
                    } else {
                        vec3.scale(0.6);
                        ((StandUser) this.getSelf()).roundabout$tryBlockPosPower(PowerIndex.BOUNCE, true,blockHit.getBlockPos());
                        tryBlockPosPowerPacket(PowerIndex.BOUNCE,blockHit.getBlockPos());
                        midVault = !midVault;
                    }

                    MainUtil.takeUnresistableKnockbackWithY2(this.getSelf(),
                            vec3.x,
                            0.35 + Math.max(vec3.y, 0),
                            vec3.z
                    );
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    public boolean vault2() {
        cancelConsumableItem(this.getSelf());
        // this.setAttackTimeDuring(-7);
        this.setAttackTimeDuring(-10);
        this.setActivePower(PowerIndex.VAULT);
        this.getSelf().resetFallDistance();
        if (!this.getSelf().level().isClientSide()) {
            if (hasHandsOut()) {
                getStandUserSelf().roundabout$setStandAnimation(VAULT);
                refreshArms();
            }

            animateStand(SilverChariotEntity.SC_VAULT);
            this.poseStand(OffsetIndex.GUARD);
            if (Math.random() > 0.85){
                addEXP(1);
            }

            blockBreakParticles(self.level().getBlockState(savePos).getBlock(),self.getEyePosition());
            if (!playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.SILVER_CHARIOT_VAULT_EVENT, SoundSource.PLAYERS, 1.5F, (float) (0.8 + (Math.random() * 0.04)))){
                if (self instanceof ServerPlayer sp){
                    S2CPacketUtil.sendPlaySoundPacket(sp, this.self.getId(), StandPowers.VAULT_NOISE);
                }
            }
        }
        return true;
    }

    public void blockBreakParticles(Block block, Vec3 pos){
        if (!this.self.level().isClientSide()) {
            sendParticlesIfPossible(self.level(),new BlockParticleOption(ParticleTypes.BLOCK,
                            block.defaultBlockState()),
                    pos.x, pos.y, pos.z,
                    100, 0.2, 0.2, 0.2, 0.5);
        }
    }

    @Override
    public boolean fallBraceInit() {
        this.getSelf().fallDistance -= 20;
        if (this.getSelf().fallDistance < 0){
            this.getSelf().fallDistance = 0;
        }
        impactBrace = true;
        impactAirTime = 15;

        animateStand(StandEntity.BLOCK);
        this.setAttackTimeDuring(0);
        this.setActivePower(PowerIndex.EXTRA);
        this.poseStand(OffsetIndex.BENEATH);
        // animateStand(SilverChariotEntity.SC_FALL_BRACE);
        animateStand(SilverChariotEntity.BLOCK);
        if (!this.getSelf().level().isClientSide()) {
            playFallBraceInitSound();
        }
        return true;
    }



    // Control mode

    public void toggleControlModeClient() {
        if (!(self instanceof Player)) {
            return;
        }
        if (this.getActivePower() == SILVER_CHARIOT_SELF_GRAB || this.getActivePower() == SILVER_CHARIOT_THROW_USER) {
            return;
        }
        if (isPiloting()) {
            exitControlModeClient();
            return;
        }
        StandEntity stand = getStandEntity(self);
        if (isUsableStand(stand)) {
            setPiloting(stand.getId());
            SilverChariotClient.enter();
            tryIntPowerPacket(SILVER_CHARIOT_CONTROL_MODE, stand.getId());
        }
    }

    private void exitControlModeClient() {
        setPiloting(0);
        SilverChariotClient.exit();
        tryIntToServerPacket(PacketDataIndex.INT_UPDATE_PILOT, 0);
    }

    @Override
    public void setPiloting(int id) {
        if (!(this.self instanceof Player player)) {
            return;
        }
        boolean wasPiloting = isPiloting();
        StandEntity stand = getStandEntity(self);
        Entity selected = self.level().getEntity(id);
        boolean entering = stand != null && selected != null && selected.is(stand);
        ((IPlayerEntity) player).roundabout$setIsControlling(entering ? id : 0);
        if (stand instanceof SilverChariotEntity silverChariot) {
            silverChariot.setControlMode(entering);
            if (entering) {
                silverChariot.setOffsetType(OffsetIndex.LOOSE_NOLEAN);
            } else {
                silverChariot.setOffsetType(OffsetIndex.FOLLOW);
            }
        }
        if (!entering) {
            player.stopUsingItem();
            if (isPacketPlayer()) SilverChariotClient.exit();
        } else if (stand instanceof SilverChariotEntity silverChariot) {
            silverChariot.getNavigation().stop();
            // silverChariot.clearControlInput();
        }
    }

    @Override
    public boolean isPiloting() {
        if (self instanceof Player player) {
            StandEntity stand = ((StandUser) player).roundabout$getStand();
            return stand != null && ((IPlayerEntity) player).roundabout$getControlling() == stand.getId();
        }
        return false;
    }

    private final float flyingSpeed = 0.3F;

    private float getFlyingSpeed() {
        return getArmoured() ? flyingSpeed : 1.5f * flyingSpeed;
    }

    public static double getControlModeVelocityModifier() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.controlModeVelocityModifier;
    }

    public static double getControlModeVelocityModifierX() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.controlModeVelocityModifierX;
    }

    public static double getControlModeVelocityModifierY() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.controlModeVelocityModifierY;
    }

    public static double getControlModeVelocityModifierZ() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.controlModeVelocityModifierZ;
    }

    public static double getControlModeVelocityUnarmouredModifier() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.controlModeVelocityUnarmouredModifier;
    }

    private boolean applySpeedMultInControlMode() {
        return switch (this.getActivePower()) {
            case PowerIndex.BARRAGE, PowerIndex.BARRAGE_CHARGE -> true;
            default -> false;
        };
    }

    @Override
    public void pilotStandControls(KeyboardPilotInput kpi, LivingEntity entity) {
        int $$13 = 0;
        if (entity instanceof SilverChariotEntity SCE) {
            if (applySpeedMultInControlMode()) {
                // SCE.setDeltaMovement(SCE.getDeltaMovement().scale(inputSpeedModifiers(1f)));
                // return;
            }

            Vec3 deltaPrev = entity.getDeltaMovement();
            // entity.xxa = kpi.leftImpulse;
            // entity.zza = kpi.forwardImpulse;
            Vec3 vec32 = new Vec3(entity.xxa * getFlyingSpeed(), 0, entity.zza * getFlyingSpeed());

            Vec3 delta = entity.getDeltaMovement();


            if (kpi.shiftKeyDown) {
                $$13--;
            }

            if (kpi.jumping) {
                $$13++;
            }

            double basis = this.inputSpeedModifiers(1.0F) * getControlModeVelocityModifier();
            basis = getArmoured() ? basis : basis * getControlModeVelocityUnarmouredModifier();

            // double scY = $$13 != 0 ? $$13 * basis * getControlModeVelocityModifier() * (1D / 2.5D) : 0D;
            double scY = $$13 != 0 ? $$13 * basis * getControlModeVelocityModifierY() : 0D;
            /*
            if ($$13 != 0) {
                entity.setDeltaMovement(delta.x * getFlyingSpeed() / 2D, $$13 * getFlyingSpeed() / 2D, delta.z * getFlyingSpeed() / 2D);
            } else {
                entity.setDeltaMovement(delta.x * getFlyingSpeed() / 2D, 0, delta.z * getFlyingSpeed() / 2D);
            }
            */
            // entity.setDeltaMovement(delta.x * getFlyingSpeed() / 2D, scY, delta.z * getFlyingSpeed() / 2D);

            if (getPilotMode() == 2) {

            } else if (getPilotMode() == 1) {

            }

            int maxRange = this.getMaxPilotRange() + 1;

            float yawRad = SCE.getYRot() * ((float) Math.PI / 180F);
            double forward = kpi.forwardImpulse;
            double strafe = kpi.leftImpulse;
            if (forward != 0.0 && strafe != 0.0) {
                // double length = Math.hypot(forward, strafe);
                // forward /= length;
                // strafe /= length;
            }
            double motionX = (-Math.sin(yawRad) * forward + Math.cos(yawRad) * strafe) * getControlModeVelocityModifierX() * basis;
            double motionZ = (Math.cos(yawRad) * forward + Math.sin(yawRad) * strafe) * getControlModeVelocityModifierZ() * basis;
            double nextX = SCE.getX() + motionX;
            double nextY = SCE.getY() + scY;
            double nextZ = SCE.getZ() + motionZ;

            if (Math.abs(nextX - this.self.getX()) >= maxRange) {
                // double stopX = this.self.getX() + maxRange;
                double stopX = Mth.clamp(nextX, this.self.getX() - maxRange, this.self.getX() + maxRange);
                motionX = stopX - SCE.getX();
                // double stopX = Mth.clamp(nextX, this.self.getX() - maxRange, this.self.getX() + maxRange);
                // motionX = Mth.clamp(stopX - this.self.getX(), Math.min(0.0D, motionX), Math.max(0.0D, motionX));
            }
            if (Math.abs(nextY - this.self.getY()) >= maxRange) {
                // double stopY = this.self.getY() + maxRange;
                double stopY = Mth.clamp(nextY, this.self.getY() - maxRange, this.self.getY() + maxRange);
                scY = stopY - SCE.getY();
                // double stopY = Mth.clamp(nextY, this.self.getY() - maxRange, this.self.getY() + maxRange);
                // scY = Mth.clamp(stopY - this.self.getY(), Math.min(0.0D, scY), Math.max(0.0D, scY));
            }
            if (Math.abs(nextZ - this.self.getZ()) >= maxRange) {
                // double stopZ = this.self.getZ() + maxRange;
                double stopZ = Mth.clamp(nextZ, this.self.getZ() - maxRange, this.self.getZ() + maxRange);
                motionZ = stopZ - SCE.getZ();
                // double stopZ = Mth.clamp(nextZ, this.self.getZ() - maxRange, this.self.getZ() + maxRange);
                // motionZ = Mth.clamp(stopZ - this.self.getZ(), Math.min(0.0D, motionZ), Math.max(0.0D, motionZ));
            }

            SCE.setDeltaMovement(motionX, scY, motionZ);
        }
    }

    @Override
    public boolean pilotInputInteract() {
        if (!self.level().isClientSide()) return true;
        return preCheckButtonInputGuard(true, Minecraft.getInstance().options);
    }

    @Override
    public void pilotInputAttack() {
        if (isRegainingArmourFromDesummon() || onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
            return;
        }
        if (!self.level().isClientSide()) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (SilverChariotClient.tryMining(minecraft)) return;
        if (!(self instanceof Player player)) return;
        preCheckButtonInputAttack(true, minecraft.options);
    }

    @Override
    public void preCheckButtonInputAttack(boolean keyIsDown, Options options) {
        super.preCheckButtonInputAttack(keyIsDown, options);
    }

    @Override
    public void synchToCamera(){
        if (isPiloting()) {
            LivingEntity stand = getPilotingStand();
            if (stand != null) SilverChariotClient.applyLook(stand);
        }
    }

    @Override
    public void poseStand(byte r) {
        if (!hasDetachedStand()) super.poseStand(r);
    }

    // Offhand weapon render or final attack
    public void crouchAttack() {
        ItemStack mainHandItem = this.self.getMainHandItem();
        if (mainHandItem.isEmpty()) {
            // TODO: Implement final attack
            return;
        }
        // TODO: Implement offhand render ability

        // TODO: Implement increased cooldown for attacks
        if (!(mainHandItem.getItem() instanceof TieredItem tieredItem)) {
            return;
        }
        if (!(this.self instanceof Player player)) {
            return;
        }
        this.tickAddedFromWeapon = player.getCurrentItemAttackStrengthDelay();
        this.damageFromItem = mainHandItem.getDamageValue();


    }

    // Offhand weapon render or final attack
    public boolean setCrouchAttack() {
        ItemStack mainHandItem = this.self.getMainHandItem();
        if (mainHandItem.isEmpty()) {
            // TODO: Implement final attack
            this.mainHandIsEmpty = true;
            return false;
        } else {
            this.mainHandIsEmpty = false;
        }
        // TODO: Implement offhand render ability
        // TODO: Implement increased cooldown for attacks
        if (!(this.self instanceof Player player)) {
            return false;
        }
        this.tickAddedFromWeapon = player.getCurrentItemAttackStrengthDelay();
        this.damageFromItem = mainHandItem.getDamageValue();
        return true;
    }

    public int chargedFinal;

    public int getMaxOffhandWeaponHitTime() {
        return 1;
    }

    public void updateOffhandWeaponAttack() {
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring == 1) {
                this.standFinalAttack();
            }
        }
    }

    public void updateOffhandWeaponAttackCharge() {
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring >= getMaxOffhandWeaponHitTime() &&
            (!(this.getSelf() instanceof Player player) || (this.self.level().isClientSide() && isPacketPlayer()))) {
                int atd = this.getAttackTimeDuring();
                ((StandUser) this.getSelf()).roundabout$tryIntPower(PowerIndex.SNEAK_ATTACK, true, getMaxOffhandWeaponHitTime());
                if (this.self.level().isClientSide()) {
                    tryIntPowerPacket(PowerIndex.SNEAK_ATTACK, atd);
                }
            }
        }
    }

    public boolean setOffhandWeaponAttack() {
        // this.animateOffhandAttack();
        if (hasHandsOut() || getArmSummonActive() || regainingArmourFromDesummon) {
            return false;
        }
        this.damageFromItem = (float) this.self.getAttributeValue(Attributes.ATTACK_DAMAGE);
        if (this.self instanceof Player player) {
            this.tickAddedFromWeapon = player.getCurrentItemAttackStrengthDelay();
        }
        ItemStack mainHandItem = this.self.getMainHandItem();
        if (!mainHandItem.isEmpty()) {
            // this.getStandEntity(self).setHeldItem(mainHandItem);
            if (this.getStandEntity(self) instanceof SilverChariotEntity silverChariot) {
                silverChariot.setSilverChariotOffhandItem(mainHandItem);
            }
        }
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.SNEAK_ATTACK_CHARGE);
        this.poseStand(OffsetIndex.GUARD);
        this.clashDone = false;
        return true;
    }

    public boolean setOffhandWeaponHit() {
        this.damageFromItem = (float) this.self.getAttributeValue(Attributes.ATTACK_DAMAGE);
        if (this.self instanceof Player player) {
            this.tickAddedFromWeapon = player.getCurrentItemAttackStrengthDelay();
        }
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.SNEAK_ATTACK);
        this.poseStand(OffsetIndex.ATTACK);
        this.chargedFinal = Math.min(this.chargedFinal, getMaxOffhandWeaponHitTime());
        // this.animateOffhandWeaponAttackHit();
        this.animateStand(SilverChariotEntity.SC_OFFHAND_WEAPON_SWIPE);
        return true;
    }

    public void standFinalAttack() {
        if (getArmoured()) {
            this.setAttackTimeMax(this.getMinimumCooldownCrouchAttack() + (int) tickAddedFromWeapon);
        } else {
            this.setAttackTimeMax(this.getMinimumCooldownCrouchAttack() * ((int) getCooldownUnarmouredModifierSneakAttack()) + (int) tickAddedFromWeapon);
        }
        this.setAttackTime(0);
        this.setActivePowerPhase(this.getActivePowerPhaseMax());

        if (this.self instanceof Player && isPacketPlayer()) {
            this.attackTimeDuring = -10;
            if (isPiloting()) {
                Entity targetEntity = getTargetEntity(actionOrigin(), SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE, getPunchAngle());
                tryIntToServerPacket(PacketDataIndex.INT_STAND_ATTACK, targetEntity == null ? -1 : targetEntity.getId());
            } else {
                tryIntToServerPacket(PacketDataIndex.INT_STAND_ATTACK, getTargetEntityId());
            }
        } else if (!(self instanceof Player)) {
            // Entity targetEntity = getTargetEntity(this.self, -1);
            this.offhandWeaponHitImpact(getTargetEntity(this.self, -1));
        }
    }

    public void offhandWeaponHitImpact(Entity target) {
        this.setAttackTimeDuring(-20);
        LivingEntity origin = actionOrigin();
        float range = isPiloting() ? SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE + 0.75F : SILVER_CHARIOT_STANDARD_PUNCH_RANGE + 0.5F;
        if (target != null && target.distanceTo(origin) > range) {
            target = null;
        }
        if (target != null) {
            hitParticlesCenter(target);
            float pow;
            float knockbackStrength;
            pow = this.getOffhandWeaponAttackStrength(target);
            // pow = this.damageFromItem + this.getPunchStrength(target);
            /*
            pow = this.damageFromItem;
            if (pow <= 0) {
                pow += this.getOffhandWeaponAttackStrength(target);
            }
            */
            knockbackStrength = 0.75F;
            boolean bool = target.hurt(ModDamageTypes.of(self.level(), DamageTypes.PLAYER_ATTACK, self, self), pow);
            if (bool) {
                if (target instanceof LivingEntity LE) {
                    if (this.chargedFinal >= getMaxOffhandWeaponHitTime()) {
                        // addEXP(5, LE);
                    }
                    addEXP(5, LE);
                }
                takeDeterminedKnockbackWithY(origin, target, knockbackStrength);
                ItemStack itemStack = this.self.getMainHandItem();
                if (!itemStack.isEmpty()) {
                    if (itemStack.isDamageableItem()) {
                        itemStack.setDamageValue(itemStack.getDamageValue() + 1);
                    }
                }
            }
            /*
            if (StandDamageEntityAttack(target, pow, 0, this.self)) {
                if (target instanceof LivingEntity LE) {
                    if (this.chargedFinal >= getMaxOffhandWeaponHitTime()) {
                        // addEXP(5, LE);
                    }
                    addEXP(5, LE);
                }
                takeDeterminedKnockbackWithY(origin, target, knockbackStrength);
                ItemStack itemStack = this.self.getMainHandItem();
                if (!itemStack.isEmpty()) {
                    if (itemStack.isDamageableItem()) {
                        itemStack.setDamageValue(itemStack.getDamageValue() + 1);
                    }
                }
            }
            */
        } else {
            float distMax = this.getDistanceOut(origin, this.getReach(), false);
            float halfReach = (float) (distMax * 0.5);
            Vec3 pointVec = DamageHandler.getRayPoint(origin, halfReach);
            /*
            float distMax = this.getDistanceOut(this.self, this.getReach(), false);
            float halfReach = (float) (distMax * 0.5);
            Vec3 pointVec = DamageHandler.getRayPoint(self, halfReach);
            */
            if (!this.self.level().isClientSide) {
                sendParticlesIfPossible(self.level(),ModParticles.PUNCH_MISS, pointVec.x, pointVec.y, pointVec.z, 1, 0.0, 0.0, 0.0, 1);
            }
        }

        SoundEvent SE;
        float pitch = 1F;
        if (target != null) {
            SE = ModSounds.SILVER_CHARIOT_OFFHAND_WEAPON_HIT_EVENT;
            pitch = 1.2F;
        } else {
            SE = ModSounds.PUNCH_2_SOUND_EVENT;
        }

        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, origin.blockPosition(), SE, SoundSource.PLAYERS, 0.95F, pitch);
        }
        // this.getStandEntity(self).setHeldItem(ItemStack.EMPTY);
    }

    public boolean mainHandIsEmpty = true;

    /**
     * Damage from held item
     */
    public float damageFromItem = 0.0F;

    /**
     * Ticks from the held item
     */
    public float tickAddedFromWeapon = 0.0F;



    // Rapier spin
    public void rapierSpinClient() {
        /*
        if (hasHandsOut()) {
            if (!isRegainingArmourFromDesummon() && !this.onCooldown(PowerIndex.SKILL_4) && !this.onCooldown(PowerIndex.SKILL_EXTRA) && canExecuteMoveWithLevel(getArmRenderLevel())) {
                ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_ARM_SUMMON, true);
                tryPowerPacket(SILVER_CHARIOT_ARM_SUMMON);
                setCooldown(PowerIndex.SKILL_EXTRA, 7);
            }
            return;
        }
        */
        if (hasHandsOut() || getArmSummonActive()) {
            return;
        }
        if (!isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !this.onCooldown(PowerIndex.SKILL_1) && canExecuteMoveWithLevel(getRapierSpinLevel())) {
            if (this.activePower == SILVER_CHARIOT_RAPIER_SPIN || this.activePower == SILVER_CHARIOT_RAPIER_SPIN_UPDATE) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                tryPowerPacket(PowerIndex.NONE);
            } else {
                ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_RAPIER_SPIN, true);
                tryPowerPacket(SILVER_CHARIOT_RAPIER_SPIN);
                // ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1, true);
                // tryPowerPacket(PowerIndex.POWER_1);
                // this.setCooldown(PowerIndex.SKILL_1, this.getCooldownRapierSpin());

                /*
                BlockPos HR = getGrabPos(3);
                if (HR != null) {
                    tryBlockPosPowerPacket(SILVER_CHARIOT_RAPIER_SPIN, HR);
                }
                */
            }
        }
    }

    public void rapierSpinServer() {
        // this.setAttackTimeDuring(-10);
        // this.setAttackTimeDuring(-this.getRapierSpinDuration());
        this.setAttackTimeDuring(0);
        this.setActivePower(SILVER_CHARIOT_RAPIER_SPIN);
        this.animateStand(SilverChariotEntity.SC_RAPIER_SPIN);
        LivingEntity origin = actionOrigin();
        if (!this.self.level().isClientSide()) {
            // this.animateStand(SilverChariotEntity.SC_RAPIER_SPIN);
            // playStandUserOnlySoundsIfNearby(SoundIndex.SUMMON_SOUND, 27, false,true);
            // playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_RAPIER_SPIN_EVENT, SoundSource.PLAYERS, 1F, (float) (1.2f + Math.random() * 0.03f));
            // playSoundsIfNearby(RAPIER_SPIN_SOUND, 20, false);
            // sendParticlesIfPossible(self.level(), ModParticles.VACUUM, origin.getX(), origin.getY(), origin.getZ(),4, 0, 0, 0, 0.5);
        }
    }

    public BlockPos grabBlock = null;

    public BlockPos getGrabPos(float range) {
        Vec3 vec3d = this.getSelf().getEyePosition(0);
        Vec3 vec3d2 = this.getSelf().getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        return new BlockPos((int) vec3d3.x, (int) vec3d3.y, (int) vec3d3.z);
    }

    public void rapierSpinCharge() {
        setAttackTimeDuring(-10);
        if (!self.level().isClientSide()) {
            // this.playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.GREEN_DAY_ARM_SPIN_EVENT, SoundSource.PLAYERS, 1.0F, 1.3F);

        }
    }

    public List<Entity> destroyProjectilesAndDamageEntities(LivingEntity user, List<Entity> entities, float maxDistance, float angle){
        LivingEntity origin = actionOrigin();
        List<Entity> hitEntities = new ArrayList<>(entities) {
        };
        Direction gravD = ((IGravityEntity)user).roundabout$getGravityDirection();
        for (Entity value : entities) {
            if (!value.isRemoved() && value instanceof Projectile && !(value instanceof UnburnableProjectile)
                    && !(value instanceof AbstractArrow aa && ((IAbstractArrowAccess)aa).roundabout$GetPickupItem() != null &&
                    ((IAbstractArrowAccess)aa).roundabout$GetPickupItem().getItem().canBeDepleted()
            )
            ){
                Vec2 lookVec = new Vec2(getLookAtEntityYaw(user, value), getLookAtEntityPitch(user, value));
                if (gravD != Direction.DOWN) {
                    lookVec = RotationUtil.rotPlayerToWorld(lookVec.x, lookVec.y, gravD);
                }
                if (angleDistance(lookVec.x, (user.getYHeadRot()%360f)) <= angle && angleDistance(lookVec.y, user.getXRot()) <= angle){
                    hitEntities.remove(value);

                    value.discard();
                }
            } else if (
                    !value.isAlive() || value.isInvulnerable() || value.getUUID() == this.self.getUUID() ||
                            (value instanceof StandEntity SE && SE.getUser() != null && SE.getUser().is(this.self))
            ) {
                hitEntities.remove(value);
            } else if (value instanceof LivingEntity) {
                float knockbackStrength = getRapierSpinKnockback();
                float pow = this.getRapierSpinStrength(value);
                Vec2 lookVec = new Vec2(getLookAtEntityYaw(user, value), getLookAtEntityPitch(user, value));
                if (gravD != Direction.DOWN) {
                    lookVec = RotationUtil.rotPlayerToWorld(lookVec.x, lookVec.y, gravD);
                }
                if (this.attackTimeDuring % getRapierSpinTicksBetweenDamage() == 1) {
                    if (angleDistance(lookVec.x, (user.getYHeadRot() % 360f)) <= angle && angleDistance(lookVec.y, user.getXRot()) <= angle) {
                        if (StandDamageEntityAttack(value, pow, 0, this.self)) {
                            takeDeterminedKnockback(origin, value, knockbackStrength);
                        }
                    }
                }
            }
        }
        return hitEntities;
    }

    public void updateRapierSpin() {
        float dist;
        if (isPiloting()) {
            dist = SILVER_CHARIOT_CONTROL_MODE_PUNCH_RANGE;
        } else {
            dist = SILVER_CHARIOT_STANDARD_PUNCH_RANGE;
        }
        int angle = 40;
        LivingEntity origin = actionOrigin();
        Vec3 pointVec = DamageHandler.getRayPoint(origin, dist);
        Vec3 pointVec2 = DamageHandler.getRayPoint(origin, Math.max(0.6,dist-0.5));
        // this.setCooldown(PowerIndex.SKILL_1, this.getCooldownRapierSpin());

        if (!this.self.level().isClientSide()) {
            if (attackTimeDuring > -1) {
                if (this.attackTimeDuring > this.getRapierSpinDuration()) {
                    this.stopSoundsIfNearby(RAPIER_SPIN_SOUND, 20, false);
                    this.setCooldown(PowerIndex.SKILL_1, this.getCooldownRapierSpin());
                    if (this.getSelf() instanceof ServerPlayer) {
                        S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_1, this.getCooldownRapierSpin());
                    }
                    this.setPowerNone();
                } else {
                    if (attackTimeDuring % 25 == 1) {
                        // playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_RAPIER_SPIN_EVENT, SoundSource.PLAYERS, 1F, (float) (1.2f + Math.random() * 0.03f));
                        playSoundsIfNearby(RAPIER_SPIN_SOUND, 20, false);
                    }
                    this.destroyProjectilesAndDamageEntities(
                            origin, DamageHandler.genHitbox(origin, origin.getEyePosition().x, origin.getEyePosition().y, origin.getEyePosition().z, dist, dist, dist), dist, angle
                    );
                    double random = (Math.random() * 1.8) - 0.9;
                    double random2 = (Math.random() * 1.8) - 0.9;
                    double random3 = (Math.random() * 1.8) - 0.9;
                    sendParticlesIfPossible(self.level(),ModParticles.VACUUM, pointVec.x + random,
                            pointVec.y+ random2, pointVec.z + random3,
                            1,
                            (this.getSelf().getEyePosition().x - pointVec.x)*1.4F, (this.getSelf().getEyePosition().y - pointVec.y)*1.4F, (this.getSelf().getEyePosition().z - pointVec.z)*1.4F,
                            0.08);
                }
            }
        }

        /*
        if (!this.self.level().isClientSide()) {
            if (this.attackTimeDuring <= this.getRapierSpinDuration()) {
                if (this.attackTimeDuring >= 32 && this.attackTimeDuring % 32 == 0 && this.attackTimeDuring <= getRapierSpinDuration() - 32) {
                    playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_RAPIER_SPIN_EVENT, SoundSource.PLAYERS, 1F, (float) (1.2f + Math.random() * 0.03f));
                    // playSoundsIfNearby(RAPIER_SPIN_SOUND, 20, false);
                }
                // if (this.self instanceof Player) {
                this.destroyProjectilesAndDamageEntities(
                        origin, DamageHandler.genHitbox(origin, origin.getEyePosition().x, origin.getEyePosition().y, origin.getEyePosition().z, dist, dist, dist), dist, angle
                );
                // }

                double random = (Math.random() * 1.8) - 0.9;
                double random2 = (Math.random() * 1.8) - 0.9;
                double random3 = (Math.random() * 1.8) - 0.9;
                sendParticlesIfPossible(self.level(),ModParticles.VACUUM, pointVec.x + random,
                        pointVec.y+ random2, pointVec.z + random3,
                        0,
                        (this.getSelf().getEyePosition().x - pointVec.x)*1.4F, (this.getSelf().getEyePosition().y - pointVec.y)*1.4F, (this.getSelf().getEyePosition().z - pointVec.z)*1.4F,
                        0.08);
            } else {
                this.stopSoundsIfNearby(RAPIER_SPIN_SOUND, 20, false);
                this.setCooldown(PowerIndex.SKILL_1, this.getCooldownRapierSpin());
                if (this.getSelf() instanceof Player) {
                    S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_1, this.getCooldownRapierSpin());
                }
                this.setAttackTimeDuring(-10);
            }
            // else {
                // this.setCooldown(PowerIndex.SKILL_1, this.getCooldownRapierSpin());
                // if (this.getSelf() instanceof Player) {
                //    S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_1, this.getCooldownRapierSpin());
                // }
                // this.setPowerNone();
            // }
        }
        */
    }



    // Rapier slash
    public void rapierSlashClient() {
        if (hasHandsOut() || getArmSummonActive()) {
            return;
        }
        if (!isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !this.onCooldown(PowerIndex.SKILL_1_SNEAK) && canExecuteMoveWithLevel(getRapierSlashLevel())) {
            if (this.activePower == PowerIndex.POWER_1_SNEAK) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                tryPowerPacket(PowerIndex.NONE);
            } else {
                this.setCooldown(PowerIndex.SKILL_1_SNEAK, this.getCooldownRapierSlash());
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1_SNEAK, true);
                tryPowerPacket(PowerIndex.POWER_1_SNEAK);
            }
        }
    }

    public void rapierSlashServer() {
        setAttackTimeDuring(-20);
        LivingEntity origin = actionOrigin();
        this.animateStand(SilverChariotEntity.SC_RAPIER_SLASH);
        this.setActivePower(PowerIndex.POWER_1_SNEAK);
        if (!self.level().isClientSide())
        {
            // MainUtil.playPop(self);
            playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_RAPIER_SLASH_EVENT, SoundSource.PLAYERS, 1F, (float) (1.05f + Math.random() * 0.05f));
            this.destroyBlocksRapierSlash();
            this.spawnRapierSlashParticles();

            // TODO: Circle of particles for the ability

            List<Entity> hitbox = StandGrabHitbox(self,DamageHandler.genHitbox(origin, origin.getX(), origin.getY(),
                    origin.getZ(), this.getRapierSlashRadius(), this.getRapierSlashRadius(), this.getRapierSlashRadius()), this.getRapierSlashRadius(), 360,true);
            if (hitbox != null)
            {
                for (Entity e : hitbox)
                {
                    if (!e.isInvulnerable() && e.isAlive() && e.getUUID() != self.getUUID() && (MainUtil.isStandPickable(e) || e instanceof StandEntity))
                    {
                        if
                        (
                            !(e instanceof StandEntity SE1 && SE1.getUser() != null && SE1.getUser().is(self))
                        )
                        {
                            if
                            (
                                DamageHandler.StandDamageEntity(e, getRapierSlashStrength(e), this.self)
                            )
                            {
                                e.setDeltaMovement(0, 0, 0);

                                if (e instanceof LivingEntity LE){
                                    MainUtil.makeBleed(LE,0,200,this.self);
                                }

                                if (e instanceof Player pl){
                                    setDazed(pl,(byte) 4);
                                } else if (e instanceof LivingEntity livingEntity && !MainUtil.isBossMob(livingEntity)){
                                    setDazed(livingEntity,(byte) 4);
                                }
                                playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_RAPIER_SLASH_ENTITY_HIT_EVENT, SoundSource.PLAYERS, 1F, (float) (1.0f + Math.random() * 0.05f));
                            } else {
                                playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.MELEE_GUARD_SOUND_EVENT, SoundSource.PLAYERS, 1F, (float) (1.0f + Math.random() * 0.1f));
                            }
                        }
                    }
                }
            }
        }
    }

    public void destroyBlocksRapierSlash() {
        LivingEntity origin = actionOrigin();
        if (!this.self.level().isClientSide() && this.self instanceof Player PL) {
            if (MainUtil.getIsGamemodeApproriateForGrief(PL) && !ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims) {
                int radius = this.getRapierSlashRadius();
                BlockPos center = origin.blockPosition();
                for (int x = -radius; x <= radius; x++) {
                    for (int y = -radius; y <= radius; y++) {
                        for (int z = -radius; z <= radius; z++) {
                            if (x * x + y * y + z * z > radius * radius) {
                                continue;
                            }

                            BlockPos pos = center.offset(x, y, z);

                            BlockState state = self.level().getBlockState(pos);

                            if (MainUtil.SILVER_CHARIOT_RAPIER_SLASH_BREAKABLE_BLOCKS.contains(state.getBlock())) {
                                this.self.level().destroyBlock(pos, true);
                                this.addEXP(1);
                            }

                            /*
                            if (
                                    state.is(ModBlocks.STAND_FIRE) ||
                                    state.is(Blocks.FIRE) ||
                                    state.is(Blocks.SOUL_FIRE) ||
                                    state.is(Blocks.TALL_GRASS) ||
                                    state.is(Blocks.BAMBOO) ||
                                    state.is(Blocks.BAMBOO_SAPLING)
                            ) {
                                this.self.level().destroyBlock(pos, true);
                                this.addEXP(1);
                            }
                            */
                        }
                    }
                }
            }
        }
    }

    private void spawnRapierSlashParticles() {
        LivingEntity origin = actionOrigin();
        double angleRad;
        double xOrig = origin.getX();
        double yOrig = origin.getY();
        double zOrig = origin.getZ();
        int maxParticles = 40;
        double radius = this.getRapierSlashRadius();
        double x, y ,z;
        for (int i = 0; i < maxParticles; i++) {
            angleRad = Mth.TWO_PI * i / maxParticles;
            x = xOrig + radius * Math.cos(angleRad);
            z = zOrig + radius * Math.sin(angleRad);

            sendParticlesIfPossible(
                    self.level(), ParticleTypes.WHITE_ASH,
                    x, yOrig + 0.5D, z,
                    4, 0, 0, 0, 1.0
            );
        }
    }



    // Armour shed
    public void armourShedClient() {
        if (hasHandsOut() || getArmSummonActive()) {
            return;
        }
        if (getSelfCarryMode() || isUsableMountEntity(mountEntity)) {
            return;
        }
        if (!getRegainingArmourFromDesummon() && !this.onCooldown(PowerIndex.SKILL_2_GUARD) && canExecuteMoveWithLevel(getArmourShedLevel()) && getArmoured()) {
            // armoured = false;
            setArmoured(false);
            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2_BLOCK, true);
            tryPowerPacket(PowerIndex.POWER_2_BLOCK);
        }
    }

    private int armourShedTicks = 0;

    public int getArmourShedTicks() {
        return armourShedTicks;
    }

    public void setArmourShedTicks(int armourShedTicks) {
        this.armourShedTicks = armourShedTicks;
    }

    public void armourShedServer() {
        if (!this.getArmoured()) {
            // return;
        }
        LivingEntity origin = actionOrigin();
        this.setAttackTimeDuring(-10);
        this.animateStand(SilverChariotEntity.SC_ARMOUR_SHED);
        if (!this.self.level().isClientSide()) {
            // armoured = false;
            setArmoured(false);
            StandEntity stand = this.getStandEntity(this.self);
            this.setIsSilverChariotArmoured(false);
            // this.animateStand(SilverChariotEntity.SC_ARMOUR_SHED);
            ((StandUser) this.self).roundabout$damageGuard(getMaxGuardPoints());
            ((StandUser) this.self).roundabout$breakGuard();
            // this.playStandUserOnlySoundsIfNearby(ARMOR_SHED_SOUND, 15, false, false);
            playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_ARMOR_SHED_EVENT, SoundSource.PLAYERS, 1F, (float) (0.95f + Math.random() * 0.1f));
            sendParticlesIfPossible(self.level(),
                    getImpactParticle(),
                    stand.getX(),stand.getY()+1.0D,stand.getZ(),
                    1, 0.0, 0.0, 0.0, 0.5);
            // this.setActivePower(S);
        }
    }

    public void armourShedServerUpdate() {
        if (!this.self.level().isClientSide()) {

        }
    }

    public void sealFromArmorShed() {
        int sealTime = ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotArmourShedStandSealTime;
        StandUser user = ((StandUser) this.self);
        if (this.self instanceof Player PE && PE.isCreative() && sealTime > 20){
            sealTime = 20;
        }

        this.setPowerNone();
        if (!this.self.level().isClientSide()) {
            user.roundabout$sealStand(sealTime);
        }
        user.roundabout$setActive(false);
    }

    @Override
    public StandEntity getStandForHUDIfFake() {
        if (displayStand == null){
            displayStand = this.getNewStandEntity();
        }
        if (this.self instanceof Player PL && ((IPlayerEntity) PL).roundabout$getStandSkin() != displayStand.getSkin()) {
            displayStand = this.getNewStandEntity();
            displayStand.setSkin(((IPlayerEntity) PL).roundabout$getStandSkin());
        }

        // All of this is code to have the idle animation appear.
        if (displayStand != null && this.self != null) {
            StandUser su = (StandUser) this.self;
            displayStand.setUser(this.self);
            displayStand.tickCount = this.self.tickCount;

            displayStand.setAnimation(su.roundabout$getStandAnimation());
            displayStand.setIdleAnimation(su.roundabout$getIdlePos());
            // displayStand.setIdleAnimation(getArmoured() ? su.roundabout$getIdlePos() : (byte) (su.roundabout$getIdlePos() + SilverChariotEntity.SC_UNARMOURED_IDLE_OFFSET));

            StandEntity realStand = this.getStandEntity(this.self);
            if (realStand != null) {
                displayStand.setPose(realStand.getPose());
                // displayStand.setIdleAnimation(realStand.getIdleAnimation());
                displayStand.setIdleAnimation(getArmoured() ? realStand.getIdleAnimation() : (byte) (realStand.getIdleAnimation() + SilverChariotEntity.SC_UNARMOURED_IDLE_OFFSET));
            }

            displayStand.setupAnimationStates();
        }

        return displayStand;
    }

    @Override
    public boolean returnFakeStandForHud() {
        // return !this.getStandUserSelf().roundabout$getActive() || this.isPiloting() || !this.getArmoured();
        if(this.self != null) {
            // return !(this.getStandEntity(this.self) != null);
            return true;
        }
        return false;
    }

    @Override
    public int getBarrageWindup() {
        if (getArmoured()) {
            return Math.round(((float) super.getBarrageWindup()) * getArmouredBarrageChargeTimeModifier());
        }
        return Math.round(((float) super.getBarrageWindup()) * getUnarmouredBarrageChargeTimeModifier());
    }

    @Override
    public int getBarrageRecoilTime() {
        if (getArmoured()) {
            return Math.round(((float) super.getBarrageRecoilTime()) * getArmouredBarrageCooldownTimeModifier());
        }
        return Math.round(((float) super.getBarrageRecoilTime()) * getUnarmouredBarrageCooldownTimeModifier());
    }

    @Override
    public int getBarrageLength() {
        if (getArmoured()) {
            return Math.round(((float) super.getBarrageLength()) * getArmouredBarrageDurationTimeModifier());
        }
        return Math.round(((float) super.getBarrageLength()) * getUnarmouredBarrageDurationTimeModifier());
    }

    public int freezeAttackInput = -1;
    public int hardBlocker = 0;

    @Override
    public boolean setPowerAttack() {
        // if (onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) || isRegainingArmourFromDesummon()) {
        if (this.selfThrowButtonAttackGraceTicks > 60) {
            // return false;
        }
        if (freezeAttackInput > 0) {
            return false;
        }
        if (isRegainingArmourFromDesummon()) {
            return false;
        }
        if (hasArmsOut || armSummonActive) {
            setAttack();
            return false;
        }
        /*
        if (isUsableMountEntity(mountEntity)) {

            if (this.self.level().isClientSide() && self instanceof Player pl){
                pl.resetAttackStrengthTicker();
            }

            if (!this.getSelf().level().isClientSide() && hardBlocker < 1) {
                hardBlocker = 3;

                if (!onCooldown(PowerIndex.SKILL_4)) {
                    if (getAttackTimeDuring() > 0) {
                        int cdr = getCooldownSelfThrow();

                        mountEntity.ejectPassengers();
                        mountEntity.discard();

                        this.setCooldown(PowerIndex.SKILL_4, cdr);

                        bonusLeapCount = 3;
                        bigLeap(this.getSelf(), 20, 1);
                        ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
                        ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(true);
                        ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_THROW_USER, true);
                        tryPowerPacket(SILVER_CHARIOT_THROW_USER);

                        animateStand(StandEntity.BLOCK_THROW);
                        poseStand(OffsetIndex.FOLLOW);
                        if (this.getSelf() instanceof Player) {
                            S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                                    PacketDataIndex.S2C_INT_ATD, -10);
                        }
                        this.setAttackTimeDuring(-10);

                        return true;
                    }
                }
            } else {
                // setActivePower(PowerIndex.NONE);
                int recoilTicks = ClientNetworking.getAppropriateConfig().generalStandSettings.mobThrowRecoilTicks;
                if (recoilTicks > 0 && (activePowerPhase < getActivePowerPhaseMax() || attackTime < recoilTicks)){
                    this.setAttackTime(0);
                    this.setActivePowerPhase(getActivePowerPhaseMax());
                    this.setAttackTimeMax( recoilTicks);
                }
            }
        }
        */
        // if (!onCooldown(PowerIndex.SKILL_3) && freezeAttackInput <= 0  && (isUsableMountEntity(mountEntity)) && this.activePower != SILVER_CHARIOT_THROW_USER) {
        if (canExecuteMoveWithLevel(getSelfGrabLevel()) && freezeAttackInput <= 0 && (this.activePower == SILVER_CHARIOT_SELF_GRAB)) {
            // Self throw ability
            int cdr = getCooldownSelfThrow();
            boolean jojoveinLikeKeys = !ClientNetworking.getAppropriateConfig().generalStandSettings.standJumpAndDashShareCooldown;
            if ((jojoveinLikeKeys && !this.onCooldown(PowerIndex.SKILL_3)) ||
                    (!jojoveinLikeKeys && !this.onCooldown(PowerIndex.GLOBAL_DASH))) {
                if (jojoveinLikeKeys) {
                    if (this.self instanceof ServerPlayer player && !this.self.level().isClientSide()) {
                        S2CPacketUtil.sendCooldownSyncPacket((ServerPlayer) player, PowerIndex.SKILL_3, cdr);
                    }
                    this.setCooldown(PowerIndex.SKILL_3, cdr);
                } else {
                    if (this.self instanceof ServerPlayer player && !this.self.level().isClientSide()) {
                        S2CPacketUtil.sendCooldownSyncPacket((ServerPlayer) player, PowerIndex.GLOBAL_DASH, cdr);
                    }
                    this.setCooldown(PowerIndex.GLOBAL_DASH, cdr);
                }

                if (isUsableMountEntity(mountEntity)) {
                    mountEntity.ejectPassengers();
                    mountEntity.discard();
                    mountEntity = null;
                }

                bonusLeapCount = 3;
                freezeAttackInput = 0;
                if (!this.self.level().isClientSide()) {
                    if (this.self instanceof ServerPlayer player) {
                        S2CPacketUtil.sendCooldownSyncPacket((ServerPlayer) player, PowerIndex.SKILL_3, cdr);
                    }
                    this.setCooldown(PowerIndex.SKILL_3, cdr);
                }

                ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
                ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(true);
                animateStand(SilverChariotEntity.SC_USER_THROW);
                poseStand(OffsetIndex.LOOSE_NOLEAN);
                if (this.getSelf() instanceof ServerPlayer player && !this.self.level().isClientSide()) {
                    S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) player),
                            PacketDataIndex.S2C_INT_ATD, -10);
                }
                this.setAttackTimeDuring(-10);

                bigLeap(this.getSelf(), 20, 1);

                /*
                int degrees = (int) (this.getSelf().getYHeadRot() % 360);
                int degreesY = (int) (this.getSelf().getXRot());
                float ybias = 1F;
                float ybias = (90F - Math.abs(degreesY)) / 90F;
                float strength = 1.0F;
                */

                /*
                MainUtil.takeUnresistableKnockbackWithY2(self,
                        Mth.sin(((degreesY * ((float) Math.PI / 180)))) * strength * getSelfThrowMagnitudeModifierX(),
                        Mth.sin(degrees * ((float) Math.PI / 180)) * strength * getSelfThrowMagnitudeModifierY(),
                        -Mth.cos((degreesY * ((float) Math.PI / 180))) * strength * getSelfThrowMagnitudeModifierZ()
                        );
                */
                /*
                if ((self instanceof Player || self instanceof Illusioner || ((TimeStop) this.getSelf().level()).CanTimeStopEntity(self))) {
                    ((IEntityAndData) self).roundabout$setQVec(new Vec3(Mth.sin(((degrees * ((float) Math.PI / 180)))),
                            Mth.sin(degreesY * ((float) Math.PI / 180)),
                            -Mth.cos((degrees * ((float) Math.PI / 180)))));
                    ((IEntityAndData) self).roundabout$setQVecParams(new Vec3(strength * (0.5 + (ybias / 2)) * getSelfThrowMagnitudeModifierX(),
                            ybias * getSelfThrowMagnitudeModifierY(),
                            0.85F * getSelfThrowMagnitudeModifierZ()));

                } else {
                    MainUtil.takeUnresistableKnockbackWithYBias(self, strength * (0.5 + (ybias / 2)),
                            Mth.sin(((degrees * ((float) Math.PI / 180)))) * getSelfThrowMagnitudeModifierX(),
                            Mth.sin(degreesY * ((float) Math.PI / 180)) * getSelfThrowMagnitudeModifierY(),
                            -Mth.cos((degrees * ((float) Math.PI / 180))) * getSelfThrowMagnitudeModifierZ(),
                            ybias);
                }
                */

                /*
                ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
                ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(true);
                ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_THROW_USER, true);
                tryPowerPacket(SILVER_CHARIOT_THROW_USER);
                animateStand(SilverChariotEntity.SC_USER_THROW);
                poseStand(OffsetIndex.LOOSE_NOLEAN);
                if (this.getSelf() instanceof ServerPlayer player && !this.self.level().isClientSide()) {
                    S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                            PacketDataIndex.S2C_INT_ATD, -10);
                }
                this.setAttackTimeDuring(-10);
                */
                return true;
            }

            /*

            if (!this.self.level().isClientSide() && hardBlocker < 0) {
                hardBlocker = 3;

                return false;
            }

            if (isUsableMountEntity(mountEntity)) {
                mountEntity.ejectPassengers();
                mountEntity.discard();
                mountEntity = null;
            } else {

            }

            bonusLeapCount = 3;
            freezeAttackInput = 40;
            if (!this.self.level().isClientSide()) {
                if (this.self instanceof Player player) {
                    S2CPacketUtil.sendCooldownSyncPacket((ServerPlayer) player, PowerIndex.SKILL_3, cdr);
                }
                this.setCooldown(PowerIndex.SKILL_3, cdr);
            }
            bigLeap(this.getSelf(), 20, 1);
            ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
            ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(true);
            ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_THROW_USER, true);
            tryPowerPacket(SILVER_CHARIOT_THROW_USER);
            return true;
            */
            return false;
        }
        if (isUsableMountEntity(mountEntity)) {
            mountEntity.ejectPassengers();
            mountEntity.discard();
            mountEntity = null;
        }
        if (onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
            return false;
        }
        if (this.activePowerPhase >= 3){
            this.activePowerPhase = 1;
        } else {
            this.activePowerPhase++;
            if (this.activePowerPhase == 3) {
                if (getArmoured()) {
                    this.attackTimeMax = Math.round(ClientNetworking.getAppropriateConfig().generalStandSettings.finalStandPunchInStringCooldown * this.getArmouredLastPunchCooldown()) + getMeltLevel()*3 + getExtraPunchTime();
                } else {
                    this.attackTimeMax = Math.round(ClientNetworking.getAppropriateConfig().generalStandSettings.finalStandPunchInStringCooldown * this.getUnarmouredLastPunchCooldown()) + getMeltLevel()*3 + getExtraPunchTime();
                }
                // this.attackTimeMax= ClientNetworking.getAppropriateConfig().generalStandSettings.finalStandPunchInStringCooldown + getMeltLevel()*3;
            } else {
                if (getArmoured()) {
                    this.attackTimeMax = Math.round(ClientNetworking.getAppropriateConfig().generalStandSettings.standPunchCooldown * this.getArmouredPunchCooldown()) + getMeltLevel()*3 + getExtraPunchTime();
                } else {
                    this.attackTimeMax = Math.round(ClientNetworking.getAppropriateConfig().generalStandSettings.standPunchCooldown * this.getUnarmouredPunchCooldown()) + getMeltLevel()*3 + getExtraPunchTime();
                }
                // this.attackTimeMax= ClientNetworking.getAppropriateConfig().generalStandSettings.standPunchCooldown + getMeltLevel()*3;
            }

        }

        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.ATTACK);
        this.setAttackTime(0);

        animateStand(this.activePowerPhase);
        poseStand(OffsetIndex.ATTACK);
        return true;
        // return super.setPowerAttack();
    }

    @Override
    public void updateAttack() {
        /*
        if (onCooldown(PowerIndex.SKILL_4) || isRegainingArmourFromDesummon()) {
            return;
        }
        */
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring > this.attackTimeMax) {
                this.attackTime = -1;
                this.attackTimeMax = 0;
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE,true);
            } else {
                int meltLevel = getMeltLevel();
                if (getArmoured()) {
                    if ((this.attackTimeDuring == (getArmouredUpdateAttackPunchTime()+meltLevel) && this.activePowerPhase == 1)
                            || this.attackTimeDuring == (getArmouredUpdateAttackLastPunchTime()+meltLevel)) {
                        this.standPunch();
                    }
                } else {
                    if ((this.attackTimeDuring == (getUnarmouredUpdateAttackPunchTime()+meltLevel) && this.activePowerPhase == 1)
                            || this.attackTimeDuring == (getUnarmouredUpdateAttackLastPunchTime()+meltLevel)) {
                        this.standPunch();
                    }
                }
                /*
                if ((this.attackTimeDuring == (5+meltLevel) && this.activePowerPhase == 1)
                        || this.attackTimeDuring == (6+meltLevel)) {
                    this.standPunch();
                }
                */
            }
        }
    }

    @Override
    public void setAttack() {
        // TODO: Implement support for faster rapier swings while armour is removed
        float ratio = 12F / 7F;
        if (HeatUtil.isArmsFrozen(self)){
            // this.attackTimeMax = 36;
            // this.attackTimeMax = 12;
            // this.attackTimeMax = armoured ? 21 : 10;
            this.attackTimeMax = (int) (this.armSummonAttackMaxTicks() * ratio);
        } else {
            // this.attackTimeMax = 21;
            // this.attackTimeMax = 7;
            // this.attackTimeMax = armoured ? 12 : 6;
            this.attackTimeMax = this.armSummonAttackMaxTicks();
        }
        this.attackTimeDuring = 0;
        this.setAttackTime(0);
        setActivePower(PowerIndex.NONE);
        setActivePowerPhase((byte) 1);
        if (!self.level().isClientSide()) {
            Entity target = null;
            if (attackTargetId > 0) {
                target = self.level().getEntity(attackTargetId);
            }
            brawlPunchImpact(target);
        } else {
            Entity TE = getTargetEntity(self, 3, getBrawlPunchAngle());
            int id = 0;
            if (TE != null){
                id = TE.getId();
            }
            tryIntPowerPacket(PowerIndex.ATTACK,id);
        }
    }

    @Override
    public void brawlPunchImpact(Entity entity) {
        if (!this.self.level().isClientSide()) {
            if (impactTimeStamp != self.level().getGameTime()) {
                impactTimeStamp = self.level().getGameTime();
                attackTargetId = 0;
                if (getArmSummonActive()) {
                    setAnimation(PowerIndex.ATTACK);
                    self.swing(InteractionHand.MAIN_HAND, true);
                } else if (PowerTypes.hasHandsActive(self)){
                    refreshArms();
                    swingStandHands();
                    // setAnimation(PowerIndex.ATTACK);
                    // self.swing(InteractionHand.MAIN_HAND, true);
                } else {
                    self.swing(InteractionHand.MAIN_HAND, true);
                }
                if (entity != null) {
                    if (entity.distanceTo(self) > 3.8) {
                        return;
                    }
                    float pow;
                    float knockbackStrength;
                    pow = getBrawlPunchStrength(entity);
                    pow = applyComboDamage(pow);
                    knockbackStrength = 0.10F;

                    boolean bool = entity.hurt(ModDamageTypes.of(entity.level(), getPunchDamageSource(), self), pow);
                    if (bool && entity instanceof LivingEntity LE) {
                        LE.setLastHurtMob(entity);
                    } else if (entity instanceof LivingEntity LE){
                        if (isUsingShield(LE)){
                            knockShield2(LE, 200);
                        }
                    }

                    if (bool) {
                        if (!(entity instanceof Player)) {
                            takeDeterminedKnockbackWithY2(this.self, entity, knockbackStrength);
                        }
                        playSoundIfPossible(self.level(),null, this.self.blockPosition(), getBrawlPunchSound(), SoundSource.PLAYERS, 1F, (float) (0.95f + Math.random() * 0.1f));
                        addToCombo(entity);
                        hitParticles(entity);
                    } else {
                        if (!this.self.level().isClientSide()) {
                            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.MELEE_GUARD_SOUND_EVENT, SoundSource.PLAYERS, 1F, (float) (0.95f + Math.random() * 0.1f));
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean setPowerGuard() {
        // return super.setPowerGuard();
        if (this.getActivePower() == SILVER_CHARIOT_SELF_GRAB) {
            if (isUsableMountEntity(mountEntity)) {
                mountEntity.ejectPassengers();
                mountEntity.discard();
                mountEntity = null;
            }

            // animateStand(StandEntity.IDLE);
            poseStand(OffsetIndex.FOLLOW);

            /*
            if (this.getSelf() instanceof Player) {
                if (!this.getSelf().level().isClientSide) {
                    S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                            PacketDataIndex.S2C_INT_ATD, -10);
                }
            }
            this.setAttackTimeDuring(-10);
            */
            this.setCooldown(PowerIndex.SKILL_4, 10);
            // this.syncActivePower();
            // return true;
        }
        if (getArmSummonActive()) {
            if (!self.level().isClientSide()) {

            }
        } else if (PowerTypes.hasHandsActive(self)){
            if (!self.level().isClientSide()) {
                if (!((StandUser) this.self).roundabout$getGuardBroken()) {
                    getStandUserSelf().roundabout$setStandAnimation(GUARD);
                    // setAnimation(PowerIndex.GUARD);
                } else {
                    getStandUserSelf().roundabout$setStandAnimation(NONE);
                    // setAnimation(PowerIndex.NONE);
                }
                // setAnimation(PowerIndex.GUARD);
                refreshArms();
            }
        } else {
            if (((StandUser)this.self).roundabout$getGuardBroken()) {
                animateStand(StandEntity.BROKEN_GUARD);
            } else {
                animateStand(StandEntity.BLOCK);
            }
            this.poseStand(OffsetIndex.GUARD);
            /*
            if (((StandUser)this.self).roundabout$getGuardBroken()) {
                animateStand(StandEntity.BROKEN_GUARD);
            } else {
                animateStand(StandEntity.BLOCK);
            }
            this.poseStand(OffsetIndex.GUARD);
            */
        }
        this.setActivePower(PowerIndex.GUARD);
        this.attackTimeDuring = 0;
        return true;
    }

    @Override
    public void updateBarrage() {
        if (this.attackTimeDuring == -2 && this.getSelf() instanceof Player) {
            ((StandUser) this.self).roundabout$tryPower(PowerIndex.GUARD, true);
        } else {
            if (this.attackTimeDuring > this.getBarrageLength()) {
                this.attackTimeDuring = -20;
            } else {
                if (this.attackTimeDuring > 0) {
                    this.setAttackTime((getBarrageRecoilTime() - 1) -
                            Math.round(((float) this.attackTimeDuring / this.getBarrageLength())
                                    * (getBarrageRecoilTime() - 1)));

                    standBarrageHit();
                }
            }
        }
    }



    // Statue cutting ability
    public void statueCuttingClient() {
        if (hasHandsOut() || getArmSummonActive()) {
            return;
        }
        if (!isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !this.onCooldown(PowerIndex.SKILL_4_GUARD) && canExecuteMoveWithLevel(getRapierSlashLevel())) {
            if (this.getActivePower() == PowerIndex.POWER_4_BLOCK) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                tryPowerPacket(PowerIndex.NONE);
            } else {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_4_BLOCK, true);
                tryPowerPacket(PowerIndex.POWER_4_BLOCK);
            }
        }
    }

    public static int getStatueCuttingWindup() {
        return 60;
    }

    public void updateStatueCutting() {
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring >= getStatueCuttingWindup()) {
                statueCuttingServer();
            }
        }
    }

    public void statueCuttingServer() {
        this.setAttackTimeDuring(-60);
        // this.setCooldown(PowerIndex.SKILL_1_GUARD, getCooldownStatueCutting());
        if (!this.self.level().isClientSide() && this.self instanceof Player player) {
            if (MainUtil.getIsGamemodeApproriateForGrief(player)) {
                if (canCreateStatue()) {
                    this.animateStand(SilverChariotEntity.SC_STATUE_CUTTING);
                    createStatue();
                    this.setCooldown(PowerIndex.SKILL_4_GUARD, getCooldownStatueCutting());
                    if (this.getSelf() instanceof Player) {
                        S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_4_GUARD, getCooldownStatueCutting());
                    }
                }
            }
        }
    }

    public boolean createStatue() {
        // HitResult res = this.self.pick(5.0d, 0.0f, false);
        LivingEntity origin = actionOrigin();
        HitResult res = origin.pick(this.getReach(), 0.0f, false);

        if (res.getType() == HitResult.Type.BLOCK) {
            BlockHitResult bhr = (BlockHitResult) res;
            BlockPos bp = bhr.getBlockPos();
            BlockPos bp2 = bp.below();
            BlockPos bp3 = bp.above();

            BlockState bs = this.self.level().getBlockState(bp);
            BlockState bs2 = this.self.level().getBlockState(bp2);
            BlockState bs3 = this.self.level().getBlockState(bp3);

            boolean materialValid = MainUtil.SILVER_CHARIOT_STATUE_MATERIAL_BLOCKS.contains(bs.getBlock());
            BlockState bs4;
            BlockState bs5;
            BlockState bs6;

            if (materialValid && bs.is(bs.getBlock()) && bs2.is(bs.getBlock()) && bs3.is(bs.getBlock())) {
                double random = Math.random();
                if (random > 0.5) {
                    bs4 = ModBlocks.GODDESS_STATUE_BLOCK.defaultBlockState()
                            .setValue(GoddessStatueBlock.FACING, this.self.getDirection())
                            .setValue(GoddessStatueBlock.PART, GoddessStatuePart.BOTTOM);
                    bs5 = ModBlocks.GODDESS_STATUE_BLOCK.defaultBlockState()
                            .setValue(GoddessStatueBlock.FACING, this.self.getDirection())
                            .setValue(GoddessStatueBlock.PART, GoddessStatuePart.MIDDLE);
                    bs6 = ModBlocks.GODDESS_STATUE_BLOCK.defaultBlockState()
                            .setValue(GoddessStatueBlock.FACING, this.self.getDirection())
                            .setValue(GoddessStatueBlock.PART, GoddessStatuePart.TOP);

                    this.self.level().setBlock(
                            bp2,
                            bs4,
                            GoddessStatueBlock.UPDATE_ALL
                    );
                    this.self.level().setBlock(
                            bp,
                            bs5,
                            GoddessStatueBlock.UPDATE_ALL
                    );
                    this.self.level().setBlock(
                            bp3,
                            bs6,
                            GoddessStatueBlock.UPDATE_ALL
                    );
                } else {
                    bs4 = ModBlocks.MAGICIANS_STATUE_BLOCK.defaultBlockState()
                            .setValue(MagiciansStatueBlock.FACING, this.self.getDirection())
                            .setValue(MagiciansStatueBlock.PART, MagiciansStatuePart.BOTTOM);
                    bs5 = ModBlocks.MAGICIANS_STATUE_BLOCK.defaultBlockState()
                            .setValue(MagiciansStatueBlock.FACING, this.self.getDirection())
                            .setValue(MagiciansStatueBlock.PART, MagiciansStatuePart.TOP);
                    bs6 = Blocks.AIR.defaultBlockState();

                    this.self.level().setBlock(
                            bp2,
                            bs4,
                            MagiciansStatueBlock.UPDATE_ALL
                    );
                    this.self.level().setBlock(
                            bp,
                            bs5,
                            MagiciansStatueBlock.UPDATE_ALL
                    );
                    this.self.level().setBlock(
                            bp3,
                            bs6,
                            Block.UPDATE_ALL
                    );
                }

                addEXP(5);
                playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_STATUE_CUTTING_EVENT,
                        SoundSource.PLAYERS, 1F, 1F);

                return true;
            } else {
                if (bs.is(ModBlocks.GODDESS_STATUE_BLOCK) && bs2.is(ModBlocks.GODDESS_STATUE_BLOCK) && bs3.is(ModBlocks.GODDESS_STATUE_BLOCK)) {
                    bs4 = ModBlocks.MAGICIANS_STATUE_BLOCK.defaultBlockState()
                            .setValue(MagiciansStatueBlock.FACING, this.self.getDirection())
                            .setValue(MagiciansStatueBlock.PART, MagiciansStatuePart.BOTTOM);
                    bs5 = ModBlocks.MAGICIANS_STATUE_BLOCK.defaultBlockState()
                            .setValue(MagiciansStatueBlock.FACING, this.self.getDirection())
                            .setValue(MagiciansStatueBlock.PART, MagiciansStatuePart.TOP);
                    bs6 = Blocks.AIR.defaultBlockState();

                    this.self.level().setBlock(
                            bp2,
                            bs4,
                            MagiciansStatueBlock.UPDATE_ALL
                    );
                    this.self.level().setBlock(
                            bp,
                            bs5,
                            MagiciansStatueBlock.UPDATE_ALL
                    );
                    this.self.level().setBlock(
                            bp3,
                            bs6,
                            Block.UPDATE_ALL
                    );
                } else if (bs.is(ModBlocks.MAGICIANS_STATUE_BLOCK) && bs2.is(ModBlocks.MAGICIANS_STATUE_BLOCK) && bs3.is(Blocks.AIR)) {
                    bs4 = ModBlocks.GODDESS_STATUE_BLOCK.defaultBlockState()
                            .setValue(GoddessStatueBlock.FACING, this.self.getDirection())
                            .setValue(GoddessStatueBlock.PART, GoddessStatuePart.BOTTOM);
                    bs5 = ModBlocks.GODDESS_STATUE_BLOCK.defaultBlockState()
                            .setValue(GoddessStatueBlock.FACING, this.self.getDirection())
                            .setValue(GoddessStatueBlock.PART, GoddessStatuePart.MIDDLE);
                    bs6 = ModBlocks.GODDESS_STATUE_BLOCK.defaultBlockState()
                            .setValue(GoddessStatueBlock.FACING, this.self.getDirection())
                            .setValue(GoddessStatueBlock.PART, GoddessStatuePart.TOP);

                    this.self.level().setBlock(
                            bp2,
                            bs4,
                            GoddessStatueBlock.UPDATE_ALL
                    );
                    this.self.level().setBlock(
                            bp,
                            bs5,
                            GoddessStatueBlock.UPDATE_ALL
                    );
                    this.self.level().setBlock(
                            bp3,
                            bs6,
                            GoddessStatueBlock.UPDATE_ALL
                    );
                }
                addEXP(5);
                playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_STATUE_CUTTING_EVENT,
                        SoundSource.PLAYERS, 1F, 1F);
                /*
                sendParticlesIfPossible(
                        self.level(), ParticleTypes.SWEEP_ATTACK,
                        origin.getX(), origin.getY() + 1.1D, origin.getZ(),
                        4, 0, 0, 0, 0.5
                );
                */
                sendParticlesIfPossible(
                        self.level(), ParticleTypes.SWEEP_ATTACK,
                        0, 0, 0,
                        1, bp.getX(), bp.getY(), bp.getZ(), 0.5
                );

                return true;
            }
        }
        return false;
    }

    public boolean canCreateStatue() {
        // HitResult res = this.self.pick(5.0d, 0.0f, false);
        LivingEntity origin = actionOrigin();
        HitResult res = origin.pick(this.getReach(), 0.0f, false);

        if (res.getType() == HitResult.Type.BLOCK) {
            BlockHitResult bhr = (BlockHitResult) res;
            BlockPos bp = bhr.getBlockPos();
            BlockPos bp2 = bp.below();
            BlockPos bp3 = bp.above();

            BlockState bs = this.self.level().getBlockState(bp);
            BlockState bs2 = this.self.level().getBlockState(bp2);
            BlockState bs3 = this.self.level().getBlockState(bp3);

            boolean materialValid = MainUtil.SILVER_CHARIOT_STATUE_MATERIAL_BLOCKS.contains(bs.getBlock());

            if (materialValid && bs.is(bs.getBlock()) && bs2.is(bs.getBlock()) && bs3.is(bs.getBlock())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean clickRelease() {
        if (this.getActivePower() == PowerIndex.POWER_4_BLOCK || this.getActivePower() == PowerIndex.POWER_1_BLOCK) {
            return true;
        }
        return super.clickRelease();
    }

    // Slab cutting
    public void slabCuttingClient() {
        if (hasHandsOut() || getArmSummonActive()) {
            return;
        }
        if (canCreateSlab() && !isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !this.onCooldown(PowerIndex.SKILL_1_GUARD) && canExecuteMoveWithLevel(getSlabCuttingLevel())) {
            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1_BLOCK, true);
            tryPowerPacket(PowerIndex.POWER_1_BLOCK);
        }
    }

    public void slabCuttingServer() {
        this.setAttackTimeDuring(-10);
        // this.setCooldown(PowerIndex.SKILL_1_GUARD, getCooldownSlabCutting());
        if (!this.self.level().isClientSide() && this.self instanceof Player player) {
            if (MainUtil.getIsGamemodeApproriateForGrief(player)) {
                if (canCreateSlab()) {
                    this.animateStand(SilverChariotEntity.SC_SLAB_CUTTING);
                    createSlab();
                    this.setCooldown(PowerIndex.SKILL_1_GUARD, getCooldownSlabCutting());
                    if (this.getSelf() instanceof Player) {
                        S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_1_GUARD, getCooldownSlabCutting());
                    }
                }
            }
        }
    }

    public boolean createSlab() {
        // HitResult res = this.self.pick(5.0d, 0.0f, false);
        LivingEntity origin = actionOrigin();
        HitResult res = origin.pick(this.getReach(), 0.0f, false);

        if (res.getType() == HitResult.Type.BLOCK) {
            BlockHitResult bhr = (BlockHitResult) res;
            BlockPos bp = bhr.getBlockPos();
            BlockState bs = this.self.level().getBlockState(bp);

            Block slab = MainUtil.SILVER_CHARIOT_BLOCK_TO_SLAB.get(bs.getBlock());
            if (slab != null ) {
                self.level().setBlock(
                        bp,
                        slab.defaultBlockState(),
                        Block.UPDATE_ALL
                );

                ItemStack stack = new ItemStack(slab, 1);
                if (this.self instanceof Player player) {
                    if (!player.getInventory().add(stack)) {
                        player.drop(stack, false);
                    }
                }

                addEXP(1);
                playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_SLAB_CUTTING_EVENT,
                        SoundSource.PLAYERS, 1F, 1F);
                /*
                sendParticlesIfPossible(
                        self.level(), ParticleTypes.SWEEP_ATTACK,
                        origin.getX(), origin.getY() + 1.1D, origin.getZ(),
                        4, 0, 0, 0, 0.5
                );
                */
                sendParticlesIfPossible(
                        self.level(), ParticleTypes.SWEEP_ATTACK,
                        0, 0, 0,
                        1, bp.getX(), bp.getY(), bp.getZ(), 0.5
                );

                return true;
            }
        }
        return false;
    }

    public boolean canCreateSlab() {
        // HitResult res = this.self.pick(5.0d, 0.0f, false);
        LivingEntity origin = actionOrigin();
        HitResult res = origin.pick(this.getReach(), 0.0f, false);

        if (res.getType() == HitResult.Type.BLOCK) {
            BlockHitResult bhr = (BlockHitResult) res;
            BlockPos bp = bhr.getBlockPos();
            BlockState bs = this.self.level().getBlockState(bp);

            Block slab = MainUtil.SILVER_CHARIOT_BLOCK_TO_SLAB.get(bs.getBlock());
            if (slab != null) {
                return true;
            }
        }
        return false;
    }



    // Self grab
    public void controlModeOne() {

    }

    public void selfGrabClient() {
        if (hasHandsOut() || getArmSummonActive()) {
            return;
        }
        if (isRegainingArmourFromDesummon()) {
            return;
        }
        if (vaultOrFallBraceFails()) {
            if (this.self.onGround()) {
                boolean jojoveinLikeKeys = !ClientNetworking.getAppropriateConfig().generalStandSettings.standJumpAndDashShareCooldown;
                if ((jojoveinLikeKeys && !this.onCooldown(PowerIndex.SKILL_3)) ||
                        (!jojoveinLikeKeys && !this.onCooldown(PowerIndex.GLOBAL_DASH))) {
                    if (canExecuteMoveWithLevel(getSelfGrabLevel())) {
                        if (jojoveinLikeKeys) {
                            this.setCooldown(PowerIndex.SKILL_3, getCooldownSelfGrab());
                        } else {
                            this.setCooldown(PowerIndex.GLOBAL_DASH, getCooldownSelfGrab());
                        }
                        ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_SELF_GRAB, true);
                        tryPowerPacket(SILVER_CHARIOT_SELF_GRAB);
                    }
                }
            }
        }
        /*
        if (this.self.level().isClientSide() && !isRegainingArmourFromDesummon() && !this.onCooldown(PowerIndex.SKILL_3) && canExecuteMoveWithLevel(getSelfGrabLevel())) {
            // this.controlMode = CONTROL_MODE_SELF_CARRY;
            ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_SELF_GRAB, true);
            tryPowerPacket(SILVER_CHARIOT_SELF_GRAB);
            // ((StandUser) this.getSelf()).roundabout$tryIntPower(SILVER_CHARIOT_SELF_GRAB, true, 1);
            // tryIntPowerPacket(SILVER_CHARIOT_SELF_GRAB, 1);
        }
        */
    }

    // private SilverChariotEntity mountedEntity;
    public SilverChariotMountEntity mountEntity;

    private int selfCarryHoverTicks = maxSelfCarryHoverTicks;

    public int getSelfCarryHoverTicks() {
        return selfCarryHoverTicks;
    }

    public void setSelfCarryHoverTicks(int selfCarryHoverTicks) {
        this.selfCarryHoverTicks = selfCarryHoverTicks;
    }

    private static final int maxSelfCarryHoverTicks = 100;

    public int getMaxSelfCarryHoverTicks() {
        return maxSelfCarryHoverTicks;
    }

    public void selfGrabServer() {
        // this.setAttackTimeDuring(-20);
        this.setActivePower(SILVER_CHARIOT_SELF_GRAB);
        if (!this.self.level().isClientSide() && !this.isPiloting()) {
            this.setCooldown(PowerIndex.SKILL_3, this.getCooldownSelfGrab());
            this.setSelfCarryMode(true);
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved() && standEntity instanceof SilverChariotEntity silverChariot) {
                silverChariot.setSelfCarryMode(true);
            }

            playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BLOCK_GRAB_EVENT, SoundSource.PLAYERS, 1.0F, 1.3F);
            // this.setActivePower(PowerIndex.POWER_3_SNEAK);
            poseStand(OffsetIndex.BENEATH_CARRY_USER);
            this.animateStand(SilverChariotEntity.SC_USER_CARRY);

            if (this.mountEntity != null && this.mountEntity.isAlive() && !this.mountEntity.isRemoved()) {
                this.mountEntity.ejectPassengers();
                this.mountEntity.discard();
                this.mountEntity = null;
            } else {
            }

            // SilverChariotMountEntity scme = ModEntities.SC_MOUNT.create(this.self.level());
            SilverChariotMountEntity scme = new SilverChariotMountEntity(this.self.level());
            scme.setPos(this.self.getPosition(1));
            mountEntity = scme;
            this.self.level().addFreshEntity(mountEntity);
            this.self.startRiding(mountEntity, true);
            // this.mountEntity = scme;
            // this.self.startRiding(this.mountEntity, true);
        }
    }

    public void selfGrabUpdate() {

    }

    private boolean selfThrowMode = false;
    public boolean getSelfThrowMode() {
        return selfThrowMode;
    }
    public void setSelfThrowMode(boolean value) {
        selfThrowMode = value;
    }

    public boolean selfThrowServer() {
        this.setAttackTimeDuring(-10);
        this.animateStand(SilverChariotEntity.SC_USER_THROW);
        this.setActivePower(SILVER_CHARIOT_THROW_USER);
        if (!this.self.level().isClientSide()) {
            // setCooldown(PowerIndex.SKILL_4, this.getCooldownSelfThrow());
            if (isUsableMountEntity(mountEntity)) {
                mountEntity.ejectPassengers();
                mountEntity.discard();
                mountEntity = null;
                if (this.getStandEntity(self) instanceof SilverChariotEntity silverChariot) {
                    silverChariot.setOffsetType(OffsetIndex.LOOSE_NOLEAN);
                }
                if (Math.random() > 0.5) {
                    addEXP(1);
                }
                ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
                ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(true);
                playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.STAND_LEAP_EVENT, SoundSource.PLAYERS, 2.3F, (float) (0.98 + (Math.random() * 0.04)));
            }
        }
        return true;
    }

    @Override
    public Vector3f getLeapColor() {
        return new Vector3f(192F/255F,192F/255F,192F/255F);
    }

    public boolean tryReboundLeap(){
        if (!this.getSelf().onGround() && ((StandUser) this.getSelf()).roundabout$getLeapTicks() > -1) {
            /*Stand leap rebounds*/
            standRebound();
            return true;
        }
        return false;
    }

    public boolean canStandRebound(){
        Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        boolean isUpOrDown = (gravD == Direction.UP || gravD == Direction.DOWN);
        boolean isEastOrWest = (gravD == Direction.EAST || gravD == Direction.WEST);
        boolean isNorthOrSouth = (gravD == Direction.NORTH || gravD == Direction.SOUTH);

        if (!isUpOrDown){
            if (
                    this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).above()).isSolid() ||
                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).below()).isSolid() ||

                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).above()).isSolid() ||
                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).below()).isSolid()
            ){
                return true;
            }

            if (!isEastOrWest){
                if (this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).above().east()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).below().east()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).above().west()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).below().west()).isSolid() ||

                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).above().east()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).below().east()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).above().west()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).below().west()).isSolid()
                ){
                    return true;
                }
            }

            if (!isNorthOrSouth){
                if (this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).above().north()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).below().north()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).above().south()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).below().south()).isSolid() ||

                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).above().north()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).below().north()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).above().south()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).below().south()).isSolid()
                ){
                    return true;
                }
            }
        }

        if (!isEastOrWest){
            if (
                    this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).east()).isSolid() ||
                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).west()).isSolid() ||

                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).east()).isSolid() ||
                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).west()).isSolid()
            ){
                return true;
            }

            if (!isUpOrDown){
                if (this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).east().above()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).west().above()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).east().below()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).west().below()).isSolid() ||

                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).east().above()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).west().above()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).east().below()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).west().below()).isSolid()
                ){
                    return true;
                }
            }

            if (!isNorthOrSouth){
                if (this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).east().north()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).west().north()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).east().south()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).west().south()).isSolid() ||

                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).east().north()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).west().north()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).east().south()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).west().south()).isSolid()
                ){
                    return true;
                }
            }
        }

        if (!isNorthOrSouth){
            if (
                    this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).north()).isSolid() ||
                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).south()).isSolid() ||

                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).north()).isSolid() ||
                            this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).south()).isSolid()
            ){
                return true;
            }

            if (!isEastOrWest){
                if (this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).north().east()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).south().east()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).north().west()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).south().west()).isSolid() ||

                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).north().east()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).south().east()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).north().west()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).south().west()).isSolid()
                ){
                    return true;
                }
            }

            if (!isUpOrDown){
                if (this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).north().above()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).south().above()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).north().below()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).south().below()).isSolid() ||

                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).north().above()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).south().above()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).north().below()).isSolid() ||
                        this.getSelf().level().getBlockState(this.getSelf().getOnPos().relative(gravD.getOpposite()).relative(gravD.getOpposite()).south().below()).isSolid()
                ){
                    return true;
                }
            }
        }

        return false;
    }

    public void standRebound(){

        if (!this.getSelf().onGround()) {
            if (bonusLeapCount > 0 && spacedJumpTime < 0 && !this.onCooldown(PowerIndex.EXTRA) && canStandRebound()) {
                spacedJumpTime = 5;

                bigLeap(this.getSelf(), 20F, (float) (0.17+(bonusLeapCount*0.17)));
                bonusLeapCount--;
                if (bonusLeapCount <=0){
                    this.setCooldown(PowerIndex.EXTRA, 100);
                }
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.BOUNCE,true);
                tryPowerPacket(PowerIndex.BOUNCE);
            }
        }
    }

    public void bigLeap(LivingEntity entity,float range, float mult){
        Vec3 vec3d = entity.getEyePosition(1);
        Vec3 vec3d2 = entity.getViewVector(1);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        BlockHitResult blockHit = entity.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));

        double mag = this.getSelf().getPosition(1).distanceTo(
                new Vec3(blockHit.getLocation().x, blockHit.getLocation().y,blockHit.getLocation().z))*0.75+1;
        Vec3 vec3 = new Vec3(
                (blockHit.getLocation().x - this.getSelf().getX())/mag,
                (blockHit.getLocation().y - this.getSelf().getY())/mag,
                (blockHit.getLocation().z - this.getSelf().getZ())/mag
        );
        Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        if (gravD != Direction.DOWN){
            vec3 = RotationUtil.vecWorldToPlayer(vec3,gravD);
        }
        vec3= new Vec3(
                vec3.x*mult*getSelfThrowMagnitudeModifierX(),
                0.6+Math.max(vec3.y,0)*mult*getSelfThrowMagnitudeModifierY(),
                // vec3.y*mult*getSelfThrowMagnitudeModifierY(),
                vec3.z*mult*getSelfThrowMagnitudeModifierZ()
        );

        MainUtil.takeUnresistableKnockbackWithY2(this.getSelf(),
                vec3.x,
                vec3.y,
                vec3.z
        );

    }

    public boolean canGrab(){
        if (self instanceof Player pl && this.getSelf().getVehicle() != null && ((StandUser) pl).roundabout$getStand() != null &&
                ((StandUser) pl).roundabout$getStand().is(this.getSelf().getRootVehicle())){
            return false;
        } else if (self.getRootVehicle().hasPassenger(this.getSelf())){
            return false;
        }

        return true;
    }

    public boolean hasEntity(){
        /*
        if (((StandUser) this.getSelf()).roundabout$getStand() != null){
            if ((((StandUser) this.getSelf()).roundabout$getStand().getFirstPassenger() != null)){
                return true;
            }
        }
        return false;
        */
        StandUser sels = getUserData(self);
        StandEntity stand = sels.roundabout$getStand();
        if (stand != null && stand.isAlive() && !stand.isRemoved()){
            if (stand.getFirstPassenger() != null){
                if (stand.level().dimension() == self.level().dimension()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void onActuallyHurt(DamageSource $$0, float $$1) {
        // TODO; Implement more damage for the stand without Silver Chariot's armour.
        super.onActuallyHurt($$0, $$1);
    }



    // Arm render mode
    public static AnimationDefinition getArmSummonThirdPersonAnimation(StandUser SU) {
        AnimationDefinition anim = null;
        if (SU.roundabout$getStandPowers() instanceof PowersSilverChariot PSC) {
            boolean leftArm = ((LivingEntity)SU).getMainArm() == HumanoidArm.LEFT;
            switch (SU.roundabout$getStandAnimation()) {
                case PowerIndex.GUARD -> anim = leftArm ? AnubisAnimations.L_Block : AnubisAnimations.Block;
            }
        }
        return anim;
    }

    public static AnimationDefinition getArmSummonFirstPersonAnimation(StandUser SU) {
        AnimationDefinition anim = null;
        if (SU.roundabout$getStandPowers() instanceof PowersSilverChariot PSC) {
            switch (SU.roundabout$getStandAnimation()) {
                case PowerIndex.GUARD -> {
                    if (SU.roundabout$getStandSkin() == SilverChariotEntity.ANUBIS_CHARIOT) {
                        if (PSC.self.getMainArm() == HumanoidArm.RIGHT) {
                            anim = SilverChariotArmSummonFirstPersonAnimations.SilverChariotAnubisArmSummonGuard;
                        } else {
                            anim = SilverChariotArmSummonFirstPersonAnimations.SilverChariotAnubisArmSummonGuardLeft;
                        }
                    } else {
                        if (PSC.self.getMainArm() == HumanoidArm.RIGHT) {
                            anim = SilverChariotArmSummonFirstPersonAnimations.SilverChariotArmSummonGuard;
                        } else {
                            anim = SilverChariotArmSummonFirstPersonAnimations.SilverChariotArmSummonGuardLeft;
                        }
                    }
                }
                case PowerIndex.ATTACK -> {
                    if (PSC.self.getMainArm() == HumanoidArm.RIGHT) {
                        anim = SilverChariotArmSummonFirstPersonAnimations.SilverChariotArmSummonAttack;
                    } else {
                        anim = SilverChariotArmSummonFirstPersonAnimations.SilverChariotArmSummonAttackLeft;
                    }
                }
            }
        }
        return anim;
    }

    public void setAnimation(byte b) {
        if (this.getSelf() instanceof Player P && this.isClient()) {
            ((IPlayerEntity)P).roundabout$SetPoseEmote(Poses.NONE.id);
        }
        this.getStandUserSelf().roundabout$setStandAnimation(b);
        this.getStandUserSelf().roundabout$getWornStandAnimation().stop();
        this.getStandUserSelf().roundabout$getWornStandAnimation().startIfStopped(this.getSelf().tickCount);
    }

    public void armRenderClient() {
        if (!isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !this.onCooldown(PowerIndex.SKILL_EXTRA) && canExecuteMoveWithLevel(getArmRenderLevel())) {
            ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_ARM_SUMMON, true);
            tryPowerPacket(SILVER_CHARIOT_ARM_SUMMON);
            setCooldown(PowerIndex.SKILL_EXTRA, getCooldownArmRender());
        }
    }

    public void armRenderServer() {
        if (!this.self.level().isClientSide()) {
            this.poseStand(OffsetIndex.FOLLOW);
            animateStand(SilverChariotEntity.IDLE);
            xTryPower(PowerIndex.NONE, true);
            if (!hasArmsOut) {
                // this.getStandUserSelf().roundabout$setCombatMode(true);
                StandEntity standEntity = this.getStandUserSelf().roundabout$getStand();
                if (standEntity != null) {
                    standEntity.forceDespawn(true);
                }
                isRenderingArms = true;
                handTicks = getMaxHandTicks();

                if (!this.self.isCrouching()) {
                    playStandUserOnlySoundsIfNearby(SUMMON_ARM_SOUND, 10, true, false);
                }
            } else {
                // this.getStandUserSelf().roundabout$setCombatMode(false);
            }
            hasArmsOut = !hasArmsOut;
            saveDiscAndSync();
        }
    }

    public float armSummonDamage(Entity entity) {
        if (this.getReducedDamage(entity)) {
            return levelupDamageMod(
                    multiplyPowerByStandConfigPlayers(ClientNetworking.getAppropriateConfig().silverChariotSettings.basePlayerDMGArmSummonSC)
            );
        } else {
            return levelupDamageMod(
                    multiplyPowerByStandConfigMobs(ClientNetworking.getAppropriateConfig().silverChariotSettings.baseMobDMGArmSummonSC)
            );
        }
    }

    public int armSummonAttackMaxTicks() {
        return Math.max(1, ClientNetworking.getAppropriateConfig().silverChariotSettings.attackMaxTicksArmSummonSC);
    }

    public void armSummonSetAttack() {

    }

    /*
    public float armSummonSpeedModifier() {
        return ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotAttackSpeedModifierArmSummon;
    }

    public float armSummonAttackTicksFromAttackSpeed() {
        return 20F / armSummonSpeedModifier();
    }
    */

    public boolean armSummonActive = false;

    public boolean getArmSummonActive() {
        return armSummonActive;
    }

    public void setArmSummonActive(boolean val) {
        armSummonActive = val;
    }

    public static float getSilverChariotArmSummonAmt(Entity entity, float partialTicks) {
        float heyFull = 0;
        if (entity instanceof LivingEntity LE) {
            StandUser user = ((StandUser) LE);
            boolean hasSilverChariotArmSummonOut = user.roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PSC.getArmSummonActive();
            int silverChariotArmSummonTicks = MainUtil.getWornStandVanishticksSafe(user, PowersSilverChariot.class);
        }
        return heyFull;
    }

    public void armSummonClient() {
        if (!isRegainingArmourFromDesummon() && !this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && !this.onCooldown(PowerIndex.SKILL_EXTRA) && canExecuteMoveWithLevel(getArmRenderLevel())) {
            ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_ARM_SUMMON, true);
            tryPowerPacket(SILVER_CHARIOT_ARM_SUMMON);
            setCooldown(PowerIndex.SKILL_EXTRA, 7);
        }
    }

    public void armSummonServer() {
        if (!this.self.level().isClientSide()) {
            this.poseStand(OffsetIndex.FOLLOW);
            animateStand(SilverChariotEntity.IDLE);
            xTryPower(PowerIndex.NONE, true);
            if (!armSummonActive) {
                StandEntity standEntity = this.getStandUserSelf().roundabout$getStand();
                if (standEntity != null) {
                    standEntity.forceDespawn(true);
                }
                if (!this.self.isCrouching()) {
                    playStandUserOnlySoundsIfNearby(SUMMON_ARM_SOUND, 10, true, false);
                }
            }
            armSummonActive = !armSummonActive;
            saveDiscAndSync();
        }
    }

    public boolean isBrawling = false;

    @Override
    public boolean isBrawling() {
        return false;
    }

    public boolean hasArmsOut = false;
    public boolean isRenderingArms = false;

    @Override
    public boolean hasHandsOut(){
        return hasArmsOut;
    }
    @Override
    public boolean hasHandsOutRendering(){
        return isRenderingArms && self instanceof Player;
    }

    @Override
    public void retractHands() {
        hasArmsOut = false;
        flipArmRendering();
    }

    @Override
    public void flipArmRendering() {
        handTicks = 0;
        isRenderingArms = false;
        saveDiscAndSync();
    }

    @Override
    public void refreshArms(){
        if (!self.level().isClientSide()) {
            isRenderingArms = true;
            handTicks = getMaxHandTicks();
        }
        super.refreshArms();
    }

    @Override
    public boolean rendersPlayer() {
        return hasHandsOut() || getArmSummonActive();
    }

    @Override
    public boolean interceptAttack() {
        // return (!hasHandsOut() && !isRegainingArmourFromDesummon() && !onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX));
        return (!isRegainingArmourFromDesummon());
    }

    @Override
    public boolean interceptGuard() {
        return (!isRegainingArmourFromDesummon() && !onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        $$0.putBoolean("armSummonActive", armSummonActive);
        // $$0.putBoolean("hasArmsOut",hasArmsOut);
        // $$0.putBoolean("isRenderingArms",isRenderingArms);
        // $$0.putBoolean("armoured", armoured);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
        if ($$0.contains("armSummonActive")) {
            armSummonActive = $$0.getBoolean("armSummonActive");
        }
        /*
        if ($$0.contains("hasArmsOut")) {
            hasArmsOut = $$0.getBoolean("hasArmsOut");
        }
        if ($$0.contains("isRenderingArms")) {
            isRenderingArms = $$0.getBoolean("isRenderingArms");
        }
        if ($$0.contains("armoured")) {
            armoured = $$0.getBoolean("armoured");
        }
        */
    }

    // Rapier shot
    public SilverChariotSwordProjectile rapierProjectile = null;

    public boolean isBusyFromRapierShot() {
        return activePower == SILVER_CHARIOT_RAPIER_SHOT_HOLD
                || activePower == SILVER_CHARIOT_RAPIER_SHOT
                || activePower == SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD
                || activePower == SILVER_CHARIOT_RAPIER_SHOT_PLATFORM;
    }

    public int getSwordProjectileType() {
        return ConfigManager.getClientConfig().dynamicSettings.silverChariotSwordProjectileType;
    }

    public void rapierShotSelectClient() {
        if (isBusyFromRapierShot()) {
            // return;
        }
        if (isRegainingArmourFromDesummon()) {
            return;
        }
        if (!this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && canExecuteMoveWithLevel(getRapierShotLevel())) {
            ((StandUser) this.self).roundabout$tryPower(SILVER_CHARIOT_SWORD_PROJECTILE_TYPE_CHANGE,true);
            if (isPacketPlayer()) {
                tryPowerPacket(SILVER_CHARIOT_SWORD_PROJECTILE_TYPE_CHANGE);
            }
        }
    }

    public void changeSwordProjectileType() {
        ConfigManager.getClientConfig().dynamicSettings.silverChariotSwordProjectileType = (ConfigManager.getClientConfig().dynamicSettings.silverChariotSwordProjectileType + 1) % 2;
        ConfigManager.saveClientConfig();
    }

    public void swordProjectileToggle() {
        if (this.self.level().isClientSide()) {
            this.changeSwordProjectileType();
        }
    }

    public void rapierShotClient() {
        if (isBusyFromRapierShot()) {
            // return;
        }
        if (isRegainingArmourFromDesummon()) {
            return;
        }
        if (hasHandsOut() || getArmSummonActive()) {
            return;
        }
        if (!this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && canExecuteMoveWithLevel(getRapierShotLevel())) {
            if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_HOLD) {
                ((StandUser) this.self).roundabout$tryPower(NONE, true);
                if (isPacketPlayer()) {
                    tryPowerPacket(NONE);
                }
                // this.setPowerNone();
            } else {
                ((StandUser) this.self).roundabout$tryPower(SILVER_CHARIOT_RAPIER_SHOT_HOLD, true);
                if (isPacketPlayer()) {
                    tryPowerPacket(SILVER_CHARIOT_RAPIER_SHOT_HOLD);
                }
            }
        }
    }

    public void rapierShotCharge() {
        // this.setAttackTimeDuring(-20);
        // this.setCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX, this.getCooldownRapierShot());
        this.animateStand(SilverChariotEntity.SC_RAPIER_SHOT_HOLD);
        this.poseStand(OffsetIndex.GUARD_FURTHER_RIGHT);
        // this.setAttackTimeDuring(0);
        this.setActivePower(SILVER_CHARIOT_RAPIER_SHOT_HOLD);
        LivingEntity origin = actionOrigin();
        if (!this.self.level().isClientSide()) {

            // playStandUserOnlySoundsIfNearby(SoundIndex.SUMMON_SOUND, 27, false,true);
            playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.VAMPIRE_GLEAM_EVENT, SoundSource.PLAYERS, 1F, (float) (1.2f + Math.random() * 0.03f));
        }
    }

    public void updateRapierShotCharge() {
        if (!this.self.level().isClientSide()) {
            if (this.attackTimeDuring >= this.rapierShotWindup()) {
                if (this.self instanceof Player) {
                    if (isPacketPlayer()) {
                        ((StandUser) this.self).roundabout$tryPower(SILVER_CHARIOT_RAPIER_SHOT, true);
                        tryPowerPacket(SILVER_CHARIOT_RAPIER_SHOT);
                    } else {
                        ((StandUser) this.self).roundabout$tryPower(SILVER_CHARIOT_RAPIER_SHOT, true);
                    }
                }
            }
        }
    }

    public void rapierShotServer() {
        this.setCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX, this.getCooldownRapierShot());
        this.animateStand(SilverChariotEntity.SC_RAPIER_SHOT_RELASE);
        this.poseStand(OffsetIndex.GUARD_FURTHER_RIGHT);
        this.setAttackTimeDuring(-10);
        this.setActivePower(SILVER_CHARIOT_RAPIER_SHOT);
        if (!this.self.level().isClientSide()) {
            StandEntity standEntity = this.getStandEntity(this.self);
            // byte skin = standEntity.getSkin();
            // byte skin = standEntity != null ? standEntity.getSkin() : 0;
            byte skin = this.getStandUserSelf().roundabout$getStandSkin();
            if (standEntity instanceof SilverChariotEntity SCE) {
                LivingEntity origin = isPiloting() ? SCE : self;
                SilverChariotSwordProjectile rapier = new SilverChariotSwordProjectile(this.self, origin.getEyePosition().x, origin.getEyePosition().y, origin.getEyePosition().z, this.self.level(), SilverChariotSwordProjectile.BASE_SHOT, skin);
                // rapier.setPos(origin.getX(), origin.getEyeY() - 0.1D, origin.getZ());
                // rapier.absMoveTo(origin.getX(), origin.getY(), origin.getZ());
                // rapier.setUser(origin);
                rapier.setMovementTicks(1);
                rapier.setUser(this.self);
                rapier.setOwner(this.self);
                rapier.pickup = AbstractArrow.Pickup.DISALLOWED;
                // rapier.setRapierShotType(SilverChariotRapierShotEntity.BASE);
                // rapier.setBounces(1);
                // rapier.pickup = AbstractArrow.Pickup.DISALLOWED;
                float speed = baseSpeedSwordProjectile() * getSwordProjectileSpeedMultiplier();

                // rapier.setPos(origin.getEyePosition().x, origin.getEyePosition().y, origin.getEyePosition().z);
                rapier.setPos(origin.getEyePosition().x, origin.getEyeY() - 0.10D, origin.getEyePosition().z);
                // rapier.setXRot(origin.getXRot()%360);
                rapier.shootFromRotationDeltaAgnostic(origin, origin.getXRot(), origin.getYRot(), 0F, speed, 0F);
                // rapier.initRotateFromVelocity(speed);

                self.level().addFreshEntity(rapier);
                playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_RAPIER_SHOT_EVENT,
                        SoundSource.PLAYERS, 1.0F, 1.0F);
            }
            this.hasRapier = false;
            syncRapierStatus(RAPIER_NOT_ACTIVE);
        }
    }



    // Rapier shot platform
    public void rapierShotPlatformClient() {
        if (isBusyFromRapierShot()) {
            // return;
        }
        if (isRegainingArmourFromDesummon()) {
            return;
        }
        if (hasHandsOut() || getArmSummonActive()) {
            return;
        }
        if (!this.onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX) && canExecuteMoveWithLevel(getRapierShotLevel())) {
            if (this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD) {
                ((StandUser) this.self).roundabout$tryPower(NONE, true);
                if (isPacketPlayer()) {
                    tryPowerPacket(NONE);
                }
                // this.setPowerNone();
            } else {
                ((StandUser) this.self).roundabout$tryPower(SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD, true);
                if (isPacketPlayer()) {
                    tryPowerPacket(SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD);
                }
            }
        }
    }

    public void rapierShotPlatformCharge() {
        // this.setAttackTimeDuring(-20);
        // this.setCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX, this.getCooldownRapierShot());
        this.animateStand(SilverChariotEntity.SC_RAPIER_SHOT_HOLD);
        this.poseStand(OffsetIndex.GUARD_FURTHER_RIGHT);
        // this.setAttackTimeDuring(0);
        this.setActivePower(SILVER_CHARIOT_RAPIER_SHOT_PLATFORM_HOLD);
        LivingEntity origin = actionOrigin();
        if (!this.self.level().isClientSide()) {

            // playStandUserOnlySoundsIfNearby(SoundIndex.SUMMON_SOUND, 27, false,true);
            playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.VAMPIRE_GLEAM_EVENT, SoundSource.PLAYERS, 1F, (float) (1.2f + Math.random() * 0.03f));
        }
    }

    public void updateRapierShotPlatformCharge() {
        if (this.attackTimeDuring >= this.rapierShotWindup()) {
            if (this.self instanceof Player) {
                if (isPacketPlayer()) {
                    ((StandUser) this.self).roundabout$tryPower(SILVER_CHARIOT_RAPIER_SHOT_PLATFORM, true);
                    tryPowerPacket(SILVER_CHARIOT_RAPIER_SHOT_PLATFORM);
                }
            }
        }
    }

    public void rapierShotPlatformServer() {
        this.setCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX, this.getCooldownRapierShot());
        this.animateStand(SilverChariotEntity.SC_RAPIER_SHOT_RELASE);
        this.poseStand(OffsetIndex.GUARD_FURTHER_RIGHT);
        this.setAttackTimeDuring(-10);
        this.setActivePower(SILVER_CHARIOT_RAPIER_SHOT_PLATFORM);
        if (!this.self.level().isClientSide()) {
            StandEntity standEntity = this.getStandEntity(this.self);
            // byte skin = standEntity.getSkin();
            // byte skin = standEntity != null ? standEntity.getSkin() : 0;
            byte skin = this.getStandUserSelf().roundabout$getStandSkin();
            if (standEntity instanceof SilverChariotEntity SCE) {
                LivingEntity origin = isPiloting() ? SCE : self;
                SilverChariotSwordProjectile rapier = new SilverChariotSwordProjectile(this.self, origin.getEyePosition().x, origin.getEyePosition().y, origin.getEyePosition().z, this.self.level(), SilverChariotSwordProjectile.PLATFORM_SHOT, skin);
                // rapier.setPos(origin.getX(), origin.getEyeY() - 0.1D, origin.getZ());
                // rapier.absMoveTo(origin.getX(), origin.getY(), origin.getZ());
                // rapier.setUser(origin);
                rapier.setMovementTicks(1);
                rapier.setUser(this.self);
                rapier.setOwner(this.self);
                rapier.pickup = AbstractArrow.Pickup.DISALLOWED;
                // rapier.setRapierShotType(SilverChariotRapierShotEntity.BASE);
                // rapier.setBounces(1);
                // rapier.pickup = AbstractArrow.Pickup.DISALLOWED;
                float speed = baseSpeedSwordProjectile() * getSwordProjectileSpeedMultiplier();

                // rapier.setPos(origin.getEyePosition().x, origin.getEyePosition().y, origin.getEyePosition().z);
                rapier.setPos(origin.getEyePosition().x, origin.getEyeY() - 0.10D, origin.getEyePosition().z);
                // rapier.setXRot(origin.getXRot()%360);
                rapier.shootFromRotationDeltaAgnostic(origin, origin.getXRot(), origin.getYRot(), 0F, speed, 0F);
                // rapier.initRotateFromVelocity(speed);

                self.level().addFreshEntity(rapier);
                playSoundIfPossible(self.level(),null, origin.blockPosition(), ModSounds.SILVER_CHARIOT_RAPIER_SHOT_EVENT,
                        SoundSource.PLAYERS, 1.0F, 1.0F);
            }
            this.hasRapier = false;
            syncRapierStatus(RAPIER_NOT_ACTIVE);
        }
    }



    public void secretSkinUnlockTrigger() {
        if (this.getSelf() instanceof Player PE) {
            StandUser user = ((StandUser) PE);
            IPlayerEntity ipe = ((IPlayerEntity) PE);

            ipe.roundabout$setUnlockedBonusSkin(true);
            playSoundIfPossible(self.level(),null, self.getX(), self.getY(),
                    self.getZ(), ModSounds.UNLOCK_SKIN_EVENT, self.getSoundSource(), 2.0F, 1.0F);

            user.roundabout$setStandSkin(SilverChariotEntity.ANUBIS_CHARIOT);
            ((ServerPlayer) ipe).displayClientMessage(
                    Component.translatable("unlock_skin.roundabout.silver_chariot.anubis"), true
            );
            user.roundabout$summonStand(self.level(), true, false);
        }
    }



    @Override
    public void tickStandRejection(MobEffectInstance effect) {
        if (!this.getSelf().level().isClientSide()) {
            float kbs = 0;
            float pow = 0;
            boolean throwPunch = false;
            SoundEvent SE = null;
            float pitch = 0;
            if (effect.getDuration() == 13 || effect.getDuration() == 7) {
                kbs = 0.2F;
                pow = getPunchStrength(this.getSelf());
                throwPunch = true;
                SE = ModSounds.SILVER_CHARIOT_HIT_3_EVENT;
                if (effect.getDuration() == 7) {
                    pitch = 1.24F;
                } else {
                    pitch = 1.17F;
                }
            } else if (effect.getDuration() == 1) {
                kbs = 1F;
                pow = getHeavyPunchStrength(this.getSelf());
                throwPunch = true;
                SE = ModSounds.SILVER_CHARIOT_HIT_4_EVENT;
                pitch = 1.2F;
                if (!this.self.level().isClientSide()) {
                    Byte LastHitSound = this.getLastHitSound();
                    this.playStandUserOnlySoundsIfNearby(LastHitSound, 15, false,
                            true);
                }
            }

            if (throwPunch) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, 0.95F, pitch);
                if (StandDamageEntityAttack(this.getSelf(), pow, 0, this.self)) {
                    takeDeterminedKnockback(this.self, this.getSelf(), kbs);
                    if ((kbs *= (float) (1.0 - ((LivingEntity)this.getSelf()).getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
                        return;
                    }
                    if (MainUtil.isKnockbackImmune(this.getSelf())){
                        return;
                    }
                    this.getSelf().hurtMarked = true;
                    Vec3 vec3d2 = new Vec3(Mth.sin(
                            this.getSelf().getYRot() * ((float) Math.PI / 180)),
                            0,
                            -Mth.cos(this.getSelf().getYRot() * ((float) Math.PI / 180))).normalize().scale(kbs).reverse();
                    this.getSelf().setDeltaMovement(- vec3d2.x,
                            this.getSelf().onGround() ? 0.28 : 0,
                            - vec3d2.z);
                    this.getSelf().hasImpulse = true;
                }
            }
        }
    }

    @Override
    public void tickMobAI(LivingEntity attackTarget) {
        double RNG;
        boolean upAiNow;
        double dist;
        boolean isCreeper;
        boolean isSkeleton;
        boolean isStray;
        if (tickGenericFallBraceAI()) {
            return;
        }
        if (attackTarget != null && attackTarget.isAlive() && !this.isDazed(this.getSelf())){
            upAiNow = upAi(attackTarget);
            dist = attackTarget.distanceTo(this.self);
            isCreeper = this.self instanceof Creeper;
            isSkeleton = this.self instanceof Skeleton;
            isStray = this.self instanceof Stray;

            if (isCreeper) {
                // boolean isRapierShotHoldActive = this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT_HOLD;
                // boolean isRapierShotReleaseActive = this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT;
                boolean isRapierShotReleased = this.getActivePower() == SILVER_CHARIOT_RAPIER_SHOT;
                if (dist <= 5 && !onCooldown(SKILL_SILVER_CHARIOT_SWORD_SHOOT_INDEX)) {
                    if (!isRapierShotReleased) {
                        rotateMobHead(attackTarget);
                        ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_RAPIER_SHOT, true);
                    }
                } else {
                    if (isRapierShotReleased) {
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    }
                }
            } else if (isSkeleton || isStray) {
                boolean isRapierSpinActive = this.getActivePower() == SILVER_CHARIOT_RAPIER_SPIN;
                if (dist <= 8) {
                    if (!isRapierSpinActive) {
                        rotateMobHead(attackTarget);
                        ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_RAPIER_SPIN, true);
                    }
                } else {
                    if (isRapierSpinActive) {
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    }
                }
            } else {
                if ((this.getActivePower() == PowerIndex.ATTACK || this.getActivePower() == PowerIndex.BARRAGE)
                        || attackTarget.distanceTo(this.getSelf()) <= 5){
                    rotateMobHead(attackTarget);
                }

                Entity targetEntity = getTargetEntity(this.self, -1);
                if (targetEntity != null && targetEntity.is(attackTarget)) {
                    if (this.attackTimeDuring <= -1) {
                        RNG = Math.random();
                        if (RNG < 0.35 && targetEntity instanceof Player && this.activePowerPhase <= 0 && !wentForCharge){
                            wentForCharge = true;
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.BARRAGE_CHARGE, true);
                        } else if (this.activePowerPhase < this.activePowerPhaseMax || this.attackTime >= this.attackTimeMax) {
                            wentForCharge = false;
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.ATTACK, true);
                        }
                    }
                } else if ((this.getSelf() instanceof Spider || this.getSelf() instanceof Slime || upAiNow
                        || this.getSelf() instanceof Rabbit || this.getSelf() instanceof AbstractVillager
                        || this.getSelf() instanceof Piglin || this.getSelf() instanceof Vindicator) &&
                        this.getSelf().onGround() && dist <= 19 && dist >= 5) {
                    if (!onCooldown(PowerIndex.GLOBAL_DASH)) {
                        // For simplicity mobs use a stand leap ability

                        this.setCooldown(PowerIndex.GLOBAL_DASH, 300);
                        bonusLeapCount = 3;
                        this.getSelf().setXRot(getLookAtEntityPitch(this.getSelf(), attackTarget));
                        float yrot = getLookAtEntityYaw(this.getSelf(), attackTarget);
                        this.getSelf().setYRot(yrot);
                        this.getSelf().setYRot(yrot);
                        this.getSelf().setYHeadRot(yrot);
                        bigLeap(this.getSelf(), 20, 1);
                        ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
                        ((StandUser) this.getSelf()).roundabout$tryPower(SILVER_CHARIOT_THROW_USER, true);
                    }
                }
            }
        }
    }

    @Override
    public void rollSkin() {
        StandUser user = getUserData(this.self);
        if (this.self instanceof Zombie){
            user.roundabout$setStandSkin(SilverChariotEntity.PART_3_MANGA);
        } else if (this.self instanceof Husk) {
            user.roundabout$setStandSkin(SilverChariotEntity.PHARAOH);
        } else if (this.self instanceof Creeper){
            user.roundabout$setStandSkin(SilverChariotEntity.JOJONIUM_B);
        } else if (this.self instanceof WanderingTrader){
            user.roundabout$setStandSkin(SilverChariotEntity.SANDY);
        } else if (this.self instanceof Warden){
            user.roundabout$setStandSkin(SilverChariotEntity.NIGHTMARE);
        } else if (this.self instanceof Raider){
            user.roundabout$setStandSkin(SilverChariotEntity.END_OF_THE_WORLD);
        } else if (this.self instanceof Piglin ||
                this.self instanceof Rabbit){
            user.roundabout$setStandSkin(SilverChariotEntity.PASSIONE);
        } else if (this.self instanceof IronGolem){
            user.roundabout$setStandSkin(SilverChariotEntity.PART_5);
        } else if (this.self instanceof EnderMan || this.self instanceof EnderDragon || this.self instanceof Endermite){
            user.roundabout$setStandSkin(SilverChariotEntity.PURPLE);
        }
    }

    // WIP dev status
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
        return Component.literal("SeriousGopher").withStyle(ChatFormatting.GRAY);
    }
}
