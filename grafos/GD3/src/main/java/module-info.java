module com.eduardosystems.gd3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.gd3 to javafx.fxml;
    exports com.eduardosystems.gd3;
    exports com.eduardosystems.gd3.controller;
    opens com.eduardosystems.gd3.controller to javafx.fxml;
}