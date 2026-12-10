package io.github.sanjeet215.leetcode.array;

/**
 * LeetCode 88 - Merge Sorted Array
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/merge-sorted-array/
 *
 * Pattern: TODO
 * Idea: TODO
 * Time: TODO
 * Space: TODO
 */
public class MergeSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int endIndex = m-1;
        int endIndexArray2 = n-1;
        int endIndexResultArray = nums1.length - 1;
        while(endIndex>=0 && endIndexArray2>=0)
        {
            if(nums1[endIndex] > nums2[endIndexArray2])
            {
                nums1[endIndexResultArray] = nums1[endIndex];
                endIndex--;
            }
            else
            {
                nums1[endIndexResultArray] = nums2[endIndexArray2];
                endIndexArray2--;
            }
            endIndexResultArray --;
        }


        while(endIndexArray2>=0)
        {
            nums1[endIndexResultArray] = nums2[endIndexArray2];
            endIndexArray2--;
            endIndexResultArray--;
        }

        while(endIndex >=0)
        {
            nums1[endIndexResultArray] = nums1[endIndex];
            endIndex--;
            endIndexResultArray--;
        }
    }
}