package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.projectile.RoadRollerEntity;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.phys.*;
import org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.*;

public class PowersBlackSabbath extends NewDashPreset {
    public PowersBlackSabbath(LivingEntity self) {
        super(self);
    }

    static final byte
    CLIENT_SYNC = 100,
    CLIENT_SYNC_TARGET = 101,
    CLIENT_SYNC_TARGET_LIGHTER = 102,
    CLIENT_SYNC_REMOVE_TARGET = 103,
    CLIENT_SYNC_REMOVE_TARGET_LIST = 104,
    C2S_SYNC_DESTROY_LIST = 105,
    S2C_CLOSE_CHEST = 106,
    C2S_SYNC_PLAYER_SOUL_TYPE = 107;

    public int moveMode = 0;
    public int tickBeforeHunt = -1;
    public void setTickBeforeHunt(int tick){tickBeforeHunt = tick;}
    public List<LivingEntity> blackSabbathTargets = new ArrayList<>();

    public void cycleThroughBlackSabbathTargets(){
        if (blackSabbathTargets == null){
            blackSabbathTargets = new ArrayList<>();
        }
        List<LivingEntity> fogControlledEntities2 = new ArrayList<>(blackSabbathTargets) {};
        if (!fogControlledEntities2.isEmpty()){
            for (LivingEntity value : fogControlledEntities2) {
                if (value != null) {
                    if(!isClient()) {
                        if (value.isRemoved() || !value.isAlive() || value.isDeadOrDying() || value instanceof Player P && (P.isSpectator() || P.isCreative()) || value.is(this.getSelf()) || value instanceof StandEntity) {
                            if (this.getStandEntity(self) instanceof BlackSabbathEntity BE) {
                                BE.setMeleeInteractionTicks(-1);
                                if (MainUtil.cheapDistanceTo(BE.getX(), BE.getY(), BE.getZ(), value.getX(), value.getY(), value.getZ()) < 10) {
                                    BE.pickUpTheItemsAroundTheCadaver(value);
                                }
                            }
                            if (this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity BE) {
                                if (BE.getGrabbing() != 0) {
                                    Entity ent = BE.level().getEntity(BE.getGrabbing());
                                    if (ent != null && ent instanceof LivingEntity LE && LE.is(value)) {
                                        BE.setMeleeInteractionTicks(-1);
                                        BE.killSoul();
                                        ((StandUser) LE).roundabout$setGrabberSabbath(0);
                                    }
                                }
                            }
                            removeTargetEntities(value);
                        }
                        if (this.getStandEntity(self) instanceof BlackSabbathEntity BE) {
                            DimensionType t = BE.level().dimensionType();
                            DimensionType T = value.level().dimensionType();
                            if (t != T) {
                                if (BE.getGrabbing() != 0) {
                                    Entity ent = BE.level().getEntity(BE.getGrabbing());
                                    if (ent != null && ent instanceof LivingEntity LE && ent.is(value)) {
                                        BE.setMeleeInteractionTicks(-1);
                                        BE.killSoul();
                                        ((StandUser) LE).roundabout$setGrabberSabbath(0);
                                    }
                                }
                                removeTargetEntities(value);
                            }
                        }
                        if(value.isRemoved()){
                            if (blackSabbathTargets.isEmpty()) {
                                this.clearTargetEntities();
                                setTickDown2(40);
                                if(this.self instanceof Player) {
                                    clearTargetEntitiesOnStandDeath();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean isHunting(){
        return moveMode == 3;
    }

    public List<LivingEntity> addTargetEntities(LivingEntity LE){
        if (blackSabbathTargets == null){
            blackSabbathTargets = new ArrayList<>();
        }
        blackSabbathTargets.add(LE);
        return blackSabbathTargets;
    }
    public List<LivingEntity> removeTargetEntities(LivingEntity LE){
        if (blackSabbathTargets == null){
            blackSabbathTargets = new ArrayList<>();
        }
        blackSabbathTargets.remove(LE);
        return blackSabbathTargets;
    }
    public List<LivingEntity> clearTargetEntities(){
        blackSabbathTargets = new ArrayList<>();
        setTickDown2(40);
        return blackSabbathTargets;
    }
    public List<LivingEntity> clearTargetEntitiesOnStandDeath(){
        blackSabbathTargets = new ArrayList<>();
        S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersBlackSabbath.C2S_SYNC_DESTROY_LIST, 0);
        return blackSabbathTargets;
    }

    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower){
            case PowerIndex.POWER_1 -> {
                this.setCooldown(activePower,data);
            }
            case PowersBlackSabbath.CLIENT_SYNC -> {
                this.moveMode = data;
            }
            case PowersBlackSabbath.CLIENT_SYNC_TARGET_LIGHTER -> {
                this.EntityTargetOne = self.level().getEntity(data);
                if(self.level().getEntity(data) instanceof LivingEntity LE) {
                    this.addTargetEntities(LE);
                }
            }
            case PowersBlackSabbath.S2C_CLOSE_CHEST -> {
                active = false;
                sharedChestSelectCooldown();
                RecallClient();
            }
            case PowersBlackSabbath.C2S_SYNC_DESTROY_LIST -> {
                this.clearTargetEntities();
            }
            case PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET -> {
                    Entity ent = this.getSelf().level().getEntity(data);
                    if(ent instanceof LivingEntity lent) {
                        this.removeTargetEntities(lent);
                    }
            }
        }
        super.updatePowerInt(activePower,data);

    }

    public void setNull(){
        moveMode = 0;
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersBlackSabbath.CLIENT_SYNC, 0);
        }
    }
    public void setOne(){
        moveMode = 1;
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersBlackSabbath.CLIENT_SYNC, 1);
        }
    }
    public void setTwo(){
        moveMode = 2;
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersBlackSabbath.CLIENT_SYNC, 2);
        }
    }
    public void setThree(){
        moveMode = 3;
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersBlackSabbath.CLIENT_SYNC, 3);
        }
    }

    @Override
    public void onStandSwitch(){
        skillSwitching();
        super.onPowerSwitch();
    }
    @Override
    public void onPowerSwitch(){
        skillSwitching();
        super.onPowerSwitch();
    }
    void skillSwitching(){
        if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be){
            Entity e = be.level().getEntity(be.getGrabbing());
            if(e != null && e instanceof LivingEntity l) {
                ((StandUser)l).roundabout$setGrabberSabbath(0);
                be.killSoul();
            }
            killTargetListClient();
        }
    }

    @Override
    /**Override to add disable config*/
    public boolean isStandEnabled(){
        return ClientNetworking.getAppropriateConfig().blackSabbathSettings.enableBlackSabbath;
    }

    @Override
    public void onStandSummon(boolean desummon) {
        if(this.getSelf() instanceof Player) {
            if (!isClient()) {
                if (desummon) {
                    if (active) {
                        active = false;
                        setTickDown(10);
                        blackSelect = null;
                    }
                    if (selecting) {
                        selecting = false;
                        blackSelect = null;
                    }
                    if (moveMode == 3) {
                        setNull();
                        if(this.self instanceof Player) {
                            clearTargetEntitiesOnStandDeath();
                        }
                        killTargetListClient();
                        setTickDown2(20);
                    }
                }
                if (!desummon) {
                    if (blackSabbathTargets.isEmpty()) {
                        setNull();
                        blackSelect = null;
                    }
                }
            }
            if(this.getStandEntity(self) instanceof BlackSabbathEntity BE){
                if(BE.level().getEntity(BE.getGrabbing()) != null) {
                    ((StandUser)BE.level().getEntity(BE.getGrabbing())).roundabout$setGrabberSabbath(0);
                    BE.killSoul();
                }
            }

            if (desummon && moveMode == 2) {
                this.setCooldown(PowerIndex.SKILL_1, 40);
                this.setCooldown(PowerIndex.SKILL_2, 40);
            }

        } else {
            if(desummon){
                setNull();
            }
        }
        super.onStandSummon(desummon);
    }

    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersBlackSabbath(entity);
    }
    @Override
    public StandEntity getNewStandEntity(){
        byte skin = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skin == BlackSabbathEntity.BEACH) {
            return ModEntities.BEACH_SABBATH.create(this.getSelf().level());
        } if(skin == BlackSabbathEntity.SANTA){
            return ModEntities.SANTA_SABBATH.create(this.getSelf().level());
        } if(skin == BlackSabbathEntity.COWBOY){
            return ModEntities.COWBOY_SABBATH.create(this.getSelf().level());
        }
        return ModEntities.BLACK_SABBATH.create(this.getSelf().level());
    }

    public boolean isPlaced() {return this.getStandEntity(this.getSelf()) != null;}

    @Override
    public boolean canSummonStandAsEntity(){
        return false;
    }

    public int securityTickDown = 20;
    void setSecurityTickDown(int i){securityTickDown = i;}

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        setSkillIcon(context, x, y, 1, StandIcons.POLPO_INVENTORY, PowerIndex.SKILL_1);

        if(moveMode == 2){
            if(!blackSabbathTargets.isEmpty()) {
                if(stupidTicksSon < 1) {
                    if (!isHoldingSneak()) {
                        setSkillIcon(context, x, y, 2, StandIcons.POLPO_SELECTING_TARGET_CONFIRM, PowerIndex.SKILL_2);
                    } else {
                        setSkillIcon(context, x, y, 2, StandIcons.POLPO_SELECTING_TARGET_NULL, PowerIndex.SKILL_2);
                    }
                } else {
                    setSkillIcon(context, x, y, 2, StandIcons.POLPO_SELECTING_TARGET_UNSELECTION, PowerIndex.SKILL_2);
                }
            } else {
                setSkillIcon(context, x, y, 2, StandIcons.POLPO_SELECTING_TARGET_MODE, PowerIndex.SKILL_2);
            }
        } else if (!blackSabbathTargets.isEmpty() && moveMode < 2){
                setSkillIcon(context, x, y, 2, StandIcons.POLPO_SELECTING_TARGET_MODE_OFF, PowerIndex.SKILL_2);
        } else if (moveMode == 1 || moveMode == 0){
                setSkillIcon(context, x, y, 2, StandIcons.POLPO_SELECTING_TARGET_MODE_OFF, PowerIndex.SKILL_2);
        } else {
            if(!isHoldingSneak()) {
                setSkillIcon(context, x, y, 2, StandIcons.POLPO_SELECTING_TARGET_UNSELECTION, PowerIndex.SKILL_2);
            } else {
                setSkillIcon(context, x, y, 2, StandIcons.POLPO_SELECTING_TARGET_NULL, PowerIndex.SKILL_2);
            }
        }

        setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        setSkillIcon(context, x, y, 4, StandIcons.BITE_FINGERS_POLPO, PowerIndex.SKILL_4);

        super.renderIcons(context, x, y);
    }

    @Override
    public boolean tryPosPower(int move, boolean forced, Vec3 pos) {
        StandEntity SE = this.getStandEntity(this.getSelf());
        switch(move) {
            case PowerIndex.POWER_1 -> {
                this.active = true;
                this.setCooldown(PowerIndex.SKILL_1,20);
            }
        }
        return true;
    }

    @Override
    public void powerActivate(PowerContext context) {
        /**Making dash usable on both key presses*/
        switch (context)
        {
            case SKILL_1_NORMAL, SKILL_1_CROUCH ->{
                if(!onCooldown(PowerIndex.SKILL_1) && !isAttackIneptVisually(PowerIndex.SKILL_1, 1) && self.onGround()) {
                    blackChestClient();
                }
            }
            case SKILL_2_NORMAL, SKILL_2_CROUCH -> {
                    if(!onCooldown(PowerIndex.SKILL_2) && !isAttackIneptVisually(PowerIndex.SKILL_2, 2)) {
                        if(moveMode != 3) {
                            if (moveMode == 2 && !blackSabbathTargets.isEmpty()) {
                                if (isHoldingSneak()) {
                                    killTargetListClient();
                                    this.setCooldown(PowerIndex.SKILL_2, 15);
                                } else {
                                    confirmListClient();
                                    this.setCooldown(PowerIndex.SKILL_2, 15);
                                }
                            } else {
                                blackSelectClient();
                            }
                        } else {
                            if(isHoldingSneak()){
                                killTargetListClient();
                                this.setCooldown(PowerIndex.SKILL_2, 15);
                            } else {
                                unselectEnemyClient();
                            }
                        }
                    }
            }
            case SKILL_3_NORMAL, SKILL_3_CROUCH -> {
                dash();
            }
            case SKILL_4_NORMAL, SKILL_4_CROUCH -> {
                if(!onCooldown(PowerIndex.SKILL_4)) {
                    biteFingersClient();
                }
            }
        }
    }

    public void unselectEnemyClient(){
        tryPower(PowerIndex.POWER_3_BONUS, true);
        tryPowerPacket(PowerIndex.POWER_3_BONUS);
    }
    public void blackSelectClient(){
        sharedChestSelectCooldown();
        setSecurityTickDown(40);
                tryPower(PowerIndex.POWER_2, true);
                tryPowerPacket(PowerIndex.POWER_2);
    }
    public void confirmListClient(){
        tryPower(PowerIndex.POWER_2_EXTRA, true);
        tryPowerPacket(PowerIndex.POWER_2_EXTRA);
        if (moveMode == 2 && !blackSabbathTargets.isEmpty()) {
            if (this.isClient()) {
                this.self.playSound(ModSounds.BLACK_SABBATH_SELECT_CONFIRM_EVENT, 10F, 0.85F);
            }
        }
    }
    public void blackChestClient(){
        sharedChestSelectCooldown();
        setSecurityTickDown(40);
            Vec3 blockHitResult = self.position();
            if (blockHitResult != null) {
                tryPosPower(PowerIndex.POWER_1, true, blockHitResult);
                tryPosPowerPacket(PowerIndex.POWER_1, blockHitResult);
            }
    }

    public void sharedChestSelectCooldown(){
        this.setCooldown(PowerIndex.SKILL_1, 40);
        this.setCooldown(PowerIndex.SKILL_2, 40);
    }

    public int cooldownFinger = ClientNetworking.getAppropriateConfig().blackSabbathSettings.fingerBiteCooldown;
