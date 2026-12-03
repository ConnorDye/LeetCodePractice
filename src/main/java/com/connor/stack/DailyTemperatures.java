package com.connor.stack;

import java.util.Stack;

/**
 * Given an array of integers temperatures represents the daily temperatures,
 * return an array answer such that answer[i] is the number of days you have to wait after
 * the ith day to get a warmer temperature.
 * If there is no future day for which this is possible, keep answer[i] == 0 instead.
 */
public class DailyTemperatures {
    public int[] dailyTemperaturesBruteForce(int[] temperatures) {
        if (temperatures == null || temperatures.length == 0) {
            return new int[0];
        }

        int[] result = new int[temperatures.length];

        for (int i = 0; i < temperatures.length - 1; i++) {
            for (int j = i + 1; j < temperatures.length; j++) {
                if(temperatures[j] > temperatures[i]){
                    //j - i is the number of days between the current temperature and when the next
                    //temperature is greater
                    result[i] = j - i;
                    //exit after the first greater temperature
                    break;
                }
            }
        }

        //The last temperature will always be 0
        result[temperatures.length - 1] = 0;

        return result;
    }

    //int[] inputTemps = new int[]{73,74,75,71,69,72,76,73};
    //    //          //                   //69
    //73  //74 & 1   // 75 & result[x]= 1  //71    //71 and result[x] = 2     //72 and result[x] = 1


    //int[] inputTemp = new int[] {71, 73, 72, 71}

    //Core Algorithm
    //Iterate through the array and for each value
    //put the current value in a HashMap with temperature -> index
    //if the currentValue < last stack value, put on the stack
    //if the currentValue is > last stack value, add to result set for number of days in between
    //anything left in the stack at the end has value of 0
    public int[] dailyTemperaturesOptimal(int[] temperatures) {
        if (temperatures == null || temperatures.length == 0) {
            return new int[0];
        }

        Stack<Integer> indexOfTemperatures = new Stack<>();
        int[] result = new int[temperatures.length];

        for(int i = 0; i < temperatures.length; i++){
            if(indexOfTemperatures.empty() || temperatures[i] < temperatures[indexOfTemperatures.peek()]){
                indexOfTemperatures.push(i);
            }

            while(temperatures[i] > temperatures[indexOfTemperatures.peek()]) {
                int previousIndex = indexOfTemperatures.pop();
                int numberOfDays = i - previousIndex;
                result[previousIndex] = numberOfDays;
                if(indexOfTemperatures.empty()){
                    break;
                }
            }
            indexOfTemperatures.push(i);

        }

        return result;
    }
}
