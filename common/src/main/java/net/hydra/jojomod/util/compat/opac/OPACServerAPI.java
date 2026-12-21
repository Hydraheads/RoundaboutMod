package net.hydra.jojomod.util.compat.opac;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import xaero.pac.common.server.api.OpenPACServerAPI;
import xaero.pac.common.server.claims.protection.api.IChunkProtectionAPI;

import javax.annotation.Nonnull;

public class OPACServerAPI {
    /**
     * Okay so, NEVER, I say, NEVER call direct stuff in here unless you put inside ModsAccess.isLoaded(MODS.OPAC) if statement.
     * which we already have the ClaimsCheck for that.
     */

    private static OpenPACServerAPI OpacServer = null;
    private static IChunkProtectionAPI chunkProtectionAPI = null;

    private static OpenPACServerAPI getOpacServer(ServerLevel level) {
        if (OpacServer == null) {
            OpacServer = OpenPACServerAPI.get(level.getServer());
        }
        return OpacServer;
    }

    private static IChunkProtectionAPI getChunkProtectionAPI(ServerLevel level) {
        if (chunkProtectionAPI == null) {
            chunkProtectionAPI = getOpacServer(level).getChunkProtection();
        }
        return chunkProtectionAPI;
    }

    public static boolean canBreakBlock(
            @Nonnull ServerLevel level, Entity ent, InteractionHand hand, ItemStack heldItem,
            BlockPos pos, Direction direction
    ) {
        /*return !getOpacServer(level).getChunkProtection().onBlockInteraction(
                ent, hand, heldItem, level, pos, direction, true, false, false
        );*/
        return !getChunkProtectionAPI(level).onBlockInteraction(
                ent, hand, heldItem, level, pos, direction, true, false, false
        );
    }


}
