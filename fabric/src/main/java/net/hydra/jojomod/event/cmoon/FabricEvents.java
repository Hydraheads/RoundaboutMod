package net.hydra.jojomod.event.cmoon;

import net.fabricmc.fabric.api.event.player.*;
import net.minecraft.world.*;

public final class FabricEvents {
    public static void init() {
        UseItemCallback.EVENT.register((player, level, hand) -> WorldHooks.blocked(player, player.getItemInHand(hand))
                ? InteractionResultHolder.fail(player.getItemInHand(hand))
                : InteractionResultHolder.pass(player.getItemInHand(hand)));
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> WorldHooks.blocked(player, player.getItemInHand(hand))
                ? InteractionResult.FAIL : InteractionResult.PASS);
        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) ->
                WorldHooks.blocked(player, player.getItemInHand(hand)) ? InteractionResult.FAIL : InteractionResult.PASS);
        AttackEntityCallback.EVENT.register((player, level, hand, entity, hit) ->
                WorldHooks.vanillaAttack(player, entity)
                ? InteractionResult.FAIL : InteractionResult.PASS);
    }
}
