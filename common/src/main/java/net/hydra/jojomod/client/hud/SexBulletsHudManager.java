package net.hydra.jojomod.client.hud;

import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.event.powers.CooldownInstance;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.stand.powers.PowersSexPistols;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public class SexBulletsHudManager {
    public static void render(GuiGraphics context, Player playerEntity,
                              int scaledWidth, int scaledHeight, int x, PowersSexPistols powers) {
        renderExpBarr(context, playerEntity, scaledWidth, scaledHeight, x, powers);
        // TODO: render the bullets
    }


    private static final float barrLength = 180 / 6F;

    public static void renderExpBarr(GuiGraphics context, Player playerEntity,
                                         int scaledWidth, int scaledHeight, int x, PowersSexPistols powers) {
        int l = scaledHeight - 32 + 3;

        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 169, 182, 5);
        /*if (blt2 > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 169, blt2, 5);
        }*/

        int deltaX = (x + 182) - (int)barrLength;

        for (CooldownInstance cd : powers.bulletCooldowns) {
            context.blit(StandIcons.JOJO_ICONS_2,deltaX,l,0,164,(int)barrLength,5);
            int size = (int) (barrLength*cd.time/cd.maxTime);
            context.blit(StandIcons.JOJO_ICONS_2,deltaX,l,0,169,((int)barrLength)-size,5);
            deltaX -= (int)barrLength;
        }


    }
}
