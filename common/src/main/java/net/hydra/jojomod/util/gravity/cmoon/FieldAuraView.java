package net.hydra.jojomod.util.gravity.cmoon;

import org.joml.Matrix4f;
import org.joml.Quaternionf;

public final class FieldAuraView {
    private Matrix4f view;

    public static Matrix4f cameraView(Quaternionf cameraRotation) {
        return new Matrix4f().rotation(cameraRotation).invert();
    }

    public void capture(Matrix4f worldView) {
        view = new Matrix4f(worldView);
    }

    public Matrix4f take() {
        Matrix4f result = view;
        view = null;
        return result;
    }

    public void clear() {
        view = null;
    }
}
