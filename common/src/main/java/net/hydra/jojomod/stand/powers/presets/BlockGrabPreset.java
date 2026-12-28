package net.hydra.jojomod.stand.powers.presets;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IBoatItemAccess;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.access.IMinecartItemAccess;
import net.hydra.jojomod.block.FancyLighterBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.*;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.index.OffsetIndex;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.CooldownInstance;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.item.FancyLighterItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.RoadRollerItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersStarPlatinum;
import net.hydra.jojomod.stand.powers.PowersWalkingHeart;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.client.Options;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Illusioner;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.entity.vehicle.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.DirectionalPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class BlockGrabPreset extends NewPunchingStand {
    public BlockGrabPreset(LivingEntity self) {
        super(self);
    }
    public BlockPos grabBlock = null;
    public int grabEntity = -1;
    public int freezeAttackInput = -1;

    public boolean throwObject(ItemStack item){
        int cdr = ClientNetworking.getAppropriateConfig().generalStandSettings.objectThrowCooldown;
        this.setCooldown(PowerIndex.SKILL_2, cdr);
        /***/

        Vec3 pos = new Vec3(this.self.getX(), this.self.getEyeY() - 0.1F, this.self.getZ());
        Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        if (gravD != Direction.DOWN){
            pos = RotationUtil.vecPlayerToWorld(
                    new Vec3(0, this.self.getEyeHeight() - 0.1F, 0
                    ),gravD);
            pos = new Vec3(this.self.getX()+pos.x,this.self.getY()+pos.y,this.self.getZ()+pos.z);
        }

        return ThrownObjectEntity.throwAnObject(this.self,canSnipe(),item,getShotAccuracy(),getBundleAccuracy(),getThrowAngle(),
                getThrowAngle2(),getThrowAngle3(),getCanPlace(),getThrowStyleType(),this.self.getXRot(),this.self.getYRot(),
                new Vec3(pos.x,pos.y,pos.z),true,1, true);

    }

    public byte getThrowStyleType(){
        return ThrownObjectEntity.TWTHROW;
    }

    public boolean canSnipe(){
        return false;
    }
    public float getShotAccuracy(){
        return 0.5F;
    }
    public float getBundleAccuracy(){
        return 0.5F;
    }
    public float getThrowAngle(){
        return -0.5F;
    }
    public float getThrowAngle2(){
        return 0.8F;
    }
    public float getThrowAngle3(){
        return -3.0F;
    }
    public boolean getCanPlace(){
        boolean canPlace = false;
        boolean acq = false;
        StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
        if (standEntity != null && standEntity.canAcquireHeldItem) {
            acq = true;
        }
        if (acq && !(this.getSelf() instanceof Player && ((ServerPlayer) this.getSelf()).gameMode.getGameModeForPlayer() == GameType.SPECTATOR)
                && !(this.getSelf() instanceof Player && ((ServerPlayer) this.getSelf()).gameMode.getGameModeForPlayer() == GameType.ADVENTURE)
        && this.getSelf().level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
            canPlace = true;
        }
        if(acq && standEntity.getHeldItem().is(ModItems.FANCY_LIGHTER)){
            canPlace = false;
        }
        return canPlace;
    }

    /**Charge up Time Stop*/
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos blockPos){
        if (this.canChangePower(move, forced)){
            if (move == PowerIndex.POWER_2 || move == PowerIndex.POWER_2_BONUS) {
                this.grabBlock = blockPos;
                return tryPower(move, forced);
            }
        }
        return false;
        /*Return false in an override if you don't want to sync cooldowns, if for example you want a simple data update*/
    }


    @Override
    public boolean isMiningStand() {
        if (hasBlock() || hasEntity()){
            return false;
        }
        return super.isMiningStand();
    }

    public boolean hasBlock(){
        if (((StandUser) this.getSelf()).roundabout$getStand() != null){
            if (!((StandUser) this.getSelf()).roundabout$getStand().getHeldItem().isEmpty()){
                return true;
            }
        }
        return false;
    }
    public boolean hasEntity(){
        StandUser sels = getUserData(self);
        StandEntity stand = sels.roundabout$getStand();
        if (stand != null && stand.isAlive() && !stand.isRemoved() &&
        stand.distanceTo(self) < 50){
            if (stand.getFirstPassenger() != null){
                if (stand.level().dimension() == self.level().dimension()) {
                    return true;
                }
            }
        }
        return false;
    }


    public void resetItem(){
        StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
        if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
            if (standEntity.canAcquireHeldItem) {
                this.addItem(standEntity);
            }

            if (this.getAnimation() == StandEntity.ITEM_GRAB) {
                animateStand(StandEntity.ITEM_RETRACT);
            } else {
                animateStand(StandEntity.BLOCK_RETRACT);
            }

            standEntity.setHeldItem(ItemStack.EMPTY);
        }
    }

    @Override
    public boolean setPowerGuard(){
        if (this.getSelf() instanceof Player) {
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                if (!standEntity.getHeldItem().isEmpty()) {
                    if (!this.getSelf().level().isClientSide) {
                        if (standEntity.canAcquireHeldItem) {
                            if ((this.getActivePower() == PowerIndex.POWER_2 || this.getActivePower() == PowerIndex.POWER_2_SNEAK || this.getActivePower() == PowerIndex.POWER_2_SNEAK_EXTRA)
                                    && this.getAttackTimeDuring() < 10) {
                                return false;
                            }
                            this.addItem(standEntity);
                        }

                        if (this.getAnimation() == StandEntity.ITEM_GRAB) {
                            animateStand(StandEntity.ITEM_RETRACT);
                        } else {
                            animateStand(StandEntity.BLOCK_RETRACT);
                        }

                        standEntity.setHeldItem(ItemStack.EMPTY);

                        if (this.getSelf() instanceof Player) {
                            S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                                    PacketDataIndex.S2C_INT_ATD, -10);
                        }
                        this.setAttackTimeDuring(-10);
                        this.syncActivePower();
                        return true;
                    }
                    return false;
                } else if (standEntity.getFirstPassenger() != null){
                    MainUtil.ejectInFront(standEntity);
                    animateStand(StandEntity.BLOCK_RETRACT);

                    if (this.getSelf() instanceof Player) {
                        if (!this.getSelf().level().isClientSide) {
                            S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                                    PacketDataIndex.S2C_INT_ATD, -10);
                        }
                    }
                    this.setAttackTimeDuring(-10);
                    this.setCooldown(PowerIndex.SKILL_2, 10);
                    this.syncActivePower();
                    return true;
                }
            }
        }
        return super.setPowerGuard();
    }

    @Override
    public void onActuallyHurt(DamageSource $$0, float $$1){
        if ($$0.getEntity() != null && !this.self.level().isClientSide()){


            LivingEntity stand = getStandEntity(this.self);
            if (stand != null && !stand.getPassengers().isEmpty()){
                if (this.self instanceof Player PE) {
                    int cdr = ClientNetworking.getAppropriateConfig().generalStandSettings.mobThrowInterruptCooldown;

                    setCooldown(PowerIndex.SKILL_2, cdr);
                }
                stand.ejectPassengers();
            }
        }
    }

    private int retractEndTIcks = -1;
    @Override
    public void tickPower(){
        super.tickPower();

        if (!this.getSelf().level().isClientSide) {

                StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
                if (standEntity != null) {
                    if (!standEntity.getHeldItem().isEmpty() && ((getActivePower() != PowerIndex.POWER_2 && getActivePower() != PowerIndex.POWER_2_SNEAK
                            && getActivePower() != PowerIndex.POWER_2_SNEAK_EXTRA) || (standEntity.getAnimation() != StandEntity.BLOCK_GRAB &&
                            standEntity.getAnimation() != StandEntity.ITEM_GRAB))) {
                            if (!MainUtil.isThrownBlockItem(standEntity.getHeldItem().getItem())) {
                                animateStand(StandEntity.ITEM_RETRACT);
                            } else {
                                animateStand(StandEntity.BLOCK_RETRACT);
                            }
                            if (standEntity.canAcquireHeldItem) {
                                this.addItem(standEntity);
                                standEntity.setHeldItem(ItemStack.EMPTY);
                            }
                        }
                    }

            if (hasEntity()) {
                if (standEntity != null) {
                    if (standEntity.getFirstPassenger() instanceof LivingEntity LE && LE.distanceTo(standEntity) > 40){
                        standEntity.ejectPassengers();
                    }
                    if ((getActivePower() != PowerIndex.POWER_2_EXTRA) ||
                    !isGravityNormal(self)) {
                          standEntity.ejectPassengers();
                    }
                }
            }
        }
        if (!isClient()){
            if (hardBlocker > 0){
                hardBlocker--;
            }
        }
        if (this.getSelf().isAlive() && !this.getSelf().isRemoved()) {

            if (freezeAttackInput > -1){
                freezeAttackInput--;
            }
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (!this.getSelf().level().isClientSide) {
                if (getStandUserSelf().roundabout$getTSJump() && !ClientNetworking.getAppropriateConfig().timeStopSettings.enableCarryingWhileHovering){
                    if (standEntity != null){
                        boolean passenger = standEntity.getFirstPassenger() instanceof Player;
                        if (passenger) {
                            standEntity.ejectPassengers();
                        }
                    }
                }


                if (standEntity != null && this.getActivePower() == PowerIndex.POWER_2_EXTRA &&
                        standEntity.getFirstPassenger() == null && this.getAttackTimeDuring() > -1){
                    ((StandUser)this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    animateStand(StandEntity.BLOCK_RETRACT);
                } else if (standEntity != null &&
                        (this.getActivePower() == PowerIndex.POWER_2_EXTRA ||
                                this.getActivePower() == PowerIndex.POWER_2 ||
                                this.getActivePower() == PowerIndex.POWER_2_SNEAK ||
                                this.getActivePower() == PowerIndex.POWER_2_SNEAK_EXTRA ||
                                this.getActivePower() == PowerIndex.POWER_2_BONUS
                        ) && !hasEntity() && !hasBlock() && this.getAttackTimeDuring() >= 0
                ) {
                    ((StandUser)this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    animateStand(StandEntity.IDLE);
                }


                if (getActivePower() == PowerIndex.MINING && !self.level().isClientSide()){
                    if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                        if (hasBlock()) {
                            if (standEntity.canAcquireHeldItem) {
                                this.addItem(standEntity);
                            }
                            standEntity.setHeldItem(ItemStack.EMPTY);
                        }
                        if (hasEntity()) {
                            standEntity.ejectPassengers();
                        }
                    }
                }
            }
            if (this.getAnimation() == StandEntity.BLOCK_RETRACT || this.getAnimation() == StandEntity.ITEM_RETRACT) {
                retractEndTIcks++;
                if (retractEndTIcks > 8) {
                    animateStand(StandEntity.IDLE);
                    retractEndTIcks = -1;
                }
            } else {
                retractEndTIcks = -1;
            }
            if (standEntity != null && this.getActivePower() == PowerIndex.POWER_2_EXTRA &&
                    standEntity.getFirstPassenger() != null && !(standEntity.getFirstPassenger() instanceof Player)){
                //clampRotation(standEntity.getFirstPassenger());
            }
        }
    }


    public float getGrabThrowStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return 1.1F;
        } else {
            return 6;
        }
    }

    public int hardBlocker = 0;

    @SuppressWarnings("deprecation")
    @Override
    public boolean setPowerAttack(){
        if (this.getSelf() instanceof Player) {
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                if (!standEntity.getHeldItem().isEmpty()) {
                    if (!this.getSelf().level().isClientSide) {
                            if (throwObject(standEntity.getHeldItem())) {
                                if (MainUtil.isThrownBlockItem(standEntity.getHeldItem().getItem())) {
                                    animateStand(StandEntity.BLOCK_THROW);
                                } else {
                                    animateStand(StandEntity.ITEM_THROW);
                                }
                                poseStand(OffsetIndex.FOLLOW);
                                standEntity.setHeldItem(ItemStack.EMPTY);
                                if (this.getSelf() instanceof Player) {
                                    S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                                            PacketDataIndex.S2C_INT_ATD, -10);
                                }
                                this.setAttackTimeDuring(-10);

                                return true;
                            }
                    }
                    return false;
                } else if (standEntity.getFirstPassenger() != null){

                    if (!hasEntity()){
                        standEntity.ejectPassengers();
                        return false;
                    }
                    if (this.self.level().isClientSide() && self instanceof Player pl){
                        pl.resetAttackStrengthTicker();
                    }

                    if (!this.getSelf().level().isClientSide && hardBlocker < 1) {
                        hardBlocker = 3;

                        if (!onCooldown(PowerIndex.SKILL_2)) {
                            if (getAttackTimeDuring() > 0) {
                                int cdr = 0;
                                if (this.getSelf() instanceof Player pl && pl.isCrouching()) {
                                    cdr = ClientNetworking.getAppropriateConfig().generalStandSettings.mobThrowAttackCooldown;
                                } else {
                                    cdr = ClientNetworking.getAppropriateConfig().generalStandSettings.mobThrowCooldown;
                                }

                                this.setCooldown(PowerIndex.SKILL_2, cdr);
                                Entity ent = standEntity.getFirstPassenger();

                                Vec3 vec3d = this.getSelf().getEyePosition(0);
                                Vec3 vec3d2 = this.getSelf().getViewVector(0);
                                double width = (this.getSelf().getBbWidth() * 0.6) + ent.getBbWidth() * 1.8F;
                                double y = vec3d2.y;
                                if (this.getSelf() instanceof Player pl && pl.isCrouching()) {
                                    y -= (ent.getEyeHeight() * 0.3);
                                }
                                Vec3 vec3d3 = vec3d.add(vec3d2.x * width, y * width, vec3d2.z * width);
                                standEntity.ejectPassengers();
                                boolean candoit = true;
                                for (var i = 0; i < ent.getBbHeight(); i++) {
                                    if (this.getSelf().level().getBlockState(new BlockPos(
                                            (int) vec3d3.x(), (int) (vec3d3.y + i),
                                            (int) vec3d3.z)).isSolid()) {
                                        candoit = false;
                                        break;
                                    }
                                }
                                Vec3 qVec2 = Vec3.ZERO;
                                if (candoit) {
                                    if (!vec3d3.equals(Vec3.ZERO) && vec3d3.distanceTo(this.self.position()) < 100) {
                                        qVec2 = new Vec3(vec3d3.x, vec3d3.y, vec3d3.z);
                                        ent.dismountTo(vec3d3.x, vec3d3.y, vec3d3.z);
                                    }
                                } else {
                                    qVec2 = new Vec3(this.getSelf().getX(), this.getSelf().getY(), this.getSelf().getZ());
                                    ent.dismountTo(this.getSelf().getX(), this.getSelf().getY(), this.getSelf().getZ());
                                }

                                if (ent instanceof Player) {
                                    ((IEntityAndData) ent).roundabout$setQVec2Params(qVec2);
                                }


                                int degrees = (int) (this.getSelf().getYRot() % 360);
                                int degreesY = (int) this.getSelf().getXRot();
                                float strength = 2.8F;
                                if (ent instanceof Player) {
                                    strength = 2.3F;
                                } else if (ent instanceof Boat) {
                                    strength = 6F;
                                } else if (ent instanceof Minecart) {
                                    strength = 4F;
                                }

                                if (ent instanceof LivingEntity LE) {
                                    ((StandUser) LE).roundabout$setLeapTicks(ClientNetworking.getAppropriateConfig().generalStandSettings.standThrownEntityFallDamageImmmunityTicks);
                                }

                                float ybias = (90F - Math.abs(degreesY)) / 90F;
                                if (this.getSelf() instanceof Player pl && pl.isCrouching()) {
                                    if (ent instanceof Player) {
                                        strength *= 0.8F;
                                    } else {
                                        strength *= 0.6F;
                                    }
                                    hitParticlesCenter(ent);
                                    if (DamageHandler.PenetratingStandDamageEntity(ent, getGrabThrowStrength(ent), this.getSelf())) {
                                        if ((ent instanceof Player || ((TimeStop) this.getSelf().level()).CanTimeStopEntity(ent))) {
                                            ((IEntityAndData) ent).roundabout$setQVec(new Vec3(Mth.sin(((degrees * ((float) Math.PI / 180)))),
                                                    Mth.sin(degreesY * ((float) Math.PI / 180)),
                                                    -Mth.cos((degrees * ((float) Math.PI / 180)))));
                                            ((IEntityAndData) ent).roundabout$setQVecParams(new Vec3(strength * (0.75 + (ybias / 4)),
                                                    ybias,
                                                    0.85));
                                        } else {
                                            MainUtil.takeUnresistableKnockbackWithYBias(ent, strength * (0.75 + (ybias / 4)),
                                                    Mth.sin(((degrees * ((float) Math.PI / 180)))),
                                                    Mth.sin(degreesY * ((float) Math.PI / 180)),
                                                    -Mth.cos((degrees * ((float) Math.PI / 180))),
                                                    ybias);
                                        }
                                        animateStand(StandEntity.THIRD_PUNCH);

                                        if (this.getSelf() instanceof Player) {
                                            S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                                                    PacketDataIndex.S2C_INT_ATD, -15);
                                        }
                                        poseStand(OffsetIndex.ATTACK);
                                        this.setAttackTimeDuring(-15);
                                        playSoundIfPossible(self.level(),null, ent.blockPosition(), getMobThrowNoise2(), SoundSource.PLAYERS, 1.0F, 1.18F);
                                    } else {
                                        animateStand(StandEntity.BLOCK_THROW);
                                        poseStand(OffsetIndex.FOLLOW);
                                        if (this.getSelf() instanceof Player) {
                                            S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                                                    PacketDataIndex.S2C_INT_ATD, -10);
                                        }
                                        this.setAttackTimeDuring(-10);
                                    }
                                } else {
                                    if (ent instanceof Mob && ent.getBbHeight() < 1 && ent.getPassengers().isEmpty()) {
                                        ((StandUser) ent).roundabout$setThrower(this.getSelf());
                                        ((StandUser) ent).roundabout$startAutoSpinAttack(20);
                                    }
                                    if (!this.getSelf().level().isClientSide) {
                                        if (ent instanceof NeutralMob NE && !(ent instanceof Animal) && !((ServerPlayer) this.getSelf()).isCreative()) {
                                            if (!(ent instanceof IronGolem ig && ig.isPlayerCreated()) && self.level().getDifficulty() != Difficulty.PEACEFUL) {
                                                NE.setTarget(this.getSelf());
                                            }
                                        }
                                    }
                                    playSoundIfPossible(self.level(),null, ent.blockPosition(), getMobThrowNoise(), SoundSource.PLAYERS, 1.0F, 1.3F);

                                    if ((ent instanceof Player || ent instanceof Illusioner || ((TimeStop) this.getSelf().level()).CanTimeStopEntity(ent))) {
                                        ((IEntityAndData) ent).roundabout$setQVec(new Vec3(Mth.sin(((degrees * ((float) Math.PI / 180)))),
                                                Mth.sin(degreesY * ((float) Math.PI / 180)),
                                                -Mth.cos((degrees * ((float) Math.PI / 180)))));
                                        ((IEntityAndData) ent).roundabout$setQVecParams(new Vec3(strength * (0.5 + (ybias / 2)),
                                                ybias,
                                                0.85F));

                                    } else {
                                        MainUtil.takeUnresistableKnockbackWithYBias(ent, strength * (0.5 + (ybias / 2)),
                                                Mth.sin(((degrees * ((float) Math.PI / 180)))),
                                                Mth.sin(degreesY * ((float) Math.PI / 180)),
                                                -Mth.cos((degrees * ((float) Math.PI / 180))),
                                                ybias);
                                    }
                                    animateStand(StandEntity.BLOCK_THROW);
                                    poseStand(OffsetIndex.FOLLOW);
                                    if (this.getSelf() instanceof Player) {
                                        S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                                                PacketDataIndex.S2C_INT_ATD, -10);
                                    }
                                    this.setAttackTimeDuring(-10);
                                }

                                return true;
                            }
                        }
                    } else {
                        setActivePower(PowerIndex.NONE);
                        if (standEntity.getFirstPassenger() instanceof Player || standEntity.getFirstPassenger() instanceof Illusioner){
                            int recoilTicks = ClientNetworking.getAppropriateConfig().generalStandSettings.mobThrowRecoilTicks;
                            if (recoilTicks > 0 && (activePowerPhase < getActivePowerPhaseMax() || attackTime < recoilTicks)){
                                this.setAttackTime(0);
                                this.setActivePowerPhase(getActivePowerPhaseMax());
                                this.setAttackTimeMax( recoilTicks);
                            }
                        } else {
                            int recoilTicks = ClientNetworking.getAppropriateConfig().generalStandSettings.mobNonPlayerThrowRecoilTicks;
                            if (recoilTicks > 0 && (activePowerPhase < getActivePowerPhaseMax() || attackTime < recoilTicks)){
                                this.setAttackTime(0);
                                this.setActivePowerPhase(getActivePowerPhaseMax());
                                this.setAttackTimeMax(recoilTicks);
                            }
                        }
                    }
                    return false;
                }
            }
        }
        if ((isClient() && canAttack()) || hardBlocker < 1) {
            return super.setPowerAttack();
        }
        return false;
    }
    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == PowerIndex.POWER_2){
            return this.grab();
        } else if (move == PowerIndex.POWER_2_EXTRA){
            return this.mobGrab();
        } else if (move == PowerIndex.POWER_2_SNEAK_EXTRA){
            return this.inventoryGrab();
        } else if (move == PowerIndex.POWER_2_BONUS){
            return this.placeBlock();
        }
        return super.setPowerOther(move,lastMove);
    }
    /**Charge up Time Stop*/
    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime){
            if (move == PowerIndex.POWER_2_EXTRA){
                this.grabEntity = chargeTime;
            } else if (move == PowerIndex.POWER_2_SNEAK_EXTRA) {
                this.grabInventorySlot = chargeTime;
            }
            return super.tryIntPower(move, forced, chargeTime);
    }
    @Override
    public boolean buttonInputGuard(boolean keyIsDown, Options options) {

        StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
        if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
            if (!standEntity.getHeldItem().isEmpty() &&
                    (this.getActivePower() == PowerIndex.POWER_2 || this.getActivePower() == PowerIndex.POWER_2_SNEAK || this.getActivePower() == PowerIndex.POWER_2_SNEAK_EXTRA)
                    && this.getAttackTimeDuring() < 10) {
                return false;
            } else if (standEntity.getFirstPassenger() != null &&
                    (this.getActivePower() == PowerIndex.POWER_2 || this.getActivePower() == PowerIndex.POWER_2_SNEAK || this.getActivePower() == PowerIndex.POWER_2_SNEAK_EXTRA
                            || this.getActivePower() == PowerIndex.POWER_2_EXTRA)
                    && this.getAttackTimeDuring() < 3) {
                return false;
            }
        }
        if (!this.isGuarding() && !this.isBarraging() && !this.isClashing()) {
            ((StandUser)this.getSelf()).roundabout$tryPower(PowerIndex.GUARD,true);
            tryPowerPacket(PowerIndex.GUARD);
            return true;
        }
        return false;
    }
    @Override
    public boolean canInterruptPower(DamageSource sauce, Entity interrupter){
        StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
        if (standEntity != null) {
            if (!standEntity.getHeldItem().isEmpty()) {
                if (!this.getSelf().level().isClientSide) {
                    if (standEntity.canAcquireHeldItem) {
                        this.addItem(standEntity);
                    }
                    standEntity.setHeldItem(ItemStack.EMPTY);
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    animateStand(StandEntity.IDLE);
                    this.setCooldown(PowerIndex.SKILL_2, 20);
                }
                return true;
            }
        }
        return super.canInterruptPower(sauce,interrupter);
    }

    @Override
    public void onStandSummon(boolean desummon) {
        if (!self.level().isClientSide()){
            flipArmRendering();
        }
        if (hasBlock()) {
            this.setCooldown(PowerIndex.SKILL_2, ConfigManager.getConfig().generalStandSettings.objectPocketCooldown);
            if (!self.level().isClientSide()) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().generalStandSettings.objectPocketCooldown);
            }
        }
        super.onStandSummon(desummon);
    }
    public float inputSpeedModifiers(float basis){
            StandUser standUser = ((StandUser) this.getSelf());

            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (standEntity != null) {
                if (!standEntity.getHeldItem().isEmpty()) {
                    basis *= 0.7f;
                } else if (standEntity.getFirstPassenger() != null){
                    basis *= 0.85f;
                }
            }
        return super.inputSpeedModifiers(basis);
    }


    @Override
    public boolean shouldReset(byte activeP){

        StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
        if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
            if (!standEntity.getHeldItem().isEmpty() &&
                    (this.getActivePower() == PowerIndex.POWER_2 || this.getActivePower() == PowerIndex.POWER_2_SNEAK || this.getActivePower() == PowerIndex.POWER_2_SNEAK_EXTRA)
                    && this.getAttackTimeDuring() < 10) {
                return false;
            }
        }

        return super.shouldReset(activeP);
    }

    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (keyIsDown) {
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (freezeAttackInput > -1) {
                this.freezeAttackInput = 1;
            }
            if (freezeAttackInput < 0) {
                if (hasBlock() || hasEntity()) {
                    this.freezeAttackInput = 1;
                    consumeClickInput = true;
                }
                if (this.canAttack() || ((standEntity != null && standEntity.isAlive() && !standEntity.isRemoved())
                        && !standEntity.getHeldItem().isEmpty()) || hasEntity()) {

                    if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                        if (!standEntity.getHeldItem().isEmpty() &&
                                (this.getActivePower() == PowerIndex.POWER_2 || this.getActivePower() == PowerIndex.POWER_2_SNEAK || this.getActivePower() == PowerIndex.POWER_2_SNEAK_EXTRA)
                                && this.getAttackTimeDuring() < 10) {
                            return;
                        } else if (standEntity.getFirstPassenger() != null &&
                                (this.getActivePower() == PowerIndex.POWER_2_EXTRA)
                                && this.getAttackTimeDuring() < 3) {
                            return;
                        }
                    }

                    this.tryPower(PowerIndex.ATTACK, true);
                    tryPowerPacket(PowerIndex.ATTACK);
                }
            }
        }
    }
    @Override
    public boolean cancelCollision(Entity et) {
        if (((StandUser) this.getSelf()).roundabout$getStand() != null){
            if ((((StandUser) this.getSelf()).roundabout$getStand().getFirstPassenger() != null &&
                    (((StandUser) this.getSelf()).roundabout$getStand().getFirstPassenger().is(et)))) {
                return true;
            }
        }
        return false;
    }
    @Override
    public boolean setPowerNone(){
        this.setAttackTimeDuring(-1);
        this.setActivePower(PowerIndex.NONE);
        poseStand(OffsetIndex.FOLLOW);
        if (this.getAnimation() != StandEntity.BLOCK_GRAB && this.getAnimation() != StandEntity.ITEM_GRAB && this.getAnimation() != StandEntity.ENTITY_GRAB) {
            animateStand(StandEntity.IDLE);
        }
        return true;
    }

    public boolean hold3 = false;

    public boolean isAppropriateToGrab(){
        if (this.getActivePower() != PowerIndex.POWER_2
                && (this.getActivePower() != PowerIndex.POWER_2_EXTRA || this.getAttackTimeDuring() < 0) && !hasEntity()
                && (this.getActivePower() != PowerIndex.POWER_2_SNEAK || this.getAttackTimeDuring() < 0) && !hasBlock()) {
            return true;
        }
        return false;
    }


    /**Grab ability*/
    public void blockAndEntityGrabClient(){
        if (isAppropriateToGrab()) {
            if (!this.onCooldown(PowerIndex.SKILL_2)) {
                Entity targetEntity = MainUtil.getTargetEntity(this.getSelf(), 2.1F);
                Entity targetEntity2 = MainUtil.getTargetEntity(this.getSelf(), 5F);
                if (targetEntity2 != null && canGrab(targetEntity2)) {
                    if (targetEntity != null && canGrab(targetEntity)) {
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2_EXTRA, true);
                        tryIntPowerPacket(PowerIndex.POWER_2_EXTRA, targetEntity.getId());
                    }
                } else {
                    //ModPacketHandler.PACKET_ACCESS.StandPosPowerPacket(PowerIndex.POWER_2, backwards);
                    BlockHitResult HR = getGrabBlock();
                    if (HR != null) {
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2, true);
                        tryBlockPosPowerPacket(PowerIndex.POWER_2, HR.getBlockPos());
                    }
                }
            }
        } else {
            putDownClient();
        }
    }

    public void itemGrabClient(){
        if (isAppropriateToGrab()) {
            if (!this.onCooldown(PowerIndex.SKILL_2)) {
                ItemStack stack = this.getSelf().getMainHandItem();
                if (!stack.isEmpty()) {
                    ((StandUser) this.getSelf()).roundabout$tryIntPower(PowerIndex.POWER_2_SNEAK_EXTRA, true,
                            ((Player) this.getSelf()).getInventory().selected);
                    tryIntPowerPacket(PowerIndex.POWER_2_SNEAK_EXTRA,
                            ((Player) this.getSelf()).getInventory().selected);
                }
            }
        } else {
            putDownClient();
        }
    }

    public void putDownClient(){
        if (hasBlock() || hasEntity()) {
            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2_BONUS, true);
            tryPowerPacket(PowerIndex.POWER_2_BONUS);
        }
    }


    /**Block Pos ability*/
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
    @Override
    public boolean tryPower(int move, boolean forced) {
        if (super.tryPower(move,forced)) {
            if (!this.getSelf().level().isClientSide) {
                StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
                if (standEntity != null) {
                    if (!standEntity.getHeldItem().isEmpty() && move != PowerIndex.POWER_2 && move != PowerIndex.POWER_2_SNEAK
                            && move != PowerIndex.POWER_2_SNEAK_EXTRA) {
                        if (!MainUtil.isThrownBlockItem(standEntity.getHeldItem().getItem())) {
                            animateStand(StandEntity.ITEM_RETRACT);
                        } else {
                            animateStand(StandEntity.BLOCK_RETRACT);
                        }
                        if (standEntity.canAcquireHeldItem) {
                            if ((this.getActivePower() == PowerIndex.POWER_2 || this.getActivePower() == PowerIndex.POWER_2_SNEAK || this.getActivePower() == PowerIndex.POWER_2_SNEAK_EXTRA)
                                    && this.getAttackTimeDuring() < 10) {
                                return false;
                            }
                            this.addItem(standEntity);
                            standEntity.setHeldItem(ItemStack.EMPTY);
                        }
                    } else if (standEntity.getFirstPassenger() != null && move != PowerIndex.POWER_2 && move != PowerIndex.POWER_2_SNEAK
                            && move != PowerIndex.POWER_2_SNEAK_EXTRA && move != PowerIndex.POWER_2_EXTRA){
                        MainUtil.ejectInFront(standEntity);
                        animateStand(StandEntity.BLOCK_RETRACT);
                    }
                }
            }
            return true;
        }
        return false;
    }
    public boolean isServerControlledCooldown( byte num){
        if (num == PowerIndex.SKILL_2) {
            return true;
        }
        return super.isServerControlledCooldown(num);
    }
    public void addItem(StandEntity standEntity){
        addItemLight(standEntity);

        S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().generalStandSettings.objectPocketCooldown);
        this.setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().generalStandSettings.objectPocketCooldown);
    }
    public void addItemLight(StandEntity standEntity){
        if (canAddItem(standEntity.getHeldItem(), ((Player) this.getSelf()).getInventory())) {
            ((Player) this.getSelf()).addItem(standEntity.getHeldItem());
        } else {
            ItemEntity $$4 = new ItemEntity(this.getSelf().level(), this.getSelf().getX(),
                    this.getSelf().getY() + this.getSelf().getEyeHeight(), this.getSelf().getZ(),
                    standEntity.getHeldItem());
            $$4.setPickUpDelay(40);
            $$4.setThrower(this.getSelf().getUUID());
            PowerTypes.copyPlaneOfExisting(self,$$4);
            this.getSelf().level().addFreshEntity($$4);
        }
    }

    public boolean canAddItem(ItemStack itemStack, Inventory inventory) {
        boolean bl = false;
        for (ItemStack itemStack2 : inventory.items) {
            if (!itemStack2.isEmpty() && (!ItemStack.isSameItemSameTags(itemStack2, itemStack) || itemStack2.getCount() >= itemStack2.getMaxStackSize())) continue;
            bl = true;
            break;
        }
        return bl;
    }

    @SuppressWarnings("deprecation")
    public boolean placeBlock() {
        if (!this.getSelf().level().isClientSide()) {
            if (this.hasEntity()) {
                StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
                if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                    if (standEntity.getFirstPassenger() != null) {
                        MainUtil.ejectInFront(standEntity);
                        animateStand(StandEntity.BLOCK_RETRACT);
                        if (this.getSelf() instanceof Player) {
                            S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                                    PacketDataIndex.S2C_INT_ATD, -10);
                        }
                        this.setAttackTimeDuring(-10);
                        this.setCooldown(PowerIndex.SKILL_2, 10);
                        this.syncActivePower();
                        return true;
                    }
                }
            } else {
                if (this.hasBlock() && this.attackTimeDuring >= 10) {
                    StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
                    if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                        Vec3 vec3d = this.getSelf().getEyePosition(0);
                        Vec3 vec3d2 = this.getSelf().getViewVector(0);
                        Vec3 vec3d3 = vec3d.add(vec3d2.x * 5, vec3d2.y * 5, vec3d2.z * 5);
                        BlockHitResult $$0 = this.getSelf().level().clip(new ClipContext(vec3d, vec3d3,
                                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));
                        BlockPos pos = null;
                        if (this.getSelf().level().getBlockState($$0.getBlockPos()).isSolid()){
                            pos = $$0.getBlockPos().relative($$0.getDirection());
                        }
                        if (pos != null) {
                            BlockState state = this.getSelf().level().getBlockState(pos);
                            if (standEntity.getHeldItem().getItem() instanceof BlockItem blockItem) {
                                if (getCanPlace()) {
                                    if(this.getSelf() instanceof Player plr) {
                                        if(!ClaimsCheck.canPlaceBlock(plr,pos, state)){
                                            ItemEntity itemDrop = new ItemEntity(this.getSelf().level(),this.getSelf().getX(),this.getSelf().getY(),this.getSelf().getZ(),standEntity.getHeldItem());
                                            standEntity.setHeldItem(ItemStack.EMPTY);

                                            ((StandUser)this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                                            animateStand(StandEntity.BLOCK_RETRACT);
                                            S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_2, 10);
                                            this.setCooldown(PowerIndex.SKILL_2, 10);
                                            PowerTypes.copyPlaneOfExisting(self,itemDrop);
                                            this.getSelf().level().addFreshEntity(itemDrop);
                                            return true;

                                        }
                                    }

                                    if (tryHitBlock($$0, pos, state, standEntity)) {
                                        standEntity.setHeldItem(ItemStack.EMPTY);

                                        ((StandUser)this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                                        animateStand(StandEntity.BLOCK_RETRACT);
                                        S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_2, 10);
                                        this.setCooldown(PowerIndex.SKILL_2, 10);
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean tryHitBlock(BlockHitResult $$0, BlockPos pos, BlockState state, StandEntity standEntity){

        if ((state.isAir() || state.canBeReplaced()) && !((this.getSelf() instanceof Player &&
                (((Player) this.getSelf()).blockActionRestricted(this.getSelf().level(), pos, ((ServerPlayer)
                        this.getSelf()).gameMode.getGameModeForPlayer()))) ||
                !this.getSelf().level().mayInteract(((Player) this.getSelf()), pos))){

            if (standEntity.getHeldItem().getItem() instanceof BlockItem) {
                Direction direction = $$0.getDirection();
                if (direction.getAxis() == Direction.Axis.X){
                    direction = direction.getOpposite();
                }
                if (((BlockItem) standEntity.getHeldItem().getItem()).getBlock() instanceof RotatedPillarBlock){
                    direction = $$0.getDirection();
                }
                if (((BlockItem)standEntity.getHeldItem().getItem()).place(new DirectionalPlaceContext(this.getSelf().level(),
                        pos,
                        direction, standEntity.getHeldItem(),
                        direction)) != InteractionResult.FAIL){
                    return true;
                } else {
                    if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.banDirectionalBlockPlacingFailure){
                        return true;
                    }
                }
            }

        }
        return false;
    }

    public boolean mobGrab() {
        if (!this.getSelf().level().isClientSide() && !this.hasBlock()) {
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                Entity entity = this.getSelf().level().getEntity(this.grabEntity);
                if (entity != null && this.canGrab(entity) && entity.distanceTo(self) < 3.6 && entity.invulnerableTime <= 10) {
                    if (entity instanceof RoadRollerEntity RRE && RRE.getExploded()) {
                        this.setPowerNone();
                        return false;
                    }

                    if (entity instanceof LivingEntity le && this instanceof PowersStarPlatinum){
                        if (((StandUser)entity).rdbt$getFleshBud() != null){
                                MainUtil.removeFleshBud(le);
                                return true;
                        }
                    }

                    if (entity.startRiding(standEntity)) {
                        if (entity instanceof RoadRollerEntity RRE) {
                            RRE.thrower = standEntity.getUser();
                            RRE.hasBeenBaraged = false;
                        }
                        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), getGrabNoise(), SoundSource.PLAYERS, 1.0F, 1.3F);
                        this.setActivePower(PowerIndex.POWER_2_EXTRA);
                        this.setAttackTimeDuring(0);
                        poseStand(OffsetIndex.FOLLOW_NOLEAN);
                        animateStand(StandEntity.ENTITY_GRAB);
                        return true;
                    }
                }
            }
        } else {
            this.setAttackTimeDuring(0);
            this.setActivePower(PowerIndex.POWER_2);
            return true;
        }
        this.setPowerNone();
        return false;
    }

    public boolean canGrab(Entity entity){
        if (!isGravityNormal(self)){
            return false;
        }
        if (entity.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_ALLOW_ENTITY_GRAB)
                && !(entity instanceof LivingEntity ent && MainUtil.isBossMob(ent))
                && !(entity instanceof Player pl && pl.isCreative())
                && !(entity instanceof Player ple && ple.isSleeping())
                && !(entity instanceof MinecartCommandBlock)
                && !(entity instanceof MinecartSpawner)
                && ((entity != null && ((IEntityAndData)entity).rdbt$returnPickup()))
                && !(entity instanceof Projectile)
                && !(MainUtil.resistsKnockBack(entity))
                && (!(entity instanceof StandEntity SE && !SE.canBeGrabed()))){
            if (entity instanceof Player pl && this.getSelf().getVehicle() != null && ((StandUser) pl).roundabout$getStand() != null &&
                    ((StandUser) pl).roundabout$getStand().is(this.getSelf().getRootVehicle())){
                return false;
            } else if (entity.getRootVehicle().hasPassenger(this.getSelf())){
                return false;
            }

            return true;
        }
        return false;
    }

    public double getGrabRange(){
        return ServerGamePacketListenerImpl.MAX_INTERACTION_DISTANCE;
    }

    @SuppressWarnings("deprecation")
    public boolean grab() {
        if (!this.getSelf().level().isClientSide() && !this.hasEntity()) {
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();

            if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                BlockState state = this.getSelf().level().getBlockState(this.grabBlock);
                if (MainUtil.canBlockGrab(this.getSelf(),this.grabBlock)) {

                    if (this.getSelf().level().getBlockEntity(this.grabBlock) == null) {
                        if ((this.getSelf() instanceof ServerPlayer PE &&
                                this.getSelf().level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)
                                && this.getSelf().level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING_OBTAINMENT)
                                && !(PE).blockActionRestricted(PE.level(), this.grabBlock, PE.gameMode.getGameModeForPlayer()))

                                && PE.level().mayInteract(PE, this.grabBlock)) {
                            /*This is the code where blocks that are removable are grabbed*/
                            boolean $$4 = this.getSelf().level().destroyBlock(this.grabBlock, false,this.getSelf());
                            if ($$4 && this.getSelf().level().getBlockState(this.grabBlock).isAir()) {
                                standEntity.canAcquireHeldItem = true;
                            } else {
                                standEntity.canAcquireHeldItem = false;
                            }
                        } else {
                            standEntity.canAcquireHeldItem = false;
                        }
                        if(this.getSelf().level().getBlockState(this.grabBlock).isAir() || !MainUtil.getIsGamemodeApproriateForObtainment(this.getSelf())) {

                            standEntity.setHeldItem(state.getBlock().asItem().getDefaultInstance());
                            playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), getGrabNoise(), SoundSource.PLAYERS, 1.0F, 1.3F);
                            this.setActivePower(PowerIndex.POWER_2_SNEAK);

                            this.setAttackTimeDuring(0);
                            poseStand(OffsetIndex.FOLLOW_NOLEAN);
                            animateStand(StandEntity.BLOCK_GRAB);
                            if (state.is(Blocks.GRASS_BLOCK) || (this.getSelf().level().getBlockState(this.grabBlock.above()).is(state.getBlock()) ||
                                    this.getSelf().level().getBlockState(this.grabBlock.below()).is(state.getBlock()) ||
                                    this.getSelf().level().getBlockState(this.grabBlock.north()).is(state.getBlock()) ||
                                    this.getSelf().level().getBlockState(this.grabBlock.south()).is(state.getBlock()) ||
                                    this.getSelf().level().getBlockState(this.grabBlock.east()).is(state.getBlock()) ||
                                    this.getSelf().level().getBlockState(this.grabBlock.west()).is(state.getBlock()) && !state.is(Blocks.PUMPKIN)
                                            && !(state.getBlock() instanceof StemGrownBlock) && !(state.getBlock() instanceof GlassBlock))) {

                                if (!this.getSelf().level().isClientSide) {

                                    BlockState state1 = state;
                                    if (state.is(Blocks.GRASS_BLOCK)) {
                                        state1 = Blocks.DIRT.defaultBlockState();
                                    }
                                    //((ServerLevel) this.getSelf().level()).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK,
                                    //                state1),
                                    //        this.grabBlock.getX() + 0.5, this.grabBlock.getY() + 0.5, this.grabBlock.getZ() + 0.5,
                                    //        90, 0.4, 0.4, 0.4, 0.5);
                                    //SoundEvent SE = state.getSoundType().getBreakSound();
                                    //this.getSelf().level().playSound(null, this.getSelf().blockPosition(), SE, SoundSource.BLOCKS, 4.0F, 0.7F);
                                }
                            }
                        }


                        return true;
                    }
                }
            }
        } else {
            this.setAttackTimeDuring(0);
            this.setActivePower(PowerIndex.POWER_2);
            return true;
        }
        this.setPowerNone();
        return false;
    }

    public int grabInventorySlot=1;

    public void onItemGrab(){
    }
    public boolean inventoryGrab() {
        if (!this.getSelf().level().isClientSide()) {
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved() &&
                    this.getSelf() instanceof Player) {
                ItemStack stack = ((Player)this.getSelf()).getInventory().getItem(this.grabInventorySlot);
                if (!stack.isEmpty() &&
                        !(MainUtil.isItemGrabBlacklisted(stack)) &&
                        !(stack.getItem() instanceof BlockItem
                        && (MainUtil.isBlockBlacklisted(((BlockItem)stack.getItem()).getBlock().defaultBlockState()) ||
                        ((BlockItem)stack.getItem()).getBlock() instanceof ShulkerBoxBlock || ((BlockItem)stack.getItem()).getBlock() instanceof FancyLighterBlock))) {
                    /**Boat throw*/
                    onItemGrab();
                    if (stack.getItem() instanceof BoatItem BE
                            && !(((ServerPlayer) this.getSelf()).gameMode.getGameModeForPlayer() == GameType.ADVENTURE)) {
                        Boat $$11 = ((IBoatItemAccess) BE).roundabout$getBoat(this.getSelf().level(), this.getSelf().position().add(0, 3, 0));
                        $$11.setVariant(((IBoatItemAccess) BE).roundabout$getType());
                        $$11.setYRot(this.getSelf().getYRot());
                        PowerTypes.copyPlaneOfExisting(self,$$11);
                        this.getSelf().level().addFreshEntity($$11);
                        this.getSelf().level().gameEvent(this.getSelf(), GameEvent.ENTITY_PLACE, this.getSelf().position().add(0, 3, 0));
                        if ($$11.startRiding(standEntity)) {
                            playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), getGrabNoise(), SoundSource.PLAYERS, 1.0F, 1.3F);
                            this.setActivePower(PowerIndex.POWER_2_EXTRA);
                            this.setAttackTimeDuring(0);
                            poseStand(OffsetIndex.FOLLOW_NOLEAN);
                            animateStand(StandEntity.ENTITY_GRAB);
                        }
                        /**Minecart Throw*/
                    } else if (stack.getItem() instanceof MinecartItem ME && !(stack.is(Items.TNT_MINECART))
                            && !(((ServerPlayer) this.getSelf()).gameMode.getGameModeForPlayer() == GameType.ADVENTURE)
                    && !((TimeStop) this.getSelf().level()).inTimeStopRange(self)){

                        AbstractMinecart $$7 = AbstractMinecart.createMinecart(
                                this.getSelf().level(), (double)this.getSelf().getX(),
                                (double)this.getSelf().getY() + 3, (double)this.getSelf().getZ() + 0.5,
                                ((IMinecartItemAccess)ME).roundabout$getType()
                        );

                        if (stack.hasCustomHoverName()) {
                            $$7.setCustomName(stack.getHoverName());
                        }
                        $$7.setYRot(this.getSelf().getYRot());
                        PowerTypes.copyPlaneOfExisting(self,$$7);
                        this.getSelf().level().addFreshEntity($$7);
                        this.getSelf().level().gameEvent(this.getSelf(), GameEvent.ENTITY_PLACE, this.getSelf().position().add(0,3,0));
                        if ($$7.startRiding(standEntity)) {
                            playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), getGrabNoise(), SoundSource.PLAYERS, 1.0F, 1.3F);
                            this.setActivePower(PowerIndex.POWER_2_EXTRA);
                            this.setAttackTimeDuring(0);
                            poseStand(OffsetIndex.FOLLOW_NOLEAN);
                            animateStand(StandEntity.ENTITY_GRAB);
                        }
                    } else if (stack.getItem() instanceof RoadRollerItem RR && !(((ServerPlayer) this.getSelf()).gameMode.getGameModeForPlayer() == GameType.ADVENTURE)) {
                        RoadRollerEntity roadRoller = new RoadRollerEntity(ModEntities.ROAD_ROLLER_ENTITY, this.getSelf().level());

                        roadRoller.thrower = standEntity.getUser();

                        roadRoller.setYRot(this.getSelf().getYRot());

                        roadRoller.setPos(standEntity.getX(), standEntity.getY() + standEntity.getBbHeight() * 0.5, standEntity.getZ());
                        PowerTypes.copyPlaneOfExisting(self,roadRoller);
                        this.getSelf().level().addFreshEntity(roadRoller);
                        this.getSelf().level().gameEvent(this.getSelf(), GameEvent.ENTITY_PLACE, this.getSelf().position().add(0, 3, 0));
                        if (roadRoller.startRiding(standEntity)) {
                            roadRoller.isThrown = false;
                            roadRoller.thrower = standEntity.getUser();
                            playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), getGrabNoise(), SoundSource.PLAYERS, 1.0F, 1.3F);
                            this.setActivePower(PowerIndex.POWER_2_EXTRA);
                            this.setAttackTimeDuring(0);
                            poseStand(OffsetIndex.FOLLOW_NOLEAN);
                            animateStand(StandEntity.ENTITY_GRAB);
                        }
                    } else {
                        /**Item throw*/
                        standEntity.canAcquireHeldItem = true;
                        standEntity.setHeldItem(stack.copyWithCount(1));
                        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), getGrabNoise(), SoundSource.PLAYERS, 1.7F, 1.3F);
                        this.setActivePower(PowerIndex.POWER_2_SNEAK);
                        this.setAttackTimeDuring(0);
                        poseStand(OffsetIndex.FOLLOW_NOLEAN);
                        if (MainUtil.isThrownBlockItem(stack.getItem())) {
                            animateStand(StandEntity.BLOCK_GRAB);
                        } else {
                            animateStand(StandEntity.ITEM_GRAB);
                        }
                    }
                    stack.shrink(1);
                    return true;
                }
            }
        } else {
            this.setAttackTimeDuring(0);
            this.setActivePower(PowerIndex.POWER_2);
            return true;
        }
        this.setPowerNone();
        return false;
    }
    
    public SoundEvent getGrabNoise() {
        return ModSounds.BLOCK_GRAB_EVENT;
    }

    public SoundEvent getMobThrowNoise() {
        return ModSounds.BLOCK_THROW_EVENT;
    }

    // i honestly don't know what the difference between the 2 are, if somebody does please update this comment -88superguy
    public SoundEvent getMobThrowNoise2() {
        return ModSounds.PUNCH_4_SOUND_EVENT;
    }
}
