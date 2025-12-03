module com.eduardosystems.ad1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ad1 to javafx.fxml;
    exports com.eduardosystems.ad1;
    exports com.eduardosystems.ad1.controller;
    opens com.eduardosystems.ad1.controller to javafx.fxml;
}