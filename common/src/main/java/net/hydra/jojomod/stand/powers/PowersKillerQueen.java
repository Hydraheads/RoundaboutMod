package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.block.FancyLighterBlock;
import net.hydra.jojomod.client.*;
import net.hydra.jojomod.client.hud.StandHudRender;
import net.hydra.jojomod.entity.*;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.mobs.StrayCatEntity;
import net.hydra.jojomod.entity.projectile.KnifeEntity;
import net.hydra.jojomod.entity.projectile.RoundaboutBulletEntity;
import net.hydra.jojomod.entity.projectile.StrayCatAirBubble;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.KillerQueenEntity;
import net.hydra.jojomod.entity.substand.PurpleSmokeEntity;
import net.hydra.jojomod.entity.substand.SheerHeartAttackEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.event.*;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.event.powers.visagedata.voicedata.KiraPartFourVoice;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.mixin.access.AccessAbstractArrow;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewPunchingStand;
import net.hydra.jojomod.entity.substand.BlockBombEntity;
import net.hydra.jojomod.util.config.Config;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.ExplosionUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.animal.SnowGolem;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.*;
import net.minecraft.nbt.CompoundTag;
import org.joml.Vector3f;

import java.util.*;

public class PowersKillerQueen extends NewPunchingStand {
	public PowersKillerQueen(LivingEntity self) {super(self);}

    //@Override public boolean isWip(){return true;}
    //@Override public Component ifWipListDevStatus(){ return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.AQUA);}
    //@Override public Component ifWipListDev(){ return Component.literal("DOGael Arts").withStyle(ChatFormatting.AQUA);}

    @Override public StandPowers generateStandPowers(LivingEntity entity){ return new PowersKillerQueen(entity);}
    @Override public boolean isStandEnabled(){ return ClientNetworking.getAppropriateConfig().killerQueenSettings.enableKillerQueen; }
    @Override public StandEntity getNewStandEntity(){ return ModEntities.KILLER_QUEEN.create(this.getSelf().level());}

    @Override public boolean canUseStandArrow() { return !canBitesTheDust(); }
	@Override public boolean shouldStandArrowShake() { return !canBitesTheDust() && this.canExecuteMoveWithLevel(this.getBitesTheDustLevel()); }

    private static Config.KillerQueenSettings getConfigs() {
        return ClientNetworking.getAppropriateConfig().killerQueenSettings;
    }

	private static final byte
		PLANTED=53,
		DETONATE=54,
		DEFUSE = 55,
        SHEER_HEART_ATTACK = 57,
        ENTITY_BOMB = 58,
        BITES_THE_DUST_COMBAT = 60,
        BITES_THE_DUST_DAY = 61,
        STRAY_CAT_ADD = 63,
        BUBBLE_BOMB = 63,
        BOMB_CONFIG = 64,
        BITES_THE_DUST_CHASE = 66,
        BITES_THE_DUST_DEFUSE = 67,
        ENTITY_SHA = 68,
        STRAY_CAT = 69,
        BTD_POWER = 70,
        BTD_MAX_TICKS = 71,
        ITEM_PLANT = PowerIndex.POWER_2_SNEAK,
        ITEM_HOLDING = 72,
        ITEM_CHARGE = 73,
        ITEM_THROW = 74,
        BTD_ENTITY = 76,

        HANDS_COOLDOWN = 75,
        BOMB_SIZE = 77,
        BTD_ACTIVATIONS = 78,
        BTD_TICKS_DESACTIVATED = 79,
        REMOVE_STRAY_CAT = 80,

    // COOLDOWN INDEXES
        BUBBLE_SEND_COOLDOWN = PowerIndex.SKILL_4_SNEAK,
        SHA_COOLDOWN = PowerIndex.SKILL_3,

    // SOUNDS ID
        IMPALE_NOISE = 105,
        SHIBA = 109,
        SHIBABA = 110,
        AIRBUBBLE = 111,
        BTD_NOISE = 112,
        SUMMON_ARMS = 113,
        DETONATE_NOISE = 114,
        BTD_PLANT = 115,
        BUBBLE_TARGET = 116,
        MINESWEEPER_EXPLOSION = 117,
        CREEPER_EXPLOSION = 118,
        BASE_EXPLOSION = 119,
        BLOCK_PLANT = 123,
        MOB_PLANT = 124,
        MOB_PLANT_WINDUP = 125,
        BTD_DAY_WINDUP = 126,
            BTD_DAY_WINDUP_LINE = 127,
            MOB_PLANT_WINDUP_QUIETER = 104,

    // Bomb Status things
		BOMB_NONE=0,
		BOMB_BLOCK=1,
		BOMB_ITEM=2,
		BOMB_ENTITY=3,
		BOMB_BUBBLE=4,
        BLOCK_CONTACT = 5,
        BUBBLE_CONTACT = 6,
        BITES_THE_DUST = 7,
        BITES_THE_DUST_BIGGER = 8,
        ITEM_CONTACT = 9,
        ARROW_BOMB = 10,
        ARROW_CONTACT = 11,
        BULLET_CONTACT = 12,
        ENTITY_CONTACT = 13,

    // Sheer Heart Attack Status things
        SHA_NONE = 0,
        SHA_SEND = 1,
        SHA_RETREAT = 3;
	
	private byte currentBombStatus = BOMB_NONE;
    private byte currentShaStatus = SHA_NONE;
    private int bombConfig = 2;
    private int bombSize = 1;
    public int getBombSize() {
        return bombSize;
    }

    public byte getCurrentBombStatus() { return currentBombStatus; }

    public HashMap<Integer, SavedSecond> combatSavedBTD = new HashMap<>();
    public void combatSavedBTDinit() {
        if (combatSavedBTD == null) {
            combatSavedBTD = new HashMap<>();
        }
    }

    public HashMap<Integer, Integer> dayBitedTheDust = new HashMap<>();

    public void dayBitedTheDustinit() {
        if (dayBitedTheDust == null) {
            dayBitedTheDust = new HashMap<>();
        }
    }

    /** ID - Time of the day */
    public HashMap<Integer, Integer> bitedTheDust = new HashMap<>();

    public void bitedTheDustInit() {
        if (bitedTheDust == null) {
            bitedTheDust = new HashMap<>();
        }
    }

    public void clearBitedTheDust() {
        bitedTheDustInit();
        bitedTheDust.clear();
    }
    public void clearDayBitedTheDust() {
        dayBitedTheDustinit();
        dayBitedTheDust.clear();
    }

    @Override
    public void onStandSummon(boolean desummon) {
        super.onStandSummon(desummon);
        if (desummon && !isClient()) {
            if (!(this.bombBubble != null && this.bombBubble.isAlive())) {
                this.stopSoundsIfNearby(AIRBUBBLE, 100, false);
            }
        }

        if (!self.level().isClientSide()){
            flipArmRendering();
        }

        if (inBitesTheDustMode() && !desummon) {
            StandEntity stand = this.getStandEntity(this.self);
            if (stand instanceof KillerQueenEntity KQE) {
                KQE.setOffsetType(OffsetIndex.LOOSE);
                KQE.setPlantedBitesTheDust(true);
            }
            animateStand(KillerQueenEntity.BITES_THE_DUST_FOLLOW);
        }
    }

    @Override
    public void onStandSwitch(){
        super.onStandSwitch();
        btdDefuseServer(true);
        defuseServer();
        entityTargetBuffer = null;
        if (bombPlantedItem != null && getCurrentBombStatus() != BOMB_NONE) {
            bombPlantedItem.defuse();
            bombPlantedItem = null;
        }
        if (bombEntity instanceof BombPlantedArrow BPA) {
            BPA.defuse();
        }else if (bombEntity instanceof BombPlantedSpectralArrow BPSA) {
            BPSA.defuse();
        }
        if (SHA != null) { SHA.discard(); }
    }


    @Override
    public void onStandSwitchInto(){
        super.onStandSwitchInto();

        if (!(this.getSelf() instanceof Player && (((Player)this.getSelf()).isCreative()))
                && canExecuteMoveWithLevel(getBitesTheDustDayLevel()) &&  canBitesTheDustDay()) {
            if (!self.level().isClientSide()) {
                int btdDayCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatActivationCooldown +
                        ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustDayCooldownBonus;
                this.setCooldown(PowerIndex.SKILL_EXTRA, btdDayCooldown);
            }
        }
    }


