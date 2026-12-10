package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class RemovingStarsFromStringTest {

    private final RemovingStarsFromString solution = new RemovingStarsFromString();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of("leet**cod*e", "lecoe"),
                Arguments.of("erase*****", ""),
                Arguments.of("abc", "abc"),
                Arguments.of("a*", ""),
                Arguments.of("ab*c", "ac"),
                Arguments.of("a*b*c*", ""),
                Arguments.of("abc**d", "ad"),
                Arguments.of("xyz*", "xy")
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void removeStars(String s, String expected) {
        assertThat(solution.removeStars(s)).isEqualTo(expected);
    }
}