package com.cgvsu.math;

public class Vector4 implements Vector<Vector4> {
    private final double x;
    private final double y;
    private final double z;
    private final double w;

    public Vector4(double x, double y, double z, double w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public double getW() {
        return w;
    }

    @Override
    public Vector4 add(Vector4 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return new Vector4(x + other.getX(), y + other.getY(), z + other.getZ(), w + other.getW());
    }

    @Override
    public Vector4 subtract(Vector4 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return new Vector4(x - other.getX(), y - other.getY(), z - other.getZ(), w - other.getW());
    }

    @Override
    public Vector4 multiply(double scalar) {
        return new Vector4(x * scalar, y * scalar, z * scalar, w * scalar);
    }

    @Override
    public Vector4 divide(double scalar) {
        if (scalar == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return new Vector4(x / scalar, y / scalar, z / scalar, w / scalar);
    }

    @Override
    public double length() {
        return Math.sqrt(x * x + y * y + z * z + w * w);
    }

    @Override
    public Vector4 normalize() {
        double length = length();

        if (length == 0) {
            throw new ArithmeticException("Cannot normalize zero vector");
        }

        return divide(length);
    }

    // Скалярное произведение
    @Override
    public double dotProduct(Vector4 other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot calculate dot product of null vector");
        }

        return x * other.x + y * other.y + z * other.z + w * other.w;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ", " + w + ")";
    }
}
