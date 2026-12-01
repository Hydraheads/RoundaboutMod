package net.hydra.jojomod.client.gui;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersBadCompany;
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

import java.util.List;

public class BadCompanyDefenseScreen extends Screen {
    //Check out GamemodeSwitcherScreen
    static final ResourceLocation BAD_COMPANY_FORMATION_LOCATION = new ResourceLocation(Roundabout.MOD_ID,
            "textures/gui/bad_company_formation.png");


    public BadCompanyDefenseScreen() {
        super(GameNarrator.NO_TITLE);
    }

    @Override
    public boolean isPauseScreen() { return false;}

    public int currentlyHovered;
    public int currentlyActionHovered;
    public int lastChangedConfig = -1;
    private int firstMouseX;
    private int firstMouseY;
    private boolean setFirstMousePos;
    public boolean zHeld;

    private final List<TroopSelect> selectionButtons = Lists.newArrayList();
    private final List<ActionButton> actionButtons = Lists.newArrayList();
    private final int CANVAS_SIZE = 320;

    private final byte
            EMPTY = 0,
            INFANTRYMEN = 1,
            INFANTRY_BUNDLE = 2,
            TANK = 3,
            PLANE =4,

            SAVE = 0,
            LOAD = 1,
            ACTIVATE = 2,
            CLEAR = 3;

    private byte currentlySelected = EMPTY;

    @Override
    protected void init() {
        super.init();
        zHeld = true;

        currentlyHovered = -1;
        lastChangedConfig = -1;

        int offsetButton = 22;
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        //selectionButtons.add(new TroopSelect(EMPTY, centerX, centerY-85,Component.translatable("roundabout.troop_formation.remove")));
        selectionButtons.add(new TroopSelect(INFANTRYMEN, centerX+30, centerY+40,Component.translatable("roundabout.troop_formation.infantrymen")));
        selectionButtons.add(new TroopSelect(INFANTRY_BUNDLE, centerX+30+offsetButton, centerY+40,Component.translatable("roundabout.troop_formation.infantry_bundle")));
        selectionButtons.add(new TroopSelect(TANK, centerX+30, centerY+40+offsetButton,Component.translatable("roundabout.troop_formation.tank")));
        selectionButtons.add(new TroopSelect(PLANE, centerX+30+offsetButton, centerY+40+offsetButton,Component.translatable("roundabout.troop_formation.plane")));

        actionButtons.add(new ActionButton(SAVE, centerX+30+offsetButton, centerY-30,Component.translatable("roundabout.troop_formation.save")) {
            @Override
            public void onPressed() {
                // TODO: save current formation
            }
        });
        actionButtons.add(new ActionButton(LOAD, centerX+30+offsetButton, centerY-30-offsetButton,Component.translatable("roundabout.troop_formation.load")) {
            @Override
            public void onPressed() {
                // TODO: load saved formation
            }
        });
        actionButtons.add(new ActionButton(ACTIVATE, centerX+30+offsetButton, centerY+40-offsetButton-2,Component.translatable("roundabout.troop_formation.load")) {
            @Override
            public void onPressed() {
                // TODO: command troops to enter formation
            }
        });
        actionButtons.add(new ActionButton(CLEAR, centerX+30+offsetButton, centerY-30-offsetButton-22,Component.translatable("roundabout.troop_formation.load")) {
            @Override
            public void onPressed() {
                // TODO: Clear formation
            }
        });

    }

    @Override
    public boolean mouseReleased(double $$0, double $$1, int $$2) {
        if ($$2 == 0) {
            selectCurrentHoveredTroop(false);
        }else {
            //this.exitDefenseScreen();
        }

        return super.mouseReleased($$0, $$1, $$2);
    }

