module com.eduardosystems.ae5 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ae5 to javafx.fxml;
    exports com.eduardosystems.ae5;
    exports com.eduardosystems.ae5.controller;
    opens com.eduardosystems.ae5.controller to javafx.fxml;
}