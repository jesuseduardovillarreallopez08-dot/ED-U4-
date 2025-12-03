module com.eduardosystems.ae4 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ae4 to javafx.fxml;
    exports com.eduardosystems.ae4;
    exports com.eduardosystems.ae4.controller;
    opens com.eduardosystems.ae4.controller to javafx.fxml;
}