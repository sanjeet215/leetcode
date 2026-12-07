package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SquaresOfSortedArrayTest {

    private final SquaresOfSortedArray solution = new SquaresOfSortedArray();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{-4, -1, 0, 3, 10}, new int[]{0, 1, 9, 16, 100}),
                Arguments.of(new int[]{-7, -3, 2, 3, 11}, new int[]{4, 9, 9, 49, 121}),
                Arguments.of(new int[]{1}, new int[]{1}),
                Arguments.of(new int[]{1, 2, 3}, new int[]{1, 4, 9}),           // all positive
                Arguments.of(new int[]{-3, -2, -1}, new int[]{1, 4, 9}),        // all negative: order flips
                Arguments.of(new int[]{-2, 0, 2}, new int[]{0, 4, 4}),          // equal squares
                Arguments.of(new int[]{-5, -3, -2, -1}, new int[]{1, 4, 9, 25}));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsSortedSquares(int[] nums, int[] expected) {
        assertThat(solution.sortedSquares(nums)).containsExactly(expected);
    }
}
