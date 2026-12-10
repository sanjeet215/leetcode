package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class LargestPositiveWithNegativeTest {

    private final LargestPositiveWithNegative solution = new LargestPositiveWithNegative();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{-1, 2, -3, 3}, 3),
                Arguments.of(new int[]{-1, 10, 6, 7, -7, 1}, 7),
                Arguments.of(new int[]{-10, 8, 6, 7, -2, -3}, -1),
                Arguments.of(new int[]{1}, -1),
                Arguments.of(new int[]{-5, 5}, 5),
                Arguments.of(new int[]{5, -5, 4, -4, 100}, 5),
                Arguments.of(new int[]{-1, 1, -2, 2, 1}, 2),
                Arguments.of(new int[]{3, 3, -2}, -1)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void findMaxK(int[] nums, int expected) {
        assertThat(solution.findMaxK(nums)).isEqualTo(expected);
    }
}