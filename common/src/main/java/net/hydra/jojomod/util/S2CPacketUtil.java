package net.hydra.jojomod.util;

import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.event.HallowedData;
import net.hydra.jojomod.event.SpinData;
import net.hydra.jojomod.event.VampireData;
import net.hydra.jojomod.networking.ServerToClientPackets;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.networking.message.api.ModMessageEvents;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

/**it is NOT okay to have client only classes here
 *  This is where we send packets from the server to the client :O
 *  See other class, ServerToClientPackets
 *   */
public class S2CPacketUtil {

    public static void synchDaze(Player player, byte time){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncDaze.value,
                    time
            );
        }
    }

    public static void knAddItemContainer(Player player, BlockPos pos, BlockPos pos2) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.KnAddItemContainer.value,
                    pos,
                    pos2 == null ? pos : pos2);
        }
    }

    public static void knRemoveItemContainer(Player player, BlockPos pos) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.KnRemoveItemContainer.value,
                    pos);
        }
    }

    public static void heelExtend(Player player, int entid){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.HeelExtend.value,
                    entid
            );
        }
    }
    public static void refreshCooldowns(Player player){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.RefreshAllCooldowns.value
            );
        }
    }

    public static void beamVampireData(Player player){
        if (player instanceof ServerPlayer SP) {
            VampireData data = ((IPlayerEntity)player).rdbt$getVampireData();
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.UpdateVampireData.value,
                    data.vampireLevel,
                    data.bloodExp,
                    data.animalExp,
                    data.monsterEXP,
                    data.npcExp,
                    data.timeSinceAnimal,
                    data.timeSinceMonster,
                    data.timeSinceNpc,

                    data.strengthLevel,
                    data.dexterityLevel,
                    data.resilienceLevel,

                    data.hypnotismLevel,
                    data.superHearingLevel,
                    data.bloodSpeedLevel,

                    data.graftingLevel,
                    data.fleshBudLevel,
                    data.daggerSplatterLevel,

                    data.jumpLevel,
                    data.ripperEyesLevel,
                    data.freezeLevel
            );
        }
    }
    public static void beamVampireData2(Player player){
        if (player instanceof ServerPlayer SP) {
            VampireData data = ((IPlayerEntity)player).rdbt$getVampireData();
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.UpdateVampireData2.value,
                    data.vampireLevel,
                    data.bloodExp,
                    data.animalExp,
                    data.monsterEXP,
                    data.npcExp,
                    data.timeSinceAnimal,
                    data.timeSinceMonster,
                    data.timeSinceNpc
            );
        }
    }

    public static void beamVampireTimings(Player player){
        if (player instanceof ServerPlayer SP) {
            VampireData data = ((IPlayerEntity)player).rdbt$getVampireData();
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.UpdateVampireData3.value,
                    data.timeSinceAnimal,
                    data.timeSinceMonster,
                    data.timeSinceNpc
            );
        }
    }
    public static void synchGuard(Player player, float guardPoints, boolean guardBroken){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncGuard.value,
                    guardPoints,
                    guardBroken
            );
        }
    }

    public static void syncWhitesnakeDiscState(Player player, byte type, boolean present,
                                                int sealTicks, int sealMaxTicks) {
        if (player instanceof ServerPlayer serverPlayer) {
            ModMessageEvents.sendToPlayer(serverPlayer,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncWhitesnakeDisc.value,
                    type,
                    present,
                    sealTicks,
                    sealMaxTicks
            );
        }
    }
    public static void sendMusicDiscPacket(Player player, int entId, String soundId) {
        if (player instanceof ServerPlayer serverPlayer) {
            ModMessageEvents.sendToPlayer(serverPlayer,
                    ServerToClientPackets.S2CPackets.MESSAGES.MusicDisc.value, entId, soundId);
        }
    }

    public static void updateBarrageClashS2C(Player player, int id, float clashProgress){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.UpdateBarrageClash.value,
                    id,
                    clashProgress
            );
        }
    }
    public static void updateZombieFish(Player player, int amt){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.ZombieFish.value,
                    amt
            );
        }
    }
    public static void affirmCooldownsS2C(Player player){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.AffirmAllCooldowns.value
            );
        }
    }

    public static void sendConfigPacket(Player player){
        if (player instanceof ServerPlayer SP) {
            // Minecraft has this 30k character limit for messages, and since the advanced config is so large it needs to be broken down to fit that limit
            // That's what this for loop is for.
            String configJson = ConfigManager.serializeConfig();
            String advancedJson = ConfigManager.serializeAdvancedConfig();
            int chunkSize = 30000;
            int advChunks = (advancedJson.length() + chunkSize - 1) / chunkSize;
            Object[] args = new Object[2 + advChunks];
            args[0] = configJson;
            args[1] = MainUtil.canEditCommonConfig(SP);
            for (int i = 0; i < advChunks; i++) {
                int start = i * chunkSize;
                int end = Math.min(start + chunkSize, advancedJson.length());
                args[2 + i] = advancedJson.substring(start, end);
            }
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SendConfig.value,
                    args
            );
        }
    }
    public static void sendPlaySoundPacket(Player player, int entID, byte soundID){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.PlaySound.value,
                    entID,
                    soundID
            );
        }
    }
    public static void sendCancelSoundPacket(Player player, int entID, byte soundID){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.StopSound.value,
                    entID,
                    soundID
            );
        }
    }
    public static void sendBlipPacket(Player player, byte activePower, int data, Vector3f blip){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.Blip.value,
                    data,
                    activePower,
                    blip
            );
        }
    }
    public static void sendBlip2Packet(Player player, byte activePower, int data, Vector3f blip){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.Blip2.value,
                    data,
                    activePower,
                    blip
            );
        }
    }
    public static void sendCooldownSyncPacket(Player player, byte moveOnCooldown, int cooldown){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncCooldown.value,
                    moveOnCooldown,
                    cooldown
            );
        }
    }
    public static void sendMaxCooldownSyncPacket(Player player, byte moveOnCooldown, int cooldown, int maxCooldown){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncCooldownMax.value,
                    moveOnCooldown,
                    cooldown,
                    maxCooldown
            );
        }
    }
    public static void sendActivePowerPacket(Player player, byte activePower){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncActivePower.value,
                    activePower
            );
        }
    }
    public static void sendActivePowerFatePacket(Player player, byte activePower){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncActivePowerFate.value,
                    activePower
            );
        }
    }
    public static void sendActivePowerPowersPacket(Player player, byte activePower){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncActivePowerPowers.value,
                    activePower
            );
        }
    }

    public static void sendPowerInventorySettings(Player player, int anchorPlace, float distanceOut, float idleOpacity,
                                                  float combatOpacity, float enemyOpacity, int anchorPlaceAttack){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncPowerInventory.value,
                    anchorPlace,
                    distanceOut,
                    idleOpacity,
                    combatOpacity,
                    enemyOpacity,
                    anchorPlaceAttack
            );
        }
    }
    public static void sendIntPowerDataPacket(Player player, byte activePower, int data){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.IntPowerData.value,
                    activePower,
                    data
            );
        }
    }
    public static void sendGenericIntToClientPacket(Player player, byte context, int data){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.IntToClient.value,
                    context,
                    data
            );
        }
    }

    public static void sendGenericIntIntToClientPacket(Player player, byte context, int data1, int data){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.DoubleIntToClient.value,
                    context,
                    data1,
                    data
            );
        }
    }
    public static void sendSimpleByteToClientPacket(Player player, byte context){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SimpleByteToClient.value,
                    context
            );
        }
    }
    public static void sendByteBundleToClientPacket(Player player, byte context, byte data1, byte data2){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.ByteBundleToClient.value,
                    context,
                    data1,
                    data2
            );
        }
    }
    public static void addTSEntity(Player player, int entityID, double x, double y, double z, double range,
                                   int duration, int maxDuration){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.AddTSEntity.value,
                    entityID,
                    x,
                    y,
                    z,
                    range,
                    duration,
                    maxDuration
            );
        }
    }
    public static void removeTSEntity(Player player, int entityID){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.RemoveTSEntity.value,
                    entityID
            );
        }
    }
    /// For made in heaven
    public static void addTAEntity(Player player, int entityID, double x, double y, double z, double range,
                                   int type){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.AddTAEntity.value,
                    entityID,
                    x,
                    y,
                    z,
                    range,
                    type
            );
        }
    }
    public static void removeTAEntity(Player player, int entityID){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.RemoveTAEntity.value,
                    entityID
            );
        }
    }

    public static void addPCEntity(Player player, int entityID, double x, double y, double z, double range,
                                   byte context){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.AddPCEntity.value,
                    entityID,
                    x,
                    y,
                    z,
                    range,
                    context
            );
        }
    }
    public static void removePCEntity(Player player, int entityID){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.RemovePCEntity.value,
                    entityID
            );
        }
    }
    public static void resumeTileEntityTSPacket(Player player, Vec3i vec3i){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.ResumeTileEntityTS.value,
                    vec3i.getX(),
                    vec3i.getY(),
                    vec3i.getZ()
            );
        }
    }
    public static void ejectParallelRunningPacket(Player player){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.EjectPRunning.value
            );
        }
    }
    public static void creamUpdateTimer(Player player, int time){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.CreamUpdateTimer.value,
                    time
            );
        }
    }
    public static void vampireMessage(Player player){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.VampireMessage.value
            );
        }
    }
    public static void gunRecoil(Player player, String string){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.GunRecoil.value, string
            );
        }
    }
    public static void bulletLandingSound(Player player, byte bulletType){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.BulletLandingSound.value, bulletType
            );
        }
    }
    public static void creamUpdateTransformTimer(Player player, int time){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.CreamUpdateTransformTimer.value,
                    time
            );
        }
    }
    public static void creamUpdateTransformDirection(Player player, int transformDirectionValue){
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.CreamUpdateTransformDirection.value,
                    transformDirectionValue
            );
        }
    }

    public static void syncPossessorTarget(Player player, int target) {
        if (player instanceof ServerPlayer) {
            ModMessageEvents.sendToAll(
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncPossessor.value,
                    player.getId(),
                    target
            );
        }
    }

    public static void shatterIce(int entityId) {
            ModMessageEvents.sendToAll(
                    ServerToClientPackets.S2CPackets.MESSAGES.ShatterIce.value,
                    entityId
            );
    }

    public static void addEpitaph(Player player, int id, Vec3 vec3, float xrot, float yrot) {
        if(player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.AddEpitaph.value,
                    id, vec3.x, vec3.y, vec3.z, xrot, yrot
            );
        }
    }
    public static void clearEpitaph(Player player) {
        if(player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.ClearEpitaph.value
            );
        }
    }
    public static void sendSafeSound(Player player, double a, double b, double c,
                                     String string, String string2, float x, float y) {
        if(player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SendSafeSound.value,
                    a,b,c,string,string2,x,y
            );
        }
    }
    public static void sendSafeSound(Player player, String string, String string2, float x, float y, Entity entity) {
        if(player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SendSafeSound2.value,
                    string,string2,x,y,entity.getId()
            );
        }
    }
    public static void sendSafeParticles(Player player, String string, double x, double y, double z,
                                         int count, double a, double b, double c, double d) {
        if(player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SendSafeParticle.value,
                    string,x,y,z,count,a,b,c,d
            );
        }
    }

    public static void sync_allies(Player player,String allies) {
        if(player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncAllies.value,
                    allies
            );
        }
    }

    public static void sync_palm_read(Player player, String data){
        if (player instanceof ServerPlayer SP){
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncPalmRead.value,
                    data
            );
        }
    }

    public static void sync_mold_range( float range, int entity) {
        ModMessageEvents.sendToAll(
                ServerToClientPackets.S2CPackets.MESSAGES.SyncMoldRange.value,
                range,entity
        );
    }

    public static void sync_GD_arms(int User, int offhandentity, int mainhandentity, int hasoffhand, int hasmainhand, int seperatedLegsEntity, int legTicks) {
        ModMessageEvents.sendToAll(
                ServerToClientPackets.S2CPackets.MESSAGES.SyncGdArms.value, User, offhandentity,mainhandentity, hasoffhand, hasmainhand, seperatedLegsEntity, legTicks
        );
    }

    public static void sync_mold_duration( int dur, int entity) {
            ModMessageEvents.sendToAll(
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncMoldDuration.value,
                    dur,entity
            );

    }
    public static void syncPurpleHazePods(Player player, byte pods) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(
                    SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncPurpleHazePods.value,
                    pods
            );
        }
    }

    public static void syncGamblingState(Player player, int tension, int lastSpillage, int lastQuality, boolean isHostTurn, boolean gameOver) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncGamblingState.value,
                    tension, lastSpillage, lastQuality, isHostTurn, gameOver
            );
        }
    }
    public static void syncKqInflaton(Player player, int targetID, int inflate) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.SyncKqInflaton.value,
                    targetID, inflate
            );
        }
    }
    public static void sendStartRTZPacket(Player player, Vec3 startPos, Vec3 endPos,
                                          float startYaw, float startPitch, float endYaw, float endPitch) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.StartRTZ.value,
                    startPos.x, startPos.y, startPos.z,
                    endPos.x, endPos.y, endPos.z,
                    startYaw, startPitch, endYaw, endPitch
            );
        }
    }
    public static void syncOzonBabyPhantom(Player player, BlockPos pos) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(
                    SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.OzonBabyPhantom.value,
                    pos != null,
                    pos != null ? pos : BlockPos.ZERO
            );
        }
    }
    public static void beamSpinData(Player player) {
        if (player instanceof ServerPlayer SP) {
            SpinData data = ((IPlayerEntity) player).rdbt$getSpinData();
            List<String> itemIds = new ArrayList<>();
            for (ResourceLocation id : data.thrownUniqueItems) {
                if (id != null) {
                    itemIds.add(id.toString());
                }
            }
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.UpdateSpinData.value,
                    data.spinLearningStage,
                    data.uniqueItemsThrown,
                    data.uniqueItemsNeeded,
                    data.doctorExp,
                    data.doctorLevel,
                    data.technicianEXP,
                    data.technicianLevel,
                    data.knightExp,
                    data.knightLevel,
                    String.join(",", itemIds),
                    data.activePath
            );
        }
    }
    public static void beamHallowedData(Player player) {
        if (player instanceof ServerPlayer SP) {
            HallowedData data = ((IPlayerEntity) player).rdbt$getHallowedData();
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.UpdateHallowedData.value,
                    data.corpsePartsMask
            );
        }
    }
    public static void createDynamicWorld(Player player,ResourceLocation rl, int integ, CompoundTag nbt) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.CreateDynamicWorld.value,
                    rl,
                    integ,
                    nbt
            );
        }
    }
    public static void deleteDynamicWorld(Player player, ResourceLocation rec) {
        if (player instanceof ServerPlayer SP) {
            ModMessageEvents.sendToPlayer(SP,
                    ServerToClientPackets.S2CPackets.MESSAGES.DeleteDynamicWorld.value,
                    rec
            );
        }
    }
}
