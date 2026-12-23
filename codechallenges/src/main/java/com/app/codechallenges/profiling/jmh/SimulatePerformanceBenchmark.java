package com.app.codechallenges.profiling.jmh;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import com.app.codechallenges.profiling.SimulatePerformance;
import java.util.concurrent.TimeUnit;

/**
 * SimulatePerformanceBenchmark
 *
 * This class contains JMH benchmarks to measure the performance of methods in the SimulatePerformance class.
 * It uses JMH annotations to configure and execute benchmarks, and parameterizes some of them to measure
 * performance with different inputs.
 *
 * IMPORTANT: These benchmarks are designed to illustrate how to use JMH and to simulate performance
 * problem scenarios for profiling practice. They are not optimized to measure the actual and precise
 * performance of the underlying code due to the artificial delays introduced in the SimulatePerformance
 * class.
 */
@State(Scope.Benchmark) //  Scope.Benchmark indicates that one instance of this class will be shared across all threads running the same benchmark.
@BenchmarkMode(Mode.AverageTime) //  Mode.AverageTime specifies that the benchmark will measure the average time it takes to execute each operation.
@OutputTimeUnit(TimeUnit.MILLISECONDS) //  OutputTimeUnit specifies the time unit for the benchmark results (milliseconds).
@Warmup(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS) //  Warmup configures the "warm-up" phase of the benchmark: 5 iterations, 1 second per iteration.
@Measurement(iterations = 10, time = 1, timeUnit = TimeUnit.SECONDS) //  Measurement configures the "measurement" phase of the benchmark: 10 iterations, 1 second per iteration.
@Fork(1) //  Fork specifies that the benchmark will be run in a single, separate JVM (for isolation).
public class SimulatePerformanceBenchmark {

    @Param({"10", "100", "1000"}) //  @Param parameterizes the benchmark with different values for cpuIterations.
    int cpuIterations; //  cpuIterations represents the number of iterations for the CPU-intensive simulation.

    /**
     * This benchmark measures the performance of the simulateCPUIntensiveOperations() method from the SimulatePerformance class.
     * The method simulates CPU-intensive operations.
     *
     * @param bh  Blackhole instance to prevent dead code elimination by the compiler.
     * @throws InterruptedException  If the thread is interrupted during execution.
     */
    @Benchmark
    public void cpuIntensive(Blackhole bh) throws InterruptedException {
        SimulatePerformance.simulateCPUIntensiveOperations(cpuIterations);
        bh.consume(0); //  consume(0) ensures that the result of simulateCPUIntensiveOperations() is not optimized away.
    }

    /**
     *
     * This benchmark measures the performance of the simulateSlowJDBCQuery() method from the SimulatePerformance class.
     * The method simulates a slow JDBC query.
     *
     * @param bh  Blackhole instance to prevent dead code elimination.
     * @throws ClassNotFoundException  If the JDBC driver class is not found.
     */
    @Benchmark
    public void slowJDBCQueryBenchmark(Blackhole bh) throws ClassNotFoundException {
        try {
            //  The try-catch block ensures that the database connection is handled correctly
            //  and that any exceptions are caught and handled.
            SimulatePerformance.simulateSlowJDBCQuery();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); //  Re-interrupt the thread if it's interrupted during execution.
        }
        bh.consume(0); //  consume(0) ensures that the result of simulateSlowJDBCQuery() is not optimized away.
    }

    /**
     * Main method to execute the JMH benchmarks.
     * Configures the benchmark options and runs the JMH Runner.
     *
     * @param args  Command-line arguments (not used).
     * @throws RunnerException  If an error occurs during the benchmark execution.
     */
    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(SimulatePerformanceBenchmark.class.getSimpleName()) //  Includes all benchmarks in this class.
                .forks(1) //  Runs the benchmark in a single, separate JVM.
                .warmupIterations(2) //  Reduces warm-up iterations for faster execution (for demonstration purposes).
                .measurementIterations(2) //  Reduces measurement iterations for faster execution (for demonstration purposes).
                .timeUnit(TimeUnit.MILLISECONDS) //  Specifies the time unit for the results.
                .mode(Mode.AverageTime) //  Measures the average time per operation.
                .build();

        new Runner(opt).run(); //  Runs the benchmark with the configured options.
    }
}