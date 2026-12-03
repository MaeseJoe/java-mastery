package com.maesejoe.javamastery.domain.movie;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.*;

import static org.assertj.core.api.Assertions.*;

class MovieTest {

    @ParameterizedTest(name = "{0}")
    @NullAndEmptySource
    @ValueSource(strings = { " ", "\t", "\n" })
    void rejectsNullOrBlankTitle(String title) {
        LocalDate premiere = LocalDate.of(2026, 12, 3);

        assertThatIllegalArgumentException().isThrownBy(() -> new Movie(title, premiere));
    }

    @Test
    void rejectsNullReleaseDate() {
        assertThatNullPointerException().isThrownBy(() -> new Movie("Test Title", null))
                .withMessage("releaseDate must not be null");
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "2026-12-02, false",
            "2026-12-03, true",
            "2026-12-04, true",
    })
    void isReleasedFromItsPremiereDayOnwards(LocalDate date, boolean expected) {
        LocalDate premiere = LocalDate.of(2026, 12, 3);
        var movie = new Movie("Test Title", premiere);

        var isReleased = movie.isReleasedOn(date);

        assertThat(isReleased).isEqualTo(expected);
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "2026-12-02T10:00:00Z, false",
            "2026-12-03T10:00:00Z, true",
            "2026-12-04T10:00:00Z, true",
    })
    void isReleasedFromPremiereDayAccordingToClock(Instant instant, boolean expected) {
        var movie = new Movie("Test Title", LocalDate.of(2026, 12, 3));
        var clock = Clock.fixed(instant, ZoneOffset.UTC);

        var result = movie.isReleased(clock);

        assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "UTC, false",
            "Europe/Madrid, true"
    })
    void determinesTodayUsingTheClockTimeZone(ZoneId zoneId, boolean expected) {
        var movie = new Movie("Test Title", LocalDate.of(2026, 12, 3));
        var clock = Clock.fixed(Instant.parse("2026-12-02T23:30:00Z"), zoneId);

        var result = movie.isReleased(clock);

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void rejectsNullClock() {
        var movie = new Movie("Test Title", LocalDate.of(2026, 12, 3));

        assertThatNullPointerException().isThrownBy(() -> movie.isReleased(null))
                .withMessage("clock must not be null");
    }
}