    public void syncBombStatus(byte status) {
         this.currentBombStatus = status;
         this.updatePowerInt(PowersKillerQueen.PLANTED, status);
         if (this.getSelf() instanceof Player) {
             S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersKillerQueen.PLANTED, status);
         }
    }

    public void syncShaStatus(byte status) {
        this.currentShaStatus = status;
        this.updatePowerInt(PowersKillerQueen.SHEER_HEART_ATTACK, status);
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersKillerQueen.SHEER_HEART_ATTACK, status);
        }
    }

    public void syncCanStrayCatStatus(boolean strayCat) {
        int status = (strayCat ? 1 : 0);

        this.updatePowerInt(PowersKillerQueen.STRAY_CAT, status);
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersKillerQueen.STRAY_CAT, status);
        }
    }

    public void syncCanBTDStatus(boolean btd) {
        byte status = (byte) (btd ? 1 : 0);

        this.updatePowerInt(PowersKillerQueen.BTD_POWER, status);
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersKillerQueen.BTD_POWER, status);
        }
    }

    public void syncBTDMaxTicks(int ticks) {

        this.updatePowerInt(PowersKillerQueen.BTD_MAX_TICKS, ticks);
        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersKillerQueen.BTD_MAX_TICKS, ticks);
        }
    }

	public Entity bombEntity = null;
    private int bombEntityID = -1;

    public LivingEntity bitesTheDustPlantedEntity = null;

    public Entity getBombEntity(){
        if (this.bombEntity != null && !this.bombEntity.isRemoved()) {
            return this.bombEntity;
        }else if (bombEntityID != -1) {
            this.bombEntity = this.self.level().getEntity(this.bombEntityID);
        }
        return this.bombEntity;
    }

	public BlockBombEntity bombBlock = null;
	public StrayCatAirBubble bombBubble = null;
    public int bombBubbleID = -1;
    public SheerHeartAttackEntity SHA = null;
    public BombPlantedItemEntity bombPlantedItem = null;

    public int detonateTimer = -1;

    public int plantInventorySlot=1;

	public boolean hasStrayCat = false;
    private CompoundTag strayCatData = null;

    public boolean canUseStrayCat() {
        return this.hasStrayCat
                || (((StandUser) self).roundabout$getStandDisc().getItem() instanceof MaxStandDiscItem)
                || (self instanceof Player PL && PL.isCreative()) || !(self instanceof Player);
    }

    public void removeStrayCatClient() {
        tryPowerPacket(REMOVE_STRAY_CAT);
    }


    private boolean hasBitesTheDust = false;

    public boolean canBitesTheDust() {
        return this.hasBitesTheDust
                || (((StandUser) self).roundabout$getStandDisc().getItem() instanceof MaxStandDiscItem)
                || (self instanceof Player PL && PL.isCreative());
    }
	public boolean wentForCharge = false;

    public int chargedFinal;
    public boolean holdDownClick = false;
	public static int maxKickTime = 25;
    public int getMaxKickTime() { return maxKickTime+(getMeltLevel()*2); }

    private static final int blockPlantMaxTicks = 15;
    public int mobPlantTicks = 0;
    public int impaleTicks = 0;
    public int btdTicks = -1;
    public int btdTicksMax = 0;

    public static final float mobPlantRange = 3.5F;
    public static final float impaleRange = 3.5F;
    public static final float blockPlantRange = 4.25f;

    public float getRange(float range) {
        return hasArmsOut ? range - 0.75f : range;
    }

    public Vec3 moveVec = Vec3.ZERO;


    public boolean canSummonStandAsEntity(){
        if (hasArmsOut || getActivePower() == BITES_THE_DUST_DAY){
            return false;
        }
        return super.canSummonStandAsEntity();
    }


    public static int getMobPlantWindup() {
        return ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantWindup;
    }
    public int getNormalMaxGuardPoints() { return ClientNetworking.getAppropriateConfig().killerQueenSettings.killerQueenGuardPoints; }

    @Override
    public int getMaxGuardPoints(){
        if (this.canUseStrayCat() && canExecuteMoveWithLevel(getStrayCatShieldLevel()) && !hasHandsOut()) {
            return getNormalMaxGuardPoints() + ClientNetworking.getAppropriateConfig().killerQueenSettings.airBubbleGuardIncrease;
        }

        return getNormalMaxGuardPoints();
    }

    @Override public boolean canUseMiningStand() {
        return !inBitesTheDustMode() && super.canUseMiningStand() && !hasHandsOut();
    }

    @Override public float getPickMiningSpeed() { return 12F;}
    @Override public float getAxeMiningSpeed() { return 8F;}
    @Override public float getSwordMiningSpeed() { return 8F;}
    @Override public float getShovelMiningSpeed() {return 8F;}

    @Override
    public float getMiningMultiplier() {
        return (float) (1F*(ClientNetworking.getAppropriateConfig().
                killerQueenSettings.miningSpeedMultiplierKq *0.01));
    }
    @Override
    public int getMiningLevel() {
        return ClientNetworking.getAppropriateConfig().killerQueenSettings.getMiningTierKq;
    }

    public float getStrayCatAirBubbleSpeed() { return 0.35f;}

    @Override public float getBarrageDamagePlayer(){ return 8; }

    @Override public float getBarrageDamageMob(){ return 18;}
    public static int getDetonateWindup() {
        return ClientNetworking.getAppropriateConfig().killerQueenSettings.explosionActivationCooldown;
    }

    @Override public float getPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.31F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(4.5f));
        }
    } @Override public float getHeavyPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.72F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(5.5f));
        }
    }

    @Override
    public float multiplyPowerByStandConfigMobs(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                killerQueenSettings.killerQueenAttackMultOnMobs*0.01));
    }
    @Override
    public float multiplyPowerByStandConfigPlayers(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                killerQueenSettings.killerQueenAttackMultOnPlayers*0.01));
    }

    public float getImpaleKnockback(){
        return 1.3F;
    }

    public float getImpalePunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(((float) ((float) multiplyPowerByStandConfigPlayers(2F) * (ClientNetworking.getAppropriateConfig().
                    generalStandSettings.generalImpaleAttackMultiplier *0.01))));
        } else {
            return levelupDamageMod(((float) ((float) multiplyPowerByStandConfigMobs(12) * (ClientNetworking.getAppropriateConfig().
                    generalStandSettings.generalImpaleAttackMultiplier *0.01))));
        }
    }

    public float getAirBubbleDamage(Entity entity){
        if (currentBombStatus == BUBBLE_BOMB && isContactModeEnabled()) {
            return 0.0f;
        }

        float damage = ClientNetworking.getAppropriateConfig().killerQueenSettings.StrayCatAirBubblesDamage;
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(((float) ((float) multiplyPowerByStandConfigPlayers(damage * 0.75f))));
        } else {
            return levelupDamageMod(((float) ((float) multiplyPowerByStandConfigMobs(damage))));
        }
    }

    @Override
    public float getBarrageHitStrength(Entity entity){
        float str = super.getBarrageHitStrength(entity);
        if (str > 0.005F) {
            if (getReducedDamage(entity)) {
                str = levelupDamageMod(multiplyPowerByStandConfigPlayers(str));
            } else {
                str = levelupDamageMod(multiplyPowerByStandConfigMobs(str));
            }
        }
        if (entity instanceof LivingEntity){
            if (str >= ((LivingEntity) entity).getMaxHealth() && ClientNetworking.getAppropriateConfig().generalStandSettings.barragesOnlyKillOnLastHit){
                if (entity instanceof Player) { str = 0.00001F; }
                else { str = 0F; }
            }
        }
        return str;
    }

    @Override
    public float getBarrageFinisherStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(3));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(8));
        }
    }

    public float getKickAttackKnockback(){
        return (1.2f + ((float)this.chargedFinal/(float)getMaxKickTime())*1.6F);
    }
    public int getKickAttackKnockShieldTime(){ return 40; }

    public float getKickAttackStrength(Entity entity){
        float punchD = this.getPunchStrength(entity)*1.9F+this.getHeavyPunchStrength(entity);

        if (this.getReducedDamage(entity)){
            return (((float)this.chargedFinal/(float)getMaxKickTime())*punchD);
        } else {
            return (((float)this.chargedFinal/(float)getMaxKickTime())*punchD)+1;
        }
    }

    public float getArrowThrowStrenght() {return 0.9F;}
    public float getArrowThrowChargeMax() {return 20.0F;}


    public final float btdRange = 6.0f;

    // Data save system:
    static final String strayCatTagOld = "hasStrayCat";
    static final String strayCatTag = "strayCatData";/// Old stray cat save system
    static final String strayCatBreed = "breed";
    static final String strayCatCustomName = "customName";
    static final String strayCatItemTag = "itemTagInfo";
    //static final String strayCatPotted = "potted";
    static final String BitesTheDustTag = "hasBTD";

    @Override
    public boolean hasHandsOutRendering(){
        return (isRenderingArms || getActivePower() == BITES_THE_DUST_DAY) && self instanceof Player;
    }

    public int getMaxHandTicks(){ return 18; }

    @Override
    public void refreshArms(){
        if (!self.level().isClientSide()) {
            isRenderingArms = true;
            handTicks = getMaxHandTicks();
        }
        super.refreshArms();
    }

    @Override
    public void flipArmRendering(){
        handTicks = 0;
        isRenderingArms = false;
        saveDiscAndSync();
    }

    @Override
    public void retractHands(){ refreshArms(); }

    @Override
    public boolean rendersPlayer(){
        return hasHandsOut();
    }

    @Override
    public boolean hasHandsOut(){ return hasArmsOut || activePower == BITES_THE_DUST_DAY; }

    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        //$$0.putBoolean(strayCatTagOld, this.hasStrayCat);
        if (strayCatData == null) {
            if ($$0.contains(strayCatTag)) {
                $$0.remove(strayCatTag);
            }
        }else {
            $$0.put(strayCatTag, strayCatData);
        }

        $$0.putBoolean(BitesTheDustTag, this.hasBitesTheDust);
        $$0.putBoolean("hasArmsOut",hasArmsOut);
        $$0.putBoolean("isRenderingArms",isRenderingArms);

    }

    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
        if ($$0.contains(strayCatTag)) {
            strayCatData = $$0.getCompound(strayCatTag);
            this.hasStrayCat = !strayCatData.isEmpty();
        }

        if ($$0.contains(BitesTheDustTag)) {
            this.hasBitesTheDust = $$0.getBoolean(BitesTheDustTag);
        }
        if ($$0.contains("hasArmsOut")) {
            hasArmsOut = $$0.getBoolean("hasArmsOut");
        }
        if ($$0.contains("isRenderingArms")) {
            isRenderingArms = $$0.getBoolean("isRenderingArms");
        }
    }

    public boolean isEntityBomb(byte bStatus) {
        return bStatus == BOMB_ENTITY || bStatus == BUBBLE_CONTACT
                || bStatus == BLOCK_CONTACT || bStatus == ITEM_CONTACT
                || bStatus == ENTITY_CONTACT || isItemSpecialBombOnly(bStatus);
    }

    public boolean isItemSpecialBombOnly(byte bStatus) {
        return bStatus == ARROW_BOMB || bStatus == ARROW_CONTACT
                || bStatus == BULLET_CONTACT;
    }

    // Level stufff
    @Override public byte getMaxLevel(){ return 7; }

    public int getImpaleLevel() { return 2;}
    public int getSheerHeartAttackLevel() { return 3; }
    public int getStrayCatLevel() { return 4; }
    public int getStrayCatShieldLevel() { return 5; }
    public int getBitesTheDustLevel() { return 6; }
    public int getBitesTheDustDayLevel() { return 7; }

    public static final byte
	    PART_4 = 0,
		MANGA = 1,
		UMBRA = 2,
		GOGO = 3,
		ARTWORK = 4,
		CRACKED = 5,
		CREEPER = 6,
		STRAY = 7,
		NIGHTMARE = 8,
		LIMBUSMORTIS = 9,
		JOJOLION = 10,
		GUNPOWDER = 11,
		FINAL = 12,
		DEADLY = 13,
		YELLOW = 14,
		TAMA = 15,
		MINESWEEPER = 16,
		NOTW = 17,
		MEMENTO = 18,
		STARDUST = 19,
        MINUET = 20,
        BROWN = 21,
        GREY = 22,
        SAMURAI = 23,
        SPIRIT = 24,
        BETA = 25,
        SNOWY = 26;

    @Override
    public List<Byte> getSkinList() {
        List<Byte> l = Lists.newArrayList();
        if (inBitesTheDustMode()) {
            if (getStandEntity(this.getSelf()) instanceof KillerQueenEntity KQE) {
                l.add(KQE.getSkin());
                return l;
            }
            return null;
        }

        l.add(PART_4);
        if (this.getSelf() instanceof Player PE) {
            byte Level = ((IPlayerEntity) PE).roundabout$getStandLevel();
            ItemStack goldDisc = ((StandUser) PE).roundabout$getStandDisc();
            boolean bypass = PE.isCreative() || (!goldDisc.isEmpty() && goldDisc.getItem() instanceof MaxStandDiscItem);
            if (Level > 1 || bypass){
                l.add(MANGA);
                l.add(GOGO);
                l.add(JOJOLION);
                l.add(MINUET);
            }
            if (Level > 2 || bypass){
                l.add(ARTWORK);
                l.add(FINAL);
                l.add(YELLOW);
                l.add(BROWN);
            }
            if (Level > 3 || bypass){
                l.add(CRACKED);
                l.add(DEADLY);
                l.add(CREEPER);
                l.add(GREY);
            }
            if (Level > 4 || bypass){
                l.add(UMBRA);
                l.add(NIGHTMARE);
                l.add(LIMBUSMORTIS);
            }
            if (Level > 5 || bypass){
                l.add(TAMA);
                l.add(MEMENTO);
                l.add(GUNPOWDER);
                l.add(SNOWY);
            }
            if (Level > 6 || bypass){
                l.add(STRAY);
                l.add(NOTW);
                l.add(STARDUST);
                l.add(MINESWEEPER);
                l.add(BETA);
            }
            if (((IPlayerEntity)PE).roundabout$getUnlockedBonusSkin() || bypass){
                l.add(SAMURAI);
                l.add(SPIRIT);
            }
        }

        return l;
    }

    @Override
    public void rollSkin(){
        StandUser user = getUserData(this.self);
        if (this.self instanceof Creeper) {
            user.roundabout$setStandSkin(KillerQueenEntity.CREEPER);
        } else if (this.self instanceof WanderingTrader) {
            user.roundabout$setStandSkin(KillerQueenEntity.GUNPOWDER);
        }else if (this.self instanceof AbstractVillager) {
            user.roundabout$setStandSkin(KillerQueenEntity.JOJOLION);
        }else if (this.self instanceof EnderMan || this.self instanceof EnderDragon) {
            user.roundabout$setStandSkin(KillerQueenEntity.UMBRA);
        }else if (this.self instanceof Raider) {
            user.roundabout$setStandSkin(KillerQueenEntity.DEADLY);
        }else if (this.self instanceof Slime) {
            user.roundabout$setStandSkin(KillerQueenEntity.GOGO);
        } else if (this.self instanceof Piglin) {
            user.roundabout$setStandSkin(KillerQueenEntity.FINAL);
        } else if (this.self instanceof Rabbit) {
            user.roundabout$setStandSkin(KillerQueenEntity.ARTWORK);
        } else if (this.self instanceof IronGolem) {
            user.roundabout$setStandSkin(KillerQueenEntity.LIMBUSMORTIS);
        } else if (this.self instanceof Warden) {
            user.roundabout$setStandSkin(KillerQueenEntity.SPIRIT);
        } else if (this.self instanceof Cat) {
            double RNG = Math.random();
            if (RNG < 0.2) {
                user.roundabout$setStandSkin(KillerQueenEntity.TAMA);
            }else if (RNG < 0.4) {
                user.roundabout$setStandSkin(KillerQueenEntity.MINUET);
            }else if (RNG <= 0.7) {
                user.roundabout$setStandSkin(KillerQueenEntity.BROWN);
            }else {
                user.roundabout$setStandSkin(KillerQueenEntity.GREY);
            }
        } else if (this.self instanceof Skeleton) {
            user.roundabout$setStandSkin(KillerQueenEntity.NOTW);
        } else if (this.self instanceof SnowGolem) {
            user.roundabout$setStandSkin(KillerQueenEntity.SNOWY);
        }
    }

    public boolean isBlockDestructionEnabled() {
        return (this.bombConfig & (1 << 0)) != 0;
    }

    public boolean isContactModeEnabled() {
        return (this.bombConfig & (1 << 1)) != 0;
    }

    public boolean isItemDestructionEnabled() {
        return (this.bombConfig & (1 << 2)) != 0;
    }

    public boolean isBubbleAutoPlantingEnabled() {
        return (this.bombConfig & (1 << 3)) != 0;
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {

        boolean holdingItem = (getActivePower() == ITEM_HOLDING || getActivePower() == ITEM_CHARGE);

    	if (inBitesTheDustMode()) {
            if (canExecuteMoveWithLevel(getBitesTheDustDayLevel())) {
                setSkillIcon(context, x, y, 1, StandIcons.KILLER_QUEEN_BTD_DAY, PowerIndex.SKILL_EXTRA);
            }else {
                setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }
        } else if (canAddStrayCatto() && !holdingItem) {
            setSkillIcon(context, x, y, 1, StandIcons.KILLER_QUEEN_ADD_STRAY_CAT, PowerIndex.NO_CD);
    	} else if (isGuarding()) {
            setSkillIcon(context, x, y, 1, StandIcons.KILLER_QUEEN_BOMB_SETIINGS, PowerIndex.NO_CD);
    	} else if (isHoldingSneak() && !holdingItem){
            if (canExecuteMoveWithLevel(getImpaleLevel())) {
                setSkillIcon(context, x, y, 1, StandIcons.KILLER_QUEEN_IMPALE, PowerIndex.SKILL_1_SNEAK);
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }
        } else if (this.currentBombStatus != BOMB_NONE || holdingItem) {
            setSkillIcon(context, x, y, 1, StandIcons.KILLER_QUEEN_BOMB_DEFUSE, PowerIndex.NO_CD);
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.KILLER_QUEEN_PLANT_BOMB_MOB, PowerIndex.SKILL_2);
        }
        
    	if (inBitesTheDustMode()) {
    		setSkillIcon(context, x, y, 2, StandIcons.KILLER_QUEEN_BTD_COMBAT, PowerIndex.SKILL_EXTRA_2);
        } else if (((this.currentBombStatus == BOMB_BUBBLE) && isGuarding() || (this.activePower == PowerIndex.POWER_2_BLOCK && isBubbleAutoPlantingEnabled())) && !holdingItem) {
            setSkillIcon(context, x, y, 2, StandIcons.KILLER_QUEEN_BUBBLE_REDIRECT, PowerIndex.NO_CD);

        } else if ((this.currentBombStatus != BOMB_NONE && !(!isBubbleAutoPlantingEnabled() && isGuarding())) || holdingItem) {
            setSkillIcon(context, x, y, 2, StandIcons.KILLER_QUEEN_BOMB_DETONATE, PowerIndex.NO_CD);
        } else if (isGuarding()) {
            if (!canExecuteMoveWithLevel(getStrayCatLevel()) || !this.canUseStrayCat()) {
                setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            } else {
        		 setSkillIcon(context, x, y, 2, StandIcons.KILLER_QUEEN_BUBBLE_LAUNCH, BUBBLE_SEND_COOLDOWN);
        	}
    	} else if (isHoldingSneak()){
            setSkillIcon(context, x, y, 2, StandIcons.KILLER_QUEEN_PLANT_BOMB_ITEM, PowerIndex.SKILL_2_SNEAK);
        } else {
            setSkillIcon(context, x, y, 2, StandIcons.KILLER_QUEEN_PLANT_BOMB_BLOCK, PowerIndex.SKILL_1);
        }

        if (isHoldingSneak() && !(inBitesTheDustMode()) && !holdingItem){
            if (!canExecuteMoveWithLevel(getSheerHeartAttackLevel())) {
                setSkillIcon(context, x, y, 3, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            } else if (this.currentShaStatus != SHA_NONE) {
                if (this.currentShaStatus == SHA_SEND) {
                    setSkillIcon(context, x, y, 3, StandIcons.KILLER_QUEEN_SHA_RETREAT, PowerIndex.NO_CD);
                }else {
                    setSkillIcon(context, x, y, 3, StandIcons.KILLER_QUEEN_SHA_RETREAT_CANCEL, PowerIndex.NO_CD);
                }
        	}else {
        		setSkillIcon(context, x, y, 3, StandIcons.KILLER_QUEEN_SHA_SUMMON, SHA_COOLDOWN);
        	}
        } else if (isGuarding() && !(inBitesTheDustMode()) && !holdingItem){
            if (!canExecuteMoveWithLevel(getSheerHeartAttackLevel())) {
                setSkillIcon(context, x, y, 3, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            } else if (this.currentShaStatus != SHA_NONE) {
                if (this.currentShaStatus == SHA_SEND) {
                    setSkillIcon(context, x, y, 3, StandIcons.KILLER_QUEEN_SHA_RETREAT, PowerIndex.NO_CD);
                }else {
                    setSkillIcon(context, x, y, 3, StandIcons.KILLER_QUEEN_SHA_RETREAT_CANCEL, PowerIndex.NO_CD);
                }
            }else {
                setSkillIcon(context, x, y, 3, StandIcons.KILLER_QUEEN_SHA_THROW, SHA_COOLDOWN);
            }
    	} else {

            if (canVault() ) {
                setSkillIcon(context, x, y, 3, StandIcons.KILLER_QUEEN_VAULT, PowerIndex.GLOBAL_DASH);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
            }
        }


        if (inBitesTheDustMode()) {
        	setSkillIcon(context, x, y, 4, StandIcons.KILLER_QUEEN_BTD_DEACTIVATE, PowerIndex.NO_CD);
        }else if (isHoldingSneak()) {
            if (!canExecuteMoveWithLevel(getImpaleLevel())) {
                setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }else {
                setSkillIcon(context, x, y, 4, StandIcons.KILLER_QUEEN_HANDS_ACTIVE, HANDS_COOLDOWN);
            }
        }else{
            if (!canExecuteMoveWithLevel(getBitesTheDustLevel()) || !canBitesTheDust()) {
                setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }else {
                setSkillIcon(context, x, y, 4, StandIcons.KILLER_QUEEN_BTD_ACTIVATE, PowerIndex.SKILL_4);
            }
        }
    }
    
    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        if (getStandEntity(self) != null && !getStandEntity(self).getHeldItem().isEmpty()) {
            return slot == 4;
        }

        if (slot == 1) {
            if(inBitesTheDustMode()) {
    			return (!canBitesTheDustDay());
    		}else if (!isGuarding()) {
    			if (isHoldingSneak()) {

                    return hasArmsOut && !canAddStrayCatto();
                }
    		}
    	}
    	if (slot == 2){
            if(inBitesTheDustMode()) {
                return !canBitesTheDustCombat();
            }

            if (isGuarding() && this.currentBombStatus == BOMB_NONE && activeP != PowerIndex.POWER_2_BLOCK) {
                return !canUseStrayCat() || hasArmsOut;
            } else if (this.currentBombStatus == BOMB_BUBBLE && (activeP == PowerIndex.POWER_2_BLOCK || isGuarding())) {
                Entity target = MainUtil.getTargetEntity(this.getSelf(), 40);
                return !canBubbleTarget(target);
            }
            if (currentBombStatus != BOMB_NONE) {
                return false;
            }
            if (isHoldingSneak()) { return  !canItemPlantBomb();}

            return !canBlockPlantBomb();


    	}

        if (slot == 4) {
            if (!isHoldingSneak()) {
                return hasArmsOut;
            }
        }
    		
		return super.isAttackIneptVisually(activeP, slot);
    }
    
    @Override
    public void powerActivate(PowerContext context) {
        if (getStandEntity(self) instanceof FollowingStandEntity KQ) {
            if (!KQ.getHeldItem().isEmpty()) {
                switch (context)
                {
                    case SKILL_1_NORMAL, SKILL_1_CROUCH ->  {
                        defuseClient();
                    }
                    case SKILL_1_GUARD, SKILL_1_CROUCH_GUARD ->  {
                        this.tryBombConfig();
                    }
                    case SKILL_2_GUARD,  SKILL_2_NORMAL, SKILL_2_CROUCH_GUARD, SKILL_2_CROUCH -> {
                        int atd = getActivePower() == ITEM_CHARGE ? getAttackTimeDuring() : 0;

                        this.tryIntPower(ITEM_THROW, true, atd);
                        tryIntPowerPacket(ITEM_THROW, atd);
                    }
                    case SKILL_3_GUARD, SKILL_3_NORMAL, SKILL_3_CROUCH, SKILL_3_CROUCH_GUARD -> {
                        dash();
                    }
                }

                return;
            }
        }


        switch (context)
        {
        	case SKILL_1_NORMAL -> {
        		if (!this.inBitesTheDustMode()) {
                    if (this.canAddStrayCatto()) {
                        addStrayCattoClient();
                    }else if (this.currentBombStatus == BOMB_NONE) {
	        		    tryMobPlantBomb();
	        		}else {
	        			defuseClient();
	        		}
        		}else {
                    tryBitesTheDustDay();
                }
        	}
        	case SKILL_1_CROUCH -> {

                if (!this.inBitesTheDustMode()) {
                    if (this.canAddStrayCatto()) {
                        addStrayCattoClient();
                    }else  {
                        tryImpale();
                    }
                }else {
                    tryBitesTheDustDay();
                }
        	}
        	case SKILL_1_GUARD, SKILL_1_CROUCH_GUARD -> {
                if (!this.inBitesTheDustMode()) {
                    if (this.canAddStrayCatto()) {
                        addStrayCattoClient();
                    }else {
                        this.tryBombConfig();
                    }
                }else {
                    tryBitesTheDustDay();
                }
        	}
        	case SKILL_2_NORMAL -> {
        		if (!this.inBitesTheDustMode()) {
                    if (this.activePower == PowerIndex.POWER_2_BLOCK && isBubbleAutoPlantingEnabled()) {
                        airBubbleRedirectClient();
                    } else if (this.currentBombStatus == BOMB_NONE) {
                        tryBlockPlantBomb();
	        		}else {
                        detonateClient();
	        		}
        		}else {
                    tryBitesTheDustCombat();
                }
            }
            case SKILL_2_CROUCH_GUARD, SKILL_2_GUARD -> {
                if (!this.inBitesTheDustMode()) {
                    if (this.currentBombStatus == BOMB_BUBBLE || (activePower == PowerIndex.POWER_2_BLOCK && !isBubbleAutoPlantingEnabled())) {
                        airBubbleRedirectClient();
                    } else if (this.currentBombStatus == BOMB_NONE || !isBubbleAutoPlantingEnabled()) {
                        tryBubbleSend();
                    } else {
                        detonateClient();
                    }
                }else {
                    tryBitesTheDustCombat();
                }
            }
            case SKILL_2_CROUCH -> {
                if (!this.inBitesTheDustMode()) {

                    if (this.currentBombStatus == BOMB_NONE) {
                        if (this.canItemPlantBomb()) {
                            tryItemPlantBomb();
                        }
                    } else {
                        detonateClient();
                    }
                }else {
                    tryBitesTheDustCombat();
                }
        	}
        	case SKILL_3_NORMAL -> {
                tryToDashClient();
        	}
            case SKILL_3_CROUCH -> {
                if (inBitesTheDustMode()) {
                    tryToDashClient();
                } else {
                    tryToSendOrReturnSHA(false);
                }
            }
            case SKILL_3_GUARD, SKILL_3_CROUCH_GUARD -> {
                if (inBitesTheDustMode()) {
                    tryToDashClient();
                } else {
                    tryToSendOrReturnSHA(true);
                }
        	}
            case SKILL_4_CROUCH -> {
                if (inBitesTheDustMode()) {
                    btdDefuseClient();
                }else {
                    handsActiveClient();
                }
            }

        	case SKILL_4_NORMAL, SKILL_4_GUARD, SKILL_4_CROUCH_GUARD -> {
                if (inBitesTheDustMode()) {
                    btdDefuseClient();
                }else {
                    bitesTheDustClient();
                }
        	}
        }
    }

    public boolean isServerControlledCooldown(byte num){
        if (num == PowerIndex.SKILL_4 || num == PowerIndex.SKILL_EXTRA_2
                || num == PowerIndex.SKILL_EXTRA || num == PowerIndex.SKILL_2_SNEAK) {
            return true;
        }

        return false;

    }

    // Can methods

    @Override
    public boolean interceptAttack(){
        return !inBitesTheDustMode() && (!hasHandsOut() || (hasHandsOut() && activePower == PowerIndex.GUARD))
                || activePower == BITES_THE_DUST_DAY;
    }

    @Override
    public boolean interceptDamageEvent(DamageSource $$0, float $$1) {
        if ((!$$0.is(ModDamageTypes.TIME) && ($$0.is(DamageTypes.MOB_ATTACK)
                || $$0.is(DamageTypes.PLAYER_ATTACK)
                || $$0.is(ModDamageTypes.STAND))) && $$0.getEntity() != null) {

            if (activePower == BITES_THE_DUST_DAY && attackTimeDuring >= getBTDIFramesMinimun()) {
                playSoundIfPossible(self.level(), null, this.getSelf().blockPosition(), ModSounds.DODGE_EVENT, SoundSource.PLAYERS, 1F, 2F);
                return true;
            }

        }
        return false;
    }

    @Override
    public boolean interceptGuard(){
        return !inBitesTheDustMode() || activePower == BITES_THE_DUST_DAY;
    }

    @Override
    public boolean isMiningStand() {
        return !inBitesTheDustMode() && !hasHandsOut();
    }

    @Override
    public boolean canVault(){
        return super.canVault() && !inBitesTheDustMode();
    }

    @Override
    public boolean canGuard(){
    	if (this.getActivePower() == PowerIndex.POWER_2_BLOCK || this.getActivePower() == PowerIndex.POWER_3
                || this.detonateTimer > -1 || inBitesTheDustMode()) {
    		return false;
    	}
        return super.canGuard();
    }
    
    @Override
    public boolean canAttack() {
    	if (this.detonateTimer > -1 || inBitesTheDustMode() || hasHandsOut()) {
    		return false;
    	}
    	
    	return super.canAttack();
    }

    @Override
    public boolean cancelSprintJump(){
        if (hasHandsOut() && getActivePower() == PowerIndex.POWER_2) {
            return true;
        }

        return super.cancelSprintJump();
    }
    
    @Override
    public boolean canAttack2() {
    	if (inBitesTheDustMode() || hasHandsOut()) {
    		return false;
    	}
    	
    	return super.canAttack2();
    }

    @Override
    public boolean canInterruptPower(DamageSource sauce, Entity interrupter){
        if (getActivePower() == BITES_THE_DUST_DAY) {
            int cdr = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatActivationCooldown;

            this.setCooldown(PowerIndex.SKILL_2, cdr);
            return true;
        }

        if (this.getActivePower() == ITEM_CHARGE || this.getActivePower() == ITEM_HOLDING) {
            StandEntity standEntity = this.getStandEntity(getSelf());
            if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved() &&
                    !standEntity.getHeldItem().isEmpty()) {
                if (!this.getSelf().level().isClientSide) {
                    if (standEntity.canAcquireHeldItem) {
                        this.addItem(standEntity);
                    }
                    standEntity.setHeldItem(ItemStack.EMPTY);
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    animateStand(StandEntity.IDLE);
                    this.setCooldown(PowerIndex.SKILL_2_SNEAK, 20);
                }

                return true;
            }

            animateStand(StandEntity.ITEM_GRAB);

            return true;
        }
        if (this.getActivePower() == PowerIndex.POWER_2) {
            int cdr = ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantCooldown + 60;
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_2, cdr);
            }
            this.setCooldown(PowerIndex.SKILL_2, cdr);
            return true;
        } else if (this.getActivePower() == PowerIndex.POWER_1_SNEAK) {
            int cdr = ClientNetworking.getAppropriateConfig().generalStandSettings.impaleAttackCooldown;
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_1_SNEAK, cdr);
            }
            this.setCooldown(PowerIndex.SKILL_1_SNEAK, cdr);
            return true;
        } else {
            return super.canInterruptPower(sauce,interrupter);
        }
    }

    public boolean canAddStrayCatto() {
        if (!this.canExecuteMoveWithLevel(getStrayCatLevel()) || canUseStrayCat()) {
            return false;
        }
        Entity maybeStraycat = getTargetEntity(this.self, 3.5f);

        if (maybeStraycat instanceof StrayCatEntity StrayCatForSure) {
            if (StrayCatForSure.isOwnedBy(this.getSelf()) && !this.hasStrayCat) {
                return true;
            }
        }

        ItemStack item = this.getSelf().getMainHandItem();
        if (item.getItem() instanceof StrayCatItem) { return true; }

        return false;
    }

    public boolean canBlockPlantBomb() {
	    if (this.currentBombStatus == BOMB_NONE) {
	    	float range = getRange(blockPlantRange);

	    	Vec3 vec3d = this.getSelf().getEyePosition(0);
	        Vec3 vec3d2 = this.getSelf().getViewVector(0);
	        Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
	        
	        BlockHitResult blockHit = this.getSelf().level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, this.getSelf()));
	    	
	    	return blockHit.getType() == HitResult.Type.BLOCK;
	    }
	    return false;
    }
    public boolean canItemPlantBomb() {
        ItemStack stack = this.getSelf().getMainHandItem();

        return canItemPlantBomb(stack);
    }

    public boolean canItemPlantBomb(ItemStack stack) {
        if (isClient() && ConfigManager.getClientConfig().killerQueenSettings.itemToolsProtection) {
            if (stack.getItem().canBeDepleted() || (stack.getItem() instanceof BlockItem BI && BI.getBlock() instanceof ShulkerBoxBlock)) {
                return false;
            }
        }

        return (!stack.isEmpty() && !(MainUtil.isItemGrabBlacklisted(stack)) &&
                !(stack.getItem() instanceof BlockItem
                        && (MainUtil.isBlockBlacklisted(((BlockItem)stack.getItem()).getBlock().defaultBlockState()) ||
                        ((BlockItem)stack.getItem()).getBlock() instanceof ShulkerBoxBlock || ((BlockItem)stack.getItem()).getBlock() instanceof FancyLighterBlock)));
    }

    public float getMaxBTDHostHealth() { return 40.0f; }

    public boolean isAffectedByBitesTheDust(Entity ent) {
        return (ent instanceof Player || ent instanceof Mob)
                && !(ent instanceof FallenMob || ent instanceof StandEntity);
    }

    public boolean canBitesTheDustPlant(Entity targetEntity) {
        if (targetEntity == null) {
            return false;
        } else if (!targetEntity.isAlive() || MainUtil.isBossMob(targetEntity)
                || !isAffectedByBitesTheDust(targetEntity) || targetEntity instanceof StrayCatEntity) {
            return false;
        }
        if (targetEntity instanceof Mob || targetEntity instanceof Player) {
            LivingEntity LE = (LivingEntity)targetEntity;
            if (LE.isDeadOrDying() || LE.getMaxHealth() > getMaxBTDHostHealth()
                    || LE.getAttribute(Attributes.MAX_HEALTH).getBaseValue() > getMaxBTDHostHealth()) {
                return false;
            }

            if (LE.is(this.getSelf()) || !LE.showVehicleHealth() ||
                    LE.isInvulnerable() || (this.self.isPassenger() &&
                    this.self.getVehicle() == LE) || !this.self.hasLineOfSight(LE)
                    || PowerTypes.isInADifferentExistence(self, LE)) {
                return false;
            }

        }else {
            return false;
        }

        return !(((StandUser)targetEntity).roundabout$hasAStand()) && ((StandUser)targetEntity).rdbt$GetBtdPlantedUser() == null;
    }

    public boolean canBubbleTarget(Entity target) {
        if (target == null) { return false; }

        if (target instanceof StandEntity SE && this.self.is(SE.getUser())
                || MainUtil.getEntityIsTrulyInvisible(target) || (target instanceof LivingEntity LE && LE.getEffect(MobEffects.INVISIBILITY) != null)) {
            return false;
        }

        return true;
    }

    @Override
    public boolean onStandArrowUse() {
        if (this.self instanceof Player PE) {
            if (this.canExecuteMoveWithLevel(this.getBitesTheDustLevel())) {
                sendParticlesIfPossible(self.level(),ParticleTypes.FIREWORK, PE.getX(),
                        PE.getY() + PE.getEyeHeight(), PE.getZ(),
                        20, 0, 0, 0, 0.4);
                this.hasBitesTheDust = true;

                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BITES_THE_DUST_ARROW_EVENT, SoundSource.PLAYERS, 0.85F, 1.0f);

                syncCanBTDStatus(true);

                if (!isClient()) {
                    IPlayerEntity ipe = ((IPlayerEntity) PE);
                    byte level = ipe.roundabout$getStandLevel();
                    if (level == 7) {
                        ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.max.moves").
                                withStyle(ChatFormatting.AQUA), true);
                    } else {
                        ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.moves").
                                withStyle(ChatFormatting.AQUA), true);
                    }
                }

                return true;
            }else {
                PE.displayClientMessage(Component.translatable("item.roundabout.stand_arrow.KillerQueenEXPFail", getBitesTheDustLevel()).withStyle(ChatFormatting.RED), true);
            }
        }
        return false;
    }

    @Override
    public float inputSpeedModifiers(float basis) {
        if (activePower == BITES_THE_DUST_DAY){
            basis*=0.6f;
        }else if (this.activePower == ITEM_HOLDING) {
            basis*=0.7f;
        }else if (this.activePower == ITEM_CHARGE) {
            basis*=0.5f;
        }else if (this.activePower == PowerIndex.POWER_2) {
            if (this.getSelf().isCrouching()){
                float f = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
                float g = 1/f;
                basis *= g;
            }
            basis*= hasArmsOut ? 0.35F : 0.475F;

        } else if (this.getActivePower()==PowerIndex.POWER_1_SNEAK){
            if (this.getSelf().isCrouching()){
                float f = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
                float g = 1/f;
                basis *= g;
            }
        } else if (this.activePower == PowerIndex.BARRAGE_CHARGE_2) {
            basis*=0.5f;
        } else if (this.activePower == PowerIndex.SNEAK_ATTACK_CHARGE){
            if (this.getSelf().isCrouching()) {
                float f = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
                float g = 1 / f;
                basis *= g;
            }
            basis *= 0.6f;
        } else if (this.activePower == PowerIndex.POWER_2_BLOCK) {
            if (this.getSelf().isCrouching()) {
                float f = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
                float g = 1 / f;
                basis *= g;
            }
            basis *= 0.7f;
        }
        
        return super.inputSpeedModifiers(basis);
    }

    public void addItem(StandEntity standEntity){
        addItemLight(standEntity);

        S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_2_SNEAK, ClientNetworking.getAppropriateConfig().generalStandSettings.objectPocketCooldown);
        this.setCooldown(PowerIndex.SKILL_2_SNEAK, ClientNetworking.getAppropriateConfig().generalStandSettings.objectPocketCooldown);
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

    @Override
    public boolean setPowerAttack() {
        if (hasArmsOut) {
            return false;
        }
        return super.setPowerAttack();
    }

    @Override
    public boolean setPowerBarrageCharge() {
        if (hasArmsOut)
            return false;

        return super.setPowerBarrageCharge();
    }

    @Override
    public boolean setPowerGuard(){
        if (this.getSelf() instanceof Player) {
            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved()) {
                if (!standEntity.getHeldItem().isEmpty()) {
                    if (!this.getSelf().level().isClientSide) {
                        if (standEntity.canAcquireHeldItem) {
                            if ((this.getActivePower() == ITEM_CHARGE || this.getActivePower() == ITEM_THROW /*|| this.getActivePower() == ARROW_HOLDING*/)
                                    && this.getAttackTimeDuring() < 10) {
                                return false;
                            }
                            this.addItem(standEntity);
                        }


                        animateStand(StandEntity.ITEM_RETRACT);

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
                }
            }
        }
        return super.setPowerGuard();
    }

    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (!consumeClickInput) {
            if (this.mobPlantTicks > 0 || this.impaleTicks > 0) {
                return;
            }

            if (holdDownClick && !hasArmsOut) {
                if (!keyIsDown) {
                    if (activePower == ITEM_CHARGE) {
                        int atd = this.getAttackTimeDuring();
                        this.tryIntPower(ITEM_THROW, true, atd);
                        tryIntPowerPacket(ITEM_THROW, atd);

                    }else if (this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
                        int atd = this.getAttackTimeDuring();
                        this.tryIntPower(PowerIndex.SNEAK_ATTACK, true, atd);
                        tryIntPowerPacket(PowerIndex.SNEAK_ATTACK, atd);
                    }
                    holdDownClick = false;
                }
            } else if (keyIsDown && !hasArmsOut) {
                if (this.activePower == ITEM_HOLDING) {
                    this.tryPower(ITEM_CHARGE, true);
                    holdDownClick = true;
                    tryPowerPacket(ITEM_CHARGE);
                }else if (!isHoldingSneak()) {
                    super.buttonInputAttack(keyIsDown, options);
                } else {
                    if (this.canAttack()) {
                        this.tryPower(PowerIndex.SNEAK_ATTACK_CHARGE, true);
                        holdDownClick = true;
                        tryPowerPacket(PowerIndex.SNEAK_ATTACK_CHARGE);
                    } else if(!hasHandsOut()) {
                        super.buttonInputAttack(keyIsDown, options);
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
    	if (this.getActivePower() == PowerIndex.SNEAK_ATTACK){
            kickAttackImpact(target);
        }else if (this.getActivePower() == PowerIndex.POWER_2) {
            mobPlantImpact(target);
        }else if (this.getActivePower() == PowerIndex.POWER_1_SNEAK) {
            impaleImpact(target);
        }

    	super.handleStandAttack(player,target);
    }
    

    public void standMobPlant(){
        /*By setting this to -10, there is a delay between the stand retracting*/

        if (this.self instanceof Player){
            if (isPacketPlayer()){
                this.setAttackTimeDuring(-15);
                this.mobPlantTicks = 15;
                tryIntToServerPacket(PacketDataIndex.INT_STAND_ATTACK,getTargetEntityId2(getRange(mobPlantRange)));
            }
        } else {
            /*Caps how far out the punch goes*/
            Entity targetEntity = getTargetEntity(this.self, getRange(mobPlantRange));
            this.mobPlantImpact(targetEntity);
        }


    }

    public void standImpale(){
        /*By setting this to -10, there is a delay between the stand retracting*/

        if (this.self instanceof Player){
            if (isPacketPlayer()){
                this.setAttackTimeDuring(-20);
                this.impaleTicks = 15;
                tryIntToServerPacket(PacketDataIndex.INT_STAND_ATTACK,getTargetEntityId2(impaleRange));
            }
        } else {
            /*Caps how far out the punch goes*/
            Entity targetEntity = getTargetEntity(this.self,impaleRange);
            this.impaleImpact(targetEntity);
        }
    }

    public SoundEvent getImpaleSound(){
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();

        if (skn == SAMURAI || skn == SPIRIT) {
            return ModSounds.KQ_SAMURAI_STAB_EVENT;
        }

        return ModSounds.KILLER_QUEEN_IMPALE_EVENT;
    }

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
            float volume = 0.95f;

            byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();

            if (skn == SAMURAI || skn == SPIRIT) {
                volume = 0.75f;
            }
            if (!this.self.level().isClientSide()) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, volume, pitch);
            }
        }
    }

    public SoundEvent getImpaleMissSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();

        if (skn == SAMURAI || skn == SPIRIT) {
            return ModSounds.KQ_SAMURAI_WHOOSH_1_EVENT;
        }

        return super.getImpaleMissSound();
    }

    public void mobPlantImpact(Entity entity) {
        if (activePower == PowerIndex.POWER_2){
            this.setAttackTimeDuring(-10);

            if (entity != null && entity.distanceTo(self) > (getRange(mobPlantRange))) {
                entity = null;
            }
            if (entity instanceof StandEntity) {
                entity = null;
            }
            if (entity != null) {
                if (entity instanceof LivingEntity LE) {
                    addEXP(1, LE);
                }

                this.bombEntity = entity;
                this.currentBombStatus = BOMB_ENTITY;
                this.syncBombStatus(BOMB_ENTITY);
                int entID = entity.getId();
                this.bombEntityID = entID;

                if (this.self instanceof Player pl) {
                    S2CPacketUtil.sendIntPowerDataPacket(pl, PowersKillerQueen.ENTITY_BOMB, entID);

                    S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), MOB_PLANT);

                }
            }
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantCooldown);
            }
            this.setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantCooldown);
        }
    }

    /*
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
                /*The last hit in a string has more power and knockback if you commit to it *
                pow = getHeavyPunchStrength(entity);
                knockbackStrength = 1F;
                lasthit = true;
            } else {
                pow = getPunchStrength(entity);
                knockbackStrength = 0.2F;
            }
            if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                if (entity instanceof LivingEntity LE){

                    if (lasthit){addEXP(2,LE);} else {addEXP(1,LE);}
                }

                takeDeterminedKnockback(this.self, entity, knockbackStrength);
            } else {
                if (this.activePowerPhase >= this.activePowerPhaseMax) {
                    if (entity instanceof LivingEntity LE && ((StandUser)LE).roundabout$getStandPowers().interceptGuard()
                            && LE.isBlocking() && !((StandUser) LE).roundabout$isGuarding()){
                        knockShield2(entity, 60);
                    } else {
                        knockShield2(entity, 40);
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
        float volume = 0.95F;
        float pitch = 1F;
        if (this.activePowerPhase >= this.activePowerPhaseMax) {

            if (!this.self.level().isClientSide()) {
                playTheLastHitSound();
            }

            if (entity != null) {
                SE = getLastPunchHitSounds();
                volume = 1.15F;
                pitch = 1.2F;
            } else {
                SE = ModSounds.PUNCH_2_SOUND_EVENT;
            }
        } else {
            if (entity != null) {
                SE = getPunchHitSound();
                pitch = 1.1F + 0.07F * activePowerPhase;
                volume = 1.15F;
            } else {
                SE = ModSounds.PUNCH_1_SOUND_EVENT;
            }
        }

        if (!this.self.level().isClientSide()) {
            if (entity != null) {
                hitParticles(entity);
            } else {
            }
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, volume, pitch);
        }
    }*/



    // realized that somebody had made the punchImpact more costumazable so now I just added the volume costumization to it
    public float getPunchLandVolume(){ return 1.15F; }
    public float getPunchLandLastVolume(){ return 1.15F; }

    public void kickAttackImpact(Entity entity){
    	 this.setAttackTimeDuring(-20);
        if (entity != null && entity.distanceTo(self) > getReach()+0.5f) {
            entity = null;
        }
         if (entity != null) {
             if (chargedFinal < getMaxKickTime()) {
            	 hitParticles(entity);
             }else {
                 hitParticlesCenter(entity);
             }

             float pow;
             float knockbackStrength;
             pow = getKickAttackStrength(entity);
             knockbackStrength = getKickAttackKnockback();
             
             if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                 if (entity instanceof LivingEntity LE) {
                     if (chargedFinal >= getMaxKickTime()) {
                         addEXP(5, LE);
                     } else {
                         addEXP(1, LE);
                     }
                 }
                 takeDeterminedKnockbackWithY(this.self, entity, knockbackStrength);
             } else {
                 if (chargedFinal >= getMaxKickTime()) {
                     knockShield2(entity, getKickAttackKnockShieldTime());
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
         float volume = 1.05F;
         byte soundShiba = SHIBA;
         float pitch = 1F;

         if (entity != null) {
             if (chargedFinal >= getMaxKickTime()) {
                 SE = getHeavyPunchSound();
             }else {
                 SE = getKickSound();
             }
             pitch = 1.2F;
         } else {
             byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();

             if (skn == SAMURAI || skn == SPIRIT) {
                 SE = ModSounds.KQ_SAMURAI_WHOOSH_2_EVENT;
             }else {
                 SE = ModSounds.PUNCH_2_SOUND_EVENT;
             }
         }
         if (chargedFinal >= getMaxKickTime()) {
             soundShiba = SHIBABA;
             if (entity != null) { volume = 2.61F; }
         }


         if (!this.self.level().isClientSide()) {
             playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, volume, pitch);
             this.playStandUserOnlySoundsIfNearby(soundShiba, 15, false, true);
         }
    }
    @Override
    public void poseStand(byte r) {
        if (!inBitesTheDustMode() || r == OffsetIndex.LOOSE) {
            super.poseStand(r);
        }
    }

    @Override
    public void animateStand(byte r){
        if (!inBitesTheDustMode() || r == KillerQueenEntity.BITES_THE_DUST_FOLLOW) {
            super.animateStand(r);
        }
    }

    @Override
    public boolean setPowerNone() {
        boolean result = super.setPowerNone();
        StandEntity stand = this.getStandEntity(this.self);
        if (inBitesTheDustMode()) {
            if (stand instanceof FollowingStandEntity FSE) {
                FSE.setOffsetType(OffsetIndex.LOOSE);
            }
        }
        getStandUserSelf().roundabout$setStandAnimation(NONE);


        return result;
    }
    
    @Override
    public boolean setPowerOther(int move, int lastMove) {
    	if (move == PowerIndex.POWER_1) {
            return this.blockPlantBomb();
        } else if (move == ITEM_PLANT) {
            return this.itemPlantBomb();
    	} else if (move == BITES_THE_DUST_CHASE) {
    		return startBiteTheDustPlant();
    	} else if (move == PowersKillerQueen.DEFUSE) {
    		return defuseServer();
        } else if (move == BITES_THE_DUST_DEFUSE) {
            return btdDefuseServer();
    	} else if (move == PowerIndex.POWER_2) {
    		return mobPlantBomb();
        } else if (move == PowerIndex.POWER_1_SNEAK) {
            return impale();
        } else if (move == PowerIndex.POWER_2_BLOCK) {
            return this.startBubbleSend();
    	} else if (move == PowerIndex.POWER_3) {
    		return this.sendOrReturnSHA(false);
        } else if (move == PowerIndex.POWER_3_BLOCK) {
            return this.sendOrReturnSHA(true);
    	} else if (move == DETONATE) {
    		return detonate();
    	} else if (move == PowerIndex.SNEAK_ATTACK_CHARGE){
            return this.setPowerKickWindup();
        } else if (move == PowerIndex.SNEAK_ATTACK){
            return this.setPowerKick();
        } else if (move == ITEM_CHARGE){
            return this.setPowerArrowCharge();
        } else if (move == ITEM_THROW){
            return setPowerArrowThrow();
        } else if (move == PowerIndex.VAULT && !inBitesTheDustMode()){
            return this.vault();
        } else if (move == STRAY_CAT_ADD) {
            boolean attempt = addStrayCatto();
            if (attempt && !isClient() && self instanceof Player PE) {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.moves").
                        withStyle(ChatFormatting.AQUA), true);

            }
            return attempt;
        }else if (move == REMOVE_STRAY_CAT) {
            if (hasStrayCat) {
                removeStrayCat();
            }
            return true;
        } else if (move == BITES_THE_DUST_COMBAT) {
            return this.bitesTheDustCombatActivate();
        } else if (move == BITES_THE_DUST_DAY) {
            return setPowerBTDDayActivate();
        } else if (move == PowerIndex.POWER_4_SNEAK) {
            switchHands();
            return true;
        }
    	
    	return super.setPowerOther(move,  lastMove);
    }
    
    // Client2Server Receiver Methods

    private boolean bubbleSendedSuccesfully = false;

    @Override
    public boolean tryPower(int move, boolean forced) {
        if (move == BITES_THE_DUST_DEFUSE) { btdTicksMax = 0; }

        if (!this.getSelf().level().isClientSide && (this.getActivePower() == PowerIndex.POWER_2)) {
            this.stopSoundsIfNearby(MOB_PLANT_WINDUP, 100,true);
        }
        if (!this.getSelf().level().isClientSide && this.getActivePower() == PowerIndex.POWER_1_SNEAK) {
            this.stopSoundsIfNearby(IMPALE_NOISE, 100, true);
        }
        if (!this.getSelf().level().isClientSide && this.getActivePower() == BITES_THE_DUST_DAY) {
            this.stopSoundsIfNearby(BTD_DAY_WINDUP, 100, true);
        }

        if (hasArmsOut && (move == PowerIndex.BARRAGE || move == PowerIndex.BARRAGE_CHARGE
                || move == PowerIndex.SNEAK_ATTACK_CHARGE || move == PowerIndex.SNEAK_ATTACK))
            return false;


        if (this.getActivePower() == PowerIndex.POWER_2_BLOCK && move != PowerIndex.POWER_2_BLOCK && move != PowerIndex.POWER_2_EXTRA
                && !(bubbleSendedSuccesfully)) {
            this.stopSoundsIfNearby(AIRBUBBLE, 100, false);
        }


        if (getActivePower() == PowerIndex.POWER_2 && move != PowerIndex.POWER_2 ) {
            int cdr = Math.round(ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantCooldown * 0.75f);

            this.setCooldown(PowerIndex.SKILL_2, cdr);
        }

        StandEntity stand = getStandEntity(this.self);

        if (!isClient()) {
            if (this.getActivePower() == BITES_THE_DUST_CHASE && !inBitesTheDustMode()) {
                if (Objects.nonNull(stand) && stand instanceof KillerQueenEntity && move != BITES_THE_DUST_CHASE){
                    stand.setFadePercent(100);
                }
            }

            if (move != BITES_THE_DUST_CHASE && (this.getActivePower() == BITES_THE_DUST_CHASE && !inBitesTheDustMode())) {
                this.stopSoundsIfNearby(BTD_NOISE, 100, true);
            }

            if ((this.getActivePower() == PowerIndex.BARRAGE || this.getActivePower() == PowerIndex.BARRAGE_CHARGE)
                    && (move != PowerIndex.BARRAGE && move != PowerIndex.BARRAGE_CHARGE)){
                this.stopSoundsIfNearby(SoundIndex.BARRAGE_SOUND_GROUP, 100, false);
            }

            StandEntity standEntity = ((StandUser) this.getSelf()).roundabout$getStand();
            if (standEntity != null) {
                if (!standEntity.getHeldItem().isEmpty() && move != ITEM_CHARGE && move != ITEM_THROW){
                    animateStand(StandEntity.ITEM_RETRACT);

                    if (standEntity.canAcquireHeldItem) {
                        if ((this.getActivePower() == ITEM_CHARGE || this.getActivePower() == ITEM_THROW /*|| this.getActivePower() == ARROW_HOLDING*/)
                                && this.getAttackTimeDuring() < 10) {
                            return false;
                        }
                        this.addItem(standEntity);
                        standEntity.setHeldItem(ItemStack.EMPTY);
                    }
                }
            }
        }

        return super.tryPower(move, forced);
    }

    public Entity entityTargetBuffer = null;

    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime) {
    	if (move == PowerIndex.SNEAK_ATTACK || move == ITEM_THROW) {
            this.chargedFinal = chargeTime;
        }else if (move == BOMB_SIZE) {
            bombSize = chargeTime;
        }else if (move == BOMB_CONFIG) {
            this.bombConfig = chargeTime;
            if (bombBlock != null) {
                bombBlock.setOnContact(isContactModeEnabled());
            }
        } else if (move == ITEM_PLANT) {
            this.plantInventorySlot = chargeTime;
        } else if (move == PowerIndex.POWER_2_EXTRA) {
            Entity ent = this.getSelf().level().getEntity(chargeTime);
            if (this.canBubbleTarget(ent)) {

                if (this.self instanceof ServerPlayer pl) {
                    S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), BUBBLE_TARGET);
                }

                if (this.bombBubble != null && !this.bombBubble.isRemoved()) {
                    this.bombBubble.setTarget(ent);
                }else {
                    this.entityTargetBuffer = ent;
                }
            }
        }

        return super.tryIntPower(move, forced, chargeTime);
    }

    @Override
    public boolean tryPosPower(int move, boolean forced, Vec3 pos){
        savedPos = pos;
        return tryPower(move, forced);
    }
    
    // Server2Client Receiver Methods

    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower) {
            case BTD_TICKS_DESACTIVATED -> {
                if (data < 0) {
                    btdTicks = -1;
                }else {
                    btdTicks = data;
                }
            }
            case BTD_ACTIVATIONS -> {
                combatActivations = data;
                btdTicks = 0;
            }
            case PLANTED-> {
               this.currentBombStatus = (byte)data;
               if (data == BOMB_NONE) {
                   if (this.activePower != PowerIndex.POWER_2_BLOCK) {
                       this.entityTargetBuffer = null;
                       this.bombBubble = null;
                       this.bombBubbleID = -1;
                   }
            	   this.setPowerNone();
                   this.bombEntity = null;
                   this.bombEntityID = -1;
               }
               if (inBitesTheDustMode()) {
                   this.btdTicks = 0;
               }
               else {
                   btdTicks = -1;
                   btdTicksMax = 0;
                   bitesTheDustPlantedEntity = null;
               }
            }
            case PowersKillerQueen.SHEER_HEART_ATTACK-> {
                this.currentShaStatus = (byte)data;
                if (this.currentShaStatus == SHA_NONE && this.isClient()) {
                    this.SHA = null;
                }
            }
            case PowersKillerQueen.STRAY_CAT-> {
                this.hasStrayCat = data == 1;
            }
            case PowersKillerQueen.BTD_POWER-> {
                if (data == 1) {
                    this.hasBitesTheDust = true;
                }
            }
            case PowersKillerQueen.ENTITY_BOMB -> {
                if (data == -1) {
                    bombEntityID = -1;
                    bombEntity = null;
                }else {
                    this.bombEntityID = data;
                    this.bombEntity = this.getSelf().level().getEntity(data);
                }
            }
            case PowersKillerQueen.BTD_ENTITY -> {
                if (data == -1) {
                    bitesTheDustPlantedEntity = null;
                }else {
                    Entity ent = this.getSelf().level().getEntity(data);
                    if (ent instanceof LivingEntity LE) {
                        this.bitesTheDustPlantedEntity = LE;
                    }
                }
            }
            case PowersKillerQueen.ENTITY_SHA -> {
                this.SHA = (SheerHeartAttackEntity) this.getSelf().level().getEntity(data);
            }
            case PowersKillerQueen.BUBBLE_BOMB -> {
                this.bombBubbleID = data;
                this.bombBubble = (StrayCatAirBubble) this.getSelf().level().getEntity(data);
                this.entityTargetBuffer = null;
            }
            case BTD_MAX_TICKS -> {btdTicksMax = data;}

        }
        super.updatePowerInt(activePower,data);
    }
    
   
    
    @Override
    public void updateUniqueMoves() {
    	if (this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE){
            updateKickAttackCharge();
        } else if (this.getActivePower() == PowerIndex.SNEAK_ATTACK){
            updateKickAttack();
        } else if (this.getActivePower() == ITEM_CHARGE){
            updateArrowCharge();
        } else if (this.getActivePower() == ITEM_THROW){
            updateItemThrow();
        } else if (this.getActivePower() == PowerIndex.POWER_2) {
            updateMobPlant();
        } else if (this.getActivePower() == PowerIndex.POWER_1_SNEAK) {
            updateImpale();
        } else if (this.getActivePower() == PowerIndex.POWER_2_BLOCK) {
            bubbleLaunchUpdate();
        } else if (this.getActivePower() == BITES_THE_DUST_DAY) {
            updateBTDDayActivation();
        }

    	super.updateUniqueMoves();
    }

    private void sendDetonationInflation(Entity target, int value) {
        if (!this.self.level().isClientSide && target instanceof LivingEntity LE) {
            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            int targetId = LE.getId();

            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }

                S2CPacketUtil.syncKqInflaton(serverPlayerEntity, targetId, value);
            }
        }
    }

    private void updateDetonate() {
        if (this.currentBombStatus == BOMB_NONE) {
            this.detonateTimer = -1;
            if (this.getActivePower() == DETONATE) {
                this.setPowerNone();
            }
        }
        if (this.detonateTimer != -1) {
            if (detonateTimer > getDetonateWindup() - 2) {
                if (bombEntity instanceof StrayCatEntity SC && SC.getBubbleShield()) {
                    detonateTimer = getDetonateWindup() - 2;
                    sendDetonationInflation(bombEntity, -1);
                    //((StandUser)bombEntity).roundabout$setExplosionInflation(-1);
                    if (this.getActivePower() == DETONATE) {
                        this.setPowerNone();
                    }
                }else {
                    Entity bomb = bombEntity;

                    if (this.currentBombStatus == BOMB_BLOCK) {
                        bomb = bombBlock;
                    } else if (currentBombStatus == BOMB_BUBBLE) {
                        bomb = bombBubble;
                    } else if (currentBombStatus == BOMB_ITEM) {
                        bomb = bombPlantedItem;
                    }

                    if (bomb != null) {
                        AABB wallBox = bomb.getBoundingBox().inflate(0.5f);

                        for (StrayCatEntity entity : bomb.level().getEntitiesOfClass(
                                StrayCatEntity.class, wallBox)) {
                            double dist = MainUtil.cheapDistanceTo(
                                    bomb.getX(),
                                    bomb.getY(),
                                    bomb.getZ(),
                                    entity.getX(),
                                    entity.getY(),
                                    entity.getZ()
                            );
                            if (dist < 1.5 && entity.getBubbleShield()) {
                                detonateTimer = getDetonateWindup() - 2;
                                if (this.getActivePower() == DETONATE) {
                                    this.setPowerNone();
                                }
                                break;
                            }
                        }
                    }
                }
            }

            if (this.detonateTimer >= getDetonateWindup()) {
                this.setAttackTimeDuring(-10);
                this.explode();
                this.detonateTimer = -1;
            } else  {
                this.detonateTimer++;
            }
            if (!(bombEntity instanceof StrayCatEntity SC && SC.getBubbleShield())
                    && (currentBombStatus != ARROW_BOMB && isEntityBomb(currentBombStatus))) {
                float percent = detonateTimer / (float) getDetonateWindup();
                if (bombEntity instanceof LivingEntity && bombEntity.isAlive()) {
                    //((StandUser)bombEntity).roundabout$setExplosionInflation((int)(percent * 18));
                    sendDetonationInflation(bombEntity, (int)(percent * 18));
                }
                if (bombEntity != null && self.tickCount % 3 == 0 && percent > 0.1f) {
                    Vec3 vec = getRandPos(bombEntity);

                    if ( percent < 0.45f) {
                        sendParticlesIfPossible(self.level(),ParticleTypes.SMALL_FLAME,
                                vec.x, vec.y, vec.z,
                                8, 0.2, 0.1, 0.2, 0.01);
                    }else if (percent < 0.9f) {
                        sendParticlesIfPossible(self.level(),ParticleTypes.FLAME,
                                vec.x, vec.y, vec.z,
                                4, 0.3, 0.1, 0.3, 0.01);
                    }
                    if (bombEntity instanceof Projectile){
                        bombEntity.discard();
                    }
                }
            }

        }else if (this.getActivePower() == DETONATE) {
            this.setPowerNone();
        }
    }

    public void updateMobPlant(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring >= getMobPlantWindup()) {
                this.standMobPlant();
            } else {
                if (hasHandsOut()) { refreshArms(); }

                if (!this.getSelf().level().isClientSide()) {
                    if(this.attackTimeDuring%4==0) {
                        sendParticlesIfPossible(self.level(),ModParticles.MENACING,
                                this.getSelf().getX(), this.getSelf().getY() + 0.3, this.getSelf().getZ(),
                                1, 0.2, 0.02, 0.2, 0.05);
                    }
                }
            }
        }
    }

    public int getBTDDayActivationWindup() {
        return 80;
    }
    public int getBTDIFramesMinimun() {
        return 70;
    }

    public void updateBTDDayActivation() {
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring >= getBTDDayActivationWindup()) {
                bitesTheDustDayActivate();
                setPowerNone();
            } else {
                refreshArms();

                if (attackTimeDuring == 4 && !(this.getSelf() instanceof Player PE &&
                        ((IPlayerEntity)PE).roundabout$getMaskInventory().getItem(1).is(ModItems.BLANK_MASK))) {

                    if (this.self instanceof Player pe && ((IPlayerEntity)pe).roundabout$getVoiceData() instanceof KiraPartFourVoice KV) {
                        if (!KV.inTheMiddleOfTalking()) {
                            KV.forceTalkingTicks(77);
                            playSoundsIfNearby(BTD_DAY_WINDUP_LINE, 32, false, true);
                        }
                    }
                }

                if (!this.getSelf().level().isClientSide()) {
                    if(this.attackTimeDuring%4==0) {
                        sendParticlesIfPossible(self.level(),ModParticles.MENACING,
                                this.getSelf().getX(), this.getSelf().getY() + 0.3, this.getSelf().getZ(),
                                1, 0.2, 0.02, 0.2, 0.05);
                    }
                }
            }
        }
    }

    public void updateImpale(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring > 24) {
                this.standImpale();
            } else {
                if (!this.getSelf().level().isClientSide()) {
                    if(this.attackTimeDuring%4==0) {
                        sendParticlesIfPossible(self.level(),ModParticles.MENACING,
                                this.getSelf().getX(), this.getSelf().getY() + 0.3, this.getSelf().getZ(),
                                1, 0.2, 0.2, 0.2, 0.05);
                    }
                }
                if (attackTimeDuring == 6) {
                    byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();

                    if (skn == SAMURAI || skn == SPIRIT) {

                        playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.KQ_SAMURAI_SHEATHE_EVENT, SoundSource.PLAYERS, 0.7f, 1f);
                    }
                }
            }
        }
    }

    public void updateKickAttackCharge(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring >= getMaxKickTime() &&
                    (!(this.getSelf() instanceof Player) || (this.self.level().isClientSide() && isPacketPlayer()))){
                int atd = this.getAttackTimeDuring();
                ((StandUser) this.getSelf()).roundabout$tryIntPower(PowerIndex.SNEAK_ATTACK, true, getMaxKickTime());
                if (this.self.level().isClientSide()){
                    tryIntPowerPacket(PowerIndex.SNEAK_ATTACK,atd);
                }
            }

            if (attackTimeDuring == 6) {
                byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();

                if (skn == SAMURAI || skn == SPIRIT) {

                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.KQ_SAMURAI_SHEATHE_EVENT, SoundSource.PLAYERS, 0.7f, 1f);
                }
            }
        }
    }

    public void updateArrowCharge(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring >= getArrowThrowChargeMax() &&
                    (!(this.getSelf() instanceof Player))){
                int atd = this.getAttackTimeDuring();
                ((StandUser) this.getSelf()).roundabout$tryIntPower(ITEM_THROW, true, getMaxKickTime());
                if (this.self.level().isClientSide()){
                    tryIntPowerPacket(ITEM_THROW,atd);
                }
            }
        }
    }
    
    public void updateKickAttack(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring == 5) {
            	if (chargedFinal >= getMaxKickTime()) {
                    this.setAttackTimeMax((int) (ClientNetworking.getAppropriateConfig().killerQueenSettings.kickMinimumCooldown + chargedFinal * 1.5));
                } else {
                    this.setAttackTimeMax((int) (ClientNetworking.getAppropriateConfig().killerQueenSettings.kickMinimumCooldown + chargedFinal));
                }
                this.setAttackTime(0);
                this.setActivePowerPhase(this.getActivePowerPhaseMax());

                if (this.self instanceof Player){
                    if (isPacketPlayer()){
                        this.attackTimeDuring = -10;
                        C2SPacketUtil.intToServerPacket(PacketDataIndex.INT_STAND_ATTACK,getTargetEntityId());
                    }
                } else {
                    /*Caps how far out the punch goes*/
                    Entity targetEntity = getTargetEntity(this.self,-1);
                    kickAttackImpact(targetEntity);
                }
            }
        }
    }

    public void updateItemThrow() {
        if (this.attackTimeDuring > 4) {
            this.setAttackTimeMax(30);
            this.setAttackTime(0);
            this.setActivePowerPhase(this.getActivePowerPhaseMax());
            if (!isClient()) { itemThrow(); }
        }
    }

    public float getStrenghtFromTime(int charged) {
        float $$1 = ((float)charged / getArrowThrowChargeMax()) * 0.75f + 0.25f;
        $$1 = (($$1 * $$1 + $$1 * 2.0F) / 3.0F);

        if ($$1 > getArrowThrowStrenght()) { $$1 = getArrowThrowStrenght(); }

        return $$1;
    }

    public void itemThrow() {
        StandEntity KQ = getStandEntity(self);
        if (KQ != null) {
            ItemStack stack = KQ.getHeldItem();
            if (stack.is(ModItems.KNIFE)) {
                KnifeEntity knife = new KnifeEntity(self.level(), self, stack);

                knife.shootFromRotation(self, self.getXRot(), self.getYRot(), -0.5F, 1.65F, 1.0F);

                knife.pickup = AbstractArrow.Pickup.DISALLOWED;

                bombEntity = knife;
                syncBombStatus(ARROW_BOMB);

                self.level().addFreshEntity(knife);

            }else if (stack.getItem() instanceof EnderpearlItem) {
                BombPlantedEnderpearl pearl = new BombPlantedEnderpearl(self.level(), self);

                pearl.setItem(stack);
                pearl.shootFromRotation(self, self.getXRot(), self.getYRot(), 0.0F, 1.2F, 1.0F);
                pearl.setOwner(self);

                bombEntity = pearl;
                syncBombStatus(ARROW_BOMB);

                if (self instanceof Player PE) {
                    PE.getCooldowns().addCooldown(stack.getItem(), 20);
                }

                self.level().addFreshEntity(pearl);

            }else if (stack.getItem() instanceof SniperAmmoItem) {
                RoundaboutBulletEntity bullet = new RoundaboutBulletEntity(self.level(), self);
                bullet.shootFromRotation(self, self.getXRot(), self.getYRot(), 0.0F, 4.5F, 0F);
                bullet.setAmmoType(RoundaboutBulletEntity.SNIPER);
                bullet.isKillerQueen = true;

                self.level().addFreshEntity(bullet);
                bombEntity = bullet;
                syncBombStatus(ARROW_BOMB);
                playSoundIfPossible(self.level(),bullet,ModSounds.BLOCK_THROW_EVENT, SoundSource.PLAYERS,  1.0F, 1.3F);

            }else if (stack.getItem() instanceof SpectralArrowItem || stack.getItem() instanceof ArrowItem) {
                float $$1 = getStrenghtFromTime(chargedFinal);

                AbstractArrow arrow;
                if (stack.getItem() instanceof SpectralArrowItem) {
                    arrow = new BombPlantedSpectralArrow(self.level(), self);
                } else {
                    BombPlantedArrow bArrow = new BombPlantedArrow(self.level(), self);
                    bArrow.setEffectsFromItem(stack);

                    arrow = bArrow;
                }

                if (!(self instanceof Player PL && PL.getAbilities().instabuild)) {
                    stack.shrink(1);
                }

                arrow.shootFromRotation(self, self.getXRot(), self.getYRot(), 0.0F, $$1 * 3.0F, 1.0F);
                arrow.pickup = AbstractArrow.Pickup.DISALLOWED;

                self.level().addFreshEntity(arrow);
                bombEntity = arrow;

                syncBombStatus(ARROW_BOMB);
            }
            if (this.self instanceof Player && bombEntity != null) {
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),
                        PowersKillerQueen.ENTITY_BOMB, bombEntity.getId());
            }
            playSoundIfPossible(self.level(), bombEntity, ModSounds.BLOCK_THROW_EVENT, SoundSource.PLAYERS,  1.0F, 1.3F);
            KQ.setHeldItem(ItemStack.EMPTY);
        }
        this.setAttackTimeDuring(-20);
    }
    
    
    // Clients Move sender/try:

    public void handsActiveClient(){
        if (!onCooldown(HANDS_COOLDOWN)) {
            if (canAttackHeavy()) {
                if (canExecuteMoveWithLevel(getImpaleLevel())) {
                    tryPowerPacket(PowerIndex.POWER_4_SNEAK);
                    setCooldown(HANDS_COOLDOWN, 7);
                }
            }
        }
    }
    
    public void tryToDashClient(){
        if (!doVault()){
            dash();
        }
    }

    @Override
    public boolean doVault(){
        if (inBitesTheDustMode()) {
            return false;
        }
        return super.doVault();
    }

    public void tryToSendOrReturnSHA(boolean shaThrow) {
        if (!this.onCooldown(SHA_COOLDOWN) && canExecuteMoveWithLevel(getSheerHeartAttackLevel())) {
            if (shaThrow) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3_BLOCK, true);
                tryPowerPacket(PowerIndex.POWER_3_BLOCK);
            } else {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3, true);
                tryPowerPacket(PowerIndex.POWER_3);
            }
        }
    }

    public void tryBitesTheDustCombat() {
        if (canBitesTheDustCombat() && !onCooldown(PowerIndex.SKILL_EXTRA_2)) {
            ((StandUser) this.getSelf()).roundabout$tryPower(BITES_THE_DUST_COMBAT, true);
            tryPowerPacket(BITES_THE_DUST_COMBAT);
        }
    }

    public void tryBitesTheDustDay() {
        if (canExecuteMoveWithLevel(getBitesTheDustDayLevel()) && canBitesTheDustDay() && !onCooldown(PowerIndex.SKILL_EXTRA)) {
            if (this.activePower == BITES_THE_DUST_DAY) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                tryPowerPacket(PowerIndex.NONE);
            } else {
                ((StandUser) this.getSelf()).roundabout$tryPower(BITES_THE_DUST_DAY, true);
                tryPowerPacket(BITES_THE_DUST_DAY);
            }
        }
    }

    public boolean canBitesTheDustDay() {
        return ClientNetworking.getAppropriateConfig().killerQueenSettings.canUseBitesTheDustDayMode;
    }

    public boolean canBitesTheDustCombat() {
        return currentBombStatus != BITES_THE_DUST_BIGGER && (combatActivations < getMaxBitesTheDustDetonations() || getMaxBitesTheDustDetonations() == 0);
    }

    
    public void tryBombConfig() {
    	if (!inBitesTheDustMode()) {
    		ClientUtil.openBombConfigScreen();
    	}
    }

    public void bombConfigPacket() {
        bombConfig = ConfigManager.getClientConfig().dynamicSettings.killerQueenCurrentBombConfig;
        bombSize = ConfigManager.getClientConfig().dynamicSettings.killerQueenCurrentBombSize;
        tryIntPowerPacket(PowersKillerQueen.BOMB_CONFIG, bombConfig);
        tryIntPowerPacket(PowersKillerQueen.BOMB_SIZE, bombSize);
    }
    
    public void defuseClient() {
    	((StandUser) this.getSelf()).roundabout$tryPower(PowersKillerQueen.DEFUSE, true);
        tryPowerPacket(PowersKillerQueen.DEFUSE);
    	
        this.currentBombStatus = BOMB_NONE;
    }

    public void btdDefuseClient() {
    	((StandUser) this.getSelf()).roundabout$tryPower(BITES_THE_DUST_DEFUSE, true);
        tryPowerPacket(BITES_THE_DUST_DEFUSE);

        //this.currentBombStatus = BOMB_NONE;
    }

    public void detonateClient() {
        if (this.currentBombStatus != BOMB_NONE) {
            ((StandUser) this.getSelf()).roundabout$tryPower(PowersKillerQueen.DETONATE, true);
            tryPowerPacket(PowersKillerQueen.DETONATE);
        }
    }

    public void tryImpale() {
        if (!canImpale() || getActivePower() == ITEM_HOLDING || getActivePower() == ITEM_CHARGE){
            return;
        }


        if (!this.onCooldown(PowerIndex.SKILL_1_SNEAK) && !hasHandsOut()) {
            if (canExecuteMoveWithLevel(getImpaleLevel())) {
                if (this.activePower == PowerIndex.POWER_1_SNEAK) {
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    tryPowerPacket(PowerIndex.NONE);
                } else {
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1_SNEAK, true);
                    tryPowerPacket(PowerIndex.POWER_1_SNEAK);
                }
            }
        }
    }

    public void tryBubbleSend() {
        if (!this.onCooldown(BUBBLE_SEND_COOLDOWN) && (this.getActivePower() == PowerIndex.NONE || this.getActivePower() == PowerIndex.GUARD)
            && this.canUseStrayCat() && !hasHandsOut()) {
            bombConfigPacket();
            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2_BLOCK, true);
            tryPowerPacket(PowerIndex.POWER_2_BLOCK);
        }
    }

    public void addStrayCattoClient() {
        if (!canUseStrayCat()) {
            ((StandUser) this.getSelf()).roundabout$tryPower(STRAY_CAT_ADD, true);
            tryPowerPacket(STRAY_CAT_ADD);
        }
    }

    public void tryBlockPlantBomb() {
    	if (!this.onCooldown(PowerIndex.SKILL_1) && this.activePower == NONE && currentBombStatus == BOMB_NONE) {
            bombConfigPacket();

    		((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1, true);
        	tryPowerPacket(PowerIndex.POWER_1);
    	}
    }

    public void bitesTheDustClient() {
        if (!this.onCooldown(PowerIndex.SKILL_4) && this.activePower == NONE) {
            ((StandUser) this.getSelf()).roundabout$tryPower(BITES_THE_DUST_CHASE, true);
            tryPowerPacket(BITES_THE_DUST_CHASE);
        }
    }

    public void tryItemPlantBomb() {
        if ((!this.onCooldown(PowerIndex.SKILL_2_SNEAK)) && this.currentBombStatus == BOMB_NONE) {
            ItemStack stack = this.getSelf().getMainHandItem();
            if (!stack.isEmpty()) {
                bombConfigPacket();
                ((StandUser) this.getSelf()).roundabout$tryIntPower(ITEM_PLANT, true,
                        ((Player) this.getSelf()).getInventory().selected);

                tryIntPowerPacket(ITEM_PLANT,
                        ((Player) this.getSelf()).getInventory().selected);
            }
        }
    }

    public void airBubbleRedirectClient(){
        Entity ent = MainUtil.getTargetEntity(this.getSelf(), 40);
        if (ent != null) {
            int id = ent.getId();

            this.tryIntPower(PowerIndex.POWER_2_EXTRA, false, id);
            tryIntPowerPacket(PowerIndex.POWER_2_EXTRA, id);

            this.entityTargetBuffer = ent;
        }
    }

    public void tryMobPlantBomb() {
        if (!this.onCooldown(PowerIndex.SKILL_2) && currentBombStatus == BOMB_NONE) {
            bombConfigPacket();

            if (this.activePower == PowerIndex.POWER_2) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                tryPowerPacket(PowerIndex.NONE);
            } else {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2, true);
                tryPowerPacket(PowerIndex.POWER_2);
            }
        }
    }

    // server side methods

    public boolean addStrayCatto() {
        if (!this.isClient()) {
            Player PL = (Player) this.getSelf();

            Entity maybeStraycat = getTargetEntity(this.self, 3.5f);

            boolean dontOwn = false;

            if (maybeStraycat instanceof StrayCatEntity StrayCatForSure) {
                dontOwn = !StrayCatForSure.isOwnedBy(this.getSelf());
                if (StrayCatForSure.isTame() && !dontOwn && !this.hasStrayCat) {
                    this.hasStrayCat = true;
                    CompoundTag data = new CompoundTag();

                    StrayCatItem.getCompoundTagSave(data, StrayCatForSure);

                    strayCatData = data;
                    syncCanStrayCatStatus(true);
                    this.saveDiscAndSync();

                    StrayCatForSure.discard();
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.ADD_STRAY_CAT_EVENT, SoundSource.PLAYERS, 0.9F, 1.0f);
                    return true;
                }
            }

            ItemStack item = this.getSelf().getMainHandItem();


            if (item.getItem() instanceof StrayCatItem) {
                dontOwn = !(item.hasTag() && StrayCatItem.validateStrayCatOwner(item, self));
                if (!dontOwn) {
                    CompoundTag data = new CompoundTag();
                    StrayCatItem.getCompoundTagSave(data, item);
                    /*
                    CompoundTag itemTag = item.getTag();
                    if (itemTag.contains(StrayCatItem.SKIN_TAG)) {
                        data.putByte(strayCatBreed, itemTag.getByte(StrayCatItem.SKIN_TAG));
                    }

                    if (item.hasCustomHoverName()) {
                        data.putString(strayCatCustomName, item.getHoverName().getString());
                    }
                    */

                    strayCatData = data;
                    hasStrayCat = true;

                    if (!PL.getAbilities().instabuild) {
                        item.shrink(1);
                    }
                    syncCanStrayCatStatus(true);
                    this.saveDiscAndSync();

                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.ADD_STRAY_CAT_EVENT, SoundSource.PLAYERS, 1.0F, 1.0f);
                    return true;
                }
            }
            if (dontOwn) {
                PL.displayClientMessage(Component.translatable("item.roundabout.stray_cat_item.addStrayCatFail", getBitesTheDustLevel()).withStyle(ChatFormatting.RED), true);
                return false;
            }
        }


        return this.canAddStrayCatto();
    }

    public void removeStrayCat() {
        if (strayCatData != null) {
            StrayCatEntity stray = ModEntities.STRAY_CAT.create(self.level());
            if (stray != null) {

                /*if (tag.contains(NEW_DATA_SAVE)) {
                    stray.readAdditionalSaveData(tag.getCompound(NEW_DATA_SAVE));
                }*/

                if (strayCatData.contains(StrayCatItem.OWNER_UUID_TAG)) {
                    stray.setOwnerUUID(strayCatData.getUUID(StrayCatItem.OWNER_UUID_TAG));
                    stray.setTame(true);
                }
                if (strayCatData.contains(StrayCatItem.HEALTH_TAG)) {
                    stray.setHealth(strayCatData.getFloat(StrayCatItem.HEALTH_TAG));
                }
                if (strayCatData.contains(StrayCatItem.SKIN_TAG)) {
                    stray.setBreed(strayCatData.getByte(StrayCatItem.SKIN_TAG));
                }
                //stray.setBreed(breed);

                if (strayCatData.contains(StrayCatItem.CUSTOM_NAME, 8)) {
                    String string = strayCatData.getString(StrayCatItem.CUSTOM_NAME);
                    try {
                        stray.setCustomName(Component.Serializer.fromJson(string));
                    } catch (Exception exception) {
                    }
                }
                stray.setPotted(true);

                hasStrayCat = false;
                strayCatData = null;


                stray.moveTo(self.getPosition(1).x, self.getPosition(1).y, self.getPosition(1).z, self.getYRot(), 0.0F);
                self.level().addFreshEntity(stray);

            }
        }
        syncCanStrayCatStatus(false);

        this.saveDiscAndSync();
    }

    @Override
    public int getExpForLevelUp(int currentLevel){
        int amt;
        if (currentLevel == 1){
            amt = 50;
        } else {
            amt = (100+((currentLevel-1)*70));
        }
        amt= (int) (amt*(getLevelMultiplier()));
        return amt;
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
            } else {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.both").
                        withStyle(ChatFormatting.AQUA), true);
            }
        }
        super.levelUp();
    }

    public boolean btdDefuseServer() {
        return btdDefuseServer(false);
    }

    public boolean btdDefuseServer(boolean standSwitch) {
        if (!this.isClient()) {

            clearEntitiesSeconds();
            clearBitedTheDust();
            clearDayBitedTheDust();
            btdTicks = -1;
            btdTicksMax = 0;
            btdShieldPoints = maximunBtdShieldPoints;
            btdShieldBroken = false;

            if (bitesTheDustPlantedEntity != null) {
                ((StandUser)bitesTheDustPlantedEntity).rdbt$SetBtdPlantedUser(null);
                bitesTheDustPlantedEntity = null;
            }

            if (self instanceof ServerPlayer PL) {
                S2CPacketUtil.sendIntPowerDataPacket(PL, BTD_ACTIVATIONS, 0);
            }

            if (inBitesTheDustMode()) {
                int cooldownBase = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustPlantCooldown;

                if (!onCooldown(PowerIndex.SKILL_4) && !isClient() && !standSwitch) {
                    this.setCooldown(PowerIndex.SKILL_4, (int) ((cooldownBase / 4.0f) * (combatActivations + 1)));
                }

                StandEntity stand = getStandEntity(this.self);
                if (Objects.nonNull(stand) && stand instanceof KillerQueenEntity KQE ){
                    KQE.setPlantedBitesTheDust(false);
                    stand.setFadePercent(100);
                }

                if (self instanceof ServerPlayer pl) {
                    S2CPacketUtil.sendIntPowerDataPacket(pl, PowersKillerQueen.BTD_ENTITY, -1);
                }

                syncBombStatus(BOMB_NONE);
                this.setPowerNone();
                syncActivePower();
            }

            combatActivations = 0;
        }

        return true;
    }

    public boolean defuseServer() {
        if (this.isClient()) { return true; }

        if (isEntityBomb(currentBombStatus) && bombEntity instanceof LivingEntity) {
            //((StandUser)bombEntity).roundabout$setExplosionInflation(-1);
            sendDetonationInflation(bombEntity, -1);
        }
        if (getStandEntity(getSelf()) instanceof FollowingStandEntity standEntity && standEntity.isAlive() && !standEntity.isRemoved() &&
                !standEntity.getHeldItem().isEmpty()) {
            if (standEntity.canAcquireHeldItem) {
                this.addItem(standEntity);
            }
            standEntity.setHeldItem(ItemStack.EMPTY);
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendGenericIntToClientPacket(((ServerPlayer) this.getSelf()),
                        PacketDataIndex.S2C_INT_ATD, -10);
            }
            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
            animateStand(StandEntity.IDLE);
            this.setAttackTimeDuring(-10);
        }

        if (currentBombStatus == BOMB_BLOCK) {
            if (this.bombBlock != null) {
                this.bombBlock.discard();
                this.bombBlock = null;
            }
            int cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.blockPlantCooldown/2 + 20;
            //int cooldownAmount = 20;
            this.setCooldown(PowerIndex.SKILL_1, cooldownAmount);
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_1, cooldownAmount);
            }
        }else if (currentBombStatus == ENTITY_CONTACT || currentBombStatus == BOMB_ENTITY || isItemSpecialBombOnly(currentBombStatus)) {
            if (bombEntity instanceof BombPlantedArrow AR) { AR.defuse(); }
            if (bombEntity instanceof BombPlantedSpectralArrow AR) { AR.defuse(); }
            if (bombEntity instanceof KnifeEntity KN) {
                if (self instanceof Player PL && PL.getAbilities().instabuild) {
                    KN.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                }else {
                    KN.pickup = AbstractArrow.Pickup.ALLOWED;
                }
            }
            this.bombEntity = null;
            this.bombEntityID = -1;

            if (this.self instanceof Player) {
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), ENTITY_BOMB, -1);
            }

            if (currentBombStatus == BOMB_ENTITY || currentBombStatus == ENTITY_CONTACT) {
                //int cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantCooldown;
                int cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantCooldown/2;
                this.setCooldown(PowerIndex.SKILL_2, cooldownAmount);
                if (this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_2, cooldownAmount);
                }
            }else {

                int cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.itemPlantCooldown;
                this.setCooldown(PowerIndex.SKILL_2_SNEAK, cooldownAmount);
                if (this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_2_SNEAK, cooldownAmount);
                }
            }

        }else if (currentBombStatus == BOMB_BUBBLE) {
            if (this.bombBubble != null) {
                this.bombBubble.setHasTimeLimit(true);
                this.bombBubble.setIsPlanted(false);
            }
            this.bombBubble = null;
            int cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.bubbleShootCooldown/2;
            this.setCooldown(BUBBLE_SEND_COOLDOWN, cooldownAmount);
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendCooldownSyncPacket(P, BUBBLE_SEND_COOLDOWN, cooldownAmount);
            }
        }else if (currentBombStatus == BOMB_ITEM) {
            if (bombPlantedItem != null) {
                bombPlantedItem.defuse();
                bombPlantedItem = null;
            }
            int cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.itemPlantCooldown/2;

            this.setCooldown(PowerIndex.SKILL_2_SNEAK, cooldownAmount);
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_2_SNEAK, cooldownAmount);
            }
        }


        this.syncBombStatus(BOMB_NONE);


    	return true;
    }

    public void bubbleFailed() {
        if (currentBombStatus == BUBBLE_BOMB) {
            int cooldownAmount = (int) (ClientNetworking.getAppropriateConfig().killerQueenSettings.bubbleShootCooldown * 0.2);
            this.setCooldown(BUBBLE_SEND_COOLDOWN, cooldownAmount);
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendCooldownSyncPacket(P, BUBBLE_SEND_COOLDOWN, cooldownAmount);
            }
        }
    }

    public void blockContacted(Entity ent) {
        if ((this.isContactModeEnabled() || this.detonateTimer > -1) && currentBombStatus == BOMB_BLOCK) {
            setBombEntityAndSync(ent);
            syncBombStatus(BLOCK_CONTACT);
            this.bombBlock.discard();
            if (this.detonateTimer == -1) {
                this.detonate();
            }
        }
    }

    public void contactExplode(Entity ent) {
        if (this.isContactModeEnabled() || this.detonateTimer > -1) {
            setBombEntityAndSync(ent);
            syncBombStatus(BUBBLE_CONTACT);
            if (this.detonateTimer == -1) {
                this.explode();
            }
        }else {
            //defuseServer();
            syncBombStatus(NONE);
        }
    }
    public void contactDetonate(Entity ent) {
        setBombEntityAndSync(ent);
        syncBombStatus(ARROW_CONTACT);

        if (this.isContactModeEnabled()) {
            if (this.detonateTimer == -1) {
                detonate();
            }
        }
    }

    public void blockContact(Entity ent) {

        if (this.isContactModeEnabled() || this.detonateTimer > -1) {
            setBombEntityAndSync(ent);
            bombBlock.discard();
            syncBombStatus(BLOCK_CONTACT);
            if (this.detonateTimer == -1) {
                this.explode();
            }
        }
    }

    public void bulletContacted(Entity ent) {
        setBombEntityAndSync(ent);
        syncBombStatus(BULLET_CONTACT);

        if (this.isContactModeEnabled() || this.detonateTimer > -1) {
            if (this.detonateTimer == -1) {
                detonate();
                //this.explode();
            }
        }
    }

    public boolean startBubbleSend() {
        if (!canUseStrayCat()) {
            return false;
        }
        if (!this.isClient()) {
            this.setAttackTimeDuring(0);
            bubbleSendedSuccesfully = false;
            this.poseStand(OffsetIndex.GUARD_FURTHER_RIGHT);
            playSoundsIfNearby(AIRBUBBLE, 27, false);
            this.animateStand(KillerQueenEntity.BUBBLE_SEND);
            this.setActivePower(PowerIndex.POWER_2_BLOCK);
        }
        return true;
    }

    public void bubbleLaunchUpdate() {
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring == 33) {
                bubbleSend();
                setAttackTimeDuring(-15);
            }
        }
    }

    public void bubbleSend() {
        if (!canUseStrayCat() || (this.currentBombStatus != BOMB_NONE && isBubbleAutoPlantingEnabled())) {
            return;
        }
        if (!this.isClient()) {

            LivingEntity user = this.getSelf();
            StrayCatAirBubble bubble = ModEntities.STRAY_CAT_AIRBUBBLE.create(user.level());
            if (bubble != null) {
                bubbleSendedSuccesfully = true;
                bubble.setSped(getStrayCatAirBubbleSpeed());

                bubble.setOwner(user);
                bubble.setSkin(this.getBubbleSkin());
                bubble.setIsKQAirBubble(true);
                bubble.setIsPlanted(isBubbleAutoPlantingEnabled());
                bubble.setHasTimeLimit(true);
                bubble.setFollowOwnerView(true);

                Vec3 addToPosition = new Vec3(0, user.getEyeHeight() * 0.85f, 0);
                Direction direction = ((IGravityEntity) user).roundabout$getGravityDirection();
                if (direction != Direction.DOWN) {
                    addToPosition = RotationUtil.vecPlayerToWorld(addToPosition, direction);
                }
                Vec3 pos = user.getPosition(1).add(addToPosition.x, addToPosition.y, addToPosition.z)/*.add(user.getForward().scale(user.getBbWidth() * 0.5f))*/;
                bubble.setPos(pos.x(), pos.y(), pos.z());
                bubble.shootFromRotationDeltaAgnostic(user, user.getXRot(), user.getYRot(), 1.0F, getStrayCatAirBubbleSpeed(), 0);
                bubble.setTarget(this.entityTargetBuffer);

                user.level().addFreshEntity(bubble);

                this.entityTargetBuffer = null;

                if (isBubbleAutoPlantingEnabled() || !(self instanceof Player)) {
                    this.bombBubble = bubble;
                    int entID = this.bombBubble.getId();
                    this.bombBubbleID = entID;
                    if (this.self instanceof ServerPlayer) {
                        S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersKillerQueen.BUBBLE_BOMB, entID);
                    }

                    syncBombStatus(BOMB_BUBBLE);
                }else {
                    int cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.bubbleShootCooldown/2;
                    this.setCooldown(BUBBLE_SEND_COOLDOWN, cooldownAmount);
                    if (this.getSelf() instanceof Player P) {
                        S2CPacketUtil.sendCooldownSyncPacket(P, BUBBLE_SEND_COOLDOWN, cooldownAmount);
                    }
                }
            }
        }
    }

    boolean hasArmsOut = false;
    boolean isRenderingArms = false;

    public void switchHands(){
        if (!self.level().isClientSide()){
            this.poseStand(OffsetIndex.FOLLOW);
            animateStand(StandEntity.IDLE);
            xTryPower(PowerIndex.NONE,true);
            if (!hasArmsOut){
                StandEntity stand = getStandUserSelf().roundabout$getStand();
                if (stand != null){
                    stand.forceDespawn(true);
                }
                isRenderingArms = true;
                handTicks = getMaxHandTicks();

                if (!self.isCrouching()) {
                    playStandUserOnlySoundsIfNearby(SUMMON_ARMS, 10, true, false);
                }
            }
            hasArmsOut = !hasArmsOut;
            saveDiscAndSync();
        }
    }

    public boolean blockPlantBomb() {
    	if (!this.isClient() && currentBombStatus == BOMB_NONE) {

            float range = getRange(blockPlantRange);

            Vec3 vec3d = this.getSelf().getEyePosition(0);
            Vec3 vec3d2 = this.getSelf().getViewVector(0);
            Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);

            BlockHitResult blockHit = this.getSelf().level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, this.getSelf()));
            if (blockHit.getType() != HitResult.Type.BLOCK) { return true; }

            if ( self instanceof Player player
                    && ((IPlayerEntity) player).roundabout$getVoiceData() instanceof KiraPartFourVoice voice && !hasHandsOut()) {
                voice.playPrimaryBomb();
            }

            BlockPos pos = blockHit.getBlockPos();

            this.bombBlock = ModEntities.BLOCK_BOMB.create(this.getSelf().level());
            this.bombBlock.setUser(this.self);
            this.bombBlock.setOnContact(isContactModeEnabled());
            PowerTypes.copyPlaneOfExisting(self, bombBlock);

            this.bombBlock.setBlockPos(pos);
            this.self.level().addFreshEntity(this.bombBlock);
            this.currentBombStatus = BOMB_BLOCK;

            this.syncBombStatus(BOMB_BLOCK);

            if (hasHandsOut()) {
                refreshArms();
                getStandUserSelf().roundabout$setStandAnimation(KillerQueenEntity.BLOCK_PLANT);
            }else {
                this.animateStand(KillerQueenEntity.BLOCK_PLANT);
            }
            this.poseStand(OffsetIndex.ATTACK);
            this.setAttackTimeDuring(-blockPlantMaxTicks);
            this.setActivePower(PowerIndex.POWER_1);

            if (this.self instanceof ServerPlayer pl) {
                S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), BLOCK_PLANT);
            }

            return true;
    	}
    	return true;
    }

    public void transferItem2BlockBom(BlockPos pos) {
        this.currentBombStatus = BOMB_BLOCK;

        this.syncBombStatus(BOMB_BLOCK);
        this.bombBlock = ModEntities.BLOCK_BOMB.create(this.getSelf().level());
        this.bombBlock.setUser(this.self);
        this.bombBlock.setOnContact(isContactModeEnabled());
        PowerTypes.copyPlaneOfExisting(self, bombBlock);

        this.bombBlock.setBlockPos(pos);
        this.self.level().addFreshEntity(this.bombBlock);


        this.bombPlantedItem = null;
    }

    public boolean mobPlantBomb() {
        if (currentBombStatus != BOMB_NONE) { return false; }

        StandEntity stand = getStandEntity(this.self);
        if (Objects.nonNull(stand) || hasHandsOut()){
            this.setAttackTimeDuring(0);
            this.setActivePower(PowerIndex.POWER_2);

            if (hasHandsOut()) {
                if (ClientNetworking.getAppropriateConfig().killerQueenSettings.sneakyKilling) {
                    if (self instanceof Player PL) {
                        S2CPacketUtil.sendPlaySoundPacket(PL, self.getId(), MOB_PLANT_WINDUP_QUIETER);
                    }
                }else {
                    playSoundsIfNearby(MOB_PLANT_WINDUP_QUIETER, 27, false);
                }
            }else {
                playSoundsIfNearby(MOB_PLANT_WINDUP, 32, false);
            }

            if (hasHandsOut()) {
                getStandUserSelf().roundabout$setStandAnimation(KillerQueenEntity.MOB_PLANT);
            }else {
                this.animateStand(KillerQueenEntity.MOB_PLANT);
            }
            this.poseStand(OffsetIndex.GUARD);

            return true;
        }
        return false;
    }

    public boolean startBiteTheDustPlant(){
        if (this.canBitesTheDust() && !this.onCooldown(PowerIndex.SKILL_4)) {
            StandEntity stand = getStandEntity(this.self);
            if (Objects.nonNull(stand)) {
                defuseServer();
                animateStand(KillerQueenEntity.BITES_THE_DUST_FOLLOW);
                this.attackTimeDuring = 0;
                playSoundsIfNearby(BTD_NOISE, 27, false);
                this.setActivePower(BITES_THE_DUST_CHASE);
                this.poseStand(OffsetIndex.LOOSE);
                stand.setFadePercent(50);

                Vec2 twoVec = new Vec2((this.getSelf().getYHeadRot() % 360), (this.getSelf().getXRot()));
                Direction gdir = ((IGravityEntity) this.self).roundabout$getGravityDirection();
                Vec2 twoVecGrav = RotationUtil.rotPlayerToWorld(twoVec, gdir);
                Vec3 threeVec = new Vec3(0, 0.25, 0);
                threeVec = RotationUtil.vecPlayerToWorld(threeVec, gdir);

                stand.setYRot(twoVec.x);
                stand.setXRot(twoVec.y);
                moveVec = DamageHandler.getRotationVector(
                        twoVecGrav.y, (float) (twoVecGrav.x)).scale(1.8).add(threeVec.x, threeVec.y, threeVec.z);
                stand.setPos(this.getSelf().getPosition(1).add(moveVec));
                return true;
            }
        }
        return false;
    }

    public boolean itemPlantBomb() {
        if (!this.getSelf().level().isClientSide()) {
            ItemStack stack = ((Player)this.getSelf()).getInventory().getItem(plantInventorySlot);

            if (canItemPlantBomb(stack)) {

                if (!hasHandsOut() && !(stack.getItem() instanceof WorthyArrowItem) && !(stack.getItem() instanceof StandArrowItem) && (
                        stack.getItem() instanceof ArrowItem
                                || stack.getItem() instanceof SpectralArrowItem
                                || stack.getItem() instanceof SniperAmmoItem
                                || stack.getItem() instanceof EnderpearlItem
                                || stack.is(ModItems.KNIFE)
                    )) {

                    StandEntity standEntity = this.getStandEntity(getSelf());
                    if (standEntity != null && standEntity.isAlive() && !standEntity.isRemoved() &&
                            this.getSelf() instanceof Player) {
                        /**Item throw*/
                        standEntity.canAcquireHeldItem = true;
                        standEntity.setHeldItem(stack.copyWithCount(1));
                        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BLOCK_GRAB_EVENT, SoundSource.PLAYERS, 1.7F, 1.3F);
                        setActivePower(ITEM_HOLDING);
                        this.setAttackTimeDuring(0);
                        poseStand(OffsetIndex.FOLLOW_NOLEAN);
                    }else {
                        return false;
                    }

                    animateStand(StandEntity.ITEM_GRAB);
                }else {

                    //checkForSkinUnlock(stack);

                    bombPlantedItem = new BombPlantedItemEntity(
                            ModEntities.BOMB_PLANTED_ITEM,
                            self.level()
                    );

                    bombPlantedItem.setItem(stack.copyWithCount(1));

                    bombPlantedItem.setPos(self.getEyePosition());
                    bombPlantedItem.setDeltaMovement(self.getViewVector(1).scale(0.35f).add(0, 0.1, 0));

                    bombPlantedItem.host = (Player) self;

                    self.level().addFreshEntity(bombPlantedItem);

                    syncBombStatus(BOMB_ITEM);
                    this.setAttackTimeDuring(-15);

                    if (hasHandsOut()) {
                        refreshArms();
                        getStandUserSelf().roundabout$setStandAnimation(StandEntity.ITEM_THROW);
                    }else {
                        animateStand(StandEntity.ITEM_THROW);
                    }
                }

                stack.shrink(1);
            }
        }
        return true;
    }

    public boolean sendOrReturnSHA(boolean shaThrow) {
        if (canExecuteMoveWithLevel(getSheerHeartAttackLevel())) {
            if (this.currentShaStatus == SHA_NONE) {

                if (shaThrow) {
                    this.animateStand(KillerQueenEntity.SHA_SHOOT);
                    if (hasHandsOut()) {
                        refreshArms();
                        getStandUserSelf().roundabout$setStandAnimation(KillerQueenEntity.SHA_SHOOT);
                    }

                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), getPunchLandSound(), SoundSource.PLAYERS, 0.9F, 1.0f);
                    this.poseStand(OffsetIndex.ATTACK);
                } else {
                    this.animateStand(KillerQueenEntity.SHA_SEND);
                    if (hasHandsOut()) {
                        refreshArms();
                        getStandUserSelf().roundabout$setStandAnimation(KillerQueenEntity.SHA_SEND);
                    }

                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), getKocchiWoMiro(), SoundSource.PLAYERS, 0.9F, 1.0f);
                    poseStand(OffsetIndex.GUARD_FURTHER_RIGHT);
                }

                this.setActivePower(PowerIndex.POWER_3);
                this.setAttackTimeDuring(-15);
            }

            if (!this.getSelf().level().isClientSide()) {
                if (SHA == null || SHA.isRemoved()) {
                    SheerHeartAttackEntity sha = ModEntities.SHEER_HEART_ATTACK.create(this.getSelf().level());
                    if (sha != null) {
                        if ( self instanceof Player player
                                && ((IPlayerEntity) player).roundabout$getVoiceData() instanceof KiraPartFourVoice voice) {
                            voice.playSecondaryBomb();
                        }

                        sha.setUser(this.self);
                        sha.setXRot(this.self.getXRot());
                        sha.setYRot(this.self.getYRot());
                        if (shaThrow) {
                            sha.setPos(this.self.getEyePosition());
                        } else {
                            sha.setPos(getRayBlock(this.self, 0.3f).add(0, 0.2, 0));
                        }
                        this.self.level().addFreshEntity(sha);

                        SHA = sha;

                        if (shaThrow) {
                            SHA.shoot(getRayBlock(this.self, 6.5f));
                        }
                        this.syncShaStatus(SHA_SEND);
                        if (this.self instanceof ServerPlayer) {
                            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersKillerQueen.ENTITY_SHA, this.SHA.getId());
                        }
                    }

                } else {
                    SHA.setHaveToReturn(!SHA.getHaveToReturn());
                    if (SHA.getHaveToReturn()) {
                        this.syncShaStatus(SHA_RETREAT);
                    } else {
                        this.syncShaStatus(SHA_SEND);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void detectIfShouldDefuse() {
        if (this.currentBombStatus == BOMB_BLOCK) {
            if (this.bombBlock == null) { this.defuseServer(); }
            else if (this.bombBlock.blockGotDestroyed()) { this.defuseServer(); }
            else if (this.bombBlock.level() != this.getSelf().level()) { this.defuseServer(); }
            else if (this.bombBlock.isRemoved()) {this.defuseServer();}
        }
        else if (isEntityBomb(currentBombStatus)) {
            if (this.bombEntity == null) {
                if (currentBombStatus == ARROW_BOMB || currentBombStatus == ARROW_CONTACT) {
                    Roundabout.LOGGER.info("Bomb got defused NULL status: " + currentBombStatus);
                }
                this.defuseServer();
            }
            else if (!this.bombEntity.isAlive()) {
                if (currentBombStatus == ARROW_BOMB || currentBombStatus == ARROW_CONTACT) {
                    Roundabout.LOGGER.info("Bomb got defused isAlive status: " + currentBombStatus);
                }
                this.defuseServer();
            }
            else if (this.bombEntity instanceof LivingEntity LE && LE.isDeadOrDying()) {
                if (currentBombStatus == ARROW_BOMB || currentBombStatus == ARROW_CONTACT) {
                    Roundabout.LOGGER.info("Bomb got defused DeadOrDying status: " + currentBombStatus);
                }
                this.defuseServer();
            }
            else if (this.bombEntity.level() != this.getSelf().level()) {
                this.defuseServer();
            }
        }
        else if (this.currentBombStatus == BOMB_BUBBLE) {
            if (this.bombBubble == null) { this.defuseServer(); }
            else if (this.bombBubble.isRemoved()) { this.defuseServer(); }
        }
        else if (this.currentBombStatus == BOMB_ITEM) {
            if (bombPlantedItem == null) { this.defuseServer(); }
            else if (bombPlantedItem.isRemoved()) { this.defuseServer(); }
            else if (bombPlantedItem.level() != getSelf().level()) { this.defuseServer(); }
        }

    }

    // Ticks things
    
    /**Punching stands only go for barrages when facing players, because barrages will be interrupted 100% of the time
     * otherwise.*/
    @Override
    public void tickMobAI(LivingEntity attackTarget){

        if (attackTarget != null && attackTarget.isAlive() && !this.isDazed(this.getSelf())) {
            boolean upAiNow = upAi(attackTarget);
            double dist = attackTarget.distanceTo(this.getSelf());
            boolean isCreeper = this.getSelf() instanceof Creeper;
            if (isCreeper) {
                if (this.currentShaStatus == SHA_NONE) {
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3, true);
                }
            } else {
                if ((this.getActivePower() != PowerIndex.NONE)
                        || dist <= 5){
                    rotateMobHead(attackTarget);
                }

                if (this.attackTimeDuring == -1 || (this.attackTimeDuring < -1 && this.activePower == PowerIndex.ATTACK)) {
                    Entity targetEntity = getTargetEntity(this.self, -1);
                    if (targetEntity != null && targetEntity.is(attackTarget)) {
                        double RNG = Math.random();

                        if (RNG < 0.4 && dist > 5 && !onCooldown(BUBBLE_SEND_COOLDOWN) && currentBombStatus == BOMB_NONE && !wentForCharge) {
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2_BLOCK, true);
                            wentForCharge = true;
                        }

                        if (RNG < 0.3 && targetEntity instanceof Player && this.activePowerPhase <= 0 && !wentForCharge) {
                            wentForCharge = true;
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.BARRAGE_CHARGE, true);

                        } else if (!onCooldown(PowerIndex.SKILL_2) && dist <= (getRange(mobPlantRange) + 2.5)
                                && RNG < 0.45 && !wentForCharge) {
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2, true);
                            wentForCharge = true;

                        } else if (this.activePowerPhase < this.activePowerPhaseMax || this.attackTime >= this.attackTimeMax) {
                            if ((RNG < 0.65 && (this.getSelf() instanceof Hoglin || this.getSelf() instanceof Ravager))) {
                                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.SNEAK_ATTACK_CHARGE, true);
                                wentForCharge = false;
                            } else {
                                if (!onCooldown(PowerIndex.SKILL_2_SNEAK) && RNG >= 0.85 && dist <= 3 && !wentForCharge) {
                                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1_SNEAK, true);
                                    wentForCharge = false;
                                } else {
                                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.ATTACK, true);
                                    wentForCharge = false;
                                }
                            }
                        }
                    }
                    else if (upAiNow && (this.getSelf() instanceof Piglin || this.getSelf() instanceof Spider
                            || this.getSelf() instanceof AbstractIllager || this.getSelf() instanceof Raider) && dist <= 12 && dist >= 6) {
                        if (!onCooldown(PowerIndex.SKILL_3) && this.currentShaStatus == SHA_NONE) {
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3_BLOCK, true);
                        }
                    } else if ((this.getSelf() instanceof JojoNPC
                             || this.getSelf() instanceof AbstractVillager
                            || this.getSelf() instanceof Piglin || this.getSelf() instanceof Vindicator) &&
                            dist <= 16 && dist >= 12 && this.currentBombStatus == BOMB_NONE && !wentForCharge
                            && this.bombBubble == null && upAiNow) {
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2_BLOCK, true);
                        entityTargetBuffer = attackTarget;

                    } else if (this.currentBombStatus == BOMB_NONE && !wentForCharge) {
                        double RNG = Math.random();
                        if (!onCooldown(PowerIndex.SKILL_2) && dist <= (mobPlantRange + 6.5)
                                && RNG >= 0.70) {
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2, true);
                        }

                    } else if (dist > 1.4 && !wentForCharge && currentBombStatus != BOMB_NONE) {

                        if (this.currentBombStatus != BOMB_BUBBLE ) {
                            ((StandUser) this.getSelf()).roundabout$tryPower(DETONATE, true);
                        }else  {
                            if (bombBubble == null) {
                                defuseServer();
                            }else if (targetEntity != null && bombBubble.distanceTo(targetEntity) < 1.3f) {
                                ((StandUser) this.getSelf()).roundabout$tryPower(DETONATE, true);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void tickStandRejection(MobEffectInstance effect){
        if (!this.isClient()) {
            if (effect.getDuration() == 10) {
                this.playStandUserOnlySoundsIfNearby(SHIBABA, 15, false,
                        true);
            }

            if (effect.getDuration() % 40 == 0) {
                float pow = 2.5f;
                float kbs = 0.3f;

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


                float radius = this.self.getBbWidth() * 0.5f + 0.05f;
                ExplosionUtil.explodeEffects(this.self.getPosition(0), this.self, ModParticles.KILLER_QUEEN_EXPLOSION, radius, 12);
                playSoundIfPossible(self.level(),null, this.self.getOnPos(), ModSounds.KILLER_QUEEN_EXPLOSION_EVENT, SoundSource.PLAYERS, 0.3F, 1.0f);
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

    public final void packetNearby2() {
        if (!this.self.level().isClientSide) {
            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) {
                    continue;
                }

                int id = serverPlayerEntity.getId();
                this.combatSavedBTDinit();
                if (this.combatSavedBTD.containsKey(id)) {
                    S2CPacketUtil.sendSimpleByteToClientPacket(serverPlayerEntity,PacketDataIndex.BITES_THE_DUST_COMBAT);
                }
            }
        }
    }

    public final void packetDayMode(ServerPlayer serverPlayerEntity) {
        ServerLevel serverWorld = ((ServerLevel) this.self.level());
        if (( serverPlayerEntity.level()) == serverWorld) {
            S2CPacketUtil.sendSimpleByteToClientPacket(serverPlayerEntity,PacketDataIndex.BITES_THE_DUST);
        }
    }

    public void setBombEntityAndSync(Entity target) {
        this.bombEntity = target;

        if (this.self instanceof Player) {
            int id  = -1;
            if (bombEntity != null) {
                id = bombEntity.getId();
            }
            bombEntityID = id;
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),
                    PowersKillerQueen.ENTITY_BOMB, id);
        }
    }

    public void detectContactActiveBomb() {
        if (this.isContactModeEnabled() && activePower != DETONATE) {
            if (this.currentBombStatus == BOMB_BLOCK && getActivePower() != PowerIndex.POWER_1) {
                if(Objects.nonNull(this.bombBlock)) {
                    Entity contact = detectContact(this.bombBlock, 0.2);
                    if (contact != null) {
                        this.syncBombStatus(BLOCK_CONTACT);
                        this.bombBlock.discard();
                        setBombEntityAndSync(contact);
                        this.detonate();
                    }
                }
            }else if (this.currentBombStatus == BOMB_ENTITY || this.currentBombStatus == ARROW_BOMB) {
                if(Objects.nonNull(this.getBombEntity()) && activePower != PowerIndex.POWER_2 && !(bombEntity instanceof BombPlantedEnderpearl)) {
                    if (!(
                            ((getBombEntity() instanceof AbstractArrow KE) && !((IAbstractArrowAccess) KE).roundabout$GetInGround()) || (getBombEntity() instanceof RoundaboutBulletEntity)
                    )) {
                        Entity contact = detectContact(this.bombEntity, 0.1);
                        if (contact != null) {
                            if (this.currentBombStatus == ARROW_BOMB) {

                                this.syncBombStatus(ARROW_CONTACT);

                            }
                            if (this.getBombEntity() instanceof AbstractArrow AR && AR.pickup == AbstractArrow.Pickup.DISALLOWED) {
                                if (self instanceof Player PL && PL.getAbilities().instabuild) {
                                    AR.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                                }else {
                                    AR.pickup = AbstractArrow.Pickup.ALLOWED;
                                }
                            }

                            if (currentBombStatus == BOMB_ENTITY) {
                                syncBombStatus(ENTITY_CONTACT);
                            }

                            setBombEntityAndSync(contact);
                            this.detonate();

                        }
                    }
                }
            }else if (this.currentBombStatus == BOMB_ITEM) {
                if(Objects.nonNull(bombPlantedItem) && bombPlantedItem.safeContactTicks <= 0) {
                    Entity contact = detectContact(bombPlantedItem, 0.2);
                    if (contact != null) {
                        bombPlantedItem.defuse();
                        syncBombStatus(ITEM_CONTACT);
                        setBombEntityAndSync(contact);
                        this.detonate();
                    }
                }
            }
        }
    }

    public static void handleProjectileContact(Projectile proj, LivingEntity target) {
        if (!(proj.getOwner() instanceof LivingEntity LE && ((StandUser)LE).roundabout$getStandPowers() instanceof PowersKillerQueen PKQ && LE != target
            && proj == PKQ.bombEntity && PKQ.getCurrentBombStatus() == ARROW_BOMB)) {
            return;
        }
        Roundabout.LOGGER.info("bomb contact handlering");
        if (PKQ.isContactModeEnabled() || PKQ.detonateTimer != -1) {
            if (proj instanceof RoundaboutBulletEntity) {
                Roundabout.LOGGER.info("bomb contact handlering: Bullet, bomb status:" + PKQ.getCurrentBombStatus());
                PKQ.bulletContacted(target);
            } else if (proj instanceof KnifeEntity) {
                Roundabout.LOGGER.info("bomb contact handlering: Knife, bomb status:" + PKQ.getCurrentBombStatus());
                PKQ.contactDetonate(target);
            }
            Roundabout.LOGGER.info("bomb contact handlering: bomb status after:" + PKQ.getCurrentBombStatus());

        }
    }

    public static void handleProjectileFail(Projectile proj) {
        if (!(proj.getOwner() instanceof LivingEntity LE && ((StandUser)LE).roundabout$getStandPowers() instanceof PowersKillerQueen PKQ
            && proj == PKQ.bombEntity && PKQ.getCurrentBombStatus() == ARROW_BOMB)) {
            return;
        }
        Roundabout.LOGGER.info("bomb defuse handlering");

        PKQ.defuseServer();
    }

    @Override
    public void tickPower(){

        if (mobPlantTicks > 0){ mobPlantTicks--; }
        if (impaleTicks > 0){ impaleTicks--; }

        if(disabledBTDTicks < 0) {disabledBTDTicks++; }
        else if (btdTicks >= 0){ btdTicks++; }

        if (!isClient()) {
            StandEntity SE = this.getStandEntity(this.self);

            if(SE instanceof KillerQueenEntity KQE) {
                float value = (float)getNormalMaxGuardPoints() * (ClientNetworking.getAppropriateConfig().generalStandSettings.standGuardMultiplier*0.01f);

                KQE.setBubbleShieldActive(
                        this.getActivePower() == PowerIndex.GUARD && getStandUserSelf().roundabout$getGuardPoints() > value
                );
            }

            tickBtdGuard();
            if (inBitesTheDustMode() && bitesTheDustPlantedEntity != null) {
                if (bitesTheDustPlantedEntity.getMaxHealth() > getMaxBTDHostHealth()) {
                    btdDefuseServer();
                } else if ( self instanceof Player player
                        && ((IPlayerEntity) player).roundabout$getVoiceData() instanceof KiraPartFourVoice voice && !voice.inTheMiddleOfTalking()) {
                    Vec3 pos = bitesTheDustPlantedEntity.getPosition(1);

                    if (!MainUtil.genHitbox(bitesTheDustPlantedEntity.level(),
                            pos.x(), pos.y(), pos.z(), btdRange, btdRange, btdRange).isEmpty()) {
                        voice.playBtdRange();
                    }
                }
            }

            if (PowerTypes.hasHandsActive(self)) {
                StandUser userSelf = getStandUserSelf();
                byte animationType = userSelf.roundabout$getStandAnimation();
                if (animationType > 0) {
                    if (animationType == KillerQueenEntity.MOB_PLANT && activePower != PowerIndex.POWER_2 && attackTimeDuring >= -1) {
                        userSelf.roundabout$setStandAnimation(NONE);
                    } else if (animationType == StandEntity.ITEM_THROW && attackTimeDuring >= -1) {
                        userSelf.roundabout$setStandAnimation(NONE);
                    } else if (animationType == KillerQueenEntity.BLOCK_PLANT && attackTimeDuring >= -1) {
                        userSelf.roundabout$setStandAnimation(NONE);
                    } else if (animationType == KillerQueenEntity.DETONATE && attackTimeDuring >= -1) {
                        userSelf.roundabout$setStandAnimation(NONE);
                    }
                }
            }

            this.updateDetonate();

            if (this.SHA != null && !this.SHA.isRemoved()) {
                if ((this.SHA.shaIsNear() && this.SHA.getHaveToReturn()) || this.SHA.isRemoved() || this.inBitesTheDustMode()) {
                    int shaCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.sheerHeartAttackCooldown;

                    shaCooldown = (int)Math.max(shaCooldown / Math.max(this.SHA.getMaxExplosions() - this.SHA.explosions + 1, 1), 60);

                    if (this.SHA.throwStatus >= 1) { shaCooldown += ClientNetworking.getAppropriateConfig().killerQueenSettings.sheerHeartAttackThrowExtraCooldown; }

                    this.setCooldown(SHA_COOLDOWN, shaCooldown);
                    if (this.getSelf() instanceof Player P) {
                        S2CPacketUtil.sendCooldownSyncPacket(P, SHA_COOLDOWN, shaCooldown);
                    }

                    this.SHA.unsummon();
                    this.SHA = null;
                    this.syncShaStatus(SHA_NONE);
                }
            }else if (this.currentShaStatus != SHA_NONE){
                int shaCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.sheerHeartAttackCooldown;
                this.setCooldown(SHA_COOLDOWN, shaCooldown);
                if (this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendCooldownSyncPacket(P, SHA_COOLDOWN, shaCooldown);
                }

                this.syncShaStatus(SHA_NONE);
            }

            byte activePower = this.getActivePower();

            this.detectContactActiveBomb();
        }

        super.tickPower();
    }

    @Override
    public void tickPowerEnd() {
        super.tickPowerEnd();
        this.detectIfShouldDefuse();
        if (!isClient() && this.getSelf().isAlive() && !this.getSelf().isRemoved()) {
            if (this.getActivePower() == BITES_THE_DUST_CHASE) {
                if (this.attackTimeDuring >= 70) {
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                    StandEntity stand = getStandEntity(this.self);
                    if (Objects.nonNull(stand)) { stand.setFadePercent(100); }

                } else if (this.attackTimeDuring >= 0) {
                    StandEntity stand = getStandEntity(this.self);
                    if (Objects.nonNull(stand)) {
                        AABB BB1 = stand.getBoundingBox();
                        Vec3 vec3d = this.getSelf().getEyePosition(0);
                        Vec3 vec3d2 = this.getSelf().getViewVector(0);
                        Vec3 vec3d3 = vec3d.add(vec3d2.x * 20, vec3d2.y * 20, vec3d2.z * 20);
                        double mag = 0.06F;

                        moveVec = moveVec.add(
                                vec3d3.subtract(this.getSelf().position().add(moveVec)).normalize().scale(mag)
                        );
                        Vec3 yes = this.getSelf().position().add(moveVec);
                        double post = stand.position().distanceTo(vec3d3);

                        if (post< 1.5){
                            stand.setYRot(this.getSelf().getYHeadRot() % 360);
                            stand.setXRot(this.getSelf().getXRot());
                        } else {
                            Direction gdir = ((IGravityEntity)this.self).roundabout$getGravityDirection();
                            Vec2 grot = new Vec2(getLookAtPlaceYaw(stand,vec3d3),
                                    getLookAtPlacePitch(stand,vec3d3)
                            );
                            grot =  RotationUtil.rotWorldToPlayer(grot,gdir);
                            stand.setYRot(grot.x);
                            stand.setXRot(grot.y);
                        }

                        if (post < 0.4){
                            stand.setPos(vec3d3);
                        } else {
                            stand.setPos(yes);
                        }

                        if ((stand.isTechnicallyInWall()) ||
                                stand.position().distanceTo(this.getSelf().position()) > 4.5){ // Maybe configurable distance?
                            if ( this.attackTimeDuring < 35) {
                                this.stopSoundsIfNearby(BTD_NOISE, 100, true);
                            }
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.NONE, true);
                            stand.setFadePercent(100);
                        }

                        AABB BB2 = stand.getBoundingBox();
                        tryBitesTheDustPlant(stand, BB1, BB2);
                    }
                }
            }
            else if (inBitesTheDustMode()) {
                StandEntity stand = this.getStandEntity(this.getSelf());

                if ((bitesTheDustPlantedEntity != null && !bitesTheDustPlantedEntity.isRemoved() && bitesTheDustPlantedEntity.isAlive()
                        && !((StandUser)bitesTheDustPlantedEntity).roundabout$hasAStand()) && canExecuteMoveWithLevel(getBitesTheDustLevel())
                        && (canExecuteMoveWithLevel(getBitesTheDustDayLevel()) || currentBombStatus != BITES_THE_DUST_BIGGER)
                        && PowerTypes.hasStandActivelyEquipped(self)
                ) {
                    if (Objects.nonNull(stand) && stand instanceof KillerQueenEntity KQE) {
                        stand.setFadePercent(30);

                        Vec3 pos = KQE.getBitesTheDustOffset(bitesTheDustPlantedEntity);

                        stand.setPosRaw(pos.x, pos.y, pos.z);

                        stand.setYRot(bitesTheDustPlantedEntity.getYHeadRot() % 360);
                        stand.setXRot(bitesTheDustPlantedEntity.getXRot());
                        stand.setYBodyRot(bitesTheDustPlantedEntity.getYHeadRot() % 360);
                        stand.setYHeadRot(bitesTheDustPlantedEntity.getYHeadRot() % 360);
                    }

                }else {
                    this.setPowerNone();
                    this.btdDefuseServer();
                }

                if (this.currentBombStatus == BITES_THE_DUST) {
                    detectBitedTheDustCombat();
                } else if (this.currentBombStatus == BITES_THE_DUST_BIGGER) {
                    detectBitedTheDustDay();
                }
            }
        }
    }

    public void detectBitedTheDustCombat() {
        bitedTheDustInit();
        int minSecs = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatMinimunForFullBlow * 20;
        float multiplier = 1.0f;
        if (minSecs > 0) {
            multiplier = 0.2f + 0.8f * (Math.min((float)this.btdTicks / (float)minSecs, 1.0f));
        }

        if (!bitedTheDust.isEmpty()) {
            HashSet<Integer> toRemoveFromList = new HashSet<>();
            for (int id : bitedTheDust.keySet()) {
                Entity target = this.self.level().getEntity(id);

                if (target != null && target.isAlive() && !target.isRemoved()) {
                    int timeToDust = bitedTheDust.get(id);

                    if (timeToDust == this.btdTicks) {
                        if (((StandUser)target).roundabout$getStandPowers() instanceof PowersKingCrimson PKC && PKC.timeEraseActive) {
                            target = PKC.activeClone;
                        }
                        DamageSource dmg = ModDamageTypes.of(target.level(), ModDamageTypes.BITES_THE_DUST, self);

                        if (target instanceof LivingEntity LE && ClientNetworking.getAppropriateConfig().killerQueenSettings.sneakyKilling
                                && (!LE.hasLineOfSight(this.getSelf()) || LE.distanceTo(self) > 28) && !MainUtil.isBossMob(target)){
                            dmg = ModDamageTypes.of(target.level(), ModDamageTypes.BITES_THE_DUST, null);;
                        }


                        if (MainUtil.getReducedDamage(target)) {
                            target.hurt(dmg,
                                    ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatPlayersDamage * multiplier);
                        }else {
                            target.hurt(dmg,
                                    ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatMobsDamage * multiplier);
                        }

                        if(!target.isAlive() && !MainUtil.isBossMob(target)){ S2CPacketUtil.shatterIce(target.getId()); }

                        ExplosionUtil.explodeEffects(target.getPosition(1), target, getExplosionParticle(), 0.35f);
                        if (this.self instanceof ServerPlayer pl) {
                            S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), getExplosionByteSound());
                        }
                    }
                }else {
                    toRemoveFromList.add(id);
                }
            }

            for (int id : toRemoveFromList) {
                bitedTheDust.remove(id);
            }
        }
    }

    public void detectBitedTheDustDay() {
        dayBitedTheDustinit();
        float multiplier = 1.0f;

        multiplier = 0.1f + 0.9f * (Math.min((float)this.btdTicks / (float)1000, 1.0f));

        if (!dayBitedTheDust.isEmpty()) {
            HashSet<Integer> toRemoveFromList = new HashSet<>();
            for (int id : dayBitedTheDust.keySet()) {
                Entity target = this.self.level().getEntity(id);

                if (target != null && target.isAlive() && !target.isRemoved()) {
                    int timeToDust = dayBitedTheDust.get(id);

                    if (timeToDust == btdTicks) {
                        DamageSource dmg = ModDamageTypes.of(target.level(), ModDamageTypes.BITES_THE_DUST, self);

                        if (target instanceof LivingEntity LE && ClientNetworking.getAppropriateConfig().killerQueenSettings.sneakyKilling
                                && (!LE.hasLineOfSight(this.getSelf()) || LE.distanceTo(self) > 28) && !MainUtil.isBossMob(target)){
                            dmg = ModDamageTypes.of(target.level(), ModDamageTypes.BITES_THE_DUST, null);;
                        }

                        if ((PowerTypes.isExistentiallyElsewhere(target))) {
                            if (((StandUser)target).roundabout$getStandPowers() instanceof
                                    PowersKingCrimson pkc && pkc.timeEraseActive){
                                target = pkc.activeClone;
                            } else {
                                //target = null;
                            }
                        }

                        if(target != null) {
                            if (MainUtil.getReducedDamage(target)) {
                                target.hurt(dmg,
                                        multiplier * ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustDayPlayersDamage);
                            } else {
                                target.hurt(dmg,
                                        multiplier * ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustDayMobsDamage);
                            }

                            ExplosionUtil.explodeEffects(target.getPosition(1), target, getExplosionParticle(), 0.35f);
                            if(!target.isAlive() && !MainUtil.isBossMob(target)){ S2CPacketUtil.shatterIce(target.getId()); }

                            if (this.self instanceof ServerPlayer pl) {
                                S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), getExplosionByteSound());
                            }
                        }
                    }
                }else {
                    toRemoveFromList.add(id);
                }
            }

            for (int id : toRemoveFromList) { bitedTheDust.remove(id); }
        }
    }

    public Entity detectContact(Entity bomb, double inflate) {
        double distRecord = -1.0;
        Entity blowTarget = null;

        AABB wallBox = bomb.getBoundingBox().inflate(inflate);

        for (LivingEntity entity : bomb.level().getEntitiesOfClass(
                LivingEntity.class, wallBox)) {

            if (entity.equals(this.self) || entity.equals(bomb)
                    || !entity.isAlive() || entity.isDeadOrDying()
                    || PowerTypes.isInADifferentExistence(entity, bomb)
                    || entity.isAlliedTo(self) || (((entity instanceof TamableAnimal TA) && (TA.getOwner() == self))
            )
            ) {
                continue;
            }

            if (entity instanceof StandEntity SE) {
                if (!SE.canStandBeHurt()
                        || !(entity instanceof FollowingStandEntity FSE && FSE.isAttackable() && FSE.getOffsetType() != OffsetIndex.LOOSE
                        && FSE.getOffsetType() != OffsetIndex.LOOSE_STYLE && FSE.getOffsetType() != OffsetIndex.LOOSE_NOLEAN)) {
                    continue;
                }
            }

            double dist = MainUtil.cheapDistanceTo(
                    bomb.getX(),
                    bomb.getY(),
                    bomb.getZ(),
                    entity.getX(),
                    entity.getY(),
                    entity.getZ()
            );

            if (distRecord == -1 || dist < distRecord) {
                blowTarget = entity;
                distRecord = dist;
            }
        }

        return blowTarget;
    }


    // sound related stuff

    @Override
    public void playBarrageCrySound(){
        if (!this.self.level().isClientSide()) {
            if (this.self instanceof Player pe && ((IPlayerEntity)pe).roundabout$getVoiceData() instanceof KiraPartFourVoice JV) {
                if (Math.random() > 0.7) {
                    JV.playSoundIfPossible(ModSounds.KIRA4_KOICHI_1_EVENT, 42, 1, 2);
                }
            }
        }
        super.playBarrageCrySound();
    }

    @Override
    public byte chooseBarrageSound(){ return SoundIndex.BARRAGE_CRY_SOUND;}

    @Override
    public void playSummonSound() {
        if (this.self.isCrouching() || hasHandsOut()){
            return;
        }

        if (this.self instanceof Player pe && ((IPlayerEntity)pe).roundabout$getVoiceData() instanceof KiraPartFourVoice JV ){
            JV.playSummon();
        }
        playStandUserOnlySoundsIfNearby(this.getSummonSound(), 10, false,false);
    }

    @Override
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }

    protected SoundEvent getDetonateSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) { return ModSounds.KQ_MINESWEEPER_DETONATE_EVENT; }

        return ModSounds.KILLER_QUEEN_DETONATE_EVENT;
    }


    protected byte getBitesTheDustCombatByte() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) { return SoundIndex.BITES_THE_DUST_MINESWEEPER; }

        return SoundIndex.BITES_THE_DUST_COMBAT;
    }

    protected byte getBitesTheDustDayByte() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) { return SoundIndex.BITES_THE_DUST_MINESWEEPER; }

        return SoundIndex.BITES_THE_DUST_DAY;
    }

    protected SoundEvent getBitesTheDustNoiseSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_BTD_NOISE_EVENT;
        }
        if (skn == SAMURAI || skn == SPIRIT) {
            return ModSounds.KQ_SAMURAI_BTD_NOISE_EVENT;
        }

        return ModSounds.KILLER_QUEEN_BTD_NOISE_EVENT;
    }

    protected SoundEvent getBitesTheDustPlantSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_BTD_PLANT_EVENT;
        }
        return ModSounds.KILLER_QUEEN_BTD_PLANTED_EVENT;
    }

    @Override
    public SoundEvent getPunchLandSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_PUNCH_1_EVENT;
        }
        return ModSounds.KILLER_QUEEN_PUNCH_1_EVENT;
    }

    @Override
    public SoundEvent getPunchLandLastSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_BTD_PLANT_EVENT;
        }
        return ModSounds.KILLER_QUEEN_PUNCH_2_EVENT;
    }

    protected SoundEvent getHeavyPunchSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_HEAVY_PUNCH_EVENT;
        }
        if (skn == SAMURAI || skn == SPIRIT) {
            return ModSounds.KQ_SAMURAI_SLASH_EVENT;
        }
        return ModSounds.KILLER_QUEEN_HEAVY_PUNCH_EVENT;
    }

    protected SoundEvent getKickSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_KICK_EVENT;
        }
        return ModSounds.KILLER_QUEEN_PUNCH_EVENT;
    }

    protected SoundEvent getShibaSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_SHIBA_EVENT;
        }
        return ModSounds.KILLER_QUEEN_SHIBA_EVENT;
    }

    protected SoundEvent getShibabaSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_SHIBABA_EVENT;
        }
        return ModSounds.KILLER_QUEEN_SHIBABA_EVENT;
    }

    protected SoundEvent getBarrageSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_BARRAGE_EVENT;
        }
        return ModSounds.KILLER_QUEEN_BARRAGE_EVENT;
    }

    protected SoundEvent getKocchiWoMiro() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KILLER_QUEEN_SHA_ALT_KOCCHI_EVENT;
        }
        if (skn == SAMURAI || skn == SPIRIT) {
            return ModSounds.KQ_SAMURAI_TEAPOT_EVENT;
        }
        return ModSounds.KILLER_QUEEN_SHA_KOCCHI_EVENT;
    }

    protected SoundEvent getBubbleLaunchSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_AIRBUBBLE_SEND_EVENT;
        }
        return ModSounds.KILLER_QUEEN_BUBBLE_LAUNCH_EVENT;
    }

    public byte getExplosionByteSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return MINESWEEPER_EXPLOSION;
        }else if (skn == KillerQueenEntity.CREEPER) {
            return CREEPER_EXPLOSION;
        }

        float rnd = (float) Math.random();

        return BASE_EXPLOSION;
    }


    @Override
    public void playBarrageEndNoise(float mod, Entity entity) {
        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.KILLER_QUEEN_HEAVY_PUNCH_EVENT, SoundSource.PLAYERS, 0.90F + mod, 1F);
        }
    }

    @Override
    public void playBarrageNoise(int hitNumber, Entity entity) {
        if (!this.self.level().isClientSide()) {
            if (hitNumber % 4 == 0)
                playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.KILLER_QUEEN_BARRAGE_HIT_EVENT, SoundSource.PLAYERS, 0.5F, 1/*(float) (0.9 + (Math.random() * 0.25))*/);
        }
    }

    public SoundEvent getExplosionSoundFromByte(byte value) {
        switch (value) {
            case MINESWEEPER_EXPLOSION -> {
                return ModSounds.KQ_MINESWEEPER_EXPLOSION_EVENT;
            }
            case CREEPER_EXPLOSION -> {
                return SoundEvents.GENERIC_EXPLODE;
            }
            case BASE_EXPLOSION -> {
                return ModSounds.KILLER_QUEEN_EXPLOSION_EVENT;
            }
        }

        return ModSounds.KILLER_QUEEN_EXPLOSION_EVENT;
    }

    public SoundEvent getExplosionSound() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.MINESWEEPER) {
            return ModSounds.KQ_MINESWEEPER_EXPLOSION_EVENT;
        }else if (skn == KillerQueenEntity.CREEPER) {
            return SoundEvents.GENERIC_EXPLODE;
        }

        return ModSounds.KILLER_QUEEN_EXPLOSION_EVENT;
    }

    public SimpleParticleType getExplosionParticle() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == KillerQueenEntity.CREEPER) {
            return ParticleTypes.EXPLOSION;
            //return ModParticles.SMALL_EXPLOSION;
        }
        return ModParticles.KILLER_QUEEN_EXPLOSION;
    }

    @Override
    public byte getSoundCancelingGroupByte(byte soundChoice) {
        if (soundChoice == BTD_NOISE) { return BTD_NOISE; }
        if (soundChoice == BTD_PLANT) { return BTD_PLANT; }
        if (soundChoice == SoundIndex.BITES_THE_DUST_COMBAT) { return SoundIndex.BITES_THE_DUST_COMBAT; }
        if (soundChoice == SoundIndex.BARRAGE_CRY_SOUND) { return SoundIndex.BARRAGE_SOUND_GROUP; }
        if (soundChoice == AIRBUBBLE) { return AIRBUBBLE; }
        if (soundChoice == BTD_DAY_WINDUP || soundChoice == BTD_DAY_WINDUP_LINE) {
            return BTD_DAY_WINDUP;
        }
        if (soundChoice == MOB_PLANT_WINDUP || soundChoice == MOB_PLANT_WINDUP_QUIETER) return MOB_PLANT_WINDUP;

        return super.getSoundCancelingGroupByte(soundChoice);
    }

    @Override
    public float getSoundVolumeFromByte(byte soundChoice){
        byte skin = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        boolean samurai = skin == SAMURAI || skin == SPIRIT;

        if (soundChoice == SHIBA || soundChoice == SHIBABA) {
            return 0.74f;
        }
        if (soundChoice == BUBBLE_TARGET) { return 0.3f; }

        if (soundChoice >= MINESWEEPER_EXPLOSION && soundChoice <= BASE_EXPLOSION) {
            return 0.2f + 0.3f * bombSize;
        }

        if (soundChoice == BLOCK_PLANT) {

            return samurai ? 0.7f : 0.55f;
        }
        if (samurai && soundChoice == SoundIndex.SUMMON_SOUND) {
            return 0.8f;
        }

        if (soundChoice == MOB_PLANT) {
            return  1.45f;
        }
        if (soundChoice == MOB_PLANT_WINDUP) {
            return 0.8f;
        }
        if (soundChoice == MOB_PLANT_WINDUP_QUIETER) {
            return 0.55f;
        }
        if (soundChoice == BTD_DAY_WINDUP_LINE) {
            //return 0.9f;
        }

        return super.getSoundVolumeFromByte(soundChoice);
    }

    @Override
    public float getSoundPitchFromByte(byte soundChoice){
        if (soundChoice == SUMMON_ARMS) {
            return 1.6F;
        }else if (soundChoice == BUBBLE_TARGET) {
            return (float)(1.1+Math.random()*0.2);
        }else if (soundChoice == BLOCK_PLANT) {
            return (float) (0.95 + Math.random() * 0.1);
        }

        return super.getSoundPitchFromByte(soundChoice);
    }

    @Override
    public SoundEvent getSoundFromByte(byte soundChoice){
        byte skin = ((StandUser)this.getSelf()).roundabout$getStandSkin();

        boolean samurai = skin == SAMURAI || skin == SPIRIT;

        if (soundChoice == SoundIndex.BARRAGE_CRY_SOUND) {
           return getBarrageSound();
        }else if (soundChoice == SoundIndex.SUMMON_SOUND) {
            if (samurai) {
               return ModSounds.KQ_SAMURAI_SUMMON_EVENT;
            }else if (skin == DEADLY || skin == NIGHTMARE) {
               return ModSounds.KILLER_QUEEN_SUMMON_DARK_EVENT;
            } else if (skin == CREEPER) {
               return ModSounds.CREEPER_QUEEN_SUMMON_EVENT;
            } else if (skin == MINESWEEPER) {
               return ModSounds.KQ_MINESWEEPER_START_EVENT;
            }else {
               return ModSounds.KILLER_QUEEN_SUMMON_EVENT;
            }
       }else if (soundChoice == DETONATE_NOISE) {
    	   return getDetonateSound();
       }else if (soundChoice == IMPALE_NOISE) {
           return ModSounds.IMPALE_CHARGE_EVENT;
       }else if (soundChoice == SHEER_HEART_ATTACK) {
           return ModSounds.KILLER_QUEEN_SHA_SUMMON_EVENT;
       }else if (soundChoice == SHIBA) {
            return getShibaSound();
       }else if (soundChoice == SHIBABA) {
            return getShibabaSound();
       }else if (soundChoice == AIRBUBBLE) {
           return getBubbleLaunchSound();
       }else if (soundChoice == BTD_NOISE) {
            return getBitesTheDustNoiseSound();
        }else if (soundChoice == BTD_PLANT) {
            return getBitesTheDustPlantSound();
        }else if (soundChoice == BUBBLE_TARGET) {
            return ModSounds.JUSTICE_SELECT_EVENT;
        }else if (soundChoice == SUMMON_ARMS) {
            return ModSounds.SUMMON_SOUND_EVENT;
        }else if (soundChoice >= MINESWEEPER_EXPLOSION && soundChoice <= BASE_EXPLOSION) {
            return getExplosionSoundFromByte(soundChoice);
        }else if (soundChoice == MOB_PLANT) {
            if (samurai) {
                return ModSounds.KQ_SAMURAI_MOB_PLANT_EVENT;
            }

            return ModSounds.KQ_MOB_PLANT_EVENT;
        }else if (soundChoice == BLOCK_PLANT) {
            if (samurai) {
                return ModSounds.KQ_SAMURAI_BLOCK_PLANT_EVENT;
            }

            return ModSounds.KQ_BLOCK_PLANT_EVENT;
        }else if (soundChoice == MOB_PLANT_WINDUP || soundChoice == MOB_PLANT_WINDUP_QUIETER) {
            return ModSounds.KQ_PLANT_WINDUP_EVENT;
        }else if (soundChoice == BTD_DAY_WINDUP) {
            return ModSounds.KQ_BTD_WINDUP_EVENT;
        }else if (soundChoice == BTD_DAY_WINDUP_LINE) {
            return ModSounds.KQ_BTD_WINDUP_LINE_EVENT;
        }


        return super.getSoundFromByte(soundChoice);
    }

    // hightlights entity things :0
    public boolean highlightsEntity(Entity ent,Player player){
        if (MainUtil.getEntityIsTrulyInvisible(ent) || (ent instanceof LivingEntity LE
                && LE.getEffect(MobEffects.INVISIBILITY) != null)) {
            return false;
        }

        if (inBitesTheDustMode() && bitesTheDustPlantedEntity != null) {
            if (isAffectedByBitesTheDust(ent) && self != ent
                    && ent.distanceTo(bitesTheDustPlantedEntity) < btdRange && bitesTheDustPlantedEntity != ent) {
                LivingEntity LE = (LivingEntity) ent;

                return LE.hasLineOfSight(bitesTheDustPlantedEntity) && player.hasLineOfSight(LE) && PowerTypes.isExistentiallyElsewhereTogether(LE, this.self);

            }
        }

        if (ent == this.SHA) { return this.SHA.getHaveToReturn() || this.SHA.getReturnStatus(); }

        if (this.getSelf().hasLineOfSight(ent)) {

            if (isEntityBomb(currentBombStatus) && this.getBombEntity() != null) {
                if ((PowerTypes.isErasingTime(this.getBombEntity()))) {
                    if (((StandUser)this.getBombEntity()).roundabout$getStandPowers() instanceof
                            PowersKingCrimson pkc){
                        return this.getBombEntity() == pkc.activeClone;
                    }
                } else { return ent == this.getBombEntity() && PowerTypes.isExistentiallyElsewhereTogether(ent, self); }
            }
            boolean shouldRenderBubbleTarget = (currentBombStatus == BOMB_BUBBLE && this.isGuarding() && this.bombBubble != null && !bombBubble.isRemoved())
                    || this.activePower == PowerIndex.POWER_2_BLOCK;

            if (shouldRenderBubbleTarget) {
                Entity target = MainUtil.getTargetEntity(this.self, 40);
                if (this.canBubbleTarget(target)) {
                    return ent == target && !(ent instanceof StandEntity);
                }
            }

            Entity targetBuffer = entityTargetBuffer;

            if ((PowerTypes.isExistentiallyElsewhere(targetBuffer))) {
                if (((StandUser) targetBuffer).roundabout$getStandPowers() instanceof
                        PowersKingCrimson pkc && pkc.timeEraseActive) {
                    targetBuffer = pkc.activeClone;
                }else {
                    targetBuffer = null;
                }
            }

            return (ent == targetBuffer && ent.isAlive() && !(ent instanceof StandEntity) && shouldRenderBubbleTarget
                    || (this.bombBubble != null && this.bombBubble.getTarget() == ent && this.bombBubble.getTarget().isAlive()));
        }
        return false;
    }

    @Override
    public int highlightsEntityColor(Entity ent, Player player){
        if (inBitesTheDustMode()) { return 0x1c1e45; }

        if (ent == this.SHA) { return 0xffffff; }
        if(isEntityBomb(currentBombStatus)) {
            if (this.getBombEntity() != null && ent == this.getBombEntity()) {
                if (this.getSelf().hasLineOfSight(ent)) { return 16150472; }
            }
        }

        Entity targetBuffer = entityTargetBuffer;

        if ((PowerTypes.isExistentiallyElsewhere(targetBuffer))) {
            if (((StandUser) targetBuffer).roundabout$getStandPowers() instanceof
                    PowersKingCrimson pkc && pkc.timeEraseActive) {
                targetBuffer = pkc.activeClone;
            }else {
                targetBuffer = null;
            }
        }

        if (targetBuffer == ent || (this.bombBubble != null
                && this.bombBubble.getTarget() == ent)) {
            return 0x6e44b3;
        }

        if (this.currentBombStatus == BOMB_BUBBLE || this.activePower == PowerIndex.POWER_2_BLOCK) {
            return 0xffffff;
        }

        return super.highlightsEntityColor(ent, player);
    }

    public boolean shouldRenderIconEntity(LivingEntity LE) {
        if (LE != null && LE.getId() != this.getSelf().getId()) {
            if (this.getSelf() instanceof Player && this.getSelf().distanceToSqr(LE) <= 1024
                    && bitesTheDustPlantedEntity != null && isAffectedByBitesTheDust(LE)
                    && LE.distanceTo(bitesTheDustPlantedEntity) < btdRange) {
                return true;
            }
        }
        return false;
    }

    public void renderIconEntity(LivingEntity LE, PoseStack matrixStack, MultiBufferSource bufferSource) {
        Minecraft mc = Minecraft.getInstance();
        if (LE.getId() == bitesTheDustPlantedEntity.getId()) {
            StandIndicatorsRenderer.renderSimpleIconOnTop(LE, matrixStack, bufferSource, mc.getEntityRenderDispatcher(),
                    0.275F, 0.25f, StandIcons.BITES_THE_DUST_PLANTED);
        }else {
            StandIndicatorsRenderer.renderSimpleIconOnTop(LE, matrixStack, bufferSource, mc.getEntityRenderDispatcher(),
                    0.275F, 0.3f, StandIcons.BITES_THE_DUST_TARGET);
        }
    }

    // more GUI things


    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas){
        List<AbilityIconInstance> $$1 = Lists.newArrayList();

        int startPos = -8;

        $$1.add(drawSingleGUIIcon(context,18,leftPos+20 + startPos,topPos+80,0, "ability.roundabout.punch",
                "instruction.roundabout.press_attack", StandIcons.KILLER_QUEEN_PUNCH,0,level,bypas));
        if (canUseStrayCat() && canExecuteMoveWithLevel(getStrayCatShieldLevel())) {
            $$1.add(drawSingleGUIIcon(context, 18, leftPos+20 + startPos, topPos + 99, getStrayCatShieldLevel(), "ability.roundabout.kq_guard_bubble",
                    "instruction.roundabout.hold_block", StandIcons.KILLER_QUEEN_GUARD_BUBBLES, 0, level, bypas));
        }else {
            $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20 + startPos, topPos + 99, 0, "ability.roundabout.guard",
                    "instruction.roundabout.hold_block", StandIcons.KILLER_QUEEN_GUARD, 0, level, bypas));
        }
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20 + startPos,topPos+118,0, "ability.roundabout.kq_fast_kick",
                "instruction.roundabout.hold_attack_crouch", StandIcons.KILLER_QUEEN_FAST_KICK,0,level,bypas));
        //$$1.add(drawSingleGUIIcon(context,18,leftPos+20 + startPos,topPos+118,0, "ability.roundabout.barrage",
        //        "instruction.roundabout.barrage", StandIcons.KILLER_QUEEN_BARRAGE,0,level,bypas));


        $$1.add(drawSingleGUIIcon(context,18,leftPos+39 + startPos,topPos+80,0, "ability.roundabout.barrage",
                "instruction.roundabout.barrage", StandIcons.KILLER_QUEEN_BARRAGE,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+ 39 +startPos,topPos+99,getImpaleLevel(), "ability.roundabout.impale",
                "instruction.roundabout.press_skill_crouch", StandIcons.KILLER_QUEEN_IMPALE,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+ 39 +startPos,topPos+118,0, "ability.roundabout.mining",
                "instruction.roundabout.hold_attack", StandIcons.KILLER_QUEEN_MINING,0,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+58 + startPos,topPos+80,0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58 + startPos,topPos+99,0, "ability.roundabout.vault",
                "instruction.roundabout.press_skill_air", StandIcons.KILLER_QUEEN_VAULT,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+ 58 +startPos,topPos+118,getImpaleLevel(), "ability.roundabout.kq_arms_mode",
                "instruction.roundabout.press_skill_crouch", StandIcons.KILLER_QUEEN_HANDS_ACTIVE,4,level,bypas));



        $$1.add(drawSingleGUIIcon(context,18,leftPos+77 + startPos,topPos+80,0, "ability.roundabout.kq_detonate",
                "instruction.roundabout.press_skill", StandIcons.KILLER_QUEEN_BOMB_DETONATE,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77 + startPos,topPos+99,0, "ability.roundabout.kq_defuse",
                "instruction.roundabout.press_skill", StandIcons.KILLER_QUEEN_BOMB_DEFUSE,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77 + startPos,topPos+118, 0, "ability.roundabout.kq_config",
                "instruction.roundabout.press_skill_block", StandIcons.KILLER_QUEEN_BOMB_SETIINGS,1,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+96 + startPos,topPos+80,0, "ability.roundabout.kq_bomb_mob",
                "instruction.roundabout.press_skill", StandIcons.KILLER_QUEEN_PLANT_BOMB_MOB,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96 + startPos,topPos+99,0, "ability.roundabout.kq_bomb_block",
                "instruction.roundabout.press_skill", StandIcons.KILLER_QUEEN_PLANT_BOMB_BLOCK,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96 + startPos,topPos+118, 0, "ability.roundabout.kq_bomb_item",
                "instruction.roundabout.press_skill_crouch", StandIcons.KILLER_QUEEN_PLANT_BOMB_ITEM,2,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+115 + startPos,topPos+80, getSheerHeartAttackLevel(), "ability.roundabout.kq_sha_summon",
                "instruction.roundabout.press_skill_crouch", StandIcons.KILLER_QUEEN_SHA_SUMMON,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115 + startPos,topPos+99,getSheerHeartAttackLevel(), "ability.roundabout.kq_sha_throw",
                "instruction.roundabout.press_skill_block", StandIcons.KILLER_QUEEN_SHA_THROW,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115 + startPos,topPos+118, getSheerHeartAttackLevel(), "ability.roundabout.sha_mining",
                "instruction.roundabout.press_block", StandIcons.KILLER_QUEEN_SHA_MINE,0,level, bypas));

        if (canBitesTheDust()) {
            $$1.add(drawSingleGUIIcon(context,18,leftPos+134 + startPos,topPos+80, getBitesTheDustLevel(), "ability.roundabout.kq_btd_mode",
                    "instruction.roundabout.press_skill", StandIcons.KILLER_QUEEN_BTD_ACTIVATE,4,level,bypas));
            $$1.add(drawSingleGUIIcon(context,18,leftPos+134 + startPos,topPos+99, getBitesTheDustLevel(), "ability.roundabout.kq_btd_combat",
                    "instruction.roundabout.press_skill_btd_mode", StandIcons.KILLER_QUEEN_BTD_COMBAT,2,level,bypas));
            $$1.add(drawSingleGUIIcon(context,18,leftPos+134 + startPos,topPos+118, getBitesTheDustDayLevel(), "ability.roundabout.kq_btd_day",
                    "instruction.roundabout.press_skill_btd_mode", StandIcons.KILLER_QUEEN_BTD_DAY,1,level,bypas));
            $$1.add(drawSingleGUIIcon(context,18,leftPos+153 + startPos,topPos+118, getBitesTheDustLevel(), "ability.roundabout.kq_btd_defuse",
                    "instruction.roundabout.press_skill_btd_mode", StandIcons.KILLER_QUEEN_BTD_DEACTIVATE,4,level,bypas));
        }else {
            $$1.add(drawSingleGUIIcon(context,18,leftPos+134 + startPos,topPos+80, getBitesTheDustLevel(), "ability.roundabout.obtain_btd",
                    "instruction.roundabout.stand_arrow", StandIcons.KILLER_QUEEN_OBTAIN_BTD,0,level, bypas));
        }

        if (canUseStrayCat()) {
            $$1.add(drawSingleGUIIcon(context, 18, leftPos + 153 + startPos, topPos + 80, getStrayCatLevel(), "ability.roundabout.kq_bomb_bubble",
                    "instruction.roundabout.press_skill_block", StandIcons.KILLER_QUEEN_BUBBLE_LAUNCH, 2, level, bypas));
            $$1.add(drawSingleGUIIcon(context,18,leftPos + 153 + startPos,topPos + 99, getStrayCatLevel(), "ability.roundabout.kq_bomb_bubble_redirect",
                    "instruction.roundabout.press_skill_block", StandIcons.KILLER_QUEEN_BUBBLE_REDIRECT,2,level,bypas));
        }else {
            $$1.add(drawSingleGUIIcon(context,18,leftPos + 153 + startPos,topPos+80, getStrayCatLevel(), "ability.roundabout.add_stray_cat",
                    "instruction.roundabout.press_skill", StandIcons.KILLER_QUEEN_ADD_STRAY_CAT,1,level, bypas));
        }


        return $$1;
    }

    @Override
    public boolean replaceHudActively() {
        return (this.SHA != null && (this.SHA.getReturnStatus() || this.SHA.getHaveToReturn()) && this.isHoldingSneak()) || inBitesTheDustMode();
    }

    @Override
    public void getReplacementHUD(GuiGraphics context, Player cameraPlayer, int screenWidth, int screenHeight, int x,
                                  boolean removeNum) {
        if (inBitesTheDustMode()) {
            StandHudRender.renderBitesTheDustTimer(context, Minecraft.getInstance(), screenWidth, screenHeight, x,
                    btdTicks + disabledBTDTicks, Math.max(this.btdTicksMax, btdTicks), this);
        }else if (this.SHA != null && !this.SHA.isRemoved()) {
            double distance = SHA.distanceTo(getSelf());
            StandHudRender.renderNumberHUD(context, Minecraft.getInstance(), screenWidth, screenHeight, x, distance, 100, StandIcons.JOJO_ICONS_3, 0, 10, 0x718cc0);
        }
    }
    @Override
    public void renderAttackHud(GuiGraphics context, Player playerEntity,
                                int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                float flashAlpha, float otherFlashAlpha) {

        if (inBitesTheDustMode()) { return; }

        boolean standOn = PowerTypes.hasStandActive(playerEntity);
        int j = scaledHeight / 2 - 7 - 4;
        int k = scaledWidth / 2 - 8;
        if (standOn && this.getActivePower() == ITEM_HOLDING) {
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
        }

        if (standOn && this.getActivePower() == ITEM_CHARGE) {
            int ClashTime = Math.min(15, Math.round(((float) attackTimeDuring / getArrowThrowChargeMax()) * 15));
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            if (ClashTime == 15) {
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, 24, ClashTime, 6);
            }else {
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, 18, ClashTime, 6);
            }
        }else if (standOn && this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
            int ClashTime = Math.min(15, Math.round(((float) attackTimeDuring / getMaxKickTime()) * 15));
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);
        } else if (this.getActivePower() == PowerIndex.POWER_1_SNEAK){
            Entity TE = this.getTargetEntity(playerEntity, impaleRange);
            if (TE != null) {
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);
            }
        } else if (this.getActivePower() == PowerIndex.POWER_2){
            Entity TE = this.getTargetEntity(playerEntity, getRange(mobPlantRange));
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 0, 15, 6);

            int ClashTime = Math.min(15, Math.round(((float) attackTimeDuring / getMobPlantWindup()) * 15));

            if (TE != null) {
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);
            } else {
                context.blit(StandIcons.JOJO_ICONS, k, j, 193, 18, ClashTime, 6);
            }

        }  else {
        	super.renderAttackHud(context, playerEntity,
                    scaledWidth, scaledHeight, ticks, vehicleHeartCount,
                    flashAlpha, otherFlashAlpha);
        }
    }

    @Override public Component getSkinName(byte skinId) {

    	switch (skinId)
        {
            case KillerQueenEntity.PART_4 -> {return Component.translatable("skins.roundabout.killer_queen.anime");}
            case KillerQueenEntity.GOGO -> {return Component.translatable("skins.roundabout.killer_queen.agogo");}
            case KillerQueenEntity.MANGA -> {return Component.translatable("skins.roundabout.killer_queen.manga");}
            case KillerQueenEntity.UMBRA -> {return Component.translatable("skins.roundabout.killer_queen.umbra");}
            case KillerQueenEntity.ARTWORK -> {return Component.translatable("skins.roundabout.killer_queen.artwork");}
            case KillerQueenEntity.CRACKED -> {return Component.translatable("skins.roundabout.killer_queen.cracked");}
            case KillerQueenEntity.CREEPER -> {return Component.translatable("skins.roundabout.killer_queen.creeper");}
            case KillerQueenEntity.STRAY -> {return Component.translatable("skins.roundabout.killer_queen.stray");}
            case KillerQueenEntity.NIGHTMARE -> {return Component.translatable("skins.roundabout.killer_queen.nightmare");}
            case KillerQueenEntity.LIMBUSMORTIS -> {return Component.translatable("skins.roundabout.killer_queen.mortis");}
            case KillerQueenEntity.JOJOLION -> {return Component.translatable("skins.roundabout.killer_queen.jojolion");}
            case KillerQueenEntity.GUNPOWDER -> {return Component.translatable("skins.roundabout.killer_queen.gunpowder");}
            case KillerQueenEntity.FINAL -> {return Component.translatable("skins.roundabout.killer_queen.final");}
            case KillerQueenEntity.DEADLY -> {return Component.translatable("skins.roundabout.killer_queen.deadly");}
            case KillerQueenEntity.YELLOW -> {return Component.translatable("skins.roundabout.killer_queen.yellow");}
            case KillerQueenEntity.TAMA -> {return Component.translatable("skins.roundabout.killer_queen.tama");}
            case KillerQueenEntity.MINESWEEPER -> {return Component.translatable("skins.roundabout.killer_queen.minesweeper");}
            case KillerQueenEntity.NOTW -> {return Component.translatable("skins.roundabout.killer_queen.notw");}
            case KillerQueenEntity.MEMENTO -> {return Component.translatable("skins.roundabout.killer_queen.memento");}
            case KillerQueenEntity.STARDUST -> {return Component.translatable("skins.roundabout.killer_queen.stardust");}
            case KillerQueenEntity.MINUET -> {return Component.translatable("skins.roundabout.killer_queen.minuet");}
            case KillerQueenEntity.BROWN -> {return Component.translatable("skins.roundabout.killer_queen.brown");}
            case KillerQueenEntity.GREY -> {return Component.translatable("skins.roundabout.killer_queen.grey");}
            case KillerQueenEntity.SAMURAI -> {return Component.translatable("skins.roundabout.killer_queen.samurai");}
            case KillerQueenEntity.SPIRIT -> {return Component.translatable("skins.roundabout.killer_queen.spirit");}
            case KillerQueenEntity.BETA -> {return Component.translatable("skins.roundabout.killer_queen.beta");}
            case KillerQueenEntity.SNOWY -> {return Component.translatable("skins.roundabout.killer_queen.snowy");}
        }
        return Component.translatable("skins.roundabout.killer_queen.anime");
    }

    public byte getBubbleSkin() {

        switch (this.getStandUserSelf().roundabout$getStandSkin())
        {
            case KillerQueenEntity.MANGA, KillerQueenEntity.NOTW,
                 KillerQueenEntity.GOGO, KillerQueenEntity.CREEPER -> {return 1;} // Green
            case KillerQueenEntity.LIMBUSMORTIS, KillerQueenEntity.GREY,
                 KillerQueenEntity.TAMA, KillerQueenEntity.STRAY, KillerQueenEntity.SNOWY-> {return 2;} // Cyan
            case KillerQueenEntity.FINAL, KillerQueenEntity.YELLOW,
                 KillerQueenEntity.ARTWORK, KillerQueenEntity.GUNPOWDER,
                 KillerQueenEntity.UMBRA, KillerQueenEntity.MINUET,
                 KillerQueenEntity.STARDUST, KillerQueenEntity.BROWN-> {return 3;} // Yellow
            case KillerQueenEntity.MINESWEEPER -> {return 4;} // bomb
            case KillerQueenEntity.SAMURAI, KillerQueenEntity.SPIRIT -> {return 5;} // onibi

            default -> {return 0;} // pink
        }
    }

    // unused, maybe delete the particles, I doubt that it would be needed in the future anyways
    public SimpleParticleType getBubbleParticle() {
        byte bubble = this.getBubbleSkin();
        switch (bubble) {
            case 1 -> { return ModParticles.AIRBUBBLE_GREEN; }
            case 2 -> { return ModParticles.AIRBUBBLE_CYAN; }
            case 3 -> { return ModParticles.AIRBUBBLE_YELLOW; }
            case 4 -> { return ModParticles.AIRBUBBLE_BOMB; }
            default -> { return ModParticles.AIRBUBBLE_PINK; }
        }
    }

    public void resetBombsCooldowns(byte bStatus) {
        float cooldownMultiplier = 0.3f + 0.7f * bombSize;
        if (bombSize >= 2) {
            cooldownMultiplier += 0.25f;
        }

        if (!(bStatus == BOMB_BLOCK || bStatus == BLOCK_CONTACT)) {
            int cooldownAmount = (int)(ClientNetworking.getAppropriateConfig().killerQueenSettings.blockPlantCooldown / 2.0f);
            cooldownAmount = (int)(cooldownMultiplier *cooldownAmount);
            this.setCooldown(PowerIndex.SKILL_1, cooldownAmount);

            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_1, cooldownAmount);
            }
        }
        if (!(bStatus == BOMB_ENTITY || bStatus == ENTITY_CONTACT)) {
            int cooldownAmount = (int)(ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantCooldown / 2.0f);
            cooldownAmount = (int)(cooldownMultiplier *cooldownAmount);

            this.setCooldown(PowerIndex.SKILL_2, cooldownAmount);
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_2, cooldownAmount);
            }
        }
        if (!(bStatus == BUBBLE_CONTACT || bStatus == BOMB_BUBBLE)) {
            int cooldownAmount = (int)(ClientNetworking.getAppropriateConfig().killerQueenSettings.bubbleShootCooldown / 2.0f);
            cooldownAmount = (int)(cooldownMultiplier *cooldownAmount);

            this.setCooldown(BUBBLE_SEND_COOLDOWN, cooldownAmount);
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendCooldownSyncPacket(P, BUBBLE_SEND_COOLDOWN, cooldownAmount);
            }
        }
        if (!(bStatus == BOMB_ITEM || bStatus == ITEM_CONTACT || bStatus == ARROW_BOMB || bStatus == ARROW_CONTACT || bStatus == BULLET_CONTACT)) {
            int cooldownAmount = (int)(ClientNetworking.getAppropriateConfig().killerQueenSettings.itemPlantCooldown / 2.0f);
            cooldownAmount = (int)(cooldownMultiplier *cooldownAmount);

            this.setCooldown(PowerIndex.SKILL_2_SNEAK, cooldownAmount);
            if (this.getSelf() instanceof Player P) {
                S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_2_SNEAK, cooldownAmount);
            }
        }
    }

    private float getDamageModifier(byte bStatus) {
        float explosionSizeModifier = (bombSize == 0 ? 0.35f : (0.7f + (0.3f*bombSize)));

        if (bStatus == BOMB_BLOCK || bStatus == BLOCK_CONTACT) explosionSizeModifier *= 0.625f;

        if (bStatus == ARROW_CONTACT || bStatus == BLOCK_CONTACT || bStatus == ENTITY_CONTACT) {
            explosionSizeModifier *= 0.8f;
        }else if (bStatus == BULLET_CONTACT || bStatus == ITEM_CONTACT) {
            explosionSizeModifier *= 0.6f;
        }

        return explosionSizeModifier;
    }

    private float getRangeModifier(byte bStatus) {
        if (bStatus == BULLET_CONTACT || bStatus == ITEM_CONTACT || bStatus == BOMB_ITEM || bStatus == ARROW_BOMB) {
            return 0.7f;
        }
        return 1.0f;
    }

    public boolean explode() {
        if (!this.isClient()) {

            int cooldownAmount;
            byte bStatus = this.currentBombStatus;

            float cooldownMultiplier = 0.3f + 0.7f * bombSize;
            if (bombSize >= 2) {
                cooldownMultiplier += 0.25f;
            }

            if (bStatus == BOMB_BLOCK || bStatus == BLOCK_CONTACT) {
                cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.blockPlantCooldown;

                cooldownAmount = (int)(cooldownMultiplier *cooldownAmount);

                this.setCooldown(PowerIndex.SKILL_1, cooldownAmount);
                if (this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_1, cooldownAmount);
                }
            }else if (bStatus == BOMB_ENTITY || bStatus == ENTITY_CONTACT) {
                cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.mobPlantCooldown;

                cooldownAmount = (int)(cooldownMultiplier *cooldownAmount);

                this.setCooldown(PowerIndex.SKILL_2, cooldownAmount);
                if (this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_2, cooldownAmount);
                }
            }else if (bStatus == BUBBLE_CONTACT || bStatus == BOMB_BUBBLE) {
                cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.bubbleShootCooldown;

                cooldownAmount = (int)(cooldownMultiplier *cooldownAmount);

                this.setCooldown(BUBBLE_SEND_COOLDOWN, cooldownAmount);
                if (this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendCooldownSyncPacket(P, BUBBLE_SEND_COOLDOWN, cooldownAmount);
                }
            }else if (bStatus == BOMB_ITEM || bStatus == ITEM_CONTACT || bStatus == ARROW_BOMB || bStatus == ARROW_CONTACT || bStatus == BULLET_CONTACT) {
                cooldownAmount = ClientNetworking.getAppropriateConfig().killerQueenSettings.itemPlantCooldown;
                if (bStatus == ARROW_BOMB) { cooldownAmount += 40; }
                if (bStatus == ARROW_CONTACT) { cooldownAmount += 200; }
                if (bStatus == BULLET_CONTACT) { cooldownAmount += 380; }
                if (bombEntity instanceof BombPlantedArrow || bombEntity instanceof BombPlantedSpectralArrow) {
                    cooldownAmount = Math.max(100, cooldownAmount - 240);
                }

                cooldownAmount = (int)(cooldownMultiplier *cooldownAmount);

                this.setCooldown(PowerIndex.SKILL_2_SNEAK, cooldownAmount);
                if (this.getSelf() instanceof Player P) {
                    S2CPacketUtil.sendCooldownSyncPacket(P, PowerIndex.SKILL_2_SNEAK, cooldownAmount);
                }
            }

            /// Stops Bomb spamming in a certain degree
            resetBombsCooldowns(bStatus);

            BlockPos bPos = BlockPos.ZERO;
            Vec3 vPos = Vec3.ZERO;
            Level level = this.getSelf().level();

            boolean stopBecauseOfClaims = ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims
                    && !ClientNetworking.getAppropriateConfig().killerQueenSettings.experimentalAntiClaimBypassingSystem;

            boolean canDestroyBlocks = isBlockDestructionEnabled() &&
                    ClientNetworking.getAppropriateConfig().killerQueenSettings.blocksDestruction &&
                    !stopBecauseOfClaims &&
                    level.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING) &&
                    this.getSelf() instanceof Player && MainUtil.getIsGamemodeApproriateForGrief(self);

            Entity target = null;
            boolean success = false;

            if (bStatus == BOMB_BLOCK) {
                if (this.bombBlock != null) {
                    bPos = this.bombBlock.getBlockPos();
                    vPos = bPos.getCenter();
                    level = this.bombBlock.level();

                    this.bombBlock.discard();
                    this.bombBlock = null;
                    success = true;
                    checkForSpiritUnlock(bPos, level);
                }
            } else if (isEntityBomb(bStatus)) {
                target = getBombEntity();
                if ((PowerTypes.isExistentiallyElsewhere(target))) {
                    if (((StandUser)target).roundabout$getStandPowers() instanceof
                            PowersKingCrimson pkc && pkc.timeEraseActive){
                        target = pkc.activeClone;
                    }
                }

                if (target != null) {
                    if (target instanceof LivingEntity) {
                        //((StandUser) target).roundabout$setExplosionInflation(-1);
                        sendDetonationInflation(target, -1);
                    }
                    vPos = target.getPosition(1);
                    bPos = new BlockPos(target.getBlockX(), target.getBlockY(), target.getBlockZ());
                    level = target.level();

                    if (target instanceof LivingEntity LE && (bStatus == BOMB_ENTITY || bStatus == ENTITY_CONTACT) ) {
                        addEXP(3, LE);
                    }

                    this.bombEntity = null;
                    this.bombEntityID = -1;
                    success = true;
                }
            }else if (bStatus == BOMB_BUBBLE) {
                if (this.bombBubble != null) {
                    vPos = this.bombBubble.getPosition(1);
                    bPos = new BlockPos(this.bombBubble.getBlockX(), this.bombBubble.getBlockY(), this.bombBubble.getBlockZ());
                    level = this.bombBubble.level();
                    this.bombBubble.discard();
                    success = true;
                }
            }else if (bStatus == BOMB_ITEM) {
                if (bombPlantedItem != null) {
                    vPos = bombPlantedItem.getPosition(1);
                    bPos = new BlockPos(bombPlantedItem.getBlockX(), bombPlantedItem.getBlockY(), bombPlantedItem.getBlockZ());
                    level = bombPlantedItem.level();
                    bombPlantedItem.discard();
                    success = true;
                }
            }

            if (!success) {
                this.detonateTimer = -1;
                this.syncBombStatus(BOMB_NONE);
                if (this.getActivePower() == DETONATE) { this.setPowerNone(); }

                return true;
            }

            if (bStatus != BOMB_ENTITY && bStatus != ENTITY_CONTACT) {
                addEXP(1);
            }

            Config.KillerQueenSettings config = ClientNetworking.getAppropriateConfig().killerQueenSettings;

            float damage = config.explosionDetonateMaxDamage * getDamageModifier(bStatus);
            float rangeModifier = getRangeModifier(bStatus);

            if (canDestroyBlocks) {
                float range = 0.2f + bombSize * 0.85f;

                ExplosionUtil.explodeBlocksBase(bPos, level, Math.min(range, 1.8f) * rangeModifier, true, self, true);
            }

            DamageSource dmg = ModDamageTypes.of(level, ModDamageTypes.EXPLOSIVE_STAND, this.getSelf());
            DamageSource dmgSneak = ModDamageTypes.of(level, ModDamageTypes.EXPLOSIVE_STAND_SNEAK, this.getSelf());

            for (LivingEntity LE : ExplosionUtil.explosionHurtBaseWithMulti(
                    config.sneakyKilling,
                    vPos, dmg, dmgSneak, level, damage,
                    0.1f + (0.3f * bombSize), (0.6f + (float)bombSize * 0.9f) * rangeModifier,
                    multiplyPowerByStandConfigMobs(1.65f), multiplyPowerByStandConfigPlayers(1F), isItemDestructionEnabled()
            )) {

                if (target != null) {
                    if (LE.getId() == target.getId()) {
                        continue;
                    }
                }

                addEXP(1, LE);
            }



            if (target != null && bStatus == BOMB_ENTITY) {
                float hitPoints = multiplyPowerByStandConfigMobs(config.mobPlantDesintegrationDamage);

                if (this.getReducedDamage(target)) {
                    hitPoints = multiplyPowerByStandConfigPlayers(config.mobPlantDesintegrationDamage);
                }

                boolean playersHitkill = config.mobPlantHitkillPlayers;
                boolean mobsHitkill = config.mobPlantHitkillMobs;

                boolean isBoss = MainUtil.isBossMob(target);

                if (isBoss) { hitPoints *= 0.70f; }
                DamageSource desintegrationDmg = ModDamageTypes.of(level, ModDamageTypes.KQ_EXPLOSION, this.getSelf());;

                if (target instanceof LivingEntity LE && config.sneakyKilling
                        && (!LE.hasLineOfSight(this.getSelf()) || LE.distanceTo(self) > 28) && !isBoss) {
                    desintegrationDmg = ModDamageTypes.of(level, ModDamageTypes.KQ_EXPLOSION_SNEAK, this.getSelf());
                }

                if (target instanceof Player pl) {
                    if (!pl.isCreative()) {
                        if (playersHitkill) { pl.hurt(desintegrationDmg, pl.getMaxHealth()); }
                        else { pl.hurt(desintegrationDmg, hitPoints); }
                    }

                    if (!pl.isAlive()) {
                        ItemStack hand = new ItemStack(ModItems.HAND);

                        CompoundTag tag = hand.getOrCreateTag();
                        tag.putString("HandOwner",pl.getName().getString());
                        hand.getItem().verifyTagAfterLoad(tag);
                        tag.put("HandProfile", NbtUtils.writeGameProfile(new CompoundTag(), pl.getGameProfile()));

                        hand.setTag(tag);
                        pl.spawnAtLocation(hand);
                    }

                } else {
                    if ((mobsHitkill && !isBoss && target instanceof LivingEntity LE)) { LE.hurt(desintegrationDmg, LE.getMaxHealth());}
                    else if ((target instanceof CloneEntity CE && playersHitkill)) { CE.hurt(desintegrationDmg, CE.getMaxHealth());}
                    else {target.hurt(desintegrationDmg, hitPoints);}

                    if (!target.isAlive() && target instanceof D4CCloneEntity pl && pl.getDisguiseProfile() != null) {
                        ItemStack hand = new ItemStack(ModItems.HAND);

                        CompoundTag tag = hand.getOrCreateTag();
                        tag.putString("HandOwner",pl.getName().getString());
                        hand.getItem().verifyTagAfterLoad(tag);
                        tag.put("HandProfile", NbtUtils.writeGameProfile(new CompoundTag(), pl.getDisguiseProfile()));

                        hand.setTag(tag);
                        pl.spawnAtLocation(hand);
                    }
                }
            }

            if (target instanceof BombPlantedEnderpearl) {
                if (self instanceof ServerPlayer SP) {

                    if (SP.level() == target.level() && !SP.isSleeping()) {

                        if (self.isPassenger()) {
                            SP.dismountTo(target.getX(), target.getY(), target.getZ());
                        } else {
                            SP.teleportTo(target.getX(), target.getY(), target.getZ());
                        }

                        self.resetFallDistance();
                        self.hurt(self.damageSources().fall(), 5.0F);
                        target.discard();
                    }
                }
            }

            if(target != null && !target.isRemoved() && !target.isAlive()
                    || (target instanceof Projectile)){
                if (!MainUtil.isBossMob(target)) {
                    if (target instanceof Projectile) {
                        target.discard();
                    }else {
                        S2CPacketUtil.shatterIce(target.getId());
                    }
                }
            }

            float hRange = 0.15f + (0.4f*bombSize);
            float vRange = 0.35f + (0.5f*bombSize);

            ExplosionUtil.explodeEffects(vPos, target != null ? target : self, getExplosionParticle(), new Vec3(hRange * rangeModifier, vRange * rangeModifier, hRange * rangeModifier),
                    4 + 13*bombSize);

            if (this.self instanceof ServerPlayer pl) {
                S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), getExplosionByteSound());
            }

        }

        this.detonateTimer = -1;
		this.syncBombStatus(BOMB_NONE);
        if (this.getActivePower() == DETONATE) { this.setPowerNone(); }
    	return true;
    }

    public boolean detonate() {
    	if (!this.isClient() && this.detonateTimer == -1 && getActivePower() != PowerIndex.POWER_1) {
            if (this.self instanceof ServerPlayer pl) {
                S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), DETONATE_NOISE);
            }

            this.detonateTimer = 0;
            if (this.getActivePower() == PowerIndex.NONE) {
                this.poseStand(OffsetIndex.GUARD);
                if (hasHandsOut()) {
                    refreshArms();
                    getStandUserSelf().roundabout$setStandAnimation(KillerQueenEntity.DETONATE);
                }else {
                    this.animateStand(KillerQueenEntity.DETONATE);
                }
                this.setActivePower(DETONATE);
            }
        }

    	return true;
    }

    public void samuraiUnlockTrigger() {
        if (getSelf() instanceof Player PE) {
            StandUser user = ((StandUser) PE);
            IPlayerEntity ipe = ((IPlayerEntity) PE);

            ipe.roundabout$setUnlockedBonusSkin(true);
            playSoundIfPossible(self.level(),null, self.getX(), self.getY(),
                    self.getZ(), ModSounds.UNLOCK_SKIN_EVENT, self.getSoundSource(), 2.0F, 1.0F);

            sendParticlesIfPossible(self.level(), ParticleTypes.SOUL_FIRE_FLAME, self.getX(),
                    self.getY() + self.getEyeHeight(), self.getZ(),
                    19, 0.3, 0.5, 0.3, 0.01);
            sendParticlesIfPossible(self.level(), ParticleTypes.CHERRY_LEAVES, self.getX(),
                    self.getY() + self.getEyeHeight(), self.getZ(),
                    15, 0.3, 0.5, 0.3, 0.02);

            user.roundabout$setStandSkin(KillerQueenEntity.SAMURAI);

            ((ServerPlayer) ipe).displayClientMessage(
                    Component.translatable("unlock_skin.roundabout.killer_queen.samurai"), true);
            user.roundabout$summonStand(self.level(), true, false);
        }
    }

    public void checkForSpiritUnlock(BlockPos bPos, Level level) {
        if (getSelf() instanceof Player PE) {
            StandUser user = ((StandUser) PE);
            IPlayerEntity ipe = ((IPlayerEntity) PE);


            if (!ipe.roundabout$getUnlockedBonusSkin()) {
                if (level.getBlockState(bPos).is(Blocks.SOUL_LANTERN)) {
                    ipe.roundabout$setUnlockedBonusSkin(true);
                    playSoundIfPossible(self.level(),null, self.getX(), self.getY(),
                            self.getZ(), ModSounds.UNLOCK_SKIN_EVENT, self.getSoundSource(), 2.0F, 1.0F);

                    sendParticlesIfPossible(self.level(), ParticleTypes.SOUL_FIRE_FLAME, self.getX(),
                            self.getY() + self.getEyeHeight(), self.getZ(),
                            19, 0.3, 0.5, 0.3, 0.01);
                    sendParticlesIfPossible(self.level(), ParticleTypes.SOUL, self.getX(),
                            self.getY() + self.getEyeHeight(), self.getZ(),
                            15, 0.3, 0.5, 0.3, 0.02);

                    user.roundabout$setStandSkin(KillerQueenEntity.SPIRIT);

                    ((ServerPlayer) ipe).displayClientMessage(
                            Component.translatable("unlock_skin.roundabout.killer_queen.samurai"), true);
                    user.roundabout$summonStand(self.level(), true, false);
                }
            }
        }
    }

    // charges resolutions:
    public boolean setPowerKick() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.SNEAK_ATTACK);
        this.poseStand(OffsetIndex.ATTACK);
        chargedFinal = Math.min(this.chargedFinal,getMaxKickTime());
        if (chargedFinal >= getMaxKickTime()){
            this.animateStand(KillerQueenEntity.HEAVY_STRIKE);
        } else {
            this.animateStand(KillerQueenEntity.KICK);
        }
        return true;
    }

    public boolean setPowerArrowThrow() {
        this.attackTimeDuring = 0;
        this.setActivePower(ITEM_THROW);
        this.poseStand(OffsetIndex.ATTACK);
        this.animateStand(KillerQueenEntity.ARROW_THROW);

        return true;
    }

    public boolean setPowerKickWindup() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.SNEAK_ATTACK_CHARGE);
        this.animateStand(KillerQueenEntity.KICK_CHARGE);
        this.poseStand(OffsetIndex.GUARD);
        return true;
    }

    public boolean setPowerBTDDayActivate() {
        this.attackTimeDuring = 0;
        this.setActivePower(BITES_THE_DUST_DAY);
        playSoundsIfNearby(BTD_DAY_WINDUP, 32, false);

        refreshArms();
        getStandUserSelf().roundabout$setStandAnimation(KillerQueenEntity.BTD_DETONATION);

        return true;
    }

    public boolean setPowerArrowCharge() {
        if (getStandEntity(self) != null) {
            ItemStack stack = getStandEntity(self).getHeldItem();

            if (
                    (stack.getItem() instanceof SniperAmmoItem)
                            || (stack.getItem() instanceof EnderpearlItem)
                            || stack.is(ModItems.KNIFE)

            ) {
                setPowerArrowThrow();
                return true;
            }
        }
        this.attackTimeDuring = 0;
        this.setActivePower(ITEM_CHARGE);
        this.animateStand(KillerQueenEntity.ARROW_CHARGE);
        poseStand(OffsetIndex.FOLLOW_NOLEAN);

        return true;
    }

    // Bites the dust stuff down here


    public void updateMaxBtdTicks(boolean dayMode) {
        int record = 0;
        if (dayMode) {
            dayBitedTheDustinit();

            if (!dayBitedTheDust.isEmpty()) {
                for (int v : dayBitedTheDust.values()) {
                    if (v > record) { record = v; }
                }
            }
        } else {
            bitedTheDustInit();

            if (!bitedTheDust.isEmpty()) {
                for (int v : bitedTheDust.values()) {
                    if (v > record) { record = v; }
                }
            }
        }

        syncBTDMaxTicks(record);
    }

    public int timeOfPlanting = 0;

    public void tryBitesTheDustPlant(StandEntity stand, AABB bb1, AABB bb2) {
        bb1 = bb1.inflate(0.8F);
        bb2 = bb2.inflate(0.8F);

        AABB $$2 = bb1.minmax(bb2);
        List<Entity> $$3 = stand.level().getEntities(stand, $$2);

        float distRecord = 3.0f;
        LivingEntity target = null;

        for (Entity ent : $$3) {
            float dist = ent.distanceTo(stand);
            if (canBitesTheDustPlant(ent) && (dist < distRecord)) {
                distRecord = dist;
                target = (LivingEntity)ent;
            }
        }

        if (target != null && stand instanceof KillerQueenEntity KQE) {
            KQE.setPlantedBitesTheDust(true);

            timeOfPlanting = (int)(self.level().getLevelData()).getDayTime();

            if ( self instanceof Player player
                    && ((IPlayerEntity) player).roundabout$getVoiceData() instanceof KiraPartFourVoice voice) {
                voice.playTertiaryBomb();
            }

            bitesTheDustPlantedEntity = target;
            ((StandUser)target).rdbt$SetBtdPlantedUser(this);
            saveCombatEntitiesSeconds(target.getPosition(1));
            btdTicks = 0;
            btdTicksMax = 0;


            this.syncBombStatus(BITES_THE_DUST);

            int cooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatActivationCooldown;

            if (!(onCooldown(PowerIndex.SKILL_EXTRA_2) && getCooldown(PowerIndex.SKILL_EXTRA_2).time > cooldown)) {
                this.setCooldown(PowerIndex.SKILL_EXTRA_2, cooldown);
            }
            if (!(onCooldown(PowerIndex.SKILL_EXTRA) && getCooldown(PowerIndex.SKILL_EXTRA).time > cooldown)) {
                this.setCooldown(PowerIndex.SKILL_EXTRA, cooldown);
            }

            this.setPowerNone();
            syncActivePower();
            if (self instanceof ServerPlayer pl) {
                //S2CPacketUtil.sendCancelSoundPacket(pl, this.self.getId(), BTD_NOISE);
                S2CPacketUtil.sendPlaySoundPacket(pl, this.self.getId(), BTD_PLANT);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersKillerQueen.BTD_ENTITY, bitesTheDustPlantedEntity.getId());
            }

        }
    }

    public void saveCombatEntitiesSeconds(Vec3 pos) {
        float range = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustRewindRange;
        combatSavedBTDinit();
        clearEntitiesSeconds();

        List<Entity> entities = MainUtil.genHitbox(this.self.level(),
                pos.x(), pos.y(), pos.z(), range, range, range);

        for (Entity ent : entities) {
            int id = ent.getId();
            if (ent instanceof StandEntity || !ent.isAlive() || ent.isRemoved()
                    || this.combatSavedBTD.containsKey(id)) { continue; }
            SavedSecond second = SavedSecond.saveEntitySecond(ent);

            this.combatSavedBTD.putIfAbsent(ent.getId(), second);
        }
    }

    public HashSet<Entity> getDayEntities(Vec3 pos) {
        float range = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustRewindRange;
        combatSavedBTDinit();
        clearEntitiesSeconds();

        List<Entity> entities = MainUtil.genHitbox(this.self.level(),
                pos.x(), pos.y(), pos.z(), range, range, range);
        HashSet<Entity> approved = new HashSet<>();
        HashSet<Integer> players = new HashSet<>();

        for (Entity ent : entities) {
            int id = ent.getId();
            if (ent instanceof StandEntity || !ent.isAlive() || ent.isRemoved()
                    || approved.contains(id)) { continue; }

            if (ent instanceof Player) {
                players.add(ent.getId());
            }

            approved.add(ent);
        }

        if (ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustDayGlobalRewind) {
            ServerLevel serverWorld = ((ServerLevel) this.self.level());
            for (int j = 0; j < serverWorld.players().size(); ++j) {
                ServerPlayer serverPlayerEntity = ((ServerLevel) this.self.level()).players().get(j);

                if (((ServerLevel) serverPlayerEntity.level()) != serverWorld) { continue; }

                if (!players.contains(serverPlayerEntity.getId())) {
                    approved.add(serverPlayerEntity);
                }
            }
        }

        return approved;
    }

    public void clearEntitiesSeconds() {
        combatSavedBTDinit();
        this.combatSavedBTD.clear();
    }

    public int getMaxBitesTheDustDetonations() {
        return ClientNetworking.getAppropriateConfig().killerQueenSettings.maximunBiteTheDustCombatActivations;
    }

    public int combatActivations = 0;

    public void bitesTheDustCombatActivateSafe() {
        if (!onCooldown(PowerIndex.SKILL_EXTRA_2)) {
            bitesTheDustCombatActivate();
        }
    }

    public boolean bitesTheDustCombatActivate() {
        if (!canBitesTheDustCombat() || !inBitesTheDustMode()) { return false; }

        if (this.isClient()) {
            btdTicks = 0;
            return true;
        }

        if (disabledBTDTicks < 0) { return false; }

        if (combatActivations < getMaxBitesTheDustDetonations() || getMaxBitesTheDustDetonations() == 0)  {
            combatActivations++;
            if (self instanceof ServerPlayer PL) {
                S2CPacketUtil.sendIntPowerDataPacket(PL, BTD_ACTIVATIONS, combatActivations);
            }
        }else {return false;}

        int btdCombatActivationCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatActivationCooldown;
        int btdCombatExtraCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatCooldownBonus;

        int btdDayCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatActivationCooldown;

        this.setCooldown(PowerIndex.SKILL_EXTRA_2, btdCombatActivationCooldown + btdCombatExtraCooldown * combatActivations);
        this.setCooldown(PowerIndex.SKILL_EXTRA, btdDayCooldown);

        combatSavedBTDinit();

        Entity target = bitesTheDustPlantedEntity;

        if (target == null || target.isRemoved()) {
            btdDefuseServer();
            return false;
        }

        detectWhoBitedTheDust(target, false);

        if (!bitedTheDust.isEmpty()) {
            if ( self instanceof Player player
                    && ((IPlayerEntity) player).roundabout$getVoiceData() instanceof KiraPartFourVoice voice) {
                voice.playBtdActivation();
            }
        }

        int rewind = btdTicks;

        btdTicks = 0;

        if (!combatSavedBTD.isEmpty()) {
            int mandomRewindCooldown = ClientNetworking.getAppropriateConfig().mandomSettings.timeRewindCooldownv2;

            for (int id : this.combatSavedBTD.keySet()) {
                Entity ent = this.self.level().getEntity(id);
                if (ent != null && MainUtil.canRewindInTime(ent, this.self)) {
                    if (ent instanceof PurpleSmokeEntity PSE) {
                        PSE.timeRewindInteraction(rewind);
                    }

                    SavedSecond second = combatSavedBTD.get(id);

                    if (second != null) {
                        Vector3f posPacket = new Vector3f(
                                (float) second.position.x,
                                (float) second.position.y,
                                (float) second.position.z
                        );
                        second.loadTime(ent);

                        if (SavedSecond.canTeleportTo(ent.level(), second.position, ent)) {
                            packetNearby(posPacket, id);
                        }
                    }

                    if (ent instanceof LivingEntity LE && LE.isUsingItem()){ LE.stopUsingItem(); }

                    if (ent instanceof Mob mb && !MainUtil.isBossMob(mb)){
                        mb.getNavigation().stop();
                        if (!MainUtil.blockConfusionTicks(mb)) {
                            ((IMob) mb).roundabout$setConfusionTicks(7);
                        }
                    }

                    if (!ent.is(this.self) && ent instanceof LivingEntity LE){
                        StandUser user = ((StandUser)LE);
                        StandPowers powers = user.roundabout$getStandPowers();
                        if (powers instanceof PowersMandom PM && !(PM.onCooldown(PowerIndex.SKILL_2) && PM.getCooldown(PowerIndex.SKILL_2).time > mandomRewindCooldown)){
                            PM.setCooldown(PowerIndex.SKILL_2,mandomRewindCooldown);
                        } else if (powers instanceof PowersKillerQueen PKQ){
                            if (!(PKQ.onCooldown(PowerIndex.SKILL_EXTRA_2) && PKQ.getCooldown(PowerIndex.SKILL_EXTRA_2).time > (btdCombatActivationCooldown + (btdCombatExtraCooldown * PKQ.combatActivations)))) {
                                PKQ.setCooldown(PowerIndex.SKILL_EXTRA_2,(btdCombatActivationCooldown + (btdCombatExtraCooldown * PKQ.combatActivations)));
                            }
                            if (!(PKQ.onCooldown(PowerIndex.SKILL_EXTRA) && PKQ.getCooldown(PowerIndex.SKILL_EXTRA).time > btdDayCooldown)) {
                                PKQ.setCooldown(PowerIndex.SKILL_EXTRA, btdDayCooldown);
                            }

                            PKQ.translateBitesTheDustTime(btdTicks);
                        }
                    }

                    if (ent instanceof Player PL) {
                        S2CPacketUtil.sendPlaySoundPacket(PL, self.getId(), getBitesTheDustCombatByte());
                    }
                }
            }
            packetNearby2();
        }

        this.stopSoundsIfNearby(BTD_PLANT, 100, true);

        if (!target.isAlive()) {
            btdDefuseServer();
        }else {
            saveCombatEntitiesSeconds(target.getPosition(1));
        }

        return true;
    }

    public boolean bitesTheDustDayActivate() {
        if (!canExecuteMoveWithLevel(getBitesTheDustDayLevel()) || !canBitesTheDustDay()) { return false; }

        if (this.isClient()) {
            btdTicks = 0;
            return true;
        }

        Entity target = bitesTheDustPlantedEntity;

        if (target == null || target.isRemoved() || !target.isAlive()) {
            btdDefuseServer();
            return false;
        }

        dayBitedTheDustinit();
        convertBitedTheDustCombatToDay();
        detectWhoBitedTheDust(target, true);
        HashSet<Entity> list = getDayEntities(target.getPosition(1));

        btdTicks = 0;

        int btdCombatActivationCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatActivationCooldown;
        int btdCombatExtraCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatCooldownBonus;

        int btdDayCooldown = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatActivationCooldown +
                ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustDayCooldownBonus;


        this.setCooldown(PowerIndex.SKILL_EXTRA_2, btdCombatActivationCooldown + btdCombatExtraCooldown * combatActivations);
        this.setCooldown(PowerIndex.SKILL_EXTRA, btdDayCooldown);

        if (!list.isEmpty()) {
            if ( self instanceof Player player
                    && ((IPlayerEntity) player).roundabout$getVoiceData() instanceof KiraPartFourVoice voice) {
                voice.playBtdActivation();
            }

            int mandomRewindCooldown = ClientNetworking.getAppropriateConfig().mandomSettings.timeRewindCooldownv2;

            for (Entity ent : list) {
                if (ent != null && MainUtil.canRewindInTime(ent, this.self)) {

                    SavedSecond second = ((IEntityAndData)ent).roundabout$getInitialDaySec();

                    if (second != null) {
                        Vector3f posPacket = new Vector3f(
                                (float) second.position.x,
                                (float) second.position.y,
                                (float) second.position.z
                        );
                        second.loadTime(ent);

                        if (SavedSecond.canTeleportTo(ent.level(), second.position, ent)) {
                            packetNearby(posPacket, ent.getId());
                        }
                    }

                    if (ent instanceof LivingEntity LE && LE.isUsingItem()){ LE.stopUsingItem(); }

                    if (ent instanceof Mob mb && !MainUtil.isBossMob(mb)){
                        mb.getNavigation().stop();
                        if (!MainUtil.blockConfusionTicks(mb)) {
                            ((IMob) mb).roundabout$setConfusionTicks(10);
                        }
                    }

                    if (!ent.is(this.self) && ent instanceof LivingEntity LE){
                        StandUser user = ((StandUser)LE);
                        StandPowers powers = user.roundabout$getStandPowers();
                        if (powers instanceof PowersMandom PM && !(PM.onCooldown(PowerIndex.SKILL_2) && PM.getCooldown(PowerIndex.SKILL_2).time > mandomRewindCooldown)){
                            PM.setCooldown(PowerIndex.SKILL_2,mandomRewindCooldown);
                        } else if (powers instanceof PowersKillerQueen PKQ){
                            if (!(PKQ.onCooldown(PowerIndex.SKILL_EXTRA_2) && PKQ.getCooldown(PowerIndex.SKILL_EXTRA_2).time > (btdCombatActivationCooldown + (btdCombatExtraCooldown * PKQ.combatActivations)))) {
                                PKQ.setCooldown(PowerIndex.SKILL_EXTRA_2,(btdCombatActivationCooldown + (btdCombatExtraCooldown * PKQ.combatActivations)));
                            }
                            if (!(PKQ.onCooldown(PowerIndex.SKILL_EXTRA) && PKQ.getCooldown(PowerIndex.SKILL_EXTRA).time > btdDayCooldown)) {
                                PKQ.setCooldown(PowerIndex.SKILL_EXTRA, btdDayCooldown);
                            }
                            PKQ.translateBitesTheDustTime(btdTicks);
                        }
                    }

                    if (ent instanceof ServerPlayer SP) {
                        packetDayMode(SP);
                        S2CPacketUtil.sendPlaySoundPacket(SP, this.self.getId(), getBitesTheDustDayByte());
                    }
                }
            }

        }

        long dayTime = ((ServerLevel) this.self.level()).getDayTime();
        long targetDayTime = dayTime - (dayTime % 24000);

        if (ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustDayModeAffectGlobalTime) {
            ((ServerLevel) this.self.level()).setDayTime(targetDayTime);
        }

        this.stopSoundsIfNearby(BTD_PLANT, 100, true);

        syncBombStatus(BITES_THE_DUST_BIGGER);

        return true;
    }

    public int disabledBTDTicks = 0;

    public void translateBitesTheDustTime(int otherBitesTheDust) {
        if (currentBombStatus == BITES_THE_DUST) {

            int difference = btdTicks - otherBitesTheDust;
            if (difference >= 0) {
                btdTicks = difference;
            }else {
                btdDefuseServer();
                btdTicks = -1;
            }

            if (self instanceof ServerPlayer PL) {
                S2CPacketUtil.sendIntPowerDataPacket(PL, BTD_TICKS_DESACTIVATED, btdTicks + disabledBTDTicks);
            }
        }
    }

    public void mandomInteraction() {
        if (inBitesTheDustMode()) {
            int difference = btdTicks - 120 + disabledBTDTicks;
            if (difference >= 0) {
                btdTicks = difference;
            }else {
                btdTicks = -1;
                btdDefuseServer();
            }
            if (self instanceof ServerPlayer PL) {
                S2CPacketUtil.sendIntPowerDataPacket(PL, BTD_TICKS_DESACTIVATED, btdTicks + disabledBTDTicks);
            }
        }
    }

    public void convertBitedTheDustCombatToDay() {
        bitedTheDustInit();
        dayBitedTheDustinit();
        int dayTime = ((int)this.self.level().getDayTime()) % 24000;
        if (!bitedTheDust.isEmpty()) {
            for (int id : bitedTheDust.keySet()) {
                int convert = this.btdTicks - bitedTheDust.get(id);
                int conversionResult = dayTime + convert;
                dayBitedTheDust.put(id, conversionResult);
            }
            bitedTheDust.clear();
        }
    }


    public void detectWhoBitedTheDust(Entity target, boolean dayMode) {
        Vec3 pos = target.getPosition(1);

        List<Entity> entities = MainUtil.genHitbox(target.level(),
                pos.x(), pos.y(), pos.z(), btdRange, btdRange, btdRange);

        for (Entity ent : entities) {
            if (ent instanceof Mob || ent instanceof Player) {
                LivingEntity LE = (LivingEntity) ent;
                if (LE.isAlive() && !LE.isRemoved() && LE != target
                        && !(LE instanceof StandEntity) && LE != this.getSelf() && LE.hasLineOfSight(target)) {

                    int id = LE.getId();
                    if (dayMode) {
                        int dayTime = ((int)this.self.level().getDayTime()) % 24000;
                        dayBitedTheDustinit();
                        if (dayBitedTheDust.containsKey(id)) {
                            dayBitedTheDust.replace(id, dayTime);
                        } else {
                            dayBitedTheDust.put(id, dayTime);
                        }
                    }else{
                        bitedTheDustInit();
                        if (bitedTheDust.containsKey(id)) {
                            bitedTheDust.replace(id, this.btdTicks);
                        } else {
                            bitedTheDust.put(id, this.btdTicks);
                        }
                    }

                    updateMaxBtdTicks(dayMode);
                }
            }
        }
    }





    public boolean inBitesTheDustMode() {
        return this.currentBombStatus == BITES_THE_DUST || this.currentBombStatus == BITES_THE_DUST_BIGGER;
    }


    // bites the dust guarding system
    private final float maximunBtdShieldPoints = getNormalMaxGuardPoints() + 2.5f;
    public float btdShieldPoints = maximunBtdShieldPoints;
    public int btdShieldRegenTicks = 0;
    public boolean btdShieldBroken = false;
    public int btdShieldCooldown = 0;

    public void btdGuardDamage(float amount) {
        if (btdShieldCooldown > 0) { return; }
        bitesTheDustPlantedEntity.level().playSound(null,bitesTheDustPlantedEntity.blockPosition(),SoundEvents.SHIELD_BLOCK,SoundSource.NEUTRAL,1F,1F);
        bitesTheDustCombatActivateSafe();
        float finalValue = btdShieldPoints - amount;
        if (finalValue <= 0) {
            btdShieldPoints = 0;
            btdShieldRegenTicks = 20;
            btdShieldBroken = true;
        }else {
            btdShieldCooldown = 10;
            btdShieldPoints = finalValue;
            btdShieldRegenTicks = 16;
        }
    }

    public void tickBtdGuard() {

        if (btdShieldPoints < maximunBtdShieldPoints) {
            if (btdShieldBroken) {
                btdShieldPoints += (maximunBtdShieldPoints / 100f);
                if (btdShieldPoints > maximunBtdShieldPoints) {
                    btdShieldPoints = maximunBtdShieldPoints;
                    btdShieldBroken = false;
                }
            }else {
                if (btdShieldRegenTicks <= 0) {
                    btdShieldPoints += (maximunBtdShieldPoints / 220f);
                    if (btdShieldPoints > maximunBtdShieldPoints) { btdShieldPoints = maximunBtdShieldPoints; }
                }else {
                    btdShieldRegenTicks--;
                }
            }
        }

        if (btdShieldCooldown > 0) {
            btdShieldCooldown--;
        }
    }

    public boolean catBtdShield() { return !btdShieldBroken && btdShieldPoints > 0;}
}
