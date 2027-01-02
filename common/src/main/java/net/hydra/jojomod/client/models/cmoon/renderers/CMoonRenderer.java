package net.hydra.jojomod.client.models.cmoon.renderers;

import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.client.models.cmoon.CMoonModel;
import net.hydra.jojomod.client.models.cmoon.FlightOrientation;
import net.hydra.jojomod.client.models.cmoon.layers.CMoonAfterimagesLayer;
import net.hydra.jojomod.client.models.cmoon.layers.HeavenAscentRaysLayer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.client.models.stand.renderers.StandRenderer;
import net.hydra.jojomod.entity.cmoon.CMoonEntity;
import net.hydra.jojomod.util.cmoon.Mechanics;
import net.hydra.jojomod.util.gravity.GravityAPI;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import org.joml.Quaternionf;

public class CMoonRenderer extends StandRenderer<CMoonEntity> {
    private static final ResourceLocation ORIGINAL = texture("anime");
    private static final ResourceLocation BLUE_MOON = texture("blue_moon");
    private static final ResourceLocation SEA_MOON = texture("sea_moon");
    private static final ResourceLocation NEGATIVE_MOON = texture("negative_moon");
    private static final ResourceLocation GENTLEMAN = texture("gentleman");
    private static final ResourceLocation GREY = texture("grey");
    private static final ResourceLocation SUMMER_MOON = texture("summer_moon");
    private static final ResourceLocation AZURE = texture("azure");
    private static final ResourceLocation MINT = texture("mint");
    private static final ResourceLocation DEIMOS = texture("deimos");
    private static final ResourceLocation HEAVENS_DREAM = texture("heavens_dream");
    private static final ResourceLocation HALF_WAY_TO_HEAVEN = texture("half_way_to_heaven");

    private static final ResourceLocation ULTIMATE_REQUIEM = texture("ultimate_requiem");
    private static final ResourceLocation JADE_ERA = texture("jade_era");
    private static final ResourceLocation FALSE_IDOL = texture("false_idol");
    private final CMoonModel baseModel, ultimateModel, deimosModel;

    private static ResourceLocation texture(String name) {
        return Roundabout.location("textures/stand/cmoon/" + name + ".png");
    }

    public CMoonRenderer(EntityRendererProvider.Context c) {
        super(c, new CMoonModel(c.bakeLayer(CMoonModel.LAYER)), 0);
        baseModel = (CMoonModel) getModel();
        deimosModel = new CMoonModel(c.bakeLayer(CMoonModel.DEIMOS_LAYER), false, true);
        ultimateModel = new CMoonModel(c.bakeLayer(CMoonModel.ULTIMATE_LAYER), true);
        addLayer(new CMoonAfterimagesLayer(this));
        addLayer(new HeavenAscentRaysLayer(this));
    }

    @Override
    public void render(CMoonEntity e, float yaw, float partial, PoseStack poses, MultiBufferSource buffers, int light) {
        this.model = CMoonEntity.isUltimateSkin(e.getSkin()) ? ultimateModel
                : e.getSkin() == CMoonEntity.DEIMOS_SKIN ? deimosModel : baseModel;
        poses.pushPose();
        if (!e.getDisplay() && (e.getAnimation() == CMoonEntity.FLOAT || e.getAnimation() == CMoonEntity.FLOAT_HIT)) {
            var renderedGravity = ((IEntityAndData) e).roundabout$getExclusiveLayers()
                    ? GravityAPI.getGravityDirection(e) : Direction.DOWN;
            var renderedRotation = new Quaternionf();
            if (((IEntityAndData) e).roundabout$getExclusiveLayers()) {
                var animation = GravityAPI.getRotationAnimation(e);
                if (animation != null) {
                    long time = e.level().getGameTime() * 50L + (long) (partial % 1f * 50f);
                    renderedRotation.set(animation.getCurrentGravityRotation(renderedGravity, time)).conjugate();
                }
            }
            poses.mulPose(FlightOrientation.correction(renderedRotation, e.flightGravity()));
        }
        float scale = Mechanics.standScale(e.getSizePercent(), e.isBaby(), CMoonModel.firstPersonView(e));
        poses.scale(scale, scale, scale);
        super.render(e, yaw, partial, poses, buffers, light);
        poses.popPose();
    }

    @Override
    protected void setupRotations(CMoonEntity e, PoseStack poses, float age, float bodyYaw, float partial) {
        boolean flight = !e.getDisplay()
                && (e.getAnimation() == CMoonEntity.FLOAT || e.getAnimation() == CMoonEntity.FLOAT_HIT);

        super.setupRotations(e, poses, age, flight ? e.flightYaw() : bodyYaw, partial);
    }

    @Override
    protected RenderType getRenderType(CMoonEntity e, boolean body, boolean translucent, boolean outline) {
        return super.getRenderType(e, body, true, outline);
    }

    @Override
    public ResourceLocation getTextureLocation(CMoonEntity e) {
        return switch (e.getSkin()) {
            case CMoonEntity.BLUE_MOON_SKIN -> BLUE_MOON;
            case CMoonEntity.SEA_MOON_SKIN -> SEA_MOON;
            case CMoonEntity.NEGATIVE_MOON_SKIN -> NEGATIVE_MOON;
            case CMoonEntity.GENTLEMAN_SKIN -> GENTLEMAN;
            case CMoonEntity.GREY_SKIN -> GREY;
            case CMoonEntity.SUMMER_MOON_SKIN -> SUMMER_MOON;
            case CMoonEntity.AZURE_SKIN -> AZURE;
            case CMoonEntity.MINT_SKIN -> MINT;
            case CMoonEntity.DEIMOS_SKIN -> DEIMOS;
            case CMoonEntity.HEAVENS_DREAM_SKIN -> HEAVENS_DREAM;
            case CMoonEntity.HALF_WAY_TO_HEAVEN_SKIN -> HALF_WAY_TO_HEAVEN;
            case CMoonEntity.ULTIMATE_REQUIEM_SKIN -> ULTIMATE_REQUIEM;
            case CMoonEntity.JADE_ERA_SKIN -> JADE_ERA;
            case CMoonEntity.FALSE_IDOL_SKIN -> FALSE_IDOL;
            default -> ORIGINAL;
        };
    }

    @Override
    public float getStandOpacity(CMoonEntity e) {
        return (e.isRemoteControlled() ? 1 : super.getStandOpacity(e)) * e.flightAlpha();
    }
}
