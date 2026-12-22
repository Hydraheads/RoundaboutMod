package net.hydra.jojomod.util;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.event.ModGamerules;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.util.compat.opac.ClaimsCheck;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class PermissionsUtil {
    /** stand, assuming we will get a grief settings for fates or others powers **/
    public static boolean getIsGamemodeApproriateForGriefStands(Entity Li) {
        if (Li != null && !Li.level().isClientSide()) {
            if ((!(Li instanceof Player) || (((ServerPlayer) Li).gameMode.getGameModeForPlayer() != GameType.SPECTATOR
                    && ((ServerPlayer) Li).gameMode.getGameModeForPlayer() != GameType.ADVENTURE))
                    && Li.level().getGameRules().getBoolean(ModGamerules.ROUNDABOUT_STAND_GRIEFING)) {
                if (PowerTypes.isExistentiallyElsewhere(Li) && !PowerTypes.canInteractInExistence(Li)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static boolean canBreakBlockStand(Entity ent, BlockPos pos) {
        return getIsGamemodeApproriateForGriefStands(ent) && (ent.level() instanceof ServerLevel SL && ClaimsCheck.canBreakBlock(SL, ent, pos));
    }

    public static boolean canPlaceBlockStand(Entity ent, BlockPos pos) {
        return canPlaceBlockStand(ent, pos, null);
    }

    public static boolean canPlaceBlockStand(Entity ent, BlockPos pos, @Nullable BlockState state) {
        if (ent != null && !ent.level().isClientSide()) {

            if (!ClaimsCheck.canPlaceBlock((ServerLevel) ent.level(), ent, pos, state)) { return false; }

            BlockState postate = ent.level().getBlockState(pos);

            return postate.isAir() || (postate.canBeReplaced() && getIsGamemodeApproriateForGriefStands(ent)/* && (!posstate.liquid() || liquid)*/
                    &&
                    !((ent instanceof Player PL &&
                            (PL.blockActionRestricted(ent.level(), pos,
                                    ((ServerPlayer) ent).gameMode.getGameModeForPlayer())))
                            ||
                            (ent instanceof Player && !ent.level().mayInteract(((Player) ent), pos))));
        }

        return false;
    }

    /*
        TODO: implement redstone grief gamerule check?
     */
    public static boolean canInteractBlockStand(Entity ent, BlockPos pos) {
        if (ent.level().isClientSide) {
            Roundabout.LOGGER.warn("'canInteractBlockStand' should be only called on server side!");
            return false;
        }
        return ClaimsCheck.canInteractBlock((ServerLevel) ent.level(), ent, pos);
    }
}
