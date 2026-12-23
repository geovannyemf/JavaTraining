# Question 7 — Polymorphism and Method Overriding

## Question

What happens when the following Java code compiles?

```java
class Vehicle {
    void start() { System.out.println("Vehicle Started"); }
}
class Car extends Vehicle {
    void start() { System.out.println("Car Started"); }
}
public class TestDrive {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
    }
}
```

> Note: The original question had broken syntax. The corrected version above reflects the intended concept.

## Options

1. Prints Vehicle Started
2. Prints Car Started
3. Program fails to compile as start method of Car is private
4. Program compiles successfully but throws exception at runtime

## Answer

**Option 2 — Prints Car Started**

## Explanation

Java uses **dynamic dispatch**: when an overridden method is called, Java looks at the **actual runtime type** of the object, not the declared variable type.

- `v` is declared as `Vehicle` — the variable type
- `new Car()` is the actual object — the runtime type
- `v.start()` resolves to `Car.start()` at runtime

This is the foundation of **polymorphism** in Java.

## Key Concept

| Term | Meaning |
|------|---------|
| Static type | The declared type of the variable (`Vehicle v`) |
| Dynamic type | The actual object at runtime (`new Car()`) |
| Dynamic dispatch | Java picks the method based on dynamic type |
| Method overriding | Child class redefines a parent method with same signature |

## Files

- `Q7_Polymorphism.java` — implementation
- `Q7_PolymorphismTest.java` — JUnit 5 tests

## Run tests

```bash
mvn test -Dtest="Q7_PolymorphismTest"
```
