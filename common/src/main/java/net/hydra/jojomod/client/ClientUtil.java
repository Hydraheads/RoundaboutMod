package net.hydra.jojomod.client;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.block.GamblingTableBlockEntity;
import net.hydra.jojomod.client.gui.*;
import net.hydra.jojomod.client.gui.config.ConfigScreen;
import net.hydra.jojomod.client.gui.diverdown.*;
import net.hydra.jojomod.client.models.layers.anubis.AnubisLayer;
import net.hydra.jojomod.client.models.visages.parts.FirstPersonArmsModel;
import net.hydra.jojomod.client.models.visages.parts.FirstPersonArmsSlimModel;
import net.hydra.jojomod.dynamic_dimensions.impl.RegistryUtil;
import net.hydra.jojomod.entity.BlockWallEntity;
import net.hydra.jojomod.entity.KingCrimsonProjectionEntity;
import net.hydra.jojomod.entity.TickableSoundInstances.RoadRollerAmbientSound;
import net.hydra.jojomod.entity.TickableSoundInstances.RoadRollerExplosionSound;
import net.hydra.jojomod.entity.TickableSoundInstances.RoadRollerMixingSound;
import net.hydra.jojomod.entity.TimeSkipSnapshot;
import net.hydra.jojomod.entity.badCompanyTroops.BCTroop;
import net.hydra.jojomod.entity.pathfinding.AnubisPossessorEntity;
import net.hydra.jojomod.entity.projectile.*;
import net.hydra.jojomod.entity.stand.BlackSabbathEntity;
import net.hydra.jojomod.entity.stand.FollowingStandEntity;
import net.hydra.jojomod.entity.stand.SilverChariotEntity;
import net.hydra.jojomod.entity.substand.LifeTrackerEntity;
import net.hydra.jojomod.entity.substand.MoldSporesEntity;
import net.hydra.jojomod.entity.substand.SeperatedArmEntity;
import net.hydra.jojomod.entity.substand.SeperatedLegsEntity;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.event.*;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.visagedata.VisageData;
import net.hydra.jojomod.fates.FatePowers;
import net.hydra.jojomod.fates.powers.VampireFate;
import net.hydra.jojomod.fates.powers.VampiricFate;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.entity.TickableSoundInstances.BowlerHatFlyingSound;
import net.hydra.jojomod.menu.GamblingTableMenu;
import net.hydra.jojomod.menu.gambling_games.CoinDropGame;
import net.hydra.jojomod.powers.GeneralPowers;
import net.hydra.jojomod.powers.power_types.PunchingGeneralPowers;
import net.hydra.jojomod.powers.power_types.SpinGeneralPowers;
import net.hydra.jojomod.powers.power_types.VampireGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.presets.TWAndSPSharedPowers;
import net.hydra.jojomod.util.HeatUtil;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.sounds.EntityBoundSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.hydra.jojomod.networking.ServerToClientPackets;
import net.hydra.jojomod.stand.powers.*;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.minecraft.client.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.Connection;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.*;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.StandUserClient;
import net.hydra.jojomod.event.powers.TimeStop;
import net.hydra.jojomod.event.powers.whitesnake.disc.WhitesnakeDiscUtil;
import net.hydra.jojomod.util.config.ClientConfig;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.networking.packet.api.IClientNetworking;
import net.zetalasis.networking.packet.api.args.s2c.PacketArgsS2C;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.*;



public class ClientUtil {


    public static boolean inPowerInventory = false;
    public static Matrix4f savedPose;
    public static int checkthis = 0;
    public static int checkthisdat = 0;
    public static int renderBloodTicks = 0;
    public static boolean skipInterpolation = false;
    public int carryingTime = 0;

    /**Fallback in case the client exits the range and can't be fed the packet anymore.
     * Not a perfect solution but it should help.*/
    public static int skipInterpolationFixAccidentTicks = -1;

    public static int clientTicker;
    public static int timeSkipTicker = -1;
    public static int bitesTheDustTicker = -1;
    public static int getClientTicker(){
        return clientTicker;
    }
    public static int skinTicker = 10;
    public static byte lastSkin = 0;
    public static boolean leftADimension = false;
    public static int leftDimTicks = 0;

    public static boolean isUsingTimeErase = false;
    public static void tickClientUtilStuff(){
        clientTicker++;
        OzonBabyPhantom.tick();
        if (skinTicker < 10){
            skinTicker++;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null){
            if (((StandUser)player).roundabout$isClashing()){
                C2SPacketUtil.trySingleBytePacket(PacketDataIndex.ARE_WE_CLASHIIIING_ARE_WE_THERE_YET);
            }
            if (!canRenderWorldMerge()){
                D4CTickStart = player.tickCount;
            } else {
                leftADimension = true;
                leftDimTicks = 0;
            }

            if (!(leftADimension && !canRenderWorldMerge())){
                D4CTickStart2 = player.tickCount;
            } else {
                leftDimTicks++;
                if (leftDimTicks > 40){
                    leftADimension = false;
                    leftDimTicks = 0;
                }
            }

            skinTicker(lastSkin,((StandUser)player).roundabout$getStandSkin());
            PlayerTickStart = player.tickCount;
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingCrimson PKC){
                if (PKC.isUsingTimeErase()){
                    if (clientTicker % 2 == 0) {
                        ClientEffectUtil.spawnTerrainFragment(player);
                    }
                    isUsingTimeErase = true;
                    if (TimeErase < fadeTime){
                        TimeErase++;
                    }
                } else {
                    isUsingTimeErase = false;
                    if (TimeErase > -1){
                        TimeErase--;
                    }
                }
            } else {
                isUsingTimeErase = false;
                if (TimeErase > -1){
                    TimeErase--;
                }
            }
        }
        ClientEffectUtil.updateTerrainFragments();
        ClientEffectUtil.updateLingeringTrails();
        if (bitesTheDustTicker > -1){
            bitesTheDustTicker++;
            if (bitesTheDustTicker > 8){
                bitesTheDustTicker = -1;
            }
        }

        if (timeSkipTicker > -1){
            timeSkipTicker++;
            if (timeSkipTicker > 9){
                timeSkipTicker = -1;
            }
        }

        if (heldSwap > 0){
            heldSwap--;
        }
        if (renderBloodTicks > 0){
            renderBloodTicks--;
        }
        /**
         Minecraft mc = Minecraft.getInstance();
         if (mc!= null && mc.player != null) {
         markBlockAsInvisible(mc.player.getOnPos());
         markBlockAsInvisible(mc.player.getOnPos().below());
         }
         **/
        if (ClientUtil.popSounds != null){
            ClientUtil.popSounds.popSounds();
            ClientUtil.popSounds = null;
        }


        Player pl = getPlayer();
        if (pl != null){
            IPlayerEntity ipe = ((IPlayerEntity) pl);
            int cont = ipe.roundabout$getControlling();
            if (cont > 0){
                Entity zentity = pl.level().getEntity(cont);
                if (zentity == null ||
                        !zentity.level().dimension().equals(pl.level().dimension())
                        || zentity.isRemoved() || !zentity.isAlive()){
                    ipe.roundabout$setIsControlling(0);
                    C2SPacketUtil.intToServerPacket(PacketDataIndex.INT_UPDATE_PILOT,0);
                    ClientUtil.setCameraEntity(null);
                }
            }
            if (rtzTicks > -1) {
                if (pl instanceof LocalPlayer lp && !rtzSkyboxOnlyUser) {
                    applyRTZClientDrag(lp, 0.0F);
                    if (rtzTicks >= 6) {
                        Vec3 currentPos = lp.position();
                        if (lastRTZAfterimagePos == null || currentPos.distanceToSqr(lastRTZAfterimagePos) >= 1.5D) {
                            rtzAfterimages.add(new RTZAfterimage(lp, 24));
                            lastRTZAfterimagePos = currentPos;
                        }
                    }
                }
                rtzTicks++;
                if (rtzTicks >= RTZ_DURATION) {
                    if (pl instanceof LocalPlayer lp && rtzEndPos != null) {
                        lp.setPos(rtzEndPos.x, rtzEndPos.y, rtzEndPos.z);
                        lp.xo = rtzEndPos.x;
                        lp.yo = rtzEndPos.y;
                        lp.zo = rtzEndPos.z;
                        lp.setYRot(rtzEndYaw);
                        lp.setXRot(rtzEndPitch);
                        lp.yRotO = rtzEndYaw;
                        lp.xRotO = rtzEndPitch;
                        lp.setDeltaMovement(Vec3.ZERO);
                        lp.noPhysics = false;
                    }
                    rtzTicks = -1;
                    rtzSkyboxOnlyUser = false;
                    rtzStartPos = null;
                    rtzEndPos = null;
                    lastRTZAfterimagePos = null;
                    rtzBlockFragments.clear();
                }
            }

            if (!rtzAfterimages.isEmpty()) {
                Iterator<RTZAfterimage> it = rtzAfterimages.iterator();
                while (it.hasNext()) {
                    RTZAfterimage img = it.next();
                    img.age++;
                    if (img.age >= img.maxAge) {
                        it.remove();
                    }
                }
            }
        }

        if (roadRollerPickingRRE != null) {
            if (!roadRollerPickingRRE.isAlive() && roadRollerPickingRRE.isRemoved()) {
                roadRollerPickingRRE = null;
            }
        }

