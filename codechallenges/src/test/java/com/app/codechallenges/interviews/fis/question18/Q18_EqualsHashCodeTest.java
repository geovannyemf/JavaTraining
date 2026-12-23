package com.app.codechallenges.interviews.fis.question18;

import com.app.codechallenges.interviews.fis.question18.Q18_EqualsHashCode.Person;
import com.app.codechallenges.interviews.fis.question18.Q18_EqualsHashCode.CollisionDemo;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class Q18_EqualsHashCodeTest {

    // Option A: equals=true => hashCode MUST be equal
    @Test
    void equalObjectsMustHaveSameHashCode() {
        Person a = new Person("Pedro", 30);
        Person b = new Person("Pedro", 30);

        assertTrue(a.equals(b));
        assertEquals(a.hashCode(), b.hashCode());
    }

    // Option B (FALSE): equals=true but hashcodes differ => violates contract
    // We just verify the contract holds with a correct implementation
    @Test
    void equalObjectsNeverHaveDifferentHashCode() {
        Person a = new Person("Ana", 25);
        Person b = new Person("Ana", 25);

        if (a.equals(b)) {
            assertEquals(a.hashCode(), b.hashCode(), "Contract violated: equal objects must have same hashCode");
        }
    }

    // Option C (FALSE): unequal objects CAN share the same hashCode (collision)
    @Test
    void unequalObjectsCanShareHashCode() {
        // "Aa" and "BB" are different strings but produce hashCode 2112
        CollisionDemo x = new CollisionDemo("Aa");
        CollisionDemo y = new CollisionDemo("BB");

        assertFalse(x.equals(y));               // they are NOT equal
        assertEquals(x.hashCode(), y.hashCode()); // but same hashCode (collision)
    }

    // Option D (TRUE): equals=false but same hashCode is allowed
    @Test
    void unequalObjectsWithSameHashCodeStillWorkInHashMap() {
        CollisionDemo x = new CollisionDemo("Aa");
        CollisionDemo y = new CollisionDemo("BB");

        HashMap<CollisionDemo, String> map = new HashMap<>();
        map.put(x, "value-Aa");
        map.put(y, "value-BB");

        // HashMap handles the collision via equals, so both entries coexist
        assertEquals(2, map.size());
        assertEquals("value-Aa", map.get(x));
        assertEquals("value-BB", map.get(y));
    }
}
