package net.hydra.jojomod.fates.powers;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IAccessKeyMapping;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.D4CCloneEntity;
import net.hydra.jojomod.entity.projectile.KnifeEntity;
import net.hydra.jojomod.entity.projectile.RoundaboutBulletEntity;
import net.hydra.jojomod.entity.projectile.ThrownObjectEntity;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.item.HarpoonItem;
import net.hydra.jojomod.item.KnifeItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.TWAndSPSharedPowers;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.hydra.jojomod.event.powers.whitesnake.disc.DiscItemData;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;
import org.joml.Vector3d;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class AbilityScapeBasis {
    /**Note that self refers to the entity with the power*/
    public final LivingEntity self;

    public AbilityScapeBasis(LivingEntity self) {
        this.self = self;
    }

    // -----------------------------------------------------------------------------------------
    // UNDERSTANDING THE MAIN VARIABLES
    // -----------------------------------------------------------------------------------------

    /**The time that passed since using the last attack. It counts up, so that a visual meter can display cooldowns.
     * It is also used to */
    public int attackTime = -1;

    /**The time within an attack. This matters, because if you desummon a stand the attack time doesnt reset */
    public int attackTimeDuring = -1;

    /**The time until the generic ability cooldown passes.
     This exists so you have downtime that non-stand users can get it and attack you during.*/
    public int attackTimeMax = -1;

    /**The id of the move being used. Ex: 1 = punch*/
    public byte activePower = 0;

    /**The phase of the move being used, primarily to keep track of which punch you are on in a punch string.*/
    public byte activePowerPhase = 0;

    /**This is when the punch combo goes on cooldown. Default is 3 hit combo.*/
    public final byte activePowerPhaseMax = 3;

    /**This variable exists so that a client can begin displaying your attack hud info without ticking through it.
     * Basically, stand attacks are clientside, but they need the server's confirmation to kickstart so you
     * can't hit targets in frozen tps*/
    public boolean kickStarted = true;

    /**This plays automatically when a power is changed on the server to sync it with the client*/
    public void kickStartClient(){
        this.kickStarted = true;
    }


    /**Stand Damage Dropoff**/
//    public int sdd = 0;
//    public int sddTime = 0;
//    public void addSdd(){
//        sdd++;
//    }public void maintainSdd(){
//        sddTime = 20;
//    }

    /**An easy way to replace the EXP bar with a stand bar, see the function below this one*/
    public boolean replaceHudActively(){
        return false;
    }
    /**If the above function is set to true, this will be the code called instead of the exp bar one. Make
     * a call to another class so too much client code doesn't unnecessarily exist in the standpowers class.*/
    public void getReplacementHUD(GuiGraphics context, Player cameraPlayer, int screenWidth, int screenHeight, int x,
                                  boolean removeNum){
    }


    /**If the cooldown slot is to be controlled by the server, return true. Consider using this if
     * bad TPS makes a stand ability actually overpowered for the client to handle the recharging of.*/
    public boolean isServerControlledCooldown(byte num){
        return false;
    }
    /**If you stand still enough, abilities recharge faster. But this could be overpowered for some abilties, so
     * use discretion and override this to return false on abilities where this might be op.*/
    public boolean canUseStillStandingRecharge(byte bt){
        if (isServerControlledCooldown(bt)){
            return false;
        }
        return true;
    }

    public void onHitGuard(float amt, DamageSource sauce){

    }

    /**Similar to the above function, but prevents the additional velocity carried over from
     * sprint jumping if made to return true, override and call super*/
    public boolean cancelSprintJump(){
        return this.isGuarding() || getActivePower() == PowerIndex.BARRAGE_CHARGE ||
                getActivePower() == PowerIndex.BARRAGE;
    }
    public boolean cancelSprintParticles(){
        return false;
    }
    /**Cancel all sprinting*/
    public boolean cancelSprint(){
        return false;
    }
    /**Cancel death, make sure to set player health if you do this*/
    public boolean cheatDeath(DamageSource dsource){
        return false;
    }
    /**Cancel all jumping*/
    public boolean cancelJump(){
        return false;
    }

    public float getStepHeightAddon(){
        return 0;
    }
    public void onDeath(Entity entity, DamageSource source){

    }
    public void onKill(Entity target, DamageSource source){

    }

    /**For enhancement stands that adjust your normal player attack speed*/
    public float getBonusAttackSpeed() {
        return 1F;
    }
    /**For enhancement stands that adjust your normal player mining speed*/
    public float getBonusPassiveMiningSpeed(){
        return 1F;
    }

    /** Make a stand ability cancel you using items */
    public boolean cancelItemUse() {
        if (self.hasEffect(ModEffects.IMPRINTING)){
            return true;
        }
        return false;
    }

    public boolean isBarrageCharging(){
        return (this.activePower == PowerIndex.BARRAGE_CHARGE);
    }
    public boolean isBarrageAttacking(){
        return this.activePower == PowerIndex.BARRAGE;
    }

    public boolean getReducedDamage(Entity entity){
        return (entity instanceof Player || entity instanceof StandEntity ||
                (entity instanceof CloneEntity && !(entity instanceof D4CCloneEntity)) ||
                ((entity instanceof LivingEntity LE && !((StandUser)LE).roundabout$getStandDisc().isEmpty()) &&
                        ClientNetworking.getAppropriateConfig().generalStandUserMobSettings.standUserMobsTakePlayerDamageMultipliers)
        );
    }

    /// for collision changing and such
    public boolean changingEntityDimensions(Pose pose) { return false; }

    /// is called when the variable up there returns true, Override it to return a static EntityDimension
    public EntityDimensions getEntityDimensions(Pose pose) {return null; }

    public boolean isInAttackString(){
        int attackTimeMax = getStandUserSelf().roundabout$getAttackTimeMax();
        if (attackTimeMax > 0) {
            float attackTime = getStandUserSelf().roundabout$getAttackTime();
            float finalATime = attackTime / attackTimeMax;
            if (finalATime < 1) {
                return true;
            }
        }
        return false;
    }

    public boolean preventItemUsage(){
        return false;
    }

    public void hitParticles(Entity entity){
        Vec3 vec = getRandPos(entity);
        sendParticlesIfPossible(self.level(),
                getImpactParticle(),
                vec.x,vec.y,vec.z,
                1, 0.0, 0.0, 0.0, 1);
    }
    public Vec3 getRandPos(Entity ent){
        Vec3 funnyVec = new Vec3(0,(ent.getBbHeight()*0.65),0);
        Direction gd = ((IGravityEntity)ent).roundabout$getGravityDirection();
        if (gd != Direction.DOWN){
            funnyVec = RotationUtil.vecPlayerToWorld(funnyVec,gd);
        }
        return new Vec3(
                ent.getRandomX(1)+funnyVec.x,
                getRandomY(ent,0.33)+funnyVec.y,
                ent.getRandomZ(1)+funnyVec.z
        );
    }

    public double getRandomY(Entity ent, double $$0) {
        return ent.getY((2.0 * Math.random() - 1.0) * $$0);
    }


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
        return punchpart;
    }

    public SoundEvent getBarrageChargeSound(){
        return ModSounds.STAND_BARRAGE_WINDUP_EVENT;
    }
    public void playBarrageChargeSound(){
        if (!this.self.level().isClientSide()) {
            SoundEvent barrageChargeSound = this.getBarrageChargeSound();
            if (barrageChargeSound != null) {
                playSoundsIfNearby(SoundIndex.BARRAGE_CHARGE_SOUND, 27, false);
            }
        }
    }
    public void hitParticlesCenter(Entity entity){
        Vec3 funnyVec = new Vec3(0,(entity.getBbHeight()*0.65),0);
        Direction gd = ((IGravityEntity)entity).roundabout$getGravityDirection();
        if (gd != Direction.DOWN){
            funnyVec = RotationUtil.vecPlayerToWorld(funnyVec,gd);
        }
        sendParticlesIfPossible(self.level(),
                getImpactParticle(),
                entity.getX()+funnyVec.x,entity.getY()+funnyVec.y,entity.getZ()+funnyVec.z,
                1, 0.0, 0.0, 0.0, 1);
    }

    public boolean bigJumpBlocker(){
        return getStandUserSelf().roundabout$isGuarding();
    }

    /**If your character is in a position to change abilities. By default, you are locked into clashing while clashing
     * unless you forfeit the clash by desummoning your stand*/
    public boolean canChangePower(int move, boolean forced){
        if ((this.activePower == PowerIndex.NONE || forced) &&
                (!this.isDazed(this.self))) {
            return true;
        }
        return false;
    }


    public boolean forceCrit(){
        return false;
    }

    public boolean upAi(LivingEntity attackTarget){
        if (this.getSelf() instanceof Creeper){
            return false;
        } else return attackTarget != null && ((StandUser) attackTarget).roundabout$hasAStand() &&
                !((StandUser)attackTarget).roundabout$getStandPowers().isSecondaryStand();
    }


    public void clearStuff(int move, boolean forced){

        if (this.isBarraging()  && (move != PowerIndex.BARRAGE && move != PowerIndex.BARRAGE_CLASH
                && move != PowerIndex.BARRAGE_CHARGE && move != PowerIndex.GUARD) && this.attackTimeDuring  > -1){
            this.stopSoundsIfNearby(SoundIndex.BARRAGE_SOUND_GROUP, 100,false);
        }
    }

    /** Tries to use an ability of your stand. If forced is true, the ability comes out no matter what.**/
    /** There is no reason for the function to be a boolean, that goes unused, so gradually we can convert this to
     * a void function*/
    public void tryPower(int move){
        tryPower(move,true);
    }
    public boolean tryPower(int move, boolean forced){


        clearStuff(move,forced);

        if (canChangePower(move, forced)) {
            if (move == PowerIndex.NONE) {
                this.setPowerNone();
            } else if (move == PowerIndex.MOVEMENT) {
                this.setPowerMovement(move);
            } else {
                this.setPowerOther(move,this.getActivePower());
            }
        }
        return false;
    }



    /**How far do the basic attacks of your stand travel if it is a humanoid stand and overrides the above?
     * (default is 5, 3 minecraft block range +2 meters extra from stand)*/
    public float getReach(){
        return 5;
    }

    /**Override this to set the special move*/
    public boolean setPowerOther(int move, int lastMove) {
        return false;
    }
    public void setPowerBarrage() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE);
        this.setAttackTimeMax(this.getBarrageRecoilTime());
        this.setActivePowerPhase(this.getActivePowerPhaseMax());
        playBarrageCrySound();
        if (getPlayerPos2() != PlayerPosIndex.BARRAGE) {
            setPlayerPos2(PlayerPosIndex.BARRAGE);
        }
    }

    public boolean setPowerBarrageCharge() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE_CHARGE);
        playBarrageChargeSound();
        if (getPlayerPos2() != PlayerPosIndex.BARRAGE_CHARGE) {
            setPlayerPos2(PlayerPosIndex.BARRAGE_CHARGE);
        }
        return true;
    }
    public void updateMovesFromPacket(byte activePower){
        if (activePower == PowerIndex.BARRAGE){
            this.setActivePowerPhase(this.activePowerPhaseMax);
        }
    }
    /**Sets your active power to nothing*/
    public boolean setPowerNone(){
        this.attackTimeDuring = -1;
        this.setActivePower(PowerIndex.NONE);
        return true;
    }


    //Punch Mode Animations
    public static final byte
            PUNCH_LEFT = 30,
            PUNCH_RIGHT = 31,
            GUARD = 32,
            VAULT = 33,
            MINING = 34,
            MELT_DODGE_ANIM = 35,
            SWITCH_INTO_BODY = 36,
            HEEL_RAISE = 37;

    public float guardMod(){
        return 0.2f;
    }
    /**Stand related things that slow you down or speed you up, override and call super to make
     * any stand ability slow you down*/
    public float inputSpeedModifiers(float basis){
        if (isBrawling()){
            StandUser standUser = ((StandUser) this.getSelf());
            if (isGuarding() && this.getSelf().getVehicle() == null) {
                basis*=guardMod();
            } else if (this.isBarrageAttacking() || standUser.roundabout$isClashing()) {
                basis*=0.2f;
            } else if (this.isBarrageCharging()) {
                basis*=0.3f;
            }
        }
        return basis;
    }

    public boolean tryPosPower(int move, boolean forced, Vec3 pos){
        tryPower(move, forced);
        /*Return false in an override if you don't want to sync cooldowns, if for example you want a simple data update*/
        return true;
    }
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos blockPos){
        tryPower(move, forced);
        /*Return false in an override if you don't want to sync cooldowns, if for example you want a simple data update*/
        return true;
    }
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos blockPos, BlockHitResult blockhit){
        tryPower(move, forced);
        /*Return false in an override if you don't want to sync cooldowns, if for example you want a simple data update*/
        return true;
    }

    public int storedInt = 0;
    public boolean tryIntPower(int move, boolean forced, int chargeTime){
        if (this.canChangePower(move, forced)) {
            if (move == PowerIndex.MOVEMENT) {
                this.storedInt = chargeTime;
            }
        }
        if (!self.level().isClientSide()) {
            if (move == PowerIndex.ATTACK) {
                attackTargetId = chargeTime;
            }
        }
        tryPower(move, forced);
        /*Return false in an override if you don't want to sync cooldowns, if for example you want a simple data update*/
        return true;
    }
    public boolean tryTripleIntPower(int move, boolean forced, int chargeTime, int move2, int move3){
        tryPower(move, forced);
        /*Return false in an override if you don't want to sync cooldowns, if for example you want a simple data update*/
        return true;
    }

    public void tryPowerPacket(byte packet){
        if (this.self.level().isClientSide()) {
            C2SPacketUtil.tryPowerPacket(packet);
        }
    }
    public void tryIntPowerPacket(byte packet, int integer){
        if (this.self.level().isClientSide()) {
            C2SPacketUtil.tryIntPowerPacket(packet,integer);
        }
    }
    public void tryTripleIntPacket(byte packet, int in1, int in2, int in3){
        if (this.self.level().isClientSide()) {
            C2SPacketUtil.tryTripleIntPacket(packet, in1, in2, in3);
        }
    }
    public void tryBlockPosPowerPacket(byte packet, BlockPos pos){
        if (this.self.level().isClientSide()) {
            C2SPacketUtil.tryBlockPosPowerPacket(packet, pos);
        }
    }
    public void tryBlockPosPowerPacket(byte packet, BlockPos pos, HitResult hitResult){
        if (this.self.level().isClientSide()) {
            C2SPacketUtil.tryBlockPosPowerPacket(packet, pos, hitResult);
        }
    }
    public void tryPosPowerPacket(byte packet, Vec3 pos){
        if (this.self.level().isClientSide()) {
            C2SPacketUtil.tryPosPowerPacket(packet, pos);
        }
    }
    /**This is different than int power packet only by virtue of what functions it passes through, and is useful
     * for calling something even if you are in a barrage clash or other conditions would otherwise interrupt your
     * packet. Very niche, but it exists, and isn't always used in essential ways*/
    public void tryIntToServerPacket(byte packet, int integer){
        if (this.self.level().isClientSide()) {
            C2SPacketUtil.intToServerPacket(packet,integer);
        }
    }


    public Vec3 savedPos;

    /**The most basic getters and setters*/
    public StandUser getStandUserSelf(){
        return ((StandUser)this.self);
    }

    public int getAttackTime(){
        return this.attackTime;
    }
    public int getAttackTimeDuring(){
        return this.attackTimeDuring;
    }
    public void onEnderPearlThrow(){
    }
    public void onEnderPearlLand(){
        xTryPower(PowerIndex.NONE,true);
    }
    public void onSpinAttackStart(){
    }
    public byte getActivePower(){
        return this.activePower;
    }
    public byte getActivePowerPhase(){
        return this.activePowerPhase;
    }
    public byte getActivePowerPhaseMax(){
        return this.activePowerPhaseMax;
    }

    public void setAttackTime(int attackTime){
        this.attackTime = attackTime;
    }
    public void setAttackTimeDuring(int attackTimeDuring){
        this.attackTimeDuring = attackTimeDuring;
    }
    public void setAttackTimeMax(int attackTimeMax){
        this.attackTimeMax = attackTimeMax;
    }
    public int getAttackTimeMax(){
        return this.attackTimeMax;
    }

    public void setActivePower(byte activeMove){
        this.activePower = activeMove;
    }
    public void setActivePowerPhase(byte activePowerPhase){
        this.activePowerPhase = activePowerPhase;
    }



    public void tryPowerStuff(){
        syncActivePower();
        if (this.self.level().isClientSide) {
            kickStarted = false;
        }
    }



    public void retractHands(){
    }
    public boolean hasHandsOut(){
        return false;
    }
    public boolean hasHandsOutRendering(){
        return false;
    }

    public void xTryPower(byte index, boolean forced){
        tryPower(index, forced);
        tryPowerStuff();
    }

    /**Stuff that happens every tick while possessing the stand in general.
     * Remember to call the super when you override or some things might not function properly*/
    public void tickPower(){
        if (this.getSelf().isAlive() && !this.getSelf().isRemoved()) {
            if (impactSlowdown >= -1){
                impactSlowdown--;
            }
            if (impactBrace) {
                if (PowerTypes.hasStandActive(self)) {
                    if (this.getSelf().onGround()) {
                        impactBrace = false;
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.FALL_BRACE_FINISH, true);
                        if (this.getSelf().level().isClientSide && this.isPacketPlayer()) {
                            tryPowerPacket(PowerIndex.FALL_BRACE_FINISH);
                        }
                    } else if (this.getSelf().isInWater() || this.getSelf().hasEffect(MobEffects.LEVITATION)) {
                        impactSlowdown = -1;
                        impactBrace = false;
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                        if (this.getSelf().level().isClientSide && this.isPacketPlayer()) {
                            tryPowerPacket(PowerIndex.NONE);
                        }
                    } else {
                        if (impactAirTime > -1) {
                            impactAirTime--;
                        }
                        impactSlowdown = 15;
                        if (impactAirTime > -1 || this.getSelf().tickCount % 2 == 0) {
                            this.getSelf().fallDistance -= 1;
                            if (this.getSelf().fallDistance < 0) {
                                this.getSelf().fallDistance = 0;
                            }
                        }
                    }
                } else {
                    impactSlowdown = -1;
                    impactBrace = false;
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    if (this.getSelf().level().isClientSide && this.isPacketPlayer()) {
                        tryPowerPacket(PowerIndex.NONE);
                    }
                }
            }
        }
        baseTickPower();

        if (activePower == PowerIndex.NONE && attackTime > -1  && !kickStarted &&
        self.level().isClientSide()){
            kickStarted = true;
        }

        tickInfiniteSpin();
    }


    /**This function ensures the client sending attack packets is ONLY the player using the attack, prevents double attacking*/
    public boolean isPacketPlayer(){
        if (this.self.level().isClientSide) {
            Minecraft mc = Minecraft.getInstance();
            return mc.player != null && mc.player.getId() == this.self.getId();
        }
        return false;
    }

    /**This is called fourth by the server, it sends a packet to cancel the sound.*/
    public final void stopSoundsIfNearby(byte soundNumber, double range, boolean onSelf) {
        if (!this.self.level().isClientSide) {
            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            Vec3 userLocation = new Vec3(this.self.getX(),  this.self.getY(), this.self.getZ());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }

                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (blockPos.closerToCenterThan(userLocation, range)) {
                    if (!onSelf){
                        S2CPacketUtil.sendCancelSoundPacket(serverPlayerEntity,this.self.getId(),soundNumber);
                    } else {
                        S2CPacketUtil.sendCancelSoundPacket(serverPlayerEntity,serverPlayerEntity.getId(),soundNumber);
                    }
                }
            }
        }
    }

    /**The Sound Event to cancel when your barrage is canceled*/


    public final void playSoundsIfNearby(byte soundNo, double range, boolean onSelf, boolean isVoice) {
        if (isVoice && this.getSelf() instanceof Player PE &&
                ((IPlayerEntity) PE).roundabout$getMaskInventory().getItem(1).is(ModItems.BLANK_MASK)) {
            return;
        }
        if (!this.self.level().isClientSide) {
            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            LivingEntity soundEmitter = getSoundEmitter(soundNo, onSelf);
            Vec3 userLocation = soundEmitter.position();
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }
                if (!onSelf && PowerTypes.isErasingTime(self) && self.getId() != serverPlayerEntity.getId()){
                    continue;
                }

                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (blockPos.closerToCenterThan(userLocation, range)) {
                    if (onSelf) {
                        S2CPacketUtil.sendPlaySoundPacket(serverPlayerEntity, serverPlayerEntity.getId(), soundNo);
                    } else if (soundEmitter != self) {
                        SoundEvent sound = getSoundFromByte(soundNo);
                        if (sound != null) {
                            serverPlayerEntity.connection.send(new ClientboundSoundPacket(Holder.direct(sound),
                                    SoundSource.NEUTRAL, userLocation.x, userLocation.y, userLocation.z,
                                    getSoundVolumeFromByte(soundNo), getSoundPitchFromByte(soundNo),
                                    serverWorld.random.nextLong()));
                        }
                    } else {
                        S2CPacketUtil.sendPlaySoundPacket(serverPlayerEntity, soundEmitter.getId(), soundNo);
                    }
                }
            }
        }
    }

    protected LivingEntity getSoundEmitter(byte soundNo, boolean onSelf) {
        return self;
    }

    public SoundEvent getSoundFromByte(byte soundNo) {
        return null;
    }

    public float getSoundVolumeFromByte(byte soundNo) {
        return 1.0F;
    }

    public float getSoundPitchFromByte(byte soundNo) {
        return 1.0F;
    }
    /**The Sound Event to cancel when your barrage is canceled*/

    public final void sendIntPacketIfNearby(byte context, int value, double range) {
        if (!this.self.level().isClientSide) {

            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            Vec3 userLocation = new Vec3(this.self.getX(),  this.self.getY(), this.self.getZ());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }

                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (blockPos.closerToCenterThan(userLocation, range) && !((StandUser)serverPlayerEntity).roundabout$getStandDisc().isEmpty()) {
                    S2CPacketUtil.sendGenericIntToClientPacket(serverPlayerEntity, context, value);
                }
            }
        }
    }


    public final void sendDoubleIntPacketIfNearby(byte context, int value, int value2, double range) {
        sendDoubleIntPacketIfNearby(context,value,value2,range,true);
    }
    public final void sendDoubleIntPacketIfNearby(byte context, int value, int value2, double range,boolean standUsersOnly) {
        if (!this.self.level().isClientSide) {

            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            Vec3 userLocation = new Vec3(this.self.getX(),  this.self.getY(), this.self.getZ());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }

                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (blockPos.closerToCenterThan(userLocation, range)) {
                    if (!((StandUser)serverPlayerEntity).roundabout$getStandDisc().isEmpty() || !standUsersOnly) {
                        S2CPacketUtil.sendGenericIntIntToClientPacket(serverPlayerEntity, context, value, value2);
                    }
                }
            }
        }
    }

    public final void playStandUserOnlySoundsIfNearby(byte soundNo, double range, boolean onSelf, boolean isVoice) {
        if (isVoice && this.getSelf() instanceof Player PE &&
                ((IPlayerEntity)PE).roundabout$getMaskInventory().getItem(1).is(ModItems.BLANK_MASK)){
            return;
        }
        if (!this.self.level().isClientSide) {
            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            Vec3 userLocation = new Vec3(this.self.getX(),  this.self.getY(), this.self.getZ());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }
                if (!onSelf && PowerTypes.isErasingTime(self) && self.getId() != serverPlayerEntity.getId()){
                    continue;
                }
                BlockPos blockPos = serverPlayerEntity.blockPosition();
                if (blockPos.closerToCenterThan(userLocation, range) && !((StandUser)serverPlayerEntity).roundabout$getStandDisc().isEmpty()) {
                    if (onSelf) {
                        S2CPacketUtil.sendPlaySoundPacket(serverPlayerEntity, serverPlayerEntity.getId(), soundNo);
                    } else {
                        S2CPacketUtil.sendPlaySoundPacket(serverPlayerEntity, this.self.getId(), soundNo);
                    }
                }
            }
        }
    }

    public final void playSoundsIfNearby(byte soundNo, double range, boolean onSelf) {
        playSoundsIfNearby(soundNo,range,onSelf,false);
    }
    /**This is called first by the server, it chooses the sfx and sends packets to nearby players*/
    public void playBarrageCrySound(){
        if (!this.self.level().isClientSide()) {
            byte barrageCrySound = this.chooseBarrageSound();
            if (barrageCrySound != SoundIndex.NO_SOUND) {
                playStandUserOnlySoundsIfNearby(barrageCrySound, 27, false,true);
            }
        }
    }

    /**Override this function for alternate rush noises*/
    public byte chooseBarrageSound(){
        return 0;
    }
    public void syncActivePower(){
        if (!this.self.level().isClientSide && this.self instanceof ServerPlayer SP){
            S2CPacketUtil.sendActivePowerPacket(SP,activePower);
        }
    }


    //Renders fists
    public boolean isBrawling(){
        return false;
    }

    public void baseTickStand(){

    }
    public void baseTickPower(){
        if (this.self.isAlive() && !this.self.isRemoved()) {
            if (this.self.level().isClientSide){
                if (!this.kickStarted && this.getAttackTimeDuring() <= -1){
                    this.kickStarted = true;
                }
            }
            if (!this.self.level().isClientSide || kickStarted) {
                if (this.attackTimeDuring != -1) {
                    this.attackTimeDuring++;
                    if (this.attackTimeDuring == -1) {
                        xTryPower(PowerIndex.NONE,true);
                    } else {
                        if (!this.isAttackInept(this.activePower)) {
                            if (this.activePower == PowerIndex.ATTACK) {
                                this.updateAttack();
                            } else {
                                this.updateUniqueMoves();
                            }
                        } else {
                            resetAttackState();
                        }
                    }
                }
                this.attackTime++;
                if (this.attackTime > this.attackTimeMax) {
                    if (activePowerPhase != 0){
                        if (this.self.level().isClientSide()){
                            C2SPacketUtil.trySingleBytePacket(PacketDataIndex.FIX_COOLDOWN_FOR_SERVER);
                        }
                        this.setActivePowerPhase((byte) 0);
                    }
                }
            }

            if (this.interruptCD > 0) {
                this.interruptCD--;
            }
            this.tickDash();
        }
        if (this.self.level().isClientSide) {
            tickSounds();
        }
        if (this.scopeLevel != 0 && !this.canScope()){
            setScopeLevel(0);
            this.scopeTime = -1;
        }
    }
    /**plays every tick that the active power is set to X move, the unique moves lets you do your own packets,
     * see examples*/
    public void updateUniqueMoves(){
    }

    /**same as above but for the standard attack packet*/
    public void updateAttack() {
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring > this.attackTimeMax) {
                this.attackTime = -1;
                this.attackTimeMax = 0;
                ((StandUser) self).roundabout$tryPower(PowerIndex.NONE, true);
            }
        }
    }

    /**Override this if you want to add or remove conditions that prevent moves from updating and shut
     * them down*/
    public boolean isAttackInept(byte activeP){
        return this.self.isUsingItem() || this.isDazed(this.self) || (((TimeStop)this.getSelf().level()).CanTimeStopEntity(this.getSelf()));
    }

    /**If doing something like eating, cancels attack state*/
    public void resetAttackState(){
        if (shouldReset(this.getActivePower())){
            this.interruptCD = 3;
            
            xTryPower(PowerIndex.NONE,true);
        }
    }

    /**If eating or using items in general shouldn't cancel certain abilties, put them as exceptions here*/
    public boolean shouldReset(byte activeP){
        return (this.self.isUsingItem() &&
                !(this.isDazed(this.self) || (((TimeStop)this.getSelf().level()).CanTimeStopEntity(this.getSelf())))
                || this.getStandUserSelf().roundabout$isPossessed()
        );
    }
    public int interruptCD = 0;
    public boolean getInterruptCD(){
        return this.interruptCD <= 0;
    }
    public void setInterruptCD(int interruptCD){
        this.interruptCD = interruptCD;
    }



    public static final byte
            NONE = 0;

    /**Sound updates that play every tick*/
    public void tickSounds(){
        if (this.self.level().isClientSide) {
            ((StandUserClient) this.self).roundabout$clientPlaySound();
            ((StandUserClient) this.self).roundabout$clientSoundCancel();
        }
    }

    public float zoomMod(){
        return 1;
    }

    /**Does your stand let you zoom in a lot? Override this if it does*/
    public boolean canScope(){
        return false;
    }
    public int scopeTime = -1;
    public int scopeLevel = 0;
    public void setScopeLevel(int level){
        if (scopeLevel <= 0 && level > 0){
            if (this.getSelf().level().isClientSide()){
                C2SPacketUtil.trySingleBytePacket(PacketDataIndex.SINGLE_BYTE_SCOPE);
            }
        } else if (scopeLevel > 0 && level <= 0){
            if (this.getSelf().level().isClientSide()){
                C2SPacketUtil.trySingleBytePacket(PacketDataIndex.SINGLE_BYTE_SCOPE_OFF);
            }
        }
        scopeLevel=level;
    }




    // -----------------------------------------------------------------------------------------
    // UI/CLIENT, + SKIN FUNCTIONS TO OVERRIDE
    // Be conscious of where you use client functions and arguments since this class can't accidentally
    // call client functions on a server without crashing
    // -----------------------------------------------------------------------------------------
    /**Override this to render stand icons, see examples from other stands*/
    public void renderIcons(GuiGraphics context, int x, int y) {
    }

    /**Use this to draw HUD elements, it is primarily for the middle HUD (attack cooldown bar that is
     * blue, white, and orange), see punchingstand for examples*/
    public void renderAttackHud(GuiGraphics context,  Player playerEntity,
                                int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                float flashAlpha, float otherFlashAlpha){
    }
    public boolean renderAttackHud2(GuiGraphics context,  Player playerEntity,
                                int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                float flashAlpha, float otherFlashAlpha){
        return false;
    }

    /**A basic function called to draw stand icons*/
    public void setSkillIcon(GuiGraphics context, int x, int y, int slot, ResourceLocation rl, byte CDI){
        setSkillIcon(context,x,y,slot,rl,CDI,false);
    }


    public ResourceLocation getIconYes(int slot){
        return StandIcons.SQUARE_ICON;
    }

    public static final int squareHeight = 24;
    public static final int squareWidth = 24;
    protected static final int keyBindsSheetCanvas = 256;

    public void setSkillIcon(GuiGraphics context, int x, int y, int slot, ResourceLocation rl, byte CDI, boolean locked){
        setSkillIconFinal(context,x,y,slot,rl,CDI,locked,0,0);
    }
    public void setSkillIconFinal(GuiGraphics context, int x, int y, int slot, ResourceLocation rl, byte CDI, boolean locked,
                             int charge, int maxCharge){
        RenderSystem.enableBlend();
        context.setColor(1f, 1f, 1f, 1f);
        CooldownInstance cd = null;
        if (CDI >= 0 && !getPowerCooldowns().isEmpty() && getPowerCooldowns().size() >= CDI){
            cd = getPowerCooldowns().get(CDI);
        }
        x += slot * 25;
        y-=1;

        int buttonType = -1;

        if (locked){
            RenderSystem.enableBlend();
            context.blit(StandIcons.LOCKED_SQUARE_ICON,x-3,y-3,0, 0, squareWidth, squareHeight, squareWidth, squareHeight);
        } else {
            RenderSystem.enableBlend();
            context.blit(getIconYes(slot),x-3,y-3,0, 0, squareWidth, squareHeight, squareWidth, squareHeight);

            Font renderer = Minecraft.getInstance().font;
            KeyMapping key = null;

            switch (slot) {
                case 1 -> { key = KeyInputRegistry.abilityOneKey; }
                case 2 -> { key = KeyInputRegistry.abilityTwoKey; }
                case 3 -> { key = KeyInputRegistry.abilityThreeKey; }
                case 4 -> { key = KeyInputRegistry.abilityFourKey; }
            }


            if (key != null) {
                Component specialKey = key.getTranslatedKeyMessage();
                specialKey = fixKey(specialKey);
                if (ConfigManager.getClientConfig().useOldKeybindIndicatorv2) {
                    context.drawString(renderer, specialKey, x-1, y+11, 0xffffff, true);
                } else {

                    int keyValue = ((IAccessKeyMapping)key).roundabout$getKeyMapKey();
                    if (keyValue == 0) { buttonType = 2; } // left click
                    else if (keyValue == 2) { buttonType = 3; } // middle click
                    else if (keyValue == 1) { buttonType = 4; } // right click
                    else if (keyValue >= 3 && keyValue <= 12) {
                        buttonType = 7 + (keyValue - 3); // mouse buttons icons
                    }
                    else if (keyValue >= 290 && keyValue <= 314) {
                        buttonType = 20 + (keyValue - 290); // f1 - f25 keys
                    }
                    else if (keyValue == 264) { buttonType = 34;} // down
                    else if (keyValue == 263) { buttonType = 35;} // left
                    else if (keyValue == 262) { buttonType = 33;} // right
                    else if (keyValue == 265) { buttonType = 32;} // up
                    else if (keyValue == 340) { buttonType = 45;} // left shift
                    else if (keyValue == 344) { buttonType = 46;} // right shift
                    else if (keyValue == 342 || keyValue == 346) { buttonType = 47;} // left and right alt
                    else if (keyValue == 341 || keyValue == 345) { buttonType = 48;} // left and right control
                    else if (keyValue == 280) { buttonType = 49;} // CAPSLOCK
                    else if (keyValue == 32) { buttonType = 50; } // space
                    else if (keyValue == 268) { buttonType = 51; } // last train home
                    else if (keyValue == 269) { buttonType = 52; } // the END
                    else if (keyValue == 266) { buttonType = 53; } // page up
                    else if (keyValue == 267) { buttonType = 54; } // page down
                    else if (keyValue == 260) { buttonType = 55; } // insert good joke here
                    else if (keyValue == 259) { buttonType = 56; } // backspace
                    else {

                        buttonType = specialKey.getString().length() > 1 ? 1 : 0;
                        int textX = x + squareWidth / 2 + ConfigManager.getClientConfig().abilityKeybindIconHudX;

                        int textY = y + ConfigManager.getClientConfig().abilityKeybindIconHudY;

                        context.drawCenteredString(renderer, specialKey, textX, textY + 4, 0x000000);
                        context.drawCenteredString(renderer, specialKey, textX, textY + 3, 0xffffff);
                    }
                }
            }

        }


        if ((cd != null && (cd.time >= 0)) || isAttackIneptVisually(CDI,slot)){
            RenderSystem.enableBlend();
            context.setColor(0.62f, 0.62f, 0.62f, 0.8f);
            context.blit(rl, x, y, 0, 0, 18, 18, 18, 18);
            if ((cd != null && (cd.time >= 0))) {
                float blit = (20*(1-((float) (1+cd.time) /(1+cd.maxTime))));
                int b = (int) Math.round(blit);
                RenderSystem.enableBlend();
                context.setColor(1f, 1f, 1f, 1f);

                ResourceLocation COOLDOWN_TEX = StandIcons.COOLDOWN_ICON;

                if (cd.isFrozen())
                    COOLDOWN_TEX = StandIcons.FROZEN_COOLDOWN_ICON;

                context.blit(COOLDOWN_TEX, x - 1, y - 1 + b, 0, b, 20, 20-b, 20, 20);
                int num = ((int)(Math.floor((double) cd.time /20)+1));
                int offset = x+3;
                if (num <=9){
                    offset = x+7;
                }
                //If 100 or more seconds long shift to the left
                if (num >= 100){
                    offset = offset-3;
                }

                if (!cd.isFrozen())
                    context.drawString(Minecraft.getInstance().font, ""+num,offset,y,0xffffff,true);

            }
            context.setColor(1f, 1f, 1f, 0.9f);
            drawBeforeButtons(context,x,y,slot,rl,CDI,locked,charge,maxCharge);
            if (!ConfigManager.getClientConfig().useOldKeybindIndicatorv2 && buttonType != -1) {
                int extra = buttonType % 16;
                int offsetX = ((buttonType - extra) / 16) * 46;

                context.blit(StandIcons.KEY_BUTTON, x+ConfigManager.getClientConfig().abilityKeybindIconHudX, y + ConfigManager.getClientConfig().abilityKeybindIconHudY, 23 + offsetX, 16*extra, 23, 16, keyBindsSheetCanvas, keyBindsSheetCanvas);
            }
        } else {
            RenderSystem.enableBlend();
            context.blit(rl, x, y, 0, 0, 18, 18, 18, 18);
            drawBeforeButtons(context,x,y,slot,rl,CDI,locked,charge,maxCharge);
            if (!ConfigManager.getClientConfig().useOldKeybindIndicatorv2 && buttonType != -1) {
                int extra = buttonType % 16;
                int offsetX = ((buttonType - extra) / 16) * 46;

                context.blit(StandIcons.KEY_BUTTON, x+ConfigManager.getClientConfig().abilityKeybindIconHudX, y + ConfigManager.getClientConfig().abilityKeybindIconHudY, offsetX, 16*extra, 23, 16, keyBindsSheetCanvas, keyBindsSheetCanvas);
            }
        }
    }

    public void drawBeforeButtons(GuiGraphics context, int x, int y, int slot, ResourceLocation rl, byte CDI, boolean locked,
                                  int chargePoints, int maxChargePoints){
        if (maxChargePoints > 0) {

            float progress = Mth.clamp((float) chargePoints / maxChargePoints, 0.0F, 1.0F);

            int usableHeight = squareHeight - 2;
            int renderHeight = (int) (usableHeight * progress);
            int sourceY = squareHeight - 1 - renderHeight;

            context.blit(
                    getChargedIcon(chargePoints,maxChargePoints),
                    x - 3,
                    y - 3 + sourceY,
                    0,
                    sourceY,
                    squareWidth,
                    renderHeight,
                    squareWidth,
                    squareHeight
            );
        }
    }

    public ResourceLocation getChargedIcon(int chargePoints, int maxChargePoints){
        return StandIcons.MOVE_SQUARE_CHARGED;
    }


    /**This function grays out icons for moves you can't currently use. Slot is the icon slot from 1-4,
     * activeP is your currently active power*/
    public boolean isAttackIneptVisually(byte activeP, int slot){
        return this.isDazed(this.self) || (((TimeStop)this.getSelf().level()).CanTimeStopEntity(this.getSelf())
        || this.getStandUserSelf().roundabout$isPossessed());
    }




    // -----------------------------------------------------------------------------------------
    // Functions you will NOT need to override
    // And will never be needed by you
    // BASICALLY YOU CAN IGNORE EVERYTHING HERE
    // -----------------------------------------------------------------------------------------

    public AbilityIconInstance drawSingleGUIIcon(GuiGraphics context, int size, int startingLeft, int startingTop,
            int levelToUnlock, String nameSTR, String instructionSTR, ResourceLocation draw, int extra, byte level,
            boolean bypass) {
        return drawSingleGUIIcon(context, size, startingLeft, startingTop, levelToUnlock, levelToUnlock - 1, nameSTR, instructionSTR, draw,
                extra, level, bypass);
    }

    public AbilityIconInstance drawSingleGUIIcon(GuiGraphics context, int size, int startingLeft, int startingTop, int levelToUnlock, int levelForPreview,
                                                 String nameSTR, String instructionStr, ResourceLocation draw, int extra, byte level, boolean bypass){
        Component name;
        if (level < levelToUnlock && (level >= levelForPreview
                || ConfigManager.getClientConfig().previewAllFutureMoveUnlocks) && !bypass
                && ConfigManager.getClientConfig().previewNextMoveUnlock) {
            context.blit(level >= levelForPreview ? StandIcons.SQUARE_PINK : StandIcons.LOCKED_SQUARE_ICON, startingLeft, startingTop, 0, 0, size, size, size, size);
            context.setColor(0.6f, 0.6f, 0.6f, 0.8f);
            context.blit(draw, startingLeft+2, startingTop+2, 0, 0,size-4, size-4, size-4, size-4);
            context.setColor(1f, 1f, 1f, 1f);
            name = Component.translatable(level >= levelForPreview ? "ability.roundabout.up_next" :
                    "ability.roundabout.locked_preview").withStyle(
                    level >= levelForPreview ? ChatFormatting.DARK_PURPLE : ChatFormatting.RED).append(
                    Component.translatable(nameSTR).withStyle(ChatFormatting.LIGHT_PURPLE)).withStyle(
                    ChatFormatting.BOLD);
        }
        else if (level < levelToUnlock && !bypass) {
            context.blit(StandIcons.LOCKED_SQUARE_ICON, startingLeft, startingTop, 0, 0,size, size, size, size);
            context.blit(StandIcons.LOCKED, startingLeft+2, startingTop+2, 0, 0,size-4, size-4, size-4, size-4);
            name = Component.translatable("ability.roundabout.locked").withStyle(ChatFormatting.BOLD).
                    withStyle(ChatFormatting.DARK_GRAY);
        }
        else {
            context.blit(StandIcons.SQUARE_ICON, startingLeft, startingTop, 0, 0,size, size, size, size);
            context.blit(draw, startingLeft+2, startingTop+2, 0, 0,size-4, size-4, size-4, size-4);
            name = Component.translatable(nameSTR).withStyle(ChatFormatting.BOLD).
                    withStyle(ChatFormatting.DARK_PURPLE);
        }
        Component instruction;
        if (level < levelToUnlock && !bypass){
            instruction = Component.translatable("ability.roundabout.locked.ctrl").
                    withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.RED);
        } else {
            if (extra <= 0) {
                instruction = Component.translatable(instructionStr).withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.BLUE);
            } else {
                instruction = Component.translatable(instructionStr, "" + extra).withStyle(ChatFormatting.ITALIC).
                        withStyle(ChatFormatting.BLUE);
            }
        }
        Component description;
        if (level < levelToUnlock && !bypass){
            description = Component.translatable("ability.roundabout.locked.desc", "" + levelToUnlock).
                    withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.RED);
        } else {
            description = Component.translatable(nameSTR+".desc");
        }
        return new AbilityIconInstance(size,startingLeft,startingTop,levelToUnlock,
                name,instruction,description,extra);
    }

    /**Code for the button that switches your ability row*/
    public boolean heldDownSwitch = false;
    public void switchRowsKey(boolean keyIsDown, Options options) {
        if (!heldDownSwitch) {
            if (keyIsDown) {
                heldDownSwitch = true;
                if (ClientUtil.isSneakToggleHeld()) {
                    ClientUtil.setSneakToggleHeld(false);
                } else {
                    ClientUtil.setSneakToggleHeld(true);
                }
            }
        } else {
            if (!keyIsDown) {
                heldDownSwitch = false;
            }
        }
    }
    /**Related code to the above*/
    public boolean isHoldingSneak(){
        if (this.self.level().isClientSide) {
            Minecraft mc = Minecraft.getInstance();
            return ((mc.options.keyShift.isDown() && !ClientUtil.isSneakToggleHeld()) || (ClientUtil.isSneakToggleHeld() && !mc.options.keyShift.isDown()));
        }
        return this.self.isCrouching();
    }

    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas){
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        return $$1;
    }

    public void drawOtherGUIElements(Font font, GuiGraphics context, float delta, int mouseX, int mouseY, int i, int j, ResourceLocation rl){

    }
    public void handleCustomGUIClick(int i, int j, double mouseX, double mouseY){

    }

    protected boolean isSurelyHovering(int p_97768_, int p_97769_, int p_97770_, int p_97771_, double p_97772_, double p_97773_) {
        return p_97772_ >= (double)(p_97768_) && p_97772_ <= (double)(p_97768_ + p_97770_) && p_97773_ >= (double)(p_97769_) && p_97773_ <= (double)(p_97769_ + p_97771_);
    }

    public static Component fixKey(Component textIn){
        if (textIn == null) {return textIn; }
        String X = textIn.getString();
        if (X.length() > 1){
            String[] split = X.split("\\s");
            if (split.length > 1){
                return Component.nullToEmpty(""+split[0].charAt(0)+split[1].charAt(0));
            } else {
                if (split[0].length() > 1){
                    return Component.nullToEmpty(""+split[0].charAt(0)+split[0].charAt(1));
                } else {
                    return Component.nullToEmpty(""+split[0].charAt(0));
                }
            }
        } else {
            return textIn;
        }
    }
    public LivingEntity getSelf(){
        return this.self;
    }

    /**Does the casting to stand user for you, will always work because this class needs a livingentity to exist*/
    public StandUser getUserData(LivingEntity User){
        return ((StandUser) User);
    }

    /**What side are we on?*/
    public boolean isClient(){
        return this.getSelf().level().isClientSide();
    }

    /**Just time stop barrage canceling when the time stop expires*/
    public boolean bonusBarrageConditions(){
        return true;
    }

    /**Your stand's generalized cooldowns*/
    public List<CooldownInstance> getPowerCooldowns(){
        if (this.self != null){
            return getUserData(this.self).rdbt$getPowerCooldowns();
        }
        return new ArrayList<>();
    }

    public void setPowerCooldowns(List<CooldownInstance> powerCooldowns){
        if (this.self != null){
            getUserData(this.self).rdbt$setPowerCooldowns(powerCooldowns);
        }
    }

    public void syncAllCooldowns(){
        try {
            if (this.self instanceof ServerPlayer sp) {
                byte cin = -1;
                for (CooldownInstance ci : getPowerCooldowns()){
                    cin++;
                    S2CPacketUtil.sendMaxCooldownSyncPacket(sp, cin, ci.time, ci.maxTime);
                }
            }
        } catch (Exception e){
            //I very much doubt this will error
            Roundabout.LOGGER.info("???");
        }
    }



    /**Functions to check/set barrage daze*/
    public boolean isDazed(LivingEntity entity){
        return this.getUserData(entity).roundabout$isDazed();
    }
    public static void setDazed(LivingEntity entity, byte dazeTime){
        if (entity == null){return;}
        if ((1.0 - entity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE)) <= 0.0) {
            /*Warden, iron golems, and anything else knockback immmune can't be dazed**/
            return;
        } else if (MainUtil.isBossMob(entity)){
            /*Bosses can't be dazed**/
            return;
        }
        StandPowers powers = ((StandUser)entity).roundabout$getStandPowers();
        if (powers.canWalkThroughDaze()){
            return;
        }

        /**Stand Drops item when user is dazed*/
        StandEntity stand = getStandEntity2(entity);
        if (stand != null && !stand.getHeldItem().isEmpty()){
            double $$3 = stand.getEyeY() - 0.3F;
            ItemEntity $$4 = new ItemEntity(stand.level(), stand.getX(), $$3, stand.getZ(), stand.getHeldItem());
            $$4.setPickUpDelay(40);
            $$4.setThrower(stand.getUUID());
            stand.level().addFreshEntity($$4);
            stand.setHeldItem(ItemStack.EMPTY);
        }
        if (dazeTime > 0){
            ((StandUser) entity).roundabout$tryPower(PowerIndex.NONE,true);
            ((StandUser) entity).roundabout$getStandPowers().animateStand(StandEntity.HURT_BY_BARRAGE);
        } else {
            ((StandUser) entity).roundabout$getStandPowers().animateStand(StandEntity.IDLE);
        }
        ((StandUser) entity).roundabout$setDazed(dazeTime);
    }

    public static void setDazedTrue(LivingEntity entity, byte dazeTime){
        if (entity == null){return;}
        if (MainUtil.isBossMob(entity)){
            /*Bosses can't be dazed**/
            return;
        }

        /**Stand Drops item when user is dazed*/
        StandEntity stand = getStandEntity2(entity);
        if (stand != null && !stand.getHeldItem().isEmpty()){
            double $$3 = stand.getEyeY() - 0.3F;
            ItemEntity $$4 = new ItemEntity(stand.level(), stand.getX(), $$3, stand.getZ(), stand.getHeldItem());
            $$4.setPickUpDelay(40);
            $$4.setThrower(stand.getUUID());
            stand.level().addFreshEntity($$4);
            stand.setHeldItem(ItemStack.EMPTY);
        }
        if (dazeTime > 0){
            ((StandUser) entity).roundabout$tryPower(PowerIndex.NONE,true);
            ((StandUser) entity).roundabout$getStandPowers().animateStand(StandEntity.HURT_BY_BARRAGE);
        } else {
            ((StandUser) entity).roundabout$getStandPowers().animateStand(StandEntity.IDLE);
        }
        ((StandUser) entity).roundabout$setDazed(dazeTime);
    }
    public void setDazedSafely(LivingEntity entity, byte dazeTime){
        if (dazeTime > 0){
            ((StandUser) entity).roundabout$tryPower(PowerIndex.NONE,true);
            ((StandUser) entity).roundabout$getStandPowers().animateStand(StandEntity.HURT_BY_BARRAGE);
        } else {
            ((StandUser) entity).roundabout$getStandPowers().animateStand(StandEntity.IDLE);
        }
        this.getUserData(entity).roundabout$setDazed(dazeTime);
    }
    /**When damage is dealt to you, intercept or run code based off of it, or potentially cancel it*/
    public boolean interceptDamageEvent(DamageSource $$0, float $$1){
        return false;
    }

    /**Add Knockback to attacks when appropriate. This replaces the knockback enchant if it is
     * higher than the knockback enchant*/
    public int bufferAttackKnockbackLevel(){
        return 0;
    }

    public float regenBrokenGuard(){
        return getStandUserSelf().roundabout$getMaxGuardPoints() / 100;
    }
    public float regenGuard(){
        return getStandUserSelf().roundabout$getMaxGuardPoints() / 220;
    }
    public float guardSpecialties(DamageSource sauce, float damage){
        if (sauce.is(ModDamageTypes.BULLET) || sauce.is(ModDamageTypes.KNIFE)){
            damage*=0.25F;
        }
        return damage;
    }

    /**If you have a stand entity summoned, get that*/
    public static StandEntity getStandEntity2(LivingEntity User){
        return ((StandUser) User).roundabout$getStand();
    }
    public StandEntity getStandEntity(LivingEntity User){
        return this.getUserData(User).roundabout$getStand();
    } public boolean hasStandEntity(LivingEntity User){
        return this.getUserData(User).roundabout$hasStandOut();
    } public boolean hasStandActive(LivingEntity User){
        return PowerTypes.hasStandActive(User);
    } public boolean hasActive(LivingEntity User){
        return ((StandUser)User).roundabout$getActive();
    }
    public boolean standFullyTangible(LivingEntity User){
        StandEntity standent = this.getUserData(User).roundabout$getStand();
        return (standent != null && standent.getFadeOut() >= standent.MaxFade);
    }
    public boolean standOutLongEnough(){
        return true;
    }
    public boolean hasTangibleNerf(LivingEntity User, Entity target){
        if (!(self instanceof Player)){
            return false;
        }

        boolean test = !standOutLongEnough() && ClientNetworking.getAppropriateConfig().miscellaneousSettings.meleeSwapPenalty
                && getReducedDamage(target)
                && !MainUtil.summonPunchIsEnabled(); // summon punch testing won't conflict with the nerfs
                ;
        //Roundabout.LOGGER.info("test"+test);
        return test;
    }

    /**set an ability on cooldown*/
    public void setCooldown(byte power, int cooldown){
        if (!getPowerCooldowns().isEmpty() && getPowerCooldowns().size() >= power){
            if ((self instanceof Player pl && pl.isCreative()) || cooldown > getPowerCooldowns().get(power).time ||
                    cooldown <= 1) {
                getPowerCooldowns().get(power).time = cooldown;
                getPowerCooldowns().get(power).maxTime = cooldown;

                if (self instanceof ServerPlayer sp && getStandUserSelf().rdbt$isServerControlledCooldown(getPowerCooldowns().get(power), power)) {

                    S2CPacketUtil.sendMaxCooldownSyncPacket(sp, power, cooldown, cooldown);
                }
            }
        }
    }
    /**set an ability on cooldown, and change the max cooldown*/
    public void setCooldownMax(byte power, int cooldown, int maxCooldown){
        if (!getPowerCooldowns().isEmpty() && getPowerCooldowns().size() >= power){
            getPowerCooldowns().get(power).time = cooldown;
            getPowerCooldowns().get(power).maxTime = maxCooldown;

            if (self instanceof ServerPlayer sp && getStandUserSelf().rdbt$isServerControlledCooldown(getPowerCooldowns().get(power),power)){
                S2CPacketUtil.sendMaxCooldownSyncPacket(sp, power, cooldown, maxCooldown);
            }
        }
    }

    /**Returns the cooldown for an ability*/
    public CooldownInstance getCooldown(byte power){
        if (!getPowerCooldowns().isEmpty() && getPowerCooldowns().size() >= power){
            return getPowerCooldowns().get(power);
        }
        return null;
    }

    /**Checks if an ability is currently on cooldown*/
    public boolean onCooldown(byte power){
        if (!getPowerCooldowns().isEmpty() && getPowerCooldowns().size() >= power){
            return (getPowerCooldowns().get(power).time >= 0);
        }
        return false;
    }

    public boolean hasCooldowns(){
        List<CooldownInstance> CDCopy = new ArrayList<>(getPowerCooldowns()) {
        };
        for (byte i = 0; i < CDCopy.size(); i++){
            CooldownInstance ci = CDCopy.get(i);
            if (ci.time >= 0){
                return true;
            }
        }
        return false;
    }

    public void refreshCooldowns(){
        List<CooldownInstance> CDCopy = new ArrayList<>(getPowerCooldowns()) {
        };
        for (byte i = 0; i < CDCopy.size(); i++){
            CooldownInstance ci = CDCopy.get(i);
            ci.time = -1;
        }
        setPowerCooldowns(CDCopy);
    }


    public void tickDash(){
        if (this.getSelf() instanceof Player) {

            if (((IPlayerEntity)this.getSelf()).roundabout$getDodgeTime() >= 0) {
                cancelConsumableItem(this.getSelf());
            }

            if (((IPlayerEntity)this.getSelf()).roundabout$getClientDodgeTime() >= 10){
                ((IPlayerEntity)this.getSelf()).roundabout$setClientDodgeTime(-1);
                if (!this.getSelf().level().isClientSide){
                    ((IPlayerEntity)this.getSelf()).roundabout$setDodgeTime(-1);
                    byte pos = ((IPlayerEntity)this.getSelf()).roundabout$GetPos();
                    if (pos == PlayerPosIndex.DODGE_FORWARD || pos == PlayerPosIndex.DODGE_BACKWARD) {
                        ((IPlayerEntity) this.getSelf()).roundabout$SetPos(PlayerPosIndex.NONE);
                    }
                }
            } else if (((IPlayerEntity)this.getSelf()).roundabout$getClientDodgeTime() >= 0){
                ((IPlayerEntity) this.getSelf()).roundabout$setClientDodgeTime(((IPlayerEntity) this.getSelf()).roundabout$getClientDodgeTime()+1);
            }

            if (((IPlayerEntity)this.getSelf()).roundabout$getDodgeTime() >= 10){

                ((IPlayerEntity)this.getSelf()).roundabout$setDodgeTime(-1);
                byte pos = ((IPlayerEntity)this.getSelf()).roundabout$GetPos();
                if (pos == PlayerPosIndex.DODGE_FORWARD || pos == PlayerPosIndex.DODGE_BACKWARD) {
                    ((IPlayerEntity) this.getSelf()).roundabout$SetPos(PlayerPosIndex.NONE);
                }
            } else if (((IPlayerEntity)this.getSelf()).roundabout$getDodgeTime() >= 0){
                if (this.getSelf().level().isClientSide){
                    ((IPlayerEntity) this.getSelf()).roundabout$setDodgeTime(((IPlayerEntity) this.getSelf()).roundabout$getDodgeTime()+1);
                }
            }
        }
    }


    /**Call this to make yourself stop using an item*/
    public void cancelConsumableItem(LivingEntity entity){
        ItemStack itemStack = entity.getUseItem();
        Item item = itemStack.getItem();
        if (item.isEdible() || item instanceof PotionItem) {
            entity.releaseUsingItem();
            if (entity instanceof Player) {
                entity.stopUsingItem();
            }
        }
    }







    /**If the standard right click input should usually be canceled while your stand is active*/
    public boolean interceptGuard(){
        return false;
    }
    /**returns if you are using stand guard*/
    public boolean isGuarding(){
        return this.activePower == PowerIndex.GUARD;
    }
    /**returns if you are using stand guard*/
    public boolean isGuardInput(){
        return isGuarding();
    }
    /**for stands that subvert guard mechanics like white album*/
    public boolean isSpecialGuarding(){
        return false;
    }
    /**Override this to determine how many points of damage your stand's guard can take before it breaks,
     * generally hooks into config settings.*/
    public int getMaxGuardPoints(){
        return 10;
    }


    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_3_NORMAL -> {
                dash();
            }
        }
    };

    private boolean held1 = false;
    private boolean held2 = false;
    private boolean held3 = false;
    private boolean held4 = false;

    public void buttonInput1(boolean keyIsDown, Options options) {
        if (keyIsDown)
        {
            if (held1)
                return;
            held1 = true;

            cancelPlayerPose();

            if (!isHoldingSneak() && !isGuarding())
            {
                powerActivate(PowerContext.SKILL_1_NORMAL);
                return;
            }
            if (isHoldingSneak() && !isGuarding())
            {
                powerActivate(PowerContext.SKILL_1_CROUCH);
                return;
            }
            if (!isHoldingSneak() && isGuarding())
            {
                powerActivate(PowerContext.SKILL_1_GUARD);
                return;
            }
            if (isHoldingSneak() && isGuarding())
            {
                powerActivate(PowerContext.SKILL_1_CROUCH_GUARD);
                return;
            }
        }
        else
        {
            held1 = false;
        }
    }

    public void buttonInput2(boolean keyIsDown, Options options) {
        if (keyIsDown)
        {
            if (held2)
                return;
            held2 = true;

            cancelPlayerPose();

            if (!isHoldingSneak() && !isGuarding())
            {
                powerActivate(PowerContext.SKILL_2_NORMAL);
                return;
            }
            if (isHoldingSneak() && !isGuarding())
            {
                powerActivate(PowerContext.SKILL_2_CROUCH);
                return;
            }
            if (!isHoldingSneak() && isGuarding())
            {
                powerActivate(PowerContext.SKILL_2_GUARD);
                return;
            }
            if (isHoldingSneak() && isGuarding())
            {
                powerActivate(PowerContext.SKILL_2_CROUCH_GUARD);
                return;
            }
        }
        else
        {
            held2 = false;
        }
    }

    public void buttonInput3(boolean keyIsDown, Options options) {
        if (keyIsDown)
        {
            if (held3)
                return;
            held3 = true;

            cancelPlayerPose();

            if (!isHoldingSneak() && !isGuarding())
            {
                powerActivate(PowerContext.SKILL_3_NORMAL);
                return;
            }
            if (isHoldingSneak() && !isGuarding())
            {
                powerActivate(PowerContext.SKILL_3_CROUCH);
                return;
            }
            if (!isHoldingSneak() && isGuarding())
            {
                powerActivate(PowerContext.SKILL_3_GUARD);
                return;
            }
            if (isHoldingSneak() && isGuarding())
            {
                powerActivate(PowerContext.SKILL_3_CROUCH_GUARD);
                return;
            }
        }
        else
        {
            held3 = false;
        }
    }

    public void buttonInput4(boolean keyIsDown, Options options) {
        if (keyIsDown)
        {
            if (held4)
                return;
            held4 = true;

            cancelPlayerPose();

            if (!isHoldingSneak() && !isGuarding())
            {
                powerActivate(PowerContext.SKILL_4_NORMAL);
                return;
            }
            if (isHoldingSneak() && !isGuarding())
            {
                powerActivate(PowerContext.SKILL_4_CROUCH);
                return;
            }
            if (!isHoldingSneak() && isGuarding())
            {
                powerActivate(PowerContext.SKILL_4_GUARD);
                return;
            }
            if (isHoldingSneak() && isGuarding())
            {
                powerActivate(PowerContext.SKILL_4_CROUCH_GUARD);
                return;
            }
        }
        else
        {
            held4 = false;
        }
    }

    public void cancelPlayerPose(){
        if (self instanceof Player player) {
            Poses poseEmote = Poses.getPosFromByte(((IPlayerEntity)player).roundabout$GetPoseEmote());
            if (poseEmote != Poses.NONE && poseEmote != Poses.VAMPIRE_TRANSFORMATION && poseEmote != Poses.FULLBODYDODGE) {
                ((IPlayerEntity) player).roundabout$SetPos(Poses.NONE.id);
                C2SPacketUtil.byteToServerPacket(PacketDataIndex.BYTE_STRIKE_POSE, Poses.NONE.id);
            }
        }
    }

    public void preButtonInput4(boolean keyIsDown, Options options){
        if (!DiscItemData.canUseAbilities(getSelf())) return;
        if (PowerTypes.isErasingTime(self)){
            return;
        }
        if (!hasActive(this.getSelf())) {
            if (!((TimeStop)this.getSelf().level()).CanTimeStopEntity(this.getSelf()) && !this.getStandUserSelf().roundabout$isPossessed()  ) {
                ((StandUser) this.getSelf()).roundabout$setIdleTime(0);
                buttonInput4(keyIsDown, options);
            }
        }
    }
    public void preButtonInput3(boolean keyIsDown, Options options){
        if (!DiscItemData.canUseAbilities(getSelf())) return;
        if (PowerTypes.isErasingTime(self)){
            return;
        }
        if (!hasActive(this.getSelf())) {
            if (!((TimeStop)this.getSelf().level()).CanTimeStopEntity(this.getSelf()) && !this.getStandUserSelf().roundabout$isPossessed()  ) {
                ((StandUser) this.getSelf()).roundabout$setIdleTime(0);
                buttonInput3(keyIsDown, options);
            }
        }
    }

    public void preButtonInput2(boolean keyIsDown, Options options){
        if (!DiscItemData.canUseAbilities(getSelf())) return;
        if (PowerTypes.isErasingTime(self)){
            return;
        }
        if (!hasActive(this.getSelf())) {
            if (!((TimeStop)this.getSelf().level()).CanTimeStopEntity(this.getSelf()) && !this.getStandUserSelf().roundabout$isPossessed()   ) {
                ((StandUser) this.getSelf()).roundabout$setIdleTime(0);
                buttonInput2(keyIsDown, options);
            }
        }
    }

    public void preButtonInput1(boolean keyIsDown, Options options){
        if (!DiscItemData.canUseAbilities(getSelf())) return;
        if (PowerTypes.isErasingTime(self)){
            return;
        }
        if (!hasActive(this.getSelf())) {
            if (!((TimeStop)this.getSelf().level()).CanTimeStopEntity(this.getSelf()) && !this.getStandUserSelf().roundabout$isPossessed()   ) {
                ((StandUser) this.getSelf()).roundabout$setIdleTime(0);
                buttonInput1(keyIsDown, options);
            }
        }
    }


    /**If the standard left click input should be canceled while your stand is active*/
    public boolean interceptAttack(){
        return false;
    }
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (keyIsDown) { if (this.canAttack()) {
            if (interceptAttack()) {
                this.tryPower(PowerIndex.ATTACK);
                tryPowerPacket(PowerIndex.ATTACK);
            }
        }}
    }
    public boolean canAttack(){
        if (this.attackTimeDuring <= -1 || getActivePower() == PowerIndex.NONE) {
            return this.activePowerPhase < this.activePowerPhaseMax || this.attackTime >= this.attackTimeMax;
        }
        return false;
    }
    public boolean canAttackHeavy(){
        if (this.attackTimeDuring <= -1 || getActivePower() == PowerIndex.NONE
                || getActivePower() == PowerIndex.GUARD) {
            return this.attackTime >= this.attackTimeMax || attackTime < 0;
        }
        return false;
    }
    public boolean canAttackLight(){
        if (this.attackTimeDuring <= -1 || getActivePower() == PowerIndex.NONE) {
            return true;
        }
        return false;
    }


    public boolean canClash(){
        return false;
    }

    public boolean canAttack3(){
        return this.attackTime >= this.attackTimeMax || attackTime <= 0;
    }
    public boolean canAttack2(){
        if (this.attackTimeDuring <= -1) {
            return this.activePowerPhase < this.activePowerPhaseMax || this.attackTime >= this.attackTimeMax;
        }
        return getActivePower() == PowerIndex.NONE;
    }
    /**The Guard Variation is prioritized over this for most stands but it may find niche uses*/
    public void buttonInputUse(boolean keyIsDown, Options options) {
        if (keyIsDown) {
        }
    }

    public void preCheckButtonInputAttack(boolean keyIsDown, Options options) {
        if (!DiscItemData.canUseAbilities(getSelf())) return;
        if (hasStandActive(this.getSelf()) && !this.isGuarding()) {
            buttonInputAttack(keyIsDown, options);
        }
    }
    public void preCheckButtonInputUse(boolean keyIsDown, Options options) {
        if (!DiscItemData.canUseAbilities(getSelf())) return;
        if (hasStandActive(this.getSelf())) {
            buttonInputUse(keyIsDown, options);
        }
    }
    public void preCheckButtonInputBarrage(boolean keyIsDown, Options options) {
        if (!DiscItemData.canUseAbilities(getSelf())) return;
        if (hasStandActive(this.getSelf())) {
            buttonInputBarrage(keyIsDown, options);
        }
    }
    public boolean preCheckButtonInputGuard(boolean keyIsDown, Options options) {
        if (!DiscItemData.canUseAbilities(getSelf())) return false;
        if (hasStandActive(this.getSelf())) {
            return buttonInputGuard(keyIsDown, options);
        }
        return false;
    }
    public boolean buttonInputGuard(boolean keyIsDown, Options options) {
        return false;
    }


    /**Guard + Attack to use a barrage*/
    public void buttonInputBarrage(boolean keyIsDown, Options options){
        if (keyIsDown) {
            if (this.getAttackTime() >= this.getAttackTimeMax() ||
                    (this.getActivePowerPhase() != this.getActivePowerPhaseMax())) {
                this.tryPower(PowerIndex.BARRAGE_CHARGE, true);
                tryPowerPacket(PowerIndex.BARRAGE_CHARGE);
            }
        }
    }

    // Leap Color
    public Vector3f getLeapColor() {
        return new Vector3f(1f, 0.65f, 0);
    }

    //Ledge Grab
    @SuppressWarnings("deprecation")
    public boolean doVault(){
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
                    && !this.getSelf().level().getBlockState(aboveCheck).isSolid()) {
                if (!this.onCooldown(PowerIndex.GLOBAL_DASH)) {
                    /*Stand vaulting*/
                    this.setCooldown(PowerIndex.GLOBAL_DASH, ClientNetworking.getAppropriateConfig().generalStandSettings.vaultingCooldown);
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

                    MainUtil.takeUnresistableKnockbackWithY2(this.getSelf(),
                            vec3.x,
                            0.35 + Math.max(vec3.y, 0),
                            vec3.z
                    );
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.VAULT, true);
                    tryPowerPacket(PowerIndex.VAULT);

                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @SuppressWarnings("deprecation")
    public boolean canVault(){
        if (this.self.onGround())
            return false;
        Vec3 vec3d = this.getSelf().getEyePosition(0);
        Vec3 vec3d2 = this.getSelf().getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * 2, vec3d2.y * 2, vec3d2.z * 2);
        BlockHitResult blockHit = this.getSelf().level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));

        Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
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
                && !this.getSelf().level().getBlockState(aboveCheck).isSolid()){
            return true;
        } else {
            return false;
        }
    }

    public boolean fallBraceInit() {
        this.getSelf().fallDistance -= 20;
        if (this.getSelf().fallDistance < 0){
            this.getSelf().fallDistance = 0;
        }
        impactBrace = true;
        impactAirTime = 15;

        this.setAttackTimeDuring(0);
        this.setActivePower(PowerIndex.EXTRA);
        if (!this.getSelf().level().isClientSide()) {
            playFallBraceInitSound();
        }
        return true;
    }

    public void playFallBraceInitSound(){
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.STAND_LEAP_EVENT, SoundSource.PLAYERS, 2.3F, (float) (0.78 + (Math.random() * 0.04)));
    }

    public void playFallBraceImpactSounds(){
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.FALL_BRACE_EVENT, SoundSource.PLAYERS, 1.0F, (float) (0.98 + (Math.random() * 0.04)));
    }
    public void playFallBraceImpactParticles(){
        if (!PowerTypes.isErasingTime(self)) {
            sendParticlesIfPossible(self.level(),new BlockParticleOption(ParticleTypes.BLOCK, this.getSelf().level().getBlockState(this.getSelf().getOnPos())),
                    this.getSelf().getX(), this.getSelf().getOnPos().getY() + 1.1, this.getSelf().getZ(),
                    50, 1.1, 0.05, 1.1, 0.4);
            sendParticlesIfPossible(self.level(),new BlockParticleOption(ParticleTypes.BLOCK, this.getSelf().level().getBlockState(this.getSelf().getOnPos())),
                    this.getSelf().getX(), this.getSelf().getOnPos().getY() + 1.1, this.getSelf().getZ(),
                    30, 1, 0.05, 1, 0.4);
        }
    }

    public boolean vaultOrFallBraceFails(){
        if (!doVault()){
            if (canFallBrace()) {
                doFallBraceClient();
            } else {
                return true;
            }
        }
        return false;
    }
    public void doFallBraceClient(){
        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.EXTRA, true);
        tryPowerPacket(PowerIndex.EXTRA);
    }
    public boolean fallBrace() {
        impactBrace= false;
        if (this.getActivePower() == PowerIndex.EXTRA && this.attackTimeDuring >= 0) {

            cancelConsumableItem(this.getSelf());
            this.setAttackTimeDuring(-15);
            if (!this.getSelf().level().isClientSide()) {
                //
                playFallBraceImpactParticles();
                playFallBraceImpactSounds();
                int degrees = (int) (this.getSelf().getYRot() % 360);
                MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 1.2F,
                        Mth.sin(degrees * ((float) Math.PI / 180)),
                        Mth.sin(-12 * ((float) Math.PI / 180)),
                        -Mth.cos(degrees * ((float) Math.PI / 180)));
            }
        }
        return true;
    }
    public boolean impactBrace = false;

    public int impactAirTime = -1;
    public int impactSlowdown = -1;
    public boolean canFallBrace(){
        if (hasHandsOut()){
            return false;
        }
        return this.getSelf().fallDistance > (3+ getStandUserSelf().roundabout$getBonusJumpHeight()) && impactSlowdown <= -1 && !((StandUser)this.self).roundabout$isBubbleEncased();
    }

    /**every entity the client renders is checked against this, overrride and use it to see if they can be highlighted
     * for detection or attack highlighting related skills*/
    public boolean highlightsEntity(Entity ent,Player player){
        return false;
    }
    /**The color id for this entity to be displayed as if the above returns true, it is in decimal rather than
     * hexadecimal*/
    public int highlightsEntityColor(Entity ent, Player player){
        return 0;
    }

    public <T extends ParticleOptions> void sendParticlesIfPossible(
            Level level,
            T particle,
            double x,
            double y,
            double z,
            int count,
            double xDist,
            double yDist,
            double zDist,
            double speed
    ) {
        if (level instanceof ServerLevel sl) {
            if (PowerTypes.isErasingTime(self)) {
                return;
            }

            for (ServerPlayer playerInList :
                    level.getServer().getPlayerList().getPlayers()) {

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
                        speed
                );
            }
        }

    }
    public <T extends ParticleOptions> void sendParticlesIfPossible(
            Level level,
            T particle,
            double x,
            double y,
            double z,
            double xDist,
            double yDist,
            double zDist
    ) {
        if (level instanceof ServerLevel sl) {
            if (PowerTypes.isErasingTime(self)) {
                return;
            }

            for (ServerPlayer playerInList :
                    level.getServer().getPlayerList().getPlayers()) {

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
                        zDist
                );
            }
        }

    }



    public boolean playSoundIfPossible(Level level, Entity entity, SoundEvent $$2, SoundSource $$3, float $$4, float $$5){
        if (!PowerTypes.isErasingTime(self) && entity != null) {
            if (PowerTypes.isExistentiallyElsewhere(self)){
                if ($$2 != null && self.level() instanceof ServerLevel sl) {
                    ResourceLocation soundId = $$2.getLocation();
                    if (soundId != null) {
                        String str = $$3.name();
                        for (ServerPlayer playerInList :
                                sl.getServer().getPlayerList().getPlayers()) {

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
                                    entity
                            );
                        }
                    }
                }
            } else {
                level.playSound(null,entity,$$2,$$3,$$4,$$5);
            }
            return true;
        }
        return false;
    }


    public boolean playSoundIfPossible(Level level, @Nullable Player $$0, BlockPos $$1, SoundEvent $$2, SoundSource $$3, float $$4, float $$5){
        if (!PowerTypes.isErasingTime(self)) {
            if (PowerTypes.isExistentiallyElsewhere(self)){
                if ($$2 != null && self.level() instanceof ServerLevel sl) {

                    ResourceLocation soundId = $$2.getLocation();
                    if (soundId != null) {
                        String str = $$3.name();
                        for (ServerPlayer playerInList :
                                sl.getServer().getPlayerList().getPlayers()) {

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
                                    $$5
                            );
                        }
                    }
                }
            } else {
                level.playSound($$0,$$1,$$2,$$3,$$4,$$5);
            }
            return true;
        }
        return false;
    }
    public void playSoundIfPossible(Level level, @Nullable Player $$0, double $$1, double $$2, double $$3, SoundEvent $$4, SoundSource $$5, float $$6, float $$7) {
        if (!PowerTypes.isErasingTime(self)) {
            if (PowerTypes.isExistentiallyElsewhere(self)){
                if ($$4 != null && self.level() instanceof ServerLevel sl) {
                    ResourceLocation soundId = $$4.getLocation();
                    if (soundId != null) {
                        String str = $$5.name();
                        for (ServerPlayer playerInList :
                                sl.getServer().getPlayerList().getPlayers()) {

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
                                    $$7
                            );
                        }
                    }
                } else if ($$4 != null) {

                }
            } else {
                level.playSound($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
            }
        }
    }
    public boolean vault() {
        cancelConsumableItem(this.getSelf());
        this.setAttackTimeDuring(-7);
        this.setActivePower(PowerIndex.VAULT);
        this.getSelf().resetFallDistance();
        if (!this.getSelf().level().isClientSide()) {
            if (!playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.DODGE_EVENT, SoundSource.PLAYERS, 1.5F, (float) (0.8 + (Math.random() * 0.04)))){
                if (self instanceof ServerPlayer sp){
                    S2CPacketUtil.sendPlaySoundPacket(sp, this.self.getId(), StandPowers.VAULT_NOISE);
                }
            }
        }
        return true;
    }

    public void onChangedBlock(BlockPos $$0){

    }

    public boolean setPowerMovement(int lastMove) {
        if (this.getSelf() instanceof Player) {
            cancelConsumableItem(this.getSelf());
            this.setPowerNone();
            if (!this.getSelf().level().isClientSide()) {
                ((IPlayerEntity)this.getSelf()).roundabout$setClientDodgeTime(0);
                ((IPlayerEntity) this.getSelf()).roundabout$setDodgeTime(0);
                boolean yes = false;
                if (storedInt > 500){
                    storedInt-=1000;
                    yes = true;
                }
                if (storedInt < 0) {
                    ((IPlayerEntity) this.getSelf()).roundabout$SetPos(PlayerPosIndex.DODGE_BACKWARD);
                } else {
                    ((IPlayerEntity) this.getSelf()).roundabout$SetPos(PlayerPosIndex.DODGE_FORWARD);
                }

                int degrees = (int) (this.getSelf().getYRot() % 360);
                int offset = switch (storedInt) { case 1 -> -90; case 2 -> -45; case -1 -> -135; case 3 -> 90; case 4 -> 45; case -2 -> 135; case -3 -> 180; default -> 0; };
                degrees = (degrees + offset) % 360;

                for (int i = 0; i < 3; i++){
                    float j = 0.1F;
                    if (i == 1){
                        degrees -= 20;
                    } else if (i == 2){
                        degrees += 40;
                    } else {
                        j = 0.2F;
                    }


                    Vec3 cvec = new Vec3(0,0.1,0);
                    Vec3 dvec = new Vec3(Mth.sin(degrees * ((float) Math.PI / 180))*0.3,
                            Mth.sin(-20 * ((float) Math.PI / 180))*-j,
                            -Mth.cos(degrees * ((float) Math.PI / 180))*0.3);
                    Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
                    if (gravD != Direction.DOWN){
                        cvec = RotationUtil.vecPlayerToWorld(cvec,gravD);
                        dvec = RotationUtil.vecPlayerToWorld(dvec,gravD);
                    }
                    if (yes){
                        this.setCooldown(PowerIndex.GLOBAL_DASH,
                                ClientNetworking.getAppropriateConfig().generalStandSettings.jumpingDashCooldown);
                    } else {
                        this.setCooldown(PowerIndex.GLOBAL_DASH,
                                ClientNetworking.getAppropriateConfig().generalStandSettings.dashCooldown);
                    }
                    if (!PowerTypes.isErasingTime(self)) {
                        sendParticlesIfPossible(self.level(),ParticleTypes.CLOUD,
                                this.getSelf().getX() + cvec.x, this.getSelf().getY() + cvec.y, this.getSelf().getZ() + cvec.z,
                                0,
                                dvec.x,
                                dvec.y,
                                dvec.z,
                                0.8);
                    }
                }
            }
        }
        if (!this.getSelf().level().isClientSide()) {
            if (!playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.DODGE_EVENT, SoundSource.PLAYERS, 1.5F, (float) (0.98 + (Math.random() * 0.04)))){
                if (self instanceof ServerPlayer sp){
                    S2CPacketUtil.sendPlaySoundPacket(sp, this.self.getId(), StandPowers.DODGE_NOISE);
                }
            }
        }
        return true;
    }
    public boolean inputDash = false;

    public void dash(){
        Options options = Minecraft.getInstance().options;

        inputDash = true;
        if (this.getSelf().level().isClientSide) {
            if (!((TimeStop) this.getSelf().level()).CanTimeStopEntity(this.getSelf())  && !this.getStandUserSelf().roundabout$isPossessed()   ) {
                if (this.getSelf().onGround() && !this.onCooldown(PowerIndex.GLOBAL_DASH)) {
                    byte forward = 0;
                    byte strafe = 0;
                    if (options.keyUp.isDown()) forward++;
                    if (options.keyDown.isDown()) forward--;
                    if (options.keyLeft.isDown()) strafe++;
                    if (options.keyRight.isDown()) strafe--;
                    int degrees = (int) (this.getSelf().getYRot() % 360);
                    int backwards = 0;

                    if (strafe > 0 && forward == 0) {
                        degrees -= 90;
                        degrees = degrees % 360;
                        backwards = 1;
                    } else if (strafe > 0 && forward > 0) {
                        degrees -= 45;
                        degrees = degrees % 360;
                        backwards = 2;
                    } else if (strafe > 0) {
                        degrees -= 135;
                        degrees = degrees % 360;
                        backwards = -1;
                    } else if (strafe < 0 && forward == 0) {
                        degrees += 90;
                        degrees = degrees % 360;
                        backwards = 3;
                    } else if (strafe < 0 && forward > 0) {
                        degrees += 45;
                        degrees = degrees % 360;
                        backwards = 4;
                    } else if (strafe < 0) {
                        degrees += 135;
                        degrees = degrees % 360;
                        backwards = -2;
                    } else if (forward < 0) {
                        degrees += 180;
                        degrees = degrees % 360;
                        backwards = -3;
                    }

                    int buffer = 0;
                    int cdTime = ClientNetworking.getAppropriateConfig().generalStandSettings.dashCooldown;
                    if (this.getSelf() instanceof Player) {
                        ((IPlayerEntity) this.getSelf()).roundabout$setClientDodgeTime(0);
                        if (options.keyJump.isDown()) {
                            cdTime = ClientNetworking.getAppropriateConfig().generalStandSettings.jumpingDashCooldown;
                            buffer = 1000;
                        }
                    }
                    this.setCooldown(PowerIndex.GLOBAL_DASH, cdTime);
                    MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 0.91F,
                            Mth.sin(degrees * ((float) Math.PI / 180)),
                            Mth.sin(-20 * ((float) Math.PI / 180)),
                            -Mth.cos(degrees * ((float) Math.PI / 180)));

                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.MOVEMENT, true);
                    tryIntPowerPacket(PowerIndex.MOVEMENT, backwards+buffer);
                }
            }
        }
    }

    public boolean isAirDashing = false;
    public void airDash(){
        Options options = Minecraft.getInstance().options;

        inputDash = true;
        if (this.getSelf().level().isClientSide) {
            if (!((TimeStop) this.getSelf().level()).CanTimeStopEntity(this.getSelf())  && !this.getStandUserSelf().roundabout$isPossessed()   ) {
                if (!this.onCooldown(PowerIndex.GLOBAL_DASH)) {
                    byte forward = 0;
                    byte strafe = 0;
                    if (options.keyUp.isDown()) forward++;
                    if (options.keyDown.isDown()) forward--;
                    if (options.keyLeft.isDown()) strafe++;
                    if (options.keyRight.isDown()) strafe--;
                    int degrees = (int) (this.getSelf().getYRot() % 360);
                    int backwards = 0;

                    if (strafe > 0 && forward == 0) {
                        degrees -= 90;
                        degrees = degrees % 360;
                        backwards = 1;
                    } else if (strafe > 0 && forward > 0) {
                        degrees -= 45;
                        degrees = degrees % 360;
                        backwards = 2;
                    } else if (strafe > 0) {
                        degrees -= 135;
                        degrees = degrees % 360;
                        backwards = -1;
                    } else if (strafe < 0 && forward == 0) {
                        degrees += 90;
                        degrees = degrees % 360;
                        backwards = 3;
                    } else if (strafe < 0 && forward > 0) {
                        degrees += 45;
                        degrees = degrees % 360;
                        backwards = 4;
                    } else if (strafe < 0) {
                        degrees += 135;
                        degrees = degrees % 360;
                        backwards = -2;
                    } else if (forward < 0) {
                        degrees += 180;
                        degrees = degrees % 360;
                        backwards = -3;
                    }

                    int buffer = 1000;
                    int cdTime = ClientNetworking.getAppropriateConfig().generalStandSettings.jumpingDashCooldown;
                    if (this.getSelf() instanceof Player) {
                        ((IPlayerEntity) this.getSelf()).roundabout$setClientDodgeTime(0);
                    }
                    this.setCooldown(PowerIndex.GLOBAL_DASH, cdTime);
                    MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 0.75F,
                            Mth.sin(degrees * ((float) Math.PI / 180)),
                            Mth.sin(-20 * ((float) Math.PI / 180)),
                            -Mth.cos(degrees * ((float) Math.PI / 180)));

                    doDashMove(backwards+buffer);
                }
            }
        }
    }
    public void doDashMove(int backwards){
        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.MOVEMENT, true);
        tryIntPowerPacket(PowerIndex.MOVEMENT, backwards);
    }

    /**If you need to temporarily save an entity use this*/
    public Entity storeEnt = null;


    /**Lots of hitbox grabbing code*/

    public List<Entity> getTargetEntityList(LivingEntity User, float distMax){
        return getTargetEntityList(User,distMax,25);
    }
    public List<Entity> getTargetEntityList(LivingEntity User, float distMax, float angle){
        /*First, attempts to hit what you are looking at*/
        if (!(distMax >= 0)) {
            distMax = this.getDistanceOut(User, this.getReach(), false);
        }
        Entity targetEntity = this.rayCastEntity(User,distMax);

        if ((targetEntity != null && User instanceof StandEntity SE && SE.getUser() != null && SE.getUser().is(targetEntity))
                || (targetEntity != null && (!targetEntity.isAlive() || targetEntity.isRemoved()))){
            targetEntity = null;
        }

        /*If that fails, attempts to hit the nearest entity in a spherical radius in front of you*/
        float halfReach = (float) (distMax*0.5);
        Vec3 pointVec = DamageHandler.getRayPoint(User, halfReach);
        List<Entity> listE = StandGrabHitbox(User,DamageHandler.genHitbox(User, pointVec.x, pointVec.y,
                pointVec.z, halfReach, halfReach, halfReach), distMax);
        boolean test = false;
        if (targetEntity == null) {
            targetEntity = StandAttackHitboxNear(User,listE,angle);
            test = true;
        }
        if (targetEntity instanceof StandEntity SE && SE.redirectKnockbackToUser()){

            if (SE.getUser() != null){
                //This code doesn't play nicely with server distance checks or countering assault
                //targetEntity = SE.getUser();
            }
        }
        if (targetEntity instanceof EnderDragonPart EDP){
            targetEntity = EDP.parentMob;
        }

        if (targetEntity != null && test && !canActuallyHit(targetEntity)) {
            storeEnt = null;
            return new ArrayList<>() {
            };
        }
        storeEnt = targetEntity;

        return listE;
    }

    public List<ItemEntity> getItemTargetEntityList(LivingEntity User, float distMax, float angle){
        /*First, attempts to hit what you are looking at*/
        if (!(distMax >= 0)) {
            distMax = this.getDistanceOut(User, this.getReach(), false);
        }

        /*If that fails, attempts to hit the nearest entity in a spherical radius in front of you*/
        float halfReach = (float) (distMax*0.5);
        Vec3 pointVec = DamageHandler.getRayPoint(User, halfReach);
        List<ItemEntity> listE = ItemStandGrabHitbox(User,DamageHandler.genHitbox(User, pointVec.x, pointVec.y,
                pointVec.z, halfReach, halfReach, halfReach), distMax);
        storeEnt = null;

        return listE;
    }
    public Entity getTargetEntityThroughWalls(LivingEntity User, float distMax, float angle){
        /*First, attempts to hit what you are looking at*/
        if (!(distMax >= 0)) {
            distMax = this.getDistanceOut(User, this.getReach(), false);
        }
        Entity targetEntity = this.rayCastEntityThroughWalls(User,distMax);

        if ((targetEntity != null && User instanceof StandEntity SE && SE.getUser() != null && SE.getUser().is(targetEntity))
                || (targetEntity != null && (!targetEntity.isAlive() || targetEntity.isRemoved()))){

            targetEntity = null;
        }

        /*If that fails, attempts to hit the nearest entity in a spherical radius in front of you*/
        if (targetEntity == null) {
            float halfReach = (float) (distMax*0.5);
            Vec3 pointVec = DamageHandler.getRayPoint(User, halfReach);

            targetEntity = StandAttackHitboxNear(User,StandGrabHitbox(User,DamageHandler.genHitbox(User, pointVec.x, pointVec.y,
                    pointVec.z, halfReach, halfReach, halfReach), distMax, angle,true),angle,true);
        }
        if (targetEntity instanceof StandEntity SE && SE.redirectKnockbackToUser()){

            if (SE.getUser() != null){
                //This code doesn't play nicely with server distance checks or countering assault
                //targetEntity = SE.getUser();
            }
        }
        if (targetEntity instanceof EnderDragonPart EDP){
            targetEntity = EDP.parentMob;
        }


        return targetEntity;
    }

    public List<Entity> getTargetEntityListThroughWalls(LivingEntity User, float distMax, float angle){
        /*First, attempts to hit what you are looking at*/
        if (!(distMax >= 0)) {
            distMax = this.getDistanceOut(User, this.getReach(), false);
        }
        Entity targetEntity = this.rayCastEntityThroughWalls(User,distMax);

        if ((targetEntity != null && User instanceof StandEntity SE && SE.getUser() != null && SE.getUser().is(targetEntity))
                || (targetEntity != null && (!targetEntity.isAlive() || targetEntity.isRemoved()))){
            targetEntity = null;
        }

        /*If that fails, attempts to hit the nearest entity in a spherical radius in front of you*/

        /*If that fails, attempts to hit the nearest entity in a spherical radius in front of you*/
        float halfReach = (float) (distMax*0.5);
        Vec3 pointVec = DamageHandler.getRayPoint(User, halfReach);
        List<Entity> listE = StandGrabHitbox(User,DamageHandler.genHitbox(User, pointVec.x, pointVec.y,
                pointVec.z, halfReach, halfReach, halfReach), distMax, angle,true);
        if (targetEntity == null) {
            targetEntity = StandAttackHitboxNear(User,listE,angle);
        }
        if (targetEntity instanceof StandEntity SE && SE.redirectKnockbackToUser()){

            if (SE.getUser() != null){
                //This code doesn't play nicely with server distance checks or countering assault
                //targetEntity = SE.getUser();
            }
        }
        if (targetEntity instanceof EnderDragonPart EDP){
            targetEntity = EDP.parentMob;
        }

        storeEnt = targetEntity;

        if (!listE.contains(targetEntity) && targetEntity != null)
            listE.add(targetEntity);
        return listE;
    }

    public boolean freezeImmune(){
        return false;
    }

    public Entity getTargetEntity(LivingEntity User, float distMax){
        return getTargetEntity(User,distMax, 25);
    }
    public Entity getTargetEntity(LivingEntity User, float distMax, float angle){
        /*First, attempts to hit what you are looking at*/
        if (!(distMax >= 0)) {
            distMax = this.getDistanceOut(User, this.getReach(), false);
            distMax = Math.min(this.getDistanceOut(User, this.getReach(), false),distMax);
        } else {
            distMax = this.getDistanceOut(User, distMax, false);
            distMax = Math.min(this.getDistanceOut(User, distMax, false),distMax);
        }

        Entity targetEntity = this.rayCastEntity(User,distMax);

        if ((targetEntity != null && User instanceof StandEntity SE && SE.getUser() != null && SE.getUser().is(targetEntity))
                || (targetEntity != null && (!targetEntity.isAlive() || targetEntity.isRemoved()))
        || targetEntity instanceof ArmorStand){
            targetEntity = null;
        }

        boolean test = false;
        /*If that fails, attempts to hit the nearest entity in a spherical radius in front of you*/
        if (targetEntity == null) {
            test = true;
            float halfReach = (float) (distMax*0.5);
            Vec3 pointVec = DamageHandler.getRayPoint(User, halfReach);
            targetEntity = StandAttackHitboxNear(User,StandGrabHitbox(User,DamageHandler.genHitbox(User, pointVec.x, pointVec.y,
                    pointVec.z, halfReach, halfReach, halfReach), distMax),angle);
        }
        if (targetEntity instanceof EnderDragonPart EDP){
            targetEntity = EDP.parentMob;
        }

        if (targetEntity != null && distMax > 0){
            double distSq = targetEntity.getBoundingBox().distanceToSqr(User.position());

            if (distSq > distMax * distMax) {
                return null;
            }
        }

        if (PowerTypes.isInADifferentExistence(targetEntity,User)){
            return null;
        }
        if (test && !canActuallyHit(targetEntity)) {
            return null;
        }

        return targetEntity;
    }

    public int getTargetEntityId(){
        Entity targetEntity = getTargetEntity(this.self, -1);
        int id;
        if (targetEntity != null) {
            id = targetEntity.getId();
        } else {
            id = -1;
        }
        return id;
    }

    public int getTargetEntityId(float angle){
        Entity targetEntity = getTargetEntity(this.self, -1, angle);
        int id;
        if (targetEntity != null) {
            id = targetEntity.getId();
        } else {
            id = -1;
        }
        return id;
    }
    public int getTargetEntityId2(float distance){
        Entity targetEntity = getTargetEntity(this.self, distance);
        int id;
        if (targetEntity != null) {
            id = targetEntity.getId();
        } else {
            id = -1;
        }
        return id;
    }
    public int getTargetEntityId2(float distance,LivingEntity userr,float angle){
        Entity targetEntity = getTargetEntityGenerous(userr, distance,angle);
        int id;
        if (targetEntity != null) {
            id = targetEntity.getId();
        } else {
            id = -1;
        }
        return id;
    }

    public Entity getTargetEntityGenerous(LivingEntity User, float distMax, float angle){
        /*First, attempts to hit what you are looking at*/
        Entity targetEntity = this.rayCastEntity(User,distMax);

        if ((targetEntity != null && User instanceof StandEntity SE && SE.getUser() != null && SE.getUser().is(targetEntity))
                || (targetEntity != null && targetEntity.is(User))){
            targetEntity = null;
        }

        /*If that fails, attempts to hit the nearest entity in a spherical radius in front of you*/
        if (targetEntity == null) {
            float halfReach = (float) (distMax*0.5);
            Vec3 pointVec = DamageHandler.getRayPoint(User, halfReach);
            targetEntity = StandAttackHitboxNear(User,StandGrabHitbox(User,DamageHandler.genHitbox(User, pointVec.x, pointVec.y,
                    pointVec.z, halfReach, halfReach, halfReach), distMax, angle),angle);
        }
        if (targetEntity instanceof StandEntity SE && SE.redirectKnockbackToUser()){

            if (SE.getUser() != null){
                targetEntity = SE.getUser();
            }
        }

        return targetEntity;
    }

    public Entity StandAttackHitboxNear(LivingEntity User,List<Entity> entities, float angle){
        return StandAttackHitboxNear(User,entities,angle,false);
    }

    public Entity StandAttackHitboxNear(LivingEntity User,List<Entity> entities, float angle, boolean throughWalls){
        float nearestDistance = -1;
        Entity nearestMob = null;
        if (entities != null){
            for (Entity value : entities) {
                if (!value.isInvulnerable() && value.isAlive() && value.getUUID() != User.getUUID() && (MainUtil.isStandPickable(value) || value instanceof StandEntity)){
                    if (!(value instanceof StandEntity SE1 && SE1.getUser() != null && SE1.getUser().is(User))) {
                        if (!(value instanceof ArmorStand)) {
                            float distanceTo = value.distanceTo(User);
                            float range = this.getReach();
                            if (value instanceof FollowingStandEntity SE && (OffsetIndex.OffsetStyle(SE.getOffsetType()) == OffsetIndex.FOLLOW_STYLE
                                    || OffsetIndex.OffsetStyle(SE.getOffsetType()) == OffsetIndex.FIXED_STYLE)) {
                                range = 0;
                            }
                            if ((nearestDistance < 0 || distanceTo < nearestDistance)
                                    && distanceTo <= range) {
                                if (canActuallyHit(value) || throughWalls) {
                                    nearestDistance = distanceTo;
                                    nearestMob = value;
                                }
                            }
                        }
                    }
                }
            }
        }

        return nearestMob;
    }
    public double getBlockDistanceOut(LivingEntity entity, double range){
        Vec3 vec3dST = entity.getEyePosition(0);
        Vec3 vec3d2ST = entity.getViewVector(0);
        Vec3 vec3d3ST = vec3dST.add(vec3d2ST.x * range, vec3d2ST.y * range, vec3d2ST.z * range);

        BlockHitResult blockHit = entity.level().clip(new ClipContext(vec3dST, vec3d3ST,
                ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity));
        double bhit = Math.sqrt(blockHit.distanceTo(entity));
        if (bhit < range){
            range = bhit;
        }

        return range;
    }
    public float getDistanceOut(LivingEntity entity, float range, boolean offset){
        float distanceFront = this.getRayDistance(entity, range);
        if (offset) {
            Entity targetEntity = this.rayCastEntity(entity,distanceFront);
            if (targetEntity != null && targetEntity.distanceTo(entity) < distanceFront) {
                distanceFront = targetEntity.distanceTo(entity);
            }
            distanceFront -= 1;
            distanceFront = Math.max(Math.min(distanceFront, 1.7F), 0.4F);
        }
        return distanceFront;
    }

    public float getDistanceOutAccurate(Entity entity, float range, boolean offset){
        float distanceFront = this.getRayDistance(entity, range);
        if (offset) {
            Entity targetEntity = this.getTargetEntity(this.self,this.getReach());
            if (targetEntity != null && targetEntity.distanceTo(entity) < distanceFront) {
                distanceFront = targetEntity.distanceTo(entity);
            }
            distanceFront -= 1;
            distanceFront = Math.max(Math.min(distanceFront, 1.7F), 0.4F);
        }
        return distanceFront;
    }

    public float getRayDistance(Entity entity, float range){
        Vec3 vec3d = entity.getEyePosition(0);
        Vec3 vec3d2 = entity.getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        HitResult blockHit = entity.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
        if (blockHit.getType() != HitResult.Type.MISS){
            return Mth.sqrt((float) entity.distanceToSqr(blockHit.getLocation()));
        }
        return range;
    } public Vec3 getRayBlock(Entity entity, float range){
        Vec3 vec3d = entity.getEyePosition(0);
        Vec3 vec3d2 = entity.getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        HitResult blockHit = entity.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
        return blockHit.getLocation();
    }  public BlockHitResult getRayBlockHit(Entity entity, float range){
        Vec3 vec3d = entity.getEyePosition(0);
        Vec3 vec3d2 = entity.getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        BlockHitResult blockHit = entity.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
        return blockHit;
    } public BlockHitResult getRayBlockOutline(Entity entity, float range) {
        Vec3 vec3d = entity.getEyePosition(0);
        Vec3 vec3d2 = entity.getViewVector(0);
        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
        BlockHitResult blockHit = entity.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity));
        return blockHit;
    }

    public float getPivotPoint(Vector3d pointToRotate, Vector3d axisStart, Vector3d axisEnd) {
        Vector3d d = new Vector3d(axisEnd.x-axisStart.x,axisEnd.y-axisStart.y,axisEnd.z-axisStart.z).normalize();
        Vector3d v = new Vector3d(pointToRotate.x-axisStart.x,pointToRotate.y-axisStart.y,pointToRotate.z-axisStart.z).normalize();
        double t = v.dot(d);
        return (float) pointToRotate.distance(axisStart.add(d.mul(t)));
    }

    public static float angleDistance(float alpha, float beta) {
        float phi = Math.abs(beta - alpha) % 360;       // This is either the distance or 360 - distance
        float distance = phi > 180 ? 360 - phi : phi;
        return distance;
    }

    /**Returns the vertical angle between two mobs*/
    public float getLookAtEntityPitch(Entity user, Entity targetEntity) {
        double f;
        double d = targetEntity.getEyePosition().x - user.getEyePosition().x;
        double e = targetEntity.getEyePosition().z - user.getEyePosition().z;
        if (targetEntity instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity)targetEntity;
            f = livingEntity.getEyePosition().y - user.getEyePosition().y;
        } else {
            f = ((targetEntity.getBoundingBox().minY + targetEntity.getBoundingBox().maxY) / 2.0) - (user.getEyePosition().y);
        }

        Vec3 vec = new Vec3(d,f,e);
        /***
         Direction dr = ((IGravityEntity)user).roundabout$getGravityDirection();
         if (dr != Direction.DOWN){
         vec = RotationUtil.vecWorldToPlayer(d,f,e,dr);
         }
         */

        double g = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
        return (float)(-(Mth.atan2(vec.y, g) * 57.2957763671875));
    }
    /** This code grabs an entity in front of you at the specified range, raycasting is used*/
    public Entity rayCastEntity(LivingEntity User, float reach){
        Entity entityHitResult = MainUtil.pick(User,reach);
        if (entityHitResult != null){
            if (entityHitResult.isAlive() && !entityHitResult.isRemoved() && !entityHitResult.is(User) &&
                    !(User instanceof StandEntity SE2 && SE2.getUser() != null &&  SE2.getUser().isPassenger() &&
                            SE2.getUser().getVehicle().getUUID() == entityHitResult.getUUID())) {
                return entityHitResult;
            }
        }
        return null;
    }
    public Entity rayCastEntityThroughWalls(LivingEntity User, float reach){
        Entity entityHitResult = MainUtil.raytraceEntityStandThroughWalls(User.level(),User,reach);
        if (entityHitResult != null){
            if (entityHitResult.isAlive() && !entityHitResult.isRemoved() && !entityHitResult.is(User) &&
                    !(User instanceof StandEntity SE2 && SE2.getUser() != null &&  SE2.getUser().isPassenger() &&
                            SE2.getUser().getVehicle().getUUID() == entityHitResult.getUUID())) {
                return entityHitResult;
            }
        }
        return null;
    }
    /**Returns the horizontal angle between two mobs*/
    public float getLookAtEntityYaw(Entity user, Entity targetEntity) {

        Vec3 uservec = user.getEyePosition();

        double d = targetEntity.getEyePosition().x - uservec.x;
        double e = targetEntity.getEyePosition().z - uservec.z;

        Vec3 vec = new Vec3(d,0,e);
        return (float)(Mth.atan2(vec.z, vec.x) * 57.2957763671875) - 90.0f;
    }



    /**Returns the vertical angle between a mob and a position*/
    public float getLookAtPlacePitch(Entity user, Vec3 vec) {
        double f;
        double d = vec.x() - user.getEyePosition().x;
        double e = vec.z() - user.getEyePosition().z;
        f = vec.y() - user.getEyePosition().y;
        double g = Math.sqrt(d * d + e * e);
        return (float)(-(Mth.atan2(f, g) * 57.2957763671875));
    }
    /**Returns the horizontal angle between a mob and a position*/
    public float getLookAtPlaceYaw(Entity user, Vec3 vec) {
        double d = vec.x() - user.getEyePosition().x;
        double e = vec.z() - user.getEyePosition().z;
        return (float)(Mth.atan2(e, d) * 57.2957763671875) - 90.0f;
    }

    public void forceLook(Entity stand, Vec3 blockCenterPlus) {
        Direction gravityDirection2 = GravityAPI.getGravityDirection(stand);
        if (gravityDirection2 == Direction.DOWN)
            return;

        double $$3 = blockCenterPlus.x - stand.getEyePosition().x;
        double $$4 = blockCenterPlus.z - stand.getEyePosition().z;
        double $$6 = blockCenterPlus.y - stand.getEyePosition().y;

        double $$8 = Math.sqrt($$3 * $$3 + $$4 * $$4);
        float $$9 = (float)(Mth.atan2($$4, $$3) * 180.0F / (float)Math.PI) - 90.0F;
        float $$10 = (float)(-(Mth.atan2($$6, $$8) * 180.0F / (float)Math.PI));

        stand.setXRot(rotlerp(stand.getXRot(), $$10, 30f));
        stand.setYRot(rotlerp(stand.getYRot(), $$9, 30f));
    }
    private float rotlerp( float $$0, float $$1, float $$2) {
        float $$3 = Mth.wrapDegrees($$1 - $$0);
        if ($$3 > $$2) {
            $$3 = $$2;
        }

        if ($$3 < -$$2) {
            $$3 = -$$2;
        }

        return $$0 + $$3;
    }

    public List<Entity> StandGrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance){
        return StandGrabHitbox(User,entities,maxDistance,25);
    }
    public List<Entity> StandGrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance, float angle){
        return StandGrabHitbox(User,entities,maxDistance,angle,false);
    }
    public List<Entity> StandGrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance, float angle, boolean throughWalls){
        List<Entity> hitEntities = new ArrayList<>(entities) {
        };

        for (Entity value : entities) {
            if (!value.showVehicleHealth() || (!MainUtil.isStandPickable(value) && !(value instanceof StandEntity)) || (!value.isAttackable() && !(value instanceof StandEntity)) || value.isInvulnerable() || !value.isAlive()
                    || (User.isPassenger() && User.getVehicle().getUUID() == value.getUUID()) || PowerTypes.isInADifferentExistence(value,self)
                    || value.is(User) || (((StandUser)User).roundabout$getStand() != null &&
                    ((StandUser)User).roundabout$getStand().is(User)) || (User instanceof StandEntity SE && SE.getUser() !=null && SE.getUser().is(value)) ||
                    (User instanceof StandEntity SE2 && SE2.getUser() != null &&  SE2.getUser().isPassenger() && SE2.getUser().getVehicle().getUUID() == value.getUUID())){
                hitEntities.remove(value);
            } else {
                Direction gravD = ((IGravityEntity)User).roundabout$getGravityDirection();
                Vec2 lookVec = new Vec2(getLookAtEntityYaw(User, value), getLookAtEntityPitch(User, value));
                if (gravD != Direction.DOWN) {
                    lookVec = RotationUtil.rotPlayerToWorld(lookVec.x, lookVec.y, gravD);
                }
                if (!(angleDistance(lookVec.x, (User.getYHeadRot()%360f)) <= angle && angleDistance(lookVec.y, User.getXRot()) <= angle)){

                    hitEntities.remove(value);
                } else if (!canActuallyHit(value)){
                    if (throughWalls) {
                        if (!MainUtil.allowThruWalls(value)){
                            hitEntities.remove(value);
                        }
                    } else {
                        hitEntities.remove(value);
                    }
                }
            }
        }
        return hitEntities;
    }

    public List<ItemEntity> ItemStandGrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance){
        return ItemStandGrabHitbox(User,entities,maxDistance,25);
    }
    public List<ItemEntity> ItemStandGrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance, float angle){
        return ItemStandGrabHitbox(User,entities,maxDistance,angle,false);
    }
    public List<ItemEntity> ItemStandGrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance, float angle, boolean throughWalls){
        List<ItemEntity> hitEntities = new ArrayList<>() {
        };

        for (Entity value : entities) {
            if (value instanceof ItemEntity IE && !value.isRemoved()){
                Direction gravD = ((IGravityEntity)User).roundabout$getGravityDirection();
                Vec2 lookVec = new Vec2(getLookAtEntityYaw(User, value), getLookAtEntityPitch(User, value));
                if (gravD != Direction.DOWN) {
                    lookVec = RotationUtil.rotPlayerToWorld(lookVec.x, lookVec.y, gravD);
                }
                if (!(angleDistance(lookVec.x, (User.getYHeadRot()%360f)) <= angle && angleDistance(lookVec.y, User.getXRot()) <= angle)){
                    continue;
                } else if (!canActuallyHit(value)){
                    if (throughWalls) {
                        if (!MainUtil.allowThruWalls(value)){
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                hitEntities.add(IE);
            }
        }
        return hitEntities;
    }

    /**This function is a sanity check so mobs can't be hit behind doors*/
    public boolean canActuallyHit(Entity entity){
        if (entity == null){
            return false;
        }
        if (ClientNetworking.getAppropriateConfig().generalStandSettings.standPunchesGoThroughDoorsAndCorners){
            return true;
        }
        if (self.hasLineOfSight(entity)){
            return true;
        }
         return false;
    }

    /**disables stand guard amd shield guard, this is simplified in the next function*/
    public boolean knockShield(Entity entity, int duration){

        if (entity != null && entity.isAlive() && !entity.isRemoved()) {
            if (entity instanceof LivingEntity) {
                if (((LivingEntity) entity).isBlocking()) {

                    StandUser standUser= this.getUserData((LivingEntity) entity);
                    if (standUser.roundabout$isGuarding()) {
                        if (!standUser.roundabout$getGuardBroken()){
                            standUser.roundabout$breakGuard();
                        }
                    }
                    if (entity instanceof Player){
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


    /**disables just shield guard because stand guard doesn't work if your shield guard is disabled*/
    public boolean knockShield2(Entity entity, int duration){

        if (entity != null && entity.isAlive() && !entity.isRemoved()) {
            if (entity instanceof LivingEntity) {
                if (((LivingEntity) entity).isBlocking()) {

                    if (entity instanceof Player){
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

    public List<Entity> arrowGrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance){
        return arrowGrabHitbox(User,entities,maxDistance,90);
    }
    public List<Entity> arrowGrabHitbox(LivingEntity User, List<Entity> entities, float maxDistance, float angle){
        List<Entity> hitEntities = new ArrayList<>(entities) {
        };
        for (Entity value : entities) {
            Direction gravD = ((IGravityEntity)User).roundabout$getGravityDirection();
            Vec2 lookVec = new Vec2(getLookAtEntityYaw(User, value), getLookAtEntityPitch(User, value));
            if (gravD != Direction.DOWN) {
                lookVec = RotationUtil.rotPlayerToWorld(lookVec.x, lookVec.y, gravD);
            }

            if (!(value instanceof Arrow) && !(value instanceof RoundaboutBulletEntity) && !(value instanceof KnifeEntity) && !(value instanceof ThrownObjectEntity)){
                hitEntities.remove(value);
            } else if (!(angleDistance(lookVec.x, (User.getYHeadRot()%360f)) <= angle && angleDistance(lookVec.y, User.getXRot()) <= angle)){
                hitEntities.remove(value);
            } else if (value.distanceTo(User) > maxDistance){
                hitEntities.remove(value);
            }
        }
        return hitEntities;
    }
    public boolean StandAttackHitbox(List<Entity> entities, float pow, float knockbackStrength){
        boolean hitSomething = false;
        float nearestDistance = -1;
        Entity nearestMob;
        if (entities != null){
            for (Entity value : entities) {
                if (this.StandDamageEntityAttack(value,pow, knockbackStrength, this.self)){
                    hitSomething = true;
                }
            }
        }
        return hitSomething;
    }

    /**Code for triggering a damage event*/
    public boolean StandDamageEntityAttack(Entity target, float pow, float knockbackStrength, Entity attacker){
        if (attacker instanceof TamableAnimal TA){
            if (target instanceof TamableAnimal TT && TT.getOwner() != null
                    && TA.getOwner() != null && TT.getOwner().is(TA.getOwner())){
                return false;
            }
        } else if (attacker instanceof AbstractVillager av1){
            if (target instanceof AbstractVillager av2){
                if (!(av1.getTarget() != null && av1.getTarget().is(av2)) && !(av2.getTarget() != null && av2.getTarget().is(av1)))
                    return false;
            }
        }
        if (DamageHandler.StandDamageEntity(target,pow, attacker)){
            if (attacker instanceof LivingEntity LE){
                LE.setLastHurtMob(target);
            }
            if (target instanceof LivingEntity && knockbackStrength > 0) {
                ((LivingEntity) target).knockback(knockbackStrength * 0.5f, Mth.sin(attacker.getYRot() * ((float) Math.PI / 180)), -Mth.cos(attacker.getYRot() * ((float) Math.PI / 180)));
            }
            return true;
        }
        return false;
    }
    public float getRushDistance(){
        return 3;
    }

    public boolean StandRushDamageEntityAttack(Entity target, float pow, float knockbackStrength, Entity attacker){
        if (attacker instanceof TamableAnimal TA){
            if (target instanceof TamableAnimal TT && TT.getOwner() != null
                    && TA.getOwner() != null && TT.getOwner().is(TA.getOwner())){
                return false;
            }
        } else if (attacker instanceof AbstractVillager){
            if (target instanceof AbstractVillager){
                return false;
            }
        }
        if (target.distanceTo(attacker) > getRushDistance()+1){
            return false;
        }
        if (DamageHandler.StandRushDamageEntity(target,pow, attacker)){
            if (attacker instanceof LivingEntity LE){
                LE.setLastHurtMob(target);
            }
            if (target instanceof LivingEntity && knockbackStrength > 0) {
                ((LivingEntity) target).knockback(knockbackStrength * 0.5f, Mth.sin(attacker.getYRot() * ((float) Math.PI / 180)), -Mth.cos(attacker.getYRot() * ((float) Math.PI / 180)));
            }
            return true;
        }
        return false;
    }

    public void setPlayerPos(byte pos){
        if (self instanceof Player){
            ((IPlayerEntity) self).roundabout$SetPos(pos);
        }
    }
    public byte getPlayerPos(){
        if (self instanceof Player){
            return ((IPlayerEntity) self).roundabout$GetPos();
        }
        return 0;
    }
    public void setPlayerPos2(byte pos){
        if (self instanceof Player){
            ((IPlayerEntity) self).roundabout$SetPos2(pos);
        }
    }
    public byte getPlayerPos2(){
        if (self instanceof Player){
            return ((IPlayerEntity) self).roundabout$GetPos2();
        }
        return 0;
    }

    /**If a power can be interrupted, that means you can hit the person using the power to cancel it,
     * like when someone charging a barrage gets their barrage canceled to damage*/
    public boolean canInterruptPower(DamageSource sauce, Entity interrupter){
        return false;
    }

    /**This value prevents you from resummoning/blocking to cheese the 3 hit combo's last hit faster*/

    public int getMobRecoilTime(){
        return -30;
    }

    /**While you can override this, it might be more sensible to just edit this base function,
     * also veeery conditional use canInterruptPower instead*/
    public boolean preCanInterruptPower(DamageSource sauce, Entity interrupter, boolean isStandDamage){
        if (ClientNetworking.getAppropriateConfig().generalStandSettings.spiritOutInterruption){
            if (sauce != null){
                if (interrupter instanceof LivingEntity LE){
                    StandUser user = ((StandUser) LE);
                    if (PowerTypes.hasStandActivelyEquipped(LE)){
                        if (!PowerTypes.hasStandActive(LE)){
                            return false;
                        }
                    }
                }
            }
        }

        boolean interrupt = false;

        if (sauce.getEntity() != null) {
            interrupter = sauce.getEntity();
        }

        if (interrupter != null){
            if (this.isBarraging() && ClientNetworking.getAppropriateConfig().generalStandSettings.barragesAreAlwaysInterruptable) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                return true;
            } else if (isStandDamage && ClientNetworking.getAppropriateConfig().generalStandSettings.standsInterruptSomeStandAttacks){
                interrupt = true;
            } else if (this instanceof TWAndSPSharedPowers && this.getActivePower() == PowerIndex.SPECIAL &&
                    ClientNetworking.getAppropriateConfig().timeStopSettings.timeStopIsAlwaysInterruptable){
                interrupt = true;
            } else if (interrupter instanceof Player && ClientNetworking.getAppropriateConfig().generalStandSettings.playersInterruptSomeStandAttacks){
                interrupt = true;
            } else if (interrupter instanceof Mob && ClientNetworking.getAppropriateConfig().generalStandSettings.mobsInterruptSomeStandAttacks){
                interrupt = true;
            }
        } else {
            interrupt = true;
        }

        if (interrupt){
            return canInterruptPower(sauce,interrupter);
        } else {
            return false;
        }
    }


    /**Look at where these are called for context*/
    public static void takeDeterminedKnockbackWithY2(LivingEntity user, Entity target, float knockbackStrength){
        float xRot; if (!target.onGround()){xRot=user.getXRot();} else {xRot = -2;}
        takeKnockbackWithY(target, knockbackStrength,
                Mth.sin(user.getYRot() * ((float) Math.PI / 180)),
                Mth.sin(xRot * ((float) Math.PI / 180)),
                -Mth.cos(user.getYRot() * ((float) Math.PI / 180)));

    }
    /**Look at where these are called for context*/
    public static void takeDeterminedKnockbackWithY(LivingEntity user, Entity target, float knockbackStrength){
        float xRot; if (!target.onGround()){xRot=user.getXRot();} else {xRot = -15;}
        takeKnockbackWithY(target, knockbackStrength,
                Mth.sin(user.getYRot() * ((float) Math.PI / 180)),
                Mth.sin(xRot * ((float) Math.PI / 180)),
                -Mth.cos(user.getYRot() * ((float) Math.PI / 180)));

    }
    /**Inflict knockback*/
    public static void takeKnockbackWithY(Entity entity, double strength, double x, double y, double z) {

        if (entity instanceof LivingEntity && (strength * (float) (1.0 - ((LivingEntity)entity).getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
            return;
        }
        if (MainUtil.isKnockbackImmune(entity)){
            return;
        }
        entity.hurtMarked = true;
        Vec3 vec3d2 = new Vec3(x, y, z).normalize().scale(strength);
        entity.setDeltaMovement(- vec3d2.x,
                -vec3d2.y,
                - vec3d2.z);
        entity.hasImpulse = true;
    }


    /**Inflict knockback with push upwards*/
    public static void takeKnockbackUp(Entity entity, double strength) {
        if (entity instanceof LivingEntity && (strength * (float) (1.0 - ((LivingEntity)entity).getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
            return;
        }
        if (MainUtil.isKnockbackImmune(entity)){
            return;
        }
        entity.hasImpulse = true;

        Vec3 vec3d2 = new Vec3(0, strength, 0).normalize().scale(strength);
        entity.setDeltaMovement(vec3d2.x,
                vec3d2.y,
                vec3d2.z);
    }

    public static Vec3 defaultKnockbackAngle(LivingEntity user,Entity target,float knockbackStrength) {
        Vec3 vec3d2 = new Vec3(Mth.sin(
                user.getYRot() * ((float) Math.PI / 180)),
                0,
                -Mth.cos(user.getYRot() * ((float) Math.PI / 180))).normalize().scale(knockbackStrength);
        vec3d2 = new Vec3(-vec3d2.x,
                target.onGround() ? 0.28 : 0,
                -vec3d2.z);
        return vec3d2;
    }

    public static void takeDeterminedKnockback(LivingEntity user, Entity target, float knockbackStrength){

        if (target instanceof LivingEntity && (knockbackStrength * (float) (1.0 - ((LivingEntity)target).getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
            return;
        }

        if (MainUtil.isKnockbackImmune(target)){
            return;
        }
        Vec3 vec3d2 = defaultKnockbackAngle(user,target,knockbackStrength);
        target.setDeltaMovement(vec3d2);
        target.hurtMarked = true;
        target.hasImpulse = true;
    }

    public boolean isBarraging(){
        return (this.activePower == PowerIndex.BARRAGE || this.activePower == PowerIndex.BARRAGE_CHARGE);
    }

     //Note that this doesn't necessarily apply to  rendering items.
    public boolean canCombatModeUse(ItemStack stack) {
        return canCombatModeUse(stack.getItem());
    }
    public boolean canCombatModeUse(Item item) {
        return item.isEdible() || item instanceof HarpoonItem || item instanceof TridentItem
                || item instanceof KnifeItem;
    }
    public float getBrawlPunchAngle(){
        return 5;
    }
    public SoundEvent getBrawlPunchSound(){
        double rand = Math.random();
        if (rand < 0.25){
            return ModSounds.COMBAT_PUNCH_1_EVENT;
        } else if (rand < 0.5){
            return ModSounds.COMBAT_PUNCH_2_EVENT;
        } else if (rand < 0.75){
            return ModSounds.COMBAT_PUNCH_3_EVENT;
        }
        return ModSounds.COMBAT_PUNCH_4_EVENT;
    }
    public float getBrawlPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return 0.7F;
        } else {
            return 2.0F;
        }
    }
    public float getBarrageDamagePlayer(){
        return applyComboDamage(6);
    }
    public float getBarrageDamageMob(){
        return applyComboDamage(10);
    }
    public float getBarrageFinisherStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return applyComboDamage(2);
        } else {
            return applyComboDamage(4);
        }
    }


    public float getBarrageHitStrength(Entity entity){
        float barrageLength = this.getBarrageLength();
        float power;
        if (this.getReducedDamage(entity)){
            power = getBarrageDamagePlayer()/barrageLength;
        } else {
            power = getBarrageDamageMob()/barrageLength;
        }
        power = capBarrageHitDamage(entity, power);
        return capBarrageHitDamage(entity, scaleBarrageHitDamage(entity, power));
    }

    protected float scaleBarrageHitDamage(Entity entity, float power) {
        return power;
    }

    /*Barrage hits are incapable of killing their target until the last hit*/
    private float capBarrageHitDamage(Entity entity, float power) {
        if (entity instanceof LivingEntity){
            if (power >= ((LivingEntity) entity).getHealth() && ClientNetworking.getAppropriateConfig().generalStandSettings.barragesOnlyKillOnLastHit){
                if (entity instanceof Player) {
                    power = 0.00001F;
                } else {
                    power = 0F;
                }
            }
        }
        return power;
    }
    public float getBarrageFinisherKnockback(){
        return 1.0F;
    }
    /**If you override this for any reason, you should probably call the super(). Although SP and TW override
     * this, you can probably do better*/
    public void barrageImpact(Entity entity, int hitNumber){
        if (this.isBarrageAttacking()) {
            if (bonusBarrageConditions()) {
                boolean sideHit = false;
                if (hitNumber > 1000){
                    if (!(ClientNetworking.getAppropriateConfig().generalStandSettings.barrageHasAreaOfEffect)){
                        return;
                    }
                    hitNumber-=1000;
                    sideHit = true;
                }
                boolean lastHit = (hitNumber >= this.getBarrageLength());

                if (hitNumber % 3 == 0 || lastHit){
                    self.swing(InteractionHand.MAIN_HAND, true);
                    if (lastHit) {
                        if (getPlayerPos2() == PlayerPosIndex.BARRAGE) {
                            setPlayerPos2(PlayerPosIndex.NONE);
                        }
                    }
                }
                if (entity != null) {
                    hitParticles(entity);

                    float pow;
                    float knockbackStrength = 0;
                    /**By saving the velocity before hitting, we can let people approach barraging foes
                     * through shields.*/
                    Vec3 prevVelocity = entity.getDeltaMovement();
                    if (lastHit) {
                        pow = this.getBarrageFinisherStrength(entity);
                        knockbackStrength = this.getBarrageFinisherKnockback();
                    } else {
                        pow = this.getBarrageHitStrength(entity);
                        float mn = this.getBarrageLength() - hitNumber;
                        if (mn == 0) {
                            mn = 0.015F;
                        } else {
                            mn = ((0.015F / (mn)));
                        }
                        knockbackStrength = 0.014F - mn;
                    }

                    if (sideHit){
                        pow/=4;
                        knockbackStrength/=6;
                    }

                    if (StandRushDamageEntityAttack(entity, pow, 0.0001F, this.self)) {
                        if (entity instanceof LivingEntity LE) {
                            if (lastHit) {
                                setDazed((LivingEntity) entity, (byte) 0);

                                if (!sideHit) {
                                    playBarrageEndNoise(0, entity);
                                }
                            } else {
                                setDazed((LivingEntity) entity, (byte) 3);
                                if (!sideHit) {
                                    playBarrageNoise(hitNumber, entity);
                                }
                            }
                        }
                        barrageImpact2(entity, lastHit, knockbackStrength);
                    } else {
                        if (lastHit) {
                            knockShield2(entity, 100);
                            if (!sideHit) {
                                playBarrageBlockEndNoise(0, entity);
                            }
                        } else {
                            entity.setDeltaMovement(prevVelocity);
                            playBarrageBlockNoise();
                        }
                    }
                } else {
                    if (!sideHit) {
                        playBarrageMissNoise(hitNumber);
                    }
                }

                if (lastHit) {
                    this.attackTimeDuring = -10;
                }
            } else {
                ((StandUser) this.self).roundabout$tryPowerP(PowerIndex.NONE, true);
            }
        } else {
            ((StandUser) this.self).roundabout$tryPowerP(PowerIndex.NONE, true);
        }
    }
    public void playBarrageMissNoise(int hitNumber){
        if (!this.self.level().isClientSide()) {
            if (hitNumber%2==0) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.STAND_BARRAGE_MISS_EVENT, SoundSource.PLAYERS, 0.95F, (float) (0.8 + (Math.random() * 0.4)));
            }
        }
    }
    public void playBarrageNoise(int hitNumber, Entity entity){
        if (!this.self.level().isClientSide()) {
            if (hitNumber % 2 == 0) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.STAND_BARRAGE_HIT_EVENT, SoundSource.PLAYERS, 0.9F, (float) (0.9 + (Math.random() * 0.25)));
            }
        }
    }

    public void playBarrageEndNoise(float mod, Entity entity){
        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.STAND_BARRAGE_END_EVENT, SoundSource.PLAYERS, 0.95F+mod, 1f);
        }
    }
    public void playBarrageBlockEndNoise(float mod, Entity entity){
        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.STAND_BARRAGE_END_BLOCK_EVENT, SoundSource.PLAYERS, 0.88F+mod, 1.7f);
        }
    }
    public void playBarrageBlockNoise(){
        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.STAND_BARRAGE_BLOCK_EVENT, SoundSource.PLAYERS, 0.95F, (float) (0.8 + (Math.random() * 0.4)));
        }
    }
    public void barrageImpact2(Entity entity, boolean lastHit, float knockbackStrength){
        if (entity instanceof LivingEntity){
            if (lastHit) {
                takeDeterminedKnockbackWithY(this.self, entity, knockbackStrength);
            } else {
                takeKnockbackUp(entity,knockbackStrength);
            }
        }
    }
    public int getBarrageRecoilTime(){
        return 40;
    }

    public int getComboTier(){
        int cmbo = getComboAmt();
        if (cmbo <= 9){
            return 1;
        } else if (cmbo <= 24){
            return 2;
        } else if (cmbo <= 49){
            return 3;
        }
        return 4;
    }
    public void addToCombo(Entity targ){
    }


    public int getComboAmt(){
        return 0;
    }
    public int attackTargetId = -1;
    public ResourceKey<DamageType> getPunchDamageSource(){
        return ModDamageTypes.STAND_BRAWL;
    }



    public boolean isUsingShield(LivingEntity entity) {
        if (entity.isUsingItem()) {
            InteractionHand hand = entity.getUsedItemHand();
            ItemStack item = entity.getItemInHand(hand);
            if (item.getItem() instanceof ShieldItem) {
                return true;
            }
        }
        return false;
    }
    public void swingStandHands(){

    }

    public boolean canBrawlBreakShields() {
        return true;
    }
    public long impactTimeStamp = 0;
    public void brawlPunchImpact(Entity entity) {
        if (!this.self.level().isClientSide()) {
            if (impactTimeStamp != self.level().getGameTime()) {
                impactTimeStamp = self.level().getGameTime();
                attackTargetId = 0;
                if (PowerTypes.hasHandsActive(self)){
                    refreshArms();
                    swingStandHands();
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
                        if (isUsingShield(LE) && this.canBrawlBreakShields()){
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
        this.setPowerNone();
    }
    public float applyComboDamage(float dmg){
        return dmg;
    }


    public int getBarrageLength(){
        return 30;
    }
    public int getBarrageWindup(){
        return 23;
    }
    public void updateBarrageCharge(){
        if (this.attackTimeDuring >= this.getBarrageWindup()) {
            ((StandUser) this.self).roundabout$tryPowerP(PowerIndex.BARRAGE, true);
        }
    }
    public void updateBarrage(){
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

    /**This happens every time a stand barrage hits, generally you dont want to override this unless
     * your stand's barrage operates very differently*/
    public void standBarrageHit(){
        if (this.self instanceof Player){
            if (isPacketPlayer()){
                List<Entity> listE = getTargetEntityList(this.self,3);
                int id = -1;
                if (storeEnt != null){
                    id = storeEnt.getId();
                }
                C2SPacketUtil.powersBarrageHitPacket(id, this.attackTimeDuring);
                /**
                 if (!listE.isEmpty() && ClientNetworking.getAppropriateConfig().generalStandSettings.barrageHasAreaOfEffect){
                 for (int i = 0; i< listE.size(); i++){
                 if (!(storeEnt != null && listE.get(i).is(storeEnt))) {
                 if (!(listE.get(i) instanceof StandEntity) && listE.get(i).distanceTo(this.self) < 3.5) {
                 C2SPacketUtil.standBarrageHitPacket(listE.get(i).getId(), this.attackTimeDuring + 1000);
                 }
                 }
                 }
                 }
                 **/

                if (this.attackTimeDuring == this.getBarrageLength()){
                    this.attackTimeDuring = -10;
                }
            }
        } else {
            /*Caps how far out the barrage hit goes*/
            Entity targetEntity = getTargetEntity(this.self,3);

            List<Entity> listE = getTargetEntityList(this.self,3);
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
    }
    public void refreshArms(){

    }

    public void setAttack(){
        if (HeatUtil.isArmsFrozen(self)){
            this.attackTimeMax= 12;
        } else {
            this.attackTimeMax= 7;
        }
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
    public void onJump(){
    }


    public boolean ableToSpin() {return false;}

    private int infinite_spin = 0;
    private boolean infinite_spinning = false;
    private int lastHorseId = -1;
    private float lastHorseMoveDist;
    public int getInfiniteSpin() {return infinite_spin;}
    public void setInfiniteSpin(int value) {
        infinite_spin = Mth.clamp(value,0,getMaxInfiniteSpin());
        if (infinite_spin == 0) {
            infinite_spinning = false;
        }
    }
    public int getMaxInfiniteSpin() {return 40*20;} // can be overridden for balance etc.

    public boolean isInfiniteSpinning() {return infinite_spinning;}
    public void tryInfiniteSpin(boolean forced) {
        if ( (getInfiniteSpin() >= getMaxInfiniteSpin() && !infinite_spinning) || forced) {
            onInfiniteSpinActivate(); // particles!
            infinite_spinning = true;
        }
    }
    public void onInfiniteSpinActivate() {
        this.getSelf().level().playSound(null,this.getSelf().blockPosition(),ModSounds.LEVELUP_EVENT,SoundSource.PLAYERS,1F,1F);
        sendParticlesIfPossible(self.level(),ParticleTypes.END_ROD,
                this.getSelf().getEyePosition().x, this.getSelf().getEyePosition().y, this.getSelf().getEyePosition().z,
                20, 0.4, 0.4, 0.4, 0.4);
    }
    public void tickInfiniteSpin() {
        if (ableToSpin()) {
            int delta = isInfiniteSpinning() ? -2 : -1;

            if (isInfiniteSpinning()) {
                if (this.getSelf().tickCount%10 == 0) {
                    if (!isClient()) {
                        Vec3 pos = this.getSelf().position().add(0,this.getSelf().getEyeHeight()*0.6F,0);
                        this.getSelf().level().addParticle(ModParticles.GOLDEN_SPIRAL,
                                pos.x+(Math.random()-0.5F),
                                pos.y+(Math.random()-0.5F)*2,
                                pos.z+(Math.random()-0.5F),
                                (Math.random()-0.5F), (Math.random()-0.35F), (Math.random()-0.5F));

                    }
                }
            }

            if (this.getSelf().isPassenger() && this.getSelf().getVehicle() instanceof AbstractHorse AH) {
                boolean moving = isHorseMoving(AH);
                if (AH.hurtTime == 0) {
                    if (AH.isTamed() && AH.isSaddled() && moving) {
                        delta = (this.getSelf() instanceof Player P && P.isCreative()) ? 20 : 4;
                    }
                } else {
                    delta = -4;
                }
            } else {
                this.lastHorseId = -1;
            }
            this.setInfiniteSpin(infinite_spin + delta);
            if (this.getInfiniteSpin() == 0) {
                this.infinite_spinning = false;
            } else {
                tryInfiniteSpin(false);
            }
        }
    }

    private boolean isHorseMoving(AbstractHorse horse) {
        if (!(this.getSelf() instanceof Player player) || horse.getControllingPassenger() != player) {
            this.lastHorseId = -1;
            return false;
        }

        int id = horse.getId();
        float moveDist = horse.moveDist;
        if (this.lastHorseId != id) {
            this.lastHorseId = id;
            this.lastHorseMoveDist = moveDist;
            return false;
        }

        float deltaMoveDist = moveDist - this.lastHorseMoveDist;
        this.lastHorseMoveDist = moveDist;

        boolean hasInput = Math.abs(player.xxa) > 0.01F || Math.abs(player.zza) > 0.01F;
        // large greater than movement check so that ramming your head into a wall won't count as moving
        return hasInput && deltaMoveDist > 0.2F;
    }
}
