package io.github.sanjeet215.leetcode.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LC 75 - Sort Colors.
 * <p>
 * https://leetcode.com/problems/sort-colors/
 * <p>
 * Given an array {@code nums} with n objects colored red (0), white (1) or blue (2), sort them
 * in place so that objects of the same color are adjacent, in the order 0, 1, 2. You must not
 * use the library's sort function. {@code nums} has 1 to 300 elements.
 * <p>
 * Follow-up: a one-pass algorithm using only O(1) extra space.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class SortColors {

    public void sortColors(int[] nums) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int number : nums) {                                   // int instead of Integer: avoids boxing
            frequencyMap.merge(number, 1, Integer::sum);
        }

        int frequencyOfZero = frequencyMap.getOrDefault(0, 0);     // FIX 1: missing color → 0, not null
        int frequencyOfOne  = frequencyMap.getOrDefault(1, 0);
        int frequencyOfTwo  = frequencyMap.getOrDefault(2, 0);

        int i = 0;                                                  // FIX 2: one index runs through all three loops
        for (int c = 0; c < frequencyOfZero; c++) {
            nums[i++] = 0;
        }
        for (int c = 0; c < frequencyOfOne; c++) {
            nums[i++] = 1;
        }
        for (int c = 0; c < frequencyOfTwo; c++) {
            nums[i++] = 2;
        }
    }
}