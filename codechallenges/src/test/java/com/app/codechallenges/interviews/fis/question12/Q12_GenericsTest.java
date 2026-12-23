package com.app.codechallenges.interviews.fis.question12;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class Q12_GenericsTest {

    private final Q12_Generics q = new Q12_Generics();

    @Test
    void correctDeclarationReturnsMap() {
        Map<Long, ? extends CharSequence> map = q.getCorrectDeclaration();
        assertNotNull(map);
    }

    @Test
    void sumNumbersWorksWithIntegers() {
        List<Integer> ints = List.of(1, 2, 3);
        assertEquals(6.0, q.sumNumbers(ints));
    }

    @Test
    void sumNumbersWorksWithDoubles() {
        List<Double> doubles = List.of(1.5, 2.5);
        assertEquals(4.0, q.sumNumbers(doubles));
    }

    @Test
    void addNumbersFillsList() {
        List<Number> list = new ArrayList<>();
        q.addNumbers(list, 3);
        assertEquals(List.of(1, 2, 3), list);
    }

    @Test
    void getLengthWorksWithString() {
        assertEquals(5, q.getLength("hello"));
    }

    @Test
    void getLengthWorksWithStringBuilder() {
        assertEquals(3, q.getLength(new StringBuilder("abc")));
    }
}
