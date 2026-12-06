package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class StringCompressionTest {

    private final StringCompression solution = new StringCompression();

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            // input as a plain string, expected compressed prefix
            "aabbccc,       a2b2c3",      // LeetCode example 1
            "a,             a",           // LeetCode example 2
            "abbbbbbbbbbbb, ab12",        // LeetCode example 3: count 12 → two digit chars
            "abc,           abc",         // no repeats: nothing written after letters
            "aa,            a2",
            "aaaaaaaaaa,    a10",         // exactly 10
            "aaabbaa,       a3b2a2",      // same letter in two separate groups
    })
    void compressesInPlace(String input, String expected) {
        char[] chars = input.toCharArray();
        int len = solution.compress(chars);
        assertThat(len).isEqualTo(expected.length());
        assertThat(new String(Arrays.copyOf(chars, len))).isEqualTo(expected);
    }
}
