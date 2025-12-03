module com.eduardosystems.gd5 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.gd5 to javafx.fxml;
    exports com.eduardosystems.gd5;
    exports com.eduardosystems.gd5.controller;
    opens com.eduardosystems.gd5.controller to javafx.fxml;
}