package com.connor.twopointer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidPalindromeTest {

    @Test
    public void testInValidPalindrome() {
        String str = "abcdefg";
        assertFalse(ValidPalindrome.isPalindrome(str));
    }

    @Test
    public void testValidPalindrome() {
        String str = "abba";
        assertTrue(ValidPalindrome.isPalindrome(str));
    }
}
