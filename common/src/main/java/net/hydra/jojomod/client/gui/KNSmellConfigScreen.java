package net.hydra.jojomod.client.gui;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.event.index.PowerIndex;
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
    private final int ogActiveIndex;
    private int activeIndex;
    private int hoverIndex;

    public KNSmellConfigScreen(PowersKingNothing PKN) {
        super(GameNarrator.NO_TITLE);
        powers = PKN;
        activeIndex = powers.activeSlot;
        ogActiveIndex = activeIndex;
        hoverIndex = -1;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    protected void init() {
        super.init();
        for (int i = 0; i < 5; i++) {
            icons.add(new SwitchIcon(this.width * (i + 2) / 8 - getVisualWidth(i) / 2,
                    this.height * 9 / 14 - getVisualHeight(i) / 2, i));
        }
    }

    @Override
    public void render(GuiGraphics $$0, int $$1, int $$2, float $$3) {
        super.render($$0, $$1, $$2, $$3);
        $$0.blit(GUI_LOCATION, this.width / 2 - 102, this.height * 4 / 14 - 17, 0, 129, 204, 34, 256, 256);
        Component text = Component.translatable("roundabout.king_nothing.tracking_config");
        boolean noHover = true;
        for (SwitchIcon ico : icons) {
            ico.render($$0, $$1, $$2, $$3);
            if (ico.isHoveredOrFocused()) {
                text = ico.name;
                hoverIndex = ico.index;
                noHover = false;
            }
        }
        if (noHover) {
            hoverIndex = -1;
        }
        $$0.drawString(this.minecraft.font, text, this.width / 2 - this.minecraft.font.width(text) / 2,
                this.height * 4 / 14 - this.minecraft.font.lineHeight / 2, 0x884488, false);
    }

    public class SwitchIcon extends AbstractWidget {
        final Component name;
        final int index;

        public SwitchIcon(int $$0, int $$1, int index) {
            super($$0, $$1, getVisualWidth(index), getVisualHeight(index), powers.memorizedScentSlots.get(index).getName());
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
                    this.getX() + (int) (getVisualWidth(index) / 4.0), this.getY() + (int) (getVisualHeight(index) / 4.0));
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
            if (ogActiveIndex != activeIndex) {
                powers.tryIntPowerPacket(PowerIndex.FALL_BRACE_FINISH, activeIndex);
                powers.tryIntPower(PowerIndex.FALL_BRACE_FINISH, true, activeIndex);
            }
        }
        return false;
    }

    @Override
    public boolean mouseClicked(double $$0, double $$1, int $$2) {
        if ($$2 == 0 && hoverIndex != -1) {
            activeIndex = hoverIndex;
        }
        return super.mouseClicked($$0, $$1, $$2);
    }

    public static int getVisualHeight(int index) {
        return index % 2 != 0 ? 30 : 44;
    }

    public static int getVisualWidth(int index) {
        return index % 2 != 0 ? 44 : 30;
    }
}
