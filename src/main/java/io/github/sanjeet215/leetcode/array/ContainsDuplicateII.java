package io.github.sanjeet215.leetcode.array;

import java.util.*;

/**
 * LeetCode 219 - Contains Duplicate II
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/contains-duplicate-ii/
 * <p>
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class ContainsDuplicateII {

    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, List<Integer>> indexMap = new HashMap<>();
        int index = 0;
        for (Integer element : nums)
        {
            index++;
            indexMap.computeIfAbsent(element, key -> new ArrayList<>()).add(index);
        }

        for (Map.Entry<Integer, List<Integer>> entry : indexMap.entrySet()) {
            List<Integer> indexList = entry.getValue();
            for (int j = 1; j < indexList.size(); j++) {
                if (indexList.get(j) - indexList.get(j - 1) <= k) {
                    return true;
                }
            }
        }
        return false;
    }
}