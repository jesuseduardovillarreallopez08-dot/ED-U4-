module com.eduardosystems.ae3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ae3 to javafx.fxml;
    exports com.eduardosystems.ae3;
    exports com.eduardosystems.ae3.controller;
    opens com.eduardosystems.ae3.controller to javafx.fxml;
}