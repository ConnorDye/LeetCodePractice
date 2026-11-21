package com.connor.binarysearch;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class KokoEatingBananasTest {
    @Test
    public void test() {
        int[] testArray = new int[]{3,6,7,11};
        KokoEatingBananas test = new KokoEatingBananas();
        assertEquals(4, test.minEatingSpeed(testArray, 8));
    }
}
