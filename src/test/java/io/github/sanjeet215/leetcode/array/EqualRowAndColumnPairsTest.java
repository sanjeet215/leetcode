package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class EqualRowAndColumnPairsTest {

    private final EqualRowAndColumnPairs solution = new EqualRowAndColumnPairs();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[][]{{3, 2, 1}, {1, 7, 6}, {2, 7, 7}}, 1),
                Arguments.of(new int[][]{{3, 1, 2, 2}, {1, 4, 4, 5}, {2, 4, 2, 2}, {2, 4, 2, 2}}, 3),
                Arguments.of(new int[][]{{1}}, 1),
                Arguments.of(new int[][]{{1, 2}, {2, 1}}, 2),
                Arguments.of(new int[][]{{1, 2}, {3, 4}}, 0),
                Arguments.of(new int[][]{{1, 1}, {1, 1}}, 4),
                Arguments.of(new int[][]{{11, 1}, {1, 11}}, 2)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void equalPairs(int[][] grid, int expected) {
        assertThat(solution.equalPairs(grid)).isEqualTo(expected);
    }
}