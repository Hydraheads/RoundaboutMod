package net.hydra.jojomod.event.powers.heaven;

import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.entity.cmoon.InvertedBlock;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.whitesnake.disc.DiscItemData;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.networking.HeavenAscentMessages;
import net.hydra.jojomod.platform.Services;
import net.hydra.jojomod.stand.powers.PowersCMoon;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.cmoon.VehicleFlight;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;

import java.util.UUID;

public final class HeavenAscent {
    private static final double MAX_RISE = 10;
    private static final double REQUIRED_HEADROOM = 12;
    private static final double CLEARANCE = 0.02;
    private static final double SUPPORT_DEPTH = 0.001;
    private static final String HEADROOM_WARNED = "RoundaboutHeavenAscentHeadroomWarned";
    private static final int RISE_TICKS = 70;
    private static final int CHOICE_RETRY_TICKS = 40;
    public static final int DESCENT_EFFECT_TICKS = 12;

    private final Entity platform;
    private final CMoonEntity stand;
    private final double startY;
    private final long startTick;
    private final UUID choiceId = UUID.randomUUID();
    private boolean choosing;
    private long nextChoicePrompt;

    public long startTick() {
        return startTick;
    }

    private HeavenAscent(Entity platform, CMoonEntity stand) {
        this.platform = platform;
        this.stand = stand;
        this.startY = platform.getY();
        this.startTick = platform.level().getGameTime();
    }

    private static boolean available(Player player, PowersCMoon powers) {
        var level = player.level();
        long time = Math.floorMod(level.getDayTime(), 24000L);
        return HeavenPlan.secondPartEnabled() && level.dimensionType().hasSkyLight()
                && level.dimensionType().fixedTime().isEmpty()
                && level.getMoonPhase() == HeavenPlan.NEW_MOON_PHASE && time >= 13000 && time < 23000
                && !powers.isPiloting() && !powers.isAutoMode();
    }

    public static boolean availableOnFoot(Player player, PowersCMoon powers) {
        return !player.isPassenger() && !HeavenPlan.hasDeclinedAscent(player) && available(player, powers);
    }

    public static boolean availableOnVehicle(Player player, PowersCMoon powers) {
        return VehicleFlight.supports(player.getVehicle()) && HeavenPlan.hasDeclinedAscent(player) && available(player, powers);
    }

    private static boolean settledTransport(Entity vehicle) {
        double verticalSpeed = vehicle.getDeltaMovement().y;
        if (VehicleFlight.controller(vehicle) != null) {
            return false;
        }
        // A floating boat has no solid support and bobs with the water
        if (vehicle instanceof Boat boat && boat.isInWater() && !boat.isUnderWater()) {
            return Math.abs(verticalSpeed) <= 0.1;
        }
        if (verticalSpeed > CLEARANCE) return false;
        // A settled cart can rest on rails without touching the block below
        if (vehicle instanceof AbstractMinecart cart) {
            Vec3 rail = cart.getPos(cart.getX(), cart.getY(), cart.getZ());
            if (rail != null && Math.abs(rail.y - cart.getY()) <= SUPPORT_DEPTH
                    && (cart.isOnRails() || verticalSpeed >= -CLEARANCE)) {
                return true;
            }
        }
        AABB hull = vehicle.getBoundingBox();
        AABB contact = new AABB(hull.minX + CLEARANCE, hull.minY - SUPPORT_DEPTH, hull.minZ + CLEARANCE,
                hull.maxX - CLEARANCE, hull.minY, hull.maxZ - CLEARANCE);
        return vehicle.level().getBlockCollisions(vehicle, contact).iterator().hasNext();
    }

    public static boolean isLiftingVehicle(Entity vehicle) {
        for (Entity passenger : vehicle.getPassengers()) {
            if (passenger instanceof Player player && HeavenPlan.isAscending(player)) {
                return true;
            }
        }
        return false;
    }

