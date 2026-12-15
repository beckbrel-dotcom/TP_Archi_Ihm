package fr.ensisa.grapheditor.view;

import fr.ensisa.grapheditor.model.Graph;
import fr.ensisa.grapheditor.model.Vertex;
import fr.ensisa.grapheditor.model.Edge;

import javafx.collections.ListChangeListener;
import javafx.geometry.Point2D;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.Group;
import javafx.scene.effect.DropShadow;

import java.util.HashMap;
import java.util.Map;

public class ModelLayer extends Pane {

    private static final double RADIUS = 25;

    private final Graph graph;

    private final Map<Vertex, Circle> vertexViews = new HashMap<>();
    private final Map<Edge, Line> edgeViews = new HashMap<>();

    private Vertex selectedVertex;
    private Vertex firstEdgeVertex;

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

        graph.getEdges().addListener(
                (ListChangeListener<Edge>) change -> {
                    while (change.next()) {
                        if (change.wasAdded()) {
                            for (Edge edge : change.getAddedSubList()) {
                                displayEdge(edge);
                            }
                        }

                        if (change.wasRemoved()) {
                            for (Edge edge : change.getRemoved()) {
                                removeEdge(edge);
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
                    event.getSceneX(), event.getSceneY()
            );

            Vertex vertex = findVertex(point.getX(), point.getY());

            // Création d'une arête avec Maj + clic
            if (event.isShiftDown()) {

                if (vertex != null) {
                    if (firstEdgeVertex == null) {
                        firstEdgeVertex = vertex;
                    } else {
                        if (firstEdgeVertex != vertex) {
                            graph.addEdge(firstEdgeVertex, vertex);
                        }
                        firstEdgeVertex = null;
                    }
                    updateSelection();
                }

                event.consume();
                return;
            }

            firstEdgeVertex = null;
            selectedVertex = vertex;

            if (selectedVertex == null) {
                selectedVertex = graph.addVertex(
                        clampX(point.getX()),
                        clampY(point.getY())
                );
            }

            offsetX = point.getX() - selectedVertex.getX();
            offsetY = point.getY() - selectedVertex.getY();

            updateSelection();

            event.consume();
        });

        setOnMouseDragged(event -> {

            if (selectedVertex == null) {
                return;
            }

            Point2D point = sceneToLocal(
                    event.getSceneX(), event.getSceneY()
            );

            selectedVertex.setX(
                    clampX(point.getX() - offsetX)
            );

            selectedVertex.setY(
                    clampY(point.getY() - offsetY)
            );

            event.consume();
        });

        setOnMouseReleased(event -> {
            selectedVertex = null;
            updateSelection();
        });
    }

    private double clampX(double x) {
        return Math.max(RADIUS, Math.min(x, getWidth() - RADIUS));
    }

    private double clampY(double y) {
        return Math.max(RADIUS, Math.min(y, getHeight() - RADIUS));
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

        circle.centerXProperty().bind(vertex.xProperty());
        circle.centerYProperty().bind(vertex.yProperty());

        circle.setEffect(new DropShadow(
                4, Color.rgb(0, 128, 0, 0.30)
        ));

        Text label = new Text(String.valueOf(vertex.getId()));

        label.setFont(Font.font(
                "Arial", FontWeight.BOLD, 14
        ));

        label.setFill(Color.BLACK);

        label.xProperty().bind(
                vertex.xProperty().subtract(
                        label.getLayoutBounds().getWidth() / 2
                )
        );

        label.yProperty().bind(
                vertex.yProperty().add(
                        label.getLayoutBounds().getHeight() / 4
                )
        );

        Group group = new Group(circle, label);
        group.setMouseTransparent(true);

        vertexViews.put(vertex, circle);
        getChildren().add(group);
    }

    private void displayEdge(Edge edge) {

        Line line = new Line();

        line.startXProperty().bind(
                edge.getSource().xProperty()
        );

        line.startYProperty().bind(
                edge.getSource().yProperty()
        );

        line.endXProperty().bind(
                edge.getTarget().xProperty()
        );

        line.endYProperty().bind(
                edge.getTarget().yProperty()
        );

        line.setStroke(Color.DARKGREEN);
        line.setStrokeWidth(2);

        edgeViews.put(edge, line);

        getChildren().add(line);
        line.toBack();

        System.out.println("Arête affichée : "
                + edge.getSource().getId() + " - "
                + edge.getTarget().getId());
    }

    private void removeVertex(Vertex vertex) {

        Circle circle = vertexViews.remove(vertex);

        if (circle != null) {
            circle.centerXProperty().unbind();
            circle.centerYProperty().unbind();
            getChildren().remove(circle.getParent());
        }

        if (firstEdgeVertex == vertex) {
            firstEdgeVertex = null;
        }
    }

    private void removeEdge(Edge edge) {

        Line line = edgeViews.remove(edge);

        if (line != null) {
            line.startXProperty().unbind();
            line.startYProperty().unbind();
            line.endXProperty().unbind();
            line.endYProperty().unbind();

            getChildren().remove(line);
        }
    }

    private void updateSelection() {

        for (Map.Entry<Vertex, Circle> entry : vertexViews.entrySet()) {

            Circle circle = entry.getValue();

            if (entry.getKey() == selectedVertex
                    || entry.getKey() == firstEdgeVertex) {

                circle.setStroke(Color.DARKGREEN);
                circle.setStrokeWidth(4);

            } else {

                circle.setStroke(Color.FORESTGREEN);
                circle.setStrokeWidth(2);
            }
        }
    }
}
