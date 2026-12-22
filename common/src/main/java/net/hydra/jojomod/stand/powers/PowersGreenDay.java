package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IGravityEntity;
import net.hydra.jojomod.access.IPermaCasting;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.stand.GreenDayEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.substand.LeftSeperatedArmEntity;
import net.hydra.jojomod.entity.substand.MoldSporesEntity;
import net.hydra.jojomod.entity.substand.SeperatedArmEntity;
import net.hydra.jojomod.entity.substand.SeperatedLegsEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.PermanentZoneCastInstance;
import net.hydra.jojomod.event.index.OffsetIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.index.SoundIndex;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;

import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.visagedata.VisageData;
import net.hydra.jojomod.item.JackalRifleItem;
import net.hydra.jojomod.item.MaskItem;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.item.TommyGunItem;
import net.hydra.jojomod.particles.ColorParticleOptions;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewPunchingStand;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SculkChargeParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.FlyingMob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AirItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.*;

public class PowersGreenDay extends NewPunchingStand {
    public PowersGreenDay(LivingEntity self) {super(self);}




    public boolean tryPower(int move, boolean forced) {
        return super.tryPower(move, forced);
    }


    @Override
    public StandEntity getNewStandEntity() {
        return standSkin != BETA ? ModEntities.GREEN_DAY.create(this.getSelf().level()) : ModEntities.GREEN_DAY_BETA.create(this.getSelf().level());
    }



    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersGreenDay(entity);
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas) {

        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20,topPos+80,0, "ability.roundabout.punch",
                "instruction.roundabout.press_attack", StandIcons.GREEN_DAY_PUNCH,1,level,bypas));
        // charge fire
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20, topPos+118,0, "ability.roundabout.guard",
                "instruction.roundabout.hold_block", StandIcons.GREEN_DAY_GUARD,0,level,bypas));
        // burst fire
        $$1.add(drawSingleGUIIcon(context,18,leftPos+20,topPos+99,0, "ability.roundabout.barrage",
                "instruction.roundabout.barrage", StandIcons.GREEN_DAY_BARRAGE,2,level,bypas));
        // manual scope
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39,topPos+80,4, "ability.roundabout.gd_punch_left",
            "instruction.roundabout.press_skill", StandIcons.GREEN_DAY_MOLD_PUNCH_RIGHT,1,level,bypas));
        // charge fire
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39, topPos+118,4, "ability.roundabout.gd_return_left",
                "instruction.roundabout.press_skill_crouch", StandIcons.GREEN_DAY_ARM_RETURN_RIGHT,1,level,bypas));
        // burst fire
        $$1.add(drawSingleGUIIcon(context,18,leftPos+39,topPos+99,5, "ability.roundabout.gd_spin_left",
                "instruction.roundabout.press_skill_block", StandIcons.GREEN_DAY_MOLD_SPIN_RIGHT,1,level,bypas));
        // place ratt
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+80,3, "ability.roundabout.gd_punch_right",
                "instruction.roundabout.press_skill", StandIcons.GREEN_DAY_MOLD_PUNCH_LEFT,2,level,bypas));
        // place burst
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+118,3, "ability.roundabout.gd_return_right",
                "instruction.roundabout.press_skill_crouch", StandIcons.GREEN_DAY_ARM_RETURN_LEFT,2,level,bypas));
        // place auto
        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+99,5, "ability.roundabout.gd_spin_right",
                "instruction.roundabout.press_skill_block", StandIcons.GREEN_DAY_MOLD_SPIN_LEFT,2,level,bypas));
        // dodge
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77,topPos+80,0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypas));
        // passive
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77,topPos+99,0, "ability.roundabout.vault",
                "instruction.roundabout.press_skill_air", StandIcons.GREEN_DAY_VAULT,3,level,bypas));
        // bucket passive
        $$1.add(drawSingleGUIIcon(context,18,leftPos+77,topPos+118,2, "ability.roundabout.gd_mold_leap",
                "instruction.roundabout.press_skill_crouch", StandIcons.GREEN_DAY_MOLD_LEAP,3,level,bypas));
        // ratt leap
        $$1.add(drawSingleGUIIcon(context,18,leftPos+96,topPos+80,0, "ability.roundabout.gd_mold_spread",
                "instruction.roundabout.press_skill", StandIcons.GREEN_DAY_MOLD_SPREAD,4,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+96,topPos+99,0, "ability.roundabout.gd_pardon",
                "instruction.roundabout.press_skill_crouch", StandIcons.GREEN_DAY_PARDON,4,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+96,topPos+118,2, "ability.roundabout.gd_stitch",
                "instruction.roundabout.press_skill_block", StandIcons.GREEN_DAY_STITCH,4,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+115,topPos+80,0, "ability.roundabout.gd_mold_field",
                "instruction.roundabout.passive", StandIcons.GREEN_DAY_MOLD_FIELD,4,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+115,topPos+99,0, "ability.roundabout.gd_mold_off",
                "instruction.roundabout.press_skill_block", StandIcons.GREEN_DAY_MOLD_OFF,4,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+115,topPos+118,0, "ability.roundabout.mining",
                "instruction.roundabout.hold_attack", StandIcons.GREEN_DAY_MINING,0,level,bypas));



        return $$1;
    }

    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        if(slot == 1){
            return ((this.self.isCrouching() || isHoldingSneak()) && HasMainArm && canExecuteMoveWithLevel(4));
        }
        if(slot == 2){
            return ((this.self.isCrouching() || isHoldingSneak()) && HasOffHand && canExecuteMoveWithLevel(3));
        }
        return super.isAttackIneptVisually(activeP, slot);
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        boolean isSculk = false;
        if (this.getSelf() instanceof Player PE) {
            ItemStack goldDisc = ((StandUser) PE).roundabout$getStandDisc();
            boolean bypass = PE.isCreative() || (!goldDisc.isEmpty() && goldDisc.getItem() instanceof MaxStandDiscItem);
            if (!((IPlayerEntity) PE).roundabout$getUnlockedBonusSkin()) {
                if ((this.self.level().getBiome(this.self.getOnPos()).is(Biomes.DEEP_DARK)) && !((IPlayerEntity)this.self).roundabout$getUnlockedBonusSkin()){
                    setSkillIcon(context, x, y, 4, StandIcons.GREEN_DAY_SCULK_ABSORB, PowerIndex.NONE);
                    isSculk= true;
                }
            }
        }


        if (!isSculk) {
            if (isHoldingSneak()) {

                setSkillIcon(context, x, y, 4, StandIcons.GREEN_DAY_PARDON, PowerIndex.SKILL_4_SNEAK);
            }

            else if (isGuarding())
                    setSkillIcon(context, x, y, 4, StandIcons.GREEN_DAY_MOLD_OFF, PowerIndex.SKILL_4_SNEAK);

            else

                setSkillIcon(context, x, y, 4, StandIcons.GREEN_DAY_MOLD_SPREAD, PowerIndex.SKILL_4);
        }

        if (isHoldingSneak())
            if (canExecuteMoveWithLevel(3)) {
                setSkillIcon(context, x, y, 2, StandIcons.GREEN_DAY_ARM_RETURN_LEFT, PowerIndex.SKILL_2_SNEAK);
            } else {
                setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }

        else if(isGuarding() || isBarrageAttacking()) {
            if (isGuarding() || isBarrageAttacking())
                if (canExecuteMoveWithLevel(5)) {
                    setSkillIcon(context, x, y, 2, StandIcons.GREEN_DAY_MOLD_SPIN_LEFT, PowerIndex.SKILL_2);
                } else {
                    setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD, true);
                }
        }

        else if (canExecuteMoveWithLevel(3)) {
            setSkillIcon(context, x, y, 2, StandIcons.GREEN_DAY_MOLD_PUNCH_LEFT, PowerIndex.SKILL_2);
        } else {
            setSkillIcon(context, x, y, 2, StandIcons.LOCKED, PowerIndex.NO_CD, true);
        }

         if (isHoldingSneak())
            if (canExecuteMoveWithLevel(2)) {
                setSkillIcon(context, x, y, 3, StandIcons.GREEN_DAY_MOLD_LEAP, PowerIndex.GLOBAL_DASH);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.LOCKED, PowerIndex.NO_CD,true);
            }

        else
        if(isGuarding())
            if (canExecuteMoveWithLevel(2)) {
                setSkillIcon(context, x, y, 3, StandIcons.GREEN_DAY_STITCH, PowerIndex.SKILL_EXTRA);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.LOCKED, PowerIndex.SKILL_EXTRA,true);
            }
        else{
            if (canVault() ) {
                setSkillIcon(context, x, y, 3, StandIcons.GREEN_DAY_VAULT, PowerIndex.GLOBAL_DASH);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
            }
        }

        if (isHoldingSneak())
            if (canExecuteMoveWithLevel(4)) {
                setSkillIcon(context, x, y, 1, StandIcons.GREEN_DAY_ARM_RETURN_RIGHT, PowerIndex.SKILL_1_SNEAK);
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD, true);
            }

        else
        if(isGuarding() || isBarrageAttacking())
            if (canExecuteMoveWithLevel(5)) {
                setSkillIcon(context, x, y, 1, StandIcons.GREEN_DAY_MOLD_SPIN_RIGHT, PowerIndex.SKILL_1);
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD, true);
        }

        else
        if (canExecuteMoveWithLevel(4)) {
            setSkillIcon(context, x, y, 1, StandIcons.GREEN_DAY_MOLD_PUNCH_RIGHT, PowerIndex.SKILL_1);
        } else {
            setSkillIcon(context, x, y, 1, StandIcons.LOCKED, PowerIndex.NO_CD, true);
        }




        super.renderIcons(context, x, y);
    }

    @Override
    public void powerActivate(PowerContext context) {
        /**Making dash usable on both key presses*/
        switch (context)
        {
            case SKILL_1_NORMAL -> {
                attemptMainArmThrow();
            }

            case SKILL_1_CROUCH -> {
                attemptMainArmReturn();
            }

            case SKILL_1_GUARD -> {
                attemptMainArmSpin();
            }
            case SKILL_2_NORMAL -> {
                attemptOffHandThrow();
            }

            case SKILL_2_CROUCH -> {
                attemptOffHandReturn();
            }

            case SKILL_2_GUARD -> {
                attemptOffHandSpin();
            }
            case SKILL_3_NORMAL -> {
                tryToDashClient();
            }
            case SKILL_3_CROUCH -> {

                tryToStandLeapClient();

            }
            case SKILL_3_GUARD -> {
                Stitch();
            }
            case SKILL_4_CROUCH, SKILL_4_CROUCH_GUARD -> {
                selectAllyClient();
            }
            case SKILL_4_NORMAL -> {
                //toggleMold();
                MoldSpreadStart();
            }
            case SKILL_4_GUARD -> {
                clientToggleMold();
            }

        }
    }
    public boolean IsMoldFieldActive = false;
    public static final byte MAIN_ARM_THROW_SLIM = 52;
    public static final byte OFF_HAND_THROW_SLIM = 53;
    public static final byte MAIN_ARM_SPIN_THROW_SLIM = 54;
    public static final byte OFF_HAND_SPIN_THROW_SLIM = 55;

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move) {
            case PowerIndex.POWER_4_SNEAK -> {
                return serverToggleMold();

            }
            case PowerIndex.POWER_4 -> {
                return MoldSpread();
            }
            case PowerIndex.POWER_4_BLOCK -> {
                return selectAllyServer();
            }
            case PowerIndex.POWER_3_EXTRA -> {
                return moldLeapServer();
            }
            case PowerIndex.POWER_3_BLOCK -> {
                return StitchHeal(1.0f, this.self);
            }
            case PowerIndex.POWER_2 -> {
                return OffHandThrowServer(ModEntities.LEFT_SEPERATED_ARM.create(this.self.level()));
            }

            case PowerIndex.POWER_2_SNEAK -> {
                return OffHandReturnServer();
            }

            case PowerIndex.POWER_2_BLOCK -> {
                return OffHandSpinServer();
            }

            case OFF_HAND_THROW_SLIM -> {
                return OffHandThrowServer(ModEntities.LEFT_SEPERATED_ARM_SLIM.create(this.self.level()));
            }
            case PowerIndex.POWER_1 -> {
                return MainArmThrowServer(ModEntities.SEPERATED_ARM.create(this.self.level()));
            }

            case PowerIndex.POWER_1_SNEAK -> {
                return MainArmReturnServer();
            }

            case PowerIndex.POWER_1_BLOCK -> {
                return MainArmSpinServer();
            }
            case OFF_HAND_SPIN_THROW_SLIM -> {
                return OffHandSpinServerSlim();
            }
            case MAIN_ARM_SPIN_THROW_SLIM-> {
                return MainArmSpinServerSlim();
            }

            case MAIN_ARM_THROW_SLIM -> {
                return MainArmThrowServer(ModEntities.SEPERATED_ARM_SLIM.create(this.self.level()));
            }

            case PowerIndex.VAULT -> {
                return this.vault();
            }
        }
        return super.setPowerOther(move, lastMove);
    }



    public SoundEvent getPunchLandSound(){
        return ModSounds.GREEN_DAY_PUNCH_EVENT;
    }
    public SoundEvent getPunchLandLastSound(){
        return ModSounds.GREEN_DAY_HEAVY_PUNCH_EVENT;
    }


    @Override
    public void playBarrageNoise(int hitNumber, Entity entity) {
        if (!this.self.level().isClientSide()) {
            if (hitNumber % 2 == 0)
                playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.GREEN_DAY_BARRAGE_HIT_EVENT, SoundSource.PLAYERS, 0.7F, 1/*(float) (0.9 + (Math.random() * 0.25))*/);
        }
    }

    public boolean hasCheckedAllies = false;


    @Override
    public void tickPower() {
        if(this.self instanceof Player) {
            if(MoldGone){
                MoldGone = false;
            }
            if (!this.self.level().isClientSide) {
                if(OffhandItemToReturn != null){
                    if(this.self.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof AirItem){
                        this.self.setItemInHand(InteractionHand.OFF_HAND,OffhandItemToReturn);
                    }else {
                        ItemEntity $$4 = new ItemEntity(this.getSelf().level(), this.getSelf().getX(),
                                this.getSelf().getY() + this.getSelf().getEyeHeight(), this.getSelf().getZ(),
                                OffhandItemToReturn);
                        $$4.setPickUpDelay(1);
                        $$4.setThrower(this.getSelf().getUUID());
                        PowerTypes.copyPlaneOfExisting(self,$$4);
                        this.getSelf().level().addFreshEntity($$4);
                    }
                    OffhandItemToReturn = null;
                }

                this.updatePowerInt(PowerIndex.POWER_3, legGoneTicks);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowerIndex.POWER_3, legGoneTicks);

                if(OffhandSpinThrowChargeThick >0){
                    OffhandSpinThrowChargeThick -= 1;
                    if(OffhandSpinThrowChargeThick == 0){
                        OffHandSpinAndThrow();
                    }
                }
                if(MainhandSpinThrowChargeThick >0){
                    MainhandSpinThrowChargeThick -= 1;
                    if(MainhandSpinThrowChargeThick == 0){
                        MainHandSpinAndThrow();
                    }
                }
                if(OffhandSpinThrowChargeSlim >0){
                    OffhandSpinThrowChargeSlim -= 1;
                    if(OffhandSpinThrowChargeSlim == 0){
                        OffHandSpinAndThrowSlim();
                    }
                }
                if(MainhandSpinThrowChargeSlim >0){
                    MainhandSpinThrowChargeSlim -= 1;
                    if(MainhandSpinThrowChargeSlim == 0){
                        MainHandSpinAndThrowSlim();
                    }
                }
                if(Main_arm == null){
                    HasMainArm = true;
                    syncArmFromServer();
                }
                if(Off_hand_entity == null){
                    HasOffHand = true;
                    syncArmFromServer();
                }
            }
        }

        handleSecretSkinThinking();
        moldShenanigans();
        if(Objects.nonNull(this.getStandEntity(this.self))) {
            if (this.getStandEntity(this.self).getAnimation() == GreenDayEntity.MOLD_SPREAD && hmm == 0) {
                this.animateStand(StandEntity.IDLE);
                this.poseStand(OffsetIndex.FOLLOW);
                hmm = -1;
            }
        }
        if(hmm > -1){
            hmm--;
        }
        if(legGoneTicks>0) {
            if (!this.self.level().isClientSide()) {
                for (int i = 0; i < 2; i = i + 1) {
                    double randX = Roundabout.RANDOM.nextDouble(-0.4, 0.4);
                    double randY = Roundabout.RANDOM.nextDouble(-0.4, 0.4);
                    double randZ = Roundabout.RANDOM.nextDouble(-0.4, 0.4);
                    sendParticlesIfPossible(self.level(),ColorParticleOptions.fromPackedColor(ModParticles.MOLD, getMoldParticleColor()),
                            this.getSelf().getX() + randX,
                            this.getSelf().getY()+0.2 + randY,
                            this.getSelf().getZ() + randZ,
                            0, 0, 0, 0, 0);
                }

            }
            legGoneTicks = legGoneTicks - 1;

        }
        if(this.self instanceof Player) {
            if (!this.self.level().isClientSide) {
                // start of sync shenaninaigans


                // end
           //     if (HasOffHand) {
           //         LeftArmState = 0;
            //    } else {
            //        LeftArmState = 1;

           //     }

             //   if (HasMainArm) {
            //        RightArmState = 0;
             //   } else {
             //       RightArmState = 1;
               // }

                this.updatePowerInt(PowerIndex.POWER_1, RightArmState);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowerIndex.POWER_1, RightArmState);
                this.updatePowerInt(PowerIndex.POWER_2, LeftArmState);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowerIndex.POWER_2, LeftArmState);
            }else{
               // if(LeftArmState == 0){
               //     HasOffHand = true;
               // }else{
               //     HasOffHand = false;
               // }

                //if(RightArmState == 0){
               //     HasMainArm = true;
               // }else{
              //      HasMainArm = false;
               // }


            }
        }
        if(!(currentlegs == null)) {
            if(!(legGoneTicks>0)) {
                if (!this.self.level().isClientSide()) {
                    currentlegs.discard();
                    syncArmFromServer();
                }
            }else{
                if (!this.self.level().isClientSide()) {
                    if(MainUtil.cheapDistanceTo(this.self.getX(),this.self.getY(),this.self.getZ(),currentlegs.getX(),currentlegs.getY(),currentlegs.getZ())<1 && currentlegs.StartupTicks == 0) {
                        legGoneTicks = 0;
                        playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.GREEN_DAY_STITCH_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
                        ((StandUser) this.self).rdbt$SetCrawlTicks(0);

                        double Xangle = Math.toRadians(this.self.getLookAngle().x);
                        double Zangle = Math.toRadians(this.self.getLookAngle().z);
                        double diameter = 0.4d;
                        for (int i = 0; i < 11; i = i + 1) {
                            sendParticlesIfPossible(self.level(),ModParticles.STITCH,
                                    this.getSelf().getX() + (diameter * Math.sin(i * 4)) * Math.cos(Xangle),
                                    this.getSelf().getY() + 0.5,
                                    this.getSelf().getZ() + (diameter * Math.cos(i * 4)) * Math.cos(Zangle),
                                    0, 0, 0, 0, 0);
                        }
                    }


                }else{
                    if(MainUtil.cheapDistanceTo(this.self.getX(),this.self.getY(),this.self.getZ(),currentlegs.getX(),currentlegs.getY(),currentlegs.getZ())<1.5 && currentlegs.StartupTicks == 0 ) {
                        legGoneTicks = 0;
                        syncArmFromServer();
                        ((StandUser) this.self).rdbt$SetCrawlTicks(0);
                    }
                }
            }
            syncArmFromServer();
        }else{
        }
        if(!hasCheckedAllies) {
            generateAllyList();
            hasCheckedAllies=true;
        }
        super.tickPower();



    }

    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower) {
            case PowerIndex.POWER_3 -> {
                ((StandUser)this.self).rdbt$SetCrawlTicks(data);
                legGoneTicks = data;
            }
            case PowerIndex.POWER_1 -> {
                RightArmState = data;

            }
            case PowerIndex.POWER_2 -> {
               LeftArmState = data;

            }

        }
        super.updatePowerInt(activePower,data);
    }
    public int LeftArmState = 0;
    public int RightArmState = 0;
    // 0 = attatched
    // 1 = seperated
    /**
     toggle off work
     */
    public boolean MoldGone = false;
    public void clientToggleMold(){
        tryPower(PowerIndex.POWER_4_SNEAK);
        tryPowerPacket(PowerIndex.POWER_4_SNEAK);

    }

    private boolean serverToggleMold(){
        MoldGone = true;
        setCooldown(PowerIndex.SKILL_4,ClientNetworking.getAppropriateConfig().greenDaySettings.moldSpreadForceCooldown);
        (self.level()).playSound(self,self.getOnPos(),ModSounds.SNAP_EVENT,SoundSource.PLAYERS,1,1);
        return true;
    }

    public void syncArmFromServer(){
        int offhandid = 0;
        if(Off_hand_entity != null){
            offhandid = Off_hand_entity.getId();
        }
        int mainhandid = 0;
        if(Main_arm != null){
            mainhandid = Main_arm.getId();
        }
        int seplegsid = 0;
        int leggoneticks = legGoneTicks;

        if(currentlegs != null){
            seplegsid = currentlegs.getId();
        }
        int hasoffhand = 0;
        if(HasOffHand){
            hasoffhand = 1;
        }
        int hasmainhand = 0;
        if(HasMainArm){
            hasmainhand = 1;
        }
        S2CPacketUtil.sync_GD_arms(this.self.getId(),offhandid,mainhandid,hasoffhand,hasmainhand,seplegsid,leggoneticks);
    }


    /**
      Secret skin
     */




    public int secretSkinObtainmentTimer = 0;
    public void handleSecretSkinThinking(){
        if(secretSkinObtainmentTimer>0){
            secretSkinObtainmentTimer --;
            if(secretSkinObtainmentTimer == 40){
                sculkBurst(2);
            }else if(secretSkinObtainmentTimer == 27){
                sculkBurst(1);
            }else if(secretSkinObtainmentTimer == 14){
                sculkBurst(0.5);
            }else if (secretSkinObtainmentTimer == 1){
                sculkFinish();
            }
        }
    }
    public void sculkFinish() {

        if (this.getSelf() instanceof Player PE) {
            StandEntity stand = this.getStandEntity(this.self);
            Level lv = this.self.level();
            StandUser user = ((StandUser) PE);
            if (Objects.nonNull(stand)) {
                sendParticlesIfPossible(self.level(),ParticleTypes.SCULK_SOUL, stand.getX(),
                        stand.getY() + 1, stand.getZ(),
                        63,
                        0.5, 1, 0.5,
                        0);

                if (!lv.isClientSide()) {
                    IPlayerEntity ipe = ((IPlayerEntity) PE);
                    ipe.roundabout$setUnlockedBonusSkin(true);
                    playSoundIfPossible(self.level(),null, PE.getX(), PE.getY(),
                            PE.getZ(), ModSounds.UNLOCK_SKIN_EVENT, PE.getSoundSource(), 2.0F, 1.0F);
                    sendParticlesIfPossible(self.level(),ParticleTypes.END_ROD, PE.getX(),
                            PE.getY() + PE.getEyeHeight(), PE.getZ(),
                            10, 0.5, 0.5, 0.5, 0.2);
                    user.roundabout$setStandSkin(GreenDayEntity.SILENCE);
                    ((ServerPlayer) ipe).displayClientMessage(
                            Component.translatable("unlock_skin.roundabout.green_day.silence"), true);
                    user.roundabout$summonStand(lv, true, false);
                }
            }
        }
    }

    public void sculkBurst(double range){
        StandEntity stand = this.getStandEntity(this.self);
        if(Objects.nonNull(stand)){
            sendParticlesIfPossible(self.level(),new SculkChargeParticleOptions(3), stand.getX(),
                    stand.getY() + 1, stand.getZ(),
                    84,
                    (double) range, (double) range, (double) range ,
                    0);

        }
    }
    /**
     * Mold Spread Work
     */
    public void MoldSpreadStart(){
        if (!this.onCooldown(PowerIndex.SKILL_4)) {
                tryPowerPacket(PowerIndex.POWER_4);
                this.setCooldown(PowerIndex.SKILL_4,ClientNetworking.getAppropriateConfig().greenDaySettings.moldSpreadCooldown);
        }
    }

    private int hmm = 0;



    public boolean MoldSpread() {
        MoldGone = false;
        if(!onCooldown(PowerIndex.POWER_4)) {
            setCooldown(PowerIndex.POWER_4,200);
            if ((this.self.level().getBiome(this.self.getOnPos()).is(Biomes.DEEP_DARK)) && !((IPlayerEntity) this.self).roundabout$getUnlockedBonusSkin()) {
                secretSkinObtainmentTimer = 41;
            } else if (!isClient() && !this.isBarraging()) {

                StandEntity stand = getStandEntity(this.self);
                if (Objects.nonNull(stand)) {
                    animateStand(GreenDayEntity.MOLD_SPREAD);
                    this.poseStand(OffsetIndex.ATTACK);
                    hmm = 20;
                    MoldSporesEntity SLE = ModEntities.MOLD_SPORES.create(this.self.level());
                    if (SLE != null) {
                        SLE.setUser(this.self);
                        SLE.setXRot(this.self.getXRot());
                        SLE.setYRot(this.self.getYRot());
                        SLE.setPos(this.getRayBlock(this.self, 2).add(0, 1, 0));
                        PowerTypes.copyPlaneOfExisting(self,SLE);
                        SLE.setDeltaMovement(0, 0.7, 0);
                        this.self.level().addFreshEntity(SLE);
                    }
                }
                //moldBurst(this.self.getOnPos().getCenter(),3);
                //moldBurst(this.self.getOnPos().getCenter().add(0,-10,0),7);
                //moldBurst(this.self.getOnPos().getCenter().add(0,-27,0),10);
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.GREEN_DAY_MOLD_SPREAD_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);

            }
        }
        return true;
    }

    @Override
    public void onStandSwitch() {
        this.clearArm();
        super.onStandSwitch();
    }

    private void clearArm(){
        if (!this.self.level().isClientSide){
            if (!HasOffHand) {
                Off_hand_entity.removearm();
            }
        }
    }

    /**
     * getting the right hand for left handed mobs = players n stuff idk look man
     */

    public void attemptMainArmThrow(){
        if(canExecuteMoveWithLevel(4)) {
            if(!this.self.isUsingItem()){
                MainArmThrow();
            }
        }

    }
    public void attemptMainArmReturn(){
        if(canExecuteMoveWithLevel(4)) {
            MainArmReturn();
        }

    }
    public void attemptMainArmSpin(){
        if(canExecuteMoveWithLevel(5)) {
            MainArmSpin();
        }

    }

    public void attemptOffHandThrow(){
        if(!this.self.isUsingItem()) {
            if (canExecuteMoveWithLevel(3)) {
                OffHandThrow();
            }
        }
    }
    public void attemptOffHandReturn(){
        if(canExecuteMoveWithLevel(3)) {
            OffHandReturn();
        }
    }
    public void attemptOffHandSpin(){
        if(canExecuteMoveWithLevel(5)) {

            OffHandSpin();
        }

    }

    public Vec3 rayCastFromSelf(double dist){
        int steps = (int) (Math.round(dist * 6) + 1);
        Vec3 CurrentCheckPos = this.self.getEyePosition();
        double xstep = (this.self.getLookAngle().x)/6 ;
        double ystep = (self.getLookAngle().y)/6 ;
        double zstep = (self.getLookAngle().z)/6 ;


        for(int i = 0; i < steps ;i ++){
            CurrentCheckPos = CurrentCheckPos.add(xstep,ystep,zstep);


           // if(!this.self.level().isClientSide) {
           //     sendParticlesIfPossible(self.level(),ParticleTypes.END_ROD, CurrentCheckPos.x, CurrentCheckPos.y, CurrentCheckPos.z, 1, 0, 0, 0, 0);
           // }
            BlockPos bp = (BlockPos.containing(CurrentCheckPos));
            if(this.self.level().getBlockState(bp).getBlock() != Blocks.AIR
                    && this.self.level().getBlockState(bp).getBlock()!=Blocks.WATER
                    && this.self.level().getBlockState(bp).getBlock()!=Blocks.LAVA
                    && !this.self.level().getBlockState(bp).canBeReplaced()
            ) {
               // if(!this.self.level().isClientSide) {

               //     sendParticlesIfPossible(self.level(),ParticleTypes.END_ROD, bp.getCenter().x, bp.getCenter().y, bp.getCenter().z, 1, 0, 0, 0, 0);
               // }
                return CurrentCheckPos;
            }


        }
        return CurrentCheckPos;
    }




    /**
     * Off Hand stuff
     */


    public SeperatedArmEntity Off_hand_entity = null;
    public boolean HasOffHandCharge = true;
    public boolean HasOffHand = true;
    public int OffhandSpinThrowChargeThick = 0;
    public int OffhandSpinThrowChargeSlim = 0;
    public ItemStack OffhandItemToReturn;


    public boolean OffHandThrowServer(LeftSeperatedArmEntity SAE){
        if (isClient()) { return true; }

        if (Off_hand_entity == null) {
            if (SAE != null) {
                Off_hand_entity = SAE;
                SAE.setUser(this.self);
                SAE.setXRot(this.self.getXRot());
                PowerTypes.copyPlaneOfExisting(self,SAE);
                SAE.setYRot(this.self.getYRot());
                SAE.setPos(getRayBlock(this.self,0.5f).add(0,-0.3,0));
                SAE.setItemInHand(InteractionHand.MAIN_HAND,this.self.getItemInHand(InteractionHand.OFF_HAND).copy());
                this.self.level().addFreshEntity(SAE);
                SAE.jump(rayCastFromSelf(20));
                Off_hand_entity= SAE;
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.GREEN_DAY_SPLIT_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
            }
            HasOffHand = false;
            this.self.getItemInHand(InteractionHand.OFF_HAND).setCount(0);
            Vec3 location = getRayBlock(this.self, 1f);

            // sendParticlesIfPossible(self.level(),ModParticles.MOLD_DUST, location.x,
            //       location.y, location.z,
            //     24,
            //   0.005, 0.005, 0.005,
            // 0.1);
        }else{
            //if(!(((StandUser) this.self).roundabout$getTargetEntity(this.self,20)==null)) {
            //    SAE.jump(((StandUser) this.self).roundabout$getTargetEntity(this.self,20F).getOnPos().);
            //}else{

            Off_hand_entity.jump(rayCastFromSelf(20));
            if(((StandUser)this.self).roundabout$getTargetEntity(this.self,20) != null) {
                Off_hand_entity.jump2(((StandUser) this.self).roundabout$getTargetEntity(this.self, 20).getEyePosition());
            }




            //}
        }
        syncArmFromServer();
        return true;
    }


    public void OffHandThrow(){
        if (!this.onCooldown(PowerIndex.SKILL_2)) {
            if(isBarrageAttacking() && !HasOffHand){
                OffHandSpin();
            }else {
                if (HasOffHandCharge && !HasOffHand) {
                    HasOffHandCharge = false;
                } else {
                    this.setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().greenDaySettings.armThrowCooldown);
                    HasOffHandCharge = true;
                }
                if (isClient()) {

                    if (isWideSkin()) {
                        tryPowerPacket(PowerIndex.POWER_2);
                    } else {
                        tryPowerPacket(OFF_HAND_THROW_SLIM);
                        // tryPowerPacket(PowerIndex.POWER_1);
                    }

                }
                //HasOffHand = false;
            }
        }

    }
    public void OffHandReturn(){
        if(!HasOffHand){
            this.setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().greenDaySettings.armThrowCooldown * 2);
            //HasOffHand = true;
            tryPowerPacket(PowerIndex.POWER_2_SNEAK);
        }
    }

    public boolean OffHandReturnServer() {
        if(!HasOffHand) {
            ItemEntity $$2 = new ItemEntity(this.self.level(), this.self.getX(), this.self.getY() + 1, this.self.getZ(), Off_hand_entity.getMainHandItem());
            //this.self.level().addFreshEntity($$2);
            Player player = (Player) this.self;
            if (this.self.getOffhandItem().getItem() instanceof AirItem) {
                OffhandItemToReturn = Off_hand_entity.getMainHandItem();
            } else {
                OffhandItemToReturn = Off_hand_entity.getMainHandItem();
                // ItemEntity item = new ItemEntity(this.self.level(), this.self.getX(), this.self.getY() + 2, this.self.getZ(), Off_hand_entity.getMainHandItem());
                //$$2.setPickUpDelay(1);
                // this.self.level().addFreshEntity($$2);
            }

            Off_hand_entity.setUser(null);
            Off_hand_entity.discard();
            Off_hand_entity = null;
            HasOffHand = true;
            double Xangle = Math.toRadians(this.self.getLookAngle().x);
            double Pitch = Math.toRadians(this.self.getLookAngle().y);
            double Zangle = Math.toRadians(this.self.getLookAngle().z);
            double diameter = 0.6d;
            playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.GREEN_DAY_STITCH_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
            for (int i = 0; i < 11; i = i + 1) {
                sendParticlesIfPossible(self.level(), ModParticles.STITCH,
                        this.getSelf().getX() + (diameter * Math.sin(i * 4)) * Math.cos(Xangle),
                        this.getSelf().getY() + (this.getSelf().getEyeHeight() * 0.7),
                        this.getSelf().getZ() + (diameter * Math.cos(i * 4)) * Math.cos(Zangle),
                        0, 0, 0, 0, 0);
            }
        }
        syncArmFromServer();
        return true;
    }

    public void OffHandSpin(){


            if (!this.onCooldown(PowerIndex.SKILL_2)) {
                if (isClient()) {
                    if(HasOffHand){
                        setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinCooldown);
                    }

                    if (isWideSkin()) {
                        tryPowerPacket(PowerIndex.POWER_2_BLOCK);
                    } else {
                        tryPowerPacket(OFF_HAND_SPIN_THROW_SLIM);

                        // tryPowerPacket(PowerIndex.POWER_1);
                    }

                }


                setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinCooldown);
            }



    }


    public boolean OffHandSpinServer(){
        if(Off_hand_entity != null) {
            InstantOffHandSpin();
        }else{
            BeginOffhandSpinThrow();
        }
        return true;
    }

    public boolean OffHandSpinServerSlim(){
        if(Off_hand_entity != null) {
            InstantOffHandSpin();
        }else{
            BeginOffhandSpinThrowSlim();
        }
        return true;
    }

    public void InstantOffHandSpin(){
        playSoundIfPossible(self.level(),null, Off_hand_entity.blockPosition(), ModSounds.GREEN_DAY_ARM_SPIN_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        Off_hand_entity.setSpinTicks(ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinDuration);
        Off_hand_entity.flyingTicks = 0;
    }

    public void OffHandSpinAndThrow(){
        OffHandThrowServer(ModEntities.LEFT_SEPERATED_ARM.create(this.self.level()));
        playSoundIfPossible(self.level(),null, Off_hand_entity.blockPosition(), ModSounds.GREEN_DAY_ARM_SPIN_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        Off_hand_entity.setNeuteredSpinTicks(25);
        Off_hand_entity.setSpinTicks(ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinDuration);
        Off_hand_entity.flyingTicks = 0;
    }

    public void OffHandSpinAndThrowSlim(){
        OffHandThrowServer(ModEntities.LEFT_SEPERATED_ARM_SLIM.create(this.self.level()));
        Off_hand_entity.setNeuteredSpinTicks(25);
        playSoundIfPossible(self.level(),null, Off_hand_entity.blockPosition(), ModSounds.GREEN_DAY_ARM_SPIN_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        Off_hand_entity.setSpinTicks(ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinDuration);
        Off_hand_entity.flyingTicks = 0;
    }

    public void BeginOffhandSpinThrow(){
        OffhandSpinThrowChargeThick = 10;
        playSoundIfPossible(self.level(),null,self.getOnPos(), ModSounds.STAND_BARRAGE_WINDUP_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        sendParticlesIfPossible(self.level(),ModParticles.MENACING,this.self.getX(),this.self.getY() + 1,this.self.getZ(),5,0.25,0.5,0.25,0);
    }

    public void BeginOffhandSpinThrowSlim(){
        OffhandSpinThrowChargeSlim = 10;
        playSoundIfPossible(self.level(),null,self.getOnPos(), ModSounds.STAND_BARRAGE_WINDUP_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        sendParticlesIfPossible(self.level(),ModParticles.MENACING,this.self.getX(),this.self.getY() + 1,this.self.getZ(),5,0.25,0.5,0.25,0);
    }



    /**
     * Main Arm Stuff
     */
    int MainhandSpinThrowChargeThick = 0;
    int MainhandSpinThrowChargeSlim = 0;


    public void InstantMainHandSpin(){
        playSoundIfPossible(self.level(),null,Main_arm.blockPosition(), ModSounds.GREEN_DAY_ARM_SPIN_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        Main_arm.setSpinTicks(ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinDuration);
        Main_arm.flyingTicks = 0;

    }

    public void MainHandSpinAndThrow(){
        MainArmThrowServer(ModEntities.SEPERATED_ARM.create(this.self.level()));
        playSoundIfPossible(self.level(),null,Main_arm.blockPosition(), ModSounds.GREEN_DAY_ARM_SPIN_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        Main_arm.setNeuteredSpinTicks(25);
        Main_arm.setSpinTicks(ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinDuration);
        Main_arm.flyingTicks = 0;
    }

    public void MainHandSpinAndThrowSlim(){
        MainArmThrowServer(ModEntities.SEPERATED_ARM_SLIM.create(this.self.level()));
        playSoundIfPossible(self.level(),null,Main_arm.blockPosition(), ModSounds.GREEN_DAY_ARM_SPIN_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        Main_arm.setNeuteredSpinTicks(25);
        Main_arm.setSpinTicks(ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinDuration);
        Main_arm.flyingTicks = 0;
    }

    public void BeginMainhandSpinThrow(){
        MainhandSpinThrowChargeThick = 10;
        playSoundIfPossible(self.level(),null,self.getOnPos(), ModSounds.STAND_BARRAGE_WINDUP_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        sendParticlesIfPossible(self.level(),ModParticles.MENACING,this.self.getX(),this.self.getY() + 1,this.self.getZ(),5,0.25,0.5,0.25,0);
    }

    public void BeginMainhandSpinThrowSlim(){
        MainhandSpinThrowChargeSlim = 10;
        playSoundIfPossible(self.level(),null,self.getOnPos(), ModSounds.STAND_BARRAGE_WINDUP_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
        sendParticlesIfPossible(self.level(),ModParticles.MENACING,this.self.getX(),this.self.getY() + 1,this.self.getZ(),5,0.25,0.5,0.25,0);
    }

    public boolean isWideSkin() {
        boolean isWide = ((AbstractClientPlayer) this.self).getModelName().equals("default");

        IPlayerEntity pl = ((IPlayerEntity) self);
        ItemStack visage = pl.roundabout$getMaskSlot();
        if (Objects.nonNull(visage)) {
            if (visage.getItem() instanceof MaskItem MI) {
                VisageData data = MI.visageData.generateVisageData(self);
                if (data.isCharacterVisage()) {
                    isWide = !data.isSlim();
                }
            }
        }

        return isWide;
    }

    public SeperatedArmEntity Main_arm = null;

    public void MainArmSpin(){
        if (!this.onCooldown(PowerIndex.SKILL_1)) {
            if (isClient()) {
                if(HasMainArm){
                    setCooldown(PowerIndex.SKILL_2, ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinCooldown);
                }

                if (isWideSkin()) {
                    tryPowerPacket(PowerIndex.POWER_1_BLOCK);
                } else {
                    tryPowerPacket(MAIN_ARM_SPIN_THROW_SLIM);

                    // tryPowerPacket(PowerIndex.POWER_1);
                }

            }


            setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().greenDaySettings.armSpinCooldown);

        }

    }

    public boolean MainArmSpinServer(){
        if(Main_arm != null) {
            InstantMainHandSpin();
        }else{
            BeginMainhandSpinThrow();
        }
        return true;
    }

    public boolean MainArmSpinServerSlim(){
        if(Main_arm != null) {
            InstantMainHandSpin();
        }else{
            BeginMainhandSpinThrowSlim();
        }
        return true;
    }

    public boolean MainArmThrowServer(SeperatedArmEntity SAE){
        if (isClient()) { return true; }

        if (Main_arm == null) {

            if (SAE != null) {
                HasMainArm = false;
                Main_arm = SAE;
                SAE.setUser(this.self);
                SAE.setXRot(this.self.getXRot());
                SAE.setYRot(this.self.getYRot());
                PowerTypes.copyPlaneOfExisting(self,SAE);
                SAE.setPos(getRayBlock(this.self,0.5f).add(0,-0.3,0));
                SAE.setItemInHand(InteractionHand.MAIN_HAND,this.self.getItemInHand(InteractionHand.MAIN_HAND).copy());
                this.self.level().addFreshEntity(SAE);
                SAE.jump(rayCastFromSelf(20));
                Main_arm = SAE;
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.GREEN_DAY_SPLIT_EVENT, SoundSource.PLAYERS, 1.0F, 2.0F);
            }
            this.self.getItemInHand(InteractionHand.MAIN_HAND).setCount(0);

            Vec3 location = getRayBlock(this.self, 1f);

           // sendParticlesIfPossible(self.level(),ModParticles.MOLD_DUST, location.x,
             //       location.y, location.z,
               //     24,
                 //   0.005, 0.005, 0.005,
                   // 0.1);
        }else{

            Main_arm.jump(rayCastFromSelf(20));
            if(((StandUser)this.self).roundabout$getTargetEntity(this.self,20) != null) {
                Main_arm.jump2(((StandUser) this.self).roundabout$getTargetEntity(this.self, 20).getEyePosition());
            }
        }
        syncArmFromServer();
        return true;
    }

    public boolean HasMainArmCharge = true;

    public void MainArmThrow(){
        if (!this.onCooldown(PowerIndex.SKILL_1)) {
            if(isBarrageAttacking() && !HasMainArm){
                MainArmSpin();
            }else {
                if (HasMainArmCharge && !HasMainArm) {
                    HasMainArmCharge = false;
                } else {
                    this.setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().greenDaySettings.armThrowCooldown);
                    HasMainArmCharge = true;
                }
                if (isClient()) {

                    if (isWideSkin()) {
                        tryPowerPacket(PowerIndex.POWER_1);
                    } else {
                        tryPowerPacket(MAIN_ARM_THROW_SLIM);
                       // tryPowerPacket(PowerIndex.POWER_1);
                    }

                }
                //HasMainArm = false;
            }
        }

    }
    public boolean HasMainArm = true;
    public void MainArmReturn(){
        if(!HasMainArm){
            this.setCooldown(PowerIndex.SKILL_1, ClientNetworking.getAppropriateConfig().greenDaySettings.armThrowCooldown * 2);
            //HasMainArm = true;
            tryPowerPacket(PowerIndex.POWER_1_SNEAK);
        }
    }

    public boolean MainArmReturnServer() {
        if(!HasMainArm) {
            HasMainArm = true;
            ItemEntity $$2 = new ItemEntity(this.self.level(), this.self.getX(), this.self.getY() + 1, this.self.getZ(), Main_arm.getMainHandItem());
            $$2.setDefaultPickUpDelay();
            //this.self.level().addFreshEntity($$2);
            Player player = (Player) this.self;
            if (this.self.getMainHandItem().getItem() instanceof AirItem) {
                this.self.setItemInHand(InteractionHand.MAIN_HAND, Main_arm.getMainHandItem());
            } else {
                ItemEntity $$4 = new ItemEntity(this.getSelf().level(), this.getSelf().getX(),
                        this.getSelf().getY() + this.getSelf().getEyeHeight(), this.getSelf().getZ(),
                        Main_arm.getHeldItem());
                $$4.setPickUpDelay(1);
                $$4.setThrower(this.getSelf().getUUID());
                PowerTypes.copyPlaneOfExisting(self,$$4);
                this.getSelf().level().addFreshEntity($$4);
            }
            //this.self.spawnAtLocation(Main_arm.getMainHandItem());
            Main_arm.setUser(null);
            Main_arm.discard();
            Main_arm = null;
            double Xangle = Math.toRadians(this.self.getLookAngle().x);
            double Pitch = Math.toRadians(this.self.getLookAngle().y);
            double Zangle = Math.toRadians(this.self.getLookAngle().z);
            double diameter = 0.6d;
            playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.GREEN_DAY_STITCH_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
            for (int i = 0; i < 11; i = i + 1) {
                sendParticlesIfPossible(self.level(), ModParticles.STITCH,
                        this.getSelf().getX() + (diameter * Math.sin(i * 4)) * Math.cos(Xangle),
                        this.getSelf().getY() + (this.getSelf().getEyeHeight() * 0.7),
                        this.getSelf().getZ() + (diameter * Math.cos(i * 4)) * Math.cos(Zangle),
                        0, 0, 0, 0, 0);
            }
            syncArmFromServer();
        }
        return true;
    }

    /**
     * Ally List Stuff
     */



    public boolean selectAllyServer(){
        listInit();
        if(!(((StandUser) this.self).roundabout$getTargetEntity(this.self,16)==null)) {
            Entity targetEnt = ((StandUser) this.self).roundabout$getTargetEntity(this.self, 16);
            if(!allies.contains(targetEnt.getStringUUID())) {
                allies.add(targetEnt.getStringUUID());
            }
            else{
                allies.remove(targetEnt.getStringUUID());
            }


        }
        allies = cleanseAllyList(allies);
        S2CPacketUtil.sync_allies(((Player)this.self),listToString(allies));
        return true;

    }

    public void selectAllyClient(){
        listInit();
        if(!(((StandUser) this.self).roundabout$getTargetEntity(this.self,16)==null)) {
            Entity targetEnt = ((StandUser) this.self).roundabout$getTargetEntity(this.self, 16);
            if(!allies.contains(targetEnt.getStringUUID())) {
                allies.add(targetEnt.getStringUUID());
            }
            else{
                allies.remove(targetEnt.getStringUUID());
            }

            tryPowerPacket(PowerIndex.POWER_4_BLOCK);
        }

        saveAllies();


    }

    public List<String> allies = new ArrayList<>();

    public  List<String> ConvertToString(){
        String cf = ConfigManager.getClientConfig().greenDayAllyList.getFromMemory();
        return allyListParser(cf);
    }

    public void generateAllyList(){
        listInit();
        allies = ConvertToString();
    }

    public void saveAllies(){
        String cf = listToString(allies);
        ConfigManager.getClientConfig().greenDayAllyList.saveToMemory(cf);
        ConfigManager.saveClientConfig();
    }

    public List<String> cleanseAllyList(List<String>  allies){
        List<String> newAllies = new ArrayList<>();
        Iterable<ServerLevel> serverLevels = this.self.getServer().getAllLevels();
        Iterator<ServerLevel> levels = serverLevels.iterator();
        while (levels.hasNext()) {
            ServerLevel level = levels.next();
            for (int i = 0; i < allies.size(); i++) {
                String current = allies.get(i);
                if(level.getEntity(UUID.fromString(current)) != null){
                    newAllies.add(current);
                }
            }

        }
        return newAllies;

    }



    public List<String> allyListParser(String string){
        List<String> allies = new ArrayList<>();
        String temporary = "";

        for (int i = 0; i < string.length(); i++) {
            char current = string.charAt(i);
            if (!(current == ',')){
                temporary += current;
            }else{
                allies.add(temporary);
                temporary = "";
            }
        }

        return allies;
    }




    public String listToString(List<String> allies){
        String allyString = "";

        for (int i = 0; i < allies.size(); i++) {
            String current = allies.get(i);
            allyString += current;
            allyString += ",";
        }

        return allyString;
    }


    public void listInit(){
        if (allies == null) {
            allies = new ArrayList<>();
        }
    }

    @Override
    public boolean highlightsEntity(Entity ent, Player player) {
        if(!(ent == player)) {
            if (hasStandActive(this.self)) {
                if (player.isCrouching() || isHoldingSneak()) {
                    if (ent instanceof LivingEntity) {
                        if (allies.contains(ent.getStringUUID()) && player.hasLineOfSight(ent)) {
                            return true;
                        } else if (!(((StandUser) player).roundabout$getTargetEntity(player, 16) == null)) {
                            if (((StandUser) player).roundabout$getTargetEntity(player, 16).equals(ent)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public int highlightsEntityColor(Entity ent, Player player) {
        listInit();
        if(allies.contains(ent.getStringUUID())){
            if(!(((StandUser) player).roundabout$getTargetEntity(player,16)== null)) {
                if (((StandUser) player).roundabout$getTargetEntity(player, 16).equals(ent)) {
                    return 14352324;
                }
            }
            return 51062;
        }
        return 15526430;
    }

    public void Stitch() {
        if (canExecuteMoveWithLevel(2)) {
            if (!this.onCooldown(PowerIndex.SKILL_EXTRA)) {
                this.setCooldown(PowerIndex.SKILL_EXTRA, ClientNetworking.getAppropriateConfig().greenDaySettings.gDStitchcooldown);
                this.tryPower(PowerIndex.POWER_3_BLOCK, true);
                tryPowerPacket(PowerIndex.POWER_3_BLOCK);
            }
        }
    }

    public void toggleMold(){
        if (!this.onCooldown(PowerIndex.SKILL_4)) {
            this.setCooldown(PowerIndex.SKILL_4, 0);
            this.setCooldown(PowerIndex.SKILL_4_GUARD, 0);
            this.tryPower(PowerIndex.POWER_4, true);
            tryPowerPacket(PowerIndex.POWER_4);
        }

    }
    public int getLeapLevel(){
        return 3;
    }

    public void reattatchLegs(){

    }
    public int bonusLeapCount = -1;
    public void bigLeap(LivingEntity entity,float range, float mult){
            Vec3 vec3d = entity.getEyePosition(1);
            Vec3 vec3d2 = entity.getViewVector(1);
            Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
            BlockHitResult blockHit = entity.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));

            double mag = this.getSelf().getPosition(1).distanceTo(
                    new Vec3(blockHit.getLocation().x, blockHit.getLocation().y,blockHit.getLocation().z))*0.75+1;
            Vec3 vec3 = new Vec3(
                    (blockHit.getLocation().x - this.getSelf().getX())/mag,
                    (blockHit.getLocation().y - this.getSelf().getY())/mag,
                    (blockHit.getLocation().z - this.getSelf().getZ())/mag
            );
            Direction gravD = ((IGravityEntity)this.self).roundabout$getGravityDirection();
            if (gravD != Direction.DOWN){
                vec3 = RotationUtil.vecWorldToPlayer(vec3,gravD);
            }
            vec3= new Vec3(
                    vec3.x*mult*2.9,
                    0+Math.max(vec3.y,0)*mult,
                    vec3.z*mult*2.9
            );

            MainUtil.takeUnresistableKnockbackWithY2(this.getSelf(),
                    vec3.x,
                    vec3.y,
                    vec3.z
            );


        //legGoneTicks = 240;
        //Vec3 vec3d = entity.getEyePosition(0);
       // Vec3 vec3d2 = entity.getViewVector(0);
       // Vec3 vec3d3 = vec3d.add(vec3d2.x * range, vec3d2.y * range, vec3d2.z * range);
       // BlockHitResult blockHit = entity.level().clip(new ClipContext(vec3d, vec3d3, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));

      //  double mag = this.getSelf().getPosition(1).distanceTo(
       //         new Vec3(blockHit.getLocation().x, blockHit.getLocation().y,blockHit.getLocation().z))*0.75+1;

      //  MainUtil.takeUnresistableKnockbackWithY2(this.getSelf(),
      //          ((blockHit.getLocation().x - this.getSelf().getX())/mag)*mult*2.2,
      //          (0.3+ (Math.max((blockHit.getLocation().y - this.getSelf().getY())/mag,0))*1) * mult,
      //          ((blockHit.getLocation().z - this.getSelf().getZ())/mag)*mult*2.2
       // );

    }
    public void tryToStandLeapClient() {
            if (vaultOrFallBraceFails()) {
                if (this.getSelf().onGround() && !isBarraging()) {
                    boolean jojoveinLikeKeys = !ClientNetworking.getAppropriateConfig().generalStandSettings.standJumpAndDashShareCooldown;
                    if ((jojoveinLikeKeys && !this.onCooldown(PowerIndex.SKILL_3)) ||
                            (!jojoveinLikeKeys && !this.onCooldown(PowerIndex.GLOBAL_DASH))) {
                        if (canExecuteMoveWithLevel(2)) {
                            if (jojoveinLikeKeys) {
                                this.setCooldown(PowerIndex.SKILL_3, ClientNetworking.getAppropriateConfig().generalStandSettings.standJumpCooldown);
                            } else {
                                this.setCooldown(PowerIndex.GLOBAL_DASH, ClientNetworking.getAppropriateConfig().generalStandSettings.standJumpCooldown);
                                //this.setCooldown(PowerIndex.SNEAK_MOVEMENT, ClientNetworking.getAppropriateConfig().generalStandSettings.standJumpCooldown);
                            }
                            setcrawlserver(this.self);
                            //legGoneTicks = 240;
                            ((StandUser) this.self).rdbt$SetCrawlTicks(240);
                            getBarrageWindup();
                            addEXP(3);


                            tryPowerPacket(PowerIndex.POWER_3_EXTRA);

                            bonusLeapCount = 3;
                            bigLeap(this.getSelf(), 20, 1);
                            ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
                            ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(true);
                            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.SNEAK_MOVEMENT, true);
                            tryPowerPacket(PowerIndex.SNEAK_MOVEMENT);
                        }
                    }
                }
            }
    }

    public boolean legsAreGone = false;
    public int legGoneTicks = 0;
    public SeperatedLegsEntity currentlegs;
    public boolean moldLeapServer() {
        legGoneTicks = 240;
        for(int i = 0; i < 11; i = i + 1) {
            double randX = Roundabout.RANDOM.nextDouble(-0.5, 0.5);
            double randY = Roundabout.RANDOM.nextDouble(-0.2, 0.2);
            double randZ = Roundabout.RANDOM.nextDouble(-0.5, 0.5);
            sendParticlesIfPossible(self.level(),ColorParticleOptions.fromPackedColor(ModParticles.MOLD, getMoldParticleColor()),
                    this.getSelf().getX(),
                    this.getSelf().getY() + 1 ,
                    this.getSelf().getZ(),
                    1,randX,randY,randZ,0.12);
        }
        if(!(currentlegs == null)){
            currentlegs.discard();
        }

        ((StandUser) this.getSelf()).roundabout$setLeapTicks(((StandUser) this.getSelf()).roundabout$getMaxLeapTicks());
        ((StandUser) this.getSelf()).roundabout$setLeapIntentionally(false);
        setcrawlserver(this.self);
        SpawnLegs();
        return true;
    }

    public boolean setcrawlserver(LivingEntity entity) {
        if(!this.self.level().isClientSide()) {
            ((StandUser) entity).rdbt$SetCrawlTicks(240);
        }
        return true;
    }

    public void SpawnLegs(){
        playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.GREEN_DAY_SPLIT_EVENT, SoundSource.PLAYERS, 1.0F, 1.5F);
        SeperatedLegsEntity SLE = ModEntities.SEPERATED_LEGS.create(this.self.level());
        if(SLE != null) {
            SLE.setUser(this.self);
            SLE.setXRot(this.self.getXRot());
            PowerTypes.copyPlaneOfExisting(self,SLE);
            SLE.setYRot(this.self.getYRot());
            SLE.setPos(this.self.getPosition(1).add(0,0.2,0));
            this.self.level().addFreshEntity(SLE);
            currentlegs = SLE;
        }
    }
    public boolean StitchHeal(float hp, LivingEntity entity) {

        float HealVal = ClientNetworking.getAppropriateConfig().greenDaySettings.greenDayStitchHeal;
        if(this.self.isAlive()) {
            if (!isClient()) {
                addEXP(3);
                float maxhp = entity.getMaxHealth();
                float currenthp = entity.getHealth();

                if (currenthp < maxhp - (HealVal)) {
                    entity.setHealth(currenthp + HealVal);
                } else {
                    entity.setHealth(maxhp);
                }
                if (entity.hasEffect(ModEffects.BLEED)) {
                    int level = entity.getEffect(ModEffects.BLEED).getAmplifier();
                    int duration = entity.getEffect(ModEffects.BLEED).getDuration();
                    entity.removeEffect(entity.getEffect(ModEffects.BLEED).getEffect());
                    if (level > 0) {
                        entity.addEffect(new MobEffectInstance(ModEffects.BLEED, duration, level - 1));
                    }
                }

                double Xangle = Math.toRadians(this.self.getLookAngle().x);
                double Pitch = Math.toRadians(this.self.getLookAngle().y);
                double Zangle = Math.toRadians(this.self.getLookAngle().z);
                double diameter = 0.6d;
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.GREEN_DAY_STITCH_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
                for (int i = 0; i < 11; i = i + 1) {
                    sendParticlesIfPossible(self.level(),ModParticles.STITCH,
                            this.getSelf().getX() + (diameter * Math.sin(i * 4)) * Math.cos(Xangle),
                            this.getSelf().getY() + (this.getSelf().getEyeHeight() * 0.7),
                            this.getSelf().getZ() + (diameter * Math.cos(i * 4)) * Math.cos(Zangle),
                            0, 0, 0, 0, 0);
                }


            }
        }
        return true;
    }

    @Override
    public byte getPermaCastContext() {
        return PermanentZoneCastInstance.MOLD_FIELD;
    }

        public boolean toggleMoldField() {
        if (!this.getSelf().level().isClientSide()) {
            IPermaCasting icast = ((IPermaCasting) this.getSelf().level());
            if (!icast.roundabout$isPermaCastingEntity(this.getSelf())) {
                icast.roundabout$addPermaCaster(this.getSelf());

            } else {
                removeMold();
            }
        }
        return true;
    }

    public void removeMold() {
        IPermaCasting icast = ((IPermaCasting) this.getSelf().level());
        icast.roundabout$removePermaCastingEntity(this.getSelf());
    }

    public void moldShenanigans() {
        if (!this.getSelf().level().isClientSide()) {
            if(isMoldFieldOn()) {
                for(int i = 0; i < 84; i = i + 1) {
                    double randX = Roundabout.RANDOM.nextDouble(-50, 50);
                    double randY = Roundabout.RANDOM.nextDouble(-50, 50);
                    double randZ = Roundabout.RANDOM.nextDouble(-50, 50);
                    sendParticlesIfPossible(self.level(),
                            ColorParticleOptions.fromPackedColor(ModParticles.MOLD_DUST, getMoldDustParticleColor()),
                            this.getSelf().getX() + randX,
                            this.getSelf().getY() + randY,
                            this.getSelf().getZ() + randZ,
                            0,1,-1,1,0.12);

                }
            }
        }
    }

    public boolean isMoldFieldOn() {
        return((IPermaCasting) this.getSelf().level()).roundabout$isPermaCastingEntity(this.self);
    };

    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        $$0.putBoolean("hasmainarm",HasMainArm);
        $$0.putBoolean("hasoffhand",HasOffHand);

    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
       // if ($$0.contains("hasmainhand")) {
       //     HasMainArm = $$0.getBoolean("hasmainarm");
       // } else {
       //     HasMainArm = true;
       // }

       // if ($$0.contains("hasoffhand")) {
       //     HasOffHand = $$0.getBoolean("hasoffhand");
       // } else {
       //     HasOffHand = true;
       // }
    }

    @Override
    public void playSummonEffects(boolean forced) {
        if (!this.getSelf().level().isClientSide()) {
            for(int i = 0; i < 23; i = i + 1) {
                double randX = Roundabout.RANDOM.nextDouble(-1, 1);
                double randY = Roundabout.RANDOM.nextDouble(-1, 2);
                double randZ = Roundabout.RANDOM.nextDouble(-1, 1);
                int color = getMoldDustParticleColor();
                sendParticlesIfPossible(self.level(),new DustParticleOptions(getFloatDustParticleColor(), 2f),
                        this.getSelf().getX() + randX,
                        this.getSelf().getY() + randY,
                        this.getSelf().getZ() + randZ,
                        0,0,0.2,0,0);

            }
        }
    }

    public void tryToDashClient(){
        if (!doVault()){
            dash();
        }
    }

    @Override
    public void tickMobAI(LivingEntity attackTarget) {
        if (attackTarget != null && attackTarget.isAlive()){
            if ((this.getActivePower() == PowerIndex.ATTACK || this.getActivePower() == PowerIndex.BARRAGE)
                    || attackTarget.distanceTo(this.getSelf()) <= 5){
                rotateMobHead(attackTarget);
            }
            double RNG = Math.random();
            if((this.self.getHealth() < this.self.getMaxHealth()) && (RNG > 0.99)){
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_4_SNEAK, true);
            }
            if(this.self.tickCount % 200 == 0) {

                if (this.self instanceof FlyingMob || this.self instanceof Phantom) {

                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_4, true);


                } else if ((this.self.getHealth() < this.self.getMaxHealth())) {

                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_4, true);

                }
            }

            Entity targetEntity = getTargetEntity(this.self, -1);
            if (targetEntity != null && targetEntity.is(attackTarget)) {
                if (this.attackTimeDuring <= -1) {
                    if (RNG < 0.35 && targetEntity instanceof Player && this.activePowerPhase <= 0 && !wentForCharge){
                        wentForCharge = true;
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.BARRAGE_CHARGE, true);
                    } else if (this.activePowerPhase < this.activePowerPhaseMax || this.attackTime >= this.attackTimeMax) {
                        wentForCharge = false;
                        ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.ATTACK, true);
                    }
                }
            }
        }
    }

    @Override
    public void levelUp(){
        if(Main_arm != null) {
            Main_arm.removearm();
            Main_arm = null;
        }
        if(Off_hand_entity != null) {
            Off_hand_entity.removearm();
            Off_hand_entity = null;
        }
        if (!this.getSelf().level().isClientSide() && this.getSelf() instanceof Player PE){
            IPlayerEntity ipe = ((IPlayerEntity) PE);
            byte level = ipe.roundabout$getStandLevel();
            if (level == 5) {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.max.both").
                        withStyle(ChatFormatting.AQUA), true);
            } else {
                ((ServerPlayer) this.self).displayClientMessage(Component.translatable("leveling.roundabout.levelup.both").
                        withStyle(ChatFormatting.AQUA), true);
            }
        }
        super.levelUp();
    }

    @Override
    public float getBarrageFinisherKnockback() {
        return 0.9F;
    }

    @Override
    public byte getMaxLevel(){
        return 5;
    }

    @Override
    protected Byte getSummonSound() {return SoundIndex.SUMMON_SOUND;
    }

    @Override
    public SoundEvent getSoundFromByte(byte soundChoice){
        switch (soundChoice)
        {
            case SoundIndex.SUMMON_SOUND -> {
                return ModSounds.GREEN_DAY_MOLD_SPREAD_EVENT;
            }
        }
        return super.getSoundFromByte(soundChoice);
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
            return levelupDamageMod(multiplyPowerByStandConfigPlayers(1.7F));
        } else {
            return levelupDamageMod(multiplyPowerByStandConfigMobs(5.0F));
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
    public void tickStandRejection(MobEffectInstance effect) {
        if (!this.self.level().isClientSide) {
            int color = getMoldParticleColor();
            ((ServerLevel)this.self.level()).sendParticles(ColorParticleOptions.fromPackedColor(ModParticles.MOLD_DUST, getMoldDustParticleColor()),
                    this.self.getX(),
                    this.self.getY(),
                    this.self.getZ(),
                    4, 2, 2, 2, 0.005);
            ((ServerLevel)this.self.level()).sendParticles(new DustParticleOptions(getFloatDustParticleColor(), 2f),
                    this.self.getX(),
                    this.self.getY(),
                    this.self.getZ(),
                    1, 2, 2, 2, 0.005);
            Entity entity = this.self;
            float fallDistance = (((StandUser) entity).getStaringYPos() - (float) entity.getPosition(1).y());

            double width = entity.getBbWidth() / 2;
            double height = entity.getBbHeight() / 2;
            ((ServerLevel) this.self.level()).sendParticles(ColorParticleOptions.fromPackedColor(ModParticles.MOLD, color)
                    , entity.getX(),
                    (entity.getY() + height / 2),
                    entity.getZ(),
                    13, width, height, width, 0)
            ;

            double damage = 0;
            if (MainUtil.getReducedDamage(entity)) {
                damage = 2;
            } else {
                damage = 4;
            }
            damage = (int) (damage * (fallDistance * 0.6F));
            if (((StandUser) entity).getStaringYPos() - entity.getY() < 1) {
                damage = damage * 0.25;
            }
            entity.hurt(ModDamageTypes.of(this.self.level(), ModDamageTypes.DISINTEGRATION), (float) (damage * (ClientNetworking.getAppropriateConfig().greenDaySettings.moldDMGPlayersMultiplier / 100F)));
        }
    }

    @Override
    public boolean isWip(){
        return false;
    }

    public static final byte
            PART_FIVE_GREEN_DAY = 1,
            RED_DAY = 2,
            TEAL_DAY = 3,
            BROCCOLLI = 4,
            RED_NIGHT = 5,
            GORGONZOLA = 6,
            SILENCE = 7,
            TF_CENTURY = 8,
            AMERICAN_IDIOT = 9,
            NIMROD = 10,
            SAVIOURS = 11,
            MOUTH = 12,
            BETA = 13,
            CACTUS = 14,
            LOCACACA = 15;

    public static final HashMap<Byte, Integer> MOLD_COLOR_MAP = new HashMap<>();
    public static final HashMap<Byte, Integer> MOLD_DUST_COLOR_MAP = new HashMap<>();

    public int getMoldParticleColor() {
        return MOLD_COLOR_MAP.getOrDefault(this.standSkin, defaultMoldDustColor());
    }
    public static int defaultMoldColor() {
        return MOLD_COLOR_MAP.get(PART_FIVE_GREEN_DAY);
    }
    public int getMoldDustParticleColor() {
        return MOLD_DUST_COLOR_MAP.getOrDefault(this.standSkin, defaultMoldDustColor());
    }
    public static int defaultMoldDustColor() {
        return MOLD_COLOR_MAP.get(PART_FIVE_GREEN_DAY);
    }
    public Vector3f getFloatDustParticleColor() {
        int color = getMoldDustParticleColor();
        return new Vector3f(((color >> 16) & 0xFF) / 255.0F,
                ((color >> 8) & 0xFF) / 255.0F,
                (color & 0xFF) / 255.0F);
    }
    public static Vector3f defaultFloatDustColor() {
        int color = defaultMoldDustColor();
        return new Vector3f(((color >> 16) & 0xFF) / 255.0F,
                ((color >> 8) & 0xFF) / 255.0F,
                (color & 0xFF) / 255.0F);
    }

    static {
        MOLD_COLOR_MAP.put(PART_FIVE_GREEN_DAY, 0x88d5ab);
        MOLD_DUST_COLOR_MAP.put(PART_FIVE_GREEN_DAY, 0x88d5ab);
        MOLD_COLOR_MAP.put(SAVIOURS, 0xe90380);
        MOLD_DUST_COLOR_MAP.put(SAVIOURS, 0xe90380);
        MOLD_COLOR_MAP.put(NIMROD, 0xf8da3a);
        MOLD_DUST_COLOR_MAP.put(NIMROD, 0xf8da3a);
        MOLD_COLOR_MAP.put(TF_CENTURY, 0xc85a01);
        MOLD_DUST_COLOR_MAP.put(TF_CENTURY, 0xc85a01);
        MOLD_COLOR_MAP.put(GORGONZOLA, 0xe60707f);
        MOLD_DUST_COLOR_MAP.put(GORGONZOLA, 0x60707f);
        MOLD_COLOR_MAP.put(AMERICAN_IDIOT, 0xb3172c);
        MOLD_DUST_COLOR_MAP.put(AMERICAN_IDIOT, 0xb3172c);
        MOLD_COLOR_MAP.put(MOUTH, 0xebb7373);
        MOLD_DUST_COLOR_MAP.put(MOUTH, 0xebb7373);
        MOLD_COLOR_MAP.put(SILENCE, 0x29dfeb);
        MOLD_DUST_COLOR_MAP.put(SILENCE, 0x29dfeb);
        MOLD_COLOR_MAP.put(CACTUS, 0xd27088);
        MOLD_DUST_COLOR_MAP.put(CACTUS, 0xd27088);
        MOLD_COLOR_MAP.put(LOCACACA, 0x942222);
        MOLD_DUST_COLOR_MAP.put(LOCACACA, 0x942222);
    }

    @Override
    public Component getSkinName(byte skinId) {
        return getSkinNameT(skinId);
    }

    public static Component getSkinNameT(byte skinId) {
        if (skinId == GreenDayEntity.PART_FIVE_GREEN_DAY) {
            return Component.translatable("skins.roundabout.green_day.part_five_green_day");
        } else if (skinId == GreenDayEntity.RED_DAY) {
            return Component.translatable("skins.roundabout.green_day.red_day");
        } else if (skinId == GreenDayEntity.TEAL_DAY) {
            return Component.translatable("skins.roundabout.green_day.teal_day");
        } else if (skinId == GreenDayEntity.BROCOLLI) {
            return Component.translatable("skins.roundabout.green_day.broccoli");
        } else if (skinId == GreenDayEntity.RED_NIGHT) {
            return Component.translatable("skins.roundabout.green_day.red_night");
        } else if (skinId == GreenDayEntity.GORGONZOLA) {
            return Component.translatable("skins.roundabout.green_day.gorgonzola");
        } else if (skinId == GreenDayEntity.SILENCE ){
            return Component.translatable("skins.roundabout.green_day.silence");
        } else if (skinId == GreenDayEntity.TF_CENTURY ){
        return Component.translatable("skins.roundabout.green_day.21_century");
        } else if (skinId == GreenDayEntity.AMERICAN_IDIOT ){
        return Component.translatable("skins.roundabout.green_day.american_idiot");
        } else if (skinId == GreenDayEntity.NIMROD ){
        return Component.translatable("skins.roundabout.green_day.nimrod");
        } else if (skinId == GreenDayEntity.SAVIOURS ){
        return Component.translatable("skins.roundabout.green_day.saviours");
        } else if (skinId == GreenDayEntity.MOUTH ){
        return Component.translatable("skins.roundabout.green_day.mouth");
        } else if (skinId == GreenDayEntity.BETA) {
            return Component.translatable("skins.roundabout.green_day.beta");
        }
        else if (skinId == GreenDayEntity.CACTUS) {
            return Component.translatable("skins.roundabout.green_day.cactus");
        }
        else if (skinId == GreenDayEntity.LOCACACA) {
            return Component.translatable("skins.roundabout.green_day.locacaca");
        }

        return Component.translatable(  "skins.roundabout.green_day.part_five_green_day");
    }

    @Override
    public List<Byte> getSkinList() {
        List<Byte> $$1 = Lists.newArrayList();
        $$1.add(PART_FIVE_GREEN_DAY);
        //$$1.add(TEAL_DAY);
        if (this.getSelf() instanceof Player PE){
            byte Level = ((IPlayerEntity)PE).roundabout$getStandLevel();
            ItemStack goldDisc = ((StandUser)PE).roundabout$getStandDisc();
            boolean bypass = PE.isCreative() || (!goldDisc.isEmpty() && goldDisc.getItem() instanceof MaxStandDiscItem);
            if (Level >= 2 || bypass){
                $$1.add(SAVIOURS);

            } if (Level >= 3 || bypass){
                $$1.add(NIMROD);

            } if (Level >= 4 || bypass){
                $$1.add(TF_CENTURY);
                $$1.add(GORGONZOLA);
                $$1.add(CACTUS);
                $$1.add(LOCACACA);

            } if (Level >= 5 || bypass){
                $$1.add(AMERICAN_IDIOT);
                $$1.add(MOUTH);
                $$1.add(BETA);

            }
            if (((IPlayerEntity)PE).roundabout$getUnlockedBonusSkin() || bypass){
                $$1.add(SILENCE);;
            }
        }
        return $$1;

    }

    @Override
    public boolean isStandEnabled() {

        return ClientNetworking.getAppropriateConfig().greenDaySettings.enableGreenDay;

    }

    @Override
    public float multiplyPowerByStandConfigMobs(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                greenDaySettings.greenDayAttackMultOnMobs*0.01));
    }
    @Override
    public float multiplyPowerByStandConfigPlayers(float power){
        return (float) (power*(ClientNetworking.getAppropriateConfig().
                greenDaySettings.greenDayAttackMultOnPlayers*0.01));
    }
    @Override
    public int getMaxGuardPoints(){
        return ClientNetworking.getAppropriateConfig().greenDaySettings.greenDayGuardPoints;
    }

    @Override
    public float getMiningMultiplier() {
        return (float) (1F*(ClientNetworking.getAppropriateConfig().
                greenDaySettings.miningSpeedMultiplierGreenDay *0.01));
    }

    @Override
    public int getMiningLevel() {
        return ClientNetworking.getAppropriateConfig().greenDaySettings.getMiningTierGreenDay;
    }

    @Override
    public boolean interceptAllInteractions(){
        if (!HasOffHand &&
                (this.self.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof TommyGunItem || this.self.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof JackalRifleItem)) {
            return true;
        }
        return false;
    }
}
