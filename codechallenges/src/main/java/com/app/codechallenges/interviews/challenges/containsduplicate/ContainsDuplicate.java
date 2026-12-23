package com.app.codechallenges.interviews.challenges.containsduplicate;

import java.util.HashSet;

public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        HashSet hashSet = new HashSet<>();
        for (int n : nums) {
            if(hashSet.contains(n)) return true;
            else hashSet.add(n);
        }
        return false;
    }
}
