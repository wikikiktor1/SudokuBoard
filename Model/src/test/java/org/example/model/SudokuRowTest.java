package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

class SudokuRowTest {
    private static final Logger logger = LoggerFactory.getLogger(SudokuRowTest.class);

    @Test
    @DisplayName("test sudoku row verification")
    public void verify() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(i + 1);
        }
        SudokuRow row = new SudokuRow(test);
        assertTrue(row.verify());
    }

    @Test
    @DisplayName("test sudoku row verification (expected false)")
    public void expectedWrongVerifyV1() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }
        SudokuRow row = new SudokuRow(test);
        assertFalse(row.verify());
    }

    @Test
    @DisplayName("test sudoku row verification (expected false)")
    public void expectedWrongVerifyV2() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }
        SudokuRow row = new SudokuRow(test);
        assertFalse(row.verify());
    }

    @Test
    @DisplayName("equals override test v1 - comparing the same object")
    public void equalsTest1() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuRow row = board.getRow(0);
        assertTrue(row.equals(row));
    }

    @Test
    @DisplayName("equals override test v2 - comparing with null")
    public void equalsTest2() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuRow row = board.getRow(0);
        assertFalse(row.equals(null));
    }

    @Test
    @DisplayName("equals override test v3 - comparing two different object types")
    public void equalsTest3() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuRow row = board.getRow(0);
        int wrongObject = 3;
        assertFalse(row.equals(wrongObject));
    }

    @Test
    @DisplayName("hash code test - two different boards = we expect different hash codes")
    public void hashCodeTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);
        board1.solveGame();
        board2.solveGame();
        SudokuRow row1 = board1.getRow(0);
        SudokuRow row2 = board2.getRow(0);
        assertFalse(row1.hashCode() == row2.hashCode());
    }

    @Test
    @DisplayName("string maker tester")
    void stringMaker() {
        SudokuField[] test1 = new SudokuField[9];
        SudokuField[] test2 = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test1[i] = new SudokuField();
            test1[i].setFieldValue(i + 1);
            test2[i] = new SudokuField();
            test2[i].setFieldValue(i + 1);
        }
        SudokuRow row1 = new SudokuRow(test1);
        SudokuRow row2 = new SudokuRow(test2);

        logger.info("Row 1 toString: {}", row1.toString());
        logger.info("Row 2 toString: {}", row2.toString());

    }
}