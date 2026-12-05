package io.github.sanjeet215.leetcode.array;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LC 442 - Find All Duplicates in an Array.
 * <p>
 * https://leetcode.com/problems/find-all-duplicates-in-an-array/
 * <p>
 * Given an integer array {@code nums} of length n where every value is in [1, n] and each value
 * appears once or twice, return all values that appear twice, in any order.
 * {@code nums} has 1 to 100,000 elements.
 * <p>
 * Follow-up: O(n) time and O(1) extra space (the output list does not count).
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class FindAllDuplicates {

    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> duplicates = new ArrayList<>();
        Set<Integer> elements = new HashSet<>();
        for(Integer number:nums)
        {
            if(elements.contains(number))
            {
                duplicates.add(number);
            }
            else
            {
                elements.add(number);
            }
        }
        return duplicates;
    }
}