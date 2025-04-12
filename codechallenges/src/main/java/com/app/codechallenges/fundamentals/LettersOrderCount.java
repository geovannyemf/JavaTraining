package com.app.codechallenges.fundamentals;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/**
 * Utility class for counting the frequency of characters in a string
 * and returning the result in descending order based on frequency.
 * <p>
 * Example:
 * Input: "WWCWMCMMW"  
 * Output: W = 4, M = 3, C = 1
 * </p>
 */
public class LettersOrderCount {

    /**
     * Counts the frequency of each character in the input string and
     * returns a {@link TreeMap} sorted in descending order of frequency.
     * <p>
     * If two characters have the same frequency, the one with the
     * lexicographically higher character (e.g., 'W' > 'M') comes first.
     * </p>
     *
     * @param text The input string containing characters to be counted.
     * @return A TreeMap with characters as keys and their frequency as values,
     *         sorted by descending frequency and then descending character.
     */
    public static TreeMap<Character, Integer> orderLettersWithTreeM(String text) {
        // Step 1: Count frequencies using HashMap
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char ch : text.toCharArray()) {
            frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Sort using TreeMap with a custom comparator
        TreeMap<Character, Integer> sortedMap = new TreeMap<>((char1, char2) -> {
            int freqCompare = frequencyMap.get(char2).compareTo(frequencyMap.get(char1));
            if (freqCompare == 0) {
                // If frequencies are equal, sort by descending character
                return char2.compareTo(char1);
            }
            return freqCompare;
        });

        // Step 3: Populate the TreeMap with data from frequencyMap
        sortedMap.putAll(frequencyMap);
        return sortedMap;
    }

    /**
     * Manually sorts the frequency of a predefined set of characters ('W', 'M', 'C')
     * found in the input string using a basic bubble sort algorithm.
     * <p>
     * The method is tailored for a specific, known set of characters and does not scale
     * dynamically for arbitrary input.
     * </p>
     *
     * @param input The input string to process.
     * @return A Map with characters as keys and their frequency in descending order.
     */
    public static Map<Character, Integer> orderLettersWithHashM(String input) {

        // Step 1: Define the characters to track
        char[] characters = { 'W', 'M', 'C' };
        int[] frequencies = new int[characters.length];

        // Step 2: Count the frequency of each known character
        for (char ch : input.toCharArray()) {
            for (int i = 0; i < characters.length; i++) {
                if (ch == characters[i]) {
                    frequencies[i]++;
                    break;
                }
            }
        }

        // Step 3: Sort both arrays in descending order using bubble sort
        for (int i = 0; i < frequencies.length - 1; i++) {
            for (int j = 0; j < frequencies.length - i - 1; j++) {
                if (frequencies[j] < frequencies[j + 1]) {
                    // Swap frequencies
                    int tempFreq = frequencies[j];
                    frequencies[j] = frequencies[j + 1];
                    frequencies[j + 1] = tempFreq;

                    // Swap corresponding characters
                    char tempChar = characters[j];
                    characters[j] = characters[j + 1];
                    characters[j + 1] = tempChar;
                }
            }
        }

        // Step 4: Create the resulting map
        Map<Character, Integer> freqCharacters = new HashMap<>();
        for (int i = 0; i < frequencies.length; i++) {
            freqCharacters.put(characters[i], frequencies[i]);
        }

        return freqCharacters;
    }
}
