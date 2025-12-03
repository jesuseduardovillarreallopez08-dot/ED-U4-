package com.eduardosystems.gd5.controller;

import com.eduardosystems.gd5.entity.Graph10;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for Graph Exercise #10 (Dynamic DFS POSTORDER)
 * Controlador para Ejercicio de Grafo #10 (DFS POSTORDER dinámico)
 */
public class Graph10Controller {

    @FXML
    private TextField vertexField; // Add vertex
    @FXML
    private TextField v1Field;     // Edge vertex 1
    @FXML
    private TextField v2Field;     // Edge vertex 2
    @FXML
    private TextField startField;  // Start DFS

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private Graph10 graph;

    @FXML
    public void initialize() {
        graph = new Graph10();
        infoLabel.setText("Dynamic Graph Ready / Grafo Dinámico Listo");
        outputArea.setText("Add vertices and edges.\nAgrega vértices y aristas.");
    }

    /** Add vertex */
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

    /** Add edge */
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

    /** Run DFS POSTORDER */
    @FXML
    private void handleDFSPost() {
        String start = startField.getText().trim();

        if (start.isEmpty()) {
            outputArea.setText("Enter start vertex.\nIngresa vértice inicial.");
            return;
        }

        String result = graph.dfsPostorder(start);

        outputArea.setText(
                "DFS POSTORDER:\n" +
                        "DFS POSTORDER:\n\n" +
                        result
        );
    }

    /** Show adjacency list */
    @FXML
    private void handleShow() {
        outputArea.setText(graph.describeGraph());
    }
}
