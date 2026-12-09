package fr.ensisa.grapheditor.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Graph {

    private final ObservableList<Vertex> vertices =
            FXCollections.observableArrayList();

    private final ObservableList<Edge> edges =
            FXCollections.observableArrayList();

    private int nextVertexId = 1;

    public Vertex addVertex(double x, double y) {
        Vertex vertex = new Vertex(nextVertexId++, x, y);
        vertices.add(vertex);
        return vertex;
    }

    public void removeVertex(Vertex vertex) {
        if (vertices.remove(vertex)) {
            edges.removeIf(edge ->
                    edge.getSource() == vertex ||
                    edge.getTarget() == vertex
            );
        }
    }

    public void addEdge(Vertex source, Vertex target) {
        if (!vertices.contains(source) || !vertices.contains(target)) {
            throw new IllegalArgumentException(
                    "Both vertices must belong to the graph"
            );
        }

        boolean exists = edges.stream().anyMatch(edge ->
                (edge.getSource() == source && edge.getTarget() == target) ||
                (edge.getSource() == target && edge.getTarget() == source)
        );

        if (!exists) {
            edges.add(new Edge(source, target));
        }
    }

    public ObservableList<Vertex> getVertices() {
        return FXCollections.unmodifiableObservableList(vertices);
    }

    public ObservableList<Edge> getEdges() {
        return FXCollections.unmodifiableObservableList(edges);
    }
}
