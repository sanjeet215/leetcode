package io.github.sanjeet215.leetcode.array;

/**
 * LC 209 - Minimum Size Subarray Sum.
 * <p>
 * https://leetcode.com/problems/minimum-size-subarray-sum/
 * <p>
 * Given an array of positive integers nums and a positive integer target, return the minimal
 * length of a subarray whose sum is >= target, or 0 if none exists.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class MinimumSizeSubarraySum {

    public int minSubArrayLen(int target, int[] nums) {
        int startIndex = 0;
        int currentSum = 0;
        int endIndex =0;
        int minLength = Integer.MAX_VALUE;
        for(;endIndex < nums.length;endIndex++)
        {
            currentSum = currentSum + nums[endIndex];
            while(currentSum >= target)
            {
                minLength = Math.min(minLength,endIndex - startIndex +1);
                currentSum = currentSum - nums[startIndex];
                startIndex++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}
