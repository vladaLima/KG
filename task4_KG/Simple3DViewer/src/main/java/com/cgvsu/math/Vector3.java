package com.cgvsu.math;

public class Vector3 implements Vector<Vector3> {

    private final double x;
    private final double y;
    private final double z;

    public Vector3(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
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

    @Override
    public Vector3 add(Vector3 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return new Vector3(x + other.getX(), y + other.getY(), z + other.getZ());
    }

    @Override
    public Vector3 subtract(Vector3 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return new Vector3(x - other.getX(), y - other.getY(), z - other.getZ());
    }

    @Override
    public Vector3 multiply(double scalar) {
        return new Vector3(x * scalar, y * scalar, z * scalar);
    }

    @Override
    public Vector3 divide(double scalar) {
        if (scalar == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return new Vector3(x / scalar, y / scalar, z / scalar);
    }

    @Override
    public double length() {
        return Math.sqrt(x * x + y * y + z * z);
    }

    @Override
    public Vector3 normalize() {
        double length = length();

        if (length == 0) {
            throw new ArithmeticException("Cannot normalize zero vector");
        }

        return divide(length);
    }

    // Скалярное произведение
    @Override
    public double dotProduct(Vector3 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return x * other.getX() + y * other.getY() + z * other.getZ();
    }

    // Векторное произведение
    public Vector3 crossProduct(Vector3 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return new Vector3(y * other.z - z * other.y, z * other.x - x * other.z, x * other.y - y * other.x);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }
}
