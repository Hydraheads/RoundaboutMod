package net.hydra.jojomod.client.gui;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IKeyMapping;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.event.index.PacketDataIndex;
import net.hydra.jojomod.event.index.PlayerPosIndex;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.VisageStoreEntry;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.StandDiscItem;
import net.hydra.jojomod.networking.ClientToServerPackets;
import net.hydra.jojomod.stand.powers.PowersMandom;
import net.hydra.jojomod.stand.powers.PowersTusk;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.zetalasis.networking.message.api.ModMessageEvents;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static net.minecraft.client.gui.screens.inventory.InventoryScreen.renderEntityInInventoryFollowsMouse;

public class MandomClockChangeScreen extends Screen {

    //Check out GamemodeSwitcherScreen
    static final ResourceLocation CORPSE_CHOOSER_LOCATION = new ResourceLocation(Roundabout.MOD_ID,
            "textures/gui/mandom_watch_gui.png");
    private CorpseBagScreen.corpseIcon currentlyHovered;
    private int firstMouseX;
    private int firstMouseY;
    private boolean setFirstMousePos;
    public boolean zHeld;


    public static final byte
            WATCHLESS = 1,
            MAIN = 2,
            ROLEX = 3,
            GIORNO = 4,
            BRUNO = 5,
            ABBACCHIO = 6,
            MISTA = 7,
            NARANCIA = 8,
            FUGO = 9,
            TRISH = 10,
            CRIMSON = 11,
            DARK_RUBY = 12;


    public List<Byte> getSkinList() {
        return Arrays.asList(
                WATCHLESS,
                MAIN,
                ROLEX,
                GIORNO,
                BRUNO,
                ABBACCHIO,
                MISTA,
                NARANCIA,
                FUGO,
                TRISH,
                CRIMSON,
                DARK_RUBY
        );
    }

    public Component getSkinName(byte skinId) {
        return switch (skinId)
        {
            case MAIN -> Component.translatable("skins.roundabout.watch.main");
            case ROLEX -> Component.translatable("skins.roundabout.watch.rolex");
            case CRIMSON -> Component.translatable("skins.roundabout.watch.crimson");
            case TRISH -> Component.translatable("skins.roundabout.watch.trish");
            case ABBACCHIO -> Component.translatable("skins.roundabout.watch.abbacchio");
            case MISTA -> Component.translatable("skins.roundabout.watch.mista");
            case DARK_RUBY -> Component.translatable("skins.roundabout.watch.ruby");
            case GIORNO -> Component.translatable("skins.roundabout.watch.giorno");
            case BRUNO -> Component.translatable("skins.roundabout.watch.bucciarati");
            case FUGO -> Component.translatable("skins.roundabout.watch.fugo");
            case NARANCIA -> Component.translatable("skins.roundabout.watch.narancia");
            default -> Component.translatable("text.roundabout.mandom.watch_off");
        };
    }

    public Component skinName(byte skinId){
        return getSkinName(skinId).copy().withStyle(ChatFormatting.GOLD);
    }


    public MandomClockChangeScreen() {
        super(GameNarrator.NO_TITLE);
        this.currentlyHovered = null;
    }

    public int page = 0;
    private int selectedSlot = 0;
    private int trueSelectedSlot = 0;

    Player pl;
    private final int SKIN_COUNT = getSkinList().size();
    private final int MAX_PAGES = (int) Math.ceil((double) SKIN_COUNT / 6) - 1;

