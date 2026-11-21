package com.connor.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecodeStringTest {
    @Test
    public void testDecodeString() {
        String input = "3[a]2[bc]";
        DecodeString decodeString = new DecodeString();
        String result = decodeString.decodeString(input);
        String expected = "aaabcbc";
        assertEquals(expected, result);
    }

    @Test
    public void testDecodeString2() {
        String input = "3[a2[c]]";
        DecodeString decodeString = new DecodeString();
        String result = decodeString.decodeString(input);
        String expected = "accaccacc";
        assertEquals(expected, result);
    }
}
