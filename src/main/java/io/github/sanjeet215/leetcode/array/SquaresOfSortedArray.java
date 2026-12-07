package io.github.sanjeet215.leetcode.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LC 977 - Squares of a Sorted Array.
 * <p>
 * https://leetcode.com/problems/squares-of-a-sorted-array/
 * <p>
 * Given an integer array {@code nums} sorted in non-decreasing order (it may contain negatives),
 * return an array of the squares of each number, also sorted in non-decreasing order.
 * {@code nums} has 1 to 10,000 elements, each in [-10,000, 10,000].
 * <p>
 * Follow-up: O(n) instead of squaring then sorting.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class SquaresOfSortedArray {

    public int[] sortedSquares(int[] nums) {
        int startIndex = 0;
        int endIndex = nums.length -1;
        int[] result = new int[nums.length];
        int resultIndex = nums.length - 1;
        while(startIndex <= endIndex)
        {
            if(Math.abs(nums[startIndex]) > Math.abs(nums[endIndex]))
            {
                result[resultIndex] = nums[startIndex] * nums[startIndex];
                startIndex++;
            }
            else
            {
                result[resultIndex] = nums[endIndex] * nums[endIndex];
                endIndex--;
            }
            resultIndex--;
        }
        return result;
    }
}