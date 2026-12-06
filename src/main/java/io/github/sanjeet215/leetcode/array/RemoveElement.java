package io.github.sanjeet215.leetcode.array;

import java.util.Arrays;

/**
 * LC 27 - Remove Element.
 * <p>
 * https://leetcode.com/problems/remove-element/
 * <p>
 * Given an integer array {@code nums} and an integer {@code val}, remove all occurrences of val
 * in place. Return k, the number of elements not equal to val; the first k elements of nums must
 * hold them (any order). {@code nums} has 0 to 100 elements.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
// Important
public class RemoveElement {

    public int removeElement(int[] nums, int val) {
        int startIndex = 0;
        for(int currentIndex = 0;currentIndex < nums.length;currentIndex++)
        {
            if(nums[currentIndex] != val)
            {
                nums[startIndex] = nums[currentIndex];
                startIndex++;
            }
        }

        return startIndex;
    }
}
