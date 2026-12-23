package com.app.codechallenges.interviews.fis.question1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Q1_GreedyStringCostTest {

    @Test
    void codedecode_returns_24() {
        assertEquals(24, Q1_GreedyStringCost.minCost("codedecode"));
    }

    @Test
    void single_char_costs_4() {
        assertEquals(4, Q1_GreedyStringCost.minCost("a"));
    }

    @Test
    void repeated_string_uses_copy() {
        assertEquals(12, Q1_GreedyStringCost.minCost("abab"));
    }
}
