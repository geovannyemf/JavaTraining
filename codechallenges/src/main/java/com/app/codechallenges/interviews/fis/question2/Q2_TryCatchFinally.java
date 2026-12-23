package com.app.codechallenges.interviews.fis.question2;

public class Q2_TryCatchFinally {

    public static int calculate(int x, int y) {
        int result = 100;
        try {
            result = x % y;
        } catch (ArithmeticException e) {
            System.out.println("error");
        } finally {
            System.out.println("cleanup");
        }
        return result;
    }
}
