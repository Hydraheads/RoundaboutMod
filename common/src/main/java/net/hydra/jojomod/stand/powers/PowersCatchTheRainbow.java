package net.hydra.jojomod.stand.powers;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.hud.StandHudRender;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.substand.CTRbarrierEntity;
import net.hydra.jojomod.entity.substand.SeperatedArmEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.event.powers.visagedata.VisageData;
import net.hydra.jojomod.item.FirearmItem;
import net.hydra.jojomod.item.JackalRifleItem;
import net.hydra.jojomod.item.MaskItem;
import net.hydra.jojomod.item.TommyGunItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AirItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import com.google.common.collect.Lists;

import java.util.*;

import static net.hydra.jojomod.event.index.PowerIndex.*;

public class PowersCatchTheRainbow extends NewDashPreset {
    public PowersCatchTheRainbow(LivingEntity self) {
        super(self);
    }

    /**
     * general definition stuff
     **/
    @Override
    public boolean isSecondaryStand() {
        return true;
    }

    @Override
    public boolean canSummonStandAsEntity() {
        return false;
    }

    @Override
    public boolean rendersPlayer() {
        return true;
    }

    @Override
    public StandPowers generateStandPowers(LivingEntity entity) {
        return new PowersCatchTheRainbow(entity);
    }

    @Override
    public boolean isStandEnabled() {
        return ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.enableCatchTheRainbow;
    }

    //cool summon vfx sfx
    @Override
    public void playSummonEffects(boolean forced) {
        if (!this.getSelf().level().isClientSide()) {
            for(int i = 0; i < 23; i = i + 1) {
                double randX = Roundabout.RANDOM.nextDouble(-1.5, 1.5);
                double randY = Roundabout.RANDOM.nextDouble(-1, 2);
                double randZ = Roundabout.RANDOM.nextDouble(-1.5, 1.5);
                sendParticlesIfPossible(self.level(),ParticleTypes.SPLASH,
                        this.getSelf().getX() + randX,
                        this.getSelf().getY() + randY,
                        this.getSelf().getZ() + randZ,
                        0,0,0.2,0,0);
            }
        }
    }
    @Override
    protected Byte getSummonSound() {return SoundIndex.SUMMON_SOUND;
    }
    @Override
    public SoundEvent getSoundFromByte(byte soundChoice){
        switch (soundChoice)
        {
            case SoundIndex.SUMMON_SOUND -> {
                //change
                return ModSounds.CTR_SUMMON_EVENT;
            }
        }
        return super.getSoundFromByte(soundChoice);
    }

    //poses
    @Override
    public Component getPosName(byte posID) {
        switch (posID){
            case 1 -> {return Component.translatable("idle.roundabout.catch_the_rainbow2"); }
            case 2 -> {return Component.translatable("idle.roundabout.catch_the_rainbow3"); }
        }
        return Component.translatable("idle.roundabout.catch_the_rainbow1");
    }

    @Override
    public List<Byte> getPosList() {
        List<Byte> listy = Lists.newArrayList();
        listy.add((byte) 0);
        listy.add((byte) 1);
        listy.add((byte) 2);
        return listy;
    }

    //skins
    public static final byte
            BASE = 1,
            CMY = 2,
            NEON = 3,
            MAGMA = 4,
            SKELETONCTR = 5,
            GHAST = 6,
            STRIDER = 7,
            LALI_HO = 8,
            EYE = 9,
            KNIGHT = 10,
            UMVUTHI = 11;

    @Override
    public List<Byte> getSkinList() {
        return Arrays.asList(
                BASE,
                CMY,
                MAGMA,
                NEON,
                SKELETONCTR,
                GHAST,
                STRIDER,
                LALI_HO,
                EYE,
                KNIGHT,
                UMVUTHI
        );
    }

