package net.hydra.jojomod.util.compat.opac;

import net.hydra.jojomod.util.compat.MODS;
import net.hydra.jojomod.util.compat.ModsAccess;
import net.hydra.jojomod.util.compat.opac.server.OPACServerAPI;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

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
        //return !ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims;
    }

    public static boolean canBreakBlock(
             Entity ent, InteractionHand hand, ItemStack heldItem,
            BlockPos pos, Direction direction
    ) {
        if (ent.level() instanceof ServerLevel SL) {
            return canBreakBlock(SL, ent, hand, heldItem, pos, direction);
        }

        return true;
    }

    public static boolean canBreakBlock(
            @Nonnull ServerLevel level, Entity ent,
            BlockPos pos
    ) {
        return canBreakBlock(level, ent, null, ItemStack.EMPTY, pos, null);
    }

    public static boolean canBreakBlock(Entity ent,  BlockPos pos) {
        if (ent.level() instanceof ServerLevel SL) {
            return canBreakBlock(SL, ent, pos);
        }
        return true;
    }

    public static boolean canInteractBlock(
            @Nonnull ServerLevel level, Entity ent, InteractionHand hand, ItemStack heldItem,
            BlockPos pos, Direction direction
    ) {
        if (ModsAccess.isLoaded(MODS.OPAC)) {
            return OPACServerAPI.canInteractBlock(level, ent, hand, heldItem, pos, direction);
        }

        return true;
        //return !ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims;
    }

    /**
     * I believe that most stands and systems aren't related to items interactions
     * if the move involves item usage, should probably use the other variant which specifies Items and Hand
     * since OPAC has configs for item usages in claims
     */

    public static boolean canInteractBlock(
            @Nonnull ServerLevel level, Entity ent,
            BlockPos pos
    ) {
        return canInteractBlock(level, ent, null, ItemStack.EMPTY, pos, null);
    }

    public static boolean canInteractBlock(Entity ent, BlockPos pos){
        if (ent.level() instanceof ServerLevel SL) {
            return canInteractBlock(SL, ent, pos);
        }

        return true;
    }

    public static boolean canPlaceBlock(
            @Nonnull ServerLevel level, Entity ent, BlockPos pos, @Nullable BlockState state
    ) {
        if (ModsAccess.isLoaded(MODS.OPAC)) {
            return OPACServerAPI.canPlaceBlock(level, ent, pos, state);
        }

        return true;
    }

    public static boolean canPlaceBlock(Entity ent, BlockPos pos, @Nullable BlockState state){
        if (ent.level() instanceof ServerLevel SL) {
            return canPlaceBlock(SL, ent, pos, state);
        }

        return true;
    }

    public static boolean canPlaceBlock(Entity ent, BlockPos pos){
        return canPlaceBlock(ent, pos, null);
    }

    /*
     * in case where the block state or if the possibility of the placement of specific blocks
     * doesn't really matter in your case for some reason
     */

    public static boolean canPlaceBlock(@Nonnull ServerLevel level, Entity ent, BlockPos pos) {
        return canPlaceBlock(level, ent, pos, null);
    }

    public static boolean canAttackEntity(@Nonnull ServerLevel level, Entity attacker, Entity projectile, Entity target) {
        if (ModsAccess.isLoaded(MODS.OPAC)) {
            // Item and hand doesn't really matter for this.
            return OPACServerAPI.canInteractWithEntity(level, attacker, projectile, target, null, ItemStack.EMPTY, true, false);
        }
        return true;
        //return !ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims;
    }

    public static boolean canAttackEntity(@Nonnull ServerLevel level, Entity attacker, Entity target) {
        return canAttackEntity(level, attacker, attacker, target);
    }

    /// for non-offensive interactions, cant think of a good example :P
    public static boolean canInteractEntity(
            @Nonnull ServerLevel level, Entity attacker, Entity projectile, Entity target,
            InteractionHand hand, ItemStack heldItem
    ) {

        if (ModsAccess.isLoaded(MODS.OPAC)) {
            // Item and hand doesn't really matter for this.
            return OPACServerAPI.canInteractWithEntity(level, attacker, projectile, target, hand, heldItem, false, false);
        }
        return true;
        //return !ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims;
    }

    public static boolean canInteractEntity(
            @Nonnull ServerLevel level, Entity attacker, Entity projectile, Entity target
    ){
        return canInteractEntity(level, attacker, projectile, target, null, ItemStack.EMPTY);
    }
    public static boolean canInteractEntity(
            @Nonnull ServerLevel level, Entity attacker, Entity target
    ){
        return canInteractEntity(level, attacker, attacker, target, null, ItemStack.EMPTY);
    }

    public static boolean canPickUpItem(@Nonnull ServerLevel level, Entity ent, ItemEntity item) {
        if (ModsAccess.isLoaded(MODS.OPAC)) { return OPACServerAPI.canPickUpItem(level, ent, item); }

        return true;
        //return !ClientNetworking.getAppropriateConfig().griefSettings.doExtraGriefChecksForClaims;
    }
}
