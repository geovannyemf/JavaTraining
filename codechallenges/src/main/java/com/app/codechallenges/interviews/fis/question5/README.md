# Question 5 — Exception Reassignment in catch block

## Question

Given the following Java program:

```java
public class ErrorHandler {
    static class NetworkError extends Exception {}
    static class TimeOutError extends NetworkError {}

    public static void process() throws NetworkError {
        try {
            new NetworkError();
        } catch (NetworkError err) {
            ____ // line to insert
            throw err;
        }
    }
}
```

Which of the following can legally replace the blank line and compiles?

| Option | Code | Compiles? |
|--------|------|-----------|
| a | No statement | YES |
| b | `err = null` | YES (NPE at runtime) |
| c | `err = new Exception()` | NO — parent type, incompatible |
| d | `(NetworkError) err = new TimeOutError()` | NO — cast on left side is illegal |
| e | `err = new NetworkError()` | YES |
| f | `err = new TimeOutError()` | YES — child fits in parent variable |

## Answer

**a, b, e, f**

## Key Concepts

- **Type compatibility**: you can assign a subtype to a parent-type variable (f), null to any reference (b), or the same type (e).
- **Cast placement**: a cast goes on the right side of an assignment, never the left (d is illegal syntax).
- **Parent assignment**: `Exception` is wider than `NetworkError` — assigning without cast is a compile error (c).
- **null throw**: `throw null` compiles but causes `NullPointerException` at runtime (b).

## Run Tests

```bash
mvn test -Dtest="Q5_ExceptionReassignmentTest"
```