        if (ClientUtil.isInCinderellaMobUI > -1){
            if (!ClientUtil.hasCinderellaShopUI()){
                C2SPacketUtil.intToServerPacket(PacketDataIndex.INT_RELLA_CANCEL,ClientUtil.isInCinderellaMobUI);
                ClientUtil.isInCinderellaMobUI = -1;
            }
        } if (ClientUtil.setScreenNull){
            ClientUtil.setScreenNull = false;
            Minecraft.getInstance().setScreen(null);
        }
        if (skipInterpolationFixAccidentTicks > -1){
            skipInterpolationFixAccidentTicks--;
        } if (skipInterpolation){
            if (skipInterpolationFixAccidentTicks <= -1){
                skipInterpolation = false;
            }
        }
    }
    public static void skinTicker(byte a, byte b){
        if (a != b){
            skinTicker = 0;
            lastSkin = b;
        }
    }


    public static final float fadeTime = 14F;

    public static boolean renderTimeErase(){
        return TimeErase > -1;
    }
    public static int renderTimeEraseTime(){
        return TimeErase;
    }
    public static void setTimeErase(int time){
        TimeErase = time;
    }
    public static void bootTimeErase(){
        if (TimeErase < 0){
            TimeErase = 0;
        }
    }
    public static void animateZombieArmsNoBob(ModelPart $$0, ModelPart $$1, boolean $$2, float $$3, float $$4) {
        float $$5 = Mth.sin($$3 * (float) Math.PI);
        float $$6 = Mth.sin((1.0F - (1.0F - $$3) * (1.0F - $$3)) * (float) Math.PI);
        $$1.zRot = 0.0F;
        $$0.zRot = 0.0F;
        $$1.yRot = -(0.1F - $$5 * 0.6F);
        $$0.yRot = 0.1F - $$5 * 0.6F;
        float $$7 = (float) -Math.PI / (2.25F);
        $$1.xRot = $$7;
        $$0.xRot = $$7;
        $$1.xRot += $$5 * 1.2F - $$6 * 0.4F;
        $$0.xRot += $$5 * 1.2F - $$6 * 0.4F;
    }

    public static Font getFont(){
        return Minecraft.getInstance().font;
    }

    public static void setCheck(){
        //Right-clicking a visage opens the power inventory (see inputevents mixin for another use case)
        KeyInputs.menuKey(Minecraft.getInstance().player, Minecraft.getInstance());
    }
    public static boolean isPlayerOrCamera(Entity ent){
        Minecraft mc = Minecraft.getInstance();
        if (!(mc.getCameraEntity() != null && ent.is(mc.getCameraEntity())) &&
                !(mc.player !=null && ent.is(mc.player))
        && !(
                ent instanceof LivingEntity LV && ((StandUser)LV).roundabout$getStandPowers().isPiloting()
                && ((StandUser)LV).roundabout$getStandPowers().getPilotingStand() != null &&
                ((StandUser)LV).roundabout$getStandPowers().getPilotingStand().getUUID() == ent.getUUID())
        ) {
            return true;
        }
        return false;
    }


    public static boolean isBlocked = false;

    public static double getCameradDistance(Entity ent){
        return Minecraft.getInstance().gameRenderer.getMainCamera().getPosition().distanceTo(ent.position());
    }

    public static boolean rendersRipperEyes(Entity ent){
        if (ent instanceof Player pl && ((IPlayerEntity)pl).roundabout$GetPos2() == PlayerPosIndex.RIPPER_EYES_ACTIVE){
            return true;
        }
        return false;
    }
    public static boolean disableBobbing(Entity ent){
        return rendersRipperEyes(ent);
    }

    public static boolean renderSkyBox(){
        return false;
    }
    public static boolean hasChangedArms(Entity ent){
        if (cancelWithSuitStand(ent)){
            return false;
        }
        if (HeatUtil.isArmsFrozen(ent)){
            return true;
        }
        return false;
    }
    public static ResourceLocation getChangedArmTexture(Entity ent){
        if (HeatUtil.isArmsFrozen(ent)){
            return StandIcons.ICICLE_LAYER;
        }
        return StandIcons.ICICLE_LAYER;
    }

    public static boolean hasChangedLegs(Entity ent){
        if (cancelWithSuitStand(ent)){
            return false;
        }
        if (HeatUtil.isLegsFrozen(ent)){
            return true;
        }
        return false;
    }
    public static ResourceLocation getChangedLegTexture(Entity ent){
        if (HeatUtil.isArmsFrozen(ent)){
            return StandIcons.ICICLE_LAYER;
        }
        return StandIcons.ICICLE_LAYER;
    }
    public static boolean hasChangedHead(Entity ent){
        if (cancelWithSuitStand(ent)){
            return false;
        }
        if (HeatUtil.isBodyFrozen(ent)){
            return true;
        }
        return false;
    }
    public static ResourceLocation getChangedHeadTexture(Entity ent){
        if (HeatUtil.isArmsFrozen(ent)){
            return StandIcons.ICICLE_LAYER;
        }
        return StandIcons.ICICLE_LAYER;
    }
    public static boolean hasChangedBody(Entity ent){
        if (cancelWithSuitStand(ent)){
            return false;
        }
        if (HeatUtil.isBodyFrozen(ent)){
            return true;
        }
        return false;
    }
    public static ResourceLocation getChangedBodyTexture(Entity ent){
        if (HeatUtil.isArmsFrozen(ent)){
            return StandIcons.ICICLE_LAYER;
        }
        return StandIcons.ICICLE_LAYER;
    }
    public static ResourceLocation getChangedBodyBreastTexture(Entity ent){
        if (HeatUtil.isArmsFrozen(ent)){
            return StandIcons.ICE_CHEST_LAYER;
        }
        return StandIcons.ICE_CHEST_LAYER;
    }
    public static boolean hideCapeAndEars(Entity ent){
        if (HeatUtil.isBodyFrozen(ent)){
            return true;
        }
        return false;
    }
    public static boolean hideArmor(Entity ent){
        if (HeatUtil.isBodyFrozen(ent) &&
                isHiddenIceEntity(ent)){
            return true;
        }
        return false;
    }
    public static boolean isHiddenIceEntity(Entity ent){
        return (ent != null && (ent instanceof Player) || (ent instanceof Mob mb
        && !mb.isBaby() && (ent.getType()==EntityType.ZOMBIE
                ||ent.getType()==EntityType.HUSK
                ||ent.getType()==EntityType.CREEPER
                ||ent.getType()==EntityType.DROWNED
                ||ent instanceof CloneEntity
                ||ent.getType()==EntityType.SKELETON)));
    }
    public static boolean hideLegs(Entity ent){
        if (HeatUtil.isLegsFrozen(ent) &&
                isHiddenIceEntity(ent)){
            return true;
        }
        return false;
    }

    public static int getFrozenLevel(){
        return frozenLevel;
    }

    public static void preRenderLifeTracker(LifeTrackerEntity ent, double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6) {
        ent.travelAheadRender($$4);
    }

    public static void preRenderFloatSabbath(BlackSabbathEntity ent, double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6) {
        float lerpYRot = (float) ((ILivingEntityAccess)ent).roundabout$getLerpYRot();
        ent.yRotO = lerpYRot;
        ent.setYRot(lerpYRot);
        ent.setYBodyRot(lerpYRot);
        ent.setYHeadRot(lerpYRot);
        LivingEntity user = ent.getUser();
        if (user != null && ((StandUser) user).roundabout$getStandPowers() instanceof PowersBlackSabbath PBS) {
                PBS.transformSabbath(ent);
        }
    }

    public static void preRenderGrabbedSoul(BlackSabbathEntity ent, StandEntity se, Entity allayVex , double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6) {
        float lerpYRot = (float) ((ILivingEntityAccess)ent).roundabout$getLerpYRot();
        ent.yRotO = lerpYRot;
        ent.setYRot(lerpYRot);
        ent.setYBodyRot(lerpYRot);
        ent.setYHeadRot(lerpYRot);
        LivingEntity user = ent.getUser();
        LivingEntity user2 = ent.getUser();
            if(se != null) {
                ent.travelAheadSoulRender($$4, se, null);
            } else {
                if(allayVex != null && (allayVex instanceof Allay || allayVex instanceof Vex)) {
                    ent.travelAheadSoulRender($$4, null, allayVex);
                }
            }
    }

    public static void preRender200BalloonGrabbedMob(Player ent, Entity allayVex , double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6) {
        float lerpYRot = (float) ((ILivingEntityAccess)ent).roundabout$getLerpYRot();
        allayVex.yRotO = lerpYRot;
        allayVex.setYRot(lerpYRot);
        allayVex.setYBodyRot(lerpYRot);
        allayVex.setYHeadRot(lerpYRot);
        if(allayVex != null && ent != null) {
            if (((StandUser) ent).roundabout$getStandPowers() instanceof Powers200Balloons PBS && PBS.getGrabbedVictim() != null && PBS.getGrabbedVictim().is(allayVex)) {
                PBS.travelAheadSGrabbedRender($$4, ent, allayVex);
            }
        }
    }

    public static void preRenderCrossfire(CrossfireHurricaneEntity ent, double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6){
            if (((TimeStop)ent.level()).inTimeStopRange(ent)){
                $$4 = 0;
            }
            LivingEntity user = ent.getStandUser();
            if (user != null && ((StandUser) user).roundabout$getStandPowers() instanceof PowersMagiciansRed PMR) {
                if (ent.getCrossNumber() > 0) {
                    if (ent.getCrossNumber() < 5) {
                        if (PMR.hurricaneSpecial == null) {
                            PMR.hurricaneSpecial = new ArrayList<>();
                        }
                        List<CrossfireHurricaneEntity> hurricaneSpecial2 = new ArrayList<>(PMR.hurricaneSpecial) {
                        };
                        if (!hurricaneSpecial2.isEmpty()) {
                            PMR.spinint = PMR.lastSpinInt + ($$4 * PMR.maxSpinint);
                            int totalnumber = hurricaneSpecial2.size();
                            double lerpX = (user.getX() * $$4) + (user.xOld * (1.0f - $$4));
                            double lerpY = (user.getY() * $$4) + (user.yOld * (1.0f - $$4));
                            double lerpZ = (user.getZ() * $$4) + (user.zOld * (1.0f - $$4));
                            PMR.transformHurricane(ent, totalnumber, lerpX,
                                    lerpY, lerpZ, ent.getRenderSize());
                        }
                    } else if (ent.getCrossNumber() == 5){

                        double lerpX = (user.getX() * $$4) + (user.xOld * (1.0f - $$4));
                        double lerpY = (user.getY() * $$4) + (user.yOld * (1.0f - $$4));
                        double lerpZ = (user.getZ() * $$4) + (user.zOld * (1.0f - $$4));
                        PMR.transformHurricane(ent, 1, lerpX,
                                lerpY, lerpZ, ent.getRenderSize());
                    } else if (ent.getCrossNumber() == 6){
                        PMR.transformGiantHurricane(ent);
                    }
                }
            }
    }

    public static void preRenderPWMeteor(PWMeteorEntity ent, double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6){
        if (((TimeStop)ent.level()).inTimeStopRange(ent)){
            $$4 = 0;
        }
        ent.transformPWMeteor(ent);
    }
    public static void preRenderPWBigMeteor(PWBigMeteorEntity ent, double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6){
        if (((TimeStop)ent.level()).inTimeStopRange(ent)){
            $$4 = 0;
        }
        ent.transformPWBigMeteor(ent);
    }


    public static void preRenderSurvivor(Entity ent, double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6) {
        float lerpYRot = (float) ((ILivingEntityAccess)ent).roundabout$getLerpYRot();
        ent.yRotO = lerpYRot;
        ent.setYRot(lerpYRot);
        ent.setYBodyRot(lerpYRot);
        ent.setYHeadRot(lerpYRot);
    }

    private static RoadRollerMixingSound roadRollerMixingSound;
    private static RoadRollerEntity roadRollerPickingRRE;

    public static void setRoadRollerPickingEntity(RoadRollerEntity RRE) {
        roadRollerPickingRRE = RRE;
    }

    public static RoadRollerEntity getRoadRollerPickingRRE() {
        return roadRollerPickingRRE;
    }

    public static void handleRoadRollerAmbientSound(Entity entity) {
        if (PowerTypes.isInADifferentExistence(entity,getPlayer())){
            return;
        }
        Minecraft.getInstance().getSoundManager().play(new RoadRollerAmbientSound(ModSounds.ROAD_ROLLER_AMBIENT_EVENT, SoundSource.PLAYERS, 1, 0, entity));
    }
    public static void handleSkatingSounds(Entity entity) {
        if (PowerTypes.isInADifferentExistence(entity,getPlayer())){
            return;
        }
        Minecraft.getInstance().getSoundManager().play(new RoadRollerAmbientSound(ModSounds.ROAD_ROLLER_AMBIENT_EVENT, SoundSource.PLAYERS, 1, 0, entity));
    }
    public static void handleTwisterSound(Entity entity) {
        if (PowerTypes.isInADifferentExistence(entity,getPlayer())){
            return;
        }
        Minecraft.getInstance().getSoundManager().play(new EntityBoundSoundInstance(ModSounds.ICY_WIND_EVENT,
                SoundSource.PLAYERS, 1, 1, entity,
                entity.level().random.nextLong()));
    }
    public static void handleWeepsSound(Entity entity) {
        if (PowerTypes.isInADifferentExistence(entity,getPlayer())){
            return;
        }
        Minecraft.getInstance().getSoundManager().play(new EntityBoundSoundInstance(ModSounds.GENTLY_WEEPS_EVENT,
                SoundSource.PLAYERS, 1, 1, entity,
                entity.level().random.nextLong()));
    }

    public static void handleRoadRollerExplosionSound(Entity entity) {
        if (PowerTypes.isInADifferentExistence(entity,getPlayer())){
            return;
        }
        Minecraft.getInstance().getSoundManager().play(new RoadRollerExplosionSound(ModSounds.ROAD_ROLLER_EXPLOSION_EVENT, SoundSource.PLAYERS, 1, 0, entity));
    }

    public static void handleRoadRollerMixingSound(Entity entity) {
        if (PowerTypes.isInADifferentExistence(entity,getPlayer())){
            return;
        }
        roadRollerMixingSound = new RoadRollerMixingSound(ModSounds.ROAD_ROLLER_MIXING_EVENT, SoundSource.PLAYERS, 1.0F, 0.0F, entity);
        Minecraft.getInstance().getSoundManager().play(roadRollerMixingSound);
    }
    public static void stopRoadRollerMixingSound(Entity entity) {
        if (PowerTypes.isInADifferentExistence(entity,getPlayer())){
            return;
        }
        if (roadRollerMixingSound != null) {
            Minecraft.getInstance().getSoundManager().stop(roadRollerMixingSound);
            roadRollerMixingSound = null;
        }
    }


    public static void preRenderCinderellaMask(CinderellaVisageDisplayEntity ent, double $$1, double $$2, double $$3, float $$4, PoseStack pose, MultiBufferSource $$6) {


        if (((TimeStop) ent.level()).inTimeStopRange(ent)) {
            $$4 = 0;
        }
        LivingEntity user = ent.getStandUser();
        if (user != null && ((StandUser) user).roundabout$getStandPowers() instanceof PowersCinderella PCR) {
            if (PCR.floatingVisages == null) {
                PCR.floatingVisages = new ArrayList<>();
            }
            List<CinderellaVisageDisplayEntity> hurricaneSpecial2 = new ArrayList<>(PCR.floatingVisages) {
            };
            if (!hurricaneSpecial2.isEmpty()) {
                PCR.spinint = PCR.lastSpinInt + ($$4 * PCR.maxSpinint);
                int totalnumber = hurricaneSpecial2.size();
                double lerpX = (user.getX() * $$4) + (user.xOld * (1.0f - $$4));
                double lerpY = (user.getY() * $$4) + (user.yOld * (1.0f - $$4));
                double lerpZ = (user.getZ() * $$4) + (user.zOld * (1.0f - $$4));
                PCR.transformFloatingVisages(ent, totalnumber, lerpX,
                        lerpY, lerpZ, ent.getRenderSize());
            }
        }
    }

    public static void clickVampireSlot(int slot){
        C2SPacketUtil.intToServerPacket(PacketDataIndex.INT_VAMPIRE_SKILL_BUY,slot);
        SoundManager soundmanager = Minecraft.getInstance().getSoundManager();
        soundmanager.play(SimpleSoundInstance.forUI(ModSounds.VAMPIRE_DRAIN_EVENT, 1.0F));
    }
    public static void clickHallowedSlot(int slot){
        C2SPacketUtil.intToServerPacket(PacketDataIndex.INT_HALLOWED_PARTS_EXTRACT,slot);
        SoundManager soundmanager = Minecraft.getInstance().getSoundManager();
        soundmanager.play(SimpleSoundInstance.forUI(ModSounds.VAMPIRE_DRAIN_EVENT, 1.0F));
    }

    public static @Nullable Connection getC2SConnection()
    {
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.player == null)
            return null;

        if (((IClientNetworking)client) == null){
            return null;
        }
        Connection integratedServerCon = ((IClientNetworking)client).roundabout$getServer();

        return (integratedServerCon != null ? integratedServerCon : client.player.connection.getConnection());
    }
    public static boolean renderBloodMeter(){
        return renderBloodTicks > 0;
    }
    public static void handleGeneralPackets2(String message, PacketArgsS2C args, Object... vargs) {
        handleGeneralPackets(message,vargs);
        Minecraft instance = Minecraft.getInstance();
        Player player = instance.player;

        instance.execute(() -> {
            if (player != null) {
                if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.CreateDynamicWorld.value)) {
                    ResourceLocation id = (ResourceLocation) vargs[0];
                    int rawId = (int) vargs[1];
                    CompoundTag nbt = (CompoundTag) vargs[2];
                    DimensionType type = DimensionType.DIRECT_CODEC.decode(NbtOps.INSTANCE, nbt).get().orThrow().getFirst();
                    RegistryUtil.registerUnfreezeExact(args.handler.registryAccess().registryOrThrow(Registries.DIMENSION_TYPE), rawId, id, type);
                    args.handler.levels().add(ResourceKey.create(Registries.DIMENSION, id));
                }
                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.DeleteDynamicWorld.value)) {
                    ResourceLocation id = (ResourceLocation) vargs[0];
                    RegistryUtil.unregister(args.handler.registryAccess().registryOrThrow(Registries.DIMENSION_TYPE), id);
                    args.handler.levels().remove(ResourceKey.create(Registries.DIMENSION, id));
                }
            }}
        );
    }
    public static void handleGeneralPackets(String message, Object... vargs) {
        Minecraft instance = Minecraft.getInstance();
        Player player = instance.player;

        instance.execute(() -> {
            if (player != null) {
                /**Mandom's time rewind flashes on people and makes their screen interpolate*/

                if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.FullBlip.value)) {
                    if (ConfigManager.getClientConfig().mandomRewindAttemptsToSkipInterpolation) {
                        skipInterpolation = true;
                        skipInterpolationFixAccidentTicks = 14;
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.Rewind.value)) {
                    StandUser user = ((StandUser)player);
                    StandPowers powers = user.roundabout$getStandPowers();
                    if (ConfigManager.getClientConfig().mandomRewindShowsVisualEffectsToNonMandomUsers ||
                            powers instanceof PowersMandom){
                        int ticks = powers.timeRewindOverlayTicks;
                        if (ticks <= -1){
                            powers.timeRewindOverlayTicks = 0;
                        }
                    }
                    if (ConfigManager.getClientConfig().mandomRewindAttemptsToSkipInterpolation) {
                        skipInterpolation = true;
                        skipInterpolationFixAccidentTicks = 14;
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.Interpolate.value)) {
                    /**Generalized packet for resuming interpolation on all mobs*/
                    skipInterpolation = false;
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.Chrono.value)) {
                    /**Mandom Clock Particle*/
                    int id = (int)vargs[0];
                    double x = (double)vargs[1];
                    double y = (double)vargs[2];
                    double z = (double)vargs[3];
                    SimpleParticleType clocktype = ModParticles.CLOCK;
                    if (player.getId() != id)
                        clocktype = ModParticles.BLUE_CLOCK;
                    Entity ent = player.level().getEntity(id);
                    if (ent != null) {

                        player.level()
                                .addParticle(
                                        clocktype,
                                        x,
                                        y+ent.getEyeHeight()*0.8,
                                        z,
                                        0,
                                        0,
                                        0
                                );
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.MANDOM_PENALTY.value)) {
                    /**The penalty for killing or placing blocks to distort time and raise cooldown*/
                    int altared = (int)vargs[0];
                    StandUser user = ((StandUser)player);
                    StandPowers powers = user.roundabout$getStandPowers();
                    if (powers instanceof PowersMandom PM){
                        PM.setTimeHasBeenAltered(altared);
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.TRUE_INVISIBILITY.value)) {
                    /**Invis Psuedo Tracked Data*/
                    int entityID = (int)vargs[0];
                    int altered = (int)vargs[1];
                    Entity ent = player.level().getEntity(entityID);
                    if (ent != null){
                        ((IEntityAndData)ent).roundabout$setTrueInvisibility(altered);

                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncDaze.value)) {
                    /**Daze Packet*/
                    byte dazeTime = (byte)vargs[0];
                    ClientUtil.updateDazePacket(dazeTime);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncGuard.value)) {
                    /**Guard Sync Packet*/
                    float guardPoints = (float)vargs[0];
                    boolean guardBroken = (boolean)vargs[1];
                    ((StandUser) player).roundabout$setGuardPoints(guardPoints);
                    ((StandUser)player).roundabout$setGuardBroken(guardBroken);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncWhitesnakeDisc.value)) {
                    byte type = (byte) vargs[0];
                    boolean present = (boolean) vargs[1];
                    int sealTicks = (int) vargs[2];
                    int sealMaxTicks = (int) vargs[3];
                    DiscBearer bearer = (DiscBearer) player;
                    if (type == WhitesnakeDiscUtil.SIGHT) bearer.roundabout$setHasSightDisc(present);
                    else if (type == WhitesnakeDiscUtil.MEMORY) bearer.roundabout$setHasMemoryDisc(present);
                    else if (type == WhitesnakeDiscUtil.HEARING) bearer.roundabout$setHasHearingDisc(present);
                    bearer.roundabout$setDiscSeal(type, sealTicks, sealMaxTicks);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.MusicDisc.value)) {
                    Entity entity = player.level().getEntity((int) vargs[0]);
                    if (entity instanceof LivingEntity) MusicDiscClient.play(entity, (String) vargs[1]);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.UpdateBarrageClash.value)) {
                    /**Barrage Clash S2C Packet*/
                    int clashOpID = (int)vargs[0];
                    float progress = (float)vargs[1];
                    ClientUtil.clashUpdatePacket(clashOpID, progress);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SendConfig.value)) {
                    /**Read in Sent config*/
                    String config = (String)vargs[0];
                    boolean canEdit = vargs.length > 1 && vargs[1] instanceof Boolean allowed && allowed;
                    StringBuilder advancedConfig = new StringBuilder();
                    int firstChunk = vargs.length > 1 && vargs[1] instanceof Boolean ? 2 : 1;
                    for (int i = firstChunk; i < vargs.length; i++) {
                        advancedConfig.append((String)vargs[i]);
                    }
                    ClientNetworking.initialize(config, advancedConfig.toString(), canEdit);
                    if (instance.screen instanceof ConfigScreen screen) screen.refreshCommon();
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.PlaySound.value)) {
                    /**Read in Sent config*/
                    int entId = (int) vargs[0];
                    byte soundID = (byte) vargs[1];
                    Entity User = player.level().getEntity(entId);
                    if (User instanceof LivingEntity){
                        if (!PowerTypes.isInADifferentExistenceNoTE(User,player)){
                            ((StandUserClient) User).roundabout$clientQueSound(soundID);
                        }
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.StopSound.value)) {
                    /**Read in Sent config*/
                    int entId = (int) vargs[0];
                    byte soundID = (byte) vargs[1];
                    Entity User = player.level().getEntity(entId);
                    if (User instanceof LivingEntity LE){
                            ((StandUserClient) User).roundabout$clientQueSoundCanceling(soundID);
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.Blip.value)) {
                    /**TS Teleport blip*/
                    int data = (int) vargs[0];
                    byte activePower = (byte) vargs[1];
                    Vector3f vec = (Vector3f) vargs[2];
                    ClientUtil.handleBlipPacketS2C(data,activePower,vec);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.Blip2.value)) {
                    /**TS Teleport blip*/
                    int data = (int) vargs[0];
                    byte activePower = (byte) vargs[1];
                    Vector3f vec = (Vector3f) vargs[2];
                    ClientUtil.handleBlipPacket2S2C(data,activePower,vec);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncCooldown.value)) {
                    /**Syncs cooldowns for skills*/
                    byte power = (byte) vargs[0];
                    int cooldown = (int) vargs[1];
                    ClientUtil.skillCDSyncPacket(power, cooldown);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncCooldownMax.value)) {
                    /**Syncs cooldowns for skills, includes a maximum to update with*/
                    byte power = (byte) vargs[0];
                    int cooldown = (int) vargs[1];
                    int maxCooldown = (int) vargs[2];
                    ClientUtil.skillMaxCDSyncPacket(power, cooldown, maxCooldown);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncActivePower.value)) {
                    /**Syncs the active power the stand is using*/
                    byte power = (byte) vargs[0];
                    MainUtil.syncActivePower(player,power);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncActivePowerFate.value)) {
                    /**Syncs the active power the fate is using*/
                    byte power = (byte) vargs[0];
                    MainUtil.syncActivePowerFate(player,power);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncActivePowerPowers.value)) {
                    /**Syncs the active power the powers is using*/
                    byte power = (byte) vargs[0];
                    MainUtil.syncActivePowerPowers(player,power);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncPowerInventory.value)) {
                    /**Syncs the power inventory settings*/
                    int anchorPlace = (int) vargs[0];
                    float distanceOut = (float) vargs[1];
                    float idleOpacity = (float) vargs[2];
                    float combatOpacity = (float) vargs[3];
                    float enemyOpacity = (float) vargs[4];
                    int anchorPlaceAttack = (int) vargs[5];
                    ClientUtil.handlePowerInventoryOptionsPacketS2C(player,anchorPlace,distanceOut,idleOpacity,combatOpacity,
                            enemyOpacity,anchorPlaceAttack);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.IntPowerData.value)) {
                    /**Syncs the active power the stand is using*/
                    byte activePower = (byte) vargs[0];
                    int data = (int) vargs[1];
                    ((StandUser) player).roundabout$getStandPowers().updatePowerInt(activePower,data);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.IntToClient.value)) {
                    /**Generic int that is sent to the client*/
                    byte context = (byte) vargs[0];
                    int data = (int) vargs[1];
                    ClientUtil.handleIntPacketS2C(player,data,context);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.DoubleIntToClient.value)) {
                    /**Generic double int that is sent to the client*/
                    byte context = (byte) vargs[0];
                    int data = (int) vargs[1];
                    int data2 = (int) vargs[2];
                    ClientUtil.handleDoubleIntPacketS2C(player,data,data2,context);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SimpleByteToClient.value)) {
                    /**Generic byte that is sent to the client*/
                    byte context = (byte) vargs[0];
                    ClientUtil.handleSimpleBytePacketS2C(context);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.ByteBundleToClient.value)) {
                    byte context = (byte) vargs[0];
                    byte firstByte = (byte) vargs[1];
                    byte secondByte = (byte) vargs[2];
                    ClientUtil.handleBundlePacketS2C(context,firstByte,secondByte);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.AddTSEntity.value)) {
                    int entityID = (int) vargs[0];
                    double x = (double) vargs[1];
                    double y = (double) vargs[2];
                    double z = (double) vargs[3];
                    double range = (double) vargs[4];
                    int duration = (int) vargs[5];
                    int maxDuration = (int) vargs[6];
                    ClientUtil.handleTimeStoppingEntityPacket(entityID,x,y,z,range,duration,maxDuration);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.RemoveTSEntity.value)) {
                    int entityID = (int) vargs[0];
                    ClientUtil.processTSRemovePacket(entityID);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.AddTAEntity.value)) {
                    int entityID = (int) vargs[0];
                    double x = (double) vargs[1];
                    double y = (double) vargs[2];
                    double z = (double) vargs[3];
                    double range = (double) vargs[4];
                    int type = (int) vargs[5];
                    ClientUtil.handleTimeAcceleratingEntityPacket(entityID,x,y,z,range,type);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.RemoveTAEntity.value)) {
                    int entityID = (int) vargs[0];
                    ClientUtil.processTARemovePacket(entityID);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.AddPCEntity.value)) {
                    int entityID = (int) vargs[0];
                    double x = (double) vargs[1];
                    double y = (double) vargs[2];
                    double z = (double) vargs[3];
                    double range = (double) vargs[4];
                    byte ctext = (byte) vargs[5];
                    ClientUtil.handlePermaCastingEntityPacket(entityID,x,y,z,range,ctext);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.RemovePCEntity.value)) {
                    int entityID = (int) vargs[0];
                    ClientUtil.handlePermaCastingRemovePacket(entityID);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.ResumeTileEntityTS.value)) {
                    int x = (int) vargs[0];
                    int y = (int) vargs[1];
                    int z = (int) vargs[2];
                    ClientUtil.handleEntityResumeTsPacket(new Vec3i(x,y,z));
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.HeelExtend.value)) {
                    int entityID = (int) vargs[0];
                    Entity ent = player.level().getEntity(entityID);
                    if (ent instanceof LivingEntity LE &&
                            ((StandUser)LE).roundabout$getStandPowers() instanceof PowersWalkingHeart PW){
                        PW.setHeelExtension(3);
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.RefreshAllCooldowns.value)) {
                    MainUtil.clearCooldowns(player);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.AffirmAllCooldowns.value)) {
                    ((IPlayerEntity)player).rdbt$setCooldownQuery(true);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.CreamUpdateTimer.value)) {
                    int sigmaTime = (int) vargs[0];
                    if (((StandUser)player).roundabout$getStandPowers() instanceof PowersCream PC) {
                        PC.setVoidTime(sigmaTime);
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.CreamUpdateTransformTimer.value)) {
                    int sigmaTime = (int) vargs[0];
                    if (((StandUser)player).roundabout$getStandPowers() instanceof PowersCream PC) {
                        PC.setTransformTimer(sigmaTime);
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.CreamUpdateTransformDirection.value)) {
                    int sigmaDirection = (int) vargs[0];
                    if (((StandUser)player).roundabout$getStandPowers() instanceof PowersCream PC) {
                        PC.setTransformDirection(sigmaDirection);
                    }
                }
                if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.VampireMessage.value)) {
                    playSound(ModSounds.VAMPIRE_MESSAGE_EVENT,player,2,1);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.UpdateVampireData.value)) {
                    VampireData vdata = ((IPlayerEntity)player).rdbt$getVampireData();
                    vdata.vampireLevel = (int) vargs[0];
                    vdata.bloodExp = (int) vargs[1];
                    vdata.animalExp = (int) vargs[2];
                    vdata.monsterEXP = (int) vargs[3];
                    vdata.npcExp = (int) vargs[4];
                    vdata.timeSinceAnimal = (int) vargs[5];
                    vdata.timeSinceMonster = (int) vargs[6];
                    vdata.timeSinceNpc = (int) vargs[7];

                    vdata.strengthLevel = (byte) vargs[8];
                    vdata.dexterityLevel = (byte) vargs[9];
                    vdata.resilienceLevel = (byte) vargs[10];

                    vdata.hypnotismLevel = (byte) vargs[11];
                    vdata.superHearingLevel = (byte) vargs[12];
                    vdata.bloodSpeedLevel = (byte) vargs[13];

                    vdata.graftingLevel = (byte) vargs[14];
                    vdata.fleshBudLevel = (byte) vargs[15];
                    vdata.daggerSplatterLevel = (byte) vargs[16];

                    vdata.jumpLevel = (byte) vargs[17];
                    vdata.ripperEyesLevel = (byte) vargs[18];
                    vdata.freezeLevel = (byte) vargs[19];
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.UpdateVampireData2.value)) {
                    VampireData vdata = ((IPlayerEntity)player).rdbt$getVampireData();
                    vdata.vampireLevel = (int) vargs[0];
                    vdata.bloodExp = (int) vargs[1];
                    vdata.animalExp = (int) vargs[2];
                    vdata.monsterEXP = (int) vargs[3];
                    vdata.npcExp = (int) vargs[4];
                    vdata.timeSinceAnimal = (int) vargs[5];
                    vdata.timeSinceMonster = (int) vargs[6];
                    vdata.timeSinceNpc = (int) vargs[7];
                    renderBloodTicks = 60;
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.UpdateVampireData3.value)) {
                    VampireData vdata = ((IPlayerEntity)player).rdbt$getVampireData();
                    vdata.timeSinceAnimal = (int) vargs[0];
                    vdata.timeSinceMonster = (int) vargs[1];
                    vdata.timeSinceNpc = (int) vargs[2];
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.ZombieFish.value)) {
                    ((IPlayerEntity)player).rdbt$setZombieFish((int) vargs[0]);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.GunRecoil.value)) {
                    String sigmaString = (String) vargs[0];
                    ClientUtil.applyClientRecoil(player, sigmaString);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.BulletLandingSound.value)) {
                    byte sigmaByte = (byte) vargs[0];
                    playBulletLandingSound(player, sigmaByte);
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncPossessor.value)) {
                    Entity posp =  player.level().getEntity((int)vargs[0]);
                    if (posp instanceof Player possessed && ((StandUser)possessed).roundabout$getPossessor() != null){
                        LivingEntity target = (LivingEntity) player.level().getEntity((int)vargs[1]);
                        ((StandUser)possessed).roundabout$getPossessor().setTarget(target);
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.ShatterIce.value)) {
                    int i = (int) vargs[0];
                    Entity target = player.level().getEntity(i);
                    if (target instanceof LivingEntity LE) {
                        ((StandUser)LE).rdbt$setHideDeath(true);
                    }

                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncPalmRead.value)) {
                    String data = (String) vargs[0];
                    if (((StandUser) player).roundabout$getStandPowers() instanceof PowersPearlJam PPJ) {
                        PPJ.palmReadParser(data);
                        player.sendSystemMessage(Component.literal("Debug"));
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncAllies.value)) {;
                    String data = (String) vargs[0];
                    if(((StandUser) player).roundabout$getStandPowers() instanceof PowersGreenDay PGD){
                        PGD.allies = PGD.allyListParser(data);
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.AddEpitaph.value)) {
                    int i = (int) vargs[0];
                    double x = (double) vargs[1];
                    double y = (double) vargs[2];
                    double z = (double) vargs[3];
                    float xrot = (float) vargs[4];
                    float yrot = (float) vargs[5];
                    if(((StandUser) player).roundabout$getStandPowers() instanceof PowersKingCrimson PKC){
                        PKC.epitaph.put(i,new TimeSkipSnapshot(i,new Vec3(x,y,z),xrot,yrot));
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.ClearEpitaph.value)) {
                    if(((StandUser) player).roundabout$getStandPowers() instanceof PowersKingCrimson PKC){
                        PKC.epitaph.clear();
                    }
                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SendSafeSound.value)) {
                    double x = (double) vargs[0];
                    double y = (double) vargs[1];
                    double z = (double) vargs[2];
                    String str1 = (String) vargs[3];
                    String str2 = (String) vargs[4];
                    SoundEvent soundEvent = BuiltInRegistries.SOUND_EVENT.get
                            (ResourceLocation.tryParse(str1));
                    if (soundEvent != null) {
                            SoundSource soundSource =
                                    SoundSource.valueOf(str2);
                        if (soundSource != null) {
                            float xrot = (float) vargs[5];
                            float yrot = (float) vargs[6];
                            playSoundWithInfo(player.level(), x, y, z, soundEvent, soundSource, xrot, yrot);
                        }
                    }

                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SendSafeSound2.value)) {
                    String str1 = (String) vargs[0];
                    String str2 = (String) vargs[1];
                    SoundEvent soundEvent = BuiltInRegistries.SOUND_EVENT.get
                            (ResourceLocation.tryParse(str1));
                    if (soundEvent != null) {
                        SoundSource soundSource =
                                SoundSource.valueOf(str2);
                        if (soundSource != null) {
                            float xrot = (float) vargs[2];
                            float yrot = (float) vargs[3];
                            int seedThis = (int) vargs[4];
                            Entity entity = player.level().getEntity(seedThis);
                            if (entity != null) {
                                Minecraft.getInstance().getSoundManager().play(
                                        new EntityBoundSoundInstance(soundEvent, soundSource, xrot, yrot, entity, entity.level().getRandom().nextLong()));
                            }
                        }
                    }

                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SendSafeParticle.value)) {
                    String str1 = (String) vargs[0];

                    ResourceLocation particleId = new ResourceLocation(str1);

                    ParticleType<?> particleType =
                            BuiltInRegistries.PARTICLE_TYPE.get(particleId);

                    if (particleType != null) {
                        double x = (double) vargs[1];
                        double y = (double) vargs[2];
                        double z = (double) vargs[3];

                        int count = (int) vargs[4];

                        double xDist = (double) vargs[5];
                        double yDist = (double) vargs[6];
                        double zDist = (double) vargs[7];

                        double speed = (double) vargs[8];

                        if (particleType instanceof ParticleOptions particle) {
                            ClientLevel level = Minecraft.getInstance().level;

                            if (level != null) {
                                if (count == 0) {
                                    double d0 = (double) (speed * xDist);
                                    double d2 = (double) (speed * yDist);
                                    double d4 = (double) (speed * zDist);

                                    try {
                                        level.addParticle(particle, false, x,
                                                y, z, d0, d2, d4);
                                    } catch (Throwable throwable1) {
                                    }
                                } else {
                                    for (int i = 0; i < count; ++i) {
                                        double d1 = level.random.nextGaussian() * xDist;
                                        double d3 = level.random.nextGaussian() * yDist;
                                        double d5 = level.random.nextGaussian() * zDist;
                                        double d6 = level.random.nextGaussian() * speed;
                                        double d7 = level.random.nextGaussian() * speed;
                                        double d8 = level.random.nextGaussian() * speed;

                                        try {
                                            level.addParticle(particle, false,
                                                    x + d1, y + d3, z + d5, d6, d7, d8);
                                        } catch (Throwable throwable) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncMoldRange.value)) {
                    float data = (float) vargs[0];
                    int data2 = (int) vargs[1];
                    Entity entity = player.level().getEntity(data2);
                    if (entity instanceof MoldSporesEntity mse){
                        mse.range = data;
                    }
                }else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncMoldDuration.value)) {;
                    int data = (int) vargs[0];
                    int data2 = (int) vargs[1];
                    Entity entity = player.level().getEntity(data2);
                    if (entity instanceof MoldSporesEntity mse){
                        mse.lifetime = data;
                    }
                }else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncGdArms.value)) {;
                    int user = (int) vargs[0];
                    int offhandent = (int) vargs[1];
                    int mainhandent = (int) vargs[2];
                    boolean hasoffhand = ((int) vargs[3]) == 1;
                    boolean hasmainhand = ((int) vargs[4]) == 1;
                    int legsent = (int) vargs[5];
                    Entity userent = player.level().getEntity(user);
                    if(userent instanceof LivingEntity LE && ((StandUser)LE).roundabout$getStandPowers() instanceof PowersGreenDay PGD){

                        PGD.Main_arm = (SeperatedArmEntity) player.level().getEntity(mainhandent);
                        PGD.Off_hand_entity = (SeperatedArmEntity) player.level().getEntity(offhandent);
                        PGD.HasMainArm = hasmainhand;
                        PGD.HasOffHand = hasoffhand;
                        PGD.legGoneTicks = ((int) vargs[6]);
                        PGD.currentlegs = (SeperatedLegsEntity) player.level().getEntity(legsent);
                    }

                } else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncPurpleHazePods.value)) {
                    byte pods = (byte) vargs[0];
                    ((IPlayerEntity) player).roundabout$setPurpleHazePods(pods);
                }

                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncGamblingState.value)) {
                    int tension = (int) vargs[0];
                    int lastSpillage = (int) vargs[1];
                    int lastQuality = (int) vargs[2];
                    boolean isHostTurn = (boolean) vargs[3];
                    boolean gameOver = (boolean) vargs[4];
                    if (Minecraft.getInstance().player != null &&
                            Minecraft.getInstance().player.containerMenu instanceof GamblingTableMenu menu) {
                        GamblingTableBlockEntity table = menu.getTable();
                        if (table != null && table.getActiveGame() instanceof CoinDropGame coinGame) {
                            coinGame.setClientState(tension, lastSpillage, lastQuality, isHostTurn, gameOver);
                        }
                    }
                }
                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.SyncKqInflaton.value)) {
                    Player pl = Minecraft.getInstance().player;

                    if (pl != null && pl.level() != null) {
                        int targetID = (int) vargs[0];
                        int inflation = (int) vargs[1];
                        if (pl.level().getEntity(targetID) instanceof LivingEntity LE) {
                            ((StandUser)LE).roundabout$setExplosionInflation(inflation);
                        }
                    }
                }
                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.OzonBabyPhantom.value)) {
                    boolean active = (boolean) vargs[0];
                    BlockPos pos = (BlockPos) vargs[1];

                    if (active) {
                        OzonBabyPhantom.setHousePos(pos);
                    } else {
                        OzonBabyPhantom.clear();
                    }
                }
                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.KnAddItemContainer.value)) {
                    BlockPos pos = (BlockPos) vargs[0];
                    BlockPos pos2 = (BlockPos) vargs[1];
                    if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingNothing pkn) {
                        pkn.addItemBlockPos(pos, pos2);
                    }
                }

                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.KnRemoveItemContainer.value)) {
                    BlockPos pos = (BlockPos) vargs[0];
                    if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingNothing pkn) {
                        pkn.removeItemBlockPos(pos);
                    }
                }
                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.StartRTZ.value)) {
                    double sx = (double) vargs[0];
                    double sy = (double) vargs[1];
                    double sz = (double) vargs[2];
                    double ex = (double) vargs[3];
                    double ey = (double) vargs[4];
                    double ez = (double) vargs[5];
                    float sYaw = (float) vargs[6];
                    float sPitch = (float) vargs[7];
                    float eYaw = (float) vargs[8];
                    float ePitch = (float) vargs[9];
                    ClientUtil.startRTZClient(
                            new Vec3(sx, sy, sz),
                            new Vec3(ex, ey, ez),
                            sYaw, sPitch, eYaw, ePitch
                    );
                }
                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.UpdateSpinData.value)) {
                    SpinData sdata = ((IPlayerEntity) player).rdbt$getSpinData();
                    sdata.spinLearningStage = (int) vargs[0];
                    sdata.uniqueItemsThrown = (int) vargs[1];
                    sdata.uniqueItemsNeeded = (int) vargs[2];
                    sdata.doctorExp = (int) vargs[3];
                    sdata.doctorLevel = (byte) vargs[4];
                    sdata.technicianEXP = (int) vargs[5];
                    sdata.technicianLevel = (byte) vargs[6];
                    sdata.knightExp = (int) vargs[7];
                    sdata.knightLevel = (byte) vargs[8];
                    sdata.thrownUniqueItems.clear();
                    String rawItems = (String) vargs[9];
                    if (rawItems != null && !rawItems.isEmpty()) {
                        for (String entry : rawItems.split(",")) {
                            ResourceLocation id = ResourceLocation.tryParse(entry);
                            if (id != null) {
                                sdata.thrownUniqueItems.add(id);
                            }
                        }
                    }
                    sdata.activePath = (byte) vargs[10];
                }
                else if (message.equals(ServerToClientPackets.S2CPackets.MESSAGES.UpdateHallowedData.value)) {
                    HallowedData hdata = ((IPlayerEntity) player).rdbt$getHallowedData();
                    hdata.corpsePartsMask = (int) vargs[0];
                }
                // theoretical deregister dynamic worlds packet
                // String name = buf.readUtf();
                //        ResourceKey<Level> LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, Roundabout.location(name));
                //
                //        if (client.player != null) {
                //            client.player.connection.levels().remove(LEVEL_KEY);
                //        }
            }
        });
    }

    public static void playSoundWithInfo(Level level, double x,double y,double z,SoundEvent soundEvent, SoundSource soundSource, float xrot, float yrot){
        double $$9 = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition().distanceToSqr(x, y, z);
        SimpleSoundInstance $$10 = new SimpleSoundInstance(soundEvent, soundSource, xrot, yrot,
                RandomSource.create(level.random.nextLong()), x, y, z);
        if ($$9 > 100.0) {
            double $$11 = Math.sqrt($$9) / 40.0;
            Minecraft.getInstance().getSoundManager().playDelayed($$10, (int)($$11 * 20.0));
        } else {
            Minecraft.getInstance().getSoundManager().play($$10);
        }
    }
    public static List<Component> getTooltipFromItem(Minecraft p_281881_, ItemStack p_282833_) {
        return p_282833_.getTooltipLines(p_281881_.player, p_281881_.options.advancedItemTooltips ? TooltipFlag.Default.ADVANCED : TooltipFlag.Default.NORMAL);
    }
    public static boolean getDirectionRight(LivingEntity self){

        Direction rightAxis = Direction.DOWN;
        MobEffectInstance mi = Minecraft.getInstance().player.getEffect(ModEffects.GRAVITY_FLIP);
        if (mi != null) {
            if (mi.getAmplifier() == 0) {
                rightAxis = Direction.NORTH;
            }
            if (mi.getAmplifier() == 1) {
                rightAxis = Direction.SOUTH;
            }
            if (mi.getAmplifier() == 2) {
                rightAxis = Direction.EAST;
            }
            if (mi.getAmplifier() == 3) {
                rightAxis = Direction.WEST;
            }
            if (mi.getAmplifier() == 4) {
                rightAxis = Direction.UP;
            }
        }
        return ((IGravityEntity)self).roundabout$getGravityDirection() != rightAxis;
    }

    /**
     * A generalized packet for sending ints to the client. Context is what to do with the data int
     */
    public static void handleIntPacketS2C(Player player, int data, byte context) {
        if (context == 1) {
            ((StandUser) player).roundabout$setGasolineTime(data);
        } else if (context == PacketDataIndex.S2C_POWER_INVENTORY) {
            checkthisdat = data;
            checkthis = 1;
        } else if (context == PacketDataIndex.S2C_INT_OXYGEN_TANK) {
            ((StandUser) player).roundabout$getStandPowers().setAirAmount(data);
        } else if (context== PacketDataIndex.S2C_INT_GRAB_ITEM){
            Entity target = player.level().getEntity(data);
            if (target instanceof ItemEntity IE) {
                IE.getItem().shrink(1);
            }
            else if (target instanceof ItemFrame IF) {
                IF.getItem().shrink(1);
            }
        } else if (context== PacketDataIndex.S2C_INT_ATD){
            ((StandUser) player).roundabout$getStandPowers().setAttackTimeDuring(data);
        } else if (context == PacketDataIndex.S2C_INT_SEAL){
            StandUser user = ((StandUser) player);
            if (user.roundabout$getMaxSealedTicks() < data){
                user.roundabout$setMaxSealedTicks(data);
            }
            user.roundabout$setSealedTicks(data);
        } else if (context == PacketDataIndex.S2C_INT_MAX_SEAL){
            ((StandUser) player).roundabout$setMaxSealedTicks(data);
        } else if (context == PacketDataIndex.S2C_INT_BUBBLE_FINISH){
            Entity target = player.level().getEntity(data);
            if (target instanceof SoftAndWetPlunderBubbleEntity IE) {
                IE.setFinished(true);
                popSounds = IE;
            }
        } else if (context == PacketDataIndex.S2C_INT_VAMPIRE_SPEED){
            if (((IFatePlayer)player).rdbt$getFatePowers() instanceof VampiricFate VP){
                VP.setSpeedActivated(data);
            }
        } else if (context == PacketDataIndex.S2C_INT_STAND_MODE){
            ((StandUser) player).roundabout$getStandPowers().clientIntUpdated(data);
        } else if (context == PacketDataIndex.S2C_INT_FLESH_BUD){
            Entity target = player.level().getEntity(data);
            if (target != null && !target.isRemoved() && target.isAlive() && target.distanceTo(getPlayer()) < 30) {
                playSound(ModSounds.FLESH_BUD_EVENT,target,1,1);
            }
        } else if (context == PacketDataIndex.S2C_DISC_ADD_INT){
            Entity target = player.level().getEntity(data);
            if (target != null && !target.isRemoved() && target.isAlive() && target.distanceTo(getPlayer()) < 30) {
                playSound(ModSounds.DISC_INSERT_EVENT,target,1,1);
            }
        } else if (context == PacketDataIndex.S2C_DISC_REMOVE_INT){
            Entity target = player.level().getEntity(data);
            if (target != null && !target.isRemoved() && target.isAlive() && target.distanceTo(getPlayer()) < 30) {
                playSound(ModSounds.DISC_REMOVE_EVENT,target,1,1);
            }
        } else if (context == PacketDataIndex.S2C_INT_COMBO_AMT){
            if (((IPowersPlayer) player).rdbt$getPowers() instanceof PunchingGeneralPowers pgp){
                pgp.setComboAmt(data);
            }
        } else if (context == PacketDataIndex.S2C_MERGE_TIME_INT){
            ((IEntityAndData)player).rdbt$setForeignWorldTicks(data);
        } else if (context == PacketDataIndex.S2C_INT_COMBO_SEC_LEFT){
            if (((IPowersPlayer) player).rdbt$getPowers() instanceof PunchingGeneralPowers pgp){
                pgp.setComboExpireTicks(data);
            }
        } else if (context == PacketDataIndex.AESTHETICIAN_OPEN){
            setCinderellaUI2(true,data);
        } else if (context == PacketDataIndex.S2C_INT_RIPPER_EYES) {
            if (((IPowersPlayer)player).rdbt$getPowers() instanceof VampireGeneralPowers vgp){
                vgp.ripperEyesLeft = data;
            }
        } else if (context == PacketDataIndex.S2C_INT_RESET_ACCELERATION) {
            StandUser user = ((StandUser) player);
            if (user.roundabout$getStandPowers() instanceof PowersWhiteAlbum pwa){
                pwa.acceleration =data;
            }
        } else if (context == PacketDataIndex.S2C_INT_CKB_ADD) {
            StandUser user = ((StandUser) player);
            if (user.roundabout$getStandPowers() instanceof PowersCalifornia ckb){
                ckb.addToClientList(data);
            }
        } else if (context == PacketDataIndex.S2C_INT_CKB_REMOVE) {
            StandUser user = ((StandUser) player);
            if (user.roundabout$getStandPowers() instanceof PowersCalifornia ckb){
                ckb.removeFromClientList(data);
            }
        } else if (context == PacketDataIndex.S2C_INT_LEADED) {
            StandUser user = ((StandUser) player);
            if (user.roundabout$getStandPowers() instanceof PowersCalifornia ckb){
                ckb.leadedInt = data;
            }
        } else if (context == PacketDataIndex.S2C_IN_PURPLE_HAZE_TICKS) {
            ((StandUser) player).SetInPurpleHazeTicks(data);
        } else if (context == PacketDataIndex.S2C_IN_DISTORTION_HAZE_TICKS) {
            ((StandUser) player).SetInDistortionHazeTicks(data);
        } else if (context == PacketDataIndex.S2C_PURPLE_HAZE_SKIN) {
            ((StandUser) player).SetPurpleHazeSkin((byte)data);
        } else if (context == PacketDataIndex.S2C_INT_LVL_DECREASE) {
            IPlayerEntity ipe = ((IPlayerEntity) player);
            ipe.rdbt$setLevelDecreaseTicks(data);
        } else if (context == PacketDataIndex.S2C_STAND_SPECIAL_INT) {
            StandUser user = ((StandUser) player);
            if (user.roundabout$getStandPowers() instanceof PowersKingCrimson ckb){
                ckb.disengageTargetInt = data;
            }
        } else if (context == PacketDataIndex.S2C_KN_ADD_HIGHLIGHT_ENTITY) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingNothing kn) {
                kn.addItemEntity(data);
            }
        } else if (context == PacketDataIndex.S2C_KN_REMOVE_HIGHLIGHT_ENTITY) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingNothing kn) {
                kn.removeItemEntity(data);
            }
        } else if (context == PacketDataIndex.S2C_KN_SYNC_FORM_PREDICT_BLOCK) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingNothing kn) {
                kn.setMemorizedScent(BuiltInRegistries.BLOCK.byId(data));
            }
        } else if (context == PacketDataIndex.S2C_KN_SYNC_FORM_PREDICT_ENTITY) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingNothing kn) {
                kn.setMemorizedScent(BuiltInRegistries.ENTITY_TYPE.byId(data));
            }
        } else if (context == PacketDataIndex.S2C_TUSK_DEATH_TARGET_SYNC) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersTusk PT) {
                Roundabout.LOGGER.info(""+player.level().getEntity(data));
                PT.deathTarget = player.level().getEntity(data);
            }
        } else if (context == PacketDataIndex.S2C_KN_SYNC_SMELL_ENTITY) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingNothing kn) {
                kn.setMemorizedScent(((LivingEntity) player.level().getEntity(data)));
            }
        } else if (context == PacketDataIndex.S2C_SPIN_ADD_SENSED_ENTITY) {
            if (((IPowersPlayer) player).rdbt$getPowers() instanceof SpinGeneralPowers sgp) {
                sgp.addSensedEntityClient(data);
            }
        }
    }
    public static void handleDoubleIntPacketS2C(Player player, int data, int data2, byte context) {
        if (context == PacketDataIndex.S2C_INT_FADE){
            Entity target = player.level().getEntity(data);
            if (target instanceof Player pl) {
                ((IPowersPlayer) pl).rdbt$getPowers().setFaded(data2);
            }
        } else if (context == PacketDataIndex.S2C_INT_FADE_UPDATE){
            Entity target = player.level().getEntity(data);
            if (target instanceof Player pl) {
                ((IPowersPlayer) pl).rdbt$getPowers().fadeOutInterpolation = 5;
                ((IPowersPlayer) pl).rdbt$getPowers().setFaded(data2);
            }
        } else if (context == PacketDataIndex.S2C_SNYC_ACTIVE_POWER) {
            Entity target = player.level().getEntity(data);
            if (target instanceof LivingEntity LE) {
                StandUser SU = (StandUser) LE;
                if (SU.roundabout$getStandPowers() != null) {
                    SU.roundabout$getStandPowers().setActivePower((byte) data2);
                    SU.roundabout$getStandPowers().setAttackTimeDuring(0);
                }
            }
        } else if (context == PacketDataIndex.S2C_HALLUCINATION_INDICATOR) {
            HallucinationIndicatorRenderer.update(data, data2);
        } else if (context == PacketDataIndex.S2C_BAD_COMPANY_RELOAD) {
            if (((StandUser)player).roundabout$getStandPowers() instanceof PowersBadCompany BC) {
                Entity target = player.level().getEntity(data);
                if (target instanceof BCTroop Troop) {
                    Troop.setRechargingClient(data2 == 1);
                }
            }
        }
    }

    public static boolean canSeeStands(Player lp){
        return !(lp != null && (((StandUser)lp).roundabout$getStandDisc().isEmpty() &&
                !lp.isSpectator()) && ConfigManager.getClientConfig().generalSettings.onlyStandUsersCanSeeStands);
    }
    public static boolean checkIfClientCanSeePastLocations() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            if (((StandUser)player).roundabout$getStandPowers() instanceof PowersMandom PM && PM.activatedPastVision()){
                return true;
            }
        }
        return false;
    }
    public static boolean checkIfClientCanSeeInvisAchtung() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            if (((StandUser)player).roundabout$getStandPowers() instanceof PowersAchtungBaby PM && PM.invisibleVisionOn()){
                return true;
            }
        }
        return false;
    }

    public static boolean canSilverChariotControlModeSeeParticles() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PSC.isPiloting()) {
                if (ClientNetworking.getAppropriateConfig().silverChariotSettings.silverChariotControlModeEntityRendering) {
                    return false;
                }
            }
        }
        return true;
    }

    public static float getGameTimeStart(){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null){
            return player.tickCount - GameTimeStart;
        }
        return 0;
    }
    public static float GameTimeStart = 0;
    public static float PlayerTickStart = 0;
    public static float D4CTickStart = 0;
    public static float D4CTickStart2 = 0;

    public static int TimeErase = -1;
    public static boolean isUsingEpitaph(){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null){
            PlayerTickStart = player.tickCount;
            if (((StandUser) player).roundabout$getStandPowers() instanceof PowersKingCrimson PKC){
                if (PKC.isUsingEpitaph()) {
                    return true;
                } else {
                    GameTimeStart = player.tickCount;
                    return false;
                }
            }
        }
        if (player != null){
            GameTimeStart = player.tickCount;
        }
        return false;
    }
    public static boolean canRenderEpitaphScreen() {
        if (ConfigManager.getClientConfig().generalSettings.alternateEpitaph){
            return false;
        }
        if (isUsingEpitaph() && !ConfigManager.getClientConfig().generalSettings.advancedEpitaphShader) {
            if (ConfigManager.getClientConfig().generalSettings.epitaphScreenEffect) {
                return true;
            }
        }
        return false;
    }
    public static boolean canRenderBetweenScreen() {
        if (((StandUser)getPlayer()).roundabout$getStandPowers() instanceof PowersD4C pd){
            if (pd.seesBetween){
                return true;
            }
        }
        return false;
    }
    public static boolean canRenderWorldMerge() {
        return PowerTypes.isExistentiallyElsewhere(getPlayer()) && PowerTypes.isInD4CWorld(getPlayer());
    }
    public static boolean canEpitaphRenderShader() {
        if (ConfigManager.getClientConfig().generalSettings.alternateEpitaph){
            return false;
        }
        if (isUsingEpitaph() && ConfigManager.getClientConfig().generalSettings.advancedEpitaphShader) {
            return true;
        }
        return false;
    }
    public static boolean checkIfClientCanSeeMobsForWindVision() {

        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && ((StandUser) player).roundabout$getStandPowers() instanceof PowersManhattanTransfer PMT && (PMT.isPiloting() || PMT.visionModeClient)) {
            if(PMT.isActive()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static boolean isSpecialPilot(Player player) {

        return false;
    }

    public static boolean isFabulous(){

        OptionInstance<GraphicsStatus> $$2 = Minecraft.getInstance().options.graphicsMode();
        GraphicsStatus $$3 = (GraphicsStatus)$$2.get();
        return $$3.equals(GraphicsStatus.FABULOUS);
    }
    public static boolean checkIfClientHoldingBag() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            if (player.getMainHandItem().getItem() instanceof BodyBagItem
            || player.getOffhandItem().getItem() instanceof BodyBagItem){
                return true;
            }
        }
        return false;
    }
    public static int mirrorCycles = 0;
    public static boolean checkIfGamePaused() {
        return Minecraft.getInstance().isPaused();
    }

    public static boolean checkIfFirstPerson() {
        return Minecraft.getInstance().options.getCameraType().isFirstPerson();
    }

    public static boolean checkIfIsFirstPerson(Player pl) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && pl != null && pl.is(player)) {
            return Minecraft.getInstance().options.getCameraType().isFirstPerson();
        }
        return false;
    }

    public static boolean sneakToggleHeld = false;
    public static boolean isSneakToggleHeld(){
        return sneakToggleHeld;
    } public static void setSneakToggleHeld(boolean heldTime){
        sneakToggleHeld = heldTime;
    }
    public static boolean checkIfStandIsYoursAndFirstPerson(StandEntity stand) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            if (stand.getUser() != null){
                if (stand.getUser().is(player)){
                    if (Minecraft.getInstance().options.getCameraType().isFirstPerson()){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean checkIfStandIsYoursAndFirstPersonandPiloting(StandEntity stand) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            if (stand.getUser() != null){
                if (stand.getUser().is(player)){
                    if (Minecraft.getInstance().options.getCameraType().isFirstPerson()){
                        if (((StandUser)stand.getUser()).roundabout$getStandPowers().isPiloting()){
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    public static boolean setCameraEntity(Entity entity) {
        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        ((ICamera)camera).roundabout$setEntity(entity);
        return entity != null && entity.isAlive() && !entity.isRemoved();
    }

    public static ResourceLocation saveBufferTexture = null;
    public static boolean hideInvis = false;
    public static boolean getHideInvis(){
        return hideInvis;
    }
    public static boolean forceFade = false;
    public static float forceFade2 = 1f;

    public static float getThrowFadePercent(Entity ent, float delta){
        if (forceFade){
            return forceFade2;
        }
        float throwFade = 1f;
        delta = delta % 1;
        IEntityAndData entityAndData = ((IEntityAndData) ent);
        if (entityAndData.roundabout$getTrueInvisibility() > -1 && !ClientUtil.checkIfClientCanSeeMobsForWindVision()) {
            throwFade = throwFade * 0.4F;
        }

        if (ent instanceof KingCrimsonProjectionEntity kcpe){
            throwFade*=((Math.min(((float) kcpe.fadeInTick)+delta, (float) kcpe.maxFadeInTick)) /((float)kcpe.maxFadeInTick));
        }

        if (ent instanceof LivingEntity le && PowersMetallica.hasAnyFadeActive(le)) {
            double dist = getCameradDistance(ent);
            float metAlpha = PowersMetallica.getMetallicaInvisibilityAlpha(le, dist, delta);
            throwFade = throwFade * metAlpha;
        }

        if (ent instanceof Player pl){
            GeneralPowers gp = ((IPowersPlayer)pl).rdbt$getPowers();
            int interp = gp.fadeOutInterpolation;
            if (gp.isFaded()){
                throwFade = (float) (throwFade *
                        (1.0-
                                Math.min(((((float)interp)*0.2f) +(delta*(0.2f))),1)
                ));
            } else {
                if (interp > 0) {
                    throwFade = (float) (throwFade *
                            (0.0 +
                                    Math.max(((((float) interp) * 0.2f) + (delta*(0.2f))), 1)
                            ));
                }
            }

            byte posX = ((IPlayerEntity)pl).roundabout$GetPos2();
            if (posX == PlayerPosIndex.VANISH_PERSIST){
                throwFade = 0;
            } else if (posX == PlayerPosIndex.VANISH_START){
                if (!ConfigManager.getClientConfig().blinkWithCamo){
                    throwFade = 0;
                } else {
                    int tc = pl.tickCount % 8;
                    if (tc  == 0){
                        throwFade = 1 - (delta*0.5F);
                    }else if (tc  == 1){
                        throwFade = 0.5F - (delta*0.5F);
                    }else if (tc  == 2 || tc == 3){
                        throwFade = 0;
                    }else if (tc  == 4){
                        throwFade = 0 + (delta*0.5F);
                    }else if (tc  == 5){
                        throwFade = 0.5F +  (delta*0.5F);
                    }
                }
            }

            if (FateTypes.isHidden(ent)){
                throwFade = 0;
            }

        }

        return throwFade;
    }

    public static PlayerModel getPlayerModel(Entity entity){
        if (entity instanceof Player player){
            EntityRenderDispatcher dispatch = Minecraft.getInstance().getEntityRenderDispatcher();
            EntityRenderer<?> ER = dispatch.getRenderer(player);
            if (ER instanceof LivingEntityRenderer PR && PR.getModel() instanceof PlayerModel<?> pm) {
                return pm;
            }
        }
        return null;
    }

    public static void setThrowFadeToTheEther(float ether){
        throwFadeToTheEther = ether;
    }
    public static float getThrowFadeToTheEther(){
        if (forceFade){
            return forceFade2;
        }
        return throwFadeToTheEther;
    }
    public static int getThrowFadeToTheEtherInt(){

        if (forceFade){
            return Mth.floor(forceFade2*255);
        }
        return Mth.floor(throwFadeToTheEther*255);
    }
    //How visible the next rendered model part will be
    public static float throwFadeToTheEther = 1f;

    //If this is the case, thin ice will be rendered over the next rendered model part
    public static int frozenLevel = 0;

    public static int getOutlineColor(Entity entity) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            StandUser standComp = ((StandUser) player);
            StandPowers powers = standComp.roundabout$getStandPowers();
            GeneralPowers generalPowers = ((IPowersPlayer)player).rdbt$getPowers();
            FatePowers fatePowers = ((IFatePlayer)player).rdbt$getFatePowers();

            if (powers.getGoBeyondTarget() != null && powers.getGoBeyondTarget().is(entity)) {
                return 10978493;
            }

            if (powers.highlightsEntity(entity, player))
                return powers.highlightsEntityColor(entity,player);

            if (generalPowers.highlightsEntity(entity, player))
                return generalPowers.highlightsEntityColor(entity,player);

            if (fatePowers.highlightsEntity(entity, player))
                return fatePowers.highlightsEntityColor(entity,player);

            if (MainUtil.isZapper(player,entity)){
                //15974080
                return 11559774;
            }
        }

        if (entity instanceof LivingEntity LE){
            int yes = ((StandUser)LE).roundabout$getDetectTicks();
            if (yes > -1){
                return 16285219;
            }
        }

        return  -1;
    }

    public static boolean hasATimeStopSeeingStandAndCanBypass(){
        ClientConfig clientConfig = ConfigManager.getClientConfig();
        if (clientConfig != null && clientConfig.timeStopSettings != null &&
                clientConfig.timeStopSettings.tsStandsSeeTSTeleportAndDontFreeze) {
            return hasATimeStopSeeingStand();
        }
        return false;
    }private static final Map<Integer, SoundInstance> ENTITY_SOUNDS = new HashMap<>();
    public static void playSound(SoundEvent event, Entity entity, float volume, float pitch) {
        Minecraft mc = Minecraft.getInstance();

        SoundInstance oldSound = ENTITY_SOUNDS.get(entity.getId());

        if (oldSound != null && oldSound.getLocation().equals(event.getLocation())) {
            mc.getSoundManager().stop(oldSound);
            ENTITY_SOUNDS.remove(entity.getId());
        }

        EntityBoundSoundInstance sound = new EntityBoundSoundInstance(
                event,
                SoundSource.NEUTRAL,
                volume,
                pitch,
                entity,
                entity.level().random.nextLong()
        );

        ENTITY_SOUNDS.put(entity.getId(), sound);
        mc.getSoundManager().play(sound);
    }
//    public static void playSound(SoundEvent event, Entity entity, float volume, float pitch){
//        SoundInstance qSound = new EntityBoundSoundInstance(
//                event,
//                SoundSource.NEUTRAL,
//                volume,
//                pitch,
//                entity,
//                entity.level().random.nextLong()
//        );
//        Minecraft.getInstance().getSoundManager().play(qSound);
//    }

    public static void tickHeartbeat(Entity entity){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            if (((IFatePlayer)player).rdbt$getFatePowers() instanceof VampiricFate vp){
                if (vp.isHearing()){
                    vp.tickHeartbeat(entity);
                }
            }
        }
    }

    public static boolean shouldHideName(Entity ent){
        if (ent != null) {
            if (getThrowFadePercent(ent,1) <= 0){
                return true;
            }
        }
        return false;
    }

    public static boolean hasATimeStopSeeingStand(){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            StandUser user = ((StandUser) player);
            ItemStack stack = user.roundabout$getStandDisc();
            if (stack != null && !stack.isEmpty()){
                return (stack.is(ModItems.STAND_DISC_STAR_PLATINUM) || stack.is(ModItems.STAND_DISC_THE_WORLD)
                        || stack.is(ModItems.MAX_STAND_DISC_STAR_PLATINUM) || stack.is(ModItems.MAX_STAND_DISC_THE_WORLD));
            }
        }
        return false;
    }
    public static void synchToCamera(Entity ent){
        if (Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
            ent.setYRot(camera.getYRot());
            ent.setXRot(camera.getXRot());
            ent.setYHeadRot(ent.getYRot());
        }
    }
    public static boolean getFirstPerson(){
        if (Minecraft.getInstance() != null && Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            return true;
        }
        return false;
    }
    public static int wasFrozen = 0;
    public static SoftAndWetPlunderBubbleEntity popSounds = null;
    public static boolean getWasFrozen(){
        return wasFrozen != 0;
    }
    public static boolean getScreenFreeze(){
        if (hasATimeStopSeeingStandAndCanBypass())
            return false;
        ClientConfig clientConfig = ConfigManager.getClientConfig();
        if (clientConfig != null && clientConfig.timeStopSettings != null && clientConfig.timeStopSettings.timeStopFreezesScreen) {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null) {
                boolean canTS = ((TimeStop) player.level()).CanTimeStopEntity(player);
                if (canTS) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isPlayerUUID(UUID uuid){
        LocalPlayer player = Minecraft.getInstance().player;
        return uuid == player.getUUID();
    }
    public static boolean isPlayer(Entity PE){
        if (PE instanceof Player){
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null) {
                return PE.is(player) || PE.getUUID() == player.getUUID();
            }
        }
        return false;
    }


    public static void sendControlData(){
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            boolean isBackingUp = mc.options.keyDown.isDown();
            boolean isMovingForward = mc.options.keyUp.isDown();
            boolean isSneaking = mc.options.keyShift.isDown() || mc.player.isCrouching();
            boolean isJumping = mc.options.keyJump.isDown() || (!mc.player.onGround() && !mc.player.isHurt() && getPlayer().fallDistance < 2 &&
                    !getPlayer().getAbilities().flying);
            if (((StandUser)mc.player).roundabout$getBubbleEncased() > 0){
                isJumping = false;
            }
            boolean isSprinting = mc.player.isSprinting();
            boolean runaway = false;

            Vec3 delta = mc.player.getDeltaMovement();
            C2SPacketUtil.sendControlDataPacket(isBackingUp, isMovingForward, isSneaking, isJumping,
                    delta,isSprinting,runaway);
        }
    }


    public static Player getPlayer(){
        return Minecraft.getInstance().player;
    }

    public static boolean poseHeld = false;
    public static boolean powerHeld = false;
    public static int heldSwap = 0;

    public static void openPlunderScreen(){
        Minecraft.getInstance().setScreen(new PlunderScreen());
    }
    public static void openMinion(){
        Minecraft.getInstance().setScreen(new D4CMinionScreen());
    }
    public static void openPowerSwitchScreen(){
        Minecraft.getInstance().setScreen(new PowerSwitcherScreen());
    }
    public static void openStandSwitchUI(ItemStack arrow){
        Minecraft.getInstance().setScreen(new StandArrowRerollScreen(arrow));
    }
    public static void openModificationVisageUI(ItemStack visage, int slot){
        Minecraft.getInstance().setScreen(new ModificationVisageScreen(visage, slot));
    }
    public static void openHairspryUI(){
        Minecraft.getInstance().setScreen(new HairColorChangeScreen());
    }
    /**Ignore this for now*/
    public static void openMandomClockUI(){
        Minecraft.getInstance().setScreen(new MandomClockChangeScreen());
    }
    public static void openBombConfigScreen() {Minecraft.getInstance().setScreen(new BombConfigScreen());}
    public static void openSmellConfigScreen(PowersKingNothing PKN) {Minecraft.getInstance().setScreen(new KNSmellConfigScreen(PKN));}
    public static void openMemoryRecordScreen(boolean recording){Minecraft.getInstance().setScreen(new MemoryRecordScreen(recording));}
    public static void openTuskActScreen(){Minecraft.getInstance().setScreen(new TuskActScreen());}
    public static void openNailScreen(){Minecraft.getInstance().setScreen(new NailColorChangeScreen());}
    public static void openDiscStealScreen(){Minecraft.getInstance().setScreen(new DiscStealScreen());}
    public static void openWhitesnakeDisguiseScreen(){Minecraft.getInstance().setScreen(new WhitesnakeDisguiseScreen());}
    public static void openMemoryReadingScreen(ItemStack stack, InteractionHand hand){
        Minecraft.getInstance().setScreen(new MemoryReadingScreen(stack, hand));
    }
    public static void openTroopSelectionScreen(){Minecraft.getInstance().setScreen(new TroopSelectScreen());}
    public static void openTroopTacticsScreen(){Minecraft.getInstance().setScreen(new TroopTacticsScreen());}
    public static void openBadCompanyDefenseScreen(){Minecraft.getInstance().setScreen(new BadCompanyDefenseScreen());}

    //Diver Down UI start
    public static void openWorkbenchSelect() {Minecraft.getInstance().setScreen(new DiverDownWorkbenchSelect());}
    public static void openAfflictionSelect() {Minecraft.getInstance().setScreen(new DiverDownAfflictionSelection());}
    public static void openDisguiseScreen() {Minecraft.getInstance().setScreen(new DiverDownDisguiseScreen());}
    //Diver Down UI end

    //GE UI
    public static void openAnimalSelect(){Minecraft.getInstance().setScreen(new AnimalSelectScreen());}
    public static void openItemImbue(){Minecraft.getInstance().setScreen(new ItemImbueScreen());}

    //Spin UI
    public static void openThrowSelect(boolean isWreckingBall){Minecraft.getInstance().setScreen(new SpinThrowSelectScreen(isWreckingBall));}

    public static void strikePose(Player player, Minecraft C, boolean keyIsDown, Options option) {
        if (keyIsDown){
            if (!poseHeld){
                C.setScreen(new PoseSwitcherScreen());
            }
            poseHeld = true;
        } else {
            if (poseHeld){
                poseHeld = false;
            }
        }
    }
    public static void strikePower(Player player, Minecraft C, boolean keyIsDown, Options option) {
        if (keyIsDown){
            if (!powerHeld){
                C.setScreen(new PowerSwitcherScreen());
            }
            powerHeld = true;
        } else {
            if (powerHeld){
                powerHeld = false;
            }
        }
    }
    public static boolean heldDownHide = false;
    public static void hideIcons(Player player, Minecraft C, boolean keyIsDown, Options option) {
        if (ConfigManager.getClientConfig() == null || ConfigManager.getClientConfig().dynamicSettings == null)
            return;
        if (keyIsDown) {
            if (!heldDownHide) {
                ConfigManager.getClientConfig().dynamicSettings.hideGUI = !ConfigManager.getClientConfig().dynamicSettings.hideGUI;
                heldDownHide = true;
            }
        } else {
            heldDownHide = false;
        }
    }
    public static void openCorpseBag(ItemStack stack) {
        Minecraft client = Minecraft.getInstance();
        client.setScreen(new CorpseBagScreen(stack));
    }

    public static void handleIntPacketS2C(int data, byte context) {
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            handleIntPacketS2C(player, data, context);
        }
    }

    /**
     * A generalized packet for sending ints to the client. Context is what to do with the data int
     */
    public static void handleBlipPacketS2C(LocalPlayer player, int data, byte context, Vector3f vec) {
        if (context == 2) {
            /*This code makes the world using mobs appear to teleport by skipping interpolation*/
            Entity target = player.level().getEntity(data);
            if (target != null && target.getPassengers() != null && !target.getPassengers().isEmpty() &&
                    target.getControllingPassenger() instanceof Player pl
                    ){
                if (!(target instanceof Boat) || target.getPosition(1f).distanceTo(new Vec3(vec.x,vec.y,vec.z)) > 0.4F){
                    target.setPos(vec.x,vec.y,vec.z);
                    Player cli = ClientUtil.getPlayer();
                    if (cli != null && cli.is(pl) && cli.isPassenger()){
                        Entity rv = cli.getRootVehicle();
                        if (rv != null) {
                            target.positionRider(cli);
                        }
                    }
                }
                return;
            }
            if (target instanceof LivingEntity LE) {
                if (!isPlayer(target)) {
                    ((StandUser) target).roundabout$setBlip(vec);
                    ((StandUser) target).roundabout$tryBlip();
                }

                StandEntity SE = ((StandUser) target).roundabout$getStand();
                if (SE instanceof FollowingStandEntity fse && fse.getFollowing() != null && fse.getFollowing().is(target)) {
                    byte OT = fse.getOffsetType();
                    if (OffsetIndex.OffsetStyle(OT) != OffsetIndex.LOOSE_STYLE) {
                        Vec3 spos = fse.getStandOffsetVector(LE);
                        ((StandUser) SE).roundabout$setBlip(spos.toVector3f());
                        ((StandUser) target).roundabout$tryBlip();
                    }
                }
            }
        }
    }
    public static void handleBlipPacketS2C2(LocalPlayer player, int data, byte context, Vector3f vec) {
        if (hasATimeStopSeeingStandAndCanBypass())
            return;
        if (context == 2) {
            /*This code makes the world using mobs appear to teleport by skipping interpolation*/
            Entity target = player.level().getEntity(data);
            if (target != null && (target.getPassengers() != null && !target.getPassengers().isEmpty() &&
                    target.getControllingPassenger() instanceof Player)){
                return;
            }
            if (target instanceof LivingEntity LE) {
                ((StandUser) target).roundabout$setBlip(vec);

                StandEntity SE = ((StandUser) target).roundabout$getStand();
                if (SE != null) {
                    ((StandUser) SE).roundabout$setBlip(vec);
                }
                ((StandUser) target).roundabout$tryBlip();
            }
        }
    }

    public static void clashUpdatePacket(int clashOpID, float progress) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((StandUser) player).roundabout$getStandPowers().setClashOp((LivingEntity) player.level().getEntity(clashOpID));
            ((StandUser) player).roundabout$getStandPowers().setClashOpProgress(progress);
        }
    }

    public static void stopDestroyingBlock(){
        Minecraft.getInstance().gameMode.stopDestroyBlock();
    }

    public static void handlePlaySoundPacket(int startPlayerID, byte soundQue) {

        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            Entity User = player.level().getEntity(startPlayerID);
            ((StandUserClient) User).roundabout$clientQueSound(soundQue);
        }
    }

    public static boolean hasPlunderUI() {
        Minecraft mc = Minecraft.getInstance();
        return mc.screen instanceof PlunderScreen vsc;
    }
    public static boolean hasCinderellaShopUI() {
        Minecraft mc = Minecraft.getInstance();
        return mc.screen instanceof VisageStoreScreen vsc && vsc.costsEmeralds;
    }
    public static boolean hasCinderellaUI() {
        Minecraft mc = Minecraft.getInstance();
        return mc.screen instanceof VisageStoreScreen vsc && !vsc.costsEmeralds;
    }
    public static void setCinderellaUI() {
        Minecraft mc = Minecraft.getInstance();
        mc.setScreen(new VisageStoreScreen());
    }

    public static int isInCinderellaMobUI = -1;
    public static void setCinderellaUI(boolean costs, int entid) {
        C2SPacketUtil.intToServerPacket(PacketDataIndex.INT_RELLA_START,entid);
    }
    public static void setCinderellaUI2(boolean costs, int entid) {
        Minecraft mc = Minecraft.getInstance();
        isInCinderellaMobUI = entid;
        mc.setScreen(new VisageStoreScreen(costs));
    }
    public static void setZombieMinionScreen(int entid) {
        Minecraft mc = Minecraft.getInstance();
        mc.setScreen(new ZombieMinionScreen(entid));
    }
    public static void setJusticeTacticsScreen() {
        Minecraft mc = Minecraft.getInstance();
        mc.setScreen(new JusticeTacticsScreen());
    }
    public static void setJusticeScreen() {
        Minecraft mc = Minecraft.getInstance();
        mc.setScreen(new JusticeMobSwitcherScreen());
    }
    public static void setJusticeBlockScreen() {
        Minecraft mc = Minecraft.getInstance();
        mc.setScreen(
                new FogInventoryScreen(
                        mc.player, mc.player.connection.enabledFeatures(), mc.options.operatorItemsTab().get()
                ));
    }



    public static void pushPoseAndCooperate(PoseStack stack, int caseNumber){
        //Roundabout.LOGGER.info("Case Push "+caseNumber);
        stack.pushPose();
    }
    public static void popPoseAndCooperate(PoseStack stack, int caseNumber){
        //Roundabout.LOGGER.info("Case Pop "+caseNumber);
        stack.popPose();
    }


    public static BlockHitResult getHitResult(){
        //Roundabout.LOGGER.info("Case Pop "+caseNumber);
        Minecraft mc = Minecraft.getInstance();

        if (mc.hitResult instanceof BlockHitResult blockHit) {
            return blockHit;
        }
        return null;
    }


    public static boolean roundabout$configButtonSelected = false;

    public static String[] splitIntoLine(String input, int maxCharInLine){

        StringTokenizer tok = new StringTokenizer(input, " ");
        StringBuilder output = new StringBuilder(input.length());
        int lineLen = 0;
        while (tok.hasMoreTokens()) {
            String word = tok.nextToken();

            while(word.length() > maxCharInLine){
                output.append(word.substring(0, maxCharInLine-lineLen) + "\n");
                word = word.substring(maxCharInLine-lineLen);
                lineLen = 0;
            }

            if (lineLen + word.length() > maxCharInLine) {
                output.append("\n");
                lineLen = 0;
            }
            output.append(word + " ");

            lineLen += word.length() + 1;
        }
        // output.split();
        // return output.toString();
        return output.toString().split("\n");
    }

    public static boolean getInvisibilityVision(){
        if (Minecraft.getInstance() != null) {
            LocalPlayer localPlayer = Minecraft.getInstance().player;
            if (localPlayer == null)
                return false;
            if (((StandUser) localPlayer).roundabout$getStandPowers() instanceof PowersAchtungBaby PA && PA.invisibleVisionOn()) {
                return true;
            }
        }
        return false;
    }

    public static float getDelta() {
        Minecraft mc = Minecraft.getInstance();
        return mc.getDeltaFrameTime();
    }

    /**Dynamic Worlds packet, removing local player calls so servers don't crash on startup*/
    public static boolean packetLocPlayCheck(){
        LocalPlayer localPlayer = Minecraft.getInstance().player;
        if (localPlayer == null)
        {
            Roundabout.LOGGER.error("Errored while synchronizing Dynamic World: \"player\" is null!");
            return false;
        }

        return true;
    }

    public static float getFrameTime() {
        Minecraft mc = Minecraft.getInstance();
        return mc.getFrameTime();
    }
    public static void handlePowerFloatPacket(byte activePower, float data){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((StandUser) player).roundabout$getStandPowers().updatePowerFloat(activePower,data);
        }
    }
    public static void handlePowerIntPacket(byte activePower, int data){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((StandUser) player).roundabout$getStandPowers().updatePowerInt(activePower,data);
        }
    }
    public static void handleGuardUpdate(float guardPoints, boolean guardBroken){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((StandUser) player).roundabout$setGuardPoints(guardPoints);
            ((StandUser) player).roundabout$setGuardBroken(guardBroken);
        }
    }
    public static void CDSyncPacket(int attackTime, int attackTimeMax, int attackTimeDuring,
                                    byte activePower, byte activePowerPhase){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            MainUtil.syncCooldownsForAttacks(attackTime, attackTimeMax, attackTimeDuring,
                    activePower, activePowerPhase, player);
        }
    }

    public static boolean cancelWithSuitStand(Entity entity){

        float delta = ClientUtil.getDelta();
        if (((TimeStop) entity.level()).CanTimeStopEntity(entity)) {
            delta = 0;
        }
        float whiteAmt = PowersWhiteAlbum.getWhiteAlbumAmt(entity, delta);
        if (whiteAmt > 0){
            return true;
        }
        return false;
    }

    public static void skillCDSyncPacket(byte power, int cooldown){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            StandPowers powers = ((StandUser) player).roundabout$getStandPowers();
            powers.setCooldown(power,cooldown);
        }
    }
    public static void skillMaxCDSyncPacket(byte power, int cooldown, int maxCooldown){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            StandPowers powers = ((StandUser) player).roundabout$getStandPowers();
            powers.setCooldownMax(power,cooldown,maxCooldown);
        }
    }

    public static void handleEntityResumeTsPacket(Vec3i vec3i){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            BlockEntity openedBlock = player.level().getBlockEntity(new BlockPos(vec3i.getX(),vec3i.getY(),vec3i.getZ()) );
            if (openedBlock != null){
                ((TimeStop) player.level()).processTSBlockEntityPacket(openedBlock);
            }
        }
    }

    public static void updateDazePacket(byte dazeTime){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((StandUser) player).roundabout$setDazeTime(dazeTime);
        }
    }
    public static void handleBlipPacketS2C(int data, byte context, Vector3f vec){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
             handleBlipPacketS2C(player,data,context,vec);
        }
    }
    public static void handleBlipPacket2S2C(int data, byte context, Vector3f vec){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            handleBlipPacketS2C2(player,data,context,vec);
        }
    }
    public static void handleBundlePacketS2C(byte context, byte one, byte two){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            handleBundlePacketS2C(player,context,one,two);
        }
    }

    public static void handleTimeStoppingEntityPacket(int timeStoppingEntity, double x, double y, double z, double range, int duration, int maxDuration){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((TimeStop) player.level()).processTSPacket(timeStoppingEntity,x,y,z,range,duration,maxDuration);
        }
    }

    public static void processTSRemovePacket(int entityID){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((TimeStop) player.level()).processTSRemovePacket(entityID);
        }
    }
    public static void handleTimeAcceleratingEntityPacket(int timeStoppingEntity, double x, double y, double z, double range, int type){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            //((TimeStop) player.level()).processTSPacket(timeStoppingEntity,x,y,z,range,duration,maxDuration);
        }
    }

    public static void processTARemovePacket(int entityID){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            //((TimeStop) player.level()).processTSRemovePacket(entityID);
        }
    }

    public static void handlePermaCastingEntityPacket(int timeStoppingEntity, double x, double y, double z, double range, byte context){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((IPermaCasting) player.level()).roundabout$processPermaCastPacket(timeStoppingEntity,x,y,z,range,context);
        }
    }
    public static void handlePermaCastingRemovePacket(int entityID){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            ((IPermaCasting) player.level()).roundabout$processPermaCastRemovePacket(entityID);
        }
    }
    public static void handleStopSoundPacket(int data, byte context){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            Entity User = player.level().getEntity(data);
            ((StandUserClient)User).roundabout$clientQueSoundCanceling(context);
        }
    }

    public static void tickTSFreezeScreen() {
        if (ClientUtil.getScreenFreeze()){
            Minecraft mc = Minecraft.getInstance();
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null && mc.level != null) {
                if (((TimeStop) mc.level).CanTimeStopEntity(player)) {
                    if (mc.screen == null) {
                        mc.setScreen(new PauseTSScreen(false));
                    }
                }
            }
        }
    }

    public void pauseGame(boolean $$0) {
    }

    /**A generalized packet for sending bytes to the client. Only a context is provided.*/
    public static void handleBundlePacketS2C(LocalPlayer player, byte context, byte byte1, byte byte2){
        if (context == PacketDataIndex.S2C_BUNDLE_POWER_INV){
            IPlayerEntity ple = ((IPlayerEntity) player);
            StandUser se = ((StandUser) player);
            if (byte2 > 0) {
                ple.roundabout$setUnlockedBonusSkin(true);
            } else {
                ple.roundabout$setUnlockedBonusSkin(false);
            }
            se.roundabout$setStandSkin(byte1);

        }
    }

    public static void handlePowerInventoryOptionsPacketS2C(Player player, int anchorPlace, float distanceOut, float idleOpacity,
                                                            float combatOpacity, float enemyOpacity, int anchorPlaceAttack){
        IPlayerEntity ple = ((IPlayerEntity) player);
        ple.roundabout$setAnchorPlace(anchorPlace);
        ple.roundabout$setDistanceOut(distanceOut);
        ple.roundabout$setSizePercent(idleOpacity);
        ple.roundabout$setIdleRotation(combatOpacity);
        ple.roundabout$setIdleYOffset(enemyOpacity);
        ple.roundabout$setAnchorPlaceAttack(anchorPlaceAttack);

    }
    /**A generalized packet for sending bytes to the client. Only a context is provided.*/
    public static void handleSimpleBytePacketS2C(LocalPlayer player, byte context){
        if (context == 1) {
            ((StandUser) player).roundabout$setGasolineTime(context);
        } else if (context == PacketDataIndex.S2C_SIMPLE_SUSPEND_RIGHT_CLICK) {
            ((StandUser) player).roundabout$getStandPowers().suspendGuard = true;
            ((StandUser) player).roundabout$getStandPowers().scopeLevel = 0;
        } else if (context == PacketDataIndex.S2C_SIMPLE_CLOSE_THE_RELLA) {
            if (Minecraft.getInstance().screen instanceof VisageStoreScreen vs){
                setScreenNull = true;
            }
        } else if (context == PacketDataIndex.S2C_RESPAWN){
            Minecraft.getInstance().player.respawn();
        } else if (context == PacketDataIndex.TIME_SKIP){
            timeSkipTicker = 0;
        } else if (context == PacketDataIndex.BITES_THE_DUST){
            bitesTheDustTicker = 0;
            if (!ClientNetworking.getAppropriateConfig().killerQueenSettings.bitesTheDustDayModeAffectGlobalTime) {
                IDayInterpolationClientLevelData levelTimeData = ((IDayInterpolationClientLevelData) player.level().getLevelData());

                long dayTime = levelTimeData.roundabout$getRoundaboutDayTimeMinecraft();
                long targetDayTime = dayTime - (dayTime % 24000);

                levelTimeData.roundabout$setRoundaboutDayTimeActual(targetDayTime);
                levelTimeData.roundabout$setRoundaboutInterpolatingDaytime(true);
            }
        } else if (context == PacketDataIndex.BITES_THE_DUST_COMBAT){
            bitesTheDustTicker = 0;
        } else if (context == PacketDataIndex.DONT_SPAM_TIME_STOP){
            if (player != null && ((StandUser)player).roundabout$getStandPowers() instanceof TWAndSPSharedPowers TW) {
                TW.TSFORCE = false;
            }
        } else if (context == PacketDataIndex.S2C_SOFT){
            if (player != null && ((StandUser)player).roundabout$getStandPowers() instanceof PowersSoftAndWet PW) {
                PW.setGoBeyondChargeTicks(PW.goBeyondChargeTicks+PW.getGoBeyondUseTicks2());
            }
        } else if (context == PacketDataIndex.CLEAR_LEADED){
            if (player != null && ((StandUser)player).roundabout$getStandPowers() instanceof PowersMagiciansRed PW) {
                PW.leaded = null;
            }
        } else if (context == PacketDataIndex.STALL){
            if (player != null && ((StandUser)player).roundabout$getStandPowers() instanceof
                    PowersWhiteAlbum PW) {
                PW.stallTicks = 10;
            }
        } else if (context == PacketDataIndex.STAND_HIT){
            if (player != null && ((StandUser)player).roundabout$getStandPowers() instanceof
                    PowersWhiteAlbum PW) {
                PW.setAttackTime(0);
                PW.setActivePowerPhase(PW.getActivePowerPhaseMax());
                PW.setAttackTimeMax(PowersWhiteAlbum.gap2);
            }
        } else if (context == PacketDataIndex.KN_SWITCH_POWERS) {
            if (player != null && ((StandUser) player).roundabout$getStandPowers() instanceof PowersKingNothing PKN) {
                PKN.switchPowers();
            }
        }
    } public static void handleSimpleBytePacketS2C(byte context){
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            handleSimpleBytePacketS2C(player,context);
        }
    }

    public static boolean setScreenNull = false;

    /** From the center of the camera, raycast out at given angle and return the BlockPos at that end position.
     * If nothing is found within the limit, it will return null. */
    public static @Nullable BlockPos raycastForBlockGivenAngle(double pitchOffsetDeg, double yawOffsetDeg, int limit)
    {
        Player player = Minecraft.getInstance().player;
        if (player == null)
            return null;

        float baseYaw = player.getYRot();
        float basePitch = player.getXRot();

        float finalYaw = baseYaw + (float) yawOffsetDeg;
        float finalPitch = basePitch + (float) pitchOffsetDeg;

        double yawRad = Math.toRadians(finalYaw);
        double pitchRad = Math.toRadians(finalPitch);

        double xz = Math.cos(pitchRad);
        double x = -Math.sin(yawRad) * xz;
        double y = -Math.sin(pitchRad);
        double z = Math.cos(yawRad) * xz;

        Vec3 start = player.getEyePosition(0);
        Vec3 direction = new Vec3(x, y, z);
        Vec3 end = start.add(direction.scale(limit));

        BlockHitResult hitResult = player.level().clip(new ClipContext(
                start, end,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                player
        ));

        if (hitResult.getType() == HitResult.Type.BLOCK) {
            return hitResult.getBlockPos();
        }

        return null;
    }

    public static void applyClientRecoil(Player player, String string) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer localPlayer = mc.player;

        if (player == null) return;

        float recoilPitch = -10F;
        if (Objects.equals(string, "sniper")) {
            recoilPitch = -13F;
        }
        localPlayer.turn(0.0F, recoilPitch);
    }

    public static void playBulletLandingSound(Player player, byte bulletType) {
        ClientConfig.GeneralSettings configs = ConfigManager.getClientConfig().generalSettings;

        if (bulletType == RoundaboutBulletEntity.SNIPER) {
            if (configs.sniperBulletLandingSound) {
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.2F / (player.getRandom().nextFloat() * 0.2F + 0.9F));
            }
        }else if (bulletType == RoundaboutBulletEntity.SNUBNOSE) {
            if (configs.snubnoseBulletLandingSound) {
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 0.8F / (player.getRandom().nextFloat() * 0.2F + 0.6F));
                //player.playSound(SoundEvents.NOTE_BLOCK_BELL.value(), 1.0F, 0.8F / (player.getRandom().nextFloat() * 0.2F + 0.9F));
            }
        }else if (bulletType == RoundaboutBulletEntity.COLT) {
            if (configs.coltBulletLandingSound) {
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 0.8F / (player.getRandom().nextFloat() * 0.2F + 0.6F));
                //player.playSound(SoundEvents.NOTE_BLOCK_BELL.value(), 1.0F, 0.8F / (player.getRandom().nextFloat() * 0.2F + 0.9F));
            }
        }else if (bulletType == RoundaboutBulletEntity.TOMMY_GUN) {
            if (configs.tommyGunBulletLandingSound) {
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.2F / (player.getRandom().nextFloat() * 0.2F + 0.9F));
                //player.playSound(SoundEvents.NOTE_BLOCK_BASS.value(), 1.0F, 0.8F / (player.getRandom().nextFloat() * 0.2F + 0.9F));
            }
        }else if (bulletType == RoundaboutBulletEntity.BERETTA) {
            if (configs.berettaBulletLandingSound) {
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 0.8F / (player.getRandom().nextFloat() * 0.2F + 0.6F));
                //player.playSound(SoundEvents.NOTE_BLOCK_BELL.value(), 1.0F, 0.8F / (player.getRandom().nextFloat() * 0.2F + 0.9F));
            }
        }
    }

