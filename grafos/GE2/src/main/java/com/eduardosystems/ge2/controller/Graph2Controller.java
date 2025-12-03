package com.eduardosystems.ge2.controller;

import com.eduardosystems.ge2.entity.Graph2;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

/**
 * Controller for Graph Exercise #2 (DFS PREORDER)
 * Controlador para Ejercicio de Grafo #2 (DFS PREORDER)
 */
public class Graph2Controller {

    @FXML
    private Label infoLabel;

    @FXML
    private TextArea outputArea;

    private Graph2 graph;

    @FXML
    public void initialize() {
        graph = new Graph2();
        infoLabel.setText("Static Graph Loaded / Grafo Estático Cargado");
        outputArea.setText(graph.describeGraph());
    }

    @FXML
    private void handleDFS() {
        String result = graph.dfsPreorder("H");

        outputArea.setText(
                "DFS PREORDER (Visit → Neighbors):\n" +
                        "DFS PREORDER (Visitar → Vecinos):\n\n" +
                        result
        );
    }
}
