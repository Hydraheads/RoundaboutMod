package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.block.BubbleScaffoldBlockEntity;
import net.hydra.jojomod.block.FancyLighterBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.pathfinding.GroundBubbleEntity;
import net.hydra.jojomod.entity.projectile.*;
import net.hydra.jojomod.entity.stand.*;
import net.hydra.jojomod.entity.substand.EncasementBubbleEntity;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.entity.visages.mobs.AvdolNPC;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.DamageHandler;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.networking.ModPacketHandler;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewPunchingStand;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.config.ClientConfig;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.FlyingMob;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class PowersSoftAndWet extends NewPunchingStand {
    public PowersSoftAndWet(LivingEntity self) {
        super(self);
    }
    @Override
    /**Override to add disable config*/
    public boolean isStandEnabled(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.enableSoftAndWet;
    }

    @Override
    public boolean isMiningStand() {
        return super.isMiningStand() && !this.getStandUserSelf().roundabout$getEffectiveCombatMode();
    }

    public List<SoftAndWetBubbleEntity> bubbleList = new ArrayList<>();
    @Override
    public StandEntity getNewStandEntity(){
        byte sk = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (sk == SoftAndWetEntity.KING_SKIN) {
            return ModEntities.SOFT_AND_WET_KING.create(this.getSelf().level());
        } else if (sk == SoftAndWetEntity.DEBUT){
                return ModEntities.SOFT_AND_WET_DEBUT.create(this.getSelf().level());
        } else if (sk == SoftAndWetEntity.DROWNED_SKIN
        || sk == SoftAndWetEntity.DROWNED_SKIN_2){
            return ModEntities.SOFT_AND_WET_DROWNED.create(this.getSelf().level());
        } else if (sk == SoftAndWetEntity.KIRA){
            return ModEntities.SOFT_AND_WET_KILLER_QUEEN.create(this.getSelf().level());
        }
        return ModEntities.SOFT_AND_WET.create(this.getSelf().level());
    }



    @Override
    public void powerActivate(PowerContext context) {
        if (isOuchie()) {
            return;
        }
        switch (context)
        {

            case SKILL_1_NORMAL -> {
                plunderBubbleSelectClient();
            }
            case SKILL_1_CROUCH -> {
                plunderBubbleClusterClient();
            }
            case SKILL_1_GUARD, SKILL_1_CROUCH_GUARD -> {
                clusterRedirectClient();
            }

            case SKILL_2_NORMAL -> {
                plunderOrItemLaunchBubbleClient();
            }
            case SKILL_2_CROUCH -> {
                bubblePopClient();
            }
            case SKILL_2_GUARD, SKILL_2_CROUCH_GUARD -> {
                activatedBubbleRedirectClient();
            }

            case SKILL_3_NORMAL -> {
                tryToDashClient();
            }
            case SKILL_3_CROUCH -> {
                tryToBubbleScaffoldClient();
            }
            case SKILL_3_GUARD, SKILL_3_CROUCH_GUARD -> {
                tryToBigBubbleClient();
            }

            case SKILL_4_NORMAL -> {
                waterShieldAttemptClient();
            }
            case SKILL_4_CROUCH -> {
                plugAttemptClient();
            }
        }
    }



    public boolean goBeyondClient(){
        if (inShootingMode()){
            if (canExecuteMoveWithLevel(getGoBeyondLevel())) {
                if (goBeyondCharged() && getGoBeyondTarget() != null) {
                    this.tryIntPower(PowerIndex.SPECIAL_TRACKER, true, getGoBeyondTarget().getId());
                    tryIntPowerPacket(PowerIndex.SPECIAL_TRACKER, getGoBeyondTarget().getId());
                    this.setGoBeyondTarget(null);
                    this.setGoBeyondChargeTicks(0);
                    this.setShootTicks(getMaxShootTicks());
                }
            }
            return true;
        }
       return false;
    }
    public void plunderBubbleSelectClient(){
        if (!goBeyondClient()){
            ClientUtil.openPlunderScreen();
        }
    }

    public void plunderBubbleClusterClient(){
        if (!goBeyondClient()){
            if (canExecuteMoveWithLevel(getSpreadLevel())) {
                if (!this.onCooldown(PowerIndex.SKILL_1_SNEAK)) {
                    if (this.activePower != PowerIndex.POWER_1_SNEAK && !canDoBubbleClusterPop()) {
                        hold1 = true;

                        int bubbleType = 1;
                        ClientConfig clientConfig = ConfigManager.getClientConfig();
                        if (clientConfig != null && clientConfig.dynamicSettings != null) {
                            bubbleType = clientConfig.dynamicSettings.SoftAndWetCurrentlySelectedBubble;
                        }

                        this.tryIntPower(PowerIndex.POWER_1_SNEAK, true, bubbleType);
                        tryIntPowerPacket(PowerIndex.POWER_1_SNEAK, bubbleType);

                    } else {
                        if (!this.onCooldown(PowerIndex.SKILL_EXTRA_2)) {
                            hold1 = true;
                            this.tryPower(PowerIndex.EXTRA_2, true);
                            tryPowerPacket(PowerIndex.EXTRA_2);
                        }
                    }
                } else if (this.activePower == PowerIndex.POWER_1_SNEAK || this.canDoBubbleClusterRedirect()) {
                    if (!this.onCooldown(PowerIndex.SKILL_EXTRA_2)) {
                        hold1 = true;
                        this.tryPower(PowerIndex.EXTRA_2, true);
                        tryPowerPacket(PowerIndex.EXTRA_2);
                    }
                }
            }
        }
    }
    public void clusterRedirectClient(){
        if (!goBeyondClient()){
            if (canExecuteMoveWithLevel(getSpreadLevel())) {
                if (!this.onCooldown(PowerIndex.SKILL_EXTRA_2)) {

                    this.tryPower(PowerIndex.POWER_1_BONUS, true);

                    tryPowerPacket(PowerIndex.POWER_1_BONUS);
                }
            }
        }
    }

    public void activatedBubbleRedirectClient(){
        if (!inShootingMode()) {
            if (!this.onCooldown(PowerIndex.SKILL_EXTRA_2)) {
                Vec3 pos = MainUtil.getRaytracePointOnMobOrBlock(this.self, 30);
                this.tryPosPower(PowerIndex.POWER_2_EXTRA, true, pos);
                tryPosPowerPacket(PowerIndex.POWER_2_EXTRA, pos);
            }
        }
    }
    public void bubblePopClient(){
        if (!this.onCooldown(PowerIndex.SKILL_2_SNEAK)){

            Vec3 pos = MainUtil.getRaytracePointOnMobOrBlock(this.self,30);

            if (!onCooldown(PowerIndex.SKILL_1)) {
                this.setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().softAndWetSettings.itemBubblePopShotCooldown);
            }
            this.tryPosPower(PowerIndex.POWER_2_SNEAK, true, pos);
            tryPosPowerPacket(PowerIndex.POWER_2_SNEAK,pos);
            //this.setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().cooldownsInTicks.magicianRedBindFailOrMiss);
        }
    }

    public void plunderOrItemLaunchBubbleClient(){
        if (!inShootingMode()) {
            if (!this.onCooldown(PowerIndex.SKILL_2) && getActivePower() == PowerIndex.NONE) {

                int bubbleType = 1;
                ClientConfig clientConfig = ConfigManager.getClientConfig();
                if (clientConfig != null && clientConfig.dynamicSettings != null) {
                    bubbleType = clientConfig.dynamicSettings.SoftAndWetCurrentlySelectedBubble;
                }

                this.tryIntPower(PowerIndex.POWER_2, true, bubbleType);

                tryIntPowerPacket(PowerIndex.POWER_2,bubbleType);
                //this.setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().cooldownsInTicks.magicianRedBindFailOrMiss);
            }
        } else {
            if (canExecuteMoveWithLevel(getItemShootingLevel())) {
                if (!this.onCooldown(PowerIndex.SKILL_1)) {
                    if (canDoBubbleItemLaunch()) {

                        this.tryIntPower(PowerIndex.POWER_2_BONUS, true, ((Player) this.getSelf()).getInventory().selected);

                        tryIntPowerPacket(PowerIndex.POWER_2_BONUS, ((Player) this.getSelf()).getInventory().selected);
                        //this.setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().cooldownsInTicks.magicianRedBindFailOrMiss);
                    }
                }
            }
        }
    }

    public void shootingModeToggleClient(){
        if (canExecuteMoveWithLevel(getShootingModeLevel()) || inShootingMode()) {
            if (self instanceof Player pl){
                pl.resetAttackStrengthTicker();
            }
            this.tryPower(PowerIndex.POWER_4, true);
            tryPowerPacket(PowerIndex.POWER_4);

            getStandUserSelf().roundabout$getStandPowers().tryPower(PowerIndex.NONE, true);
            tryPowerPacket(PowerIndex.NONE);
            ClientUtil.stopDestroyingBlock();
        }
    }

    public int ouchieTicks = 0;
    public boolean isOuchie(){
        return ouchieTicks > 0;
    }

    public void plugAttemptClient(){
        if (!inShootingMode()){
            if (canUseWaterShield()) {
                if (!this.onCooldown(PowerIndex.SKILL_4_SNEAK)) {
                    if (canExecuteMoveWithLevel(getWaterShieldLevel())) {
                        if (canUseWaterShield()) {
                            this.tryPower(PowerIndex.POWER_4_SNEAK, true);
                            tryPowerPacket(PowerIndex.POWER_4_SNEAK);
                        }
                    }
                }
            } else {
                if (getActivePower() == PowerIndex.NONE){
                    if (!onCooldown(PowerIndex.SKILL_4_SNEAK)) {
                        if (canUseWoundPlug() && !self.isUsingItem()) {
                            ouchieTicks = 32;
                            Entity lol = getPlugTarget();
                            int id = lol != null ? lol.getId() : -1;
                            tryIntPowerPacket(PowerIndex.POWER_1_BLOCK,id);
                        }
                    }
                }
                //
            }
        } else {
            shootingModeToggleClient();
        }
    }


    public boolean preventItemUsage(){
        if (isOuchie()){
            return true;
        }
        return super.preventItemUsage();
    }

    public void waterShieldAttemptClient(){
        if (!inShootingMode()){
            if (canUseWaterShield()) {
                if (!this.onCooldown(PowerIndex.SKILL_4_SNEAK)) {
                    if (canExecuteMoveWithLevel(getWaterShieldLevel())) {
                        if (canUseWaterShield()) {
                            this.tryPower(PowerIndex.POWER_4_SNEAK, true);
                            tryPowerPacket(PowerIndex.POWER_4_SNEAK);
                        }
                    }
                }
            } else {
                shootingModeToggleClient();
            }
        } else {
            shootingModeToggleClient();
        }
    }

    public void tryToBubbleScaffoldClient(){
        if (vaultOrFallBraceFails()){
            if (canExecuteMoveWithLevel(getScaffoldLevel())) {
                if (!this.onCooldown(PowerIndex.SKILL_3)) {
                        if (canBridge()) {
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3, true);
                            tryPowerPacket(PowerIndex.POWER_3);
                        }
                }
            }
        }
    }
    public void tryToBigBubbleClient(){
        if (vaultOrFallBraceFails()){
            if (!this.onCooldown(PowerIndex.SKILL_EXTRA) && canBigBubble()) {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_3_BONUS, true);
                tryPowerPacket(PowerIndex.POWER_3_BONUS);
            }
        }
    }
    public void tryToDashClient(){
        if (vaultOrFallBraceFails()){
            dash();
        }
    }


    @Override
    public float getMiningMultiplier() {
        return (float) (1F*(ClientNetworking.getAppropriateConfig().
                softAndWetSettings.miningSpeedMultiplierSoftAndWet *0.01));
    }


    @Override
    public float getPickMiningSpeed() {
        return 12F;
    }
    @Override
    public float getAxeMiningSpeed() {
        return 8F;
    }
    @Override
    public float getSwordMiningSpeed() {
        return 8F;
    }
    @Override
    public float getShovelMiningSpeed() {
        return 8F;
    }

    @Override
    public int getMiningLevel() {
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.getMiningTierSoftAndWet;
    }
    @Override
    public boolean canSummonStand(){
        if (this.getSelf() instanceof Creeper){
            return false;
        }
        return true;
    }
    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersSoftAndWet(entity);
    }


    @Override
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }
    @Override
    public byte getSoundCancelingGroupByte(byte soundChoice) {
        if (soundChoice == SoundIndex.ALT_CHARGE_SOUND_1){
            return SoundIndex.BARRAGE_SOUND_GROUP;
        } else if (soundChoice >= BARRAGE_NOISE && soundChoice <= BARRAGE_NOISE_2) {
            return SoundIndex.BARRAGE_SOUND_GROUP;
        }
        return super.getSoundCancelingGroupByte(soundChoice);
    }

    @Override
    public void playBarrageClashSound(){
        if (!this.self.level().isClientSide()) {
            byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
            if (skn == SoftAndWetEntity.KIRA){
            } else {
                playStandUserOnlySoundsIfNearby(BARRAGE_NOISE, 27, false, true);
            }
        }
    }
    @Override
    public SoundEvent getSoundFromByte(byte soundChoice) {
        byte bt = ((StandUser) this.getSelf()).roundabout$getStandSkin();
        if (soundChoice == SoundIndex.SUMMON_SOUND) {
            return ModSounds.SUMMON_SOFT_AND_WET_EVENT;
        } else if (soundChoice == BARRAGE_NOISE) {
            return ModSounds.SOFT_AND_WET_BARRAGE_EVENT;
        } else if (soundChoice == SoundIndex.ALT_CHARGE_SOUND_1) {
            return ModSounds.STAND_BARRAGE_WINDUP_EVENT;
        } else if (soundChoice == BARRAGE_NOISE_2) {
            return ModSounds.SOFT_AND_WET_BARRAGE_2_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }



    public void bubbleListInit(){
        if (bubbleList == null) {
            bubbleList = new ArrayList<>();
        }
    }

    @Override
    public List<Byte> getSkinList(){
        List<Byte> $$1 = Lists.newArrayList();
        $$1.add(SoftAndWetEntity.LIGHT_SKIN);
        if (this.getSelf() instanceof Player PE){
            byte Level = ((IPlayerEntity)PE).roundabout$getStandLevel();
            ItemStack goldDisc = ((StandUser)PE).roundabout$getStandDisc();
            boolean bypass = PE.isCreative() || (!goldDisc.isEmpty() && goldDisc.getItem() instanceof MaxStandDiscItem);
            $$1.add(SoftAndWetEntity.MANGA_SKIN);
            if (Level > 1 || bypass){
                $$1.add(SoftAndWetEntity.DEBUT);
                $$1.add(SoftAndWetEntity.GREEN_2);
                $$1.add(SoftAndWetEntity.MORIOH);
                $$1.add(SoftAndWetEntity.ART);
            } if (Level > 2 || bypass){
                $$1.add(SoftAndWetEntity.GREEN);
                $$1.add(SoftAndWetEntity.NATURE);
                $$1.add(SoftAndWetEntity.STRIPED);
            } if (Level > 3 || bypass){
                $$1.add(SoftAndWetEntity.FIGURE_SKIN);
                $$1.add(SoftAndWetEntity.COLORS);
            } if (Level > 4 || bypass){
                $$1.add(SoftAndWetEntity.ACTION);
                $$1.add(SoftAndWetEntity.MELON);
                $$1.add(SoftAndWetEntity.WHEEL);
            } if (Level > 5 || bypass){
                $$1.add(SoftAndWetEntity.DROWNED_SKIN);
                $$1.add(SoftAndWetEntity.DROWNED_SKIN_2);
            } if (Level > 6 || bypass){
                $$1.add(SoftAndWetEntity.KNIGHT);
                $$1.add(SoftAndWetEntity.KING_SKIN);
                $$1.add(SoftAndWetEntity.BETA_SKIN);
            } if (((IPlayerEntity)PE).roundabout$getUnlockedBonusSkin() || bypass){
                $$1.add(SoftAndWetEntity.KIRA);
            }
        }
        return $$1;
    }

    public boolean goBeyondCharged(){
        return getInExplosiveSpinMode() || (this.self instanceof Player PE && PE.isCreative());
    }
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        if (isOuchie()){
            return true;
        }
        if (inShootingMode()){
            if (slot == 1 && (!goBeyondCharged() || getGoBeyondTarget() == null)){
                return true;
            }
            if (slot == 2 && !canDoBubbleItemLaunch() && !isHoldingSneak()){
                return true;
            }
        } else {
            if (slot == 1 && (!canDoBubbleClusterRedirect() && isGuarding())) {
                return true;
            }

            if (slot == 2 && ((!canDoBubbleRedirect() && isGuarding()))) {
                return true;
            }
        }

        if (slot == 3 && (!canVault() && !canFallBrace() && !isGuarding() && isHoldingSneak()) && !canBridge()){
            return true;
        }
        if (slot == 3 && (!canVault() && !canFallBrace() && isGuarding() && !canBigBubble())){
            return true;
        }
        if (slot == 4 && !inShootingMode() && isHoldingSneak() && !canUseWoundPlug()){
            return true;
        }

        return super.isAttackIneptVisually(activeP,slot);
    }

    public LivingEntity getPlugTarget(){
        Entity TE =getTargetEntity(this.self, 2);
        if (TE instanceof LivingEntity LV){
            return LV;
        }
        return null;
    }

    public int waterShieldTicks = 0;
    public boolean hasWaterShield(){
        return waterShieldTicks > 0;
    }
    public void setWaterShieldTicks(int ticks){
        waterShieldTicks = ticks;
    }
    public int getWaterShieldTicks(){
        return waterShieldTicks;
    }
    public void tickWaterShield(){
        if (waterShieldTicks > 0){
            waterShieldTicks--;
        }
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas){
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        int startPos = -8;
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+80,0, "ability.roundabout.punch",
                "instruction.roundabout.press_attack", StandIcons.SOFT_AND_WET_PUNCH,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos, topPos+99,0, "ability.roundabout.guard",
                "instruction.roundabout.hold_block", StandIcons.SOFT_AND_WET_GUARD,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+118,0, "ability.roundabout.encasement_strike",
                "instruction.roundabout.hold_attack_crouch", StandIcons.ENCASEMENT_STRIKE,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+80,0, "ability.roundabout.barrage",
                "instruction.roundabout.barrage", StandIcons.SOFT_AND_WET_BARRAGE,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+99,getShootingModeLevel(), "ability.roundabout.bubble_barrage",
                "instruction.roundabout.shooting_barrage", StandIcons.BUBBLE_BARRAGE,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+118,0, "ability.roundabout.bubble_selection",
                "instruction.roundabout.press_skill", StandIcons.PLUNDER_SELECTION,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+80, getGoBeyondLevel(), "ability.roundabout.go_beyond",
                "instruction.roundabout.press_skill_explosive_spin_mode", StandIcons.GO_BEYOND,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+99, getSpreadLevel(), "ability.roundabout.bubble_spread",
                "instruction.roundabout.press_skill_crouch", StandIcons.PLUNDER_BUBBLE_FILL,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+118,getSpreadLevel(), "ability.roundabout.bubble_spread_redirect",
                "instruction.roundabout.press_skill_block", StandIcons.PLUNDER_BUBBLE_FILL_CONTROL,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+80,0, "ability.roundabout.plunder_bubble",
                "instruction.roundabout.press_skill", StandIcons.PLUNDER_BUBBLE,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+99,0, "ability.roundabout.bubble_pop",
                "instruction.roundabout.press_skill_crouch", StandIcons.PLUNDER_BUBBLE_POP,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+118,0, "ability.roundabout.bubble_redirect",
                "instruction.roundabout.press_skill_block", StandIcons.PLUNDER_BUBBLE_CONTROL,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+80,getItemShootingLevel(), "ability.roundabout.item_launching_bubble",
                "instruction.roundabout.press_skill_shooting_mode", StandIcons.ITEM_BUBBLE,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+99,0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+118,0, "ability.roundabout.fall_brace",
                "instruction.roundabout.press_skill_falling", StandIcons.SOFT_AND_WET_FALL_CATCH,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+80,0, "ability.roundabout.vault",
                "instruction.roundabout.press_skill_air", StandIcons.SOFT_AND_WET_VAULT,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+99,getScaffoldLevel(), "ability.roundabout.bubble_scaffold",
                "instruction.roundabout.press_skill_crouch", StandIcons.SOFT_AND_WET_BUBBLE_SCAFFOLD,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+115+startPos,topPos+118,0, "ability.roundabout.encasement_bubble",
                "instruction.roundabout.press_skill_block", StandIcons.SOFT_AND_WET_BUBBLE_ENCASEMENT,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+80,getShootingModeLevel(), "ability.roundabout.shooting_mode",
                "instruction.roundabout.press_skill", StandIcons.SOFT_SHOOTING_MODE,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+99,getWaterShieldLevel(), "ability.roundabout.water_shield",
                "instruction.roundabout.press_skill", StandIcons.WATER_SHIELD,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+134+startPos,topPos+118,0, "ability.roundabout.plug_wound",
                "instruction.roundabout.press_skill_crouch", StandIcons.PLUG_WOUND,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+153+startPos,topPos+80,0, "ability.roundabout.mining",
                "instruction.roundabout.hold_attack", StandIcons.SOFT_MINING,0,level,bypas));
        return $$1;
    }

    public int getGoBeyondLevel(){
        return 7;
    }
    public int getWaterShieldLevel(){
        return 6;
    }
    public int getItemShootingLevel(){
        return 5;
    }
    public int getShootingModeLevel(){
        return 4;
    }
    public int getScaffoldLevel(){
        return 3;
    }
    public int getSpreadLevel(){
        return 2;
    }
    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {

        if (inShootingMode()) {
            if (canExecuteMoveWithLevel(getGoBeyondLevel())) {
                setSkillIcon(context, x, y, 1, StandIcons.GO_BEYOND, PowerIndex.SKILL_EXTRA_2);
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }
        } else if (isGuarding()) {
            if (canExecuteMoveWithLevel(getSpreadLevel())) {
                setSkillIcon(context, x, y, 1, StandIcons.PLUNDER_BUBBLE_FILL_CONTROL, PowerIndex.SKILL_EXTRA_2);
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }
        } else if (isHoldingSneak()){
            if (canExecuteMoveWithLevel(getSpreadLevel())){
                if (canDoBubbleClusterPop()){
                    setSkillIcon(context, x, y, 1, StandIcons.PLUNDER_BUBBLE_FILL_POP, PowerIndex.SKILL_2_SNEAK);
                } else {
                    setSkillIcon(context, x, y, 1, StandIcons.PLUNDER_BUBBLE_FILL, PowerIndex.SKILL_1_SNEAK);
                }
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.PLUNDER_SELECTION, PowerIndex.NO_CD);
        }


        if (inShootingMode()) {
            if (isHoldingSneak()){
                setSkillIcon(context, x, y, 2, StandIcons.PLUNDER_BUBBLE_POP, PowerIndex.SKILL_2_SNEAK);
            } else {
                if (canExecuteMoveWithLevel(getItemShootingLevel())) {
                    setSkillIcon(context, x, y, 2, StandIcons.ITEM_BUBBLE, PowerIndex.SKILL_1);
                } else {
                    setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }
            }
        } else if (isGuarding()){
            setSkillIcon(context, x, y, 2, StandIcons.PLUNDER_BUBBLE_CONTROL, PowerIndex.SKILL_EXTRA_2);
        } else if (isHoldingSneak()){
            setSkillIcon(context, x, y, 2, StandIcons.PLUNDER_BUBBLE_POP, PowerIndex.SKILL_2_SNEAK);
        } else {
            setSkillIcon(context, x, y, 2, StandIcons.PLUNDER_BUBBLE, PowerIndex.SKILL_2);
        }
        
        if (canVault() ) {
            setSkillIcon(context, x, y, 3, StandIcons.SOFT_AND_WET_VAULT, PowerIndex.GLOBAL_DASH);
        } else if (canFallBrace()) {
            setSkillIcon(context, x, y, 3, StandIcons.SOFT_AND_WET_FALL_CATCH, PowerIndex.NONE);
        } else if (isGuarding()) {
            setSkillIcon(context, x, y, 3, StandIcons.SOFT_AND_WET_BUBBLE_ENCASEMENT, PowerIndex.SKILL_EXTRA);
        } else if (isHoldingSneak()){
            if (canExecuteMoveWithLevel(getScaffoldLevel())) {
                setSkillIcon(context, x, y, 3, StandIcons.SOFT_AND_WET_BUBBLE_SCAFFOLD, PowerIndex.SKILL_3);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }
        } else {
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        }

        if (inShootingMode()) {
            setSkillIcon(context, x, y, 4, StandIcons.SOFT_SHOOTING_MODE_EXIT, PowerIndex.SKILL_4);
        } else {
            if (canUseWaterShield()) {
                if (canExecuteMoveWithLevel(getWaterShieldLevel())){
                    setSkillIcon(context, x, y, 4, StandIcons.WATER_SHIELD, PowerIndex.SKILL_4_SNEAK);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                }
            } else {
                if (isHoldingSneak()){
                    setSkillIcon(context, x, y, 4, StandIcons.PLUG_WOUND, PowerIndex.SKILL_4_SNEAK);
                } else {
                    if (canExecuteMoveWithLevel(getShootingModeLevel())) {
                        setSkillIcon(context, x, y, 4, StandIcons.SOFT_SHOOTING_MODE, PowerIndex.SKILL_4);
                    } else {
                        setSkillIcon(context, x, y, 4, StandIcons.LOCKED, PowerIndex.NO_CD,true);
                    }
                }
            }
        }

    }

    @Override
    public ResourceLocation getIconYes(int slot){
        if (slot == 4 && getPlugTarget() != null && isHoldingSneak())
            return StandIcons.SQUARE_PINK;
        return super.getIconYes(slot);
    }

    public boolean canUseWoundPlug(){
        return (self.getHealth() < self.getMaxHealth() || self.hasEffect(ModEffects.BLEED)) ||
                (self instanceof Player PE && PE.isCreative() || getPlugTarget() != null);
    }

    @Override
    public byte getMaxLevel(){
        return 7;
    }
    @Override
    public int getExpForLevelUp(int currentLevel){
        int amt;
        if (currentLevel == 1){
            amt = 100;
        } else {
            amt = (100+((currentLevel-1)*65));
        }
        amt= (int) (amt*getLevelMultiplier());
        return amt;
    }
    @SuppressWarnings("deprecation")
    public boolean canUseWaterShield(){
        ItemStack stack = this.getSelf().getMainHandItem();
        ItemStack stack2 = this.getSelf().getOffhandItem();
        return ((!stack.isEmpty() && stack.getItem() instanceof PotionItem PI && PotionUtils.getPotion(stack) == Potions.WATER)
        || (!stack2.isEmpty() && stack2.getItem() instanceof PotionItem PI2 && PotionUtils.getPotion(stack2) == Potions.WATER)
        ||(!stack.isEmpty() && stack.getItem() instanceof BucketItem BI && ((IBucketItem)BI).roundabout$getContents() != null && ((IBucketItem)BI).roundabout$getContents().is(FluidTags.WATER))
                || (!stack2.isEmpty() && stack2.getItem() instanceof BucketItem BI2  && ((IBucketItem)BI2).roundabout$getContents() != null  && ((IBucketItem)BI2).roundabout$getContents().is(FluidTags.WATER)));
    }

    /**For mob ai, change the bubbleType before trypower to set what kind of plunder it has*/
    public byte bubbleType = PlunderTypes.ITEM.id;


    @Override
    public boolean canGuard(){
        if (isBubbleBarraging()){
            return false;
        }
        return super.canGuard();
    }

    public boolean hold1 = false;
    public boolean holdDownClick = false;

    public int getUseTicks(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.heatGainedPerShot;
    }
    public int getGoBeyondUseTicks(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.explosiveSpinMeterGainedPerShot;
    } public int getGoBeyondUseTicks2(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.explosiveSpinMeterGainedPerHit;
    }
    @Override
    public boolean buttonInputGuard(boolean keyIsDown, Options options) {
        if (isOuchie()) {
            return false;
        }
        return super.buttonInputGuard(keyIsDown,options);
    }
    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (isOuchie()){
            return;
        }
        if (!consumeClickInput) {
            if (holdDownClick) {
                if (keyIsDown) {

                } else {
                    if (this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
                        int atd = this.getAttackTimeDuring();
                        this.tryIntPower(PowerIndex.SNEAK_ATTACK, true, atd);
                        tryIntPowerPacket(PowerIndex.SNEAK_ATTACK, atd);
                    }
                    holdDownClick = false;
                }
            } else {
                if (keyIsDown) {
                    if (inShootingMode()){
                        if (!holdDownClick){
                            if (!this.onCooldown(PowerIndex.SKILL_4) && ((getActivePower() == PowerIndex.NONE)
                            || getActivePower() == PowerIndex.POWER_4_EXTRA)) {
                                if (getInExplosiveSpinMode() || confirmShot(getUseTicks())) {
                                    if (this.self instanceof Player PE){
                                        IPlayerEntity ipe = ((IPlayerEntity)PE);
                                        ipe.roundabout$getBubbleShotAim().stop();
                                        ipe.roundabout$setBubbleShotAimPoints(10);
                                    }
                                    this.tryPower(PowerIndex.POWER_4_EXTRA, true);
                                    if (getInExplosiveSpinMode()){
                                        tryPowerPacket(PowerIndex.POWER_4_BONUS);
                                    } else {
                                        tryPowerPacket(PowerIndex.POWER_4_EXTRA);
                                    }
                                }
                            }
                        }
                    } else {
                        Minecraft mc = Minecraft.getInstance();

                        if (!isHoldingSneak()) {
                            super.buttonInputAttack(keyIsDown, options);
                        } else {
                            if (this.canAttack()) {
                                this.tryPower(PowerIndex.SNEAK_ATTACK_CHARGE, true);
                                holdDownClick = true;
                                tryPowerPacket(PowerIndex.SNEAK_ATTACK_CHARGE);
                            } else {
                                super.buttonInputAttack(keyIsDown, options);
                            }
                        }
                    }
                }
            }
        } else {
            if (!keyIsDown) {
                consumeClickInput = false;
            }
        }
    }

    public boolean isBubbleBarraging(){
        return this.getActivePower() == PowerIndex.BARRAGE_CHARGE_2 || this.getActivePower() == PowerIndex.BARRAGE_2;
    }
    @Override
    public void buttonInputBarrage(boolean keyIsDown, Options options){
        if (isOuchie()) {
            return;
        }
        if (keyIsDown) {
            if (!isBubbleBarraging()) {
                if (!inShootingMode()) {
                    super.buttonInputBarrage(keyIsDown, options);
                } else {
                    if (this.getAttackTime() >= this.getAttackTimeMax() ||
                            (this.getActivePowerPhase() != this.getActivePowerPhaseMax())) {
                        this.tryPower(PowerIndex.BARRAGE_CHARGE_2, true);
                        tryPowerPacket(PowerIndex.BARRAGE_CHARGE_2);
                    }
                }
            }
        }
    }

    public int getBubbleBarrageWindup(){
        return ClientNetworking.getAppropriateConfig().generalStandSettings.barrageWindup;
    }

    public float getBubbleBarrageChargePitch(){
        return 1/((float) this.getBubbleBarrageWindup() /20);
    }
    public float getSoundPitchFromByte(byte soundChoice){
        if (soundChoice == SoundIndex.ALT_CHARGE_SOUND_1){
            return this.getBubbleBarrageChargePitch();
        } else {
            return super.getSoundPitchFromByte(soundChoice);
        }
    }


    public int getMaxSuperHitTime(){
        return 25+(getMeltLevel()*2);
    }

    public int getBubbleBarrageRecoilTime(){
        return ClientNetworking.getAppropriateConfig().
                softAndWetSettings.bubbleBarrageRecoilCooldown;
    }
    public void updateBubbleBarrage(){
        if (this.attackTimeDuring == -2 && this.getSelf() instanceof Player) {
            ((StandUser) this.self).roundabout$tryPower(PowerIndex.GUARD, true);
        } else {
            if (this.attackTimeDuring > this.getBubbleBarrageLength()) {
                this.attackTimeDuring = -20;
            } else {
                if (this.attackTimeDuring > 0) {
                    this.setAttackTime((getBubbleBarrageRecoilTime() - 1) -
                            Math.round(((float) this.attackTimeDuring / this.getBubbleBarrageLength())
                                    * (getBubbleBarrageRecoilTime() - 1)));
                    bubbleBarrageTick();

                }
            }
        }
    }


    public void bubbleBarrageTick(){
        if (!this.self.level().isClientSide()) {
            playBarrageMissNoise(this.attackTimeDuring);

            if (this.attackTimeDuring % 5 == 1){
                generateGroundBubble();
            }

            if (this.activePower == PowerIndex.BARRAGE_2 && this.attackTimeDuring == this.getBubbleBarrageLength()) {
                this.attackTimeDuring = -10;
                animateStand(StandEntity.BARRAGE_FINISHER);
            }
            findDeflectables();
        }
    }
    public int getBubbleBarrageLength(){
        return 20;
    }
    @Override
    public void renderAttackHud(GuiGraphics context, Player playerEntity,
                                int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                float flashAlpha, float otherFlashAlpha) {


        StandUser standUser = ((StandUser) playerEntity);
        StandPowers powers = standUser.roundabout$getStandPowers();
        boolean standOn = PowerTypes.hasStandActive(playerEntity);;
        int j = scaledHeight / 2 - 7 - 4;
        int k = scaledWidth / 2 - 8;
        if (standOn && this.getActivePower() == PowerIndex.BARRAGE_2 && attackTimeDuring > -1) {
            int ClashTime = 15 - Math.round(((float) attackTimeDuring / this.getBubbleBarrageLength()) * 15);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);
        } else if (standOn && this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE) {
            int ClashTime = Math.min(15, Math.round(((float) attackTimeDuring / getMaxSuperHitTime()) * 15));
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);
        } else if (standOn && this.getActivePower() == PowerIndex.BARRAGE_CHARGE_2) {
            int ClashTime = Math.round(((float) attackTimeDuring / this.getBubbleBarrageWindup()) * 15);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 6, 15, 6);
            context.blit(StandIcons.JOJO_ICONS, k, j, 193, 30, ClashTime, 6);
        } else {
            super.renderAttackHud(context,playerEntity,
                    scaledWidth,scaledHeight,ticks,vehicleHeartCount, flashAlpha, otherFlashAlpha);
        }
    }

    @Override
    public boolean cancelItemUse() {
        return (this.getActivePower() == PowerIndex.BARRAGE_CHARGE_2 || this.getActivePower() == PowerIndex.BARRAGE_2);
    }
    @Override
    public boolean canInterruptPower(DamageSource sauce, Entity interrupter){
        if (this.getActivePower() == PowerIndex.BARRAGE_CHARGE_2) {
            return true;
        } else {
            return super.canInterruptPower(sauce,interrupter);
        }
    }
    @Override
    public boolean clickRelease(){
        return (this.getActivePower() == PowerIndex.BARRAGE_CHARGE_2 || this.getActivePower() == PowerIndex.BARRAGE_2 || this.getActivePower() == PowerIndex.POWER_2_BLOCK);
    }
    @Override
    public boolean isServerControlledCooldown(byte num){
        if (num == PowerIndex.SKILL_4_SNEAK) {
            return true;
        }
        return super.isServerControlledCooldown(num);
    }

    @Override
    public void tickStandRejection(MobEffectInstance effect){
        if (!this.getSelf().level().isClientSide()) {
            if (effect.getDuration() == 50) {
                    StandUser SE = ((StandUser) this.self);
                    if (!SE.roundabout$isLaunchBubbleEncased()) {
                        SE.roundabout$setStoredVelocity(
                                new Vec3(0, 0.1, 0)
                        );
                        if (this.self.isAlive()) {
                            SE.roundabout$setBubbleLaunchEncased();
                        }

                        if (SE instanceof Player && !this.self.level().isClientSide) {
                            ((ServerPlayer) SE).displayClientMessage(Component.translatable("text.roundabout.launch_bubble_encased"), true);
                        }
                        Vec3 storedVec = SE.roundabout$getStoredVelocity();
                        playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.WATER_ENCASE_EVENT, SoundSource.PLAYERS, 1F, 1);
                        MainUtil.takeLiteralUnresistableKnockbackWithY(this.self, storedVec.x, storedVec.y, storedVec.z);
                    }
            }
        }
    }
    public void creeperSpawnBubble(){
        bubbleType = PlunderTypes.SOUND.id;
        SoftAndWetPlunderBubbleEntity bubble = getPlunderBubble();
        if (!onCooldown(PowerIndex.SKILL_2)) {
            if (bubble != null) {
                this.setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().softAndWetSettings.basicBubbleShotCooldown);

                this.poseStand(OffsetIndex.FOLLOW);
                this.setAttackTimeDuring(-10);
                this.setActivePower(PowerIndex.POWER_2);
                bubble.setPlunderType(bubbleType);
                bubble.setSingular(true);
                shootBubbleSpeed(bubble, 0);
                bubbleListInit();
                this.bubbleList.add(bubble);
                this.getSelf().level().addFreshEntity(bubble);
                bubble.setBlockPos(this.self.blockPosition());
                bubble.setFloating();
            }
        }
    }
    public boolean cancelSprintParticles(){
        if (isOuchie()){
            return true;
        }
        return super.cancelSprintParticles();
    }
    /**Cancel all sprinting*/
    public boolean cancelSprint(){
        if (isOuchie()){
            return true;
        }
        return super.cancelSprint();
    }

    int bubbleMax = 0;
    int bubbleCd = 30;
    @Override
    public void tickMobAI(LivingEntity attackTarget){


        if (tickGenericFallBraceAI()){
            return;
        }
        if (attackTarget != null && attackTarget.isAlive() && !this.isDazed(this.getSelf())) {
            boolean upAiNow = upAi(attackTarget);
            double dist = attackTarget.distanceTo(this.getSelf());
            boolean isCreeper = this.getSelf() instanceof Creeper;
            if (isCreeper) {
            } else {
                boolean isBasicMob = (this.self instanceof Zombie || this.self instanceof Spider || this.self instanceof Skeleton);


                if (this.self instanceof JojoNPC || (upAiNow && !(this.self instanceof Sheep)) || this.self instanceof Villager || this.self instanceof Raider) {
                    if (Math.random() > 0.5F) {
                        bubbleType = PlunderTypes.SIGHT.id;
                    } else {
                        bubbleType = PlunderTypes.FRICTION.id;
                    }
                } else if (this.self instanceof Sheep){
                    bubbleType = PlunderTypes.POTION_EFFECTS.id;
                } else {
                    if (isBasicMob){
                        bubbleType = PlunderTypes.SIGHT.id;
                    } else {
                        bubbleType = PlunderTypes.FRICTION.id;
                    }
                }
                if (bubbleMax < 10) {
                    if (dist <= 20 && (activePower == PowerIndex.NONE)) {
                        if (!this.onCooldown(PowerIndex.SKILL_2)) {
                            ((StandUser) this.getSelf()).roundabout$tryIntPower(PowerIndex.POWER_2, true, bubbleType);
                            bubbleMax++;
                            bubbleCd = 300;
                        }
                    }
                } else {
                    bubbleCd--;
                    if (bubbleCd <= 0){
                        bubbleMax = 0;
                    }
                }


                if (dist <= 6 &&  (activePower == PowerIndex.NONE || activePower == PowerIndex.ATTACK)){
                    Entity targetEntity = getTargetEntity(this.self, -1);
                    if (targetEntity != null && targetEntity.is(attackTarget)) {
                        if (this.attackTimeDuring <= -1) {
                            double RNG = Math.random();
                            if ((this.activePowerPhase < this.activePowerPhaseMax || this.attackTime >= this.attackTimeMax) &&
                                    (this.activePower == PowerIndex.NONE || this.activePower == PowerIndex.ATTACK)) {
                                if (RNG < 0.5 && (this.self instanceof IronGolem || upAiNow ||
                                        this.self instanceof Ravager || this.self instanceof Piglin || this.self instanceof AvdolNPC ||
                                        this.self instanceof ZombifiedPiglin ||this.self instanceof Hoglin ||
                                        this.self instanceof PiglinBrute)){
                                    wentForCharge = false;
                                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.SNEAK_ATTACK_CHARGE, true);
                                } else {
                                    wentForCharge = false;
                                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.ATTACK, true);
                                }
                            }
                        }
                    }
                }

            }
            /**
             if (dist <= 8 && (hurricaneSpecial == null || hurricaneSpecial.isEmpty())) {
             ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_2_SNEAK, true);
             }
             **/
        }
    }
    public SoftAndWetPlunderBubbleEntity getPlunderBubble(){
        SoftAndWetPlunderBubbleEntity bubble = new SoftAndWetPlunderBubbleEntity(this.self,this.self.level());
        bubble.absMoveTo(this.getSelf().getX(), this.getSelf().getY(), this.getSelf().getZ());
        bubble.setUser(this.self);
        bubble.setOwner(this.self);
        bubble.lifeSpan = ClientNetworking.getAppropriateConfig().softAndWetSettings.primaryPlunderBubbleLifespanInTicks;
        return bubble;
    }
    public SoftAndWetItemLaunchingBubbleEntity getItemLaunchingBubble(){
        SoftAndWetItemLaunchingBubbleEntity bubble = new SoftAndWetItemLaunchingBubbleEntity(this.self,this.self.level());
        bubble.absMoveTo(this.getSelf().getX(), this.getSelf().getY(), this.getSelf().getZ());
        bubble.setUser(this.self);
        bubble.setOwner(this.self);
        bubble.lifeSpan = ClientNetworking.getAppropriateConfig().softAndWetSettings.itemBubbleLifespanInTicks;
        return bubble;
    }
    public SoftAndWetExplosiveBubbleEntity getExplosiveBubble(){
        SoftAndWetExplosiveBubbleEntity bubble = new SoftAndWetExplosiveBubbleEntity(this.self,this.self.level());
        bubble.absMoveTo(this.getSelf().getX(), this.getSelf().getY(), this.getSelf().getZ());
        bubble.setUser(this.self);
        bubble.setOwner(this.self);
        bubble.lifeSpan = 400;
        return bubble;
    }
    public GoBeyondEntity getGoBeyondBubble(){
        GoBeyondEntity bubble = new GoBeyondEntity(this.self,this.self.level());
        bubble.absMoveTo(this.getSelf().getX(), this.getSelf().getY(), this.getSelf().getZ());
        bubble.setUser(this.self);
        bubble.setOwner(this.self);
        bubble.ticksUntilDamage = ClientNetworking.getAppropriateConfig().softAndWetSettings.goBeyondTicksUntilItCanHit;
        bubble.lifeSpan = ClientNetworking.getAppropriateConfig().softAndWetSettings.goBeyondLifespanInTicks;
        return bubble;
    }

    public boolean canShootExplosive(int useTicks){
        if ((shootTicks+useTicks) <= getMaxShootTicks()){
            return true;
        }
        return false;
    }

    public int pauseTicks(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.heatTickDownPauseLength;
    }
    public int getPauseGrowthTicks(){
        return pauseGrowthTicks;
    }
    public boolean confirmShot(int useTicks){
        if (canShootExplosive(useTicks)){
            pauseGrowthTicks = pauseTicks();
            setGoBeyondChargeTicks(goBeyondChargeTicks+getGoBeyondUseTicks());
            setShootTicks((shootTicks+useTicks));
            return true;
        }
        return false;
    }

    public int shootTicks = 0;
    public int getShootTicks(){
        return shootTicks;
    }
    public void setShootTicks(int shootTicks){
        this.shootTicks = Mth.clamp(shootTicks,0,getMaxShootTicks());

    }
    public int goBeyondChargeTicks = 0;
    public boolean inExplosiveSpinMode = false;
    public boolean getInExplosiveSpinMode(){
        return inExplosiveSpinMode;
    }
    public void setInExplosiveSpinMode(boolean mode){
        this.inExplosiveSpinMode = mode;
    }
    public int getGoBeyondCharge(){
        return goBeyondChargeTicks;
    }
    public void setGoBeyondChargeTicks(int goBeyondChargeTicks){
        this.goBeyondChargeTicks = Mth.clamp(goBeyondChargeTicks,0,getMaxGoBeyondChargeTicks());

        if (getInExplosiveSpinMode() && getGoBeyondCharge() == 0){
            setInExplosiveSpinMode(false);
        }
        if (!getInExplosiveSpinMode() && getGoBeyondCharge() >= getMaxGoBeyondChargeTicks()){
            if (this.self.level().isClientSide()){
                this.self.playSound(ModSounds.EXPLOSIVE_SPIN_MODE_EVENT, 1F, 1.0F);
            }
            setInExplosiveSpinMode(true);
        }
    }

    /**Similar to Justice selecting of mobs**/
    @Override
    public void updateGoBeyondTarget(){
        if (canExecuteMoveWithLevel(getGoBeyondLevel())) {
            if (inShootingMode() && goBeyondCharged()) {
                Entity TE = MainUtil.getTargetEntity(this.self, 30, 15);
                if (TE != null && !TE.is(this.self) && !(TE instanceof StandEntity && !TE.isAttackable() && !(TE instanceof ManhattanTransferEntity) || TE instanceof BlackSabbathEntity be && be.getUnrender()) && MainUtil.isActuallyALivingEntityNoCap(TE)) {
                    this.setGoBeyondTarget(TE);
                }
            } else {
                this.setGoBeyondTarget(null);
            }
        } else {
            this.setGoBeyondTarget(null);
        }
    }
    public int getMaxShootTicks(){
        return 10000;
    }
    public int getMaxGoBeyondChargeTicks(){
        return 10000;
    }

    public float getExplosiveSpeed(){
        if (getInExplosiveSpinMode()){
            return (float) (0.8F*(ClientNetworking.getAppropriateConfig().
                                softAndWetSettings.explosiveBubbleShootSpeedMultiplier*0.01));
        }
        return (float) (0.54F*(ClientNetworking.getAppropriateConfig().
                softAndWetSettings.explosiveBubbleShootSpeedMultiplier*0.01));
    }
    public float getExplosiveSpeed2(){
        if (getInExplosiveSpinMode()){
            return (float) (0.8F*(ClientNetworking.getAppropriateConfig().
                    softAndWetSettings.explosiveBubbleShootSpeedMultiplier*0.01));
        }
        return (float) (0.7F*(ClientNetworking.getAppropriateConfig().
                softAndWetSettings.explosiveBubbleShootSpeedMultiplier*0.01));
    }

    public boolean inShootingMode(){
        return getStandUserSelf().roundabout$getCombatMode() && PowerTypes.hasStandActivelyEquipped(self);
    }
    public boolean shootExplosiveBubble(){
        this.setCooldown(PowerIndex.SKILL_4, 3);
        SoftAndWetExplosiveBubbleEntity bubble = getExplosiveBubble();

        if (bubble != null){

            this.poseStand(OffsetIndex.FOLLOW);
            this.setAttackTimeDuring(-10);
            this.setActivePower(PowerIndex.POWER_4_EXTRA);
            if (getInExplosiveSpinMode()){
                bubble.spinMode = true;
            }
            shootExplosiveBubbleSpeed(bubble,getExplosiveSpeed2());
            bubbleListInit();
            this.bubbleList.add(bubble);
            this.getSelf().level().addFreshEntity(bubble);

                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.EXPLOSIVE_BUBBLE_SHOT_EVENT, SoundSource.PLAYERS, 2F, (float) (0.98 + (Math.random() * 0.04)));

        }
        return true;
    }

    public void useWoundPlug(){
        if (!self.level().isClientSide() && !onCooldown(PowerIndex.SKILL_4_SNEAK)){
            Entity ent = self;
            if (plugTarget != -1){
                ent = self.level().getEntity(plugTarget);
            }

            if (ent instanceof LivingEntity LV && ent.isAlive()) {

                this.setCooldown(PowerIndex.SKILL_4_SNEAK, ClientNetworking.getAppropriateConfig().softAndWetSettings.woundPlugCooldown);
                if((LV.getMaxHealth() - LV.getHealth()) > ClientNetworking.getAppropriateConfig().softAndWetSettings.woundPlugHealAmount) {
                    LV.heal(ClientNetworking.getAppropriateConfig().softAndWetSettings.woundPlugHealAmount);
                }else{
                    LV.setHealth(LV.getMaxHealth());
                }
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.CINDERELLA_SPARKLE_EVENT, SoundSource.PLAYERS, 1F, 1.5F);

                sendParticlesIfPossible(self.level(),ModParticles.SMALL_EXPLOSION, LV.getEyePosition().x,
                        LV.getEyePosition().y, LV.getEyePosition().z,
                        0, 0, 0, 0, 0.2);

                byte sk = ((StandUser) this.getSelf()).roundabout$getStandSkin();
                if (sk == SoftAndWetEntity.KIRA) {
                    sendParticlesIfPossible(self.level(),ModParticles.HEART_ATTACK_MINI,
                            LV.getEyePosition().x, LV.getEyePosition().y, LV.getEyePosition().z,
                            10, 0.25F, 0.1F, 0.25F, 0.02);
                } else {
                    playSoundIfPossible(self.level(),null, LV.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT, SoundSource.PLAYERS, 1F, 0.8F);
                    sendParticlesIfPossible(self.level(),ModParticles.PURPLE_STAR,
                            LV.getEyePosition().x, LV.getEyePosition().y, LV.getEyePosition().z,
                            10, 0.25F, 0.1F, 0.25F, 0.02);
                }
                MobEffectInstance bleed = LV.getEffect(ModEffects.BLEED);
                if (bleed != null) {
                    if (bleed.getAmplifier() > 0) {
                        int amp = bleed.getAmplifier() - 1;
                        LV.removeEffect(bleed.getEffect());
                        LV.addEffect(new MobEffectInstance(ModEffects.BLEED, bleed.getDuration(), amp));
                    } else {
                        LV.removeEffect(bleed.getEffect());
                    }
                }
            }
        }
    }
    @SuppressWarnings("deprecation")
    public boolean useWaterShield(){

        boolean isBucketSpawned = false;
        if (this.self instanceof Player PL) {
            ItemStack stack = this.getSelf().getMainHandItem();
            ItemStack stack2 = this.getSelf().getOffhandItem();
            if ((!stack.isEmpty() && stack.getItem() instanceof PotionItem PI && PotionUtils.getPotion(stack) == Potions.WATER)) {
                if (!PL.getAbilities().instabuild) {
                    stack.shrink(1);
                    PL.getInventory().add(new ItemStack(Items.GLASS_BOTTLE));
                }
                if (!PL.level().isClientSide())
                    splashWaterShield();
            } else if ((!stack.isEmpty() && stack.getItem() instanceof BucketItem BI && ((IBucketItem)BI).roundabout$getContents() != null && ((IBucketItem)BI).roundabout$getContents().is(FluidTags.WATER))) {
                isBucketSpawned = true;
                if (!PL.level().isClientSide())
                    splashWaterShield();
            } else if ((!stack2.isEmpty() && stack2.getItem() instanceof PotionItem PI2 && PotionUtils.getPotion(stack2) == Potions.WATER)) {
                if (!PL.getAbilities().instabuild) {
                    stack2.shrink(1);
                    PL.getInventory().add(new ItemStack(Items.GLASS_BOTTLE));
                }
                if (!PL.level().isClientSide())
                    splashWaterShield();
            } else if ((!stack2.isEmpty() && stack2.getItem() instanceof BucketItem BI && ((IBucketItem)BI).roundabout$getContents() != null && ((IBucketItem)BI).roundabout$getContents().is(FluidTags.WATER))) {

                isBucketSpawned = true;
                if (!PL.level().isClientSide())
                    splashWaterShield();
            }
        }

        if (!self.level().isClientSide()){
            if (isBucketSpawned){
                this.setCooldown(PowerIndex.SKILL_4_SNEAK, ClientNetworking.getAppropriateConfig().softAndWetSettings.waterShieldBucketCooldown);
            } else {
                this.setCooldown(PowerIndex.SKILL_4_SNEAK, ClientNetworking.getAppropriateConfig().softAndWetSettings.waterShieldCooldown);
            }
        }

        return true;
    }
    public void splashWaterShield(){
        float width = self.getBbWidth()*0.5F;
        float height = self.getBbHeight()*0.5F;
        if (((StandUser) self).roundabout$isOnStandFire()){
            ((StandUser) self).roundabout$setRemainingStandFireTicks(0);
        }
        ((StandUser) self).roundabout$setGasolineTime(-1);
        self.extinguishFire();
        playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.WATER_ENCASE_EVENT, SoundSource.PLAYERS, 1F, (float) (1.5 + (Math.random() * 0.04)));


        Vec3 vec3 = new Vec3(0,this.self.getBbHeight()*0.5,0);
        Direction direction = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        if (direction != Direction.DOWN){
            vec3 = RotationUtil.vecPlayerToWorld(vec3,direction);
        }

        sendParticlesIfPossible(self.level(),new BlockParticleOption(ParticleTypes.BLOCK,
                        Blocks.WATER.defaultBlockState()),
                this.self.getX()+vec3.x,
                this.self.getY() +vec3.y,
                this.self.getZ()+vec3.z,
                120,width, height, width, 0.4);
        this.setWaterShieldTicks(ClientNetworking.getAppropriateConfig().softAndWetSettings.waterShieldDurationInTicks);
    }
    public boolean switchModes(){
        if (this.getActivePower() == PowerIndex.MINING) {this.setPowerNone();}
        if (getStandUserSelf().roundabout$getCombatMode()){
            getStandUserSelf().roundabout$setCombatMode(false);
            if (this.self.level().isClientSide()){
                this.self.playSound(ModSounds.EXPLOSIVE_BUBBLE_SWITCH_OFF_EVENT, 1F, 1.0F);
            }
        } else {
            getStandUserSelf().roundabout$setCombatMode(true);
            if (this.self.level().isClientSide()){
                this.self.playSound(ModSounds.EXPLOSIVE_BUBBLE_SWITCH_EVENT, 1F, 1.0F);
            }
        }

        return true;
    }
    public boolean goBeyond(){
            //Vec3 vector = this.self.

        if (!this.self.level().isClientSide()){
            if (goBeyondActiveTarget != null) {
                GoBeyondEntity bubble = getGoBeyondBubble();
                if (bubble != null) {
                    this.setCooldown(PowerIndex.SKILL_2, 20);

                    this.poseStand(OffsetIndex.FOLLOW);
                    this.setAttackTimeDuring(-10);
                    this.setActivePower(PowerIndex.POWER_2);
                    bubble.setChasing(goBeyondActiveTarget);
                    shootBubbleSpeed(bubble, 0.165F);
                    bubbleListInit();
                    this.bubbleList.add(bubble);
                    this.getSelf().level().addFreshEntity(bubble);
                    playSoundIfPossible(self.level(),bubble,ModSounds.GO_BEYOND_LAUNCH_EVENT, SoundSource.PLAYERS, 2F, (float) (0.98 + (Math.random() * 0.04)));


                    Vec3 vector = Vec3.directionFromRotation(new Vec2(-52, this.self.yBodyRot - 90));
                    Vec3 normvec = new Vec3(0,this.self.getEyeHeight() * 0.7F,0);
                    Direction direction = ((IGravityEntity)this.self).roundabout$getGravityDirection();
                    if (direction != Direction.DOWN){
                        vector = RotationUtil.vecPlayerToWorld(vector,direction);
                        normvec = RotationUtil.vecPlayerToWorld(normvec,direction);
                    }

                    for (int i = 0; i < 10; ++i) {
                        double randomX = (Math.random() * 0.5) - 0.25;
                        double randomY = (Math.random() * 0.5) - 0.25;
                        double randomZ = (Math.random() * 0.5) - 0.25;
                        Vec3 xvec = vector.add(randomX, randomY, randomZ);
                        byte sk = ((StandUser)this.getSelf()).roundabout$getStandSkin();
                        if (sk == SoftAndWetEntity.KIRA) {
                            ((ServerLevel) this.getSelf().level()).sendParticles(ModParticles.HEART_ATTACK_MINI,
                                    this.getSelf().getX()+normvec.x, this.getSelf().getY()+normvec.y, this.getSelf().getZ()+normvec.z,
                                    0, xvec.x, xvec.y, xvec.z, 0.12);
                        } else {
                            ((ServerLevel) this.getSelf().level()).sendParticles(ModParticles.PURPLE_STAR,
                                    this.getSelf().getX()+normvec.x, this.getSelf().getY()+normvec.y, this.getSelf().getZ()+normvec.z,
                                    0, xvec.x, xvec.y, xvec.z, 0.12);
                        }
                    }
                }
            }
        }
        return true;
    }

    public int grabInventorySlot=1;
    /**Explosive Item Bubble Shooting*/
    public boolean itemBubbleShot() {
        ItemStack stack = ((Player) this.getSelf()).getInventory().getItem(this.grabInventorySlot);
        if (!stack.isEmpty() &&
                !(MainUtil.isItemGrabBlacklisted(stack)) &&
                !(stack.getItem() instanceof BlockItem bi
                        && (MainUtil.isBlockBlacklisted(bi.getBlock().defaultBlockState()) ||
                        bi.getBlock() instanceof ShulkerBoxBlock || bi.getBlock() instanceof FancyLighterBlock))) {
            this.setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().softAndWetSettings.itemBubbleShotCooldown);
            this.setCooldown(PowerIndex.SKILL_2_SNEAK, ClientNetworking.getAppropriateConfig().softAndWetSettings.itemBubblePopCooldown);
            if (!this.self.level().isClientSide()) {

                SoftAndWetItemLaunchingBubbleEntity bubble = getItemLaunchingBubble();

                if (bubble != null) {

                    bubble.setHeldItem(stack.copyWithCount(1));
                    stack.shrink(1);
                    this.poseStand(OffsetIndex.FOLLOW);
                    this.setAttackTimeDuring(-10);
                    this.setActivePower(PowerIndex.POWER_2_BONUS);
                    addEXP(1);
                    shootExplosiveItemBubbleSpeed(bubble, getExplosiveItemBubbleSpeed());
                    bubbleListInit();
                    this.bubbleList.add(bubble);
                    this.getSelf().level().addFreshEntity(bubble);
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.EXPLOSIVE_BUBBLE_SHOT_EVENT, SoundSource.PLAYERS, 0.7F, (float) (1.2 + (Math.random() * 0.04)));
                }
            }
        }
        return true;
    }
    public boolean bubbleShot(){
        SoftAndWetPlunderBubbleEntity bubble = getPlunderBubble();

        if (bubble != null){
            this.setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().softAndWetSettings.basicBubbleShotCooldown);

            this.poseStand(OffsetIndex.FOLLOW);
            this.setAttackTimeDuring(-10);
            this.setActivePower(PowerIndex.POWER_2);
            bubble.setPlunderType(bubbleType);
            bubble.setSingular(true);
            shootBubbleSpeed(bubble,getBubbleSpeed());
            bubbleListInit();
            this.bubbleList.add(bubble);
            this.getSelf().level().addFreshEntity(bubble);

            if (bubbleType != PlunderTypes.SOUND.id) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT, SoundSource.PLAYERS, 2F, (float) (0.98 + (Math.random() * 0.04)));
            }
        }
        return true;
    }
    public boolean canDoBubblePop(){
        bubbleListInit();

        List<SoftAndWetBubbleEntity> bubbleList2 = new ArrayList<>(bubbleList) {
        };
        if (!bubbleList2.isEmpty()) {
            int totalnumber = bubbleList2.size();
            for (SoftAndWetBubbleEntity value : bubbleList2) {
                if (!(value instanceof SoftAndWetPlunderBubbleEntity PBE && PBE.isPopPlunderBubbble())) {
                    return true;
                }
            }
        }
        return !bubbleList.isEmpty();
    }
    public boolean canDoBubbleClusterRedirect(){
        bubbleListInit();

        List<SoftAndWetBubbleEntity> bubbleList2 = new ArrayList<>(bubbleList) {
        };
        if (!bubbleList2.isEmpty()) {
            int totalnumber = bubbleList2.size();
            for (SoftAndWetBubbleEntity value : bubbleList2) {
                if (value instanceof SoftAndWetPlunderBubbleEntity PBE) {
                    if (!PBE.getSingular() && !PBE.getActivated() && !PBE.getFinished()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean canDoBubbleClusterPop(){
        bubbleListInit();

        if (this.activePower == PowerIndex.POWER_1_SNEAK){
            return true;
        }

        List<SoftAndWetBubbleEntity> bubbleList2 = new ArrayList<>(bubbleList) {
        };
        if (!bubbleList2.isEmpty()) {
            int totalnumber = bubbleList2.size();
            for (SoftAndWetBubbleEntity value : bubbleList2) {
                if (value instanceof SoftAndWetPlunderBubbleEntity PBE && !PBE.isPopPlunderBubbble()) {
                    if (!PBE.getSingular() && !PBE.getFinished()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean canDoBubbleRedirect(){

        bubbleListInit();

        List<SoftAndWetBubbleEntity> bubbleList2 = new ArrayList<>(bubbleList) {
        };
        if (!bubbleList2.isEmpty()) {
            int totalnumber = bubbleList2.size();
            for (SoftAndWetBubbleEntity value : bubbleList2) {
                if (value.getActivated() && !(value instanceof SoftAndWetPlunderBubbleEntity PBE && (PBE.getPlunderType()==PlunderTypes.SIGHT.id ||
                        PBE.getPlunderType()==PlunderTypes.FRICTION.id))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean clusterBubblePop() {
        bubbleListInit();
        if (!bubbleList.isEmpty()) {
            this.setCooldown(PowerIndex.SKILL_2_SNEAK, 10);
            if (!this.self.level().isClientSide()) {
                List<SoftAndWetBubbleEntity> bubbleList2 = new ArrayList<>(bubbleList) {
                };
                if (!bubbleList2.isEmpty()) {
                    for (SoftAndWetBubbleEntity value : bubbleList2) {
                        if (value instanceof SoftAndWetPlunderBubbleEntity plunder && !plunder.isPopPlunderBubbble()){
                            if (!plunder.getFinished() && !plunder.getSingular()){
                                if (plunder.getPlunderType() == PlunderTypes.ITEM.id){
                                    plunder.forceDropItem();
                                }
                                plunder.popBubble();
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    public boolean bubblePop() {
        bubbleListInit();
        if (!this.self.level().isClientSide()) {
            bubbleNumber++;
        }
        if (!bubbleList.isEmpty()) {
            this.setCooldown(PowerIndex.SKILL_2_SNEAK, 20);
            if (!this.self.level().isClientSide()) {
                List<SoftAndWetBubbleEntity> bubbleList2 = new ArrayList<>(bubbleList) {
                };
                if (!bubbleList2.isEmpty()) {
                    for (SoftAndWetBubbleEntity value : bubbleList2) {
                        if (value instanceof SoftAndWetPlunderBubbleEntity plunder && !plunder.isPopPlunderBubbble()){
                            if (!plunder.getFinished()){
                                if (plunder.getPlunderType() == PlunderTypes.ITEM.id){
                                    plunder.forceDropItem();
                                }
                               plunder.popBubble();
                            }
                        } else if (value instanceof SoftAndWetExplosiveBubbleEntity SBE){
                            SBE.setReady(true);
                            SBE.popWithForce();
                        } else if (value instanceof SoftAndWetItemLaunchingBubbleEntity GBE){
                            GBE.popWithForce(savedPos);
                        }
                    }
                }
            }
        }
        return false;
    }

    /**If there are any cluster bubbles that have not yet entered the plunder state, redirect them*/
    public boolean bubbleClusterRedirect(){
        bubbleListInit();
        List<SoftAndWetBubbleEntity> bubbleList2 = new ArrayList<>(bubbleList) {
        };
        if (!bubbleList2.isEmpty()) {
            int totalnumber = bubbleList2.size();
            for (SoftAndWetBubbleEntity value : bubbleList2) {
                if (value instanceof SoftAndWetPlunderBubbleEntity PBE) {
                    if (!PBE.getSingular() && !PBE.getActivated() && !PBE.getFinished()) {
                        shootBubbleSpeed2(PBE,PBE.getSped()*0.65F);
                        PBE.setLaunched(true);
                    }
                }
            }
        }
        return false;
    }

    /**Redirects all bubbles that have entered the plunder state and are compatible*/
    public boolean bubbleRedirect(){
        bubbleListInit();
        if (!bubbleList.isEmpty()){

            if (canDoBubbleRedirect()) {
                this.setCooldown(PowerIndex.SKILL_EXTRA_2, 3);

                if (!this.self.level().isClientSide()) {
                    if (savedPos != null) {
                        List<SoftAndWetBubbleEntity> bubbleList3 = new ArrayList<>(bubbleList) {
                        };
                        if (!bubbleList3.isEmpty()) {
                            int totalnumber = bubbleList3.size();
                            for (SoftAndWetBubbleEntity value : bubbleList3) {
                                if (value.getActivated() && !(value instanceof SoftAndWetPlunderBubbleEntity PBE && (PBE.getPlunderType() == PlunderTypes.SIGHT.id ||
                                        PBE.getPlunderType() == PlunderTypes.FRICTION.id))) {
                                    Vec3 vector = new Vec3((savedPos.x() - value.getX()),
                                            (savedPos.y() - value.getY()),
                                            (savedPos.z() - value.getZ())).normalize().scale(value.getSped());
                                    if (totalnumber > 1) {
                                        vector = new Vec3(
                                                vector.x() + (((Math.random() - 0.5) * totalnumber) * value.getSped() * 0.03),
                                                vector.y(),
                                                vector.z() + (((Math.random() - 0.5) * totalnumber) * value.getSped() * 0.03)
                                        ).normalize().scale(value.getSped());
                                    }
                                    value.setDeltaMovement(vector);
                                    value.hurtMarked = true;
                                    value.hasImpulse = true;
                                    if (!value.getLaunched()) {
                                        value.setLaunched(true);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (savedPos != null){
                        this.self.playSound(ModSounds.BUBBLE_HOVERED_OVER_EVENT, 0.2F, (float) (0.95F+Math.random()*0.1F));
                        this.self.level()
                                .addParticle(
                                        ModParticles.POINTER_SOFT,
                                        savedPos.x(),
                                        savedPos.y() + 0.5,
                                        savedPos.z(),
                                        0,
                                        0,
                                        0
                                );
                    }
                }
            }
            /**
            if (bubbleType != PlunderTypes.SOUND.id) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT, SoundSource.PLAYERS, 2F, (float) (0.98 + (Math.random() * 0.04)));
            }
             **/
        }
        return true;
    }

    @Override
    public boolean hasShootingModeVisually(HumanoidArm arm){
        return arm == this.getSelf().getMainArm();
    }
    public float getBubbleSpeed(){
        if (bubbleType == PlunderTypes.OXYGEN.id){
            return 0.6F;
        } else if (bubbleType == PlunderTypes.ITEM.id){
            return 0.5F;
        } else if (bubbleType == PlunderTypes.POTION_EFFECTS.id){
            return 0.25F;
        } else if (bubbleType == PlunderTypes.SOUND.id){
            return 0.3F;
        }else if (bubbleType == PlunderTypes.MOISTURE.id){
            return 0.3F;
        }
        return 0.17F;
    }
    public float getExplosiveItemBubbleSpeed(){
        return 0.25F;
    }

    public void generateGroundBubble(){
        GroundBubbleEntity groundent = new GroundBubbleEntity(this.getSelf().level(), this.self);
        groundent.bubbleNo = bubbleNumber;
        Vec3 pos = MainUtil.getRaytracePointOnMobOrBlock(this.self,2.5F);
        groundent.setPos(pos);
        groundent.setLifeSpan(120);
        float rando = (float) (Math.random()* 0.05F)-0.025F;
        groundent.setSpeed(groundent.getSpeed()+rando);
        this.getSelf().level().addFreshEntity(groundent);
    }


    public void shootBubble(SoftAndWetBubbleEntity ankh){
        shootBubbleSpeed(ankh, 1.01F);
    }
    public void shootExplosiveBubbleSpeed(SoftAndWetBubbleEntity ankh, float speed){
        ankh.setSped(speed);

        Vec3 addToPosition = new Vec3(0,this.self.getEyeHeight()*0.8F,0);
        Direction direction = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        if (direction != Direction.DOWN){
            addToPosition = RotationUtil.vecPlayerToWorld(addToPosition,direction);
        }
        Vec3 pos = this.self.getPosition(1).add(addToPosition.x,addToPosition.y,addToPosition.z).add(this.self.getForward().scale(this.self.getBbWidth()*1));
        ankh.setPos(pos.x(), pos.y(), pos.z());
        ankh.shootFromRotationDeltaAgnostic(this.getSelf(), this.getSelf().getXRot(), this.getSelf().getYRot(), 1.0F, speed, 0);
    }
    public void shootExplosiveItemBubbleSpeed(SoftAndWetBubbleEntity ankh, float speed){
        ankh.setSped(speed);

        Vec3 addToPosition = new Vec3(0,this.self.getEyeHeight()*0.8F,0);
        Direction direction = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        if (direction != Direction.DOWN){
            addToPosition = RotationUtil.vecPlayerToWorld(addToPosition,direction);
        }
        Vec3 pos = this.self.getPosition(1).add(addToPosition.x,addToPosition.y,addToPosition.z).add(this.self.getForward().scale(this.self.getBbWidth()*1));
        ankh.setPos(pos.x(), pos.y(), pos.z());
        ankh.shootFromRotationDeltaAgnostic(this.getSelf(), this.getSelf().getXRot(), this.getSelf().getYRot(), 1.0F, speed, 0);
    }
    public void shootBubbleSpeed(SoftAndWetBubbleEntity ankh, float speed){
        ankh.setSped(speed);

        Vec3 addToPosition = new Vec3(0,this.self.getEyeHeight()*0.71,0);
        Direction direction = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        if (direction != Direction.DOWN){
            addToPosition = RotationUtil.vecPlayerToWorld(addToPosition,direction);
        }
        ankh.setPos(this.self.getX()+addToPosition.x, this.self.getY()+addToPosition.y, this.self.getZ()+addToPosition.z);
        ankh.shootFromRotationDeltaAgnostic(this.getSelf(), this.getSelf().getXRot(), this.getSelf().getYRot(), 1.0F, speed, 0);
    }
    public void shootBubbleSpeed2(SoftAndWetBubbleEntity ankh, float speed){
        ankh.shootFromRotationDeltaAgnostic3(this.getSelf(), this.getSelf().getXRot(), this.getSelf().getYRot(), 1.0F, speed);
    }
    public void shootBubbleRandomly(SoftAndWetBubbleEntity ankh, float speed){
        ankh.setSped(speed);
        Vec3 addToPosition = new Vec3(0,this.self.getEyeHeight()*0.2,0);
        Direction direction = ((IGravityEntity)this.self).roundabout$getGravityDirection();
        if (direction != Direction.DOWN){
            addToPosition = RotationUtil.vecPlayerToWorld(addToPosition,direction);
        }
        ankh.setPos(this.self.getX()+addToPosition.x, this.self.getY()+addToPosition.y, this.self.getZ()+addToPosition.z);

        Vec2 yavec = new Vec2(-1*(float)(Math.random()*50), (float)(Math.random()*360));
        if (direction != Direction.DOWN) {
            yavec = RotationUtil.rotPlayerToWorld(yavec.y, yavec.x, direction);
        }

        ankh.shootFromRotationDeltaAgnosticR(this.getSelf(),yavec.x, yavec.y, 1.0F, 0.25F, 0);
    }

    public boolean setPowerBubbleBarrage() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE_2);
        this.poseStand(OffsetIndex.ATTACK);
        this.setAttackTimeMax(this.getBubbleBarrageRecoilTime());
        this.setActivePowerPhase(this.getActivePowerPhaseMax());
        animateStand(StandEntity.BARRAGE);
        return true;
    }
    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == PowerIndex.POWER_2) {
            return this.bubbleShot();
        } else if (move == PowerIndex.POWER_2_BONUS) {
            return this.itemBubbleShot();
        } else if (move == PowerIndex.BARRAGE_CHARGE_2) {
            return this.setPowerBubbleBarrageCharge();
        } else if (move == PowerIndex.POWER_2_EXTRA) {
            return this.bubbleRedirect();
        } else if (move == PowerIndex.POWER_2_SNEAK) {
            return this.bubblePop();
        } else if (move == PowerIndex.BARRAGE_2) {
            return this.setPowerBubbleBarrage();
        } else if (move == PowerIndex.EXTRA){
            return this.fallBraceInit();
        } else if (move == PowerIndex.FALL_BRACE_FINISH){
            return this.fallBrace();
        } else if (move == PowerIndex.VAULT){
            return this.vault();
        } else if (move == PowerIndex.POWER_4){
            return this.switchModes();
        } else if (move == PowerIndex.POWER_4_SNEAK){
            return this.useWaterShield();
        } else if (move == PowerIndex.POWER_4_EXTRA){
            if (!this.self.level().isClientSide()) {
                this.setInExplosiveSpinMode(false);
            }
            return this.shootExplosiveBubble();
        } else if (move == PowerIndex.POWER_4_BONUS){
            if (!this.self.level().isClientSide()) {
                this.setInExplosiveSpinMode(true);
            }
            return this.shootExplosiveBubble();
        } else if (move == PowerIndex.POWER_3){
            return this.bubbleLadder();
        } else if (move == PowerIndex.POWER_3_EXTRA){
            return this.bubbleLadderPlace();
        } else if (move == PowerIndex.POWER_3_BONUS){
            return this.bigEncasementBubbleCreate();
        } else if (move == PowerIndex.POWER_1_SNEAK) {
            return this.bubbleClusterStart();
        } else if (move == PowerIndex.POWER_1) {
            return this.spawnRandomBubble();
        } else if (move == PowerIndex.POWER_1_BONUS) {
            return this.bubbleClusterRedirect();
        } else if (move == PowerIndex.SNEAK_ATTACK_CHARGE){
            return this.setPowerKickAttack();
        } else if (move == PowerIndex.SNEAK_ATTACK){
            return this.setPowerSuperHit();
        } else if (move == PowerIndex.EXTRA_2) {
            return this.clusterBubblePop();
        } else if (move == PowerIndex.SPECIAL_TRACKER){
            return this.goBeyond();
        } else if (move == PowerIndex.POWER_1_BLOCK){
            useWoundPlug();
        }
        return super.setPowerOther(move,lastMove);
    }
    public int chargedFinal;
    public boolean setPowerSuperHit() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.SNEAK_ATTACK);
        this.poseStand(OffsetIndex.ATTACK);
        chargedFinal = Math.min(this.chargedFinal,getMaxSuperHitTime());
        if (chargedFinal >= getMaxSuperHitTime()){
            this.animateStand(SoftAndWetEntity.ENCASEMENT_STRIKE);
        } else {
            this.animateStand(SoftAndWetEntity.KICK);
        }
        //playBarrageCrySound();
        return true;
    }
    public boolean setPowerKickAttack() {
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.SNEAK_ATTACK_CHARGE);
        this.animateStand(SoftAndWetEntity.KICK_CHARGE);
        this.poseStand(OffsetIndex.GUARD);
        return true;
    }

    public static final byte BARRAGE_NOISE = 20;
    public static final byte BARRAGE_NOISE_2 = BARRAGE_NOISE+1;
    public static final byte BARRAGE_NOISE_3 = BARRAGE_NOISE+2;
    @Override
    public byte chooseBarrageSound(){
        byte skn = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (skn == SoftAndWetEntity.KIRA){
            return 0;
        } else {
            double rand = Math.random();
            if (rand > 0.5) {
                return BARRAGE_NOISE;
            } else {
                return BARRAGE_NOISE_2;
            }
        }
    }

    int plugTarget;

    Entity goBeyondActiveTarget = null;
    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime){
        if (move == PowerIndex.POWER_2 || move == PowerIndex.POWER_1_SNEAK) {
            bubbleType = (byte)chargeTime;
        } else if (move == PowerIndex.SNEAK_ATTACK) {
            this.chargedFinal = chargeTime;
        } else if (move == PowerIndex.POWER_1_BLOCK) {
            plugTarget = chargeTime;
        } else if (move == PowerIndex.SPECIAL_TRACKER){
            goBeyondActiveTarget = this.self.level().getEntity(chargeTime);
        } else if (move == PowerIndex.POWER_2_BONUS){
            this.grabInventorySlot = chargeTime;
        }
        return super.tryIntPower(move, forced, chargeTime);
    }
    @Override
    public boolean cancelSprintJump(){
       if (this.getActivePower() == PowerIndex.POWER_1_SNEAK){
            return true;
       } else if (this.getActivePower() == PowerIndex.BARRAGE_CHARGE_2 || this.getActivePower() == PowerIndex.BARRAGE_2
                || this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE){
            return true;
       } else if (isOuchie()){
           return true;
       }
        return super.cancelSprintJump();
    }

    @Override
    public boolean cancelJump(){
        if (isOuchie()){
            return true;
        }
        return super.cancelJump();
    }

public void unlockSkin(){
    Level lv = this.getSelf().level();
    if ((this.getSelf()) instanceof Player PE){
        StandUser user = ((StandUser)PE);
        ItemStack stack = user.roundabout$getStandDisc();
        if (!stack.isEmpty() && stack.is(ModItems.STAND_DISC_SOFT_AND_WET)){
            IPlayerEntity ipe = ((IPlayerEntity) PE);
            if (!ipe.roundabout$getUnlockedBonusSkin()){
                if (!lv.isClientSide()) {
                    ipe.roundabout$setUnlockedBonusSkin(true);
                    playSoundIfPossible(self.level(),null, PE.getX(), PE.getY(),
                            PE.getZ(), ModSounds.UNLOCK_SKIN_EVENT, PE.getSoundSource(), 2.0F, 1.0F);
                    sendParticlesIfPossible(self.level(),ModParticles.HEART_ATTACK_MINI, PE.getX(),
                            PE.getY()+PE.getEyeHeight(), PE.getZ(),
                            10, 0.5, 0.5, 0.5, 0.2);
                    user.roundabout$setStandSkin(SoftAndWetEntity.KIRA);
                    user.roundabout$summonStand(this.getSelf().level(), true, false);
                    ((ServerPlayer) ipe).displayClientMessage(
                            Component.translatable("unlock_skin.roundabout.soft_and_wet.kira"), true);
                }
            }
        }
    }
}
    public void playBubbleBarrageChargeSound(){
        if (!this.self.level().isClientSide()) {
            SoundEvent barrageChargeSound = this.getBarrageChargeSound();
            if (barrageChargeSound != null) {
                playSoundsIfNearby(SoundIndex.ALT_CHARGE_SOUND_1, 27, false);
            }
        }
    }
    public boolean setPowerBubbleBarrageCharge() {
        animateStand(StandEntity.BARRAGE_CHARGE);
        this.attackTimeDuring = 0;
        this.setActivePower(PowerIndex.BARRAGE_CHARGE_2);
        this.poseStand(OffsetIndex.ATTACK);
        playBubbleBarrageChargeSound();
        return true;
    }
    @Override
    public float inputSpeedModifiers(float basis){
        if (this.activePower == PowerIndex.BARRAGE_CHARGE_2) {
            basis*=0.5f;
        } else if (this.activePower == PowerIndex.POWER_1_SNEAK){
            basis *= 0.2f;
        } else if (this.activePower == PowerIndex.SNEAK_ATTACK_CHARGE){
            if (this.getSelf().isCrouching()) {
                float f = Mth.clamp(0.3F + EnchantmentHelper.getSneakingSpeedBonus(this.getSelf()), 0.0F, 1.0F);
                float g = 1 / f;
                basis *= g;
            }
            basis *= 0.6f;
        }
        if (isOuchie()){
            basis *= 0.2f;
        }
        return super.inputSpeedModifiers(basis);
    }

    public boolean bubbleClusterStart(){
        if (!this.self.level().isClientSide()) {
            clusterBubblePop();
        }
        setActivePower(PowerIndex.POWER_1_SNEAK);
        this.poseStand(OffsetIndex.FOLLOW);
        this.attackTimeDuring = 0;
        animateStand(StandEntity.IDLE);
        return true;
    }
    @Override
    public int getMaxGuardPoints(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.softAndWetGuardPoints;
    }
    @Override
    public boolean tryBlockPosPower(int move, boolean forced, BlockPos blockPos) {
        return tryPower(move, forced);
    }
    @Override
    public boolean tryPosPower(int move, boolean forced, Vec3 pos) {
        savedPos = pos;
        return tryPower(move, forced);
    }
    public int bubbleNumber = 0;

    @Override
    public boolean tryPower(int move, boolean forced) {
        if (!this.self.level().isClientSide &&
                (this.getActivePower() == PowerIndex.BARRAGE_CHARGE_2 || this.getActivePower() == PowerIndex.BARRAGE_2)
                && (move != PowerIndex.BARRAGE_2 && move != PowerIndex.BARRAGE_CHARGE_2 && move != PowerIndex.GUARD)){
            this.stopSoundsIfNearby(SoundIndex.BARRAGE_SOUND_GROUP, 100,false);
        }
        return super.tryPower(move,forced);
    }
    public boolean bigEncasementBubbleCreate() {
        this.setCooldown(PowerIndex.SKILL_EXTRA, ClientNetworking.getAppropriateConfig().softAndWetSettings.encasementBubbleCreateCooldown);
        if (!this.self.level().isClientSide()) {
            EncasementBubbleEntity encasement = ModEntities.ENCASEMENT_BUBBLE.create(this.getSelf().level());
            if (encasement != null){

                encasement.bubbleNo = bubbleNumber;
                Vec3 cvec = new Vec3(0,(this.self.getEyeHeight()*0.65F),0);
                Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
                if (gravD != Direction.DOWN){
                    cvec = RotationUtil.vecPlayerToWorld(cvec,gravD);
                }
                Vec3 movevec = this.self.getPosition(1).add(cvec.x,cvec.y,cvec.z).add(this.self.getForward().scale(this.self.getBbWidth()*2.5));
                encasement.absMoveTo(movevec.x(), movevec.y(), movevec.z());
                encasement.setUser(this.self);
                encasement.lifeSpan = 200;
                this.getSelf().level().addFreshEntity(encasement);
                addEXP(1);

                //((StandUser)this.self).roundabout$setAdjustedGravity(30);
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BIG_BUBBLE_CREATE_EVENT, SoundSource.PLAYERS, 2F, (float) (0.98 + (Math.random() * 0.04)));
            }
        }
        return false;
    }


    @Override
    public void levelUp(){
        if (!this.getSelf().level().isClientSide() && this.getSelf() instanceof Player PE){
            IPlayerEntity ipe = ((IPlayerEntity) PE);
            byte level = ipe.roundabout$getStandLevel();
            if (level == 7) {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.max.both").
                        withStyle(ChatFormatting.AQUA), true);
            } else {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.both").
                        withStyle(ChatFormatting.AQUA), true);
            }
        }
        super.levelUp();
    }
    public void updateMovesFromPacket(byte activePower){
        if (activePower == PowerIndex.BARRAGE_2){
            this.setActivePowerPhase(this.activePowerPhaseMax);
        }
        super.updateMovesFromPacket(activePower);
    }

    /**Bubble Scaffolding, build a ladder overtime somewhat like the Builder blocks in Twilight*/
    public boolean bubbleLadderPlace(){
        if (!this.self.level().isClientSide()){

            Vec2 adjustedDir = new Vec2(this.self.getYHeadRot(),this.self.getXRot());

            Direction gravdir = ((IGravityEntity)this.self).roundabout$getGravityDirection();
            if (gravdir != Direction.DOWN){
                adjustedDir = RotationUtil.rotPlayerToWorld(adjustedDir,gravdir);
            }

            if (adjustedDir.y > 35){
                buildingBubbleScaffoldPos = buildingBubbleScaffoldPos.below();
            } else if (adjustedDir.y < -35){
                buildingBubbleScaffoldPos = buildingBubbleScaffoldPos.above();
            } else {
                buildingBubbleScaffoldPos = buildingBubbleScaffoldPos.relative(Direction.fromYRot(adjustedDir.x));
            }
            if (MainUtil.tryPlaceBlock(this.self,buildingBubbleScaffoldPos,false)){
                boolean heartAttackState = ((StandUser)this.getSelf()).roundabout$getStandSkin() == SoftAndWetEntity.KIRA;
                this.self.level().setBlockAndUpdate(buildingBubbleScaffoldPos, ModBlocks.BUBBLE_SCAFFOLD.defaultBlockState().setValue(BlockStateProperties.TRIGGERED,heartAttackState));
                if (this.self.level().getBlockEntity(buildingBubbleScaffoldPos) instanceof BubbleScaffoldBlockEntity SBE) {
                    SBE.standuser = this.self;
                    SBE.bubbleNo = bubbleNumber;
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT,
                            SoundSource.PLAYERS, 2F, (float) (0.9 + (Math.random() * 0.2)));
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT,
                            SoundSource.PLAYERS, 2F, (float) (0.9 + (Math.random() * 0.2)));
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT,
                            SoundSource.PLAYERS, 2F, (float) (0.9 + (Math.random() * 0.2)));
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT,
                            SoundSource.PLAYERS, 2F, (float) (0.9 + (Math.random() * 0.2)));
                }
            }
        }
        return false;
    }
    public boolean bubbleLadder(){
        setActivePower(PowerIndex.POWER_3);
        this.poseStand(OffsetIndex.GUARD_FURTHER_RIGHT);
        addEXP(1);
        this.attackTimeDuring = 0;
        bubbleScaffoldCount = 0;
        animateStand((byte) StandEntity.FIRST_PUNCH);
        buildingBubbleScaffoldPos = this.self.blockPosition();
        if (this.self.level().getBlockState(this.self.blockPosition()).isSolid()){
            Direction gravdir = ((IGravityEntity)this.self).roundabout$getGravityDirection();
            buildingBubbleScaffoldPos = buildingBubbleScaffoldPos.relative(gravdir.getOpposite());
        }
        return true;
    }
    @Override
    public void updateUniqueMoves() {
        /*Tick through Time Stop Charge*/
        if (this.getActivePower() == PowerIndex.POWER_1_SNEAK) {
            this.updateBubbleCluster();
        } else if (this.getActivePower() == PowerIndex.BARRAGE_2) {
            updateBubbleBarrage();
        } else if (this.getActivePower() == PowerIndex.BARRAGE_CHARGE_2) {
            updateBubbleBarrageCharge();
        } else if (this.getActivePower() == PowerIndex.SNEAK_ATTACK_CHARGE){
            updateKickAttackCharge();
        } else if (this.getActivePower() == PowerIndex.SNEAK_ATTACK){
            updateKickAttack();
        } else if (this.getActivePower() == PowerIndex.POWER_3){
            this.updateBubbleScaffold();
        }
        super.updateUniqueMoves();
    }

    public void updateBubbleBarrageCharge(){
        if (this.attackTimeDuring >= this.getBubbleBarrageWindup()) {
            ((StandUser) this.self).roundabout$tryPower(PowerIndex.BARRAGE_2, true);
        }
    }
    public void updateKickAttack(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring == 5) {
                this.encasementKick();
            }
        }
    }
    @Override
    public float getBarrageDamagePlayer(){
        return 8;
    }

    @Override
    public float getBarrageDamageMob(){
        return 18;
    }
    @Override
    public float getBarrageHitStrength(Entity entity){
        float str = super.getBarrageHitStrength(entity);
        if (str > 0.005F) {
            if (getReducedDamage(entity)) {
                str *= levelupDamageMod((float) ((ClientNetworking.getAppropriateConfig().
                        softAndWetSettings.softAndWetAttackMultOnPlayers * 0.01)));
            } else {
                str *= levelupDamageMod((float) ((ClientNetworking.getAppropriateConfig().
                        softAndWetSettings.softAndWetAttackMultOnMobs * 0.01)));
            }
        }

        if (entity instanceof LivingEntity){
            if (str >= ((LivingEntity) entity).getHealth() && ClientNetworking.getAppropriateConfig().generalStandSettings.barragesOnlyKillOnLastHit){
                if (entity instanceof Player) {
                    str = 0.00001F;
                } else {
                    str = 0F;
                }
            }
        }
        return str;
    }
    @Override
    public float multiplyPowerByStandConfigPlayers(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                softAndWetSettings.softAndWetAttackMultOnPlayers *0.01));
    }

    @Override
    public float multiplyPowerByStandConfigMobs(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                softAndWetSettings.softAndWetAttackMultOnMobs *0.01));
    }

    public float multiplyPowerByStandConfigShooting(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                softAndWetSettings.softAndWetShootingModePower*0.01));
    }
    public float multiplyPowerByStandConfigGoBeyond(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                softAndWetSettings.softAndWetGoBeyondPower*0.01));
    }
    @Override
    public float getPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.26F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(4.0F));
        }
    }

    @Override
    public float getHeavyPunchStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.72F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(5.0F));
        }
    }

    /**pre nerf
     *
     *
     *
     *     public float getPunchStrength(Entity entity){
     *         if (this.getReducedDamage(entity)){
     *             return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.5F));
     *         } else {
     *             return levelupDamageMod(multiplyPowerByStandConfigMobs(4.5F));
     *         }
     *     }
     *
     *
     *     public float getHeavyPunchStrength(Entity entity){
     *         if (this.getReducedDamage(entity)){
     *             return levelupDamageMod(multiplyPowerByStandConfigPlayers(2.2F));
     *         } else {
     *             return levelupDamageMod(multiplyPowerByStandConfigMobs(5.5F));
     *         }
     *     }*/


    public float getExplosiveBubbleStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigShooting(multiplyPowerByStandConfigPlayers(1.4F)));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigShooting(multiplyPowerByStandConfigMobs(4F)));
        }
    }

    public float getItemBubbleStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigShooting(multiplyPowerByStandConfigPlayers(0.2F)));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigShooting(multiplyPowerByStandConfigMobs(2F)));
        }
    }

    public float getPointBlankBubbleStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigShooting(multiplyPowerByStandConfigPlayers(0.5F)));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigShooting(multiplyPowerByStandConfigMobs(2F)));
        }
    }
    public float getGoBeyondStrength(Entity entity){
        if (this.getReducedDamage(entity)){
            return levelupDamageMod(multiplyPowerByStandConfigGoBeyond(multiplyPowerByStandConfigPlayers(11F)));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigGoBeyond(multiplyPowerByStandConfigMobs(40F)));
        }
    }

    public float getKickAttackKnockback(){
        return (((float)this.chargedFinal/(float)getMaxSuperHitTime())*2.85F);
    }
    public float getKickAttackStrength(Entity entity){
        float punchD = this.getPunchStrength(entity)*1.9F+this.getHeavyPunchStrength(entity);
        /**Full charge does much less damage because it's more for moving mobs*/

        if (this.chargedFinal >= getMaxSuperHitTime()){
            punchD*=0.5F;
        }
        if (this.getReducedDamage(entity)){
            return (((float)this.chargedFinal/(float)getMaxSuperHitTime())*punchD);
        } else {
            return (((float)this.chargedFinal/(float)getMaxSuperHitTime())*punchD)+1;
        }
    }

    public void kickAttackImpact(Entity entity){
        this.setAttackTimeDuring(-20);

        if (entity != null && entity.distanceTo(self) > getReach()+0.5F) {
            entity = null;
        }
        if (entity != null) {
            if (chargedFinal < getMaxSuperHitTime()) {
                hitParticlesCenter(entity);
            }

            float pow;
            float knockbackStrength;
            pow = getKickAttackStrength(entity);
            knockbackStrength = getKickAttackKnockback();
            if (StandDamageEntityAttack(entity, pow, 0, this.self)) {
                if (entity instanceof LivingEntity LE) {
                    if (chargedFinal >= getMaxSuperHitTime()) {
                        addEXP(5, LE);
                    } else {
                        addEXP(1, LE);
                    }
                }
                takeDeterminedKnockbackWithY(this.self, entity, knockbackStrength);
            } else {
                if (chargedFinal >= getMaxSuperHitTime()) {
                    knockShield2(entity, getKickAttackKnockShieldTime());

                }
            }

            if (entity instanceof LivingEntity LE && !(LE instanceof Player PE && PE.isCreative())) {
                if (chargedFinal >= getMaxSuperHitTime()) {
                    StandUser SE = ((StandUser) LE);
                    if (!SE.roundabout$isLaunchBubbleEncased()) {
                        float xRot = this.self.getXRot();
                        SE.roundabout$setStoredVelocity(
                                this.self.getForward().normalize().scale(0.13).add(0,0.033f,0)
                        );
                        if (LE.isAlive()) {
                            SE.roundabout$setBubbleLaunchEncased();
                        }

                        if (!this.self.level().isClientSide()) {
                            Vec3 $$2 = LE.getDeltaMovement();
                            float $$4 = (float) Mth.floor(LE.getY());
                            for (int $$8 = 0; (float) $$8 < 1.0F + LE.getBbWidth() * 20.0F; $$8++) {
                                double $$9 = (LE.level().random.nextDouble() * 2.0 - 1.0) * (double) LE.getBbWidth();
                                double $$10 = (LE.level().random.nextDouble() * 2.0 - 1.0) * (double) LE.getBbWidth();

                                Vec3 vec3 = new Vec3($$9,1.0F,$$10);
                                Direction direction = ((IGravityEntity)this.self).roundabout$getGravityDirection();
                                if (direction != Direction.DOWN){
                                    vec3 = RotationUtil.vecPlayerToWorld(vec3,direction);
                                }

                                sendParticlesIfPossible(self.level(),ParticleTypes.SPLASH,
                                        LE.getX() + vec3.x, (double) ($$4 + vec3.y), LE.getZ() + vec3.z,
                                        30, $$2.x, $$2.y, $$2.z, 0.4);
                            }
                        }

                        if (SE instanceof Player && !this.self.level().isClientSide) {
                            ((ServerPlayer) SE).displayClientMessage(Component.translatable("text.roundabout.launch_bubble_encased"), true);
                        }
                        Vec3 storedVec = SE.roundabout$getStoredVelocity();
                        MainUtil.takeLiteralUnresistableKnockbackWithY(LE, storedVec.x, storedVec.y, storedVec.z);
                    }
                }
            }

            int fireCount = 50;
            float firespeed =0.05F;
            if (chargedFinal >= getMaxSuperHitTime()){
                fireCount = 100;
                firespeed =0.1F;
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
        if (entity != null) {
            SE = getKickAttackSound();
            pitch = 1.2F;
        } else {
            SE = ModSounds.PUNCH_2_SOUND_EVENT;
        }

        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), SE, SoundSource.PLAYERS, 0.95F, pitch);
            if (chargedFinal >= getMaxSuperHitTime() && entity instanceof LivingEntity) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.WATER_ENCASE_EVENT, SoundSource.PLAYERS, 1F, pitch);
            }
        }
    }

    @Override
    public void handleStandAttack(Player player, Entity target){
        if (this.getActivePower() == PowerIndex.SNEAK_ATTACK){
            kickAttackImpact(target);
        }
    }
    public SoundEvent getKickAttackSound(){
        return ModSounds.SOFT_AND_WET_KICK_EVENT;
    }
    public int getKickAttackKnockShieldTime(){
        return 40;
    }
    public void encasementKick(){

        if (chargedFinal >= getMaxSuperHitTime()) {
            this.setAttackTimeMax((int) (ClientNetworking.getAppropriateConfig().softAndWetSettings.kickMinimumCooldown + chargedFinal * 1.5));
        } else {
            this.setAttackTimeMax((int) (ClientNetworking.getAppropriateConfig().softAndWetSettings.kickMinimumCooldown + chargedFinal));
        }
        this.setAttackTime(0);
        this.setActivePowerPhase(this.getActivePowerPhaseMax());

        if (this.self instanceof Player){
            if (isPacketPlayer()){
                //Roundabout.LOGGER.info("Time: "+this.self.getWorld().getTime()+" ATD: "+this.attackTimeDuring+" APP"+this.activePowerPhase);
                this.attackTimeDuring = -10;
                C2SPacketUtil.intToServerPacket(PacketDataIndex.INT_STAND_ATTACK,getTargetEntityId());
            }
        } else {
            /*Caps how far out the punch goes*/
            Entity targetEntity = getTargetEntity(this.self,-1);
            kickAttackImpact(targetEntity);
        }
    }
    public void updateKickAttackCharge(){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring >= getMaxSuperHitTime() &&
                    (!(this.getSelf() instanceof Player) || (this.self.level().isClientSide() && isPacketPlayer()))){
                int atd = this.getAttackTimeDuring();
                ((StandUser) this.getSelf()).roundabout$tryIntPower(PowerIndex.SNEAK_ATTACK, true,getMaxSuperHitTime());
                if (this.self.level().isClientSide()){
                    tryIntPowerPacket(PowerIndex.SNEAK_ATTACK,atd);
                }
            }
        }
    }
    int bubbleScaffoldCount = 0;

    public int pauseGrowthTicks = 0;
    public BlockPos buildingBubbleScaffoldPos = BlockPos.ZERO;
    public void updateBubbleScaffold(){
        if (this.self instanceof Player PE && this.self.level().isClientSide()) {
            if (isPacketPlayer()) {
                if (this.attackTimeDuring % 6 == 2) {

                    tryPowerPacket(PowerIndex.POWER_3_EXTRA);
                    bubbleScaffoldCount++;
                    this.setCooldown(PowerIndex.SKILL_3, ClientNetworking.getAppropriateConfig().softAndWetSettings.bubbleScaffoldingCooldown);
                    if (bubbleScaffoldCount >= 10){
                        this.tryPower(PowerIndex.NONE, true);
                        tryPowerPacket(PowerIndex.NONE);
                    }
                }
            }
        }
    }
    public void updateBubbleCluster(){
        if (this.self instanceof Player){
            if (isPacketPlayer()){
                bubbleCheck(true);
            }
        } else {
            bubbleCheck(false);
        }
    }
    public void bubbleCheck(boolean packetPlayer){
        if (this.attackTimeDuring > -1) {
            if (this.attackTimeDuring > 37){
                this.tryPower(PowerIndex.NONE, true);
                if (packetPlayer) {
                    tryPowerPacket(PowerIndex.NONE);
                }
            } else if (this.attackTimeDuring % 3 == 0){
                if (packetPlayer){
                    tryPowerPacket(PowerIndex.POWER_1);
                } else {
                    spawnRandomBubble();
                }
            }
        }
    }

    public boolean spawnRandomBubble(){
        SoftAndWetPlunderBubbleEntity bubble = getPlunderBubble();

        if (bubble != null) {
            bubble.setPlunderType(bubbleType);
            bubble.setSingular(false);
            shootBubbleRandomly(bubble, getBubbleSpeed()); //0.025F
            bubbleListInit();
            this.bubbleList.add(bubble);
            this.getSelf().level().addFreshEntity(bubble);

            if (bubbleType != PlunderTypes.SOUND.id) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT, SoundSource.PLAYERS, 2F, (float) (0.98 + (Math.random() * 0.04)));
            }
        }

        return true;
    }

    public void unloadBubbles(){
        bubbleListInit();
        List<SoftAndWetBubbleEntity> bubbleList2 = new ArrayList<>(bubbleList) {
        };
        if (!bubbleList2.isEmpty()) {
            for (SoftAndWetBubbleEntity value : bubbleList2) {
                if (value.isRemoved() || !value.isAlive() || (this.self.level().isClientSide() && this.self.level().getEntity(value.getId()) == null)) {
                    bubbleList.remove(value);
                } else {
                }
            }
        }
    }

    public int getLowerTicks(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.heatTickDownRate;
    }
    public int getLowerGoBeyondTicks(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.explosiveSpinMeterTickDownRate;
    }
    public int getLowerExplosiveSpinTicks(){
        return ClientNetworking.getAppropriateConfig().softAndWetSettings.explosiveSpinModeTickDownRate;
    }
    @Override
    public void tickPower(){
        unloadBubbles();
        /**Burn through ticks*/

        tickWaterShield();

        if (ouchieTicks > 0){
            ouchieTicks--;
        }
        /**tick down the shooting animtation*/
        if (this.self.level().isClientSide()){
            if (this.self instanceof Player PE) {
                IPlayerEntity ipe = ((IPlayerEntity) PE);
                int pt = ipe.roundabout$getBubbleShotAimPoints();
                if (pt > 0){
                    pt--;
                    ipe.roundabout$setBubbleShotAimPoints(pt);
                }
            }
        }

        if (this.self instanceof Player PE && PE.isCreative()) {
            setShootTicks(0);
        } else if (getPauseGrowthTicks() > 0){
            pauseGrowthTicks-=1;
        } else {
            if (getShootTicks() > 0) {
               setShootTicks(getShootTicks() - getLowerTicks());
            }
        }

        if (this.self instanceof Player PE && PE.isCreative()) {
            if (getGoBeyondCharge()>0) {
                setGoBeyondChargeTicks(0);
            }
        } else {
            if (getGoBeyondCharge()>0){
                if (getInExplosiveSpinMode()){
                    setGoBeyondChargeTicks(getGoBeyondCharge()-getLowerExplosiveSpinTicks());
                } else {
                    setGoBeyondChargeTicks(getGoBeyondCharge()-getLowerGoBeyondTicks());
                }
            }
        }

        super.tickPower();
    }

    public Vec3 BubbleRandomPos(){

        float r1 = (float) (Math.random()*1-0.5F);
        float r2= (float) (Math.random()*0.4-0.2F);
        float r3 = (float) (Math.random()*1-0.5F);
        return this.self.getEyePosition().add(r1,r2,r3);
    }

    @Override
    public boolean dealWithProjectile(Entity ent, HitResult res){
        if (!ent.level().isClientSide()) {
            if (hasWaterShield()) {
                boolean success = false;
                if (ent instanceof AbstractArrow AA) {
                    ItemStack ii = ((IAbstractArrowAccess)ent).roundabout$GetPickupItem();
                    if (!ii.isEmpty() && !ii.isDamageableItem()) {
                        SoftAndWetItemLaunchingBubbleEntity bubble = getItemLaunchingBubble();
                        if (bubble != null){

                            success = true;
                            if (!AA.pickup.equals(AbstractArrow.Pickup.ALLOWED)) {
                                bubble.canGiveYouItem = false;
                            }
                        //SE.setHeldItem(ii.copyAndClear());
                            bubble.setHeldItem(ii.copyAndClear());
                            bubble.setPos(BubbleRandomPos());
                            bubbleListInit();
                            this.bubbleList.add(bubble);
                            this.getSelf().level().addFreshEntity(bubble);
                        }
                    }
                } else if (ent instanceof ThrownObjectEntity TO) {
                    ItemStack ii = TO.getItem();
                    if (!ii.isEmpty()) {
                        SoftAndWetItemLaunchingBubbleEntity bubble = getItemLaunchingBubble();
                        if (bubble != null) {
                            success = true;
                            if (!TO.places) {
                                bubble.canGiveYouItem = false;
                            }
                            bubble.setHeldItem(ii.copyAndClear());
                            bubble.setPos(BubbleRandomPos());
                            bubbleListInit();
                            this.bubbleList.add(bubble);
                            this.getSelf().level().addFreshEntity(bubble);
                        }
                    }
                } else if (ent instanceof ThrownPotion TP) {
                    ItemStack ii = TP.getItem();
                    if (!ii.isEmpty()) {
                        SoftAndWetItemLaunchingBubbleEntity bubble = getItemLaunchingBubble();
                        if (bubble != null) {
                            success = true;
                            if (!(TP.getOwner() == null || TP.getOwner() instanceof Player)) {
                                bubble.canGiveYouItem = false;
                            }
                            //SE.setHeldItem(ii.copyAndClear());
                            bubble.setHeldItem(ii.copyAndClear());
                            bubble.setPos(BubbleRandomPos());
                            bubbleListInit();
                            this.bubbleList.add(bubble);
                            this.getSelf().level().addFreshEntity(bubble);
                        }
                    }
                }

                if (success){
                    playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BUBBLE_PLUNDER_EVENT, SoundSource.PLAYERS, 1.7F, 1.8F);
                    return true;
                }
            }
        }
        return super.dealWithProjectile(ent,res);
    }

    public boolean waterShieldBlockProjectile(Projectile projectile)
    {
        return true;
    }


    public boolean canDoBubbleItemLaunch(){
        if (this.getSelf() instanceof Player P) {
            return !((IPlayerEntity)P).roundabout$getForRealMainHand().isEmpty();
        }
        ItemStack stack = this.getSelf().getMainHandItem();
        return !stack.isEmpty();
    }

    @Override
    public void playFallBraceImpactParticles(){
        sendParticlesIfPossible(self.level(),ModParticles.BUBBLE_POP,
                this.getSelf().getX(), this.getSelf().getOnPos().getY() + 1.1, this.getSelf().getZ(),
                50, 1.1, 0.05, 1.1, 0.4);
        sendParticlesIfPossible(self.level(),ModParticles.BUBBLE_POP,
                this.getSelf().getX(), this.getSelf().getOnPos().getY() + 1.1, this.getSelf().getZ(),
                30, 1, 0.05, 1, 0.4);
    }

    @Override
    public void playFallBraceInitSound(){
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.SUMMON_SOFT_AND_WET_EVENT, SoundSource.PLAYERS, 2.3F, (float) (0.78 + (Math.random() * 0.04)));
    }
    @Override
    public void playFallBraceImpactSounds(){
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BUBBLE_POP_EVENT, SoundSource.PLAYERS, 1.0F, (float) (0.9 + (Math.random() * 0.2)));
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BUBBLE_POP_EVENT, SoundSource.PLAYERS, 1.0F, (float) (0.9 + (Math.random() * 0.2)));
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BUBBLE_POP_EVENT, SoundSource.PLAYERS, 1.0F, (float) (0.9 + (Math.random() * 0.2)));
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BUBBLE_POP_EVENT, SoundSource.PLAYERS, 1.0F, (float) (0.9 + (Math.random() * 0.2)));
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BUBBLE_POP_EVENT, SoundSource.PLAYERS, 1.0F, (float) (0.9 + (Math.random() * 0.2)));
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BUBBLE_POP_EVENT, SoundSource.PLAYERS, 1.0F, (float) (0.9 + (Math.random() * 0.2)));
        playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.BUBBLE_POP_EVENT, SoundSource.PLAYERS, 1.0F, (float) (0.9 + (Math.random() * 0.2)));
    }


    public boolean canBridge(){
        return ((this.self.onGround() && !this.self.isInWater()) || this.self.onClimbable() || (this.self instanceof Player PE && PE.isCreative()));
    }


    public boolean canBigBubble(){
        return ((this.self.onGround() || this.self.isInWater()) || this.self.onClimbable() || (this.self instanceof Player PE && PE.isCreative()));
    }


    @Override public Component getSkinName(byte skinId) {
        return switch (skinId)
        {
            case SoftAndWetEntity.MANGA_SKIN -> Component.translatable("skins.roundabout.soft_and_wet.base");
            case SoftAndWetEntity.BETA_SKIN -> Component.translatable("skins.roundabout.soft_and_wet.beta");
            case SoftAndWetEntity.KING_SKIN -> Component.translatable("skins.roundabout.soft_and_wet.king");
            case SoftAndWetEntity.DROWNED_SKIN -> Component.translatable("skins.roundabout.soft_and_wet.drowned");
            case SoftAndWetEntity.DROWNED_SKIN_2 -> Component.translatable("skins.roundabout.soft_and_wet.drowned_2");
            case SoftAndWetEntity.FIGURE_SKIN -> Component.translatable("skins.roundabout.soft_and_wet.figure");
            case SoftAndWetEntity.STRIPED -> Component.translatable("skins.roundabout.soft_and_wet.striped");
            case SoftAndWetEntity.DEBUT -> Component.translatable("skins.roundabout.soft_and_wet.debut");
            case SoftAndWetEntity.COLORS -> Component.translatable("skins.roundabout.soft_and_wet.colors");
            case SoftAndWetEntity.KIRA -> Component.translatable("skins.roundabout.soft_and_wet.kira");
            case SoftAndWetEntity.GREEN -> Component.translatable("skins.roundabout.soft_and_wet.green");
            case SoftAndWetEntity.KNIGHT -> Component.translatable("skins.roundabout.soft_and_wet.knight");
            case SoftAndWetEntity.MELON -> Component.translatable("skins.roundabout.soft_and_wet.melon");
            case SoftAndWetEntity.MORIOH -> Component.translatable("skins.roundabout.soft_and_wet.morioh");
            case SoftAndWetEntity.ART -> Component.translatable("skins.roundabout.soft_and_wet.art");
            case SoftAndWetEntity.NATURE -> Component.translatable("skins.roundabout.soft_and_wet.nature");
            case SoftAndWetEntity.WHEEL -> Component.translatable("skins.roundabout.soft_and_wet.wheel");
            case SoftAndWetEntity.ACTION -> Component.translatable("skins.roundabout.soft_and_wet.action");
            case SoftAndWetEntity.GREEN_2 -> Component.translatable("skins.roundabout.soft_and_wet.green_2");
            default -> Component.translatable("skins.roundabout.soft_and_wet.light");
        };
    }
    @Override
    public float getPunchLandPitch(){
        return 1.1F + 0.05F * activePowerPhase;
    }
    @Override
    public float getPunchLandLastPitch(){
        return 0.9F;
    }

    @Override
    public SoundEvent getPunchLandSound(){
        return ModSounds.SOFT_HIT_1_EVENT;
    }
    @Override
    public SoundEvent getPunchLandLastSound(){
        return ModSounds.SOFT_HIT_4_EVENT;
    }
    @Override
    public void refreshCooldowns() {
        super.refreshCooldowns();
        this.setGoBeyondChargeTicks(0);
        this.setShootTicks(0);
    }
    @Override
    public void playBarrageEndNoise(float mod, Entity entity){
        if (!this.self.level().isClientSide()) {
            playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.SOFT_HIT_4_EVENT, SoundSource.PLAYERS, 0.95F+mod, 1f);
        }
    }
    public void playBarrageNoise(int hitNumber, Entity entity){
        if (!this.self.level().isClientSide()) {
            if (hitNumber % 2 == 0) {
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.STAND_BARRAGE_HIT_SOFT_EVENT, SoundSource.PLAYERS, 0.9F, (float) (0.9 + (Math.random() * 0.25)));
            }
        }
    }
}

