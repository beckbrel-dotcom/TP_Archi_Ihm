package fr.ensisa.grapheditor.view;

import fr.ensisa.grapheditor.model.Graph;

import javafx.scene.layout.StackPane;

public class GraphEditorView extends StackPane {

    private final ModelLayer modelLayer;

    public GraphEditorView(Graph graph) {

        modelLayer = new ModelLayer(graph);

        getChildren().add(modelLayer);

        modelLayer.setMinSize(0, 0);
    }

    public ModelLayer getModelLayer() {
        return modelLayer;
    }
}