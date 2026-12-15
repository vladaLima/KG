package com.cgvsu.math;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Matrix4x4Test {

    private final double[][] matrix = {
            {1, 2, 0, 0},
            {0, 1, 3, 0},
            {0, 0, 1, 4},
            {0, 0, 0, 1}
    };

    private Matrix4x4 createMatrix() {
        return new Matrix4x4(matrix);
    }

    @Test
    @DisplayName("Конструктор создаёт корректную матрицу 4x4")
    void createsValidMatrix() {
        double[][] actual = createMatrix().getMatrix();

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(matrix[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Конструктор отклоняет null")
    void rejectsNullMatrix() {
        assertThrows(IllegalArgumentException.class, () -> new Matrix4x4(null));
    }

    @Test
    @DisplayName("Конструктор отклоняет неправильное количество строк")
    void rejectsWrongRowCount() {
        double[][] wrong = {
                {1, 2, 3, 4}
        };

        assertThrows(IllegalArgumentException.class, () -> new Matrix4x4(wrong));
    }

    @Test
    @DisplayName("Конструктор отклоняет неправильное количество столбцов")
    void rejectsWrongColumnCount() {
        double[][] wrong = {
                {1, 2, 3},
                {1, 2, 3},
                {1, 2, 3},
                {1, 2, 3}
        };

        assertThrows(IllegalArgumentException.class, () -> new Matrix4x4(wrong));
    }

    @Test
    @DisplayName("Конструктор отклоняет null вместо строки")
    void rejectsNullRow() {
        double[][] wrong = {
                {1, 2, 3, 4},
                null,
                {1, 2, 3, 4},
                {1, 2, 3, 4}
        };

        assertThrows(IllegalArgumentException.class, () -> new Matrix4x4(wrong));
    }

    @Test
    @DisplayName("Изменение исходного массива не меняет матрицу")
    void constructorMakesDefensiveCopy() {
        double[][] source = {
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1}
        };

        Matrix4x4 matrix = new Matrix4x4(source);
        source[0][0] = 100;

        assertEquals(1.0, matrix.getMatrix()[0][0]);
    }

    @Test
    @DisplayName("Геттер возвращает копию массива")
    void getterReturnsDefensiveCopy() {
        Matrix4x4 matrix = createMatrix();

        double[][] copy = matrix.getMatrix();
        copy[0][0] = 100;

        assertEquals(1.0, matrix.getMatrix()[0][0]);
    }

    @Test
    @DisplayName("Метод size возвращает размер 4")
    void returnsSizeFour() {
        assertEquals(4, createMatrix().size());
    }

    @Test
    @DisplayName("Метод create создаёт новую матрицу")
    void createsUsingCreateMethod() {
        double[][] actual = createMatrix().create(matrix).getMatrix();

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(matrix[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Сложение двух матриц")
    void addsMatrices() {
        double[][] expected = {
                {2, 4, 0, 0},
                {0, 2, 6, 0},
                {0, 0, 2, 8},
                {0, 0, 0, 2}
        };

        double[][] actual = createMatrix().add(createMatrix()).getMatrix();

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(expected[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Вычитание матрицы из самой себя даёт нулевую матрицу")
    void subtractsMatrices() {
        double[][] actual = createMatrix().subtract(createMatrix()).getMatrix();

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(new double[4], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Умножение двух матриц даёт правильный результат")
    void multiplyMatrices() {
        Matrix4x4 first = new Matrix4x4(new double[][]{
                {1, 2, 0, 0},
                {0, 1, 3, 0},
                {0, 0, 1, 4},
                {0, 0, 0, 1}
        });

        Matrix4x4 second = new Matrix4x4(new double[][]{
                {2, 0, 0, 0},
                {1, 2, 0, 0},
                {0, 1, 2, 0},
                {0, 0, 1, 2}
        });

        double[][] expected = {
                {4, 4, 0, 0},
                {1, 5, 6, 0},
                {0, 1, 6, 8},
                {0, 0, 1, 2}
        };

        double[][] actual = first.multiply(second).getMatrix();

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(expected[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Транспонирование меняет строки и столбцы местами")
    void transposesMatrix() {
        double[][] expected = {
                {1, 0, 0, 0},
                {2, 1, 0, 0},
                {0, 3, 1, 0},
                {0, 0, 4, 1}
        };

        double[][] actual = createMatrix().transpose().getMatrix();

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(expected[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Создание единичной матрицы")
    void createsIdentityMatrix() {
        double[][] expected = {
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1}
        };

        double[][] actual = createMatrix().identityMatrix().getMatrix();

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(expected[i], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Создание нулевой матрицы")
    void createsZeroMatrix() {
        double[][] actual = createMatrix().zeroMatrix().getMatrix();

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(new double[4], actual[i], 0.0);
        }
    }

    @Test
    @DisplayName("Умножение матрицы на четырёхмерный вектор")
    void multipliesVector() {
        Vector4 result = createMatrix().multiply(new Vector4(1, 2, 3, 4));

        assertEquals(5, result.getX(), 1e-10);
        assertEquals(11, result.getY(), 1e-10);
        assertEquals(19, result.getZ(), 1e-10);
        assertEquals(4, result.getW(), 1e-10);
    }
}
