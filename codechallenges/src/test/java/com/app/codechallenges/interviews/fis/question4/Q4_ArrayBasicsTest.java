package com.app.codechallenges.interviews.fis.question4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Q4_ArrayBasicsTest {

    private final Q4_ArrayBasics q4 = new Q4_ArrayBasics();

    @Test
    void arrayIndexStartsFromZero() {
        int[] arr = {10, 20, 30};
        assertEquals(10, q4.getFirstElement(arr));
    }

    @Test
    void outOfBoundsIsRuntimeNotCompileError() {
        int[] arr = {1, 2, 3};
        String result = q4.accessOutOfBounds(arr, 5);
        assertTrue(result.startsWith("RuntimeException"));
    }

    @Test
    void assigningArrayIsShallowCopy() {
        int[] arr = {1, 2, 3};
        assertTrue(q4.isShallowCopy(arr));
        assertEquals(99, arr[0]); // original was mutated
    }

    @Test
    void intArrayOnlyStoresInts() {
        int[] arr = q4.intOnlyArray();
        assertEquals(3, arr.length);
        // int[] cannot hold double -- enforced at compile time
    }
}
