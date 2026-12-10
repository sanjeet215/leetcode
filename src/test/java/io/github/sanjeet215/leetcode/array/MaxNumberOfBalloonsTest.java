package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class MaxNumberOfBalloonsTest {

    private final MaxNumberOfBalloons solution = new MaxNumberOfBalloons();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of("nlaebolko", 1),
                Arguments.of("loonbalxballpoon", 2),
                Arguments.of("leetcode", 0),
                Arguments.of("balloon", 1),
                Arguments.of("balon", 0),
                Arguments.of("b", 0),
                Arguments.of("balloonballoon", 2),
                Arguments.of("bbaallloooonn", 1)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void maxNumberOfBalloons(String text, int expected) {
        assertThat(solution.maxNumberOfBalloons(text)).isEqualTo(expected);
    }
}