/*    ClientUtil.renderFirstPersonModelParts(localPlayer,partialTick,poseStack, bufferSource, light);

        if (cameraEnt instanceof Player play && ((IPowersPlayer)cameraEnt).rdbt$getPowers() instanceof PowersEmperor vf) {
}*/

    public static HumanoidModel.ArmPose getUseAnimation(AbstractClientPlayer player, InteractionHand hand) {
        ItemStack itemStack = player.getItemBySlot(hand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);

        if (itemStack.isEmpty()) {
            return HumanoidModel.ArmPose.EMPTY;
        }
        if (player.getUsedItemHand() == hand && player.getUseItemRemainingTicks() > 0) {
            UseAnim useAnim = itemStack.getUseAnimation();
            if (useAnim == UseAnim.BLOCK) {
                return HumanoidModel.ArmPose.BLOCK;
            }
            if (useAnim == UseAnim.BOW) {
                return HumanoidModel.ArmPose.BOW_AND_ARROW;
            }
            if (useAnim == UseAnim.SPEAR) {
                return HumanoidModel.ArmPose.THROW_SPEAR;
            }
            if (useAnim == UseAnim.CROSSBOW && hand == player.getUsedItemHand()) {
                return HumanoidModel.ArmPose.CROSSBOW_CHARGE;
            }
            if (useAnim == UseAnim.SPYGLASS) {
                return HumanoidModel.ArmPose.SPYGLASS;
            }
            if (useAnim == UseAnim.TOOT_HORN) {
                return HumanoidModel.ArmPose.TOOT_HORN;
            }
            if (useAnim == UseAnim.BRUSH) {
                return HumanoidModel.ArmPose.BRUSH;
            }
        } else if (!player.swinging && itemStack.getItem() instanceof CrossbowItem && CrossbowItem.isCharged(itemStack)) {
            return HumanoidModel.ArmPose.CROSSBOW_HOLD;
        }
        return HumanoidModel.ArmPose.ITEM;
    }

    public static<T extends LivingEntity, M extends EntityModel<T>> void renderFirstPersonModelParts(Entity cameraEnt, float $$4, PoseStack stack, MultiBufferSource source, int light){

        if (cameraEnt instanceof Player play) {

            // vampire
            if (((IFatePlayer)cameraEnt).rdbt$getFatePowers() instanceof VampireFate vf){
                int poggers = vf.getProgressIntoAnimation();
                if (poggers >= 16 && poggers <= 22) {
                    stack.pushPose();
                    poggers -= 16;
                    Vec3 vec = cameraEnt.getEyePosition();

                    IPlayerEntity pl = ((IPlayerEntity) cameraEnt);
                    float r = pl.rdbt$getHairColorX();
                    float g = pl.rdbt$getHairColorY();
                    float b = pl.rdbt$getHairColorZ();


                    ItemStack visage = pl.roundabout$getMaskSlot();
                    if (visage != null && !visage.isEmpty() && visage.getItem() instanceof MaskItem ME) {

                        VisageData vd = ME.visageData.generateVisageData(play);
                        if (vd != null && vd.isCharacterVisage()) {
                            r = ((float) vd.getHairColor().getX()) / 255;
                            g = ((float) vd.getHairColor().getY()) / 255;
                            b = ((float) vd.getHairColor().getZ()) / 255;
                        }
                    }


                    Vec3 gtranslation = new Vec3(0, -0.5, 0);
                    stack.translate(gtranslation.x, gtranslation.y, gtranslation.z);
                    stack.mulPose(Axis.ZP.rotationDegrees(180f));
                    stack.mulPose(Axis.XP.rotationDegrees(1));

                    ModStrayModels.VampireHairFlesh.render(cameraEnt, $$4, stack, source, light, r, g, b, 1);

                    stack.popPose();
                }
            }
            byte bt = ((IPlayerEntity) play).roundabout$GetPos2();
            // vampire again

            if (PowerTypes.hasHandsActive(play)){

                stack.pushPose();
                float r = 1;
                float g = 1;
                float b = 1;
                byte animation = ((StandUser)play).roundabout$getStandAnimation();
                boolean isIdle = animation == StandPowers.NONE;
                Vec3 gtranslation = new Vec3(0, -0.2, -0.15);
                if (isIdle){
                    gtranslation = new Vec3(0, -0.27, -0.17);
                }
                boolean isGuarding = animation == StandPowers.GUARD;
                if (isGuarding){
                        gtranslation = new Vec3(0, -0.5, -0.05);
                }
                stack.translate(gtranslation.x, gtranslation.y, gtranslation.z);

                float opacity = 1F;
                if (ConfigManager.getClientConfig() != null && ConfigManager.getClientConfig().opacitySettings != null) {
                    opacity = ConfigManager.getClientConfig().opacitySettings.opacityOfPlayerStandArms;
                }
                stack.mulPose(Axis.ZP.rotationDegrees(180f));
                stack.mulPose(Axis.XP.rotationDegrees(5));
                if (isGuarding){
                        stack.mulPose(Axis.XP.rotationDegrees(-17));
                } else {
                    if (isIdle) {
                        stack.mulPose(Axis.XP.rotationDegrees(-22));
                    }
                }
                ModStrayModels.kingCrimsonArmsPart.render(cameraEnt, cameraEnt.tickCount + getFrameTime(), stack, source, light,
                        r, g, b, opacity, 0.89F);
                ModStrayModels.theWorldArmsPart.render(cameraEnt, cameraEnt.tickCount + getFrameTime(), stack, source, light,
                        r, g, b, opacity, 0.89F);
                ModStrayModels.starPlatinumArmsPart.render(cameraEnt, cameraEnt.tickCount + getFrameTime(), stack, source, light,
                        r, g, b, opacity, 0.89F);
                ModStrayModels.killerQueenArmsPart.render(cameraEnt, cameraEnt.tickCount + getFrameTime(), stack, source, light,
                        r, g, b, opacity, 0.89F);
                stack.popPose();
            }
            if (ClientUtil.isRenderingFlag(play)) {
                stack.pushPose();
                Vec3 gtranslation = new Vec3(0, -0.1, 0);
                stack.translate(gtranslation.x, gtranslation.y, gtranslation.z);
                float opacity = 0.5F;
                stack.mulPose(Axis.ZP.rotationDegrees(180f));
                boolean yes = false;
                    stack.pushPose();
                    if (yes) {
                        stack.scale(1.01F, 1.01F, 1.01F);
                    }
                    //gtranslation = RotationUtil.vecPlayerToWorld(gtranslation,gravityDirection);

                    // Move it forward relative to the player's facing direction

                    stack.translate(0.0D, -0.7D, 0.0D);
                    stack.translate(0.0D, 0.0D, -1.3D);

                    float scale = 1;
                    float finish = ((IPlayerEntity)play).rdbt$getFlagTicks()+($$4%1);
                    finish = Mth.clamp(finish,0,5) / 5F;
                    scale = finish;

                    // Tilt it forward
                    stack.mulPose(Axis.XP.rotationDegrees(-71.0F));
                    stack.mulPose(Axis.ZP.rotationDegrees(180.0F));
                    ModStrayModels.bannerFlag.roundabout$renderInSpot(
                            play.getMainHandItem(), play.getPosition($$4%1), play.level(), $$4,
                            stack, source,light,
                            LightTexture.FULL_BRIGHT,scale);
                    stack.popPose();
                stack.popPose();
            }
            if (ClientUtil.rendersRipperEyes(play)) {
                stack.pushPose();
                Vec3 gtranslation = new Vec3(0, -0.1, 0);
                stack.translate(gtranslation.x, gtranslation.y, gtranslation.z);
                float opacity = 0.5F;
                stack.mulPose(Axis.ZP.rotationDegrees(180f));
                boolean yes = false;
                for (var i = 0; i< 20; i++) {
                    stack.pushPose();
                    if (yes) {
                        stack.scale(1.01F, 1.01F, 1.01F);
                    }
                    //gtranslation = RotationUtil.vecPlayerToWorld(gtranslation,gravityDirection);

                    ModStrayModels.ripperEyesPart.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source,
                            LightTexture.FULL_BRIGHT,
                            1, 1, 1, opacity);
                    yes = !yes;
                    stack.popPose();
                    stack.translate(0,0,-0.5);
                }
                stack.popPose();
            } else if (bt == PlayerPosIndex.BARRAGE) {
                stack.pushPose();

                boolean isHurt = play.hurtTime > 0;
                float r = isHurt ? 1.0F : 1.0F;
                float g = isHurt ? 0.6F : 1.0F;
                float b = isHurt ? 0.6F : 1.0F;
                Direction gravityDirection = GravityAPI.getGravityDirection(cameraEnt);
                Vec3 gtranslation = new Vec3(0, -0.4, 0);

                //gtranslation = RotationUtil.vecPlayerToWorld(gtranslation,gravityDirection);
                stack.translate(gtranslation.x, gtranslation.y, gtranslation.z);

                float opacity = 0.5F;
                if (ConfigManager.getClientConfig() != null && ConfigManager.getClientConfig().opacitySettings != null) {
                    opacity = ConfigManager.getClientConfig().opacitySettings.opacityOfPlayerBarrageArms;
                }
                stack.mulPose(Axis.ZP.rotationDegrees(180f));
                stack.mulPose(Axis.XP.rotationDegrees(-22));
                ModStrayModels.barrageArmsPart.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light,
                        r, g, b, opacity);
                stack.popPose();
            } else if (bt == PlayerPosIndex.HAIR_SPIKE_2 || bt == PlayerPosIndex.HAIR_SPIKE) {
                stack.pushPose();
                boolean isHurt = play.hurtTime > 0;

                IPlayerEntity pl = ((IPlayerEntity) cameraEnt);
                float r = pl.rdbt$getHairColorX();
                float g = pl.rdbt$getHairColorY();
                float b = pl.rdbt$getHairColorZ();


                ItemStack visage = pl.roundabout$getMaskSlot();
                if (visage != null && !visage.isEmpty() && visage.getItem() instanceof MaskItem ME) {
                    VisageData vd = ME.visageData.generateVisageData(play);
                    if (vd != null && vd.isCharacterVisage()) {
                        r = ((float) vd.getHairColor().getX()) / 255;
                        g = ((float) vd.getHairColor().getY()) / 255;
                        b = ((float) vd.getHairColor().getZ()) / 255;
                    }
                }
                Vec3 gtranslation = new Vec3(0, 0.1, 0);
                stack.translate(gtranslation.x, gtranslation.y, gtranslation.z);

                stack.mulPose(Axis.ZP.rotationDegrees(180f));
                stack.mulPose(Axis.XP.rotationDegrees(-22));
                ModStrayModels.bodySpikePart.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light,
                        r, g, b, 1);
                stack.popPose();
            }

            IPlayerEntity pl = ((IPlayerEntity) cameraEnt);

            boolean slimBoolean = false;

            EntityRenderer<?> renderer =
                    Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(play);
            if (renderer instanceof PlayerRenderer playerRenderer) {
                PlayerModel<?> model = playerRenderer.getModel();
                IPlayerModel ipm = (IPlayerModel) model;
                slimBoolean = ipm.roundabout$getSlim();
            }

            Item item = play.getUseItem().getItem();
            if (item instanceof FirearmItem && PowersGoldExperience.getDisguisedDisplayStack(play.getUseItem()).isEmpty()) {
                stack.pushPose();

                FirstPersonArmsModel.player = play;
                FirstPersonArmsSlimModel.player = play;

                if (play.getCooldowns().isOnCooldown(play.getUseItem().getItem())) {
                    pl.roundabout$getItemAnimationActive().startIfStopped(cameraEnt.tickCount);
                    pl.roundabout$getItemAnimation().stop();
                } else {
                    pl.roundabout$getItemAnimationActive().stop();
                    pl.roundabout$getItemAnimation().startIfStopped(cameraEnt.tickCount);
                }

                if (!(item instanceof JackalRifleItem)) {
                    if (slimBoolean) {
                        ModStrayModels.FirstPersonArmsSlimModel.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light);
                    } else {
                        ModStrayModels.FirstPersonArmsModel.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light);
                    }
                }

                if (item instanceof SnubnoseRevolverItem) {
                    ModStrayModels.FirstPersonSnubnoseModel.render(cameraEnt, cameraEnt.tickCount+$$4, stack, source, light);
                } else if (item instanceof ColtRevolverItem) {
                    ModStrayModels.FirstPersonColtRevolverModel.render(cameraEnt, cameraEnt.tickCount+$$4, stack, source, light);
                } else if (item instanceof TommyGunItem) {
                    ModStrayModels.FirstPersonTommyGunModel.render(cameraEnt, cameraEnt.tickCount+$$4, stack, source, light);
                } else if (item instanceof BerettaPistolItem) {
                    ModStrayModels.FirstPersonBerettaPistolModel.render(cameraEnt, cameraEnt.tickCount+$$4, stack, source, light);
                }

                stack.popPose();
            } else if (item instanceof AnubisItem) {

                pl.roundabout$getItemAnimation().startIfStopped(cameraEnt.tickCount);
                ModStrayModels.ANUBIS.renderFirstPerson(stack,source,light,play,cameraEnt.tickCount + $$4);

            } else if (item instanceof WreckingBallItem && PowersGoldExperience.getDisguisedDisplayStack(play.getUseItem()).isEmpty()) {
                stack.pushPose();

                FirstPersonArmsModel.player = play;
                FirstPersonArmsSlimModel.player = play;

                pl.roundabout$getItemAnimationActive().stop();
                pl.roundabout$getItemAnimation().startIfStopped(cameraEnt.tickCount);

                if (slimBoolean) {
                    ModStrayModels.FirstPersonArmsSlimModel.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light);
                } else {
                    ModStrayModels.FirstPersonArmsModel.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light);
                }

                ModStrayModels.FirstPersonWreckingBallModel.render(cameraEnt, cameraEnt.tickCount+$$4, stack, source, light);

                stack.popPose();
            } else if (item instanceof SteelBallItem && PowersGoldExperience.getDisguisedDisplayStack(play.getUseItem()).isEmpty()) {
                stack.pushPose();

                FirstPersonArmsModel.player = play;
                FirstPersonArmsSlimModel.player = play;

                pl.roundabout$getItemAnimationActive().stop();
                pl.roundabout$getItemAnimation().startIfStopped(cameraEnt.tickCount);

                if (slimBoolean) {
                    ModStrayModels.FirstPersonArmsSlimModel.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light);
                } else {
                    ModStrayModels.FirstPersonArmsModel.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light);
                }

                ModStrayModels.FirstPersonSteelBallModel.render(cameraEnt, cameraEnt.tickCount+$$4, stack, source, light);

                stack.popPose();
            } else {
                pl.roundabout$getItemAnimation().stop();
                pl.roundabout$getItemAnimationActive().stop();
            }

            StandUser standUser = (StandUser) cameraEnt;
            boolean isUsingAnubis = play.isUsingItem() && play.getUseItem().is(ModItems.ANUBIS_ITEM);
            if (AnubisLayer.shouldRender(play) != null && !isUsingAnubis && (!play.getMainHandItem().is(ModItems.ANUBIS_ITEM)
                    || (PowerTypes.isUsingStand(play) && standUser.roundabout$getStandPowers() instanceof PowersAnubis)
                    || standUser.roundabout$getPossessor() instanceof AnubisPossessorEntity) ) {
                ModStrayModels.ANUBIS.renderFirstPerson(stack,source,light,play,cameraEnt.tickCount + $$4);
            } else if (standUser.roundabout$getStandPowers() instanceof PowersTusk && PowerTypes.isUsingStand(play) && !play.isUsingItem() ) {
                stack.pushPose();
                FirstPersonArmsModel.player = play;
                FirstPersonArmsSlimModel.player = play;

                if (slimBoolean) {
                    ModStrayModels.FirstPersonArmsSlimModel.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light);
                } else {
                    ModStrayModels.FirstPersonArmsModel.render(cameraEnt, cameraEnt.tickCount + $$4, stack, source, light);
                }
                stack.popPose();
            } else if (standUser.roundabout$getStandPowers() instanceof  Powers20thCenturyBoy PCB && PCB.invincibleState) {
                stack.pushPose();
                FirstPersonArmsModel.player = play;
                FirstPersonArmsSlimModel.player = play;
                if (slimBoolean) {
                    ModStrayModels.FirstPersonArmsSlimModel.render(cameraEnt, cameraEnt.tickCount * $$4, stack, source, light);
                } else {
                    ModStrayModels.FirstPersonArmsModel.render(cameraEnt, cameraEnt.tickCount * $$4, stack, source, light);
                }
                stack.popPose();
            } else if (standUser.roundabout$getStandPowers() instanceof PowersSilverChariot PSC && PowerTypes.isUsingStand(play) && (PSC.getArmSummonActive() || PowerTypes.hasHandsActive(play))) {
                // ModStrayModels.SILVER_CHARIOT_SWORD.renderFirstPerson(stack,source,light,play,cameraEnt.tickCount + $$4);
                if (standUser.roundabout$getStandSkin() == SilverChariotEntity.ANUBIS_CHARIOT) {
                    ModStrayModels.SILVER_CHARIOT_ANUBIS_SWORD.renderFirstPerson(stack,source,light,play,cameraEnt.tickCount + $$4);
                } else {
                    ModStrayModels.SILVER_CHARIOT_SWORD.renderFirstPerson(stack,source,light,play,cameraEnt.tickCount + $$4);
                }
            }


        }

    }

    protected static Vec3 getLeashOffset2(Entity ent) {
        return new Vec3((double)0.0F, (double)ent.getEyeHeight()*0.8F, (double)(ent.getBbWidth() * 0.4F));
    }
    protected static Vec3 getLeashOffset3(Entity ent) {
        return new Vec3((double)0.0F, (double)ent.getEyeHeight()*1.1F, (double)(ent.getBbWidth() * 0.4F));
    }
    public static Vec3 getRopeHoldPosition2(Entity ent, float $$0) {
        return ent.getEyePosition($$0).subtract(ent.getPosition($$0)).scale(0.78F).add(ent.getPosition($$0));
    }

    // Red Bind rendering
    public static void roundabout$renderBound(LivingEntity victim, float delta, PoseStack poseStack, MultiBufferSource mb, Entity binder, float focus) {
        poseStack.pushPose();
        int getBindType = 0;
        if (victim != null){
            getBindType = ((StandUser)victim).rdbt$getBoundType(binder);
        }
        boolean isMr = getBindType == 2;
        boolean isCKB = getBindType == 1;

        Vec3 vec3 = binder.getRopeHoldPosition(delta);
        if (isMr){
            if (binder instanceof LivingEntity lv){
                StandUser su = ((StandUser)lv);
                StandEntity stand = su.roundabout$getStand();
                if (stand != null){
                    vec3 = stand.getRopeHoldPosition(delta);
                }
            }
        } else if (isCKB){
            vec3 = getRopeHoldPosition2(binder,delta);
        }
        double d0 = (double)(Mth.lerp(delta, victim.yBodyRotO, victim.yBodyRot) * ((float)Math.PI / 180F)) + (Math.PI / 2D);
        Vec3 vec31;
        if (isCKB){
            vec31 = getLeashOffset2(victim);
        } else  {
            vec31 = victim.getLeashOffset(delta);
        }
        double d1 = Math.cos(d0) * vec31.z + Math.sin(d0) * vec31.x;
        double d2 = Math.sin(d0) * vec31.z - Math.cos(d0) * vec31.x;
        double victimX = victim.getX();
        double victimY = victim.getY();
        double victimZ = victim.getZ();
        double d3 = Mth.lerp((double)delta, victim.xo, victimX) + d1;
        double d4 = Mth.lerp((double)delta, victim.yo, victimY) + vec31.y; //+3
        double d5 = Mth.lerp((double)delta, victim.zo, victimZ) + d2;
        poseStack.translate(d1, vec31.y, d2);
        float f = (float)(vec3.x - d3);
        float f1 = (float)(vec3.y - d4);
        float f2 = (float)(vec3.z - d5);
        float f3 = 0.025F;
        VertexConsumer vertexconsumer = mb.getBuffer(RenderType.leash());
        Matrix4f matrix4f = poseStack.last().pose();
        float f4 = Mth.invSqrt(f * f + f2 * f2) * 0.025F / 2.0F;
        float f5 = f2 * f4;
        float f6 = f * f4;
        Vec3 eyeVectorV = victim.getEyePosition(delta);
        Vec3 eyeVectorB = binder.getEyePosition(delta);
        if (victim instanceof FallenMob fm && !fm.getActivated()){
            eyeVectorV = victim.getPosition(delta);
        } else if (binder instanceof FallenMob fm && !fm.getActivated()){
            eyeVectorB = victim.getPosition(delta);
        }
        BlockPos blockpos = BlockPos.containing(eyeVectorV);
        BlockPos blockpos1 = BlockPos.containing(eyeVectorB);
        int i = roundabout$getBlockLightLevel(victim, blockpos);
        int j = roundabout$getBlockLightLevel(binder, blockpos1);
        int k = victim.level().getBrightness(LightLayer.SKY, blockpos);
        int l = victim.level().getBrightness(LightLayer.SKY, blockpos1);

        for(int i1 = 0; i1 <= 24; ++i1) {
            roundabout$addVertexPair(binder, vertexconsumer, matrix4f, f, f1, f2, i, j, k, l, 0.025F,
                    0.025F, f5, f6, i1, false,focus, getBindType);
        }

        for(int j1 = 24; j1 >= 0; --j1) {
            roundabout$addVertexPair(binder, vertexconsumer, matrix4f, f, f1, f2, i, j, k, l, 0.025F,
                    0.0F, f5, f6, j1, true,focus,getBindType);
        }

        poseStack.popPose();
    }
    public static int roundabout$getBlockLightLevel(Entity $$0, BlockPos $$1) {
        return $$0.isOnFire() ? 15 : $$0.level().getBrightness(LightLayer.BLOCK, $$1);
    }

    public static void roundabout$addVertexPair(Entity binder, VertexConsumer p_174308_, Matrix4f p_254405_, float p_174310_, float p_174311_, float p_174312_, int p_174313_, int p_174314_, int p_174315_, int p_174316_, float p_174317_, float p_174318_, float p_174319_, float p_174320_, int p_174321_, boolean p_174322_, float focus,
                                                int getBindType) {
        boolean isMr = getBindType == 2;
        boolean isCKB = getBindType == 1;
        float f = (float)p_174321_ / 24.0F;
        int i = (int)Mth.lerp(f, (float)p_174313_, (float)p_174314_);
        int j = (int)Mth.lerp(f, (float)p_174315_, (float)p_174316_);
        int k = LightTexture.pack(i, j);
        int tc = binder.tickCount % 9;
        float f1 = 1f;
        if (isMr) {
            f1 = 0.7F + (float) (Math.random() * 0.3);
            if (tc > 5) {
                f1 *= 0.92F;
            }
            if (tc > 2) {
                f1 *= 0.84F;
            }
        } else if (isCKB) {
            f1 = 0.9F + (float) (Math.random() * 0.1f);
        }
        Vec3 color = roundabout$getBindColor(binder);
        float f2 = (float) (color.x() * f1);
        float f3 = (float) (color.y() * f1);
        float f4 = (float) (color.z() * f1);
        float f5 = p_174310_ * f;
        float f6 = p_174311_ > 0.0F ? p_174311_ * f * f : p_174311_ - p_174311_ * (1.0F - f) * (1.0F - f);
        float f7 = p_174312_ * f;
        float width = 0.05F;
        float alpha = 1;
        if (isCKB){
            alpha = 0.3F;
            width = 0.003F;
        }
        RenderSystem.enableBlend();
        p_174308_.vertex(p_254405_, f5 - p_174319_ - width, f6 + p_174318_ + width - focus, f7 + p_174320_ + width).color(f2, f3, f4, alpha).uv2(k).endVertex();
        RenderSystem.enableBlend();
        p_174308_.vertex(p_254405_, f5 + p_174319_ + width, f6 + p_174317_ - p_174318_ - width - focus, f7 - p_174320_ - width).color(f2, f3, f4, alpha).uv2(k).endVertex();
    }

    public static Vec3 roundabout$getBindColor(Entity binder) {
        if (binder instanceof LivingEntity LE && ((StandUser)binder).roundabout$getStandPowers() instanceof PowersMagiciansRed PMR) {
            byte sft = PMR.getFireColor();
            if (sft == StandFireType.BLUE.id){
                return new Vec3(0,0.8F,0.949F);
            } else if (sft == StandFireType.PURPLE.id){
                return new Vec3(0.839F,0.122F,0.949F);
            } else if (sft == StandFireType.GREEN.id){
                return new Vec3(0.345F,1F,0.2F);
            } else if (sft == StandFireType.DREAD.id){
                return new Vec3(0.788F,0,0);
            } else if (sft == StandFireType.CREAM.id){
                return new Vec3(0.949F,0.945F,0.718F);
            }
        } else if (binder instanceof LivingEntity LE && ((StandUser)binder).roundabout$getStandPowers() instanceof PowersCalifornia){
            return new Vec3(0.992F,0.843F,1F);
        }
        return new Vec3(0.969F,0.569F,0.102F);
    }

    public static void handleBowlerHatFlySound(Entity entity) {
        Minecraft.getInstance().getSoundManager().play(new BowlerHatFlyingSound(ModSounds.BOWLER_HAT_FLY_SOUND_EVENT, SoundSource.PLAYERS, 1, 0, entity));
    }

    public static void applyJusticeFogBlockTextureOverlayInInventory(ItemStack $$0, ItemDisplayContext $$1, boolean $$2, PoseStack $$3, MultiBufferSource $$4, int $$5, int $$6,
                                                                     ItemModelShaper shaper, BlockEntityWithoutLevelRenderer renderer, ItemRenderer itemRenderer){
        boolean $$8 = $$1 == ItemDisplayContext.GUI;
        if ($$8){
            Lighting.setupForFlatItems();
            BakedModel $$7 = shaper.getModelManager().getModel(ModItemModels.FOG_BLOCK_ICON);
            $$3.pushPose();

            $$7.getTransforms().getTransform($$1).apply($$2, $$3);
            $$3.translate(-0.5F, -0.5F, 0.5F);

            if (!$$7.isCustomRenderer()) {
                boolean $$10;
                $$10 = true;

                RenderType $$12 = ItemBlockRenderTypes.getRenderType($$0, $$10);
                VertexConsumer $$14;
                $$14 = ItemRenderer.getFoilBufferDirect($$4, $$12, true, $$0.hasFoil());

                ((IItemRenderer)itemRenderer).roundabout$renderModelLists($$7, $$0, $$5, $$6, $$3, $$14);
            } else {
                renderer.renderByItem($$0, $$1, $$3, $$4, $$5, $$6);
            }

            $$3.popPose();
        }
    }

    public static boolean forceEntityRendering(Entity entity){
        if (entity != null){
            if (entity instanceof Player pl) {
                if (((IPlayerEntity) pl).roundabout$GetPos2() == PlayerPosIndex.RIPPER_EYES_ACTIVE) {
                    return true;
                }
            }
            if (entity instanceof LivingEntity LE) {
                StandUser su = ((StandUser) LE);
                if (su.roundabout$hasStandOut()) {
                    return true;
                } else if (su.roundabout$getBoundTo() != null) {
                    return true;
                }
            }
            if (entity instanceof BlockWallEntity){
                return true;
            }
            if (isUsingEpitaph()) {
                Player pl = getPlayer();
                if (pl != null && ((StandUser) pl).roundabout$getStandPowers()
                        instanceof PowersKingCrimson pkc) {
                    Entity root = entity.getRootVehicle();
                    if (pkc.epitaph.containsKey(entity.getId()) ||
                            (root != null && pkc.epitaph.containsKey(root.getId()))){
                        return true;
                    }
                }
                if (entity instanceof StandEntity){
                    return true;
                }
            }
        }
        return false;
    }

    /**Simulating Blood Bar and whatnot*/
    public static void renderHungerStuff(GuiGraphics graphics, Player player, int width, int height, int rand,
                                         int foodlevel, int tickCount){

        if (FateTypes.hasBloodHunger(player)){
            for (int $$23 = 0; $$23 < 10; $$23++) {
                int $$24 = height;
                int $$25 = 238;
                int $$26 = 238;
                int sizey2 = 0;
                if (player.hasEffect(ModEffects.BLEED)) {
                    $$25 = 229;
                    $$26 = 229;
                    sizey2 = 0;
                }

                if (FateTypes.isZombie(player)) {
                    if (player.getFoodData().getSaturationLevel() <= 0.0F && tickCount % (foodlevel * 3 + 1) == 0) {
                        $$24 = height + (rand - 1);
                    }
                }

                int $$27 = width - $$23 * 8 - 9;
                graphics.blit(StandIcons.JOJO_ICONS_2, $$27, $$24, $$26, 18, 9, 9);
                if ($$23 * 2 + 1 < foodlevel) {
                    graphics.blit(StandIcons.JOJO_ICONS_2, $$27, $$24, $$25, sizey2, 9, 9);
                }

                if ($$23 * 2 + 1 == foodlevel) {
                    graphics.blit(StandIcons.JOJO_ICONS_2, $$27, $$24, $$25, sizey2+9, 9, 9);
                }
            }
        }
    }

    public static boolean isRenderingFlag(Entity entity){
         return MainUtil.isHoldingBanner(entity);
    }

    public static boolean hasAttributeSwapped(Minecraft m) {
        if (m.player != null) {
            return ((IInputEvents) m).getSwitchTick() == m.player.tickCount;
        }
        return false;
    }

    // this is here to prevent moves that speed the user up from going too fast when diagonal keys are stacked.
    public static boolean isMovingDiagonally() {
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.options == null) return false;
        boolean forwardOrBack = client.options.keyUp.isDown() || client.options.keyDown.isDown();
        boolean strafe = client.options.keyLeft.isDown() || client.options.keyRight.isDown();
        return forwardOrBack && strafe;
    }

    // return to zero stuff for interp, etc.
    public static int rtzTicks = -1;
    public static final int RTZ_DURATION = 60;
    public static Vec3 rtzStartPos = null;
    public static Vec3 rtzEndPos = null;
    public static float rtzStartYaw = 0.0F;
    public static float rtzStartPitch = 0.0F;
    public static float rtzEndYaw = 0.0F;
    public static float rtzEndPitch = 0.0F;

    public static boolean isUnderRTZ() {
        return rtzTicks > -1;
    }
    public static boolean rtzSkyboxOnlyUser = false;

    public static void startRTZClient(Vec3 startPos, Vec3 endPos, float startYaw, float startPitch, float endYaw, float endPitch) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && ((StandUser) player).roundabout$getStandPowers() instanceof PowersGER) {
            if (!ConfigManager.getClientConfig().goldExperienceSettings.showRTZSkyboxUser) {
                return;
            }
            double rand = Math.random();
            if (rand > 0.1) {
                playSound(ModSounds.RETURN_TO_ZERO_EVENT, player, 1.0F, 1.0F);
            }
            playSound(ModSounds.RETURN_TO_ZERO_REWIND_EVENT, player, 1.0F, 1.0F);
            rtzSkyboxOnlyUser = true;
            rtzTicks = 0;
            rtzStartPos = null;
            rtzEndPos = null;
            return;
        }

        rtzSkyboxOnlyUser = false;
        rtzTicks = 0;
        rtzStartPos = startPos;
        rtzEndPos = endPos;
        rtzStartYaw = startYaw;
        rtzStartPitch = startPitch;
        rtzEndYaw = endYaw;
        rtzEndPitch = endPitch;

        if (player != null && startPos != null) {
            double rand = Math.random();
            if (rand > 0.25) {
                playSound(ModSounds.RETURN_TO_ZERO_EVENT, player, 1.0F, 1.0F);
            }
            playSound(ModSounds.RETURN_TO_ZERO_REWIND_EVENT, player, 1.0F, 1.0F);
            player.setPos(startPos.x, startPos.y, startPos.z);
            player.xo = startPos.x;
            player.yo = startPos.y;
            player.zo = startPos.z;
            player.setDeltaMovement(Vec3.ZERO);
            if (player.level() instanceof ClientLevel cl) {
                captureRTZBlocks(cl, endPos != null ? endPos : startPos);
            }
        }
    }

    public static void applyRTZClientDrag(LocalPlayer player, float partialTick) {
        if (!isUnderRTZ() || rtzStartPos == null || rtzEndPos == null) return;

        float progress = Mth.clamp((rtzTicks + partialTick) / (float) RTZ_DURATION, 0.0F, 1.0F);
        float eased = progress * progress * (3.0F - 2.0F * progress);

        double x = Mth.lerp(eased, rtzStartPos.x, rtzEndPos.x);
        double y = Mth.lerp(eased, rtzStartPos.y, rtzEndPos.y);
        double z = Mth.lerp(eased, rtzStartPos.z, rtzEndPos.z);

        player.setPos(x, y, z);
        player.xo = x;
        player.yo = y;
        player.zo = z;
        player.setDeltaMovement(Vec3.ZERO);
        player.noPhysics = true;

        float yaw = Mth.rotLerp(eased, rtzStartYaw, rtzEndYaw);
        float pitch = Mth.lerp(eased, rtzStartPitch, rtzEndPitch);
        player.setYRot(yaw);
        player.setXRot(pitch);
        player.yRotO = yaw;
        player.xRotO = pitch;
    }

    public static class RTZAfterimage {
        public final double x, y, z;
        public final float yRot, bodyRot, headRot, xRot;
        public final float walkDist, walkSpeed;
        public int age = 0;
        public final int maxAge;

        public RTZAfterimage(LocalPlayer player, int maxAge) {
            this.x = player.getX();
            this.y = player.getY();
            this.z = player.getZ();
            this.yRot = player.getYRot();
            this.bodyRot = player.yBodyRot;
            this.headRot = player.yHeadRot;
            this.xRot = player.getXRot();
            this.walkDist = player.walkAnimation.position();
            this.walkSpeed = player.walkAnimation.speed();
            this.maxAge = maxAge;
        }
    }

    public static final List<RTZAfterimage> rtzAfterimages = new ArrayList<>();
    public static Vec3 lastRTZAfterimagePos = null;

    public static class RTZBlockFragment {
        public final net.minecraft.world.level.block.state.BlockState state;
        public final Vec3 originPos;
        public final Vec3 scatteredPos;
        public final float spinX, spinY, spinZ;
        public final int packedLight;

        public RTZBlockFragment(net.minecraft.world.level.block.state.BlockState state,
                                Vec3 originPos, Vec3 scatteredPos,
                                float spinX, float spinY, float spinZ, int packedLight) {
            this.state = state;
            this.originPos = originPos;
            this.scatteredPos = scatteredPos;
            this.spinX = spinX;
            this.spinY = spinY;
            this.spinZ = spinZ;
            this.packedLight = packedLight;
        }
    }

    public static boolean getKeyUpIsDown(){
        return Minecraft.getInstance().options.keyUp.isDown();
    }
    public static boolean getKeyDownIsDown(){
        return Minecraft.getInstance().options.keyDown.isDown();
    }
    public static boolean getKeyLeftIsDown(){
        return Minecraft.getInstance().options.keyLeft.isDown();
    }
    public static boolean getKeyRightIsDown(){
        return Minecraft.getInstance().options.keyRight.isDown();
    }
    public static boolean getKeyShiftIsDown(){
        return Minecraft.getInstance().options.keyShift.isDown();
    }
    public static boolean getKeyJumpIsDown(){
        return Minecraft.getInstance().options.keyJump.isDown();
    }

    public static final List<RTZBlockFragment> rtzBlockFragments = new ArrayList<>();

    public static void captureRTZBlocks(ClientLevel level, Vec3 center) {
        rtzBlockFragments.clear();
        if (level == null || center == null) return;

        int radius = 10;
        BlockPos origin = BlockPos.containing(center);
        RandomSource rng = level.random;

        for (BlockPos pos : BlockPos.betweenClosed(
                origin.offset(-radius, -radius, -radius),
                origin.offset(radius, radius, radius))) {

            if (pos.distSqr(origin) > radius * radius) continue;

            net.minecraft.world.level.block.state.BlockState state = level.getBlockState(pos);
            if (state.isAir() || !state.getFluidState().isEmpty()) continue;

            // only a few blocks around the client are snapshotted because otherwise their pcs would literally explode
            boolean exposed = false;
            for (Direction dir : Direction.values()) {
                if (!level.getBlockState(pos.relative(dir)).isSolidRender(level, pos.relative(dir))) {
                    exposed = true;
                    break;
                }
            }
            if (!exposed) continue;

            Vec3 blockCenter = Vec3.atCenterOf(pos);
            Vec3 away = blockCenter.subtract(center);
            if (away.lengthSqr() < 0.01) {
                away = new Vec3(rng.nextDouble() - 0.5, 0.5, rng.nextDouble() - 0.5);
            }
            Vec3 dir = away.normalize();

            double scatterDist = 8.0 + rng.nextDouble() * 14.0;
            double verticalOffset = (rng.nextDouble() - 0.35) * 10.0;
            Vec3 scattered = blockCenter
                    .add(dir.scale(scatterDist))
                    .add(0.0, verticalOffset, 0.0);

            float sx = (rng.nextFloat() - 0.5F) * 540.0F;
            float sy = (rng.nextFloat() - 0.5F) * 540.0F;
            float sz = (rng.nextFloat() - 0.5F) * 540.0F;

            int light = LevelRenderer.getLightColor(level, pos);
            rtzBlockFragments.add(new RTZBlockFragment(
                    state, blockCenter, scattered, sx, sy, sz, light
            ));
        }
    }

    /// To be used with AbilityScapeBasis.zoomMod(). It allows the zoom mod to ignore the accessibility setting
    public static float negateFovScale(float value) {
        double scale = Minecraft.getInstance().options.fovEffectScale().get();
        return (value-1)/(float)scale+1;
    }
}
