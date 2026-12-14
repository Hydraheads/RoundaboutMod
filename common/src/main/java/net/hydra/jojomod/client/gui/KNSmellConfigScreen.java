package net.hydra.jojomod.client.gui;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersKingNothing;
import net.hydra.jojomod.util.config.ClientConfig;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.apache.commons.compress.utils.Lists;

import java.util.List;

public class KNSmellConfigScreen extends Screen implements NoCancelInputScreen {

    public static final ResourceLocation GUI_LOCATION = Roundabout.location("textures/gui/kn_gui.png");

    private final PowersKingNothing powers;
    private final List<ScentButton> icons = Lists.newArrayList();
    private ToggleButton hiddenModeButton;
    private ToggleButton xRayModeButton;
    private final int ogActiveIndex;
    private int activeIndex;
    private int hoverIndex;
    private final boolean ogHiddenMode;
    private final boolean ogXRayMode;

    public KNSmellConfigScreen(PowersKingNothing PKN) {
        super(GameNarrator.NO_TITLE);
        powers = PKN;
        activeIndex = powers.activeSlot;
        ogActiveIndex = activeIndex;
        hoverIndex = -1;
        ogXRayMode = powers.isxRayMode();
        ogHiddenMode = powers.isHiddenMode();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    public void changeActiveIndex(int index) {
        if (index != activeIndex) {
            SoundManager soundmanager = Minecraft.getInstance().getSoundManager();
            soundmanager.play(SimpleSoundInstance.forUI(ModSounds.KING_NOTHING_GUI_CONFIRM_EVENT, 1f));
        }
        activeIndex = index;
    }

    @Override
    protected void init() {
        super.init();
        for (int i = 0; i < 5; i++) {
            icons.add(new ScentButton(this.width * (i + 2) / 8 - getVisualWidth(i) / 2,
                    this.height * 9 / 14 - getVisualHeight(i) / 2, i));
        }
        xRayModeButton =
                new ToggleButton(this.width / 2 - 102 - 30, this.height * 4 / 14 - 10, 240, 0, 240, 16,
                        Component.translatable("roundabout.king_nothing.x_ray_mode"), ogXRayMode);
        hiddenModeButton = new ToggleButton(this.width / 2 + 102 + 10, this.height * 4 / 14 - 10, 240, 32, 240, 48,
                Component.translatable("roundabout.king_nothing.hidden_mode"), ogHiddenMode);
    }

    @Override
    public void render(GuiGraphics $$0, int $$1, int $$2, float $$3) {
        super.render($$0, $$1, $$2, $$3);
        $$0.blit(GUI_LOCATION, this.width / 2 - 102, this.height * 4 / 14 - 17, 0, 129, 204, 34, 256, 256);
        xRayModeButton.render($$0, $$1, $$2, $$3);
        hiddenModeButton.render($$0, $$1, $$2, $$3);
        Component text = Component.translatable("roundabout.king_nothing.tracking_config");
        boolean noHover = true;
        boolean allowFocus = true;
        int prevHovered = hoverIndex;
        for (ScentButton ico : icons) {
            ico.render($$0, $$1, $$2, $$3);
            if (ico.isHovered() || (ico.isFocused() && allowFocus)) {
                text = ico.name;
                hoverIndex = ico.index;
                noHover = false;
                if (ico.isHovered()) {
                    allowFocus = false;
                    for (int i = 0; i < hoverIndex; i++) {
                        icons.get(i).setFocused(false);
                    }
                }
            }
            else if (ico.isFocused() && !allowFocus) {
                ico.setFocused(false);
            }
        }
        SoundManager soundmanager = Minecraft.getInstance().getSoundManager();
        if (noHover) {
            hoverIndex = -1;
        }
        else if (prevHovered != hoverIndex) {
            soundmanager.play(SimpleSoundInstance.forUI(ModSounds.KING_NOTHING_GUI_HOVER_EVENT, 1f));
        }
        if (hiddenModeButton.isHoveredOrFocused()) {
            text = hiddenModeButton.name;
            if (!hiddenModeButton.hasBeenHovered) {
                soundmanager.play(SimpleSoundInstance.forUI(ModSounds.KING_NOTHING_GUI_HOVER_EVENT, 1f));
            }
            hiddenModeButton.hasBeenHovered = true;
        }
        else {
            hiddenModeButton.hasBeenClicked = false;
            hiddenModeButton.hasBeenHovered = false;
        }
        if (xRayModeButton.isHoveredOrFocused()) {
            text = xRayModeButton.name;
            if (!xRayModeButton.hasBeenHovered) {
                soundmanager.play(SimpleSoundInstance.forUI(ModSounds.KING_NOTHING_GUI_HOVER_EVENT, 1f));
            }
            xRayModeButton.hasBeenHovered = true;
        }
        else {
            xRayModeButton.hasBeenClicked = false;
            xRayModeButton.hasBeenHovered = false;
        }
        $$0.drawString(this.minecraft.font, text, this.width / 2 - this.minecraft.font.width(text) / 2,
                this.height * 4 / 14 - this.minecraft.font.lineHeight / 2, 0x884488, false);
    }

    public class ScentButton extends AbstractWidget {
        final Component name;
        final int index;

        public ScentButton(int x, int y, int index) {
            super(x, y, getVisualWidth(index), getVisualHeight(index), powers.memorizedScentSlots.get(index).getName());
            name = powers.memorizedScentSlots.get(index).getName();
            this.index = index;
        }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int i, int i1, float v) {
            guiGraphics.setColor(1f, 1f, 1f, 1f);

            this.drawSlot(guiGraphics);
            this.drawIcon(guiGraphics);
        }

        private void drawSlot(GuiGraphics guiGraphics) {
            guiGraphics.blit(GUI_LOCATION, this.getX() - (isHoveredOrFocused() ? 4 : 0),
                    this.getY() - (isHoveredOrFocused() ? 2 : 0),
                    (index % 2 == 0 ? 7 : 50) + (!isActiveSlot() ? 0 : 98) - (isHoveredOrFocused() ? 4 : 0),
                    (index % 2 == 0 ? 34 : 41) + (isHoveredOrFocused() ? 44 : 0),
                    getVisualWidth(index) + ((isHoveredOrFocused() ? 7 : 0)),
                    getVisualHeight(index) + (isHoveredOrFocused() ? 7 : 0), 256, 256);
        }

        private void drawIcon(GuiGraphics guiGraphics) {
            guiGraphics.renderItem(powers.memorizedScentSlots.get(index).getItemStack(),
                    this.getX() + (index % 2 == 0 ? 7 : 14), this.getY() + (index % 2 != 0 ? 7 : 14));
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }

        private boolean isActiveSlot() {
            return activeIndex == index;
        }
    }

