module com.eduardosystems.ae2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ae2 to javafx.fxml;
    exports com.eduardosystems.ae2;
    exports com.eduardosystems.ae2.controller;
    opens com.eduardosystems.ae2.controller to javafx.fxml;
}