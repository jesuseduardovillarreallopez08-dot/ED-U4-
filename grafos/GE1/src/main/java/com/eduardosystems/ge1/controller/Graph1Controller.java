package com.eduardosystems.ge1.controller;

import com.eduardosystems.ge1.entity.Graph1;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

/**
 * Controller for Graph Exercise #1 (DFS PREORDER).
 * Controlador para Ejercicio de Grafo #1 (DFS PREORDER).
 */
public class Graph1Controller {

    @FXML
    private Label infoLabel;

    @FXML
    private TextArea outputArea;

    private Graph1 graph;

    @FXML
    public void initialize() {
        graph = new Graph1();
        infoLabel.setText("Static Graph Loaded / Grafo Estático Cargado");
        outputArea.setText(graph.describeGraph());
    }

    /**
     * Runs DFS PREORDER starting at vertex A.
     * Ejecuta DFS PREORDER empezando en A.
     */
    @FXML
    private void handleDFS() {
        String result = graph.dfsPreorder("A");

        outputArea.setText(
                "DFS PREORDER (Visit → Neighbors):\n" +
                        "DFS PREORDER (Visitar → Vecinos):\n\n" +
                        result
        );
    }
}
