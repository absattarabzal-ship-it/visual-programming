package kz.atu.app.lab15.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import kz.atu.app.lab15.MainApp;
import kz.atu.app.lab15.model.Movie;
import kz.atu.app.lab15.service.MovieService;

import java.io.IOException;

public class MainController {
    @FXML private TextField searchField;
    @FXML private ComboBox<String> genreFilterBox;
    @FXML private TableView<Movie> movieTable;
    @FXML private TableColumn<Movie, String> titleColumn;
    @FXML private TableColumn<Movie, String> genreColumn;
    @FXML private TableColumn<Movie, Integer> yearColumn;
    @FXML private TableColumn<Movie, Double> ratingColumn;

    @FXML private TextField titleInput;
    @FXML private TextField genreInput;
    @FXML private TextField yearInput;
    @FXML private TextField ratingInput;

    private final MovieService movieService = new MovieService();

    @FXML
    public void initialize() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));
        yearColumn.setCellValueFactory(new PropertyValueFactory<>("year"));
        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));

        genreFilterBox.setItems(FXCollections.observableArrayList(
                "Все жанры", "Фантастика", "Драма", "Триллер", "Комедия", "Боевик"
        ));
        genreFilterBox.setValue("Все жанры");

        movieTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                titleInput.setText(newVal.getTitle());
                genreInput.setText(newVal.getGenre());
                yearInput.setText(String.valueOf(newVal.getYear()));
                ratingInput.setText(String.valueOf(newVal.getRating()));
            }
        });

        refreshTable();
    }

    @FXML
    private void onFilterChanged() {
        refreshTable();
    }

    @FXML
    private void onAddClicked() {
        try {
            movieService.add(titleInput.getText(), genreInput.getText(), yearInput.getText(), ratingInput.getText());
            clearInputs();
            refreshTable();
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    private void onUpdateClicked() {
        try {
            Movie selected = movieTable.getSelectionModel().getSelectedItem();
            movieService.update(selected, titleInput.getText(), genreInput.getText(), yearInput.getText(), ratingInput.getText());
            clearInputs();
            refreshTable();
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    private void onDeleteClicked() {
        try {
            Movie selected = movieTable.getSelectionModel().getSelectedItem();
            movieService.delete(selected);
            clearInputs();
            refreshTable();
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    private void onClearClicked() {
        clearInputs();
        movieTable.getSelectionModel().clearSelection();
    }

    @FXML
    private void onOpenAboutClicked() throws IOException {
        FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("about-view.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setTitle("О программе");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(new Scene(root));
        stage.showAndWait();
    }

    private void refreshTable() {
        movieTable.setItems(FXCollections.observableArrayList(
                movieService.search(searchField.getText(), genreFilterBox.getValue())
        ));
    }

    private void clearInputs() {
        titleInput.clear();
        genreInput.clear();
        yearInput.clear();
        ratingInput.clear();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка ввода");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
