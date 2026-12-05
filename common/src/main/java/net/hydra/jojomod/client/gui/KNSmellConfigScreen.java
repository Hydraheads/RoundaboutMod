package net.hydra.jojomod.client.gui;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.stand.powers.PowersKingNothing;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.apache.commons.compress.utils.Lists;

import java.util.List;

public class KNSmellConfigScreen extends Screen implements NoCancelInputScreen {

    public static final ResourceLocation GUI_LOCATION = Roundabout.location("textures/gui/kn_gui.png");

    private final PowersKingNothing powers;
    private final List<SwitchIcon> icons = Lists.newArrayList();
    private int activeIndex;

    public KNSmellConfigScreen(PowersKingNothing PKN) {
        super(GameNarrator.NO_TITLE);
        powers = PKN;
        activeIndex = powers.activeSlot;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    protected void init() {
        super.init();
        for (int i = 0; i < 5; i++) {
            icons.add(new SwitchIcon(this.width * (i + 1) / 6 - 15,
                    this.height * 9 / 14 - 15, 30, 30, i));
        }
    }

    @Override
    public void render(GuiGraphics $$0, int $$1, int $$2, float $$3) {
        super.render($$0, $$1, $$2, $$3);
        // $$0.blit(GUI_LOCATION, this.width / 2 - 134 / 2, this.height * 4 / 14 - 34 / 2, 0, 0, 134, 34, 256, 256);
        // drawNineSlicedTexture(Identifier texture,
        // int x, int y,
        // int width, int height,
        // int leftSliceWidth,
        // int topSliceHeight,
        // int rightSliceWidth,
        // int bottomSliceHeight,
        // int centerSliceWidth,
        // int centerSliceHeight,
        // int u, int v)
        Component text = Component.translatable("roundabout.king_nothing.tracking_config");
        for (SwitchIcon ico : icons) {
            ico.render($$0, $$1, $$2, $$3);
            if (ico.isHoveredOrFocused()) {
                text = ico.name;
            }
        }
        $$0.blitNineSliced(GUI_LOCATION, this.width / 2 - Math.max(134, this.minecraft.font.width(text) + 7) / 2,
            this.height * 4 / 14 - 34 / 2, 34, 34, 12, 13, 12, 12, 10, 9, 256, 256);
        $$0.drawString(this.minecraft.font, text, this.width / 2 - this.minecraft.font.width(text) / 2,
                this.height * 4 / 14 - this.minecraft.font.lineHeight / 2, 0x884488, false);
    }

    public class SwitchIcon extends AbstractWidget {
        final Component name;
        final int index;

        public SwitchIcon(int $$0, int $$1, int $$2, int $$3, int index) {
            super($$0, $$1, $$2, $$3, powers.memorizedScentSlots.get(index).getName());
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
            guiGraphics.blit(GUI_LOCATION, this.getX() - (index % 2 == 0 ? 0 : 7) - (isHoveredOrFocused() ? 1 : 0),
                    this.getY() - (index % 2 != 0 ? 0 : 7) - (isHoveredOrFocused() ? 1 : 0),
                    (index % 2 == 0 ? 8 : 47) + (isActiveSlot() ? 0 : 92) - (isHoveredOrFocused() ? 1 : 0),
                    (index % 2 == 0 ? 35 : 42) + (isHoveredOrFocused() ? 45 : 0),
                    getVisualWidth(index) + ((isHoveredOrFocused() ? 2 : 0)),
                    getVisualHeight(index) + (isHoveredOrFocused() ? 2 : 0), 256, 256);
        }

        private void drawIcon(GuiGraphics guiGraphics) {
            guiGraphics.renderItem(powers.memorizedScentSlots.get(index).getItemStack(),
                    this.getX() + 7, this.getY() + 7);
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }

        private boolean isActiveSlot() {
            return activeIndex == index;
        }
    }

    public boolean roundabout$sameKeyOne(KeyMapping key1){
        return (key1.isDown() || (key1.same(this.minecraft.options.keyLoadHotbarActivator) && this.minecraft.options.keyLoadHotbarActivator.isDown())
                || (key1.same(this.minecraft.options.keySaveHotbarActivator) && this.minecraft.options.keySaveHotbarActivator.isDown())
        );
    }

    @Override
    public boolean keyReleased(int $$0, int $$1, int $$2) {
        if (this.minecraft != null && !(roundabout$sameKeyOne(KeyInputRegistry.abilityFourKey) && roundabout$sameKeyOne(
                minecraft.options.keyShift))) {
            this.minecraft.setScreen(null);
        }
        return false;
    }

    public static int getVisualHeight(int index) {
        return index % 2 != 0 ? 30 : 44;
    }

    public static int getVisualWidth(int index) {
        return index % 2 != 0 ? 44 : 30;
    }
}
