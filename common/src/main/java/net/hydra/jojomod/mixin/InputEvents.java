package net.hydra.jojomod.mixin;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.block.FogBlock;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.client.KeyInputs;
import net.hydra.jojomod.client.gui.*;
import net.hydra.jojomod.entity.ParallelChestEntity;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.RattEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.index.Poses;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.fates.FatePowers;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.mixin.access.MinecraftAccessor;
import net.hydra.jojomod.powers.GeneralPowers;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.util.BlackSabbathPlayerInventory;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.client.*;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.multiplayer.ClientAdvancements;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Mixin(value = Minecraft.class, priority = 100)
public abstract class InputEvents implements IInputEvents {

    @Unique
    public List<CooldownInstance> roundabout$StandCooldownsBackup = new ArrayList<>();

    @Unique
    public Level roundabout$playerlev;

    protected InputEvents() {
    }

    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
    public void roundaboutAttack(CallbackInfoReturnable<Boolean> ci) {
    }

    /*outline, highlight, glowing, justice, corpse*/
    /**See entityanddatta for glowing colors*/
    @Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
    public void roundabout$entityGlowing(Entity entity,CallbackInfoReturnable<Boolean> ci) {
        if (player != null) {
            StandUser standComp = ((StandUser) player);
            StandPowers powers = standComp.roundabout$getStandPowers();
            GeneralPowers generalPowers = ((IPowersPlayer) player).rdbt$getPowers();
            FatePowers fatePowers = ((IFatePlayer)player).rdbt$getFatePowers();

            if (powers.getGoBeyondTarget() != null && powers.getGoBeyondTarget().is(entity)) {
                ci.setReturnValue(true);
                return;
            }

            if (powers instanceof PowersRatt PR) {
                if(entity.equals(PR.getShootTarget())) {
                    ci.setReturnValue(true);
                    return;
                }
            }
            if (entity instanceof RattEntity RE) {
                if(RE.getUser() == player) {
                    if(powers.isHoldingSneak()) {
                        ci.setReturnValue(true);
                        return;
                    }
                }
            }

            powers.synchToCamera();
            if (powers.highlightsEntity(entity, player)) {
                ci.setReturnValue(true);
                return;
            }
            if (generalPowers.highlightsEntity(entity, player)) {
                ci.setReturnValue(true);
                return;
            }
            if (fatePowers.highlightsEntity(entity, player)) {
                ci.setReturnValue(true);
                return;
            }

            if (MainUtil.isZapper(player, entity)) {
                ci.setReturnValue(true);
                return;
            }
        }

        if (entity instanceof LivingEntity LE){
            int yes = ((StandUser)LE).roundabout$getDetectTicks();
            if (yes > -1){
                ci.setReturnValue(true);
            }
        }
    }
    @Shadow
    @Final
    public Options options;

    @Shadow
    @Nullable
    public LocalPlayer player;

    @Shadow
    @Nullable
    public MultiPlayerGameMode gameMode;
    @Shadow
    public int missTime;

    @Shadow
    @Final
    public ParticleEngine particleEngine;

    @Shadow
    @Nullable
    public ClientLevel level;

    @Shadow
    @Nullable
    public HitResult hitResult;

    @Shadow
    @Final
    public GameRenderer gameRenderer;

    @Unique
    public boolean roundabout$activeMining = false;

    @Shadow
    @Final
    public File gameDirectory;
    /** This class is in part for detecting and canceling mouse inputs during stand attacks.
     * Please note this should
     * only apply to non-enhancer stands while their physical body is out.*/
        @Inject(method = "<init>(Lnet/minecraft/client/main/GameConfig;)V", at = @At("RETURN"))
        private void roundabout$initializeConfig(GameConfig $$0, CallbackInfo ci) {
            //handleInputEvents
        }


