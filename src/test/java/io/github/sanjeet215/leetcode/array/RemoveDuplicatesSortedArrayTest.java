package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RemoveDuplicatesSortedArrayTest {

    private final RemoveDuplicatesSortedArray solution = new RemoveDuplicatesSortedArray();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 1, 2}, new int[]{1, 2}),
                Arguments.of(new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}, new int[]{0, 1, 2, 3, 4}),
                Arguments.of(new int[]{1}, new int[]{1}),                          // single element
                Arguments.of(new int[]{1, 2, 3}, new int[]{1, 2, 3}),              // no duplicates
                Arguments.of(new int[]{2, 2, 2}, new int[]{2}),                    // all the same
                Arguments.of(new int[]{-3, -1, -1, 0, 0, 0, 5}, new int[]{-3, -1, 0, 5})); // negatives
    }

    @ParameterizedTest
    @MethodSource("cases")
    void keepsOneOfEach(int[] nums, int[] expected) {
        int k = solution.removeDuplicates(nums);
        assertThat(k).isEqualTo(expected.length);
        assertThat(Arrays.copyOf(nums, k)).containsExactly(expected);   // order matters here
    }
}