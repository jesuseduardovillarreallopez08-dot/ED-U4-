module com.eduardosystems.gd4 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.gd4 to javafx.fxml;
    exports com.eduardosystems.gd4;
    exports com.eduardosystems.gd4.controller;
    opens com.eduardosystems.gd4.controller to javafx.fxml;
}