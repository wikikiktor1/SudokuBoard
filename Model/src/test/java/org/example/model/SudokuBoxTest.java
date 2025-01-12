package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

class SudokuBoxTest {
    private static final Logger logger = LoggerFactory.getLogger(SudokuBoxTest.class);
    @Test
    @DisplayName("test sudoku box verification")
    void verify() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(i + 1);
        }
        SudokuBox box = new SudokuBox(test);
        assertTrue(box.verify());
    }

    @Test
    @DisplayName("test sudoku box verification (expected false)")
    void expectedWrongVerifyV1() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }
        SudokuBox box = new SudokuBox(test);
        assertFalse(box.verify());
    }

    @Test
    @DisplayName("equals override test v1 - comparing the same object")
    public void equalsTest1() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuBox box = board.getBox(0, 0);
        assertTrue(box.equals(box));
    }

    @Test
    @DisplayName("equals override test v2 - comparing with null")
    public void equalsTest2() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuBox box = board.getBox(0, 0);
        assertFalse(box.equals(null));
    }

    @Test
    @DisplayName("equals override test v3 - comparing two different object types")
    public void equalsTest3() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        board.solveGame();
        SudokuBox box = board.getBox(0, 0);
        int wrongObject = 3;
        assertFalse(box.equals(wrongObject));
    }

    @Test
    @DisplayName("hash code test - two different boards = we expect different hash codes")
    public void hashCodeTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);
        board1.solveGame();
        board2.solveGame();
        SudokuBox box1 = board1.getBox(0, 0);
        SudokuBox box2 = board2.getBox(0, 0);
        assertFalse(box1.hashCode() == box2.hashCode());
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
        SudokuBox box1 = new SudokuBox(test1);
        SudokuBox box2 = new SudokuBox(test2);

        logger.info("Box1 toString: {}", box1);
        logger.info("Box2 toString: {}", box2);
    }
}
