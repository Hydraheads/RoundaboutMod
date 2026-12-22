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

        PartDefinition Fireball = partdefinition.addOrReplaceChild("Fireball", CubeListBuilder.create().texOffs(6, 9).addBox(-1.5F, 17.4792F, -1.5017F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 21.41F, -0.0072F, 3.1416F, 0.0F, 0.0F));

        //-18
        PartDefinition layer = Fireball.addOrReplaceChild("layer", CubeListBuilder.create().texOffs(9, 11).addBox(-0.5F, -2.41F, -22.0071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(5, 7).addBox(-0.5F, -1.41F, -24.0071F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r1 = layer.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(9, 11).addBox(-0.5F, -0.8602F, 1.384F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -21.5F, -1.0472F, 0.0F, 0.0F));

        PartDefinition cube_r2 = layer.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(1, 9).addBox(-0.5F, -0.8534F, -2.3801F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -21.5F, 1.0472F, 0.0F, 0.0F));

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



