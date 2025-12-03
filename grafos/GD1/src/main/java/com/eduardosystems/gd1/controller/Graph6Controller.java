package com.eduardosystems.gd1.controller;

import com.eduardosystems.gd1.entity.Graph6;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for Graph Exercise #6 (Dynamic DFS PREORDER)
 * Controlador para Ejercicio de Grafo #6 (DFS PREORDER dinámico)
 */
public class Graph6Controller {

    @FXML
    private TextField vertexField;

    @FXML
    private TextField v1Field;

    @FXML
    private TextField v2Field;

    @FXML
    private TextField startField;

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private Graph6 graph;

    @FXML
    public void initialize() {
        graph = new Graph6();
        infoLabel.setText("Dynamic Graph Ready / Grafo Dinámico Listo");
        outputArea.setText("Add vertices and edges.\nAgrega vértices y aristas.");
    }

    /**
     * Adds a vertex to the graph.
     * Agrega un vértice al grafo.
     */
    @FXML
    private void handleAddVertex() {
        String v = vertexField.getText().trim();
        if (v.isEmpty()) {
            outputArea.setText("Enter a vertex name.\nIngresa un nombre de vértice.");
            return;
        }

        graph.addVertex(v);
        outputArea.setText("Vertex added: " + v + "\nVértice agregado: " + v);
        vertexField.clear();
    }

    /**
     * Adds an edge between v1 and v2.
     * Agrega arista entre v1 y v2.
     */
    @FXML
    private void handleAddEdge() {
        String v1 = v1Field.getText().trim();
        String v2 = v2Field.getText().trim();

        if (v1.isEmpty() || v2.isEmpty()) {
            outputArea.setText("Enter two vertices.\nIngresa dos vértices.");
            return;
        }

        graph.addEdge(v1, v2);
        outputArea.setText("Edge added: " + v1 + " - " + v2 + "\nArista agregada.");
        v1Field.clear();
        v2Field.clear();
    }

    /**
     * Runs DFS PREORDER traversal.
     * Ejecuta DFS PREORDER.
     */
    @FXML
    private void handleDFS() {
        String start = startField.getText().trim();

        if (start.isEmpty()) {
            outputArea.setText("Enter start vertex.\nIngresa vértice de inicio.");
            return;
        }

        String result = graph.dfsPreorder(start);
        outputArea.setText("DFS PREORDER:\n" +
                "DFS PREORDER:\n\n" +
                result);
    }

    /**
     * Shows current graph.
     * Muestra el grafo actual.
     */
    @FXML
    private void handleShowGraph() {
        outputArea.setText(graph.describeGraph());
    }
}
