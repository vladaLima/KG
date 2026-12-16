package com.cgvsu.math;

public class AffineTransform {
    private double translationX = 0.0;
    private double translationY = 0.0;
    private double translationZ = 0.0;

    private double scaleX = 1.0;
    private double scaleY = 1.0;
    private double scaleZ = 1.0;

    private double rotationX = 0.0;
    private double rotationY = 0.0;
    private double rotationZ = 0.0;


    public void setScale(double x, double y, double z) {
        this.scaleX = x;
        this.scaleY = y;
        this.scaleZ = z;
    }

    public void setTranslation(double x, double y, double z) {
        this.translationX = x;
        this.translationY = y;
        this.translationZ = z;
    }

    public void setRotation(double x, double y, double z) {
        this.rotationX = x;
        this.rotationY = y;
        this.rotationZ = z;
    }

    public Matrix4x4 getModelMatrix() {
        Matrix4x4 translationMatrix = translation(translationX, translationY, translationZ);
        Matrix4x4 scalingMatrix = scaling(scaleX, scaleY, scaleZ);
        Matrix4x4 rotationMatrix = rotationXYZ(rotationX, rotationY, rotationZ);

        // M = T * R * S
        return translationMatrix.multiply(rotationMatrix).multiply(scalingMatrix);
    }

    public Matrix3x3 getNormalMatrix() {
        Matrix4x4 modelMatrix = getModelMatrix();

        double[][] matrix = modelMatrix.getMatrix();

        // Извлекаем левый верхний блок 3x3
        Matrix3x3 linearMatrix = new Matrix3x3(new double[][]{
                {matrix[0][0], matrix[0][1], matrix[0][2]},
                {matrix[1][0], matrix[1][1], matrix[1][2]},
                {matrix[2][0], matrix[2][1], matrix[2][2]}
        });

        double[][] inverseMatrix = MatrixOperations.inverseMatrix(linearMatrix.getMatrix());

        return new Matrix3x3(inverseMatrix).transpose();
    }


    private Matrix4x4 translation(double x, double y, double z) {

        return new Matrix4x4(new double[][]{
                {1, 0, 0, x},
                {0, 1, 0, y},
                {0, 0, 1, z},
                {0, 0, 0, 1}
        });
    }

    private Matrix4x4 scaling(double x, double y, double z) {

        return new Matrix4x4(new double[][]{
                {x, 0, 0, 0},
                {0, y, 0, 0},
                {0, 0, z, 0},
                {0, 0, 0, 1}
        });
    }

    private static Matrix4x4 rotationX(double angleDegrees) {
        double angle = Math.toRadians(angleDegrees);

        double sin = Math.sin(angle);
        double cos = Math.cos(angle);

        return new Matrix4x4(new double[][]{
                {1, 0, 0, 0},
                {0, cos, -sin, 0},
                {0, sin, cos, 0},
                {0, 0, 0, 1}
        });
    }

    private Matrix4x4 rotationY(double angleDegrees) {
        double angle = Math.toRadians(angleDegrees);

        double sin = Math.sin(angle);
        double cos = Math.cos(angle);

        return new Matrix4x4(new double[][]{
                {cos, 0, sin, 0},
                {0, 1, 0, 0},
                {-sin, 0, cos, 0},
                {0, 0, 0, 1}
        });
    }

    private Matrix4x4 rotationZ(double angleDegrees) {

        double angle = Math.toRadians(angleDegrees);

        double sin = Math.sin(angle);
        double cos = Math.cos(angle);

        return new Matrix4x4(new double[][]{
                {cos, -sin, 0, 0},
                {sin, cos, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1}
        });
    }

    private Matrix4x4 rotationXYZ(double angleX, double angleY, double angleZ) {
        Matrix4x4 rx = rotationX(angleX);
        Matrix4x4 ry = rotationY(angleY);
        Matrix4x4 rz = rotationZ(angleZ);

        // Сначала X, затем Y, затем Z
        return rz.multiply(ry).multiply(rx);
    }
}