    public static class ToggleButton extends AbstractWidget {
        Component name;
        boolean on;
        int iconOnX;
        int iconOnY;
        int iconOffX;
        int iconOffY;
        boolean hasBeenClicked;
        boolean hasBeenHovered;

        public ToggleButton(int x, int y, int iconOnX, int iconOnY, int iconOffX, int iconOffY, Component name, boolean initialState) {
            super(x, y, 20, 20, name);
            this.name = name;
            on = initialState;
            this.iconOnX = iconOnX;
            this.iconOnY = iconOnY;
            this.iconOffX = iconOffX;
            this.iconOffY = iconOffY;
            this.hasBeenClicked = false;
            this.hasBeenHovered = false;
        }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int i, int i1, float v) {
            guiGraphics.setColor(1f, 1f, 1f, 1f);

            this.drawSlot(guiGraphics);
            this.drawIcon(guiGraphics);
        }

        private void drawSlot(GuiGraphics guiGraphics) {
            guiGraphics.blit(GUI_LOCATION, this.getX(), this.getY(), 142 + (isHoveredOrFocused() ? 20 : 0), 0, 20, 20);
        }

        private void drawIcon(GuiGraphics guiGraphics) {
            guiGraphics.blit(GUI_LOCATION, this.getX() + 2, this.getY() + 2, on ? iconOnX : iconOffX,
                    on ? iconOnY : iconOffY, 16, 16);
        }

