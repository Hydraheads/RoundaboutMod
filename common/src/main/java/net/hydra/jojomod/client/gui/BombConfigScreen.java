package net.hydra.jojomod.client.gui;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersKillerQueen;
import net.hydra.jojomod.util.config.ClientConfig;
import net.hydra.jojomod.util.config.ConfigManager;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.List;

public class BombConfigScreen extends Screen implements NoCancelInputScreen {
    //Check out GamemodeSwitcherScreen
    static final ResourceLocation KILLER_QUEEN_BOMB_LOCATION = new ResourceLocation(Roundabout.MOD_ID,
            "textures/gui/killer_queen_bomb.png");
    static final int PANEL_WIDTH = 125;
    static final int SLOT_SIZE = 26;

    static void drawPanel(GuiGraphics graphics, int x, int y) {
        graphics.blit(KILLER_QUEEN_BOMB_LOCATION, x, y, 0, 88, PANEL_WIDTH, 37, 192, 192);
    }

    static void drawSlotFrame(GuiGraphics graphics, int x, int y, int status) {
        graphics.blit(KILLER_QUEEN_BOMB_LOCATION, x, y - 7, status * SLOT_SIZE, 0, SLOT_SIZE, SLOT_SIZE + 7, 192, 192);
    }
    
    private static final int
    	DISABLED=0,
    	ENABLED=1,

        BLOCK_DESTRUCTION=0,
    	ON_CONTACT=1,
    	ITEM_DESTRUCTION=2,
        AUTO_BUBBLE_PLANT=3,

        MAX_TOGGLES=4;

    public BombConfigScreen() {
        super(GameNarrator.NO_TITLE);
    }

    @Override
    public boolean isPauseScreen() { return false;}

    public byte currentlyHovered;
    public byte lastChangedConfig = -1;
    private int firstMouseX;
    private int firstMouseY;
    private boolean setFirstMousePos;
    public boolean zHeld;
    private final List<ToggableIcon> slots = Lists.newArrayList();
    private final List<SwitchSelect> sizes = Lists.newArrayList();

    @Override
    protected void init() {
        super.init();
        zHeld = true;

        currentlyHovered = (byte)-1;
        lastChangedConfig = (byte)-1;

        int offsetCenter = 32;
        int offsetY = 10;

        this.slots.add(new ToggableIcon((byte)BLOCK_DESTRUCTION, this.width / 2 - 13 - offsetCenter, this.height / 2 + 31 - 44 + offsetY,
                Component.translatable("roundabout.bomb_config.block_destruction")));
        this.slots.add(new ToggableIcon((byte)ON_CONTACT, this.width / 2 - 13 + offsetCenter, this.height / 2 + 31 - 44 + offsetY,
                Component.translatable("roundabout.bomb_config.contact_explosion")));
        this.slots.add(new ToggableIcon((byte)ITEM_DESTRUCTION, this.width / 2 - 13 - offsetCenter + 10, this.height / 2 + 31 - 80 + offsetY,
                Component.translatable("roundabout.bomb_config.item_destruction")));
        this.slots.add(new ToggableIcon((byte)AUTO_BUBBLE_PLANT, this.width / 2 - 13 + offsetCenter - 10, this.height / 2 + 31 - 80 + offsetY,
                Component.translatable("roundabout.bomb_config.auto_bubble_plant")));

        this.sizes.add(new SwitchSelect(0, this.width / 2 - 33, this.height / 2 - 32 + 48 + offsetY, Component.translatable("roundabout.bomb_config.explosion_size_0")));
        this.sizes.add(new SwitchSelect(1, this.width / 2 - 33 + 20, this.height / 2 - 32 + 48 + offsetY, Component.translatable("roundabout.bomb_config.explosion_size_1")));
        this.sizes.add(new SwitchSelect(2, this.width / 2 - 33 + 40, this.height / 2 - 32 + 48 + offsetY, Component.translatable("roundabout.bomb_config.explosion_size_2")));
    }

    public class SwitchSelect extends AbstractWidget {
        public int context;
        public int xoff;
        public int yoff;
        private boolean isSelected;
        final Component name;

