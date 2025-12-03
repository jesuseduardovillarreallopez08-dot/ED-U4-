module com.eduardosystems.ge1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ge1 to javafx.fxml;
    exports com.eduardosystems.ge1;
    exports com.eduardosystems.ge1.controller;
    opens com.eduardosystems.ge1.controller to javafx.fxml;
}