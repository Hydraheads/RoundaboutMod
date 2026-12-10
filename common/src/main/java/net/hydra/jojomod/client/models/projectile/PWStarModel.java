package net.hydra.jojomod.client.models.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.projectile.PWBigStarEntity;
import net.hydra.jojomod.entity.projectile.PWMeteorEntity;
import net.hydra.jojomod.entity.projectile.PWStarEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class PWStarModel<T extends PWBigStarEntity> extends HierarchicalModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Roundabout.MOD_ID, "pw_star"), "main");
    private final ModelPart Fireball;
    private final ModelPart Root;
    private final ModelPart layer;

    public PWStarModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        this.Root = root;
        this.Fireball = root.getChild("Fireball");
        this.layer = this.Fireball.getChild("layer");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

     /*   PartDefinition layer = Fireball.addOrReplaceChild("layer", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -4.0F, -3.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 10).addBox(-2.0F, -14.0F, -2.0F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
*/

        PartDefinition Fireball = partdefinition.addOrReplaceChild("Fireball", CubeListBuilder.create().texOffs(6, 9).addBox(-2.0F, -3.5F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 2.5F, -0.5F));

        PartDefinition layer = Fireball.addOrReplaceChild("layer", CubeListBuilder.create().texOffs(9, 11).addBox(-1F, -1F, -3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 9).addBox(-1.0F, -3F, -2F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0277F, 0.0022F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r1 = layer.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(1, 0).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.85F, 1.0F, -0.6109F, 0.0F, 0.0F));

        PartDefinition cube_r2 = layer.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(1, 0).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.9F, 1.0F, 0.6109F, 0.0F, 0.0F));


        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    public void setLayerRotation(float xRot, float x, float y, float z) {
        this.layer.xRot = xRot;
        this.layer.x = x;
        this.layer.y = y;
        this.layer.z = z;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        Fireball.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
    @Override
    public ModelPart root() {
        return Root;
    }

}



