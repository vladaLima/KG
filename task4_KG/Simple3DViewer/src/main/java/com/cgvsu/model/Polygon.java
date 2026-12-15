package com.cgvsu.model;

import java.util.ArrayList;
import java.util.List;

public class Polygon {
    private ArrayList<Integer> vertexIndices;
    private ArrayList<Integer> textureVertexIndices;
    private ArrayList<Integer> normalIndices;

    public Polygon() {
        vertexIndices = new ArrayList<Integer>();
        textureVertexIndices = new ArrayList<Integer>();
        normalIndices = new ArrayList<Integer>();
    }

    public void setVertexIndices(List<Integer> vertexIndices) {
        if (vertexIndices == null || vertexIndices.size() < 3) {
            throw new IllegalArgumentException("A polygon must have at least 3 vertex indices");
        }

        this.vertexIndices = new ArrayList<>(vertexIndices);
    }

    public void setTextureVertexIndices(List<Integer> textureVertexIndices) {
        if (textureVertexIndices == null || (!textureVertexIndices.isEmpty() && textureVertexIndices.size() < 3)) {
            throw new IllegalArgumentException("Texture vertex indices must be empty or contain at least 3 indices");
        }

        this.textureVertexIndices = new ArrayList<>(textureVertexIndices);
    }

    public void setNormalIndices(List<Integer> normalIndices) {
        if (normalIndices == null || (!normalIndices.isEmpty() && normalIndices.size() < 3)) {
            throw new IllegalArgumentException("Normal indices must be empty or contain at least 3 indices");
        }

        this.normalIndices = new ArrayList<>(normalIndices);
    }

    public List<Integer> getVertexIndices() {
        return List.copyOf(vertexIndices);
    }

    public List<Integer> getTextureVertexIndices() {
        return List.copyOf(textureVertexIndices);
    }

    public List<Integer> getNormalIndices() {
        return List.copyOf(normalIndices);
    }
}
