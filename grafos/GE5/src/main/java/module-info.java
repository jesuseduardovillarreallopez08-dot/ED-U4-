module com.eduardosystems.ge5 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ge5 to javafx.fxml;
    exports com.eduardosystems.ge5;
    exports com.eduardosystems.ge5.controller;
    opens com.eduardosystems.ge5.controller to javafx.fxml;
}