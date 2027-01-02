package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.hud.SexBulletsHudManager;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.projectile.RoadRollerEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.CooldownInstance;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.FirearmItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**  for all the coders reading this, please put a simple explanation above the code you made,
 we have fuggin 5 coders on this stand, it'll make everyone's life much easier if you explain
 what your code does, thanks for your comprehension.*/
// i too am in this comment - 88superguy
public class PowersSexPistols extends NewDashPreset {
    static final byte
            CLIENT_SYNC_REMOVE_TARGET = 100,
            CLIENT_SYNC_ADD_TARGET = 101,
            CLIENT_SYNC_PROJECTIlE_BLOCKING = 102,
            CLIENT_SYNC_STRONGER_BULLET = 103;
    private long targetingFinishedTick = Long.MIN_VALUE;

    public LivingEntity sexPistolsTarget = null;
    public boolean isTargeting = false;
    public boolean justFinishedTargeting = false;
    public boolean isProjectileBlocking = false;
    public boolean isAiming = false;
    public boolean isNextBulletStronger = false;

    @Override
    public boolean isSecondaryStand() {return true;}
    public PowersSexPistols(LivingEntity self) {
        super(self);
    }
    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersSexPistols(entity);
    }
    @Override
    public boolean isWip() {return true;}

    @Override
    public Component ifWipListDevStatus() {return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.GREEN);}

    @Override
    public void onStandSummon(boolean desummon) {
        super.onStandSummon(desummon);

        if (desummon) { bullets.clear(); }
        else { initCharacters(); }
    }

    // cooldown system borrowed from tusk

    private static final int BULLET_COOLDOWN = 120;

    public ArrayList<CooldownInstance> bulletCooldowns = new ArrayList<>();
    public int getUsedBullets() {return bulletCooldowns.size();}
    public int getMaxActiveBullets() {return 6-getUsedBullets();}

    private int[] convertCDToArray() {
        int[] ret = new int[bulletCooldowns.size()];
        for(int i=0;i<ret.length;i++) {
            ret[i] = bulletCooldowns.get(i).time;
        }
        return ret;
    }
    private void convertArrayToCD(int[] array) {
        ArrayList<CooldownInstance> ret = new ArrayList<>();
        for(int i : array) {
            ret.add(new CooldownInstance(i,BULLET_COOLDOWN));
        }
        this.bulletCooldowns = ret;
    }
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {

        tag.putIntArray("bulletCooldowns",this.convertCDToArray());
        super.addAdditionalSaveData(tag);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        if (tag.contains("bulletCooldowns")) {
            this.convertArrayToCD(tag.getIntArray("bulletCooldowns"));
        }

        super.readAdditionalSaveData(tag);
    }
//checks if all of the bullets are on cooldown
    public boolean hasBullet() {return getMaxActiveBullets() > 0;}
// adds a cooldown to the pistols
    private void addBulletCooldown(int time) {
        if (this.bulletCooldowns.size() < 6) {
            this.bulletCooldowns.add(new CooldownInstance(time,time));
        }
    }
    public int usedBullets;
    // there is def a better way to do this but i don't know what that would be
    public void useAllBullets(){
        usedBullets = bulletCooldowns.size();
        switch (usedBullets){
            case 0 ->{
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
            }
            case 1 ->{
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
            }
            case 2 ->{
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
            }
            case 3 ->{
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
            }
            case 4 ->{
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
            }
            case 5 ->{
                this.bulletCooldowns.add(new CooldownInstance(BULLET_COOLDOWN,BULLET_COOLDOWN));
            }
            case 6->{

            }
        }

    }
    public void syncIsNextBulletStronger(){
        isNextBulletStronger = false;
        tryIntPowerPacket(CLIENT_SYNC_STRONGER_BULLET, isNextBulletStronger ? 1 : 0);
    }

