package net.hydra.jojomod.client.models.heaven;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.Roundabout;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.joml.Vector3f;

public class GreenBabyModel extends HierarchicalModel<Entity> {
    public static final GreenBabyModel INSTANCE = new GreenBabyModel();
    private static final ResourceLocation TEXTURE = Roundabout.location("textures/entity/heaven/green_baby.png");
    private final ModelPart root = GreenBabyMesh.layer().bakeRoot();
    private final ModelPart head = root.getChild("Green_Baby").getChild("Green_Baby2")
            .getChild("head").getChild("head2").getChild("regular_head");
    private final ModelPart closedMouth = head.getChild("mouth0");
    private final ModelPart mouth = head.getChild("mouth1");
    private final ModelPart openMouth = head.getChild("mouth2");
    private final ModelPart[] mouths = {closedMouth, mouth, openMouth};
    private final Vector3f animationCache = new Vector3f();

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
            float netHeadYaw, float headPitch) {}

    public void render(PoseStack pose, MultiBufferSource buffers, int light, int overlay,
            AnimationDefinition animation, long millis) {
        root.getAllParts().forEach(ModelPart::resetPose);
        KeyframeAnimations.animate(this, animation, millis, 1.0F, animationCache);
        boolean fusion = animation == GreenBabyFusionAnimation.BABY;
        openMouth.visible = fusion && openMouth.xScale >= 0.5F;
        mouth.visible = fusion && !openMouth.visible && mouth.xScale >= 0.5F;
        closedMouth.visible = !openMouth.visible && !mouth.visible;
        for (ModelPart part : mouths) {
            part.xScale = part.yScale = part.zScale = 1;
        }
        renderToBuffer(pose, buffers.getBuffer(renderType(TEXTURE)), light, overlay, 1, 1, 1, 1);
    }
}
