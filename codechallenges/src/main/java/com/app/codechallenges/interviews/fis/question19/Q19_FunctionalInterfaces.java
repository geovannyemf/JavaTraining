package com.app.codechallenges.interviews.fis.question19;

import java.util.function.*;

public class Q19_FunctionalInterfaces {

    // Option 1 - compiles: Predicate<String> receives String, returns boolean
    public static Predicate<String> option1() {
        return s -> s.isEmpty();
    }

    // Option 2 - DOES NOT COMPILE: double (primitive) has no method references
    // BiFunction<Double, Double, Double> oper = double::sum;  // compile error
    public static BiFunction<Double, Double, Double> option2Fixed() {
        return Double::sum; // correct: Double (wrapper class)
    }

    // Option 3 - compiles: Function<Integer, String> receives Integer, returns String
    public static Function<Integer, String> option3() {
        return n -> String.valueOf(n);
    }

    // Option 4 - compiles: Consumer<Integer> receives Integer, returns void
    // x*2 result is discarded — Java allows this (expression statement)
    public static Consumer<Integer> option4() {
        return x -> {
            int ignored = x * 2;
        };
    }
}
