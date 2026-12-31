package net.hydra.jojomod.stand.powers.presets;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersStarPlatinum;
import net.hydra.jojomod.stand.powers.PowersTheWorld;
import net.hydra.jojomod.stand.powers.PowersWhiteAlbum;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Objects;

public class NewPunchingStand extends NewDashPreset {
    public NewPunchingStand(LivingEntity self) {
        super(self);
    }
    @Override
    public boolean canSummonStand(){
        return true;
    }


    @Override
    public boolean interceptAttack(){
        return true;
    }
    @Override
    public boolean interceptGuard(){
        return true;
    }

    @Override
    public boolean isMiningStand() {
        return true;
    }
    public boolean consumeClickInput = false;

    public SoundEvent getLastRejectionHitSound(){
        return null;
    }

    public boolean wentForCharge = false;

    public boolean canGuard(){
        return !this.isBarraging() && !this.isClashing();
    }
    @Override
    public boolean buttonInputGuard(boolean keyIsDown, Options options) {
        if (!this.isGuarding() && canGuard()) {
            ((StandUser)this.getSelf()).roundabout$tryPower(PowerIndex.GUARD,true);
            tryPowerPacket(PowerIndex.GUARD);
            return true;
        }
        return false;
    }

    @Override
    public boolean canClash(){
        return true;
    }

