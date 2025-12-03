package com.eduardosystems.ad1.controller;

import com.eduardosystems.ad1.entity.BinaryTree6;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controller for dynamic PREORDER tree (#6).
 * Controlador para árbol dinámico PREORDER (#6).
 */
public class Tree6Controller {

    @FXML
    private TextField inputField;

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private BinaryTree6 tree;

    @FXML
    public void initialize() {
        tree = new BinaryTree6();
        infoLabel.setText("Dynamic Tree Ready / Árbol Dinámico Listo");
        outputArea.setText("Insert values to build the tree.\nInserta valores para construir el árbol.");
    }

    /**
     * Inserts a new value into the tree.
     * Inserta un nuevo valor en el árbol.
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
     * Displays the PREORDER traversal.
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
