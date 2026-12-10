package io.github.sanjeet215.leetcode.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 2441 - Largest Positive Integer That Exists With Its Negative
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/
 *
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class LargestPositiveWithNegative {

    public int findMaxK(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int maxValue = -1;
        for (int x : nums) {
            if (seen.contains(-x)) {
                maxValue = Math.max(maxValue, Math.abs(x));
            }
            seen.add(x);
        }
        return maxValue;
    }
}
