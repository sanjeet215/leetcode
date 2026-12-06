package io.github.sanjeet215.leetcode.array;

import java.util.Arrays;

/**
 * LC 283 - Move Zeroes.
 * <p>
 * https://leetcode.com/problems/move-zeroes/
 * <p>
 * Given an integer array {@code nums}, move all 0's to the end while keeping the relative order
 * of the non-zero elements. Do it in place without copying the array.
 * {@code nums} has 1 to 10,000 elements.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class MoveZeroes {

    public void moveZeroes(int[] nums) {
        int startIndex = 0;                              // next free slot for a non-zero value

        for (int index = 0; index < nums.length; index++) {
            if (nums[index] != 0) {
                nums[startIndex] = nums[index];          // keep this value: copy it forward
                startIndex++;
            }
            // zero → skip it; it will be overwritten or filled at the end
        }

        while (startIndex < nums.length) {               // fill the rest with zeros
            nums[startIndex] = 0;
            startIndex++;
        }
    }

    // n2
    public void moveZeroes_nonOptimal(int[] nums) {
        int startIndex = 0;
        int endIndex = nums.length;
        while (startIndex < endIndex) {
            // remove the element when a 0 is found
            if (nums[startIndex] == 0) {
                adjustArrayWhenZeroIsFound(nums, startIndex);
                endIndex--;
            } else {
                startIndex++;
            }
        }
    }

    private void adjustArrayWhenZeroIsFound(int[] nums, int index) {
        while (index < nums.length - 1) {
            nums[index] = nums[index + 1];
            index++;
        }
        nums[index] = 0;
    }


    public void moveZeroesOld(int[] nums) {
        int startIndex = 0;
        int endIndex = nums.length - 1;
        while (startIndex < endIndex) {
            if (nums[startIndex] == 0) {
                if (nums[endIndex] != 0) {
                    swap(nums, startIndex, endIndex);
                }
                endIndex--;
            }

            startIndex++;
        }
    }

    private void swap(int[] nums, int startIndex, int endIndex) {
        int temp = nums[startIndex];
        nums[startIndex] = nums[endIndex];
        nums[endIndex] = temp;
    }


}
