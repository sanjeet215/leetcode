package io.github.sanjeet215.leetcode.array;

/**
 * LC 844 - Backspace String Compare.
 * <p>
 * https://leetcode.com/problems/backspace-string-compare/
 * <p>
 * Given two strings {@code s} and {@code t}, return true if they are equal when both are typed
 * into empty text editors. '#' means a backspace character. Backspacing on empty text keeps it
 * empty. Both strings have 1 to 200 characters: lowercase letters and '#'.
 * <p>
 * Follow-up: O(n) time and O(1) space.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class BackspaceStringCompare {

    public boolean backspaceCompare(String s, String t) {
        String finalStringS = formatString(s);
        String finalStringT = formatString(t);

        return (finalStringS.equals(finalStringT));
    }

    private String formatString(String s) {
        StringBuilder stringBuilder = new StringBuilder();
        int index = -1;
        for(char ch:s.toCharArray())
        {
            if(stringBuilder.isEmpty() && ch != '#')
            {
                stringBuilder.append(ch);
                index++;
            }
            else if(ch == '#' && !stringBuilder.isEmpty())
            {
                stringBuilder.deleteCharAt(index);
                index--;
            }
            else
            {
                if(ch != '#')
                {
                    stringBuilder.append(ch);
                    index++;
                }
            }
        }
        return stringBuilder.toString();
    }
}