    @Override
    protected void init() {
        super.init();
        zHeld = true;
        pl = Minecraft.getInstance().player;
        this.page = 0;
        if (((StandUser) pl).roundabout$getStandPowers() instanceof PowersMandom PM) {
            IPlayerEntity ipe = (IPlayerEntity)pl;
            trueSelectedSlot = ipe.roundabout$getWatchStyle();
            selectedSlot = ipe.roundabout$getWatchStyle();
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {

        int k = this.width / 2 - 10;
        int l = this.height / 2 + 24;
        if(page != 0) {
            if (isSurelyHovering(k, l, 17, 17, mouseX, mouseY)) {
                page--;
                click();
            }
        }
        k = this.width / 2 +  84;
        l = this.height / 2 + 24;
        if(page < MAX_PAGES) {
            if (isSurelyHovering(k, l, 17, 17, mouseX, mouseY)) {
                page++;
                click();
            }
        }

        k = this.width / 2 -  95;
        l = this.height / 2 + 16;
        if (isSurelyHovering(k, l, 34, 12, mouseX, mouseY)) {
            if (((StandUser) pl).roundabout$getStandPowers() instanceof PowersMandom PM) {
                PM.setWatchStyle((byte) selectedSlot, true);
            }
            this.minecraft.setScreen(null);
            click();
        }
        k = this.width / 2 -  95;
        l = this.height / 2 + 29;
        if (isSurelyHovering(k, l, 34, 12, mouseX, mouseY)) {
            this.minecraft.setScreen(null);
            click();
        }
        k = this.width / 2 -  95;
        l = this.height / 2 + 42;
        if (isSurelyHovering(k, l, 34, 12, mouseX, mouseY)) {
            selectedSlot = trueSelectedSlot;

            click();
        }
        k = this.width / 2  - 120;
        l = this.height / 2 - 75;
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 2; j++) {
                int h = 19;
                if (isSurelyHovering(k + 102 + (i * 66), l + h + (25 * j), 62, 23, mouseX, mouseY)) {
                    int slot = (6 * page) + (i + j * 2);
                    if(slot <= (SKIN_COUNT - 1) && slot != selectedSlot) {
                        selectedSlot = slot;
                        click();
                    }
                }
            }
        }

        return true;
    }

    private void click() {
        if (minecraft != null) {
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
        }
    }

    protected int imageWidth = 176;
    private static final int TEX_W = 251, TEX_H = 201;
    private static final int PANEL_U = 5, PANEL_V = 6, PANEL_W = 249, PANEL_H = 147;
    private static final int LEFT_U = 8, RIGHT_U = 26, ARROW_V = 158, ARROW_HOVER_V = 176, ARROW_HOVER_T_U = 48, ARROW_HOVER_T_V = 66;


    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
        renderBackground(guiGraphics);

