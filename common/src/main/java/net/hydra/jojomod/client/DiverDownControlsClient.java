package net.hydra.jojomod.client;

import net.hydra.jojomod.sound.ModSounds;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;

public final class DiverDownControlsClient {
    private static CameraType previousCameraType = null;
    private static boolean cameraActive = false;
    private static boolean isChestScreenCurrentlyOpen = false;
    private static boolean chestScreenWasOpen = false;
    private static DiverDownGroundDiveSound diveSoundInstance = null;

    private DiverDownControlsClient() {
    }

    //save the current camera of the user
    public static void enter(Entity stand) {
        if (stand == null) return;
        Minecraft mc = Minecraft.getInstance();

        if (net.hydra.jojomod.util.config.ConfigManager.getClientConfig().diverDownSettings.forceThirdPersonInGroundDive) {
            previousCameraType = mc.options.getCameraType();
            mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
        } else {
            previousCameraType = null;
        }

        if (mc.player != null && mc.getCameraEntity() != mc.player) {
            mc.setCameraEntity(mc.player);
        }

        ClientUtil.setCameraEntity(stand);
        cameraActive = true;

        if (diveSoundInstance == null || diveSoundInstance.isStopped()) {
            diveSoundInstance = new DiverDownGroundDiveSound(
                    ModSounds.DIVER_DOWN_BUBBLING_EVENT,
                    SoundSource.PLAYERS,
                    0.85F, // volume
                    1.0F,  // pitch
                    stand
            );
            mc.getSoundManager().play(diveSoundInstance);
        }
    }

    // restore the previous camera state
    public static void exit() {
        ClientUtil.setCameraEntity(null);
        Minecraft mc = Minecraft.getInstance();

        if (mc.player != null) {
            mc.setCameraEntity(mc.player);
        }

        cameraActive = false;
        isChestScreenCurrentlyOpen = false;

        if (diveSoundInstance != null) {
            Minecraft.getInstance().getSoundManager().stop(diveSoundInstance);
            diveSoundInstance = null;
        }

        if (previousCameraType != null) {
            mc.options.setCameraType(previousCameraType);
            previousCameraType = null;
        }
    }

    // failsafe just in case
    public static void clear() {
        exit();
    }

    // checks for containers that are currently open
    public static boolean isScreenOpen() {
        return Minecraft.getInstance().screen != null;
    }

    // plays the chest/barrel closing sound
    public static void handleChestAudio(boolean isBarrel, BlockPos chestPos) {
        Minecraft mc = Minecraft.getInstance();
        boolean isContainerOpen = mc.screen instanceof ContainerScreen;

        if (isContainerOpen) {
            isChestScreenCurrentlyOpen = true;
        } else if (isChestScreenCurrentlyOpen) {
            isChestScreenCurrentlyOpen = false;
            if (mc.player != null && mc.level != null) {
                boolean outsideVanillaRange = true;
                if (chestPos != null) {
                    double soundX = chestPos.getX() + 0.5;
                    double soundY = chestPos.getY() + 0.5;
                    double soundZ = chestPos.getZ() + 0.5;

                    BlockState state = mc.level.getBlockState(chestPos);
                    if (state.getBlock() instanceof ChestBlock && state.getValue(ChestBlock.TYPE) != ChestType.SINGLE) {
                        Direction connectedDir = ChestBlock.getConnectedDirection(state);
                        soundX += connectedDir.getStepX() * 0.5;
                        soundZ += connectedDir.getStepZ() * 0.5;
                    }

                    outsideVanillaRange = mc.player.distanceToSqr(soundX, soundY, soundZ) > 64.0;
                }

                if (outsideVanillaRange) {
                    SoundEvent closeSound = isBarrel ? SoundEvents.BARREL_CLOSE : SoundEvents.CHEST_CLOSE;
                    mc.player.playSound(closeSound, 0.5F, mc.level.random.nextFloat() * 0.1F + 0.9F);
                }
            }
        }
    }

    public static boolean isDiving() {
        if (!cameraActive) {
            return false;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || !mc.player.isAlive()) {
            exit();
            return false;
        }
        if (((net.hydra.jojomod.event.powers.StandUser) mc.player).roundabout$getStandPowers() instanceof net.hydra.jojomod.stand.powers.PowersDiverDown diverPowers) {
            if (!diverPowers.isPiloting()) {
                exit();
                return false;
            }
            return true;
        }
        exit();
        return false;
    }
}