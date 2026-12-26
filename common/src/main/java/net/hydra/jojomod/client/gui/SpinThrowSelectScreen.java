package net.hydra.jojomod.client.gui;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IFatePlayer;
import net.hydra.jojomod.access.IKeyMapping;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.event.index.SpinThrowOptions;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.fates.powers.HallowedFate;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.powers.power_types.VampireGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersDiverDown;
import net.hydra.jojomod.util.config.ClientConfig;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.ChatFormatting;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import java.util.List;
import java.util.Optional;
import java.util.StringTokenizer;

public class SpinThrowSelectScreen extends Screen implements NoCancelInputScreen {
    static final ResourceLocation SPIN_MENU_LOCATION = new ResourceLocation(Roundabout.MOD_ID,
            "textures/gui/spin_gui/throw_selection.png");
    static final ResourceLocation WB_MENU_LOCATION = new ResourceLocation(Roundabout.MOD_ID,
            "textures/gui/spin_gui/wb_throw_selection.png");

    private ResourceLocation finalMenuTexture() {
        if (isWreckingBall) {
            return WB_MENU_LOCATION;
        } else {
            return SPIN_MENU_LOCATION;
        }
    }

    private SpinOption currentlyHovered;
    private int firstMouseX;
    private int firstMouseY;
    private boolean setFirstMousePos;
    private boolean caughtSomething = false;
    private boolean isWreckingBall;

    private final List<SpinToggleSlot> slots = Lists.newArrayList();

    public SpinThrowSelectScreen(boolean isWreckingBall) {
        super(GameNarrator.NO_TITLE);
        this.currentlyHovered = SpinOption.NONE;
        this.isWreckingBall = isWreckingBall;
    }

    @Override
    protected void init() {
        super.init();
        this.slots.clear();
        this.currentlyHovered = SpinOption.NONE;

        for (SpinOption option : SpinOption.VALUES) {
            this.slots.add(new SpinToggleSlot(
                    option,
                    this.width / 2 + option.xoff - 13,
                    this.height / 2 + option.yoff - 44
            ));
        }
    }

    public byte getConfigMask() {
        ClientConfig clientConfig = ConfigManager.getClientConfig();
        if (clientConfig != null && clientConfig.dynamicSettings != null && clientConfig.dynamicSettings.spinThrowConfig != null) {
            return (byte) (clientConfig.dynamicSettings.spinThrowConfig & 0xFF);
        }
        return 0;
    }

    public void setConfigMask(byte mask) {
        ClientConfig clientConfig = ConfigManager.getClientConfig();
        if (clientConfig != null && clientConfig.dynamicSettings != null) {
            int unsignedMask = mask & 0xFF;
            if (clientConfig.dynamicSettings.spinThrowConfig == null || clientConfig.dynamicSettings.spinThrowConfig != unsignedMask) {
                clientConfig.dynamicSettings.spinThrowConfig = unsignedMask;
                ConfigManager.saveClientConfig();
            }
        }
    }

    public boolean isOptionEnabled(int bitIndex) {
        if (bitIndex < 0 || bitIndex >= 8) {
            return false;
        }
        return (getConfigMask() & (1 << bitIndex)) != 0;
    }

    public void toggleOption(int bitIndex) {
        if (bitIndex < 0 || bitIndex >= 8) {
            return;
        }
        byte updated = (byte) (getConfigMask() ^ (1 << bitIndex));
        setConfigMask(updated);
    }

    private void syncConfigToServer() {
        Player pl = Minecraft.getInstance().player;
        if (pl != null) {
            if (((IPowersPlayer)pl).rdbt$getPowers() instanceof SpinGeneralPowers spin) {
                spin.spinConfigPacket();
            }
        }
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0) {
            // Left-click toggles the hovered option without closing the menu
            if (this.currentlyHovered != null && this.currentlyHovered != SpinOption.NONE && isOptionUnlocked(this.currentlyHovered)) {
                toggleOption(this.currentlyHovered.bitIndex);
                SoundManager soundManager = Minecraft.getInstance().getSoundManager();
                soundManager.play(SimpleSoundInstance.forUI(
                        ModSounds.GOLD_EXPERIENCE_MENU_EVENT,
                        (float) (1.05 + (Math.random() * 0.1F))
                ));
            }
            return true;
        } else if (button == 1) {
            // Right-click closes and syncs
            this.exitSpinConfig();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        if (this.minecraft != null && !roundabout$sameKeyOne(KeyInputRegistry.abilityOneKey)) {
            this.exitSpinConfig();
            if (this.minecraft.player != null) {
                StandUser su = (StandUser) this.minecraft.player;
                if (!su.roundabout$getStandPowers().isBarraging()) {
                    this.minecraft.options.keyUse.setDown(false);
                }
            }
        }
        return false;
    }

