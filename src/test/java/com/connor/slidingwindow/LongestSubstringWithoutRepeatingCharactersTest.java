package com.connor.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LongestSubstringWithoutRepeatingCharactersTest {

    @Test
    public void longestSubstring() {
        String s = "abcabcbb";
        int expectedLength = 3;
        LongestSubstringWithoutRepeatingCharacters driver = new LongestSubstringWithoutRepeatingCharacters();
        assertEquals(expectedLength, driver.longestSubstringWithoutRepeat(s));
    }
}
