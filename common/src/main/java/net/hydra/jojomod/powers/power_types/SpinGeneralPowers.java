package net.hydra.jojomod.powers.power_types;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.*;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.GoldenRatioClient;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.client.StandIcons;
import net.hydra.jojomod.client.gui.PowerInventoryScreen;
import net.hydra.jojomod.entity.AirLensEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.SpinDashVibrationEntity;
import net.hydra.jojomod.entity.UnburnableProjectile;
import net.hydra.jojomod.entity.projectile.*;
import net.hydra.jojomod.entity.stand.DiverDownEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.event.AbilityIconInstance;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.ModParticles;
import net.hydra.jojomod.event.SpinData;
import net.hydra.jojomod.event.index.*;
import net.hydra.jojomod.event.powers.*;
import net.hydra.jojomod.event.powers.whitesnake.disc.DiscItemData;
import net.hydra.jojomod.fates.powers.HallowedFate;
import net.hydra.jojomod.item.ModItems;
import net.hydra.jojomod.item.SteelBallItem;
import net.hydra.jojomod.item.WreckingBallItem;
import net.hydra.jojomod.menu.SpinSteelBallMakerMenu;
import net.hydra.jojomod.powers.GeneralPowers;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowRegistry;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.elements.PowerContext;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.gravity.RotationUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.GameEventTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.Fireball;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipBlockStateContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.*;
import net.minecraft.world.phys.*;
import org.joml.Vector2i;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.*;

public class SpinGeneralPowers extends GeneralPowers {
    // move bytes
    private static final byte
            ITEM_THROW = 53,
            SELECT_DOCTOR = 54,
            SELECT_TECHNICIAN = 55,
            SELECT_KNIGHT = 56,
            TECHNICIAN_THROW = 57,
            AIR_DISTORTION = 58,
            SPIN_VORTEX = 59,
            SELECT_THROW_TYPE = 60,
            SET_BALL_SPINNING = 61,
            SET_BOOMERANG_HOLD = 62,
            SPIN_FLATTEN = 63,
            TOGGLE_FLATTEN_SENSOR = 64,
            THROW_CONFIG = 65,
            BACKFLIP = 66,
            SPIN_HARDENING = 67,
            SET_GOLDEN_RATIO = 68,
            STEEL_BALL_MAKER = 69,
            UPDATE_PILOT_BALL_ROT = 70,
            LAUNCH_PILOTED_BALL = 71,
            ITEM_PRIME = 72;

    // steel ball throw types
    // for the purposes of wrecking ball, STRAIGHT is the surface throw, BOOMERANG is mob throw, SPIRAL is minigun throw
    public static final byte
            THROW_STRAIGHT = 0,
            THROW_BOOMERANG = 1,
            THROW_SPIRAL = 2,
            THROW_MENU = 3;

    // for steel ball spinning state
    private boolean ballSpinning = false;
    private byte selectedThrowType = THROW_STRAIGHT;

    // for technician throw
    private UUID activeTechBallUUID = null;

    // for boomerang throw
    private boolean holdingBoomerangAttack = false;
    private UUID activeBoomerangUUID = null;

    // for spin flatten
    public boolean flattenSensorActive = false;
    private final Map<Integer, Long> sensedNoiseEntities = new HashMap<>();
    private static final double FLATTEN_SENSOR_RANGE = 40.0D;
    private static final int NOISE_HIGHLIGHT_TICKS = 40;
    private DynamicGameEventListener<FlattenVibrationListener> flattenEventListener;

    // for throw config
    private int throwConfig = 0;
    private boolean clientSyncedThrowConfig = false;

    // for spin dash
    private static final int MAX_SPIN_DASH_CHARGES = 3;
    private static final int SPIN_DASH_RECHARGE_TICKS = 100;
    private static final int SPIN_DASH_SPAM_DELAY_TICKS = 4;
    private static final float SPIN_DASH_STRENGTH = 0.52F;
    private final int[] spinDashCooldowns = new int[MAX_SPIN_DASH_CHARGES];
    private int spinDashSpamDelay = 0;

    // for spin backflip
    private static final int SPIN_BACKFLIP_DURATION_TICKS = 16;
    public static final Vector3f SPIN_PARTICLE_COLOR = new Vector3f(0.32F, 0.72F, 0.28F);
    private static final int AIR_AIM_HOLD_TICKS = 20;
    private static final int AIR_AIM_RAMP_TICKS = 14;
    private static final int AIR_AIM_DURATION_TICKS = AIR_AIM_HOLD_TICKS + AIR_AIM_RAMP_TICKS;
    private int airAimTicks = 0;
    private Vec3 airAimVel = Vec3.ZERO;
    private boolean wasAirAiming = false;
    private boolean backflipAirborne = false;
    private int backflipGraceTicks = 0;

    // for spin hardening & debuff shift
    private static final int SPIN_HARDENING_DURATION_TICKS = 10;
    private static final double SPIN_HARDENING_DEFLECT_RANGE = 2.0D;
    private static final int EFFECT_SWAP_WINDOW_TICKS = 40; // 2 seconds
    private static final int CLIENT_SWAP_IGNORE_TICKS = 10;
    private int hardeningTicks = 0;

    private final Map<MobEffect, Integer> recentSwapEffects = new HashMap<>();
    private final Map<MobEffect, EffectSnapshot> lastSeenEffects = new HashMap<>();
    private final Map<MobEffect, Integer> clientSwapIgnoreTicks = new HashMap<>();
    private record EffectSnapshot(int duration, int amplifier) {}
    private static Map<MobEffect, MobEffect> getEffectSwap() {
        return MainUtil.SPIN_EFFECT_SWAP;
    }

    // for golden ratio
    private boolean goldenRatioActive = false;
    private static final int RATIO_AUTO_CHARGE_REQ = 80; // 4 seconds
    private int autoChargeTicks = 0;
    private int prevAutoChargeTicks = 0;

    // for paths icons
    private static final int PATH_START_X = 80;
    private static final int PATH_Y = 40;
    private static final int PATH_SIZE = 20;
    private static final int PATH_STEP_X = 22;
    private static final int PATH_STATUS_Y = 64;

    private static final int DOCTOR_U = 0;
    private static final int TECH_U = 22;
    private static final int KNIGHT_U = 44;
    private static final int PATH_V_EMPTY = 0;
    private static final int PATH_V_FILL = 21;
    private static final int PATH_V_MAX = 42;

    // for scan throw/pilot
    private int pilotedBallId = -1;
    private float lastSentPilotYRot = Float.NaN;
    private float lastSentPilotXRot = Float.NaN;
    private int pilotStartTick = -1;

    // for item throw
    private static final int PRIME_STARTUP_TICKS = 3;
    private int primedSlot = -1;
    private int freezeAttackInput = -1;

    // setup stuff
    public SpinGeneralPowers(LivingEntity self) {
        super(self);
    }
    public SpinGeneralPowers() {
        super(null);
    }
    public GeneralPowers generatePowers(LivingEntity entity){
        return new SpinGeneralPowers(entity);
    }
    /**The text name of the power*/
    public Component getPowerName(){
        return Component.translatable("text.roundabout.powers.spin");
    }
    public Component getPowerTagName(){
        return Component.translatable("text.roundabout.powers.spin_select");
    }
    //The Power inventory icon coords
    public Vector2i getCoords(){
        return new Vector2i(78,222);
    }

    // start of move methods

    // tick power start

    @Override
    public void tickPower() {
        // turn ball breaker off if time ran out
        if (SpinThrowOptions.BALL_BREAKER.isEnabled(getThrowConfig()) && !canExecuteBallBreaker()) {
            this.throwConfig = SpinThrowOptions.BALL_BREAKER.toggle(getThrowConfig());
            if (this.self.level().isClientSide() && isPacketPlayer()) {
                ConfigManager.getClientConfig().dynamicSettings.spinThrowConfig = this.throwConfig;
                tryIntPowerPacket(THROW_CONFIG, this.throwConfig);
            }
        }
        // spin hardening i guess
        if (this.hardeningTicks > 0) {
            this.self.setSprinting(false);
            Vec3 vel = this.self.getDeltaMovement();
            this.self.setDeltaMovement(0.0D, Math.min(vel.y, 0.0D), 0.0D);
            this.self.xxa = 0.0F;
            this.self.zza = 0.0F;
            this.self.hasImpulse = true;

            if (!this.self.level().isClientSide()) {
                deflectNearbyProjectiles();
            }
            this.hardeningTicks--;
            if (this.hardeningTicks <= 0 && this.getActivePower() == SPIN_HARDENING) {
                this.setPowerNone();
            }
        }
        updateRecentSwapEffects();
        // backflip stuff wow
        if (this.getActivePower() == BACKFLIP) {
            if (this.attackTimeDuring > 2 && this.self.onGround()) {
                this.self.fallDistance = Math.max(0.0F, this.self.fallDistance - 8.0F);
                this.setPowerNone();
            } else if (this.attackTimeDuring <= SPIN_BACKFLIP_DURATION_TICKS) {
                if (isPacketPlayer() && !this.self.onGround()) {
                    float yawRad = this.self.getYRot() * ((float) Math.PI / 180.0F);
                    Vec3 arcPull = new Vec3(-Mth.sin(yawRad) * 0.032D, 0.0D, Mth.cos(yawRad) * 0.032D);
                    Direction gravD = ((IGravityEntity) this.self).roundabout$getGravityDirection();
                    if (gravD != Direction.DOWN) {
                        arcPull = RotationUtil.vecPlayerToWorld(arcPull, gravD);
                    }
                    this.self.setDeltaMovement(this.self.getDeltaMovement().add(arcPull));
                    this.self.hasImpulse = true;
                }
                if (!this.self.level().isClientSide()) {
                    DustParticleOptions spinDust = new DustParticleOptions(SPIN_PARTICLE_COLOR, 1.0F);
                    double spinAngle = this.attackTimeDuring * 0.9D;
                    sendParticlesIfPossible(this.self.level(), spinDust,
                            this.self.getX() + Math.cos(spinAngle) * 0.55D,
                            this.self.getY() + 0.4D,
                            this.self.getZ() + Math.sin(spinAngle) * 0.55D,
                            1, 0.02D, 0.02D, 0.02D, 0.01D);
                }
            } else {
                this.setPowerNone();
            }
        }

        if (this.backflipGraceTicks > 0) {
            this.backflipGraceTicks--;
        }
        // I know the docs said to slow you down while falling, but the breath of the wild aiming is cooler.
        if (this.self.isInWater()
                || this.self.isInLava()
                || (this.self instanceof Player p && p.getAbilities().flying)) {
            this.airAimTicks = 0;
            this.airAimVel = Vec3.ZERO;
            this.wasAirAiming = false;
            this.backflipAirborne = false;
            this.backflipGraceTicks = 0;
        } else if (this.self.onGround()) {
            this.airAimTicks = 0;
            this.airAimVel = Vec3.ZERO;
            this.wasAirAiming = false;
            if (this.backflipGraceTicks <= 0) {
                this.backflipAirborne = false;
            }
        } else if (this.backflipAirborne && isBallSpinning()) {
            if (!this.wasAirAiming) {
                this.airAimVel = this.self.getDeltaMovement();
                this.wasAirAiming = true;
            }

            if (this.airAimTicks < AIR_AIM_DURATION_TICKS) {
                this.airAimTicks++;
                float timeScale;
                if (this.airAimTicks <= AIR_AIM_HOLD_TICKS) {
                    timeScale = 0.05F;
                } else {
                    float rampProgress = (float) (this.airAimTicks - AIR_AIM_HOLD_TICKS) / AIR_AIM_RAMP_TICKS;
                    timeScale = Mth.lerp(rampProgress * rampProgress * rampProgress, 0.05F, 1.0F);
                }

                Vec3 gravStep = new Vec3(0.0D, -0.08D * timeScale, 0.0D);
                Direction gravD = ((IGravityEntity) this.self).roundabout$getGravityDirection();
                if (gravD != Direction.DOWN) {
                    gravStep = RotationUtil.vecPlayerToWorld(gravStep, gravD);
                }

                double drag = Mth.lerp(timeScale, 1.0D, 0.96D);
                this.airAimVel = this.airAimVel.add(gravStep).scale(drag);

                this.self.setDeltaMovement(this.airAimVel.scale(timeScale));
                this.self.fallDistance *= timeScale;
            }
        } else if (this.wasAirAiming) {

            if (this.airAimTicks < AIR_AIM_DURATION_TICKS) {
                this.self.setDeltaMovement(this.airAimVel);
            }
            this.wasAirAiming = false;
            // prevents aiming to slow down twice in a row
            this.backflipAirborne = false;
        }
        super.tickPower();

        // for item throw
        if (this.freezeAttackInput > -1) {
            this.freezeAttackInput--;
        }
        if (this.getActivePower() == ITEM_PRIME) {
            boolean isPlayer = this.self instanceof Player;
            int sel = isPlayer ? ((Player) this.self).getInventory().selected : -1;
            boolean validHeld = SpinThrowRegistry.isValid(this.self.getMainHandItem());
            if (!this.self.level().isClientSide()) {
                if (!isPlayer || this.primedSlot < 0 || sel != this.primedSlot || !validHeld) {
                    cancelItemPrime(-1);
                }
            }
        }
        // tick independent dash charge timers on both sides
        if (this.spinDashSpamDelay > 0) {
            this.spinDashSpamDelay--;
        }
        for (int i = 0; i < MAX_SPIN_DASH_CHARGES; i++) {
            if (this.spinDashCooldowns[i] > 0) {
                this.spinDashCooldowns[i]--;
            }
        }
        syncSpinDashGlobalCooldown();

        // auto golden ratio charge
        // TODO: add the level lock here for auto spin
        if (!this.self.level().isClientSide() || isPacketPlayer()) {
            this.prevAutoChargeTicks = this.autoChargeTicks;
            if (this.isBallSpinning() && !isHoldingWreckingBallSpecifically()) {
                if (!this.self.hasEffect(ModEffects.BLEED)) {
                    if (this.autoChargeTicks < RATIO_AUTO_CHARGE_REQ) {
                        this.autoChargeTicks++;
                    } else if (!this.self.level().isClientSide()) {
                        this.goldenRatioActive = true;
                    }
                } else if (!this.goldenRatioActive) {
                    this.autoChargeTicks = 0;
                    this.prevAutoChargeTicks = 0;
                }
            } else {
                this.autoChargeTicks = 0;
                this.prevAutoChargeTicks = 0;
            }
        }

        // server ticks
        if (!this.self.level().isClientSide() && this.self.level() instanceof ServerLevel serverLevel) {
            // for golden ratio
            if (this.goldenRatioActive && (!isBallSpinning() || isHoldingWreckingBallSpecifically())) {
                this.goldenRatioActive = false;
            }
            // for flatten sculk sensor thing
            if (inFlattenMode() && this.flattenSensorActive) {
                if (this.flattenEventListener == null) {
                    this.flattenEventListener = new DynamicGameEventListener<>(new FlattenVibrationListener());
                }
                this.flattenEventListener.move(serverLevel);
            } else if (this.flattenEventListener != null) {
                this.flattenEventListener.remove(serverLevel);
                this.flattenEventListener = null;
                this.sensedNoiseEntities.clear();
            }
        }

        // client ticks
        if (this.self.level().isClientSide()) {
            // scan throw
            if (isPacketPlayer()) {
                tickBallPilotClient();
            }
            // golden ratio thing
            if (isPacketPlayer() && this.self instanceof Player player) {
                if (isBallSpinning() && !isHoldingWreckingBallSpecifically()) {
                    GoldenRatioClient.tick(player);
                    syncGoldenRatioClient(GoldenRatioClient.hasScannedEntity());
                } else {
                    GoldenRatioClient.clear();
                    syncGoldenRatioClient(false);
                }
            }
            // auto charge
            if (isPacketPlayer() && this.self instanceof Player player) {
                if (isBallSpinning() && !isHoldingWreckingBallSpecifically()) {
                    GoldenRatioClient.tick(player);
                    boolean autoCharged = this.autoChargeTicks >= RATIO_AUTO_CHARGE_REQ;
                    syncGoldenRatioClient(GoldenRatioClient.hasScannedEntity() || autoCharged);
                    GoldenRatioClient.setAutoChargeState(
                            this.prevAutoChargeTicks,
                            this.autoChargeTicks,
                            RATIO_AUTO_CHARGE_REQ,
                            this.goldenRatioActive
                    );
                } else {
                    GoldenRatioClient.clear();
                    syncGoldenRatioClient(false);
                }
            }

            // sync throw config with the server
            if (!this.clientSyncedThrowConfig) {
                this.clientSyncedThrowConfig = true;
                spinConfigPacket();
            }

            if (!inFlattenMode() && this.flattenSensorActive) {
                this.flattenSensorActive = false;
                this.sensedNoiseEntities.clear();
            }

            if (!this.sensedNoiseEntities.isEmpty()) {
                long now = this.self.level().getGameTime();
                this.sensedNoiseEntities.entrySet().removeIf(entry -> now >= entry.getValue());
            }

            // cancel flatten if something bad happens
            if (inFlattenMode() && isPacketPlayer()
                    && (getStandUserSelf().rdbt$getJumping()
                    || self.isSleeping()
                    || (!self.onGround() && !this.getStandUserSelf().roundabout$isPossessed())
                    || self.getRootVehicle() != this.self)) {
                toggleFlatten(false);
                C2SPacketUtil.trySingleBytePacket(PacketDataIndex.QUERY_POWER_UPDATE);
            }
            // boomerang control
            if(this.self != null && this.self instanceof Player) {
                if (!isControllingBoomerang()) {
                    syncBoomerangHoldClient(false);
                }
            }
        }
    }

