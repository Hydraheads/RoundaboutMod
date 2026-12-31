package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class PowersOasis extends NewDashPreset {
    public PowersOasis(LivingEntity self) {
        super(self);
    }

    // TODO LIST

    // TODO finish setting up BERS and fix shading/water issues
    // TODO fix square block iterator

    // TODO make it so for mud hit, blocks with blocks underneath do not convert to fbe
    // TODO add block filter to mud hit block move, link to config file
    // TODO get melted shield model for mud hit on entities (if that's even gonna work)

    // TODO set up fixed orientation particles (look at other 2 mods for reference)
    // TODO apply fixed orientation particles to hitting through blocks
    // TODO add throttle to particle spawner for barraging through blocks

    // TODO patch mining with brawl mode in creative bug
    // TODO patch quick block barrage bug

    // TODO add seperate head model and gate head rendering in visagepartlayer - what this means? (DOG)



    //TODO: try to learn this code


    @Override
    public boolean isStandEnabled(){
        return ClientNetworking.getAppropriateConfig().oasisSettings.enableOasis;
    }
    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersOasis(entity);
    }
    @Override
    public boolean canSummonStandAsEntity(){
        return false;
    }
    @Override
    public boolean rendersPlayer(){
        return true;
    }
    @Override
    public boolean isBrawling(){
        return fistsOut;
    }
    @Override
    public boolean interceptAttack(){
        return fistsOut || inSubmergeMode();
    }
    @Override
    public boolean interceptGuard(){
        return fistsOut || inSubmergeMode();
    }
    @Override public boolean isWip() {
        return true;
    }
    @Override public Component ifWipListDevStatus(){
        return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.YELLOW);
    }
    @Override public Component ifWipListDev(){
        return Component.literal(  "DOGael").withStyle(ChatFormatting.GREEN);
    }


    public static final byte
        // sounds
        KICK_IMPACT = 100,
        BLOCK_LIQUEFY = 101,

        // moves
        MUD_HIT_WINDUP = PowerIndex.POWER_1_SNEAK,
        SUBMERGE = 60;

    public boolean
        fistsOut = false,
        isSubmerged = false,
        isDiving = false;


    // for fading
    public static float getOasisAmt(Entity entity, float partialTicks){
        float heyFull = 0;
        if (entity instanceof LivingEntity LE) {
            StandUser user = ((StandUser) LE);
            boolean hasOasisOut = user.roundabout$getStandPowers() instanceof PowersOasis po && po.renderSuit();

            int oasisTicks = MainUtil.getWornStandVanishticksSafe(user, PowersOasis.class);
            if (hasOasisOut || oasisTicks > 0) {
                byte skin = user.roundabout$getStandSkin();
                if (user.roundabout$getStandPowers() instanceof PowersOasis) {
                    if (user.roundabout$getLastStandSkin() != skin) {
                        user.roundabout$setLastStandSkin(skin);
                        oasisTicks = 0;
                        user.roundabout$setCurrentStandVanishTicks(0);
                    }
                }

                float partialTicks2 = partialTicks % 1;
                if (hasOasisOut) {
                    heyFull = oasisTicks + partialTicks2;
                    heyFull = Math.min(heyFull / 10, 1f);
                } else {
                    heyFull = oasisTicks - partialTicks2;
                    heyFull = Math.max(heyFull / 10, 0);
                }
            }
        }
        return heyFull;
    }

    @Override public void onStandSummon(boolean desummon){
        if (self instanceof Player pl && fistsOut){
            pl.resetAttackStrengthTicker();
        }
    }


    public boolean canWallZipConfig() {
        return ClientNetworking.getAppropriateConfig().miscellaneousSettings.enableWallWalking;
    }

    public boolean renderSuit() {
        return (self instanceof Player pl || MainUtil.isHumanoid2(self)) && PowerTypes.hasStandActive(self);
    }

    public boolean isEntityInBrawlRange() {
        return fistsOut && getTargetEntityThroughWalls(this.self, 3, getBrawlPunchAngle()) != null;
    }




    public void toggleFists() {
        this.setCooldown(PowerIndex.SKILL_4, 9);

        if (!this.self.level().isClientSide()){
            fistsOut = !fistsOut;
            if (fistsOut){
                this.self.level().playSound(null, this.self.blockPosition(), ModSounds.HEEL_RAISE_EVENT, SoundSource.PLAYERS, 0.9F, (float) (1.02 + (Math.random() * 0.06)));
            }
            saveDiscAndSync();
        }
    }



    @Override
    public void powerActivate(PowerContext context) {
        switch (context) {

            case SKILL_1_NORMAL -> {
                toggleFistsClient();
            }
            case SKILL_1_CROUCH -> {
                mudHitClient();
            }
            case SKILL_2_NORMAL -> {
                tryEmergeClient();
            }
            case SKILL_2_CROUCH -> {
                // eat item here
            }
            case SKILL_3_NORMAL -> {
                tryToDashClient();
            }
            case SKILL_3_CROUCH -> {
                //blockLiquefyClient();
            }

        }
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move) {

            case PowerIndex.POWER_1 -> {
                toggleFists();
            }
            case PowerIndex.SNEAK_ATTACK -> {
                kickAttack();
            }
            case PowerIndex.POWER_1_SNEAK -> {
                mudHitCharge();
            }
            case PowerIndex.EXTRA -> {
                mudHitBlockImpact();
            }
            case PowerIndex.POWER_3_SNEAK -> {
                //blockLiquefy();
            }


        }

        return super.setPowerOther(move,lastMove);
    }



    @Override
    public void updateUniqueMoves() {
        if (this.activePower == PowerIndex.POWER_1_SNEAK) {
            updateMudHit();
        }
        if (this.activePower == PowerIndex.EXTRA) {
            updateDive();
        }

        super.updateUniqueMoves();
    }

    public boolean tryPower(int move, boolean forced) {
        byte pos2 = getPlayerPos2();
        if (move != PowerIndex.SNEAK_ATTACK && pos2 == PlayerPosIndex.OASIS_KICK) {
            setPlayerPos2(PlayerPosIndex.NONE);
        }

        if (move == SUBMERGE) {
            activateSubmerge();
        }

        return super.tryPower(move, forced);
    }


    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime) {
        if (!self.level().isClientSide()) {
            if (move == PowerIndex.SNEAK_ATTACK) {
                attackTargetId = chargeTime;
            }
        }
        return super.tryIntPower(move,forced,chargeTime);
    }

    public BlockPos packetBlockPos = BlockPos.ZERO;
    @Override
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos pos) {
        packetBlockPos = pos;
        return super.tryBlockPosPower(move, forced,pos);
    }

    @Override
    public void handleStandAttack(Player player, Entity target){
        if (this.getActivePower() == MUD_HIT_WINDUP){
            mudHitEntityImpact(target);
        }
    }


    public int slowHeelTicks = 0;
    public int cutCorners = 0;

    public boolean canCutCorners() {
        return cutCorners == 2;
    }

    @Override
    public void serverQueried2() {
        if (self instanceof ServerPlayer) {
            toggleSubmerge(false);
        }
    }

    public void doWallLatchClient() {
        if (!this.onCooldown(PowerIndex.SKILL_3)) {
            if (canLatchOntoWall() && canWallZipConfig()) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3, true);
            }
        }
    }

    public boolean canLatchOntoWall() {
        if (self.isInWater())
            return false;
        if (MainUtil.isStandingInBlock(self))
            return false;
        if (forceBlock())
            return false;
        if ((this.self.onGround() && !inSubmergeMode()) || (!this.self.onGround() && inSubmergeMode()))
            return false;
        //if (areStandMovesDisabled())
            //return false;

        Vec3 mpos = this.self.getPosition(1F);
        Direction gravdir = ((IGravityEntity) this.self).roundabout$getGravityDirection();
        switch (gravdir) {
            case DOWN -> mpos = mpos.add(0, 0.1F, 0);
            case UP -> mpos = mpos.add(0, -0.1F, 0);
            case NORTH -> mpos = mpos.add(0, 0, 0.1F);
            case SOUTH -> mpos = mpos.add(0, 0, -0.1F);
            case WEST -> mpos = mpos.add(0.1F, 0, 0);
            case EAST -> mpos = mpos.add(-0.1F, 0, 0);
        }
        Direction rd = RotationUtil.getRealFacingDirection2(this.self);
        if (rd == gravdir || rd == gravdir.getOpposite())
            return false;

        BlockPos feetWall = BlockPos.containing(mpos).relative(rd);
        BlockPos eyeWall = BlockPos.containing(this.self.getEyePosition()).relative(rd);

        return MainUtil.isBlockWalkable(this.self.level().getBlockState(feetWall))
                || MainUtil.isBlockWalkable(this.self.level().getBlockState(eyeWall));
    }


    @Override
    public void tickPower() {
        super.tickPower();

        if (this.self.level().isClientSide()) {
            if (this.getActivePower() == PowerIndex.SNEAK_ATTACK) {
                if (attackTimeDuring > 4) {
                    tryPowerPacket(NONE);
                    xTryPower(PowerIndex.NONE, true);

                    if (getPlayerPos2() != PlayerPosIndex.OASIS_KICK) {
                        setPlayerPos2(PlayerPosIndex.OASIS_KICK);
                    }
                }
            }
            if (isPacketPlayer()) {
                if (cutCorners == 0 && self instanceof Player) {
                    cutCorners = 1;
                    C2SPacketUtil.trySingleBytePacket(PacketDataIndex.QUERY_STAND_UPDATE);
                } else if (canCutCorners()) {
                    slowHeelTicks = 20;
                } else {
                    if (slowHeelTicks > 0) {
                        slowHeelTicks--;
                    }
                }



                // pull down in air
                if (inSubmergeMode() && !getStandUserSelf().rdbt$getJumping()) {
                    if (!self.onGround()) {
                        if (this.self.getDeltaMovement().y < 0) {
                            if (!(canCutCorners() && justFlippedTicks > 0)) {
                                this.self.setDeltaMovement(this.self.getDeltaMovement().add(0, -0.14, 0));
                            }
                        }
                    }
                }
                // disengage if swimming
                if (self.isInWater() && inSubmergeMode()) {
                    toggleSubmerge(false);
                    C2SPacketUtil.trySingleBytePacket(PacketDataIndex.QUERY_STAND_UPDATE_2);
                }
                // Check for ground/ledge with mercyTicks(coyote time) grace period
                if (inSubmergeMode()) {
                    if (justFlippedTicks > 0) {
                        justFlippedTicks--;
                    } else {
                        if (this.self.horizontalCollision && canCutCorners() && justFlippedTicks <= 0) {
                            Direction facing = RotationUtil.getRealFacingDirection2(this.self);
                            Direction grav = ((IGravityEntity) this.self).roundabout$getGravityDirection();
                            if (facing != grav && facing != grav.getOpposite()) {
                                Vec3 mpos = this.self.getPosition(1F);
                                // Check if there is a walkable block in front of the player
                                BlockPos wallPos = BlockPos.containing(mpos).relative(facing);
                                if (MainUtil.isBlockWalkableSimplified(this.self.level().getBlockState(wallPos))) {
                                    ((IGravityEntity) this.self).roundabout$setGravityDirection(facing);
                                    setHeelDirection(facing);
                                    justFlippedTicks = 4;
                                    C2SPacketUtil.intToServerPacket(
                                            PacketDataIndex.INT_GRAVITY_FLIP, MainUtil.getIntFromDirection(facing));
                                }
                            }
                        }
                        // Check block probe positions beneath player relative to gravity
                        Vec3 newVec = RotationUtil.vecPlayerToWorld(new Vec3(0, -0.2, 0),
                                ((IGravityEntity) self).roundabout$getGravityDirection());
                        BlockPos pos = BlockPos.containing(self.getPosition(1).add(newVec));
                        Vec3 newVec2 = RotationUtil.vecPlayerToWorld(new Vec3(0, -1.0, 0),
                                ((IGravityEntity) self).roundabout$getGravityDirection());
                        BlockPos pos2 = BlockPos.containing(self.getPosition(1).add(newVec2));
                        Vec3 newVec4 = RotationUtil.vecPlayerToWorld(new Vec3(0, -0.5, 0),
                                ((IGravityEntity) self).roundabout$getGravityDirection());
                        BlockPos pos4 = BlockPos.containing(self.getPosition(1).add(newVec4));
                        Vec3 newVec5 = RotationUtil.vecPlayerToWorld(new Vec3(0, -1.1, 0),
                                ((IGravityEntity) self).roundabout$getGravityDirection());
                        BlockPos pos5 = BlockPos.containing(self.getPosition(1).add(newVec5));
                        if (self.onGround() && MainUtil.isBlockWalkableSimplified(self.getBlockStateOn())) {
                            mercyTicks = 4; // needs lots of coyote time for sprinting
                            lastGroundPosition = self.position();
                        } else {
                            // If ANY block directly beneath your rotated feet is solid, you are still on a
                            // surface
                            if (MainUtil.isBlockWalkable(self.level().getBlockState(pos))
                                    || MainUtil.isBlockWalkable(self.level().getBlockState(pos2))
                                    || MainUtil.isBlockWalkable(self.level().getBlockState(pos4))
                                    || MainUtil.isBlockWalkable(self.level().getBlockState(pos5))) {
                                mercyTicks--;
                            } else {
                                // walking heart had some corner cutting code here, but diver down doesn't have that so...
                                // i just removed it
                                mercyTicks = 0;
                            }
                        }
                        // cancel power if something bad happens
                        if (getStandUserSelf().rdbt$getJumping() || self.isSleeping()
                                || (!self.onGround() && !this.getStandUserSelf().roundabout$isPossessed()
                                && mercyTicks <= 0)
                                || self.getRootVehicle() != this.self) {
                            feetDirection = Direction.DOWN;
                            toggleSubmerge(false);
                            C2SPacketUtil.trySingleBytePacket(PacketDataIndex.QUERY_STAND_UPDATE_2);

                            // Reset gravity direction to DOWN
                            ((IGravityEntity) this.self).roundabout$setGravityDirection(feetDirection);
                            justFlippedTicks = 4;
                            C2SPacketUtil.intToServerPacket(PacketDataIndex.INT_GRAVITY_FLIP,
                                    MainUtil.getIntFromDirection(feetDirection));
                        }
                    }
                } else {
                    feetDirection = Direction.DOWN;
                }
            }



            /*
            if (this.getActivePower() == PowerIndex.POWER_1_SNEAK) {
                if (attackTimeDuring > 8) {
                    if (getPlayerPos2() == PlayerPosIndex.CLUTCH_WINDUP) {
                        setPlayerPos2(PlayerPosIndex.NONE);
                    }
                }
            }

             */

        }


        // force crawl mode in zippy time
        if (inSubmergeMode() && MainUtil.isHumanoid(this.self)) {
            this.self.setSprinting(false);
            ((StandUser) this.self).rdbt$SetCrawlTicks(5);
            this.self.setPose(Pose.SWIMMING);
            this.self.setSwimming(true);
        }

        if (inSubmergeMode() && !this.self.level().isClientSide()) {
            //checks if the player moved by comparing currentPos to lastPos
            Vec3 currentPos = this.self.position();
            boolean isMoving = this.lastGroundPosition != null && currentPos.distanceToSqr(this.lastGroundPosition) > 0.003;
            this.lastGroundPosition = currentPos;

            if (isMoving) {
                Direction grav = ((IGravityEntity) this.self).roundabout$getGravityDirection();
                Direction surfaceNormal = grav.getOpposite();

                double ox = surfaceNormal.getStepX() * 0.1;
                double oy = surfaceNormal.getStepY() * 0.1;
                double oz = surfaceNormal.getStepZ() * 0.1;

                sendParticlesIfPossible(
                        this.self.level(),
                        ModParticles.WAKE_RIPPLE,
                        currentPos.x + ox,
                        currentPos.y + oy,
                        currentPos.z + oz,
                        0,
                        (double) surfaceNormal.getStepX(),
                        (double) surfaceNormal.getStepY(),
                        (double) surfaceNormal.getStepZ(),
                        1.0
                );
            }
        }
        if (!inSubmergeMode()) {
            feetDirection = Direction.DOWN;
        } else if (justFlippedTicks <= 0) {
            Vec3 newVec = new Vec3(0, -0.2, 0);
            Vec3 newVec4 = new Vec3(0, -0.5, 0);
            newVec = RotationUtil.vecPlayerToWorld(newVec, ((IGravityEntity) self).roundabout$getGravityDirection());
            BlockPos pos = BlockPos.containing(self.getPosition(1).add(newVec));
            newVec4 = RotationUtil.vecPlayerToWorld(newVec4, ((IGravityEntity) self).roundabout$getGravityDirection());
            BlockPos pos4 = BlockPos.containing(self.getPosition(1).add(newVec4));
            BlockState state1 = self.level().getBlockState(pos);
            BlockState state4 = self.level().getBlockState(pos4);
            boolean isOnValidBlock = MainUtil.isBlockWalkableSimplified(state1)
                    && MainUtil.isBlockWalkableSimplified(state4);
            if (!isOnValidBlock || forceBlock()) {
                toggleSubmerge(false);
                if (this.self.level().isClientSide()) {
                    C2SPacketUtil.trySingleBytePacket(PacketDataIndex.QUERY_STAND_UPDATE_2);
                }
            }
        }

        if (!this.self.level().isClientSide && !fallingMudBlocks.isEmpty()) {
            fallingMudBlocks.removeIf(fallingBlock -> {

                if (!fallingBlock.isAlive()) {
                    if (fallingBlock.tickCount > 2) {
                        onFallingBlockLand(fallingBlock.blockPosition(), fallingBlock.getBlockState());
                        Roundabout.LOGGER.info("is not alive");
                        return true;
                    }
                }

                return false;
            });
        }
    }

    /** client only methods ------------------------------------------------------------------------------- **/

    public void tryToDashClient(){
        if (canLatchOntoWall() && canWallZipConfig()) {
            //if (canExecuteMoveWithLevel(getDiverZipLevel())) {
                doWallLatchClient();
            //}
        } else  if (canFallBrace()) {
            diveClient();
        } else {
            dash();
        }
    }

    public void diveClient() {


    }

    public boolean forceBlock() {
        if (!MainUtil.isBlockWalkableSimplified(self.level().getBlockState(self.getOnPos())))
            return true;
        return false;
    }

    private void tryEmergeClient() {
        if (!self.isInWater()) {
            if (forceBlock())
                return;
            ((StandUser) this.getSelf()).roundabout$tryPower(SUBMERGE, true);
            tryPowerPacket(SUBMERGE);
        }
    }

    public void toggleFistsClient() {
        if (!onCooldown(PowerIndex.POWER_1)) {
            if (self instanceof Player pl){
                pl.resetAttackStrengthTicker();
            }
            this.setCooldown(PowerIndex.SKILL_1, 9);
            tryPowerPacket(PowerIndex.POWER_1);
        }
    }


    public boolean inSubmergeMode() {
        return getStandUserSelf().roundabout$getUniqueStandModeToggle();
    }


    public void toggleSubmerge(boolean toggle) {
        if (!toggle) {
            if (MainUtil.isHumanoid(this.self)) {
                ((StandUser) this.self).rdbt$SetCrawlTicks(0);
                this.self.setSwimming(false);
                this.self.setPose(Pose.STANDING);
            }
            this.setPowerNone();
            //if (inSubmergeMode())
            //    setCooldown(PowerIndex.SKILL_3, ClientNetworking.getAppropriateConfig().diverDownSettings.diverZipCooldown);
        } else {
            this.self.setSprinting(false);
        }
        if (!this.self.level().isClientSide()) {

            boolean getTog = getStandUserSelf().roundabout$getUniqueStandModeToggle();
            if (toggle != getTog) {
                if (toggle) {
                    this.poseStand(OffsetIndex.IN_FRONT);
                    //animateStand(DiverDownEntity.DIVER_ZIP_IDLE);
                    // put sound here
                    playSoundIfPossible(self.level(), null, this.self.blockPosition(),
                            ModSounds.DIVER_DOWN_TRANSFER_EVENT,
                            SoundSource.PLAYERS, 0.9F, 1.2F);

                } else {
                    Direction gf = ((IGravityEntity) self).roundabout$getGravityDirection();
                    if (gf != getIntendedDirection()) {
                        Vec3 vec = new Vec3(0, 0.3f, 0);
                        vec = RotationUtil.vecPlayerToWorld(vec, gf);
                        self.teleportTo(
                                self.getX() + vec.x,
                                self.getY() + vec.y,
                                self.getZ() + vec.z);
                    }
                    // put cooldown here
                    // put sound here
                    playSoundIfPossible(self.level(), null, this.self.blockPosition(),
                            ModSounds.DIVER_DOWN_DIVE_EVENT,
                            SoundSource.PLAYERS, 0.5F, 1.3F);
                }
            }
        }
        getStandUserSelf().roundabout$setUniqueStandModeToggle(toggle);
    }


    public Direction getIntendedDirection() {
        Direction rightAxis = Direction.DOWN;
        MobEffectInstance mi = self.getEffect(ModEffects.GRAVITY_FLIP);
        if (mi != null) {
            if (mi.getAmplifier() == 0) {
                rightAxis = Direction.NORTH;
            }
            if (mi.getAmplifier() == 1) {
                rightAxis = Direction.SOUTH;
            }
            if (mi.getAmplifier() == 2) {
                rightAxis = Direction.EAST;
            }
            if (mi.getAmplifier() == 3) {
                rightAxis = Direction.WEST;
            }
            if (mi.getAmplifier() == 4) {
                rightAxis = Direction.UP;
            }
        }
        return rightAxis;
    }

    public void activateSubmerge() {
        if (self.isInWater())
            return;
        boolean isAnchored = inSubmergeMode();
        if (isAnchored) {
            if (!this.self.level().isClientSide()) {
                toggleSubmerge(false);
            }
        } else {
            if (self.onGround()) {
                this.setCooldown(PowerIndex.SKILL_3, 10);
                if (!this.self.level().isClientSide()) {
                    setHeelDirection(((IGravityEntity) this.self).roundabout$getGravityDirection());
                    toggleSubmerge(true);
                }
            }
        }
    }
    public void setHeelDirection(Direction dir) {
        feetDirection = dir;
    }

    private Direction feetDirection = Direction.DOWN;
    public int justFlippedTicks = 0;
    private int mercyTicks = 0;
    private Vec3 lastGroundPosition = Vec3.ZERO;
    private Direction cutDirection;


    public void mudHitClient() {
        if (!onCooldown(PowerIndex.SKILL_1_SNEAK)) {
            this.setCooldown(PowerIndex.SKILL_1_SNEAK, 160);

            tryPower(MUD_HIT_WINDUP);
            tryPowerPacket(MUD_HIT_WINDUP);
        }
    }


    @Override
    public boolean cancelSprint() {
        return super.cancelSprint() || inSubmergeMode();
    }

    @Override
    public boolean cancelSprintParticles() {
        return super.cancelSprintParticles() || inSubmergeMode();
    }


    // disables PLAYER MOVES for zip mode
    @Override
    public boolean interceptAllInteractions() {
        if (inSubmergeMode()) {
            return true;
        }

        return super.interceptAllInteractions();
    }

    @Override
    public boolean cancelAllRandomMiningThatBreaksMoves() {
        if (inSubmergeMode()) {
            return true;
        }
        return super.cancelAllRandomMiningThatBreaksMoves();
    }

    @Override
    public float getStepHeightAddon() {
        if (inSubmergeMode()) {

            if (canWallZipConfig()) return 0.4F;
            else  return 2.0F;
        } else if (!(self instanceof Player)) {
            return 3.0F;
        }
        return 0;
    }

    @Override
    public float getBonusPassiveMiningSpeed() {
        if (inSubmergeMode()) {
            return 0.0F;
        }

        return super.getBonusPassiveMiningSpeed();
    }

    @Override
    public float inputSpeedModifiers(float basis) {
        if (inSubmergeMode()) {
            // I FREAKING LOVE math
            float sneakSpeed = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
            float enchantmentMultiplier = 0.3F / sneakSpeed;

            if (isHoldingSneak()) {
                basis *= 3.32F;
            } else {
                basis *= 5.503F;
            }

            basis *= enchantmentMultiplier;

            if (canCutCorners() || slowHeelTicks > 0) {
                basis *= 0.8F;
            }

            basis *= 0.85f; // so its slighty slower than diverdown

            if (this.self.level().isClientSide() && ClientUtil.isMovingDiagonally()) {
                basis *= 0.7071F;
            }
        }
        return super.inputSpeedModifiers(basis);
    }


    public void blockLiquefyClient() {
/*
        int blockReach = 7;
        //BlockHitResult hitBlock = (BlockHitResult) this.self.pick(blockReach, 0.0f, false);
        BlockHitResult hitBlock = this.getLookedBlock(blockReach);


        tryBlockPosPowerPacket(PowerIndex.POWER_3_SNEAK, hitBlock.getBlockPos());
        */
    }


    /** non client only ability methods ---------------------------------------------------------------------- **/
    public void blockLiquefy() {
/*
        this.setActivePower(PowerIndex.NONE);

        int radius = 3;
        int depth = 1;

        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {

                    if (y > (-radius + (depth-1))) {
                        continue;
                    }

                    BlockPos blockPos = packetBlockPos.offset(x, y, z);
                    BlockState blockState = this.self.level().getBlockState(blockPos);

                    if (blockState.getBlock().isCollisionShapeFullBlock(blockState,this.self.level(),packetBlockPos)
                            && !(blockState.getBlock() instanceof OasisMudBlock)) {

                        if (this.self.level() instanceof ServerLevel serverLevel) {
                            OasisMudBlock.replaceBlock(serverLevel, blockPos, 1000);
                        }

                    }
                }
            }
        }
        /*
 */
    }

    /** other methods --------------------------------------------------------------------------------------------- **/

    private BlockHitResult getLookedBlock(int reach) {
        Vec3 vec3d = this.getSelf().getEyePosition(0);
        Vec3 vec3d2 = this.getSelf().getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * reach, vec3d2.y * reach, vec3d2.z * reach);
        return this.getSelf().level().clip(new ClipContext(vec3d, vec3d3,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));
    }

    public void mudHitCharge() {
        this.setAttackTimeDuring(0);
        this.setActivePower(PowerIndex.POWER_1_SNEAK);
        Roundabout.LOGGER.info("charge");

        if (!this.self.level().isClientSide) {
            this.self.level().playSound(null, this.self.blockPosition(), ModSounds.IMPALE_CHARGE_EVENT, SoundSource.PLAYERS, 1F, (float) (0.97 + (Math.random() * 0.06)));
        }
    }

    public void updateMudHit() {
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring > 8) {
                if (this.self.level().isClientSide) {
                    doMudHit();
                    setPlayerPos2(NONE);
                }
            } else {

                if (this.self.level().isClientSide) {
                    if (getPlayerPos2() != PlayerPosIndex.CLUTCH_WINDUP) {
                        setPlayerPos2(PlayerPosIndex.CLUTCH_WINDUP);
                    }
                } else {
                    if (this.attackTimeDuring%4==0) {
                        sendParticlesIfPossible(self.level(),ModParticles.MENACING,
                                this.getSelf().getX(), this.getSelf().getY() + 0.3, this.getSelf().getZ(),
                                1, 0.2, 0.2, 0.2, 0.05);
                    }
                }

            }
        }
    }

    public void updateDive() {

    }

    public void doMudHit() {
        int blockReach = 5;


        if (this.self.level().isClientSide) {
            Roundabout.LOGGER.info("block hit fired on client");
            //TODO fix looking at block through entity and block variant triggering

            BlockHitResult hitBlock = this.getLookedBlock(blockReach);
            if (hitBlock.getType() == HitResult.Type.BLOCK) {

                BlockPos blockPos = hitBlock.getBlockPos();
                tryBlockPosPowerPacket(PowerIndex.EXTRA,blockPos);

            } else {

                Entity targetEntity = getTargetEntity(this.self, 3, getBrawlPunchAngle());
                int id = 0;
                if (targetEntity != null) {
                    id = targetEntity.getId();
                }
                tryIntToServerPacket(PacketDataIndex.INT_STAND_ATTACK, id);
                //Roundabout.LOGGER.info(String.valueOf(id));

            }
        }
    }

    public void mudHitEntityImpact(Entity entity) {

        this.setActivePower(PowerIndex.NONE);
        this.setAttackTimeDuring(-10);

        if (entity != null) {

            if (entity instanceof LivingEntity LE) {
                if (LE.isBlocking()) {
                    knockShield(LE, 120);
                    takeDeterminedKnockbackWithY2(this.self, entity, .20f);
                    this.self.level().playSound(null, packetBlockPos, ModSounds.OASIS_MUD_HIT_EVENT, SoundSource.PLAYERS, 0.9f, 1.0f);
                } else {
                    takeDeterminedKnockbackWithY2(this.self, entity, .50f);
                    this.self.level().playSound(null, packetBlockPos, ModSounds.OASIS_MUD_HIT_EVENT, SoundSource.PLAYERS, 0.9f, 1.0f);
                }
            }


        }
    }


    List<FallingBlockEntity> fallingMudBlocks = new ArrayList<>();

    public void mudHitBlockImpact() {

        Roundabout.LOGGER.info("mudhitblockimpact");

        this.setActivePower(PowerIndex.NONE);
        this.setAttackTimeDuring(-10);

        this.self.level().playSound(null, packetBlockPos, ModSounds.OASIS_MUD_HIT_EVENT, SoundSource.PLAYERS, 0.9f, 1.0f);

        int radius = 3;

        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x * x + y * y + z * z <= radius * radius) {

                        BlockPos blockPos = packetBlockPos.offset(x, y, z);
                        BlockState blockState = this.self.level().getBlockState(blockPos);


                        if (!MainUtil.isBlockBlacklisted(blockState)
                                && blockState.getBlock().isCollisionShapeFullBlock(blockState,this.self.level(),packetBlockPos)
                                && blockState.getBlock().defaultDestroyTime() >= 0) {

                            if (blockState.hasProperty(BlockStateProperties.SNOWY)) {
                                blockState = blockState.setValue(BlockStateProperties.SNOWY, false);
                            }

                            FallingBlockEntity fallingBlock = FallingBlockEntity.fall(this.self.level(), blockPos, blockState);
                            fallingMudBlocks.add(fallingBlock);

                        }
                    }
                }
            }
        }

        /*
        fallingMudBlockHolder.sort((a, b) -> Integer.compare(b.getY(), a.getY()));

        for (BlockPos blockPos : fallingMudBlockHolder) {

            if (fallenBlocks.contains(blockPos)) {
                continue;
            }


            for (int i = 1; i <= (radius*2)+1; i++) {
                BlockPos blockBelow = blockPos.offset(0, -i, 0);
                BlockState blockStateBelow = this.self.level().getBlockState(blockBelow);

                if (!fallingMudBlockHolder.contains(blockBelow) && (blockStateBelow.isAir() || blockStateBelow.canBeReplaced())) {
                    for (int j = 0; j < i; j ++) {
                        BlockPos blockPos2 = blockPos.offset(0, -j, 0);

                        fallenBlocks.add(blockPos2);
                        fallingBlocksGrouped.add(blockPos2);
                    }

                    Roundabout.LOGGER.info("fall column");
                    break;
                }
            }
        }


        fallingMudBlockHolder.clear();
        groupFallingBlocks();
        fallenBlocks.clear();

         */
    }
