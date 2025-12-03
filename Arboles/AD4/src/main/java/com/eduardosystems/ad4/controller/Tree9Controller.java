package com.eduardosystems.ad4.controller;

import com.eduardosystems.ad4.entity.BinaryTree9;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for dynamic INORDER tree (#9).
 * Controlador para el árbol dinámico INORDER (#9).
 */
public class Tree9Controller {

    @FXML
    private TextField inputField;

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private BinaryTree9 tree;

    @FXML
    public void initialize() {
        tree = new BinaryTree9();

        infoLabel.setText("Dynamic Tree #9 Ready / Árbol Dinámico #9 Listo");
        outputArea.setText("Insert values to build the tree.\nInserta valores para construir el árbol.");
    }

    /**
     * Inserts user value into the tree.
     * Inserta el valor ingresado en el árbol.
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
     * Shows INORDER traversal.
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
