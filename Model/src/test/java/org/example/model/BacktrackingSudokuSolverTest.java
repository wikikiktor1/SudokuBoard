package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BacktrackingSudokuSolverTest {
    @Test
    @DisplayName("check if two boards are different")
    public void checkIfTwoBoardsAreDifferent() {
        SudokuSolver solver = new BacktrackingSudokuSolver();

        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        SudokuBoard sudokuBoard2 = new SudokuBoard(solver);

        sudokuBoard.solveGame();
        sudokuBoard2.solveGame();

        //System.out.println(BacktrackingSudokuSolver.printBoard(sudokuBoard));
        BacktrackingSudokuSolver.printBoard(sudokuBoard);
        BacktrackingSudokuSolver.printBoard(sudokuBoard2);

        assertNotEquals(sudokuBoard, sudokuBoard2);
    }

    @Test
    @DisplayName("check if board is correctly filled")
    public void checkIfBoardIsCorrect() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        sudokuBoard.solveGame();
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        assertTrue(bs.isBoardCorrect(sudokuBoard));
    }

    @Test
    @DisplayName("checking if isBoardCorrect is working properly v1")
    public void wrongTableCheckerV1() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        sudokuBoard.solveGame();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                sudokuBoard.setCoordinate(i, j, 3);
            }
        }
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        assertFalse(bs.isBoardCorrect(sudokuBoard));
    }

    @Test
    @DisplayName("checking if isBoardCorrect is working properly v2")
    public void wrongTableCheckerV2() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);

        for (int i = 0; i < 9; i++) {
            sudokuBoard.setCoordinate(0, i, i + 1);
        }
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        assertFalse(bs.isBoardCorrect(sudokuBoard));
    }

    @Test
    @DisplayName("checking if isBoardCorrect is working properly v2")
    public void wrongTableCheckerV3() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);

        sudokuBoard.setCoordinate(0, 0, 1);
        sudokuBoard.setCoordinate(1, 1, 1);
        sudokuBoard.setCoordinate(0, 1, 3);
        sudokuBoard.setCoordinate(1, 0, 3);
        sudokuBoard.setCoordinate(5, 0, 2);
        sudokuBoard.setCoordinate(0, 5, 2);

        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        assertFalse(bs.isBoardCorrect(sudokuBoard));
    }
}