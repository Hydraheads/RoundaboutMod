package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.SilverChariotAfterimageState;
import net.hydra.jojomod.client.gui.PowerInventoryMenu;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.stand.SilverChariotAnubisModel;
import net.hydra.jojomod.client.models.stand.SilverChariotModel;
import net.hydra.jojomod.client.models.stand.SilverChariotPharaohModel;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.stand.SilverChariotEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.util.config.ConfigManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;

public class SilverChariotBaseRenderer<T extends StandEntity> extends StandRenderer<SilverChariotEntity> {
    private static final ResourceLocation PART_3 = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/silver_chariot.png");
    private static final ResourceLocation PART_3_GREY = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/anime_silver_chariot.png");
    private static final ResourceLocation PART_3_MANGA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/manga_silver_chariot.png");
    private static final ResourceLocation PART_5 = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/part_5_silver_chariot.png");
    private static final ResourceLocation AQUA = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/aqua_silver_chariot.png");
    private static final ResourceLocation AZURE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/azure_silver_chariot.png");
    private static final ResourceLocation BLUE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/blue_silver_chariot.png");
    private static final ResourceLocation CRYSTAL = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/crystal_silver_chariot.png");
    private static final ResourceLocation END_OF_THE_WORLD = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/end_of_the_world_silver_chariot.png");
    private static final ResourceLocation GENESIS_OF_THE_UNIVERSE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/genesis_of_the_universe_silver_chariot.png");
    private static final ResourceLocation JOJONIUM_A = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/jojonium_a_silver_chariot.png");
    private static final ResourceLocation JOJONIUM_B = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/jojonium_b_silver_chariot.png");
    private static final ResourceLocation JOJONIUM_C = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/jojonium_c_silver_chariot.png");
    private static final ResourceLocation NIGHTMARE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/nightmare_silver_chariot.png");
    private static final ResourceLocation ORANGE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/orange_silver_chariot.png");
    private static final ResourceLocation PASSIONE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/passione_silver_chariot.png");
    private static final ResourceLocation PURPLE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/purple_silver_chariot.png");
    private static final ResourceLocation SANDY = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/sandy_silver_chariot.png");
    private static final ResourceLocation TURQUOISE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/turquoise_silver_chariot.png");
    private static final ResourceLocation YELLOW = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/yellow_silver_chariot.png");
    private static final ResourceLocation A_GO_GO = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/a_go_go_silver_chariot.png");
    private static final ResourceLocation ARCADE_A = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_a_silver_chariot.png");
    private static final ResourceLocation ARCADE_B = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_b_silver_chariot.png");
    private static final ResourceLocation ARCADE_C = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_c_silver_chariot.png");
    private static final ResourceLocation ARCADE_D = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_d_silver_chariot.png");
    private static final ResourceLocation ARCADE_E = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/arcade_e_silver_chariot.png");
    private static final ResourceLocation BLACK_A = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_a_silver_chariot.png");
    private static final ResourceLocation BLACK_B = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_b_silver_chariot.png");
    private static final ResourceLocation BLACK_C = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_c_silver_chariot.png");
    private static final ResourceLocation BLACK_D = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_d_silver_chariot.png");
    private static final ResourceLocation BLACK_E = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/black_e_silver_chariot.png");
    private static final ResourceLocation EOH_A = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/eoh_a_silver_chariot.png");
    private static final ResourceLocation EOH_B = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/eoh_b_silver_chariot.png");
    private static final ResourceLocation EOH_C = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/eoh_c_silver_chariot.png");
    private static final ResourceLocation EOH_D = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/eoh_d_silver_chariot.png");
    private static final ResourceLocation GIOGIO = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/giogio_silver_chariot.png");
    private static final ResourceLocation HFTF = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/hftf_silver_chariot.png");
    private static final ResourceLocation JOJOS_VENTURE = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/jojos_venture_silver_chariot.png");
    private static final ResourceLocation SFC = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/sfc_silver_chariot.png");
    private static final ResourceLocation SUSHIRO_TAPESTRY = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/sushiro_tapestry_silver_chariot.png");
    private static final ResourceLocation PHARAOH = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/pharaoh_silver_chariot.png");
    private static final ResourceLocation ANUBIS_CHARIOT = new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/anubis_silver_chariot.png");