    public void exitSpinConfig() {
        this.syncConfigToServer();
        if (this.minecraft != null) {
            this.minecraft.setScreen(null);
        }
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        Options options = Minecraft.getInstance().options;
        if (options.keyUp.matches(keyCode, scanCode) ||
                options.keyDown.matches(keyCode, scanCode) ||
                options.keyLeft.matches(keyCode, scanCode) ||
                options.keyRight.matches(keyCode, scanCode) ||
                options.keyJump.matches(keyCode, scanCode) ||
                options.keyShift.matches(keyCode, scanCode)) {
            return false;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        if (this.checkToClose()) {
            return;
        }

        guiGraphics.pose().pushPose();
        RenderSystem.enableBlend();
        int bannerX = this.width / 2 - 74;
        int bannerY = this.height / 2 - 90;
        guiGraphics.blit(finalMenuTexture(), bannerX, bannerY, 0.0f, 0.0f, 149, 24, 256, 256);
        guiGraphics.pose().popPose();

        super.render(guiGraphics, mouseX, mouseY, partialTick);

        if (this.currentlyHovered != null) {
            Component title;
            boolean isUnlocked = isOptionUnlocked(this.currentlyHovered);

            if (this.currentlyHovered != SpinOption.NONE) {
                boolean enabled = isOptionEnabled(this.currentlyHovered.bitIndex);
                title = Component.literal(this.currentlyHovered.getName().getString());
            } else {
                title = this.currentlyHovered.getName();
            }

            guiGraphics.drawCenteredString(this.font, title, this.width / 2, bannerY + 7, -1);

            if (this.currentlyHovered != SpinOption.NONE) {
                List<Component> tooltipLines = Lists.newArrayList();
                if (!isUnlocked) {
                    tooltipLines.add(Component.translatable("ability.roundabout.locked"));
                } else {
                    for (String line : splitIntoLine(this.currentlyHovered.desc.getString(), 30)) {
                        tooltipLines.add(Component.literal(line));
                    }
                }
                guiGraphics.renderTooltip(this.font, tooltipLines, Optional.empty(), mouseX, mouseY);
            }
        }

        if (!this.setFirstMousePos) {
            this.firstMouseX = mouseX;
            this.firstMouseY = mouseY;
            this.setFirstMousePos = true;
        }

        caughtSomething = false;
        boolean mouseUnmoved = this.firstMouseX == mouseX && this.firstMouseY == mouseY;

        for (SpinToggleSlot slot : this.slots) {
            slot.render(guiGraphics, mouseX, mouseY, partialTick);
            slot.setSelected(this.currentlyHovered == slot.option);

            if (mouseUnmoved || !slot.isHoveredOrFocused()) {
                continue;
            }
            caughtSomething = true;

            if (slot.option != SpinOption.NONE && this.currentlyHovered != slot.option) {
                SoundManager soundManager = Minecraft.getInstance().getSoundManager();
                soundManager.play(SimpleSoundInstance.forUI(
                        ModSounds.GOLD_EXPERIENCE_MENU_EVENT,
                        (float) (0.95 + (Math.random() * 0.1F))
                ));
            }
            this.currentlyHovered = slot.option;
        }

        if (!caughtSomething) {
            this.currentlyHovered = SpinOption.NONE;
        }
    }

    public enum SpinOption {
        TRANSFER_STRIKE(Component.translatable("roundabout.spin_config.transfer_strike"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/spin_gui/gui_icons/transfer.png"),
                SpinThrowOptions.TRANSFER_STRIKE.bitIndex, -43, 31, Component.translatable("roundabout.spin_config.transfer_strike.desc")),
        BILLIARD_SHOT(Component.translatable("roundabout.spin_config.billiard_shot"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/spin_gui/gui_icons/billiard.png"),
                SpinThrowOptions.BILLIARD_SHOT.bitIndex, -28, 1, Component.translatable("roundabout.spin_config.billiard_shot.desc")),
        MEDICAL_BALL(Component.translatable("roundabout.spin_config.medical_ball"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/spin_gui/gui_icons/medical.png"),
                SpinThrowOptions.MEDICAL_BALL.bitIndex, 0, -16, Component.translatable("roundabout.spin_config.medical_ball.desc")),
        NERVE_STRIKE(Component.translatable("roundabout.spin_config.nerve_strike"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/spin_gui/gui_icons/nerve.png"),
                SpinThrowOptions.NERVE_STRIKE.bitIndex, 28, 1, Component.translatable("roundabout.spin_config.nerve_strike.desc")),
        EARTH_IMPACT(Component.translatable("roundabout.spin_config.earth_impact"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/spin_gui/gui_icons/earth.png"),
                SpinThrowOptions.EARTH_IMPACT.bitIndex, 42, 31, Component.translatable("roundabout.spin_config.earth_impact.desc")),
        RECONSTRUCTING_THROW(Component.translatable("roundabout.spin_config.reconstructing_throw"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/spin_gui/gui_icons/reconstruct.png"),
                SpinThrowOptions.RECONSTRUCTING_THROW.bitIndex, 28, 61, Component.translatable("roundabout.spin_config.reconstructing_throw.desc")),
        SCAN_SHOT(Component.translatable("roundabout.spin_config.scan_shot"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/spin_gui/gui_icons/eye.png"),
                SpinThrowOptions.SCAN_SHOT.bitIndex, -28, 61, Component.translatable("roundabout.spin_config.scan_shot.desc")),
        BALL_BREAKER(Component.translatable("roundabout.spin_config.ball_breaker"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/spin_gui/gui_icons/ball_breaker.png"),
                SpinThrowOptions.BALL_BREAKER.bitIndex, 0, 78, Component.translatable("roundabout.spin_config.ball_breaker.desc")),

        NONE(Component.translatable("roundabout.spin_config.none"),
                new ResourceLocation(Roundabout.MOD_ID, "textures/gui/ge_animal_icons/main_stand.png"),
                -1, 0, 31, Component.translatable("roundabout.stand_switch.main.desc"));

        protected static final SpinOption[] VALUES = new SpinOption[]{
                TRANSFER_STRIKE, BILLIARD_SHOT, MEDICAL_BALL, NERVE_STRIKE,
                EARTH_IMPACT, RECONSTRUCTING_THROW, SCAN_SHOT, BALL_BREAKER,
                NONE
        };

        final Component name;
        final Component desc;
        final ResourceLocation rl;
        final int bitIndex;
        final int xoff;
        final int yoff;

        SpinOption(Component name, ResourceLocation rl, int bitIndex, int xoff, int yoff, Component desc) {
            this.name = name;
            this.rl = rl;
            this.bitIndex = bitIndex;
            this.xoff = xoff;
            this.yoff = yoff;
            this.desc = desc;
        }

        void drawIcon(GuiGraphics guiGraphics, int x, int y, boolean isUnlocked) {
            ResourceLocation texture = isUnlocked ? this.rl : StandIcons.LOCKED;
            guiGraphics.blit(texture, x - 1, y - 1, 0, 0, 18, 18, 18, 18);
        }

        Component getName() {
            return this.name;
        }
    }

    public class SpinToggleSlot extends AbstractWidget {
        final SpinOption option;
        private boolean isSelected;

        public SpinToggleSlot(SpinOption option, int x, int y) {
            super(x, y, 26, 26, option.getName());
            this.option = option;
        }

        @Override
        public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            RenderSystem.enableBlend();
            if (this.option != SpinOption.NONE) {
                boolean isUnlocked = isOptionUnlocked(this.option);
                boolean enabled = isUnlocked && isOptionEnabled(this.option.bitIndex);
                if (enabled) {
                    if (this.isSelected) {
                        this.drawSlotOnHovered(guiGraphics);
                    } else {
                        this.drawSlotOn(guiGraphics);
                    }
                } else {
                    if (this.isSelected) {
                        this.drawSlotOffHovered(guiGraphics);
                    } else {
                        this.drawSlotOff(guiGraphics);
                    }
                }
                this.option.drawIcon(guiGraphics, this.getX() + 5, this.getY() + 5, isUnlocked);
            }
            RenderSystem.disableBlend();
        }

        @Override
        public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }

        public void setSelected(boolean selected) {
            this.isSelected = selected;
        }

        private void drawSlotOff(GuiGraphics guiGraphics) {
            guiGraphics.blit(finalMenuTexture(), this.getX(), this.getY(), 3.0f, 27.0f, 26, 26, 256, 256);
        }

        private void drawSlotOffHovered(GuiGraphics guiGraphics) {
            guiGraphics.blit(finalMenuTexture(), this.getX() - 3, this.getY() - 3, 0.0f, 56.0f, 32, 32, 256, 256);
        }

        private void drawSlotOn(GuiGraphics guiGraphics) {
            guiGraphics.blit(finalMenuTexture(), this.getX(), this.getY(), 35.0f, 27.0f, 26, 26, 256, 256);
        }

        private void drawSlotOnHovered(GuiGraphics guiGraphics) {
            guiGraphics.blit(finalMenuTexture(), this.getX() - 3, this.getY() - 3, 32.0f, 56.0f, 32, 32, 256, 256);
        }
    }

    public boolean roundabout$sameKeyOne(KeyMapping key1) {
        return (key1.isDown()
                || (key1.same(this.minecraft.options.keyLoadHotbarActivator) && this.minecraft.options.keyLoadHotbarActivator.isDown())
                || (key1.same(this.minecraft.options.keySaveHotbarActivator) && this.minecraft.options.keySaveHotbarActivator.isDown()));
    }

    public boolean sameKeyOneX(KeyMapping key1, Options options) {
        return (InputConstants.isKeyDown(this.minecraft.getWindow().getWindow(), ((IKeyMapping) key1).roundabout$justTellMeTheKey().getValue())
                || (key1.same(options.keyLoadHotbarActivator) && InputConstants.isKeyDown(this.minecraft.getWindow().getWindow(), ((IKeyMapping) options.keyLoadHotbarActivator).roundabout$justTellMeTheKey().getValue()))
                || (key1.same(options.keySaveHotbarActivator) && InputConstants.isKeyDown(this.minecraft.getWindow().getWindow(), ((IKeyMapping) options.keySaveHotbarActivator).roundabout$justTellMeTheKey().getValue())));
    }

    private boolean checkToClose() {
        if (minecraft != null && sameKeyOneX(KeyInputRegistry.abilityTwoKey, this.minecraft.options)) {
            this.exitSpinConfig();
            return true;
        }
        return false;
    }

    public String[] splitIntoLine(String input, int maxCharInLine) {
        StringTokenizer tok = new StringTokenizer(input, " ");
        StringBuilder output = new StringBuilder(input.length());
        int lineLen = 0;
        while (tok.hasMoreTokens()) {
            String word = tok.nextToken();
            while (word.length() > maxCharInLine) {
                output.append(word, 0, maxCharInLine - lineLen).append("\n");
                word = word.substring(maxCharInLine - lineLen);
                lineLen = 0;
            }
            if (lineLen + word.length() > maxCharInLine) {
                output.append("\n");
                lineLen = 0;
            }
            output.append(word).append(" ");
            lineLen += word.length() + 1;
        }
        return output.toString().split("\n");
    }

    // used for scan shot and ball breaker checks and also level locks
    private boolean isOptionUnlocked(SpinOption option) {
        if (option == SpinOption.SCAN_SHOT) {
            Player player = Minecraft.getInstance().player;
            return player != null
                    && ((IFatePlayer) player).rdbt$getFatePowers() instanceof HallowedFate powers
                    && powers.hasAnEye();
        }
        if (option == SpinOption.BALL_BREAKER) {
            Player player = Minecraft.getInstance().player;
            return player != null
                    && ((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers powers
                    && powers.canExecuteBallBreaker();
        }
        return true;
    }
}