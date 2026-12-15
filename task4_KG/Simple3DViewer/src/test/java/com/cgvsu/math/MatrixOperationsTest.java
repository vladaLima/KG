package com.cgvsu.math;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatrixOperationsTest {

    // Тесты метода determinant()

    @Test
    @DisplayName("Определитель матрицы 1x1 равен её единственному элементу")
    void determinantOfOneByOneMatrix() {
        double[][] matrix = {
                {7}
        };

        assertEquals(7, MatrixOperations.determinant(matrix), 1e-10);
    }

    @Test
    @DisplayName("Определитель единичной матрицы равен единице")
    void determinantOfIdentityMatrix() {
        double[][] matrix = {
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
        };

        assertEquals(1, MatrixOperations.determinant(matrix), 1e-10);
    }

    @Test
    @DisplayName("Определитель треугольной матрицы равен произведению элементов диагонали")
    void determinantOfTriangularMatrix() {
        double[][] matrix = {
                {2, 1, 3},
                {0, 3, 4},
                {0, 0, 4}
        };

        assertEquals(24, MatrixOperations.determinant(matrix), 1e-10);
    }

    @Test
    @DisplayName("Определитель матрицы 3x3 вычисляется правильно")
    void determinantOfThreeByThreeMatrix() {
        double[][] matrix = {
                {1, 2, 3},
                {0, 1, 4},
                {5, 6, 0}
        };

        assertEquals(1, MatrixOperations.determinant(matrix), 1e-10);
    }

    @Test
    @DisplayName("Определитель нетреугольной матрицы 5x5 вычисляется правильно")
    void determinantOfFiveByFiveMatrix() {
        double[][] matrix = {
                {1, 2, 0, 1, 0},
                {0, 1, 3, 0, 2},
                {2, 0, 1, 1, 0},
                {1, 1, 0, 2, 1},
                {0, 2, 1, 0, 1}
        };

        assertEquals(7, MatrixOperations.determinant(matrix), 1e-10);
    }

    @Test
    @DisplayName("Перестановка двух строк меняет знак определителя")
    void determinantHandlesRowSwap() {
        double[][] matrix = {
                {0, 1},
                {1, 0}
        };

        assertEquals(-1, MatrixOperations.determinant(matrix), 1e-10);
    }

    @Test
    @DisplayName("Определитель вырожденной матрицы равен нулю")
    void determinantOfSingularMatrix() {
        double[][] matrix = {
                {1, 2, 3},
                {2, 4, 6},
                {3, 6, 9}
        };

        assertEquals(0, MatrixOperations.determinant(matrix), 1e-10);
    }

    @Test
    @DisplayName("Определитель матрицы с отрицательными элементами")
    void determinantWithNegativeValues() {
        double[][] matrix = {
                {-2, 0},
                {0, 3}
        };

        assertEquals(-6, MatrixOperations.determinant(matrix), 1e-10);
    }

    @Test
    @DisplayName("Определитель отклоняет null вместо матрицы")
    void determinantRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.determinant(null));
    }

    @Test
    @DisplayName("Определитель отклоняет пустую матрицу")
    void determinantRejectsEmptyMatrix() {
        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.determinant(new double[0][0]));
    }

    @Test
    @DisplayName("Определитель отклоняет неквадратную матрицу")
    void determinantRejectsNonSquareMatrix() {
        double[][] matrix = {
                {1, 2},
                {3}
        };

        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.determinant(matrix));
    }

    @Test
    @DisplayName("Определитель отклоняет null вместо строки")
    void determinantRejectsNullRow() {
        double[][] matrix = {
                {1, 2},
                null
        };

        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.determinant(matrix));
    }

    @Test
    @DisplayName("Вычисление определителя не изменяет исходную матрицу")
    void determinantDoesNotModifyInput() {
        double[][] matrix = {
                {0, 1},
                {1, 2}
        };

        double[][] original = {
                {0, 1},
                {1, 2}
        };

        MatrixOperations.determinant(matrix);

        for (int i = 0; i < 2; i++) {
            assertArrayEquals(original[i], matrix[i], 0.0);
        }
    }

    // Тесты метода inverseMatrix()

    @Test
    @DisplayName("Обратная матрица к единичной матрице равна ей самой")
    void inverseOfIdentityMatrix() {
        double[][] identity = {
                {1, 0},
                {0, 1}
        };

        double[][] actual = MatrixOperations.inverseMatrix(identity);

        for (int i = 0; i < 2; i++) {
            assertArrayEquals(identity[i], actual[i], 1e-10);
        }
    }

    @Test
    @DisplayName("Обратная матрица 2x2 вычисляется правильно")
    void inverseOfTwoByTwoMatrix() {
        double[][] matrix = {
                {4, 7},
                {2, 6}
        };

        double[][] expected = {
                {0.6, -0.7},
                {-0.2, 0.4}
        };

        double[][] actual = MatrixOperations.inverseMatrix(matrix);

        for (int i = 0; i < 2; i++) {
            assertArrayEquals(expected[i], actual[i], 1e-10);
        }
    }

    @Test
    @DisplayName("Обратная матрица 3x3 вычисляется правильно")
    void inverseOfThreeByThreeMatrix() {
        double[][] matrix = {
                {1, 2, 3},
                {0, 1, 4},
                {5, 6, 0}
        };

        double[][] expected = {
                {-24, 18, 5},
                {20, -15, -4},
                {-5, 4, 1}
        };

        double[][] actual = MatrixOperations.inverseMatrix(matrix);

        for (int i = 0; i < 3; i++) {
            assertArrayEquals(expected[i], actual[i], 1e-10);
        }
    }

    @Test
    @DisplayName("Обратная матрица 4x4 вычисляется правильно")
    void inverseOfFourByFourMatrix() {
        double[][] matrix = {
                {1, 2, 0, 0},
                {0, 1, 3, 0},
                {0, 0, 1, 4},
                {2, 0, 0, 1}
        };

        double[][] expected = {
                {-1.0 / 47, 2.0 / 47, -6.0 / 47, 24.0 / 47},
                {24.0 / 47, -1.0 / 47, 3.0 / 47, -12.0 / 47},
                {-8.0 / 47, 16.0 / 47, -1.0 / 47, 4.0 / 47},
                {2.0 / 47, -4.0 / 47, 12.0 / 47, -1.0 / 47}
        };

        double[][] actual = MatrixOperations.inverseMatrix(matrix);

        for (int i = 0; i < 4; i++) {
            assertArrayEquals(expected[i], actual[i], 1e-10);
        }
    }


    @Test
    @DisplayName("Обратная матрица вычисляется для отрицательных элементов")
    void inverseWithNegativeValues() {
        double[][] matrix = {
                {-1, 0},
                {0, 2}
        };

        double[][] expected = {
                {-1, 0},
                {0, 0.5}
        };

        double[][] actual = MatrixOperations.inverseMatrix(matrix);

        for (int i = 0; i < 2; i++) {
            assertArrayEquals(expected[i], actual[i], 1e-10);
        }
    }

    @Test
    @DisplayName("Обратная матрица 1x1 вычисляется правильно")
    void inverseOfOneByOneMatrix() {
        double[][] actual = MatrixOperations.inverseMatrix(
                new double[][]{{4}}
        );

        assertEquals(0.25, actual[0][0], 1e-10);
    }

    @Test
    @DisplayName("Для вырожденной матрицы обратной матрицы не существует")
    void inverseOfSingularMatrixThrowsException() {
        double[][] matrix = {
                {1, 2},
                {2, 4}
        };

        assertThrows(ArithmeticException.class, () -> MatrixOperations.inverseMatrix(matrix));
    }

    @Test
    @DisplayName("Обратная матрица отклоняет null")
    void inverseRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.inverseMatrix(null));
    }

    @Test
    @DisplayName("Обратная матрица отклоняет пустую матрицу")
    void inverseRejectsEmptyMatrix() {
        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.inverseMatrix(new double[0][0]));
    }

    @Test
    @DisplayName("Обратная матрица отклоняет неквадратную матрицу")
    void inverseRejectsNonSquareMatrix() {
        double[][] matrix = {
                {1, 2},
                {3}
        };

        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.inverseMatrix(matrix));
    }

    @Test
    @DisplayName("Обратная матрица отклоняет null вместо строки")
    void inverseRejectsNullRow() {
        double[][] matrix = {
                {1, 2},
                null
        };

        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.inverseMatrix(matrix));
    }

    @Test
    @DisplayName("Вычисление обратной матрицы не изменяет исходную")
    void inverseDoesNotModifyInput() {
        double[][] matrix = {
                {4, 7},
                {2, 6}
        };

        double[][] original = {
                {4, 7},
                {2, 6}
        };

        MatrixOperations.inverseMatrix(matrix);

        for (int i = 0; i < 2; i++) {
            assertArrayEquals(original[i], matrix[i], 0.0);
        }
    }

    @Test
    @DisplayName("Произведение матрицы на обратную даёт единичную матрицу")
    void matrixTimesInverseIsIdentity() {
        double[][] matrix = {
                {4, 7},
                {2, 6}
        };

        double[][] inverse = MatrixOperations.inverseMatrix(matrix);
        double[][] product = new double[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    product[i][j] += matrix[i][k] * inverse[k][j];
                }
            }
        }

        double[][] expected = {
                {1, 0},
                {0, 1}
        };

        for (int i = 0; i < 2; i++) {
            assertArrayEquals(expected[i], product[i], 1e-10);
        }
    }

    // Тесты метода solveGauss()

    @Test
    @DisplayName("Решение системы 2x2 с единственным решением")
    void solvesSystemWithUniqueSolution() {
        // 2x + y = 5
        // x - y = 1
        // Ответ: x = 2, y = 1

        double[][] matrix = {
                {2, 1},
                {1, -1}
        };

        double[] freeMembers = {5, 1};
        double[] expected = {2, 1};

        double[] actual = MatrixOperations.solveGauss(matrix, freeMembers);

        assertArrayEquals(expected, actual, 1e-10);
    }

    @Test
    @DisplayName("Решение системы, требующей перестановки строк")
    void solvesSystemWithRowSwap() {
        // y = 2
        // x + y = 3
        // Ответ: x = 1, y = 2

        double[][] matrix = {
                {0, 1},
                {1, 1}
        };

        double[] freeMembers = {2, 3};
        double[] expected = {1, 2};

        double[] actual = MatrixOperations.solveGauss(matrix, freeMembers);

        assertArrayEquals(expected, actual, 1e-10);
    }

    @Test
    @DisplayName("Решение системы 3x3")
    void solvesThreeByThreeSystem() {
        // Ответ: x = 1, y = 2, z = 3

        double[][] matrix = {
                {1, 1, 1},
                {2, -1, 1},
                {1, 2, -1}
        };

        double[] freeMembers = {6, 3, 2};
        double[] expected = {1, 2, 3};

        double[] actual = MatrixOperations.solveGauss(matrix, freeMembers);

        assertArrayEquals(expected, actual, 1e-10);
    }

    @Test
    @DisplayName("Обнаружение системы без решений")
    void detectsSystemWithoutSolution() {
        double[][] matrix = {
                {1, 2},
                {2, 4}
        };

        double[] freeMembers = {3, 7};

        assertThrows(ArithmeticException.class, () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Обнаружение системы с бесконечным количеством решений")
    void detectsInfinitelyManySolutions() {
        double[][] matrix = {
                {1, 2},
                {2, 4}
        };

        double[] freeMembers = {3, 6};

        assertThrows(ArithmeticException.class,
                () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Обнаружение бесконечного количества решений при пропущенном ведущем столбце")
    void detectsInfiniteSolutionsWhenPivotColumnIsSkipped() {
        double[][] matrix = {
                {0, 1},
                {0, 2}
        };

        double[] freeMembers = {1, 2};

        assertThrows(ArithmeticException.class, () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Обнаружение отсутствия решений при пропущенном ведущем столбце")
    void detectsNoSolutionWhenPivotColumnIsSkipped() {
        double[][] matrix = {
                {0, 1},
                {0, 2}
        };

        double[] freeMembers = {1, 3};

        assertThrows(ArithmeticException.class, () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Обнаружение отсутствия решений")
    void detectsNoSolution() {
        double[][] matrix = {
                {1, 1},
                {0, 0}
        };

        double[] freeMembers = {3, 2};

        assertThrows(ArithmeticException.class, () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Обнаружение бесконечного количества решений")
    void detectsInfiniteSolutions() {
        double[][] matrix = {
                {1, 2, 3},
                {0, 0, 0},
                {0, 0, 0}
        };

        double[] freeMembers = {0, 0, 0};

        assertThrows(ArithmeticException.class, () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Решение системы отклоняет null вместо матрицы")
    void solveRejectsNullMatrix() {
        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.solveGauss(null, new double[]{1}));
    }

    @Test
    @DisplayName("Решение системы отклоняет пустую матрицу")
    void solveRejectsEmptyMatrix() {
        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.solveGauss(new double[0][0], new double[0]));
    }

    @Test
    @DisplayName("Решение системы отклоняет null вместо свободных членов")
    void solveRejectsNullFreeMembers() {
        double[][] matrix = {
                {1}
        };

        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.solveGauss(matrix, null));
    }

    @Test
    @DisplayName("Решение системы отклоняет массив свободных членов неправильной длины")
    void solveRejectsWrongFreeMembersLength() {
        double[][] matrix = {
                {1, 0},
                {0, 1}
        };

        double[] freeMembers = {1};

        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Решение системы отклоняет неквадратную матрицу")
    void solveRejectsNonSquareMatrix() {
        double[][] matrix = {
                {1, 2},
                {3}
        };

        double[] freeMembers = {1, 2};

        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Решение системы отклоняет null вместо строки матрицы")
    void solveRejectsNullRow() {
        double[][] matrix = {
                {1, 2},
                null
        };

        double[] freeMembers = {1, 2};

        assertThrows(IllegalArgumentException.class, () -> MatrixOperations.solveGauss(matrix, freeMembers));
    }

    @Test
    @DisplayName("Решение системы не изменяет исходную матрицу и свободные члены")
    void solveDoesNotModifyInputs() {
        double[][] matrix = {
                {2, 1},
                {1, -1}
        };

        double[][] originalMatrix = {
                {2, 1},
                {1, -1}
        };

        double[] freeMembers = {5, 1};
        double[] originalFreeMembers = {5, 1};

        MatrixOperations.solveGauss(matrix, freeMembers);

        for (int i = 0; i < 2; i++) {
            assertArrayEquals(originalMatrix[i], matrix[i], 0.0);
        }

        assertArrayEquals(originalFreeMembers, freeMembers, 0.0);
    }
}
