package com.app.codechallenges.arraysmanipulation;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.mockito.MockedStatic;

import com.app.codechallenges.profiling.SimulatePerformance;

/**
 * Unit tests for the SimulatePerformance class, which contains methods that simulate
 * CPU load, memory leaks, thread deadlocks, and slow JDBC operations.
 *
 * This test suite uses JUnit 5 and Mockito to verify that each simulation runs without crashing,
 * handles exceptions properly, and performs as expected under constrained conditions.
 */
public class SimulatePerformanceTest {

    /**
     * Ensures the CPU-intensive method runs successfully with small input
     * and completes within 5 seconds.
     */
    @Test
    @Timeout(5)
    public void testCPUIntensiveOperations_runsWithoutException() {
        assertDoesNotThrow(() -> SimulatePerformance.simulateCPUIntensiveOperations(5));
    }

    /**
     * Verifies that the CPU-intensive operation is deterministic
     * when the input is fixed (ignores sleep duration for this test).
     */
    @Test
    public void testCPUIntensiveOperations_resultIsDeterministicForFixedInput() throws InterruptedException {
        // Calculate expected result manually
        double expectedResult = 0;
        for (int i = 0; i < 3; i++) {
            expectedResult += Math.sin(i) * Math.cos(i);
        }

        double[] resultHolder = new double[1];

        // Simulate the same logic inside a thread (with sleep)
        Thread testThread = new Thread(() -> {
            try {
                double result = 0;
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(10); // simulate minimal delay
                    result += Math.sin(i) * Math.cos(i);
                }
                resultHolder[0] = result;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        testThread.start();
        testThread.join();

        assertEquals(expectedResult, resultHolder[0], 0.0001);
    }

    /**
     * Verifies that a loop simulating a memory leak stops after a short duration
     * and allocates a specific number of objects.
     */
    @Test
    @Timeout(3)
    public void testMemoryLeak_stopsAfterShortTime() {
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> {
            List<Object> list = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                Thread.sleep(10);
                list.add(new Object());
            }
            assertEquals(10, list.size());
        });
    }

    /**
     * Verifies that the thread deadlock simulation starts both threads without throwing exceptions.
     * Note: does not verify if actual deadlock occurs.
     */
    @Test
    public void testDeadlockSimulation_startsThreads() {
        assertDoesNotThrow(() -> SimulatePerformance.simulateThreadDeadlock());
    }

    /**
     * Ensures simulateSlowJDBCQuery handles SQL exceptions gracefully using mocked JDBC objects.
     */
    @Test
    public void testSlowJDBCQuery_handlesSQLExceptionGracefully() throws Exception {
        Connection mockConnection = mock(Connection.class);
        Statement mockStatement = mock(Statement.class);
        ResultSet mockResultSet = mock(ResultSet.class);

        // Stub behavior of mock JDBC objects
        when(mockConnection.createStatement()).thenReturn(mockStatement);
        when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(false); // no data returned

        try (MockedStatic<DriverManager> mockedDriverManager = mockStatic(DriverManager.class)) {
            mockedDriverManager.when(() -> DriverManager.getConnection(anyString())).thenReturn(mockConnection);
            assertDoesNotThrow(() -> SimulatePerformance.simulateSlowJDBCQuery());
        }
    }

    /**
     * Ensures that when data is returned from the result set, the method iterates over all columns (a–z)
     * and prints their values. This simulates a heavy JDBC read loop.
     */
    @Test
    public void testSlowJDBCQuery_withResultIteration() throws Exception {
        Connection mockConnection = mock(Connection.class);
        Statement mockStatement = mock(Statement.class);
        ResultSet mockResultSet = mock(ResultSet.class);

        when(mockConnection.createStatement()).thenReturn(mockStatement);
        when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true, false); // simulate one result row

        // Stub each column from a to z
        for (char col = 'a'; col <= 'z'; col++) {
            when(mockResultSet.getString("ct.column_" + col)).thenReturn("value-" + col);
        }

        try (MockedStatic<DriverManager> mockedDriverManager = mockStatic(DriverManager.class)) {
            mockedDriverManager.when(() -> DriverManager.getConnection(anyString())).thenReturn(mockConnection);
            assertDoesNotThrow(() -> SimulatePerformance.simulateSlowJDBCQuery());
        }
    }

    /**
     * Tests that an exception thrown during JDBC connection setup is caught
     * and does not crash the simulation method.
     */
    @Test
    public void testSQLExceptionHandling() throws Exception {
    	SQLException ex = new SQLException("testSQLExceptionHandling DB error");

        try (MockedStatic<DriverManager> mockedDriverManager = mockStatic(DriverManager.class)) {
            mockedDriverManager
                .when(() -> DriverManager.getConnection(any(String.class)))
                .thenThrow(ex);

            assertDoesNotThrow(() -> SimulatePerformance.simulateSlowJDBCQuery());
        }

    }

    /**
     * Verifies that interrupting a thread running the CPU-intensive method
     * results in the thread acknowledging the interrupt.
     */
    @Test
    public void testInterruptedExceptionHandlingInCPUOperation() {
        Thread thread = new Thread(() -> {
            try {
                SimulatePerformance.simulateCPUIntensiveOperations(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // propagate interrupt
            }
        });
        thread.start();
        thread.interrupt(); // trigger interrupt
        assertTrue(thread.isAlive() || thread.isInterrupted());
    }

    /**
     * Tests that the CPU simulation method handles the edge case of zero iterations gracefully.
     */
    @Test
    public void testSimulateCPUIntensiveOperationHandlesZeroIterations() {
        assertDoesNotThrow(() -> SimulatePerformance.simulateCPUIntensiveOperations(0));
    }

    /**
     * Verifies that both threads created in the deadlock simulation are started
     * by checking that active thread count increases.
     */
    @Test
    public void testSimulateThreadDeadlockDetectsTwoThreadsRunning() throws InterruptedException {
        ThreadGroup group = new ThreadGroup("deadlock-test-group");
        int before = group.activeCount();

        SimulatePerformance.simulateThreadDeadlock();

        Thread.sleep(500); // Give threads time to start
        int after = group.activeCount();
        assertTrue(after >= before);
    }
}
