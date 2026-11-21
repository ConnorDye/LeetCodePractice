package com.connor.twopointer;

import java.util.stream.Stream;

// A phrase is a palindrome if,
// after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters,
// it reads the same forward and backward. Alphanumeric characters include letters and number
public class ValidPalindrome {
    public static boolean isPalindrome(String str) {
        Character[] arr = standardizeInput(str);
        if (arr.length == 0) {
            return true;
        }
        int leftPointer = 0;
        int rightPointer = arr.length - 1;

        while (leftPointer < rightPointer) {
            if(!arr[leftPointer].equals(arr[rightPointer])) {
                return false;
            }
            leftPointer++;
            rightPointer--;
        }

        return true;

    }

    public static Character[] standardizeInput(String str) {
        return str.chars()
                .map(Character::toLowerCase)
                .filter(Character::isLetterOrDigit)
                .mapToObj(c -> (char) c)
                .toArray(Character[]::new);
    }
}
