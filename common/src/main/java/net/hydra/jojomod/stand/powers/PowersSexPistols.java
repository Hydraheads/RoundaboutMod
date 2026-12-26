package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.hud.SexBulletsHudManager;
import net.hydra.jojomod.client.hud.StandHudRender;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.projectile.RoadRollerEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class PowersSexPistols extends NewDashPreset {
    static final byte
            CLIENT_SYNC_REMOVE_TARGET = 100,
            CLIENT_SYNC_ADD_TARGET = 101;
    public void addTargetEntity(LivingEntity LE){
        sexPistolsTarget = LE;
    }

    public LivingEntity sexPistolsTarget = null;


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

        if (desummon) {
            bullets.clear();
        }else {
            initCharacters();
        }
    }

    // prevents running out of bullets in case the projectiles gets destroyed
    // or fail to give the bullet back
    public int bulletsRegenTicks = -1;

    public int getMaxRegenTicks() {
        return 160;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("sexBulletsLeft", bulletsLeft);
        tag.putInt("bulletRegenTicks", bulletsRegenTicks);

        super.addAdditionalSaveData(tag);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        if (tag.contains("sexBulletsLeft")) {
            bulletsLeft = tag.getInt("sexBulletsLeft");
        }
        if (tag.contains("bulletRegenTicks")) {
            bulletsRegenTicks = tag.getInt("bulletRegenTicks");
        }

        super.readAdditionalSaveData(tag);
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {

        if (getTarget() != null && sexPistolsTarget != getTarget() || sexPistolsTarget == null){
            setSkillIcon(context, x, y, 2, StandIcons.SEX_PISTOLS_TARGETING, PowerIndex.SKILL_2);
        }else {
            setSkillIcon(context, x, y, 2, StandIcons.SEX_PISTOLS_TARGET, PowerIndex.SKILL_2);
        }

        setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
    }

    public boolean isAttackIneptVisually(byte activeP, int slot){
        if (slot == 2 && sexPistolsTarget == null && getTarget() == null) {
            return true;
        }
        return super.isAttackIneptVisually(activeP, slot);
    }

    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_2_NORMAL -> {
                targetSelect();
            }
            case SKILL_3_NORMAL-> {
                dash();
            }
        }
    }


    public boolean tryPower(int move, boolean forced) {
        if (move == CLIENT_SYNC_REMOVE_TARGET) { sexPistolsTarget = null; }

        return super.tryPower(move, forced);
    }

    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime){
        if (move == CLIENT_SYNC_ADD_TARGET) {
            Entity target = self.level().getEntity(chargeTime);
            if (target instanceof LivingEntity LE) {
                sexPistolsTarget = LE;
            }
        }

        return super.tryIntPower(move,forced,chargeTime);
    }

    public void targetSelect(){
        //if (sexPistolsTarget == null){
            selectTargetClient();
        //}else{
        //    unselectClient();
        //}
    }


    @Override
    public Component ifWipListDev() {return Component.literal(  "Scary Chat, Igpp, Bungus, Dogael, and The Fem Duck ").withStyle(ChatFormatting.YELLOW);}
    public void selectTargetClient(){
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
        return false;
    }
    public int highlightsEntityColor(Entity ent, Player player){
            return 16776960;
    }
    public void unselectClient(){
        sexPistolsTarget = null;
        tryPower(CLIENT_SYNC_REMOVE_TARGET, true);
        tryPowerPacket(CLIENT_SYNC_REMOVE_TARGET);
        if(this.isClient()) {
            //this.self.playSound(ModSounds.SEX_PISTOLS_DESELECT_EVENT, 0.6F, 0.8F);
            this.self.playSound(ModSounds.JUSTICE_SELECT_EVENT, 0.6F, 0.8F);
        }

    }

    // detection of a shot in the back of a entity
    public static boolean hitFromTheBack(Entity livingEntity, Projectile projectile) {
        float bodyYrot = livingEntity.getYRot() % 360;

        Vec3 lookingDir = new Vec3(
                Mth.sin(bodyYrot * ((float) Math.PI / 180)),
                0,
                -Mth.cos(bodyYrot * ((float) Math.PI / 180))
        ).normalize().scale(-1); // took from purple strangle

        Vec3 bulletPositioning = livingEntity.getPosition(1).subtract(projectile.getPosition(1)).normalize();

        return (lookingDir.distanceTo(bulletPositioning) < 0.6);
    }


    public int bulletsLeft = 6;

    // se bullet piloting system:
    public int getSexBulletsCharged() {
        return bulletsLeft == 0 ? 0 : 1;
    }
    // called when a shot is made, TODO: make a system of when a sex bullet is out, since you only have 6
    public void usedBullets() {
        bulletsLeft--;
        saveDiscAndSync();
    }

    // when a projectile hit a wall or entity
    public void sexBulletsBack(int amount) {
        bulletsLeft = 6;
        saveDiscAndSync();
    }

    public void tickPower() {
        super.tickPower();

        if (sexPistolsTarget != null && (sexPistolsTarget.isRemoved() || sexPistolsTarget.isDeadOrDying())) {
            sexPistolsTarget = null;
        }

        if (bullets != null) {
            for (SexBulletCharacter bullet : bullets) { bullet.tick(); }
        }

        if (bulletsLeft < 6) {
            if (bulletsRegenTicks == -1) {
                bulletsRegenTicks = getMaxRegenTicks();
            }else {
                bulletsRegenTicks--;
                if (bulletsRegenTicks == 0) {
                    bulletsLeft++;

                    if (bulletsLeft >= 6) {
                        bulletsRegenTicks = -1;
                    }else {
                        bulletsRegenTicks = getMaxRegenTicks();
                    }

                    if (!self.level().isClientSide) {
                        saveDiscAndSync();
                    }
                }
            }
        }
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

