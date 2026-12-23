package com.app.codechallenges.interviews.fis.question13;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Q13_SerializationTest {

    @Test
    void statusIsNullAfterDeserialization() throws Exception {
        PremiumAccount result = Q13_Serialization.serializeAndDeserialize();
        assertNull(result.status, "transient field should be null after deserialization");
    }

    @Test
    void statusBeforeSerializationIsPremiumCreated() {
        PremiumAccount account = new PremiumAccount();
        assertEquals("PREMIUM_CREATED", account.status);
    }
}
