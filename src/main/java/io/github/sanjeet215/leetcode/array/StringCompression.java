package io.github.sanjeet215.leetcode.array;

/**
 * LC 443 - String Compression.
 * <p>
 * https://leetcode.com/problems/string-compression/
 * <p>
 * Given an array of characters {@code chars}, compress it in place: for each group of
 * consecutive repeating characters, write the character, then the group length if it is
 * greater than 1. Lengths of 10 or more are written as multiple characters. Return the new
 * length. Use only constant extra space. {@code chars} has 1 to 2000 elements.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */

public class StringCompression {
    public int compress(char[] chars) {
        int totalLength = 0;
        char previousChar = chars[0];                       // FIX 3: start from the first char, no '_' sentinel
        int frequency = 0;                                  // counts previousChar's group

        for (char aChar : chars) {
            if (aChar == previousChar)
            {
                frequency = frequency + 1;
            } else
            {
                totalLength = totalLength + groupLength(frequency);   // FIX 1: digits, not frequency
                previousChar = aChar;
                frequency = 1;
            }
        }
        totalLength = totalLength + groupLength(frequency);           // FIX 2: add the last group

        return totalLength;
    }

    // 1 for the letter, plus the number of digits in the count if count > 1
    private int groupLength(int frequency) {
        return frequency > 1 ? 1 + String.valueOf(frequency).length() : 1;
    }
}
