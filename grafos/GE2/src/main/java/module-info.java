module com.eduardosystems.ge2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ge2 to javafx.fxml;
    exports com.eduardosystems.ge2;
    exports com.eduardosystems.ge2.controller;
    opens com.eduardosystems.ge2.controller to javafx.fxml;
}