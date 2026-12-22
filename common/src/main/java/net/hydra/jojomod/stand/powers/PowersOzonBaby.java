package net.hydra.jojomod.stand.powers;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.stand.CinderellaEntity;
import net.hydra.jojomod.entity.stand.OzonBabyEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.SoundIndex;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.stand.powers.presets.NewDashPreset;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.PressureUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.UUID;

public class PowersOzonBaby extends NewDashPreset {
    public PowersOzonBaby(LivingEntity self) {
        super(self);
    }

    @Override
    public StandEntity getNewStandEntity(){
        return ModEntities.OZON_BABY.create(this.getSelf().level());
    }
    @Override
    public boolean canSummonStand(){
        return true;
    }
    @Override
    public StandPowers generateStandPowers(LivingEntity entity){
        return new PowersOzonBaby(entity);
    }

    @Override
    public boolean isSecondaryStand(){
        return true;
    }

    private UUID ozonBabyInstance = null;
    private boolean ozonBabyActive = false;
    public boolean isOzonBabyActive(UUID instance) {
        return instance != null
                && instance.equals(this.ozonBabyInstance);
    }

    public void removeOzonBaby() {
        this.ozonBabyInstance = null;
        this.ozonBabyActive = false;
    }

    @Override
    public void powerActivate(PowerContext context) {
        switch (context)
        {
            case SKILL_1_NORMAL, SKILL_1_CROUCH-> {
                OzonVisionClient();
            }
            case SKILL_2_NORMAL, SKILL_2_CROUCH -> {
                if (this.getSelf().level().isClientSide()) {
                    this.ozonBabyActive = !this.ozonBabyActive;
                }

                this.tryPowerPacket(PowerIndex.POWER_2);
            }
            case SKILL_3_NORMAL, SKILL_3_CROUCH -> {
                dash();
            }
        }
    }
    @Override
    public boolean setPowerOther(int move, int lastMove) {
        switch (move) {

            case PowerIndex.POWER_2 -> {
                OzonCreation();
                return true;
            }
        }
        return super.setPowerOther(move, lastMove);
    }
    private boolean pressureVision = false;

    public boolean isPressureVisionActive() {
        return this.pressureVision;
    }
    public static void renderPressure(LivingEntity entity,
                                      PoseStack matrixStack,
                                      MultiBufferSource bufferSource) {

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;

        if (player == null) return;

        if (((StandUser) player).roundabout$getStandPowers()
                instanceof PowersOzonBaby OB) {

            if (!OB.isPressureVisionActive()) return;

            if (entity == player
                    || !entity.isAlive()
                    || entity instanceof StandEntity
                    || entity.isInvisibleTo(player)
                    || player.distanceToSqr(entity) > 1024) {
                return;
            }

            String text = String.valueOf(
                    PressureUtil.getPressure(entity));

            matrixStack.pushPose();

            float height = entity.getNameTagOffsetY() + 0.275F;

            matrixStack.translate(0, height, 0);
            matrixStack.mulPose(
                    mc.getEntityRenderDispatcher().cameraOrientation());
            matrixStack.scale(-0.025F, -0.025F, 0.025F);

            Font font = mc.font;

            font.drawInBatch(
                    text,
                    -font.width(text) / 2.0F,
                    0,
                    0xFFFFFFFF,
                    false,
                    matrixStack.last().pose(),
                    bufferSource,
                    Font.DisplayMode.NORMAL,
                    0,
                    15728880
            );

            matrixStack.popPose();
        }
    }
    public void OzonVisionClient() {
        if (this.getSelf().level().isClientSide()) {
            this.pressureVision = !this.pressureVision;
        }
    }
    public void OzonCreation() {
        if (this.getSelf().level().isClientSide()) {
            return;
        }

        if (this.getSelf() instanceof Player player) {

            if (this.ozonBabyInstance != null) {
                removeOzonBaby();
                return;
            }

            this.ozonBabyInstance = UUID.randomUUID();
            this.ozonBabyActive = true;

            ItemStack stack = new ItemStack(
                    ModBlocks.OZON_BABY.asItem()
            );

            stack.getOrCreateTag().putUUID(
                    "OzonBabyOwner", player.getUUID()
            );

            stack.getOrCreateTag().putUUID(
                    "OzonBabyInstance", this.ozonBabyInstance
            );

            if (!player.getInventory().add(stack)) {
                player.drop(stack, false);
            }
        }
    }
    @Override
    public void onStandSwitch() {
        super.onStandSwitch();

        this.pressureVision = false;
        this.ozonBabyActive = false;

        if (!isClient()) {
            removeOzonBaby();
        }
    }
    @Override
    public Component getSkinName(byte skinId) {
        return getSkinNameT(skinId);
    }

