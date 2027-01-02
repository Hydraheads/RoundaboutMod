package net.hydra.jojomod.util;

import net.hydra.jojomod.networking.cmoon.Network;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.primitives.Floats;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.datafixers.util.Pair;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.block.*;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.gui.FogInventoryMenu;
import net.hydra.jojomod.client.gui.PowerInventoryMenu;
import net.hydra.jojomod.entity.*;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.corpses.FallenPhantom;
import net.hydra.jojomod.entity.gold_experience.GELifeform;
import net.hydra.jojomod.entity.mobs.Butterfly;
import net.hydra.jojomod.entity.mobs.StrayCatEntity;
import net.hydra.jojomod.entity.npcs.Aesthetician;
import net.hydra.jojomod.entity.npcs.ZombieAesthetician;
import net.hydra.jojomod.entity.paintings.RoundaboutPainting;
import net.hydra.jojomod.entity.pathfinding.AnubisPossessorEntity;
import net.hydra.jojomod.entity.pathfinding.GroundPathfindingStandAttackEntity;
import net.hydra.jojomod.entity.pathfinding.TuskHoleEntity;
import net.hydra.jojomod.entity.projectile.GasolineCanEntity;
import net.hydra.jojomod.entity.projectile.SoftAndWetBubbleEntity;
import net.hydra.jojomod.entity.projectile.SoftAndWetPlunderBubbleEntity;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.entity.substand.EncasementBubbleEntity;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.event.*;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.fates.FatePowers;
import net.hydra.jojomod.fates.powers.VampiricFate;
import net.hydra.jojomod.powers.GeneralPowers;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.networking.ModPacketHandler;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.presets.BlockGrabPreset;
import net.hydra.jojomod.stand.powers.presets.NewPunchingStand;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;
import net.minecraft.world.entity.animal.horse.ZombieHorse;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.npc.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.zetalasis.networking.message.api.ModMessageEvents;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Predicate;

public class MainUtil {

    public static boolean isClient = false;
    public static boolean summonPunch = false;

    public static boolean summonPunchIsEnabled(){
        return ClientNetworking.getAppropriateConfig().miscellaneousSettings.summonPunch;
    }

    public static boolean isClient() {
        return isClient;
    }

    public static void setClient() {
        isClient = true;
    }

    public static void playPop(Entity entity) {
        if (entity instanceof LivingEntity LE && !LE.level().isClientSide()) {
            StandUser SE = ((StandUser) LE);
            if (SE.roundabout$isBubbleEncased()) {
                SE.roundabout$setBubbleEncased((byte) 0);
                LE.level().playSound(null, LE.blockPosition(), ModSounds.BUBBLE_POP_EVENT,
                        SoundSource.PLAYERS, 2F, (float) (0.98 + (Math.random() * 0.04)));
                ((ServerLevel) LE.level()).sendParticles(ModParticles.BUBBLE_POP,
                        LE.getX(), LE.getY() + LE.getBbHeight() * 0.5, LE.getZ(),
                        5, 0.25, 0.25, 0.25, 0.025);
            }
        }
    }

