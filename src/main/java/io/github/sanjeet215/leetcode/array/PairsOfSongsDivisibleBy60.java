package io.github.sanjeet215.leetcode.array;

/**
 * LeetCode 1010 - Pairs of Songs With Total Durations Divisible by 60
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60/
 *
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class PairsOfSongsDivisibleBy60 {

    public int numPairsDivisibleBy60(int[] time) {
        int count = 0;
        for (int i = 0; i < time.length; i++) {
            for (int j = i + 1; j < time.length; j++) {
                {
                    if ((time[i] + time[j]) % 60 == 0) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}