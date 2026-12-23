package com.app.codechallenges.interviews.fis.question21;

import java.util.stream.IntStream;

public class Q21_StableSignal {

    public int[] stabilize(String[] patterns) {
        int[] result = new int[patterns.length];
        for (int i = 0; i < patterns.length; i++) {
            result[i] = countReplacements(patterns[i]);
        }
        return result;
    }

    // Imperative approach
    public int countReplacements(String s) {
        int count = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                count++;
            }
        }
        return count;
    }

    // Functional approach
    public int countReplacementsStream(String s) {
        return (int) IntStream.range(0, s.length() - 1)
                .filter(i -> s.charAt(i) == s.charAt(i + 1))
                .count();
    }
}