/*
    public void groupFallingBlocks() {

        fallingBlocksGrouped.sort((a, b) -> Integer.compare(b.getY(), a.getY()));
        for (BlockPos blockPos : fallingBlocksGrouped) {
            BlockState blockState = this.self.level().getBlockState(blockPos);

            FallingBlockEntity fallingBlock = FallingBlockEntity.fall(this.self.level(), blockPos, blockState);
            fallingMudBlocks.add(fallingBlock);
        }

        fallingBlocksGrouped.clear();
    }

 */


    public void onFallingBlockLand(BlockPos blockPos, BlockState blockState) {
        if (!this.self.level().isClientSide) {
            sendParticlesIfPossible(self.level(),new BlockParticleOption(ParticleTypes.BLOCK, blockState), blockPos.getX() + 0.5, blockPos.getY() + 1.0, blockPos.getZ() + 0.5, 30, 0.3, 0.1, 0.3, 0.15);

            SoundType soundType = blockState.getSoundType();

            float pitch = (float) ((Math.random() * 0.1 - 0.5) + 1.0);
            this.self.level().playSound(null, blockPos, soundType.getBreakSound(), SoundSource.PLAYERS, 0.9f, pitch);
        }
    }





    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        $$0.putBoolean("fistsOut",fistsOut);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
        if ($$0.contains("fistsOut")) {
            fistsOut = $$0.getBoolean("fistsOut");
        }
    }


    @Override
    public boolean setPowerAttack() {
        setAttack();
        return false;
    }

    public void spawnWallPunchParticles(Entity entity) {
        if (!this.self.level().isClientSide()) {
            if (!this.self.hasLineOfSight(entity)) {
                BlockHitResult hitBlock = this.getLookedBlock(3);
                Vec3 pos = hitBlock.getLocation();

                sendParticlesIfPossible(self.level(),ParticleTypes.SPLASH, pos.x, pos.y, pos.z, 4, .01, .01, .01, .05);
                float pitch = (float) ((Math.random() * 0.1 - 0.5) + 1.0);
                this.self.level().playSound(null, hitBlock.getBlockPos(), SoundEvents.PLAYER_SPLASH, SoundSource.PLAYERS, 0.9f, pitch);
            }
        }
    }

    @Override
    public void setAttack(){
        if (HeatUtil.isArmsFrozen(self)){
            this.attackTimeMax= 12;
        } else {
            this.attackTimeMax= 7;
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

            if (target != null) {
                spawnWallPunchParticles(target);
            }
        } else {
            Entity TE = getTargetEntityThroughWalls(self, 3, getBrawlPunchAngle());
            int id = 0;
            if (TE != null){
                id = TE.getId();
                HitResult hit = Minecraft.getInstance().hitResult;
                if (hit != null && hit.getType() == HitResult.Type.BLOCK) {
                    Roundabout.LOGGER.info("block detected");
                }
            }
            tryIntPowerPacket(PowerIndex.ATTACK,id);
        }
    }

    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (self instanceof Player pl &&  ((IPlayerEntity)pl).roundabout$getAttackStrengthTicker() < 5) {
            return;
        }
        if (keyIsDown) {
            if (activePowerPhase == 0 && isBrawling() && !isBarraging()) {
                if (!isHoldingSneak()) {
                    this.tryPower(PowerIndex.ATTACK);
                } else if (self.onGround()) {
                    this.kickAttackClient();
                }
            }
        }
    }







    public void kickImpact(Entity entity) {
        if (!this.self.level().isClientSide) {
            if (entity != null) {
                if (entity.distanceTo(self) > 3) {
                    return;
                }

                // replace with the one from the anime when he kicks bruno (is this even necessary?)
                playSoundsIfNearby(KICK_IMPACT, 20, false);

                float pow;
                float knockbackStrength;
                pow = 1;

                knockbackStrength = 1.0f;
                if (entity instanceof LivingEntity LE && LE.isBlocking()) {
                    knockShield2(LE, 120);
                    knockbackStrength = 0.10f;
                }

                if (DamageHandler.StandDamageEntity(entity, pow, this.self)) {
                    //takeDeterminedKnockbackWithY2(this.self, entity, knockbackStrength);
                    takeKnockbackUp(entity, knockbackStrength);

                    this.self.level().playSound(null, this.self.blockPosition(), getBrawlPunchSound(), SoundSource.PLAYERS, 1F, (float) (1.15f + Math.random() * 0.1f));
                    hitParticles(entity);
                } else {
                    if (!this.self.level().isClientSide()) {
                        this.self.level().playSound(null, this.self.blockPosition(), ModSounds.MELEE_GUARD_SOUND_EVENT, SoundSource.PLAYERS, 1F, (float) (0.95f + Math.random() * 0.1f));
                    }
                }
            }
        }
    }
    public void doKickHit(){
        if (!self.level().isClientSide()) {
            Entity target = null;
            if (attackTargetId > 0) {
                target = self.level().getEntity(attackTargetId);
            }
            kickImpact(target);
        }
    }

    public void kickAttackClient() {
        if (!onCooldown(PowerIndex.SKILL_EXTRA)) {
            this.setCooldown(PowerIndex.SKILL_EXTRA, 80);

            Roundabout.LOGGER.info("kick triggered");

            this.tryPower(PowerIndex.SNEAK_ATTACK);
        }
    }

    public void kickAttack() {

        this.attackTimeMax= 5;
        this.attackTimeDuring = 0;
        this.setAttackTime(0);
        setActivePowerPhase((byte) 1);
        setActivePower(PowerIndex.SNEAK_ATTACK);



        if (!self.level().isClientSide) {

            if (getPlayerPos2() != PlayerPosIndex.OASIS_KICK) {
                setPlayerPos2(PlayerPosIndex.OASIS_KICK);
            }

            doKickHit();
        } else {
            Entity TE = getTargetEntity(self, 2.0F, getBrawlPunchAngle());
            int id = 0;
            if (TE != null){
                id = TE.getId();
            }
           tryIntPowerPacket(PowerIndex.SNEAK_ATTACK,id);
        }
    }










    @Override
    public boolean setPowerGuard(){
        if (!self.level().isClientSide()) {
            if (getPlayerPos2() != PlayerPosIndex.GUARD) {
                setPlayerPos2(PlayerPosIndex.GUARD);
            }
        }
        return super.setPowerGuard();
    }

    @Override
    public boolean buttonInputGuard(boolean keyIsDown, Options options) {
        if (!this.isGuarding() && this.isBrawling()) {
            this.tryPower(PowerIndex.GUARD, true);
            tryPowerPacket(PowerIndex.GUARD);
            return true;
        }
        return false;
    }


    @Override
    public void buttonInputBarrage(boolean keyIsDown, Options options) {
        if (keyIsDown) {
            if (this.getAttackTime() >= this.getAttackTimeMax() ||
                    (this.getActivePowerPhase() != this.getActivePowerPhaseMax())) {
                if (isBrawling() && !isBarraging()) {
                    this.tryPower(PowerIndex.BARRAGE_CHARGE, true);
                    tryPowerPacket(PowerIndex.BARRAGE_CHARGE);
                }
            }
        }
    }

    public void spawnBarrageParticles() {
        if (!this.self.level().isClientSide) {

            BlockHitResult hitBlock = this.getLookedBlock(3);
            Vec3 pos = hitBlock.getLocation();
            sendParticlesIfPossible(self.level(),ParticleTypes.SPLASH, pos.x, pos.y, pos.z, 4, .1, .1, .1, .05);
            float pitch = (float) ((Math.random() * 0.1 - 0.5) + 1.0);
            this.self.level().playSound(null, hitBlock.getBlockPos(), SoundEvents.PLAYER_SPLASH, SoundSource.PLAYERS, 0.9f, pitch);

        }
    }

    @Override
    public void barrageImpact(Entity entity, int hitNumber) {
        super.barrageImpact(entity, hitNumber);

        if (entity != null && !this.self.level().isClientSide && !this.self.hasLineOfSight(entity)) {
            spawnBarrageParticles();
        }

    }

    @Override
    public void standBarrageHit(){
        if (this.self instanceof Player){
            if (isPacketPlayer()){
                List<Entity> listE = getTargetEntityListThroughWalls(this.self,-1, 25);
                int id = -1;
                if (storeEnt != null){
                    id = storeEnt.getId();
                }
                C2SPacketUtil.standBarrageHitPacket(id, this.attackTimeDuring);
                if (!listE.isEmpty() && ClientNetworking.getAppropriateConfig().generalStandSettings.barrageHasAreaOfEffect){
                    for (int i = 0; i< listE.size(); i++){
                        if (!(storeEnt != null && listE.get(i).is(storeEnt))) {
                            if (!(listE.get(i) instanceof StandEntity) && listE.get(i).distanceTo(this.self) < 3.5) {
                                C2SPacketUtil.standBarrageHitPacket(listE.get(i).getId(), this.attackTimeDuring + 1000);
                            }
                        }
                    }
                }


                if (this.attackTimeDuring == this.getBarrageLength()){
                    this.attackTimeDuring = -10;
                }
            }
        } else {
            /*Caps how far out the barrage hit goes*/
            Entity targetEntity = getTargetEntity(this.self,-1);

            List<Entity> listE = getTargetEntityListThroughWalls(this.self,-1, 25);
            barrageImpact(storeEnt, this.attackTimeDuring);
            if (!listE.isEmpty()){

                for (int i = 0; i< listE.size(); i++){
                    if (!(storeEnt != null && listE.get(i).is(storeEnt))) {
                        if (!(listE.get(i) instanceof StandEntity) && listE.get(i).distanceTo(this.self) < 3.5) {
                            barrageImpact(listE.get(i), this.attackTimeDuring + 1000);
                        }
                    }
                }
            }

        }

        findDeflectables();
    }




