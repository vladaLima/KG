package com.cgvsu.math;

public interface Vector<T> {

    T add(T other);

    T subtract(T other);

    T multiply(double scalar);

    T divide(double scalar);

    double length();

    T normalize();

    double dotProduct(T other);

    String toString();
}