// counts down the cooldowns on the pistols
    private void tickBullets() {
        for (int i=0;i<this.bulletCooldowns.size();i++) {
            CooldownInstance cd = this.bulletCooldowns.get(i);
            if (cd.time <= 1) {
                this.bulletCooldowns.remove(cd);
            } else {
                cd.time -= 1;
            }
        }
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        if(isAiming){
            if(isNextBulletStronger) {
                setSkillIcon(context, x, y, 1, StandIcons.ON_PLACEHOLDER, PowerIndex.SKILL_1);
            }else{
                setSkillIcon(context, x, y, 1, StandIcons.OFF_PLACEHOLDER, PowerIndex.SKILL_1);
            }
        }

        if (isTargeting){
            setSkillIcon(context, x, y, 2, StandIcons.SEX_PISTOLS_TARGETING, PowerIndex.SKILL_2);
        }else {
            setSkillIcon(context, x, y, 2, StandIcons.SEX_PISTOLS_TARGET, PowerIndex.SKILL_2);
        }
        if (isHoldingSneak()) {
            if (isProjectileBlocking) {
                setSkillIcon(context, x, y, 3, StandIcons.ON_PLACEHOLDER, PowerIndex.SKILL_3);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.OFF_PLACEHOLDER, PowerIndex.SKILL_3);
            }
        }else{
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        }
    }

 /*   public boolean isAttackIneptVisually(byte activeP, int slot){
        if (slot == 2 && sexPistolsTarget == null && getTarget() == null) {
            return true;
        }
        return super.isAttackIneptVisually(activeP, slot);
    }*/

    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_1_NORMAL -> {
                if(isAiming){
                    toggleAStrongerBullet();
                }
            }
            case SKILL_1_CROUCH -> {
                if(isAiming){
                    toggleAStrongerBullet();
                }
            }
            case SKILL_2_NORMAL -> {
                toggleTargetSelectClient();
            }
            case SKILL_3_NORMAL-> {
                dash();
            }
            case SKILL_3_CROUCH -> {
                toggleDamageReduction();
            }
        }
    }
    // toggles isTargeting if there is no target if there is a target it unselects the target
    public void toggleTargetSelectClient(){
        if(sexPistolsTarget != null){
            unselectClient();
        }else {
            if(isTargeting){
                isTargeting = false;
                justFinishedTargeting = true;
            }else{
                isTargeting = true;
            }
        }
    }


    public boolean tryPower(int move, boolean forced) {
        if (move == CLIENT_SYNC_REMOVE_TARGET) { sexPistolsTarget = null; }

        return super.tryPower(move, forced);
    }
