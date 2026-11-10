package model;

import javafx.beans.property.*;

public class Film {
    private final StringProperty title;
    private final StringProperty genre;
    private final IntegerProperty year;
    private final DoubleProperty rating;
    private final StringProperty posterPath;    // Путь к картинке-обложке
    private final StringProperty audioLang;     // Текущая озвучка
    private final StringProperty subtitleLang;  // Текущие субтитры

    public Film(String title, String genre, int year, double rating, String posterPath, String audioLang, String subtitleLang) {
        this.title = new SimpleStringProperty(title);
        this.genre = new SimpleStringProperty(genre);
        this.year = new SimpleIntegerProperty(year);
        this.rating = new SimpleDoubleProperty(rating);
        this.posterPath = new SimpleStringProperty(posterPath);
        this.audioLang = new SimpleStringProperty(audioLang);
        this.subtitleLang = new SimpleStringProperty(subtitleLang);
    }

    // Геттеры, сеттеры и свойства
    public String getTitle() { return title.get(); }
    public StringProperty titleProperty() { return title; }

    public String getGenre() { return genre.get(); }
    public StringProperty genreProperty() { return genre; }

    public int getYear() { return year.get(); }
    public IntegerProperty yearProperty() { return year; }

    public double getRating() { return rating.get(); }
    public DoubleProperty ratingProperty() { return rating; }

    public String getPosterPath() { return posterPath.get(); }
    public StringProperty posterPathProperty() { return posterPath; }

    public String getAudioLang() { return audioLang.get(); }
    public void setAudioLang(String audioLang) { this.audioLang.set(audioLang); }
    public StringProperty audioLangProperty() { return audioLang; }

    public String getSubtitleLang() { return subtitleLang.get(); }
    public void setSubtitleLang(String subtitleLang) { this.subtitleLang.set(subtitleLang); }
    public StringProperty subtitleLangProperty() { return subtitleLang; }
}