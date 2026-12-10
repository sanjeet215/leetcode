package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class MaxNumberOfKSumPairsTest {

    private final MaxNumberOfKSumPairs solution = new MaxNumberOfKSumPairs();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 4}, 5, 2),
                Arguments.of(new int[]{1,4,1}, 5, 1),
                Arguments.of(new int[]{3, 1, 3, 4, 3}, 6, 1),
                Arguments.of(new int[]{1}, 2, 0),
                Arguments.of(new int[]{2, 2, 2, 2}, 4, 2),
                Arguments.of(new int[]{1, 1, 1}, 2, 1),
                Arguments.of(new int[]{3, 5, 1, 5}, 2, 0),
                Arguments.of(new int[]{4, 4, 1, 3, 1, 3, 2, 2, 5, 5, 1, 5, 2, 1, 2, 3, 5, 4}, 2, 2),
                Arguments.of(new int[]{2, 5, 4, 4, 1, 3, 4, 4, 1, 4, 4, 1, 2, 1, 2, 2, 3, 2, 4, 2}, 3, 4)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void maxOperations(int[] nums, int k, int expected) {
        assertThat(solution.maxOperations(nums, k)).isEqualTo(expected);
    }
}
