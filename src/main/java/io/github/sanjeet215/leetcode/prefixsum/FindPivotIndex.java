package io.github.sanjeet215.leetcode.prefixsum;

import java.util.Arrays;

/**
 * LC 724 - Find Pivot Index.
 * <p>
 * https://leetcode.com/problems/find-pivot-index/
 * <p>
 * Given an integer array {@code nums}, return the pivot index: the index where the sum of all
 * numbers strictly to its left equals the sum of all numbers strictly to its right. For index 0
 * the left sum is 0; for the last index the right sum is 0. If several pivots exist, return the
 * leftmost. If none exists, return -1. {@code nums} has 1 to 10,000 elements, each in
 * [-1000, 1000].
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class FindPivotIndex {

    public int pivotIndex(int[] nums) {
        int leftIndex = 0;
        int rightIndex = nums.length - 1;

        int leftSum = 0;
        int rightSum = 0;
        System.out.println(Arrays.toString(nums));
        while (leftIndex < rightIndex) {
            if (leftIndex == 0 && rightIndex == nums.length - 1) {
                leftSum = leftSum + nums[leftIndex];
                rightSum = rightSum + nums[rightIndex];
            }
            if (leftSum < rightSum) {
                leftIndex++;
                leftSum = leftSum + nums[leftIndex];
            }
            else
            {
                rightIndex--;
                rightSum = rightSum + nums[rightIndex];
            }

            if (leftSum == rightSum) {
                System.out.println(leftSum + "____" + rightSum + "_____" + leftIndex);
                return ++leftIndex;
            }

        }

        return -1;
    }
}