    @Override public Component getSkinName(byte skinId) {
        if (this.self != null) {
            if (!isInRain()) {
                return switch (skinId) {
                    case GHAST -> Component.translatable("skins.roundabout.catch_the_rainbow.ghast_dry");
                    case LALI_HO -> Component.translatable("skins.roundabout.catch_the_rainbow.lali_ho");
                    case EYE -> Component.translatable("skins.roundabout.catch_the_rainbow.eye_white");
                    case NEON -> Component.translatable("skins.roundabout.catch_the_rainbow.neon_off");
                    case SKELETONCTR -> Component.translatable("skins.roundabout.catch_the_rainbow.skeleton");
                    case STRIDER -> Component.translatable("skins.roundabout.catch_the_rainbow.strider_healthy");
                    case MAGMA -> Component.translatable("skins.roundabout.catch_the_rainbow.magma");
                    case CMY -> Component.translatable("skins.roundabout.catch_the_rainbow.cmy");
                    case UMVUTHI -> Component.translatable("skins.roundabout.catch_the_rainbow.umvuthi_off");
                    case KNIGHT -> Component.translatable("skins.roundabout.catch_the_rainbow.knight");
                    default -> Component.translatable("skins.roundabout.catch_the_rainbow.base");
                };
            } else {
                return switch (skinId) {
                    case GHAST -> Component.translatable("skins.roundabout.catch_the_rainbow.ghast_happy");
                    case LALI_HO -> Component.translatable("skins.roundabout.catch_the_rainbow.lali_ho");
                    case EYE -> Component.translatable("skins.roundabout.catch_the_rainbow.eye_red");
                    case NEON -> Component.translatable("skins.roundabout.catch_the_rainbow.neon_on");
                    case SKELETONCTR -> Component.translatable("skins.roundabout.catch_the_rainbow.skeleton");
                    case STRIDER -> Component.translatable("skins.roundabout.catch_the_rainbow.strider_sick");
                    case MAGMA -> Component.translatable("skins.roundabout.catch_the_rainbow.magma");
                    case CMY -> Component.translatable("skins.roundabout.catch_the_rainbow.cmy");
                    case UMVUTHI -> Component.translatable("skins.roundabout.catch_the_rainbow.umvuthi_on");
                    case KNIGHT -> Component.translatable("skins.roundabout.catch_the_rainbow.knight");
                    default -> Component.translatable("skins.roundabout.catch_the_rainbow.base");
                };
            }
        }
        //avoids a game crash when hovering over the stand disc item :/
        else{
            return switch (skinId) {
                case GHAST -> Component.translatable("skins.roundabout.catch_the_rainbow.ghast_dry");
                case LALI_HO -> Component.translatable("skins.roundabout.catch_the_rainbow.lali_ho");
                case EYE -> Component.translatable("skins.roundabout.catch_the_rainbow.eye_white");
                case NEON -> Component.translatable("skins.roundabout.catch_the_rainbow.neon_off");
                case SKELETONCTR -> Component.translatable("skins.roundabout.catch_the_rainbow.skeleton");
                case STRIDER -> Component.translatable("skins.roundabout.catch_the_rainbow.strider_healthy");
                case MAGMA -> Component.translatable("skins.roundabout.catch_the_rainbow.magma");
                case CMY -> Component.translatable("skins.roundabout.catch_the_rainbow.cmy");
                case UMVUTHI -> Component.translatable("skins.roundabout.catch_the_rainbow.umvuthi_off");
                case KNIGHT -> Component.translatable("skins.roundabout.catch_the_rainbow.knight");
                default -> Component.translatable("skins.roundabout.catch_the_rainbow.base");
            };
        }
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        if (!isInRain())
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        else if (this.self.isCrouching() && !self.onGround())
            setSkillIcon(context, x, y, 3, StandIcons.CATCH_THE_RAINBOW_DROP_DOWN, PowerIndex.GLOBAL_DASH);
        else
            setSkillIcon(context, x, y, 3, StandIcons.CATCH_THE_RAINBOW_RAIN_DASH, PowerIndex.GLOBAL_DASH);
        if (isHoldingSneak()) {
            setSkillIcon(context, x, y, 1, StandIcons.CATCH_THE_RAINBOW_RAIN_MEND, PowerIndex.SKILL_1_SNEAK);
        }else {
            if (this.barrierState == 0) {
                setSkillIcon(context, x, y, 1, StandIcons.CATCH_THE_RAINBOW_BARRIER, PowerIndex.SKILL_1);
            } else if (this.barrierState == 1) {
                setSkillIcon(context, x, y, 1, StandIcons.CATCH_THE_RAINBOW_BARRIER_FOLLOW, PowerIndex.SKILL_1);
            } else if (this.barrierState == 2) {
                setSkillIcon(context, x, y, 1, StandIcons.CATCH_THE_RAINBOW_BARRIER_DELETE, PowerIndex.SKILL_1);
            }
        }
        setSkillIcon(context, x, y, 2, StandIcons.CATCH_THE_RAINBOW_CHOKE, PowerIndex.SKILL_2);
        setSkillIcon(context, x, y, 4, StandIcons.CATCH_THE_RAINBOW_FULL_DODGE, PowerIndex.SKILL_4);
    }

    @Override
    public ResourceLocation getIconYes(int slot){
        if (isInRain()) {
            if ((slot == 1 && deathTimer != 0 && isHoldingSneak() && ctrDodgeTicks == 0 && !onCooldown(PowerIndex.SKILL_1_SNEAK)) ||
                    (slot == 3 && ctrDodgeTicks != 0) && !this.self.isCrouching() && !onCooldown(GLOBAL_DASH)) {
                return StandIcons.SQUARE_CYAN;
            } else if (stunTicks == 0 && (slot == 1 || slot == 2 || slot == 3 || slot == 4)) {
                return StandIcons.SQUARE_RAIN_WALK;
            }
        }
        return super.getIconYes(slot);
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypas){
        List<AbilityIconInstance> $$1 = com.google.common.collect.Lists.newArrayList();


        $$1.add(drawSingleGUIIcon(context,18,leftPos+20,topPos+80,0, "ability.roundabout.ctr_passives",
                "instruction.roundabout.passive", StandIcons.CATCH_THE_RAINBOW_PASSIVES,1,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+20, topPos+118,0, "ability.roundabout.ctr_rain_platform",
                "instruction.roundabout.crouch_air", StandIcons.CATCH_THE_RAINBOW_RAIN_PLATFORM,0,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+20,topPos+99,0, "ability.roundabout.ctr_life_clutch",
                "instruction.roundabout.passive", StandIcons.CATCH_THE_RAINBOW_LIFE_CLUTCH,0,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+39,topPos+80,0, "ability.roundabout.ctr_barrier",
                "instruction.roundabout.press_skill", StandIcons.CATCH_THE_RAINBOW_BARRIER,1,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+39,topPos+99,0, "ability.roundabout.ctr_rain_mend",
                "instruction.roundabout.press_skill_crouch", StandIcons.CATCH_THE_RAINBOW_RAIN_MEND,1,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+39,topPos+118,0, "ability.roundabout.ctr_choke",
                "instruction.roundabout.press_skill", StandIcons.CATCH_THE_RAINBOW_CHOKE,2,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+80,0, "ability.roundabout.ctr_rain_dash",
                "instruction.roundabout.press_skill", StandIcons.CATCH_THE_RAINBOW_RAIN_DASH,3,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+99,0, "ability.roundabout.ctr_drop_down",
                "instruction.roundabout.press_skill_air_crouch", StandIcons.CATCH_THE_RAINBOW_DROP_DOWN,3,level,bypas));

        $$1.add(drawSingleGUIIcon(context,18,leftPos+58,topPos+118,0, "ability.roundabout.ctr_full_dodge",
                "instruction.roundabout.press_skill", StandIcons.CATCH_THE_RAINBOW_FULL_DODGE,4,level,bypas));

        return $$1;
    }
    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        if (!isInRain()) {
            if (slot == 1) {
                return true;
            }
            if (slot == 2) {
                return true;
            }
            if (slot == 4) {
                return true;
            }
        }
        if (slot == 1) {
            if ((!canUseRainMend() && isHoldingSneak()) || ctrDodgeTicks != 0)
                return true;
        }
        if ((slot == 2 || slot == 4) && ctrDodgeTicks != 0){
            return true;
        }

