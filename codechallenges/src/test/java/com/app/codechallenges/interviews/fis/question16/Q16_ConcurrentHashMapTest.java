package com.app.codechallenges.interviews.fis.question16;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class Q16_ConcurrentHashMapTest {

    @Test
    void option2_hashMapVariableCanReferenceConcurrentHashMap() {
        Map<String, String> map = Q16_ConcurrentHashMap.option2_polymorphism();
        assertNotNull(map);
        assertEquals("value", map.get("key"));
    }

    @Test
    void option4_nullKeyThrowsNullPointerException() {
        assertTrue(Q16_ConcurrentHashMap.option4_nullNotPermitted());
    }

    @Test
    void option4_nullValueThrowsNullPointerException() {
        assertTrue(Q16_ConcurrentHashMap.option4_nullValueNotPermitted());
    }

    @Test
    void hashMapAllowsNullKey() {
        assertTrue(Q16_ConcurrentHashMap.hashMapAllowsNull());
    }

    @Test
    void option1_disproof_concurrentCounterReaches100() throws InterruptedException {
        int result = Q16_ConcurrentHashMap.concurrentCounter();
        assertEquals(100, result);
    }

    @Test
    void weaklyConsistentIterationDoesNotThrow() {
        assertTrue(Q16_ConcurrentHashMap.weaklyConsistentIteration());
    }

    @Test
    void hashMapFailsFastDuringIteration() {
        assertTrue(Q16_ConcurrentHashMap.failFastHashMap());
    }
}