    // tick power end

    /**
     * Gets the input for the power based on the buttons pressed.
     * Note, this is client side only. DO NOT FORGET!!!!
     *
     * @param context What button combination was pressed.
     */
    @Override
    public void powerActivate(PowerContext context) {
        if (isSpinThrowPrimed()) {
            switch (context) {
                // z (straight throw)
                case SKILL_1_NORMAL, SKILL_1_CROUCH -> {
                    selectThrowTypeClient(THROW_STRAIGHT);
                }
                // x (boomerang throw)
                case SKILL_2_NORMAL, SKILL_2_CROUCH -> {
                    selectThrowTypeClient(THROW_BOOMERANG);
                }
                // c (spiral throw)
                case SKILL_3_NORMAL, SKILL_3_CROUCH -> {
                    selectThrowTypeClient(THROW_SPIRAL);
                }
                // menu config thing
                case SKILL_4_NORMAL, SKILL_4_CROUCH -> {
                    if (isBallSpinning()) {
                        tryOpenThrowSelect();
                    }
                }
            }
            return;
        }

        if(!((IPlayerEntity) this.self).rdbt$getSpinData().canLearnPaths()) {
            // general item throw
            if (context == PowerContext.SKILL_2_NORMAL) {
                tryPrimeItemClient();
            }
        }
        else {
            switch (context) {
                // technician ball throw
                case SKILL_1_NORMAL -> {
                    tryTechnicianThrow();
                }
                // spin vortex
                case SKILL_1_CROUCH -> {
                    trySpinVortex();
                }
                // general item throw
                case SKILL_2_NORMAL -> {
                    tryPrimeItemClient();
                }
                // spin flatten
                case SKILL_2_CROUCH -> {
                    trySpinFlatten();
                }
                // dash
                case SKILL_3_NORMAL -> {
                    tryToDashClient();
                }
                // backflip
                case SKILL_3_CROUCH -> {
                    tryBackflipClient();
                }
                // steel ball maker
                case SKILL_4_NORMAL -> {
                    tryOpenSteelBallMaker();
                }
                // air lens
                case SKILL_4_CROUCH -> {
                    tryAirDistortion();
                }
            }
        }
    }

    @Override
    public boolean tryIntPower(int move, boolean forced, int passedInt) {
        if (move == SELECT_THROW_TYPE) {
            this.selectedThrowType = (byte) passedInt;
            return true;
        }
        if (move == SET_BALL_SPINNING) {
            this.ballSpinning = (passedInt == 1);
            return true;
        }
        if (move == SET_BOOMERANG_HOLD) {
            this.holdingBoomerangAttack = (passedInt == 1);
            if (!this.self.level().isClientSide()
                    && this.self.level() instanceof ServerLevel serverLevel
                    && this.activeBoomerangUUID != null
                    && serverLevel.getEntity(this.activeBoomerangUUID) instanceof SpinThrownItemEntity item) {
                item.setBoomerangHold(this.holdingBoomerangAttack);
            }
            return true;
        }
        if (move == TOGGLE_FLATTEN_SENSOR) {
            this.flattenSensorActive = (passedInt == 1);
            if (!this.flattenSensorActive) {
                this.sensedNoiseEntities.clear();
                if (this.self.level() instanceof ServerLevel serverLevel && this.flattenEventListener != null) {
                    this.flattenEventListener.remove(serverLevel);
                    this.flattenEventListener = null;
                }
            }
            return true;
        }
        if (move == THROW_CONFIG) {
            this.throwConfig = passedInt;
        }
        if (move == SET_GOLDEN_RATIO) {
            this.goldenRatioActive = (passedInt == 1) && isBallSpinning() && !isHoldingWreckingBallSpecifically();
            return true;
        }
        if (move == ITEM_PRIME) {
            int prevSlot = this.primedSlot;
            this.primedSlot = passedInt;
            return super.tryIntPower(move, forced, passedInt);
        }
        return super.tryIntPower(move, forced, passedInt);
    }

    @Override
    public boolean tryPosPower(int move, boolean forced, Vec3 pos) {
        if (move == UPDATE_PILOT_BALL_ROT) {
            if (Float.isFinite((float) pos.x) && Float.isFinite((float) pos.y)) {
                applyPilotedBallRotationServer(this.pilotedBallId, (float) pos.x, (float) pos.y);
            }
            return true;
        }
        return super.tryPosPower(move, forced, pos);
    }

    // processes moves
    @Override
    public boolean setPowerOther(int move, int lastMove) {
        if (move == ITEM_THROW) {
            return executeItemThrow();
        }
        if (move == SELECT_DOCTOR) {
            return executeSelectPath(SpinData.PATH_DOCTOR);
        }
        if (move == SELECT_TECHNICIAN) {
            return executeSelectPath(SpinData.PATH_TECHNICIAN);
        }
        if (move == SELECT_KNIGHT) {
            return executeSelectPath(SpinData.PATH_KNIGHT);
        }
        if (move == TECHNICIAN_THROW) {
            return executeTechnicianThrow();
        }
        if (move == AIR_DISTORTION) {
            return executeAirDistortion();
        }
        if (move == SPIN_VORTEX) {
            executeSpinVortex();
        }
        if (move == SPIN_FLATTEN) {
            executeSpinFlatten();
        }
        if (move == BACKFLIP) {
            return executeBackflip();
        }
        if (move == SPIN_HARDENING) {
            return executeSpinHardening();
        }
        if (move == STEEL_BALL_MAKER) {
            return openSteelBallMakerServer();
        }
        if (move == LAUNCH_PILOTED_BALL) {
            stopBallPilotServer();
            this.setPowerNone();
            return true;
        }
        if (move == ITEM_PRIME) {
            return executePrimeItem();
        }
        return super.setPowerOther(move, lastMove);
    }

    @Override
    public boolean interceptAttack() {
        return isControllingBoomerang() || isPrimingItem();
    }

    // the original version checked for if you had a STAND active. oh my god bruh.
    @Override
    public void preCheckButtonInputAttack(boolean keyIsDown, Options options) {
        if (!DiscItemData.canUseAbilities(getSelf())) return;
        if (hasActive(this.getSelf()) && !this.isGuarding()) {
            buttonInputAttack(keyIsDown, options);
        }
    }

    @Override
    public void buttonInputAttack(boolean keyIsDown, Options options) {
        boolean boom = isControllingBoomerang();
        boolean priming = isPrimingItem();

        if (boom) {
            syncBoomerangHoldClient(keyIsDown);
            return;
        }
        syncBoomerangHoldClient(false);

        if (keyIsDown && priming) {
            if (this.freezeAttackInput > -1) {
                this.freezeAttackInput = 1;
                return;
            }
            this.freezeAttackInput = 1;
            if (this.getAttackTimeDuring() >= PRIME_STARTUP_TICKS) {
                tryItemThrow();
            }
        }
    }

    @Override
    public boolean shouldReset(byte activeP) {
        if (this.getActivePower() == ITEM_PRIME && this.getAttackTimeDuring() < PRIME_STARTUP_TICKS) {
            return false;
        }
        return super.shouldReset(activeP);
    }

    private void tryToDashClient() {
        if (inFlattenMode() && hasSteelBallInInventory()) {
            this.flattenSensorActive = !this.flattenSensorActive;
            if (!this.flattenSensorActive) {
                this.sensedNoiseEntities.clear();
            }
            tryIntPowerPacket(TOGGLE_FLATTEN_SENSOR, this.flattenSensorActive ? 1 : 0);
            this.self.playSound(SoundEvents.SCULK_SENSOR_STEP, 0.9F, 1);
        } else {
            dash();
        }
    }

    @Override
    public boolean isServerControlledCooldown(byte num) {
        if (num == PowerIndex.GLOBAL_DASH) {
            return true;
        }
        return super.isServerControlledCooldown(num);
    }

    @Override
    public float inputSpeedModifiers(float basis) {
        if (hardeningTicks > 0) {
            return 0.2f;
        }
        return super.inputSpeedModifiers(basis);
    }

    // ball breaker start

    //TODO: replace this with the spin technician path max level check eventually
    @Override
    public boolean ableToSpin() {
        return true;
    }

    public boolean canExecuteBallBreaker() {
        if (this.getSelf() instanceof Player P) {
            //TODO: replace this with the spin technician path max level check eventually as well
            return ((true && this.isInfiniteSpinning()) || P.isCreative()) && !isHoldingWreckingBallSpecifically();
        }
        return false;
    }

    // ball breaker end

    // scan throw start

    // "pilot" is a thing that's only used for stands. it's in the stand class,
    // so i'm going to need to do some spin specific stuff to get the same effect
    public void tryStartBallPilotClient() {
        if (!(this.getSelf() instanceof Player player)) {
            return;
        }
        SteelBallEntity ball = SteelBallEntity.findPilotableScanBall(player);
        if (ball != null) {
            attachPilotCameraClient(ball);
        }
    }

    public void attachPilotCameraClient(SteelBallEntity ball) {
        if (!(this.getSelf() instanceof Player player) || !player.isLocalPlayer() || ball.isClientPilotReleased()) {
            return;
        }
        ICamera cam = (ICamera) Minecraft.getInstance().gameRenderer.getMainCamera();
        if (this.pilotedBallId == ball.getId() && cam.roundabout$getPovSwitch() == ball) {
            return;
        }
        if (this.pilotedBallId != -1 && this.pilotedBallId != ball.getId()) {
            SteelBallEntity existing = getPilotedBall();
            if (existing != null && existing.isAlive() && !existing.isRemoved()
                    && existing.getScanPhase() == SteelBallEntity.SCAN_PAUSED) {
                return;
            }
        }
        if (this.pilotedBallId != ball.getId()) {
            this.pilotedBallId = ball.getId();
            this.pilotStartTick = player.tickCount;
            ball.alignRotationForPilotOnce();
            this.lastSentPilotYRot = Float.NaN;
            this.lastSentPilotXRot = Float.NaN;
        }
        cam.roundabout$setEntity(ball);
    }