    private static final ResourceLocation[] SKINS = {
            texture("silver_chariot"),
            texture("anime_silver_chariot"),
            texture("manga_silver_chariot"),
            texture("part_5_silver_chariot"),
            texture("aqua_silver_chariot"),
            texture("azure_silver_chariot"),
            texture("blue_silver_chariot"),
            texture("crystal_silver_chariot"),
            texture("end_of_the_world_silver_chariot"),
            texture("genesis_of_the_universe_silver_chariot"),
            texture("jojonium_a_silver_chariot"),
            texture("jojonium_b_silver_chariot"),
            texture("jojonium_c_silver_chariot"),
            texture("nightmare_silver_chariot"),
            texture("orange_silver_chariot"),
            texture("passione_silver_chariot"),
            texture("purple_silver_chariot"),
            texture("sandy_silver_chariot"),
            texture("turquoise_silver_chariot"),
            texture("yellow_silver_chariot"),
            texture("a_go_go_silver_chariot"),
            texture("arcade_a_silver_chariot"),
            texture("arcade_b_silver_chariot"),
            texture("arcade_c_silver_chariot"),
            texture("arcade_d_silver_chariot"),
            texture("arcade_e_silver_chariot"),
            texture("black_a_silver_chariot"),
            texture("black_b_silver_chariot"),
            texture("black_c_silver_chariot"),
            texture("black_d_silver_chariot"),
            texture("black_e_silver_chariot"),
            texture("eoh_a_silver_chariot"),
            texture("eoh_b_silver_chariot"),
            texture("eoh_c_silver_chariot"),
            texture("eoh_d_silver_chariot"),
            texture("giogio_silver_chariot"),
            texture("hftf_silver_chariot"),
            texture("jojos_venture_silver_chariot"),
            texture("sfc_silver_chariot"),
            texture("sushiro_tapestry_silver_chariot"),
            texture("pharaoh_silver_chariot"),
            texture("anubis_silver_chariot")
    };

    public SilverChariotBaseRenderer(EntityRendererProvider.Context context, StandModel<SilverChariotEntity> root) {
        // super(context, new SilverChariotModel<>(context.bakeLayer(ModEntityRendererClient.SILVER_CHARIOT_LAYER)), 0.0F);
        super(context, root, 0f);
        addLayer(
                new SilverChariotItemLayer<>(
                        this
                )
        );
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation(Roundabout.MOD_ID, "textures/stand/silver_chariot/" + name + ".png");
    }

    public static float unarmouredOscillationSpeed() {
        return ConfigManager.getClientConfig().silverChariotSettings.silverChariotUnarmouredBaseOscillationSpeed * ConfigManager.getClientConfig().silverChariotSettings.silverChariotUnarmouredOscillationSpeedMultiplier * 0.01F;
    }

    public static float afterimageOscillationSpeed() {
        return ConfigManager.getClientConfig().silverChariotSettings.silverChariotAfterimageBaseOscillationSpeed * ConfigManager.getClientConfig().silverChariotSettings.silverChariotAfterimageOscillationSpeedMultiplier * 0.01F;
    }

