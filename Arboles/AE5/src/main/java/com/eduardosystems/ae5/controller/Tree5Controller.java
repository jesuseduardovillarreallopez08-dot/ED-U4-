package com.eduardosystems.ae5.controller;

import com.eduardosystems.ae5.entity.BinaryTree5;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

/**
 * Controller for POSTORDER exercise #5.
 * Controlador para ejercicio #5 (POSTORDER).
 */
public class Tree5Controller {

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    private BinaryTree5 tree;

    /**
     * Runs after FXML loads.
     * Se ejecuta después de cargar el FXML.
     */
    @FXML
    public void initialize() {
        tree = new BinaryTree5();
        infoLabel.setText("Static Tree #5 Ready / Árbol Estático #5 Listo");
        outputArea.setText("Press POSTORDER.\nPresiona POSTORDER.");
    }

    /**
     * Handles POSTORDER button.
     * Maneja el botón POSTORDER.
     */
    @FXML
    private void handlePostorder() {
        String result = tree.getPostorder();
        outputArea.setText(
                "POSTORDER Traversal (Left → Right → Root):\n" +
                        "Recorrido POSTORDER (Izquierda → Derecha → Raíz):\n\n" +
                        result
        );
    }
}
