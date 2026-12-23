package com.app.codechallenges.interviews.fis.question9;

/**
 * Q9 - ORM Concepts (Theory)
 *
 * Correct answers: 1, 2, 4
 *
 * 1) Newly instantiated entity not associated with a persistence context = TRANSIENT state
 * 2) DB operations may be deferred until flush/sync time — not guaranteed to be immediate
 * 3) WRONG — persist() returns void, not the generated primary key
 * 4) ORM frameworks allow execution of native SQL queries when required
 * 5) WRONG — Session/EntityManager is NOT thread-safe; each thread must have its own
 */
public class Q9_OrmConcepts {

    // No runnable code — this question is purely theoretical.
    // See README.md for full explanation of each option.
}
