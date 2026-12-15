package com.cgvsu.math;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Matrix3x3Test {

    private final double[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
    };

    private Matrix3x3 createMatrix() {
        return new Matrix3x3(matrix);
    }

    @Test
    @DisplayName("Конструктор создаёт корректную матрицу 3x3")
    void createsValidMatrix() {
        double[][] actual = createMatrix().getMatrix();

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(matrix[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Конструктор отклоняет null")
    void rejectsNullMatrix() {
        assertThrows(IllegalArgumentException.class, () -> new Matrix3x3(null));
    }

    @Test
    @DisplayName("Конструктор отклоняет неправильное количество строк")
    void rejectsWrongRowCount() {
        double[][] wrong = {
                {1, 2, 3},
                {4, 5, 6}
        };

        assertThrows(IllegalArgumentException.class, () -> new Matrix3x3(wrong));
    }

    @Test
    @DisplayName("Конструктор отклоняет неправильное количество столбцов")
    void rejectsWrongColumnCount() {
        double[][] wrong = {
                {1, 2},
                {3, 4},
                {5, 6}
        };

        assertThrows(IllegalArgumentException.class, () -> new Matrix3x3(wrong));
    }

    @Test
    @DisplayName("Конструктор отклоняет null вместо строки")
    void rejectsNullRow() {
        double[][] wrong = {
                {1, 2, 3},
                null,
                {7, 8, 9}
        };

        assertThrows(IllegalArgumentException.class, () -> new Matrix3x3(wrong));
    }

    @Test
    @DisplayName("Изменение исходного массива не меняет матрицу")
    void constructorMakesDefensiveCopy() {
        double[][] source = {
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
        };

        Matrix3x3 matrix = new Matrix3x3(source);
        source[0][0] = 100;

        assertEquals(1.0, matrix.getMatrix()[0][0]);
    }

    @Test
    @DisplayName("Геттер возвращает копию массива")
    void getterReturnsDefensiveCopy() {
        Matrix3x3 matrix = createMatrix();

        double[][] copy = matrix.getMatrix();
        copy[0][0] = 100;

        assertEquals(1.0, matrix.getMatrix()[0][0]);
    }

    @Test
    @DisplayName("Метод size возвращает размер 3")
    void returnsSizeThree() {
        assertEquals(3, createMatrix().size());
    }

    @Test
    @DisplayName("Метод create создаёт новую матрицу")
    void createsMatrixUsingCreateMethod() {
        double[][] actual = createMatrix().create(matrix).getMatrix();

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(matrix[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Сложение двух матриц")
    void addsMatrices() {
        double[][] expected = {
                {2, 4, 6},
                {8, 10, 12},
                {14, 16, 18}
        };

        double[][] actual = createMatrix().add(createMatrix()).getMatrix();

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(expected[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Вычитание матрицы из самой себя даёт нулевую матрицу")
    void subtractsMatrices() {
        double[][] actual = createMatrix().subtract(createMatrix()).getMatrix();

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(new double[3], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Умножение двух матриц")
    void multipliesMatrices() {
        Matrix3x3 first = new Matrix3x3(new double[][]{
                {1, 2, 3},
                {0, 1, 4},
                {5, 6, 0}
        });

        Matrix3x3 second = new Matrix3x3(new double[][]{
                {-2, 1, 0},
                {3, 0, 0},
                {4, 5, 1}
        });

        double[][] expected = {
                {16, 16, 3},
                {19, 20, 4},
                {8, 5, 0}
        };

        double[][] actual = first.multiply(second).getMatrix();

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(expected[i], actual[i], 1e-10);
        }
    }

    @Test
    @DisplayName("Транспонирование меняет строки и столбцы местами")
    void transposesMatrix() {
        double[][] expected = {
                {1, 4, 7},
                {2, 5, 8},
                {3, 6, 9}
        };

        double[][] actual = createMatrix().transpose().getMatrix();

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(expected[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Создание единичной матрицы")
    void createsIdentityMatrix() {
        double[][] expected = {
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
        };

        double[][] actual = createMatrix().identityMatrix().getMatrix();

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(expected[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Создание нулевой матрицы")
    void createsZeroMatrix() {
        double[][] actual = createMatrix().zeroMatrix().getMatrix();

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(new double[3], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Умножение матрицы на вектор")
    void multipliesVector() {
        Vector3 result = createMatrix().multiply(new Vector3(1, 0, -1));

        assertEquals(-2, result.getX(), 1e-10);
        assertEquals(-2, result.getY(), 1e-10);
        assertEquals(-2, result.getZ(), 1e-10);
    }
}
