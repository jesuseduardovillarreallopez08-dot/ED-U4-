module com.eduardosystems.gd1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.gd1 to javafx.fxml;
    exports com.eduardosystems.gd1;
    exports com.eduardosystems.gd1.controller;
    opens com.eduardosystems.gd1.controller to javafx.fxml;
}