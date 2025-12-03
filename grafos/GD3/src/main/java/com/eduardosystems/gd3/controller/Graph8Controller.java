package com.eduardosystems.gd3.controller;

import com.eduardosystems.gd3.entity.Graph8;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for Graph Exercise #8 (Dynamic BFS)
 * Controlador para Ejercicio de Grafo #8 (BFS dinámico)
 */
public class Graph8Controller {

    @FXML
    private TextField vertexField; // Add vertex
    @FXML
    private TextField v1Field;     // Edge 1
    @FXML
    private TextField v2Field;     // Edge 2
    @FXML
    private TextField startField;  // BFS start node

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private Graph8 graph;

    @FXML
    public void initialize() {
        graph = new Graph8();
        infoLabel.setText("Dynamic Graph Ready / Grafo Dinámico Listo");
        outputArea.setText("Add vertices and edges.\nAgrega vértices y aristas.");
    }

    /** Adds a vertex */
    @FXML
    private void handleAddVertex() {
        String v = vertexField.getText().trim();

        if (v.isEmpty()) {
            outputArea.setText("Enter a vertex.\nIngresa un vértice.");
            return;
        }

        graph.addVertex(v);
        outputArea.setText("Vertex added: " + v + "\nVértice agregado.");
        vertexField.clear();
    }

    /** Adds an edge */
    @FXML
    private void handleAddEdge() {
        String v1 = v1Field.getText().trim();
        String v2 = v2Field.getText().trim();

        if (v1.isEmpty() || v2.isEmpty()) {
            outputArea.setText("Enter both vertices.\nIngresa ambos vértices.");
            return;
        }

        graph.addEdge(v1, v2);
        outputArea.setText("Edge added: " + v1 + " - " + v2 + "\nArista agregada.");

        v1Field.clear();
        v2Field.clear();
    }

    /** Runs BFS */
    @FXML
    private void handleBFS() {
        String start = startField.getText().trim();

        if (start.isEmpty()) {
            outputArea.setText("Enter start vertex.\nIngresa vértice de inicio.");
            return;
        }

        String result = graph.bfs(start);

        outputArea.setText(
                "BFS Traversal:\n" +
                        "Recorrido BFS:\n\n" +
                        result
        );
    }

    /** Show graph */
    @FXML
    private void handleShow() {
        outputArea.setText(graph.describeGraph());
    }
}
