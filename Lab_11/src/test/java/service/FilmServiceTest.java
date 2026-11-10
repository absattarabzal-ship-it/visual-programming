package service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FilmServiceTest {

    @Test
    void shouldAddFilmSuccessfully() {
        FilmService service = new FilmService();
        service.addFilm("Интерстеллар", "Фантастика", 2014, 8.6);
        assertEquals(1, service.getFilms().size());
    }

    @Test
    void shouldRejectInvalidRating() {
        FilmService service = new FilmService();
        assertThrows(IllegalArgumentException.class, () ->
                service.addFilm("Тест", "Драма", 2020, 15.0)
        );
    }

    @Test
    void shouldRejectDuplicateFilm() {
        FilmService service = new FilmService();
        service.addFilm("Начала", "Фантастика", 2010, 8.8);
        assertThrows(IllegalArgumentException.class, () ->
                service.addFilm("Начала", "Фантастика", 2010, 9.0)
        );
    }

    @Test
    void shouldCalculateAverageRatingCorrectly() {
        FilmService service = new FilmService();
        service.addFilm("Фильм 1", "Жанр", 2020, 8.0);
        service.addFilm("Фильм 2", "Жанр", 2021, 6.0);
        assertEquals(7.0, service.calculateAverageRating(), 0.001);
    }
}