package com.example.lab_11;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class FilmApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Ищем FXML в той же папке ресурсов, что и пакет класса
        FXMLLoader fxmlLoader = new FXMLLoader(FilmApplication.class.getResource("film-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 760, 540);

        // Подключаем стили
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.setTitle("Каталог фильмов");
        stage.setScene(scene);
        stage.show();
    }
}