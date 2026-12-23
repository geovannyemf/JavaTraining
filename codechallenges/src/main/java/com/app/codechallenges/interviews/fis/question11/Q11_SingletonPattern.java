package com.app.codechallenges.interviews.fis.question11;

public class Q11_SingletonPattern {

    // Fix: private (not public) prevents external reassignment
    private static Q11_SingletonPattern instance;

    private Q11_SingletonPattern() {}

    // Fix: synchronized prevents two threads from creating two instances
    public static synchronized Q11_SingletonPattern getInstance() {
        if (instance == null) {
            instance = new Q11_SingletonPattern();
        }
        return instance;
    }
}
