package net.hydra.jojomod.client.models.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.entity.projectile.PWBigMeteorEntity;
import net.hydra.jojomod.entity.projectile.PWBigStarEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class PWBigStarModel<T extends PWBigStarEntity> extends HierarchicalModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Roundabout.MOD_ID, "pw_big_star"), "main");
    private final ModelPart Fireball;
    private final ModelPart Root;

    public PWBigStarModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        this.Root = root;
        this.Fireball = root.getChild("Fireball");
    }

    public static LayerDefinition createBodyLayer() {
        /*MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Fireball = partdefinition.addOrReplaceChild("Fireball", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -9.75F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.75F, 0.0F, 3.1416F, 0.0F, 0.0F));
        //TODO: FIX THIS MODEL

        //-4
        PartDefinition layer = Fireball.addOrReplaceChild("layer", CubeListBuilder.create().texOffs(6, 22).addBox(-2.5F, -15.0F, -1.5F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(4, 16).addBox(-2.5F, -11.0F, -6.5F, 5.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.25F, 0.0F));

		PartDefinition cube_r1 = layer.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(5, 21).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0049F, 2.9154F, -1.0472F, 0.0F, 0.0F));

		PartDefinition cube_r2 = layer.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(5, 21).addBox(-2.5F, 0.2054F, -4.145F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.7054F, -3.489F, 1.0472F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);*/
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Fireball = partdefinition.addOrReplaceChild("Fireball", CubeListBuilder.create().texOffs(4, 0).addBox(-3.5F, -4.002F, -3.4662F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(10, 22).addBox(-2.5F, -7.002F, -1.4662F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 12).addBox(-2.5F, -3.002F, -6.4662F, 5.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5F, -0.0338F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r1 = Fireball.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(9, 21).addBox(-2.5F, -1.7724F, 3.3591F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.502F, 0.0338F, -1.0472F, 0.0F, 0.0F));

        PartDefinition cube_r2 = Fireball.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(9, 21).addBox(-2.5F, -1.9189F, -7.4436F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.502F, 0.0338F, 1.0472F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);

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



