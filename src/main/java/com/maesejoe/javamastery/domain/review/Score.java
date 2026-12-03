package com.maesejoe.javamastery.domain.review;

public record Score(int value) {

    public Score {
        if(value < 1 || value > 10) {
            throw new IllegalArgumentException(String.format("Movie score can only be numbers from 1 to 10. Provided value: %d", value));
        }
    }
}
