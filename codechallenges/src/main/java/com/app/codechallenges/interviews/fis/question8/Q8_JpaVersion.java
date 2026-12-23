package com.app.codechallenges.interviews.fis.question8;

/**
 * Q8 — JPA @Version for Optimistic Locking
 *
 * Answer: 4) @Version
 *
 * In a real JPA/Spring project the entity would look like this:
 *
 *   @Entity
 *   public class BankAccount {
 *       @Id
 *       private Long id;
 *
 *       private double balance;
 *
 *       @Version
 *       private Long version; // JPA auto-increments on every UPDATE
 *   }
 *
 * How it works:
 *   1. Juan reads the row  → balance=1000, version=5
 *   2. Maria reads the row → balance=1000, version=5
 *   3. Juan saves first    → UPDATE ... WHERE version=5  OK, version becomes 6
 *   4. Maria tries to save → UPDATE ... WHERE version=5  FAIL: row no longer at version 5
 *      JPA throws OptimisticLockException instead of silently overwriting Juan's change.
 *
 * Rules for @Version field:
 *   - Optional, but required to enable Optimistic Locking
 *   - Supported types: int, Integer, long, Long, short, Short, Timestamp
 *   - Field name can be anything; the annotation is what matters
 *   - JPA manages the value — never set it manually
 *
 * @Version  vs  @Lock
 *   @Version  → Optimistic Locking: conflict detected at save time (better performance)
 *   @Lock     → Pessimistic Locking: row locked from read time (safer under high contention)
 */
public class Q8_JpaVersion {
    // No runnable code — this question is purely conceptual.
    // See the Javadoc above for the full explanation and code example.
}
