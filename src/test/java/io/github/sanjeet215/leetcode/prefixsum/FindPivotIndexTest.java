package io.github.sanjeet215.leetcode.prefixsum;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class FindPivotIndexTest {

    private final FindPivotIndex solution = new FindPivotIndex();

    static Stream<Arguments> cases() {
        return Stream.of(
                // LeetCode examples
                Arguments.of(new int[]{1, 7, 3, 6, 5, 6}, 3),          // left 1+7+3 = 11, right 5+6 = 11
                Arguments.of(new int[]{1, 2, 3}, -1),                   // no pivot
                Arguments.of(new int[]{2, 1, -1}, 0),                   // left 0, right 1 + (-1) = 0
                // Edge cases
                Arguments.of(new int[]{1}, 0),                          // single element: both sides empty
                Arguments.of(new int[]{0}, 0),
                Arguments.of(new int[]{0, 0, 0}, 0),                    // every index works: return leftmost
                Arguments.of(new int[]{1, -1, 2}, 2),                   // pivot at the last index
                Arguments.of(new int[]{-1, -1, -1, -1, -1, 0}, 2),      // negatives
                Arguments.of(new int[]{5, 1, 2, 2}, -1),
                Arguments.of(new int[]{3, 1, 2, 0}, -1));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void findsLeftmostPivot(int[] nums, int expected) {
        assertThat(solution.pivotIndex(nums)).isEqualTo(expected);
    }
}
