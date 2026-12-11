package io.github.sanjeet215.leetcode.array;


import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 1209 - Remove All Adjacent Duplicates in String II
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/
 *
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class RemoveAdjacentDuplicatesII {

    public String removeDuplicates(String s, int k) {
            StringBuilder stringBuilder = new StringBuilder();
            for(char ch:s.toCharArray())
            {
                if(!stringBuilder.isEmpty() && stringBuilder.charAt(stringBuilder.length()-1) == ch)
                {
                    int count = 0;
                    while(!stringBuilder.isEmpty() && stringBuilder.charAt(stringBuilder.length()-1) ==ch)
                    {
                        stringBuilder.deleteCharAt(stringBuilder.length()-1);
                        count++;
                        if(count == k)
                        {
                            break;
                        }
                    }
                    if(count<k-1)
                    {
                        for(int i = 0;i<=count;i++)
                        {
                            stringBuilder.append(ch);
                        }
                    }
                }
                else
                {
                    stringBuilder.append(ch);
                }
            }
            return stringBuilder.toString();
    }
}