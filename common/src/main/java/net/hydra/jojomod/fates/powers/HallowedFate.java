package net.hydra.jojomod.fates.powers;

import com.google.common.collect.Lists;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.ILevelAccess;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.HallowedData;
import net.hydra.jojomod.event.VampireData;
import net.hydra.jojomod.event.index.CorpseParts;
import net.hydra.jojomod.event.index.LocacacaCurseIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.fates.FatePowers;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HallowedFate extends FatePowers {
    // look at HallowedData for corpse parts tracking
    // move bytes
    private static final byte
            DEBUG_PRINT_THING = 53,
            SCAN = 54;

    // basic setup stuff here
    public HallowedFate() {
        super();
    }

    public HallowedFate(LivingEntity self) {
        super(self);
    }

    /**
     * This is imporant, on every fate class, override this and do something like
     * return new VampireFate(entity);
     */
    public FatePowers generateFatePowers(LivingEntity entity) {
        return new HallowedFate(entity);
    }

    @Override
    /**The text name of the fate*/
    public Component getFateName() {
        return Component.translatable("text.roundabout.fate.hallowed");
    }

    // start of move methods

    @Override
    public void powerActivate(PowerContext context) {
        switch (context) {
            case SKILL_2_NORMAL, SKILL_2_CROUCH -> {
                setScanClient();
            }
            case SKILL_3_NORMAL -> {
                if (hasPart(CorpseParts.LEGS)) {
                    dash();
                }
            }
            // debug thing to test the corpse part byte tracker
            case SKILL_4_NORMAL -> {
                if (this.getSelf() instanceof IPlayerEntity playerEntity) {
                    HallowedData data = playerEntity.rdbt$getHallowedData();
                    List<String> activeParts = new ArrayList<>();
                    for (CorpseParts part : CorpseParts.values()) {
                        if (data.hasPart(part)) {
                            activeParts.add(part.name());
                        }
                    }
                    Roundabout.LOGGER.info("Active corpse parts client (mask={}): {}",
                            data.corpsePartsMask,
                            activeParts.isEmpty() ? "none" : String.join(", ", activeParts));
                }
                ((StandUser) this.getSelf()).roundabout$tryPower(DEBUG_PRINT_THING, true);
                tryPowerPacket(DEBUG_PRINT_THING);
            }
        }
    }

    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == DEBUG_PRINT_THING) {
            return executePrintThing();
        } else if (move == SCAN) {
            setScanServer();
        }
        else if (move == PowerIndex.NONE && this.getSelf() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.stopBallPilotServer();
        }
        return super.setPowerOther(move, lastMove);
    }

    private boolean executePrintThing() {
        if (this.getSelf() instanceof IPlayerEntity playerEntity) {
            HallowedData data = playerEntity.rdbt$getHallowedData();
            List<String> activeParts = new ArrayList<>();
            for (CorpseParts part : CorpseParts.values()) {
                if (data.hasPart(part)) {
                    activeParts.add(part.name());
                }
            }
            Roundabout.LOGGER.info("Active corpse parts server (mask={}): {}",
                    data.corpsePartsMask,
                    activeParts.isEmpty() ? "none" : String.join(", ", activeParts));
            return true;
        }
        return false;
    }

    // legs start

    @Override
    public float getJumpDamageMult() {
        if (hasPart(CorpseParts.LEGS)) return 0.5F;
        return super.getJumpDamageMult();
    }

    // legs end

    // right eye start

    public void setScanClient(){
        if (!hasAnEye()) return;
        if (isScanning()){
            stopScanClient();
            return;
        }
        tryPower(SCAN, true);
        if (this.getSelf() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.tryStartBallPilotClient();
        }
        tryPowerPacket(SCAN);
    }

    public void setScanServer(){
        if (this.getSelf() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.tryStartBallPilotServer();
        }
        setAttackTimeDuring(0);
        setActivePower(SCAN);
    }

    public void stopScanClient(){
        if (this.getSelf() instanceof Player player
                && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
            spin.stopBallPilotClient();
        }
        tryPower(PowerIndex.NONE,true);
        tryPowerPacket(PowerIndex.NONE);
    }

    @Override
    public boolean highlightsEntity(Entity ent, Player player){
        Entity origin = player;
        if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers spin && spin.isPilotingBall()) {
            Entity piloted = spin.getPilotedBall();
            if (piloted != null) {
                origin = piloted;
            }
        }
        return isScanning() && MainUtil.getMobBleed(ent) && (!isSoundStolen(ent)) && ent.distanceTo(origin) <= getScanDistance();
    }

    @Override
    public int highlightsEntityColor(Entity ent, Player player) {
        return 0xa1e269;
    }

    private boolean isSoundStolen(Entity ent){
        if ((((ILevelAccess)ent.level()).roundabout$isSoundPlunderedEntity(ent)) ||
                (((ILevelAccess)ent.level()).roundabout$isSoundPlundered(ent.blockPosition()))){
            return true;
        }
        if (ent instanceof LivingEntity LE && ((StandUser)LE).roundabout$getLocacacaCurse() == LocacacaCurseIndex.HEART)
            return true;
        return false;
    }

    // right eye end

    // end of move methods

    // icons start

    /*
     * Renders the icons for the stand's abilities on the GUI. Comments will specify
     * if icon is for courching, blocking, or normal.
     */
    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        // Ability 1 (Z)
        if (hasPart(CorpseParts.EARS)) {
            setSkillIcon(context, x, y, 1, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_2_SNEAK);
        }
        // Ability 2 (X)
        if (hasAnEye()) {
            setSkillIcon(context, x, y, 2, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_2_SNEAK);
        }
        // Ability 3 (C)
        if (hasPart(CorpseParts.LEGS)) {
            setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
        }
        // Ability 4 (V)
        if (hasPart(CorpseParts.SPINE)) {
            setSkillIcon(context, x, y, 4, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_2_SNEAK);
        }
    }

    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass){
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        boolean canContinue = true;
        for (int i = 0; canContinue; i++) {
            int leftOffset = 20 + (19 * (i / 3));
            int topOffset = 80 + (19 * (i % 3));
            switch (i) {
                case 0 -> $$1.add(drawSingleGUIIcon(context, 18, leftPos + leftOffset, topPos + topOffset, 0,
                        "ability.roundabout.hallowed_passive", "instruction.roundabout.passive",
                        StandIcons.HALLOWED, 1, level, bypass));
                case 1 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 2 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 3 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 4 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 5 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 6 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 7 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 8 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 9 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                case 10 -> $$1.add(drawSingleGUIIconHallowed(context, 18, leftPos + leftOffset, topPos + topOffset, hasPart(i-1),
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, i - 1, level, bypass));
                default -> canContinue = false;
            }
        }
        return $$1;
    }

    // the same as drawSingleGUIIcon, but levelToUnlock is replaced with a boolean check for the corpse parts
    public AbilityIconInstance drawSingleGUIIconHallowed(GuiGraphics context, int size, int startingLeft, int startingTop, boolean hasCorpsePart,
                                                 String nameSTR, String instructionStr, ResourceLocation draw, int extra, byte level, boolean bypass){
        Component name;
        if (!hasCorpsePart && !bypass) {
            context.blit(StandIcons.LOCKED_SQUARE_ICON, startingLeft, startingTop, 0, 0,size, size, size, size);
            context.blit(StandIcons.LOCKED, startingLeft+2, startingTop+2, 0, 0,size-4, size-4, size-4, size-4);
            name = Component.translatable("ability.roundabout.locked").withStyle(ChatFormatting.BOLD).
                    withStyle(ChatFormatting.DARK_GRAY);
        } else {
            context.blit(StandIcons.SQUARE_ICON, startingLeft, startingTop, 0, 0,size, size, size, size);
            context.blit(draw, startingLeft+2, startingTop+2, 0, 0,size-4, size-4, size-4, size-4);
            name = Component.translatable(nameSTR).withStyle(ChatFormatting.BOLD).
                    withStyle(ChatFormatting.DARK_PURPLE);
        }
        Component instruction;
        if (!hasCorpsePart && !bypass){
            instruction = Component.translatable("ability.roundabout.locked.ctrl").
                    withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.RED);
        } else {
            if (extra <= 0) {
                instruction = Component.translatable(instructionStr).withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.BLUE);
            } else {
                instruction = Component.translatable(instructionStr, "" + extra).withStyle(ChatFormatting.ITALIC).
                        withStyle(ChatFormatting.BLUE);

            }
        }
        Component description;
        // clever workaround to use the item name since the item registry ID and enum name are the exact same
        if (!hasCorpsePart && !bypass){
            CorpseParts part = getPartByBit(extra);
            Component partName = part != null
                    ? Component.translatable("item.roundabout." + part.name().toLowerCase(Locale.ROOT) + ".desc")
                    : Component.literal("?");
            description = Component.translatable("ability.roundabout.hallowed_locked.desc", partName).
                    withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.RED);
        } else {
            description = Component.translatable(nameSTR+".desc");
        }
        return new AbilityIconInstance(size,startingLeft,startingTop, 0,
                name,instruction,description,extra);
    }

    @Override
    public void handleCustomGUIClick(int i, int j, double mouseX, double mouseY){
        if (self.level().isClientSide()){
            //Heart
            if (isSurelyHovering(i + 20, j + 99, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.HEART)){
                    ClientUtil.clickHallowedSlot(1);
                }
            }
            //Left Arm
            if (isSurelyHovering(i + 20, j + 118, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.LEFT_ARM)){
                    ClientUtil.clickHallowedSlot(2);
                }
            }


            //Right Arm
            if (isSurelyHovering(i + 39, j + 80, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.RIGHT_ARM)){
                    ClientUtil.clickHallowedSlot(3);
                }
            }
            //Left Eye
            if (isSurelyHovering(i + 39, j + 99, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.RIGHT_EYE)){
                    ClientUtil.clickHallowedSlot(4);
                }
            }
            //Right Eye
            if (isSurelyHovering(i + 39, j + 118, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.LEFT_EYE)){
                    ClientUtil.clickHallowedSlot(5);
                }
            }

            //Legs
            if (isSurelyHovering(i + 58, j + 80, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.LEGS)){
                    ClientUtil.clickHallowedSlot(6);
                }
            }
            //Torso
            if (isSurelyHovering(i + 58, j + 99, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.TORSO)){
                    ClientUtil.clickHallowedSlot(7);
                }
            }
            //Spine
            if (isSurelyHovering(i + 58, j + 118, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.SPINE)){
                    ClientUtil.clickHallowedSlot(8);
                }
            }

            //Ears
            if (isSurelyHovering(i + 77, j + 80, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.EARS)){
                    ClientUtil.clickHallowedSlot(9);
                }
            }
            //Head
            if (isSurelyHovering(i + 77, j + 99, 19, 19, mouseX, mouseY)) {
                if (hasPart(CorpseParts.HEAD)){
                    ClientUtil.clickHallowedSlot(10);
                }
            }
        }
    }

    // icons end

    // getters and setters
    public boolean isScanning(){
        return getActivePower() == SCAN;
    }
    private boolean hasPart(CorpseParts part) {
        if (this.getSelf() instanceof IPlayerEntity playerEntity) {
            HallowedData data = playerEntity.rdbt$getHallowedData();
            return data.hasPart(part);
        }
        return false;
    }
    // same as above, but for bits instead of the enum for things like for loops
    private boolean hasPart(int bitIndex) {
        if (this.getSelf() instanceof IPlayerEntity playerEntity) {
            HallowedData data = playerEntity.rdbt$getHallowedData();
            return bitIndex >= 0 && bitIndex < 32 && (data.corpsePartsMask & CorpseParts.ALL_PARTS_MASK & (1 << bitIndex)) != 0;
        }
        return false;
    }
    private CorpseParts getPartByBit(int bitIndex) {
        CorpseParts[] parts = CorpseParts.values();
        return (bitIndex >= 0 && bitIndex < parts.length) ? parts[bitIndex] : null;
    }
    public boolean hasAnEye() {
        return hasPart(CorpseParts.LEFT_EYE) || hasPart(CorpseParts.RIGHT_EYE);
    }
    private boolean hasBothEyes() {
        return hasPart(CorpseParts.LEFT_EYE) && hasPart(CorpseParts.RIGHT_EYE);
    }
    // might be useful for the range check probably? idk, might as well add it
    private boolean hasAnEyeButNotBoth() {
        return hasAnEye() && !hasBothEyes();
    }
    private float getScanDistance() {
        return hasBothEyes() ? 30 : 10;
    }
}
