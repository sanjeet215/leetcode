package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.sanjeet215.leetcode.stack.RemoveAdjacentDuplicates;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RemoveAdjacentDuplicatesTest {

    private final RemoveAdjacentDuplicates solution = new RemoveAdjacentDuplicates();

    @ParameterizedTest(name = "\"{0}\" -> \"{1}\"")
    @CsvSource(delimiter = '|', value = {
            // LeetCode examples
            "abbaca     | ca",
            "azxxzy     | ay",
            // Edge cases
            "a          | a",          // single character
            "abc        | abc",        // nothing to remove
            "aa         | ''",         // everything removed
            "aaa        | a",          // odd run: one left over
            "aaaa       | ''",         // even run: all removed
            "abba       | ''",         // removal exposes a new pair
            "aabbcc     | ''",         // separate pairs
            "abcddcbae  | e",          // chain reaction, then a survivor
    })
    void removesAdjacentPairs(String s, String expected) {
        assertThat(solution.removeDuplicates(s)).isEqualTo(expected);
    }
}