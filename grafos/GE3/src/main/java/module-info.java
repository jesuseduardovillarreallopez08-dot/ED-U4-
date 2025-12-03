module com.eduardosystems.ge3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ge3 to javafx.fxml;
    exports com.eduardosystems.ge3;
    exports com.eduardosystems.ge3.controller;
    opens com.eduardosystems.ge3.controller to javafx.fxml;
}