    public static boolean start(ServerPlayer player, PowersCMoon powers) {
        boolean mounted = player.isPassenger();
        StandUser user = (StandUser) player;
        if (!(mounted ? availableOnVehicle(player, powers) : availableOnFoot(player, powers))) {
            return false;
        }
        if (HeavenPlan.locksInput(player) || !player.isAlive() || player.isSpectator()
                || player.isSleeping() || player.getAbilities().flying
                || user.roundabout$isSealed() || user.roundabout$isDazed() || user.roundabout$isClashing()
                || user.roundabout$isPossessed() || !DiscItemData.canUseAbilities(player)
                || powers.isBarraging() || GravityAPI.getGravityDirection(player) != Direction.DOWN
                || !user.roundabout$getActive() || !(user.roundabout$getStand() instanceof CMoonEntity stand)
                || !stand.isAlive() || stand.getFadeOut() < stand.getMaxFade()) {
            return false;
        }

        Entity platform = mounted ? startOnVehicle(player) : startOnFoot(player);
        if (platform == null) {
            return false;
        }
        player.closeContainer();
        player.stopUsingItem();
        player.setSprinting(false);
        player.fallDistance = 0;
        player.setDeltaMovement(Vec3.ZERO);
        platform.setDeltaMovement(Vec3.ZERO);
        platform.resetFallDistance();
        HeavenPlan.resetPowersForCutscene(user);
        ((HeavenCutsceneState) player).roundabout$startAscent(new HeavenAscent(platform, stand));
        platform.positionRider(player);
        return true;
    }

    private static Entity startOnVehicle(ServerPlayer player) {
        Entity vehicle = player.getVehicle();
        if (vehicle == null || !vehicle.isAlive() || isLiftingVehicle(vehicle) || !settledTransport(vehicle)
                || !hasHeadroom(player, riderBounds(player, vehicle), vehicle)) {
            return null;
        }
        return vehicle;
    }

    private static InvertedBlock startOnFoot(ServerPlayer player) {
        if (!player.onGround()) {
            return null;
        }
        var level = player.serverLevel();
        var source = player.getOnPos();
        var state = level.getBlockState(source);
        var shape = state.getCollisionShape(level, source);
        if (shape.isEmpty()) {
            return null;
        }
        double floor = source.getY() + shape.max(Direction.Axis.Y);
        if (Math.abs(player.getY() - floor) > 0.06) {
            return null;
        }
        boolean liftBlock = !state.is(BlockTags.LEAVES)
                && MainUtil.getIsGamemodeApproriateForGrief(player);
        AABB standing = standingBox(player, player.position());
        if (liftBlock) {
            Vec3 center = new Vec3(source.getX() + 0.5, floor, source.getZ() + 0.5);
            standing = standing.minmax(standingBox(player, center));
        }
        if (!hasHeadroom(player, standing, null)) {
            return null;
        }

        InvertedBlock platform = liftBlock ? InvertedBlock.raiseForHeaven(player, source)
                : InvertedBlock.createHeavenLift(player);
        if (platform == null) {
            return null;
        }
        if (!player.startRiding(platform, true)) {
            platform.releaseHeavenPlatform();
            return null;
        }
        return platform;
    }

    public boolean tick(ServerPlayer player) {
        StandUser user = (StandUser) player;
        if (!player.isAlive() || player.isSpectator() || player.level() != platform.level()
                || platform.isRemoved() || player.getVehicle() != platform || !user.roundabout$getActive()
                || user.roundabout$getStand() != stand || !stand.isAlive()) {
            finish(player);
            return false;
        }
        player.fallDistance = 0;
        platform.resetFallDistance();
        long now = player.level().getGameTime();
        if (choosing) {
            if (now >= nextChoicePrompt) showChoice(player, now);
            return true;
        }
        double progress = Mth.clamp((now - startTick) / (double) RISE_TICKS, 0, 1);
        double step = Math.max(0, startY + MAX_RISE * Mth.smoothstep(progress) - platform.getY());
        // Recheck clearance in case a block was placed during ascent
        if (ascentObstructed(player, step)) {
            finish(player);
            return false;
        }
        if (platform instanceof InvertedBlock block) {
            block.moveHeavenPlatform(step);
        } else {
            platform.setPos(platform.getX(), platform.getY() + step, platform.getZ());
        }
        for (Entity passenger : platform.getPassengers()) {
            platform.positionRider(passenger);
        }
        if (progress >= 1) {
            choosing = true;
            showChoice(player, now);
        }
        return true;
    }

