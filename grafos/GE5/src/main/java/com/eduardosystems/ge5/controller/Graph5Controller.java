package com.eduardosystems.ge5.controller;

import com.eduardosystems.ge5.entity.Graph5;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

/**
 * Controller for Graph Exercise #5 (DFS POSTORDER)
 * Controlador para Ejercicio de Grafo #5 (DFS POSTORDER)
 */
public class Graph5Controller {

    @FXML
    private Label infoLabel;

    @FXML
    private TextArea outputArea;

    private Graph5 graph;

    @FXML
    public void initialize() {
        graph = new Graph5();
        infoLabel.setText("Static Graph Loaded / Grafo Estático Cargado");
        outputArea.setText(graph.describeGraph());
    }

    /**
     * Runs DFS POSTORDER from Q.
     * Ejecuta DFS POSTORDER empezando en Q.
     */
    @FXML
    private void handleDFSPost() {
        String result = graph.dfsPostorder("Q");

        outputArea.setText(
                "DFS POSTORDER (Children → Visit):\n" +
                        "DFS POSTORDER (Hijos → Visitar):\n\n" +
                        result
        );
    }
}
