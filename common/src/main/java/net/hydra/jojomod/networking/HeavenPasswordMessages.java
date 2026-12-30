package net.hydra.jojomod.networking;

import net.hydra.jojomod.block.CursedSaplingBlock;
import net.hydra.jojomod.block.CursedSaplingBlockEntity;
import net.hydra.jojomod.client.gui.HeavenPasswordScreen;
import net.hydra.jojomod.event.powers.heaven.HeavenCutsceneState;
import net.hydra.jojomod.event.powers.heaven.HeavenPassword;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.networking.message.api.ModMessageEvents;
import net.zetalasis.networking.message.impl.IMessageEvent;

import java.util.UUID;

public final class HeavenPasswordMessages implements IMessageEvent {
    private static final String OPEN = "heaven_password_open";
    private static final String UNLOCK = "heaven_password_unlock";
    private static final String RESULT = "heaven_password_result";
    private static final String LYRIC = "heaven_fusion_lyric";
    public static final int ACCEPTED = 0;
    public static final int WRONG_PASSWORD = 1;
    public static final int INVENTORY_FULL = 2;
    public static final int UNAVAILABLE = 3;

    public static void open(ServerPlayer player, CursedSaplingBlockEntity sapling) {
        ModMessageEvents.sendToPlayer(player, OPEN, sapling.getBlockPos(), sapling.unlockId());
    }

    public static void unlock(BlockPos pos, UUID id, String password) {
        ModMessageEvents.sendToServer(UNLOCK, pos, id, password);
    }

    public static void showLyric(ServerPlayer player, String lyric) {
        ModMessageEvents.sendToPlayer(player, LYRIC, lyric);
    }

    @Override
    public void INVOKE(String message, ServerPlayer sender, Object... arguments) {
        if (sender == null) {
            Minecraft minecraft = Minecraft.getInstance();
            if (OPEN.equals(message) && arguments.length == 2 && arguments[0] instanceof BlockPos pos
                    && arguments[1] instanceof UUID id) {
                minecraft.execute(() -> HeavenPasswordScreen.open(pos, id));
            } else if (RESULT.equals(message) && arguments.length == 2 && arguments[0] instanceof UUID id
                    && arguments[1] instanceof Integer result) {
                minecraft.execute(() -> HeavenPasswordScreen.receive(id, result));
            } else if (LYRIC.equals(message) && arguments.length == 1 && arguments[0] instanceof String lyric) {
                minecraft.execute(() -> {
                    if (minecraft.player instanceof HeavenCutsceneState state) {
                        state.roundabout$setFusionLyric(lyric);
                    }
                });
            }
        } else if (UNLOCK.equals(message) && arguments.length == 3 && arguments[0] instanceof BlockPos pos
                && arguments[1] instanceof UUID id && arguments[2] instanceof String password) {
            int result = collect(sender, pos, id, password);
            ModMessageEvents.sendToPlayer(sender, RESULT, id, result);
        }
    }

    private static int collect(ServerPlayer player, BlockPos pos, UUID id, String password) {
        var level = player.serverLevel();
        if (!player.isAlive() || player.isSpectator() || HeavenPlan.locksInput(player)
                || !player.position().closerThan(Vec3.atCenterOf(pos), 8) || !level.isLoaded(pos)
                || !(level.getBlockEntity(pos) instanceof CursedSaplingBlockEntity sapling)
                || !sapling.isMature() || !sapling.unlockId().equals(id)) {
            return UNAVAILABLE;
        }
        if (!HeavenPassword.matches(sapling.passwordLock(), password)) {
            return WRONG_PASSWORD;
        }
        return switch (CursedSaplingBlock.harvest(player, sapling, password)) {
            case HARVESTED -> ACCEPTED;
            case INVENTORY_FULL -> INVENTORY_FULL;
            case UNAVAILABLE -> UNAVAILABLE;
        };
    }
}
