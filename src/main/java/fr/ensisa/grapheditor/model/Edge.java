package fr.ensisa.grapheditor.model;

public class Edge {

    private final Vertex source;
    private final Vertex target;

    public Edge(Vertex source, Vertex target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Vertices cannot be null");
        }

        if (source == target) {
            throw new IllegalArgumentException("A vertex cannot be connected to itself");
        }

        this.source = source;
        this.target = target;
    }

    public Vertex getSource() {
        return source;
    }

    public Vertex getTarget() {
        return target;
    }
}
