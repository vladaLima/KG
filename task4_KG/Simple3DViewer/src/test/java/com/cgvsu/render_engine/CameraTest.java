package com.cgvsu.render_engine;

import com.cgvsu.math.Matrix4x4;
import com.cgvsu.math.Vector3;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CameraTest {
    private static final double EPSILON = 1e-9;
    private static final double VALID_FOV = Math.toRadians(30);
    private static final double VALID_ASPECT_RATIO = 16.0 / 9.0;
    private static final double VALID_NEAR = 0.1;
    private static final double VALID_FAR = 100.0;

    // Создаёт камеру с корректными параметрами, чтобы не повторять их в каждом тесте
    private Camera createValidCamera() {
        return new Camera(
                new Vector3(0, 0, 3),
                new Vector3(0, 0, 0),
                VALID_FOV,
                VALID_ASPECT_RATIO,
                VALID_NEAR,
                VALID_FAR
        );
    }

    @Test
    @DisplayName("Проверяет, что конструктор успешно создаёт камеру при корректных входных данных")
    void constructorAcceptsValidArguments() {
        assertDoesNotThrow(this::createValidCamera);
    }

    @Test
    @DisplayName("Проверяет, что позиция и цель камеры обязательны и не могут быть null")
    void constructorRejectsNullVectors() {
        Vector3 point = new Vector3(0, 0, 0);
        assertThrows(NullPointerException.class, () -> new Camera(null, point, VALID_FOV, VALID_ASPECT_RATIO, VALID_NEAR, VALID_FAR));
        assertThrows(NullPointerException.class, () -> new Camera(point, null, VALID_FOV, VALID_ASPECT_RATIO, VALID_NEAR, VALID_FAR));
    }

    @Test
    @DisplayName("Проверяет допустимый диапазон FOV: конечное значение строго между 0 и PI/2")
    void constructorRejectsInvalidFov() {
        assertInvalidCamera(0, VALID_ASPECT_RATIO, VALID_NEAR, VALID_FAR);
        assertInvalidCamera(-0.1, VALID_ASPECT_RATIO, VALID_NEAR, VALID_FAR);
        assertInvalidCamera(Math.PI / 2, VALID_ASPECT_RATIO, VALID_NEAR, VALID_FAR);
        assertInvalidCamera(Double.NaN, VALID_ASPECT_RATIO, VALID_NEAR, VALID_FAR);
        assertInvalidCamera(Double.POSITIVE_INFINITY, VALID_ASPECT_RATIO, VALID_NEAR, VALID_FAR);
    }

    @Test
    @DisplayName("Проверяет, что aspectRatio в конструкторе должен быть конечным и положительным")
    void constructorRejectsInvalidAspectRatio() {
        assertInvalidCamera(VALID_FOV, 0, VALID_NEAR, VALID_FAR);
        assertInvalidCamera(VALID_FOV, -1, VALID_NEAR, VALID_FAR);
        assertInvalidCamera(VALID_FOV, Double.NaN, VALID_NEAR, VALID_FAR);
        assertInvalidCamera(VALID_FOV, Double.POSITIVE_INFINITY, VALID_NEAR, VALID_FAR);
    }

    @Test
    @DisplayName("Проверяет, что nearPlane должен быть конечным и строго положительным")
    void constructorRejectsInvalidNearPlane() {
        assertInvalidCamera(VALID_FOV, VALID_ASPECT_RATIO, 0, VALID_FAR);
        assertInvalidCamera(VALID_FOV, VALID_ASPECT_RATIO, -1, VALID_FAR);
        assertInvalidCamera(VALID_FOV, VALID_ASPECT_RATIO, Double.NaN, VALID_FAR);
        assertInvalidCamera(VALID_FOV, VALID_ASPECT_RATIO, Double.POSITIVE_INFINITY, VALID_FAR);
    }

    @Test
    @DisplayName("Проверяет, что farPlane конечна и строго больше nearPlane")
    void constructorRejectsInvalidFarPlane() {
        assertInvalidCamera(VALID_FOV, VALID_ASPECT_RATIO, VALID_NEAR, VALID_NEAR);
        assertInvalidCamera(VALID_FOV, VALID_ASPECT_RATIO, VALID_NEAR, 0);
        assertInvalidCamera(VALID_FOV, VALID_ASPECT_RATIO, VALID_NEAR, Double.NaN);
        assertInvalidCamera(VALID_FOV, VALID_ASPECT_RATIO, VALID_NEAR, Double.POSITIVE_INFINITY);
    }

    @Test
    @DisplayName("Проверяет, что сеттеры не позволяют записать null в позицию или цель камеры")
    void settersRejectNullVectors() {
        Camera camera = createValidCamera();
        assertThrows(NullPointerException.class, () -> camera.setPosition(null));
        assertThrows(NullPointerException.class, () -> camera.setTarget(null));
    }

    @Test
    @DisplayName("Проверяет, что сеттеры сохраняют новые ненулевые координаты позиции и цели")
    void settersUpdatePositionAndTarget() {
        Camera camera = createValidCamera();
        Vector3 newPosition = new Vector3(5, 6, 7);
        Vector3 newTarget = new Vector3(1, 2, 3);

        camera.setPosition(newPosition);
        camera.setTarget(newTarget);

        assertVectorEquals(newPosition, camera.getPosition());
        assertVectorEquals(newTarget, camera.getTarget());
    }

    @Test
    @DisplayName("Проверяет, что setAspectRatio принимает положительное конечное значение")
    void aspectRatioSetterAcceptsValidValue() {
        Camera camera = createValidCamera();
        assertDoesNotThrow(() -> camera.setAspectRatio(4.0 / 3.0));
    }

    @Test
    @DisplayName("Проверяет отклонение нуля, отрицательных значений, NaN и бесконечности сеттером aspectRatio")
    void aspectRatioSetterRejectsInvalidValues() {
        Camera camera = createValidCamera();
        assertThrows(IllegalArgumentException.class, () -> camera.setAspectRatio(0));
        assertThrows(IllegalArgumentException.class, () -> camera.setAspectRatio(-1));
        assertThrows(IllegalArgumentException.class, () -> camera.setAspectRatio(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> camera.setAspectRatio(Double.POSITIVE_INFINITY));
    }

    @Test
    @DisplayName("Проверяет, что методы перемещения не принимают null вместо вектора смещения")
    void movementMethodsRejectNull() {
        Camera camera = createValidCamera();
        assertThrows(NullPointerException.class, () -> camera.movePosition(null));
        assertThrows(NullPointerException.class, () -> camera.moveTarget(null));
    }

    @Test
    @DisplayName("movePosition изменяет позицию камеры на заданный вектор")
    void movePositionUpdatesPosition() {
        Camera camera = createValidCamera();
        camera.movePosition(new Vector3(1, 2, 3));
        assertVectorEquals(new Vector3(1, 2, 6), camera.getPosition());
    }

    @Test
    @DisplayName("moveTarget изменяет цель камеры на заданный вектор")
    void moveTargetUpdatesTarget() {
        Camera camera = createValidCamera();
        camera.moveTarget(new Vector3(-1, 1, 2));
        assertVectorEquals(new Vector3(-1, 1, 2), camera.getTarget());
    }

    @Test
    @DisplayName("getViewMatrix возвращает корректную видовую матрицу")
    void getViewMatrixReturnsExpectedMatrix() {
        Camera camera = createValidCamera();
        Matrix4x4 expected = GraphicConveyor.lookAt(new Vector3(0, 0, 3), new Vector3(0, 0, 0));
        assertMatrixEquals(expected.getMatrix(), camera.getViewMatrix().getMatrix());
    }

    @Test
    @DisplayName("getProjectionMatrix возвращает корректную матрицу проекции")
    void getProjectionMatrixReturnsExpectedMatrix() {
        Camera camera = createValidCamera();
        Matrix4x4 expected = GraphicConveyor.perspective(VALID_FOV, VALID_ASPECT_RATIO, VALID_NEAR, VALID_FAR);
        assertMatrixEquals(expected.getMatrix(), camera.getProjectionMatrix().getMatrix());
    }

    //Вспомогательные методы, используемые в тестах, чтобы код тестов был чище

    // Любой некорректный набор параметров должен отклоняться конструктором
    private static void assertInvalidCamera(
            double fov, double aspectRatio, double nearPlane, double farPlane) {assertThrows(IllegalArgumentException.class, () -> new Camera(new Vector3(0, 0, 3), new Vector3(0, 0, 0), fov, aspectRatio, nearPlane, farPlane));
    }

    // Сравнивает компоненты двух Vector3 с учётом допустимой погрешности вычислений double
    private static void assertVectorEquals(Vector3 expected, Vector3 actual) {
        assertEquals(expected.getX(), actual.getX(), EPSILON);
        assertEquals(expected.getY(), actual.getY(), EPSILON);
        assertEquals(expected.getZ(), actual.getZ(), EPSILON);
    }

    // Сравнивает матрицы поэлементно с учётом погрешности вычислений double
    private static void assertMatrixEquals(double[][] expected, double[][] actual) {
        assertEquals(expected.length, actual.length);
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i], EPSILON);
        }
    }
}
