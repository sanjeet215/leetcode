package io.github.sanjeet215.leetcode.array;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 1423 - Maximum Points You Can Obtain from Cards
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
 * <p>
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class MaxPointsFromCards {

    public int maxScore(int[] cardPoints, int k) {
        int sumFromLeft = 0;
        int sumFromRight = 0;
        int maximum = Integer.MIN_VALUE;
        for (int startIndex = 0; startIndex <= cardPoints.length-1; startIndex++)
        {
            sumFromLeft = sumFromLeft + cardPoints[startIndex];
            sumFromRight = sumFromRight + cardPoints[cardPoints.length - 1 - startIndex];
            if (startIndex == k) {
                break;
            }

            maximum = Math.max(maximum, Math.max(sumFromLeft, sumFromRight));
        }
        return maximum;
    }
}