    private boolean ascentObstructed(ServerPlayer player, double step) {
        return clearance(player, riderBounds(player, platform), step + CLEARANCE) < step
                || VehicleFlight.supports(platform) && (clearance(platform, platform.getBoundingBox(), step + CLEARANCE) < step
                || !otherPassengersClear(player, platform, step));
    }

    private void showChoice(ServerPlayer player, long now) {
        nextChoicePrompt = now + CHOICE_RETRY_TICKS;
        HeavenAscentMessages.open(player, choiceId);
    }

    private static AABB standingBox(ServerPlayer player, Vec3 feet) {
        return player.getDimensions(Pose.STANDING).makeBoundingBox(feet);
    }

    private static AABB riderBounds(Entity passenger, Entity platform) {
        AABB rider = passenger instanceof ServerPlayer player
                ? standingBox(player, player.position()) : passenger.getBoundingBox();
        if (!VehicleFlight.supports(platform)) {
            return rider;
        }
        // Vanilla seats can place the rider's feet below the hull and into its supporting block
        return rider.setMinY(Mth.clamp(platform.getBoundingBox().minY, rider.minY, rider.maxY));
    }

    private static boolean otherPassengersClear(ServerPlayer player, Entity vehicle, double rise) {
        for (Entity passenger : vehicle.getPassengers()) {
            if (passenger != player && !hasClearance(passenger, riderBounds(passenger, vehicle), rise)) {
                return false;
            }
        }
        return true;
    }

    private static boolean hasClearance(Entity rider, AABB bounds, double rise) {
        var level = rider.level();
        return level.getMaxBuildHeight() - bounds.maxY >= rise
                && !level.getBlockCollisions(rider, bounds.deflate(0.001)).iterator().hasNext()
                && clearance(rider, bounds, rise) >= rise;
    }

    private static boolean hasHeadroom(ServerPlayer player, AABB bounds, Entity vehicle) {
        if (hasClearance(player, bounds, REQUIRED_HEADROOM)
                && (vehicle == null || clearance(vehicle, vehicle.getBoundingBox(), MAX_RISE) >= MAX_RISE
                && otherPassengersClear(player, vehicle, REQUIRED_HEADROOM))) {
            return true;
        }
        var data = Services.PLATFORM.entityData(player);
        if (!data.getBoolean(HEADROOM_WARNED)) {
            data.putBoolean(HEADROOM_WARNED, true);
            player.displayClientMessage(Component.translatable("heaven_plan.roundabout.ascent.no_headroom"), true);
        }
        return false;
    }

    private static double clearance(Entity entity, AABB box, double max) {
        return Shapes.collide(Direction.Axis.Y, box,
                entity.level().getBlockCollisions(entity, box.expandTowards(0, max, 0)), max);
    }

    public boolean choose(ServerPlayer player, UUID id, Choice choice) {
        StandUser user = (StandUser) player;
        if (!choosing || !choiceId.equals(id) || player.getVehicle() != platform
                || user.roundabout$getStand() != stand || !(user.roundabout$getStandPowers() instanceof PowersCMoon powers)) {
            return false;
        }
        finish(player);
        if (choice == Choice.DECLINE) {
            HeavenPlan.declineAscent(player);
            powers.unlockHalfWayToHeaven(player);
        } else if (ModItems.STAND_DISC_MADE_IN_HEAVEN instanceof StandDiscItem disc && disc.standPowers.isStandEnabled()) {
            powers.onStandSwitch();
            disc.convertStuff(new ItemStack(disc), player);
            user.roundabout$summonStand(player.level(), true, false);
        }
        return true;
    }

    public enum Choice {
        ASCEND,
        DECLINE
    }

    private void finish(ServerPlayer player) {
        if (player.getVehicle() == platform) {
            player.stopRiding();
            player.setOnGround(false);
            player.fallDistance = 0;
            if (player.isAlive() && !player.isSpectator() && player.level() == platform.level()
                    && !player.hasEffect(MobEffects.SLOW_FALLING)) {
                var effect = new MobEffectInstance(MobEffects.SLOW_FALLING, DESCENT_EFFECT_TICKS, 0, false, false, false);
                if (player.addEffect(effect)) {
                    ((HeavenCutsceneState) player).roundabout$trackAscentDescent(effect);
                }
            }
        }
        if (platform instanceof InvertedBlock block) {
            block.releaseHeavenPlatform();
        }
    }
}
