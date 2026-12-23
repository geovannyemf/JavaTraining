package com.app.codechallenges.interviews.fis.question19;

import org.junit.jupiter.api.Test;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

class Q19_FunctionalInterfacesTest {

    @Test
    void option1_predicate_compiles_and_works() {
        Predicate<String> checker = Q19_FunctionalInterfaces.option1();
        assertTrue(checker.test(""));
        assertFalse(checker.test("hello"));
    }

    @Test
    void option2_fixed_bifunction_works_with_wrapper() {
        BiFunction<Double, Double, Double> oper = Q19_FunctionalInterfaces.option2Fixed();
        assertEquals(5.0, oper.apply(2.0, 3.0));
    }

    @Test
    void option3_function_converts_integer_to_string() {
        Function<Integer, String> converter = Q19_FunctionalInterfaces.option3();
        assertEquals("42", converter.apply(42));
    }

    @Test
    void option4_consumer_discards_result_no_exception() {
        Consumer<Integer> action = Q19_FunctionalInterfaces.option4();
        assertDoesNotThrow(() -> action.accept(5));
    }
}
