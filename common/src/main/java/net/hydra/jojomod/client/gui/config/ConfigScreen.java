package net.hydra.jojomod.client.gui.config;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.config.Config;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;

import java.lang.reflect.Field;

public class ConfigScreen extends Screen {
    public ConfigListWidget listWidget;
    private Button doneButton;
    private Button resetButton;
    private Button configTypeButton;
    private ConfigType selectedType;
    private final Screen lastScreen;
    private EditBox searchBox;

    public ConfigScreen(ConfigType type, Screen lastScreen) {
        super(GameNarrator.NO_TITLE);
        this.selectedType = type;
        this.lastScreen =lastScreen;
    }

    @Override
    protected void init() {
        if (selectedType == ConfigType.COMMON && isInWorld() && !ClientNetworking.canEditCommon()) {
            selectedType = ConfigType.CLIENT;
        }
        int buttonWidth = 100;
        int buttonHeight = 20;
        int padding = 10;
        int spacing = 10;
        int totalWidth = 3 * buttonWidth + 2 * spacing;
        int startX = (this.width - totalWidth) / 2;
        int y = this.height - buttonHeight - padding;

        this.searchBox = new EditBox(this.font, this.width / 2 - 170, 10, 340, 20, Component.translatable("config.roundabout.major.search"));
        this.searchBox.setMaxLength(256);
        if (lastScreen instanceof ConfigScreen CS) {
            if (CS.searchBox != null) {
                searchBox.setValue(CS.searchBox.getValue());
            }
        }
        searchBox.setResponder(s -> refresh());

        this.listWidget = new ConfigListWidget(this, this.minecraft, selectedType, searchBox == null ? "" : searchBox.getValue());
        this.addRenderableWidget(listWidget);

        this.configTypeButton = Button.builder(Component.literal("Config: " + selectedType.name()), btn -> {
                    ConfigType[] types = ConfigType.values();
                    int index = (selectedType.ordinal() + 1) % types.length;
                    if (types[index] == ConfigType.COMMON && isInWorld() && !ClientNetworking.canEditCommon()) return;
                    selectedType = types[index];

                    this.minecraft.setScreen(new ConfigScreen(selectedType,lastScreen));
                }).size(buttonWidth, buttonHeight)
                .pos(startX, y)
                .build();

        this.doneButton = Button.builder(Component.translatable("config.roundabout.major.done"), btn -> {
                    this.minecraft.setScreen(lastScreen);
                    ConfigManager.reloadAdvancedConfigCheck();
                }).size(buttonWidth, buttonHeight)
                .pos(startX + buttonWidth + spacing, y)
                .build();

        this.resetButton = Button.builder(Component.translatable("config.roundabout.major.reset"), btn -> {
                    switch (selectedType) {
                        case COMMON -> {
                            if (isInWorld()) {
                                C2SPacketUtil.resetConfigPacket();
                            } else {
                                ConfigManager.resetLocal();
                                ConfigManager.saveLocalConfig();
                            }
                        }
                        case CLIENT -> {
                            ConfigManager.resetClient();
                            ConfigManager.saveClientConfig();
                        }
                    }

                    this.minecraft.setScreen(new ConfigScreen(selectedType,lastScreen));
                }).size(buttonWidth, buttonHeight)
                .pos(startX + 2 * (buttonWidth + spacing), y)
                .build();

        this.addRenderableWidget(doneButton);
        this.addRenderableWidget(configTypeButton);
        this.addRenderableWidget(resetButton);
        this.addRenderableWidget(searchBox);
    }

    public void refresh() {
        if (listWidget != null) {
            listWidget.refresh(selectedType, searchBox == null ? "" : searchBox.getValue());
        }
    }

    @Override
    public void render(GuiGraphics drawContext, int mouseX, int mouseY, float tickDelta) {
        this.renderBackground(drawContext);
        this.listWidget.render(drawContext, mouseX, mouseY, tickDelta);
        super.render(drawContext, mouseX, mouseY, tickDelta);
    }

    public void refreshCommon() {
        if (selectedType == ConfigType.COMMON && isInWorld()) {
            if (!ClientNetworking.canEditCommon()) {
                this.minecraft.setScreen(new ConfigScreen(ConfigType.CLIENT,lastScreen));
                return;
            }
            refresh();
        }
    }

    public static boolean isInWorld() {
        return Minecraft.getInstance().player != null;
    }

    public static Config getEditableCommon() {
        if (isInWorld()) {
            // Edit a copy so world settings stay separate from local settings
            return ClientNetworking.getAppropriateConfig().clone();
        }
        return Config.getLocalInstance();
    }

    public static void saveCommon(Field field, Object instance) {
        if (!isInWorld()) {
            ConfigManager.saveLocalConfig();
            return;
        }
        String path = ConfigManager.getCommonPath(field);
        if (path == null) return;
        try {
            C2SPacketUtil.updateConfigPacket(path, ConfigManager.GSON.toJson(field.get(instance)));
        } catch (IllegalAccessException e) {
            Roundabout.LOGGER.error("Failed to send config value '{}'", path, e);
        }
    }
}
