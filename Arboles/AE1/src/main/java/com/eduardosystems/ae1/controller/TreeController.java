package com.eduardosystems.ae1.controller;

import com.eduardosystems.ae1.entity.BinaryTree;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;

/**
 * Controller for handling UI events of the preorder tree example.
 * Controlador para manejar eventos de UI del ejemplo de árbol PREORDER.
 */
public class TreeController {

    @FXML
    private TextArea outputArea;

    @FXML
    private Label infoLabel;

    // Model instance / Instancia del modelo
    private BinaryTree tree;

    /**
     * Called automatically after loading FXML.
     * Llamado automáticamente después de cargar FXML.
     */
    @FXML
    public void initialize() {
        tree = new BinaryTree();

        infoLabel.setText("Static Tree Ready / Árbol estático listo");
        outputArea.setText("Press the PREORDER button.\nPresiona el botón PREORDER.");
    }

    /**
     * Handles PREORDER button click.
     * Maneja el clic del botón PREORDER.
     */
    @FXML
    private void handlePreorder() {
        String result = tree.getPreorder();
        outputArea.setText(
                "PREORDER traversal (Root → Left → Right):\n" +
                        "Recorrido PREORDER (Raíz → Izquierda → Derecha):\n\n" +
                        result
        );
    }
}
