package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BackspaceStringCompareTest {

    private final BackspaceStringCompare solution = new BackspaceStringCompare();

    @ParameterizedTest(name = "\"{0}\" vs \"{1}\" -> {2}")
    @CsvSource({
            // LeetCode examples
            "ab#c,     ad#c,      true",
            "ab##,     c#d#,      true",     // both become empty
            "a#c,      b,         false",
            // Edge cases
            "a##c,     #a#c,      true",     // backspace on empty text does nothing
            "#,        a#,        true",     // both empty
            "abc,      abc,       true",     // no backspaces
            "a,        b,         false",
            "xywrrmp,  xywrrmu#p, true",
            "bxj##tw,  bxo#j##tw, true",     // several backspaces in a row
            "bbbextm,  bbb#extm,  false",    // one deleted 'b' makes them different
    })
    void comparesAfterBackspaces(String s, String t, boolean expected) {
        assertThat(solution.backspaceCompare(s, t)).isEqualTo(expected);
    }
}
