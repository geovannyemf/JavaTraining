# Question 14 — Immutability

## Full Question

Given this class:

```java
public class EmployeeRecord{
    String empId;
    private final Set<String> skills;

    public EmployeeRecord(String empId, Set skills){
        this.empId = empId;
        this.skills = skills;
    }

    public String getEmployeeId(){
        return empId;
    }

    public Set<String> getSkills(){
        return skills
    }
}
```

How to make this class immutable? (multiple correct options)

1. Declare class as final
2. Create defensive copy of skills inside the constructor
3. Add setters for fields
4. Make empId private and final
5. Modify getSkills so callers cannot directly modify internal collections

## Correct Answer: 1, 2, 4, 5

Option 3 is WRONG — setters allow mutation after construction, which breaks immutability.

---

## Why Each Option

| Option | Correct? | Why |
|--------|----------|-----|
| 1. `final` class | YES | Prevents subclasses from overriding getters and breaking immutability |
| 2. Defensive copy in constructor | YES | Caller keeps their reference; without a copy they can mutate internal state |
| 3. Add setters | NO | Setters allow changing values after construction — the opposite of immutable |
| 4. `empId` private and final | YES | `private` prevents direct access; `final` prevents reassignment |
| 5. `getSkills()` returns unmodifiable | YES | Even with `private final`, returning the reference lets callers call `.add()` on it |

---

## Immutability Checklist in Java

1. Class is `final` (no subclasses can break it)
2. All fields are `private final`
3. No setters
4. Defensive copy on INPUT (constructor) for mutable objects
5. Defensive copy on OUTPUT (getters) for mutable objects

---

## Memory Model — Stack vs Heap

- **Primitives** (`int`, `boolean`, etc.) live on the **stack** as values. Copying them is always independent — no defensive copy needed.
- **Objects** (`Set`, `List`, custom classes) live on the **heap**. Variables hold a **reference** (pointer). Two variables can point to the same object — mutating through one affects the other.
- **String** is already immutable in Java — no defensive copy needed.
- **LocalDate, BigDecimal, wrappers** (Integer, Double) are also immutable — no defensive copy needed.

---

## Types That Need Defensive Copy

| Type | Needs defensive copy? |
|------|----------------------|
| `int`, `long`, `boolean`... | No — passed by value |
| `String` | No — already immutable |
| `LocalDate`, `BigDecimal` | No — already immutable |
| `Integer`, `Double` (wrappers) | No — already immutable |
| `Set`, `List`, `Map` | YES |
| Custom mutable objects | YES |

---

## Defensive Copy — Input vs Output

```java
// INPUT: caller keeps their reference, so we copy
public EmployeeRecord(String empId, Set<String> skills) {
    this.skills = Set.copyOf(skills); // our own immutable copy
}

// OUTPUT: return ours directly only if it's already unmodifiable
public Set<String> getSkills() {
    return skills; // safe because Set.copyOf returns unmodifiable
}
```

If constructor used `new HashSet<>(skills)` (mutable copy), then getter would need:
```java
return Collections.unmodifiableSet(skills);
```

---

## Ways to Make Immutable Collections in Java

| Approach | Notes |
|----------|-------|
| `Set.copyOf(set)` | Immutable copy — recommended (Java 10+) |
| `Set.of(...)` | Immutable from creation, no copy needed |
| `Collections.unmodifiableSet(set)` | View only — original can still be mutated externally |
| `new HashSet<>(set)` | Mutable copy — need unmodifiable wrapper in getter |

---

## Ways to Build Immutable Classes

### 1. Manual class (pre-Java 16)
```java
public final class EmployeeRecord {
    private final String empId;
    private final Set<String> skills;

    public EmployeeRecord(String empId, Set<String> skills) {
        this.empId = empId;
        this.skills = Set.copyOf(skills);
    }

    public String getEmployeeId() { return empId; }
    public Set<String> getSkills() { return skills; }
}
```

### 2. Record (Java 16+) — recommended
```java
public record EmployeeRecord(String empId, Set<String> skills) {
    public EmployeeRecord {
        skills = Set.copyOf(skills); // compact constructor for defensive copy
    }
}
```
Record auto-generates: `private final` fields, getters, `equals`, `hashCode`, `toString`.
Without the compact constructor, the Set would still be mutable internally.

---

## Built-in Immutable Classes in Java

- `String` — `char[]` is `private final`, all operations return new Strings
- `Integer`, `Long`, `Double` — `private final` value, no setters
- `LocalDate`, `LocalDateTime` — all fields `private final`, methods like `plusDays()` return new objects
- `List.of()`, `Set.of()`, `Map.of()` — throw `UnsupportedOperationException` on mutation

---

## Real-World Use Cases

- **API response DTOs** — map JSON to immutable object so no service can alter it downstream
- **Configuration objects** — read once at startup, never mutated
- **HashMap keys** — if a key were mutable and changed after insertion, the object becomes unreachable in the map
- **Multithreading** — immutable objects are thread-safe by nature, no synchronization needed
- **Cache entries** — safe to share across threads

---

## Related Patterns

- **Value Object (DDD)** — identified by value, not reference. Always immutable.
- **Builder** — useful when immutable object has many fields (avoid telescoping constructors)
- **Flyweight** — reuse shared immutable instances instead of creating new ones
- **Singleton (immutable)** — created once, never mutated. Thread-safe without synchronization.

---

## Common Pitfalls

- `private final Set` protects the **reference** but NOT the **contents** — you can still call `.add()` on what the reference points to
- `Collections.unmodifiableSet` does NOT copy — if the original changes, the view changes too
- `record` is NOT automatically safe for collection fields — still need `Set.copyOf` in the compact constructor
- A class can be `final` but still mutable if fields are not `final` and setters exist — `final` class != immutable class