/** ---------------------------------------------------------------------------------------------------------- **/
    @Override
    public void renderAttackHud(GuiGraphics context, Player playerEntity,
                                int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                float flashAlpha, float otherFlashAlpha) {
        boolean powerOn = PowerTypes.hasStandActive(playerEntity);
        int j = scaledHeight / 2 - 7 - 4;
        int k = scaledWidth / 2 - 8;

        float attackTimeDuring = getAttackTimeDuring();
        if (powerOn && isBarrageAttacking() && attackTimeDuring > -1) {
            int ClashTime = 15 - Math.round((attackTimeDuring / getBarrageLength()) * 15);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);
        } else if (powerOn && isBarrageCharging()) {
            int ClashTime = Math.round((attackTimeDuring / getBarrageWindup()) * 15);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);
        } else {
            int barTexture = 0;
            Entity TE = getTargetEntityThroughWalls(playerEntity, 3, getBrawlPunchAngle());
            float attackTimeMax = getAttackTimeMax();
            if (attackTimeMax > 0) {
                float attackTime = getAttackTime();
                float finalATime = attackTime / attackTimeMax;
                if (finalATime <= 1) {

                    if (getActivePowerPhase() == getActivePowerPhaseMax()) {
                        barTexture = 24;
                    } else if (TE != null && isBrawling()) {
                        barTexture = 12;
                    } else {
                        barTexture = 18;
                    }


                    context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
                    int finalATimeInt = Math.round(finalATime * 15);
                    context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, finalATimeInt, 6);

                }
            }
            if (powerOn && isBrawling()) {
                if (TE != null) {
                    if (barTexture == 0) {
                        context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);
                    }
                }
            }
        }
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {

        if (!isHoldingSneak()) {
            if (fistsOut) {
                setSkillIcon(context, x, y, 1, StandIcons.OASIS_BRAWL_MODE_OFF, PowerIndex.SKILL_1);
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.OASIS_BRAWL_MODE_ON, PowerIndex.SKILL_1);
            }
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.OASIS_RAPID_LIQUEFY, PowerIndex.SKILL_1_SNEAK);
        }

        if (!isHoldingSneak()) {
            setSkillIcon(context, x, y, 2, StandIcons.OASIS_SUBMERGE, PowerIndex.SKILL_2);
        } else {
            setSkillIcon(context, x, y, 2, StandIcons.OASIS_ITEM_EAT, PowerIndex.SKILL_2);
        }

        if (this.self.fallDistance > 3) {
            setSkillIcon(context, x, y, 3, StandIcons.OASIS_DIVE, PowerIndex.SKILL_3_CROUCH_GUARD); // TODO fix this too
        } else {
            if (!isHoldingSneak()) {
                setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.OASIS_BLOCK_LIQUEFY, PowerIndex.SKILL_3_GUARD); // TODO where is skill 3 sneak?
            }
        }

        if (!isHoldingSneak()) {
            setSkillIcon(context, x, y, 4, StandIcons.OASIS_OVERHEAD_GRAB, PowerIndex.SKILL_4);
        } else {
            setSkillIcon(context, x, y, 4, StandIcons.OASIS_BLOCK_SLURP, PowerIndex.SKILL_4_SNEAK);
        }

    }

    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20,topPos+80,0, "ability.roundabout.toggle_brawl",
                "instruction.roundabout.passive", StandIcons.OASIS_BRAWL_MODE_ON,0,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20,topPos+99,0, "ability.roundabout.oasis_wall_passive",
                "instruction.roundabout.passive", StandIcons.OASIS_RAPID_LIQUEFY,0,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20,topPos+118,0, "ability.roundabout.mold_immunity_passive",
                "instruction.roundabout.hold_block", StandIcons.OASIS_MOLD_IMMUNITY_PASSIVE,0,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39,topPos+80,0, "ability.roundabout.rising_kick",
                "instruction.roundabout.passive", StandIcons.OASIS_SHIELD,0,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39,topPos+99,0, "ability.roundabout.rapid_liquefy",
                "instruction.roundabout.press_skill_crouch", StandIcons.OASIS_RAPID_LIQUEFY,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39,topPos+118,0, "ability.roundabout.submerge",
                "instruction.roundabout.press_skill", StandIcons.OASIS_SUBMERGE,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+80,0, "ability.roundabout.oasis_item_eat",
                "instruction.roundabout.press_skill_crouch", StandIcons.OASIS_ITEM_EAT,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+99,0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+118,0, "ability.roundabout.oasis_dive",
                "instruction.roundabout.press_skill_crouch", StandIcons.OASIS_DIVE,3,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77,topPos+80,0, "ability.roundabout.area_liquefy",
                "instruction.roundabout.press_skill", StandIcons.OASIS_BLOCK_LIQUEFY,3,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77,topPos+99,0, "ability.roundabout.hole_liquefy",
                "instruction.roundabout.press_skill", StandIcons.OASIS_BLOCK_LIQUEFY,4,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77,topPos+118,0, "ability.roundabout.oasis_overhead_grab",
                "instruction.roundabout.press_skill_crouch", StandIcons.OASIS_OVERHEAD_GRAB,4,level,bypass));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96,topPos+80,0, "ability.roundabout.block_slurp",
                "instruction.roundabout.passive", StandIcons.OASIS_BLOCK_SLURP,0,level,bypass));

        return $$1;
    }

    public byte getAbilityLevel(String ability) {
        switch (ability) {
            case "mud_hit" -> {
                return 2;
            }
            case "liquefy" -> {
                return 3;
            }
        }

        return 0;
    }

    public static final byte
            BASE = 1,
            AGOGO =2,
            BLANK =3,
            COUNTDOWN =4,
            INVERTED =5,
            MANGA =6,
            OPEN =7,
            TESTAMENTI =8,
            PS2 =9,
            FLESH = 10;

    @Override
    public List<Byte> getSkinList() {
        List<Byte> $$1 = Lists.newArrayList();
        $$1.add(BASE);
        $$1.add(OPEN);
        $$1.add(MANGA);
        $$1.add(AGOGO);
        $$1.add(BLANK);
        $$1.add(COUNTDOWN);
        $$1.add(INVERTED);
        $$1.add(TESTAMENTI);
        $$1.add(PS2);
        $$1.add(FLESH);

        return $$1;
    }
    @Override
    public Component getSkinName(byte skinId) {
        return Component.translatable("skins.roundabout.oasis."+getSkinString(skinId));
    }
    public static String getSkinString(byte skinId) {
        return switch (skinId)
        {
            case AGOGO -> "agogo";
            case BLANK -> "blank";
            case COUNTDOWN -> "countdown";
            case INVERTED -> "inverted";
            case MANGA -> "manga";
            case OPEN -> "open";
            case TESTAMENTI -> "testamenti";
            case PS2 -> "ps2";
            case FLESH -> "flesh";
            default -> "base";
        };
    }

    @Override
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }

    @Override
    public SoundEvent getSoundFromByte(byte soundChoice) {
        switch(soundChoice) {
            case SoundIndex.SUMMON_SOUND -> {
                return ModSounds.SUMMON_OASIS_EVENT;
            }
            case KICK_IMPACT -> {
                return ModSounds.IMPALE_HIT_EVENT;
            }
            case BLOCK_LIQUEFY -> {
                return ModSounds.ACHTUNG_BURST_EVENT;
            }
        }
        return super.getSoundFromByte(soundChoice);
    }
}
