module com.example.lab_11 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.lab_11 to javafx.graphics, javafx.fxml;
    opens controller to javafx.fxml;
    opens model to javafx.base;

    exports com.example.lab_11;
    exports controller;
    exports model;
    exports service;
}