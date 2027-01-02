package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.hud.SexBulletsHudManager;
import net.hydra.jojomod.entity.BalloonedBlockEntity;
import net.hydra.jojomod.entity.BlockD4CEntity;
import net.hydra.jojomod.entity.BlockWallEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.projectile.RoadRollerEntity;
import net.hydra.jojomod.entity.stand.CinderellaEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.stand.TwoHundredBalloonsEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.jumpingJackFlash.JJFFloatingBlocks;
import net.hydra.jojomod.item.FirearmItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.InflationUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.List;

import static net.hydra.jojomod.event.index.PowerIndex.*;

public class Powers200Balloons extends NewDashPreset {

    public Powers200Balloons(LivingEntity self) {
        super(self);
    }
    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new Powers200Balloons(entity);
    }
    @Override
    public StandEntity getNewStandEntity(){
        return ModEntities.TWO_HUNDRED_BALLOONS.create(this.getSelf().level());
    }
    @Override
    public void onStandSummon(boolean desummon) {
        super.onStandSummon(desummon);
    }
    @Override
    public List<Byte> getPosList(){
        List<Byte> $$1 = Lists.newArrayList();
        $$1.add((byte) 0);
        $$1.add((byte) 2);
        $$1.add((byte) 3);

        return $$1;
    }
    @Override
    /**Override to add disable config*/
    public boolean isStandEnabled(){
        return ClientNetworking.getAppropriateConfig().twoHundredBalloonsSettings.enableTwoHundredBalloons;
    }

    public static final byte
            GRAB_INFLATE_INCIPIT = 90;

    @Override
    public boolean isBrawling(){
        return getActivePower() == PowerIndex.POWER_3_SNEAK || getActivePower() == PowerIndex.POWER_1_SNEAK || getActivePower() == PowerIndex.POWER_1_BLOCK || getActivePower() == PowerIndex.POWER_3_BLOCK || grabbedVictim != null;
    }

    private LivingEntity grabbedVictim = null;
    public LivingEntity getGrabbedVictim(){
        return grabbedVictim;
    }

    public BlockPos inflateBlock = null;
    public BlockHitResult getGrabBlock(){

        Vec3 vec3d = this.getSelf().getEyePosition(0);
        Vec3 vec3d2 = this.getSelf().getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * 5, vec3d2.y * 5, vec3d2.z * 5);
        BlockHitResult blockHit = this.getSelf().level().clip(new ClipContext(vec3d, vec3d3,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));
        if (blockHit.getType() == HitResult.Type.BLOCK){
            return blockHit;
        }
        return null;
    }

    //INPUT AND S2C/C2S STUFF
    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_1_NORMAL -> {
                if(!onCooldown(PowerIndex.SKILL_1) && !isAttackIneptVisually(PowerIndex.SKILL_1, 1)) {
                    entitiesFloatUp();
                    this.tryPowerPacket(PowerIndex.POWER_1);
                    this.setCooldown(PowerIndex.SKILL_1, 10);
                }
            }

            case SKILL_1_CROUCH -> {
                if(!(onCooldown(PowerIndex.SKILL_1_SNEAK) || isAttackIneptVisually(PowerIndex.SKILL_1_SNEAK, 1))) {
                    this.tryPowerPacket(PowerIndex.POWER_1_SNEAK);
                    this.setCooldown(PowerIndex.SKILL_1_SNEAK, 200);
                }
            }

            case SKILL_2_NORMAL -> {
                if(isClient()){
                    if(getSelf() instanceof Player P){
                        boolean aimingWithGun = P.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof FirearmItem FI && FI.isGunUsableFor200Balloons(P)
                                || P.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof FirearmItem FL && FL.isGunUsableFor200Balloons(P);

                        Entity TE2 = getTargetEntity(self, 3F, 15);
                        boolean aimingEntity =  TE2 != null && TE2 instanceof LivingEntity LE && InflationUtil.getBalloonsLevel(LE) > 0;
                        boolean aimingBlock =  TE2 != null && TE2 instanceof BalloonedBlockEntity;

                        if(aimingWithGun){
                            if(!onCooldown(PowerIndex.SKILL_EXTRA_2) && !isAttackIneptVisually(SKILL_EXTRA_2, 2)) {
                                C2SPacketUtil.gunShotBalloon();
                                this.setCooldown(PowerIndex.SKILL_EXTRA_2, 20);
                            }
                        } else if (aimingEntity) {
                            if(!onCooldown(PowerIndex.SKILL_2_GUARD) && !isAttackIneptVisually(SKILL_2_GUARD, 2)) {
                            this.tryPowerPacket(PowerIndex.POWER_2);
                                this.setCooldown(SKILL_2_GUARD, 20);
                            }
                        } else if (aimingBlock) {
                            if(!onCooldown(SKILL_2_CROUCH_GUARD) && !isAttackIneptVisually(SKILL_2_CROUCH_GUARD, 2)) {
                                this.tryPowerPacket(POWER_2_SNEAK_EXTRA);
                                this.setCooldown(SKILL_2_CROUCH_GUARD, 20);
                            }
                        } else {
                           if(getGrabBlock() != null) {
                               tryBlockPosPowerPacket(POWER_2_EXTRA, getGrabBlock().getBlockPos());
                               this.tryPowerPacket(POWER_2_EXTRA);
                           }
                        }
                    }
                }
            }

            case SKILL_2_CROUCH -> {
                this.tryPowerPacket(POWER_2_SNEAK);
            }

            case SKILL_3_NORMAL-> {
                dash();
            }

            case SKILL_3_CROUCH-> {
                if(!onCooldown(PowerIndex.SKILL_3) && !isAttackIneptVisually(SKILL_3, 3)) {
                    this.tryPowerPacket(PowerIndex.POWER_3_SNEAK);
                    this.setCooldown(PowerIndex.SKILL_3, 150);
                }
            }

            case SKILL_4_NORMAL -> {
                if(!onCooldown(PowerIndex.SKILL_4) && !isAttackIneptVisually(SKILL_4, 4)) {
                    this.tryPowerPacket(PowerIndex.POWER_4);
                    this.setCooldown(PowerIndex.SKILL_4, 10);
                }
            }

            case SKILL_4_CROUCH -> {
                if(!onCooldown(PowerIndex.SKILL_4_SNEAK) && !isAttackIneptVisually(SKILL_4, 4)) {
                    this.tryPowerPacket(PowerIndex.POWER_4_SNEAK);
                    this.setCooldown(PowerIndex.SKILL_4_SNEAK, 10);
                }
            }
        }
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {

        switch (move){
            case PowerIndex.POWER_1 -> {
                entitiesFloatUp();
            }
            case PowerIndex.POWER_1_SNEAK -> {
                grabWindUp();
            }
            case PowerIndex.POWER_2 -> {
                pushBalloonEntities();
            }
            case POWER_2_EXTRA -> {
                createBalloon();
            }
            case POWER_2_SNEAK_EXTRA -> {
                pushBalloonBlocks();
            }
            case POWER_2_SNEAK -> {
                if(!isBrawling()) {
                    if (self instanceof ServerPlayer) {
                        //TODO: REMOVE THIS LATER
                        ((ServerPlayer) this.self).displayClientMessage
                                (Component.translatable("Dear fella, this move still isn't done. Please be patient :)")
                                        .withStyle(ChatFormatting.BLUE).withStyle(ChatFormatting.ITALIC), true);
                    }
                }
            }
            case PowerIndex.POWER_3_SNEAK -> {
                standPunchWindUp();
            }
            case PowerIndex.POWER_3_BLOCK -> {
                setAttackTimeDuring(0);
                setActivePower(PowerIndex.POWER_3_BLOCK);
            }
            case PowerIndex.POWER_4 -> {
                violentPopScan();
            }
            case PowerIndex.POWER_4_SNEAK -> {
                peacefulPopScan();
            }

        }
        return super.setPowerOther(move,lastMove);
    }

    @Override
    public void updateUniqueMoves() {
        if (this.getActivePower() == PowerIndex.POWER_1_SNEAK) {
            updateBalloonGrab();
        }
        if (this.getActivePower() == PowerIndex.POWER_3_SNEAK) {
            updateBalloonPunch();
        }
        if (this.getActivePower() == PowerIndex.POWER_3_BLOCK) {
            updateBalloonPunchFast();
        }
    }

    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime) {
            if (move == GRAB_INFLATE_INCIPIT) {
                Entity e = self.level().getEntity(chargeTime);
                if(e instanceof LivingEntity le) {
                   grabbedVictim = le;
                   setActivePower(PowerIndex.POWER_1_BLOCK);
                }
            }
        return super.tryIntPower(move,forced,chargeTime);
    }

    @Override
    public void updatePowerInt(byte move, int chargeTime) {
        if (move == GRAB_INFLATE_INCIPIT) {
            Entity e = self.level().getEntity(chargeTime);
            if(e instanceof LivingEntity le) {
                grabbedVictim = le;
                setActivePower(PowerIndex.POWER_1_BLOCK);
            }
        }
    }

    @Override
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos blockPos){
        if (move == POWER_2_EXTRA){
            this.inflateBlock = blockPos;
            return tryPower(move, forced);
        }
        return false;
    }

    //SKILL METHODS
    void grabWindUp(){
        this.setAttackTimeDuring(0);
        setActivePower(PowerIndex.POWER_1_SNEAK);
        playSoundIfPossible(self.level(),null,self.getOnPos(), ModSounds.STAND_BARRAGE_WINDUP_EVENT, SoundSource.PLAYERS, 1.0F, 1.5F);
        sendParticlesIfPossible(self.level(), ModParticles.MENACING,this.self.getX(),this.self.getY() + 1,this.self.getZ(),5,0.25,0.5,0.25,0);
    }
    void standPunchWindUp(){
        this.setAttackTimeDuring(0);
        setActivePower(PowerIndex.POWER_3_SNEAK);
        playSoundIfPossible(self.level(),null,self.getOnPos(), ModSounds.STAND_BARRAGE_WINDUP_EVENT, SoundSource.PLAYERS, 1.0F, 1.5F);
        sendParticlesIfPossible(self.level(),ModParticles.MENACING,this.self.getX(),this.self.getY() + 1,this.self.getZ(),5,0.25,0.5,0.25,0);
    }

    void updateBalloonGrab(){
        if (!this.self.level().isClientSide()) {
            if (getAttackTimeDuring() == 40) {
                Direction gravityDirection = GravityAPI.getGravityDirection(self);
                Entity TE2 = getTargetEntity(self, 1.5F, 5);
                if (TE2 != null && TE2 instanceof LivingEntity LE2 && gravityDirection == Direction.DOWN) {
                    grabbedVictim = LE2;
                    tryIntPower(GRAB_INFLATE_INCIPIT, true, LE2.getId());
                    tryIntPowerPacket(GRAB_INFLATE_INCIPIT, LE2.getId());
                    if(this.getSelf() instanceof Player P){
                        S2CPacketUtil.sendIntPowerDataPacket(P, Powers200Balloons.GRAB_INFLATE_INCIPIT, LE2.getId());
                    }
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BLACK_SABBATH_GRAB_EVENT, SoundSource.PLAYERS, 1F, (float) (0.95f + Math.random() * 0.1f));
                } else {
                    if (getPlayerPos2() != PlayerPosIndex.GUARD) {
                        setPlayerPos2(PlayerPosIndex.GUARD);
                    }
                    setActivePower(PowerIndex.NONE);
                }
                this.setAttackTimeDuring(-3);
            } else if (getAttackTimeDuring() < 40){
                if (getPlayerPos2() != PlayerPosIndex.GUARD) {
                    setPlayerPos2(PlayerPosIndex.GUARD);
                }
            }
        }
    }
    private void updateBalloonPunch(){
        if (!this.self.level().isClientSide()) {
            if (getAttackTimeDuring() == 30) {
                Entity TE2 = getTargetEntity(self, 2.5F, 5);
                self.swing(InteractionHand.MAIN_HAND, true);
                if (TE2 != null) {
                    InflationUtil.addBalloon(TE2, 19);
                    DamageSource source = ModDamageTypes.of(self.level(), ModDamageTypes.STAND, self);
                    int damage = TE2 instanceof Player || MainUtil.isBossMob(TE2) ? 2 : 4;
                    TE2.hurt(source, damage);
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), getBrawlPunchSound(), SoundSource.PLAYERS, 1F, (float) (0.95f + Math.random() * 0.1f));
                }
            } else if (getAttackTimeDuring() == 40){
                setActivePower(PowerIndex.NONE);
                this.setAttackTimeDuring(-3);
            }
        }
    }
    private void updateBalloonPunchFast(){
        if (!this.self.level().isClientSide()) {
            if(getAttackTimeDuring() == 1) {
                Entity TE2 = getTargetEntity(self, 2.5F, 5);
                self.swing(InteractionHand.MAIN_HAND, true);
                if (TE2 != null) {
                    if((TE2 instanceof Player P && !P.getItemInHand(InteractionHand.MAIN_HAND).isEmpty()) || TE2 instanceof Mob m && !m.getItemInHand(InteractionHand.MAIN_HAND).isEmpty()) {
                        if (self instanceof ServerPlayer) {
                            //TODO: REMOVE THIS LATER
                            ((ServerPlayer) this.self).displayClientMessage
                                    (Component.translatable("Dear fella, this aspect of the quick punch move isn't done. Please be patient :)")
                                            .withStyle(ChatFormatting.DARK_PURPLE).withStyle(ChatFormatting.ITALIC), true);
                        }
                    } else {
                        InflationUtil.addBalloon(TE2, 11);
                        DamageSource source = ModDamageTypes.of(self.level(), ModDamageTypes.STAND, self);
                        TE2.hurt(source, 0);
                    }
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), getBrawlPunchSound(), SoundSource.PLAYERS, 1F, (float) (0.95f + Math.random() * 0.1f));
                }
            } else if (getAttackTimeDuring() >= 10) {
                setActivePower(PowerIndex.NONE);
                this.setAttackTimeDuring(-3);
            }
        }
    }

    private void createBalloon(){

        if(self instanceof ServerPlayer){
            //TODO: REMOVE THIS LATER
            ((ServerPlayer) this.self).displayClientMessage
                    (Component.translatable("Dear fella, this move still isn't done. Please be patient :)")
                            .withStyle(ChatFormatting.LIGHT_PURPLE).withStyle(ChatFormatting.ITALIC), true);
            return;
        }

        BlockState state = this.getSelf().level().getBlockState(this.inflateBlock);
            if (MainUtil.canBalloonBlock(self, inflateBlock)) {
                if (this.getSelf().level().getBlockEntity(this.inflateBlock) == null) {
                    if ((this.getSelf() instanceof ServerPlayer PE &&
                            this.getSelf().level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)
                            && this.getSelf().level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING_OBTAINMENT)
                            && !(PE).blockActionRestricted(PE.level(), this.inflateBlock, PE.gameMode.getGameModeForPlayer()))
                            && PE.level().mayInteract(PE, this.inflateBlock)) {

                        this.getSelf().level().destroyBlock(this.inflateBlock, false, this.getSelf());
                        BalloonedBlockEntity balloon = new BalloonedBlockEntity(
                                this.self.level(),
                                inflateBlock.getCenter().x(),
                                inflateBlock.getY(),
                                inflateBlock.getCenter().z(),
                                state
                        );
                        balloon.setOwner(this.getSelf());
                        if(!isClient()) {
                            self.level().addFreshEntity(balloon);
                        }
                    }
            }
        }
    }

    private void pushBalloonEntities(){
        Entity TE2 = getTargetEntity(self, 3F, 15);
        if(TE2 != null) {
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.LASSO_EVENT, SoundSource.PLAYERS, 1F, (float) (1.5f + Math.random() * 0.05f));
            Vec3 vec3 = self.getEyePosition().subtract(TE2.position()).normalize().scale(-1.25);
            TE2.setDeltaMovement(vec3.x / 1.2f, vec3.y - 0.5, vec3.z / 1.2f);
        }
    }

    private void pushBalloonBlocks(){
        Entity TE2 = getTargetEntity(self, 3F, 5);
        if(TE2 != null && TE2 instanceof BalloonedBlockEntity BE) {
            if(BE.getFloatin() != 0){
                BE.setFloatin(0);
            }
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.LASSO_EVENT, SoundSource.PLAYERS, 1F, (float) (1.5f + Math.random() * 0.05f));
            Vec3 vec3 = self.getEyePosition().subtract(TE2.position()).normalize().scale(-1.25);
            TE2.setDeltaMovement(vec3.x / 3f, ((vec3.y) / 3f) + 0.25f, vec3.z / 3f);
        }
    }

    private void entitiesFloatUp(){
        List<LivingEntity> lvent = self.level().getEntitiesOfClass(LivingEntity.class, self.getBoundingBox().inflate(20), (livingEntity) -> {
            return true;
        });
        if(lvent.isEmpty()){
            return;
        } else {
            for (LivingEntity value : lvent) {
                if (value.is(self)) {
                    continue;
                }
                if (InflationUtil.getBalloonsLevel(value) > 0) {
                    ((StandUser)value).roundabout$setBalloonFloating(true);
                }
            }
        }
    }
    private void violentPopScan(){
            List<LivingEntity> lvent = self.level().getEntitiesOfClass(LivingEntity.class, self.getBoundingBox().inflate(20), (livingEntity) -> {
                return true;
            });
            if(lvent.isEmpty()){
                return;
            } else {
                for (LivingEntity value : lvent) {
                    if (value.is(self)) {
                        continue;
                    }
                    if (InflationUtil.getBalloonsLevel(value) > 0) {
                        InflationUtil.popBalloon(value, self);
                    }
                }
            }
    }

    private void peacefulPopScan(){
            List<LivingEntity> lvent = self.level().getEntitiesOfClass(LivingEntity.class, self.getBoundingBox().inflate(20), (livingEntity) -> {
                return true;
            });
        List<BalloonedBlockEntity> balloon = self.level().getEntitiesOfClass(BalloonedBlockEntity.class, self.getBoundingBox().inflate(20), (livingEntity) -> {
            return true;
        });
        if(lvent.isEmpty() && balloon.isEmpty()){
            return;
        } else {
            for (LivingEntity value : lvent) {
                if (value.is(self)) {
                    continue;
                }
                if (InflationUtil.getBalloonsLevel(value) > 0) {
                    InflationUtil.resetBalloon(value);
                }
            }
            for (BalloonedBlockEntity value : balloon) {
                //value.setFallin(true);
                if(!isClient()) {
                    value.discardAndCreateBlock();
                    value.discard();
                }
            }
        }
    }

    //INTERCEPT PROJECTILES WHILE PROTECTED
    @Override
    public boolean dealWithProjectile(Entity ent, HitResult res) {
        if (!ent.level().isClientSide()) {
            if(this.self instanceof ServerPlayer PE) {
                return getActivePower() == PowerIndex.POWER_1_SNEAK;
            }
        }
        return false;
    }

    //LEFT CLICKING WHILE SNEAK+C ing
    @Override
    public boolean interceptAttack(){
        return getActivePower() == PowerIndex.POWER_1_SNEAK || getActivePower() == PowerIndex.POWER_3_SNEAK || getActivePower() == PowerIndex.POWER_3_BLOCK;
    }

    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (keyIsDown) {
            if(getActivePower() == PowerIndex.POWER_3_SNEAK){
                this.tryPowerPacket(PowerIndex.POWER_3_BLOCK);
                setActivePower(PowerIndex.POWER_3_BLOCK);
                setAttackTimeDuring(0);
            }
        }
    }

    //TICK FUNCTIONS, LEAVE ONLY THOSE BELOW, PUT THE SINGULAR METHODS ABOVE
    @Override
    public void tickMobAI(LivingEntity attackTarget){
        if(attackPassiveProgress < 10 && ((StandUser)self).roundabout$getActive()){
            attackPassiveProgress++;
        } else if (!((StandUser)self).roundabout$getActive()) {
            attackPassiveProgress = 0;
        }
    }

    int chokeTicks = 60;
    public void tickPower() {
        super.tickPower();
        if(attackPassiveProgress < 10 && ((StandUser)self).roundabout$getActive()){
            attackPassiveProgress++;
        } else if (!((StandUser)self).roundabout$getActive() && PowerTypes.hasStandActive(self)) {
            attackPassiveProgress = 0;
        }

        if(grabbedVictim != null){
            if(getPlayerPos2() != PlayerPosIndex.CLUTCH_DASH_BALLOONS){
                setPlayerPos2(PlayerPosIndex.CLUTCH_DASH_BALLOONS);
            }

            if(!self.level().isClientSide) {
                ((StandUser) grabbedVictim).roundabout$setRestrainedTicks(10);
                setDazedTrue(grabbedVictim, (byte) 10);
            }
            grabbedVictim.setDeltaMovement(0, grabbedVictim.getDeltaMovement().y, 0);
            if(chokeTicks % 20 == 0){
                InflationUtil.addBalloon(grabbedVictim, 19);
            }

            float distanceToVictim = self.distanceTo(grabbedVictim);
            if(grabbedVictim.isDeadOrDying() || distanceToVictim > 2 || grabbedVictim.isRemoved() || !grabbedVictim.isAlive() || chokeTicks <= 0){
                grabbedVictim = null;
            }
            chokeTicks--;
        } else {
            chokeTicks = 60;
            if(getPlayerPos2() == PlayerPosIndex.CLUTCH_DASH_BALLOONS){
                setPlayerPos2(PlayerPosIndex.NONE);
                setActivePower(PowerIndex.NONE);
                this.setAttackTimeDuring(-3);
            }
        }
        travelAhead(Entity::setPos);
    }
    public final Vec3 getLookAngleChest(float $$0, Entity selfie) {
        Direction gravityDirection = GravityAPI.getGravityDirection(selfie);

        if(gravityDirection != Direction.DOWN ){
            Vec2 vecGravity = RotationUtil.rotPlayerToWorld(selfie.getYRot(), selfie.getXRot(), gravityDirection);
            return ((StandUser) selfie).roundabout$calculateViewVectorButICanUseIt(0, vecGravity.x);
        } else {
            return ((StandUser)selfie).roundabout$calculateViewVectorButICanUseIt(0, selfie.getYRot());
        }
    }

    public void travelAhead(Entity.MoveFunction positionUpdater) {
        if (this.grabbedVictim != null) {
                Direction gravityDirection = GravityAPI.getGravityDirection(self);
                if(gravityDirection == Direction.DOWN) {
                    Vec3 lvec =  this.getLookAngleChest(self.getYRot(), self);
                    Position pn = self.getEyePosition().add(lvec.scale(0.6F));
                    float y = grabbedVictim.getBbHeight() < 1.2f ? (float) self.getY() + 1f : (float) self.getY();
                    grabbedVictim.setYRot(self.getYRot() + 180);
                    positionUpdater.accept(grabbedVictim, pn.x(), y, pn.z());
                }
        }
    }

    public void travelAheadSGrabbedRender(float render, Player se, Entity allayVex){
        if (allayVex != null){
            allayVex.setDeltaMovement(0, 0, 0);
            Vec3 lvec =  this.getLookAngleChest(se.getYRot(), se);
            Position pn = se.getEyePosition().add(lvec.scale(0.6F));

            float y = allayVex.getBbHeight() < 1.2f ? (float) self.getY() + 1f : (float) self.getY();
            if (self.level().isClientSide()) {
                allayVex.absMoveTo(pn.x(), y, pn.z());
            } else {
                allayVex.setPos(pn.x(), y, pn.z());
            }

            if (self.level().isClientSide()) {
                allayVex.setYRot(se.getYHeadRot() % 360 - 180);
                allayVex.setXRot(se.getXRot());
                allayVex.setYBodyRot(se.getYHeadRot() % 360 - 180);
                allayVex.setYHeadRot(se.getYHeadRot() % 360 - 180);
            } else {
                allayVex.setYRot(se.getYHeadRot() % 360 - 180);
                allayVex.setXRot(se.getXRot());
                allayVex.setYBodyRot(se.getYHeadRot() % 360 - 180);
                allayVex.setYHeadRot(se.getYHeadRot() % 360 - 180);
            }
        }
    }

    public int attackPassiveProgress = 0;
    public void resetAttackPassiveBar(){
        attackPassiveProgress = 0;
    }

    //SOME MODIFIERS
    @Override
    public float inputSpeedModifiers(float basis){
        if(getActivePower() == PowerIndex.POWER_3_SNEAK || getActivePower() == PowerIndex.POWER_1_SNEAK){
            basis *= 0.45f;
            return super.inputSpeedModifiers(basis);
        } else if (grabbedVictim != null){
            basis *= 0.0f;
            return super.inputSpeedModifiers(basis);
        }
        return super.inputSpeedModifiers(basis);
    }
    @Override
    public boolean cancelJump(){
        if(getActivePower() == PowerIndex.POWER_3_SNEAK || getActivePower() == PowerIndex.POWER_1_SNEAK
                || (grabbedVictim != null)){
            return true;
        }
        return super.cancelJump();
    }

    //ATTACK HUD
    @Override
    public void renderAttackHud(GuiGraphics context, Player playerEntity,
                                int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                float flashAlpha, float otherFlashAlpha) {
        boolean standOn = PowerTypes.hasStandActive(playerEntity);
        int j = scaledHeight / 2 - 7 - 4;
        int k = scaledWidth / 2 - 8;
        byte active = this.getActivePower();
        int rangeJ = j + 3;

        boolean standOnAndBarUsable = PowerTypes.hasStandActive(playerEntity) &&
                !(((StandUser)playerEntity).roundabout$isSealed()
                        || !(((StandUser)playerEntity).roundabout$getActive()) || isBrawling());

        if(attackPassiveProgress < 10 && standOnAndBarUsable) {
            context.blit(StandIcons.JOJO_ICONS_3, k + 3, rangeJ + 22, 185, 21, 10, 4);
            context.blit(StandIcons.JOJO_ICONS_3, k + 3, rangeJ + 22, 185, 26, attackPassiveProgress, 4);
        }

        if(getActivePower() == PowerIndex.POWER_1_SNEAK){
            Direction gravityDirection = GravityAPI.getGravityDirection(self);

            float attackTimeFinal =  (float) this.getAttackTimeDuring() / 40;
            Entity TE = getTargetEntity(playerEntity, 1.425f, 5);
            int progress = Math.round(attackTimeFinal * 15);

            int barTexture = TE != null && gravityDirection == Direction.DOWN ? 68 : 30;
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, progress, 6);
        } else if (getActivePower() == PowerIndex.POWER_3_SNEAK){
            if(getAttackTimeDuring() < 30) {
                Direction gravityDirection = GravityAPI.getGravityDirection(self);
                float attackTimeFinal = (float) this.getAttackTimeDuring() / 30;
                Entity TE = getTargetEntity(playerEntity, 2.5f, 5);
                int progress = Math.round(attackTimeFinal * 15);

                int barTexture = TE != null && gravityDirection == Direction.DOWN ? 68 : 30;
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, barTexture, progress, 6);
            }
        }

        super.renderAttackHud(context, playerEntity, scaledWidth, scaledHeight, ticks, vehicleHeartCount, flashAlpha, otherFlashAlpha);
    }

        @Override
        public boolean isAttackIneptVisually(byte activeP, int slot) {
            Direction gravityDirection = GravityAPI.getGravityDirection(self);
            if(grabbedVictim != null || isBrawling()){
                return true;
            }
            boolean temp = getSelf() instanceof Player P && ((P.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof FirearmItem FI && FI.isGunUsableFor200Balloons(P))
                    || P.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof FirearmItem FL && FL.isGunUsableFor200Balloons(P));
            if(slot == 2 && !temp){
                Entity TE2 = getTargetEntity(self, 3F, 15);
                boolean aimingEntity =  TE2 != null && TE2 instanceof LivingEntity LE && InflationUtil.getBalloonsLevel(LE) > 0 || TE2 != null && TE2 instanceof BalloonedBlockEntity;
                if(!aimingEntity) {
                    return true;
                }
            }
            return super.isAttackIneptVisually(activeP, slot);
        }

    //ICONS, SKINS AND SUMMON SOUND BETTER REMAIN DOWN HERE
    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        if(isHoldingSneak()){
            setSkillIcon(context, x, y, 1, StandIcons.OASIS_BRAWL_MODE_ON, PowerIndex.SKILL_1_SNEAK);

            setSkillIcon(context, x, y, 2, StandIcons.KING_CRIMSON_ITEM_GRAB, PowerIndex.SKILL_2_SNEAK);

            setSkillIcon(context, x, y, 3, StandIcons.WHITE_PUNCH, PowerIndex.SKILL_3);

            setSkillIcon(context, x, y, 4, StandIcons.KILLER_QUEEN_BOMB_DEFUSE, PowerIndex.SKILL_4_SNEAK);
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.GREEN_DAY_MOLD_LEAP, PowerIndex.SKILL_1);

            if(getSelf() instanceof Player P){
                if((P.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof FirearmItem FI && FI.isGunUsableFor200Balloons(P))
                        || P.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof FirearmItem FL && FL.isGunUsableFor200Balloons(P)){
                    setSkillIcon(context, x, y, 2, StandIcons.MANHATTAN_DAMAGE_BOOST, PowerIndex.SKILL_EXTRA_2);
                } else {
                    Entity TE2 = getTargetEntity(self, 3F, 15);
                    if(TE2 != null) {
                        if (TE2 instanceof LivingEntity LE) {
                            setSkillIcon(context, x, y, 2, StandIcons.JUSTICE_FOG_CHAIN, PowerIndex.SKILL_2_GUARD);
                        } else if (TE2 instanceof BalloonedBlockEntity) {
                            setSkillIcon(context, x, y, 2, StandIcons.INVIS_BLOCK, PowerIndex.SKILL_2_CROUCH_GUARD);
                        }
                    } else {
                        setSkillIcon(context, x, y, 2, StandIcons.SPIN_AIR_DISTORTION, PowerIndex.SKILL_2);
                    }
                }
            }

            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);

            setSkillIcon(context, x, y, 4, StandIcons.KILLER_QUEEN_BOMB_DETONATE, PowerIndex.SKILL_4);
        }
    }
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 118, 0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypass));
        return $$1;
    }


    @Override
    public List<Byte> getSkinList() {
        List<Byte> $$1 = Lists.newArrayList();
        $$1.add(TwoHundredBalloonsEntity.MANGA);
        $$1.add(TwoHundredBalloonsEntity.YELLOW);
        $$1.add(TwoHundredBalloonsEntity.GREEN);
        $$1.add(TwoHundredBalloonsEntity.BLUE);
       // $$1.add(TwoHundredBalloonsEntity.WHITE);
        $$1.add(TwoHundredBalloonsEntity.CHERRY);
       // $$1.add(TwoHundredBalloonsEntity.TOMATO);
        $$1.add(TwoHundredBalloonsEntity.WATERMENLON);
       // $$1.add(TwoHundredBalloonsEntity.NOON);
        $$1.add(TwoHundredBalloonsEntity.LUFTBALLONS);
        $$1.add(TwoHundredBalloonsEntity.NERD);
        return $$1;
    }
    @Override
    public Component getSkinName(byte skinId) {
        return getSkinNameT(skinId);
    }
    public static Component getSkinNameT(byte skinId){
        if (skinId == TwoHundredBalloonsEntity.MANGA) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.manga");
        } if (skinId == TwoHundredBalloonsEntity.WHITE) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.white");
        } if (skinId == TwoHundredBalloonsEntity.CHERRY) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.cherry");
        } if (skinId == TwoHundredBalloonsEntity.TOMATO) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.tomato");
        } if (skinId == TwoHundredBalloonsEntity.WATERMENLON) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.watermelon");
        } if (skinId == TwoHundredBalloonsEntity.NOON) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.noon");
        } if (skinId == TwoHundredBalloonsEntity.LUFTBALLONS) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.luftballons");
        } if (skinId == TwoHundredBalloonsEntity.NERD) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.nerd");
        } if (skinId == TwoHundredBalloonsEntity.BLUE) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.blue");
        } if (skinId == TwoHundredBalloonsEntity.YELLOW) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.sand");
        } if (skinId == TwoHundredBalloonsEntity.GREEN) {
            return Component.translatable("skins.roundabout.two_hundred_balloons.green");
        }
        return Component.translatable("skins.roundabout.two_hundred_balloons.manga");
    }


    @Override
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }
    public SoundEvent getSoundFromByte(byte soundChoice){
        byte bt = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (soundChoice == SoundIndex.SUMMON_SOUND) {
            return ModSounds.SUMMON_CALIFORNIA_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }


    //REMOVE WHEN THE STAND IS DONE
    @Override
    public boolean isWip() {return true;}
    @Override
    public Component ifWipListDevStatus() {return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.LIGHT_PURPLE);}
    @Override
    public Component ifWipListDev() {return Component.literal(  "14Kacper").withStyle(ChatFormatting.DARK_PURPLE);}
}

