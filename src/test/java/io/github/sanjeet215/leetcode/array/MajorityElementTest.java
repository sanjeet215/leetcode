package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MajorityElementTest {

    private final MajorityElement solution = new MajorityElement();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{3, 2, 3}, 3),
                Arguments.of(new int[]{2, 2, 1, 1, 1, 2, 2}, 2),
                Arguments.of(new int[]{1}, 1),
                Arguments.of(new int[]{5, 5}, 5),
                Arguments.of(new int[]{-1, -1, 2}, -1),
                Arguments.of(new int[]{1, 2, 1, 2, 1}, 1),
                Arguments.of(new int[]{6, 6, 6, 7, 7}, 6),
                Arguments.of(new int[]{7, 7, 6, 6, 6}, 6),
                Arguments.of(new int[]{1000000000, -1000000000, 1000000000}, 1000000000));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsMajority(int[] nums, int expected) {
        assertThat(solution.majorityElement(nums)).isEqualTo(expected);
    }
}