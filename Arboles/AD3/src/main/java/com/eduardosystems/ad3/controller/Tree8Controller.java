package com.eduardosystems.ad3.controller;

import com.eduardosystems.ad3.entity.BinaryTree8;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for dynamic INORDER tree (#8).
 * Controlador para árbol dinámico INORDER (#8).
 */
public class Tree8Controller {

    @FXML
    private TextField inputField;

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private BinaryTree8 tree;

    @FXML
    public void initialize() {
        tree = new BinaryTree8();

        infoLabel.setText("Dynamic Tree #8 Ready / Árbol Dinámico #8 Listo");
        outputArea.setText("Insert values to build the tree.\nInserta valores para construir el árbol.");
    }

    /**
     * Inserts value into tree.
     * Inserta valor en el árbol.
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
     * Displays INORDER traversal.
     * Muestra el recorrido INORDER.
     */
    @FXML
    private void handleInorder() {
        String result = tree.getInorder();
        outputArea.setText(
                "INORDER (Left → Root → Right):\n" +
                        "INORDER (Izquierda → Raíz → Derecha):\n\n" +
                        result
        );
    }
}
