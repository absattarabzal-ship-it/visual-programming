package service;

import model.Film;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class FilmService {
    private final ObservableList<Film> films = FXCollections.observableArrayList();

    public FilmService() {
        generateDefaultFilms();
    }

    public ObservableList<Film> getFilms() {
        return films;
    }

    public void addFilm(String title, String genre, int year, double rating, String posterPath, String audioLang, String subtitleLang) {
        if (title == null || title.trim().isEmpty()) return;
        films.add(new Film(title, genre, year, rating, posterPath, audioLang, subtitleLang));
    }

    public void generateDefaultFilms() {
        films.clear();

        // Фильмы Marvel и DC
        films.add(new Film("Мстители: Финал", "Фантастика / Боевик", 2019, 8.4, "posters/avengers.jpg", "Русский, Английский", "Русские, Английские"));
        films.add(new Film("Темный рыцарь", "Боевик / Драма", 2008, 9.0, "posters/dark_knight.jpg", "Русский, Английский", "Русские"));
        films.add(new Film("Человек-паук: Паутина вселенных", "Анимация / Фантастика", 2023, 8.7, "posters/spiderverse.jpg", "Русский, Английский, Казахский", "Русские, Английские"));
        films.add(new Film("Джокер", "Драма / КРИМИНАЛ", 2019, 8.5, "posters/joker.jpg", "Русский", "Русские"));
        films.add(new Film("Стражи Галактики. Часть 3", "Фантастика / Комедия", 2023, 8.0, "posters/gotg3.jpg", "Русский, Английский", "Русские, Английские"));
        films.add(new Film("Бэтмен", "Драма / Детектив", 2022, 7.8, "posters/batman.jpg", "Русский, Английский", "Русские"));
    }
}