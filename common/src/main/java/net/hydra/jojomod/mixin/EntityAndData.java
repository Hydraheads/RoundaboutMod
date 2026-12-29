package net.hydra.jojomod.mixin;

import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Mob;
import net.hydra.jojomod.util.gravity.cmoon.FieldGravity;
import net.hydra.jojomod.util.cmoon.TrapHold;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.block.FogBlock;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.entity.KingCrimsonCloneEntity;
import net.hydra.jojomod.entity.SilverChariotMountEntity;
import net.hydra.jojomod.entity.projectile.SoftAndWetPlunderBubbleEntity;
import net.hydra.jojomod.entity.projectile.SteelBallEntity;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.event.SavedSecond;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.index.PlayerPosIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.event.powers.visagedata.VisageData;
import net.hydra.jojomod.item.MaskItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.networking.ServerToClientPackets;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayDeque;
import java.util.Optional;
import java.util.UUID;

@Mixin(value = Entity.class,priority = 100)
public abstract class EntityAndData implements IEntityAndData {

    @Shadow
    private AABB bb;
    @Unique
    private float roundabout$PrevTick = 0;

    @Unique
    private double roundabout$PrevX = 0;
    @Unique
    private double roundabout$PrevY = 0;
    @Unique
    private double roundabout$PrevZ = 0;

    @Unique
    public int roundabout$noGravityTicks = 0;
    @Unique
    public boolean roundabout$renderingExclusiveLayers = false;

    /***
     * Invisiblity functions for Achtung Baby. Note that only Living Entities use tracked/synched entitydata,
     * so regular entities use a function in IEntityAndData instead.
     */
    @Unique
    public int roundabout$trueInvisibility = -1;
    @Unique
    @Override
    public int roundabout$getTrueInvisibility(){
        if (((Entity)(Object)this) instanceof LivingEntity LE){
            return ((StandUser)LE).roundabout$getTrueInvis();
        }
        return roundabout$trueInvisibility;
    }

    @Unique
    public void roundabout$tickTrueInvisibility(){
        if (!this.level().isClientSide()){
            if (roundabout$getTrueInvisibility() > -1){
                roundabout$setTrueInvisibility(roundabout$getTrueInvisibility()-1);
            }
        }
    }


    @Unique
    public boolean rdbt$canBePickedUp=true;

    @Unique
    private float roundabout$lastDirectDamage = 0;

    @Override
    public Vec3 rdbt$getStuckSpeedMultiplier(){
        return stuckSpeedMultiplier;
    }


    @Override
    public void roundabout$setLastDamageTaken(float amount) {
        this.roundabout$lastDirectDamage = amount;
    }
    @Override
    public void roundabout$refreshBoardingCooldown() {
        this.boardingCooldown = 0;
    }

    @Override
    public float roundabout$getLastDamageTaken() {
        return this.roundabout$lastDirectDamage;
    }

    @Override
    @Unique
    public void rdbt$forceDeltaMovement(Vec3 $$0) {
        this.deltaMovement = $$0;
        this.hurtMarked = true;
        this.hasImpulse = true;
    }

    @Inject(
            method = "spawnAtLocation(Lnet/minecraft/world/item/ItemStack;F)Lnet/minecraft/world/entity/item/ItemEntity;",
            at = @At("RETURN")
    )
    private void roundabout$copyPlaneToDroppedItem(
            ItemStack stack,
            float yOffset,
            CallbackInfoReturnable<ItemEntity> cir
    ) {
        Entity self = (Entity)(Object)this;
        ItemEntity item = cir.getReturnValue();

        if (item != null) {
            PowerTypes.copyPlaneOfExisting(self, item);
        }
    }

    @Unique
    @Override
    public boolean rdbt$returnPickup(){
        return rdbt$canBePickedUp;
    }
    @Unique
    @Override
    public void rdbt$setReturnPickup(boolean ye){
        rdbt$canBePickedUp = ye;
    }

