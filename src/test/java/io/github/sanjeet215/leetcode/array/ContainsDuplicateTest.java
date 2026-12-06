package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ContainsDuplicateTest {

    private final ContainsDuplicate solution = new ContainsDuplicate();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 1}, true),
                Arguments.of(new int[]{1, 2, 3, 4}, false),
                Arguments.of(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}, true),
                Arguments.of(new int[]{1}, false),                       // single element
                Arguments.of(new int[]{-1, -1}, true),                   // negatives
                Arguments.of(new int[]{0, -1, 1}, false),
                Arguments.of(new int[]{1000000000, -1000000000, 1000000000}, true)); // large values
    }

    @ParameterizedTest
    @MethodSource("cases")
    void detectsDuplicates(int[] nums, boolean expected) {
        assertThat(solution.containsDuplicate(nums)).isEqualTo(expected);
    }
}
