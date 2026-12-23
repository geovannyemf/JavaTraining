# Q8 — JPA @Version (Optimistic Locking)

## Question

When using JPA persistence framework, which annotation is typically added to an entity field so that concurrent updates can be detected and prevented from overwriting each other unintentionally?

1. @ConcurrentCheck
2. concurrent update detections is automatically enabled
3. @Lock
4. **@Version** ← correct
   @Revision

## Answer: `@Version`

## How it works

```java
@Entity
public class BankAccount {
    @Id
    private Long id;
    private double balance;

    @Version
    private Long version; // JPA auto-increments on every UPDATE
}
```

Concurrent scenario:

| Step | Juan | Maria |
|------|------|-------|
| Read | balance=1000, version=5 | balance=1000, version=5 |
| Save | UPDATE WHERE version=5 → OK, version=6 | UPDATE WHERE version=5 → FAIL |
| Result | Change saved | `OptimisticLockException` thrown |

## Key concepts

| Concept | Description |
|---------|-------------|
| `@Version` | Marks the version field; JPA manages it automatically |
| Optimistic Locking | Assumes conflicts are rare; detects them at save time |
| `OptimisticLockException` | Thrown when a stale version is detected |
| `@Lock` | Pessimistic Locking — locks the row from read time |

## @Version rules

- **Optional** — only needed when Optimistic Locking is required
- **Supported types:** `int`, `Integer`, `long`, `Long`, `short`, `Short`, `Timestamp`
- **Name:** can be anything — the annotation is what matters
- **Never set manually** — JPA owns this field
