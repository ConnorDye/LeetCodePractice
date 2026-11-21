package com.connor.stack;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Stack;

/**
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']'
 * determine if the input string is valid.
 * An input string is valid if:
 * Open brackets must be closed by the same type of brackets.
 * Open brackets must be closed in the correct order.
 * Every close bracket has a corresponding open bracket of the same type.


 * Time Complexity:
 * Step 1: Count how many times the loop runs
 * If your string is "({[]})", it has 6 characters, so the loop runs at most 6 times.
 * If the string has 100 characters, the loop runs at most 100 times.
 * Therefore, the loop runs at most \(n\) times.
 * =================================================
 * Step 2: Calculate the cost of each iteration
 * Operation Time complexity:
 * openBrackets.indexOf(c)	\(O(1)\)
 * closedBrackets.indexOf(c)	\(O(1)\)
 * stack.push(c)	\(O(1)\) amortized
 * stack.pop()	\(O(1)\)
 * stack.isEmpty()	\(O(1)\)
 * validPair(...)	\(O(1)\)
 * =================================================
 * Step 3: Multiply the costs
 * The loop runs \(n\) times, and each iteration takes constant times
 * T(n) = n \cdot O(1) = O(n)



 * 2. Space complexity: \(O(n)\)
 * Space complexity measures how much additional memory the algorithm uses as the input grows.
 * The important question is: What data structures are you creating, and how large can they become?
 * Step 1: Examine the stack
 * Deque<Character> stack = new ArrayDeque<>();
 * The stack starts empty.
 * Every time you encounter an opening bracket, you push it onto the stack. Every time you encounter a closing bracket, you pop one.
 * Consider an input containing only opening brackets:
 * "((((((((("
 * For an input of length 9, the stack can hold 9 characters.
 * For an input of length 1,000, it can hold 1,000 characters.
 * In the worst case, the stack stores every character:
 * S(n) = O(n)
 * Step 2: Account for the character array
 * Your code uses:
 * s.toCharArray()
 * This creates a new character array containing \(n\) characters, which requires \(O(n)\) additional space.
 * So you have:
 * - Stack: \(O(n)\)
 * - Character array: \(O(n)\)
 * - A few local variables: \(O(1)\)
 * Step 3: Add the space requirements
 * S(n) = O(n) + O(n) + O(1)
 * S(n) = O(n)
 * We drop constant factors when expressing Big-O complexity. Two separate structures that each grow linearly still produce linear space complexity.
 * Auxiliary space complexity
 * \(O(n)\)
 * Memory usage grows linearly with the input size.
 * Strictly speaking, the stack alone needs \(O(n)\) space in the worst case. If an interviewer asks for auxiliary space, clarify whether they count the temporary array from toCharArray(). Either way, the total remains \(O(n)\).
 */

public class ValidParenthesis {
    public static Map<Character, Character> BRACKETS = new HashMap<>() {{
        put('(', ')');
        put('[', ']');
        put('{', '}');
    }};
    public static HashSet<Character> openBrackets = new HashSet<>()
    {{
        add(')');
        add(']');
        add('}');
    }};
    public static HashSet<Character> closedBrackets = new HashSet<>()
    {{
        add(')');
        add(']');
        add('}');
    }};




    public static boolean isValidParenthesis(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (!openBrackets.contains(c) && !closedBrackets.contains(c)) {
                return false;
            }

            if (openBrackets.contains(c)) {
                stack.push(c);
            }
            if (closedBrackets.contains(c)) {
                if (stack.isEmpty()) {
                    return false;
                }

                Character openBracket = stack.pop();

                if (!validPair(openBracket, c)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private static boolean validPair(Character openBracket, Character closedBracket) {
        if (openBracket == '(' && closedBracket == ')') {
            return true;
        } else if (openBracket == '[' && closedBracket == ']') {
            return true;
        } else if (openBracket == '{' && closedBracket == '}') {
            return true;
        }

        return false;
    }

}
