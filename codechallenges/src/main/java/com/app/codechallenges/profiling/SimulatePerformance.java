package com.app.codechallenges.profiling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * ExampleJProfiler.java
 *
 * This class simulates various performance issues to be analyzed using Java profilers
 * such as JProfiler. The simulations include high CPU usage, memory leaks, thread deadlocks,
 * and slow database queries using JDBC.
 */
public class SimulatePerformance {

    /**
     * Simulates CPU-intensive operations by performing heavy trigonometric calculations.
     * Adds artificial delay to emphasize CPU utilization.
     *
     * @param iterations number of iterations to compute
     */
    public static void simulateCPUIntensiveOperations(int iterations) throws InterruptedException {
        double result = 0;
        for (int i = 0; i < iterations; i++) {
            Thread.sleep(100); // Adds delay to simulate CPU resource occupation
            result += Math.sin(i) * Math.cos(i); // Trigonometric computation for CPU load
        }
        System.out.println("CPU Result: " + result); // Output final result
    }

    /**
     * Simulates a memory leak by continuously adding new objects to a list without freeing memory.
     * Includes artificial delay for monitoring memory over time.
     */
    public static void simulateMemoryLeak() throws InterruptedException {
        List<Object> leakedObjects = new ArrayList<>();
        while (true) {
            Thread.sleep(100);               // Delay to let profiler observe gradual leak
            leakedObjects.add(new Object()); // Allocate new object and store it to simulate leak
        }
    }

    /**
     * Simulates a thread deadlock by having two threads attempting to acquire locks in reverse order.
     * This setup results in a classic deadlock scenario.
     */
    public static void simulateThreadDeadlock() {
        Object lock1 = new Object();
        Object lock2 = new Object();

        Thread thread1 = new Thread(() -> {
            synchronized (lock1) { // First thread locks lock1
                System.out.println("Thread 1: Acquired lock1");
                try {
                    Thread.sleep(1000); // Wait to give other thread a chance to run
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (lock2) { // Then tries to lock lock2
                    System.out.println("Thread 1: Acquired lock2");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) { // Second thread locks lock2
                System.out.println("Thread 2: Acquired lock2");
                try {
                    Thread.sleep(100); // Shorter wait
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (lock1) { // Then tries to lock lock1 (which thread1 has)
                    System.out.println("Thread 2: Acquired lock1");
                }
            }
        });

        thread1.start(); // Start both threads
        thread2.start();
    }

    /**
     * Simulates a slow JDBC query by connecting to a MariaDB database and introducing
     * artificial delay while reading large result sets. This simulates performance bottlenecks.
     */
    public static void simulateSlowJDBCQuery() throws ClassNotFoundException, InterruptedException {
        try {
            // Load MariaDB JDBC driver
            //Class.forName("org.mariadb.jdbc.Driver");

            // Connect to local database
            Connection connection = DriverManager.getConnection(
                    "jdbc:mariadb://localhost:3306/perf?user=root&password=root"
            );

            // Create and execute a query that joins two large tables
            Statement statement = connection.createStatement();
            ResultSet result = statement.executeQuery("SELECT TOP 1 ct.*, act.value\n" +
                    "FROM costly_table ct\n" +
                    "JOIN another_costly_table act ON ct.id = act.fk_costly_table\n" +
                    "WHERE ct.column_b LIKE '%Value B%'\n" +
                    "ORDER BY ct.column_f;");

            // Iterate over the results, adding delay to simulate slowness
            while (result.next()) {
                Thread.sleep(1000); // Slow down processing of each row

                // Loop through columns from ct.column_a to ct.column_z
                for (char column = 'a'; column <= 'z'; column++) {
                    // Access each column dynamically and print its value
                    System.out.println(result.getString("ct.column_" + column));
                }
            }

            // Close result set and database resources
            result.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace(); // Log SQL error if connection or query fails
        }
    }
}
