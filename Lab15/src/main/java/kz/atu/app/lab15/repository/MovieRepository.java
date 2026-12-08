package kz.atu.app.lab15.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import kz.atu.app.lab15.model.Movie;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MovieRepository {
    private final Path dataFile;
    private final Gson gson;

    public MovieRepository() {
        Path dataDir = Path.of(System.getProperty("user.home"), ".movie-catalog");
        try {
            Files.createDirectories(dataDir);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось создать папку данных", e);
        }
        this.dataFile = dataDir.resolve("movies.json");
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public List<Movie> loadAll() {
        if (!Files.exists(dataFile)) {
            return createDefaultMovies();
        }
        try {
            String json = Files.readString(dataFile, StandardCharsets.UTF_8);
            Type listType = new TypeToken<ArrayList<Movie>>() {}.getType();
            List<Movie> movies = gson.fromJson(json, listType);
            return movies != null ? movies : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public void saveAll(List<Movie> movies) {
        try {
            String json = gson.toJson(movies);
            Files.writeString(dataFile, json, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка сохранения файла", e);
        }
    }

    private List<Movie> createDefaultMovies() {
        List<Movie> defaults = new ArrayList<>();
        defaults.add(new Movie("1", "Интерстеллар", "Фантастика", 2014, 8.7));
        defaults.add(new Movie("2", "Начало", "Триллер", 2010, 8.8));
        defaults.add(new Movie("3", "Зеленая миля", "Драма", 1999, 9.1));
        saveAll(defaults);
        return defaults;
    }
}
