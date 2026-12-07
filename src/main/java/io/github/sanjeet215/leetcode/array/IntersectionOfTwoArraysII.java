package io.github.sanjeet215.leetcode.array;

import java.util.*;

/**
 * LC 350 - Intersection of Two Arrays II.
 * <p>
 * https://leetcode.com/problems/intersection-of-two-arrays-ii/
 * <p>
 * Return the intersection of nums1 and nums2, where each element appears as many times as it
 * shows in both arrays. Any order. Both arrays have 1 to 1000 elements, each in [0, 1000].
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class IntersectionOfTwoArraysII {

    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer,Integer> commonElement = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        for(Integer element:nums1)
        {
            commonElement.merge(element,1,Integer::sum);
        }

        for(Integer element:nums2)
        {
            if(commonElement.containsKey(element))
            {
                int frequency = commonElement.get(element);
                frequency--;
                result.add(element);
                if(frequency == 0)
                {
                    commonElement.remove(element);
                }
                else
                {
                    commonElement.merge(element,-1,Integer::sum);
                }
            }
        }

        return  result.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
}