package com.app.codechallenges.fundamentals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import java.util.TreeMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Unit tests for the {@link LettersOrderCount} utility class.
 * <p>
 * These tests verify the correct character frequency counting and sorting logic,
 * using both TreeMap-based and manually sorted HashMap implementations.
 * </p>
 */
public class LettersOrderCountTest {

    private String text;

    /**
     * Initializes a sample input string before each test.
     */
    @BeforeEach
    public void before() {
        text = "WCWMCWWMWWMC";
    }

    /**
     * Disabled test that prints the results of character frequency counting
     * using the TreeMap-based approach.
     * <p>
     * This test is meant for manual verification and debugging purposes.
     * </p>
     */
    @Disabled
    @Test
    public void testLetters() {
        TreeMap<Character, Integer> sortedMap = LettersOrderCount.orderLettersWithTreeM(text);
        for (Map.Entry<Character, Integer> entry : sortedMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }

    /**
     * Disabled test that prints the results of character frequency counting
     * using the HashMap-based approach with manual bubble sort logic.
     * <p>
     * This test is useful for checking the manual implementation output.
     * </p>
     */
    @Disabled
    @Test
    public void testLettersHashMap() {
        Map<Character, Integer> map = LettersOrderCount.orderLettersWithHashM(text);
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }

    /**
     * Parameterized test to validate multiple scenarios for the `orderLettersWithTreeM` method.
     * <p>
     * This test compares the output character frequencies and their order against expected strings.
     * </p>
     *
     * @param text     The input string of characters to be counted.
     * @param expected The expected output as a semicolon-separated list of character:frequency pairs.
     */
    @ParameterizedTest
    @CsvSource({
        "WCWMCWWMWWMMC, W:6;M:4;C:3",
        "AAABBBCCC, C:3;B:3;A:3",
        "XYZXYZXY, Y:3;X:3;Z:2"
    })
    public void testLettersWithParameterized(String text, String expected) {
        TreeMap<Character, Integer> sortedMap = LettersOrderCount.orderLettersWithTreeM(text);

        // Convert map entries to the format "char:frequency;char:frequency"
        String result = sortedMap.entrySet().stream()
                .map(e -> e.getKey() + ":" + e.getValue())
                .reduce((a, b) -> a + ";" + b)
                .orElse("");

        assertEquals(expected, result);
    }
}
