package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

class SudokuColumnTest {
    private static final Logger logger = LoggerFactory.getLogger(SudokuColumnTest.class);
    @Test
    @DisplayName("test sudoku column verification")
    void verify() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(i+1);
        }
        SudokuColumn col = new SudokuColumn(test);
        assertTrue(col.verify());
    }
    @Test
    @DisplayName("test sudoku column verification (expected false)")
    void expectedWrongVerifyV1() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }
        SudokuColumn col = new SudokuColumn(test);
        assertFalse(col.verify());
    }
    @Test
    @DisplayName("test sudoku column verification (expected false)")
    void expectedWrongVerifyV2() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }
        SudokuColumn col = new SudokuColumn(test);
        assertFalse(col.verify());
    }

    @Test
    @DisplayName("equals override test v1 - comparing the same object")
    public void equalsTest1() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuColumn col = board.getColumn(0);
        assertTrue(col.equals(col));
    }

    @Test
    @DisplayName("equals override test v2 - comparing with null")
    public void equalsTest2() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuColumn column = board.getColumn(0);
        assertFalse(column.equals(null));
    }

    @Test
    @DisplayName("equals override test v3 - comparing two different object types")
    public void equalsTest3() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuColumn col = board.getColumn(0);
        int wrongObject = 3;
        assertFalse(col.equals(wrongObject));
    }

    @Test
    @DisplayName("hash code test - two different boards = we expect different hash codes")
    public void hashCodeTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);
        board1.solveGame();
        board2.solveGame();
        SudokuColumn col1 = board1.getColumn(0);
        SudokuColumn col2 = board2.getColumn(0);
        assertFalse(col1.hashCode() == col2.hashCode());
    }

    @Test
    @DisplayName("string maker tester")
    void stringMaker() {
        SudokuField[] test1 = new SudokuField[9];
        SudokuField[] test2 = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test1[i] = new SudokuField();
            test1[i].setFieldValue(i+1);
            test2[i] = new SudokuField();
            test2[i].setFieldValue(i+1);
        }
        SudokuColumn col1 = new SudokuColumn(test1);
        SudokuColumn col2 = new SudokuColumn(test2);

        logger.info("Col1 toString: {}", col1);
        logger.info("Col2 toString: {}", col2);
    }
}