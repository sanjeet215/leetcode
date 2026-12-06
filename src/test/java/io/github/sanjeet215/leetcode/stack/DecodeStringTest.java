package io.github.sanjeet215.leetcode.stack;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DecodeStringTest {

    private final DecodeString solution = new DecodeString();

    @ParameterizedTest(name = "\"{0}\" -> \"{1}\"")
    @CsvSource(delimiter = '|', value = {
            "3[a]2[bc]                      | aaabcbc",
            "3[a2[c]]                       | accaccacc",
            "2[abc]3[cd]ef                  | abcabccdcdcdef",
            "abc                            | abc",                // no brackets
            "10[a]                          | aaaaaaaaaa",         // multi-digit count
            "1[x]                           | x",
            "a2[b]c                         | abbc",               // text before and after
            "2[3[a]b]                       | aaabaaab",           // text after an inner group
            "3[z]2[2[y]pq4[2[jk]e1[f]]]ef   | zzzyypqjkjkefjkjkefjkjkefjkjkefyypqjkjkefjkjkefjkjkefjkjkefef",
    })
    void decodes(String s, String expected) {
        assertThat(solution.decodeString(s)).isEqualTo(expected);
    }
}