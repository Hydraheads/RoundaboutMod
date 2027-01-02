package net.hydra.jojomod.client.models.projectile.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hydra.jojomod.entity.projectile.SpinThrownItemEntity;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowBehavior;
import net.hydra.jojomod.powers.power_types.spin.SpinThrowRegistry;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Map;

public class SpinThrownItemRenderer extends EntityRenderer<SpinThrownItemEntity> {
    private final ItemRenderer itemRenderer;
    private final Map<SpinThrowBehavior, DisplayEntry> displayEntities = new HashMap<>();
    private Level cachedLevel;
    private record DisplayEntry(EntityType<?> type, Entity entity) {}

    public SpinThrownItemRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
    }

    // literally just thrown item renderer but it spins and also allows for other models
    @Override
    public void render(SpinThrownItemEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.tickCount < 2 && this.entityRenderDispatcher.camera.getEntity().distanceToSqr(entity) < 12.25D) {
            return;
        }

        ItemStack baseStack = entity.getItem();
        SpinThrowBehavior behavior = SpinThrowRegistry.get(baseStack.getItem());
        boolean held = behavior != null && behavior.shouldHoldPosition(entity);

        EntityType<?> displayEntityType = behavior != null ? behavior.getDisplayEntityType(entity) : null;
        if (displayEntityType != null && displayEntityType != entity.getType()) {
            Entity display = getOrCreateDisplayEntity(behavior, displayEntityType, entity);
            if (display != null) {
                EntityRenderer<? super Entity> renderer = this.entityRenderDispatcher.getRenderer(display);
                if (renderer != null) {
                    syncDisplayEntity(display, entity);
                    poseStack.pushPose();
                    if (held) {
                        float openProgress = Math.min((entity.getStateTicks() + partialTick) / 6.0F, 1.0F);
                        float scale = 0.75F + 0.4F * openProgress;
                        poseStack.scale(scale, scale, scale);
                        poseStack.mulPose(Axis.YP.rotationDegrees((entity.tickCount + partialTick) * 60.0F));
                    } else {
                        poseStack.mulPose(Axis.YP.rotationDegrees((entity.tickCount + partialTick) * 90.0F));
                    }
                    poseStack.translate(0.0F, -display.getBbHeight() * 0.5F, 0.0F);
                    renderer.render(display, 0.0F, partialTick, poseStack, buffer, packedLight);
                    poseStack.popPose();
                    super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
                    return;
                }
            }
        }

        ItemStack renderStack = behavior != null ? behavior.getDisplayItem(entity) : baseStack;

        poseStack.pushPose();
        ItemDisplayContext context;
        if (held) {
            float openProgress = Math.min((entity.getStateTicks() + partialTick) / 6.0F, 1.0F);
            float scale = 0.75F + 0.4F * openProgress;
            poseStack.scale(scale, scale, scale);
            poseStack.mulPose(Axis.YP.rotationDegrees((entity.tickCount + partialTick) * 60.0F));
            context = ItemDisplayContext.FIXED;
        } else {
            poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            poseStack.mulPose(Axis.YP.rotationDegrees((entity.tickCount + partialTick) * 90.0F));
            context = ItemDisplayContext.GROUND;
        }

        this.itemRenderer.renderStatic(
                renderStack,
                context,
                packedLight,
                OverlayTexture.NO_OVERLAY,
                poseStack,
                buffer,
                entity.level(),
                entity.getId()
        );
        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    private Entity getOrCreateDisplayEntity(SpinThrowBehavior behavior, EntityType<?> type, SpinThrownItemEntity source) {
        Level level = source.level();
        if (this.cachedLevel != level) {
            this.displayEntities.clear();
            this.cachedLevel = level;
        }
        DisplayEntry existing = this.displayEntities.get(behavior);
        if (existing != null && existing.type() == type) {
            return existing.entity();
        }
        Entity created = type.create(level);
        if (created != null) {
            behavior.configureDisplayEntity(source, created);
            created.refreshDimensions();
        }
        this.displayEntities.put(behavior, new DisplayEntry(type, created));
        return created;
    }

    private void syncDisplayEntity(Entity display, SpinThrownItemEntity source) {
        display.tickCount = source.tickCount;
        display.setPos(source.getX(), source.getY(), source.getZ());
        display.xo = source.xo;
        display.yo = source.yo;
        display.zo = source.zo;
        display.setYRot(0.0F);
        display.yRotO = 0.0F;
        display.setXRot(0.0F);
        display.xRotO = 0.0F;
        if (display instanceof LivingEntity living) {
            living.yBodyRot = 0.0F;
            living.yBodyRotO = 0.0F;
            living.yHeadRot = 0.0F;
            living.yHeadRotO = 0.0F;
        }
    }

    @Override
    public ResourceLocation getTextureLocation(SpinThrownItemEntity entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}