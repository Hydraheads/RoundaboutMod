package net.hydra.jojomod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.hud.HeavenPlanHud;
import net.hydra.jojomod.event.powers.heaven.HeavenAscent.Choice;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.networking.HeavenAscentMessages;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;

public final class HeavenAscentScreen extends Screen {
    private static final ResourceLocation PANEL = Roundabout.location("textures/gui/heaven/ascent_panel.png");
    private static final ResourceLocation CHOICE_FRAME = Roundabout.location("textures/gui/heaven/ascent_choice.png");
    private static final ResourceLocation DECLINE_ICON = Roundabout.location("textures/gui/heaven/ascent_decline.png");
    private static final int PANEL_WIDTH = 119;
    private static final int PANEL_HEIGHT = 20;
    private static final int SLOT_SIZE = 24;
    private static final String TRANSLATION = "heaven_plan.roundabout.ascent.";
    private static final Component TITLE_LEAD = Component.translatable(TRANSLATION + "title_lead");
    private static final Component TITLE_END = Component.translatable(TRANSLATION + "title_end");
    private final UUID choiceId;
    private boolean submitted;
    private int ticks;
    private ChoiceButton evolve;
    private ChoiceButton remain;

    private HeavenAscentScreen(UUID choiceId) {
        super(TITLE_LEAD.copy().append(" ").append(TITLE_END));
        this.choiceId = choiceId;
    }

    public static void open(Minecraft minecraft, UUID choiceId) {
        if (minecraft.player == null || !HeavenPlan.isAscending(minecraft.player)) {
            return;
        }
        if (minecraft.screen instanceof HeavenAscentScreen current && current.choiceId.equals(choiceId)) {
            // A repeated prompt means the server is still waiting for a choice
            current.setSubmitted(false);
        } else {
            minecraft.setScreen(new HeavenAscentScreen(choiceId));
        }
    }

    @Override
    protected void init() {
        evolve = addRenderableWidget(new ChoiceButton(width / 2 - 44, height / 2 - 3,
                "evolve", "Made in Heaven", Choice.ASCEND, StandIcons.C_MOON_HEAVEN_TIME));
        remain = addRenderableWidget(new ChoiceButton(width / 2 + 20, height / 2 - 3,
                 "remain", "", Choice.DECLINE, DECLINE_ICON));
        setSubmitted(submitted);
    }

    private void setSubmitted(boolean submitted) {
        this.submitted = submitted;
        evolve.active = !submitted;
        remain.active = !submitted;
    }

    private void choose(Choice choice) {
        if (!submitted) {
            setSubmitted(true);
            HeavenAscentMessages.choose(choiceId, choice);
        }
    }

    @Override
    public void tick() {
        ticks++;
        if (minecraft.player == null || !HeavenPlan.isAscending(minecraft.player)) {
            onClose();
        }
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int x = width / 2;
        int y = height / 2;
        float age = ticks + partialTick;
        RenderSystem.enableBlend();
        graphics.blit(PANEL, x - PANEL_WIDTH / 2, y - 47, 0, 0,
                PANEL_WIDTH, PANEL_HEIGHT, PANEL_WIDTH, PANEL_HEIGHT);
        String lead = TITLE_LEAD.getString();
        String end = TITLE_END.getString();
        int titleWidth = Math.max(font.width(lead), font.width(end));
        float scale = Math.min(1, 109.0F / Math.max(1, titleWidth));
        graphics.pose().pushPose();
        graphics.pose().translate(x, y - 45, 0);
        graphics.pose().scale(scale, scale, 1);
        graphics.drawCenteredString(font, HeavenPlanHud.gradientText(lead, lead, age), 0, 0, 0xFFFFFF);
        graphics.drawCenteredString(font, HeavenPlanHud.gradientText(end, "", age), 0, font.lineHeight, 0xFFFFFF);
        graphics.pose().popPose();
        super.render(graphics, mouseX, mouseY, partialTick);

        if (evolve.isMouseOver(mouseX, mouseY)) {
            evolve.renderDescription(graphics, mouseX, mouseY, age);
        } else if (remain.isMouseOver(mouseX, mouseY)) {
            remain.renderDescription(graphics, mouseX, mouseY, age);
        } else if (getFocused() instanceof ChoiceButton focused && minecraft.getLastInputType().isKeyboard()) {
            focused.renderDescription(graphics, focused.getX() + focused.getWidth(), focused.getY(), age);
        }
    }

    private final class ChoiceButton extends Button {
        private final String highlight;
        private final ResourceLocation icon;

        private ChoiceButton(int x, int y, String key, String highlight, Choice choice, ResourceLocation icon) {
            super(x, y, SLOT_SIZE, SLOT_SIZE, Component.translatable(TRANSLATION + key),
                    button -> choose(choice), DEFAULT_NARRATION);
            this.highlight = highlight;
            this.icon = icon;
        }

        private void renderDescription(GuiGraphics graphics, int x, int y, float age) {
            var text = HeavenPlanHud.gradientText(getMessage().getString(), highlight, age);
            int tooltipWidth = Math.max(1, Math.min(170, graphics.guiWidth() - 12));
            graphics.renderTooltip(font, font.split(text, tooltipWidth), x, y);
        }

        @Override
        public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
            float brightness = isHoveredOrFocused() ? 1 : .8F;
            graphics.setColor(brightness, brightness, brightness, 1);
            graphics.blit(CHOICE_FRAME, getX(), getY(), 0, 0, SLOT_SIZE, SLOT_SIZE, SLOT_SIZE, SLOT_SIZE);
            graphics.setColor(1, 1, 1, 1);
            graphics.blit(icon, getX() + 3, getY() + 3, 0, 0, 18, 18, 18, 18);
        }
    }
}
