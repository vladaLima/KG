package com.cgvsu.math;

public class MatrixOperations {
    private static final double EPSILON = 1e-10;

    public static double determinant(double[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        if (matrix.length == 0) {
            throw new IllegalArgumentException("Matrix is empty");
        }

        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length != n) {
                throw new IllegalArgumentException("Matrix must be square matrix");
            }
        }

        double[][] temp = new double[n][n];

        for (int i = 0; i < n; i++) {
            temp[i] = matrix[i].clone();
        }

        double det = 1.0;

        for (int i = 0; i < n; i++) {
            // Ищем первую строку с ненулевым ведущим элементом
            int directIndex = i;

            while (directIndex < n && Math.abs(temp[directIndex][i]) < EPSILON) {
                directIndex++;
            }

            // Если ненулевого элемента нет, то определитель равен нулю, это значит весь столбец был = 0
            if (directIndex == n) {
                return 0.0;
            }

            // Меняем строки местами, если ведущий эл-т был = 0
            if (directIndex != i) {
                double[] row = temp[i];
                temp[i] = temp[directIndex];
                temp[directIndex] = row;

                det = -det;
            }

            double directValue = temp[i][i];
            det *= directValue;

            // Обнуляем элементы ниже главной диагонали
            for (int j = i + 1; j < n; j++) {
                double coeff = temp[j][i] / directValue;

                for (int k = i; k < n; k++) {
                    temp[j][k] -= coeff * temp[i][k];
                }
            }
        }

        return det;
    }

    public static double[][] inverseMatrix(double[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        if (matrix.length == 0) {
            throw new IllegalArgumentException("Matrix is empty");
        }

        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length != n) {
                throw new IllegalArgumentException("Matrix must be square matrix");
            }
        }

        // Создаём расширенную матрицу (A|E)
        double[][] temp = new double[n][2 * n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                temp[i][j] = matrix[i][j];
            }

            temp[i][i + n] = 1.0;
        }

        // Метод Гаусса-Жордана
        for (int i = 0; i < n; i++) {
            // Ищем ненулевой ведущий элемент
            int directIndex = i;

            while (directIndex < n && Math.abs(temp[directIndex][i]) < EPSILON) {
                directIndex++;
            }

            // Если ведущего элемента нет, значит det(A) = 0 -> A^-1 не существует
            if (directIndex == n) {
                throw new ArithmeticException("Inverse matrix does not exist");
            }

            // Меняем строки местами, если ведущий эл-т = 0
            if (directIndex != i) {
                double[] row = temp[i];
                temp[i] = temp[directIndex];
                temp[directIndex] = row;
            }

            // Делаем ведущий эл-т = 1
            double directValue = temp[i][i];

            for (int j = 0; j < 2 * n; j++) {
                temp[i][j] /= directValue;
            }

            // Обнуляем все элементы в текущем столбце (сверху или снизу), кроме ведущего элемента
            for (int j = 0; j < n; j++) {

                if (j == i) {
                    continue;
                }

                double coeff = temp[j][i];

                for (int k = 0; k < 2 * n; k++) {
                    temp[j][k] -= coeff * temp[i][k];
                }
            }
        }

        double[][] result = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result[i][j] = temp[i][j + n];
            }
        }

        return result;
    }


    public static double[] solveGauss(double[][] matrix, double[] freeMembers) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix is null");
        }

        int n = matrix.length;

        if (n == 0) {
            throw new IllegalArgumentException("Matrix is empty");
        }

        if (freeMembers == null) {
            throw new IllegalArgumentException("Matrix of free members is null");
        }

        if (freeMembers.length != n) {
            throw new IllegalArgumentException("Matrix of free members must have length equal to matrix");
        }

        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length != n) {
                throw new IllegalArgumentException("Matrix must be square matrix");
            }
        }

        double[][] temp = new double[n][n];
        double[] result = freeMembers.clone();

        for (int i = 0; i < n; i++) {
            temp[i] = matrix[i].clone();
        }

        // Столбцы, в которых есть ведущие эл-ты
        int[] directValuesColumns = new int[n];

        // Текущая строка для ведущего эл-та
        int directValueRow = 0;

        // Прямой ход метода Гаусса
        for (int i = 0; i < n && directValueRow < n; i++) {
            // Ищем ненулевой ведущий элемент в текущем столбце
            int directIndex = directValueRow;

            while (directIndex < n && Math.abs(temp[directIndex][i]) < EPSILON) {
                directIndex++;
            }

            // Пропускаем столбец без ведущего элемента, НО при этом directValueRow остается все на этой же строке,
            // просто теперь мы будем искать ведущий элемент в этой же строке и другом столбце.
            if (directIndex == n) {
                continue;
            }

            // Меняем строки матрицы и свободные члены местами
            if (directIndex != directValueRow) {
                double[] row = temp[directValueRow];
                temp[directValueRow] = temp[directIndex];
                temp[directIndex] = row;

                double value = result[directValueRow];
                result[directValueRow] = result[directIndex];
                result[directIndex] = value;
            }

            double directValue = temp[directValueRow][i];
            directValuesColumns[directValueRow] = i;

            // Обнуляем эл-ты ниже ведущего эл-та
            for (int j = directValueRow + 1; j < n; j++) {

                double coeff = temp[j][i] / directValue;

                for (int k = i; k < n; k++) {
                    temp[j][k] -= coeff * temp[directValueRow][k];
                }

                result[j] -= coeff * result[directValueRow];
            }

            directValueRow++;
        }

        // Проверяем отсутствие решений
        for (int i = 0; i < n; i++) {

            boolean zeroRow = true;

            for (int j = 0; j < n; j++) {
                if (Math.abs(temp[i][j]) >= EPSILON) {
                    zeroRow = false;

                    break;
                }
            }

            if (zeroRow && Math.abs(result[i]) >= EPSILON) {
                throw new ArithmeticException("The system does not have a solution");
            }
        }

        if (directValueRow < n) {
            throw new ArithmeticException("The system has infinitely many solutions");
        }

        // Обратный ход метода Гаусса
        double[] x = new double[n];

        for (int i = directValueRow - 1; i >= 0; i--) {

            int col = directValuesColumns[i];

            double sum = result[i];

            for (int j = col + 1; j < n; j++) {
                sum -= temp[i][j] * x[j];
            }

            x[col] = sum / temp[i][col];
        }

        return x;
    }

}