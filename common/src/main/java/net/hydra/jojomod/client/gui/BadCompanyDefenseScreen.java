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
    private final List<PositionLocation> positions = Lists.newArrayList();
    private PositionLocation selectedPosition = null;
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
        int centerX = this.width / 2 + 30;
        int centerY = this.height / 2;

        int XBase = 40;

        //selectionButtons.add(new TroopSelect(EMPTY, centerX, centerY-85,Component.translatable("roundabout.troop_formation.remove")));
        selectionButtons.add(new TroopSelect(INFANTRYMEN, centerX+XBase, centerY+40,Component.translatable("roundabout.troop_formation.infantrymen")));
        selectionButtons.add(new TroopSelect(INFANTRY_BUNDLE, centerX+XBase+offsetButton, centerY+40,Component.translatable("roundabout.troop_formation.infantry_bundle")));
        selectionButtons.add(new TroopSelect(TANK, centerX+XBase, centerY+40+offsetButton,Component.translatable("roundabout.troop_formation.tank")));
        selectionButtons.add(new TroopSelect(PLANE, centerX+XBase+offsetButton, centerY+40+offsetButton,Component.translatable("roundabout.troop_formation.plane")));

        actionButtons.add(new ActionButton(SAVE, centerX+XBase+offsetButton, centerY-18,Component.translatable("roundabout.troop_formation.save")) {
            @Override
            public void onPressed() {
                // TODO: save current formation
            }
        });
        actionButtons.add(new ActionButton(LOAD, centerX+XBase+offsetButton, centerY-18-offsetButton,Component.translatable("roundabout.troop_formation.save")) {
            @Override
            public void onPressed() {
                // TODO: load saved formation
            }
        });
        actionButtons.add(new ActionButton(ACTIVATE, centerX+XBase+offsetButton, centerY+40-offsetButton-4,Component.translatable("roundabout.troop_formation.activate")) {
            @Override
            public void onPressed() {
                // TODO: command troops to enter formation
            }
        });
        actionButtons.add(new ActionButton(CLEAR, centerX+XBase+offsetButton, centerY-30-offsetButton-26,Component.translatable("roundabout.troop_formation.clear")) {
            @Override
            public void onPressed() {
                // TODO: Clear formation
            }
        });

        int MapCenterX = centerX - 50-10;
        int MapCenterY = centerY-9;
        // Center position
        positions.add(new PositionLocation(PositionLocation.RED, MapCenterX, MapCenterY, "center-A"));
        positions.add(new PositionLocation(PositionLocation.BLUE, MapCenterX - 22, MapCenterY, "center-B"));
        positions.add(new PositionLocation(PositionLocation.BLUE, MapCenterX + 22, MapCenterY, "center-C"));
        positions.add(new PositionLocation(PositionLocation.BLUE, MapCenterX - 11, MapCenterY - 19, "center-D"));
        positions.add(new PositionLocation(PositionLocation.BLUE, MapCenterX + 11, MapCenterY - 19, "center-E"));
        positions.add(new PositionLocation(PositionLocation.BLUE, MapCenterX - 11, MapCenterY + 19, "center-F"));
        positions.add(new PositionLocation(PositionLocation.BLUE, MapCenterX + 11, MapCenterY + 19, "center-G"));

        // the green seperated ones
        positions.add(new PositionLocation(PositionLocation.GREEN, MapCenterX-41, MapCenterY-24, "green-A"));
        positions.add(new PositionLocation(PositionLocation.GREEN, MapCenterX+41, MapCenterY-24, "green-B"));
        positions.add(new PositionLocation(PositionLocation.GREEN, MapCenterX-41, MapCenterY+24, "green-C"));
        positions.add(new PositionLocation(PositionLocation.GREEN, MapCenterX+41, MapCenterY+24, "green-D"));
        positions.add(new PositionLocation(PositionLocation.GREEN, MapCenterX, MapCenterY-48, "green-E"));
        positions.add(new PositionLocation(PositionLocation.GREEN, MapCenterX, MapCenterY+48, "green-F"));

        // the left attacks!
        positions.add(new PositionLocation(PositionLocation.PINK, MapCenterX-82, MapCenterY, "left-A"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-60, MapCenterY, "left-B"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-71, MapCenterY - 19, "left-C"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-71, MapCenterY + 19, "left-D"));

        // the right attacks!
        positions.add(new PositionLocation(PositionLocation.PINK, MapCenterX+82, MapCenterY, "right-A"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+60, MapCenterY, "right-B"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+71, MapCenterY - 19, "right-C"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+71, MapCenterY + 19, "right-D"));

        // the up attacks!
        positions.add(new PositionLocation(PositionLocation.PINK, MapCenterX-41, MapCenterY-72, "up_left-A"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-41+22, MapCenterY-72, "up_left-B"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-41-11, MapCenterY-72+19, "up_left-C"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-41+11, MapCenterY-72+19, "up_left-D"));

        positions.add(new PositionLocation(PositionLocation.PINK, MapCenterX+41, MapCenterY-72, "up_right-A"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+41-22, MapCenterY-72, "up_right-B"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+41+11, MapCenterY-72+19, "up_right-C"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+41-11, MapCenterY-72+19, "up_right-D"));

        // the down attacks!
        positions.add(new PositionLocation(PositionLocation.PINK, MapCenterX-41, MapCenterY+72, "down_left-A"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-41+22, MapCenterY+72, "down_left-B"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-41-11, MapCenterY+72-19, "down_left-C"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX-41+11, MapCenterY+72-19, "down_left-D"));

        positions.add(new PositionLocation(PositionLocation.PINK, MapCenterX+41, MapCenterY+72, "down_right-A"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+41-22, MapCenterY+72, "down_right-B"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+41+11, MapCenterY+72-19, "down_right-C"));
        positions.add(new PositionLocation(PositionLocation.YELLOW, MapCenterX+41-11, MapCenterY+72-19, "down_right-D"));

    }

    @Override
    public boolean mouseReleased(double $$0, double $$1, int $$2) {
        if ($$2 == 0) {
            selectCurrentHoveredTroop(false);
        }else {
            if (selectedPosition != null ){
                selectedPosition.setValue(EMPTY);
            }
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
        guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, k - 94 - 50 + 30, l-85, 0.0f, 0.0f, 187, 170, CANVAS_SIZE, CANVAS_SIZE);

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
        selectedPosition = null;
        for (PositionLocation slot : positions) {
            slot.render(guiGraphics, i, j, f);
            if (slot.isHoveredOrFocused()) {
                selectedPosition = slot;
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
        }else if (currentlyActionHovered != -1) {

        }else if (selectedPosition != null && currentlySelected != -1){
            selectedPosition.setValue(currentlySelected);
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
    public class PositionLocation extends AbstractWidget {
        public int context = EMPTY;
        public static final int
                PINK = 0,
                YELLOW = 1,
                BLUE = 2,
                GREEN = 3,
                RED = 4;

        private int color = 0;
        public int xoff;
        public int yoff;
        public final String tag;
        private boolean isSelected;

        public PositionLocation(int color, int xoff, int yoff, String tag) {
            super(xoff, yoff, 19, 18, Component.empty());
            this.color = color;
            this.xoff = xoff;
            this.yoff = yoff;
            this.tag = tag;
        }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int i, int i1, float v) {
            renderSlot(guiGraphics);
            renderIcon(guiGraphics);
        }

        public void setSelected(boolean bl) {
            this.isSelected = bl;
        }

        private void renderSlot(GuiGraphics guiGraphics) {
            //guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX(), this.getY(), isHoveredOrFocused() ? 116 : 96, 176, 20, 20, CANVAS_SIZE, CANVAS_SIZE);

            if (isHoveredOrFocused()) {
                int x = 0;
                int y = 0;
                if (color == RED) {
                    x = 160;
                    y = 174;
                }else if (color == BLUE) {
                    x = 3;
                    y = 208;
                }else if (color == PINK) {
                    x = 3;
                    y = 182;
                }else if (color == GREEN) {
                    x = 49;
                    y = 208;
                }else if (color == YELLOW) {
                    x = 49;
                    y = 182;
                }

                guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX()-1, this.getY()-3, x, y, 21, 24, CANVAS_SIZE, CANVAS_SIZE);
            }

        }

        private void renderIcon(GuiGraphics guiGraphics) {
            if (context == EMPTY) {return;}

            int iconX = 0;

            if (context == INFANTRYMEN) { iconX = 200; }
            else if (context == INFANTRY_BUNDLE) { iconX = 223; }
            else if (context == TANK) { iconX = 246; }
            else if (context == PLANE) { iconX = 269; }

            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX()-1, this.getY(), iconX, 145, 21, 18, CANVAS_SIZE, CANVAS_SIZE);
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }

        public void setValue(int value) { context = value; }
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
