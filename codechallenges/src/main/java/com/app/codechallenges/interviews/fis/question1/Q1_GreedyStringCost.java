package com.app.codechallenges.interviews.fis.question1;

/**
 * Q1: Minimum cost to construct a string using two operations:
 * - Add a single character: costs 4 credits
 * - Copy any suffix and append it: costs 4 credits
 * Goal: build "codedecode" with minimum credits.
 */
public class Q1_GreedyStringCost {

    public static int minCost(String target) {
        int cost = 0;
        int i = 0;

        while (i < target.length()) {
            int bestLen = 0;

            for (int start = 0; start < i; start++) {
                int len = 0;
                // the copied substring must be fully within already-built chars [0..i)
                while (start + len < i
                        && i + len < target.length()
                        && target.charAt(start + len) == target.charAt(i + len)) {
                    len++;
                }
                if (len > bestLen) bestLen = len;
            }

            if (bestLen > 1) {
                cost += 4;
                i += bestLen;
            } else {
                cost += 4;
                i += 1;
            }
        }

        return cost;
    }
}
