package com.maesejoe.javamastery.domain.review;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class AverageRatingCalculator {

    public Optional<BigDecimal> average(List<Score> scores) {
        Objects.requireNonNull(scores, "Score list cannot be null.");
        if(scores.isEmpty()) {
            return Optional.empty();
        }
        BigDecimal averageScore = BigDecimal.ZERO;
        for(Score score : scores) {
            averageScore = averageScore.add(BigDecimal.valueOf(score.value()));
        }
        return Optional.of(averageScore.divide(BigDecimal.valueOf(scores.size()), 1, RoundingMode.HALF_UP));
    }
}
