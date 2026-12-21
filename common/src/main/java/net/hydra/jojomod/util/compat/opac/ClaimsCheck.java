package net.hydra.jojomod.util.compat.opac;

import net.hydra.jojomod.util.compat.MODS;
import net.hydra.jojomod.util.compat.ModsAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;

public class ClaimsCheck {

    /**
     *   Use this to make stands compatible with OPAC, is still WIP and only has block breaking interactions
     *  I would appreciate anyone who wants to help to implement the rest of stuff here.
     *   You can find the javadoc of OPAC here:
     *   "https://thexaero.github.io/open-parties-and-claims/javadoc/xaero/pac/common/server/claims/protection/api/IChunkProtectionAPI.html"
     */

    public static boolean canBreakBlock(
            @Nonnull ServerLevel level, Entity ent, InteractionHand hand, ItemStack heldItem,
            BlockPos pos, Direction direction
    ) {
        if (ModsAccess.isLoaded(MODS.OPAC)) {
            return OPACServerAPI.canBreakBlock(level, ent, hand, heldItem, pos, direction);
        }

        return true;
    }

    public static boolean canBreakBlock(
            @Nonnull ServerLevel level, Entity ent,
            BlockPos pos
    ) {
        return canBreakBlock(level, ent, null, ItemStack.EMPTY, pos, null);
    }

}
