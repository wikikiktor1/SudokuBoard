package org.example.model;

import org.openjdk.jmh.annotations.*;

import java.util.concurrent.TimeUnit;

// klasa stworzona narazie w celach testowych- brak działających benchmarków

@OutputTimeUnit(TimeUnit.MICROSECONDS)
@Fork(value = 1, warmups = 1)
@Warmup(iterations = 1, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 1, time = 1, timeUnit = TimeUnit.SECONDS)
@BenchmarkMode(Mode.AverageTime)

@State(Scope.Benchmark)
public class BenchmarkState {
    SudokuSolver solver = new BacktrackingSudokuSolver();
/*    SudokuBoard sudokuBoard = new SudokuBoard(solver);

    @Benchmark
    public void exampleTest(BenchmarkState state) {

    } */
}