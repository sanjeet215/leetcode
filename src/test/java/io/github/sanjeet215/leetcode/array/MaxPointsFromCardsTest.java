package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class MaxPointsFromCardsTest {

    private final MaxPointsFromCards solution = new MaxPointsFromCards();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 4, 5, 6, 1}, 3, 12),
                Arguments.of(new int[]{2, 2, 2}, 2, 4),
                Arguments.of(new int[]{9, 7, 7, 9, 7, 7, 9}, 7, 55),
                Arguments.of(new int[]{5}, 1, 5),
                Arguments.of(new int[]{1, 1000, 1}, 1, 1),
                Arguments.of(new int[]{3, 1, 1, 1, 3}, 2, 6),
                Arguments.of(new int[]{100, 40, 17, 9, 73, 75}, 3, 248),
                Arguments.of(new int[]{1, 79, 80, 1, 1, 1, 200, 1}, 3, 202)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void maxScore(int[] cardPoints, int k, int expected) {
        assertThat(solution.maxScore(cardPoints, k)).isEqualTo(expected);
    }
}