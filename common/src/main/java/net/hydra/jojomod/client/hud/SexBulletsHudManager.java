package net.hydra.jojomod.client.hud;

import net.hydra.jojomod.client.StandIcons;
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


    public static void renderExpBarr(GuiGraphics context, Player playerEntity,
                                         int scaledWidth, int scaledHeight, int x, PowersSexPistols powers) {

        int l;
        int k;
        l = scaledHeight - 32 + 3;

        int amount = Mth.clamp(powers.bulletsLeft, 0, 6);
        //int blt2 = 182 - (int) Math.floor(((double) 182 / st) * (sc));
        int blt2 = (int) Math.floor(((double) 182 / 6) * (amount));
        if (amount == 6) {
            blt2 = 182;
        }

        context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 164, 182, 5);
        if (blt2 > 0) {
            context.blit(StandIcons.JOJO_ICONS_2, x, l, 0, 169, blt2, 5);
        }

    }
}
