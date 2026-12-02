package net.hydra.jojomod.stand.powers;
import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IAbstractArrowAccess;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.KeyboardPilotInput;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.projectile.*;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.entity.stand.ManhattanTransferEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.SnowGolem;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.phys.*;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.entity.stand.StandEntity;
import java.util.Arrays;
import java.util.List;
import static net.hydra.jojomod.event.index.SoundIndex.MANHATTAN_RAIN;

public class PowersManhattanTransfer extends NewDashPreset {

    public PowersManhattanTransfer(LivingEntity self) {
        super(self);
    }
    public static final byte
            MANHATTAN_DODGE = 82,
            DEFLECT_PROJECTILE = 83,

         UNLOADED_HATTAN =84,
         LOADED_HATTAN =85,
         LOAD_CHECK = 86,
        INPUT_C2S_SYNC = 87,
        INPUT_C2S_SYNC_TWO = 88,
        CURSOR_HATTAN_BOOLEAN =89,
        TRUE_HATTAN = 90,
        FALSE_HATTAN = 91;

    private byte currentHattanStatus = UNLOADED_HATTAN;
    private byte currentHattanStatusCursor = FALSE_HATTAN;

    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower) {
            case PowersManhattanTransfer.LOAD_CHECK-> {
                this.currentHattanStatus = (byte)data;
            }
            case PowersManhattanTransfer.CURSOR_HATTAN_BOOLEAN -> {
                this.currentHattanStatusCursor = (byte)data;
            }
        }
        super.updatePowerInt(activePower,data);
    }

    public void syncHattanStatus(byte status) {
        this.currentHattanStatus = status;
        this.updatePowerInt(PowersManhattanTransfer.LOAD_CHECK, status);
        if(this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersManhattanTransfer.LOAD_CHECK, status);
        }
    }

    public void syncHattanStatusCursor(byte status) {
        this.currentHattanStatusCursor = status;
        this.updatePowerInt(PowersManhattanTransfer.CURSOR_HATTAN_BOOLEAN, status);
        if(this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowersManhattanTransfer.CURSOR_HATTAN_BOOLEAN, status);
        }
    }

    public void syncHattanInput(byte status) {
      //  this.currentHattanStatus = status;
        this.updatePowerInt(PowersManhattanTransfer.INPUT_C2S_SYNC, status);
        if(this.getSelf() instanceof Player) {
            tryIntPower(PowersManhattanTransfer.INPUT_C2S_SYNC, true, status);
            tryIntPowerPacket(PowersManhattanTransfer.INPUT_C2S_SYNC, status);
        }
    }
    public void syncHattanDirection(byte status) {
        //  this.currentHattanStatus = status;
        this.updatePowerInt(PowersManhattanTransfer.INPUT_C2S_SYNC_TWO, status);
        if(this.getSelf() instanceof Player) {
            tryIntPower(PowersManhattanTransfer.INPUT_C2S_SYNC_TWO, true, status);
            tryIntPowerPacket(PowersManhattanTransfer.INPUT_C2S_SYNC_TWO, status);
        }
    }

    public boolean isLoaded(){
        if(!this.isClient()) {
            this.currentHattanStatus = LOADED_HATTAN;

            this.syncHattanStatus(LOADED_HATTAN);
        }
        return  true;
    }

    public boolean isNotLoaded(){
        if(!this.isClient()) {
            this.currentHattanStatus = UNLOADED_HATTAN;
            this.syncHattanStatus(UNLOADED_HATTAN);
        }
        return  true;
    }

    public boolean isStandEnabled() {
        return ClientNetworking.getAppropriateConfig().manhattanTransferSettings.enableManhattanTransfer;
    }
    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersManhattanTransfer(entity);
    }
    @Override
    public void onStandSummon(boolean desummon) {
        if(desummon){
            switchCursorModeClient();
            if(visionModeClient){
                switchVisionClient();
            }
            if(this.getStandEntity(this.getSelf()) instanceof ManhattanTransferEntity ME){
                ME.isDesummoning = true;
            }
            if(cursorMode) {
                this.tryPower(PowerIndex.POWER_2_SNEAK, true);
                tryPowerPacket(PowerIndex.POWER_2_SNEAK);
                this.setCooldown(PowerIndex.SKILL_2_SNEAK, 15);
            }
        }
        super.onStandSummon(desummon);
    }
   @Override
    public StandEntity getNewStandEntity() {
            if (((StandUser) this.getSelf()).roundabout$getStandSkin() == ManhattanTransferEntity.POLLINATION_SKIN) {
                return ModEntities.POLLINATION_TRANSFER.create(this.getSelf().level());
            } else if (((StandUser) this.getSelf()).roundabout$getStandSkin() == ManhattanTransferEntity.BLAZE_TRANSFER_SKIN){
                return ModEntities.BLAZE_TRANSFER.create(this.getSelf().level());
            }
            return ModEntities.MANHATTAN_TRANSFER.create(this.getSelf().level());
    }
    public Component getPosName(byte posID){
        return Component.empty();
    }
    public List<Byte> getPosList(){
        List<Byte> $$1 = Lists.newArrayList();
        return $$1;
    }
    @Override
    public int getMaxPilotRange() {
        return ClientNetworking.getAppropriateConfig().manhattanTransferSettings.manhattanTransferMaxRange;
    }
    public int configSpeed(){
        return ClientNetworking.getAppropriateConfig().manhattanTransferSettings.getAutoSpeed;
    }
    @Override
    public void powerActivate(PowerContext context) {
        /**Making dash usable on both key presses*/
        switch (context) {
            case SKILL_1_NORMAL, SKILL_1_CROUCH-> {
                    switchShooting();
            }
            case SKILL_2_NORMAL -> {
                if(!cursorMode || cursorMode && currentHattanStatus == LOADED_HATTAN) {
                    if (!onCooldown(PowerIndex.SKILL_2) && !isAttackIneptVisually(PowerIndex.SKILL_2, 2)) {
                        toggleControlModeClient();
                    }
                }
            }
            case SKILL_2_CROUCH -> {
                if(!isPiloting()) {
                    if (!onCooldown(PowerIndex.SKILL_2_SNEAK) && !isAttackIneptVisually(PowerIndex.SKILL_2_SNEAK, 2)) {
                        switchCursorModeClient();
                    }
                } else {
                    toggleControlModeClient();
                }
            }
            case SKILL_3_NORMAL, SKILL_3_CROUCH -> {
                if(!isPiloting()) {
                    dash();
                }
                else{
                    if (this.currentHattanStatus != LOADED_HATTAN){
                        manhattanDodge();
                    }
                }
            }
            case SKILL_4_NORMAL, SKILL_4_CROUCH -> {
                switchVisionClient();
            }
        }
    }
    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move) {
            case PowerIndex.POWER_1 -> {
                return switchShootingOther();
            }
            case PowerIndex.POWER_4 -> {
                switchVision();
            }
            case PowerIndex.POWER_2_SNEAK -> {
                switchControlMode();
            }
        }
            return super.setPowerOther(move, lastMove);
    }
    @Override
    public boolean tryIntPower(int move, boolean forced, int value){
        switch (move) {
            case PowersManhattanTransfer.INPUT_C2S_SYNC -> {
                StandEntity stand = this.getStandEntity(self);
                if(stand != null && stand instanceof ManhattanTransferEntity ME){
                    if(!ME.level().isClientSide()){
                        ME.setKeyPress((byte) value);
                    }
                }
            }
            case PowersManhattanTransfer.INPUT_C2S_SYNC_TWO -> {
                StandEntity stand = this.getStandEntity(self);
                if(stand != null && stand instanceof ManhattanTransferEntity ME){
                    if(!ME.level().isClientSide()){
                        ME.setFloatingDirection((byte) value);
                    }
                }
            }
        }
        return super.tryIntPower(move, forced, value);
    }
    @Override
    /**The stand is named on the disc so we just use that*/
    public Component getStandName(){
        ItemStack disc = ((StandUser)this.getSelf()).roundabout$getStandDisc();
        if (!disc.isEmpty() && disc.getItem() instanceof StandDiscItem SDI){
            return Component.translatable(SDI.getDescriptionId() + ".desc.short");
        }
        return Component.empty();
    }

    public void switchShooting(){
            this.tryPower(PowerIndex.POWER_1, true);
            tryPowerPacket(PowerIndex.POWER_1);
    }

    public boolean switchShootingOther(){
        if (!isClient() && this.self instanceof Player PE) {
            getStandUserSelf().roundabout$setUniqueStandModeToggle(!switchShootingMode());
        }
        return true;
    }

    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        if(slot == 3 && (this.currentHattanStatus == LOADED_HATTAN || this.cursorMode)  && isPiloting()){
            return  true;
        }
        if(slot == 2 && !isPiloting() && !isHoldingSneak() && cursorMode && currentHattanStatus != LOADED_HATTAN){
            return  true;
        }
        return super.isAttackIneptVisually(activeP, slot);
    }

    @Override
    public boolean tryPower(int move, boolean forced) {
        switch (move) {
            case PowersManhattanTransfer.MANHATTAN_DODGE -> {
                    this.setXtraSpdTick(10);
                playSoundIfPossible(this.getStandEntity(this.getSelf()).level(),null, this.getSelf().blockPosition(), ModSounds.VAMPIRE_DASH_EVENT, SoundSource.PLAYERS, 0.8F, 2F);

                    if (this.getStandEntity(this.getSelf()) != null && this.getStandEntity(this.getSelf()) instanceof ManhattanTransferEntity ME) {
                        if (!ME.level().isClientSide()) {
                            sendParticlesIfPossible(self.level(),ModParticles.AIR_CRACKLE,
                                    ME.getX(), ME.getY(), ME.getZ(),
                                    0, 0, 0, 0, 0);
                        }
                    }
            }
            case PowersManhattanTransfer.DEFLECT_PROJECTILE -> {
                if(this.getStandEntity(this.getSelf()) != null && this.getStandEntity(this.getSelf()) instanceof  ManhattanTransferEntity ME){
                    ME.shootHattan();
                    ME.setHeldItemManhattan(ItemStack.EMPTY);
                    ME.hasItem = false;
                }
            }
        }
        return super.tryPower(move, forced);
    }

    public void manhattanDodge() {
        if (!onCooldown(PowerIndex.SKILL_3) && !isAttackIneptVisually(PowersManhattanTransfer.MANHATTAN_DODGE,3)) {
            tryPower(PowersManhattanTransfer.MANHATTAN_DODGE);
            tryPowerPacket(PowersManhattanTransfer.MANHATTAN_DODGE);
            if (isClient()) {

                this.self.playSound(ModSounds.VAMPIRE_DASH_EVENT, 100F, 1.2F);
            }
            this.setCooldown(PowerIndex.SKILL_3, ClientNetworking.getAppropriateConfig().manhattanTransferSettings.manhattanDashCooldown);
        }
    }
    public void switchVisionClient(){
        if (!onCooldown(PowerIndex.SKILL_4) && !isAttackIneptVisually(PowerIndex.SKILL_4,3)) {
            this.tryPower(PowerIndex.POWER_4, true);
            tryPowerPacket(PowerIndex.POWER_4);
            if (isClient() && visionModeClient) {
                this.self.playSound(ModSounds.MANHATTAN_VISION_EVENT, 150F, 0.9F);
            }
            this.setCooldown(PowerIndex.SKILL_4, 15);
        }
    }
    public void switchCursorModeClient(){
        if (!onCooldown(PowerIndex.SKILL_2_SNEAK) && !isAttackIneptVisually(PowerIndex.SKILL_2_SNEAK,2)) {
            this.tryPower(PowerIndex.POWER_2_SNEAK, true);
            tryPowerPacket(PowerIndex.POWER_2_SNEAK);
            this.setCooldown(PowerIndex.SKILL_2_SNEAK, 15);
        }
    }
    @Override
    public void updateIntMove(int in) {
        super.updateIntMove(in);
    }
    public boolean visionModeClient = false;
    public void switchVision(){
        if (isClient() && this.self instanceof Player PE) {

            if (!visionModeClient) {
                visionModeClient = true;
                PE.displayClientMessage(Component.translatable("text.roundabout.manhattan_transfer.wind_vision").withStyle(ChatFormatting.DARK_GREEN), true);
            }
            else{
                visionModeClient = false;
                if(this.getStandEntity(self) != null && this.getStandEntity(self).forceDespawnSet) {
                    PE.displayClientMessage(Component.translatable("text.roundabout.manhattan_transfer.wind_vision_off").withStyle(ChatFormatting.DARK_AQUA), true);
                }
            }
        }
    }
    public boolean cursorMode = false;
    public void switchControlMode(){
        if (this.self instanceof Player PE) {
            if (!cursorMode) {
                cursorMode = true;
            }
            else{
                cursorMode = false;
            }
        }
    }
    @Override
    public void pilotInputAttack(){
        LivingEntity ent = getPilotingStand();
        if (ent != null) {
            tryPower(PowersManhattanTransfer.DEFLECT_PROJECTILE, true);
            tryPowerPacket(PowersManhattanTransfer.DEFLECT_PROJECTILE);

        }
    }
    public boolean switchShootingMode(){
        return getStandUserSelf().roundabout$getUniqueStandModeToggle();
    }
    @Override
    public void setPiloting(int ID) {
        if (this.self instanceof Player PE) {
            IPlayerEntity ipe = ((IPlayerEntity) PE);
            Entity ent = this.self.level().getEntity(ID);
            if (ent != null && ent.is(this.getPilotingStand())) {
                poseStand(OffsetIndex.LOOSE);
                ipe.roundabout$setIsControlling(ID);
            } else {
                ipe.roundabout$setIsControlling(ID);
                poseStand(OffsetIndex.FLOAT);
            }
        }
    }
    private float flyingSpeed = 0.055F;
    private float walkingSpeed = 0.005F;
    public void toggleControlModeClient() {
        if (isPiloting()) {
            if (this.self instanceof Player PE) {
                IPlayerEntity ipe = ((IPlayerEntity) PE);
                ipe.roundabout$setIsControlling(0);
            }
            this.setSomeTicks(5);
            tryIntToServerPacket(PacketDataIndex.INT_UPDATE_PILOT, 0);
        } else {
            StandEntity entity = this.getStandEntity(this.self);
            int L = 0;
            if (entity != null) {
                L = entity.getId();
            }
            tryIntToServerPacket(PacketDataIndex.INT_UPDATE_PILOT, L);
        }
        this.setCooldown(PowerIndex.SKILL_2, 15);
    }
    @Override
    public boolean isPiloting() {
        if (this.getSelf() instanceof Player PE) {
            IPlayerEntity ipe = ((IPlayerEntity) PE);
            int zint = ipe.roundabout$getControlling();
            StandEntity sde = ((StandUser) PE).roundabout$getStand();
            if (sde != null && zint == sde.getId()) {
                return true;
            }
        }
        return false;
    }
    public boolean isActive() {
        return this.getStandEntity(this.getSelf()) != null;
    }

    public int XtraSpdTick = 0;

    public void setXtraSpdTick(int speedy){XtraSpdTick = speedy;}

    private double extraSpeedEmergencyHattan(){
        if(XtraSpdTick > 7){
            return  3.5F;
        }else if(XtraSpdTick > 4){
            return  3F;
        }
        else if(XtraSpdTick > 1){
            return  2.5F;
        } else{
            return  1F;
        }
    }

    public int visionTicks = -1;

    @Override
    public boolean canScope(){
        return isPiloting();
    }
    @Override
    public void tickPower() {
        super.tickPower();
        if (XtraSpdTick > 1) {
            XtraSpdTick--;
        }
        if (this.isClient()) {
            if (this.isPiloting()) {
                if (this.someTicks > 0) {
                    someTicks--;
                }
            } else {
                this.setSomeTicks(5);
            }
        }

        if(this.getStandEntity(self) == null){
            this.syncHattanStatusCursor(PowersManhattanTransfer.FALSE_HATTAN);
        }

        if(isPacketPlayer()) {

            Minecraft mc = Minecraft.getInstance();

            boolean holdingRightClick = mc.options.keyUse.isDown() && isPiloting();

            if (holdingRightClick) {
                scopeLevel = 1;
            } else {
                scopeLevel = 0;
            }

        }
        if (this.getStandEntity(this.getSelf()) instanceof ManhattanTransferEntity ME) {
            DimensionType t = ME.level().dimensionType();
            DimensionType T = this.self.level().dimensionType();

            ME.stopsManhattanAnimationsWhenAFKingCursor = this.currentHattanStatusCursor == TRUE_HATTAN;

            if (t != T) {
                ((StandUser)this.self).roundabout$setActive(false);
            }
            if (ME.isInRain()) {
                if (ME.DodgeRainTicks >= 1) {
                    ME.DodgeRainTicks--;
                } else {
                    ME.setDodgeRainTicks(440);
                    ((StandUser) ME).roundabout$getStandPowers().playSoundsIfNearby(SoundIndex.MANHATTAN_RAIN, 100, false);
                }
            } else {
                ME.setDodgeRainTicks(0);
                ((StandUser) ME).roundabout$getStandPowers().stopSoundsIfNearby(SoundIndex.ITEM_GROUP, 100, false);
            }

            if(!this.hasStandActive(self) || this.getStandEntity(self) == null || this.getStandEntity(self) != null && this.getStandEntity(self).forceDespawnSet){
                syncHattanStatusCursor(PowersManhattanTransfer.FALSE_HATTAN);
                currentHattanStatusCursor = PowersManhattanTransfer.FALSE_HATTAN;
                cursorMode = false;
            }

            if (!hasStandActive(this.getSelf())) {
                ME.hasItem = false;
                ME.hasItemTwo = false;
            } else {
                ME.isDesummoning = false;
            }

            if (this.isClient() || !this.isClient()) {
                if (!isPiloting() || cursorMode) {
                    if (this.currentHattanStatus == UNLOADED_HATTAN && this.currentHattanStatusCursor == FALSE_HATTAN) {
                        if(!ME.isInWater() && !ME.isInLava()) {
                            if (ME.isInRain()) {
                                ME.setDeltaMovement(ME.getHattanDirection().scale(0.010 * configSpeed() * extraSpeedEmergencyHattan()));
                            } else {
                                ME.setDeltaMovement(ME.getHattanDirection().scale(0.022 * configSpeed() * extraSpeedEmergencyHattan()));
                            }
                        } else {
                            ME.setDeltaMovement(ME.getHattanDirection().scale(0.0025 * configSpeed() * extraSpeedEmergencyHattan()));

                        }
                    } else {
                        this.getStandEntity(this.getSelf()).setDeltaMovement(Vec3.ZERO);
                    }
                }
            }

            if(ME.isInLava() || ME.isInWater()){
                ME.tickInWater--;
            } else {
                ME.tickInWater = 100;
            }

            if(ME.tickInWater < 1){
                ((StandUser)this.self).roundabout$setActive(false);
            }

            if(this.isClient()){
                if (this.isPiloting() || this.cursorMode){
                    ME.isHattanPilotMode = true;
                } else {
                    ME.isHattanPilotMode = false;
                }
            }

            if(!isPiloting()){
                if(ME.getKeyPress() != -1) {
                    ME.setKeyPress((byte) -1);
                }
            }
        }

        /*yoinked justice code to fix MT miscalculating distances :)*/
        if (this.self instanceof Player PL){
            int getPilotInt = ((IPlayerEntity) PL).roundabout$getControlling();
            Entity getPilotEntity = this.self.level().getEntity(getPilotInt);
            if (this.self.level().isClientSide() && isPacketPlayer()) {
                if (getPilotEntity instanceof LivingEntity le) {
                    if (le.isRemoved() || !le.isAlive() ||
                            MainUtil.cheapDistanceTo2(le.getX(), le.getZ(), PL.getX(), PL.getZ())
                                    > getMaxPilotRange()) {
                        IPlayerEntity ipe = ((IPlayerEntity) PL);
                        ipe.roundabout$setIsControlling(0);
                        tryIntToServerPacket(PacketDataIndex.INT_UPDATE_PILOT, 0);
                        ClientUtil.setCameraEntity(null);
                    } else {
                        StandEntity SE = getStandEntity(this.self);
                        if (SE != null && le.is(SE)) {
                            ClientUtil.setCameraEntity(le);
                        }
                    }
                } else {
                    ClientUtil.setCameraEntity(null);
                }
            }
        }
        if(this.getStandEntity(this.getSelf()) != null && this.getSelf() != null) {
            if (MainUtil.cheapDistanceTo2(this.getStandEntity(self).getX(), this.getStandEntity(self).getZ(), this.self.getX(), this.self.getZ()) > getMaxPilotRange()) {
                ((StandUser)this.self).roundabout$setActive(false);
            }
        }
        /*forceDespawnSet*/
        if (this.getStandEntity(this.getSelf()) != null) {
            if (this.getStandEntity(this.getSelf()).forceDespawnSet) {
                setPowerNone();
            }
        }
        if (this.getStandEntity(this.getSelf()) instanceof ManhattanTransferEntity ME) {
            if (ME.getHattanTarget() != 0 && !switchShootingMode()){
                if(securityTicks < 1 && this.targetHattan != null && ME.hasLineOfSight(this.targetHattan)) {
                        ME.shootHattan();
                        ME.setHeldItemManhattan(ItemStack.EMPTY);
                        ME.hasItem = false;
                } else {
                    securityTicks--;
                }
            } else if (ME.getHattanTarget() == 0){
                setSecurityTicks(2);
            }
            StandEntity SE = this.getStandEntity(this.getSelf());
        }

        if (visionTicks > -1){
            visionTicks--;
        }
        if (isPiloting() || visionModeClient){
            if (visionTicks < 10) {
                visionTicks++;
            }
        } else {
            if (visionTicks > -1) {
                visionTicks--;
            }
        }

        if(this.self != null && this.self.isUsingItem() && isPiloting()){
            this.self.stopUsingItem();
        }

        if (ClientNetworking.getAppropriateConfig().manhattanTransferSettings.windVisionUsesNightVision) {
            if ((isPiloting() || visionModeClient) && isActive()) {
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

        super.tickPower();
    }

    int securityTicks = 0;
    void setSecurityTicks(int st){securityTicks = st;}

    int someTicks = 5;
    void setSomeTicks(int ticks){someTicks = ticks;}

    public void synchToCamera(){
        if (isPiloting()) {
            LivingEntity ent = getPilotingStand();
            if (ent != null) {
                if(someTicks < 1){
                    ClientUtil.synchToCamera(ent);
                }
            }
        }
    }
    @Override
    public void updateUniqueMoves() {
        super.updateUniqueMoves();
    }
    public static final byte
            ANIME_SKIN = 1,
            MANGA_SKIN = 2,
            AERO_TRANSFER_SKIN = 3,
            JOLLY_SKIN = 4,
            BRAZIL_SKIN = 5,
            RADIOACTIVE_SKIN = 6,
            POLLINATION_SKIN = 7,
            UFO_TRANSFER_SKIN = 8,
            FLESHY_TRANSFER_SKIN = 9,
            BLAZE_TRANSFER = 10;
    @Override
    public List<Byte> getSkinList() {
        return Arrays.asList(
                ANIME_SKIN,
                MANGA_SKIN,
                AERO_TRANSFER_SKIN,
                JOLLY_SKIN,
                BRAZIL_SKIN,
                RADIOACTIVE_SKIN,
                POLLINATION_SKIN,
                UFO_TRANSFER_SKIN,
                FLESHY_TRANSFER_SKIN,
                BLAZE_TRANSFER
        );
    }
    public double dodgeBuff(){
        Options options = Minecraft.getInstance().options;
        if(this.isClient()) {
            if (!isPiloting() || isPiloting() && !(options.keyDown.isDown() || options.keyUp.isDown() || options.keyRight.isDown() || options.keyLeft.isDown())) {
                if(this.XtraSpdTick > 1) {
                    return 1.5;
                }
            }
        }
        return 1;
    }

    @Override
    public void pilotStandControls(KeyboardPilotInput kpi, LivingEntity entity) {
        int $$1 = 0;
        int $$13 = 0;

        if (entity instanceof ManhattanTransferEntity ME) {
            LivingEntity ent = getPilotingStand();
            IEntityAndData entityAndData = ((IEntityAndData) ent);
            if(this.isClient() && this.currentHattanStatus == UNLOADED_HATTAN && !cursorMode){
                entity.xxa = kpi.leftImpulse;
                entity.zza = kpi.forwardImpulse;
                Vec3 delta = entity.getDeltaMovement();
                if (kpi.shiftKeyDown) {
                    $$13--;
                }
                if (kpi.jumping) {
                    $$13++;
                }
                if (ent != null) {
                    if(!ME.isInWater() && !ME.isInLava()) {
                        Entity TE = MainUtil.getTargetEntity(ent, 300, 10);
                        if (TE != null && !(TE instanceof StandEntity && !TE.isAttackable()) && !TE.isInvisible()) {
                            if (ME.isInRain()) {
                                ME.autoMoveBoost = 1.25F;
                                if (kpi.leftImpulse == 0 && kpi.forwardImpulse == 0) {
                                    if ($$13 != 0) {
                                        entity.setDeltaMovement(ME.getHattanDirection().scale(0.05 * configSpeed() * extraSpeedEmergencyHattan() * 1.5 * dodgeBuff()));
                                    } else {
                                        entity.setDeltaMovement(ME.getHattanDirection().scale(0.05 * configSpeed() * extraSpeedEmergencyHattan() * dodgeBuff()));
                                    }
                                } else {
                                    if ($$13 != 0) {
                                        entity.setDeltaMovement(delta.x / 1.4, $$13 * flyingSpeed * 2.7F * extraSpeedEmergencyHattan(), delta.z / 1.4);
                                    } else {
                                        entity.setDeltaMovement(delta.x / 1.4, 0, delta.z / 1.4);
                                    }
                                }
                            } else {
                                ME.autoMoveBoost = 1F;
                                if (kpi.leftImpulse == 0 && kpi.forwardImpulse == 0) {
                                    if ($$13 != 0) {
                                        entity.setDeltaMovement(ME.getHattanDirection().scale(0.07 * configSpeed() * extraSpeedEmergencyHattan() * 1.5F * dodgeBuff()));
                                    } else {
                                        entity.setDeltaMovement(ME.getHattanDirection().scale(0.07 * configSpeed() * extraSpeedEmergencyHattan() * dodgeBuff()));
                                    }
                                } else {
                                    if ($$13 != 0) {
                                        entity.setDeltaMovement(delta.x / 1.1, $$13 * flyingSpeed * 3F * extraSpeedEmergencyHattan(), delta.z / 1.1);
                                    } else {
                                        entity.setDeltaMovement(delta.x / 1.1, 0, delta.z / 1.1);
                                    }
                                }
                            }
                        } else {
                            if (!ME.isInRain()) {
                                ME.autoMoveBoost = 1F;
                                if (kpi.leftImpulse == 0 && kpi.forwardImpulse == 0) {
                                    if ($$13 != 0) {
                                        entity.setDeltaMovement(ME.getHattanDirection().scale(0.022 * configSpeed() * extraSpeedEmergencyHattan() * 1.5F * dodgeBuff()));
                                    } else {
                                        entity.setDeltaMovement(ME.getHattanDirection().scale(0.022 * configSpeed() * extraSpeedEmergencyHattan() * dodgeBuff()));
                                    }
                                } else {
                                    if ($$13 != 0) {
                                        entity.setDeltaMovement(delta.x / 1.6, $$13 * flyingSpeed * 2.5F * extraSpeedEmergencyHattan(), delta.z / 1.6);
                                    } else {
                                        entity.setDeltaMovement(delta.x / 1.6, 0, delta.z / 1.6);
                                    }
                                }
                            } else {
                                ME.autoMoveBoost = 0.75F;
                                if (kpi.leftImpulse == 0 && kpi.forwardImpulse == 0) {
                                    if ($$13 != 0) {
                                        entity.setDeltaMovement(ME.getHattanDirection().scale(0.015 * configSpeed() * extraSpeedEmergencyHattan() * 1.5F * dodgeBuff()));
                                    } else {
                                        entity.setDeltaMovement(ME.getHattanDirection().scale(0.015 * configSpeed() * extraSpeedEmergencyHattan() * dodgeBuff()));
                                    }
                                } else {
                                    if ($$13 != 0) {
                                        entity.setDeltaMovement(delta.x / 2.2, $$13 * flyingSpeed * 2.2F * extraSpeedEmergencyHattan(), delta.z / 2.2);
                                    } else {
                                        entity.setDeltaMovement(delta.x / 2.2, 0, delta.z / 2.2);
                                    }
                                }
                            }
                        }
                    } else {
                        ME.autoMoveBoost = 0.75F;
                        if (kpi.leftImpulse == 0 && kpi.forwardImpulse == 0) {
                            if ($$13 != 0) {
                                entity.setDeltaMovement(ME.getHattanDirection().scale(0.0025 * configSpeed() * extraSpeedEmergencyHattan() * 1.5F * dodgeBuff()));
                            } else {
                                entity.setDeltaMovement(ME.getHattanDirection().scale(0.0025 * configSpeed() * extraSpeedEmergencyHattan() * dodgeBuff()));
                            }
                        } else {
                            if ($$13 != 0) {
                                entity.setDeltaMovement(delta.x * 0.025, $$13 * flyingSpeed * 0.5F * extraSpeedEmergencyHattan(), delta.z * 0.025);
                            } else {
                                entity.setDeltaMovement(delta.x * 0.025, 0, delta.z * 0.025);
                            }
                        }
                    }
                }
            }else {
                if(!cursorMode) {
                    entity.setDeltaMovement(Vec3.ZERO);
                    entity.xxa = 0;
                    entity.zza = 0;
                }
            }
        }
    }

    @Override
    public boolean highlightsEntity(Entity ent,Player player){
        IEntityAndData entityAndData = ((IEntityAndData) ent);
        if(!(ent instanceof  ManhattanTransferEntity)) {
            if (this.getStandEntity(this.getSelf()) instanceof ManhattanTransferEntity ME && !ME.isInWater() && !ME.isInLava()) {
                if (visionModeClient) {
                    if (this.getStandEntity(this.getSelf()) != null && ent != null && !(ent instanceof RoadRollerEntity) && ent instanceof LivingEntity && entityAndData.roundabout$getTrueInvisibilityManhattan() > 0) {
                        if (this.getStandEntity(this.getSelf()).hasLineOfSight(ent) || this.getSelf().hasLineOfSight(ent)) {
                            return true;
                        }
                    }
                }
                if (isPiloting()) {
                    if (this.getStandEntity(this.getSelf()) != null && ent != null && !(ent instanceof RoadRollerEntity) & ent instanceof LivingEntity && entityAndData.roundabout$getTrueInvisibilityManhattan() > 0) {
                        if (this.getStandEntity(this.getSelf()).hasLineOfSight(ent)) {
                            return true;
                        }
                    }
                }
                if (!this.switchShootingMode()) {
                    if (targetHattan != null && ent == targetHattan) {
                        if (this.isActive() && this.getStandEntity(this.getSelf()).hasLineOfSight(ent)) {
                            return true;
                        }
                    }
                }
            }
        }
        if (ent instanceof ManhattanTransferEntity MZ) {
            if (this.getSelf() == MZ.getUser()) {
                if (this.isHoldingSneak() && !isPiloting()) {
                    return true;
                }
            }
        }
        return false;
    }

    public LivingEntity targetHattan = null;

    @Override
    public int highlightsEntityColor(Entity ent, Player player){
        if (ent instanceof ManhattanTransferEntity ME) {
            if (this.getSelf() == ME.getUser()) {
                if (this.isHoldingSneak() && !isPiloting()) {
                    return 65425;
                }
            }
        }
        if(!this.switchShootingMode()) {
            if (targetHattan != null && ent == targetHattan) {
                if (this.isActive() && this.getStandEntity(this.getSelf()).hasLineOfSight(ent)) {
                    return 10747842;
                }
            }
        }
        return 5111688;
    }

    @Override
    public int getDisplayPowerInventoryScale() {
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == ManhattanTransferEntity.BLAZE_TRANSFER_SKIN){
            return 35;
        }
        return 45;
    }
    @Override
    public int getDisplayPowerInventoryYOffset() {
        return 22;
    }
    @Override
    public Component getSkinName(byte skinId) {
        return getSkinNameT(skinId);
    }
    public static Component getSkinNameT(byte skinId){
        if (skinId == ManhattanTransferEntity.ANIME_SKIN){
            return Component.translatable(  "skins.roundabout.manhattan_transfer.manhattan_part_6");
        } else if (skinId == ManhattanTransferEntity.MANGA_SKIN){
            return Component.translatable(  "skins.roundabout.manhattan_transfer.manhattan_manga_part_6");
        }else if (skinId == ManhattanTransferEntity.AERO_TRANSFER_SKIN) {
            return Component.translatable("skins.roundabout.manhattan_transfer.manhattan_aerosmith");
        }else if (skinId == ManhattanTransferEntity.JOLLY_SKIN){
                return Component.translatable(  "skins.roundabout.manhattan_transfer.manhattan_jolly");
        } else if (skinId == ManhattanTransferEntity.BRAZIL_SKIN){
            return Component.translatable(  "skins.roundabout.manhattan_transfer.brazilian_transfer");
        } else if (skinId == ManhattanTransferEntity.RADIOACTIVE_SKIN){
            return Component.translatable(  "skins.roundabout.manhattan_transfer.radioactive_transfer");
        } else if (skinId == ManhattanTransferEntity.POLLINATION_SKIN){
            return Component.translatable(  "skins.roundabout.manhattan_transfer.pollination_transfer");
        }else if (skinId == ManhattanTransferEntity.UFO_TRANSFER_SKIN){
            return Component.translatable(  "skins.roundabout.manhattan_transfer.ufotransfer");
        }else if (skinId == ManhattanTransferEntity.FLESHY_TRANSFER_SKIN){
            return Component.translatable(  "skins.roundabout.manhattan_transfer.fleshy_transfer");
        }else if(skinId == ManhattanTransferEntity.BLAZE_TRANSFER_SKIN){
            return Component.translatable(  "skins.roundabout.manhattan_transfer.blaze_transfer");
        }


        return Component.translatable(  "skins.roundabout.manhattan_transfer.manhattan_part_6");
    }
    @Override
    public boolean isSecondaryStand() {
        return true;
    }
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }
    @Override
    public SoundEvent getSoundFromByte(byte soundChoice){
        if (soundChoice == SoundIndex.SUMMON_SOUND) {
            return ModSounds.MANHATTAN_SUMMON_EVENT;
        } else if (soundChoice == MANHATTAN_RAIN) {
            return ModSounds.MANHATTAN_DODGING_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 80, 0, "ability.roundabout.manhattan_premise",
                "instruction.roundabout.passive", StandIcons.MT_PREMISE, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 99, 0, "ability.roundabout.manual_shooting",
                "instruction.roundabout.press_skill", StandIcons.MANUAL_SHOOTING_OFF, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 118, 0, "ability.roundabout.control_mode",
                "instruction.roundabout.press_skill", StandIcons.CONTROL_MODE_ON, 2, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 80, 0, "ability.roundabout.manhattan_dodge",
                "instruction.roundabout.press_skill",  StandIcons.MANHATTAN_DODGE, 3, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 99, 0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE, 3, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 118, 0, "ability.roundabout.cursor_following",
                "instruction.roundabout.press_skill_crouch", StandIcons.CURSOR_FOLLOWING_ON, 2, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 80, 0, "ability.roundabout.wind_reading",
                "instruction.roundabout.passive_manhattan",  StandIcons.WIND_READING, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 99, 0, "ability.roundabout.bonus_damage",
                "instruction.roundabout.passive",  StandIcons.MANHATTAN_DAMAGE_BOOST, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 118, 0, "ability.roundabout.manhattan_dodge",
                "instruction.roundabout.press_skill",  StandIcons.MANHATTAN_DODGE, 3, level, bypass));
        return $$1;
    }
    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        // code for advanced icons
        if (!switchShootingMode()) {
            setSkillIcon(context, x, y, 1, StandIcons.MANUAL_SHOOTING_ON, PowerIndex.NO_CD);
        }
        else
            setSkillIcon(context, x, y, 1, StandIcons.MANUAL_SHOOTING_OFF, PowerIndex.NO_CD);

        if((!isHoldingSneak() || isPiloting()) || currentHattanStatus == LOADED_HATTAN && cursorMode && !isHoldingSneak()) {
            if (isPiloting()) {
                setSkillIcon(context, x, y, 2, StandIcons.CONTROL_MODE_OFF, PowerIndex.SKILL_2);
            } else {
                setSkillIcon(context, x, y, 2, StandIcons.CONTROL_MODE_ON, PowerIndex.SKILL_2);
            }
        } else {
            if (!cursorMode) {
                setSkillIcon(context, x, y, 2, StandIcons.CURSOR_FOLLOWING_OFF, PowerIndex.SKILL_2_SNEAK);
            } else {
                setSkillIcon(context, x, y, 2, StandIcons.CURSOR_FOLLOWING_ON, PowerIndex.SKILL_2_SNEAK);
            }
        }

        if (visionModeClient) {
            setSkillIcon(context, x, y, 4, StandIcons.WIND_VISION_ON, PowerIndex.SKILL_4);
        }
        else
            setSkillIcon(context, x, y, 4, StandIcons.WIND_VISION_OFF, PowerIndex.SKILL_4);

        if(isPiloting()){
            setSkillIcon(context, x, y, 3, StandIcons.MANHATTAN_DODGE, PowerIndex.SKILL_3);
        }
        else{
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        }

        super.renderIcons(context, x, y);
    }
    @Override
    public void onActuallyHurt(DamageSource $$0, float $$1) {
        if ($$0.is(ModDamageTypes.STAND) || $$0.is(ModDamageTypes.STAND_RUSH) || $$0.is(ModDamageTypes.PENETRATING_STAND)) {
            if($$0.getEntity() != null) {
                if ($$0.getEntity().getPosition(1).distanceTo(this.getSelf().getPosition(1)) < 6.0) {
                    if (this.getSelf() instanceof Player P) {
                        if (this.getStandUserSelf().roundabout$getCombatMode()) {
                            playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, 1F, 1F);
                        }
                    }
                }
            }
        }
    }

    private int mobShootArrow = 80;
    private int ticksOnFireBlaze = this.self instanceof Blaze || this.self instanceof  Ghast ? 100 : 0;
    private int outTicks = 5;
    @Override
    public void tickMobAI(LivingEntity attackTarget){
        if(this.getStandEntity(this.self) != null) {
            if(attackTarget != null) {
                if ((MainUtil.cheapDistanceTo(this.self.getX(), this.self.getY(), this.self.getZ(), this.getStandEntity(this.self).getX(), this.getStandEntity(this.self).getY(), this.getStandEntity(this.self).getZ()) > 16 && MainUtil.cheapDistanceTo(attackTarget.getX(), attackTarget.getY(), attackTarget.getZ(), this.getStandEntity(this.self).getX(), this.getStandEntity(this.self).getY(), this.getStandEntity(this.self).getZ()) > 16)) {
                    ((StandUser) this.self).roundabout$setActive(false);
                } else {
                    if (mobShootArrow > 1) {
                        mobShootArrow--;
                    } else {
                        if (outTicks > 1) {
                            if (targetHattan != null && this.getStandEntity(this.getSelf()).hasLineOfSight(targetHattan)) {
                                outTicks--;
                            }
                        } else {
                            if (targetHattan != null) {
                                if (this.getStandEntity(this.getSelf()) instanceof ManhattanTransferEntity ME) {
                                    if (ME.hasLineOfSight(this.targetHattan)) {
                                        if (this.getSelf() instanceof SnowGolem) {
                                            Snowball $$7 = new Snowball(ME.getUser().level(), ME.getUser());
                                            $$7.setOwner(this.getSelf());
                                            $$7.setPos(ME.getX(), ME.getY() - 0.15, ME.getZ());
                                            $$7.setItem($$7.getItem());
                                            PowerTypes.copyPlaneOfExisting(self,$$7);
                                            $$7.shootFromRotation(ME, ME.shootRotationXHattan, ME.shootRotationYHattan, -3.0F, 2F, 0.0F);
                                            ME.level().addFreshEntity($$7);
                                            ME.hattanDeflected = $$7;
                                        } else if (this.getSelf() instanceof Llama ll) {
                                            LlamaSpit $$7 = new LlamaSpit(ll.level(), ll);
                                            $$7.setOwner(this.getSelf());
                                            $$7.setPos(ME.getX(), ME.getY() - 0.15, ME.getZ());
                                            PowerTypes.copyPlaneOfExisting(self,$$7);
                                            $$7.shootFromRotation(ME, ME.shootRotationXHattan, ME.shootRotationYHattan, -3.0F, 2F, 0.0F);
                                            ME.level().addFreshEntity($$7);
                                            ME.hattanDeflected = $$7;
                                        } else if (this.getSelf() instanceof Chicken) {
                                            ThrownEgg $$7 = new ThrownEgg(ME.getUser().level(), ME.getUser());
                                            $$7.setOwner(this.getSelf());
                                            $$7.setPos(ME.getX(), ME.getY() - 0.15, ME.getZ());
                                            PowerTypes.copyPlaneOfExisting(self,$$7);
                                            $$7.shootFromRotation(ME, ME.shootRotationXHattan, ME.shootRotationYHattan, -3.0F, 2F, 0.0F);
                                            ME.level().addFreshEntity($$7);
                                            ME.hattanDeflected = $$7;
                                        } else if (this.getSelf() instanceof Witch wh) {
                                            Potion $$7 = Potions.HARMING;
                                            ThrownPotion $$8 = new ThrownPotion(ME.getUser().level(), ME.getUser());
                                            $$8.setItem(PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), $$7));
                                            $$8.setXRot($$8.getXRot() - -20.0F);
                                            $$8.setPos(ME.getX(), ME.getY() - 0.15, ME.getZ());
                                            $$8.shootFromRotation(ME, ME.shootRotationXHattan, ME.shootRotationYHattan, -3.0F, 0.75F, 0.0F);
                                            ME.level().addFreshEntity($$8);
                                        } else {
                                            Arrow $$11 = new Arrow(this.getSelf().level(), ME.getX(), ME.getY(), ME.getZ());
                                            $$11.setOwner(this.getSelf());
                                            $$11.setPos(ME.getX(), ME.getY() - 0.15, ME.getZ());
                                            $$11.shootFromRotation(ME, ME.shootRotationXHattan, ME.shootRotationYHattan, 0.0F, 2.5F, 0.0F);
                                            $$11.pickup = AbstractArrow.Pickup.DISALLOWED;
                                            PowerTypes.copyPlaneOfExisting(self,$$11);
                                            ME.level().addFreshEntity($$11);
                                            ME.hattanDeflected = $$11;
                                            $$11.setRemainingFireTicks(ticksOnFireBlaze);
                                            powerUpMobArrow($$11);
                                        }
                                        ME.powerUpProjectile();
                                        playSoundIfPossible(ME.level(),null,ME.blockPosition(), ModSounds.BULLET_RICOCHET_EVENT, ME.getSoundSource(), 1.0F, (ME.getRandom().nextFloat() * 0.2F + 0.7F));
                                    }
                                }
                                mobShootArrow = 100;
                            }
                        }
                    }
                }
            }
        }
    }

    private void powerUpMobArrow(AbstractArrow arrow){
        ((IAbstractArrowAccess) arrow).roundabout$SetIsManhattan(true);
        ((IAbstractArrowAccess) arrow).roundabout$isMobAiArrow(true);
    }
}