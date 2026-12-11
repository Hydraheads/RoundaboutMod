package net.hydra.jojomod.client.gui;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.event.index.AnubisMemory;
import net.hydra.jojomod.event.index.AnubisMoment;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersBadCompany;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.ChatFormatting;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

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
    private final List<ActionButton> saveButtons = Lists.newArrayList();
    private final List<ActionButton> loadButtons = Lists.newArrayList();
    private final List<PositionLocation> positions = Lists.newArrayList();
    private CloseActions closeOptions;
    private PositionLocation selectedPosition = null;
    private final int CANVAS_SIZE = 320;

    private String formation1 = "";
    private String formation2 = "";
    private String formation3 = "";
    private String formation4 = "";

    private final byte
            EMPTY = 0,
            INFANTRYMEN = 1,
            INFANTRY_BUNDLE = 2,
            TANK = 3,
            PLANE =4,

            SAVE = 0,
            LOAD = 1,
            ACTIVATE = 2,
            CLEAR = 3,
            CLOSE = 4,

            FORMATION_SCREEN = 0,
            SAVE_SCREEN = 1,
            LOAD_SCREEN =2;

    private byte currentlySelected = EMPTY;

    private byte currentScreen = FORMATION_SCREEN;

    private boolean initiated = false;

    private int infantryMenAmount = 0;
    private int planeAmount = 0;
    private int tankAmount = 0;
    private int totalTroops = 0;

    @Override
    protected void init() {
        super.init();
        zHeld = true;

        currentlyHovered = -1;
        lastChangedConfig = -1;

        infantryMenAmount = 0;
        planeAmount = 0;
        tankAmount = 0;
        totalTroops = 0;

        initiated = false;

        int offsetButton = 22;
        int centerX = this.width / 2 + 30;
        int centerY = this.height / 2;

        int XBase = 40;

        //selectionButtons.add(new TroopSelect(EMPTY, centerX, centerY-85,Component.translatable("roundabout.troop_formation.remove")));
        selectionButtons.add(new TroopSelect(INFANTRYMEN, centerX+XBase, centerY+40,Component.translatable("roundabout.troop_formation.infantrymen").withStyle(ChatFormatting.GREEN)));
        selectionButtons.add(new TroopSelect(INFANTRY_BUNDLE, centerX+XBase+offsetButton, centerY+40,Component.translatable("roundabout.troop_formation.infantry_bundle").withStyle(ChatFormatting.GREEN)));
        selectionButtons.add(new TroopSelect(TANK, centerX+XBase, centerY+40+offsetButton,Component.translatable("roundabout.troop_formation.tank").withStyle(ChatFormatting.GREEN)));
        selectionButtons.add(new TroopSelect(PLANE, centerX+XBase+offsetButton, centerY+40+offsetButton,Component.translatable("roundabout.troop_formation.plane").withStyle(ChatFormatting.GREEN)));

        actionButtons.add(new ActionButton(SAVE, centerX+XBase+offsetButton, centerY-18,Component.translatable("roundabout.troop_formation.save").withStyle(ChatFormatting.GOLD), FORMATION_SCREEN) {
            @Override public void onPressed() { currentScreen = SAVE_SCREEN; }
        });
        actionButtons.add(new ActionButton(LOAD, centerX+XBase+offsetButton, centerY-18-offsetButton,Component.translatable("roundabout.troop_formation.load").withStyle(ChatFormatting.GOLD), FORMATION_SCREEN) {
            @Override public void onPressed() { currentScreen = LOAD_SCREEN; }
        });
        actionButtons.add(new ActionButton(ACTIVATE, centerX+XBase+offsetButton, centerY+40-offsetButton-4,Component.translatable("roundabout.troop_formation.activate").withStyle(ChatFormatting.GOLD), FORMATION_SCREEN) {
            @Override
            public void onPressed() {
                Player pl = Minecraft.getInstance().player;
                if (pl != null && ((StandUser)pl).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
                    PBC.formationActivate(convertToConfig());
                    exitDefenseScreen();
                }
            }
        });
        actionButtons.add(new ActionButton(CLEAR, centerX+XBase+offsetButton, centerY-30-offsetButton-24,Component.translatable("roundabout.troop_formation.clear").withStyle(ChatFormatting.RED), FORMATION_SCREEN) {
            @Override
            public void onPressed() {
                for (PositionLocation pos : positions) { pos.setValue(EMPTY); }
                infantryMenAmount = 0;
                planeAmount = 0;
                tankAmount = 0;
                totalTroops = 0;
            }
        });
        actionButtons.add(new ActionButton(CLOSE, centerX+XBase+offsetButton, centerY-30-offsetButton-26-21,Component.translatable("roundabout.troop_formation.close").withStyle(ChatFormatting.RED), FORMATION_SCREEN) {
            @Override
            public void onPressed() { exitDefenseScreen(); }
        });

        int pos1 = (this.width / 2)-31-11;
        int pos2 = (this.width / 2)-10-11;
        int pos3 = (this.width / 2)+10-10;
        int pos4 = (this.width / 2)+31-10;

        saveButtons.add(new ActionButton(SAVE, pos1, centerY-14,Component.translatable("roundabout.troop_formation.save_1").withStyle(ChatFormatting.GOLD), 1, SAVE_SCREEN));
        saveButtons.add(new ActionButton(SAVE, pos2, centerY-14,Component.translatable("roundabout.troop_formation.save_2").withStyle(ChatFormatting.GOLD), 2, SAVE_SCREEN));
        saveButtons.add(new ActionButton(SAVE, pos3, centerY-14,Component.translatable("roundabout.troop_formation.save_3").withStyle(ChatFormatting.GOLD), 3, SAVE_SCREEN));
        saveButtons.add(new ActionButton(SAVE, pos4, centerY-14,Component.translatable("roundabout.troop_formation.save_4").withStyle(ChatFormatting.GOLD), 4, SAVE_SCREEN));

        loadButtons.add(new ActionButton(LOAD, pos1, centerY-14,Component.translatable("roundabout.troop_formation.load_1").withStyle(ChatFormatting.GOLD), 1, LOAD_SCREEN));
        loadButtons.add(new ActionButton(LOAD, pos2, centerY-14,Component.translatable("roundabout.troop_formation.load_2").withStyle(ChatFormatting.GOLD), 2, LOAD_SCREEN));
        loadButtons.add(new ActionButton(LOAD, pos3, centerY-14,Component.translatable("roundabout.troop_formation.load_3").withStyle(ChatFormatting.GOLD), 3, LOAD_SCREEN));
        loadButtons.add(new ActionButton(LOAD, pos4, centerY-14,Component.translatable("roundabout.troop_formation.load_4").withStyle(ChatFormatting.GOLD), 4, LOAD_SCREEN));

        closeOptions = new CloseActions((this.width / 2)+45, (this.height / 2) - 22);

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

        formation1 = ConfigManager.getClientConfig().badCompanyFormations.getFromMemory(1);
        formation2 = ConfigManager.getClientConfig().badCompanyFormations.getFromMemory(2);
        formation3 = ConfigManager.getClientConfig().badCompanyFormations.getFromMemory(3);
        formation4 = ConfigManager.getClientConfig().badCompanyFormations.getFromMemory(4);

        Player pl = Minecraft.getInstance().player;
        if (pl != null && ((StandUser)pl).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
            loadPositionFromString(PBC.getLastUsedFormation());
        }

    }

    @Override
    public boolean mouseReleased(double $$0, double $$1, int $$2) {
        if ($$2 == 0) {
            if (currentScreen == FORMATION_SCREEN) {
                selectCurrentHoveredTroop(false);
                for (ActionButton button : actionButtons) {
                    if (button.isHoveredOrFocused()) {
                        button.onPressed();
                    }
                }
            }else {
                if (closeOptions.isHoveredOrFocused()) {
                    currentScreen = FORMATION_SCREEN;
                }else if (currentScreen == SAVE_SCREEN) {
                    for (ActionButton button : saveButtons) {
                        if (button.isHoveredOrFocused()) { button.onPressed(); }
                    }
                }else if (currentScreen == LOAD_SCREEN) {
                    for (ActionButton button : loadButtons) {
                        if (button.isHoveredOrFocused()) { button.onPressed(); }
                    }
                }
            }
        }else {
            if (currentScreen == FORMATION_SCREEN) {
                if (selectedPosition != null) {
                    selectedPosition.setValue(EMPTY);
                }
            }
            //this.exitDefenseScreen();
        }

        return super.mouseReleased($$0, $$1, $$2);
    }

    public void exitDefenseScreen() {
        Player pl = Minecraft.getInstance().player;
        if (pl != null && ((StandUser)pl).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
            PBC.setLastAccessedFormation(convertToConfig());
        }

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

        Component limit = Component.literal(totalTroops + "/" + getTroopLimit());
        guiGraphics.setColor(0.75f, 1, 0.85f, 1);
        guiGraphics.drawString(this.font, limit, k - 114 + 160, l-75, -1);
        guiGraphics.setColor(1, 1, 1, 1);

        int lastState = currentlyHovered;
        int lastActionState = currentlyActionHovered;

        currentlyHovered = -1;
        for (TroopSelect slot : selectionButtons) {
            slot.render(guiGraphics, i, j, f);
            if (slot.isHoveredOrFocused() && currentScreen == FORMATION_SCREEN) {
                currentlyHovered = slot.context;
            }
        }
        selectedPosition = null;
        for (PositionLocation slot : positions) {
            slot.render(guiGraphics, i, j, f);
            if (slot.isHoveredOrFocused() && currentScreen == FORMATION_SCREEN) {
                selectedPosition = slot;
            }
        }

        currentlyActionHovered = -1;


        for (ActionButton slot : actionButtons) {
            slot.render(guiGraphics, i, j, f);
            if (slot.isHoveredOrFocused() && currentScreen == FORMATION_SCREEN) {
                currentlyActionHovered = slot.context;
            }
        }

        if (currentScreen != FORMATION_SCREEN) {
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, k- 52, l -22, 0.0f, 257.0f, 105, 38, CANVAS_SIZE, CANVAS_SIZE);
            if (currentScreen == SAVE_SCREEN) {
                for (ActionButton slot : saveButtons) {
                    slot.render(guiGraphics, i, j, f);
                    if (slot.isHoveredOrFocused()) {
                        currentlyActionHovered = slot.context;
                    }
                }
            }else {
                for (ActionButton slot : loadButtons) {
                    slot.render(guiGraphics, i, j, f);
                    if (slot.isHoveredOrFocused()) {
                        currentlyActionHovered = slot.context;
                    }
                }
            }

            closeOptions.render(guiGraphics, i, j, f);
        }


        if ((currentlyHovered != -1 && lastState != currentlyHovered) || (currentlyActionHovered != -1 && lastActionState != currentlyActionHovered)) {
            SoundManager soundmanager = Minecraft.getInstance().getSoundManager();
            soundmanager.play(SimpleSoundInstance.forUI(ModSounds.BC_UI_SELECT_EVENT, (float) (0.95 + (Math.random() * 0.1F))));
        }

        if (currentlySelected != 0 && currentScreen == FORMATION_SCREEN) {
            int iconX = i + 4;
            int iconY = j + 4;
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, iconX, iconY, 112 + currentlySelected * 16, 224, 16, 16, CANVAS_SIZE, CANVAS_SIZE);
            String value = "";
            if (currentlySelected == INFANTRYMEN || currentlySelected == INFANTRY_BUNDLE) {
                value = infantryMenAmount + "/" + PowersBadCompany.getMaxSoldier();
            }else if (currentlySelected == PLANE) {
                value = planeAmount + "/" + PowersBadCompany.getMaxHelicopter();
            }else if (currentlySelected == TANK) {
                value = tankAmount + "/" + PowersBadCompany.getMaxTanks();
            }

            Component comp = Component.literal(value);
            guiGraphics.setColor(0.75f, 1, 0.85f, 1);
            guiGraphics.drawString(this.font, comp, iconX + 18, iconY+8, -1);
            guiGraphics.setColor(1, 1, 1, 1);
        }

        Component toolTip = null;
        if (currentlyHovered != -1) {
             for (TroopSelect slot : selectionButtons) {
                 if (currentlyHovered == slot.context) {
                     toolTip = slot.name;
                     break;
                 }
             }
        }
        if (currentlyActionHovered != -1) {
            for (ActionButton slot : actionButtons) {
                if (currentlyActionHovered == slot.context) {
                    toolTip = slot.name;
                    break;
                }
            }
        }

        if (toolTip != null) {
            List<Component> compList = Lists.newArrayList();
            compList.add(toolTip.copy());
            guiGraphics.renderTooltip(font, compList, Optional.empty(), i, j);
        }

    }

    private int getTroopLimit() {
        if (((StandUser)Minecraft.getInstance().player).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
            return PBC.getTroopLimit();
        }
        return 20;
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
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX(), this.getY(), isHoveredOrFocused() && currentScreen == FORMATION_SCREEN ? 116 : 96, 176, 20, 20, CANVAS_SIZE, CANVAS_SIZE);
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

            if (isHoveredOrFocused() && currentScreen == FORMATION_SCREEN) {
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

        public boolean limitCheck(int value) {

            if (context != EMPTY) {
                if (context == INFANTRYMEN) {
                    infantryMenAmount--;
                }else if (context == INFANTRY_BUNDLE) {
                    infantryMenAmount -= 6;
                }else if (context == PLANE) {
                    planeAmount--;
                }else if (context == TANK) {
                    tankAmount--;
                }
                totalTroops--;
            }

            if (value == EMPTY) { return true;}

            if (totalTroops + 1 > getTroopLimit()) { return false; }

            if (value == INFANTRYMEN || value == INFANTRY_BUNDLE) {

                if (infantryMenAmount + (value == INFANTRY_BUNDLE ? 6 : 1) > PowersBadCompany.getMaxSoldier()) {
                    return false;
                }

                infantryMenAmount += (value == INFANTRY_BUNDLE ? 6 : 1);
            } else if (value == PLANE) {
                if (planeAmount + 1 > PowersBadCompany.getMaxHelicopter()) {
                    return false;
                }
                planeAmount++;
            }
            else if (value == TANK) {
                if (tankAmount + 1 > PowersBadCompany.getMaxTanks()) {
                    return false;
                }
                tankAmount++;
            }

            totalTroops++;

            return true;
        }

        private int getValueConsideringSelf(int value) {
            if (context == INFANTRY_BUNDLE) {
                return value - 6;
            }else if (context == INFANTRYMEN) {
                return value - 1;
            }else if (context == PLANE) {
                return value - 1;
            }else if (context == TANK) {
                return value - 1;
            }
            return value;
        }

        public void setValue(int value) {
            if (limitCheck(value)) {
                context = value;
            }
        }
    }



    public class ActionButton extends AbstractWidget {
        public int context = EMPTY;
        public int xoff;
        public int yoff;
        public int id;
        private boolean isSelected;
        final Component name;
        final byte screen;

        public ActionButton(int context, int xoff, int yoff, Component name, byte screen) {
            this(context, xoff, yoff, name, 0, screen);
        }

        public ActionButton(int context, int xoff, int yoff, Component name, int id, byte screen) {
            super(xoff, yoff, 20, 20, name);
            this.context = context;
            this.xoff = xoff;
            this.yoff = yoff;
            this.screen = screen;
            this.name = name;
            this.id = id;
        }

        public Component getName() {
            return name;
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
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX(), this.getY(), isHoveredOrFocused() && currentScreen == screen ? 116 : 96, 176, 20, 20, CANVAS_SIZE, CANVAS_SIZE);
        }

        private void renderIcon(GuiGraphics guiGraphics) {
            if ((id == 1 && formation1.isEmpty()) || (id == 2 && formation2.isEmpty()) || (id == 3 && formation3.isEmpty()) || (id == 4 && formation4.isEmpty())) {
                guiGraphics.setColor(0.6f, 0.55f, 0.6f, 1f);
            }
            guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX()+2, this.getY()+2, 112 + context*16, 208, 16, 16, CANVAS_SIZE, CANVAS_SIZE);
            guiGraphics.setColor(1f, 1f, 1f, 1f);
            if (id != 0) {
                guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX(), this.getY(), 110 + ((id-1)*20), 241, 16, 16, CANVAS_SIZE, CANVAS_SIZE);
            }

        }


        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }

        public void onPressed() {
            if (id != 0) {
                if (context == SAVE) {
                    String formation = convertToConfig();
                    ConfigManager.getClientConfig().badCompanyFormations.saveToMemory(id, formation);

                    if (id == 1) { formation1 = formation; }
                    else if (id == 2) { formation2 = formation; }
                    else if (id == 3) { formation3 = formation; }
                    else if (id == 4) { formation4 = formation; }
                }else if (context == LOAD) {
                    String formation = ConfigManager.getClientConfig().badCompanyFormations.getFromMemory(id);
                    loadPositionFromString(formation);
                }

                currentScreen = FORMATION_SCREEN;
            }
        }
    }


    public class CloseActions extends AbstractWidget {
        public int xoff;
        public int yoff;

        public CloseActions(int xoff, int yoff) {
            super(xoff, yoff, 8, 8, Component.empty());
            this.xoff = xoff;
            this.yoff = yoff;

        }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int i, int i1, float v) {
            if (isHoveredOrFocused() && currentScreen != FORMATION_SCREEN) {
                guiGraphics.blit(BAD_COMPANY_FORMATION_LOCATION, this.getX(), this.getY(), 106, 257, 8, 8, CANVAS_SIZE, CANVAS_SIZE);
            }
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
        if (this.minecraft != null && !roundabout$sameKeyOne(KeyInputRegistry.abilityFourKey)) {
            if (initiated) {
                this.exitDefenseScreen();
                this.minecraft.options.keyUse.setDown(false);
            }else {
                initiated = true;
            }
        }
        return false;
    }

    public String convertToConfig() {

        String ret = "";
        boolean started = false;

        for (PositionLocation pos : positions) {
            if (pos.context != EMPTY) {
                if (started) {
                    ret = ret + "/";
                }else {
                    started = true;
                }
                ret = ret + pos.tag + ":" + pos.context;
            }
        }

        return ret;
    }

    public void loadPositionFromString(String formation) {

        infantryMenAmount = 0;
        planeAmount = 0;
        tankAmount = 0;

        HashMap<String, Integer> loadedPos = new HashMap<>();

        for (String list : formation.split("/")) {
            String[] values = list.split(":");
            if (values.length < 2 ) {
                if (!list.isEmpty()) {
                    Roundabout.LOGGER.warn("Incorrect Bad Company entry: '" + list + "', expected a 'tag:integer_value'");
                }
                continue;
            }

            int value = Integer.parseInt(values[1]);

            loadedPos.put(values[0], value);
        }

        for (PositionLocation pos : positions) {
            if (loadedPos.containsKey(pos.tag)) {
                pos.setValue(loadedPos.get(pos.tag));
            }else {
                pos.setValue(EMPTY);
            }
        }
    }
}
