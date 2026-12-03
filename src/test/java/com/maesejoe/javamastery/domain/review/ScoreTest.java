package com.maesejoe.javamastery.domain.review;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class ScoreTest {

    @ParameterizedTest(name = "{0}")
    @ValueSource(ints = { -1, 0, 11 })
    void rejectsValuesOutsideOneToTen(int value) {
        assertThatThrownBy(() -> new Score(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageEndingWith("Provided value: " + value);
    }

    @ParameterizedTest(name = "{0}")
    @ValueSource(ints = { 1, 5, 10 })
    void acceptsValuesFromOneToTen(int value) {
        assertThatCode(() -> new Score(value)).doesNotThrowAnyException();
    }
}
