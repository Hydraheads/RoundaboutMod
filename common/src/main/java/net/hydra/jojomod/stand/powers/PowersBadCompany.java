package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.StandIndicatorsRenderer;
import net.hydra.jojomod.client.hud.StandHudRender;
import net.hydra.jojomod.entity.BadCompanyClone;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.badCompanyTroops.*;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.index.SoundIndex;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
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
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class PowersBadCompany extends NewDashPreset {
    @Override public boolean isWip(){return true;}
    @Override public Component ifWipListDevStatus(){ return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.GREEN);}
    @Override public Component ifWipListDev(){ return Component.literal("DOGael Arts").withStyle(ChatFormatting.AQUA);}

    public boolean isStandEnabled() {
        return ClientNetworking.getAppropriateConfig().badCompanySettings.enableBadCompany;
    }

    public PowersBadCompany(LivingEntity self) { super(self); }
    @Override public StandPowers generateStandPowers(LivingEntity entity) { return new PowersBadCompany(entity); }

    public boolean canSummonStandAsEntity(){
        return false;
    }

    @Override
    public void onStandSummon(boolean desummon) {
        if (desummon) {
            clearAvailableTargets();

            int cooldown = totalTroopsOut * getUnsummonTickPerTroop();
            setCooldown(PowerIndex.SKILL_4, cooldown);
        }


    }

    private int getUnsummonTickPerTroop() { return 10; }

    public Component getPosName(byte posID){ return Component.empty(); }
    public List<Byte> getPosList(){
        List<Byte> $$1 = Lists.newArrayList();
        return $$1;
    }

    public static final byte
        ANIME_SKIN = 1,
        MANGA_SKIN = 2,
        BETA_SKIN = 3,
        MARINE_SKIN = 4,
        SAND_SKIN = 5,

        TROOP_AMOUNT_SYNC = 60,

        SOLDIER_SUMMON = 50,
        BUNDLE_SUMMON = 51,
        HELICOPTER_SUMMON = 52,
        TANK_SUMMON = 53,
        MINE_PLANT = 54,
        SUMMON_SOUNDS = 55;

    @Override
    public List<Byte> getSkinList() {
        List<Byte> list = Lists.newArrayList();
        list.add(ANIME_SKIN);
        list.add(MANGA_SKIN);
        list.add(BETA_SKIN);
        list.add(MARINE_SKIN);
        list.add(SAND_SKIN);
        return list;
    }


    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putByte("currentMode",currentMode);

        tag.putInt("killedInfantryMen", killedInfantryMen);
        tag.putInt("killedTanks", killedTanks);
        tag.putInt("killedPlanes", killedPlanes);

        tag.putInt("regenInfantryMenTicks", regenInfantryMenTicks);
        tag.putInt("regenTanksTicks", regenTanksTicks);
        tag.putInt("regenPlanesTicks", regenPlanesTicks);

        tag.putString("lastAccessedFormation", lastAccessedFormation);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("currentMode")) { currentMode = tag.getByte("currentMode"); }

        if (tag.contains("killedInfantryMen")) { killedInfantryMen = tag.getInt("killedInfantryMen"); }
        if (tag.contains("killedTanks")) { killedTanks = tag.getInt("killedTanks"); }
        if (tag.contains("killedPlanes")) { killedPlanes = tag.getInt("killedPlanes"); }

        if (tag.contains("regenInfantryMenTicks")) { regenInfantryMenTicks = tag.getInt("regenInfantryMenTicks"); }
        if (tag.contains("regenTanksTicks")) { regenTanksTicks = tag.getInt("regenTanksTicks"); }
        if (tag.contains("regenPlanesTicks")) { regenPlanesTicks = tag.getInt("regenPlanesTicks"); }

        if (tag.contains("lastAccessedFormation")) { lastAccessedFormation = tag.getString("lastAccessedFormation"); }

    }

    /**Override to decide how much experience is needed to levelup in general*/
    @Override
    public int getExpForLevelUp(int currentLevel){
        int amt;
        if (currentLevel == 1){
            amt = 130;
        } else {
            amt = (150+((currentLevel-1)*70));
        }
        amt= (int) (amt*(getLevelMultiplier()));
        return amt;
    }

    /**The maximum level of this particular stand, use your own discretion it can be any number*/
    @Override public byte getMaxLevel(){ return 5; }
    /**Override this in general with leveling stands so you can display generic messages of what each level unlocks*/
    @Override
    public void levelUp(){
        if (!this.getSelf().level().isClientSide() && this.getSelf() instanceof Player PE){
            IPlayerEntity ipe = ((IPlayerEntity) PE);
            byte level = ipe.roundabout$getStandLevel();
            if ( level == 5){
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable(
                                "leveling.roundabout.levelup.max.both_and_troop_limit").
                        withStyle(ChatFormatting.AQUA), true);
            } else if (level == 2 || level == 3 || level == 4){
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.both_and_troop_limit").
                        withStyle(ChatFormatting.AQUA), true);
            }
        }
        super.levelUp();
    }


    public static int getMaxSoldier() { return 60; }
    public static int getMaxTanks() { return 7; }
    public static int getMaxHelicopter() { return 4; }

    public int getAvailableSoldier() { return getMaxSoldier() - (getCreative() ? 0 : killedInfantryMen);}
    public int getAvailableTanks() {return getMaxTanks() - (getCreative() ? 0 : killedTanks); }
    public int getAvailableHelicopter() { return getMaxHelicopter() - (getCreative() ? 0 : killedPlanes); }

    public static int getMaximunTroopLimit() {return 25;} // possible config, note: make sure it is at least 11 cause leveling

    public static int getInfantryMenBundleLevel() {return 2;}
    public static int getShrankTrapLevel() {return 2;}
    public static int getTankLevel() {return 3;}
    public static int getMineAndAutoMineLevel() {return 4;}
    public static int getPlaneLevel() {return 5;}

    public boolean InfantryMenBundleIsLocked() {
        return !canExecuteMoveWithLevel(getInfantryMenBundleLevel());
    }
    public boolean TankIsLocked() { return !canExecuteMoveWithLevel(getTankLevel()); }
    public boolean PlaneIsLocked() { return !canExecuteMoveWithLevel(getPlaneLevel()); }

    public int getTroopLimit() {
        if (!ClientNetworking.getAppropriateConfig().standLevelingSettings.enableStandLeveling) {
            return getMaximunTroopLimit();
        }
        if (self instanceof Player pl) {
            int level;
            boolean skipsCheck = hasGoldenDisc() || pl.isCreative();
            if (!skipsCheck){
                level = ((IPlayerEntity)pl).roundabout$getStandLevel();
            } else {
                level = getMaxLevel();
            }

            if (level == 5) {
                return getMaximunTroopLimit();
            } else if (level == 4) {
                return getMaximunTroopLimit() - 2;
            } else if (level == 3) {
                return getMaximunTroopLimit() - 5;
            } else if (level == 2) {
                return getMaximunTroopLimit() - 8;
            }

            return getMaximunTroopLimit() - 10;
        }
        return getMaximunTroopLimit();
    }

    @Override public Component getSkinName(byte skinId) {

        switch (skinId)
        {
            case ANIME_SKIN -> { return Component.translatable("skins.roundabout.bad_company.anime"); }
            case MANGA_SKIN -> { return Component.translatable("skins.roundabout.bad_company.manga"); }
            case BETA_SKIN -> { return Component.translatable("skins.roundabout.bad_company.beta"); }
            case MARINE_SKIN -> { return Component.translatable("skins.roundabout.bad_company.marine"); }
            case SAND_SKIN -> { return Component.translatable("skins.roundabout.bad_company.sand"); }
        }

        return Component.translatable("skins.roundabout.bad_company.anime");
    }

    public static final byte
            INFANTRYMEN = 0,
            HELICOPTER = 1,
            TANK = 2,
            BUNDLE = 3,
            ALL = 4,
            MINE = 5;

    public BCSoldier getSoldierEntity(boolean bundle) {
        BCSoldier soldier = ModEntities.BAD_COMPANY_SOLDIER.create(self.level());
        if (soldier != null) {
            soldier.setSkin(((StandUser)self).roundabout$getStandSkin());
            soldier.setBundle(bundle);
        }
        return soldier;
    }

    private byte currentMode = INFANTRYMEN;

    private boolean isInfantryMen() { return currentMode == INFANTRYMEN;}
    private boolean isHelicopter() { return currentMode == HELICOPTER;}
    private boolean isTank() { return currentMode == TANK;}

    public BCTank selectedTank = null;

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {

        if (isHoldingSneak()) {
            if (isInfantryMen()) {
                setSkillIcon(context, x, y, 1, StandIcons.BAD_COMPANY_TROOP_WALK, PowerIndex.SKILL_1_SNEAK);
            }else if (isHelicopter()){
                setSkillIcon(context, x, y, 1, StandIcons.BAD_COMPANY_PLANE_WALK, PowerIndex.SKILL_1_SNEAK);
            }else if (isTank()) {
                setSkillIcon(context, x, y, 1, StandIcons.BAD_COMPANY_TANK_WALK, PowerIndex.SKILL_1_SNEAK);
            }
        }else {
            if (isInfantryMen()) {
                setSkillIcon(context, x, y, 1, StandIcons.BAD_COMPANY_TROOP_SELECTED, PowerIndex.SKILL_1);
            }else if (isHelicopter()){
                setSkillIcon(context, x, y, 1, StandIcons.BAD_COMPANY_PLANE_SELECTED, PowerIndex.SKILL_1);
            }else if (isTank()) {
                setSkillIcon(context, x, y, 1, StandIcons.BAD_COMPANY_TANK_SELECTED, PowerIndex.SKILL_1);
            }
        }

        if (isInfantryMen()) {
            if (isHoldingSneak()) {
                setSkillIcon(context, x, y, 2, StandIcons.BAD_COMPANY_BUNDLE_DROP, PowerIndex.NO_CD, getInfantryMenBundleLevel());
                setSkillIcon(context, x, y, 3, StandIcons.BAD_COMPANY_WIP, PowerIndex.NO_CD);
            }else {
                setSkillIcon(context, x, y, 2, StandIcons.BAD_COMPANY_TROOP_DROP, PowerIndex.SKILL_2);
            }
        }
        if (isTank()) {
            if (isHoldingSneak()) {
                Entity target  = MainUtil.getTargetEntity(self,8);
                BCTank targetTank = null;
                if (target instanceof BCTank tank) { targetTank = tank; }

                if (selectedTank == null || targetTank != null && targetTank != selectedTank) {
                    setSkillIcon(context, x, y, 2, StandIcons.BAD_COMPANY_TANK_MINE_SELECT, PowerIndex.NO_CD, getMineAndAutoMineLevel());
                }else if (selectedTank == targetTank) {
                    setSkillIcon(context, x, y, 2, StandIcons.BAD_COMPANY_TANK_MINE_DESELECT, PowerIndex.NO_CD, getMineAndAutoMineLevel());
                }else {
                    setSkillIcon(context, x, y, 2, StandIcons.BAD_COMPANY_TANK_MINE_AIM, PowerIndex.NO_CD, getMineAndAutoMineLevel());
                }

                setSkillIcon(context, x, y, 3, StandIcons.BAD_COMPANY_MINE_PLANT, PowerIndex.NO_CD);
            }else {
                setSkillIcon(context, x, y, 2, StandIcons.BAD_COMPANY_TANK_DROP, PowerIndex.SKILL_2, getTankLevel());
            }
        }
        if (isHelicopter()) {
            if (isHoldingSneak()) {
                setSkillIcon(context, x, y, 2, StandIcons.BAD_COMPANY_WIP, PowerIndex.NO_CD);
                setSkillIcon(context, x, y, 3, StandIcons.BAD_COMPANY_WIP, PowerIndex.NO_CD);
            }else {
                setSkillIcon(context, x, y, 2, StandIcons.BAD_COMPANY_PILOT_MODE, PowerIndex.SKILL_2, getPlaneLevel());
            }
        }

        if (!isHoldingSneak()) {
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
            setSkillIcon(context, x, y, 4, StandIcons.BAD_COMPANY_FORMATION_MAKER, PowerIndex.SKILL_4);
        }else {
            setSkillIcon(context, x, y, 4, StandIcons.BAD_COMPANY_WALK, PowerIndex.SKILL_1_SNEAK);
        }


        super.renderIcons(context, x, y);
    }
    public boolean isAttackIneptVisually(byte activeP, int slot){
        if (isTank() && slot == 2) {
            if (isHoldingSneak()) {
                Entity target  = MainUtil.getTargetEntity(self,8);
                if (selectedTank == null && !(target instanceof BCTank)) { return true; }
            }
        }
        return super.isAttackIneptVisually(activeP, slot);
    }


    public boolean shouldRenderIconEntity(LivingEntity LE) {
        if (LE instanceof BCTroop Troop && Troop.isRechargingClient()) {
            if (this.getSelf() instanceof Player && this.getSelf().distanceToSqr(LE) <= 1024) {
                return true;
            }
        }
        return false;
    }

    public void renderIconEntity(LivingEntity LE, PoseStack matrixStack, MultiBufferSource bufferSource) {
        Minecraft mc = Minecraft.getInstance();
        if (LE instanceof BCSoldier) {
            StandIndicatorsRenderer.renderSimpleIconOnTop(LE, matrixStack, bufferSource, mc.getEntityRenderDispatcher(),
                    0.725F, 0.5f, StandIcons.BAD_COMPANY_AMMUNITION);
        }else {
            StandIndicatorsRenderer.renderSimpleIconOnTop(LE, matrixStack, bufferSource, mc.getEntityRenderDispatcher(),
                    0.045F, 0.15f, StandIcons.BAD_COMPANY_AMMUNITION);
        }
    }

    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_1_NORMAL -> { modeSwitchClient(); }
            case SKILL_1_CROUCH -> { walkForwardsClient(); }

            case SKILL_2_NORMAL-> { sendTroopClient(currentMode); }
            case SKILL_2_CROUCH-> {
                if (isInfantryMen()) { sendTroopClient(BUNDLE); }

                if (isTank()) { selectOrUnselectTank(); }
            }

            case SKILL_3_NORMAL -> { dash(); }
            case SKILL_4_NORMAL -> { openBadCompanyDefense(); }
            case SKILL_4_CROUCH -> { walkAllForwardsClient(); }
        }
    }

    private void selectOrUnselectTank() {
        if (!canExecuteMoveWithLevel(getMineAndAutoMineLevel())) { return; }

        Entity target  = MainUtil.getTargetEntity(self,8);
        BCTank targetTank = null;
        if (target instanceof BCTank tank) { targetTank = tank; }

        if (targetTank != null) {
            if (selectedTank == targetTank) {
                tryIntPowerPacket(PowerIndex.POWER_2_SNEAK, -1);
                selectedTank = null;
            }else {
                tryIntPowerPacket(PowerIndex.POWER_2_SNEAK, targetTank.getId());
                selectedTank = targetTank;
            }
        }else {
            TankMiningClient();
        }
    }

    protected Byte getSummonSound() { return SoundIndex.SUMMON_SOUND; }

    @Override
    public SoundEvent getSoundFromByte(byte soundChoice) {
        if (soundChoice == SoundIndex.SUMMON_SOUND) {
            return ModSounds.BC_SUMMON_EVENT;
        }else if (soundChoice == SOLDIER_SUMMON) {
            return ModSounds.BC_TROOP_SUMMON_EVENT;
        }else if (soundChoice == BUNDLE_SUMMON) {
            return ModSounds.BC_BUNDLE_SUMMON_EVENT;
        }else if (soundChoice == HELICOPTER_SUMMON) {
            return ModSounds.BC_HELICOPTER_SUMMON_EVENT;
        }else if (soundChoice == TANK_SUMMON) {
            return ModSounds.BC_TANK_SUMMON_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }

    public float getSoundVolumeFromByte(byte soundChoice){
        if (soundChoice == SoundIndex.SUMMON_SOUND || soundChoice == SoundIndex.SUMMON_SOUND_2
                || soundChoice == BUNDLE_SUMMON|| soundChoice == SOLDIER_SUMMON
                || soundChoice == HELICOPTER_SUMMON || soundChoice == TANK_SUMMON ) {
            return 0.45f;
        }

        return super.getSoundVolumeFromByte(soundChoice);
    }

    @Override
    public byte getSoundCancelingGroupByte(byte soundChoice) {
        if (soundChoice == TANK_SUMMON || soundChoice == SOLDIER_SUMMON
                || soundChoice == BUNDLE_SUMMON || soundChoice == HELICOPTER_SUMMON) {
            return SUMMON_SOUNDS;
        }

        return super.getSoundCancelingGroupByte(soundChoice);
    }

    HashSet<BCTroop> activeTroops = new HashSet<>();
    public void initActiveTroops() {
        if (activeTroops == null) { activeTroops = new HashSet<>(); }
    }

    private void modeSwitchClient(){
        if (!onCooldown(PowerIndex.SKILL_1)){
            this.self.playSound(ModSounds.BC_UI_SELECT_EVENT, 0.6F, 1.0F);
            setCooldown(PowerIndex.SKILL_1,7);
            tryPowerPacket(PowerIndex.POWER_1);
        }
    }

    public void modeSwitch(){
        setCooldown(PowerIndex.SKILL_1,6);

        currentMode++;
        if (currentMode > TANK){ currentMode = INFANTRYMEN; }

        if (!self.level().isClientSide()){ saveDiscAndSync(); }

        if (self instanceof ServerPlayer pl){
            pl.displayClientMessage(Component.translatable("text.roundabout.bc_troop_select_"+currentMode).withStyle(ChatFormatting.GREEN), true);
        }
    }

    private HashSet<BCTroop> lastWalkedForwardsTroops = new HashSet<>();
    private double lastMarchRot = 0;
    private int lastTroopMarch = 0;

    public void walkForwards(byte type){

        if (lastWalkedForwardsTroops == null) { lastWalkedForwardsTroops = new HashSet<>(); }

        boolean toggleCheck = false;

        if (!lastWalkedForwardsTroops.isEmpty()) {
            for (BCTroop t : lastWalkedForwardsTroops) {
                if (t.marchForwards) {
                    t.stopMarch();
                    toggleCheck = true;
                }
            }
            lastWalkedForwardsTroops.clear();
        }

        if (toggleCheck) { return; }

        setCooldown(PowerIndex.SKILL_1_SNEAK,9);

        HashSet<BCTroop> targets = new HashSet<>();
        initActiveTroops();
        for (BCTroop troop : activeTroops) {
            if (type == ALL) {
                targets.add(troop);
            }else if (isInfantryMen() && troop instanceof BCSoldier) {
                targets.add(troop);
            }else if (isTank() && troop instanceof BCTank) {
                targets.add(troop);
            }else if (isHelicopter() && troop instanceof BCPlane) {
                targets.add(troop);
            }
        }
        if (!targets.isEmpty()) {
            lastTroopMarch = type;
            lastMarchRot = (this.getSelf().getYHeadRot() % 360);
            targets.forEach((t) ->  t.setMarchForwards(lastMarchRot));
            lastWalkedForwardsTroops = targets;
        }

    }

    private void walkForwardsClient(){
        if (!onCooldown(PowerIndex.SKILL_1_SNEAK)){
            this.self.playSound(ModSounds.JUSTICE_SELECT_EVENT, 0.8F, 1.0F);
            setCooldown(PowerIndex.SKILL_1_SNEAK,10);
            tryPowerPacket(PowerIndex.POWER_1_SNEAK);
        }
    }
    private void walkAllForwardsClient(){
        if (!onCooldown(PowerIndex.SKILL_1_SNEAK)){
            this.self.playSound(ModSounds.JUSTICE_SELECT_EVENT, 0.8F, 1.0F);
            setCooldown(PowerIndex.SKILL_1_SNEAK,10);
            tryPowerPacket(PowerIndex.POWER_4_SNEAK);
        }
    }

    private void openBadCompanyDefense() { ClientUtil.openBadCompanyDefenseScreen(); }

    public void sendTroopClient(int id) {
        if (!onCooldown(PowerIndex.SKILL_2)) {
            setCooldown(PowerIndex.SKILL_2,7);

            tryIntPowerPacket(PowerIndex.POWER_2, id);
        }
    }

    private String lastAccessedFormation = "";
    private String activeFormation = "";

    private HashMap<String, Integer> activeFormationPositions = new HashMap<>();
    private void saveInitActivateFormations() {
        if (activeFormationPositions == null) {
            activeFormationPositions = new HashMap<>();
        }
    }

    private void clearActivateFormation() {
        saveInitActivateFormations();
        activeFormationPositions.clear();
    }

    private String getFormationFromMob() {

        // TODO: make formations for each mob :D

        if (self instanceof Zombie) {
            return "";
        }

        return "";
    }

    private void mobAIFormationActivate() {

    }

    public void formationActivateClient(String formation) {
        C2SPacketUtil.badCompanyFormation(formation);
    }

    public void formationActivateServer(String formation) {
        clearActivateFormation();

        for (String list : formation.split("/")) {
            String[] values = list.split(":");
            if (values.length < 2 ) {
                continue;
            }

            int value = Integer.parseInt(values[1]);

            activeFormationPositions.put(values[0], value);
        }

        sendTroopsIntoFormation();
    }

    public void sendTroopsIntoFormation() {

        List<BCSoldier> infantrymen = Lists.newArrayList();
        List<BCSoldier> infantry_bundle = Lists.newArrayList();
        List<BCTank> tank = Lists.newArrayList();
        List<BCPlane> plane = Lists.newArrayList();

        initActiveTroops();

        for (BCTroop troop : activeTroops) {
            if (troop instanceof BCSoldier BCS) {
                if (BCS.getBundle()) { infantry_bundle.add(BCS); }
                else { infantrymen.add(BCS); }
            }else if (troop instanceof BCTank T) {
                tank.add(T);
            }else if (troop instanceof BCPlane P) {
                plane.add(P);
            }
        }

        Vec3 pos = self.position();

        float rotation = ((self.getYHeadRot()+180) % 360 ) * ((float)Math.PI / 180);

        for (String tag : activeFormationPositions.keySet()) {
            int id = activeFormationPositions.get(tag) ;
            Vec3 targetPosition = pos.add(getFormationPositionFromTag(tag).yRot(-rotation));

            BCTroop troop = null;

            if (id == 1) {
                BCSoldier soldier;
                if (!infantrymen.isEmpty()) {
                    soldier = infantrymen.get(0);
                    infantrymen.remove(0);
                }else {
                    soldier = spawnSoldier(false, false);
                    soldier.formationSummonTicks = 3;
                }
                troop = soldier;
            }else if (id == 2) {
                BCSoldier soldier;
                if (!infantry_bundle.isEmpty()) {
                    soldier = infantry_bundle.get(0);
                    infantry_bundle.remove(0);
                }else {
                    soldier = spawnSoldier(true, false);
                    soldier.formationSummonTicks = 3;
                }
                troop = soldier;
            }else if (id == 3) {
                BCTank soldier;
                if (!tank.isEmpty()) {
                    soldier = tank.get(0);
                    tank.remove(0);
                }else {
                    soldier = spawnTank(false);
                }
                troop = soldier;

                if (soldier != null) { soldier.setIsMining(false); }
            }else if (id == 4) {
                BCPlane soldier;
                if (!plane.isEmpty()) {
                    soldier = plane.get(0);
                    plane.remove(0);
                }else {
                    soldier = spawnPlane(false);
                }
                troop = soldier;

                targetPosition.add(0, self.getEyeHeight()+0.55, 0);
            }

            if (troop != null) { troop.setTargetPos(targetPosition); }
        }

        infantrymen.forEach(Entity::discard);
        infantry_bundle.forEach(Entity::discard);
        tank.forEach(Entity::discard);
        plane.forEach(Entity::discard);

        syncTotalTroopsOut();
    }
    public void setLastAccessedFormation(String formation){
        lastAccessedFormation = formation;
        saveDiscAndSync();
    }
    public String getLastUsedFormation() {
        return lastAccessedFormation;
    }

    private boolean detectTroopLimit(int value) {
        if (totalTroopsOut >= getTroopLimit()){
            if (self instanceof Player PL) {
                PL.displayClientMessage(Component.translatable("stand.bad_company.troop_limit").withStyle(ChatFormatting.DARK_GREEN), true);
            }

            return true;
        }
        if ((totalTroopsOut + value) > getTroopLimit()){
            if (self instanceof Player PL) {
                PL.displayClientMessage(Component.translatable("stand.bad_company.not_enought_space").withStyle(ChatFormatting.DARK_GREEN), true);
            }

            return true;
        }
        return false;
    }

    private boolean detectSoldierLimit(boolean bundle) {
        initActiveTroops();
        int activeSoldiers = 0;
        for (BCTroop troop : activeTroops) {
            if (troop instanceof BCSoldier S) {
                activeSoldiers += S.getBundle() ? 6 : 1;
            }
        }
        if (activeSoldiers >= getAvailableSoldier()) {
            if (self instanceof Player PL) {
                PL.displayClientMessage(Component.translatable("stand.bad_company.soldier_limit").withStyle(ChatFormatting.DARK_GREEN), true);
            }

            return true;

        }
        if ((activeSoldiers + (bundle ? 6 : 1)) > getAvailableSoldier()) {
            if (self instanceof Player PL) {
                PL.displayClientMessage(Component.translatable("stand.bad_company.not_enought_space.soldier").withStyle(ChatFormatting.DARK_GREEN), true);
            }

            return true;
        }
        if (self instanceof Player PL) {
            PL.displayClientMessage(Component.translatable("stand.bad_company.total_troops.soldier", (activeSoldiers + (bundle ? 6 : 1)), getAvailableSoldier()).withStyle(ChatFormatting.GREEN), true);
        }
        return false;
    }

    private boolean detectTankLimit() {
        initActiveTroops();
        int activeSoldiers = 0;
        for (BCTroop troop : activeTroops) {
            if (troop instanceof BCTank) {
                activeSoldiers += 1;
            }
        }
        if (activeSoldiers >= getAvailableTanks()) {
            if (self instanceof Player PL) {
                PL.displayClientMessage(Component.translatable("stand.bad_company.tank_limit").withStyle(ChatFormatting.DARK_GREEN), true);
            }

            return true;

        }

        if (self instanceof Player PL) {
            PL.displayClientMessage(Component.translatable("stand.bad_company.total_troops.tank", (activeSoldiers + 1), getAvailableTanks()).withStyle(ChatFormatting.GREEN), true);
        }
        return false;
    }


    private boolean detectPlaneLimit() {
        initActiveTroops();
        int activeSoldiers = 0;
        for (BCTroop troop : activeTroops) {
            if (troop instanceof BCPlane) {
                activeSoldiers += 1;
            }
        }
        if (activeSoldiers >= getAvailableHelicopter()) {
            if (self instanceof Player PL) {
                PL.displayClientMessage(Component.translatable("stand.bad_company.plane_limit").withStyle(ChatFormatting.DARK_GREEN), true);
            }

            return true;

        }

        if (self instanceof Player PL) {
            PL.displayClientMessage(Component.translatable("stand.bad_company.total_troops.plane", (activeSoldiers + 1), getAvailableHelicopter()).withStyle(ChatFormatting.GREEN), true);
        }
        return false;
    }

    private void summonTroop(byte id) {
        checkTotalTroopsOut();

        setCooldown(PowerIndex.SKILL_2,6);

        this.stopSoundsIfNearby(SUMMON_SOUNDS, 100, true);

        BCTroop troop = null;

        if (id == INFANTRYMEN) {
            troop = spawnSoldier(false);
        }else if (id == BUNDLE) {
            troop = spawnSoldier(true);
        }else if (id == HELICOPTER) {
            troop = spawnPlane();
        }else if (id == TANK) {
            troop = spawnTank();
        }

        if (troop != null) {
            if (lastWalkedForwardsTroops == null) { lastWalkedForwardsTroops = new HashSet<>(); }
            if (!lastWalkedForwardsTroops.isEmpty()) {
                boolean isTroopCheck = lastTroopMarch == ALL || (lastTroopMarch == id || (lastTroopMarch == INFANTRYMEN && id == BUNDLE));

                if (isTroopCheck) {
                    troop.setMarchForwards(lastMarchRot);
                    lastWalkedForwardsTroops.add(troop);
                    syncTotalTroopsOut();
                    return;
                }
            }

            float range = 6;

            Vec3 vec3d = this.getSelf().getEyePosition(0);
            Vec3 vec3d2 = this.getSelf().getViewVector(0);
            Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);

            BlockHitResult blockHit = this.getSelf().level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.getSelf()));

            if (blockHit.getType() == HitResult.Type.BLOCK) {
                BlockPos pos = blockHit.getBlockPos();
                BlockState state = self.level().getBlockState(pos.above());
                if (state.isAir()) {
                    if (troop instanceof BCPlane) {
                        troop.setTargetPos(blockHit.getLocation().add(0, 1.3, 0));
                    }else {
                        troop.setTargetPos(blockHit.getLocation());
                    }
                }else {
                    if (troop instanceof BCPlane) {
                        troop.setTargetPos(blockHit.getLocation().add(0, 1.3, 0));
                    }else {
                        double rot = (this.getSelf().getYHeadRot() % 360);
                        troop.setDirection(rot);
                    }
                }
            } else {
                if (troop instanceof BCPlane) {
                    troop.setTargetPos(vec3d3);
                }else {
                    double rot = (this.getSelf().getYHeadRot() % 360);
                    troop.setDirection(rot);
                }
            }
        }
        syncTotalTroopsOut();
    }



    public boolean tryIntPower(int move, boolean forced, int chargeTime){
        if (move == PowerIndex.POWER_2) { summonTroop((byte)chargeTime); }
        if (move == PowerIndex.POWER_2_SNEAK) {
            if (chargeTime == -1) {
                if (selectedTank != null) {
                    selectedTank.setIsMining(false);
                    selectedTank = null;
                }
            } else {
                Entity ent = self.level().getEntity(chargeTime);
                if (ent instanceof BCTank tank) { selectedTank = tank; }
            }
        }

        return super.tryIntPower(move, forced, chargeTime);
    }
    @Override
    public boolean tryPosPower(int move, boolean forced, Vec3 pos) {
        switch (move) {
            case PowerIndex.POWER_2_EXTRA -> {
                if (selectedTank != null) {
                    if (selectedTank.getIsMining()) {
                        selectedTank.setIsMining(false);
                    }else {
                        selectedTank.setIsMining(true,pos);
                    }
                }
            }
        }
        return super.tryPosPower(move, forced, pos);
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == PowerIndex.POWER_1) { modeSwitch(); }
        if (move == PowerIndex.POWER_1_SNEAK) { walkForwards(currentMode); }
        if (move == PowerIndex.POWER_4_SNEAK) { walkForwards(ALL); }

        return super.setPowerOther(move, lastMove);
    }

    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower) {
            case TROOP_AMOUNT_SYNC -> { totalTroopsOut = data; }
        }
    }

    public void TankMiningClient() {
        if (canExecuteMoveWithLevel(getMineAndAutoMineLevel()) && selectedTank != null) {
            Vec3 vec3d = this.getSelf().getEyePosition(0);
            Vec3 vec3d2 = this.getSelf().getViewVector(0);
            Vec3 vec3d3 = vec3d.add(vec3d2.x * 20, vec3d2.y * 20, vec3d2.z * 20);
            BlockHitResult blockHit = this.self.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.self));

            tryPosPowerPacket(PowerIndex.POWER_2_EXTRA, blockHit.getLocation());
            selectedTank = null;
        }
    }


    public boolean holdDownClick = false;

    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (selectedTank != null) {
            if (keyIsDown && !holdDownClick) { TankMiningClient(); }
            holdDownClick = keyIsDown;
        }
        //holdDownClick = keyIsDown;
    }

    private void addTroop(BCTroop troop) {
        troop.setUser(self);
        Vec3 targetPos = self.getPosition(1);

        if (troop instanceof BCPlane) {
            targetPos = self.getEyePosition();
        }
        troop.absMoveTo(
                targetPos.x,
                targetPos.y,
                targetPos.z
        );
        troop.setYRot(self.getYRot());
        self.level().addFreshEntity(troop);
        PowerTypes.copyPlaneOfExisting(self, troop);

        activeTroops.add(troop);
    }

    public BCPlane spawnPlane() { return spawnPlane(true); }
    public BCPlane spawnPlane(boolean sound) {
        if (isClient() || detectTroopLimit(BCPlane.getTroopValue())
                || detectPlaneLimit() || PlaneIsLocked()) { return null; }

        initActiveTroops();
        BCPlane tank = ModEntities.BAD_COMPANY_PLANE.create(self.level());
        if (tank != null) {
            addTroop(tank);
            if (sound) {
                playStandUserOnlySoundsIfNearby(HELICOPTER_SUMMON, 8, false, false);
            }
        }
        return tank;
    }
    public BCTank spawnTank() { return spawnTank(true); }
    public BCTank spawnTank(boolean sound) {
        if (isClient() || detectTroopLimit(BCTank.getTroopValue())
                || detectTankLimit() || TankIsLocked()) { return null; }

        initActiveTroops();
        BCTank tank = ModEntities.BAD_COMPANY_TANK.create(self.level());
        if (tank != null) {
            addTroop(tank);
            if (sound) {
                playStandUserOnlySoundsIfNearby(TANK_SUMMON, 8, false, false);
            }
        }
        return tank;
    }

    public BCSoldier spawnSoldier(boolean bundle) {
        return spawnSoldier(bundle, true);
    }
    public BCSoldier spawnSoldier(boolean bundle, boolean sound) {
        if (isClient() || detectTroopLimit(BCSoldier.getTroopValue())
                || detectSoldierLimit(bundle) || (bundle && InfantryMenBundleIsLocked())) { return null; }

        initActiveTroops();
        BCSoldier soldier = getSoldierEntity(bundle);
        if (soldier != null) {
            addTroop(soldier);
            if (sound) {
                if (bundle) {
                    playStandUserOnlySoundsIfNearby(BUNDLE_SUMMON, 8, false, false);
                } else {
                    playStandUserOnlySoundsIfNearby(SOLDIER_SUMMON, 8, false, false);
                }
            }
        }
        return soldier;
    }

    public void troopRemoved(BCTroop soldier) {
        initActiveTroops();
        activeTroops.remove(soldier);
        lastWalkedForwardsTroops.remove(soldier);
        syncTotalTroopsOut();
    }

    public int killedInfantryMen = 0;
    public int killedTanks = 0;
    public int killedPlanes = 0;

    /** called when the command "replenish" is executed on user*/
    public void onReplenishCommand() {
        killedPlanes = 0;
        killedTanks = 0;
        killedInfantryMen = 0;
        regenInfantryMenTicks = -1;
        regenTanksTicks = -1;
        regenPlanesTicks = -1;

        saveDiscAndSync();
    }

    private int regenInfantryMenTicks = -1;
    private int regenTanksTicks = -1;
    private int regenPlanesTicks = -1;

    public float getPercRegenInfantry() { return (float)regenInfantryMenTicks / getInfantryMenRegenTicks(); }
    public float getPercRegenTank() { return (float)regenTanksTicks / getTankRegenTicks(); }
    public float getPercRegenPlane() { return (float)regenPlanesTicks / getPlaneRegenTicks(); }

    public void troopKilled(BCTroop soldier) {
        if (!getCreative()) {
            if (soldier instanceof BCSoldier S) {
                killedInfantryMen += S.getBundle() ? 6 : 1;
            } else if (soldier instanceof BCTank) {
                killedTanks += 1;
            } else if (soldier instanceof BCPlane) {
                killedPlanes += 1;
            }
        }

        troopRemoved(soldier);
        saveDiscAndSync();
    }

    public boolean troopOnList(BCTroop soldier) {
        initActiveTroops();
        return activeTroops.contains(soldier);
    }

    private int totalTroopsOut = 0;

    public void checkTotalTroopsOut() {
        if (!isClient()) {
            initActiveTroops();
            int amount = 0;
            for (BCTroop T : activeTroops) {
                if (T == null || T.isRemoved()) {
                    activeTroops.remove(T);
                    continue;
                }

                amount += BCTroop.getTroopValue();
            }
            if (totalTroopsOut != amount) {
                totalTroopsOut = amount;
            }
        }
    }

    public void syncTotalTroopsOut() {
        if (!isClient()) {
            initActiveTroops();
            int amount = 0;
            for (BCTroop T : activeTroops) {
                if (T == null || T.isRemoved()) {
                    activeTroops.remove(T);
                    continue;
                }

                amount += BCTroop.getTroopValue();
            }
            if (totalTroopsOut != amount) {
                totalTroopsOut = amount;
                if (this.getSelf() instanceof Player) {
                    S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), TROOP_AMOUNT_SYNC, totalTroopsOut);
                }
            }
        }
    }

    @Override
    public boolean returnFakeStandForHud(){ return this.self != null; }

    @Override
    public StandEntity getStandForHUDIfFake(){
        if (displayStand == null){
            displayStand = getSoldierEntity(false);
        }
        if (this.self instanceof Player PL && ((IPlayerEntity) PL).roundabout$getStandSkin() != displayStand.getSkin()) {
            displayStand = getSoldierEntity(false);
            displayStand.setSkin(((IPlayerEntity) PL).roundabout$getStandSkin());
        }

        // All of this is code to have the idle animation appear.
        if (displayStand != null && this.self != null) {
            if (displayStand instanceof BCSoldier S) {
                S.isDisplay = true;
            }
            StandUser su = (StandUser) this.self;
            displayStand.setUser(this.self);
            displayStand.tickCount = this.self.tickCount;

            displayStand.setAnimation(su.roundabout$getStandAnimation());
            displayStand.setIdleAnimation(su.roundabout$getIdlePos());

            StandEntity realStand = this.getStandEntity(this.self);
            if (realStand != null) {
                displayStand.setPose(realStand.getPose());
                displayStand.setIdleAnimation(realStand.getIdleAnimation());
            }

            displayStand.setupAnimationStates();
        }

        return displayStand;
    }

    @Override
    public boolean replaceHudActively() {
        return ((StandUser)self).roundabout$getActive();
    }

    @Override
    public void getReplacementHUD(GuiGraphics context, Player cameraPlayer, int screenWidth, int screenHeight, int x,
                                  boolean removeNum) {
        StandHudRender.renderBadCompanyHud(context, Minecraft.getInstance(), screenWidth, screenHeight, x,
                totalTroopsOut, getTroopLimit(), StandIcons.JOJO_ICONS_3, 0, 20, 0x7fd355, this);

    }

    // hightlights entity things :0
    public boolean highlightsEntity(Entity ent,Player player) {
        if (MainUtil.getEntityIsTrulyInvisible(ent) || (ent instanceof LivingEntity LE
                && LE.getEffect(MobEffects.INVISIBILITY) != null) || !player.hasLineOfSight(ent)) {
            return false;
        }

        if (isHoldingSneak() && isTank()) {
            if (ent instanceof BCTank T) { return T.getUser() == self; }
        }

        return super.highlightsEntity(ent, player);
    }


    @Override
    public int highlightsEntityColor(Entity ent, Player player){
        if (ent == selectedTank) {
            return 0xffffff;
        }else if (ent instanceof BCTank T) {
            if (T == MainUtil.getTargetEntity(self,8)) {
                if (T.getIsMining()) { return 0x8dfb5c; }
                else { return 0x5c9fae; }
            }

            if (T.getIsMining()) { return 0x1db945; }
            else { return 0x335668; }
        }

        return super.highlightsEntityColor(ent, player);
    }

    private HashMap<String, Vec3> positions = new HashMap<>();

    private Vec3 translatePos(int x, int y) {
        float formationScale = 1.05f;

        return new Vec3(((float) x / 22.0f) * formationScale, 0, ((float) y / 22.0f) * formationScale);
    }

    private void initFormationPositions() {
        if (positions == null) { positions = new HashMap<>(); }

        // center:
        positions.put("center-A", Vec3.ZERO);
        positions.put("center-B", translatePos(-22, 0));
        positions.put("center-C", translatePos(22, 0));
        positions.put("center-D", translatePos(-11, -19));
        positions.put("center-E", translatePos(11, -19));
        positions.put("center-F", translatePos(-11, 19));
        positions.put("center-G", translatePos(11, 19));

        // the green seperated ones
        positions.put("green-A", translatePos(-41, -24));
        positions.put("green-B", translatePos(+41, -24));
        positions.put("green-C", translatePos(-41, +24));
        positions.put("green-D", translatePos(+41, +24));
        positions.put("green-E", translatePos(0, -48));
        positions.put("green-F", translatePos(0, 48));

        // the left attacks!
        positions.put("left-A", translatePos(-82, 0));
        positions.put("left-B", translatePos(-60, 0));
        positions.put("left-C", translatePos(-71, -19));
        positions.put("left-D", translatePos(-71, 19));

        // the right attacks!
        positions.put("right-A", translatePos(82, 0));
        positions.put("right-B", translatePos(60, 0));
        positions.put("right-C", translatePos(71, -19));
        positions.put("right-D", translatePos(71, 19));

        // up attacks!
        positions.put("up_left-A", translatePos(-41, -72));
        positions.put("up_left-B", translatePos(-41+22, -72));
        positions.put("up_left-C", translatePos(-41-11, -72+19));
        positions.put("up_left-D", translatePos(-41+11, -72+19));

        positions.put("up_right-A", translatePos(+41, -72));
        positions.put("up_right-B", translatePos(+41-22, -72));
        positions.put("up_right-C", translatePos(+41+11, -72+19));
        positions.put("up_right-D", translatePos(+41-11, -72+19));

        // down attacks!
        positions.put("down_left-A", translatePos(-41, 72));
        positions.put("down_left-B", translatePos(-41+22, 72));
        positions.put("down_left-C", translatePos(-41-11, 72-19));
        positions.put("down_left-D", translatePos(-41+11, 72-19));

        positions.put("down_right-A", translatePos(+41, 72));
        positions.put("down_right-B", translatePos(+41-22, 72));
        positions.put("down_right-C", translatePos(+41+11, 72-19));
        positions.put("down_right-D", translatePos(+41-11, 72-19));
    }

    private Vec3 getFormationPositionFromTag(String tag) {
        if (positions == null || positions.isEmpty()) {
            initFormationPositions();
        }
        if (positions.containsKey(tag)) { return positions.get(tag); }
        return Vec3.ZERO;
    }

    public void tickPower() {
        super.tickPower();

        updateAvailableTargets();
        tickTroopsRegen();

        /*if (isClient() && self.isCrouching()) {
            if (positions == null || positions.isEmpty()) { initFormationPositions(); }

            saveInitActivateFormations();
            Vec3 pos = self.position().add(0, 1, 0);
            for (String value : positions.keySet()) {
                Vector3f color = new Vector3f(0.8f, 0.6f, 0.6f);

                if (value.contains("center")) {
                    color = new Vector3f(0.5f, 0.5f, 0.8f);
                }else if (value.contains("green")) {
                    color =  new Vector3f(0.6f, 0.8f, 0.6f);
                }

                DebugParticles.drawPoint(self.level(), pos.add(getFormationPositionFromTag(value)), color);
            }
        }*/
    }

    private static int getInfantryMenRegenTicks() { return 70; }
    private static int getTankRegenTicks() { return 100; }
    private static int getPlaneRegenTicks() { return 120; }


    private void tickTroopsRegen() {
        boolean syncClient = false;

        if (killedInfantryMen > 0) {
            if (getCreative()) {
                killedInfantryMen = 0;
                syncClient = true;
            }else {
                regenInfantryMenTicks++;
                if (regenInfantryMenTicks >= getInfantryMenRegenTicks()) {
                    killedInfantryMen--;
                    regenInfantryMenTicks = 0;
                    syncClient = true;
                }
            }
        }else {
            regenInfantryMenTicks = -1;
        }

        if (killedTanks > 0) {
            if (getCreative()) {
                killedTanks = 0;
                syncClient = true;
            }else {
                regenTanksTicks++;
                if (regenTanksTicks >= getTankRegenTicks()) {
                    killedTanks--;
                    regenTanksTicks = 0;
                    syncClient = true;
                }
            }
        }else {
            regenTanksTicks = -1;
        }

        if (killedPlanes > 0) {
            if (getCreative()) {
                killedPlanes = 0;
                syncClient = true;
            }else {
                regenPlanesTicks++;
                if (regenPlanesTicks >= getPlaneRegenTicks()) {
                    killedPlanes--;
                    regenPlanesTicks = 0;
                    syncClient = true;
                }
            }
        }else {
            regenPlanesTicks = -1;
        }

        if (!isClient() && syncClient) { saveDiscAndSync();}
    }

    private HashSet<LivingEntity> availableTargets = new HashSet<>();

    private void initAvailableTargets() {
        if (availableTargets == null) { availableTargets = new HashSet<>(); }
    }

    private void clearAvailableTargets() {
        initAvailableTargets();
        availableTargets.clear();
    }

    private LivingEntity lastTargetCheck = null;


    private void updateAvailableTargets() {
        if (isClient() || self == null || !((StandUser)self).roundabout$getActive()) { return; }

        initAvailableTargets();
        LivingEntity lastHurt = self.getLastHurtMob();

        if (lastHurt != null && lastHurt != lastTargetCheck
                && !lastHurt.isDeadOrDying()
                && !lastHurt.isRemoved()) {
            if (wantsToAttack(lastHurt)) {
                availableTargets.add(lastHurt);
            } else {
                availableTargets.remove(lastHurt);
            }
        }
        lastTargetCheck = lastHurt;

        List<LivingEntity> toRemove = Lists.newArrayList();

        for (LivingEntity entity : availableTargets) {
            if (entity == null || !wantsToAttack(entity)) {
                toRemove.add(entity);
            }else if (entity.isRemoved() || entity.isDeadOrDying()) {
                toRemove.add(entity);
            }
        }
        for (LivingEntity ent : toRemove) { availableTargets.remove(ent); }
    }

    public LivingEntity getAvailableTarget(BCTroop troop) {
        if (troop == null || troop.isRemoved() || troop.isDeadOrDying()
                || self == null || self.isDeadOrDying() || self.isRemoved()) {
            return null;
        }
        initAvailableTargets();

        float rangeSqr = troop.getMaxShootDistance() * troop.getMaxShootDistance();
        float nearestRecord = rangeSqr+1.0f;

        LivingEntity currentTarget = null;

        for (LivingEntity target : availableTargets) {
            float distant = (float)troop.distanceToSqr(target);
            if (distant > rangeSqr || distant > nearestRecord) {

                continue; }

            currentTarget = target;
            nearestRecord = distant;
        }

        return currentTarget;
    }

    public boolean wantsToAttack(LivingEntity target) {
        if (self == null || self == target) return false;

        if (target instanceof StandEntity SE && SE.getUser() == self) {
            return false;
        }

        if (self.isAlliedTo(target)) { return false; }

        if (self instanceof Mob M) { if (M.getTarget() == target) { return true; } }

        if (self instanceof Raider && target instanceof Raider) { return false; }

        if ((self instanceof AbstractVillager || self instanceof IronGolem) && (target instanceof AbstractVillager || target instanceof IronGolem)) {
            return false;
        }

        if ((self instanceof AbstractVillager || self instanceof IronGolem) && (target instanceof Raider)) {
            return true;
        }
        if ((target instanceof AbstractVillager || target instanceof IronGolem) && (self instanceof Raider)) {
            return true;
        }

        if ((target instanceof TamableAnimal TA && TA.isOwnedBy(self)) || (self instanceof TamableAnimal TA1 && TA1.isOwnedBy(target))) {
            return false;
        }

        return true;
    }


    private static final EntityDimensions pilotDimensions = EntityDimensions.fixed(0.5F, 0.5F);

    /// future pilot system:
    public EntityDimensions getEntityDimensions(Pose pose) {return pilotDimensions; }

    BCPlane pilotingPlane = null;
    int pilotingPlaneID = -1;

    BadCompanyClone playerClone = null;

    @Override
    public boolean changingEntityDimensions(Pose pose) { return pilotingPlane != null; }

    public void tickPowerEnd() {
        super.tickPowerEnd();
        if (self != null && pilotingPlane != null && pilotingPlane.isRemoved()) {
            pilotingPlane.absMoveTo(self.getX(), self.getY(), self.getZ(), self.getYHeadRot(), self.getXRot());
        }
    }



}
