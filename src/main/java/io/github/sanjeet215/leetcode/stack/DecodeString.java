package io.github.sanjeet215.leetcode.stack;

import java.util.Stack;

/**
 * LC 394 - Decode String.
 * <p>
 * https://leetcode.com/problems/decode-string/
 * <p>
 * Given an encoded string where k[encoded] means the encoded string is repeated exactly k times,
 * return the decoded string. Brackets may be nested, k is in [1, 300], the input is always valid,
 * and digits appear only as repeat counts.
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class DecodeString {

    public String decodeString(String s) {
        StringBuilder result = new StringBuilder();
        StringBuilder digit = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        char[] charArray = s.toCharArray();
        for(int i = 0;i<charArray.length;i++)
        {
            if(Character.isDigit(charArray[i]))
            {
                while(Character.isDigit(charArray[i]))
                {
                    digit.append(charArray[i]);
                    i = i+1;
                }
            }
            else if(charArray[i] == '[')
            {
                while(charArray[i] != ']')
                {
                    i++;
                    stack.add(charArray[i]);
                }

                String subString = decodeStringAndBuildString(Integer.parseInt(digit.toString()),stack);
                System.out.println(subString);
                result.append(subString);
                stack.clear();
                digit = new StringBuilder();
            }
        }

        return result.toString();
    }

    private String decodeStringAndBuildString(int digit, Stack<Character> stack) {
        StringBuilder stringBuilder = new StringBuilder();
        if(!stack.isEmpty())
        {
            String generatedString = getStringFromStack(stack);
            stringBuilder.repeat(generatedString, digit);
        }

        return stringBuilder.toString();
    }

    private static String getStringFromStack(Stack<Character> stack)
    {
        StringBuilder stringBuilder = new StringBuilder();
        while (!stack.isEmpty())
        {
            stringBuilder.append(stack.pop());
        }
        return stringBuilder.toString();
    }
}
