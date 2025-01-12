package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

class SudokuBoardTest {
    private static final Logger logger = LoggerFactory.getLogger(SudokuBoardTest.class);
    @Test
    @DisplayName("equals override test v1 - comparing the same object")
    public void equalsTest1() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        assertTrue(board.equals(board));
    }

    @Test
    @DisplayName("equals override test v2 - comparing with null")
    public void equalsTest2() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        assertFalse(board.equals(null));
    }

    @Test
    @DisplayName("equals override test v3 - comparing two different object types")
    public void equalsTest3() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        int wrongObject = 3;
        assertFalse(board.equals(wrongObject));
    }

    @Test
    @DisplayName("hash code test - two different boards = we expect different hash codes")
    public void hashCodeTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        board1.solveGame();
        board2.solveGame();

        assertFalse(board1.hashCode() == board2.hashCode());
    }

    @Test
    @DisplayName("getter test rows")
    void getRowTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        for (int i = 0; i < 9; i++) {
            board1.setCoordinate(0, i, i + 1);
            board2.setCoordinate(0, i, i + 1);
        }
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        bs.printBoard(board1);
        bs.printBoard(board2);
        SudokuRow row1 = board1.getRow(0);
        SudokuRow row2 = board2.getRow(0);

        assertTrue(row1.equals(row2));
    }


    @Test
    @DisplayName("getter test columns")
    void getColumnTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        for (int i = 0; i < 9; i++) {
            board1.setCoordinate(i, 0, i + 1);
            board2.setCoordinate(i, 0, i + 1);
        }
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        bs.printBoard(board1);
        bs.printBoard(board2);

        SudokuColumn column1 = board1.getColumn(0);
        SudokuColumn column2 = board2.getColumn(0);

        assertTrue(column1.equals(column2));

    }

    @Test
    @DisplayName("getter test box")
    void getBoxTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        int pom = 1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board1.setCoordinate(i, j, pom);
                board2.setCoordinate(i, j, pom);
                pom++;
            }
        }

        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        bs.printBoard(board1);
        bs.printBoard(board2);

        SudokuBox box1 = board1.getBox(0, 0);
        SudokuBox box2 = board2.getBox(0, 0);

        assertTrue(box1.equals(box2));
    }

    @Test
    @DisplayName("testing checkBoard function")
    void boardChecker() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        sudokuBoard.solveGame();
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();

        bs.printBoard(sudokuBoard);

        boolean result = true;
        if (!sudokuBoard.checkBoard()) {
            result = false;
        } else {
            result = true;
        }
        assertTrue(result);
    }

    @Test
    @DisplayName("testing checkBoard function v2")
    void boardChecker2() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        for (int i = 0; i < 9; i++) {
            sudokuBoard.setCoordinate(0, i, 1);
        }
        boolean result = true;
        if (!sudokuBoard.checkBoard()) {
            result = false;
        } else {
            result = true;
        }
        assertFalse(result);
    }

    @Test
    @DisplayName("testing checkBoard function v3")
    void boardChecker3() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        for (int i = 0; i < 9; i++) {
            sudokuBoard.setCoordinate(0, i, i + 1);
        }
        sudokuBoard.setCoordinate(1, 0, 1);
        boolean result = true;
        if (!sudokuBoard.checkBoard()) {
            result = false;
        } else {
            result = true;
        }
        assertFalse(result);
    }

    @Test
    @DisplayName("testing checkBoard function v4")
    void boardChecker4() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        for (int i = 0; i < 9; i++) {
            sudokuBoard.setCoordinate(0, i, i + 1);
            sudokuBoard.setCoordinate(i, 0, i + 1);
        }

        boolean result = true;
        if (!sudokuBoard.checkBoard()) {
            result = false;
        } else {
            result = true;
        }
        assertFalse(result);
    }

    @Test
    @DisplayName("string maker tester")
    void stringMaker() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        int pom = 1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board1.setCoordinate(i, j, pom);
                board2.setCoordinate(i, j, pom);
                pom++;
            }
        }

        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        logger.info("Board1:\n{}", bs.printBoard(board1));
        logger.info("Board2:\n{}", bs.printBoard(board2));

        logger.info("Board1 toString: {}", board1);
        logger.info("Board2 toString: {}", board1);
    }
}