    public static void blockBreakParticles(Level level, Block block, Vec3 pos, int blockmt) {
        if (!level.isClientSide()) {
            ((ServerLevel) level).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK,
                    block.defaultBlockState()),
                    pos.x, pos.y, pos.z,
                    blockmt, 0.2, 0.2, 0.2, 0.3);
        }
    }

    public static boolean isGravityNormal(Entity entity) {
        if (entity != null) {
            Direction gd = ((IGravityEntity) entity).roundabout$getGravityDirection();
            if (gd != Direction.DOWN) {
                return false;
            }
        }

        return true;
    }

    public static final Map<DyeColor, ItemLike> SHEEP_DYE;
    static {
        SHEEP_DYE = Util.make(Maps.newEnumMap(DyeColor.class), ($$0) -> {
            $$0.put(DyeColor.WHITE, Blocks.WHITE_WOOL);
            $$0.put(DyeColor.ORANGE, Blocks.ORANGE_WOOL);
            $$0.put(DyeColor.MAGENTA, Blocks.MAGENTA_WOOL);
            $$0.put(DyeColor.LIGHT_BLUE, Blocks.LIGHT_BLUE_WOOL);
            $$0.put(DyeColor.YELLOW, Blocks.YELLOW_WOOL);
            $$0.put(DyeColor.LIME, Blocks.LIME_WOOL);
            $$0.put(DyeColor.PINK, Blocks.PINK_WOOL);
            $$0.put(DyeColor.GRAY, Blocks.GRAY_WOOL);
            $$0.put(DyeColor.LIGHT_GRAY, Blocks.LIGHT_GRAY_WOOL);
            $$0.put(DyeColor.CYAN, Blocks.CYAN_WOOL);
            $$0.put(DyeColor.PURPLE, Blocks.PURPLE_WOOL);
            $$0.put(DyeColor.BLUE, Blocks.BLUE_WOOL);
            $$0.put(DyeColor.BROWN, Blocks.BROWN_WOOL);
            $$0.put(DyeColor.GREEN, Blocks.GREEN_WOOL);
            $$0.put(DyeColor.RED, Blocks.RED_WOOL);
            $$0.put(DyeColor.BLACK, Blocks.BLACK_WOOL);
        });
    }

    public static boolean isMeleeDamage(DamageSource di) {
        if (di.is(DamageTypes.PLAYER_ATTACK) || di.is(DamageTypes.MOB_ATTACK))
            return true;
        return false;
    }

    public static boolean isZapper(LivingEntity ent1, Entity ent2) {
        if (ent1 != null && ent2 != null) {
            StandUser standComp = ((StandUser) ent1);
            int zappedId = standComp.roundabout$getZappedToID();
            if (zappedId > -1) {
                Entity ent = ent2.level().getEntity(zappedId);
                if (ent != null && ent.is(ent2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isPlayerInFireBlock(Entity player) {
        // Get the position of the block the player is standing in
        BlockPos pos = BlockPos.containing(player.getX(), player.getY() + 0.01F, player.getZ());

        // Get the block at that position
        Block block = player.level().getBlockState(pos).getBlock();

        // Check if it’s a subclass of AbstractFireBlock
        return block instanceof BaseFireBlock;
    }

    public static ArrayList<String> walkableBlocks = Lists.newArrayList();
    public static ArrayList<String> expLessBlocks = Lists.newArrayList();
    public static ArrayList<String> standBlockGrabBlacklist = Lists.newArrayList();
    public static ArrayList<String> standDisassemblyBlacklist = Lists.newArrayList();
    public static ArrayList<String> standDestructionBlacklist = Lists.newArrayList();
    public static ArrayList<String> standBlockExplosionBlacklist = Lists.newArrayList();
    public static ArrayList<String> occultChargeEffectsToBanish = Lists.newArrayList();
    public static ArrayList<String> naturalStandUserMobBlacklist = Lists.newArrayList();
    public static ArrayList<String> discEntityBlacklist = Lists.newArrayList();
    public static ArrayList<String> hypnotismMobBlackList = Lists.newArrayList();
    public static ArrayList<String> blackOrWhiteListParallelMobs = Lists.newArrayList();
    public static ArrayList<String> fleshBudMobBlacklist = Lists.newArrayList();
    public static ArrayList<String> lootPoolForD4CChests = Lists.newArrayList();
    public static ArrayList<String> kingNothingBlockSniffBlacklist = Lists.newArrayList();
    public static ArrayList<String> kingNothingMobSniffBlacklist = Lists.newArrayList();


    public static final Map<Block, Block> FREEZABLE_BLOCKS = new HashMap<>();
    public static final Map<Block, Block> FREEZABLE_BLOCK_ITEMS = new HashMap<>();
    public static final Map<String, Integer> SHA_CUSTOM_BLOCK_HEAT = new HashMap<>();
    public static final Map<String, Integer> SHA_CUSTOM_ENTITY_HEAT = new HashMap<>();

    public static final Set<Block> SILVER_CHARIOT_RAPIER_SLASH_BREAKABLE_BLOCKS = new HashSet<>();
    public static final Map<Block, Block> SILVER_CHARIOT_BLOCK_TO_SLAB = new HashMap<>();
    public static final Set<Block> SILVER_CHARIOT_STATUE_MATERIAL_BLOCKS = new HashSet<>();

    public static final Map<Block, Block> PURPLE_HAZE_DECAY_BLOCKS = new HashMap<>();
    public static final Map<Block, Float> PURPLE_HAZE_DECAY_RATE = new HashMap<>();

    public static final Map<Item, Block> KING_NOTHING_BLOCK_FORM_PREDICT = new HashMap<>();
    public static final Map<Item, EntityType<?>> KING_NOTHING_ENTITY_FORM_PREDICT = new HashMap<>();
    public static final Map<Block, Block> KING_NOTHING_BLOCK_SNIFF_OVERRIDES = new HashMap<>();
    public static final Map<EntityType<?>, EntityType<?>> KING_NOTHING_ENTITY_SNIFF_OVERRIDES = new HashMap<>();
    public static final Map<String, Set<Block>> KING_NOTHING_BLOCK_GROUPS = new HashMap<>();
    public static final Map<Block, String> KING_NOTHING_BLOCK_KEYS = new HashMap<>();
    public static final Map<String, Set<EntityType<?>>> KING_NOTHING_ENTITY_GROUPS = new HashMap<>();
    public static final Map<EntityType<?>, String> KING_NOTHING_ENTITY_KEYS = new HashMap<>();

    public static final Map<Item, EntityType> GOLD_EXPERIENCE_DNA_DROPS = new HashMap<>();
    public static final Map<Item, Float> GOLD_EXPERIENCE_TRANSFORM_RATE = new HashMap<>();
    public static final Map<Item, Boolean> GOLD_EXPERIENCE_IS_BABY = new HashMap<>();
    public static final List<Item> GOLD_EXPERIENCE_DISGUISE_ITEMS = new ArrayList<>();

    public static final Map<MobEffect, MobEffect> SPIN_EFFECT_SWAP = new HashMap<>();
    public static final Set<EntityType<?>> SPIN_GOLDEN_RATIO = new HashSet<>();

    public static final Map<Item, List<MobEffect>> foodCuresThat = new HashMap<>();
    public static final Map<Item, List<MobEffect>> foodAddsThat = new HashMap<>();
    public static final Map<Item, List<String>> specialFoodRemoves = new HashMap<>();
    public static MobEffect pearlJamFallback;
    public static final Map<Item, Pair<ParticleOptions, String>> foodParticles = new HashMap<>();
    public static Pair<ParticleOptions, String> foodParticleFallback;

    public static ArrayList<String> addedMobsWithRedBlood = Lists.newArrayList();
    public static ArrayList<String> addedMobsWithBlueBlood = Lists.newArrayList();
    public static ArrayList<String> addedMobsWithEnderBlood = Lists.newArrayList();
    public static ArrayList<String> removeBloodFromThese = Lists.newArrayList();
    public static ArrayList<String> unfreezableMobs = Lists.newArrayList();
    public static ArrayList<String> powerfulMobs = Lists.newArrayList();
    public static ArrayList<String> foodThatHasEffectsForVampires = Lists.newArrayList();
    public static ArrayList<String> vampireSunDamageWorlds = Lists.newArrayList();
    public static ArrayList<String> unbreakableThrownItems = Lists.newArrayList();
    public static Set<String> foodThatGivesBloodList = Set.of();
    Map<String, FoodBloodStats> foodThatGivesBloodMap;

    public record FoodBloodStats(String id, int hunger, float saturation) {
    }

    public static Map<String, FoodBloodStats> parseFoodList(Set<String> entries) {
        Map<String, FoodBloodStats> map = new HashMap<>();

        for (String entry : entries) {
            String[] parts = entry.split(":");
            if (parts.length < 4)
                continue; // safety check

            // Recombine the namespaced ID ("minecraft:beef" = parts[0] + ":" + parts[1])
            String id = parts[0] + ":" + parts[1];
            int hunger = Integer.parseInt(parts[2]);
            float saturation = Float.parseFloat(parts[3].replace("F", "")); // remove trailing F

            map.put(id, new FoodBloodStats(id, hunger, saturation));
        }

        return map;
    }

    public static Map<String, FoodBloodStats> foodMap;

    public static int getBloodAmount(ItemStack stack) {
        if (foodMap != null && !foodMap.isEmpty()) {
            // Get the registry name of the item
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
            if (id != null) {
                FoodBloodStats stats = foodMap.get(id.toString());
                if (stats != null) {
                    // You can use either hunger, saturation, or a combination
                    return stats.hunger(); // or stats.saturation(), depending on what you need
                }
            }
        }
        return 0;
    }

    public static float getSaturationAmount(ItemStack stack) {
        if (foodMap != null && !foodMap.isEmpty()) {
            // Get the registry name of the item
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
            if (id != null) {
                FoodBloodStats stats = foodMap.get(id.toString());
                if (stats != null) {
                    // You can use either hunger, saturation, or a combination
                    return stats.saturation(); // or stats.saturation(), depending on what you need
                }
            }
        }
        return 0;
    }

    public static boolean isBlockBlacklisted(BlockState bs) {
        ResourceLocation rl = BuiltInRegistries.BLOCK.getKey(bs.getBlock());
        if (standBlockGrabBlacklist != null && !standBlockGrabBlacklist.isEmpty() && rl != null
                && standBlockGrabBlacklist.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isBlockDisassemblyBlacklisted(BlockState bs) {
        ResourceLocation rl = BuiltInRegistries.BLOCK.getKey(bs.getBlock());
        if (bs.getBlock() instanceof CandleBlock){
            return true;
        }
        if (standDisassemblyBlacklist != null && !standDisassemblyBlacklist.isEmpty() && rl != null
                && standDisassemblyBlacklist.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isEffectBanishable(MobEffectInstance mei) {
        ResourceLocation rl = BuiltInRegistries.MOB_EFFECT.getKey(mei.getEffect());
        if (occultChargeEffectsToBanish != null && !occultChargeEffectsToBanish.isEmpty() && rl != null
                && occultChargeEffectsToBanish.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isBlockDestructionBlacklisted(BlockState bs) {
        ResourceLocation rl = BuiltInRegistries.BLOCK.getKey(bs.getBlock());
        if (standDestructionBlacklist != null && !standDestructionBlacklist.isEmpty() && rl != null
                && standDestructionBlacklist.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isItemGrabBlacklisted(ItemStack stack) {
        ResourceLocation rl = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (standBlockGrabBlacklist != null && !standBlockGrabBlacklist.isEmpty() && rl != null
                && standBlockGrabBlacklist.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isMobStandUserBlacklisted(Entity ent) {
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (naturalStandUserMobBlacklist != null && !naturalStandUserMobBlacklist.isEmpty() && rl != null
                && naturalStandUserMobBlacklist.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isDiscEntityBlacklisted(Entity ent) {
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        return discEntityBlacklist != null && !discEntityBlacklist.isEmpty()
                && rl != null && discEntityBlacklist.contains(rl.toString());
    }

    public static boolean isHypnotismTargetBlacklisted(Entity ent) {
        if (ent == null)
            return false;
        if (ent instanceof FallenMob)
            return true;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (hypnotismMobBlackList != null && !hypnotismMobBlackList.isEmpty() && rl != null
                && hypnotismMobBlackList.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static ItemStack getRandomD4CLoot(Level level) {
        if (lootPoolForD4CChests.isEmpty()) {
            return ItemStack.EMPTY;
        }

        // Duplicate entries naturally increase their chance of being selected
        String loot = lootPoolForD4CChests.get(
                level.getRandom().nextInt(lootPoolForD4CChests.size()));

        String[] parts = loot.split(":");

        if (parts.length != 4) {
            Roundabout.LOGGER.warn("Invalid D4C loot entry: {}", loot);
            return ItemStack.EMPTY;
        }

        String namespace = parts[0];
        String itemName = parts[1];
        int min = Integer.parseInt(parts[2]);
        int max = Integer.parseInt(parts[3]);

        ResourceLocation itemId = ResourceLocation.tryBuild(
                namespace,
                itemName);

        Item item = BuiltInRegistries.ITEM.get(itemId);

        if (item == Items.AIR) {
            Roundabout.LOGGER.warn("Unknown D4C loot item: {}", itemId);
            return ItemStack.EMPTY;
        }

        int amount = Mth.nextInt(
                level.getRandom(),
                min,
                max);

        return new ItemStack(item, amount);
    }

    public static boolean isBlackOrWhiteListed(Entity ent) {
        if (ent == null)
            return false;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (blackOrWhiteListParallelMobs != null && !blackOrWhiteListParallelMobs.isEmpty() && rl != null
                && blackOrWhiteListParallelMobs.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isFleshBudBlacklisted(Entity ent) {
        if (ent == null)
            return false;
        if (ent instanceof FallenMob)
            return true;
        if (ent instanceof KingCrimsonProjectionEntity)
            return true;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (fleshBudMobBlacklist != null && !fleshBudMobBlacklist.isEmpty() && rl != null
                && fleshBudMobBlacklist.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isSunDamageWorld(String string) {
        if (string == null || string.isEmpty())
            return false;
        if (vampireSunDamageWorlds != null && !vampireSunDamageWorlds.isEmpty()
                && vampireSunDamageWorlds.contains(string)) {

            return true;
        }
        return false;
    }

    public static boolean canCopyMob(Entity entity) {
        if (entity != null) {
            if (entity instanceof FallenMob fm) {
                return false;
            }
            boolean whiteList = ClientNetworking.getAppropriateConfig().d4cSettings.whiteListModdedMobs;
            String nameSpace = entity.getType().builtInRegistryHolder().key().location().getNamespace();
            if (whiteList) {
                if (!(nameSpace.equals("minecraft"))) {
                    if (!isBlackOrWhiteListed(entity)) {
                        return false;
                    }
                }
            } else {
                if (isBlackOrWhiteListed(entity)) {
                    return false;
                }
            }

            if (entity instanceof LivingEntity lv && lv.getMaxHealth() >= 60 &&
                    ClientNetworking.getAppropriateConfig().d4cSettings.blacklistHighHealthMobs) {
                if (!(nameSpace.equals("minecraft"))) {
                    return false;
                }
            }
            if (isBossMob(entity)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean isEdibleToVampires(ItemStack stack) {
        if (stack == null || stack.isEmpty())
            return false;
        ResourceLocation rl = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (foodThatHasEffectsForVampires != null && !foodThatHasEffectsForVampires.isEmpty() && rl != null
                && foodThatHasEffectsForVampires.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isIndestructibleThrownItem(ItemStack stack) {
        if (stack == null || stack.isEmpty())
            return false;
        ResourceLocation rl = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (unbreakableThrownItems != null && !unbreakableThrownItems.isEmpty() && rl != null
                && unbreakableThrownItems.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isFreezableMobBlacklisted(Entity ent) {
        if (ent == null)
            return false;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (unfreezableMobs != null && !unfreezableMobs.isEmpty() && rl != null
                && unfreezableMobs.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isPowerfulMob(Entity ent) {
        if (ent == null)
            return false;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (powerfulMobs != null && !powerfulMobs.isEmpty() && rl != null && powerfulMobs.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isWhitelistedRedBlood(Entity ent) {
        if (ent == null)
            return false;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (addedMobsWithRedBlood != null && !addedMobsWithRedBlood.isEmpty() && rl != null
                && addedMobsWithRedBlood.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isWhitelistedBlueBlood(Entity ent) {
        if (ent == null)
            return false;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (addedMobsWithBlueBlood != null && !addedMobsWithBlueBlood.isEmpty() && rl != null
                && addedMobsWithBlueBlood.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isWhitelistedEnderBlood(Entity ent) {
        if (ent == null)
            return false;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (addedMobsWithEnderBlood != null && !addedMobsWithEnderBlood.isEmpty() && rl != null
                && addedMobsWithEnderBlood.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isBloodBlacklisted(Entity ent) {
        if (ent == null)
            return false;
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent.getType());
        if (removeBloodFromThese != null && !removeBloodFromThese.isEmpty() && rl != null
                && removeBloodFromThese.contains(rl.toString())) {
            return true;
        }
        return false;
    }

    public static boolean isBlockWalkable(BlockState bs) {
        if (!bs.isSolid()) {
            return false;
        }
        return true;
    }

    public static boolean isBlockWalkableSimplified(BlockState bs) {

        ResourceLocation rl = BuiltInRegistries.BLOCK.getKey(bs.getBlock());
        if (walkableBlocks != null && !walkableBlocks.isEmpty() && rl != null
                && walkableBlocks.contains(rl.toString())) {
            return false;
        }
        return true;
    }

    public static boolean isBlockExpAble(BlockState bs) {

        ResourceLocation rl = BuiltInRegistries.BLOCK.getKey(bs.getBlock());
        if (expLessBlocks != null && !expLessBlocks.isEmpty() && rl != null && expLessBlocks.contains(rl.toString())) {
            return false;
        }
        return true;
    }

    public static boolean isBlockSniffBlacklisted(Block blk) {
        ResourceLocation rl = BuiltInRegistries.BLOCK.getKey(blk);
        return kingNothingBlockSniffBlacklist != null && !kingNothingBlockSniffBlacklist.isEmpty()
                && kingNothingBlockSniffBlacklist.contains(rl.toString());
    }

    public static boolean isMobSniffBlacklisted(EntityType ent) {
        ResourceLocation rl = BuiltInRegistries.ENTITY_TYPE.getKey(ent);
        return kingNothingMobSniffBlacklist != null && !kingNothingMobSniffBlacklist.isEmpty()
                && kingNothingMobSniffBlacklist.contains(rl.toString());
    }

    public static boolean isStandingInBlock(LivingEntity LE) {
        if (LE.level().getBlockState(BlockPos.containing(LE.getPosition(1))).isSolid()) {
            return true;
        }
        return false;
    }

    public static void clearCooldowns(Entity ent) {
        if (ent instanceof LivingEntity LE) {
            StandUser SU = ((StandUser) LE);
            StandPowers powers = SU.roundabout$getStandPowers();
            powers.refreshCooldowns();
            if (ent instanceof ServerPlayer SP) {
                S2CPacketUtil.refreshCooldowns(SP);
            }
        }
    }

    public static boolean isKnockbackImmune(Entity ent) {
        if (ent instanceof LivingEntity LE) {
            StandUser SU = ((StandUser) LE);
            if (SU.roundabout$getStandPowers() instanceof PowersWalkingHeart PW && (PW.hasExtendedHeelsForWalking()
                    || (PowerTypes.hasStandActive(ent) && ent instanceof Mob mb && mb.onGround()))) {
                return true;
            } else if (SU.roundabout$getStandPowers() instanceof PowersDiverDown PDD && PDD.inZipMode()) {
                return true;
            } else if (SU.roundabout$getStandPowers() instanceof Powers200Balloons PBS && PBS.getActivePower() == PowerIndex.POWER_1_SNEAK){
                return true;
            }
        }
        return false;
    }

    public static Direction getDirectionFromByte(byte bt) {
        switch (bt) {
            case 1:
                return Direction.NORTH;
            case 2:
                return Direction.SOUTH;
            case 3:
                return Direction.EAST;
            case 4:
                return Direction.WEST;
            case 5:
                return Direction.UP;
            default:
                return Direction.DOWN;
        }
    }

    public static byte getByteFromDirection(Direction direction) {
        switch (direction) {
            case NORTH:
                return 1;
            case SOUTH:
                return 2;
            case EAST:
                return 3;
            case WEST:
                return 4;
            case UP:
                return 5;
            default:
                return 0;
        }
    }

    public static int maxGasTicks() {
        return 200;
    }

    public static int maxBucketGasTicks() {
        return 200;
    }

    public static int maxLeapTicks() {
        return 60;
    }

    /** Additional math functions for the mod. */

    /**
     * This version of interpolation accommodates speed multipliers so you can
     * control how
     * fast something moves from point A to point B.
     * Ex: the speed a stand tilts in
     */
    public static float controlledLerp(float delta, float start, float end, float multiplier) {
        delta = Math.min(delta, 1);
        return start + (delta * (end - start)) * multiplier;
    }

    /** The most basic hitbox grabber in the world */

    public static List<Entity> getEntitiesInRange(Level level, BlockPos center, double range) {
        return getEntitiesInRange(level, center, range, null);
    }

    public static List<Entity> getEntitiesInRange(Level level, BlockPos center, double range,
            @Nullable Entity exception) {
        AABB area = new AABB(
                center.getX() - range, center.getY() - range, center.getZ() - range,
                center.getX() + range, center.getY() + range, center.getZ() + range);

        return level.getEntities(exception, area);
    }

    public static final void spreadRadialClientPacket(Entity entity, double range, boolean skipSelf, String packet,
            Object... vargs) {
        if (!entity.level().isClientSide) {
            ServerLevel serverWorld = ((ServerLevel) entity.level());
            Vec3 userLocation = new Vec3(entity.getX(), entity.getY(), entity.getZ());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) entity.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }
                if (skipSelf && entity.is(serverPlayerEntity)) {
                    continue;
                }

                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (blockPos.closerToCenterThan(userLocation, range)) {
                    ModMessageEvents.sendToPlayer((ServerPlayer) serverPlayerEntity, packet, vargs);
                }
            }
        }
    }

    public static final void spreadRadialClientPacket(Level level, BlockPos pos, double range, String packet,
            Object... vargs) {
        if (!level.isClientSide) {
            ServerLevel serverWorld = ((ServerLevel) level);
            Vec3 userLocation = new Vec3(pos.getX(), pos.getY(), pos.getZ());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) level).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }

                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (blockPos.closerToCenterThan(userLocation, range)) {
                    ModMessageEvents.sendToPlayer((ServerPlayer) serverPlayerEntity, packet, vargs);
                }
            }
        }
    }

    public static boolean isCreativeOrInvincible(Entity ent) {
        if (ent != null && (ent.isInvulnerable() || (ent instanceof Player PL && PL.isCreative()))) {
            return true;
        }
        return false;
    }

    public static boolean getEntityIsTrulyInvisible(Entity ent) {
        if (ent != null) {
            IEntityAndData entityAndData = ((IEntityAndData) ent);
            return entityAndData.roundabout$getTrueInvisibility() > -1;
        }
        return false;
    }

    public static int getEntityTrulyInvisibleTicks(Entity ent) {
        if (ent != null) {
            IEntityAndData entityAndData = ((IEntityAndData) ent);
            return entityAndData.roundabout$getTrueInvisibility();
        }
        return -1;
    }

    public static boolean isMobOrItsMounts(Entity ent, Entity checkAgaist) {
        if (ent != null && checkAgaist != null) {
            if (ent.is(checkAgaist)) {
                return true;
            }
            if (ent.hasPassenger(checkAgaist)) {
                return true;
            }
            if (checkAgaist.hasPassenger(ent)) {
                return true;
            }
            if (checkAgaist instanceof LivingEntity LE) {
                StandUser user = ((StandUser) LE);
                StandEntity st = user.roundabout$getStand();
                if (st != null && st.is(ent)) {
                    return true;
                }
            }
            if (ent instanceof LivingEntity LE) {
                StandUser user = ((StandUser) LE);
                StandEntity st = user.roundabout$getStand();
                if (st != null && st.is(checkAgaist)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isDreadBook(ItemStack stack) {
        if (stack != null && !stack.isEmpty() && stack.is(Items.BOOK)) {
            Component name = stack.getHoverName();
            String str = name.getString().toLowerCase();
            if ("cha'garoth".equals(str) || "chagaroth".equals(str) || "dreadbeast".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static float controlledLerpAngleDegrees(float delta, float start, float end, float multiplier) {
        delta = Math.min(delta, 1);
        return start + (delta * Mth.wrapDegrees(end - start)) * multiplier;
    }

    public static float controlledLerpRadianDegrees(float delta, float start, float end, float multiplier) {
        delta = Math.min(delta, 1);
        return start + (delta * wrapRadians(end - start)) * multiplier;
    }

    public static final TargetingConditions attackTargeting = TargetingConditions.forCombat().range(20.0);
    public static final TargetingConditions followTargetting = TargetingConditions.forCombat().range(50.0);
    public static final TargetingConditions plsWorkTargetting = TargetingConditions.forCombat().range(20.0)
            .ignoreInvisibilityTesting();
    public static final TargetingConditions plsWorkTargetting2 = TargetingConditions.forNonCombat().range(64.0)
            .ignoreInvisibilityTesting().ignoreLineOfSight();

    public static double getWorthyOdds(Mob mob) {
        if ((isBossMob(mob)
                && !ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.bossMobsCanNaturallyHaveStands)
                || mob instanceof JojoNPC || mob instanceof StrayCatEntity || mob instanceof FallenMob || mob instanceof CloneEntity || isMobStandUserBlacklisted(mob)
                || mob instanceof GELifeform) {
            return 0;
        }
        return ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.worthyMobOdds;
    }

    public static boolean getIfMobIsAttacking(Mob mb) {
        for (WrappedGoal wrappedGoal : ((IMob) mb).roundabout$getGoalSelector().getAvailableGoals()) {
            Goal goal = wrappedGoal.getGoal();

            // Check if it's a melee or ranged attack goal
            if (goal instanceof PanicGoal) {
                // Make sure the goal is running
                if (wrappedGoal.isRunning()) {
                    return false; // Mob is actively trying to attack the player
                }
            }
        }
        return true;
    }

    public static double getStandUserOdds(Mob mob) {
        if ((isBossMob(mob)
                && !ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.bossMobsCanNaturallyHaveStands)
                || mob instanceof JojoNPC || mob instanceof StrayCatEntity
                || mob instanceof FallenMob || mob instanceof CloneEntity
                || mob instanceof ZombieAesthetician
                || isMobStandUserBlacklisted(mob) || mob instanceof GELifeform) {
            return 0;
        } else if (mob instanceof AbstractVillager) {
            return ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.standUserVillagerOdds;
        }
        return ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.standUserOdds;
    }

    public static double getWorthyBreedBonus(Mob mob) {
        if (mob instanceof AbstractVillager) {
            return ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.userAndWorthyBreedingOddsBonus
                    * ClientNetworking
                            .getAppropriateConfig().generalStandUserMobSettings.multiplyAboveForVillagerBreeding;
        }
        return ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.userAndWorthyBreedingOddsBonus;
    }

    public static double getStandUserBreedBonus(Mob mob) {
        if (mob instanceof AbstractVillager) {
            return ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.userAndWorthyBreedingOddsBonus
                    * ClientNetworking
                            .getAppropriateConfig().generalStandUserMobSettings.multiplyAboveForVillagerBreeding;
        }
        return ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.userAndWorthyBreedingOddsBonus;
    }

    public static boolean isHumanoid(LivingEntity LE) {
        return ((LE instanceof Zombie || LE instanceof AbstractSkeleton
                || LE instanceof Player || LE instanceof Piglin || LE instanceof CloneEntity
                || LE instanceof JojoNPC) && !LE.isBaby());

    }

    public static boolean isHumanoid2(LivingEntity LE) {
        return ((LE instanceof Zombie || LE instanceof AbstractSkeleton
                || LE instanceof Player
                || LE instanceof JojoNPC) && !LE.isBaby());

    }

    public static LivingEntity findClosestEntity(Level level, Vec3 pos, double range,
            Predicate<LivingEntity> condition) {
        List<Entity> EntitiesInRange = genHitbox(level, pos.x, pos.y,
                pos.z, range, range, range);
        List<Entity> hitEntities = new ArrayList<>(EntitiesInRange) {
        };
        LivingEntity mm = null;
        double distance = -1;
        for (Entity value : hitEntities) {
            if (value instanceof LivingEntity mb) {
                if (condition.test(mb) && (distance == -1 || mb.distanceToSqr(pos) < distance)) {
                    mm = mb;
                    distance = mb.distanceToSqr(pos);
                }
            }
        }
        return mm;
    }

    public static LivingEntity homeOnWorthy(Level level, Vec3 vec3, double range) {
        return findClosestEntity(level, vec3, range, MainUtil::canGrantStand);
    }

    public static ItemStack saveToDiscData(LivingEntity ent, ItemStack stack) {
        if (ent instanceof Player PE && !(stack.getItem() instanceof MaxStandDiscItem)) {
            IPlayerEntity IPE = ((IPlayerEntity) PE);
            if (stack.getItem() instanceof StandDiscItem SD && !SD.standPowers.isSecondaryStand()) {
                CompoundTag memory = stack.getOrCreateTagElement("Memory");
                if (!stack.is(ModItems.STAND_DISC_C_MOON)) {
                    memory.putByte("Level", (byte) Math.max(IPE.roundabout$getStandLevel() - 1, 0));
                    memory.putInt("Experience", IPE.roundabout$getStandExp());
                }
                memory.putBoolean("BonusSkin", IPE.roundabout$getUnlockedBonusSkin());
            }
        }
        if (stack.getItem() instanceof StandDiscItem SD) {
            ((StandUser) ent).roundabout$getStandPowers().addAdditionalSaveData(stack.getOrCreateTagElement("Memory"));
        }
        return stack;
    }

    public static void handleChangeItem(Player player, byte context, ItemStack stack) {
        if (context == PacketDataIndex.ITEM_SWITCH_MAIN || context == PacketDataIndex.ITEM_SWITCH_SECONDARY) {
            boolean offh = ItemStack.isSameItemSameTags(player.getOffhandItem(), stack);
            if (player.getInventory().contains(stack) || offh) {
                if (stack.getItem() instanceof StandArrowItem) {
                    StandArrowItem.rerollStand(player, offh, stack, context);
                }
            }
        }
    }

    public static void handleSetCreativeModeSlot(Player player, int integer, ItemStack stack, byte context) {
        if (context == PacketDataIndex.ADD_FOG_ITEM) {
            if (ClientNetworking.getAppropriateConfig().justiceSettings.enableFogBlockInventory) {
                StandUser user = ((StandUser) player);
                ServerPlayer sp = ((ServerPlayer) player);

                boolean flag = integer < 0;
                ItemStack itemstack = stack;
                if (!itemstack.isItemEnabled(player.level().enabledFeatures())) {
                    return;
                }

                if (stack == null || stack.isEmpty() || stack.getItem() instanceof AirItem)
                    return;

                if (!(stack.getItem() instanceof FogBlockItem)) {
                    Roundabout.LOGGER.warn(
                            "Attempted to give player {} item {}, but they failed the check! Justice User: {}",
                            player.getName().getString(),
                            BuiltInRegistries.ITEM.getKey(stack.getItem()),
                            (user.roundabout$getStandPowers() instanceof PowersJustice));
                    // sp.connection.disconnect(Component.literal("Exploit Detected"));
                    return;
                }

                CompoundTag compoundtag = BlockItem.getBlockEntityData(itemstack);
                if (!itemstack.isEmpty() && compoundtag != null && compoundtag.contains("x")
                        && compoundtag.contains("y") && compoundtag.contains("z")) {
                    BlockPos blockpos = BlockEntity.getPosFromTag(compoundtag);
                    if (player.level().isLoaded(blockpos)) {
                        BlockEntity blockentity = player.level().getBlockEntity(blockpos);
                        if (blockentity != null) {
                            blockentity.saveToItem(itemstack);
                        }
                    }
                }

                boolean flag1 = integer >= 1 && integer <= 45;
                boolean flag2 = itemstack.isEmpty()
                        || itemstack.getDamageValue() >= 0 && itemstack.getCount() <= 64 && !itemstack.isEmpty();
                if (flag1 && flag2) {
                    player.inventoryMenu.getSlot(integer).setByPlayer(itemstack);
                    player.inventoryMenu.broadcastChanges();
                } else if (flag && flag2) {
                    if (canAddItem(itemstack, player.getInventory())) {
                        addItem(player, itemstack);
                    } else {
                        player.drop(itemstack, true);
                    }
                }

            }
        }
    }

    public static <T extends Comparable<T>> BlockState copyBlockStateProperty(BlockState from, BlockState to, Property<T> prop) {
        return to.setValue(prop, from.getValue(prop));
    }

    public static boolean canAddItem(ItemStack itemStack, Inventory inventory) {
        boolean bl = false;
        for (ItemStack itemStack2 : inventory.items) {
            if (!itemStack2.isEmpty() && (!ItemStack.isSameItemSameTags(itemStack2, itemStack)
                    || itemStack2.getCount() >= itemStack2.getMaxStackSize()))
                continue;
            bl = true;
            break;
        }
        return bl;
    }

    public static boolean isWearingEitherStoneMask(Entity ent) {
        return isWearingStoneMask(ent) || isWearingBloodyStoneMask(ent);
    }

    public static void activateStoneMask(Entity ent) {
        if (!ClientNetworking.getAppropriateConfig().vampireSettings.enableStoneMask)
            return;

        if (ent instanceof LivingEntity LE && !ent.isInWater() && !ent.level().isClientSide()) {
            ItemStack stack = LE.getItemBySlot(EquipmentSlot.HEAD);
            if (stack != null && !stack.isEmpty() && stack.is(ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK.asItem())) {

                if (ent instanceof Player PE) {
                    IFatePlayer ifp = (IFatePlayer) PE;
                    if (FateTypes.isHuman(PE)) {
                        ifp.rdbt$startVampireTransformation(true);
                    }
                }
                ItemStack stack2 = ModBlocks.BLOODY_STONE_MASK_BLOCK.asItem().getDefaultInstance();
                stack2.setTag(stack.getTag());
                LE.setItemSlot(EquipmentSlot.HEAD, stack2);
            }
        }
    }

    // only called at end of transformation
    public static void popOffStoneMask(Entity ent) {
        if (ent instanceof LivingEntity LE) {
            ItemStack helmet = LE.getItemBySlot(EquipmentSlot.HEAD);
            if (helmet != null && !helmet.isEmpty() && helmet.is(ModBlocks.BLOODY_STONE_MASK_BLOCK.asItem())) {

                Level level = ent.level();

                // Do nothing if no helmet
                if (helmet.isEmpty())
                    return;

                if (!level.isClientSide) {
                    // Remove the helmet
                    ent.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
                    // Drop item slightly above the player’s head
                    Vec3 pos = ent.position().add(0, ent.getBbHeight() * 0.8, 0);
                    ItemEntity drop = new ItemEntity(level, pos.x, pos.y, pos.z, helmet.copy());

                    // Give it some small random velocity like a pop effect
                    drop.setDeltaMovement(
                            (level.random.nextDouble() - 0.5) * 0.2,
                            0.3 + level.random.nextDouble() * 0.2,
                            (level.random.nextDouble() - 0.5) * 0.2);

                    // Shrink the player's inventory copy only after spawning the entity
                    helmet.shrink(helmet.getCount());
                    level.addFreshEntity(drop);
                }

            }
        }
    }

    public static void clearStoneMask(Entity ent) {
        if (ent instanceof LivingEntity LE) {
            if (FateTypes.isTransforming(LE))
                return;

            ItemStack stack = LE.getItemBySlot(EquipmentSlot.HEAD);
            if (stack != null && !stack.isEmpty() && stack.is(ModBlocks.BLOODY_STONE_MASK_BLOCK.asItem())) {
                ItemStack stack2 = ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK.asItem().getDefaultInstance();
                stack2.setTag(stack.getTag());
                LE.setItemSlot(EquipmentSlot.HEAD, stack2);
            }

            stack = LE.getItemBySlot(EquipmentSlot.MAINHAND);
            if (stack != null && !stack.isEmpty() && stack.is(ModBlocks.BLOODY_STONE_MASK_BLOCK.asItem())) {
                ItemStack stack2 = ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK.asItem().getDefaultInstance();
                stack2.setTag(stack.getTag());
                LE.setItemSlot(EquipmentSlot.MAINHAND, stack2);
            }
            stack = LE.getItemBySlot(EquipmentSlot.OFFHAND);
            if (stack != null && !stack.isEmpty() && stack.is(ModBlocks.BLOODY_STONE_MASK_BLOCK.asItem())) {
                ItemStack stack2 = ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK.asItem().getDefaultInstance();
                stack2.setTag(stack.getTag());
                LE.setItemSlot(EquipmentSlot.OFFHAND, stack2);
            }
        }
    }

    public static boolean isWearingStoneMask(Entity ent) {
        if (ent instanceof LivingEntity LE) {
            ItemStack stack = LE.getItemBySlot(EquipmentSlot.HEAD);
            if (stack != null && !stack.isEmpty()) {
                return stack.is(ModBlocks.EQUIPPABLE_STONE_MASK_BLOCK.asItem());
            }
        }
        return false;
    }

    public static boolean isWearingBloodyStoneMask(Entity ent) {
        if (ent instanceof LivingEntity LE) {
            ItemStack stack = LE.getItemBySlot(EquipmentSlot.HEAD);
            if (stack != null && !stack.isEmpty()) {
                return stack.is(ModBlocks.BLOODY_STONE_MASK_BLOCK.asItem());
            }
        }
        return false;
    }

    public static <T extends ParticleOptions> void sendParticlesIfPossible(
            Entity self,
            Level level,
            T particle,
            double x,
            double y,
            double z,
            int count,
            double xDist,
            double yDist,
            double zDist,
            double speed) {
        if (level instanceof ServerLevel sl) {
            if (PowerTypes.isErasingTime(self)) {
                return;
            }

            for (ServerPlayer playerInList : level.getServer().getPlayerList().getPlayers()) {

                if (PowerTypes.isInADifferentExistenceNoTE(self, playerInList)) {
                    continue;
                }

                double range = 120.0D;

                if (playerInList.distanceToSqr(x, y, z) > range * range) {
                    continue;
                }

                sl.sendParticles(
                        playerInList,
                        particle,
                        false,
                        x,
                        y,
                        z,
                        count,
                        xDist,
                        yDist,
                        zDist,
                        speed);
            }
        }

    }

    public static <T extends ParticleOptions> void sendParticlesIfPossible(
            Entity self,
            Level level,
            T particle,
            double x,
            double y,
            double z,
            double xDist,
            double yDist,
            double zDist) {
        if (level instanceof ServerLevel sl) {
            if (PowerTypes.isErasingTime(self)) {
                return;
            }

            for (ServerPlayer playerInList : level.getServer().getPlayerList().getPlayers()) {

                if (PowerTypes.isInADifferentExistenceNoTE(self, playerInList)) {
                    continue;
                }

                double range = 120.0D;

                if (playerInList.distanceToSqr(x, y, z) > range * range) {
                    continue;
                }

                sl.addParticle(
                        particle,
                        x,
                        y,
                        z,
                        xDist,
                        yDist,
                        zDist);
            }
        } else if (level instanceof ClientLevel cl) {
            if (PowerTypes.isInADifferentExistenceNoTE(self, ClientUtil.getPlayer())) {
                return;
            }

            double range = 120.0D;

            if (ClientUtil.getPlayer().distanceToSqr(x, y, z) > range * range) {
                return;
            }

            cl.addParticle(
                    particle,
                    x,
                    y,
                    z,
                    xDist,
                    yDist,
                    zDist);
        }

    }

    public static boolean confirmIsOre(BlockState state) {
        return (state.is(ModPacketHandler.PLATFORM_ACCESS.getOreTag()) || state.is(Blocks.ANCIENT_DEBRIS));
    }

    public static void extractDiscData(LivingEntity ent, StandDiscItem SD, ItemStack stack) {
        StandUser user = ((StandUser) ent);
        byte maxLevel = HeavenPlan.isWhitesnake(stack)
                ? user.roundabout$getStandPowers().getMaxLevel() : SD.standPowers.getMaxLevel();
        CompoundTag $$4 = stack.getOrCreateTagElement("Memory");
        if ($$4 != null) {
            ((StandUser) ent).roundabout$getStandPowers().readAdditionalSaveData($$4);
            if (SD instanceof MaxStandDiscItem || stack.is(ModItems.STAND_DISC_C_MOON)) {
                if (ent instanceof Player PE) {
                    IPlayerEntity IPE = ((IPlayerEntity) PE);
                    IPE.roundabout$setStandLevel(maxLevel);
                    if (stack.is(ModItems.STAND_DISC_C_MOON) || stack.is(ModItems.MAX_STAND_DISC_C_MOON)) {
                        IPE.roundabout$setStandExp(0);
                        IPE.roundabout$setUnlockedBonusSkin(stack.is(ModItems.STAND_DISC_C_MOON) && $$4.getBoolean("BonusSkin"));
                    }
                }
            } else {
                if (ent instanceof Player PE) {
                    IPlayerEntity IPE = ((IPlayerEntity) PE);
                    if ($$4.contains("Level")) {
                        byte lvl = (byte) ($$4.getByte("Level") + 1);
                        lvl = (byte) Mth.clamp(lvl, 1, maxLevel);
                        IPE.roundabout$setStandLevel(lvl);

                        if ($$4.contains("Experience")) {
                            int exp = ($$4.getInt("Experience"));
                            exp = Mth.clamp(exp, 0, SD.standPowers.getExpForLevelUp(lvl));
                            IPE.roundabout$setStandExp(exp);
                        } else {
                            IPE.roundabout$setStandExp(0);
                        }
                    } else {
                        IPE.roundabout$setStandLevel((byte) 1);
                        IPE.roundabout$setStandExp(0);
                    }
                    if ($$4.contains("BonusSkin")) {
                        IPE.roundabout$setUnlockedBonusSkin($$4.getBoolean("BonusSkin"));
                    } else {
                        IPE.roundabout$setUnlockedBonusSkin(false);
                    }
                }
            }

        } else {
            if (ent instanceof Player PE) {
                IPlayerEntity IPE = ((IPlayerEntity) PE);
                IPE.roundabout$setStandLevel((byte) 1);
                IPE.roundabout$setStandExp(0);
                IPE.roundabout$setUnlockedBonusSkin(false);
            }
            ;
            user.roundabout$setStandSkinLight((byte) 0);
            user.roundabout$setIdlePosLight((byte) 0);
        }

    }

    public static LivingEntity homeOnFlier(Level level, Vec3 vec3, double range, Entity owner) {
        List<Entity> EntitiesInRange = genHitbox(level, vec3.x, vec3.y,
                vec3.z, range, range, range);
        List<Entity> hitEntities = new ArrayList<>(EntitiesInRange) {
        };
        for (Entity value : hitEntities) {
            if (value instanceof LivingEntity mb) {
                if ((mb.isFallFlying() || mb instanceof Phantom || (mb instanceof FallenPhantom fm &&
                        !(fm.getControllingPassenger() != null && owner != null &&
                                owner.getUUID().equals(fm.getControllingPassenger().getUUID()))))
                        && !(mb instanceof StandEntity)) {
                    if (owner != null && owner.getUUID() == mb.getUUID()) {
                    } else {
                        return mb;
                    }
                }
            }
        }
        return null;
    }

    // if splattered vampire blood can resurrect a mob when they die
    public static boolean canMobResurrectWithBlood(Entity mob) {
        if (mob instanceof Mob mb && (mb.getMobType() == MobType.UNDEAD || mb instanceof ZombieHorse))
            return false;
        return true;
    }

    public static boolean getMobBleed(Entity mob) {
        if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.disableBleedingAndBloodSplatters) {
            return false;
        }

        if (isBloodBlacklisted(mob))
            return false;

        if (isWhitelistedRedBlood(mob) || isWhitelistedBlueBlood(mob) || isWhitelistedEnderBlood(mob))
            return true;

        if (mob instanceof LivingEntity) {
            return mob instanceof Zombie
                    || (mob instanceof Animal && !(mob instanceof SkeletonHorse || mob instanceof StrayCatEntity)
                            && !(mob instanceof ZombieHorse))
                    || mob instanceof Villager || mob instanceof Bat || mob instanceof WaterAnimal
                    || mob instanceof WanderingTrader || mob instanceof Witch
                    || mob instanceof AbstractIllager || mob instanceof Creeper || mob instanceof Player
                    || mob instanceof AbstractPiglin
                    || mob instanceof JojoNPC || mob instanceof Zoglin || mob instanceof Ravager
                    || mob instanceof Spider || mob instanceof EnderDragon || mob instanceof EnderMan;
        }
        return false;
    }

    public static void onDeath(Entity entity, DamageSource source) {
        if (entity instanceof LivingEntity victim) {
            CursedSaplingBlockEntity.collectSoul(victim, source);
        }
        StandPowers powers = ((StandUser) entity).roundabout$getStandPowers();
        if (powers != null){
            powers.onDeath(entity,source);
            if (powers.isClashing()) {
                powers.endClash();
            }
        }
        if (entity instanceof Player pl) {
            ((IFatePlayer)pl).rdbt$getFatePowers().onDeath(entity,source);
        }

        if (entity instanceof ServerPlayer pl) {
            if ((((IPlayerEntity) entity).roundabout$getVoiceData()) != null) {
                ((IPlayerEntity) entity).roundabout$getVoiceData().playIfDying(source);
            }
        }
        if (source.getEntity() instanceof Player pl) {
            ((IPowersPlayer) pl).rdbt$getPowers().onKill(entity, source);
            ((IFatePlayer) pl).rdbt$getFatePowers().onKill(entity, source);
        }
        if (source.getEntity() instanceof LivingEntity le) {
            ((StandUser) le).roundabout$getStandPowers().onKill(entity, source);
        }
    }

    public static Vec3 getMobCenter(Entity entity, float centerpercent) {
        Vec3 start = entity.getPosition(1f);
        Vec3 hitbox = new Vec3(0, entity.getBbHeight() * centerpercent, 0);
        hitbox = RotationUtil.vecPlayerToWorld(hitbox,
                ((IGravityEntity) entity).roundabout$getGravityDirection());
        return start.add(hitbox);
    }

    public static boolean absolveBlockStateForCombatMode(BlockHitResult blockHitResult, Entity ent) {
        if (blockHitResult != null) {
            BlockPos blockpos = blockHitResult.getBlockPos();
            BlockState state = ent.level().getBlockState(blockpos);
            Block blk = state.getBlock();
            if ((state.hasBlockEntity() && (ent.level().getBlockEntity(blockpos) instanceof MenuProvider
                    || (ent.level().getBlockEntity(blockpos) instanceof Container)))
                    || ((blk instanceof LeverBlock) || (blk instanceof ButtonBlock)
                            || (blk instanceof DoorBlock) || (blk instanceof TrapDoorBlock) || (blk instanceof BedBlock)
                            || (blk instanceof FenceGateBlock))) {
                return true;
            }
            if (ent.isCrouching()) {
                return true;
            }
        }

        return false;
    }

    public static ItemStack xHandCancelItem(EquipmentSlot ES, Entity ent, ItemStack stack) {
        if (ent instanceof Player pl) {
            StandUser su = ((StandUser) pl);
            if (su.roundabout$getStandPowers() instanceof PowersGreenDay PGD && ES == EquipmentSlot.MAINHAND) {
                if (!PGD.HasMainArm && (PGD.self.getMainArm() == HumanoidArm.RIGHT)) {
                    return ItemStack.EMPTY;
                }
            }
            if (su.roundabout$getStandPowers() instanceof PowersGreenDay PGD && ES == EquipmentSlot.OFFHAND) {
                if (!PGD.HasOffHand && (PGD.self.getMainArm() == HumanoidArm.RIGHT)) {
                    return ItemStack.EMPTY;
                }
            }
            if (su.roundabout$getStandPowers() instanceof PowersGreenDay PGD && ES == EquipmentSlot.MAINHAND) {
                if (!PGD.HasMainArm && (PGD.self.getMainArm() == HumanoidArm.LEFT)) {
                    return ItemStack.EMPTY;
                }
            }
            if (su.roundabout$getStandPowers() instanceof PowersGreenDay PGD && ES == EquipmentSlot.OFFHAND) {
                if (!PGD.HasOffHand && (PGD.self.getMainArm() == HumanoidArm.LEFT)) {
                    return ItemStack.EMPTY;
                }
            }

            if (su.roundabout$getStandPowers() instanceof PowersCatchTheRainbow PCR && ES == EquipmentSlot.OFFHAND) {
                if (!PCR.HasOffHand && (PCR.self.getMainArm() == HumanoidArm.RIGHT)) {
                    return ItemStack.EMPTY;
                }
            }
            if (su.roundabout$getStandPowers() instanceof PowersCatchTheRainbow PCR && ES == EquipmentSlot.OFFHAND) {
                if (!PCR.HasOffHand && (PCR.self.getMainArm() == HumanoidArm.LEFT)) {
                    return ItemStack.EMPTY;
                }
            }

            if (su.roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PowerTypes.hasStandActive(pl) && (PowerTypes.hasHandsActive(pl) || PSC.getArmSummonActive())) {
                if (ES == EquipmentSlot.MAINHAND) {
                    if (PSC.self.getMainArm() == HumanoidArm.RIGHT) {
                        // return ItemStack.EMPTY;
                    } else if (PSC.self.getMainArm() == HumanoidArm.LEFT) {
                        // return ItemStack.EMPTY;
                    }
                }
            }
            if (pl.isUsingItem()) {
                return stack;
            }

            byte posByte2 = ((IPlayerEntity) pl).roundabout$GetPoseEmote();
            if (posByte2 == 35) {
                return ItemStack.EMPTY;
            }

            if (su.roundabout$getPossessor() instanceof AnubisPossessorEntity) {
                return ItemStack.EMPTY;
            }
            if (su.roundabout$getEffectiveCombatMode()) {
                StandPowers SP = su.roundabout$getStandPowers();
                if (SP != null) {
                    if (!SP.canCombatModeUse(pl.getItemBySlot(ES))) {
                        return ItemStack.EMPTY;
                    }
                }
            }
        }
        return stack;
    }
    public static boolean hasSuit(Entity mob) {
        if (mob instanceof LivingEntity LE
                && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWhiteAlbum PWA &&
                PWA.hasStandActive(LE)) {
            return true;
        }

        return false;
    }
    public static boolean canFreeze(Entity mob) {
        if (mob instanceof LivingEntity LE
                && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWhiteAlbum PWA &&
                PWA.hasStandActive(LE)) {
            return false;
        }

        return (!isFreezableMobBlacklisted(mob) && !(mob instanceof Mob mb && isBossMob(mb))
                && !(mob != null && ((TimeStop) mob.level()).CanTimeStopEntity(mob))
                && !(mob instanceof LivingEntity le && FateTypes.isVampire(le)));
    }

    public static boolean canDrinkBlood(Entity mob) {
        return (getMobBleed(mob) && !hasEnderBlood(mob) && mob.isAlive() && !mob.isRemoved()
                && !(mob != null && ((TimeStop) mob.level()).CanTimeStopEntity(mob)) &&
                !(mob instanceof Mob mb && ((IMob) mb).roundabout$isVampire()));
    }

    public static boolean canDrinkBlood2(Entity mob) {
        return (getMobBleed(mob) && !hasEnderBlood(mob) && mob.isAlive() && !mob.isRemoved()
                && !(mob != null && ((TimeStop) mob.level()).CanTimeStopEntity(mob)));
    }

    public static boolean resistsKnockBack(Entity ent) {
        if (ent instanceof LivingEntity LE &&
                ((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW &&
                PW.hasExtendedHeelsForWalking()) {
            return true;
        } else if (ent instanceof LivingEntity LE
                && ((StandUser) LE).roundabout$getStandPowers() instanceof PowersDiverDown PDD && PDD.inZipMode()) {
            return true;
        }
        return false;
    }

    public static boolean canDrinkBloodFair(Entity ent, Entity drinker) {
        return canDrinkBlood(ent) && !(ent instanceof Player);
    }

    public static boolean canPlantBud(Entity ent, Entity drinker) {
        if (isFleshBudBlacklisted(ent)) {
            return false;
        }
        return canDrinkBlood2(ent) && !(ent instanceof Player);
    }

    public static boolean canDrinkBloodCritAggro(Entity ent, Entity drinker) {
        return !(ent instanceof Mob mb && mb.getTarget() != null && mb.getTarget().is(drinker));
    }

    public static boolean canDrinkBloodCrit(Entity ent, Entity drinker) {
        if (ent instanceof LivingEntity LE && (LE.hasEffect(ModEffects.VAMPIRE_BLOOD)))
            return false;
        return canDrinkBloodCritAggro(ent, drinker);
    }

    public static void removeFleshBud(Entity entity) {
        if (entity instanceof LivingEntity LE && entity.level() instanceof ServerLevel sl
                && ((StandUser) LE).rdbt$getFleshBud() != null) {
            ((StandUser) LE).rdbt$setFleshBud(null);
            SoundEvent sound = ModSounds.FLESH_BUD_REMOVAL_EVENT;
            entity.level().playSound(null, BlockPos.containing(entity.position()), sound, SoundSource.BLOCKS, 1F, 1F);

            sl.sendParticles(ParticleTypes.CRIT, entity.getEyePosition().x, entity.getEyePosition().y,
                    entity.getEyePosition().z,
                    10, 0.5F, 0.5F, 0.5F, 0.4);
        }
    }

    public static boolean isPlayerBonkingHead(LivingEntity player) {
        if (player == null || player.isRemoved())
            return false;
        Level level = player.level();
        if (level == null)
            return false;
        Vec3 mainVec = new Vec3(0, 0.05, 0);
        mainVec = RotationUtil.vecPlayerToWorld(mainVec, ((IGravityEntity) player).roundabout$getGravityDirection());
        AABB headSpace = player.getBoundingBox().expandTowards(mainVec.x, mainVec.y, mainVec.z);
        boolean blocked = level.getBlockCollisions(player, headSpace)
                .iterator()
                .hasNext();

        return blocked;
    }

    public static boolean isUsingMetallica(Entity ent) {
        if (ent instanceof LivingEntity LE
                && ((StandUser) ent).roundabout$getStandPowers() instanceof PowersMetallica PM) {
            if (PM.hasStandActive(LE)) {
                return true;
            }
        }

        return false;
    }

    public static boolean canMineWithAnyInventoryTool(LivingEntity LE, BlockState state) {
        if (!ClientNetworking.getAppropriateConfig().generalStandSettings.standGrabRequiresTool){
            return true;
        }
        if (LE instanceof Player player) {
            // Blocks that don't require a correct tool can be mined without one.
            if (!state.requiresCorrectToolForDrops()) {
                return true;
            }
            ItemStack shears = new ItemStack(Items.SHEARS);
            ItemStack pick = new ItemStack(Items.WOODEN_PICKAXE);
            if (shears.isCorrectToolForDrops(state)) {
                return true;
            }
            if (pick.isCorrectToolForDrops(state)) {
                return true;
            }
            if (state.is(Blocks.DIRT_PATH)){
                return true;
            }


            for (ItemStack stack : player.getInventory().items) {
                if (!stack.isEmpty() && stack.isCorrectToolForDrops(state)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void makeFaceless(Entity entity, int ticks, int power, Entity user) {
        if (entity instanceof LivingEntity LE) {
            if (((LivingEntity) entity).hasEffect(ModEffects.FACELESS)) {
                MobEffectInstance mf = ((LivingEntity) entity).getEffect(ModEffects.FACELESS);
                if (mf != null && mf.getAmplifier() <= power && mf.getDuration() > ticks) {
                    return;
                }
            }
            ((StandUser) entity).roundabout$setGlow((byte) 1);
            ((LivingEntity) entity).addEffect(new MobEffectInstance(ModEffects.FACELESS, ticks, power), user);
        }
    }

    public static final Map<String, UUID> playerNames = new HashMap<>();
    static {
        playerNames.put("Hydraheads", UUID.fromString("bdcdc942-0d38-4630-8249-37a29a0cc60b"));
        playerNames.put("tuckfxspeed", UUID.fromString("c1f62b1b-0586-4a97-8431-d80e15d9de6f"));
        playerNames.put("Prisma8", UUID.fromString("dd138670-b51e-47fa-ac93-ca76ab5cc16b"));
        playerNames.put("urbancase", UUID.fromString("0fa1ab1b-1575-439e-b211-759318c1fc17"));
        playerNames.put("JohnRoosterRed", UUID.fromString("d2423001-b455-414c-bdf4-0ecefca51f0c"));
        playerNames.put("Sunkisdreams", UUID.fromString("5daa639e-e4cb-4b4e-bfb8-32b04a8508a6"));
        playerNames.put("BloodyDoomMan", UUID.fromString("7bb76cc1-bbd2-4313-b923-09983a2ed35d"));
        playerNames.put("awesomemanvin", UUID.fromString("09a6a39f-aa5d-483e-856e-d5e475b2ccc0"));
        playerNames.put("That_Brit_Trash", UUID.fromString("f861fb4c-6cfc-4f19-82ee-65cc8edd2c30"));
        playerNames.put("Talonios1", UUID.fromString("9b42b60e-731b-4942-8a09-24307173a1ac"));
        playerNames.put("GenericName", UUID.fromString("e16801d1-d6c4-495c-9cc9-024645cc13a5"));
        playerNames.put("88superguy", UUID.fromString("3d19d796-6064-4ae9-8903-48908bfdfa63"));
        playerNames.put("ValidFish", UUID.fromString("d9db8b8b-c14e-4d22-bad7-c595140c151a"));
        playerNames.put("Blugnib", UUID.fromString("4eefa46e-eaf0-4170-8ef4-307e8745f2f7"));
        playerNames.put("DarkkJon", UUID.fromString("e3cf5756-2795-4256-92cd-a1c2284865dc"));
        playerNames.put("Chxzym", UUID.fromString("7f00c7d7-1fe6-4082-aba2-9bce2e1cdb14"));
        playerNames.put("Feu_Ghost", UUID.fromString("9bec323c-8551-4976-b615-66eb78e37ec2"));
        playerNames.put("LloydGamer10", UUID.fromString("651be236-fb71-4591-99a3-bbc52f7a0f68"));
        playerNames.put("14Kacper773549", UUID.fromString("252629a7-6000-4147-b511-600899b8d711"));
        playerNames.put("MiniAstr0naut", UUID.fromString("7cf530de-2457-451a-9a89-5c1e78519bdb"));
        playerNames.put("KnightDemon", UUID.fromString("7b074877-010a-4941-b8c4-d18dd6705fd1"));
        playerNames.put("OlivePrincess69", UUID.fromString("7720722c-dee3-4c04-b3ae-22203176e0bc"));
        playerNames.put("ImaPinHead", UUID.fromString("723a07fb-0ca0-47ce-94c8-7113dd08044f"));
        playerNames.put("FunkyKing01", UUID.fromString("9d47733b-c110-4207-acce-ebe57ab573a0"));
        playerNames.put("D4C_Valentine", UUID.fromString("40eec84f-7f8b-4024-ab73-43adc0891419"));
        playerNames.put("Gyro_Zeppeli", UUID.fromString("d07c2758-de5c-4388-a104-c69c1262e054"));
        playerNames.put("wojtonix", UUID.fromString("da472ff1-040f-4fd6-9d9d-25722fcf6408"));
        playerNames.put("ChaoticRobot_", UUID.fromString("95637d52-928d-48f9-b211-e53a8cd3e7d5"));
        playerNames.put("Tweenwms", UUID.fromString("594c69f7-35ec-4b4c-b521-f8ad907e6bdd"));
        playerNames.put("IStealMuffins", UUID.fromString("09fbefb3-c52c-47ab-8615-67144247252d"));
        playerNames.put("IShootMuffins", UUID.fromString("ef5ff7af-c6d6-440a-a111-2f0932ed0131"));
        playerNames.put("TheChaseyOne", UUID.fromString("8e86263a-2740-4d0f-a83f-afe0e6fd3c3d"));
        playerNames.put("FieldstormDapper", UUID.fromString("4813e816-05b2-438b-8c59-5bfe9d78aa01"));
        playerNames.put("NashorSenpai", UUID.fromString("e7d78d2b-01c8-4e46-ae87-9905d1261847"));
        playerNames.put("DOGaelArts", UUID.fromString("c300afba-ba4b-40e0-82fc-da4ef159a42c"));
        playerNames.put("JacobBoxCEO", UUID.fromString("17e74117-ff67-49c3-821f-0dca6bedfc6d"));
    }

    public static void makeMobBleed(Entity target) {
        if (!(target instanceof LivingEntity LE && FateTypes.hasBloodHunger(LE)) &&
                getMobBleed(target)) {
            int variety = (int) Math.round(Math.random() * 4);
            Block modBlock = ModBlocks.BLOOD_SPLATTER;
            if (MainUtil.hasBlueBlood(target)) {
                modBlock = ModBlocks.BLUE_BLOOD_SPLATTER;
            } else if (MainUtil.hasEnderBlood(target)) {
                modBlock = ModBlocks.ENDER_BLOOD_SPLATTER;
            }

            if (variety != 1) {
                MainUtil.setSplatter(target.level(), target.getOnPos(), (int) Math.floor(Math.random() * 3) - 1, 0,
                        modBlock.defaultBlockState().setValue(ModBlocks.BLOOD_LEVEL,
                                Integer.valueOf((int) Math.round(Math.random() * 3))));
            }
            if (variety != 2) {
                MainUtil.setSplatter(target.level(), target.getOnPos(), (int) Math.floor(Math.random() * 3) - 1, -1,
                        modBlock.defaultBlockState().setValue(ModBlocks.BLOOD_LEVEL,
                                Integer.valueOf((int) Math.round(Math.random() * 3))));
            }
            if (variety != 3) {
                MainUtil.setSplatter(target.level(), target.getOnPos(), (int) Math.floor(Math.random() * 3) - 1, 1,
                        modBlock.defaultBlockState().setValue(ModBlocks.BLOOD_LEVEL,
                                Integer.valueOf((int) Math.round(Math.random() * 3))));
            }
        }
    }

    public static boolean hasBlueBlood(Entity target) {
        if (isWhitelistedBlueBlood(target) || target instanceof Spider || target instanceof Bee
                || target instanceof Butterfly
                || target instanceof Silverfish || target instanceof Squid) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean hasEnderBlood(Entity target) {
        if (isWhitelistedEnderBlood(target) || target instanceof EnderMan || target instanceof Endermite
                || target instanceof EnderDragon) {
            return true;
        } else {
            return false;
        }
    }

    private static boolean containsInvalidValues(double $$0, double $$1, double $$2, float $$3, float $$4) {
        return Double.isNaN($$0) || Double.isNaN($$1) || Double.isNaN($$2) || !Floats.isFinite($$4)
                || !Floats.isFinite($$3);
    }

    private static double clampHorizontal(double $$0) {
        return Mth.clamp($$0, -3.0E7, 3.0E7);
    }

    public static void updateHairColor(Player player, float red, float green, float blue) {
        if (player != null) {
            IPlayerEntity iplayer = ((IPlayerEntity) player);
            iplayer.rdbt$setHairColorX(red);
            iplayer.rdbt$setHairColorY(green);
            iplayer.rdbt$setHairColorZ(blue);
        }
    }

    //this needs to exist because minecraft code decided to write separate data storage functions
    //for bucketable fish instead of hooking to the same one.
    public static CompoundTag saveMobData(CompoundTag tag, IMob mob){
        tag.putBoolean("roundabout.isWorthy", mob.roundabout$isWorthy());
        tag.putBoolean("roundabout.isNaturalStandUser", mob.roundabout$getIsNaturalStandUser());
        tag.putBoolean("roundabout.isBred", mob.roundabout$getIsBred());
        CompoundTag compoundtag = tag.getCompound("roundabout");
        compoundtag.putBoolean("vampire",mob.roundabout$isVampire());
        compoundtag.putBoolean("stolenMemory", mob.rdbt$getStolen());

        tag.put("roundabout",compoundtag);
        return tag;
    }


    public static void loadMobData(CompoundTag tag, IMob mob){
        mob.roundabout$setWorthy(tag.getBoolean("roundabout.isWorthy"));
        mob.roundabout$setIsNaturalStandUser(tag.getBoolean("roundabout.isNaturalStandUser"));
        mob.roundabout$setIsBred(tag.getBoolean("roundabout.isBred"));
        CompoundTag compoundtag = tag.getCompound("roundabout");
        mob.roundabout$setVampire(compoundtag.getBoolean("vampire"));
        if (compoundtag.contains("stolenMemory")) {
            mob.rdbt$setStolen(compoundtag.getBoolean("stolenMemory"));
        }
    }

    public static CompoundTag saveEntityData(CompoundTag tag, IEntityAndData mob){
        tag.putBoolean("canMobGrab",mob.rdbt$returnPickup());
        tag.putInt("inForeignWorld",mob.rdbt$getForeignWorldTicks());
        tag.putByte("nativeToWorld",mob.rdbt$getNativeTo());
        tag.putByte("originWorld",mob.rdbt$getOriginWorld());
        if (mob.rdbt$getNativeCopy() != null){
            tag.putUUID("nativeToWorldCopy",mob.rdbt$getNativeCopy());
        }
        return tag;
    }


    public static void loadEntityData(CompoundTag tag, IEntityAndData mob){
        if (tag.contains("canMobGrab")) {
            mob.rdbt$setReturnPickup(tag.getBoolean("canMobGrab"));
        } if (tag.contains("inForeignWorld")) {
            mob.rdbt$setForeignWorldTicks(tag.getInt("inForeignWorld"));
        } if (tag.contains("nativeToWorld")) {
            mob.rdbt$setNativeTo(tag.getByte("nativeToWorld"));
        } if (tag.hasUUID("nativeToWorldCopy")) {
            mob.rdbt$setNativeCopy(tag.getUUID("nativeToWorldCopy"));
        } if (tag.hasUUID("originWorld")) {
            mob.rdbt$setOriginWorld(tag.getByte("originWorld"));
        }
    }

    public static void loadLivingData(CompoundTag tag, StandUser mob, LivingEntity living){
        if (tag.contains("roundabout.StandDisc", 10)) {
            CompoundTag compoundtag = tag.getCompound("roundabout.StandDisc");
            ItemStack itemstack = ItemStack.of(compoundtag);
            if (!itemstack.isEmpty() && itemstack.getItem() instanceof StandDiscItem SD) {
                mob.roundabout$setStandDisc(itemstack);
                MainUtil.extractDiscData((living), SD, itemstack);
            }
        }
        if (tag.contains("roundabout.StandRejectionDisc", 10)) {
            CompoundTag compoundtag = tag.getCompound("roundabout.StandRejectionDisc");
            ItemStack itemstack = ItemStack.of(compoundtag);
            if (!itemstack.isEmpty() && itemstack.getItem() instanceof StandDiscItem SD) {
                mob.roundabout$setRejectionStandDisc(itemstack);
                SD.generateStandPowerRejection(living);
            }
        }

        CompoundTag compoundtag = tag.getCompound("roundabout");
        mob.roundabout$setBubbleEncased(compoundtag.getByte("bubbleEncased"));
        mob.roundabout$setHeat(compoundtag.getByte("heat"));
        mob.roundabout$setBalloonLevel(compoundtag.getByte("balloonLevel"));
        mob.roundabout$setBalloonFloating(compoundtag.getBoolean("balloonFloat"));
        mob.roundabout$setPressure(compoundtag.getInt("pressure"));
        if (compoundtag.contains("sealedTicks")) {
            mob.roundabout$setSealedTicksAgnostic(compoundtag.getInt("sealedTicks"));
        }
        if (compoundtag.contains("fleshBud")) {
            mob.rdbt$setFleshBud(compoundtag.getUUID("fleshBud"));
        }

        mob.rdbt$setExperienceTaken(compoundtag.getBoolean("expTaken"));
        StandPowers powers = mob.roundabout$getStandPowers();
        if (tag.hasUUID("GEActiveImbueId") && powers instanceof PowersGoldExperience gePowers) {
            gePowers.setActiveImbuedItemId(tag.getUUID("GEActiveImbueId"));
        }
        List<CooldownInstance> CDCopy = new ArrayList<>(mob.rdbt$getPowerCooldowns()) {
        };
        if (!CDCopy.isEmpty()) {
            for (byte i = 0; i < CDCopy.size(); i++) {
                CooldownInstance instance = CDCopy.get(i);
                if (compoundtag.contains("cooldown_" + i)) {
                    instance.time = compoundtag.getInt("cooldown_" + i);
                    instance.maxTime = compoundtag.getInt("cooldown_" + i + "_max");
                }
            }
        }
    }
    public static CompoundTag saveLivingData(CompoundTag tag, StandUser mob, LivingEntity liv){
        if (!mob.roundabout$getStandDisc().isEmpty() || tag.contains("roundabout.StandDisc", 10)) {
            ItemStack discy = mob.roundabout$getStandDisc();
            CompoundTag compoundtag = new CompoundTag();
            tag.put("roundabout.StandDisc",
                    MainUtil.saveToDiscData(liv, discy).save(compoundtag));
        }
        if ((mob.roundabout$getRejectionStandDisc() != null && !mob.roundabout$getRejectionStandDisc().isEmpty())
                || tag.contains("roundabout.StandRejectionDisc", 10)) {
            CompoundTag compoundtag = new CompoundTag();
            if (mob.roundabout$getRejectionStandDisc() == null) {
                mob.roundabout$setRejectionStandDisc(ItemStack.EMPTY);
            }
            tag.put("roundabout.StandRejectionDisc", mob.roundabout$getRejectionStandDisc().save(compoundtag));
        }

        CompoundTag compoundtag = tag.getCompound("roundabout");
        compoundtag.putByte("bubbleEncased", mob.roundabout$getBubbleEncased());
        compoundtag.putInt("heat", mob.roundabout$getHeat());
        compoundtag.putInt("balloonLevel", mob.roundabout$getBalloonLevel());
        compoundtag.putBoolean("balloonFloating", mob.roundabout$getBalloonFloating());
        compoundtag.putInt("pressure", mob.roundabout$getPressure());
        compoundtag.putBoolean("expTaken", mob.rdbt$getExperienceTaken());

        if (mob.rdbt$getFleshBud() != null) {
            compoundtag.putUUID("fleshBud", mob.rdbt$getFleshBud());
        } else {
            if (compoundtag.contains("fleshBud")) {
                compoundtag.remove("fleshBud");
            }
        }

        StandPowers powers = mob.roundabout$getStandPowers();
        if (powers instanceof PowersGoldExperience gePowers) {
            UUID activeId = gePowers.getActiveImbuedItemId();
            if (activeId != null) {
                tag.putUUID("GEActiveImbueId", activeId);
            }
        }
        List<CooldownInstance> CDCopy = new ArrayList<>(mob.rdbt$getPowerCooldowns()) {
        };
        if (!CDCopy.isEmpty()) {
            for (byte i = 0; i < CDCopy.size(); i++) {
                CooldownInstance ci = CDCopy.get(i);
                compoundtag.putInt("cooldown_" + i, ci.time);
                compoundtag.putInt("cooldown_" + i + "_max", ci.maxTime);
            }
        }
        compoundtag.putInt("sealedTicks", mob.roundabout$getSealedTicks());

        tag.put("roundabout", compoundtag);

        return tag;
    }


    public static void updateNailColor(Player player, float red, float green, float blue) {
        if (player != null) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersTusk PT) {
                PT.setNailColor(red, green, blue);
                PT.saveDiscAndSync();
            }
        }
    }

    private static double clampVertical(double $$0) {
        return Mth.clamp($$0, -2.0E7, 2.0E7);
    }

    public static void handleMovePilot(double getX, double getY, double getZ, float getYRot, float getXRot,
            Player player, int entityInt,
            double velocityX, double velocityY, double velocityZ) {
        if (player == null) return;
        Entity entity = player.level().getEntity(entityInt);
        if (!player.level().isClientSide
                && ((StandUser) player).roundabout$getStandPowers() instanceof PowersCMoon cmoon
                && cmoon.isPiloting() && entity instanceof CMoonEntity stand
                && cmoon.getPilotingStand() == stand
                && stand.pilotGravity().rejectMovement(stand, new Vec3(getX, getY, getZ))) {
            Network.pilotGravity(stand);
            return;
        }
        StandPowers powers = ((StandUser)player).roundabout$getStandPowers();
        if (entity instanceof WhitesnakeEntity whitesnake && whitesnake.isForceInserting()) return;
        if (!(powers instanceof PowersManhattanTransfer pmt && entity instanceof ManhattanTransferEntity)) {
            if (!powers.isPiloting() || entity == null || entity != powers.getPilotingStand()) {
                return;
            }
        }
        if (entity != null) {
            if (containsInvalidValues(getX, getY, getZ, getYRot, getXRot)
                    || !Double.isFinite(velocityX) || !Double.isFinite(velocityY) || !Double.isFinite(velocityZ)) {
            } else {
                if (entity != player) {
                    ServerLevel serverlevel = (ServerLevel) player.level();
                    double d0 = entity.getX();
                    double d1 = entity.getY();
                    double d2 = entity.getZ();
                    double d3 = clampHorizontal(getX);
                    double d4 = clampVertical(getY);
                    double d5 = clampHorizontal(getZ);
                    float f = Mth.wrapDegrees(getYRot);
                    float f1 = Mth.wrapDegrees(getXRot);

                    boolean flag = serverlevel.noCollision(entity, entity.getBoundingBox().deflate(0.0625D));
                    boolean flag1 = entity.verticalCollisionBelow;
                    if (entity instanceof LivingEntity) {
                        LivingEntity livingentity = (LivingEntity) entity;
                        if (livingentity.onClimbable()) {
                            livingentity.resetFallDistance();
                        }
                    }

                    entity.absMoveTo(d3, d4, d5, f, f1);
                    entity.moveTo(d3, d4, d5, f, f1);
                    if (entity instanceof WhitesnakeEntity whitesnake && whitesnake.isControlModeActive()) {
                        whitesnake.setDeltaMovement(velocityX, velocityY, velocityZ);
                        whitesnake.setYHeadRot(f);
                    }
                }

            }
        }
    }

    public static boolean canCauseRejection(Entity ent) {
        if (ent instanceof Mob ME) {
            if (!(ME instanceof WitherBoss) && !(ME instanceof EnderDragon) && !(ME instanceof Warden)) {
                if (((StandUser) ME).roundabout$getStandDisc().isEmpty() && !(ent instanceof StrayCatEntity) && !(ent instanceof GELifeform)) {
                    return true;
                }
            }
        } else if (ent instanceof Player PE) {
            if (PE.experienceLevel < ClientNetworking.getAppropriateConfig().itemSettings.levelsToGetStand
                    && ((StandUser) PE).roundabout$getStandDisc().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static boolean canGrantStand(Entity ent) {
        if (ent instanceof Mob ME) {
            if (!(ME instanceof StandEntity) && !(ME instanceof StrayCatEntity) && !(ME instanceof FallenMob) && !(ME instanceof GELifeform)) {
                if (((StandUser) ME).roundabout$getStandDisc().isEmpty()) {
                    return ((IMob) ME).roundabout$isWorthy();
                }
            }
        } else if (ent instanceof Player PL) {
            if (ClientNetworking.getAppropriateConfig().itemSettings.canAwakenOtherPlayersWithArrows) {
                if (((StandUser) PL).roundabout$getStandDisc().isEmpty()) {
                    return PL.experienceLevel >= ClientNetworking.getAppropriateConfig().itemSettings.levelsToGetStand;
                }
            }
        }
        return false;
    }

    public static float gasDamageMultiplier() {
        return (float) (0.81F * (ClientNetworking.getAppropriateConfig().itemSettings.gasolineExplosionDamage * 0.01));
    }

    public static void makeBleed(Entity entity, int level, int ticks, Entity source) {
        if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.disableBleedingAndBloodSplatters) {
            return;
        }
        if (getMobBleed(entity)) {

            // Bleed now removes strength but only on apply
            if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.bleedRemovesStrength) {
                ((LivingEntity) entity).removeEffect(MobEffects.DAMAGE_BOOST);
            }

            if (!hasEnderBlood(entity) && !hasBlueBlood(entity)) {
                // Bleeding activates stone masks
                if (source != null && isWearingEitherStoneMask(source) && source.distanceTo(entity) < 5) {
                    activateStoneMask(source);
                } else if (isWearingStoneMask(entity)) {
                    activateStoneMask(entity);
                }

            }

            ((StandUser) entity).roundabout$setBleedLevel(level);
            ((LivingEntity) entity).addEffect(new MobEffectInstance(ModEffects.BLEED, ticks, level), source);
        }
    }

    /** Imported Chrosu fruit TP code for ender blood */
    public static void randomChorusTeleport(LivingEntity entity) {
        Level $$1 = entity.level();
        if (!$$1.isClientSide) {
            double $$4 = entity.getX();
            double $$5 = entity.getY();
            double $$6 = entity.getZ();

            for (int $$7 = 0; $$7 < 16; $$7++) {
                double $$8 = entity.getX() + (entity.getRandom().nextDouble() - 0.5) * 16.0;
                double $$9 = Mth.clamp(
                        entity.getY() + (double) (entity.getRandom().nextInt(16) - 8),
                        (double) $$1.getMinBuildHeight(),
                        (double) ($$1.getMinBuildHeight() + ((ServerLevel) $$1).getLogicalHeight() - 1));
                double $$10 = entity.getZ() + (entity.getRandom().nextDouble() - 0.5) * 16.0;
                if (entity.isPassenger()) {
                    entity.stopRiding();
                }

                Vec3 $$11 = entity.position();
                if (randomTeleport(entity, $$8, $$9, $$10, true)) {
                    entity.hurtMarked = true;
                    entity.hasImpulse = true;
                    $$1.gameEvent(GameEvent.TELEPORT, $$11, GameEvent.Context.of(entity));
                    SoundEvent $$12 = entity instanceof Fox ? SoundEvents.FOX_TELEPORT
                            : SoundEvents.CHORUS_FRUIT_TELEPORT;
                    $$1.playSound(null, $$4, $$5, $$6, $$12, SoundSource.PLAYERS, 1.0F, 1.0F);
                    entity.playSound($$12, 1.0F, 1.0F);
                    break;
                }
            }
        }
    }

    public static boolean randomTeleport(LivingEntity ent, double $$0, double $$1, double $$2, boolean $$3) {
        double $$4 = ent.getX();
        double $$5 = ent.getY();
        double $$6 = ent.getZ();
        double $$7 = $$1;
        boolean $$8 = false;
        BlockPos $$9 = BlockPos.containing($$0, $$1, $$2);
        Level $$10 = ent.level();
        if ($$10.hasChunkAt($$9)) {
            boolean $$11 = false;

            while (!$$11 && $$9.getY() > $$10.getMinBuildHeight()) {
                BlockPos $$12 = $$9.below();
                BlockState $$13 = $$10.getBlockState($$12);
                if ($$13.blocksMotion()) {
                    $$11 = true;
                } else {
                    $$7--;
                    $$9 = $$12;
                }
            }

            if ($$11) {
                ent.teleportTo($$0, $$7, $$2);
                if (ent instanceof Player) {
                    ((IEntityAndData) ent).roundabout$setQVec2Params(new Vec3($$0, $$7, $$2));
                }
                if ($$10.noCollision(ent) && !$$10.containsAnyLiquid(ent.getBoundingBox())) {
                    $$8 = true;
                }
            }
        }

        if (!$$8) {
            ent.teleportTo($$4, $$5, $$6);
            if (ent instanceof Player) {
                ((IEntityAndData) ent).roundabout$setQVec2Params(new Vec3($$0, $$7, $$2));
            }
            return false;
        } else {
            if ($$3) {
                $$10.broadcastEntityEvent(ent, (byte) 46);
            }

            if (ent instanceof PathfinderMob) {
                ((PathfinderMob) ent).getNavigation().stop();
            }

            return true;
        }
    }

    public static List<Entity> genHitbox(Level level, double startX, double startY, double startZ, double radiusX,
            double radiusY, double radiusZ) {
        double k = Mth.floor(startX - radiusX);
        double l = Mth.floor(startX + radiusX);
        double r = (startY - radiusY);
        double s = (startY + radiusY);
        double t = (startZ - radiusZ);
        double u = (startZ + radiusZ);
        return level.getEntities(null, new AABB(k, r, t, l, s, u));
    }

    public static List<Entity> hitbox(List<Entity> entities) {

        List<Entity> hitEntities = new ArrayList<>(entities) {
        };
        for (Entity value : entities) {
            if (!value.showVehicleHealth() || value.isInvulnerable() || !value.isAlive()
                    || value instanceof StandEntity) {
                hitEntities.remove(value);
            }
        }
        return hitEntities;
    }

    public static List<Entity> hitboxGas(List<Entity> entities) {

        List<Entity> hitEntities = new ArrayList<>(entities) {
        };
        for (Entity value : entities) {
            if ((!value.showVehicleHealth() && !(value instanceof GasolineCanEntity)) || value.isInvulnerable()
                    || !value.isAlive()) {
                hitEntities.remove(value);
            }
        }
        return hitEntities;
    }

    public static float wrapRadians(float radians) {
        radians *= Mth.RAD_TO_DEG;
        float f = radians % 360.0f;
        if (f >= 180.0f) {
            f -= 360.0f;
        }
        if (f < -180.0f) {
            f += 360.0f;
        }
        return (f * Mth.DEG_TO_RAD);
    }

    public static Vec3 getMoveRelative(float $$0, Vec3 $$1, Entity ett) {
        return getInputVector($$1, $$0, ett.getYRot());
    }

    private static Vec3 getInputVector(Vec3 $$0, float $$1, float $$2) {
        double $$3 = $$0.lengthSqr();
        if ($$3 < 1.0E-7) {
            return Vec3.ZERO;
        } else {
            Vec3 $$4 = ($$3 > 1.0 ? $$0.normalize() : $$0).scale((double) $$1);
            float $$5 = Mth.sin($$2 * (float) (Math.PI / 180.0));
            float $$6 = Mth.cos($$2 * (float) (Math.PI / 180.0));
            return new Vec3($$4.x * (double) $$6 - $$4.z * (double) $$5, $$4.y,
                    $$4.z * (double) $$6 + $$4.x * (double) $$5);
        }
    }

    public static double fixAngle(float angle) {
        return (Math.abs(angle) % 360);
    }

    public static void slowTarget(Entity e, float p) {
        e.hurtMarked = true;
        e.setDeltaMovement(e.getDeltaMovement().scale(p));
        e.hasImpulse = true;
    }

    public static void takeDeterminedKnockbackWithY(Entity user, Entity target, float knockbackStrength) {
        float xRot;
        if (!target.onGround()) {
            xRot = user.getXRot();
        } else {
            xRot = -15;
        }
        takeKnockbackWithY(target, knockbackStrength,
                Mth.sin(user.getYRot() * ((float) Math.PI / 180)),
                Mth.sin(xRot * ((float) Math.PI / 180)),
                -Mth.cos(user.getYRot() * ((float) Math.PI / 180)));

    }

    public static boolean inWater(BlockState state) {
        if (state.is(Blocks.WATER)) {
            return true;
        }
        return false;
    }

    public static boolean isDangerous(Level level, BlockPos pos, BlockState state, boolean isStrider) {
        if (state.is(Blocks.COBWEB)
                || (state.is(Blocks.FIRE) && !isStrider)
                || (state.is(Blocks.SOUL_FIRE) && !isStrider)
                || state.is(Blocks.CACTUS)
                || state.is(ModBlocks.BARBED_WIRE)
                || state.is(ModBlocks.STICKY_ICE)
                || state.is(ModBlocks.ICE_SPIKE)
                || state.is(ModBlocks.STAND_FIRE)
                || state.is(ModBlocks.COLD_AIR)
                || state.is(ModBlocks.BARBED_WIRE_BUNDLE)
                || state.is(Blocks.SWEET_BERRY_BUSH)
                || (level.getFluidState(pos).is(FluidTags.LAVA)) && !isStrider) {
            return true;

        }
        return false;
    }

    public static float getNetheriteMultiplier(Entity entity) {
        if (entity instanceof Player pl) {
            float resistance = (float) pl
                    .getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);

            if (resistance <= 0) {
                return 1;
            }

            return 1.0F / (1.0F - resistance);
        }
        return 1;
    }

    public static void takeKnockback(Entity entity, double strength, double x, double y, double z) {

        if (entity instanceof LivingEntity && (strength
                * (float) (1.0 - ((LivingEntity) entity).getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
            return;
        }

        if (MainUtil.isKnockbackImmune(entity)) {
            return;
        }
        takeUnresistableKnockback(entity, strength, x, y, z);
    }

    public static void takeKnockbackWithY(Entity entity, double strength, double x, double y, double z) {

        if (entity instanceof LivingEntity && (strength
                * (float) (1.0 - ((LivingEntity) entity).getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
            return;
        }

        if (MainUtil.isKnockbackImmune(entity)) {
            return;
        }

        takeUnresistableKnockbackWithY(entity, strength, x, y, z);
    }

    public static void takeNoKnockback(Entity entity) {
        entity.hurtMarked = true;
        entity.setDeltaMovement(0,
                0,
                0);
        entity.hasImpulse = true;
    }

    public static void takeUnresistableKnockback(Entity entity, double strength, double x, double y, double z) {
        entity.hurtMarked = true;
        Vec3 vec3d2 = new Vec3(x, y, z).normalize().scale(strength);
        entity.setDeltaMovement(-vec3d2.x,
                0.4F,
                -vec3d2.z);
        entity.hasImpulse = true;
    }

    public static void takeUnresistableKnockbackWithY(Entity entity, double strength, double x, double y, double z) {
        entity.hurtMarked = true;

        Vec3 vec3d2 = new Vec3(x, y, z).normalize().scale(strength);
        entity.setDeltaMovement(-vec3d2.x,
                -vec3d2.y,
                -vec3d2.z);
        entity.hasImpulse = true;
    }

    public static void takeLiteralUnresistableKnockbackWithY(Entity entity, double x, double y, double z) {
        entity.hurtMarked = true;
        entity.setDeltaMovement(x,
                y,
                z);
        entity.hasImpulse = true;
    }

    public static void takeUnresistableKnockbackWithYBias2(Entity entity, double strength, double x, double y, double z,
            float yBias, float yscalp) {
        entity.hurtMarked = true;
        Vec3 vec3d2 = new Vec3(x, y, z).normalize().scale(strength);
        Vec3 vec3d3 = vec3d2.multiply(yBias, 1 - yscalp, yBias);
        entity.setDeltaMovement(-vec3d3.x,
                -vec3d3.y,
                -vec3d3.z);
        entity.hasImpulse = true;
    }

    public static void takeUnresistableKnockbackWithYBias(Entity entity, double strength, double x, double y, double z,
            float yBias) {
        entity.hurtMarked = true;
        Vec3 vec3d2 = new Vec3(x, y, z).normalize().scale(strength);
        Vec3 vec3d3 = vec3d2.multiply(yBias, 1, yBias);
        entity.setDeltaMovement(-vec3d3.x,
                -vec3d3.y,
                -vec3d3.z);
        entity.hasImpulse = true;
    }

    public static void takeUnresistableKnockbackWithY2(Entity entity, double x, double y, double z) {
        entity.hurtMarked = true;
        entity.setDeltaMovement(x,
                y,
                z);
        entity.hasImpulse = true;
    }

    public static void ejectInFront(StandEntity stand) {
        if (stand.getFirstPassenger() != null) {
            Entity entity = stand.getFirstPassenger();
            stand.ejectPassengers();
            LivingEntity user = stand.getUser();
            if (user != null && !user.isRemoved()) {
                if (entity.level().dimensionTypeId() == user.level().dimensionTypeId()) {
                    if (user.position().distanceTo(entity.position()) < 50) {
                        if (entity instanceof Player ent) {
                            ((IEntityAndData) ent)
                                    .roundabout$setQVec2Params(new Vec3(user.getX(), user.getY(), user.getZ()));
                        } else {
                            entity.dismountTo(user.getX(), user.getY(), user.getZ());
                        }
                    }
                }
            }
        }
    }

    public static void knockback(Entity entity, double d, double e, double f) {
        if (entity instanceof LivingEntity le
                && (d * (1.0 - le.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
            return;
        }
        if (MainUtil.isKnockbackImmune(entity)) {
            return;
        }

        entity.hasImpulse = true;
        Vec3 vec3 = entity.getDeltaMovement();
        Vec3 vec32 = new Vec3(e, 0.0, f).normalize().scale(d);
        entity.setDeltaMovement(vec3.x / 2.0 - vec32.x, entity.onGround() ? Math.min(0.4, vec3.y / 2.0 + d) : vec3.y,
                vec3.z / 2.0 - vec32.z);
        entity.hurtMarked = true;
    }

    public static void knockbackWithoutBumpUp(Entity entity, double d, double e, double f) {
        if (entity instanceof LivingEntity le
                && (d * (1.0 - le.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
            return;
        }
        if (MainUtil.isKnockbackImmune(entity)) {
            return;
        }
        entity.hasImpulse = true;
        Vec3 vec3 = entity.getDeltaMovement();
        Vec3 vec32 = new Vec3(e, 0.0, f).normalize().scale(d);
        entity.setDeltaMovement(vec3.x / 2.0 - vec32.x, vec3.y, vec3.z / 2.0 - vec32.z);
        entity.hurtMarked = true;
    }

    public static double lengthdir_x(double length, double angle) {
        return length * (Math.cos(toRadians(angle))) * -1;
    }

    public static double lengthdir_z(double length, double angle) {
        return length * (Math.sin(toRadians(angle)));
    }

    public static double toRadians(double angle) {
        return angle * (Math.PI / 180);
    }

    public static double cheapDistanceTo(double x, double y, double z, double x2, double y2, double z2) {
        double mdist = 0;
        double cdist = Math.abs(x - x2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        cdist = Math.abs(y - y2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        cdist = Math.abs(z - z2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        return mdist;
    }

    public static double timeStopDistanceTo(double x, double y, double z, double x2, double y2, double z2) {
        if (ClientNetworking.getAppropriateConfig() != null
                && ClientNetworking.getAppropriateConfig().timeStopSettings != null
                && ClientNetworking.getAppropriateConfig().timeStopSettings.usePreciseMath) {
            return new Vec3(x, y, z).distanceTo(new Vec3(x2, y2, z2));
        }
        return cheapDistanceTo(x, y, z, x2, y2, z2);
    }

    public static double cheapDistanceTo2(double x, double z, double x2, double z2) {
        double mdist = 0;
        double cdist = Math.abs(x - x2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        cdist = Math.abs(z - z2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        return mdist;
    }

    public static int cheapDistanceTo2(int x, int z, int x2, int z2) {
        int mdist = 0;
        int cdist = Math.abs(x - x2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        cdist = Math.abs(z - z2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        return mdist;
    }

    public static double cheapDistanceTo(int x, int y, int z, int x2, int y2, int z2) {
        double mdist = 0;
        double cdist = Math.abs(x - x2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        cdist = Math.abs(y - y2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        cdist = Math.abs(z - z2);
        if (cdist > mdist) {
            mdist = cdist;
        }
        return mdist;
    }

    public static double cheapDistanceTo3d(double x, double y, double z, double x2, double y2, double z2){
        double mdist = 0;
        double cdist = Math.abs(x-x2);
        if (cdist > mdist){mdist=cdist;}
        cdist = Math.abs(y-y2);
        if (cdist > mdist){mdist=cdist;}
        cdist = Math.abs(z-z2);
        if (cdist > mdist){mdist=cdist;}
        return mdist;
    }

    public static boolean isPlayerNearby(Vec3 pos, Level level, double range, int exemptID) {
        if (level instanceof ServerLevel) {
            ServerLevel serverWorld = ((ServerLevel) level);
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = serverWorld.players().get(j);

                if (serverPlayerEntity.level() != serverWorld) {
                    continue;
                }

                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (serverPlayerEntity.getId() != exemptID && blockPos.closerToCenterThan(pos, range)) {
                    return true;
                }
            }
        }
        return false;
    }

    // Claim check that checks for interactions specifically

    public static boolean canInteractWithBlock(Entity player, BlockPos pos) {
        /*if (!ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims
                || !MainUtil.getIsGamemodeApproriateForGrief(player)) {
            return true;
        }
        return player.level().mayInteract(player, pos);*/

        if (player instanceof Player PL && !(MainUtil.getIsGamemodeApproriateForGrief(PL) && player.level().mayInteract(PL, pos))) {
            return  false;
        }

        return player.level() instanceof ServerLevel SL && ClaimsCheck.canInteractBlock(SL, player, pos);
    }

    /**
     * quick way to check for claims in case someone doesnt want to make the ServerLevel check
     */
    public static boolean canBreakOnClaim(Entity ent, BlockPos pos) {
        if (ent instanceof Player PL && !(MainUtil.getIsGamemodeApproriateForGrief(PL) && ent.level().mayInteract(PL, pos))) {
            return  false;
        }

        return (ent.level() instanceof ServerLevel SL && ClaimsCheck.canBreakBlock(SL, ent, pos));
    }


    // this method seens to work for some abiliteis
    // and I cannot comphreend it enough to change to the ClaimsCheck variant

    // Couldn't find better wording but this tests if you're on claimed land that
    // isn't yours
    // It doesn't need the block hit to be on a claim
    public static boolean canPlaceOnClaimOb(Player player, BlockHitResult blockHit) {
        // Seems counterintuitive but most abilities have their own ways of handling
        // this, so I'll just make it return True.

        if (!ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims
                || !MainUtil.getIsGamemodeApproriateForGrief(player)) {
            return true;

        }
        boolean isLiquid = (!player.level().getBlockState(blockHit.getBlockPos()).isSolid()
                && !player.level().getBlockState(blockHit.getBlockPos()).isAir());
        BlockState replace = player.level().getBlockState(blockHit.getBlockPos());
        // Always correct, but for some reason I need to put it as a conditional
        if (Blocks.BARRIER.asItem() instanceof BlockItem barrier) {
            barrier.place(
                    new BlockPlaceContext(player, player.getUsedItemHand(), barrier.getDefaultInstance(), blockHit));
            BlockPos placedBPos = blockHit.getBlockPos().relative(blockHit.getDirection());
            player.level().destroyBlock(placedBPos, false, player);
            if (!player.level().getBlockState(placedBPos).isAir()) {
                player.level().removeBlock(placedBPos, false);
                if (isLiquid) {
                    player.level().setBlock(blockHit.getBlockPos(), replace, 0);
                }
                return false;
            }
            if (isLiquid) {
                player.level().setBlock(blockHit.getBlockPos(), replace, 0);
            }
        }
        return true;
    }

    //Obtainment is for collecting blocks from the ground
    public static boolean canPlaceOnClaimOb(Player player, BlockPos pos) {
        return getIsGamemodeApproriateForObtainment(player) &&
                player.level() instanceof ServerLevel SL && ClaimsCheck.canPlaceBlock(SL, player, pos);
                //!ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims;
    }
    public static boolean canPlaceOnClaim(Player player, BlockPos pos) {
        return getIsGamemodeApproriateForGrief(player) &&
                player.level() instanceof ServerLevel SL && ClaimsCheck.canPlaceBlock(SL, player, pos);
        //!ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims;
    }
    public static boolean canPlaceOnClaimLoose(Player player, BlockPos pos) {
        return player.level() instanceof ServerLevel SL && ClaimsCheck.canPlaceBlock(SL, player, pos);
        //!ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims;
    }

    // a check that simplifies a whole lot of different checks into 1 check
    @Deprecated
    public static boolean canGriefBlockAt(Player player, BlockPos pos) {
        if (!MainUtil.getIsGamemodeApproriateForGrief(player)) {
            return false;
        }
        if (!MainUtil.canInteractWithBlock(player, pos)) {
            return false;
        }
        Level level = player.level();
        BlockPos claimTestPos = (level.getBlockState(pos).canBeReplaced()
                && !level.getBlockState(pos.below()).canBeReplaced())
                ? pos.below()
                : pos;
        if (!MainUtil.canPlaceOnClaimOb(player, claimTestPos)) {
            return false;
        }
        return true;
    }

    public static void gasExplode(BlockState blk, ServerLevel level, BlockPos blkPos, int iteration, int hitRadius,
            int blockRadius, float power) {
        if (!level.isClientSide) {
            level.sendParticles(ParticleTypes.LAVA, blkPos.getX() + 0.5, blkPos.getY(), blkPos.getZ() + 0.5,
                    2, 0.0, 0.0, 0.0, 0.4);
            if (iteration == 0) {
                SoundEvent $$6 = ModSounds.GASOLINE_EXPLOSION_EVENT;
                level.playSound(null, blkPos, $$6, SoundSource.BLOCKS, 10F, 1F);
                level.sendParticles(ParticleTypes.EXPLOSION, blkPos.getX() + 0.5F, blkPos.getY() + 0.5F,
                        blkPos.getZ() + 0.5F,
                        1, 0.1, 0.1, 0.1, 0.2);
            }

            List<Entity> entities = MainUtil.hitboxGas(MainUtil.genHitbox(level, blkPos.getX(), blkPos.getY(),
                    blkPos.getZ(), hitRadius, hitRadius + 1, hitRadius));
            if (!entities.isEmpty()) {
                DamageSource $$5 = ModDamageTypes.of(level, ModDamageTypes.GASOLINE_EXPLOSION);
                for (Entity value : entities) {
                    if (value instanceof GasolineCanEntity) {
                        value.remove(Entity.RemovalReason.DISCARDED);
                        gasExplode(null, level, value.getOnPos(), iteration + 1, 1, blockRadius, power);
                        break;
                    }
                    if (!value.fireImmune()) {
                        value.setSecondsOnFire(15);
                        float np = power;
                        if (value instanceof LivingEntity) {
                            ((StandUser) value).roundabout$setGasolineTime(-1);
                            if (value instanceof Player || value instanceof CloneEntity) {
                                np *= 0.31F;
                            }
                            int f = EnchantmentHelper.getEnchantmentLevel(Enchantments.FIRE_PROTECTION,
                                    (LivingEntity) value);
                            np = (float) (np * (1 - (f * 0.045)));
                        }
                        if (value instanceof LivingEntity
                                && ((LivingEntity) value).hasEffect(MobEffects.FIRE_RESISTANCE)) {
                            MobEffectInstance instance = ((LivingEntity) value).getEffect(MobEffects.FIRE_RESISTANCE);
                            ((LivingEntity) value).removeEffect(MobEffects.FIRE_RESISTANCE);
                            np *= 1.1f;
                            value.hurt($$5, np);
                            ((LivingEntity) value).addEffect(instance);
                        } else {
                            np *= 1.1f;
                            value.hurt($$5, np);
                        }
                    }
                }
            }
        }

        if (blk != null) {
            level.removeBlock(blkPos, false);
        }

        Set<BlockPos> gasList = Sets.newHashSet();
        if (!level.isClientSide && iteration < 8) {
            for (int x = -blockRadius; x < blockRadius; x++) {
                for (int y = -blockRadius; y < blockRadius; y++) {
                    for (int z = -blockRadius; z < blockRadius; z++) {
                        BlockPos blkPo2 = new BlockPos(blkPos.getX() + x, blkPos.getY() + y, blkPos.getZ() + z);
                        BlockState state = level.getBlockState(blkPo2);
                        Block block = state.getBlock();

                        if (block instanceof GasolineBlock) {
                            boolean ignited = state.getValue(GasolineBlock.IGNITED);
                            if (!ignited) {
                                state = state.setValue(GasolineBlock.IGNITED, Boolean.valueOf(true));
                                level.setBlock(blkPo2, state, 1);
                                gasList.add(blkPo2);
                            }
                        }
                    }
                }
            }
            if (!gasList.isEmpty()) {
                for (BlockPos gasPuddle : gasList) {
                    BlockState state = level.getBlockState(gasPuddle);
                    gasExplode(state, level, gasPuddle, iteration + 1, hitRadius, blockRadius, power);
                }
            }
        }

    }

    /** For new Locacaca mechanics and rendering */
    public static LivingEntity getStoneTarget(Level $$0, LivingEntity $$1) {
        List<Entity> entities = MainUtil.hitbox(MainUtil.genHitbox($$0, $$1.getX(), $$1.getY(),
                $$1.getZ(), 5, 5, 5));
        double maxDistance = 5;
        LivingEntity target = null;
        if (!entities.isEmpty()) {
            for (Entity value : entities) {
                if (value instanceof LivingEntity && value.getUUID() != $$1.getUUID() && !(value instanceof StandEntity)
                        && !((PowerTypes.isExistentiallyElsewhere($$1) || PowerTypes.isExistentiallyElsewhere(value))
                                &&
                                !PowerTypes.isExistentiallyElsewhereTogether($$1, value))
                        && !(value instanceof FallenMob)
                        && !(value instanceof D4CCloneEntity)
                        && (HeatUtil.getHeat(value) == 0)
                        && (MainUtil.isActuallyALivingEntityNoCap(value))) {
                    double distance = value.position().distanceTo($$1.position());
                    if (distance <= maxDistance && ((StandUser) value).roundabout$getLocacacaCurse() < 0) {
                        target = (LivingEntity) value;
                        maxDistance = distance;
                    }
                }
            }
        }

        return target;
    }

    public static Entity getTargetEntity(LivingEntity User, float distance) {
        return getTargetEntity(User, distance, 25);
    }

    public static Entity getTargetEntity(LivingEntity User, float distance, int angle) {
        /* First, attempts to hit what you are looking at */
        getDistanceOut(User, distance, false);
        Entity targetEntity = rayCastEntity(User, distance);
        /*
         * If that fails, attempts to hit the nearest entity in a spherical radius in
         * front of you
         */
        if (targetEntity == null) {
            float halfReach = (float) (distance * 0.5);
            Vec3 pointVec = DamageHandler.getRayPoint(User, halfReach);
            targetEntity = AttackHitboxNear(User, GrabHitbox(User, DamageHandler.genHitbox(User, pointVec.x, pointVec.y,
                    pointVec.z, halfReach, halfReach, halfReach), distance, angle), distance);
        }

        if (targetEntity instanceof EnderDragonPart EDP) {
            targetEntity = EDP.parentMob;
        }
        if (PowerTypes.isInADifferentExistenceNoTE(User, targetEntity)) {
            targetEntity = null;
        }
        return targetEntity;
    }

    public static float getDistanceOut(LivingEntity entity, float range, boolean offset) {
        float distanceFront = getRayDistance(entity, range);
        if (offset) {
            Entity targetEntity = rayCastEntity(entity, range);
            if (targetEntity != null && targetEntity.distanceTo(entity) < distanceFront) {
                distanceFront = targetEntity.distanceTo(entity);
            }
            distanceFront -= 1;
            distanceFront = Math.max(Math.min(distanceFront, 1.7F), 0.4F);
        }
        return distanceFront;
    }

    public static float getRayDistance(LivingEntity entity, float range) {
        Vec3 vec3d = entity.getEyePosition(0);
        Vec3 vec3d2 = entity.getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        HitResult blockHit = entity.level()
                .clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
        if (blockHit.getType() != HitResult.Type.MISS) {
            return Mth.sqrt((float) entity.distanceToSqr(blockHit.getLocation()));
        }
        return range;
    }

    public static boolean isThrownBlockItem(Item item) {
        if (item instanceof BlockItem) {
            Block blk = ((BlockItem) item).getBlock();
            if (item instanceof ItemNameBlockItem || blk instanceof BushBlock
                    || blk instanceof WebBlock || blk instanceof BarbedWireBundleBlock
                    || blk instanceof TorchBlock
                    || blk instanceof FrogspawnBlock
                    || blk instanceof CauldronBlock
                    || blk instanceof BellBlock
                    || blk instanceof ChessPieceBlock
                    || blk instanceof SnowLayerBlock
                    || blk instanceof TurtleEggBlock
                    || blk instanceof CarpetBlock
                    || blk instanceof SugarCaneBlock
                    || blk instanceof GrowingPlantHeadBlock
                    || blk instanceof StereoBlock
                    || blk instanceof FlowerPotBlock
                    || blk instanceof DaylightDetectorBlock
                    || blk instanceof VineBlock
                    || blk instanceof SnifferEggBlock
                    || blk instanceof BasePressurePlateBlock
                    || blk instanceof PowderSnowBlock
                    || blk instanceof SkullBlock
                    || blk instanceof RodBlock
                    || blk instanceof HorizontalDirectionalBlock
                    || blk instanceof FleshBlock
                    || (blk instanceof SimpleWaterloggedBlock && !(blk instanceof LeavesBlock))) {
                return false;
            }
            return true;
        }
        return false;
    }

    @SuppressWarnings("deprecation")
    public static boolean tryPlaceBlock(Entity ent, BlockPos pos) {
        return tryPlaceBlock(ent, pos, false);
    }

    @SuppressWarnings("deprecation")
    public static boolean tryPlaceBlock(Entity ent, BlockPos pos, boolean liquid) {
        if (ent != null && !ent.level().isClientSide()) {
            BlockState state = ent.level().getBlockState(pos);
            if (state.isAir()
                    || (state.canBeReplaced() && getIsGamemodeApproriateForGrief(ent) && (!state.liquid() || liquid) &&
                            ent.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING) &&
                            !((ent instanceof Player PL &&
                                    (PL.blockActionRestricted(ent.level(), pos,
                                            ((ServerPlayer) ent).gameMode.getGameModeForPlayer())))
                                    ||
                                    (ent instanceof Player && !ent.level().mayInteract(((Player) ent), pos))))) {
                return true;
            }
        }
        return false;
    }

    public static List<Entity> GrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance, int angle) {
        List<Entity> hitEntities = new ArrayList<>(entities) {
        };
        for (Entity value : entities) {
            if (!value.showVehicleHealth() || value.isInvulnerable() || !value.isAlive()
                    || (User.isPassenger() && User.getVehicle().getUUID() == value.getUUID())
                    || (User instanceof StandEntity SE && SE.getUser() != null && SE.getUser().isPassenger()
                            && SE.getUser().getVehicle().getUUID() == value.getUUID())) {
                hitEntities.remove(value);
            } else {
                if (!(angleDistance(getLookAtEntityYaw(User, value), (User.getYHeadRot() % 360f)) <= angle
                        && angleDistance(getLookAtEntityPitch(User, value), User.getXRot()) <= angle)) {
                    hitEntities.remove(value);
                }
            }
        }
        return hitEntities;
    }

    public static int getTargetEntityId(LivingEntity User, float distance) {
        return getTargetEntityId(User, distance, 25);
    }

    public static int getTargetEntityId(LivingEntity User, float distance, int angle) {
        Entity targetEntity = getTargetEntity(User, distance, angle);
        int id;
        if (targetEntity != null) {
            id = targetEntity.getId();
        } else {
            id = -1;
        }
        return id;
    }

    // damage types which shouldn't be normally blocked at all
    public static boolean isSpecialDamage(DamageSource source) {
        return source.is(ModDamageTypes.GO_BEYOND) || source.is(DamageTypes.FELL_OUT_OF_WORLD)
                || source.is(DamageTypes.GENERIC_KILL)
                || source.is(ModDamageTypes.D4C_COLLISION);
    }

    public static boolean isStandDamage(DamageSource sauce) {
        if (sauce.is(ModDamageTypes.STAND) || sauce.is(ModDamageTypes.PENETRATING_STAND)
                || sauce.is(ModDamageTypes.STAR_FINGER)
                || sauce.is(ModDamageTypes.STAND_RUSH) || sauce.is(ModDamageTypes.CROSSFIRE)
                || sauce.is(ModDamageTypes.EXPLOSIVE_STAND) || sauce.is(ModDamageTypes.BAD_COMPANY_BULLET)
                || sauce.is(ModDamageTypes.GO_BEYOND)
                || sauce.is(ModDamageTypes.STAND_BRAWL)
                || sauce.is(ModDamageTypes.CHESS_STRIKE)
                || sauce.is(ModDamageTypes.CORPSE) || sauce.is(ModDamageTypes.CORPSE_EXPLOSION)
                || sauce.is(ModDamageTypes.CORPSE_ARROW)
                || sauce.is(ModDamageTypes.MELTING)
                || sauce.is(ModDamageTypes.HEEL_SPIKE)
                || sauce.is(ModDamageTypes.CREAM_VOID_BALL)
                || sauce.is(ModDamageTypes.ANUBIS_POSSESS)
                || sauce.is(ModDamageTypes.ANUBIS_SPIN)
                || sauce.is(ModDamageTypes.DISINTEGRATION)
                || sauce.is(ModDamageTypes.ARMTHROW)
                || sauce.is(ModDamageTypes.KQ_EXPLOSION)
                || sauce.is(ModDamageTypes.INFINITE_SPIN)
                || sauce.is(ModDamageTypes.HAZE_VIRUS)
                || sauce.is(ModDamageTypes.DISTORTION_VIRUS)
                || sauce.is(ModDamageTypes.POD_BITE)
                || sauce.is(ModDamageTypes.BITES_THE_DUST)
                || sauce.is(ModDamageTypes.BRAMBLE)
                || sauce.is(ModDamageTypes.TWO_HUNDRED_BALLOONS_POP)
                || sauce.is(ModDamageTypes.GER_STAND) || sauce.is(ModDamageTypes.BALL_BREAKER)){
            return true;
        }
        return false;
    }

    public static boolean isCorpseDamage(DamageSource sauce) {
        if (sauce.is(ModDamageTypes.CORPSE) || sauce.is(ModDamageTypes.CORPSE_EXPLOSION)
                || sauce.is(ModDamageTypes.CORPSE_ARROW)) {
            return true;
        }
        return false;
    }

    public static boolean getReducedDamage(Entity entity) {
        return (entity instanceof Player || entity instanceof StandEntity || entity instanceof GELifeform ||
                (entity instanceof BlockWallEntity BWE && BWE.isGoldExperienceTree == true) ||
                ((entity instanceof LivingEntity LE && !((StandUser) LE).roundabout$getStandDisc().isEmpty()) &&
                        ClientNetworking
                                .getAppropriateConfig().generalStandUserMobSettings.standUserMobsTakePlayerDamageMultipliers));
    }

    public static boolean isArmorBypassingButNotShieldBypassing(DamageSource sauce, Entity target) {
        if (sauce.is(ModDamageTypes.STAND) || sauce.is(ModDamageTypes.CORPSE)
                || sauce.is(ModDamageTypes.RIPPER_EYES)
                || sauce.is(ModDamageTypes.STAND_BRAWL) || sauce.is(ModDamageTypes.BAD_COMPANY_BULLET)
                || sauce.is(ModDamageTypes.VAMPIRE) || sauce.is(ModDamageTypes.HAMON) ||
                (sauce.is(ModDamageTypes.MARTIAL_ARTS) && getReducedDamage(target))
                || sauce.is(ModDamageTypes.EXPLOSIVE_STAND) || sauce.is(ModDamageTypes.EXPLOSIVE_STAND_SNEAK) || sauce.is(ModDamageTypes.HEEL_SPIKE) ||
                sauce.is(ModDamageTypes.CORPSE_ARROW) || sauce.is(ModDamageTypes.STAND_RUSH)
                || sauce.is(ModDamageTypes.CROSSFIRE) ||
                sauce.is(ModDamageTypes.CORPSE_EXPLOSION) || sauce.is(ModDamageTypes.BRAMBLE)
                || sauce.is(ModDamageTypes.GER_STAND) || sauce.is(ModDamageTypes.SPIN) || sauce.is(ModDamageTypes.BALL_BREAKER)) {
            return true;
        }
        return false;
    }

    public static boolean CenturyBoyReactionBacklistDamage(DamageSource source) {

        boolean isPassive = source.getEntity() == null;

        return (isPassive && !(source.is(DamageTypes.FALL)
                || source.is(DamageTypes.FALLING_ANVIL)
                || source.is(DamageTypes.FALLING_BLOCK)
                || source.is(DamageTypes.UNATTRIBUTED_FIREBALL)
                || source.is(DamageTypes.FALLING_STALACTITE)
        ));
    }

    // call this at the top of things that should logically trigger RTZ (ex. black sabbath grab)
    public static final void triggerRTZ(LivingEntity attacker, LivingEntity GERuser) {
        if (attacker == null || GERuser == null || attacker == GERuser) {
            return;
        }

        GERuser.invulnerableTime = 0;
        GERuser.hurt(GERuser.damageSources().mobAttack(attacker), 1.0F);
    }

    /** Returns the vertical angle between two mobs in degrees */
    public static float getLookAtEntityPitch(Entity user, Entity targetEntity) {
        double f;
        double d = targetEntity.getEyePosition().x - user.getEyePosition().x;
        double e = targetEntity.getEyePosition().z - user.getEyePosition().z;
        if (targetEntity instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity) targetEntity;
            f = livingEntity.getEyePosition().y - user.getEyePosition().y;
        } else {
            f = (targetEntity.getBoundingBox().minY + targetEntity.getBoundingBox().maxY) / 2.0
                    - user.getEyePosition().y;
        }
        double g = Math.sqrt(d * d + e * e);
        return (float) (-(Mth.atan2(f, g) * 57.2957763671875));
    }

    public static Vec2 getRotationsBetween(Vec3 from, Vec3 to) {
        Vec3 delta = to.subtract(from);
        double dx = delta.x;
        double dy = delta.y;
        double dz = delta.z;

        double horizontalDistance = Math.sqrt(dx * dx + dz * dz);

        float yRot = (float) (Math.toDegrees(Math.atan2(-dx, dz)));
        float xRot = (float) (Math.toDegrees(-Math.atan2(dy, horizontalDistance)));

        return new Vec2(xRot, yRot); // Vec2 is (xRot, yRot)
    }

    public static boolean isDestructible(Level level, BlockPos pos, BlockState state) {
        if (confirmIsOre(state) || state.hasBlockEntity())
            return false;
        float hardness = state.getDestroySpeed(level, pos);
        if (hardness >= 0 && hardness < 50) {
            return true;
        }
        return false;
    }

    public static boolean isDestructible2(Level level, BlockPos pos, BlockState state) {
        float hardness = state.getDestroySpeed(level, pos);
        if (hardness >= 0 && hardness < 50) {
            return true;
        }
        return false;
    }

    /** Returns the horizontal angle between two mobs in degrees */
    public static float getLookAtEntityYaw(Entity user, Entity targetEntity) {
        double d = targetEntity.getX() - user.getX();
        double e = targetEntity.getZ() - user.getZ();
        return (float) (Mth.atan2(e, d) * 57.2957763671875) - 90.0f;
    }

    public static float getLookAtEntityYawWithAngle(Vec3 user, Entity targetEntity) {
        double d = targetEntity.getX() - user.x();
        double e = targetEntity.getZ() - user.z();
        return (float) (Mth.atan2(e, d) * 57.2957763671875) - 90.0f;
    }

    public static float getLookAtEntityYawWithAngles(Vec3 user, Vec3 target) {
        double d = target.x() - user.x();
        double e = target.z() - user.z();
        return (float) (Mth.atan2(e, d) * 57.2957763671875) - 90.0f;
    }

    public static float getLookAtEntityEyeYawWithAngle(Vec3 user, Entity targetEntity) {
        double d = targetEntity.getEyePosition().x() - user.x();
        double e = targetEntity.getEyePosition().z() - user.z();
        return (float) (Mth.atan2(e, d) * 57.2957763671875) - 90.0f;
    }

    public static float angleDistance(float alpha, float beta) {
        float phi = Math.abs(beta - alpha) % 360; // This is either the distance or 360 - distance
        float distance = phi > 180 ? 360 - phi : phi;
        return distance;
    }

    /** Creative players should only be rewound by themselves */
    public static boolean canRewindInTime(Entity ent, Entity rewinder) {
        if (!ent.isRemoved() && ent.isAlive()) {
            if (PowerTypes.isExistentiallyElsewhere(ent) && !PowerTypes.isExistentiallyElsewhereTogether(
                    ent, rewinder)) {
                return false;
            }
            if ((ent instanceof Player PE && PE.isCreative()) && rewinder != null && !rewinder.is(ent)) {
                return false;
            }
            if (ent instanceof ArmorStand || ent instanceof Painting || ent instanceof RoundaboutPainting)
                return false;
            return true;
        }
        return false;
    }

    public static boolean canHaveSightTaken(LivingEntity LE) {
        if (LE instanceof Sniffer || LE instanceof Bat || LE instanceof Dolphin) {
            return false;
        }

        if (LE instanceof Mob mb && ((IMob) mb).roundabout$getSightProtectionTicks() > 0) {
            return false;
        }

        return !(isBossMob(LE) && ClientNetworking.getAppropriateConfig().softAndWetSettings.bossesCannotLoseSight);
    }

    /**
     * Is it a potion effect that should not be easily discarded or plundered, or
     * has special particles
     */
    public static boolean isSpecialEffect(MobEffectInstance value) {
        return isSpecialEffect(value.getEffect());
    }

    public static boolean isSpecialEffect(MobEffect value) {
        return value.equals(ModEffects.BLEED)
                || value.equals(ModEffects.C_MOON_DAZE)
                || value.equals(ModEffects.C_MOON_REPULSION)
                || value.equals(ModEffects.C_MOON_DISTORTION)
                || value.equals(ModEffects.GRAVITY_FLIP)
                || value.equals(ModEffects.FACELESS)
                || value.equals(ModEffects.BANISH)
                || value.equals(ModEffects.WARDING)
                || value.equals(ModEffects.HEX)
                || value.equals(ModEffects.DOOMED)
                || value.equals(ModEffects.DOOM_IMMUNITY)
                || value.equals(ModEffects.SWITCH)
                || value.equals(ModEffects.STAND_VIRUS)
                || value.equals(ModEffects.IMPRINTING)
                || value.equals(ModEffects.SWAPPED)
                || value.equals(ModEffects.SINGE)
                || value.equals(ModEffects.STAND_MELTING)
                || value.equals(ModEffects.CAPTURING_LOVE) || value.equals(ModEffects.MELTING)
                || value.equals(ModEffects.MOLD)
                || value.equals(ModEffects.STITCHED)
                || value.equals(ModEffects.HAZE_VIRUS)
                || value.equals(ModEffects.INFINITE_SPIN)
                || value.equals(ModEffects.RECONSTRUCTION)
                || value.equals(ModEffects.ATAXIA);
    }

    public static boolean hidesPotionEffectSwirl(MobEffect value) {
        return value.equals(ModEffects.BLEED)
                || value.equals(ModEffects.CAPTURING_LOVE)
                || value.equals(ModEffects.FACELESS)
                || value.equals(ModEffects.BANISH)
                || value.equals(ModEffects.WARDING)
                || value.equals(ModEffects.HEX)
                || value.equals(ModEffects.DOOMED)
                || value.equals(ModEffects.SWITCH)
                || value.equals(ModEffects.MELTING)
                || value.equals(ModEffects.IMPRINTING)
                || value.equals(ModEffects.SWAPPED)
                || value.equals(ModEffects.STAND_MELTING)
                || value.equals(ModEffects.SINGE)
                || value.equals(ModEffects.INFINITE_SPIN)
                || value.equals(ModEffects.STITCHED);
    }

    public static boolean isKnockbackResilient(LivingEntity LE) {
        if (((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW
                && PW.hasExtendedHeelsForWalking()) {
            return true;
        }
        if (((StandUser) LE).roundabout$getStandPowers() instanceof PowersDiverDown PDD && PDD.inZipMode()) {
            return true;
        } else if (((StandUser) LE).roundabout$getStandPowers() instanceof Powers200Balloons PBS && PBS.getActivePower() == PowerIndex.POWER_1_SNEAK){
            return true;
        }
        return false;
    }

    public static boolean canHaveFrictionTaken(LivingEntity LE) {
        if (LE.onClimbable()) {
            return false;
        }
        if (((StandUser) LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW
                && PW.hasExtendedHeelsForWalking()) {
            return false;
        }
        if (((StandUser) LE).roundabout$getStandPowers() instanceof PowersDiverDown PDD && PDD.inZipMode()) {
            return false;
        }
        return !(isBossMob(LE) && ClientNetworking.getAppropriateConfig().softAndWetSettings.bossesCannotLoseFriction);
    }

    public static boolean canBeScoopedUpInBubble(LivingEntity LE) {
        return !(isBossMob(LE)) && LE
                .getBbWidth() < ClientNetworking.getAppropriateConfig().softAndWetSettings.widthOfMobBubbleMobsStolen
                && LE.getBbHeight() < ClientNetworking
                        .getAppropriateConfig().softAndWetSettings.sizeOfMobBubbleMobsStolen
                && !(LE.getVehicle() instanceof SoftAndWetPlunderBubbleEntity);
    }

    /** No Armor Stands */
    public static boolean isActuallyALivingEntityNoCap(Entity LE) {
        if (LE instanceof KingCrimsonProjectionEntity) {
            return false;
        }
        return LE instanceof Mob || LE instanceof Player;
    }

    public static HitResult getHitResultOnMoveVector(Entity $$0, Predicate<Entity> $$1) {
        Vec3 $$2 = $$0.getDeltaMovement();
        Level $$3 = $$0.level();
        Vec3 $$4 = $$0.position();
        return getHitResult($$4, $$0, $$1, $$2, $$3);
    }

    public static BlockHitResult getAheadVec(Entity entity, float distOut) {
        Vec3 vec3d = entity.getEyePosition(1f);
        Vec3 vec3d2 = entity.getViewVector(1f);
        return entity.level().clip(new ClipContext(vec3d, vec3d.add(vec3d2.x * distOut,
                vec3d2.y * distOut, vec3d2.z * distOut), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE,
                entity));
    }

    public static BlockHitResult getAheadVecRender(Entity entity, float distOut, float rendertick) {
        Vec3 vec3d = entity.getEyePosition(rendertick);
        Vec3 vec3d2 = entity.getViewVector(1f);
        return entity.level().clip(new ClipContext(vec3d, vec3d.add(vec3d2.x * distOut,
                vec3d2.y * distOut, vec3d2.z * distOut), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE,
                entity));
    }

    /** Generate pointer on block or entity position */
    public static Vec3 getRaytracePointOnMobOrBlock(Entity source, float range) {
        EntityHitResult targetEntity = rayCastEntityHitResult(source, range);
        if (targetEntity != null && targetEntity.getEntity() != null
                && canActuallyHit(source, targetEntity.getEntity())) {
            return targetEntity.getLocation();
        }

        Vec3 vec3d = source.getEyePosition(0);
        Vec3 vec3d2 = source.getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        BlockHitResult blockHit = source.level()
                .clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, source));
        return blockHit.getLocation();

    }

    public static Vec3 getRaytracePointOnMobOrBlock(Entity source, float range, float distance) {
        EntityHitResult targetEntity = rayCastEntityHitResult(source, range);
        if (targetEntity != null && targetEntity.getEntity() != null
                && canActuallyHit(source, targetEntity.getEntity())) {
            return targetEntity.getLocation();
        }

        Vec3 vec3d = source.getEyePosition(0);
        Vec3 vec3d2 = source.getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        BlockHitResult blockHit = source.level()
                .clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, source));
        return blockHit.getLocation().relative(blockHit.getDirection(), distance);

    }

    public static Vec3 getRaytracePointOnMobOrBlockIfNotUp(Entity source, float range, float distance) {
        EntityHitResult targetEntity = rayCastEntityHitResult(source, range);
        if (targetEntity != null && targetEntity.getEntity() != null
                && canActuallyHit(source, targetEntity.getEntity())) {
            return targetEntity.getLocation();
        }

        Vec3 vec3d = source.getEyePosition(0);
        Vec3 vec3d2 = source.getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        BlockHitResult blockHit = source.level()
                .clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, source));

        if (blockHit.getType().equals(HitResult.Type.MISS))
            return null;

        if (blockHit.getDirection().equals(Direction.UP))
            return blockHit.getLocation();
        Vec3 vec = new Vec3(blockHit.getBlockPos().getX(), blockHit.getBlockPos().getY(),
                blockHit.getBlockPos().getZ());
        vec = vec.add(0.5f, 0.5f, 0.5f).relative(blockHit.getDirection(), 0.5).relative(blockHit.getDirection(),
                distance);
        return vec;

    }

    public static float hasModifiedPartialVisibility(Entity entity) {
        float basis = 1F;
        if (getEntityIsTrulyInvisible(entity)) {
            basis *= 0.4F;
        }
        return basis;
    }

    public static boolean allowThruWalls(Entity entity) {
        if (MainUtil.isBossMob(entity) &&
                !ClientNetworking.getAppropriateConfig().miscellaneousSettings.wallPassingHitboxesOnBosses)
            return false;
        return ClientNetworking.getAppropriateConfig().miscellaneousSettings.wallPassingHitboxes;
    }

    // Walls corners and doors check
    public static boolean canActuallyHitInvolved2(Entity self, Entity entity) {
        Vec3 from = new Vec3(self.getX(), self.getY(), self.getZ()); // your position
        Vec3 to = entity.getEyePosition(1.0F); // where the entity's eyes are

        BlockHitResult result = self.level().clip(new ClipContext(
                from,
                to,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                self));
        boolean isBlocked = result.getType() != HitResult.Type.MISS &&
                result.getLocation().distanceTo(from) < to.distanceTo(from);

        Vec3 from2 = new Vec3(entity.getX(), entity.getY(), entity.getZ()); // your position
        Vec3 to2 = self.getEyePosition(1.0F); // where the entity's eyes are

        BlockHitResult result2 = self.level().clip(new ClipContext(
                from2,
                to2,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                self));
        boolean isBlocked2 = result2.getType() != HitResult.Type.MISS &&
                result2.getLocation().distanceTo(from2) < to2.distanceTo(from2);

        Vec3 from3 = new Vec3(entity.getX(), entity.getY(), entity.getZ()); // your position
        Vec3 to3 = self.getEyePosition(1.0F); // where the entity's eyes are

        BlockHitResult result3 = self.level().clip(new ClipContext(
                from3,
                to2,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                self));
        boolean isBlocked3 = result3.getType() != HitResult.Type.MISS &&
                result3.getLocation().distanceTo(from3) < to3.distanceTo(from3);

        return !isBlocked || !isBlocked2 || !isBlocked3;
    }

    // Walls corners and doors check
    public static boolean canActuallyHitInvolved(Entity self, Entity entity) {
        if (entity instanceof SoftAndWetPlunderBubbleEntity) {
            return false;
        }
        if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.generalDetectionGoThroughDoorsAndCorners) {
            return true;
        }

        if (self == null) {
            return false;
        }
        if (entity == null) {
            return false;
        }
        if (self instanceof LivingEntity LE) {
            if (LE.hasLineOfSight(entity)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean canActuallyHit(Entity self, Entity entity) {
        // if
        // (ClientNetworking.getAppropriateConfig().miscellaneousSettings.generalDetectionGoThroughDoorsAndCorners){
        // return true;
        // }
        // Vec3 from = new Vec3(self.getX(), self.getY(), self.getZ()); // your position
        // Vec3 to = entity.getEyePosition(1.0F); // where the entity's eyes are
        //
        // BlockHitResult result = self.level().clip(new ClipContext(
        // from,
        // to,
        // ClipContext.Block.COLLIDER,
        // ClipContext.Fluid.NONE,
        // self
        // ));
        // boolean isBlocked = result.getType() != HitResult.Type.MISS &&
        // result.getLocation().distanceTo(from) < to.distanceTo(from);
        // return !isBlocked
        return canActuallyHitInvolved(self, entity);
    }

    public static boolean isStandPickable(Entity entity) {
        if (entity instanceof SoftAndWetPlunderBubbleEntity sbe) {
            if (entity.level().isClientSide() && ClientUtil.getPlayer() != null
                    && ClientUtil.getPlayer().getId() == sbe.getUserID()) {
                return false;
            } else {
                return false;
                // return sbe.getActivated() && !sbe.isPopPlunderBubbble();
            }
        } else if (entity instanceof EncasementBubbleEntity || entity instanceof ParallelChestEntity) {
            return false;
        }
        return entity.isPickable();
    }

    private static HitResult getHitResult(Vec3 $$0, Entity $$1, Predicate<Entity> $$2, Vec3 $$3, Level $$4) {
        Vec3 $$5 = $$0.add($$3);
        HitResult $$6 = $$4.clip(new ClipContext($$0, $$5, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, $$1));
        if ($$6.getType() != HitResult.Type.MISS) {
            $$5 = $$6.getLocation();
        }

        HitResult $$7 = getEntityHitResult($$4, $$1, $$0, $$5, $$1.getBoundingBox().expandTowards($$3).inflate(1.5),
                $$2);
        if ($$7 != null) {
            $$6 = $$7;
        }

        return $$6;
    }

    @Nullable
    public static EntityHitResult getEntityHitResult(Level $$0, Entity $$1, Vec3 $$2, Vec3 $$3, AABB $$4,
            Predicate<Entity> $$5, float $$6) {
        double $$7 = Double.MAX_VALUE;
        Entity $$8 = null;

        for (Entity $$9 : $$0.getEntities($$1, $$4, $$5)) {
            AABB $$10 = $$9.getBoundingBox().inflate((double) $$6);
            Optional<Vec3> $$11 = $$10.clip($$2, $$3);
            if ($$11.isPresent()) {
                double $$12 = $$2.distanceToSqr($$11.get());
                if ($$12 < $$7) {
                    $$8 = $$9;
                    $$7 = $$12;
                }
            }
        }

        return $$8 == null ? null : new EntityHitResult($$8);
    }

    @Nullable
    public static EntityHitResult getEntityHitResult(Level $$0, Entity $$1, Vec3 $$2, Vec3 $$3, AABB $$4,
            Predicate<Entity> $$5) {
        return getEntityHitResult($$0, $$1, $$2, $$3, $$4, $$5, 0.3F);
    }

    @Nullable
    public static EntityHitResult getEntityHitResult(Entity $$0, Vec3 $$1, Vec3 $$2, AABB $$3, Predicate<Entity> $$4,
            double $$5) {
        Level $$6 = $$0.level();
        double $$7 = $$5;
        Entity $$8 = null;
        Vec3 $$9 = null;

        for (Entity $$10 : $$6.getEntities($$0, $$3, $$4)) {
            AABB $$11 = $$10.getBoundingBox().inflate((double) $$10.getPickRadius());
            Optional<Vec3> $$12 = $$11.clip($$1, $$2);
            if ($$11.contains($$1)) {
                if ($$7 >= 0.0) {
                    $$8 = $$10;
                    $$9 = $$12.orElse($$1);
                    $$7 = 0.0;
                }
            } else if ($$12.isPresent()) {
                Vec3 $$13 = $$12.get();
                double $$14 = $$1.distanceToSqr($$13);
                if ($$14 < $$7 || $$7 == 0.0) {
                    if ($$10.getRootVehicle() == $$0.getRootVehicle()) {
                        if ($$7 == 0.0) {
                            $$8 = $$10;
                            $$9 = $$13;
                        }
                    } else {
                        $$8 = $$10;
                        $$9 = $$13;
                        $$7 = $$14;
                    }
                }
            }
        }

        return $$8 == null ? null : new EntityHitResult($$8, $$9);
    }

    public static boolean playSoundIfPossible(Entity self, Level level, Entity entity, SoundEvent $$2, SoundSource $$3,
            float $$4, float $$5) {
        if (!PowerTypes.isErasingTime(self) && entity != null) {
            if (PowerTypes.isExistentiallyElsewhere(self)) {
                if ($$2 != null && self.level() instanceof ServerLevel sl) {
                    ResourceLocation soundId = $$2.getLocation();
                    if (soundId != null) {
                        String str = $$3.name();
                        for (ServerPlayer playerInList : sl.getServer().getPlayerList().getPlayers()) {

                            double range = $$2.getRange($$5);
                            double rangeSqr = range * range;
                            if (playerInList.distanceToSqr(entity) > rangeSqr) {
                                continue;
                            }

                            if (PowerTypes.isInADifferentExistenceNoTE(
                                    self,
                                    playerInList)) {
                                continue;
                            }

                            S2CPacketUtil.sendSafeSound(
                                    playerInList,
                                    soundId.toString(),
                                    str,
                                    $$4,
                                    $$5,
                                    entity);
                        }
                    }
                }
            } else {
                level.playSound(null, entity, $$2, $$3, $$4, $$5);
            }
            return true;
        }
        return false;
    }

    public static boolean playSoundToAll(Level level, @Nullable Player $$0, BlockPos $$1, SoundEvent $$2,
            SoundSource $$3, float $$4, float $$5) {
        if ($$2 != null && level instanceof ServerLevel sl) {

            ResourceLocation soundId = $$2.getLocation();
            if (soundId != null) {
                String str = $$3.name();
                for (ServerPlayer playerInList : sl.getServer().getPlayerList().getPlayers()) {

                    double range = $$2.getRange($$5);
                    double rangeSqr = range * range;
                    if (playerInList.distanceToSqr($$1.getCenter()) > rangeSqr) {
                        continue;
                    }

                    S2CPacketUtil.sendSafeSound(
                            playerInList,
                            $$1.getX(),
                            $$1.getY(),
                            $$1.getZ(),
                            soundId.toString(),
                            str,
                            $$4,
                            $$5);
                }
            }
            return true;
        }
        return false;
    }

    public static boolean playSoundIfPossible(Entity self, Level level, @Nullable Player $$0, BlockPos $$1,
            SoundEvent $$2, SoundSource $$3, float $$4, float $$5) {
        if (!PowerTypes.isErasingTime(self)) {
            if (PowerTypes.isExistentiallyElsewhere(self)) {
                if ($$2 != null && self.level() instanceof ServerLevel sl) {

                    ResourceLocation soundId = $$2.getLocation();
                    if (soundId != null) {
                        String str = $$3.name();
                        for (ServerPlayer playerInList : sl.getServer().getPlayerList().getPlayers()) {

                            double range = $$2.getRange($$5);
                            double rangeSqr = range * range;
                            if (playerInList.distanceToSqr($$1.getCenter()) > rangeSqr) {
                                continue;
                            }

                            if (PowerTypes.isInADifferentExistenceNoTE(
                                    self,
                                    playerInList)) {
                                continue;
                            }

                            S2CPacketUtil.sendSafeSound(
                                    playerInList,
                                    $$1.getX(),
                                    $$1.getY(),
                                    $$1.getZ(),
                                    soundId.toString(),
                                    str,
                                    $$4,
                                    $$5);
                        }
                    }
                }
            } else {
                level.playSound($$0, $$1, $$2, $$3, $$4, $$5);
            }
            return true;
        }
        return false;
    }

    public static void playSoundIfPossible(Entity self, Level level, @Nullable Player $$0, double $$1, double $$2,
            double $$3, SoundEvent $$4, SoundSource $$5, float $$6, float $$7) {
        if (!PowerTypes.isErasingTime(self)) {
            if (PowerTypes.isExistentiallyElsewhere(self)) {
                if ($$4 != null && self.level() instanceof ServerLevel sl) {
                    ResourceLocation soundId = $$4.getLocation();
                    if (soundId != null) {
                        String str = $$5.name();
                        for (ServerPlayer playerInList : sl.getServer().getPlayerList().getPlayers()) {

                            double range = $$4.getRange($$7);
                            double rangeSqr = range * range;
                            if (playerInList.distanceToSqr(new Vec3($$1, $$2, $$3)) > rangeSqr) {
                                continue;
                            }

                            if (PowerTypes.isInADifferentExistenceNoTE(
                                    self,
                                    playerInList)) {
                                continue;
                            }

                            S2CPacketUtil.sendSafeSound(
                                    playerInList,
                                    $$1,
                                    $$2,
                                    $$3,
                                    soundId.toString(),
                                    str,
                                    $$6,
                                    $$7);
                        }
                    }
                }
            } else {
                level.playSound($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
            }
        }
    }

    public static void bleedCut(LivingEntity LE, LivingEntity self) {
        if (MainUtil.getMobBleed(LE)) {
            SimpleParticleType bloodType = ModParticles.BLOOD;

            if (MainUtil.hasEnderBlood(LE)) {
                bloodType = ModParticles.ENDER_BLOOD;
            } else if (MainUtil.hasBlueBlood(LE)) {
                bloodType = ModParticles.BLUE_BLOOD;
            }

            if (!LE.level().isClientSide && LE.level() instanceof ServerLevel serverLevel) {

                int particleCount = 9;
                for (int i = 0; i < particleCount; i++) {
                    int spread = i - (particleCount / 2);
                    double spreadX = 1.2;
                    double spreadX2 = 0.6;

                    double random = (Math.random() * spreadX) - spreadX2;
                    double random2 = (Math.random() * spreadX) - spreadX2;
                    double random3 = (Math.random() * spreadX) - spreadX2;
                    double travelX = (self.getEyePosition().x - LE.getEyePosition().x) + random;
                    double travelY = (self.getEyePosition().y - LE.getEyePosition().y) + 2.3D + random2;
                    double travelZ = (self.getEyePosition().z - LE.getEyePosition().z) + random3;
                    MainUtil.sendParticlesIfPossible(
                            LE,
                            LE.level(),
                            bloodType,
                            LE.getEyePosition().x,
                            LE.getEyePosition().y,
                            LE.getEyePosition().z,
                            0,
                            travelX,
                            travelY,
                            travelZ,
                            0.15);
                }

                /** This below is more slashlike, I changed my mind */
                // for (int i = 0; i < particleCount; i++) {
                // int spread = i - (particleCount/2);
                // double travelX = (self.getEyePosition().x - LE.getEyePosition().x) +
                // ((double) spread / (double)particleCount)*1.3F;
                // double travelY = (self.getEyePosition().y - LE.getEyePosition().y) +
                // (((double) spread / (double)particleCount)*1F)+0.1D;
                // double travelZ = (self.getEyePosition().z - LE.getEyePosition().z) +
                // ((double) spread / (double)particleCount)*1.3F;
                // MainUtil.sendParticlesIfPossible(
                // LE,
                // LE.level(),
                // bloodType,
                // LE.getEyePosition().x,
                // LE.getEyePosition().y,
                // LE.getEyePosition().z,
                // 0,
                // travelX,
                // travelY,
                // travelZ,
                // 0.15
                // );
                // }
            }
        }
    }

    public static boolean blockConfusionTicks(Entity LE) {
        if ((LE instanceof LivingEntity LV && MainUtil.forceAggression(LV)) || LE instanceof JojoNPC) {
            return true;
        }
        if (LE instanceof Spider sp && sp.getLightLevelDependentMagicValue() >= 0.5) {
            return true;
        }
        return false;
    }

    public static boolean isBossMob(Entity LE) {
        if (LE instanceof Warden || LE instanceof EnderDragon || LE instanceof WitherBoss
                || isPowerfulMob(LE) ||
                (LE instanceof LivingEntity ll && (ModPacketHandler.PLATFORM_ACCESS.getBoss(ll)))) {
            return true;
        }
        return false;
    }

    public static Entity AttackHitboxNear(Entity User, List<Entity> entities, float distance) {
        float nearestDistance = -1;
        Entity nearestMob = null;

        if (entities != null) {
            for (Entity value : entities) {
                if (!value.isInvulnerable() && value.isAlive() && value.getUUID() != User.getUUID()) {
                    float distanceTo = value.distanceTo(User);
                    if ((nearestDistance < 0 || distanceTo < nearestDistance) && distanceTo <= distance) {
                        if (canActuallyHit(value, User)) {
                            nearestDistance = distanceTo;
                            nearestMob = value;
                        }
                    }
                }
            }
        }
        return nearestMob;
    }

    public static Entity rayCastEntity(Entity entityX, float reach) {
        float tickDelta = 0;
        if (entityX.level().isClientSide()) {
            tickDelta = ClientUtil.getDelta();
        }
        Vec3 vec3d = entityX.getEyePosition(tickDelta);

        Vec3 vec3d2 = entityX.getViewVector(1.0f);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * reach, vec3d2.y * reach, vec3d2.z * reach);
        float f = 1.0f;
        AABB box = new AABB(vec3d.x + reach, vec3d.y + reach, vec3d.z + reach, vec3d.x - reach, vec3d.y - reach,
                vec3d.z - reach);

        EntityHitResult entityHitResult = ProjectileUtil.getEntityHitResult(entityX, vec3d, vec3d3, box,
                entity -> !entity.isSpectator() && entity.isPickable() && !entity.isInvulnerable(), reach * reach);
        if (entityHitResult != null) {
            Entity hitResult = entityHitResult.getEntity();
            if (hitResult.isAlive() && !hitResult.isRemoved() && canActuallyHit(entityX, hitResult)) {
                return hitResult;
            }
        }
        return null;
    }

    public static EntityHitResult rayCastEntityHitResult(Entity entityX, float reach) {
        float tickDelta = 0;
        if (entityX.level().isClientSide()) {
            tickDelta = ClientUtil.getDelta();
        }
        Vec3 vec3d = entityX.getEyePosition(tickDelta);

        Vec3 vec3d2 = entityX.getViewVector(1.0f);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * reach, vec3d2.y * reach, vec3d2.z * reach);
        float f = 1.0f;
        AABB box = new AABB(vec3d.x + reach, vec3d.y + reach, vec3d.z + reach, vec3d.x - reach, vec3d.y - reach,
                vec3d.z - reach);

        EntityHitResult entityHitResult = ProjectileUtil
                .getEntityHitResult(
                        entityX, vec3d, vec3d3, box, entity -> !entity.isSpectator() && entity.isPickable()
                                && !entity.isInvulnerable() && !(entityX instanceof SoftAndWetBubbleEntity),
                        reach * reach);
        if (entityHitResult != null) {
            Entity hitResult = entityHitResult.getEntity();
            if (hitResult.isAlive() && !hitResult.isRemoved()) {
                return entityHitResult;
            }
        }
        return null;
    }


    public static EntityHitResult rayCastEntityMovementHitResult(Entity entityX, float reach) {
        float tickDelta = 0;
        if (entityX.level().isClientSide()) {
            tickDelta = ClientUtil.getDelta();
        }
        Vec3 vec3d = entityX.getEyePosition(tickDelta);

        Vec3 vec3d2 = entityX.getDeltaMovement().normalize();
        Vec3 vec3d3 = vec3d.add(vec3d2.x * reach, vec3d2.y * reach, vec3d2.z * reach);
        float f = 1.0f;
        AABB box = new AABB(vec3d.x + reach, vec3d.y + reach, vec3d.z + reach, vec3d.x - reach, vec3d.y - reach,
                vec3d.z - reach);

        EntityHitResult entityHitResult = ProjectileUtil
                .getEntityHitResult(
                        entityX, vec3d, vec3d3, box, entity -> !entity.isSpectator() && entity.isPickable()
                                && !entity.isInvulnerable() && !(entityX instanceof SoftAndWetBubbleEntity),
                        reach * reach);
        if (entityHitResult != null) {
            Entity hitResult = entityHitResult.getEntity();
            if (hitResult.isAlive() && !hitResult.isRemoved()) {
                return entityHitResult;
            }
        }
        return null;
    }

    /** Guard breaking */
    public static StandUser getUserData(LivingEntity User) {
        return ((StandUser) User);
    }

    public static boolean knockShield(Entity entity, int duration) {

        if (entity != null && entity.isAlive() && !entity.isRemoved()) {
            if (entity instanceof LivingEntity) {
                if (((LivingEntity) entity).isBlocking()) {

                    StandUser standUser = getUserData((LivingEntity) entity);
                    if (!standUser.roundabout$isGuarding()) {
                        if (entity instanceof Player) {
                            ItemStack itemStack = ((LivingEntity) entity).getUseItem();
                            Item item = itemStack.getItem();
                            if (item.getUseAnimation(itemStack) == UseAnim.BLOCK) {
                                ((LivingEntity) entity).releaseUsingItem();
                                ((Player) entity).stopUsingItem();
                            }
                            ((Player) entity).getCooldowns().addCooldown(Items.SHIELD, duration);
                            entity.level().broadcastEntityEvent(entity, EntityEvent.SHIELD_DISABLED);
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean forceAggression(LivingEntity LE) {
        if (LE != null) {
            StandUser user = ((StandUser) LE);
            return ((user.roundabout$hasAStand()
                    && !(user.roundabout$getStandPowers() instanceof PowersAnubis && LE instanceof Cow))
                    || user.roundabout$getZappedToID() > -1
                    || user.rdbt$getFleshBud() != null ||
                    (LE instanceof Mob mb && ((IMob) mb).roundabout$isVampire()));
        }
        return false;
    }

    public static boolean knockShieldPlusStand(Entity entity, int duration) {

        if (entity != null && entity.isAlive() && !entity.isRemoved()) {
            if (entity instanceof LivingEntity) {
                if (((LivingEntity) entity).isBlocking()) {

                    StandUser standUser = getUserData((LivingEntity) entity);
                    if (standUser.roundabout$isGuarding()) {
                        if (!standUser.roundabout$getGuardBroken()) {
                            standUser.roundabout$breakGuard();
                        }
                    }
                    if (entity instanceof Player) {
                        ItemStack itemStack = ((LivingEntity) entity).getUseItem();
                        Item item = itemStack.getItem();
                        if (item.getUseAnimation(itemStack) == UseAnim.BLOCK) {
                            ((LivingEntity) entity).releaseUsingItem();
                            ((Player) entity).stopUsingItem();
                        }
                        ((Player) entity).getCooldowns().addCooldown(Items.SHIELD, duration);
                        entity.level().broadcastEntityEvent(entity, EntityEvent.SHIELD_DISABLED);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static ItemStack roundaboutGetUsedItem(Entity entity) {
        if (entity instanceof Player) {
            InteractionHand interactionHand = ((Player) entity).getUsedItemHand();
            ItemStack itemInHand = ((Player) entity).getItemInHand(interactionHand);
            Roundabout.LOGGER.info("Get used item print:" + itemInHand);
            return itemInHand;
        }
        return ItemStack.EMPTY;
    }

    /** Code for determining if it is appropriate to place a splatter down */
    public static boolean canPlaceSplatter(Level level, BlockPos pos, int offsetX, int offsetY, int offsetZ) {
        BlockPos blk = new BlockPos(pos.getX() + offsetX, pos.getY() + offsetY, pos.getZ() + offsetZ);

        if (level.isEmptyBlock(blk)) {
            BlockPos $$8 = blk.below();
            if (level.getBlockState($$8).isFaceSturdy(level, $$8, Direction.UP)) {
                return true;
            }
        }

        return false;
    }

    public static void setSplatter(Level level, BlockPos pos, int offsetX, int offsetZ, BlockState state) {
        BlockPos blockPos = splatterPosition(level, pos, offsetX, offsetZ);
        if (blockPos != null) {
            level.setBlockAndUpdate(blockPos, state);
        }
    }

    @Nullable
    public static BlockPos splatterPosition(Level level, BlockPos pos, int offsetX, int offsetZ) {
        BlockPos blockPos = null;
        if (canPlaceSplatter(level, pos, offsetX, +1, offsetZ)) {
            blockPos = new BlockPos(pos.getX() + offsetX, pos.getY() + 1, pos.getZ() + offsetZ);
        } else if (canPlaceSplatter(level, pos, offsetX, +2, offsetZ)) {
            blockPos = new BlockPos(pos.getX() + offsetX, pos.getY() + 2, pos.getZ() + offsetZ);
        } else if (canPlaceSplatter(level, pos, offsetX, 0, offsetZ)) {
            blockPos = new BlockPos(pos.getX() + offsetX, pos.getY(), pos.getZ() + offsetZ);
        } else if (canPlaceSplatter(level, pos, offsetX, -1, offsetZ)) {
            blockPos = new BlockPos(pos.getX() + offsetX, pos.getY() - 1, pos.getZ() + offsetZ);
        }
        return blockPos;
    }

    public static final TargetingConditions OFFER_TARGER_CONTEXT = TargetingConditions.forNonCombat().range(64.0D);

    public static void handShake(ServerPlayer player) {
        Networking.sendConfigToPlayer(player);
    }

    public static boolean canEditCommonConfig(ServerPlayer player) {
        if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.adminsCanEditConfigIngame){
            MinecraftServer server = player.getServer();
            if (server == null) return false;
            if (server.isDedicatedServer()) {
                return player.hasPermissions(4);
            }
            boolean cheatsEnabled = server.getWorldData()
                    .getAllowCommands();
            return server.isSingleplayerOwner(player.getGameProfile()) && cheatsEnabled;
        } else {
            return false;
        }
    }

    public static void handleConfigUpdate(ServerPlayer player, String path, String value) {
        // The server checks permissions even when the client hides COMMON
        if (!canEditCommonConfig(player) || !ConfigManager.applyCommonValue(path, value)) {
            Networking.sendConfigToPlayer(player);
            return;
        }
        ConfigManager.saveLocalConfig();
        Networking.sendConfigToAllOtherPlayers(player.getServer(), player);
    }

    public static void handleConfigReset(ServerPlayer player) {
        if (!canEditCommonConfig(player)) {
            Networking.sendConfigToPlayer(player);
            return;
        }
        ConfigManager.resetLocal();
        ConfigManager.saveLocalConfig();
        Networking.sendConfigToAllOtherPlayers(player.getServer(), player);
    }

    public static void handShakeCooldowns(ServerPlayer player) {
        ((StandUser) player).roundabout$getStandPowers().syncAllCooldowns();
        S2CPacketUtil.affirmCooldownsS2C(player);
        ((StandUser) player).roundabout$syncGuard();
        S2CPacketUtil.sendGenericIntToClientPacket(
                player,
                PacketDataIndex.S2C_INT_LVL_DECREASE,
                ((IPlayerEntity) player).rdbt$getLevelDecreaseTicks());
        if (HeavenPlan.locksInput(player)) return;
        ((StandUser) player).roundabout$getStandPowers().xTryPower(PowerIndex.NONE, true);
        ((IFatePlayer) player).rdbt$getFatePowers().xTryPower(PowerIndex.NONE, true);
        ((IPowersPlayer) player).rdbt$getPowers().xTryPower(PowerIndex.NONE, true);
    }

    /**
     * A generalized packet for sending bytes to the server. Context is what to do
     * with the data byte
     */

    public static void handleBytePacketC2S(Player player, byte data, byte context) {
        if (context == PacketDataIndex.BYTE_UPDATE_COOLDOWN) {
            ((StandUser) player).roundabout$getStandPowers().setCooldown(data, -1);
        } else if (context == PacketDataIndex.BYTE_STRIKE_POSE) {
            ((IPlayerEntity) player).roundabout$SetPoseEmote(data);
        } else if (context == PacketDataIndex.BYTE_CORPSE_TACTICS) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersJustice PJ) {
                PJ.justiceTacticsUse(data);
            }
        } else if (context == PacketDataIndex.BYTE_CHANGE_MORPH) {
            StandPowers sp = ((StandUser) player).roundabout$getStandPowers();
            ShapeShifts shift = ShapeShifts.getShiftFromByte(data);
            if (sp instanceof PowersJustice pj) {

                if (ShapeShifts.isVillager(shift) && !sp.canExecuteMoveWithLevel(pj.getVillagerMorphLevel())) {
                    return;
                }
                if (ShapeShifts.isZombie(shift) && !sp.canExecuteMoveWithLevel(pj.getZombieMorphLevel())) {
                    return;
                }
                if (ShapeShifts.isSkeleton(shift) && !sp.canExecuteMoveWithLevel(pj.getSkeletonMorphLevel())) {
                    return;
                }
                if (shift == ShapeShifts.VILLAGER) {
                    byte totalMorph = 0;
                    Villager ent = player.level().getNearestEntity(Villager.class, OFFER_TARGER_CONTEXT, player,
                            player.getX(), player.getY(), player.getZ(),
                            player.getBoundingBox().inflate(12.0D, 2.0D, 12.0D));
                    if (ent != null) {
                        VillagerType VT = ent.getVillagerData().getType();
                        VillagerProfession VP = ent.getVillagerData().getProfession();
                        totalMorph = (byte) (ShapeShifts.getByteFromType(VT) + ShapeShifts.getByteFromProfession(VP));
                    } else {
                        VillagerType VT = VillagerType.byBiome(player.level().getBiome(player.blockPosition()));
                        totalMorph = (byte) (ShapeShifts.getByteFromType(VT) + 1);
                    }

                    ((IPlayerEntity) player).roundabout$setShapeShiftExtraData(totalMorph);
                }
                ((IPlayerEntity) player).roundabout$shapeShift();
                ((IPlayerEntity) player).roundabout$setShapeShift(data);
            }

        } else if (context == PacketDataIndex.BYTE_RESPAWN_STRATEGY) {
            ((IPlayerEntity) player).rdbt$setRespawnStrategy(data);
            S2CPacketUtil.sendSimpleByteToClientPacket(player, PacketDataIndex.S2C_RESPAWN);
        } else if (context == PacketDataIndex.BYTE_SWITCH_POWERS) {
            if (PowerTypes.canHavePower(player, data)) {
                PowerTypes.setPowerTypeWithPenalty(player, data);
            }
        } else if (context == PacketDataIndex.BYTE_MOUNT_HOVER_INPUT) {
            // System.out.println("Received hover input: " + data);
            if (player.getVehicle() != null && player.getVehicle() instanceof SilverChariotMountEntity scme) {
                scme.setHovering(data == 1);
                // System.out.println("Server hover state: " + scme.isHovering());
                // System.out.println("Server hover charge: " + scme.getHoverTicks());
            } else {
                // System.out.println("Player is not riding Silver Chariot Mount!");
            }
        }
    }

    public static void checkInternalNightVision(Entity entity){
        if (entity.level().isClientSide()){
            return;
        }
        if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.vampireUsesPotionEffectForNightVision) {
            if (entity instanceof LivingEntity LE) {
                StandEntity stand = ((StandUser) LE).roundabout$getStandPowers().getStandEntity(LE);
                if (
                        FateTypes.canSeeInTheDark(LE)
                                ||
                                (((StandUser) LE).roundabout$getStandPowers() instanceof PowersBlackSabbath pbs &&
                pbs.moveMode == 2)
                                ||
                                (((StandUser) LE).roundabout$getStandPowers() instanceof PowersManhattanTransfer pmt &&
                                        (pmt.isPiloting() || (pmt.visionModeClient && pmt.isActive())))
                                ||
                                (Objects.nonNull(stand) && stand instanceof StarPlatinumEntity SE && LE instanceof ServerPlayer PE && SE.getScoping() &&
                                        SE.level().dimensionTypeId() == LE.level().dimensionTypeId())
                ) {
                    if (!LE.hasEffect(MobEffects.NIGHT_VISION)) {
                        LE.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, -1, 20, false, false), null);
                    }
                } else {
                    MobEffectInstance ME = LE.getEffect(MobEffects.NIGHT_VISION);
                    if (ME != null && ME.isInfiniteDuration() && ME.getAmplifier() == 20) {
                        LE.removeEffect(MobEffects.NIGHT_VISION);
                    }
                }
            }
        }
    }

    /**
     * A generalized packet for sending bytes to the server. Context is what to do
     * with the data byte
     */
    public static void handleSingleBytePacketC2S(Player player, byte context) {
        if (context == PacketDataIndex.SINGLE_BYTE_SILENT_SUMMON) {
            ((StandUser) player).roundabout$summonStand(player.level(), false, false);

        } else if (context == PacketDataIndex.SINGLE_BYTE_SKIN_LEFT) {
            StandUser user = ((StandUser) player);
            user.roundabout$getStandPowers().getSkinInDirection(false, false);
        } else if (context == PacketDataIndex.SINGLE_BYTE_SKIN_RIGHT) {
            StandUser user = ((StandUser) player);
            user.roundabout$getStandPowers().getSkinInDirection(true, false);
        } else if (context == PacketDataIndex.SINGLE_BYTE_SKIN_LEFT_SEALED) {
            StandUser user = ((StandUser) player);
            user.roundabout$getStandPowers().getSkinInDirection(false, true);
        } else if (context == PacketDataIndex.SINGLE_BYTE_SKIN_RIGHT_SEALED) {
            StandUser user = ((StandUser) player);
            user.roundabout$getStandPowers().getSkinInDirection(true, true);
        } else if (context == PacketDataIndex.SINGLE_BYTE_IDLE_LEFT) {
            StandUser user = ((StandUser) player);
            user.roundabout$getStandPowers().getPoseInDirection(false);
        } else if (context == PacketDataIndex.SINGLE_BYTE_IDLE_RIGHT) {
            StandUser user = ((StandUser) player);
            user.roundabout$getStandPowers().getPoseInDirection(true);
        } else if (context == PacketDataIndex.SINGLE_BYTE_OPEN_POWER_INVENTORY) {
            StandUser standUser = ((StandUser) player);
            PowerTypes.initializeStandPower(player);
            IPlayerEntity iplay = ((IPlayerEntity) player);
            byte unlocked = 0;
            if (iplay.roundabout$getUnlockedBonusSkin()) {
                unlocked = 1;
            }

            S2CPacketUtil.sendByteBundleToClientPacket(((ServerPlayer) player), PacketDataIndex.S2C_BUNDLE_POWER_INV,
                    standUser.roundabout$getStandSkin(), unlocked);

            if (player.containerMenu != player.inventoryMenu) {
                player.containerMenu = player.inventoryMenu;
            }

            ((IPlayerEntityServer) player).roundabout$nextContainerCounter();
            int cid = ((IPlayerEntityServer) player).roundabout$getCounter();
            S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) player), PacketDataIndex.S2C_POWER_INVENTORY,
                    cid);
            player.containerMenu = new PowerInventoryMenu(player.getInventory(), true, player, cid);
            ((IPlayerEntityServer) player).roundabout$initMenu(player.containerMenu);
        } else if (context == PacketDataIndex.SINGLE_BYTE_OPEN_FOG_INVENTORY) {
            player.containerMenu = new FogInventoryMenu(player.getInventory(), !player.level().isClientSide, player);
            ((IPlayerEntityServer) player).roundabout$initMenu(player.containerMenu);
        } else if (context == PacketDataIndex.SINGLE_BYTE_GLAIVE_START_SOUND) {
            if (player.getUseItem() != null && player.getUseItem().getItem() instanceof GlaiveItem) {
                ((StandUser) player).roundabout$getStandPowers().playSoundsIfNearby(SoundIndex.GLAIVE_CHARGE, 10,
                        false);
            }
        } else if (context == PacketDataIndex.SINGLE_BYTE_ITEM_STOP_SOUND) {
            ((StandUser) player).roundabout$getStandPowers().stopSoundsIfNearby(SoundIndex.ITEM_GROUP, 30, false);
        } else if (context == PacketDataIndex.SINGLE_BYTE_STAND_ARROW_START_SOUND) {
            ((StandUser) player).roundabout$getStandPowers().playSoundsIfNearby(SoundIndex.STAND_ARROW_CHARGE, 10,
                    false);
        } else if (context == PacketDataIndex.SINGLE_BYTE_SCOPE) {
            if (player != null && ((StandUser) player).roundabout$getStand() instanceof StarPlatinumEntity SE) {
                SE.setScoping(true);
                if (ClientNetworking
                        .getAppropriateConfig().miscellaneousSettings.vampireUsesPotionEffectForNightVision) {
                    player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1000000, 21, false, false), null);
                }
            }
        } else if (context == PacketDataIndex.SINGLE_BYTE_SCOPE_OFF) {
            if (player != null && ((StandUser) player).roundabout$getStand() instanceof StarPlatinumEntity SE) {
                SE.setScoping(false);
                if (ClientNetworking
                        .getAppropriateConfig().miscellaneousSettings.vampireUsesPotionEffectForNightVision) {
                    MobEffectInstance ME = player.getEffect(MobEffects.NIGHT_VISION);
                    if (ME != null && ME.getDuration() >= 100000 && ME.getDuration() >= 100000
                            && ME.getAmplifier() > 20) {
                        player.removeEffect(MobEffects.NIGHT_VISION);
                    }
                }
            }
        } else if (context == PacketDataIndex.SINGLE_BYTE_FORWARD_BARRAGE) {
            if (player != null) ((StandUser) player).roundabout$getStandPowers().requestForwardBarrage();
        } else if (context == PacketDataIndex.SINGLE_BYTE_SMELT) {
            if (player != null) {

                if (player.containerMenu instanceof AbstractFurnaceMenu fm) {
                    Container ct = ((IAbstractFurnaceMenu) fm).roundabout$getContainer();
                    if (ct instanceof AbstractFurnaceBlockEntity fbe) {

                        int it = ClientNetworking.getAppropriateConfig().magiciansRedSettings.magiciansRedFurnaceTicks;
                        if (it > 0) {
                            ((IAbstractFurnaceBlockEntity) fbe).roundabout$setFurnaceHeatingTime(it);
                        }
                    }
                }
            }
        } else if (context == PacketDataIndex.SINGLE_BYTE_DESUMMON) {
            if (player != null) {
                StandUser user = ((StandUser) player);
                if (PowerTypes.hasStandActive(player)) {
                    user.roundabout$summonStand(player.level(), false, false);
                }
            }
        } else if (context == PacketDataIndex.END_BLOOD_SPEED) {
            if (player != null) {
                if (((IFatePlayer) player).rdbt$getFatePowers() instanceof VampiricFate vp) {
                    vp.setSpeedActivated(0);
                }
            }
        } else if (context == PacketDataIndex.QUERY_STAND_UPDATE) {
            if (player != null) {
                ((StandUser) player).roundabout$getStandPowers().serverQueried();
            }
        } else if (context == PacketDataIndex.QUERY_STAND_UPDATE_2) {
            if (player != null) {
                ((StandUser) player).roundabout$getStandPowers().serverQueried2();
            }
        } else if (context == PacketDataIndex.QUERY_VAMPIRE_UPDATE) {
            if (player != null) {
                S2CPacketUtil.beamVampireData(player);
            }
        } else if (context == PacketDataIndex.QUERY_HALLOWED_UPDATE) {
            if (player != null) {
                S2CPacketUtil.beamHallowedData(player);
            }
        } else if (context == PacketDataIndex.SINGLE_BYTE_LEFT_POWERS) {
            List<PowerTypes> powerTypes = PowerTypes.getAvailablePowers(player);
            int queryNumber = 0;
            int powerNumber = ((IPlayerEntity) player).roundabout$getPower();
            for (var i = 0; i < powerTypes.size(); i++) {
                PowerTypes pt = powerTypes.get(i);
                if (powerNumber == pt.ordinal()) {
                    queryNumber = i;
                }
            }

            queryNumber++;
            if (queryNumber > powerTypes.size() - 1) {
                queryNumber = 0;
            }
            ((IPlayerEntity) player).roundabout$setPowerWithPenalty((byte) powerTypes.get(queryNumber).ordinal());
        } else if (context == PacketDataIndex.CALIFORNIA_CHESS_HURT) {
            boolean inTSRange = ((TimeStop) player.level()).CanTimeStopEntity(player);
            if (!inTSRange) {
                MemoryChessPieceItem.attackThePerson(player);
            }
        }else if (context == PacketDataIndex.RESET_PASSIVE_200BALLOONS_BAR) {
            StandUser su = ((StandUser) player);
            if(su.roundabout$getStandPowers() instanceof Powers200Balloons PTB){
                PTB.resetAttackPassiveBar();
            }
        } else if (context == PacketDataIndex.CALIFORNIA_BISHOP_USE) {
            boolean inTSRange = ((TimeStop) player.level()).CanTimeStopEntity(player);
            if (!inTSRange) {
                ExperienceBishopItem.attackThePerson(player);
            }
        } else if (context == PacketDataIndex.SINGLE_BYTE_RIGHT_POWERS) {
            List<PowerTypes> powerTypes = PowerTypes.getAvailablePowers(player);
            int queryNumber = 0;
            int powerNumber = ((IPlayerEntity) player).roundabout$getPower();
            for (var i = 0; i < powerTypes.size(); i++) {
                PowerTypes pt = powerTypes.get(i);
                if (powerNumber == pt.ordinal()) {
                    queryNumber = i;
                }
            }

            queryNumber--;
            if (queryNumber < 0) {
                queryNumber = powerTypes.size() - 1;
            }
            ((IPlayerEntity) player).roundabout$setPowerWithPenalty((byte) powerTypes.get(queryNumber).ordinal());
        } else if (context == PacketDataIndex.FIX_COOLDOWN_FOR_SERVER) {
            StandUser user = ((StandUser) player);
            int attackTimeMax = user.roundabout$getAttackTimeMax();
            if (attackTimeMax > 0) {
                float attackTime = user.roundabout$getAttackTime();
                float finalATime = attackTime / attackTimeMax;
                if (finalATime <= 1) {
                    user.roundabout$getStandPowers().setAttackTime((attackTimeMax + 1));
                    user.roundabout$getStandPowers().setActivePowerPhase((byte) 0);
                }
            }
        } else if (context == PacketDataIndex.SINGLE_STAND_TRIGGER) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingCrimson pkc) {
                if (pkc.isUsingEpitaph()) {
                    pkc.epitaph();
                }
            }
        } else if (context == PacketDataIndex.SINGLE_STAND_TRIGGER_2) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingCrimson pkc) {
                if (pkc.isUsingTimeErase()) {
                    pkc.timeErase();
                }
            }
        } else if (context == PacketDataIndex.RELOAD_GUN) {
            if (player.getUseItem().getItem() instanceof FirearmItem fm) {

                FirearmItem.cycleReload = true;
                ItemStack stack = player.getUseItem();
                InteractionHand hand = InteractionHand.MAIN_HAND;
                if (ItemStack.isSameItemSameTags(player.getMainHandItem(), stack)) {
                    hand = InteractionHand.MAIN_HAND;
                } else if (ItemStack.isSameItemSameTags(player.getOffhandItem(), stack)) {
                    hand = InteractionHand.OFF_HAND;
                }
                fm.use(player.level(), player, hand);
                FirearmItem.cycleReload = false;
            }
        } else if (context == PacketDataIndex.EXIT_GER_CUTSCENE) {
            if (PowerTypes.getPlaneOfExisting(player) == 13) {
                PowerTypes.setPlaneOfExisting(player, (byte) 0);
            }
        } else if (context == PacketDataIndex.QUERY_SPIN_UPDATE) {
            if (player != null) {
                S2CPacketUtil.beamSpinData(player);
            }
        } else if (context == PacketDataIndex.QUERY_POWER_UPDATE) {
            if (player != null) {
                ((IPowersPlayer) player).rdbt$getPowers().serverQueried3();
            }
        } else if (context == PacketDataIndex.CANCEL_SUMMON_PUNCH) {
            if (player != null) {
                if (((StandUser)player).roundabout$getStandPowers() instanceof NewPunchingStand pgs){
                    pgs.summonPunchTicks = 0;
                }
            }
        } else if (context == PacketDataIndex.ARE_WE_CLASHIIIING_ARE_WE_THERE_YET) {
            if (player != null) {
                if (!((StandUser)player).roundabout$getStandPowers().isClashing()){
                    ((StandUser)player).roundabout$getStandPowers().endClash2();
                }
            }
        }
    }

    public static Direction getDirectionFromInt(int integer) {
        if (integer == 0)
            return Direction.UP;
        if (integer == 1)
            return Direction.DOWN;
        if (integer == 2)
            return Direction.NORTH;
        if (integer == 3)
            return Direction.SOUTH;
        if (integer == 4)
            return Direction.EAST;

        return Direction.WEST;
    }

    public static int getIntFromDirection(Direction dir) {
        if (dir == Direction.UP)
            return 0;
        if (dir == Direction.DOWN)
            return 1;
        if (dir == Direction.NORTH)
            return 2;
        if (dir == Direction.SOUTH)
            return 3;
        if (dir == Direction.EAST)
            return 4;

        return 5;
    }
    public static boolean getIsGamemodeApproriateForObtainment(Entity Li) {
        if (Li != null && !Li.level().isClientSide()) {
            if ((!(Li instanceof Player) || (((ServerPlayer) Li).gameMode.getGameModeForPlayer() != GameType.SPECTATOR
                    && ((ServerPlayer) Li).gameMode.getGameModeForPlayer() != GameType.ADVENTURE))
                    && Li.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)
                    && Li.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING_OBTAINMENT)) {
                if (PowerTypes.isExistentiallyElsewhere(Li) && !PowerTypes.canInteractInExistence(Li)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
    public static boolean getIsGamemodeApproriateForGrief(Entity Li) {
        if (Li != null && !Li.level().isClientSide()) {
            if ((!(Li instanceof Player) || (((ServerPlayer) Li).gameMode.getGameModeForPlayer() != GameType.SPECTATOR
                    && ((ServerPlayer) Li).gameMode.getGameModeForPlayer() != GameType.ADVENTURE))
                    && Li.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
                if (PowerTypes.isExistentiallyElsewhere(Li) && !PowerTypes.canInteractInExistence(Li)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static boolean isVampireBurnTick(LivingEntity ent) {
        if (ent.level().isDay() && !ent.level().isClientSide) {
            float $$0 = ent.getLightLevelDependentMagicValue();
            BlockPos $$1 = BlockPos.containing(ent.getEyePosition().x, ent.getEyePosition().y, ent.getEyePosition().z);
            if ($$0 > 0.5F && ent.level().random.nextFloat() * 30.0F < ($$0 - 0.4F) * 2.0F
                    && ent.level().canSeeSky($$1)) {
                return true;
            }
        }

        return false;
    }

    public static boolean isUsingSnubnose(Player player) {
        if (player.getUseItem().getItem() instanceof SnubnoseRevolverItem) {
            return true;
        }
        return false;
    }

    /**
     * A generalized packet for sending floats to the server. Context is what to do
     * with the data byte
     */
    public static void handleFloatPacketC2S(Player player, float data, byte context) {
        if (context == PacketDataIndex.FLOAT_VELOCITY_BARBED_WIRE) {
            data*=0.5F;
            data = Math.min(data, 12F);
            if (player.getVehicle() != null) {
                if (player.getVehicle().hurt(ModDamageTypes.of(player.level(), ModDamageTypes.BARBED_WIRE), data)) {
                    MainUtil.makeBleed(player.getVehicle(), 0, 200, null);
                }
            } else {
                if (player.hurt(ModDamageTypes.of(player.level(), ModDamageTypes.BARBED_WIRE), data)) {
                    MainUtil.makeBleed(player, 0, 200, null);
                }
            }
        } else if (context == PacketDataIndex.FLOAT_STAR_FINGER_SIZE) {
            if (((StandUser) player).roundabout$getStand() instanceof StarPlatinumEntity SP) {
                SP.setFingerLength(data);
            }
        } else if (context == PacketDataIndex.FLOAT_DISTANCE_OUT) {
            IPlayerEntity ple = (IPlayerEntity) player;
            ple.roundabout$setDistanceOut(data);
        } else if (context == PacketDataIndex.FLOAT_SIZE_PERCENT) {
            IPlayerEntity ple = (IPlayerEntity) player;
            ple.roundabout$setSizePercent(data);
        } else if (context == PacketDataIndex.FLOAT_IDLE_ROTATION) {
            IPlayerEntity ple = (IPlayerEntity) player;
            ple.roundabout$setIdleRotation(data);
        } else if (context == PacketDataIndex.FLOAT_IDLE_Y_OFFSET) {
            IPlayerEntity ple = (IPlayerEntity) player;
            ple.roundabout$setIdleYOffset(data);
        } else if (context == PacketDataIndex.FLOAT_UPDATE_STAND_MOVE) {
            ((StandUser) player).roundabout$getStandPowers().updateMove(data);
        } else if (context == PacketDataIndex.FLOAT_BIG_JUMP) {
            ((StandUser) player).roundabout$setBigJump(true);
            ((StandUser) player).roundabout$setBigJumpCurrentProgress(data);
        } else if (context == PacketDataIndex.FLOAT_BIG_JUMP_CANCEL) {
            ((StandUser) player).roundabout$setBigJump(false);
            ((StandUser) player).roundabout$setBigJumpCurrentProgress(data);
        } else if (context == PacketDataIndex.FLOAT_MOLD_STARTING_Y_POS) {
            ((StandUser) player).roundabout$setStartingYpos(data);
        }
    }

    public static boolean isCollidingWithAnyBlock(Entity entity) {
        Level level = entity.level();
        AABB box = entity.getBoundingBox();

        for (VoxelShape shape : level.getBlockCollisions(entity, box)) {
            if (!shape.isEmpty()) {
                return true;
            }
        }

        return false;
    }

    @SuppressWarnings("deprecation")
    public static void handleIntPacketC2S(Player player, int data, byte context) {
        if (context == PacketDataIndex.INT_GLAIVE_TARGET) {
            Entity target = player.level().getEntity(data);

            target.hurt(ModDamageTypes.of(player.level(), ModDamageTypes.GLAIVE), data);
        } else if (context == PacketDataIndex.INT_TS_TIME) {
            if (((StandUser) player).roundabout$getStandPowers().getChargedTSTicks() > data) {
                ((StandUser) player).roundabout$getStandPowers().setChargedTSTicks(data);
            }
        } else if (context == PacketDataIndex.INT_RIDE_TICKS) {
            ((StandUser) player).roundabout$setRestrainedTicks(data);
        } else if (context == PacketDataIndex.INT_STAND_ATTACK) {
            Entity target = player.level().getEntity(data);
            ((StandUser) player).roundabout$getStandPowers().handleStandAttack(player, target);
        } else if (context == PacketDataIndex.INT_STAND_ATTACK_2) {
            Entity target = player.level().getEntity(data);
            ((StandUser) player).roundabout$getStandPowers().handleStandAttack2(player, target);
        } else if (context == PacketDataIndex.INT_ANCHOR_PLACE) {
            IPlayerEntity ple = (IPlayerEntity) player;
            ple.roundabout$setAnchorPlace(data);
        } else if (context == PacketDataIndex.INT_ANCHOR_PLACE_ATTACK) {
            IPlayerEntity ple = (IPlayerEntity) player;
            ple.roundabout$setAnchorPlaceAttack(data);
        } else if (context == PacketDataIndex.INT_UPDATE_MOVE) {
            ((StandUser) player).roundabout$getStandPowers().updateIntMove(data);
        } else if (context == PacketDataIndex.INT_WHITE_ALBUM_ACCELERATION) {
            if (player != null) {
                StandUser user = ((StandUser) player);
                if (user.roundabout$getStandPowers() instanceof PowersWhiteAlbum pwa) {
                    pwa.setAcceleration(data);
                }
            }
        } else if (context == PacketDataIndex.INT_UPDATE_PILOT) {
            StandEntity SE = ((StandUser) player).roundabout$getStand();
            Entity target = player.level().getEntity(data);
            if (target != null) {
                if (!isCollidingWithAnyBlock(target) || (target instanceof TuskHoleEntity) ) {
                    ((StandUser) player).roundabout$getStandPowers().setPiloting(data);
                }
            } else {
                ((StandUser) player).roundabout$getStandPowers().setPiloting(data);
            }
        } else if (context == PacketDataIndex.INT_INDEX_OF_VISAGE_LEVEL) {
            if (ModItems.getVisageStore().size() >= data) {
                VisageStoreEntry entry = ModItems.getVisageStore().get(data);
                if (player.experienceLevel >= entry.costL) {
                    addItem(player, entry.stack.copy());
                    player.giveExperienceLevels(-entry.costL);

                    SoundEvent $$6 = ModSounds.CINDERELLA_SPARKLE_EVENT;
                    player.level().playSound(null, BlockPos.containing(player.position()), $$6, SoundSource.BLOCKS, 1F,
                            1F);
                }
            }
        } else if (context == PacketDataIndex.INT_INDEX_OF_VISAGE_EMERALDS) {
            if (ModItems.getVisageStore().size() >= data) {
                VisageStoreEntry entry = ModItems.getVisageStore().get(data);
                int i = 0;
                for (int $$5 = 0; $$5 < player.getInventory().getContainerSize(); ++$$5) {
                    ItemStack $$6 = player.getInventory().getItem($$5);
                    if ($$6.getItem().equals(Items.EMERALD)) {
                        i += $$6.getCount();
                    }
                }
                if (i >= entry.costE) {
                    addItem(player, entry.stack.copy());
                    int j = 0;
                    for (int $$5 = 0; $$5 < player.getInventory().getContainerSize(); ++$$5) {
                        ItemStack $$6 = player.getInventory().getItem($$5);
                        if ($$6.getItem().equals(Items.EMERALD)) {
                            int ct = $$6.getCount();
                            if ((j + ct) > entry.costE) {
                                $$6.shrink(entry.costE);
                                j += entry.costE;
                            } else {
                                $$6.shrink(ct);
                                j += ct;
                            }
                        }
                        if (j >= entry.costE) {
                            break;
                        }
                    }

                    SoundEvent $$6 = ModSounds.CINDERELLA_SPARKLE_EVENT;
                    player.level().playSound(null, BlockPos.containing(player.position()), $$6, SoundSource.BLOCKS, 1F,
                            1F);
                }
            }
        } else if (context == PacketDataIndex.INT_RELLA_START) {
            Entity target = player.level().getEntity(data);
            if (target instanceof Aesthetician aes && aes.getTarget() == null) {
                S2CPacketUtil.sendGenericIntToClientPacket(player, PacketDataIndex.AESTHETICIAN_OPEN, data);
                aes.addPlayerToList(player);
            }
        } else if (context == PacketDataIndex.INT_RELLA_CANCEL) {
            Entity target = player.level().getEntity(data);
            if (target instanceof Aesthetician aes) {
                aes.removePlayerFromList(player);
            }
        } else if (context == PacketDataIndex.INT_GRAVITY_FLIP) {
            StandPowers powers = ((StandUser) player).roundabout$getStandPowers();
            Direction cd = MainUtil.getDirectionFromInt(data);
            ((IGravityEntity) player).roundabout$setGravityDirection(cd);
            if (powers instanceof PowersWalkingHeart pw) {
                pw.setHeelDirection(cd);
                pw.justFlippedTicks = 5;
            } else if (powers instanceof PowersDiverDown pdd) {
                pdd.setHeelDirection(cd);
                pdd.justFlippedTicks = 5;
            }
        } else if (context == PacketDataIndex.INT_GRAVITY_FLIP_2) {
            StandPowers powers = ((StandUser) player).roundabout$getStandPowers();
            Direction cd = MainUtil.getDirectionFromInt(data);
            if (powers instanceof PowersWalkingHeart pw) {
                if (!player.level().isClientSide()) {
                    player.level().playSound(null, player.blockPosition(), ModSounds.WALL_LATCH_EVENT,
                            SoundSource.PLAYERS, 1F, 1f);

                }
                pw.toggleSpikes(true);
                pw.setHeelDirection(cd);
                pw.justFlippedTicks = 7;
            } else if (powers instanceof PowersDiverDown pdd) {
                if (!player.level().isClientSide()) {
                    player.level().playSound(null, player.blockPosition(), ModSounds.WALL_LATCH_EVENT,
                            SoundSource.PLAYERS, 1F, 1f);
                }
                pdd.toggleZip(true);
                pdd.setHeelDirection(cd);
                pdd.justFlippedTicks = 10;
            }
            ((IGravityEntity) player).roundabout$setGravityDirection(cd);
        } else if (context == PacketDataIndex.INT_GRAVITY_FLIP_3) {
            FatePowers powers = ((IFatePlayer) player).rdbt$getFatePowers();
            Direction cd = MainUtil.getDirectionFromInt(data);
            if (powers instanceof VampiricFate vf) {
                vf.canLatchOntoWall();
                if (vf.saveState != null) {
                    player.level().playSound(
                            null,
                            player.blockPosition(),
                            vf.saveState.getSoundType().getBreakSound(),
                            SoundSource.PLAYERS,
                            1.0F,
                            0.9F);
                    vf.blockBreakParticles(vf.saveState.getBlock(),
                            new Vec3(player.getX(),
                                    player.getY(),
                                    player.getZ()));
                }
                vf.setWallWalkDirection(cd);
                vf.justFlippedTicks = 7;
                player.level().playSound(null, player.blockPosition(), ModSounds.VAMPIRE_WALL_GRIP_EVENT,
                        SoundSource.PLAYERS, 2F, 1f);
            }
            ((IGravityEntity) player).roundabout$setGravityDirection(cd);
        } else if (context == PacketDataIndex.INT_GRAVITY_FLIP_4) {
            FatePowers powers = ((IFatePlayer) player).rdbt$getFatePowers();
            Direction cd = MainUtil.getDirectionFromInt(data);
            if (powers instanceof VampiricFate vf) {
                vf.setWallWalkDirection(cd);
                vf.justFlippedTicks = 5;
            }
            ((IGravityEntity) player).roundabout$setGravityDirection(cd);
        } else if (context == PacketDataIndex.INT_MOLD_JUMP_TICKS) {
            ((StandUser) player).roundabout$setJumpImunityTicks(data);
        } else if (context == PacketDataIndex.INT_MOLD_GOING_DOWN) {
            ((StandUser) player).roundabout$setGoingDown(data == 1);
        } else if (context == PacketDataIndex.MELEE_SWAP) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof
                    NewPunchingStand ps){
                ps.swappedNerf = data;
            }
        } else if (context == PacketDataIndex.D4C_ORDER_MINION) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof
            PowersD4C powersD4C){
                Entity entity = player.level().getEntity(data);
                if (entity instanceof D4CCloneEntity d4CClone){
                    powersD4C.taskMinion(d4CClone);
                }
            }
        } else if (context == PacketDataIndex.INT_VAMPIRE_SKILL_BUY) {
            VampireData vdata = ((IPlayerEntity) player).rdbt$getVampireData();
            if (vdata.getPoints() > 0) {
                if (data == 1) {
                    if (vdata.strengthLevel < VampireData.strengthMaxLevel) {
                        vdata.setStrengthLevel(vdata.strengthLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 2) {
                    if (vdata.dexterityLevel < VampireData.dexterityMaxLevel) {
                        vdata.setDexterityLevel(vdata.dexterityLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 3) {
                    if (vdata.resilienceLevel < VampireData.reslienceMaxLevel) {
                        vdata.setResilienceLevel(vdata.resilienceLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 4) {
                    if (vdata.hypnotismLevel < VampireData.hypnotismMaxLevel) {
                        vdata.setHypnotismLevel(vdata.hypnotismLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 5) {
                    if (vdata.superHearingLevel < VampireData.superHearingMaxLevel) {
                        vdata.setSuperHearingLevel(vdata.superHearingLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 6) {
                    if (vdata.bloodSpeedLevel < VampireData.bloodSpeedMaxLevel) {
                        vdata.setBloodSpeedLevel(vdata.bloodSpeedLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 7) {
                    if (vdata.graftingLevel < VampireData.graftingMaxLevel) {
                        vdata.setGraftingLevel(vdata.graftingLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 8) {
                    if (vdata.fleshBudLevel < VampireData.fleshBudMaxLevel) {
                        vdata.setFleshBudLevel(vdata.fleshBudLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 9) {
                    if (vdata.daggerSplatterLevel < VampireData.daggerSplatterMaxLevel) {
                        vdata.setDaggerSplatterLevel(vdata.daggerSplatterLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 10) {
                    if (vdata.jumpLevel < VampireData.jumpMaxLevel) {
                        vdata.setJumpLevel(vdata.jumpLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 11) {
                    if (vdata.ripperEyesLevel < VampireData.ripperEyesMaxLevel) {
                        vdata.setRipperEyesLevel(vdata.ripperEyesLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                } else if (data == 12) {
                    if (vdata.freezeLevel < VampireData.freezeMaxLevel) {
                        vdata.setFreezeLevel(vdata.freezeLevel + 1);
                        S2CPacketUtil.beamVampireData(player);
                    }
                }
            }
        } else if (context == PacketDataIndex.DIVE_DOWN) {

            if (((StandUser) player).roundabout$getStandPowers() instanceof
                    PowersDiverDown ps){
                ps.completeDive2(player.level().getEntity(data));
            }
        } else if (context == PacketDataIndex.INT_HALLOWED_PARTS_EXTRACT) {
            IPlayerEntity playerData = (IPlayerEntity) player;
            HallowedData hdata = playerData.rdbt$getHallowedData();
            boolean removed = false;

            if (data == 1) {
                if (hdata.removePart(CorpseParts.HEART)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 2) {
                if (hdata.removePart(CorpseParts.LEFT_ARM)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 3) {
                if (hdata.removePart(CorpseParts.RIGHT_ARM)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 4) {
                if (hdata.removePart(CorpseParts.RIGHT_EYE)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 5) {
                if (hdata.removePart(CorpseParts.LEFT_EYE)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 6) {
                if (hdata.removePart(CorpseParts.LEGS)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 7) {
                if (hdata.removePart(CorpseParts.TORSO)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 8) {
                if (hdata.removePart(CorpseParts.SPINE)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 9) {
                if (hdata.removePart(CorpseParts.EARS)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            } else if (data == 10) {
                if (hdata.removePart(CorpseParts.HEAD)) {
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RIGHT_EYE));
                    removed = true;
                }
            }

            if (removed) {
                if (hdata.getObtainedCount() == 0) {
                    if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
                        spin.stopBallPilotServer();
                    }
                    playerData.roundabout$setFate((byte) FateTypes.HUMAN.ordinal());
                }
                S2CPacketUtil.beamHallowedData(player);
            }
        }
    }

    public static void addItem(Player player, ItemStack stack) {
        ItemEntity $$4 = new ItemEntity(player.level(), player.getEyePosition().x,
                player.getEyePosition().y, player.getEyePosition().z,
                stack);
        $$4.setPickUpDelay(0);
        $$4.setThrower(player.getUUID());
        player.level().addFreshEntity($$4);
    }

    public static void syncActivePower(Player pl, byte activePower) {

        StandPowers powers = ((StandUser) pl).roundabout$getStandPowers();

        if (powers.activePower != activePower) {
            if (activePower == PowerIndex.NONE) {
                powers.setAttackTimeDuring(-1);
            } else {
                powers.setAttackTimeDuring(0);
            }
        }
        powers.updateMovesFromPacket(activePower);
        powers.setActivePower(activePower);
        powers.kickStartClient();

    }

    public static void syncActivePowerFate(Player pl, byte activePower) {

        FatePowers powers = ((IFatePlayer) pl).rdbt$getFatePowers();

        if (powers.activePower != activePower) {
            if (activePower == PowerIndex.NONE) {
                powers.setAttackTimeDuring(-1);
            } else {
                powers.setAttackTimeDuring(0);
            }
        }
        powers.updateMovesFromPacket(activePower);
        powers.setActivePower(activePower);
        powers.kickStartClient();

    }

    public static void syncActivePowerPowers(Player pl, byte activePower) {

        // FILL THIS IN FOR POWERS

        GeneralPowers powers = ((IPowersPlayer) pl).rdbt$getPowers();

        if (powers.activePower != activePower) {
            if (activePower == PowerIndex.NONE) {
                powers.setAttackTimeDuring(-1);
            } else {
                powers.setAttackTimeDuring(0);
            }
        }
        powers.updateMovesFromPacket(activePower);
        powers.setActivePower(activePower);
        powers.kickStartClient();

    }

    public static void syncCooldownsForAttacks(int attackTime, int attackTimeMax, int attackTimeDuring,
            byte activePower, byte activePowerPhase, Player pl) {

        StandPowers powers = ((StandUser) pl).roundabout$getStandPowers();

        if (powers.activePower != activePower) {
            if (activePower == PowerIndex.NONE) {
                powers.setAttackTimeDuring(-1);
            } else {
                powers.setAttackTimeDuring(0);
            }
        }
        powers.updateMovesFromPacket(activePower);
        powers.setActivePower(activePower);
        powers.kickStartClient();
    }

    public static Entity raytraceEntity(Level world, LivingEntity player, double maxDistance) {
        Vec3 eyePos = player.getEyePosition(1.0F); // player.getEyePosition(float)
        Vec3 lookVec = player.getViewVector(1.0F); // player.getViewVector(float)
        Vec3 reachVec = eyePos.add(lookVec.scale(maxDistance)); // end point of the ray

        // Raytrace blocks first
        ClipContext blockContext = new ClipContext(
                eyePos,
                reachVec,
                ClipContext.Block.OUTLINE,
                ClipContext.Fluid.NONE,
                player);

        BlockHitResult blockHit = world.clip(blockContext);
        double blockHitDistance = blockHit != null
                ? blockHit.getLocation().distanceTo(eyePos)
                : maxDistance;

        // Search for potential target entities in bounding box
        AABB box = player.getBoundingBox().expandTowards(lookVec.scale(maxDistance)).inflate(1.0);
        List<Entity> candidates = world.getEntities(player, box,
                (e) -> e instanceof LivingEntity && e.isPickable() && e.isAlive());

        Entity closest = null;
        double closestDistance = blockHitDistance;

        for (Entity entity : candidates) {
            AABB aabb = entity.getBoundingBox().inflate(0.3); // widen the target hit box a bit
            Optional<Vec3> hitOptional = aabb.clip(eyePos, reachVec);

            if (hitOptional.isPresent()) {
                double hitDistance = eyePos.distanceTo(hitOptional.get());
                if (hitDistance < closestDistance) {
                    closestDistance = hitDistance;
                    closest = entity;
                }
            }
        }

        return closest; // null if no valid hit
    }

    public static Entity raytraceEntityStand(Level world, LivingEntity player, double maxDistance) {

        Vec3 eyePos = player.getEyePosition(1.0F); // player.getEyePosition(float)
        Vec3 lookVec = player.getViewVector(1.0F); // player.getViewVector(float)
        Vec3 reachVec = eyePos.add(lookVec.scale(maxDistance)); // end point of the ray

        // Raytrace blocks first
        ClipContext blockContext = new ClipContext(
                eyePos,
                reachVec,
                ClipContext.Block.OUTLINE,
                ClipContext.Fluid.NONE,
                player);

        BlockHitResult blockHit = world.clip(blockContext);
        double blockHitDistance = blockHit != null
                ? blockHit.getLocation().distanceTo(eyePos)
                : maxDistance;

        // Search for potential target entities in bounding box
        AABB box = player.getBoundingBox().expandTowards(lookVec.scale(maxDistance)).inflate(1.0);
        List<Entity> candidates = world.getEntities(player, box,
                (e) -> e instanceof Entity && e.isPickable() && e.isAlive());

        Entity closest = null;
        double closestDistance = blockHitDistance;

        for (Entity entity : candidates) {
            AABB aabb = entity.getBoundingBox().inflate(0.3); // widen the target hit box a bit
            Optional<Vec3> hitOptional = aabb.clip(eyePos, reachVec);

            if (hitOptional.isPresent()) {
                double hitDistance = eyePos.distanceTo(hitOptional.get());
                if (hitDistance < closestDistance && !entity.isSpectator() && MainUtil.isStandPickable(entity)
                        && !entity.isInvulnerable()
                        && !entity.hasPassenger(player)) {
                    closestDistance = hitDistance;
                    closest = entity;
                }
            }
        }

        return closest; // null if no valid hit
    }

    public static Entity pick(Entity self, double distance) {
        float choose = 1;
        if (self.level().isClientSide()) {
            choose = ClientUtil.getFrameTime() % 1;
        }
        HitResult pick = self.pick(distance, choose, false);
        Vec3 $$3 = self.getEyePosition(choose);
        boolean $$4 = false;
        int $$5 = 3;
        double $$6 = distance;
        if (distance > 3.0) {
            $$4 = true;
        }

        $$6 *= $$6;
        if (pick != null) {
            $$6 = pick.getLocation().distanceToSqr($$3);
        }

        Vec3 $$7 = self.getViewVector(1.0F);
        Vec3 $$8 = $$3.add($$7.x * distance, $$7.y * distance, $$7.z * distance);
        AABB $$10 = self.getBoundingBox().expandTowards($$7.scale(distance)).inflate(1.0, 1.0, 1.0);
        EntityHitResult $$11 = ProjectileUtil.getEntityHitResult(self, $$3, $$8, $$10,
                $$0x -> !$$0x.isSpectator() && MainUtil.isStandPickable($$0x) && !$$0x.isInvulnerable()
                        && !$$0x.hasPassenger(self),
                $$6);
        if ($$11 != null) {
            Entity $$12 = $$11.getEntity();
            Vec3 $$13 = $$11.getLocation();
            double $$14 = $$3.distanceToSqr($$13);
            if ($$4 && $$14 > distance*distance) {
                pick = BlockHitResult.miss($$13, Direction.getNearest($$7.x, $$7.y, $$7.z), BlockPos.containing($$13));
            } else if ($$14 < $$6 || pick == null) {
                return $$12;
            }
        }
        return null;
    }

    public static boolean isHoldingRoadRoller(Entity ent) {
        if (ent instanceof LivingEntity LE) {
            ItemStack hand = LE.getMainHandItem();
            ItemStack offHand = LE.getOffhandItem();
            if ((!hand.isEmpty() && hand.getItem() instanceof RoadRollerItem)
                    || (!offHand.isEmpty() && offHand.getItem() instanceof RoadRollerItem)) {
                return true;
            }
        }
        return false;
    }

    public static Boolean isInMold(Entity entity) {
        if (entity instanceof LivingEntity LE) {
            return ((StandUser) LE).getMoldTicks() > 0;
        }
        return false;
    }

    public static byte getMoldSkin(Entity ent) {
        if (ent instanceof LivingEntity LE) {
            return ((StandUser) LE).getMoldSkin();
        }
        return PowersGreenDay.PART_FIVE_GREEN_DAY;
    }

    public static Boolean isInPurpleHaze(Entity entity) {
        if (entity instanceof LivingEntity LE) {
            return ((StandUser) LE).getPurpleHazeTicks() > 0;
        }
        return false;
    }
    public static byte getPurpleHazeSkin(Entity entity) {
        if (entity instanceof LivingEntity LE) {
            return ((StandUser) LE).getPurpleHazeSkin();
        }
        return PurpleHazeEntity.ANIME;
    }
    public static Boolean isInDistortionHaze(Entity entity) {
        if (entity instanceof LivingEntity LE) {
            return ((StandUser) LE).getDistortionHazeTicks() > 0;
        }
        return false;
    }

    public static Entity raytraceEntityStandThroughWalls(Level world, LivingEntity player, double maxDistance) {

        Vec3 eyePos = player.getEyePosition(1.0F); // player.getEyePosition(float)
        Vec3 lookVec = player.getViewVector(1.0F); // player.getViewVector(float)
        Vec3 reachVec = eyePos.add(lookVec.scale(maxDistance)); // end point of the ray

        // Raytrace blocks first
        ClipContext blockContext = new ClipContext(
                eyePos,
                reachVec,
                ClipContext.Block.OUTLINE,
                ClipContext.Fluid.NONE,
                player);

        BlockHitResult blockHit = world.clip(blockContext);
        double blockHitDistance = maxDistance;

        //
        // Search for potential target entities in bounding box
        AABB box = player.getBoundingBox().expandTowards(lookVec.scale(maxDistance)).inflate(1.0);
        List<Entity> candidates = world.getEntities(player, box,
                (e) -> e instanceof Entity && e.isPickable() && e.isAlive());

        Entity closest = null;
        double closestDistance = blockHitDistance;

        for (Entity entity : candidates) {
            AABB aabb = entity.getBoundingBox().inflate(0.3); // widen the target hit box a bit
            Optional<Vec3> hitOptional = aabb.clip(eyePos, reachVec);

            if (hitOptional.isPresent()) {
                double hitDistance = eyePos.distanceTo(hitOptional.get());
                if (hitDistance < closestDistance && !entity.isSpectator() && MainUtil.isStandPickable(entity)
                        && !entity.isInvulnerable()
                        && !entity.hasPassenger(player)) {
                    closestDistance = hitDistance;
                    closest = entity;
                }
            }
        }

        return closest; // null if no valid hit
    }

    public static Entity raytraceGroundThingsThroughWalls(Level world, LivingEntity player, double maxDistance) {

        Vec3 eyePos = player.getEyePosition(1.0F); // player.getEyePosition(float)
        Vec3 lookVec = player.getViewVector(1.0F); // player.getViewVector(float)
        Vec3 reachVec = eyePos.add(lookVec.scale(maxDistance)); // end point of the ray

        // Raytrace blocks first
        ClipContext blockContext = new ClipContext(
                eyePos,
                reachVec,
                ClipContext.Block.OUTLINE,
                ClipContext.Fluid.NONE,
                player);

        BlockHitResult blockHit = world.clip(blockContext);
        double blockHitDistance = maxDistance;

        //
        // Search for potential target entities in bounding box
        AABB box = player.getBoundingBox().expandTowards(lookVec.scale(maxDistance)).inflate(1.0);
        List<Entity> candidates = world.getEntities(player, box,
                (e) -> e instanceof Entity && e.isAlive()); // removed pickable here

        Entity closest = null;
        double closestDistance = blockHitDistance;

        for (Entity entity : candidates) {
            AABB aabb = entity.getBoundingBox().inflate(0.3); // widen the target hit box a bit
            Optional<Vec3> hitOptional = aabb.clip(eyePos, reachVec);

            if (hitOptional.isPresent()) {
                double hitDistance = eyePos.distanceTo(hitOptional.get());
                if (hitDistance < closestDistance && entity instanceof GroundPathfindingStandAttackEntity) {
                    closestDistance = hitDistance;
                    closest = entity;
                }
            }
        }

        return closest; // null if no valid hit
    }

    public static boolean isUnremovableDisc(ItemStack itemStack) {
        CompoundTag tag = itemStack.getTagElement("Special");
        return tag != null;
    }

    public static boolean isTraitorDisc(ItemStack itemStack) {
        CompoundTag tag = itemStack.getTagElement("Special");
        if (tag != null) {
            return tag.getByte("Type") == (byte) 1;
        }
        return false;
    }

    public static byte getWornStandIdleSafe(StandUser user, Class<? extends StandPowers> SP) {
        byte idle = (byte)0;

        if (user.roundabout$getStandPowers() != null && user.roundabout$getStandPowers().getClass().equals(SP)) {
            idle = user.roundabout$getIdlePos();
        }else {
            idle = user.roundabout$getPreviousPose();
        }

        return idle;
    }

    public static byte getWornStandSkinSafe(StandUser user, Class<? extends StandPowers> SP) {
        byte idle = (byte)0;

        if (user.roundabout$getStandPowers() != null && user.roundabout$getStandPowers().getClass().equals(SP)) {
            idle = user.roundabout$getStandSkin();
        }else if (user.roundabout$getPreviousStandPowers() != null && user.roundabout$getPreviousStandPowers().getClass().equals(SP)) {
            idle = user.roundabout$getPreviousSkin();
        }

        return idle;
    }
    public static int getWornStandVanishticksSafe(StandUser user, Class<? extends StandPowers> SP) {
        int heyticks = 0;

        if (user.roundabout$getStandPowers() != null && user.roundabout$getStandPowers().getClass().equals(SP)) {
            heyticks = user.roundabout$getCurrentStandVanishTicks();
        }else if (user.roundabout$getPreviousStandPowers() != null && user.roundabout$getPreviousStandPowers().getClass().equals(SP)) {
            heyticks = user.roundabout$getPreviousStandVanishTicks();
        }

        return heyticks;
    }

    public static ResourceLocation getPlayerSkinWithRespectToVisage(Player player) {

        if (player instanceof AbstractClientPlayer lpe) {

            IPlayerEntity pl = ((IPlayerEntity) player);
            ItemStack visage = pl.roundabout$getMaskSlot();
            if (Objects.nonNull(visage)) {

                if (FateTypes.isZombie(player)) {
                    if (FateTypes.isUndisguisedZombie(player)) {
                        if (visage.getItem() instanceof MaskItem MI) {
                            if (!visage.getItem().equals(ModItems.RAT_MASK)
                                    && !visage.getItem().equals(ModItems.BLANK_MASK)
                                    && !visage.getItem().equals(ModItems.MODIFICATION_MASK)) {
                                return new ResourceLocation(Roundabout.MOD_ID, "textures/entity/visage/zombie_skins/"
                                        + MI.visageData.generateVisageData(player).getSkinPath() + ".png");
                            }
                        }
                        PlayerModel pm = ClientUtil.getPlayerModel(player);
                        if (pm != null && (((IPlayerModel) pm).roundabout$getSlim())) {
                            return (StandIcons.ZOMBIE_SKIN_SLIM);
                        } else {
                            return (StandIcons.ZOMBIE_SKIN);
                        }
                    }
                }

                if (visage.getItem() instanceof MaskItem MI) {
                    if (!visage.getItem().equals(ModItems.RAT_MASK) && !visage.getItem().equals(ModItems.BLANK_MASK)
                            && !visage.getItem().equals(ModItems.MODIFICATION_MASK)) {
                        return new ResourceLocation(Roundabout.MOD_ID, "textures/entity/visage/player_skins/"
                                + MI.visageData.generateVisageData(player).getSkinPath() + ".png");
                    }
                }
            }
        }
        if (player.getGameProfile() != null) {
            if (!player.getGameProfile().isComplete()) {
                return new ResourceLocation(Roundabout.MOD_ID, "textures/stand/green_day/part_four_green_day.png");
            } else {
                final Minecraft minecraft = Minecraft.getInstance();
                SkinManager skinManager = minecraft.getSkinManager();
                final Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> loadSkinFromCache = skinManager
                        .getInsecureSkinInformation(player.getGameProfile()); // returned map may or may not be typed
                if (loadSkinFromCache.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                    return skinManager.registerTexture(loadSkinFromCache.get(MinecraftProfileTexture.Type.SKIN),
                            MinecraftProfileTexture.Type.SKIN);
                } else {
                    return DefaultPlayerSkin.getDefaultSkin(player.getGameProfile().getId());
                }
            }
        }

        return new ResourceLocation(Roundabout.MOD_ID, "textures/stand/green_day/part_four_green_day.png");
    }

    /**This one is for when you don't want visages/modifications to the skin*/
    public static ResourceLocation getPlayerSkin(Player player) {
        if (player instanceof AbstractClientPlayer lpe) {
            IPlayerEntity pl = ((IPlayerEntity) player);
            if (player.getGameProfile() != null) {
                if (!player.getGameProfile().isComplete()) {
                    return new ResourceLocation(Roundabout.MOD_ID, "textures/stand/green_day/part_four_green_day.png");
                } else {
                    final Minecraft minecraft = Minecraft.getInstance();
                    SkinManager skinManager = minecraft.getSkinManager();
                    final Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> loadSkinFromCache = skinManager
                            .getInsecureSkinInformation(player.getGameProfile()); // returned map may or may not be typed
                    if (loadSkinFromCache.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                        return skinManager.registerTexture(loadSkinFromCache.get(MinecraftProfileTexture.Type.SKIN),
                                MinecraftProfileTexture.Type.SKIN);
                    } else {
                        return DefaultPlayerSkin.getDefaultSkin(player.getGameProfile().getId());
                    }
                }
            }
        }
        return new ResourceLocation(Roundabout.MOD_ID, "textures/stand/green_day/part_four_green_day.png");
    }

    public static BlockHitResult getMotionPath(Entity entity, float distOut) {
        Vec3 vec3d = entity.getEyePosition(1f);
        Vec3 vec3d2 = entity.getDeltaMovement();
        return entity.level().clip(new ClipContext(vec3d, vec3d.add(vec3d2.x * distOut,
                vec3d2.y * distOut, vec3d2.z * distOut), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE,
                entity));
    }

    public static boolean canBlockGrab(LivingEntity user, BlockPos blockPos) {
        StandUser standUser = ((StandUser) user);
        StandPowers standPower = standUser.roundabout$getStandPowers();
        BlockState state = user.level().getBlockState(blockPos);

        return !MainUtil.isBlockBlacklisted(state)
                && (!(standPower instanceof BlockGrabPreset BGP)
                        || blockPos.distSqr(user.getOnPos()) <= BGP.getGrabRange())
                && state.getBlock().isCollisionShapeFullBlock(state, user.level(), blockPos)
                && !state.is(Blocks.REINFORCED_DEEPSLATE)
                && !(state.getBlock() instanceof InfestedBlock)
                && !user.hasEffect(MobEffects.DIG_SLOWDOWN)
                && !(state.getBlock() instanceof SlabBlock)
                && !(state.getBlock() instanceof FrostedIceBlock)
                && MainUtil.canMineWithAnyInventoryTool(user,state)
                && !(state.getBlock() instanceof BuddingAmethystBlock)
                && state.getBlock().defaultDestroyTime() >= 0 && state.getBlock() != Blocks.NETHERITE_BLOCK;

    }

    public static boolean canBalloonBlock(LivingEntity user, BlockPos blockPos) {
        StandUser standUser = ((StandUser) user);
        StandPowers standPower = standUser.roundabout$getStandPowers();
        BlockState state = user.level().getBlockState(blockPos);

        return !MainUtil.isBlockBlacklisted(state)
                && state.getBlock().isCollisionShapeFullBlock(state, user.level(), blockPos)
                && !state.is(Blocks.REINFORCED_DEEPSLATE)
                && !(state.getBlock() instanceof InfestedBlock)
                && !(state.getBlock() instanceof SlabBlock)
                && !(state.getBlock() instanceof FrostedIceBlock)
                //&& MainUtil.canMineWithAnyInventoryTool(user,state)
                && !(state.getBlock() instanceof BuddingAmethystBlock);
               // && state.getBlock().defaultDestroyTime() >= 0 && state.getBlock() != Blocks.NETHERITE_BLOCK;
    }

    public static boolean isHoldingBanner(Entity entity) {
        if (entity instanceof Player pl) {
            // Only works for mainhand on purpose
            if (((StandUser) pl).roundabout$getStandPowers() instanceof PowersD4C pd4 &&
                    pd4.canHoldBanner) {
                ItemStack stack = pl.getMainHandItem();
                if (stack != null && !stack.isEmpty() && stack.getItem() instanceof BannerItem) {
                    if (!pl.isUsingItem()) {
                        if (!PowerTypes.isInD4CWorld(entity)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean isSpinFlattenPassable(BlockState state) {
        Block block = state.getBlock();
        return block instanceof IronBarsBlock
                || block instanceof FenceBlock
                || block instanceof ChainBlock
                || block instanceof FenceGateBlock
                || block instanceof RodBlock;
    }

    public static boolean isSqueezingThroughBars(Entity entity) {
        AABB box = entity.getBoundingBox().deflate(0.02);
        return BlockPos.betweenClosedStream(box).anyMatch(pos ->
                isSpinFlattenPassable(entity.level().getBlockState(pos)));
    }
}
