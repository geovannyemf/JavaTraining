package com.app.codechallenges.sorting;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the {@link AlgorithmQuickSort} class.
 * <p>
 * These tests verify the correctness of the QuickSort algorithm implementation
 * across a variety of input scenarios.
 * </p>
 */
public class AlgorithmQuickSortTest {

    private AlgorithmQuickSort quickSort;

    /**
     * Initializes the QuickSort instance before each test.
     */
    @BeforeEach
    void setUp() {
        quickSort = new AlgorithmQuickSort();
    }

    /**
     * Test sorting an already sorted array.
     */
    @Test
    void testAlreadySortedArray() {
        int[] input = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        quickSort.quickSort(input, 0, input.length - 1);
        assertArrayEquals(expected, input);
    }

    /**
     * Test sorting an array with all identical elements.
     */
    @Test
    void testAllSameElements() {
        int[] input = {7, 7, 7, 7, 7};
        int[] expected = {7, 7, 7, 7, 7};

        quickSort.quickSort(input, 0, input.length - 1);
        assertArrayEquals(expected, input);
    }

    /**
     * Test sorting an array with negative, zero, and positive numbers.
     */
    @Test
    void testMixedNumbers() {
        int[] input = {-2, 0, 5, -1, 3};
        int[] expected = {-2, -1, 0, 3, 5};

        quickSort.quickSort(input, 0, input.length - 1);
        assertArrayEquals(expected, input);
    }

    /**
     * Test sorting a reverse-ordered array (worst-case for some quicksorts).
     */
    @Test
    void testReverseOrderedArray() {
        int[] input = {9, 7, 5, 3, 1};
        int[] expected = {1, 3, 5, 7, 9};

        quickSort.quickSort(input, 0, input.length - 1);
        assertArrayEquals(expected, input);
    }

    /**
     * Test sorting a small array with only one element (base case).
     */
    @Test
    void testSingleElementArray() {
        int[] input = {42};
        int[] expected = {42};

        quickSort.quickSort(input, 0, input.length - 1);
        assertArrayEquals(expected, input);
    }
}
