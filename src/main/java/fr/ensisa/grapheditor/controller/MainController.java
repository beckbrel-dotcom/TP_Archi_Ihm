package fr.ensisa.grapheditor.controller;

import fr.ensisa.grapheditor.model.Graph;
import fr.ensisa.grapheditor.view.GraphEditorView;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private StackPane editorPane;

    private Graph graph;

    @FXML
    public void initialize() {

        graph = new Graph();

        GraphEditorView editorView = new GraphEditorView(graph);

        editorPane.getChildren().add(editorView);
    }

    @FXML
    private void handleQuit() {

        Stage stage = (Stage) editorPane.getScene().getWindow();
        stage.close();
    }
}