    public void playKickBarrageChargeSound(){
            if (!this.self.level().isClientSide()) {
                SoundEvent barrageChargeSound = this.getBarrageChargeSound();
                if (barrageChargeSound != null) {
                    playSoundsIfNearby(SoundIndex.ALT_CHARGE_SOUND_1, 27, false);
                }
            }
    }
    public boolean setPowerKickBarrageCharge() {
        if (hasHandsOut())
            return true;
        animateStand(StandEntity.KICK_BARRAGE_WINDUP);
        this.attackTimeDuring = 0;
        playKickBarrageChargeSound();
        this.setActivePower(PowerIndex.BARRAGE_CHARGE_2);
        this.poseStand(OffsetIndex.ATTACK);
        return true;
    }
    public void kickBarrageImpact2(Entity entity, boolean lastHit, float knockbackStrength){
        if (entity instanceof LivingEntity){
            if (lastHit) {
                takeDeterminedKnockbackWithY(this.self, entity, knockbackStrength);
            } else {

                takeKnockbackWithY(entity, knockbackStrength,
                        Mth.sin(this.getSelf().getYRot() * ((float) Math.PI / 180)),
                        Mth.sin(-15 * ((float) Math.PI / 180)),
                        -Mth.cos(this.getSelf().getYRot() * ((float) Math.PI / 180)));
            }
        }
    }
    /**If you override this for any reason, you should probably call the super(). Although SP and TW override
     * this, you can probably do better*/
    public void barrageImpact(Entity entity, int hitNumber){
        if (this.activePower == PowerIndex.BARRAGE_2) {
            if (bonusBarrageConditions()) {
                boolean sideHit = false;
                if (hitNumber > 1000){
                    if (!(ClientNetworking.getAppropriateConfig().generalStandSettings.barrageHasAreaOfEffect)){
                        return;
                    }
                    hitNumber-=1000;
                    sideHit = true;
                }
                boolean lastHit = (hitNumber >= this.getKickBarrageLength());
                if (entity != null) {
                    if (entity instanceof LivingEntity && ((StandUser) entity).roundabout$isBarraging() && ((StandUser) entity).roundabout$getStandPowers().canClash()
                            && ((StandUser) entity).roundabout$getAttackTimeDuring() > -1 && !(((TimeStop)this.getSelf().level()).CanTimeStopEntity(entity))) {
                        initiateClash(entity);
                    } else {
                        hitParticles(entity);

                        float pow;
                        float knockbackStrength = 0;
                        /**By saving the velocity before hitting, we can let people approach barraging foes
                         * through shields.*/
                        Vec3 prevVelocity = entity.getDeltaMovement();
                        if (lastHit) {
                            pow = this.getKickBarrageFinisherStrength(entity);
                            knockbackStrength = this.getKickBarrageFinisherKnockback();
                        } else {
                            pow = this.getKickBarrageHitStrength(entity);
                            float mn = this.getKickBarrageLength() - hitNumber;
                            if (mn == 0) {
                                mn = 0.015F;
                            } else {
                                mn = ((0.015F / (mn)));
                            }
                            knockbackStrength = 0.014F - mn;
                        }

                        if (sideHit){
                            pow/=3;
                            knockbackStrength/=3;
                        }

                        if (StandRushDamageEntityAttack(entity, pow, 0.0001F, this.self)) {
                            if (entity instanceof LivingEntity LE) {
                                if (lastHit) {
                                    if (entity instanceof Player PE){
                                        ((IPlayerEntity) PE).roundabout$setCameraHits(-1);
                                    }
                                    if (!sideHit) {
                                        ((StandUser)LE).roundabout$setDestructionTrailTicks(80);
                                        playBarrageEndNoise(0, entity);
                                    }
                                } else {
                                    if (entity instanceof Player PE){
                                        ((IPlayerEntity) PE).roundabout$setCameraHits(2);
                                    }
                                    if (!sideHit) {
                                        playKickBarrageNoise(hitNumber, entity);
                                    }
                                }
                            }
                            kickBarrageImpact2(entity, lastHit, knockbackStrength);
                        } else {
                            if (lastHit) {

                                if (!sideHit) {
                                    playBarrageBlockEndNoise(0, entity);
                                }
                            } else {
                                playBarrageBlockNoise();
                                entity.setDeltaMovement(prevVelocity);
                            }
                        }
                    }
                } else {

                    if (!sideHit) {
                        playBarrageMissNoise(hitNumber);
                    }
                }

                if (lastHit) {
                    animateStand(StandEntity.KICK_BARRAGE_END);
                    this.attackTimeDuring = -10;
                }
            } else {
                ((StandUser) this.self).roundabout$tryPower(PowerIndex.NONE, true);
            }
        } else {
            if (this.isBarrageAttacking()) {
                if (bonusBarrageConditions()) {
                    boolean sideHit = false;
                    if (hitNumber > 1000) {
                        if (!(ClientNetworking.getAppropriateConfig().generalStandSettings.barrageHasAreaOfEffect)) {
                            return;
                        }
                        hitNumber -= 1000;
                        sideHit = true;
                    }
                    boolean lastHit = (hitNumber >= this.getBarrageLength());
                    if (entity != null) {
                        if (entity instanceof LivingEntity && ((StandUser) entity).roundabout$isBarraging() && ((StandUser) entity).roundabout$getStandPowers().canClash()
                                && ((StandUser) entity).roundabout$getAttackTimeDuring() > -1 && !(((TimeStop) this.getSelf().level()).CanTimeStopEntity(entity)) && !this.getStandUserSelf().roundabout$isPossessed()) {
                            initiateClash(entity);
                        } else {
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

                            if (sideHit) {
                                pow /= 4;
                                knockbackStrength /= 6;
                            }

                            if (StandRushDamageEntityAttack(entity, pow, 0.0001F, this.self)) {
                                if (entity instanceof LivingEntity LE) {
                                    if (lastHit) {
                                        setDazed((LivingEntity) entity, (byte) 0);

                                        if (!sideHit) {
                                            ((StandUser) LE).roundabout$setDestructionTrailTicks(80);
                                            addEXP(8, LE);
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
                                    knockShield2(entity, 200);
                                    if (!sideHit) {
                                        playBarrageBlockEndNoise(0, entity);
                                    }
                                } else {
                                    entity.setDeltaMovement(prevVelocity);
                                    playBarrageBlockNoise();
                                }
                            }
                        }
                    } else {
                        if (!sideHit) {
                            playBarrageMissNoise(hitNumber);
                        }
                    }

                    if (lastHit) {
                        animateStand(StandEntity.BARRAGE_FINISHER);
                        this.attackTimeDuring = -10;
                    }
                } else {
                    ((StandUser) this.self).roundabout$tryPower(PowerIndex.NONE, true);
                }
            } else {
                ((StandUser) this.self).roundabout$tryPower(PowerIndex.NONE, true);
            }
        }
    }
    public void playKickBarrageNoise(int hitNumber, Entity entity){
        if (!this.getSelf().level().isClientSide()) {
            if (!this.getSelf().level().isClientSide() && (((TimeStop)this.getSelf().level()).CanTimeStopEntity(entity))) {
                playBarrageBlockNoise();
            } else {
                if (hitNumber % 3 == 0) {
                    playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.STAND_BARRAGE_HIT2_EVENT, SoundSource.PLAYERS, 0.9F, (float) (0.9 + (Math.random() * 0.25)));
                }
            }
        }
    }


    public float getKickBarrageFinisherStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return 2F;
        } else {
            return 7;
        }
    }
    public float getKickBarrageHitStrength(Entity entity){
        float barrageLength = this.getKickBarrageLength();
        float power;
        if (this.getReducedDamage(entity)){
            power = 7/barrageLength;
        } else {
            power = 15/barrageLength;
        }
        /*Barrage hits are incapable of killing their target until the last hit.*/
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
    public float getKickBarrageFinisherKnockback(){
        return 1.4F;
    }
    public void updateBarrage(){
        if (this.attackTimeDuring == -2 && this.getSelf() instanceof Player) {
            ((StandUser) this.self).roundabout$tryPower(PowerIndex.GUARD, true);
        } else {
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
    }

    protected final void barrageHitFrom(LivingEntity origin, float reach, float angle) {
        if (self instanceof Player) {
            if (isPacketPlayer()) {
                C2SPacketUtil.standBarrageHitPacket(getTargetEntityId2(reach, origin, angle), attackTimeDuring);
                if (isBarraging() && attackTimeDuring == getBarrageLength()) attackTimeDuring = -10;
            }
        } else {
            barrageImpact(getTargetEntity(origin, reach, angle), attackTimeDuring);
        }
        findDeflectables();
    }

    @Override
    public int getBarrageRecoilTime(){
        return ClientNetworking.getAppropriateConfig().
                generalStandSettings.barrageRecoilCooldown;
    }
    /**Punching stands only go for barrages when facing players, because barrages will be interrupted 100% of the time
     * otherwise.*/
    @Override
    public void tickMobAI(LivingEntity attackTarget){
        tickMobPunching(attackTarget);
    }

    protected void tickMobPunching(LivingEntity attackTarget){
        if (attackTarget != null && attackTarget.isAlive()){
            if ((this.getActivePower() == PowerIndex.ATTACK || this.getActivePower() == PowerIndex.BARRAGE)
                    || attackTarget.distanceTo(this.getSelf()) <= 5){
                rotateMobHead(attackTarget);
            }

            Entity targetEntity = getTargetEntity(this.self, -1);
            if (targetEntity != null && targetEntity.is(attackTarget)) {
                if (this.attackTimeDuring <= -1) {
                    chooseMobPunchingMove(attackTarget);
                }
            }
        }
    }

    protected void chooseMobPunchingMove(LivingEntity target){
        double RNG = Math.random();
        if (RNG < 0.35 && target instanceof Player && this.activePowerPhase <= 0 && !wentForCharge){
            wentForCharge = true;
            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.BARRAGE_CHARGE, true);
        } else {
            tryMobPunch();
        }
    }

    protected void tryMobPunch(){
        if (this.activePowerPhase < this.activePowerPhaseMax || this.attackTime >= this.attackTimeMax) {
            wentForCharge = false;
            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.ATTACK, true);
        }
    }

    @Override
    public int getBarrageLength(){
        return 60;
    }

    @Override
    public float getRushDistance(){
        return getReach();
    }

    public int getExtraPunchTime(){
        return 0;
    }

    public int getMeltLevel(){
        int mult = 0;
        if (self.hasEffect(ModEffects.STAND_MELTING)) {
            MobEffectInstance melt = self.getEffect(ModEffects.STAND_MELTING);
            if (melt != null) {
                mult = melt.getAmplifier() + 1;
            }
        }
        if (HeatUtil.isArmsFrozen(self)){
            mult+=2;
        }
        return mult;
    }

    @Override
    public boolean setPowerAttack(){
        if (this.activePowerPhase >= 3){
            this.activePowerPhase = 1;
        } else {
            this.activePowerPhase++;
            if (this.activePowerPhase == 3) {
                this.attackTimeMax= ClientNetworking.getAppropriateConfig().generalStandSettings.finalStandPunchInStringCooldown
                + (getMeltLevel()*3) + getExtraPunchTime();
            } else {
                this.attackTimeMax= ClientNetworking.getAppropriateConfig().generalStandSettings.standPunchCooldown
                        + (getMeltLevel()*3) + getExtraPunchTime();
            }

        }

        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.ATTACK);
        this.setAttackTime(0);

        animateStand(this.activePowerPhase);
        poseStand(OffsetIndex.ATTACK);
        return true;
    }

    @Override
    public void updateAttack(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring > this.attackTimeMax) {
                this.attackTime = -1;
                this.attackTimeMax = 0;
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE,true);
            } else {
                int meltLevel = getMeltLevel();
                if ((this.attackTimeDuring == (5+meltLevel) && this.activePowerPhase == 1)
                        || this.attackTimeDuring == (6+meltLevel)) {
                    this.standPunch();
                }
            }
        }
    }

    public void playTheLastHitSound(){
        Byte LastHitSound = this.getLastHitSound();
        this.playStandUserOnlySoundsIfNearby(LastHitSound, 15, false,
                true);
    }

    public float getKnockbackOrNot(float kb,Entity entity){
        if (hasTangibleNerf(self,entity)){
            return 0.03F;
        }
        return kb;
    }
    public float getFirstPunchKnockback(Entity entity){
        return 0.2F;
    }
    public float getLastPunchKnockback(Entity entity){
        return 1F;
    }
    @Override
    public void punchImpact(Entity entity){
        this.setAttackTimeDuring(-10);

        if (entity != null && entity.distanceTo(self) > getReach()+1) {
            entity = null;
        }
        if (entity != null) {
            float pow;
            float knockbackStrength;
            boolean lasthit = false;
            if (this.getActivePowerPhase() >= this.getActivePowerPhaseMax()) {
                /*The last hit in a string has more power and knockback if you commit to it*/
                pow = getHeavyPunchStrengthBase(entity);
                if (didSummonPunch()) {
                    if (!MainUtil.getReducedDamage(entity)) {
                        pow += getPunchStrengthBase(entity) * 2;
                    } else {

                    }
                }
                knockbackStrength = getLastPunchKnockback(entity);
                lasthit = true;
            } else {
                pow = getPunchStrengthBase(entity);
                knockbackStrength = getFirstPunchKnockback(entity);
            }
            Vec3 vector = entity.getDeltaMovement();
            if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                if (entity instanceof LivingEntity LE){

                    if (lasthit){addEXP(2,LE);} else {addEXP(1,LE);}
                }

                if (hasTangibleNerf(self,entity)){
                    entity.hurtMarked = true;
                    entity.hasImpulse = true;
                    entity.setDeltaMovement(vector);
                } else {
                    takeDeterminedKnockback(this.self, entity, knockbackStrength);
                }
            } else {
                if (this.activePowerPhase >= this.activePowerPhaseMax) {
                    if (entity instanceof LivingEntity LE) {
                        StandPowers powers = ((StandUser) LE).roundabout$getStandPowers();
                        if (powers.interceptGuard()
                                && LE.isBlocking() && !((StandUser) LE).roundabout$isGuarding()) {
                            knockShield2(entity, 60);
                        } else {
                            if (powers instanceof PowersWhiteAlbum){
                                knockShield2(entity, 80);
                            } else {
                                knockShield2(entity, 40);
                            }
                        }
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
        float volume = 0.95F;
        if (this.activePowerPhase >= this.activePowerPhaseMax) {

            if (!this.self.level().isClientSide()) {
                playTheLastHitSound();
            }

            if (entity != null) {
                SE = getPunchLandLastSound();
                pitch = getPunchLandLastPitch();
                volume = getPunchLandLastVolume();
            } else {
                SE = ModSounds.PUNCH_2_SOUND_EVENT;
            }
        } else {
            if (entity != null) {
                SE = getPunchLandSound();
                pitch = getPunchLandPitch();
                volume = getPunchLandVolume();
            } else {
                SE = getPunchMissSound();
            }
        }

        if (!this.self.level().isClientSide()) {
            if (entity != null) {
                hitParticles(entity);
            } else {
            }
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, volume, pitch);
        }
    }



    @Override
    public boolean setPowerBarrageCharge() {
        animateStand(StandEntity.BARRAGE_CHARGE);
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE_CHARGE);
        this.poseStand(OffsetIndex.ATTACK);
        this.clashDone = false;
        playBarrageChargeSound();
        return true;
    }

    public float getPunchLandPitch(){
        return 1.1F + 0.07F * activePowerPhase;
    }
    public float getPunchLandLastPitch(){
        return 1.2F;
    }
    public float getPunchLandVolume(){
        return 0.95F;
    }
    public float getPunchLandLastVolume(){
        return 0.95F;
    }

    public SoundEvent getPunchLandSound(){
        return ModSounds.PUNCH_3_SOUND_EVENT;
    }
    public SoundEvent getPunchLandLastSound(){
        return ModSounds.PUNCH_4_SOUND_EVENT;
    }

    @Override
    public List<Byte> getPosList(){
        return humanoidPosList();
    }

    @Override
    public void setPowerBarrage() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE);
        this.poseStand(OffsetIndex.ATTACK);
        this.setAttackTimeMax(this.getBarrageRecoilTime());
        this.setActivePowerPhase(this.getActivePowerPhaseMax());
        animateStand(StandEntity.BARRAGE);
        playBarrageCrySound();
    }

    @Override
    /**Override this to set the special move*/
    public boolean setPowerOther(int move, int lastMove) {
        return false;
    }

    @Override
    public void tickStandRejection(MobEffectInstance effect){
        if (!this.getSelf().level().isClientSide()) {
            float kbs = 0;
            float pow = 0;
            boolean throwPunch = false;
            SoundEvent SE = null;
            float pitch = 0;
            if (effect.getDuration() == 13 || effect.getDuration() == 7) {
                kbs = 0.2F;
                pow = getPunchStrength(this.getSelf());
                throwPunch = true;
                SE = ModSounds.PUNCH_3_SOUND_EVENT;
                if (effect.getDuration() == 7) {
                    pitch = 1.24F;
                } else {
                    pitch = 1.17F;
                }
            } else if (effect.getDuration() == 1) {
                kbs = 1F;
                pow = getHeavyPunchStrength(this.getSelf());
                throwPunch = true;
                SE = ModSounds.PUNCH_4_SOUND_EVENT;
                pitch = 1.2F;
                if (!this.self.level().isClientSide()) {
                    Byte LastHitSound = this.getLastHitSound();
                    this.playStandUserOnlySoundsIfNearby(LastHitSound, 15, false,
                            true);
                }
            }

            if (throwPunch) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, 0.95F, pitch);
                if (StandDamageEntityAttack(this.getSelf(), pow, 0, this.self)) {
                    takeDeterminedKnockback(this.self, this.getSelf(), kbs);
                    if ((kbs *= (float) (1.0 - ((LivingEntity)this.getSelf()).getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))) <= 0.0) {
                        return;
                    }
                    if (MainUtil.isKnockbackImmune(this.getSelf())){
                        return;
                    }
                    this.getSelf().hurtMarked = true;
                    Vec3 vec3d2 = new Vec3(Mth.sin(
                            this.getSelf().getYRot() * ((float) Math.PI / 180)),
                            0,
                            -Mth.cos(this.getSelf().getYRot() * ((float) Math.PI / 180))).normalize().scale(kbs).reverse();
                    this.getSelf().setDeltaMovement(- vec3d2.x,
                            this.getSelf().onGround() ? 0.28 : 0,
                            - vec3d2.z);
                    this.getSelf().hasImpulse = true;
                }
            }
        }
    }

    public void standPunch(){
        /*By setting this to -10, there is a delay between the stand retracting*/

        if (this.self instanceof Player pl){
            if (isPacketPlayer()){
                this.attackTimeDuring = -10;
                C2SPacketUtil.standPunchPacket(getTargetEntityId(getPunchAngle()), this.activePowerPhase);
                if (this.activePowerPhase >= this.activePowerPhaseMax){
                    if (self.getMainHandItem().getItem() instanceof TieredItem
                    ){
                        pl.resetAttackStrengthTicker();
                    }
                }
            }
        } else {
            /*Caps how far out the punch goes*/
            Entity targetEntity = getTargetEntity(this.self,-1,getPunchAngle());
            punchImpact(targetEntity);
        }

    }

    public float getPunchAngle(){
        return ClientNetworking.getAppropriateConfig().generalStandSettings.basePunchAngle;
    }
    public float getImpalePunchStrength(Entity entity){
        return 0;
    }
    public float getImpaleKnockback(){
        return 1.3F;
    }

    public static final float impaleRange = 3.5F;
    public boolean airTriggered = false;
    public void impaleImpact(Entity entity){
        if (activePower == PowerIndex.POWER_1_SNEAK){
            this.setAttackTimeDuring(-20);
            if (entity != null && entity.distanceTo(self) > impaleRange+0.75F) {
                entity = null;
            }
            if (entity != null) {
                hitParticlesCenter(entity);

                float pow;
                float knockbackStrength;
                pow = getImpalePunchStrength(entity);
                knockbackStrength = getImpaleKnockback();
                if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                    if (entity instanceof LivingEntity LE) {
                        addEXP(5, LE);
                        if (MainUtil.getMobBleed(entity)) {
                            if (!airTriggered) {
                                if ((((TimeStop) this.getSelf().level()).CanTimeStopEntity(entity))) {
                                    MainUtil.makeBleed(entity, 0, 200, this.getSelf());
                                } else {
                                    MainUtil.makeBleed(entity, 2, 200, this.getSelf());
                                }
                                MainUtil.makeMobBleed(entity);
                            }
                        }
                    }
                    takeDeterminedKnockback(this.self, entity, knockbackStrength);
                } else {
                    knockShield2(entity, 100);
                }
            }

            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_1_SNEAK, ClientNetworking.getAppropriateConfig().generalStandSettings.impaleAttackCooldown);
            }
            this.setCooldown(PowerIndex.SKILL_1_SNEAK, ClientNetworking.getAppropriateConfig().generalStandSettings.impaleAttackCooldown);
            SoundEvent SE;
            float pitch = 1F;
            if (entity != null) {
                playImpaleConnectSoundExtra();
                if (airTriggered){
                    SE = ModSounds.PUNCH_4_SOUND_EVENT;
                } else {
                    SE = getImpaleSound();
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
    public void playImpaleConnectSoundExtra(){

    }

    public SoundEvent getPunchMissSound() {
        return ModSounds.PUNCH_1_SOUND_EVENT;
    }

    public SoundEvent getImpaleMissSound() {
        return ModSounds.PUNCH_2_SOUND_EVENT;
    }

    public static final byte IMPALE_NOISE = 105;
    public boolean impale(){
        StandEntity stand = getStandEntity(this.self);
        if (Objects.nonNull(stand)){

            airTriggered = (((StandUser) this.getSelf()).roundabout$getLeapTicks() > 0);
            this.setAttackTimeDuring(0);
            this.setActivePower(PowerIndex.POWER_1_SNEAK);
            playSoundsIfNearby(IMPALE_NOISE, 27, false);
            this.animateStand(StandEntity.IMPALE);
            this.poseStand(OffsetIndex.GUARD);

            return true;
        }
        return false;
    }
    public SoundEvent getImpaleSound(){
        return ModSounds.IMPALE_HIT_EVENT;

    }
    public int impaleTicks = 0;
    public int ticksUntilCanImpale = 0;
    public boolean canImpale(){
        return ticksUntilCanImpale <= 0;
    }
    public int meltIFrames = 0;
    public void tickPower(){
        if (ticksUntilCanImpale > 0){
            ticksUntilCanImpale--;
        }
        if (impaleTicks > 0){
            impaleTicks--;
        }
        if (!self.level().isClientSide()){
            if (meltIFrames > 0){
                meltIFrames--;
            }
        }
        if (self.level().isClientSide() && isPacketPlayer()){
            if (this.summonPunchTicks > 0) {
                summonPunchTicks--;
                if (summonPunchTicks <= 0){
                    C2SPacketUtil.trySingleBytePacket(PacketDataIndex.CANCEL_SUMMON_PUNCH);
                }
            }
            if (swappedNerf > 0){
                swappedNerf--;
                if (swappedNerf <= 0){
                    C2SPacketUtil.intToServerPacket(PacketDataIndex.MELEE_SWAP,0);
                }
            }
        }
        super.tickPower();
    }

    @Override
    public void renderAttackHud(GuiGraphics context, Player playerEntity,
                                int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                float flashAlpha, float otherFlashAlpha) {
        StandUser standUser = ((StandUser) playerEntity);
        boolean standOn = PowerTypes.hasStandActive(playerEntity);
        int j = scaledHeight / 2 - 7 - 4;
        int k = scaledWidth / 2 - 8;

        float attackTimeDuring = standUser.roundabout$getAttackTimeDuring();
        if (standOn && standUser.roundabout$isClashing()) {
            int ClashTime = 15 - Math.round((attackTimeDuring / 60) * 15);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);

        } else if (standOn && standUser.roundabout$getStandPowers().isBarrageAttacking() && attackTimeDuring > -1) {
            int ClashTime = 15 - Math.round((attackTimeDuring / standUser.roundabout$getStandPowers().getBarrageLength()) * 15);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);

        } else if (standOn && standUser.roundabout$getStandPowers().isBarrageCharging()) {
            int ClashTime = Math.round((attackTimeDuring / standUser.roundabout$getStandPowers().getBarrageWindup()) * 15);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);

        } else {

            int barTexture = 0;
            Entity TE = standUser.roundabout$getStandPowers().getTargetEntity(playerEntity, -1, getPunchAngle());
            float attackTimeMax = standUser.roundabout$getAttackTimeMax();
            if (attackTimeMax > 0) {
                float attackTime = standUser.roundabout$getAttackTime();
                float finalATime = attackTime / attackTimeMax;
                if (finalATime <= 1) {


                    int barTexture2 = 193;
                    if (standUser.roundabout$getActivePowerPhase() == standUser.roundabout$getActivePowerPhaseMax()) {
                        barTexture = 24;
                    } else {
                        if (TE != null) {
                            barTexture = 12;
                        } else {
                            barTexture = 18;
                            if (summonPunchTicks > 0){
                                barTexture2 = 221;
                            }
                        }
                    }


                    context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
                    int finalATimeInt = Math.round(finalATime * 15);
                    context.blit(StandIcons.JOJO_ICONS, k, j, barTexture2, barTexture, finalATimeInt, 6);


                }
            }
            if (standOn) {
                if (TE != null) {
                    if (barTexture == 0) {
                        boolean converted = false;
                        // Mob Grab range shows green
                        if (this instanceof BlockGrabPreset bgp && (this instanceof PowersStarPlatinum || this instanceof PowersTheWorld)){
                            Entity targetEntity = MainUtil.getTargetEntity(this.getSelf(), 2.1F);
                            Entity targetEntity2 = MainUtil.getTargetEntity(this.getSelf(), 5F);
                            if (targetEntity2 != null && bgp.canGrab(targetEntity2)) {
                                if (targetEntity != null && bgp.canGrab(targetEntity)) {
                                    converted = true;
                                }
                            }
                        }
                        if (!converted) {
                            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);
                        } else {
                            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 82, 15, 6);
                        }
                    }
                }
            }

            if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.meleeSwapPenalty){
            StandEntity stand = getStandEntity(this.self);
            if (stand instanceof FollowingStandEntity fse){
                if (getSwappedNerf()){
                    context.blit(StandIcons.JOJO_ICONS, k, j, 221, 0, 15, 6);
                }
            }
            }
        }
    }

    public boolean getSwappedNerf(){
        return !standOutLongEnough() && hasStandActive(self);
    }


    public int swappedNerf = 0;
    @Override
    public boolean standOutLongEnough(){
        return (swappedNerf <= 0);
    }

    /**This is called first by the server, it chooses the sfx and sends packets to nearby players*/
    public void playKickBarrageCrySound(){

    }
    public boolean setPowerKickBarrage() {

        if (hasHandsOut())
            return true;
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE_2);
        this.poseStand(OffsetIndex.ATTACK);
        playKickBarrageCrySound();
        this.setAttackTimeMax(this.getKickBarrageRecoilTime());
        this.setActivePowerPhase(this.getActivePowerPhaseMax());
        animateStand(StandEntity.KICK_BARRAGE);
        return true;
    }
    public void updateKickBarrageCharge(){
        if (this.attackTimeDuring >= this.getKickBarrageWindup()) {
            ((StandUser) this.self).roundabout$tryPower(PowerIndex.BARRAGE_2, true);
        }
    }
    @Override
    public int getKickBarrageWindup(){
        return ClientNetworking.getAppropriateConfig().generalStandSettings.kickBarrageWindup;
    }
    public int getKickBarrageRecoilTime(){
        return ClientNetworking.getAppropriateConfig().
                generalStandSettings.kickBarrageRecoilCooldown;
    }
    public void updateKickBarrage(){
        if (this.attackTimeDuring == -2 && this.getSelf() instanceof Player) {
            ((StandUser) this.self).roundabout$tryPower(PowerIndex.GUARD, true);
        } else {
            if (this.attackTimeDuring > this.getKickBarrageLength()) {
                this.attackTimeDuring = -20;
            } else {
                if (this.attackTimeDuring > 0) {
                    this.setAttackTime((getKickBarrageRecoilTime() - 1) -
                            Math.round(((float) this.attackTimeDuring / this.getKickBarrageLength())
                                    * (getKickBarrageRecoilTime() - 1)));

                    standBarrageHit();
                }
            }
        }
    }

    public float getKickBarrageChargePitch(){
        return 1/((float) this.getKickBarrageWindup() /20);
    }


    public int summonPunchTicks = 0;
    public boolean didSummonPunch() {return this.getActivePowerPhase() == this.getActivePowerPhaseMax() && summonPunchTicks > 0;}
    public void trySummonPunchCooldown() {
        this.setAttackTimeMax(this.getAttackTimeMax()+ConfigManager.getConfig().miscellaneousSettings.summonPunchBonusCooldown);
    }
    @Override
    public void onStandSummon(boolean desummon) {
        super.onStandSummon(desummon);

        if (!desummon
                && MainUtil.summonPunchIsEnabled()) {
            int t = ClientNetworking.getAppropriateConfig().experimentalSettings.summonPunchTime;
            if (this.getActivePowerPhase() != this.getActivePowerPhaseMax() && t > 0) {
                this.setActivePowerPhase((byte) 2);
            }
            if (this.getAttackTime() >= this.getAttackTimeMax() && t > 0) {
                this.setAttackTimeMax(t);
                this.summonPunchTicks = t;
                this.setAttackTime(0);
            } else if (this.getAttackTimeMax()-this.getAttackTime() < t) {
                this.setAttackTime(this.getAttackTimeMax()-t);
            }
        }
    }
}
