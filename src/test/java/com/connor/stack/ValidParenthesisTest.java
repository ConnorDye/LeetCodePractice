package com.connor.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']',
 * determine if the input string is valid.
 * An input string is valid if:
 * Open brackets must be closed by the same type of brackets.
 * Open brackets must be closed in the correct order.
 * Every close bracket has a corresponding open bracket of the same type.
 */
public class ValidParenthesisTest {


    @Test
    public void testValidParenthesisWithNoBrackets() {
        String valid = "";
        assertTrue(ValidParenthesis.isValidParenthesis(valid));
    }

    @Test
    public void testInvalidParenthesisWithWrongOrder() {
        String invalid = ")(";
        assertFalse(ValidParenthesis.isValidParenthesis(invalid));
    }

    @Test
    public void testInvalidParenthesisWithWrongClosingBracket() {
        String invalid = "(}";
        assertFalse(ValidParenthesis.isValidParenthesis(invalid));

    }

    @Test
    public void testInvalidParenthesisWithWrongOpeningBracketType() {
        String invalid = "[)";
        assertFalse(ValidParenthesis.isValidParenthesis(invalid));
    }

    @Test
    public void testInvalidParenthesisWithInvalidBracketType(){
        String invalid = "''";
        assertFalse(ValidParenthesis.isValidParenthesis(invalid));
    }

    @Test
    public void testInvalidParenthesisIncorrectOrder() {
        String invalid = "{{[[}}]]";
    }

}
