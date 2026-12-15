package com.cgvsu.math;

public class Matrix3x3 implements Matrix<Matrix3x3> {
    private final double[][] matrix;

    public Matrix3x3(double[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }

        if (matrix.length != 3) {
            throw new IllegalArgumentException("Matrix must be 3x3");
        }

        for (double[] row : matrix) {
            if (row == null || row.length != 3) {
                throw new IllegalArgumentException("Matrix must be 3x3");
            }
        }

        this.matrix = new double[3][3];

        for (int i = 0; i < 3; i++) {
            this.matrix[i] = matrix[i].clone();
        }
    }

    public double[][] getMatrix() {
        double[][] copy = new double[3][3];

        for (int i = 0; i < 3; i++) {
            copy[i] = matrix[i].clone();
        }

        return copy;
    }

    @Override
    public int size() {
        return 3;
    }

    @Override
    public Matrix3x3 create(double[][] matrix) {
        return new Matrix3x3(matrix);
    }

    @Override
    public Matrix3x3 add(Matrix3x3 other) {
        if (other == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = matrix[i][j] + other.matrix[i][j];
            }
        }

        return new Matrix3x3(result);
    }

    @Override
    public Matrix3x3 subtract(Matrix3x3 other) {
        if (other == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = matrix[i][j] - other.matrix[i][j];
            }
        }

        return new Matrix3x3(result);
    }

    @Override
    public Matrix3x3 multiply(Matrix3x3 other) {
        if (other == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    result[i][j] += matrix[i][k] * other.matrix[k][j];
                }
            }
        }

        return new Matrix3x3(result);
    }
    public Vector3 multiply(Vector3 vector) {
        if (vector == null) {
            throw new IllegalArgumentException("Vector is null");
        }

        double[] v = {vector.getX(), vector.getY(), vector.getZ()};

        double[] result = new double[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i] += matrix[i][j] * v[j];
            }
        }

        return new Vector3(result[0], result[1], result[2]);
    }

    @Override
    public Matrix3x3 transpose() {
        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return new Matrix3x3(result);
    }
}
