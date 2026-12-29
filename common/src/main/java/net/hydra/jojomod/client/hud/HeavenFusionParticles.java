package net.hydra.jojomod.client.hud;

import net.hydra.jojomod.Roundabout;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.locale.Language;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

import java.util.ArrayList;
import java.util.List;

public final class HeavenFusionParticles {
    static final int MAX_DURATION = 34;
    private static final int SPAWN_INTERVAL = 6;
    private static final int EMITTERS_PER_WAVE = 3;
    private static final int FRAME_COUNT = 11;
    private static final int FRAME_SIZE = 16;
    private static final ResourceLocation[] FRAMES = new ResourceLocation[FRAME_COUNT];
    private final List<Wave> waves = new ArrayList<>();
    private float lastTime = -1;

    static {
        for (int frame = 0; frame < FRAME_COUNT; frame++) {
            FRAMES[frame] = Roundabout.location("textures/particle/menacing_" + frame + ".png");
        }
    }

    void clear() {
        waves.clear();
        lastTime = -1;
    }

    void addWaves(String line, float cueStart, float cueEnd, float time, long now) {
        for (int birth = 2; cueStart + birth < cueEnd - 4 && cueStart + birth <= time; birth += SPAWN_INTERVAL) {
            float birthTime = cueStart + birth;
            float age = time - birthTime;
            if (birthTime > lastTime && age < MAX_DURATION) {
                waves.add(new Wave(line, cueStart, birth, now - Math.round(age * 50)));
            }
        }
    }

    void advance(float time, long now) {
        lastTime = Math.max(lastTime, time);
        // Existing waves finish in real time while the cutscene is paused
        waves.removeIf(wave -> wave.age(now) >= MAX_DURATION);
    }

    void render(GuiGraphics graphics, Font font, float centerX, float top, float scale, long now) {
        float distance = graphics.guiHeight() / 6.0F;
        float originY = top + font.lineHeight * scale;
        Language language = Language.getInstance();
        for (Wave wave : waves) {
            float age = wave.age(now);
            for (Particle particle : wave.particles(font, language)) {
                drawParticle(graphics, centerX + particle.origin * scale, originY, age, distance, particle);
            }
        }
    }

    private static void drawParticle(GuiGraphics graphics, float originX, float originY, float age,
            float distance, Particle particle) {
        int duration = particle.duration;
        float angle = particle.angle;
        int size = particle.size;
        if (age >= duration) {
            return;
        }
        float progress = age / duration;
        float travel = progress * (0.5F + 0.5F * progress) * distance;
        float drift = 1.5F * progress * Mth.sin(age * 0.4F + angle);
        int x = Math.round(originX + Mth.sin(angle) * travel + drift - size / 2.0F);
        int y = Math.round(originY - Mth.cos(angle) * travel - size / 2.0F);
        float alpha = Mth.clamp(age / 5, 0, 1) * (1 - progress) * 0.8F;
        int frame = (int) (age * 0.8F) % FRAME_COUNT;
        graphics.setColor(1, 1, 1, alpha);
        graphics.blit(FRAMES[frame], x, y, size, size, 0, 0, FRAME_SIZE, FRAME_SIZE, FRAME_SIZE, FRAME_SIZE);
    }

    private static int visibleLetterCenters(Font font, String line, float visible, float[] centers) {
        float x = -font.getSplitter().stringWidth(line) / 2;
        int letters = 0;
        for (int offset = 0, index = 0; offset < line.length() && index + 1 < visible; index++) {
            int codePoint = line.codePointAt(offset);
            String glyph = new String(Character.toChars(codePoint));
            float width = font.getSplitter().stringWidth(glyph);
            if (Character.isLetter(codePoint)) {
                centers[letters++] = x + width / 2;
            }
            x += width;
            offset += Character.charCount(codePoint);
        }
        return letters;
    }

    private record Particle(float origin, int duration, float angle, int size) {}

    private static final class Wave {
        private final String line;
        private final float cueStart;
        private final int birth;
        private final long bornAt;
        private Font measuredFont;
        private Language measuredLanguage;
        private Particle[] emitters;

        Wave(String line, float cueStart, int birth, long bornAt) {
            this.line = line;
            this.cueStart = cueStart;
            this.birth = birth;
            this.bornAt = bornAt;
        }

        Particle[] particles(Font font, Language language) {
            if (measuredFont == font && measuredLanguage == language) {
                return emitters;
            }
            float[] centers = new float[line.length()];
            int letters = visibleLetterCenters(font, line, HeavenFusionLyrics.revealAt(line, birth), centers);
            int count = Math.min(letters, EMITTERS_PER_WAVE);
            emitters = new Particle[count];
            RandomSource random = RandomSource.create(((long) Float.floatToIntBits(cueStart) << 32) | birth);
            for (int i = 0; i < count; i++) {
                int first = i * letters / count;
                int end = (i + 1) * letters / count;
                float origin = centers[first + random.nextInt(end - first)];
                int duration = 24 + random.nextInt(MAX_DURATION - 23);
                float angle = (random.nextFloat() - 0.5F) * 1.9F;
                int size = 10 + random.nextInt(5);
                emitters[i] = new Particle(origin, duration, angle, size);
            }
            measuredFont = font;
            measuredLanguage = language;
            return emitters;
        }

        float age(long now) {
            return (now - bornAt) / 50.0F;
        }
    }
}
