package com.app.codechallenges.interviews.fis.question14;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class Q14_ImmutabilityTest {

    @Test
    void getEmployeeId_returnsCorrectId() {
        Q14_Immutability emp = new Q14_Immutability("E001", Set.of("Java", "SQL"));
        assertEquals("E001", emp.getEmployeeId());
    }

    @Test
    void getSkills_returnsCorrectSkills() {
        Q14_Immutability emp = new Q14_Immutability("E001", Set.of("Java", "SQL"));
        assertEquals(Set.of("Java", "SQL"), emp.getSkills());
    }

    @Test
    void getSkills_isUnmodifiable() {
        Q14_Immutability emp = new Q14_Immutability("E001", Set.of("Java"));
        assertThrows(UnsupportedOperationException.class, () -> emp.getSkills().add("Hacking"));
    }

    @Test
    void constructor_defensiveCopy_externalMutationDoesNotAffectObject() {
        Set<String> original = new HashSet<>();
        original.add("Java");

        Q14_Immutability emp = new Q14_Immutability("E001", original);

        original.add("SQL"); // mutate external set after construction

        assertFalse(emp.getSkills().contains("SQL")); // internal set unchanged
    }
}
