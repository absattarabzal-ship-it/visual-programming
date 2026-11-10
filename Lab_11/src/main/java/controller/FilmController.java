package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.Film;
import service.FilmService;

public class FilmController {

    @FXML private TableView<Film> filmTable;
    @FXML private TableColumn<Film, String> titleColumn;
    @FXML private TableColumn<Film, String> genreColumn;
    @FXML private TableColumn<Film, Integer> yearColumn;
    @FXML private TableColumn<Film, Double> ratingColumn;

    @FXML private TextField titleField;
    @FXML private TextField genreField;
    @FXML private TextField yearField;
    @FXML private TextField ratingField;

    // Новые элементы для постеров и языков
    @FXML private ImageView posterImageView;
    @FXML private ComboBox<String> audioComboBox;
    @FXML private ComboBox<String> subtitleComboBox;

    private final FilmService filmService = new FilmService();

    @FXML
    public void initialize() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));
        yearColumn.setCellValueFactory(new PropertyValueFactory<>("year"));
        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));

        filmTable.setItems(filmService.getFilms());

        // Заполняем варианты языков в ComboBox
        audioComboBox.getItems().addAll("Русский", "Английский", "Дубляж (KZ)", "Оригинал");
        subtitleComboBox.getItems().addAll("Без субтитров", "Русские", "Английские", "Казахские");

        // Отслеживаем выбор фильма в таблице, чтобы обновить постер и настройки
        filmTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                showFilmDetails(newValue);
            }
        });
    }

    private void showFilmDetails(Film film) {
        // Устанавливаем доступные языки из модели или дефолтные
        audioComboBox.setValue("Русский");
        subtitleComboBox.setValue("Без субтитров");

        // Загрузка постера (если файл существует в ресурсах, иначе заглушка)
        try {
            String imagePath = getClass().getResource("/images/default_poster.jpg") != null
                    ? getClass().getResource("/images/default_poster.jpg").toExternalForm()
                    : null;
            if (imagePath != null) {
                posterImageView.setImage(new Image(imagePath));
            }
        } catch (Exception e) {
            posterImageView.setImage(null);
        }
    }

    @FXML
    private void handleSaveSettings() {
        Film selectedFilm = filmTable.getSelectionModel().getSelectedItem();
        if (selectedFilm != null) {
            String selectedAudio = audioComboBox.getValue();
            String selectedSub = subtitleComboBox.getValue();

            selectedFilm.setAudioLang(selectedAudio);
            selectedFilm.setSubtitleLang(selectedSub);

            // Можно вывести уведомление или залогировать выбор
            System.out.println("Сохранено для " + selectedFilm.getTitle() +
                    ": Аудио - " + selectedAudio + ", Субтитры - " + selectedSub);
        }
    }

    @FXML
    private void handleGenerateFilms() {
        filmService.generateDefaultFilms();
    }

    @FXML
    private void handleAddFilm() {
        try {
            String title = titleField.getText();
            String genre = genreField.getText();
            int year = Integer.parseInt(yearField.getText());
            double rating = Double.parseDouble(ratingField.getText());

            filmService.addFilm(title, genre, year, rating, "default.jpg", "Русский", "Русские");

            titleField.clear();
            genreField.clear();
            yearField.clear();
            ratingField.clear();
        } catch (NumberFormatException ignored) {}
    }

    @FXML
    private void handleDeleteFilm() {
        Film selectedFilm = filmTable.getSelectionModel().getSelectedItem();
        if (selectedFilm != null) {
            filmService.getFilms().remove(selectedFilm);
            posterImageView.setImage(null);
        }
    }
}