    public static ResourceLocation getSkin(byte bt) {
        /*
        return bt >= 0 && bt < SKINS.length ? SKINS[bt] : SKINS[0];
        */
        switch (bt) {
            case SilverChariotEntity.PART_3 -> {
                return PART_3;
            }
            case SilverChariotEntity.PART_3_GREY -> {
                return PART_3_GREY;
            }
            case SilverChariotEntity.PART_3_MANGA -> {
                return PART_3_MANGA;
            }
            case SilverChariotEntity.PART_5 -> {
                return PART_5;
            }
            case SilverChariotEntity.AQUA -> {
                return AQUA;
            }
            case SilverChariotEntity.AZURE -> {
                return AZURE;
            }
            case SilverChariotEntity.BLUE -> {
                return BLUE;
            }
            case SilverChariotEntity.CRYSTAL -> {
                return CRYSTAL;
            }
            case SilverChariotEntity.END_OF_THE_WORLD -> {
                return END_OF_THE_WORLD;
            }
            case SilverChariotEntity.GENESIS_OF_THE_UNIVERSE -> {
                return GENESIS_OF_THE_UNIVERSE;
            }
            case SilverChariotEntity.JOJONIUM_A -> {
                return JOJONIUM_A;
            }
            case SilverChariotEntity.JOJONIUM_B -> {
                return JOJONIUM_B;
            }
            case SilverChariotEntity.JOJONIUM_C -> {
                return JOJONIUM_C;
            }
            case SilverChariotEntity.NIGHTMARE -> {
                return NIGHTMARE;
            }
            case SilverChariotEntity.ORANGE -> {
                return ORANGE;
            }
            case SilverChariotEntity.PASSIONE -> {
                return PASSIONE;
            }
            case SilverChariotEntity.PURPLE -> {
                return PURPLE;
            }
            case SilverChariotEntity.SANDY -> {
                return SANDY;
            }
            case SilverChariotEntity.TURQUOISE -> {
                return TURQUOISE;
            }
            case SilverChariotEntity.YELLOW -> {
                return YELLOW;
            }
            case SilverChariotEntity.A_GO_GO -> {
                return A_GO_GO;
            }
            case SilverChariotEntity.ARCADE_A -> {
                return ARCADE_A;
            }
            case SilverChariotEntity.ARCADE_B -> {
                return ARCADE_B;
            }
            case SilverChariotEntity.ARCADE_C -> {
                return ARCADE_C;
            }
            case SilverChariotEntity.ARCADE_D -> {
                return ARCADE_D;
            }
            case SilverChariotEntity.ARCADE_E -> {
                return ARCADE_E;
            }
            case SilverChariotEntity.BLACK_A -> {
                return BLACK_A;
            }
            case SilverChariotEntity.BLACK_B -> {
                return BLACK_B;
            }
            case SilverChariotEntity.BLACK_C -> {
                return BLACK_C;
            }
            case SilverChariotEntity.BLACK_D -> {
                return BLACK_D;
            }
            case SilverChariotEntity.BLACK_E -> {
                return BLACK_E;
            }
            case SilverChariotEntity.EOH_A -> {
                return EOH_A;
            }
            case SilverChariotEntity.EOH_B -> {
                return EOH_B;
            }
            case SilverChariotEntity.EOH_C -> {
                return EOH_C;
            }
            case SilverChariotEntity.EOH_D -> {
                return EOH_D;
            }
            case SilverChariotEntity.GIOGIO -> {
                return GIOGIO;
            }
            case SilverChariotEntity.HFTF -> {
                return HFTF;
            }
            case SilverChariotEntity.JOJOS_VENTURE -> {
                return JOJOS_VENTURE;
            }
            case SilverChariotEntity.SFC -> {
                return SFC;
            }
            case SilverChariotEntity.SUSHIRO_TAPESTRY -> {
                return SUSHIRO_TAPESTRY;
            }
            case SilverChariotEntity.PHARAOH -> {
                return PHARAOH;
            }
            case SilverChariotEntity.ANUBIS_CHARIOT -> {
                return ANUBIS_CHARIOT;
            }
        }
        return PART_3;
    }

    @Override
    public ResourceLocation getTextureLocation(SilverChariotEntity entity) {
        byte bt = entity.getSkin();
        return getSkin(bt);
    }

