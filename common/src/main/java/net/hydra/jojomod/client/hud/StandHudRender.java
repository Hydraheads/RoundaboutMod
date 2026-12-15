package net.hydra.jojomod.client.hud;


import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IFatePlayer;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.entity.pathfinding.AnubisPossessorEntity;
import net.hydra.jojomod.entity.projectile.RoadRollerEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.TimeStopInstance;
import net.hydra.jojomod.event.VampireData;
import net.hydra.jojomod.event.index.AnubisMemory;
import net.hydra.jojomod.event.index.FateTypes;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.fates.powers.AbilityScapeBasis;
import net.hydra.jojomod.fates.powers.VampireFate;
import net.hydra.jojomod.powers.power_types.PunchingGeneralPowers;
import net.hydra.jojomod.powers.power_types.VampireGeneralPowers;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.item.MaxStandDiscItem;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class StandHudRender {
    /** Renders the HUD for stand attacks/abilities.
     * Keep in mind it has to slide in so some of the code may look awkward.*/


    private static final int guiSize = 174;
    private static float presentX = 0;

    public static boolean configIsLoaded(){
        return ConfigManager.getClientConfig() != null;
    }

    public static void renderStandHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                      int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                      float flashAlpha, float otherFlashAlpha) {
        if (!configIsLoaded())
            return;
        if (ConfigManager.getClientConfig() == null || ConfigManager.getClientConfig().dynamicSettings == null)
                return;
        if (playerEntity != null) {
            RenderSystem.enableBlend();
            int x = 0;
            int y = 0;

            int width = scaledWidth;
            int height = scaledHeight;
            int textureWidth = guiSize;
            int textureHeight = 30;


            int iconHeight = 18;
            int iconWidth = 18;
            x = (int) (-20-guiSize+ presentX);
            //x = (int) (-20);
            y = ConfigManager.getClientConfig().abilityIconHudY;
            Minecraft mc = Minecraft.getInstance();
            float tickDelta = mc.getDeltaFrameTime();

            boolean powerOn = ((StandUser) playerEntity).roundabout$getActive();
            boolean standOn = PowerTypes.hasStandActive(playerEntity);
            boolean renderIcons = (powerOn || !FateTypes.isHuman(playerEntity)) && !ConfigManager.getClientConfig().dynamicSettings.hideGUI
                    && !(ConfigManager.getClientConfig().enablePickyIconRendering && !((StandUser) playerEntity).roundabout$getStandPowers().hasCooldowns());
            if (renderIcons || presentX > 0.1){
                if (!renderIcons){
                    if (ConfigManager.getClientConfig().abilityIconHudIsAnimated){
                        presentX = Math.max(controlledLerp(tickDelta, presentX,0,0.5f),0);
                    } else {
                        presentX = 0;
                    }
                } else {
                    if (ConfigManager.getClientConfig().abilityIconHudIsAnimated) {
                        if (presentX < ConfigManager.getClientConfig().abilityIconHudX) {
                            presentX++;
                            presentX = Math.min(controlledLerp(tickDelta, presentX, ConfigManager.getClientConfig().abilityIconHudX, 0.5f), ConfigManager.getClientConfig().abilityIconHudX);
                        }
                    } else {
                        presentX = ConfigManager.getClientConfig().abilityIconHudX;
                    }
                }
                context.setColor(1.0f, 1.0f, 1.0f, 0.9f);
                //Draws the empty bar
                //context.drawTexture(ARROW_ICON,x,y-2,0, 0, textureWidth, textureHeight, textureWidth, textureHeight);


                if ((standOn || FateTypes.isHuman(playerEntity)) && PowerTypes.hasStandActivelyEquipped(playerEntity)) {
                    ((StandUser) playerEntity).roundabout$getStandPowers().renderIcons(context, x, y);
                }else if ((powerOn || FateTypes.isHuman(playerEntity)) && !PowerTypes.hasStandActivelyEquipped(playerEntity)){
                    ((IPowersPlayer) playerEntity).rdbt$getPowers().renderIcons(context, x, y);
                } else {
                    ((IFatePlayer) playerEntity).rdbt$getFatePowers().renderIcons(context, x, y);
                }


                context.setColor(1.0f, 1.0f, 1.0f, 1f);
            }
        }
    }


    public static Component fixKey(Component textIn){

        String X = textIn.getString();
        if (X.length() > 1){
        String[] split = X.split("\\s");
        if (split.length > 1){
            return Component.nullToEmpty(""+split[0].charAt(0)+split[1].charAt(0));
        } else {
            if (split[0].length() > 1){
                return Component.nullToEmpty(""+split[0].charAt(0)+split[0].charAt(1));
            } else {
                return Component.nullToEmpty(""+split[0].charAt(0));
            }
        }
        } else {
            return textIn;
        }
    }
    public static float controlledLerp(float delta, float start, float end, float multiplier) {
        return start + (delta * (end - start))*multiplier;
    }

    /**Attack Meter code for combat stands here*/
    public static void renderAttackHud(GuiGraphics context,  Player playerEntity,
                                       int scaledWidth, int scaledHeight, int ticks, int vehicleHeartCount,
                                       float flashAlpha, float otherFlashAlpha){
        if (playerEntity != null) {
            if (
                    !((IFatePlayer) playerEntity).rdbt$getFatePowers().renderAttackHud2(context,playerEntity,
                    scaledWidth,scaledHeight,ticks,vehicleHeartCount, flashAlpha, otherFlashAlpha)) {
                ((StandUser) playerEntity).roundabout$getStandPowers().renderAttackHud(context, playerEntity,
                        scaledWidth, scaledHeight, ticks, vehicleHeartCount, flashAlpha, otherFlashAlpha);
                ((IPowersPlayer) playerEntity).rdbt$getPowers().renderAttackHud(context, playerEntity,
                        scaledWidth, scaledHeight, ticks, vehicleHeartCount, flashAlpha, otherFlashAlpha);
            }
        }
    }

    public static void renderRoadRollerHud(GuiGraphics context, Minecraft client, Player playerEntity, int scaledWidth, int scaledHeight, int ticks, int x, float flashAlpha, float otherFlashAlpha, RoadRollerEntity RRE) {
        ResourceLocation itemID = BuiltInRegistries.ITEM.getKey(RRE.getConcreteColour().getItem());
        if (itemID == null) return;

        String fixedString = itemID.getPath().replace("_powder", "");
        ResourceLocation blockID = new ResourceLocation(itemID.getNamespace(), fixedString);
        Block actualConcrete = BuiltInRegistries.BLOCK.getOptional(blockID).orElse(Blocks.BLACK_CONCRETE);

        int l = scaledHeight - 32 + 3;
        int k = (int) (182 - ((float)182/800)*((float)RRE.getPavingTimer()));

        int vOffset;
        if (actualConcrete.equals(Blocks.BLACK_CONCRETE)) vOffset = 45;
        else if (actualConcrete.equals(Blocks.BLUE_CONCRETE)) vOffset = 65;
        else if (actualConcrete.equals(Blocks.BROWN_CONCRETE)) vOffset = 50;
        else if (actualConcrete.equals(Blocks.PURPLE_CONCRETE)) vOffset = 70;
        else if (actualConcrete.equals(Blocks.PINK_CONCRETE)) vOffset = 20;
        else if (actualConcrete.equals(Blocks.CYAN_CONCRETE)) vOffset = 15;
        else if (actualConcrete.equals(Blocks.MAGENTA_CONCRETE)) vOffset = 25;
        else if (actualConcrete.equals(Blocks.YELLOW_CONCRETE)) vOffset = 5;
        else if (actualConcrete.equals(Blocks.RED_CONCRETE)) vOffset = 10;
        else if (actualConcrete.equals(Blocks.GRAY_CONCRETE)) vOffset = 40;
        else if (actualConcrete.equals(Blocks.LIGHT_BLUE_CONCRETE)) vOffset = 75;
        else if (actualConcrete.equals(Blocks.LIGHT_GRAY_CONCRETE)) vOffset = 35;
        else if (actualConcrete.equals(Blocks.GREEN_CONCRETE)) vOffset = 60;
        else if (actualConcrete.equals(Blocks.LIME_CONCRETE)) vOffset = 0;
        else if (actualConcrete.equals(Blocks.WHITE_CONCRETE)) vOffset = 30;
        else if (actualConcrete.equals(Blocks.ORANGE_CONCRETE)) vOffset = 55;
        else vOffset = 0;

        context.blit(StandIcons.VEHICLE_ICONS, x, l, 0, 0, 182, 5);

        if (k > 0) {
            context.blit(StandIcons.VEHICLE_ICONS, x, l, 0, vOffset + 5, k, 5);
        }

        int iconU = 193;
        int iconV = 40;
        int iconW = 9;
        int iconH = 9;
        int iconX = scaledWidth / 2 - 5;
        int iconY = scaledHeight - 31 - 10;

        context.blit(StandIcons.VEHICLE_ICONS, iconX, iconY, iconU, iconV, iconW, iconH);

        int overlayU = 193;
        int overlayV = 141;
        if (actualConcrete.equals(Blocks.BLACK_CONCRETE)) overlayV = 140;
        else if (actualConcrete.equals(Blocks.BLUE_CONCRETE)) {
            overlayV = 60;
            overlayU = 209;
        }
        else if (actualConcrete.equals(Blocks.BROWN_CONCRETE)) overlayV = 150;
        else if (actualConcrete.equals(Blocks.PURPLE_CONCRETE)) {
            overlayV = 70;
            overlayU = 209;
        }
        else if (actualConcrete.equals(Blocks.PINK_CONCRETE)) overlayV = 90;
        else if (actualConcrete.equals(Blocks.CYAN_CONCRETE)) overlayV = 80;
        else if (actualConcrete.equals(Blocks.MAGENTA_CONCRETE)) overlayV = 100;
        else if (actualConcrete.equals(Blocks.YELLOW_CONCRETE)) overlayV = 60;
        else if (actualConcrete.equals(Blocks.RED_CONCRETE)) overlayV = 70;
        else if (actualConcrete.equals(Blocks.GRAY_CONCRETE)) overlayV = 130;
        else if (actualConcrete.equals(Blocks.LIGHT_BLUE_CONCRETE)) {
            overlayV = 80;
            overlayU = 209;
        }
        else if (actualConcrete.equals(Blocks.LIGHT_GRAY_CONCRETE)) overlayV = 120;
        else if (actualConcrete.equals(Blocks.GREEN_CONCRETE)) {
            overlayV = 50;
            overlayU = 209;
        }
        else if (actualConcrete.equals(Blocks.LIME_CONCRETE)) overlayV = 50;
        else if (actualConcrete.equals(Blocks.WHITE_CONCRETE)) overlayV = 110;
        else if (actualConcrete.equals(Blocks.ORANGE_CONCRETE)) overlayV = 160;
        else {
            overlayV = 141;
            overlayU = 193;
        }
        context.blit(StandIcons.VEHICLE_ICONS, iconX, iconY, overlayU, overlayV, iconW, iconH);
    }

    public static void renderRoadRollerPickupHud(GuiGraphics context, Minecraft client, Player playerEntity, int scaledWidth, int scaledHeight, int ticks, int x, float flashAlpha, float otherFlashAlpha, RoadRollerEntity RRE) {
        int l = scaledHeight - 32 + 3;
        int k = (int)(((float) 182 / 100f) * (float) RRE.getPickupTimer());

        context.blit(StandIcons.VEHICLE_ICONS, x, l, 0, 90, 182, 5);

        if (k > 0) {
            context.blit(StandIcons.VEHICLE_ICONS, x, l, 0, 85, k, 5);
        }

        int iconU = 183;
        int iconV = 0;
        int iconW = 9;
        int iconH = 9;
        int iconX = scaledWidth / 2 - 5;
        int iconY = scaledHeight - 31 - 10;

        context.blit(StandIcons.VEHICLE_ICONS, iconX, iconY, iconU, iconV, iconW, iconH);
    }

    public static void renderCreamVoidTimerHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                         int scaledWidth, int scaledHeight, int x,
                                         PowersCream PC) {
        int l = scaledHeight - 32 + 3;
        int k = (int)(((float) 182 / 400f) * (400 - (float) PC.getVoidTime()));

        context.blit(StandIcons.CREAM_ICONS, x, l, 0, 90, 182, 5);

        if (k > 0) {
            context.blit(StandIcons.CREAM_ICONS, x, l, 0, 5, k, 5);
        }

        int iconU = 183;
        int iconV = 0;
        int iconW = 9;
        int iconH = 9;
        int iconX = scaledWidth / 2 - 5;
        int iconY = scaledHeight - 31 - 5;

        context.blit(StandIcons.CREAM_ICONS, iconX, iconY, iconU, iconV, iconW, iconH);
    }

    public static void renderCreamTransformTimerHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                               int scaledWidth, int scaledHeight, int x,
                                               PowersCream PC) {
        int l = scaledHeight - 32 + 3;
        int k;
        if (PC.getTransformDirection() == 1) {
            k = (int)(((float) 182 / 100f) * (float) PC.getTransformTimer());
        } else {
            k = (int)(((float) 182 / 20f) * (float) PC.getTransformTimer());
        }

        context.blit(StandIcons.CREAM_ICONS, x, l, 0, 90, 182, 5);

        if (k > 0) {
            context.blit(StandIcons.CREAM_ICONS, x, l, 0, 5, k, 5);
        }

        int iconU = 183;
        int iconV = 10;
        int iconW = 9;
        int iconH = 9;
        int iconX = scaledWidth / 2 - 5;
        int iconY = scaledHeight - 31 - 5;

        context.blit(StandIcons.CREAM_ICONS, iconX, iconY, iconU, iconV, iconW, iconH);
    }

    private static int getFinalATimeInt(StandUser standUser) {
        int barrageWindup = standUser.roundabout$getStandPowers().getBarrageWindup();
        int barrageLength = standUser.roundabout$getStandPowers().getBarrageLength();
        float attackTimeDuring = standUser.roundabout$getAttackTimeDuring();
        int finalATimeInt;
        if (attackTimeDuring <= barrageWindup){
            finalATimeInt = Math.round((attackTimeDuring / barrageWindup)*15);
        } else {
            finalATimeInt = 15 - Math.round(((attackTimeDuring-barrageWindup) / barrageLength)*15);
        }
        return finalATimeInt;
    }

    public static void renderGrabbedHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                      int scaledWidth, int scaledHeight, int ticks, int x,
                                      float flashAlpha, float otherFlashAlpha) {
        int l;
        int k;
        int v;
        l = scaledHeight - 32 + 3;
        StandUser standUser = ((StandUser) playerEntity);
        k = (int) Math.floor((182/30F)*standUser.roundabout$getRestrainedTicks());
        context.blit(StandIcons.JOJO_ICONS, x, l, 0, 70, 182, 5);
        if (k > 0) {
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 70+5, k, 5);
        }

        int u = 183;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;
        context.blit(StandIcons.JOJO_ICONS, k, l, u, 50, 9, 9);
    }

    public static void renderSealedDiscHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                        int scaledWidth, int scaledHeight, int ticks, int x,
                                        float flashAlpha, float otherFlashAlpha) {
        int l;
        int k;
        int v;
        l = scaledHeight - 32 + 3;
        StandUser standUser = ((StandUser) playerEntity);
        k = (int) Math.floor(((double) 182 /standUser.roundabout$getMaxSealedTicks())*(standUser.roundabout$getMaxSealedTicks()-standUser.roundabout$getSealedTicks()));
        context.blit(StandIcons.JOJO_ICONS, x, l, 0, 90, 182, 5);
        if (k > 0) {
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 90+5, k, 5);
        }

        int u = 183;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;
        context.blit(StandIcons.JOJO_ICONS, k, l, u, 60, 9, 9);
    }
    public static void renderBlockedStandHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                           int scaledWidth, int scaledHeight, int ticks, int x,
                                           float flashAlpha, float otherFlashAlpha) {
        int l;
        int k;
        int v;
        l = scaledHeight - 32 + 3;
        context.blit(StandIcons.JOJO_ICONS_3, x, l, 3, 1, 182, 5);
        int u = 187;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;
        context.blit(StandIcons.JOJO_ICONS_3, k, l, u, 1, 9, 9);
    }
    public static void renderWalkingHeartHud(GuiGraphics context, Player playerEntity,
                                             int scaledWidth, int scaledHeight, int x) {

        StandUser standUser = ((StandUser) playerEntity);
        if (standUser.roundabout$getStandPowers() instanceof PowersWalkingHeart PW) {

            int l;
            int k;
            l = scaledHeight - 32 + 3;

            int st = PW.getMaxShootTicks();
            int sc = PW.getShootTicks();
            sc = Mth.clamp(sc, 0, st);
            int blt2 = 182 - (int) Math.floor(((double) 182 / st) * (sc));

            int bleh = 71;
            if (!PW.inCombatMode()){
                bleh = 10;
            }

            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, bleh, 182, 5);
            if (blt2 > 0) {
                bleh+=5;
                context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, bleh, blt2, 5);
            }

            int u = 183;
            k = scaledWidth / 2 - 5;
            l = scaledHeight - 31 - 5;

            if (PW.canShootSpikes(PW.getUseTicks())) {
                context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 0, 9, 9);
            } else {
                context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 10, 9, 9);
            }
        }

    }
    public static void renderCenturyBoyHud(GuiGraphics context, Player playerEntity,
                                             int scaledWidth, int scaledHeight, int x) {

        StandUser standUser = ((StandUser) playerEntity);
        if (standUser.roundabout$getStandPowers() instanceof Powers20thCenturyBoy PCB) {

            int l;
            int k;
            l = scaledHeight - 32 + 3;

            int st = PCB.getMaxDefenceTicks();
            int sc = PCB.getDefenceTicks();
            sc = Mth.clamp(sc, 0, st);
            //int blt2 = 182 - (int) Math.floor(((double) 182 / st) * (sc));
            int blt2 = (int) Math.floor(((double) 182 / st) * (sc));


            int bleh = 71;

            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, bleh, 182, 5);
            if (blt2 > 0) {
                bleh+=5;
                if (!PCB.invincibleState){
                    bleh+=5;
                }
                context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, bleh, blt2, 5);
            }

            int u = 182;
            k = scaledWidth / 2 - 5;
            l = scaledHeight - 31 - 8;

            context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 40, 9, 11);

            /*if (st >= sc) {
                context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 0, 9, 9);
            } else {
                context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 0, 9, 9);
            }*/
        }

    }

    public static void renderRequiemBarr(GuiGraphics context, Player playerEntity,
                                           int scaledWidth, int scaledHeight, int x, int amount,int max) {

        StandUser standUser = ((StandUser) playerEntity);


        int l;
        int k;
        l = scaledHeight - 32 + 3;

        amount = Mth.clamp(amount, 0, max);
        //int blt2 = 182 - (int) Math.floor(((double) 182 / st) * (sc));
        int blt2 = (int) Math.floor(((double) 182 / max) * (amount));


        int bleh = 144;

        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, bleh, 182, 5);
        if (blt2 > 0) {
            bleh+=5;
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, bleh, blt2, 5);
        }

