package com.app.codechallenges.interviews.fis.question16;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Q16_ConcurrentHashMap {

    // Option 2: Map variable referencing ConcurrentHashMap object (ConcurrentHashMap implements Map, not HashMap)
    public static Map<String, String> option2_polymorphism() {
        Map<String, String> map = new ConcurrentHashMap<String, String>();
        map.put("key", "value");
        return map;
    }

    // Option 4: null keys and null values are NOT permitted
    public static boolean option4_nullNotPermitted() {
        ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();
        try {
            map.put(null, "value");
            return false; // should never reach here
        } catch (NullPointerException e) {
            return true; // confirms null is rejected
        }
    }

    // Option 4 variant: null value also rejected
    public static boolean option4_nullValueNotPermitted() {
        ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();
        try {
            map.put("key", null);
            return false;
        } catch (NullPointerException e) {
            return true;
        }
    }

    // HashMap DOES allow null key and null value
    public static boolean hashMapAllowsNull() {
        HashMap<String, String> map = new HashMap<>();
        map.put(null, null);
        return map.containsKey(null);
    }

    // Option 1 disproof: concurrent reads while writing — no full block
    public static int concurrentCounter() throws InterruptedException {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put("count", 0);

        ExecutorService pool = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 100; i++) {
            pool.submit(() -> map.merge("count", 1, Integer::sum));
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        return map.get("count");
    }

    // Weakly consistent: modifying during iteration does NOT throw
    public static boolean weaklyConsistentIteration() {
        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();
        map.put(1, "one");
        map.put(2, "two");

        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                map.put(99, "new"); // allowed — no ConcurrentModificationException
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Fail-fast: HashMap throws when modified during iteration
    public static boolean failFastHashMap() {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "one");
        map.put(2, "two");

        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                map.put(99, "new"); // ConcurrentModificationException!
            }
            return false;
        } catch (java.util.ConcurrentModificationException e) {
            return true; // confirms fail-fast behavior
        }
    }
}
