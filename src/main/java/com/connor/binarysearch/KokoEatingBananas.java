package com.connor.binarysearch;

import java.util.Arrays;

/**
 * Koko loves to eat bananas. There are n piles of bananas, the ith pile has piles[i] bananas.
 * The guards have gone and will come back in h hours.
 *
 * Koko can decide her bananas-per-hour eating speed of k. Each hour, she chooses some pile of bananas
 * and eats k bananas from that pile. If the pile has less than k bananas, she eats all of them instead
 * and will not eat any more bananas during this hour.
 *
 * Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.
 *
 * Return the minimum integer k such that she can eat all the bananas within h hours.
 */

//Input: piles = [3,6,7,11], h = 8
//Output: 4

//3 -> k = 3 bananas per hour and h is 1
//6 -> k = 3 bananas per hour and h is 2
//7 ->

//For each hour, our target will be the smallest value closest to k will be the pile[i]
public class KokoEatingBananas {
    //h - hours that guards are gone
    //piles[i] the number of piles of bananas where n is length of array and i is a pile
    //k - bananas eaten per hour
    //
    public int minEatingSpeedBruteForce(int[] piles, int h) {
        int bananaRatePerHour = 1;
        Arrays.sort(piles);
        //The guards have gone and will come back in h hours.
        while(calculateNumberOfHoursForGivenRate(piles, bananaRatePerHour) > h){
            bananaRatePerHour++;
            calculateNumberOfHoursForGivenRate(piles, bananaRatePerHour);
        }
        return bananaRatePerHour;
    }

    /**
     * Binary Search
     * @param piles
     * @param h
     * @return
     */
    public int minEatingSpeed(int[] piles, int h) {
        if(piles == null || piles.length == 0) {return 0;}

        int left = 0;
        int right = Arrays.stream(piles).max().getAsInt();

        while(left < right){
            int mid = left + (right - left) / 2;
            if(calculateNumberOfHoursForGivenRate(piles, mid) > h){
                left = mid + 1;
            } else {
                right = mid;
            }
        }


        return left;
    }

    public int calculateNumberOfHoursForGivenRate(int[] piles, int bananaRatePerHour) {
        int totalTimeTaken = 0;
        for (int pile : piles) {
            totalTimeTaken += Math.ceilDiv(pile, bananaRatePerHour);
        }
        return totalTimeTaken;
    }
}
