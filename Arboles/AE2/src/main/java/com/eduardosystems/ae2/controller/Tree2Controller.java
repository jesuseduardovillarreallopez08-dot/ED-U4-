package com.eduardosystems.ae2.controller;

import com.eduardosystems.ae2.entity.BinaryTree2;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;

/**
 * Controller for the PREORDER tree #2 view.
 * Controlador para la vista del árbol PREORDER #2.
 */
public class Tree2Controller {

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    // Model instance / Instancia del modelo
    private BinaryTree2 tree;

    /**
     * Called after FXML is loaded.
     * Llamado después de cargar el FXML.
     */
    @FXML
    public void initialize() {
        tree = new BinaryTree2();

        infoLabel.setText("Static Tree #2 Ready / Árbol Estático #2 Listo");
        outputArea.setText("Press PREORDER.\nPresiona PREORDER.");
    }

    /**
     * Handles PREORDER button.
     * Maneja el botón PREORDER.
     */
    @FXML
    private void handlePreorder() {
        String result = tree.getPreorder();
        outputArea.setText(
                "PREORDER Traversal (Root → Left → Right):\n" +
                        "Recorrido PREORDER (Raíz → Izquierda → Derecha):\n\n" +
                        result
        );
    }
}