private int stupidTicksSon = -1;
private void setStupidTicksSon(int ticks){stupidTicksSon = ticks;}

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move)
        {
            case PowerIndex.POWER_2 -> {
                this.selecting = true;
                return two();
            }
            case PowerIndex.POWER_2_EXTRA -> {
                this.selecting = false;
                if(this.blackSelect != null) {
                    this.blackSelect.forceDespawnSet = true;
                    setTickBeforeHunt(20);
                }
                setStupidTicksSon(8);
            }
            case PowerIndex.POWER_2_BONUS -> {
                setNull();
            }
            case PowerIndex.POWER_3_BONUS -> {
                unselectClient();
            }
            case PowerIndex.POWER_4 -> {
                if(this.getSelf().getHealth() > 1) {
                    return biteFingers(this.self);
                }
            }
        }
        return super.setPowerOther(move,lastMove);
    }

    private void biteFingersClient(){
        if (!this.onCooldown(PowerIndex.SKILL_4) && !isAttackIneptVisually(PowerIndex.SKILL_4, 4)) {
            this.setCooldown(PowerIndex.SKILL_4, cooldownFinger);
            this.tryPower(PowerIndex.POWER_4, true);
            tryPowerPacket(PowerIndex.POWER_4);
        }
    }
    public StandEntity blackSelect = null;
    public boolean two(){
        Vec3 lvec = getLookAngleChest(self.getYRot(), self);
        Position pn = this.self.getEyePosition().add(lvec.scale(-0.90F));
        if(moveMode == 0) {
            if (!this.getSelf().level().isClientSide()) {
                if (blackSelect == null || blackSelect.isRemoved()){
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BLACK_SABBATH_SUMMON_EVENT, SoundSource.PLAYERS, 0.9F, 0.75F);
                    StandEntity stand = this.getNewStandEntity();
                    if (stand != null) {
                        blackSelect = stand;
                        if (stand instanceof BlackSabbathEntity BE) {
                            Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
                            BE.absMoveTo(pn.x(), this.self.getY() + (this.self.getBbHeight() / 2.45F), pn.z());
                            BE.setMaster(this.self);
                            BE.setYRot((self.getYRot() % 360) - 180);
                            BE.setSkin(((StandUser) this.getSelf()).roundabout$getStandSkin());
                            this.getStandUserSelf().roundabout$standMount(BE);
                            BE.setShouldFloat(false);
                            BE.setShouldSelect(true);
                            BE.setDeltaMovement(Vec3.ZERO);
                            self.setDeltaMovement(Vec3.ZERO);
                            BE.incFadeOut((byte) 1);
                            PowerTypes.copyPlaneOfExisting(self,BE);
                            BE.setBsAnimations((byte)3);
                            this.self.level().addFreshEntity(BE);
                        }
                    }
                }
            }
        } else {
            if (!this.getSelf().level().isClientSide()) {
                blackSelect.forceDespawnSet = true;
                playSoundIfPossible(self.level(),null, this.self.getX(), this.self.getY(),
                        this.self.getZ(), ModSounds.RATT_DEPLACE_EVENT, this.self.getSoundSource(), 1F, 1.1F);
            }
        }
        return true;
    }
    private boolean biteFingers(LivingEntity ojiroSasame){
        if(this.self.isAlive()) {
            if (!isClient()) {
                if(ojiroSasame instanceof Player P && (!P.isCreative() || P.isSpectator())) {
                    ojiroSasame.hurt(ModDamageTypes.of(ojiroSasame.level(), DamageTypes.GENERIC_KILL), 1F);
                } if(ojiroSasame instanceof ServerPlayer P && (!P.isCreative() || P.isSpectator())){
                    this.eatFingerServer();
                    playSoundIfPossible(self.level(),ojiroSasame,SoundEvents.GENERIC_EAT, SoundSource.PLAYERS, 0.85F, 1.0F);
                }
                ItemEntity $$4 = new ItemEntity(ojiroSasame.level(), ojiroSasame.getX(),
                        ojiroSasame.getY() + ojiroSasame.getBbHeight() - 0.20, ojiroSasame.getZ(),
                        ModItems.FANCY_LIGHTER.getDefaultInstance());
                if($$4.getItem().getItem() instanceof FancyLighterItem FI && this.getSelf() instanceof ServerPlayer P){
                    FI.stuff($$4.getItem(), P);
                }
                $$4.setPickUpDelay(0);
                $$4.setDeltaMovement(Vec3.ZERO);
                PowerTypes.copyPlaneOfExisting(self,$$4);
                ojiroSasame.level().addFreshEntity($$4);
            }
        }
         return true;
    }
    public boolean checkIfBposIsInDark(Vec3 bla){
        Entity $$0 = this.getSelf();
        BlockPos pos = new BlockPos((int)bla.x,(int)  bla.y,(int)  bla.z);
        long timeOfDay = $$0.level().getDayTime() % 24000L;
        BlockPos yes = new BlockPos((int)bla.x,(int)  bla.y + 1,(int)  bla.z);
        boolean isDay = timeOfDay < 12555L || timeOfDay > 23470;
        if($$0.level().getBrightness(LightLayer.BLOCK, pos) < 13){
            if(isDay){
                if ($$0.level().isRaining() || $$0.level().isThundering()){
                    return true;
                } else if ( $$0.level().getBrightness(LightLayer.SKY, yes) < 15){
                    return true;
                }else {
                    return false;
                }
            } else if (!isDay){
                return true;
            } else {
                return false;
            }
        }
        return  false;
    }
    public int fingerEatingTick = 0;
    private  void setFingerEatingTick(int tick){fingerEatingTick = tick;}
    public void eatFingerServer(){
            if (self instanceof ServerPlayer pl){
                setFingerEatingTick(16);
                ((IPlayerEntity)pl).roundabout$SetPoseEmote((byte) 37);
            }
    }
    @Override
    public void tickMobAI(LivingEntity attackTarget){
        if(attackTarget != null && !attackTarget.is(self) && !(attackTarget instanceof FallenMob)){
            if(!blackSabbathTargets.contains(attackTarget)) {
                if (blackSabbathTargets.isEmpty()) {
                    this.blackSabbathTargets.add(attackTarget);
                } else {
                    this.blackSabbathTargets.add(attackTarget);
                }

            }
            if(this.getStandEntity(self) == null && !blackSabbathTargets.isEmpty() && tickBeforeHunt < 1){
                this.setTickBeforeHunt(20);
                moveMode = 3;
                setStupidTicksSon(8);
            }
        }
        if(this.getSelf() instanceof AbstractIllager || this.getSelf() instanceof Raider || this.getSelf() instanceof Witch){
            List<Villager> lvent = this.self.level().getEntitiesOfClass(Villager.class, this.getSelf().getBoundingBox().inflate(40), (livingEntity) -> {
                return true;
            });
            if (lvent != null && !lvent.isEmpty()) {
                for (LivingEntity value : lvent) {
                    if (value.hasLineOfSight(this.getSelf())) {
                        if (!(value instanceof StandEntity || value instanceof RoadRollerEntity)) {
                            this.blackSabbathTargets.add(attackTarget);
                        }
                    }
                }
            }
        }
    }
    @Override
    public void tickStandRejection(MobEffectInstance effect) {
        if (!this.getSelf().level().isClientSide()) {
            if (effect.getDuration() == 50) {
                playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BLACK_SABBATH_HURT_EVENT, SoundSource.PLAYERS, 0.5F, 1F);
                self.hurt(ModDamageTypes.of(this.self.level(), ModDamageTypes.STAND), 4f);
            }
            if(effect.getDuration() > 35 && effect.getDuration() < 65){
                if(this.self.onGround()) {
                    ((ServerLevel) self.level()).addParticle(
                            ModParticles.BLACK_SABBATH_MOVING_RIPPLE,
                            self.getX(),
                            self.getY() + 0.05f,
                            self.getZ(),
                            0.0, 0.0, 0.0
                    );
                }
            }
        }
    }
    @Override
    public boolean tryPower(int move, boolean forced) {
        switch (move) {
            case PowerIndex.POWER_1_BONUS -> {
                active = false;
                if (this.getStandEntity(this.getSelf()) != null) {
                    if (!this.getStandEntity(this.getSelf()).forceDespawnSet) {
                        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.RATT_DEPLACE_EVENT, SoundSource.PLAYERS, 0.5F, 1F);
                    }
                    if(this.getStandEntity(self) instanceof BlackSabbathEntity b){
                        b.setTickDownSecond(10);
                    }
                }
                setTickDown(10);
            }
            case PowerIndex.POWER_2_BONUS -> {
                selecting = false;
                if (this.getStandEntity(this.getSelf()) != null) {
                    this.getStandEntity(self).forceDespawn(true);
                }
            }
        }
        return super.tryPower(move, forced);
    }

    private BlockPos getValidPlacement(){
        Direction gravityDirection = GravityAPI.getGravityDirection(self);
        Vec3 lvec = Vec3.ZERO;
        Position pn = Vec3.ZERO;
        BlockPos bpos = BlockPos.containing(Vec3.ZERO);
        BlockPos bposExtra = BlockPos.containing(Vec3.ZERO);
        var blockState = this.self.level().getBlockState(bpos);
        var blockState2 = this.self.level().getBlockState(bposExtra);
        if(gravityDirection == Direction.DOWN) {
            lvec = getLookAngleChest(self.getYRot(), self);
            pn = self.getEyePosition().add(lvec.scale(1));
             bpos = BlockPos.containing(pn.x(), Math.round(self.getY()), pn.z());
            bposExtra = BlockPos.containing(pn.x(), Math.round(self.getY()) - 1, pn.z());
            if (this.self.level().getBlockState(bpos.below()).isSolid()) {
                setShouldBSummonBot(false);
                return bpos;
            } else if (this.self.level().getBlockState(bposExtra.below()).isSolid()) {
                setShouldBSummonBot(true);
                return bposExtra;
            }
        }
        if ((!blockState.canOcclude() || blockState.isAir()) && (!blockState2.canOcclude() || blockState2.isAir())) {
            return null;
        }
        return null;
    }
    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        Direction gravityDirection = GravityAPI.getGravityDirection(self);
        if(slot == 4 && this.getSelf().getHealth() <= 1) {
            return  true;
        }
        if (slot == 2 && ((!checkIfBposIsInDark(self.position()) && !(moveMode == 3) || this.getStandEntity(self) != null && moveMode != 2 && moveMode != 3|| this.securityTickDown > 1 && this.blackSabbathTargets.isEmpty()))) {
            return true;
        }
        if(slot == 1 && (!checkIfBposIsInDark(self.position()) || getValidPlacement() == null || self.isSwimming() || this.getStandEntity(self) != null || this.moveMode == 3 || this.securityTickDown > 1 || gravityDirection != Direction.DOWN)){
            return true;
        }
        return super.isAttackIneptVisually(activeP, slot);
    }
    public double getBaseDistance(){
        return 6D;
    }
    public boolean active = false;
    public boolean selecting = false;
    boolean shouldBSummonBot = false;
    void setShouldBSummonBot(boolean a){shouldBSummonBot = a;}
    public int tickDown = 10;
    void setTickDown(int t){tickDown = t;}
    public int tickDown2 = -10;
    public void setTickDown2(int ta){tickDown2 = ta;}
    public int visionTicks = 10;
    int tooFarTicks = 0;
    @Override
    public void tickPower() {
        if(fingerEatingTick > 0){
            fingerEatingTick--;
        } if (fingerEatingTick == 1) {
            if (self instanceof ServerPlayer pl) {
                this.setAttackTimeDuring(0);
                ((IPlayerEntity) pl).roundabout$SetPoseEmote((byte) 0);
            }
        }

        if(this.getStandEntity(self) == null && moveMode != 0 && moveMode != 3){
            setNull();
        }

        if(this.securityTickDown > 0){
            securityTickDown--;
        }

        if (this.getStandEntity(self) == null && this.getSelf().isAlive() && active) {
            if (PowerTypes.hasStandActive(self)) {
                if (!isClient()) {
                        if (this.getSelf().position() != null) {
                            placeBlackChest(this.getSelf().position());
                        }
                }
            }
        }

        if(tickBeforeHunt > 0){
            tickBeforeHunt--;
            if(tickBeforeHunt == 1){
                if(!this.isClient() && this.spawnTarget() != null && this.self.level() instanceof ServerLevel sl){
                    if(spawnTarget() != null && findBlackSabbathSpawnPosition(sl,spawnTarget(), getBaseDistance()) != null) {
                            createTheMightyHunterOfTheShadows((findBlackSabbathSpawnPosition(sl, spawnTarget(), getBaseDistance())));
                    } else {
                        if(findBlackSabbathSpawnPosition(sl, spawnTarget(), getBaseDistance()) != null){
                        Vec3 vec3 = new Vec3(findBlackSabbathSpawnPosition(sl, spawnTarget(), getBaseDistance()).x, findBlackSabbathSpawnPosition(sl, spawnTarget(), getBaseDistance()).y, findBlackSabbathSpawnPosition(sl, spawnTarget(), getBaseDistance()).z);
                        if(vec3 != null){
                            createTheMightyHunterOfTheShadows(vec3);
                        } else {
                            setNull();
                            if(this.getSelf() instanceof Player PE){
                                PE.displayClientMessage(Component.translatable("text.roundabout.failed_black_sabbath_summon"), true);
                            }
                            return;
                        }
                    } else {
                            setNull();
                            if(this.getSelf() instanceof Player PE){
                                PE.displayClientMessage(Component.translatable("text.roundabout.failed_black_sabbath_summon"), true);
                            }
                            return;
                        }
                    }
                }
            }
        }

        if(this.getStandEntity(self) != null){
            if (this.getStandEntity(self) instanceof BlackSabbathEntity bs) {
                    if (moveMode == 3 && bs.getMoveMode() == 1 && (!this.isClient() && !bs.getThrowable())) {
                        if (!bs.getTridentLoyalty()) {
                            killTargetListServerToClient();
                        }
                    }
                    if (moveMode == 3 && (this.blackSabbathTargets.isEmpty())) {
                        if (tickDown2 == -10) {
                                bs.setHunting(false);
                                setTickDown2(40);
                        }
                    }
            }
        }
        if(moveMode == 3){
            if(this.getStandEntity(self) instanceof BlackSabbathEntity BE && !this.isHunting()){
                BE.setHunting(false);
            }
        }
        if(tickDown2 >= -9){
            tickDown2--;
            if(tickDown2 == 35){
                if(this.getStandEntity(self) != null) {
                    this.getStandEntity(self).forceDespawnSet = true;
                }
            }
            if(tickDown2 == 15){
                if(this.getStandEntity(self) != null && this.getStandEntity(self).getHealth() <= 0) {
                    if(this.getSelf() instanceof Player) {
                        clearTargetEntitiesOnStandDeath();
                    } else {
                        clearTargetEntities();
                    }
                }
                if(!(this.getSelf() instanceof Player)){
                    moveMode = 0;
                }
                setNull();
            }
        }

        if(stupidTicksSon > 0){
            stupidTicksSon--;
            if (stupidTicksSon == 1){
                setThree();
                moveMode = 3;
            }
        }

        if (this.self.level().isClientSide()) {
            if (isPacketPlayer()) {
                if (moveMode == 2) {
                    if (visionTicks > -1) {
                        visionTicks--;
                    }
                } else {
                    if (visionTicks < 10) {
                        visionTicks++;
                    }
                }


                if (ClientNetworking.getAppropriateConfig().miscellaneousSettings.vampireUsesPotionEffectForNightVision) {
                    if (moveMode == 2) {
                        if (!this.getSelf().hasEffect(MobEffects.NIGHT_VISION)) {
                            this.getSelf().addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, -1, 20, false, false), null);
                        }
                    } else {
                        MobEffectInstance ME = this.getSelf().getEffect(MobEffects.NIGHT_VISION);
                        if (ME != null && ME.isInfiniteDuration() && ME.getAmplifier() == 20) {
                            this.getSelf().removeEffect(MobEffects.NIGHT_VISION);
                        }
                    }
                } else {
                    MobEffectInstance ME = this.getSelf().getEffect(MobEffects.NIGHT_VISION);
                    if (ME != null && ME.isInfiniteDuration() && ME.getAmplifier() == 20) {
                        this.getSelf().removeEffect(MobEffects.NIGHT_VISION);
                    }
                }
            }
        }
        if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be){
            if(be.getGrabbing() != null) {
                if (getGrabbed() != be.level().getEntity(be.getGrabbing())) {
                    if (be.level().getEntity(be.getGrabbing()) instanceof LivingEntity l){
                        setGrabbed(l);
                }
                }
            }
        }

        if(this.getStandEntity(self) == null && this.getGrabbedSoul() != null){
            if(this.getGrabbedSoul() instanceof StandEntity se){
                se.forceDespawn(true);
            }
        }

        if(this.getStandEntity(self) == null){
            if(moveMode != 0 && moveMode != 3) {
                setNull();
                active = false;
            }

            if(this.getGrabbed() != null){
                setGrabbed(null);
                if(getGrabbedSoul() != null && getGrabbedSoul() instanceof StandEntity se){
                    se.forceDespawn(true);
                }
            }
        } else {
            if(active && moveMode == 0){
                setOne();
            }
            if(selecting && moveMode == 0){
                setTwo();
            }
        }

        if(self instanceof Player PL) {
            if (self != null && this.getStandEntity(self) instanceof BlackSabbathEntity BSE) {
                if(active){
                    if(tickDown > 1){
                        tickDown--;
                        if (tickDown == 1){
                            BSE.openCustomInventoryScreen(PL);
                        }
                    }
                    if(!checkIfBposIsInDark(self.position())){
                        this.active = false;
                        this.RecallClient();
                    }
                }
                if(selecting){
                    if(!checkIfBposIsInDark(self.position())){
                        playSoundIfPossible(self.level(),null, this.self.getX(), this.self.getY(),
                                this.self.getZ(), ModSounds.RATT_DEPLACE_EVENT, this.self.getSoundSource(), 1F, 1.1F);
                        this.selecting = false;
                        BSE.forceDespawn(true);
                    }
                }
            }
        }
        if(active && this.getStandEntity(self) != null){
            if(this.getStandEntity(self).tickCount % 6 == 0) {
                this.getStandEntity(self).level().addParticle(
                        ModParticles.BLACK_SABBATH_IDLE_RIPPLE,
                        this.getStandEntity(self).getX(),
                        this.getStandEntity(self).getY() + 0.05,
                        this.getStandEntity(self).getZ(),
                        0.0, 0.0, 0.0
                );
            }
        }