    @Override
    public void render(
            SilverChariotEntity mobEntity,
            float entityYaw,
            float partialTicks,
            PoseStack matrixStack,
            MultiBufferSource vertexConsumerProvider,
            int packedLight
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        // super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
        float factor = 0.5F + (mobEntity.getSizePercent()/2);
        if (mobEntity.isBaby()) {
            matrixStack.scale(0.5f*factor, 0.5f*factor, 0.5f*factor);
        } else {
            matrixStack.scale(0.87f * factor, 0.87f * factor, 0.87f * factor);
        }

        float alpha = 1.0F;
        float time = (mobEntity.tickCount + partialTicks) * 0.1F;
        float minAlpha = 0.35F;
        float maxAlpha = 0.85F;
        float alphaRange = maxAlpha - minAlpha;
        float afterimageAlpha = minAlpha +
                (Mth.sin(time) + 1.0F) / 2.0F * alphaRange;

        /*
		if (pEntity.isRightHanded()) {
			this.right_sword.visible = true;
			this.left_sword.visible = false;
		} else {
			this.right_sword.visible = false;
			// this.left_sword.visible = true;
			if (pEntity.isPart5Skin() && pEntity.getAnimation() == SilverChariotEntity.SC_OFFHAND_WEAPON_SWIPE) {
				this.left_sword.visible = false;
			} else {
				this.left_sword.visible = true;
			}
		}

		if (pEntity.getHasRapier()) {
			this.right_blade.visible = true;
			this.left_blade.visible = true;
		} else {
			this.right_blade.visible = false;
			this.left_blade.visible = false;
		}
		*/

        if (model instanceof SilverChariotModel<SilverChariotEntity> scm) {
            if ((mobEntity.isRemoteControlled()
                    && mobEntity.getUser() == minecraft.player
                    && minecraft.options.getCameraType().isFirstPerson())) {
                scm.renderArmsOnlyForUserInFirstPersonControlMode();
            } else {
                scm.resetSkipDraw();
            }

            if (mobEntity.getAnimation() == StandEntity.MINING_BARRAGE) {
                scm.bamOff();
            } else {
                scm.bamOn();
            }

            if (mobEntity.isRightHanded()) {
                scm.rightSwordOn();
                scm.leftSwordOff();
            } else {
                scm.rightSwordOff();
                if (mobEntity.isPart5Skin() && mobEntity.getAnimation() == SilverChariotEntity.SC_OFFHAND_WEAPON_SWIPE) {
                    scm.leftSwordOff();
                } else {
                    scm.leftSwordOn();
                }
            }

            if (mobEntity.getHasRapier()) {
                scm.rightBladeOn();
                scm.leftBladeOn();
            } else {
                scm.rightBladeOff();
                scm.leftBladeOff();
            }
        } else if (model instanceof SilverChariotPharaohModel<SilverChariotEntity> scpm) {
            if ((mobEntity.isRemoteControlled()
                    && mobEntity.getUser() == minecraft.player
                    && minecraft.options.getCameraType().isFirstPerson())) {
                scpm.renderArmsOnlyForUserInFirstPersonControlMode();
            } else {
                scpm.resetSkipDraw();
            }

            if (mobEntity.getAnimation() == StandEntity.MINING_BARRAGE) {
                scpm.bamOff();
            } else {
                scpm.bamOn();
            }

            if (mobEntity.isRightHanded()) {
                scpm.rightSwordOn();
                scpm.leftSwordOff();
            } else {
                scpm.rightSwordOff();
                if (mobEntity.isPart5Skin() && mobEntity.getAnimation() == SilverChariotEntity.SC_OFFHAND_WEAPON_SWIPE) {
                    scpm.leftSwordOff();
                } else {
                    scpm.leftSwordOn();
                }
            }

            if (mobEntity.getHasRapier()) {
                scpm.rightBladeOn();
                scpm.leftBladeOn();
            } else {
                scpm.rightBladeOff();
                scpm.leftBladeOff();
            }
        } else if (model instanceof SilverChariotAnubisModel<SilverChariotEntity> scam) {
            if ((mobEntity.isRemoteControlled()
                    && mobEntity.getUser() == minecraft.player
                    && minecraft.options.getCameraType().isFirstPerson())) {
                scam.renderArmsOnlyForUserInFirstPersonControlMode();
            } else {
                scam.resetSkipDraw();
            }

            if (mobEntity.getAnimation() == StandEntity.MINING_BARRAGE) {
                scam.bamOff();
            } else {
                scam.bamOn();
            }

            if (mobEntity.isRightHanded()) {
                scam.rightSwordOn();
                scam.leftSwordOff();
            } else {
                scam.rightSwordOff();
                if (mobEntity.isPart5Skin() && mobEntity.getAnimation() == SilverChariotEntity.SC_OFFHAND_WEAPON_SWIPE) {
                    scam.leftSwordOff();
                } else {
                    scam.leftSwordOn();
                }
            }

            if (mobEntity.getHasRapier()) {
                scam.rightBladeOn();
                scam.leftBladeOn();
            } else {
                scam.rightBladeOff();
                scam.leftBladeOff();
            }
        }

        super.render(mobEntity, entityYaw, partialTicks, matrixStack, vertexConsumerProvider, packedLight);
        ItemStack offhandItem = mobEntity.getSilverChariotOffhandItem();
        // float alpha = ConfigManager.getClientConfig().silverChariotSettings.silverChariotAfterimageOpacity;
        boolean renderAfterimages = ConfigManager.getClientConfig().silverChariotSettings.silverChariotRenderAfterimages;
        boolean renderAfterimagesInFirstPerson = ConfigManager.getClientConfig().silverChariotSettings.shouldRenderAfterimagesWhileUserInFirstPersonSC;
        boolean isInPowerInventory = mobEntity.getUser() instanceof Player player && player.containerMenu instanceof PowerInventoryMenu;
        boolean isStandVisible = this.model.stand.visible;
        LocalPlayer lp = Minecraft.getInstance().player;
        if (ClientUtil.canSeeStands(lp) && !isInPowerInventory && renderAfterimages && !mobEntity.getArmoured() && mobEntity.getAfterimageStates().size() >= 2) {
            this.model.stand.visible = !(!renderAfterimagesInFirstPerson
                    && mobEntity.getUser() == minecraft.player
                    && minecraft.options.getCameraType().isFirstPerson());
            if (model instanceof SilverChariotModel<SilverChariotEntity> scm) {
                scm.resetSkipDraw();
            } else if (model instanceof SilverChariotPharaohModel<SilverChariotEntity> scpm) {
                scpm.resetSkipDraw();
            } else if (model instanceof SilverChariotAnubisModel<SilverChariotEntity> scam) {
                scam.resetSkipDraw();
            }
            this.renderAfterimages(mobEntity, entityYaw, partialTicks, matrixStack, vertexConsumerProvider, packedLight, alpha);
            this.model.stand.visible = isStandVisible;
            /*
            this.model.head.visible = !(mobEntity.isRemoteControlled()
                    && mobEntity.getUser() == minecraft.player
                    && minecraft.options.getCameraType().isFirstPerson());

             */
        }
        // this.model.setAlpha(1f);
        // this.model.getHead().visible = true;
        // super.render(mobEntity, entityYaw, partialTicks, matrixStack, vertexConsumerProvider, packedLight);
    }