    public static Component getSkinNameT(byte skinId){
        if (skinId == OzonBabyEntity.NIGHT) {
            return Component.translatable("skins.roundabout.ozon_baby.night");
        }/* if (skinId == CinderellaEntity.ZOMBIE_SKIN) {
            return Component.translatable("skins.roundabout.cinderella.zombie");
        } if (skinId == CinderellaEntity.JACK_SKIN) {
            return Component.translatable("skins.roundabout.cinderella.jack_in_the_box");
        } if (skinId == CinderellaEntity.BUSINESS_SKIN) {
            return Component.translatable("skins.roundabout.cinderella.business");
        } if (skinId == CinderellaEntity.FACE_OFF) {
            return Component.translatable("skins.roundabout.cinderella.face_off");
        }*/
        return Component.translatable("skins.roundabout.ozon_baby.part8");
    }
    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {

        if (this.pressureVision) {
            setSkillIcon(context, x, y, 1,
                    StandIcons.PRESSURE_VISION_OFF, PowerIndex.SKILL_1);
        }else setSkillIcon(context, x, y, 1, StandIcons.PRESSURE_VISION_ON, PowerIndex.SKILL_1);

        if(this.ozonBabyActive){
            setSkillIcon(context, x, y, 2, StandIcons.UNCREATE_OB_HOUSE, PowerIndex.SKILL_2);
        }else setSkillIcon(context, x, y, 2, StandIcons.CREATE_OB_HOUSE, PowerIndex.SKILL_2);

        setSkillIcon(context, x, y, 3, StandIcons.DODGE, PowerIndex.GLOBAL_DASH);
    }
    @Override
    protected Byte getSummonSound() {
        return SoundIndex.SUMMON_SOUND;
    }
    public SoundEvent getSoundFromByte(byte soundChoice){
        byte bt = ((StandUser)this.getSelf()).roundabout$getStandSkin();
        if (soundChoice == SoundIndex.SUMMON_SOUND) {
            return ModSounds.CINDERELLA_SUMMON_EVENT;
        }
        return super.getSoundFromByte(soundChoice);
    }
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos, int topPos, byte level, boolean bypass) {
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 80, 0, "ability.roundabout.pressure_vision_on",
                "instruction.roundabout.press_skill", StandIcons.PRESSURE_VISION_ON, 1, level, bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 99, 0, "ability.roundabout.pressure_vision_off",
                "instruction.roundabout.press_skill", StandIcons.PRESSURE_VISION_OFF,1,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 20, topPos + 118, 0, "ability.roundabout.create_ozon_baby",
                "instruction.roundabout.press_skill", StandIcons.CREATE_OB_HOUSE,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 80, 0, "ability.roundabout.uncreate_ozon_baby",
                "instruction.roundabout.press_skill", StandIcons.UNCREATE_OB_HOUSE,2,level,bypass));
        $$1.add(drawSingleGUIIcon(context, 18, leftPos + 39, topPos + 99, 0, "ability.roundabout.dodge",
                "instruction.roundabout.press_skill", StandIcons.DODGE,3,level,bypass));

        return $$1;
    }
    @Override
    public List<Byte> getSkinList() {
        List<Byte> $$1 = Lists.newArrayList();
        $$1.add(OzonBabyEntity.PART8);
        $$1.add(OzonBabyEntity.NIGHT);
        return $$1;
    }
    /*@Override
    public void tickStandRejection(MobEffectInstance effect){
        if (!this.getSelf().level().isClientSide()) {
            if (effect.getDuration() == 15) {
                MainUtil.makeFaceless(this.self,800,0,this.self);
                playSoundIfPossible(self.level(),null, this.self.blockPosition(), ModSounds.CINDERELLA_FAIL_EVENT,
                        SoundSource.PLAYERS, 1F, 1F);
            }
        }
    }*/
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
        return Component.literal(  "Lloyd10").withStyle(ChatFormatting.GREEN);
    }
}
