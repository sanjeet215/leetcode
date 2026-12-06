package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MoveZeroesTest {

    private final MoveZeroes solution = new MoveZeroes();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{0, 1, 0, 3, 12}, new int[]{1, 3, 12, 0, 0}),
                Arguments.of(new int[]{0}, new int[]{0}),
                Arguments.of(new int[]{1}, new int[]{1}),
                Arguments.of(new int[]{1, 2, 3}, new int[]{1, 2, 3}),        // no zeros
                Arguments.of(new int[]{0, 0, 0}, new int[]{0, 0, 0}),        // all zeros
                Arguments.of(new int[]{0, 0, 1}, new int[]{1, 0, 0}),
                Arguments.of(new int[]{4, 0, -2, 0, 5}, new int[]{4, -2, 5, 0, 0})); // negatives keep order
    }

    @ParameterizedTest
    @MethodSource("cases")
    void movesZerosToEnd(int[] nums, int[] expected) {
        solution.moveZeroes(nums);
        assertThat(nums).containsExactly(expected);
    }
}
