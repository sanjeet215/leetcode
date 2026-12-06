package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RemoveElementTest {

    private final RemoveElement solution = new RemoveElement();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{3, 2, 2, 3}, 3, new int[]{2, 2}),
                Arguments.of(new int[]{0, 1, 2, 2, 3, 0, 4, 2}, 2, new int[]{0, 1, 3, 0, 4}),
                Arguments.of(new int[]{}, 1, new int[]{}),                // empty array
                Arguments.of(new int[]{1}, 1, new int[]{}),               // everything removed
                Arguments.of(new int[]{1}, 2, new int[]{1}),              // nothing removed
                Arguments.of(new int[]{4, 4, 4}, 4, new int[]{}),
                Arguments.of(new int[]{2, 3, 3, 2}, 2, new int[]{3, 3}));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void removesAllOccurrences(int[] nums, int val, int[] expected) {
        int k = solution.removeElement(nums, val);
        assertThat(k).isEqualTo(expected.length);
        int[] kept = Arrays.copyOf(nums, k);
        Arrays.sort(kept);                     // order of the kept elements doesn't matter
        int[] want = expected.clone();
        Arrays.sort(want);
        assertThat(kept).containsExactly(want);
    }
}