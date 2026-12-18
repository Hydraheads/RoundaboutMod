package net.hydra.jojomod.client.models.badCompanyTroops.renderers.Plane;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hydra.jojomod.client.models.badCompanyTroops.BCPlaneModel;
import net.hydra.jojomod.client.models.badCompanyTroops.BCTankModel;
import net.hydra.jojomod.client.models.badCompanyTroops.renderers.Tank.BCTankBaseRenderer;
import net.hydra.jojomod.client.models.layers.ModEntityRendererClient;
import net.hydra.jojomod.entity.badCompanyTroops.BCPlane;
import net.hydra.jojomod.entity.badCompanyTroops.BCTank;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.jetbrains.annotations.Nullable;

public class BCPlaneRenderer extends BCPlaneBaseRenderer {
    public BCPlaneRenderer(EntityRendererProvider.Context context) {
        super(context, new BCPlaneModel<>(context.bakeLayer(ModEntityRendererClient.BAD_COMPANY_PLANE_LAYER)), 0f);
    }
}
