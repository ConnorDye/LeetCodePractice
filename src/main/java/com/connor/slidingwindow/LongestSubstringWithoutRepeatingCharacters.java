package com.connor.slidingwindow;

import java.util.HashSet;

/**
 * Write a function to return the length of the longest substring of s in which every character is distinct.
 * A substring is a contiguous block of characters, so "bcd" is a substring of "abcde" but "ace" is not.
 */
public class LongestSubstringWithoutRepeatingCharacters {
    //Algorthim Functionality
    //If character set contains the letter,
    // 1.) move left pointer over until the duplicate character no longer equals to rightPointer,
    // 2.) remove each character from HashSet along the way
    // 3.) maxLength = Math.max(maxLength, rightPointer - leftPointer)
    //If character set doesn't contain letter, increment rightPointer
    public int longestSubstringWithoutRepeat(String s) {
        char[] arr = s.toCharArray();
        int leftPointer = 0;
        int rightPointer = 0;
        int maxLength = 0;
        HashSet<Character> characterSet = new HashSet<>();


        while (rightPointer < arr.length ) {
            if (!characterSet.contains(arr[rightPointer])) {
                characterSet.add(arr[rightPointer]);
                maxLength = Math.max(maxLength, (rightPointer - leftPointer) + 1);
                rightPointer++;
                continue;
            }
            while(true) {
                if(arr[leftPointer] == arr[rightPointer]) {
                    characterSet.remove(arr[leftPointer]);
                    leftPointer++;
                    break;
                } else{
                    characterSet.remove(arr[leftPointer]);
                    leftPointer++;
                }
            }
        }
        // Your code goes here
        return maxLength;
    }

}
