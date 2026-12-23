package com.app.codechallenges.interviews.fis.question17;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Q17_TreeSetTest {

    @Test
    void treeset_sorts_and_iterates_in_natural_order() {
        Q17_TreeSet q = new Q17_TreeSet();
        assertEquals("13815", q.iterateValues());
    }
}
