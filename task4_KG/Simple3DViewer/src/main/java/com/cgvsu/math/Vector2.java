package com.cgvsu.math;

public class Vector2 implements Vector<Vector2> {
    private final double x;
    private final double y;

    public Vector2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public Vector2 add(Vector2 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return new Vector2(x + other.getX(), y + other.getY());
    }

    @Override
    public Vector2 subtract(Vector2 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return new Vector2(x - other.getX(), y - other.getY());
    }

    @Override
    public Vector2 multiply(double scalar) {
        return new Vector2(x * scalar, y * scalar);
    }

    @Override
    public Vector2 divide(double scalar) {
        if (scalar == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return new Vector2(x / scalar, y / scalar);
    }

    @Override
    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public Vector2 normalize() {
        double length = length();

        if (length == 0) {
            throw new ArithmeticException("Cannot normalize zero vector");
        }

        return divide(length);
    }

    @Override
    public double dotProduct(Vector2 other) {
        if (other == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        return x * other.getX() + y * other.getY();
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }


}