    public void launchPilotedBallClient() {
        if (!isPilotingBall()) {
            return;
        }
        stopBallPilotClient(true);
        tryPowerPacket(LAUNCH_PILOTED_BALL);
    }

    public void stopBallPilotClient() {
        stopBallPilotClient(true);
    }

    public void stopBallPilotClient(boolean sendFinalRot) {
        if (this.pilotedBallId == -1) {
            return;
        }
        int oldId = this.pilotedBallId;
        Entity ent = this.getSelf().level().getEntity(oldId);
        if (ent instanceof SteelBallEntity ball) {
            ball.markClientPilotReleased();
            if (sendFinalRot && ball.isAlive() && ball.getScanPhase() == SteelBallEntity.SCAN_PAUSED) {
                sendPilotRotationToServer(ball.getId(), ball.getYRot(), ball.getXRot());
            }
            ball.resetPilotAlignment();
        }
        this.pilotedBallId = -1;
        this.pilotStartTick = -1;
        this.lastSentPilotYRot = Float.NaN;
        this.lastSentPilotXRot = Float.NaN;

        ICamera cam = (ICamera) Minecraft.getInstance().gameRenderer.getMainCamera();
        Entity current = cam.roundabout$getPovSwitch();
        if (current != null && current.getId() == oldId) {
            cam.roundabout$setEntity(null);
        }
    }

    public void releasePilotIfMatchingClient(int ballId) {
        if (this.pilotedBallId == ballId) {
            stopBallPilotClient(false);
        }
    }

    public void tickBallPilotClient() {
        if (this.pilotedBallId == -1 || !this.getSelf().level().isClientSide || !isPilotingBall()) {
            return;
        }
        SteelBallEntity ball = getPilotedBall();
        if (ball == null) {
            stopBallPilotClient(false);
            return;
        }
        ICamera cam = (ICamera) Minecraft.getInstance().gameRenderer.getMainCamera();
        if (cam.roundabout$getPovSwitch() != ball) {
            cam.roundabout$setEntity(ball);
        }
        if (ball.getYRot() != this.lastSentPilotYRot || ball.getXRot() != this.lastSentPilotXRot) {
            this.lastSentPilotYRot = ball.getYRot();
            this.lastSentPilotXRot = ball.getXRot();
            sendPilotRotationToServer(ball.getId(), this.lastSentPilotYRot, this.lastSentPilotXRot);
        }
    }

    public void tryStartBallPilotServer() {
        if (!(this.getSelf() instanceof Player player)) {
            return;
        }
        SteelBallEntity ball = SteelBallEntity.findPilotableScanBall(player);
        if (ball != null) {
            ball.enterPilotMode();
            this.pilotedBallId = ball.getId();
        }
    }

    public void stopBallPilotServer() {
        if (this.pilotedBallId == -1) {
            return;
        }
        Entity ent = this.getSelf().level().getEntity(this.pilotedBallId);
        this.pilotedBallId = -1;
        if (ent instanceof SteelBallEntity ball) {
            ball.launchFromPilot(ball.getLookAngle());
        }
    }

    public void clearPilotedBall(SteelBallEntity ball) {
        if (this.pilotedBallId == ball.getId()) {
            this.pilotedBallId = -1;
        }
    }

    public void applyPilotedBallRotationServer(int ballId, float yRot, float xRot) {
        if (this.pilotedBallId != ballId) {
            return;
        }
        Entity ent = this.getSelf().level().getEntity(ballId);
        if (ent instanceof SteelBallEntity ball
                && ball.getOwner() != null
                && ball.getOwner().getUUID().equals(this.getSelf().getUUID())
                && ball.isScanPiloted()) {
            float clampedX = Mth.clamp(xRot, -90.0F, 90.0F);
            ball.setYRot(yRot);
            ball.setXRot(clampedX);
            ball.yRotO = yRot;
            ball.xRotO = clampedX;
        }
    }

    public boolean isPilotingBall() {
        if (this.pilotedBallId == -1) {
            return false;
        }
        SteelBallEntity ball = getPilotedBall();
        if (this.getSelf().level().isClientSide) {
            int elapsed = this.getSelf().tickCount - this.pilotStartTick;
            boolean awaitingInitialSync = this.pilotStartTick != -1 && elapsed >= 0 && elapsed <= 10;
            boolean scanning = this.getSelf() instanceof Player player
                    && ((IFatePlayer) player).rdbt$getFatePowers() instanceof HallowedFate fate
                    && fate.isScanning();
            boolean valid = ball != null
                    && ball.isAlive()
                    && !ball.isRemoved()
                    && !ball.isNoPhysics()
                    && !ball.hasDealtDamage()
                    && ball.getScanPhase() != SteelBallEntity.SCAN_LAUNCHED
                    && (ball.getScanPhase() == SteelBallEntity.SCAN_PAUSED || awaitingInitialSync);
            if (!valid || (!ball.isScanPiloted() && !scanning && !awaitingInitialSync)) {
                stopBallPilotClient(false);
                return false;
            }
            return true;
        }
        boolean validServer = ball != null
                && ball.isAlive()
                && !ball.isRemoved()
                && !ball.isNoPhysics()
                && !ball.hasDealtDamage()
                && ball.getScanPhase() == SteelBallEntity.SCAN_PAUSED
                && ball.isScanPiloted();
        if (!validServer) {
            this.pilotedBallId = -1;
            return false;
        }
        return true;
    }

    public boolean isPilotingBall(SteelBallEntity ball) {
        return this.pilotedBallId == ball.getId();
    }

    @Nullable
    public SteelBallEntity getPilotedBall() {
        if (this.pilotedBallId == -1) {
            return null;
        }
        return this.getSelf().level().getEntity(this.pilotedBallId) instanceof SteelBallEntity ball
                ? ball
                : null;
    }

    // tells the server where the player is facing so the ball can go that way
    private void sendPilotRotationToServer(int ballId, float yRot, float xRot) {
        tryPosPowerPacket(UPDATE_PILOT_BALL_ROT, new Vec3(yRot, xRot, 0.0D));
    }

    // scan throw end

    // steel ball creation menu start

    private void tryOpenSteelBallMaker() {
        ((StandUser) this.getSelf()).roundabout$tryPower(STEEL_BALL_MAKER, true);
        tryPowerPacket(STEEL_BALL_MAKER);
    }

