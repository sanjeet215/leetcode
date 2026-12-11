package io.github.sanjeet215.leetcode.array;

import java.util.*;

/**
 * LeetCode 1657 - Determine if Two Strings Are Close
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/determine-if-two-strings-are-close/
 *
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class DetermineIfTwoStringsAreClose {

    public boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) return false;

        HashMap<Character, Integer> characterMap = new HashMap<>();
        for (char ch : word1.toCharArray()) {
            characterMap.merge(ch, 1, Integer::sum);
        }

        HashMap<Character, Integer> characterMap2 = new HashMap<>();
        for (char ch : word2.toCharArray()) {
            characterMap2.merge(ch, 1, Integer::sum);
        }

        Set<Character> word1Set = characterMap.keySet();
        Set<Character> word2Set = characterMap2.keySet();

        List<Integer> valuesWord1 = new ArrayList<>(characterMap.values());   // List keeps duplicates
        List<Integer> valuesWord2 = new ArrayList<>(characterMap2.values());
        Collections.sort(valuesWord1);
        Collections.sort(valuesWord2);

        return word1Set.equals(word2Set) && valuesWord1.equals(valuesWord2);
    }
}