package net.hydra.jojomod.client.hud;

import net.hydra.jojomod.block.CursedSaplingBlockEntity;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;

public class HeavenPlanHud {
    private static final int DURATION = 200;
    private static final int SOUL_HINT_DELAY = 55;
    private static final int TEXT_COLOR = 0x57879D;
    private static final int HEAVEN_BLUE = 0x85DFFF;
    private static final int HEAVEN_VIOLET = 0xC596FF;

    private LocalPlayer player;
    private String message;
    private int startedAt;
    private int soulHintAt = -1;

    public boolean receive(Component component, int tick) {
        if (!(component.getContents() instanceof TranslatableContents text)) {
            return false;
        }
        String key = text.getKey();
        if (CursedSaplingBlockEntity.FIRST_INSPECTION.equals(key)) {
            player = Minecraft.getInstance().player;
            soulHintAt = tick + SOUL_HINT_DELAY;
            return false;
        }
        if (!HeavenPlan.BONE_HINT.equals(key) && !HeavenPlan.COMPASS_HINT.equals(key)
                && !HeavenPlan.FUSION_HINT.equals(key) && !HeavenPlan.MOON_HINT.equals(key)) {
            return false;
        }
        player = Minecraft.getInstance().player;
        message = key;
        startedAt = tick;
        return true;
    }

    public Component tick(LocalPlayer current, int tick) {
        if (current != player) {
            message = null;
            soulHintAt = -1;
        } else if (current != null && soulHintAt >= 0 && tick >= soulHintAt) {
            soulHintAt = -1;
            return Component.translatable("heaven_plan.roundabout.kill_illagers");
        }
        return null;
    }

    public void render(GuiGraphics graphics, Minecraft minecraft, int tick, float partialTick) {
        if (message == null || minecraft.player != player || minecraft.options.hideGui) {
            return;
        }
        float age = tick - startedAt + partialTick;
        if (age >= DURATION) {
            message = null;
            return;
        }
        boolean boneHint = HeavenPlan.BONE_HINT.equals(message);
        boolean fusionHint = HeavenPlan.FUSION_HINT.equals(message);
        boolean moonHint = HeavenPlan.MOON_HINT.equals(message);
        String lead = Component.translatable(message).getString();
        String firstLine = boneHint
                ? lead + " " + Component.translatable("heaven_plan.roundabout.bone_hint_first_end").getString() : lead;
        boolean twoLines = boneHint || fusionHint || moonHint;
        String secondLine = twoLines ? Component.translatable(message + "_second").getString() : "";
        Font font = minecraft.font;
        float width = Math.max(font.getSplitter().stringWidth(firstLine), font.getSplitter().stringWidth(secondLine));
        if (width == 0) {
            return;
        }
        float scale = Math.min(1, (graphics.guiWidth() - 16) / width);
        float alpha = Math.min(1, (DURATION - age) / 20);
        float visible = age * 1.4F;
        graphics.pose().pushPose();
        graphics.pose().translate(graphics.guiWidth() / 2.0F, graphics.guiHeight() - (twoLines ? 82 : 72), 0);
        graphics.pose().scale(scale, scale, 1);
        String firstHighlight = boneHint ? lead
                : moonHint ? Component.translatable(message + "_highlight").getString() : "";
        int firstStart = firstLine.indexOf(firstHighlight);
        drawLine(graphics, font, firstLine, firstStart, firstStart + firstHighlight.length(), 0, 0, age, alpha, visible);
        if (twoLines) {
            String highlight = fusionHint ? Component.translatable(message + "_highlight").getString()
                    : moonHint ? Component.translatable(message + "_second_highlight").getString() : "";
            int start = secondLine.indexOf(highlight);
            int end = start >= 0 ? start + highlight.length() : start;
            drawLine(graphics, font, secondLine, start, end, font.lineHeight + 2,
                    firstLine.codePointCount(0, firstLine.length()), age, alpha, visible);
        }
        graphics.pose().popPose();
    }

    static void drawLine(GuiGraphics graphics, Font font, String line, int highlightStart, int highlightEnd,
            int y, int index, float age, float alpha, float visible) {
        float x = -font.getSplitter().stringWidth(line) / 2.0F;
        for (int offset = 0; offset < line.length() && index <= visible; index++) {
            int point = line.codePointAt(offset);
            String glyph = new String(Character.toChars(point));
            boolean highlighted = offset >= highlightStart && offset < highlightEnd;
            int color = highlighted ? gradientColor(age, index) : TEXT_COLOR;
            float reveal = visible - index;
            int opacity = (int) (255 * alpha * Mth.clamp(reveal / 3, 0, 1));
            if (opacity > 4) {
                float settling = 1 - Mth.clamp(reveal / 12, 0, 1);
                float shake = highlighted ? settling * settling : 0;
                if (shake > 0) {
                    graphics.pose().pushPose();
                    graphics.pose().translate(Mth.sin(age * 1.7F + index * 2.1F) * shake * 1.2F,
                            Mth.cos(age * 1.3F + index * 2.7F) * shake * 1.6F, 0);
                }
                graphics.drawString(font, glyph, Math.round(x), y, color | (opacity << 24), true);
                if (shake > 0) {
                    graphics.pose().popPose();
                }
            }
            x += font.getSplitter().stringWidth(glyph);
            offset += Character.charCount(point);
        }
    }

    public static Component gradientText(String line, String highlight, float age) {
        int highlightStart = line.indexOf(highlight);
        int highlightEnd = highlightStart + highlight.length();
        var result = Component.empty();
        for (int offset = 0, index = 0; offset < line.length(); index++) {
            int point = line.codePointAt(offset);
            int color = gradientColor(age, index);
            boolean highlighted = highlightStart >= 0 && offset >= highlightStart && offset < highlightEnd;
            int glyphColor = highlighted ? FastColor.ARGB32.lerp(0.48F, color, 0xFFFFFF)
                    : FastColor.ARGB32.lerp(0.35F, color, 0x000000);
            result.append(Component.literal(new String(Character.toChars(point)))
                    .withStyle(style -> style.withColor(glyphColor)));
            offset += Character.charCount(point);
        }
        return result;
    }

    private static int gradientColor(float age, int index) {
        float gradient = (1 + Mth.sin(age * 0.11F - index * 0.38F)) * 0.5F;
        return Mth.color(
                Mth.lerp(gradient, (HEAVEN_BLUE >> 16) & 255, (HEAVEN_VIOLET >> 16) & 255) / 255.0F,
                Mth.lerp(gradient, (HEAVEN_BLUE >> 8) & 255, (HEAVEN_VIOLET >> 8) & 255) / 255.0F, 1);
    }
}