        return super.isAttackIneptVisually(activeP, slot);
    }

    @Override
    public void onStandSwitchInto() {
        super.onStandSwitchInto();
        deathTimer = (ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowLifeClutchCooldown);
    }
    @Override
    public void onStandSwitch(){
        this.clearArm();
        super.onStandSwitch();
    }

    private void clearArm(){
        if (!this.self.level().isClientSide){
            if (!HasOffHand){
                Off_hand_entity.removearm();
            }
        }
    }

    private static final byte
    RAINMEND = 53,
    DROPDOWN = 54,
    DROP_TIMER = 55,
    OFF_HAND_THROW_SLIM = 56,
    RETURN = 57,
    DEATH_TIMER = 58,
    DODGE_TICKS = 59,
    FULL_DODGE = 60,
    STUN_TICKS = 61,
    BARRIER_PLACE = 62,
    BARRIER_FOLLOW = 63,
    BARRIER_DELETE = 64;

    @Override
    public void powerActivate(PowerContext context){
        switch (context){
            case SKILL_1_CROUCH -> rainMendClient();

            case SKILL_1_NORMAL -> barrierClient();

            case SKILL_3_NORMAL, SKILL_3_CROUCH -> {
                if (!isInRain())
                {dash();}
                else if (!this.getSelf().onGround() && this.self.isCrouching())
                {dropDownClient();}
                else
                {rainDash();}
            }

            /*case SKILL_3_CROUCH -> {
                if  (!this.getSelf().onGround() && isInRain())
                {dropDownClient();}
            }*/

            case SKILL_2_NORMAL -> {
                if (isInRain())
                    {OffHandThrow();}
            }
            case SKILL_2_CROUCH -> {
                if (isInRain())
                {OffHandThrow();}
            }

            case SKILL_4_NORMAL -> {
                if (isInRain())
                {fullDodgeClient();}
            }
            case SKILL_4_CROUCH -> {
                if (isInRain())
                {fullDodgeClient();}
            }
        }
    }

    @Override
    public boolean tryPower(int move, boolean forced){
        if (canChangePower(move, forced)) {
            if (move == PowerIndex.NONE) {
                this.setPowerNone();
            } else if (move == PowerIndex.MOVEMENT) {
                this.setPowerMovement(move);
            } else {
                this.setPowerOther(move,this.getActivePower());
            }
        }
        return super.tryPower(move,forced);
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == RAINMEND) {
            useRainMend();
        }
        else if (move== BARRIER_PLACE) {
            barrierPlace();
        }
        else if (move == BARRIER_FOLLOW) {
            barrierFollow();
        }
        else if (move == BARRIER_DELETE) {
            barrierDelete();
        }
        else if (move == DROPDOWN) {
            dropDown();
        }
        else if (move == POWER_2) {
            return OffHandThrowServer(ModEntities.LEFT_SEPERATED_ARM.create(this.self.level()));
        }
        else if (move == OFF_HAND_THROW_SLIM) {
            return OffHandThrowServer(ModEntities.LEFT_SEPERATED_ARM_SLIM.create(this.self.level()));
        }
        else if (move == RETURN) {
            return OffHandReturnServer();
        }
        else if (move == FULL_DODGE) {
            fullDodgeServer();
        }
        return super.setPowerOther(move,lastMove);
    }
    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower) {
            case PowerIndex.POWER_2 -> {
                LeftArmState = data;
                armGoneTicks = data;
            }
            case DEATH_TIMER -> {
                deathTimer = data;
            }
            case DROP_TIMER -> {
                dropTimer = data;
            }
            case DODGE_TICKS -> {
                ctrDodgeTicks = data;
            }
            case STUN_TICKS -> {
                stunTicks = data;
            }
            case BARRIER_PLACE, BARRIER_FOLLOW, BARRIER_DELETE -> barrierState = data;
        }
        super.updatePowerInt(activePower,data);
    }

    @Override
    public boolean isServerControlledCooldown(byte num){
        if (num == PowerIndex.SKILL_2 || num == SKILL_1){
            return true;
        }
        return super.isServerControlledCooldown(num);
    }

    private int LeftArmState = 0;

    public boolean isInRain() {
        return rainExtraTime != 0;
    }

    private boolean isActuallyInRain() {
        if (ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowCanAlwaysUse) {
            return true;
        }else{
            BlockPos $$0 = this.self.blockPosition();
            return this.isRainingOrSnowingAt($$0)
                    || this.isRainingOrSnowingAt(BlockPos.containing((double) $$0.getX(), this.self.getBoundingBox().maxY, (double) $$0.getZ()));
        }
    }

    private boolean isRainingOrSnowingAt(BlockPos $$0) {
        if (!this.self.level().isRaining()) {
            return false;
        } else if (!this.self.level().canSeeSky($$0)) {
            return false;
        } else if (this.self.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, $$0).getY() > $$0.getY()) {
            return false;
        } else {
            Biome biome = this.self.level().getBiome($$0).value();
            return biome.getPrecipitationAt($$0) == Biome.Precipitation.RAIN || biome.getPrecipitationAt($$0) == Biome.Precipitation.SNOW;
        }
    }

    //rain speed -> its in standuserentity now
    /*@Override
    public float inputSpeedModifiers(float basis) {
        if (isInRain() && PowerTypes.hasStandActive(self)){
            if (!(this.getSelf() instanceof Mob)) {
                basis *= this.getSelf().isSprinting() ? 1.35F : 1F;
            }
        }
        return super.inputSpeedModifiers(basis);
    }*/

    @Override
    public int getJumpHeightAddon(){
        if (isInRain() && PowerTypes.hasStandActive(self)){
            if (!this.self.isCrouching()) return 1;
        }
        return super.getJumpHeightAddon();
    }

    private int deathTimer = 0;
    public int dropTimer = 0;

    private int rainExtraTime = 0;

    private boolean lastTickFullDodge = false;

    @Override
    public void tickPower() {
        super.tickPower();
        if (deathTimer != 0) deathTimer --;
        if (stunTicks != 0) stunTicks --;

        if (ctrDodgeTicks != 0){
            ctrDodgeTicks --;
            if (this.self.getItemInHand(this.self.getUsedItemHand()).getItem() instanceof FirearmItem){
                ItemStack stack = this.self.getItemInHand(this.self.getUsedItemHand());
                FirearmItem gun = (FirearmItem) stack.getItem();
                gun.cancelReload(stack, (Player)this.self);
            }
            if (ctrDodgeTicks == 1) {
                lastTickFullDodge = true;
            }
        }else{
            if (!self.level().isClientSide()) {
                if (lastTickFullDodge) {
                    setNoAnimation();
                    lastTickFullDodge = false;
                }
            }
        }

        if (self.onGround()) {
            dropTimer = 0;
            canCreatePlatform = false;
            if (this.self instanceof StandUser su){
                su.roundabout$setIsRainWalking(false);
            }
        }

        if (isInRain() && PowerTypes.hasStandActive(self)) {
            if (this.self.isCrouching()) {
                if (dropTimer == 0){
                    canCreatePlatform = true;
                    if (this.self instanceof StandUser su){
                        su.roundabout$setIsRainWalking(true);
                    }
                }else{
                    canCreatePlatform = false;
                }
            } else if (canCreatePlatform && !self.onGround()) {
                rainWalk();
            }
        }

        if (self instanceof Player) {
            if (((Player) self).getAbilities().flying) {
                if (this.self instanceof StandUser su){
                    su.roundabout$setIsRainWalking(false);
                }
            }

            if (!this.self.level().isClientSide()) {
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
            }
        }

        if (dropTimer > 0) {
            dropTimer--;
            if (this.self instanceof StandUser su){
                su.roundabout$setIsRainWalking(false);
            }
            MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 2F,
                    0,
                    3,
                    0);

            List<Entity> getNearEntity = MainUtil.getEntitiesInRange(this.self.level(), this.getSelf().blockPosition(), 2F, this.self);
            for (Entity ent : getNearEntity) {
                if (ent instanceof LivingEntity && !(ent instanceof StandEntity)) {
                    //                                                                                                    1 block margin of error  v
                    if (MainUtil.cheapDistanceTo(self.getX(), self.getY(), self.getZ(), ent.getX(), ent.getY(), ent.getZ()) < ent.getBbWidth()/2 + 1) {
                        if (this.ctrDodgeTicks == 0) {
                            MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 0.8F,
                                    0,
                                    -1,
                                    0);
                            ent.hurt(ModDamageTypes.of(this.self.level(), ModDamageTypes.SHARP_RAINDROP, self, self), 7);
                            dropTimer = 0;

                            Vec3 pos = this.getSelf().getPosition(1);

                            sendParticlesIfPossible(self.level(),ModParticles.SIMPLE_RAINDROP,
                                    pos.x,
                                    pos.y + this.getSelf().getEyeHeight(),
                                    pos.z,
                                    10, 0, 0, 0, 0.25);
                        }
                    }
                }
            }
        }

        if (isActuallyInRain() && hasStandActive(self)) {
            this.getSelf().resetFallDistance();
            rainExtraTime = 20;
        } else if (rainExtraTime != 0){
            rainExtraTime --;
        }
        if(this.self instanceof Player) {
            if(armGoneTicks>0) {
                armGoneTicks = armGoneTicks - 1;
            }
            if (!this.self.level().isClientSide) {
                this.updatePowerInt(PowerIndex.POWER_2, armGoneTicks);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowerIndex.POWER_2, armGoneTicks);
                if (HasOffHand) {
                    LeftArmState = 0;
                } else {
                    LeftArmState = 1;
                }
                this.updatePowerInt(PowerIndex.POWER_2, LeftArmState);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowerIndex.POWER_2, LeftArmState);

                this.updatePowerInt(DEATH_TIMER, deathTimer);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.self, PowersCatchTheRainbow.DEATH_TIMER, deathTimer);

                this.updatePowerInt(DROP_TIMER, dropTimer);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.self, PowersCatchTheRainbow.DROP_TIMER, dropTimer);

                this.updatePowerInt(DODGE_TICKS, ctrDodgeTicks);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.self, PowersCatchTheRainbow.DODGE_TICKS, ctrDodgeTicks);

                this.updatePowerInt(STUN_TICKS, stunTicks);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.self, PowersCatchTheRainbow.STUN_TICKS, stunTicks);

                this.updatePowerInt(BARRIER_PLACE, barrierState);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.self, PowersCatchTheRainbow.BARRIER_PLACE, barrierState);
                this.updatePowerInt(BARRIER_FOLLOW, barrierState);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.self, PowersCatchTheRainbow.BARRIER_FOLLOW, barrierState);
                this.updatePowerInt(BARRIER_DELETE, barrierState);
                S2CPacketUtil.sendIntPowerDataPacket((Player) this.self, PowersCatchTheRainbow.BARRIER_DELETE, barrierState);

                if(Off_hand_entity == null){
                    HasOffHand = true;
                }
            }else{
                if(LeftArmState == 0){
                    HasOffHand = true;
                }else{
                    HasOffHand = false;
                }
            }
        }
        if(!(Off_hand_entity == null)) {
            if(!(armGoneTicks>0)) {
                if (!this.self.level().isClientSide()) {
                    Off_hand_entity.removearm();
                }
            }else{
                if (!this.self.level().isClientSide()) {
                    if(MainUtil.cheapDistanceTo(this.self.getX(),this.self.getY() + 0.5,this.self.getZ(), Off_hand_entity.getX(), Off_hand_entity.getY(), Off_hand_entity.getZ())<1 && Off_hand_entity.StartupTicks == 0) {
                        armGoneTicks = 0;
                        OffHandReturnServer();
                    }
                }/*else{
                    if(MainUtil.cheapDistanceTo(this.self.getX(),this.self.getY(),this.self.getZ(), Off_hand_entity.getX(), Off_hand_entity.getY(), Off_hand_entity.getZ())<1.5 && Off_hand_entity.StartupTicks == 0 ) {
                        armGoneTicks = 0;
                    }
                }*/
            }
        }
    }

    private int armGoneTicks = 0;

    //life clutch

    @Override
    public boolean cheatDeath(DamageSource dsource){
        if (!dsource.is(ModDamageTypes.SUNLIGHT) && !dsource.is(DamageTypes.GENERIC_KILL) && !dsource.is(ModDamageTypes.INFINITE_SPIN)) {
            if (isInRain() && deathTimer == 0 && hasStandActive(self)) {
                if (!this.self.level().isClientSide) {
                    deathTimer = (ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowLifeClutchCooldown);
                    self.setHealth(1);
                    self.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 1), this.self);
                    self.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 10), this.self);
                    if (this.self instanceof Player pl) {
                        pl.getFoodData().setFoodLevel(pl.getFoodData().getFoodLevel() / 2);
                    }
                    getStandUserSelf().roundabout$setDazed((byte) 0);
                    OffHandReturnServer();
                    playSoundIfPossible(self.level(), null, self.blockPosition(), ModSounds.VAMPIRE_AWAKEN_EVENT,
                            SoundSource.PLAYERS, 1F, 1F);
                    playSoundIfPossible(self.level(), null, self.blockPosition(), ModSounds.CTR_LIFE_CLUTCH_EVENT,
                            SoundSource.PLAYERS, 1F, 1F);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean replaceHudActively() {
        return deathTimer > 0;
    }
    public void getReplacementHUD(GuiGraphics context, Player cameraPlayer, int screenWidth, int screenHeight, int x,
                                  boolean removeNum){
        StandHudRender.renderLifeClutchBarr(context,cameraPlayer,screenWidth,screenHeight,x, (int)deathTimer, (int)(ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowLifeClutchCooldown));
    }

    //rain mend :)

    private void rainMendClient(){
        if (!this.onCooldown(PowerIndex.SKILL_1_SNEAK)) {
            this.tryPower(RAINMEND, true);
            tryPowerPacket(RAINMEND);
        }
    }

    private LivingEntity getMendTarget(){
        Entity TE =getTargetEntity(this.self, 2);
        if (TE instanceof LivingEntity LV){
            return LV;
        }
        return null;
    }

    private boolean canUseRainMend(){
        if (isInRain() && ctrDodgeTicks == 0) {
            return (self.getHealth() < self.getMaxHealth() || self.hasEffect(ModEffects.BLEED)) ||
                    (self instanceof Player PE && PE.isCreative() || getMendTarget() != null);
        }
        else return false;
    }

    private void useRainMend() {
        if (!onCooldown(PowerIndex.SKILL_1_SNEAK) && canUseRainMend()){
            Entity ent = self;

            if (ent instanceof LivingEntity LV && ent.isAlive()) {
                this.setCooldown(PowerIndex.SKILL_1_SNEAK, (ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowRainMendCooldown));

                if (!this.self.level().isClientSide()) {
                    OffHandReturnServer();
                }

                if (deathTimer == 0) {
                    LV.heal(3f);
                } else {
                    LV.heal(5f);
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

                double Xangle = Math.toRadians(this.self.getLookAngle().x);
                double Pitch = Math.toRadians(this.self.getLookAngle().y);
                double Zangle = Math.toRadians(this.self.getLookAngle().z);
                double diameter = 0.6d;
                playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.CTR_HEAL_EVENT, SoundSource.PLAYERS, 0.6F, (float)Roundabout.RANDOM.nextDouble(0.9, 1.1));
                for (int i = 0; i < 11; i = i + 1) {
                    double randY = Roundabout.RANDOM.nextDouble(-0.5, 0.25);
                    sendParticlesIfPossible(self.level(), ModParticles.RAIN_BUBBLE,
                            this.getSelf().getX() + (diameter * Math.sin(i * 4)) * Math.cos(Xangle),
                            this.getSelf().getY() + (this.getSelf().getEyeHeight() * 0.7) + randY,
                            this.getSelf().getZ() + (diameter * Math.cos(i * 4)) * Math.cos(Zangle),
                            0, 0, 0, 0, 0);
                }
            }
        }
    }

    //rain walking

    private boolean canCreatePlatform = false;

    private void rainWalk(){
        if (!this.self.level().isClientSide()) {
            if (stunTicks == 0) {
                canCreatePlatform = false;
                if (this.self instanceof StandUser su) {
                    su.roundabout$setIsRainWalking(true);
                }

                soundVariations.removeAll(soundVariations);

                soundVariations.add(ModSounds.CTR_RAIN_STEP_1_EVENT);
                soundVariations.add(ModSounds.CTR_RAIN_STEP_2_EVENT);
                soundVariations.add(ModSounds.CTR_RAIN_STEP_3_EVENT);
                playSoundIfPossible(self.level(), null, this.self.blockPosition(), getRandomSound(soundVariations), SoundSource.PLAYERS, 0.8F, (float) Roundabout.RANDOM.nextDouble(0.9, 1.1));
            }
        }
    }

    public int stunTicks = 0;

    @Override
    public void onActuallyHurt(DamageSource $$0, float $$1){
        if ($$1 >= 3f) {
            stunTicks = (int) $$1 * 10;
        }
    }

    //barrier

    // 0 = doesn't exist, 1 = ranged, 2 = attached
    public int barrierState = 0;
    public int barrierCooldownDiff = 0;

    private void barrierClient(){
        if (!this.onCooldown(PowerIndex.SKILL_1) && isInRain() && ctrDodgeTicks == 0) {
            if (barrierState == 0) {
                this.tryPower(BARRIER_PLACE, true);
                tryPowerPacket(BARRIER_PLACE);
            }
            if (barrierState == 1) {
                this.tryPower(BARRIER_FOLLOW, true);
                tryPowerPacket(BARRIER_FOLLOW);
            }
            if (barrierState == 2) {
                this.tryPower(BARRIER_DELETE, true);
                tryPowerPacket(BARRIER_DELETE);
            }
        }
    }

    private void barrierPlace(){
        if (!this.self.level().isClientSide()) {
            barrierState = 1;
            CTRbarrierEntity barrier = ModEntities.CTR_BARRIER.create(this.self.level());

            if (barrier != null) {
                barrier.setUser(this.self);
                PowerTypes.copyPlaneOfExisting(self, barrier);
                barrier.setPos(getRayBlock(this.self, 4.0f).add(0, -5.6, 0));
                this.self.level().addFreshEntity(barrier);
            }

            playSoundIfPossible(self.level(), null, self.blockPosition(), ModSounds.CTR_BARRIER_EVENT,
                    SoundSource.PLAYERS, 1F, 1F);
        }
    }
    private void barrierFollow(){
        if (!this.self.level().isClientSide()) {
            barrierState = 2;
        }
    }
    private void barrierDelete() {
        if (!this.self.level().isClientSide()) {
            barrierState = 0;
        }
    }

    //sound variations
    private static <T> T getRandomSound(List<T> list) {
        if (list == null || list.isEmpty()) {
            return null; // Return null for empty or null list
        }
        Random random = new Random();
        int randomIndex = random.nextInt(list.size());
        return list.get(randomIndex);
    }

    List<SoundEvent> soundVariations = new ArrayList<>();

    //drop down

    private void dropDownClient(){
        if (!this.onCooldown(PowerIndex.GLOBAL_DASH)) {
            this.setCooldown(PowerIndex.GLOBAL_DASH, 20);
            this.tryPower(DROPDOWN, true);
            tryPowerPacket(DROPDOWN);
        }
    }

    private void dropDown(){
        if (!this.self.level().isClientSide()) {
            MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 2F,
                    0,
                    3,
                    0);
            dropTimer = 60;
        }

        Vec3 pos = this.getSelf().getPosition(1);

        sendParticlesIfPossible(self.level(),ModParticles.SIMPLE_RAINDROP,
                pos.x,
                pos.y,
                pos.z,
                20, 0, 0, 0, 0.25);
    }

    //choke

    private Vec3 rayCastFromSelf(double dist){
        int steps = (int) (Math.round(dist * 6) + 1);
        Vec3 CurrentCheckPos = this.self.getEyePosition();
        double xstep = (this.self.getLookAngle().x)/6 ;
        double ystep = (self.getLookAngle().y)/6 ;
        double zstep = (self.getLookAngle().z)/6 ;

        for(int i = 0; i < steps ;i ++){
            CurrentCheckPos = CurrentCheckPos.add(xstep,ystep,zstep);

            BlockPos bp = (BlockPos.containing(CurrentCheckPos));
            if(this.self.level().getBlockState(bp).getBlock() != Blocks.AIR
                    && this.self.level().getBlockState(bp).getBlock()!=Blocks.WATER
                    && this.self.level().getBlockState(bp).getBlock()!=Blocks.LAVA
                    && !this.self.level().getBlockState(bp).canBeReplaced()
            ) {
                return CurrentCheckPos;
            }
        }
        return CurrentCheckPos;
    }

    public SeperatedArmEntity Off_hand_entity = null;
    private boolean HasOffHandCharge = true;
    public boolean HasOffHand = true;

    private ItemStack OffhandItemToReturn;

    private boolean OffHandThrowServer(SeperatedArmEntity SAE){

        if (Off_hand_entity == null) {
            if (SAE != null) {
                armGoneTicks = 240;
                this.setCooldown(PowerIndex.SKILL_2, (ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowArmReturnCooldown));

                if(!(Off_hand_entity == null)){
                    Off_hand_entity.discard();
                }

                Vec3 pos = this.getSelf().getPosition(1);

                sendParticlesIfPossible(self.level(),ModParticles.SIMPLE_RAINDROP,
                        pos.x,
                        pos.y + this.getSelf().getEyeHeight(),
                        pos.z,
                        15, 0, 0, 0, 0.25);

                Off_hand_entity = SAE;
                SAE.setUser(this.self);
                SAE.setXRot(this.self.getXRot());
                PowerTypes.copyPlaneOfExisting(self, SAE);
                SAE.setYRot(this.self.getYRot());
                SAE.setPos(getRayBlock(this.self, 0.5f).add(0, -0.3, 0));
                SAE.setItemInHand(InteractionHand.MAIN_HAND, this.self.getItemInHand(InteractionHand.OFF_HAND).copy());
                this.self.level().addFreshEntity(SAE);
                SAE.jump(rayCastFromSelf(20));
                Off_hand_entity = SAE;

                soundVariations.removeAll(soundVariations);

                soundVariations.add(ModSounds.CTR_DETACH_1_EVENT);
                soundVariations.add(ModSounds.CTR_DETACH_2_EVENT);
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), getRandomSound(soundVariations), SoundSource.PLAYERS, 0.7F, 1.2F);
            }
            HasOffHand = false;
            this.self.getItemInHand(InteractionHand.OFF_HAND).setCount(0);
            Vec3 location = getRayBlock(this.self, 1f);

        }
        return true;
    }

    private void OffHandThrow(){
        if (!this.onCooldown(PowerIndex.SKILL_2) && isInRain() && !this.self.isUsingItem() && ctrDodgeTicks == 0) {

                if (HasOffHandCharge && !HasOffHand) {
                    HasOffHandCharge = false;
                } else {
                    if (HasOffHand) {
                        HasOffHandCharge = true;
                    }
                }
                if (isClient()) {
                    if (HasOffHand) {
                        if (isWideSkin()) {
                            tryPowerPacket(POWER_2);
                        } else {
                            tryPowerPacket(OFF_HAND_THROW_SLIM);
                        }
                    }else{
                        tryPowerPacket(RETURN);
                    }
                }
        }
    }

    private boolean OffHandReturnServer() {
        if(!HasOffHand) {
            this.setCooldown(PowerIndex.SKILL_2, (ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowArmThrowCooldown));

            OffhandItemToReturn = Off_hand_entity.getMainHandItem();

            Off_hand_entity.setUser(null);
            Off_hand_entity.discard();
            Off_hand_entity = null;
            HasOffHand = true;
            double Xangle = Math.toRadians(this.self.getLookAngle().x);
            double Pitch = Math.toRadians(this.self.getLookAngle().y);
            double Zangle = Math.toRadians(this.self.getLookAngle().z);
            double diameter = 0.6d;

            playSoundIfPossible(self.level(), null, this.self.blockPosition(), ModSounds.CTR_HEAL_EVENT, SoundSource.PLAYERS, 0.35F, (float)Roundabout.RANDOM.nextDouble(0.65, 0.85));
            for (int i = 0; i < 11; i = i + 1) {
                sendParticlesIfPossible(self.level(), ModParticles.RAIN_BUBBLE,
                        this.getSelf().getX() + (diameter * Math.sin(i * 4)) * Math.cos(Xangle),
                        this.getSelf().getY() + (this.getSelf().getEyeHeight() * 0.7),
                        this.getSelf().getZ() + (diameter * Math.cos(i * 4)) * Math.cos(Zangle),
                        0, 0, 0, 0, 0);
            }
        }
        return true;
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

    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);
        $$0.putBoolean("hasoffhand",HasOffHand);
        $$0.putInt("ctrDodgeTicks", ctrDodgeTicks);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag $$0) {
        super.readAdditionalSaveData($$0);
        if ($$0.contains("hasoffhand")) {
            HasOffHand = $$0.getBoolean("hasoffhand");
        }
        if ($$0.contains("ctrDodgeTicks")) {
            ctrDodgeTicks = $$0.getInt("ctrDodgeTicks");
        }
    }

    //come the dawn
    public int ctrDodgeTicks = 0;

    private void fullDodgeClient(){
        if (!this.onCooldown(PowerIndex.SKILL_4) && ctrDodgeTicks == 0) {
            this.setCooldown(PowerIndex.SKILL_4, ClientNetworking.getAppropriateConfig().catchTheRainbowSettings.catchTheRainbowFullDodgeCooldown);
            this.tryPower(FULL_DODGE, true);
            tryPowerPacket(FULL_DODGE);
        }
    }

    private void fullDodgeServer(){
        ctrDodgeTicks = 25;
        setFullDodgeAnimation();
        this.self.stopUsingItem();
        this.self.unRide();

        playSoundIfPossible(self.level(), null, self.blockPosition(), ModSounds.CTR_FULL_BODY_DODGE_EVENT,
                SoundSource.PLAYERS, 1F, 1F);

        Vec3 pos = this.getSelf().getPosition(1);

        sendParticlesIfPossible(self.level(),ModParticles.SIMPLE_RAINDROP,
                pos.x,
                pos.y + this.getSelf().getEyeHeight(),
                pos.z,
                25, 0, 0, 0, 0.25);
    }

    public void setFullDodgeAnimation(){
        if (self instanceof Player pl ){
            ((IPlayerEntity)pl).roundabout$SetPoseEmote((byte) 43);
        }
    }
    public void setNoAnimation(){
        if (self instanceof Player pl ){
            ((IPlayerEntity)pl).roundabout$SetPoseEmote((byte) 0);
        }
    }

    @Override
    public boolean interceptDamageEvent(DamageSource $$0, float $$1){
        if (!MainUtil.isSpecialDamage($$0) &&
                !$$0.is(DamageTypes.LAVA) &&
                !$$0.is(ModDamageTypes.BITES_THE_DUST) &&
                !$$0.is(ModDamageTypes.HAZE_VIRUS) &&
                !$$0.is(DamageTypes.STARVE) &&
                !$$0.is(DamageTypes.WITHER)){
            return ctrDodgeTicks != 0 || dropTimer != 0;
        }
        return false;
    }
    @Override
    public boolean phaseThroughProjectile(Entity ent){
        return this.ctrDodgeTicks != 0;
    }

    @Override
    public boolean interceptAttack(){
        return ctrDodgeTicks != 0;
    }
    @Override
    public boolean interceptAllInteractions(){
        if (!HasOffHand &&
                (this.self.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof TommyGunItem || this.self.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof JackalRifleItem)) {
            return true;
        }
            return ctrDodgeTicks != 0;
    }
    @Override
    public boolean superCancelMining(){
        return this.ctrDodgeTicks != 0;
    }

    //rain dodge
    @Override
    protected SimpleParticleType dodgeParticle() {
        if (isInRain() && !this.self.onGround()) {
            return ParticleTypes.SPLASH;
        } else {
            return super.dodgeParticle();
        }
    }
    private void rainDash(){
        Options options = Minecraft.getInstance().options;

        inputDash = true;
        if (this.getSelf().level().isClientSide && !this.isClashing()) {
            if (!((TimeStop) this.getSelf().level()).CanTimeStopEntity(this.getSelf())) {
                if (!this.onCooldown(PowerIndex.GLOBAL_DASH)) {
                    byte forward = 0;
                    byte strafe = 0;
                    if (options.keyUp.isDown()) forward++;
                    if (options.keyDown.isDown()) forward--;
                    if (options.keyLeft.isDown()) strafe++;
                    if (options.keyRight.isDown()) strafe--;
                    int degrees = (int) (this.getSelf().getYRot() % 360);
                    int backwards = 0;

                    if (strafe > 0 && forward == 0) {
                        degrees -= 90;
                        degrees = degrees % 360;
                        backwards = 1;
                    } else if (strafe > 0 && forward > 0) {
                        degrees -= 45;
                        degrees = degrees % 360;
                        backwards = 2;
                    } else if (strafe > 0) {
                        degrees -= 135;
                        degrees = degrees % 360;
                        backwards = -1;
                    } else if (strafe < 0 && forward == 0) {
                        degrees += 90;
                        degrees = degrees % 360;
                        backwards = 3;
                    } else if (strafe < 0 && forward > 0) {
                        degrees += 45;
                        degrees = degrees % 360;
                        backwards = 4;
                    } else if (strafe < 0) {
                        degrees += 135;
                        degrees = degrees % 360;
                        backwards = -2;
                    } else if (forward < 0) {
                        degrees += 180;
                        degrees = degrees % 360;
                        backwards = -3;
                    }

                    int buffer = 0;
                    int cdTime = ClientNetworking.getAppropriateConfig().generalStandSettings.dashCooldown / 6;
                    if (this.getSelf() instanceof Player) {
                        ((IPlayerEntity) this.getSelf()).roundabout$setClientDodgeTime(0);
                    }
                    if (this.self instanceof StandUser su){
                        if (!ConfigManager.getClientConfig().catchTheRainbowSettings.catchTheRainbowAlternateRainWalk) {
                            su.roundabout$setIsRainWalking(false);
                        }
                    }
                    this.setCooldown(PowerIndex.GLOBAL_DASH, cdTime);
                    if (ctrDodgeTicks == 0) {
                        MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 0.91F,
                                Mth.sin(degrees * ((float) Math.PI / 180)),
                                Mth.sin(-20 * ((float) Math.PI / 180)),
                                -Mth.cos(degrees * ((float) Math.PI / 180)));
                    } else {
                        MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 1.365F,
                                Mth.sin(degrees * ((float) Math.PI / 180)),
                                Mth.sin(-30 * ((float) Math.PI / 180)),
                                -Mth.cos(degrees * ((float) Math.PI / 180)));
                    }

                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.MOVEMENT, true);
                    tryIntPowerPacket(PowerIndex.MOVEMENT, backwards+buffer);
                }
            }
        }
    }

    /*so ugly even the weather rejects me 💔*/
    public void tickStandRejection(MobEffectInstance effect){
        if (!this.getSelf().level().isClientSide()) {
            if (this.isInRain()){
                MainUtil.makeBleed(this.self, 1, 25, this.self);
                if (this.self.getDeltaMovement().y < 0.75) {
                    MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), 0.5F,
                            0,
                            1,
                            0);
                }
            }
        }
    }

    // mob ai yippee
    public void tickMobAI(LivingEntity attackTarget){
        if (attackTarget != null && attackTarget.isAlive()) {
            if (!this.onCooldown(PowerIndex.SKILL_1) && isInRain()) {
                if (MainUtil.cheapDistanceTo
                        (this.self.getX(), this.self.getY(), this.self.getZ(), attackTarget.getX(), attackTarget.getY(), attackTarget.getZ()) < 5) {
                    ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1, true);
                }
            }
        }

        if (!this.onCooldown(SKILL_1_SNEAK) && isInRain()) {
            if (self.getHealth() < self.getMaxHealth()/3 || (self.hasEffect(ModEffects.BLEED) && self.getHealth() < self.getMaxHealth()/ 1.5)) {
                ((StandUser) this.getSelf()).roundabout$tryPower(RAINMEND, true);
            }
        }
    }

    //wip description
    @Override
    public boolean isWip(){
        return true;
    }
    @Override
    public Component ifWipListDevStatus(){
        return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.AQUA);
    }
    @Override
    public Component ifWipListDev(){
        return Component.literal(  "truppo").withStyle(ChatFormatting.LIGHT_PURPLE);
    }
}
