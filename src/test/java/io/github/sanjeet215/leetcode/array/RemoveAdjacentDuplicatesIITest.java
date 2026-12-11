package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class RemoveAdjacentDuplicatesIITest {

    private final RemoveAdjacentDuplicatesII solution = new RemoveAdjacentDuplicatesII();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of("abcd", 2, "abcd"),
                Arguments.of("deeedbbcccbdaa", 3, "aa"),
                Arguments.of("pbbcggttciiippooaais", 2, "ps"),
                Arguments.of("a", 2, "a"),
                Arguments.of("aaa", 3, ""),
                Arguments.of("aaaa", 3, "a"),
                Arguments.of("abbbaa", 3, ""),
                Arguments.of("aabbaa", 2, "")
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void removeDuplicates(String s, int k, String expected) {
        assertThat(solution.removeDuplicates(s, k)).isEqualTo(expected);
    }
}