package com.app.codechallenges.interviews.fis.question4;

public class Q4_ArrayBasics {

    // 1. Array indexes start from 0
    public int getFirstElement(int[] arr) {
        return arr[0];
    }

    // 2. Accessing out of bounds throws RuntimeException (NOT compile error)
    public String accessOutOfBounds(int[] arr, int index) {
        try {
            return "Value: " + arr[index];
        } catch (ArrayIndexOutOfBoundsException e) {
            return "RuntimeException: " + e.getMessage();
        }
    }

    // 3. Array stores only ONE type -- int[] cannot hold double
    public int[] intOnlyArray() {
        return new int[]{1, 2, 3};
    }

    // 4. Assigning array creates a reference (shallow), not a deep copy
    public boolean isShallowCopy(int[] original) {
        int[] reference = original;
        reference[0] = 99;
        return original[0] == 99; // true -- same memory
    }
}
