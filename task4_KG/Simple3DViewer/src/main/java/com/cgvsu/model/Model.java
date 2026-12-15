package com.cgvsu.model;
import com.cgvsu.math.Vector2;
import com.cgvsu.math.Vector3;

import java.util.*;

public class Model {
    private final ArrayList<Vector3> vertices = new ArrayList<>();
    private final ArrayList<Vector2> textureVertices = new ArrayList<>();
    private final ArrayList<Vector3> normals = new ArrayList<>();
    private final ArrayList<Polygon> polygons = new ArrayList<>();

    public List<Vector3> getVertices() {
        return List.copyOf(vertices);
    }

    public List<Vector2> getTextureVertices() {
        return List.copyOf(textureVertices);
    }

    public List<Vector3> getNormals() {
        return List.copyOf(normals);
    }

    public List<Polygon> getPolygons() {
        return List.copyOf(polygons);
    }

    public void addVertex(Vector3 vertex) {
        vertices.add(vertex);
    }

    public void addTextureVertex(Vector2 textureVertex) {
        textureVertices.add(textureVertex);
    }

    public void addNormal(Vector3 normal) {
        normals.add(normal);
    }

    public void addPolygon(Polygon polygon) {
        polygons.add(polygon);
    }
}
