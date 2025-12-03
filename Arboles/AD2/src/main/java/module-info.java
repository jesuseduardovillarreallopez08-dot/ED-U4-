module com.eduardosystems.ad2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ad2 to javafx.fxml;
    exports com.eduardosystems.ad2;
    exports com.eduardosystems.ad2.controller;
    opens com.eduardosystems.ad2.controller to javafx.fxml;
}