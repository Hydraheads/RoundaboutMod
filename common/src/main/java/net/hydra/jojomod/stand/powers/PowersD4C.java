package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.block.*;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.dynamic_dimensions.DimensionUtil;
import net.hydra.jojomod.entity.*;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.mobs.Butterfly;
import net.hydra.jojomod.entity.mobs.StrayCatEntity;
import net.hydra.jojomod.entity.npcs.Aesthetician;
import net.hydra.jojomod.entity.objects.FallingBannerEntity;
import net.hydra.jojomod.entity.projectile.RoundaboutBulletEntity;
import net.hydra.jojomod.entity.stand.D4CEntity;
import net.hydra.jojomod.entity.stand.KingCrimsonEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.entity.zombie_minion.BaseMinion;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewPunchingStand;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.*;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Unique;

import javax.annotation.Nullable;
import java.util.*;

public class PowersD4C extends NewPunchingStand {
    public PowersD4C(LivingEntity self) {
        super(self);
    }
    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersD4C(entity);
    }

    @Override
    /**Override to add disable config*/
    public boolean isStandEnabled() {
        return ClientNetworking.getAppropriateConfig().d4cSettings.enableD4c;
    }
    @Override
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }

    public boolean isInSelectionMode = false;

    public D4CCloneEntity lastSwapedClone = null;
    public int swapedTicks = -1;

    public static final byte WORLD_MERGE = 106;
    public static final byte PORTAL = 107;
    public static final byte FUSE = 108;
    public static final byte MELT_DODGE = 109;
    public static final byte COPY_BLOCK = 110;
    public static final byte BLOCK_ATTRACT = 111;
    public static final byte DOJONE = 112;
    public static final byte DOJTWO = 113;
    public static final byte D4C_CLONE = 114;


    public static final byte WANDER = 0;
    public static final byte FARMING = 1;
    public static final byte BUILDING = 2;
    public static final byte MINING = 3;
    public static final byte HUNTING_ANIMALS = 4;
    public static final byte HUNTING_MONSTERS = 5;
    public static final byte HUNTING_PLAYERS = 6;
    public static final byte IDLE = 7;
    public static final byte FOLLOW = 8;

    @Override
    public float getSoundPitchFromByte(byte soundChoice){
        if (soundChoice == IMPALE_NOISE) {
            return 1.6F;
        } else {
            return super.getSoundPitchFromByte(soundChoice);
        }
    }

    @Override
    public boolean isMiningStand() {
        if (isInSelectionMode){
            return false;
        }
        return super.isMiningStand();
    }

    @Override
    public SoundEvent getSoundFromByte(byte soundChoice) {
        if (soundChoice == IMPALE_NOISE) {
            return ModSounds.IMPALE_CHARGE_EVENT;
        } else if (soundChoice == SoundIndex.SUMMON_SOUND) {
            return ModSounds.SUMMON_D4C_EVENT;
        } else if (soundChoice == WORLD_MERGE) {
            return ModSounds.WORLD_MERGE_EVENT;
        } else if (soundChoice == PORTAL) {
            return ModSounds.D4C_PORTAL_EVENT;
        } else if (soundChoice == FUSE) {
            return ModSounds.D4C_FUSE_EVENT;
        } else if (soundChoice == COPY_BLOCK) {
            return ModSounds.D4C_COPY_BLOCK_EVENT;
        } else if (soundChoice == BLOCK_ATTRACT) {
            return ModSounds.BLOCK_ATTRACT_EVENT;
        } else if (soundChoice == DOJONE) {
            return ModSounds.DOJYAN_1_EVENT;
        } else if (soundChoice == DOJTWO) {
            return ModSounds.DOJYAN_2_EVENT;
        } else if (soundChoice == MELT_DODGE) {
            return ModSounds.MELT_DODGE_EVENT;
        } else if (soundChoice == D4C_CLONE) {
            return ModSounds.D4C_CLONE_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }

    public void enactEligability(){
        if (!isInBetweenSpace() && !self.isUnderWater()){
            if (hasBanner()){
                capeStarted = true;
                useUpBanner(self.getMainHandItem());
            }
        }
    }
    public boolean isEligableForExit(){
        return isEligable() || isCollidingWithD4CPortal(self);
    }

    public boolean isEligable(){
        return hasBanner() || isInBetweenSpace() || self.isUnderWater();
    }
    public boolean isCollidingWithDoor() {
        AABB box = self.getBoundingBox();
        Level level = self.level();

        BlockPos min = BlockPos.containing(box.minX, box.minY, box.minZ);
        BlockPos max = BlockPos.containing(box.maxX, box.maxY, box.maxZ);

        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            BlockState state = level.getBlockState(pos);

            if (!(state.getBlock() instanceof DoorBlock && !PowerTypes.isInD4CWorld(self))) {
                continue;
            }

            VoxelShape shape = state.getCollisionShape(level, pos);

            if (!shape.isEmpty()
                    && Shapes.joinIsNotEmpty(
                    shape.move(pos.getX(), pos.getY(), pos.getZ()),
                    Shapes.create(box),
                    BooleanOp.AND
            )) {
                return true;
            }
        }

        return false;
    }
    public boolean isInBetweenSpace(){
        if (isCollidingWithDoor()){
            return false;
        }

        return isBetweenSpace(BlockPos.containing(
                ((self.getEyePosition().subtract(self.getPosition(1f))).scale(0.2)).add(self.getPosition(1f))
        ), false);
    }
    public boolean isBetweenSpace(BlockPos pos, boolean move) {
        Level level = self.level();

        if (level.getBlockState(pos.below()).isSolid()
                && level.isRainingAt(pos)) {
            return true;
        }

        Direction gravity = RotationUtil.getGravityDirection(self);
        AABB box = self.getBoundingBox();
        if (self.getPose() == Pose.CROUCHING){
            box = ((IEntityAndData)self).rdbt$getPoseBox(Pose.STANDING);
        }
        if (move){
            box = box.move(Vec3.atCenterOf(pos).subtract(box.getCenter().subtract(
                    RotationUtil.vecPlayerToWorld(new Vec3(0,0.49,0),gravity)

            )));
        }

        AABB[] slices = getFootAndEyeSlices(box, gravity);

        for (Direction direction : Direction.values()) {

            // Along the gravity axis, use the entire player AABB.
            if (direction.getAxis() == gravity.getAxis()) {
                if (isBlockedInDirection(box, direction)
                        && isBlockedInDirection(box, direction.getOpposite())) {
                    return true;
                }
            }

            // Perpendicular to gravity, BOTH thin slices must be enclosed.
            else {
                if (isBlockedInDirection(slices[0], direction)
                        && isBlockedInDirection(slices[0], direction.getOpposite())
                        && isBlockedInDirection(slices[1], direction)
                        && isBlockedInDirection(slices[1], direction.getOpposite())) {
                    return true;
                }
            }
        }

        return false;
    }
    private AABB[] getFootAndEyeSlices(AABB box, Direction gravity) {
        double thickness = 0.05D;


        switch (gravity) {
            case DOWN -> {
                return new AABB[]{
                        // Foot
                        new AABB(
                                box.minX,
                                box.minY,
                                box.minZ,
                                box.maxX,
                                box.minY - thickness,
                                box.maxZ
                        ),

                        // Eye / head
                        new AABB(
                                box.minX,
                                box.maxY + thickness,
                                box.minZ,
                                box.maxX,
                                box.maxY,
                                box.maxZ
                        )
                };
            }

            case UP -> {
                return new AABB[]{
                        // Foot (upper end because gravity points UP)
                        new AABB(
                                box.minX,
                                box.maxY + thickness,
                                box.minZ,
                                box.maxX,
                                box.maxY,
                                box.maxZ
                        ),

                        // Eye / head
                        new AABB(
                                box.minX,
                                box.minY,
                                box.minZ,
                                box.maxX,
                                box.minY - thickness,
                                box.maxZ
                        )
                };
            }

            case NORTH -> {
                return new AABB[]{
                        // Foot
                        new AABB(
                                box.minX,
                                box.minY,
                                box.minZ,
                                box.maxX,
                                box.maxY,
                                box.minZ + thickness
                        ),

                        // Eye
                        new AABB(
                                box.minX,
                                box.minY,
                                box.maxZ - thickness,
                                box.maxX,
                                box.maxY,
                                box.maxZ
                        )
                };
            }

            case SOUTH -> {
                return new AABB[]{
                        // Foot
                        new AABB(
                                box.minX,
                                box.minY,
                                box.maxZ - thickness,
                                box.maxX,
                                box.maxY,
                                box.maxZ
                        ),

                        // Eye
                        new AABB(
                                box.minX,
                                box.minY,
                                box.minZ,
                                box.maxX,
                                box.maxY,
                                box.minZ + thickness
                        )
                };
            }

            case WEST -> {
                return new AABB[]{
                        // Foot
                        new AABB(
                                box.minX,
                                box.minY,
                                box.minZ,
                                box.minX + thickness,
                                box.maxY,
                                box.maxZ
                        ),

                        // Eye
                        new AABB(
                                box.maxX - thickness,
                                box.minY,
                                box.minZ,
                                box.maxX,
                                box.maxY,
                                box.maxZ
                        )
                };
            }

            case EAST -> {
                return new AABB[]{
                        // Foot
                        new AABB(
                                box.maxX - thickness,
                                box.minY,
                                box.minZ,
                                box.maxX,
                                box.maxY,
                                box.maxZ
                        ),

                        // Eye
                        new AABB(
                                box.minX,
                                box.minY,
                                box.minZ,
                                box.minX + thickness,
                                box.maxY,
                                box.maxZ
                        )
                };
            }

            default -> throw new IllegalStateException("Unexpected gravity: " + gravity);
        }
    }

    public static void spawnGravitySpiral(Level level, BlockPos pos, Direction gravity) {
        Direction upDirection = gravity.getOpposite();

        Vec3 start = Vec3.atCenterOf(pos).subtract(RotationUtil.vecPlayerToWorld(new Vec3(0,0.49,0),gravity));

        double height = 2.0D;
        int particles = 40;
        double radius = 0.35D;
        double rotations = 2.0D;

        for (int i = 0; i < particles; i++) {
            double progress = (double) i / (particles - 1);

            // Position along the axis opposite gravity.
            Vec3 axisOffset = new Vec3(
                    upDirection.getStepX() * height * progress,
                    upDirection.getStepY() * height * progress,
                    upDirection.getStepZ() * height * progress
            );

            // Spiral angle.
            double angle = progress * Math.PI * 2.0D * rotations;

            double offset1 = Math.cos(angle) * radius;
            double offset2 = Math.sin(angle) * radius;

            double x = start.x + axisOffset.x;
            double y = start.y + axisOffset.y;
            double z = start.z + axisOffset.z;

            // The two perpendicular axes depend on gravity.
            switch (gravity.getAxis()) {
                case Y -> {
                    x += offset1;
                    z += offset2;
                }

                case X -> {
                    y += offset1;
                    z += offset2;
                }

                case Z -> {
                    x += offset1;
                    y += offset2;
                }
            }
            Vector3f color;
            if (i % 2 == 0) {
                // Light blue
                color = new Vector3f(0.4F, 0.8F, 1.0F);
            } else {
                // Light purple
                color = new Vector3f(0.8F, 0.5F, 1.0F);
            }
            level.addParticle(
                    new DustParticleOptions(
                            color,
                            1.0F
                    ),
                    x,
                    y,
                    z,
                    0.0D,
                    0.0D,
                    0.0D
            );
        }
    }
    public static boolean isCollidingWithD4CPortal(Entity entity) {
        Level level = entity.level();
        AABB box = entity.getBoundingBox();

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        int minX = Mth.floor(box.minX);
        int minY = Mth.floor(box.minY);
        int minZ = Mth.floor(box.minZ);

        int maxX = Mth.floor(box.maxX);
        int maxY = Mth.floor(box.maxY);
        int maxZ = Mth.floor(box.maxZ);

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {

                    pos.set(x, y, z);

                    if (level.getBlockState(pos).getBlock()
                            instanceof D4CPortalBlock) {

                        if (entity.level().isClientSide()){
                            return true;
                        } else {
                            BlockEntity blockEntity = level.getBlockEntity(pos);

                            if (blockEntity instanceof D4CPortalBlockEntity portal) {
                                if (portal.worldId ==
                                        PowerTypes.getPlaneOfExisting2(entity)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }
    private boolean isBlockedInDirection(AABB box, Direction direction) {
        double checkDistance = 0.4D;

        AABB checkBox;

        switch (direction) {
            case EAST -> checkBox = new AABB(
                    box.maxX, box.minY+0.3, box.minZ,
                    box.maxX + checkDistance, box.maxY, box.maxZ
            );
            case WEST -> checkBox = new AABB(
                    box.minX - checkDistance, box.minY, box.minZ,
                    box.minX, box.maxY, box.maxZ
            );
            case UP -> checkBox = new AABB(
                    box.minX, box.maxY, box.minZ,
                    box.maxX, box.maxY + checkDistance, box.maxZ
            );
            case DOWN -> checkBox = new AABB(
                    box.minX, box.minY - checkDistance, box.minZ,
                    box.maxX, box.minY, box.maxZ
            );
            case SOUTH -> checkBox = new AABB(
                    box.minX, box.minY, box.maxZ,
                    box.maxX, box.maxY, box.maxZ + checkDistance
            );
            case NORTH -> checkBox = new AABB(
                    box.minX, box.minY, box.minZ - checkDistance,
                    box.maxX, box.maxY, box.minZ
            );
            default -> throw new IllegalStateException("Unexpected direction: " + direction);
        }

        return self.level()
                .getBlockCollisions(self, checkBox)
                .iterator()
                .hasNext();
    }
    public boolean hasBanner(){
        return MainUtil.isHoldingBanner(self) && self.onGround();
    }

    public int getRechargeTime(){
        return 120;
    }
    public int rech = 0;
    D4CCloneEntity cloneInReach = null;
    D4CCloneEntity cloneInStore = null;
    private List<D4CCloneEntity> selectedClones = new ArrayList<>();
    public void cycleThroughSelectedEntities(){
        if (selectedClones == null){
            selectedClones = new ArrayList<>();
        }
        List<D4CCloneEntity> d4cControlledEntities = new ArrayList<>(selectedClones) {};
        if (!d4cControlledEntities.isEmpty()){
            for (D4CCloneEntity value : d4cControlledEntities) {
                if (value.isRemoved() || !value.isAlive()) {
                    removeSelectedEntities(value);
                }
            }
        }
    }
    public List<D4CCloneEntity> addSelectedEntities(LivingEntity LE){
        if (selectedClones == null){
            selectedClones = new ArrayList<>();
        }
        if (LE instanceof D4CCloneEntity d4CClone) {
            selectedClones.add(d4CClone);
        }
        return selectedClones;
    }
    public List<D4CCloneEntity> removeSelectedEntities(LivingEntity LE){
        if (selectedClones == null){
            selectedClones = new ArrayList<>();
        }

        if (LE instanceof D4CCloneEntity d4CClone) {
            selectedClones.remove(d4CClone);
        }
        return selectedClones;
    }

    //clear nearby clones on death for pvp cleanup but not ones doing tasks cuz that would suck
    @Override
    public void onDeath(Entity entity, DamageSource source) {
        killOffNonEssentialWorkerMinions();
    }
    @Override
    public void onStandSwitch(){
        killOffNonEssentialWorkerMinions();
        super.onStandSwitch();
    }
    public void killOffNonEssentialWorkerMinions(){
        List<D4CCloneEntity> lev = self.level().getNearbyEntities(D4CCloneEntity.class, HURT_BY_TARGETING, self, self.getBoundingBox().inflate(40));
        if (!lev.isEmpty()) {
            for (D4CCloneEntity target : lev)
                if (target.getSafeCopy() && target.getPlayerUUID().isPresent() && target.getPlayerUUID().get().equals(self.getUUID())) {
                    if (storedTask == MINING || storedTask == BUILDING || storedTask == FARMING){
                        return;
                    }
                    target.peaceOut();
                }
        }
    }

    @Override
    public boolean highlightsEntity(Entity ent,Player player){
        if (isInSelectionMode) {
            if (cloneInStore != null && ent != null && cloneInStore.getUUID().equals(ent.getUUID())) {
                if (!isInBlockMode) {
                    return true;
                }
            }
            if (ent instanceof D4CCloneEntity drc && selectedClones != null && selectedClones.contains(drc)){
                return true;
            }
        } else {
            if (canExecuteMoveWithLevel(getSwapLevel())) {
                if (cloneInReach != null && ent != null && cloneInReach.getUUID().equals(ent.getUUID())) {
                    return true;
                }
            }
        }
        return false;
    }
    @Override
    public int highlightsEntityColor(Entity ent, Player player){
        if (isInSelectionMode && ent instanceof D4CCloneEntity dcent) {
            if (selectedClones != null && selectedClones.contains(dcent)){
                if (cloneInStore != null && cloneInStore.getUUID().equals(ent.getUUID()) &&
                !isInBlockMode) {
                    return 16449791;
                } else {
                    return 65400;
                }
            } else if (cloneInStore != null && cloneInStore.getUUID().equals(ent.getUUID())) {
                return 54527;
            } else {
                return 65400;
            }
        } else {
            return 15151775;
        }
    }
    public void poof(){
        Vector3f color = new Vector3f(0.97F, 1F, 0.3F);
        MainUtil.sendParticlesIfPossible(self, self.level(),
                new DustParticleOptions(
                        color,
                        1.0F
                ), self.getEyePosition().x,
                self.getEyePosition().y, self.getEyePosition().z,
                20, 0.3, 0.3, 0.3, 0.3);
    }

    public void resetCombatState(int resetTime){
        canRegen = false;
        if (combatTime < resetTime){
            combatTime = resetTime;
        }
    }

    public int combatTime = 0;
    @Override
    public void tickPower() {
        super.tickPower();
        if (swapedTicks > -1) { swapedTicks--; }

        if (self.level().isClientSide()){
            if (gtimer > 0){
                gtimer--;
            }
            cycleThroughSelectedEntities();
            if (seesBetween){
                tickBetween();
            }

            byte sam = ((StandUser)self).roundabout$getStandAnimation();
            if (sam != StandPowers.SWITCH_INTO_BODY){
                ticksSinceSwitch = 0;
            } else {
                ticksSinceSwitch++;
            }

            if (isGuarding()){
                Entity jentity = getTargetEntity(self,15);
                if (jentity instanceof D4CCloneEntity d4cclone){
                    Optional<UUID> uuid = d4cclone.getPlayerUUID();
                    if (uuid != null && uuid.isPresent()){
                        if (uuid.get().equals(self.getUUID()) && jentity.isAlive() && d4cclone.getSafeCopy()){
                            cloneInReach = d4cclone;
                        } else {
                            cloneInReach = null;
                        }
                    } else {
                        cloneInReach = null;
                    }
                } else {
                    cloneInReach = null;
                }
            } else {
                cloneInReach = null;
            }

            if (isInSelectionMode){

                if (isInBlockMode){
                    // The clone selection mode's block selection
                    if (altBlockPhase == 0 || altBlockPhase == 1){
                        BlockPos pos;
                        pos =getAnyPickBlock();
                        if (altBlockPhase == 0){
                            altStartBlockPos = pos;
                        } else {
                            int maxSize = ClientNetworking.getAppropriateConfig().d4cSettings.d4cSelectionSizev2;
                            if (altStartBlockPos != null &&
                                    (Math.abs(altStartBlockPos.getCenter().x-pos.getX()) <= maxSize) &&
                                    (Math.abs(altStartBlockPos.getCenter().y-pos.getY()) <= maxSize) &&
                                    (Math.abs(altStartBlockPos.getCenter().z-pos.getZ()) <= maxSize)) {

                                int maxVolume = ClientNetworking.getAppropriateConfig()
                                        .d4cSettings.d4cSelectionVolume;

                                if (altStartBlockPos != null) {
                                    long sizeX = Math.abs((long) altStartBlockPos.getX() - pos.getX()) + 1;
                                    long sizeY = Math.abs((long) altStartBlockPos.getY() - pos.getY()) + 1;
                                    long sizeZ = Math.abs((long) altStartBlockPos.getZ() - pos.getZ()) + 1;

                                    long volume = sizeX * sizeY * sizeZ;

                                    if (volume <= maxVolume) {
                                        altEndBlockPos = pos;
                                    }
                                }
                            }
                        }
                    }
                }

                Entity jentity = getTargetEntity(self,40);
                if (jentity instanceof D4CCloneEntity d4cclone){
                    Optional<UUID> uuid = d4cclone.getPlayerUUID();
                    if (uuid != null && uuid.isPresent()){
                        if (uuid.get().equals(self.getUUID()) && jentity.isAlive() && d4cclone.getSafeCopy()){
                            cloneInStore = d4cclone;
                        } else {
                            cloneInStore = null;
                        }
                    } else {
                        cloneInStore = null;
                    }
                } else {
                    cloneInStore = null;
                }
            } else {
                cloneInStore = null;
            }
        } else {
            if (canRegen){
                if (self.tickCount % 20 == 0){
                    if (getCommandPoints() < getMaxCommandPoints()) {
                        setCommandPointsAndUpdate(getCommandPoints() + 5);
                    }
                }
            } else {
                if (self instanceof Player pl) {
                    if (combatTime > 0) {
                        combatTime--;
                    }
                    if (combatTime <= 0) {
                        if (self.tickCount % 20 == 0) {
                            List<Monster> list = self.level().getEntitiesOfClass(Monster.class, new AABB(self.position().x() - 8.0D,
                                    self.position().y() - 5.0D, self.position().z() - 8.0D, self.position().x() + 8.0D,
                                    self.position().y() + 5.0D, self.position().z() + 8.0D), (p_9062_) -> {
                                return p_9062_.isPreventingPlayerRest(pl);
                            });
                            if (list.isEmpty()) {
                                canRegen = true;
                            }
                        }
                    }
                }
            }

            if (disappear > 0){
                disappear--;
                if (disappear <= 0){
                    PowerTypes.setPlaneOfExisting(self,(byte)0);
                    poof();
                    if (self instanceof Mob mb){
                        mb.setTarget(storedTarget);

                    }
                }
            }
            if (isInSelectionMode && !hasActive(self)){
                isInSelectionMode = false;
                saveDiscAndSync();
            }
        }
        if (!this.self.level().isClientSide() && self instanceof ServerPlayer sp){
            if (altBlockPos != null) {
                if (altState == null || !(self.level().getBlockState(altBlockPos).is(altState.getBlock()))) {
                    altBlockPos = null;
                    saveDiscAndSync();
                }
            }
            if (!canHoldBanner){
                rech++;
                if (rech >= getRechargeTime()){
                    canHoldBanner = true;
                    rech = 0;
                    saveDiscAndSync();
                }
            } else {
                rech = 0;
            }
        }
    }
    public boolean canRegen = false;

    public boolean placeOne(BlockPos pos, int worldId){
        BlockState state = self.level().getBlockState(pos);
        boolean water = state.getBlock().equals(Blocks.WATER);
        if (state.isAir() || water){
            BlockState state2 = ModBlocks.D4C_PORTAL.defaultBlockState();
            if (water) {
                state2.trySetValue(D4CPortalBlock.WATERLOGGED, true);
            }
            self.level().setBlock(pos, state2,3);
            if (self.level().getBlockEntity(pos) instanceof D4CPortalBlockEntity portal){
                portal.ticksUntilRestore = PowerTypes.d4cWorldUptime();
                portal.initialized = true;
                portal.worldId = worldId;
                portal.creator = self.getUUID();
            }
            return true;
        }
        return false;
    }
    public void worldMergingServer(){
        if (!this.onCooldown(PowerIndex.SKILL_1)) {
            if (isEligable()) {
                Direction dir = RotationUtil.getGravityDirection(self);
                BlockPos basePos = self.getOnPos().relative(dir.getOpposite());
                if (dir != Direction.DOWN) {
                    basePos = self.getOnPos();
                }
                int worldId = ((int) (Math.random() * 4)) + 1;
                if (placeOne(basePos, worldId)) {
                    placeOne(basePos.relative(dir.getOpposite()), worldId);
                } else if (placeOne(basePos.north(), worldId)) {
                    placeOne(basePos.north().relative(dir.getOpposite()), worldId);
                } else if (placeOne(basePos.south(), worldId)) {
                    placeOne(basePos.south().relative(dir.getOpposite()), worldId);
                } else if (placeOne(basePos.east(), worldId)) {
                    placeOne(basePos.east().relative(dir.getOpposite()), worldId);
                } else if (placeOne(basePos.west(), worldId)) {
                    placeOne(basePos.west().relative(dir.getOpposite()), worldId);
                } else if (placeOne(basePos.above(), worldId)) {
                    placeOne(basePos.above().relative(dir.getOpposite()), worldId);
                } else if (placeOne(basePos.below(), worldId)) {
                    placeOne(basePos.below().relative(dir.getOpposite()), worldId);
                } else if (placeOne(basePos.relative(dir.getOpposite()), worldId)) {
                    placeOne(basePos.relative(dir.getOpposite()).relative(dir.getOpposite()), worldId);
                } else {
                    return;
                }

//            for (LivingEntity target : self.level().getNearbyEntities(LivingEntity.class, TargetingConditions.forCombat(),self,self.getBoundingBox().inflate(20))) {
//                if (!target.equals(self) && target.isAlive()) {
//                    PowerTypes.forcePlaneOfExisting(target,(byte)1);
//                }
//            }
                setCooldown(PowerIndex.SKILL_1,500);
                Vector3f color = new Vector3f(0.97F, 1F, 0.3F);
                MainUtil.sendParticlesIfPossible(self, self.level(),
                        new DustParticleOptions(
                                color,
                                1.0F
                        ), self.getEyePosition().x,
                        self.getEyePosition().y, self.getEyePosition().z,
                        20, 0.3, 0.3, 0.3, 0.3);
                populateWorld((byte) worldId, true);
                enactEligability2();
                addEXP(4);
                PowerTypes.setPlaneOfExisting(self, (byte) worldId);
                playStandUserOnlySoundsIfNearby(WORLD_MERGE, 50, false, false);

            }
        }
    }
    public void enactEligability2(){
        if (!isInBetweenSpace() && !self.isUnderWater()){
            if (hasBanner()){

                FallingBannerEntity twister = new FallingBannerEntity(
                        this.self.level(), self.getEyePosition());
                PowerTypes.copyPlaneOfExisting(self,twister);
                twister.user = self;
                twister.setBanner(self.getMainHandItem());
                twister.lifeSpan = 60;
                this.getSelf().level().addFreshEntity(twister);
                useUpBanner(self.getMainHandItem());
            }
        }
    }
    public void populateWorld(byte worldId, boolean hasChest) {
        if (!(self.level() instanceof ServerLevel sl)) {
            return;
        }

        int maxCopies = 8;
        double scanRadius = 15.0D;
        double scanRadius2 = 70.0D;
        double spawnRadius = 13.0D;
        double spawnRadiusPlayers = 10.0D;

        AABB scanBox = self.getBoundingBox().inflate(scanRadius);
        AABB scanBox2 = self.getBoundingBox().inflate(scanRadius2);

        // -------------------------------------------------
        // FIRST: Check if this alternate world is already
        // populated in this area.
        // -------------------------------------------------

        List<LivingEntity> existingParallelEntities =
                sl.getEntitiesOfClass(
                        LivingEntity.class,
                        scanBox2,
                        entity ->
                                entity.isAlive()
                                        && (entity instanceof Mob || entity instanceof Player)
                                        && entity != self
                                        && PowerTypes.getPlaneOfExisting(entity) == worldId
                                        && !PowerTypes.isNativeToOurWorld(entity)
                );

        // If this universe already has its population here,
        // refresh all of their lifetimes and do not create
        // any new copies.
        if (!existingParallelEntities.isEmpty()) {

            for (LivingEntity entity : existingParallelEntities) {
                PowerTypes.setTicksUntilGone(
                        entity,
                        PowerTypes.getForeignWorldMaxTime(worldId),
                        worldId
                );
            }

            return;
        }

        // -------------------------------------------------
        // OTHERWISE: Populate it normally.
        // -------------------------------------------------

        List<LivingEntity> possibleTargets = sl.getEntitiesOfClass(
                LivingEntity.class,
                scanBox,
                entity ->
                        entity.isAlive()
                                && (entity instanceof Mob || entity instanceof Player)
                                && !(entity instanceof StandEntity)
                                && !(entity instanceof StrayCatEntity)
                                && !(entity instanceof CloneEntity)
                                && !(entity instanceof FallenMob)
                                && !(entity instanceof BaseMinion)
                                && MainUtil.canCopyMob(entity)
                                && PowerTypes.originatedFromOurWorld(entity)
                                && PowerTypes.getPlaneOfExisting(entity) == 0
                                && entity.getY() >= self.getY()-3
        );

        Collections.shuffle(possibleTargets);

        int copied = 0;
        int copiedPlayers = 0;

        for (LivingEntity target : possibleTargets) {
            if (target instanceof Player pl && self instanceof Player pl2) {
                if (pl.isSpectator() || (pl.isCreative() && !pl2.isCreative())) {
                    continue;
                }
                if (copiedPlayers >= maxCopies) {
                    continue;
                }

                //s
                Vec3 spawnPos = findWorldMergeSpawnPosition(
                        sl,
                        target,
                        spawnRadiusPlayers,
                        1
                );

                if (spawnPos == null) {
                    continue;
                }

                if (FateTypes.takesSunlightDamage(self) && pl.getUUID() == self.getUUID()){
                    if (FateTypes.isInSunlight(self,spawnPos)){
                        continue;
                    }
                }

                if (createParallelPlayerCopy(sl, pl, spawnPos, worldId,false)) {
                    copied++;
                }
                copiedPlayers++;
                continue;
            }
            if (copied >= maxCopies) {
                continue;
            }

            Vec3 spawnPos = findWorldMergeSpawnPosition(
                    sl,
                    target,
                    spawnRadius,
                    4
            );

            if (spawnPos == null) {
                continue;
            }

            if (createParallelCopy(sl, target, spawnPos, worldId)) {
                copied++;
            }
        }


        if (hasChest){

            boolean needsRefill = ParallelChestEntity.needsARefill(self);
            boolean randomChance = Math.random() < ClientNetworking.getAppropriateConfig().d4cSettings.chanceForMergeLoot;

            if (needsRefill || randomChance){
                Entity copyEntity = ModEntities.PARALLEL_CHEST.create(self.level());


                if (copyEntity instanceof ParallelChestEntity pce) {


                    Vec3 spawnPos = findWorldMergeChestSpawnPosition(
                            sl,
                            copyEntity,
                            10
                    );

                    if (spawnPos != null) {

                        // Position
                        copyEntity.moveTo(
                                spawnPos.x,
                                spawnPos.y,
                                spawnPos.z,
                                0,
                                0
                        );

                        // Alternate universe
                        PowerTypes.setPlaneOfExisting(copyEntity, worldId);
                        PowerTypes.setTicksUntilGone(copyEntity, PowerTypes.getForeignWorldMaxTime(worldId), worldId);
                        if (needsRefill){
                            pce.setAmmo(true);
                        }
                        self.level().addFreshEntity(copyEntity);
                    }
                }
            }
        }


        if (this.getSelf().level().getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING)) {
            float chanceX = ClientNetworking.getAppropriateConfig().d4cSettings.chanceToEncounterNewAnimal;
            if (chanceX > 0 && (Math.random() * 1 < chanceX)) {

                Vec3 spawnPos = findWorldMergeSpawnPosition(
                        sl,
                        spawnRadius
                );

                if (spawnPos != null) {

                    double rand = Math.random() * 1;
                    Entity copyEntity;

                    if (self.level().canSeeSky(self.getOnPos().above()) || self.level().canSeeSky(self.getOnPos().north().above()) ||
                            self.level().canSeeSky(self.getOnPos().west().above()) ||
                            self.level().canSeeSky(self.getOnPos().east().above()) || self.level().canSeeSky(self.getOnPos().south().above())) {

                        if (rand <= 0.1F) {
                            if (self.level().getBiome(this.getSelf().getOnPos()).is(Biomes.DESERT)) {
                                copyEntity = EntityType.CAMEL.create(this.getSelf().level());
                            } else {
                                copyEntity = EntityType.HORSE.create(this.getSelf().level());
                            }
                        } else if (rand <= 0.3F) {
                            Holder<Biome> biome = self.level().getBiome(this.getSelf().getOnPos());
                            if (biome.is(Biomes.BAMBOO_JUNGLE)) {
                                copyEntity = EntityType.PANDA.create(this.getSelf().level());
                            } else if (biome.is(Biomes.DESERT)) {
                                copyEntity = ModEntities.TERRIER_DOG.create(this.getSelf().level());
                            } else if (biome.is(Biomes.TAIGA)) {
                                copyEntity = EntityType.WOLF.create(this.getSelf().level());
                            } else if (biome.is(Biomes.JUNGLE) ||
                                    biome.is(Biomes.SPARSE_JUNGLE)) {
                                copyEntity = EntityType.PARROT.create(this.getSelf().level());
                            } else {
                                copyEntity = EntityType.COW.create(this.getSelf().level());
                            }
                        } else if (rand <= 0.4F) {
                            copyEntity = EntityType.COW.create(this.getSelf().level());
                        } else if (rand <= 0.45F) {
                            copyEntity = EntityType.CAT.create(this.getSelf().level());
                        } else if (rand <= 0.7F) {
                            copyEntity = EntityType.SHEEP.create(this.getSelf().level());
                        } else {
                            copyEntity = EntityType.PIG.create(this.getSelf().level());
                        }

                        if (copyEntity != null) {
                            PowerTypes.setPlaneOfExisting(copyEntity, worldId);
                            PowerTypes.setTicksUntilGone(
                                    copyEntity,
                                    PowerTypes.getForeignWorldMaxTime(worldId),
                                    worldId
                            );
                            copyEntity.moveTo(
                                    spawnPos.x,
                                    spawnPos.y,
                                    spawnPos.z,
                                    self.getYRot(),
                                    self.getXRot()
                            );
                            self.level().addFreshEntity(copyEntity);
                        }
                    } else {
                        if (self.level().getBiome(this.getSelf().getOnPos()).is(Biomes.DRIPSTONE_CAVES)) {
                            copyEntity = EntityType.AXOLOTL.create(this.getSelf().level());

                            if (copyEntity != null) {

                                copyEntity.moveTo(
                                        spawnPos.x,
                                        spawnPos.y,
                                        spawnPos.z,
                                        self.getYRot(),
                                        self.getXRot()
                                );
                                PowerTypes.setPlaneOfExisting(copyEntity, worldId);
                                PowerTypes.setTicksUntilGone(
                                        copyEntity,
                                        PowerTypes.getForeignWorldMaxTime(worldId),
                                        worldId
                                );
                                self.level().addFreshEntity(copyEntity);
                            }
                        }
                    }
                }
            }
        }

        // Spawn a random listed player
        if (copiedPlayers <= 1) {
            float chance = ClientNetworking.getAppropriateConfig().d4cSettings.chanceToEncounterPlayer;
            if (chance > 0 && (Math.random()*1 < chance)) {
                Vec3 spawnPos = findWorldMergeSpawnPosition(
                        sl,
                        spawnRadiusPlayers
                );

                if (spawnPos == null) {
                    return;
                }

                Entity copyEntity = ModEntities.D4C_CLONE.create(this.getSelf().level());

                if (!(copyEntity instanceof D4CCloneEntity copy)) {
                    return;
                }

                if (MainUtil.playerNames == null || MainUtil.playerNames.isEmpty()) {
                    return;
                }

                List<Map.Entry<String, UUID>> players =
                        new ArrayList<>(MainUtil.playerNames.entrySet());

                Map.Entry<String, UUID> randomPlayer =
                        players.get(this.getSelf().getRandom().nextInt(players.size()));
                if (randomPlayer == null) {
                    return;
                }

                String playerName = randomPlayer.getKey();
                UUID playerUUID = randomPlayer.getValue();
                if (playerUUID != null && playerUUID.equals(self.getUUID())) {
                    //I don't want to spawn 2 of myself lol
                    return;
                }

                copy.setDisguiseName(playerName);
                copy.setCustomName(Component.literal(playerName));
                copy.setCustomNameVisible(true);
                copy.setPlayerUUID(playerUUID);

                copy.moveTo(
                        spawnPos.x,
                        spawnPos.y,
                        spawnPos.z,
                        self.getYRot(),
                        self.getXRot()
                );

                // Alternate universe
                ((IEntityAndData) copy).rdbt$setNativeCopy(playerUUID);

                PowerTypes.setPlaneOfExisting(copy, worldId);
                PowerTypes.setTicksUntilGone(
                        copy,
                        PowerTypes.getForeignWorldMaxTime(worldId),
                        worldId
                );

                self.level().addFreshEntity(copy);
            }
        }
    }

    @Nullable
    public Vec3 findWorldMergeSpawnPositionAnimal(
            ServerLevel level,
            double radius
    ) {
        int attempts = 40;
        double minDistance = 2.5D+ (0.5);

        for (int i = 0; i < attempts; i++) {

            double angle = Math.random() * Math.PI * 2.0D;

            // Random distance between minDistance and radius
            double distance = minDistance
                    + Math.sqrt(Math.random()) * (radius - minDistance);

            double x = self.getX() + Math.cos(angle) * distance;
            double z = self.getZ() + Math.sin(angle) * distance;

            int baseY = Mth.floor(self.getY());

            for (int yOffset = -4; yOffset <= 4; yOffset++) {

                double y = baseY + yOffset;

                Vec3 candidate = new Vec3(x, y, z);

                AABB yesbox = EntityType.HORSE.getAABB(self.getX(),self.getY(),self.getZ());

                AABB testBox = yesbox.move(
                        candidate.x - self.getX(),
                        candidate.y - self.getY(),
                        candidate.z - self.getZ()
                );

                if (level.noCollision(self, testBox)) {
                    return candidate;
                }
            }
        }

        return null;
    }
    @Nullable
    public Vec3 findWorldMergeSpawnPosition(
            ServerLevel level,
            double radius
    ) {
        int attempts = 40;
        double minDistance = 2.5D+ (0.5);

        for (int i = 0; i < attempts; i++) {

            double angle = Math.random() * Math.PI * 2.0D;

            // Random distance between minDistance and radius
            double distance = minDistance
                    + Math.sqrt(Math.random()) * (radius - minDistance);

            double x = self.getX() + Math.cos(angle) * distance;
            double z = self.getZ() + Math.sin(angle) * distance;

            int baseY = Mth.floor(self.getY());

            for (int yOffset = -4; yOffset <= 4; yOffset++) {

                double y = baseY + yOffset;

                Vec3 candidate = new Vec3(x, y, z);

                AABB yesbox = EntityType.PLAYER.getAABB(self.getX(),self.getY(),self.getZ());

                AABB testBox = yesbox.move(
                        candidate.x - self.getX(),
                        candidate.y - self.getY(),
                        candidate.z - self.getZ()
                );

                if (level.noCollision(self, testBox)) {
                    return candidate;
                }
            }
        }

        return null;
    }

    public static final boolean debugCollision = false;

    public boolean createParallelPlayerCopy(
            ServerLevel level,
            Player original,
            Vec3 spawnPos,
            byte worldId,
            boolean isDuplicated
    ) {
        Entity copyEntity = ModEntities.D4C_CLONE.create(this.getSelf().level());

        if (!(copyEntity instanceof D4CCloneEntity copy)) {
            return false;
        }

        // -------------------------------------------------
        // UNIVERSAL STUFF YOU ACTUALLY WANT TO PRESERVE
        // -------------------------------------------------

        // Name
        if (original.hasCustomName()) {
            copy.setCustomName(original.getCustomName());
            copy.setCustomNameVisible(original.isCustomNameVisible());
        }


        if (original.getUUID().equals(self.getUUID())){
            copy.setSafeCopy(true);
        }
        IPlayerEntity pl = ((IPlayerEntity) original);
        ItemStack visage = pl.roundabout$getMaskSlot();
        copy.setVisage(visage.copy());
        copy.setPlayer(original);
        if (Math.random() < ClientNetworking.getAppropriateConfig().d4cSettings.chanceForFatClone){
           copy.roundabout$setWidthFactor((byte) (Math.random() * 7 + 1));
        }
        copy.setFate(((IPlayerEntity)original).roundabout$getFate());

        if (ClientNetworking.getAppropriateConfig().d4cSettings.minionsKeepArmor) {
            copy.setItemSlot(EquipmentSlot.HEAD, original.getItemBySlot(EquipmentSlot.HEAD).copy());
            copy.setItemSlot(EquipmentSlot.CHEST, original.getItemBySlot(EquipmentSlot.CHEST).copy());
            copy.setItemSlot(EquipmentSlot.LEGS, original.getItemBySlot(EquipmentSlot.LEGS).copy());
            copy.setItemSlot(EquipmentSlot.FEET, original.getItemBySlot(EquipmentSlot.FEET).copy());
        }
        copy.initializeHand(original.getMainHandItem().copy(), original);
        copy.setItemSlot(EquipmentSlot.OFFHAND, original.getOffhandItem().copy());
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            copy.setDropChance(slot, 0.0F);
        }

        ItemStack standDisc = ((StandUser)original).roundabout$getStandDisc();
        if (standDisc != null && !standDisc.isEmpty() && standDisc.getItem() instanceof StandDiscItem sdi){
            if (!(sdi.standPowers instanceof PowersD4C)){
                float randomChance = ClientNetworking.getAppropriateConfig().d4cSettings.chanceForAltStands;
                if (Math.random() <= randomChance && !ModItems.getPoolForMob(copy).isEmpty()) {
                    int index = (int) (Math.floor(Math.random() * ModItems.getPoolForMob(copy).size()));
                    ItemStack stack = ModItems.getPoolForMob(copy).get(index).getDefaultInstance();
                    if (!stack.isEmpty() && stack.getItem() instanceof StandDiscItem SD) {
                        ((StandUser) copy).roundabout$setStandDisc(stack);
                    }
                } else {
                    ((StandUser) copy).roundabout$setStandDisc(standDisc);
                }
            }
        }

        // Rotation
        copy.setYRot(original.getYRot());
        copy.setXRot(original.getXRot());

        // -------------------------------------------------
        // ENTITY-SPECIFIC APPEARANCE
        // -------------------------------------------------


        // Position
        copy.moveTo(
                spawnPos.x,
                spawnPos.y,
                spawnPos.z,
                original.getYRot(),
                original.getXRot()
        );

        // Alternate universe
        ((IEntityAndData)copy).rdbt$setNativeCopy(original.getUUID());
        PowerTypes.setPlaneOfExisting(copy, worldId);
        if (isDuplicated){
            copy.setSpawned(true);
            ((IEntityAndData)copy).rdbt$setNativeTo((byte) 3);
            ((IEntityAndData)copy).rdbt$setOriginWorld((byte) 3);
        } else {
            PowerTypes.setTicksUntilGone(copy, PowerTypes.getForeignWorldMaxTime(worldId),worldId);
        }


        level.addFreshEntity(copy);
        return true;
    }
    public boolean createParallelCopy(
            ServerLevel level,
            LivingEntity original,
            Vec3 spawnPos,
            byte worldId
    ) {
        Entity copyEntity = original.getType().create(level);

        if (!(copyEntity instanceof LivingEntity copy)) {
            return false;
        }

        if (copyEntity instanceof Monster mn){
            ((IMob)mn).roundabout$setConfusionTicks(20);
        }

        // -------------------------------------------------
        // UNIVERSAL STUFF YOU ACTUALLY WANT TO PRESERVE
        // -------------------------------------------------

        // Name
        if (original.hasCustomName()) {
            copy.setCustomName(original.getCustomName());
            copy.setCustomNameVisible(original.isCustomNameVisible());
        }

        // Rotation
        copy.setYRot(original.getYRot());
        copy.setXRot(original.getXRot());

        // -------------------------------------------------
        // ENTITY-SPECIFIC APPEARANCE
        // -------------------------------------------------

        copyMobAppearance(original, copy);

        // Position
        copy.moveTo(
                spawnPos.x,
                spawnPos.y,
                spawnPos.z,
                original.getYRot(),
                original.getXRot()
        );

        // Alternate universe
        PowerTypes.setPlaneOfExisting(copy, worldId);
        PowerTypes.setTicksUntilGone(copy, PowerTypes.getForeignWorldMaxTime(worldId),worldId);

        level.addFreshEntity(copy);

        return true;
    }
    public void copyMobAppearance(LivingEntity original, LivingEntity copy) {

        // Horses
        if (original instanceof Horse originalHorse
                && copy instanceof Horse copyHorse) {

            copyHorse.setVariant(originalHorse.getVariant());
        }

        ((IEntityAndData)copy).rdbt$setNativeCopy(original.getUUID());

        if (original instanceof Mob mb && copy instanceof Mob mb2){
            if (original instanceof AgeableMob ag && copy instanceof AgeableMob ag2){
                ag2.setAge(ag.getAge());
            }
            mb2.setBaby(mb.isBaby());

            mb2.setItemSlot(EquipmentSlot.HEAD, mb.getItemBySlot(EquipmentSlot.HEAD).copy());
            mb2.setItemSlot(EquipmentSlot.CHEST, mb.getItemBySlot(EquipmentSlot.CHEST).copy());
            mb2.setItemSlot(EquipmentSlot.LEGS, mb.getItemBySlot(EquipmentSlot.LEGS).copy());
            mb2.setItemSlot(EquipmentSlot.FEET, mb.getItemBySlot(EquipmentSlot.FEET).copy());
            mb2.setItemSlot(EquipmentSlot.MAINHAND, mb.getMainHandItem().copy());
            mb2.setItemSlot(EquipmentSlot.OFFHAND, mb.getOffhandItem().copy());
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                mb2.setDropChance(slot, 0.0F);
            }

        }
        if (original instanceof Butterfly ogfly
                && copy instanceof Butterfly copyfly) {

            copyfly.setVariantId(ogfly.getVariant());
        }
        // Cats
        if (original instanceof Cat originalCat
                && copy instanceof Cat copyCat) {

            copyCat.setVariant(originalCat.getVariant());
        }
        if (original instanceof Phantom originalPhantom
                && copy instanceof Phantom copyPhantom) {

            copyPhantom.setPhantomSize(originalPhantom.getPhantomSize());
        }
        if (original instanceof Slime originalSlime
                && copy instanceof Slime copySlime) {

            copySlime.setSize(originalSlime.getSize(), true);
        }
        // Sheep
        if (original instanceof Sheep originalSheep
                && copy instanceof Sheep copySheep) {

            copySheep.setColor(originalSheep.getColor());
        }

        // Parrots
        if (original instanceof Parrot originalParrot
                && copy instanceof Parrot copyParrot) {

            copyParrot.setVariant(originalParrot.getVariant());
        }
        // Aestheticians
        if (original instanceof Aesthetician originalAya
                && copy instanceof Aesthetician copyAya) {

            copyAya.setSkinNumber(originalAya.getSkinNumber());
        }
        // Rabbits
        if (original instanceof Rabbit originalRabbit
                && copy instanceof Rabbit copyRabbit) {

            copyRabbit.setVariant(originalRabbit.getVariant());
        }

        // Foxes
        if (original instanceof Fox originalFox
                && copy instanceof Fox copyFox) {

            copyFox.setVariant(originalFox.getVariant());
        }

        // Axolotls
        if (original instanceof Axolotl originalAxolotl
                && copy instanceof Axolotl copyAxolotl) {

            copyAxolotl.setVariant(originalAxolotl.getVariant());
        }

        // Frogs
        if (original instanceof Frog originalFrog
                && copy instanceof Frog copyFrog) {

            copyFrog.setVariant(originalFrog.getVariant());
        }

        // Tropical fish
        if (original instanceof TropicalFish originalFish
                && copy instanceof TropicalFish copyFish) {

            copyFish.setVariant(originalFish.getVariant());
        }
        float randomChance = ClientNetworking.getAppropriateConfig().d4cSettings.chanceForAltMobs;
        if (Math.random() <= randomChance) {
            if (copy instanceof Wolf pg) {
                byte skin = (byte) (((int) (Math.random() * 3)) + 1);
                ((IWolf) copy).roundabout$setAlt(skin);
            }
            if (copy instanceof Sheep pg) {
                byte skin = (byte) (((int) (Math.random() * 3)) + 1);
                ((ISheep) copy).roundabout$setAlt(skin);
            }
            if (copy instanceof Pig pg) {
                byte skin = (byte) (((int) (Math.random() * 3)) + 1);
                ((IPig) copy).roundabout$setAlt(skin);
            }
            if (copy instanceof IronGolem pg) {
                byte skin = (byte) (((int) (Math.random() * 3)) + 1);
                ((IIronGolem) copy).roundabout$setAlt(skin);
            }
            if (copy instanceof Rabbit copyRabbit) {
                byte skin = (byte) (((int) (Math.random() * 3)) + 1);
                if (skin == 1) {
                    copyRabbit.setVariant(Rabbit.Variant.EVIL);
                }
            }
        }
    }

    @Nullable
    public Vec3 findWorldMergeChestSpawnPosition(
            ServerLevel level,
            Entity entity,
            double radius
    ) {
        int attempts = 40;
        double minDistance = 3.5D;

        for (int i = 0; i < attempts; i++) {

            double angle = Math.random() * Math.PI * 2.0D;

            double distance = minDistance
                    + Math.sqrt(Math.random()) * (radius - minDistance);

            double x = self.getX() + Math.cos(angle) * distance;
            double z = self.getZ() + Math.sin(angle) * distance;

            int blockX = Mth.floor(x);
            int blockZ = Mth.floor(z);

            int baseY = Mth.floor(self.getY());

            for (int yOffset = -4; yOffset <= 4; yOffset++) {

                int blockY = baseY + yOffset;

                BlockPos groundPos = new BlockPos(blockX, blockY - 1, blockZ);
                BlockPos chestPos = new BlockPos(blockX, blockY, blockZ);
                BlockPos abovePos = new BlockPos(blockX, blockY + 1, blockZ);

                // Must have something to sit on.
                if (level.getBlockState(groundPos).isAir()) {
                    continue;
                }

                // Chest's block space must be empty.
                if (!level.getBlockState(chestPos).isAir()) {
                    continue;
                }

                // One full block of clearance above the chest.
                if (!level.getBlockState(abovePos).isAir()) {
                    continue;
                }

                // Make sure the entity itself isn't colliding with anything.
                Vec3 candidate = new Vec3(
                        blockX + 0.5D,
                        blockY,
                        blockZ + 0.5D
                );

                AABB testBox = entity.getBoundingBox().move(
                        candidate.x - entity.getX(),
                        candidate.y - entity.getY(),
                        candidate.z - entity.getZ()
                );

                if (level.noCollision(entity, testBox)) {
                    return candidate;
                }
            }
        }

        return null;
    }

    @Nullable
    public Vec3 findWorldMergeSpawnPosition(
            ServerLevel level,
            Entity entity,
            double radius,
            int offset
    ) {
        int attempts = 40;
        double minDistance = 3.5D+ (entity.getBbWidth()/2);

        for (int i = 0; i < attempts; i++) {

            double angle = Math.random() * Math.PI * 2.0D;

            // Random distance between minDistance and radius
            double distance = minDistance
                    + Math.sqrt(Math.random()) * (radius - minDistance);

            double x = self.getX() + Math.cos(angle) * distance;
            double z = self.getZ() + Math.sin(angle) * distance;

            int baseY = Mth.floor(self.getY());

            for (int yOffset = -offset; yOffset <= offset; yOffset++) {

                double y = baseY + yOffset;

                Vec3 candidate = new Vec3(x, y, z);

                AABB testBox = entity.getBoundingBox().move(
                        candidate.x - entity.getX(),
                        candidate.y - entity.getY(),
                        candidate.z - entity.getZ()
                );

                if (level.noCollision(entity, testBox)) {
                    return candidate;
                }
            }
        }

        return null;
    }
    public static int getDeductionTicks(Entity target, double distance){
        if (target instanceof Player pl) {
            int now = pl.tickCount;
            if (pl.getLastHurtByMob() instanceof Player pl2){
                boolean recentlyInCombat =
                        now - pl.getLastHurtByMobTimestamp() < 600 ||
                                now - pl.getLastHurtMobTimestamp() < 600;

                if (recentlyInCombat){
                    if (PowerTypes.isInD4CWorldWithRender(target)){
                        if (distance >= 15) {
                            return 6;
                        } else if (distance >= 14){
                            return 3;
                        } else if (distance >= 12){
                            return 2;
                        }
                    }
                }
            }
        }

        return 1;
    }
    public void isekaiTarget(Entity target){
        if (isEligable()) {
            this.setAttackTimeDuring(-7);
            if (target != null && target.distanceTo(self) > grabRange+0.75F ||
                    MainUtil.isBossMob(target)) {
                target = null;
            }
            if (target != null && !target.isRemoved()){
                if (target instanceof D4CCloneEntity d4CCloneEntity && d4CCloneEntity.getSafeCopy()
                        && d4CCloneEntity.getPlayerUUID().isPresent() &&
                        d4CCloneEntity.getPlayerUUID().get().equals(self.getUUID())) {
                    d4CCloneEntity.peaceOut();
                    setCooldown(PowerIndex.SKILL_1_SNEAK,20);
                    playStandUserOnlySoundsIfNearby(WORLD_MERGE, 50, false, false);
                } else {
                    setCooldown(PowerIndex.SKILL_1_SNEAK,300);
                    Vector3f color = new Vector3f(0.97F, 1F, 0.3F);
                    int worldId = ((int) (Math.random() * 2)) + 6;
                    PowerTypes.setPlaneOfExisting(target, (byte) worldId);
                    if (target instanceof Player pl) {
                        populateWorld((byte) worldId, false);
                    }

                    MainUtil.sendParticlesIfPossible(self, self.level(),
                            new DustParticleOptions(
                                    color,
                                    1.0F
                            ), target.getEyePosition().x,
                            target.getEyePosition().y, target.getEyePosition().z,
                            20, 0.3, 0.3, 0.3, 0.3);
                    playStandUserOnlySoundsIfNearby(WORLD_MERGE, 50, false, false);
                }
            } else {
                setCooldown(PowerIndex.SKILL_1_SNEAK,200);
            }
            if (target == null){
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.PUNCH_1_SOUND_EVENT,
                        SoundSource.PLAYERS, 0.95F, 1F);
            }
            enactEligability();
        } else {
            xTryPower(PowerIndex.NONE,true);
            animateStand(StandEntity.IDLE);
        }
    }
    public boolean canSummonClones(){
        return getCommandPoints() >= getSummonCost() || getCreative();
    }
    public void spawnCloneServer(){
        if (!onCooldown(PowerIndex.SKILL_2)) {

            if (canSummonClones()) {
                if (isEligable() && self instanceof ServerPlayer sp) {
                    if (createParallelPlayerCopy((ServerLevel) sp.level(),
                            sp, sp.getPosition(1f), (byte) 0, true)) {
//                        List<D4CCloneEntity> lev = self.level().getNearbyEntities(D4CCloneEntity.class, HURT_BY_TARGETING, self, self.getBoundingBox().inflate(30));
//                        int cloneNum = 0;
//                        if (!lev.isEmpty()) {
//                            for (D4CCloneEntity target : lev)
//                                if (target.getSafeCopy() && target.getPlayerUUID().isPresent() && target.getPlayerUUID().get().equals(self.getUUID())) {
//                                    cloneNum++;
//                                }
//                        }
                        addEXP(1);
                        setCooldown(PowerIndex.SKILL_2, 40);
                        Vector3f color = new Vector3f(0.97F, 1F, 0.3F);
                        MainUtil.sendParticlesIfPossible(self, self.level(),
                                new DustParticleOptions(
                                        color,
                                        1.0F
                                ), sp.getEyePosition().x,
                                sp.getEyePosition().y, sp.getEyePosition().z,
                                20, 0.3, 0.3, 0.3, 0.3);
                        playStandUserOnlySoundsIfNearby(D4C_CLONE, 27, false, false);
                        enactEligability();
                        if (!getCreative()) {
                            setCommandPointsAndUpdate(commandPoints - getSummonCost());
                            resetCombatState(160);
                        }
                    }
                }
            }
        }
    }
    public void useUpBanner(ItemStack banner){
        if (self instanceof ServerPlayer pl) {
            pl.getCooldowns().addCooldown(banner.getItem(),getRechargeTime());
            playSoundIfPossible(self.level(),null, pl.blockPosition(), SoundEvents.ARMOR_EQUIP_LEATHER,
                    SoundSource.PLAYERS, 1F, 1);
            canHoldBanner = false;
            saveDiscAndSync();
            pl.swing(InteractionHand.MAIN_HAND,true);
        }
    }

    @Override
    public int getDisplayPowerInventoryScale(){
        return 25;
    }

    @Override
    public StandEntity getNewStandEntity() {
        byte skin = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skin == D4CEntity.OLD){return ModEntities.D4C_OLD.create(this.getSelf().level());}
        if (skin == D4CEntity.OLDER){return ModEntities.D4C_OLDER.create(this.getSelf().level());}
        if (skin == D4CEntity.ULTIMATE){return ModEntities.D4C_ULTIMATE.create(this.getSelf().level());}
        if (skin == D4CEntity.DG13){return ModEntities.D4C_DG13.create(this.getSelf().level());}
        return ModEntities.D4C.create(this.getSelf().level());
    }
    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_1_GUARD, SKILL_1_CROUCH_GUARD -> {
                betweenVisionClient();
            }
            case SKILL_1_NORMAL -> {
                worldMergingClient();
            }
            case SKILL_1_CROUCH -> {
                worldTakingClient();
            }
            case SKILL_2_NORMAL -> {
                makeCloneClient();
            }
            case SKILL_2_GUARD,SKILL_2_CROUCH_GUARD -> {
                switchCloneClient();
            }
            case SKILL_2_CROUCH -> {
                replaceBodyClient();
            }
            case SKILL_3_GUARD,SKILL_3_CROUCH_GUARD -> {
                meltDodgeClient();
            }
            case SKILL_3_NORMAL -> {
                dashOrBlockSwitchClient();
            }
            case SKILL_3_CROUCH -> {
                chopClient();
            }
            case SKILL_4_NORMAL -> {
                worldHopClient();
            }
            case SKILL_4_CROUCH -> {
                worldHop2Client();
            }
            case SKILL_4_GUARD,SKILL_4_CROUCH_GUARD -> {
                switchMinionActivate();
            }
        }
    }

    public int gtimer = 0;
    public void switchMinionActivate(){
        if (isInSelectionMode){
            switchBlockMode();
            return;
        }
        if (PowerTypes.isInD4CWorld(self)){
            return;
        }

        if (cloneInReach != null && canExecuteMoveWithLevel(getCloneCommandLevel()) && gtimer <= 0){
            tryIntPowerPacket(PowerIndex.POWER_4_BLOCK, cloneInReach.getId());
            this.self.playSound(ModSounds.SNAP_EVENT, 200F, 1.1F);
            gtimer = 3;
        }
    }

    @Override
    public float getPickMiningSpeed() {
        return 12F;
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
    public float getMiningMultiplier() {
        return (float) (1F*(ClientNetworking.getAppropriateConfig().
                d4cSettings.miningSpeedMultiplierD4c *0.01));
    }
    @Override
    public int getMiningLevel() {
        return ClientNetworking.getAppropriateConfig().d4cSettings.getMiningTierD4c;
    }
    @Override
    public int getMaxGuardPoints(){
        return ClientNetworking.getAppropriateConfig().d4cSettings.d4cGuardPoints;
    }
    public void worldHopClient(){
        if (isInSelectionMode){
            flipSelectionMode();
            return;
        }
        if (PowerTypes.isInD4CWorld(self)){
            altBlockGrabClient();
            return;
        }
        if (altBlockPos != null){
            if (!this.onCooldown(PowerIndex.SKILL_4_SNEAK)) {
                tryPowerPacket(PowerIndex.POWER_4_BONUS);
            }
            return;
        }
        if (canExecuteMoveWithLevel(getDimensionLevel())){
            if (isEligable()) {
                tryPowerPacket(PowerIndex.POWER_4);
            }
        }
    }

    public void flipSelectionMode(){
        tryPowerPacket(PowerIndex.SPECIAL_FINISH);
        this.self.playSound(ModSounds.D4C_MENU_TOGGLE_ON_EVENT, 200F, 1.0F);
    }
    public void flipSelectionModeServer(){
        isInSelectionMode = !isInSelectionMode;
        saveDiscAndSync();
    }

    public void worldHop2Client(){
        if (isInSelectionMode){
            flipSelectionMode();
            return;
        }
        if (PowerTypes.isInD4CWorld(self)){
            altBlockGrabClient();
            return;
        }

        if (altBlockPos != null){
            if (!this.onCooldown(PowerIndex.SKILL_4_SNEAK)) {
                tryPowerPacket(PowerIndex.POWER_4_SNEAK_EXTRA);
            }
            return;
        }
        if (canExecuteMoveWithLevel(getCloneCommandLevel())){
            flipSelectionMode();
        }
    }
    public void removeAltBlock() {
        if (altBlockPos != null && !onCooldown(PowerIndex.SKILL_4_SNEAK)) {
            altBlockPos = null;
            altState = null;
            setCooldown(PowerIndex.SKILL_4_SNEAK,15);
            saveDiscAndSync();
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.DING_EVENT, SoundSource.PLAYERS, 0.95F, 0.9F);
        }
    }

    public void spawnAltBlock(){
        if (altBlockPos != null && !onCooldown(PowerIndex.SKILL_4_SNEAK)) {
            if (altState != null) {
                Vec3 vecPos = self.getEyePosition().add(self.getForward());
                BlockD4CEntity wall =
                        // slightly off to not z-fight

                        new BlockD4CEntity(
                                self.level(),
                                vecPos.x,
                                vecPos.y,
                                vecPos.z,
                                altState
                        );
                wall.setStartPos(altBlockPos);
                wall.timing = 200;
                wall.user = self;
                wall.tsmove = true;
                setCooldown(PowerIndex.SKILL_4_SNEAK,15);
                wall.isWhiteAlbumWall = true;
                wall.canGrief = MainUtil.getIsGamemodeApproriateForGrief(self);
                PowerTypes.copyPlaneOfExisting(self, wall);
                self.level().addFreshEntity(wall);
                playStandUserOnlySoundsIfNearby(BLOCK_ATTRACT, 27, false,false);
            }
            altBlockPos = null;
            altState = null;
            saveDiscAndSync();
        }
    }
    public void altBlockGrabClient(){
        if (!this.onCooldown(PowerIndex.SKILL_4_SNEAK)) {
            BlockPos blockPos = getPickBlock();
            if (blockPos != null){
                tryBlockPosPowerPacket(PowerIndex.POWER_4_EXTRA,blockPos);
            }
        }
    }

    public BlockPos altBlockPos = null;

    //Selection Task Block
    public BlockPos altStartBlockPos = null;
    //Selection Task Block END
    public BlockPos altEndBlockPos = null;

    //Whatever is stored here on the server will be fed to subsequent clones given via packets
    public byte storedTask = 0;

    public boolean sendTaskToServer(byte tas){
        Roundabout.LOGGER.info("tas: "+tas);
        boolean needsZone = (tas == MINING || tas == FARMING || tas == BUILDING || tas == HUNTING_MONSTERS ||
                tas == HUNTING_ANIMALS || tas == HUNTING_PLAYERS);
        if (needsZone && (altStartBlockPos == null || altEndBlockPos == null)){
            //mesage
            if (self instanceof Player pp){
                pp.displayClientMessage(Component.translatable("text.roundabout.d4c.reject").withStyle(ChatFormatting.RED), true);
            }
            return false;
        }
        if ( selectedClones != null
        && !selectedClones.isEmpty()) {
            if (needsZone) {
                C2SPacketUtil.d4cTaskDefine(altStartBlockPos, altEndBlockPos, tas);
            } else {
                C2SPacketUtil.d4cTaskDefine2(tas);
            }
            for (D4CCloneEntity value : selectedClones) {
                C2SPacketUtil.intToServerPacket(PacketDataIndex.D4C_ORDER_MINION,
                        value.getId());
            }
            altStartBlockPos = null;
            altEndBlockPos = null;
            altBlockPhase = 0;
            selectedClones.clear();
            this.self.playSound(ModSounds.D4C_MENU_CLONE_TASK_EVENT, 200F, 1.5F);
            return true;
        }
        return false;
    }
    public void receiveTaskFromServer(BlockPos start, BlockPos end, byte taskType){

        altStartBlockPos = start;
        altEndBlockPos = end;
        storedTask = taskType;
    }
    public void receiveTaskFromServer2(byte taskType){
        storedTask = taskType;
    }
    public void taskMinion(D4CCloneEntity d4CCloneEntity){
        if ((MainUtil.getIsGamemodeApproriateForGrief(self))
        || (storedTask != FARMING && storedTask != MINING && storedTask != BUILDING)) {
            self.setLastHurtMob(null);
            self.setLastHurtByMob(null);
            self.setLastHurtByPlayer(null);
            ((StandUser)d4CCloneEntity).roundabout$deeplyRemoveAttackTarget();
            d4CCloneEntity.resetBuildTask();
            d4CCloneEntity.altStartBlockPos = altStartBlockPos;
            d4CCloneEntity.altEndBlockPos = altEndBlockPos;
            d4CCloneEntity.storedTask = storedTask;
            if (storedTask == MINING) {
                d4CCloneEntity.tickMiningZoneLimit();
            }
        }
    }


    public boolean isStateFine(BlockState state, BlockPos pos){
        return (!(state.getBlock() instanceof D4CPortalBlock) &&
                !(state.getBlock() instanceof NetherPortalBlock) &&
                !(state.getBlock() instanceof EndGatewayBlock) &&
                !(state.getBlock() instanceof EndPortalBlock) &&
                !(state.getBlock() instanceof DoorBlock) &&
                !(state.getBlock() instanceof CoffinBlock) &&
                !(state.getBlock() instanceof BedBlock) &&
                !(state.getBlock() instanceof GoddessStatueBlock) &&
                !(state.getBlock() instanceof BarrierBlock) &&
                self.level().getBlockEntity(pos) == null &&
                !(state.getBlock() instanceof LightBlock));
    }


    public int altBlockPhase = 0;
    BlockState altState = null;
    @SuppressWarnings("deprecation")
    public void altBlockGrab(){
        if (!self.level().isClientSide() && !onCooldown(PowerIndex.SKILL_4_SNEAK)) {
            if (grabBlock != null) {
                StandEntity stand = getStandEntity(this.self);
                if (Objects.nonNull(stand)) {
                    BlockState state = self.level().getBlockState(grabBlock);
                    if (state != null && state.isSolid()) {
                        if (isStateFine(state,grabBlock)) {
                            setCooldown(PowerIndex.SKILL_4_SNEAK,15);
                            altState = state;
                            altBlockPos = grabBlock;
                            saveDiscAndSync();
                            this.setAttackTimeDuring(-5);
                            this.setActivePower(PowerIndex.POWER_2_BONUS);
                            playStandUserOnlySoundsIfNearby(COPY_BLOCK, 27, false,false);
                            this.animateStand(D4CEntity.DRAG_2);
                            this.poseStand(OffsetIndex.GUARD);
                            sendParticlesIfPossible(self.level(), new BlockParticleOption(ParticleTypes.BLOCK, this.getSelf().level().getBlockState(grabBlock)),
                                    grabBlock.getX() + 0.5, grabBlock.getY() + 0.5F, grabBlock.getZ() + 0.5F,
                                    30, 1, 1, 1, 0.4);
                        }
                    }
                }
            }
        }
    }

    public BlockPos grabBlock = null;
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos blockPos){
        this.grabBlock = blockPos;
        return tryPower(move, forced);
    }

    public void meltDodgeClient(){
        if (isInSelectionMode){
            return;
        }

        if (!this.onCooldown(PowerIndex.SKILL_EXTRA) && isEligable() &&
        canExecuteMoveWithLevel(getMengerLevel())) {
            tryPowerPacket(PowerIndex.POWER_3_BLOCK);
        }
    }
    public void pullIntoRealityClient(){
        if (!onCooldown(PowerIndex.SKILL_EXTRA_2)) {
            Entity targetEntity = MainUtil.getTargetEntity(this.getSelf(), getReach());
            if (targetEntity != null && targetEntity.isAlive()) {
                tryIntPowerPacket(PowerIndex.POWER_2_BONUS, targetEntity.getId());
            }
        }
    }

    public void exitD4CClient(){
        if (isEligableForExit()){
            tryPowerPacket(PowerIndex.POWER_1_BONUS);
        }
    }
    public void worldTakingClient(){

        if (isInSelectionMode){
            ClientUtil.openMinion();
            return;
        }
        if (PowerTypes.isInD4CWorld(self)){
            exitD4CClient();
        } else if (!this.onCooldown(PowerIndex.SKILL_1_SNEAK) && isEligable()) {
            if (this.activePower == PowerIndex.POWER_1_SNEAK) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                tryPowerPacket(PowerIndex.NONE);
            } else {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1_SNEAK, true);
                tryPowerPacket(PowerIndex.POWER_1_SNEAK);
            }
        }
    }
    public void worldMergingClient(){

        if (isInSelectionMode){
            ClientUtil.openMinion();
            return;
        }
        if (PowerTypes.isInD4CWorld(self)){
            exitD4CClient();
        } else if (!this.onCooldown(PowerIndex.SKILL_1) && isEligable()) {
            tryPowerPacket(PowerIndex.POWER_1);
        }
    }
    public boolean seesBetween = false;
    public int seesBetweenTicks = 0;
    public void switchCloneClient(){

        if (isInSelectionMode){
            switchBlockMode();
            return;
        }
        if (PowerTypes.isInD4CWorld(self)){
            return;
        }

        if (cloneInReach != null && canExecuteMoveWithLevel(getReplaceLevel())){
            tryIntPowerPacket(PowerIndex.POWER_2_BLOCK, cloneInReach.getId());
        }
    }
    public boolean isInBlockMode = false;
    public void switchBlockMode(){
        isInBlockMode = !isInBlockMode;
        this.self.playSound(ModSounds.D4C_MENU_TOGGLE_ON_EVENT, 200F, 1.5F);
    }
    public void replaceBodyClient(){

        if (isInSelectionMode){
            switchBlockMode();
            return;
        }
        if (PowerTypes.isInD4CWorld(self)){
            pullIntoRealityClient();
            return;
        }

        if (!this.onCooldown(PowerIndex.SKILL_2_SNEAK) && isEligable()
        && canExecuteMoveWithLevel(getReplaceLevel())) {
            if (canSummonClones()) {
                tryPowerPacket(PowerIndex.POWER_2_SNEAK);
            }
        }
    }
    public void makeCloneClient(){

        if (isInSelectionMode){
            switchBlockMode();
            return;
        }
        if (PowerTypes.isInD4CWorld(self)){
            pullIntoRealityClient();
            return;
        }
        if (!this.onCooldown(PowerIndex.SKILL_2) && isEligable()
        && canExecuteMoveWithLevel(getCloneSpawnLevel())) {
            if (canSummonClones()) {
                tryPowerPacket(PowerIndex.POWER_2);
            }
        }
    }
    private BlockPos getForwardPosition(
            BlockPos origin,
            Direction facing,
            int forward,
            int side,
            int vertical
    ) {
        Direction sideways = facing.getClockWise();

        return origin
                .relative(facing, forward)
                .relative(sideways, side)
                .above(vertical);
    }
    public void tickBetween(){
        if (seesBetween){
            if (!isGuarding()){
                seesBetween = false;
                return;
            }
            seesBetweenTicks++;

            if (seesBetweenTicks >= 10){
                seesBetweenTicks =0;

                Direction dir = RotationUtil.getGravityDirection(self);


                Vec3 originVec = self.getEyePosition(1.0F);
                Vec3 look = self.getLookAngle().normalize();

                int maxDistance = 14;
                int maxSpots = 15;

                double coneAngle = Math.cos(Math.toRadians(30.0D));

                int found = 0;

                BlockPos origin = self.blockPosition();

                for (int x = -maxDistance; x <= maxDistance; x++) {
                    for (int y = -maxDistance; y <= maxDistance; y++) {
                        for (int z = -maxDistance; z <= maxDistance; z++) {

                            BlockPos pos = origin.offset(x, y, z);

                            Vec3 target = Vec3.atCenterOf(pos);

                            // Vector from the player's eyes toward this position.
                            Vec3 toTarget = target.subtract(originVec);

                            double distance = toTarget.length();

                            if (distance < 1.0D || distance > maxDistance) {
                                continue;
                            }

                            Vec3 directionToTarget = toTarget.normalize();

                            // Dot product determines whether this point is inside the cone.
                            if (look.dot(directionToTarget) < coneAngle) {
                                continue;
                            }

                            // Your existing checks.
                            if (!self.level().getBlockState(pos).isSolid()
                                    && !self.level().getBlockState(pos).liquid()
                                    && !self.level().getBlockState(
                                    pos.relative(dir.getOpposite())
                            ).isSolid()
                                    && !self.level().getBlockState(
                                    pos.relative(dir.getOpposite())
                            ).liquid()
                                    && isBetweenSpace(pos, true)) {

                                spawnGravitySpiral(
                                        self.level(),
                                        pos,
                                        RotationUtil.getGravityDirection(self)
                                );

                                if (++found >= maxSpots) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    public void betweenVisionClient(){
        if (isInSelectionMode){
            return;
        }
        seesBetween = !seesBetween;
        seesBetweenTicks = 10;
        if (seesBetween){
            this.getSelf().playSound(ModSounds.STAR_PLATINUM_SCOPE_EVENT, 1.0F, (float) (1.5F + (Math.random() * 0.04F)));
        }
        tickBetween();
    }
    @Override
    public boolean superCancelMining(){
        return isInSelectionMode;
    }
    @Override
    public boolean cancelAllRandomMiningThatBreaksMoves2(){
        return isInSelectionMode || super.cancelAllRandomMiningThatBreaksMoves();
    }
    private static final TargetingConditions HURT_BY_TARGETING = TargetingConditions.forCombat().ignoreLineOfSight().ignoreInvisibilityTesting();
    public void selectOrDeselectAll(){
        if (isInBlockMode){
            if (altBlockPhase > 0){
                altBlockPhase = 0;
                altStartBlockPos = null;
                altEndBlockPos = null;
                this.self.playSound(ModSounds.D4C_MENU_CLONE_DESELECT_EVENT, 200F, 0.8F);
            }
        } else {
            if (selectedClones.isEmpty()) {
                List<D4CCloneEntity> lev = self.level().getNearbyEntities(D4CCloneEntity.class, HURT_BY_TARGETING, self, self.getBoundingBox().inflate(30));
                if (!lev.isEmpty()) {
                    this.self.playSound(ModSounds.D4C_MENU_CLONE_MASS_SELECT_EVENT, 200F, 1.0F);
                    for (D4CCloneEntity target : lev)
                        if (target.getSafeCopy() && target.getPlayerUUID().isPresent() && target.getPlayerUUID().get().equals(self.getUUID())) {
                            selectedClones.add(target);
                        }
                }
            } else {
                this.self.playSound(ModSounds.D4C_MENU_CLONE_DESELECT_EVENT, 200F, 0.8F);
                selectedClones.clear();
            }
        }
    }
    public void dashOrBlockSwitchClient(){

        if (isInSelectionMode){
            selectOrDeselectAll();
            return;
        }
        if (!doVault()) {
            dash();
        }
    }
    public void chopClient(){

        if (isInSelectionMode){
            selectOrDeselectAll();
            return;
        }
        if (!doVault()) {
            if (!canImpale()) {
                return;
            }
            if (!this.onCooldown(PowerIndex.SKILL_3)) {
                if (this.activePower == PowerIndex.POWER_3_SNEAK) {
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    tryPowerPacket(PowerIndex.NONE);
                } else {
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3_SNEAK, true);
                    tryPowerPacket(PowerIndex.POWER_3_SNEAK);
                }
            }
        }
    }

    @Override
    public boolean phaseThroughProjectile(Entity ent){
        return this.getActivePower() == PowerIndex.POWER_3_BLOCK;
    }

    @Override
    public boolean isServerControlledCooldown(byte num){
        if (num == PowerIndex.SKILL_1 || num == PowerIndex.SKILL_1_SNEAK
                || num == PowerIndex.SKILL_EXTRA_2|| num == PowerIndex.SKILL_2
                || num == PowerIndex.SKILL_2_SNEAK|| num == PowerIndex.SKILL_EXTRA
                || num == PowerIndex.SKILL_4_SNEAK || num == PowerIndex.SKILL_4) {
            return true;
        }
        return super.isServerControlledCooldown(num);
    }


    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        if (isInSelectionMode){
            setSkillIcon(context, x, y, 1, StandIcons.D4C_CLONE_COMMAND, PowerIndex.NO_CD);
        } else if (isGuarding()) {
            setSkillIcon(context, x, y, 1, StandIcons.D4C_BETWEEN_VISION, PowerIndex.NO_CD);
        } else if (PowerTypes.isInD4CWorld(self)){
            setSkillIcon(context, x, y, 1, StandIcons.MERGING_RETURN, PowerIndex.NO_CD,0);
        } else if (!isHoldingSneak()){
            setSkillIcon(context, x, y, 1, StandIcons.D4C_PARALLEL_RUNNING, PowerIndex.SKILL_1,0);
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.D4C_PARALLEL_GRAB, PowerIndex.SKILL_1_SNEAK);
        }

        if (isInSelectionMode){
            if (isInBlockMode) {
                setSkillIcon(context, x, y, 2, StandIcons.D4C_BLOCK_SELECTION, PowerIndex.NO_CD);
            }else {
                setSkillIcon(context, x, y, 2, StandIcons.D4C_BLOCK_SELECTION_EXIT, PowerIndex.NO_CD);
            }
        } else if (PowerTypes.isInD4CWorld(self)) {
            setSkillIcon(context, x, y, 2, StandIcons.D4C_PARALLEL_GRAB_2, PowerIndex.SKILL_EXTRA_2, 0);
        } else if (isGuarding()){
            setSkillIcon(context, x, y, 2, StandIcons.D4C_CLONE_SWAP, PowerIndex.SKILL_EXTRA_2, getSwapLevel(),getCommandPoints(),getMaxCommandPoints());
        } else if (!isHoldingSneak()){
            setSkillIcon(context, x, y, 2, StandIcons.D4C_CLONE_SUMMON, PowerIndex.SKILL_2,getCloneSpawnLevel(),getCommandPoints(),getMaxCommandPoints());
        } else {
            setSkillIcon(context, x, y, 2, StandIcons.D4C_CLONE_SWAP_2, PowerIndex.SKILL_2_SNEAK,getReplaceLevel(),getCommandPoints(),getMaxCommandPoints());
        }

        if (isInSelectionMode){
            if (selectedClones != null && selectedClones.isEmpty()) {
                setSkillIcon(context, x, y, 3, StandIcons.D4C_SELECT_ALL, PowerIndex.NO_CD);
            }else {
                setSkillIcon(context, x, y, 3, StandIcons.D4C_DESELECT_ALL, PowerIndex.NO_CD);
            }
        } else if (isGuarding()){
            setSkillIcon(context, x, y, 3, StandIcons.D4C_MELT_DODGE, PowerIndex.SKILL_EXTRA,getMengerLevel());
        } else if (canVault()) {
            setSkillIcon(context, x, y, 3, StandIcons.D4C_LEDGE_GRAB,
                    PowerIndex.GLOBAL_DASH);
        } else if (!isHoldingSneak()) {
                setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        } else {
            setSkillIcon(context, x, y, 3, StandIcons.D4C_CHOP, PowerIndex.SKILL_3,0);
        }

        if (isInSelectionMode){
            setSkillIcon(context, x, y, 4, StandIcons.D4C_SELECTION_MODE_EXIT, PowerIndex.NO_CD);
        } else if (PowerTypes.isInD4CWorld(self)) {
            setSkillIcon(context, x, y, 4, StandIcons.D4C_BLOCK_COPY, PowerIndex.SKILL_4_SNEAK);
        } else if (isGuarding()){
            setSkillIcon(context, x, y, 4, StandIcons.D4C_CLONE_COMMAND_STOP, PowerIndex.NO_CD,getCloneCommandLevel());
        } else if (altBlockPos != null){
            if (!isHoldingSneak()) {
                setSkillIcon(context, x, y, 4, StandIcons.D4C_BLOCK_MERGE, PowerIndex.SKILL_4_SNEAK);
            } else {
                setSkillIcon(context, x, y, 4, StandIcons.D4C_BLOCK_RELEASE, PowerIndex.SKILL_4_SNEAK);
            }
        } else if (!isHoldingSneak()) {
            setSkillIcon(context, x, y, 4, StandIcons.D4C_DIMENSION_HOP_2, PowerIndex.SKILL_4,getDimensionLevel());
        } else {
            setSkillIcon(context, x, y, 4, StandIcons.D4C_SELECTION_MODE_ENTER, PowerIndex.NO_CD,getCloneCommandLevel());
        }
    }
    public int getSummonCost(){
        return ClientNetworking.getAppropriateConfig().d4cSettings.summonCost;
    }

    public void setCommandPointsAndUpdate(int cmd){
        commandPoints = Math.max(0,Math.min(cmd,getMaxCommandPoints()));
        saveDiscAndSync();

    }

    @Override
    public void onActuallyHurt(DamageSource source, float $$1) {
        if (source.getEntity() != null) {
            resetCombatState(400);
        }
    }
    @Override
    public boolean interceptDamageDealtEventTrue(DamageSource $$0, float $$1, LivingEntity target){
        if (self.level().isClientSide() || target == null)
            return false;
        if (getCommandPoints() < getMaxCommandPoints()){
            if (target != null && target.getId() == self.getId()){
                return false;
            }
            if (target.isInvulnerableTo($$0))
                return false;
            if ($$0.is(DamageTypes.MAGIC))
                return false;
            if ($$0.is(DamageTypes.THORNS))
                return false;
            if ($$0.getDirectEntity() instanceof CloneEntity)
                return false;
            if (target instanceof D4CCloneEntity d4c && d4c.getPlayer() != null && d4c.getPlayer().getId() == self.getId()){
                return false;
            }

            resetCombatState(400);

            if ($$0.is(ModDamageTypes.STAND)) {
                setCommandPointsAndUpdate(commandPoints + 4);
            } else if ($$0.is(ModDamageTypes.BULLET) && $$0.getDirectEntity() instanceof RoundaboutBulletEntity rbe &&
            rbe.getAmmoType() == RoundaboutBulletEntity.TOMMY_GUN){
                setCommandPointsAndUpdate(commandPoints + 1);
            } else if ($$0.is(ModDamageTypes.STAND_RUSH)){
                return false;
            } else if ($$0.is(ModDamageTypes.EXPLOSIVE_STAND)){
                setCommandPointsAndUpdate(commandPoints+getSummonCost());
                return false;
            } else {
                if ($$1 < 2){
                    setCommandPointsAndUpdate(commandPoints+3);
                } else {
                    setCommandPointsAndUpdate(commandPoints+7);
                }
            }
        }
        return false;
    }
    @Override
    public void onReplenishCommand() {
        setCommandPointsAndUpdate(getMaxCommandPoints());
    }
    @Override
    public ResourceLocation getChargedIcon(int chargePoints, int maxChargePoints){
        if (chargePoints >= getSummonCost()){
            return StandIcons.MOVE_SQUARE_CHARGED_D4C;
        }
        return StandIcons.MOVE_SQUARE_CHARGED;
    }
    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot){
        if (isInSelectionMode) {
            return super.isAttackIneptVisually(activeP, slot);
        }
        if (slot == 2 && !isGuarding()){
            if (!canSummonClones()){
                return true;
            }
        }
        if (slot == 4 && !isGuarding() && isHoldingSneak()){
            return super.isAttackIneptVisually(activeP, slot);
        }

        boolean dworld = PowerTypes.isInD4CWorld(self);
        if (!(slot == 2 && dworld)){
            if ((slot == 2 || slot == 4) && isGuarding()){
                return cloneInReach == null || super.isAttackIneptVisually(activeP,slot);
            }

            if ((slot == 1 && !isGuarding()) || slot == 2 || (slot == 4 && altBlockPos == null && !isInSelectionMode
                    && !isGuarding()) || (slot == 3 && isGuarding())){
                if (slot == 1 && !isGuarding() && dworld){
                    return !isEligableForExit() || super.isAttackIneptVisually(activeP,slot);
                }
                if (slot == 4 && dworld){
                    return !hasPickBlock() || super.isAttackIneptVisually(activeP,slot);
                }
                return !isEligable() || super.isAttackIneptVisually(activeP,slot);
            }
        } else {
            Entity targetEntity = MainUtil.getTargetEntity(this.getSelf(), getReach());
            if (targetEntity == null){
                return true;
            }
        }
        return super.isAttackIneptVisually(activeP,slot);
    }
    @Override
    public boolean interceptGuard(){
        return true;
    }
    @Override
    public boolean cancelSprintJump(){
        byte ap = this.getActivePower();
        if (ap == PowerIndex.SNEAK_ATTACK_CHARGE ||
                ap == PowerIndex.POWER_3_SNEAK ||  ap == PowerIndex.POWER_3_BLOCK ||
                ap == PowerIndex.POWER_1_SNEAK
        ){
            return true;
        }
        return super.cancelSprintJump();
    }
    @Override
    public boolean tryPower(int move, boolean forced) {
        if (this.getActivePower() == PowerIndex.POWER_3_BLOCK) {
            stopSoundsIfNearby(MELT_DODGE, 100, false);

        }
        return super.tryPower(move,forced);
    }

    public boolean setPowerFinalAttack() {
        animateFinalAttack();
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.SNEAK_ATTACK_CHARGE);
        this.poseStand(OffsetIndex.GUARD);
        this.clashDone = false;
        return true;
    }
    public void animateFinalAttack(){
        animateStand(StandEntity.FINAL_ATTACK_WINDUP);
    }

    public int chargedFinal = 0;
    public float getChargedPercent(){
        return (((float)this.chargedFinal/(float)getMaxSuperHitTime()));
    }

    public void standDrag(){
        /*By setting this to -10, there is a delay between the stand retracting*/

        if (this.self instanceof Player){
            if (isPacketPlayer()){
                this.setAttackTimeDuring(-20);
                impaleTicks = 15;
                tryIntToServerPacket(PacketDataIndex.INT_STAND_ATTACK,getTargetEntityId2(grabRange));
            }
        } else {
            /*Caps how far out the punch goes*/
            Entity targetEntity = getTargetEntity(this.self,grabRange);
            isekaiTarget(targetEntity);
        }

    }
    public boolean capeStarted = false;
    public void updateDrag(){
        if (this.attackTimeDuring > -1) {
            if (!isEligable()) {
                if (!this.getSelf().level().isClientSide()) {
                    xTryPower(PowerIndex.NONE,true);
                    animateStand(StandEntity.IDLE);
                }
            }
            if (this.attackTimeDuring > 24) {
                this.standDrag();
            } else {
                if (!this.getSelf().level().isClientSide()) {
                    if(this.attackTimeDuring%4==0) {
                        sendParticlesIfPossible(self.level(),ModParticles.MENACING,
                                this.getSelf().getX(), this.getSelf().getY() + 0.3, this.getSelf().getZ(),
                                1, 0.2, 0.2, 0.2, 0.05);
                    }
                }
            }
        }
    }

    public static boolean hasNoBlockCollision(
            Entity entity,
            AABB box
    ) {
        Level level = entity.level();

        // Check block collisions
        for (VoxelShape shape : level.getBlockCollisions(entity, box)) {
            if (!shape.isEmpty()) {
                return false;
            }
        }

        // Preserve vanilla world border collision
        VoxelShape border = borderCollision(level,entity, box);

        return border == null
                || !Shapes.joinIsNotEmpty(
                border,
                Shapes.create(box),
                BooleanOp.AND
        );
    }
    private static VoxelShape borderCollision(Level lvl, Entity $$0, AABB $$1) {
        WorldBorder $$2 = lvl.getWorldBorder();
        return $$2.isInsideCloseToBorder($$0, $$1) ? $$2.getCollisionShape() : null;
    }
    @Unique
    public static boolean ejectFromOGSpot(Entity self) {
        if (self == null){
            return false;
        }
        Vec3 fallback =
                ((IGravityEntity) self).rdbt$getExistPlaneStartPoint();
        if (fallback != null) {
            ResourceKey<Level> startDim = (((IGravityEntity)self).rdbt$getExistPlaneLevel());
            if (startDim == null || startDim != self.level().dimension()){
                return false;
            }

            AABB fallbackBox = self.getBoundingBox()
                    .move(fallback.subtract(self.position()));

            if (hasNoBlockCollision(self, fallbackBox)) {

                if (self instanceof ServerPlayer player && player.level() instanceof ServerLevel sl) {
                    player.teleportTo(
                            sl,
                            fallback.x,
                            fallback.y,
                            fallback.z,
                            player.getYRot(),
                            player.getXRot()
                    );
                } else {
                    self.teleportTo(
                            fallback.x,
                            fallback.y,
                            fallback.z
                    );
                }

                return true;
            }
        }
        return false;
    }

    @Unique
    public static boolean ejectFromNearestEntity(Entity self) {
        if (self == null || !MainUtil.isActuallyALivingEntityNoCap(self)){
            return false;
        }
        Level level = self.level();

        double range = 10.0D;

        AABB searchBox = self.getBoundingBox().inflate(range);

        Entity target = level.getEntities(
                        self,
                        searchBox,
                        entity ->
                                (((entity instanceof Mob
                                        || entity instanceof Player) && PowerTypes.getPlaneOfExisting2(entity) == 0
                                && !(entity instanceof StandEntity)) && entity.getY() >= self.getY()-2 &&
                                        MainUtil.canActuallyHitInvolved(self,entity))
                ).stream()
                .filter(entity -> entity != self)
                .filter(Entity::isAlive)
                .min(Comparator.comparingDouble(self::distanceToSqr))
                .orElse(null);

        if (target == null) {
            return false;
        }

        // Horizontal direction the target is facing.
        Vec3 forward = target.getLookAngle()
                .multiply(1.0D, 0.0D, 1.0D);

        if (forward.lengthSqr() < 0.001D) {
            return false;
        }

        forward = forward.normalize();

        // "Back" of the target.
        Vec3 backward = forward.scale(-1.0D);

        // Try several positions behind them.
        for (double distance = 0.8D; distance <= 2.5D; distance += 0.2D) {

            Vec3 candidatePos = new Vec3(
                    target.getX() + backward.x * distance,
                    target.getY(),
                    target.getZ() + backward.z * distance
            );

            // Keep the ejecting entity's current dimensions.
            AABB candidateBox = self.getBoundingBox()
                    .move(candidatePos.subtract(self.position()));

            // Check whether the entity can physically fit there.
            if (!hasNoBlockCollision(self, candidateBox)) {
                continue;
            }

            float yaw = target.getYRot() + 180.0F;

            if (self instanceof ServerPlayer player && player.level() instanceof ServerLevel sl) {

                player.teleportTo(sl,
                        candidatePos.x,
                        candidatePos.y,
                        candidatePos.z,
                        yaw,
                        player.getXRot()
                );

            } else {

                self.teleportTo(
                        candidatePos.x,
                        candidatePos.y,
                        candidatePos.z
                );

                self.setYRot(yaw);
                self.setYHeadRot(yaw);
                self.setYBodyRot(yaw);

                self.yRotO = yaw;
            }

            // Small push outward from the target.
            Vec3 push = backward.scale(0.15D);

            self.setDeltaMovement(
                    push.x,
                    0.08D,
                    push.z
            );
            self.hurtMarked = true;
            self.hasImpulse = true;

            // A few cloud particles.
            if (level instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(
                        ParticleTypes.CLOUD,
                        candidatePos.x,
                        candidatePos.y + self.getBbHeight() * 0.5D,
                        candidatePos.z,
                        4,
                        0.15D,
                        0.2D,
                        0.15D,
                        0.02D
                );
            }

            return true;
        }

        return false;
    }

    @Override
    public void updateUniqueMoves() {
        /*Tick through Time Stop Charge*/
        if (this.getActivePower() == PowerIndex.POWER_3_SNEAK) {
            updateChop();
        } else if (this.getActivePower() == PowerIndex.POWER_1_SNEAK){
            updateDrag();
        } if (this.getActivePower() == PowerIndex.SNEAK_ATTACK) {
            updateFinalAttack();
        } else if (this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
            updateFinalAttackCharge();
        } else if (this.getActivePower() == PowerIndex.POWER_3_BLOCK) {
            updateMeltDodge();
        }
        super.updateUniqueMoves();
    }

    public void updateMeltDodge(){
        if (!self.level().isClientSide()){
            if (attackTimeDuring >= 95 || (!isEligable() && !capeStarted)){

                xTryPower(PowerIndex.NONE,true);
            } else {
                Vec3 posTIon = (self.getEyePosition().subtract(self.getPosition(1)).scale(0.7)).add(self.getPosition(1));
                sendParticlesIfPossible(self.level(),ModParticles.MENGER,
                        posTIon.x, posTIon.y, posTIon.z,
                        3, 0.25, 0.25, 0.25, 0.00);
            }
        }
    }

    public void updateChop(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring > 13) {
                this.standChop();
            } else {
                if (!this.getSelf().level().isClientSide()) {
                    if(this.attackTimeDuring%4==0) {
                        sendParticlesIfPossible(self.level(),ModParticles.MENACING,
                                this.getSelf().getX(), this.getSelf().getY() + 0.3, this.getSelf().getZ(),
                                1, 0.2, 0.2, 0.2, 0.05);
                    }
                }
            }
        }
    }

    public void standChop(){
        /*By setting this to -10, there is a delay between the stand retracting*/

        if (this.self instanceof Player){
            if (isPacketPlayer()){
                this.setAttackTimeDuring(-20);
                impaleTicks = 15;
                tryIntToServerPacket(PacketDataIndex.INT_STAND_ATTACK,getTargetEntityId2(chopRange));
            }
        } else {
            /*Caps how far out the punch goes*/
            Entity targetEntity = getTargetEntity(this.self,chopRange);
            impaleImpact(targetEntity);
        }

    }

    public void updateFinalAttackCharge(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring >= 60) {
                if (this.getSelf() instanceof Player && this.getSelf().level().isClientSide && this.isPacketPlayer()){
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    tryPowerPacket(PowerIndex.NONE);
                }
            } else if (this.attackTimeDuring >= getMaxSuperHitTime() && !(this.getSelf() instanceof Player)){
                ((StandUser) this.getSelf()).roundabout$tryIntPower(PowerIndex.SNEAK_ATTACK, true,getMaxSuperHitTime());
            }
        }
    }
    @Override
    /**Stand related things that slow you down or speed you up*/
    public float inputSpeedModifiers(float basis){
        if (this.activePower == PowerIndex.SNEAK_ATTACK_CHARGE) {
            if (this.getSelf().isCrouching()) {
                float f = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
                float g = 1 / f;
                basis *= g;
            }
            basis *= 0.3f;
        } else if (this.getActivePower()==PowerIndex.POWER_1_SNEAK){
            if (this.getSelf().isCrouching()){
                float f = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
                float g = 1/f;
                basis *= g;
            }
        } else if (this.activePower == PowerIndex.POWER_3_BLOCK && !(this.getSelf() instanceof Creeper)){
            basis *= 0.2f;
        }
        return super.inputSpeedModifiers(basis);
    }
    @Override
    public boolean cancelJump(){
        if (this.activePower == PowerIndex.POWER_3_BLOCK)
            return true;
        return super.cancelJump();
    }
    public boolean cancelSprintParticles(){
        if (this.activePower == PowerIndex.POWER_3_BLOCK)
            return true;
        return super.cancelSprintParticles();
    }

    //hold input
    public boolean holdDownClick = false;
    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (!consumeClickInput) {
            if (impaleTicks > 0){
                return;
            }
            if (holdDownClick) {
                if (keyIsDown) {

                } else {
                    if (this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
                        C2SPacketUtil.trySingleBytePacket(PacketDataIndex.SINGLE_STAND_TRIGGER_2);
                        int atd = this.getAttackTimeDuring();
                        this.tryIntPower(PowerIndex.SNEAK_ATTACK, true, atd);
                        tryIntPowerPacket(PowerIndex.SNEAK_ATTACK, atd);
                    }
                    holdDownClick = false;
                }
            } else {
                if (isInSelectionMode){
                    // Highlight clones by left clicking them
                    if (keyIsDown) {
                        consumeClickInput = true;
                        if (isInBlockMode){
                            if (altBlockPhase == 2){
                                return;
                            }
                            if (altBlockPhase == 0){
                                if (altStartBlockPos == null) {
                                    altStartBlockPos = getAnyPickBlock();
                                }
                                altBlockPhase = 1;
                                this.self.playSound(ModSounds.D4C_MENU_BLOCK_START_EVENT, 200F, 1.0F);
                            } else if (altBlockPhase == 1){
                                if (altEndBlockPos == null) {
                                    altEndBlockPos = getAnyPickBlock();
                                }
                                altBlockPhase = 2;
                                this.self.playSound(ModSounds.D4C_MENU_BLOCK_END_EVENT, 200F, 1.0F);
                            }
                        } else {
                            if (cloneInStore != null){
                                if (selectedClones.contains(cloneInStore)){
                                    this.self.playSound(ModSounds.D4C_MENU_CLONE_DESELECT_EVENT, 200F, 1.0F);
                                    selectedClones.remove(cloneInStore);
                                } else {
                                    this.self.playSound(ModSounds.D4C_MENU_CLONE_SELECT_EVENT, 200F, 1.0F);
                                    selectedClones.add(cloneInStore);
                                }
                            }
                        }
                    }
                    return;
                }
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
    }
    @Override
    public void handleStandAttack(Player player, Entity target){
        if (this.getActivePower() == PowerIndex.POWER_3_SNEAK){
            chopImpact(target);
        } else if (this.getActivePower() == PowerIndex.SNEAK_ATTACK){
            finalAttackImpact(target);
        } else if (this.getActivePower() == PowerIndex.POWER_1_SNEAK){
            isekaiTarget(target);
        }
    }
    public int dragTarget = 0;
    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime){
        if (move == PowerIndex.SNEAK_ATTACK) {
            this.chargedFinal = chargeTime;
        }
        if (move == PowerIndex.SNEAK_ATTACK) {
            this.dragTarget = chargeTime;
        }
        if (move == PowerIndex.POWER_2_BLOCK || move == PowerIndex.POWER_4_BLOCK) {
            Entity cloneInSight = self.level().getEntity(chargeTime);
            if (cloneInSight instanceof D4CCloneEntity d4c){
                cloneInReach = d4c;
            } else {
                cloneInReach = null;
            }
        }
        return super.tryIntPower(move, forced, chargeTime);
    }

    public int ticksSinceSwitch = 0;

    public void switchMinionMode() {
        if (!self.isAlive() || (cloneInReach != null && !cloneInReach.isAlive()))
            return;
        if (cloneInReach != null && cloneInReach.isAlive()) {
            if (self.level() instanceof ServerLevel sl) {
                 if (cloneInReach.storedTask != FOLLOW){
                     cloneInReach.storedTask = FOLLOW;
                 } else {
                     cloneInReach.storedTask = WANDER;
                 }
                self.setLastHurtMob(null);
                self.setLastHurtByMob(null);
                self.setLastHurtByPlayer(null);
                ((StandUser)cloneInReach).roundabout$deeplyRemoveAttackTarget();
            }
        }
    }
    public void replaceBodySwap(){
        if (!self.isAlive() || (cloneInReach != null && !cloneInReach.isAlive()))
            return;
        if (!onCooldown(PowerIndex.SKILL_2_SNEAK) && cloneInReach != null && cloneInReach.isAlive()) {
            if (self.level() instanceof ServerLevel sl) {
                MobEffectInstance mei = self.getEffect(ModEffects.SWAPPED);
                Vector3f color = new Vector3f(0.97F, 1F, 0.3F);

                sl.sendParticles(new DustParticleOptions(
                                color,
                                1.0F
                        ), cloneInReach.getX(),
                        cloneInReach.getY() + cloneInReach.getEyeHeight(), cloneInReach.getZ(),
                        20, 0.3, 0.3, 0.3, 0.3);
                sl.sendParticles(new DustParticleOptions(
                                color,
                                1.0F
                        ), self.getX(),
                        self.getY() + self.getEyeHeight(), self.getZ(),
                        20, 0.3, 0.3, 0.3, 0.3);
                if (self instanceof Player pl){
                    pl.getFoodData().setFoodLevel(20);
                    pl.getFoodData().setSaturation(5.4F);
                    int heat = getStandUserSelf().roundabout$getHeat();
                    ((StandUser) pl).roundabout$setHeat(((StandUser)cloneInReach).roundabout$getHeat());
                    ((StandUser)cloneInReach).roundabout$setHeat(heat);
                }
                int effectLevel = 0;
                if (mei != null){
                    effectLevel = mei.getAmplifier()+1;
                }
                int length = 100;
                self.addEffect(new MobEffectInstance(ModEffects.IMPRINTING, length, 0), self);
                self.addEffect(new MobEffectInstance(ModEffects.SWAPPED, 1800, effectLevel), self);



                List<MobEffectInstance> selfEffects = self.getActiveEffects().stream()
                        .filter(effect -> effect.getEffect() != ModEffects.IMPRINTING)
                        .filter(effect -> effect.getEffect() != ModEffects.SWAPPED)
                        .filter(effect -> effect.getEffect() != ModEffects.INFINITE_SPIN)
                        .map(MobEffectInstance::new)
                        .toList();

                List<MobEffectInstance> cloneEffects = cloneInReach.getActiveEffects().stream()
                        .filter(effect -> effect.getEffect() != ModEffects.IMPRINTING)
                        .filter(effect -> effect.getEffect() != ModEffects.SWAPPED)
                        .filter(effect -> effect.getEffect() != ModEffects.INFINITE_SPIN)
                        .map(MobEffectInstance::new)
                        .toList();

                for (MobEffectInstance effect : selfEffects) {
                    self.removeEffect(effect.getEffect());
                }

                for (MobEffectInstance effect : cloneEffects) {
                    cloneInReach.removeEffect(effect.getEffect());
                }

                for (MobEffectInstance effect : cloneEffects) {
                    self.addEffect(effect);
                }

                for (MobEffectInstance effect : selfEffects) {
                    cloneInReach.addEffect(effect);
                }


                float ogHealth = self.getHealth();
                float swapHealth = cloneInReach.getHealth();
                cloneInReach.setHealth(ogHealth);
                self.setHealth(swapHealth);
                self.stopUsingItem();

                if (self instanceof Player pl){
                    byte ogWidth = ((IPlayerEntity)pl).roundabout$getWidthFactor();
                    byte swapWidth = cloneInReach.roundabout$getWidthFactor();
                    ((IPlayerEntity)pl).roundabout$setWidthFactor(swapWidth);
                    cloneInReach.roundabout$setWidthFactor(ogWidth);
                }
                cloneInReach.stopUsingItem();

                Entity mount1 =cloneInReach.getVehicle();
                Entity mount2 =self.getVehicle();


                Position lastpos = self.getPosition(1f);
                float yrot = self.getYRot();
                float xrot = self.getXRot();

                packetNearby(new Vector3f((float) cloneInReach.getX(),
                                (float) cloneInReach.getY(),
                                (float) cloneInReach.getZ()),
                        self.getId());
                self.teleportTo((sl), cloneInReach.getX(),
                        cloneInReach.getY(),
                        cloneInReach.getZ(),
                        EnumSet.noneOf(RelativeMovement.class),
                        cloneInReach.getYRot(), cloneInReach.getXRot());
                self.setYRot(cloneInReach.getYRot());
                self.setYHeadRot(cloneInReach.getYHeadRot());

                packetNearby(new Vector3f((float) lastpos.x(),
                                (float) lastpos.y(),
                                (float) lastpos.z()),
                        cloneInReach.getId());
                cloneInReach.teleportTo((sl), lastpos.x(),
                        lastpos.y(),
                        lastpos.z(),
                        EnumSet.noneOf(RelativeMovement.class),
                        yrot, xrot);

                if (mount1 != null){
                    cloneInReach.stopRiding();
                    ((IEntityAndData)self).roundabout$refreshBoardingCooldown();
                    self.startRiding(mount1);
                }
                if (mount2 != null){
                    self.stopRiding();
                    ((IEntityAndData)cloneInReach).roundabout$refreshBoardingCooldown();
                    cloneInReach.startRiding(mount2);
                }

                        this.animateStand(D4CEntity.BODY_LEAP);
                setActivePower(PowerIndex.POWER_2_SNEAK);
                addEXP(3);
                setAttackTimeDuring(-length);
                setCooldown(PowerIndex.SKILL_2_SNEAK,length);
                this.poseStand(OffsetIndex.BEHIND);
                playStandUserOnlySoundsIfNearby(FUSE, 27, false, false);

                lastSwapedClone = cloneInReach;
                swapedTicks = 1;
//                if (Math.random() < 0.5F){
//                    playSoundsIfNearby(DOJONE, 27, false, true);
//                } else {
//                    playSoundsIfNearby(DOJTWO, 27, false, true);
//                }

            }
        }
    }

    public final void packetNearby(Vector3f blip, int entId) {
        if (!this.self.level().isClientSide) {
            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            Vec3 userLocation = new Vec3(this.self.getX(),  this.self.getY(), this.self.getZ());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }

                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (blockPos.closerToCenterThan(userLocation, 100)) {
                    S2CPacketUtil.sendBlipPacket(serverPlayerEntity, (byte) 2, entId,blip);
                }
            }
        }
    }

    public void replaceBody(){
        if (!self.isAlive())
            return;
        if (canSummonClones()) {
            if (!onCooldown(PowerIndex.SKILL_2_SNEAK)) {
                if (self.level() instanceof ServerLevel sl) {
                    MobEffectInstance mei = self.getEffect(ModEffects.SWAPPED);
                    Vector3f color = new Vector3f(0.97F, 1F, 0.3F);
                    sl.sendParticles(new DustParticleOptions(
                                    color,
                                    1.0F
                            ), self.getX(),
                            self.getY() + self.getEyeHeight(), self.getZ(),
                            20, 0.3, 0.3, 0.3, 0.3);


                    List<MobEffectInstance> selfEffects = self.getActiveEffects().stream()
                            .filter(effect -> effect.getEffect() != ModEffects.IMPRINTING)
                            .filter(effect -> effect.getEffect() != ModEffects.SWAPPED)
                            .filter(effect -> effect.getEffect() != ModEffects.INFINITE_SPIN)
                            .map(MobEffectInstance::new)
                            .toList();

                    for (MobEffectInstance effect : selfEffects) {
                        self.removeEffect(effect.getEffect());
                    }

                    if (self instanceof Player pl) {
                        pl.getFoodData().setFoodLevel(20);
                        pl.getFoodData().setSaturation(5.4F);
                        ((StandUser) pl).roundabout$setHeat(0);
                    }
                    int effectLevel = 0;
                    if (mei != null) {
                        effectLevel = mei.getAmplifier() + 1;
                    }
                    int length = 100;
                    self.addEffect(new MobEffectInstance(ModEffects.IMPRINTING, length, 0), self);
                    self.addEffect(new MobEffectInstance(ModEffects.SWAPPED, 1800, effectLevel), self);
                    self.setHealth(self.getMaxHealth());
                    self.stopUsingItem();
                    this.animateStand(D4CEntity.BODY_LEAP);
                    setActivePower(PowerIndex.POWER_2_SNEAK);
                    addEXP(3);
                    getStandUserSelf().roundabout$setStandAnimation(SWITCH_INTO_BODY);
                    setAttackTimeDuring(-length);
                    setCooldown(PowerIndex.SKILL_2_SNEAK, length);
                    this.poseStand(OffsetIndex.BEHIND);
                    playStandUserOnlySoundsIfNearby(FUSE, 27, false, false);
//                if (Math.random() < 0.5F){
//                    playSoundsIfNearby(DOJONE, 27, false, true);
//                } else {
//                    playSoundsIfNearby(DOJTWO, 27, false, true);
//                }
                    enactEligability();
                    if (!getCreative()) {
                        setCommandPointsAndUpdate(commandPoints - getSummonCost());
                    }
                    resetCombatState(160);
                    swapedTicks = 1;
                    lastSwapedClone = null;
                }
            }
        }
    }
    public void grabMobIntoWorld(){
        if (!onCooldown(PowerIndex.SKILL_EXTRA_2)) {
            StandEntity stand = getStandEntity(this.self);
            if (Objects.nonNull(stand)) {
                Entity targetEntity = getTargetEntity(this.self, -1);
                if (targetEntity != null && !PowerTypes.isNativeToOurWorld(targetEntity)) {
                    PowerTypes.setPlaneOfExisting(targetEntity, (byte) 0);
                    this.setAttackTimeDuring(-5);
                    addEXP(7);
                    setCooldown(PowerIndex.SKILL_EXTRA_2,10);
                    this.setActivePower(PowerIndex.POWER_2_BONUS);
                    playStandUserOnlySoundsIfNearby(FUSE, 27, false, false);
                    this.animateStand(D4CEntity.DRAG_2);
                    this.poseStand(OffsetIndex.GUARD);
                    if (self.level() instanceof ServerLevel sl) {
                        Vector3f color = new Vector3f(0.97F, 1F, 0.3F);
                        sl.sendParticles(new DustParticleOptions(
                                        color,
                                        1.0F
                                ), targetEntity.getX(),
                                targetEntity.getY() + targetEntity.getEyeHeight(), targetEntity.getZ(),
                                20, 0.3, 0.3, 0.3, 0.3);
                    }
                }
            }
        }
    }

    public int selectedDimension = 1;
    public void dimensionPortal(){
        if (self.level() instanceof ServerLevel sl){
            DimensionUtil.generateD4CWorld(self,selectedDimension);
        }
    }
    @Override
    public SoundEvent getPunchLandSound(){
        return ModSounds.D4C_PUNCH_EVENT;
    }
    @Override
    public SoundEvent getPunchLandLastSound(){
        return ModSounds.D4C_PUNCH_2_EVENT;
    }
    @Override
    public float getPunchLandPitch(){
        return 1.0F - 0.05F * activePowerPhase;
    }
    @Override
    public float getPunchLandLastPitch(){
        return 1F;
    }
    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == PowerIndex.VAULT){
            return this.vault();
        } else if (move == PowerIndex.SNEAK_ATTACK_CHARGE) {
            return this.setPowerFinalAttack();
        } else if (move == PowerIndex.SNEAK_ATTACK) {
            return this.setPowerSuperHit();
        } else if (move == PowerIndex.POWER_2_BLOCK) {
            this.replaceBodySwap();
            return false;
        } else if (move == PowerIndex.POWER_4_BLOCK) {
            this.switchMinionMode();
            return false;
        } else if (move == PowerIndex.POWER_4) {
            this.dimensionPortal();
            return false;
        } else if (move == PowerIndex.POWER_2_BONUS) {
            this.grabMobIntoWorld();
            return false;
        } else if (move == PowerIndex.POWER_2_SNEAK) {
            this.replaceBody();
            return false;
        } else if (move== PowerIndex.SPECIAL_FINISH){
            flipSelectionModeServer();
            return false;
        } else if (move == PowerIndex.POWER_3_SNEAK){
            return this.chopAttack();
        } else if (move == PowerIndex.POWER_3_BLOCK) {
            this.meltDodge();
            return false;
        } else if (move == PowerIndex.POWER_4_EXTRA){
            altBlockGrab();
            return false;
        } else if (move == PowerIndex.POWER_4_BONUS){
            spawnAltBlock();
            return false;
        } else if (move == PowerIndex.POWER_4_SNEAK_EXTRA){
            removeAltBlock();
            return false;
        } else if (move == PowerIndex.POWER_2) {
            spawnCloneServer();
            return false;
        } else if (move == PowerIndex.POWER_1_SNEAK){
            standDragServer();
            return false;
        }else if (move == PowerIndex.POWER_1){
            worldMergingServer();
            return false;
        } else if (move == PowerIndex.POWER_1_BONUS){

            exitWorldServer();
            return false;
        }
        return super.setPowerOther(move,lastMove);
    }
    @Override
    public boolean cancelItemUse() {
        return (this.activePower == PowerIndex.POWER_3_BLOCK) || super.cancelItemUse();
    }
    @Override
    public boolean buttonInputGuard(boolean keyIsDown, Options options) {
        if (this.activePower == PowerIndex.POWER_3_BLOCK) {
            return true;
        }

        if (isInSelectionMode){

            return true;
        }
        return super.buttonInputGuard(keyIsDown,options);
    }
    @Override
    public boolean clickRelease(){
        if (this.getActivePower() == PowerIndex.POWER_3_BLOCK){
            return true;
        }
        return super.clickRelease();
    }
    public void meltDodge(){
        if (isEligable() && !onCooldown(PowerIndex.SKILL_EXTRA)) {
            getStandUserSelf().roundabout$setStandAnimation(MELT_DODGE_ANIM);
            this.setAttackTimeDuring(0);
            setCooldown(PowerIndex.SKILL_EXTRA,140);
            this.setActivePower(PowerIndex.POWER_3_BLOCK);
            playStandUserOnlySoundsIfNearby(MELT_DODGE, 50, false, false);
            capeStarted = false;
            enactEligability();
        }
    }
    public void standDragServer(){
        if (!onCooldown(PowerIndex.POWER_1_SNEAK)){
            StandEntity stand = getStandEntity(this.self);
            if (Objects.nonNull(stand)){
                if (isEligable()) {
                    this.setAttackTimeDuring(0);
                    this.setActivePower(PowerIndex.POWER_1_SNEAK);
                    this.animateStand(D4CEntity.DRAG);
                    this.poseStand(OffsetIndex.GUARD);
                }
            }
        }
    }
    @Override
    public void tickStandRejection(MobEffectInstance effect) {
        if (!this.getSelf().level().isClientSide()) {
            if (effect.getDuration() == 50) {
                int worldId = ((int) (Math.random() * 2)) + 6;
                PowerTypes.setPlaneOfExisting(self, (byte) worldId);
                if (self instanceof Player pl) {
                    populateWorld((byte) worldId, false);
                }
            }
        }
    }
    public void exitWorldServer(){
        if (isEligableForExit()){
//            List<LivingEntity> lev = self.level().getNearbyEntities(LivingEntity.class, HURT_BY_TARGETING, self, self.getBoundingBox().inflate(50));
//            if (!lev.isEmpty()) {
//                for (LivingEntity target : lev) {
//                    if (lev instanceof Player || lev instanceof KingCrimsonCloneEntity) {
//                        if (PowerTypes.getPlaneOfExisting(target) == PowerTypes.getPlaneOfExisting(self)) {
//                            PowerTypes.setPlaneOfExisting(target, (byte) 0);
//                        }
//
//                    }
//                }
//            }
            PowerTypes.setPlaneOfExisting(self,(byte)0);
        }
    }


    public boolean chopAttack(){
        StandEntity stand = getStandEntity(this.self);
        if (Objects.nonNull(stand)){

            this.setAttackTimeDuring(0);
            this.setActivePower(PowerIndex.POWER_3_SNEAK);
            playSoundsIfNearby(IMPALE_NOISE, 27, false);
            this.animateStand(D4CEntity.IMPALE_2);
            this.poseStand(OffsetIndex.GUARD);

            return true;
        }
        return false;
    }
    public SoundEvent getChopSound(){
        return ModSounds.KING_CRIMSON_PUNCH_4_EVENT;

    }
    public boolean setPowerSuperHit() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.SNEAK_ATTACK);
        this.poseStand(OffsetIndex.ATTACK);
        chargedFinal = Math.min(this.chargedFinal,getMaxSuperHitTime());
        animateFinalAttackHit();
        //playBarrageCrySound();
        return true;
    }
    public void updateFinalAttack(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring == 5) {
                this.standFinalAttack();
            }
        }
    }

    @Override
    public float multiplyPowerByStandConfigPlayers(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                d4cSettings.d4cAttackMultOnPlayers *0.01));
    }

    @Override
    public float multiplyPowerByStandConfigMobs(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                d4cSettings.d4cAttackMultOnMobs *0.01));
    }
    public float getChopStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1F ));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(6F ));
        }
    }
    public float getMergeHitStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(4F ));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(12.0F ));
        }
    }
    public float getMergeBlastStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(5F ));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(20.3F ));
        }
    }

    @Override
    public boolean canInterruptPower(DamageSource sauce, Entity interrupter) {
        if (this.getActivePower() == PowerIndex.POWER_1_SNEAK){
            int cdr = 40;
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_1_SNEAK, cdr);
            }
            this.setCooldown(PowerIndex.SKILL_1_SNEAK, cdr);
            return true;
        } else if (this.getActivePower() == PowerIndex.POWER_3_SNEAK){
            int cdr = 35;
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_3, cdr);
            }
            this.setCooldown(PowerIndex.SKILL_3, cdr);
            return true;
        }
        return super.canInterruptPower(sauce,interrupter);
    }
    public float getChopKnockback(){
        return 1F;
    }

    public void chopImpact(Entity entity){
        if (activePower == PowerIndex.POWER_3_SNEAK){
            this.animateStand(D4CEntity.CHOP);
            this.setAttackTimeDuring(-20);
            if (entity != null && entity.distanceTo(self) > chopRange+0.75F) {
                entity = null;
            }
            if (entity != null) {
                hitParticlesCenter(entity);

                float pow;
                float knockbackStrength;
                pow = getChopStrength(entity);
                knockbackStrength = getChopKnockback();
                if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                    if (entity instanceof LivingEntity LE) {
                        addEXP(4, LE);
                        if (MainUtil.getMobBleed(entity)) {
                            MainUtil.bleedCut(LE, self);
                            MainUtil.makeBleed(entity, 0, 300, this.getSelf());
                        }
                    }
                    takeDeterminedKnockback(this.self, entity, knockbackStrength);
                }
            }

            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_3, 40);
            }
            this.setCooldown(PowerIndex.SKILL_3, 40);
            SoundEvent SE;
            float pitch = 1F;
            if (entity != null) {
                playImpaleConnectSoundExtra();
                if (airTriggered){
                    SE = ModSounds.PUNCH_4_SOUND_EVENT;
                } else {
                    SE = getChopSound();
                }
                pitch = 1.2F;
            } else {
                SE = getImpaleMissSound();
            }

            if (!this.self.level().isClientSide()) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, 0.95F, pitch);
            }
        }
    }

    public void standFinalAttack(){

        this.setAttackTimeMax(ClientNetworking.getAppropriateConfig().generalStandSettings.finalPunchAndKickMinimumCooldown + chargedFinal);
        this.setAttackTime(0);
        this.setActivePowerPhase(this.getActivePowerPhaseMax());

        if (this.self instanceof Player){
            if (isPacketPlayer()){
                this.attackTimeDuring = -10;
                tryIntToServerPacket(PacketDataIndex.INT_STAND_ATTACK,getTargetEntityId());
            }
        } else {
            /*Caps how far out the punch goes*/
            Entity targetEntity = getTargetEntity(this.self,-1);
            finalAttackImpact(targetEntity);
        }
    }

    public boolean hasPickBlock(){
        if (self.level().isClientSide()){
            BlockHitResult result = getSolidBlockHit(self,5);
            if (result != null){
                return true;
            }
        }
        return false;
    }
    public BlockPos getPickBlock(){
        if (self.level().isClientSide()){
            BlockHitResult result = getSolidBlockHit(self,5);
            if (result != null){
                return result.getBlockPos();
            }
        }
        return BlockPos.ZERO;
    }

    public static BlockHitResult getSolidBlockHit(LivingEntity player, double distance) {
        Vec3 start = player.getEyePosition(1.0F);
        Vec3 look = player.getViewVector(1.0F);
        Vec3 end = start.add(look.scale(distance));

        BlockHitResult hit = player.level().clip(new ClipContext(
                start,
                end,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                player
        ));

        if (hit.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = hit.getBlockPos();
            BlockState state = player.level().getBlockState(pos);

            if (!state.isAir() && !state.getCollisionShape(player.level(), pos).isEmpty()) {
                return hit;
            }
        }

        return null;
    }

    public BlockPos getAnyPickBlock(){
        if (!isHoldingSneak()){
            return getAnyPickBlockOut();
        }
        if (self.level().isClientSide()){
            BlockHitResult result = getAnyBlockHit(self,5);
            if (result != null){
                return result.getBlockPos();
            }
        }
        return BlockPos.ZERO;
    }
    public BlockPos getAnyPickBlockOut(){
        if (self.level().isClientSide()){
            BlockHitResult result = getAnyBlockHit(self,5);
            if (result != null){
                return result.getBlockPos().relative(result.getDirection());
            }
        }
        return BlockPos.ZERO;
    }
    public static BlockHitResult getAnyBlockHit(LivingEntity player, double distance) {
        Vec3 start = player.getEyePosition(1.0F);
        Vec3 look = player.getViewVector(1.0F);
        Vec3 end = start.add(look.scale(distance));

        BlockHitResult hit = player.level().clip(new ClipContext(
                start,
                end,
                ClipContext.Block.OUTLINE,
                ClipContext.Fluid.NONE,
                player
        ));


        return hit;
    }

    public float getFinalAttackKnockback(){
        float charge = getChargedPercent();
        if (charge >= 1){
            return (((float)this.chargedFinal /(float)getMaxSuperHitTime())*3.0F);
        } else if (charge >= 0.5F){
            return (((float)this.chargedFinal /(float)getMaxSuperHitTime())*2.8F);
        }
        return 0.1F;
    }
    public float getFinalPunchStrength(Entity entity){
        float punchD = this.getPunchStrength(entity)*2+this.getHeavyPunchStrength(entity);
        if (this.getReducedDamage(entity)){
            float ret = (getChargedPercent()*punchD);
            if (this.chargedFinal >= getMaxSuperHitTime()){
                ret +=0.5F;
            }
            return ret;
        } else {
            float ret = (getChargedPercent()*punchD)+1;
            if (this.chargedFinal >= getMaxSuperHitTime()){
                ret +=1;
            }
            return ret;
        }
    }

    public void finalAttackImpact(Entity entity){
        this.setAttackTimeDuring(-20);

        if (entity != null && entity.distanceTo(self) > 5.5F) {
            entity = null;
        }
        if (entity != null) {
            float charged = getChargedPercent();
            hitParticlesCenter(entity);
            float pow;
            float knockbackStrength;
            pow = getFinalPunchStrength(entity);
            knockbackStrength = getFinalAttackKnockback();
            if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                if (entity instanceof LivingEntity LE) {
                    if (charged >= 1) {
                        addEXP(5, LE);
                    } else if (charged > 0.5F){
                        addEXP(3, LE);
                    }
                }
                takeDeterminedKnockbackWithY(this.self, entity, knockbackStrength);
            } else {
                if (chargedFinal >= getMaxSuperHitTime()) {
                    if (charged >= 1) {
                        knockShield2(entity, 70);
                    } else if (charged > 0.5F){
                        knockShield2(entity, 50);
                    }
                }
            }
        } else {
            // This is less accurate raycasting as it is server sided but it is important for particle effects
            float distMax = this.getDistanceOut(this.self, this.getReach(), false);
            float halfReach = (float) (distMax * 0.5);
            Vec3 pointVec = DamageHandler.getRayPoint(self, halfReach);
            if (!this.self.level().isClientSide) {
                sendParticlesIfPossible(self.level(),ModParticles.PUNCH_MISS, pointVec.x, pointVec.y, pointVec.z,
                        1, 0.0, 0.0, 0.0, 1);
            }
        }

        SoundEvent SE;
        float pitch = 1F;
        if (entity != null) {
            SE = getFinalAttackSound();
            pitch = getFinalAttackPitch();
        } else {
            SE = ModSounds.PUNCH_2_SOUND_EVENT;
        }

        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, 0.95F, pitch);
        }
    }
    public SoundEvent getFinalAttackSound(){
        float charged = getChargedPercent();
        if (charged >= 0.5F){
            return ModSounds.KING_CRIMSON_PUNCH_5_EVENT;
        }
        return ModSounds.KING_CRIMSON_PUNCH_3_EVENT;
    }
    public float getFinalAttackPitch(){
        float charged = getChargedPercent();
        if (charged >= 1F){
            return 1;
        } else if (charged >= 0.5F){
            return 1;
        }
        return 1.2F;
    }

    public void animateFinalAttackHit(){
        float charged = getChargedPercent();
        if (charged >= 1F){
            animateStand(KingCrimsonEntity.FINAL_2);
            return;
        } else if (charged >= 0.5F){
            animateStand(KingCrimsonEntity.FINAL_1);
            return;
        }
        animateStand((byte) 86);
    }
    public static final float chopRange = 4F;
    public static final float grabRange = 3.5F;

    @Override
    public void renderAttackHud(GuiGraphics context, Player playerEntity,
                                int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                float flashAlpha, float otherFlashAlpha) {
        if (isInSelectionMode){
            return;
        }
        boolean standOn = PowerTypes.hasStandActive(playerEntity);
        int j = scaledHeight / 2 - 7 - 4;
        int k = scaledWidth / 2 - 8;
        byte active = this.getActivePower();
        if (standOn && active == PowerIndex.POWER_3_SNEAK) {
            Entity TE = this.getTargetEntity(playerEntity, chopRange);
            if (TE != null) {
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);
            }
        } else if (standOn && active == PowerIndex.POWER_1_SNEAK){
            Entity TE = this.getTargetEntity(playerEntity, grabRange);
            if (TE != null && !MainUtil.isBossMob(TE)) {
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);
            }
        } else if (standOn && active == PowerIndex.SNEAK_ATTACK_CHARGE){
            float zamn = ((float) attackTimeDuring / getMaxSuperHitTime());
            int ClashTime = Math.min(15,Math.round(zamn * 15));
            context.blit(StandIcons.JOJO_ICONS, k, j, 213, 68, 15, 6);
            if (zamn >= 1){
                context.blit(StandIcons.JOJO_ICONS, k, j, 213, 89, ClashTime, 6);
            } else if (crossedThreshold2(zamn)){
                context.blit(StandIcons.JOJO_ICONS, k, j, 213, 75, ClashTime, 6);
            } else {
                context.blit(StandIcons.JOJO_ICONS, k, j, 213, 82, ClashTime, 6);
            }
        } else {
            super.renderAttackHud(context,playerEntity,
                    scaledWidth,scaledHeight,ticks,vehicleHeartCount, flashAlpha, otherFlashAlpha);
        }
    }
    public boolean crossedThreshold2(float zamn){
        return zamn >= 0.5F;
    }

    public int getMaxSuperHitTime(){
        return 30+(getMeltLevel()*2);
    }
    @Override public Component getSkinName(byte skinId) {
        return Component.translatable("skins.roundabout.d4c."+getSkinString(skinId));
    }
    public static Component getSkinNameStatic(byte skinId) {
        return Component.translatable("skins.roundabout.d4c."+getSkinString(skinId));
    }
    public static String getSkinString(byte skinId) {

        return switch (skinId)
        {
            case D4CEntity.BASE -> "base";
            case D4CEntity.SPINE -> "spine";
            case D4CEntity.VELLER -> "veller";
            case D4CEntity.DEPARTURE -> "departure";
            case D4CEntity.PROMO -> "promo";
            case D4CEntity.FOUNTAIN_BOY -> "fountain_boy";
            case D4CEntity.CONCEPT_ART -> "concept_art";
            case D4CEntity.EOH_PINK -> "eoh_pink";
            case D4CEntity.EOH_PURPLE -> "eoh_purple";
            case D4CEntity.EOH_YELLOW -> "eoh_yellow";
            case D4CEntity.GOLDEN -> "golden";
            case D4CEntity.GOLDEN_V2 -> "golden_v2";
            case D4CEntity.CURSED_CARD -> "cursed_card";
            case D4CEntity.ULTRA_BRAND -> "ultra_brand";
            case D4CEntity.KEYHOLDER -> "keyholder";
            case D4CEntity.BLACK_WHITE -> "black_white";
            case D4CEntity.REVERSE -> "reverse";
            case D4CEntity.CHOCOLATE -> "chocolate";
            case D4CEntity.INVERSE -> "inverse";
            case D4CEntity.MELON -> "melon";
            case D4CEntity.PORTAL -> "portal";
            case D4CEntity.DRIPSTONE -> "dripstone";
            case D4CEntity.FREEZING -> "freezing";
            case D4CEntity.OLD -> "old";
            case D4CEntity.OLDER -> "older";
            case D4CEntity.ULTIMATE -> "ultimate";
            case D4CEntity.DG13 -> "dg13";
            default -> "base";
        };
    }
    @Override
    public List<Byte> getSkinList(){
        List<Byte> $$1 = Lists.newArrayList();
        $$1.add(D4CEntity.BASE);
        if (this.getSelf() instanceof Player PE){
            byte Level = ((IPlayerEntity)PE).roundabout$getStandLevel();
            ItemStack goldDisc = ((StandUser)PE).roundabout$getStandDisc();
            boolean bypass = PE.isCreative() || (!goldDisc.isEmpty() && goldDisc.getItem() instanceof MaxStandDiscItem);
            if (Level > 1 || bypass){
                $$1.add(D4CEntity.SPINE);
                $$1.add(D4CEntity.VELLER);
                $$1.add(D4CEntity.MELON);
                $$1.add(D4CEntity.PORTAL);
            } if (Level > 2 || bypass){
                $$1.add(D4CEntity.BLACK_WHITE);
                $$1.add(D4CEntity.REVERSE);
                $$1.add(D4CEntity.CHOCOLATE);
                $$1.add(D4CEntity.DRIPSTONE);
            } if (Level > 3 || bypass){
                $$1.add(D4CEntity.FREEZING);
                $$1.add(D4CEntity.DEPARTURE);
                $$1.add(D4CEntity.PROMO);
                $$1.add(D4CEntity.KEYHOLDER);
            } if (Level > 4 || bypass){
                $$1.add(D4CEntity.EOH_PINK);
                $$1.add(D4CEntity.EOH_PURPLE);
                $$1.add(D4CEntity.EOH_YELLOW);
                $$1.add(D4CEntity.CONCEPT_ART);
            } if (Level > 5 || bypass){
                $$1.add(D4CEntity.FOUNTAIN_BOY);
                $$1.add(D4CEntity.CURSED_CARD);
                $$1.add(D4CEntity.ULTRA_BRAND);
                $$1.add(D4CEntity.INVERSE);
            } if (Level > 6 || bypass){
                $$1.add(D4CEntity.GOLDEN);
                $$1.add(D4CEntity.GOLDEN_V2);
                $$1.add(D4CEntity.OLD);
                $$1.add(D4CEntity.OLDER);
                $$1.add(D4CEntity.DG13);
            } if (((IPlayerEntity)PE).roundabout$getUnlockedBonusSkin() || bypass){
                $$1.add(D4CEntity.ULTIMATE);
            }
        }
        return $$1;
    }

    @Override
    public int getExtraPunchTime(){
        return 2;
    }
    @Override
    public float getPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.31F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(4.5f));
        }
    }
    @Override
    public float getHeavyPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.72F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(5.5F));
        }
    }

    @Override
    public float getBarrageDamagePlayer(){
        return 8;
    }

    @Override
    public float getBarrageDamageMob(){
        return 18;
    }

    public int commandPoints = 100;
    public static int maxCommandPoints = 100;
    public int getCommandPoints(){
        if (canExecuteMoveWithLevel(getCloneSpawnLevel())){
            return commandPoints;
        }
        return 0;
    }
    public int getMaxCommandPoints(){
        if (canExecuteMoveWithLevel(getCloneSpawnLevel())){
            return ClientNetworking.getAppropriateConfig().d4cSettings.maxCommandPoints;
        }
        return 0;
    }
    public boolean canHoldBanner = true;
    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        $$0.putBoolean("canHoldBanner",canHoldBanner);
        if (altBlockPos != null){
            $$0.putInt("altBlockX",altBlockPos.getX());
            $$0.putInt("altBlockY",altBlockPos.getY());
            $$0.putInt("altBlockZ",altBlockPos.getZ());
        } else {
            $$0.remove("altBlockX");
            $$0.remove("altBlockY");
            $$0.remove("altBlockZ");
        }
        $$0.putInt("selectedDimension",selectedDimension);
        $$0.putInt("commandPoints",commandPoints);
        $$0.putBoolean("isInSelectionMode",isInSelectionMode);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);

        canHoldBanner = $$0.getBoolean("canHoldBanner");
        if ($$0.contains("altBlockX") && $$0.contains("altBlockY") && $$0.contains("altBlockZ")) {
            altBlockPos = new BlockPos(
                    $$0.getInt("altBlockX"),
                    $$0.getInt("altBlockY"),
                    $$0.getInt("altBlockZ")
            );
        } else {
            altBlockPos = null;
        }

        if ($$0.contains("commandPoints")) {
            commandPoints = $$0.getInt("commandPoints");
        }
        if ($$0.contains("selectedDimension")) {
            selectedDimension = setPresentSelectedDimension($$0.getInt("selectedDimension"));
        }

        isInSelectionMode = $$0.getBoolean("isInSelectionMode");

    }
    public int getMaxDimensions(){
        return 3;
    }
    public int setPresentSelectedDimension(int selected){
        return Math.max(Math.min(selected,getMaxDimensions()),1);
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas){
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        int startPos = -8;
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+80,0, "ability.roundabout.punch",
                "instruction.roundabout.press_attack", StandIcons.D4C_PUNCH,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos, topPos+99,0, "ability.roundabout.guard",
                "instruction.roundabout.hold_block", StandIcons.D4C_GUARD,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+118,0, "ability.roundabout.cross_punch",
                "instruction.roundabout.hold_attack_crouch", StandIcons.D4C_CROSS_PUNCH,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+80,0, "ability.roundabout.barrage",
                "instruction.roundabout.barrage", StandIcons.D4C_BARRAGE,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+99, 0, "ability.roundabout.between_spaces",
                "instruction.roundabout.passive", StandIcons.D4C_BETWEEN_SPACES,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+118, 0, "ability.roundabout.world_merging",
                "instruction.roundabout.press_skill_between", StandIcons.D4C_PARALLEL_RUNNING,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+80,0, "ability.roundabout.entity_merge",
                "instruction.roundabout.press_skill", StandIcons.D4C_PARALLEL_GRAB_2,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+99,0, "ability.roundabout.block_merge",
                "instruction.roundabout.press_skill", StandIcons.D4C_BLOCK_COPY,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+118,0, "ability.roundabout.parallel_grab",
                "instruction.roundabout.press_skill_crouch_between", StandIcons.D4C_PARALLEL_GRAB,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+80,0, "ability.roundabout.between_vision",
                "instruction.roundabout.press_skill_block", StandIcons.D4C_BETWEEN_VISION,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+99,getCloneSpawnLevel(), "ability.roundabout.clone_summon",
                "instruction.roundabout.press_skill_between", StandIcons.D4C_CLONE_SUMMON,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+118,getReplaceLevel(), "ability.roundabout.body_swap",
                "instruction.roundabout.press_skill_crouch_between", StandIcons.D4C_CLONE_SWAP_2,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+80,getSwapLevel(), "ability.roundabout.ally_swap",
                "instruction.roundabout.press_skill_block", StandIcons.D4C_CLONE_SWAP,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+99,0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+118,0, "ability.roundabout.vault",
                "instruction.roundabout.press_skill_air", StandIcons.D4C_LEDGE_GRAB,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+80,0, "ability.roundabout.chop",
                "instruction.roundabout.press_skill_crouch", StandIcons.D4C_CHOP,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+99,getMengerLevel(), "ability.roundabout.melt_dodge",
                "instruction.roundabout.press_skill_block_between", StandIcons.D4C_MELT_DODGE,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+118,getDimensionLevel(), "ability.roundabout.dimension_hop",
                "instruction.roundabout.press_skill_between", StandIcons.D4C_DIMENSION_HOP_2,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+80,getCloneCommandLevel(), "ability.roundabout.selection_mode",
                "instruction.roundabout.press_skill_crouch", StandIcons.D4C_SELECTION_MODE_ENTER,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+99,0, "ability.roundabout.clone_command",
                "instruction.roundabout.press_skill", StandIcons.D4C_CLONE_COMMAND,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+118,0, "ability.roundabout.block_selection",
                "instruction.roundabout.press_skill_select", StandIcons.D4C_BLOCK_SELECTION,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+153+startPos,topPos+80,0, "ability.roundabout.select_all",
                "instruction.roundabout.press_skill_select", StandIcons.D4C_SELECT_ALL,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+153+startPos,topPos+99,0, "ability.roundabout.mining",
                "instruction.roundabout.passive", StandIcons.D4C_MINING,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+153+startPos,topPos+118,getCloneCommandLevel(), "ability.roundabout.mining",
                "instruction.roundabout.press_skill_block", StandIcons.D4C_CLONE_COMMAND_STOP,0,level,bypas));


        return $$1;
    }
    @Override
    public void levelUp(){
        if (!this.getSelf().level().isClientSide() && this.getSelf() instanceof Player PE){
            IPlayerEntity ipe = ((IPlayerEntity) PE);
            byte level = ipe.roundabout$getStandLevel();
            if ( level == 7){
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable(
                                "leveling.roundabout.levelup.max.both").
                        withStyle(ChatFormatting.AQUA), true);
            } else if (level == 2 || level == 3 || level == 4 || level == 6 || level == 5){
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.both").
                        withStyle(ChatFormatting.AQUA), true);
            }
        }
        super.levelUp();
    }
    @Override
    public byte getMaxLevel(){
        return 7;
    }

    @Override
    public int getExpForLevelUp(int currentLevel){
        int amt;
        if (currentLevel == 1){
            amt = 50;
        } else {
            amt = (100+((currentLevel-1)*100));
        }
        amt= (int) (amt*(getLevelMultiplier()));
        return amt;
    }

    public int getCloneSpawnLevel(){
        return 2;
    }
    public int getMengerLevel(){
        return 3;
    }
    public int getDimensionLevel(){
        return 4;
    }
    public int getCloneCommandLevel(){
        return 5;
    }
    public int getReplaceLevel(){
        return 6;
    }
    public int getSwapLevel(){
        return 7;
    }
    public static ItemStack getCreeperBanner() {
        ItemStack banner = Items.LIME_BANNER.getDefaultInstance();

        CompoundTag tag = banner.getOrCreateTagElement("BlockEntityTag");
        ListTag patterns = new ListTag();

        addBannerPattern(patterns, "cre", DyeColor.BLACK);

        tag.put("Patterns", patterns);
        return banner;
    }
    public static ItemStack getIllagerBanner() {
        ItemStack banner = Items.WHITE_BANNER.getDefaultInstance();

        CompoundTag tag = banner.getOrCreateTagElement("BlockEntityTag");
        ListTag patterns = new ListTag();

        addBannerPattern(patterns, "mr", DyeColor.CYAN);
        addBannerPattern(patterns, "bs", DyeColor.LIGHT_GRAY);
        addBannerPattern(patterns, "cs", DyeColor.GRAY);
        addBannerPattern(patterns, "bo", DyeColor.LIGHT_GRAY);
        addBannerPattern(patterns, "ms", DyeColor.BLACK);
        addBannerPattern(patterns, "hh", DyeColor.LIGHT_GRAY);
        addBannerPattern(patterns, "mc", DyeColor.LIGHT_GRAY);
        addBannerPattern(patterns, "bo", DyeColor.BLACK);

        tag.put("Patterns", patterns);
        return banner;
    }
    public static ItemStack getD4CBanner() {
        ItemStack banner = Items.LIGHT_BLUE_BANNER.getDefaultInstance().copy();

        CompoundTag blockEntityTag = banner.getOrCreateTagElement("BlockEntityTag");
        ListTag patterns = new ListTag();

        addBannerPattern(patterns, "ld", DyeColor.PINK);


        blockEntityTag.put("Patterns", patterns);
        return banner;
    }
    private static void addBannerPattern(ListTag patterns, String pattern, DyeColor color) {
        CompoundTag tag = new CompoundTag();
        tag.putString("Pattern", pattern);
        tag.putInt("Color", color.getId());
        patterns.add(tag);
    }
    public int delay = 0;
    public int disappear = 0;
    public boolean blockCharged = false;
    LivingEntity storedTarget = null;
    @Override
    public void tickMobAI(LivingEntity attackTarget){
        if (disappear > 0 || PowerTypes.isExistentiallyElsewhere(attackTarget)){
            return;
        }
        if (attackTarget != null && attackTarget.isAlive()){
            float distanceTo = attackTarget.distanceTo(this.getSelf());
            if ((this.getActivePower() == PowerIndex.ATTACK || this.getActivePower() == PowerIndex.BARRAGE
                    || this.getActivePower() == PowerIndex.POWER_3)
                    || distanceTo <= 5){
                rotateMobHead(attackTarget);
            }

            boolean isCreeper = self instanceof Creeper;
            boolean isIllager = self instanceof AbstractIllager || self instanceof Raider;
            boolean upAiNow = upAi(attackTarget);
            if (delay > 0){
                delay--;
                return;
            }
            BlockState state = self.level().getBlockState(attackTarget.getOnPos());
            if (blockCharged && !state.isAir() && isStateFine(state,attackTarget.getOnPos())){
                if (upAi(attackTarget) && Math.random()<0.1 &&
                        !(((StandUser)attackTarget).roundabout$getStandPowers()
                            instanceof PowersD4C)){
                    if (attackTarget instanceof ServerPlayer sp &&
                    self.level() instanceof ServerLevel sl){
                        createParallelPlayerCopy(sl, sp,
                                self.getPosition(1f),
                                PowerTypes.getPlaneOfExisting(attackTarget),
                                true);
                    }
                } else {
                    Vec3 vecPos = self.getEyePosition().add(self.getForward());
                    BlockD4CEntity wall =
                            // slightly off to not z-fight

                            new BlockD4CEntity(
                                    self.level(),
                                    vecPos.x,
                                    vecPos.y,
                                    vecPos.z,
                                    state
                            );
                    wall.setStartPos(attackTarget.getOnPos());
                    wall.timing = 200;
                    wall.user = self;
                    wall.tsmove = true;
                    wall.isWhiteAlbumWall = true;
                    wall.canGrief = false;
                    wall.targetID = attackTarget.getId();
                    PowerTypes.copyPlaneOfExisting(self, wall);
                    self.level().addFreshEntity(wall);
                    playStandUserOnlySoundsIfNearby(BLOCK_ATTRACT, 27, false, false);
                }
                blockCharged = false;
                delay = 20;
            } else if ((upAiNow || isCreeper) && distanceTo > 5 && !onCooldown(PowerIndex.SKILL_1) && isStateFine(
                    state,self.getOnPos())) {
                if (this.attackTimeDuring <= -1) {
                    FallingBannerEntity twister = new FallingBannerEntity(
                            this.self.level(), self.getEyePosition());
                    PowerTypes.copyPlaneOfExisting(self,twister);
                    twister.user = self;
                    if (isCreeper){
                        twister.setBanner(getCreeperBanner());
                    } else if (isIllager){
                        twister.setBanner(getIllagerBanner());
                    } else {
                        twister.setBanner(getD4CBanner());
                    }
                    twister.lifeSpan = 60;
                    this.getSelf().level().addFreshEntity(twister);

                    storedTarget = attackTarget;
                    int worldId = ((int) (Math.random() * 2)) + 6;
                    PowerTypes.setPlaneOfExisting(self, (byte) worldId);
                    blockCharged = true;
                    setCooldown(PowerIndex.SKILL_1,300);
                    disappear = 40;
                    poof();
                }
            } else {
                if (isCreeper){
                    return;
                }
                Entity targetEntity = getTargetEntity(this.self, -1);
                if (targetEntity != null && targetEntity.is(attackTarget)) {
                    if (this.attackTimeDuring <= -1) {
                        double RNG = Math.random();
                        if (RNG < 0.2 && targetEntity instanceof Player && this.activePowerPhase <= 0 && !wentForCharge) {
                            wentForCharge = true;
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.BARRAGE_CHARGE, true);
                        } else if (RNG < 0.6 && targetEntity instanceof Player && this.activePowerPhase <= 0 && !wentForCharge
                                && distanceTo <= 4){
                            wentForCharge = true;
                            if (RNG < 0.5){
                                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1_SNEAK, true);
                            } else {
                                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3_SNEAK, true);
                            }
                        } else if (this.activePowerPhase < this.activePowerPhaseMax || this.attackTime >= this.attackTimeMax) {
                            wentForCharge = false;
                            if (upAiNow && RNG > 0.9){
                                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.SNEAK_ATTACK_CHARGE, true);
                            } else {
                                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.ATTACK, true);
                            }
                        }
                    }
                }
            }
        }
    }


    public boolean isWip(){
        return true;
    }
    public Component ifWipListDevStatus(){
        return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.AQUA);
    }
    public Component ifWipListDev(){
        return Component.literal(  "Hydra").withStyle(ChatFormatting.GOLD);
    }


}
