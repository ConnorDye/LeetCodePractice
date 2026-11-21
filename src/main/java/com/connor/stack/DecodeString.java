package com.connor.stack;

/**
 * Given an encoded string s, write a function to return its decoded string.
 * ----
 * The encoding rule is k[encoded_string], where the encoded_string inside the square brackets is repeated exactly k times.
 * k is always a positive integer, and the brackets can be nested.
 * ----
 * You can assume the input is always well-formed: there are no extra spaces, every square bracket is properly matched, and digits only ever appear to specify a repeat count k
 * (so you won't see input like 3a or 2[4]).
 * =============
 * Example 1:
 * =============
 * Input: s = "3[a]2[bc]"
 * Output: "aaabcbc"
 * Example 2:
 * =============
 * Input: s = "3[a2[c]]"
 * Output: "accaccacc"
 * Example 3:
 * =============
 * Input: s = "2[abc]3[cd]ef"
 * Output: "abcabccdcdcdef"
 */


import java.util.Stack;

/**
 * 3    ]
 * [    ]
 * a    c
 * 2    [
 * [    2
 * c    a
 * ]    [
 * ]    3
 */
public class DecodeString {
    // Algorithm Logic
    // 1. Iterate over the string encoded string and create our stack
    // 2. Go through stack, and store the string value until you reach a [ and a multipler k and append this to the result
    // 3. repeat until the stack is empty

    //"3[a2[c]]";
    public String decodeString(String s) {
        Stack<String> stringStack = new Stack<>();
        Stack<Integer> numberStack = new Stack<>();
        String currString = "";
        int currentNumber = 0;
        for (char c : s.toCharArray()) {
            if (c == '[') {
                stringStack.push(currString);
                numberStack.push(currentNumber);
                currString = "";
                currentNumber = 0;
            } else if (c == ']') {
                int num = numberStack.pop();
                String prevString = stringStack.pop();
                currString = prevString + currString.repeat(num);
            } else if (Character.isDigit(c)) {
                currentNumber = currentNumber * 10 + (c - '0');
            } else {
                currString += c;
            }
        }
        return currString;
    }


}
