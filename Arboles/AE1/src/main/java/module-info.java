module com.eduardosystems.ae1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ae1 to javafx.fxml;
    exports com.eduardosystems.ae1;
    exports com.eduardosystems.ae1.controller;
    opens com.eduardosystems.ae1.controller to javafx.fxml;
}