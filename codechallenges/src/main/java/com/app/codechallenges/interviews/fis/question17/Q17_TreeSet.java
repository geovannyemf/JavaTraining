package com.app.codechallenges.interviews.fis.question17;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Q17_TreeSet {

    public String iterateValues() {
        Set<Integer> values = new TreeSet<>(Arrays.asList(8, 3, 15, 1));
        StringBuilder sb = new StringBuilder();
        for (Integer v : values) {
            sb.append(v);
        }
        return sb.toString();
    }
}
