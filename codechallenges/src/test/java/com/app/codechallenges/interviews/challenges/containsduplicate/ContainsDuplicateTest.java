package com.app.codechallenges.interviews.challenges.containsduplicate;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContainsDuplicateTest {

    private final ContainsDuplicate solution = new ContainsDuplicate();

    @Test
    void withDuplicate() {
        assertTrue(solution.containsDuplicate(new int[]{1, 2, 3, 1}));
    }

    @Test
    void withoutDuplicate() {
        assertFalse(solution.containsDuplicate(new int[]{1, 2, 3, 4}));
    }

    @Test
    void multipleDuplicates() {
        assertTrue(solution.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}));
    }

    @Test
    void singleElement() {
        assertFalse(solution.containsDuplicate(new int[]{1}));
    }

    @Test
    void emptyArray() {
        assertFalse(solution.containsDuplicate(new int[]{}));
    }
}
