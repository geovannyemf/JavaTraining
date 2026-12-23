package com.app.codechallenges.interviews.fis.question21;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Q21_StableSignalTest {

    private Q21_StableSignal solution;

    @BeforeEach
    void setUp() {
        solution = new Q21_StableSignal();
    }

    @Test
    void testExample1() {
        assertArrayEquals(new int[]{1, 1, 0}, solution.stabilize(new String[]{"add", "book", "break"}));
    }

    @Test
    void testExample2() {
        assertArrayEquals(new int[]{2, 3, 2, 1}, solution.stabilize(new String[]{"success", "committee", "address", "apple"}));
    }

    @Test
    void testNoReplacements() {
        assertEquals(0, solution.countReplacements("break"));
    }

    @Test
    void testSingleChar() {
        assertEquals(0, solution.countReplacements("a"));
    }

    @Test
    void testAllSame() {
        assertEquals(2, solution.countReplacements("aaa"));
    }

    @Test
    void testStreamMatchesImperative() {
        String[] words = {"success", "committee", "address", "apple", "add", "book", "break"};
        for (String w : words) {
            assertEquals(solution.countReplacements(w), solution.countReplacementsStream(w));
        }
    }
}
