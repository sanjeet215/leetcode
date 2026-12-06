package io.github.sanjeet215.leetcode.array;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * LC 242 - Valid Anagram.
 * <p>
 * https://leetcode.com/problems/valid-anagram/
 * <p>
 * Given two strings {@code s} and {@code t}, return true if t is an anagram of s (same letters,
 * same counts, any order). Both have 1 to 50,000 lowercase English letters.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> frequencyCounter = new HashMap<>();
        for(char ch:s.toCharArray())
        {
           frequencyCounter.merge(ch,1,Integer::sum);
        }


        for(char ch:t.toCharArray())
        {
            if(frequencyCounter.containsKey(ch))
            {
                int frequency = frequencyCounter.get(ch);
                frequency = frequency -1;
                if(frequency == 0)
                {
                    frequencyCounter.remove(ch);
                }
                else
                {
                    frequencyCounter.put(ch,frequency);
                }
            }
            else
            {
                return false;
            }
        }

        return frequencyCounter.isEmpty();
    }
}
