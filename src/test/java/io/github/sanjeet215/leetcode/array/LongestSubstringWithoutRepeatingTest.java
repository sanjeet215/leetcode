package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

//Important
class LongestSubstringWithoutRepeatingTest {

    private final LongestSubstringWithoutRepeating solution = new LongestSubstringWithoutRepeating();

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource(delimiter = '|', value = {
            // LeetCode examples
            "abcabcbb  | 3",
            "bbbbb     | 1",
            "pwwkew    | 3",     // answer must be contiguous
            // Edge cases
            "''        | 0",     // empty string
            "' '       | 1",     // a single space is a character
            "au        | 2",     // no repeats at all
            "dvdf      | 3",     // after the repeat, the window keeps 'v'
            "abba      | 2",     // left must never move backwards
            "tmmzuxt   | 5",     // old 't' is already outside the window
    })
    void returnsLongestUniqueWindow(String s, int expected) {
        assertThat(solution.lengthOfLongestSubstring(s)).isEqualTo(expected);
    }
}