package net.hydra.jojomod.util;

import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersOzonBaby;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public class PressureUtil {

    public static boolean hasPressure(Entity entity) {
        return getPressure(entity) != 0;
    }

    public static int getPressure(Entity entity) {
        if (entity instanceof LivingEntity LE) {
            return ((StandUser) LE).roundabout$getPressure();
        }
        return 0;
    }

    public static void setPressure(Entity entity, int pressure) {
        if (entity.level().isClientSide()) {
            return;
        }

        if (entity instanceof LivingEntity LE) {
            ((StandUser) LE).roundabout$setPressure(pressure);
        }
    }

    public static void addPressure(Entity entity, int amount) {
        if (entity.level().isClientSide()) return;
        if (entity instanceof StandEntity) return;

        if (entity instanceof LivingEntity LE) {
            if (amount > 0 && ((StandUser) LE).roundabout$isBubbleEncased()) {
                storedPressure.merge(entity, amount, Integer::sum);
                return;
            }
        }

        setPressure(entity, getPressure(entity) + amount);
    }

    public static void resetPressure(Entity entity) {
        setPressure(entity, 0);
    }
    public static void increaseAttackerPressure(
            LivingEntity victim, DamageSource source) {

        if (victim.level().isClientSide()) {
            return;
        }

        if (victim.getMainHandItem().is(ModBlocks.OZON_BABY.asItem())
                || victim.getOffhandItem().is(ModBlocks.OZON_BABY.asItem())) {

            if (source.getEntity() instanceof LivingEntity attacker
                    && attacker != victim) {

                addPressure(attacker, 10);
            }
        }
    }
    public static void tickPressure(Entity entity) {

        if (entity.level().isClientSide()) {
            return;
        }

        if (!(entity instanceof LivingEntity LE)
                || entity instanceof StandEntity
                || !entity.isAlive()) {
            return;
        }
        if (entity instanceof ServerPlayer player
                && entity.tickCount % 10 == 0) {

            BlockPos housePos = getNearestPressureZone(player);

            S2CPacketUtil.syncOzonBabyPhantom(player, housePos);
        }
        //if (entity instanceof ServerPlayer player
        //                && entity.tickCount % 10 == 0) {
        //
        //            BlockPos housePos = null;
        //
        //            if (!(((StandUser) player).roundabout$getStandPowers()
        //                    instanceof PowersOzonBaby)) {
        //
        //                housePos = getNearestPressureZone(player);
        //            }
        //
        //            S2CPacketUtil.syncOzonBabyPhantom(player, housePos);
        //        }

        if (!((StandUser) LE).roundabout$isBubbleEncased()) {
            releaseStoredPressure(entity);
        }

        int pressure = getPressure(entity);

        if (pressure == 0) {
            return;
        }

        if (entity.tickCount % 20 == 0) {

            if (pressure >= 100) {

                MainUtil.makeBleed(LE, 2, 40, null);
                LE.hurt(LE.damageSources().generic(), 2.0F);
                MainUtil.makeMobBleed(LE);

            } else if (pressure > 75) {

                MainUtil.makeBleed(LE, 1, 40, null);

            } else if (pressure > 40) {

                MainUtil.makeBleed(LE, 0, 40, null);
            }
            if (!isInsidePressureZone(entity)) {
                if (pressure > 0) {
                    addPressure(entity, -1);
                } else if (pressure < 0) {
                    addPressure(entity, 1);
                }
            }
        }
    }
    private static final Map<ServerLevel, Map<BlockPos, Double>>
            pressureZones = new WeakHashMap<>();
    private static final Map<Entity, Integer> storedPressure =
            new WeakHashMap<>();
    public static void registerPressureZone(
            ServerLevel level, BlockPos pos, double radius) {

        pressureZones.computeIfAbsent(level, key -> new HashMap<>())
                .put(pos.immutable(), radius);
    }
    public static boolean isInsidePressureZone(Entity entity) {

        if (!(entity.level() instanceof ServerLevel level)) {
            return false;
        }

        Map<BlockPos, Double> zones = pressureZones.get(level);

        if (zones == null) {
            return false;
        }

        zones.keySet().removeIf(pos ->
                !level.hasChunkAt(pos)
                        || !level.getBlockState(pos).is(ModBlocks.OZON_BABY));

        for (Map.Entry<BlockPos, Double> zone : zones.entrySet()) {

            BlockPos pos = zone.getKey();
            double radius = zone.getValue();

            if (entity.distanceToSqr(
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5) <= radius * radius) {

                return true;
            }
        }

        return false;
    }
    public static BlockPos getNearestPressureZone(Entity entity) {

        if (!(entity.level() instanceof ServerLevel level)) {
            return null;
        }

        Map<BlockPos, Double> zones = pressureZones.get(level);

        if (zones == null) {
            return null;
        }

        BlockPos nearest = null;
        double nearestDistance = Double.MAX_VALUE;

        for (Map.Entry<BlockPos, Double> zone : zones.entrySet()) {

            BlockPos pos = zone.getKey();
            double radius = zone.getValue();

            if (!level.hasChunkAt(pos)
                    || !level.getBlockState(pos).is(ModBlocks.OZON_BABY)) {
                continue;
            }

            double distance = entity.distanceToSqr(
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5
            );

            if (distance <= radius * radius
                    && distance < nearestDistance) {

                nearest = pos;
                nearestDistance = distance;
            }
        }

        return nearest;
    }
    public static void applyPressureArea(
            Level level, BlockPos pos, double radius, int amount) {

        if (level.isClientSide()) {
            return;
        }

        AABB area = new AABB(pos).inflate(radius);

        for (LivingEntity LE : level.getEntitiesOfClass(
                LivingEntity.class, area)) {

            if (LE instanceof StandEntity
                    || !LE.isAlive()
                    || ((StandUser) LE).roundabout$getStandPowers()
                    instanceof PowersOzonBaby) {
                continue;
            }

            if (LE.distanceToSqr(
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5) <= radius * radius) {

                addPressure(LE, amount);
            }
        }
    }
    public static void explodeBarrels(
            ServerLevel level, BlockPos pos, double radius) {

        int minChunkX = ((int) Math.floor(pos.getX() - radius)) >> 4;
        int maxChunkX = ((int) Math.floor(pos.getX() + radius)) >> 4;
        int minChunkZ = ((int) Math.floor(pos.getZ() - radius)) >> 4;
        int maxChunkZ = ((int) Math.floor(pos.getZ() + radius)) >> 4;

        List<BlockPos> barrels = new ArrayList<>();

        for (int x = minChunkX; x <= maxChunkX; x++) {
            for (int z = minChunkZ; z <= maxChunkZ; z++) {

                LevelChunk chunk = level.getChunkSource().getChunkNow(x, z);

                if (chunk == null) {
                    continue;
                }

                chunk.getBlockEntities().forEach((blockPos, blockEntity) -> {
                    if (blockEntity instanceof BarrelBlockEntity
                            && blockPos.distSqr(pos) <= radius * radius
                            && level.random.nextFloat() < 0.01F) {

                        barrels.add(blockPos.immutable());
                    }
                });
            }
        }

        for (BlockPos barrelPos : barrels) {

            if (!level.getBlockState(barrelPos).is(Blocks.BARREL)) {
                continue;
            }

            level.destroyBlock(barrelPos, true);

            double x = barrelPos.getX() + 0.5;
            double y = barrelPos.getY() + 0.5;
            double z = barrelPos.getZ() + 0.5;

            level.sendParticles(
                    ParticleTypes.EXPLOSION,
                    x, y, z,
                    1, 0, 0, 0, 0
            );

            level.playSound(
                    null, barrelPos,
                    SoundEvents.GENERIC_EXPLODE,
                    SoundSource.BLOCKS,
                    1.0F, 1.0F
            );

            AABB area = new AABB(
                    x - 2, y - 2, z - 2,
                    x + 2, y + 2, z + 2
            );

            for (LivingEntity LE : level.getEntitiesOfClass(
                    LivingEntity.class, area)) {

                if (LE instanceof StandEntity || !LE.isAlive()) {
                    continue;
                }

                if (LE.distanceToSqr(x, y, z) <= 4.0) {
                    LE.hurt(level.damageSources().explosion(null, null), 2.0F);
                }
            }
        }
    }
    public static Vec3 getPhantomPosition(
            LivingEntity entity, BlockPos housePos) {

        Vec3 entityPos = entity.position();
        Vec3 houseCenter = Vec3.atCenterOf(housePos);

        Vec3 direction = houseCenter
                .subtract(entityPos)
                .normalize();

        return entityPos
                .add(direction.scale(3.0))
                .add(0, 1.5, 0);
    }
    public static void releaseStoredPressure(Entity entity) {
        if (entity.level().isClientSide()) return;

        Integer stored = storedPressure.remove(entity);

        if (stored != null) {
            setPressure(entity, getPressure(entity) + stored);
        }
    }
}