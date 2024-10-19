package org.example;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

public class SudokuBoard {
    public int[][] board = new int[9][9];
    private SudokuSolver solver;

    public SudokuBoard(SudokuSolver solver) {
        this.solver = solver;
    }

    public boolean solveGame() {
        return solver.solve(this);
    }

    public int getCoordinate(int x, int y) {
        return board[x][y];
    }

    public void setCoordinate(int x, int y, int value) {
        board[x][y] = value;
    }

    public int[][] getBoard() {
        return board;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        SudokuBoard that = (SudokuBoard) o;
        return Objects.deepEquals(board, that.board);
    }

    @Override
    public int hashCode() {
        return Arrays.deepHashCode(board);
    }
}
