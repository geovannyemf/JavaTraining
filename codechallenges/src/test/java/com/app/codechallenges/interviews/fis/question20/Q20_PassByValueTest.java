package com.app.codechallenges.interviews.fis.question20;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Q20_PassByValueTest {

    @Test
    void exchange_doesNotChangeOriginalValues() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        new Q20_PassByValue().execute();

        System.setOut(System.out);
        String[] lines = out.toString().trim().split("\\r?\\n");

        assertEquals("first=10 second=20", lines[0]);
        assertEquals("first=10 second=20", lines[1]); // no change -- pass by value
    }
}
