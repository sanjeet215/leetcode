package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class ContainsDuplicateIITest {

    private final ContainsDuplicateII solution = new ContainsDuplicateII();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 1}, 3, true),
                Arguments.of(new int[]{1, 0, 1, 1}, 1, true),
                Arguments.of(new int[]{1, 2, 3, 1, 2, 3}, 2, false),
                Arguments.of(new int[]{1}, 1, false),
                Arguments.of(new int[]{1, 2}, 0, false),
                Arguments.of(new int[]{99, 99}, 2, true),
                Arguments.of(new int[]{1, 2, 3, 4, 5, 1}, 4, false),
                Arguments.of(new int[]{1, 2, 3, 4, 5, 1}, 5, true)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void containsNearbyDuplicate(int[] nums, int k, boolean expected) {
        assertThat(solution.containsNearbyDuplicate(nums, k)).isEqualTo(expected);
    }
}