    public void renderAfterimages(
            SilverChariotEntity mobEntity,
            float entityYaw,
            float g,
            PoseStack matrixStack,
            MultiBufferSource vertexConsumerProvider,
            int i,
            float alpha) {
        Vec3 currentPos = mobEntity.getPosition(g);
        // Vec3 currentPos = mobEntity.position();
        int index = 0;

        float yaw = (float) Math.toRadians(-mobEntity.getYRot());

        float xOffset = Mth.cos(yaw);
        float zOffset = Mth.sin(yaw);

        float initOffset = -1.6F;
        float offsetSpacing = 0.8F;

        List<SilverChariotAfterimageState> states = new ArrayList<>(mobEntity.getAfterimageStates());

        int count = Math.min(SilverChariotEntity.AFTERIMAGE_MAX_AMOUNT, states.size());

        // for (SilverChariotAfterimageState state : mobEntity.getAfterimageStates()) {
        for (int j = 0; j < count; j++) {
            SilverChariotAfterimageState state = states.get(j);
            // Vec3 prevPos = state.getPos();
            Vec3 prevPos = getInterpolatedFakePos(
                    mobEntity,
                    index,
                    g
            );
            float prevXRot = state.getXRot();
            float prevYRot = state.getYRot();

            Vec3 relativePos = prevPos.subtract(currentPos);

            matrixStack.pushPose();
            matrixStack.translate(
                    relativePos.x,
                    relativePos.y + 1.5D,
                    relativePos.z
            );
            this.setupRotations(mobEntity, matrixStack, mobEntity.tickCount + g, entityYaw, g);
            // this.setupRotations(mobEntity, matrixStack, g, entityYaw, g);
            matrixStack.mulPose((Axis.ZP.rotationDegrees(180.0F)));
            this.scale(mobEntity, matrixStack, g);

            VertexConsumer vertexConsumer = vertexConsumerProvider.getBuffer(RenderType.entityTranslucent(getTextureLocation(mobEntity)));
            // this.model.head.visible = true;

            // float trailAlpha = alpha * (1.0F - (float) index / total);

            float time = (mobEntity.tickCount + g) * unarmouredOscillationSpeed() + index * afterimageOscillationSpeed();

            float t = time + index * 0.5F;
            float minAlpha = 0.35F;
            float maxAlpha = 0.85F;
            float alphaRange = maxAlpha - minAlpha;
            float afterimageAlpha = minAlpha +
                    (Mth.sin(t) + 1.0F) / 2.0F * alphaRange;

            this.model.renderToBuffer(matrixStack, vertexConsumer, i, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, -afterimageAlpha);
            matrixStack.popPose();
            index++;
            /*
            index += 1;
            index = index % 5;
            if (index % 5 == 2) {
                index += 1;
            }
            */
        }
    }