    @Inject(method = "saveWithoutId(Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/nbt/CompoundTag;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;addAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V",shift = At.Shift.AFTER))
    public void roundabout$addAdditionalSaveDataX(CompoundTag $$0, CallbackInfoReturnable<CompoundTag> cir){
        MainUtil.saveEntityData($$0,this);
    }

    @Inject(method = "load(Lnet/minecraft/nbt/CompoundTag;)V",
            at = @At(value = "INVOKE",target = "Lnet/minecraft/world/entity/Entity;readAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V",shift = At.Shift.AFTER))
    public void roundabout$readAdditionalSaveDataX(CompoundTag $$0, CallbackInfo ci){
       MainUtil.loadEntityData($$0,this);
    }


    @Unique
    public Entity roundabout$castEntity(){
        return ((Entity)(Object)this);
    }


    @Unique
    @Override
    public void roundabout$setTrueInvisibility(int invis){
        if (((Entity)(Object)this) instanceof LivingEntity LE){
            ((StandUser)LE).roundabout$setTrueInvis(invis);

            if (!this.level().isClientSide()) {
                if (ClientNetworking.getAppropriateConfig().achtungSettings.invisibilityPotionAsWell) {
                    if (invis <= -1) {
                        LE.removeEffect(MobEffects.INVISIBILITY);
                    } else {
                        LE.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 10, 0, false, false), null);
                    }
                }
            }
        } else {
            roundabout$trueInvisibility = invis;
            if (!this.level().isClientSide()) {
                MainUtil.spreadRadialClientPacket(((Entity) (Object) this), 120, false,
                        ServerToClientPackets.S2CPackets.MESSAGES.TRUE_INVISIBILITY.value,
                        getId(), invis
                );
            }
        }
    }


    @Unique
    @Override
    public int roundabout$getTrueInvisibilityManhattan(){
        return roundabout$trueInvisibilityManhattan;
    }

    @Unique
    public Vec3 rdbt$lastPos = Vec3.ZERO;
    @Unique
    public int roundabout$trueInvisibilityManhattan = -1;
    @Unique
    public void roundabout$tickTrueInvisibilityManhattan(){
        Vec3 position =  getPosition(1);
        if (rdbt$lastPos != null && rdbt$lastPos.distanceToSqr(position) > 0.001F){
            roundabout$trueInvisibilityManhattan = 80;
        } else {
            roundabout$trueInvisibilityManhattan--;
        }
        if (((Entity) (Object) this).isEyeInFluid(FluidTags.WATER) || ((Entity)(Object) this).isEyeInFluid(FluidTags.LAVA)) {
            roundabout$trueInvisibilityManhattan = 0;
        }
        rdbt$lastPos = position;
    }


    /** Heavens Door and bites the dust related*/

    @Unique
    public Vec3 initialDayPosition = null;


    SavedSecond initialDaySecond = null;;

    @Unique
    @Override
    public void roundabout$setInitialDaySec() {
        initialDaySecond = SavedSecond.saveEntitySecond((Entity) (Object) this);
    }

    @Unique
    public SavedSecond roundabout$getInitialDaySec() { return initialDaySecond; }

    /**Mandom Time Queue, not sure if it will have any other use*/
    @Unique
    public ArrayDeque<SavedSecond> roundabout$secondQue = new ArrayDeque<>();
    @Unique
    public void roundabout$addSecondToQueue(SavedSecond newSecond) {
        roundabout$secondQue.addFirst(newSecond);
        if (roundabout$secondQue.size() > 6) {
            roundabout$secondQue.removeLast();
        } else {
            roundabout$secondQue.getLast().hasHadParticle = false;
        }
    }
    @Unique
    public void roundabout$addSecondToQueue() {
        if (!level.isClientSide()) {
            /**Setting for performance (just in case)*/
            if (ClientNetworking.getAppropriateConfig().mandomSettings.timeRewindOnlySavesAndLoadsOnPlayers &&
                    !(((Entity)(Object)this) instanceof Player))
                return;

            /**Every 20 ticks save a second on the entity for mandom rewinding*/
            if (roundabout$secondQue.isEmpty() || this.tickCount % 20 == 0) {
                if (!((TimeStop)level()).inTimeStopRange(((Entity) (Object)this))) {
                    roundabout$addSecondToQueue(SavedSecond.saveEntitySecond((Entity) (Object) this));
                }
            }
        }
    }


    @Unique
    public ArrayDeque<SavedSecond> roundabout$getSecondQue(){
        return roundabout$secondQue;
    }

    @Unique
    public SavedSecond roundabout$getLastSavedSecond(){
        if (!roundabout$secondQue.isEmpty()){
            return roundabout$secondQue.getLast();
        }
        return null;
    }


    @Unique
    public void roundabout$resetSecondQueue(){
        roundabout$secondQue = new ArrayDeque<>();
    }


    @Unique
    public void roundabout$setExclusiveLayers(boolean exclusive){
        this.roundabout$renderingExclusiveLayers = exclusive;
    }
    @Unique
    public boolean roundabout$getExclusiveLayers(){
        return this.roundabout$renderingExclusiveLayers;
    }

    @Override
    @Unique
    public void roundabout$setNoAAB(){
        bb = new AABB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
    public void roundabout$setRoundaboutPrevX(double roundaboutPrevX){
        this.roundabout$PrevX = roundaboutPrevX;
    }
    public void roundabout$setRoundaboutPrevY(double roundaboutPrevY){
        this.roundabout$PrevY = roundaboutPrevY;
    }
    public void roundabout$setRoundaboutPrevZ(double roundaboutPrevZ){
        this.roundabout$PrevZ = roundaboutPrevZ;
    }
    public double roundabout$getRoundaboutPrevX(){
        return this.roundabout$PrevX;
    }
    public double roundabout$getRoundaboutPrevY(){
        return this.roundabout$PrevY;
    }
    public double roundabout$getRoundaboutPrevZ(){
        return this.roundabout$PrevZ;
    }
    @Override
    @Unique
    public int roundabout$getNoGravTicks(){
        return this.roundabout$noGravityTicks;
    }
    @Override
    @Unique
    public void roundabout$setNoGravTicks(int ticks){
        this.roundabout$noGravityTicks = ticks;
    }

    @Override
    @Unique
    public Entity roundabout$getVehicle(){
        return this.vehicle;
    }
    @Override
    @Unique
    public void roundabout$setVehicle(Entity ride){
        this.vehicle = ride;
    }
    @Shadow
    private int remainingFireTicks;

    @Shadow
    @Final
    public double getX() {
        return 0;
    }

    @Shadow
    @Final
    public double getY() {
        return 0;
    }
    @Shadow
    @Final
    public double getZ() {
        return 0;
    }

    @Unique
    public boolean roundabout$shadow = true;
    @Unique
    @Override
    public boolean roundabout$getShadow(){
        return roundabout$shadow;
    }
    @Unique
    @Override
    public void roundabout$setShadow(boolean shadow){
        roundabout$shadow = shadow;
    }

    /**Highlight color with Justice piloting*/
    /**See inputevents for allowing the mob to glow*/
    @Inject(method = "getTeamColor()I", at = @At("HEAD"), cancellable = true)
    public void roundabout$getTeamColor(CallbackInfoReturnable<Integer> cir){
        if (this.level.isClientSide()){
            int raga = ClientUtil.getOutlineColor(((Entity)(Object)this));
            if (raga != -1){
                cir.setReturnValue(raga);
            }
        }

    }
    @Inject(method = "canCollideWith", at = @At("HEAD"), cancellable = true)
    public void roundabout$isInvisible(Entity ent, CallbackInfoReturnable<Boolean> cir){
        if (PowerTypes.isInADifferentExistence(((Entity)(Object) this),ent)){
            cir.setReturnValue(false);
        }
    }
    @Inject(method = "lavaHurt", at = @At("HEAD"), cancellable = true)
    public void roundabout$lavaHurt(CallbackInfo ci) {
        if (PowerTypes.isErasingTime(((Entity)(Object) this))){
            ci.cancel();
        }
    }
    public boolean rdbt$getSharedFlag(int flag){
        return getSharedFlag(flag);
    }
        @Inject(method = "isInvisible", at = @At("HEAD"), cancellable = true)
    public void roundabout$isInvisible(CallbackInfoReturnable<Boolean> cir){
        Entity ent = (Entity) (Object) this;
        if (PowerTypes.isExistentiallyElsewhere(ent)){
            if ((this.level().isClientSide() || PowerTypes.isErasingTime(ent)) && !(this.level().isClientSide() &&
                    !PowerTypes.isInADifferentExistence(ent,ClientUtil.getPlayer()))){
                if (!(this.level().isClientSide() && (ClientUtil.isPlayer(ent)
                || (ent instanceof KingCrimsonCloneEntity kcc && ClientUtil.isPlayer(kcc.getPlayer()) &&
                        ConfigManager.getClientConfig().generalSettings.canSeeFatedSelf)
                        ||
                        (ent instanceof StandEntity se &&
                                se.getUser() instanceof KingCrimsonCloneEntity kcc2 && ClientUtil.isPlayer(kcc2.getPlayer()) &&
                        ConfigManager.getClientConfig().generalSettings.canSeeFatedSelf)
                        ))) {
                    cir.setReturnValue(true);
                    return;
                }
            }
        }

        if (roundabout$getTrueInvisibility() > -1 && !(level().isClientSide() && ClientUtil.checkIfClientCanSeeMobsForWindVision())){
            if (this.level().isClientSide()){
                if (ClientUtil.isPlayer((Entity)(Object)this)){
                    if (ClientUtil.getFirstPerson()){
                        cir.setReturnValue(false);
                        return;
                    }
                }
            }
            cir.setReturnValue(true);
            return;
        } else if (((Entity)(Object)this) instanceof Player pl && ((IPowersPlayer)pl).rdbt$getPowers().isFaded()){
            if (!this.level().isClientSide()){
                cir.setReturnValue(true);
                return;
            }
        }

        if (((Entity)(Object)this) instanceof Player pl){
            if (!this.level().isClientSide()){
                byte posX = ((IPlayerEntity)pl).roundabout$GetPos2();
                if (posX == PlayerPosIndex.VANISH_PERSIST || posX == PlayerPosIndex.VANISH_START) {
                    cir.setReturnValue(true);
                    return;
                }
            }
        }


        if (((Entity)(Object)this) instanceof LivingEntity LE
                && ((StandUser)LE).roundabout$getMetallicaInvisibility() > -1) {
            if (this.level().isClientSide()){

                if (ClientUtil.isPlayer((Entity)(Object)this)){

                    if (ClientUtil.getFirstPerson()){
                        cir.setReturnValue(false);
                        return;
                    }
                }
                double dist = ClientUtil.getCameradDistance((Entity)(Object)this);
                float alpha = PowersMetallica.getMetallicaInvisibilityAlpha((LivingEntity)(Object)this, dist);

                if (alpha > 0.05f) {
                    cir.setReturnValue(false);
                    return;
                }
            }
            cir.setReturnValue(true);
        }

        if ((level().isClientSide() && ClientUtil.checkIfClientCanSeeMobsForWindVision())){
            if(roundabout$getTrueInvisibilityManhattan() > 0){
                if (this.level().isClientSide()) {
                    cir.setReturnValue(false);
                    return;
                }
            }
            else{
               cir.setReturnValue(true);
                return;
            }
            cir.setReturnValue(true);
        }
    }


    @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
    public void roundabout$isInvisibleTo(Player pl, CallbackInfoReturnable<Boolean> cir){
        if (roundabout$getTrueInvisibility() > -1){
            if (pl != null && ((StandUser)pl).roundabout$getStandPowers() instanceof PowersAchtungBaby PA
                    && PA.invisibleVisionOn()){
                cir.setReturnValue(false);
            }
            return;
        }
        if (((Entity)(Object)this) instanceof LivingEntity LE
                && ((StandUser)LE).roundabout$getMetallicaInvisibility() > -1) {
            return;
        }
    }


    @Inject(method = "moveRelative", at = @At("HEAD"), cancellable = true)
    private void roundabout$moveRelative(float $$0, Vec3 $$1, CallbackInfo ci){

        if(((ILevelAccess)this.level()).roundabout$isFrictionPlundered(this.blockPosition()) ||
                ((ILevelAccess)this.level()).roundabout$isFrictionPlunderedEntity(((Entity)(Object)this))
        ){
            if (this.onGround() && ((Entity)(Object)this) instanceof LivingEntity LE) {
                if (!((StandUser)LE).roundabout$frictionSave().equals(Vec3.ZERO)) {
                    ci.cancel();
                }
            }
        }
    }
    @Inject(method = "walkingStepSound(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V", at = @At("HEAD"), cancellable = true)
    public void roundabout$walkingStepSound(BlockPos $$0, BlockState $$1, CallbackInfo ci){
        if(((ILevelAccess)this.level()).roundabout$isFrictionPlundered($$0) ||
                ((ILevelAccess)this.level()).roundabout$isFrictionPlunderedEntity(((Entity)(Object)this))){
            ci.cancel();
        } else if (((Entity)(Object)this) instanceof LivingEntity LE &&
                ((StandUser)LE).roundabout$getStandPowers() instanceof PowersWhiteAlbum PW
                && PW.hasSkatesActivated()){
            ci.cancel();
        }
    }

    @Inject(method = "getNameTagOffsetY", at = @At("HEAD"), cancellable = true)
    public void roundabout$getNameTagOffsetY(CallbackInfoReturnable<Float> cir){
        if (((Entity)(Object)this) instanceof Player PE){
            ItemStack stack = ((IPlayerEntity) PE).roundabout$getMaskSlot();
            if (stack !=null && !stack.isEmpty() && stack.getItem() instanceof MaskItem ME){

                VisageData vd = ME.visageData.generateVisageData(PE);
                cir.setReturnValue(this.getBbHeight() + vd.getNametagHeight());
            }
        }
    }
    @Inject(method = "turn", at = @At("HEAD"), cancellable = true)
    public void roundabout$Turn(double $$0, double $$1, CallbackInfo ci){
        Entity thisEnt = ((Entity) (Object) this);
        if (((TimeStop) thisEnt.level()).CanTimeStopEntity(((Entity) (Object) this))){
            ci.cancel();
        } else if (thisEnt instanceof Player PE){
            StandUser sus = ((StandUser)PE);
            StandPowers powers = sus.roundabout$getStandPowers();
            if (powers.isPiloting()){
                Entity pilot = powers.getPilotingStand();
                if (pilot != null){
                    pilot.turn($$0,$$1);
                    ci.cancel();
                }
            } else if (((IPowersPlayer) PE).rdbt$getPowers() instanceof SpinGeneralPowers spin && spin.isPilotingBall()) {
                SteelBallEntity ball = spin.getPilotedBall();
                if (ball != null) {
                    ball.turn($$0, $$1);
                    ci.cancel();
                }
            }
        }
    }


    @Shadow
    public Level level() {
        return null;
    }
    @Shadow
    @Final
    public boolean isRemoved() {
        return false;
    }
    @Inject(method = "changeDimension", at = @At(value = "HEAD"), cancellable = true)
    private void roundabout$changeDim(ServerLevel $$0, CallbackInfoReturnable<Boolean> ci) {
        if (((Entity)(Object)this) instanceof LivingEntity LE){
            if (this.level() instanceof ServerLevel && !this.isRemoved()) {
                if (((StandUser)this).roundabout$getStand() != null){
                    StandEntity stand = ((StandUser)this).roundabout$getStand();
                    if (!stand.getHeldItem().isEmpty()) {

                        if (stand.canAcquireHeldItem) {
                            double $$3 = stand.getEyeY() - 0.3F;
                            ItemEntity $$4 = new ItemEntity(this.level(), stand.getX(), $$3, stand.getZ(), stand.getHeldItem().copy());
                            $$4.setPickUpDelay(40);
                            $$4.setThrower(stand.getUUID());
                            stand.level().addFreshEntity($$4);
                            stand.setHeldItem(ItemStack.EMPTY);
                        }
                        if (!stand.getPassengers().isEmpty()){
                            stand.ejectPassengers();
                        }
                    }
                    if(stand instanceof ManhattanTransferEntity ME){
                        if(!ME.getHeldItemManhattan().isEmpty()){
                            ME.shootHattan();
                            ME.hasItem = false;
                            ME.setHeldItemManhattan(ItemStack.EMPTY);
                        }
                    }
                }
            }
        }
    }
    @Inject(method = "restoreFrom", at = @At(value = "TAIL"), cancellable = true)
    private void roundabout$restoreFrom (Entity $$0, CallbackInfo ci){
        if (((Entity) (Object) this) instanceof LivingEntity LE && $$0 instanceof LivingEntity LE2) {
        }
    }
    @Override
    public float roundabout$getPreTSTick() {
        return this.roundabout$PrevTick;
    }

    @Override
    public void roundabout$setPreTSTick(float frameTime) {
        roundabout$PrevTick = frameTime;
    }
    @Override
    public void roundabout$resetPreTSTick() {
        roundabout$PrevTick = 0;
    }

    @Override
    public float roundabout$getStepHeight() {
        return this.maxUpStep;
    }

    public  AABB rdbt$getPoseBox(Pose pose){
        return getBoundingBoxForPose(pose);
    }
    /**In a timestop, fire doesn't tick*/
    @Inject(method = "setRemainingFireTicks", at = @At("HEAD"), cancellable = true)
    protected void roundabout$SetFireTicks(int $$0, CallbackInfo ci){
        Entity entity = ((Entity)(Object) this);
        if (entity instanceof LivingEntity && !((TimeStop)entity.level()).getTimeStoppingEntities().isEmpty()
                && ((TimeStop)entity.level()).getTimeStoppingEntities().contains(entity)){
            ci.cancel();
        }
    }
    @Inject(method = "clearFire", at = @At("HEAD"), cancellable = true)
    protected void roundabout$ClearFire(CallbackInfo ci){
        Entity entity = ((Entity)(Object) this);
        if (entity instanceof LivingEntity && !((TimeStop)entity.level()).getTimeStoppingEntities().isEmpty()
                && ((TimeStop)entity.level()).getTimeStoppingEntities().contains(entity)){
            this.remainingFireTicks = 0;
        }
    }
    @Inject(method = "isControlledByLocalInstance", at = @At("HEAD"), cancellable = true)
    protected void roundabout$IsControlledByLocalInstance(CallbackInfoReturnable<Boolean> cir){
        Entity entity = ((Entity)(Object) this);
        if (entity instanceof Mob mob && FieldGravity.simulatesPhysics(mob)) {
            cir.setReturnValue(true);
            return;
        }
        if (entity instanceof LivingEntity LE && ((TimeStop)entity.level()).CanTimeStopEntity(entity)){
            cir.setReturnValue(this.isEffectiveAi());
        }
    }

    @Shadow
    public boolean isShiftKeyDown() {
        return false;
    }
    @Shadow
    public abstract void setShiftKeyDown(boolean bl);
    @Inject(method = "canRide", at = @At("HEAD"), cancellable = true)
    protected void roundabout$canRide(Entity $$0, CallbackInfoReturnable<Boolean> cir){
        if ($$0 instanceof StandEntity && (!(((Entity)(Object)this) instanceof LivingEntity) || ((TimeStop) ((Entity) (Object) this).level()).CanTimeStopEntity(((Entity) (Object) this)))){
            cir.setReturnValue(!this.isShiftKeyDown());
        }
    }
    @Inject(method = "startRiding(Lnet/minecraft/world/entity/Entity;Z)Z", at = @At("HEAD"), cancellable = true)
    protected void roundabout$startRiding(Entity $$0, boolean $$1, CallbackInfoReturnable<Boolean> cir){
        if (
                ((Entity)(Object)this) instanceof LivingEntity LE
                        && ((StandUser)LE).roundabout$getStand() != null
                        && ((StandUser)LE).roundabout$getStand() instanceof SilverChariotEntity silverChariotEntity
                        && silverChariotEntity.isSelfCarryModeActive()
                        && $$0 instanceof SilverChariotMountEntity scme
        ) {
            // cir.setReturnValue(true);
        } else if (((Entity)(Object)this) instanceof LivingEntity LE
                && ((StandUser)LE).roundabout$getStand() != null
                && ($$0.getRootVehicle().is(((StandUser)LE).roundabout$getStand()) || $$0.getRootVehicle().hasPassenger(((StandUser)LE).roundabout$getStand()))
                // && !($$0 instanceof SilverChariotMountEntity sc)
        ){
            cir.setReturnValue(false);
        }
    }


    @SuppressWarnings("deprecation")
    @Inject(method = "spawnSprintParticle()V", at = @At("HEAD"), cancellable = true)
    protected void roundabout$spawnSprintParticle(CallbackInfo ci){
        Entity thirs = ((Entity)(Object)this);
        if (PowerTypes.isExistentiallyElsewhere(thirs) &&
                !(level().isClientSide() && !PowerTypes.isErasingTime(thirs) &&
                        !PowerTypes.isInADifferentExistence(thirs, ClientUtil.getPlayer()))){
            ci.cancel();
            return;
        }
        if (thirs instanceof LivingEntity LE) {
            if (((StandUser) this).roundabout$getStandPowers().cancelSprintParticles()) {
                ci.cancel();
                return;
            }
            if(((StandUser)this).roundabout$getGrabberSabbath() != 0){
                ci.cancel();
                return;
            }
            if (thirs instanceof Player pl) {
                if (((IPowersPlayer) pl).rdbt$getPowers().cancelSprintParticles()) {
                    ci.cancel();
                    return;
                }
            }
        }
        BlockPos $$0 = getOnPosLegacy();
        BlockState $$1 = this.level().getBlockState($$0);
        if ($$1.getBlock() instanceof FogBlock){
            ci.cancel();
        }
    }
    @Inject(method = "playSwimSound", at = @At("HEAD"), cancellable = true, require = 0)
    private void rdbt$noSwimSound(float volume, CallbackInfo ci) {
        Entity thirs = ((Entity)(Object)this);
        if (PowerTypes.isErasingTime(thirs)){
            ci.cancel();
        }
    }
    @Inject(method = "isSteppingCarefully", at = @At("HEAD"), cancellable = true, require = 0)
    private void rdbt$isSteppingCarefully(CallbackInfoReturnable<Boolean> cir) {
        if (PowerTypes.isExistentiallyElsewhere((Entity)(Object)this) &&
                !PowerTypes.canInteractInExistence((Entity)(Object)this)) {
            cir.setReturnValue(true);
        }
    }
    @Inject(method = "waterSwimSound", at = @At("HEAD"), cancellable = true, require = 0)
    private void rdbt$waterSwimSound(CallbackInfo ci) {
        Entity thirs = ((Entity)(Object)this);
        if (PowerTypes.isErasingTime(thirs)){
            ci.cancel();
        }
    }
    @Inject(method = "doWaterSplashEffect", at = @At(value = "HEAD"), cancellable = true, require = 0)
    protected void roundabout$doWaterSplashEffect(CallbackInfo ci) {
        Entity thirs = ((Entity)(Object)this);
        if (PowerTypes.isExistentiallyElsewhere(thirs) &&
                !(level().isClientSide() && !PowerTypes.isErasingTime(thirs) &&
                        !PowerTypes.isInADifferentExistence(thirs, ClientUtil.getPlayer()))){
            ci.cancel();
        }
    }
    @Inject(method = "checkFallDamage", at = @At(value = "HEAD"), cancellable = true, require = 0)
    protected void roundabout$checkFallDamage(double $$0, boolean $$1, BlockState $$2, BlockPos $$3, CallbackInfo ci) {
        Entity thisEnt = ((Entity) (Object) this);
        if (PowerTypes.isExistentiallyElsewhere(thisEnt)){
            if (!PowerTypes.isErasingTime(thisEnt)) {
                    if ($$1) {
                        if (this.fallDistance > 0.0F) {
                            $$2.getBlock().fallOn(this.level(), $$2, $$3, thisEnt, this.fallDistance);
                            if (PowerTypes.canInteractInExistence((Entity) (Object) this)) {
                                this.level()
                                        .gameEvent(
                                                GameEvent.HIT_GROUND,
                                                this.position,
                                                GameEvent.Context.of(thisEnt, this.mainSupportingBlockPos.<BlockState>map($$0x -> this.level().getBlockState($$0x)).orElse($$2))
                                        );
                            }
                        }

                        this.resetFallDistance();
                    } else if ($$0 < 0.0) {
                        this.fallDistance -= (float) $$0;
                    }
            }
            ci.cancel();
        }
    }

        @Inject(method = "isIgnoringBlockTriggers", at = @At(value = "HEAD"), cancellable = true)
    protected void roundabout$isIgnoringBlockTriggers(CallbackInfoReturnable<Boolean> cir) {
        Entity thisEnt = ((Entity) (Object) this);
        if (PowerTypes.isExistentiallyElsewhere(thisEnt)){
            if (!PowerTypes.canInteractInExistence((Entity) (Object) this)) {
                cir.setReturnValue(true);
            }
        }
    }
    @Inject(method = "push(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"),cancellable = true)
    protected void roundabout$push(Entity entity, CallbackInfo ci) {
        if (PowerTypes.isInADifferentExistence(entity,(((Entity) (Object)this)))){
            ci.cancel();
            return;
        }
        Entity thisEnt = ((Entity) (Object) this);
        if (thisEnt instanceof LivingEntity lv){
            if (((StandUser)lv).roundabout$getStandPowers().onCollide(entity)){
                ci.cancel();
                return;
            }
        } if (entity instanceof LivingEntity lv){
            if (((StandUser)lv).roundabout$getStandPowers().onCollide(entity)){
                ci.cancel();
                return;
            }
        }
        if (entity instanceof LivingEntity le && ((StandUser) le).roundabout$getStandPowers().cancelCollision(((Entity)(Object)this))) {
            ci.cancel();
        }
    }

    @Shadow
    private Vec3 deltaMovement;

    @Shadow public abstract void moveTo(BlockPos $$0, float $$1, float $$2);

    @Shadow public abstract void moveTo(double $$0, double $$1, double $$2);

    @Shadow public abstract Vec3 getPosition(float $$0);

    @Shadow private Level level;
    @Unique
    private Vec3 roundabout$DeltaBuildupTS = new Vec3(0,0,0);

    @Unique
    public Vec3 roundabout$getRoundaboutDeltaBuildupTS(){
        return this.roundabout$DeltaBuildupTS;
    }

    @Unique
    public void roundabout$setRoundaboutDeltaBuildupTS(Vec3 vec3){
        if (vec3 != null) {
            this.roundabout$DeltaBuildupTS = vec3;
        }
    }
    @Inject(method = "setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V", at = @At("HEAD"), cancellable = true)
    protected void roundabout$SetDeltaMovement(Vec3 vec3, CallbackInfo ci){
        if (((TimeStop) ((Entity) (Object) this).level()).CanTimeStopEntity(((Entity) (Object) this))){
            if (vec3.distanceTo(new Vec3(0,0,0)) > (roundabout$DeltaBuildupTS.distanceTo(new Vec3(0,0,0)) - 0.35)) {
                this.roundabout$DeltaBuildupTS = vec3;
            }
            ci.cancel();
        }
    }

    @Unique
    public boolean roundabout$jamBreath = false;
    @Unique
    public void roundabout$setRoundaboutJamBreath(boolean roundaboutJamBreath){
        this.roundabout$jamBreath = roundaboutJamBreath;
    }
    @Unique
    public boolean roundabout$getRoundaboutJamBreath(){
        return this.roundabout$jamBreath;
    }

    @Inject(method = "setAirSupply", at = @At("HEAD"), cancellable = true)
    public void roundabout$SetAirSupply(int $$0, CallbackInfo ci) {
        if (roundabout$jamBreath){
            ci.cancel();
        }
    }



    @Shadow
    @Final
    public final float getEyeHeight() {
        return 0;
    }
    @Shadow
    public SoundSource getSoundSource() {
        return SoundSource.NEUTRAL;
    }

    @Shadow @javax.annotation.Nullable private Entity vehicle;

    @Shadow @Deprecated public abstract BlockPos getOnPosLegacy();

    @Shadow public abstract float getBbHeight();

    @Shadow public abstract boolean isEffectiveAi();

    @Shadow public abstract boolean onGround();

    @Shadow public abstract BlockPos blockPosition();

    @Shadow public int tickCount;


    @Shadow public abstract int getId();

    @Shadow @Final protected SynchedEntityData entityData;

    @Shadow public abstract SynchedEntityData getEntityData();

    @Shadow public abstract boolean isInLava();

    @Shadow private float maxUpStep;

    @Shadow
    public boolean hurtMarked;

    @Shadow
    public boolean hasImpulse;

    @Shadow
    protected abstract boolean getSharedFlag(int i);

    @Shadow
    public abstract void resetFallDistance();

    @Shadow
    public float fallDistance;

    @Shadow
    private Vec3 position;

    @Shadow
    public Optional<BlockPos> mainSupportingBlockPos;

    @Shadow
    protected abstract AABB getBoundingBoxForPose(Pose pose);

    @Shadow
    public abstract Vec3 position();

    @Shadow
    public abstract void discard();

    @Shadow
    protected int boardingCooldown;
    @Shadow
    protected Vec3 stuckSpeedMultiplier;
    @Unique
    private int rdbt$inForeignWorld = 0;
    @Unique
    private int rdbt$ticksUntilGone = 0;
    @Unique
    private byte rdbt$nativeTo = 0;
    @Unique
    private byte rdbt$originWorld = 0;

    @Override
    @Unique
    public int rdbt$getForeignWorldTicks(){
        return rdbt$inForeignWorld;
    }
    @Override
    @Unique
    public int rdbt$getTicksUntilGone(){
        return rdbt$ticksUntilGone;
    }
    @Override
    @Unique
    public void rdbt$setTicksUntilGone(int lol){
        rdbt$ticksUntilGone = lol;
    }
    @Override
    @Unique
    public byte rdbt$getNativeTo(){
        return rdbt$nativeTo;
    }
    @Override
    @Unique
    public void rdbt$setNativeTo(byte lol){
        rdbt$nativeTo = lol;
    }
    @Override
    @Unique
    public byte rdbt$getOriginWorld(){
        return rdbt$originWorld;
    }
    @Override
    @Unique
    public void rdbt$setOriginWorld(byte lol){
        rdbt$originWorld = lol;
    }

    @Unique
    private int rdbt$altCheckCooldown = 0;
    @Unique
    private int rdbt$delayTime = 0;

    @Unique
    public int rdbt$getAltCheckCooldown() {
        return rdbt$altCheckCooldown;
    }
    @Unique
    private Entity rdbt$nearAlt = null;

    @Unique
    @Override
    public Entity rdbt$getNearAlt(){
        return rdbt$nearAlt;
    }

    @Unique
    public void rdbt$setAltCheckCooldown(int ticks) {
        rdbt$altCheckCooldown = ticks;
    }
    @Unique
    public UUID rdbt$nativeCopy = null;

    @Unique
    public UUID rdbt$getNativeCopy(){
        return rdbt$nativeCopy;
    }
    @Unique
    public void rdbt$setNativeCopy(UUID uuidd){
        rdbt$nativeCopy = uuidd;
    }
    @Override
    @Unique
    public void rdbt$setForeignWorldTicks(int lol){
        rdbt$inForeignWorld = lol;
        if (((Entity)(Object)this) instanceof ServerPlayer player){
            S2CPacketUtil.sendGenericIntToClientPacket(player, PacketDataIndex.S2C_MERGE_TIME_INT,lol);
        }
    }
    private void rdbt$tickAltProximity() {
        if (!(level() instanceof ServerLevel sl)) {
            return;
        }

        Entity self = (Entity) (Object) this;

        // Only entities originating from another world
        if (PowerTypes.originatedFromOurWorld(self)) {
            rdbt$nearAlt = null;
            return;
        }

        // ------------------------------------------------
        // ALREADY TRACKING A PARALLEL ENTITY
        // ------------------------------------------------

        if (rdbt$nearAlt != null) {
            rdbt$delayTime++;
            Entity alt = rdbt$nearAlt;

            // Cheap checks only.
            // No entity hitbox query.
            if (!alt.isAlive()
                    || alt.level() != self.level()
                    || !MainUtil.canActuallyHitInvolved2(self,alt)
                    || PowerTypes.isInADifferentExistenceNoTE(self,alt)
                    || (alt instanceof LivingEntity lv && ((StandUser)lv).roundabout$getStandPowers() instanceof PowersD4C && !PowersD4C.debugCollision)
                    || self.distanceTo(alt) >= 9) {

                rdbt$nearAlt = null;

                // Don't immediately perform another expensive search.
                rdbt$altCheckCooldown = 40;
                return;
            }

            // They're still close enough.
                PowerTypes.tickIsNearAlt(self, alt,rdbt$delayTime);
            if (self.isAlive() && alt.isAlive()) {
                PowerTypes.tickIsNearAlt(alt, self,rdbt$delayTime);
            }
            return;
        }
        rdbt$delayTime = 0;
        // ------------------------------------------------
        // SEARCHING FOR A TARGET
        // ------------------------------------------------

        if (rdbt$altCheckCooldown > 0) {
            rdbt$altCheckCooldown--;
            return;
        }

        // 40-100 ticks = 2-5 seconds
        rdbt$altCheckCooldown =
                20 + (int)(Math.random() * 15);

        Entity alt = PowerTypes.findNearbyParallelCopy(self);

        if (alt != null && !PowerTypes.isInADifferentExistenceNoTE(self,alt)) {
            rdbt$nearAlt = alt;

            MainUtil.playSoundIfPossible(self,self.level(),null, self.blockPosition(),
                    ModSounds.D4C_FUSION_START_EVENT, SoundSource.PLAYERS, 3.0F, 1F+((float)(Math.random()*0.05F)));

            // Immediately run the effect rather than
            // waiting until the next tick.
            PowerTypes.tickIsNearAlt(self, alt,rdbt$delayTime);
            if (self.isAlive() && alt.isAlive()) {
                PowerTypes.tickIsNearAlt(alt, self,rdbt$delayTime);
            }
        }
    }


    @Override
    @Unique
    public void roundabout$universalTick(){
        roundabout$addSecondToQueue();
        roundabout$tickTrueInvisibility();
        roundabout$tickTrueInvisibilityManhattan();

        rdbt$tickAltProximity();

        if (!level().isClientSide() && !isRemoved()) {
            Entity thrs = ((Entity) (Object) this);
            byte world = PowerTypes.getPlaneOfExisting(thrs);
                if (!(thrs instanceof FollowingStandEntity fs && fs.getFollowing() != null)
                        && !(thrs instanceof StandEntity se && se.getUser() != null)) {
                    if (rdbt$nativeTo != 0 && rdbt$nativeTo == world){
                        rdbt$ticksUntilGone--;
                        if (rdbt$ticksUntilGone <= 0){
                            discard();
                        }
                    } else {
                        if (rdbt$nativeTo != 0) {
                            rdbt$nativeTo = 0;
                        }
                        if (world != 0) {
                            int existTime = PowerTypes.getForeignWorldMaxTime(world);
                            if (existTime != -1) {
                                int clmp = Mth.clamp(rdbt$inForeignWorld +
                                                PowersD4C.getDeductionTicks(thrs, position().distanceTo(
                                                        ((IGravityEntity) thrs).rdbt$getExistPlaneStartPoint())
                                                ),
                                        0, existTime);
                                rdbt$setForeignWorldTicks(clmp);
                                if (rdbt$inForeignWorld >= existTime) {
                                    if (PowerTypes.isInD4CWorld(thrs)) {
                                        if (!PowersD4C.ejectFromNearestEntity(thrs)) {
                                            if (!PowersD4C.ejectFromOGSpot(thrs)) {
                                            }
                                        }
                                    }
                                    PowerTypes.setPlaneOfExisting(thrs, (byte) 0);
                                }
                            }
                        } else {
                            if (rdbt$inForeignWorld != 0) {
                                rdbt$setForeignWorldTicks(0);
                            }
                        }
                    }
            }
        }
    }



    @Unique
    private int lastDay = -1;

    @Unique
    @Override
    public void roundabout$initialDayCheck(int day) {
        Entity self = (Entity)(Object)this;
        if (lastDay != day && SavedSecond.canTeleportTo(self.level(), self.getPosition(1), self)) {
            roundabout$setInitialDaySec();
            lastDay = day;
        }
    }

    @Inject(method = "tick", at = @At(value = "HEAD"))
    protected void roundabout$tickH(CallbackInfo ci) {
        roundabout$universalTick();
    }
    @Inject(method = "tick", at = @At(value = "TAIL"))
    protected void roundabout$tick(CallbackInfo ci) {
        roundabout$tickQVec();
    }
    @Inject(method = "playSound(Lnet/minecraft/sounds/SoundEvent;FF)V", at = @At(value = "HEAD"), cancellable = true)
    protected void roundabout$playSoundEnt(SoundEvent soundEvent, float f, float g,CallbackInfo ci) {
        Entity thrs = ((Entity) (Object)this);
        if(((ILevelAccess)this.level()).roundabout$isSoundPlunderedEntity(thrs)){
            SoftAndWetPlunderBubbleEntity sbpe = ((ILevelAccess)this.level()).roundabout$getSoundPlunderedBubbleEntity(((Entity) (Object)this));
            if (sbpe !=null) {
                sbpe.addPlunderBubbleSounds(soundEvent, this.getSoundSource(), f, g);
            }
            ci.cancel();
            return;
        }
        if (level().isClientSide()){
            if (PowerTypes.isInADifferentExistenceNoTE(thrs,ClientUtil.getPlayer())){
                ci.cancel();
                return;
            } else if (PowerTypes.isExistentiallyElsewhere(thrs)){
                ClientUtil.playSoundWithInfo(thrs.level(),
                        thrs.getX(),
                        thrs.getY(),
                        thrs.getZ(),
                        soundEvent,
                        this.getSoundSource(),
                        f,
                        g);
            }
        } else {
            if (PowerTypes.isExistentiallyElsewhere(thrs)){
                if (thrs.level() instanceof ServerLevel sl) {
                    if (soundEvent != null) {
                        ResourceLocation soundId = soundEvent.getLocation();
                        if (soundId != null) {
                            String str = this.getSoundSource().name();
                            if (str != null) {
                                for (ServerPlayer playerInList :
                                        sl.getServer().getPlayerList().getPlayers()) {

                                    double range = soundEvent.getRange(g);
                                    double rangeSqr = range * range;
                                    if (playerInList.distanceToSqr(thrs) > rangeSqr) {
                                        continue;
                                    }

                                    if (PowerTypes.isInADifferentExistenceNoTE(
                                            thrs,
                                            playerInList)) {
                                        continue;
                                    }

                                    S2CPacketUtil.sendSafeSound(
                                            playerInList,
                                            thrs.getX(),
                                            thrs.getY(),
                                            thrs.getZ(),
                                            soundId.toString(),
                                            str,
                                            f,
                                            g
                                    );
                                }
                            }
                        }
                    }
                }
                ci.cancel();
                return;
            }
        }
    }



    @Inject(method = "thunderHit", at = @At(value = "HEAD"), cancellable = true)
    protected void roundabout$thunderHit(CallbackInfo ci) {
        if (((Entity)(Object)this) instanceof Player PE){
            StandUser user = ((StandUser)PE);
            ItemStack stack = user.roundabout$getStandDisc();
            if (!stack.isEmpty() && stack.is(ModItems.STAND_DISC_THE_WORLD)){
                IPlayerEntity ipe = ((IPlayerEntity) PE);
                if (!ipe.roundabout$getUnlockedBonusSkin()){
                    ci.cancel();
                    if (!level.isClientSide()) {
                        ipe.roundabout$setUnlockedBonusSkin(true);
                        level().playSound(null, getX(), getY(),
                                getZ(), ModSounds.UNLOCK_SKIN_EVENT, this.getSoundSource(), 2.0F, 1.0F);
                        ((ServerLevel) this.level()).sendParticles(ParticleTypes.END_ROD, this.getX(),
                                this.getY()+this.getEyeHeight(), this.getZ(),
                                10, 0.5, 0.5, 0.5, 0.2);
                        user.roundabout$setStandSkin(TheWorldEntity.OVER_HEAVEN);
                        ((ServerPlayer) ipe).displayClientMessage(
                                Component.translatable("unlock_skin.roundabout.the_world.over_heaven"), true);
                        user.roundabout$summonStand(level, true, false);
                    }
                }
            }
        }
    }
    @Unique
    @Override
    public void roundabout$tickQVec(){
        if (!this.level.isClientSide()) {
            Vec3 vec = new Vec3(roundabout$qknockback2params.x, roundabout$qknockback2params.y, roundabout$qknockback2params.z);
            if (!vec.equals(Vec3.ZERO) && vec.distanceTo(Vec3.ZERO) > 5) {
                if (vec.distanceTo(this.getPosition(1)) < 50) {
                    if (((Entity) (Object) this) instanceof LivingEntity le) {
                        le.teleportTo(vec.x, vec.y, vec.z);
                    } else {
                        this.moveTo(vec.x, vec.y, vec.z);
                    }
                    roundabout$qknockback2params = Vec3.ZERO;
                }
            }
            Vec3 vecx = new Vec3(roundabout$qknockback.x, roundabout$qknockback.y, roundabout$qknockback.z);
            if (!vecx.equals(Vec3.ZERO)) {
                MainUtil.takeUnresistableKnockbackWithYBias2(((Entity) (Object) this), roundabout$qknockbackparams.x,
                        vecx.x,
                        vecx.y,
                        vecx.z,
                        (float) roundabout$qknockbackparams.y,
                        (float) roundabout$qknockbackparams.z
                        );
                roundabout$setQVec(Vec3.ZERO);
            }
        }
    }
    @Unique
    private Vec3 roundabout$qknockback = Vec3.ZERO;
    @Unique
    private Vec3 roundabout$qknockbackparams = Vec3.ZERO;
    @Unique
    private Vec3 roundabout$qknockback2params = Vec3.ZERO;
    @Unique
    @Override
    public void roundabout$setQVec(Vec3 ec){
        roundabout$qknockback = ec;
    }
    @Unique
    @Override
    public void roundabout$setQVecParams(Vec3 ec){
        roundabout$qknockbackparams = ec;
    }
    @Unique
    @Override
    public void roundabout$setQVec2Params(Vec3 ec){
        roundabout$qknockback2params = ec;
    }
    @Unique
    @Override
    public void roundabout$setDeltaMovementRaw(Vec3 ec){
        this.deltaMovement = ec;
    }



    @Inject(method = "move", at = @At("HEAD"), cancellable = true)
    private void roundabout$holdCMoonTarget(MoverType type, Vec3 movement, CallbackInfo ci) {
        if ((Object) this instanceof LivingEntity target && TrapHold.isHeld(target)) {
            target.setDeltaMovement(Vec3.ZERO);
            ci.cancel();
        }
    }
}
