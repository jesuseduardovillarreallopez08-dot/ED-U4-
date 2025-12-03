package com.eduardosystems.ge4.controller;

import com.eduardosystems.ge4.entity.Graph4;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

/**
 * Controller for Graph Exercise #4 (BFS)
 * Controlador para el Ejercicio de Grafo #4 (BFS)
 */
public class Graph4Controller {

    @FXML
    private Label infoLabel;

    @FXML
    private TextArea outputArea;

    private Graph4 graph;

    @FXML
    public void initialize() {
        graph = new Graph4();
        infoLabel.setText("Static Graph Loaded / Grafo Estático Cargado");
        outputArea.setText(graph.describeGraph());
    }

    /**
     * Runs BFS starting at X.
     * Ejecuta BFS comenzando en X.
     */
    @FXML
    private void handleBFS() {
        String result = graph.bfs("X");

        outputArea.setText(
                "BFS Traversal (Level Order):\n" +
                        "Recorrido BFS (Por niveles):\n\n" +
                        result
        );
    }
}
