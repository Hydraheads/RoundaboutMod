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
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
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
        if (sexPistolsTarget == null){
            sexPistolsTarget = new ArrayList<>();
        }
        sexPistolsTarget.add(LE);
    }
    public void removeTargetEntities(LivingEntity LE) {
        if (sexPistolsTarget == null) {
            sexPistolsTarget = new ArrayList<>();
        }
        sexPistolsTarget.remove(LE);
    }
    public List<LivingEntity> sexPistolsTarget = new ArrayList<>();
    public boolean isTargeting = false;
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


    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        if (isTargeting){setSkillIcon(context, x, y, 2, StandIcons.SEX_PISTOLS_TARGETING, PowerIndex.SKILL_2);
        }else {setSkillIcon(context, x, y, 2, StandIcons.SEX_PISTOLS_TARGET, PowerIndex.SKILL_2);}
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        super.renderIcons(context, x, y);
    }
    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_2_NORMAL -> {
                targetSelectToggle();
            }
            case SKILL_3_NORMAL-> {
                dash();
            }
        }
    }


    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime){
        if (move == CLIENT_SYNC_ADD_TARGET) {
            Entity target = self.level().getEntity(chargeTime);
            if (target instanceof LivingEntity LE) {
                this.addTargetEntity(LE);
            }
        }else if (move == CLIENT_SYNC_REMOVE_TARGET) {
            Entity target = self.level().getEntity(chargeTime);
            if (target instanceof LivingEntity LE) {
                this.removeTargetEntities(LE);
            }
        }

        return super.tryIntPower(move,forced,chargeTime);
    }

    public void targetSelectToggle(){ isTargeting = !isTargeting; }

    boolean holdAttack = false;
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        if (keyIsDown) {
            if (!holdAttack) {
                holdAttack = true;
                if (isTargeting == true) {
                    if(!this.sexPistolsTarget.contains(getTarget())){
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
    @Override
    public Component ifWipListDev() {return Component.literal(  "Scary Chat, Igpp, Bungus, Dogael, and The Trans-fem Duck ").withStyle(ChatFormatting.YELLOW);}
    public void selectTargetClient(){
        Entity TE = getTarget();
        if (TE != null) {
            if(TE instanceof LivingEntity LE) {
                    sexPistolsTarget.clear();
                    this.addTargetEntity(LE);
                    int id = LE.getId();
                    tryIntPower(CLIENT_SYNC_ADD_TARGET, true, id);
                    tryIntPowerPacket(CLIENT_SYNC_ADD_TARGET, id);
                    if(this.isClient()) {
                        this.self.playSound(ModSounds.JUSTICE_SELECT_EVENT, 1F, 0.8F);
                    }

            }
        }
    }
    private Entity getTarget() {
        Entity target = MainUtil.getTargetEntity(this.getSelf(),100,10);
        if (target instanceof LivingEntity LE) {
            if (LE.isInvisible() || LE instanceof RoadRollerEntity || LE.isDeadOrDying() || LE.isRemoved() || !LE.isAlive() || LE instanceof StandEntity || LE instanceof Player p && (p.isCreative() || p.isSpectator()) || LE instanceof FallenMob) {
                return null;
            }
            if (LE.distanceTo(self) > 15 && !(sexPistolsTarget != null && sexPistolsTarget.contains(LE))){
                return null;
            }
        }
        return target;
    }
    @Override
    public boolean highlightsEntity(Entity entity,Player player){
        if(isTargeting) {
            if (self != null) {
                Entity TE = getTarget();
                if (TE != null && TE.is(entity)) {
                    if (TE instanceof LivingEntity) {
                        if (TE.isInvisible() || TE instanceof RoadRollerEntity || TE.isRemoved() || !TE.isAlive() || TE instanceof StandEntity || TE instanceof Player p && (p.isCreative() || p.isSpectator()) || TE instanceof FallenMob) {
                            return false;
                        }
                        if (TE.distanceTo(self) > 15 && !(sexPistolsTarget != null && sexPistolsTarget.contains(TE))) {
                            return false;
                        }
                        return true;
                    }
                }
            }
            Entity TE = getTarget();
            if (TE instanceof LivingEntity LE) {
                if (this.sexPistolsTarget.contains(entity)) {
                    if (!(LE instanceof StandEntity) && !LE.isInvisible() && LE instanceof LivingEntity && !(LE instanceof RoadRollerEntity)) {
                        if (LE instanceof Player p && (p.isCreative() || p.isSpectator())) {
                            return false;
                        }
                        return true;
                    }
                }
            }
                }if (this.sexPistolsTarget.contains(entity) && self.hasLineOfSight(entity) && !entity.isInvisible() && !(entity instanceof RoadRollerEntity)) {
                return true;
            }

        return false;
    }
    public int highlightsEntityColor(Entity ent, Player player){
        Entity TE = getTarget();
        if(sexPistolsTarget.contains(ent) && TE != null && TE.is(ent)) {
            return 16764674;
        } else if (sexPistolsTarget.contains(ent) && self.hasLineOfSight(ent) && !ent.isInvisible() && !(ent instanceof RoadRollerEntity) ){
            return 8219136;
        } else {
            return 16776960;
        }
    }
    public void unselectClient(){
        Entity TE = getTarget();
        if (TE != null) {
            if (TE instanceof LivingEntity LE) {
                if(sexPistolsTarget.contains(LE)) {
                    this.removeTargetEntities(LE);
                    tryIntPower(CLIENT_SYNC_REMOVE_TARGET, true, LE.getId());
                    tryIntPowerPacket(CLIENT_SYNC_REMOVE_TARGET, LE.getId());
                    if(this.isClient()) {
                        this.self.playSound(ModSounds.JUSTICE_SELECT_ATTACK_EVENT, 1F, 0.8F);
                    }
                }
            }
        }
    }

    public void tickPower() {
        super.tickPower();

        if (bullets != null) {
            for (SexBulletCharacter bullet : bullets) { bullet.tick(); }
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

