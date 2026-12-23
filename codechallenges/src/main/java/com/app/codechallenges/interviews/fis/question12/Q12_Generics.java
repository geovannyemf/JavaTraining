package com.app.codechallenges.interviews.fis.question12;

import java.util.*;

public class Q12_Generics {

    // Correct declaration: wildcard with upper bound
    public Map<Long, ? extends CharSequence> getCorrectDeclaration() {
        return new HashMap<Long, String>();
    }

    // PECS: Producer Extends -- read from collection
    public double sumNumbers(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) total += n.doubleValue();
        return total;
    }

    // PECS: Consumer Super -- write to collection
    public void addNumbers(List<? super Integer> list, int count) {
        for (int i = 1; i <= count; i++) list.add(i);
    }

    // Bounded type parameter -- restricts T at class/method definition
    public <T extends CharSequence> int getLength(T value) {
        return value.length();
    }
}
