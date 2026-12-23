package com.app.codechallenges.interviews.fis.question11;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Q11_SingletonPatternTest {

    @Test
    void sameInstanceReturned() {
        Q11_SingletonPattern a = Q11_SingletonPattern.getInstance();
        Q11_SingletonPattern b = Q11_SingletonPattern.getInstance();
        assertSame(a, b);
    }

    @Test
    void threadSafe() throws InterruptedException {
        Q11_SingletonPattern[] results = new Q11_SingletonPattern[2];

        Thread t1 = new Thread(() -> results[0] = Q11_SingletonPattern.getInstance());
        Thread t2 = new Thread(() -> results[1] = Q11_SingletonPattern.getInstance());

        t1.start(); t2.start();
        t1.join();  t2.join();

        assertSame(results[0], results[1]);
    }

    @Test
    void constructorIsPrivate() {
        java.lang.reflect.Constructor<?>[] constructors = Q11_SingletonPattern.class.getDeclaredConstructors();
        assertEquals(1, constructors.length);
        assertFalse(java.lang.reflect.Modifier.isPublic(constructors[0].getModifiers()));
    }

    @Test
    void instanceFieldIsPrivate() throws NoSuchFieldException {
        java.lang.reflect.Field field = Q11_SingletonPattern.class.getDeclaredField("instance");
        assertTrue(java.lang.reflect.Modifier.isPrivate(field.getModifiers()));
    }
}
