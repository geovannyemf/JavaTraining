# Question 16 — ConcurrentHashMap

## Full Question

Which of the following is correct for ConcurrentHashMap?

1) When 1 thread is accessing the ConcurrentHashMap then all other threads will be completely blocked
2) A variable declared as HashMap can directly reference a ConcurrentHashMap Object
3) ConcurrentHashMap always performs better than other MAP implementations
4) ConcurrentHashMap doesn't permit null keys or null values

## Correct Answer: **Options 2 and 4**

---

## Why each option is right or wrong

### Option 1 — FALSE
ConcurrentHashMap does NOT block all threads when one is writing. It divides the map into segments/buckets. Only the bucket being written is locked. All other buckets remain accessible concurrently.

```
Thread A writes to bucket 3  →  Thread B reads bucket 7 at the same time ✓
HashMap (no thread safety)   →  Thread B waits for Thread A to finish ALL ✗
```

Internally (Java 8+), it uses **CAS (Compare-And-Swap)** — a CPU-level atomic instruction that avoids traditional locks on reads entirely (`volatile Node[] table`).

### Option 2 — TRUE
ConcurrentHashMap does NOT extend HashMap. Both implement the `Map` interface (via `AbstractMap`). So a `Map<K,V>` variable can reference a ConcurrentHashMap object.

```java
Map<String, String> map = new ConcurrentHashMap<>();      // correct
HashMap<String, String> map2 = new ConcurrentHashMap<>(); // COMPILE ERROR
```

Hierarchy:
```
Map (interface)
 └── AbstractMap
      ├── HashMap
      └── ConcurrentHashMap   ← siblings, not parent/child
```

### Option 3 — FALSE
"Always" is the trap. In single-threaded scenarios, HashMap is faster because ConcurrentHashMap pays the overhead of synchronization even when no contention exists.

| Scenario | Winner |
|----------|--------|
| 1 thread | HashMap |
| Many threads writing | ConcurrentHashMap |

### Option 4 — TRUE
ConcurrentHashMap throws `NullPointerException` for both null keys and null values. HashMap allows one null key and multiple null values.

```java
ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();
map.put(null, "v");   // NullPointerException
map.put("k", null);   // NullPointerException

HashMap<String, String> hmap = new HashMap<>();
hmap.put(null, null); // works fine
```

**Why the restriction?** In multithreaded code, `map.get("key")` returning `null` is ambiguous: does the key not exist, or does the value equal `null`? The ambiguity is dangerous under concurrency, so it's simply prohibited.

---

## Concepts covered

### Fail-Fast (HashMap iterator)
HashMap tracks a `modCount` counter. Every structural modification increments it. The iterator saves the count at creation and checks it on every `next()`. If it changed, it throws `ConcurrentModificationException` immediately — it prefers to fail loudly rather than return corrupt data.

```java
for (Map.Entry<Integer, String> e : hashMap.entrySet()) {
    hashMap.put(99, "new"); // modCount changes → ConcurrentModificationException
}
```

### Weakly Consistent (ConcurrentHashMap iterator)
ConcurrentHashMap's iterator never throws. It guarantees you will see all entries that existed when the iterator was created. Entries added during iteration may or may not appear — no guarantee either way. But it never crashes.

```java
for (Map.Entry<Integer, String> e : concurrentMap.entrySet()) {
    concurrentMap.put(99, "new"); // allowed — no exception, may or may not be seen
}
```

### Segment / Bucket locking
The map is divided into 16 buckets by default (Java 8+ uses per-node locking + CAS). Writes lock only the affected bucket. Reads use `volatile` and require no lock at all.

### CAS — Compare-And-Swap
A CPU instruction that atomically checks if a value equals expected, and only then swaps it. Used internally by ConcurrentHashMap to update counts and nodes without traditional `synchronized` blocks on reads.

---

## HashMap vs ConcurrentHashMap — Full Comparison

| Feature | HashMap | ConcurrentHashMap |
|---------|---------|-------------------|
| Thread safe | No | Yes |
| Null key | 1 allowed | Not allowed (NPE) |
| Null value | Allowed | Not allowed (NPE) |
| Speed (1 thread) | Faster | Slightly slower |
| Speed (many threads) | Fails / very slow | Much faster |
| Read lock | N/A | No lock (volatile) |
| Write lock | N/A | Per-bucket only |
| Iterator behavior | Fail-fast | Weakly consistent |
| Memory | Less | Slightly more |
| Best use case | Single-threaded, local | Servers, shared cache |

---

## Real-world use case

```java
// Session cache on a web server — hundreds of concurrent requests
ConcurrentHashMap<String, UserSession> sessions = new ConcurrentHashMap<>();

// Thread A: user logs in
sessions.put("user_1", new UserSession("Juan"));

// Thread B, C, D: simultaneous reads — no blocking
UserSession s = sessions.get("user_1");

// Atomic counter — merge() is thread-safe
sessions.merge("visits", 1, Integer::sum); // wrong type but illustrates the pattern
```

---

## Common pitfalls

- Assuming `HashMap variable = new ConcurrentHashMap()` compiles — it does NOT. Must use `Map`.
- Assuming ConcurrentHashMap is always faster — false for single-threaded workloads.
- Assuming iteration is fully consistent — it's weakly consistent, not snapshot-consistent.
- Forgetting that null is prohibited — will throw NPE at runtime, not compile time.