    private boolean openSteelBallMakerServer() {
        if (this.getSelf() instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new SimpleMenuProvider(
                    (containerId, playerInventory, p) -> new SpinSteelBallMakerMenu(containerId, playerInventory),
                    Component.translatable("container.roundabout.steel_ball_maker")
            ));
            return true;
        }
        return false;
    }

    // steel ball creation menu end

    // golden ratio start

    public void syncGoldenRatioClient(boolean active) {
        if (this.goldenRatioActive != active) {
            this.goldenRatioActive = active;
            if (this.self != null && this.self.level().isClientSide()) {
                tryIntPowerPacket(SET_GOLDEN_RATIO, active ? 1 : 0);
            }
        }
    }

    public boolean isGoldenRatioActive() {
        return this.goldenRatioActive;
    }

    public void setGoldenRatioActive(boolean active) {
        this.goldenRatioActive = active;
    }

    // golden ratio end

    // for spin hardening start

    private boolean executeSpinHardening() {
        if (this.self.level().isClientSide()) {
            return false;
        }

        boolean isCreative = this.self instanceof Player player && player.isCreative();
        if (!this.self.onGround()
                || inFlattenMode()
                || this.hardeningTicks > 0
                || ((TimeStop) this.self.level()).CanTimeStopEntity(this.self)
                || this.getStandUserSelf().roundabout$isPossessed()
                || (!isCreative && !consumeSpinDashCharge())) {
            return false;
        }

        cancelConsumableItem(this.getSelf());

        if (swapActiveDebuffs()) {
            playSoundIfPossible(this.self.level(), null, this.self.blockPosition(),
                    SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.9F, 1.15F);
            this.setPowerNone();
            return true;
        }

        this.setActivePower(SPIN_HARDENING);
        this.setAttackTimeDuring(0);
        this.hardeningTicks = SPIN_HARDENING_DURATION_TICKS;

        if (this.self.position() != null) {
            spawnDashVibrationEntity(this.self.position());
        }

        playSoundIfPossible(this.self.level(), null, this.self.blockPosition(),
                SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 0.9F, 1.25F);

        return true;
    }

    // for spin harden for the user specifically
    private void deflectNearbyProjectiles() {
        deflectProjectilesAround(this.self);
    }

    // to be used for nerve strike
    public static void deflectProjectilesAround(LivingEntity entity) {
        boolean isNerveStruck = entity instanceof SpinUser su && su.roundabout$isNerveStruck();
        AABB box = entity.getBoundingBox().inflate(SPIN_HARDENING_DEFLECT_RANGE);

        List<Projectile> projectiles = entity.level().getEntitiesOfClass(Projectile.class, box,
                proj -> !proj.isRemoved()
                        && !proj.onGround()
                        && !proj.noPhysics
                        && proj.getOwner() != entity
                        && !PowerTypes.isInADifferentExistence(entity, proj)
                        && !(proj instanceof WreckingBallSatelliteEntity sat
                        && (sat.isReturning() || (isNerveStruck && sat.isNerveStrikeEnabled()))));

        for (Projectile proj : projectiles) {
            Vec3 vel = proj.getDeltaMovement();
            if (vel.length() < 0.01D) {
                continue;
            }

            float yawOffsetDeg = (entity.getRandom().nextFloat() - 0.5F) * 110.0F;
            float yawRad = (entity.getYRot() + yawOffsetDeg) * ((float) Math.PI / 180.0F);
            double horizSpeed = 0.14D + entity.getRandom().nextDouble() * 0.18D;
            double dropSpeed = -0.18D - entity.getRandom().nextDouble() * 0.16D;

            Vec3 reflected = new Vec3(
                    -Mth.sin(yawRad) * horizSpeed,
                    dropSpeed,
                    Mth.cos(yawRad) * horizSpeed
            );
            Direction gravD = ((IGravityEntity) entity).roundabout$getGravityDirection();
            if (gravD != Direction.DOWN) {
                reflected = RotationUtil.vecPlayerToWorld(reflected, gravD);
            }

            proj.setDeltaMovement(reflected);
            if (proj instanceof WreckingBallSatelliteEntity sat) {
                sat.beginReturn();
            } else if (!(proj instanceof SteelBallEntity)) {
                proj.setOwner(entity);
            }
            proj.hasImpulse = true;
            proj.hurtMarked = true;

            if (proj instanceof AbstractHurtingProjectile hurting) {
                Vec3 powerDir = reflected.normalize().scale(0.1D);
                hurting.xPower = powerDir.x;
                hurting.yPower = powerDir.y;
                hurting.zPower = powerDir.z;
            }

            double horiz = Math.sqrt(reflected.x * reflected.x + reflected.z * reflected.z);
            proj.setYRot((float) (Mth.atan2(reflected.x, reflected.z) * (180.0D / Math.PI)));
            proj.setXRot((float) (Mth.atan2(reflected.y, horiz) * (180.0D / Math.PI)));
            proj.yRotO = proj.getYRot();
            proj.xRotO = proj.getXRot();

            entity.level().playSound(null, proj.blockPosition(),
                    SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 0.9F, 1.45F);
            MainUtil.sendParticlesIfPossible(entity, entity.level(), ParticleTypes.CRIT,
                    proj.getX(), proj.getY(), proj.getZ(),
                    6, 0.1D, 0.1D, 0.1D, 0.08D);
        }
    }

    private boolean isSwapCandidate(MobEffect effect, MobEffectInstance active, Map<MobEffect, MobEffect> swapMap) {
        if (active.isInfiniteDuration()) {
            return false;
        }
        MobEffect replacement = swapMap.get(effect);
        if (replacement == null || replacement == effect) {
            return false;
        }
        MobEffectInstance existingReplacement = this.self.getEffect(replacement);
        return existingReplacement == null || !existingReplacement.isInfiniteDuration();
    }

    // basically just tracks to see if any effects were added recently :thumbsup:
    private void updateRecentSwapEffects() {
        if (this.self == null || !this.self.isAlive()) {
            this.recentSwapEffects.clear();
            this.lastSeenEffects.clear();
            this.clientSwapIgnoreTicks.clear();
            return;
        }

        this.recentSwapEffects.entrySet().removeIf(entry -> {
            int next = entry.getValue() - 1;
            if (next <= 0) {
                return true;
            }
            entry.setValue(next);
            return false;
        });

        this.clientSwapIgnoreTicks.entrySet().removeIf(entry -> {
            int next = entry.getValue() - 1;
            if (next <= 0) {
                return true;
            }
            entry.setValue(next);
            return false;
        });

        Map<MobEffect, MobEffect> swapMap = getEffectSwap();
        Set<MobEffect> activeNow = new HashSet<>();

        for (MobEffectInstance active : this.self.getActiveEffects()) {
            MobEffect effect = active.getEffect();
            activeNow.add(effect);

            int duration = active.getDuration();
            int amplifier = active.getAmplifier();
            EffectSnapshot prev = this.lastSeenEffects.get(effect);
            boolean newlyAdded = (prev == null);
            boolean refreshed = prev != null
                    && !active.isInfiniteDuration()
                    && (amplifier > prev.amplifier() || duration > prev.duration() + 1);

            this.lastSeenEffects.put(effect, new EffectSnapshot(duration, amplifier));

            if (newlyAdded || refreshed) {
                if (this.clientSwapIgnoreTicks.remove(effect) != null) {
                    continue;
                }
                if (isSwapCandidate(effect, active, swapMap)) {
                    this.recentSwapEffects.put(effect, EFFECT_SWAP_WINDOW_TICKS);
                }
            }
        }

        this.lastSeenEffects.keySet().retainAll(activeNow);
        this.recentSwapEffects.keySet().retainAll(activeNow);
    }

    private void predictClientSwapEffects() {
        Map<MobEffect, MobEffect> swapMap = getEffectSwap();
        for (MobEffectInstance active : this.self.getActiveEffects()) {
            MobEffect effect = active.getEffect();
            if (!this.recentSwapEffects.containsKey(effect) || !isSwapCandidate(effect, active, swapMap)) {
                continue;
            }
            MobEffect replacement = swapMap.get(effect);
            this.clientSwapIgnoreTicks.put(replacement, CLIENT_SWAP_IGNORE_TICKS);
            this.recentSwapEffects.remove(effect);
        }
    }

    private boolean swapActiveDebuffs() {
        Map<MobEffect, MobEffect> swapMap = getEffectSwap();
        List<MobEffect> toRemove = new ArrayList<>();
        List<MobEffectInstance> toAdd = new ArrayList<>();

        for (MobEffectInstance active : this.self.getActiveEffects()) {
            MobEffect effect = active.getEffect();
            if (!this.recentSwapEffects.containsKey(effect) || !isSwapCandidate(effect, active, swapMap)) {
                continue;
            }
            MobEffect replacement = swapMap.get(effect);
            toRemove.add(effect);
            toAdd.add(new MobEffectInstance(
                    replacement,
                    active.getDuration(),
                    active.getAmplifier(),
                    active.isAmbient(),
                    active.isVisible(),
                    active.showIcon()
            ));
        }

        if (toAdd.isEmpty()) {
            return false;
        }

        for (MobEffect oldEffect : toRemove) {
            this.self.removeEffect(oldEffect);
            this.recentSwapEffects.remove(oldEffect);
            this.lastSeenEffects.remove(oldEffect);
        }
        for (MobEffectInstance newInst : toAdd) {
            this.self.addEffect(newInst);
            MobEffectInstance actual = this.self.getEffect(newInst.getEffect());
            if (actual != null) {
                this.lastSeenEffects.put(newInst.getEffect(),
                        new EffectSnapshot(actual.getDuration(), actual.getAmplifier()));
            }
        }

        return true;
    }

    // for spin hardening end

    // for backflip start

    public void tryBackflipClient() {
        boolean isCreative = this.self instanceof Player player && player.isCreative();
        if (this.self.onGround()
                && !inFlattenMode()
                && !((TimeStop) this.self.level()).CanTimeStopEntity(this.self)
                && !this.getStandUserSelf().roundabout$isPossessed()
                && (isCreative || getAvailableSpinDashCharges() == MAX_SPIN_DASH_CHARGES)) {

            if (!isCreative) {
                Arrays.fill(this.spinDashCooldowns, SPIN_DASH_RECHARGE_TICKS);
                this.spinDashSpamDelay = SPIN_DASH_SPAM_DELAY_TICKS;
                syncSpinDashGlobalCooldown();
            }

            if (this.self instanceof Player p) {
                ((IPlayerEntity) p).roundabout$setClientDodgeTime(0);
                p.getAbilities().flying = false;
            }

            StandUser su = this.getStandUserSelf();
            su.roundabout$setLeapTicks(su.roundabout$getMaxLeapTicks());
            su.roundabout$setLeapIntentionally(true);

            float yawRad = this.self.getYRot() * ((float) Math.PI / 180.0F);
            Vec3 backDir = new Vec3(-Mth.sin(yawRad), 0.0D, Mth.cos(yawRad));

            float upFactor = Mth.clamp(-this.self.getXRot() / 90.0F, 0.0F, 1.0F);
            double verticalVel = Mth.lerp(upFactor, 0.72D, 1.19D);
            double horizontalVel = Mth.lerp(upFactor, 0.92D, 0.35D);

            Vec3 launchVel = new Vec3(backDir.x * horizontalVel, verticalVel, backDir.z * horizontalVel);
            Direction gravD = ((IGravityEntity) this.self).roundabout$getGravityDirection();
            if (gravD != Direction.DOWN) {
                launchVel = RotationUtil.vecPlayerToWorld(launchVel, gravD);
            }

            this.self.setDeltaMovement(launchVel);
            this.self.hasImpulse = true;
            this.backflipAirborne = true;
            this.backflipGraceTicks = 3;

            ((StandUser) this.getSelf()).roundabout$tryPower(BACKFLIP, true);
            tryPowerPacket(BACKFLIP);
        }
    }

    private boolean executeBackflip() {
        if (this.self.level().isClientSide()) {
            return false;
        }

        boolean isCreative = this.self instanceof Player player && player.isCreative();
        if ((!this.self.onGround() && this.self.fallDistance >= 0.5F)
                || inFlattenMode()
                || ((TimeStop) this.self.level()).CanTimeStopEntity(this.self)
                || this.getStandUserSelf().roundabout$isPossessed()
                || (!isCreative && getAvailableSpinDashCharges() < MAX_SPIN_DASH_CHARGES)) {
            this.setPowerNone();
            return false;
        }

        if (!isCreative) {
            Arrays.fill(this.spinDashCooldowns, SPIN_DASH_RECHARGE_TICKS);
            this.spinDashSpamDelay = SPIN_DASH_SPAM_DELAY_TICKS;
            syncSpinDashGlobalCooldown();
        }

        this.setActivePower(BACKFLIP);
        this.setAttackTimeDuring(0);
        this.backflipAirborne = true;
        this.backflipGraceTicks = 3;

        StandUser su = this.getStandUserSelf();
        su.roundabout$setLeapTicks(su.roundabout$getMaxLeapTicks());
        su.roundabout$setLeapIntentionally(true);

        if (this.self instanceof Player p) {
            p.getAbilities().flying = false;
        }

        playSoundIfPossible(this.self.level(), null, this.self.blockPosition(),
                ModSounds.ANUBIS_BACKFLIP_EVENT, SoundSource.PLAYERS, 1.0F, 1.15F);

        if (!PowerTypes.isErasingTime(this.self)) {
            DustParticleOptions spinDust = new DustParticleOptions(SPIN_PARTICLE_COLOR, 1.25F);
            for (int i = 0; i < 16; i++) {
                double angle = i * (Math.PI * 2.0D / 16.0D);
                double ox = Math.cos(angle) * 0.75D;
                double oz = Math.sin(angle) * 0.75D;
                sendParticlesIfPossible(this.self.level(), spinDust,
                        this.self.getX() + ox, this.self.getY() + 0.15D, this.self.getZ() + oz,
                        1, 0.0D, 0.05D, 0.0D, 0.02D);
            }
        }

        return true;
    }

    @Override
    public Vector3f getLeapColor() {
        return SPIN_PARTICLE_COLOR;
    }

    // for backflip end

    // for dash start

    public int getAvailableSpinDashCharges() {
        int ready = 0;
        for (int cd : this.spinDashCooldowns) {
            if (cd <= 0) {
                ready++;
            }
        }
        return ready;
    }

    private boolean consumeSpinDashCharge() {
        for (int i = 0; i < MAX_SPIN_DASH_CHARGES; i++) {
            if (this.spinDashCooldowns[i] <= 0) {
                this.spinDashCooldowns[i] = SPIN_DASH_RECHARGE_TICKS;
                this.spinDashSpamDelay = SPIN_DASH_SPAM_DELAY_TICKS;
                syncSpinDashGlobalCooldown();
                return true;
            }
        }
        return false;
    }

    private void syncSpinDashGlobalCooldown() {
        if (getAvailableSpinDashCharges() > 0) {
            if (this.onCooldown(PowerIndex.GLOBAL_DASH)) {
                this.setCooldown(PowerIndex.GLOBAL_DASH, -1);
            }
            return;
        }

        int shortestRemaining = Integer.MAX_VALUE;
        for (int cd : this.spinDashCooldowns) {
            if (cd > 0 && cd < shortestRemaining) {
                shortestRemaining = cd;
            }
        }
        if (shortestRemaining != Integer.MAX_VALUE) {
            this.setCooldownMax(PowerIndex.GLOBAL_DASH, shortestRemaining, SPIN_DASH_RECHARGE_TICKS);
        }
    }

    @Override
    public void dash() {
        this.inputDash = true;
        if (!this.getSelf().level().isClientSide()) {
            return;
        }

        Options options = Minecraft.getInstance().options;
        if (this.getSelf().onGround() && !((TimeStop) this.getSelf().level()).CanTimeStopEntity(this.getSelf())
                && !this.getStandUserSelf().roundabout$isPossessed()
                && !inFlattenMode()
                && this.hardeningTicks <= 0
                && this.spinDashSpamDelay <= 0
                && !this.onCooldown(PowerIndex.GLOBAL_DASH)) {

            boolean isCreative = this.self instanceof Player player && player.isCreative();
            if (!isCreative && !consumeSpinDashCharge()) {
                return;
            }

            byte forward = 0;
            byte strafe = 0;
            if (options.keyUp.isDown()) forward++;
            if (options.keyDown.isDown()) forward--;
            if (options.keyLeft.isDown()) strafe++;
            if (options.keyRight.isDown()) strafe--;

            // spin hardening stuff
            if (forward == 0 && strafe == 0) {
                if (hasShiftableDebuff()) {
                    predictClientSwapEffects();
                    tryPowerPacket(SPIN_HARDENING);
                    return;
                }
                this.hardeningTicks = SPIN_HARDENING_DURATION_TICKS;
                this.self.setSprinting(false);
                this.self.setDeltaMovement(0.0D, Math.min(this.self.getDeltaMovement().y, 0.0D), 0.0D);
                ((StandUser) this.getSelf()).roundabout$tryPower(SPIN_HARDENING, true);
                tryPowerPacket(SPIN_HARDENING);
                return;
            }

            int degrees = (int) (this.getSelf().getYRot() % 360);
            int backwards = 0;

            if (strafe > 0 && forward == 0) {
                degrees -= 90;
                backwards = 1;
            } else if (strafe > 0 && forward > 0) {
                degrees -= 45;
                backwards = 2;
            } else if (strafe > 0) {
                degrees -= 135;
                backwards = -1;
            } else if (strafe < 0 && forward == 0) {
                degrees += 90;
                backwards = 3;
            } else if (strafe < 0 && forward > 0) {
                degrees += 45;
                backwards = 4;
            } else if (strafe < 0) {
                degrees += 135;
                backwards = -2;
            } else if (forward < 0) {
                degrees += 180;
                backwards = -3;
            }
            degrees %= 360;

            if (this.getSelf() instanceof Player) {
                ((IPlayerEntity) this.getSelf()).roundabout$setClientDodgeTime(0);
            }

            // weaker dash velocity
            MainUtil.takeUnresistableKnockbackWithY(this.getSelf(), SPIN_DASH_STRENGTH,
                    Mth.sin(degrees * ((float) Math.PI / 180)),
                    Mth.sin(-22 * ((float) Math.PI / 180)),
                    -Mth.cos(degrees * ((float) Math.PI / 180)));

            ((StandUser) this.getSelf()).roundabout$tryPower(PowerIndex.MOVEMENT, true);
            tryIntPowerPacket(PowerIndex.MOVEMENT, backwards);
        }
    }

    @Override
    public boolean setPowerMovement(int lastMove) {
        if (this.getSelf() instanceof Player player) {
            cancelConsumableItem(this.getSelf());
            this.setPowerNone();

            if (!this.getSelf().level().isClientSide()) {
                if (!player.isCreative() && !consumeSpinDashCharge()) {
                    return false;
                }

                ((IPlayerEntity) this.getSelf()).roundabout$setClientDodgeTime(0);
                ((IPlayerEntity) this.getSelf()).roundabout$setDodgeTime(0);
                if (this.storedInt < 0) {
                    ((IPlayerEntity) this.getSelf()).roundabout$SetPos(PlayerPosIndex.DODGE_BACKWARD);
                } else {
                    ((IPlayerEntity) this.getSelf()).roundabout$SetPos(PlayerPosIndex.DODGE_FORWARD);
                }

                // slight fall distance cushion when chaining hops
                if (this.self.fallDistance > 0.0F) {
                    this.self.fallDistance = Math.max(0.0F, this.self.fallDistance - 4.0F);
                }

                if (this.self.position() != null) {
                    spawnDashVibrationEntity(this.self.position());
                }

                int degrees = (int) (this.getSelf().getYRot() % 360);
                int offset = switch (this.storedInt) {
                    case 1 -> -90;
                    case 2 -> -45;
                    case -1 -> -135;
                    case 3 -> 90;
                    case 4 -> 45;
                    case -2 -> 135;
                    case -3 -> 180;
                    default -> 0;
                };
                degrees = (degrees + offset) % 360;

                if (!PowerTypes.isErasingTime(this.self)) {
                    for (int i = 0; i < 3; i++) {
                        float j = (i == 0) ? 0.15F : 0.08F;
                        int spreadDeg = degrees + (i == 1 ? -20 : (i == 2 ? 20 : 0));
                        Vec3 cvec = new Vec3(0, 0.1, 0);
                        Vec3 dvec = new Vec3(
                                Mth.sin(spreadDeg * ((float) Math.PI / 180)) * 0.22,
                                Mth.sin(-20 * ((float) Math.PI / 180)) * -j,
                                -Mth.cos(spreadDeg * ((float) Math.PI / 180)) * 0.22
                        );
                        Direction gravD = ((IGravityEntity) this.self).roundabout$getGravityDirection();
                        if (gravD != Direction.DOWN) {
                            cvec = RotationUtil.vecPlayerToWorld(cvec, gravD);
                            dvec = RotationUtil.vecPlayerToWorld(dvec, gravD);
                        }
                        sendParticlesIfPossible(this.self.level(), ParticleTypes.CLOUD,
                                this.getSelf().getX() + cvec.x, this.getSelf().getY() + cvec.y, this.getSelf().getZ() + cvec.z,
                                0, dvec.x, dvec.y, dvec.z, 0.65);
                    }
                }
            }
        }

        if (!this.getSelf().level().isClientSide()) {
            if (!playSoundIfPossible(this.self.level(), null, this.getSelf().blockPosition(),
                    ModSounds.DODGE_EVENT, SoundSource.PLAYERS, 1.1F, (float) (1.12 + (Math.random() * 0.06)))) {
                if (this.self instanceof ServerPlayer sp) {
                    S2CPacketUtil.sendPlaySoundPacket(sp, this.self.getId(), StandPowers.DODGE_NOISE);
                }
            }
        }
        return true;
    }

    private void spawnDashVibrationEntity(Vec3 groundPos) {
        SpinDashVibrationEntity vibration = new SpinDashVibrationEntity(ModEntities.SPIN_DASH_VIBRATION, this.self.level());
        vibration.setOwner(this.self);
        vibration.setPos(groundPos.x, groundPos.y, groundPos.z);
        this.self.level().addFreshEntity(vibration);
    }

    // for dash end

    // throw config start

    private void tryOpenThrowSelect() {
        ClientUtil.openThrowSelect(isHoldingWreckingBallSpecifically());
    }

    public void spinConfigPacket() {
        throwConfig = ConfigManager.getClientConfig().dynamicSettings.spinThrowConfig;
        tryIntPowerPacket(THROW_CONFIG, throwConfig);
    }

    public int getThrowConfig() {
        return this.throwConfig;
    }

    public boolean isThrowOptionEnabled(SpinThrowOptions option) {
        return option != null && option.isEnabled(this.throwConfig);
    }

    // throw config end

    // spin flatten start

    private void trySpinFlatten() {
        ((StandUser) this.getSelf()).roundabout$tryPower(SPIN_FLATTEN, true);
        tryPowerPacket(SPIN_FLATTEN);
    }

    private void executeSpinFlatten() {
        if (self.onGround()) {
            if (!this.self.level().isClientSide()) {
                toggleFlatten(true);
            }
        }
    }

    private void toggleFlatten(boolean toggle) {
        if (!toggle && MainUtil.isSqueezingThroughBars(this.self)) {
            return;
        }
        if (!toggle) {
            this.flattenSensorActive = false;
            this.sensedNoiseEntities.clear();
            if (this.self.level() instanceof ServerLevel serverLevel && this.flattenEventListener != null) {
                this.flattenEventListener.remove(serverLevel);
                this.flattenEventListener = null;
            }
            if (MainUtil.isHumanoid(this.self)) {
                ((StandUser) this.self).rdbt$SetCrawlTicks(0);
            }
            this.setPowerNone();
            if (inFlattenMode()) {
                //setCooldown(PowerIndex.SKILL_3, ClientNetworking.getAppropriateConfig().diverDownSettings.diverZipCooldown);
            }
        }
        if (!this.self.level().isClientSide()) {
            // test message, comment out when done
            /*
             * if (this.getSelf() instanceof ServerPlayer serverPlayer) {
             * serverPlayer.displayClientMessage(Component.literal("it's zipping time"),
             * false);
             * }
             */
            boolean getTog = getStandUserSelf().roundabout$getSpinFlattenToggle();
            if (toggle != getTog) {
                if (toggle) {
                    // put sound here
                    playSoundIfPossible(self.level(), null, this.self.blockPosition(),
                            ModSounds.DIVER_DOWN_TRANSFER_EVENT,
                            SoundSource.PLAYERS, 0.9F, 1.2F);
                } else {
                    // put sound here
                    playSoundIfPossible(self.level(), null, this.self.blockPosition(),
                            ModSounds.DIVER_DOWN_DIVE_EVENT,
                            SoundSource.PLAYERS, 0.5F, 1.3F);
                }
            }
        }
        getStandUserSelf().roundabout$setSpinFlattenToggle(toggle);
    }

    public boolean inFlattenMode() {
        return getStandUserSelf().roundabout$getSpinFlattenToggle();
    }

    public boolean flattenTarget(Player target) {
        if (this.self == null || this.self.level().isClientSide() || !inFlattenMode() || !(target.isShiftKeyDown() || target.isCrouching())) {
            return false;
        }
        StandUser targetUser = (StandUser) target;
        if (!targetUser.roundabout$getSpinFlattenToggle() && target.onGround()) {
            if (MainUtil.isHumanoid(target)) {
                target.setSprinting(false);
                targetUser.rdbt$SetCrawlTicks(5);
            }
            targetUser.roundabout$setSpinFlattenToggle(true);
            // put sound here
            playSoundIfPossible(target.level(), null, target.blockPosition(),
                    ModSounds.DIVER_DOWN_TRANSFER_EVENT,
                    SoundSource.PLAYERS, 0.9F, 1.2F);
            return true;
        }
        return false;
    }

    @Override
    public void serverQueried3() {
        if (self instanceof ServerPlayer) {
            toggleFlatten(false);
        }
    }

    public void addSensedEntityClient(int entityId) {
        if (this.self != null && this.self.level().isClientSide() && this.flattenSensorActive) {
            this.sensedNoiseEntities.put(entityId, this.self.level().getGameTime() + NOISE_HIGHLIGHT_TICKS);
        }
    }

    @Override
    public boolean highlightsEntity(Entity entity, Player player) {
        if (this.flattenSensorActive && entity instanceof LivingEntity && entity != this.self) {
            return this.sensedNoiseEntities.containsKey(entity.getId());
        }
        return super.highlightsEntity(entity, player);
    }

    @Override
    public int highlightsEntityColor(Entity entity, Player player) {
        if (this.flattenSensorActive && this.sensedNoiseEntities.containsKey(entity.getId())) {
            return 0xa1e269;
        }
        return super.highlightsEntityColor(entity, player);
    }

    private class FlattenVibrationListener implements GameEventListener {
        private final PositionSource positionSource = new EntityPositionSource(SpinGeneralPowers.this.self, 0.2F);

        @Override
        public PositionSource getListenerSource() {
            return this.positionSource;
        }

        @Override
        public int getListenerRadius() {
            return (int) FLATTEN_SENSOR_RANGE;
        }

        @Override
        public DeliveryMode getDeliveryMode() {
            return DeliveryMode.BY_DISTANCE;
        }

        @Override
        public boolean handleGameEvent(ServerLevel level, GameEvent event, GameEvent.Context context, Vec3 eventPos) {
            if (!inFlattenMode() || !flattenSensorActive || self == null || !self.isAlive()) {
                return false;
            }

            if (!event.is(GameEventTags.VIBRATIONS)) {
                return false;
            }

            Entity source = context.sourceEntity();
            if (source instanceof Projectile proj && proj.getOwner() != null) {
                source = proj.getOwner();
            }

            if (!(source instanceof LivingEntity target) || target == self || !target.isAlive() || target.isSpectator()) {
                return false;
            }

            if (event.is(GameEventTags.IGNORE_VIBRATIONS_SNEAKING) && target.isSteppingCarefully()) {
                return false;
            }

            Vec3 listenerPos = self.position().add(0.0D, 0.2D, 0.0D);
            if (listenerPos.distanceToSqr(eventPos) > FLATTEN_SENSOR_RANGE * FLATTEN_SENSOR_RANGE) {
                return false;
            }
            if (isVibrationOccluded(level, listenerPos, eventPos)) {
                return false;
            }

            long now = level.getGameTime();
            Long existingExpiry = sensedNoiseEntities.get(target.getId());
            if (existingExpiry == null || (existingExpiry - now) < (NOISE_HIGHLIGHT_TICKS - 5)) {
                sensedNoiseEntities.put(target.getId(), now + NOISE_HIGHLIGHT_TICKS);
                if (self instanceof ServerPlayer serverPlayer) {
                    S2CPacketUtil.sendGenericIntToClientPacket(serverPlayer, PacketDataIndex.S2C_SPIN_ADD_SENSED_ENTITY, target.getId());
                }
            }
            return true;
        }
    }

    private static boolean isVibrationOccluded(Level level, Vec3 listenerPos, Vec3 eventPos) {
        Vec3 from = new Vec3(
                Mth.floor(listenerPos.x) + 0.5D,
                Mth.floor(listenerPos.y) + 0.5D,
                Mth.floor(listenerPos.z) + 0.5D
        );
        Vec3 to = new Vec3(
                Mth.floor(eventPos.x) + 0.5D,
                Mth.floor(eventPos.y) + 0.5D,
                Mth.floor(eventPos.z) + 0.5D
        );

        for (Direction direction : Direction.values()) {
            Vec3 nudged = from.relative(direction, 1.0E-5F);
            if (level.isBlockInLine(new ClipBlockStateContext(
                    nudged,
                    to,
                    state -> state.is(BlockTags.OCCLUDES_VIBRATION_SIGNALS)
            )).getType() != HitResult.Type.BLOCK) {
                return false;
            }
        }
        return true;
    }

    // spin flatten end

    // for boomerang throw start

    public void syncBoomerangHoldClient(boolean holding) {
        if (this.holdingBoomerangAttack != holding) {
            this.holdingBoomerangAttack = holding;
            if (this.self != null && this.self.level().isClientSide()) {
                tryIntPowerPacket(SET_BOOMERANG_HOLD, holding ? 1 : 0);
            }
        }
    }

    public boolean isHoldingBoomerangAttack() {
        return this.holdingBoomerangAttack;
    }

    public void setActiveBoomerang(SteelBallEntity ball) {
        this.activeBoomerangUUID = ball != null ? ball.getUUID() : null;
    }

    public boolean isActiveBoomerang(SteelBallEntity ball) {
        return ball != null && this.activeBoomerangUUID != null && this.activeBoomerangUUID.equals(ball.getUUID());
    }

    public void setActiveBoomerang(SpinThrownItemEntity item) {
        this.activeBoomerangUUID = item != null ? item.getUUID() : null;
    }

    public boolean isActiveBoomerang(SpinThrownItemEntity item) {
        return item != null && this.activeBoomerangUUID != null && this.activeBoomerangUUID.equals(item.getUUID());
    }

    public void clearActiveBoomerang(SpinThrownItemEntity item) {
        if (item != null && this.activeBoomerangUUID != null && this.activeBoomerangUUID.equals(item.getUUID())) {
            this.activeBoomerangUUID = null;
            this.holdingBoomerangAttack = false;
        }
    }

    public void clearActiveBoomerang(SteelBallEntity ball) {
        if (ball != null && this.activeBoomerangUUID != null && this.activeBoomerangUUID.equals(ball.getUUID())) {
            this.activeBoomerangUUID = null;
            this.holdingBoomerangAttack = false;
        }
    }

    public boolean isControllingBoomerang() {
        if (this.self == null || this.activeBoomerangUUID == null) {
            return false;
        }
        if (this.self.level() instanceof ServerLevel serverLevel) {
            Entity ent = serverLevel.getEntity(this.activeBoomerangUUID);
            if ((ent instanceof SteelBallEntity ball && ball.isAlive() && ball.isBoomerangControllable())
                    || (ent instanceof SpinThrownItemEntity item && item.isAlive() && item.isBoomerangControllable())) {
                return true;
            }
            this.activeBoomerangUUID = null;
            return false;
        }
        AABB search = this.self.getBoundingBox().inflate(96.0D);
        for (SteelBallEntity ball : this.self.level().getEntitiesOfClass(SteelBallEntity.class, search)) {
            if (this.activeBoomerangUUID.equals(ball.getUUID()) && ball.isAlive() && ball.isBoomerangControllable()) {
                return true;
            }
        }
        for (SpinThrownItemEntity item : this.self.level().getEntitiesOfClass(SpinThrownItemEntity.class, search)) {
            if (this.activeBoomerangUUID.equals(item.getUUID()) && item.isAlive() && item.isBoomerangControllable()) {
                return true;
            }
        }
        this.activeBoomerangUUID = null;
        return false;
    }

    // for boomerang throw end

    // steel ball spin state start

    public boolean isBallSpinning() {
        return this.self != null
                && this.self.isUsingItem()
                && this.self.getUseItem().getItem() instanceof SteelBallItem;
    }

    public byte getSelectedThrowType() {
        return this.selectedThrowType;
    }

    public boolean isHoldingSteelBall() {
        return this.self != null
                && (this.self.getMainHandItem().getItem() instanceof SteelBallItem
                || this.self.getOffhandItem().getItem() instanceof SteelBallItem);
    }

    public boolean isHoldingWreckingBallSpecifically() {
        return this.self != null
                && (this.self.getMainHandItem().getItem() instanceof WreckingBallItem
                || this.self.getOffhandItem().getItem() instanceof WreckingBallItem);
    }

    public void setBallSpinning(boolean spinning) {
        this.ballSpinning = spinning;
        if (this.self != null && this.self.level().isClientSide()) {
            tryIntPowerPacket(SET_BALL_SPINNING, spinning ? 1 : 0);
        }
    }

    private void selectThrowTypeClient(byte throwType) {
        byte nextType = throwType;
        this.selectedThrowType = nextType;
        tryIntPowerPacket(SELECT_THROW_TYPE, nextType);
    }

    // steel ball spin state end

    // spin vortex start

    private void trySpinVortex() {
        ((StandUser) this.getSelf()).roundabout$tryPower(SPIN_VORTEX, true);
        tryPowerPacket(SPIN_VORTEX);
    }

    private boolean executeSpinVortex() {
        if (this.self.level().isClientSide()) {
            return false;
        }

        float dist = 6.0F;
        float halfReach = dist * 0.5F;
        Vec3 vortexCenter = DamageHandler.getRayPoint(this.self, halfReach);
        Vec3 forwardPoint = DamageHandler.getRayPoint(this.self, dist);

        BlockPos feetPos = this.self.blockPosition();
        BlockPos belowPos = BlockPos.containing(this.self.getX(), this.self.getY() - 0.2, this.self.getZ());
        boolean hasWaterBeneath = this.self.isInWater()
                || this.self.level().getFluidState(feetPos).is(FluidTags.WATER)
                || this.self.level().getFluidState(belowPos).is(FluidTags.WATER);

        List<Entity> entities = DamageHandler.genHitbox(this.self, vortexCenter.x, vortexCenter.y,
                vortexCenter.z, halfReach, halfReach, halfReach);
        Direction gravD = ((IGravityEntity) this.self).roundabout$getGravityDirection();

        if (hasWaterBeneath) {
            playSoundIfPossible(this.self.level(), this.getSelf(), SoundEvents.PLAYER_SPLASH_HIGH_SPEED, SoundSource.PLAYERS, 0.9F, 1.3F);

            for (int i = 0; i < 24; i++) {
                double angle = i * (Math.PI * 2.0 / 24.0);
                double radius = 1.0 + (i % 3) * 0.8;
                double px = vortexCenter.x + Math.cos(angle) * radius;
                double pz = vortexCenter.z + Math.sin(angle) * radius;
                sendParticlesIfPossible(this.self.level(), ParticleTypes.BUBBLE, px, vortexCenter.y, pz, 2, 0.1, 0.4, 0.1, 0.08);
                sendParticlesIfPossible(this.self.level(), ParticleTypes.SPLASH, px, vortexCenter.y + 0.3, pz, 2, 0.1, 0.3, 0.1, 0.08);
            }

            for (Entity value : entities) {
                if (value == this.self || value.isRemoved() || PowerTypes.isInADifferentExistence(this.self, value)) {
                    continue;
                }

                Vec2 lookVec = new Vec2(getLookAtEntityYaw(this.self, value), getLookAtEntityPitch(this.self, value));
                if (gravD != Direction.DOWN) {
                    lookVec = RotationUtil.rotPlayerToWorld(lookVec.x, lookVec.y, gravD);
                }
                if (angleDistance(lookVec.x, (this.self.getYHeadRot() % 360f)) > 45 || angleDistance(lookVec.y, this.self.getXRot()) > 45) {
                    continue;
                }

                if (value instanceof Projectile proj
                        && proj.getOwner() != this.self
                        && !(value instanceof Fireball)
                        && !(value instanceof UnburnableProjectile)
                        && !(value instanceof AbstractArrow aa && ((IAbstractArrowAccess) aa).roundabout$GetPickupItem() != null
                        && ((IAbstractArrowAccess) aa).roundabout$GetPickupItem().getItem().canBeDepleted())) {
                    sendParticlesIfPossible(this.self.level(), ParticleTypes.BUBBLE_POP, value.getX(), value.getY(), value.getZ(), 10, 0.1, 0.1, 0.1, 0.03);
                    if (value instanceof GasolineSplatterEntity || value instanceof GasolineCanEntity) {
                        MainUtil.gasExplode(null, (ServerLevel) value.level(), value.getOnPos(), 0, 2, 4, MainUtil.gasDamageMultiplier() * 5);
                    }
                    value.discard();
                } else if (value instanceof LivingEntity le && !value.isInvulnerable()) {
                    if (!MainUtil.isKnockbackImmune(le)) {
                        takeDeterminedKnockbackWithY(this.self, value, 1.1F);
                    }
                    if (value.distanceTo(this.self) <= 3.5F) {
                        if (value.hurt(ModDamageTypes.of(self.level(), ModDamageTypes.SPIN, this.self), 2.0F)) {
                            MainUtil.makeBleed(le, 0, 120, this.self);
                        }
                    }
                }
            }
        } else {
            playSoundIfPossible(this.self.level(), this.getSelf(), ModSounds.INHALE_EVENT, SoundSource.PLAYERS, 0.6F, 1.3F);

            for (int i = 0; i < 16; i++) {
                double random = (Math.random() * 1.8) - 0.9;
                double random2 = (Math.random() * 1.8) - 0.9;
                double random3 = (Math.random() * 1.8) - 0.9;
                sendParticlesIfPossible(this.self.level(), ModParticles.VACUUM, forwardPoint.x + random,
                        forwardPoint.y + random2, forwardPoint.z + random3,
                        0,
                        (this.self.getEyePosition().x - forwardPoint.x) * 1.2F,
                        (this.self.getEyePosition().y - forwardPoint.y) * 1.2F,
                        (this.self.getEyePosition().z - forwardPoint.z) * 1.2F,
                        0.08);
            }

            for (Entity value : entities) {
                if (value == this.self || value.isRemoved() || value.isInvulnerable() || PowerTypes.isInADifferentExistence(this.self, value)) {
                    continue;
                }

                Vec2 lookVec = new Vec2(getLookAtEntityYaw(this.self, value), getLookAtEntityPitch(this.self, value));
                if (gravD != Direction.DOWN) {
                    lookVec = RotationUtil.rotPlayerToWorld(lookVec.x, lookVec.y, gravD);
                }
                if (angleDistance(lookVec.x, (this.self.getYHeadRot() % 360f)) <= 50 && angleDistance(lookVec.y, this.self.getXRot()) <= 50) {
                    if (value instanceof LivingEntity le && !(value instanceof Projectile) && !MainUtil.isKnockbackImmune(le)) {
                        float degrees = Mth.wrapDegrees(getLookAtEntityYaw(this.getSelf(), value) - 180);
                        Vec2 pullVec = new Vec2(Mth.sin(degrees * ((float) Math.PI / 180)),
                                -Mth.cos(degrees * ((float) Math.PI / 180)));
                        if (gravD != Direction.DOWN) {
                            pullVec = RotationUtil.rotPlayerToWorld(pullVec.x, pullVec.y, gravD);
                        }
                        MainUtil.knockbackWithoutBumpUp(value, 0.35, pullVec.x, pullVec.y);
                    }
                }
            }
        }

        this.setPowerNone();
        return true;
    }

    // spin vortex end

    // air distortion start

    private void tryAirDistortion() {
        ((StandUser) this.getSelf()).roundabout$tryPower(AIR_DISTORTION, true);
        tryPowerPacket(AIR_DISTORTION);
    }

    private boolean executeAirDistortion() {
        if (this.self.level().isClientSide()) {
            return false;
        }

        Vec3 chestPos = new Vec3(this.self.getX(), this.self.getY() + 1.2D, this.self.getZ());
        Vec3 spawnPos = chestPos.add(this.self.getLookAngle().scale(1.3D));
        AirLensEntity airLens = new AirLensEntity(this.self.level(), spawnPos.x, spawnPos.y, spawnPos.z, 7F, 400);

        if(this.self.level().addFreshEntity(airLens)){
            // confuses nearby mobs
            AABB searchBox = this.self.getBoundingBox().inflate(15);
            for (Entity target : this.self.level().getEntitiesOfClass(LivingEntity.class, searchBox,
                    e -> e != this.self
                            && !PowerTypes.isInADifferentExistence(e, this.self)
                            && e.isAlive()
                            && !MainUtil.isBossMob(e)
                            && !(e instanceof Player)
                            && !(e instanceof AbstractSkeleton))) {
                if (!MainUtil.blockConfusionTicks(target)) {
                    ((IMob) target).roundabout$setConfusionTicks(20);
                }
            }
            this.setPowerNone();
            return true;
        }

        this.setPowerNone();
        return false;
    }

    // air distortion end

    // technician mining move thing start

    private void tryTechnicianThrow() {
        ((StandUser) this.getSelf()).roundabout$tryPower(TECHNICIAN_THROW, true);
        tryPowerPacket(TECHNICIAN_THROW);
    }

    private boolean executeTechnicianThrow() {
        if (this.self.level().isClientSide()) {
            return false;
        }

        if (this.self.level() instanceof ServerLevel serverLevel && activeTechBallUUID != null) {
            if (serverLevel.getEntity(activeTechBallUUID) instanceof SteelBallEntity existingBall && existingBall.isAlive()) {
                if (!existingBall.isRetracting()) {
                    existingBall.retractTechnicianBall();
                    playSoundIfPossible(this.self.level(), this.getSelf(), ModSounds.HARPOON_THROW_EVENT, SoundSource.PLAYERS, 0.8F, 1.35F);
                }
                this.setPowerNone();
                return true;
            }
            activeTechBallUUID = null;
        }

        TakenSteelBall taken = takeSteelBallFromInventory();
        ItemStack ballStack = taken.stack();
        if (!ballStack.isEmpty()) {
            SteelBallEntity steelBall = ballStack.getItem() instanceof WreckingBallItem
                    ? new WreckingBallEntity(this.self.level(), this.self, ballStack)
                    : new SteelBallEntity(this.self.level(), this.self, ballStack);
            steelBall.setTechnicianMode(true);
            steelBall.setReturnSlot(taken.slot());
            steelBall.isThrown = true;
            steelBall.shootFromRotation(this.self, this.self.getXRot(), this.self.getYRot(), 0.0F, 1.35F, 0.25F);

            this.self.level().addFreshEntity(steelBall);
            this.activeTechBallUUID = steelBall.getUUID();
            this.self.swing(InteractionHand.MAIN_HAND, true);
            playSoundIfPossible(this.self.level(), this.getSelf(), ModSounds.HARPOON_THROW_EVENT, SoundSource.PLAYERS, 1.0F, 1.15F);

            this.setPowerNone();
            return true;
        }

        this.setPowerNone();
        return false;
    }

    private TakenSteelBall takeSteelBallFromInventory() {
        if (!(this.self instanceof Player player)) {
            return TakenSteelBall.EMPTY;
        }

        Inventory inv = player.getInventory();
        int foundSlot = -1;

        if (inv.getItem(inv.selected).getItem() instanceof SteelBallItem) {
            foundSlot = inv.selected;
        } else if (inv.getItem(40).getItem() instanceof SteelBallItem) {
            foundSlot = 40;
        } else {
            for (int i = 0; i < inv.items.size(); i++) {
                if (inv.items.get(i).getItem() instanceof SteelBallItem) {
                    foundSlot = i;
                    break;
                }
            }
        }

        if (foundSlot == -1) {
            return TakenSteelBall.EMPTY;
        }

        ItemStack slotStack = inv.getItem(foundSlot);
        ItemStack taken = slotStack.copyWithCount(1);
        if (!player.getAbilities().instabuild) {
            slotStack.shrink(1);
            inv.setChanged();
        }
        return new TakenSteelBall(taken, foundSlot);
    }

    private record TakenSteelBall(ItemStack stack, int slot) {
        static final TakenSteelBall EMPTY = new TakenSteelBall(ItemStack.EMPTY, -1);
    }

    // checks inventory for a steel ball
    private boolean hasSteelBallInInventory() {
        if ((this.getSelf()) instanceof Player PE) {
            for (int i = 0; i < PE.getInventory().getContainerSize(); i++) {
                // gets the inventory slet and checks if it's a steel ball
                ItemStack invStack = PE.getInventory().getItem(i);
                if (invStack.is(ModItems.STEEL_BALL) || invStack.is(ModItems.WRECKING_BALL)) {
                    return true;
                }
            }
        }
        return false;
    }

    // technician mining move thing end

    // path selection start

    private boolean executeSelectPath(byte path) {
        if (this.self.level().isClientSide()) {
            return false;
        }
        if (this.self instanceof Player player) {
            SpinData spinData = ((IPlayerEntity) player).rdbt$getSpinData();
            if (spinData.selectPath(path)) {
                playSoundIfPossible(this.self.level(), this.getSelf(), SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.PLAYERS, 0.8F, 1.0F);
                S2CPacketUtil.beamSpinData(player);
                this.setPowerNone();
                return true;
            }
        }
        this.setPowerNone();
        return false;
    }

    public SpinData getSpinData() {
        if (self instanceof Player player) {
            return ((IPlayerEntity) player).rdbt$getSpinData();
        }
        return new SpinData(self.level());
    }

    // path selection end

    // item throw start

    private void tryItemThrow() {
        ((StandUser) this.getSelf()).roundabout$tryPower(ITEM_THROW, true);
        tryPowerPacket(ITEM_THROW);
    }

    // look at SpinThrowRegistry to add more stuff
    private boolean executeItemThrow() {
        if (this.self.level().isClientSide()) {
            return false;
        }
        if (this.self instanceof Player player && this.getActivePower() == ITEM_PRIME) {
            if (this.getAttackTimeDuring() < PRIME_STARTUP_TICKS || player.getInventory().selected != this.primedSlot) {
                return false;
            }
        }

        ItemStack heldItem = this.self.getMainHandItem();
        if (!SpinThrowRegistry.isValid(heldItem)) {
            cancelItemPrime(-1);
            return false;
        }

        byte throwType = this.getActivePower() == ITEM_PRIME ? this.selectedThrowType : THROW_STRAIGHT;
        if (throwType != THROW_STRAIGHT && throwType != THROW_BOOMERANG && throwType != THROW_SPIRAL) {
            throwType = THROW_STRAIGHT;
        }

        Item thrownItem = heldItem.getItem();
        SpinThrownItemEntity thrown = SpinThrowRegistry.spawnThrownItem(this.self, heldItem, throwType);
        if (thrown != null) {
            if (throwType == THROW_BOOMERANG) {
                this.setActiveBoomerang(thrown);
            }
            this.self.swing(InteractionHand.MAIN_HAND, true);
            playSoundIfPossible(this.self.level(), this.getSelf(), ModSounds.SPIN_ITEM_THROW_EVENT, SoundSource.PLAYERS, 0.9F, 1F);

            if (this.self instanceof Player player) {
                SpinData spinData = ((IPlayerEntity) player).rdbt$getSpinData();
                if (spinData.recordThrownItem(thrownItem)) {
                    if (spinData.canLearnPaths()) {
                        playSoundIfPossible(this.self.level(), this.getSelf(), ModSounds.LEVELUP_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                    S2CPacketUtil.beamSpinData(player);
                }
            }

            if (!(this.self instanceof Player player && player.isCreative())) {
                heldItem.shrink(1);
            }
            cancelItemPrime(-10);
            return true;
        }

        cancelItemPrime(-1);
        return false;
    }

    // checks to see if the player is holding a valid item to throw
    private boolean canItemThrow() {
        return SpinThrowRegistry.isValid(this.self.getMainHandItem());
    }

    public boolean isPrimingItem() {
        return this.getActivePower() == ITEM_PRIME
                && this.self instanceof Player
                && SpinThrowRegistry.isValid(this.self.getMainHandItem());
    }

    public boolean isSpinThrowPrimed() {
        return this.isBallSpinning() || this.isPrimingItem();
    }

    private void tryPrimeItemClient() {
        if (!(this.self instanceof Player player)) {
            return;
        }
        if (isControllingBoomerang()) {
            return;
        }
        if (SpinThrowRegistry.isValid(player.getMainHandItem())) {
            int slot = player.getInventory().selected;
            this.primedSlot = slot;
            ((StandUser) this.self).roundabout$tryIntPower(ITEM_PRIME, true, slot);
            tryIntPowerPacket(ITEM_PRIME, slot);
        }
    }

    private boolean executePrimeItem() {
        if (!(this.self instanceof Player player) || this.primedSlot < 0 || this.primedSlot >= 9) {
            this.setPowerNone();
            return false;
        }
        ItemStack slotStack = player.getInventory().getItem(this.primedSlot);
        if (!SpinThrowRegistry.isValid(slotStack)) {
            this.setPowerNone();
            return false;
        }
        this.setActivePower(ITEM_PRIME);
        this.setAttackTimeDuring(0);
        if (!this.self.level().isClientSide()) {
            this.syncActivePower();
        }
        return true;
    }

    private void cancelItemPrime(int nextAtd) {
        this.primedSlot = -1;
        this.setActivePower(PowerIndex.NONE);
        this.setAttackTimeDuring(nextAtd);
        if (!this.self.level().isClientSide() && this.self instanceof ServerPlayer sp) {
            S2CPacketUtil.sendGenericIntToClientPacket(sp, PacketDataIndex.S2C_INT_ATD, nextAtd);
            this.syncActivePower();
        }
    }

    // item throw end

    // levels start

    public float getLevelMultiplier() {
        //TODO: switch out the stand config for a spin config
        return 1;
        //return (float) (ClientNetworking.getAppropriateConfig().standLevelingSettings.standExperienceNeededForLevelupMultiplier * 0.01);
    }

    public int getExpForLevelUp(int currentLevel) {
        int amt;
        if (currentLevel <= 1) {
            amt = 100;
        } else {
            amt = (100 + ((currentLevel - 1) * 35));
        }
        //amt = (int) (amt * getLevelMultiplier());
        return amt;
    }

    public void addSpinExp(int amt) {
        if (!self.level().isClientSide() && self instanceof Player pl && amt > 0) {
            SpinData sdata = getSpinData();
            boolean leveledUp = false;

            if (sdata.activePath == SpinData.PATH_DOCTOR && sdata.doctorLevel < SpinData.doctorMaxLevel) {
                sdata.doctorExp += amt;
                while (sdata.doctorLevel < SpinData.doctorMaxLevel && sdata.doctorExp >= getExpForLevelUp(sdata.doctorLevel)) {
                    sdata.doctorExp -= getExpForLevelUp(sdata.doctorLevel);
                    sdata.doctorLevel += 1;
                    leveledUp = true;
                }
                if (sdata.doctorLevel >= SpinData.doctorMaxLevel) {
                    sdata.doctorExp = 0;
                }
            } else if (sdata.activePath == SpinData.PATH_TECHNICIAN && sdata.technicianLevel < SpinData.technicianMaxLevel) {
                sdata.technicianEXP += amt;
                while (sdata.technicianLevel < SpinData.technicianMaxLevel && sdata.technicianEXP >= getExpForLevelUp(sdata.technicianLevel)) {
                    sdata.technicianEXP -= getExpForLevelUp(sdata.technicianLevel);
                    sdata.technicianLevel += 1;
                    leveledUp = true;
                }
                if (sdata.technicianLevel >= SpinData.technicianMaxLevel) {
                    sdata.technicianEXP = 0;
                }
            } else if (sdata.activePath == SpinData.PATH_KNIGHT && sdata.knightLevel < SpinData.knightMaxLevel) {
                sdata.knightExp += amt;
                while (sdata.knightLevel < SpinData.knightMaxLevel && sdata.knightExp >= getExpForLevelUp(sdata.knightLevel)) {
                    sdata.knightExp -= getExpForLevelUp(sdata.knightLevel);
                    sdata.knightLevel += 1;
                    leveledUp = true;
                }
                if (sdata.knightLevel >= SpinData.knightMaxLevel) {
                    sdata.knightExp = 0;
                }
            } else {
                return;
            }

            if (leveledUp) {
                playSoundIfPossible(this.self.level(), this.getSelf(), ModSounds.LEVELUP_EVENT, SoundSource.PLAYERS, 1.0F, 1.0F);
            }
            S2CPacketUtil.beamSpinData(pl);
        }
    }

    // levels end

    // icons start

    @Override
    public void drawOtherGUIElements(Font font, GuiGraphics context, float delta, int mouseX, int mouseY, int i, int j, ResourceLocation rl) {
        SpinData sdata = getSpinData();

        if (!sdata.canLearnPaths()) {
            return;
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        ResourceLocation tex = PowerInventoryScreen.POWER_INVENTORY_LOCATION_2;

        drawSpinPathSquare(context, tex, mouseX, mouseY,
                i + PATH_START_X, j + PATH_Y, DOCTOR_U,
                sdata.activePath == SpinData.PATH_DOCTOR,
                "text.roundabout.spin.path.doctor",
                sdata.doctorExp, sdata.doctorLevel, SpinData.doctorMaxLevel);

        drawSpinPathSquare(context, tex, mouseX, mouseY,
                i + PATH_START_X + PATH_STEP_X, j + PATH_Y, TECH_U,
                sdata.activePath == SpinData.PATH_TECHNICIAN,
                "text.roundabout.spin.path.technician",
                sdata.technicianEXP, sdata.technicianLevel, SpinData.technicianMaxLevel);

        drawSpinPathSquare(context, tex, mouseX, mouseY,
                i + PATH_START_X + (PATH_STEP_X * 2), j + PATH_Y, KNIGHT_U,
                sdata.activePath == SpinData.PATH_KNIGHT,
                "text.roundabout.spin.path.knight",
                sdata.knightExp, sdata.knightLevel, SpinData.knightMaxLevel);

        if (sdata.activePath == SpinData.PATH_NONE) {
            Component prompt = Component.translatable("leveling.roundabout.spin_select_path");
            context.drawString(font, prompt, i + PATH_START_X, j + PATH_STATUS_Y, 10170412, false);
            return;
        }

        String activeKey = switch (sdata.activePath) {
            case SpinData.PATH_DOCTOR -> "text.roundabout.spin.path.doctor";
            case SpinData.PATH_TECHNICIAN -> "text.roundabout.spin.path.technician";
            case SpinData.PATH_KNIGHT -> "text.roundabout.spin.path.knight";
            default -> "";
        };

        Component display = Component.translatable(activeKey).withStyle(ChatFormatting.DARK_GREEN);

        context.drawString(font, display, i + PATH_START_X, j + PATH_STATUS_Y, 4210752, false);
    }

    private void drawSpinPathSquare(GuiGraphics context, ResourceLocation rl, int mouseX, int mouseY,
                                    int x, int y, int u, boolean selected,
                                    String nameKey, int exp, byte level, byte maxLevel) {
        int maxExp = getExpForLevelUp(level);
        if (level >= maxLevel) {
            context.blit(rl, x, y, u, PATH_V_MAX, PATH_SIZE, PATH_SIZE);
        } else {
            // base color
            context.blit(rl, x, y, u, PATH_V_EMPTY, PATH_SIZE, PATH_SIZE);

            // exp fill up thingy
            int blt = (int) Math.floor(((double) PATH_SIZE / maxExp) * exp);
            blt = Mth.clamp(blt, 0, PATH_SIZE);
            int blt2 = PATH_SIZE - blt;
            if (blt > 0) {
                int fillV = (exp >= maxExp ? PATH_V_MAX : PATH_V_FILL) + blt2;
                context.blit(rl, x, y + blt2, u, fillV, PATH_SIZE, blt);
            }
        }

        // change the selected color here
        if (selected) {
            context.renderOutline(x - 1, y - 1, PATH_SIZE + 2, PATH_SIZE + 2, 0xFFFFD700);
        }

        if (isSurelyHovering(x, y, PATH_SIZE, PATH_SIZE, mouseX, mouseY)) {
            List<Component> compList = Lists.newArrayList();
            compList.add(Component.translatable(nameKey).withStyle(ChatFormatting.BOLD, selected ? ChatFormatting.GOLD : ChatFormatting.WHITE));
            compList.add(Component.translatable("leveling.roundabout.spin_path_level", level, maxLevel).withStyle(ChatFormatting.GRAY));
            if (level < maxLevel) {
                compList.add(Component.literal("EXP: " + exp + " / " + maxExp).withStyle(ChatFormatting.AQUA));
            }
            if (selected) {
                compList.add(Component.translatable("leveling.roundabout.spin_path_active").withStyle(ChatFormatting.GREEN));
            } else {
                compList.add(Component.translatable("leveling.roundabout.spin_path_click").withStyle(ChatFormatting.YELLOW));
            }
            context.renderTooltip(Minecraft.getInstance().font, compList, Optional.empty(), mouseX, mouseY);
        }
    }

    @Override
    public void handleCustomGUIClick(int i, int j, double mouseX, double mouseY) {
        if (self.level().isClientSide()) {
            SpinData sdata = getSpinData();
            if (!sdata.canLearnPaths()) {
                return;
            }

            if (isSurelyHovering(i + PATH_START_X, j + PATH_Y, PATH_SIZE, PATH_SIZE, mouseX, mouseY)) {
                if (sdata.selectPath(SpinData.PATH_DOCTOR)) {
                    tryPowerPacket(SELECT_DOCTOR);
                }
            }
            if (isSurelyHovering(i + PATH_START_X + PATH_STEP_X, j + PATH_Y, PATH_SIZE, PATH_SIZE, mouseX, mouseY)) {
                if (sdata.selectPath(SpinData.PATH_TECHNICIAN)) {
                    tryPowerPacket(SELECT_TECHNICIAN);
                }
            }
            if (isSurelyHovering(i + PATH_START_X + (PATH_STEP_X * 2), j + PATH_Y, PATH_SIZE, PATH_SIZE, mouseX, mouseY)) {
                if (sdata.selectPath(SpinData.PATH_KNIGHT)) {
                    tryPowerPacket(SELECT_KNIGHT);
                }
            }
        }
    }

    // used to make the square green while spinning a steel ball
    @Override
    public ResourceLocation getIconYes(int slot){
        // used to highlight which throw is active
        if (isSpinThrowPrimed()) {
            if ((slot == 1 && this.selectedThrowType == THROW_STRAIGHT)
                    || (slot == 2 && this.selectedThrowType == THROW_BOOMERANG)
                    || (slot == 3 && this.selectedThrowType == THROW_SPIRAL)) {
                if (isBallSpinning() && isHoldingWreckingBallSpecifically()) {
                    return StandIcons.SQUARE_ORANGE;
                }
                return StandIcons.SQUARE_GREEN;
            }
        }
        return super.getIconYes(slot);
    }

    @Override
    public boolean isAttackIneptVisually(byte activeP, int slot) {
        if (slot == 3 && !isSpinThrowPrimed() && getAvailableSpinDashCharges() <= 0) {
            return true;
        }
        return super.isAttackIneptVisually(activeP, slot);
    }

    /*
     * Renders the icons for the stand's abilities on the GUI. Comments will specify
     * if icon is for courching, blocking, or normal.
     */
    @Override
    public void renderIcons(GuiGraphics context, int x, int y) {
        if (isSpinThrowPrimed()) {
            // Z: Straight throw
            if(isHoldingWreckingBallSpecifically() && isBallSpinning()) {
                setSkillIcon(context, x, y, 1, StandIcons.WB_SURFACE_THROW, PowerIndex.NO_CD);
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.SPIN_STRAIGHT_THROW, PowerIndex.NO_CD);
            }
            // X: Boomerang throw
            if(isHoldingWreckingBallSpecifically() && isBallSpinning()) {
                setSkillIcon(context, x, y, 2, StandIcons.WB_MOB_THROW, PowerIndex.NO_CD);
            } else {
                setSkillIcon(context, x, y, 2, StandIcons.SPIN_BOOMERANG_THROW, PowerIndex.NO_CD);
            }
            // C: Spiral throw
            if(isHoldingWreckingBallSpecifically() && isBallSpinning()) {
                setSkillIcon(context, x, y, 3, StandIcons.WB_AIM_THROW, PowerIndex.NO_CD);
            } else {
                setSkillIcon(context, x, y, 3, StandIcons.SPIN_SPIRAL_THROW, PowerIndex.NO_CD);
            }
            // V: Menu
            if (isBallSpinning()) {
                if(isHoldingWreckingBallSpecifically()) {
                    setSkillIcon(context, x, y, 4, StandIcons.WB_THROW_MENU, PowerIndex.NO_CD);
                } else {
                    setSkillIcon(context, x, y, 4, StandIcons.SPIN_THROW_MENU, PowerIndex.NO_CD);
                }
            }
            return;
        }

        if(!((IPlayerEntity) this.self).rdbt$getSpinData().canLearnPaths()) {
            // Ability 2 (X) (item throw)
            if (!isHoldingSneak()) {
                setSkillIcon(context, x, y, 2, StandIcons.SPIN_ITEM_THROW, PowerIndex.SKILL_2);
            }
        }
        else {
            // Ability 1 (Z)
            if (isHoldingSneak()) {
                setSkillIcon(context, x, y, 1, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_1_SNEAK);
            } else {
                setSkillIcon(context, x, y, 1, StandIcons.SPIN_DRILL_THROW, PowerIndex.SKILL_1);
            }
            // Ability 2 (X)
            if (isHoldingSneak()) {
                setSkillIcon(context, x, y, 2, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_2_SNEAK);
            } else {
                setSkillIcon(context, x, y, 2, StandIcons.SPIN_ITEM_THROW, PowerIndex.SKILL_2);
            }
            // Ability 3 (C)
            if (isHoldingSneak()) {
                renderSpinDashIcon(context, x, y, StandIcons.SPIN_PLACEHOLDER);
            } else {
                renderSpinDashIcon(context, x, y, StandIcons.DODGE);
            }
            // Ability 4 (V)
            if (isHoldingSneak()) {
                setSkillIcon(context, x, y, 4, StandIcons.SPIN_AIR_DISTORTION, PowerIndex.SKILL_4_SNEAK);
            } else {
                setSkillIcon(context, x, y, 4, StandIcons.SPIN_PLACEHOLDER, PowerIndex.SKILL_4);
            }
        }
    }

    // thank you jacob box, you're so real for this
    @Override
    public List<AbilityIconInstance> drawGUIIcons(GuiGraphics context, float delta, int mouseX, int mouseY, int leftPos,
                                                  int topPos, byte level, boolean bypass) {
        context.blit(StandIcons.SPIN_MARGINS,leftPos+6,topPos+80,0,0,164,60,164,60);
        List<AbilityIconInstance> $$1 = Lists.newArrayList();
        boolean canContinue = true;
        for (int i = 0; canContinue; i++) {
            int leftOffset = 9 + (19 * (i / 3));
            int topOffset = 82 + (19 * (i % 3));
            switch (i) {
                case 0 -> $$1.add(drawSingleGUIIconSpin(context, 18, leftPos + leftOffset, topPos + topOffset, 1,
                        SpinData.PATH_TECHNICIAN,"ability.roundabout.spin_drill_throw", "instruction.roundabout.press_skill",
                        StandIcons.SPIN_DRILL_THROW, 1, level, bypass));
                case 1 -> $$1.add(drawSingleGUIIcon(context, 18, leftPos + leftOffset, topPos + topOffset, 0,
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, 1, level, bypass));
                case 2 -> $$1.add(drawSingleGUIIcon(context, 18, leftPos + leftOffset, topPos + topOffset, 0,
                        "ability.roundabout.spin_item_throw", "instruction.roundabout.press_skill",
                        StandIcons.SPIN_ITEM_THROW, 2, level, bypass));
                case 3 -> $$1.add(drawSingleGUIIcon(context, 18, leftPos + leftOffset, topPos + topOffset, 0,
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, 2, level, bypass));
                case 4 -> $$1.add(drawSingleGUIIcon(context, 18, leftPos + leftOffset, topPos + topOffset, 0,
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, 3, level, bypass));
                case 5 -> $$1.add(drawSingleGUIIcon(context, 18, leftPos + leftOffset, topPos + topOffset, 0,
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, 3, level, bypass));
                case 6 -> $$1.add(drawSingleGUIIcon(context, 18, leftPos + leftOffset, topPos + topOffset, 0,
                        "ability.roundabout.spin_placeholder", "instruction.roundabout.passive",
                        StandIcons.SPIN_PLACEHOLDER, 4, level, bypass));
                case 7 -> $$1.add(drawSingleGUIIcon(context, 18, leftPos + leftOffset, topPos + topOffset, 0,
                        "ability.roundabout.spin_air_distortion", "instruction.roundabout.press_skill_crouch",
                        StandIcons.SPIN_AIR_DISTORTION, 4, level, bypass));
                default -> canContinue = false;
            }
        }
        return $$1;
    }

    private void renderSpinDashIcon(GuiGraphics context, int x, int y, ResourceLocation icon) {
        int slot = 3;
        int slotX = x + (slot * 25);
        int slotY = y - 1;

        RenderSystem.enableBlend();
        context.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        context.blit(getIconYes(slot), slotX - 3, slotY - 3, 0, 0, squareWidth, squareHeight, squareWidth, squareHeight);

        boolean allDepletedOrInept = isAttackIneptVisually(PowerIndex.GLOBAL_DASH, slot);
        if (allDepletedOrInept) {
            context.setColor(0.62F, 0.62F, 0.62F, 0.8F);
        } else {
            context.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
        context.blit(icon, slotX, slotY, 0, 0, 18, 18, 18, 18);

        Font renderer = Minecraft.getInstance().font;
        int segWidth = 6;
        for (int i = 0; i < MAX_SPIN_DASH_CHARGES; i++) {
            int cd = this.spinDashCooldowns[i];
            if (cd <= 0) {
                continue;
            }

            int segX = slotX + (i * segWidth);
            if (!allDepletedOrInept) {
                RenderSystem.enableBlend();
                context.setColor(0.62F, 0.62F, 0.62F, 0.8F);
                context.blit(icon, segX, slotY, i * segWidth, 0, segWidth, 18, 18, 18);
            }

            float progress = 1.0F - ((float) (1 + cd) / (1 + SPIN_DASH_RECHARGE_TICKS));
            int b = Mth.clamp(Math.round(18.0F * progress), 0, 18);
            int wipeHeight = 18 - b;
            if (wipeHeight > 0) {
                RenderSystem.enableBlend();
                context.setColor(1.0F, 1.0F, 1.0F, 1.0F);
                context.blit(StandIcons.COOLDOWN_ICON, segX, slotY + b, 1 + (i * segWidth), 1 + b, segWidth, wipeHeight, 20, 20);
            }

            int num = Mth.ceil(cd / 20.0F);
            String label = String.valueOf(num);
            int textX = segX + (segWidth - renderer.width(label)) / 2 + 1;
            int textY = slotY + 5;
            context.setColor(1.0F, 1.0F, 1.0F, 1.0F);
            context.drawString(renderer, label, textX, textY, 0xFFFFFF, true);
        }

        renderSpinDashKeybind(context, renderer, slotX, slotY, allDepletedOrInept);
        context.setColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void renderSpinDashKeybind(GuiGraphics context, Font renderer, int slotX, int slotY, boolean dimmedState) {
        KeyMapping key = KeyInputRegistry.abilityThreeKey;
        if (key == null) {
            return;
        }

        int buttonType = -1;
        Component specialKey = fixKey(key.getTranslatedKeyMessage());
        if (ConfigManager.getClientConfig().useOldKeybindIndicatorv2) {
            context.drawString(renderer, specialKey, slotX - 1, slotY + 11, 0xFFFFFF, true);
            return;
        }

        int keyValue = ((IAccessKeyMapping) key).roundabout$getKeyMapKey();
        if (keyValue == 0) buttonType = 2;
        else if (keyValue == 2) buttonType = 3;
        else if (keyValue == 1) buttonType = 4;
        else if (keyValue >= 3 && keyValue <= 12) buttonType = 7 + (keyValue - 3);
        else if (keyValue >= 290 && keyValue <= 314) buttonType = 20 + (keyValue - 290);
        else if (keyValue == 264) buttonType = 34;
        else if (keyValue == 263) buttonType = 35;
        else if (keyValue == 262) buttonType = 33;
        else if (keyValue == 265) buttonType = 32;
        else if (keyValue == 340) buttonType = 45;
        else if (keyValue == 344) buttonType = 46;
        else if (keyValue == 342 || keyValue == 346) buttonType = 47;
        else if (keyValue == 341 || keyValue == 345) buttonType = 48;
        else if (keyValue == 280) buttonType = 49;
        else if (keyValue == 32) buttonType = 50;
        else if (keyValue == 268) buttonType = 51;
        else if (keyValue == 269) buttonType = 52;
        else if (keyValue == 266) buttonType = 53;
        else if (keyValue == 267) buttonType = 54;
        else if (keyValue == 260) buttonType = 55;
        else if (keyValue == 259) buttonType = 56;
        else {
            buttonType = specialKey.getString().length() > 1 ? 1 : 0;
            int textX = slotX + squareWidth / 2 + ConfigManager.getClientConfig().abilityKeybindIconHudX;
            int textY = slotY + ConfigManager.getClientConfig().abilityKeybindIconHudY;

            context.drawCenteredString(renderer, specialKey, textX, textY + 4, 0x000000);
            context.drawCenteredString(renderer, specialKey, textX, textY + 3, 0xFFFFFF);
        }

        if (buttonType != -1) {
            int extra = buttonType % 16;
            int offsetX = ((buttonType - extra) / 16) * 46;
            if (dimmedState) {
                context.setColor(1.0F, 1.0F, 1.0F, 0.9F);
                context.blit(StandIcons.KEY_BUTTON,
                        slotX + ConfigManager.getClientConfig().abilityKeybindIconHudX,
                        slotY + ConfigManager.getClientConfig().abilityKeybindIconHudY,
                        23 + offsetX, 16 * extra, 23, 16, keyBindsSheetCanvas, keyBindsSheetCanvas);
            } else {
                context.setColor(1.0F, 1.0F, 1.0F, 1.0F);
                context.blit(StandIcons.KEY_BUTTON,
                        slotX + ConfigManager.getClientConfig().abilityKeybindIconHudX,
                        slotY + ConfigManager.getClientConfig().abilityKeybindIconHudY,
                        offsetX, 16 * extra, 23, 16, keyBindsSheetCanvas, keyBindsSheetCanvas);
            }
        }
    }

    // the same as drawSingleGUIIcon, but levelToUnlock is replaced with a boolean check for the corpse parts
    public AbilityIconInstance drawSingleGUIIconSpin(GuiGraphics context, int size, int startingLeft, int startingTop, int levelToUnlock, byte path,
                                                         String nameSTR, String instructionStr, ResourceLocation draw, int extra, byte level, boolean bypass){
        Component name;
        if (getSpinData().getPathLevel(path) < levelToUnlock && !bypass) {
            context.blit(StandIcons.LOCKED_SQUARE_ICON, startingLeft, startingTop, 0, 0,size, size, size, size);
            context.blit(StandIcons.LOCKED, startingLeft+2, startingTop+2, 0, 0,size-4, size-4, size-4, size-4);
            name = Component.translatable("ability.roundabout.locked").withStyle(ChatFormatting.BOLD).
                    withStyle(ChatFormatting.DARK_GRAY);
        } else {
            context.blit(StandIcons.SQUARE_ICON, startingLeft, startingTop, 0, 0,size, size, size, size);
            context.blit(draw, startingLeft+2, startingTop+2, 0, 0,size-4, size-4, size-4, size-4);
            name = Component.translatable(nameSTR).withStyle(ChatFormatting.BOLD).
                    withStyle(ChatFormatting.DARK_PURPLE);
        }
        Component instruction;
        if (getSpinData().getPathLevel(path) < levelToUnlock && !bypass){
            instruction = Component.translatable("ability.roundabout.locked.ctrl").
                    withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.RED);
        } else {
            if (extra <= 0) {
                instruction = Component.translatable(instructionStr).withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.BLUE);
            } else {
                instruction = Component.translatable(instructionStr, "" + extra).withStyle(ChatFormatting.ITALIC).
                        withStyle(ChatFormatting.BLUE);

            }
        }
        Component description;
        if (getSpinData().getPathLevel(path) < levelToUnlock && !bypass){
            String pathKey = switch (path) {
                case SpinData.PATH_DOCTOR -> "text.roundabout.spin.path.doctor";
                case SpinData.PATH_TECHNICIAN -> "text.roundabout.spin.path.technician";
                case SpinData.PATH_KNIGHT -> "text.roundabout.spin.path.knight";
                default -> "";
            };
            Component pathName = Component.translatable(pathKey);
            description = Component.translatable("ability.roundabout.spin_locked.desc", pathName, levelToUnlock).
                    withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.RED);
        } else {
            description = Component.translatable(nameSTR+".desc");
        }
        return new AbilityIconInstance(size,startingLeft,startingTop, levelToUnlock,
                name,instruction,description,extra);
    }

    // icons end

    // getters and setters

    public float getAirAimZoomMod() {
        if (!this.wasAirAiming || this.airAimTicks >= AIR_AIM_DURATION_TICKS) {
            return 1.0F;
        }
        float minZoom = 0.84F;
        if (this.airAimTicks <= AIR_AIM_HOLD_TICKS) {
            return minZoom;
        }
        float rampProgress = (float) (this.airAimTicks - AIR_AIM_HOLD_TICKS) / AIR_AIM_RAMP_TICKS;
        return Mth.lerp(rampProgress * rampProgress * rampProgress, minZoom, 1.0F);
    }

    public boolean hasShiftableDebuff() {
        Map<MobEffect, MobEffect> swapMap = getEffectSwap();
        for (MobEffectInstance instance : this.self.getActiveEffects()) {
            MobEffect effect = instance.getEffect();
            if (this.recentSwapEffects.containsKey(effect) && isSwapCandidate(effect, instance, swapMap)) {
                return true;
            }
        }
        return false;
    }

    // I'M GONNA LAUNCH A COUP ON HYDRA
}