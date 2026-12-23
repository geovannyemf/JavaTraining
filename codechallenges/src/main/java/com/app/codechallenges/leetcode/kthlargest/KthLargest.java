package com.app.codechallenges.leetcode.kthlargest;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class KthLargest {

    public int findKthLargest(int[] nums, int k) {
        // TODO: implementar tu solucion aqui
        PriorityQueue<Integer> pq =  new PriorityQueue<>();
        for (int i = 0; i < nums.length; i++) {
            pq.add(Integer.valueOf(nums[i]));
        }
        
        Integer largest = null;
        for(int i = 0; i< nums.length-k;i++){
            pq.poll();
        }
        return pq.peek();
    }

    public static void main(String[] args) {
        KthLargest sol = new KthLargest();
        System.out.println(sol.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2)); // esperado: 5
        System.out.println(sol.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4)); // esperado: 4
    }
}
