package net.hydra.jojomod.client.hud;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.event.powers.heaven.HeavenCutsceneState;
import net.hydra.jojomod.event.powers.heaven.HeavenFusionTiming;
import net.minecraft.Util;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public final class HeavenFusionLyrics {
    private static final String KEY = "heaven_plan.roundabout.fusion.";
    private static final Cue[] CUES = {
            new Cue(0, 1010, "spiral_staircase"),
            new Cue(1015, 2017, "rhinoceros_beetle"),
            new Cue(2023, 4006, "desolation_row"),
            new Cue(4010, 5019, "fig_tart"),
            new Cue(6000, 7000, "rhinoceros_beetle"),
            new Cue(7009, 9003, "via_dolorosa"),
            new Cue(9013, 10012, "rhinoceros_beetle"),
            new Cue(10019, 11013, "singularity_point"),
            new Cue(11023, 12019, "giotto"),
            new Cue(13009, 14005, "angel"),
            new Cue(14012, 15008, "hydrangea"),
            new Cue(15013, 16013, "rhinoceros_beetle"),
            new Cue(16018, 17016, "singularity_point"),
            new Cue(18001, 19022, "secret_emperor"),
    };

    private final HeavenFusionParticles particles = new HeavenFusionParticles();
    private Cue[] shortCues;
    private Cue[] measuredCues;
    private Font measuredFont;
    private Language measuredLanguage;
    private float widestLine;

    private static Cue cueAt(Cue[] cues, float time) {
        for (Cue cue : cues) {
            if (time >= cue.start && time < cue.end) {
                return cue;
            }
        }
        return null;
    }

    static int phraseCount(boolean password) {
        return password ? 1 : CUES.length;
    }

    static int completedPhrases(boolean password, float time) {
        if (password) return time >= HeavenFusionTiming.PASSWORD_LYRIC_END ? 1 : 0;
        int completed = 0;
        for (Cue cue : CUES) {
            if (time < cue.end) break;
            completed++;
        }
        return completed;
    }

    public void clearParticles() {
        particles.clear();
    }

    public void render(GuiGraphics graphics, Font font, Player player, float time, boolean paused) {
        HeavenCutsceneState fusion = (HeavenCutsceneState) player;
        Cue[] cues = fusion.roundabout$isShortFusion() ? passwordCues(fusion.roundabout$getFusionLyric()) : CUES;
        float x = graphics.guiWidth() / 2.0F;
        float y = graphics.guiHeight() * 0.68F;
        float scale = lineScale(cues, graphics.guiWidth(), font);
        if (time < HeavenFusionTiming.blackoutTick(player)) {
            renderParticles(cues, graphics, font, time, paused, x, y, scale);
        } else {
            clearParticles();
        }

        Cue cue = cueAt(cues, time);
        if (cue == null) {
            return;
        }
        String line = cue.text();
        float age = time - cue.start;
        float alpha = Mth.clamp((cue.end - time) / 4, 0, 1);
        graphics.pose().pushPose();
        graphics.pose().translate(x, y, 10);
        graphics.pose().scale(scale, scale, 1);
        HeavenPlanHud.drawLine(graphics, font, line, 0, line.length(), 0, 0, age, alpha, revealAt(line, age));
        graphics.pose().popPose();
    }

    private void renderParticles(Cue[] cues, GuiGraphics graphics, Font font, float time, boolean paused, float x, float y,
            float scale) {
        long now = Util.getMillis();
        if (!paused) {
            for (Cue cue : cues) {
                if (time >= cue.start && time < cue.end + HeavenFusionParticles.MAX_DURATION) {
                    String line = cue.text();
                    if (!line.isEmpty()) particles.addWaves(line, cue.start, cue.end, time, now);
                }
            }
        }
        particles.advance(time, now);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        try {
            particles.render(graphics, font, x, y, scale, now);
            graphics.flush();
        } finally {
            graphics.setColor(1, 1, 1, 1);
            RenderSystem.disableBlend();
        }
    }

    private Cue[] passwordCues(String lyric) {
        if (shortCues == null || !shortCues[0].text().equals(lyric)) {
            shortCues = new Cue[]{new Cue(HeavenFusionTiming.PASSWORD_LYRIC_START, HeavenFusionTiming.PASSWORD_LYRIC_END,
                    Component.literal(lyric))};
        }
        return shortCues;
    }

    private float lineScale(Cue[] cues, int width, Font font) {
        Language language = Language.getInstance();
        if (measuredCues != cues || measuredFont != font || measuredLanguage != language) {
            widestLine = 1;
            for (Cue cue : cues) {
                widestLine = Math.max(widestLine, font.getSplitter().stringWidth(cue.text()));
            }
            measuredCues = cues;
            measuredFont = font;
            measuredLanguage = language;
        }
        return Math.min(1.25F, (width - 16) / widestLine);
    }

    static float revealAt(String line, float age) {
        return 1 + age * Math.max(4, line.length() / 4.0F);
    }

    private record Cue(float start, float end, Component line) {
        Cue(int startMillis, int endMillis, String key) {
            this(startMillis / 50.0F, endMillis / 50.0F, Component.translatable(KEY + key));
        }

        String text() {
            return line.getString();
        }
    }
}
