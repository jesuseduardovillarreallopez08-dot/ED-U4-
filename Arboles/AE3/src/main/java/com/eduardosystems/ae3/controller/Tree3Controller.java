package com.eduardosystems.ae3.controller;

import com.eduardosystems.ae3.entity.BinaryTree3;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

/**
 * Controller for INORDER exercise #3.
 * Controlador para ejercicio INORDER #3.
 */
public class Tree3Controller {

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    // Model instance / Instancia del modelo
    private BinaryTree3 tree;

    /**
     * Runs after loading FXML.
     * Se ejecuta después de cargar el FXML.
     */
    @FXML
    public void initialize() {
        tree = new BinaryTree3();

        infoLabel.setText("Static Tree #3 Ready / Árbol Estático #3 Listo");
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
