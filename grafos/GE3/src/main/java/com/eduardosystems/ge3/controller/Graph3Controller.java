package com.eduardosystems.ge3.controller;

import com.eduardosystems.ge3.entity.Graph3;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

/**
 * Controller for Graph Exercise #3 (BFS).
 * Controlador para el Ejercicio de Grafo #3 (BFS).
 */
public class Graph3Controller {

    @FXML
    private Label infoLabel;

    @FXML
    private TextArea outputArea;

    private Graph3 graph;

    @FXML
    public void initialize() {
        graph = new Graph3();
        infoLabel.setText("Static Graph Loaded / Grafo Estático Cargado");
        outputArea.setText(graph.describeGraph());
    }

    /**
     * Runs BFS starting from S.
     * Ejecuta BFS empezando en S.
     */
    @FXML
    private void handleBFS() {
        String result = graph.bfs("S");

        outputArea.setText(
                "BFS Traversal (Level Order):\n" +
                        "Recorrido BFS (Por niveles):\n\n" +
                        result
        );
    }
}
