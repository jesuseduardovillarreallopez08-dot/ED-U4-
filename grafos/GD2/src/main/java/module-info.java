module com.eduardosystems.gd2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eduardosystems.gd2 to javafx.fxml;
    exports com.eduardosystems.gd2;
    exports com.eduardosystems.gd2.controller;
    opens com.eduardosystems.gd2.controller to javafx.fxml;
}