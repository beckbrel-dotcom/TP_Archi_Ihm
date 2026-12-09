package fr.ensisa.grapheditor.view;

import fr.ensisa.grapheditor.model.Graph;
import fr.ensisa.grapheditor.model.Vertex;

import javafx.collections.ListChangeListener;
import javafx.geometry.Point2D;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.util.HashMap;
import java.util.Map;

public class ModelLayer extends Pane {

    private static final double RADIUS = 20;

    private final Graph graph;

    private final Map<Vertex, Circle> vertexViews = new HashMap<>();

    private Vertex selectedVertex;

    private double offsetX;
    private double offsetY;

    public ModelLayer(Graph graph) {

        this.graph = graph;

        setMinSize(0, 0);
        setPickOnBounds(true);

        graph.getVertices().addListener(
                (ListChangeListener<Vertex>) change -> {

                    while (change.next()) {

                        if (change.wasAdded()) {
                            for (Vertex vertex : change.getAddedSubList()) {
                                displayVertex(vertex);
                            }
                        }

                        if (change.wasRemoved()) {
                            for (Vertex vertex : change.getRemoved()) {
                                removeVertex(vertex);
                            }
                        }
                    }
                }
        );

        configureMouseEvents();
    }

    private void configureMouseEvents() {

        setOnMousePressed(event -> {

            if (event.getButton() != MouseButton.PRIMARY) {
                return;
            }

            Point2D point = sceneToLocal(
                    event.getSceneX(),
                    event.getSceneY()
            );

            selectedVertex = findVertex(point.getX(), point.getY());

            if (selectedVertex == null) {

                selectedVertex = graph.addVertex(
                        point.getX(),
                        point.getY()
                );

                System.out.println(
                        "Sommet créé : " + selectedVertex.getId()
                );

            } else {

                System.out.println(
                        "Sommet sélectionné : " + selectedVertex.getId()
                );
            }

            offsetX = point.getX() - selectedVertex.getX();
            offsetY = point.getY() - selectedVertex.getY();

            event.consume();
        });

        setOnMouseDragged(event -> {

            if (selectedVertex == null) {
                return;
            }

            Point2D point = sceneToLocal(
                    event.getSceneX(),
                    event.getSceneY()
            );

            selectedVertex.setX(point.getX() - offsetX);
            selectedVertex.setY(point.getY() - offsetY);

            event.consume();
        });

        setOnMouseReleased(event -> {
            selectedVertex = null;
        });
    }

    private Vertex findVertex(double x, double y) {

        for (Vertex vertex : graph.getVertices()) {

            double dx = x - vertex.getX();
            double dy = y - vertex.getY();

            if (dx * dx + dy * dy <= RADIUS * RADIUS) {
                return vertex;
            }
        }

        return null;
    }

    private void displayVertex(Vertex vertex) {

        Circle circle = new Circle(RADIUS);

        circle.setFill(Color.LIGHTGREEN);
        circle.setStroke(Color.FORESTGREEN);
        circle.setStrokeWidth(2);

        circle.setEffect(new javafx.scene.effect.DropShadow(
            4, Color.rgb(0, 128, 0, 0.30)
        ));
        circle.centerXProperty().bind(vertex.xProperty());
        circle.centerYProperty().bind(vertex.yProperty());

        circle.setMouseTransparent(true);

        vertexViews.put(vertex, circle);

        getChildren().add(circle);

        System.out.println("Affichage du sommet : " + vertex.getId());
    }

    private void removeVertex(Vertex vertex) {

        Circle circle = vertexViews.remove(vertex);

        if (circle != null) {
            circle.centerXProperty().unbind();
            circle.centerYProperty().unbind();

            getChildren().remove(circle);
        }
    }
}