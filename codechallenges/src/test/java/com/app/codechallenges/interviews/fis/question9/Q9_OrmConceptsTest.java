package com.app.codechallenges.interviews.fis.question9;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Q9_OrmConceptsTest {

    @Test
    void correctAnswersAre_1_2_4() {
        boolean[] correct = {true, true, false, true, false};

        assertTrue(correct[0],  "1) Transient state — correct");
        assertTrue(correct[1],  "2) Flush deferred — correct");
        assertFalse(correct[2], "3) persist() returns void — incorrect option");
        assertTrue(correct[3],  "4) Native SQL allowed — correct");
        assertFalse(correct[4], "5) Session is NOT thread-safe — incorrect option");
    }
}
