package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuBoardTest {
    @Test
    @DisplayName("check if two boards are different")
    public void checkIfTwoBoardsAreDifferent() {
        SudokuSolver solver = new BacktrackingSudokuSolver();

        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        SudokuBoard sudokuBoard2 = new SudokuBoard(solver);

        sudokuBoard.solveGame();
        sudokuBoard2.solveGame();

        System.out.println(printBoard(sudokuBoard));
        System.out.println(printBoard(sudokuBoard2));

        assertNotEquals(sudokuBoard, sudokuBoard2);
    }
    @Test
    @DisplayName("check if board is correctly filled")
    public void checkIfBoardIsCorrect() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        sudokuBoard.solveGame();
        assertTrue(isBoardCorrect(sudokuBoard));
    }
    private static boolean isBoardCorrect(SudokuBoard board) {
        return isNumberInColumn(board) && isNumberInRow(board) && isNumberInSquare(board);
    }

    private static boolean isNumberInRow(SudokuBoard board) {
        for (int i = 0; i < 9; i++) {
            boolean[] tab = new boolean[9];
            for (int j = 0; j < 9; j++) {
                int value = board.getCoordinate(i,j);
                if (value < 1 || value > 9 || tab[value - 1]){
                    return false;
                }
                else {
                    tab[value - 1] = true;
                }
            }
        }
        return true;
    }

    private static boolean isNumberInColumn(SudokuBoard board) {
        for (int i = 0; i < 9; i++) {
            boolean[] tab = new boolean[9];
            for (int j = 0; j < 9; j++) {
                int value = board.getCoordinate(j,i);
                if (value < 1 || value > 9 || tab[value - 1]){
                    return false;
                }
                else {
                    tab[value - 1] = true;
                }
            }
        }
        return true;
    }

    private static boolean isNumberInBox(SudokuBoard board, int startRow, int startColumn) {
        startRow = startRow - startRow % 3;
        startColumn = startColumn - startColumn % 3;
        boolean[] tab = new boolean[9];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int value = board.getCoordinate(startRow + i,startColumn + j);
                if (value < 1 || value > 9 || tab[value - 1]){
                    return false;
                }
                else {
                    tab[value - 1] = true;
                }
            }
            return true;
        }
        return true;
    }

    private static boolean isNumberInSquare(SudokuBoard board) {
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                if(!isNumberInBox(board,i,j)) {
                    return false;
                }
            }
        }
        return true;
    }

    private String printBoard(SudokuBoard board) {
        String table = "";
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                builder.append(board.getCoordinate(i,j) + " ");
            }
            builder.append("\n");
        }
        table = builder.toString();
        return table;
    }
}