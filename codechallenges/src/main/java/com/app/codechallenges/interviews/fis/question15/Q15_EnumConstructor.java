package com.app.codechallenges.interviews.fis.question15;

public class Q15_EnumConstructor {

    enum Status {
        NEW,
        ACTIVE,
        CLOSED;

        private Status() {
            System.out.println("X");
        }
    }

    public static String captureOutput() {
        StringBuilder sb = new StringBuilder();
        // Enum constants are initialized once when the class loads.
        // Each constant triggers the constructor once: NEW, ACTIVE, CLOSED = 3 times.
        for (Status s : Status.values()) {
            sb.append("X");
        }
        return sb.toString();
    }
}
