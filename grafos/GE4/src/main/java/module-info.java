module com.eduardosystems.ge4 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ge4 to javafx.fxml;
    exports com.eduardosystems.ge4;
    exports com.eduardosystems.ge4.controller;
    opens com.eduardosystems.ge4.controller to javafx.fxml;
}