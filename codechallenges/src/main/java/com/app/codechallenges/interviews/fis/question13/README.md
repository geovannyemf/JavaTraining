# Question 13 — Serialization & transient

## Full Question

After an object of PremiumAccount is serialized and later deserialized, what will be the value of `status`?

```java
class Amount implements Serializable {
    protected transient String status = "ACTIVE";

    public Amount() {
        status = "ACCOUNT_CREATED";
    }
}

class PremiumAccount extends Amount implements Serializable {
    public PremiumAccount() {
        status = "PREMIUM_CREATED";
    }
}
```

1. ACTIVE
2. PREMIUM_CREATED
3. NULL
4. RUNTIME EXCEPTION DURING DESERIALIZATION
5. ACCOUNT_CREATED

## Answer: 3) NULL

---

## Why each option is wrong/right

| Option | Verdict | Reason |
|--------|---------|--------|
| ACTIVE | Wrong | Initial field value, overwritten by constructors before serialization |
| PREMIUM_CREATED | Wrong | That is the value before serialization, but `transient` excludes it from the byte stream |
| NULL | CORRECT | `transient` field not saved; constructor not called on deserialization; String default = null |
| RUNTIME EXCEPTION | Wrong | No exception occurs; Java simply skips the transient field |
| ACCOUNT_CREATED | Wrong | Parent constructor value, also overwritten before serialization |

---

## Full execution flow

### Before serialization
1. `new PremiumAccount()` triggers parent constructor first (Java rule)
2. Field initializer: `status = "ACTIVE"`
3. `Amount()` constructor: `status = "ACCOUNT_CREATED"`
4. `PremiumAccount()` constructor: `status = "PREMIUM_CREATED"`
5. Final value at serialization time: `"PREMIUM_CREATED"`

### During serialization
- `transient` keyword tells Java: do NOT include this field in the byte stream
- `status` is excluded entirely from the serialized bytes

### During deserialization
- Java reconstructs the object from bytes **WITHOUT calling any constructor**
- `status` was not in the bytes, so it gets the default value for `String`: `null`

---

## Key concepts covered

### transient
- Marks a field to be excluded from serialization
- Use cases: passwords, tokens, DB connections, cached/calculated values
- Can only be applied to instance fields — NOT methods, constructors, or classes
- After deserialization: field gets Java type default (`null` for Object, `0` for int, `false` for boolean)

### Serialization
- Converting an object to a byte stream (like "flattening" it)
- Used for: saving to disk, sending over network, caching
- Class must implement `Serializable` (marker interface, no methods)

### Deserialization
- Reconstructing an object from bytes
- **Constructors are NOT called** — this is the critical trap in this question
- Fields not in the byte stream get their type defaults

### Java memory — covered during session

| Memory | What it stores |
|--------|---------------|
| Stack | Local variables, method params, one per thread |
| Heap | Objects created with `new`, instance fields |
| Metaspace | Class definitions, static fields, method names |
| Code Cache | JIT-compiled native machine code |
| PC Register | Current execution line per thread |
| Native Stack | Native (C/C++) method calls |

### References vs Objects
```java
Persona p = new Persona("Ana");
// Stack: p stores address 0x4A2F
// Heap at 0x4A2F: { nombre: "Ana" }

Persona p2 = p; // copies address, not object
// p and p2 point to SAME object in heap
```

### static
- Lives in Metaspace (NOT heap or stack)
- Shared across all instances
- Initialized once when class loads
- Not serialized (belongs to the class, not the object)

### volatile
- Instance field that always reads/writes directly to main memory (RAM)
- Solves the CPU cache visibility problem between threads
- Without it: each thread may cache the value locally and miss updates from other threads
- Does NOT guarantee atomicity (use `synchronized` or `AtomicInteger` for that)
- Classic use: DCL Singleton, shutdown flags

```java
// shutdown flag — safe with volatile
volatile boolean running = true;

// DCL Singleton — volatile prevents half-constructed object visibility
private volatile static Singleton instance;
```

### String immutability
- String objects in heap never change
- `a = "Adios"` creates a NEW object and redirects the reference
- Other references to the old object are unaffected
- String Pool: JVM reuses the same object for equal string literals

### Primitives vs Objects in memory
- Local primitive (`int x = 5`): value lives directly in Stack
- Primitive as instance field (`class Foo { int x; }`): value lives in Heap, inside the object
- Object reference: address lives in Stack, object lives in Heap

---

## Common pitfalls

1. Thinking constructors run during deserialization — they do NOT
2. Confusing `transient` with `volatile` — completely different purposes
3. Thinking `static` fields are serialized — they are not (belong to class, not instance)
4. Thinking `volatile` prevents race conditions — it only guarantees visibility, not atomicity
