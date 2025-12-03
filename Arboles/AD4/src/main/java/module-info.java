module com.eduardosystems.ad4 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ad4 to javafx.fxml;
    exports com.eduardosystems.ad4;
    exports com.eduardosystems.ad4.controller;
    opens com.eduardosystems.ad4.controller to javafx.fxml;
}