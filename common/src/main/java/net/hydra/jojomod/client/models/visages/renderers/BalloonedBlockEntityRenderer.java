package net.hydra.jojomod.client.models.visages.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.entity.BalloonedBlockEntity;
import net.hydra.jojomod.access.IAccessEntityRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class BalloonedBlockEntityRenderer extends EntityRenderer<BalloonedBlockEntity> {
    private final BlockRenderDispatcher dispatcher;

    public BalloonedBlockEntityRenderer(EntityRendererProvider.Context $$0) {
        super($$0);
        this.shadowRadius = 0;
        this.shadowStrength = 0;
        this.dispatcher = $$0.getBlockRenderDispatcher();
    }


    public void render (BalloonedBlockEntity $$0, float $$1, float $$2, PoseStack $$3, MultiBufferSource $$4, int $$5) {
        BlockState $$6 = $$0.getBlockState();
        if ($$6.getRenderShape() == RenderShape.MODEL) {
            Level $$7 = $$0.level();
            if ($$6 != $$7.getBlockState($$0.blockPosition()) && $$6.getRenderShape() != RenderShape.INVISIBLE) {
                $$3.pushPose();
                BlockPos $$8 = BlockPos.containing($$0.getX(), $$0.getBoundingBox().maxY, $$0.getZ());
                $$3.translate((double)-0.5F, (double)0.0F, (double)-0.5F);
                //$$3.translate(0.00F,-0.00F,0.00F);
                this.dispatcher.getModelRenderer().tesselateBlock($$7,
                        this.dispatcher.getBlockModel($$6),
                        $$6, $$8, $$3,
                        $$4.getBuffer(ItemBlockRenderTypes.getMovingBlockRenderType($$6)),
                        false, RandomSource.create(), $$6.getSeed($$0.getStartPos()), OverlayTexture.NO_OVERLAY);
                $$3.popPose();
                super.render($$0, $$1, $$2, $$3, $$4, $$5);

                Entity entity = $$0.getLeashHolder();
                if (entity != null) {
                    this.renderLeash($$0, $$2, $$3, $$4, entity);
                }
            }
        }
    }

    private <E extends Entity> void renderLeash(BalloonedBlockEntity $$0, float $$1, PoseStack $$2, MultiBufferSource $$3, E holder) {
        $$2.pushPose();
        Vec3 vec3 = holder.getRopeHoldPosition($$1);
        double d0 = (double)(Mth.lerp($$1, $$0.getYRot(), $$0.getYRot()) * ((float)Math.PI / 180F)) + (Math.PI / 2D);
        Vec3 vec31 = $$0.getLeashOffset($$1);
        double d1 = Math.cos(d0) * vec31.z + Math.sin(d0) * vec31.x;
        double d2 = Math.sin(d0) * vec31.z - Math.cos(d0) * vec31.x;
        double d3 = Mth.lerp((double)$$1, $$0.xo, $$0.getX()) + d1;
        double d4 = Mth.lerp((double)$$1, $$0.yo, $$0.getY()) + vec31.y;
        double d5 = Mth.lerp((double)$$1, $$0.zo, $$0.getZ()) + d2;
        $$2.translate(d1, vec31.y, d2);
        float f = (float)(vec3.x - d3);
        float f1 = (float)(vec3.y - d4);
        float f2 = (float)(vec3.z - d5);
        float f3 = 0.025F;
        VertexConsumer vertexconsumer = $$3.getBuffer(RenderType.leash());
        Matrix4f matrix4f = $$2.last().pose();
        float f4 = Mth.invSqrt(f * f + f2 * f2) * 0.025F / 2.0F;
        float f5 = f2 * f4;
        float f6 = f * f4;
        BlockPos blockpos = BlockPos.containing($$0.getEyePosition($$1));
        BlockPos blockpos1 = BlockPos.containing(holder.getEyePosition($$1));
        int i = this.getBlockLightLevel($$0, blockpos);
        //int j = this.entityRenderDispatcher.getRenderer(holder).getBlockLightLevel(holder, blockpos1);
        int j = ((IAccessEntityRenderer)entityRenderDispatcher.getRenderer(holder)).roundabout$getBlockLightLevel(holder, blockpos1);
        int k = $$0.level().getBrightness(LightLayer.SKY, blockpos);
        int l = $$0.level().getBrightness(LightLayer.SKY, blockpos1);

        for(int i1 = 0; i1 <= 24; ++i1) {
            addVertexPair(vertexconsumer, matrix4f, f, f1, f2, i, j, k, l, 0.025F, 0.025F, f5, f6, i1, false);
        }

        for(int j1 = 24; j1 >= 0; --j1) {
            addVertexPair(vertexconsumer, matrix4f, f, f1, f2, i, j, k, l, 0.025F, 0.0F, f5, f6, j1, true);
        }

        $$2.popPose();
    }

    private static void addVertexPair(VertexConsumer p_174308_, Matrix4f p_254405_, float p_174310_, float p_174311_, float p_174312_, int p_174313_, int p_174314_, int p_174315_, int p_174316_, float p_174317_, float p_174318_, float p_174319_, float p_174320_, int p_174321_, boolean p_174322_) {
        float f = (float)p_174321_ / 24.0F;
        int i = (int)Mth.lerp(f, (float)p_174313_, (float)p_174314_);
        int j = (int)Mth.lerp(f, (float)p_174315_, (float)p_174316_);
        int k = LightTexture.pack(i, j);
        float f1 = p_174321_ % 2 == (p_174322_ ? 1 : 0) ? 0.7F : 1.0F;
        float f2 = 0.5F * f1;
        float f3 = 0.4F * f1;
        float f4 = 0.3F * f1;
        float f5 = p_174310_ * f;
        float f6 = p_174311_ > 0.0F ? p_174311_ * f * f : p_174311_ - p_174311_ * (1.0F - f) * (1.0F - f);
        float f7 = p_174312_ * f;
        p_174308_.vertex(p_254405_, f5 - p_174319_, f6 + p_174318_, f7 + p_174320_).color(f2, f3, f4, 1.0F).uv2(k).endVertex();
        p_174308_.vertex(p_254405_, f5 + p_174319_, f6 + p_174317_ - p_174318_, f7 - p_174320_).color(f2, f3, f4, 1.0F).uv2(k).endVertex();
    }

    public ResourceLocation getTextureLocation(BalloonedBlockEntity $$0) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
