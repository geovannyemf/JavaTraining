package com.app.codechallenges.interviews.fis.question7;

/**
 * FIS Interview Question #7 — Polymorphism and Method Overriding
 *
 * The question showed broken syntax (methods without body, no proper main).
 * The intent was to test knowledge of Java polymorphism / dynamic dispatch.
 *
 * Corrected code:
 *
 *   class Vehicle {
 *       void start() { System.out.println("Vehicle Started"); }
 *   }
 *   class Car extends Vehicle {
 *       void start() { System.out.println("Car Started"); }
 *   }
 *   public class TestDrive {
 *       public static void main(String[] args) {
 *           Vehicle v = new Car();
 *           v.start();           // prints "Car Started"
 *       }
 *   }
 *
 * Options:
 *   1) Prints Vehicle Started
 *   2) Prints Car Started         <- CORRECT (dynamic dispatch picks Car.start())
 *   3) Fails to compile because start() in Car is private
 *   4) Compiles but throws exception at runtime
 *
 * Key concept — Dynamic Dispatch:
 *   Java resolves overridden methods at RUNTIME based on the actual object type,
 *   not the declared variable type.
 *   v is declared as Vehicle, but the object is a Car -> Car.start() runs.
 *
 * Note: The original question code does NOT compile due to syntax errors
 *   (missing method bodies, missing main signature). The answer 2 assumes
 *   the intent was correct polymorphism code.
 */
public class Q7_Polymorphism {

    static class Vehicle {
        String start() {
            return "Vehicle Started";
        }
    }

    static class Car extends Vehicle {
        @Override
        String start() {
            return "Car Started";
        }
    }

    /**
     * Simulates: Vehicle v = new Car(); v.start();
     * Returns the string printed — testable without stdout capture.
     */
    public static String runDrive() {
        Vehicle v = new Car();
        return v.start();
    }
}
