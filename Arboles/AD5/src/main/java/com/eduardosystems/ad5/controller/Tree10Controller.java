package com.eduardosystems.ad5.controller;

import com.eduardosystems.ad5.entity.BinaryTree10;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for dynamic POSTORDER tree (#10).
 * Controlador para árbol dinámico POSTORDER (#10).
 */
public class Tree10Controller {

    @FXML
    private TextField inputField;

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private BinaryTree10 tree;

    @FXML
    public void initialize() {
        tree = new BinaryTree10();

        infoLabel.setText("Dynamic Tree #10 Ready / Árbol Dinámico #10 Listo");
        outputArea.setText("Insert values to build the tree.\nInserta valores para construir el árbol.");
    }

    /**
     * Inserts a value into the tree.
     * Inserta un valor en el árbol.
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
     * Shows POSTORDER traversal.
     * Muestra el recorrido POSTORDER.
     */
    @FXML
    private void handlePostorder() {
        String result = tree.getPostorder();
        outputArea.setText(
                "POSTORDER (Left → Right → Root):\n" +
                        "POSTORDER (Izquierda → Derecha → Raíz):\n\n" +
                        result
        );
    }
}
