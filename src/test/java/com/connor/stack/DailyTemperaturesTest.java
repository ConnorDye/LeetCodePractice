package com.connor.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class DailyTemperaturesTest {

    @Test
    public void testDailyTemperatures(){
        DailyTemperatures dailyTemperatures = new DailyTemperatures();
        int[] inputTemps = new int[]{73,74,75,71,69,72,76,73};
        int [] expectedResult = new int[]{1,1,4,2,1,1,0,0};
        int[] actualResult = dailyTemperatures.dailyTemperaturesBruteForce(inputTemps);
        int[] actualResult2 = dailyTemperatures.dailyTemperaturesOptimal(inputTemps);
        assertArrayEquals(expectedResult, actualResult);
        assertArrayEquals(expectedResult, actualResult2);
    }
}
