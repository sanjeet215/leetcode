package io.github.sanjeet215.leetcode.array;

/**
 * LC 169 - Majority Element.
 * <p>
 * https://leetcode.com/problems/majority-element/
 * <p>
 * Given an array {@code nums} of size n, return the majority element: the element that appears
 * more than floor(n / 2) times. The majority element always exists.
 * n is 1 to 50,000; values are in [-10^9, 10^9].
 * <p>
 * Follow-up: linear time and O(1) space.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class MajorityElement {

    public int majorityElement(int[] nums) {
        int count = 0;
        int candidate = 0;
        for (int num : nums) {
           if(count == 0) candidate = num;
           if(num == candidate) count++; else count--;
        }
        return candidate;
    }
}