package io.github.sanjeet215.leetcode.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1679 - Max Number of K-Sum Pairs
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/max-number-of-k-sum-pairs/
 * <p>
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class MaxNumberOfKSumPairs {

    public int maxOperations2(int[] nums, int requiredSum) {
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length - 1;
        int count = 0;

        while (left < right) {
            int pairSum = nums[left] + nums[right];
            if (pairSum == requiredSum) {
                count++;
                left++;
                right--;
            } else if (pairSum < requiredSum) {
                left++;          // need a bigger sum, so move to a bigger left value
            } else {
                right--;         // need a smaller sum, so move to a smaller right value
            }
        }
        return count;
    }

    public int maxOperations(int[] nums, int k) {
        Map<Integer, Integer> waiting = new HashMap<>();   // numbers seen but not yet paired
        int count = 0;

        for (int x : nums) {
            int partner = k - x;
            int available = waiting.getOrDefault(partner, 0);

            if (available > 0) {
                // A partner is waiting: pair x with it
                if (available == 1) waiting.remove(partner);
                else waiting.put(partner, available - 1);
                count++;
            } else {
                // No partner yet: x waits for a future partner
                waiting.merge(x, 1, Integer::sum);
            }
        }
        return count;
    }


    public int maxOperationsExtraSpace(int[] nums, int sum) {
        Map<Integer, Integer> integerFrequency = new HashMap<>();
        int count = 0;
        for (Integer element : nums) {
            integerFrequency.merge(element, 1, Integer::sum);
        }
        count = checkSum(sum, integerFrequency, nums);
        return count;
    }

    private int checkSum(int sum, Map<Integer, Integer> integerFrequency, int[] nums) {
        int count = 0;
        for (Integer element : nums) {
            int requiredNumber = sum - element;
            if (requiredNumber == element && integerFrequency.containsKey(requiredNumber)) {
                int atleast = integerFrequency.get(requiredNumber);
                if (atleast < 2) {
                    continue;
                }
            }
            if (integerFrequency.containsKey(requiredNumber) && integerFrequency.containsKey(element)) {
                int frequency = integerFrequency.get(requiredNumber) - 1;
                if (frequency == 0) {
                    integerFrequency.remove(requiredNumber);
                } else {
                    integerFrequency.put(requiredNumber, frequency);
                }

                int complementFrequency = integerFrequency.get(element) - 1;
                if (complementFrequency == 0) {
                    integerFrequency.remove(element);
                } else {
                    integerFrequency.put(element, complementFrequency);
                }

                count++;
            }
        }

        return count;
    }
}