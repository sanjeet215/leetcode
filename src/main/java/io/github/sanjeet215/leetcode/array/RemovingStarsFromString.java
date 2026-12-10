package io.github.sanjeet215.leetcode.array;

import java.util.*;

/**
 * LeetCode 2390 - Removing Stars From a String
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/removing-stars-from-a-string/
 * <p>
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class RemovingStarsFromString {

    public String removeStars(String s) {
        StringBuilder stringBuilder = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch != '*') {
                stringBuilder.append(ch);
            } else {
                stringBuilder.deleteCharAt(stringBuilder.length() - 1);
            }
        }
        return stringBuilder.toString();
    }
}