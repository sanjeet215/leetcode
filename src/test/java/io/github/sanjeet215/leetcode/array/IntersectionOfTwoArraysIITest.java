package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class IntersectionOfTwoArraysIITest {

    private final IntersectionOfTwoArraysII solution = new IntersectionOfTwoArraysII();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 2, 1}, new int[]{2, 2}, new int[]{2, 2}),
                Arguments.of(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}, new int[]{4, 9}),
                Arguments.of(new int[]{1}, new int[]{2}, new int[]{}),
                Arguments.of(new int[]{1, 1, 1}, new int[]{1}, new int[]{1}),
                Arguments.of(new int[]{3, 1, 2}, new int[]{1, 1}, new int[]{1}),
                Arguments.of(new int[]{1, 2, 3}, new int[]{3, 2, 1}, new int[]{1, 2, 3}),
                Arguments.of(new int[]{0, 0, 5}, new int[]{0, 5, 5, 0}, new int[]{0, 0, 5}));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsIntersectionWithCounts(int[] nums1, int[] nums2, int[] expected) {
        int[] result = solution.intersect(nums1, nums2);
        assertThat(result).containsExactlyInAnyOrder(expected);
    }
}