        guiGraphics.pose().pushPose();
        RenderSystem.enableBlend();
        int k = this.width / 2  - 120;
        int l = this.height / 2 - 75;
        guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, PANEL_U, PANEL_V, PANEL_W, PANEL_H, TEX_W, TEX_H);
        renderEntityInInventoryFollowsMouse(
                guiGraphics, k + 57, l + 82, 28, (float)(k + 51) - mouseX, (float)(l + 75 - 50) - mouseY, pl, selectedSlot
        );
        guiGraphics.drawCenteredString(this.font, Component.translatable("roundabout.mandom.gui.title").
                        withStyle(ChatFormatting.GOLD),
                k + 154, l + 4, -1);

        guiGraphics.drawCenteredString(this.font, Component.translatable("roundabout.cinderella.gui.save").
                        withStyle(ChatFormatting.GOLD),
                k + 42, l + 94, -1);

        guiGraphics.drawCenteredString(this.font, Component.translatable("roundabout.cinderella.gui.exit").
                        withStyle(ChatFormatting.GOLD),
                k + 42, l + 107, -1);

        guiGraphics.drawCenteredString(this.font, Component.translatable("roundabout.cinderella.gui.reset").
                        withStyle(ChatFormatting.GOLD),
                k + 42, l + 120, -1);

        Component component = Component.literal( (page+1)+ " / " + (MAX_PAGES+1)).withStyle(ChatFormatting.GOLD);

        guiGraphics.drawCenteredString(this.font, component, k + 166, l + 104, -1);

        for (int i = 0; i <= 1; i++) {
            for(int j = 0; j <= 2; j++) {
                int h = 19;
                int slot = (6 * page) + (i + j * 2);
                if(slot <= SKIN_COUNT - 1) {
                    Component componentWatch = (skinName((byte) (slot + 1)));
                    guiGraphics.drawCenteredString(this.font, componentWatch, k + 132 + (i * 66), l + 9 + h + (25 * j), -1);
                }
                if(slot != selectedSlot) {

                    if (isSurelyHovering(k + 102 + (i * 66), l + h + (25 * j), 62, 23, mouseX, mouseY) && slot <= SKIN_COUNT - 1) {
                        guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k + 102 + (i * 66), l + h + (25 * j), 180, 152, 62, 23, TEX_W, TEX_H - 1);
                    } else {
                        guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k + 102 + (i * 66), l + h + (25 * j), 116, 152, 62, 23, TEX_W, TEX_H - 1);
                    }
                } else {
                    guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k + 102 + (i * 66), l + h + (25 * j), 108, 176, 62, 23, TEX_W, TEX_H - 1);
                }
            }
        }

        k = this.width / 2 - 10;
        l = this.height / 2 + 24;
        if(page != 0) {
            if (isSurelyHovering(k, l, 17, 17, mouseX, mouseY)) {
                guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, ARROW_HOVER_T_U, ARROW_V, 17, 17, TEX_W, TEX_H - 1);
            } else {
                guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, LEFT_U, ARROW_V, 17, 17, TEX_W, TEX_H - 1);
            }
        } else {
            guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, LEFT_U, ARROW_HOVER_V, 17, 17, TEX_W, TEX_H - 1);
        }

        k = this.width / 2 +  84;
        l = this.height / 2 + 24;
        if(page != MAX_PAGES) {
            if (isSurelyHovering(k, l, 17, 17, mouseX, mouseY)) {
                guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, ARROW_HOVER_T_V, ARROW_V, 17, 17, TEX_W, TEX_H - 1);
            } else {
                guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, RIGHT_U, ARROW_V, 17, 17, TEX_W, TEX_H - 1);
            }
        } else {
            guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, RIGHT_U, ARROW_HOVER_V, 17, 17, TEX_W, TEX_H - 1);
        }

        k = this.width / 2 -  95;
        l = this.height / 2 + 16;
            if (isSurelyHovering(k, l, 34, 12, mouseX, mouseY)) {
                guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, 207, 181, 34, 13, TEX_W, TEX_H);
            } else {
                guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, 171, 181, 34, 12, TEX_W, TEX_H);
            }

        k = this.width / 2 -  95;
        l = this.height / 2 + 29;
        if (isSurelyHovering(k, l, 34, 12, mouseX, mouseY)) {
            guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, 207, 181, 34, 13, TEX_W, TEX_H);
        } else {
            guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, 171, 181, 34, 12, TEX_W, TEX_H);
        }

        k = this.width / 2 -  95;
        l = this.height / 2 + 42;
        if (isSurelyHovering(k, l, 34, 12, mouseX, mouseY)) {
            guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, 207, 181, 34, 13, TEX_W, TEX_H);
        } else {
            guiGraphics.blit(CORPSE_CHOOSER_LOCATION, k, l, 171, 181, 34, 12, TEX_W, TEX_H);
        }

        guiGraphics.pose().popPose();
        super.render(guiGraphics, mouseX, mouseY, delta);


        if (!this.setFirstMousePos) {
            this.firstMouseX = mouseX;
            this.firstMouseY = mouseY;
            this.setFirstMousePos = true;
        }
        boolean bl = this.firstMouseX == mouseX && this.firstMouseY == mouseY;
    }

    public static void renderEntityInInventoryFollowsMouse(net.minecraft.client.gui.GuiGraphics $$0, int $$1, int $$2, int $$3, float $$4, float $$5, Player user, int skin) {
        if (user != null) {
            if (((StandUser) user).roundabout$getStandPowers() instanceof PowersMandom PM) {
                IPlayerEntity ipe = ((IPlayerEntity) user);
                Byte bt = ipe.roundabout$getWatchStyle();
                Byte test = (byte)skin;
                PM.setWatchStyle(test, false);
                float $$7 = (float) Math.atan((double) ($$4 / 40.0F));
                float $$8 = (float) Math.atan((double) ($$5 / 40.0F));
                Quaternionf $$9 = new Quaternionf().rotateZ((float) Math.PI);
                Quaternionf $$10 = new Quaternionf().rotateX($$8 * 20.0F * (float) (Math.PI / 180.0));
                $$9.mul($$10);
                float $$11 = user.yBodyRot;
                float $$12 = user.getYRot();
                float $$13 = user.getXRot();
                float $$14 = user.yHeadRotO;
                float $$15 = user.yHeadRot;
                user.yBodyRot = 180.0F - 10 + $$7 * 20.0F;
                user.setYRot(180.0F - 10 + $$7 * 40.0F);
                user.setXRot(-$$8 * 20.0F);
                user.yHeadRot = user.getYRot();
                user.yHeadRotO = user.getYRot();
                renderEntityInInventory($$0, $$1, $$2, $$3, $$9, $$10, user, skin);
                user.yBodyRot = $$11;
                user.setYRot($$12);
                user.setXRot($$13);
                user.yHeadRotO = $$14;
                user.yHeadRot = $$15;
                PM.setWatchStyle(bt, false);
            }
        }
    }

    public static void renderEntityInInventory(GuiGraphics $$0, int $$1, int $$2, int $$3, Quaternionf $$4, @Nullable Quaternionf $$5, Player $$6, int skin) {
        $$0.pose().pushPose();
        $$0.pose().translate((double)$$1, (double)$$2, 50.0);
        $$0.pose().mulPoseMatrix(new Matrix4f().scaling((float)$$3, (float)$$3, (float)(-$$3)));
        $$0.pose().mulPose($$4);
        Lighting.setupForEntityInInventory();
        EntityRenderDispatcher $$7 = Minecraft.getInstance().getEntityRenderDispatcher();
        if ($$5 != null) {
            $$5.conjugate();
            $$7.overrideCameraOrientation($$5);
        }
        $$7.setRenderShadow(false);
        OptionInstance<GraphicsStatus> gr = Minecraft.getInstance().options.graphicsMode();
        GraphicsStatus grg = (GraphicsStatus)gr.get();
        gr.set(GraphicsStatus.FANCY);
        $$7.render($$6, 0.0, 0.0, 0.0, 0.0F, 1.0F, $$0.pose(), $$0.bufferSource(), 15728880);
        gr.set(grg);
        $$0.flush();
        $$7.setRenderShadow(true);
        $$0.pose().popPose();
        Lighting.setupFor3DItems();
    }


    public boolean sameKeyOne(KeyMapping key1, Options options){
        return (key1.isDown() || (key1.same(options.keyLoadHotbarActivator) && options.keyLoadHotbarActivator.isDown())
                || (key1.same(options.keySaveHotbarActivator) && options.keySaveHotbarActivator.isDown())
        );
    }
    public boolean sameKeyOneX(KeyMapping key1, Options options){
        return (InputConstants.isKeyDown(this.minecraft.getWindow().getWindow(), ((IKeyMapping)key1).roundabout$justTellMeTheKey().getValue())
                || (key1.same(options.keyLoadHotbarActivator) && InputConstants.isKeyDown(this.minecraft.getWindow().getWindow(), ((IKeyMapping)options.keyLoadHotbarActivator).roundabout$justTellMeTheKey().getValue()))
                || (key1.same(options.keySaveHotbarActivator) && InputConstants.isKeyDown(this.minecraft.getWindow().getWindow(), ((IKeyMapping)options.keySaveHotbarActivator).roundabout$justTellMeTheKey().getValue()))
        );
    }
    @Override
    public boolean keyPressed(int i, int j, int k) {
        return super.keyPressed(i, j, k);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    protected boolean isSurelyHovering(int p_97768_, int p_97769_, int p_97770_, int p_97771_, double p_97772_, double p_97773_) {
        return p_97772_ >= (double)(p_97768_) && p_97772_ < (double)(p_97768_ + p_97770_) && p_97773_ >= (double)(p_97769_) && p_97773_ < (double)(p_97769_ + p_97771_);
    }

}

