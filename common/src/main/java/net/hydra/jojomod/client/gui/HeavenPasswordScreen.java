package net.hydra.jojomod.client.gui;

import net.hydra.jojomod.event.powers.heaven.HeavenPassword;
import net.hydra.jojomod.networking.HeavenPasswordMessages;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.UUID;

public final class HeavenPasswordScreen extends Screen {
    private final BlockPos pos;
    private final UUID id;
    private EditBox input;
    private Button confirm;
    private Component error;

    private HeavenPasswordScreen(BlockPos pos, UUID id) {
        super(Component.translatable("heaven_plan.roundabout.password_title"));
        this.pos = pos;
        this.id = id;
    }

    public static void open(BlockPos pos, UUID id) {
        Minecraft.getInstance().setScreen(new HeavenPasswordScreen(pos, id));
    }

    public static void receive(UUID id, int result) {
        if (Minecraft.getInstance().screen instanceof HeavenPasswordScreen screen && screen.id.equals(id)) {
            if (result == HeavenPasswordMessages.ACCEPTED) {
                screen.onClose();
            } else {
                screen.confirm.active = true;
                screen.error = Component.translatable(switch (result) {
                    case HeavenPasswordMessages.INVENTORY_FULL -> "heaven_plan.roundabout.inventory_full";
                    case HeavenPasswordMessages.UNAVAILABLE -> "heaven_plan.roundabout.harvest_unavailable";
                    default -> "heaven_plan.roundabout.wrong_password";
                });
            }
        }
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = height / 2 - 10;
        String draft = input == null ? "" : input.getValue();
        boolean canSubmit = confirm == null || confirm.active;
        input = addRenderableWidget(new EditBox(font, x, y, 200, 20, title));
        input.setMaxLength(HeavenPassword.MAX_LENGTH);
        input.setValue(draft);
        input.setResponder(value -> error = null);
        setInitialFocus(input);
        confirm = addRenderableWidget(Button.builder(Component.translatable("gui.ok"), button -> submit())
                .bounds(x, y + 26, 98, 20).build());
        confirm.active = canSubmit;
        addRenderableWidget(Button.builder(Component.translatable("gui.cancel"), button -> onClose())
                .bounds(x + 102, y + 26, 98, 20).build());
    }

    private void submit() {
        if (confirm.active) {
            error = null;
            confirm.active = false;
            HeavenPasswordMessages.unlock(pos, id, input.getValue());
        }
    }

    @Override
    public void tick() {
        input.tick();
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (input.isFocused() && (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER)) {
            submit();
            return true;
        }
        return super.keyPressed(key, scanCode, modifiers);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 28, 0xFFFFFF);
        if (error != null) {
            graphics.drawCenteredString(font, error, width / 2, height / 2 + 44, 0xFF5555);
        }
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
