package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class PairsOfSongsDivisibleBy60Test {

    private final PairsOfSongsDivisibleBy60 solution = new PairsOfSongsDivisibleBy60();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{30, 20, 150, 100, 40}, 3),
                Arguments.of(new int[]{60, 60, 60}, 3),
                Arguments.of(new int[]{30}, 0),
                Arguments.of(new int[]{60}, 0),
                Arguments.of(new int[]{30, 30}, 1),
                Arguments.of(new int[]{30, 30, 30}, 3),
                Arguments.of(new int[]{20, 40}, 1),
                Arguments.of(new int[]{10, 50, 90, 30}, 2),
                Arguments.of(new int[]{1, 59, 61, 119}, 4)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void numPairsDivisibleBy60(int[] time, int expected) {
        assertThat(solution.numPairsDivisibleBy60(time)).isEqualTo(expected);
    }
}