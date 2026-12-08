package kz.atu.app.lab15.service;

import kz.atu.app.lab15.model.Movie;
import kz.atu.app.lab15.repository.MovieRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class MovieService {
    private final MovieRepository repository;
    private final List<Movie> movies;

    public MovieService() {
        this.repository = new MovieRepository();
        this.movies = repository.loadAll();
    }

    public List<Movie> getAll() {
        return movies;
    }

    public List<Movie> search(String query, String genreFilter) {
        return movies.stream()
                .filter(m -> query == null || query.isBlank() ||
                        m.getTitle().toLowerCase().contains(query.toLowerCase()))
                .filter(m -> genreFilter == null || genreFilter.equals("Все жанры") ||
                        m.getGenre().equalsIgnoreCase(genreFilter))
                .collect(Collectors.toList());
    }

    public void add(String title, String genre, String yearStr, String ratingStr) {
        validate(title, genre, yearStr, ratingStr);
        Movie movie = new Movie(
                UUID.randomUUID().toString(),
                title.trim(),
                genre.trim(),
                Integer.parseInt(yearStr.trim()),
                Double.parseDouble(ratingStr.trim())
        );
        movies.add(movie);
        repository.saveAll(movies);
    }

    public void update(Movie movie, String title, String genre, String yearStr, String ratingStr) {
        if (movie == null) throw new IllegalArgumentException("Выберите фильм для изменения");
        validate(title, genre, yearStr, ratingStr);
        movie.setTitle(title.trim());
        movie.setGenre(genre.trim());
        movie.setYear(Integer.parseInt(yearStr.trim()));
        movie.setRating(Double.parseDouble(ratingStr.trim()));
        repository.saveAll(movies);
    }

    public void delete(Movie movie) {
        if (movie == null) throw new IllegalArgumentException("Выберите фильм для удаления");
        movies.remove(movie);
        repository.saveAll(movies);
    }

    private void validate(String title, String genre, String yearStr, String ratingStr) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Введите название фильма");
        if (genre == null || genre.isBlank()) throw new IllegalArgumentException("Введите жанр");
        int year;
        double rating;
        try {
            year = Integer.parseInt(yearStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Год должен быть целым числом");
        }
        if (year < 1888 || year > 2030) throw new IllegalArgumentException("Укажите корректный год (1888–2030)");

        try {
            rating = Double.parseDouble(ratingStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Рейтинг должен быть числом (например, 8.5)");
        }
        if (rating < 0.0 || rating > 10.0) throw new IllegalArgumentException("Рейтинг должен быть от 0 до 10");
    }
}
