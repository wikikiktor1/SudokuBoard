package org.example;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

public class SudokuBoard {
    public SudokuField[][] board = new SudokuField[9][9];
    private SudokuSolver solver;

    public SudokuBoard(SudokuSolver solver) {
        Objects.requireNonNull(solver);
        this.solver = solver;
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                this.board[i][j] = new SudokuField(); // Initialize each cell with a new SudokuField object
            }
        }
    }

    public boolean solveGame() {
        return solver.solve(this);
    }

    private boolean checkBoard() {
        for (int i = 0; i < 9; i++) {
            if (!getRow(i).verify()) {
                return false;
            }
            if (!getColumn(i).verify()) {
                return false;
            }
        }
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                if (!getBox(i, j).verify()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getCoordinate(int x, int y) {
        return board[x][y].getFieldValue();
    }

    public void setCoordinate(int x, int y, int value) {
        board[x][y].setFieldValue(value);
    }

    public SudokuField[][] getBoard() {
        return board;
    }

    public SudokuRow getRow(int y) {
        SudokuField[] row = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            row[i] = board[i][y];
        }
        return new SudokuRow(row);
    }

    public SudokuColumn getColumn(int x) {
        SudokuField[] column = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            column[i] = board[x][i];
        }
        return new SudokuColumn(column);
    }

    public SudokuBox getBox(int x, int y) {
        SudokuField[] box = new SudokuField[9];
        int localBoxRow = x - x % 3;
        int localBoxColumn = y - y % 3;
        for (int i = localBoxRow; i < localBoxRow + 3; i++) {
            for (int j = localBoxColumn; j < localBoxColumn + 3; j++) {
                box[(i - localBoxRow) * 3 + j - localBoxColumn] = board[i][j];
            }
        }
        return new SudokuBox(box);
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
