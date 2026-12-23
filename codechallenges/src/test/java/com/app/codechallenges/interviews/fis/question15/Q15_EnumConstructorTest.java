package com.app.codechallenges.interviews.fis.question15;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Q15_EnumConstructorTest {

    @Test
    void enumConstructorRunsOncePerConstant() {
        // Status has 3 constants: NEW, ACTIVE, CLOSED
        // Constructor runs once per constant = 3 times = "XXX"
        String output = Q15_EnumConstructor.captureOutput();
        assertEquals("XXX", output);
    }

    @Test
    void enumValuesCount() {
        assertEquals(3, Q15_EnumConstructor.Status.values().length);
    }

    @Test
    void reusingConstantDoesNotTriggerConstructorAgain() {
        // Accessing the same constant multiple times does not re-run the constructor
        Q15_EnumConstructor.Status s1 = Q15_EnumConstructor.Status.NEW;
        Q15_EnumConstructor.Status s2 = Q15_EnumConstructor.Status.NEW;
        assertSame(s1, s2); // same object reference
    }
}
