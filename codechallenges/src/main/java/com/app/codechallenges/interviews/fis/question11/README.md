# Question 11 — Singleton Pattern

## Question
Which change improves the correctness of the Singleton implementation?

```java
public class ConfigRegistry {
    public static ConfigRegistry instance;
    private ConfigRegistry() {}
    public static ConfigRegistry getInstance() {
        if (instance == null) {
            instance = new ConfigRegistry();
        }
        return instance;
    }
}
```

1. Declare instance as final
2. No changes are needed
3. Remove static from both instance and getInstance
4. Change the visibility of instance from public to private
5. Add the synchronized keyword to the getInstance method

## Answer
**Options 4 and 5**

- **Option 1 (wrong)**: `final` requires the field to be assigned at declaration time. Lazy initialization is impossible with `final`.
- **Option 4 (correct)**: `public` lets external code do `ConfigRegistry.instance = null`, destroying the Singleton. Making it `private` protects it.
- **Option 5 (correct)**: Without `synchronized`, two threads can both pass `if (instance == null)` simultaneously and create two instances.

---

## What is the Singleton Pattern?

One class that controls its own creation and guarantees only ONE instance exists in the entire app.

Three rules:
1. `private` constructor — nobody can call `new` from outside
2. `static` field holding the single instance
3. `static` method that returns it (and creates it if it doesn't exist yet)

Real-life analogy: a master key for an office — there must be exactly one, and the office controls who can get it.

---

## Singleton Implementations

### 1. Lazy (basic — what the question shows, fixed)
Creates the instance only when first requested.
```java
public class Registry {
    private static Registry instance;
    private Registry() {}
    public static synchronized Registry getInstance() {
        if (instance == null) instance = new Registry();
        return instance;
    }
}
```
Problem: `synchronized` on the whole method is correct but slow under high concurrency.

---

### 2. Eager
Creates the instance when the class loads. Simpler and thread-safe for free.
```java
public class Registry {
    private static final Registry instance = new Registry();
    private Registry() {}
    public static Registry getInstance() { return instance; }
}
```
Downside: instance is created even if never used.

---

### 3. Double-Checked Locking (DCL)
Best of both: lazy + efficient under concurrency.
```java
public class Registry {
    private static volatile Registry instance;
    private Registry() {}
    public static Registry getInstance() {
        if (instance == null) {                   // Check 1: fast, no lock
            synchronized (Registry.class) {
                if (instance == null) {           // Check 2: inside lock
                    instance = new Registry();
                }
            }
        }
        return instance;
    }
}
```
Why two checks? Between Check 1 and the lock, another thread may have already created the instance. Check 2 confirms inside the lock.

`volatile` is required here — see explanation below.

---

### 4. Enum (Effective Java standard — most robust)
```java
public enum Config {
    INSTANCE;
    public String getValue() { return "production"; }
}

// Usage
Config.INSTANCE.getValue();
```

| Problem | Lazy/DCL | Enum |
|---------|----------|------|
| Thread-safety | Manual | Free (JVM guarantee) |
| Serialization | Extra code needed | Free |
| Reflection attack | Vulnerable | Blocked by JVM |
| Complexity | Medium/High | Minimal |

**Reflection attack**: someone can call `Constructor.setAccessible(true)` and bypass the private constructor. Enum blocks this at the JVM level.

**Recommended standard**: Eager or Enum for most cases. DCL only when creation is expensive and must be deferred.

---

## `volatile` explained

Without `volatile`, each thread has its own local cache copy of a variable. It may not see changes made by other threads.

`volatile` forces every read/write to go directly to shared memory — no cache.

```
Without volatile:         With volatile:
Thread A: instance = X    Thread A: instance = X  <- writes to RAM
Thread B: instance = null Thread B: instance = X  <- reads from RAM
(sees stale cache!)
```

### Why it matters in DCL

The JVM can reorder instructions for optimization. When doing `new Registry()`:
1. Allocate memory
2. Assign reference to `instance`
3. Initialize the object

Without `volatile`, another thread can see `instance != null` (step 2 done) but the object is not yet initialized (step 3 pending). `volatile` prevents that reordering.

---

## `synchronized` explained

Only one thread at a time can execute a synchronized block. Like a single-occupancy bathroom — whoever enters locks the door; everyone else waits.

### Where it can be applied

```java
// On an instance method — locks the object (this)
public synchronized void transfer() { ... }

// On a static method — locks the class (Registry.class)
public static synchronized Registry getInstance() { ... }

// On a block — more precise, better performance
synchronized (this) {
    // only this section is exclusive
}
```

### What it cannot be applied to
- Variables/fields directly (use `volatile` or `AtomicReference` instead)
- Constructors — the JVM does not allow it; a constructor runs on one thread only anyway

### Advantages
- Simple to understand and apply
- Strong guarantee: both visibility and mutual exclusion
- No external libraries

### Disadvantages

| Problem | Detail |
|---------|--------|
| Slow | Every thread waits its turn even when there is no real conflict |
| Deadlock risk | Two threads waiting on each other = app frozen forever |
| Coarse granularity | Locking the whole method blocks more than necessary |

### Deadlocks

```
Thread A holds Lock 1, waiting for Lock 2
Thread B holds Lock 2, waiting for Lock 1
-> nobody moves, app hangs forever
```

How to avoid:
- Always acquire locks in the same order
- Use `tryLock()` with timeout (`ReentrantLock`)
- Minimize the number of simultaneous locks
- Prefer thread-safe collections (`ConcurrentHashMap`) over manual `synchronized`

The JVM does NOT automatically kill deadlocked threads. The app hangs until restarted.

### Does synchronized cause OutOfMemoryError?
Not directly. But if thousands of threads pile up waiting on a lock, their combined stack memory can cause `OutOfMemoryError: unable to create new native thread`.

### Modern alternatives to synchronized

| Alternative | Use when |
|-------------|----------|
| `ReentrantLock` | Need timeout or tryLock |
| `AtomicReference` | Single variable, no full lock needed |
| `volatile` | Visibility only (no mutual exclusion) |
| `ConcurrentHashMap` etc. | Thread-safe collections out of the box |

---

## Related Patterns

| Pattern | Relationship |
|---------|-------------|
| **Factory** | Singleton is sometimes a Factory that creates other objects |
| **Facade** | Often implemented as Singleton (single entry point) |
| **Service Locator** | Singleton that provides access to registered services |
| **Dependency Injection** | The philosophical opposite — instead of the class finding itself, someone injects it |

---

## Real-world examples

| Where | What is Singleton |
|-------|------------------|
| Spring Framework | All `@Bean` / `@Service` are Singleton by default |
| Java Runtime | `Runtime.getRuntime()` |
| Loggers | `LogManager.getLogManager()` |
| DB connections | Connection pool (`HikariPool`) |
| App config | Properties loaded once at startup |

---

## When to use / When NOT to use

**Use when:**
- There is exactly one shared resource (config, logger, connection pool)
- Creation is expensive and should happen only once
- A globally coordinated access point is needed

**Do NOT use when:**
- The class needs different state in different parts of the app
- Writing tests — Singletons are hard to mock
- Using a DI framework (Spring, Guice) — they manage lifecycle for you
