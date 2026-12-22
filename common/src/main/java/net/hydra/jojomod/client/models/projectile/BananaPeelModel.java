package net.hydra.jojomod.client.models.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class BananaPeelModel extends Model {
    public static final ModelLayerLocation
            LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "banana_peel"), "main");
    private final ModelPart group;

    public BananaPeelModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        this.group = root.getChild("group");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition group = partdefinition.addOrReplaceChild("group", CubeListBuilder.create().texOffs(3, 0).addBox(-1.0F, 0.0F, 1.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(3, 10).addBox(-1.0F, 0.1F, 1.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(-2, 2).addBox(-4.0F, 0.0F, -1.0F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(-2, 12).addBox(-4.0F, 0.1F, -1.0F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(3, 3).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(3, 13).addBox(-1.0F, 0.1F, -4.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(-2, 0).addBox(1.0F, 0.0F, -1.0F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(-2, 10).addBox(1.0F, 0.1F, -1.0F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 4).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(8, 6).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.1F, 0.0F));

        return LayerDefinition.create(meshdefinition, 16, 16);
    }


    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
            float red, float green, float blue, float alpha) {
        group.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