//        int u = 182;
//        k = scaledWidth / 2 - 5;
//        l = scaledHeight - 31 - 8;

        //context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 40, 9, 11);

        /*if (st >= sc) {
            context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 0, 9, 9);
        } else {
            context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 0, 9, 9);
        }*/


    }

    public static void renderLifeClutchBarr(GuiGraphics context, Player playerEntity,
                                         int scaledWidth, int scaledHeight, int x, int amount,int max) {

        StandUser standUser = ((StandUser) playerEntity);

        int l;
        int k;
        int f;
        l = scaledHeight - 32 + 3;

        amount = Mth.clamp(amount, 0, max);
        //int blt2 = 182 - (int) Math.floor(((double) 182 / st) * (sc));
        int blt2 = (int) Math.floor(((double) 182 / max) * (amount));


        int bleh = 154;

        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, bleh, 182, 5);
        if (blt2 > 0) {
            bleh+=5;
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, bleh, blt2, 5);
        }

        k = scaledWidth / 2 - 5;
        f = scaledHeight - 31 - 8;

        context.blit(StandIcons.JOJO_ICONS_2, k, f, 182, 155, 11, 11);
    }

    public static void renderInvisibilityHUD(GuiGraphics context, Player playerEntity,
                                                 int scaledWidth, int scaledHeight, int x) {

        int l;
        int gb = ClientNetworking.getAppropriateConfig().achtungSettings.invisiBurstDuration;
        int gc =((IEntityAndData)playerEntity).roundabout$getTrueInvisibility();  gc= Mth.clamp(gc,0,gb);
        int gc2 = Mth.floor(((float)gc+19)/20);
        l = scaledHeight - 32 + 3;
        StandUser standUser = ((StandUser)playerEntity);
        int blt = (int) Math.floor(((double) 182 /gb)*(gc));
        context.blit(StandIcons.JOJO_ICONS, x, l, 0, 0, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 5, blt, 5);
        }

        Minecraft minecraft = Minecraft.getInstance();
        int y = 10398321;
        Font renderer = minecraft.font;
        String $$6 = gc2 + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);

    }

    public static void renderBloodExp(GuiGraphics context, Player playerEntity,
                                             int scaledWidth, int scaledHeight, int x) {

        int l;
        VampireData vdata = ((IPlayerEntity)playerEntity).rdbt$getVampireData();
        int gb = VampireFate.getLevelUpExpCost();
        int gc = vdata.bloodExp;  gc= Mth.clamp(gc,0,gb);
        int gc2 = vdata.vampireLevel+1;
        l = scaledHeight - 32 + 3;
        StandUser standUser = ((StandUser)playerEntity);
        int blt = (int) Math.floor(((double) 182 /gb)*(gc));
        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 40, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 45, blt, 5);
        }

        Minecraft minecraft = Minecraft.getInstance();
        int y = 11284539;
        Font renderer = minecraft.font;
        String $$6 = gc2 + "";
        if (gc2 >= 41){
            $$6 = "C";
        }
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);

    }

    public static void renderShootModeSoftAndWet(GuiGraphics context, Minecraft client, Player playerEntity,
                                    int scaledWidth, int scaledHeight, int x,
                                    PowersSoftAndWet PW) {
        int l;
        int k;
        int gb = PW.getMaxGoBeyondChargeTicks();
        int gc = PW.getGoBeyondCharge(); gc= Mth.clamp(gc,0,gb);
        l = scaledHeight - 32 + 3;
        StandUser standUser = ((StandUser)playerEntity);
        if (PW.getInExplosiveSpinMode()) {

            int blt = (int) Math.floor(((double) 182 /gb)*(gc));
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 151, 182, 5);
            if (blt > 0) {
                context.blit(StandIcons.JOJO_ICONS, x, l, 0, 156, blt, 5);
            }
        } else {

            int st = PW.getMaxShootTicks();
            int sc = PW.getShootTicks();  sc= Mth.clamp(sc,0,st);
            int blt = (int) Math.floor(((double) 182 /gb)*(gc));
            int blt2 = (int) Math.floor(((double) 182 /st)*(sc));
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 141, 182, 2);
            context.blit(StandIcons.JOJO_ICONS, x, l+2, 0, 143, 182, 3);
            if (blt > 0) {
                context.blit(StandIcons.JOJO_ICONS, x, l, 0, 146, blt, 2);
            }
            if (blt2 > 0) {
                context.blit(StandIcons.JOJO_ICONS, x, l+2, 0, 148, blt2, 3);
            }
        }

        int u = 183;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;
        if (PW.getInExplosiveSpinMode()) {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 80, 9, 9);
        } else if (PW.canShootExplosive(PW.getUseTicks())){
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 70, 9, 9);
        } else {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 90, 9, 9);
        }

    }

    public static void renderBitesTheDustTimer(GuiGraphics context, Minecraft client, int scaledWidth, int scaledHeight,
                                               int x, double value, double max, PowersKillerQueen PW) {

        int l;
        int blt;

        ResourceLocation file = StandIcons.JOJO_ICONS;

        int bx = 0;
        int by = 70;
        int color = 0xab93e0;

        int minSecs = ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustCombatMinimunForFullBlow * 20;

        if (value >= minSecs) {
            by = 161;
            color = 0xb161a9;
        }else if (value < 0) {
            by = 60;
            color = 0x80a09f;
            max = 0;
        }

        if (max <= 1) {
            blt = (int) value;
        }else {
            blt = (int) Math.floor(((double) 182 / max) * (value));
        }

        l = scaledHeight - 32 + 3;
        context.blit(file, x, l, bx, by, 182, 5);
        if (blt > 0) {
            context.blit(file, x, l, bx, by+5, blt, 5);
        }

        int u = 183;
        int k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 10; // maybe 8 is better

        if (PW.disabledBTDTicks < 0){
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 110, 9, 9);
        } else {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 100, 9, 9);
        }

        int y = color;
        Font renderer = client.font;
        String $$6 = (int)(value / 20.0) + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);
    }

    public static void renderShootModeEmperor(
            GuiGraphics context,
            Minecraft client,
            Player playerEntity,
            int scaledWidth,
            int scaledHeight,
            int x,
            PowersEmperor PE
    ) {
        int l = scaledHeight - 32 + 3;

        int max = PE.getMaxShootTicks();
        int current = Mth.clamp(PE.getShootTicks(), 0, max);

        context.blit(StandIcons.JOJO_ICONS, x, l, 0, 151, 182, 5);

        if (max > 0) {
            int fill = 182 - (int) Math.floor(((double)182 / max) * current);
            fill = Mth.clamp(fill, 0, 182);

            if (fill > 0) {
                context.blit(StandIcons.JOJO_ICONS, x, l, 0, 156, fill, 5);
            }
        }

        int u = 183;
        int k = scaledWidth / 2 - 5;
        l = scaledHeight - 31 - 5;

        if (PE.emperorZoomActive()) {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 80, 9, 9);
        } else if (PE.canShoot()) {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 70, 9, 9);
        } else {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 90, 9, 9);
        }
    }


    public static void renderShootModeLightSoftAndWet(GuiGraphics context, Minecraft client, Player playerEntity,
                                                 int scaledWidth, int scaledHeight, int x,
                                                 PowersSoftAndWet PW) {

        int l;
        int k;
        int u = 183;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;
        if (PW.getInExplosiveSpinMode()) {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 80, 9, 9);
        } else if (PW.canShootExplosive(PW.getUseTicks())){
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 70, 9, 9);
        } else {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, 90, 9, 9);
        }
    }

    public static void renderShootModeLightEmperor(
            GuiGraphics context,
            Minecraft minecraft,
            Player player,
            int scaledWidth,
            int scaledHeight,
            int x,
            PowersEmperor PE
    ) {

        int k = scaledWidth / 2 + 91;
        int l = scaledHeight - 32 + 3;

        int u = 0;

        if (PE.canShoot()) {
            u = 9;
        }

        context.blit(
                StandIcons.JOJO_ICONS_2,
                k,
                l,
                u,
                180,
                9,
                9
        );
    }

    private static final ResourceLocation FIRE_0 =
            new ResourceLocation("minecraft", "textures/block/fire_0.png");
    public static void renderComboHudNumber(GuiGraphics context, Minecraft client, Player playerEntity,
                                                      int scaledWidth, int scaledHeight, int x,
                                                      PunchingGeneralPowers pgp) {

        int l;
        int k;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;

        int comboAmt = pgp.getComboAmt();
        int comboTime = pgp.getComboExpireTicks();

        int locX = - 1;
        int locY = - 9;
        int comboTier = pgp.getComboTier();


        if (comboTier == 1) {
            RenderSystem.enableBlend();
            context.blit(StandIcons.JOJO_ICONS_2, k + locX, l+locY, 223, 153, 14, 15);
        } else if (comboTier == 2){
            RenderSystem.enableBlend();
            context.blit(StandIcons.JOJO_ICONS_2, k + locX, l+locY, 223, 135, 14, 15);
        } else if (comboTier == 3){
            RenderSystem.enableBlend();
            context.blit(StandIcons.JOJO_ICONS_2, k + locX, l+locY, 240, 135, 14, 15);
        } else {
            RenderSystem.enableBlend();
            context.blit(StandIcons.JOJO_ICONS_2, k + locX, l+locY, 240, 153, 14, 15);
        }

        int y = 16766790;
        Font renderer = client.font;
        String $$6 = comboAmt + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);
    }

    public static void renderExpHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                           int scaledWidth, int scaledHeight, int ticks, int x,
                                           float flashAlpha, float otherFlashAlpha, boolean removeNum) {
        int l;
        int k;
        int v;
        StandUser standUser = ((StandUser)playerEntity);
        byte level = ((IPlayerEntity)playerEntity).roundabout$getStandLevel();
        int exp = ((IPlayerEntity)playerEntity).roundabout$getStandExp();
        int maxXP = standUser.roundabout$getStandPowers().getExpForLevelUp(level);
        if (level == standUser.roundabout$getStandPowers().getMaxLevel() ||
                (!standUser.roundabout$getStandDisc().isEmpty() && standUser.roundabout$getStandDisc().getItem()
                        instanceof MaxStandDiscItem)) {
            exp = maxXP;
        }
        int blt = (int) Math.floor(((double) 182 /maxXP)*(exp));
        l = scaledHeight - 32 + 3;
        context.blit(StandIcons.JOJO_ICONS, x, l, 0, 100, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 105, blt, 5);
        }

        if (!removeNum) {

            int y = 6141337;
            Font renderer = client.font;
            String $$6 = level + "";
            int $$7 = (scaledWidth - renderer.width($$6)) / 2;
            int $$8 = scaledHeight - 31 - 4;
            context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
            context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
            context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
            context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
            context.drawString(renderer, $$6, $$7, $$8, y, false);
        }
    }



    public static void renderForeignWorldTimer(GuiGraphics context, Player playerEntity,
                                       int scaledWidth, int scaledHeight, int x,
                                       boolean removeNum) {
            int l;
            IEntityAndData entity = ((IEntityAndData) playerEntity);
            int current = entity.rdbt$getForeignWorldTicks();
            int maximum = PowerTypes.getForeignWorldMaxTime(PowerTypes.getPlaneOfExisting2(playerEntity));
            int blt = 182-((int) Math.floor(((double) 182 / maximum) * (current)));
            l = scaledHeight - 32 + 3;
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 125, 182, 5);
            if (blt > 0) {
                context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 130, blt, 5);
            }

            if (!removeNum) {
                int u = 183;
                int k = scaledWidth / 2 - 5;
                l = scaledHeight - 31 - 5;
                context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 123, 9, 9);
            }
    }

    public static void renderRipperHud(GuiGraphics context, Player playerEntity,
                                    int scaledWidth, int scaledHeight, int x,
                                    boolean removeNum) {
        if (((IPowersPlayer)playerEntity).rdbt$getPowers() instanceof VampireGeneralPowers vgp) {
            int l;
            StandUser standUser = ((StandUser) playerEntity);
            int ripper = vgp.getRipperEyesCharge();
            int maxXP = vgp.getMaxRipperEyesWait();
            int blt = (int) Math.floor(((double) 182 / maxXP) * (ripper));
            l = scaledHeight - 32 + 3;
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 61, 182, 5);
            if (blt > 0) {
                context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 66, blt, 5);
            }

            if (!removeNum) {
                int u = 183;
                int k = scaledWidth / 2 - 5;
                l = scaledHeight - 31 - 5;
                context.blit(StandIcons.JOJO_ICONS_2, k, l, u, 62, 9, 9);
            }
        }
    }

    private static final ResourceLocation GUI_ICONS_LOCATION = new ResourceLocation("textures/gui/icons.png");
    public static void renderExperienceBar(Minecraft client,int scaledWidth, int scaledHeight, GuiGraphics $$0) {
        int $$2 = client.player.getXpNeededForNextLevel();
        if ($$2 > 0) {
            int $$3 = 182;
            int $$4 = (int)(client.player.experienceProgress * 183.0F);
            int $$5 = scaledHeight - 32 + 3;
            int $$7 = scaledWidth / 2 - 91;
            $$0.blit(GUI_ICONS_LOCATION, $$7, $$5, 0, 64, 182, 5);
            if ($$4 > 0) {
                $$0.blit(GUI_ICONS_LOCATION, $$7, $$5, 0, 69, $$4, 5);
            }
        }

    }

    public static void renderBadCompanyHud(GuiGraphics context, Minecraft client, int scaledWidth, int scaledHeight,
                                       int x, double value, double max, ResourceLocation file, int bx, int by, int color, PowersBadCompany standPowers) {
        renderNumberHUD(context, client, scaledWidth, scaledHeight, x, value, max, file, bx, by, color);

        int k = scaledWidth/2 - 32;
        int l = scaledHeight - 80;

        if (standPowers.killedPlanes > 0) {
            context.blit(StandIcons.JOJO_ICONS_3, k, l, 198, 2, 14, 9);
            context.blit(StandIcons.JOJO_ICONS_3, k+15, l-2, 214, 0, 3, 11);

            int perc = Math.round(standPowers.getPercRegenPlane() * 11);
            context.blit(StandIcons.JOJO_ICONS_3, k+15, l-2 + (11-perc), 217, 11-perc, 3, perc);
        }
        if (standPowers.killedTanks > 0) {
            context.blit(StandIcons.JOJO_ICONS_3, k + 20, l, 198, 11, 14, 9);
            context.blit(StandIcons.JOJO_ICONS_3, k+15+ 20, l-2, 214, 0, 3, 11);

            int perc = Math.round(standPowers.getPercRegenTank() * 11);
            context.blit(StandIcons.JOJO_ICONS_3, k+15+ 20, l-2 + (11-perc), 217, 11-perc, 3, perc);
        }
        if (standPowers.killedInfantryMen > 0) {
            context.blit(StandIcons.JOJO_ICONS_3, k + 40, l, 198, 20, 14, 9);
            context.blit(StandIcons.JOJO_ICONS_3, k+15+ 40, l-2, 214, 0, 3, 11);

            int perc = Math.round(standPowers.getPercRegenInfantry() * 11);
            context.blit(StandIcons.JOJO_ICONS_3, k+15+ 40, l-2 + (11-perc), 217, 11-perc, 3, perc);
        }


    }

    // basic function which displays a xp bar with a min and a max, feel free to change around if needed
    // bar is the y function of
    public static void renderNumberHUD(GuiGraphics context, Minecraft client, int scaledWidth, int scaledHeight,
                                       int x, double value, double max, ResourceLocation file, int bx, int by, int color) {
        int l;
        int k;
        int v;
        value = Math.min(value, max);

        int blt = (int) Math.floor(((double) 182 / max)*(value));
        l = scaledHeight - 32 + 3;
        context.blit(file, x, l, bx, by, 182, 5);
        if (blt > 0) {
            context.blit(file, x, l, bx, by+5, blt, 5);
        }

        int u = 183;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;

        int y = color;
        Font renderer = client.font;
        String $$6 = (int)value + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);
    }

    public static void renderDistanceHUDPiloting(GuiGraphics context, Minecraft client, Player playerEntity,
                                                 int scaledWidth, int scaledHeight, int ticks, int x, LivingEntity stand) {
        int l;
        int k;
        int v;
        StandUser standUser = ((StandUser)playerEntity);
        StandPowers powers = standUser.roundabout$getStandPowers();
        int mode = powers.getPilotMode();
        int maxDistance = powers.getMaxPilotRange();
        int distance = 1;
        if (mode == 1){
            distance = (int) stand.position().distanceTo(playerEntity.position());
        } else if (mode == 2){
            distance = (int) MainUtil.cheapDistanceTo2(stand.getX(),stand.getZ(),playerEntity.getX(),playerEntity.getZ());
        }
        int blt = (int) Math.floor(((double) 182 /maxDistance)*(distance));
        l = scaledHeight - 32 + 3;
        context.blit(StandIcons.JOJO_ICONS, x, l, 0, 131, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 136, blt, 5);
        }

        int u = 183;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;

        int y = 16173823;
        Font renderer = client.font;
        String $$6 = distance + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);
    }
    public static void renderDistanceHUDPilotingCube(GuiGraphics context, Player playerEntity,
                                                 int scaledWidth, int scaledHeight, int x, LivingEntity stand) {
        // Silver Chariot uses a cubical range instead of a rectangular range
        Minecraft client = Minecraft.getInstance();
        int l;
        int k;
        int v;
        StandUser standUser = ((StandUser)playerEntity);
        StandPowers powers = standUser.roundabout$getStandPowers();
        int mode = powers.getPilotMode();
        int maxDistance = powers.getMaxPilotRange();
        int distance = 1;
        if (mode == 1){
            distance = (int) stand.position().distanceTo(playerEntity.position());
        } else if (mode == 2){
            // distance = (int) MainUtil.cheapDistanceTo2(stand.getX(),stand.getZ(),playerEntity.getX(),playerEntity.getZ());
            distance = (int) MainUtil.cheapDistanceTo3d(stand.getX(),stand.getY(),stand.getZ(),playerEntity.getX(),playerEntity.getY(),playerEntity.getZ());
        }
        if (distance > maxDistance) {
            distance = maxDistance;
        }
        int blt = (int) Math.floor(((double) 182 /maxDistance)*(distance));
        l = scaledHeight - 32 + 3;
        context.blit(StandIcons.JOJO_ICONS, x, l, 0, 131, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 136, blt, 5);
        }

        int u = 183;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;

        int y = 16173823;
        Font renderer = client.font;
        String $$6 = distance + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);
    }
    //like pilot hud, except for the dive/submerge move for diver down.
    public static void renderDistanceHUDDive(GuiGraphics context, Minecraft client, Player playerEntity,
                                             int scaledWidth, int scaledHeight, int x, PowersDiverDown pdd) {
        Entity target = pdd.submergedTarget;
        if (target == null) return;

        int maxDistance = pdd.getMaxPilotRange();
        int distance = (int) Math.round(target.position().distanceTo(playerEntity.position()));

        int blt = (int) Math.floor(((double) 182 / maxDistance) * distance);
        int l = scaledHeight - 32 + 3;

        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 86, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 76, Math.min(blt, 182), 5);
        }

        int y = 0x55FFFF;
        Font renderer = client.font;
        String text = String.valueOf(distance);
        int textX = (scaledWidth - renderer.width(text)) / 2;
        int textY = scaledHeight - 31 - 4;

        context.drawString(renderer, text, textX + 1, textY, 0, false);
        context.drawString(renderer, text, textX - 1, textY, 0, false);
        context.drawString(renderer, text, textX, textY + 1, 0, false);
        context.drawString(renderer, text, textX, textY - 1, 0, false);
        context.drawString(renderer, text, textX, textY, y, false);
    }
    public static void renderEpitaph(GuiGraphics context, Player playerEntity,
                                         int scaledWidth, int scaledHeight, int x, PowersKingCrimson pkc) {
        Minecraft client = Minecraft.getInstance();
        int l;
        float maxDistance = pkc.getEpitphDuration();
        float distance =  Math.max(maxDistance - pkc.getTicksIntoEpitaph(), 0);
        int maxDistance2 = ((int) (distance/20)) + 1;

        int blt =  (int) Math.floor(((double) 182 / maxDistance) * (distance));
        l = scaledHeight - 32 + 3;
        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 97, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 102, blt, 5);
        }

        int y = 16173823;
        Font renderer = client.font;
        String $$6 = maxDistance2 + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);
    }
    public static void renderTimeErase(GuiGraphics context, Player playerEntity,
                                     int scaledWidth, int scaledHeight, int x, PowersKingCrimson pkc) {
        Minecraft client = Minecraft.getInstance();
        int l;
        float maxDistance = pkc.timeEraseMaxTicks();
        float distance =  Math.max(pkc.ticksOfEraseLeft, 0);
        int maxDistance2 = ((int) (distance/20)) + 1;

        int blt =  (int) Math.floor( ((double) 182 / maxDistance) * (distance));
        l = scaledHeight - 32 + 3;

        int i = 97;
        if (pkc.isBeyondRange()){
            i = 107;
        }
        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, i, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, i+5, blt, 5);
        }

        int y = 16173823;
        Font renderer = client.font;
        String $$6 = maxDistance2 + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);
    }
    public static void renderCKBDistance(GuiGraphics context, Player playerEntity,
                                                 int scaledWidth, int scaledHeight, int x, int targ) {
        Minecraft client = Minecraft.getInstance();
        int l;
        float maxDistance = 20;
        float distance = maxDistance;
        int distance2 = (int) maxDistance;
        Entity getNermie = playerEntity.level().getEntity(targ);
        if (getNermie instanceof LivingEntity lv) {
            distance = (float) lv.position().distanceTo(playerEntity.position());
            distance = Math.min(distance,maxDistance);
            distance2 = (int) distance;
        }


            int blt =  (int) Math.floor(((double) 182 / maxDistance) * (distance));
            l = scaledHeight - 32 + 3;
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 131, 182, 5);
            if (blt > 0) {
                context.blit(StandIcons.JOJO_ICONS, x, l, 0, 136, blt, 5);
            }


            int y = 16173823;
            Font renderer = client.font;
            String $$6 = distance2 + "";
            int $$7 = (scaledWidth - renderer.width($$6)) / 2;
            int $$8 = scaledHeight - 31 - 4;
            context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
            context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
            context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
            context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
            context.drawString(renderer, $$6, $$7, $$8, y, false);
    }
    public static void renderGuardHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                      int scaledWidth, int scaledHeight, int ticks, int x,
                                      float flashAlpha, float otherFlashAlpha, boolean removeThing) {
        int l;
        int k;
        int v;
        l = scaledHeight - 32 + 3;
        StandUser standUser = ((StandUser) playerEntity);
        if (standUser.roundabout$getGuardBroken() || !standUser.roundabout$shieldNotDisabled()){
            v = 10;
        } else {
            v = 0;
        }

        float maxP = standUser.roundabout$getMaxGuardPoints();
        float gP = standUser.roundabout$getGuardPoints();
        if (gP > maxP){
            gP = maxP;
        }
        k = (int) Math.floor((182/maxP)*gP);
        context.blit(StandIcons.JOJO_ICONS, x, l, 0, v, 182, 5);
        if (k > 0) {
           context.blit(StandIcons.JOJO_ICONS, x, l, 0, v+5, k, 5);
        }

        int u = 183;
        k = scaledWidth/2 - 5;
        l = scaledHeight - 31 - 5;
        if (!removeThing) {
            context.blit(StandIcons.JOJO_ICONS, k, l, u, v, 9, 9);
        }
    }

    public static void renderPossessionHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                      int scaledWidth, int scaledHeight, int x) {
        int l = scaledHeight - 32 + 3;
        AnubisPossessorEntity poss = (AnubisPossessorEntity) ((StandUser)playerEntity).roundabout$getPossessor();
        if (poss != null && poss.getTarget() != null) {
            int k = (int) ((182.0F / poss.getTarget().getMaxHealth()) * poss.getTarget().getHealth()) ;

            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 161, 182, 5);

            if (k > 0) {
                context.blit(StandIcons.JOJO_ICONS, x, l, 0, 166, k, 5);
            }

            int iconX = scaledWidth / 2 - 5;
            int iconY = scaledHeight - 32 - 4;

            context.blit(StandIcons.JOJO_ICONS, iconX, iconY, 182, 161, 11, 9);
        }
    }
    public static void renderRecordingHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                           int scaledWidth, int scaledHeight, int x) {
        int l = scaledHeight - 32 + 3;
        StandUser SU = (StandUser) playerEntity;
        StandPowers p = SU.roundabout$getStandPowers();
        PowersAnubis PA = (PowersAnubis) p;
        int max = PA.maxPlayTime;
        int inc = PA.playTime;

        if (SU.roundabout$getUniqueStandModeToggle()) {
            AnubisMemory memory = PA.getUsedMemory();
            if (memory != null) {

                int sTime = memory.getFirstTime();
                int eTime = memory.getLastTime();



                int time = PA.getMaxPlayTime()-PA.playTime-sTime;
                int maxTime = eTime-sTime;

                inc = maxTime-time;
                max = maxTime;

            }
        }

        int k = (int) (((float) 182 ) *  ((float) inc/ max) );

        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 30, 182, 5);

        if (k > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 35, k, 5);
        }

        int iconX = scaledWidth / 2 - 5;
        int iconY = scaledHeight - 32 - 4;

        context.blit(StandIcons.JOJO_ICONS_2, iconX, iconY, 182, 29, 11, 10);
    }
    public static void renderTuskHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                     int scaledWidth, int scaledHeight, int x, Font font) {

    }

    public static void renderTSHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                      int scaledWidth, int scaledHeight, int ticks, int x,
                                      float flashAlpha, float otherFlashAlpha, boolean isTSEntity, Font font) {
        int l;
        int k;
        int v;
        l = scaledHeight - 32 + 3;
        int z;
        int y;
        StandUser standUser = ((StandUser) playerEntity);
        if (isTSEntity || standUser.roundabout$getStandPowers().getIsTsCharging()){
            v = 50;
            k = (int) Math.floor((182 /((double) standUser.roundabout$getStandPowers().getMaxChargeTSTime() /20))*((double) standUser.roundabout$getStandPowers().getChargedTSTicks() /20));
            z =  (int) Math.min((Math.floor(((double) standUser.roundabout$getStandPowers().getChargedTSTicks()+19)/20)),((double) standUser.roundabout$getStandPowers().getMaxChargeTSTime() /20));
            y = 7654088;
        } else {
            v = 60;
            y = 7836819;
            TimeStopInstance tsi = ((TimeStop)playerEntity.level()).getTimeStopperInstanceClient(playerEntity.position());
            if (tsi != null) {
                k = (int) Math.floor((182 /((double) tsi.maxDuration /20))*((double) tsi.duration /20));
                z =  (int) Math.min((Math.floor(((double) tsi.duration+19)/20)),((double) tsi.maxDuration /20));

            } else {
                k = 0;
                z = 0;
            }
        }
        context.blit(StandIcons.JOJO_ICONS, x, l, 0, v, 182, 5);
        if (k > 0) {
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, v+5, k, 5);
        }

        String $$6 = z + "";
        int $$7 = (scaledWidth - font.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(font, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(font, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(font, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(font, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(font, $$6, $$7, $$8, y, false);
    }

    public static void renderGroundDiveHud(GuiGraphics context, Player playerEntity,
                                     int scaledWidth, int scaledHeight, int x, PowersDiverDown pdido) {
        //note: diver down is called dido instead of DD because dragon's dream exists
        Minecraft client = Minecraft.getInstance();
        int l;
        //note: why didn't hydra rename distance? is he stupid? (don't tell him i put this here)
        //maximum time in ticks
        float maxTime = pdido.MAX_DIVE_TICKS;
        //time in ticks
        float time =  Math.max(pdido.diveTicksLeft, 0);
        //time in seconds
        int time2 = ((int) (time/20)) + 1;

        int blt =  (int) Math.floor( ((double) 182 / maxTime) * (time));
        l = scaledHeight - 32 + 3;

        //86 and 76 are the light green thing, fitting for DD's color scheme.
        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 86, 182, 5);
        if (blt > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 76, blt, 5);
        }

        //light green text
        int y = 0x55FFFF;
        Font renderer = client.font;
        String $$6 = time2 + "";
        int $$7 = (scaledWidth - renderer.width($$6)) / 2;
        int $$8 = scaledHeight - 31 - 4;
        context.drawString(renderer, $$6, $$7 + 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7 - 1, $$8, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 + 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8 - 1, 0, false);
        context.drawString(renderer, $$6, $$7, $$8, y, false);
    }

    public static void renderClashHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                      int scaledWidth, int scaledHeight, int ticks, int x,
                                      float flashAlpha, float otherFlashAlpha, float c) {

        int d = (int) (c * 183.0f);


        int e = scaledHeight - 32 + 3;
        StandUser standUser = ((StandUser) playerEntity);
        context.blit(StandIcons.JOJO_ICONS, x, e, 0, 20, 182, 5);
        if (d > 0) {
            context.blit(StandIcons.JOJO_ICONS, x, e, 0, 25, d, 5);
        }

        int f = scaledWidth / 2 - 5;
        int g = scaledHeight - 31 - 5;
        context.blit(StandIcons.JOJO_ICONS, f, g, 183, 20, 9, 9);

        LivingEntity clashOp = (((StandUser) client.player).roundabout$getStandPowers().getClashOp());
        if (clashOp != null) {
            int i = context.guiWidth();
            int j = 12;
            int k = i / 2 - 91;
            int l = j;

            context.blit(StandIcons.JOJO_ICONS, k, l, 0, 40, 182, 5);
            float q = (((StandUser) client.player).roundabout$getStandPowers().getClashOpProgress());
            int r = (int) (q * 183.0f);
            context.blit(StandIcons.JOJO_ICONS, k, l, 0, 45, r, 5);

            Component text = clashOp.getDisplayName();
            int m = client.font.width(text);
            int n = i / 2 - m / 2;
            int o = l - 9;
            context.drawString(client.font, text, n, o, 0xFFFFFF);

            context.blit(StandIcons.JOJO_ICONS, f, l+5, 183, 20, 9, 9);
        }
    }

    public static void renderInfiniteSpinHUD(GuiGraphics context, int scaledWidth, int scaledHeight, int x, AbilityScapeBasis basis) {
        int l = scaledHeight - 32 + 3;
        int k = (int) (180.0F * ((float)basis.getInfiniteSpin()/basis.getMaxInfiniteSpin()) );


        int tickcount = basis.getSelf().tickCount;
        int stage = 0;
        if (basis.isInfiniteSpinning()) {
            stage = (tickcount / 2) % 6 * 6;
        }

        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 135, 182, 5);
        if (k > 0) {
            final int spacing = 6;
            int n = 1;
            for(int i=0;i<k/spacing;i++) {
                context.blit(StandIcons.JOJO_ICONS_2, x+n, l+1, 1 + stage , 140, 6, 3);
                n += spacing;
            }
            int remainder = k % spacing;
            if (remainder != 0) {
                context.blit(StandIcons.JOJO_ICONS_2, x+n, l+1, 1 + stage, 140,remainder,3);
            }
        }
    }


    public static void renderHeatHud(GuiGraphics context, Minecraft client, Player playerEntity,
                                  int scaledWidth, int scaledHeight, int ticks, int x,
                                  float flashAlpha, float otherFlashAlpha, float c) {

        int l;
        int k;
        l = scaledHeight - 32 + 3;

        x-=7;
        l+=8;
        StandUser standUser = ((StandUser) playerEntity);
        if (HeatUtil.isCold(playerEntity) || HeatUtil.isHot(playerEntity)) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 217, 51, 7, 20);
            if (HeatUtil.isCold(playerEntity)) {
                int heat = Mth.clamp(HeatUtil.getHeat(playerEntity) * -1, 0, 100);
                k = Math.min((int) Math.floor(((float)19 / 100F) * (float) heat), 19);
                context.blit(StandIcons.JOJO_ICONS_2, x, l+(20-k), 205, 52+(19-k), 7, k);
            } else if (HeatUtil.isHot(playerEntity)) {
                int heat = Mth.clamp(HeatUtil.getHeat(playerEntity), 0, 100);
                k = Math.min((int) Math.floor(((float)19 / 100F) * (float) heat), 19);
                context.blit(StandIcons.JOJO_ICONS_2, x, l+(20-k), 211, 52+(19-k), 7, k);
            }
        }
    }

    public static void renderSelfCarryHoverHud(GuiGraphics context, Player playerEntity,
                                               int scaledWidth, int scaledHeight, int x, PowersSilverChariot PSC) {
        if (PSC.getActivePower() == PowersSilverChariot.SILVER_CHARIOT_SELF_GRAB) {
            Minecraft client = Minecraft.getInstance();
            int l;
            int k;
            int v;
            StandUser standUser = ((StandUser)playerEntity);

            int hoverCharge = PSC.mountEntity.getHoverTicks();
            int maxHoverCharge = PSC.mountEntity.getMaxHoverTicks();

            if (hoverCharge > maxHoverCharge) {
                hoverCharge = maxHoverCharge;
            }
            int blt = (int) Math.floor(((double) 182 /maxHoverCharge)*(hoverCharge));
            l = scaledHeight - 32 + 3;
            context.blit(StandIcons.JOJO_ICONS, x, l, 0, 131, 182, 5);
            if (blt > 0) {
                context.blit(StandIcons.JOJO_ICONS, x, l, 0, 136, blt, 5);
            }
        }
    }
}
