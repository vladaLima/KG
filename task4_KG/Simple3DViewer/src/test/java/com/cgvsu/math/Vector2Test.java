package com.cgvsu.math;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector2Test {

    @Test
    @DisplayName("Геттеры возвращают правильные координаты")
    void gettersReturnCoordinates() {
        Vector2 vector = new Vector2(3, 4);

        assertEquals(3, vector.getX());
        assertEquals(4, vector.getY());
    }

    @Test
    @DisplayName("Сложение двух векторов")
    void addsVectors() {
        Vector2 result = new Vector2(3, 4).add(new Vector2(2, 5));

        assertEquals(5, result.getX());
        assertEquals(9, result.getY());
    }

    @Test
    @DisplayName("Вычитание двух векторов")
    void subtractsVectors() {
        Vector2 result = new Vector2(3, 4).subtract(new Vector2(5, 1));

        assertEquals(-2, result.getX());
        assertEquals(3, result.getY());
    }

    @Test
    @DisplayName("Сложение отклоняет null")
    void addRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector2(1, 2).add(null));
    }

    @Test
    @DisplayName("Вычитание отклоняет null")
    void subtractRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector2(1, 2).subtract(null));
    }

    @Test
    @DisplayName("Умножение вектора на число")
    void multipliesByScalar() {
        Vector2 result = new Vector2(3, 4).multiply(2);

        assertEquals(6, result.getX());
        assertEquals(8, result.getY());
    }

    @Test
    @DisplayName("Умножение вектора на ноль даёт нулевой вектор")
    void multiplyByZeroReturnsZeroVector() {
        Vector2 result = new Vector2(3, 4).multiply(0);

        assertEquals(0, result.getX());
        assertEquals(0, result.getY());
    }

    @Test
    @DisplayName("Деление вектора на число")
    void dividesByScalar() {
        Vector2 result = new Vector2(3, 4).divide(2);

        assertEquals(1.5, result.getX());
        assertEquals(2, result.getY());
    }

    @Test
    @DisplayName("Деление на ноль выбрасывает ArithmeticException")
    void divideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> new Vector2(1, 2).divide(0));
    }

    @Test
    @DisplayName("Длина вектора вычисляется правильно")
    void calculatesLength() {
        assertEquals(5, new Vector2(3, 4).length(), 1e-10);
    }

    @Test
    @DisplayName("Нормализация создаёт вектор единичной длины")
    void normalizesVector() {
        Vector2 result = new Vector2(3, 4).normalize();

        assertEquals(1, result.length(), 1e-10);
        assertEquals(0.6, result.getX(), 1e-10);
        assertEquals(0.8, result.getY(), 1e-10);
    }

    @Test
    @DisplayName("Нормализация нулевого вектора запрещена")
    void normalizeZeroVectorThrowsException() {
        assertThrows(ArithmeticException.class, () -> new Vector2(0, 0).normalize());
    }

    @Test
    @DisplayName("Скалярное произведение двух векторов")
    void calculatesDotProduct() {
        double result = new Vector2(1, 2).dotProduct(new Vector2(3, 4));

        assertEquals(11, result, 1e-10);
    }

    @Test
    @DisplayName("Скалярное произведение отклоняет null")
    void dotProductRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Vector2(1, 2).dotProduct(null));
    }

    @Test
    @DisplayName("toString возвращает координаты в ожидаемом формате")
    void convertsToString() {
        assertEquals("(3.0, 4.0)", new Vector2(3, 4).toString());
    }
}
