package com.eduardosystems.ad2.controller;

import com.eduardosystems.ad2.entity.BinaryTree7;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for dynamic PREORDER tree (#7).
 * Controlador para árbol dinámico PREORDER (#7).
 */
public class Tree7Controller {

    @FXML
    private TextField inputField;

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private BinaryTree7 tree;

    @FXML
    public void initialize() {
        tree = new BinaryTree7();
        infoLabel.setText("Dynamic Tree #7 Ready / Árbol Dinámico #7 Listo");
        outputArea.setText("Insert values to build the tree.\nInserta valores para construir el árbol.");
    }

    /**
     * Handles insertion of a value.
     * Maneja la inserción de un valor.
     */
    @FXML
    private void handleInsert() {
        String value = inputField.getText().trim();

        if (value.isEmpty()) {
            outputArea.setText("Enter a value first.\nIngresa un valor primero.");
            return;
        }

        tree.insert(value);
        outputArea.setText("Inserted: " + value + "\nInsertado: " + value);
        inputField.clear();
    }

    /**
     * Shows PREORDER traversal.
     * Muestra el recorrido PREORDER.
     */
    @FXML
    private void handlePreorder() {
        String result = tree.getPreorder();
        outputArea.setText(
                "PREORDER (Root → Left → Right):\n" +
                        "PREORDER (Raíz → Izquierda → Derecha):\n\n" +
                        result
        );
    }
}
