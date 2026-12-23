package com.app.codechallenges.interviews.fis.question20;

public class Q20_PassByValue {

    public void execute() {
        Integer first = 10;
        Integer second = 20;

        System.out.println("first=" + first + " second=" + second);
        exchange(first, second);
        System.out.println("first=" + first + " second=" + second);
    }

    void exchange(Integer a, Integer b) {
        Integer temp = a;
        a = b;
        b = temp;
    }
}
