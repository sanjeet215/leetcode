package io.github.sanjeet215.leetcode.array;

import java.util.Arrays;

/**
 * LC 26 - Remove Duplicates from Sorted Array.
 * <p>
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * <p>
 * Given an integer array {@code nums} sorted in non-decreasing order, remove the duplicates in
 * place so each unique element appears once, keeping relative order. Return k, the number of
 * unique elements; the first k elements of nums must hold them in order.
 * {@code nums} has 1 to 30,000 elements.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class RemoveDuplicatesSortedArray {

    public int removeDuplicates(int[] nums) {
        int startIndex = 1;                                       // next free slot (nums[0] is always kept)
        for (int currentIndex = 1; currentIndex < nums.length; currentIndex++) {
            if (nums[currentIndex] != nums[startIndex - 1]) {     // compare with the LAST KEPT value
                nums[startIndex] = nums[currentIndex];            // write first
                startIndex++;                                     // then move (your order)
            }
        }
        return startIndex;                                        // already a count, no +1
    }
}