package net.hydra.jojomod.client.cmoon;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class GravityHud {
    private GravityHud() {}

    public static String percentage(int energy) {
        return Math.max(0, Math.min(600, energy)) * 100 / 600 + "%";
    }

    public static int levelY(int screenHeight) {
        return screenHeight - 35;
    }

    public static void drawPercentage(GuiGraphics graphics, int energy, int width, int height) {
        var font = Minecraft.getInstance().font;
        String text = percentage(energy);
        int x = (width - font.width(text)) / 2, y = levelY(height);
        graphics.drawString(font, text, x + 1, y, 0, false);
        graphics.drawString(font, text, x - 1, y, 0, false);
        graphics.drawString(font, text, x, y + 1, 0, false);
        graphics.drawString(font, text, x, y - 1, 0, false);
        graphics.drawString(font, text, x, y, 0x9CB6C7, false);
    }
}
