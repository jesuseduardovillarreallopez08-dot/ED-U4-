package com.eduardosystems.ae4.controller;

import com.eduardosystems.ae4.entity.BinaryTree4;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

/**
 * Controller for INORDER exercise #4.
 * Controlador para el ejercicio #4 (INORDER).
 */
public class Tree4Controller {

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private BinaryTree4 tree;

    /**
     * Runs after FXML loads.
     * Se ejecuta después de cargar el FXML.
     */
    @FXML
    public void initialize() {
        tree = new BinaryTree4();
        infoLabel.setText("Static Tree #4 Ready / Árbol Estático #4 Listo");
        outputArea.setText("Press INORDER.\nPresiona INORDER.");
    }

    /**
     * Handles INORDER button.
     * Maneja el botón INORDER.
     */
    @FXML
    private void handleInorder() {
        String result = tree.getInorder();
        outputArea.setText(
                "INORDER Traversal (Left → Root → Right):\n" +
                        "Recorrido INORDER (Izquierda → Raíz → Derecha):\n\n" +
                        result
        );
    }
}
