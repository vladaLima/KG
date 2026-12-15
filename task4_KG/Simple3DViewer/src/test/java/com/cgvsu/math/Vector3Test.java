package com.cgvsu.math;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector3Test {

    @Test
    @DisplayName("Геттеры возвращают правильные координаты")
    void gettersReturnCoordinates() {
        Vector3 vector = new Vector3(1, 2, 3);

        assertEquals(1, vector.getX());
        assertEquals(2, vector.getY());
        assertEquals(3, vector.getZ());
    }

    @Test
    @DisplayName("Сложение двух векторов")
    void addsVectors() {
        Vector3 result = new Vector3(1, 2, 3).add(new Vector3(4, 5, 6));

        assertEquals(5, result.getX());
        assertEquals(7, result.getY());
        assertEquals(9, result.getZ());
    }

    @Test
    @DisplayName("Вычитание двух векторов")
    void subtractsVectors() {
        Vector3 result = new Vector3(4, 5, 6).subtract(new Vector3(1, 2, 3));

        assertEquals(3, result.getX());
        assertEquals(3, result.getY());
        assertEquals(3, result.getZ());
    }

    @Test
    @DisplayName("Сложение отклоняет null")
    void addRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector3(1, 2, 3).add(null));
    }

    @Test
    @DisplayName("Вычитание отклоняет null")
    void subtractRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector3(1, 2, 3).subtract(null));
    }

    @Test
    @DisplayName("Умножение вектора на число")
    void multipliesByScalar() {
        Vector3 result = new Vector3(2, 4, 6).multiply(2);

        assertEquals(4, result.getX());
        assertEquals(8, result.getY());
        assertEquals(12, result.getZ());
    }

    @Test
    @DisplayName("Деление вектора на число")
    void dividesByScalar() {
        Vector3 result = new Vector3(2, 4, 6).divide(2);

        assertEquals(1, result.getX());
        assertEquals(2, result.getY());
        assertEquals(3, result.getZ());
    }

    @Test
    @DisplayName("Деление на ноль запрещено")
    void divideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> new Vector3(1, 2, 3).divide(0));
    }

    @Test
    @DisplayName("Длина вектора вычисляется правильно")
    void calculatesLength() {
        assertEquals(Math.sqrt(14), new Vector3(1, 2, 3).length(), 1e-10);
    }

    @Test
    @DisplayName("Нормализация создаёт вектор единичной длины")
    void normalizesVector() {
        Vector3 result = new Vector3(2, 3, 6).normalize();

        assertEquals(1, result.length(), 1e-10);
    }

    @Test
    @DisplayName("Нормализация нулевого вектора запрещена")
    void normalizeZeroVectorThrowsException() {
        assertThrows(ArithmeticException.class, () -> new Vector3(0, 0, 0).normalize());
    }

    @Test
    @DisplayName("Скалярное произведение двух векторов")
    void calculatesDotProduct() {
        double result = new Vector3(1, 2, 3).dotProduct(new Vector3(4, 5, 6));

        assertEquals(32, result, 1e-10);
    }

    @Test
    @DisplayName("Скалярное произведение отклоняет null")
    void dotProductRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector3(1, 2, 3).dotProduct(null));
    }

    @Test
    @DisplayName("Векторное произведение векторов X и Y равно вектору Z")
    void calculatesCrossProduct() {
        Vector3 result = new Vector3(1, 0, 0).crossProduct(new Vector3(0, 1, 0));

        assertEquals(0, result.getX(), 1e-10);
        assertEquals(0, result.getY(), 1e-10);
        assertEquals(1, result.getZ(), 1e-10);
    }

    @Test
    @DisplayName("Векторное произведение перпендикулярно обоим исходным векторам")
    void crossProductIsOrthogonalToBothVectors() {
        Vector3 first = new Vector3(1, 2, 3);
        Vector3 second = new Vector3(4, 5, 6);

        Vector3 result = first.crossProduct(second);

        assertEquals(0, result.dotProduct(first), 1e-10);
        assertEquals(0, result.dotProduct(second), 1e-10);
    }

    @Test
    @DisplayName("Векторное произведение отклоняет null")
    void crossProductRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector3(1, 2, 3).crossProduct(null));
    }

    @Test
    @DisplayName("toString возвращает координаты в ожидаемом формате")
    void convertsToString() {
        assertEquals("(1.0, 2.0, 3.0)", new Vector3(1, 2, 3).toString());
    }
}
