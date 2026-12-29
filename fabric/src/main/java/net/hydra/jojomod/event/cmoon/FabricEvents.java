package net.hydra.jojomod.event.cmoon;

import net.fabricmc.fabric.api.entity.event.v1.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.event.player.*;
import net.fabricmc.fabric.api.networking.v1.*;
import net.hydra.jojomod.util.cmoon.HeldItemLock;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class FabricEvents {
    public static final WorldHooks HOOKS = new WorldHooks();

    public static boolean blocked(Player player, ItemStack stack) {
        return HeldItemLock.blocked(player, stack) || HOOKS.interact(player);
    }

    public static void init() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> HOOKS.join(entity, false));
        ServerEntityEvents.ENTITY_UNLOAD.register((entity, level) -> HOOKS.leave(entity, false));
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> HOOKS.logout(handler.player));
        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register(
                (player, origin, destination) -> HOOKS.dimension(player));
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> HOOKS.death(entity));
        ServerLifecycleEvents.SERVER_STOPPING.register(HOOKS::stop);
        UseItemCallback.EVENT.register((player, level, hand) -> blocked(player, player.getItemInHand(hand))
                ? InteractionResultHolder.fail(player.getItemInHand(hand))
                : InteractionResultHolder.pass(player.getItemInHand(hand)));
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> blocked(player, player.getItemInHand(hand))
                ? InteractionResult.FAIL : InteractionResult.PASS);
        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) ->
                blocked(player, player.getItemInHand(hand)) ? InteractionResult.FAIL : InteractionResult.PASS);
        AttackEntityCallback.EVENT.register((player, level, hand, entity, hit) ->
                blocked(player, player.getItemInHand(hand)) || HOOKS.vanillaAttack(player, entity)
                ? InteractionResult.FAIL : InteractionResult.PASS);
    }
}
