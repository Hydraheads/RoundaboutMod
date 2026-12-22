package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.ClientNetworking;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.client.models.projectile.SilverChariotAnubisSwordProjectileModel;
import net.hydra.jojomod.client.models.projectile.SilverChariotPharaohSwordProjectileModel;
import net.hydra.jojomod.client.models.projectile.SilverChariotSwordProjectileModel;
import net.hydra.jojomod.client.models.stand.renderers.SilverChariotBaseRenderer;
import net.hydra.jojomod.entity.projectile.SilverChariotSwordProjectile;
import net.hydra.jojomod.entity.stand.SilverChariotEntity;
import net.hydra.jojomod.event.powers.StandUser;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.HashMap;
import java.util.Map;

public class SilverChariotSwordProjectileRenderer extends EntityRenderer<SilverChariotSwordProjectile> {

    private final SilverChariotSwordProjectileModel model;

    // private final SilverChariotSwordProjectileModel defaultModel;
    private final SilverChariotPharaohSwordProjectileModel pharaohModel;
    private final SilverChariotAnubisSwordProjectileModel anubisModel;
    // private final Map<Byte, EntityModel> models = new HashMap<>();

    public SilverChariotSwordProjectileRenderer(EntityRendererProvider.Context $$0) {
        super($$0);
        this.model = new SilverChariotSwordProjectileModel<>($$0.bakeLayer(ModEntityRendererClient.SILVER_CHARIOT_SWORD_PROJECTILE_LAYER));
        // this.defaultModel = new SilverChariotSwordProjectileModel<>($$0.bakeLayer(ModEntityRendererClient.SILVER_CHARIOT_SWORD_PROJECTILE_LAYER));
        this.pharaohModel = new SilverChariotPharaohSwordProjectileModel<>($$0.bakeLayer(ModEntityRendererClient.SILVER_CHARIOT_PHARAOH_SWORD_PROJECTILE_LAYER));
        this.anubisModel = new SilverChariotAnubisSwordProjectileModel<>($$0.bakeLayer(ModEntityRendererClient.SILVER_CHARIOT_ANUBIS_SWORD_PROJECTILE_LAYER));
    }

    //  static final ResourceLocation ANIME_PART_3 = new ResourceLocation(Roundabout.MOD_ID, "textures/entity/projectile/anime_part_3_rapier.png");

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

    public static float scaleX() {
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.swordProjScaleX;
        return -1f;
    }

    public static float scaleY() {
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.swordProjScaleY;
        return -1f;
    }

    public static float scaleZ() {
        // return ClientNetworking.getAppropriateConfig().silverChariotSettings.swordProjScaleZ;
        return -1f;
    }

    @Override
    public void render(SilverChariotSwordProjectile $$0, float $$1, float $$2, PoseStack $$3, MultiBufferSource $$4, int $$5) {
        // super.render($$0, $$1, $$2, $$3, $$4, $$5);
        if (ClientUtil.canSeeStands(Minecraft.getInstance().player)) {
            $$3.pushPose();
            // $$3.mulPose(Axis.YP.rotationDegrees(Mth.rotLerp($$2, $$0.yRotO, $$0.getYRot()) + 180.0F));
            // $$3.mulPose(Axis.ZP.rotationDegrees(Mth.lerp($$2, $$0.xRotO, $$0.getXRot()) - 90.0F));

            $$3.mulPose(Axis.YP.rotationDegrees(Mth.rotLerp($$2, $$0.yRotO, $$0.getYRot())));
            $$3.mulPose(Axis.XP.rotationDegrees(Mth.lerp($$2, $$0.xRotO, $$0.getXRot())));

            // $$3.scale(1.5f, 1.5f, 1.5f);

            $$3.scale(scaleX(), scaleY(), scaleZ());

            RenderType $$6 = RenderType.entityTranslucent(this.getTextureLocation($$0));
            // VertexConsumer $$7 = ItemRenderer.getFoilBufferDirect($$4, this.model.renderType(this.getTextureLocation($$0)), false, false);// $$0.isFoil());
            VertexConsumer $$7 = ItemRenderer.getFoilBufferDirect($$4, $$6, false, false);// $$0.isFoil());
            byte bt = $$0.getUser() != null ? ((StandUser) $$0.getUser()).roundabout$getStandSkin() : 0;
            // this.model.renderToBuffer($$3, $$7, $$5, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            if (bt == SilverChariotEntity.PHARAOH) {
                this.pharaohModel.renderToBuffer($$3, $$7, $$5, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            } else if (bt == SilverChariotEntity.ANUBIS_CHARIOT) {
                this.anubisModel.renderToBuffer($$3, $$7, $$5, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            } else {
                this.model.renderToBuffer($$3, $$7, $$5, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
            $$3.popPose();
            // super.render($$0, $$1, $$2, $$3, $$4, $$5);
        }
    }

    public static ResourceLocation getSkin(byte bt) {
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
    public ResourceLocation getTextureLocation(SilverChariotSwordProjectile entity) {
        // byte bt = ((StandUser) entity.getUser()).roundabout$getStandSkin();
        byte bt = entity.getUser() != null ? ((StandUser) entity.getUser()).roundabout$getStandSkin() : 0;
        // return getSkin(bt);
        return SilverChariotBaseRenderer.getSkin(bt);
    }
}
