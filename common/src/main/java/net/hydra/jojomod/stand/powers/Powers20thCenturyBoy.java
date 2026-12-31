package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.access.ILivingEntityAccess;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.hud.StandHudRender;
import net.hydra.jojomod.client.models.layers.animations.CenturyBoyAnimations;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.SoundIndex;
import net.hydra.jojomod.event.powers.ModDamageTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.item.FirearmItem;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.ChatFormatting;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public class Powers20thCenturyBoy extends NewDashPreset {
    public Powers20thCenturyBoy(LivingEntity self){super(self);}

    public boolean invincibleState = false;
    public int staticMode = 0;
    public int mode = 1;
    public int currentDefenseTicks = 0;
    public int chargingDefenseTicks = 3;
    public int maxDefenceTicks = 400;
    public boolean shouldDefenceTick = false;
    private int waitTicks = 0;
    private boolean shouldAntiStall() {
        return ClientNetworking.getAppropriateConfig().centuryBoySettings.antiStallSetting;
    }
    public boolean isCameraMovementLocked() {
        return (!ClientNetworking.getAppropriateConfig().centuryBoySettings.CBCanMoveCamera) && invincibleState;
    }

    /** general definition stuff **/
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
        return new Powers20thCenturyBoy(entity);
    }

    @Override
    public void onStandSummon(boolean desummon) {
        super.onStandSummon(desummon);
        if (!self.level().isClientSide()) {
            if (desummon && invincibleState) {
                setCooldownCheck();
            }
            setInvincibleState(false, false);
        }
        if (self instanceof Player) {
            this.getStandUserSelf().roundabout$setStandAnimation((byte) 0);
            this.getStandUserSelf().roundabout$getWornStandAnimation().stop();
        }
    }

    private void onStandSeal(){
            if (invincibleState) {
                setCooldownCheck();
            }
            setInvincibleState(false, false);
        if (self instanceof Player) {
            this.getStandUserSelf().roundabout$setStandAnimation((byte) 0);
            this.getStandUserSelf().roundabout$getWornStandAnimation().stop();
        }
    }

    @Override
    public void onStandSwitch() {
        super.onStandSwitch();
        if (!self.level().isClientSide()) {
            setInvincibleState(false, true);
        }
    }

    @Override
    public boolean interceptSuccessfulDamageDealtEvent(DamageSource $$0, float $$1, LivingEntity target){
        if (!self.level().isClientSide()) {
            if (ClientNetworking.getAppropriateConfig().centuryBoySettings.CBCancelsOnHurt) {
                setInvincibleState(false, false);
            }
        }
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag $$0) {
        super.addAdditionalSaveData($$0);

        $$0.putInt("currentDefenseTicks", currentDefenseTicks);
        $$0.putInt("staticMode", staticMode);
        $$0.putInt("defenseMode", mode);
        $$0.putBoolean("defenseActive", invincibleState);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);

        if (tag.contains("currentDefenseTicks")) { currentDefenseTicks = tag.getInt("currentDefenseTicks"); }
        if (tag.contains("staticMode")) { staticMode = tag.getInt("staticMode"); }
        if (tag.contains("defenseMode")) { mode = tag.getInt("defenseMode"); }
        if (tag.contains("defenseActive")) {
            setInvincibleState(tag.getBoolean("defenseActive"), true);
        }
    }

    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        switch (mode) {
            case 1 ->{
                setSkillIcon(context, x, y, 1, StandIcons.GROUND_STANCE, PowerIndex.SKILL_1);
            }
            case 2 ->{
                setSkillIcon(context, x, y, 1, StandIcons.NEUTRAL_STANCE, PowerIndex.SKILL_1);
            }
            case 3 ->{
                setSkillIcon(context, x, y, 1, StandIcons.KNOCKBACK_STANCE, PowerIndex.SKILL_1);
            }
            case 4 ->{
                setSkillIcon(context, x, y, 1, StandIcons.REDSTONE_STANCE, PowerIndex.SKILL_1);
            }
        }
        if (!invincibleState){
            setSkillIcon(context,x,y,2, StandIcons.TOGGLE_INVINCIBILITY, PowerIndex.SKILL_2);
        } else{
            setSkillIcon(context,x,y,2, StandIcons.DETOGGLE_INVINCIBILITY, PowerIndex.SKILL_2);
        }

        setSkillIcon(context,x,y,3,StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        super.renderIcons(context, x, y);

    }

    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = com.google.common.collect.Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 80, 0, "ability.roundabout.changing_stance",
                "instruction.roundabout.press_skill", StandIcons.SWITCH_STANCE, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 99, 0, "ability.roundabout.ground_stance",
                "instruction.roundabout.press_skill", StandIcons.GROUND_STANCE,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 118, 0, "ability.roundabout.neutral_stance",
                "instruction.roundabout.press_skill", StandIcons.NEUTRAL_STANCE,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 80, 0, "ability.roundabout.knockback_stance",
                "instruction.roundabout.press_skill", StandIcons.KNOCKBACK_STANCE,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 99, 0, "ability.roundabout.redstone_stance",
                "instruction.roundabout.press_skill", StandIcons.REDSTONE_STANCE,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 118, 0, "ability.roundabout.activate_invincibility",
                "instruction.roundabout.press_skill", StandIcons.TOGGLE_INVINCIBILITY,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 58, topPos + 80, 0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypass));
        return $$1;
    }

    /** wip stuffz **/
    /* The stand is finished!
    public boolean isWip(){return true;}

    public Component ifWipListDevStatus(){
        return Component.translatable(  "roundabout.dev_status.active").withStyle(ChatFormatting.DARK_PURPLE);
    }
    public Component ifWipListDev(){
        return Component.literal(  "Waiter").withStyle(ChatFormatting.WHITE);
    }
    /*
    @Override
    public boolean isStandEnabled() {return ClientNetworking.getAppropriateConfig().centuryBoySettings.enableCenturyBoy;}

    /** skins stuff **/
    public static final byte
        MANGA = 1,
        BEDROCK = 2,
        BEE = 3,
        BIKER = 4,
        RETRO = 5,
        GOLD = 6,
        OLD_CENTURY_BOY = 7,
        SHULKER = 8,
        SULFUR = 9,
        LEMON = 10,
        BLUE = 11,
        GRAPE = 12,
        STRAWBERRY = 13,
        CHICKEN = 14,
        OLDER_CENTURY_BOY = 15,
        OLDEST_CENTURY_BOY = 16,
        SALMONBERRY = 17,
        BETA = 18,
        PUMPKIN = 19,
        EVIL_PUMPKIN = 20,
        GHOST = 21,
        WANDERING = 22,
        PARASITE = 23,
        CHORUS = 24,

        // dont mind me
        CLIENT_SYNC = 100;
    @Override
    public List<Byte> getSkinList() {
        if (invincibleState) {
            List<Byte> l = Lists.newArrayList();
            l.add(standSkin);
            return l;
        }

        return Arrays.asList(
                MANGA,
                BEDROCK,
                BEE,
                BIKER,
                RETRO,
                GOLD,
                OLD_CENTURY_BOY,
                SHULKER,
                SULFUR,
                LEMON,
                BLUE,
                GRAPE,
                STRAWBERRY,
                SALMONBERRY,
                CHICKEN,
                OLDER_CENTURY_BOY,
                OLDEST_CENTURY_BOY,
                BETA,
                PUMPKIN,
                EVIL_PUMPKIN,
                GHOST,
                WANDERING,
                PARASITE,
                CHORUS

        );
    }

    @Override
    public Component getSkinName(byte skinId) {
        return switch (skinId){
            case Powers20thCenturyBoy.BEDROCK -> Component.translatable("skins.roundabout.20_centuryboy.bedrock");
            case Powers20thCenturyBoy.BEE -> Component.translatable("skins.roundabout.20_centuryboy.bee");
            case Powers20thCenturyBoy.BIKER -> Component.translatable("skins.roundabout.20_centuryboy.biker");
            case Powers20thCenturyBoy.RETRO -> Component.translatable("skins.roundabout.20_centuryboy.retro");
            case Powers20thCenturyBoy.GOLD -> Component.translatable("skins.roundabout.20_centuryboy.gold");
            case Powers20thCenturyBoy.OLD_CENTURY_BOY -> Component.translatable("skins.roundabout.20_centuryboy.19th_century_boy");
            case Powers20thCenturyBoy.SHULKER -> Component.translatable("skins.roundabout.20_centuryboy.shulker");
            case Powers20thCenturyBoy.SULFUR -> Component.translatable("skins.roundabout.20_centuryboy.sulfur");
            case Powers20thCenturyBoy.LEMON -> Component.translatable("skins.roundabout.20_centuryboy.lemon");
            case Powers20thCenturyBoy.BLUE -> Component.translatable("skins.roundabout.20_centuryboy.blue");
            case Powers20thCenturyBoy.GRAPE -> Component.translatable("skins.roundabout.20_centuryboy.grape");
            case Powers20thCenturyBoy.STRAWBERRY -> Component.translatable("skins.roundabout.20_centuryboy.strawberry");
            case Powers20thCenturyBoy.CHICKEN -> Component.translatable("skins.roundabout.20_centuryboy.chicken");
            case Powers20thCenturyBoy.OLDER_CENTURY_BOY -> Component.translatable("skins.roundabout.20_centuryboy.10th_century_boy");
            case Powers20thCenturyBoy.OLDEST_CENTURY_BOY -> Component.translatable("skins.roundabout.20_centuryboy.11th_century_boy");
            case Powers20thCenturyBoy.SALMONBERRY -> Component.translatable("skins.roundabout.20_centuryboy.salmonberry");
            case Powers20thCenturyBoy.BETA -> Component.translatable("skins.roundabout.20_centuryboy.beta");
            case Powers20thCenturyBoy.PUMPKIN -> Component.translatable("skins.roundabout.20_centuryboy.pumpkin");
            case Powers20thCenturyBoy.EVIL_PUMPKIN -> Component.translatable("skins.roundabout.20_centuryboy.evil_pumpkin");
            case Powers20thCenturyBoy.GHOST -> Component.translatable("skins.roundabout.20_centuryboy.ghost");
            case Powers20thCenturyBoy.WANDERING -> Component.translatable("skins.roundabout.20_centuryboy.wandering");
            case Powers20thCenturyBoy.PARASITE -> Component.translatable("skins.roundabout.20_centuryboy.parasite");
            case Powers20thCenturyBoy.CHORUS -> Component.translatable("skins.roundabout.20_centuryboy.chorus");
            default -> Component.translatable("skins.roundabout.20_centuryboy.manga");
        };
    }

    /** now to the fun stuff**/

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move){

            case PowerIndex.POWER_1, PowerIndex.POWER_1_SNEAK -> {
                switchMode();
            }
            case PowerIndex.POWER_2-> {
                //toggleInvincibility();
                setInvincibleState(invincibleState);
            }

        }

        return super.setPowerOther(move, lastMove);
    }

    @Override
    public void powerActivate(PowerContext context) {

        switch (context) {
            case SKILL_1_NORMAL, SKILL_1_CROUCH -> {
                ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.POWER_1, true);
                tryPowerPacket(PowerIndex.POWER_1);
            }
            case SKILL_2_NORMAL,SKILL_2_CROUCH -> {
                if (!this.onCooldown(PowerIndex.SKILL_2)) {
                    //tryPower(PowerIndex.POWER_2, true);
                    //this.tryPowerPacket(PowerIndex.POWER_2);
                    /*
                    if (!this.invincibleState){
                        this.setCooldown(PowerIndex.SKILL_2, ConfigManager.getConfig().centuryBoySettings.invincibilityCooldown);
                    }
                     */
                    toggleInvicibilityClient();
                }
            }
            case SKILL_3_NORMAL, SKILL_3_CROUCH -> {
                if (!invincibleState){dash();}
            }

        }

    }

    private void toggleInvicibilityClient() {
        invincibleState = !invincibleState;
        this.tryIntPowerPacket(PowerIndex.POWER_2, invincibleState ? 1 : 0);

        if (!this.invincibleState){
            setCooldownCheck();
        }
        invincibleState = !invincibleState;
    }

    @Override
    public boolean tryIntPower(int move, boolean forced, int chargeTime){
        if (move == PowerIndex.POWER_2) {
            invincibleState = chargeTime == 1;
        }

        return super.tryIntPower(move, forced, chargeTime);
    }

    public void switchMode(){
        if (mode == 1){
            mode = 2;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.century_stances.neutral_stance").withStyle(ChatFormatting.AQUA), true);}
        } else if (mode == 2) {
            mode = 3;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.century_stances.knockback_stance").withStyle(ChatFormatting.GREEN), true);}
        } else if (mode == 3) {
            mode = 4;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.century_stances.redstone_stance").withStyle(ChatFormatting.RED), true);}
        } else{
            mode = 1;
            if (!isClient()){((ServerPlayer) this.self).displayClientMessage(Component.translatable("text.roundabout.century_stances.ground_stance").withStyle(ChatFormatting.DARK_GREEN), true);}
        }

        if (this.getSelf() instanceof Player) {
            S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(),Powers20thCenturyBoy.CLIENT_SYNC, mode);
        }
    }


    public void setInvincibleState(boolean invincible) {
        setInvincibleState(invincible, false);
    }
    public void setInvincibleState(boolean invincible, boolean loading) {
        if (isDazed(self)) { return; }

        if (self instanceof Mob) {
            if (invincible == invincibleState) {
                return;
            }
        }

        if (invincible) {
            if (self.isPassenger() && !self.level().isClientSide()) {
                Vec3 vec = self.getVehicle().getDismountLocationForPassenger(self);
                self.stopRiding();
                self.dismountTo(vec.x, vec.y, vec.z);
            }
        }
        ((ILivingEntityAccess) self).roundabout$setSharedFlag(7, false);
        ((ILivingEntityAccess) self).roundabout$setSharedFlag(4, false);

        invincibleState = invincible;
        if (invincible) {
            if (this.self.getItemInHand(this.self.getUsedItemHand()).getItem() instanceof FirearmItem){
                ItemStack stack = this.self.getItemInHand(this.self.getUsedItemHand());
                FirearmItem gun = (FirearmItem) stack.getItem();
                gun.cancelReload(stack, (Player) this.self);
            }
            switch (mode) {
                case 1 -> {
                    staticMode = 1;
                    playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.CENTURY_BOY_GROUND_STANCE_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
                case 2 -> {
                    staticMode = 2;
                    playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.CENTURY_BOY_NORMAL_STANCE_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
                case 3 -> {
                    staticMode = 3;
                    playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.CENTURY_BOY_PROPEL_STANCE_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
                case 4 -> {
                    staticMode = 4;
                    playSoundIfPossible(self.level(),null, this.getSelf().blockPosition(), ModSounds.CENTURY_BOY_OUTPUT_STANCE_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
            }
            this.self.stopUsingItem();
            if(this.isClient()){ClientUtil.stopDestroyingBlock();}

            if (self instanceof Player PL && !ClientNetworking.getAppropriateConfig().centuryBoySettings.CBCanMoveCamera) {
                playerheadRotY = PL.getViewYRot(1);
                playerheadRotX = PL.getViewXRot(1);
            }
        } else {
            staticMode = 0;
        }
        if (!isClient()) {
            if (self instanceof ServerPlayer PL) {
                ((StandUser) PL).roundabout$setStandAnimation((byte) staticMode);
            }

            if (self instanceof Mob) {
                StandUser SU = ((StandUser)self);
                if (invincible) {
                    SU.roundabout$setIdlePosX((byte)0);
                }else if (SU.roundabout$getIdlePos() != (byte)1){
                    ((StandUser)self).roundabout$setIdlePosX((byte)1);
                }
            }
        }

        if (!loading) {
            saveDiscAndSync();
        }
    }

    private List<BlockPos> getClosestImpactBlock(LivingEntity player) {
        Level level = player.level();


        BlockPos floor = player.blockPosition().immutable();

        BlockPos[] poss = new BlockPos[]{floor, floor.north(), floor.south(), floor.west(), floor.east(),
                floor.north().west(), floor.south().west(),floor.north().east(), floor.south().east(), floor.above(),
                floor.below(), floor.above().north(), floor.below().north(), floor.above().south(), floor.below().south(),
                floor.above().west(), floor.below().west(),floor.above().east(), floor.below().east(),
                floor.above().north().west(), floor.below().north().west(), floor.above().north().east(), floor.below().north().east(),
                floor.above().south().west(), floor.below().south().west(),floor.above().south().east(), floor.below().south().east()};

        List<BlockPos> trupos = new ArrayList<>();

        for (int i = 0; i < poss.length; i++) {
            if (!level.getBlockState(poss[i]).isAir()){
                trupos.add(poss[i].immutable());
            }
        }

        return trupos;
    }
    private static final Map<BlockPos, Integer> BLOCK_DMG_MAP = new HashMap<>();
    private static final Map<UUID, Long> GROUND_STANCE_COOLDOWN = new HashMap<>();

    public boolean isUnblockable(DamageSource source){
        if (source.is(DamageTypes.FELL_OUT_OF_WORLD) ||
                source.is(DamageTypes.WITHER) ||
                source.is(DamageTypes.DRAGON_BREATH) ||
                source.is(ModDamageTypes.GO_BEYOND) ||
                source.is(DamageTypes.GENERIC_KILL) ||
                source.is(ModDamageTypes.INFINITE_SPIN) ||
                source.is(ModDamageTypes.BRAIN_DEAD)

        ) {
            return true;
        }
        return false;
    }
    @SuppressWarnings("deprecation")
    @Override
    public boolean interceptIncomingHarm(DamageSource source, float amount) {
        if (invincibleState) {
            if (shouldAntiStall()) {
                if (source.getEntity() instanceof Player || MainUtil.isBossMob(source.getEntity())) {
                    waitTicks = 200;
                    shouldDefenceTick = true;
                    if (self instanceof Player) {
                        S2CPacketUtil.sendIntPowerDataPacket((Player) this.getSelf(), PowerIndex.POWER_1_BONUS, 1);
                    }
                }
            }
            StandUser user = getStandUserSelf();

            if (ClientNetworking.getAppropriateConfig().centuryBoySettings.CBHasDurability && hasStandActive(this.getSelf())) {
                if (amount > ClientNetworking.getAppropriateConfig().centuryBoySettings.CBDurability) {
                    user.roundabout$breakGuard();
                    playSoundIfPossible(self.level(),null, this.self.blockPosition(), SoundEvents.SHIELD_BREAK, SoundSource.PLAYERS, 1F, 1.5F);
                    if (self instanceof Player player) {
                        player.getCooldowns().addCooldown(Items.SHIELD, 100);
                    }
                } else {
                    user.roundabout$damageGuard(amount);
                    if (user.roundabout$getGuardBroken()) {
                        playSoundIfPossible(self.level(),null, this.self.blockPosition(), SoundEvents.SHIELD_BREAK, SoundSource.PLAYERS, 1F, 1.5F);
                        if (self instanceof Player player) {
                            player.getCooldowns().addCooldown(Items.SHIELD, 100);
                        }
                    }
                }
                if (user.roundabout$getGuardBroken()) {
                    return false;
                }
            }

            if (user.roundabout$getStandPowers() instanceof Powers20thCenturyBoy PCB) {

                if (isUnblockable(source)
                ) {
                    return false;
                }

                if (PCB.staticMode == 4) {
                    self.hurtMarked = true;
                    Level level = self.level();

                    if (!level.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_REDSTONE_INTERFERENCE)) {
                        deflect();
                        return true;
                    }

                    if (source.getDirectEntity() instanceof Projectile PJ && (PJ.getOwner() == self || PJ.getOwner() == null)) {
                        return true;
                    }

                    BlockPos playerPos = self.getOnPos();

                    int range = (amount < 10) ? 2 : (amount <= 20) ? 3 : (amount > 20) ? 4 : 2;
                    BlockPos corner1 = playerPos.offset(-range, -range, -range);
                    BlockPos corner2 = playerPos.offset(range, range, range);

                    Set<BlockPos> doorOtherParts = new HashSet<>();
                    for (BlockPos targetPos : BlockPos.betweenClosed(corner1, corner2)) {
                        if (!ClaimsCheck.canInteractBlock((ServerLevel) self.level(), self, targetPos)) {
                            continue;
                        }

                        BlockState state = level.getBlockState(targetPos);
                        Block block = state.getBlock();
                        if (block instanceof TntBlock tnt) {
                            tnt.explode(level, targetPos);
                            level.setBlock(targetPos, Blocks.AIR.defaultBlockState(), 11);
                        } else if (block instanceof ObserverBlock observer) {
                            if (!level.getBlockTicks().hasScheduledTick(targetPos, observer)) {
                                level.scheduleTick(targetPos, observer, 2);
                            }
                        } else if (block instanceof SculkSensorBlock || block instanceof CalibratedSculkSensorBlock) {
                            if (!level.getBlockTicks().hasScheduledTick(targetPos, block)) {
                                level.gameEvent(self, GameEvent.PROJECTILE_LAND, self.position());
                            }
                        } else if (((block instanceof LeverBlock) || (block instanceof ButtonBlock))
                                            && this.getSelf() instanceof Player PE) {
                            BlockHitResult blockHit = new BlockHitResult(
                                    new Vec3(targetPos.getX(), targetPos.getY(), targetPos.getZ()), Direction.UP,
                                    targetPos, false);
                            block.use(state, this.getSelf().level(), targetPos, PE, PE.getUsedItemHand(), blockHit);
                        } else if (((block instanceof DoorBlock && !doorOtherParts.contains(targetPos)) || (block instanceof TrapDoorBlock)
                                || (block instanceof FenceGateBlock)) && getSelf() instanceof Player PE) {
                            state = state.cycle(BlockStateProperties.OPEN);
                            level.setBlock(targetPos, state, 10);
                            level.gameEvent(PE, ((Boolean) state.getValue(BlockStateProperties.OPEN)) ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, targetPos);
                            if (block instanceof DoorBlock) {
                                doorOtherParts.add(state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER ? targetPos.above() : targetPos.below());
                            }
                        } else if (block instanceof RedstoneLampBlock lamp) {
                            boolean lit = state.getValue(RedstoneLampBlock.LIT);
                            level.setBlock(targetPos, state.setValue(RedstoneLampBlock.LIT, !lit), 3);
                            level.scheduleTick(targetPos, lamp, 50);
                        }
                    }

                    deflect();
                    return true;
                } else if (PCB.staticMode == 1) {
                    if (!ClientNetworking.getAppropriateConfig().centuryBoySettings.buffedGroundStance) {
                        if (MainUtil.CenturyBoyReactionBacklistDamage(source)) {
                            return true;
                        }

                        if (source.getDirectEntity() instanceof Projectile PJ && (PJ.getOwner() == self || PJ.getOwner() == null)) {
                            return true;
                        }
                    }

                    self.hurtMarked = true;
                    Level level = self.level();

                    if (/*ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims
                            || */!level.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)
                            || !(this.getSelf() instanceof Player && MainUtil.getIsGamemodeApproriateForGrief(self))

                    ) {
                        deflect();
                        return true;
                    }


                    long currentTime = System.currentTimeMillis();
                    UUID playerUUID = self.getUUID();
                    long lastTriggered = GROUND_STANCE_COOLDOWN.getOrDefault(playerUUID, 0L);
                    if (currentTime - lastTriggered < 1000) {
                        deflect();
                        return true;
                    }

                    int breakstat = (amount <= 12) ? 2 : (amount <= 18) ? 3 : (amount <= 35) ? 5 : 10;
                    List<BlockPos> blocks = getClosestImpactBlock(self);

                    for (BlockPos pos : blocks) {
                        BlockPos immut = pos.immutable();
                        if (self.level() instanceof ServerLevel SL && !ClaimsCheck.canBreakBlock(SL, self, immut)) {
                            continue;
                        }

                        BlockState state = level.getBlockState(immut);

                        if (state.getDestroySpeed(level, immut) < 0) continue;

                        int currentDmg = BLOCK_DMG_MAP.getOrDefault(immut, 0);
                        int newDmg = currentDmg + breakstat;
                        int crackId = immut.hashCode();

                        if (newDmg >= 10) {
                            boolean shouldMineWithMode =!state.requiresCorrectToolForDrops();
                            boolean canMineWithTool = ClientNetworking.getAppropriateConfig().centuryBoySettings.minesWithBestTool
                                    && MainUtil.canMineWithAnyInventoryTool(self,state);

                            level.destroyBlock(immut, shouldMineWithMode || canMineWithTool);
                            BLOCK_DMG_MAP.remove(immut);
                            level.destroyBlockProgress(crackId, immut, -1);
                            GROUND_STANCE_COOLDOWN.put(playerUUID, currentTime);
                        } else {
                            BLOCK_DMG_MAP.put(immut, newDmg);
                            level.destroyBlockProgress(crackId, immut, newDmg);
                        }

                        deflect();
                    }
                    return true;
                } else if (PCB.staticMode == 3) {
                    self.hurtMarked = true;
                    Entity entity = source.getEntity();

                    if (ClientNetworking.getAppropriateConfig().centuryBoySettings.oldKnockbackStance) {
                        if (entity != null) {
                            deflect();
                            this.self.setDeltaMovement(
                                    this.self.position().subtract(
                                            source.getSourcePosition()).multiply(new Vec3(amount / 7.5, amount / 7.5, amount / 7.5)));
                        }
                    } else {
                        if (entity != null) {
                            double x = entity.getX() - self.getX();
                            double z;
                            for (z = entity.getZ() - self.getZ(); x * x + z * z < 1.0E-4; z = (Math.random() - Math.random()) * 0.01) {
                                x = (Math.random() - Math.random()) * 0.01;
                            }

                            if (entity.getType() == EntityType.IRON_GOLEM) {
                                self.knockback(2.8F, x * 2, z * 2);
                            } else {
                                self.knockback(0.8F, x * 2, z * 2);
                            }
                        }
                    }
                    deflect();
                    return true;
                }
            }

            if (staticMode == 3) {
                if (ClientNetworking.getAppropriateConfig().centuryBoySettings.oldKnockbackStance) {
                    if (source.getEntity() != null) {
                        deflect();
                        this.self.setDeltaMovement(
                                this.self.position().subtract(
                                        source.getSourcePosition()).multiply(new Vec3(amount / 7.5, amount / 7.5, amount / 7.5)));
                        return true;
                    }
                } else {
                    deflect();
                    return true;
                }
            }

            if (staticMode == 4) {
                deflect();
                return true;
            }

            if (staticMode == 1) {
                deflect();
                if (!ClientNetworking.getAppropriateConfig().centuryBoySettings.buffedGroundStance) {
                    /*if (source.is(DamageTypes.STARVE) || source.is(DamageTypes.IN_FIRE) ||
                            source.is(DamageTypes.LAVA) || source.is(DamageTypes.DROWN) ||
                            source.is(ModDamageTypes.SUNLIGHT)) {*/
                    if (MainUtil.CenturyBoyReactionBacklistDamage(source)) {
                        return false;
                    }
                }
                return true;
            }

            if (invincibleState) {
                if (source.is(DamageTypes.FELL_OUT_OF_WORLD) ||
                        source.is(DamageTypes.WITHER) ||
                        source.is(DamageTypes.DRAGON_BREATH) ||
                        source.is(ModDamageTypes.GO_BEYOND) ||
                        source.is(DamageTypes.GENERIC_KILL) ||
                        source.is(ModDamageTypes.INFINITE_SPIN) ||
                        source.is(ModDamageTypes.BRAIN_DEAD)
                ) {
                    return false;
                } else {
                    deflect();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public float inputSpeedModifiers(float basis) {
        if (invincibleState){
            return 0;
        }
        return super.inputSpeedModifiers(basis);
    }

    @Override public boolean cancelSprintParticles() {return invincibleState;}

    @Override
    public boolean cancelItemUse() {
        return invincibleState;
    }

    private int getStallingPenalityCap() { return 120; }
    private float getPenalityMultiplier() {return 1.5F; }

    private void setCooldownCheck() {
        if (ClientNetworking.getAppropriateConfig().centuryBoySettings.useOldStallSytem) { return; }

        int normalCooldown = ConfigManager.getConfig().centuryBoySettings.invincibilityCooldown;
        int punishment = 0;
        int check = getMaxDefenceTicks() - currentDefenseTicks;
        if (check > getStallingPenalityCap()) {
            punishment = Math.round((check - getStallingPenalityCap()) * getPenalityMultiplier());
        }

        if (!isClient()) {
            if (this.getSelf() instanceof Player) {
                S2CPacketUtil.sendCooldownSyncPacket(((ServerPlayer) this.getSelf()), PowerIndex.SKILL_2, normalCooldown + punishment);
            }
        }
        this.setCooldown(PowerIndex.SKILL_2, normalCooldown + punishment);
    }

    private float playerheadRotY = 0;
    private float playerheadRotX = 0;

    @Override
    public void tickPower() {
        if (!hasStandActive(this.getSelf()) && !self.level().isClientSide()){
            if (invincibleState){
                setCooldownCheck();
                //this.setCooldown(PowerIndex.SKILL_2, ConfigManager.getConfig().centuryBoySettings.invincibilityCooldown);
                invincibleState = false;
                saveDiscAndSync();
            }
            staticMode = 0;
        }

        /*
        if (self instanceof AbstractSkeleton SK && SK.level() != null && SK.getTarget() == null) {
            if (SK.level().canSeeSky(SK.blockPosition()) && SK.level().isDay() && SK.isOnFire()
                    && SK.getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
                if (!invincibleState) {
                    setInvincibleState(true, true);
                }
            }else {
                if (invincibleState) {
                    setInvincibleState(false, true);
                }
            }
        }
        */

        if(((StandUser)self).roundabout$isSealed()){
            if (self instanceof Player) {
                this.getStandUserSelf().roundabout$setStandAnimation((byte) 0);
                this.getStandUserSelf().roundabout$getWornStandAnimation().stop();
            }

            if(invincibleState){
                onStandSeal();
            }
        }

        if (deflectTicks > 0) deflectTicks--;

        if (!invincibleState){
            if (currentDefenseTicks < getMaxDefenceTicks()){
                currentDefenseTicks += getChargeDefenseTicks();
            }
            if (shouldDefenceTick && waitTicks > 0){
                waitTicks--;
            }
        } else {
            if (shouldDefenceTick){
                currentDefenseTicks--;
            }
            if (currentDefenseTicks < 1){
                if (ClientNetworking.getAppropriateConfig().centuryBoySettings.useOldStallSytem) {
                    if (!self.level().isClientSide()) {
                        this.getSelf().hurt(ModDamageTypes.of(self.level(), ModDamageTypes.BRAIN_DEAD, this.self),
                                self.getMaxHealth() + 4f);
                    }
                } else {
                    if (!self.level().isClientSide()) {
                        setCooldownCheck();
                        if (invincibleState) {
                            setInvincibleState(false);
                        }
                    }
                }
            }
        }
        if (waitTicks <= 0){
            shouldDefenceTick = false;
        }
    }

    public void tickPowerEnd(){
        super.tickPowerEnd();
        if (invincibleState && self instanceof Player PL && !ClientNetworking.getAppropriateConfig().centuryBoySettings.CBCanMoveCamera) {
            PL.setYHeadRot(playerheadRotY);
            PL.setXRot(playerheadRotX);
        }
    }

    double gticks = 0;
    @Override
    public void tickMobAI(LivingEntity attackTarget) {
        if (attackTarget != null && attackTarget.isAlive()) {
            double dist = attackTarget.distanceTo(this.getSelf());
            boolean isSkel = this.getSelf() instanceof Skeleton;

            if (isSkel) {
                staticMode = 3;
                mode = 3;
            } else {
                staticMode = 2;
                mode = 2;
            }

            if (gticks <= 0){
                if (currentDefenseTicks < 40) {
                    if (invincibleState) {
                        setInvincibleState(false, true);
                    }
                } else if (currentDefenseTicks > 100 || invincibleState) {
                    if (isSkel) {
                        if (dist > 6) {
                            if (invincibleState) {
                                setInvincibleState(false, true);
                                gticks += 80;
                            }
                        } else if (!invincibleState) {
                            setInvincibleState(true,true);
                        }
                    } else {
                        if (dist <= 2) {
                            if (invincibleState) {
                                setInvincibleState(false, true);
                                gticks += 80;
                            }
                        } else if (!invincibleState && dist > 2) {
                            setInvincibleState(true, true);
                        }
                    }
                }


            }else {
                gticks--;
            }
        }
    }

    @Override
    public boolean disableMobAiAttack() {
        return invincibleState;
    }

    @Override
    public boolean canHitPose(byte old, byte to){
        if (invincibleState) {
            return to == 0;
        }
        return true;
    }

    @Override
    public void onPoseEmoteSwitch(byte from, byte to){
        if (!self.level().isClientSide()){
            if (to != 0){
                setInvincibleState(false);
            }
        }
    }

    @Override
    public void tickStandRejection(MobEffectInstance effect) {
        if (!self.level().isClientSide()){
        this.invincibleState = true;
        mode = 1;
        staticMode = 1;
        if (!isClient()) {
            if (self instanceof ServerPlayer PL) {
                ((StandUser) PL).roundabout$setStandAnimation((byte) staticMode);
            }

            if (effect.getDuration() == 10) {
                this.invincibleState = false;
            }
        }
        }
    }

    @Override
    public void updatePowerInt(byte activePower, int data) {
        switch (activePower){
            case Powers20thCenturyBoy.CLIENT_SYNC -> {
                this.mode = data;
            }
            case PowerIndex.POWER_1_BONUS -> {
                shouldDefenceTick = data == 1;
            }
        }
        super.updatePowerInt(activePower,data);

    }

    /** animation thingy **/
    public static AnimationDefinition getAnimation(StandUser SU, boolean fp){
        AnimationDefinition anim = null;
        if (SU.roundabout$getStandPowers() instanceof Powers20thCenturyBoy PCB){
            if (!fp){
                switch (SU.roundabout$getStandAnimation()){
                    case 1 -> anim = CenturyBoyAnimations.ground;
                    case 2 -> anim = CenturyBoyAnimations.neutral;
                    case 3 -> anim = CenturyBoyAnimations.knockback;
                    case 4 -> anim = CenturyBoyAnimations.redstone;
                }
            } else{
                switch (SU.roundabout$getStandAnimation()){
                    case 1 -> anim = CenturyBoyAnimations.FPground;
                    case 2 -> anim = CenturyBoyAnimations.FPneutral;
                    case 3 -> anim = CenturyBoyAnimations.FPknockback;
                    case 4 -> anim = CenturyBoyAnimations.FPredstone;
                }
            }
        }
        return anim;
    }

    @Override
    public Component getPosName(byte posID) {
        switch (posID){
            case (byte) 1 -> {return Component.translatable("idle.roundabout.century_boy2"); }
            case (byte) 2 -> {return Component.translatable("idle.roundabout.century_boy3"); }
            default -> {return Component.translatable("idle.roundabout.century_boy1");}
        }

    }

    @Override
    public List<Byte> getPosList() {
        List<Byte> listy = Lists.newArrayList();
        listy.add((byte) 0);
        listy.add((byte) 1);
        listy.add((byte) 2);
        return listy;
    }

    /** sounds **/
    protected Byte getSummonSound() {return SoundIndex.SUMMON_SOUND;}
    @Override
    public SoundEvent getSoundFromByte(byte soundChoice) {
        switch (soundChoice){
            case SoundIndex.SUMMON_SOUND -> {
                return ModSounds.CENTURY_BOY_SUMMON_EVENT;
            }
        }
        return super.getSoundFromByte(soundChoice);
    }

    private int deflectTicks = 0;

    /** particles **/
    private void deflect(){
        if (deflectTicks > 0) {
            return;
        }
        Level level = this.self.level();
        BlockPos playerpos = this.self.getOnPos();
        BlockState state = level.getBlockState(playerpos);

        if (!state.isAir()){
            double x = this.self.getX();
            double y = this.self.getY();
            double z = this.self.getZ();

            if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
                sendParticlesIfPossible(serverLevel,new BlockParticleOption(ParticleTypes.BLOCK, state), x, y, z,10,.2,.3, 0.3, .3);
            }
            double rand = Math.random() *2 + 1;
            if(rand > 2){
                level.playSound(null, this.getSelf().blockPosition(), ModSounds.CENTURY_BOY_HIT_2_EVENT, SoundSource.PLAYERS, 1F, 1.0F);
            } else {
                level.playSound(null, this.getSelf().blockPosition(), ModSounds.CENTURY_BOY_HIT_EVENT, SoundSource.PLAYERS, 1F, 1.0F);
            }
            deflectTicks += 4;
        }
    }

    /** hud **/
    @Override
    public boolean replaceHudActively() {
        return (invincibleState || currentDefenseTicks < getMaxDefenceTicks());
    }
    public void getReplacementHUD(GuiGraphics context, Player cameraPlayer, int screenWidth, int screenHeight, int x,
                                  boolean removeNum){
        StandHudRender.renderCenturyBoyHud(context,cameraPlayer,screenWidth,screenHeight,x);
    }


    public int getMaxDefenceTicks() {
        return maxDefenceTicks;
    }
    public int getDefenceTicks() {
        return currentDefenseTicks;
    }
    private int getChargeDefenseTicks() {
        return chargingDefenseTicks;
    }
}
