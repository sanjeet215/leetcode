package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ValidAnagramTest {

    private final ValidAnagram solution = new ValidAnagram();

    @ParameterizedTest(name = "\"{0}\", \"{1}\" -> {2}")
    @CsvSource({
            "anagram, nagaram, true",
            "rat,     car,     false",
            "a,       a,       true",
            "ab,      a,       false",     // different lengths
            "a,       ab,      false",     // t has an extra letter
            "aab,     abb,     false",     // same letters, different counts
            "listen,  silent,  true",
    })
    void checksAnagram(String s, String t, boolean expected) {
        assertThat(solution.isAnagram(s, t)).isEqualTo(expected);
    }
}