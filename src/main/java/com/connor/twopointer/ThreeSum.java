package com.connor.twopointer;

import java.util.*;

public class ThreeSum {
    static void main(String[] args){

        threeSum(new int[]{-1, 0, 1, 2, -1, -4});


    }

    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();
        for (int fixedPointer = 0; fixedPointer < nums.length - 2; fixedPointer++){
            int leftPointer = fixedPointer + 1;
            int rightPointer = nums.length - 1;

            while(rightPointer > leftPointer) {
                int sum = nums[fixedPointer] + nums[leftPointer] + nums[rightPointer];
                if(sum == 0 && validPointers(leftPointer, rightPointer, fixedPointer)){
                    result.add(List.of(nums[leftPointer], nums[fixedPointer], nums[rightPointer]));
                    leftPointer++;
                    rightPointer--;
                }
                if(sum > 0){
                    rightPointer--;
                }
                if(sum < 0){
                    leftPointer++;
                }
            }

        }

        return new ArrayList<>(result);


    }

    static boolean validPointers(int leftPointer, int rightPointer, int fixedPointer){
        if(leftPointer != rightPointer && leftPointer != fixedPointer && rightPointer != fixedPointer){
            return true;
        }
        return false;
    }


}