// syncs sexPistolsTarget and isProjectileBlocking and isNextBulletStronger to the server
    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime){
        if (move == CLIENT_SYNC_ADD_TARGET) {
            Entity target = self.level().getEntity(chargeTime);
            if (target instanceof LivingEntity LE) {
                sexPistolsTarget = LE;
            }
        }
        if (move == CLIENT_SYNC_PROJECTIlE_BLOCKING){
            isProjectileBlocking = chargeTime != 0;
        }
        if (move == CLIENT_SYNC_STRONGER_BULLET){
            isNextBulletStronger = chargeTime != 0;
        }

        return super.tryIntPower(move,forced,chargeTime);
    }
    //
    private void markTargetingFinshed(){
        justFinishedTargeting = true;
        targetingFinishedTick = self.level().getGameTime();
    }
    // does not allow you to attack with left click if the user is targeting
    @Override
    public boolean interceptAttack(){
        return justFinishedTargeting || isTargeting && (targetingFinishedTick == self.level().getGameTime());
    }
    // runs targetselectclient if in targeting mode and there is a target
    boolean holdAttack = false;
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (keyIsDown) {
            if (!holdAttack) {
                holdAttack = true;
                if (isTargeting) {
                    Entity target = getTarget();
                    if (target != null) {
                        if (target.is(this.sexPistolsTarget)) {
                            unselectClient();
                        } else {
                            TargetSelectClient();
                            isTargeting = false;
                            markTargetingFinshed();
                        }
                    }
                }
            }
        } else if (holdAttack) {
            holdAttack = false;
        }
    }
    @Override
    public Component ifWipListDev() {return Component.literal(  "Scary Chat, Igpp, Bungus, Dogael, and The Fem Duck ").withStyle(ChatFormatting.YELLOW);}
    // adds the result of getTarget to the sexPistolsTarget variable
    public void TargetSelectClient(){
        Entity TE = getTarget();
        if (TE != null) {
            if(TE instanceof LivingEntity LE) {
                if (LE.equals(sexPistolsTarget)) {
                    unselectClient();
                }else {
                    sexPistolsTarget = LE;
                    int id = LE.getId();
                    tryIntPower(CLIENT_SYNC_ADD_TARGET, true, id);
                    tryIntPowerPacket(CLIENT_SYNC_ADD_TARGET, id);
                    if (this.isClient()) {
                        //this.self.playSound(ModSounds.SEX_PISTOLS_SELECT_EVENT, 0.6F, 0.8F);
                        this.self.playSound(ModSounds.JUSTICE_SELECT_ATTACK_EVENT, 0.6F, 0.8F);
                    }
                }
            }
        }else {
            unselectClient();
        }
    }
    // gets the entity the user is looking at if it is with in  25 blocks
    private Entity getTarget() {
        Entity target = MainUtil.getTargetEntity(this.getSelf(),100,10);
        if (target instanceof LivingEntity LE) {
            if (LE.isInvisible() || LE instanceof RoadRollerEntity || LE.isDeadOrDying() || LE.isRemoved() || !LE.isAlive() || LE instanceof StandEntity || LE instanceof Player p && (p.isCreative() || p.isSpectator()) || LE instanceof FallenMob) {
                return null;
            }
            if (LE.distanceTo(self) > 25 && !(sexPistolsTarget != null && sexPistolsTarget.is(LE))){
                return null;
            }
        }
        return target;
    }
    // decides if the entity should be highlighted
    @Override
    public boolean highlightsEntity(Entity entity,Player player){
        if (sexPistolsTarget == entity && self.hasLineOfSight(entity) && !entity.isInvisible() && !(entity instanceof RoadRollerEntity) ) {
            if (self != null) {
                Entity TE = getTarget();
                if (TE != null && TE.is(entity)) {
                    if (TE instanceof LivingEntity) {
                        if (TE.isInvisible() || TE instanceof RoadRollerEntity || TE.isRemoved() || !TE.isAlive() || TE instanceof StandEntity || TE instanceof Player p && (p.isCreative() || p.isSpectator()) || TE instanceof FallenMob) {
                            return false;
                        }
                        if (TE.distanceTo(self) > 25 && !(sexPistolsTarget != null && sexPistolsTarget.is(TE))) {
                            return false;
                        }
                        return true;
                    }
                }
                if (TE instanceof LivingEntity LE) {
                    if (this.sexPistolsTarget == entity) {
                        if (!(LE instanceof StandEntity) && !LE.isInvisible() && LE instanceof LivingEntity && !(LE instanceof RoadRollerEntity)) {
                            if (LE instanceof Player p && (p.isCreative() || p.isSpectator())) {
                                return false;
                            }
                            return true;
                        }
                    }
                }
            }
            if (this.sexPistolsTarget == entity && self.hasLineOfSight(entity) && !entity.isInvisible() && !(entity instanceof RoadRollerEntity)) {
                return true;
            }
        }
        Entity TE = getTarget();
        if (TE != null && TE.is(entity) && isTargeting) {
            if (TE instanceof LivingEntity) {
                if (TE.isInvisible() || TE instanceof RoadRollerEntity || TE.isRemoved() || !TE.isAlive() || TE instanceof StandEntity || TE instanceof Player p && (p.isCreative() || p.isSpectator()) || TE instanceof FallenMob) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
    // decides the color entity are highlighted in
    public int highlightsEntityColor(Entity ent, Player player){
        Entity TE = getTarget();
        if (TE != null && TE.is(ent) && isTargeting) {
                return 14359328;
            }
            return 16776960;
    }
    // unselects the target
    public void unselectClient(){
        sexPistolsTarget = null;
        tryPower(CLIENT_SYNC_REMOVE_TARGET, true);
        tryPowerPacket(CLIENT_SYNC_REMOVE_TARGET);
        if(this.isClient()) {
            //this.self.playSound(ModSounds.SEX_PISTOLS_DESELECT_EVENT, 0.6F, 0.8F);
            this.self.playSound(ModSounds.JUSTICE_SELECT_EVENT, 0.6F, 0.8F);
        }

    }
    // summons a sex pistol to grab a item
  /*  public void bubbleShot(){
        SexPistolsProjectileEntity pistol = getPistolsItemGrab();
        if (hasBullet()){

            if (pistol != null) {
                this.setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().softAndWetSettings.basicBubbleShotCooldown);

                this.poseStand(OffsetIndex.FOLLOW);
                this.setAttackTimeDuring(-10);
                this.setActivePower(PowerIndex.POWER_2);
              /*  shootBubbleSpeed(pistol, getBubbleSpeed());
                bubbleListInit();
                this.bubbleList.add(pistol);
                this.getSelf().level().addFreshEntity(pistol);

                if (bubbleType != PlunderTypes.SOUND.id) {
                    playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.BUBBLE_CREATE_EVENT, SoundSource.PLAYERS, 2F, (float) (0.98 + (Math.random() * 0.04)));
                }*//*
            }
        }
    }*/
 /*  public SexPistolsProjectileEntity getPistolsItemGrab(){
        SexPistolsProjectileEntity pistol = new SexPistolsProjectileEntity(this.self,this.self.level());
        pistol.absMoveTo(this.getSelf().getX(), this.getSelf().getY(), this.getSelf().getZ());
        pistol.setUser(this.self);
        pistol.setOwner(this.self);
        return pistol;
    }*/

    // detection of a shot in the back of a entity
    public static boolean hitFromTheBack(Entity livingEntity, Projectile projectile) {
        /*float bodyYrot = livingEntity.getYRot() % 360;

        Vec3 lookingDir = new Vec3(
                Mth.sin(bodyYrot * ((float) Math.PI / 180)),
                0,
                -Mth.cos(bodyYrot * ((float) Math.PI / 180))
        ).normalize().scale(-1); // took from purple strangle

        Vec3 bulletPositioningUnhand = livingEntity.getPosition(1).subtract(projectile.getPosition(1));

       //Vec3 bulletPositioningUnhand = projectile.getDeltaMovement();

        Vec3 bulletPositioning = new Vec3(bulletPositioningUnhand.x, 0, bulletPositioningUnhand.y).normalize();

        Roundabout.LOGGER.info("Back Stab check: " + (lookingDir.distanceTo(bulletPositioning)));

        return (lookingDir.distanceTo(bulletPositioning) < 0.55);*/
        // safety
        if (livingEntity == null || projectile == null) { return false; }

        Vec3 $$4 = projectile.getPosition(1);
        Vec3 $$5 = livingEntity.getViewVector(1.0F);
        Vec3 $$6 = $$4.vectorTo(livingEntity.position()).normalize();
        $$6 = new Vec3(-$$6.x, 0.0F, -$$6.z);

        return $$6.dot($$5) < (double) 0.0F;
    }


    // se bullet piloting system:
    public int getSexBulletsCharged() {
        return hasBullet() ? 1 : 0;
    }
    // called when a shot is made,
    public void usedBullets() {
        addBulletCooldown(BULLET_COOLDOWN);
        saveDiscAndSync();
    }

    public void tickPower() {
        super.tickPower();
        tickBullets();
        if (sexPistolsTarget != null && (sexPistolsTarget.isRemoved() || sexPistolsTarget.isDeadOrDying())) {
            sexPistolsTarget = null;
        }
        if (justFinishedTargeting && targetingFinishedTick != self.level().getGameTime()) {
            justFinishedTargeting = false;
        }
        if (bullets != null) {
            for (SexBulletCharacter bullet : bullets) { bullet.tick(); }
        }
        //to check if the player is holding right click
        if (this.self instanceof Player p){
            ItemStack usedItem = p.getUseItem();
            if(usedItem.getItem() instanceof FirearmItem){
             isAiming = true;
            }else {
                isAiming = false;
            }
        }else {
            isAiming = false;
        }

    }
    private Player user = (Player)this.getSelf();
    // toggles damage reduction
    public void toggleDamageReduction(){
        isProjectileBlocking = !isProjectileBlocking;
        tryIntPowerPacket(CLIENT_SYNC_PROJECTIlE_BLOCKING, isProjectileBlocking ? 1 : 0);
    }
    //toggles the boolean isNextBulletStronger for the move Z while aiming
    public void toggleAStrongerBullet(){
        isNextBulletStronger = !isNextBulletStronger;
        tryIntPowerPacket(CLIENT_SYNC_STRONGER_BULLET, isNextBulletStronger ? 1 : 0);
    }
    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas){
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        int startPos = -8;
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+80,0, "ability.roundabout.sex_pistols_passive_1",
                "instruction.roundabout.passive", StandIcons.ON_PLACEHOLDER,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+99,0, "ability.roundabout.sex_pistols_passive_2",
                "instruction.roundabout.passive", StandIcons.ON_PLACEHOLDER,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20+startPos,topPos+118,0, "ability.roundabout.sex_pistols_passive_3",
                "instruction.roundabout.passive", StandIcons.ON_PLACEHOLDER,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+80,0, "ability.roundabout.sex_pistols_passive_4",
                "instruction.roundabout.passive", StandIcons.ON_PLACEHOLDER,0,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+99,0, "ability.roundabout.sex_pistols_send_item",
                "instruction.roundabout.press_skill", StandIcons.ON_PLACEHOLDER,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39+startPos,topPos+118,0, "ability.roundabout.sex_pistols_item_kick",
                "instruction.roundabout.press_skill_crouch", StandIcons.ON_PLACEHOLDER,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+80,0, "ability.roundabout.sex_pistols_shot_empower",
                "instruction.roundabout.press_skill_aiming", StandIcons.ON_PLACEHOLDER,1,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+99,0, "ability.roundabout.sex_pistols_target_select",
                "instruction.roundabout.press_skill", StandIcons.SEX_PISTOLS_TARGETING,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58+startPos,topPos+118,0, "ability.roundabout.sex_pistols_item_grab",
                "instruction.roundabout.press_skill_crouch", StandIcons.ON_PLACEHOLDER,2,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+80,0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+99,0, "ability.roundabout.sex_pistols_projectile_blocking",
                "instruction.roundabout.press_skill_crouch", StandIcons.ON_PLACEHOLDER,3,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77+startPos,topPos+118,0, "ability.roundabout.sex_pistols_feed",
                "instruction.roundabout.press_skill", StandIcons.ON_PLACEHOLDER,4,level,bypas));
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96+startPos,topPos+80,0, "ability.roundabout.sex_pistols_recon",
                "instruction.roundabout.press_skill_crouch", StandIcons.ON_PLACEHOLDER,4,level,bypas));
        return $$1;
    }


    /** "TAMAGOCHI" CODE DOWN BELLOW! please let only "tamagochi" code below here **/


    @Override
    public boolean replaceHudActively() {
        return ((StandUser)self).roundabout$getActive();
    }

    @Override
    public void getReplacementHUD(GuiGraphics context, Player cameraPlayer, int screenWidth, int screenHeight, int x,
                                  boolean removeNum) {
        SexBulletsHudManager.render(context, cameraPlayer, screenWidth, screenHeight, x, this);
    }


    public HashSet<SexBulletCharacter> bullets = new HashSet<>();

    public void initCharacters() {
        if (bullets == null) {bullets = new HashSet<>();}
        bullets.clear();

        bullets.add(new SexBulletCharacter(SexBulletCharacter.NUMBA1, 0, 0));
        bullets.add(new SexBulletCharacter(SexBulletCharacter.NUMBA2, 40, 0));
    }

    public static class SexBulletCharacter {
        public static final byte
            NUMBA1 = 0,
            NUMBA2 = 1,
            NUMBA3 = 2,
            NUMBA4 = 3,
            NUMBA5 = 4,
            NUMBA6 = 5,
            NUMBA7 = 6,

            IDLE = 0,
            JUMPY = 1,
            WALKING_RIGHT = 2,
            WALKING_LEFT = 3;


        public int positionX = 0;
        public int positionY = 0;

        final byte id;
        public byte currentAction = IDLE;

        public int tickCount = 0;

        public SexBulletCharacter(byte id, int x, int y) {
            this.id = id;
            positionX = x;
            positionY = y;
        }

        public void setAction(byte action) {
            tickAnimationStart = tickCount;
            currentAction = action;
        }

        public void tick() {
            tickCount++;
        }

        private int tickAnimationStart = 0;

        public int getAnimationTicks() { return tickCount - tickAnimationStart; }
    }



}