if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be) {
    DimensionType t = be.level().dimensionType();
    DimensionType T = this.getSelf().level().dimensionType();
    if (t != T) {
        if (moveMode != 0) {
            be.forceDespawn(true);
            active = false;
            if(moveMode == 2){
                this.selecting = false;
            }
            if(moveMode == 3){
                if (be.getGrabbing() != 0) {
                    Entity ent = be.level().getEntity(be.getGrabbing());
                    if (ent != null && ent instanceof LivingEntity LE) {
                        be.setMeleeInteractionTicks(-1);
                        be.killSoul();
                        ((StandUser) LE).roundabout$setGrabberSabbath(0);
                    }
                }
                if(this.self instanceof Player) {
                    this.clearTargetEntitiesOnStandDeath();
                }
            }
            setNull();
        }
    }
}

        if(isClient()){
            StandEntity s = this.getStandEntity(this.getSelf());
            if(s != null && s instanceof BlackSabbathEntity BE){
                if(BE.targetSabbath() instanceof Player p){
                    System.out.println(BE.isWideSkin(p));
                    int slim = BE.isWideSkin(p) ? 1 : 0;

                    if(BE.isWideSkin(p) != BE.getSlimSoul()) {
                        tryIntPower(PowersBlackSabbath.C2S_SYNC_PLAYER_SOUL_TYPE, true, slim);
                        tryIntPowerPacket(PowersBlackSabbath.C2S_SYNC_PLAYER_SOUL_TYPE, slim);
                    }

                }
            }
        }

        if(this.getStandEntity(this.getSelf()) != null) {
            DimensionType t = this.getStandEntity(this.getSelf()).level().dimensionType();
            DimensionType T = this.getSelf().level().dimensionType();


            if (t != T) {
                ((StandUser) this.self).roundabout$setActive(false);
                this.getStandEntity(this.getSelf()).discard();
                setNull();
            }

            if(this.getStandEntity(this.getSelf()) instanceof BlackSabbathEntity BE){
                if(BE.targetSabbath() != null && (MainUtil.cheapDistanceTo(BE.getX(), BE.getY(), BE.getZ(), BE.targetSabbath().getX(), BE.targetSabbath().getY(), BE.targetSabbath().getZ()) > 30 || BE.isStuck)){
                    if(BE.getUnrender()){
                        if(tooFarTicks <= 100) {
                            tooFarTicks++;
                            if(tooFarTicks == 99) {
                                LivingEntity ts = null;
                                if(BE.targetSabbath() != null) {
                                    ts = BE.targetSabbath();
                                }
                                if(!this.isClient() && this.self.level() instanceof ServerLevel sl) {
                                    if(findBlackSabbathSpawnPosition(sl, ts, getBaseDistance()) != null) {
                                        spawnTp(ts);
                                    }
                                }
                            }
                        }
                        if(BE.isStuck){
                            LivingEntity ts = null;
                            if(BE.targetSabbath() != null) {
                                ts = BE.targetSabbath();
                            } else if (!this.blackSabbathTargets.isEmpty()){
                               ts =  spawnTarget();
                            }
                            if(ts != null) {
                                if (!this.isClient() && this.self.level() instanceof ServerLevel sl) {
                                    spawnTp(ts);
                                }
                            }
                        }
                    }
                } else {
                    if(tooFarTicks != 0){
                        tooFarTicks = 0;
                    }
                }
            }
        }
        getValidPlacement();
        cycleThroughBlackSabbathTargets();
        super.tickPower();
    }
    LivingEntity grabbedSoul = null;
    public void setGrabbedSoul(Entity ent){
        if(ent instanceof LivingEntity lent){grabbed = lent;}else if (ent == null){grabbed = null;}
    }
    private LivingEntity getGrabbedSoul(){
        return grabbedSoul;
    }
    LivingEntity grabbed = null;
    private LivingEntity getGrabbed(){
        return grabbed;
    }
    private void setGrabbed(Entity ent){
        if(ent instanceof LivingEntity lent){grabbed = lent;}else if (ent == null){grabbed = null;}
    }

    void spawnTp(LivingEntity le){
        if(!this.isClient() && this.self.level() instanceof ServerLevel sl) {
            if(findBlackSabbathSpawnPosition(sl, le, getBaseDistance()) != null) {
                if (this.getStandEntity(this.getSelf()) != null && this.getStandEntity(this.getSelf()) instanceof BlackSabbathEntity BE) {
                    BE.discard();
                }
                createTheMightyHunterOfTheShadows((findBlackSabbathSpawnPosition(sl, le, getBaseDistance())));
            }
        }
    }

    boolean sealStandPenalty = false;
    int lostHp = 0;

    public void tickPowerEnd() {
        if (blackSelect != null && this.getStandEntity(self) != null) {
            if (!this.self.level().isClientSide()) {
                //blackRotation((BlackSabbathEntity) this.getStandEntity(self));
                int difference = (int) this.getStandEntity(self).getMaxHealth() - (int) this.getStandEntity(self).getHealth();
                lostHp = difference;
                if(this.getStandEntity(self) instanceof BlackSabbathEntity bs && bs.isBlackSabbathUnderLight() && bs.getHunting()){
                    sealStandPenalty = true;
                }
            }
        } else {
            if(!isClient() && sealStandPenalty){
                sealStandPenalty = false;
                if(lostHp >= 3) {
                    ((StandUser) this.getSelf()).roundabout$setSealedTicks(lostHp * 15);
                    this.setTickDown2(20);
                    lostHp = 0;
                }
            }
        }
    }

    @Nullable
    public Vec3 findBlackSabbathSpawnPosition(
            ServerLevel level,
            LivingEntity lent,
            double radius
    ) {
        int attempts = 110;
        double minDistance = ((lent.getBbWidth()*0.5F)+0.4F);

        /*Just to make sure it summons in the right place :)*/

        for (int i = 0; i < attempts; i++) {
            double angle = Math.random() * Math.PI * 2.0D;
            double distance = minDistance
                    + Math.sqrt(Math.random()) * (radius - minDistance);
            double x = lent.getX() + Math.cos(angle) * distance;
            double z = lent.getZ() + Math.sin(angle) * distance;
            int baseY = Mth.floor(lent.getY());
            double y = Mth.floor(baseY);
            Vec3 candidate = new Vec3(x, y, z);
            BlockPos bpos = BlockPos.containing(x, y, z);
            var blockState = this.self.level().getBlockState(bpos);
            BlockPos Twobpos = BlockPos.containing(x, y - 0.1f, z);
            var blockStateXtra = this.self.level().getBlockState(Twobpos);
            AABB yesbox = ModEntities.BLACK_SABBATH.getAABB(lent.getX(), Mth.floor(lent.getY()), lent.getZ());
            AABB testBox = yesbox.move(
                    candidate.x - lent.getX(),
                    candidate.y - lent.getY(),
                    candidate.z - lent.getZ()
            );
            if (level.noCollision(lent, testBox) && !blockState.is(Blocks.LAVA) && !blockStateXtra.isAir() && checkIfBposIsInDark(candidate)) {
                return candidate;
            } else if (i > 80) {
                if (self.getY() >= lent.getY()) {
                    for (int yOffset = 0; yOffset >= -9; yOffset--) {
                        for (int i3 = 0; i3 < attempts; i3++) {
                            double angle3 = Math.random() * Math.PI * 2.0D;
                            double distance3 = minDistance
                                    + Math.sqrt(Math.random()) * (radius - minDistance);
                            double x3 = lent.getX() + Math.cos(angle3) * distance3;
                            double z3 = lent.getZ() + Math.sin(angle3) * distance3;
                            int baseY3 = Mth.floor(lent.getY());
                            double y3 = Mth.floor(baseY3 + yOffset);
                            Vec3 candidate3 = new Vec3(x3, y3, z3);
                            BlockPos bpos3 = BlockPos.containing(x3, y3, z3);
                            var blockState3 = this.self.level().getBlockState(bpos3);
                            BlockPos Twobpos3 = BlockPos.containing(x, y - 0.1f, z);
                            var blockStateXtra3 = this.self.level().getBlockState(Twobpos3);
                            AABB yesbox3 = ModEntities.BLACK_SABBATH.getAABB(lent.getX(), Mth.floor(lent.getY()), lent.getZ());
                            AABB testBox3 = yesbox3.move(
                                    candidate3.x - lent.getX(),
                                    candidate3.y - lent.getY(),
                                    candidate3.z - lent.getZ()
                            );
                            ;
                            if (level.noCollision(lent, testBox3) && !blockState3.is(Blocks.LAVA) && !blockStateXtra3.isAir() && checkIfBposIsInDark(candidate3)) {
                                return candidate3;
                            } else if (yOffset == 13 && i3 > 90) {
                                for (int yOffset2 = 0; yOffset2 <= 9; yOffset2++) {
                                    for (int i2 = 0; i2 < attempts; i2++) {
                                        double distance2 = minDistance
                                                + Math.sqrt(Math.random()) * (radius - minDistance);
                                        double x2 = lent.getX() + Math.cos(angle) * distance2;
                                        double z2 = lent.getZ() + Math.sin(angle) * distance2;
                                        double y2 = Mth.floor(baseY + yOffset2);
                                        Vec3 candidate2 = new Vec3(x2, y2, z2);
                                        BlockPos bpos2 = BlockPos.containing(x, y2, z);
                                        var blockState2 = this.self.level().getBlockState(bpos2);
                                        BlockPos Twobpos2 = BlockPos.containing(x, y - 0.1f, z);
                                        var blockStateXtra2 = this.self.level().getBlockState(Twobpos2);
                                        AABB yesbox2 = ModEntities.BLACK_SABBATH.getAABB(lent.getX(), lent.getY(), lent.getZ());
                                        AABB testBox2 = yesbox2.move(
                                                candidate2.x - lent.getX(),
                                                candidate2.y - lent.getY(),
                                                candidate2.z - lent.getZ()
                                        );
                                        if (level.noCollision(lent, testBox2) && !blockState2.is(Blocks.LAVA) && !blockStateXtra2.isAir() && checkIfBposIsInDark(candidate)) {
                                            if (hasLineOfSight(lent, new Vec3(
                                                    candidate2.x, candidate2.y + 0.5F, candidate2.z)
                                            )) {
                                                return candidate2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    for (int yOffset = 0; yOffset >= -9; yOffset--) {
                    for (int i3 = 0; i3 < attempts; i3++) {
                        double angle3 = Math.random() * Math.PI * 2.0D;
                        double distance3 = minDistance
                                + Math.sqrt(Math.random()) * (radius - minDistance);
                        double x3 = lent.getX() + Math.cos(angle3) * distance3;
                        double z3 = lent.getZ() + Math.sin(angle3) * distance3;
                        int baseY3 = Mth.floor(lent.getY());
                        double y3 = Mth.floor(baseY3 + yOffset);
                        Vec3 candidate3 = new Vec3(x3, y3, z3);
                        BlockPos bpos3 = BlockPos.containing(x3, y3, z3);
                        var blockState3 = this.self.level().getBlockState(bpos3);
                        BlockPos Twobpos3 = BlockPos.containing(x, y - 0.1f, z);
                        var blockStateXtra3 = this.self.level().getBlockState(Twobpos3);
                        AABB yesbox3 = ModEntities.BLACK_SABBATH.getAABB(lent.getX(), Mth.floor(lent.getY()), lent.getZ());
                        AABB testBox3 = yesbox3.move(
                                candidate3.x - lent.getX(),
                                candidate3.y - lent.getY(),
                                candidate3.z - lent.getZ()
                        );
                        ;
                        if (level.noCollision(lent, testBox3) && !blockState3.is(Blocks.LAVA) && !blockStateXtra3.isAir() && checkIfBposIsInDark(candidate3)) {
                            return candidate3;
                        } else if (yOffset == 13 && i3 > 90) {
                            for (int yOffset2 = 0; yOffset2 <= 9; yOffset2++) {
                                for (int i2 = 0; i2 < attempts; i2++) {
                                    double distance2 = minDistance
                                            + Math.sqrt(Math.random()) * (radius - minDistance);
                                    double x2 = lent.getX() + Math.cos(angle) * distance2;
                                    double z2 = lent.getZ() + Math.sin(angle) * distance2;
                                    double y2 = Mth.floor(baseY + yOffset2);
                                    Vec3 candidate2 = new Vec3(x2, y2, z2);
                                    BlockPos bpos2 = BlockPos.containing(x, y2, z);
                                    var blockState2 = this.self.level().getBlockState(bpos2);
                                    BlockPos Twobpos2 = BlockPos.containing(x, y - 0.1f, z);
                                    var blockStateXtra2 = this.self.level().getBlockState(Twobpos2);
                                    AABB yesbox2 = ModEntities.BLACK_SABBATH.getAABB(lent.getX(), lent.getY(), lent.getZ());
                                    AABB testBox2 = yesbox2.move(
                                            candidate2.x - lent.getX(),
                                            candidate2.y - lent.getY(),
                                            candidate2.z - lent.getZ()
                                    );
                                    if (level.noCollision(lent, testBox2) && !blockState2.is(Blocks.LAVA) && !blockStateXtra2.isAir() && checkIfBposIsInDark(candidate)) {
                                        if (hasLineOfSight(lent, new Vec3(
                                                candidate2.x, candidate2.y + 0.5F, candidate2.z)
                                        )) {
                                            return candidate2;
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

        return null;
    }

    public boolean hasLineOfSight(Entity $$0, Vec3 vec) {
        if ($$0.level() != $$0.level()) {
            return false;
        } else {
            Vec3 $$1 = new Vec3($$0.getX(), $$0.getEyeY(), $$0.getZ());
            Vec3 $$2 = new Vec3(vec.x(), vec.y(), vec.z());
            if ($$2.distanceTo($$1) > (double)128.0F) {
                return false;
            } else {
                return $$0.level().clip(new ClipContext($$1, $$2, ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, $$0)).getType() == HitResult.Type.MISS;
            }
        }
    }
    private LivingEntity spawnTarget(){
        if(!this.blackSabbathTargets.isEmpty()){
            LivingEntity lv = this.getSelf().level().getNearestEntity(blackSabbathTargets, MainUtil.OFFER_TARGER_CONTEXT, null,
                    this.self.getX(), this.self.getY(), this.self.getZ());
            return lv;
        }
        return null;
    }
    public final Boolean getThrowable(Player pl) {
        IPlayerEntity play = ((IPlayerEntity) pl);
        ItemStack blackFS = play.roundabout$getBlckSabbathPlayerInventory().getItem(0);
        return (blackFS.getItem() instanceof ArrowItem && !(blackFS.getItem() instanceof RoundaboutArrowItem) || blackFS.getItem() instanceof KnifeItem
                || blackFS.is(ModItems.KNIFE_BUNDLE) || blackFS.getItem() instanceof TridentItem && EnchantmentHelper.getRiptide(blackFS) <= 0 && !(blackFS.getDamageValue() >= blackFS.getMaxDamage() - 1)) && !(blackFS.is(ItemStack.EMPTY.getItem())
                || blackFS.getItem() instanceof EggItem || blackFS.getItem() instanceof SnowballItem || blackFS.getItem() instanceof ThrowablePotionItem
                || blackFS.getItem() instanceof EnderpearlItem || blackFS.getItem() instanceof GasolineBucketItem || blackFS.getItem() instanceof GasolineCanItem
                || blackFS.getItem() instanceof MatchItem || blackFS.is(ModItems.MATCH_BUNDLE) || blackFS.getItem() instanceof FleshBucketItem
                ||blackFS.getItem() instanceof HarpoonItem  && !(blackFS.getDamageValue() >= blackFS.getMaxDamage() - 1)) && !(blackFS.is(ItemStack.EMPTY.getItem()));
    }
    public void createTheMightyHunterOfTheShadows(Vec3 pos){
        if(isHunting()) {
            Random bandom = new Random();
            Integer randomInt = bandom.nextInt(361);
            if (!this.getSelf().level().isClientSide()) {
                if (this.getStandEntity(self) == null){
                    StandEntity stand = this.getNewStandEntity();
                    if (stand != null) {
                        if (stand instanceof BlackSabbathEntity BE) {
                            if(pos != null) {
                                BE.absMoveTo(pos.x(), pos.y(), pos.z());
                            } else {
                                Roundabout.LOGGER.error("Something unexpected happened at PowersBlackSabbath.java line 1204: spawn position is null, canceling stand summon");
                                return;
                            }
                            BE.setYRot(randomInt);
                            BE.setMaster(this.self);
                            BE.setSkin(((StandUser) this.getSelf()).roundabout$getStandSkin());
                            this.getStandUserSelf().roundabout$standMount(BE);
                            BE.setHunting(true);
                            BE.setShouldFloat(false);
                            BE.setShouldSelect(false);
                            PowerTypes.copyPlaneOfExisting(self,BE);
                            if(BE.getUser() != null && BE.getUser() instanceof Player pl) {
                                IPlayerEntity play = ((IPlayerEntity) pl);
                                ItemStack blackFS = play.roundabout$getBlckSabbathPlayerInventory().getItem(0);
                                if(!isClient()) {
                                    BE.setHeldItemSabbath(blackFS);
                                    if (blackFS.is(ItemStack.EMPTY.getItem())) {
                                        BE.setMoveMode(0);
                                    } else if (getThrowable(pl)) {
                                        BE.setMoveMode(1);
                                    } else {
                                        BE.setMoveMode(2);
                                    }
                                }
                            } else if (BE.getUser() != null && !(BE.getUser() instanceof Player)) {
                                ItemStack stack = ItemStack.EMPTY;
                                if(self instanceof Pillager || self instanceof Skeleton && !(self instanceof Stray)) {
                                    stack = new ItemStack(Items.ARROW);
                                    stack.setCount(64);
                                } else if (self instanceof Stray){
                                    Potion $$7 = Potions.STRONG_SLOWNESS;
                                    stack = new ItemStack(Items.TIPPED_ARROW);
                                    stack.setCount(64);
                                    PotionUtils.setPotion(stack, $$7);
                                }else if (self instanceof WitherSkeleton){
                                    stack = new ItemStack(Items.STONE_SWORD);
                                }else if (self instanceof Piglin || self instanceof ZombifiedPiglin){
                                    stack = new ItemStack(Items.GOLDEN_SWORD);
                                }else if (self instanceof Witch){
                                    Random weaponRandom = new Random();
                                    int weapon = weaponRandom.nextInt(0, 3);
                                    switch (weapon){
                                        case 0 -> {
                                            Potion $$7 = Potions.STRONG_HARMING;
                                            stack = new ItemStack(Items.POTION);
                                            PotionUtils.setPotion(stack, $$7);
                                        }
                                        case 1 -> {
                                            Potion $$7 = Potions.STRONG_SLOWNESS;
                                            stack = new ItemStack(Items.POTION);
                                            PotionUtils.setPotion(stack, $$7);
                                        }
                                        case 2 -> {
                                            Potion $$7 = Potions.STRONG_POISON;
                                            stack = new ItemStack(Items.POTION);
                                            PotionUtils.setPotion(stack, $$7);
                                        }
                                    }
                                }else if (self instanceof Evoker){
                                    Random weaponRandom = new Random();
                                    int weapon = weaponRandom.nextInt(0, 5);
                                    if(weapon == 4) {
                                        stack = new ItemStack(ModItems.STAND_ARROW);
                                    }
                                }else if (self instanceof Vindicator){
                                    stack = new ItemStack(Items.IRON_AXE);
                                }else if (self instanceof PiglinBrute){
                                    stack = new ItemStack(Items.GOLDEN_AXE);
                                }else if (self instanceof WanderingTrader){
                                    Random weaponRandom = new Random();
                                    int weapon = weaponRandom.nextInt(0, 8);
                                    switch (weapon) {
                                        case 0 -> {
                                            stack = new ItemStack(Items.NETHERITE_SWORD);
                                        }
                                        case 1 -> {
                                            stack = new ItemStack(Items.PUFFERFISH);
                                            stack.setCount(64);
                                        }
                                        case 2 -> {
                                            stack = new ItemStack(ModItems.NETHERITE_GLAIVE);
                                        }
                                        case 3 -> {
                                            stack = new ItemStack(Items.BELL);
                                        }
                                        case 4 -> {
                                            stack = new ItemStack(ModItems.LOCACACA);
                                            stack.setCount(64);
                                        }
                                        case 5 -> {
                                            stack = new ItemStack(ModItems.KNIFE_BUNDLE);
                                            stack.setCount(16);
                                        }
                                        case 6 -> {
                                            Potion $$7 = Potions.STRONG_HARMING;
                                            stack = new ItemStack(Items.TIPPED_ARROW);
                                            stack.setCount(64);
                                            PotionUtils.setPotion(stack, $$7);
                                        }
                                        case 7 -> {
                                            Potion $$7 = Potions.LONG_INVISIBILITY;
                                            stack = new ItemStack(Items.POTION);
                                            PotionUtils.setPotion(stack, $$7);
                                        }
                                    }
                                }else if (self instanceof Creeper){
                                Potion $$7 = Potions.LONG_SLOWNESS;
                                stack = new ItemStack(Items.POTION);
                                PotionUtils.setPotion(stack, $$7);
                            }else if (self instanceof Drowned){
                                    stack = new ItemStack(Items.TRIDENT);
                                }

                                if(!isClient()) {
                                    BE.setHeldItemSabbath(stack);
                                    if (stack.is(ItemStack.EMPTY.getItem())) {
                                        BE.setMoveMode(0);
                                    } else if (BE.getThrowable()) {
                                        BE.setMoveMode(1);
                                    } else {
                                        BE.setMoveMode(2);
                                    }
                                }
                            }
                            this.self.level().addFreshEntity(BE);
                        }
                    }
                }
            }
        }
    }
    public void transformSabbath(BlackSabbathEntity value){
        if (value != null) {
            if(moveMode == 2) {
                if (!this.self.level().isClientSide()) {
                    value.setOldPosAndRot();
                }
                Direction gravityDirection = GravityAPI.getGravityDirection(this.self);
                if (this.self.level().isClientSide()) {
                    if (gravityDirection != Direction.DOWN) {
                        Vec2 vecGravity = RotationUtil.rotPlayerToWorld(self.getYRot(), self.getXRot(), gravityDirection);
                        value.setXRot(vecGravity.y);
                        value.setYRot(vecGravity.x % 360);
                        value.setYBodyRot(self.getYHeadRot() % 360);
                        value.setYHeadRot(self.getYHeadRot() % 360);
                    } else {
                        value.setYRot(value.getUser().getYHeadRot() % 360);
                        value.setXRot(value.getUser().getXRot());
                        value.setYBodyRot(value.getUser().getYHeadRot() % 360);
                        value.setYHeadRot(value.getUser().getYHeadRot() % 360);
                    }
                } else {
                    if (gravityDirection != Direction.DOWN) {
                        Vec2 vecGravity = RotationUtil.rotPlayerToWorld(self.getYRot(), self.getXRot(), gravityDirection);
                        value.setXRot(vecGravity.y);
                        value.setYRot(vecGravity.x % 360);
                        value.setYBodyRot(self.getYHeadRot() % 360);
                        value.setYHeadRot(self.getYHeadRot() % 360);
                    } else {
                        value.setYRot(value.getUser().getYHeadRot() % 360);
                        value.setXRot(value.getUser().getXRot());
                        value.setYBodyRot(value.getUser().getYHeadRot() % 360);
                        value.setYHeadRot(value.getUser().getYHeadRot() % 360);
                    }
                }
            }
        }
    }

    @Override
    public boolean highlightsEntity(Entity entity,Player player){
          if(self != null) {
              if(moveMode == 2 || moveMode == 3 && this.blackSabbathTargets.contains(entity)) {
                  Entity TE = getTarget();
                  if(TE != null && TE.is(entity)) {
                      if (!(TE instanceof StandEntity) && !TE.isInvisible() && TE instanceof LivingEntity && !(TE instanceof RoadRollerEntity)) {
                          if (TE instanceof Player p && (p.isCreative() || p.isSpectator())) {
                              return false;
                          }
                          return true;
                      }
                  } else if (this.blackSabbathTargets.contains(entity) && moveMode == 2 && self.hasLineOfSight(entity) && !entity.isInvisible() && !(entity instanceof RoadRollerEntity)){
                      return true;
                  }
              }
          }
        return false;
    }

    public int highlightsEntityColor(Entity ent, Player player){
        Entity TE = MainUtil.getTargetEntity(self, 100, 10);
        if(blackSabbathTargets.contains(ent) && TE != null && TE.is(ent)) {
            return 14877186;
        } else if (blackSabbathTargets.contains(ent) && self.hasLineOfSight(ent) && !ent.isInvisible() && !(ent instanceof RoadRollerEntity) && moveMode == 2){
            return 6684708;
        } else {
            return 9371857;
        }
    }

    public void placeBlackChest(Vec3 pos) {
        this.setCooldown(PowerIndex.SKILL_1, 20);
        if (!isClient()) {
            if(self instanceof Player PL) {
                blipStand(pos, PL);
            }
        }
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

    public void blipStand(Vec3 pos, Player PL) {
        StandEntity stand = getNewStandEntity();
        Vec3 lvec = getLookAngleChest(self.getYRot(), self);
        Position pn = self.getEyePosition().add(lvec.scale(1));
        if (self.level() instanceof ServerLevel sl){
            playSoundIfPossible(self.level(),null, this.self.blockPosition(),
                    ModSounds.OPEN_BLACK_SABBATH_CHEST_EVENT, SoundSource.PLAYERS, 1F,
                    (float) (0.99f + Math.random() * 0.02f));
        }
        float evilY = shouldBSummonBot ? (float) self.getY() - 1 : (float) self.getY();
        if (stand instanceof BlackSabbathEntity BE) {
                BE.setBsAnimations((byte)1);
                BE.absMoveTo(pn.x(), Math.round(evilY), pn.z());
                BE.setMaster(this.self);
                BE.setYRot((self.getYRot() % 360) - 180);
                BE.setSkin(((StandUser) this.getSelf()).roundabout$getStandSkin());
                this.getStandUserSelf().roundabout$standMount(BE);
                BE.setShouldFloat(true);
                BE.setShouldSelect(false);
                BE.setDeltaMovement(Vec3.ZERO);
                self.setDeltaMovement(Vec3.ZERO);
                BE.incFadeOut((byte) 1);
                PowerTypes.copyPlaneOfExisting(self,BE);
                this.self.level().addFreshEntity(BE);
        }
    }
    public void RecallClient() {
        tryPower(PowerIndex.POWER_1_BONUS,true);
        tryPowerPacket(PowerIndex.POWER_1_BONUS);
    }
    public boolean interceptAttack(){
        return this.moveMode == 2;
    }
    boolean holdAttack = false;
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (keyIsDown) {
            if (!holdAttack) {
                holdAttack = true;
                if (moveMode == 2) {
                    if(!this.blackSabbathTargets.contains(getTarget())){
                        selectTargetClient();
                    } else {
                        unselectClient();
                    }
                }
            }
        } else if (holdAttack){
            holdAttack = false;
        }
    }
    public Entity EntityTargetOne = null;
    @Override
    public boolean tryIntPower(int move, boolean forced, int value) {
        switch (move) {

            case PowersBlackSabbath.CLIENT_SYNC_TARGET -> {
                this.setActivePower(PowersBlackSabbath.CLIENT_SYNC_TARGET);
                this.setAttackTime(0);
                Entity target = this.getSelf().level().getEntity(value);
                if(value != 0) {
                    if (target != null && target instanceof LivingEntity LE) {
                        if(!blackSabbathTargets.contains(LE)) {
                            this.addTargetEntities(LE);
                        }
                    }
                }
            }
            case PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET -> {
                this.setActivePower(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET);
                if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be && be.getGrabbing() != 0){
                    if(be.level().getEntity(be.getGrabbing()) instanceof LivingEntity e){((StandUser)e).roundabout$setGrabberSabbath(0);/*((StandUser) e).roundabout$updateSealedTicks(-1);*/}
                }
                this.setAttackTime(0);
                Entity target = this.getSelf().level().getEntity(value);
                if(value != 0) {
                    if (target != null && target instanceof LivingEntity LE) {
                        this.removeTargetEntities(LE);
                    }
                }
            }
            case PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET_LIST -> {
                this.setActivePower(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET_LIST);
                this.setAttackTime(0);
                if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be){
                    if(be.level().getEntity(be.getGrabbing()) instanceof LivingEntity e){be.killSoul();((StandUser)e).roundabout$setGrabberSabbath(0);}
                }
                setTickDown2(40);
                this.clearTargetEntities();
            }

            case PowersBlackSabbath.C2S_SYNC_PLAYER_SOUL_TYPE -> {
                this.setActivePower(PowersBlackSabbath.C2S_SYNC_PLAYER_SOUL_TYPE);
                this.setAttackTime(0);
                if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be) {
                    boolean bol = value == 1 ? true : false;
                    be.setSlimSoul(bol);
                }
            }
        }
        return super.tryIntPower(move, forced, value);
    }
    public void syncClose(){
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersBlackSabbath.S2C_CLOSE_CHEST, 0);
        }
    }
    private Entity getTarget() {
        Entity target = MainUtil.getTargetEntity(this.getSelf(),100,10);
        if (target instanceof LivingEntity LE) {
            if (LE.isInvisible() || LE instanceof RoadRollerEntity || LE.isDeadOrDying() || LE.isRemoved() || !LE.isAlive() || LE instanceof StandEntity || LE instanceof Player p && (p.isCreative() || p.isSpectator()) || LE instanceof FallenMob) {
                return null;
            }
        }
        return target;
    }
    public void removeTargetSingular(LivingEntity LE){
        if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be){
            if(be.level().getEntity(be.getGrabbing()) instanceof LivingEntity e && be.level().getEntity(be.getGrabbing()).is(LE)){
                be.setMeleeInteractionTicks(-1);
                be.killSoul();
                ((StandUser)e).roundabout$setGrabberSabbath(0);
            }
        }
        if(blackSabbathTargets.contains(LE)) {
            this.removeTargetEntities(LE);
            tryIntPower(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET, true, LE.getId());
            tryIntPowerPacket(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET, LE.getId());
            if(this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET, LE.getId());
            }
        } else {
                this.removeTargetEntities(LE);
                tryIntPower(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET, true, LE.getId());
                tryIntPowerPacket(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET, LE.getId());
                if(this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET, LE.getId());
                }
        }
    }
    public void unselectClient(){
        Entity TE = getTarget();
        if (TE != null) {
            if (TE instanceof LivingEntity LE) {
                if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be){
                    if(be.level().getEntity(be.getGrabbing()) instanceof LivingEntity e && be.level().getEntity(be.getGrabbing()).is(LE)){
                        be.setMeleeInteractionTicks(-1);
                        be.killSoul();
                        ((StandUser)e).roundabout$setGrabberSabbath(0);
                    }
                }
                if(blackSabbathTargets.contains(LE)) {
                    this.removeTargetEntities(LE);
                    tryIntPower(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET, true, LE.getId());
                    tryIntPowerPacket(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET, LE.getId());
                    if(this.isClient()) {
                        this.self.playSound(ModSounds.BLACK_SABBATH_SELECT_REMOVE_EVENT, 1F, 0.8F);
                        }
                }
            }
        }
    }
    public void killTargetListClient(){
        if(!blackSabbathTargets.isEmpty()) {
            this.clearTargetEntities();
            setTickDown2(40);
            if(this.getStandEntity(self) != null && this.getStandEntity(self) instanceof BlackSabbathEntity be){
                if(be.level().getEntity(be.getGrabbing()) instanceof LivingEntity e){be.killSoul();((StandUser)e).roundabout$setGrabberSabbath(0);}
            }
            tryIntPower(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET_LIST, true, 0);
            tryIntPowerPacket(PowersBlackSabbath.CLIENT_SYNC_REMOVE_TARGET_LIST, 0);
            if(this.isClient()) {
                this.self.playSound(ModSounds.BLACK_SABBATH_SELECT_CANCEL_EVENT, 1F, 0.8F);
            }
        }
    }
    public void killTargetListServerToClient(){
        if(!blackSabbathTargets.isEmpty()) {
            this.clearTargetEntities();
            setTickDown2(40);
            if(this.self instanceof Player) {
                clearTargetEntitiesOnStandDeath();
            }
        }
    }
    public void selectTargetClient(){
        Entity TE = getTarget();
        if (TE != null) {
            if(TE instanceof LivingEntity LE) {
                if(!blackSabbathTargets.contains(LE)) {
                    this.addTargetEntities(LE);
                    int id = LE.getId();
                    tryIntPower(PowersBlackSabbath.CLIENT_SYNC_TARGET, true, id);
                    tryIntPowerPacket(PowersBlackSabbath.CLIENT_SYNC_TARGET, id);
                    if(this.isClient()) {
                        this.self.playSound(ModSounds.BLACK_SABBATH_SELECT_ADD_EVENT, 1F, 0.8F);
                    }
                }
            }
        }
    }
    public void selectTargetSecond(Entity ent){
        if(ent != null){
            if(EntityTargetOne == null) {
                int id = ent.getId();
                tryIntPower(PowersBlackSabbath.CLIENT_SYNC_TARGET, true, id);
                tryIntPowerPacket(PowersBlackSabbath.CLIENT_SYNC_TARGET, id);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),PowersBlackSabbath.CLIENT_SYNC_TARGET_LIGHTER, id);
            }
        }
    }
    @Override
    public float inputSpeedModifiers(float basis){
        if (isLarpingOjiroSasame() || moveMode == 1 || active) {
            basis*=0.0f;
        }
        return super.inputSpeedModifiers(basis);
    }
    @Override
    public boolean cancelJump(){
        if (isLarpingOjiroSasame() || moveMode == 1 || active) {
            return true;
        }
        return super.cancelJump();
    }
    @Override
    public boolean cancelSprintParticles(){
        if (isLarpingOjiroSasame() || moveMode == 1 || active) {
            return true;
        }
        return super.cancelSprintParticles();
    }
    public boolean isLarpingOjiroSasame(){
        return self instanceof Player pl && ((IPlayerEntity)pl).roundabout$GetPoseEmote() == 37;
    }
    @Override
    public void updateUniqueMoves() {
        super.updateUniqueMoves();
    }
    @Override public Component getSkinName(byte skinId) {
        if (skinId == BlackSabbathEntity.PART_5_ANIME) {
            return Component.translatable("skins.roundabout.black_sabbath.anime");
        } else if (skinId == BlackSabbathEntity.PART_5_MANGA) {
            return Component.translatable("skins.roundabout.black_sabbath.manga");
        } else if (skinId == BlackSabbathEntity.BURNING) {
            return Component.translatable("skins.roundabout.black_sabbath.burning");
        } else if (skinId == BlackSabbathEntity.GIO_GIO) {
            return Component.translatable("skins.roundabout.black_sabbath.giogio");
        } else if (skinId == BlackSabbathEntity.VERDANT) {
            return Component.translatable("skins.roundabout.black_sabbath.verdant");
        } else if (skinId == BlackSabbathEntity.NIGHT) {
            return Component.translatable("skins.roundabout.black_sabbath.night");
        } else if (skinId == BlackSabbathEntity.DEPARTURE) {
            return Component.translatable("skins.roundabout.black_sabbath.departure");
        } else if (skinId == BlackSabbathEntity.CHERRY){
        return Component.translatable("skins.roundabout.black_sabbath.cherry");
        } else if (skinId == BlackSabbathEntity.GRAPE){
            return Component.translatable("skins.roundabout.black_sabbath.grape");
        } else if (skinId == BlackSabbathEntity.MINT) {
            return Component.translatable("skins.roundabout.black_sabbath.mint");
        } else if (skinId == BlackSabbathEntity.TACO) {
            return Component.translatable("skins.roundabout.black_sabbath.taco");
        } else if (skinId == BlackSabbathEntity.WOOL) {
            return Component.translatable("skins.roundabout.black_sabbath.woven");
        } else if (skinId == BlackSabbathEntity.WOODEN) {
            return Component.translatable("skins.roundabout.black_sabbath.wooden");
        } else if (skinId == BlackSabbathEntity.DAPPER){
            return Component.translatable("skins.roundabout.black_sabbath.dapper");
        } else if (skinId == BlackSabbathEntity.COPPER){
            return Component.translatable("skins.roundabout.black_sabbath.copper");
        } else if (skinId == BlackSabbathEntity.PHANTOM) {
            return Component.translatable("skins.roundabout.black_sabbath.phantom");
        } else if (skinId == BlackSabbathEntity.SWEET) {
            return Component.translatable("skins.roundabout.black_sabbath.sweet");
        } else if (skinId == BlackSabbathEntity.MAGMA) {
            return Component.translatable("skins.roundabout.black_sabbath.magma");
        }  else if (skinId == BlackSabbathEntity.OCULUS) {
            return Component.translatable("skins.roundabout.black_sabbath.oculus");
        } else if (skinId == BlackSabbathEntity.SACTHOTH) {
            return Component.translatable("skins.roundabout.black_sabbath.sacthoth");
        }else if (skinId == BlackSabbathEntity.COWBOY) {
            return Component.translatable("skins.roundabout.black_sabbath.cowboy");
        } else if (skinId == BlackSabbathEntity.BEACH){
            return Component.translatable("skins.roundabout.black_sabbath.beach");
        } else if (skinId == BlackSabbathEntity.SANTA) {
            return Component.translatable("skins.roundabout.black_sabbath.santa");
        }else if (skinId == BlackSabbathEntity.CRIMSON) {
            return Component.translatable("skins.roundabout.black_sabbath.crimson");
        }else if (skinId == BlackSabbathEntity.FUNGUS) {
            return Component.translatable("skins.roundabout.black_sabbath.mushroom");
        }else if (skinId == BlackSabbathEntity.SCULK) {
            return Component.translatable("skins.roundabout.black_sabbath.sculk");
        }
        return Component.translatable("skins.roundabout.black_sabbath.anime");
    }
    @Override
    public int getDisplayPowerInventoryScale() {
        byte skin = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if(skin == BlackSabbathEntity.SANTA){
            if(moveMode == 2){
                return 27;
            }
            return 29;
        }
        if(moveMode == 2){
            return 31;
        }
        return 33;
    }
    @Override
    public int getDisplayPowerInventoryYOffset() {
        return 0;
    }
    @Override
    public boolean isSecondaryStand(){
        return true;
    }
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }
    @Override
    public SoundEvent getSoundFromByte(byte soundChoice){
        switch (soundChoice)
        {
            case SoundIndex.SUMMON_SOUND -> {
                return ModSounds.BLACK_SABBATH_SUMMON_EVENT;
            }

        }
        return super.getSoundFromByte(soundChoice);
    }
    public Component getPosName(byte posID){
        return Component.empty();
    }
    public List<Byte> getPosList(){
        List<Byte> $$1 = Lists.newArrayList();
        return $$1;
    }
    public static final byte
            ANIME_SKIN = 1,
            MANGA_SKIN = 2,
            BURNING_SKIN = 3,
            GIO_GIO_SKIN = 4,
            VERDANT_SABBATH_SKIN = 5,
            NIGHT_SKIN = 6,
            DEPARTURE_SKIN = 7,
            CHERRY = 8,
            GRAPE = 9,
            MINT = 10,
            TACO = 11,
            WOVEN = 12,
            WOODEN = 13,
            FUNGUS = 14,
            DAPPER = 15,
            COPPER = 16,
            PHANTOM_SKIN = 17,
            SWEET_SKIN = 18,
            MAGMA = 19,
            OCULUS = 20,
            CRIMSON = 21,
            SACTHOTH_SKIN = 22,
            SCULK = 23,
            COWBOY = 24,
            BEACH = 25,
            SANTA = 26;
    @Override
    public List<Byte> getSkinList() {
        if (isPlaced()) {
            if (getStandEntity(this.getSelf()) instanceof BlackSabbathEntity BE) {
                List<Byte> list = Lists.newArrayList();
                list.add(BE.getSkin());
                return list;
            }
        } else {
            List<Byte> list = Lists.newArrayList();
            list.add(ANIME_SKIN);
            list.add(MANGA_SKIN);
            list.add(BURNING_SKIN);
            list.add(GIO_GIO_SKIN);
            list.add(VERDANT_SABBATH_SKIN);
            list.add(NIGHT_SKIN);
            list.add(DEPARTURE_SKIN);
            list.add(CHERRY);
            list.add(GRAPE);
            list.add(MINT);
            list.add(TACO);
            list.add(WOVEN);
            list.add(WOODEN);
            list.add(DAPPER);
            list.add(COPPER);
            list.add(FUNGUS);
            list.add(PHANTOM_SKIN);
            list.add(SWEET_SKIN);
            list.add(MAGMA);
            list.add(OCULUS);
            list.add(CRIMSON);
            list.add(SACTHOTH_SKIN);
            list.add(SCULK);
            list.add(COWBOY);
            list.add(BEACH);
            list.add(SANTA);
            return list;
        }
        return null;
    }
    @Override
    public boolean returnFakeStandForHud(){
        return true;
    }
    public StandEntity getStandForHUDIfFake(){
        if (displayStand == null){
            displayStand = this.getNewStandEntity();
        } else if(displayStand instanceof BlackSabbathEntity BSE){
            BSE.emerge.stop();
        }
        if (this.self instanceof Player PL && ((IPlayerEntity) PL).roundabout$getStandSkin() != displayStand.getSkin()) {
            displayStand = this.getNewStandEntity();
            displayStand.setSkin(((IPlayerEntity) PL).roundabout$getStandSkin());
        }
        return displayStand;
    }
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 80, 0, "ability.roundabout.black_sabbath_premise",
                "instruction.roundabout.passive", StandIcons.POLPO_TUTORIAL, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 99, 0, "ability.roundabout.black_sabbath_weakness",
                "instruction.roundabout.passive", StandIcons.POLPO_WEAKNESS,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 118, 0, "ability.roundabout.black_sabbath_inventory",
                "instruction.roundabout.press_skill", StandIcons.POLPO_INVENTORY, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 80, 0, "ability.roundabout.black_sabbath_attack_slot_mechanics",
                "instruction.roundabout.passive", StandIcons.POLPO_INVENTORY_ATTACK,4,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 99, 0, "ability.roundabout.black_sabbath_target_selection_tutorial",
                "instruction.roundabout.press_skill", StandIcons.POLPO_SELECTING_TARGET_MODE,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 118, 0, "ability.roundabout.black_sabbath_target_selection_tutorial_2",
                "instruction.roundabout.press_skill", StandIcons.POLPO_SELECTING_TARGET_CONFIRM,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 80, 0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 99, 0, "ability.roundabout.black_sabbath_biting_finger",
                "instruction.roundabout.press_skill", StandIcons.BITE_FINGERS_POLPO,4,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 118, 0, "ability.roundabout.black_sabbath_lighter_mechanics",
                "instruction.roundabout.passive", StandIcons.POLPO_LIGHTER_TUTORIAL,4,level,bypass));
        return $$1;
    }
}