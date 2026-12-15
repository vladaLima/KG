package com.cgvsu.math;

public class Matrix4x4 implements Matrix<Matrix4x4> {
    private final double[][] matrix;

    public Matrix4x4(double[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }

        if (matrix.length != 4) {
            throw new IllegalArgumentException("Matrix must be 4x4");
        }

        for (double[] row : matrix) {
            if (row == null || row.length != 4) {
                throw new IllegalArgumentException("Matrix must be 4x4");
            }
        }

        this.matrix = new double[4][4];

        for (int i = 0; i < 4; i++) {
            this.matrix[i] = matrix[i].clone();
        }
    }

    public double[][] getMatrix() {
        double[][] copy = new double[4][4];

        for (int i = 0; i < 4; i++) {
            copy[i] = matrix[i].clone();
        }

        return copy;
    }

    @Override
    public int size() {
        return 4;
    }

    @Override
    public Matrix4x4 create(double[][] matrix) {
        return new Matrix4x4(matrix);
    }

    @Override
    public Matrix4x4 add(Matrix4x4 other) {
        if (other == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result[i][j] = matrix[i][j] + other.matrix[i][j];
            }
        }

        return new Matrix4x4(result);
    }

    @Override
    public Matrix4x4 subtract(Matrix4x4 other) {
        if (other == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result[i][j] = matrix[i][j] - other.matrix[i][j];
            }
        }

        return new Matrix4x4(result);
    }

    @Override
    public Matrix4x4 multiply(Matrix4x4 other) {
        if (other == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 4; k++) {
                    result[i][j] += matrix[i][k] * other.matrix[k][j];
                }
            }
        }

        return new Matrix4x4(result);
    }

    @Override
    public Matrix4x4 transpose() {
        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return new Matrix4x4(result);
    }

    public Vector4 multiply(Vector4 vector) {
        if (vector == null) {
            throw new IllegalArgumentException("Vector is null");
        }

        double[] v = {vector.getX(), vector.getY(), vector.getZ(), vector.getW()};

        double[] result = new double[4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result[i] += matrix[i][j] * v[j];
            }
        }

        return new Vector4(result[0], result[1], result[2], result[3]);
    }
}
