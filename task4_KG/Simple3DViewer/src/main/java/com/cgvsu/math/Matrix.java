package com.cgvsu.math;

public interface Matrix<T> {

    T add(T other);

    T subtract(T other);

    T multiply(T other);

    T transpose();

    int size();

    T create(double[][] matrix);

    default T identityMatrix() {
        double[][] result = new double[size()][size()];

        for (int i = 0; i < size(); i++) {
            result[i][i] = 1.0;
        }

        return create(result);
    }

    default T zeroMatrix() {
        return create(new double[size()][size()]);
    }
}
