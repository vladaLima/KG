package com.cgvsu.render_engine;

import com.cgvsu.math.Matrix4x4;
import com.cgvsu.math.Vector3;
import com.cgvsu.math.Vector4;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.awt.Point;

import static org.junit.jupiter.api.Assertions.*;

class GraphicConveyorTest {
    private static final double EPSILON = 1e-9;

    @Test
    @DisplayName("Проверяет, что камера в начале координат, направленная вдоль положительной оси Z с up=(0,1,0), задаёт единичную видовую матрицу")
    void lookAtReturnsIdentityForCanonicalCamera() {
        Matrix4x4 actual = GraphicConveyor.lookAt(new Vector3(0, 0, 0), new Vector3(0, 0, 1));

        assertMatrixEquals(identity4(), actual.getMatrix());
    }

    @Test
    @DisplayName("Проверяет, что позиция камеры после применения view matrix переходит в начало координат")
    void lookAtMovesEyeToOrigin() {
        Vector3 eye = new Vector3(2, 3, 4);
        Matrix4x4 view = GraphicConveyor.lookAt(eye, new Vector3(2, 3, 5));

        Vector4 result = view.multiply(new Vector4(2, 3, 4, 1));

        assertVector4Equals(new Vector4(0, 0, 0, 1), result);
    }

    @Test
    @DisplayName("Проверяет, что целевая точка располагается на положительной оси Z после преобразования матрицей вида")
    void lookAtPlacesTargetOnPositiveZAxis() {
        Vector3 eye = new Vector3(1, 2, 3);
        Vector3 target = new Vector3(0, 0, 0);

        Matrix4x4 view = GraphicConveyor.lookAt(eye, target);
        Vector4 result = view.multiply(new Vector4(target.getX(), target.getY(), target.getZ(), 1));

        double distance = Math.sqrt(Math.pow(target.getX() - eye.getX(), 2) + Math.pow(target.getY() - eye.getY(), 2) + Math.pow(target.getZ() - eye.getZ(), 2));

        assertEquals(0, result.getX(), EPSILON);
        assertEquals(0, result.getY(), EPSILON);
        assertEquals(distance, result.getZ(), EPSILON);
    }

