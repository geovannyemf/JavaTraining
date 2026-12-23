# Q2 — try/catch/finally with Division by Zero

**File:** `TryCatchFinally2.java`

## Problem

Given the following Java method, what does `System.out.println(calculate(15, 0))` print?

```java
public static int calculate(int x, int y) {
    int result = 100;
    try {
        result = x % y;
    } catch (ArithmeticException e) {
        System.out.println("error");
    } finally {
        System.out.println("cleanup");
    }
    return result;
}
```

**Correct answer:**
```
error
cleanup
100
```

---

## Key Concepts

- `15 % 0` throws `ArithmeticException` — modulo by zero is not allowed with integers in Java
- The exception fires **before** the assignment completes, so `result` stays `100`
- `finally` **always** runs, with or without an exception
- The outer `System.out.println` prints the return value: `100`

---

## Execution Trace

| Step | What happens |
|------|-------------|
| 1 | `result = 100` |
| 2 | `try`: `15 % 0` throws `ArithmeticException` |
| 3 | `catch`: prints `"error"` |
| 4 | `finally`: prints `"cleanup"` (always runs) |
| 5 | returns `100` |
| 6 | outer println prints `100` |
