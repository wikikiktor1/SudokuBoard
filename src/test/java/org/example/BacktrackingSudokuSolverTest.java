package org.example;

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

        System.out.println(BacktrackingSudokuSolver.printBoard(sudokuBoard));
        System.out.println(BacktrackingSudokuSolver.printBoard(sudokuBoard2));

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
    @DisplayName("checking if isBoardCorrect is working properly")
    public void wrongTableChecker() {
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
}