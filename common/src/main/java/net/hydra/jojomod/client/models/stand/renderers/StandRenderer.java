package net.hydra.jojomod.client.models.stand.renderers;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IEntityAndData;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IStickyFingersDismemberment;
import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.objects.GrabbedMobSoul;
import net.hydra.jojomod.entity.stand.ManhattanTransferEntity;
import net.hydra.jojomod.entity.stand.SoftAndWetEntity;
import net.hydra.jojomod.entity.stand.StandEntity;
import net.hydra.jojomod.entity.visages.CloneEntity;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.powers.StandPowers;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.visagedata.VisageData;
import net.hydra.jojomod.item.MaskItem;
import net.hydra.jojomod.util.config.ConfigManager;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class StandRenderer<T extends StandEntity> extends MobRenderer<T, StandModel<T>> {
    /**Stand renderers should all extend this, because it is used
     * to make sure stand lighting doesn't mess up when they clip through blocks.*/
    public StandRenderer(EntityRendererProvider.Context context, StandModel<T> entityModel, float f) {
        super(context, entityModel, f);
        this.shadowRadius = 0;
        this.shadowStrength = 0;
        this.addLayer(new StandHeldItemLayer<>(this, context.getItemInHandRenderer()));
    }



    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return null;
    }



    @Override
    public void render(T mobEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i) {
        if (mobEntity.firstRenderFrame){
            mobEntity.firstRenderFrame = false;
            mobEntity.setupAnimationStates();
        }
        LocalPlayer lp = Minecraft.getInstance().player;
        float maxfade = 100;
        LivingEntity User = mobEntity.getUser();

        // Stand invisibility can be bypassed by custom stand renderers, so suppress
        // the render itself while its owner is hidden inside Sticky Fingers' zipper.
        if (User instanceof IStickyFingersDismemberment zipperState
                && zipperState.roundabout$isInZipperDimension()) {
            return;
        }

        if ((User != null && ((IEntityAndData)User).roundabout$getTrueInvisibility() > -1) ||
                ((IEntityAndData)mobEntity).roundabout$getTrueInvisibility() > -1){
            return;
        }

        if (User != null && !mobEntity.getUser().is(lp) && ((IEntityAndData)User).roundabout$getTrueInvisibilityManhattan() < 1 && ClientUtil.checkIfClientCanSeeMobsForWindVision()){
            return;
        }

        if (lp !=null) {
            IPlayerEntity ipe = ((IPlayerEntity) lp);
            if (User != null && mobEntity.getUser().is(lp)) {

                StandUser standUser = ((StandUser)mobEntity.getUser());
                StandPowers powers = standUser.roundabout$getStandPowers();

                /**
                 if (powers.isPiloting()){
                 if (powers.getPilotingStand() != null && powers.getPilotingStand().is(mobEntity)){
                 boolean fp = Minecraft.getInstance().options.getCameraType().isFirstPerson();
                 if (fp){
                 return;
                 }
                 }
                 }
                 **/

                if (standUser.roundabout$getStandPowers().getActivePower() == PowerIndex.NONE){
                    maxfade = ConfigManager.getClientConfig().opacitySettings.opacityOfStand;
                    if (ConfigManager.getClientConfig().opacitySettings.opacityOfStand <= 0.1F){
                        return;
                    }
                } else {
                    maxfade = ConfigManager.getClientConfig().opacitySettings.opacityWhileAttacking;
                    if (ConfigManager.getClientConfig().opacitySettings.opacityWhileAttacking <= 0.1F){
                        return;
                    }
                }
            } else {
                maxfade = ConfigManager.getClientConfig().opacitySettings.opacityOfOthers;
                if (ConfigManager.getClientConfig().opacitySettings.opacityOfOthers <= 0.1F){
                    return;
                }
            }
        }

        if(!(mobEntity instanceof GrabbedMobSoul)) {
            if (User != null && User.isBaby()) {
                matrixStack.scale(0.6F, 0.6F, 0.6F);
                this.model.young = true;
            } else {
                this.model.young = false;
            }
        } else {
            this.model.young = false;
        }

        if (User instanceof Player PE){
            ItemStack stack = ((IPlayerEntity)PE).roundabout$getMaskSlot();
            if (!stack.isEmpty() && stack.getItem() instanceof MaskItem mi){
                VisageData vd = mi.visageData.generateVisageData(mobEntity);
                Vec3 vec = mi.visageData.generateVisageData(PE).sizeModifier();
                matrixStack.scale((float) vec.x, (float) vec.y, (float) vec.z);
            }
        } if (User instanceof CloneEntity CE){
            ItemStack stack = CE.getVisage();
            if (!stack.isEmpty() && stack.getItem() instanceof MaskItem mi){
                VisageData vd = mi.visageData.generateVisageData(mobEntity);
                Vec3 vec = mi.visageData.generateVisageData(CE).sizeModifier();
                matrixStack.scale((float) vec.x, (float) vec.y, (float) vec.z);
            }
        }

        maxfade*= 0.01F;
        if (!ClientUtil.canSeeStands(lp) && !mobEntity.forceVisible){
            mobEntity.fadePercent = MainUtil.controlledLerp(ClientUtil.getDelta(), (mobEntity.fadePercent), 0, 0.72f);
        } else {
            float opacity = getStandOpacity(mobEntity);
            opacity *= (mobEntity.getFadePercent()*0.01F);
            mobEntity.fadePercent = MainUtil.controlledLerp(ClientUtil.getDelta(), mobEntity.fadePercent, opacity*maxfade, 0.72f);
        }
        (this.model).setAlpha(mobEntity.fadePercent);

        if (mobEntity.fadePercent <= 0  || maxfade <= 0){
            return;
        }

        if (skipLighting(mobEntity)){
            super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, 15728880);
        } else {
            int plight = i;
            var owner = mobEntity.getUser();
            if (owner != null) {
                int tlight = getTrueLight(owner,g);
                if (plight < tlight && plight < 1){
                    plight = tlight;
                }
            }
            super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, plight);
        }
    }

    public boolean skipLighting(T entity){
        return false;
    }
    public final int getTrueLight(Entity entity, float tickDelta) {
        BlockPos blockPos = BlockPos.containing(entity.getLightProbePosition(tickDelta));
        return LightTexture.pack(this.getTrueBlockLight(entity, blockPos), this.getTrueSkyLight(entity, blockPos));
    }

    protected int getTrueSkyLight(Entity entity, BlockPos pos) {
        return entity.level().getBrightness(LightLayer.SKY, pos);
    }

    protected int getTrueBlockLight(Entity entity, BlockPos pos) {
        if (entity.isOnFire()) {
            return 15;
        }
        return entity.level().getBrightness(LightLayer.BLOCK, pos);
    }

    public float getStandOpacity(T entity){
        if (entity.forceVisible){
            return entity.getMaxFade();
        }
            int vis = entity.getFadeOut();
            int max = entity.getMaxFade();
            float tot = (float) ((((float) Math.min(vis+ ClientUtil.getDelta(),max) / max) * 1.3) - 0.3);
            if (tot < 0) {
                tot = 0;
            }
            return tot;
    }


    @Nullable
    @Override
    protected RenderType getRenderType(T entity, boolean showBody, boolean translucent, boolean showOutline) {
        return super.getRenderType(entity, showBody, true, showOutline);
    }

    public boolean hasGlowingParts(byte skin, int packedLight) {  return false; }

    public RenderType getGlowingReference(byte skin) {
        return null;
    }

    public int getGlowAmount(byte skin) {
        return 15728640;
    }
    public PoseStack modifyStack(PoseStack stack) {return stack;}

}
