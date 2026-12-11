package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class MaxConsecutiveOnesIIITest {

    private final MaxConsecutiveOnesIII solution = new MaxConsecutiveOnesIII();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2, 6),
                Arguments.of(new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}, 3, 10),
                Arguments.of(new int[]{1, 1, 1}, 0, 3),
                Arguments.of(new int[]{0, 0, 0}, 0, 0),
                Arguments.of(new int[]{0, 0, 0}, 3, 3),
                Arguments.of(new int[]{0}, 1, 1),
                Arguments.of(new int[]{1, 0, 1}, 0, 1),
                Arguments.of(new int[]{1, 0, 1, 0, 1}, 1, 3)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void longestOnes(int[] nums, int k, int expected) {
        assertThat(solution.longestOnes(nums, k)).isEqualTo(expected);
    }
}