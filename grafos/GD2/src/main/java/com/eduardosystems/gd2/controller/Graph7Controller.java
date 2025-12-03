package com.eduardosystems.gd2.controller;

import com.eduardosystems.gd2.entity.Graph7;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for Graph Exercise #7 (Dynamic DFS PREORDER)
 * Controlador para Ejercicio de Grafo #7 (DFS PREORDER dinámico)
 */
public class Graph7Controller {

    @FXML
    private TextField vertexField; // Add vertex
    @FXML
    private TextField v1Field;     // Edge v1
    @FXML
    private TextField v2Field;     // Edge v2
    @FXML
    private TextField startField;  // DFS start

    @FXML
    private TextArea outputArea;
    @FXML
    private Label infoLabel;

    private Graph7 graph;

    @FXML
    public void initialize() {
        graph = new Graph7();
        infoLabel.setText("Dynamic Graph Ready / Grafo Dinámico Listo");
        outputArea.setText("Insert vertices and edges.\nInserta vértices y aristas.");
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

    /** Runs DFS PREORDER */
    @FXML
    private void handleDFS() {
        String start = startField.getText().trim();

        if (start.isEmpty()) {
            outputArea.setText("Enter start vertex.\nIngresa un vértice de inicio.");
            return;
        }

        String result = graph.dfsPreorder(start);

        outputArea.setText("DFS PREORDER:\n" +
                "DFS PREORDER:\n\n" +
                result);
    }

    /** Shows adjacency list */
    @FXML
    private void handleShow() {
        outputArea.setText(graph.describeGraph());
    }
}
