package com.cgvsu.math;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector4Test {
    @Test
    @DisplayName("Геттеры возвращают все четыре координаты")
    void gettersReturnCoordinates() {
        Vector4 vector = new Vector4(1, 2, 3, 4);

        assertEquals(1, vector.getX());
        assertEquals(2, vector.getY());
        assertEquals(3, vector.getZ());
        assertEquals(4, vector.getW());
    }

    @Test
    @DisplayName("Сложение выполняется для всех четырёх координат")
    void addsVectors() {
        Vector4 result = new Vector4(1, 2, 3, 4).add(new Vector4(5, 6, 7, 8));

        assertEquals(6, result.getX());
        assertEquals(8, result.getY());
        assertEquals(10, result.getZ());
        assertEquals(12, result.getW());
    }

    @Test
    @DisplayName("Вычитание выполняется для всех четырёх координат")
    void subtractsVectors() {
        Vector4 result = new Vector4(8, 7, 6, 5).subtract(new Vector4(1, 2, 3, 4));

        assertEquals(7, result.getX());
        assertEquals(5, result.getY());
        assertEquals(3, result.getZ());
        assertEquals(1, result.getW());
    }

    @Test
    @DisplayName("Сложение отклоняет null")
    void addRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector4(1, 2, 3, 4).add(null));
    }

    @Test
    @DisplayName("Вычитание отклоняет null")
    void subtractRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector4(1, 2, 3, 4).subtract(null));
    }

    @Test
    @DisplayName("Умножение вектора на число")
    void multipliesByScalar() {
        Vector4 result = new Vector4(1, 2, 3, 4).multiply(2);

        assertEquals(2, result.getX());
        assertEquals(4, result.getY());
        assertEquals(6, result.getZ());
        assertEquals(8, result.getW());
    }

    @Test
    @DisplayName("Умножение на ноль даёт нулевой вектор")
    void multiplyByZeroReturnsZeroVector() {
        Vector4 result = new Vector4(1, 2, 3, 4).multiply(0);

        assertEquals(0, result.getX());
        assertEquals(0, result.getY());
        assertEquals(0, result.getZ());
        assertEquals(0, result.getW());
    }

    @Test
    @DisplayName("Деление вектора на число")
    void dividesByScalar() {
        Vector4 result = new Vector4(2, 4, 6, 8).divide(2);

        assertEquals(1, result.getX());
        assertEquals(2, result.getY());
        assertEquals(3, result.getZ());
        assertEquals(4, result.getW());
    }

    @Test
    @DisplayName("Деление на ноль запрещено")
    void divideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> new Vector4(1, 2, 3, 4).divide(0));
    }

    @Test
    @DisplayName("Длина вектора вычисляется правильно")
    void calculatesLength() {
        assertEquals(5, new Vector4(1, 2, 2, 4).length(), 1e-10);
    }

    @Test
    @DisplayName("Нормализация создаёт вектор единичной длины")
    void normalizesVector() {
        Vector4 result = new Vector4(1, 2, 2, 4).normalize();

        assertEquals(1, result.length(), 1e-10);
    }

    @Test
    @DisplayName("Нормализация нулевого вектора запрещена")
    void normalizeZeroVectorThrowsException() {
        assertThrows(ArithmeticException.class, () -> new Vector4(0, 0, 0, 0).normalize());
    }

    @Test
    @DisplayName("Скалярное произведение учитывает все четыре координаты")
    void calculatesDotProduct() {
        double result = new Vector4(1, 2, 3, 4).dotProduct(new Vector4(5, 6, 7, 8));

        assertEquals(70, result, 1e-10);
    }

    @Test
    @DisplayName("Скалярное произведение с null выбрасывает ArithmeticException")
    void dotProductRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector4(1, 2, 3, 4).dotProduct(null));
    }

    @Test
    @DisplayName("toString возвращает все четыре координаты")
    void convertsToString() {
        assertEquals("(1.0, 2.0, 3.0, 4.0)", new Vector4(1, 2, 3, 4).toString());
    }
}
