package io.github.sanjeet215.leetcode.array;

import java.util.HashSet;
import java.util.Set;

/**
 * LC 217 - Contains Duplicate.
 * <p>
 * https://leetcode.com/problems/contains-duplicate/
 * <p>
 * Given an integer array {@code nums}, return true if any value appears at least twice, and
 * false if every element is distinct. {@code nums} has 1 to 100,000 elements, each in
 * [-10^9, 10^9].
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> check = new HashSet<>();
        for(Integer element:nums)
        {
            if(check.contains(element))
                return true;
            else
                check.add(element);
        }
        return false;
    }
}
