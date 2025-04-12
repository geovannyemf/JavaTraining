package com.app.codechallenges.arraysmanipulation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.app.codechallenges.arraysmanipulation.services.ArrayProviderService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.mockito.Mockito;

/**
 * Unit tests for the {@link MedianSortedArray} class.
 * <p>
 * This test suite verifies the correct calculation of the median
 * from two integer arrays retrieved from an external {@link ArrayProviderService}.
 * <p>
 * The {@code ArrayProviderService} is mocked using Mockito to provide controlled input data
 * for deterministic and isolated unit testing.
 */
class MedianSortedArrayTest {

    private ArrayProviderService arrayProvider;
    private MedianSortedArray medianSortedArray;

    /**
     * Initializes a new mocked instance of {@link ArrayProviderService}
     * and injects it into a new {@link MedianSortedArray} object before each test.
     */
    @BeforeEach
    void setUp() {
        arrayProvider = Mockito.mock(ArrayProviderService.class);
        medianSortedArray = new MedianSortedArray(arrayProvider);
    }

    /**
     * Tests the median calculation with an odd total number of elements.
     * Expected median: 2.0 from merged array [1, 2, 3].
     */
    @Test
    void testCalculateMedianOddNumberOfElements() {
        Mockito.when(arrayProvider.getFirstArray()).thenReturn(new int[]{1, 3});
        Mockito.when(arrayProvider.getSecondArray()).thenReturn(new int[]{2});

        double median = medianSortedArray.findMedianSortedArrays();
        assertEquals(2.0, median);
    }

    /**
     * Tests the median calculation with an even total number of elements.
     * Expected median: 2.5 from merged array [1, 2, 3, 4].
     */
    @Test
    void testCalculateMedianEvenNumberOfElements() {
        Mockito.when(arrayProvider.getFirstArray()).thenReturn(new int[]{1, 2});
        Mockito.when(arrayProvider.getSecondArray()).thenReturn(new int[]{3, 4});

        double median = medianSortedArray.findMedianSortedArrays();
        assertEquals(2.5, median);
    }

    /**
     * Tests the median calculation with negative numbers.
     * Expected median: -2.0 from merged array [-3, -2, -1].
     */
    @Test
    void testCalculateMedianWithNegativeNumbers() {
        Mockito.when(arrayProvider.getFirstArray()).thenReturn(new int[]{-3, -1});
        Mockito.when(arrayProvider.getSecondArray()).thenReturn(new int[]{-2});

        double median = medianSortedArray.findMedianSortedArrays();
        assertEquals(-2.0, median);
    }

    /**
     * Tests the median when the first array is empty.
     * Expected median: 7.0 from merged array [5, 7, 9].
     */
    @Test
    void testCalculateMedianWithEmptyFirstArray() {
        Mockito.when(arrayProvider.getFirstArray()).thenReturn(new int[]{});
        Mockito.when(arrayProvider.getSecondArray()).thenReturn(new int[]{5, 7, 9});

        double median = medianSortedArray.findMedianSortedArrays();
        assertEquals(7.0, median);
    }

    /**
     * Tests the median when the second array is empty.
     * Expected median: 15.0 from merged array [10, 20].
     */
    @Test
    void testCalculateMedianWithEmptySecondArray() {
        Mockito.when(arrayProvider.getFirstArray()).thenReturn(new int[]{10, 20});
        Mockito.when(arrayProvider.getSecondArray()).thenReturn(new int[]{});

        double median = medianSortedArray.findMedianSortedArrays();
        assertEquals(15.0, median);
    }

    /**
     * Tests the behavior when both arrays are empty.
     * Assumes that the method returns 0.0 in this case by design.
     * This case may also represent a candidate for exception handling, depending on the implementation.
     */
    @Test
    void testCalculateMedianWithBothArraysEmpty() {
        Mockito.when(arrayProvider.getFirstArray()).thenReturn(new int[]{});
        Mockito.when(arrayProvider.getSecondArray()).thenReturn(new int[]{});

        double median = medianSortedArray.findMedianSortedArrays();
        assertEquals(0.0, median);
    }
}
