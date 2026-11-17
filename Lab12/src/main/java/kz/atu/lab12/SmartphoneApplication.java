package kz.atu.lab12;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SmartphoneApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                SmartphoneApplication.class.getResource("/kz/atu/lab12/smartphone-view.fxml"));
        // Увеличили окно для удобного отображения таблицы
        Scene scene = new Scene(fxmlLoader.load(), 1200, 700);
        stage.setTitle("Каталог смартфонов");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}