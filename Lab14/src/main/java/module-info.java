module kz.atu.lab14 {
    requires javafx.controls;
    requires javafx.fxml;

    opens kz.atu.lab14 to javafx.fxml;
    exports kz.atu.lab14;
}