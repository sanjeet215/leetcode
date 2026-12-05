package io.github.sanjeet215.leetcode.array;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindDuplicateNumber {

    public int findDuplicate(int[] nums) {
        Set<Integer> result = new HashSet<>();
        int duplicate = 0;
        for(Integer number:nums)
        {
            if(result.contains(number))
            {
                duplicate =  number;
                break;
            }
            result.add(number);
        }
        return duplicate;
    }
}