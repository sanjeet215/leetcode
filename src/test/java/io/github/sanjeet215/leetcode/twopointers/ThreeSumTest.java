package io.github.sanjeet215.leetcode.twopointers;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ThreeSumTest {

    private final ThreeSum solution = new ThreeSum();

    static Stream<Arguments> cases() {
        return Stream.of(
                // LeetCode examples
                Arguments.of(new int[]{-1, 0, 1, 2, -1, -4}, List.of(List.of(-1, -1, 2), List.of(-1, 0, 1))),
                Arguments.of(new int[]{0, 1, 1}, List.of()),
                Arguments.of(new int[]{0, 0, 0}, List.of(List.of(0, 0, 0))),
                // Duplicate handling
                Arguments.of(new int[]{0, 0, 0, 0}, List.of(List.of(0, 0, 0))),                  // same triplet many ways
                Arguments.of(new int[]{-2, 0, 0, 2, 2}, List.of(List.of(-2, 0, 2))),             // dup middle and right
                Arguments.of(new int[]{-1, -1, -1, 2, 2}, List.of(List.of(-1, -1, 2))),          // dup first value
                Arguments.of(new int[]{-4, -1, -1, 0, 1, 2},
                        List.of(List.of(-1, -1, 2), List.of(-1, 0, 1))),
                // Other edge cases
                Arguments.of(new int[]{1, 2, 3}, List.of()),                                     // all positive
                Arguments.of(new int[]{-3, -2, -1}, List.of()),                                  // all negative
                Arguments.of(new int[]{-2, 0, 1, 1, 2},
                        List.of(List.of(-2, 0, 2), List.of(-2, 1, 1))),
                Arguments.of(new int[]{3, 0, -2, -1, 1, 2},
                        List.of(List.of(-2, -1, 3), List.of(-2, 0, 2), List.of(-1, 0, 1))),
                Arguments.of(new int[]{100000, -50000, -50000}, List.of(List.of(-50000, -50000, 100000))));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void findsAllUniqueZeroSumTriplets(int[] nums, List<List<Integer>> expected) {
        // Order of triplets and order within a triplet don't matter, so compare sorted triplets.
        // containsExactlyInAnyOrderElementsOf also fails if a duplicate triplet is returned.
        assertThat(normalize(solution.threeSum(nums))).containsExactlyInAnyOrderElementsOf(normalize(expected));
    }

    private static List<List<Integer>> normalize(List<List<Integer>> triplets) {
        List<List<Integer>> out = new ArrayList<>();
        for (List<Integer> t : triplets) {
            List<Integer> sorted = new ArrayList<>(t);
            sorted.sort(null);
            out.add(sorted);
        }
        return out;
    }
}