        public void toggle() {
            SoundManager soundmanager = Minecraft.getInstance().getSoundManager();
            soundmanager.play(SimpleSoundInstance.forUI(ModSounds.KING_NOTHING_GUI_CONFIRM_EVENT, 1f));
            hasBeenClicked = true;
            on = !on;

        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }
    }

    public boolean roundabout$sameKeyOne(KeyMapping key1){
        return (key1.isDown() || (key1.same(this.minecraft.options.keyLoadHotbarActivator) && this.minecraft.options.keyLoadHotbarActivator.isDown())
                || (key1.same(this.minecraft.options.keySaveHotbarActivator) && this.minecraft.options.keySaveHotbarActivator.isDown())
        );
    }

    @Override
    public boolean keyReleased(int $$0, int $$1, int $$2) {
        if (this.minecraft != null && !(roundabout$sameKeyOne(KeyInputRegistry.abilityThreeKey)
                && (ClientUtil.isSneakToggleHeld() || minecraft.options.keyShift.isDown()))) {
            this.minecraft.setScreen(null);
            exitConfig();
        }
        return false;
    }

    public void exitConfig() {
        if (ClientConfig.getLocalInstance().kingNothingSettings.trackingConfigFastToggle) {
            if (hoverIndex != -1) {
                changeActiveIndex(hoverIndex);
            }
            if (hiddenModeButton.isHoveredOrFocused() && !hiddenModeButton.hasBeenClicked) {
                hiddenModeButton.toggle();
            }
            if (xRayModeButton.isHoveredOrFocused() && !xRayModeButton.hasBeenClicked) {
                xRayModeButton.toggle();
            }
        }
        if (ogActiveIndex != activeIndex) {
            powers.tryIntPowerPacket(PowerIndex.FALL_BRACE_FINISH, activeIndex);
            powers.tryIntPower(PowerIndex.FALL_BRACE_FINISH, true, activeIndex);
        }
        if (hiddenModeButton.on != ogHiddenMode) {
            powers.tryPowerPacket(PowerIndex.POWER_4_SNEAK_EXTRA);
            powers.tryPower(PowerIndex.POWER_4_SNEAK_EXTRA, true);
        }
        if (xRayModeButton.on != ogXRayMode) {
            powers.tryPowerPacket(PowerIndex.POWER_4_EXTRA);
            powers.tryPower(PowerIndex.POWER_4_EXTRA, true);
        }
    }

    @Override
    public boolean mouseClicked(double $$0, double $$1, int $$2) {
        if ($$2 == 0 && hoverIndex != -1) {
            changeActiveIndex(hoverIndex);
        }
        if ($$2 == 0 && hiddenModeButton.isHoveredOrFocused()) {
            hiddenModeButton.toggle();
        }
        if ($$2 == 0 && xRayModeButton.isHoveredOrFocused()) {
            xRayModeButton.toggle();
        }
        return super.mouseClicked($$0, $$1, $$2);
    }

    public static int getVisualHeight(int index) {
        return index % 2 != 0 ? 30 : 44;
    }

    public static int getVisualWidth(int index) {
        return index % 2 != 0 ? 44 : 30;
    }

    @Override
    public boolean keyPressed(int $$0, int $$1, int $$2) {
        if (this.minecraft != null && (Minecraft.getInstance().options.keyShift.matches($$0, $$1)
                && ClientUtil.isSneakToggleHeld() || KeyInputRegistry.summonKey.matches($$0, $$1))) {
            this.minecraft.setScreen(null);
            exitConfig();
        }
        for (int i = 0; i < 5; i++) {
            if (switchSlotUsingHotbar($$0, $$1, i)) {
                return true;
            }
        }
        return super.keyPressed($$0, $$1, $$2);
    }

    private boolean switchSlotUsingHotbar(int keyCode, int scanCode, int index) {
        boolean toReturn = false;
        if (Minecraft.getInstance().options.keyHotbarSlots[index].matches(keyCode, scanCode)) {
            Minecraft.getInstance().options.keyHotbarSlots[index].consumeClick();
            changeActiveIndex(index);
            for (ScentButton button : icons) {
                button.setFocused(button.index == index);
            }
            toReturn = true;
        }
        return toReturn;
    }
}