        @Unique
        public boolean rdbt$stopBreakingBlock(){
            if (this.missTime > 0) {
                return false;
            } else if (this.hitResult == null) {
                if (this.gameMode.hasMissTime()) {
                    this.missTime = 10;
                }

                return false;
            } else if (this.player.isHandsBusy()) {
                return false;
            } else {
                ItemStack $$0 = this.player.getItemInHand(InteractionHand.MAIN_HAND);
                if (!$$0.isItemEnabled(this.level.enabledFeatures())) {
                    return false;
                } else {
                    boolean $$1 = false;
                    switch (this.hitResult.getType()) {
                        case ENTITY:
                            return false;
                        case BLOCK:
                            BlockHitResult $$2 = (BlockHitResult)this.hitResult;
                            BlockPos $$3 = $$2.getBlockPos();
                            if (!this.level.getBlockState($$3).isAir()) {
                                this.gameMode.startDestroyBlock($$3, $$2.getDirection());
                                if (this.level.getBlockState($$3).isAir()) {
                                    $$1 = true;
                                }
                                break;
                            }
                        case MISS:
                            return false;
                    }

                    return $$1;
                }




            }
        }



    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
    public void roundabout$Attack(CallbackInfoReturnable<Boolean> ci) {
        if (roundabout$heavenLocksInput()) {
            ci.setReturnValue(false);
            return;
        }
        if (player != null) {
            StandUser standComp = ((StandUser) player);
            StandPowers powers = standComp.roundabout$getStandPowers();
            ItemStack itemStack = player.getUseItem();
            ItemStack mainhand = player.getMainHandItem();
            boolean inTSRange = ((TimeStop) player.level()).CanTimeStopEntity(player);

            if (standComp.roundabout$isPossessed()) {
                ci.setReturnValue(false);
                return;
            }
            if (powers.cancelAllRandomMiningThatBreaksMoves()){
                ci.setReturnValue(false);
                return;
            }
            if (mainhand != null && !inTSRange) {
                if (mainhand.getItem() instanceof ExperienceBishopItem){
                    C2SPacketUtil.trySingleBytePacket(PacketDataIndex.CALIFORNIA_BISHOP_USE);
                } else if (mainhand.getItem() instanceof MemoryChessPieceItem && powers instanceof PowersCalifornia) {
                    C2SPacketUtil.trySingleBytePacket(PacketDataIndex.CALIFORNIA_CHESS_HURT);
                }
            }

            if(powers instanceof PowersGreenDay PGD) {
                if ((!PGD.HasMainArm)&& !(standComp.roundabout$hasStandOut())) {
                    ci.setReturnValue(false);
                    return;
                }
            }

            if (powers instanceof Powers20thCenturyBoy PCB) {
                if (PCB.invincibleState) {
                    ci.setReturnValue(false);
                    return;
                }
            }

            if (powers instanceof PowersOasis PO) {
                if (PO.isBrawling() && PO.hasStandActive(PO.getSelf())) {
                    ci.setReturnValue(false);
                    return;
                }
            }

            if(powers instanceof Powers200Balloons PTB){
                if(!player.isUsingItem()) {
                    C2SPacketUtil.trySingleBytePacket(PacketDataIndex.RESET_PASSIVE_200BALLOONS_BAR);
                    PTB.resetAttackPassiveBar();
                }
            }

            // Silver Chariot's arm should render over the player and functions as a sword.
            /*
            if (powers instanceof PowersSilverChariot PSC) {
                if (PSC.getArmSummonActive()) {
                    ci.setReturnValue(false);
                    return;
                }
            }
            */

            if (powers.isPiloting()){
                ci.setReturnValue(false);
                powers.pilotInputAttack();
                return;
            }
            if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin && spin.isPilotingBall()) {
                ci.setReturnValue(false);
                spin.launchPilotedBallClient();
                return;
            }
            if (PowerTypes.isBrawling(player)) {
                ci.setReturnValue(rdbt$stopBreakingBlock());
                return;
            } else if (standComp.roundabout$getCombatMode() && PowerTypes.isMiningStand(player)){
                    ci.setReturnValue(false);
                return;
            }
            if (itemStack.getItem() != null && itemStack.getItem() instanceof FirearmItem && ((FirearmItem) itemStack.getItem()).interceptAttack(itemStack, player) && !player.getCooldowns().isOnCooldown(itemStack.getItem())) {
                ci.setReturnValue(false);
                C2SPacketUtil.gunShot();
                return;
            }
            if (itemStack.getItem() != null && (itemStack.getItem() instanceof SteelBallItem steelBall && steelBall.interceptAttack(itemStack, player)) && !player.getCooldowns().isOnCooldown(itemStack.getItem())) {
                ci.setReturnValue(false);
                C2SPacketUtil.gunShot();
                return;
            }


            boolean isMining = (standComp.roundabout$getActivePower() == PowerIndex.MINING);
            if (standComp.roundabout$isDazed() || ((TimeStop) player.level()).CanTimeStopEntity(player) ||
                    player.hasEffect(ModEffects.IMPRINTING) || ((StandUser)player).roundabout$getGrabberSabbath() != 0) {
                ci.setReturnValue(true);
                return;
            } else if ((PowerTypes.hasStandActive(player) && standComp.roundabout$getStandPowers().interceptAttack())
                    || (PowerTypes.hasPowerActive(player) && (((IPowersPlayer)player).rdbt$getPowers().interceptAttack()))
            || (((IFatePlayer)player).rdbt$getFatePowers().interceptAttack())
            || (player.getUseItem().getItem() instanceof FirearmItem || player.getUseItem().getItem() instanceof SteelBallItem)) {
                if (this.hitResult != null) {
                    boolean interceptMiningToo = PowerTypes.hasStandActive(player) && standComp.roundabout$getStandPowers().interceptAttack() && standComp.roundabout$getStandPowers() instanceof Powers200Balloons;

                    boolean $$1 = false;
                    if (isMining && !interceptMiningToo) {
                        ci.setReturnValue(true);
                        return;
                    } else {
                        switch (this.hitResult.getType()) {
                            case BLOCK:
                                BlockHitResult $$2 = (BlockHitResult) this.hitResult;
                                BlockPos $$3 = $$2.getBlockPos();
                                if (!this.level.getBlockState($$3).isAir()) {
                                    if (this.level.getBlockState($$3).isAir()) {
                                        $$1 = true;
                                    }
                                    break;
                                }
                        }
                    }

                    if (((IPowersPlayer) player).rdbt$getPowers().interceptAttack()) {
                        ci.setReturnValue(false);
                        return;
                    }

                    if (ClientNetworking.getAppropriateConfig().generalStandSettings.disableMeleeWhileStandActive) {
                        ci.setReturnValue($$1);
                        return;
                    }
                }
            }
            //while (this.options.attackKey.wasPressed()) {
            //}


            // War Hammer Ability
            ItemStack $$0 = this.player.getInventory().getSelected();
            if ($$0 != null && $$0.getItem() instanceof WarhammerItem wh){
                if (this.player.getAttackStrengthScale(1) >= 1F && !ClientUtil.hasAttributeSwapped((Minecraft)(Object)this) ) {

                    if (this.missTime > 0) {
                        ci.setReturnValue(false);
                        return;
                    } else if (this.hitResult == null) {
                        if (this.gameMode.hasMissTime()) {
                            this.missTime = 10;
                        }

                        ci.setReturnValue(false);
                        return;
                    } else if (this.player.isHandsBusy()) {
                        ci.setReturnValue(false);
                        return;
                    } else {
                        ItemStack stack = this.player.getItemInHand(InteractionHand.MAIN_HAND);
                        if (!stack.isItemEnabled(this.level.enabledFeatures())) {
                            ci.setReturnValue(false);
                            return;
                        } else {
                            boolean $$1 = false;
                            switch (this.hitResult.getType()) {
                                case ENTITY:
                                    EntityHitResult res = ((EntityHitResult)this.hitResult);
                                    Entity ent = res.getEntity();
                                    this.gameMode.attack(this.player, ent);
                                    if (!this.player.onGround()) {
                                        double mag = 1;
                                        player.fallDistance = 0;
                                        MainUtil.takeUnresistableKnockbackWithY2(player,
                                                player.getDeltaMovement().x,
                                                0.45F,
                                                player.getDeltaMovement().z
                                        );
                                        C2SPacketUtil.warHammerPacket(res.getLocation(), BlockPos.containing(Vec3.ZERO), ent.getId());
                                    }
                                    break;
                                case BLOCK:
                                    BlockHitResult $$2 = (BlockHitResult)this.hitResult;
                                    BlockPos $$3 = $$2.getBlockPos();
                                    if (!this.level.getBlockState($$3).isAir()) {
                                        this.gameMode.startDestroyBlock($$3, $$2.getDirection());
                                        if (this.level.getBlockState($$3).isAir()) {
                                            $$1 = true;
                                        }
                                        if (!this.player.onGround()){
                                        Vec3 vec3d = this.player.getEyePosition(1);

                                        Direction gravD = ((IGravityEntity) this.player).roundabout$getGravityDirection();
                                        Vec3 vec3d2 = this.player.getViewVector(1);
                                        float reach = 1.5F;
                                        Vec3 vec3d3 = vec3d.add(vec3d2.x * reach, vec3d2.y * reach, vec3d2.z * reach);
                                        BlockHitResult blockHit = this.player.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.player));


                                        boolean logicCheck = blockHit.getBlockPos().getY() + 1 > this.player.getY();
                                        BlockPos aboveCheck = blockHit.getBlockPos().above();
                                        if (gravD != Direction.DOWN) {
                                            BlockPos abv = blockHit.getBlockPos().relative(gravD.getOpposite());
                                            BlockPos att = blockHit.getBlockPos();

                                            Vec3 blockHitVec = RotationUtil.vecPlayerToWorld(new Vec3(abv.getX(), att.getY(), att.getZ()), gravD);
                                            Vec3 playerVec = RotationUtil.vecPlayerToWorld(this.player.position(), gravD);
                                            aboveCheck = abv;
                                            logicCheck = blockHitVec.y + 1 > playerVec.y;
                                        }

                                        if (this.player.level().getBlockState(blockHit.getBlockPos()).isSolid() && logicCheck
                                                && !this.player.level().getBlockState(aboveCheck).isSolid()) {
                                            double mag = player.getPosition(0).distanceTo(
                                                    new Vec3(blockHit.getLocation().x, blockHit.getLocation().y, blockHit.getLocation().z)) * 1.68 + 1;
                                            Vec3 vec3 = new Vec3(
                                                    (blockHit.getLocation().x - player.getX()) / mag,
                                                    (blockHit.getLocation().y - player.getY()) / mag,
                                                    (blockHit.getLocation().z - player.getZ()) / mag
                                            );
                                            mag*=0.8F;
                                            if (gravD != Direction.DOWN){
                                                vec3 = RotationUtil.vecWorldToPlayer(vec3,gravD);
                                            }

                                            MainUtil.takeUnresistableKnockbackWithY2(player,
                                                    vec3.x,
                                                    0.35 + Math.max(vec3.y, 0),
                                                    vec3.z
                                            );

                                            player.fallDistance = 0;
                                            C2SPacketUtil.warHammerPacket($$2.getLocation(), $$3, -1);
                                            this.player.resetAttackStrengthTicker();
                                        }
                                        }
                                        break;
                                    }
                                case MISS:
                                    if (this.gameMode.hasMissTime()) {
                                        this.missTime = 10;
                                    }

                                    this.player.resetAttackStrengthTicker();
                            }

                            this.player.swing(InteractionHand.MAIN_HAND);
                            ci.setReturnValue($$1);
                            return;
                        }
                    }

                }
            }
            if (powers.cancelAllRandomMiningThatBreaksMoves2()){
                ci.setReturnValue(false);
                return;
            }
        }

    }

    @Unique
    private void roundabout$justiceContinueAttack(boolean $$0) {

        if (!$$0) {
            this.missTime = 0;
        }
        StandUser standComp = ((StandUser) player);
        StandPowers powers = standComp.roundabout$getStandPowers();

        if (powers.cancelAllRandomMiningThatBreaksMoves()){
            return;
        }
        LivingEntity piloting = powers.getPilotingStand();
        HitResult $$47 = null;
        if (piloting != null && piloting.isAlive() && !piloting.isRemoved()){
            if (level != null) {
                double d0 = 10;
                $$47 = piloting.pick(d0, 0, false);
            }
        }
        if (this.missTime <= 0 && !this.player.isUsingItem()) {
            if ($$0 && $$47 != null && $$47.getType() == HitResult.Type.BLOCK) {
                BlockHitResult $$1 = (BlockHitResult)$$47;
                BlockPos $$2 = $$1.getBlockPos();
                if (!this.level.getBlockState($$2).isAir() && this.level.getBlockState($$2).getBlock() instanceof FogBlock) {
                    Direction $$3 = $$1.getDirection();
                    if (this.gameMode.continueDestroyBlock($$2, $$3)) {
                        this.particleEngine.crack($$2, $$3);
                        this.player.swing(InteractionHand.MAIN_HAND);
                    }
                }
            } else {
                this.gameMode.stopDestroyBlock();
            }
        }
    }

        @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
        public void roundaboutBlockBreak(boolean $$0, CallbackInfo ci) {
            if (roundabout$heavenLocksInput()) {
                ci.cancel();
                return;
            }
            if (player != null) {
                if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spinPowers
                        && (spinPowers.interceptAttack() || spinPowers.isPilotingBall())) {
                    if (this.gameMode != null) {
                        this.gameMode.stopDestroyBlock();
                    }
                    roundabout$activeMining = false;
                    ci.cancel();
                    return;
                }
                StandUser standComp = ((StandUser) player);
                StandPowers powers = standComp.roundabout$getStandPowers();
                if (powers instanceof net.hydra.jojomod.stand.powers.PowersJumpinJackFlash jjf
                        && PowerTypes.hasStandActive(player)
                        && jjf.jjf$shouldSuppressMining()) {
                    if (this.gameMode != null) {
                        this.gameMode.stopDestroyBlock();
                    }
                    roundabout$activeMining = false;
                    ci.cancel();
                    return;
                }

                if (standComp.roundabout$isPossessed()) {
                    ci.cancel();
                    return;
                }
                if (powers instanceof PowersOasis PO) {
                    if (PO.isEntityInBrawlRange()) {
                        ci.cancel();
                        return;
                    }
                }
                if(powers instanceof PowersGreenDay PGD) {
                    if ((!PGD.HasMainArm) && !(standComp.roundabout$hasStandOut())) {
                        ci.cancel();
                        return;
                    }
                }
                if (powers.superCancelMining()){
                    ci.cancel();
                    return;
                }
                if (powers instanceof Powers20thCenturyBoy PCB){
                    if (PCB.invincibleState) ci.cancel(); return;
                }
                /*
                if (powers instanceof PowersSilverChariot PSC) {
                    if (PSC.getArmSummonActive()) {
                        ci.cancel();
                        return;
                    }
                }
                */


                if (powers.isPiloting()){
                    ci.cancel();
                    if (powers instanceof PowersJustice){
                        roundabout$justiceContinueAttack($$0);
                    }
                    return;
                }

                if (standComp.roundabout$getCombatMode() && !(PowerTypes.hasStandActive(player) && PowerTypes.isMiningStand(player)) && !PowerTypes.isBrawlButNotAttacking(player)){
                    ci.cancel();
                    return;
                }

                boolean isMining = (standComp.roundabout$getActivePower() == PowerIndex.MINING);
                if (isMining) {
                    if (player.getMainHandItem().getItem() instanceof ShearsItem) {
                        standComp.roundabout$getStandPowers().tryPower(PowerIndex.NONE, true);
                        powers.tryPowerPacket(PowerIndex.NONE);
                    }
                }

                isMining = (standComp.roundabout$getActivePower() == PowerIndex.MINING);
                if (standComp.roundabout$isDazed() || ((TimeStop)player.level()).CanTimeStopEntity(player) || ((StandUser)player).roundabout$getGrabberSabbath() != 0) {
                    if (!$$0){
                        this.missTime = 0;
                    }
                    if (this.gameMode != null) {
                        this.gameMode.stopDestroyBlock();
                    }
                    ci.cancel();
                } else if ((PowerTypes.hasStandActive(player) && standComp.roundabout$getStandPowers().interceptAttack() &&
                        standComp.roundabout$getStandPowers().isMiningStand())|| (((IFatePlayer)player).rdbt$getFatePowers().interceptAttack())){
                    if (isMining) {
                        if (!this.player.isUsingItem()) {
                            if ($$0 && this.hitResult != null && this.hitResult.getType() == HitResult.Type.BLOCK) {
                                roundabout$activeMining = true;
                                BlockHitResult $$1 = (BlockHitResult) this.hitResult;
                                BlockPos $$2 = $$1.getBlockPos();
                                if (!this.level.getBlockState($$2).isAir()) {
                                    Direction $$3 = $$1.getDirection();
                                    if (this.gameMode.continueDestroyBlock($$2, $$3)) {
                                        this.particleEngine.crack($$2, $$3);
                                    }
                                }
                            } else {
                                standComp.roundabout$tryPower(PowerIndex.NONE, true);
                                powers.tryPowerPacket(PowerIndex.NONE);

                                this.gameMode.stopDestroyBlock();
                            }
                        }
                        ci.cancel();
                    } else {
                        if (!this.options.keyAttack.isDown()){
                            roundabout$activeMining = false;
                        } else {
                            if (standComp.roundabout$getActivePower() == PowerIndex.NONE || standComp.roundabout$getAttackTimeDuring() == -1){
                                roundabout$activeMining = true;
                            } else {
                                ci.cancel();
                            }
                        }
                    }
                } else {
                    roundabout$activeMining = false;
                }
            }
        }

        @Inject(method = "startUseItem", at = @At("TAIL"), cancellable = true)
        public void roundabout$DoItemUse(CallbackInfo ci) {
            if (player != null) {
                roundabout$TryGuard();
            }
        }

        @Unique
        public boolean roundabout$TryGuard(){
            if (roundabout$heavenLocksInput()) {
                return false;
            }

            ///  gets if you're holding a firearm, then checks if you're in 'combat mode'.
            ///  If so, run canCombatModeUse(ItemStack)

            ///  Note: the reason this was implemented was because combat mode (S&W and Anubis) couldn't block while a gun was being held
            ///  if you'd want combat mode to be able to use it like they can bows/harpoons/food then just add it to canCombatModeUse()

            boolean fireArmCancel = false;
            StandUser standComp = ((StandUser) player);
            ItemStack fireArm = null;
            if (player.getMainHandItem().getItem() instanceof FirearmItem || player.getMainHandItem().getItem() instanceof SteelBallItem) {
                fireArm = player.getMainHandItem();
            } else if (player.getOffhandItem().getItem() instanceof FirearmItem || player.getOffhandItem().getItem() instanceof SteelBallItem) {
                fireArm = player.getOffhandItem();
            }

            if (roundabout$sameKeyTwo(KeyInputRegistry.guardKey)){
                fireArm = null;
            }
            if (fireArm != null) {
                if (standComp.roundabout$getEffectiveCombatMode() && PowerTypes.hasStandActivelyEquipped(player)) {
                    if (standComp.roundabout$getStandPowers() != null) {
                        fireArmCancel = standComp.roundabout$getStandPowers().canCombatModeUse(fireArm);
                    }
                } else {
                    fireArmCancel =  true;
                }
            }

            if (!((StandUser)player).roundabout$isDazed()) {
                if (!fireArmCancel && PowerTypes.hasStandActive(player) && standComp.roundabout$getStandPowers().interceptGuard()) {

                    return standComp.roundabout$getStandPowers().preCheckButtonInputGuard(this.options.keyUse.isDown(), this.options);
                }
                if (PowerTypes.hasPowerActive(player) && ((IPowersPlayer) player).rdbt$getPowers().interceptGuard()) {

                    return ((IPowersPlayer) player).rdbt$getPowers().preCheckButtonInputGuard(this.options.keyUse.isDown(), this.options);
                }
            }

            return false;
        }

    @Unique
    float roundabout$pt = 0;
    @Unique
    float roundabout$tickDelta = 0;
    @Unique
    float roundabout$ppt = 0;

    @Inject(method = "runTick", at = @At(value = "INVOKE",target = "Lnet/minecraft/client/renderer/FogRenderer;setupNoFog()V"), cancellable = true)
    public void roundabout$run(CallbackInfo ci) {
        if (ClientUtil.getScreenFreeze()) {
            if (player != null && level != null) {
                boolean canTS = ((TimeStop) level).CanTimeStopEntity(player);
                if (canTS) {
                    roundabout$pt = this.timer.partialTick;
                    roundabout$tickDelta = this.timer.tickDelta;
                    roundabout$ppt = this.timer.partialTick;
                    this.timer.partialTick = 0;
                    this.timer.tickDelta = 0;
                    this.pausePartialTick = 0;
                }
            }
        }
    }
    @Inject(method = "runTick", at = @At(value = "TAIL"), cancellable = true)
    public void roundabout$run2(CallbackInfo ci) {
        if (ClientUtil.getScreenFreeze()) {

            if (player != null && level != null) {
                boolean canTS = ((TimeStop) level).CanTimeStopEntity(player);
                if (canTS) {
                    this.timer.partialTick = roundabout$pt;
                    this.timer.tickDelta = roundabout$tickDelta;
                    this.pausePartialTick = roundabout$ppt;
                    roundabout$pt = 0;
                    roundabout$tickDelta = 0;
                    roundabout$ppt = 0;
                }
            }
        }
    }

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    public void roundabout$tickTick(CallbackInfo ci) {
        ClientUtil.tickClientUtilStuff();
        if (ClientUtil.getScreenFreeze()) {
            if (player != null && level != null) {
                boolean canTS = ((TimeStop) level).CanTimeStopEntity(player);
                if (canTS) {
                    ClientUtil.wasFrozen = 5;
                    gui.tick(false);
                    ((StandUser)player).roundabout$getStandPowers().timeTick();


                    if (this.overlay == null && this.screen == null) {
                        ((MinecraftAccessor) this).roundabout$invokeHandleKeybinds();
                        if (this.missTime > 0) {
                            this.missTime--;
                        }
                    }
                    keyboardHandler.tick();
                    ci.cancel();
                }
            }
        }
    }
    @Inject(method = "tick", at = @At("TAIL"), cancellable = true)
    public void roundabout$tickTickTail(CallbackInfo ci) {
        if (!ClientUtil.getScreenFreeze() && ClientUtil.getWasFrozen()) {
            ClientUtil.wasFrozen -= 1;
        }
    }


    @Unique
    public boolean roundaboutPlaceBlock(){

        if (this.rightClickDelay == 0 && this.player != null && !this.player.isUsingItem() && this.level != null) {
            StandUser standComp = ((StandUser) player);
            StandPowers powers = standComp.roundabout$getStandPowers();
            LivingEntity piloting = powers.getPilotingStand();
            HitResult blockHitResult = null;
            if (piloting != null && piloting.isAlive() && !piloting.isRemoved()){
                if (level != null) {
                    double d0 = 10;
                    blockHitResult = piloting.pick(d0, 0, false);
                }
            }
            boolean B = false;

            if (this.gameMode != null && !this.gameMode.isDestroying()) {
                this.rightClickDelay = 4;
                if (!this.player.isHandsBusy()) {

                    for (InteractionHand hand : InteractionHand.values()) {
                        ItemStack heldItem = hand == InteractionHand.MAIN_HAND ? ((IPlayerEntity)player).roundabout$getForRealMainHand()  : ((IPlayerEntity)player).roundabout$getForRealOffHand();
                        if (!heldItem.isItemEnabled(this.level.enabledFeatures())) {
                            return false;
                        }

                        if (blockHitResult != null && powers.canPilotPlaceBlock(heldItem)) {
                            switch (blockHitResult.getType()) {
                                case BLOCK:
                                    BlockHitResult $$5 = (BlockHitResult)blockHitResult;
                                    int count = heldItem.getCount();
                                    // I will guess that this doesnt need a check, since it probably is already handled by OPAC
                                    if(MainUtil.canPlaceOnClaim(this.player,$$5)) {
                                        InteractionResult result = this.gameMode.useItemOn(this.player, hand, $$5);
                                        if (result.consumesAction()) {
                                            if (result.shouldSwing()) {
                                                this.player.swing(hand);
                                                if (!heldItem.isEmpty() && (heldItem.getCount() != count || this.gameMode.hasInfiniteItems())) {
                                                    this.gameRenderer.itemInHandRenderer.itemUsed(hand);
                                                }
                                            }

                                            return true;
                                        }

                                        if (result == InteractionResult.FAIL) {
                                            return false;
                                        }
                                    }
                            }
                        }

                        // possibly deprecated
                        if (!heldItem.isEmpty() && powers.canPilotPlaceBlock(heldItem)) {
                            InteractionResult result = this.gameMode.useItem(this.player, hand);
                            if (result.consumesAction()) {
                                if (result.shouldSwing()) {
                                    this.player.swing(hand);
                                }
                                this.gameRenderer.itemInHandRenderer.itemUsed(hand);
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
    public void roundabout$DoItemUseCancel(CallbackInfo ci) {
        if (roundabout$heavenLocksInput()) {
            ci.cancel();
            return;
        }
        if (player != null) {


            StandUser standComp = ((StandUser) player);
            StandPowers powers = standComp.roundabout$getStandPowers();

            if (standComp.roundabout$isPossessed()) {
                ci.cancel();
                return;
            }

            if(powers instanceof PowersGreenDay PGD){
                if(!PGD.HasMainArm && !roundabout$TryGuard()){
                    ci.cancel();
                }
            }

            if (powers instanceof Powers20thCenturyBoy centuryBoy){
                if (centuryBoy.invincibleState) ci.cancel(); return;
            }


            if (PowerTypes.isExistentiallyElsewhere(player) && !PowerTypes.canInteractInExistence(player)){
                if (!this.gameMode.isDestroying()) {
                    this.rightClickDelay = 4;
                    if (!this.player.isHandsBusy()) {
                        if (this.hitResult == null) {
                        }

                        for (InteractionHand $$0 : InteractionHand.values()) {
                            if ($$0 == InteractionHand.MAIN_HAND) {
                                $$0 = InteractionHand.OFF_HAND;
                            } else if ($$0 == InteractionHand.OFF_HAND) {
                                $$0 = InteractionHand.MAIN_HAND;
                            }

                            if (this.hitResult != null) {
                                switch (this.hitResult.getType()) {
                                    case ENTITY:
                                        EntityHitResult $$2 = (EntityHitResult) this.hitResult;
                                        Entity $$3 = $$2.getEntity();
                                        if (!this.level.getWorldBorder().isWithinBounds($$3.blockPosition())) {
                                            ci.cancel();
                                            return;
                                        }

                                        if (PowerTypes.isInADifferentExistence($$3,this.player)) {
                                            break;
                                        }
                                        if (!($$3 instanceof ParallelChestEntity)){
                                            return;
                                        }

                                        InteractionResult $$4 = this.gameMode.interactAt(this.player, $$3, $$2, $$0);
                                        if (!$$4.consumesAction()) {
                                            $$4 = this.gameMode.interact(this.player, $$3, $$0);
                                        }

                                        this.player.swing($$0);
                                        break;
                                }
                            }
                        }
                    }
                }
                roundabout$TryGuard();
                ci.cancel();
                return;
            }

            if (powers.interceptAllInteractions()) {
                roundabout$TryGuard();
                ci.cancel();
                return;
            }
            if (powers.isPiloting()){
                ci.cancel();
                if (!roundaboutPlaceBlock()) {
                    powers.pilotInputInteract();
                }

                return;
            }

            if (standComp.roundabout$isDazed() || ((TimeStop)player.level()).CanTimeStopEntity(player) || standComp.roundabout$getGrabberSabbath() != 0) {
                ci.cancel();
                return;
            } else if (PowerTypes.hasStandActive(this.player)) {
                if (standComp.roundabout$isGuardInput() || standComp.roundabout$isBarraging() || standComp.roundabout$isClashing() || standComp.roundabout$getStandPowers().cancelItemUse()) {
                    ci.cancel();
                    return;
                }
            } else {
                if (((IFatePlayer)this.player).rdbt$getFatePowers().cancelItemUse()){
                    ci.cancel();
                    return;
                }
            }

            if (level != null) {
                if (!this.player.isHandsBusy()) {
                    if (this.hitResult != null) {

                        for (InteractionHand $$0 : InteractionHand.values()) {
                            ItemStack $$1 = this.player.getItemInHand($$0);
                if ((((IPlayerEntity)player).roundabout$getDodgeTime() > -1 ||
                                    ((StandUser)player).roundabout$getLeapTicks() > -1) &&
                                    ($$1.getItem().isEdible()
                                            || ($$1.getItem() instanceof PotionItem))){
                    ci.cancel();
                                return;
                            }
            }}}}


            if (level != null && ((StandUserClientPlayer) player).roundabout$getRoundaboutNoPlaceTSTicks() > -1) {
                if (!this.player.isHandsBusy()) {
                    if (this.hitResult != null) {

                        for (InteractionHand $$0 : InteractionHand.values()) {
                            ItemStack $$1 = this.player.getItemInHand($$0);
                            if (!$$1.isItemEnabled(this.level.enabledFeatures())) {
                                return;
                            }

                            if (this.hitResult != null) {
                                switch (this.hitResult.getType()) {
                                    case BLOCK:
                                        if ($$1.getItem() instanceof BlockItem) {
                                            Block block = ((BlockItem) $$1.getItem()).getBlock();
                                            if (block instanceof BedBlock || block instanceof WebBlock || block instanceof RespawnAnchorBlock
                                                    || block.defaultDestroyTime() > 20){
                                                roundabout$TryGuard();
                                                ci.cancel();
                                            }
                                        } else if ($$1.getItem() instanceof EndCrystalItem || $$1.getItem() instanceof MinecartItem
                                                || $$1.getItem() instanceof BucketItem){
                                            roundabout$TryGuard();
                                            ci.cancel();
                                        }
                                }
                            }
                        }
                    }
                }
            }

            if (level != null && ((TimeStop) level).isTimeStoppingEntity(player)) {
                if (!this.player.isHandsBusy() && ((StandUser)player).roundabout$getActivePower() <= PowerIndex.NONE) {
                    if (this.hitResult != null) {
                        if (this.rightClickDelay == 0) {
                            this.rightClickDelay = 5;
                            for (InteractionHand $$0 : InteractionHand.values()) {
                                ItemStack $$1 = this.player.getItemInHand($$0);
                                if (!$$1.isItemEnabled(this.level.enabledFeatures())) {
                                    return;
                                }

                                if (this.hitResult != null) {
                                    switch (this.hitResult.getType()) {
                                        case ENTITY:
                                            EntityHitResult $$2 = (EntityHitResult) this.hitResult;
                                            Entity $$3 = $$2.getEntity();
                                            if ($$3 instanceof LivingEntity) {
                                                roundabout$TryGuard();
                                                ci.cancel();

                                                if ((((IPlayerEntity) player).roundabout$getDodgeTime() > -1 ||
                                                        ((StandUser) player).roundabout$getLeapTicks() > -1) &&
                                                        ($$1.getItem().isEdible()
                                                                || ($$1.getItem() instanceof PotionItem))) {
                                                    return;
                                                }

                                                if (!$$1.isEmpty()) {
                                                    InteractionResult $$8 = this.gameMode.useItem(this.player, $$0);
                                                    if ($$8.consumesAction()) {
                                                        if ($$8.shouldSwing()) {
                                                            this.player.swing($$0);
                                                        }

                                                        this.gameRenderer.itemInHandRenderer.itemUsed($$0);
                                                        return;
                                                    }
                                                }
                                            }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Shadow
    private int rightClickDelay;

    @Shadow protected abstract void startUseItem();

    @Unique
    private void roundabout$startUseOppositeItem() {



        StandUser standComp = ((StandUser) player);
        StandPowers powers = standComp.roundabout$getStandPowers();

        if (standComp.roundabout$isPossessed()) {
            return;
        }

        if(powers instanceof PowersGreenDay PGD){
            if(!PGD.HasMainArm && !roundabout$TryGuard()){
                return;
            }
        }

        if (powers instanceof Powers20thCenturyBoy centuryBoy){
            if (centuryBoy.invincibleState) return;
        }


        if (powers.interceptAllInteractions()) {
            roundabout$TryGuard();
            return;
        }
        if (powers.isPiloting()){
            if (!roundaboutPlaceBlock()) {
                powers.pilotInputInteract();
            }

            return;
        }

        if (standComp.roundabout$isDazed() || ((TimeStop)player.level()).CanTimeStopEntity(player) || standComp.roundabout$getGrabberSabbath() != 0) {
            return;
        } else if (PowerTypes.hasStandActive(this.player)) {
            if (standComp.roundabout$isGuardInput() || standComp.roundabout$isBarraging() || standComp.roundabout$isClashing() || standComp.roundabout$getStandPowers().cancelItemUse()) {

                return;
            }
        } else {
            if (((IFatePlayer)this.player).rdbt$getFatePowers().cancelItemUse()){

                return;
            }
        }



        if (PowerTypes.isExistentiallyElsewhere(player) && !PowerTypes.canInteractInExistence(player)){
            if (!this.gameMode.isDestroying()) {
                this.rightClickDelay = 4;
                if (!this.player.isHandsBusy()) {
                    if (this.hitResult == null) {
                    }

                    for (InteractionHand $$0 : InteractionHand.values()) {
                        if ($$0 == InteractionHand.MAIN_HAND) {
                            $$0 = InteractionHand.OFF_HAND;
                        } else if ($$0 == InteractionHand.OFF_HAND) {
                            $$0 = InteractionHand.MAIN_HAND;
                        }

                        if (this.hitResult != null) {
                            switch (this.hitResult.getType()) {
                                case ENTITY:
                                    EntityHitResult $$2 = (EntityHitResult) this.hitResult;
                                    Entity $$3 = $$2.getEntity();
                                    if (!this.level.getWorldBorder().isWithinBounds($$3.blockPosition())) {
                                        return;
                                    }

                                    if (PowerTypes.isInADifferentExistence($$3,this.player)) {
                                        break;
                                    }
                                    if (!($$3 instanceof ParallelChestEntity)){
                                        return;
                                    }

                                    InteractionResult $$4 = this.gameMode.interactAt(this.player, $$3, $$2, $$0);
                                    if (!$$4.consumesAction()) {
                                        $$4 = this.gameMode.interact(this.player, $$3, $$0);
                                    }


                                            this.player.swing($$0);
                                    return;
                            }
                        }
                    }
                }
            }
            roundabout$TryGuard();
            return;
        }
        if (!this.gameMode.isDestroying()) {
            this.rightClickDelay = 4;
            if (!this.player.isHandsBusy()) {
                if (this.hitResult == null) {
                }

                for (InteractionHand $$0 : InteractionHand.values()) {
                    if ($$0 == InteractionHand.MAIN_HAND){
                        $$0 = InteractionHand.OFF_HAND;
                    } else if ($$0 == InteractionHand.OFF_HAND){
                        $$0 = InteractionHand.MAIN_HAND;
                    }
                    ItemStack $$1 = this.player.getItemInHand($$0);
                    if (!$$1.isItemEnabled(this.level.enabledFeatures())) {
                        return;
                    }

                    if (this.hitResult != null) {
                        switch (this.hitResult.getType()) {
                            case ENTITY:
                                EntityHitResult $$2 = (EntityHitResult)this.hitResult;
                                Entity $$3 = $$2.getEntity();
                                if (!this.level.getWorldBorder().isWithinBounds($$3.blockPosition())) {
                                    return;
                                }

                                InteractionResult $$4 = this.gameMode.interactAt(this.player, $$3, $$2, $$0);
                                if (!$$4.consumesAction()) {
                                    $$4 = this.gameMode.interact(this.player, $$3, $$0);
                                }

                                if ($$4.consumesAction()) {
                                    if ($$4.shouldSwing()) {
                                        this.player.swing($$0);
                                    }

                                    return;
                                }
                                break;
                            case BLOCK:
                                BlockHitResult $$5 = (BlockHitResult)this.hitResult;
                                int $$6 = $$1.getCount();
                                InteractionResult $$7 = this.gameMode.useItemOn(this.player, $$0, $$5);
                                if ($$7.consumesAction()) {
                                    if ($$7.shouldSwing()) {
                                        this.player.swing($$0);
                                        if (!$$1.isEmpty() && ($$1.getCount() != $$6 || this.gameMode.hasInfiniteItems())) {
                                            this.gameRenderer.itemInHandRenderer.itemUsed($$0);
                                        }
                                    }

                                    return;
                                }

                                if ($$7 == InteractionResult.FAIL) {
                                    return;
                                }
                        }
                    }

                    if (!$$1.isEmpty()) {
                        InteractionResult $$8 = this.gameMode.useItem(this.player, $$0);
                        if ($$8.consumesAction()) {
                            if ($$8.shouldSwing()) {
                                this.player.swing($$0);
                            }

                            this.gameRenderer.itemInHandRenderer.itemUsed($$0);
                            return;
                        }
                    }
                }
            }
        }
    }

    @Unique
    public ItemStack roundabout$getItemInOppositeHand(LivingEntity live, InteractionHand $$0) {
        if ($$0 == InteractionHand.MAIN_HAND) {
            return live.getItemBySlot(EquipmentSlot.OFFHAND);
        } else if ($$0 == InteractionHand.OFF_HAND) {
            return live.getItemBySlot(EquipmentSlot.MAINHAND);
        } else {
            throw new IllegalArgumentException("Invalid hand " + $$0);
        }
    }

    @Unique
    public void roundabout$SetTSJump(boolean roundaboutTSJump){
        if (ClientNetworking.getAppropriateConfig().timeStopSettings.enableHovering){
            ((StandUser)player).roundabout$setTSJump(roundaboutTSJump);
            C2SPacketUtil.timeStopHoveringPacket(roundaboutTSJump);
        }
    }


    @Unique
    public void roundabout$SetBonusJump(boolean bigJump, float jumpHeight, float current){
         ((StandUser)player).roundabout$setBigJump(bigJump);
         if (bigJump){
             C2SPacketUtil.floatToServerPacket(PacketDataIndex.FLOAT_BIG_JUMP,current);
         } else {
             C2SPacketUtil.floatToServerPacket(PacketDataIndex.FLOAT_BIG_JUMP_CANCEL,current);
         }
    }

    @javax.annotation.Nullable
    @Shadow
    public Screen screen;
    @javax.annotation.Nullable
    @Shadow
    private Overlay overlay;


    @Shadow private static Minecraft instance;

    @Shadow @Final public Gui gui;

    @Shadow public abstract SoundManager getSoundManager();

    @Shadow @Final private Timer timer;
    @Shadow private volatile boolean pause;
    @Shadow private float pausePartialTick;
    @Shadow @Final public KeyboardHandler keyboardHandler;

    @Shadow public abstract RenderBuffers renderBuffers();

    @Shadow @Final private RenderBuffers renderBuffers;

    @Inject(method = "tick", at = @At(value = "INVOKE",target = "Lnet/minecraft/client/gui/screens/Screen;wrapScreenError(Ljava/lang/Runnable;Ljava/lang/String;Ljava/lang/String;)V",shift = At.Shift.BEFORE), cancellable = true)
    public void roundabout$forceGUI(CallbackInfo ci){
        if (this.screen instanceof NoCancelInputScreen) {
            ((MinecraftAccessor) this).roundabout$invokeHandleKeybinds();
            if (this.missTime > 0) {
                this.missTime--;
            }
        }
    }

    @Inject(method = "getFrameTime", at = @At("HEAD"), cancellable = true)
    public void roundabout$getFrameTime(CallbackInfoReturnable<Float> cir){
        if (ClientUtil.getScreenFreeze()) {
            if (player != null && level != null) {
                boolean canTS = ((TimeStop) level).CanTimeStopEntity(player);
                if (canTS) {
                   cir.setReturnValue(0F);
                }
            }
        }
    }

    @Inject(method = "pickBlock", at = @At("HEAD"), cancellable = true)
    public void roundabout$pickBlock(CallbackInfo ci){
        if (roundabout$heavenLocksInput()) {
            ci.cancel();
            return;
        }
        if (player != null){
        StandUser standComp = ((StandUser) player);
            if (standComp.roundabout$isPossessed()) {
                ci.cancel();
                return;
            }
            if (standComp.roundabout$getCombatMode()){
                ci.cancel();
            }
        }
    }

    @Inject(method = "getDeltaFrameTime", at = @At("HEAD"), cancellable = true)
    public void roundabout$getDeltaFrameTime(CallbackInfoReturnable<Float> cir){
        if (ClientUtil.getScreenFreeze()) {
            if (player != null && level != null) {
                boolean canTS = ((TimeStop) level).CanTimeStopEntity(player);
                if (canTS) {
                        cir.setReturnValue(0F);
                }
            }
        }
    }

    //This is required

    @Inject(method = "handleKeybinds", at = @At("HEAD"), cancellable = true, require = 0)
    public void roundabout$Input(CallbackInfo ci){
        if (roundabout$heavenLocksInput()) {
            Minecraft minecraft = (Minecraft) (Object) this;
            while (options.keyTogglePerspective.consumeClick()) {
                CameraType previous = options.getCameraType();
                CameraType next = previous.cycle();
                options.setCameraType(next);
                if (next.isFirstPerson() != previous.isFirstPerson()) {
                    gameRenderer.checkEntityPostEffect(next.isFirstPerson() ? minecraft.getCameraEntity() : null);
                }
                minecraft.levelRenderer.needsUpdate();
            }
            KeyMapping.releaseAll();
            ci.cancel();
            return;
        }
        if (player != null) {

            if (player.isAlive()) {
                boolean TSJumping = ((StandUser) player).roundabout$getTSJump();
                if (player.isSpectator()) {
                    if (TSJumping){
                        this.roundabout$SetTSJump(false);
                    }
                    return;
                }
                ((StandUser) player).roundabout$getStandPowers().updateGuard(
                        roundabout$sameKeyTwo(KeyInputRegistry.guardKey) || options.keyUse.isDown());
                /**Time Stop Levitation*/
                if (((TimeStop)player.level()).isTimeStoppingEntity(player) || PowerTypes.isErasingTime(player)
                        || ((StandUser)player).roundabout$getStandPowers() instanceof PowersGER) {
                    if (player.getAbilities().flying && TSJumping) {
                        this.roundabout$SetTSJump(false);
                    } else {
                        if (TSJumping && player.onGround() && !player.isInLava()) {
                            TSJumping = false;
                            this.roundabout$SetTSJump(false);
                        }
                        if (options.keyJump.isDown()) {
                            if (player.getDeltaMovement().y <= 0 && (!player.onGround() || player.isInLava())) {
                                TSJumping = true;
                                this.roundabout$SetTSJump(true);
                            }
                        } else {
                            TSJumping = false;
                            this.roundabout$SetTSJump(false);
                        }
                    }
                } else {
                    if (TSJumping) {
                        this.roundabout$SetTSJump(false);
                    }
                }

                /**Tall Jump*/

                if (player.onGround()){
                    ((StandUser) player).roundabout$setBigJumpCurrentProgress(0);
                }

                float bigJump = ((StandUser) player).roundabout$getBonusJumpHeight();
                float totalHeight = bigJump + 1;
                boolean canJump = bigJump > 0;
                boolean isJumping = ((StandUser) player).roundabout$getBigJump();
                float getCurrentJump = ((StandUser) player).roundabout$getBigJumpCurrentProgress();

                if (canJump) {
                    if (player.getAbilities().flying) {
                        if (isJumping) {
                            this.roundabout$SetBonusJump(false, totalHeight, getCurrentJump);
                        }
                    } else {
                        if (isJumping && player.onGround()) {
                            this.roundabout$SetBonusJump(false, totalHeight, getCurrentJump);
                        }
                        if (options.keyJump.isDown()) {
                            if (player.onGround() && getCurrentJump > 0) {
                                this.roundabout$SetBonusJump(false, totalHeight, getCurrentJump);
                            } else {
                                if (player.onGround() || isJumping) {
                                    this.roundabout$SetBonusJump(true, totalHeight, getCurrentJump);
                                }
                            }
                        } else {
                            this.roundabout$SetBonusJump(false, totalHeight, getCurrentJump);
                        }
                    }
                } else {
                    if (isJumping) {
                        this.roundabout$SetBonusJump(false, totalHeight, getCurrentJump);
                    }
                }

                Poses poseEmote = Poses.getPosFromByte(((IPlayerEntity) player).roundabout$GetPoseEmote());
                if (poseEmote != Poses.NONE && poseEmote != Poses.VAMPIRE_TRANSFORMATION && poseEmote != Poses.FULLBODYDODGE){
                    if (((options.keyUp.isDown() || options.keyDown.isDown() ||
                    options.keyLeft.isDown() || options.keyRight.isDown() || options.keyJump.isDown())
                            && (poseEmote != Poses.COWER && poseEmote != Poses.BITE_FINGERS))
                            ||
                    player.isUsingItem() || player.swinging || (player.hurtTime > 0 && (poseEmote != Poses.COWER && poseEmote != Poses.BITE_FINGERS))){
                        ((IPlayerEntity) player).roundabout$SetPos(Poses.NONE.id);
                        C2SPacketUtil.byteToServerPacket(PacketDataIndex.BYTE_STRIKE_POSE,Poses.NONE.id);
                    }
                }

                /*If you have a stand out, update the stand leaning attributes.
                 * Currently, strafe is reported, but unused.*/
                if (PowerTypes.hasStandActive(player)) {
                    StandEntity stand = ((StandUser) player).roundabout$getStand();
                    if (stand instanceof FollowingStandEntity FE) {
                        var mf = FE.getMoveForward();
                        byte forward = 0;
                        byte strafe = 0;
                        if (options.keyUp.isDown()) forward++;
                        if (options.keyDown.isDown()) forward--;
                        if (options.keyLeft.isDown()) strafe++;
                        if (options.keyRight.isDown()) strafe--;

                        if (mf != forward) {
                            C2SPacketUtil.moveSyncPacket(forward,strafe);
                        }
                    }
                }

                    if (roundabout$sameKeyOne(KeyInputRegistry.summonKey)) {
                        //((IGameRenderer)this.gameRenderer).roundabout$loadEffect(new ResourceLocation("shaders/post/spider.json"));
                        KeyInputs.summonKey(player,((Minecraft) (Object) this));
                    }

                ((StandUser)player).roundabout$getStandPowers().visualFrameTick();

                if (rdbt$isInitialized(player) && !((StandUser)player).roundabout$isDazed()
                && !player.hasEffect(ModEffects.IMPRINTING)) {
                    KeyInputs.MoveKey1(player, ((Minecraft) (Object) this), roundabout$sameKeyOne(KeyInputRegistry.abilityOneKey),
                            this.options);

                    KeyInputs.MoveKey2(player, ((Minecraft) (Object) this), roundabout$sameKeyOne(KeyInputRegistry.abilityTwoKey),
                            this.options);

                    KeyInputs.MoveKey3(player, ((Minecraft) (Object) this), roundabout$sameKeyOne(KeyInputRegistry.abilityThreeKey),
                            this.options);

                    KeyInputs.MoveKey4(player, ((Minecraft) (Object) this), roundabout$sameKeyOne(KeyInputRegistry.abilityFourKey),
                            this.options);
                }

                KeyInputs.showEXPKey(player,((Minecraft) (Object) this), roundabout$sameKeyThree(KeyInputRegistry.showExp),
                        this.options);
                KeyInputs.hideIcons(player,((Minecraft) (Object) this), roundabout$sameKeyThree(KeyInputRegistry.hide_good_info),
                        this.options);
                KeyInputs.switchRowsKey(player,((Minecraft) (Object) this), roundabout$sameKeyThree(KeyInputRegistry.switchRow),
                        this.options);
                KeyInputs.strikePose(player,((Minecraft) (Object) this), KeyInputRegistry.pose.isDown(),
                        this.options);
                KeyInputs.strikePower(player,((Minecraft) (Object) this), KeyInputRegistry.power_switch.isDown(),
                        this.options);

                    if (KeyInputRegistry.menuKey.isDown()) {
                        KeyInputs.menuKey(player,((Minecraft) (Object) this));
                    }

                    if (ClientUtil.checkthis > 0){
                        if (ClientUtil.checkthis == 1){
                            player.clientSideCloseContainer();

                            PowerInventoryMenu powa = new PowerInventoryMenu(player.getInventory(), !player.level().isClientSide, player,
                                    ClientUtil.checkthisdat);
                            player.containerMenu = powa;
                            Minecraft.getInstance().setScreen(new PowerInventoryScreen(player,powa));
                            ClientUtil.checkthis = 0;
                            ClientUtil.checkthisdat = 0;
                        }

                        if(ClientUtil.checkthis == 2){
                            BlackSabbathPlayerInventory $$4 = new BlackSabbathPlayerInventory(player);
                            player.clientSideCloseContainer();

                          /*  BlackSabbathPlayerInventoryMenu bsinv = new BlackSabbathPlayerInventoryMenu(player.getInventory(), !player.level().isClientSide, player,
                                    ClientUtil.checkthisdat);
                            player.containerMenu = bsinv;
                            Minecraft.getInstance().setScreen(new BlackSabbathPlayerInventoryScreen(bsinv, player.getInventory(), player));
                            ClientUtil.checkthis = 0;*/
                            ClientUtil.checkthisdat = 0;
                        }
                    }

                    if (KeyInputs.roundaboutClickCount > 0) {
                        KeyInputs.roundaboutClickCount--;
                    }


                if (player != null) {
                    if (roundabout$sameKeyTwo(KeyInputRegistry.guardKey) && !player.isUsingItem()) {

                        if (PowerTypes.hasStandActive(player) && ((StandUser) player).roundabout$getStandPowers().interceptGuard()) {
                            if (roundabout$sameKeyTwo(KeyInputRegistry.guardKey)) {
                                roundabout$TryGuard();
                            }
                        } else if (PowerTypes.hasPowerActive(player) && ((IPowersPlayer) player).rdbt$getPowers().interceptGuard()) {
                            if (roundabout$sameKeyTwo(KeyInputRegistry.guardKey)) {
                                roundabout$TryGuard();
                            }
                        } else {
                            if (!roundabout$sameKeyUseOverride(KeyInputRegistry.guardKey)) {
                                if (this.rightClickDelay == 0 && !this.player.isUsingItem() && !((StandUser)player).roundabout$getStandPowers().isPiloting()) {
                                    roundabout$startUseOppositeItem();
                                }
                            } else {
                                if (this.rightClickDelay == 0 && !this.player.isUsingItem() && !((StandUser)player).roundabout$getStandPowers().isPiloting()) {
                                    startUseItem();
                                }
                            }
                        }
                    }
                }

            }

            StandUser standComp = ((StandUser) player);
            StandPowers powers = standComp.roundabout$getStandPowers();
            GeneralPowers generalPowers = ((IPowersPlayer)player).rdbt$getPowers();
            if (!this.options.keyUse.isDown() && !roundabout$sameKeyOne(KeyInputRegistry.guardKey)) {
                if (PowerTypes.hasStandActivelyEquipped(player)){
                    if (standComp.roundabout$isGuardInput() || standComp.roundabout$isBarraging() ||
                            powers.clickRelease()) {
                        /*This code makes it so there is a slight delay between blocking and subsequent punch chain attacks.
                         * This delay exists so you can't right click left click chain for instant full power punches.*/
                        if (!powers.onClickRelease()) {
                            powers.onReleaseGuard();
                        }

                    }


                }
                if (PowerTypes.hasPowerActivelyEquipped(player)){
                    if (standComp.roundabout$isGuardInput() || generalPowers.isBarraging()) {
                        /*This code makes it so there is a slight delay between blocking and subsequent punch chain attacks.
                         * This delay exists so you can't right click left click chain for instant full power punches.*/
                            standComp.roundabout$tryPowerP(PowerIndex.NONE,true);
                            if (generalPowers.getActivePowerPhase() > 0) {
                                generalPowers.setInterruptCD(3);
                            }
                            C2SPacketUtil.guardCancelPacket();
                    }
                }
            }


            boolean isMining = (standComp.roundabout$getActivePower() == PowerIndex.MINING);
            if (isMining) {
                if (player.getMainHandItem().getItem() instanceof ShearsItem) {
                    powers.tryPower(PowerIndex.NONE, true);
                    powers.tryPowerPacket(PowerIndex.NONE);
                }
            }

            if (standComp.roundabout$getCombatMode() &&  !(PowerTypes.hasStandActive(player) && PowerTypes.isMiningStand(player)) && !PowerTypes.isBrawlButNotAttacking(player)){
                if (roundabout$activeMining || Minecraft.getInstance().gameMode.isDestroying()) {
                    roundabout$activeMining = false;
                    Minecraft.getInstance().gameMode.stopDestroyBlock();

                    powers.tryPower(PowerIndex.NONE, true);
                    powers.tryPowerPacket(PowerIndex.NONE);
                }
            }
            if (PowerTypes.hasStandActive(player) && !((TimeStop)player.level()).CanTimeStopEntity(player)) {
                isMining = (standComp.roundabout$getActivePower() == PowerIndex.MINING)
                        || this.gameMode.isDestroying();
                if (this.options.keyAttack.isDown() && !player.isUsingItem() && (!standComp.roundabout$getCombatMode() || PowerTypes.isMiningStand(player)) ) {
                    if (powers.isMiningStand() && !(powers instanceof PowersWhitesnake && powers.isPiloting())){
                        Entity TE = standComp.roundabout$getTargetEntity(player, -1);
                        if (!isMining && TE == null && this.hitResult != null && !this.player.isHandsBusy()
                                && (standComp.roundabout$getActivePower() == PowerIndex.NONE || standComp.roundabout$getAttackTimeDuring() == -1)
                                && !standComp.roundabout$isGuardInput()) {
                            boolean $$1 = false;
                            switch (this.hitResult.getType()) {
                                case BLOCK:
                                    BlockHitResult $$2 = (BlockHitResult) this.hitResult;
                                    BlockPos $$3 = $$2.getBlockPos();
                                    if (!this.level.getBlockState($$3).isAir()) {
                                        if (!player.isCreative()) {
                                            this.gameMode.startDestroyBlock($$3, $$2.getDirection());
                                        } else {
                                            ((IMultiplayerGameMode)this.gameMode).roundaabout$setDestroyDelay(5);
                                        }
                                        if (powers.canUseMiningStand()) {
                                            standComp.roundabout$tryPower(PowerIndex.MINING, true);
                                            powers.tryPowerPacket(PowerIndex.MINING);
                                        }
                                        isMining = true;
                                        break;
                                    }
                            }
                        }
                    }
                }


                    if (rdbt$isInitialized(player)) {
                        powers.preCheckButtonInputUse(this.options.keyUse.isDown(), this.options);
                        generalPowers.preCheckButtonInputUse(this.options.keyUse.isDown(), this.options);
                    }

                if (!player.hasEffect(ModEffects.IMPRINTING)) {
                    if (!(player.getUseItem().getItem() instanceof FirearmItem) && !(player.getUseItem().getItem() instanceof SteelBallItem)) {
                        if (((!isMining && !roundabout$activeMining) ||
                                (powers.hasHandsOut() && !isMining && standComp.roundabout$getActivePower() != PowerIndex.MINING))
                                && standComp.roundabout$getInterruptCD()) {
                            if (rdbt$isInitialized(player) && !((StandUser) player).roundabout$isDazed()) {
                                powers.preCheckButtonInputAttack(this.options.keyAttack.isDown(), this.options);
                            }
                        }
                    }

                    if (!(player.getUseItem().getItem() instanceof FirearmItem) && !(player.getUseItem().getItem() instanceof SteelBallItem)) {
                        if (!isMining && standComp.roundabout$isGuardInput() && !standComp.roundabout$isBarraging()) {
                            if (rdbt$isInitialized(player)) {
                                powers.preCheckButtonInputBarrage(this.options.keyAttack.isDown(), this.options);
                            }
                        }
                    }
                }
            }


            if (!player.hasEffect(ModEffects.IMPRINTING)) {
                if (!((TimeStop) player.level()).CanTimeStopEntity(player)) {
                    if (!(player.getUseItem().getItem() instanceof FirearmItem) && !(player.getUseItem().getItem() instanceof SteelBallItem)) {
                        if (!isMining && !roundabout$activeMining && generalPowers.getInterruptCD()) {
                            if (rdbt$isInitialized(player)) {
                                if (!generalPowers.isBarraging() && !((StandUser) player).roundabout$isDazed()) {
                                    ((IFatePlayer) player).rdbt$getFatePowers().buttonInputAttack(this.options.keyAttack.isDown(), this.options);
                                    generalPowers.preCheckButtonInputAttack(this.options.keyAttack.isDown(), this.options);
                                }
                            }
                        }
                        if (!(player.getUseItem().getItem() instanceof FirearmItem) && !(player.getUseItem().getItem() instanceof SteelBallItem)) {
                            if (!isMining && standComp.roundabout$isGuardInput() && !generalPowers.isBarraging()) {
                                if (rdbt$isInitialized(player)) {
                                    generalPowers.preCheckButtonInputBarrage(this.options.keyAttack.isDown(), this.options);
                                }
                            }
                        }
                    }
                }
            }

            // for spin boomerang throw
            if (generalPowers instanceof SpinGeneralPowers spinPowers && !spinPowers.isPilotingBall()) {
                boolean holdingAttack = this.options.keyAttack.isDown() || KeyInputRegistry.fire_firearms.isDown();
                spinPowers.syncBoomerangHoldClient(holdingAttack);
            }

                //this.handleStandRush(this.currentScreen == null && this.options.attackKey.isPressed());
            CameraType type = Minecraft.getInstance().options.getCameraType();
            if (standComp.roundabout$getStandPowers() instanceof PowersTusk PT && PT.isPiloting()) {
                if (type != CameraType.FIRST_PERSON) {
                    Minecraft.getInstance().options.setCameraType(CameraType.FIRST_PERSON);
                }
            }
        }
    }

    private int switchTick = 0;

    @Unique
    private boolean roundabout$heavenLocksInput() {
        return player != null && HeavenPlan.locksInput(player);
    }
    public int getSwitchTick() {return switchTick;}
    @Inject(method = "handleKeybinds",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getInventory()Lnet/minecraft/world/entity/player/Inventory;"))
    private void roundaboutTickSwitch(CallbackInfo ci) {
        if (this.player != null) {
            this.switchTick = this.player.tickCount;
        }
    }

    @Inject(method = "handleKeybinds",at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;setCameraType(Lnet/minecraft/client/CameraType;)V"), cancellable = true)
    private void roundabout$cancelChangePerspective(CallbackInfo ci) {
        if (this.player != null) {
            if (((StandUser)player).roundabout$getStandPowers() instanceof PowersTusk PT && PT.isPiloting()) {
                ci.cancel();
            }
        }
    }

    @Unique
    public boolean rdbt$isInitialized(Player pl){
        return (((IPlayerEntity)pl).rdbt$getCooldownQuery());
    }

    @Override
    @Unique
    public boolean roundabout$sameKeyOne(KeyMapping key1){
        boolean skey = (key1.same(this.options.keyLoadHotbarActivator) && this.options.keyLoadHotbarActivator.isDown());
        if (skey){
            key1.setDown(false);
        }
        boolean skey2 = (key1.same(this.options.keySaveHotbarActivator) && this.options.keySaveHotbarActivator.isDown());
        if (skey2){
            key1.setDown(false);
        }

        return (key1.isDown() || skey
                || skey2);
    }

    @Override
    @Unique
    public boolean roundabout$sameKeyTwo(KeyMapping key1){
        return (key1.isDown() || (key1.same(this.options.keyPickItem) && this.options.keyPickItem.isDown())
                || (key1.same(this.options.keyUse) && this.options.keyUse.isDown()));
    }

    @Unique
    public boolean roundabout$sameKeyThree(KeyMapping key1){
        return (key1.isDown() || (key1.same(this.options.keyPickItem) && this.options.keyPickItem.isDown()));
    }
    @Override
    @Unique
    public boolean roundabout$sameKeyUseOverride(KeyMapping key1){
        return (key1.same(this.options.keyUse));
    }
}
