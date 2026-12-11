package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class DetermineIfTwoStringsAreCloseTest {

    private final DetermineIfTwoStringsAreClose solution = new DetermineIfTwoStringsAreClose();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of("abc", "bca", true),
                Arguments.of("a", "aa", false),
                Arguments.of("cabbba", "abbccc", true),
                Arguments.of("aacabb", "bbcbaa", true),
                Arguments.of("uau", "ssx", false),
                Arguments.of("ab", "aa", false),
                Arguments.of("abbccc", "aaabbc", true),
                Arguments.of("abbzzca", "babzzcz", false),
                Arguments.of("aaabbbbccddeeeeefffff", "aaaaabbcccdddeeeeffff", false)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void closeStrings(String word1, String word2, boolean expected) {
        assertThat(solution.closeStrings(word1, word2)).isEqualTo(expected);
    }
}