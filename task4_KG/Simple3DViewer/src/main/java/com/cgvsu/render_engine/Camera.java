package com.cgvsu.render_engine;

import com.cgvsu.math.Matrix4x4;
import com.cgvsu.math.Vector3;

public class Camera {
    private Vector3 position;
    private Vector3 target;
    private final double fov;
    private double aspectRatio;
    private final double nearPlane;
    private final double farPlane;

    public Camera(Vector3 position, Vector3 target, double fov, double aspectRatio, double nearPlane, double farPlane) {
        if (position == null) {
            throw new NullPointerException("Camera position cannot be null");
        }
        if (target == null) {
            throw new NullPointerException("Camera target cannot be null");
        }
        if (!Double.isFinite(fov) || fov <= 0 || fov >= Math.PI / 2) {
            throw new IllegalArgumentException("FOV must be finite and between 0 and PI/2 radians");
        }
        if (!Double.isFinite(aspectRatio) || aspectRatio <= 0) {
            throw new IllegalArgumentException("Aspect ratio must be finite and positive");
        }
        if (!Double.isFinite(nearPlane) || nearPlane <= 0) {
            throw new IllegalArgumentException("Near plane must be finite and positive");
        }
        if (!Double.isFinite(farPlane) || farPlane <= nearPlane) {
            throw new IllegalArgumentException("Far plane must be finite and greater than near plane");
        }

        this.fov = fov;
        this.aspectRatio = aspectRatio;
        this.nearPlane = nearPlane;
        this.farPlane = farPlane;
        this.position = position;
        this.target = target;
    }

    public void setPosition(Vector3 position) {
        if (position == null) {
            throw new NullPointerException("Position cannot be null");
        }

        this.position = position;
    }

    public void setTarget(Vector3 target) {
        if (target == null) {
            throw new NullPointerException("Target cannot be null");
        }

        this.target = target;
    }

    public void setAspectRatio(double aspectRatio) {
        if (!Double.isFinite(aspectRatio) || aspectRatio <= 0) {
            throw new IllegalArgumentException("Aspect ratio must be finite and positive");
        }

        this.aspectRatio = aspectRatio;
    }

    public Vector3 getPosition() {
        return position;
    }

    public Vector3 getTarget() {
        return target;
    }

    public void movePosition(Vector3 translation) {
        if (translation == null) {
            throw new NullPointerException("Translation cannot be null");
        }

        this.position = this.position.add(translation);
    }

    public void moveTarget(Vector3 translation) {
        if (translation == null) {
            throw new NullPointerException("Translation cannot be null");
        }

        this.target = this.target.add(translation);
    }

    Matrix4x4 getViewMatrix() {
        return GraphicConveyor.lookAt(position, target);
    }

    Matrix4x4 getProjectionMatrix() {
        return GraphicConveyor.perspective(fov, aspectRatio, nearPlane, farPlane);
    }
}
