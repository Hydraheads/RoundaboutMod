package net.hydra.jojomod.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.zetalasis.client.shader.RCoreShader;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

import javax.annotation.Nullable;

public final class AirLensClientRender extends RenderType {
    @Nullable
    private static TextureTarget sceneCopyTarget;
    private static int lastCapturedFrame = -1;
    private static int frameCounter = 0;

    private static final RenderType AIR_LENS_RENDER_TYPE = create(
            "jojomod_air_lens",
            DefaultVertexFormat.POSITION_COLOR_TEX,
            VertexFormat.Mode.QUADS,
            256,
            false,
            true,
            CompositeState.builder()
                    .setShaderState(new ShaderStateShard(() -> RCoreShader.roundabout$airLensProgram))
                    .setTextureState(new EmptyTextureStateShard(
                            () -> RenderSystem.setShaderTexture(0, getSceneTextureId()),
                            () -> {}
                    ))
                    .setTransparencyState(NO_TRANSPARENCY)
                    .setCullState(NO_CULL)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setWriteMaskState(COLOR_WRITE)
                    .createCompositeState(false)
    );

    private AirLensClientRender(String name, VertexFormat format, VertexFormat.Mode mode, int bufferSize, boolean affectsCrumbling, boolean sortOnUpload, Runnable setupState, Runnable clearState) {
        super(name, format, mode, bufferSize, affectsCrumbling, sortOnUpload, setupState, clearState);
    }

    public static void onRenderTickStart() {
        frameCounter++;
    }

    public static void captureSceneIfNeeded() {
        if (lastCapturedFrame == frameCounter) {
            return;
        }
        lastCapturedFrame = frameCounter;

        RenderTarget main = Minecraft.getInstance().getMainRenderTarget();
        if (sceneCopyTarget == null) {
            sceneCopyTarget = new TextureTarget(main.width, main.height, false, Minecraft.ON_OSX);
            sceneCopyTarget.setFilterMode(GL11.GL_LINEAR);
        } else if (sceneCopyTarget.width != main.width || sceneCopyTarget.height != main.height) {
            sceneCopyTarget.resize(main.width, main.height, Minecraft.ON_OSX);
            sceneCopyTarget.setFilterMode(GL11.GL_LINEAR);
        }

        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, main.frameBufferId);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, sceneCopyTarget.frameBufferId);
        GL30.glBlitFramebuffer(
                0, 0, main.width, main.height,
                0, 0, main.width, main.height,
                GL11.GL_COLOR_BUFFER_BIT, GL11.GL_NEAREST
        );
        main.bindWrite(false);
    }

    public static void recaptureScene() {
        lastCapturedFrame = -1;
        captureSceneIfNeeded();
    }

    public static int getSceneTextureId() {
        return sceneCopyTarget != null ? sceneCopyTarget.getColorTextureId() : 0;
    }

    public static RenderType getRenderType() {
        return AIR_LENS_RENDER_TYPE;
    }
}