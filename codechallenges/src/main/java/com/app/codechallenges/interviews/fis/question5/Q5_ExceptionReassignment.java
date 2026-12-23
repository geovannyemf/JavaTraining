package com.app.codechallenges.interviews.fis.question5;

/**
 * FIS Interview Question #5 — Exception Reassignment in catch block
 *
 * Given:
 *   public static void process() throws NetworkError {
 *       try {
 *           new NetworkError();
 *       } catch (NetworkError err) {
 *           ____ // line to insert
 *           throw err;
 *       }
 *   }
 *
 * Which of the following can legally replace the blank line and compiles?
 *   a) No statement          -> VALID   (nothing is always ok)
 *   b) err = null            -> VALID   (null assignable to any reference)
 *   c) err = new Exception() -> INVALID (Exception is parent, cannot assign without cast)
 *   d) (NetworkError) err = new TimeOutError() -> INVALID (cast on left side is illegal syntax)
 *   e) err = new NetworkError() -> VALID (same type)
 *   f) err = new TimeOutError() -> VALID (child type assignable to parent variable)
 *
 * Answer: a, b, e, f
 */
public class Q5_ExceptionReassignment {

    static class NetworkError extends Exception {
        public NetworkError() { super(); }
        public NetworkError(String message) { super(message); }
    }

    static class TimeOutError extends NetworkError {
        public TimeOutError() { super(); }
        public TimeOutError(String message) { super(message); }
    }

    // Option a: no statement before throw — always valid
    public static void processA() throws NetworkError {
        try {
            throw new NetworkError("original");
        } catch (NetworkError err) {
            // no statement
            throw err;
        }
    }

    // Option b: err = null — null is assignable to any reference type
    public static void processB() throws NetworkError {
        try {
            throw new NetworkError("original");
        } catch (NetworkError err) {
            err = null;
            throw err; // throws null -> NullPointerException at runtime, but compiles
        }
    }

    // Option e: err = new NetworkError() — same type, valid assignment
    public static void processE() throws NetworkError {
        try {
            throw new NetworkError("original");
        } catch (NetworkError err) {
            err = new NetworkError("reassigned");
            throw err;
        }
    }

    // Option f: err = new TimeOutError() — child type fits in parent variable
    public static void processF() throws NetworkError {
        try {
            throw new NetworkError("original");
        } catch (NetworkError err) {
            err = new TimeOutError("timeout reassigned");
            throw err;
        }
    }

    /*
     * Options c and d do NOT compile:
     *
     * c) err = new Exception()
     *    Exception is the PARENT of NetworkError.
     *    You cannot assign a wider type to a narrower variable without explicit cast.
     *    Compiler error: incompatible types.
     *
     * d) (NetworkError) err = new TimeOutError()
     *    Cast on the left-hand side of an assignment is illegal Java syntax.
     *    Compiler error: unexpected token.
     */
}
