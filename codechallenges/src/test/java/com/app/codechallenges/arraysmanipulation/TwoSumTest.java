package com.app.codechallenges.arraysmanipulation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link TwoSum} class.
 * <p>
 * These tests validate that the twoSum method correctly finds pairs of indices
 * whose elements sum to a given target value.
 */
public class TwoSumTest {

    /**
     * Tests a basic case where a valid pair exists in the array.
     * Expected pair: indices 0 and 1 -> nums[0] + nums[1] == 9
     */
    @Test
    void testValidPairFound() {
        int[] result = TwoSum.twoSum(new int[]{2, 7, 11, 15}, 9);
        assertArrayEquals(new int[]{0, 1}, result);
    }

    /**
     * Tests an array with multiple valid pairs.
     * Only one valid pair is expected to be returned, based on the first match found.
     */
    @Test
    void testMultipleValidPairs() {
        int[] result = TwoSum.twoSum(new int[]{1, 3, 2, 4, 5}, 6);
        assertTrue(result.length == 2);
        assertEquals(6, new int[]{1, 3, 2, 4, 5}[result[0]] + new int[]{1, 3, 2, 4, 5}[result[1]]);
    }

    /**
     * Tests the behavior when no valid pair is present in the array.
     * An empty array is expected as output.
     */
    @Test
    void testNoValidPair() {
        int[] result = TwoSum.twoSum(new int[]{1, 2, 3}, 10);
        assertArrayEquals(new int[0], result);
    }

    /**
     * Tests a case where the array contains duplicate values that form a valid pair.
     * Verifies that different indices are used even if values are equal.
     */
    @Test
    void testPairWithDuplicates() {
        int[] result = TwoSum.twoSum(new int[]{3, 3}, 6);
        assertArrayEquals(new int[]{0, 1}, result);
    }

    /**
     * Tests the method with a large negative target.
     * Validates that the method works with negative numbers.
     */
    @Test
    void testNegativeTarget() {
        int[] result = TwoSum.twoSum(new int[]{-5, -2, -3, -4}, -7);
        assertArrayEquals(new int[]{0, 1}, result);
    }
}