    @Test
    @DisplayName("LookAt отклоняет null вместо eye, target и up")
    void lookAtRejectsNullVectors() {
        Vector3 origin = new Vector3(0, 0, 0);
        Vector3 forward = new Vector3(0, 0, 1);
        Vector3 up = new Vector3(0, 1, 0);

        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.lookAt(null, forward));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.lookAt(origin, null));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.lookAt(origin, forward, null));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.lookAt(null, forward, up));
    }

    @Test
    @DisplayName("Проверяет, что совпадающие eye и target отклоняются: камера смотрит сама на себя, target = eye -> target - eye = 0")
    void lookAtRejectsEqualEyeAndTarget() {
        Vector3 point = new Vector3(1, 2, 3);

        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.lookAt(point, point));
    }

    @Test
    @DisplayName("LookAt отклоняет up, параллельный направлению взгляда z = target - eye")
    void lookAtRejectsParallelUpVector() {
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.lookAt(new Vector3(0, 0, 0), new Vector3(0, 0, 1), new Vector3(0, 0, 2)));
    }

    @Test
    @DisplayName("Perspective корректно вычисляет коэффициенты")
    void perspectiveCalculatesXAndYCoefficients() {
        double fov = Math.toRadians(30);
        double aspectRatio = 2.0;

        double[][] actual = GraphicConveyor.perspective(fov, aspectRatio, 1, 10).getMatrix();

        assertEquals(1.0 / Math.tan(fov), actual[0][0], EPSILON);
        assertEquals(1.0 / (aspectRatio * Math.tan(fov)), actual[1][1], EPSILON);
    }

    @Test
    @DisplayName("Проверяет отображение ближней и дальней плоскостей в глубину NDC." +
            "При используемой матрице zNear переходит в -1, а zFar — в +1 после деления на W")
    void perspectiveMapsNearAndFarPlanesToNdcBounds() {
        double near = 1.0;
        double far = 10.0;
        Matrix4x4 projection = GraphicConveyor.perspective(Math.toRadians(30), 1.5, near, far);

        Vector4 nearClip = projection.multiply(new Vector4(0, 0, near, 1));
        Vector4 farClip = projection.multiply(new Vector4(0, 0, far, 1));

        Vector3 nearNdc = GraphicConveyor.perspectiveDivide(nearClip);
        Vector3 farNdc = GraphicConveyor.perspectiveDivide(farClip);

        assertEquals(-1.0, nearNdc.getZ(), EPSILON);
        assertEquals(1.0, farNdc.getZ(), EPSILON);
    }

    @Test
    @DisplayName("Проверяет валидацию всех параметров перспективной матрицы")
    void perspectiveRejectsInvalidParameters() {
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspective(0, 1, 1, 10));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspective(Math.PI / 2, 1, 1, 10));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspective(Double.NaN, 1, 1, 10));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspective(0.5, 0, 1, 10));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspective(0.5, Double.POSITIVE_INFINITY, 1, 10));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspective(0.5, 1, 0, 10));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspective(0.5, 1, 10, 10));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspective(0.5, 1, 11, 10));
    }

    @Test
    @DisplayName("Проверяет, что вершина преобразуется в однородные координаты (x,y,z,1) и затем умножается на переданную матрицу")
    void transformsVertexToClipSpace() {
        Matrix4x4 translation = new Matrix4x4(new double[][]{
                {1, 0, 0, 4},
                {0, 1, 0, 5},
                {0, 0, 1, 6},
                {0, 0, 0, 1}
        });

        Vector4 result = GraphicConveyor.transformToClipSpace(translation, new Vector3(1, 2, 3));

        assertVector4Equals(new Vector4(5, 7, 9, 1), result);
    }

    @Test
    @DisplayName("TransformToClipSpace отклоняет null")
    void transformToClipSpaceRejectsNull() {
        Matrix4x4 identity = new Matrix4x4(identity4());

        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.transformToClipSpace(null, new Vector3(1, 2, 3)));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.transformToClipSpace(identity, null));
    }

    @Test
    @DisplayName("Проверяет перспективное деление: координаты X, Y и Z делятся на W")
    void perspectiveDivideDividesCoordinatesByW() {
        Vector3 result = GraphicConveyor.perspectiveDivide(new Vector4(6, 8, 10, 2));

        assertEquals(3, result.getX(), EPSILON);
        assertEquals(4, result.getY(), EPSILON);
        assertEquals(5, result.getZ(), EPSILON);
    }

    @Test
    @DisplayName("Проверяет, что перспективное деление запрещено при нулевом или почти нулевом W")
    void perspectiveDivideRejectsInvalidWAndNull() {
        assertThrows(ArithmeticException.class, () -> GraphicConveyor.perspectiveDivide(new Vector4(1, 2, 3, 0)));
        assertThrows(ArithmeticException.class, () -> GraphicConveyor.perspectiveDivide(new Vector4(1, 2, 3, 1e-12)));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.perspectiveDivide(null));
    }

    @Test
    @DisplayName("Точка на границе NDC считается допустимой")
    void ndcIncludesBoundaryPoints() {
        assertTrue(GraphicConveyor.isPointInsideNdcAfterPerspectiveDivide(new Vector3(-1, 1, -1)));
        assertTrue(GraphicConveyor.isPointInsideNdcAfterPerspectiveDivide(new Vector3(1, -1, 1)));
    }


    @Test
    @DisplayName("Проверка NDC отклоняет точки вне куба NDC и null")
    void ndcRejectsOutsidePointsAndNull() {
        assertFalse(GraphicConveyor.isPointInsideNdcAfterPerspectiveDivide(new Vector3(1.01, 0, 0)));
        assertFalse(GraphicConveyor.isPointInsideNdcAfterPerspectiveDivide(new Vector3(0, -1.01, 0)));
        assertFalse(GraphicConveyor.isPointInsideNdcAfterPerspectiveDivide(new Vector3(0, 0, 1.01)));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.isPointInsideNdcAfterPerspectiveDivide(null));
    }

    @Test
    @DisplayName("VertexToPoint переводит центр NDC в центр экрана")
    void vertexToPointMapsNdcCenterToScreenCenter() {
        Point result = GraphicConveyor.vertexToPoint(new Vector3(0, 0, 0), 101, 81);

        assertEquals(new Point(50, 40), result);
    }

    @Test
    @DisplayName("Проверяет преобразование координат углов NDC в экранные координаты")
    void vertexToPointMapsNdcCornersToScreen() {
        assertEquals(new Point(0, 0), GraphicConveyor.vertexToPoint(new Vector3(-1, 1, 0), 101, 81));
        assertEquals(new Point(100, 80), GraphicConveyor.vertexToPoint(new Vector3(1, -1, 0), 101, 81));
    }

    @Test
    @DisplayName("VertexToPoint отклоняет некорректные аргументы")
    void vertexToPointRejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.vertexToPoint(null, 100, 100));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.vertexToPoint(new Vector3(0, 0, 0), 0, 100));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.vertexToPoint(new Vector3(0, 0, 0), 100, -1));
        assertThrows(IllegalArgumentException.class, () -> GraphicConveyor.vertexToPoint(new Vector3(1.1, 0, 0), 100, 100));
    }

    // Вспомогательные методы, чтобы код в тестах был чище

    private static double[][] identity4() {
        return new double[][]{
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1}
        };
    }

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
