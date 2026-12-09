package fr.ensisa.grapheditor.tool;

import fr.ensisa.grapheditor.model.Vertex;

public class SelectTool {

    private Vertex selectedVertex;
    private double offsetX;
    private double offsetY;

    public void select(Vertex vertex, double mouseX, double mouseY) {
        selectedVertex = vertex;

        offsetX = mouseX - vertex.getX();
        offsetY = mouseY - vertex.getY();
    }

    public void drag(double mouseX, double mouseY) {
        if (selectedVertex == null) {
            return;
        }

        selectedVertex.setX(mouseX - offsetX);
        selectedVertex.setY(mouseY - offsetY);
    }

    public void release() {
        selectedVertex = null;
    }
}
