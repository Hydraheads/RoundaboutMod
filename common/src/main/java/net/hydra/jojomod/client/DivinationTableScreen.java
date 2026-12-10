package net.hydra.jojomod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.menu.DivinationTableMenu;

import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

public class DivinationTableScreen extends AbstractContainerScreen<DivinationTableMenu> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation("roundabout", "textures/gui/divination_table.png");

    private static final int TEX_W = 286, TEX_H = 285;

    private static final int PANEL_U = 55, PANEL_V = 0, PANEL_W = 231, PANEL_H = 229;

    private static final int SEARCH_X = 25, SEARCH_Y = 11, SEARCH_W = 62;
    private static final int GRID_X = 11, GRID_Y = 47, CELL_W = 69, CELL_H = 18, GAP_X = 1, GAP_Y = 1;

    private static final int AWAKEN_X = 72, AWAKEN_Y = 109, AWAKEN_W = 88, AWAKEN_H = 22;
    private static final int ARROW_W = 16, ARROW_H = 16, LEFT_X = 14, RIGHT_X = 200, ARROW_Y = 115;

    private static final int AWAKEN_U = 0, AWAKEN_V = 239, AWAKEN_HOVER_V = 263;
    private static final int LEFT_U = 4, RIGHT_U = 23, ARROW_V = 202, ARROW_HOVER_V = 218;

    private static final int COST_X = 164, COST_Y = 112;
    private static final int STANDS_PER_PAGE = 9;

    private EditBox search;
    private final List<Integer> shown = new ArrayList<>();
    private int page = 0;
    private int selected = -1;
    private int hoveredId = -1;
    private long hoverStart = 0;

    public DivinationTableScreen(DivinationTableMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = PANEL_W;
        this.imageHeight = PANEL_H;
    }

    @Override
    protected void init() {
        super.init();
        search = new EditBox(this.font, leftPos + SEARCH_X, topPos + SEARCH_Y,
                SEARCH_W, 10, Component.empty());
        search.setBordered(false);
        search.setMaxLength(32);
        search.setResponder(s -> refresh());
        addRenderableWidget(search);
        refresh();
    }

    private void refresh() {
        shown.clear();
        List<StandDiscItem> all = DivinationTableMenu.getAvailableStands();
        String q = search == null ? "" : search.getValue().toLowerCase().trim();
        for (int i = 0; i < all.size(); i++) {
            String name = all.get(i).getDisplayName2().getString().toLowerCase();
            if (q.isEmpty() || name.contains(q)) shown.add(i);
        }
        page = Math.min(page, maxPage());
    }
    private int pageCount() {
        return maxPage() + 1;
    }

    private void changePage(int delta) {
        page = Math.floorMod(page + delta, pageCount());
    }
    private int maxPage() {
        return Math.max(0, (shown.size() - 1) / STANDS_PER_PAGE);
    }

    private boolean in(double mx, double my, int x, int y, int w, int h) {
        return mx >= leftPos + x && mx < leftPos + x + w
                && my >= topPos + y && my < topPos + y + h;
    }

    private boolean canAwaken() {
        if (selected < 0 || minecraft == null || minecraft.player == null) return false;
        if (!hasArrow()) return false;
        return minecraft.player.isCreative()
                || minecraft.player.experienceLevel >= DivinationTableMenu.getAwakenCost();
    }
    private boolean hasArrow() {
        return menu.getSlot(0).hasItem();
    }
    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        g.blit(TEXTURE, leftPos, topPos, PANEL_U, PANEL_V, PANEL_W, PANEL_H, TEX_W, TEX_H);

        // Flechas de página
        boolean hl = in(mouseX, mouseY, LEFT_X, ARROW_Y, ARROW_W, ARROW_H);
        boolean hr = in(mouseX, mouseY, RIGHT_X, ARROW_Y, ARROW_W, ARROW_H);
        g.blit(TEXTURE, leftPos + LEFT_X, topPos + ARROW_Y, LEFT_U, hl ? ARROW_HOVER_V : ARROW_V,
                ARROW_W, ARROW_H, TEX_W, TEX_H);
        g.blit(TEXTURE, leftPos + RIGHT_X, topPos + ARROW_Y, RIGHT_U, hr ? ARROW_HOVER_V : ARROW_V,
                ARROW_W, ARROW_H, TEX_W, TEX_H);

        // Botón AWAKEN
        boolean can = canAwaken();
        boolean hover = can && in(mouseX, mouseY, AWAKEN_X, AWAKEN_Y, AWAKEN_W, AWAKEN_H);
        if (!can) RenderSystem.setShaderColor(0.5F, 0.5F, 0.5F, 1.0F);
        g.blit(TEXTURE, leftPos + AWAKEN_X, topPos + AWAKEN_Y, AWAKEN_U, hover ? AWAKEN_HOVER_V : AWAKEN_V,
                AWAKEN_W, AWAKEN_H, TEX_W, TEX_H);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        int cost = DivinationTableMenu.getAwakenCost();
        boolean affordable = minecraft != null && minecraft.player != null
                && (minecraft.player.isCreative() || minecraft.player.experienceLevel >= cost);

        g.renderItem(new ItemStack(Items.EXPERIENCE_BOTTLE), leftPos + COST_X, topPos + COST_Y);

        g.drawString(this.font, String.valueOf(cost),
                leftPos + COST_X + 18, topPos + COST_Y + 4,
                affordable ? 0x80FF20 : 0xFF5555, true);
        if (!hasArrow()) {
            selected = -1;
            hoveredId = -1;
            return;
        }

        List<StandDiscItem> all = DivinationTableMenu.getAvailableStands();

        if (selected >= 0 && isDisabled(all.get(selected))) {
            selected = -1;
        }
        for (int i = 0; i < STANDS_PER_PAGE; i++) {
            int idx = page * STANDS_PER_PAGE + i;
            if (idx >= shown.size()) break;

            int id = shown.get(idx);
            StandDiscItem stand = all.get(id);

            int x = leftPos + GRID_X + (i % 3) * (CELL_W + GAP_X);
            int y = topPos + GRID_Y + (i / 3) * (CELL_H + GAP_Y);

            boolean cellHover = mouseX >= x && mouseX < x + CELL_W && mouseY >= y && mouseY < y + CELL_H;
            if (!cellHover && hoveredId == id) {
                hoveredId = -1;
            }
            boolean disabled = isDisabled(stand);

            if (disabled) {
                g.fill(x, y, x + CELL_W, y + CELL_H, 0x88000000);
            } else if (id == selected) {
                g.fill(x, y, x + CELL_W, y + CELL_H, 0x66FFFFFF);
            } else if (cellHover) {
                g.fill(x, y, x + CELL_W, y + CELL_H, 0x33FFFFFF);
            }

            ItemStack icon = stand.getDefaultInstance();
            if (disabled) {
                RenderSystem.setShaderColor(0.35F, 0.35F, 0.35F, 0.8F);
            }
            g.renderItem(icon, x + 1, y + 1);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

            int textColor = disabled ? 0x777777 : 0xFFFFFF;
            String name = stand.getDisplayName2().getString();
            int textX = x + 19;
            int textY = y + (CELL_H - this.font.lineHeight) / 2 + 1;
            int availW = CELL_W - 21;
            int textW = this.font.width(name);

            if (textW <= availW) {
                g.drawString(this.font, name, textX, textY, textColor, true);
            } else {
                int offset = 0;
                if (cellHover) {
                    if (hoveredId != id) {
                        hoveredId = id;
                        hoverStart = Util.getMillis();
                    }
                    int overflow = textW - availW;
                    double seconds = (Util.getMillis() - hoverStart) / 1000.0;
                    double period = Math.max(overflow * 0.5, 3.0);
                    double phase = Math.sin((Math.PI / 2) * Math.sin((Math.PI * 2) * seconds / period - Math.PI / 2)) / 2.0 + 0.5;
                    offset = (int) Mth.lerp(phase, 0.0, (double) overflow);
                }
                g.enableScissor(textX, y, textX + availW, y + CELL_H);
                g.drawString(this.font, name, textX - offset, textY, textColor, true);
                g.disableScissor();
            }
        }
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            if (hasArrow()) {
                for (int i = 0; i < STANDS_PER_PAGE; i++) {
                    int idx = page * STANDS_PER_PAGE + i;
                    if (idx >= shown.size()) break;
                    int x = GRID_X + (i % 3) * (CELL_W + GAP_X);
                    int y = GRID_Y + (i / 3) * (CELL_H + GAP_Y);
                    if (in(mouseX, mouseY, x, y, CELL_W, CELL_H)) {
                        if (isDisabled(DivinationTableMenu.getAvailableStands().get(shown.get(idx)))) {
                            return true;
                        }
                        selected = shown.get(idx);
                        click();
                        return true;
                    }
                }
                // Página anterior o siguiente
                if (in(mouseX, mouseY, LEFT_X, ARROW_Y, ARROW_W, ARROW_H)) {
                    changePage(-1);
                    click();
                    return true;
                }
                if (in(mouseX, mouseY, RIGHT_X, ARROW_Y, ARROW_W, ARROW_H)) {
                    changePage(1);
                    click();
                    return true;
                }
            }
            // AWAKEN
            if (canAwaken() && in(mouseX, mouseY, AWAKEN_X, AWAKEN_Y, AWAKEN_W, AWAKEN_H)) {
                if (minecraft != null && minecraft.gameMode != null) {
                    minecraft.gameMode.handleInventoryButtonClick(menu.containerId, selected);
                }
                click();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
    private boolean isDisabled(StandDiscItem stand) {
        return hasArrow() && DivinationTableMenu.isStandOnArrow(menu.getSlot(0).getItem(), stand);
    }
    private void click() {
        if (minecraft != null) {
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
        }
    }

    @Override
    public boolean keyPressed(int key, int scan, int mods) {
        if (search.isFocused() && key != 256) {
            search.keyPressed(key, scan, mods);
            return true;
        }
        return super.keyPressed(key, scan, mods);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        if (hasArrow()) {
            for (int i = 0; i < STANDS_PER_PAGE; i++) {
                int idx = page * STANDS_PER_PAGE + i;
                if (idx >= shown.size()) break;
                int cx = GRID_X + (i % 3) * (CELL_W + GAP_X);
                int cy = GRID_Y + (i / 3) * (CELL_H + GAP_Y);
                if (in(mouseX, mouseY, cx, cy, CELL_W, CELL_H)) {
                    g.renderTooltip(this.font,
                            DivinationTableMenu.getAvailableStands().get(shown.get(idx)).getDisplayName2(),
                            mouseX, mouseY);
                }
            }
        }
    }
}