    public void exitDefenseScreen() {
        //selectCurrentHoveredTroop(true);
        this.minecraft.setScreen(null);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        guiGraphics.pose().pushPose();
        RenderSystem.enableBlend();
        int k = this.width / 2;
        int l = this.height / 2;
        guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, k- 52, l - 71- 40, 0.0f, 236.0f, 105, 20, CANVAS_SIZE, CANVAS_SIZE);
        guiGraphics.pose().popPose();
        super.render(guiGraphics, i, j, f);
        guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, k - 94 - 50, l-85, 0.0f, 0.0f, 187, 170, CANVAS_SIZE, CANVAS_SIZE);

        Component str = Component.translatable("roundabout.bad_company.formation_edit");

        guiGraphics.drawCenteredString(this.font, str , k, l - 104, -1);

        int lastState = currentlyHovered;
        int lastActionState = currentlyActionHovered;

        currentlyHovered = -1;
        currentlyActionHovered = -1;
        for (TroopSelect slot : selectionButtons) {
            slot.render(guiGraphics, i, j, f);
            if (slot.isHoveredOrFocused()) {
                currentlyHovered = slot.context;
            }
        }
        for (ActionButton slot : actionButtons) {
            slot.render(guiGraphics, i, j, f);
            if (slot.isHoveredOrFocused()) {
                currentlyActionHovered = slot.context;
            }
        }

        if ((currentlyHovered != -1 && lastState != currentlyHovered) || (currentlyActionHovered != -1 && lastActionState != currentlyActionHovered)) {
            SoundManager soundmanager = Minecraft.getInstance().getSoundManager();
            soundmanager.play(SimpleSoundInstance.forUI(ModSounds.BC_UI_SELECT_EVENT, (float) (0.95 + (Math.random() * 0.1F))));
        }

        if (currentlySelected != 0) {
            int iconX = i + 4;
            int iconY = j + 4;
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, iconX, iconY, 112 + currentlySelected * 16, 224, 16, 16, CANVAS_SIZE, CANVAS_SIZE);
        }

    }

    private void selectCurrentHoveredTroop(boolean safeSelect) {
        if (currentlyHovered != -1) {
            currentlySelected = (byte) currentlyHovered;
            /*if (Minecraft.getInstance().player != null && ((StandUser)Minecraft.getInstance().player).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
                //PBC.selectedTroop(currentlyHovered);
                lastChangedConfig = currentlyHovered;
            }*/
        }
    }

    public class TroopSelect extends AbstractWidget {
        public int context = EMPTY;
        public int xoff;
        public int yoff;
        private boolean isSelected;
        final Component name;

        public TroopSelect(int context, int xoff, int yoff, Component name) {
            super(xoff, yoff, 20, 20, name);
            this.context = context;
            this.xoff = xoff;
            this.yoff = yoff;
            this.name = name;
        }

        public Component getName() {return name; }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int i, int i1, float v) {
            renderSlot(guiGraphics);
            renderIcon(guiGraphics);
        }

        public void setSelected(boolean bl) {
            this.isSelected = bl;
        }


        private void renderSlot(GuiGraphics guiGraphics) {
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX(), this.getY(), isHoveredOrFocused() ? 116 : 96, 176, 20, 20, CANVAS_SIZE, CANVAS_SIZE);
        }

        private void renderIcon(GuiGraphics guiGraphics) {
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX()+2, this.getY()+2, 112 + context*16, 224, 16, 16, CANVAS_SIZE, CANVAS_SIZE);
        }


        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }
    }

    public class ActionButton extends AbstractWidget {
        public int context = EMPTY;
        public int xoff;
        public int yoff;
        private boolean isSelected;
        final Component name;

        public ActionButton(int context, int xoff, int yoff, Component name) {
            super(xoff, yoff, 20, 20, name);
            this.context = context;
            this.xoff = xoff;
            this.yoff = yoff;
            this.name = name;
        }

        public Component getName() {return name; }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int i, int i1, float v) {
            renderSlot(guiGraphics);
            renderIcon(guiGraphics);
        }

        public void setSelected(boolean bl) {
            this.isSelected = bl;
        }


        private void renderSlot(GuiGraphics guiGraphics) {
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX(), this.getY(), isHoveredOrFocused() ? 116 : 96, 176, 20, 20, CANVAS_SIZE, CANVAS_SIZE);
        }

        private void renderIcon(GuiGraphics guiGraphics) {
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX()+2, this.getY()+2, 112 + context*16, 208, 16, 16, CANVAS_SIZE, CANVAS_SIZE);
        }


        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }

        public void onPressed() {

        }
    }

    public boolean roundabout$sameKeyOne(KeyMapping key1){
        return (key1.isDown() || (key1.same(this.minecraft.options.keyLoadHotbarActivator) && this.minecraft.options.keyLoadHotbarActivator.isDown())
                || (key1.same(this.minecraft.options.keySaveHotbarActivator) && this.minecraft.options.keySaveHotbarActivator.isDown())
        );
    }

    @Override
    public boolean keyReleased(int $$0, int $$1, int $$2) {
        if (this.minecraft != null && !roundabout$sameKeyOne(KeyInputRegistry.abilityFourKey)) {
            this.exitDefenseScreen();

            this.minecraft.options.keyUse.setDown(false);
        }
        return false;
    }
}
