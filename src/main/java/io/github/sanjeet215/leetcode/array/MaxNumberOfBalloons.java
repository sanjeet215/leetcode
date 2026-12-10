package io.github.sanjeet215.leetcode.array;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1189 - Maximum Number of Balloons
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/maximum-number-of-balloons/
 *
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class MaxNumberOfBalloons {

    public int maxNumberOfBalloons(String text) {
        int[] count = new int[26];
        for (char ch : text.toCharArray()) {
            count[ch - 'a']++;
        }
        return Math.min(
                Math.min(count['b' - 'a'], count['a' - 'a']),
                Math.min(Math.min(count['l' - 'a'] / 2, count['o' - 'a'] / 2), count['n' - 'a']));
    }
    public int maxNumberOfBalloonsNoTrick(String text) {
        Map<Character,Integer> charFrequency = new HashMap<>();
        int noOfTimesWordFormed = 0;
        for(char ch:text.toCharArray())
        {
            charFrequency.merge(ch,1,Integer::sum);
        }

        String balloonTobeFormed = "balloon";
        while(checkforwordBaloon(balloonTobeFormed,charFrequency))
        {
            noOfTimesWordFormed = noOfTimesWordFormed + 1;
        }

        return noOfTimesWordFormed;
    }

    private boolean checkforwordBaloon(String balloonTobeFormed, Map<Character, Integer> charFrequency) {
        for(char ch:balloonTobeFormed.toCharArray())
        {
            if(charFrequency.containsKey(ch))
            {
                int frequency = charFrequency.get(ch) - 1;
                if(frequency == 0)
                {
                    charFrequency.remove(ch);
                }
                else
                {
                    charFrequency.put(ch,frequency);
                }
            }
            else
            {
                return false;
            }
        }
        return  true;
    }
}