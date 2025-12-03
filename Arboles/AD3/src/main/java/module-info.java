module com.eduardosystems.ad3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ad3 to javafx.fxml;
    exports com.eduardosystems.ad3;
    exports com.eduardosystems.ad3.controller;
    opens com.eduardosystems.ad3.controller to javafx.fxml;
}