package net.hydra.jojomod.client.models.badCompanyTroops;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hydra.jojomod.client.models.badCompanyTroops.animations.BCPlaneAnimations;
import net.hydra.jojomod.client.models.badCompanyTroops.animations.BCSoldierAnimations;
import net.hydra.jojomod.client.models.stand.StandModel;
import net.hydra.jojomod.entity.badCompanyTroops.BCPlane;
import net.hydra.jojomod.entity.badCompanyTroops.BCTank;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class BCPlaneModel<T extends BCPlane> extends StandModel<T>  {
    private final ModelPart stand2;
    private final ModelPart propeller;
    private final ModelPart propellerSmol;
    private final ModelPart wings;


    public BCPlaneModel(ModelPart root) {
        this.stand = root.getChild("stand");
        this.stand2 = this.stand.getChild("stand2");
        this.body = this.stand2.getChild("body");
        this.propeller = this.body.getChild("propeller");
        this.propellerSmol = this.body.getChild("propellerSmol");
        this.wings = this.body.getChild("wings");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stand = partdefinition.addOrReplaceChild("stand", CubeListBuilder.create(), PartPose.offset(0.0F, 20.5F, 0.0F));

        PartDefinition stand2 = stand.addOrReplaceChild("stand2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition body = stand2.addOrReplaceChild("body", CubeListBuilder.create().texOffs(20, 20).addBox(-1.5015F, -0.5F, -2.55F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(14, 30).addBox(1.4985F, 1.5F, -0.55F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(16, 30).addBox(-1.5015F, 1.5F, -0.55F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 11).addBox(-2.0015F, 2.5F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
                .texOffs(30, 11).addBox(0.9985F, 2.5F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
                .texOffs(5, 24).addBox(-0.5015F, -0.5F, 2.45F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(20, 27).addBox(-1.0015F, -1.5F, -2.05F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(10, 30).addBox(-0.5015F, -2.5F, -0.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(30, 6).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0015F, 0.0F, -2.55F, -0.6981F, 0.0F, 0.0F));

        PartDefinition propeller = body.addOrReplaceChild("propeller", CubeListBuilder.create().texOffs(28, 30).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 0.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(28, 42).addBox(-6.0F, 0.1F, -6.0F, 12.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0015F, -2.6F, -0.05F, 0.0F, -1.5708F, 0.0F));

        PartDefinition propellerSmol = body.addOrReplaceChild("propellerSmol", CubeListBuilder.create().texOffs(0, -3).addBox(-0.1F, -1.5F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5015F, 0.0F, 5.95F));

        PartDefinition wings = body.addOrReplaceChild("wings", CubeListBuilder.create().texOffs(0, 30).addBox(1.4985F, -1.5F, -2.05F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(30, 0).addBox(-2.5015F, -1.5F, -2.05F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 14).addBox(-7.0015F, -0.5F, -2.05F, 14.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F))
                .texOffs(20, 19).addBox(-7.0015F, 0.25F, -0.05F, 14.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }


    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing,limbSwingAmount, ageInTicks, netHeadYaw, headPitch);

        stand2.yRot = netHeadYaw * ((float) Math.PI / 180F);

        defaultModifiers(entity);

        this.animate(entity.idle, BCPlaneAnimations.idle, ageInTicks, 1.0f);

    }

    @Override
    public ModelPart root() {
        return stand;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        super.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
