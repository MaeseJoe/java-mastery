package com.maesejoe.javamastery.domain.movie;

import java.time.Clock;
import java.time.LocalDate;
import java.util.Objects;

public record Movie(String title, LocalDate releaseDate) {

    public Movie {
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("The movie title cannot be null, empty, or blank.");
        }
        Objects.requireNonNull(releaseDate, "releaseDate must not be null");
    }

    public boolean isReleasedOn(LocalDate date) {
        return !date.isBefore(releaseDate);
    }

    public boolean isReleased(Clock clock) {
        Objects.requireNonNull(clock, "clock must not be null");
        return isReleasedOn(LocalDate.now(clock));
    }
}
