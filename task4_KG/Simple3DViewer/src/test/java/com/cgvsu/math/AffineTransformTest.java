package com.cgvsu.math;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AffineTransformTest {
    private static final double EPSILON = 1e-9;

    @Test
    @DisplayName("Проверяет, что AffineTransform задаёт единичную матрицу." +
            "Это означает отсутствие переноса и вращения, а также единичный масштаб.")
    void defaultModelMatrixIsIdentity() {
        double[][] actual = new AffineTransform().getModelMatrix().getMatrix();
        double[][] expected = {
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1}
        };
        assertMatrixEquals(expected, actual);
    }

    @Test
    @DisplayName("Матрица переноса перемещает точку по трём осям" +
            "Для точки (1, 2, 3) перенос (4, -2, 5) должен дать (5, 0, 8)")
    void translationTransformsPoint() {
        AffineTransform transform = new AffineTransform();
        transform.setTranslation(4, -2, 5);

        Vector4 result = transform.getModelMatrix().multiply(new Vector4(1, 2, 3, 1));

        assertVector4Equals(new Vector4(5, 0, 8, 1), result);
    }

    @Test
    @DisplayName("Матрица масштабирования масштабирует каждую координату")
    void scalingTransformsPoint() {
        AffineTransform transform = new AffineTransform();
        transform.setScale(2, 3, 4);

        Vector4 result = transform.getModelMatrix().multiply(new Vector4(1, 2, 3, 1));

        assertVector4Equals(new Vector4(2, 6, 12, 1), result);
    }

    @Test
    @DisplayName("Вращение вокруг X на 90 градусов" +
            "При таком вращении вектор (0, 1, 0) переходит в (0, 0, 1)")
    void rotatesAroundX() {
        AffineTransform transform = new AffineTransform();
        transform.setRotation(90, 0, 0);

        Vector4 result = transform.getModelMatrix().multiply(new Vector4(0, 1, 0, 1));

        assertVector4Equals(new Vector4(0, 0, 1, 1), result);
    }

    @Test
    @DisplayName("Вращение вокруг Y на 90 градусов" +
            "При таком вращении вектор (1, 0, 0) переходит в (0, 0, -1)")
    void rotatesAroundY() {
        AffineTransform transform = new AffineTransform();
        transform.setRotation(0, 90, 0);

        Vector4 result = transform.getModelMatrix().multiply(new Vector4(1, 0, 0, 1));

        assertVector4Equals(new Vector4(0, 0, -1, 1), result);
    }

    @Test
    @DisplayName("Вращение вокруг Z на 90 градусов" +
            "При таком вращении вектор (1, 0, 0) переходит в (0, 1, 0)")
    void rotatesAroundZ() {
        AffineTransform transform = new AffineTransform();
        transform.setRotation(0, 0, 90);

        Vector4 result = transform.getModelMatrix().multiply(new Vector4(1, 0, 0, 1));

        assertVector4Equals(new Vector4(0, 1, 0, 1), result);
    }

    @Test
    @DisplayName("Проверяет порядок композиции M = T * R * S." +
            "Для вектора-столбца сначала применяется масштабирование, затем вращение, затем перенос")
    void combinesScaleRotationAndTranslationInCorrectOrder() {
        AffineTransform transform = new AffineTransform();
        transform.setScale(2, 2, 2);
        transform.setRotation(0, 0, 90);
        transform.setTranslation(10, 0, 0);

        Vector4 result = transform.getModelMatrix().multiply(new Vector4(1, 0, 0, 1));

        assertVector4Equals(new Vector4(10, 2, 0, 1), result);
    }

    @Test
    @DisplayName("Проверяет, что повторное получение матрицы не накапливает преобразования." +
            "Класс хранит параметры трансформации, а не изменяет исходные вершины")
    void gettingModelMatrixDoesNotAccumulateTransformations() {
        AffineTransform transform = new AffineTransform();
        transform.setTranslation(3, 4, 5);

        double[][] first = transform.getModelMatrix().getMatrix();
        double[][] second = transform.getModelMatrix().getMatrix();

        assertMatrixEquals(first, second);
    }

    @Test
    @DisplayName("Проверяет, что после изменения параметров новая матрица строится из новых значений, а не домножается на предыдущую матрицу")
    void settersReplacePreviousParameters() {
        AffineTransform transform = new AffineTransform();
        transform.setTranslation(1, 2, 3);
        transform.setTranslation(4, 5, 6);

        Vector4 result = transform.getModelMatrix().multiply(new Vector4(0, 0, 0, 1));

        assertVector4Equals(new Vector4(4, 5, 6, 1), result);
    }

    @Test
    @DisplayName("Матрица нормалей использует обратную транспонированную матрицу")
    void normalMatrixIsInverseTransposeOfLinearPart() {
        AffineTransform transform = new AffineTransform();
        transform.setScale(2, 4, 5);

        double[][] actual = transform.getNormalMatrix().getMatrix();

        double[][] expected = {
                {0.5, 0, 0},
                {0, 0.25, 0},
                {0, 0, 0.2}
        };

        assertMatrixEquals(expected, actual);
    }


    @Test
    @DisplayName("Перенос не влияет на матрицу нормалей, нормаль является направлением, а не точкой")
    void translationDoesNotAffectNormalMatrix() {
        AffineTransform transform = new AffineTransform();
        transform.setScale(2, 3, 4);
        transform.setTranslation(100, -50, 25);

        double[][] actual = transform.getNormalMatrix().getMatrix();
        double[][] expected = {
                {0.5, 0, 0},
                {0, 1.0 / 3.0, 0},
                {0, 0, 0.25}
        };

        assertMatrixEquals(expected, actual);
    }


    @Test
    @DisplayName("Проверяет, что если масштаб хотя бы по одной оси равен нулю, матрицу нормалей построить невозможно," +
            "т.е. в матрице масштаба зануляется вся строка -> det = 0 -> обратной матрицы не существует")
    void zeroScaleMakesNormalMatrixUndefined() {
        AffineTransform transform = new AffineTransform();
        transform.setScale(1, 0, 1);

        assertThrows(ArithmeticException.class, transform::getNormalMatrix);
    }

    // Вспомогательные методы, чтобы код в тестах был чище

    private static void assertVector4Equals(Vector4 expected, Vector4 actual) {
        assertEquals(expected.getX(), actual.getX(), EPSILON);
        assertEquals(expected.getY(), actual.getY(), EPSILON);
        assertEquals(expected.getZ(), actual.getZ(), EPSILON);
        assertEquals(expected.getW(), actual.getW(), EPSILON);
    }

    private static void assertMatrixEquals(double[][] expected, double[][] actual) {
        assertEquals(expected.length, actual.length);
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i], EPSILON);
        }
    }
}
