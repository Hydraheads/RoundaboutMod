package net.hydra.jojomod.util;

import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.networking.ClientToServerPackets;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.networking.message.api.ModMessageEvents;
import org.joml.Vector3f;

/**it is okay to have client only classes here
 *  This is where we send packets from the client to the server :O
 *  See other class, ClientToServerPackets
 *  */
public class C2SPacketUtil {
    /**sending packets to the server*/
    public static void tryPowerPacket(byte packet){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryPower.value,
                packet
        );
    }

    public static void tryIntPowerPacket(byte packet, int integer){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryIntPower.value,
                packet,
                integer
        );
    }

    public static void intToServerPacket(byte packet, int integer){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.IntToServer.value,
                packet,
                integer
        );
    }

    public static void floatToServerPacket(byte packet, float ft){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.FloatToServer.value,
                packet,
                ft
        );
    }

    public static void byteToServerPacket(byte packet, byte value){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.ByteToServer.value,
                packet,
                value
        );
    }

    public static void warHammerPacket(Vec3 vec, BlockPos pos, int entity){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.WarHammer.value,
                new Vector3f((float) vec.x, (float) vec.y, (float) vec.z),
                pos,
                entity
        );
    }


    public static void d4cTaskDefine(BlockPos start, BlockPos end, byte taskNo){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.D4CTaskDefine.value,
                start,
                end,
                taskNo
        );
    }
    public static void d4cTaskDefine2(byte taskNo){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.D4CTaskDefine2.value,
                taskNo
        );
    }

    public static void tryTripleIntPacket(byte packet, int in1, int in2, int in3){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryTripleIntPower.value,
                packet,
                in1,
                in2,
                in3
        );
    }

    public static void tryBlockPosPowerPacket(byte packet, BlockPos pos){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryBlockPosPower.value,
                packet,
                pos
        );
    }
    public static void tryBlockPosPowerPacket(byte packet, BlockPos pos, HitResult hitResult){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryHitResultPosPower.value,
                packet,
                pos,
                hitResult
        );
    }
    public static void tryPosPowerPacket(byte packet, Vec3 pos){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryPosPower.value,
                packet,
                pos.toVector3f()
        );
    }

    public static void tryPowerPacketF(byte packet){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryPowerF.value,
                packet
        );
    }

    public static void tryIntPowerPacketF(byte packet, int integer){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryIntPowerF.value,
                packet,
                integer
        );
    }

    public static void tryTripleIntPacketF(byte packet, int in1, int in2, int in3){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryTripleIntPowerF.value,
                packet,
                in1,
                in2,
                in3
        );
    }

    public static void tryBlockPosPowerFPacket(byte packet, BlockPos pos){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryBlockPosPowerF.value,
                packet,
                pos
        );
    }
    public static void tryBlockPosPowerFPacket(byte packet, BlockPos pos, HitResult hitResult){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryHitResultPosPowerF.value,
                packet,
                pos,
                hitResult
        );
    }
    public static void tryPosPowerFPacket(byte packet, Vec3 pos){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryPosPowerF.value,
                packet,
                pos.toVector3f()
        );
    }


    public static void tryPowerPacketP(byte packet){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryPowerP.value,
                packet
        );
    }

    public static void tryIntPowerPacketP(byte packet, int integer){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryIntPowerP.value,
                packet,
                integer
        );
    }

    public static void tryTripleIntPacketP(byte packet, int in1, int in2, int in3){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryTripleIntPowerP.value,
                packet,
                in1,
                in2,
                in3
        );
    }

    public static void tryBlockPosPowerPPacket(byte packet, BlockPos pos){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryBlockPosPowerP.value,
                packet,
                pos
        );
    }
    public static void tryBlockPosPowerPPacket(byte packet, BlockPos pos, HitResult hitResult){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryHitResultPosPowerP.value,
                packet,
                pos,
                hitResult
        );
    }
    public static void tryPosPowerPPacket(byte packet, Vec3 pos){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TryPosPowerP.value,
                packet,
                pos.toVector3f()
        );
    }


    public static void trySingleBytePacket(byte packet){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.SingleByteToServer.value,
                packet
        );
    }

    public static void sendControlDataPacket(boolean isBackingUp,
                                             boolean isMovingForward,
                                             boolean isSneaking,
                                             boolean isJumping,
                                             Vec3 delta,
                                             boolean isSprinting,
                                             boolean runaway
                                             ){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.ControlDataKC.value,
                isBackingUp,
                isMovingForward,
                isSneaking,
                isJumping,
                new Vector3f((float) delta.x, (float) delta.y, (float) delta.z),
                isSprinting,
                runaway
        );
    }
    public static void timeStopHoveringPacket(boolean hover){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.TimeStopHovering.value,
                hover
        );
    }
    public static void glaiveHitPacket(int entityId, ItemStack glaiveStack){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.GlaiveHit.value,
                entityId,
                glaiveStack
        );
    }
    public static void standSummonPacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.StandSummon.value
        );
    }
    public static void requestZombieFish(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.RequestZombieFish.value
        );
    }

    public static void updatePilot(LivingEntity pilotStand){
        Vec3 velocity = pilotStand.getDeltaMovement();
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.UpdatePilot.value,
                (float)pilotStand.getX(),
                (float)pilotStand.getY(),
                (float)pilotStand.getZ(),
                (float)pilotStand.getYRot(),
                (float)pilotStand.getXRot(),
                pilotStand.getId(),
                (float)velocity.x,
                (float)velocity.y,
                (float)velocity.z
        );
    }

    public static void moveSyncPacket(byte forward, byte sideways){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.MoveSync.value,
                forward,
                sideways
        );
    }
    public static void standPunchPacket(int targetID, byte activePowerPhase){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.StandPunch.value,
                targetID,
                activePowerPhase
        );
    }
    public static void switchZombieTacticPacket(int targetID, byte tactic){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.ZombieMinionTactic.value,
                targetID,
                tactic
        );
    }
    public static void standBarrageHitPacket(int targetID, int attackTimeDuring){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.StandBarrageHit.value,
                targetID,
                attackTimeDuring
        );
    }
    public static void powersBarrageHitPacket(int targetID, int attackTimeDuring){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.PowersBarrageHit.value,
                targetID,
                attackTimeDuring
        );
    }
    /**During a clash, updates the progress of your clash bar in real time.*/
    public static void barrageClashUpdatePacket(float clashProgress, boolean clashDone){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.BarrageClashUpdate.value,
                clashProgress,
                clashDone
        );
    }

    /**The client asks the server for the config essentially.*/
    public static void handshakePacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.Handshake.value
        );
    }

    /**Request a common config change*/
    public static void updateConfigPacket(String path, String value){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.UpdateConfig.value,
                path,
                value
        );
    }

    /**Request a common config reset*/
    public static void resetConfigPacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.ResetConfig.value
        );
    }

    /**The client asks the server for cooldowns essentially.*/
    public static void handshakeCooldownPacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.Handshake.value
        );
    }

    /**Sending anything in the inventory to the server*/
    public static void inventoryToServerPacket(int slotNum, ItemStack stack, byte context){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.Inventory.value,
                slotNum,
                stack,
                context
        );
    }
    /**Generic Item packet management for the server*/
    public static void itemContextToServerPacket(byte context, ItemStack stack){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.ItemContext.value,
                context,
                stack
        );
    }

    /**Release right click to stop guarding*/
    public static void hairColorUpdatePacket(float red,float green,float blue){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.HairColor.value,
                red,
                green,
                blue
        );
    }

    /**Release right click to stop guarding*/
    public static void guardCancelPacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.GuardCancel.value
        );
    }
    /**Finish Blood Suck*/
    public static void finishSuckingPacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.FinishSucking.value
        );
    }
    /**Cancel Blood Suck*/
    public static void cancelSuckingPacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.CancelSucking.value
        );
    }

    /**Release right click to stop guarding*/
    public static void handShakeCooldownPacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.HandshakeCooldowns.value
        );
    }
    public static boolean isBlocking(Player player) {
        if (player.isUsingItem() && !player.getUseItem().isEmpty()) {
            Item $$0 = player.getUseItem().getItem();
            if ($$0.getUseAnimation(player.getUseItem()) != UseAnim.BLOCK) {
                return false;
            } else {
                return $$0.getUseDuration(player.getUseItem()) - player.getUseItemRemainingTicks() >= 5;
            }
        } else {
            return false;
        }
    }
    /**Fire the gun when left-clicking*/
    public static void gunShot(){
        Player player = Minecraft.getInstance().player;
        if(player == null || player.getAttackStrengthScale(1) < 1F || (player.level().isClientSide && ClientUtil.hasAttributeSwapped(Minecraft.getInstance())) ) {
            return;
        }
        if (isBlocking(player) || ((StandUser)player).roundabout$isGuarding()){
            return;
        }
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.GunShot.value
        );
    }

    public static void gunShotBalloon(){
        Player player = Minecraft.getInstance().player;
        if(player == null || player.getAttackStrengthScale(1) < 1F || (player.level().isClientSide && ClientUtil.hasAttributeSwapped(Minecraft.getInstance())) ) {
            return;
        }
        if (isBlocking(player) || ((StandUser)player).roundabout$isGuarding()){
            return;
        }
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.GunShotBalloon.value
        );
    }

    public static void whitesnakeDisguise(String name) {
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.WhitesnakeDisguise.value,
                name
        );
    }
    public static void badCompanyFormation(String formation) {
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.BadCompanyFormation.value,
                formation
        );
    }

    public static void whitesnakeGunReload() {
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.WhitesnakeGunReload.value
        );
    }

    public static void whitesnakeMemoryDiscConversion(InteractionHand hand) {
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.WhitesnakeMemoryDiscConversion.value,
                hand == InteractionHand.OFF_HAND
        );
    }

    public static void diverDownDisguise(String name) {
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.DiverDownDisguise.value,
                name
        );
    }

    /**Request a dimension hop with d4c*/
    public static void d4cDimensionHopRegistryPacket(){
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.DimensionHopD4C.value
        );
    }

    /**Sends a gambling action to the server*/
    public static void sendGamblingActionPacket(int actionId, int extraData) {
        ModMessageEvents.sendToServer(
                ClientToServerPackets.StandPowerPackets.MESSAGES.GamblingAction.value,
                actionId,
                extraData
        );
    }

    /**reading packets from the server*/

}
