package com.cgvsu.render_engine;

import com.cgvsu.math.AffineTransform;
import com.cgvsu.math.Matrix4x4;
import com.cgvsu.math.Vector3;
import com.cgvsu.math.Vector4;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import javafx.scene.canvas.GraphicsContext;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import static com.cgvsu.render_engine.GraphicConveyor.*;

// ВАЖНО: надо реализовать метод clipping для дальнейшей работы, все описание в GraphicConveyor над методом isPointInsideNdcAfterPerspectiveDivide()

public class RenderEngine {

    public static void render(GraphicsContext graphicsContext, Camera camera, Model mesh, AffineTransform affineTransform, int width, int height) {
        Matrix4x4 modelMatrix = affineTransform.getModelMatrix();
        Matrix4x4 viewMatrix = camera.getViewMatrix();
        Matrix4x4 projectionMatrix = camera.getProjectionMatrix();

        Matrix4x4 modelViewMatrix = viewMatrix.multiply(modelMatrix);
        Matrix4x4 modelViewProjectionMatrix = projectionMatrix.multiply(modelViewMatrix);

        List<Vector3> vertices = mesh.getVertices();
        List<Polygon> polygons = mesh.getPolygons();

        int nPolygons = polygons.size();

        for (int polygonInd = 0; polygonInd < nPolygons; polygonInd++) {
            int nVerticesInPolygon = polygons.get(polygonInd).getVertexIndices().size();
            ArrayList<Point> resultPoints = new ArrayList<>();

            for (int vertexInPolygonInd = 0; vertexInPolygonInd < nVerticesInPolygon; vertexInPolygonInd++) {
                Vector3 vertex = vertices.get(polygons.get(polygonInd).getVertexIndices().get(vertexInPolygonInd));
                Vector4 clipVertex = transformToClipSpace(modelViewProjectionMatrix, vertex);
                Vector3 ndcVertex = perspectiveDivide(clipVertex);

                Point resultPoint = vertexToPoint(ndcVertex, width, height);
                resultPoints.add(resultPoint);
            }

            for (int vertexInPolygonInd = 1; vertexInPolygonInd < nVerticesInPolygon; vertexInPolygonInd++) {
                Point p1 = resultPoints.get(vertexInPolygonInd - 1);
                Point p2 = resultPoints.get(vertexInPolygonInd);

                graphicsContext.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }

            if (nVerticesInPolygon > 0) {
                Point firstPoint = resultPoints.get(0);
                Point lastPoint = resultPoints.get(nVerticesInPolygon - 1);

                graphicsContext.strokeLine(firstPoint.x, firstPoint.y, lastPoint.x, lastPoint.y);
            }
        }
    }
}
