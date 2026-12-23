# Q15 — Enum Constructor Behavior

## Full Question

Given this enum with a private constructor that prints "X", and a Runner that creates two Status variables, what is the output?

```java
enum Status {
    NEW,
    ACTIVE,
    CLOSED;

    private Status() {
        System.out.println("X");
    }
}

public class Runner {
    main() {
        Status s1 = Status.NEW;
        Status s2 = Status.ACTIVE;
    }
}
```

1) fails to compile
2) No output
3) X
4) XX
5) XXX

## Answer: 5) XXX

## Why each option is right or wrong

| Option | Verdict | Reason |
|--------|---------|--------|
| 1) fails to compile | Wrong | Valid Java — enum with private constructor is standard |
| 2) No output | Wrong | Constructor does print; confusion is WHEN it runs |
| 3) X | Wrong | Only 1 constant would trigger it; enum has 3 |
| 4) XX | Wrong | Only 2 constants used in main — but that is irrelevant |
| **5) XXX** | **Correct** | Constructor runs once per constant (3 total), not per usage |

## Key Insight

The constructor runs **when the enum class is loaded**, once per declared constant — regardless of how many times those constants are referenced later.

```
Class load:
  NEW    -> constructor() -> prints "X"
  ACTIVE -> constructor() -> prints "X"
  CLOSED -> constructor() -> prints "X"

main():
  s1 = Status.NEW    -> NO constructor call (already exists)
  s2 = Status.ACTIVE -> NO constructor call (already exists)
```

Even though `CLOSED` is never used in `main()`, its constructor ran at class load time.

## Enum Concepts Covered

### Enum is a special class
- Implicitly extends `java.lang.Enum` (cannot extend anything else)
- Can implement interfaces
- Can have fields, methods, and constructors
- Constants are `public static final` instances of the enum type

### Constructor rules
- Always private (Java enforces this — even if you write `public`, it becomes private)
- Called once per constant at class load time
- Cannot be called manually

### Constants vs references
```java
Status s1 = Status.NEW;   // points to existing object, no new instance
Status s2 = Status.NEW;   // same object reference
s1 == s2;                 // true — same instance
```

### Useful built-in methods
```java
Status.values()          // Status[] with all constants
Status.valueOf("NEW")    // finds by name string
Status.NEW.name()        // "NEW"
Status.NEW.ordinal()     // 0 (index, zero-based)
```

## Enum Patterns Discussed

### Enum with fields + constructor
```java
enum Planet {
    EARTH(5.976e+24, 6.37814e6);

    private final double mass;
    private final double radius;

    Planet(double mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }

    double surfaceGravity() {
        return 6.67300E-11 * mass / (radius * radius);
    }
}
```

### Enum with abstract method (different behavior per constant)
```java
enum Operation {
    ADD { public int apply(int x, int y) { return x + y; } },
    SUBTRACT { public int apply(int x, int y) { return x - y; } };

    public abstract int apply(int x, int y);
}
```

### Enum with Map (lookup by field value)
```java
enum HttpStatus {
    OK(200), NOT_FOUND(404);

    private final int code;
    private static final Map<Integer, HttpStatus> BY_CODE = new HashMap<>();

    static {
        for (HttpStatus s : values()) BY_CODE.put(s.code, s);
    }

    HttpStatus(int code) { this.code = code; }

    public static HttpStatus fromCode(int code) { return BY_CODE.get(code); }
}
// Use: HttpStatus.fromCode(404) -> NOT_FOUND
```
Why a Map? `valueOf()` only searches by name string. If you have a numeric code from an API,
there is no built-in way — the Map gives O(1) lookup by any field.

### Enum as Singleton (safest pattern)
```java
enum DatabaseConnection {
    INSTANCE;
    public Connection getConnection() { ... }
}
// Thread-safe by JVM guarantee — no double-checked locking needed
```

## Lifecycle

- Constants live for the entire application lifetime
- Not garbage collected
- Thread-safe by default (JVM guarantees single initialization)

## Common Misconceptions

| Misconception | Reality |
|---------------|---------|
| Constructor runs each time you use the constant | No — runs once at class load |
| Only used constants trigger the constructor | No — ALL constants are initialized at load |
| Enum constructor can be public | No — always private, even if declared public |
| `s1 == s2` is wrong for enums | No — enums are singletons, `==` is correct and preferred |
