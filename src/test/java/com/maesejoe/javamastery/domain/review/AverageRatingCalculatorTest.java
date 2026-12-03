package com.maesejoe.javamastery.domain.review;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

class AverageRatingCalculatorTest {

    private final AverageRatingCalculator calculator = new AverageRatingCalculator();

    @Test
    void returnsEmptyWhenThereAreNoScores() {
        assertThat(calculator.average(List.of())).isEmpty();
    }

    @Test
    void rejectsNullScores() {
        assertThatNullPointerException().isThrownBy(() -> calculator.average(null));
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @MethodSource("scoresAndExpectedAverage")
    void calculatesAverageRoundedHalfUpToOneDecimal(List<Score> scores, String expected) {
        var result = calculator.average(scores);

        assertThat(result).hasValue(new BigDecimal(expected));
    }

    static Stream<Arguments> scoresAndExpectedAverage() {
        return Stream.of(
                Arguments.of(List.of(new Score(10)), "10.0"),
                Arguments.of(List.of(new Score(7), new Score(8)), "7.5"),
                Arguments.of(List.of(new Score(7), new Score(7), new Score(8)), "7.3"),
                Arguments.of(List.of(new Score(7), new Score(8), new Score(8)), "7.7"),
                Arguments.of(List.of(new Score(8), new Score(8), new Score(8), new Score(9)), "8.3")
        );
    }
}
