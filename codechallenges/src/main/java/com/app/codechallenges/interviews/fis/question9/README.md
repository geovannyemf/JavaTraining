# Q9 — ORM Concepts

**Correct answers: 1, 2, 4**

---

## Options analysis

### 1) Transient state — CORRECT
A newly instantiated entity not associated with a persistence context is in **transient** state.
It exists only in memory. JPA does not track it. If lost, no DB impact.

```java
User user = new User(); // transient — JPA unaware
```

### 2) Flush deferred — CORRECT
JPA buffers changes in memory and flushes them to the DB at synchronization time (flush/commit).
The framework does not guarantee the exact SQL execution moment.

```java
user.setName("Pedro"); // in memory only
em.flush();            // NOW it hits the DB
```

### 3) persist() returns the PK — WRONG
`persist()` returns `void`. It transitions the entity from transient to managed.
The generated PK may be available after flush, not from the return value.

```java
em.persist(user); // returns void
Long id = user.getId(); // available after flush
```

### 4) Native SQL queries — CORRECT
ORM frameworks allow native SQL execution when JPQL is insufficient.

```java
em.createNativeQuery("SELECT * FROM users WHERE name ILIKE :name")
  .setParameter("name", "%juan%")
  .getResultList();
```

### 5) Session is thread-safe — WRONG
`EntityManager` / `Session` is NOT thread-safe.
Each thread must have its own instance.

---

## Key concepts

| Concept | Summary |
|---------|---------|
| Entity lifecycle | transient → managed → detached / removed |
| Flush | Sends buffered SQL to DB without committing |
| Dirty checking | JPA auto-detects changes on managed entities |
| Native query | Raw SQL via `createNativeQuery` or `@Query(nativeQuery=true)` |
| Thread safety | EntityManager is single-threaded by design |
