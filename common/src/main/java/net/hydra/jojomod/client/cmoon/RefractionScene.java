package net.hydra.jojomod.client.cmoon;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hydra.jojomod.Roundabout;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL30;

final class RefractionScene {
    enum Capture {
        UNAVAILABLE,
        COLOR,
        COLOR_AND_DEPTH
    }

    private RenderTarget scene;
    private Source source;
    private boolean colorValidated;
    private boolean depthValidated;
    private boolean colorFailed;
    private boolean depthFailed;

    Capture capture(RenderTarget main, boolean needsDepth, boolean needsColorOnly) {
        if (main.width < 1 || main.height < 1 || main.frameBufferId <= 0 || main.getColorTextureId() <= 0
                || GL30.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING) != main.frameBufferId
                || GL30.glGetInteger(GL30.GL_SAMPLES) != 0) {
            return Capture.UNAVAILABLE;
        }
        Source current = new Source(main.frameBufferId, main.getColorTextureId(), main.getDepthTextureId(),
                main.width, main.height);
        if (!current.equals(source)) {
            reset();
            source = current;
        }
        if (colorFailed || depthFailed && !needsColorOnly) return Capture.UNAVAILABLE;

        int readFramebuffer = GL30.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        int[] viewport = null;
        try {
            GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, main.frameBufferId);
            boolean copyDepth = needsDepth && !depthFailed;
            if (copyDepth && !depthValidated && !hasDepthTexture(GL30.GL_READ_FRAMEBUFFER, current.depth)) {
                depthFailed = true;
                copyDepth = false;
            }
            if (!copyDepth && !needsColorOnly) return Capture.UNAVAILABLE;
            int width = Math.max(1, (main.width + 1) / 2);
            int height = Math.max(1, (main.height + 1) / 2);
            if (scene == null || scene.width != width || scene.height != height
                    || copyDepth && scene.getDepthTextureId() <= 0) {
                viewport = new int[4];
                GL30.glGetIntegerv(GL30.GL_VIEWPORT, viewport);
                try {
                    resize(width, height, copyDepth);
                } catch (RuntimeException exception) {
                    if (!copyDepth) throw exception;
                    depthFailed = true;
                    copyDepth = false;
                    if (!needsColorOnly) return Capture.UNAVAILABLE;
                    resize(width, height, false);
                }
            }
            GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, main.frameBufferId);
            GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, scene.frameBufferId);
            if (!colorValidated && (GL30.glCheckFramebufferStatus(GL30.GL_READ_FRAMEBUFFER) != GL30.GL_FRAMEBUFFER_COMPLETE
                    || GL30.glCheckFramebufferStatus(GL30.GL_DRAW_FRAMEBUFFER) != GL30.GL_FRAMEBUFFER_COMPLETE)) {
                throw new IllegalStateException("incomplete framebuffer");
            }

            if (copyDepth) {
                if ((depthValidated || matchingDepthAttachments())
                        && blit(main, GL30.GL_COLOR_BUFFER_BIT | GL30.GL_DEPTH_BUFFER_BIT, !depthValidated)) {
                    colorValidated = true;
                    depthValidated = true;
                    return Capture.COLOR_AND_DEPTH;
                }
                depthFailed = true;
            }
            if (!needsColorOnly) return Capture.UNAVAILABLE;
            if (!blit(main, GL30.GL_COLOR_BUFFER_BIT, !colorValidated || copyDepth)) {
                throw new IllegalStateException("OpenGL rejected the color copy");
            }
            colorValidated = true;
            return Capture.COLOR;
        } catch (RuntimeException exception) {
            colorFailed = true;
            Roundabout.LOGGER.warn("C-Moon refraction could not copy the scene: {}", exception.getMessage());
            return Capture.UNAVAILABLE;
        } finally {
            main.bindWrite(false);
            GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, readFramebuffer);
            if (viewport != null) RenderSystem.viewport(viewport[0], viewport[1], viewport[2], viewport[3]);
        }
    }

    private void resize(int width, int height, boolean depth) {
        boolean depthTest = GL30.glIsEnabled(GL30.GL_DEPTH_TEST);
        int boundTexture = GL30.glGetInteger(GL30.GL_TEXTURE_BINDING_2D);
        if (scene != null && (boundTexture == scene.getColorTextureId() || boundTexture == scene.getDepthTextureId())) {
            boundTexture = 0;
        }
        float[] clearColor = new float[4];
        GL30.glGetFloatv(GL30.GL_COLOR_CLEAR_VALUE, clearColor);
        double clearDepth = GL30.glGetDouble(GL30.GL_DEPTH_CLEAR_VALUE);
        try {
            if (scene != null) {
                scene.destroyBuffers();
                scene = null;
            }
            scene = new TextureTarget(width, height, depth, Minecraft.ON_OSX);
            scene.setFilterMode(GL30.GL_LINEAR);
            colorValidated = false;
            depthValidated = false;
        } finally {
            RenderSystem.bindTexture(boundTexture);
            if (!depthTest) RenderSystem.disableDepthTest();
            RenderSystem.clearColor(clearColor[0], clearColor[1], clearColor[2], clearColor[3]);
            RenderSystem.clearDepth(clearDepth);
        }
    }

    private static boolean hasDepthTexture(int target, int depthTexture) {
        return depthTexture > 0
                && depthAttachment(target, GL30.GL_FRAMEBUFFER_ATTACHMENT_OBJECT_TYPE) == GL30.GL_TEXTURE
                && depthAttachment(target, GL30.GL_FRAMEBUFFER_ATTACHMENT_OBJECT_NAME) == depthTexture;
    }

    static boolean matchingDepthAttachments() {
        // A shader pack or stencil-enabled framebuffer can use a different depth format
        return sameDepthProperty(GL30.GL_FRAMEBUFFER_ATTACHMENT_COMPONENT_TYPE)
                && sameDepthProperty(GL30.GL_FRAMEBUFFER_ATTACHMENT_DEPTH_SIZE)
                && sameDepthProperty(GL30.GL_FRAMEBUFFER_ATTACHMENT_STENCIL_SIZE);
    }

    private static boolean sameDepthProperty(int property) {
        return depthAttachment(GL30.GL_READ_FRAMEBUFFER, property) == depthAttachment(GL30.GL_DRAW_FRAMEBUFFER, property);
    }

    private static int depthAttachment(int target, int property) {
        return GL30.glGetFramebufferAttachmentParameteri(target, GL30.GL_DEPTH_ATTACHMENT, property);
    }

    private boolean blit(RenderTarget main, int mask, boolean validate) {
        if (validate) GL30.glGetError();
        GL30.glBlitFramebuffer(0, 0, main.width, main.height, 0, 0, scene.width, scene.height, mask, GL30.GL_NEAREST);
        return !validate || GL30.glGetError() == GL30.GL_NO_ERROR;
    }

    int colorTexture() {
        return scene.getColorTextureId();
    }

    int depthTexture() {
        return scene.getDepthTextureId();
    }

    void reset() {
        source = null;
        colorValidated = false;
        depthValidated = false;
        colorFailed = false;
        depthFailed = false;
    }

    private record Source(int framebuffer, int color, int depth, int width, int height) {}
}
