package net.hydra.jojomod.networking;

import net.hydra.jojomod.client.gui.HeavenAscentScreen;
import net.hydra.jojomod.event.powers.heaven.HeavenAscent.Choice;
import net.hydra.jojomod.event.powers.heaven.HeavenCutsceneState;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerPlayer;
import net.zetalasis.networking.message.api.ModMessageEvents;
import net.zetalasis.networking.message.impl.IMessageEvent;

import java.util.UUID;

public final class HeavenAscentMessages implements IMessageEvent {
    private static final String OPEN = "heaven_ascent_open";
    private static final String CHOOSE = "heaven_ascent_choose";

    public static void open(ServerPlayer player, UUID choiceId) {
        ModMessageEvents.sendToPlayer(player, OPEN, choiceId);
    }

    public static void choose(UUID choiceId, Choice choice) {
        ModMessageEvents.sendToServer(CHOOSE, choiceId, choice == Choice.DECLINE);
    }

    @Override
    public void INVOKE(String message, ServerPlayer sender, Object... arguments) {
        if (sender == null && OPEN.equals(message) && arguments.length == 1 && arguments[0] instanceof UUID choiceId) {
            Minecraft minecraft = Minecraft.getInstance();
            minecraft.execute(() -> HeavenAscentScreen.open(minecraft, choiceId));
        } else if (sender != null && CHOOSE.equals(message) && arguments.length == 2
                && arguments[0] instanceof UUID choiceId && arguments[1] instanceof Boolean decline) {
            ((HeavenCutsceneState) sender).roundabout$chooseHeaven(choiceId, decline ? Choice.DECLINE : Choice.ASCEND);
        }
    }
}
