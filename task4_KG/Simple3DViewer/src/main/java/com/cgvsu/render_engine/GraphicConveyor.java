package com.cgvsu.render_engine;

import com.cgvsu.math.Matrix4x4;
import com.cgvsu.math.Vector3;
import com.cgvsu.math.Vector4;

import java.awt.*;

public class GraphicConveyor {

    public static Matrix4x4 lookAt(Vector3 eye, Vector3 target) {
        return lookAt(eye, target, new Vector3(0, 1, 0));
    }

        public static Matrix4x4 lookAt(Vector3 eye, Vector3 target, Vector3 up) {
            if (eye == null) {
                throw new IllegalArgumentException("Camera eye vector cannot be null");
            }
            if (target == null) {
                throw new IllegalArgumentException("Camera target vector cannot be null");
            }
            if (up == null) {
                throw new IllegalArgumentException("Camera up vector cannot be null");
            }

            Vector3 rezultZ;
            Vector3 rezultY;
            Vector3 rezultX;

            try {
                rezultZ = target.subtract(eye).normalize();
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("Camera eye position and target must be different", e);
            }

            try {
                rezultX = up.crossProduct(rezultZ).normalize();
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("Up vector cannot be parallel to camera direction", e);
            }

            rezultY = rezultZ.crossProduct(rezultX).normalize();

            // Матрица переноса Tv
            Matrix4x4 translation = new Matrix4x4(new double[][]{
                    {1, 0, 0, -eye.getX()},
                    {0, 1, 0, -eye.getY()},
                    {0, 0, 1, -eye.getZ()},
                    {0, 0, 0, 1}
            });

            // Матрица перехода Pv
            Matrix4x4 passing = new Matrix4x4(new double[][]{
                    {rezultX.getX(), rezultX.getY(), rezultX.getZ(), 0},
                    {rezultY.getX(), rezultY.getY(), rezultY.getZ(), 0},
                    {rezultZ.getX(), rezultZ.getY(), rezultZ.getZ(), 0},
                    {0, 0, 0, 1}
            });

            // Видовая матрица
            return passing.multiply(translation);
        }


    public static Matrix4x4 perspective(double fov, double aspectRatio, double nearPlane, double farPlane) {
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

        double tangentMinusOnDegree = 1.0 / Math.tan(fov);

        return new Matrix4x4(new double[][]{
                {tangentMinusOnDegree, 0, 0, 0},
                {0, tangentMinusOnDegree / aspectRatio, 0, 0},
                {0, 0, (farPlane + nearPlane) / (farPlane - nearPlane), (2.0 * nearPlane * farPlane) / (nearPlane - farPlane)},
                {0, 0, 1, 0}
        });
    }

    public static Vector4 transformToClipSpace(Matrix4x4 matrix, Vector3 vertex) {
        if (matrix == null) {
            throw new IllegalArgumentException("Transformation matrix cannot be null");
        }
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }

        Vector4 homogeneousVertex = new Vector4(
                vertex.getX(),
                vertex.getY(),
                vertex.getZ(),
                1.0
        );

        return matrix.multiply(homogeneousVertex);
    }

    public static Vector3 perspectiveDivide(Vector4 vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }
        if (Math.abs(vertex.getW()) < 1e-10) {
            throw new ArithmeticException("Cannot execute perspective division: w is zero. Cannot divide by zero.");
        }

        return new Vector3(
                vertex.getX() / vertex.getW(),
                vertex.getY() / vertex.getW(),
                vertex.getZ() / vertex.getW()
        );
    }

    // Этот метод проверяетвхождение координат x, y, z в диапазон [-1,1], мы проверяем вхождение уже полученной точки после перспективного деления,
    // т.е. мы не будем пытаться преобразовать в экранные координаты точку, которая находится за пределами куба NDC,
    // НО если вершина оказалась снаружи, это не означает, что весь полигон с этой вершиной нужно отбросить.
    // Полигон может частично находиться внутри видимой области. В данном классе мы проверяем только УЖЕ ПОЛУЧЕННУЮ ПОСЛЕ ПЕРСПЕКТИВНОГО ДЕЛЕНИЯ ТОЧКУ.
    // Поэтому в RenderEngine надо будет сделать метод отсечения целого полигона (clipping), если рассматривать треугольник, то
    // 2 вершины основания мб внутри NDC, а одна снаружи, тогда надо смотреть, где этот треугольник пересекается с границей NDC (куба)
    // и отсечь ту часть, которая за пределами NDC, тем самым создав новые вершины и фактически обновленный полигон усеченного треугольника.
    // После отсечения применяются все методы дальше к уже измененному отсеченному полигону: перспективное деление и перевод к координатам экрана.
    public static boolean isPointInsideNdcAfterPerspectiveDivide(Vector3 vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }

        return vertex.getX() >= -1.0 && vertex.getX() <= 1.0 && vertex.getY() >= -1.0 && vertex.getY() <= 1.0 && vertex.getZ() >= -1.0 && vertex.getZ() <= 1.0;
    }

    public static Point vertexToPoint(Vector3 vertex, int width, int height) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive");
        }
        if (!isPointInsideNdcAfterPerspectiveDivide(vertex)) {
            throw new IllegalArgumentException("Vertex is outside NDC");
        }

        int x = (int) (((width - 1) / 2.0) * vertex.getX() + (width - 1) / 2.0);
        int y = (int) (((1.0 - height) / 2.0) * vertex.getY() + (height - 1) / 2.0);

        return new Point(x, y);
    }
}
