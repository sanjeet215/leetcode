package io.github.sanjeet215.leetcode.stack;

import java.util.*;
// 1047 Remove Adjacent Duplicates
//Pattern: stack, using a StringBuilder as the stack.
//Idea: compare each character with the last kept character; if they match, remove that character, otherwise keep this one.
//Time O(n). Space O(n).
public class RemoveAdjacentDuplicates {

    public String removeDuplicates(String s) {
        StringBuilder result = new StringBuilder();
        for (char character : s.toCharArray()) {
            if (result.isEmpty()) {
                result.append(character);
            } else if (result.charAt(result.length() - 1) == character) {
                result.deleteCharAt(result.length() - 1);
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }



    // Easy approach using stack
    public String removeDuplicatesEasy(String s) {
        Stack<Character> characterStack = new Stack<>();
        char[] charArray = s.toCharArray();
        for (char character : charArray) {
            if (characterStack.isEmpty()) {
                characterStack.push(character);
            } else if (characterStack.peek() == character) {
                characterStack.pop();
            } else {
                characterStack.push(character);
            }
        }

        StringBuilder result = new StringBuilder();
        for (Character character : characterStack) {
            result.append(character);
        }

        return result.toString();
    }
}
