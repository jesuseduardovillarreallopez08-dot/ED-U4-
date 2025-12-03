package com.eduardosystems.gd4.controller;

import com.eduardosystems.gd4.entity.Graph9;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for Graph Exercise #9 (Dynamic BFS)
 * Controlador para Ejercicio de Grafo #9 (BFS dinámico)
 */
public class Graph9Controller {

    @FXML
    private TextField vertexField; // add vertex
    @FXML
    private TextField v1Field;     // add edge
    @FXML
    private TextField v2Field;     // add edge
    @FXML
    private TextField startField;  // BFS start

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private Graph9 graph;

    @FXML
    public void initialize() {
        graph = new Graph9();
        infoLabel.setText("Dynamic Graph Ready / Grafo Dinámico Listo");
        outputArea.setText("Insert vertices and edges.\nInserta vértices y aristas.");
    }

    /** Add vertex */
    @FXML
    private void handleAddVertex() {
        String v = vertexField.getText().trim();

        if (v.isEmpty()) {
            outputArea.setText("Enter vertex.\nIngresa un vértice.");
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

    /** Run BFS */
    @FXML
    private void handleBFS() {
        String start = startField.getText().trim();

        if (start.isEmpty()) {
            outputArea.setText("Enter start vertex.\nIngresa vértice inicial.");
            return;
        }

        String result = graph.bfs(start);

        outputArea.setText(
                "BFS Traversal:\nRecorrido BFS:\n\n" + result
        );
    }

    /** Show graph adjacency list */
    @FXML
    private void handleShowGraph() {
        outputArea.setText(graph.describeGraph());
    }
}
