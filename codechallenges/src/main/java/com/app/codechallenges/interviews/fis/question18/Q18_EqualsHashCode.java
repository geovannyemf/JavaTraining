package com.app.codechallenges.interviews.fis.question18;

import java.util.Objects;

public class Q18_EqualsHashCode {

    // Demo class that correctly implements equals() and hashCode()
    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Person)) return false;
            Person other = (Person) o;
            return age == other.age && Objects.equals(name, other.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
    }

    // Demo class that forces a collision: two different objects share the same hashCode
    static class CollisionDemo {
        private final String value;

        CollisionDemo(String value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof CollisionDemo)) return false;
            return Objects.equals(value, ((CollisionDemo) o).value);
        }

        // "Aa" and "BB" both produce hashCode 2112 in Java
        @Override
        public int hashCode() {
            return value.hashCode();
        }
    }
}