        public SwitchSelect(int context, int xoff, int yoff, Component name) {
            super(xoff, yoff, SLOT_SIZE, SLOT_SIZE, name);
            this.context = context;
            this.xoff = xoff;
            this.yoff = yoff;
            this.name = name;
        }

        public Component getName() {return name; }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int i, int i1, float v) {
            if (isSelected) {
                guiGraphics.blit(KILLER_QUEEN_BOMB_LOCATION, this.getX() + 4, this.getY()+4, 54, 51, 18, 18, 192, 192);
            }

            guiGraphics.blit(KILLER_QUEEN_BOMB_LOCATION, this.getX() + 4, this.getY()+4, this.context*18, 69, 18, 18, 192, 192);
        }

        public void setSelected(boolean bl) {
            this.isSelected = bl;
        }

        public int getMode() {
            ClientConfig clientConfig = ConfigManager.getClientConfig();
            Player p = Minecraft.getInstance().player;
            if (p != null) {
                StandUser SU = (StandUser) p;
                if (SU.roundabout$getStandPowers() instanceof PowersKillerQueen) {
                    int conf = clientConfig.dynamicSettings.killerQueenCurrentBombSize;

                    return conf == context ? ENABLED : DISABLED;

                }
            }
            return DISABLED;
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            this.defaultButtonNarrationText(narrationElementOutput);
        }
    }

    public class ToggableIcon extends AbstractWidget {
    	public byte context;
        public int xoff;
        public int yoff;
        private boolean isSelected;
        final Component name;
        
        public ToggableIcon(byte context, int xoff, int yoff, Component name) {
            super(xoff, yoff, SLOT_SIZE, SLOT_SIZE, name);
            this.context = context;
            this.xoff = xoff;
            this.yoff = yoff;
            this.name = name;
        }

        public Component getName() {return name; }

        public int getMode(boolean invert) {
            return getMode(invert, false);
        }
        public int getMode(boolean invert, boolean safeToggle) {
        	ClientConfig clientConfig = ConfigManager.getClientConfig();

            int conf = clientConfig.dynamicSettings.killerQueenCurrentBombConfig;
            if (this.context == AUTO_BUBBLE_PLANT && Minecraft.getInstance().player != null) {
                if (((StandUser)Minecraft.getInstance().player).roundabout$getStandPowers() instanceof PowersKillerQueen PK && !PK.canUseStrayCat()) {
                    return ENABLED;
                }
            }

            if ((conf & (1 << this.context)) != 0) {
                return (invert && isHoveredOrFocused() && (lastChangedConfig != context || !safeToggle)) ? DISABLED : ENABLED;
            }

            return (invert && isHoveredOrFocused() && (lastChangedConfig != context || !safeToggle)) ? ENABLED : DISABLED;
        }

		@Override
		public void renderWidget(GuiGraphics guiGraphics, int i, int j, float f) {
			guiGraphics.setColor(1f, 1f, 1f, 1f);
			int status = this.getMode(false)*2;
			if (this.isSelected) {status = 1;}

            Level level = Minecraft.getInstance().player.level();

			if (this.context == 0 && (!ClientNetworking.getAppropriateConfig().killerQueenSettings.blocksDestruction
                    || !level.getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING))) {status = 3;}
            if (this.context == AUTO_BUBBLE_PLANT) {
                if (((StandUser)Minecraft.getInstance().player).roundabout$getStandPowers() instanceof PowersKillerQueen PK && !PK.canUseStrayCat()) {
                    status = 3;
                }
            }
			
	        this.drawSlot(guiGraphics, status);
	        this.drawIcon(guiGraphics);
		}
        
        @Override
		public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
		    this.defaultButtonNarrationText(narrationElementOutput);
		}
		
		@Override
		public boolean isHoveredOrFocused() {
		    return super.isHoveredOrFocused();
		}
		
		public void setSelected(boolean bl) {
		    this.isSelected = bl;
		}
		
		private void drawSlot(GuiGraphics guiGraphics, int i) {
		    drawSlotFrame(guiGraphics, this.getX(), this.getY(), i);
		}
		
		private void drawIcon(GuiGraphics guiGraphics) {
			int status = getMode(false);
            if (this.context == BLOCK_DESTRUCTION && (!ClientNetworking.getAppropriateConfig().killerQueenSettings.blocksDestruction)) {status = 2;}
            if (Minecraft.getInstance().player != null && ((StandUser)Minecraft.getInstance().player).roundabout$getStandPowers() instanceof PowersKillerQueen PK && !PK.canUseStrayCat()
            && context == AUTO_BUBBLE_PLANT) {
                status = 3;
            }

            int x = status*18;
            int y = this.context*18;
            if (context == AUTO_BUBBLE_PLANT) {
                y = 0;
                x = x + 90;
            }
            if (context == ITEM_DESTRUCTION) {
                y = 0;
                x = x + 54;
            }

			guiGraphics.blit(KILLER_QUEEN_BOMB_LOCATION, this.getX() + 4, this.getY()+4, x, 26+7 + y, 18, 18, 192, 192);

		}
    }

    @Override
    public boolean mouseReleased(double $$0, double $$1, int $$2) {
        if ($$2 == 0) {
            updateConfigs(false);
        }else {
            this.exitBombConfig();
        }

        return super.mouseReleased($$0, $$1, $$2);
    }

    public void exitBombConfig() {

        if (ConfigManager.getClientConfig().killerQueenSettings.bombConfigFastToggle) {
            updateConfigs(true);
        }

        this.minecraft.setScreen(null);

        Player pl = Minecraft.getInstance().player;
        if (pl != null) {
            StandUser SU = (StandUser) pl;

            if (SU.roundabout$getStandPowers() instanceof PowersKillerQueen PK) {
                PK.bombConfigPacket();
            }
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
       /* if (this.checkToClose()) {
            return;
        }*/

        guiGraphics.pose().pushPose();
        RenderSystem.enableBlend();
        int k = this.width / 2 - 62;
        int l = this.height / 2 - 31 - 39 - 10;
        drawPanel(guiGraphics, k, l);
        guiGraphics.pose().popPose();
        super.render(guiGraphics, i, j, f);

        Component str = Component.translatable("roundabout.killer_queen.bomb_config");

        guiGraphics.drawCenteredString(this.font, str , this.width / 2, this.height / 2 - 31 - 32+8 - 10, -1);

        if (Minecraft.getInstance().player != null) {
            ClientConfig clientConfig = ConfigManager.getClientConfig();
            int context = 1;
            if (clientConfig != null) {
                context = clientConfig.dynamicSettings.killerQueenCurrentBombSize;
            }
            guiGraphics.blit(KILLER_QUEEN_BOMB_LOCATION, this.width / 2 - 32, this.height / 2 - 31 + 48 + 10, 64f * context, 125f, 64, 24, 192, 192);
        }
        if (!this.setFirstMousePos) {
            this.firstMouseX = i;
            this.firstMouseY = j;
            this.setFirstMousePos = true;
        }
       
        //boolean bl = this.firstMouseX == i && this.firstMouseY == j;

        int lastState = currentlyHovered;


        this.currentlyHovered = -1;
        if (this.slots.get(0).isHoveredOrFocused()) {this.currentlyHovered = 0;}
        if (this.slots.get(1).isHoveredOrFocused()) {this.currentlyHovered = 1;}
        if (this.slots.get(2).isHoveredOrFocused()) {this.currentlyHovered = 2;}
        if (this.slots.get(3).isHoveredOrFocused()) {this.currentlyHovered = 3;}
        if (this.sizes.get(0).isHoveredOrFocused()) {this.currentlyHovered = MAX_TOGGLES+0;}
        if (this.sizes.get(1).isHoveredOrFocused()) {this.currentlyHovered = MAX_TOGGLES+1;}
        if (this.sizes.get(2).isHoveredOrFocused()) {this.currentlyHovered = MAX_TOGGLES+2;}


        for (ToggableIcon MobSlot : this.slots) {
            MobSlot.render(guiGraphics, i, j, f);
            MobSlot.setSelected(this.currentlyHovered == MobSlot.context);
        }
        for (SwitchSelect MobSlot : this.sizes) {
            MobSlot.render(guiGraphics, i, j, f);
            MobSlot.setSelected((this.currentlyHovered-MAX_TOGGLES) == MobSlot.context);
        }

        if (currentlyHovered != -1 && lastState != currentlyHovered) {
            SoundManager soundmanager = Minecraft.getInstance().getSoundManager();
            soundmanager.play(SimpleSoundInstance.forUI(ModSounds.KILLER_QUEEN_DETONATE_EVENT, (float) (0.95 + (Math.random() * 0.1F))));
        }

        if (this.currentlyHovered != -1) {
            Component text;
            String name;

            if (currentlyHovered < MAX_TOGGLES) {
                name = slots.get(currentlyHovered).getName().getString();
                if (slots.get(currentlyHovered).getMode(false) == ENABLED) {
                    name += Component.translatable("roundabout.bomb_config.on").getString();
                }else {
                    name += Component.translatable("roundabout.bomb_config.off").getString();
                }
                text = Component.literal(name);
            }else {
                text = sizes.get(currentlyHovered - MAX_TOGGLES).getName();
            }

            guiGraphics.drawCenteredString(this.font, text, this.width / 2, this.height / 2 - 31 + 80 + 10, -1);
        }
        
    }

    private void updateConfigs(boolean safeToggle) {
        if (currentlyHovered != -1) {
            ClientConfig clientConfig = ConfigManager.getClientConfig();
            int value = slots.get(0).getMode(true, safeToggle)
                    + (slots.get(1).getMode(true, safeToggle) * 2)
                    + (slots.get(2).getMode(true, safeToggle) * 4)
                    + (slots.get(3).getMode(true, safeToggle) * 8);

            for (ToggableIcon MobSlot : this.slots) {
                if (MobSlot.isHoveredOrFocused()) {
                    lastChangedConfig = MobSlot.context;
                }
            }
            for (SwitchSelect MobSlot : this.sizes) {
                if (MobSlot.isHoveredOrFocused()) {
                    lastChangedConfig = (byte) (MobSlot.context+MAX_TOGGLES);
                }
            }

            clientConfig.dynamicSettings.killerQueenCurrentBombConfig = value;

            if (currentlyHovered >= MAX_TOGGLES) {
                clientConfig.dynamicSettings.killerQueenCurrentBombSize = currentlyHovered - MAX_TOGGLES;
            }

            ConfigManager.saveClientConfig();
        }
    }

    
    public boolean roundabout$sameKeyOne(KeyMapping key1){
        return (key1.isDown() || (key1.same(this.minecraft.options.keyLoadHotbarActivator) && this.minecraft.options.keyLoadHotbarActivator.isDown())
                || (key1.same(this.minecraft.options.keySaveHotbarActivator) && this.minecraft.options.keySaveHotbarActivator.isDown())
        );
    }
    
    @Override
    public boolean keyReleased(int $$0, int $$1, int $$2) {
        if (this.minecraft != null && !(roundabout$sameKeyOne(KeyInputRegistry.abilityOneKey) && roundabout$sameKeyOne(
                KeyInputRegistry.guardKey))) {
            this.exitBombConfig();

            if (this.minecraft.player != null){
                StandUser SU = ((StandUser) this.minecraft.player);
                if (SU.roundabout$getStandPowers().isBarraging()){
                    //This prevents barrage canceling
                } else {
                    this.minecraft.options.keyUse.setDown(false);
                }
            }
        }
        return false;
    }
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        // Prevent the screen from handling WASD, space, shift, etc.
        if (Minecraft.getInstance().options.keyUp.matches(keyCode, scanCode) ||
                Minecraft.getInstance().options.keyDown.matches(keyCode, scanCode) ||
                Minecraft.getInstance().options.keyLeft.matches(keyCode, scanCode) ||
                Minecraft.getInstance().options.keyRight.matches(keyCode, scanCode) ||
                Minecraft.getInstance().options.keyJump.matches(keyCode, scanCode) ||
                Minecraft.getInstance().options.keyShift.matches(keyCode, scanCode)) {
            return false; // Let these go through to the player
        }

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

}
