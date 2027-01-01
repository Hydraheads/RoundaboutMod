package net.hydra.jojomod.util.config;

import com.google.gson.*;

import com.mojang.datafixers.util.Pair;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.config.annotation.*;
import net.hydra.jojomod.util.option.ConfigOptionReference;
import net.hydra.jojomod.util.option.Reflection;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.zetalasis.hjson.JsonValue;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class ConfigManager {
    public static final Gson GSON = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .setPrettyPrinting()
            .create();
    private static final Gson NETWORK_GSON = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .create();
    private static Path clientConfigPath;
    private static Path localConfigPath;
    private static Path serverConfigPath;
    private static Path advancedConfigPath;

    private static boolean loaded = false;

    public static Config getConfig() {
        //if (Networking.isDedicated()) return Config.getServerInstance();
        return Config.getLocalInstance();
    }
    public static AdvancedConfig getAdvancedConfig() {
        return AdvancedConfig.getInstance();
    }
    public static ClientConfig getClientConfig() {
        return ClientConfig.getLocalInstance();
    }

    public static void loadConfigs(Path client,  Path advanced,
                                   //Path server
                                   Path actualClient) {
        clientConfigPath = actualClient;
        localConfigPath = client;
        serverConfigPath = client;
        advancedConfigPath = advanced;
        loadClientConfig();
        loadLocalConfig();
        loadServerConfig();
        loadAdvancedConfig();
        ConfigManager.loadBlacklists();
        ConfigManager.loadThrownItemDestructionBlacklist();
        loaded = true;
    }

    public static Path getClientConfigPath() {
        return clientConfigPath;
    }
    public static Path getAdvenceConfigPath() {
        return advancedConfigPath;
    }

    public static void loadBlacklists2()
    {
        if (getAdvancedConfig().freezableBlocksListWA != null)
        {
            MainUtil.FREEZABLE_BLOCKS.clear();
            for (String entry : getAdvancedConfig().freezableBlocksListWA) {
                try {
                    String[] split = entry.split(":");

                    if (split.length != 4) {
                        Roundabout.LOGGER.warn("Invalid freezable block entry: {}", entry);
                        continue;
                    }

                    ResourceLocation sourceId =
                            new ResourceLocation(split[0], split[1]);

                    ResourceLocation targetId =
                            new ResourceLocation(split[2], split[3]);

                    Block sourceBlock = BuiltInRegistries.BLOCK.get(sourceId);
                    if (sourceBlock == Blocks.AIR && !sourceId.toString().equals("minecraft:air")) {
                        Roundabout.LOGGER.warn("Invalid freezable block entry: source block '{}' does not exist", sourceId);
                        continue;
                    }
                    Block targetBlock = BuiltInRegistries.BLOCK.get(targetId);
                    if (targetBlock == Blocks.AIR && !targetId.toString().equals("minecraft:air")) {
                        Roundabout.LOGGER.warn("Invalid freezable block entry: source block '{}' does not exist", sourceId);
                        continue;
                    }

                    MainUtil.FREEZABLE_BLOCKS.put(sourceBlock, targetBlock);

                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse freezable block entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().freezableBlocksFlintAndSteel != null)
        {
            MainUtil.FREEZABLE_BLOCK_ITEMS.clear();
            for (String entry : getAdvancedConfig().freezableBlocksFlintAndSteel) {
                try {
                    String[] split = entry.split(":");

                    if (split.length != 4) {
                        Roundabout.LOGGER.warn("Invalid freezable block entry: {}", entry);
                        continue;
                    }

                    ResourceLocation sourceId =
                            new ResourceLocation(split[0], split[1]);

                    ResourceLocation targetId =
                            new ResourceLocation(split[2], split[3]);

                    Block sourceBlock = BuiltInRegistries.BLOCK.get(sourceId);
                    Block targetBlock = BuiltInRegistries.BLOCK.get(targetId);


                    MainUtil.FREEZABLE_BLOCK_ITEMS.put(sourceBlock, targetBlock);

                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse freezable block entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().kingNothingBlockFormPredictionsV5 != null) {
            MainUtil.KING_NOTHING_BLOCK_FORM_PREDICT.clear();
            for (String entry : getAdvancedConfig().kingNothingBlockFormPredictionsV5) {
                try {
                    String[] split = entry.split(":");

                    if (split.length != 4) {
                        Roundabout.LOGGER.warn("Invalid block form predict entry: {}", entry);
                        continue;
                    }

                    ResourceLocation sourceId = new ResourceLocation(split[0], split[1]);
                    Item sourceItem = BuiltInRegistries.ITEM.get(sourceId);
                    if (sourceItem.equals(Items.AIR)) {
                        Roundabout.LOGGER.warn("Invalid block form predict input: {}", sourceId);
                        continue;
                    }
                    ResourceLocation targetId = new ResourceLocation(split[2], split[3]);
                    Block targetBlock = BuiltInRegistries.BLOCK.get(targetId);
                    if (targetBlock.asItem().equals(Items.AIR) || targetBlock.equals(Blocks.AIR)) {
                        Roundabout.LOGGER.warn("Invalid block form predict output: {}", targetId);
                        continue;
                    }
                    MainUtil.KING_NOTHING_BLOCK_FORM_PREDICT.put(sourceItem, targetBlock);
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse block form predict entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().kingNothingEntityFormPredictionsV6 != null) {
            MainUtil.KING_NOTHING_ENTITY_FORM_PREDICT.clear();
            for (String entry : getAdvancedConfig().kingNothingEntityFormPredictionsV6) {
                try {
                    String[] split = entry.split(":");

                    if (split.length != 4) {
                        Roundabout.LOGGER.warn("Invalid entity form predict entry: {}", entry);
                        continue;
                    }

                    ResourceLocation sourceId = new ResourceLocation(split[0], split[1]);
                    Item sourceItem = BuiltInRegistries.ITEM.get(sourceId);
                    if (sourceItem.equals(Items.AIR)) {
                        Roundabout.LOGGER.warn("Invalid entity form predict input: {}", sourceId);
                        continue;
                    }
                    if (MainUtil.KING_NOTHING_BLOCK_FORM_PREDICT.containsKey(sourceItem)) {
                        Roundabout.LOGGER.warn("Form predict input '{}' is already in the block form predict list", sourceId);
                        continue;
                    }
                    ResourceLocation targetId = new ResourceLocation(split[2], split[3]);
                    EntityType<?> targetEntity = BuiltInRegistries.ENTITY_TYPE.get(targetId);
                    if ((targetEntity.equals(EntityType.PIG) && !targetId.equals(new ResourceLocation("minecraft", "pig")))
                            || targetEntity.equals(EntityType.PLAYER)) {
                        Roundabout.LOGGER.warn("Invalid entity form predict output: {}", targetId);
                        continue;
                    }
                    MainUtil.KING_NOTHING_ENTITY_FORM_PREDICT.put(sourceItem, targetEntity);
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse entity form predict entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().kingNothingBlockGroupsV7 != null) {
            MainUtil.KING_NOTHING_BLOCK_GROUPS.clear();
            MainUtil.KING_NOTHING_BLOCK_KEYS.clear();
            for (String entry : getAdvancedConfig().kingNothingBlockGroupsV7) {
                try {
                    String[] split = entry.split(":");
                    if (split.length != 3) {
                        Roundabout.LOGGER.warn("Invalid block group entry: {}", entry);
                        continue;
                    }
                    String groupID = split[0];
                    Set<Block> group = new HashSet<>();
                    boolean groupIsPresent = false;
                    if (MainUtil.KING_NOTHING_BLOCK_GROUPS.containsKey(groupID)) {
                        group = MainUtil.KING_NOTHING_BLOCK_GROUPS.get(groupID);
                        groupIsPresent = true;
                    }
                    ResourceLocation targetId = new ResourceLocation(split[1], split[2]);
                    Block targetBlock = BuiltInRegistries.BLOCK.get(targetId);
                    if (targetBlock.equals(Blocks.AIR)
                            || targetBlock.defaultDestroyTime() < 0 || group.contains(targetBlock)) {
                        Roundabout.LOGGER.warn("Invalid block group value: {}", targetId);
                        continue;
                    }
                    MainUtil.KING_NOTHING_BLOCK_KEYS.put(targetBlock, groupID);
                    group.add(targetBlock);
                    if (!groupIsPresent) {
                        MainUtil.KING_NOTHING_BLOCK_GROUPS.put(groupID, group);
                    }
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse block group entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().kingNothingEntityGroupsV4 != null) {
            MainUtil.KING_NOTHING_ENTITY_GROUPS.clear();
            MainUtil.KING_NOTHING_ENTITY_KEYS.clear();
            for (String entry : getAdvancedConfig().kingNothingEntityGroupsV4) {
                try {
                    String[] split = entry.split(":");
                    if (split.length != 3) {
                        Roundabout.LOGGER.warn("Invalid entity group entry: {}", entry);
                        continue;
                    }
                    String groupID = split[0];
                    Set<EntityType<?>> group = new HashSet<>();
                    boolean groupIsPresent = false;
                    if (MainUtil.KING_NOTHING_ENTITY_GROUPS.containsKey(groupID)) {
                        group = MainUtil.KING_NOTHING_ENTITY_GROUPS.get(groupID);
                        groupIsPresent = true;
                    }
                    ResourceLocation targetId = new ResourceLocation(split[1], split[2]);
                    EntityType<?> targetEntity = BuiltInRegistries.ENTITY_TYPE.get(targetId);
                    if ((targetEntity.equals(EntityType.PIG) && !targetId.equals(new ResourceLocation("minecraft", "pig"))
                            || targetEntity.equals(EntityType.PLAYER) || group.contains(targetEntity))) {
                        Roundabout.LOGGER.warn("Invalid entity group value: {}", targetId);
                        continue;
                    }
                    MainUtil.KING_NOTHING_ENTITY_KEYS.put(targetEntity, groupID);
                    group.add(targetEntity);
                    if (!groupIsPresent) {
                        MainUtil.KING_NOTHING_ENTITY_GROUPS.put(groupID, group);
                    }
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse entity group entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().kingNothingBlockSniffBlacklistV4 != null) {
            MainUtil.kingNothingBlockSniffBlacklist.clear();
            MainUtil.kingNothingBlockSniffBlacklist.addAll(getAdvancedConfig().kingNothingBlockSniffBlacklistV4);
        }

        if (getAdvancedConfig().kingNothingMobSniffBlacklistv2 != null) {
            MainUtil.kingNothingMobSniffBlacklist.clear();
            MainUtil.kingNothingMobSniffBlacklist.addAll(getAdvancedConfig().kingNothingMobSniffBlacklistv2);
        }

        if (getAdvancedConfig().kingNothingBlockSniffOverridesV5 != null) {
            MainUtil.KING_NOTHING_BLOCK_SNIFF_OVERRIDES.clear();
            for (String entry : getAdvancedConfig().kingNothingBlockSniffOverridesV5) {
                try {
                    String[] split = entry.split(":");

                    if (split.length != 4) {
                        Roundabout.LOGGER.warn("Invalid block sniff override entry: {}", entry);
                        continue;
                    }

                    ResourceLocation sourceId = new ResourceLocation(split[0], split[1]);
                    Block sourceItem = BuiltInRegistries.BLOCK.get(sourceId);
                    if (sourceItem.equals(Blocks.AIR)) {
                        Roundabout.LOGGER.warn("Invalid block sniff override input: {}", sourceId);
                        continue;
                    }
                    ResourceLocation targetId = new ResourceLocation(split[2], split[3]);
                    Block targetBlock = BuiltInRegistries.BLOCK.get(targetId);
                    if (targetBlock.asItem().equals(Items.AIR) || targetBlock.equals(Blocks.AIR)
                            || targetBlock.defaultDestroyTime() < 0) {
                        Roundabout.LOGGER.warn("Invalid block sniff override output: {}", targetId);
                        continue;
                    }
                    MainUtil.KING_NOTHING_BLOCK_SNIFF_OVERRIDES.put(sourceItem, targetBlock);
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse block sniff override entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().kingNothingEntitySniffOverridesV3 != null) {
            MainUtil.KING_NOTHING_ENTITY_SNIFF_OVERRIDES.clear();
            for (String entry : getAdvancedConfig().kingNothingEntitySniffOverridesV3) {
                try {
                    String[] split = entry.split(":");

                    if (split.length != 4) {
                        Roundabout.LOGGER.warn("Invalid entity sniff override entry: {}", entry);
                        continue;
                    }

                    ResourceLocation sourceId = new ResourceLocation(split[0], split[1]);
                    EntityType<?> sourceType = BuiltInRegistries.ENTITY_TYPE.get(sourceId);
                    if ((sourceType.equals(EntityType.PIG) && !sourceId.equals(
                            new ResourceLocation("minecraft", "pig"))) || sourceType.equals(EntityType.PLAYER)) {
                        Roundabout.LOGGER.warn("Invalid entity sniff override input: {}", sourceId);
                        continue;
                    }
                    ResourceLocation targetId = new ResourceLocation(split[2], split[3]);
                    EntityType<?> targetType = BuiltInRegistries.ENTITY_TYPE.get(targetId);
                    if ((targetType.equals(EntityType.PIG) && !targetId.equals(
                            new ResourceLocation("minecraft", "pig"))) || sourceType.equals(EntityType.PLAYER)) {
                        Roundabout.LOGGER.warn("Invalid entity sniff override input: {}", targetId);
                        continue;
                    }
                    MainUtil.KING_NOTHING_ENTITY_SNIFF_OVERRIDES.put(sourceType, targetType);
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse block sniff override entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().silverChariotRapierSlashBreakableBlocksV2 != null) {
            MainUtil.SILVER_CHARIOT_RAPIER_SLASH_BREAKABLE_BLOCKS.clear();
            for (String entry : getAdvancedConfig().silverChariotRapierSlashBreakableBlocksV2) {
                try {
                    String[] split = entry.split(":");
                    if (split.length != 2) {
                        Roundabout.LOGGER.warn("Invalid rapier slash breakable block entry: {}", entry);
                        continue;
                    }
                    ResourceLocation sourceId = new ResourceLocation(split[0], split[1]);
                    Block sourceBlock = BuiltInRegistries.BLOCK.get(sourceId);

                    if (
                            sourceBlock.equals(Blocks.AIR)
                    ) {
                        Roundabout.LOGGER.warn("Invalid rapier slash breakable block entry: {}", entry);
                        continue;
                    }

                    MainUtil.SILVER_CHARIOT_RAPIER_SLASH_BREAKABLE_BLOCKS.add(sourceBlock);
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse rapier slash breakable block entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().silverChariotBlocksToSlabsV2 != null)
        {
            MainUtil.SILVER_CHARIOT_BLOCK_TO_SLAB.clear();
            for (String entry : getAdvancedConfig().silverChariotBlocksToSlabsV2)
            {
                try
                {
                    String[] split = entry.split(":");
                    if (split.length != 4)
                    {
                        Roundabout.LOGGER.warn("Invalid whole block to slab block entry: {}", entry);
                        continue;
                    }
                    ResourceLocation sourceId = new ResourceLocation(split[0], split[1]);
                    ResourceLocation targetId = new ResourceLocation(split[2], split[3]);
                    Block sourceBlock = BuiltInRegistries.BLOCK.get(sourceId);
                    Block targetBlock = BuiltInRegistries.BLOCK.get(targetId);

                    if (
                            sourceBlock.equals(targetBlock)
                            || sourceBlock.equals(Blocks.AIR)
                            || targetBlock.equals(Blocks.AIR)
                    ) {
                        Roundabout.LOGGER.warn("Invalid whole block to slab block entry: {}", entry);
                        continue;
                    }

                    MainUtil.SILVER_CHARIOT_BLOCK_TO_SLAB.put(sourceBlock, targetBlock);
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse whole block to slab block entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().silverChariotStatueMaterialBlocks != null) {
            MainUtil.SILVER_CHARIOT_STATUE_MATERIAL_BLOCKS.clear();
            for (String entry : getAdvancedConfig().silverChariotStatueMaterialBlocks) {
                try
                {
                    String[] split = entry.split(":");
                    if (split.length != 2)
                    {
                        Roundabout.LOGGER.warn("Invalid statue material block: {}", entry);
                        continue;
                    }
                    ResourceLocation sourceId = new ResourceLocation(split[0], split[1]);
                    Block sourceBlock = BuiltInRegistries.BLOCK.get(sourceId);

                    if (
                                    sourceBlock.equals(Blocks.AIR)
                    ) {
                        Roundabout.LOGGER.warn("Invalid statue material block entry: {}", entry);
                        continue;
                    }

                    MainUtil.SILVER_CHARIOT_STATUE_MATERIAL_BLOCKS.add(sourceBlock);
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse statue material block '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().purpleHazeDecayBlocksAndRatesV5 != null) {
            MainUtil.PURPLE_HAZE_DECAY_BLOCKS.clear();
            for (String entry : getAdvancedConfig().purpleHazeDecayBlocksAndRatesV5) {
                try {
                    String[] split = entry.split(":");
                    if (split.length != 5) {
                        Roundabout.LOGGER.warn("Invalid Purple Haze block decay entry: {}", entry);
                        continue;
                    }
                    ResourceLocation sourceId = new ResourceLocation(split[0],split[1]);
                    ResourceLocation targetId = new ResourceLocation(split[2],split[3]);
                    Float decayRate = Float.parseFloat(split[4]);
                    Block sourceBlock = BuiltInRegistries.BLOCK.get(sourceId);
                    if (sourceBlock == Blocks.AIR && !sourceId.toString().equals("minecraft:air")) {
                        Roundabout.LOGGER.warn("Invalid Purple Haze block decay entry: source block '{}' does not exist", sourceId);
                        continue;
                    }
                    Block targetBlock = BuiltInRegistries.BLOCK.get(targetId);
                    if (targetBlock == Blocks.AIR && !targetId.toString().equals("minecraft:air")) {
                        Roundabout.LOGGER.warn("Invalid Purple Haze block decay entry: target block '{}' does not exist", targetId);
                        continue;
                    }
                    MainUtil.PURPLE_HAZE_DECAY_BLOCKS.put(sourceBlock, targetBlock);
                    MainUtil.PURPLE_HAZE_DECAY_RATE.put(sourceBlock, decayRate);
                }
                catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse Purple Haze block decay entry '{}'", entry, e);
                }
            }
        }

        if (getAdvancedConfig().goldExperienceDropsAndRatesv3 != null) {
            MainUtil.GOLD_EXPERIENCE_DNA_DROPS.clear();
            MainUtil.GOLD_EXPERIENCE_TRANSFORM_RATE.clear();
            MainUtil.GOLD_EXPERIENCE_IS_BABY.clear();
            for (String entry : getAdvancedConfig().goldExperienceDropsAndRatesv3) {
                try {
                    String[] split = entry.split(":");
                    if (split.length != 6) {
                        Roundabout.LOGGER.warn("Invalid Gold Experience DNA entry: {}", entry);
                        continue;
                    }
                    ResourceLocation sourceId = new ResourceLocation(split[0],split[1]);
                    ResourceLocation targetId = new ResourceLocation(split[2],split[3]);
                    Float transformRate = Float.parseFloat(split[4]);
                    boolean isBaby = split[5].equalsIgnoreCase("baby");
                    Item sourceItem = BuiltInRegistries.ITEM.get(sourceId);
                    EntityType targetMob = BuiltInRegistries.ENTITY_TYPE.get(targetId);
                    MainUtil.GOLD_EXPERIENCE_DNA_DROPS.put(sourceItem, targetMob);
                    MainUtil.GOLD_EXPERIENCE_TRANSFORM_RATE.put(sourceItem, transformRate);
                    MainUtil.GOLD_EXPERIENCE_IS_BABY.put(sourceItem, isBaby);
                }
                catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse Gold Experience DNA entry '{}'", entry, e);
                }
            }
        }
        if (getAdvancedConfig().goldExperienceDisguiseItemsv1 != null) {
            MainUtil.GOLD_EXPERIENCE_DISGUISE_ITEMS.clear();
            for (String entry : getAdvancedConfig().goldExperienceDisguiseItemsv1) {
                try {
                    ResourceLocation itemId = ResourceLocation.tryParse(entry);
                    if (itemId == null || !BuiltInRegistries.ITEM.containsKey(itemId)) {
                        Roundabout.LOGGER.warn("Invalid Gold Experience disguise item entry: {}", entry);
                        continue;
                    }
                    Item item = BuiltInRegistries.ITEM.get(itemId);
                    MainUtil.GOLD_EXPERIENCE_DISGUISE_ITEMS.add(item);
                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse Gold Experience disguise item entry '{}'", entry, e);
                }
            }
        }
        if (getAdvancedConfig().spinEffectSwapv1 != null) {
            MainUtil.SPIN_EFFECT_SWAP.clear();
            for (String entry : getAdvancedConfig().spinEffectSwapv1) {
                try {
                    String[] split = entry.split(":");
                    if (split.length != 4) {
                        Roundabout.LOGGER.warn("Invalid Spin Effect Swap entry: {}", entry);
                        continue;
                    }
                    ResourceLocation effect1id = new ResourceLocation(split[0],split[1]);
                    ResourceLocation effect2id = new ResourceLocation(split[2],split[3]);
                    MobEffect effect1 = BuiltInRegistries.MOB_EFFECT.get(effect1id);
                    MobEffect effect2 = BuiltInRegistries.MOB_EFFECT.get(effect2id);
                    MainUtil.SPIN_EFFECT_SWAP.put(effect1, effect2);
                    MainUtil.SPIN_EFFECT_SWAP.put(effect2, effect1);
                }
                catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse Spin Effect Swap entry '{}'", entry, e);
                }
            }
        }
        if (getAdvancedConfig().spinGoldenRatiov1 != null) {
            MainUtil.SPIN_EFFECT_SWAP.clear();
            for (String entry : getAdvancedConfig().spinGoldenRatiov1) {
                try {
                    ResourceLocation entityId = ResourceLocation.tryParse(entry);
                    if (entityId == null || !BuiltInRegistries.ENTITY_TYPE.containsKey(entityId)) {
                        Roundabout.LOGGER.warn("Invalid Golden Ratio entry: {}", entry);
                        continue;
                    }
                    EntityType<?> entity = BuiltInRegistries.ENTITY_TYPE.get(entityId);
                    MainUtil.SPIN_GOLDEN_RATIO.add(entity);
                }
                catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse Golden Ratio entry '{}'", entry, e);
                }
            }
        }
    }
    public static void loadThrownItemDestructionBlacklist()
    {
      if(getAdvancedConfig().unbreakableThrownItems != null){
          MainUtil.unbreakableThrownItems.clear();
          MainUtil.unbreakableThrownItems.addAll(getAdvancedConfig().unbreakableThrownItems);
      }
    }
    public static void loadBlacklists()
    {
        if (getAdvancedConfig().walkingHeartWalkOnBlockBlacklist2 != null)
        {
            MainUtil.walkableBlocks.clear();
            MainUtil.walkableBlocks.addAll(getAdvancedConfig().walkingHeartWalkOnBlockBlacklist2);
        }

        if (getAdvancedConfig().standBlockGrabBlacklist != null)
        {
            MainUtil.standBlockGrabBlacklist.clear();
            MainUtil.standBlockGrabBlacklist.addAll(getAdvancedConfig().standBlockGrabBlacklist);
        }
        if (getAdvancedConfig().standDisassemblyBlacklistv3 != null)
        {
            MainUtil.standDisassemblyBlacklist.clear();
            MainUtil.standDisassemblyBlacklist.addAll(getAdvancedConfig().standDisassemblyBlacklistv3);
        }
        if (getAdvancedConfig().lootPoolForD4CChests != null)
        {
            MainUtil.lootPoolForD4CChests.clear();
            MainUtil.lootPoolForD4CChests.addAll(getAdvancedConfig().lootPoolForD4CChests);
        }
        if (getAdvancedConfig().standDestructionBlacklistv2 != null)
        {
            MainUtil.standDestructionBlacklist.clear();
            MainUtil.standDestructionBlacklist.addAll(getAdvancedConfig().standDestructionBlacklistv2);
        }
        if (getAdvancedConfig().standBlockExplosionBlacklist != null)
        {
            MainUtil.standBlockExplosionBlacklist.clear();
            MainUtil.standBlockExplosionBlacklist.addAll(getAdvancedConfig().standBlockExplosionBlacklist);
        }
        if (getAdvancedConfig().sheerHeartAttackCustomBlockHeatV6 != null)
        {
            for (String entry : getAdvancedConfig().sheerHeartAttackCustomBlockHeatV6) {
                try {
                    String[] split = entry.split(":");

                    if (split.length != 3) {
                        Roundabout.LOGGER.warn("Invalid custom sheer heart attack block heat entry: {}", entry);
                        continue;
                    }

                    String tag = split[0] + ":" + split[1];
                    int value = Integer.parseInt(split[2]);

                    MainUtil.SHA_CUSTOM_BLOCK_HEAT.put(tag, value);

                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse sheer heart attack custom block heat entry '{}'", entry, e);
                }
            }
        }
        if (getAdvancedConfig().sheerHeartAttackCustomEntityHeatV3 != null)
        {
            for (String entry : getAdvancedConfig().sheerHeartAttackCustomEntityHeatV3) {
                try {
                    String[] split = entry.split(":");

                    if (split.length != 3) {
                        Roundabout.LOGGER.warn("Invalid custom sheer heart attack entity heat entry: {}", entry);
                        continue;
                    }

                    String tag = split[0] + ":" + split[1];
                    int value = Integer.parseInt(split[2]);

                    MainUtil.SHA_CUSTOM_ENTITY_HEAT.put(tag, value);

                } catch (Exception e) {
                    Roundabout.LOGGER.error("Failed to parse sheer heart attack custom entity heat entry '{}'", entry, e);
                }
            }
        }
        if (getAdvancedConfig().occultChargeEffectsToBanishv3 != null)
        {
            MainUtil.occultChargeEffectsToBanish.clear();
            MainUtil.occultChargeEffectsToBanish.addAll(getAdvancedConfig().occultChargeEffectsToBanishv3);
        }
        if (getAdvancedConfig().naturalStandUserMobBlacklist != null)
        {
            MainUtil.naturalStandUserMobBlacklist.clear();
            MainUtil.naturalStandUserMobBlacklist.addAll(getAdvancedConfig().naturalStandUserMobBlacklist);
        }
        if (getAdvancedConfig().discEntityBlacklist != null)
        {
            MainUtil.discEntityBlacklist.clear();
            MainUtil.discEntityBlacklist.addAll(getAdvancedConfig().discEntityBlacklist);
        }
        if (getAdvancedConfig().hypnotismMobBlackList != null)
        {
            MainUtil.hypnotismMobBlackList.clear();
            MainUtil.hypnotismMobBlackList.addAll(getAdvancedConfig().hypnotismMobBlackList);
        }
        if (getAdvancedConfig().blackOrWhiteListParallelMobs != null)
        {
            MainUtil.blackOrWhiteListParallelMobs.clear();
            MainUtil.blackOrWhiteListParallelMobs.addAll(getAdvancedConfig().blackOrWhiteListParallelMobs);
        }
        if (getAdvancedConfig().fleshBudMobBlacklist != null)
        {
            MainUtil.fleshBudMobBlacklist.clear();
            MainUtil.fleshBudMobBlacklist.addAll(getAdvancedConfig().fleshBudMobBlacklist);
        }
        if (getAdvancedConfig().addedMobsWithRedBlood != null)
        {
            MainUtil.addedMobsWithRedBlood.clear();
            MainUtil.addedMobsWithRedBlood.addAll(getAdvancedConfig().addedMobsWithRedBlood);
        }
        if (getAdvancedConfig().addedMobsWithBlueBlood != null)
        {
            MainUtil.addedMobsWithBlueBlood.clear();
            MainUtil.addedMobsWithBlueBlood.addAll(getAdvancedConfig().addedMobsWithBlueBlood);
        }
        if (getAdvancedConfig().addedMobsWithEnderBlood != null)
        {
            MainUtil.addedMobsWithEnderBlood.clear();
            MainUtil.addedMobsWithEnderBlood.addAll(getAdvancedConfig().addedMobsWithEnderBlood);
        }
        if (getAdvancedConfig().removeBloodFromThese != null)
        {
            MainUtil.removeBloodFromThese.clear();
            MainUtil.removeBloodFromThese.addAll(getAdvancedConfig().removeBloodFromThese);
        }
        if (getAdvancedConfig().removeFreezableMobsv2 != null)
        {
            MainUtil.unfreezableMobs.clear();
            MainUtil.unfreezableMobs.addAll(getAdvancedConfig().removeFreezableMobsv2);
        }
        if (getAdvancedConfig().powerfulMobs != null)
        {
            MainUtil.powerfulMobs.clear();
            MainUtil.powerfulMobs.addAll(getAdvancedConfig().powerfulMobs);
        }
        if (getAdvancedConfig().vampireSunDamageWorlds != null)
        {
            MainUtil.vampireSunDamageWorlds.clear();
            MainUtil.vampireSunDamageWorlds.addAll(getAdvancedConfig().vampireSunDamageWorlds);
        }
        if (getAdvancedConfig().foodThatGivesBloodListV7 != null)
        {
            MainUtil.foodMap = MainUtil.parseFoodList(getAdvancedConfig().foodThatGivesBloodListV7);
        }
        if (getAdvancedConfig().foodThatHasEffectsForVampiresV1 != null)
        {
            MainUtil.foodThatHasEffectsForVampires.clear();
            MainUtil.foodThatHasEffectsForVampires.addAll(getAdvancedConfig().foodThatHasEffectsForVampiresV1);
        }
    }

    public static void loadStandArrowPool()
    {
        if (getAdvancedConfig().standArrowPoolv11 != null)
        {
            ModItems.STAND_ARROW_POOL.clear();

            for (String disc : getAdvancedConfig().standArrowPoolv11)
            {
                String[] split = disc.split(":");

                if (split.length != 2)
                    continue;

                ResourceLocation identifier = new ResourceLocation(split[0], split[1]);

                Item i = BuiltInRegistries.ITEM.get(identifier);

                if (i.getClass() != StandDiscItem.class)
                    continue;

                if (i instanceof StandDiscItem SDI){
                    if (SDI.standPowers.isStandEnabled()){
                        ModItems.STAND_ARROW_POOL.add(SDI);
                    }
                }
            }
        }
        if (getAdvancedConfig().naturalStandUserMobPoolv15 != null)
        {
            ModItems.STAND_ARROW_POOL_FOR_MOBS.clear();

            for (String disc : getAdvancedConfig().naturalStandUserMobPoolv15)
            {
                String[] split = disc.split(":");

                if (split.length != 2)
                    continue;

                ResourceLocation identifier = new ResourceLocation(split[0], split[1]);

                Item i = BuiltInRegistries.ITEM.get(identifier);

                if (i.getClass() != StandDiscItem.class)
                    continue;

                if (i instanceof StandDiscItem SDI){
                    if (SDI.standPowers.isStandEnabled()){
                        ModItems.STAND_ARROW_POOL_FOR_MOBS.add(SDI);
                    }
                }
            }
        }
        if (getAdvancedConfig().humanoidOnlyStandUserMobPoolv4 != null)
        {
            ModItems.STAND_ARROW_POOL_FOR_HUMANOID_MOBS.clear();

            if (ModItems.STAND_ARROW_POOL_FOR_MOBS != null && !ModItems.STAND_ARROW_POOL_FOR_MOBS.isEmpty()){
                ModItems.STAND_ARROW_POOL_FOR_HUMANOID_MOBS.addAll(ModItems.STAND_ARROW_POOL_FOR_MOBS);
            }

            for (String disc : getAdvancedConfig().humanoidOnlyStandUserMobPoolv4)
            {
                String[] split = disc.split(":");

                if (split.length != 2)
                    continue;

                ResourceLocation identifier = new ResourceLocation(split[0], split[1]);

                Item i = BuiltInRegistries.ITEM.get(identifier);

                if (i.getClass() != StandDiscItem.class)
                    continue;


                if (i instanceof StandDiscItem SDI){
                    if (SDI.standPowers.isStandEnabled()){
                        ModItems.STAND_ARROW_POOL_FOR_HUMANOID_MOBS.add(SDI);
                    }
                }
            }
        }

        if (getAdvancedConfig().standArrowSecondaryPoolv12 != null)
        {
            ModItems.STAND_ARROW_SECONDARY_STAND_POOL.clear();

            for (String disc : getAdvancedConfig().standArrowSecondaryPoolv12)
            {
                String[] split = disc.split(":");

                if (split.length != 2)
                    continue;

                ResourceLocation identifier = new ResourceLocation(split[0], split[1]);

                Item i = BuiltInRegistries.ITEM.get(identifier);

                if (i.getClass() != StandDiscItem.class)
                    continue;

                if (i instanceof StandDiscItem SDI){
                    if (SDI.standPowers.isStandEnabled()){
                        ModItems.STAND_ARROW_SECONDARY_STAND_POOL.add(SDI);
                    }
                }
            }
        }
    }

    public static void loadFoodClear(){
        if (getAdvancedConfig().pearlJamFoodEffectv2 != null){
            MainUtil.foodCuresThat.clear();
            MainUtil.foodAddsThat.clear();
            MainUtil.specialFoodRemoves.clear();
            MainUtil.pearlJamFallback = null;
            for (String entry : getAdvancedConfig().pearlJamFoodEffectv2){
                try {
                    String[] split = entry.split(":");
                    if (split[0].equals("fallback")){
                        ResourceLocation effectId = new ResourceLocation(split[1], split[2]);
                        MainUtil.pearlJamFallback = BuiltInRegistries.MOB_EFFECT.get(effectId);
                    } else {
                        ResourceLocation foodId = new ResourceLocation(split[0], split[1]);
                        ResourceLocation effectId;
                        Item foodItem = BuiltInRegistries.ITEM.get(foodId);
                        List<MobEffect> cureEffects = new java.util.ArrayList<>(List.of());
                        List<MobEffect> addEffects = new java.util.ArrayList<>(List.of());
                        List<String> conditions = new java.util.ArrayList<>(List.of());
                        for (int i = 2; i < split.length; ) {
                            if (split[i].startsWith("%")) {
                                conditions.add(split[i].substring(1));
                                i++;
                            } else if (split[i + 1].startsWith("!")) {
                                effectId = new ResourceLocation(split[i], split[i + 1].substring(1));
                                addEffects.add(BuiltInRegistries.MOB_EFFECT.get(effectId));
                                i += 2;
                            } else {
                                effectId = new ResourceLocation(split[i], split[i + 1]);
                                cureEffects.add(BuiltInRegistries.MOB_EFFECT.get(effectId));
                                i += 2;
                            }
                        }
                        if (!cureEffects.isEmpty()) {MainUtil.foodCuresThat.put(foodItem, cureEffects);}
                        if (!addEffects.isEmpty()) {MainUtil.foodAddsThat.put(foodItem, addEffects);}
                        if (!conditions.isEmpty()) {MainUtil.specialFoodRemoves.put(foodItem, conditions);}
                    }
                }catch (Exception e){
                    Roundabout.LOGGER.error("Failed to parse pearl jam food effect entry '{}'", entry, e);
                };
            }
        }
    }

    public static void foodParticleParser(){
        if(getAdvancedConfig().pearlJamFoodParticles != null){
            MainUtil.foodParticles.clear();
            for (String entry : getAdvancedConfig().pearlJamFoodParticles){
                try {
                    String[] split = entry.split(":");
                    if (split[0].equals("fallback")){
                        ResourceLocation particleId = new ResourceLocation(split[1], split[2]);
                        ParticleOptions particleOptions = (SimpleParticleType) BuiltInRegistries.PARTICLE_TYPE.get(particleId);
                        MainUtil.foodParticleFallback = Pair.of(particleOptions, split[3]);
                    } else {
                        ResourceLocation foodId = new ResourceLocation(split[0], split[1]);
                        ResourceLocation particleId = new ResourceLocation(split[2], split[3]);
                        Item foodItem = BuiltInRegistries.ITEM.get(foodId);
                        ParticleOptions particleOptions = (SimpleParticleType) BuiltInRegistries.PARTICLE_TYPE.get(particleId);
                        Pair<ParticleOptions, String> pair = Pair.of(particleOptions, split[4]);
                        MainUtil.foodParticles.put(foodItem, pair);
                    }

                } catch (Exception e){
                    Roundabout.LOGGER.error("Failed to parse pearl jam food particle entry '{}'", entry, e);
                }
            }
        }
    }

    public static void saveServerConfig() {
        save(Config.getServerInstance(), serverConfigPath);
    }
    private static void loadClientConfig() {
        ClientConfig config = loadClient();
        validateFields(config);
        ClientConfig.updateLocal(config);
        saveClientConfig();
        Roundabout.LOGGER.info("Loaded local config");
    }
    private static void loadLocalConfig() {
        Config config = loadLocal();
        validateFields(config);
        Config.updateLocal(config);
        saveLocalConfig();
        Roundabout.LOGGER.info("Loaded local config");
    }

    private static void loadServerConfig() {
        Config config = loadServer();
        validateFields(config);
        Config.updateServer(config);
        Roundabout.LOGGER.info("Loaded server config");
    }
    private static void loadAdvancedConfig() {
        AdvancedConfig config = loadAdvanced();
        validateFields(config);
        AdvancedConfig.updateLocal(config);
        AdvancedConfig.updateServer(config.clone());
        saveAdvacedConfig();
        Roundabout.LOGGER.info("Loaded advanced config");
    }
    private static boolean advancedConfigDirty = false;

    public static void markAdvancedConfigAsDirty(){
        advancedConfigDirty = true;
    }

    public static void reloadAdvancedConfigCheck() {
        if (advancedConfigDirty) {
            loadAdvancedConfig();
            advancedConfigDirty = false;
        }
    }

    public static void validateFields(Object instance) {
        validateFloatFields(instance);
        validateIntFields(instance);
        validateBooleanFields(instance);
        validateStringFields(instance);
        validateNestedFields(instance);

    }

    private static void validateFloatFields(Object instance) {
        Reflection.forEachFieldByAnnotation(instance, FloatOption.class, (field, annotation) -> {
            ConfigOptionReference reference = ConfigOptionReference.of(instance, field);
            setIfNull(reference, annotation.value());
            if (reference.floatValue() < annotation.min()) reference.floatValue(annotation.min());
            if (reference.floatValue() > annotation.max()) reference.floatValue(annotation.max());
        });
    }

    private static void validateIntFields(Object instance) {
        Reflection.forEachFieldByAnnotation(instance, IntOption.class, (field, annotation) -> {
            ConfigOptionReference reference = ConfigOptionReference.of(instance, field);
            setIfNull(reference, annotation.value());
            if (reference.intValue() < annotation.min()) reference.intValue(annotation.min());
            if (reference.intValue() > annotation.max()) reference.intValue(annotation.max());
        });
    }

    private static void validateBooleanFields(Object instance) {
        Reflection.forEachFieldByAnnotation(instance, BooleanOption.class, (field, annotation) -> {
            ConfigOptionReference reference = ConfigOptionReference.of(instance, field);
            setIfNull(reference, annotation.value());
        });
    }

    private static void validateStringFields(Object instance) {
        Reflection.forEachFieldByAnnotation(instance, StringOption.class, (field, annotation) -> {
            ConfigOptionReference reference = ConfigOptionReference.of(instance, field);
            setIfNull(reference, annotation.value());});
    }

    private static void validateNestedFields(Object instance) {
        Reflection.forEachFieldByAnnotation(instance, NestedOption.class, (field, annotation) -> {
            Object nestedOption = Reflection.accessField(field, instance, Object.class);
            if (nestedOption == null) {
                nestedOption = Reflection.newInstance(field.getType());
                Reflection.setField(field, instance, nestedOption);
            }
            validateFields(nestedOption);
        });
    }

    private static void setIfNull(ConfigOptionReference reference, Object value) {
        if (reference.isValueNull()) {
            reference.setConfigValue(value);
        }
    }

    public static String serializeConfig() {
        return NETWORK_GSON.toJson(Config.getLocalInstance());
    }

    public static String serializeAdvancedConfig() {
        return NETWORK_GSON.toJson(AdvancedConfig.getLocalInstance());
    }

    public static String getCommonPath(Field field) {
        if (field.getDeclaringClass() == Config.class) {
            return field.getName();
        }
        for (Field group : Config.class.getFields()) {
            if (group.getType() == field.getDeclaringClass()) {
                return group.getName() + "." + field.getName();
            }
        }
        return null;
    }

    public static boolean applyCommonValue(String path, String value) {
        try {
            String[] split = path.split("\\.");
            if (split.length < 1 || split.length > 2) return false;

            Object target = Config.getLocalInstance();
            if (split.length == 2) {
                target = Config.class.getField(split[0]).get(target);
            }
            if (target == null) return false;

            Field field = target.getClass().getField(split[split.length - 1]);
            Class<?> type = field.getType();
            if (type != boolean.class && type != Boolean.class && type != int.class && type != Integer.class
                    && type != float.class && type != Float.class && type != String.class) {
                return false;
            }

            Object parsed = GSON.fromJson(value, type);
            if (parsed == null) return false;

            field.set(target, parsed);
            return true;
        } catch (Exception e) {
            Roundabout.LOGGER.error("Failed to apply config value '{}'", path, e);
            return false;
        }
    }

    public static void deserializeConfig(String serialized, String advancedSerialized) {
        Config.updateServer(NETWORK_GSON.fromJson(serialized, Config.class));
        if (advancedSerialized != null && !advancedSerialized.isEmpty()) {
            AdvancedConfig.updateServer(NETWORK_GSON.fromJson(advancedSerialized, AdvancedConfig.class));
            loadBlacklists();
            loadBlacklists2();
            loadThrownItemDestructionBlacklist();
            loadStandArrowPool();
            loadFoodClear();
            foodParticleParser();
        }
    }

    private static ClientConfig DEFAULT_CLIENT_CONFIG;
    private static Config DEFAULT_LOCAL_CONFIG;
    private static Config DEFAULT_SERVER_CONFIG;
    private static AdvancedConfig DEFAULT_ADVANCED_CONFIG;

    private static ClientConfig loadClient() {
        ClientConfig loaded = loadClient(new ClientConfig(), clientConfigPath);
        validateFields(loaded);
        ClientConfig.updateLocal(loaded);

        DEFAULT_CLIENT_CONFIG = loaded.clone();

        saveClientConfig();
        return loaded;
    }

    private static AdvancedConfig loadAdvanced() {
        AdvancedConfig loaded = loadAdvanced(new AdvancedConfig(), advancedConfigPath);
        validateFields(loaded);
        AdvancedConfig.updateLocal(loaded);
        AdvancedConfig.updateServer(loaded.clone());

        DEFAULT_ADVANCED_CONFIG = loaded.clone();

        saveAdvacedConfig();
        return loaded;
    }
    private static Config loadLocal() {
        Config loaded = load(new Config(), localConfigPath);
        validateFields(loaded);
        Config.updateLocal(loaded);
        saveLocalConfig();
        return loaded;
    }

    private static Config loadServer() {
        Config loaded = load(new Config(), serverConfigPath);
        validateFields(loaded);
        Config.updateServer(loaded);

        DEFAULT_SERVER_CONFIG = loaded.clone();

        return loaded;
    }

    private static Config load(Config defaultConfig, Path path) {
        try {
            if (!Files.exists(path)) {
                Files.createDirectories(path.getParent());
                Files.createFile(path);
                return defaultConfig;
            }
            try {
                String fileContent = String.join(System.lineSeparator(), Files.readAllLines(path));
                JsonValue hjson = JsonValue.readHjson(fileContent);

                return GSON.fromJson(hjson.toString(), Config.class);
            } catch (Exception e) {
                Roundabout.LOGGER.error("Failed to parse defaultConfig file, using default config");
            }
        } catch (IOException e) {
            Roundabout.LOGGER.error("Failed to load config", e);
        }
        return defaultConfig;
    }

    private static AdvancedConfig loadAdvanced(AdvancedConfig defaultConfig, Path path) {
        try {
            if (!Files.exists(path)) {
                Files.createDirectories(path.getParent());
                Files.createFile(path);
                return defaultConfig;
            }
            try {
                String fileContent = String.join(System.lineSeparator(), Files.readAllLines(path));
                JsonValue hjson = JsonValue.readHjson(fileContent);

                return GSON.fromJson(hjson.toString(), AdvancedConfig.class);
            } catch (Exception e) {
                Roundabout.LOGGER.error("Failed to parse defaultConfig file, using default config");
            }
        } catch (IOException e) {
            Roundabout.LOGGER.error("Failed to load config", e);
        }
        return defaultConfig;
    }

    private static ClientConfig loadClient(ClientConfig defaultConfig, Path path) {
        try {
            if (!Files.exists(path)) {
                Files.createDirectories(path.getParent());
                Files.createFile(path);
                return defaultConfig;
            }
            try {
                String fileContent = String.join(System.lineSeparator(), Files.readAllLines(path));
                JsonValue hjson = JsonValue.readHjson(fileContent);

                return GSON.fromJson(hjson.toString(), ClientConfig.class);
            } catch (Exception e) {
                Roundabout.LOGGER.error("Failed to parse client config file, using default config");
            }
        } catch (IOException e) {
            Roundabout.LOGGER.error("Failed to load config", e);
        }
        return defaultConfig;
    }

    public static boolean loaded() {
        return loaded;
    }

    public static void saveClientConfig() {
        validateFields(ClientConfig.getLocalInstance());
        saveClient(ClientConfig.getLocalInstance(), clientConfigPath);
    }
    public static void saveAdvacedConfig() {
        saveAdvanced(AdvancedConfig.getLocalInstance(), advancedConfigPath);
    }
    public static void saveLocalConfig() {
        validateFields(Config.getLocalInstance());
        save(Config.getLocalInstance(), localConfigPath);
    }

    private static void save(Config config, Path path) {
        try {
            Files.write(path, GSON.toJson(config).getBytes());
            //String parsed = String.join(System.lineSeparator(), ConfigParser.parse(config));
            //Files.write(path, parsed.getBytes());
        } catch (IOException e) {
            Roundabout.LOGGER.error("Failed to save config", e);
        }
    }
    private static void saveClient(ClientConfig config, Path path) {
        try {
            Files.write(path, GSON.toJson(config).getBytes());
        } catch (IOException e) {
            Roundabout.LOGGER.error("Failed to save config", e);
        }
    }
    private static void saveAdvanced(AdvancedConfig config, Path path) {
        try {
            Files.write(path, GSON.toJson(config).getBytes());
        } catch (IOException e) {
            Roundabout.LOGGER.error("Failed to save config", e);
        }
    }

    public static void resetLocal()
    {
        Config.updateLocal(Config.getDefaultInstance().clone());
    }

    public static void resetClient()
    {
        ClientConfig config = ClientConfig.getDefaultInstance().clone();
        config.anubisMemories = ClientConfig.getLocalInstance().anubisMemories;
        ClientConfig.updateLocal(config);
    }

    public static void resetServer()
    {
    }
}
