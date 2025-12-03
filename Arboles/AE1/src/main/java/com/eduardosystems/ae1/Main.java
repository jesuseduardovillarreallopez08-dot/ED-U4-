package com.eduardosystems.ae1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main class that launches the JavaFX application.
 * Clase principal que lanza la aplicación JavaFX.
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("tree-view.fxml")
        );

        Scene scene = new Scene(loader.load(), 520, 300);

        stage.setTitle("Static Tree PREORDER");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
