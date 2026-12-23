package com.app.codechallenges.leetcode.twosum;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static int [] twoSum(int [] arr, int target){
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(arr[i], i);
        }
        return new int[]{};
    }
    public static void main(String [] arg) {
        int [] test = new int[]{2,3,5,7};
        int target  = 7;
        for (int i : twoSum(test, target)) {
            System.out.print(i+",");
        }
    }
}