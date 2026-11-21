package com.connor.arrays;

// {2, 7, 10, 11}  & target = 9


import java.util.HashMap;



public class TwoSum {
    //O(n^2)
    public static int[] twoSum2(int[] nums, int target) {
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }

    //{2, 7, 16, 19},, target = 9

    //{2, 0}
    //{
    public static int[] twoSum(int[] nums, int target) {
        //targetDifference calculates the difference between the target number
        //and the current value at index[i] where i = any number in the length of the array
        //we store this to find a match between value = key which tells us we have our combination
        HashMap<Integer, Integer> targetDifference = new HashMap<Integer, Integer>();
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int difference =  target - nums[i];
            if (targetDifference.containsKey(difference)) {
                result[0] = i;
                result[1] = targetDifference.get(difference);
                break;
            }
            targetDifference.put(nums[i], i);
        }
        return result;
    }


}
