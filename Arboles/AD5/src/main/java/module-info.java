module com.eduardosystems.ad5 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.ad5 to javafx.fxml;
    exports com.eduardosystems.ad5;
    exports com.eduardosystems.ad5.controller;
    opens com.eduardosystems.ad5.controller to javafx.fxml;
}