    public void renderAfterimagesIdle() {

    }

    private Vec3 getInterpolatedFakePos(SilverChariotEntity mobEntity, int posIndex, float pt) {
        List<SilverChariotAfterimageState> states =
                new ArrayList<>(mobEntity.getAfterimageStates());

        if (states.isEmpty()) {
            return mobEntity.getPosition(pt);
        }

        posIndex = Mth.clamp(posIndex, 0, states.size() - 1);

        Vec3 currPos = states.get(posIndex).getPos();

        if (posIndex + 1 >= states.size()) {
            return currPos;
        }

        Vec3 nextPos = states.get(posIndex + 1).getPos();

        float speed = ConfigManager.getClientConfig().silverChariotSettings.silverChariotAfterimageBaseSpeed * ConfigManager.getClientConfig().silverChariotSettings.silverChariotAfterimageSpeedMultiplier * 0.01F;

        float progress = speed * (
                mobEntity.getAfterImageTicks() + pt
        ) / (float) SilverChariotEntity.AFTERIMAGE_TICK_INTERVAL;

        progress = Mth.clamp(progress, 0.0F, 1.0F);

        return currPos.lerp(nextPos, 1.0F - progress);
    }

    private Random rand = new Random();

    public static Vec3 interpolate(
            SilverChariotAfterimageState oldState,
            SilverChariotAfterimageState newState,
            float partialTick
    ) {
        return oldState.getPos().lerp(newState.getPos(), partialTick);
    }

    @Nullable
    @Override
    protected RenderType getRenderType(SilverChariotEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        // return super.getRenderType(entity, showBody, true, showOutline);
        return RenderType.entityTranslucent(getTextureLocation(entity));
    }
}
