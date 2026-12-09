package fr.ensisa.grapheditor.tool;

import fr.ensisa.grapheditor.model.Graph;
import fr.ensisa.grapheditor.model.Vertex;

public class AddVertexTool {

    private final Graph graph;

    public AddVertexTool(Graph graph) {
        this.graph = graph;
    }

    public Vertex createVertex(double x, double y) {
        return graph.addVertex(x, y);
    }
}
