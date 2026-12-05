package io.github.sanjeet215.leetcode.twopointers;

import java.util.ArrayList;
import java.util.List;

/**
 * LC 15 - 3Sum.
 * <p>
 * https://leetcode.com/problems/3sum/
 * <p>
 * Given an integer array {@code nums}, return all triplets {@code [nums[i], nums[j], nums[k]]}
 * such that {@code i != j}, {@code i != k}, {@code j != k}, and the three values sum to 0.
 * The result must not contain duplicate triplets. The order of triplets, and of values within a
 * triplet, does not matter. {@code nums} has 3 to 3000 elements, each in [-100000, 100000].
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {
        for(int i = 0; i < nums.length; i++)
        {
            for(int j = i + 1; j < nums.length; j++)
            {
                //nums[i] + nums[j] ;
            }
        }
        return new ArrayList<>();
    }
}
