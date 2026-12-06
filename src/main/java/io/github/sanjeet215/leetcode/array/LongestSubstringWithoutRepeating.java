package io.github.sanjeet215.leetcode.array;

import java.util.HashSet;
import java.util.Set;

/**
 * LC 3 - Longest Substring Without Repeating Characters.
 * <p>
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * <p>
 * Given a string {@code s}, find the length of the longest substring (contiguous) without
 * repeating characters. {@code s} has 0 to 50,000 characters: letters, digits, symbols, spaces.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class LongestSubstringWithoutRepeating {

    public int lengthOfLongestSubstring(String s) {
        Set<Character> subStringWindow = new HashSet<>();

        int maxLength = 0;
        int startIndex = 0;

        for (int endIndex = 0; endIndex < s.length(); endIndex++) {
            char ch = s.charAt(endIndex);

            while (subStringWindow.contains(ch)) {
                subStringWindow.remove(s.charAt(startIndex));
                startIndex++;
            }

            subStringWindow.add(ch);
            maxLength = Math.max(maxLength, endIndex - startIndex + 1);
        }

        return maxLength;
    }
}