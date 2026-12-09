package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MinimumSizeSubarraySumTest {

    private final MinimumSizeSubarraySum solution = new MinimumSizeSubarraySum();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(7, new int[]{2, 3, 1, 2, 4, 3}, 2),
                Arguments.of(4, new int[]{1, 4, 4}, 1),
                Arguments.of(11, new int[]{1, 1, 1, 1, 1, 1, 1, 1}, 0),
                Arguments.of(15, new int[]{1, 2, 3, 4, 5}, 5),
                Arguments.of(11, new int[]{1, 2, 3, 4, 5}, 3),
                Arguments.of(1, new int[]{1}, 1),
                Arguments.of(100, new int[]{1, 2}, 0),
                Arguments.of(6, new int[]{1, 1, 1, 1, 6}, 1),
                Arguments.of(213, new int[]{12, 28, 83, 4, 25, 26, 25, 2, 25, 25, 25, 12}, 8));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsMinimalLength(int target, int[] nums, int expected) {
        assertThat(solution.minSubArrayLen(target, nums)).isEqualTo(expected);
    }
}